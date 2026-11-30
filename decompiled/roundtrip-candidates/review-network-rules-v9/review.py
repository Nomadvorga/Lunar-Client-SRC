"""Independent saved-evidence review. No subprocesses, compiler/oracle/adapter replay or target loading."""
import datetime, gzip, hashlib, json, pathlib, re, struct, sys, zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OUT = pathlib.Path(__file__).resolve().parent
NATIVE = ROOT / 'decompiled/roundtrip-candidates/network-rules-v9'
observations = {}
checks = []

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def digest(b): return hashlib.sha256(b).hexdigest()
def rel(p):
    p = pathlib.Path(p).resolve()
    try: return p.relative_to(ROOT).as_posix()
    except ValueError: return str(p)
def path(p): return pathlib.Path(p) if pathlib.Path(p).is_absolute() else ROOT / p
def observe(p):
    p = path(p).resolve(); key = str(p).casefold()
    with p.open('rb') as f: h = hashlib.file_digest(f, 'sha256').hexdigest()
    if key in observations: assert observations[key]['sha256'] == h, str(p)
    else: observations[key] = dict(path=rel(p), resolved_path=str(p), sha256=h, bytes=p.stat().st_size, observed_at_utc=now(), timing='current review observation; not a historical or first-read guarantee')
    return p
def read(p): return observe(p).read_bytes()
def load(p): return json.loads(read(p))
def ref(p):
    p = observe(p); return dict(path=rel(p), sha256=observations[str(p).casefold()]['sha256'], bytes=p.stat().st_size)
