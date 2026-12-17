package de.jplag.systemverilog;

import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ASSERTION;
import static de.jplag.systemverilog.SystemVerilogTokenType.BLOCKING_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.BREAK;
import static de.jplag.systemverilog.SystemVerilogTokenType.CASE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.CASE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.CASE_ITEM;
import static de.jplag.systemverilog.SystemVerilogTokenType.CLASS_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.CLASS_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONCATENATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONSTRAINT_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONSTRAINT_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUE;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ELSE_STATEMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.ENUM_TYPE;
import static de.jplag.systemverilog.SystemVerilogTokenType.FINAL_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.FINAL_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.FUNCTION_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.FUNCTION_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.GATE_INSTANTIATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_CASE;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_FOR;
import static de.jplag.systemverilog.SystemVerilogTokenType.GENERATE_IF;
import static de.jplag.systemverilog.SystemVerilogTokenType.IF_STATEMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.INITIAL_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.INITIAL_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.INTERFACE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.INTERFACE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.LOOP_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.LOOP_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODPORT_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.NEGEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.NET_ASSIGNMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.NONBLOCKING_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PACKAGE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PACKAGE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.PARAMETER_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PAR_BLOCK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PAR_BLOCK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_CONNECTION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.POSEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROCEDURAL_CONT_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROGRAM_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROGRAM_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.RETURN;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.SHIFT_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.STRUCT_UNION_TYPE;
import static de.jplag.systemverilog.SystemVerilogTokenType.SUBROUTINE_CALL;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.TERNARY_MUX;
import static de.jplag.systemverilog.SystemVerilogTokenType.TYPEDEF_DECLARATION;

import java.util.Set;

import de.jplag.antlr.AbstractAntlrListener;
import de.jplag.systemverilog.grammar.SystemVerilogLexer;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Always_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Blocking_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Case_generate_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Case_inside_itemContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Case_itemContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Case_pattern_itemContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Case_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Class_constructor_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Class_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.ConcatenationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Concurrent_assertion_itemContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Conditional_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Constraint_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Continuous_assignContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Covergroup_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Data_typeContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Edge_identifierContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Event_controlContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Final_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Function_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Gate_instantiationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Generate_regionContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Hierarchical_instanceContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.If_generate_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Immediate_assertion_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Initial_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Interface_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Jump_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.List_of_port_declarationsContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Local_parameter_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Loop_generate_constructContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Loop_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Modport_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Module_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Multiple_concatenationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Named_port_connectionContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Net_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Nonblocking_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Operator_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Ordered_port_connectionContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Package_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Par_blockContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Parameter_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Procedural_continuous_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Program_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Seq_blockContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Struct_unionContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Subroutine_call_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.System_tf_callContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Task_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Type_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Udp_instantiationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Variable_assignmentContext;

/**
 * Extracts hardware-oriented structural tokens from Verilog and SystemVerilog parse trees.
 * <p>
 * Key anti-obfuscation and false-positive mitigation rules:
 * <ul>
 * <li>Collapses verbose port declaration lists into a single {@code PORT_LIST_BEGIN/END} boundary pair and ignores raw
 * net/variable signal declarations to prevent boilerplate bus interfaces from inflating similarity.</li>
 * <li>Unifies equivalent Verilog-2001 and SystemVerilog process constructs (e.g., {@code always @(*)} with
 * {@code always_comb}, and edge-sensitive {@code always @(posedge clk)} with {@code always_ff}).</li>
 * <li>Preserves combinational dataflow structure ({@code ?:}, concatenations, shifts) while filtering out debug display
 * system tasks ({@code $display}, {@code $monitor}, etc.).</li>
 * </ul>
 */
public class SystemVerilogListener extends AbstractAntlrListener {
    private static final Set<String> IGNORED_DEBUG_SYSTEM_TASKS = Set.of("$display", "$displayb", "$displayh", "$displayo", "$write", "$writeb",
            "$writeh", "$writeo", "$strobe", "$strobeb", "$strobeh", "$strobeo", "$monitor", "$monitorb", "$monitorh", "$monitoro", "$monitoron",
            "$monitoroff", "$info", "$warning");

