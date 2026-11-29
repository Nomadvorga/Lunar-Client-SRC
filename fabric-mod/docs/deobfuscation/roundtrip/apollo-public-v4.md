# Apollo public API v4: 16 new strict matches

November 29, 2026. The registered ordinary manifest is
`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v4.json`.
Its **13 source files emit 16 original classes**, including all three anonymous
`TypeToken` classes, with status **STRUCTURAL_MATCH**:

```text
selected=16 matched=16 mismatched=0 original_missing=0 unresolved=0 original_only=17416 errors=0 selected_scope=MATCH
```

Registered manifest SHA256:
`7aef5afd3165205653b31ef30824e7f5896360c0b6528bf64f59c508221ef3d0`.

These are **16 new distinct ordinary matches**, with zero overlap against the
previous **13 + 41 + 70 = 124** Apollo matches and the **92 historical
metadata-restored option holders**. Their exact entry lists are preserved in
`evidence/preparation.json` and `evidence/evidence.json`. No fragment of an
excluded source, referenced original dependency, or prior result increases
this count.

## Selected next closure and bounds

The third-cycle checkpoint, v3 report, v2 report and prior selected inventories
were read before selection. `selection.json` freezes **29 previously untested
distinct sources**, against the limit of 40. No completed v1/v2/v3 trial was
repeated. The next scope joins remaining module APIs and their real option
initializers with transfer response consumption, stopwatch/timer packet
producers, option containers, notification events, and a world registry.

All **34 original top-level/nested/anonymous classes** for these 29 files were
inventoried by exact archive entry, SHA256 and class major, and fully
disassembled before compilation. Every selected original has major **52**.
Every emitted class from every batch, including the one class from the failed
compilation, was included in unchanged strict verification. Final acceptance
requires an entire source's original/emitted closure to match exactly.

This is structural progress on a meaningful API/option path. The complete
option-container, packet transport, and scheduler flow is **not recovered**.
`Options`, option bases, player types, protobuf, managers and other referenced
classes remain original binary dependencies. The scheduler-based roundtrip
manager was already measured in v3 and was not retried. The separately
inspected stats heartbeat thread was not selected; no scheduler parity is
claimed. Configurate-backed sources were not tested because the missing local
dependency recorded in v3 remains a boundary; no stubs or downloads were used.

## Actual compiler and unchanged tools

```text
C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

The unchanged `OriginalRoundtrip.java` supplies `-source 8 -target 8`,
`-proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath,
and a 768 MB compiler heap. Installed JDK21 launches the runner and verifier;
it does not compile the candidates in release-emulation mode. No JDK17
candidate split is necessary because all selected originals are major52.

The only classpath JARs are:

```text
lunar-original.jar
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441

decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar
14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998
```

Lombok supplies retained annotation types with processing disabled. No
annotations were stripped. Shared tool SHA256 values, checked before and
after measurements, are:

```text
OriginalRoundtrip.java
63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a

RecoveredClassVerifier.java
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991
```

## Four executed batches

Exactly **four** new compiler batches were run, including registration:

| Batch | Sources | Compile exit | Emitted/compared | MATCH | MISMATCH | UNRESOLVED | Runner status |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | --- |
| `raw-api` | 24 | 0 | 29 | 16 | 2 | 11 | `VERIFICATION_FAILED` |
| `raw-options` | 5 | 1 | 1 | 0 | 0 | 1 | `COMPILE_FAILED` |
| `typed-options` | 5 | 0 | 5 | 0 | 0 | 5 | `VERIFICATION_FAILED` |
| `registered` | 13 | 0 | 16 | 16 | 0 | 0 | `STRUCTURAL_MATCH` |

The `raw-options` compiler log preserves all **11 errors**. Because the runner
does not verify failed compilation output, its one emitted class was checked
once using a separate invocation of the same unchanged verifier. Its
`UNRESOLVED` result, exact command and exit code are durable. No compiler or
strict invocation was replayed after completion or after server restarts.

