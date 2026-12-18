/*
MIT License

Copyright (c) 2022 Mustafa Said Ağca

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/

// $antlr-format alignTrailingComments true, columnLimit 150, maxEmptyLinesToKeep 1, reflowComments false, useTab false
// $antlr-format allowShortRulesOnASingleLine true, allowShortBlocksOnASingleLine true, minEmptyLines 0, alignSemicolons ownLine
// $antlr-format alignColons trailing, singleLineOverrulesHangingColon true, alignLexerCommands true, alignLabels true, alignTrailers true

lexer grammar SystemVerilogLexer;

ACCEPT_ON           : 'accept_on';
ALIAS               : 'alias';
ALWAYS              : 'always';
ALWAYS_COMB         : 'always_comb';
ALWAYS_FF           : 'always_ff';
ALWAYS_LATCH        : 'always_latch';
AND                 : 'and';
ASSERT              : 'assert';
ASSIGN              : 'assign';
ASSUME              : 'assume';
AUTOMATIC           : 'automatic';
BEFORE              : 'before';
BEGIN               : 'begin';
BIND                : 'bind';
BINS                : 'bins';
BINSOF              : 'binsof';
BIT                 : 'bit';
BREAK               : 'break';
BUF                 : 'buf';
BUFIFONE            : 'bufif1';
BUFIFZERO           : 'bufif0';
BYTE                : 'byte';
CASE                : 'case';
CASEX               : 'casex';
CASEZ               : 'casez';
CELL                : 'cell';
CHANDLE             : 'chandle';
CHECKER             : 'checker';
CLASS               : 'class';
CLOCKING            : 'clocking';
CMOS                : 'cmos';
CONFIG              : 'config';
CONST               : 'const';
CONSTRAINT          : 'constraint';
CONTEXT             : 'context';
CONTINUE            : 'continue';
COVER               : 'cover';
COVERGROUP          : 'covergroup';
COVERPOINT          : 'coverpoint';
CROSS               : 'cross';
DEASSIGN            : 'deassign';
DEFAULT             : 'default';
DEFPARAM            : 'defparam';
DESIGN              : 'design';
DISABLE             : 'disable';
DIST                : 'dist';
DLERROR             : '$error';
DLFATAL             : '$fatal';
DLFULLSKEW          : '$fullskew';
DLHOLD              : '$hold';
DLINFO              : '$info';
DLNOCHANGE          : '$nochange';
DLPERIOD            : '$period';
DLRECOVERY          : '$recovery';
DLRECREM            : '$recrem';
DLREMOVAL           : '$removal';
DLROOT              : '$root';
DLSETUP             : '$setup';
DLSETUPHOLD         : '$setuphold';
DLSKEW              : '$skew';
DLTIMESKEW          : '$timeskew';
DLUNIT              : '$unit';
DLWARNING           : '$warning';
DLWIDTH             : '$width';
DO                  : 'do';
DQDPIDQ             : '"DPI"';
DQDPIMICDQ          : '"DPI-C"';
EDGE                : 'edge';
ELSE                : 'else';
END                 : 'end';
ENDCASE             : 'endcase';
ENDCHECKER          : 'endchecker';
ENDCLASS            : 'endclass';
ENDCLOCKING         : 'endclocking';
ENDCONFIG           : 'endconfig';
ENDFUNCTION         : 'endfunction';
ENDGENERATE         : 'endgenerate';
ENDGROUP            : 'endgroup';
ENDINTERFACE        : 'endinterface';
ENDMODULE           : 'endmodule';
ENDPACKAGE          : 'endpackage';
ENDPRIMITIVE        : 'endprimitive';
ENDPROGRAM          : 'endprogram';
ENDPROPERTY         : 'endproperty';
ENDSEQUENCE         : 'endsequence';
ENDSPECIFY          : 'endspecify';
ENDTABLE            : 'endtable';
ENDTASK             : 'endtask';
ENUM                : 'enum';
EVENT               : 'event';
EVENTUALLY          : 'eventually';
EXPECT              : 'expect';
EXPORT              : 'export';
EXTENDS             : 'extends';
EXTERN              : 'extern';
FINAL               : 'final';
FIRST_MATCH         : 'first_match';
FOR                 : 'for';
FORCE               : 'force';
FOREACH             : 'foreach';
FOREVER             : 'forever';
FORK                : 'fork';
FORKJOIN            : 'forkjoin';
FUNCTION            : 'function';
GENERATE            : 'generate';
GENVAR              : 'genvar';
GLOBAL              : 'global';
HIGHZONE            : 'highz1';
HIGHZZERO           : 'highz0';
IF                  : 'if';
IFF                 : 'iff';
IFNONE              : 'ifnone';
IGNORE_BINS         : 'ignore_bins';
ILLEGAL_BINS        : 'illegal_bins';
IMPLEMENTS          : 'implements';
IMPLIES             : 'implies';
IMPORT              : 'import';
INCLUDE             : 'include' -> pushMode(LIBRARY_MODE);
INITIAL             : 'initial';
INOUT               : 'inout';
INPUT               : 'input';
INSIDE              : 'inside';
INSTANCE            : 'instance';
INT                 : 'int';
INTEGER             : 'integer';
INTERCONNECT        : 'interconnect';
INTERFACE           : 'interface';
INTERSECT           : 'intersect';
JOIN                : 'join';
JOIN_ANY            : 'join_any';
JOIN_NONE           : 'join_none';
LARGE               : 'large';
LET                 : 'let';
LIBLIST             : 'liblist';
LIBRARY             : 'library' -> pushMode(LIBRARY_MODE);
LOCAL               : 'local';
LOCALPARAM          : 'localparam';
LOGIC               : 'logic';
LONGINT             : 'longint';
MACROMODULE         : 'macromodule';
MATCHES             : 'matches';
MEDIUM              : 'medium';
MIINCDIR            : '-incdir';
MODPORT             : 'modport';
MODULE              : 'module';
NAND                : 'nand';
NEGEDGE             : 'negedge';
NETTYPE             : 'nettype';
NEW                 : 'new';
NEXTTIME            : 'nexttime';
NMOS                : 'nmos';
NOR                 : 'nor';
NOSHOWCANCELLED     : 'noshowcancelled';
NOT                 : 'not';
NOTIFONE            : 'notif1';
NOTIFZERO           : 'notif0';
NULL                : 'null';
ONESTEP             : '1step';
OPTION              : 'option';
OR                  : 'or';
OUTPUT              : 'output';
PACKAGE             : 'package';
PACKED              : 'packed';
PARAMETER           : 'parameter';
PATHPULSEDL         : 'PATHPULSE$';
PMOS                : 'pmos';
POSEDGE             : 'posedge';
PRIMITIVE           : 'primitive';
PRIORITY            : 'priority';
PROGRAM             : 'program';
PROPERTY            : 'property';
PROTECTED           : 'protected';
PULLDOWN            : 'pulldown';
PULLONE             : 'pull1';
PULLUP              : 'pullup';
PULLZERO            : 'pull0';
PULSESTYLE_ONDETECT : 'pulsestyle_ondetect';
PULSESTYLE_ONEVENT  : 'pulsestyle_onevent';
PURE                : 'pure';
RAND                : 'rand';
RANDC               : 'randc';
RANDCASE            : 'randcase';
RANDOMIZE           : 'randomize';
RANDSEQUENCE        : 'randsequence';
RCMOS               : 'rcmos';
REAL                : 'real';
REALTIME            : 'realtime';
REF                 : 'ref';
REG                 : 'reg';
REJECT_ON           : 'reject_on';
RELEASE             : 'release';
REPEAT              : 'repeat';
RESTRICT            : 'restrict';
RETURN              : 'return';
RNMOS               : 'rnmos';
RPMOS               : 'rpmos';
RTRAN               : 'rtran';
RTRANIFONE          : 'rtranif1';
RTRANIFZERO         : 'rtranif0';
S_ALWAYS            : 's_always';
S_EVENTUALLY        : 's_eventually';
S_NEXTTIME          : 's_nexttime';
S_UNTIL             : 's_until';
S_UNTIL_WITH        : 's_until_with';
SAMPLE              : 'sample';
SCALARED            : 'scalared';
SEQUENCE            : 'sequence';
SHORTINT            : 'shortint';
SHORTREAL           : 'shortreal';
SHOWCANCELLED       : 'showcancelled';
SIGNED              : 'signed';
SMALL               : 'small';
SOFT                : 'soft';
SOLVE               : 'solve';
SPECIFY             : 'specify';
SPECPARAM           : 'specparam';
STATIC              : 'static';
STD                 : 'std';
STRING              : 'string';
STRONG              : 'strong';
STRONGONE           : 'strong1';
STRONGZERO          : 'strong0';
STRUCT              : 'struct';
SUPER               : 'super';
SUPPLYONE           : 'supply1';
SUPPLYZERO          : 'supply0';
SYNC_ACCEPT_ON      : 'sync_accept_on';
SYNC_REJECT_ON      : 'sync_reject_on';
TABLE               : 'table' -> pushMode(TABLE_MODE);
TAGGED              : 'tagged';
TASK                : 'task';
THIS                : 'this';
THROUGHOUT          : 'throughout';
TIME                : 'time';
TIMEPRECISION       : 'timeprecision';
TIMEUNIT            : 'timeunit';
TRAN                : 'tran';
TRANIFONE           : 'tranif1';
TRANIFZERO          : 'tranif0';
TRI                 : 'tri';
TRIAND              : 'triand';
TRIONE              : 'tri1';
TRIOR               : 'trior';
TRIREG              : 'trireg';
TRIZERO             : 'tri0';
TYPE                : 'type';
TYPE_OPTION         : 'type_option';
TYPEDEF             : 'typedef';
UNION               : 'union';
UNIQUE              : 'unique';
UNIQUEZERO          : 'unique0';
UNSIGNED            : 'unsigned';
UNTIL               : 'until';
UNTIL_WITH          : 'until_with';
UNTYPED             : 'untyped';
USE                 : 'use';
UWIRE               : 'uwire';
VAR                 : 'var';
VECTORED            : 'vectored';
VIRTUAL             : 'virtual';
VOID                : 'void';
WAIT                : 'wait';
WAIT_ORDER          : 'wait_order';
WAND                : 'wand';
WEAK                : 'weak';
WEAKONE             : 'weak1';
WEAKZERO            : 'weak0';
WHILE               : 'while';
WILDCARD            : 'wildcard';
WIRE                : 'wire';
WITH                : 'with';
WITHIN              : 'within';
WOR                 : 'wor';
XNOR                : 'xnor';
XOR                 : 'xor';

AM       : '&';
AMAM     : '&&';
AMAMAM   : '&&&';
AMEQ     : '&=';
AP       : '\'';
AS       : '*';
ASAS     : '**';
ASEQ     : '*=';
ASGT     : '*>';
AT       : '@';
ATAT     : '@@';
CA       : '^';
CAEQ     : '^=';
CATI     : '^~';
CL       : ':';
CLCL     : '::';
CLEQ     : ':=';
CLSL     : ':/';
CO       : ',';
DL       : '$';
DQ       : '"';
DT       : '.';
DTAS     : '.*';
EM       : '!';
EMEQ     : '!=';
EMEQEQ   : '!==';
EMEQQM   : '!=?';
EQ       : '=';
EQEQ     : '==';
EQEQEQ   : '===';
EQEQQM   : '==?';
EQGT     : '=>';
GT       : '>';
GTEQ     : '>=';
GTGT     : '>>';
GTGTEQ   : '>>=';
GTGTGT   : '>>>';
GTGTGTEQ : '>>>=';
HA       : '#';
HAEQHA   : '#=#';
HAHA     : '##';
HAMIHA   : '#-#';
LB       : '[';
LC       : '{';
LP       : '(';
LT       : '<';
LTEQ     : '<=';
LTLT     : '<<';
LTLTEQ   : '<<=';
LTLTLT   : '<<<';
LTLTLTEQ : '<<<=';
LTMIGT   : '<->';
MI       : '-';
MICL     : '-:';
MIEQ     : '-=';
MIGT     : '->';
MIGTGT   : '->>';
MIMI     : '--';
MO       : '%';
MOEQ     : '%=';
PL       : '+';
PLCL     : '+:';
PLEQ     : '+=';
PLPL     : '++';
QM       : '?';
RB       : ']';
RC       : '}';
RP       : ')';
SC       : ';';
SL       : '/';
SLEQ     : '/=';
TI       : '~';
TIAM     : '~&';
TICA     : '~^';
TIVL     : '~|';
VL       : '|';
VLEQ     : '|=';
VLEQGT   : '|=>';
VLMIGT   : '|->';
VLVL     : '||';

BINARY_BASE             : '\'' [sS]? [bB] -> pushMode(BINARY_NUMBER_MODE);
BLOCK_COMMENT           : '/*' .*? '*/' -> skip;
DECIMAL_BASE            : '\'' [sS]? [dD] -> pushMode(DECIMAL_NUMBER_MODE);
ESCAPED_IDENTIFIER      : '\\' ~[ \t\r\n]+ [ \t\r\n];
EXPONENTIAL_NUMBER      : UNSIGNED_NUMBER ( '.' UNSIGNED_NUMBER)? [eE] [+\-]? UNSIGNED_NUMBER;
FIXED_POINT_NUMBER      : UNSIGNED_NUMBER '.' UNSIGNED_NUMBER;
HEX_BASE                : '\'' [sS]? [hH] -> pushMode(HEX_NUMBER_MODE);
LINE_COMMENT            : '//' ~[\r\n]* -> skip;
OCTAL_BASE              : '\'' [sS]? [oO] -> pushMode(OCTAL_NUMBER_MODE);
SIMPLE_IDENTIFIER       : [a-zA-Z_] [a-zA-Z0-9_$]*;
STRING_LITERAL          : '"' ( ~["\\\r\n] | ESC_NEWLINE | '\\' ~[\r\n])* '"';
SYSTEM_TF_IDENTIFIER    : '$' [a-zA-Z0-9_$] [a-zA-Z0-9_$]*;
TIME_LITERAL            : UNSIGNED_NUMBER ( '.' UNSIGNED_NUMBER)? TIME_UNIT;
UNBASED_UNSIZED_LITERAL : '\'0' | '\'1' | '\'' [xXzZ];
UNSIGNED_NUMBER         : [0-9] [0-9_]*;
WHITE_SPACE             : [ \t\r\n\u000C\uFEFF\u3000]+ -> skip;
ZERO_OR_ONE_X_OR_Z      : [01] [xXzZ];

// Compiler directives and macro usages (aligned with JPlag CPP14Lexer: skip directives in-place without swallowing conditional blocks)
DEFINE_DIRECTIVE:
    '`' [ \t]* 'define' [ \t]+ ( ~[\r\n\\] | '\\' '\r'? '\n' | '\\' ~[\r\n])* -> skip
;
LINE_HEADER_DIRECTIVE:
    '`' [ \t]* (
        'include'
        | 'timescale'
        | 'default_nettype'
        | 'line'
        | 'pragma'
        | 'begin_keywords'
        | 'unconnected_drive'
    ) ( [ \t"<] ~[\r\n]*)? -> skip
;
COND_SYMBOL_DIRECTIVE:
    '`' [ \t]* ( 'ifdef' | 'ifndef' | 'elsif' | 'undef') [ \t]+ IDENTIFIER -> skip
;
BARE_KEYWORD_DIRECTIVE:
    '`' [ \t]* (
        'else'
        | 'endif'
        | 'resetall'
        | 'celldefine'
        | 'endcelldefine'
        | 'end_keywords'
        | 'nounconnected_drive'
        | 'undefineall'
    ) -> skip
;
BUILTIN_FILE_DIRECTIVE : '`' '__FILE__' -> type(STRING_LITERAL);
BUILTIN_LINE_DIRECTIVE : '`' '__LINE__' -> type(UNSIGNED_NUMBER);
MACRO_TOKEN_PASTE      : '``' -> skip;
UNEXPANDED_MACRO_USAGE : '`' IDENTIFIER -> type(SIMPLE_IDENTIFIER);
UNEXPECTED_CHAR        : . -> skip;

mode BINARY_NUMBER_MODE;
BINARY_VALUE            : [01xXzZ?] [01xXzZ?_]* -> popMode;
WHITE_SPACE_0           : [ \t\r\n\u000C]+ -> skip;
INVALID_BINARY_FALLBACK : . -> popMode, skip;

mode DECIMAL_NUMBER_MODE;
UNSIGNED_NUMBER_0        : UNSIGNED_NUMBER -> type(UNSIGNED_NUMBER), popMode;
WHITE_SPACE_1            : [ \t\r\n\u000C]+ -> skip;
X_OR_Z_UNDERSCORE        : [xXzZ?] '_'* -> popMode;
INVALID_DECIMAL_FALLBACK : . -> popMode, skip;

mode HEX_NUMBER_MODE;
HEX_VALUE            : [0-9a-fA-FxXzZ?] [0-9a-fA-FxXzZ?_]* -> popMode;
WHITE_SPACE_2        : [ \t\r\n\u000C]+ -> skip;
INVALID_HEX_FALLBACK : . -> popMode, skip;

mode LIBRARY_MODE;
BLOCK_COMMENT_0       : '/*' .*? '*/' -> skip;
CO_0                  : CO -> type(CO);
ESCAPED_IDENTIFIER_0  : ESCAPED_IDENTIFIER -> type(ESCAPED_IDENTIFIER);
LINE_COMMENT_0        : '//' ~[\r\n]* -> skip;
MIINCDIR_0            : MIINCDIR -> type(MIINCDIR);
SC_0                  : SC -> type(SC), popMode;
SIMPLE_IDENTIFIER_0   : SIMPLE_IDENTIFIER -> type(SIMPLE_IDENTIFIER);
WHITE_SPACE_3         : [ \t\r\n\u000C]+ -> skip;
FILE_PATH_SPEC        : ( ~[ \t\r\n;,"]+) | STRING_LITERAL;
INVALID_LIB_FALLBACK  : . -> popMode, skip;

mode OCTAL_NUMBER_MODE;
OCTAL_VALUE            : [0-7xXzZ?] [0-7xXzZ?_]* -> popMode;
WHITE_SPACE_4          : [ \t\r\n\u000C]+ -> skip;
INVALID_OCTAL_FALLBACK : . -> popMode, skip;

mode TABLE_MODE;
BLOCK_COMMENT_1        : '/*' .*? '*/' -> skip;
CL_0                   : CL -> type(CL);
EDGE_SYMBOL            : [rRfFpPnN*];
ENDTABLE_0             : ENDTABLE -> type(ENDTABLE), popMode;
LEVEL_ONLY_SYMBOL      : [?bB];
LINE_COMMENT_1         : '//' ~[\r\n]* -> skip;
LP_0                   : LP -> type(LP);
MI_0                   : MI -> type(MI);
OUTPUT_OR_LEVEL_SYMBOL : [01xX];
RP_0                   : RP -> type(RP);
SC_1                   : SC -> type(SC);
WHITE_SPACE_5          : [ \t\r\n\u000C]+ -> skip;
TABLE_DIRECTIVE_SKIP   : '`' ~[\r\n]* -> skip;
INVALID_TABLE_FALLBACK : . -> skip;

fragment ESC_NEWLINE : '\\' '\r'? '\n';
fragment IDENTIFIER  : ESCAPED_IDENTIFIER | SIMPLE_IDENTIFIER;
fragment TIME_UNIT   : [munpf]? 's';