    /**
     * Creates a new listener with all hardware and verification token extraction rules registered.
     */
    public SystemVerilogListener() {
        registerDesignUnitsAndHierarchy();
        registerConcurrentProcesses();
        registerBehavioralControlFlow();
        registerAssignmentsAndDataflow();
        registerVerificationAndTypes();
    }

    private void registerDesignUnitsAndHierarchy() {
        visit(Module_declarationContext.class, ctx -> ctx.EXTERN() == null).map(MODULE_BEGIN, MODULE_END);
        visit(Module_declarationContext.class, ctx -> ctx.EXTERN() != null).mapRange(MODULE_BEGIN);

        visit(Interface_declarationContext.class, ctx -> ctx.EXTERN() == null).map(INTERFACE_BEGIN, INTERFACE_END);
        visit(Package_declarationContext.class).map(PACKAGE_BEGIN, PACKAGE_END);
        visit(Program_declarationContext.class, ctx -> ctx.EXTERN() == null).map(PROGRAM_BEGIN, PROGRAM_END);

        visit(List_of_port_declarationsContext.class).map(PORT_LIST_BEGIN, PORT_LIST_END);
        visit(Parameter_declarationContext.class).mapRange(PARAMETER_DECLARATION);
        visit(Local_parameter_declarationContext.class).mapRange(PARAMETER_DECLARATION);
        visit(Modport_declarationContext.class).mapRange(MODPORT_DECLARATION);

        visit(Generate_regionContext.class).map(GENERATE_BEGIN, GENERATE_END);
        visit(Loop_generate_constructContext.class).mapEnter(GENERATE_FOR);
        visit(If_generate_constructContext.class).mapEnter(GENERATE_IF);
        visit(Case_generate_constructContext.class).mapEnter(GENERATE_CASE);

        visit(Hierarchical_instanceContext.class).mapEnter(MODULE_INSTANTIATION);
        visit(Named_port_connectionContext.class).mapRange(PORT_CONNECTION);
        visit(Ordered_port_connectionContext.class, ctx -> ctx.expression() != null).mapRange(PORT_CONNECTION);
        visit(Gate_instantiationContext.class).mapRange(GATE_INSTANTIATION);
        visit(Udp_instantiationContext.class).mapRange(GATE_INSTANTIATION);
    }

    private void registerConcurrentProcesses() {
        visit(Always_constructContext.class, SystemVerilogListener::isSequentialAlways).map(ALWAYS_SEQ_BEGIN, ALWAYS_SEQ_END);
        visit(Always_constructContext.class, SystemVerilogListener::isLatchAlways).map(ALWAYS_LATCH_BEGIN, ALWAYS_LATCH_END);
        visit(Always_constructContext.class, SystemVerilogListener::isCombinationalAlways).map(ALWAYS_COMB_BEGIN, ALWAYS_COMB_END);

        visit(Initial_constructContext.class).map(INITIAL_BEGIN, INITIAL_END);
        visit(Final_constructContext.class).map(FINAL_BEGIN, FINAL_END);

        visit(Edge_identifierContext.class, ctx -> ctx.POSEDGE() != null).mapRange(POSEDGE);
        visit(Edge_identifierContext.class, ctx -> ctx.NEGEDGE() != null).mapRange(NEGEDGE);
    }

    private void registerBehavioralControlFlow() {
        visit(Seq_blockContext.class).map(SEQ_BLOCK_BEGIN, SEQ_BLOCK_END);
        visit(Par_blockContext.class).map(PAR_BLOCK_BEGIN, PAR_BLOCK_END);

        visit(Conditional_statementContext.class).mapEnter(IF_STATEMENT);
        visit(SystemVerilogLexer.ELSE).map(ELSE_STATEMENT);

        visit(Case_statementContext.class).map(CASE_BEGIN, CASE_END);
        visit(Case_itemContext.class).mapEnter(CASE_ITEM);
        visit(Case_inside_itemContext.class).mapEnter(CASE_ITEM);
        visit(Case_pattern_itemContext.class).mapEnter(CASE_ITEM);

        visit(Loop_statementContext.class).map(LOOP_BEGIN, LOOP_END);

        visit(Jump_statementContext.class, ctx -> ctx.RETURN() != null).mapRange(RETURN);
        visit(Jump_statementContext.class, ctx -> ctx.BREAK() != null).mapRange(BREAK);
        visit(Jump_statementContext.class, ctx -> ctx.CONTINUE() != null).mapRange(CONTINUE);
    }

