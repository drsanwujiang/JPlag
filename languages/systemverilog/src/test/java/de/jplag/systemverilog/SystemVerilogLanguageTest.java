package de.jplag.systemverilog;

import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONCATENATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ELSE_STATEMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.IF_STATEMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.NEGEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.NET_ASSIGNMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.NONBLOCKING_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PARAMETER_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.POSEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.SHIFT_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.TERNARY_MUX;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import de.jplag.ParsingException;
import de.jplag.SharedTokenType;
import de.jplag.Token;
import de.jplag.TokenType;
import de.jplag.testutils.LanguageModuleTest;
import de.jplag.testutils.datacollector.TestDataCollector;
import de.jplag.testutils.datacollector.TestSourceIgnoredLinesCollector;

/**
 * Unit and HDL anti-obfuscation tests for {@link SystemVerilogLanguage} and {@link VerilogLanguage}.
 */
class SystemVerilogLanguageTest extends LanguageModuleTest {
    private static final String COMPLETE_TEST_FILE = "Complete.sv";
    private static final String COUNTER_TEST_FILE = "Counter.v";

    /**
     * Initializes the standard language module test suite for SystemVerilog.
     */
    SystemVerilogLanguageTest() {
        super(new SystemVerilogLanguage(), SystemVerilogTokenType.class);
    }

    @Override
    protected void collectTestData(TestDataCollector collector) {
        collector.testFile(COMPLETE_TEST_FILE).testTokenCoverage();
        collector.testFile(COUNTER_TEST_FILE).testSourceCoverage().testTokenSequence(MODULE_BEGIN, PARAMETER_DECLARATION, PORT_LIST_BEGIN,
                PORT_LIST_END, CONTINUOUS_ASSIGN, NET_ASSIGNMENT, TERNARY_MUX, SHIFT_OP, CONCATENATION, ALWAYS_SEQ_BEGIN, POSEDGE, NEGEDGE,
                SEQ_BLOCK_BEGIN, IF_STATEMENT, SEQ_BLOCK_BEGIN, NONBLOCKING_ASSIGN, SEQ_BLOCK_END, ELSE_STATEMENT, SEQ_BLOCK_BEGIN,
                NONBLOCKING_ASSIGN, SEQ_BLOCK_END, SEQ_BLOCK_END, ALWAYS_SEQ_END, MODULE_END);
    }

    @Override
    protected void configureIgnoredLines(TestSourceIgnoredLinesCollector collector) {
        collector.ignoreLinesByPrefix("//");
        collector.ignoreLinesByPrefix("`");
        collector.ignoreLinesByPrefix("input ");
        collector.ignoreLinesByPrefix("output ");
        collector.ignoreLinesByPrefix("inout ");
        collector.ignoreLinesByPrefix("wire ");
        collector.ignoreLinesByPrefix("reg ");
        collector.ignoreLinesByPrefix("logic ");
    }

    @Test
    void testPortAndSignalDeclarationFloodSuppression(@TempDir Path tempDir) throws IOException, ParsingException {
        Path busShell = tempDir.resolve("bus_shell.sv");
        Files.writeString(busShell, """
                module bus_shell (
                    input  logic        aclk,
                    input  logic        aresetn,
                    input  logic [31:0] awaddr,
                    input  logic        awvalid,
                    output logic        awready,
                    input  logic [31:0] wdata,
                    input  logic [3:0]  wstrb,
                    input  logic        wvalid,
                    output logic        wready
                );
                    logic [31:0] internal_a;
                    logic [31:0] internal_b;
                    wire         handshake_ok;
                    assign handshake_ok = awvalid & wvalid;
                endmodule
                """);

        List<TokenType> extracted = new SystemVerilogLanguage().parse(Set.of(busShell.toFile()), false).stream().map(Token::getType).toList();
        assertEquals(List.of(MODULE_BEGIN, PORT_LIST_BEGIN, PORT_LIST_END, CONTINUOUS_ASSIGN, NET_ASSIGNMENT, MODULE_END, SharedTokenType.FILE_END),
                extracted, "Verbose port and internal signal declarations must collapse cleanly without token flooding.");
    }

