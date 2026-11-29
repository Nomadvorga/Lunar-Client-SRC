"""Read saved proof only. No target compiler, transformer, oracle or target replay."""
import copy
import gzip
import hashlib
import io
import json
from pathlib import Path
import zipfile
from work import ROOT, HERE, EVIDENCE, sha, save, rel

def require(ok, message):
    if not ok:
        raise ValueError(message)

def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8'))

def digest(data):
    return hashlib.sha256(data).hexdigest()

def class_zip(data):
    with zipfile.ZipFile(io.BytesIO(data)) as archive:
        names=archive.namelist()
        require(len(names)==len(set(names)),'duplicate ZIP entry')
        for n in names:
            require(n.endswith('.class') and not n.startswith('/') and '\\' not in n and ':' not in n
                    and all(p not in ['', '.', '..'] for p in n.split('/')),'unsafe class ZIP entry')
        return {n:digest(archive.read(n)) for n in names}

def matching_set(actual, expected):
    require(set(actual)==set(expected),'complete emitted class set mismatch')

def validate_counts(data):
    counts={s:sum(r['status']==s for r in data['results']) for s in ['MATCH','MISMATCH','UNRESOLVED','ORIGINAL_MISSING']}
    require(data['selected']==len(data['results']),'selected result count drift')
    for key,status in [('matched','MATCH'),('mismatched','MISMATCH'),('unresolved','UNRESOLVED'),('original_missing','ORIGINAL_MISSING')]:
        require(data[key]==counts[status],'status count drift')
    require(data['selected_scope_matches']==(data['matched']==data['selected'] and not data['errors']),'scope pass drift')

def new_only(entries, ordinary, adapted):
    require(not set(entries)&(set(ordinary)|set(adapted)),'old/dependency identity counted as new')

