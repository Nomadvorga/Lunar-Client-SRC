# All-catalog Gecko runtime coverage

The audit covers all **1,516 catalog Gecko products**. **1,255** execute their complete portable controllers and every forced declared-state probe with explicit synthetic inputs. **261** have explicit blocks: **52** at definition decoding, **139** at runtime construction, and **70** at companion task/state simulation. This is executable coverage, not original-renderer or screenshot equivalence.

[RUNTIME-CORPUS-COVERAGE.json](RUNTIME-CORPUS-COVERAGE.json) contains the product, state, frame, asset, function and expression records. It is compact JSON because the detailed evidence is large. [runtime-corpus-check.json](runtime-corpus-check.json) binds that report to exact model/test/runner sources, catalog bytes and Gson, and verifies that sources/catalog did not change during execution. [RUNTIME-API.md](RUNTIME-API.md) describes integration; [RUNTIME-EVIDENCE.md](RUNTIME-EVIDENCE.md) links original bytecode evidence.

[RUNTIME-UNSUPPORTED-PRODUCTS.json](RUNTIME-UNSUPPORTED-PRODUCTS.json) is the smaller native-facing index of all **261** blocked product IDs, names, definitions and reasons, including errors from isolated probes. [runtime-corpus-verification.json](runtime-corpus-verification.json) records an independent raw-catalog reconciliation: all **4,081** selected asset lengths/hashes, all product IDs, all declared states, **8,454** state/model/context runs, every expected sample time, clip/channel sample accounting, and current source/receipt hashes. It also checks **136,848** expression-like string occurrences and resource associations; input bindings, clip/event identifiers and interpolation names are metadata exclusions. This verifies inventory and accounting without repeating Java execution or establishing numerical equivalence.

## Scope and counts

| Inventory | Count | Meaning |
| --- | ---: | --- |
| Catalog products | 5,860 | All categories; the runtime audit selects Gecko products |
| Gecko products | 1,516 | 644 `single`, 802 `molang`, 70 companion task/state definitions |
| Distinct referenced definitions | 1,514 | Two product pairs share definition resources |
| All local `.gek.json` assets | 1,572 | Includes 58 assets without a selected catalog product; all are inventoried and contribute expressions |
| All local GEO assets | 1,256 | All decode successfully |
| All local animation JSON assets | 1,253 | All decode successfully; 3,878 clips |
| Distinct expression strings | 21,794 | Includes lexical numeric strings; JSON numeric primitives are constants |
| Expressions compiled | 21,161 | 2,158,422 evaluations across 17 fixtures and six times; zero evaluation errors |
| Expressions rejected by compiler | 633 | Original strings, resource associations, roles, first compiler error and example locations are retained |
| Portable declared states probed | 4,217 | 644 single states plus 3,573 molang states in 1,116 declared controllers |
| Portable states passing all isolated runs | 3,777 | Every declared model, GUI/world, all six times |
| Portable states with blocked isolated runs | 440 | Includes failing builders, tracks and missing clips |
| Companion declared states blocked | 280 | Conditions/clips inventoried; task simulation remains unavailable |
| Successful runtime frame calls | 173,454 | Complete-machine and isolated-state calls, with 4,132,374 finite poses checked |
| Runtime frames blocked at construction | 19,446 | Six requested times per failed runtime initialization; separate from attempted calls |
| Failed attempted frame calls | 0 | Constructor/definition blocks must still be counted; this does not imply all products work |
| Track samples passed | 1,125,204 | GUI/world at all six times, independently of controller selection |
| Track samples blocked | 13,536 | Explicit unsupported-feature errors; 337 clips across 113 animation resources have blocked tracks |

Definition asset `decodeStatus=definition-json-inventoried` establishes JSON inventory only. Product `runtimeStatus` and state results establish the separate execution outcome. Geometry/animation decoding is also distinct from runtime support. The existing full asset decoder additionally checks all **273 OBJ** assets, with zero failures.

## Execution method

The requested sample times are **0, 0.05, 0.5, 1, 5 and 20 seconds**, passed to the runtime as ticks multiplied by 20. Each scenario retains one runtime/session and its initially selected geometry across its six observed times. All declared geometries are covered separately by isolated probes. These are six observed render frames; intermediate frames are not simulated. Loop overshoot and transition timing follow the portable observed-frame policy.

