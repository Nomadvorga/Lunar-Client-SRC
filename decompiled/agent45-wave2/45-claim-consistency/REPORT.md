# Task 45 — current claim consistency

**Status: COMPLETED_WITH_FINDINGS. Three surviving documentation inconsistencies confirmed.** Scope is limited to HUD global-scale integration, TimeChanger hooks, annotation/record coverage, and admitted recovery counts. The owned folder was absent at the first check. Only this folder was written; all patch text below is proposed, not applied to shared documents or source.

No new recovered class, compiler result, original bytecode result, runtime behavior proof, or whole-client readiness proof was obtained. These findings are new current-text/source/manifest consistency observations. Whole-client readiness remains **UNKNOWN**. No network, nested agent, target/native execution, Gradle, compiler, original-JAR regeneration, Git mutation, or admission was performed.

## Confirmed surviving findings

### CC45-01 — residual ALL-only wording contradicts the live raw-mode/grid adapter

**Priority: medium; confidence: high.** The corrected top of `fabric-mod/docs/deobfuscation/HUD-SCALE.md:9–17`, `HUD-PLACEMENT.md:73–81`, `ONE-TO-ONE-GATES.md:79–86`, and the main deobfuscation `README.md:27` already distinguish persisted AUTO/high-DPI/cache/grid wiring from the absent global render transform. Those corrected statements are **not findings**.

The following older text still survives elsewhere:

- `fabric-mod/docs/deobfuscation/HUD-SCALE.md:436–441`, especially line 439: “the runtime selects Minecraft units explicitly.”
- `fabric-mod/docs/FIDELITY.md:53–55`: real canvas uses an explicit “ALL-style Minecraft GUI grid,” with AUTO/high-DPI/settings/cache grouped into an unconnected boundary.
- Workspace `README.md:35–36`: describes the live Fabric grid wiring as explicitly ALL-style.

Actual source evidence:

- `fabric-mod/src/main/java/dev/renderhud/core/HudScaleSettings.java:9–12`: raw default is `AUTO`, high-DPI default is true.
- `fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java:127–128,161–168`: loads `renderhud-scale.json` and supplies the settings to `MinecraftHudScaleRuntime`; `225` refreshes on client tick.
- `fabric-mod/src/client/java/dev/renderhud/client/MinecraftHudScaleRuntime.java:32–65`: captures window/options, refreshes `OriginalScaledResolutionCache`, and resolves **settings.mode**, actual resolution factor, context and high-DPI snapshot.
- `fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java:358–365,368–395`: production FPS/Coordinates call `scaleRuntime.refresh(client)` and pass its decision to `MinecraftHudCanvas` with `false`.
- `fabric-mod/src/client/java/dev/renderhud/client/MinecraftHudCanvas.java:39–53`: aligns using the decision's selected grid. For production `false`, the effective module scale does **not** acquire the decision's global factor. This remains a real integration limit.
- `fabric-mod/src/main/java/dev/renderhud/core/HudScalePolicy.java:62–80`: AUTO resolves to the base branch. At the explicit stable input r=3, started=true, DPI=1, AUTO produces float global scale approximately 0.666666687 and **grid 2**, while ALL would give **grid 3**. `evidence.json/scale_example` reproduces only this arithmetic in JavaScript with float32 boundaries; no Java target was invoked.

**Why material:** readers are sent back to an obsolete ALL-only port boundary even though the current production alignment path consumes the persisted raw-mode decision. This does not justify claiming that the global render matrix or native lifecycle parity is integrated.

Minimal proposed patch, `fabric-mod/docs/deobfuscation/HUD-SCALE.md:439–441`:

```diff
-and the runtime selects Minecraft units explicitly. Treating any of these as
+and the live adapter resolves its persisted raw mode/high-DPI snapshot.
+`minecraftUnits` remains an explicit compatibility factory. Treating any of these as
 original null/nonfinite guards or full native-scale restoration would overstate
 the recovered behavior.
```

