"""New metadata checks and lossless saved-report bindings; no process launch."""
import copy, gzip, io, json, pathlib, sys, zipfile
from collections import Counter, defaultdict
from saved_index import (ROOT, OWN, PREFIX, PINS, JAR, OLD_LEDGER, ORDINARY,
    Registry, Rejected, need, loads, sha, write, check_report, projection,
    bind_owners, saved_conflicts, gain_union, original_map, norm, audit_rows)

def fingerprint(j):
    if not isinstance(j,dict) or j.get('tool')!='RecoveredClassVerifier' or not isinstance(j.get('results'),list):return None
    fields=['tool','policy','original_jar_sha256','selected','matched','mismatched','unresolved','original_missing','selected_scope_matches','errors']
    d={k:j.get(k) for k in fields};d['results']=sorted(j['results'],key=lambda r:r['entry'])
    return sha(json.dumps(d,sort_keys=True,separators=(',',':')).encode())

def preserved_reports(r,index):
    wanted={fingerprint(r.json(s['strict_report']['path'])[0]) for p in index['scopes'] for s in p['stages'] if s['strict_report']}
    found=defaultdict(list)
    for p in r.expected:
        if not p.startswith(PREFIX) or '/adapted-ledger-v5/' in p or '/fixtures/' in p or '/fixtures-' in p:continue
        candidates=[]
        if p.endswith('.json'):
            b,ref=r.data(p);candidates=[(b,ref)]
        elif p.endswith('.json.gz'):
            b,ref=r.data({'path':p,'gzip':True});candidates=[(b,ref)]
        elif p.endswith('.zip') and any(t in p for t in ['strict-reports','full-reports','class-and-full-report-proof']):
            b,_=r.file(p)
            with zipfile.ZipFile(io.BytesIO(b)) as z:
                for name in z.namelist():
                    if name.endswith('.json'):
                        raw,ref=r.data({'path':p,'member':name});candidates.append((raw,ref))
        for b,ref in candidates:
            j=loads(b);fp=fingerprint(j)
            if fp in wanted:
                found[fp].append({'representation':ref,'exact_uncompressed_sha256':sha(b),'contains_original_only_list':isinstance(j.get('original_only'),list),'contains_every_selected_result':True})
    out=[]
    for p in index['scopes']:
        for s in p['stages']:
            if not s['strict_report']:continue
            j,_=r.json(s['strict_report']['path']);rows=found[fingerprint(j)];need(rows,'MISSING_EXACT_SELECTED_REPORT',p['id'])
            declared=j.get('full_report',j.get('fullReport'))
            if isinstance(declared,dict) and declared.get('sha256'):
                need(any(v['exact_uncompressed_sha256']==declared['sha256'] for v in rows),'DECLARED_FULL_REPORT_NOT_PRESERVED',s['strict_report']['path'])
            out.append({'scope':p['id'],'stage':s['name'],'selected_report':s['strict_report'],'saved_full_report_declaration':declared,'representations':rows,'status_counts':dict(Counter(q['status'] for q in s['selected_results'])),'no_new_measurement':True})
    return out

