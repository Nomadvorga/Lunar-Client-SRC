# Agent 11: throughput scheduling from saved evidence

Date: 2026-11-30. Status: research complete; metadata-only prototype, not an integrated scheduler. All writes are confined to this child directory. No Git, delegation, historical experiment/fixture/hash-suite rerun, client/native execution, download, compiler, oracle, transformation, import or coordinator join was performed. **New accepted identities and COMPLETE units: zero. Measured scheduler speedup: unknown.**

The recommended order is: enforce complete nested and dependency-ready source closures; record distinct invocations and durable results; dispatch one new pilot per correlated failure cluster; then test resource-limited parallel execution on NEW workloads. Rank opportunities for newly accepted COMPLETE source units, not MATCH rows, class count, exit zero, or duplicated report representations.

The shared README is authoritative about current accepted progress: 453 identities, 254 ordinary and 199 adapted; overall readiness is unknown. The v7 evidence below describes the older 449-identity baseline and is not a new progress count. Evidence: `decompiled/roundtrip-candidates/acceleration-research-v1/README.md:34-48`.

## Observed command counts, durations and exits

`saved-command-analysis.json` is a NEW analysis of cached JSON metadata. Its `files_read` array lists every JSON input read by the analyzer; every normalized row includes its original path and JSON pointer. It does not recompute any saved hash. Time values below are differences between saved timezone-aware timestamps, rounded for display. Quantiles use nearest rank. Unknown start/end times remain `null`; no zero-duration imputation is used. The analyzer's partial process categories are explicit, reproducible heuristics, not an exhaustive taxonomy of historical work.

### v7 representation audit

Source: `decompiled/roundtrip-candidates/cycle-index-v7/native-command-records.json#/records`.

* The actual array has **436 command representations**. The prose says 442 (`cycle-index-v7/RESULT.md:37`), but `cycle-index-v7/index.py:906` embeds that number as literal narrative text. This research does not repair sealed evidence or silently choose 442. The discrepancy is six representations, with its cause beyond the literal text unproven.
* **374** rows have a recognized start timestamp. Grouping by exact `(scope, start, saved argv)` yields **304** groups, including **70 overlapping pairs / 140 represented rows**. Example: rows `/records/289` and `/records/290` are the command and invocation representations of the same client-values helper compilation. This is an overlap diagnostic, not proof of a complete deduplicated invocation census. Rows without starts and wrappers still require native reconciliation. Identical argv without a start/explicit invocation reference must not be merged: it can represent a real retry.
* Numeric exits are represented as **179 exit-0 / 22 exit-1 / 1 exit-2 / 234 unavailable or nonnumeric**. These are representation counts, not failure probabilities.
* **184/436** representations have usable paired timestamps: median **0.332 s**, p95 **1.369425 s**, max **16.983707 s**. Their sum **110.175237 process-wall seconds** is neither campaign makespan nor an estimate of fresh work. Incomplete and overlapping representations make it unsuitable as a throughput denominator.
* The separately normalized compiler index has **30 actual saved compiler scopes: 22 exit-0 / 8 exit-1**. **Six** failures have zero output; **two** have partial output: lifecycle-settings trial-3 emits one class (`compiler-scopes.json#/scopes/10`) and client-session trial-1 emits three (`#/scopes/21`). One of the thirty is explicitly carried historical Apollo evidence. Compiler scope counts are preferable to command representation counts for this particular question, and do not include a new run by this agent.
* The strict report audit has **78 representations in 55 result groups**, ten groups with gzip representations. The 164 failed represented rows are not 164 independent attempts. Sources: `cycle-index-v7/compiler-scopes.json#/scopes`, `report-representation-audit.json#/groups`, and `all-failed-selected-observations.json#/observations`.

### v8 explicit sample

The analyzer chooses **one** consolidated list per each of thirteen scopes, never concatenating an earlier inventory with its terminal replacement, or a command file with the result for the same list row. It excludes input-controls (no consolidated invocation list selected) and verified-source-bundle (summary-only counts) from its timed sample. This is **not a fifteen-scope census**. Apollo API's eleven shell-tool entries, wrappers and Java children are different layers; adding them as if homogeneous invocations would be wrong.

