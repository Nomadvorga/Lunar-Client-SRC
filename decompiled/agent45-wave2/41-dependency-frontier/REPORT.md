# Task 41 — ranked dependency frontier

Status: **STATIC_FRONTIER_DERIVED_NO_NEW_RECOVERY_PROOF**. Three unadmitted one-class source-owner closures were selected. Each has **0 missing**, **0 ambiguous**, and **0 unadmitted original direct dependency identities** in the explicit original-JAR/JDK/Lombok input universe. No new recovery proof or admissions were obtained.

## Ranked selection

All owners have the prefix `com/moonsworth/lunar/client/util/`. Full identities, original/source hashes, member descriptors, dependency origins, and extracted reference sites are in `ranked-frontier.json`.

| Rank | Exact owner suffix | Purpose | Classes | Missing | Unadmitted dependencies | Remaining work |
|---|---|---|---:|---:|---:|---|
| 1 | `ORHCIRRHIIIOHOCOOIOIRORIOCCICR` | Number parsing and display formatting helper | 1 | 0 | 0 | Compile and run unchanged strict comparison; not attempted here. |
| 2 | `HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH` | GZIP/Base64 string codec helper | 1 | 0 | 0 | Resolve checked-exception source lowering. |
| 3 | `CRIHCRIRROOHHOHCCHOCIICHHIRRHR` | Buffered rewindable InputStream helper | 1 | 0 | 0 | Resolve checked-exception source lowering. |

The leading formatting helper references exactly one already-admitted original owner, `com/moonsworth/lunar/client/util/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC`, at `CCIICRHOIHHRCHOHCIIIOHCROCCOHC(Ljava/lang/String;)I@1:invokestatic:invoke:owner`. Admission evidence is attached to that dependency row. Other direct typed dependencies resolve to the platform or the genuine supplied `lombok/Generated` annotation. The two I/O helpers require only platform types plus that annotation.

The I/O helpers have checked-I/O calls without checked-exception handling or throws clauses in their raw Java, while their original method Exceptions lists are empty. Simply adding `throws IOException` would alter structure. Exact method descriptors and dependency operand offsets are retained for a bytecode-guided source repair. Neither source has been compiled or changed.

## Method and measurements

- Reconstructed **331 ordinary + 332 adapted = 663** admitted identities through v10 admissions-016. `admitted663.json` records contribution-manifest provenance. No baseline or admissions ledger was changed.
- Used the existing SHA-pinned complete BytecodeIndex: **17,432** base classes and **10,817** binary source-owner groups. The classes.csv hash agrees with its complete report for original JAR SHA `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. No full-JAR regeneration or references-table scan was performed.
- Screened **110** candidate metadata files, **29** indexed compiler scopes, old plain-ledger observations and bounded task01–15 peer snapshots. The selected three have no identity hits in this recorded historical screen and no observed topic/reservation overlap. Freshness is bounded to these inputs.
- Parsed exactly **39** original classfiles for **35** small utility owners using unchanged `RecoveryDependencyFrontier.Extractor` and `BytecodeIndex.Parser` through the task-owned exact-entry adapter. Each measured class hash/size matches the existing index. Owner and nested-entry inventories came from that index; the adapter did not enumerate JAR entries.
- Compiled analysis tools only with JDK **21.0.11**, `-proc:none -g:none -encoding UTF-8`. The original JAR was a data input and was never on the analysis execution classpath. Exact commands, logs and exits are retained in `commands.json` and the Java command receipts. No target sources were compiled.
- Resolved original names against the complete pinned index, platform names by exact JRT module paths, and supplied classes by exact entries in the existing Lombok 1.18.30 JAR. The original JAR, source, dependency JAR and platform image hashes were checked. This input universe is explicit; other local dependency JARs were not searched.

## Exclusions, failures and deferred owners

The final peer snapshot showed that Task02 already has two source attempts for arithmetic utility `com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR`. The first finalization stopped at its overlap assertion. That owner was removed, and the three remaining selections use the completed 39-class measurement. `finalization-recovery.json` retains the failure, partial snapshot and adjustment. The updated exclusions conservatively avoid both peer owners and observed peer metadata references.

`exclusions.json` records task01–15 metadata/source-path observations, native topic owners, conservative topic/package rules and the read-only historical v11 reservation boundary. Selected owners are outside these exclusions. No reservation was made.

Existing render-math failures remain failures: `com/moonsworth/lunar/client/util/IIHCHIIHCOIICRRCIOCOIRHHHHHRHR` is UNRESOLVED because of `RuntimeInvisibleTypeAnnotations`; `com/moonsworth/lunar/client/util/OCHHHHHRIHRHHOORORCIHOOOIOHIRC` is COMPILE_FAILED with nested/member resolution errors. Neither was selected or rerun. The corrected `prior-failure-evidence.json` supersedes the initial array-misinterpreting failure summary; the failed-native receipt index has 76 records.

The queue owner `com/moonsworth/lunar/client/util/CCHCCRIHHCROOCROOIHHOOORCOOHIO` and its `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` inner class are deferred: no typed dependency bytes are missing in this input universe, but two original annotation dependencies are unadmitted and the original type-use annotations encounter the unchanged verifier boundary. Four measured record owners are also deferred because the existing strict policy refuses Record. `deferred-frontier.json` retains exact identities, costs and attribute sites. `screened-candidates.json` explains the disposition of all 35 measured owners.

## Commands and deliverables

`node decompiled/agent45-wave2/41-dependency-frontier/discover.cjs`

`node decompiled/agent45-wave2/41-dependency-frontier/prepare-measurement.cjs`

`node decompiled/agent45-wave2/41-dependency-frontier/run-measurement.cjs`

`node decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs` (first attempt rejected the peer overlap; second publishes the corrected frontier)

The scripts create new artifact names and are not intended to be replayed in place. Additional orientation was read-only. One broad grep timed out and Python was unavailable; bounded exact/indexed reads and Node were used. These events supplied no recovery evidence.

All writes stay under `decompiled/agent45-wave2/41-dependency-frontier/`. `inventory.json` lists output hashes, including analysis-tool classes, which are not target emissions. `input-preservation.json` compares immutable inputs with all their recorded earlier hashes and labels changing peer observations separately. `readback-checks.json` records serialized-output, closure, dependency and preservation checks. Shared tools, indexes, sources, ledgers and reservations were not modified. No network, nested agents, target/native/service execution, Gradle, Git mutation or dependency installation was used.

## Limits and next action

These are direct typed dependency frontiers of complete binary source-owner closures. Generic Signature, stack-map/debug types and unknown attributes remain outside extraction. Source imports supplement the evidence but do not prove complete compiler resolution. JDK 21 name resolution does not establish availability on every target JVM. Selection does not establish transitive closure, compiler success, strict parity, JVM verification, source-text identity, runtime activation or whole-client readiness. Whole-client readiness remains **UNKNOWN**.

Next action: In a newly assigned recovery tree, compile the exact single source with -proc:none, the pinned original bytes for already-admitted CHRCRHIHIIIHCRIHHOHHCCCHHHICOC, and genuine Lombok; then run the unchanged strict policy. This task performs no compilation of target sources.
