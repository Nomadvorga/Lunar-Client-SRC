# Apollo public API v2: 41 additional strictly matched classes

## Registered result

`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v2.json` has measured runner status **`STRUCTURAL_MATCH`**. Its explicit **35 source files emit 41 distinct original classes**, including all six nested classes. The unchanged strict verifier reports:

```text
selected=41 matched=41 mismatched=0 original_missing=0 unresolved=0 original_only=17391 errors=0 selected_scope=MATCH
```

These are **41 additional distinct classes** beyond the first-cycle 13 accepted Apollo public classes. None of those 13, none of the 92 `mods.impl` option holders, and no generated protobuf contracts are selected or counted. The original JAR is used for dependency originals without counting them as recovered source.

The accepted scope includes nine interfaces, two annotation types, 16 substantive abstract module contracts, 11 response/request/icon/builder classes, and three enums. In particular, this recovers the generic `ApiRequest` and `Future` contracts, recipient factories and their compiler-generated lambda methods, event listener registration, world/module/metadata APIs, `ApolloPlatform`, version request/response builders and assets, resource-location icons, installed-mod requests, and the module contracts listed below. It does not rely on a collection of empty enums.

Manifest SHA256:

```text
4bd8b5f1b92fc42f9ad85e3671801b2e1b8dc798137b6ec455b7c7ec86c31de0
```

## Inventory, provenance, and compiler

The bounded inventory starts at `decompiled/render-complete/raw/com/lunarclient/apollo`. It records 205 public top-level source declarations after excluding `mods/impl`, generated `v1` protocol packages, `relocate`, and `internal`. It records each source path, hash, declaration, line count, prior-first-cycle flag, and selection flag in the candidate's `evidence/inventory.json`. Exactly **40 additional source files** were selected for this cycle. No further sources were added after that bound.

Every original selected class header was inspected with actual JDK 8 `javap -p -s`; all original nested-class headers were also captured. Initial selected-class `javap -p -c -s -verbose` output remains under the dedicated build directory. Full original and initial candidate disassemblies for every strict failure are durable, including the complete `InnerClasses` and stack-map facts that the verifier's own diagnostic strings abbreviate.

All 40 raw candidates compiled individually with actual `javac 1.8.0_492`, producing 46 classes in total. Every emitted class from every attempt was included in the strict trial comparison, including nested classes and any synthetic methods. The final manifest was then compiled afresh through the unchanged `OriginalRoundtrip.java` runner and every final emitted class compared again. The original-versus-emitted top-level/nested class closure was also checked per source; the final generated-entry set exactly equals the verified accepted closure.

Required actual compiler:

