# Proposed integration contract for the coordinator's saved-report planner

Status: **proposal plus metadata-only prototype**, 2026-11-30. Nothing in this
directory registers a compiler trial, edits a ledger, changes the verifier, or
authorizes replay of a sealed scope. Paths below are relative to the repository.

## 1. Keep three kinds of closure separate

1. **Emission/source closure:** all exact class owners belonging to one source
   compilation unit. This is an atomic selection decision.
2. **Recorded compiler-reference closure:** every required dependency of every
   retained source unit is retained or has an explicitly qualified provider in
   the same compiler context. This is the graph decision implemented here.
3. **Successful compiler/strict scope:** a fresh authorized compiler result and
   unchanged strict comparison for its complete selected output. A graph plan is
   neither of these observations and cannot update accepted coverage.

The old subset's `allSelectedSourceClosuresComplete=true` establishes neither (2)
nor (3). A saved source-unit MATCH observation can seed a *proposed salvage plan*
only when the original compiler succeeded and every exact member has a compatible
strict result. It remains an unaccepted observation from a failed selected scope.

## 2. Explicit class/unit graph

Let `C` be exact slash-separated binary class owners, `U` source emission units,
and `memberOf: C -> U` a checked one-to-one mapping for all target members. Unit
IDs may be enclosing owners for conventional one-owner files, but the relation
comes from the saved source inventory, not from splitting on `$` or taking a path
prefix. Multiple top-level classes emitted by one source must share one unit.
Anonymous/local/synthetic members belong to their actual source emission unit.
Unresolved ownership is a rejection, never a singleton shortcut.

Persist both levels:

```text
unit U1 --owns--> exact class A
unit U1 --owns--> exact class A$Inner
exact class A$Inner --descriptor at method m--> exact class B
unit U1 --requires, backed by that class edge--> unit memberOf(B)
```

Ownership is atomic and bidirectional for selection purposes. A failing nested
member rejects its enclosing emission unit; a failing outer rejects matching
nested members. Ordinary metadata references to *another* type in InnerClasses
are dependency edges, not evidence that the other type belongs to this source.
Use exact expected-entry inventories and enclosing/nest/source evidence together;
disagreement, a missing entry, a duplicate, or an unexpected emitted owner blocks
that unit pending review.

`u -> v` always means **u requires v**. Required class edges map through
`memberOf` to unit edges. Edges within one unit need no new scheduling dependency.
Keep the original class edge, kind, site, report pointer, and owner mapping for
witnesses. Do not reduce a dependency to a bare obfuscated simple name.

For the real failure, define this exact shared prefix:

```text
P = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/
```

The retained unit `P + RRHICHRIRRRCORIIIOICHIOIROCCRO` owns its outer and
`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`. Its outer **extends**
`P + ICOIIRIRRICCHHCCHRIHCHIROCOOHO`, a failed three-member unit. The required edge
is in `events-payload-v8/evidence/selection.json` at
`/selected/34/originalClasses/1/originalSnapshot/super` (line 9848). The latter unit
is `/excludedFailures/5` of `subset-04-registration.json`; the retained unit is
`/owners/26`. This relationship is sufficient to reject the old optional subset.

## 3. Adapter envelope before calling the prototype

The integrating planner should produce a separately versioned immutable envelope
around `input.schema.json`. The following is a field contract, not an assertion
that those records already exist:

```text
saved-report-owner-closure-envelope-v1
  original_archive: {path, sha256}
  context:
    pipeline: ordinary | adapted
    namespace_policy: {id, sha256}
    candidate_stages: [{id, tool_sha256, parameters_sha256}]
    compiler: {executable, version_evidence_pin, flags, release}
    explicit_classpath: [{path, sha256, entry_manifest_pin, role}]
    sourcepath_policy, processor_policy, multi_release_policy
    context_sha256
  input_pins: [{path, sha256, bytes, role}]
  edge_coverage_policy: {id, sha256, covered_attributes_and_source_constructs}
  ownership_evidence: [{unit_id, source_pin, exact_original_member_pins,
                        expected_emitted_entries, ownership_pointers}]
  observations: [{entry, original_sha256, candidate_sha256,
                  report_pin, result_pointer, pipeline, candidate_stage,
                  compiler_scope_pin, compiler_exit, selected_scope_matches}]
  qualifications: [{owner, provider_role, archive_and_entry_pins,
                     exact_resolution, declaration_closure_evidence,
                     context_sha256, target_universe_disjoint}]
  graph_input: owner-closure-plan-input-v1
```

The adapter must verify these facts rather than copying optimistic booleans:

- Pinned inputs still match; original owners/hashes agree across records. Reject
  duplicate JSON keys and duplicate result rows; do not use last-row-wins parsing.
