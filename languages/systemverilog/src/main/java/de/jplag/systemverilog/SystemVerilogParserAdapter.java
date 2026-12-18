package de.jplag.systemverilog;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.antlr.v4.runtime.BailErrorStrategy;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.DefaultErrorStrategy;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.LexerATNSimulator;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.jplag.ParsingException;
import de.jplag.Token;
import de.jplag.systemverilog.grammar.SystemVerilogLexer;
import de.jplag.systemverilog.grammar.SystemVerilogParser;
import de.jplag.util.FileUtils;

/**
 * High-concurrency ANTLR4 parser adapter for Verilog and SystemVerilog source files.
 * <p>
 * Eliminates multi-core contention on ANTLR4's global static {@code _sharedContextCache} and {@code _decisionToDFA}
 * locks by pooling per-worker DFA/context caches across virtual threads, and uses two-stage {@code SLL -> LL}
 * prediction to parse large batches rapidly.
 */
public class SystemVerilogParserAdapter {
    private static final Logger logger = LoggerFactory.getLogger(SystemVerilogParserAdapter.class);
    private static final int MAX_CONTEXT_CACHE_ENTRIES = 24_576;
    private static final int LARGE_TOKEN_STREAM_SLL_RECOVERY_THRESHOLD = 20_000;
    private static final int MAX_LOGGED_SYNTAX_ERRORS_PER_FILE = 3;
    private static final Queue<WorkerParserCache> WORKER_CACHE_POOL = new ConcurrentLinkedQueue<>();

    /**
     * Parses a submission's files in deterministic order, applying single-pass file decoding, lightweight line-preserving
     * {@code `define} macro expansion, two-stage {@code SLL -> LL} parsing, and optional concurrent RTL item normalization.
     * @param files the files in the submission.
     * @param normalize whether concurrent module-level items should be canonically ordered.
     * @return extracted JPlag tokens.
     * @throws ParsingException if file I/O or parsing fails fatally.
     */
    public List<Token> parse(Set<File> files, boolean normalize) throws ParsingException {
        if (files.isEmpty()) {
            return List.of();
        }

        List<File> orderedFiles = files.stream().sorted(Comparator.comparing(File::getAbsolutePath)).toList();
        Map<File, String> fileContents = readAllFilesOnce(orderedFiles);
        Map<String, String> submissionMacros = SystemVerilogPreprocessor.collectMacrosFromContents(fileContents);

        List<Token> tokens = new ArrayList<>();
        WorkerParserCache cache = borrowWorkerCache();
        try {
            for (File file : orderedFiles) {
                String rawText = fileContents.get(file);
                String expanded = SystemVerilogPreprocessor.expandMacrosPreservingLines(rawText, submissionMacros);
                parseSingleFile(file, expanded, cache, tokens);
                tokens.add(Token.fileEnd(file));
            }
        } finally {
            returnWorkerCache(cache);
        }

        if (normalize) {
            return SystemVerilogNormalizer.normalizeConcurrentModuleItems(tokens);
        }
        return tokens;
    }

    private static Map<File, String> readAllFilesOnce(List<File> files) throws ParsingException {
        Map<File, String> contents = new LinkedHashMap<>(files.size());
        for (File file : files) {
            try (BufferedReader reader = FileUtils.openFileReader(file, true)) {
                StringBuilder sb = new StringBuilder((int) Math.min(Math.max(file.length(), 256L), 4_194_304L));
                char[] buffer = new char[8192];
                int read;
                while ((read = reader.read(buffer)) != -1) {
                    sb.append(buffer, 0, read);
                }
                contents.put(file, sb.toString());
            } catch (IOException exception) {
                throw new ParsingException(file, exception.getMessage(), exception);
            }
        }
        return contents;
    }

