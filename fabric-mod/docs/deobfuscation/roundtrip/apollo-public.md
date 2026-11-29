# Apollo public API: measured original roundtrip batch

## Result and scope

The `apollo-public` manifest selects **13 original public classes: nine pure enums and four small interfaces**. Actual JDK 8 compilation succeeded, and the unchanged `RecoveredClassVerifier.java` reported:

```text
selected=13 matched=13 mismatched=0 original_missing=0 unresolved=0 original_only=17419 errors=0 selected_scope=MATCH
```

All 13 selected candidate Java files are byte-identical copies of their corresponding `decompiled/render-complete/raw/` files. Original names, declarations, annotations, empty static blocks, and formatting were preserved. There were no repairs, guessed semantics, stubs, hand-emitted classfiles, or verifier changes. This batch adds ten measured classes beyond the three previously proved enums. It excludes the 92 `com.lunarclient.apollo.mods.impl` holders and generated protobuf contracts.

Manifest: `fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json`.

Source root: `decompiled/roundtrip-candidates/apollo-public/sources`.

The classpath contains only the existing repository-relative `lunar-original.jar`; no additional dependency JARs are needed for these selected classes. `-implicit:none` and an empty `-sourcepath` prevent incidental source compilation.

## Required compiler

Use this actual JDK 8 compiler, including when invoking the coordinator's runner with its explicit `--javac` option:

```text
C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

The manifest's `release: 8` specifies the target release. It does not establish that a newer compiler's `--release 8` uses the same enum lowering. The accepted result was measured with actual `javac 1.8.0_492`, `-source 8 -target 8`, `-proc:none`, `-implicit:none`, an empty sourcepath, and a compiler heap capped at 768 MB.

The verifier ran with `C:\Program Files\Eclipse Adoptium\jdk-25.0.4.7-hotspot\bin\java.exe`, capped at 768 MB. Its policy was `resolved-class-structure-v1`. Its source SHA256 before and after verification was `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

Original JAR SHA256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Exact generated and compared entries

The accepted compile generated exactly these 13 class entries; each was compared against the identically named original JAR entry and returned `MATCH`. No auxiliary or nested classes were generated.

```text
com/lunarclient/apollo/api/ApiRequestType.class
com/lunarclient/apollo/api/ApiResponse.class
com/lunarclient/apollo/async/Handler.class
com/lunarclient/apollo/client/mod/LunarClientModType.class
com/lunarclient/apollo/event/Event.class
com/lunarclient/apollo/event/EventCancellable.class
com/lunarclient/apollo/module/limb/ArmorPiece.class
com/lunarclient/apollo/module/limb/BodyPart.class
com/lunarclient/apollo/module/packetenrichment/raytrace/Direction.class
com/lunarclient/apollo/module/paynow/PayNowEmbeddedCheckoutSupport.class
com/lunarclient/apollo/module/staffmod/StaffMod.class
com/lunarclient/apollo/module/tebex/TebexEmbeddedCheckoutSupport.class
com/lunarclient/apollo/module/title/TitleType.class
```

The three required enums are `api/ApiRequestType`, `module/title/TitleType`, and `client/mod/LunarClientModType`. Their sources remain unchanged for agent 10's independent runtime checks. This agent did not run, develop, or claim those runtime tests.

## Preserved rejected measurement

The initial exploratory compile included one additional unchanged enum:

```text
com/lunarclient/apollo/client/version/MinecraftVersion.class
```

That initial run compiled successfully but returned `selected=14 matched=13 mismatched=1 original_missing=0 unresolved=0 original_only=17418 errors=0 selected_scope=FAIL`, with verifier exit code 1. All four differences concern `Code/StackMapTable` for `isAfter`, `isAfterInclusive`, `isBefore`, and `isBeforeInclusive`. The original's first frame is encoded as frame type 249 (`chop`), while JDK 8 recompilation produces frame type 0 (`same`). The exact canonical facts and original/candidate hashes remain in `strict-verifier.json` and `trial-evidence.json`, and are also persisted with the candidate source provenance in [durable excluded exploratory evidence](../../../../decompiled/roundtrip-candidates/apollo-public/evidence/excluded-minecraft-version.json). Original `javap -p -c -s -verbose` output independently shows the original frame type 249 at each method.

No repair was attempted. The exact raw copy remains at `sources/com/lunarclient/apollo/client/version/MinecraftVersion.java` as a rejected candidate, outside the manifest. Consumers must compile the manifest's explicit source list rather than globbing the source tree. The final accepted compile used its own separate, initially empty `accepted-classes` directory and the 13 manifest sources only.

## Proof artifacts and commands

