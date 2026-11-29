# Events v5 — complete result-event and registration-interface helpers

Date: November 29, 2026. **2 new ordinary MATCH identities and 1 new adapted MATCH identity.** These are three distinct additions to the frozen 155 ordinary / 23 adapted baseline. The complete dispatcher remains externally blocked; it was not recompiled merely to repeat the known missing-Hint failure.

## Exact new ordinary identities

1. `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class`
   - Complete result-event constructor, DEFAULT field initialization, generated getter and setter: 3 physical methods, 1 field, **31 equal strict facts**, zero differences.
   - Candidate SHA256 `12f8c905cf57b7e158fe5585a8c044af49f0ff3fe9e843cc6b243f9654e81f8c`.
2. `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
   - Complete real ALLOW/DENY/DEFAULT enum including all synthetic values machinery: 5 physical methods, 4 fields, **77 equal strict facts**, zero differences.
   - Candidate SHA256 `ff2df55223c6b2ebe9db08485dc21ad95c9c6199613fd15ba498c47fb0d1e5a8`.

The ordinary manifest is `fabric-mod/tools/deobfuscation/roundtrip-batches/events-v5.json`. Its complete selected output is 2 MATCH / 0 MISMATCH / 0 UNRESOLVED. No postbuild pass is applied to these two classes.

## Exact new adapted identity

`com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class`

The complete registration interface has four real default registration methods and both existing private static synthetic Runnable-to-event lambda bodies: **6 physical methods, 0 fields, 57 equal strict facts**, zero differences after the explicit adaptation below. It is not an ordinary-compilation match.

Both owned Java files are byte-identical complete copies of the readable decompiler inputs; no wording or declaration repair is needed. `evidence/source-derivation.json` binds the originals and candidate copies. Base, cancellable, debugging and dispatcher-phase classes are binary dependencies, not regenerated or newly counted.

## Every experiment and failure

| Trial/stage | Material configuration | Compiler exit / emitted | Unchanged strict result |
| --- | --- | --- | --- |
| 01 result-event source scope | Actual JDK17, original JAR, real local Lombok, processor disabled | 0 / 2 | 2 MATCH |
| 02 interface source scope, configuration 1 | Same real dependencies, no fastutil | 1 / 0 | No emitted classes; `it.unimi.dsi.fastutil.Pair` missing |
| 03 interface source scope, configuration 2 | Add actual local fastutil 8.5.15 | 0 / 1 | 1 MISMATCH; javac deduplicates two original lambda helpers into one |
| 03 mapping preparation | Existing read-only typed-handle mapping helper | No target compilation or output | Rejected: conflicting one-to-two synthetic mapping |
| 04 interface source scope, configuration 3 | Same source/dependencies, `-XDdeduplicateLambdas=false` | 0 / 1 | 1 MISMATCH; original helper identities differ |
| 04 candidate-only name restoration | Two bijective existing synthetic-name mappings | No compilation / retains 1 | 1 MATCH |

There are **four target-source compiler invocations across two source scopes**: one result-event configuration and three registration-interface configurations. Each scope remains within the coordination limit of three. No extra final subset compilation is used. There are zero dispatcher compiler invocations. All 19 recorded Java tool/compiler/version/strict/evidence invocations have a single command/result receipt and actual exit code in `evidence/invocations.json`; no completed historical compiler, oracle or fixture is replayed.

Actual target compiler is installed Temurin **17.0.19**; inspection/oracle launcher is installed **21.0.11**. Target arguments are release 17, UTF-8, `-proc:none -implicit:none -g:none`, empty sourcepath and the recorded real binary dependency classpath. No lookup exclusions, aliases, stubs, fabricated annotations, downloads or Gradle invocation occur.

The failed mapping is retained. `evidence/compiler-lambda-dedup-option.json` records the actual installed JDK compiler source archive SHA and the exact `LambdaToMethod.java` lines establishing `options.getBoolean("deduplicateLambdas", true)` and its lowering condition. Disabling that compiler optimization emits the two original physical helper bodies separately; no method is duplicated by a bytecode pass.

The unchanged `RestoreSyntheticMethodNames.java` then maps the two already emitted `0x100a` methods, using their corresponding enclosing method and ordered typed LambdaMetafactory handle as proof:

- `lambda$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$0` → `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`, anchored in `(Class,Runnable)V`.
- `lambda$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$1` → `CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, anchored in `(Class,Runnable,int)V`.