    private static void parseSingleFile(File file, String source, WorkerParserCache cache, List<Token> tokens) throws ParsingException {
        try {
            SystemVerilogLexer lexer = new SystemVerilogLexer(CharStreams.fromString(source, file.getAbsolutePath()));
            lexer.removeErrorListeners();
            lexer.setInterpreter(new LexerATNSimulator(lexer, SystemVerilogLexer._ATN, cache.lexerDFA, cache.lexerContextCache));

            CommonTokenStream tokenStream = new CommonTokenStream(lexer);
            SystemVerilogParser parser = new SystemVerilogParser(tokenStream);
            parser.removeErrorListeners();
            parser.setInterpreter(new ParserATNSimulator(parser, SystemVerilogParser._ATN, cache.parserDFA, cache.parserContextCache));

            ParserRuleContext rootContext = parseTwoStage(file, tokenStream, parser);
            if (rootContext != null && rootContext.getChildCount() > 0) {
                SystemVerilogListener listener = new SystemVerilogListener(file, tokens);
                ParseTreeWalker.DEFAULT.walk(listener, rootContext);
            }
        } catch (Exception exception) {
            throw new ParsingException(file, exception.getMessage(), exception);
        }
    }

    private static ParserRuleContext parseTwoStage(File file, CommonTokenStream tokenStream, SystemVerilogParser parser) {
        parser.getInterpreter().setPredictionMode(PredictionMode.SLL);
        parser.setErrorHandler(new BailErrorStrategy());
        try {
            return parser.source_text();
        } catch (ParseCancellationException ignored) {
            tokenStream.seek(0);
            parser.reset();
            parser.setErrorHandler(new DefaultErrorStrategy());
            parser.addErrorListener(new CappedSyntaxErrorListener(file));
            PredictionMode fallbackMode = tokenStream.size() > LARGE_TOKEN_STREAM_SLL_RECOVERY_THRESHOLD ? PredictionMode.SLL : PredictionMode.LL;
            parser.getInterpreter().setPredictionMode(fallbackMode);
            return parser.source_text();
        }
    }

    private static WorkerParserCache borrowWorkerCache() {
        WorkerParserCache cached = WORKER_CACHE_POOL.poll();
        return cached != null ? cached : new WorkerParserCache();
    }

    private static void returnWorkerCache(WorkerParserCache cache) {
        cache.resetIfOversized();
        WORKER_CACHE_POOL.offer(cache);
    }

    private static DFA[] createDecisionTable(ATN atn) {
        int decisions = atn.getNumberOfDecisions();
        DFA[] table = new DFA[decisions];
        for (int i = 0; i < decisions; i++) {
            table[i] = new DFA(atn.getDecisionState(i), i);
        }
        return table;
    }

    private static final class WorkerParserCache {
        private DFA[] lexerDFA = createDecisionTable(SystemVerilogLexer._ATN);
        private PredictionContextCache lexerContextCache = new PredictionContextCache();
        private DFA[] parserDFA = createDecisionTable(SystemVerilogParser._ATN);
        private PredictionContextCache parserContextCache = new PredictionContextCache();

        private void resetIfOversized() {
            if (parserContextCache.size() > MAX_CONTEXT_CACHE_ENTRIES) {
                parserDFA = createDecisionTable(SystemVerilogParser._ATN);
                parserContextCache = new PredictionContextCache();
            }
            if (lexerContextCache.size() > MAX_CONTEXT_CACHE_ENTRIES) {
                lexerDFA = createDecisionTable(SystemVerilogLexer._ATN);
                lexerContextCache = new PredictionContextCache();
            }
        }
    }

    private static final class CappedSyntaxErrorListener extends BaseErrorListener {
        private final File file;
        private int loggedCount;

        private CappedSyntaxErrorListener(File file) {
            this.file = file;
        }

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg,
                RecognitionException e) {
            if (loggedCount < MAX_LOGGED_SYNTAX_ERRORS_PER_FILE) {
                loggedCount++;
                logger.debug("Syntax recovery in {} ({}:{}): {}", file.getName(), line, charPositionInLine, msg);
            }
        }
    }
}
