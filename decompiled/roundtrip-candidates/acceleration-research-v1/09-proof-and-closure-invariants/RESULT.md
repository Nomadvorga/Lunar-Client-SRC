# Agent 09: proof and closure invariants

Completed 2026-11-30. This is one research child of the requested fifteen. **Research result: use a typed provenance graph plus an explicit admission decision; never accept a class by harvesting old MATCH rows.** No client identity is newly certified here. No Git, delegation, historical compiler/oracle/transform/fixture execution, imports, joins, downloads or class loading occurred. All writes are in this child directory.

The first read was `../README.md`. Its lines 23–26 prohibit promotion from class matches to incomplete source units; lines 34–48 distinguish the current reported 453 committed identities from the sealed v7 baseline of 449 and unreviewed v8 claims. This research neither updates nor independently recertifies either progress figure. V8 handoff counts below are saved claims/evidence, not integrated gains.

## Recommended minimal acceptance contract

There are **three decisions**, not one: (1) is the evidence graph internally and externally bound, (2) what class/unit/scope claim does that graph support, and (3) has the coordinator admitted that exact claim? A planner can answer (1) and prepare (2) quickly. It cannot manufacture (3) from historical observations.

For every proposed class endpoint, require this exact join:

```text
original archive + original class identity/hash
  -> original complete lexical-owner/nested closure
selected source bytes -> identity OR saved exact compiler-input bridge
  -> actual successful compiler invocation (integer exit 0)
  -> COMPLETE emitted inventory == retained raw stage inventory
  -> ordered, contiguous, audited stage/entry/SHA links
  -> exact final class bytes
  -> exact full strict report /results/nonnegative-index row
     [same original archive/class, candidate SHA, unchanged oracle, strict policy]
  -> scope-specific admission rule + explicit reviewed endpoint decision
```

`ClassProven(e)` is the conjunction of these evidence gates through the exact MATCH row. `Admit(e)` additionally requires the explicit reviewed admission policy/endpoint. For a source version `U`, let `C(U)` be its complete original closure and `A(U)` its admitted identities, all tied to that exact selected source/actual compiler-input version and a complete successful compiler witness. Then:

```text
compiled_closure_complete(U) := entire mapped C(U) occurs in one successful raw witness
accepted_selection_complete(U) := A(U) == C(U), with no missing or foreign sibling
individual_only(U) := A(U) is nonempty and A(U) != C(U)
unit_kind(U) := ordinary / adapted / mixed from its admitted class pipelines
new_identity_gain := distinct reviewed admitted identities - frozen accepted identities
```

An empty or wholly rejected unit has neither an accepted complete unit nor individual-only acceptance. A compiled complete witness may contribute only part of its closure to the frozen accepted ledger; keep those two completeness meanings separate. Do not combine an old anonymous-class version with a new outer-class source version to close a unit. A shared batch containing ordinary and adapted singleton units is not thereby a mixed unit.

The original-owner rule actually used in v7 is `entry == owner + '.class'` or `entry.startswith(owner + '$')`, against the complete pinned original inventory, not against report rows. Preserve its version and known lexical owner. A portable extension for multi-owner Java files needs the union of declared lexical-owner closures; splitting arbitrary `$` names cannot establish source ownership. Source completeness is not inter-unit compile dependency closure or runtime readiness. [E1, E4, E11]

## Portable schema

`proof-contract-proposal.json` is the compact proposed field dictionary, invariant list P0–P11, typed stage vocabulary and admission modes. It is **not an executable JSON Schema or a sealed proof**. Store immutable artifact references once and refer to IDs; native raw byte hashes remain the authoritative artifact hashes.