- Every selected unit has a complete, unambiguous member inventory. Every expected
  entry appears exactly once in the saved report. An extra or missing output is a
  scope error, not a class to omit. Preserve errors and failed scope statuses.
- For salvage eligibility, the saved compiler exit is 0, emitted entries equal
  expected entries, and all members have strict MATCH with empty differences and
  the same original archive, pipeline, namespace, and candidate stages. The
  containing strict scope may have failed because *other* complete units failed;
  preserve that status and label this salvage planning only. A failed compiler
  scope supplies no successful-build eligibility, even if partial files exist.
- Ordinary and adapted observations remain separate. The v8 events case is
  adapted. A source unit with incompatible/mixed evidence is blocked or put in a
  separately labeled repair task; do not promote a mixed source unit to an
  ordinary or wholly adapted source proof. Context-incompatible units need
  separate plans.
- Alias-bearing compiler names map back to canonical original identities through
  exact recorded reversible mappings. Ambiguous mappings are blockers.
- Graph coverage is complete **for the versioned compiler-planning policy**, not
  merely because some original snapshots were parsed. Merge saved source imports
  and source-only type references with bytecode references, including declaration
  ABI needed while resolving static calls. Preserve source-only errors that have
  no emitted bytecode. Wildcard imports and unresolved source constructs need a
  recorded resolver result or a coverage gap, not a guessed owner.
- Reference extraction relevant to this policy includes inheritance, interfaces,
  descriptors/arrays/throws, annotations/defaults/type annotations, instruction
  operands, bootstrap handles/dynamic descriptors, generic signatures, and
  enclosing/nest/member metadata. Include transitive declaration lookup through
  qualified external inputs; otherwise qualification is incomplete. A policy may
  separately justify which debug/frame facts do not affect compiler lookup; no
  attribute is stripped or ignored by the frozen structural verifier.
- `MISSING`, `AMBIGUOUS`, parse failures, truncated traversal, `max_depth`,
  `max_classes`, uncovered attributes/source constructs, and missing edge kinds
  never mean an empty outgoing dependency set. Mark affected units incomplete and
  propagate rejection to consumers. `max_classes_hit=false` alone is insufficient.
- Plausible reflection strings are advisory only and prove no compile/runtime
  dependency. All typed edges admitted to this conservative graph are hard; the
  prototype rejects silent downgrades to advisory.

The prototype checks graph structure and gates; it does **not** implement this
envelope verifier, source parser, classfile parser, dependency resolver, or SHA
qualification service. `eligible`, `closure_complete`, and `edges_complete` are
trusted adapter outputs, not trust decisions made by accepting arbitrary JSON.

## 4. No donor escape hatch

Maintain `target_universe` from the **whole original attempted target inventory**,
not from the post-exclusion subset. In the real case this is 57 owners, not 37.
A target remains a target when its source owner fails. Never copy its original
implementation onto the compiler classpath to satisfy a retained dependent.
The prototype rejects an excluded target even if an external row says qualified.

A non-target provider must be an exact, unambiguous, genuinely supplied/pinned
input qualified in the same context, with its required declaration closure.
`ORIGINAL`, `matchedplain`, `adapted`, a source filename, a donor entry count, or
`SUPPLIED` in a shallow frontier report is not that qualification. Verify exact
lookup ABI, transitive dependencies, namespace, origin collisions, and target
exclusion. Do not expand the original JAR classpath as a fallback. A caller cannot
repair a plan by merely changing `status` to qualified or `edges_complete` to true.

This prototype has no alternative-provider rule for earlier candidate target
outputs. If the coordinator later adds one, use a new schema and explicit pinned
candidate provenance/context validation; never reinterpret a target original as
that candidate provider.

## 5. Greatest safe subset, SCCs, witnesses

For a fixed context and complete conservative graph, seed forbidden units `F0`
with failing/missing member observations, compiler-scope failures, incomplete
source closure, incomplete edge coverage, explicitly excluded units, and required
dependencies without a qualified provider. For a required excluded target, seed
its consumer with a terminal edge witness even if the target unit was omitted
from the supplied units list.

```text
F := F0
queue := F0
while queue not empty:
    v := pop(queue)
    for each real unit edge u -> v:
        if u not in F:
            add u to F; record next[u] = v and original edge; push u
S := U \ F
```

Compute SCCs of the full unit graph before selection. Every SCC is wholly retained
or rejected; a cycle with one forbidden unit rejects all its members and all
transitive consumers. The prototype computes iterative Kosaraju SCCs and reverse
multi-source BFS on actual unit edges. Running BFS on original edges preserves
shortest **edge** witnesses even inside a cycle; a bare component-level path
would need expansion back into actual owner edges before it is evidence.