The thirteen lists contain **301 selected ledger entries**: **265 identified JDK processes**, **25 wrappers or metadata helpers**, and **11 unclassified shell/inventory entries**. The JDK processes have **216 exit-0 / 46 exit-1 / 3 exit-2**. They include setup compilers, preservation comparisons and deliberate rejection controls, so these exits do not measure recovery acceptance. There are **250 timestamp durations and 15 unknown durations** among the 265 JDK processes. The fifteen unknowns are the config-values list's end-only records, not a claim that no other timing receipt exists. Its absence of starts is respected rather than reconstructed from adjacent operations.

| Identified JDK process category | Rows / timed | Exit 0 / 1 / 2 | Median s | p95 s | Max s |
| --- | ---: | ---: | ---: | ---: | ---: |
| Compiler, including helper compilation | 42 / 38 | 36 / 6 / 0 | 0.923353 | 1.582000 | 1.667556 |
| Strict oracle, including preservation comparisons | 50 / 47 | 13 / 37 / 0 | 0.532000 | 1.459434 | 1.584486 |
| Disassembly | 79 / 75 | 79 / 0 / 0 | 0.411000 | 0.657345 | 0.794000 |
| Frame tool, including snapshots | 24 / 22 | 21 / 0 / 3 | 0.229000 | 1.160000 | 1.325843 |
| Namespace view build | 5 / 5 | 5 / 0 / 0 | 18.361027 | 22.288000 | 22.288000 |
| Version query | 21 / 19 | 21 / 0 / 0 | 0.114708 | 0.289000 | 0.289000 |
| Other identified JDK processes | 44 / 44 | 41 / 3 / 0 | 0.265000 | 1.302035 | 4.020342 |

All JDK durations together: minimum **0.047159 s**, median **0.444 s**, p95 **1.4243 s**, maximum **22.288 s**, sum **216.240044 process-wall seconds**. This sum must not be added to the wrappers' **97.049233 seconds**: wrappers can contain those children. Five separately retained client-session wrappers add another **11.734 seconds** at the parent layer, excluded from the selected lists' totals. No true campaign start-to-last-durable-acceptance makespan, per-process CPU time, peak memory, queue wait, cache-state record, or independently reviewed v8 COMPLETE-unit yield was reconstructed. Consequently **accepted units per wallclock second is unknown**.

Concrete namespace timing witnesses, with exact saved deltas:

* render-resource: **22.288 s**, `render-resource-v8/evidence/command-index.json#/commands/4`;
* lifecycle-settings: **20.705568 s**, `lifecycle-settings-v8/evidence/commands-index.json#/commands/0`;
* hud-modules: **18.361027 s**, `hud-modules-v8/evidence/invocations.json#/commands/4`;
* events: **13.607387 s** and **11.319044 s**, `events-payload-v8/evidence/invocations.json#/entries/25` and `#/entries/26`.

These five views total **86.281026 process-wall seconds** in this sample. They are a candidate for future exact-key cache/single-flight investigation, not evidence that the different views are interchangeable or that any such time is removable. Different mappings, donor sets and target exclusions can require different views. Complete paths above are under `decompiled/roundtrip-candidates/`.

### Dependency failure that changes the objective

`events-payload-v8/RESULT.md:15-32,63-99,143-168` records four target compilations: zero-output failures, then a successful 41-source/55-class compilation whose final selected report remains **49 MATCH / 6 MISMATCH**, then a failed optional 35-source/37-class subset. Removing six failing owners also removed a parent required by a retained class. **Accepted additions remain zero.** Matching nested children of a failing outer cannot rescue that outer's COMPLETE status.

