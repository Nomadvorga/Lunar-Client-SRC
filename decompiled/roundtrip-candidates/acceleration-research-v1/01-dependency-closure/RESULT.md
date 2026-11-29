# Research 01: dependency-closed owner batching

Completed 2026-11-30. **Metadata-only research and prototype; accepted additions:
0.** All writes are confined to
`decompiled/roundtrip-candidates/acceleration-research-v1/01-dependency-closure/`.
No historical workflow, compiler, oracle, transformation, fixture, import, join,
or byte-hash suite was rerun. No client/native code was loaded or executed. No
Git, delegation, service endpoint, dependency download, shared-tool edit, or
sealed-scope edit was used.

The actionable fix is to perform **reverse dependency exclusion over atomic
source-unit closures**, then schedule whole dependency SCC/prerequisite closures.
Checking that every nested member previously matched is necessary but misses the
retained-child/excluded-parent failure demonstrated by the saved events scope.

## Observed facts and exact failure witness

The old `register-subset.ps1` reads `selection.json` and the scope-03 strict
report, verifies per-source expected result counts, and retains units whose
members are all MATCH. There is no dependency check before it writes the subset:
`decompiled/roundtrip-candidates/events-payload-v8/register-subset.ps1:2-13`,
especially lines 6-10. Registration's
`allSelectedSourceClosuresComplete=true` is at
`decompiled/roundtrip-candidates/events-payload-v8/subset-04-registration.json:40-42`;
it does not assert compiler-reference closure.

The saved compilation records distinguish the observations clearly:

| Observation | Actual saved evidence |
| --- | --- |
| Scope 03: 41 source units, 55 classes, compiler exit 0 | `decompiled/roundtrip-candidates/events-payload-v8/evidence/03-compilation.json:59-62` |
| Scope 03 strict comparison: 49 MATCH, 6 MISMATCH, selected scope false | `decompiled/roundtrip-candidates/events-payload-v8/evidence/03-frames-strict-full.json:1`, pointers `/matched`, `/mismatched`, `/selected_scope_matches`, `/results` |
| Optional subset: 35 source units, 37 classes, compiler exit 1, zero emitted | `decompiled/roundtrip-candidates/events-payload-v8/evidence/04-compilation.json:42-44`; registration counts/status at `subset-04-registration.json:288-295` |
| Six failing units remove 18 class members; 12 of these removed members had MATCH | New saved-metadata inspection: `saved-evidence-audit.json:18-20`; exact source members are the six `/excludedFailures` records of the saved registration |

The decisive edge is already present in the saved original snapshot:

```text
P = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/

retained child: P + RRHICHRIRRRCORIIIOICHIOIROCCRO
      extends: P + ICOIIRIRRICCHHCCHRIHCHIROCOOHO
               ^ excluded failed source owner
```

- **Original owner and superclass:**
  `decompiled/roundtrip-candidates/events-payload-v8/evidence/selection.json:9838-9853`,
  specifically line 9848 and JSON pointer
  `/selected/34/originalClasses/1/originalSnapshot/super`.
- **Still selected child:**
  `decompiled/roundtrip-candidates/events-payload-v8/subset-04-registration.json:30`,
  pointer `/owners/26`; its two selected members are at lines 71-72.
- **Excluded parent closure:**
  `decompiled/roundtrip-candidates/events-payload-v8/subset-04-registration.json:258-285`,
  pointer `/excludedFailures/5`, with all three members at lines 281-284.
- **Actual compiler failure:**
  `decompiled/roundtrip-candidates/events-payload-v8/evidence/04-compile-stderr.log:1-10`:
  unresolved explicit import and `extends` owner, two errors.
- **Actual saved compiler input:**
  `decompiled/roundtrip-candidates/events-payload-v8/compiler-input-v2/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO.java:10-14`.