Minimal proposed replacement, `fabric-mod/docs/FIDELITY.md:53–55`:

```text
18 FPS/11 Coordinates полей не менялись. Real canvas применяет pre-scale rounding
по resolved position grid из persisted AUTO/high-DPI settings и отдельного
`OriginalScaledResolutionCache` Fabric adapter. Production callers передают
`compensateGlobalScale=false`, поэтому original global transform не применяется;
parity native cache/callback lifecycle остаётся неподтверждённой.
```

Minimal proposed replacement, workspace `README.md:36`:

```text
  high-DPI/settings callback evidence and limited Fabric resolution/cache/grid wiring;
```

The obsolete source comment in `HudScalePolicy.java:7–8` also still describes an ALL-only port. It is not used as authority for behavior and is outside these proposed guide edits.

### CC45-02 — interior TimeChanger paragraph advertises a nonexistent restoration hook

**Priority: medium; confidence: high.** `fabric-mod/docs/deobfuscation/TIME-CHANGER-IMPLEMENTATION.md:3–7,81–93` was already corrected to describe a tick-updated accessor override and the absence of paired render-scope hooks. Those corrected passages are **not findings**.

Its interior `:74–78` still says the “new client adapter” accepts only a parent-provided `TimeChangerRenderHook` with `applyRenderTime`/`restoreRenderTime`, and has no global state write. This is an internal contradiction, not a rediscovery of the fixed opening/current-boundary text.

Actual source evidence:

- `fabric-mod/src/client/java/dev/renderhud/modules/timechanger/TimeChangerClientAdapter.java:22–35`: the adapter has default/`Clock` constructors and copied settings. `:43–64` refreshes on tick and calls `TimeChangerRenderOverride.clear()` or `.apply(...)`.
- `fabric-mod/src/client/java/dev/renderhud/modules/timechanger/TimeChangerRenderOverride.java:4–21`: time, horizon and fog are **static volatile state**; apply writes them and clear resets them.
- `fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java:216–234,333–342`: `END_CLIENT_TICK` calls `tickTimeChanger`, which calls the adapter.
- `fabric-mod/src/client/java/dev/renderhud/client/mixin/TimeChangerWorldMixin.java:12–18`: the client-world `getTimeOfDay` accessor returns the override while present.
- `fabric-mod/src/main/resources/renderhud.client.mixins.json:6`: registers TimeChanger World/Horizon/Fog mixins.
- The audit scans all **258 current Java files under `fabric-mod/src`**, including tests: **zero** occurrences of `TimeChangerRenderHook`, `applyRenderTime`, or `restoreRenderTime`. Search pattern and per-input hashes are retained in `evidence.json`.

**Why material:** the surviving paragraph falsely describes a scope-restoration contract that does not exist and denies the shared override write. The source does not establish a one-render lifetime. It also does not show packets or persistent world-time writes; those distinct caveats should be retained.

Minimal proposed patch of `TIME-CHANGER-IMPLEMENTATION.md:74–79`, preserving the preceding native bridge declarations:

```diff
-mutation surfaces, not a safe Fabric render override. The new client adapter
-therefore accepts only a parent-provided `TimeChangerRenderHook` with
-`applyRenderTime`/`restoreRenderTime`; it has no Minecraft world reference,
-network API, packet path, or global state write. Settings are copied on update
+mutation surfaces, not a safe Fabric render override. The current client adapter
+accepts a `Clock` and publishes shared volatile values through
+`TimeChangerRenderOverride`; it has no Minecraft world reference,
+network API or packet path. The client tick refreshes the override; there is no
+paired render-scope restoration hook. Settings are copied on update
 and readback. The config store writes through a temporary file and atomic move,
 then tests read the final file back.
```

### CC45-03 — current recovery summaries stop at admission 015

