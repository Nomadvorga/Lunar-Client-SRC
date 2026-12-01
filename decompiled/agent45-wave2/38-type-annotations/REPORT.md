# Task 38: existing type-annotation audit verified on synthetic fixtures

Status: **PASS_SYNTHETIC_EXISTING_AUDIT**. No new extractor was needed for this bounded task. The existing `fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java` already decodes visible/invisible type annotations at class, field, method, and nested Code scope. This task adds an owned regression harness and reproduction script, without changing that tool or published outputs.

New proof obtained: **287 passing test cases on the same current audit binary**, including 113 new cases. This closes the prior suite's recorded final-binary verification gap. It does **not** establish whole-JAR type-use coverage, recovered source identity, strict class parity, or runtime behavior.

## Inspection and actual coverage gap

Read before implementation:

- `decompiled/agent45-wave2/README.md`.
- `fabric-mod/docs/deobfuscation/README.md`, especially the annotation coverage table and reproduction/remaining-gap sections.
- `fabric-mod/tools/deobfuscation/README.md` lines 183–191 and 286–293.
- `fabric-mod/tools/deobfuscation/CLASS-ANNOTATIONS.md`, especially lines 64–97.
- `fabric-mod/tools/deobfuscation/MEMBER-ANNOTATIONS.md`, especially lines 25–56.
- The full current `TypeAnnotationAudit.java`, existing `TypeAnnotationAuditTest.java`, `JavacTargets.java`, prior `reproduce.ps1`, and saved `tests-summary.json` under `decompiled/roundtrip-candidates/type-annotations-v4/`.
- `fabric-mod/docs/generated/member-annotations/report.json`.

The guides correctly describe the two published annotation indexes' exclusions, but their catalogue does not describe the separate supplemental audit. The audit parser already handles all 22 target types, all four structural type-path kinds, and recursive annotation values. Its CLI compares one exact owner and selection, rather than publishing a full physical-entry annotation index. See the existing source's `parse` (lines 441–529), `typeAnnotation` (530–594), and CLI/limits (716–768).

The saved member-index report supplies this **existing-artifact evidence**, not a newly measured original-JAR extraction:

| Opaque type-annotation attribute envelope | Count |
| --- | ---: |
| class visible | 2 |
| field visible | 94 |
| field invisible | 423 |
| method visible | 717 |
| method invisible | 4,366 |
| Total reported envelopes | **5,602** |

These are attribute counts, not annotation counts or distinct class owners. That saved index parsed 17,432 classes but skipped the internals of 214,373 Code attributes, so its Code-nested type-annotation count is **unknown**, not zero. Its supplied-original-JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; this task did not read or hash that JAR.

The earlier v4 evidence records 174 unique test cases, three initial failures followed by three successful fixture rechecks, and `all_cases_run_on_final_binary: false`. Here, all 174 were run successfully against the current unchanged source compiled into this task's owned build tree. This is new verification, not an assertion that the original report was invalid.

## Owned implementation

- `tests/ScopeRegression.java`: tests the existing package-visible parse/compare APIs and reuses the existing synthetic classfile builder. It does not duplicate or weaken the extractor.
- `reproduce.ps1`: records actual argument arrays, exit codes, compiler versions, input and binary hashes, static javap evidence, and protected-file comparisons. It refuses an existing attempt destination.
- `evidence/run-01/`: recorded outputs and synthetic inventory.
- `fabric-mod/build/agent45-wave2/38-type-annotations/run-01/`: task-owned compiled audit/test binaries and synthetic fixture classfiles; exact paths and hashes are in `evidence/run-01/build-inventory.json`.

No source, sealed candidate, generated index, or binary outside the two authorized Task 38 trees was written.

## Verification results

| Check | Observed result |
| --- | --- |
| Existing current-source suite | **174 cases, 0 failures** |
| New scope regression suite | **113 cases, 0 failures** |
| Combined named test cases | **287, 0 failures**; these are case counts, not individual assertion counts |
| Exact-selection difference matrix | 16 cases: each class/field/method/Code annotation change is visible only in its own selected scope |
| Wrong-scope target rejection matrix | 66 cases: each of 22 target types rejected in all three other scope kinds, with the expected scope diagnostic |
| Both compiler fixtures | javac 21.0.11 and 17.0.19, each with `--release 17 -g` |
| Per compiler's primary fixture | 32 type annotations: 19 visible / 13 invisible; 10 annotation attributes |
| Per compiler's coverage | 22 target types, four path kinds, 13 element-value tags, four annotated scope kinds |
| Independent static disassembly | JDK 21 javap confirms all 22 target names, four path names, and both visibilities for each compiler fixture |
| Protected inspected inputs | 10 before/after SHA-256 and size comparisons, all unchanged |

The extra suite also checks exact-selection counters and Code instruction-context placement, four malformed **unselected** scope cases, six reserved target values, an invalid path kind, forbidden nonzero arguments for path kinds 0/1/2, three truncated target/path payloads, missing-selection rejection, and deterministic synthetic serialization. The existing suite additionally covers target indices, local ranges, instruction-boundary offsets, exception targets, duplicate/trailing/truncated attributes, annotation values, limits, and unsupported scopes/versions.

