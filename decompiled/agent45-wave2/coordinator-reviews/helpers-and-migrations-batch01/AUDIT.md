# Coordinates, settings and migration helpers: coordinator review

Review date: 2026-12-01. This document records the completed evidence review before an append-only admission. The accepted manifest's pending-append status is a historical snapshot and must not be rewritten after admission.

## Reviewed scope

Five adapted complete singleton source units are recommended, with no ordinary identities or dependency suppliers credited:

| Independent audit | Selected implementation | Identities |
| --- | --- | ---: |
| Task47 | Coordinates arithmetic utility | 1 |
| Task47 | Time Changer numeric-control helper | 1 |
| Task48 | Numeric setting implementation | 1 |
| Task49 | Configuration migration slot 24 | 1 |
| Task49 | Configuration migration slot 25 | 1 |

The exact binary identities, original/source/raw/intermediate/final hashes, original and emitted closures, final strict reports and byte audits are in `accepted-classes.json`. These are five classes, not five complete modules. The unresolved Boolean setting, failed formatter and coordinator number-parsing probe are outside this proposal.

## Coordinator measurements

`review-and-admit.cjs review` reconstructed and hash-checked the admission chain through record 019: 677 identities, comprising 336 ordinary and 341 adapted. All five proposed identities and their complete owner roots are disjoint from that union and from one another. The resulting projection is 682 identities: 336 ordinary and 346 adapted.

The unchanged strict seal checker verified three owned audit trees, covering 220, 241 and 264 inventory entries. Task47's original inventory deliberately excludes both itself and `SEAL.json`; a separate coordinator inventory includes both metadata files as well as all 218 payload files. This preserves Task47's files and uses the existing strict coverage policy without weakening it. The other two original inventories are used directly.

The coordinator checked 125 explicit pinned evidence references, source-repair reproduction for Task47 and Task49, numeric-setting stage bindings, and all five final frame-byte audits. It read the original archive through a separate read-only PowerShell ZIP inspection: 17,432 class entries, five matching original hashes and lengths, and exactly five singleton owner closures with no omitted nested companions. The original archive remains SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Both final reports for every selected identity use policy `resolved-class-structure-v1`, with zero mismatches, unresolved entries, missing originals or errors in their selected scopes. Their original and recompiled hashes agree with the accepted manifest. Current verifier source SHA-256 is `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; historical verifier source SHA-256 is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

The coordinator did not replay compilation, adapters or strict comparisons already performed by the independent auditors. Its one native process only inspected ZIP bytes. The three independent audits retain 109 subprocess receipts, including one source-only Git diff, and 30 strict-comparison invocations across successful and unsuccessful stages. Their exact individual measurements are copied into `coordinator-checks.json`; they are not coordinator replays.

## Adaptations and evidence boundaries

All five units require explicitly recorded adaptations. Coordinates retains two exact assignment repairs. Time Changer retains its witnessed private synthetic method-name restoration. The numeric setting retains source repairs, genuine dependency declaration views, namespace inversion, and three witnessed method/access identity rules. The migrations retain exact source repairs and compiler lookup filtering. Dependency lookup files are not recovered implementations and receive no identity credit.

Each final candidate-derived frame-pruning pass preserves the constant pool, method opcodes and all bytes outside frame structures, as checked by the five pinned byte audits. Together the final audits cover 67 methods; pruning reports retain 52 changed frames and 134 removed local slots. These totals are transformation evidence, not additional recovered classes. For the Time Changer and numeric setting, this byte-preservation statement applies only from the identity-restored intermediate to the final candidate; preceding identity adaptations have their own explicitly qualified evidence.

Failed compilation trials, raw strict mismatches, negative controls, audit snapshots at 668 identities, and historical input-timing qualifications remain immutable. The coordinator reconciles those older snapshots against admission 019 rather than editing them. No original method bodies or original frame data are used as candidate-adapter inputs, and no selected target class is loaded or executed by these measurements.

Structural agreement does not establish original source-text identity, original classfile byte identity, full JVM verification/linkage, runtime equivalence, native/provider availability, standalone buildability, complete module restoration or whole-client readiness. Whole-client readiness remains `UNKNOWN`.

## Append conditions

`review-and-admit.cjs admit` must recheck the current head, all proposal references and upstream seals, validate the reviewed manifest, seal this coordinator tree, and create record 020 exclusively. It must record zero coordinator compiler/strict replays and preserve the independent auditors' measurements. Neither prior admissions nor any sealed audit tree may be modified.