The 15 fixed fixtures cover GUI and player preview with wide/slim models; world idle with wide/slim models; moving, crouching, flight, elytra, swimming, AFK, rain, equipment and damage. Two additional scenarios change context at the six times: world → GUI → GUI → world → world → GUI, and idle → moving → crouch → flight → swim → AFK. Exact base inputs, overrides and sequence steps are in the report. Every collected external name receives an explicit synthetic value; most base values are zero, with explicit clocks, ground/owner/timer/random inputs and definition option defaults. The light callback returns a declared synthetic 15, or 4 for the rain fixture, for every flag combination. These fixtures are test inputs, not native query implementations.

Complete-machine probes preserve the original decoded controller/state order. Each frame records controller animation, phase and local/transition clocks. Constructor validation deliberately checks every requested clip/track, including unselected states, so unsupported tracks cannot hide behind a predicate.

Every portable declaration also gets an isolated probe with `plays_when=1`, decoded independently so a failing sibling predicate/builder cannot skip it. All declared model variants are tested in GUI and world contexts at every requested time. This includes declarations replaced by same-named controller registration. A successful isolated run demonstrates executable tracks and transition behavior; it does not prove the real predicate naturally reaches that state. **1,287** products pass all isolated declared-state runs; only **1,255** also pass complete-machine execution.

The separate track pass samples every nonempty rotation/position/scale channel in every clip of all 1,253 animation resources, including clips not selected by any catalog definition. Track validation rejects an unsupported payload anywhere in the track before sampling. Expression evaluation checks finite execution and dependencies; independent numeric expected values come from the focused runtime and actual three-product fixtures, not from this sweep.

## Product outcomes and native inputs

| `runtimeStatus` | Products | Native implication |
| --- | ---: | --- |
| `executed-with-synthetic-inputs` | 1,255 | Complete machine plus all isolated state probes execute under the declared fixtures; supply actual caller inputs |
| `runtime-blocked` | 139 | Definition decodes, but runtime preflight rejects a track/policy/clip |
| `definition-blocked` | 52 | Unsupported predicate syntax/helper or queued builder prevents full decoding |
| `unsupported-companion-task-state-machine` | 70 | AI task/state execution is not implemented |

The minimal-input probe executes **693** products with `Queries.preview(true, false)` alone at all six times: GUI enabled and the wide model selected. An additional **562** of the 1,255 executable products need more caller inputs even in that scenario. Passing this probe does not establish sufficient inputs for world, slim or other native contexts. The report's `requiredCallerInputNames` lists the conservative dependencies from each product's complete definition and animation resource, including unselected clips and native-only expression roles; `requiredCallerFunctions` identifies native light callbacks. `minimalPreviewInputs` records this separate attempt. Missing external queries remain errors; never turn those errors into zero or mark such a product animated successfully.

The 191 portable product blocks partition by the first definition/runtime error as follows. Other unsupported features can coexist; use `blockedExpressionIds`, `functionInventory`, state results and animation `clipRuntime` to see later errors.

| First blocking category | Products |
| --- | ---: |
| Unrecovered Lunar helper | 158 |
| Unsupported variable namespace or caller-input assignment | 18 |
| Pre/post or Catmull-Rom payload | 10 |
| Selected clip `strap` missing from supplied animation resource | 3 |
| Empty easing name | 1 |
| Multiple-clip queue | 1 |

The missing `strap` clips affect products **9351, 9347 and 9342**. Product **9824** has the empty easing. Product **5543** declares `[afk_start, afk(loop=true)]`; the runtime rejects this queue rather than truncating it. Product **8832** assigns `q.is_moving=0` in a predicate, outside the supported internal-write namespaces. Product **5551 Leaf Wings** declares two `main_controller` entries: the original last-registration-wins behavior is implemented, but its selected tracks still require unrecovered helpers. Missing animation bones are reported/skipped according to the recovered processor; **162** products expose at least one such mismatch in an executed natural or isolated probe.

## Unsupported expressions and policies