Twenty-seven of the 29 final candidates remain byte-identical to raw; **all
13 accepted sources** do. The other two candidates have eleven explicit
generic casts to repair CFR's lost typing: ten in `OptionsImpl` and one in
`NetworkOptions`. Exact replacements, original `Signature`/erased-code basis,
source hashes, failed raw snapshots, and terminal-newline normalization are
recorded separately in `evidence/source-repairs.json` and
`evidence/source-repairs.md`. Neither repaired file is accepted. No branch,
method, member, or annotation was removed to pass compilation or verification.

## Accepted complete source closures

Paths below are relative to `com/lunarclient/apollo/`:

| Source | Classes | Recovered area |
| --- | ---: | --- |
| `module/coloredfire/ColoredFireModule.java` | 1 | Override/reset API and client notification contract |
| `module/notification/NotificationModule.java` | 1 | Display/reset API and server/proxy platform policy |
| `module/packetenrichment/PacketEnrichmentModule.java` | 1 | Ten packet/event options, real initializers and constructor registration |
| `module/serverlink/ServerLinkModule.java` | 1 | Resource override/reset, add/remove overloads and reset API |
| `module/title/TitleModule.java` | 1 | Title clearing option, initialization and registration |
| `module/transfer/TransferModule.java` | 1 | Ping/transfer convenience methods building requests and platform policy |
| `module/waypoint/WaypointModule.java` | 2 | Spawn waypoint, default list, typed token, server-handling option and API |
| `module/combat/CombatModule.java` | 1 | Miss-penalty option and registration |
| `module/glint/GlintModule.java` | 1 | Client notification contract |
| `module/inventory/InventoryModule.java` | 1 | Disabled-by-default registration and client notification contract |
| `module/saturation/SaturationModule.java` | 1 | Client notification contract |
| `module/serverrule/ServerRuleModule.java` | 2 | Thirteen server-rule settings, numeric bounds, list token and registration |
| `module/autotexthotkey/AutoTextHotkeyModule.java` | 2 | Blocked-input settings, list token and registration |

The three `$1` classes are actual compiler-emitted anonymous generic
`TypeToken` subclasses, not uncounted implementation details. They each
independently MATCH. The final output contains exactly the full original
closure of the 13 manifest sources, with no extra or missing entry.

## All excluded sources and retained failures

Two sources have actual differences, retained without repairs:

| Source | Strict failure |
| --- | --- |
| `module/ApolloModule.java` | Sixteen differing facts: cached `getId`, `getName`, `getConfigTarget` use original assignment-expression `dup_x1`/return versus candidate store/reload and different stack limits; `definition()` has a StackMapTable difference. |
| `module/stopwatch/StopwatchModule.java` | Three `Deprecated` method attributes are absent in original but emitted by javac for the retained `@Deprecated` source annotations on legacy start/stop/reset overloads. Annotations were not removed. |

Fourteen further source files, comprising **16 original classes**, are
excluded for unchanged-verifier `UNRESOLVED` on original
`RuntimeInvisibleTypeAnnotations`:

```text
Apollo.java
module/cosmetic/CosmeticModule.java
module/modsetting/ModSettingModule.java
module/stopwatch/Stopwatch.java                         (including builder)
module/stopwatch/Timer.java                             (including builder)
module/stopwatch/StopwatchModuleImpl.java
module/tntcountdown/TntCountdownModule.java
module/transfer/TransferModuleImpl.java
world/ApolloWorldManagerImpl.java
option/EmptyOptions.java
option/OptionsImpl.java
option/StatusOptionsImpl.java
network/NetworkOptions.java
event/option/ApolloUpdateOptionEvent.java
```

The exact first unsupported field/method attribute for every class is in its
strict selected report. `UNRESOLVED` is an oracle boundary, **not evidence that
annotations are the only difference**, and does not confer partial method or
nested-class acceptance. Full original and candidate verbose disassemblies
preserve the other bytecode and metadata for diagnosis. All 16 excluded
source files remain under `sources/`; compile only the explicit manifest.

## Durable evidence, commands and seal

Durable root: `decompiled/roundtrip-candidates/apollo-public-v4/evidence/`.

