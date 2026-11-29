"""Finish metadata, check current protected bytes, and write the terminal seal last."""
import collections
import hashlib
import json
import pathlib
import traceback

import scan

ROOT,OWN,PREFIX,DOC=scan.ROOT,scan.OWN,scan.PREFIX,scan.DOC
need,loads,sha=scan.need,scan.loads,scan.sha
def get(n):return loads((OWN/n).read_bytes())
def digest(p):
    h=hashlib.sha256()
    with p.open('rb') as f:
        for b in iter(lambda:f.read(4*1024*1024),b''):h.update(b)
    return h.hexdigest()

def persist(name,value):
    """Continue after a partial write only when the saved content is identical."""
    p=OWN/name
    if p.exists():need(get(name)==value,'PARTIAL_FINALIZATION_CONTENT_DIFFERS',name)
    else:scan.write(name,value)

NOTES={
 'apollo-contracts-v6':'Two adapted complete units. Retain both compiler experiments, failed/intermediate frame and null-refinement attempts, and final candidate-only refinement. The unchanged module is explicitly carried beside the refined thread; no extra operation row is invented.',
 'apollo-common-v6':'One four-source compiler scope exited 1, with 20 saved missing-Configurate diagnostics and zero output. No strict measurement exists for that failed scope. Preserve the bounded 3,876-path supplier search, its errors, and recovery limits; search candidates are not proven dependencies.',
 'apollo-protobuf-v6':'Two eight-source enum scopes each emitted all 16 classes and failed strict comparison; outer and anonymous siblings are preserved. One four-message scope exited 1 with zero output; the other message units were not measured individually. Unsupported annotation boundaries are exclusions, not new UNRESOLVED measurements.',
 'hud-editor-v6':'Nine adapted complete one-class units use three distinct saved endpoints. Four accepted classes came from a shared compiler scope that exited 1 because another source failed. The failed item source retains its compiler failure without an invented strict status. Keep all emitted classes and intermediate comparisons.',
 'coordinates-v6':'Zero new compiler or oracle trials. Preserve six remaining dispositions and the historical exit-1, 40-diagnostic, zero-output generic source scope. Only two historical entries were measured UNRESOLVED for type annotations; the other exclusions are not six fresh UNRESOLVED results.',
 'config-store-v6':'Zero new compiler trials or identities. Carry all 16 saved reports and 16 class archives: 44 stage-class observations, including 26 MISMATCH and 18 MATCH observations. Four historical inverse audit.jsonl streams are explicitly unavailable. Saved summaries and endpoint archives do not substitute for those bytes; original-only lists absent from these carried reports are not reconstructed.',
 'events-payload-v6':'The initial 61-source scope exited 1 with zero output. The final 53-source closure includes all 58 emitted classes, including five nested outputs. Inverse type mapping visits are zero but serialization changes all 58 streams; frame pruning changes two and preserves 56 byte-identically. All remain adapted under the declared pipeline.',
 'lifecycle-settings-v6':'Four complete adapted units retain raw, inverse type, synthetic-name, and frame stages and complete archived outputs. Per-class no-op name/frame links remain explicit. Compiler namespace dependencies and helper binaries do not create source gains.',
 'render-composite-v6':'Zero gains. Preserve the complete one-source emission and current and carried historical transformation endpoints, measured residual facts, unsupported/remaining barriers, and the saved source-closure failure. No new strict success is inferred from bounded residual differences.',
 'input-controls-v6':'Two complete adapted units retain both source representations and all raw/pruned emissions. Candidate-only frame pruning is separate from ordinary source compilation; the original-to-candidate comparisons and saved frame-preservation proof remain distinct.',
 'fps-neighbors-v6':'One ordinary complete unit is supported by the actual registered original-roundtrip-result-v1 report: compile exit 0, generated 1, strict 1/1. Earlier manual experimental failures and the other raw nonmatching class remain separate; only the authentic registered report supplies new coordinator provenance.',
 'network-rules-v6':'Two ordinary plus five adapted identities span six final complete source units. One source has an ordinary outer class and an adapted anonymous sibling, so it is not a complete ordinary source unit. Method-name, captured-field, and frame stages retain all seven outputs and every byte-identical link.',
 'resource-render-v6':'One manual ordinary and one adapted complete unit. Preserve failed dependency preselection and all intermediate emitted scopes. The texture frame gate compares candidate bytes to candidate bytes and cannot count as an original-JAR MATCH; original comparisons independently support acceptance.',
 'client-values-v6':'Eight ordinary classes plus four adapted classes span ten complete source units. Two ordinary matches are nested classes whose outers require adaptation. Exactly six units are fully ordinary; four more close through the adapted pipeline. Historical source versions and failed/mismatching trials remain bound separately.',
 'verified-source-bundle-v6':'Immutable carry only, with zero new MATCH measurements. Preserve its 233 identities, 176 selected source versions / 175 lexical units, 174 complete source versions, missing-audit qualifications, and its exact terminal inventory; no payload was changed or copied into this index.'
}

