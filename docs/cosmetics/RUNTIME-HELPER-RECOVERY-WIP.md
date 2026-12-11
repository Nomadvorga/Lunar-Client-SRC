# Helper and queue recovery at the root build freeze

Root subsequently granted a limited exception for corpus tooling/tests, provenance, reports and documentation. That continuation is complete as schema-3 run `helpers-queues-20261210-r1`: **1,394** complete-controller successes, **1,393** also passing every isolated state, **123** indexed blocks, **2,216,766** passed expression samples and **191,784** passed frames. Independent verification passed, including exact helper bodies/arguments, transitive input/function/random metadata, full queues, primary channel-discard annotations, preserved baseline and current source hashes. All worker files are frozen again; no jobs remain pending. Main production Java and native APIs stayed frozen throughout this exception. See [tagged hashes](runs/helpers-queues-20261210-r1/README.md), [coverage](RUNTIME-CORPUS-COVERAGE.md) and [handoff](RUNTIME-HANDOFF.md). The sections below retain the findings and earlier freeze history.

Production and test Java edits stopped at the user's root build guard. WIP is preserved without reset. Root owns serialized Gradle builds, native integration, the fresh candidate and actual game acceptance. No game, Gradle, installation, commit, push or process termination was performed in this worker.

The standalone `Check-Models.ps1 -ActualAssets` invocation was already running when the guard arrived. It completed successfully: **109 decoder assertions**, **203 runtime assertions**, **1,542 actual-asset assertions**, and full decoding of **1,256 GEO + 1,253 animation JSON + 273 OBJ** with zero failures. Actual target checks still cover **5650 Earmuffs, 5596 Small Particles and 5594 Flame Hands**, four geometries and all 83 target expressions. There are no known Java compile gaps from this standalone run. It does not establish fresh native candidate compilation or in-game acceptance.

## Preserved baseline and completed reporting continuation

The before-change report, unsupported index and runtime receipts/notes are preserved in [baselines/before-helper-resource-recovery](baselines/before-helper-resource-recovery). Its report SHA-256 is `6bf1a960cec5acf59b6985e2df39381554ef81d76ee093ea8e78f32a7363947b`. At the earlier safe point, the full corpus report had not been regenerated. The old 1,255 executable-product count and blocked categories are baseline measurements. The tagged schema-3 run supersedes those reporting gaps while preserving every saved baseline hash.

`RuntimeCorpusCoverage.java` consumes the additive queue program and collects transitive helper inputs/functions. `Verify-RuntimeCorpus.cjs` now targets schema 3 and verifies exact frozen helper text, complete raw queues, source-supported channel-discard annotations, baseline integrity and tagged/current report agreement. It intentionally does not verify the historical schema-2 report with the new schema. `Build-RuntimeEvidence.ps1` generated three additional groups, bringing provenance to 20 groups / 58 original class records. No production implementation was changed under the reporting exception.

The reporting exception covers the coordinated refresh, helper classification, baseline comparison and documentation. Native builds, actual screenshots and game acceptance remain root-owned. The main runtime's blank unknown-easing diagnostic is preserved; report diagnostics are enriched from exact asset names while retaining the raw error.

## Recovered helper registration and resource

The primary manager explicitly loads `lunar:cosmetics/functions.molang`, parses its function signatures and bodies, and registers compiled invokers. Java-name scans missed these helpers because their bodies are resource data. Primary readable evidence is the manager under the Gecko package, `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:60,112-149,250-255`, and `OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:30-47`.

The frozen catalog resource contains **53** definitions. Its SHA-256 is `d93f0c00398caa86b7efd9bce679105efb0228425eb9070623667793075a2648`. Read-only comparison confirms that `MolangFunctions.SOURCE` matches the complete resource byte for byte, and the cached texture resource has the same hash. The resource is a separate catalog asset; it is not packaged inside `lunar-original.jar`.

`MolangFunctions.java` and `MolangExpression.java` now interpret those exact bodies with function-scoped arguments. Original invoker bytecode evaluates declared arguments in the caller's existing scope before replacing the argument map, shares temp/variable state, restores the prior argument scope on normal completion, and ignores surplus argument expressions. `Function.evaluate` checks a minimum argument count. Independent fixtures cover nested argument restoration, persistent body writes, ignored extra arguments and missing external inputs. `math.exp` and `math.sqrt` were added from their original bytecode.

