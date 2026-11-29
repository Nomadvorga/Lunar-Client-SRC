"""Join sealed saved evidence, without invoking compilers or historical programs.

All output is metadata. Historical evidence is read, never repaired or replayed.
The explicit locations in spec.py select receipts, not identities or counts.
"""
import collections
import copy
import gzip
import json
import pathlib
import re
import traceback
import zipfile

import scan
import spec

ROOT, OWN, PREFIX, FIFTH = scan.ROOT, scan.OWN, scan.PREFIX, scan.FIFTH
need, sha, stable, loads, safe = scan.need, scan.sha, scan.stable, scan.loads, scan.safe

def local(name):
    return loads((OWN/name).read_bytes())

def norm(p):
    return scan.norm(str(p).replace('${ROOT}/',ROOT.as_posix()+'/'))

def argument_lines(raw):
    out=[]
    for line in raw.decode('utf-8-sig').splitlines():
        x=line.strip()
        if not x:continue
        if x.startswith('"') and x.endswith('"'):
            try:x=json.loads(x)
            except ValueError:x=x[1:-1]
        out.append(x)
    return out

class Evidence:
    def __init__(self):
        self.pins = {x['path']: x for x in local('inputs-before.json')['files']}
        self.newpins = {}
        self.reads = {}
        self.missing = []

    def raw(self, p, expected=None, required=True):
        p = norm(p)
        need(not scan.mutable(p),'MUTABLE_INPUT_FORBIDDEN',p)
        q = ROOT/p
        if not q.is_file():
            self.missing.append({'path':p,'expected_sha256':expected,'status':'UNAVAILABLE','bytes_verified':False,'reconstructed':False})
            need(not required,'UNAVAILABLE_REQUIRED_ARTIFACT',p)
            return None
        raw=q.read_bytes()
        h=sha(raw)
        if p in self.pins:
            need(self.pins[p]['sha256']==h,'INPUT_CHANGED_SINCE_SCAN',p)
        else:
            self.newpins[p]={'path':p,'sha256':h,'bytes':len(raw),'roles':['new-index-consumed-input']}
        need(not expected or expected.lower()==h,'EXACT_VERSION_UNAVAILABLE',(p,expected,h))
        self.reads[p]={'path':p,'sha256':h,'bytes':len(raw)}
        return raw

    def json(self,p):
        raw=self.raw(p)
        return loads(gzip.decompress(raw) if str(p).endswith('.gz') else raw)

    def ref(self,p):
        p=norm(p)
        return dict(self.reads.get(p) or self.newpins.get(p) or self.pins[p])

def command(j):
    for k in ('compiler_command','command','argv'):
        if isinstance(j.get(k),list) and j[k] and isinstance(j[k][0],str):return j[k]
    ex=j.get('executable')
    ex=ex.get('path') if isinstance(ex,dict) else ex
    if isinstance(ex,str):return [ex]+j.get('arguments',j.get('args',[]))
    return None

def exitcode(j):
    for k in ('compile_exit','exitCode','exit_code','exit'):
        if isinstance(j.get(k),int):return j[k]
    return None

def compare_scope(rows, candidates):
    got={r['entry']:r['recompiled_sha256'] for r in rows}
    need(len(got)==len(rows),'DUPLICATE_SELECTED_CLASS')
    need(got=={e:c['sha256'] for e,c in candidates.items()},'FULL_EMITTED_SCOPE_OMISSION')

def union_check(rows, originals):
    byentry={}
    groups={}
    for r in rows:
        e=r['entry'];h=r['original_class_sha256'];p=r['pipeline']
        need(e in originals and originals[e]['sha256']==h,'ORIGINAL_IDENTITY_CONFLICT',e)
        if e in byentry:
            need(byentry[e]['original_class_sha256']==h,'CROSS_AGENT_ORIGINAL_CONFLICT',e)
            need(byentry[e]['pipeline']==p,'ORDINARY_ADAPTED_OVERLAP',e)
        else:byentry[e]=r
        groups.setdefault(e,[]).append(r)
    return byentry,groups