| Record | Minimum binding that must survive normalization |
| --- | --- |
| Roots | Original archive/class inventory; unchanged oracle source and executed tool identity; policy; frozen accepted ledger and separate exclusions; trusted ingestion receipt |
| Source version | Declared owner(s), raw/selected/actual compiler bytes, source-repair provenance, identity or exact spelling bridge, complete original closure and original-to-compiler owner mapping |
| Compiler invocation | Unique native command/result receipt, integer exit, actual expanded argv/argfiles/cwd, executable/JDK/options, ordered exact source and classpath bindings, every emitted class and exact raw stage |
| Stage/edge | Whole inventory and artifact SHA; typed selection/carry/transform/reintegration; per-class input/output owners/SHAs; native tool/spec/audit references including no-ops |
| Strict observation | Native invocation/exit, full expanded report hash plus compressed representation if any, exact selected inventory, all selected results/failures/errors/limits, oracle/original/policy binding, original-only retention qualification |
| Claim/decision | Exact source version, compiler witness, contiguous class path, final report pointer, class pipeline, both unit completeness flags, admission mode, reviewed endpoint allowlist, novelty versus frozen identities |

File refs are repository-relative forward-slash paths plus exact SHA/size; archive refs include container and member-chain SHA/size. JSON pointers or JSONL lines refer to pinned complete documents. Bind compressed bytes **and** expanded complete report bytes, not a projection. Preserve typed unavailable, symbolic, late and after-only observations; do not normalize them into successful current-file pins or retrospective timestamps. Actual receipt IDs must remain distinct when identical reports, outputs or argv occur more than once. [E2, E3, E6, E10, E11]

## Claim distinctions the planner must preserve

| Situation | Evidence meaning | Permitted gain claim |
| --- | --- | --- |
| Exit-0 compiler, exact MATCH class, incomplete sibling closure | Individual class proof with missing siblings retained | Only explicit individual qualification, never a complete unit |
| All original siblings admitted for one exact source version | Complete accepted source unit | Unit classification is the set of sibling pipelines; no whole-client implication |
| Ordinary outer + adapted anonymous implementation | Complete mixed source unit | One ordinary plus one adapted identity, not a wholly ordinary unit |
| Successful compiler, failed broader selected strict report | Rows remain observations under a failed scope | Exact class qualification only if the reviewed decision explicitly permits it; never automatic filtering |
| Nonzero compiler with partial class emissions, even MATCH rows | Failed invocation with complete partial inventory | No new success proof can start there; a later successful recompile needs its own exact receipt/source/output joins |
| Failed registered subset | Failed scope; excluded dependencies may be causal | No gains from that failed scope or from old parent MATCH rows |
| Historical successful compiler reused for a new candidate adaptation | Carried authentic compile; separately measured new stage/gate | May support a reviewed new endpoint; new compile count stays zero |
| Identity snapshot, no-op operation, repack or frozen carry | Byte identity/storage or historical provenance | Zero fresh measurements; zero new identity gain by itself |
| Independent successful recompile of the same class | Distinct successful invocation even if bytes repeat | Count invocation accurately; count the identity once |
| Legacy accepted proof with older qualifications | Exact frozen accepted record | Carry without silently claiming it newly passes a stricter contract |

**Ordinary does not mean raw decompiler text was never repaired.** Render-math-v8 H3 removes three source casts before compiling two accepted ordinary classes; selected-source bytes still equal the actual compiler input, and candidate bytes are untouched javac output. Keep `source_repair` separate from `source/compiler bridge` and from bytecode adaptation. Conversely, a whole-stage inverse/name/pruner no-op is still an actual operation with an audit; it cannot erase provenance or supply a missing ordinary raw-byte witness. [E5, E8, E9]

Use two explicit new-scope rules: `COMPLETE_SELECTED_SCOPE` for trials requiring a nonempty all-MATCH registered scope with strict exit 0, and `EXPLICIT_CLASS_QUALIFICATION` only when a reviewed decision permits exact class qualifications from a successful compiler with broader failed strict scope. Default new unqualified trials to the former. `FROZEN_LEGACY_CARRY` preserves old accepted qualifications; `OBSERVATION_ONLY` covers unreviewed/rejected rows. This preserves v7's deliberate class-level semantics without laundering events-payload-v8's rejected rows. [E1, E7, E8]

## Exact observed counterexamples

