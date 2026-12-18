package de.jplag.systemverilog;

import static de.jplag.systemverilog.SystemVerilogTokenType.ADD_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_COMB_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_LATCH_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.ALWAYS_SEQ_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ASSERTION;
import static de.jplag.systemverilog.SystemVerilogTokenType.BITWISE_AND_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.BITWISE_OR_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.BITWISE_XOR_OP;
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
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.CONTINUOUS_ASSIGN_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.COVERGROUP_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.ELSE_STATEMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.ENUM_TYPE;
import static de.jplag.systemverilog.SystemVerilogTokenType.EQUALITY_OP;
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
import static de.jplag.systemverilog.SystemVerilogTokenType.LOGICAL_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.LOOP_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.LOOP_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODPORT_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.MODULE_INSTANTIATION_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.MUL_DIV_MOD_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.NEGEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.NET_ASSIGNMENT;
import static de.jplag.systemverilog.SystemVerilogTokenType.NONBLOCKING_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PACKAGE_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PACKAGE_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.PARAMETER_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.PAR_BLOCK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PAR_BLOCK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PORT_LIST_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.POSEDGE;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROCEDURAL_CONT_ASSIGN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROGRAM_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.PROGRAM_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.RELATIONAL_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.RETURN;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.SEQ_BLOCK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.SHIFT_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.STRUCT_UNION_TYPE;
import static de.jplag.systemverilog.SystemVerilogTokenType.SUBROUTINE_CALL;
import static de.jplag.systemverilog.SystemVerilogTokenType.SUB_OP;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_BEGIN;
import static de.jplag.systemverilog.SystemVerilogTokenType.TASK_END;
import static de.jplag.systemverilog.SystemVerilogTokenType.TERNARY_MUX;
import static de.jplag.systemverilog.SystemVerilogTokenType.TYPEDEF_DECLARATION;
import static de.jplag.systemverilog.SystemVerilogTokenType.UNARY_REDUCTION_OP;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

import de.jplag.Token;
import de.jplag.TokenType;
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
import de.jplag.systemverilog.grammar.SystemVerilogParser.ExpressionContext;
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
import de.jplag.systemverilog.grammar.SystemVerilogParser.Net_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Nonblocking_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Operator_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Package_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Par_blockContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Parameter_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Procedural_continuous_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Procedural_timing_controlContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Procedural_timing_control_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Program_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Seq_blockContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.StatementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Statement_itemContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Struct_unionContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Subroutine_call_statementContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.System_tf_callContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Task_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Type_declarationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Udp_instantiationContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Unary_operatorContext;
import de.jplag.systemverilog.grammar.SystemVerilogParser.Variable_assignmentContext;
import de.jplag.systemverilog.grammar.SystemVerilogParserBaseListener;

/**
 * Direct $O(1)$-dispatch ANTLR4 parse tree listener extracting high-entropy hardware tokens from Verilog and
 * SystemVerilog parse trees.
 * <p>
 * Designed for high-throughput batch plagiarism detection:
 * <ul>
 * <li>Uses generated virtual dispatch ({@link SystemVerilogParserBaseListener}) instead of per-node linear predicate
 * streams.</li>
 * <li>Folds submodule port connections ({@code INST{ ... }INST}), coalesces consecutive {@code parameter/localparam}
 * tables, and caps long homogeneous runs of identical-signature {@code case} decoder rows, repetitive wire-slice
 * {@code assign} lines, and operator-free register reset assignments to prevent low-entropy hash collisions in Greedy
 * String Tiling.</li>
 * <li>Extracts fine-grained combinational and behavioral datapath operators (arithmetic, bitwise, shift, mux,
 * concatenation, comparison, logical, reduction) exclusively inside executable {@link ExpressionContext} nodes so
 * signal width declarations ({@code logic [WIDTH-1:0]}) stay noise-free.</li>
 * </ul>
 */
