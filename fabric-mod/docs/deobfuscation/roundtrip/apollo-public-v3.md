# Apollo public API v3: 70 additional strictly matched classes

## Registered result

`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v3.json` has measured ordinary-runner status **`STRUCTURAL_MATCH`**. Its **31 explicit source files emit 70 distinct original classes**, including all nested builders, synthetic constructor-access marker classes, and nested enums. The unchanged strict verifier reports:

```text
selected=70 matched=70 mismatched=0 original_missing=0 unresolved=0 original_only=17362 errors=0 selected_scope=MATCH
```

These are **70 new distinct matches**, with zero overlap against the first 13 and second 41 exact Apollo classes. The older 92 metadata-restored `mods.impl` option holders are also excluded. Referenced dependency originals and matching fragments of excluded sources do not increase the count.

Recovered method areas:

- Download, server-start, and heartbeat requests: constructors, service/type/route methods, builders, `toBuilder`, and text representations.
- Client version, 2D/3D cuboids, block/world/player/HUD positions, beams, holograms, nametags, server links, waypoints, plugin descriptions, packet player information, and block/entity ray-hit values: constructors, accessors, and fluent builders.
- `SimpleOption`, `NumberOption`, `EnumOption`, and `ListOption`: generic option implementations, numeric min/max values, typed builder methods, bridge methods, and synthetic constructor-access classes. The excluded `Option` and `OptionBuilder` sources remain original dependencies and are not counted.
- Future callback registration and success/failure dispatch, including compiler-generated lambdas; pagination accumulation, completion, and timeout removal; Apollo and installed-mod response builders; ping/transfer request builders; transfer response/status implementations.
- Apollo color constants and their real static initialization.

The attempted general protobuf conversion helper and scheduler-based roundtrip manager did **not** pass; no serialization or scheduler parity is claimed for them.

Manifest SHA256:

```text
2d7540eeff874f1d8aa8ea4f3091be779f20a8d41b05f227ccccaba00f50ca6f
```

## Bound, provenance, and actual compiler

`decompiled/roundtrip-candidates/apollo-public-v3/selection.json` freezes exactly **60 distinct tested sources**, in three groups of 20, from `decompiled/render-complete/raw/com/lunarclient/apollo`. No further source was tested. All **125 original top-level/nested/synthetic classes** for those sources were inventoried by exact binary entries, hashed, and disassembled before compilation. Every original has class major **52**, so actual JDK8 was used:

```text
C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

The ordinary unmodified `OriginalRoundtrip.java` runner supplies `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath, and a 768 MB compiler heap. Installed JDK21 launches the runner and verifier tools only. A newer compiler's release emulation was not substituted. The only classpath JARs are:

```text
lunar-original.jar
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441

decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar
14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998
```

Lombok supplies the original retained `Generated` and `NonNull` annotation types; processing remains disabled. No annotation was removed. Configurate serializers were inspected but not tested: the original JAR lacks `org.spongepowered.configurate` classes and no local dependency JAR was available. No dependency was downloaded or stubbed.

There were **six bounded compiler batch trials**, including the final registered run, below the maximum of eight:

| Trial | Sources | Compiler exit | Emitted/compared | MATCH | MISMATCH | UNRESOLVED | Runner status |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | --- |
| `raw-values` | 20 | 0 | 35 | 24 | 2 | 9 | `VERIFICATION_FAILED` |
| `raw-module-values` | 20 | 0 | 40 | 20 | 4 | 16 | `VERIFICATION_FAILED` |
| `raw-helpers` | 20 | 1 | 0 | — | — | — | `COMPILE_FAILED` |
| `typed-helpers` | 20 | 0 | 50 | 39 | 7 | 4 | `VERIFICATION_FAILED` |
| `declaration-order` | 3 | 0 | 13 | 13 | 0 | 0 | `STRUCTURAL_MATCH` |
| `registered` | 31 | 0 | 70 | 70 | 0 | 0 | `STRUCTURAL_MATCH` |

Every emitted class from every trial was compared under the unchanged strict policy. The raw helper compile produced 20 diagnostics and zero classes. Its evidence script then failed at an empty-array `Compare-Object`; `recover-empty-trial.ps1` recorded that completed run from its existing report, compiler arguments, source snapshots, and diagnostics. The compiler/runner was not replayed. The recording guard was fixed before the next distinct trial. That recording failure is retained explicitly in its durable `trial.json`.

## Source-only repairs

**50 of 60 tested files remain byte-identical to raw, including 24 of the 31 accepted sources.** Ten files have documented changes:

- Seven typed/name repairs resolve unqualified nested builder names, colliding API/protobuf imports, and erased generic assignments. `NumberOption` and `Option.number()` restore the original `Number & Comparable<T>` bounds from original class/method `Signature` attributes. Four repaired option implementations pass; `Option`, `ApolloRoundtripManager`, and `NetworkTypes` remain excluded.
- Three response files reorder complete unchanged nested declarations to reproduce original `InnerClasses` ordering with actual JDK8: `ApolloResponse`, `InstalledModsResponse`, and `TransferResponse`. All 13 emitted classes pass. Validation checks moved blocks and surrounding text, allowing only separately recorded terminal-newline differences.

`evidence/source-repairs.md`, `source-repairs.json`, and `declaration-repairs.json` give every replacement/reorder, hashes, original bytecode basis, failed raw snapshots, unchanged block hashes, and strict results. Full original and candidate disassemblies preserve complete attributes where strict-report diagnostic strings abbreviate long values. No class output, metadata, annotation, or oracle was patched.

## Accepted source inventory

Paths below are relative to `com/lunarclient/apollo/`. Class counts include every original/emitted nested and synthetic entry. The machine-readable `evidence/source-dispositions.json` lists all 60 selected sources, every attempt, all hashes, all exact class results/differences, and explicit acceptance/exclusion.

| Accepted source | Classes |
| --- | ---: |
| `api/request/DownloadFileRequest.java` | 2 |
| `api/request/ServerStartRequest.java` | 2 |
| `api/request/heartbeat/ServerHeartbeatRequest.java` | 2 |
| `client/version/LunarClientVersion.java` | 2 |
| `common/cuboid/Cuboid2D.java` | 2 |
| `common/cuboid/Cuboid3D.java` | 2 |
| `common/location/ApolloBlockLocation.java` | 2 |
| `common/location/ApolloLocation.java` | 2 |
| `common/location/ApolloPlayerLocation.java` | 2 |
| `common/location/HudPosition.java` | 2 |
| `common/ApolloColors.java` | 1 |
| `async/future/UncertainFuture.java` | 1 |
| `module/beam/Beam.java` | 2 |
| `module/hologram/Hologram.java` | 2 |
| `module/nametag/Nametag.java` | 2 |
| `module/serverlink/ServerLink.java` | 2 |
| `module/waypoint/Waypoint.java` | 2 |
| `stats/ApolloPluginDescription.java` | 2 |
| `option/SimpleOption.java` | 3 |
| `option/NumberOption.java` | 3 |
| `option/EnumOption.java` | 3 |
| `option/ListOption.java` | 3 |
| `roundtrip/ApolloResponse.java` | 4 |
| `roundtrip/pagination/ApolloPaginationManager.java` | 1 |
| `module/transfer/PingRequest.java` | 2 |
| `module/transfer/TransferRequest.java` | 2 |
| `module/transfer/TransferResponse.java` | 5 |
| `module/modsetting/InstalledModsResponse.java` | 4 |
| `module/packetenrichment/PlayerInfo.java` | 2 |
| `module/packetenrichment/raytrace/BlockHitResult.java` | 2 |
| `module/packetenrichment/raytrace/EntityHitResult.java` | 2 |

## All 29 excluded sources

The following 20 sources are excluded because the unchanged verifier reports unsupported **`RuntimeInvisibleTypeAnnotations`**, on fields and/or methods. Original annotations and sources remain intact:

```text
client/mod/LunarClientMod.java
common/icon/AdvancedResourceLocationIcon.java
common/icon/ItemStackIcon.java
common/icon/SimpleResourceLocationIcon.java
common/profile/Profile.java
common/ApolloComponent.java
module/border/Border.java
module/cooldown/Cooldown.java
module/cooldown/CooldownStyle.java
module/cosmetic/Cosmetic.java
module/cosmetic/Spray.java
module/notification/Notification.java
module/richpresence/ServerRichPresence.java
module/team/TeamMember.java
module/title/Title.java
module/vignette/Vignette.java
option/OptionBuilder.java
option/Option.java
roundtrip/ApolloRequest.java
module/transfer/PingResponse.java
```

`PingResponse` additionally has a top-level `InnerClasses` mismatch; its nested `PingData` remains unresolved. No partial nested acceptance or declaration repair was attempted for that excluded source.

Nine further sources have actual strict bytecode/stack-map differences:

| Excluded source | Retained failure |
| --- | --- |
| `common/ApolloEntity.java` | `equals` branches/boolean-return instructions and stack maps; `hashCode` stack maps. |
| `util/Ranges.java` | Stack-map differences in all four range/positivity methods. |
| `module/cosmetic/options/BodyOptions.java` | Builder `build` stack maps. |
| `module/cosmetic/options/CloakOptions.java` | Builder `build` stack maps. |
| `module/cosmetic/options/HatOptions.java` | Builder `build` stack maps. |
| `module/cosmetic/options/PetOptions.java` | Builder `build` stack maps. |
| `roundtrip/ApolloRoundtripManager.java` | `completeFuture` and timeout-lambda stack maps after its generic typing repair. |
| `roundtrip/pagination/ApolloPaginatedResponse.java` | `isLastPage` stack maps. |
| `network/NetworkTypes.java` | Eight conversion-method stack maps after its type-name repair. |

For example, `Ranges.checkRange` has original chop frame 248 versus recompiled same frame 0; `ApolloPaginatedResponse.isLastPage` has original chop frame 250 versus same frame 0. Exact original/recompiled canonical facts and hashes remain in each strict report, with full disassembly alongside. No source repair was attempted for these instruction/frame failures.

All 29 excluded source files remain under `sources/`. Compile only the manifest's explicit accepted list. Individually matching nested builders or synthetic markers from excluded files are not silently retained. Final generated entries exactly equal the 31 sources' full original closure, with no missing or extra entries.

## Durable evidence and reproduction

Durable root: `decompiled/roundtrip-candidates/apollo-public-v3/evidence/`.

- `preparation.json`: all 60 raw/candidate source SHA256 values and provenance; all 125 original exact entries, binary names, class hashes, and majors; compiler/runtime versions; tool/dependency and prior-manifest hashes; inspected-but-untested dependency exclusions.
- `original-jdk8-verbose.txt` and `original-disassembly-command.json`: full original disassembly for every selected class and exact command.
- `trials/<name>/`: each ordinary manifest/report, expanded compiler arguments, complete diagnostics, exact source snapshots/hashes, every emitted-class hash, original/emitted closure checks, strict results and full raw-report hashes, and full candidate disassembly. No strict report exists for the zero-output raw helper compile.
- `source-repairs.md`, `source-repairs.json`, `declaration-repairs.json`: source-only repair basis, exact changes, and validation.
- `source-dispositions.json`: all selections, every attempt and exclusion, exact differences, hashes, and accepted-proof trial names.
- `registered-report.json`, `registered-compiler.args`, `strict-registered.compact.json`: final runner result, compiler arguments, and every strict report property except the large `original_only` name array. Its exact count, policy, errors, ignored attributes, limitations, hashes, and all 70 selected results remain.
- `evidence.json`: final counts, exact 54 prior-class exclusions and no-overlap check, executed registered command, input/tool hashes before/after, final generated hashes, complete closure verification, full raw-report hash, and limits.
- `artifact-hashes.json`: SHA256 and byte-length inventory of all owned durable artifacts, this note, and the manifest, excluding only the inventory itself.

All new generated outputs are below `fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/`. Durable evidence survives cleanup of those ignored builds. Candidate-root scripts preserve the bounded workflow and refuse to overwrite completed measurement directories.

Reproduce the passing manifest from the repository root using a **new** output directory:

```powershell
$root = (Get-Location).Path
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' `
  '-Xmx768m' (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java') `
  '--workspace-root' $root `
  '--manifest' (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v3.json') `
  '--output' (Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/reproduce-fresh') `
  '--javac' 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe' `
  '--timeout-seconds' '120'
```

The actual measured final directory was `registered/`; `reproduce-fresh/` is illustrative. Final runner, compiler, and verifier exit codes are all **0**. Shared tool SHA256 values were unchanged:

```text
OriginalRoundtrip.java
63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a

RecoveredClassVerifier.java
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991
```

## Scope and ownership

This is strict `resolved-class-structure-v1` equality under unchanged policy, which ignores specified debug attributes and constant-pool layout differences. It is not byte-identical classfile, whole-client parity, source-identity, runtime equivalence, JVM type-flow, or dependency-linkage proof. The 17,362 original-only entries are counted but unverified. Referenced original dependencies, including excluded option bases, pagination base, and scheduler manager, are not recovered source matches.

Writes were confined to the owned candidate subtree, its manifest, this note, and fresh `fabric-mod/build` outputs. Raw/prior sources, original/dependency JARs, shared tools, and Fabric implementation sources were unchanged. No Git commands, Gradle, nested agents, network, client execution, classfile rewriting, metadata output patching, annotation stripping, hidden classpath filtering, or verifier relaxation occurred.
