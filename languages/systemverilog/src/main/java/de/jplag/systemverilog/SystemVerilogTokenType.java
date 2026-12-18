package de.jplag.systemverilog;

import de.jplag.TokenType;

/**
 * Hardware-oriented token types for Verilog (IEEE 1364) and SystemVerilog (IEEE 1800).
 */
public enum SystemVerilogTokenType implements TokenType {
    // Design units and hierarchy
    MODULE_BEGIN("MODULE{"),
    MODULE_END("}MODULE"),
    INTERFACE_BEGIN("INTERFACE{"),
    INTERFACE_END("}INTERFACE"),
    PACKAGE_BEGIN("PACKAGE{"),
    PACKAGE_END("}PACKAGE"),
    PROGRAM_BEGIN("PROGRAM{"),
    PROGRAM_END("}PROGRAM"),
    PORT_LIST_BEGIN("PORTS("),
    PORT_LIST_END(")PORTS"),
    PARAMETER_DECLARATION("PARAM"),
    MODPORT_DECLARATION("MODPORT"),
    GENERATE_BEGIN("GENERATE{"),
    GENERATE_END("}GENERATE"),
    GENERATE_FOR("GEN_FOR"),
    GENERATE_IF("GEN_IF"),
    GENERATE_CASE("GEN_CASE"),
    MODULE_INSTANTIATION_BEGIN("INST{"),
    MODULE_INSTANTIATION_END("}INST"),
    GATE_INSTANTIATION("GATE_INST"),

    // Concurrent processes and timing sensitivity
    ALWAYS_COMB_BEGIN("ALWAYS_COMB{"),
    ALWAYS_COMB_END("}ALWAYS_COMB"),
    ALWAYS_SEQ_BEGIN("ALWAYS_SEQ{"),
    ALWAYS_SEQ_END("}ALWAYS_SEQ"),
    ALWAYS_LATCH_BEGIN("ALWAYS_LATCH{"),
    ALWAYS_LATCH_END("}ALWAYS_LATCH"),
    INITIAL_BEGIN("INITIAL{"),
    INITIAL_END("}INITIAL"),
    FINAL_BEGIN("FINAL{"),
    FINAL_END("}FINAL"),
    POSEDGE("POSEDGE"),
    NEGEDGE("NEGEDGE"),

    // Behavioral blocks and control flow
    SEQ_BLOCK_BEGIN("BEGIN{"),
    SEQ_BLOCK_END("}END"),
    PAR_BLOCK_BEGIN("FORK{"),
    PAR_BLOCK_END("}JOIN"),
    IF_STATEMENT("IF"),
    ELSE_STATEMENT("ELSE"),
    CASE_BEGIN("CASE{"),
    CASE_END("}CASE"),
    CASE_ITEM("CASE_ITEM"),
    LOOP_BEGIN("LOOP{"),
    LOOP_END("}LOOP"),
    RETURN("RETURN"),
    BREAK("BREAK"),
    CONTINUE("CONTINUE"),

    // Assignments and high-entropy combinational dataflow operators
    CONTINUOUS_ASSIGN_BEGIN("ASSIGN{"),
    CONTINUOUS_ASSIGN_END("}ASSIGN"),
    NET_ASSIGNMENT("NET_ASSIGN"),
    BLOCKING_ASSIGN("BLOCK_ASSIGN"),
    NONBLOCKING_ASSIGN("NONBLOCK_ASSIGN"),
    PROCEDURAL_CONT_ASSIGN("PROC_ASSIGN"),
    TERNARY_MUX("MUX?:"),
    CONCATENATION("CONCAT{}"),
    ADD_OP("ADD"),
    SUB_OP("SUB"),
    MUL_DIV_MOD_OP("MUL_DIV"),
    SHIFT_OP("SHIFT"),
    BITWISE_AND_OP("BIT_AND"),
    BITWISE_OR_OP("BIT_OR"),
    BITWISE_XOR_OP("BIT_XOR"),
    UNARY_REDUCTION_OP("UNARY_RED"),
    EQUALITY_OP("EQ_CMP"),
    RELATIONAL_OP("REL_CMP"),
    LOGICAL_OP("LOGIC_OP"),

    // Verification, OOP, and rich types
    CLASS_BEGIN("CLASS{"),
    CLASS_END("}CLASS"),
    FUNCTION_BEGIN("FUNC{"),
    FUNCTION_END("}FUNC"),
    TASK_BEGIN("TASK{"),
    TASK_END("}TASK"),
    CONSTRAINT_BEGIN("CONSTRAINT{"),
    CONSTRAINT_END("}CONSTRAINT"),
    TYPEDEF_DECLARATION("TYPEDEF"),
    STRUCT_UNION_TYPE("STRUCT_UNION"),
    ENUM_TYPE("ENUM"),
    SUBROUTINE_CALL("CALL"),
    ASSERTION("ASSERT"),
    COVERGROUP_BEGIN("COVERGROUP{"),
    COVERGROUP_END("}COVERGROUP");

    private final String description;

    SystemVerilogTokenType(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return this.description;
    }
}
