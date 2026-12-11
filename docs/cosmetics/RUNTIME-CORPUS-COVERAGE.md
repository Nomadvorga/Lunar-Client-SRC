# All-catalog Gecko runtime coverage

Run **`helpers-queues-20261210-r1`**, schema 3, audits all **1,516 catalog Gecko products** against the frozen helper/queue implementation. **1,394** pass complete-controller execution with explicit synthetic inputs; **1,393** also pass every forced declared-state probe. **122** have complete-controller blocks, and **5551 Leaf Wings** has a separate isolated-state block, giving **123** entries in the native unsupported index. These results measure portable execution; native rendering and numerical equivalence remain separate acceptance work.

The [tagged run](runs/helpers-queues-20261210-r1/README.md) preserves the report, receipts, evidence manifest, unsupported index, baseline delta and verification. The current [report](RUNTIME-CORPUS-COVERAGE.json) has SHA-256 `fe33d92a8f2ae9c429c771b85d5a49b08f659617f73dcacd68416a7869770844`. [runtime-corpus-check.json](runtime-corpus-check.json) binds it to exact Java/tool sources, catalog and Gson. [RUNTIME-API.md](RUNTIME-API.md) gives the native API contract; [RUNTIME-EVIDENCE.md](RUNTIME-EVIDENCE.md) explains primary source behavior.

## Baseline comparison

The earlier report, notes, receipts and unsupported index remain unchanged in [baselines/before-helper-resource-recovery](baselines/before-helper-resource-recovery). The report hash is `6bf1a960cec5acf59b6985e2df39381554ef81d76ee093ea8e78f32a7363947b`. Independent verification checks every preserved snapshot hash. [runtime-corpus-delta.json](runtime-corpus-delta.json) lists the **139 newly executable product IDs** and **zero complete-controller regressions**.

| Measurement | Preserved baseline | Current run |
| --- | ---: | ---: |
| Complete-controller products passing | 1,255 | 1,394 |
| Products passing complete controller and every isolated state | 1,255 | 1,393 |
| Runtime-blocked products | 139 | 51 |
| Definition-blocked products | 52 | 1 |
| Companion products blocked | 70 | 70 |
| Compiled distinct expressions | 21,161 | 21,733 |
| Compile-blocked distinct expressions | 633 | 61 |
| Passed expression evaluations | 2,158,422 | 2,216,766 |
| Passed runtime frames | 173,454 | 191,784 |
| Frames blocked at initialization | 19,446 | 6,330 |
| Portable declared states passing | 3,777 | 4,123 |
| Portable declared states blocked | 440 | 94 |
| Passed independent track samples | 1,125,204 | 1,136,988 |
| Blocked independent track samples | 13,536 | 1,752 |

The corpus inventory and sample schedule are unchanged. Passing attempted frames does not absorb constructor, definition or companion blocks into successes. The current unsupported index also includes isolated-only failures; the baseline's 261 blocked products all failed complete-controller execution.

## Inventory and execution

| Inventory or check | Count | Meaning |
| --- | ---: | --- |
| Catalog products | 5,860 | All categories; 1,516 select Gecko |
| Gecko machine types | 644 / 802 / 70 | `single` / `molang` / companion task-state |
| Referenced definitions | 1,514 | Two product pairs share resources |
| All local `.gek.json` assets | 1,572 | Includes 58 without a selected product; all contribute to inventory/expressions |
| GEO / animation JSON | 1,256 / 1,253 | Zero decoder failures; 3,878 clips |
| Animation channels | 94,895 | Every nonempty rotation/position/scale channel receives 12 track sample attempts |
| Distinct expression strings | 21,794 | Numeric strings included; numeric JSON primitives are constants |
| Portable declarations | 4,217 | 644 single states + 3,573 molang states in 1,116 declared controllers |
| State/model/context runs | 8,454 | All declared models, GUI and world, all six times |
| Companion states blocked | 280 | Expressions/clips audited separately; task simulation unavailable |
| Finite poses checked | 4,686,660 | During successful complete-controller and isolated frame calls |
| Failed attempted expression evaluations / frame calls | 0 / 0 | Explicit blocks are counted separately |
| Clips / resources with blocked track samples | 84 / 43 | Includes clips unused by selected products |
| Products passing all isolated states | 1,394 | 1,393 also pass complete-controller execution |
| Products with reported missing animation bones | 200 | At least one executed natural/isolated probe; recovered report-and-skip policy |

Definition asset `decodeStatus=definition-json-inventoried` proves JSON inventory only. Geometry/animation decoding, expression compilation/evaluation, complete-controller runs, forced states and native rendering are separate results. Existing full decoder receipts additionally cover all **273 OBJ** assets without failures.