def chaincheck(stages, transitions):
    need(len(transitions)==len(stages)-1,'CHAIN_LINK_OMISSION')
    for i,t in enumerate(transitions):
        a,b=stages[i]['classes'],stages[i+1]['classes']
        need(set(a)==set(b),'STAGE_CLASS_OMISSION')
        need(set(t['classes'])==set(a),'NO_OP_LINK_OMISSION')
        for e,r in t['classes'].items():
            need(r['input_sha256']==a[e]['sha256'] and r['output_sha256']==b[e]['sha256'],'BROKEN_CHAIN_HASH',e)
            need(r['byte_identical']==(r['input_sha256']==r['output_sha256']),'FALSE_NO_OP',e)

def main():
    need(not (OWN/'class-index.json').exists(),'INDEX_ALREADY_ASSEMBLED')
    ev=Evidence()
    originals=local('original-class-index.json')['entries']
    scopes=local('sealed-scopes.json')['scopes']
    reports=local('saved-strict-reports.json')['reports']
    ars={a['path']:a for a in local('archive-index.json')['archives']}
    snaps=local('source-snapshot-index.json')['sources']
    # The scan is an index. Its observations remain bound to the sealed source bytes.
    for s in snaps:
        if 'member' not in s:
            need(ev.pins[s['path']]['sha256']==s['sha256'],'SNAPSHOT_PIN')
    def classes(scope,z,prefix):
        if z is None:return {}
        ap=PREFIX+scope+'/'+z
        need(ap in ars,'ARCHIVE_NOT_SCANNED',ap)
        a=ars[ap]
        found={}
        for g in a['class_groups']:
            if g['prefix']==prefix:
                for c in g['classes']:
                    need(c['entry'] not in found,'DUPLICATE_STAGE_ENTRY')
                    found[c['entry']]=dict(c,archive=ap,archive_sha256=a['sha256'])
        return found
    def match_reports(scope, cs):
        return [r for r in reports if r['scope']==scope and r['comparison_kind']=='original-to-candidate'
                and {x['entry']:x['recompiled_sha256'] for x in r['results']}=={e:c['sha256'] for e,c in cs.items()}]
    def named_report(scope,path):
        rp=PREFIX+scope+'/'+path
        rs=[r for r in reports if r['scope']==scope and r['representation']['path']==rp and 'member' not in r['representation']]
        need(len(rs)==1,'EXACT_REPORT_NOT_FOUND',rp)
        return rs[0]
    def snapshot(scope,p,h,label):
        p=norm(p)
        opts=[s for s in snaps if s['scope']==scope and s['owner']+'.java' in p]
        if h:opts=[s for s in opts if s['sha256']==h]
        exact=[s for s in opts if s['path']==p and 'member' not in s]
        trial=[s for s in opts if '/'+label+'/' in s['path'] or '/'+label+'/' in s.get('member','')]
        selected=(exact or trial or opts)
        need(bool(selected),'SOURCE_VERSION_NOT_SAVED',(scope,label,p,h))
        hashes={s['sha256'] for s in selected}
        need(len(hashes)==1,'AMBIGUOUS_SOURCE_VERSION',(scope,label,p,hashes))
        s=selected[0]
        # For an archived source, the original scan pinned container + member bytes.
        if 'member' not in s:ev.raw(s['path'],s['sha256'])
        return dict(s,compiler_input_path=p,hash_assertion_available=bool(h))
    compiles=[]
    for scope,label,cp,rp,z,pre,ip in spec.COMPILES:
        root=PREFIX+scope+'/'
        cj=ev.json(root+cp);rj=ev.json(root+rp) if rp else cj
        argv=command(cj);code=exitcode(rj)
        need(argv and code is not None,'COMPILER_COMMAND_OR_EXIT_MISSING',(scope,label))
        need(not rj.get('timedOut') and not rj.get('error') and not rj.get('signal'),'COMPILER_RECEIPT_FAILURE',(scope,label))
        launcher=norm(argv[0]);launcher_raw=ev.raw(launcher)
        expected=(cj.get('compiler_java_launcher_sha256') if launcher.endswith('/java.exe') else cj.get('compiler_launcher_sha256')) or cj.get('executable_sha256') or cj.get('executableSha256') or cj.get('sha256')
        if isinstance(cj.get('executable'),dict):expected=cj['executable'].get('sha256',expected)
        if expected:need(sha(launcher_raw)==expected,'COMPILER_LAUNCHER_PIN')
        effective=argv[1:];argrefs=[]
        for a in argv[1:]:
            if a.startswith('@'):
                q=norm(a[1:]);raw=ev.raw(q);argrefs.append(ev.ref(q));effective+=argument_lines(raw)
        if scope=='fps-neighbors-v6' and label=='final-registered':
            with zipfile.ZipFile(ROOT/(root+z)) as archive:
                raw=archive.read('final-registered/compiler-worker.args')
            effective += argument_lines(raw)
            argrefs.append({'path':root+z,'member':'final-registered/compiler-worker.args','sha256':sha(raw)})
        inputs=cj.get('inputs',[])
        ij=ev.json(root+ip) if ip else None
        inputrows=(ij if isinstance(ij,list) else ij.get('sources',[]) if isinstance(ij,dict) else [])
        paths=[norm(a) for a in effective if isinstance(a,str) and a.endswith('.java')]
        if not paths:paths=[norm(x['path']) for x in inputs if x.get('path','').endswith('.java') and (root in norm(x['path']))]
        paths=[p for p in paths if (root in p or '/build/'+scope in p) and '/tools/' not in p]
        need(paths and len(paths)==len(set(paths)),'SOURCE_COMMAND_COVERAGE',(scope,label))
        src=[]
        for p in paths:
            candidates=[x for x in inputs+inputrows if isinstance(x,dict) and any(norm(x.get(k,''))==p or p.endswith('/'+str(x.get(k,'!'))) for k in ('path','source','unit')) and x.get('sha256')]
            hashes={x['sha256'] for x in candidates}
            need(len(hashes)<=1,'CONFLICTING_SOURCE_HASH_ASSERTIONS',(scope,label,p))
            h=next(iter(hashes),None)
            src.append(snapshot(scope,p,h,label))
        cs=classes(scope,z,pre)
        if 'generated_class_entries' in cj:
            need(set(cj['generated_class_entries'])==set(cs),'COMPILER_OUTPUT_INVENTORY',(scope,label))
        boundreports=match_reports(scope,cs) if cs else []
        for rep in boundreports:compare_scope(rep['results'],cs)
        # Every output must belong to a requested source, including anonymous/nested siblings.
        owners=[x['owner'] for x in src]
        need(all(any(e==o+'.class' or e.startswith(o+'$') for o in owners) for e in cs),'UNDECLARED_COMPILER_EMISSION',(scope,label))
        raw_sources=[]
        for s in src:
            q='decompiled/render-complete/raw/'+s['owner']+'.java'
            raw=ev.raw(q,required=False)
            raw_sources.append({'compiled_source':s,'raw_source':ev.ref(q) if raw is not None else {'path':q,'status':'UNAVAILABLE'},
                                'source_bytes_changed':sha(raw)!=s['sha256'] if raw is not None else None})
        compiles.append({'id':scope+'/'+label,'scope':scope,'label':label,'compiler_receipt':ev.ref(root+cp),
                         'result_receipt':ev.ref(root+rp) if rp else ev.ref(root+cp),'recorded_compiler_command':argv,
                         'compiler_launcher':ev.ref(launcher),'compiler_launcher_saved_hash_checked':bool(expected),
                         'saved_exit_code':code,'argument_files':argrefs,'sources':raw_sources,
                         'source_count':len(src),'emitted_classes':cs,'emitted_count':len(cs),
                         'strict_reports':[r['id'] for r in boundreports],
                         'compiler_failed':code!=0,'zero_output':not cs,'new_execution':False,
                         'scope_evidence':{'input_receipt':ev.ref(root+ip) if ip else None,'saved_command_inputs':inputs}})
    # Exact full stage maps retain byte-identical transitions rather than eliding no-ops.
    chains=[]
    for scope,label,sts,receipts in spec.CHAINS:
        stages=[{'label':n,'classes':classes(scope,z,p),'archive':PREFIX+scope+'/'+z,'prefix':p} for n,z,p in sts]
        need(all(s['classes'] for s in stages),'EMPTY_TRANSFORM_STAGE',(scope,label))
        transitions=[]
        for a,b in zip(stages,stages[1:]):
            need(set(a['classes'])==set(b['classes']),'TRANSFORM_CLASS_SCOPE_DRIFT',(scope,label))
            links={e:{'input_sha256':c['sha256'],'output_sha256':b['classes'][e]['sha256'],
                      'byte_identical':c['sha256']==b['classes'][e]['sha256']} for e,c in a['classes'].items()}
            transitions.append({'from':a['label'],'to':b['label'],'classes':links,
                                'changed_classes':sum(not l['byte_identical'] for l in links.values()),
                                'byte_identical_classes':sum(l['byte_identical'] for l in links.values())})
        chaincheck(stages,transitions)
        refs=[]
        for p in receipts:ev.raw(PREFIX+scope+'/'+p);refs.append(ev.ref(PREFIX+scope+'/'+p))
        ccs=[c for c in compiles if c['scope']==scope and all(e in c['emitted_classes'] and c['emitted_classes'][e]['sha256']==r['sha256'] for e,r in stages[0]['classes'].items())]
        need(ccs,'CHAIN_WITHOUT_COMPILER_INPUT',(scope,label))
        chains.append({'id':scope+'/'+label,'scope':scope,'stages':stages,'transitions':transitions,'native_receipts':refs,
                       'compiler_inputs':[c['id'] for c in ccs],'reexecuted':False})
    for cc in compiles:
        endpoints=[r['id'] for c in chains if cc['id'] in c['compiler_inputs'] and set(c['stages'][0]['classes'])==set(cc['emitted_classes'])
                   for r in match_reports(cc['scope'],c['stages'][-1]['classes'])]
        cc['full_scope_transformed_strict_reports']=endpoints
        cc['raw_strict_measurement_available']=bool(cc['strict_reports'])
        need(not cc['emitted_classes'] or cc['strict_reports'] or endpoints,'NO_FULL_SCOPE_STRICT_REPORT',(cc['scope'],cc['label']))
    # Baseline class proof records are carried losslessly, and checked against frozen v5 sets.
    op=FIFTH+'ordinary-union/ordinary-union-index.json';mp=FIFTH+'ordinary-union/manual-ordinary-index.json';ap=FIFTH+'adapted-cycle-index/adapted-class-index.json'
    ordinary=ev.json(op);manual=ev.json(mp);adapted=ev.json(ap)
    need(ev.ref(op)['sha256']=='5fee6cd68605bae40daedc45249589356f37cc78c156b0f4057ae18bc86c953f','FROZEN_ORDINARY_CHANGED')
    need(ev.ref(mp)['sha256']=='de4d3e8657d2f46d1adb6a92d3ce0c5ebb4b1021efe2b8d076c3dbd3c35def50','FROZEN_MANUAL_CHANGED')
    need(ev.ref(ap)['sha256']=='060266b512f7a6b9d6de3300a419b795f6364e716376dd46139f795eda2d095b','FROZEN_ADAPTED_CHANGED')
    bs=ev.json(PREFIX+'verified-source-bundle-v6/class-proof-bindings.json')['classes']
    need({c['entry'] for c in bs if c['pipeline']=='ordinary'}==set(ordinary['ordinary_entries']),'BASELINE_ORDINARY_SET')
    need({c['entry'] for c in bs if c['pipeline']=='adapted'}==set(adapted['cumulative_adapted_entries']),'BASELINE_ADAPTED_SET')
    man={r['entry'] for s in manual['scopes'] for r in s['results']}
    need(len(man)==3 and len(bs)==233,'GENUINE_BASELINE_COUNTS')
    base=[]
    for c in bs:
        e=c['entry']
        group='manual-ordinary' if e in man else 'coordinator-ordinary' if c['pipeline']=='ordinary' else 'saved-adapted'
        base.append(dict(c,cycle='fifth-cycle-frozen',baseline_provenance_group=group,
                         frozen_ordinary_index=ev.ref(op),frozen_manual_index=ev.ref(mp),frozen_adapted_index=ev.ref(ap)))
    selected=[]
    hud=ev.json(PREFIX+'hud-editor-v6/evidence/accepted-new-identities.json')
    def add(scope,pipeline,rep,rows,selection=None):
        for r in rows:
            if r['status']!='MATCH':continue
            e=r['entry'];h=r['recompiled_sha256']
            need(rep['comparison_kind']=='original-to-candidate','CANDIDATE_GATE_NOT_ORIGINAL_PROOF')
            if pipeline=='ordinary':
                cs=[c for c in compiles if c['scope']==scope and e in c['emitted_classes'] and c['emitted_classes'][e]['sha256']==h]
                ch=[]
            else:
                ch=[c for c in chains if c['scope']==scope and e in c['stages'][-1]['classes'] and c['stages'][-1]['classes'][e]['sha256']==h]
                ids={i for c in ch for i in c['compiler_inputs']}
                cs=[c for c in compiles if c['id'] in ids and e in c['emitted_classes']]
                need(ch,'ACCEPTED_ADAPTED_WITHOUT_CHAIN',(scope,e))
            need(cs,'ACCEPTED_WITHOUT_COMPILER',(scope,e))
            # Final source scope chosen by report digest; any equivalent earlier compiler witness is retained.
            bindings=[]
            for cc in cs:
                ss=[x for x in cc['sources'] if e==x['compiled_source']['owner']+'.class' or e.startswith(x['compiled_source']['owner']+'$')]
                need(len(ss)==1,'SOURCE_OWNER_BINDING',(scope,e))
                bindings.append({'compiler':cc['id'],'source':ss[0],'compiler_exit':cc['saved_exit_code']})
            registered=scope=='fps-neighbors-v6' and pipeline=='ordinary' and any(c['label']=='final-registered' for c in cs)
            if registered:
                auth=next(c for c in cs if c['label']=='final-registered')
                runner=ev.json(auth['compiler_receipt']['path'])
                need(runner.get('schema')=='original-roundtrip-result-v1' and runner.get('batch')=='fps-neighbors-v6' and runner.get('compile_exit')==0 and runner.get('matched')==runner.get('selected')==1,'COORDINATOR_FORGERY')
            selected.append({'entry':e,'pipeline':pipeline,'scope':scope,'cycle':'sixth-cycle-saved',
                             'provenance_kind':'authentic-coordinator' if registered else 'manual-ordinary-command' if pipeline=='ordinary' else 'saved-sixth-cycle-adapted',
                             'original_archive_sha256':scan.JAR_SHA,'original_class_sha256':r['original_sha256'],
                             'original_binary_owner':originals[e]['this_class'],'candidate_sha256':h,'strict_result':r,
                             'strict_report':rep['id'],'strict_representation':rep['representation'],
                             'compiler_source_bindings':bindings,'transformation_chains':[c['id'] for c in ch],
                             'native_selection_record':selection,'new_class_measurement':False})
    for scope,(orp,arp) in spec.FINAL_REPORTS.items():
        orr=named_report(scope,orp) if orp else None
        arr=named_report(scope,arp) if arp else None
        if orr:add(scope,'ordinary',orr,orr['results'])
        if arr:
            ordset={r['entry'] for r in orr['results'] if r['status']=='MATCH'} if orr else set()
            add(scope,'adapted',arr,[r for r in arr['results'] if r['entry'] not in ordset])
    for r in hud['adapted']:
        rep=named_report('hud-editor-v6',r['report']['path'].split('/hud-editor-v6/')[1])
        rows=[x for x in rep['results'] if x['entry']==r['entry']]
        need(len(rows)==1 and rows[0]['recompiled_sha256']==r['recompiled_sha256'],'HUD_NATIVE_ACCEPTANCE_BINDING')
        add('hud-editor-v6','adapted',rep,rows,r)
    union,groups=union_check(base+selected,originals)
    additions={e:rows for e,rows in groups.items() if not any(r['cycle']=='fifth-cycle-frozen' for r in rows)}
    # Check every report's original identity globally, including rejected experiments and dependencies.
    for rep in reports:
        if rep['comparison_kind']!='original-to-candidate':continue
        for r in rep['results']:
            if r['entry'] in originals:need(r['original_sha256']==originals[r['entry']]['sha256'],'CROSS_AGENT_REPORT_CONFLICT')
    closures=[]
    for cc in compiles:
        for ss in cc['sources']:
            s=ss['compiled_source'];o=s['owner']
            expected=sorted(e for e in originals if e==o+'.class' or e.startswith(o+'$'))
            emitted={e:v for e,v in cc['emitted_classes'].items() if e==o+'.class' or e.startswith(o+'$')}
            witnesses=[]
            for rep in reports:
                if rep['scope']!=cc['scope'] or rep['comparison_kind']!='original-to-candidate':continue
                rows={r['entry']:r for r in rep['results'] if r['entry']==o+'.class' or r['entry'].startswith(o+'$')}
                if not rows:continue
                applicable=rep['id'] in cc['strict_reports']
                ch=[c for c in chains if cc['id'] in c['compiler_inputs'] and set(emitted)<=set(c['stages'][-1]['classes'])
                    and all(e in rows and rows[e]['recompiled_sha256']==c['stages'][-1]['classes'][e]['sha256'] for e in emitted)]
                if not applicable and not ch:continue
                full=set(rows)==set(emitted)==set(expected) and bool(expected)
                witnesses.append({'report':rep['id'],'pipeline':'compiler-output' if applicable else 'adapted',
                                  'chain_ids':[c['id'] for c in ch],'results':list(rows.values()),
                                  'all_expected_and_emitted_siblings':full,'complete_source_match':full and all(r['status']=='MATCH' for r in rows.values())})
            closures.append({'compiler':cc['id'],'scope':cc['scope'],'source':ss,'compiler_exit':cc['saved_exit_code'],
                             'expected_original_owner_and_siblings':expected,'emitted_classes':emitted,
                             'all_expected_siblings_emitted':bool(expected) and set(expected)==set(emitted),
                             'strict_witnesses':witnesses,'complete_source_match':any(w['complete_source_match'] for w in witnesses),
                             'no_emission_does_not_create_strict_UNRESOLVED':not emitted})
    counts=collections.Counter(r['pipeline'] for r in union.values())
    newcounts=collections.Counter(union[e]['pipeline'] for e in additions)
    per_scope=[]
    md=local('metadata-index.json')['documents']
    commands=[]
    for item in md:
        loc=item['location']
        if 'member' in loc:continue
        j=ev.json(loc['path'])
        if isinstance(j,dict) and command(j):commands.append({'scope':item['scope'],'receipt':ev.ref(loc['path']),'saved_command':command(j),'exit_in_receipt':exitcode(j),'native_fields':j,'replayed':False})
    for s in scopes:
        scope=s['scope'];root=PREFIX+scope+'/'
        resultpaths=[p for p in ev.pins if p.startswith(root) and pathlib.PurePosixPath(p).name in ('RESULT','RESULT.md','result.json','RESULT.json')]
        for p in resultpaths:ev.raw(p)
        ccs=[c for c in compiles if c['scope']==scope]
        rs=[r for r in reports if r['scope']==scope]
        gains=[union[e] for e in additions if union[e].get('scope')==scope]
        per_scope.append(dict(s,compiler_scopes=[c['id'] for c in ccs],new_compiler_scope_count=len(ccs),
                              failed_compiler_scopes=[c['id'] for c in ccs if c['compiler_failed']],
                              zero_output_scopes=[c['id'] for c in ccs if c['zero_output']],
                              strict_reports=[r['id'] for r in rs],saved_result_receipts=[ev.ref(p) for p in resultpaths],
                              new_ordinary=sum(r['pipeline']=='ordinary' for r in gains),new_adapted=sum(r['pipeline']=='adapted' for r in gains),
                              strict_exclusions_are_not_new_unresolved=True,all_native_metadata=[d['location'] for d in md if d['scope']==scope]))
    summary={'schema':'cycle-index-v6-saved-union','status':'PASS','baseline_ordinary':sum(c['pipeline']=='ordinary' for c in base),
             'baseline_adapted':sum(c['pipeline']=='adapted' for c in base),'baseline_coordinator_ordinary':sum(c['baseline_provenance_group']=='coordinator-ordinary' for c in base),
             'baseline_manual_ordinary':sum(c['baseline_provenance_group']=='manual-ordinary' for c in base),
             'new_ordinary':newcounts['ordinary'],'new_adapted':newcounts['adapted'],'new_total':len(additions),
             'ordinary':counts['ordinary'],'adapted':counts['adapted'],'total':len(union),
             'new_coordinator_ordinary':sum(union[e]['pipeline']=='ordinary' and union[e]['provenance_kind']=='authentic-coordinator' for e in additions),
             'new_manual_ordinary':sum(union[e]['pipeline']=='ordinary' and union[e]['provenance_kind']=='manual-ordinary-command' for e in additions),
             'compiler_scopes':len(compiles),'failed_compiler_scopes':sum(c['compiler_failed'] for c in compiles),
             'zero_output_compiler_scopes':sum(c['zero_output'] for c in compiles),'transformation_chains':len(chains),
             'new_measurements':0,'class_bytes_copied':0,'cross_agent_conflicts':0,'ordinary_adapted_overlap':0}
    # No count target is used by union_check or class selection.
    scan.write('class-index.json',{'summary':summary,'classes':[union[e] for e in sorted(union)],
                                   'all_selection_observations':base+selected,'duplicates':[{'entry':e,'observations':v} for e,v in groups.items() if len(v)>1]})
    scan.write('compiler-scopes.json',{'scopes':compiles})
    scan.write('transformation-chains.json',{'chains':chains})
    scan.write('source-closures.json',{'units':closures,'baseline_closures':ev.ref(PREFIX+'verified-source-bundle-v6/complete-source-unit-closures.json')})
    scan.write('scope-dispositions.json',{'scopes':per_scope})
    scan.write('saved-command-receipts.json',{'commands':commands})
    scan.write('assembly-inputs.json',{'files':sorted(ev.reads.values(),key=lambda x:x['path']),'additional_before_pins':list(ev.newpins.values()),'unavailable':ev.missing})
    scan.write('assembly-summary.json',summary)
    print(json.dumps(summary))

if __name__=='__main__':
    try:main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():
            scan.write('assembly-failure-'+str(len(list(OWN.glob('assembly-failure-*.json')))+1).zfill(3)+'.json',
                       {'status':'FAILED','error':str(exc),'traceback':traceback.format_exc(),'historical_tools_executed':0})
        raise