The four compile receipts have saved durations **0.922901 / 0.869578 / 0.943646 / 0.812121 s**, exits **1 / 1 / 0 / 1**, at `events-payload-v8/evidence/invocations.json#/entries/0`, `/2`, `/4`, `/15`. The final subset compile being short does not make it productive. The same handoff records a wrapper that exited zero after PowerShell's `compare` alias intercepted the intended call: no strict oracle ran (`RESULT.md:154-160`). Native child receipts and actual report bindings are necessary, even for an exit-zero wrapper.

## Near-match clusters and known-supported attributes

For triage only, the analyzer deduplicates the **content** of v7 failure observations using scope, complete saved result, errors, limits and original-comparison qualification. It obtains **89 content observations**, of which **88** are main-original comparisons: **78 MISMATCH / 8 UNRESOLVED / 2 ORIGINAL_MISSING**. One is a different comparison. This does not deduplicate attempts, eliminate time correlation, or establish how many units remain unrecovered. Many old failures were later accepted by another stage or are now baseline; they must never become fresh scheduled targets.

Main-original content observations mention StackMapTable in **60**, instructions in **32**, declaration facts in **17**, InnerClasses in **16**, exception tables in **14**, code limits in **13**, bootstrap methods in **11**, NestMembers in **9**, and Signature in **1**. These categories overlap. **36** have only the reported StackMapTable fact family; **15 of those 36 contain truncated fact display strings**, although none reaches forty differences. **Four** have only InnerClasses and **four** have InnerClasses+NestMembers; all eight contain truncated displays. All eight UNRESOLVED observations concern RuntimeInvisibleTypeAnnotations (five field, three method). Evidence: `saved-command-analysis.json#/v7_failure_clusters`; original pointers and full report locations are retained in every cluster member.

The frozen oracle limits differences to forty (`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:298-310`). Its source accepts major versions 45-69 subject to minor-version/context restrictions and explicitly refuses module classes (`:533-540`). Its existing attribute switch (`:580-694`) covers:

* Code; ConstantValue; Signature; Synthetic; Deprecated; Exceptions; BootstrapMethods;
* StackMapTable; InnerClasses; EnclosingMethod; NestHost; NestMembers; PermittedSubclasses; MethodParameters;
* RuntimeVisibleAnnotations / RuntimeInvisibleAnnotations, their parameter-annotation variants, and AnnotationDefault;
* existing SourceFile, SourceDebugExtension, LineNumberTable, LocalVariableTable and LocalVariableTypeTable handling under the frozen policy.

Version/context checks still apply: BootstrapMethods >=51, frames >=50, nests >=55, MethodParameters >=52, PermittedSubclasses >=61. Existing recognized debug handling is not permission to strip or newly ignore attributes. Unknown attributes, Record, Module, type annotations, preview inputs and other unsupported structures stay blocked/UNRESOLVED. PermittedSubclasses support does not imply Record support. Broad `java17_supported` or `small_class` flags are insufficient.

Proposed triage lanes, after baseline novelty and closure gates:

1. **Ready, narrow supported-family hypothesis:** supported original/candidate metadata, bounded uncapped evidence, a documented new source/candidate-only repair hypothesis, and no unsupported sibling anywhere in the closure. Existing frame-only or declaration-order clusters suggest where a NEW hypothesis may be cheap to investigate; they never authorize original frame/metadata grafting or automatic acceptance.
2. **Ready, instruction/declaration-shape hypothesis:** dependencies qualified, all emitted siblings retained, but instruction/control-flow/exception/bootstrap differences require substantive investigation. Admit one pilot per correlated failure family/repair/toolchain cohort before batch fan-out.
3. **Exploration/unknown cost or evidence:** explicit unknown timing, incomplete uncapped physical evidence, unmeasured cohort. Allocate bounded exploration slots; do not silently score missing cost as zero.
4. **Blocked:** unsupported original or sibling attributes, unqualified suppliers, unknown dependency closure, excluded failed owners, failed compiler/transform, missing nested/anonymous outputs, historical replay or no materially new hypothesis. Record the blocker rather than spending a target attempt.