Sample times are **0, 0.05, 0.5, 1, 5 and 20 seconds**, supplied as ticks multiplied by 20. Each scenario retains one runtime/session and its initially selected geometry across these six observed frames. Intermediate frames are not simulated; loop overshoot and transition behavior follow the observed-frame policy. Every declared geometry is covered by separate isolated probes.

The 15 fixed contexts cover GUI and player preview with wide/slim models; world idle with wide/slim models; moving, crouching, flight, elytra, swimming, AFK, rain, equipment and damage. Two sequences supply world → GUI → GUI → world → world → GUI and idle → moving → crouch → flight → swim → AFK at the six times. Exact base inputs, overrides and steps are in the report. Collected external names receive explicit synthetic values, mostly zero, with explicit clocks, ground/owner/timer/random values and definition option defaults. Synthetic light returns 15, or 4 in the rain context, for every flag combination. These are test inputs; native providers must supply actual values.

Complete-controller runs preserve decoded order, full queues and original duplicate registration. Frames record controller clip, phase and local/transition clocks. Preflight validates every requested clip/track, including unselected states. Forced probes independently decode each declaration with `plays_when=1`, covering replaced declarations as well as effective controllers. They establish executable tracks under those inputs, without proving natural reachability.

The separate track pass samples all channels of all animation clips in GUI/world contexts at every time, including unreferenced clips. It validates the entire track before sampling. Independent numeric expectations belong to the focused runtime and actual-target checks; this sweep checks finite execution and coverage accounting.

## Product outcomes and blockers

| `runtimeStatus` | Products | Interpretation |
| --- | ---: | --- |
| `executed-with-synthetic-inputs` | 1,394 | Complete controllers pass all 17 contexts; 5551 has an isolated-only failure |
| `runtime-blocked` | 51 | Definition decodes, but construction rejects a track, namespace, assignment, arity or missing clip |
| `definition-blocked` | 1 | 8832 assigns `q.is_moving=0` in a predicate |
| `unsupported-companion-task-state-machine` | 70 | Companion AI/task simulation unavailable |

[RUNTIME-UNSUPPORTED-PRODUCTS.json](RUNTIME-UNSUPPORTED-PRODUCTS.json) lists **all 123 product IDs**, exact errors and primary-loader annotations. The 52 portable complete-controller blocks partition by their first error as follows; other failures can coexist.

| First block | Count | IDs or evidence |
| --- | ---: | --- |
| Unsupported namespace/name | 23 | `readout.*`, bare `speed`, `math.pi`; full IDs in the index |
| Caller-owned assignment | 14 | Includes 8832 and 5543, plus recovered helper bodies with external writes |
| Too few `lunar.linear_wave` arguments | 1 | 5823; body would also require an external write |
| Pre/post payload without top-level vector | 10 | 9893, 9892, 9739, 9738, 9735, 9046, 7801, 7800, 7799, 7798 |
| `catmullrom` easing | 1 | 9824 Fairy Dust |
| Missing selected `strap` clip | 3 | 9351, 9347, 9342; clips were not fabricated |

**5543 Autumn Leaf** retains `[afk_start, afk(loop=true)]` through `decodeProgram` and the program runtime constructor. Its independent `c.toggle1 = 1` animation write still blocks construction. **5551 Leaf Wings** passes complete-controller runs using original last-registration behavior for duplicate `main_controller` entries. Forcing the replaced declaration exposes an external write, so `allDeclaredStateProbesPassed=false` and it remains in the unsupported index.

**9824 Fairy Dust has 18 `easing: "catmullrom"` keyframes across two rotation channels**, not an empty asset easing. The frozen runtime emits a blank suffix for this unknown easing; the audit adds the actual name and preserves `rawInitializationError`. The primary loader rejects `Catmullrom` through `EasingType.valueOf` and discards the entire affected channel. It also discards whole pre/post channels whose object lacks a top-level `vector`. Across eight distinct animation resources, annotations account for **41 discarded channels / 71 keyframe causes**: two channels / 18 causes for Fairy Dust and 39 / 53 for pre/post objects. The portable runtime still blocks these explicitly; no spline, linear fallback or silent discard was introduced.

The minimal GUI/wide probe passes **694** products with `Queries.preview(true, false)` alone. Another **700** complete-controller successes need additional caller inputs even in that scenario. This probe does not establish sufficient inputs for world/slim contexts. `requiredCallerInputNames` conservatively covers full definition/animation resources, including unselected clips and native-only expression roles; `requiredCallerFunctions` records callbacks. Missing input errors remain explicit.

## Helpers, expressions and source policy

