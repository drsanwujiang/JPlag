package de.jplag.systemverilog;

import java.io.File;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Lightweight, line-preserving preprocessor for single-line {@code `define} object macros within a submission. Expands
 * submission-defined text macros in-place on the same line so extracted tokens keep accurate 1-to-1 line numbers in the
 * report viewer.
 */
public final class SystemVerilogPreprocessor {
    private static final int MAX_EXPANSION_PASSES = 4;
    private static final Pattern DEFINE_PATTERN = Pattern.compile("^\\s*`define\\s+([A-Za-z_]\\w*)(?:\\s+(.*))?$");
    private static final Pattern DIRECTIVE_GUARD_PATTERN = Pattern
            .compile("^\\s*`(?:define|undef|ifdef|ifndef|elsif|else|endif|include|timescale)\\b");
    private static final Pattern MACRO_USAGE_PATTERN = Pattern.compile("`([A-Za-z_]\\w*)");
    private static final Set<String> RESERVED_DIRECTIVES = Set.of("define", "undef", "undefineall", "ifdef", "ifndef", "elsif", "else", "endif",
            "include", "timescale", "default_nettype", "resetall", "celldefine", "endcelldefine", "line", "pragma", "begin_keywords", "end_keywords",
            "__FILE__", "__LINE__");

    private SystemVerilogPreprocessor() {
        // Utility class.
    }

    /**
     * Scans pre-loaded file contents of a submission in deterministic order ({@code .vh}/{@code .svh} headers first) to
     * collect single-line object-like {@code `define} macros without re-reading files from disk.
     * @param fileContents map of submission files to their decoded text contents.
     * @return map of macro identifier to single-line replacement text.
     */
    public static Map<String, String> collectMacrosFromContents(Map<File, String> fileContents) {
        Map<String, String> macros = new LinkedHashMap<>();
        List<File> sortedFiles = fileContents.keySet().stream()
                .sorted(Comparator.comparing((File file) -> !isHeaderFile(file)).thenComparing(File::getName)).toList();

        for (File file : sortedFiles) {
            String content = fileContents.get(file);
            if (content != null && content.contains("`define")) {
                collectFromContent(content, macros);
            }
        }
        return macros;
    }

    /**
     * Expands known object-like macro usages line-by-line without adding or removing line breaks.
     * @param source the raw file content.
     * @param macros macro table collected from the submission.
     * @return preprocessed source string with identical line count.
     */
    public static String expandMacrosPreservingLines(String source, Map<String, String> macros) {
        if (macros.isEmpty() || source.indexOf('`') < 0) {
            return source;
        }
        StringBuilder result = new StringBuilder(source.length());
        boolean inBlockComment = false;
        int lineStart = 0;
        int length = source.length();

        while (lineStart < length) {
            int lineEnd = source.indexOf('\n', lineStart);
            String newline = "\n";
            if (lineEnd < 0) {
                lineEnd = length;
                newline = "";
            } else if (lineEnd > lineStart && source.charAt(lineEnd - 1) == '\r') {
                lineEnd -= 1;
                newline = "\r\n";
            }

            String line = source.substring(lineStart, lineEnd);
            LineState processed = processLine(line, macros, inBlockComment);
            inBlockComment = processed.inBlockComment();
            result.append(processed.text()).append(newline);

            lineStart = lineEnd + newline.length();
        }
        return result.toString();
    }

    private static void collectFromContent(String content, Map<String, String> macros) {
        int lineStart = 0;
        int length = content.length();
        while (lineStart < length) {
            int nl = content.indexOf('\n', lineStart);
            int lineEnd = nl < 0 ? length : (nl > lineStart && content.charAt(nl - 1) == '\r' ? nl - 1 : nl);
            String line = content.substring(lineStart, lineEnd);
            lineStart = nl < 0 ? length : nl + 1;

            if (line.indexOf('`') < 0) {
                continue;
            }
            String stripped = stripInlineComments(line).trim();
            if (stripped.endsWith("\\")) {
                continue;
            }
            Matcher matcher = DEFINE_PATTERN.matcher(stripped);
            if (!matcher.matches()) {
                continue;
            }
            String name = matcher.group(1);
            String rawBody = matcher.group(2);
            if (RESERVED_DIRECTIVES.contains(name) || rawBody == null) {
                continue;
            }
            int nameEnd = stripped.indexOf(name) + name.length();
            if (nameEnd < stripped.length() && stripped.charAt(nameEnd) == '(') {
                continue;
            }
            String cleanBody = rawBody.trim();
            if (!cleanBody.isEmpty() && !cleanBody.contains("\n") && !cleanBody.contains("\r")) {
                macros.put(name, cleanBody);
            }
        }
    }

    private static LineState processLine(String line, Map<String, String> macros, boolean startInBlockComment) {
        if (!startInBlockComment && line.indexOf('`') < 0 && line.indexOf('/') < 0) {
            return new LineState(line, false);
        }
        if (!startInBlockComment && DIRECTIVE_GUARD_PATTERN.matcher(line).find()) {
            return new LineState(line, updateBlockCommentState(line, false));
        }

        StringBuilder out = new StringBuilder(line.length());
        boolean inBlock = startInBlockComment;
        boolean inString = false;
        int i = 0;

        while (i < line.length()) {
            char c = line.charAt(i);
            char next = (i + 1 < line.length()) ? line.charAt(i + 1) : '\0';

            if (inBlock) {
                out.append(c);
                if (c == '*' && next == '/') {
                    out.append('/');
                    inBlock = false;
                    i += 2;
                } else {
                    i++;
                }
            } else if (inString) {
                out.append(c);
                if (c == '\\' && i + 1 < line.length()) {
                    out.append(next);
                    i += 2;
                } else {
                    if (c == '"') {
                        inString = false;
                    }
                    i++;
                }
            } else if (c == '/' && next == '/') {
                out.append(line.substring(i));
                break;
            } else if (c == '/' && next == '*') {
                out.append("/*");
                inBlock = true;
                i += 2;
            } else if (c == '"') {
                out.append(c);
                inString = true;
                i++;
            } else if (c == '`') {
                Matcher matcher = MACRO_USAGE_PATTERN.matcher(line);
                matcher.region(i, line.length());
                if (matcher.lookingAt()) {
                    String macroName = matcher.group(1);
                    String replacement = macros.get(macroName);
                    if (replacement != null) {
                        out.append(expandNested(replacement, macros));
                        i = matcher.end();
                        continue;
                    }
                }
                out.append(c);
                i++;
            } else {
                out.append(c);
                i++;
            }
        }

        return new LineState(out.toString(), inBlock);
    }

    private static String expandNested(String text, Map<String, String> macros) {
        String current = text;
        for (int pass = 0; pass < MAX_EXPANSION_PASSES && current.indexOf('`') >= 0; pass++) {
            Matcher matcher = MACRO_USAGE_PATTERN.matcher(current);
            StringBuilder next = new StringBuilder();
            boolean changed = false;
            while (matcher.find()) {
                String replacement = macros.get(matcher.group(1));
                if (replacement != null && !replacement.contains("`" + matcher.group(1))) {
                    matcher.appendReplacement(next, Matcher.quoteReplacement(replacement));
                    changed = true;
                } else {
                    matcher.appendReplacement(next, Matcher.quoteReplacement(matcher.group(0)));
                }
            }
            matcher.appendTail(next);
            current = next.toString();
            if (!changed) {
                break;
            }
        }
        return current;
    }

    private static String stripInlineComments(String line) {
        StringBuilder out = new StringBuilder(line.length());
        boolean inString = false;
        int i = 0;
        while (i < line.length()) {
            char c = line.charAt(i);
            char next = (i + 1 < line.length()) ? line.charAt(i + 1) : '\0';
            if (inString) {
                out.append(c);
                if (c == '\\' && i + 1 < line.length()) {
                    out.append(next);
                    i += 2;
                } else {
                    if (c == '"') {
                        inString = false;
                    }
                    i++;
                }
            } else if (c == '"') {
                inString = true;
                out.append(c);
                i++;
            } else if (c == '/' && next == '/') {
                break;
            } else if (c == '/' && next == '*') {
                int close = line.indexOf("*/", i + 2);
                if (close < 0) {
                    break;
                }
                out.append(' ');
                i = close + 2;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }

    private static boolean updateBlockCommentState(String line, boolean initial) {
        boolean inBlock = initial;
        for (int i = 0; i < line.length() - 1; i++) {
            if (!inBlock && line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                inBlock = true;
                i++;
            } else if (inBlock && line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                inBlock = false;
                i++;
            }
        }
        return inBlock;
    }

    private static boolean isHeaderFile(File file) {
        String lower = file.getName().toLowerCase();
        return lower.endsWith(".vh") || lower.endsWith(".svh");
    }

    private record LineState(String text, boolean inBlockComment) {
    }
}
