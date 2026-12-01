# Task 23 — profile-persistence migration helper recovery

Date: December 1, 2026. Status: **complete scope; no eligible owner passed the dual strict recovery gate**.

This task covered slots **0–23**. Slots 24–25 were excluded from this task and remain covered by Task49. The frozen readable navigation sources were copied into `sources-raw/`; no real profile/settings files were opened. All analysis and validation below was static, isolated, and non-executing.

## Result

No slot is classified as recovered. The complete owned inventory is in `inventory.json`; machine-readable per-slot classifications and evidence links are in `result.json`.

| Classification | Slots | Count |
| --- | --- | ---: |
| Compile-complete, current and historical strict mismatch | 3, 4, 8, 10, 11, 12, 16, 18, 19, 22 | 10 |
| Unresolved source/compiler failure | 0, 1, 2, 5, 6, 7, 9, 13, 14, 15, 17, 20, 21, 23 | 14 |
| Recovered | — | 0 |

The ten compile-complete candidates each emitted exactly one owner class, and each original-JAR owner closure is a singleton. That makes them valid strict-verifier inputs, but not recoveries: every current and historical run reported `selected=1`, `matched=0`, `mismatched=1`, `unresolved=0`, `original_missing=0`, and `selected_scope_matches=false`.

## Strict validation

The unchanged verifiers were run independently against the original JAR:

- Original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Current verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Historical verifier source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Raw CFR-source results: `evidence/strict-results.json`.
- Exact-owner Vineflower-source results: `evidence/vineflower-strict-results.json`.

The exact-owner Vineflower pass was a separate repair probe, not a replacement of the frozen CFR inputs. It extracted only the ten original owner classes into `evidence/vineflower-target-input/`, decompiled them into `sources-vineflower-targets/`, compiled each in a fresh isolated output, and reran both unchanged verifiers. It also produced **0 matches** for all ten slots.

Slots 3, 4, 8, and 11 reached instructionally close output in the exact-owner Vineflower pass, but still differed in `StackMapTable` frame encoding. The remaining compile-complete slots retain broader method-code, exception-table, synthetic-method, lambda/bootstrap, or closure differences. No source-only repair was supported by the retained bytecode evidence, so no repaired source or post-compiled bytecode was promoted.

The earlier broad Vineflower invocation did not constrain its archive scan despite the requested filter and produced unrelated sources. Its output is retained as evidence only; it was not a compile input. The corrected exact-owner extraction/decompilation pass is the authoritative alternate-source probe.

## Compilation and unresolved evidence

Each of the 24 frozen sources was compiled separately using the existing `OriginalSourceCompiler` wrapper, Temurin JDK 17.0.19, UTF-8, `-proc:none -implicit:none -g:none --release 17`, an empty sourcepath, and the original JAR as the only target classpath. The two configured hidden lookup exclusions were retained; no dependency source or stub was fabricated.

The ten successful probes emitted one owner class each. The other fourteen emitted no class. Their diagnostics are preserved in `evidence/individual-probes.json` and `evidence/commands/`; notable blockers include malformed nested-class decompiler output (slots 0 and 23), unresolved renamed-type references, missing dependency APIs, an incompatible inferred type, and an ambiguous overload.

## Safety and scope controls

- No target class was loaded or executed; compiler and verifier receipts record `target_classes_loaded_or_executed=false`.
- No network access, dependency installation, Gradle build, client launch, profile read, or service launch was used.
- No shared admission file, shared source, original JAR, verifier source, or other task-owned source input was modified.
- All new scripts, isolated outputs, copied artifacts, command receipts, reports, and evidence are confined to this task directory and its isolated build directory: `decompiled/agent45-wave3/23-profile-persistence-batch/` and `fabric-mod/build/agent45-wave3/23-profile-persistence-batch/`.
- No admission proposal is made because the recovery count is zero.

The result is therefore a complete negative recovery record, not a claim of whole-client readiness or runtime equivalence.
