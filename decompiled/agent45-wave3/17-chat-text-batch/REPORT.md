# Task 17 — chat, title, tab and boss text helpers

Date: **2026-12-01**. Final status: **5 ORDINARY STRUCTURAL MATCHES; 3 PRESERVED EXCLUSIONS**. Recommendation: **5 ordinary, 0 adapted** for this bounded source-recovery batch. No admission or reservation was written.

## Scope and preservation

All new files are within `decompiled/agent45-wave3/17-chat-text-batch/`. No shared source, generated output, admission, seal or other worker's directory was changed. Existing workspace modifications were left untouched. No target or native code was loaded/executed; no network, install or nested worker was used.

The wave README and Task52 head020 manifest were used for scope and disjointness. The exact head020 baseline contains **682** identities (336 ordinary, 346 adapted); each of the eight selected owner entries and its complete owner-dollar closure is disjoint from that baseline. Every selected closure is a singleton. The eight original classfiles were extracted directly from `lunar-original.jar`, their original bytes and SHA-256 hashes retained, and fresh original-JAR `javap -p -c -s -v` output saved per owner. Full-owner compile classpath is an exact class-entry view of the original JAR with those eight owner classes removed; it contains 17,424 class entries. The candidate classes therefore could not resolve from their originals during compilation.

The unchanged readable and raw CFR inputs were copied into task-owned source trees and hashed. The pinned local Vineflower JAR was used read-only (1,633,863 bytes; SHA-256 `1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d`) on only the eight extracted classes, into a separate task-owned directory. CFR sources were not overwritten.

## Qualified recovered sources

The CFR raw-source batch compiled in isolated JDK17 compiler outputs, with each class compiled using its original classfile release. The application classpath consists of the original-classpath view excluding all eight selected owners plus the already-local Lombok 1.18.30 JAR; the latter supplies `lombok.Generated` only. Annotation processing, implicit source compilation and target sourcepath lookup were disabled. Exact compiler argv, source/classpath pins, streams, exit codes and NUL-delimited argv are retained under `commands/` and `evidence/`.

Both unchanged strict verifiers accepted the final five-class exact scope:

| Owner | Current verifier | Historical verifier |
| --- | --- | --- |
| `com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder` | MATCH | MATCH |
| `com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder` | MATCH | MATCH |
| `com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder` | MATCH | MATCH |
| `com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder` | MATCH | MATCH |
| `com/lunarclient/apollo/mods/impl/ModBossbar` | MATCH | MATCH |

The current and historical reports each show **selected 5, matched 5, mismatched 0, unresolved 0**, with `selected_scope_matches: true` and `whole_original_jar_proven: false`. The candidate-five class bytes were copied byte-for-byte from the isolated CFR compiler output; the pre-copy and candidate hashes are retained in `evidence/candidate-five.json`. This result is a strict structural match for these five classes, not a whole-JAR or runtime-equivalence claim.

## Preserved failures and exclusions

The initial broader eight-class CFR strict comparison is preserved. Current and historical verifiers each report **5 MATCH, 1 MISMATCH, 2 UNRESOLVED**:

- `DisplayTitleMessageOrBuilder` is excluded because the existing source's three `@Deprecated` annotations compile into `Deprecated` metadata absent from the original class. The exact three differences remain in both verifier reports. No source edits or metadata stripping were applied.
- `ComponentType` and `ComponentCarry` are unresolved because the verifiers fail closed on original type-annotation attributes (`RuntimeInvisibleTypeAnnotations`). These classes were not included in the qualified set.

Vineflower is retained as an independent comparison attempt. Its first Java 8-source compile failed for `ModBossbar` at builder chaining (`OptionBuilder.min(float)` unresolved); its Java 17-source compile failed for `ComponentType` because the emitted static constants refer to a non-static generic type parameter. Both diagnostics are preserved exactly. Vineflower emitted five interface classes; its broader strict report shows **4 MATCH, 1 MISMATCH**, the same title deprecation metadata discrepancy. No Vineflower source repairs were attempted.

The full original javap snapshots, both CFR source variants, all eight Vineflower files, every compiler/verifier stream and receipt, both broad verifier reports, both narrow passing reports, and candidate class hashes are retained. There are no discarded failed trials and no unrecorded negative-control runs.

## Reproduction and gates

Receipts are individually stored under `commands/`; `tools/run-stage.cjs` preserves exact arguments/environment overrides and writes per-command stdout, stderr, NUL argv and JSON records. `evidence/toolchain-pins.json`, `evidence/vineflower-pin.json`, `evidence/selection-and-inputs.json`, `evidence/compiler-classpath-pins.json`, and `evidence/candidate-five.json` bind the toolchain and inputs/outputs. Unchanged current and historical verifier sources and their upstream pins are under `tools/current/`, `tools/historical/`, and `evidence/verifier-*-lineage.json`.

`inventory.json` lists every owned file and its byte length and SHA-256, excluding only itself. Reports retain strict-scope boundaries, compiler failures, unqualified sources and the exact recommended scope. No identities have been admitted.
