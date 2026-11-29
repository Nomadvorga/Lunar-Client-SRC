# Config v2: JSON writer source recovery

The current `config-v2.json` manifest compiles the original-name manager with actual **Temurin javac 17.0.19**, coordinated by **JDK 21.0.11**. Compilation succeeds with the existing unchecked/unsafe warning. The unchanged strict oracle still returns **VERIFICATION_FAILED / MISMATCH**, coordinator exit 1 and verifier exit 1:

```text
selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=17431 errors=0 selected_scope=FAIL
```

The writer's 38 instructions, exception table and limits now equal the original under the unchanged parser's exact canonical facts. Its StackMapTable still fails. No class, lambda or frame failure is counted as a pass, and no runtime or whole-JAR parity is claimed.

## Isolated inputs and source change

The first-cycle `decompiled/roundtrip-candidates/config/` tree was copied to `decompiled/roundtrip-candidates/config-v2/` before editing. A separate `config-v2/baseline/sources/` retains byte-identical first-cycle sources. Copied historical evidence retains its old paths and historical status; current v2 evidence is identified below. The old manifest, sources, evidence, original JAR and shared coordinator/verifier were not changed.

Manager source, relative to either source root:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
```

The only source edit is in `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject)`:

```diff
-                if (jsonObject2.entrySet().isEmpty()) continue;
-                jsonObject.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId(), jsonObject2);
+                if (!jsonObject2.entrySet().isEmpty()) {
+                    jsonObject.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId(), jsonObject2);
+                }
```

Reason: the original branches around the add and joins the end of the try block. The decompiled `continue` jumps directly to the loop head and makes javac split the protected region. The guard preserves the empty/nonempty save policy, exception reporting and enhanced-for iteration. There is no nulling, artificial local reassignment, extra callback, loop rewrite or generated-bytecode edit. The summary script verifies this is the complete source-text change after line-ending normalization. The contract source is byte-identical to the first cycle.

## Writer improvement against the preserved baseline

| Fact | First-cycle source / fresh JDK17 baseline | V2 | Original |
| --- | --- | --- | --- |
| Empty-object branch | `68: ifeq 74`, then `71: goto 22` | `68: ifne 83` | `68: ifne 83` |
| Exception table | `[41,71) -> 89`, `[74,86) -> 89` | One `[41,83) -> 86` | One `[41,83) -> 86` |
| Loop exit | `28: ifeq 99` | `28: ifeq 96` | `28: ifeq 96` |
| Try-end jump | `86: goto 96` | `83: goto 93` | `83: goto 93` |
| Handler | `89: astore 4` | `86: astore 4` | `86: astore 4` |
| Back edge | `96: goto 22` | `93: goto 22` | `93: goto 22` |
| Return / code length | `99: return`, 100 bytes | `96: return`, 97 bytes | `96: return`, 97 bytes |
| Instruction count | 39 | 38 | 38 |
| Stack / locals limits | 3 / 5 | 3 / 5 | 3 / 5 |
| Exact writer fact differences | 16 | **1, StackMapTable** | Reference |

The 15 resolved canonical differences comprise the exception table plus instruction indices **11 and 26 through 38**. These are canonical instruction indices, not byte offsets; index 38 is the extra baseline-only instruction fact that disappears. The module remains in slot 3; the per-module JSON object and caught exception both use slot 4. All 38 final instruction facts, handler facts and limits match without helper-name alignment or additional normalization.

## StackMap/local-scope failure retained

All five frame positions now agree: **22, 83, 86, 93, 96**. Their locals and frame encodings still differ. `J` below is `JsonObject`, `I` is `Iterator`, `M` is the module contract. Locals are expanded from the actual frame sequence.

| Offset | Original frame / locals | V2 frame / locals |
| --- | --- | --- |
| 22 | full / `[top, J, I]` | append Iterator / `[this, J, I]` |
| 83 | same / `[top, J, I]` | append M / `[this, J, I, M]` |
| 86 | exception-stack / `[top, J, I]` | exception-stack / `[this, J, I, M]` |
| 93 | same / `[top, J, I]` | chop 1 / `[this, J, I]` |
| 96 | chop 3 / `[]` | chop 1 / `[this, J]` |

Both frames at 86 have an `Exception` stack item. The original discards the dead receiver as `top` at 22 and does not retain the module in the 83/86 frames. Javac retains those types. Original and v2 keep the JSON temporary out of the try-end/handler locals, but this is not full local-scope or frame equality. No safe source-only repair for the dead-`this` frame was demonstrated; no behavior change or class-file rewrite was used to manufacture it.

## Full differences, including facts beyond the CLI cap

The official strict CLI retains only the first 40 differences and clips long values. Both official 40-fact reports are preserved unchanged. A separate read-only diagnostic invokes the **unchanged compiled `RecoveredClassVerifier$Parser`** on original/candidate byte arrays and compares every exact canonical key/value, without the reporting caps. It loads verifier tooling, never a target class. It does not alter the oracle or claim an oracle pass.

`uncapped-canonical-differences.json` retains all **115 baseline** and **100 final** differing facts with full original/recompiled values. The writer decreases from 16 differences to 1. All **99 non-writer difference triples remain identical**. The complete current 100-fact breakdown is:

| Remaining category | Count |
| --- | ---: |
| Original-only exact synthetic-helper method facts | 42 |
| Candidate-only exact `lambda$` helper method facts | 42 |
| Class bootstrap-method fact | 1 |
| Named-method invokedynamic linkage instructions | 3 |
| StackMapTable facts: writer, `HRIOHIIRHHRHHCRORHHIIIICCRRICC`, `IOHICCCIICRHRCRRRHROIHCOCIOICI`, `load` | 4 |
| `load(JsonObject)` local-slot instruction differences | 8 |

The three named-method linkage instructions are canonical indices 17 in `HRIOHIIRHHRHHCRORHHIIIICCRRICC`, 36 in `IOHICCCIICRHRCRRRHROIHCOCIOICI`, and 4 in `ROIOOIHCHOICRHIOIICRIIHCOCCORR`. The eight unchanged load-slot differences are indices 35, 37, 41, 46, 48, 49, 58 and 60: original and candidate assign the string/JSON temporaries to opposite slots 6 and 7. These were beyond the first-cycle retained report and are not newly introduced by v2. No claim is made that writer frames and lambda names are the only remaining class failures.

Four synthetic helper-name mismatches remain, identified by descriptor/bootstrap position, with no renaming or fact-key alignment applied:

| Original name / abbreviated parameters | Javac name | Bootstrap index |
| --- | --- | ---: |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH): Boolean` | `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$0` | 5 |
| `HHOROIOROHOCRHCRCCCHORRCIORIRI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC): boolean` | `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1` | 0 |
| `CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HRIIORRRCCIIHRRIOHOHHIHROCIOHI): void` | `lambda$IOHICCCIICRHRCRRRHROIHCOCIOICI$2` | 2 |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Boolean): void` | `lambda$HRIOHIIRHHRHHCRORHHIIIICCRRICC$3` | 3 |

Separate reobfuscation may be needed for the original helper names; it was not performed. Exact-name declaration/code/frame/linkage differences remain failures.

## Sentry contract blocker

The copied `OOOIOHCCCRHHIIRHHIORRIOIRORICO.java` (`JsonConfigStoreContract`) is excluded from the current manager-only manifest. A fresh combined-source coordinator run with actual JDK17 returns **COMPILE_FAILED**, compile exit 1, **five errors**, zero generated classes and no verifier run. Imports `io.sentry.Attachment` and `io.sentry.Hint`, and the unchanged `Hint.withAttachment((Attachment)new Attachment(...))` expression remain unresolved. Full diagnostics and exact arguments are in `contract-result.json`.

No dependency was downloaded or stubbed, and the reporting body was not simplified. Resolving those missing classes would not by itself establish successful compilation or original parity for the contract.

## Commands, hashes and durable evidence

All fresh artifacts are below `fabric-mod/build/deobfuscation/roundtrip-agent-config-v2/`: `baseline/coordinator/`, `final/coordinator/`, `contract/coordinator/`, per-run verbose javap logs and command records, and `tmp/`. There was no Gradle build, Git write, nested agent or target execution.

The final coordinator command used the following argument values (the executable is concrete JDK21; compiler is concrete JDK17):

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' `
  '-Xmx768m' `
  '-Djava.io.tmpdir=D:\projects\Lunar-client-crack\fabric-mod\build\deobfuscation\roundtrip-agent-config-v2\tmp' `
  'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' `
  '--workspace-root' 'D:\projects\Lunar-client-crack' `
  '--manifest' 'D:\projects\Lunar-client-crack\fabric-mod\tools\deobfuscation\roundtrip-batches\config-v2.json' `
  '--output' 'D:\projects\Lunar-client-crack\fabric-mod\build\deobfuscation\roundtrip-agent-config-v2\final\coordinator' `
  '--javac' 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe' `
  '--timeout-seconds' '180'
