"""Bounded, offline HUD feature compilation receipts; never loads target classes."""
import csv
import datetime
import difflib
import hashlib
import io
import json
import pathlib
import re
import subprocess
import struct
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/hud-modules-v7-proof'
J17 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA, JAVAC, JAVAP = J21/'bin/java.exe', J17/'bin/javac.exe', J17/'bin/javap.exe'
BASE = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
FEATURE = BASE + '/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
LEAF = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
MODULES = {'clock':'OOOIOHCCCRHHIIRHHIORRIOIRORICO', 'combo':'RRHICHRIRRRCORIIIOICHIOIROCCRO', 'playtime':'IHCIOIHHOIIRHHRCCCICOHCCRHOHCI'}
OWNERS = {k:FEATURE+v+'/'+LEAF for k,v in MODULES.items()}
ACTIVE = ['combo','playtime']
DOC = ROOT/'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v7.md'
TOOLDIR = ROOT/'fabric-mod/tools/deobfuscation'
TOOLS = [TOOLDIR/(n+'.java') for n in ['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]
TOOLS += [ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
DEPS = [ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar','lombok-1.18.30.jar']]
ASM = ';'.join(str(p) for p in DEPS[:4])
CP = str(BUILD/'tools')+';'+ASM

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha_bytes(b): return hashlib.sha256(b).hexdigest()
def sha(p):
    with pathlib.Path(p).open('rb') as f: return hashlib.file_digest(f,'sha256').hexdigest()
def rel(p):
    p=pathlib.Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def rec(p):
    p=pathlib.Path(p); return {'path':rel(p),'sha256':sha(p),'bytes':p.stat().st_size}
def write(p,b):
    p=pathlib.Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    with p.open('xb') as f: f.write(b.encode('utf-8') if isinstance(b,str) else b)
def save(p,v): write(p,json.dumps(v,indent=2,ensure_ascii=True)+'\n')
def load(p): return json.loads(pathlib.Path(p).read_text(encoding='utf-8-sig'))
def files(p): return sorted(x for x in pathlib.Path(p).rglob('*') if x.is_file())

def pin(paths, timing='before first substantive consumption'):
    p=EV/'protected-before.json'
    j=load(p) if p.exists() else {'schema':'hud-modules-v7-protection-v1','initialTiming':'After initial read-only inspection, before target compiler, transformation, oracle or candidate generation.','records':[]}
    old={r['path']:r for r in j['records']}
    for pth in paths:
        for f in files(pth) if pathlib.Path(pth).is_dir() else [pathlib.Path(pth)]:
            r=rec(f)
            if r['path'] in old:
                assert old[r['path']]['sha256']==r['sha256'], 'protected drift '+r['path']
            else: old[r['path']]={**r,'capturedUtc':now(),'timing':timing}
    j['records']=sorted(old.values(),key=lambda r:r['path'])
    p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(j,indent=2)+'\n',encoding='utf-8')

def run(name,exe,args,inputs=(),allowed=(0,),kind='offline'):
    p=EV/'commands'/name
    assert not p.with_suffix('.command.json').exists(), 'refuse replay '+name
    native=[pathlib.Path(exe),*map(pathlib.Path,inputs)]
    # Self-authored sources/specs are stage-pinned, not misrepresented as sealed inputs.
    pin([p for p in native if not p.is_relative_to(OWN) and not p.is_relative_to(BUILD)])
    save(p.with_suffix('.command.json'),{'cwd':rel(ROOT),'executable':rec(exe),'argv':[str(a) for a in args],
         'inputs':[rec(p) for p in native[1:]],'driver':rec(__file__),'startedUtc':now(),'kind':kind,'targetClassLoading':False})
    r=subprocess.run([str(exe),*map(str,args)],cwd=ROOT,capture_output=True,timeout=240)
    write(p.with_suffix('.stdout.log'),r.stdout); write(p.with_suffix('.stderr.log'),r.stderr)
    save(p.with_suffix('.result.json'),{'exitCode':r.returncode,'finishedUtc':now(),'stdout':rec(p.with_suffix('.stdout.log')),'stderr':rec(p.with_suffix('.stderr.log'))})
    print(name,'exit',r.returncode,flush=True)
    assert r.returncode in allowed, r.stderr.decode('utf-8','replace')
    return r.returncode

def checked_zip(p):
    z=zipfile.ZipFile(p); names=z.namelist()
    assert len(names)==len(set(names)), 'duplicate entries'
    assert len([n.lower() for n in names if n.endswith('.class')])==len(set(n.lower() for n in names if n.endswith('.class'))), 'case ambiguity'
    assert not any(n.startswith('META-INF/versions/') and n.endswith('.class') for n in names), 'multi-release ambiguity'
    assert not any(n.startswith('/') or '..' in n.split('/') or '\\' in n for n in names), 'unsafe entry'
    return z

def init():
    assert not BUILD.exists() and not (EV/'protected-before.json').exists()
    prior=['fps-neighbors-v6/work.py','fps-v2/alias-experiment/README.md','fps-v2/alias-experiment/spec.properties','hud-editor-v6/RESULT.md','hud-editor-v6/tools/workflow.cjs','hud-editor-v6/namespace-02.json','cycle-v7-coordination/README.md','cycle-index-v6/class-index.json']
    paths=[ROOT/'lunar-original.jar',*TOOLS,*DEPS,pathlib.Path(sys.executable)]
    paths += [ROOT/'decompiled/roundtrip-candidates'/p for p in prior]
    paths += [ROOT/'fabric-mod/docs/generated'/p for p in ['native-module-traces.json','native-module-traces.csv','module-options.csv']]
    paths += [ROOT/'fabric-mod/tools/deobfuscation/NATIVE-MODULES.md']
    paths += [ROOT/'fabric-mod/docs/deobfuscation/roundtrip'/p for p in ['SIXTH-CYCLE.md','fps-neighbors-v6.md','hud-editor-v6.md','coordinates-v6.md','coordinates-v5.md']]
    for mod in MODULES:
        paths += [ROOT/('decompiled/render-complete/'+form)/(OWNERS[mod]+'.java') for form in ['raw','readable']]
    for j in [J17,J21]: paths += [j/p for p in ['bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','release']]
    pin(paths,'initial before substantive work; earlier read-only inspection disclosed')
    assert sha(ROOT/'lunar-original.jar')=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS[1])=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    BUILD.mkdir(parents=True)
    base=load(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')
    assert (base['summary']['ordinary'],base['summary']['adapted'],base['summary']['total'])==(204,126,330)
    baseline={c['entry'] for c in base['classes']}; assert len(baseline)==330
    with (ROOT/'fabric-mod/docs/generated/native-module-traces.csv').open(encoding='utf-8-sig',newline='') as f: inventory=list(csv.DictReader(f))
    holders={r['optionHolder'].replace('.','/')+'.class' for r in inventory}; assert len(holders)==92
    with checked_zip(ROOT/'lunar-original.jar') as z:
        all_entries=z.namelist(); selected=[]
        for mod,owner in OWNERS.items():
            closure=sorted(e for e in all_entries if e==owner+'.class' or e.startswith(owner+'$') and e.endswith('.class'))
            assert closure==[owner+'.class'], (mod,closure)
            assert not set(closure)&(baseline|holders)
            row=next(r for r in inventory if r['moduleId']==mod)
            assert row['source']==owner+'.java'
            selected.append({'module':mod,'owner':owner,'closure':[{'entry':e,'sha256':sha_bytes(z.read(e))} for e in closure],'inventory':row})
    save(EV/'selection.json',{'frozenBaseline':{'ordinary':204,'adapted':126,'union':330},'historicalHolders':sorted(holders),'selected':selected,'overlap':[],
         'excluded':'All FPS/Coordinates and accepted helpers; HUD editor/layout/context; input/delivery/keybinds; generic framework; render resource/math; Apollo.',
         'hypothesisBudget':{'material':3,'optionalCompletePassingFinalSubset':1},'initialReadOnlyInspection':['coordination README','original inventory and selected raw sources','prior FPS/HUD/Coordinates dispositions and read-only workflow examples'],
         'oldExperimentsReplayed':False,'historicalConfigurationJsonl':'unavailable; not reconstructed'})
    save(EV/'environment.json',{'python':sys.version,'executable':rec(sys.executable),'platform':sys.platform,'workingDirectory':rel(ROOT),'date':'2026-11-29','setupInspection':'py -0p and Get-Command; no target process executed'})
    run('01-java-version',JAVA,['-version'])
    run('02-javac-version',JAVAC,['-version'])
    run('03-tools-compile',JAVAC,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',ASM,'-d',BUILD/'tools',*TOOLS],[*TOOLS,*DEPS],kind='helper-compiler')
    run('04-original-feature-javap',JAVAP,['-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',*[o.replace('/','.') for o in OWNERS.values()]],[ROOT/'lunar-original.jar'])

def setup():
    save(EV/'selection-update.json',{'supersedes':'selection.json target list only; initial inspection retained',
         'activeModules':ACTIVE,'excludedClock':{'owner':OWNERS['clock'],'reason':'New original javap discovery: unsupported method RuntimeInvisibleTypeAnnotations at log lines 448-450. No target compile or oracle attempt; not counted.',
         'witness':rec(EV/'commands/04-original-feature-javap.stdout.log')}})
    with checked_zip(ROOT/'lunar-original.jar') as z:
        owners={n[:-6] for n in z.namelist() if n.endswith('.class')}
        canonical={o.replace('/','.').replace('$','.'):o for o in owners}
        refs={OWNERS[m] for m in ACTIVE}; raw_sources={}
        for mod in ACTIVE:
            owner=OWNERS[mod]
            p=ROOT/'decompiled/render-complete/raw'/(owner+'.java'); text=p.read_text(encoding='utf-8')
            raw_sources[mod]=text
            for token in re.findall(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*',text):
                while '.' in token:
                    if token in canonical: refs.add(canonical[token]); break
                    token=token.rsplit('.',1)[0]
        prefixes=sorted({o for r in refs for o in owners if r.startswith(o+'/')})
        assert not set(prefixes)&set(OWNERS.values())
        aliases=[{'original':o,'temporary':'recovery/hudmodules/v7/c'+str(i)+'/'+o.rsplit('/',1)[-1],'originalClassSha256':sha_bytes(z.read(o+'.class'))} for i,o in enumerate(prefixes)]
        native=BASE+'/'+LEAF
        config={'schemaVersion':1,'originalJarSha256':sha(ROOT/'lunar-original.jar'),'aliases':aliases,'visibility':[{'owner':native,'name':'RRHOIIORCCIIIOHRICCCOIRCCORIII','descriptor':'()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;','expectedOriginalClassSha256':sha_bytes(z.read(native+'.class'))}]}
    save(OWN/'namespace.json',config)
    mapping={a['original']:a['temporary'] for a in aliases}
    patches=[]
    for mod,text in raw_sources.items():
        owner=OWNERS[mod]; source=ROOT/'decompiled/render-complete/raw'/(owner+'.java')
        write(OWN/'source-inputs'/(owner+'.java'),source.read_bytes())
        def replace(m):
            whole=token=m[0]
            while '.' in token:
                if token in canonical:
                    o=canonical[token]
                    return mapping[o].replace('/','.').replace('$','.')+whole[len(token):] if o in mapping else whole
                token=token.rsplit('.',1)[0]
            return whole
        out='\n'.join(line if line.lstrip().startswith('package ') else re.sub(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*',replace,line) for line in text.split('\n'))
        # Parent is CFR's unresolved generic placeholder: javap descriptors bind the real lambda parameter.
        out=re.sub(r'\(Parent ([A-Za-z0-9_]+)\)',r'(\1)',out)
        dest=OWN/'sources-01'/(owner+'.java'); write(dest,out)
        patches.append({'module':mod,'source':rec(source),'snapshot':rec(OWN/'source-inputs'/(owner+'.java')),'candidate':rec(dest),
                        'changes':'Exact dependency aliases and omit CFR Parent lambda parameter placeholder for real target typing; LF byte snapshot recorded.',
                        'diff':''.join(difflib.unified_diff(text.splitlines(True),out.splitlines(True),fromfile='raw',tofile='sources-01'))})
    save(EV/'initial-source-repairs.json',patches)
    save(EV/'namespace-basis.json',{'aliases':[{'alias':a,'witnesses':sorted(r for r in refs if r.startswith(a['original']+'/'))} for a in aliases],
          'visibilityBasis':'Carried FPS-v2 exact NativeBase synthetic public bridge visibility for javac; source proof read-only, not replayed; candidate outputs never receive this flag change.'})
    run('05-namespace-view',JAVA,['-Xmx1024m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS[0]],[OWN/'namespace.json',ROOT/'lunar-original.jar',*TOOLS,*DEPS],kind='dependency-view')
    print('aliases',len(aliases),flush=True)

def strict(label,out):
    emitted=sorted(out.rglob('*.class'))
    if not emitted: return None
    report=EV/(label+'.strict-full.json')
    run(label+'-strict',JAVA,['-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',out,'--output',report],[ROOT/'lunar-original.jar',TOOLS[1],*emitted],allowed=(0,1),kind='strict-oracle')
    j=load(report); assert sorted(r['entry'] for r in j['results'])==[p.relative_to(out).as_posix() for p in emitted]
    print(label,{k:j[k] for k in ['selected','matched','mismatched','unresolved']},flush=True)
    if not j['unresolved']:
        run(label+'-facts',JAVA,['-Xmx768m','-cp',CP,'PipelineFacts',ROOT/'lunar-original.jar',out,EV/(label+'.facts.json'),label],[ROOT/'lunar-original.jar',*TOOLS,*emitted,*DEPS],kind='parse-only-facts')
    return j

def trial(label,source_dir,mods,hypothesis,extra=()):
    assert label in ['01','02','03','04-final'] and not (BUILD/('trial-'+label)).exists()
    p=BUILD/('trial-'+label); (p/'raw').mkdir(parents=True); (p/'empty-sourcepath').mkdir()
    sources=[OWN/source_dir/(OWNERS[m]+'.java') for m in mods]
    save(EV/('trial-'+label)/'hypothesis.json',{'hypothesis':hypothesis,'modules':mods,'sources':[rec(s) for s in sources],'allEmittedSelected':True})
    for s in sources: write(EV/('trial-'+label)/'source-snapshot'/s.relative_to(OWN/source_dir),s.read_bytes())
    classpath=[BUILD/'namespace/view.jar',DEPS[-1],*extra]
    code=run('trial-'+label+'-compile',JAVAC,['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-XDdeduplicateLambdas=false','-sourcepath',p/'empty-sourcepath','-classpath',';'.join(str(x) for x in classpath),'-d',p/'raw',*sources],[*sources,*classpath],allowed=(0,1),kind='target-compiler')
    emitted=sorted((p/'raw').rglob('*.class'))
    save(EV/('trial-'+label)/'emitted.json',{'exitCode':code,'classes':[{'entry':x.relative_to(p/'raw').as_posix(),**rec(x)} for x in emitted],'completeCompilerScope':True})
    if emitted:
        strict('trial-'+label+'-raw',p/'raw')
        run('trial-'+label+'-inverse',JAVA,['-Xmx768m','-cp',CP,'CompilationNamespaceView','restore','--config',OWN/'namespace.json','--input',p/'raw','--output',p/'inverse','--tool-source',TOOLS[0]],[OWN/'namespace.json',*emitted,*TOOLS,*DEPS],kind='candidate-inverse-types')
        strict('trial-'+label+'-inverse',p/'inverse/classes')

def declaration_refs(b):
    """Parse class declarations only; Code attributes remain opaque and unexecuted."""
    assert b[:4]==b'\xca\xfe\xba\xbe'
    p=8
    def u1():
        nonlocal p
        n=b[p]; p+=1; return n
    def u2():
        nonlocal p
        n=struct.unpack_from('>H',b,p)[0]; p+=2; return n
    def u4():
        nonlocal p
        n=struct.unpack_from('>I',b,p)[0]; p+=4; return n
    n=u2(); pool=[None]*n; i=1
    while i<n:
        t=u1()
        if t==1:
            l=u2(); pool[i]=b[p:p+l].decode('utf-8','replace'); p+=l
        elif t in (3,4): p+=4
        elif t in (5,6): p+=8; i+=1
        elif t in (7,8,16,19,20): pool[i]=u2()
        elif t in (9,10,11,12,17,18): p+=4
        elif t==15: p+=3
        else: raise ValueError(t)
        i+=1
    u2(); owner=pool[pool[u2()]]; sup=u2(); refs=set()
    if sup: refs.add(pool[pool[sup]])
    for _ in range(u2()): refs.add(pool[pool[u2()]])
    def types(s):
        refs.update(re.findall(r'L([^;<:]+)',s))
    def attrs():
        nonlocal p
        for _ in range(u2()):
            name=pool[u2()]; size=u4(); start=p
            if name=='Signature': types(pool[u2()])
            elif name=='Exceptions':
                for _ in range(u2()): refs.add(pool[pool[u2()]])
            p=start+size
    for _ in range(2):
        for _ in range(u2()):
            u2(); u2(); types(pool[u2()]); attrs()
    attrs(); assert p==len(b)
    return owner,refs

def dependency_view():
    donor=ROOT/'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar'
    pin([donor,ROOT/'decompiled/roundtrip-candidates/hud-editor-v6/tools/third.cjs'], 'before new exact-entry dependency view; historical discovery path inspected read-only')
    roots=['it/unimi/dsi/fastutil/booleans/Boolean2ObjectFunction']
    selected={}; edges={}; external=set(); queue=list(roots)
    with checked_zip(donor) as z, checked_zip(BUILD/'namespace/view.jar') as v:
        available=set(z.namelist()); existing=set(v.namelist())
        while queue:
            owner=queue.pop()
            if owner in selected: continue
            entry=owner+'.class'; assert entry in available
            assert owner.startswith('it/unimi/dsi/fastutil/') and entry not in existing, 'unexpected/duplicate owner'
            b=z.read(entry); actual,refs=declaration_refs(b); assert actual==owner
            selected[owner]=b; edges[owner]=sorted(refs)
            for ref in refs:
                if ref+'.class' in available: queue.append(ref)
                else: external.add(ref)
        out=OWN/'dependencies/fastutil-declarations-view.jar'; out.parent.mkdir(parents=True,exist_ok=True)
        assert not out.exists()
        with zipfile.ZipFile(out,'x',compression=zipfile.ZIP_DEFLATED) as dest:
            for o,b in sorted(selected.items()): dest.writestr(o+'.class',b)
        with checked_zip(out) as readback:
            assert set(readback.namelist())=={o+'.class' for o in selected}
            for o,b in selected.items(): assert readback.read(o+'.class')==b
    save(EV/'dependency-view.json',{'donor':rec(donor),'view':rec(out),'roots':roots,'policy':'Transitive superclass/interface, field/method descriptor, Signature and declared exception closure within the donor. Opaque Code; no instruction parsing/rewriting. Exact donor bytes, class entry = declared owner, namespace and cross-view collision guards.',
          'owners':[{'entry':o+'.class','sha256':sha_bytes(b),'references':edges[o]} for o,b in sorted(selected.items())],
          'externalReferences':sorted(external),'duplicates':[],'multiRelease':[],'dependenciesCountedAsSources':False})
    # Fresh rejection controls exercise new parser/archive guard conditions, not target trials.
    results=[]
    for label,entries in [('duplicate',[('a.class',b'x'),('a.class',b'x')]),('multi-release',[('META-INF/versions/17/a.class',b'x')]),('unsafe',[('../a.class',b'x')]),('case-ambiguity',[('a.class',b'x'),('A.class',b'x')])]:
        p=BUILD/(label+'-guard.zip')
        import warnings
        with warnings.catch_warnings():
            warnings.simplefilter('ignore')
            with zipfile.ZipFile(p,'x') as z:
                for name,b in entries: z.writestr(name,b)
        try: checked_zip(p)
        except AssertionError as e: results.append({'control':label,'rejected':True,'reason':str(e)})
        else: raise AssertionError('guard accepted '+label)
    for label,b in [('truncated',b'\xca\xfe\xba\xbe'),('bad-magic',b'not a class')]:
        try: declaration_refs(b)
        except (AssertionError,struct.error,IndexError) as e: results.append({'control':label,'rejected':True,'reason':type(e).__name__})
        else: raise AssertionError('parser accepted '+label)
    save(EV/'dependency-view-controls.json',{'results':results,'unchangedDonor':rec(donor),'targetClassesExecuted':False})
    print('selected exact dependency owners',len(selected),flush=True)

def names(label):
    facts=load(EV/('trial-'+label+'-inverse.facts.json'))
    inp=BUILD/('trial-'+label)/'inverse/classes'; out=BUILD/('trial-'+label)/'named'
    spec=['synthetic-method-names-v1']; mappings=[]
    for r in facts['results']:
        owner=r['entry'][:-6]; spec.append('\t'.join(['class',owner,sha(inp/r['entry'])]))
        old={}; new={}
        for d in r['allDifferences']:
            if d['fact'].startswith('method/') and d['fact'].endswith('/declaration'):
                name,descriptor=json.loads(d['fact'][7:-12])
                for key,dest in [('baseline',old),('candidate',new)]:
                    flags=int(d[key]) if d.get(key) is not None else None
                    if flags is not None and flags&0x1000:
                        assert descriptor not in dest, 'ambiguous synthetic descriptor'
                        dest[descriptor]=(name,flags)
        assert old.keys()==new.keys()
        for descriptor,(original_name,access) in sorted(old.items()):
            candidate_name,candidate_access=new[descriptor]; assert candidate_access==access
            assert candidate_name.startswith('lambda$') and candidate_name!=original_name
            spec.append('\t'.join(['method',owner,candidate_name,original_name,descriptor,f'{access:04x}']))
            mappings.append({'owner':owner,'descriptor':descriptor,'originalName':original_name,'candidateName':candidate_name,'access':access,
                             'basis':'Unique original/candidate synthetic declaration with exact identical descriptor and access in full unchanged-oracle facts; complete retained original javap supplies typed bootstrap witnesses.'})
    specpath=OWN/('method-names-'+label+'.tsv'); write(specpath,'\n'.join(spec)+'\n')
    save(EV/('trial-'+label+'-method-name-basis.json'),{'mappings':mappings,'facts':rec(EV/('trial-'+label+'-inverse.facts.json')),'originalWitness':rec(EV/'commands/04-original-feature-javap.stdout.log')})
    run('trial-'+label+'-names',JAVA,['-Xmx768m','-cp',CP,'RestoreSyntheticMethodNames',inp,specpath,out,EV/('trial-'+label+'-names.audit.json')],[specpath,*files(inp),TOOLS[2],*DEPS],kind='candidate-synthetic-names')
    strict('trial-'+label+'-named',out)

def prune(label,repair=False):
    inp=BUILD/('trial-'+label)/'named'; out=BUILD/('trial-'+label)/'pruned'
    spec=OWN/('prune-input-'+label+'.tsv')
    if not repair: write(spec,'# prune-dead-frame-locals-input-v1\n'+''.join(sha(p)+'\t'+p.relative_to(inp).as_posix()+'\n' for p in files(inp)))
    report=BUILD/('trial-'+label)/'prune.audit.json'
    run('trial-'+label+('-prune-path-repaired' if repair else '-prune'),JAVA,['-Xmx768m','-cp',CP,'PruneDeadFrameLocals','--input',inp,'--expect-input',spec,'--source',TOOLS[3],'--encoding','compact','--output',out,'--report',report],[spec,*files(inp),TOOLS[3],*DEPS],allowed=(0,2),kind='candidate-frame-prune')
    if report.exists(): write(EV/('trial-'+label+'-prune.audit.json'),report.read_bytes())
    if not out.exists(): return
    strict('trial-'+label+'-pruned',out)
    run('trial-'+label+'-prune-preservation',JAVA,['-Xmx768m','-cp',CP,'PipelineFacts',inp,out,EV/('trial-'+label+'-prune-preservation.facts.json'),'candidate-frame-preservation'],[*files(inp),*files(out),*TOOLS,*DEPS],kind='parse-only-preservation')
    assert all(d['fact'].endswith('/StackMapTable') for r in load(EV/('trial-'+label+'-prune-preservation.facts.json'))['results'] for d in r['allDifferences'])

if __name__=='__main__':
    action=sys.argv[1]
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    if action=='init': init()
    elif action=='setup': setup()
    elif action=='trial01': trial('01','sources-01',ACTIVE,'Two new direct feature modules Combo/Playtime; genuine namespace view, exact NativeBase visibility, CFR Parent target typing; javac17 and complete one-class closures. Clock excluded before compilation after new annotation discovery.')
    elif action=='dependency-view': dependency_view()
    elif action=='trial02': trial('02','sources-01',ACTIVE,'Supply genuine local exact-entry fastutil declaration closure for missing Boolean2ObjectFunction; same new feature sources, no original instruction/metadata graft.',[OWN/'dependencies/fastutil-declarations-view.jar'])
    elif action=='names02': names('02')
    elif action=='prune02': prune('02')
    elif action=='prune02-path-repaired': prune('02',True)
    else: raise ValueError(action)