All **53 exact resource definitions** are preserved in `MolangFunctions.SOURCE`, byte for byte with the catalog-pinned `lunar:cosmetics/functions.molang`; **51 bodies compile and receive finite focused samples**. `lunar.linear_wave` and `lunar.set_tick_step_value` are recognized but remain blocked by caller-owned context writes. The 61 expression compilation blocks partition into **26 unsupported namespace/name errors**, **28 external-write errors**, and **7 insufficient-arity errors**. No helper body remains unrecovered. The function inventory probes helpers with their declared arity so recognition cannot conceal body failures.

Function arguments evaluate in the caller's scope before binding a private argument map; nested calls restore the outer arguments, temp/variable state remains shared, and surplus argument expressions are ignored by the recovered invoker. Resource quirks, including identical `easeincirc`/`easeoutcirc`, unusual bounce endpoints and ranged rounding in `lunar.random_integer`, are retained. Persistent runtime sessions clear on `reset()`. The separate `lunar.get_light_level` native callback remains explicit and is required by **6834**: read above the player using numeric flags `!=0`, with original fallback 15 if player/world is absent.

The verifier reconstructs transitive dependencies from the pinned resource and checks every expression's direct functions, expanded functions, symbols and random marker, all helper signatures/inputs, and every product's caller input/callback list. **572 compiled expression strings** invoke recovered resource helpers. **199** expression strings have a conservative potential-random marker; **17** gain it only through `lunar.speed_vibration`'s transitive `math.random` call. The marker includes seeded calls and conditional branches; it does not claim every execution is nondeterministic or replay equivalent. Private `argument.*` names do not leak into caller inputs. Compile-blocked expressions retain lexical metadata only; dependency completeness is claimed for compiled expressions.

Primary provenance remains archive build **2.22.6-2622**, git `6d232db`. Supplemental cached **2.23.2-2641** and **2.23.33-2650** have distinct metadata and do not replace primary semantics. The helper data is an external resource absent from all three inspected archives. The historical Java-name scan remains preserved, but resource registration/invoker evidence supplies the helper semantics. [runtime-source-manifest.json](runtime-source-manifest.json) now contains **20 groups / 58 original class records**, all independently rehashed from the primary archive without execution.

Original loop-string coercion, ignored override fields, exact-1 predicates, duplicate-controller registration and observed-frame timing remain intact. Assets contain 12 `"hold_on_last_frame"` strings, five override fields, 13 clips with particle effects and one timeline. The original loader coerces the strings to false and ignores overrides; effects/timeline payloads are retained without dispatch. Conditional animation providers, companion AI, caller-owned writes, unsupported namespaces, speed policies and native effects remain boundaries. General `anim_time` predicate/shared-context equivalence is unclaimed.

## Verification, native handoff and freeze

[runtime-corpus-verification.json](runtime-corpus-verification.json) passes independent reconciliation of **4,081 asset lengths/hashes, 1,516 products, 4,217 portable states, 280 companion states, 8,454 state/model/context runs and 136,848 expression-like occurrences**. It checks all expected times, queues, track accounting, source hashes, preserved baseline files, helper bytes and dependency metadata. It does not repeat Java execution or establish native fidelity. The verifier's multiline-body reader was corrected after the sweep; the tagged run preserves its original bytes and original audit receipt, with the final verifier hash and reason recorded separately. Java, launcher, evidence generator and report bytes remained unchanged.

Standalone checks pass **109 decoder**, **203 runtime** and **1,542 actual-asset assertions**, covering the original three products, four geometries and all 83 unique target expressions at seven times. Their source hashes still match. Native's [integration handoff](../../fabric-mod/src/client/java/dev/renderhud/cosmetics/render/INTEGRATION.md) records adoption of `decodeProgram`/the program constructor and the separate 5543 write block. Native rendering, textures, biped/first-person attachment, cloth, screenshots and root's integrated candidate build remain separate work.

Reconcile the published run and regenerate its derived index/verification receipts:

```powershell
node ./tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs
```

For a future authorized fresh sweep, select an unused run tag; the launcher refuses to overwrite an existing tag:

```powershell
./tools/cosmetics-recovery/Build-RuntimeEvidence.ps1 -Disassemble
./tools/cosmetics-recovery/Check-RuntimeCorpus.ps1 -RunTag <unused-run-tag>
node ./tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs
```

All worker files are frozen after publication. The limited reporting exception changed corpus tooling/tests, provenance and documentation only. Main production Java, native namespaces/APIs and original assets stayed frozen. No Gradle, game/Prism launch, installation, commit, push, process termination or original-class execution occurred; root retains sequential build and native acceptance ownership.