The prototype does not infer these lanes from raw bytes or implement repairs. It consumes explicit metadata flags and only implements readiness, SCC grouping, unknown costs, opportunity scoring and a cluster-in-flight admission check.

## Auditable scheduling contract and score

**Primary metric:** distinct newly accepted COMPLETE lexical source units per campaign wallclock second. Publish wholly ordinary, wholly adapted and mixed COMPLETE units separately; publish novel class identities and selected source-byte versions as secondary counters. Deduplicate an owner/closure already COMPLETE in the accepted baseline and alternative versions of the same lexical unit. Completing a previously individual-only closure may add one COMPLETE unit, with only genuinely novel class identities credited separately. A source byte version, a class match, and a source unit are different keys.

Construct a graph whose vertices are complete source-owner closures, with consumer -> required-supplier edges and evidence pointers on every edge. Ownership must come from saved source/original ownership manifests including named, local and anonymous children, not merely guessed `$` filename prefixes. Count source-unit novelty against the authoritative accepted baseline (currently 453 identities plus its accepted unit index); the prototype's synthetic IDs are not an acceptance index.

Condense cycles into SCCs and schedule an SCC atomically. It is ready only if each edge leaving it resolves to an already accepted, exact qualified supplier or another already completed dependency SCC. A genuine compiler-only dependency may satisfy an edge only under the declared policy with exact ABI/namespace/classpath witnesses; an excluded target original, stub, hidden fallback or incomplete failed owner may not. Model compile-time and proof-acceptance dependencies separately. ABI availability from an incomplete original donor does not establish proof-level recovered dependency closure. Unknown edges block until inspection resolves them. Recompute the graph after every proposed subset deletion. Either include a required failed owner in the same prospective repair SCC, or remove its dependent SCC and propagate removals to a fixed point. Do not simply retain every matching row.

For each ready SCC g, retain this audit row:

```
id, owner/source-version IDs, baseline manifest reference,
expected original owner+nested set and ownership witnesses,
planned source set, exact toolchain/policy/mapping/donor/exclusion references,
dependency graph/SCC version and edge evidence,
supported-attribute status for every closure member,
material novelty/hypothesis and correlated failure cluster,
new COMPLETE-unit opportunity N, immediately unblocked unit opportunity U,
remaining cost estimate C or null, estimator cohort/sample/provenance,
priority tier, age, score, blocked reasons, resource reservations
```

Proposed default score within a ready evidence tier:

**S(g) = (N(g) + 0.25 * U(g)) / C(g).**

`N` is unaccepted COMPLETE-unit opportunity, not existing class matches. `U` counts unique directly unblocked source units only when **all** their remaining prerequisites would be satisfied and their known gates are eligible; no speculative transitive or repeated fan-out credit. The **0.25 is an explicit uncalibrated policy weight**, with the coefficient and complete component terms saved at dispatch. This is an **opportunity score conditional on successful completion**, not expected acceptance rate. `p_success` and expected accepted units/second remain `null`; historical capped, correlated failures cannot calibrate them. Only prospectively collected, independently reviewed outcomes from NEW cohorts could justify a versioned estimate.

`C` includes the remaining setup, donor/namespace construction, compilation, permitted stages, full strict comparison, closure review and durable-receipt cost. Already qualified cached work has no fresh-work credit, but cache validation/transfer still costs time. Shared setup belongs once to a prerequisite task or an explicit incremental cost model, never charged once per class and then double-counted at the SCC. The small prototype conservatively sums supplied per-unit estimates; it has no joint-SCC or shared-setup estimator. For real SCCs use a documented joint estimate when available, otherwise `C=null`.

Do not turn the sample medians into automatic predictions for different source counts, annotation processors, toolchains or donor sets. Prefer cohort median/p90 with sample size, source/class/byte/donor counts and queue/concurrency context recorded; absent comparable evidence is **unknown**. A proposed one-in-five admission budget for ready unknown-cost exploration, plus aging and stable lexical tie-breaks, prevents starvation; this budget is a policy proposal, not a measured optimum. Existing class/units already accepted, exact cached observations and replay-prohibited fingerprints are excluded before scoring.