def check():
    before=load(EVIDENCE/'protected-before.json')
    for key,row in before.items():
        require(sha(ROOT/key)==row['sha256'] and (ROOT/key).stat().st_size==row['bytes'],'protected input drift '+key)
    require(before['lunar-original.jar']['sha256']=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','original pin mismatch')
    require(before['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']['sha256']=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','oracle pin mismatch')
    ordinary=load(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json')['ordinary_entries']
    adapted=load(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')['cumulative_adapted_entries']
    gains=load(EVIDENCE/'new-identities.json')
    accepted=gains['new_union_entries']
    new_only(accepted,ordinary,adapted)
    require(len(accepted)==7 and len(gains['new_ordinary_entries'])==2 and len(gains['new_adapted_entries'])==5,'gain drift')
    require(set(gains['new_ordinary_entries']).isdisjoint(gains['new_adapted_entries']),'ordinary/adapted double count')
    require(set(accepted)==set(gains['new_ordinary_entries'])|set(gains['new_adapted_entries']),'gain union mismatch')
    units=load(EVIDENCE/'source-unit-closures.json')
    require(len(units)==6 and sum(len(u['emitted_entries']) for u in units)==7,'source closure count drift')
    for u in units:
        require(sha(ROOT/u['source'])==u['source_sha256'],'accepted source drift')
        require(u['complete_final_source_unit'] and not u['dependency_closure_or_runtime_proven'],'source closure overclaim')
        require(u['complete_ordinary_source_unit']==set(u['emitted_entries']).issubset(gains['new_ordinary_entries']),'ordinary source closure overclaim')
    archive_maps={}
    for p in sorted(EVIDENCE.glob('*-classes.zip')):
        classes=class_zip(p.read_bytes())
        index=load(p.with_suffix('.json'))
        require(sha(p)==index['sha256'],'class archive digest mismatch')
        require(classes=={r['entry']:r['sha256'] for r in index['entries']},'class archive index mismatch')
        if p.name=='trial-01-raw-classes.zip':
            require(not classes,'failed compiler unexpectedly emitted classes')
        else:
            matching_set(classes,accepted)
        archive_maps[p.name.removesuffix('-classes.zip')]=classes
    require(len(archive_maps)==9,'unretained compiler/stage archive')
    results=[]
    reports=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as original:
        original_hashes={n:digest(original.read(n)) for n in accepted}
    for p in sorted(EVIDENCE.glob('*-full-report.json.gz')):
        raw=gzip.decompress(p.read_bytes())
        data=json.loads(raw)
        validate_counts(data)
        scope=p.name.removesuffix('-full-report.json.gz')
        stage=scope.removesuffix('-strict')
        matching_set([r['entry'] for r in data['results']],accepted)
        require(data['original_jar_sha256']==before['lunar-original.jar']['sha256'],'report original mismatch')
        for r in data['results']:
            require(r['recompiled_sha256']==archive_maps[stage][r['entry']],'report candidate/archive mismatch')
            require(r['original_sha256']==original_hashes[r['entry']],'report original class mismatch')
        view=load(EVIDENCE/'report-views'/(scope+'.json'))
        require(view['original_only_count']==data['original_only_count'] and view['results']==data['results'],'bounded view drift')
        require(view['original_only_omitted_navigation']['uncompressed_sha256']==digest(raw),'full report projection drift')
        reports.append({'scope':scope,'matched':data['matched'],'mismatched':data['mismatched']})
        results.extend({'scope':scope,**r} for r in data['results'])
    require(len(reports)==8 and len(results)==56,'incomplete comparison history')
    require(results==load(EVIDENCE/'all-selected-observations.json'),'selected observation history drift')
    failures=[r for r in results if r['status']!='MATCH']
    require(len(failures)==25 and failures==load(EVIDENCE/'all-failed-selected-observations.json'),'failed observations omitted')
    for trial in ['trial-02','trial-03']:
        binding=load(EVIDENCE/(trial+'-adapter-binding.json'))
        for row in binding['tools']+binding['tool_dependencies']+binding['specs']:
            require(sha(ROOT/row['path'])==row['sha256'],'adapter stage pin drift')
        require(sha(ROOT/binding['source_compilation_receipt'])==binding['source_compilation_receipt_sha256'],'compiler-stage binding drift')
        for stage in binding['all_emitted_classes_each_stage']:
            alias='raw' if stage['stage']=='classes' else stage['stage']
            matching_set([n+'.class' for n in stage['classes']],accepted)
            require({n+'.class':h for n,h in stage['classes'].items()}==archive_maps[trial+'-'+alias],'adapter archive endpoint drift')
        names=load(EVIDENCE/(trial+'-method-name-audit.json'))
        fields=load(EVIDENCE/(trial+'-captured-field-audit.json'))
        frames=load(EVIDENCE/(trial+'-prune-audit.json'))
        require(names['mappingCount']==2 and names['selected']==7 and names['originalReadByTransformer'] is False,'name adaptation scope drift')
        require(fields['selected']==7 and len(fields['rules'])==1 and fields['originalReadByTransformer'] is False,'capture scope drift')
        require(len(frames['classes'])==7 and frames['original_code_or_frames_consulted'] is False,'frame scope drift')
        require(all(c['only_stackmap_attribute_bytes_and_lengths_changed'] for c in frames['classes']),'non-frame mutation during pruning')
        require(all(c['normalizedForwardIdentity'] and c['normalizedInverseIdentity'] for c in fields['classes']),'capture identity gate absent')
    commands=[]
    for p in sorted((EVIDENCE/'commands').glob('*.json')):
        row=load(p)
        require(sha(Path(row['command'][0]))==row['executable_sha256'],'command executable drift')
        require(not row['target_classes_loaded_or_executed'],'target execution claim')
        commands.append({'receipt':rel(p),'sha256':sha(p),'command':row['command'],'exit':row['exit']})
    javac=[c for c in commands if Path(c['command'][0]).name=='javac.exe']
    require(len(javac)==3 and [c['exit'] for c in javac]==[1,0,0],'target compiler budget/history drift')
    for trial in ['trial-01','trial-02','trial-03']:
        inputs=load(EVIDENCE/(trial+'-inputs.json'))
        receipt=load(EVIDENCE/'commands'/(trial+'-javac.json'))
        require(inputs['compiler_command']==receipt['command'],'compiler command mismatch')
        for row in inputs['sources']+inputs['classpath']:
            require(sha(ROOT/row['path'])==row['sha256'],'compiler input pin drift')
        require('-proc:none' in receipt['command'] and '-implicit:none' in receipt['command'],'unsafe compiler processing')
    save(EVIDENCE/'invocation-inventory.json',{'target_compiler_experiments':3,'additional_final_subset_compilations':0,
      'final_passing_complete_scope':'trial-03-pruned-strict','strict_comparisons':8,'adapter_invocations':6,
      'no_historical_replay':True,'receipts':commands,
      'other_session_operations':[
        {'operation':'initial inert inspection','exit':1,'receipt':rel(EVIDENCE/'inspection-failure-01.json')},
        {'operation':'corrected inert inspection','exit':0,'output':rel(EVIDENCE/'original-selected-bytecode.json')},
        {'operation':'broad user-directory Guava filename discovery','outcome':'30-second timeout; no output/write; not used as supplier evidence'}]})
    controls=[]
    def rejection(name,fn):
        try:
            fn()
        except (ValueError,AssertionError):
            controls.append({'name':name,'rejected':True})
        else:
            raise ValueError('Negative control accepted: '+name)
    rejection('old identity promoted as new',lambda:new_only(accepted+[ordinary[0]],ordinary,adapted))
    rejection('anonymous sibling omitted',lambda:matching_set(accepted[:-1],accepted))
    bad=copy.deepcopy(data)
    bad['matched']+=1
    rejection('inflated strict match count',lambda:validate_counts(bad))
    def wrong_hash():
        require(archive_maps['trial-03-pruned'][accepted[0]]=='0'*64,'wrong candidate hash')
    rejection('wrong candidate bytes',wrong_hash)
    unsafe=io.BytesIO()
    with zipfile.ZipFile(unsafe,'w') as z:
        z.writestr('../escape.class',b'inert')
    rejection('unsafe ZIP path',lambda:class_zip(unsafe.getvalue()))
    rejection('compiler budget overrun',lambda:require(len(javac)+1<=3,'compiler limit'))
    rejection('wrong protected oracle pin',lambda:require(before['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']['sha256']=='0'*64,'oracle drift'))
    rejection('failed parent observations hidden',lambda:require(len(failures[:-1])==25,'failure omitted'))
    return {'status':'PASS','saved_evidence_only':True,'protected_inputs':len(before),'source_units':6,
            'selected_classes':7,'ordinary_gains':2,'adapted_gains':5,'strict_reports':8,
            'stage_class_observations':56,'nonmatch_observations':25,'class_archives':9,
            'target_compiler_experiments':3,'negative_controls':controls,
            'initial_inspection_failure_preserved':True,'no_new_target_operation':True}

def main():
    result=check()
    save(EVIDENCE/'final-validation.json',result)
    print(json.dumps(result,indent=2))

if __name__=='__main__':
    main()