def main():
    need(not (OWN/'inventory.json').exists(),'ALREADY_SEALED')
    need(not (ROOT/DOC).exists(),'NEW_DOCUMENT_ALREADY_EXISTS')
    s=get('assembly-summary.json');a=get('audit-summary.json');op=get('operation-summary.json');sc=get('scan-summary.json')
    need(all(j['status']=='PASS' for j in (s,a,op,sc)),'INCOMPLETE_PHASE')
    idx=get('class-index.json');reports=get('saved-strict-reports.json')['reports'];scope_rows=get('scope-dispositions.json')['scopes']
    source_union=get('cumulative-source-version-index.json')['summary']
    need(len(scope_rows)==15 and set(NOTES)=={r['scope'] for r in scope_rows},'SCOPE_QUALIFICATION_COVERAGE')
    residuals=[]
    for r in reports:
        non=[x for x in r['results'] if x['status']!='MATCH']
        if non or r['header']['errors']:
            residuals.append({'report':r['id'],'scope':r['scope'],'representation':r['representation'],'comparison_kind':r['comparison_kind'],
                              'selected':r['header']['selected'],'saved_errors':r['header']['errors'],'nonmatching_rows':non,
                              'difference_capture_limit':40,'absence_beyond_saved_differences_is_not_proven':True})
    persist('residual-and-error-index.json',{'reports':residuals,'no_new_UNRESOLVED_results_synthesized':True})
    pins={r['path']:r for r in get('inputs-before.json')['files']}
    for name in ('assembly-inputs.json','audit-inputs.json','operation-inputs.json'):
        for p in get(name)['additional_before_pins']:
            if p['path'] in pins:need(pins[p['path']]['sha256']==p['sha256'],'CONFLICTING_CURRENT_BEFORE_PIN')
            pins[p['path']]=p
    # Include saved zero-output/failure/search boundary records omitted by name
    # filters in the smaller native-fact view. They remain exact saved metadata.
    extras=[]
    for p,row in sorted(pins.items()):
        if not p.endswith('.json') or not any(p.startswith(PREFIX+x+'/') for x in NOTES if x!='verified-source-bundle-v6'):continue
        n=pathlib.PurePosixPath(p).name.lower()
        if any(k in n for k in ('failed','search','boundary','rejection','unsupported','experiment-register','historical-evidence-audit')):
            raw=(ROOT/p).read_bytes();need(sha(raw)==row['sha256'],'BOUNDARY_METADATA_DRIFT',p)
            extras.append({'source':{'path':p,'sha256':row['sha256'],'bytes':len(raw)},'saved_content':loads(raw),'new_measurement':False})
    persist('additional-boundary-and-failure-facts.json',{'facts':extras})
    limits={
      'evidence_kind':'Cumulative saved-evidence metadata index; no new class measurement or source reconstruction.',
      'ordinary_policy':'Genuine frozen coordinator/manual provenance retained; only the actual registered FPS report supplies one new coordinator ordinary identity.',
      'class_identity':['exact original relative entry','original class SHA256'],
      'class_conflict_policy':'Fail on differing original hashes, cross-agent identity conflicts, ordinary/adapted overlap, or duplicate entries within one strict report. Same-identity same-pipeline cumulative observations are deduplicated.',
      'source_closure_policy':'A class MATCH is not a complete source-unit MATCH. Expected original owner and all nested/anonymous siblings must equal the full emitted source closure and all must MATCH at a saved endpoint.',
      'strict_limits':['resolved-class-structure-v1 structural equality only','Saved reports retain their complete selected rows, error arrays and native scope. No whole-JAR combined oracle report is fabricated.',
                       'Original 40-difference capture limit and any truncated fact strings are preserved. A missing fact beyond the saved cap does not prove equality or exhaustive absence.',
                       'Original-only class structures are unparsed and unverified by the saved strict runs. Listed membership is checked when present. Absent historical original-only lists remain absent; no list is reconstructed.',
                       'Unknown attributes, Record/module/type-annotation barriers and dependency-only owners remain dispositions unless a saved oracle actually measured UNRESOLVED.',
                       'Four missing historical config inverse audit streams remain unavailable and unverified; summaries and inventories are not their bytes.',
                       'Compiler success, selected structural equality, and source closure do not establish JVM verification, linking, runtime behavior, source-text identity, authentication or whole-client parity.'],
      'symbolic_search_receipts':'The scanner initially tested symbolic USERPROFILE paths literally. reference-resolution-audit.json supersedes that literal status: 2,860 existing supplier-search observations have not been newly hashed unless an actual current pin is shown. None is consumed as an unpinned compiler dependency.',
      'timing':'Read-only reconnaissance preceded the first scan pin. Current before hashes were taken before each consumed input was parsed; the final after pass checks actual current bytes. Historical late-inspection pins are not backdated.',
      'excluded_mutable_state':['.git/index','root .gitignore','coordination HEAD-after files'],
      'scope_qualifications':NOTES,
      'execution':{'git_invocations':0,'delegated_agents':0,'downloads':0,'compiler_invocations':0,'oracle_invocations':0,'transformation_invocations':0,'historical_helper_invocations':0,'old_fixture_replays':0,'target_classes_loaded_or_executed':False,'class_bytes_copied':0}
    }
    persist('evidence-limits.json',limits)
    # The current-byte pass completed before the first finalizer's receipt-filter
    # failure. Preserve that completed pass rather than backdating or overwriting
    # it; the independent verifier rehashes every protected file after sealing.
    if (OWN/'terminal-protected-hashes.json').exists():
        prior=get('terminal-protected-hashes.json');protected=prior['files']
        need(prior['status']=='PASS' and prior['all_unchanged'],'PARTIAL_PROTECTION_NOT_PASS')
        need(len(protected)==len(pins) and {r['path'] for r in protected}==set(pins),'PARTIAL_PROTECTION_SCOPE_DIFFERS')
        for row in protected:
            before=pins[row['path']]
            need(not scan.mutable(row['path']) and row['unchanged'] and row['bytes']==before['bytes']
                 and row['before_sha256']==row['after_sha256']==before['sha256'],'PARTIAL_PROTECTION_BINDING_DIFFERS',row['path'])
        failed=OWN/'finalization-failure-001.json'
        need(failed.is_file(),'PARTIAL_FINALIZATION_WITHOUT_FAILURE_RECEIPT')
        persist('finalization-recovery.json',{'status':'RESUMED_AFTER_PRESERVED_FAILURE',
                'failure':{'path':failed.relative_to(ROOT).as_posix(),'sha256':digest(failed)},
                'cause':'Broad *-failure-*.json filter selected a summary document; restrict it to numbered helper-failure receipts.',
                'completed_current_byte_pass':{'path':(OWN/'terminal-protected-hashes.json').relative_to(ROOT).as_posix(),
                                               'sha256':digest(OWN/'terminal-protected-hashes.json'),'files':len(protected)},
                'previous_metadata_compared_before_reuse':True,'postseal_read_only_protected_byte_recheck_required':True,
                'completed_scan_or_measurement_replayed':False})
    else:
        protected=[]
        for p,before in sorted(pins.items()):
            need(not scan.mutable(p),'MUTABLE_PATH_PINNED',p)
            q=ROOT/p;need(q.is_file(),'PROTECTED_INPUT_DISAPPEARED',p)
            after=digest(q);need(after==before['sha256'],'PROTECTED_INPUT_CHANGED',p)
            protected.append({'path':p,'bytes':q.stat().st_size,'before_sha256':before['sha256'],'after_sha256':after,'unchanged':True})
        scan.write('terminal-protected-hashes.json',{'status':'PASS','timing':limits['timing'],'files':protected,'all_unchanged':True,'mutable_state_excluded':limits['excluded_mutable_state']})
    bundle=next(x for x in scope_rows if x['scope']=='verified-source-bundle-v6')
    need(bundle['inventory']['sha256']=='4e7839282255778bbdc1e622a51f7fba04730ba9d75116a19ae068d6ce42e772','IMMUTABLE_BUNDLE_SEAL_CHANGED')
    attempts=[]
    for p in sorted(OWN.glob('*-failure-[0-9][0-9][0-9].json')):
        raw=p.read_bytes();j=loads(raw)
        need(j.get('status')=='FAILED' and isinstance(j.get('error'),str),'INVALID_NUMBERED_HELPER_FAILURE',p.name)
        attempts.append({'path':p.relative_to(ROOT).as_posix(),'sha256':sha(raw),'bytes':len(raw),
                         'status':j['status'],'error':j['error'],'retained':True})
    scan.write('new-helper-failure-attempts.json',{'failed_attempts':attempts,'all_failures_preserved':True,
               'successful_successors':['scan-summary.json','assembly-summary.json','audit-summary.json','operation-summary.json','cumulative-source-version-index.json'],
               'historical_helpers_executed':False})
    result=dict(s,scan=sc,audit=a,operations=op,cumulative_sources=source_union,
                protected_current_inputs=len(protected),protected_current_bytes=sum(x['bytes'] for x in protected),
                original_archive_sha256=scan.JAR_SHA,strict_oracle_source_sha256=scan.ORACLE_SHA,
                retained_new_helper_failed_attempts=len(attempts),
                frozen_bundle_terminal_inventory_sha256=bundle['inventory']['sha256'],
                cumulative_ordinary_coordinator=s['baseline_coordinator_ordinary']+s['new_coordinator_ordinary'],
                cumulative_ordinary_manual=s['baseline_manual_ordinary']+s['new_manual_ordinary'],
                scope_gains=[{'scope':x['scope'],'ordinary':x['new_ordinary'],'adapted':x['new_adapted']} for x in scope_rows],
                limits='evidence-limits.json',new_runtime_or_authentication_claims=False,terminal_inventory='inventory.json')
    scan.write('RESULT.json',result)
    lines=['# Sixth-cycle cumulative saved-evidence class index','',
      'Status: PASS. Metadata aggregation only; no new compiler, transformer, oracle, target execution, or MATCH measurement.','',
      f"The independently deduplicated union contains **{s['total']} identities: {s['ordinary']} ordinary and {s['adapted']} adapted**. It carries the genuine fifth-cycle baseline of 192 ordinary (189 coordinator + 3 manual) and 41 adapted identities, then adds 12 ordinary + 85 adapted = 97 disjoint identities. No class was reclassified to reach a target count.",'',
      'Only the actual registered FPS report supplies new coordinator evidence. The cumulative ordinary split is **190 coordinator + 14 manual = 204**. Frozen fifth-cycle provenance is retained verbatim inside each carried binding.','',
      '## Scope coverage','',
      '| Sealed scope | New ordinary | New adapted | New complete source versions |',
      '| --- | ---: | ---: | ---: |']
    cl=get('selected-source-closure-audit.json')['scope_counts']
    for row in scope_rows:lines.append(f"| {row['scope']} | {row['new_ordinary']} | {row['new_adapted']} | {cl[row['scope']]['selected_source_versions']} |")
    lines+=['',f"All 15 native terminal inventories and {sc['sealed_artifacts']:,} sealed artifact records were byte-checked, including their matching external documents. There are {s['compiler_scopes']} new saved compiler scopes: {s['failed_compiler_scopes']} exited nonzero and {s['zero_output_compiler_scopes']} emitted no classes. The index retains {sc['strict_representations']} direct/archived strict representations; every selected candidate is bound to archived SHA256 and parsed this_class.",'',
      'The additions have **89 complete source byte versions**, including nine fully ordinary source units. Class counts and source-unit counts are separate. Client-values contributes eight ordinary class matches but six complete ordinary units; the final ordinary/adapted closure contains ten units. Network contributes seven classes across six units, with one mixed outer/anonymous unit.','',
      f"Across both cycles, source-owner/SHA256 deduplication yields **{source_union['selected_source_byte_versions']} selected source byte versions / {source_union['lexical_source_units']} lexical units**, with **{source_union['complete_source_byte_versions']} complete versions and {source_union['partial_source_byte_versions']} partial versions**. No new version duplicates a baseline version; both partial baseline versions remain partial.",'',
      '## Saved operation and rejection checks','',
      'Twelve normalized transformation chains contain 25 transitions and 215 per-class links. Of these, 214 match native per-class audit records. The remaining link is the byte-identical Apollo module retained beside the refined thread; both endpoints are archived, and no transformer row is invented. All no-op links are retained. Namespace specs, tools, mappings, JDK launchers, compiler dependencies, complete emissions, source snapshots, and raw/repair hashes are pinned through the machine-readable indexes.','',
      'Twelve new metadata-only mutation controls rejected scope omission, missing nested outputs, conflicting original identities, ordinary/adapted overlap, forged coordinator provenance, omitted no-op links, broken stage hashes, unsafe paths, unavailable artifacts, and wrong artifact hashes. Historical fixtures and helpers were not executed.','',
      '## Scope qualifications','']
    for scope in NOTES:lines += [f'**{scope}.** {NOTES[scope]}','']
    lines+=['## Evidence limits and current protection','',
      'Strict results use the unchanged resolved-class-structure-v1 policy and original JAR. The saved 40-difference cap and truncated fact strings do not establish exhaustive absence of further differences. Complete selected scopes, failures, measured original-missing aliases, errors, unsupported boundaries, and dependency-only owners remain distinguishable. Exclusions and zero outputs are not fabricated UNRESOLVED results.','',
      f"Original JAR SHA256: `{scan.JAR_SHA}`. Unchanged oracle source SHA256: `{scan.ORACLE_SHA}`. Frozen ordinary, manual and adapted index pins are retained in every baseline class binding, and the 189 coordinator identities were independently checked against the authentic frozen cumulative ledger.",'',
      'Six historical plain report paths are resolved to exact lossless gzip bytes; 16 historical source-version mismatches resolve to exact saved snapshots. The literal scan also recorded symbolic USERPROFILE paths as missing: the resolution audit correctly labels all 2,860 as existing bounded supplier-search observations, without claiming new byte verification unless a current pin is present. Actual compiler dependencies are separately pinned. Four older config inverse audit streams remain explicitly unavailable and were not reconstructed.','',
      f"The terminal protection pass checked **{len(protected):,} actual current input files ({result['protected_current_bytes']:,} bytes)** against their current before pins; all are unchanged. Earlier read-only reconnaissance is disclosed. Historical late pins keep their original timing limits. Mutable Git state, root .gitignore, and coordination HEAD-after files are excluded. The immutable source bundle retains terminal inventory SHA256 `{bundle['inventory']['sha256']}`.",'',
      'The first finalizer completed that current-byte pass, then stopped because its broad failure-receipt filename filter selected a summary document. The failure and completed pass are retained; finalization resumed after exact metadata comparisons. The independent verifier rehashes all protected inputs after sealing. See `finalization-recovery.json` for the timing and recovery receipt.','',
      'This is structural saved-evidence provenance, not a whole-JAR oracle run, source identity, independent dependency closure, JVM verification, linking, runtime or authentication proof. No original or generated class bytes were copied into this index.','',
      '## Review entry points','',
      '- `class-index.json`: all 330 identities, original/candidate hashes, preserved baseline records, compiler/source bindings, and selected report/stage witnesses.',
      '- `compiler-scopes.json`, `saved-command-receipts.json`, `saved-strict-reports.json`, and `residual-and-error-index.json`: complete emitted scopes, saved commands/exits, selected rows/errors, and retained failures.',
      '- `source-closures.json`, `selected-source-closure-audit.json`, and `cumulative-source-version-index.json`: compiler-source observations, complete selected closures, and deduplicated cumulative source versions.',
      '- `transformation-chains.json` and `operation-class-bindings.json`: exact endpoint maps, native audit pointers, tool/spec anchors, and every no-op link.',
      '- `sealed-scopes.json`, `archive-index.json`, `report-archive-bindings.json`, and `report-representation-audit.json`: native seals, full archive membership, parsed class owners, and lossless/compact report relationships.',
      '- `native-disposition-and-failure-facts.json`, `additional-boundary-and-failure-facts.json`, `reference-resolution-audit.json`, and `evidence-limits.json`: exclusions, failed scopes, historical limits and unavailable receipts.',
      '- `terminal-protected-hashes.json`: actual current before/after bytes. `inventory.json` covers every durable owned artifact plus the matching Fabric document, except the inventory itself.',
      '- `verify.py`: a read-only independent seal/count/provenance check. Run with `py -3 -B decompiled/roundtrip-candidates/cycle-index-v6/verify.py`; it does not write a receipt after sealing.',
      '', f"The new helpers and all {len(attempts)} failed development attempts are retained in the terminal inventory and listed in `new-helper-failure-attempts.json`. Main may review and commit separately; no Git operations were performed.",'']
    text='\n'.join(lines)
    with (OWN/'RESULT.md').open('x',encoding='utf-8',newline='\n') as f:f.write(text)
    with (ROOT/DOC).open('x',encoding='utf-8',newline='\n') as f:f.write(text)
    # The following inventory is the last durable write. No inventory self-hash,
    # verification receipt, or background writer can modify sealed metadata.
    files=[p for p in OWN.rglob('*') if p.is_file()]
    need(all(p.suffix in ('.json','.md','.py') for p in files),'NON_METADATA_OUTPUT')
    files.append(ROOT/DOC)
    rows=[{'path':p.relative_to(ROOT).as_posix(),'sha256':digest(p),'bytes':p.stat().st_size} for p in sorted(files)]
    scan.write('inventory.json',{'schema':'cycle-index-v6-terminal-inventory','scope':PREFIX+'cycle-index-v6/',
                                'matching_external_document':DOC,'excludes_itself_only':True,'files':rows,
                                'artifact_count':len(rows),'artifact_bytes':sum(r['bytes'] for r in rows),
                                'new_class_measurements':0,'class_bytes_copied':0,'no_background_writers':True})
    print(json.dumps({'status':'SEALED','identities':s['total'],'ordinary':s['ordinary'],'adapted':s['adapted'],
                      'protected_inputs':len(protected),'artifacts':len(rows),'inventory_sha256':digest(OWN/'inventory.json')}))

if __name__=='__main__':
    try:main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():scan.write('finalization-failure-'+str(len(list(OWN.glob('finalization-failure-*.json')))+1).zfill(3)+'.json',{'status':'FAILED','error':str(exc),'traceback':traceback.format_exc()})
        raise
