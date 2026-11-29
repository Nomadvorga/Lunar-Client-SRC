# Automated deobfuscation audit report

Date of this run: 2026-10-23. The report was produced by the new
`tools/deobfuscation/DeobfuscationAudit.java` coordinator. It runs the existing
JDK-only extractors, validates their joins, indexes resources, and writes
per-module dossiers. It does not load or execute original Lunar classes.

## Full audit result

Command used from `fabric-mod/` with Temurin JDK `21.0.11+10`:

```powershell
& "$env:JAVA_HOME/bin/java.exe" -Xmx2G tools/deobfuscation/DeobfuscationAudit.java `
  --jar ../lunar-original.jar `
  --source-root ../decompiled/render-complete/readable `
  --apollo-root ../decompiled/render-complete/readable/com/lunarclient/apollo `
  --registry ../decompiled/render-complete/readable/com/lunarclient/apollo/mods/Mods.java `
  --asset-root ../decompiled/render-assets `
  --output build/deobfuscation/audit/full
```

Result: **completed with exit code 0**.

| Result | Value |
|---|---:|
| Original JAR SHA-256 | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Apollo modules | 92 |
| Apollo option declarations | 1,270 |
| Native trace rows | 92 |
| Registry coverage rows | 92 |
| HUD coverage rows | 92 |
| Module behavior owner rows | 89 |
| Method-level static facts | 2,289 |
| Reference-level static facts | 2,654 |
| Readable-source facts | 140 |
| Indexed supported asset files | 903 |
| Fatal cross-artifact findings | 0 |
| Runtime proof claims | false |

All eleven pipeline stages completed successfully:

1. `ModuleInventory`
2. `BytecodeIndex`
3. `NativeModuleTrace`
4. `ModuleBehaviorIndex`
5. `ClassAnnotationIndex`
6. `LambdaLinks`
7. core `LinkEvidence`
8. event `LinkEvidence`
9. `EventResourceLinks`
10. `HudOffsetIndex`
11. `EventRegistrationFlow`

The added `ModuleBehaviorIndex` stage produced **2,289** exact owner-method
facts, **2,654** categorized bytecode reference facts and **140** readable-source
token facts across the 89 uniquely matched native owners. It classified static
candidates into lifecycle/render/input/config/network/resource categories. It
does not claim that any of those methods executed or that virtual dispatch was
resolved.

The audit snapshots task-owned pre-existing generated directories and restores
them after the run, including on a failed stage. Intermediate staging folders
are removed after publication into the audit output.

The generated audit intentionally leaves static evidence separate from runtime
behavior. A constructor, annotation, lambda handle or static registration row
is not treated as module activation. Existing generated reports keep their
unresolved rows and `behavioralReviewCompleted=false` boundary.

## Selected file verification

The selected file was:

```text
../decompiled/render-complete/raw/com/lunarclient/common/v1/Direction.java
```

The nearby readable file was used as a comparison reference:

```text
../decompiled/render-complete/readable/com/lunarclient/common/v1/Direction.java
```

Command:

```powershell
& "$env:JAVA_HOME/bin/java.exe" tools/deobfuscation/DeobfuscationAudit.java `
  --file ../decompiled/render-complete/raw/com/lunarclient/common/v1/Direction.java `
  --reference-file ../decompiled/render-complete/readable/com/lunarclient/common/v1/Direction.java `
  --source-root ../decompiled/render-complete/raw `
  --jar ../lunar-original.jar `
  --bytecode-dir build/deobfuscation/bytecode `
  --asset-root ../decompiled/render-assets `
  --output build/deobfuscation/audit/direction
```

Result: **`SOURCE_AND_REFERENCE_MATCHED`**.

Recovered facts:

- package/type: `com.lunarclient.common.v1.Direction`;
- type kind: protobuf `ENUM`;
- exact class entry exists in the original JAR;
- exact class declaration exists in `BytecodeIndex`;
- raw/readable supported declarations match;
- eight enum constants are present, including `UNRECOGNIZED`;
- numeric mapping `0..6` maps to the seven `DIRECTION_*` constants;
- `getNumber()` returns the instance field `this.value` at raw source line 38;
- no semantic rename was needed by the conservative identifier heuristic;
- no original class was executed.

The report does not claim that this enum is a module, that it is registered at
runtime, or that its callers have been behaviorally recovered. It only proves
the facts listed above from source, the companion readable file, and archive/
index identity.

## Output locations

Full audit:

```text
build/deobfuscation/audit/full/
```

Important files:

- `run-manifest.json` — input hashes, stage results and boundaries;
- `reports/audit-summary.md` — aggregate result;
- `reports/module-summary.csv` — one row for every module dossier;
- `reports/unresolved.csv` — unresolved module boundaries;
- `modules/<module>/module.md` — human-readable dossier;
- `modules/<module>/module.json` — machine-readable dossier;
- `modules/<module>/next-task.json` — bounded task for a later reviewer.
- `artifacts/module-behavior/module-behavior.csv` — per-owner behavior summary;
  `method-facts.csv`, `reference-facts.csv` and `source-facts.csv` provide the
  underlying static evidence.

Module directory names include a short stable hash to avoid collisions after
sanitizing module IDs.

Selected file:

```text
build/deobfuscation/audit/direction/file-report.md
build/deobfuscation/audit/direction/file-report.json
build/deobfuscation/audit/direction/enum-mapping.csv
```

## Verification performed

The new offline self-test passed:

```text
DeobfuscationAudit self-test: PASS (11 assertions)
```

The Gradle task also passed:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot'
$env:GRADLE_USER_HOME = "$PWD/.gradle-user"
.\gradlew.bat --offline --no-daemon deobfuscationAuditChecks
```

Result: `BUILD SUCCESSFUL`.

The review-result verifier fixture also passed:

```text
ReviewResultVerifier self-test: PASS (2 assertions)
```

The behavior-index fixture also passed:

```text
ModuleBehaviorIndex self-test: PASS (2 assertions)
```

The repository-wide offline Gradle check then passed with **654 tests**, 0
failures, 0 errors and 1 unavailable Windows symlink case skipped. Both new
audit self-test tasks were included in that check.

## Known boundaries

- The full audit is static and does not prove runtime reachability or callback
  execution.
- Resource ownership is reported as unresolved unless a source/bytecode link
  proves it; filename similarity is not used as ownership evidence.
- The generated dossiers do not automatically modify Fabric runtime code or
  add browser cards.
- Full audit requires the separately supplied original JAR and decompiled
  source tree. The offline self-test does not require either input.
