"""Bounded offline lifecycle/settings v6 evidence driver. Never loads target code."""
from pathlib import Path
import hashlib, json, os, shutil, struct, subprocess, sys, zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/lifecycle-settings-v6-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v6.md'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
RAW = ROOT / 'decompiled/render-complete/raw'
P = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
S = P + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')

def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1048576), b''): h.update(b)
    return h.hexdigest()

def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()

def pin(p):
    return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)

def read(p): return json.loads(Path(p).read_text(encoding='utf-8'))

def save(p, data):
    p = Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(data, f, indent=2); f.write('\n')

def text(p, data):
    p = Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: f.write(data)

def checked(pins):
    for p in pins:
        assert sha(ROOT / p['path']) == p['sha256'], 'Protected input drift: ' + p['path']

def command(label, argv, inputs=(), allowed=(0,), role='tool'):
    receipt = EV / 'commands' / (label + '.json')
    assert not receipt.exists(), 'Refusing completed or uncertain command replay: ' + label
    argv = list(map(str, argv))
    r = dict(status='STARTED', role=role, command=argv, cwd=rel(ROOT), inputs=[pin(p) for p in inputs])
    save(receipt, r)
    try:
        c = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
        r.update(status='COMPLETED', exit_code=c.returncode,
                 stdout=c.stdout.decode('utf-8', errors='replace'), stderr=c.stderr.decode('utf-8', errors='replace'))
    except Exception as e:
        r.update(status='INTERRUPTED', error=str(e))
        receipt.write_text(json.dumps(r, indent=2)+'\n', encoding='utf-8')
        raise
    receipt.write_text(json.dumps(r, indent=2)+'\n', encoding='utf-8')
    checked(r['inputs'])
    print(label, 'exit='+str(c.returncode), (r['stdout']+r['stderr'])[-1800:], flush=True)
    assert c.returncode in allowed, label + ' failed; inspect receipt'
    return r

def class_metadata(b):
    """Read class/member/Code attribute names as inert bytes; no class loading."""
    at = 8
    def u1():
        nonlocal at
        x=b[at]; at+=1; return x
    def u2():
        nonlocal at
        x=struct.unpack_from('>H',b,at)[0]; at+=2; return x
    def u4():
        nonlocal at
        x=struct.unpack_from('>I',b,at)[0]; at+=4; return x
    cp = [None] * u2(); i=1
    while i<len(cp):
        t=u1()
        if t==1:
            n=u2(); cp[i]=b[at:at+n].decode('utf-8', errors='replace'); at+=n
        elif t in (3,4): at+=4
        elif t in (5,6): at+=8; i+=1
        elif t in (7,8,16,19,20): at+=2
        elif t in (9,10,11,12,17,18): at+=4
        elif t==15: at+=3
        else: raise ValueError(t)
        i+=1
    attrs=[]
    def attributes(scope):
        nonlocal at
        for _ in range(u2()):
            name=cp[u2()]; n=u4(); end=at+n
            attrs.append(dict(scope=scope, name=name, length=n))
            if name=='Code':
                at+=4; size=u4(); at+=size
                count=u2(); at+=8*count
                attributes(scope+'/Code')
                assert at==end
            at=end
    at+=6; count=u2(); at+=2*count
    for category in ('field','method'):
        for _ in range(u2()):
            access=u2(); name=cp[u2()]; desc=cp[u2()]
            attributes(category+':'+name+desc)
    attributes('class')
    assert at==len(b)
    return dict(sha256=hashlib.sha256(b).hexdigest(), attributes=attrs,
                unsupported=[a for a in attrs if a['name'] in ('RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','Record')])

