# Config v3: original manager load-local recovery

One bounded source trial improves the **original-name configuration manager** beyond config-v2: all eight `load(JsonObject)` local-slot instruction differences are resolved. The actual Temurin **javac 17.0.19** compiler emits one manager class, using the unchanged `OriginalRoundtrip.java` coordinator under **JDK21.0.11**. The unchanged `RecoveredClassVerifier` strictly verifies both fresh emitted manager classes (baseline and selected trial) and rejects both. Final status remains **VERIFICATION_FAILED / MISMATCH**, coordinator exit 1, verification exit 1:

```text
selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=17431 errors=0 selected_scope=FAIL
```

The supplemental uncapped exact-fact diagnostic decreases from **100 to 92 differences**. This is a source/local-allocation improvement, not a strict pass. The easy contract is not selected or counted. There is no whole-JAR, runtime or source-identity claim.

## Inputs, provenance and the only source change

Selected manifest: `fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json`. Source root: `decompiled/roundtrip-candidates/config-v3/sources/`. Relative manager path:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
```

V2 sources were copied before editing. `config-v3/baseline/sources/` is byte-identical to the selected v2 source tree. `config-v3/provenance/config-v2/` retains the v2 document, manifest and complete evidence history, byte-for-byte; its old paths/statuses are historical. No applicable `AGENTS.md` was found in the workspace ancestor chain or the decompiled/fabric-mod descendants.

Within the existing `load(JsonObject)` try block, move the uninitialized JSON declaration after the identifier declaration:

```diff
-                JsonObject jsonObject2;
                 String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId();