- `preparation.json`: all 29 raw/copy hashes, all 34 original class hashes and
  majors, exact prior124 and historical92 exclusions, tool/dependency hashes,
  versions, previous-tested-source guard and inspected-but-untested boundaries.
- `original-jdk8-verbose.txt` and `original-disassembly-command.json`: full
  original selected-class disassembly and its exact command.
- `trials/<name>/`: source snapshots and hashes, manifest, invocation receipt,
  ordinary report, expanded compiler arguments, complete diagnostics, strict
  selected report, command/exit codes, every emitted hash, complete closure
  checks and full candidate disassembly. `trial.json` retains the SHA256 of the
  full build strict report. Compact reports remove only the large
  `original_only` name array, retaining its exact count and all selected facts,
  differences, policy, errors, ignored attributes and limitations.
- `source-dispositions.json`: every selection, attempt, source hash,
  original/emitted closure, strict result/difference, acceptance/exclusion and
  separately justified source repair.
- `trial-index.json` and `evidence.json`: final counts, commands, immutable-input
  checks, exact new class entries/hashes, no-overlap proof and limitations.
- `evidence-readback.json`: saved-report/byte checks for all 34 selected original
  classes and all 51 emitted entries across the four batches; confirms that
  compact reports preserve every full-report property except `original_only`.
  This is evidence validation, not a repeated compiler or strict-verifier run.
- `artifact-hashes.json`: final SHA256/byte-length inventory of every file in
  this candidate subtree, the manifest and this note, excluding itself only
  from durable scope. Disposable build outputs have class/report hashes in
  trial evidence. Its seal path and SHA256 are handed to the coordinator after
  inventory read-back; no authored artifact is changed afterward.

The executed measurement sequence from the repository root was:

```powershell
& './decompiled/roundtrip-candidates/apollo-public-v4/prepare.ps1'
& './decompiled/roundtrip-candidates/apollo-public-v4/measure.ps1' -Trial raw-api
& './decompiled/roundtrip-candidates/apollo-public-v4/measure.ps1' -Trial raw-options
# Apply only the eleven source casts recorded in evidence/source-repairs.json.
& './decompiled/roundtrip-candidates/apollo-public-v4/record-repairs.ps1'
& './decompiled/roundtrip-candidates/apollo-public-v4/measure.ps1' -Trial typed-options
& './decompiled/roundtrip-candidates/apollo-public-v4/measure.ps1' -Trial registered
& './decompiled/roundtrip-candidates/apollo-public-v4/finalize.ps1'
& './decompiled/roundtrip-candidates/apollo-public-v4/verify-evidence.ps1'
& './decompiled/roundtrip-candidates/apollo-public-v4/seal.ps1'
```

Scripts refuse to overwrite completed measurements and sealed evidence.
They describe the executed bounded workflow, not permission to rerun it.
The final registered command expanded to the following form, with absolute
paths retained in its invocation receipt:

```powershell
$root = (Get-Location).Path
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' `
  '-Xmx768m' (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java') `
  '--workspace-root' $root `
  '--manifest' (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v4.json') `
  '--output' (Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v4/registered') `
  '--javac' 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe' `
  '--timeout-seconds' '120'
```

That output directory is already completed and must not be reused. A separate
coordinator reproduction, if needed later, must use a fresh directory. Final
runner, compiler and verifier exit codes are all **0**.

## Scope and ownership

This establishes unchanged `resolved-class-structure-v1` equality for the
selected output, using the oracle's existing debug/constant-pool policy. It is
not raw class-byte identity, source-text identity, whole-client parity, runtime
equivalence, JVM type-flow verification or dependency-linkage proof. The
17,416 original-only entries are counted but not verified.

Writes were confined to the new `apollo-public-v4` subtree, its manifest,
this note, and
`fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v4/`.
Original/dependency JARs, raw/prior candidate sources, shared tools, overlays,
and Fabric implementation sources were not edited. No Git commands, network,
Gradle, client execution, subagents, classfile rewriting, metadata restoration,
hidden classpath filtering, annotation stripping or verifier relaxation was
used. The coordinator owns any later commit/push.