def raw_scope_checks(r,index):
    out=[]
    def check_rows(rows,cs):
        bound={}
        for q in rows:
            if 'entry' in q:e=q['entry']
            else:
                path=norm(q['path']);es=[e for e in cs if path.endswith('/'+e)];need(len(es)==1,'UNBOUND_SAVED_EMISSION',path);e=es[0]
            need(e not in bound,'DUPLICATE_SAVED_EMISSION',e);bound[e]=q['sha256']
        need(bound=={e:v['sha256'] for e,v in cs.items()},'SAVED_EMITTED_HASH_SET_CONFLICT')
    for scope in index['scopes']:
        id=scope['id'];group=scope['group'];cs=scope['stages'][0]['classes'];extra=[]
        if group=='lifecycle-v5':
            f=PREFIX+group+'/evidence/emitted-source-closure.json';j,ref=r.json(f);check_rows(j['emitted'],cs);extra.append(ref)
        elif group=='hud-editor-v5':
            f=PREFIX+id.split('/')[0]+'/evidence/'+id.split('/')[1]+'/compiler-summary.json';j,ref=r.json(f);check_rows(j['allEmitted'],cs);extra.append(ref)
        elif group=='events-v5':
            j,ref=r.json(PREFIX+group+'/evidence/class-archive-inventory.json');row=next(q for q in j if q['stage']==id.split('/')[1]);need(row['emitted']==len(cs) and row['archiveSha256']==scope['stages'][0]['archive']['sha256'],'SAVED_EMITTED_COUNT_CONFLICT');extra.append(ref)
            if '/04-' in id:need('-XDdeduplicateLambdas=false' in scope['compilation']['recorded_command']['arguments'],'MISSING_GENUINE_DEDUP_COMPILER_FLAG')
        elif group=='events-dependency-v5':
            j,ref=r.json(PREFIX+group+'/evidence/01-compilation.json');need(j['emitted']==len(cs)==4,'SAVED_EMITTED_COUNT_CONFLICT');extra.append(ref)
        elif group=='coordinates-v5':
            j,ref=r.json(PREFIX+group+'/evidence/trial-02-biome/result.json');need(j['emitted']==len(cs)==3,'SAVED_EMITTED_COUNT_CONFLICT');extra.append(ref)
        elif group=='render-input-v5' and id.endswith('/composite'):
            j,ref=r.json(PREFIX+group+'/evidence/build-output-manifest.json');check_rows([q for q in j if '/composite-trial-01/classes/' in q['path'] and q['path'].endswith('.class')],cs);extra.append(ref)
        out.append({'scope':id,'raw_archive':scope['stages'][0]['archive'],'raw_class_count':len(cs),'this_class_and_class_hashes_checked':True,'compiler_source_argument_binding_checked':scope['compilation'].get('source_argument_set_checked',False),'saved_emission_records':extra,'carry_scope':scope['carry'],'source_snapshot_limitation':scope['source_snapshot_limitation']})
    return out

def compile_failures(r):
    out=[]
    for trial in ['trial-01-biome','trial-03-generic']:
        stem=PREFIX+'coordinates-v5/evidence/'+trial+'/';j,ref=r.json(stem+'result.json');need(j['compileExit']==1 and j['emitted']==0 and j['stages']==[],'FAILED_COMPILE_UPGRADE_ATTEMPT')
        source=r.source(j['source']['path'],j['source']['sha256'])
        out.append({'scope':'coordinates-v5/'+trial,'saved_result':ref,'source':source,'saved_compiler_exit':j['compileExit'],'emitted':0,'strict_observations':[],'command':r.ref(stem+'source-compile-command.json'),'process_result':r.ref(stem+'source-compile-result.json'),'new_proof':False})
    j,ref=r.json(PREFIX+'events-v5/evidence/02-registration-interface-compile-result.json');need(j['exitCode']==1,'FAILED_COMPILE_UPGRADE_ATTEMPT')
    a,aref=r.json(PREFIX+'events-v5/evidence/class-archive-inventory.json');row=next(q for q in a if q['stage']=='02-registration-interface');need(row['emitted']==row['archived']==0,'FAILED_COMPILE_UPGRADE_ATTEMPT')
    out.append({'scope':'events-v5/02-registration-interface','saved_result':ref,'saved_compiler_exit':1,'emitted':0,'strict_observations':[],'command':r.ref(PREFIX+'events-v5/evidence/02-registration-interface-compile-command.json'),'emission_inventory':aref,'new_proof':False,'saved_reason':row['reason']})
    return out