The 633 rejected expression strings comprise **597** whose first compiler error is an unrecovered helper, **25** whose first error is an unsupported namespace/name, and **11** whose first error is a write to a caller-owned input. Compiler errors are only the first error in each expression. The lexical function inventory independently detects all calls, including calls behind an earlier failing function or assignment.

| Unimplemented Lunar function | Distinct expression strings containing the call |
| --- | ---: |
| `lunar.sigmoid` | 370 |
| `lunar.interval` | 49 |
| `lunar.lopsided_wave` | 65 |
| `lunar.movewave_sin` | 32 |
| `lunar.movewave_cos` | 24 |
| `lunar.linear_wave` | 24 |
| `lunar.smoothclamp` | 20 |
| `lunar.speed_vibration` | 17 |
| `lunar.easeinoutquad` | 9 |
| `lunar.movewave` | 7 |
| `lunar.easeinoutback` | 7 |
| `lunar.smoothmin` | 5 |
| `lunar.easeinback` | 4 |
| `lunar.easeoutback` | 4 |
| `lunar.easeinoutsine` | 4 |
| `lunar.easeinoutquint` | 2 |
| `lunar.set_tick_step_value` | 1 |
| `lunar.random_integer` | 1 |

These overlapping counts must not be summed as failed expressions/products. Standard `math.*` implementations are recovered from original bytecode; they do not supply evidence for Lunar wrappers with similar names or for custom argument/side-effect behavior. `lunar.get_light_level` is recovered separately: two numeric flags become booleans and the caller reads light at the block above the player, with original fallback 15 if player/world is absent. Its explicit `LightLevels` callback is required by product **6834**. `readout.*`, bare `speed`/`flying`, `math.pi`, and writes to external `context/query` inputs remain explicit unsupported features. Internal `temp/variable` writes, blocks, statements, coalescing and standard random functions are implemented and independently checked. `query.anim_time` in predicates and shared mutable contexts still carry the execution-order limitations documented in the API; finite execution does not prove original-frame equivalence for those products.

All animation assets contain **12** `"hold_on_last_frame"` loop strings, **5** `override_previous_animation` fields, **13** clips with particle effects, and **1** timeline. Original loader evidence supports boolean coercion of the loop string to false and ignoring the override field; the runtime now follows those policies and retains decoder diagnostics. Particle/timeline payloads are retained without dispatch. Companion task types are `look_at_target`, `move_to_owner`, `teleport_to_owner` and `random_wander`; no companion movement, pathfinding, cooldown or task continuation simulation is claimed.

## Native boundary and handoff

Model changes add expression/session support and recovered controller/loader policies without changing decoder records, the runtime constructor, or `advance` signatures. Native integration should retain a runtime per cosmetic/player/selected model; provide the actual biped/environment/options/smoothing inputs; use `Frame.transform`/`normalTransform` without adding initial rotation again; and expose unsupported-product diagnostics.

The catalog contains **213** products with `transformations`, **62** with `cosmetic_options`, **32** with `emissive_texture`, **51** with `item_transformation`, and **297** with `animated_texture`. Additional attachment, first-person, translucency, compatibility, hide-body-part and material flags are inventoried per product. Their rendering, resource selection/upload and attachment behavior remains native-owned. Texture pixels, cloth, effects, game launch and screenshot fidelity are outside this audit. No render/cloth/shared/resource files, Gradle, installation, commits, pushes or process termination were used for this work.

Reproduce without Gradle:

```powershell
./tools/cosmetics-recovery/Build-RuntimeEvidence.ps1 -Disassemble
./tools/cosmetics-recovery/Check-Models.ps1 -ActualAssets
./tools/cosmetics-recovery/Check-RuntimeCorpus.ps1
./tools/cosmetics-recovery/Scan-RuntimeHelpers.ps1
node ./tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs
```

Final standalone validation passes **109 decoder assertions**, **107 runtime assertions**, and **1,542 actual-asset assertions**. The latter retain all **83** target expression formulas at seven times. The provenance manifest records **17 evidence groups / 51 original classes**; all original classes are inspected, never executed. The helper search receipt records all 17,432 searched archive classes, 5,226 readable sources, the 19 searched names, archive hash, source-tree digest and candidate matches; a name match alone does not recover a Lunar function's registration or semantics.
