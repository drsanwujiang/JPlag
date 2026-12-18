# JPlag Verilog and SystemVerilog Language Module

The `systemverilog` module enables structural hardware plagiarism detection for **SystemVerilog (IEEE 1800-2017)** and **Verilog (IEEE 1364-2001/2005)** submissions (`.sv`, `.svh`, `.v`, `.vh`).

## Key Capabilities

- **Dual CLI Entry Points**: Use `-l systemverilog` for mixed Verilog/SystemVerilog projects (`.sv`, `.svh`, `.v`, `.vh`), or `-l verilog` to target classic Verilog files (`.v`, `.vh`) only.
- **Full Unicode & Encoding Compatibility**: Supports UTF-8 (with or without BOM), GBK/GB18030, and arbitrary Unicode comments and string literals (`-> skip`), as well as passthrough of `` `ifdef / `ifndef ... `endif `` conditional compilation blocks and graceful fallback for unexpanded external macros.
- **High-Concurrency Batch Parsing**: Pools per-worker ANTLR4 DFA and prediction-context caches to eliminate multi-core monitor contention across virtual threads, paired with two-stage `SLL -> LL` prediction and direct $O(1)$ parse-tree listener dispatch.
- **High-Entropy HDL Token Modeling & Anti-Obfuscation**:
  - Collapses port declarations (`PORTS( ... )PORTS`), ignores raw signal/net declarations (`wire`, `reg`, `logic`), coalesces consecutive `parameter`/`localparam` tables, folds submodule port hookups (`INST{ ... }INST`), and caps pure-literal ROM `case` lookup tables.
  - Extracts fine-grained datapath operators (arithmetic, bitwise, shift, mux `?:`, concatenation, relational/equality, logical, and unary reduction) inside executable expressions while ignoring width ranges (`[WIDTH-1:0]`).
  - Unifies equivalent Verilog-2001 and SystemVerilog constructs (`always @(*)` with `always_comb`, edge-triggered `always @(posedge ...)` with `always_ff`, `case`/`casez`/`casex`/`unique case`), expands submission-local single-line `` `define `` macros line-preservingly, filters debug `$display`/`$monitor` noise, and supports `--normalize` for concurrent `module` item reordering.
