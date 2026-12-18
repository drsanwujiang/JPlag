`timescale 1ns / 1ps
`ifndef COMPLETE_SV_GUARD
`define COMPLETE_SV_GUARD

// 顶层测试包：包含枚举、结构体与参数定义
package alu_pkg;
    parameter int WIDTH = 8;
    localparam int HALF = 4;
    typedef enum logic [1:0] {
        OP_ADD = 2'b00,
        OP_SUB = 2'b01,
        OP_XOR = 2'b10,
        OP_SHL = 2'b11
    } alu_op_e;

    typedef struct packed {
        logic [7:0] a;
        logic [7:0] b;
    } operand_pair_t;
endpackage

/* 总线接口与 Modport 方向约束 */
interface bus_if(input logic clk);
    logic valid;
    logic [7:0] payload;
    modport master(output valid, output payload);
    modport slave(input valid, input payload);
endinterface

class tx_item;
    rand bit [7:0] addr;
    constraint c_addr { addr < 8'hF0; }

    covergroup cg_addr;
        coverpoint addr;
    endgroup

    function new();
        addr = 8'h00;
    endfunction

    function automatic bit [7:0] calc(input bit [7:0] x);
        return (x << 1) * 8'd3;
    endfunction

    task automatic run_steps(input int limit);
        int idx;
        fork
            begin
                for (idx = 0; idx < limit; idx = idx + 1) begin
                    if (idx == 1) begin
                        continue;
                    end else if (idx == 4) begin
                        break;
                    end
                end
            end
        join
    endtask
endclass

program automatic verif_prog(input logic clk);
    initial begin
        assert (1'b1);
    end
endprogram

module complete_top #(
    parameter int N = 2
) (
    input  logic       clk,
    input  logic       rst_n,
    input  logic       latch_en,
    input  logic [1:0] sel,
    input  logic [7:0] in_a,
    input  logic [7:0] in_b,
    output logic [7:0] out_y
);
    logic [7:0] comb_res;
    logic [7:0] latch_q;
    wire  [7:0] shifted_wire;
    wire        gate_out;

    assign shifted_wire = sel[0] ? {in_a[3:0], in_b[3:0]} : ({2{in_a[3:0]}} >> 1);
    and u_and (gate_out, clk, rst_n);

    sub_leaf u_leaf (
        .d_in(shifted_wire),
        .d_out()
    );

    generate
        genvar g;
        for (g = 0; g < N; g = g + 1) begin : gen_loop
            if (g == 0) begin : gen_if_blk
                sub_leaf u_gen_leaf (shifted_wire, );
            end
        end
        case (N)
            2: begin : gen_case_blk
                assign gate_out = 1'b1;
            end
        endcase
    endgenerate

    always_comb begin
        $display("调试信息忽略: sel=%d", sel);
        do_helper(in_a);
        case (sel)
            2'b00: comb_res = (in_a + in_b) - (in_a & in_b);
            2'b01: comb_res = (in_a | in_b) ^ {7'b0, &in_a};
            default: comb_res = shifted_wire;
        endcase
    end

    always_latch begin
        if (latch_en) begin
            latch_q <= comb_res;
        end
    end

    always_ff @(posedge clk or negedge rst_n) begin
        if (!rst_n) begin
            out_y <= 8'h00;
        end else begin
            out_y <= latch_q;
        end
    end

    initial begin
        force comb_res = 8'h00;
        release comb_res;
    end

    final begin
        do_helper(8'hFF);
    end

    function automatic void do_helper(input logic [7:0] val);
        if (val == 8'h00 && |val == 1'b0) begin
            return;
        end
    endfunction

    assert property (@(posedge clk) disable iff (!rst_n) !$isunknown(sel));
endmodule

module sub_leaf (
    input  logic [7:0] d_in,
    output logic [7:0] d_out
);
    assign d_out = d_in;
endmodule

`endif
