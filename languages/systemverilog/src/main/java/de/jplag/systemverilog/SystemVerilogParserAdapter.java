package de.jplag.systemverilog;

import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.misc.Interval;

import de.jplag.ParsingException;
import de.jplag.Token;
import de.jplag.antlr.AbstractAntlrListener;
import de.jplag.antlr.AbstractAntlrParserAdapter;
import de.jplag.systemverilog.grammar.SystemVerilogLexer;
import de.jplag.systemverilog.grammar.SystemVerilogParser;

/**
 * ANTLR4 parser adapter for Verilog and SystemVerilog source files.
 */
public class SystemVerilogParserAdapter extends AbstractAntlrParserAdapter<SystemVerilogParser> {
    private static final SystemVerilogListener LISTENER = new SystemVerilogListener();

    private Map<String, String> submissionMacros = Collections.emptyMap();

    /**
     * Parses a submission's files, applying lightweight line-preserving {@code `define} macro expansion and optional
     * concurrent RTL item normalization.
     * @param files the files in the submission.
     * @param normalize whether concurrent module-level items should be canonically ordered.
     * @return extracted JPlag tokens.
     * @throws ParsingException if parsing fails.
     */
    public List<Token> parse(Set<File> files, boolean normalize) throws ParsingException {
        this.submissionMacros = SystemVerilogPreprocessor.collectMacros(files);
        List<Token> tokens = super.parse(files);
        if (normalize) {
            return SystemVerilogNormalizer.normalizeConcurrentModuleItems(tokens);
        }
        return tokens;
    }

    @Override
    protected Lexer createLexer(CharStream input) {
        CharStream effectiveStream = input;
        if (!submissionMacros.isEmpty() && input.size() > 0) {
            String rawText = input.getText(Interval.of(0, input.size() - 1));
            String expanded = SystemVerilogPreprocessor.expandMacrosPreservingLines(rawText, submissionMacros);
            effectiveStream = CharStreams.fromString(expanded, input.getSourceName());
        }
        return new SystemVerilogLexer(effectiveStream);
    }

    @Override
    protected SystemVerilogParser createParser(CommonTokenStream tokenStream) {
        return new SystemVerilogParser(tokenStream);
    }

    @Override
    protected ParserRuleContext getEntryContext(SystemVerilogParser parser) {
        return parser.source_text();
    }

    @Override
    protected AbstractAntlrListener getListener() {
        return LISTENER;
    }
}
