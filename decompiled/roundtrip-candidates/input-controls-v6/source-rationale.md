# Source reconstruction rationale

Both new units originate in the untouched CFR 0.152 `render-complete/raw` tree.
Trial 01 compiles byte-identical copies. It succeeds but both complete source
units fail the unchanged strict oracle; no unsupported attributes are observed.
The original static `javap -v -p -c -s` dumps are preserved before compilation.

Trial 02 changes only source expressions whose original bytecode discriminates
between equivalent Java representations:

* KeyVersionPair `equals`: original invokes `java/lang/Object.equals`, not
  `java/lang/String.equals`. An Object receiver cast retains that exact owner
  without adding a checkcast instruction. Its final key comparison branches to
  `iconst_0; ireturn` then `iconst_1; ireturn`; an explicit false guard followed
  by true expresses those branches, replacing CFR's negated ternary return.
* KeyVersionPair `hashCode`: original invokes `java/lang/Object.hashCode` on the
  string-valued receiver. An Object source receiver cast reproduces the owner.
* Key enum `getName`: original PCs 16 and 31 each store the initial branch result
  into slot 1; PC40 separately stores MENU-to-ALT replacement. PCs77 and 89 store
  the platform-specific META replacement. Explicit if/else assignments reproduce
  these stores and shared tails; CFR's ternary/assignment expression produced
  different instruction streams. The original switch expression and every enum
  constant remain intact.

This is source reconstruction justified by original instruction witnesses, not
original code/frame grafting or a claim to recover exact original source text.
Trial 01 remains preserved with its complete outputs and failed report. Any
candidate-only frame adaptation, if measured, is separately classified and does
not convert the ordinary compiler output into ordinary MATCH evidence.