**Acceptance gates stay unchanged:** successful whole target compiler scope; complete emitted inventory including synthetic/nested outputs; exact successful permitted transformation chain and all no-op receipts; strict original comparison under frozen policy; error-free nonempty selected-scope success; source/nested closure and required dependency validation; ordinary/adapted/mixed classification; independent coordinator review and durable accepted-index receipt. A failed compiler's partial match, a rejected transform, a preservation comparison or an individually matching class in a failing selected scope is diagnostic only. A new dependency-closed subset requires a genuinely new preregistered scope/hypothesis and its own successful evidence; selection of old MATCH rows is not a new compile.

## Resource limits, backpressure, cancellation and receipts

Observed limits in local source, **not measurements of host capacity**:

| Evidence | Actual configured behavior | What it does not establish |
| --- | --- | --- |
| `fabric-mod/tools/deobfuscation/OriginalRoundtrip.java:28-29,146-191,223-231` | Timeout default 180 s, allowed 1-900; external version/compiler/verifier processes bounded; 768 MiB JVM heap flags for compiler/verifier; logs redirected to files; timeout destroys descendants and process | No global concurrency governor; no RSS limit; tool compilation using ToolProvider occurs in-process outside `process()`'s timeout |
| `decompiled/roundtrip-candidates/hud-modules-v8/work.py:54-76,166-190` | `subprocess.run(...capture_output=True, timeout=240)`; namespace heap 1024 MiB; common strict/compiler heaps 768 MiB | Captured output has no explicit byte cap in this call; Python timeout alone is not a verified whole-process-tree cancellation policy |
| `decompiled/roundtrip-candidates/render-resource-v8/common.cjs:17-30` and `namespace.cjs:43` | `spawnSync`, 100 MiB maxBuffer, no timeout option in that call; namespace heap 1024 MiB | maxBuffer bounds captured output behavior, not process RAM or disk; synchronous execution within one wrapper does not bound fifteen sessions globally |
| `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:12-13,85-86,110-111` | 64 MiB class/representation bounds and depth 128 | Not a total heap, archive-expansion, whole-campaign CPU or host resource limit |

Logical processors, available/committed RAM, disk free space/IOPS, file handles, observed peak process trees, GC and CPU service times are **unknown in this study**. Do not launch fifteen heavy JVMs because there are fifteen researchers. Existing invocation times alone do not justify a worker count.

Proposed coordinator-owned policy, not applied here:

* Start **one global JDK process slot** for NEW pilots while capacity is unknown, and **one heavy namespace/donor slot**, sharing the global slot. After host/resource telemetry and peak tree measurements, trial caps 2 then 4 only on fresh matched cohorts and within a configured CPU/memory budget. A logical CPU count is an upper guard, not a memory admission rule. Reserve heap **plus observed native/metaspace/parent/tree/output memory and headroom**; -Xmx is not the reservation. If no trustworthy memory envelope exists, retain the one-slot cap rather than claim safety at a higher count.
* One central semaphore applies to children from all fifteen workstreams; wrappers must acquire child tokens, not each create an independent local pool. Bound queued admitted work to about **2C** components and completed-but-not-reviewed components to **C** for configured cap C; stop upstream launches at either bound. These are starting policy values to benchmark, not optimal settings. Stream full stdout/stderr to durable files with bounded in-memory tails, backpressure and disk quota checks. An overflow, disk-full, timeout or missing report fails closed and keeps its partial evidence.
* Use single-flight setup keyed by exact original/dependency archive identities, all target exclusions, tool/source/build compiler identities, ordered classpath, namespace configuration, source bridge, release/processor options and complete donor entry set. Share only immutable verified setup output with matching exclusion/ABI policy. Different event namespace versions above cannot be collapsed based on filename or elapsed time. Never reuse a target compilation as a fresh experiment or convert an old observation into a new MATCH.
* Reserve one in-flight NEW pilot per `(unsupported/supported boundary, failure family, repair hypothesis, toolchain, dependency view)` until its full closure result is durable. A pilot failure pauses dependent fan-out, not independent source units. On success, release queued materially new units in that cohort; still verify every unit. Do not cancel work merely because a cheaper unit is ready: it can destroy almost-complete proof work and bias outcomes.
* Cancel before launch if novelty, ownership, dependencies or input pins are invalid. For a running invalidated component, record cancellation intent, stop downstream stages, terminate the whole process tree using a coordinator-owned Windows Job Object or equivalently tested supervisor, wait for exit, then capture output/partial emitted inventories. Do not present `null` exits after forced termination as numeric zero. On budget expiry retain accepted results and censored/cancelled work separately. No automatic identical retry after an ambiguous timeout or wrapper crash; first reconcile the durable receipts and any still-running child.
* Persist a dispatch/start receipt **before spawning**, then immediately persist child completion before transformations, archive scans or sealing. Use unique invocation IDs plus attempt and parent IDs, PID/process-group identity, exact executable/argv/cwd, argfile content references, source/dependency/tool/policy pins, wall start/end and monotonic duration, deadline, CPU/peak tree memory when measured, signal/timeout/cancel reason, numeric exit or explicit unknown, stdout/stderr refs, complete emitted inventory, transformation endpoints, all report refs and an acceptance disposition. Flush and atomically publish result/manifest files; an append-only transition journal and an external supervisor should survive wrapper termination. Terminal sealing must not be the first place an exit is recorded. On restart, a start-only receipt is `interrupted/unreconciled`, not success, not an unrecorded license to rerun. Keep parent and child durations in different ledgers and never sum both as exclusive work.

## Benchmark protocol for NEW workloads only

1. Preregister protocol/version, accepted baseline, quality policy, exact novelty keys and immutable workload manifests. Exclude every previously completed experiment fingerprint; a changed path or report formatting is not material novelty. Freeze new source hypotheses, full nested manifests, dependency graph/SCCs, known attribute boundaries and target-exclusion policy before assignment. Include unresolved and high-risk cohorts rather than only likely winners. NEW synthetic workloads may test the scheduler's mechanics, but never count as recovered client output.
2. Run a small set of never-before-attempted pilots to measure missing costs, whole-tree memory, IO, timeout/cancellation behavior and receipt overhead. Label their outcomes separately. Do not reuse those pilots as fresh throughput samples or repeatedly execute them while tuning. Reuse previously qualified setup only as a declared cache hit; preserve historical provenance and exclude it from fresh target counts.
3. Compare FIFO/readiness baseline with scored readiness using **disjoint, matched NEW SCC groups**, randomized within size/attribute/dependency/failure-family/toolchain strata. Keep resource caps, independent reviewer, quality gates and total wall budget fixed. Pairing the same old experiment in both arms would violate the no-replay restriction. Disjoint groups are only approximately comparable: publish that limitation and workload balance, and collect enough NEW cohorts before causal claims. Assign shared setup to a declared arm/prerequisite or prequalify it equally; do not let first-arm setup become an undisclosed free second-arm advantage.
4. Separately test caps 1/2/4 on further disjoint matched NEW cohorts after admission guards exist. Record cold/new versus exact-cache-hit setup separately; do not conflate cache reuse, score changes and parallelism as one intervention. New controls must verify missing child closure, unsupported attribute, invalid dependency subset, partial compiler output, timeout/crash, exit/report disagreement and atomic receipt recovery. Keep the strict oracle source/policy unchanged.
5. Start campaign wallclock before dispatch/setup, stop at a preregistered budget/deadline or final durable independent acceptance receipt. Count newly accepted COMPLETE lexical units at that endpoint, and time-to-first/each accepted unit. Report all dispatched/failed/cancelled/censored units, class gains, wholly ordinary/adapted/mixed units, input sizes, setup/cache counts, child invocations, gate waits, queue waits, CPU/tree memory/IO, exact exits, and reviewer time. Queue-only and process-sum throughput are secondary diagnostics. Publish source-byte-version counts separately from lexical-unit completion, and no accepted credit for synthetic tests or cached reclassifications.
6. Compare COMPLETE units / elapsed campaign second with cohort denominators and uncertainty; include zero-yield runs and resource/quality failures. Do not infer p_success from repeated capped failure rows or cherry-pick compiler-only latency. Stop increasing caps if memory/disk pressure, queue growth or missed durable receipts rises, or if any quality gate changes. A speedup claim requires prospective results; **none is claimed here**.