**Priority: medium; confidence: high.** Workspace `README.md:83–86` claims **652 / 17,432 (~3.74%)** and calls `admissions-015.json` latest. `fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md:3–6` similarly calls **652 = 326 ordinary + 326 adapted** current, with **150 = 47 ordinary + 103 adapted** additions since the 502-entry v8 checkpoint. The task's initial 663-class baseline was itself superseded by admission 017 while final validation was in progress.

Verified authority and measurements:

- `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json:4–20`: exact predecessor admission 015 is 652; the admitted `events-payload-v10/accepted-classes.json` contribution has **5 ordinary + 6 adapted = 11** identities in **2 complete source units**.
- `admissions-016.json:55–63`: the initial observation was **331 ordinary + 332 adapted = 663**, denominator **17,432**, readiness UNKNOWN, with preserved structural-only qualifications.
- The initial read-only audit independently reconstructs the **502** identities in `cycle-index-v8/class-index.json`, all contributions declared by v9 `admissions-008.json`, then v10 admissions **001–016**, checking all available direct SHA/byte references, predecessor chain, per-contribution partitions/counts and disjointness. Its **663 identities, zero duplicates** remain preserved in `admitted-identities.json` and `evidence.json`.
- A final freshness check failed because **admission 017 appeared concurrently**. `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json:4–21,62–76` admits four additional ordinary identities from four complete singleton source units. Its pinned contribution is `decompiled/agent45-wave2/coordinator-reviews/ordinary-batch01/run-01/accepted-classes.json`.
- `final-validation.json` checks the exact predecessor and contribution SHA/byte references, joins the four rows against the earlier 663-entry set with **zero overlaps**, and reconciles the latest **335 ordinary + 332 adapted = 667** total. **667 / 17,432 × 100 ≈ 3.8263%**, displayed as **3.83%**. Relative to v8: **56 ordinary + 109 adapted = 165** additions.
- The final enumeration ends at admission 017. Pending wave proposals are excluded. The initial identity list plus the four explicit rows in `final-validation.json/recovery_refresh/additions` retain the entire measured set. Admission 017 records coordinator compiler/oracle work; **this worker reran none of it**.

Minimal proposed workspace `README.md:83–86` patch:

```diff
-coordinator-verified structural confirmation covers 652 of 17,432 original classes
-(approximately 3.74%); whole-client readiness remains unknown. The latest
+coordinator-verified structural confirmation covers 667 of 17,432 original classes
+(approximately 3.83%); whole-client readiness remains unknown. The latest
 append-only admission is
-`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-015.json`.
+`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json`.
```

Minimal proposed `NINTH-CYCLE-ADMISSIONS.md:3–6` patch:

```diff
-Verified ninth-, tenth- and eleventh-campaign admissions have added **150 new classes: 47 ordinary and 103 adapted**
+Verified admissions since the eighth-cycle checkpoint have added **165 new classes: 56 ordinary and 109 adapted**
 from the sealed event, mathematical, input-control, lifecycle, HUD-editor, common, configuration, client-value, HUD-module, network and render/resource proposals. The current disjoint total is
-**652 classes: 326 ordinary and 326 adapted**, approximately 3.74% of the 17,432 main-JAR
+**667 classes: 335 ordinary and 332 adapted**, approximately 3.83% of the 17,432 main-JAR
 class entries under `resolved-class-structure-v1`. Overall readiness is unknown.
```

To supply the newly current authority, add after summary line 6 (preserve historical admission-015 evidence):

```markdown
The latest increments are [admission 016](../../../../decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json)
(five ordinary and six adapted identities) and [admission 017](../../../../decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json)
(four ordinary identities).
```

## Annotation/record coverage: no new issue

**No new issue** was established for current member/type-use/record coverage claims. Do not claim an extractor is missing merely because it is outside the main indexes:

- Main deobfuscation `README.md:21–22,188–192`, `EVENT-RESOURCES.md:73–76`, and `tools/deobfuscation/MEMBER-ANNOTATIONS.md:40–56` correctly scope class/member indexes. `MemberAnnotationIndex.java:403–440` decodes only the declared member/parameter/default attributes and treats the other attribute bodies as opaque; Code internals are not visited.
- The saved `docs/generated/member-annotations/report.json:10–19,24–25,34–35` is backed by all four current CSV hashes/byte sizes and parsed row counts: **17,432 coverage rows, 23,987 annotation rows, 6,998 value rows, 270 defaults**. No extractor was regenerated.
- `TypeAnnotationAudit.java:633–650` exists and emits supplemental equality/difference with `strict_match_proven:false`. Its v4 guide `:3–5,103–108` measures only two selected lifecycle classes, both annotation-different; that is not a whole-JAR type-use index or strict MATCH.
- `RecordStructureAudit.java:448–465` exists and names equality `SUPPLEMENTAL_FACTS_EQUAL` with strict/runtime/whole false. Its v4 guide `:7–11,98–106` distinguishes absent Record metadata from an empty component list and limits the proof to selected class facts.
- `RecoveredClassVerifier.java:680–699` has declaration/parameter/default annotation cases and rejects unrecognized attributes; no Record/type-annotation support was silently added. `CLASS-EQUIVALENCE.md:67` remains accurate. Separate supplemental auditors do not contradict the two indexes' boundaries.

Historical launch-baseline counts, dated first/eighth-cycle checkpoints, frozen source-bundle scopes, and the separate WebOSR archive are not stale **current** main-JAR totals. None was proposed for alteration. The 258-file source search is bounded to `fabric-mod/src`; it is not an archive-wide bytecode reachability or execution claim.

## Verification, changes and next action

Executed native commands and outcomes are recorded in `commands.json`: three read-only `node -e` manifest-schema probes, then `node decompiled/agent45-wave2/45-claim-consistency/audit.cjs` (exit 0). The initial audit reports **3,671 assertions**, then-current admission counts, all four CSV row/hash checks, the source hook search, and **325 pinned input files unchanged** between its entry reads and exit rechecks. A subsequent read-only final check reached its last assertion and failed (exit 1) because admission 017 had appeared; it wrote nothing. The recovery check is `node decompiled/agent45-wave2/45-claim-consistency/finalize.cjs`, with its saved result in `final-validation.json`. It rechecks all 325 original pins and exact excerpts, the four proposed diffs, the owned inventory, and the refreshed disjoint count. These pins follow initial read/grep/schema exploration and do not pretend to be pre-read or historical-execution pins. Tool reads/greps/globs were read-only. An early resource read at the nonexistent `fabric-mod/src/client/resources/renderhud.client.mixins.json` failed; the correct `src/main/resources/` path was located and read. No write or native measurement depended on the failed lookup.

Exact authored/generated changed files, all in `decompiled/agent45-wave2/45-claim-consistency/`:

The recovery validation completed with **PASS**, exit **0**, and **1,606 checks**. It confirmed **667 admitted identities**, all **325 original pins unchanged**, and **four valid proposed diffs** against unique current text targets.

1. `REPORT.md` — this report and proposed text only.
2. `result.json` — machine-readable disposition, findings and limits.
3. `audit.cjs` — owned offline text/metadata audit; exclusive output creation.
4. `evidence.json` — exact path/line excerpts, checks and current input hashes.
5. `admitted-identities.json` — independently joined initial 663 admitted identity rows, preserved as observed.
6. `commands.json` — commands reconstructed verbatim from this tool-call transcript, outcomes and provenance limits.
7. `finalize.cjs` — owned metadata-only final validation and admission-017 refresh.
8. `final-validation.json` — final checks, original pin rechecks, and four newly admitted rows giving 667.

Next action: coordinator may apply the small proposed guide edits after rechecking that the referenced text and latest admission have not advanced. Preserve all already-correct global-transform/tick-scope caveats and historical evidence. No additional target execution or original-bytecode inspection is needed to establish these particular text/source/manifest mismatches.