1. **Events-payload-v8 is the decisive non-promotion case.** Scope 03 compiled 41 units/55 classes with exit 0; the final frame stage had 49 MATCH and six MISMATCH, strict exit 1. Its genuinely registered subset removed six entire failing owners/18 classes but failed to compile: a retained event extends an excluded owner. Subset 04 emitted zero, compiler exit 1, accepted entries empty. The saved decision explicitly rejects the 49 observed MATCH rows. Two earlier failed scopes and the failed subset have identical empty archive/report SHAs, yet different actual command/input receipt SHAs. Content-addressing must not merge those invocations. [E7]
2. **Render-resource-v8 supplies a real mixed unit.** `acceptance.json#/units/12` has the two-class original closure, one ordinary outer and one adapted `$1`; `/classes/13` binds the outer to `h1-raw`, while `/classes/12` binds the anonymous output to `h1-ready-pruned`. Their selected and actual compiler-source SHA is the same `7f878a0428e22811197d0240b2414635412ccde764f01c1008f4088166ac477a`. The union archive is explicitly not a single compiler scope or extra oracle run. These are saved handoff claims, not new research acceptance. [E9]
3. **Config-values-v8 demonstrates a legitimate explicit class qualification.** Its ordinary singleton comes from exit-0 trial01 with one MATCH/one MISMATCH and strict exit 1. A separate adapted singleton passes its later gate. This is not an accepted mixed source unit; there are two singleton units, one per pipeline. Requiring every parent batch report to exit 0 would reject an intentionally qualified class; allowing every row would wrongly admit events. Admission scope is therefore essential data. [E8]
4. **V7 failed partial output is real, not hypothetical.** `compiler-scopes.json#/scopes/10` is lifecycle trial-3, exit 1, one emitted class; `/scopes/21` is session trial-1, exit 1, three emitted classes. `index.py` retains them and separately anchors accepted paths in later successful receipts. The graph's `INDEPENDENT_RECOMPILE_CARRY` is not a traversable acceptance edge. [E3, E5, E6]
5. **Source naming is not a byte bridge.** V7 accepted path records `/classes/26` and `/classes/92` each bind unequal selected-source/compiler-source SHAs to explicit identifier-change offsets and an actual successful compiler input. Owner/path equality alone is insufficient. `index.py` first finds possible owner matches but later requires these exact saved namespace bridges. [E3, E5]
6. **Frozen carry is not a new experiment.** Verified-source-bundle-v8 preserves 449 old identities, mixed and individual-only qualifications, missing old audit streams, 215 older links/104 no-ops/214 audited links plus one explicit carry, and 289 v7 native-audited links/130 no-ops. It explicitly reports zero new MATCH/class/unit measurements. It also distinguishes a complete saved dispatcher compile witness from that version's partial accepted membership. [E11]

## Risk findings and ranked actions

**P0 — Put admission outside report parsing.** The reviewed coordinator decision must select exact endpoint tuples, identify the intended scope rule, and pin its baseline. Saved class rows can rank planning candidates or bind bytes; they cannot create a new grant or measurement. Historical compiled bytes may be reused with provenance for an authorized new adaptation, but novel acceptance is still a separate reviewed decision. Never count the three identical events empty reports as three successes, nor merge their invocations because content SHAs coincide. [E1, E7, E10]

**P0 — Use an invocation-bound, source-version-bound path, not output-SHA success by association.** Retain numeric child compiler receipt separately from wrapper/runner/strict exit. Require exact actual source input, full emissions, start stage, each graph hop and final gate. A successful output inventory equal to a failed invocation's output does not transfer success to that failed invocation. Classpath directory names attest only explicitly pinned members; they are not a dependency-closure proof. [E2, E3, E5, E6]

**P0 — Do not use `checks.validate()` alone as an untrusted portable proof verifier.** Its fixed context intentionally pins an already selected authentic dataset. The full builder's earlier ingestion/audit supplies guarantees that the mutation validator does not reconstruct. Static inspection shows that `validate()` iterates only submitted unit/edge/compiler collections, checks paths only for start membership/candidate/pipeline, and does not itself replay hop continuity, bind compiler sources to paths, or join native audits on every hop. Its success-stage set is based on same-scope inventory equality; output equality does not identify the invocation. Preserve `index.py`'s richer source/output/graph/audit chain in a new standalone checker rather than copying only the short controls. **This is a portability hardening finding, not evidence of a fabricated accepted historical class.** [E1–E6]