The source formula for `lunar.sigmoid(val, range, coef)` is `(range * 2) / (1 + math.pow(coef, -val)) - range`; no name-based formula was inferred. Resource quirks are retained, including identical `easeincirc`/`easeoutcirc` bodies, unusual `easeinoutbounce` endpoints, and the distinct `lunar.random_integer` body that rounds a ranged `math.random` result. The helper name does not make it equivalent to embedded `math.random_integer`.

**51** resource helpers compile and receive finite focused samples. `lunar.set_tick_step_value` and `lunar.linear_wave` remain explicitly blocked because their actual bodies assign to caller-owned `context.tick_step_value` and `context.pi`. No external-write callback or implicit mutation was introduced. This resolves source availability for all remaining helper names while preserving the existing external-write boundary. Whole-corpus measurements belong to the tagged report.

## Additive queue API

Existing `GeckoStateMachine`, `State` and `Clip(String, Boolean)` record signatures are unchanged. New `GeckoStateMachine.decodeProgram(definitionJson)` returns `Program`, containing the ordinary machine plus immutable per-state queue entries. The new `GeckoAnimationRuntime(model, clips, program)` overload consumes every requested clip. Legacy `decode` and the original runtime constructor remain available; legacy decoding still rejects multiple clips.

Native's owner subsequently adopted `decodeProgram`, `program.machine().modelResource(queries)` and the program runtime constructor, as recorded in its own `INTEGRATION.md`; this worker did not edit that namespace. Product **5543 Autumn Leaf** retains the full `[afk_start, afk(loop=true)]` sequence but remains blocked by the separate animation write `c.toggle1 = 1`. Focused timing fixtures cover the original completion-frame behavior: select the queue head and sample it at the preceding clip's tick, then reset the clock and poll/capture the transition snapshot on the next observed frame. Queue reset, looping and missing later clips are checked. Queue adoption does not establish 5543 game acceptance.

## Spline and Fairy Dust findings

The ten baseline pre/post products are **9893, 9892, 9739, 9738, 9735, 9046, 7801, 7800, 7799 and 7798**. Their affected objects use nested `pre`/`post` vectors and `lerp_mode: "catmullrom"`, without the top-level `vector` required by the primary loader. The original keyframe loader's `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonElement)` reads only a top-level `vector` for objects. The outer animation loader catches the resulting exception and replaces the **entire affected rotation/position/scale channel** with an empty keyframe list. Existing disassembly `lunar-corpus-animation-loader.javap.txt:549-700` confirms the calls and exception handlers. No primary Catmull-Rom implementation was recovered from this path. Portable code continues to report these payloads explicitly rather than silently dropping channels.

The previous diagnosis of **9824 Fairy Dust** as an empty-easing asset was incorrect. Its actual `fairy_satchel_fly` clip has **18** keyframes with `easing: "catmullrom"` across the `group3` and `group4` rotation channels. The adapter derives an empty internal shape for unrecognized easing prefixes and reports that shape, producing `Unsupported Gecko easing: ` with no name. The asset itself has no empty easing string. Original keyframe parsing capitalizes the first character and calls `EasingType.valueOf`; `Catmullrom` is absent, so the outer loader discards the two affected rotation channels. A linear or spline interpolation fallback is unsupported by this primary version. Schema-3 reporting corrects the diagnostic/category and retains the raw error; production code and the measured baseline are unchanged.

## Supplemental version distinction

These read-only archive observations keep versions separate; no supplemental behavior was substituted for primary semantics.

| Archive | Build | SHA-256 | Embedded original Gecko controller |
| --- | --- | --- | --- |
| `lunar-original.jar` | `2.22.6-2622`, git `6d232db` | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` | Present |
| cached `offline/multiver/lunar.jar` | `2.23.33-2650`, git `5938fb6` | `adf8d81093bad4fd53dd34e9362cf6185d1a98dfce79950d5e6de3a0d57720b0` | Absent at primary path |
| cached `offline/multiver/1.21.4/lunar.jar` | `2.23.2-2641`, git `29a43e6` | `f4a6a62df2d548906f272d2d0dc906b6caae6f3592f9e2dae918783324bf3cca` | Present |

None of those three archives contains `assets/lunar/cosmetics/functions.molang`. The separate cached texture resource matches the frozen resource; archive version metadata does not by itself prove an external texture resource belongs to a particular archive build.