Both descriptors are `(Ljava/lang/Runnable;Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`. Full all-output SHA pins, exact existing synthetic access masks, collision checks and candidate forward/inverse canonical serialization equality are enforced. Names and typed references change; no original code/frames, flags, methods or metadata are grafted. No frame pass is needed. The final unchanged strict oracle independently returns MATCH.

## Dispatcher boundary and independent local search

`evidence/local-archive-scan.json` inspects exact existing ZIP entries in **2,786 readable local archives**: 1,059 workspace archives, 1,323 Gradle module-cache archives, and 404 Minecraft library archives. It finds **zero `io/sentry/Hint.class` entries**. This bounded search excludes concurrent v5 directories and ignored build outputs; it is not a claim about every file on the computer, nested archives, or every possible external dependency location.

Two workspace production-smoke self-test fixtures cannot be opened as archives; their paths, lengths and hashes are preserved in `evidence/unreadable-archives.json`, and they are not represented as successfully inspected. The first scan wrapper failed because shell `rg` was unavailable, before any archive measurement; the corrected read-only .NET enumeration performed the one complete scan.

`evidence/dispatcher-blocker.json` hash-binds the sealed v4 compiler diagnostic: the original error-reporting call cannot access **real `io.sentry.Hint`**. No missing type is fabricated or downloaded. Full dispatcher source generation, its pending record representation and later dispatcher lambda/code/frame obligations remain unresolved. Unsupported Record/type-annotation trials and accepted base/cancellable/debugging/phase results are not repeated.

## Durable evidence and terminal seal

- `evidence/all-selected-statuses.json` retains every selected raw/adapted status and complete strict-parser differences, including both raw interface failures.
- `evidence/*-strict.json` retain every selected oracle result, all policy limits and original-only counts. Only the large unselected original-only name lists are omitted from durable compact copies; original full reports remain ignored build outputs.
- `evidence/*-bytecode.json` retain original/candidate physical field/method inventories, actual instructions, handlers, frames and complete unchanged-parser facts. These are read-only supplements and do not replace the oracle.
- Four `evidence/*-classes.zip` archives preserve **every emitted selected class** at each nonempty raw/adapted stage. `evidence/class-archive-inventory.json` verifies exact archive-entry sets and the SHA256 of every class against its emitted inventory. Failed trial 02 has no output and an explicit empty-output receipt.
- `evidence/baseline-dedup.json` verifies all three new identities are absent from both frozen baseline sets (155 ordinary and 23 adapted), with baseline file hashes.
- `evidence/workflow-recoveries.json` preserves the archive-wrapper failure and a reporting-only PowerShell ordered-dictionary failure. Reporting resumed from already read-back selected statuses and validated archive hashes; no completed compiler, verifier, transform, export or archive creation was replayed.
- `protected-hashes.json` is produced by `seal.ps1` after all content writes and verifies original JAR, strict oracle, tools, compiler executables, historical event scopes, frozen baseline JSON files, original source files and measured trial inputs.
- `inventory.json` is the **last durable write**. It enumerates every owned artifact (plus the uniquely owned new manifest and Fabric doc), with repository-relative path and SHA256, except itself. The seal immediately reads every item back and verifies its hash. The terminal inventory SHA is returned to the coordinator outside this self-excluding inventory.

Protected original archive SHA256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Protected unchanged strict verifier SHA256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

Owned build root: `fabric-mod/build/events-v5-proof-01/`. Durable candidate root: `decompiled/roundtrip-candidates/events-v5/`. New Fabric doc: `fabric-mod/docs/deobfuscation/roundtrip/events-v5.md`.

No Git operations, subagents, shared/old-file modifications, target loading/execution, dependency recovery claims, runtime equivalence or whole-client parity claims are made. These are complete selected-class structural matches under the unchanged strict policy.