**P1 — Tighten types, uniqueness and pointers before fast joins.** `checks.py:47` parses a pointer tail as `int` and tests only `< len`, so a negative index is not independently rejected there. Canonical `/results/(0|[1-9][0-9]*)`, strict object types, nonnegative bounds and exact row equality remove this ambiguity. `index.py:376–379,533–535` uses `isinstance(x,int)`, which in Python includes booleans; new standalone receipts should use `type(exit) is int`. Reject duplicate inventory owners before dict/set construction, compare declared counts, and require collection coverage, not just element validity. Existing byte/archive ingestion already supplies important duplicate/size guards; preserve them. No historical validator was executed to test these static observations. [E1, E2, E3]

**P1 — Run a selected-owner dependency precheck before the optional subset.** A whole-owner passing subset is not necessarily dependency closed. Use saved dependency metadata to form source-unit dependencies/SCCs; if a retained unit requires an excluded target owner, block the proposal or require an authorized genuine ABI supply. Do not reinsert excluded original implementations to hide the failure. Missing dependency metadata means `REVIEW_REQUIRED`, not proven closure. Events subset04 is the exact failure to avoid. This is a planning precondition, not a replacement for actual javac or runtime linkage proof. [E7]

**P2 — Normalize once, check small deltas.** Coordinator ingestion should produce content-keyed original-closure maps, compiler-invocation maps, stage maps, edge/audit maps, and report-row maps once per sealed catalog. Planner checks are set equality and bounded graph walks over these trusted maps; roughly linear in touched units, emissions, links and report rows. Memoize by pinned catalog/policy plus source/receipt/stage/gate IDs, never by filename or candidate SHA alone. Reuse unchanged accepted proof objects with zero new-measurement/gain annotations. Any missing trust root, changed evidence or policy change invalidates that memoized eligibility. **No end-to-end speedup was measured.** [E1–E6, E11]

## New metadata-only prototype and actual tests

`metadata-contract-prototype.cjs` is a separately labeled, read-only validation kernel. It reads **no repository evidence or class bytes**; the test driver creates new synthetic metadata in memory. Its catalog and admission context are separate inputs, and a successful return always says `newAcceptedClasses: 0`. Native byte authentication and an authoritative decision cannot be proven by self-consistency.