def baseline():
    ordinary=read(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json')
    manual=read(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json')
    adapted=read(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')
    return ordinary,manual,adapted

def setup():
    assert not EV.exists() and not BUILD.exists()
    EV.mkdir(); BUILD.mkdir(parents=True)
    roots=[ROOT/('decompiled/roundtrip-candidates/lifecycle'+v) for v in ('','-v2','-v3','-v4','-v5')]
    roots += [ROOT/'decompiled/roundtrip-candidates/module-behavior-v5', ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5']
    files=set()
    for r in roots:
        if r.exists(): files.update(p for p in r.rglob('*') if p.is_file())
    docs=['FIFTH-CYCLE','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','module-behavior-v5','dependency-inputs-v5']
    files.update(ROOT/('fabric-mod/docs/deobfuscation/roundtrip/'+n+'.md') for n in docs)
    files.add(ROOT/'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md')
    files.update(p for p in (RAW/P).rglob('*.java') if len(p.relative_to(RAW/P).parts)<=2)
    prior=read(ROOT/'decompiled/roundtrip-candidates/lifecycle-v5/evidence/inputs.json')
    for k in ('dependencies','asm','executables'):
        checked(prior[k]); files.update(ROOT/p['path'] for p in prior[k])
    for name in ('OriginalSourceCompiler','RecoveredClassVerifier','PruneDeadFrameLocals','CompilationNamespaceView','RestoreSyntheticMethodNames'):
        files.add(TOOLS/(name+'.java'))
    files.add(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')
    for j in (J17,J21):
        files.update(j/n for n in ('release','lib/modules','lib/jrt-fs.jar','bin/server/jvm.dll'))
    assert sha(ROOT/'lunar-original.jar')=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS/'RecoveredClassVerifier.java')=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    save(EV/'protected-before.json', dict(roots=[rel(p) for p in roots if p.exists()], files=[pin(p) for p in sorted(files)]))
    save(EV/'inputs.json', prior)
    ordinary,manual,adapted=baseline()
    os_=set(ordinary['ordinary_entries']); ad_={p['entry'] for p in adapted['classes']}
    assert len(os_)==192 and len(ad_)==41 and not os_&ad_
    save(EV/'baseline-counts.json', dict(ordinary=192, adapted=41, union=233, manual_index=manual,
         ordinary_index=pin(ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'),
         adapted_index=pin(ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')))
    rows=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        entries=jar.namelist()
        for f in sorted((RAW/P).rglob('*.java')):
            if len(f.relative_to(RAW/P).parts)>2: continue
            owner=f.relative_to(RAW).as_posix()[:-5]
            selected=sorted(e for e in entries if e==owner+'.class' or (e.startswith(owner+'$') and e.endswith('.class')))
            rows.append(dict(source=pin(f), owner=owner, entries=[dict(entry=e, accepted_ordinary=e in os_, accepted_adapted=e in ad_, **class_metadata(jar.read(e))) for e in selected]))
    save(EV/'neighbor-preflight.json', rows)
    for r in rows:
        print(r['owner'][len(P)+1:], [(e['entry'].split('/')[-1],e['accepted_ordinary'],e['accepted_adapted'],[a['name'] for a in e['unsupported']]) for e in r['entries']])
    print('Protected',len(files),'files; no compiler or oracle invoked.')

def cp():
    return os.pathsep.join([str(BUILD/'tools')]+[str(ROOT/r['path']) for r in read(EV/'inputs.json')['asm']])

def prepare():
    checked(read(EV/'protected-before.json')['files']); checked(read(EV/'protected-extra-before.json')['files'])
    preflight=read(EV/'dynamic-preflight.json')
    units=[r['source']['path'].removeprefix('decompiled/render-complete/raw/') for r in preflight['units']]
    assert len(units)==4 and all(not e['unsupported'] for r in preflight['units'] for e in r['entries'])
    os_,_,ad_=baseline(); accepted=set(os_['ordinary_entries'])|{r['entry'] for r in ad_['classes']}
    assert not {n[:-5]+'.class' for n in units}&accepted
    aliases=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        for i,n in enumerate(preflight['class_package_collisions']):
            aliases.append(dict(original=n,temporary='lifecyclev6/compiler/view'+str(i)+'/'+n.rsplit('/',1)[-1],
                originalClassSha256=hashlib.sha256(z.read(n+'.class')).hexdigest()))
    save(OWN/'namespace.json',dict(schemaVersion=1,originalJarSha256=sha(ROOT/'lunar-original.jar'),aliases=aliases,visibility=[]))
    provenance=[]
    for n in units:
        source=RAW/n; dst=OWN/'sources'/n
        dst.parent.mkdir(parents=True,exist_ok=True); shutil.copyfile(source,dst)
        variant=source.read_text(encoding='utf-8')
        changes=[]
        for a in aliases:
            old='import '+a['original'].replace('/','.')+';'
            new='import '+a['temporary'].replace('/','.')+';'
            if old in variant:
                variant=variant.replace(old,new); changes.append(dict(old=old,new=new))
        c=OWN/'compiler-sources/trial-01'/n; text(c,variant)
        provenance.append(dict(raw=pin(source),source=pin(dst),compiler_source=pin(c),raw_source_byte_identical=True,
            changes=changes,reason='Only exact native-contract import is rebound to the compiler namespace; inverse restoration returns all typed references. No executable source edits.'))
    save(EV/'source-provenance.json',provenance)
    save(OWN/'selection.json',dict(schema='lifecycle-settings-v6-adapted-selection-v1',sources=units,
        selectedEntries=[n[:-5]+'.class' for n in units],classification='source-derived-adapted',
        new_hypothesis='New complete setting enumeration and dynamic enabled-subscription four-unit closure; supported original attributes. Existing reversible namespace view, exact synthetic callback names and candidate-only compact dead-frame pruning.',
        maximum_new_target_trials=3,maximum_final_new_complete_subset=1,
        excluded=['accepted keybind/panel settings','annotation-only subscription/controller/native base','configuration store/dispatcher/migrations','input-owned helpers']))
    for label,exe in [('javac17-version',J17/'bin/javac.exe'),('java17-version',J17/'bin/java.exe'),('java21-version',J21/'bin/java.exe')]:
        command(label,[exe,'-version'],[exe],role='version')
    helpers=[TOOLS/(n+'.java') for n in ('CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals')]
    asm=[ROOT/r['path'] for r in read(EV/'inputs.json')['asm']]
    (BUILD/'tools').mkdir(); (BUILD/'empty-sourcepath').mkdir()
    command('compile-unchanged-tools',[J17/'bin/javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none',
        '-classpath',os.pathsep.join(map(str,asm)),'-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools']+helpers,
        helpers+asm+[J17/'bin/javac.exe'],role='helper-compile')
    save(EV/'helper-class-inventory.json',[pin(p) for p in sorted((BUILD/'tools').rglob('*.class'))])
    command('build-namespace-view',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'CompilationNamespaceView','build-view',
        '--config',OWN/'namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS/'CompilationNamespaceView.java'],
        [OWN/'namespace.json',ROOT/'lunar-original.jar',TOOLS/'CompilationNamespaceView.java'],role='compiler-namespace-view')
    for name in ('summary.json','artifacts.json'):
        shutil.copyfile(BUILD/'namespace'/name,EV/('namespace-'+name))
    with zipfile.ZipFile(OWN/'namespace-audit.zip','x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        z.write(BUILD/'namespace/audit.jsonl','audit.jsonl')
    with zipfile.ZipFile(OWN/'namespace-audit.zip') as z:
        assert z.testzip() is None and hashlib.sha256(z.read('audit.jsonl')).hexdigest()==sha(BUILD/'namespace/audit.jsonl')
    for i,n in enumerate(units):
        r=command('original-%02d-javap'%i,[J17/'bin/javap.exe','-v','-p','-c','-s','-classpath',ROOT/'lunar-original.jar',n[:-5].replace('/','.')],
             [J17/'bin/javap.exe',ROOT/'lunar-original.jar'],role='disassembly')
        text(EV/'disassembly'/('original-%02d.txt'%i),r['stdout'])
    print('New four-unit closure prepared; no target-source compiler invoked.')

def verify(label,classes):
    files=sorted(classes.rglob('*.class'))
    assert files
    full=BUILD/(label+'-strict-full.json')
    command(label+'-strict',[J21/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier',
        '--original',ROOT/'lunar-original.jar','--recompiled',classes,'--output',full],
        [TOOLS/'RecoveredClassVerifier.java',ROOT/'lunar-original.jar']+files,allowed=(0,1),role='strict-oracle')
    r=read(full)
    assert sorted(p.relative_to(classes).as_posix() for p in files)==sorted(x['entry'] for x in r['results'])
    assert r['selected']==len(files)
    r.pop('original_only',None); r['full_report']=pin(full); r['every_emitted_class_selected']=True
    save(EV/(label+'-strict.json'),r)
    print(label,{k:r[k] for k in ('selected','matched','mismatched','unresolved')},flush=True)

def trial01():
    checked(read(EV/'protected-before.json')['files']); checked(read(EV/'protected-extra-before.json')['files'])
    selection=read(OWN/'selection.json'); sources=[OWN/'compiler-sources/trial-01'/n for n in selection['sources']]
    raw=BUILD/'trial-01/raw'; raw.mkdir(parents=True,exist_ok=False)
    deps=[BUILD/'namespace/view.jar']+[ROOT/r['path'] for r in read(EV/'inputs.json')['dependencies'] if r['path']!='lunar-original.jar']
    argv=[J17/'bin/javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',
        '-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,deps)),'-d',raw]+sources
    command('trial-01-four-unit-compile',argv,sources+deps+[J17/'bin/javac.exe'],allowed=(0,1),role='target-source-compile')
    files=sorted(raw.rglob('*.class'))
    save(EV/'trial-01-emitted.json',dict(sources=[pin(p) for p in sources],emitted=[dict(entry=p.relative_to(raw).as_posix(),**pin(p)) for p in files],
        no_implicit_sources=True,target_loading=False))
    if files: verify('trial-01-raw',raw)
    else: return
    restored=BUILD/'trial-01/restoration'
    command('trial-01-inverse-types',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'CompilationNamespaceView','restore',
        '--config',OWN/'namespace.json','--input',raw,'--output',restored,'--tool-source',TOOLS/'CompilationNamespaceView.java'],
        files+[OWN/'namespace.json',TOOLS/'CompilationNamespaceView.java'],role='candidate-type-restoration')
    for name in ('summary.json','artifacts.json','audit.jsonl'):
        shutil.copyfile(restored/name,EV/('trial-01-restoration-'+name))
    verify('trial-01-restored',restored/'classes')
    for i,p in enumerate(sorted((restored/'classes').rglob('*.class'))):
        r=command('trial-01-restored-%02d-javap'%i,[J17/'bin/javap.exe','-v','-p','-c','-s',p],[J17/'bin/javap.exe',p],role='disassembly')
        text(EV/'disassembly'/('trial-01-restored-%02d.txt'%i),r['stdout'])

def archive():
    destination=OWN/'class-and-full-report-proof.zip'
    assert not destination.exists()
    sources=[]
    for p in sorted((BUILD/'trial-01').rglob('*.class')): sources.append((p,rel(p).removeprefix(rel(BUILD)+'/')))
    for p in sorted(BUILD.glob('*-strict-full.json')): sources.append((p,'reports/'+p.name))
    for p in sorted((BUILD/'tools').rglob('*.class')): sources.append((p,'helper-tool-classes/'+p.relative_to(BUILD/'tools').as_posix()))
    with zipfile.ZipFile(destination,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for p,n in sources: z.write(p,n)
    with zipfile.ZipFile(destination) as z:
        assert z.testzip() is None and sorted(z.namelist())==sorted(n for p,n in sources)
        for p,n in sources: assert hashlib.sha256(z.read(n)).hexdigest()==sha(p)
    save(EV/'proof-archive-members.json',dict(archive=pin(destination),files=[dict(archive_entry=n,**pin(p)) for p,n in sources]))
    print('Archived',len(sources),'class/report artifacts.')

def adapt01():
    folder=BUILD/'trial-01/restoration/classes'
    files=sorted(folder.rglob('*.class'))
    owner=S+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    rules=[('lambda$CROHIIIHCIROOIIIRHORHOIIHOICHO$1','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(L'+P+'/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;)Ljava/lang/Boolean;'),
           ('lambda$OHORCOOHROOOOIOOIHOOIRORIIHHHI$2','IHCOHRRHORHICOHICCOHOOROCRIRIH','()Ljava/lang/Boolean;')]
    spec=['synthetic-method-names-v1']
    for p in files: spec.append('\t'.join(['class',p.relative_to(folder).as_posix()[:-6],sha(p)]))
    for old,new,desc in rules: spec.append('\t'.join(['method',owner,old,new,desc,'1002']))
    text(OWN/'trial-01-synthetic-names.tsv','\n'.join(spec)+'\n')
    provenance=[]
    original=(EV/'disassembly/original-03.txt').read_text()
    candidate=(EV/'disassembly/trial-01-restored-01.txt').read_text()
    for old,new,desc in rules:
        assert old in candidate and new+':'+desc in original
        provenance.append(dict(owner=owner,old=old,new=new,descriptor=desc,access='0x1002',
            original_disassembly=pin(EV/'disassembly/original-03.txt'),candidate_disassembly=pin(EV/'disassembly/trial-01-restored-01.txt'),
            rationale='Exact private synthetic instance method and BootstrapMethods handle; source callback predicate has the same unique descriptor and receiver capture. Original code/frames never enter transformer.'))
    save(EV/'synthetic-name-provenance.json',provenance)
    named=BUILD/'trial-01/named'
    audit=EV/'trial-01-synthetic-name-audit.json'
    command('trial-01-restore-synthetic-names',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'RestoreSyntheticMethodNames',
        folder,OWN/'trial-01-synthetic-names.tsv',named,audit],files+[OWN/'trial-01-synthetic-names.tsv',TOOLS/'RestoreSyntheticMethodNames.java'],role='candidate-member-name-restoration')
    verify('trial-01-named',named)
    snapshot=EV/'trial-01-prune-input-snapshot.tsv'
    command('trial-01-frame-snapshot',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'PruneDeadFrameLocals','--snapshot','--input',named,'--report',snapshot],
        sorted(named.rglob('*.class'))+[TOOLS/'PruneDeadFrameLocals.java'],role='candidate-transform-snapshot')
    pruned=BUILD/'trial-01/pruned'
    command('trial-01-prune-compact',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'PruneDeadFrameLocals',
        '--input',named,'--expect-input',snapshot,'--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact',
        '--output',pruned,'--report',EV/'trial-01-frame-pruning.json'],
        sorted(named.rglob('*.class'))+[snapshot,TOOLS/'PruneDeadFrameLocals.java'],role='candidate-frame-pruning')
    verify('trial-01-pruned',pruned)
    for i,p in enumerate(sorted(pruned.rglob('*.class'))):
        r=command('trial-01-pruned-%02d-javap'%i,[J17/'bin/javap.exe','-v','-p','-c','-s',p],[J17/'bin/javap.exe',p],role='disassembly')
        text(EV/'disassembly'/('trial-01-pruned-%02d.txt'%i),r['stdout'])

def prune01():
    """Resume after the saved destination-policy rejection; no completed stage replay."""
    failed=read(EV/'commands/trial-01-frame-snapshot.json')
    assert failed['exit_code']==2 and 'destination must be below fabric-mod/build' in failed['stderr']
    assert not (EV/'trial-01-prune-input-snapshot.tsv').exists()
    assert not (BUILD/'trial-01/pruned').exists()
    named=BUILD/'trial-01/named'
    audit=read(EV/'trial-01-synthetic-name-audit.json')
    for r in audit['classes']: assert sha(named/r['entry'])==r['outputSha256']
    save(EV/'snapshot-destination-recovery.json',dict(failed_receipt=pin(EV/'commands/trial-01-frame-snapshot.json'),
        rejected_before_output=True,unexpected_output=False,unchanged_named_inputs=[pin(p) for p in sorted(named.rglob('*.class'))],
        correction='Write snapshot and report below the required owned build directory, then copy completed evidence durably. No tool change, compiler replay, or name/oracle replay.'))
    snapshot=BUILD/'trial-01/prune-input-snapshot.tsv'
    command('trial-01-frame-snapshot-build-destination',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'PruneDeadFrameLocals','--snapshot','--input',named,'--report',snapshot],
        sorted(named.rglob('*.class'))+[TOOLS/'PruneDeadFrameLocals.java'],role='candidate-transform-snapshot')
    pruned=BUILD/'trial-01/pruned'; report=BUILD/'trial-01/frame-pruning.json'
    command('trial-01-prune-compact',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'PruneDeadFrameLocals',
        '--input',named,'--expect-input',snapshot,'--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact',
        '--output',pruned,'--report',report],
        sorted(named.rglob('*.class'))+[snapshot,TOOLS/'PruneDeadFrameLocals.java'],role='candidate-frame-pruning')
    shutil.copyfile(snapshot,EV/'trial-01-prune-input-snapshot.tsv')
    shutil.copyfile(report,EV/'trial-01-frame-pruning.json')
    verify('trial-01-pruned',pruned)
    for i,p in enumerate(sorted(pruned.rglob('*.class'))):
        r=command('trial-01-pruned-%02d-javap'%i,[J17/'bin/javap.exe','-v','-p','-c','-s',p],[J17/'bin/javap.exe',p],role='disassembly')
        text(EV/'disassembly'/('trial-01-pruned-%02d.txt'%i),r['stdout'])

if __name__=='__main__':
    {'setup':setup,'prepare':prepare,'trial01':trial01,'adapt01':adapt01,'prune01':prune01,'archive':archive}[sys.argv[1]]()
