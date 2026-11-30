# Network protocol v11 retry — same-session continuation

**PASS for the complete selected scope:** four new ordinary singleton protocol-interface source units, four exact original classes, zero adapted classes, zero partial units. The worker ran the existing assignment in `decompiled/roundtrip-candidates/network-protocol-v11-retry/`; the earlier `network-protocol-v11/` tree was left untouched.

## Reservations and pins

- Verified `cycle-v11-coordination/reserved-inputs.json`: SHA-256 `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`.
- The reservation snapshot accounts for **622 admitted entries, 43 unadmitted v10 proposal entries, and 517 reserved source-owner roots**. A selected owner is rejected if it equals or is nested under any reserved root. All four source owner closures have zero overlap with admitted entries, proposal entries, and roots.
- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Unchanged verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. Policy: `resolved-class-structure-v1`.
- The selected sources are four singleton interfaces from `com/lunarclient/websocket/emote/v1`; source snapshots equal actual compiler inputs byte-for-byte. The compiler classpath is only `lunar-original.jar`; the exact selected implementations are hidden from lookup. Genuine protobuf class members from that JAR are inventoried separately as declaration suppliers.

## Compiler and verifier trials

1. **Trial 01, release 17:** target compilation exit 0; strict verifier exit 1; 0/4 matches. All four discrepancies were exactly `class/version` (`[52,0]` original vs `[61,0]` compiled), with no other differences, unresolved classes, missing originals, or errors. This complete failed result is retained.
2. **Trial 02, release 8:** same four source files, same JDK 17.0.19+10, same classpath and hidden selected implementations; only `--release` changed to `8`, based on the measured version-only mismatches. Target compilation exit 0; unchanged strict verifier exit 0; selected 4, matched 4, mismatched 0, unresolved 0, missing 0, errors empty. The complete outer-class emissions equal the four original owner closures.

No source patches, classfile rewriting, adapters, pruning, or transformations were used. Actual argv, logs, class outputs, compiler arguments, full strict reports and hashes are in `evidence/`. Full reports are also losslessly gzip-preserved with expanded/compressed digest and length readback. `protected-hashes.json` records pre-run and post-run input identities and timing qualifications. The terminal `inventory.json` covers durable owned files and the unique ignored build scratch tree; class output archives preserve emitted target and runner infrastructure class files.

## Accepted complete units

The ordinary entries and complete unit/source/compiler-input mapping are machine-readable in `accepted-classes.json` and `result.json`. Each selected source emits exactly its one original class; there are no nested or anonymous siblings in the original owner closure.

## Limits

These are static structural matches only. Original source text/comments, JVM verification, runtime linking/behavior, network behavior, a full-client build, and whole-client readiness are not established. The result is a worker handoff and remains pending coordinator review/admission. No client/original target classes were loaded or executed, no peer output was inspected, no shared tools were changed, and no Git or download operation was used.