```text
C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

Both verifier and registered-runner tool launchers use installed **JDK 21.0.11**, not the candidate runtime. Compilation uses `-source 8 -target 8`, `-proc:none`, `-implicit:none`, UTF-8, an empty sourcepath, and a 768 MB compiler heap. The registered runner also supplies `-g:none`. A newer compiler's `--release 8` was not substituted for actual JDK 8 compilation.

The only classpath JARs are the existing local `lunar-original.jar` and existing local `decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar`. Lombok supplies the original retained `Generated`/`NonNull` annotation types; annotation processing is disabled. No annotations were removed. Dependency SHA256 values are:

```text
lunar-original.jar
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar
14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998
```

## One bytecode-backed source repair

Thirty-nine of the 40 final candidate files remain byte-identical to raw, including all five excluded files. Of the 35 manifest sources, 34 remain byte-identical to raw. The only repaired file is `ApolloPlatform.java`.

The original `ApolloPlatform.class` has `InnerClasses` entries ordered `Platform`, then `Kind`. CFR's raw source declares `Platform`, then `Kind`, but actual JDK 8 recompilation emits the entries in the opposite order and fails the unchanged verifier. Moving the **unchanged** `Kind` declaration block before the **unchanged** `Platform` block restores the exact original class attribute. Both nested enums also independently match. The file patch additionally removes one terminal blank line; names, APIs, annotations, constants, method bodies, visibility, and enum contents are unchanged.

The repair comparison reports:

```text
selected=3 matched=3 mismatched=0 original_missing=0 unresolved=0 original_only=17429 errors=0 selected_scope=MATCH
```

The rejected raw form is retained at `evidence/excluded-raw/ApolloPlatform.java`, with its raw/candidate hashes and original mismatch in `repair-evidence.json`. Before compilation, the repair script checks that both declaration blocks and all surrounding characters except terminal newline formatting are unchanged. Two preparatory runs stopped at the more restrictive exact-text guard because the file patch removed the terminal blank line; neither invoked the compiler or verifier. Their empty build directories remain, and the successful fresh measurement is `repair-platform-2/`. These preparation failures are recorded in the durable repair evidence.

## Every selected source and disposition

Paths in this table are relative to `com/lunarclient/apollo/`. A count above one includes every emitted nested class. `MATCH` rows are the manifest's explicit source list; excluded candidates remain under `sources/` and must not be included by a recursive source glob.

| Selected source | Final disposition | Emitted classes |
| --- | --- | ---: |
| `api/ApiRequest.java` | MATCH | 1 |
| `async/Future.java` | MATCH | 1 |
| `event/ApolloListener.java` | MATCH | 1 |
| `event/Listen.java` | MATCH | 1 |
| `module/ApolloModuleManager.java` | MATCH | 1 |
| `module/ModuleDefinition.java` | MATCH | 1 |
| `world/ApolloWorld.java` | MATCH | 1 |
| `world/ApolloWorldManager.java` | MATCH | 1 |
| `recipients/Recipients.java` | MATCH | 1 |
| `recipients/ForwardingRecipients.java` | Excluded: MISMATCH | 1 |
| `stats/metadata/ApolloMetadataManager.java` | MATCH | 1 |
| `stats/ApolloStats.java` | Excluded: UNRESOLVED | 1 |
| `player/ApolloPlayerManager.java` | Excluded: UNRESOLVED | 1 |
| `player/ApolloPlayer.java` | Excluded: UNRESOLVED | 1 |
| `option/Options.java` | Excluded: UNRESOLVED | 1 |
| `ApolloPlatform.java` | MATCH after declaration reorder | 3 |
| `api/response/DownloadFileResponse.java` | MATCH | 1 |
| `api/response/ServerHeartbeatResponse.java` | MATCH | 1 |
| `api/response/ServerStartResponse.java` | MATCH | 1 |
| `api/ApiServiceType.java` | MATCH | 1 |
| `api/response/VersionResponse.java` | MATCH | 2 |
| `api/request/VersionRequest.java` | MATCH | 2 |
| `common/icon/ResourceLocationIcon.java` | MATCH | 2 |
| `module/modsetting/InstalledModsRequest.java` | MATCH | 2 |
| `module/paynow/PayNowModule.java` | MATCH | 1 |
| `module/nickhider/NickHiderModule.java` | MATCH | 1 |
| `module/tebex/TebexModule.java` | MATCH | 1 |
| `module/chat/ChatModule.java` | MATCH | 1 |
| `module/richpresence/RichPresenceModule.java` | MATCH | 1 |
| `module/vignette/VignetteModule.java` | MATCH | 1 |
| `module/team/TeamModule.java` | MATCH | 1 |
| `module/nametag/NametagModule.java` | MATCH | 1 |
| `module/beam/BeamModule.java` | MATCH | 1 |
| `module/border/BorderModule.java` | MATCH | 1 |
| `module/cooldown/CooldownModule.java` | MATCH | 1 |
| `module/hologram/HologramModule.java` | MATCH | 1 |
| `module/entity/EntityModule.java` | MATCH | 1 |
| `module/limb/LimbModule.java` | MATCH | 1 |
| `module/staffmod/StaffModModule.java` | MATCH | 1 |
| `module/glow/GlowModule.java` | MATCH | 1 |

The initial unchanged-source comparison was honestly **FAIL**:

```text
selected=46 matched=40 mismatched=2 original_missing=0 unresolved=4 original_only=17386 errors=0 selected_scope=FAIL
```

The five final exclusions and reasons are:

- `ForwardingRecipients`: `forEach(Consumer)` has an exact `Code/StackMapTable` mismatch. The original frames are `[[255,4,[[0],[7,[7,[1,"java/util/function/Consumer"]]],[7,[7,[1,"java/util/Iterator"]]]],[]],[248,15,[],[]]]`; JDK 8 recompilation emits `[[252,4,[[7,[7,[1,"java/util/Iterator"]]]],[]],[250,15,[],[]]]`. No repair or metadata manipulation was attempted.
- `Options`, `ApolloPlayer`, `ApolloPlayerManager`, and `ApolloStats`: the unchanged verifier returns `UNRESOLVED: unsupported method attribute RuntimeInvisibleTypeAnnotations`. Their original annotations and sources are retained; no parity claim is made for these classes, and the verifier was not relaxed.

## Durable evidence and exact commands

The durable root is `decompiled/roundtrip-candidates/apollo-public-v2/evidence/`:

- `evidence.json`: final source provenance and hashes, all 40 source dispositions, every accepted/excluded class result and difference, exact commands, compiler/runtime hashes, unchanged-tool checks, final class list, runner result, and limits.
- `trial-evidence.json`: all 40 individual compiler argument arrays, exit codes, complete diagnostics, emitted-class hashes, source hashes before repair, original-header commands, and the first verifier invocation.
- `strict-trial.compact.json`, `strict-repair.compact.json`, `strict-registered.compact.json`: complete verifier JSON properties and selected results except the large `original_only` name arrays. Their exact `original_only_count` values, policy, errors, ignored attributes, limitations, original/candidate hashes, statuses, and differences remain. Full raw-report hashes are recorded.
- `repair-evidence.json` and `excluded-raw/ApolloPlatform.java`: exact source repair/provenance, original raw failure, all three repair outputs, validation, commands, and preparation failures.
- `original-jdk8-headers.txt`, `original-jdk8-nested-headers.txt`, `original-failures-jdk8-verbose.txt`, and `candidate-failures-jdk8-verbose.txt`: original API headers and full disassemblies underlying all trial failures.
- `registered-result.json` and `registered-compiler.args`: byte copies of the runner's final result and full compiler argument file, including every explicit selected source and `-g:none`.
- `artifact-hashes.json`: final SHA256 inventory of the owned durable files and manifest/note, excluding the hash inventory itself.

The exact executed registered-runner command, expressed in PowerShell from the repository root, is:

```powershell
$root = (Get-Location).Path
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' `
  '-Xmx768m' (Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java') `
  '--workspace-root' $root `
  '--manifest' (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v2.json') `
  '--output' (Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2/registered') `
  '--javac' 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe' `
  '--timeout-seconds' '120'
```

Runner, compiler, and final verifier exit codes are all **0**. The initial trial verifier exit code is **1**, and the standalone repaired-class verifier exit code is **0**. Exact absolute argument arrays and the expanded final compiler arguments are retained in the evidence; no source launcher or candidate runtime has been confused with the JDK 8 compiler.

The unchanged shared tool SHA256 values, measured before and after, are:

```text
OriginalRoundtrip.java
63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a
RecoveredClassVerifier.java
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991
```

The scripts `measure.ps1`, `repair-platform.ps1`, and `finalize.ps1` remain in the owned candidate subtree. They refuse to overwrite their existing measurement output directories or registered manifest. Use a fresh output directory if independently invoking the runner again; do not blindly replay measurement scripts over this evidence.

## Scope and limits

All fresh generated builds are below `fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2/`: 40 per-source compile directories, the exact union `trial-all-emitted/`, full trial reports/disassembly, retained empty preparatory repair directories, the successful `repair-platform-2/`, and the final `registered/`. Build outputs are disposable; the durable evidence above does not depend on preserving their large original-only name arrays.

This is strict `resolved-class-structure-v1` equality under the unchanged verifier's stated policy, which ignores specified debug attributes and constant-pool layout differences. It is not a byte-identical-classfile claim, whole-JAR parity, general semantic proof, source-text identity proof, JVM type-flow verification, dependency linkage check, or runtime execution test. Original-only entries were counted but not verified. Referenced original classes, including excluded interfaces, are dependency originals rather than extra recovered classes.

Writes were confined to the owned `apollo-public-v2` candidate subtree, this note, its manifest, and the dedicated fresh build subtree. Raw sources, the original JAR, other candidates and dependency JARs, shared tools, the verifier, and Fabric implementation sources were not modified. No candidate execution, downloads, Gradle, Git commands, nested agents, stubs, guessed behavior, bytecode patching, metadata stripping, or annotation removal occurred.
