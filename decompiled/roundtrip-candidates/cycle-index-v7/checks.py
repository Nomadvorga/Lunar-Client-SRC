"""NEW metadata contract and mutation controls; no historical code or target execution."""
import json, pathlib, hashlib, copy

HERE=pathlib.Path(__file__).resolve().parent
ROOT=HERE.parents[2]
ORIGINAL='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
BASE_SHA='c584a0692c5f7619ff26c690ef1709ac473e76283178d31e3f1f95083f4cca29'
def read(p):return json.loads(pathlib.Path(p).read_text('utf-8-sig'))
def sha(v):return hashlib.sha256(json.dumps(v,sort_keys=True,separators=(',',':')).encode()).hexdigest()
def must(v,message):
    if not v:raise ValueError(message)
def safe_reference(p):
    must('\\' not in p and not any(x in p for x in ['${','%USER','<','>','*','?']),'symbolic-or-noncanonical-reference')
    must('..' not in p.split('/') and not p.startswith('/'),'unsafe-path')
    must(not p.startswith('.git/') and p not in {'.git','README.md','.gitignore','.gitattributes'},'main-mutable-pin')

def context_and_proof():
    index=read(HERE/'class-index.json');base=read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')['classes'];new=index['classes'][len(base):]
    scopes=read(HERE/'sealed-scopes.json')['scopes'];units=read(HERE/'source-unit-closures.json')['units'];graph=read(HERE/'transformation-chains.json');comp=read(HERE/'compiler-scopes.json')['scopes'];paths=read(HERE/'accepted-compiler-stage-paths.json')['classes'];reports=read(HERE/'strict-report-bindings.json')['reports'];pins=read(HERE/'inputs-before.json')['files'];compression=read(HERE/'lossless-full-report-checks.json')['gzip_report_representations']
    originals={c['entry']:c['sha256'] for c in read(HERE/'original-class-inventory.json')['classes']}
    rmap={(r['location']['path'],r['location'].get('member'),r['full_source_sha256']):r for r in reports}
    classes=[]
    for c in new:
        sr=c['strict_report'];r=rmap[sr['location']['path'],sr['location'].get('member'),sr['full_source_sha256']]
        classes.append({k:copy.deepcopy(c[k]) for k in ['entry','pipeline','provenance_kind','original_class_sha256','candidate_sha256','source','strict_result','strict_report']})
        classes[-1].update({'report_original_jar_sha256':r['metadata']['original_jar_sha256'],'report_policy':r['metadata']['policy']})
    proof={'scopes':[s['scope'] for s in scopes],'baseline':[{'entry':b['entry'],'pipeline':b['pipeline'],'full_record_sha256':sha(b)} for b in index['classes'][:len(base)]],'classes':classes,'units':copy.deepcopy(units),'stages':copy.deepcopy(graph['stages']),'edges':copy.deepcopy(graph['edges']),'compilers':copy.deepcopy(comp),'paths':copy.deepcopy(paths),'compression':copy.deepcopy(compression),'reference_pins':[{'path':p['path'],'sha256':p['before_sha256']} for p in pins]}
    ctx={'scopes':{s['scope'] for s in scopes},'baseline':{b['entry']:(b['pipeline'],sha(b)) for b in base},'new':{c['entry']:c for c in classes},'originals':originals,'reports':rmap,'source_hashes':{p['path']:p['before_sha256'] for p in pins},'compiler_exits':{tuple(x['path'] for x in c['native_command_representations']):c['saved_exit'] for c in comp},'compression':{(r['location']['path'],r['location'].get('member')):(r['compressed_sha256'],r['full_source_sha256'],r['bytes']) for r in compression},'stage_ids':{n['id'] for n in graph['stages']},'edge_ids':{(e['input'],e['output'],e['kind']) for e in graph['edges']},'path_ids':{p['entry'] for p in paths}}
    ctx['compiler_stages']={tuple(r['path'] for r in j['native_commands']):j['exact_whole_inventory_stage_matches'] for j in read(HERE/'complete-emitted-inventory-joins.json')['joins']}
    must(hashlib.sha256((ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json').read_bytes()).hexdigest()==BASE_SHA,'frozen-baseline-file-sha')
    return ctx,proof

def validate(ctx,p):
    must(len(p['scopes'])==len(ctx['scopes']) and set(p['scopes'])==ctx['scopes'],'canonical-fifteen-scope-coverage')
    must(len(p['baseline'])==len(ctx['baseline']),'baseline-loss')
    must({b['entry']:(b['pipeline'],b['full_record_sha256']) for b in p['baseline']}==ctx['baseline'],'baseline-record-reclassification-or-drift')
    rows=p['classes'];ids=[r['entry'] for r in rows];must(len(set(ids))==len(ids),'duplicate-selected-identity')
    must(set(ids)==set(ctx['new']) and not set(ids)&set(ctx['baseline']),'selected-identity-loss-or-baseline-overlap')
    byentry={r['entry']:r for r in rows}
    for r in rows:
        e=r['entry'];must(r['pipeline'] in {'ordinary','adapted'},'pipeline-partition')
        must(r['original_class_sha256']==ctx['originals'][e],'original-class-sha')
        must(r['source']['sha256']==ctx['source_hashes'].get(r['source']['path']),'source-sha')
        must(r['report_original_jar_sha256']==ORIGINAL and r['report_policy']=='resolved-class-structure-v1','main-original-policy-binding')
        s=r['strict_report'];rep=ctx['reports'].get((s['location']['path'],s['location'].get('member'),s['full_source_sha256']));must(rep is not None,'full-report-sha-or-location')
        pointer=s['result_pointer'];must(pointer.startswith('/results/'),'strict-result-pointer')
        idx=int(pointer.split('/')[-1]);must(idx<len(rep['results']) and r['strict_result']==rep['results'][idx],'strict-result-source-correspondence')
        t=r['strict_result'];must(t['entry']==e and t['status']=='MATCH' and t['original_sha256']==r['original_class_sha256'] and t['recompiled_sha256']==r['candidate_sha256'],'strict-class-sha-or-match')
        must(r['pipeline']==ctx['new'][e]['pipeline'],'native-pipeline-classification')
        if r['provenance_kind']=='authentic-coordinator':must(ctx['new'][e]['provenance_kind']=='authentic-coordinator' and ctx['new'][e]['entry']==e,'forged-coordinator-provenance')
        else:must(ctx['new'][e]['provenance_kind']==r['provenance_kind'],'native-command-provenance')
    for u in p['units']:
        expected=sorted(e for e in ctx['originals'] if e==u['owner']+'.class' or e.startswith(u['owner']+'$'))
        selected=sorted(e for e in u['accepted_entries'] if e in byentry)
        must(expected==u['original_complete_nested_anonymous_scope'],'original-nesting-closure')
        must(u['complete']==(selected==expected) and u['individual_only']==(selected!=expected),'nested-closure-omission-or-false-completeness')
        kinds={byentry[e]['pipeline'] for e in selected};must(u['unit_classification']==('mixed' if len(kinds)>1 else next(iter(kinds))),'mixed-unit-promoted-to-ordinary')
    nodes={n['id']:n for n in p['stages']};must(set(nodes)==ctx['stage_ids'],'complete-stage-node-coverage')
    must({(e['input'],e['output'],e['kind']) for e in p['edges']}==ctx['edge_ids'],'stage-transition-omission')
    for e in p['edges']:
        a={c['entry']:c['sha256'] for c in nodes[e['input']]['complete_class_inventory']};b={c['entry']:c['sha256'] for c in nodes[e['output']]['complete_class_inventory']}
        for l in e['class_links']:
            must(a.get(l['input_entry'])==l['input_sha256'] and b.get(l['output_entry'])==l['output_sha256'],'stage-endpoint-sha-or-owner')
            must(l['byte_identical']==(l['input_sha256']==l['output_sha256']),'stage-noop-qualification')
        if e['kind']=='TRANSFORMATION' and not e['failed_transform']:
            must({l['input_entry'] for l in e['class_links']}==set(a) and {l['output_entry'] for l in e['class_links']}==set(b),'omitted-stage-class-or-noop')
        if e['failed_transform']:must(e['saved_strict_scope_bindings']==[],'failed-transform-oracle-gating')
    success_stages=set()
    for c in p['compilers']:
        key=tuple(x['path'] for x in c['native_command_representations']);must(ctx['compiler_exits'].get(key)==c['saved_exit'],'saved-compiler-numeric-exit')
        emitted={(r['entry'],r['sha256']) for r in c['complete_emitted_inventory']}
        matches=[n['id'] for n in p['stages'] if n['scope']==c['scope'] and {(r['entry'],r['sha256']) for r in n['complete_class_inventory']}==emitted]
        must(matches and set(matches)&set(ctx['compiler_stages'][key]),'whole-compiler-output-scope-omission')
        if c['saved_exit']==0:success_stages.update(matches)
    must(len(p['paths'])==len(ctx['path_ids']) and {x['entry'] for x in p['paths']}==ctx['path_ids'],'accepted-path-coverage')
    for path in p['paths']:
        r=byentry[path['entry']];must(path['compiler_stage'] in success_stages,'failed-compiler-endpoint-promotion')
        must(path['candidate_sha256']==r['candidate_sha256'] and path['pipeline']==r['pipeline'],'accepted-path-candidate-or-pipeline')
        if r['pipeline']=='ordinary':must(not path['class_path'],'adapted-path-promoted-to-ordinary')
        else:must(any(t['kind']=='TRANSFORMATION' for t in path['class_path']),'adapted-path-missing-transform')
    must(len(p['compression'])==len(ctx['compression']),'gzip-representation-loss')
    for r in p['compression']:
        k=(r['location']['path'],r['location'].get('member'));must(ctx['compression'].get(k)==(r['compressed_sha256'],r['full_source_sha256'],r['bytes']),'gzip-compressed-versus-full-source-sha')
    for ref in p['reference_pins']:
        safe_reference(ref['path']);must(ref['sha256']==ctx['source_hashes'].get(ref['path']),'unavailable-or-wrong-current-pin')
    return True

def run_controls():
    ctx,proof=context_and_proof();validate(ctx,proof);controls=[]
    def test(name,change):
        mutant=copy.deepcopy(proof);change(mutant)
        try:validate(ctx,mutant)
        except (ValueError,KeyError,IndexError,StopIteration) as e:controls.append({'name':name,'expected':'REJECT','actual':'REJECT','reason':str(e),'exception_type':type(e).__name__,'metadata_only':True});return
        raise ValueError('new metadata control unexpectedly accepted: '+name)
    test('omit-one-canonical-handoff',lambda p:p['scopes'].pop())
    test('drop-frozen-baseline-identity',lambda p:p['baseline'].pop())
    test('reclassify-baseline-record',lambda p:p['baseline'][0].update(pipeline='changed'))
    test('duplicate-new-ordinary-adapted-identity',lambda p:p['classes'].append(copy.deepcopy(p['classes'][0])))
    test('alter-selected-candidate-sha',lambda p:p['classes'][0].update(candidate_sha256='0'*64))
    test('alter-main-original-class-sha',lambda p:p['classes'][0].update(original_class_sha256='0'*64))
    test('turn-saved-mismatch-into-acceptance',lambda p:p['classes'][0]['strict_result'].update(status='MISMATCH'))
    test('promote-preservation-only-report',lambda p:p['classes'][0].update(report_original_jar_sha256=''))
    test('change-strict-policy',lambda p:p['classes'][0].update(report_policy='relaxed-policy'))
    test('forge-coordinator-without-authentic-runner',lambda p:next(r for r in p['classes'] if r['provenance_kind']!='authentic-coordinator').update(provenance_kind='authentic-coordinator'))
    test('omit-emitted-nested-sibling',lambda p:next(u for u in p['units'] if u['complete'] and len(u['accepted_entries'])>1)['accepted_entries'].pop())
    test('promote-mixed-source-unit-to-ordinary',lambda p:next(u for u in p['units'] if u['unit_classification']=='mixed').update(unit_classification='ordinary'))
    test('promote-blocklist-individuals-to-complete-unit',lambda p:next(u for u in p['units'] if not u['complete']).update(complete=True,individual_only=False))
    test('change-saved-failed-compiler-numeric-exit',lambda p:next(c for c in p['compilers'] if c['saved_exit']==1).update(saved_exit=0))
    test('omit-partial-failed-compiler-output',lambda p:next(c for c in p['compilers'] if c['saved_exit']==1 and c['emitted_count']>0)['complete_emitted_inventory'].pop())
    def omit_noop(p):
        e=next(e for e in p['edges'] if e['kind']=='TRANSFORMATION' and not e['failed_transform'] and any(l['byte_identical'] for l in e['class_links']));e['class_links'].remove(next(l for l in e['class_links'] if l['byte_identical']))
    test('omit-byte-identical-stage-link',omit_noop)
    test('break-stage-output-sha',lambda p:p['edges'][0]['class_links'][0].update(output_sha256='0'*64))
    test('break-namespace-output-owner',lambda p:next(e for e in p['edges'] if any(l['input_entry']!=l['output_entry'] for l in e['class_links']))['class_links'][0].update(output_entry='invented.class'))
    test('oracle-gate-rejected-transform-output',lambda p:next(e for e in p['edges'] if e['failed_transform'])['saved_strict_scope_bindings'].append({'forged':True}))
    test('corrupt-lossless-full-report-correspondence',lambda p:p['compression'][0].update(full_source_sha256='0'*64))
    test('change-selected-source-snapshot',lambda p:p['classes'][0]['source'].update(sha256='0'*64))
    test('invent-full-report-pointer',lambda p:p['classes'][0]['strict_report'].update(result_pointer='/results/999999'))
    test('treat-symbolic-observation-as-current-pin',lambda p:p['reference_pins'].append({'path':'${USERPROFILE}/not-a-current-pin.jar','sha256':'0'*64}))
    test('treat-main-mutable-file-as-protected',lambda p:p['reference_pins'].append({'path':'README.md','sha256':'0'*64}))
    test('accept-traversal-reference',lambda p:p['reference_pins'].append({'path':'../outside.json','sha256':'0'*64}))
    test('invent-unavailable-current-artifact',lambda p:p['reference_pins'].append({'path':'decompiled/roundtrip-candidates/cycle-index-v7/does-not-exist.json','sha256':'0'*64}))
    return {'schema':'cycle-index-v7-new-metadata-rejection-controls','positive_authentic_saved_metadata':'PASS','new_controls':len(controls),'rejected':len(controls),'controls':controls,'historical_fixtures_controls_materializers_or_measurements_replayed':0,'class_bytes_mutated_or_targets_loaded':0,'qualification':'Only in-memory copies of the NEW normalized metadata contract are mutated. Authentic native files and class bytes are unchanged.'}
