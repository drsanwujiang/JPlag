package de.jplag.systemverilog;

import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN_END;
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
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.PARAMETER_DECLARATION;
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
    private static final Map<TokenType, TokenType> BALANCED_BLOCKS = Map.ofEntries(Map.entry(ALWAYS_COMB_BEGIN, ALWAYS_COMB_END),
            Map.entry(ALWAYS_SEQ_BEGIN, ALWAYS_SEQ_END), Map.entry(ALWAYS_LATCH_BEGIN, ALWAYS_LATCH_END), Map.entry(INITIAL_BEGIN, INITIAL_END),
            Map.entry(FINAL_BEGIN, FINAL_END), Map.entry(GENERATE_BEGIN, GENERATE_END), Map.entry(FUNCTION_BEGIN, FUNCTION_END),
            Map.entry(TASK_BEGIN, TASK_END), Map.entry(COVERGROUP_BEGIN, COVERGROUP_END), Map.entry(CONTINUOUS_ASSIGN_BEGIN, CONTINUOUS_ASSIGN_END),
            Map.entry(MODULE_INSTANTIATION_BEGIN, MODULE_INSTANTIATION_END));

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

    private static String signatureOf(List<Token> item) {
        return item.stream().map(token -> token.getType().getDescription()).collect(Collectors.joining(" "));
    }
}