```

This is the executed invocation, not a request to overwrite its output: the coordinator requires a fresh output directory. Compiler arguments remain `-J-Xmx768m -proc:none -implicit:none -encoding UTF-8 -g:none --release 17`, an explicitly empty sourcepath, the unchanged original JAR plus existing Guava JAR as classpath, and only the explicit manager source. Exact argument-file content, all diagnostics, launcher versions/executable hashes, source/JAR/tool hashes and official reports are retained in the durable result files.

| SHA-256 item | Value |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Original manager class | `d036ab3f3cd16b04e1c72682a1cafef61dc56d7f861411615f32540145b56219` |
| Fresh baseline class, identical to first-cycle actual-JDK17 class | `0fda5e336df3c6019f6fa4699d188bfa222f32b01042ad163777e0af332fe55c` |
| Final v2 class | `9e3973ce4526c35a2885cf2cfdd92bee08fbda6a7da5d18290903f978b752a70` |
| Final v2 manager source | `f2f9eef465531062c3d102d574c6a1420f9a2ba6fddb4b9f43eb5a3a3c8c6ae3` |
| V2 manifest | `d28f23b4145928eaa5e83c083ad911e69137763c2c19ecc0945e60bfca6abd7c` |

Under `decompiled/roundtrip-candidates/config-v2/evidence/`:

- `cycle-summary.json`: current result, all assertions, exact writer facts/expanded frames, hashes, full diagnostics and residual categories.
- `baseline-result.json`, `final-result.json`, `contract-result.json`: exact commands, versions, hashes, compiler args/diagnostics and complete official report objects; only the huge original-only entry-name arrays are omitted.
- `uncapped-canonical-differences.json`: every baseline/final exact-name differing canonical fact with untruncated values, all writer facts, and all 16 baseline-to-final fact changes.
- `UncappedFactsDiagnostic.java`, `uncapped-diagnostic-command.json`: read-only diagnostic implementation, command, hash and successful exit.
- `writer.original.javap.txt`, `writer.baseline.javap.txt`, `writer.final.javap.txt`: bounded disassemblies, including full writer StackMaps.
- `source-change.patch`, `baseline-manifest.json`, `contract-blocker-manifest.json`, `run-cycle.ps1`, `summarize-cycle.ps1`: source rationale and reproducible bounded commands/checks. Fresh output paths are mandatory for another compilation run.
- `artifact-inventory.json`: final hashes of the new durable scope/manifest/document, excluding the self-referential inventory itself.

The baseline reproduces all 40 historical retained difference triples exactly, as well as the historical class hash. All 15 protected first-cycle/tool/executable inputs checked in each of the three new runs remain hash-identical. No original/raw/overlay/Fabric/other-agent tree was written.
