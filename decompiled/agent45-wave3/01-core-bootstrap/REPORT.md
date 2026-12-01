# Wave3 Task 01 — core bootstrap/lifecycle helper

Status: **COMPILE_BLOCKED_NO_OUTPUT**.

The selected owner is a complete, disjoint scheduler/executor helper closure consisting of the owner and its one original nested class. The admission head remains 682 identities (336 ordinary, 346 adapted); no admission or shared file was changed.

## Evidence

- Original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Original closure: `com/moonsworth/lunar/client/util/IOOIRIRICCIHRCHRIRIROHIRHICROH.class`, `com/moonsworth/lunar/client/util/IOOIRIRICCIHRCHRIRIROHIRHICROH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`; exact class bytes are retained under original-classes/.
- CFR readable and raw inputs are retained under sources/cfr-readable/ and sources/cfr-raw/.
- Local Vineflower 1.12.0 was used read-only; its output and command receipt are retained under sources/vineflower/ and evidence/vineflower-output.json.
- Static JDK 21 javap -v -p -c -s receipts cover the owner and nested owner; -v -p -s receipts cover the bridge/context, stage-context and logger references.
- The initial Vineflower --only attempt produced extra package sources. These are retained under sources/vineflower-broad-screen/ as evidence and excluded from compilation. The corrected Vineflower input archive contains exactly the selected two-class closure.

## Compilation and verification

Each available source variant was compiled in a separate task-owned output directory with JDK 17, release 17, -proc:none -implicit:none -g:none -encoding UTF-8, an empty sourcepath, original JAR plus pinned Guava and Lombok compile-time inputs, and exact hidden target binary names. All three variants failed before emission because shutdown()V calls awaitTermination, which throws checked InterruptedException, while the original method has no declared Exceptions attribute or exception handler. CFR fails at source lines 72 and 76; Vineflower fails at lines 66 and 73. Raw stderr is retained in commands/.

Because no compiler variant emitted a classfile, neither unchanged strict verifier was invoked and the negative control was correctly recorded as skipped. The machine-readable results, diagnostics, hashes and complete command receipts are in result.json and evidence/verification-summary.json.

CFR readable and raw source hashes are compared in evidence/decompiler-comparison.json. CFR uses continue branches in tick(), while Vineflower uses nested else branches around the corresponding operations. Both preserve the shutdown/await/logging order and encounter the same checked-exception barrier. evidence/source-repair-decision.json records why adding a throws clause, handler, helper or replacement platform signature was not established as a faithful repair. This is a measured source blocker, not a proof that no future faithful recovery exists.

## Boundaries

The recovered scope is only the selected owner closure. The bridge/context, stage-context, logger and Guava classes are not claimed as recovered. Structural MATCH is not runtime equivalence, runtime activation, dependency-runtime closure or whole-client readiness. No target/client/native code was executed, no network or installation was used, no git state was changed, and no nested agent was started.