+                JsonObject jsonObject2;
```

The original disassembly stores `getId()` into slot **6** at byte offset **84** and the selected/new JSON object into slot **7** at offsets **113/136**. V2's reversed declaration order makes javac reserve JSON slot 6 before allocating identifier slot 7. The v3 declaration order follows the actual original stores. The initializer, evaluation order, enhanced-for iteration, branches, exception region, JSON selection/version policy, reporting and callbacks are unchanged. The summary checks that this is the complete source-text change after line-ending normalization. The contract source is byte-identical to v2.

## Exact instruction result

| Fact | V2 / fresh baseline | Selected v3 | Original |
| --- | --- | --- | --- |
| Identifier store at 84, loads at 87/96/108 | slot 7 | slot 6 | slot 6 |
| JSON stores at 113/136, loads at 115/140 | slot 6 | slot 7 | slot 7 |
| `load` instruction facts | 8 differences | all 78 exact | reference |
| `load` max_stack / max_locals | 3 / 8 | 3 / 8 | 3 / 8 |
| `load` handler | `[77,147) -> 150 Exception` | same | same |
| `load` code length | 184 bytes | 184 bytes | 184 bytes |
| Writer instructions / limits / handler | all 38 exact; 3/5; `[41,83) -> 86 Exception` | unchanged | reference |
| Full exact canonical differences | 100 | **92** | reference |

The resolved unchanged-parser keys are `load/Code/instruction/` indices **35, 37, 41, 46, 48, 49, 58, 60**. These are canonical instruction indices, not byte offsets. Exactly **nine candidate facts** change: those eight instructions, plus the still-failing load StackMapTable. All **91 non-load difference triples** remain identical to v2. V2's writer improvement is preserved; v3 does not recount it as new progress.

The fresh baseline reproduces the v2 class SHA and every one of its 100 uncapped difference triples. Both original and candidate have 341 canonical facts. Full original, baseline and candidate facts and complete untruncated differences are in `evidence/uncapped-canonical-differences.json`.

## Remaining barriers and stop decision

| Remaining strict exact-name category | Count |
| --- | ---: |
| Original-only synthetic helper facts | 42 |
| Candidate-only `lambda$` helper facts | 42 |
| Class BootstrapMethods fact | 1 |
| Named-method invokedynamic linkage instruction facts | 3 |
| Named-method StackMapTable facts | 4 |
| Load-slot instruction differences | 0 |
| Total | **92** |

Named invokedynamic differences remain in `HRIOHIIRHHRHHCRORHHIIIICCRRICC` index 17, `IOHICCCIICRHRCRRRHROIHCOCIOICI` index 36, and `ROIOOIHCHOICRHIOIICRIIHCOCCORR` index 4. The four named-method frame facts belong to writer, `load`, `HRIOHIIRHHRHHCRORHHIIIICCRRICC`, and `IOHICCCIICRHRCRRRHROIHCOCIOICI`.

Concrete frame examples, expanded from the retained exact verbose disassemblies: `T` = manager receiver, `J` = JSON object, `I` = iterator, `M` = module, `S` = String, `P` = enabled property, `Q` = fallback property. Frame stacks are empty unless indicated. Offsets are byte offsets.

| Method / offset | Original locals | Selected javac locals |
| --- | --- | --- |
| `load` 129 | `[T,J,int,int,I,M]` | `[T,J,int,int,I,M,S]` |
| `load` 138 | `[T,J,int,int,I,M,top,J]` | `[T,J,int,int,I,M,S,J]` |
| `load` 150 | `[T,J,int,int,I,M]`, stack Exception | same |
| `load` 174 | `[T,top,int]` | `[T,J,int,int]` |
| `load` 183 | `[]` | `[T,J,int,int]` |
| Writer 22 | `[top,J,I]` | `[T,J,I]` |
| Writer 83 / 86 | `[top,J,I]` | `[T,J,I,M]` (86 stack Exception) |
| Writer 96 | `[]` | `[T,J]` |
| `IOHICCCIICRHRCRRRHROIHCOCIOICI` 60 | `[top,int,I]` | `[T,int,I]` |
| Static `HRIOHIIRHHRHHCRORHHIIIICCRRICC` 55 | `[M]` | `[M,P]` |
| Same static method 81 | `[M]` | `[M,P,Q]` |
| Same static method 94 | `[M]` | `[M,P]` |
| Negation helper 13 / 14 | `[]` | `[helper argument]` (14 stack int) |

The original drops dead receiver/parameters and local types that javac retains, and its frame forms consequently differ. The negation helper's additional frame mismatch is inside the unmatched synthetic-name facts, **not** an additional fifth named-method frame fact in the 92-count table.

Stop after **one source trial**, within the six-trial bound. All load/writer instructions, handlers and limits are now exact. Lexical scoping cannot remove `this` from an instance method's initial locals; no safe source-only repair for the remaining dead-local/frame encodings is demonstrated. No artificial null assignment, reassignment, new branch/callback, frame rewrite or generated-class mutation was used to manufacture a match. Synthetic-name restoration and candidate-only frame pruning are separate coordinator workstreams and were not duplicated here.

## Synthetic-helper handoff

`evidence/synthetic-helper-correspondence.json` supplies the **full owner, exact original and javac names, complete descriptors, all four bootstrap indices, capture/argument order, body descriptions, class/source/JAR hashes, method/instruction canonical SHA-256 values, full paired method facts and every residual differing suffix**. This is a read-only correspondence table, not key rewriting in the verifier.

| Bootstrap | Original helper | Javac helper | Captures / body correspondence |
| --- | --- | --- | --- |
| 5 | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH): Boolean` | `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$0` | no captures; negate input flag, box Boolean; all instructions exact; dead-parameter frame differs |
| 0 | `HHOROIOROHOCRHCRCCCHORRCIORIRI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC): boolean` | `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1` | no captures; Optional map/orElse(false); only suffix difference is nested bootstrap-5 helper reference at instruction 3 |
| 2 | `CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HRIIORRRCCIIHRRIOHOHHIHROCIOHI): void` | `lambda$IOHICCCIICRHRCRRRHROIHCOCIOICI$2` | no captures; supply bootstrap-4 named method reference; all suffix fact values exact |
| 3 | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Boolean): void` | `lambda$HRIOHIIRHHRHHCRORHHIIIICCRRICC$3` | capture property then module; callback Boolean unboxed at slot 2; all suffix fact values exact |

All are `REF_invokeStatic` implementations and `ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC` (`0x100a`). Bootstraps 1 and 4 target existing named method references. No helper name, declaration, bootstrap or synthetic frame failure is counted as a pass.

## Contract and dependencies

The copied `OOOIOHCCCRHHIIRHHIORRIOIRORICO.java` remains excluded. The preserved v2 combined-source result is **COMPILE_FAILED**, five errors, zero generated classes, because real `io.sentry.Attachment` and `io.sentry.Hint` dependencies are absent. That failure was not rerun or represented as a v3 compilation. No Sentry JAR was downloaded, no stub was created, and the reporting body remains unchanged. Existing manager dependencies are only `lunar-original.jar` and the existing Guava 33.3.1-jre JAR, both hashed in current evidence.

## Reproduction and evidence

Successful raw **compilation** and failed strict verification directory:

```text
fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator/
```

The fresh byte-identical v2 baseline is at `.../config-v3/baseline/coordinator/`. Outputs must be fresh; do not rerun into an existing output directory. Selected command executed:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' `
  '-Xmx768m' `
  '-Djava.io.tmpdir=D:\projects\Lunar-client-crack\fabric-mod\build\deobfuscation\roundtrip-agent-config-v3\tmp' `
  'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' `
  '--workspace-root' 'D:\projects\Lunar-client-crack' `
  '--manifest' 'D:\projects\Lunar-client-crack\fabric-mod\tools\deobfuscation\roundtrip-batches\config-v3.json' `
  '--output' 'D:\projects\Lunar-client-crack\fabric-mod\build\deobfuscation\roundtrip-agent-config-v3\trial-01\coordinator' `
  '--javac' 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe' `
  '--timeout-seconds' '180'