For each rejection, emit the unit, all atomic class members, component ID,
original direct blocker(s), terminal seed, `unit_path`, and actual class edges
with report pointers. Maintain all direct reasons, and choose one deterministic
shortest propagated witness. Ties use sorted unit IDs, blocker codes, and edge
IDs. `previously_selected_dependency_witnesses` specifically identifies old
retained units reaching rejected parents/providers. This supports both the
events retained-child case and the inverse case where a passing outer encloses a
failing nested member. The known-edge upper-bound view is explicitly non-dispatch
data when completeness fails; it must never be registered as a successful scope.

**Why greatest, not merely locally maximal:** every safe set excludes `F0`.
Closure forces it to exclude every reverse-reachable dependent of `F0` too. Thus
every safe set is contained in `S`. Every dependency of a member of `S` is either
in `S` or qualified, so `S` itself is safe relative to this graph. The result is
the unique greatest set under these monotone, fixed-context assumptions. Pairwise
name conflicts, context alternatives, and hard batch budgets violate those
assumptions and require a separate constrained planning phase.

Core graph construction, SCCs, and rejection propagation are `O(V + E)` excluding
sorting. Sorted deterministic output adds sorting costs. Materializing all full
witness paths can take quadratic output space on a long rejected chain; a
production planner should store `next_unit`/edge pointers and expand witnesses on
demand, with an explicit output bound. Never truncate away a blocker silently.

## 6. Batch scheduling after safe-subset selection

`dependency_first_scc_order` is a scheduling hint, not permission to compile each
SCC independently. For a seed component `K`, a safe source batch is its forward
prerequisite closure in the retained component DAG, including `K`. Add an entire
closure at a time. Two batches may overlap sources; account for repeated work.
Do not split an SCC, split a source unit, or omit prerequisites just because an
earlier batch mentioned them. Under this prototype, prerequisite target sources
must be in the batch because earlier target outputs are not qualified externals.

With a budget `B`, deterministic greedy packing can rank seeds by saved evidence,
compute `need = closure(seed)`, and admit `batch union need` only if its measured
unit/class/source-byte costs fit. A single over-budget SCC or prerequisite closure
gets a `budget_unschedulable` witness with the full required components and costs;
it is not a structural mismatch and does not invalidate another feasible batch.
Do not claim the greedy schedule maximizes value/cardinality. Finding a unique
greatest set applies to the unbudgeted closure problem, not this packing problem.

The prototype returns the DAG/order only. Budget packing and its fixture cases
below are proposed coordinator work, not implemented or measured here.

## 7. Output and coordinator boundaries

The main planner should store the frozen graph input, input pin manifest, context
hash, ownership relation, component DAG, selected source/class lists, full
rejections, coverage gaps, and plan digest before proposing any new authorized
trial. The output is `PLANNED_METADATA_ONLY`, with `accepted_additions=0`.
Refuse registration if a batch has an uncovered required edge, an unresolved
provider, incomplete source closure, or a rejected component in its prerequisite
closure. Keep a rejected plan reviewable; do not silently shrink it without a
new explicit plan artifact.

After an independently authorized future compiler/strict run, require exact
expected/emitted equality, successful compiler exit, unchanged oracle/policy,
complete comparison results, and accepted source-closure rules before promotion.
No such run is performed or authorized by this handoff.

## 8. Expected fixture cases

Implemented and actually run in `test-closure.cjs`: independent owners; direct
retained-child/excluded-parent; reverse-direction guard; transitive chain; safe
cycle; failed cycle plus incoming dependent; failed outer with matching nested;
nested dependency mapping; a literal `$` in a top-level owner; excluded target
with an attempted qualified donor bypass; qualified non-target context versus
stale context; reflection advisory versus hard misuse; silent typed-edge
downgrade; missing terminal witness; bounded/opaque coverage; incomplete nested
inventory; duplicate ownership/edge IDs; unknown source; absent gates;
deterministic shortest witnesses; self edge; dependency-first order; long chain;
and exhaustive four-unit directed graph/exclusion/subset comparison.

Required adapter fixtures **not implemented here**: duplicate JSON result keys;
report/hash/context drift; same source with multiple top-level owners; extra or
missing emitted classes; source-only import/annotation and generic-signature ABI;
unresolved wildcard import; namespace inverse ambiguity; target hidden inside a
donor's transitive declaration closure; actual frontier cutoffs/parse failures;
ordinary/adapted/mixed-unit conflicts; and byte-identical but ambiguous origins.

Required future scheduling fixtures **not implemented here**: SCC exactly at
budget; SCC over budget; small SCC with over-budget transitive prerequisites;
diamond dependency included once per batch; independent feasible component
surviving another's budget rejection; and prerequisites carried into each batch
without automatically qualifying original target implementations as donors.