Durable evidence is stored beside the candidate sources under `decompiled/roundtrip-candidates/apollo-public/evidence/` so it survives cleanup of ignored build outputs:

- [Provenance evidence.json](../../../../decompiled/roundtrip-candidates/apollo-public/evidence/evidence.json): a byte-identical copy of the original final provenance, including all 13 selected source hashes, class hashes, compiler details, commands, results, and limitations. References inside this historical copy retain their original build locations.
- [Complete compact 13-result strict comparison](../../../../decompiled/roundtrip-candidates/apollo-public/evidence/strict-accepted.compact.json): every property of the accepted verifier report is preserved except the large `original_only` name array. The `original_only_count` of 17,419, original JAR hash, policy, all selected entries, both class hashes, statuses, differences, ignored attributes, and limits remain intact.
- [Explicitly excluded MinecraftVersion evidence](../../../../decompiled/roundtrip-candidates/apollo-public/evidence/excluded-minecraft-version.json): the rejected result with all four differences and both class hashes; exact raw/candidate source provenance and hashes; explicit exclusion flags; original trial counts, policy, compiler/command information, limits, and hashes of the full retained trial reports. It is outside the 13 passing manifest selections.

These files were copied or extracted from the existing measurement without rerunning the compiler or verifier. The compact accepted report changes only JSON serialization and omission of `original_only`; no comparison facts were recomputed.

Full generated proof artifacts remain under `fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public/`. This entire generated proof directory, including `accepted-classes/`, `classes/`, and `empty-sourcepath/`, is **ignored** by the existing repository `**/build/` rule and `fabric-mod/.gitignore`'s `build/` rule. Those outputs may be removed by build cleanup; they are not the durable evidence location. The full raw reports were left unchanged:

- `evidence.json`: final command argument arrays, exit codes, summary, compiler/runtime details, source hashes, original/candidate class hashes, generated entries, and retained-trial references.
- `strict-accepted.json` and `strict-accepted.log`: unchanged verifier's successful 13-class report and summary.
- `accepted-classes/`: exactly 13 accepted compiler outputs.
- `accepted-sources.args` and `accepted-compile.log`: explicit accepted source list and successful compiler output (empty log).
- `trial-evidence.json`, `strict-verifier.json`, and `strict-verifier.log`: original 14-class measurement, including the mismatch.
- `classes/`, `sources.args`, and `compile.log`: original exploratory compiler outputs, source list, and successful compiler log.
- `original-javap.txt`: original JDK 8 disassembly of all 14 explored classes.
- `measure.ps1` and `finalize.ps1`: recorded measurement scripts. Their guards deliberately refuse to overwrite prior trial/class artifacts; inspect the existing evidence rather than blindly rerunning them.
- `empty-sourcepath/`: the empty sourcepath used in both compiler invocations.

The measured accepted compiler and verifier commands, expressed in PowerShell from the repository root, were:

```powershell
$root = (Get-Location).Path
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public'
& 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe' `
  '-J-Xmx768m' '-source' '8' '-target' '8' '-proc:none' '-implicit:none' `
  '-sourcepath' (Join-Path $proof 'empty-sourcepath') `
  '-classpath' (Join-Path $root 'lunar-original.jar') `
  '-d' (Join-Path $proof 'accepted-classes') `
  ('@' + (Join-Path $proof 'accepted-sources.args'))
& 'C:\Program Files\Eclipse Adoptium\jdk-25.0.4.7-hotspot\bin\java.exe' `
  '-Xmx768m' (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') `
  '--original' (Join-Path $root 'lunar-original.jar') `
  '--recompiled' (Join-Path $proof 'accepted-classes') `
  '--output' (Join-Path $proof 'strict-accepted.json')
```

Compiler exit code: **0**. Accepted verifier exit code: **0**. Initial exploratory verifier exit code: **1**, retained without modification. Machine-readable evidence contains the exact absolute arguments actually invoked.

## Limits and ownership

This is strict structural equality under the verifier's stated policy, which ignores specified debug metadata and constant-pool layout differences. Class SHA256 values are recorded independently; structural matches do not imply byte-identical classfiles. No whole-JAR parity, JVM type-flow proof, external dependency linkage proof, resource comparison, or runtime equivalence is claimed. Original-only entries were not verified.

Writes were limited to the owned candidate subtree, this manifest, this note, and the dedicated proof directory. Raw/readable decompilations, the original JAR, overlays, shared tools, Fabric sources, and Git state were not modified. No global build or nested agents were used. `OriginalRoundtrip.java` remains coordinator-owned. No applicable `AGENTS.md` was found in repository ancestors or the `decompiled` and `fabric-mod` subtrees.