final class SystemVerilogListener extends SystemVerilogParserBaseListener {
    private static final int MAX_HOMOGENEOUS_SPAN_TOKENS = 8;
    private static final int MAX_CONSECUTIVE_IDENTICAL_CASE_ARMS = 3;
    private static final int MAX_CONSECUTIVE_IDENTICAL_CONT_ASSIGNS = 3;
    private static final int MAX_CONSECUTIVE_BARE_SEQ_ASSIGNS = 3;

    private static final Set<String> IGNORED_DEBUG_SYSTEM_TASKS = Set.of("$display", "$displayb", "$displayh", "$displayo", "$write", "$writeb",
            "$writeh", "$writeo", "$strobe", "$strobeb", "$strobeh", "$strobeo", "$monitor", "$monitorb", "$monitorh", "$monitoro", "$monitoron",
            "$monitoroff", "$info", "$warning");

    private final File currentFile;
    private final List<Token> tokens;
    private final Deque<SystemVerilogTokenType> alwaysEndStack = new ArrayDeque<>();
    private final Deque<CaseBlockState> caseStateStack = new ArrayDeque<>();
    private final Deque<SeqBlockState> seqBlockStack = new ArrayDeque<>();

    private int continuousAssignDepth;
    private int currentContAssignStartIndex;
    private int lastContAssignSignature;
    private int lastContAssignSize = -1;
    private int identicalContAssignStreak;

    SystemVerilogListener(File currentFile, List<Token> tokens) {
        this.currentFile = currentFile;
        this.tokens = tokens;
    }

    // --- Design units and hierarchy ---