A deliberate limit test passes a structurally valid type-argument path with argument index 255 on an Object-typed field. The audit accepts it because it does not resolve generic arities/type applicability. This is recorded as a **boundary**, not claimed as full semantic validation.

The javac 17 and javac 21 primary fixtures are both 4,114 bytes but have different SHA-256 hashes; their matching coverage counts do not establish byte identity or cross-compiler parity. No cross-compiler inventory-equality claim was made.

## Actual execution

Working directory: `D:/projects/Lunar-client-crack`.

The initial environment inspection checked only the relevant ancestor `AGENTS.md` paths (none existed), JDK availability/version, and whether the owned destination existed. One overbroad repository text search timed out and was narrowed to the tools and existing candidate paths; it made no writes.

The recorded verification invocation was:

```powershell
& './decompiled/agent45-wave2/38-type-annotations/reproduce.ps1' -Attempt run-01
```

Within the script, the following commands actually completed with exit 0. Here `B` means `fabric-mod/build/agent45-wave2/38-type-annotations/run-01`, `E` means `decompiled/agent45-wave2/38-type-annotations/evidence/run-01`, `S` means `decompiled/agent45-wave2/38-type-annotations`, and `P` means `decompiled/roundtrip-candidates/type-annotations-v4`; these are abbreviations in this report only. The receipts contain the full real argument arrays.

```text
JDK21/bin/java.exe -version
JDK21/bin/javac.exe -version
JDK17/bin/javac.exe -version
JDK21/bin/javac.exe -encoding UTF-8 --release 17 -d B/tool-classes fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java P/tests/TypeAnnotationAuditTest.java S/tests/ScopeRegression.java
JDK21/bin/javac.exe -encoding UTF-8 --release 17 -g -d B/fixture21-classes P/tests/JavacTargets.java
JDK17/bin/javac.exe -encoding UTF-8 --release 17 -g -d B/fixture17-classes P/tests/JavacTargets.java
JDK21/bin/java.exe -Xmx512m -cp B/tool-classes TypeAnnotationAuditTest B/fixture21-classes E/existing-tests.json
JDK21/bin/java.exe -Xmx512m -cp B/tool-classes ScopeRegression B/fixture21-classes B/fixture17-classes E
JDK21/bin/javap.exe -p -v B/fixture21-classes/JavacTargets.class
JDK21/bin/javap.exe -p -v B/fixture17-classes/JavacTargets.class
```

`JDK21` is `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot`; `JDK17` is `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot`. Runtime: Temurin 21.0.11+10-LTS. The audit/test compilation targets release 17. No Gradle run, dependency installation, network call, nested agent, original-JAR traversal, or supplied/recovered/fixture-class execution was performed. Java launched only the audit test harnesses.

## Evidence paths

All paths below are relative to this report's directory:

- `evidence/run-01/summary.json`: compact measurements and interpretation flags.
- `evidence/run-01/existing-tests.json`: 174 recorded case outcomes.
- `evidence/run-01/scope-tests.json`: 113 new case outcomes and exact compiler-fixture coverage/hashes.
- `evidence/run-01/scope-inventory.json`: eight synthetic annotations in eight attributes across four distinct scope keys.
- `evidence/run-01/scope-fixture.class`: the handcrafted fixture, retained as data only.
- `evidence/run-01/javap-oracle.json`: two static disassembly checks.
- `evidence/run-01/commands/*.json`: ten exact command/exit/output receipts, including full javap text.
- `evidence/run-01/input-hashes.json`: nine source/executable input fingerprints.
- `evidence/run-01/build-inventory.json`: every emitted build artifact's path/size/SHA-256.
- `evidence/run-01/protected-before.json` and `protected-after.json`: ten unchanged inspected inputs.
- `result.json`: machine-readable status, exact new evidence/source paths, limitations, and next action.

## Remaining limits and next action

The new harness validates existing parser/compare behavior; the production CLI wrapper and full-JAR indexing were not exercised. This is synthetic, static evidence only. Paths are structurally checked, without resolving external generic arities, annotation declarations/retention/applicability, default expansion, erased cast ordinals, or JVM type flow. Code comparison requires an equal symbolic instruction stream, exception table, and max_locals rather than guessing an alignment.

The existing audit accepts non-preview class versions 52–65. Record/module scope, jsr/ret, certain cyclic/bootstrap cases, and budget excess fail closed. Current limits include a 16 MiB class, 8 MiB attribute, 65,535-byte Code, 250,000 nodes, nesting depth 64, 1 MiB symbol, and 16 MiB aggregate symbols. Unknown non-type attribute payloads are bounded/skipped, not verified. Equality remains supplemental; empty/absent attributes stay distinct, and empty selected inventories do not prove recovered code parity.

Next action, if a later task authorizes integration: document this supplemental tool in the shared catalogue and design a redacted full physical-entry inventory adapter with explicit record/module/multi-release/duplicate-entry/partial-failure handling. Reuse the existing decoder and these tests rather than declaring type-use tooling absent or launching a full original-JAR regeneration to answer the bounded question. Any annotation counts for Code or the entire original JAR still require a separately scoped extraction.
