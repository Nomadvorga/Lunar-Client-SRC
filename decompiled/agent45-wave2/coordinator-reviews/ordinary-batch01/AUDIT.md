# Independent ordinary batch 01

The coordinator independently rebuilt four singleton source-owner closures from
tasks 04 (Direction HUD helper), 07 (Chunk Borders event discriminator), 12
(event payload), and 13 (cosmetic resource-handle enum). This does not recover
the four complete modules.

`run-01/summary.json` records four successful compiler replays. Each freshly
emitted raw class reproduced the worker's compiler-output SHA-256 exactly.
Read-only archive inspection independently checked each original class hash and
established that its original owner has no additional `$` class entries. Each
compiler output directory contained exactly its selected singleton.

The coordinator compiled and ran two unchanged verifier sources:

- Historical admission oracle:
  `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Current verifier:
  `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.

Both used `resolved-class-structure-v1` and independently reported four MATCH,
zero MISMATCH, zero UNRESOLVED, and zero missing originals. The eight individual
reports, exact command receipts, compiler diagnostics, and original-owner check
are retained in `run-01/`. No target class, client, or native library was run.

The four candidate outputs use no post-compiler adapter. Task 04 retains its
dependency-only namespace view, including the worker's three prefix aliases;
that view is hash-pinned, not independently regenerated in this review. Task 12
uses three original classes only as compiler suppliers. Neither compiler
suppliers nor namespace aliases are counted as recovered identities. The full
original archive in Task 13's classpath is likewise a lookup dependency, not
recovered output. Task-specific limitations and earlier unsuccessful attempts
remain linked through the original worker reports and result files.

The admission chain through record 016 was rehashed and reconstructed as 663
distinct identities (331 ordinary, 332 adapted). The four selections have zero
identity overlap with that baseline or each other. They are candidates until a
separate append-only admission succeeds. Their accepted manifest deliberately
records that pre-admission review state; its bytes must not be rewritten later.

Strict structural equality under the stated policy does not mean byte identity,
original source-text identity, runtime equivalence, complete module recovery,
or a standalone client build. No shared verifier rule was changed. The original
JAR and every pinned consumed input were rehashed after all compiler/verifier
replays and found unchanged.

`admit.cjs` independently rechecks the saved outputs and all explicit references,
seals this review and its isolated build outputs, reconstructs the disjoint
chain again, and writes record 017 exclusively. It reports four compiler
replays, eight strict comparisons, two verifier compilations, and zero target
executions; it does not use the older helper's hardcoded zero-replay field.