    private void registerAssignmentsAndDataflow() {
        visit(Continuous_assignContext.class).mapEnter(CONTINUOUS_ASSIGN);
        visit(Net_assignmentContext.class).mapRange(NET_ASSIGNMENT);
        visit(Variable_assignmentContext.class, ctx -> hasAncestor(ctx, Continuous_assignContext.class)).mapRange(NET_ASSIGNMENT);

        visit(Blocking_assignmentContext.class).mapRange(BLOCKING_ASSIGN);
        visit(Operator_assignmentContext.class, ctx -> !(ctx.getParent() instanceof Blocking_assignmentContext)).mapRange(BLOCKING_ASSIGN);
        visit(Nonblocking_assignmentContext.class).mapRange(NONBLOCKING_ASSIGN);
        visit(Procedural_continuous_assignmentContext.class).mapRange(PROCEDURAL_CONT_ASSIGN);

        visit(SystemVerilogLexer.QM).map(TERNARY_MUX);
        visit(Multiple_concatenationContext.class).mapEnter(CONCATENATION);
        visit(ConcatenationContext.class, ctx -> !(ctx.getParent() instanceof Multiple_concatenationContext)).mapEnter(CONCATENATION);

        visit(SystemVerilogLexer.LTLT).map(SHIFT_OP);
        visit(SystemVerilogLexer.GTGT).map(SHIFT_OP);
        visit(SystemVerilogLexer.LTLTLT).map(SHIFT_OP);
        visit(SystemVerilogLexer.GTGTGT).map(SHIFT_OP);
    }

    private void registerVerificationAndTypes() {
        visit(Class_declarationContext.class).map(CLASS_BEGIN, CLASS_END);
        visit(Function_declarationContext.class).map(FUNCTION_BEGIN, FUNCTION_END);
        visit(Class_constructor_declarationContext.class).map(FUNCTION_BEGIN, FUNCTION_END);
        visit(Task_declarationContext.class).map(TASK_BEGIN, TASK_END);
        visit(Constraint_declarationContext.class).map(CONSTRAINT_BEGIN, CONSTRAINT_END);

        visit(Type_declarationContext.class).mapEnter(TYPEDEF_DECLARATION);
        visit(Struct_unionContext.class).mapRange(STRUCT_UNION_TYPE);
        visit(Data_typeContext.class, ctx -> ctx.ENUM() != null).mapEnter(ENUM_TYPE);

        visit(Subroutine_call_statementContext.class, ctx -> !isIgnoredDebugCall(ctx)).mapRange(SUBROUTINE_CALL);

        visit(Concurrent_assertion_itemContext.class).mapRange(ASSERTION);
        visit(Immediate_assertion_statementContext.class).mapRange(ASSERTION);
        visit(Covergroup_declarationContext.class).map(COVERGROUP_BEGIN, COVERGROUP_END);
    }

    private static boolean isSequentialAlways(Always_constructContext ctx) {
        if (ctx.always_keyword().ALWAYS_FF() != null) {
            return true;
        }
        if (ctx.always_keyword().ALWAYS() == null) {
            return false;
        }
        Event_controlContext eventControl = getDescendant(ctx.statement(), Event_controlContext.class);
        return eventControl != null && getDescendant(eventControl, Edge_identifierContext.class) != null;
    }

    private static boolean isLatchAlways(Always_constructContext ctx) {
        return ctx.always_keyword().ALWAYS_LATCH() != null;
    }

    private static boolean isCombinationalAlways(Always_constructContext ctx) {
        return !isLatchAlways(ctx) && !isSequentialAlways(ctx);
    }

    private static boolean isIgnoredDebugCall(Subroutine_call_statementContext ctx) {
        System_tf_callContext systemCall = getDescendant(ctx, System_tf_callContext.class);
        if (systemCall == null || systemCall.system_tf_identifier() == null) {
            return false;
        }
        String taskName = systemCall.system_tf_identifier().getText().toLowerCase();
        return IGNORED_DEBUG_SYSTEM_TASKS.contains(taskName);
    }
}