```

Compiler invocation uses `-J-Xmx768m -proc:none -implicit:none -encoding UTF-8 -g:none --release 17`, an explicit empty sourcepath, the unchanged original/Guava classpath and only the explicit manager source. Both ordinary pipeline classes are the untouched javac outputs; neither frames nor metadata were postprocessed.

| SHA-256 item | Value |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Original manager class | `d036ab3f3cd16b04e1c72682a1cafef61dc56d7f861411615f32540145b56219` |
| Fresh v2 baseline class | `9e3973ce4526c35a2885cf2cfdd92bee08fbda6a7da5d18290903f978b752a70` |
| Selected raw v3 class | `ad5f6417082888c555c031c54af3951d8c1052b6b1f84aeb232f7981756a7c3a` |
| V2 baseline manager source | `f2f9eef465531062c3d102d574c6a1420f9a2ba6fddb4b9f43eb5a3a3c8c6ae3` |
| Selected v3 manager source | `0a4867d6da37793e584a5fbe5aeb6615eaac870b3d3e56cedb098b8af1e90d26` |
| V3 manifest | `54a62197b646c4c3ad8aeab489305d66821df95fd76678d31f8840f976e41a86` |
| Existing Guava JAR | `4bf0e2c5af8e4525c96e8fde17a4f7307f97f8478f11c4c8e35a0e3298ae4e90` |

Current durable evidence under `decompiled/roundtrip-candidates/config-v3/evidence/`:

- `cycle-summary.json`: selection, assertions, exact resolved facts, residual facts/categories, hashes and stop reason.
- `baseline-result.json`, `trial-01-result.json`: actual commands, compiler args/diagnostics/versions, selected class hashes and strict reports, omitting only the huge original-only entry-name array. Full official reports remain unchanged in raw outputs.
- `uncapped-canonical-differences.json`, `ConfigV3FactsDiagnostic.java`, `uncapped-diagnostic-command.json`: supplemental reflection into the unchanged compiled verifier parser, all 341 original/baseline/candidate facts and complete 100/92 differences. Loads only verifier tooling, never target classes. No normalizations or policy changes.
- `synthetic-helper-correspondence.json`: exact four-helper coordinator handoff with full descriptors and canonical digests.
- `manager.{original,baseline,final}.javap.txt`, `load.*.javap.txt`, `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.*.javap.txt`: complete and bounded disassemblies, including frame encodings.
- `run-cycle.ps1`, `run-diagnostic.ps1`, `summarize-cycle.ps1`, `source-change.patch`, `baseline-manifest.json`: reproducible bounded inputs/commands.
- `protected-before.json`, `protected-after.json`: 42 protected files hash-identical, including original JAR, prior candidate histories, shared tools and concrete JDK executables.
- `artifact-inventory.json`: final owned-file and isolated-build artifact hashes, excluding the inventory itself.

No Git command, nested agent, network operation, Gradle build or target/client execution occurred. Original/raw/readable/overlay trees, prior candidates, shared tools and the oracle were not edited.