def metadata_controls(r,index):
    checks=[]
    def positive(name,fn):fn();checks.append({'name':name,'outcome':'PASS','expected':'accept real saved metadata'})
    def negative(name,code,fn):
        try:fn()
        except Rejected as e:
            need(str(e).split(' ')[0]==code,'WRONG_NEGATIVE_REJECTION',{'name':name,'actual':str(e),'expected':code});checks.append({'name':name,'outcome':'PASS','expected_rejection':code,'actual_rejection':str(e)[:350]});return
        raise Rejected('NEGATIVE_CONTROL_ACCEPTED '+name)
    sw=next(s for s in index['scopes'] if s['id']=='hud-switch-field-v5');st=sw['stages'][-1];j,_=r.json(st['strict_report']['path']);cs=st['classes'];originals,total=original_map(r,set(cs))
    positive('all-five-layout-results-agree-with-archive',lambda:check_report(j,cs,originals,total))
    v=copy.deepcopy(j);v['results']=v['results'][:-1]
    negative('missing-nested-result','INCOMPLETE_SELECTED_REPORT',lambda:check_report(v,cs,originals,total))
    v2=copy.deepcopy(j);v2['results'][0]['recompiled_sha256']='0'*64
    negative('mutated-candidate-hash','CANDIDATE_REPORT_HASH_CONFLICT',lambda:check_report(v2,cs,originals,total))
    v3=copy.deepcopy(j);v3['results'][0]['original_sha256']='0'*64
    negative('forged-original-hash','ORIGINAL_CLASS_HASH_CONFLICT',lambda:check_report(v3,cs,originals,total))
    v4=copy.deepcopy(j);v4['policy']='forged-policy'
    negative('forged-strict-policy','STRICT_POLICY_MISMATCH',lambda:check_report(v4,cs,originals,total))
    v5=copy.deepcopy(j);v5['matched']=4
    negative('self-asserted-counter','STRICT_COUNTER_CONFLICT',lambda:check_report(v5,cs,originals,total))
    first=copy.deepcopy(index['cycle_selected_observations'][0]);second=copy.deepcopy(first);second['status']='MISMATCH'
    negative('contradictory-identical-candidate','CONFLICTING_IDENTICAL_CANDIDATE_STATUS',lambda:saved_conflicts([first,second]))
    coord=next(s for s in index['scopes'] if s['id']=='coordinates-v5');a=coord['stages'][0]['classes'];b=coord['stages'][1]['classes'];links=coord['stages'][1]['transformation']['links']
    positive('real-biome-type-alias-bijection',lambda:projection(a,b,links))
    negative('missing-changed-alias-link','MISSING_CHANGED_CHAIN_LINK',lambda:projection(a,b,[]))
    bad=copy.deepcopy(links);bad[0]['output_sha256']='0'*64
    negative('mutated-chain-output','CHAIN_HASH_CONFLICT',lambda:projection(a,b,bad))
    negative('unbound-source-owner','MISSING_OR_AMBIGUOUS_SOURCE_OWNER',lambda:bind_owners(cs,[]))
    negative('forged-authorized-file-pin','REFERENCED_HASH_CONFLICT',lambda:r.file(st['strict_report']['path'],'0'*64))
    negative('new-unreviewed-evidence-file','UNBOUND_FILE',lambda:r.file(PREFIX+'adapted-cycle-index-v5/not-authorized.json'))
    positive('ordinary-and-historical-identities-never-new',lambda:need(gain_union([first['entry']],[],[first])==[] and gain_union([],[first['entry']],[first])==[],'NONPROMOTION_FAILED'))
    hud=next(s for s in index['scopes'] if s['id']=='hud-editor-v5/trial-02')
    positive('three-individual-layout-matches-are-not-complete-source',lambda:need(not hud['source_units'][0]['fully_matching_saved_emitted_closure'] and sw['source_units'][0]['fully_matching_saved_emitted_closure'],'FALSE_SOURCE_UNIT_PROMOTION'))
    positive('events-dependency-three-failing-stages-remain-failing',lambda:need(all(Counter(q['status'] for q in s['selected_results'])=={'MISMATCH':1,'UNRESOLVED':3} for s in next(p for p in index['scopes'] if p['id']=='events-dependency-v5')['stages']),'FAILED_DEPENDENCY_UPGRADED'))
    cfg=next(s for s in index['scopes'] if s['id']=='config-v5/final-subset');tr=cfg['stages'][1]['transformation']
    cj,_=r.json(tr['audit']['path']);cj['_artifacts']=r.json(tr['archive_projection']['path'])[0]
    bad_summary=copy.deepcopy(cj);bad_summary['auditSha256']='0'*64
    negative('config-conflicting-missing-audit-reference','NAMESPACE_AUDIT_REFERENCE_CONFLICT',lambda:audit_rows(bad_summary,'namespace-summary',cfg['stages'][0]['classes'],cfg['stages'][1]['classes']))
    bad_artifacts=copy.deepcopy(cj);bad_artifacts['_artifacts']['files']=[q for q in bad_artifacts['_artifacts']['files'] if q['entry']!='classes/'+next(iter(cfg['stages'][1]['classes']))]
    negative('config-incomplete-sealed-output-projection','NAMESPACE_ARTIFACT_SCOPE_CONFLICT',lambda:audit_rows(bad_artifacts,'namespace-summary',cfg['stages'][0]['classes'],cfg['stages'][1]['classes']))
    return {'schema':'adapted-cycle-index-v5-new-metadata-controls','passed':len(checks),'failed':0,'checks':checks,'old_fixture_suites_replayed':False,'class_compilation_or_oracle_calls':0}

