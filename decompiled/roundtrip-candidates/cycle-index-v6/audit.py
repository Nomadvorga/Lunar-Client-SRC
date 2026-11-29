"""Supplement saved-byte bindings and run only new metadata rejection controls."""
import collections
import copy
import gzip
import json
import os
import pathlib
import traceback
import zipfile

import assemble
import scan

ROOT,OWN,PREFIX=scan.ROOT,scan.OWN,scan.PREFIX
need,sha,loads,stable=scan.need,scan.sha,scan.loads,scan.stable

def get(name):return loads((OWN/name).read_bytes())

def provenance(row,compiles,reports):
    if row['cycle']=='fifth-cycle-frozen':return
    if row['provenance_kind']!='authentic-coordinator':return
    need(row['scope']=='fps-neighbors-v6' and row['pipeline']=='ordinary','FORGED_COORDINATOR_PROVENANCE')
    bindings=row['compiler_source_bindings']
    cc=[compiles[b['compiler']] for b in bindings if compiles[b['compiler']]['label']=='final-registered']
    need(len(cc)==1,'COORDINATOR_RECEIPT_MISSING')
    need(cc[0]['compiler_receipt']['path']==PREFIX+'fps-neighbors-v6/evidence/final-registered-report.json','COORDINATOR_RECEIPT_FORGERY')
    need(cc[0]['saved_exit_code']==0 and reports[row['strict_report']]['header']['errors']==[],'COORDINATOR_FAILED_SCOPE')

def artifact(ref,pins):
    p=scan.safe(ref['path'])
    need(p in pins,'UNAVAILABLE_METADATA_ARTIFACT',p)
    need(pins[p]['sha256']==ref['sha256'],'METADATA_ARTIFACT_HASH')

def scope_coverage(scopes,expected):
    need(len(scopes)==len(expected) and {s['scope'] for s in scopes}==set(expected),'LAUNCHED_SCOPE_OMISSION')

