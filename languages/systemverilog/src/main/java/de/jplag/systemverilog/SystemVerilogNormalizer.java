package de.jplag.systemverilog;

import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.FINAL_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.FINAL_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.FUNCTION_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.FUNCTION_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.INITIAL_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.INITIAL_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PARAMETER_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_CONNECTION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_END;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import de.jplag.Token;
import de.jplag.TokenType;

/**
 * Canonicalizes the order of concurrent top-level items inside RTL {@code module ... endmodule} blocks when
 * {@code --normalize} is enabled. Because continuous assignments, {@code always} processes, and submodule
 * instantiations execute concurrently in hardware, reordering them does not alter circuit semantics.
 */
public final class SystemVerilogNormalizer {
    private static final Map<TokenType, TokenType> BALANCED_BLOCKS = Map.of(ALWAYS_COMB_BEGIN, ALWAYS_COMB_END, ALWAYS_SEQ_BEGIN, ALWAYS_SEQ_END,
            ALWAYS_LATCH_BEGIN, ALWAYS_LATCH_END, INITIAL_BEGIN, INITIAL_END, FINAL_BEGIN, FINAL_END, GENERATE_BEGIN, GENERATE_END, FUNCTION_BEGIN,
            FUNCTION_END, TASK_BEGIN, TASK_END, COVERGROUP_BEGIN, COVERGROUP_END);

    private static final Set<TokenType> HEADER_PREFIX_TOKENS = Set.of(PARAMETER_DECLARATION, PORT_LIST_BEGIN, PORT_LIST_END);

    private SystemVerilogNormalizer() {
        // Utility class.
    }

    /**
     * Returns a canonically ordered copy of the extracted tokens where concurrent items inside each module body are sorted
     * deterministically by their token-type signature while keeping original source coordinates on every token.
     * @param tokens the raw token sequence extracted by the parser.
     * @return normalized token sequence.
     */
    public static List<Token> normalizeConcurrentModuleItems(List<Token> tokens) {
        List<Token> output = new ArrayList<>(tokens.size());
        int index = 0;

        while (index < tokens.size()) {
            Token current = tokens.get(index);
            if (current.getType() != MODULE_BEGIN) {
                output.add(current);
                index++;
                continue;
            }

            int moduleEnd = findModuleEnd(tokens, index + 1);
            if (moduleEnd < 0) {
                output.add(current);
                index++;
                continue;
            }

            output.add(current);
            int bodyStart = skipModuleHeader(tokens, index + 1, moduleEnd, output);
            List<List<Token>> concurrentItems = partitionModuleBody(tokens, bodyStart, moduleEnd);
            concurrentItems.sort(Comparator.comparing(SystemVerilogNormalizer::signatureOf));
            for (List<Token> item : concurrentItems) {
                output.addAll(item);
            }
            output.add(tokens.get(moduleEnd));
            index = moduleEnd + 1;
        }

        return output;
    }

    private static int findModuleEnd(List<Token> tokens, int start) {
        int depth = 1;
        for (int i = start; i < tokens.size(); i++) {
            TokenType type = tokens.get(i).getType();
            if (type == MODULE_BEGIN) {
                depth++;
            } else if (type == MODULE_END) {
                depth--;
                if (depth == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static int skipModuleHeader(List<Token> tokens, int start, int moduleEnd, List<Token> output) {
        int cursor = start;
        boolean insidePortList = false;
        while (cursor < moduleEnd) {
            Token token = tokens.get(cursor);
            TokenType type = token.getType();
            if (insidePortList) {
                output.add(token);
                cursor++;
                if (type == PORT_LIST_END) {
                    insidePortList = false;
                }
            } else if (type == PORT_LIST_BEGIN) {
                insidePortList = true;
                output.add(token);
                cursor++;
            } else if (HEADER_PREFIX_TOKENS.contains(type)) {
                output.add(token);
                cursor++;
            } else {
                break;
            }
        }
        return cursor;
    }

    private static List<List<Token>> partitionModuleBody(List<Token> tokens, int start, int end) {
        List<List<Token>> items = new ArrayList<>();
        int i = start;
        while (i < end) {
            Token first = tokens.get(i);
            TokenType type = first.getType();

            if (BALANCED_BLOCKS.containsKey(type)) {
                TokenType closingType = BALANCED_BLOCKS.get(type);
                int blockEnd = findClosingToken(tokens, i + 1, end, type, closingType);
                items.add(new ArrayList<>(tokens.subList(i, blockEnd + 1)));
                i = blockEnd + 1;
            } else if (type == SystemVerilogTokenType.CONTINUOUS_ASSIGN) {
                int assignLine = first.getEndLine();
                int j = i + 1;
                while (j < end && isSameContinuousAssignItem(tokens.get(j), assignLine)) {
                    assignLine = Math.max(assignLine, tokens.get(j).getEndLine());
                    j++;
                }
                items.add(new ArrayList<>(tokens.subList(i, j)));
                i = j;
            } else if (type == MODULE_INSTANTIATION) {
                int j = i + 1;
                while (j < end && isInstantiationDetail(tokens.get(j).getType())) {
                    j++;
                }
                items.add(new ArrayList<>(tokens.subList(i, j)));
                i = j;
            } else {
                items.add(List.of(first));
                i++;
            }
        }
        return items;
    }

    private static int findClosingToken(List<Token> tokens, int start, int limit, TokenType open, TokenType close) {
        int depth = 1;
        for (int i = start; i < limit; i++) {
            TokenType current = tokens.get(i).getType();
            if (current == open) {
                depth++;
            } else if (current == close) {
                depth--;
                if (depth == 0) {
                    return i;
                }
            }
        }
        return limit - 1;
    }

    private static boolean isSameContinuousAssignItem(Token candidate, int currentLine) {
        TokenType type = candidate.getType();
        if (type == SystemVerilogTokenType.NET_ASSIGNMENT || type == SystemVerilogTokenType.TERNARY_MUX
                || type == SystemVerilogTokenType.CONCATENATION || type == SystemVerilogTokenType.SHIFT_OP) {
            return candidate.getStartLine() <= currentLine + 1;
        }
        return false;
    }

    private static boolean isInstantiationDetail(TokenType type) {
        return type == PORT_CONNECTION || type == SystemVerilogTokenType.CONCATENATION || type == SystemVerilogTokenType.TERNARY_MUX
                || type == SystemVerilogTokenType.SHIFT_OP;
    }

    private static String signatureOf(List<Token> item) {
        return item.stream().map(token -> token.getType().getDescription()).collect(Collectors.joining(" "));
    }
}
