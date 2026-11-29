# Input controls v7: pre-compile hypotheses

The cycle-v7 rules, existing raw/readable source inventory summary, frozen
330-class/source-version inventory, and prior input/render dispositions were
inspected before selecting four new input source owners. The before pins precede
all original target disassembly, source copies, dependency construction and
compiler/strict measurements; orientation reads are explicitly earlier.

## H1 — unchanged small input sources, actual installed JDK 17

Compile the four exact CFR sources listed in `selection.json`, without source
repairs, using the installed Temurin 17.0.19 compiler, `--release 17 -proc:none
-implicit:none -g:none -encoding UTF-8`, an explicitly empty sourcepath, and one
exact-entry compile-only dependency view. All original target majors are 61.

The sources are:

* Input integer constants (values 1, 3, 22 and 24) and a private rejecting utility
  constructor. These are **not identified as modifier masks**. The original
  disassembly confirms all four ConstantValue attributes, the constructor's
  `Object.<init>`, allocation and throwing of UnsupportedOperationException, its
  exact message, and the invisible `lombok.Generated` annotation.
* Keyboard lookup/control interface: four abstract methods and two default methods
  that prefix `KEY_` when absent, then call the genuine key enum's `valueOf`.
* Mouse movement delivery interface: `bridge$isGrabbed`, absolute and relative
  mouse movement methods `(IIJ)V`, without an implementation or native binding.
* Keybinding access interface: key access/state, descriptions, category, sibling
  name and generic `Set` of genuine clash descriptor records.

Original archive enumeration gives exactly one class per owner and no nested,
anonymous or separate synthetic class outputs. Every emitted output must be
inventoried, retained and strictly compared; unexpected outputs cannot be dropped.

Dependencies are the unchanged accepted key enum, genuine clash record and its
source-kind enum, plus genuine local Lombok's `Generated` annotation. The target
original entries are excluded from the classpath. The dependency view enforces
unique exact ownership, rejects multi-release ambiguity, and verifies unchanged
donor-entry hashes on read-back. None is a recovered source gain.

The neighboring mouse-control interface is deliberately deferred: its required
ichor annotation is absent from the original archive. Other local/remote sources
for that annotation have not been exhaustively searched. No annotation is removed
or fabricated to make that source compile.

The original keyboard interface's second default method has a full frame with
`TOP` for its dead receiver. Javac may retain that receiver. If H1 differs only in
frame locals, a separate candidate-only compact-pruning stage may be justified
after inspection. No original frames will be copied. No pool entries, namespace
changes, synthetic-name or member rewrites are proposed.

Budget registered: at most three materially new target compiler hypotheses plus
one optional complete passing final subset. Only H1 is currently justified. No
old input source, callback/base or the rejected render composite is recompiled.
No compiler version/debug sweep is proposed. Full failures remain evidence even
if another source unit or later stage matches.

This is manual structural recovery evidence. It makes no claim about source text
identity, class loading/linking, JVM verification, callback delivery, native
integration, runtime behavior or whole-client equivalence.