    @Override
    public void enterModule_declaration(Module_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() != null) {
            addRange(MODULE_BEGIN, ctx);
        } else {
            addEnter(MODULE_BEGIN, ctx);
        }
    }

    @Override
    public void exitModule_declaration(Module_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() == null) {
            addExit(MODULE_END, ctx);
        }
    }

    @Override
    public void enterInterface_declaration(Interface_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() == null) {
            addEnter(INTERFACE_BEGIN, ctx);
        }
    }

    @Override
    public void exitInterface_declaration(Interface_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() == null) {
            addExit(INTERFACE_END, ctx);
        }
    }

    @Override
    public void enterPackage_declaration(Package_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(PACKAGE_BEGIN, ctx);
    }

    @Override
    public void exitPackage_declaration(Package_declarationContext ctx) {
        resetContAssignStreak();
        addExit(PACKAGE_END, ctx);
    }

    @Override
    public void enterProgram_declaration(Program_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() == null) {
            addEnter(PROGRAM_BEGIN, ctx);
        }
    }

    @Override
    public void exitProgram_declaration(Program_declarationContext ctx) {
        resetContAssignStreak();
        if (ctx.EXTERN() == null) {
            addExit(PROGRAM_END, ctx);
        }
    }

    @Override
    public void enterList_of_port_declarations(List_of_port_declarationsContext ctx) {
        resetContAssignStreak();
        addEnter(PORT_LIST_BEGIN, ctx);
    }

    @Override
    public void exitList_of_port_declarations(List_of_port_declarationsContext ctx) {
        addExit(PORT_LIST_END, ctx);
    }

    @Override
    public void enterParameter_declaration(Parameter_declarationContext ctx) {
        resetContAssignStreak();
        addCoalescedParameter(ctx);
    }

    @Override
    public void enterLocal_parameter_declaration(Local_parameter_declarationContext ctx) {
        resetContAssignStreak();
        addCoalescedParameter(ctx);
    }

    @Override
    public void enterModport_declaration(Modport_declarationContext ctx) {
        resetContAssignStreak();
        addRange(MODPORT_DECLARATION, ctx);
    }

    @Override
    public void enterGenerate_region(Generate_regionContext ctx) {
        resetContAssignStreak();
        addEnter(GENERATE_BEGIN, ctx);
    }

    @Override
    public void exitGenerate_region(Generate_regionContext ctx) {
        resetContAssignStreak();
        addExit(GENERATE_END, ctx);
    }

    @Override
    public void enterLoop_generate_construct(Loop_generate_constructContext ctx) {
        resetContAssignStreak();
        addEnter(GENERATE_FOR, ctx);
    }

    @Override
    public void enterIf_generate_construct(If_generate_constructContext ctx) {
        resetContAssignStreak();
        addEnter(GENERATE_IF, ctx);
    }

    @Override
    public void enterCase_generate_construct(Case_generate_constructContext ctx) {
        resetContAssignStreak();
        addEnter(GENERATE_CASE, ctx);
    }

    @Override
    public void enterHierarchical_instance(Hierarchical_instanceContext ctx) {
        resetContAssignStreak();
        addEnter(MODULE_INSTANTIATION_BEGIN, ctx);
    }

    @Override
    public void exitHierarchical_instance(Hierarchical_instanceContext ctx) {
        addExit(MODULE_INSTANTIATION_END, ctx);
    }

    @Override
    public void enterGate_instantiation(Gate_instantiationContext ctx) {
        resetContAssignStreak();
        addRange(GATE_INSTANTIATION, ctx);
    }

    @Override
    public void enterUdp_instantiation(Udp_instantiationContext ctx) {
        resetContAssignStreak();
        addRange(GATE_INSTANTIATION, ctx);
    }

    // --- Concurrent processes and timing sensitivity ---

    @Override
    public void enterAlways_construct(Always_constructContext ctx) {
        resetContAssignStreak();
        if (ctx.always_keyword() != null && ctx.always_keyword().ALWAYS_LATCH() != null) {
            addEnter(ALWAYS_LATCH_BEGIN, ctx);
            alwaysEndStack.push(ALWAYS_LATCH_END);
        } else if (isSequentialAlwaysShallow(ctx)) {
            addEnter(ALWAYS_SEQ_BEGIN, ctx);
            alwaysEndStack.push(ALWAYS_SEQ_END);
        } else {
            addEnter(ALWAYS_COMB_BEGIN, ctx);
            alwaysEndStack.push(ALWAYS_COMB_END);
        }
    }

    @Override
    public void exitAlways_construct(Always_constructContext ctx) {
        SystemVerilogTokenType endType = alwaysEndStack.isEmpty() ? ALWAYS_COMB_END : alwaysEndStack.pop();
        addExit(endType, ctx);
    }

    @Override
    public void enterInitial_construct(Initial_constructContext ctx) {
        resetContAssignStreak();
        addEnter(INITIAL_BEGIN, ctx);
    }

    @Override
    public void exitInitial_construct(Initial_constructContext ctx) {
        addExit(INITIAL_END, ctx);
    }

    @Override
    public void enterFinal_construct(Final_constructContext ctx) {
        resetContAssignStreak();
        addEnter(FINAL_BEGIN, ctx);
    }

    @Override
    public void exitFinal_construct(Final_constructContext ctx) {
        addExit(FINAL_END, ctx);
    }

    @Override
    public void enterEdge_identifier(Edge_identifierContext ctx) {
        if (ctx.POSEDGE() != null) {
            addRange(POSEDGE, ctx);
        } else if (ctx.NEGEDGE() != null) {
            addRange(NEGEDGE, ctx);
        }
    }

    // --- Behavioral blocks and control flow ---

    @Override
    public void enterSeq_block(Seq_blockContext ctx) {
        resetCurrentSeqBareAssigns();
        addEnter(SEQ_BLOCK_BEGIN, ctx);
        seqBlockStack.push(new SeqBlockState());
    }

    @Override
    public void exitSeq_block(Seq_blockContext ctx) {
        if (!seqBlockStack.isEmpty()) {
            seqBlockStack.pop();
        }
        addExit(SEQ_BLOCK_END, ctx);
    }

    @Override
    public void enterPar_block(Par_blockContext ctx) {
        resetCurrentSeqBareAssigns();
        addEnter(PAR_BLOCK_BEGIN, ctx);
    }

    @Override
    public void exitPar_block(Par_blockContext ctx) {
        addExit(PAR_BLOCK_END, ctx);
    }

    @Override
    public void enterConditional_statement(Conditional_statementContext ctx) {
        resetCurrentSeqBareAssigns();
        addEnter(IF_STATEMENT, ctx);
    }

    @Override
    public void enterCase_statement(Case_statementContext ctx) {
        resetCurrentSeqBareAssigns();
        addEnter(CASE_BEGIN, ctx);
        caseStateStack.push(new CaseBlockState());
    }

    @Override
    public void exitCase_statement(Case_statementContext ctx) {
        if (!caseStateStack.isEmpty()) {
            caseStateStack.pop();
        }
        addExit(CASE_END, ctx);
    }

    @Override
    public void enterCase_item(Case_itemContext ctx) {
        beginCaseBranch(ctx);
    }

    @Override
    public void exitCase_item(Case_itemContext ctx) {
        endCaseBranch();
    }

    @Override
    public void enterCase_inside_item(Case_inside_itemContext ctx) {
        beginCaseBranch(ctx);
    }

    @Override
    public void exitCase_inside_item(Case_inside_itemContext ctx) {
        endCaseBranch();
    }

    @Override
    public void enterCase_pattern_item(Case_pattern_itemContext ctx) {
        beginCaseBranch(ctx);
    }

    @Override
    public void exitCase_pattern_item(Case_pattern_itemContext ctx) {
        endCaseBranch();
    }

    @Override
    public void enterLoop_statement(Loop_statementContext ctx) {
        resetCurrentSeqBareAssigns();
        addEnter(LOOP_BEGIN, ctx);
    }

    @Override
    public void exitLoop_statement(Loop_statementContext ctx) {
        addExit(LOOP_END, ctx);
    }

    @Override
    public void enterJump_statement(Jump_statementContext ctx) {
        resetCurrentSeqBareAssigns();
        if (ctx.RETURN() != null) {
            addRange(RETURN, ctx);
        } else if (ctx.BREAK() != null) {
            addRange(BREAK, ctx);
        } else if (ctx.CONTINUE() != null) {
            addRange(CONTINUE, ctx);
        }
    }

    // --- Assignments and combinational dataflow ---

    @Override
    public void enterContinuous_assign(Continuous_assignContext ctx) {
        if (continuousAssignDepth == 0) {
            currentContAssignStartIndex = tokens.size();
        }
        continuousAssignDepth++;
        addEnter(CONTINUOUS_ASSIGN_BEGIN, ctx);
    }

    @Override
    public void exitContinuous_assign(Continuous_assignContext ctx) {
        continuousAssignDepth = Math.max(0, continuousAssignDepth - 1);
        addExit(CONTINUOUS_ASSIGN_END, ctx);
        if (continuousAssignDepth == 0) {
            int spanSize = tokens.size() - currentContAssignStartIndex;
            if (spanSize >= 2 && spanSize <= MAX_HOMOGENEOUS_SPAN_TOKENS) {
                int sig = computeSpanSignature(tokens, currentContAssignStartIndex, tokens.size());
                if (sig == lastContAssignSignature && spanSize == lastContAssignSize) {
                    identicalContAssignStreak++;
                    if (identicalContAssignStreak > MAX_CONSECUTIVE_IDENTICAL_CONT_ASSIGNS) {
                        tokens.subList(currentContAssignStartIndex, tokens.size()).clear();
                    }
                    return;
                }
                lastContAssignSignature = sig;
                lastContAssignSize = spanSize;
                identicalContAssignStreak = 1;
            } else {
                resetContAssignStreak();
            }
        }
    }

    @Override
    public void enterNet_assignment(Net_assignmentContext ctx) {
        addRange(NET_ASSIGNMENT, ctx);
    }

    @Override
    public void enterVariable_assignment(Variable_assignmentContext ctx) {
        if (continuousAssignDepth > 0) {
            addRange(NET_ASSIGNMENT, ctx);
        }
    }

    @Override
    public void enterBlocking_assignment(Blocking_assignmentContext ctx) {
        markSeqAssignStart();
        addRange(BLOCKING_ASSIGN, ctx);
    }

    @Override
    public void exitBlocking_assignment(Blocking_assignmentContext ctx) {
        finishSeqAssign(BLOCKING_ASSIGN);
    }

    @Override
    public void enterOperator_assignment(Operator_assignmentContext ctx) {
        if (!(ctx.getParent() instanceof Blocking_assignmentContext)) {
            resetCurrentSeqBareAssigns();
            addRange(BLOCKING_ASSIGN, ctx);
        }
    }

    @Override
    public void enterNonblocking_assignment(Nonblocking_assignmentContext ctx) {
        markSeqAssignStart();
        addRange(NONBLOCKING_ASSIGN, ctx);
    }

    @Override
    public void exitNonblocking_assignment(Nonblocking_assignmentContext ctx) {
        finishSeqAssign(NONBLOCKING_ASSIGN);
    }

    @Override
    public void enterProcedural_continuous_assignment(Procedural_continuous_assignmentContext ctx) {
        resetCurrentSeqBareAssigns();
        addRange(PROCEDURAL_CONT_ASSIGN, ctx);
    }

    @Override
    public void enterMultiple_concatenation(Multiple_concatenationContext ctx) {
        addEnter(CONCATENATION, ctx);
    }

    @Override
    public void enterConcatenation(ConcatenationContext ctx) {
        if (!(ctx.getParent() instanceof Multiple_concatenationContext)) {
            addEnter(CONCATENATION, ctx);
        }
    }

    @Override
    public void enterUnary_operator(Unary_operatorContext ctx) {
        if (!(ctx.getParent() instanceof ExpressionContext)) {
            return;
        }
        org.antlr.v4.runtime.Token start = ctx.getStart();
        if (start == null) {
            return;
        }
        switch (start.getType()) {
            case SystemVerilogLexer.EM -> addTerminal(LOGICAL_OP, start);
            case SystemVerilogLexer.TI, SystemVerilogLexer.AM, SystemVerilogLexer.TIAM, SystemVerilogLexer.VL, SystemVerilogLexer.TIVL, SystemVerilogLexer.CA, SystemVerilogLexer.TICA, SystemVerilogLexer.CATI -> addTerminal(
                    UNARY_REDUCTION_OP, start);
            case SystemVerilogLexer.MI -> addTerminal(SUB_OP, start);
            default -> {
                // Unary '+' is a no-op sign prefix.
            }
        }
    }

    @Override
    public void visitTerminal(TerminalNode node) {
        org.antlr.v4.runtime.Token symbol = node.getSymbol();
        if (symbol == null) {
            return;
        }
        int tokenType = symbol.getType();
        if (tokenType == SystemVerilogLexer.ELSE) {
            resetCurrentSeqBareAssigns();
            addTerminal(ELSE_STATEMENT, symbol);
            return;
        }

        if (!(node.getParent() instanceof ExpressionContext)) {
            return;
        }

        SystemVerilogTokenType mappedOp = switch (tokenType) {
            case SystemVerilogLexer.QM -> TERNARY_MUX;
            case SystemVerilogLexer.PL -> ADD_OP;
            case SystemVerilogLexer.MI -> SUB_OP;
            case SystemVerilogLexer.AS, SystemVerilogLexer.SL, SystemVerilogLexer.MO, SystemVerilogLexer.ASAS -> MUL_DIV_MOD_OP;
            case SystemVerilogLexer.LTLT, SystemVerilogLexer.GTGT, SystemVerilogLexer.LTLTLT, SystemVerilogLexer.GTGTGT -> SHIFT_OP;
            case SystemVerilogLexer.AM -> BITWISE_AND_OP;
            case SystemVerilogLexer.VL -> BITWISE_OR_OP;
            case SystemVerilogLexer.CA, SystemVerilogLexer.CATI, SystemVerilogLexer.TICA -> BITWISE_XOR_OP;
            case SystemVerilogLexer.EQEQ, SystemVerilogLexer.EMEQ, SystemVerilogLexer.EQEQEQ, SystemVerilogLexer.EMEQEQ, SystemVerilogLexer.EQEQQM, SystemVerilogLexer.EMEQQM, SystemVerilogLexer.INSIDE -> EQUALITY_OP;
            case SystemVerilogLexer.LT, SystemVerilogLexer.LTEQ, SystemVerilogLexer.GT, SystemVerilogLexer.GTEQ -> RELATIONAL_OP;
            case SystemVerilogLexer.AMAM, SystemVerilogLexer.VLVL, SystemVerilogLexer.MIGT, SystemVerilogLexer.LTMIGT -> LOGICAL_OP;
            default -> null;
        };
        if (mappedOp != null) {
            addTerminal(mappedOp, symbol);
        }
    }

    // --- Verification, OOP, and rich types ---

    @Override
    public void enterClass_declaration(Class_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(CLASS_BEGIN, ctx);
    }

    @Override
    public void exitClass_declaration(Class_declarationContext ctx) {
        addExit(CLASS_END, ctx);
    }

    @Override
    public void enterFunction_declaration(Function_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(FUNCTION_BEGIN, ctx);
    }

    @Override
    public void exitFunction_declaration(Function_declarationContext ctx) {
        addExit(FUNCTION_END, ctx);
    }

    @Override
    public void enterClass_constructor_declaration(Class_constructor_declarationContext ctx) {
        addEnter(FUNCTION_BEGIN, ctx);
    }

    @Override
    public void exitClass_constructor_declaration(Class_constructor_declarationContext ctx) {
        addExit(FUNCTION_END, ctx);
    }

    @Override
    public void enterTask_declaration(Task_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(TASK_BEGIN, ctx);
    }

    @Override
    public void exitTask_declaration(Task_declarationContext ctx) {
        addExit(TASK_END, ctx);
    }

    @Override
    public void enterConstraint_declaration(Constraint_declarationContext ctx) {
        addEnter(CONSTRAINT_BEGIN, ctx);
    }

    @Override
    public void exitConstraint_declaration(Constraint_declarationContext ctx) {
        addExit(CONSTRAINT_END, ctx);
    }

    @Override
    public void enterType_declaration(Type_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(TYPEDEF_DECLARATION, ctx);
    }

    @Override
    public void enterStruct_union(Struct_unionContext ctx) {
        addRange(STRUCT_UNION_TYPE, ctx);
    }

    @Override
    public void enterData_type(Data_typeContext ctx) {
        if (ctx.ENUM() != null) {
            addEnter(ENUM_TYPE, ctx);
        }
    }

    @Override
    public void enterSubroutine_call_statement(Subroutine_call_statementContext ctx) {
        if (!isIgnoredDebugCall(ctx)) {
            resetCurrentSeqBareAssigns();
            addRange(SUBROUTINE_CALL, ctx);
        }
    }

    @Override
    public void enterConcurrent_assertion_item(Concurrent_assertion_itemContext ctx) {
        resetContAssignStreak();
        resetCurrentSeqBareAssigns();
        addRange(ASSERTION, ctx);
    }

    @Override
    public void enterImmediate_assertion_statement(Immediate_assertion_statementContext ctx) {
        resetCurrentSeqBareAssigns();
        addRange(ASSERTION, ctx);
    }

    @Override
    public void enterCovergroup_declaration(Covergroup_declarationContext ctx) {
        resetContAssignStreak();
        addEnter(COVERGROUP_BEGIN, ctx);
    }

    @Override
    public void exitCovergroup_declaration(Covergroup_declarationContext ctx) {
        addExit(COVERGROUP_END, ctx);
    }

    // --- Helper methods ---

    private void resetContAssignStreak() {
        lastContAssignSignature = 0;
        lastContAssignSize = -1;
        identicalContAssignStreak = 0;
    }

    private void markSeqAssignStart() {
        if (!seqBlockStack.isEmpty()) {
            seqBlockStack.peek().assignStartIndex = tokens.size();
        }
    }

    private void finishSeqAssign(SystemVerilogTokenType assignType) {
        if (seqBlockStack.isEmpty()) {
            return;
        }
        SeqBlockState state = seqBlockStack.peek();
        int emitted = tokens.size() - state.assignStartIndex;
        if (emitted == 1 && tokens.get(state.assignStartIndex).getType() == assignType) {
            if (state.lastBareAssignType == assignType) {
                state.bareAssignStreak++;
                if (state.bareAssignStreak > MAX_CONSECUTIVE_BARE_SEQ_ASSIGNS) {
                    tokens.removeLast();
                }
            } else {
                state.lastBareAssignType = assignType;
                state.bareAssignStreak = 1;
            }
        } else {
            state.reset();
        }
    }

    private void resetCurrentSeqBareAssigns() {
        if (!seqBlockStack.isEmpty()) {
            seqBlockStack.peek().reset();
        }
    }

    private void addCoalescedParameter(ParserRuleContext ctx) {
        if (!tokens.isEmpty() && tokens.getLast().getType() == PARAMETER_DECLARATION) {
            return;
        }
        addRange(PARAMETER_DECLARATION, ctx);
    }

    private void beginCaseBranch(ParserRuleContext ctx) {
        resetCurrentSeqBareAssigns();
        if (!caseStateStack.isEmpty()) {
            caseStateStack.peek().branchTokenStartIndex = tokens.size();
        }
        addEnter(CASE_ITEM, ctx);
    }

    private void endCaseBranch() {
        if (caseStateStack.isEmpty()) {
            return;
        }
        CaseBlockState state = caseStateStack.peek();
        int branchSize = tokens.size() - state.branchTokenStartIndex;
        if (branchSize >= 2 && branchSize <= MAX_HOMOGENEOUS_SPAN_TOKENS && tokens.get(state.branchTokenStartIndex).getType() == CASE_ITEM) {
            int sig = computeSpanSignature(tokens, state.branchTokenStartIndex, tokens.size());
            if (sig == state.lastArmSignature && branchSize == state.lastArmSize) {
                state.identicalArmStreak++;
                if (state.identicalArmStreak > MAX_CONSECUTIVE_IDENTICAL_CASE_ARMS) {
                    tokens.subList(state.branchTokenStartIndex, tokens.size()).clear();
                }
                return;
            }
            state.lastArmSignature = sig;
            state.lastArmSize = branchSize;
            state.identicalArmStreak = 1;
            return;
        }
        state.lastArmSignature = 0;
        state.lastArmSize = -1;
        state.identicalArmStreak = 0;
    }

    private static int computeSpanSignature(List<Token> tokenList, int startInclusive, int endExclusive) {
        int hash = 1;
        for (int i = startInclusive; i < endExclusive; i++) {
            TokenType type = tokenList.get(i).getType();
            hash = 31 * hash + type.getDescription().hashCode();
        }
        return hash;
    }

    private static boolean isSequentialAlwaysShallow(Always_constructContext ctx) {
        if (ctx.always_keyword() == null) {
            return false;
        }
        if (ctx.always_keyword().ALWAYS_FF() != null) {
            return true;
        }
        if (ctx.always_keyword().ALWAYS() == null) {
            return false;
        }
        StatementContext stmt = ctx.statement();
        if (stmt == null || stmt.statement_item() == null) {
            return false;
        }
        Statement_itemContext item = stmt.statement_item();
        Procedural_timing_control_statementContext timingStmt = item.procedural_timing_control_statement();
        if (timingStmt == null || timingStmt.procedural_timing_control() == null) {
            return false;
        }
        Procedural_timing_controlContext ctrl = timingStmt.procedural_timing_control();
        Event_controlContext eventControl = ctrl.event_control();
        return eventControl != null && containsEdgeIdentifier(eventControl);
    }

    private static boolean containsEdgeIdentifier(ParseTree root) {
        if (root instanceof Edge_identifierContext) {
            return true;
        }
        int childCount = root.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (containsEdgeIdentifier(root.getChild(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isIgnoredDebugCall(Subroutine_call_statementContext ctx) {
        System_tf_callContext systemCall = findSystemTfCall(ctx);
        if (systemCall == null || systemCall.system_tf_identifier() == null) {
            return false;
        }
        String taskName = systemCall.system_tf_identifier().getText().toLowerCase();
        return IGNORED_DEBUG_SYSTEM_TASKS.contains(taskName);
    }

    private static System_tf_callContext findSystemTfCall(ParseTree node) {
        if (node instanceof System_tf_callContext tfCall) {
            return tfCall;
        }
        int count = node.getChildCount();
        for (int i = 0; i < count; i++) {
            System_tf_callContext found = findSystemTfCall(node.getChild(i));
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private void addEnter(SystemVerilogTokenType type, ParserRuleContext ctx) {
        addTerminal(type, ctx.getStart());
    }

    @SuppressWarnings("unused")
    private void addExit(SystemVerilogTokenType type, ParserRuleContext ctx) {
        org.antlr.v4.runtime.Token stop = ctx.getStop();
        addTerminal(type, stop != null ? stop : ctx.getStart());
    }

    private void addRange(SystemVerilogTokenType type, ParserRuleContext ctx) {
        org.antlr.v4.runtime.Token start = ctx.getStart();
        org.antlr.v4.runtime.Token stop = ctx.getStop();
        if (start == null || start.getLine() <= 0) {
            return;
        }
        if (stop == null || stop.getLine() <= 0 || stop.getLine() < start.getLine()
                || (stop.getLine() == start.getLine() && stop.getCharPositionInLine() < start.getCharPositionInLine())) {
            stop = start;
        }
        int startLine = start.getLine();
        int startCol = start.getCharPositionInLine() + 1;
        int endLine = stop.getLine();
        int stopTextLen = stop.getText() != null ? stop.getText().length() : 1;
        int endCol = stop.getCharPositionInLine() + Math.max(1, stopTextLen);
        int length = Math.max(1, stop.getStopIndex() - start.getStartIndex() + 1);
        tokens.add(new Token(type, currentFile, startLine, startCol, endLine, endCol, length));
    }

    private void addTerminal(SystemVerilogTokenType type, org.antlr.v4.runtime.Token antlrToken) {
        if (antlrToken == null || antlrToken.getLine() <= 0) {
            return;
        }
        int line = antlrToken.getLine();
        int startCol = antlrToken.getCharPositionInLine() + 1;
        int length = Math.max(1, antlrToken.getStopIndex() - antlrToken.getStartIndex() + 1);
        int endCol = startCol + length - 1;
        tokens.add(new Token(type, currentFile, line, startCol, line, Math.max(startCol, endCol), length));
    }

    private static final class CaseBlockState {
        private int branchTokenStartIndex;
        private int lastArmSignature;
        private int lastArmSize = -1;
        private int identicalArmStreak;
    }

    private static final class SeqBlockState {
        private int assignStartIndex;
        private SystemVerilogTokenType lastBareAssignType;
        private int bareAssignStreak;

        private void reset() {
            lastBareAssignType = null;
            bareAssignStreak = 0;
        }
    }
}
