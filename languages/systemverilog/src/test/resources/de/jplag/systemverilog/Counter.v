module sync_counter #(
    parameter WIDTH = 8
) (
    input wire clk,
    input wire rst_n,
    input wire en,
    output reg [WIDTH-1:0] count,
    output wire wrap
);
    assign wrap = en ? (count >> 1) : {WIDTH{1'b0}};
    always @(posedge clk or negedge rst_n) begin
        if (!rst_n) begin
            count <= 0;
        end else begin
            count <= count + 1;
        end
    end
endmodule