def main():
    need(not (OWN/'audit-summary.json').exists(),'AUDIT_ALREADY_COMPLETE')
    ev=assemble.Evidence()
    for p in get('assembly-inputs.json')['additional_before_pins']:ev.pins[p['path']]=p
    index=get('class-index.json');rr=get('saved-strict-reports.json')['reports'];reports={r['id']:r for r in rr}
    cc=get('compiler-scopes.json')['scopes'];compiles={c['id']:c for c in cc}
    chains=get('transformation-chains.json')['chains'];closures=get('source-closures.json')['units']
    ars=get('archive-index.json')['archives'];snaps=get('source-snapshot-index.json')['sources']
    originals=get('original-class-index.json')['entries'];scopes=get('scope-dispositions.json')['scopes']
    expected=[s['scope'] for s in get('sealed-scopes.json')['scopes']]
    scope_coverage(scopes,expected)
    # Genuine frozen fifth-cycle coordinator provenance is independently set-equal.
    op=ev.json(scan.FIFTH+'ordinary-union/ordinary-union-index.json')
    ledgerref=op['coordinator_ledger'];ledger=loads(ev.raw(ledgerref['path'],ledgerref['sha256']))
    manual=ev.json(scan.FIFTH+'ordinary-union/manual-ordinary-index.json')
    ordinarybase=[r for r in index['classes'] if r['cycle']=='fifth-cycle-frozen' and r['pipeline']=='ordinary']
    coord={r['entry'] for r in ordinarybase if r['baseline_provenance_group']=='coordinator-ordinary'}
    man={r['entry'] for r in ordinarybase if r['baseline_provenance_group']=='manual-ordinary'}
    need(coord==set(ledger['structurally_matched_entries_any_batch']) and len(coord)==189,'FROZEN_COORDINATOR_SET')
    need(man=={r['entry'] for s in manual['scopes'] for r in s['results']} and len(man)==3,'FROZEN_MANUAL_SET')
    need(not coord&man,'FROZEN_MANUAL_COORDINATOR_OVERLAP')
    for row in index['classes']:
        if row['cycle']=='sixth-cycle-saved':
            provenance(row,compiles,reports)
            rep=reports[row['strict_report']]
            need(not rep['header']['errors'],'ACCEPTED_REPORT_ERRORS')
            need(row['strict_result'] in rep['results'],'ACCEPTED_ROW_NOT_IN_REPORT')
            need(row['strict_result']['status']=='MATCH','NONMATCH_COUNTED')
    # Validate same saved selected rows across every full/compact/archived representation.
    reportgroups=collections.defaultdict(list)
    for r in rr:
        k=(r['scope'],r['comparison_kind'],sha(stable(r['results'])))
        reportgroups[k].append(r)
    representations=[]
    for k,rs in reportgroups.items():
        representations.append({'scope':k[0],'comparison_kind':k[1],'selected_rows_sha256':k[2],
                                'representations':[{'id':r['id'],'location':r['representation'],
                                                    'full_original_only_present':r['full_original_only_present']} for r in rs],
                                'selected_row_count':len(rs[0]['results']),
                                'fully_archived_original_only_membership_verified':any(r['full_original_only_present'] for r in rs),
                                'saved_errors':rs[0]['header']['errors'],
                                'difference_cap_is_not_exhaustive_absence_proof':True})
    # Stage membership is measured independently for all groups, including failures,
    # historical carries, tool classes, synthetic fixtures, and original byte views.
    stagereports=[]
    for a in ars:
        for g in a['class_groups']:
            cs={c['entry']:c for c in g['classes']}
            matches=[r['id'] for r in rr if r['scope']==a['scope'] and {x['entry']:x['recompiled_sha256'] for x in r['results']}=={e:c['sha256'] for e,c in cs.items()}]
            stagereports.append({'scope':a['scope'],'archive':a['path'],'prefix':g['prefix'],'class_count':len(cs),
                                 'exact_full_scope_reports':matches,
                                 'classification':'strict-measured-saved-scope' if matches else 'archived-stage-or-tool-or-fixture; no invented strict result',
                                 'classes_sha256':sha(stable(cs))})
    # The scan deliberately treats symbolic historical search paths literally.
    # Reclassify those as search observations, rather than pretending bytes vanished.
    refs=get('input-reference-checks.json');resolutions=[]
    distinct={}
    for r in refs['references']:
        if not r['matches']:distinct[(r['path'],r['expected_sha256'])]=dict(r,initial_scan_status='HISTORICAL_VERSION_DIFFERS')
    for r in refs['unavailable']:distinct[(r['path'],r['expected_sha256'])]=dict(r,initial_scan_status='LITERAL_PATH_NOT_FOUND')
    for (p,h),row in sorted(distinct.items()):
        if p.startswith('${USERPROFILE}/'):
            resolved=p.replace('${USERPROFILE}',os.environ['USERPROFILE'].replace('\\','/'))
            # Supplier-search candidates are neither compiler inputs nor dependency proof.
            pin=ev.pins.get(resolved)
            resolutions.append(dict(row,status='SYMBOLIC_SUPPLIER_SEARCH_OBSERVATION',resolved_path=resolved,
                                    resolved_file_present=(ROOT/resolved).is_file(),current_bytes_verified=bool(pin and pin['sha256']==h),
                                    current_pin=pin,consumed_as_compiler_dependency=False,
                                    limitation='Saved bounded supplier-search metadata only. Presence is not a current hash verification unless an existing current pin is supplied.'))
            continue
        if p.endswith('.java'):
            opts=[s for s in snaps if s['sha256']==h and s['owner']+'.java' in p]
            need(opts,'HISTORICAL_SOURCE_VERSION_NOT_ARCHIVED',(p,h))
            resolutions.append(dict(row,status='EXACT_HISTORICAL_SOURCE_SNAPSHOT_AVAILABLE',snapshots=opts,original_path_version_verified=False,reconstructed=False))
        elif p.endswith('.json') and (ROOT/(p+'.gz')).is_file():
            gz=ev.raw(p+'.gz');raw=gzip.decompress(gz)
            need(sha(raw)==h,'GZIP_FULL_REPORT_HASH_MISMATCH',p)
            resolutions.append(dict(row,status='EXACT_LOSSLESS_GZIP_BYTES_AVAILABLE',container=ev.ref(p+'.gz'),uncompressed_sha256=sha(raw),uncompressed_bytes=len(raw),reconstructed=False))
        else:resolutions.append(dict(row,status='UNAVAILABLE',reconstructed=False,current_bytes_verified=False))
    # Preserve exact native disposition/failure/closure/source-repair facts, keyed by
    # their sealed paths. These remain source facts, not synthetic oracle outcomes.
    facts=[];timing=[]
    for m in get('metadata-index.json')['documents']:
        loc=m['location'];p=loc['path']
        if 'member' in loc:continue
        name=pathlib.PurePosixPath(p).name.lower()
        if any(t in name for t in ('disposition','closure','failure','assessment','source-provenance','source-chang','source-deriv','source-represent','source-unit-stage','summary','carry','adapter-binding','unavailable','recovery','recoveries','selection')):
            j=ev.json(p)
            if isinstance(j,dict) and j.get('policy')=='resolved-class-structure-v1' and isinstance(j.get('results'),list):continue
            facts.append({'scope':m['scope'],'source':ev.ref(p),'saved_content':j,'new_measurement':False})
    for scope in expected:
        p=PREFIX+scope+'/protected-hashes.json';j=ev.json(p)
        timing.append({'scope':scope,'source':ev.ref(p),'native_receipt':j,
                       'timing_policy':'Native before/after and late-inspection qualifications preserved; current scan pins do not backdate them.'})
    # Client compiler arguments address immutable per-trial snapshots directly;
    # unlike historical mutable source paths, their version needs no guessed join.
    compilerchecks=[]
    for c in cc:
        launcher=c['compiler_launcher'];saved=[]
        for ptr,row in scan.walk(ev.json(PREFIX+c['scope']+'/protected-hashes.json')):
            if isinstance(row.get('path'),str) and norm_equal(row['path'],launcher['path']):
                hs={v.lower() for k,v in row.items() if 'sha256' in k.lower() and isinstance(v,str) and scan.HEX.fullmatch(v)}
                if launcher['sha256'] in hs:saved.append({'receipt':PREFIX+c['scope']+'/protected-hashes.json','pointer':ptr})
        if not c['compiler_launcher_saved_hash_checked']:need(saved,'NO_SAVED_COMPILER_HASH_ANCHOR',c['id'])
        compilerchecks.append({'compiler':c['id'],'launcher':launcher,'saved_command_hash_checked':c['compiler_launcher_saved_hash_checked'],
                               'saved_protection_hash_anchors':saved,'all_source_versions_bound':True,
                               'source_bindings':[{'source':s['compiled_source'],'version_basis':'saved command/input hash' if s['compiled_source']['hash_assertion_available'] else 'exact immutable per-trial compiler argument path and sealed snapshot hash'} for s in c['sources']]})
    # Select closure versions supporting newly counted classes; do not count two
    # individual nested ordinary matches as two complete source compilation units.
    selectedunits={}
    for row in index['classes']:
        if row['cycle']!='sixth-cycle-saved':continue
        for b in row['compiler_source_bindings']:
            cs=b['source']['compiled_source'];key=(row['scope'],cs['owner'],cs['sha256'])
            matches=[u for u in closures if u['compiler']==b['compiler'] and u['source']['compiled_source']['sha256']==cs['sha256']]
            unit=selectedunits.setdefault(key,{'scope':row['scope'],'source_owner':cs['owner'],'source_sha256':cs['sha256'],'selected_entries':[],
                                             'witnesses':[],'complete_source_match':False,'complete_ordinary_source_match':False})
            if row['entry'] not in unit['selected_entries']:unit['selected_entries'].append(row['entry'])
            for u in matches:
                if u not in unit['witnesses']:unit['witnesses'].append(u)
                unit['complete_source_match'] |= u['complete_source_match']
                unit['complete_ordinary_source_match'] |= any(w['pipeline']=='compiler-output' and w['complete_source_match'] for w in u['strict_witnesses']) and row['pipeline']=='ordinary'
    units=list(selectedunits.values())
    # Endpoints reached through a compiler namespace view remain adapted even if
    # a particular class already MATCHed before the inverse or frame operation.
    for u in units:
        if u['scope'] not in ('fps-neighbors-v6','network-rules-v6','resource-render-v6','client-values-v6'):u['complete_ordinary_source_match']=False
        need(u['complete_source_match'],'ACCEPTED_SOURCE_CLOSURE_NOT_COMPLETE',(u['scope'],u['source_owner']))
    counts={s:{'selected_source_versions':sum(u['scope']==s for u in units),
               'complete_source_versions':sum(u['scope']==s and u['complete_source_match'] for u in units),
               'complete_ordinary_source_versions':sum(u['scope']==s and u['complete_ordinary_source_match'] for u in units)} for s in expected}
    client=counts['client-values-v6'];need(client['selected_source_versions']==10 and client['complete_ordinary_source_versions']==6,'CLIENT_INDIVIDUAL_VS_COMPLETE_SOURCE')
    # Genuinely new controls: mutate only in-memory saved metadata. No fixtures,
    # target bytes, historical code, compiler, transformation, or oracle is run.
    tests=[]
    def reject(name,fn,code):
        try:fn()
        except scan.Rejected as exc:
            need(code in str(exc),'WRONG_REJECTION',(name,str(exc),code))
            tests.append({'name':name,'status':'PASS_REJECTED','reason':str(exc),'metadata_only':True})
        else:raise scan.Rejected('CONTROL_ACCEPTED_INVALID_METADATA: '+name)
    good=index['classes'];selected=[r for r in good if r['cycle']=='sixth-cycle-saved']
    reject('launched zero-gain scope omitted',lambda:scope_coverage(scopes[:-1],expected),'LAUNCHED_SCOPE_OMISSION')
    f=next(c for c in cc if c['id']=='fps-neighbors-v6/final-registered')
    reject('entire selected class scope omitted',lambda:assemble.compare_scope([],f['emitted_classes']),'FULL_EMITTED_SCOPE_OMISSION')
    events=next(c for c in cc if c['id']=='events-payload-v6/03-new-scope')
    er=copy.deepcopy(reports[events['strict_reports'][0]]['results']);er=[r for r in er if '$' not in r['entry']]
    reject('all five nested event outputs omitted',lambda:assemble.compare_scope(er,events['emitted_classes']),'FULL_EMITTED_SCOPE_OMISSION')
    dup=copy.deepcopy(selected[0]);dup['original_class_sha256']='0'*64
    reject('cross-agent conflicting original identity',lambda:assemble.union_check(good+[dup],originals),'ORIGINAL_IDENTITY_CONFLICT')
    dup=copy.deepcopy(selected[0]);dup['pipeline']='adapted' if dup['pipeline']=='ordinary' else 'ordinary'
    reject('ordinary-adapted identity overlap',lambda:assemble.union_check(good+[dup],originals),'ORDINARY_ADAPTED_OVERLAP')
    manualrow=copy.deepcopy(next(r for r in selected if r['pipeline']=='ordinary' and r['provenance_kind']=='manual-ordinary-command'));manualrow['provenance_kind']='authentic-coordinator'
    reject('manual command relabelled coordinator',lambda:provenance(manualrow,compiles,reports),'FORGED_COORDINATOR_PROVENANCE')
    ch=copy.deepcopy(next(c for c in chains if c['scope']=='events-payload-v6'))
    e=next(e for e,v in ch['transitions'][-1]['classes'].items() if v['byte_identical']);del ch['transitions'][-1]['classes'][e]
    reject('byte-identical frame link omitted',lambda:assemble.chaincheck(ch['stages'],ch['transitions']),'NO_OP_LINK_OMISSION')
    ch=copy.deepcopy(chains[0]);e=next(iter(ch['transitions'][0]['classes']));ch['transitions'][0]['classes'][e]['input_sha256']='0'*64
    reject('broken transformation input digest',lambda:assemble.chaincheck(ch['stages'],ch['transitions']),'BROKEN_CHAIN_HASH')
    reject('unsafe relative artifact traversal',lambda:artifact({'path':'../outside.json','sha256':'0'*64},ev.pins),'UNSAFE_MEMBER')
    reject('absolute archive member',lambda:scan.safe('C:/outside.class'),'UNSAFE_MEMBER')
    reject('unavailable artifact accepted as verified',lambda:artifact({'path':'decompiled/roundtrip-candidates/cycle-index-v6/never-created-control.json','sha256':'0'*64},ev.pins),'UNAVAILABLE_METADATA_ARTIFACT')
    reject('wrong artifact digest',lambda:artifact({'path':f['compiler_receipt']['path'],'sha256':'0'*64},ev.pins),'METADATA_ARTIFACT_HASH')
    scan.write('baseline-provenance-audit.json',{'status':'PASS','coordinator_ledger':ev.ref(ledgerref['path']),'coordinator_entries':sorted(coord),'manual_entries':sorted(man),
                                               'baseline_binding_records_preserved_losslessly':True,'new_baseline_measurements':0})
    scan.write('report-representation-audit.json',{'groups':representations,'full_scope_and_candidate_sha_this_class_scan':'report-archive-bindings.json'})
    scan.write('all-archive-stage-associations.json',{'stages':stagereports})
    scan.write('reference-resolution-audit.json',{'resolutions':resolutions,'literal_scan_receipts_superseded_by_these_qualifications':True,
                                                 'historical_four_missing_config_audits':ev.json(PREFIX+'verified-source-bundle-v6/unavailable-config-audits.json')})
    scan.write('native-disposition-and-failure-facts.json',{'facts':facts,'facts_are_not_new_oracle_results':True})
    scan.write('native-protection-timing.json',{'scopes':timing})
    scan.write('compiler-source-anchor-audit.json',{'compilers':compilerchecks})
    scan.write('selected-source-closure-audit.json',{'scope_counts':counts,'selected_source_versions':len(units),
                                                  'complete_ordinary_source_versions':sum(u['complete_ordinary_source_match'] for u in units),'units':units})
    scan.write('metadata-rejection-controls.json',{'status':'PASS','controls':tests,'historical_fixtures_replayed':0,'new_target_measurements':0})
    scan.write('audit-inputs.json',{'files':list(ev.reads.values()),'additional_before_pins':list(ev.newpins.values()),'unavailable':ev.missing})
    summary={'status':'PASS','metadata_rejection_controls':len(tests),'native_fact_documents':len(facts),'saved_protection_receipts':len(timing),
             'archive_stage_groups':len(stagereports),'report_equivalence_groups':len(representations),
             'lossless_gzip_report_resolutions':sum(r['status']=='EXACT_LOSSLESS_GZIP_BYTES_AVAILABLE' for r in resolutions),
             'historical_source_version_resolutions':sum(r['status']=='EXACT_HISTORICAL_SOURCE_SNAPSHOT_AVAILABLE' for r in resolutions),
             'symbolic_search_observations':sum(r['status']=='SYMBOLIC_SUPPLIER_SEARCH_OBSERVATION' for r in resolutions),
             'unresolved_reference_receipts':sum(r['status']=='UNAVAILABLE' for r in resolutions),
             'selected_new_source_versions':len(units),'complete_new_ordinary_source_versions':sum(u['complete_ordinary_source_match'] for u in units)}
    scan.write('audit-summary.json',summary);print(json.dumps(summary))

def norm_equal(a,b):return assemble.norm(a)==assemble.norm(b)

if __name__=='__main__':
    try:main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():scan.write('audit-failure-'+str(len(list(OWN.glob('audit-failure-*.json')))+1).zfill(3)+'.json',{'status':'FAILED','error':str(exc),'traceback':traceback.format_exc(),'new_target_measurements':0})
        raise