def save(n,d):
    p=OUT/n; p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(d,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')
def check(name, detail): checks.append(dict(check=name,status='PASS',detail=detail))

class Reader:
    def __init__(self,b): self.b=b; self.p=0
    def take(self,n):
        b=self.b[self.p:self.p+n]; assert len(b)==n; self.p+=n; return b
    def u1(self): return self.take(1)[0]
    def u2(self): return int.from_bytes(self.take(2),'big')
    def u4(self): return int.from_bytes(self.take(4),'big')
    def done(self): assert self.p==len(self.b)

def attributes(r,utf):
    a=[]
    for _ in range(r.u2()):
        index=r.u2(); lp=r.p; n=r.u4(); start=r.p
        a.append(dict(name=utf[index],index=index,lenpos=lp,start=start,data=r.take(n)))
    return a

def klass(b):
    r=Reader(b); assert r.u4()==0xcafebabe
    minor=r.u2(); major=r.u2(); count=r.u2(); cp={}; utf={}; i=1
    while i<count:
        t=r.u1()
        if t==1:
            raw=r.take(r.u2()); value=raw.decode('utf-8','surrogatepass'); utf[i]=value; cp[i]=(t,value)
        elif t in (3,4): cp[i]=(t,r.take(4))
        elif t in (5,6): cp[i]=(t,r.take(8)); i+=1
        elif t in (7,8,16,19,20): cp[i]=(t,r.u2())
        elif t in (9,10,11,12,17,18): cp[i]=(t,r.u2(),r.u2())
        elif t==15: cp[i]=(t,r.u1(),r.u2())
        else: raise AssertionError(('CP tag',t))
        i+=1
    access=r.u2(); this=r.u2(); parent=r.u2()
    name=lambda n: utf[cp[n][1]] if n else None
    owner=name(this); interfaces=[name(r.u2()) for _ in range(r.u2())]
    members=[]
    for kind in ('field','method'):
        for _ in range(r.u2()):
            ac=r.u2(); nm=utf[r.u2()]; desc=utf[r.u2()]; attrs=attributes(r,utf)
            members.append(dict(kind=kind,access=ac,name=nm,descriptor=desc,attrs=attrs))
    attrs=attributes(r,utf); r.done(); codes={}; patches=[]
    for m in members:
        for a in m['attrs']:
            if a['name']!='Code': continue
            c=Reader(a['data']); ms=c.u2(); ml=c.u2(); code=c.take(c.u4()); exceptions=c.take(c.u2()*8)
            nested=attributes(c,utf); c.done()
            key=m['name']+m['descriptor']; frames=[]
            for table in nested:
                if table['name']=='StackMapTable':
                    # Independent byte-range guard: retain names/counts, zero table length,
                    # remove only table payload, and adjust containing Code length.
                    start=a['start']+table['start']; n=len(table['data'])
                    patches.extend([(a['start']+table['lenpos'],start,b'\0'*4),(start,start+n,b''),(a['lenpos'],a['lenpos']+4,struct.pack('>I',len(a['data'])-n))])
                    frames=expand_frames(table['data'],m,owner,cp,utf)
            codes[key]=dict(code=code,exceptions=exceptions,frames=frames,max_stack=ms,max_locals=ml)
    output=bytearray(); end=0
    for start,stop,new in sorted(patches):
        assert start>=end; output.extend(b[end:start]); output.extend(new); end=stop
    output.extend(b[end:])
    return dict(owner=owner,parent=name(parent),interfaces=interfaces,major=major,minor=minor,access=access,members=members,attrs=attrs,codes=codes,guard=bytes(output),cp=cp,utf=utf)

def initial_locals(m,owner):
    out=[] if m['access']&8 else ['UNINITIALIZED_THIS' if m['name']=='<init>' else 'OBJECT:'+owner]
    desc=m['descriptor']; p=1
    while desc[p]!=')':
        start=p
        while desc[p]=='[': p+=1
        t=desc[p]; p+=1
        if t=='L': p=desc.index(';',p)+1
        token=desc[start:p]
        if token.startswith('['): out.append('OBJECT:'+token)
        elif t=='L': out.append('OBJECT:'+token[1:-1])
        else: out.append({'J':'LONG','D':'DOUBLE','F':'FLOAT'}.get(t,'INTEGER'))
    return out

def expand_frames(b,m,owner,cp,utf):
    r=Reader(b); previous=initial_locals(m,owner); pc=-1; frames=[]
    def value():
        tag=r.u1()
        if tag==7: return 'OBJECT:'+utf[cp[r.u2()][1]]
        if tag==8: return 'UNINITIALIZED:'+str(r.u2())
        return ['TOP','INTEGER','FLOAT','DOUBLE','LONG','NULL','UNINITIALIZED_THIS'][tag]
    for _ in range(r.u2()):
        t=r.u1(); stack=[]; locals_=list(previous)
        if t<=63: delta=t
        elif t<=127: delta=t-64; stack=[value()]
        elif t==247: delta=r.u2(); stack=[value()]
        elif 248<=t<=250: delta=r.u2(); locals_=locals_[:-(251-t)]
        elif t==251: delta=r.u2()
        elif 252<=t<=254: delta=r.u2(); locals_ += [value() for _ in range(t-251)]
        elif t==255:
            delta=r.u2(); locals_=[value() for _ in range(r.u2())]; stack=[value() for _ in range(r.u2())]
        else: raise AssertionError(('frame type',t))
        pc+=delta+1; frames.append(dict(pc=pc,locals=locals_,stack=stack)); previous=locals_
    r.done(); return frames

def declarations(k):
    # Mirrors only the declared documented compiler ABI boundary; not implementation Code.
    refs=set([k['owner'],k['parent']]+k['interfaces'])-{None}
    def types(text):
        # Signatures include generic owners and type variables; stop at ; or <.
        refs.update(re.findall(r'L([^;<]+)',text))
    for x in k['members']:
        types(x['descriptor'])
        for a in x['attrs']:
            if a['name']=='Signature': types(k['utf'][int.from_bytes(a['data'],'big')])
            elif a['name']=='Exceptions':
                r=Reader(a['data'])
                for _ in range(r.u2()): refs.add(k['utf'][k['cp'][r.u2()][1]])
                r.done()
    for a in k['attrs']:
        if a['name']=='Signature': types(k['utf'][int.from_bytes(a['data'],'big')])
    return refs

def liveness(code):
    # Small fail-closed decoder for these actual selected methods, no target execution.
    ins={}; pc=0
    lengths={16:2,17:3,18:2,19:3,20:3,132:3,169:2,178:3,179:3,180:3,181:3,182:3,183:3,184:3,185:5,186:5,187:3,188:2,189:3,192:3,193:3,197:4,198:3,199:3,200:5,201:5}
    while pc<len(code):
        op=code[pc]; n=lengths.get(op,1); uses=set(); defs=set()
        if 21<=op<=25: n=2; uses={code[pc+1]}
        elif 26<=op<=45: uses={(op-26)%4}
        elif 54<=op<=58: n=2; defs={code[pc+1]}
        elif 59<=op<=78: defs={(op-59)%4}
        elif op==132: uses=defs={code[pc+1]}
        if 153<=op<=168: n=3
        assert op not in (168,169,170,171,196,197,201), ('unsupported selected opcode',op)
        nxt=pc+n; assert nxt<=len(code)
        if 153<=op<=166 or op in (198,199): succ=[nxt,pc+int.from_bytes(code[pc+1:pc+3],'big',signed=True)]
        elif op==167: succ=[pc+int.from_bytes(code[pc+1:pc+3],'big',signed=True)]
        elif op==200: succ=[pc+int.from_bytes(code[pc+1:pc+5],'big',signed=True)]
        elif 172<=op<=177 or op==191: succ=[]
        else: succ=[nxt] if nxt<len(code) else []
        ins[pc]=(uses,defs,succ); pc=nxt
    live={p:set() for p in ins}
    for u,d,s in ins.values(): assert set(s)<=set(ins)
    changed=True
    while changed:
        changed=False
        for p,(u,d,s) in reversed(list(ins.items())):
            value=u | (set().union(*(live[t] for t in s))-d)
            if value!=live[p]: live[p]=value; changed=True
    return live

def main():
    assert not (OUT/'inventory.json').exists(), 'sealed review cannot be reopened'
    start=now(); original=observe('lunar-original.jar'); oracle=observe('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
    assert ref(original)['sha256']=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert ref(oracle)['sha256']=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    inv=load(NATIVE/'inventory.json'); inv_rows=[]
    for row in inv['files']:
        p=observe(row['path']); assert ref(p)['sha256']==row['sha256'] and p.stat().st_size==row['bytes'], row['path']
        inv_rows.append(dict(path=row['path'],category=row['category'],sha256=row['sha256']))
    assert len(inv_rows)==108
    check('sealed inventory bytes',dict(durable=inv['durableArtifactCount'],build=inv['ephemeralBuildArtifactCount'],all_108_hashes_equal=True))
    proposal=load(NATIVE/'accepted-entries.json'); units=proposal['completeSourceUnits']; entries={u['entry'] for u in units}; assert len(units)==len(entries)==2
    baseline_path='decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'; ledger_path='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json'
    baseline=load(baseline_path); ledger=load(ledger_path); assert ref(baseline_path)['sha256']==ledger['baseline']['sha256']
    base_entries={c['entry'] for c in baseline['classes']}; current=set(base_entries); contributions=[]
    for contribution in ledger['contributions']:
        data=load(contribution['path']); cls=data['classes']
        additions={c['entry'] for c in cls}; assert not current&additions
        assert len(additions)==contribution['new_ordinary']+contribution['new_adapted']
        current.update(additions); contributions.append(ref(contribution['path']))
    assert len(base_entries)==502 and len(current)==598 and not entries&current
    check('immutable baseline deduplication',dict(v8=502,v9_baseline=598,duplicates=[],ledger=ref(ledger_path),contributions=contributions))
    manifests={}; archives={}; archive_checks=[]
    for label in ['trial-01-raw','trial-01-pruned','infrastructure-complete']:
        m=load(NATIVE/f'evidence/archives/{label}.json'); p=observe(m['archive']); assert ref(p)['sha256']==m['sha256']
        with zipfile.ZipFile(p) as z:
            assert z.testzip() is None; assert len(z.namelist())==len(set(z.namelist()))
            assert set(z.namelist())=={x['entry'] for x in m['entries']}
            values={x['entry']:z.read(x['entry']) for x in m['entries']}
        for x in m['entries']: assert digest(values[x['entry']])==x['sha256'] and len(values[x['entry']])==x['bytes']
        manifests[label]=m; archives[label]=values; archive_checks.append(dict(**ref(p),members=m['entries']))
    raw=archives['trial-01-raw']; final=archives['trial-01-pruned']; assert set(raw)==set(final)==entries
    check('complete stage archives',dict(archives=3,members=sum(len(x) for x in archives.values()),no_unlisted_members=True))
    reports={}; report_bindings={}
    for label in ['01-raw-strict','04-pruned-strict']:
        comp=load(NATIVE/f'evidence/{label}-compression.json'); packed=read(comp['archive']); expanded=gzip.decompress(packed)
        assert digest(packed)==comp['archiveSha256'] and len(packed)==comp['archiveBytes']
        assert digest(expanded)==comp['expandedSha256'] and len(expanded)==comp['expandedBytes']
        r=json.loads(expanded); selected=load(NATIVE/f'evidence/{label}-selected.json'); assert {k:v for k,v in r.items() if k!='original_only'}==selected
        assert r['policy']=='resolved-class-structure-v1' and not r['target_classes_loaded_or_executed'] and not r['whole_original_jar_proven']
        assert r['original_jar_sha256']==ref(original)['sha256']; assert len(r['original_only'])==r['original_only_count']==17430
        assert len(r['results'])==2 and {x['entry'] for x in r['results']}==entries
        assert r['selected']==2 and r['unresolved']==r['original_missing']==0 and not r['errors']
        reports[label]=r; report_bindings[label]=dict(**ref(comp['archive']),expanded_sha256=digest(expanded),expanded_bytes=len(expanded),result_pointer='/results',limits=r['limits'])
    rr=reports['01-raw-strict']; fr=reports['04-pruned-strict']; assert (rr['matched'],rr['mismatched'],rr['selected_scope_matches'])==(1,1,False)
    assert (fr['matched'],fr['mismatched'],fr['selected_scope_matches'])==(2,0,True)
    with zipfile.ZipFile(original) as z:
        original_names={n for n in z.namelist() if n.endswith('.class')}; assert len(original_names)==17432
        assert set(fr['original_only'])==original_names-entries
        originals={e:z.read(e) for e in entries}
        for u in units:
            prefix=u['owner']; closure={n for n in original_names if n==prefix+'.class' or n.startswith(prefix+'$')}
            assert closure==set(u['originalClosure'])==set(u['emittedClosure'])=={u['entry']}
    check('lossless saved strict reports',dict(raw_exit_expected=1,raw_matched=1,raw_mismatched=1,final_exit_expected=0,final_matched=2,original_only=17430,hashes_and_expansion_checked=True))
    commands=load(NATIVE/'evidence/invocation-inventory.json'); assert len(commands['rows'])==6
    command_refs={}
    for command in commands['rows']:
        receipt=load(command['receipt']); assert {k:v for k,v in command.items() if k!='receipt'}==receipt
        assert ref(receipt['argv'][0])['sha256']==receipt['executableSha256']
        assert ref(receipt['wrapper'])['sha256']==receipt['wrapperSha256']
        assert receipt['expandedArgfiles']==[] and not receipt['clientClassesExecuted']
        assert datetime.datetime.fromisoformat(receipt['endedAtUtc'])>=datetime.datetime.fromisoformat(receipt['startedAtUtc'])
        assert receipt['exit']==(1 if receipt['label']=='01-raw-strict' else 0)
        assert not receipt['stderr']; command_refs[receipt['label']]=ref(command['receipt'])
    javac=next(c for c in commands['rows'] if c['label']=='01-target-javac'); argv=javac['argv']
    assert argv[argv.index('--release')+1]=='17' and all(f in argv for f in ['-proc:none','-implicit:none','-g:none','-encoding','-sourcepath'])
    assert argv[argv.index('-encoding')+1]=='UTF-8'
    sourcepath=path(argv[argv.index('-sourcepath')+1]); assert sourcepath.is_dir() and not list(sourcepath.iterdir())
    assert [str(path(u['compilerInput'])) for u in units]==[str(path(x)) for x in argv if x.endswith('.java')]
    classpath=argv[argv.index('-classpath')+1].split(';'); assert len(classpath)==2 and all('netty-' in p for p in classpath)
    compile_summary=load(NATIVE/'evidence/trial-01-compile.json'); assert compile_summary['exit']==0 and set(compile_summary['expected'])==set(compile_summary['emitted'])==entries
    buildraw=path(argv[argv.index('-d')+1]); assert {p.relative_to(buildraw).as_posix() for p in buildraw.rglob('*.class')}==entries
    for e,b in raw.items(): assert read(buildraw/e)==b
    suppliers=load(NATIVE/'evidence/supplier-archives.json'); assert [str(path(s['path'])) for s in suppliers]==[str(path(p)) for p in classpath]
    donor={}; supplier_checks=[]
    for supplier in suppliers:
        p=observe(supplier['path']); assert ref(p)['sha256']==supplier['sha256']
        with zipfile.ZipFile(p) as z:
            names=[n for n in z.namelist() if n.endswith('.class')]; assert set(names)=={x['entry'] for x in supplier['entries']}
            assert len(names)==len(set(names)); assert not set(names)&entries
            for row in supplier['entries']:
                b=z.read(row['entry']); assert digest(b)==row['sha256'] and len(b)==row['bytes']; assert row['entry'] not in donor
                donor[row['entry']]=(b,supplier['path'])
        supplier_checks.append(dict(**ref(p),class_entries=len(names)))
    assert len(donor)==691
    dep=load(NATIVE/'evidence/dependency-entry-closure.json'); assert dep['orderedClasspath']==classpath and not dep['selectedOriginalsOnClasspath']
    assert not dep['unresolved'] and not dep['duplicates'] and not dep['multiReleaseSelection']
    external={x['owner']:x for x in dep['reachableExternalDeclarations']}; assert len(external)==22
    queue=['io/netty/buffer/ByteBuf']; reached=set(); platform=set()
    while queue:
        name=queue.pop()
        if name in reached: continue
        if name.startswith(('java/','javax/','jdk/')): platform.add(name); continue
        reached.add(name); row=external[name]; b,archive=donor[row['entry']]
        assert archive==row['archive'] and digest(b)==row['sha256'] and ref(archive)['sha256']==row['archiveSha256']
        k=klass(b); assert k['owner']==name; queue.extend(declarations(k)-reached)
    assert reached==set(external)
    platform_rows=dep['requiredPlatformEntries']; jmods={}
    for row in platform_rows:
        p=observe(row['archive']); assert ref(p)['sha256']==row['archiveSha256']
        if str(p) not in jmods: jmods[str(p)]=zipfile.ZipFile(p)
        b=jmods[str(p)].read(row['entry']); assert digest(b)==row['sha256'] and len(b)==row['bytes'] and klass(b)['owner']==row['owner']
    required_platform={r['owner'] for r in platform_rows}; assert platform<=required_platform and len(required_platform)==28
    for z in jmods.values(): z.close()
    check('actual successful compiler and genuine suppliers',dict(target_exit=0,release=17,complete_emission=2,sources=2,ordered_classpath=supplier_checks,donor_classes=691,independently_traversed_external_ABI=22,platform_entries_rehashed=28,selected_implementations_excluded=True,empty_sourcepath=True,compiler_replayed=False))
    audit=load(NATIVE/'evidence/03-prune-native-audit.json'); binding=load(NATIVE/'evidence/03-prune-stage-binding.json')
    assert ref(binding['adapter'])['sha256']==binding['adapterSha256']==audit['source_sha256']
    assert binding['numericExit']==0 and audit['protected_inputs_unchanged'] and audit['input_sha256_before']==audit['input_sha256_after']
    assert audit['protected_before']==audit['protected_after']
    for p,h in audit['protected_before'].items(): assert ref(p)['sha256']==h
    assert not audit['original_code_or_frames_consulted'] and not audit['compute_frames_or_maxs'] and not audit['target_class_loading_or_execution']
    facts=load(NATIVE/'evidence/selected-full-facts.json'); assert len(facts['stages'])==3 and facts['target_classes_loaded_or_executed'] is False
    facts_rows={s['stage']:{c['entry']:c for c in s['classes']} for s in facts['stages']}
    accepted=[]; preservation=[]
    for u in units:
        e=u['entry']; orig=originals[e]; rb=raw[e]; fb=final[e]
        hashes=[digest(x) for x in (orig,rb,fb)]; assert hashes==[u['originalSha256'],u['rawSha256'],u['finalSha256']]
        s=read(u['source']); cs=read(u['compilerInput']); consumed='decompiled/render-complete/readable/'+u['owner']+'.java'
        assert s==cs==read(consumed) and digest(s)==u['sourceSha256']==u['compilerInputSha256']
        source_text=s.decode('utf-8'); assert 'package '+u['owner'].rsplit('/',1)[0].replace('/','.')+';' in source_text
        assert re.search(r'public (?:abstract class|interface) '+u['owner'].rsplit('/',1)[1]+r'\s*\{',source_text)
        ok,rk,fk=map(klass,(orig,rb,fb)); assert all(k['owner']==u['owner'] and k['major']==61 and k['minor']==0 for k in [ok,rk,fk])
        assert rk['guard']==fk['guard']; a=next(c for c in audit['classes'] if c['entry']==e)
        assert digest(rk['guard'])==a['non_stackmap_bytes_sha256'] and a['input_sha256']==hashes[1] and a['output_sha256']==hashes[2]
        assert a['idempotent'] and a['only_stackmap_attribute_bytes_and_lengths_changed']
        changes=[]
        for method,code in rk['codes'].items():
            out=fk['codes'][method]; assert code['code']==out['code'] and code['exceptions']==out['exceptions']==b''
            live=liveness(code['code']); assert len(code['frames'])==len(out['frames'])
            native_method=next(m for m in a['methods'] if m['method']==method)
            assert native_method['frames']==len(code['frames'])
            actual=[]
            for i,(before,after) in enumerate(zip(code['frames'],out['frames'])):
                assert before['pc']==after['pc'] and before['stack']==after['stack']
                if before['locals']!=after['locals']:
                    c=next(c for c in native_method['changes'] if c['frame']==i)
                    assert c['pc']==before['pc'] and c['before_local_slots']==before['locals'] and c['after_local_slots']==after['locals']
                    assert c['stack_slots_unchanged']==before['stack'] and set(c['live_slots'])==live[before['pc']]
                    for slot in c['pruned_start_slots']:
                        assert slot not in live[before['pc']] and before['locals'][slot] not in ('LONG','DOUBLE','UNINITIALIZED_THIS') and not before['locals'][slot].startswith('UNINITIALIZED:')
                        assert slot>=len(after['locals']) or after['locals'][slot]=='TOP'
                    actual.append(c); changes.append(dict(method=method,**c))
            assert actual==native_method['changes']
        assert len(changes)==a['changed_frames']; assert sum(len(c['pruned_start_slots']) for c in changes)==a['pruned_slots']
        rawrow=next(x for x in rr['results'] if x['entry']==e); finalrow=next(x for x in fr['results'] if x['entry']==e)
        assert rawrow['original_sha256']==finalrow['original_sha256']==hashes[0] and rawrow['recompiled_sha256']==hashes[1] and finalrow['recompiled_sha256']==hashes[2]
        assert finalrow['status']=='MATCH' and not finalrow['differences']
        for stage,b,h in zip(facts['stages'],(orig,rb,fb),hashes):
            assert stage['archive_sha256']==ref(stage['archive'])['sha256']; c=facts_rows[stage['stage']][e]; assert c['sha256']==h
            original_facts=facts_rows['original'][e]['facts']; delta=[key for key in sorted(set(original_facts)|set(c['facts'])) if original_facts.get(key)!=c['facts'].get(key)]
            assert len(delta)==len(c['all_differences_unclipped'])
            if stage['stage']=='trial-01-raw': assert all(k.endswith('/Code/StackMapTable') for k in delta) and len(delta)==len(rawrow['differences'])
            if stage['stage']=='trial-01-pruned': assert not delta
        ordinary=rawrow['status']=='MATCH' and rb==fb; classification='ordinary' if ordinary else 'adapted'
        assert classification==u['classification']; assert [x['sha256'] for x in u['stages']]==[hashes[1]]*4+[hashes[2]]
        assert set(declarations(rk))-{u['owner']}<=required_platform|set(external)
        preservation.append(dict(entry=e,guard_sha256=digest(rk['guard']),byte_preservation_independently_checked=True,changed_frames=a['changed_frames'],pruned_slots=a['pruned_slots'],expanded_frame_and_independent_liveness_checks=changes,idempotence='native saved audit true; not rerun'))
        accepted.append(dict(entry=e,owner=u['owner'],alias=u['alias'],pipeline=classification,source_unit=u['source'],source_sha256=digest(s),compiler_source=u['compilerInput'],compiler_source_sha256=digest(cs),consumed_readable_source=ref(consumed),source_version_equals_compiler_input=True,complete_source_unit=True,original_closure=u['originalClosure'],emitted_closure=u['emittedClosure'],original_archive=ref(original),original_member=e,original_sha256=hashes[0],raw_archive=ref(manifests['trial-01-raw']['archive']),raw_member=e,raw_sha256=hashes[1],class_archive=ref(manifests['trial-01-pruned']['archive']),member=e,candidate_sha256=hashes[2],stages=[dict(x,archive=ref(manifests['trial-01-pruned' if i==4 else 'trial-01-raw']['archive'])) for i,x in enumerate(u['stages'])],raw_strict_report=dict(report_bindings['01-raw-strict'],pointer='/results/'+str(rr['results'].index(rawrow)),status=rawrow['status'],command=command_refs['01-raw-strict']),strict_report=dict(report_bindings['04-pruned-strict'],pointer='/results/'+str(fr['results'].index(finalrow)),status='MATCH',command=command_refs['04-pruned-strict']),compiler=command_refs['01-target-javac'],adapter=None if ordinary else dict(source=ref(binding['adapter']),audit=ref(NATIVE/'evidence/03-prune-native-audit.json'),binding=ref(NATIVE/'evidence/03-prune-stage-binding.json'),command=command_refs['03-prune']),deduplicated_against_baseline_598=True,acceptance='Independently verified saved-evidence source handoff; coordinator publication remains separate',ordinary_registration=None))
    check('complete sources, identities and pruner preservation',dict(complete_units=2,source_versions_equal=2,expanded_frames_checked=sum(len(c['frames']) for u in units for c in klass(raw[u['entry']])['codes'].values()),changed_frames=6,dead_start_slots=11,non_stackmap_guards_equal=True,independent_liveness_checked=True))
    assert [a['pipeline'] for a in accepted].count('ordinary')==[a['pipeline'] for a in accepted].count('adapted')==1
    historical=load(NATIVE/'result.json'); historical_protection=load(NATIVE/'protected-hashes.json'); current_drift=[]
    for row in historical_protection['files']:
        p=observe(row['resolvedPath']); h=ref(p)['sha256']
        if h!=row['terminalSha256']: current_drift.append(dict(path=rel(p),sealed_sha256=row['terminalSha256'],current_sha256=h,role='historical protected context; investigate individually'))
    # Only historical planning/reservation context may drift; exact measurement bytes above are gated.
    for d in current_drift:
        assert d['path'] in ['.gitignore','decompiled/roundtrip-candidates/cycle-v9-coordination/README.md','decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'], d
    check('historical protection qualifications retained',dict(sealed_external_equality=False,sealed_measurement_equality=True,historical_nonowned_drift=['.gitignore'],current_vs_sealed_drift=current_drift,timing_categories=historical_protection['timingCategoryCounts']))
    qualifications=historical['limitations']+['Independent review reads saved native evidence; no compiler, oracle, adapter, fact exporter, or idempotence replay.', 'Current review hashes do not prove historical execution timing. Exploratory reads preceded this review script ledger.', 'Original proposal baseline 453 is historical; deduplication baseline is immutable 598; this handoff does not itself edit global admissions.', 'Independent frame liveness check is limited to these actual no-handler narrow-local selected methods; full JVM verification is not performed.', 'Current-versus-sealed context drift is recorded separately; no drift is silently repaired.']
    save('accepted-classes.json',dict(schema='independent-network-rules-v9-review-v1',status='ACCEPTED_WITH_HISTORICAL_PROTECTION_QUALIFICATIONS',scope='review-network-rules-v9',proposal='network-rules-v9',baseline=598,new_ordinary=1,new_adapted=1,new_complete_source_units=2,original_jar_sha256=ref(original)['sha256'],oracle_source_sha256=ref(oracle)['sha256'],policy='resolved-class-structure-v1',native_records=[ref(NATIVE/'inventory.json'),ref(NATIVE/'accepted-entries.json'),ref(NATIVE/'evidence/invocation-inventory.json'),ref(NATIVE/'evidence/dependency-entry-closure.json'),ref(NATIVE/'evidence/supplier-archives.json'),ref(NATIVE/'evidence/selected-full-facts.json')],classes=accepted,complete_source_units=[dict(owner=a['owner'],source=a['source_unit'],source_sha256=a['source_sha256'],compiler_input=a['compiler_source'],compiler_input_sha256=a['compiler_source_sha256'],original_closure=a['original_closure'],emitted_closure=a['emitted_closure'],classification=a['pipeline'],complete=True) for a in accepted],qualifications=qualifications))
    save('completed-checks.json',dict(started_at_utc=start,completed_at_utc=now(),checks=checks,archive_members=archive_checks,frame_preservation=preservation,report_bindings=report_bindings,commands=command_refs,current_historical_context_drift=current_drift))
    save('result.json',dict(schema='independent-review-result-v1',status='ACCEPTED_WITH_HISTORICAL_PROTECTION_QUALIFICATIONS',scope='review-network-rules-v9',baseline=598,new_ordinary=1,new_adapted=1,new_union=2,complete_source_units=2,partial_source_units=0,rejected=0,duplicate_classes=0,independent_checks=len(checks),saved_native_invocations_checked=6,new_target_compiles=0,new_oracle_runs=0,new_adapter_runs=0,new_client_executions=0,archived_members_checked=31,donor_class_members_checked=691,platform_members_checked=28,retained_failures=historical['retainedFailures'],historical_protection=ref(NATIVE/'protected-hashes.json'),current_context_drift=current_drift,limitations=qualifications,whole_client_readiness='UNKNOWN',global_admissions_edited=False,git_used=False,delegation_used=False,background_writes=False,review_setup_failure=dict(command='python - via Windows execution alias',exit=1,target_started=False,error='Python was not found; switched to py -3 actual installed interpreter; no historical jobs replayed')))
    text='''# Independent network-rules-v9 review\n\n**Accepted for coordinator publication: 2 distinct original classes in 2 complete source units — 1 ordinary/manual and 1 adapted.** No duplicates against the immutable 598-class baseline (502 v8 plus 96 ninth-cycle admissions). Global admissions are not modified.\n\n## Actual independent checks\n\n- Rehashed all 108 sealed inventory artifacts (76 durable, 32 build), frozen original JAR and oracle; exact source snapshots, actual compiler inputs and consumed readable sources agree byte-for-byte. Parsed original/raw/final class identities and singleton original/emitted closures.\n- Verified six exact saved native command receipts, executable/helper hashes, numeric exits, timestamps, ordered compiler classpath, empty sourcepath and complete two-class emission. No compiler, oracle, adapter or exporter was rerun.\n- Rehashed all 691 genuine Netty donor class entries, independently traversed the 22-owner external declaration ABI closure, and rehashed all 28 required JDK jmod members. Selected implementations and original JAR are excluded from the target compiler classpath. The source comment about unavailable ByteBuf describes historical decompilation, not the successful compiler. Annotation/implementation-Code closure is not claimed.\n- Read back every member of all three archives: 2 raw, 2 final, 27 infrastructure. Decompressed both complete native strict reports, checked compressed/expanded hashes and lengths, full original-only membership (17,430), exact result/source/candidate bindings and limits. Raw exit 1 / one MATCH and one MISMATCH remains a failure; final exit 0 / two MATCH, no unresolved/missing/errors. Recomputed differences only between saved full canonical facts, not by replaying the oracle.\n- Independently parsed raw/final StackMap frames and compared every byte outside table payloads and required lengths. Non-StackMap hashes match the native guard. Checked all six changed frames, eleven removed starting slots, unchanged operand stacks and independently computed live-local sets from actual no-handler bytecode. All candidate instructions, constant-pool bytes, flags, non-StackMap metadata and exception tables are preserved. Ordinary interface is byte-identical through the adapter. Native idempotence is retained as saved evidence, not replayed.\n\n## Qualifications and retained failures\n\nThe schema is adapted, never plain-javac: raw mismatch is exactly four StackMap facts; six frames and eleven dead slots are pruned by the unchanged candidate-only adapter. The interface is an ordinary manual result, not a registered coordinator compiler batch. Namespace/name adapters are explicit identity stages.\n\nRetain all five historical failures: shell discovery (no child), expected raw strict mismatch, seal syntax failure (body not run), seal Windows alias hashing failure, and seal planning-context drift failure. This review also encountered the unavailable `python` Windows execution alias (exit 1, no target started); `py -3` uses the actual installed interpreter.\n\nHistorical external protection equality is **false** because `.gitignore` changed; measurement-input equality is separately true. Mutation author/time and initial context bytes remain unknown. Two late-first-read pins, after-only PowerShell observation, unavailable py.exe alias bytes and the intentionally developed helper version are not retroactively upgraded. Current review hashes are not historical timing proofs; exploratory reads preceded the script ledger. Current-versus-sealed context changes are explicit in `completed-checks.json` and `protected-hashes.json`.\n\nThe proposal's old 453 baseline is historical, not current. Acceptance is strict resolved-class-structure-v1 structural evidence, not original source text, JVM verification, runtime/linking/behavior, full-client build, network/native or visual parity. No target/client execution, Git, delegation, downloads, sealed-tree changes or background jobs. All new writes are under this review directory.\n\n`accepted-classes.json` joins exact complete source versions, compiler/native references, report JSON pointers, original/final archives, per-stage member hashes and classifications. `completed-checks.json` contains independent observations; `result.json` and `protected-hashes.json` retain qualifications. `inventory.json` is the terminal write and excludes only itself.\n'''
    (OUT/'RESULT.md').write_text(text,encoding='utf-8')
    # End-of-review observation; hashes are not presented as original execution-time pins.
    rows=[]
    for row in list(observations.values()):
        p=path(row['resolved_path']); h=ref(p)['sha256']; assert h==row['sha256']
        rows.append(dict(row,terminal_sha256=h,current_review_bytes_unchanged=True))
    save('protected-hashes.json',dict(schema='independent-review-current-observations-v1',timing_qualification='Current read/check/end observations only, not historical before-use or first-read proof; earlier exploratory reads explicitly disclosed.',files=rows,review_inputs_unchanged=True,historical_protection=ref(NATIVE/'protected-hashes.json'),historical_external_unchanged=False,historical_measurement_inputs_unchanged=True,historical_context_drift=historical_protection['nonOwnedContextDrift'],current_vs_sealed_drift=current_drift,historical_timing_categories=historical_protection['timingCategoryCounts'],historical_unavailable_environment_paths=historical_protection['unavailableEnvironmentPaths']))
    artifacts=[]
    for p in sorted(OUT.rglob('*')):
        if p.is_file() and p.name!='inventory.json': artifacts.append(dict(path=rel(p),sha256=digest(p.read_bytes()),bytes=p.stat().st_size))
    save('inventory.json',dict(schema='independent-review-terminal-inventory-v1',sealed_at_utc=now(),excludes_only=rel(OUT/'inventory.json'),artifact_count=len(artifacts),files=artifacts,new_ordinary=1,new_adapted=1,complete_source_units=2,background_writes=False))
    print(json.dumps(dict(status='ACCEPTED_WITH_HISTORICAL_PROTECTION_QUALIFICATIONS',ordinary=1,adapted=1,source_units=2,checks=len(checks),inventory_sha256=digest((OUT/'inventory.json').read_bytes()),current_context_drift=current_drift)))

if __name__=='__main__': main()