The immutable original-target denial is appropriate. The saved selector excludes
all target implementations from the donor set and verifies disjointness:
`decompiled/roundtrip-candidates/events-payload-v8/tools/EventDonorClosure.java:24-39`.
It scans code for target seeds and declaration references for donors at lines
15-18 and 33-37. Its comment/ABI strategy does not justify substituting the failed
parent's original implementation into a new subset. Keep the entire 57-owner
target universe denied, even when selecting fewer sources.

## What the frontier tool does and does not establish

`fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java` provides useful
exact-owner, typed-reference evidence, but expressly not source/compiler closure:

| Tool behavior | Exact lines |
| --- | --- |
| Exact base archive entries; no `$` flattening or prefix resolution | 126-145 |
| Duplicate origins are AMBIGUOUS, missing origins MISSING | 168-180 |
| Inheritance/descriptors/code/bootstrap and separate reflection strings | 185-211 |
| InnerClasses, EnclosingMethod, NestHost/NestMembers and other metadata | 232-248 |
| Enclosing `.java` association is explicitly not nested-class proof | 375-383 |
| Per-class historical plain/adapted observations | 384-392 |
| Max-class/max-depth/parse stops, reflection strings never traverse | 400-425 |
| Report claims `full_closure=false`; generic signatures/frames/debug may be opaque; matchedplain may occur in incomplete batches | 446-463 |

Inspecting the **existing saved** report at
`decompiled/roundtrip-candidates/dependency-frontier-v4/evidence/measured-01/report.json:1`
gives 334 nodes, 1,135 edges, 40 expanded classes, **200 `max_depth` nodes**,
five terminal missing nodes, and opaque `Signature`/`StackMapTable` attributes.
Its `max_classes_hit` is false, but `/budgets/max_depth` is 1 and
`/claims/full_closure` is false. A planner checking only the class-budget flag
would misclassify this bounded report. Full JSON pointers and measured counts are
preserved in `saved-evidence-audit.json:57-88`. This report is an independent
bounded neighborhood, not a full events graph and not a newly generated report.

## Proposed algorithm and contract

`INTEGRATION.md` specifies exact class membership, atomic source units, directed
required-reference edges, qualified terminal providers, mixed/ordinary/adapted
boundaries, source-only/ABI coverage gaps, witnesses, and prerequisite batching.
`input.schema.json` is the concrete graph-input schema; `closure-planner.cjs`
exports `plan(input)` and a read-input/write-stdout JSON CLI.

For a fixed context, collapse exact source emission closures into unit nodes and
compute SCCs. Seed rejection with failing or incomplete units, uncovered edges,
and required providers not explicitly qualified. Propagate rejection along
**reverse** required edges. Retain the complement. Every rejected old-retained
unit receives a shortest real class-edge path to a concrete seed, including the
failed parent's original evidence pointer; nested members inherit the whole-unit
decision. The result is the **unique greatest closed subset** relative to the
supplied conservative graph, without capacity or context-alternative constraints.

Cycles stay whole. A failing cycle rejects transitive consumers, but rejecting a
consumer does not reject an otherwise safe provider. SCC ordering alone is not a
safe compiler batch: each proposed batch must contain the forward prerequisite
closure of its seeds. Budget packing remains separate; an over-budget closure
gets a scheduling witness rather than a fabricated structural failure or donor
bypass. See `INTEGRATION.md` sections 3-8 for the coordinator boundary and fixtures.

## Actual new prototype results