    @Test
    void testVerilog2001AndSystemVerilogEquivalence(@TempDir Path tempDir) throws IOException, ParsingException {
        Path verilogFile = tempDir.resolve("fsm_v2001.v");
        Files.writeString(verilogFile, """
                module fsm(input wire clk, input wire rst_n, input wire go, output reg done);
                    reg [1:0] state, next_state;
                    always @(posedge clk or negedge rst_n) begin
                        if (!rst_n) state <= 2'b00;
                        else state <= next_state;
                    end
                    always @(*) begin
                        case (state)
                            2'b00: next_state = go ? 2'b01 : 2'b00;
                            default: next_state = 2'b00;
                        endcase
                        done = (state == 2'b01);
                    end
                endmodule
                """);

        Path svFile = tempDir.resolve("fsm_sv.sv");
        Files.writeString(svFile, """
                module fsm_obf(input logic clock_i, input logic reset_ni, input logic start_i, output logic finish_o);
                    logic [1:0] cur_s, nxt_s;
                    always_ff @(posedge clock_i or negedge reset_ni) begin
                        $display("trace state=%d", cur_s);
                        if (!reset_ni) cur_s <= 2'b00;
                        else cur_s <= nxt_s;
                    end
                    always_comb begin
                        $monitor("nxt=%d", nxt_s);
                        unique casez (cur_s)
                            2'b00: nxt_s = start_i ? 2'b01 : 2'b00;
                            default: nxt_s = 2'b00;
                        endcase
                        finish_o = (cur_s == 2'b01);
                    end
                endmodule
                """);

        VerilogLanguage verilog = new VerilogLanguage();
        SystemVerilogLanguage sv = new SystemVerilogLanguage();

        List<TokenType> verilogTokens = verilog.parse(Set.of(verilogFile.toFile()), false).stream().map(Token::getType).toList();
        List<TokenType> svTokens = sv.parse(Set.of(svFile.toFile()), false).stream().map(Token::getType).toList();

        assertEquals(verilogTokens, svTokens, "Equivalent Verilog-2001 and SystemVerilog FSMs with debug prints should yield identical tokens.");
    }

    @Test
    void testLinePreservingMacroExpansion(@TempDir Path tempDir) throws IOException, ParsingException {
        Path header = tempDir.resolve("defs.svh");
        Files.writeString(header, """
                `define MUX_EXPR (sel ? (a << 2) : {b, c})
                """);

        Path rtl = tempDir.resolve("datapath.sv");
        Files.writeString(rtl, """
                `include "defs.svh"
                module datapath(input logic sel, input logic [7:0] a, b, c, output logic [7:0] y);
                    // comment before macro
                    assign y = `MUX_EXPR;
                endmodule
                """);

        List<Token> tokens = new SystemVerilogLanguage().parse(Set.of(header.toFile(), rtl.toFile()), false);
        List<Token> muxTokens = tokens.stream().filter(token -> token.getType() == TERNARY_MUX).toList();
        assertEquals(1, muxTokens.size(), "Macro-hidden ternary mux should be expanded and extracted.");
        assertEquals(4, muxTokens.getFirst().getStartLine(), "Expanded macro token must preserve original line 4.");
        assertTrue(tokens.stream().anyMatch(token -> token.getType() == SHIFT_OP && token.getStartLine() == 4));
        assertTrue(tokens.stream().anyMatch(token -> token.getType() == CONCATENATION && token.getStartLine() == 4));
    }

    @Test
    void testConcurrentModuleItemNormalization(@TempDir Path tempDir) throws IOException, ParsingException {
        Path original = tempDir.resolve("orig.sv");
        Files.writeString(original, """
                module alu_pipe(input logic clk, input logic s, input logic [7:0] a, b, output logic [7:0] y);
                    logic [7:0] mux_w, sh_w;
                    assign mux_w = s ? a : b;
                    assign sh_w = mux_w << 1;
                    always_ff @(posedge clk) begin
                        y <= sh_w;
                    end
                endmodule
                """);

        Path reordered = tempDir.resolve("reordered.sv");
        Files.writeString(reordered, """
                module alu_pipe_copy(input logic clk_i, input logic sel_i, input logic [7:0] x1, x2, output logic [7:0] res_o);
                    logic [7:0] tmp_m, tmp_s, unused_wire_a, unused_wire_b;
                    always @(posedge clk_i) begin
                        res_o <= tmp_s;
                    end
                    assign tmp_s = tmp_m << 1;
                    assign tmp_m = sel_i ? x1 : x2;
                endmodule
                """);

        SystemVerilogLanguage language = new SystemVerilogLanguage();
        List<TokenType> normOrig = language.parse(Set.of(original.toFile()), true).stream().map(Token::getType).toList();
        List<TokenType> normReordered = language.parse(Set.of(reordered.toFile()), true).stream().map(Token::getType).toList();

        assertEquals(normOrig, normReordered, "Normalized token stream must be invariant to concurrent assign/always reordering.");
    }
}