Actual command, run once after authoring this new prototype:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/09-proof-and-closure-invariants/metadata-contract-prototype.cjs --synthetic-tests
```

Actual result: **exit 0, four positive cases passed, 31 adversarial cases rejected**. `synthetic-test-results.json` retains every outcome/rejection reason. Positives cover complete mixed explicit qualification, a full selected passing scope, explicitly incomplete individual acceptance, and unequal source/compiler hashes with a saved bridge. Rejections cover nested omission, mixed promotion, partial failed compiler, boolean/string exits, omitted partial emissions, duplicate owners/count drift, source mismatch, missing bridge/no-op/audit, discontinuous paths, failed stage/recompile carry, pipeline promotion, negative pointer, original/oracle/policy drift, wrong row, old row without admission, failed/empty selected scope, baseline/exclusion overlap and acceptance-by-repack.

These tests validate **only the new synthetic metadata kernel**, not the v7/v8 evidence and not a production implementation of every proposed field. Deliberate limits: one lexical owner and one successful compiler witness per source version; full-stage report selections; supplied catalog trust, spans, artifact hashes, invocation capture, receipt completeness, terminal inventory, legacy schema adaptation and native audit extraction are coordinator responsibilities. The source/compiler bridge test checks endpoint/reference presence, not source token reconstruction. No elapsed benchmark, end-to-end acceptance or compatibility claim is made.

## Evidence references

All paths below are relative to `decompiled/roundtrip-candidates/` unless otherwise stated. Lines are from the files actually read; JSON pointers identify saved records, not a newly generated measurement.

| ID | Exact evidence | What it establishes |
| --- | --- | --- |
| E1 | `cycle-index-v7/checks.py:17–31,33–86,88–123` | Trusted fixed context, class/closure/stage/exit/path guards and historic mutation controls; actual path checks at 75–80 and pointer parsing at 45–48 |
| E2 | `cycle-index-v7/index.py:247–279,376–427` | Full saved report/byte ingestion, original/policy/row counts, lossless gzip identities; numeric exit and expanded argv/native receipts; alias representations are not invocation counts |
| E3 | `cycle-index-v7/index.py:430–487,526–562,598–613` | Proposals precede MATCH joins; exact original closure, source version and partitions; complete successful/failed compiler inventories, reused-path warning, candidate source binding |
| E4 | `cycle-index-v7/index.py:639–659,682–693` | Full stage inventories, typed links/no-ops, failed stage not oracle-gated, exact whole compiler output joins |
| E5 | `cycle-index-v7/index.py:696–765` | Native per-class audit binding; BFS through stage/entry/SHA; successful source-bound starts; recompile-carry excluded; exact namespace source bridge |
| E6 | `cycle-index-v7/compiler-scopes.json#/scopes/10`, `#/scopes/21`; `cycle-index-v7/accepted-compiler-stage-paths.json#/classes/26`, `#/classes/92`; `cycle-index-v7/source-unit-closures.json#/units/76`; `cycle-index-v7/index.py:670,679,800–818` | Failed partial emissions, two exact namespace bridges and incomplete blocklist; source/scope-specific qualifications and explicit later independent recompile |
| E7 | `events-payload-v8/RESULT.md:15–32,63–99,125–139`; `events-payload-v8/RESULT.json#/acceptanceDecision`, `#/compilerScopes/2`, `#/compilerScopes/3`, `#/strictScopes/4`, `#/acceptedEntries`; identical empty reports/archives at `#/strictScopes/0`, `/1`, `/5` versus unique command/input receipts at `#/compilerScopes/0`, `/1`, `/3` | 49 observed matches rejected, inherited selected-owner dependency failure, failed optional subset and content-equal distinct invocations |
| E8 | `config-values-v8/RESULT.md:14–37,60–87` | Explicit singleton ordinary qualification from failed broader strict scope, independent adapted singleton and intact histories |
| E9 | `render-resource-v8/RESULT.md:3–9,31–41,59–67,79–100`; `render-resource-v8/acceptance.json#/units/12`, `#/classes/12`, `#/classes/13`, `#/aggregate_is_single_compiler_scope` | Mixed original outer/anonymous unit, raw versus adapted paths, union is preservation only, no-op and invocation distinctions |
| E10 | `apollo-common-v8/RESULT.md:14–28` | Historical successful full 35-output compiler carry, old failed strict scope, new adaptation/strict gate with zero new target compiles; exact no-op/native provenance |
| E11 | `verified-source-bundle-v8/RESULT.md:13–47`; `render-math-v8/RESULT.md:24–46` | Frozen carry with no new measurements; complete compiled versus accepted membership, qualified missing audits; ordinary source repairs and independent recompile identity deduplication |

## Handoff and integration boundaries

Recommended order: **P0 admission/receipt/path separation**, **P1 closure/dependency/type guards**, then **P2 one-time catalog extraction and incremental metadata cache**. The coordinator alone may add an adapter or integration checker. Keep `RecoveredClassVerifier.java`, its policy, shared tools, archives, raw/readable trees and every sealed proof scope unchanged. Preserve existing accepted ledger records exactly; report legacy exceptions instead of retroactively upgrading or removing them.

Deliverables are this file, `result.json`, `proof-contract-proposal.json`, `metadata-contract-prototype.cjs` and `synthetic-test-results.json`. No background jobs or pending writes remain after handoff. Structural evidence is bounded by the unchanged oracle; none of this establishes original source-text identity, JVM verification, linking/dependency closure, behavior, authentication or whole-client runtime parity.