Runtime available locally: Node **v22.22.3**. Python was unavailable; no runtime
was installed. These commands were actually run from `D:/projects/Lunar-client-crack`:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/01-dependency-closure/test-closure.cjs
node decompiled/roundtrip-candidates/acceleration-research-v1/01-dependency-closure/audit-saved.cjs
```

The final synthetic test run passed **24 checks, zero failures**. It independently
enumerated all **4,096 directed four-unit graphs** without self edges, all **65,536
graph/exclusion configurations**, and all feasible subsets, comparing the
planner's answer with the union of all valid subsets. It found **96,256 feasible
subsets** across those configurations. Separate fixtures cover cycles, nested
closures, direct/transitive rejection witnesses, stale qualifications, forbidden
target donors, incomplete coverage, typed/advisory distinctions, deterministic
order, malformed graph records, self edges, and a 1,500-unit safe chain. Actual
results: `test-results.json`.

The new saved-evidence inspection verified the subset's recorded strict-report
hash and exact registration/compilation entry agreement. Its deliberately partial
graph contains **14 super/interface edges** between members of the attempted
target universe. Removing the six failed units and propagating those recorded
edges removes the retained two-class child unit too, leaving **34 units / 35
classes as an upper bound only**. There may be more dependencies not represented
by these edges. The strict metadata planner therefore selects **zero units**:
all 41 units explicitly have incomplete edge coverage. Neither 34/35 nor 49 MATCH
rows is an accepted gain, a registered trial, or a guaranteed compilable scope.

Files `saved-metadata-input.json`, `saved-metadata-plan.json`, and
`saved-evidence-audit.json` preserve this distinction. Consumed metadata SHA pins
are at `saved-evidence-audit.json:91-131`; these are pins of read JSON/text, not a
replayed historical byte-hash suite. Prototype tests and saved-evidence analysis
were rerun only after tightening new prototype edge validation; no historical
test or target process was run.

## Ranked actions for main

1. **P0: Add a negative gate before subset registration.** For every retained
   source unit, reject any known required edge to a failed/excluded owner or nested
   member. Freeze the full attempted target-deny universe. Emit the retained
   owner, original class edge, excluded owner, and evidence pointers. This alone
   would have rejected the observed scope-04 proposal without another compiler.
2. **P0: Make completeness explicit.** Add `closure_complete`, `edges_complete`,
   per-unit blockers, typed hard/advisory edges, context pins, and exact provider
   qualification. Distinguish blocked metadata plans, upper-bound analysis, failed
   compiler scopes, failed selected scopes, mixed units, and accepted proofs.
3. **P1: Integrate atomic-unit SCC/reverse-rejection selection.** Use this tested
   metadata core after the saved-report adapter verifies report rows, hashes,
   namespace, and pipeline context. Preserve original evidence and all rejection
   witnesses. Do not mutate `RecoveryDependencyFrontier` into a closure oracle or
   modify `RecoveredClassVerifier.java`/its policy.
4. **P1: Qualify compiler-reference coverage before dispatch.** Source imports,
   generic ABI/declaration lookup, and dependencies through external providers
   need explicit saved evidence or a blocked coverage status. The current events
   replay deliberately does not claim this coverage.
5. **P2: Add budgeted whole-prerequisite batching after correctness.** Measure
   planning/compile benefit only on a separately authorized meaningful task.
   Graph construction and witness correctness alone establish no speedup.

## Limitations and handoff

No full events dependency graph, complete compiler ABI resolver, source parser,
adapter pin verifier, budget packer, or new strict acceptance integration is
implemented. The JSON schema is provided, but no external JSON Schema validator
was downloaded or run; the Node prototype performs semantic checks itself.
Standard `JSON.parse` cannot reject duplicate JSON object keys, so production
ingestion must add strict parsing before this graph core. External qualification
and completeness flags are trusted adapter outputs; the prototype does not prove
their truth. Full witness-path output can grow quadratically on long rejected
chains; production should persist compact predecessor links and expand on demand.

No original archive was rescanned or target bytecode loaded; source-closure claims
are taken from and cross-checked within the saved inventories/reports, not freshly
proved against archive bytes. The saved frontier neighborhood is incomplete and
separate from the events attempt. Compiler success, JVM/runtime closure, semantic
parity, original source text identity, and performance improvement remain
unproved. Existing acceptance totals and sealed evidence remain unchanged.

`result.json` is the machine-readable handoff; `INTEGRATION.md` is the detailed
main-planner contract. All writes finish before handoff; no background work is
started.
