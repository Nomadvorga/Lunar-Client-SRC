# Configuration store v6: bounded representation assessment

November 29, 2026. This is a static assessment and an authentic saved-evidence
carry, with **no new target compilation or equivalence-oracle invocation**.
No new source/compiler representation hypothesis survived the admission gate.
The store remains blocked; no changed source is represented as a candidate pass.

The exact owner is:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

The mandatory coordination README, FIFTH-CYCLE.md, config-v5.md and its full
failure evidence were read. The audit parses all sixteen saved selected reports,
the complete all-selected-failure-observations record, all sixteen complete
stage archives, and their inventories. It checks every saved candidate and
original class digest. None of the sealed compiler, transformation, oracle,
interpreter or fixture measurements is replayed.

## Original bytecode constraints

The original collection method `IROOOHHROICCHORCICOCRCORHIRROH()Set` has one
collection initialization: `new LinkedHashSet` at PC 0, its constructor at PC 4,
and `astore_1` at PC 7. The iterator and loop element use slots 2 and 3. The body
loads slot 1 at PC 37 for `invokeinterface Set.add` at PC 39, and again at PC 47
for `invokedynamic test:(Set)Predicate` at PC 48. Its synthetic private static
predicate takes `(Set, Setting)boolean`, discards the result of `Set.add`, and
returns false. The frame local at both PCs 18 and 59 is `LinkedHashSet`.

The authentic carried original disassembly records the complete instruction,
frame, bootstrap and method descriptor witnesses. The original class digest is
`193054a7bb18796c92baf6ddff5c374282162789144741af46151057525600c3`.
The saved v5 final candidate digest is
`dad7497d551bca338740248f941715d6fdbbd85b752d8fd8483073053d436074`.
Its sole differing canonical fact is the collection method's StackMapTable:
the candidate carries `Set` where the original carries `LinkedHashSet`.
These are carried v5 measurements, not new v6 oracle results.

## New installed-compiler source inspection

Actual installed Temurin JDK 17.0.19.10's `lib/src.zip` is pinned as
`25ec3c49d851fda19da74aacef8cf33a67918026b9ac49d55e3b03af1baf4d4f`.
Exact entry digests and line-numbered excerpts are preserved under
`evidence/compiler/`; the assessment checks them directly against that ZIP.

The preceding proof already inspected `Code.java`'s frame local construction.
This work additionally checks the corresponding lambda capture construction:

- `Code.java`, lines 1328–1331: the frame type is `lvar[i].sym.type`, erased
  before writing the local verification type.
- `LambdaToMethod.java`, lines 430–433: the capture argument is an identifier
  for the captured symbol with that symbol's type.
- `LambdaToMethod.java`, lines 2054–2061: a `CAPTURED_VAR` synthetic parameter
  is constructed with `types.erasure(sym.type)`.

Thus, for this existing single captured local under the inspected lowering,
changing its erased symbol type changes both facts together. This is a
compiler-source constraint, not a broad impossibility proof for every possible
Java source or compiler.

## Admission decisions before compilation

The old concrete-local/interface-receiver cast does not offer a new hypothesis:
v5 already ruled it out for capture. Receiver selection controls `Set.add` but
does not replace the symbol supplied as the lambda capture argument.

An inferred `var`, intersection type or generic type-variable local also needs
both compiler paths to diverge on the same symbol's erasure. The inspected
paths provide no basis for such divergence. This newly checked family is
rejected before any target compiler experiment; no trial source is fabricated.

A separately typed `Set` alias or pattern binding would be a different symbol.
It requires data movement or control flow absent from the original one-store
collection sequence. No evidence of an installed compiler eliding that alias
while preserving the original instructions, four-local limit and interface
capture was established. It is not admitted as an experiment.

Changing javac versions without an identified lowering difference would be an
unchanged-behavior retry. No original-bytecode-backed alternative-compiler
representation hypothesis was established. Compiler availability outside the
inspected installed JDK is not asserted. Frame recomputation or live-reference
refinement is not smuggled in as source recovery.

## Stop and next prerequisite

The experimental allowance remains **0/3**, with **0/1** final passing subset
compilations. Accepted dispatcher, anonymous registry, helper, manager and
migration source units were not compiled. Historical dispatcher bytes occur
only as unavoidable parts of the carried complete failed scopes and the saved
accepted subset. They add no identity and are not a new target.

Reopen this store only after identifying a material source/compiler lowering
that independently accounts for the interface capture and concrete live frames,
with the original instructions and helper descriptor intact. Original-frame
grafting, unproved live-type guesses, constant-pool insertion, metadata removal
and oracle weakening are not admissible substitutes.

No classpath or exact-entry dependency view was built: there was no target
compilation. The existing dependency-inputs-v5 catalog was read and pinned, but
no dependency gap is claimed. No downloads, stubs, target loading or execution,
Git command, delegation or shared-file changes occurred.