## Prototype, actual tests and integration boundary

Files in this child:

* `analyze_saved_metadata.py`: explicit saved-JSON analysis only; writes `saved-command-analysis.json`. Paths/pointers remain auditable. The v7 rows are intentionally retained as representations rather than falsely deduplicated executions.
* `scheduler_prototype.py`: metadata-only deterministic Tarjan SCC/readiness/score prototype; no child launch, file mutation, class parsing, accepting or baseline updating. Caller-supplied booleans and qualified external suppliers are a **contract**, not independently proven by the prototype. It lacks a real ownership/dependency extractor, versioned novelty index, cost calibration, resource governor, cache, journal and independent acceptance integration. Its direct-unlock credit is heuristic; it does not add transitive credit or claim an optimal schedule.
* `test_new_metadata.py`: **17 NEW synthetic tests**, checking atomic cycles, excluded-parent blocking, full planned nested closure and duplicate-child rejection, unknown/invalid cost, unsupported/unknown attributes, cached completion exclusion, duplicate IDs, correlated pilot gating, explicit suppliers, no premature downstream credit, timezone deltas, unknown starts, fact-family normalization and metadata immutability.

Commands actually executed from repository root:

```
py -3 -B decompiled/roundtrip-candidates/acceleration-research-v1/11-throughput-scheduling/analyze_saved_metadata.py
py -3 -B decompiled/roundtrip-candidates/acceleration-research-v1/11-throughput-scheduling/test_new_metadata.py
```

The final analyzer exits 0 with 436 v7 representations, 301 v8 list entries/275 timed, and 89 distinct failure-content observations. The final synthetic suite exits 0 with **17 tests, zero failures, zero errors**, saved in `synthetic-test-results.json`. These results establish metadata behavior only; no runtime throughput benchmark was run. An earlier 16-test suite passed before the duplicate-child test was added; earlier analyzer output was refined to distinguish Node/PowerShell helpers from JDK processes and instruction families from instruction indices. No historical target work was replayed during those refinements. Read-only tool discovery attempts included an unavailable `rg` command and a PowerShell parsing error; neither started client work or changed protected artifacts.

Ranked coordinator integration actions:

1. **P0 quality:** metadata preflight that rejects incomplete nested closures and dependency-invalid subsets; SCC-ready gating; bind all scheduled candidates to the accepted baseline. The event failure is concrete evidence for this priority.
2. **P0 audit:** unique durable child receipts and reconciliation, separate representation/invocation/observation counters, parent/child timing layers, and unknown durations. Resolve the sealed v7 442-versus-436 narrative discrepancy in new integration notes without editing its historical scope.
3. **P1 resource control:** central bounded admission and output streaming; one heavyweight setup at a time until NEW pilots measure capacity; exact-key immutable setup single-flight. The five long namespace builds support investigating setup cost, not a cache-hit or speedup claim.
4. **P1 scheduling:** supported-family/novelty tiers, one pilot per correlated failure cohort, explicit unknown-cost exploration, then the auditable opportunity score with a versioned policy weight.
5. **P2 validation:** disjoint matched NEW-workload benchmarks with full acceptance outcomes before claiming faster recovery or raising caps.

Only the coordinator may integrate shared tooling. This agent leaves the verifier, policy, shared runner, original archives, historical evidence, sources, overlays and accepted indexes untouched. Historical hashes were consumed as saved strings, not freshly validated. Source text identity, whole-client build, runtime parity, independent dependency closure of the existing corpus and an actual throughput improvement remain unproven.
