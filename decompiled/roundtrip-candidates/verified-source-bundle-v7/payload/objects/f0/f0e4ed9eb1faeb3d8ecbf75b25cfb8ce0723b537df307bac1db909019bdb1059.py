"""Write the two new handoffs from the already checked supplemental metadata."""
from collections import Counter
from saved_index import ROOT, OWN, PREFIX, JAR_SHA, ORACLE_SHA, loads, need, digest, write

DOC='fabric-mod/docs/deobfuscation/roundtrip/adapted-cycle-index-v5.md'
def main():
    need(not (OWN/'inventory.json').exists(),'SEALED_OUTPUT_IMMUTABLE')
    index=loads((OWN/'adapted-class-index.json').read_bytes());closures=loads((OWN/'source-closures.json').read_bytes());checks=loads((OWN/'metadata-checks.json').read_bytes())
    c=index['counts'];groups=index['groups'];bindings=loads((OWN/'report-bindings.json').read_bytes())
    need(checks['failed']==0,'METADATA_CHECK_FAILURE')
    summary={'schema':'adapted-cycle-index-v5-final-summary','counts':c,'new_ordinary_entries':[],'new_adapted_entries':index['new_entries'],'cumulative_adapted_entries':index['cumulative_adapted_entries'],'metadata_controls':{'passed':checks['passed'],'failed':checks['failed']},'strict_reports_bound':len(bindings['stages']),'source_compilations_invoked':0,'transformations_invoked':0,'strict_oracle_invocations':0,'old_fixture_suite_replays':0,'target_loads_or_executions':0,'git_operations':0,'delegated_agents':0,'no_new_measurement':True,'ordinary_qualification':index['ordinary_exclusions']['qualification']}
    write('summary.json',summary)
    table='| Workstream | New adapted identities |\n| --- | ---: |\n'+''.join(f"| {g['group']} | {g['new_entries_count']} |\n" for g in groups)+f"| Total | {c['new_adapted']} |\n"
    entries='\n'.join(f"- `{entry}`" for entry in index['new_entries'])
    scopes='| Saved experiment or carry | Complete starting scope | Last selected report: MATCH / MISMATCH / UNRESOLVED / ORIGINAL_MISSING |\n| --- | ---: | --- |\n'
    for s in index['scopes']:
        count=Counter(q['status'] for q in s['stages'][-1]['selected_results']);stats=' / '.join(str(count[k]) for k in ['MATCH','MISMATCH','UNRESOLVED','ORIGINAL_MISSING'])
        scopes+=f"| {s['id']} | {len(s['stages'][0]['classes'])} | {stats} |\n"
    qualification='The ordinary coordinator ledger is read as supplied: 189 individually matched identities across any batch, of which 185 belong to completely matching batches. The exclusion set uses all 189; it is not a complete-source-unit count. Two events result-event identities and one HUD padding-contract identity are added only to the exclusion set. The main coordinator separately validates their ordinary compiler/source/archive records. This work creates no ordinary measurement or substitute coordinator report. The 233-identity union is conditional on that separate validation.'
    result=f'''# Fifth-cycle adapted saved-evidence index

November 29, 2026. **PASS: {c['new_adapted']} newly sealed adapted identities indexed; {c['historical_adapted']} historical identities carried; {c['cumulative_nonordinary_adapted']} cumulative nonordinary adapted identities.** Exact new ordinary entries from this work: `[]` (0). New metadata controls: **{checks['passed']}/{checks['passed']} PASS**.

The ordinary exclusion union is **{c['ordinary_exclusion_union']}** and the disjoint ordinary/adapted identity union is **{c['ordinary_plus_adapted_union']}**. {qualification}

{table}
The counts are measured from exact case-sensitive class entries and byte-bound saved results. They were not imposed as acceptance conditions. The current workstream selections retain {c['cycle_selected_observations']} observations: 22 MATCH, four MISMATCH and three UNRESOLVED. The 22 matching observations reduce to 19 unique identities after three repeated HUD nested matches; the already accepted config anonymous `$1` removes one further historical overlap, leaving 18 gains. All three manual ordinary entries are excluded before adapted gains are counted.

## Exact new adapted entries

{entries}

`adapted-class-index.json` contains all 41 class rows, original hashes, current report/candidate/source bindings, baseline pointers, all stage observations and complete-unit references. `summary.json` provides the exact entry lists and compact counts.

## Complete source units and retained failed scopes

There are **{closures['complete_current_source_units']} completely matching current source units**. Every physical compiler output and every original outer/nested identity for each such unit is selected and MATCH. This source-unit classification does not establish source semantics or runtime equivalence. Exact source hashes and per-unit identities are in `source-closures.json`.

- HUD editor's earlier layout closure remains three MATCH and two MISMATCH. Its three nested matches are individual class evidence. The switch-field follow-up's complete five-class closure passes separately; only its outer and switch helper add identities. The earlier failures remain unchanged.
- Config's final complete dispatcher subset is 2/2 MATCH and includes the historical anonymous `$1`. Its final full three-class store/dispatcher scope remains two MATCH and one MISMATCH. The store is not accepted. All four experiments' raw/restored/named/final reports and archives are retained.
- Apollo's three complete source units are carried from the authentic nine-class, eight-source raw compiler scope, which remains five MATCH and four MISMATCH. The three-source selection is checked against the full source ownership closure before its saved pruning stage is indexed.
- Render's base comes from the v4 complete four-class compiler scope and its saved inverse/name chain. Only the independently complete base source unit is carried into the new pruning stage. The separately compiled composite retains its 14-frame MISMATCH.
- Coordinates retains all five three-class stages. The temporary `BiomeRenderer` raw identity is ORIGINAL_MISSING and is explicitly bound through the type inverse. Synthetic method names, the byte-identical pruning stage and the corrected captured-field spec remain separate links. The two zero-output failed compiler trials remain failures.
- Events registration retains the genuine dedup-disabled compiler input and two restored synthetic names. The failed missing-Pair trial emits zero classes and remains compiler-only evidence.
- Events dependency contributes zero identities. Each of its three four-class reports remains zero MATCH, one MISMATCH and three UNRESOLVED.

{scopes}
The 16 archived scope views include carried selections; they are not 16 new compiler runs. The complete Apollo raw nine-class report and the v4 render four-class compiler closure remain linked to their smaller carried selections. `raw-compiler-scopes.json` also links three zero-output failures, with their authentic commands, results and diagnostics preserved in the sealed input inventories.

Across the new chains, **37 saved selected reports, 114 observations and 63 nonmatches** are indexed. Those include every real raw/intermediate/final failure used by these chains, including superseded full scopes. `failures.json` keeps the exact reasons and retained differences. The carried baseline ledger separately retains all 73 earlier observations and 36 failures; no historical failure is erased or upgraded. Raw HUD and composite stages without a saved original-parity report are explicitly unmeasured here, while their complete bytes and transformation audits are preserved.

## Evidence and trust boundary

All 11 coordinator-reviewed terminal inventories were pinned and every inventoried artifact was hash-checked. `protected-before.json` lists the 1,760 initially protected files. Additional unchanged compiler helpers, transformation sources and current compiler executable identities are SHA-bound to assertions in those sealed receipts. `protected-hashes.json` records the complete before/after union and its final count. `supporting-evidence.json` preserves the complete inventory closure, including authentic source/compiler logs, tools, specs, stage audits, candidate archives and full saved reports. Historical fixture files are only hashed files; no fixture suite is replayed.

`report-bindings.json` verifies exact selected-result equality against lossless full-report representations where present, including GZIP and ZIP members. Every bound candidate member's SHA and parsed `this_class` agree with its stage entry; original class hashes are read directly from the protected JAR without extraction or loading. Namespace inverses use total bijective entry/hash projections, allowing the authentic alias rename without weakening `New-AdaptedRoundtripLedgerV5.ps1`.

`ordinary-exclusion-ledger.json` and `baseline-ledger-carry.json` are exact byte copies, respectively, of the supplied 189-entry ordinary join and the immutable baseline ledger. They preserve the supplied records across cleanup of the ordinary join's build directory. They are carry copies, not new measurements. Their origin identities are retained in the main index and sealing receipt.

The index trusts the coordinator's review decision for the externally pinned terminal inventories. Hashes bind bytes; they cannot establish that a past process ran and are not signatures. The adapter does not replay structural parity. Every complete-source claim is limited to the saved strict policy and exact emitted/original nested identity closure.

Config's four namespace stages have a narrower preservation boundary: their sealed summaries record every input hash, the tool/config pins and the referenced audit SHA, and their sealed output inventories record every restored class hash. Both complete class archives are available and checked, so the adapter binds those unchanged-entry input/output projections. The referenced plain `audit.jsonl` bytes are not preserved in the reviewed inventories and are not claimed verified. Each transformation record explicitly reports that absence and retains the saved audit reference; no audit rows or bytes are reconstructed. New negative controls reject conflicting audit references and incomplete output inventories.

## Preservation and execution limits

Main JAR before/after: `{JAR_SHA}`.

Strict oracle before/after: `{ORACLE_SHA}`.

The immutable adapted-ledger-v5 tree, doc and two tools remain untouched, including terminal inventory SHA `c099bc49958464518eda11d98808e6798623a15ec70ed62550dc0ae66216a08a`. The existing ledger's unchanged-entry-name restriction remains intact. All writes are confined to this new candidate subtree and `fabric-mod/docs/deobfuscation/roundtrip/adapted-cycle-index-v5.md`. No ordinary build/coordination/snapshot output is written and no module-behavior work is inspected.

New target compiler invocations: **0**. Transform invocations: **0**. Oracle invocations: **0**. Old fixture-suite replays: **0**. Target loads/executions: **0**. Downloads, Git operations and delegated agents: **0**. Only new Python metadata parsing, aggregation and controls run.

The baseline's historical config protected-set limitation, report limits of 40 retained differences and truncated long fact values remain explicit. No missing facts, timestamps, exit codes or measurement bytes are invented. No Java semantic, JVM verification, runtime, dependency implementation or whole-client parity claim is made.

The terminal `inventory.json` enumerates every durable artifact in this new subtree plus the assigned new Fabric doc, except itself. Its SHA is supplied in the final handoff to avoid a circular digest. `seal_index.py --verify` performs read-only protection and terminal-inventory verification after sealing.
'''
    doc=f'''# Fifth-cycle adapted index over saved sealed evidence

November 29, 2026. The narrow saved-evidence adapter in `decompiled/roundtrip-candidates/adapted-cycle-index-v5/` indexes **18 new adapted identities**, carries **23** historical identities and yields **41** cumulative nonordinary adapted identities. It creates **zero ordinary measurements**. The current ordinary exclusion set is **192** and its disjoint union with adapted identities is **233**.

{qualification}

{table}
## Authority and interface

`saved_index.py` is a separately named, finite-scope metadata adapter. It does not edit, invoke or weaken the immutable `New-AdaptedRoundtripLedgerV5.ps1`, whose unchanged-entry-name rule is retained. The adapter instead validates authentic alias chains as total, bijective input/output entry and SHA projections. Its inventory allowlist is the coordinator-reviewed set in `inspect_saved.py`; every artifact in those 11 inventories is checked before successful output. The inventory pins authorize reviewed file identities, not historical execution or digital signatures.

Read-only checks from the repository root, after sealing:

```powershell
py -3 -B decompiled/roundtrip-candidates/adapted-cycle-index-v5/saved_index.py --check
py -3 -B decompiled/roundtrip-candidates/adapted-cycle-index-v5/seal_index.py --verify
```

The first recomputes this new metadata aggregation and compares it to the saved index. The second verifies the protected-file union, exact carry snapshots and terminal inventory. Neither executes saved commands. Existing sealed outputs cannot be refreshed. The development-only refresh option is guarded by terminal inventory existence.

## Schema and fail-closed rules

`adapted-class-index.json`, schema `adapted-cycle-saved-index-v5`, contains the pinned baseline/ordinary authorities, 41 per-class rows, exact new-entry list, nine workstream deltas, 16 real saved experiment/carry scopes and 114 selected stage observations. Every stage links its complete candidate archive/prefix, every candidate SHA, parsed `this_class`, source owner, transformation tool/spec/audit and complete saved selected results. Raw observations without a saved parity report are labeled unmeasured, never assumed MATCH.

Checks require unique JSON keys, inventory and file hashes, safe paths, duplicate-free ZIP members, class-entry/internal-name agreement, exact selected report/archive sets, original/candidate SHA agreement, truthful status counters and scope-success flags, complete failure details, unambiguous lexical source owners, explicit compiler source arguments, exact source snapshots, total transformation projections and complete source carries. Contradictory statuses for identical entry/candidate bytes are rejected. A missing or changed tool, spec, source, class member, chain link or report cannot produce successful output.

Class identities are deduplicated case-sensitively. Ordinary exclusions and the entire historical adapted set are removed before calculating gains. Only endpoint observations in the declared cycle selections contribute gains; prior raw MATCH observations and superseded experiments do not independently confer acceptance. The 22 current matching observations reduce to 19 distinct entries after three repeated HUD nested matches; one historical config anonymous entry leaves 18 new identities.

`source-closures.json` separately identifies **12 complete current source units**. A complete unit requires a successful saved compiler exit, every physical source-owned compiler output and every original outer/nested identity selected and MATCH. Earlier individual nested matches do not establish complete-source recovery.

## Required distinctions and failed scopes

- Lifecycle: two complete source units; raw frame mismatches remain linked to the passing adapted report.
- Events registration: one complete interface after genuine javac lambda deduplication was disabled and two synthetic names were restored. Its earlier raw mismatch and zero-output missing-Pair compilation failure remain evidence.
- HUD editor: two independent source units pass; the layout still has three individually matching nested identities and two failures. The separate switch-field follow-up passes all five layout classes, adds only two identities and establishes that complete source unit without rewriting the earlier failure.
- Apollo: three complete carried source units come from the authentic nine-class compiler scope, whose complete five-MATCH/four-MISMATCH report remains linked. One saved pruning stage supplies the adapted endpoints; no javac runs in this follow-up index.
- Render: the complete base unit is carried from the v4 full compiler/namespace/name chain, then its saved pruning stage passes. The independently compiled composite remains a 14-frame mismatch.
- Config: the final complete dispatcher subset passes 2/2; only its outer class is new. The three-class full scope remains two MATCH and one store MISMATCH. Every trial's raw, restored, named and final report remains preserved.
- Coordinates: all three classes pass through the explicit raw type alias, inverse types, synthetic names, byte-identical prune and corrected captured-field mapping chain. The raw alias ORIGINAL_MISSING and both zero-output failed source trials remain in the record.
- Events dependency: three stages each remain zero MATCH, one MISMATCH and three UNRESOLVED; contribution is zero.

The workstream selections contain 29 observations: 22 MATCH, four MISMATCH and three UNRESOLVED. This is a supplemental union of authentic saved observations, not one combined oracle invocation. It intentionally retains the old HUD failures alongside their later passing follow-up. Across all bound stage reports there are 63 nonmatches. The carried baseline separately preserves its 36 failures. `failures.json`, `raw-compiler-scopes.json`, `report-bindings.json` and the input inventories keep all failure provenance, including the config full-scope store failure outside its passing subset.

Config's plain inverse `audit.jsonl` bytes are absent from the reviewed inventories. Its four stage bindings use the preserved summary input hashes and tool/config pins plus the complete restored-output artifact inventory and archived bytes. The saved audit SHA is retained as an unavailable-byte reference, never described as a verified file. The adapter checks the summary/output projection and makes no new inverse-execution claim.

## Durable artifacts and verification

- `RESULT.md` and `summary.json`: exact new-entry lists, scope outcomes and qualified counts.
- `adapted-class-index.json` and `scope-plan.json`: full aggregation and finite saved-evidence plan.
- `baseline-ledger-carry.json`, `ordinary-exclusion-ledger.json`: exact byte carry copies with original SHA identities, not replacement measurements.
- `source-closures.json`, `raw-compiler-scopes.json`, `report-bindings.json`, `failures.json`: source completeness, full raw closures, exact selected/full report bindings and unchanged failure details.
- `metadata-checks.json`: {checks['passed']}/{checks['passed']} new metadata controls, including missing nested results, mutated candidate/original hashes, forged policy/counters, contradictory identical-candidate statuses, missing alias links, broken chain hashes, absent source owners, unauthorized files, baseline/ordinary nonpromotion, conflicting config audit references and incomplete output projections. No historical fixture suite is replayed.
- `protected-before.json`, `protected-hashes.json`, `supporting-evidence.json`, consumed-evidence catalogs and `seal-receipt.json`: before/after checks and complete reviewed inventory closure.
- `inventory.json`: terminal hashes of every new durable output, helper and this new Fabric document, except the inventory itself.

The 1,760 initial protected files include all immutable sealed proof artifacts, the original archive and oracle. Additional consumed compiler/transform helpers and executable pins are checked against the saved receipts and included in the final before/after union. The old adapted-ledger-v5 inventory remains `c099bc49958464518eda11d98808e6798623a15ec70ed62550dc0ae66216a08a`.

## Limits

All compiler, transformation, oracle, old-fixture and target execution counts for this task are zero. No Git, delegation or downloads occur. No ordinary coordinator output is fabricated or modified. No active module-behavior work is inspected. Every write is inside the assigned new subtree or this new doc.

Hash validation authenticates neither past execution nor semantic equivalence. Exact selected report facts are preserved, including the original 40-difference cap, long-value truncation, unsupported attributes and historical config protected-set limitation. The baseline is explicitly carried from its prior sealed ledger; its old validator is not rerun. The index establishes neither source-text/semantic identity, full JVM verification, dependency implementations, runtime behavior nor whole-client parity.
'''
    with (OWN/'RESULT.md').open('x',encoding='utf-8',newline='\n') as f:f.write(result)
    with (ROOT/DOC).open('x',encoding='utf-8',newline='\n') as f:f.write(doc)
    print('WROTE new RESULT, Fabric doc and exact summary; all output paths remain within the assigned ownership.')
if __name__=='__main__':main()
