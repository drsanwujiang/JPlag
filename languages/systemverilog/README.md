# JPlag Verilog and SystemVerilog Language Module

This module adds support for **Verilog** (IEEE 1364-2005) and **SystemVerilog** (IEEE 1800-2017) hardware description and verification code to JPlag.
It is based on the [SystemVerilog ANTLR4 grammar](https://github.com/antlr/grammars-v4/tree/master/verilog/systemverilog), licensed under the MIT License.

### Key Features

* **Unified Verilog & SystemVerilog Parsing**: Supports `.sv`, `.svh`, `.v`, and `.vh` files via `-l systemverilog` (and `.v`, `.vh` via `-l verilog`), seamlessly handling mixed Verilog-2001 and SystemVerilog RTL or verification projects.
* **Hardware-Aware Token Granularity**:
  * Collapses verbose port lists into a single `PORTS( ... )PORTS` boundary pair and suppresses raw net/variable declarations (`wire`, `reg`, `logic`) to avoid false positives from standard bus interfaces.
  * Captures combinational dataflow structure (`assign`, `?:` multiplexers, `{...}` concatenations/replications, and bit shifts) alongside behavioral FSMs, `generate` blocks, module/gate instantiations, SVA assertions, classes, constraints, and covergroups.
  * Ignores debug print system tasks (`$display`, `$monitor`, `$write`, `$strobe`, `$info`) so injected debug statements cannot dilute similarity scores.
* **Verilog/SystemVerilog Equivalence**: Maps `always @(*)` and `always_comb` to the same combinational process tokens, and edge-triggered `always @(posedge ...)` and `always_ff` to the same sequential process tokens.
* **Line-Preserving Macro Expansion & Concurrent RTL Normalization**: Expands single-line submission-defined `` `define `` object macros across `.vh`/`.svh` headers without shifting source line numbers, and supports `--normalize` to canonically order concurrent module-level items (`assign`, `always`, instantiations).

### Usage

Run JPlag via CLI with either `systemverilog` or `verilog`:

```bash
jplag -l systemverilog /path/to/submissions
jplag systemverilog --normalize /path/to/submissions
jplag -l verilog /path/to/verilog-submissions
```