def main():
    r=Registry();index=loads((OWN/'adapted-class-index.json').read_bytes());r.verify_before()
    bindings=preserved_reports(r,index);raw=raw_scope_checks(r,index);fail=compile_failures(r);controls=metadata_controls(r,index)
    # Exact copies remove the only build-output dependency introduced by this
    # supplemental index. They do not impersonate a new ordinary report.
    for source,target in [(ORDINARY,'ordinary-exclusion-ledger.json'),(OLD_LEDGER,'baseline-ledger-carry.json')]:
        b,ref=r.file(source)
        need(not (OWN/'inventory.json').exists(),'SEALED_OUTPUT_IMMUTABLE')
        with (OWN/target).open('wb' if '--refresh' in sys.argv else 'xb') as f:f.write(b)
    units=[{'scope':s['id'],**u} for s in index['scopes'] for u in s['source_units']]
    complete=[u for u in units if u['contributes_to_cycle_selection'] and u['fully_matching_saved_emitted_closure']]
    write('report-bindings.json',{'schema':'adapted-cycle-index-v5-lossless-report-bindings','stages':bindings,'disclosure':'Exact selected results are verified; original-only arrays are ancillary and linked where preserved. Original 40-fact limits and long-value truncation remain.'})
    write('raw-compiler-scopes.json',{'schema':'adapted-cycle-index-v5-complete-raw-scopes','scopes':raw,'zero-output_failed_compilations':fail})
    write('source-closures.json',{'schema':'adapted-cycle-index-v5-source-closures','complete_current_source_units':len(complete),'complete_current_units':complete,'all_unit_observations':units,'definition':'All original outer/nested identities plus every physical compiler output must be selected and MATCH, with a saved successful compiler exit; this does not establish Java semantics or runtime equivalence.'})
    write('metadata-checks.json',controls)
    inventories=[]
    sealed=loads((OWN/'sealed-inputs.json').read_bytes())
    for s in sealed['scopes']:
        refs=[r.expected[p] for p in s['files']]
        inventories.append({'scope':s['scope'],'terminal_inventory':r.ref(s['inventory']['path']),'all_artifacts_sha_checked':True,'artifacts':refs})
    write('supporting-evidence.json',{'schema':'adapted-cycle-index-v5-all-sealed-input-artifacts','workstreams':inventories,'qualification':'This catalog preserves the complete terminal-inventory closure. Fixture artifacts are historical files only; no test suite is replayed. Pins bind reviewed bytes under the coordinator review decision; they are not digital signatures.'})
    write('supplemental-consumed-evidence.json',{'schema':'adapted-cycle-index-v5-supplemental-consumed','files':sorted(r.used.values(),key=lambda q:q['path']),'extra_hash_checked_inputs':sorted(r.extra.values(),key=lambda q:q['path'])})
    print(json.dumps({'metadata_controls':controls['passed'],'bound_stage_reports':len(bindings),'complete_current_source_units':len(complete),'raw_scopes':len(raw),'zero_output_failed_compilations':len(fail)},indent=2))
if __name__=='__main__':main()
