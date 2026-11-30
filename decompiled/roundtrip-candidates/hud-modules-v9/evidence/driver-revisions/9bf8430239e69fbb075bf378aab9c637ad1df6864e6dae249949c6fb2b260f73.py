"""Bounded static HUD recovery, assignment 5/15. Never imports client code."""
from pathlib import Path
import datetime, hashlib, json, os, subprocess, sys, time, zipfile
import re, struct, difflib, shutil

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/hud-modules-v9'
EVIDENCE = OWN / 'evidence'
PYTHON = Path(sys.executable)

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def save(path, value):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')

def pin(path, role='consumed static input', timing='before-content-use'):
    path = Path(path)
    if not path.is_absolute():
        path = ROOT / path
    resolved = path.resolve(strict=True)
    data = resolved.read_bytes()
    item = dict(observedUtc=now(), suppliedPath=str(path), resolvedPath=str(resolved),
                sha256=sha(data), length=len(data), role=role, timingCategory=timing)
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    with (EVIDENCE / 'pins.jsonl').open('a', encoding='utf-8') as f:
        f.write(json.dumps(item, ensure_ascii=False) + '\n')
    return data

def read(path, role='consumed static input'):
    return pin(path, role).decode('utf-8-sig')

def invoke(label, argv, role, inputs=()):
    commanddir = EVIDENCE / 'commands'
    commanddir.mkdir(parents=True, exist_ok=True)
    output = commanddir / label
    if output.with_suffix('.json').exists():
        raise RuntimeError('Refuse replay of completed invocation: ' + label)
    executable = Path(argv[0]).resolve(strict=True)
    revisions = EVIDENCE / 'driver-revisions'
    revisions.mkdir(parents=True, exist_ok=True)
    current = Path(__file__).read_bytes()
    snapshot = revisions / (sha(current) + '.py')
    if not snapshot.exists():
        snapshot.write_bytes(current)
    pin(executable, 'native executable', 'before-this-invocation')
    for path in inputs:
        pin(path, 'invocation input', 'before-this-invocation')
    start, tick = now(), time.perf_counter()
    p = subprocess.run([str(x) for x in argv], cwd=ROOT, capture_output=True)
    end, elapsed = now(), time.perf_counter() - tick
    output.with_suffix('.stdout.txt').write_bytes(p.stdout)
    output.with_suffix('.stderr.txt').write_bytes(p.stderr)
    receipt = dict(label=label, role=role, executable=str(executable), argv=[str(x) for x in argv],
                   cwd=str(ROOT), expandedArgfiles=[], startUtc=start, finishUtc=end,
                   elapsedSeconds=elapsed, exitCode=p.returncode, childExitKnown=True,
                   stdoutSha256=sha(p.stdout), stderrSha256=sha(p.stderr),
                   driverSha256=sha(Path(__file__).read_bytes()))
    save(output.with_suffix('.json'), receipt)
    print(json.dumps(dict(label=label, exitCode=p.returncode, elapsedSeconds=elapsed)), flush=True)
    return p

J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA, JAVAC, JAVAP = J21/'bin/java.exe', J17/'bin/javac.exe', J17/'bin/javap.exe'
TOOLDIR = ROOT/'fabric-mod/tools/deobfuscation'
TOOLS = [TOOLDIR/(n+'.java') for n in ['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]
TOOLS += [ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
ASMDEPS = [ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar']]
CP = ';'.join(str(p) for p in [BUILD/'tools',*ASMDEPS])
ACTIVE = ['2d-items','bossbar']

def checked_zip(path):
    z = zipfile.ZipFile(path)
    names = z.namelist()
    assert len(names) == len(set(names)), 'duplicate entries'
    classes = [n for n in names if n.endswith('.class')]
    assert len(classes) == len({n.casefold() for n in classes}), 'ambiguous class case'
    assert not any(n.startswith('META-INF/versions/') and n.endswith('.class') for n in names), 'multi-release classes'
    assert not any(n.startswith('/') or '..' in n.split('/') or '\\' in n for n in names), 'unsafe path'
    return z

def rec(path):
    path = Path(path)
    return dict(path=str(path.resolve()),sha256=sha(path.read_bytes()),length=path.stat().st_size)

def selected():
    return [r for r in json.loads((EVIDENCE/'reconnaissance.json').read_text()) if r['module'] in ACTIVE]

def init():
    assert not BUILD.exists()
    BUILD.mkdir(parents=True)
    for path in [*TOOLS,*ASMDEPS]:
        pin(path)
    for jdk in [J17,J21]:
        for part in ['bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','release']:
            pin(jdk/part, 'exact installed JDK implementation/platform', 'before-first-native-tool-use')
    reservations=json.loads(read('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'))
    with checked_zip(ROOT/'lunar-original.jar') as z:
        rows=[]
        for row in selected():
            owner=row['owner']
            closure=sorted(n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert owner not in reservations['reserved_owners']
            reserved={r['entry'] if isinstance(r,dict) else r for r in reservations['reserved_entries']}
            assert not set(closure)&reserved
            row['originalClosure']=[dict(entry=n,sha256=sha(z.read(n)),length=len(z.read(n))) for n in closure]
            rows.append(row)
        save(EVIDENCE/'selection.json',dict(selected=rows,baseline=reservations['confirmed'],allDisjointFromReservations=True,
            materialHypothesisBudget=3,optionalPreregisteredSubsetBudget=1,
            exclusions=['v8 HurtCam','v8 HitColor','v8 Momentum','v8 ReachDisplay','FPS','Coordinates','Combo','Playtime'],
            claim='Complete implementation source closures only; no runtime or behavioral assertion.'))
    assert invoke('01-java-version',[JAVA,'-version'],'tool runtime version').returncode==0
    assert invoke('02-javac-version',[JAVAC,'-version'],'target compiler version').returncode==0
    assert invoke('03-tools-compile',[JAVAC,'--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',';'.join(map(str,ASMDEPS)),'-d',BUILD/'tools',*TOOLS],
        'helper compiler',[*TOOLS,*ASMDEPS]).returncode==0
    owners=[]
    for row in rows:
        owners.extend(r['entry'][:-6].replace('/','.') for r in row['originalClosure'])
    assert invoke('04-original-selected-javap',[JAVAP,'-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',*owners],
        'static original bytecode witness',[ROOT/'lunar-original.jar']).returncode==0
    print('Selected complete closure',sum(len(r['originalClosure']) for r in rows))

def revise_selection():
    prior=json.loads((EVIDENCE/'selection.json').read_text())
    witness=EVIDENCE/'commands/04-original-selected-javap.stdout.txt'
    text=witness.read_bytes().decode('latin-1')
    assert 'RuntimeInvisibleTypeAnnotations:' in text
    blocked=next(r for r in prior['selected'] if r['module']=='audio-subtitles')
    save(EVIDENCE/'audio-subtitles-preflight-stop.json',dict(module=blocked,witness=rec(witness),
        reason='Original subtitle sample nested class has RuntimeInvisibleTypeAnnotations; frozen oracle remains unchanged. No compiler hypothesis spent.',
        oracleInvocations=0,targetCompilerInvocations=0,acceptedClasses=0))
    r=json.loads(read('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'))
    reserved={x['entry'] if isinstance(x,dict) else x for x in r['reserved_entries']}
    rows=[]
    with checked_zip(ROOT/'lunar-original.jar') as z:
        for row in selected():
            owner=row['owner']
            assert owner not in r['reserved_owners']
            closure=sorted(n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert not set(closure)&reserved
            row['originalClosure']=[dict(entry=n,sha256=sha(z.read(n)),length=len(z.read(n))) for n in closure]
            rows.append(row)
    save(EVIDENCE/'selection-active.json',dict(selected=rows,baseline=r['confirmed'],allDisjointFromReservations=True,
        materialHypothesisBudget=3,optionalPreregisteredSubsetBudget=1,supersedes='selection.json before compiler use',
        selectionReason='Audio subtitles stopped by unsupported original type annotation; fresh Bossbar owner substituted.'))
    boss=next(x for x in rows if x['module']=='bossbar')
    native='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    assert invoke('05-original-bossbar-and-native-javap',[JAVAP,'-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',
        *[r['entry'][:-6].replace('/','.') for r in boss['originalClosure']],native.replace('/','.')],
        'static new original scope and real bridge witness',[ROOT/'lunar-original.jar']).returncode==0
    b=(EVIDENCE/'commands/05-original-bossbar-and-native-javap.stdout.txt').read_bytes().decode('latin-1')
    # NativeBase annotations are dependency metadata only. Preflight the two bossbar sections.
    selected_text=b.split('Classfile jar:file:')[:3]
    assert not any(re.search(r'^\s*Runtime(?:Invisible|Visible)TypeAnnotations:',s,re.M) for s in selected_text)
    save(EVIDENCE/'active-preflight.json',dict(originalScopeClasses=4,unhandledTypeAnnotationHeadings=0,
        witnesses=[rec(witness),rec(EVIDENCE/'commands/05-original-bossbar-and-native-javap.stdout.txt')],
        qualification='The audio-subtitles closure remains blocked and never selected for a target compiler.'))

def setup():
    rows=json.loads((EVIDENCE/'selection-active.json').read_text())['selected']
    leaf='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    with checked_zip(ROOT/'lunar-original.jar') as z:
        owners={n[:-6] for n in z.namelist() if n.endswith('.class')}
        canonical={o.replace('/','.').replace('$','.'):o for o in owners}
        refs={r['owner'] for r in rows}
        raw={}
        for row in rows:
            path=Path(row['source'])
            data=pin(path,'exact decompiled upstream source')
            source=data.decode('utf-8-sig')
            raw[row['module']]=source
            dest=OWN/'source-inputs'/(row['owner']+'.java')
            dest.parent.mkdir(parents=True,exist_ok=True);dest.write_bytes(data)
            for token in re.findall(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*',source):
                while '.' in token:
                    if token in canonical:
                        refs.add(canonical[token]);break
                    token=token.rsplit('.',1)[0]
        prefixes=sorted({o for r in refs for o in owners if r.startswith(o+'/')})
        assert not set(prefixes)&{r['owner'] for r in rows}
        aliases=[dict(original=o,temporary='recovery/hudmodules/v9/c'+str(i)+'/'+o.rsplit('/',1)[-1],originalClassSha256=sha(z.read(o+'.class'))) for i,o in enumerate(prefixes)]
        native='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/'+leaf
        config=dict(schemaVersion=1,originalJarSha256=sha((ROOT/'lunar-original.jar').read_bytes()),aliases=aliases,
            visibility=[dict(owner=native,name='RRHOIIORCCIIIOHRICCCOIRCCORIII',
                descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;',expectedOriginalClassSha256=sha(z.read(native+'.class')))])
        save(OWN/'dependency-namespace.json',config)
        target_aliases=[]
        for row in rows:
            original=row['owner']+'$'+leaf
            temporary=row['owner']+('$RenderMode' if row['module']=='2d-items' else '$BossDisplay')
            target_aliases.append(dict(original=original,temporary=temporary,originalClassSha256=sha(z.read(original+'.class'))))
        save(OWN/'candidate-namespace.json',dict(config,aliases=aliases+target_aliases))
        save(EVIDENCE/'namespace-basis.json',dict(dependencyAliases=[dict(alias=a,witnesses=sorted(r for r in refs if r.startswith(a['original']+'/'))) for a in aliases],
            targetAliases=target_aliases,visibilityBasis='Actual original NativeBase public synthetic method in 05-original-bossbar-and-native-javap; visibility change only in compiler dependency view, never candidate.',
            repairs='CFR reuses enclosing simple class name for genuine nested enum/display. Distinct source names are inverted using the frozen type remapper.'))
        mapping={a['original']:a['temporary'] for a in aliases}
        def replace(match):
            whole=token=match[0]
            while '.' in token:
                if token in canonical:
                    o=canonical[token]
                    return mapping[o].replace('/','.').replace('$','.')+whole[len(token):] if o in mapping else whole
                token=token.rsplit('.',1)[0]
            return whole
        patches=[]
        setting='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC'
        for row in rows:
            source=raw[row['module']]
            out='\n'.join(line if line.lstrip().startswith('package ') else re.sub(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*',replace,line) for line in source.split('\n'))
            out=re.sub(r'\((?:Parent|B) ([A-Za-z0-9_]+)\)',r'(\1)',out)
            if row['module']=='2d-items':
                start=out.index('    public static enum '+leaf)
                out=out[:start].replace('<'+leaf+'>','<RenderMode>').replace(leaf+'.SPRITE','RenderMode.SPRITE')+re.sub(r'\b'+leaf+r'\b','RenderMode',out[start:])
                out=out.replace('CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.RRCCHHCCOROOHOHRRIROHCIOHHCOCH);','CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new '+setting+'[]{this.RRCCHHCCOROOHOHRRIROHCIOHHCOCH});')
            else:
                out=out.replace('new '+leaf+'());','new BossDisplay());')
                out=out.replace('private class '+leaf,'private class BossDisplay')
                marker='    private class BossDisplay'
                i=out.index(marker)
                out=out[:i]+out[i:].replace('public '+leaf+'()','public BossDisplay()',1)
                out=out.replace('boolean bl = false;','int bl = 0;')
                for field in ['HHRRCIHIHRRHRCRHICIRCOCCRCOHCI','RHHROIOIRHCROIRHCIOHRRCOIOHCCI']:
                    out=out.replace('CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.'+field+');','CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new '+setting+'[]{this.'+field+'});')
            dest=OWN/'sources-01'/(row['owner']+'.java')
            dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding='utf-8')
            patches.append(dict(module=row['module'],source=rec(row['source']),rawSnapshot=rec(OWN/'source-inputs'/(row['owner']+'.java')),compilerSource=rec(dest),
                diff=''.join(difflib.unified_diff(source.splitlines(True),out.splitlines(True),fromfile='upstream',tofile='compiler-input-01')),
                basis='Retained exact original javap: actual nested names, integer zero local, anewarray setting arguments; type aliases and inference remove decompiler placeholders without body invention.'))
        save(EVIDENCE/'source-repairs-01.json',patches)
    assert invoke('06-dependency-namespace-view',[JAVA,'-Xmx1024m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'dependency-namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS[0]],
        'static dependency type view',[OWN/'dependency-namespace.json',ROOT/'lunar-original.jar',*TOOLS,*ASMDEPS]).returncode==0
    targets={e['entry'] for r in rows for e in r['originalClosure']}
    out=OWN/'dependencies/original-dependency-view.jar';out.parent.mkdir(parents=True,exist_ok=True)
    inventory=[]
    with checked_zip(BUILD/'namespace/view.jar') as src,zipfile.ZipFile(out,'x',compression=zipfile.ZIP_DEFLATED) as dst:
        for name in src.namelist():
            if name in targets:continue
            data=src.read(name);dst.writestr(name,data)
            inventory.append(dict(entry=name,sha256=sha(data),length=len(data)))
    with checked_zip(out) as check:
        assert not targets.intersection(check.namelist())
        assert all(sha(check.read(r['entry']))==r['sha256'] for r in inventory)
    save(EVIDENCE/'original-dependency-view.json',dict(sourceView=rec(BUILD/'namespace/view.jar'),output=rec(out),
        excludedSelectedImplementations=sorted(targets),entries=inventory,exactNamespaceViewEntryBytes=True,readbackVerified=True))

def dependencies():
    from abi import declarations
    specs=[
        ('fastutil',ROOT/'decompiled/roundtrip-candidates/hud-modules-v7/dependencies/fastutil-declarations-view.jar',
            ROOT/'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar',
            ROOT/'decompiled/roundtrip-candidates/hud-modules-v7/evidence/dependency-view.json'),
        ('native-version',ROOT/'decompiled/roundtrip-candidates/hud-modules-v8/dependencies/native-version-declarations-view.jar',
            Path('C:/Users/PC/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar'),
            ROOT/'decompiled/roundtrip-candidates/hud-modules-v8/evidence/native-version-dependency-view.json')]
    entries={};audits=[]
    with checked_zip(OWN/'dependencies/original-dependency-view.jar') as original:
        available=set(original.namelist())
    for label,view,donor,audit in specs:
        # The native-version saved audit was accidentally first read in a shell preview.
        old=json.loads(pin(audit,'sealed exact supplier audit',
            'late-first-read-pin' if label=='native-version' else 'before-content-use').decode('utf-8-sig'))
        pin(view,'sealed declaration view');pin(donor,'genuine local supplier archive')
        assert old['donor']['sha256']==sha(donor.read_bytes())
        assert old['view']['sha256']==sha(view.read_bytes())
        expected=old['owners'] if label=='fastutil' else old['entries']
        expected={r['entry']:r['sha256'] for r in expected}
        selected_entries=[]
        with checked_zip(view) as v,zipfile.ZipFile(donor) as d:
            names=d.namelist()
            assert len(names)==len(set(names))
            assert set(v.namelist())==set(expected)
            for n,h in sorted(expected.items()):
                assert n not in available and n not in entries
                assert not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names)
                data=v.read(n);assert sha(data)==h and data==d.read(n)
                facts=declarations(data);assert facts['owner']+'.class'==n
                entries[n]=data
                selected_entries.append(dict(entry=n,sha256=h,length=len(data),facts=facts,byteIdenticalDonor=True))
        audits.append(dict(label=label,donor=rec(donor),view=rec(view),savedAudit=rec(audit),entries=selected_entries))
    for label,donor,root in [
        ('lombok-generated',ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/lombok-1.18.30.jar','lombok/Generated'),
        ('commons-wordutils',ROOT/'fabric-mod/tools/production-smoke/libraries/org/apache/commons/commons-lang3/3.17.0/commons-lang3-3.17.0.jar','org/apache/commons/lang3/text/WordUtils')]:
        pin(donor,'genuine already-local exact entry supplier')
        selected_entries=[]
        with zipfile.ZipFile(donor) as d:
            names=d.namelist();assert len(names)==len(set(names))
            queue=[root];seen=set()
            while queue:
                owner=queue.pop()
                if owner in seen:continue
                seen.add(owner);n=owner+'.class'
                assert n not in entries and n not in available
                assert sum(x==n for x in names)==1
                assert sum(x.casefold()==n.casefold() for x in names)==1
                assert not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names)
                data=d.read(n);facts=declarations(data);assert facts['owner']==owner
                entries[n]=data
                selected_entries.append(dict(entry=n,sha256=sha(data),length=len(data),facts=facts,byteIdenticalDonor=True))
                for ref in facts['refs']:
                    if ref+'.class' in available or ref+'.class' in entries or ref.startswith(('java/','javax/')):continue
                    assert ref+'.class' in names,'Unresolved declaration supplier: '+ref
                    queue.append(ref)
        audits.append(dict(label=label,donor=rec(donor),roots=[root],entries=selected_entries))
    out=OWN/'dependencies/external-declarations.jar'
    with zipfile.ZipFile(out,'x',compression=zipfile.ZIP_DEFLATED) as z:
        for n,data in sorted(entries.items()):z.writestr(n,data)
    with checked_zip(out) as z:
        assert set(z.namelist())==set(entries)
        assert all(z.read(n)==b for n,b in entries.items())
    save(EVIDENCE/'external-declarations.json',dict(output=rec(out),suppliers=audits,
        entries=len(entries),allExactDonorBytes=True,codeOpaque=True,targetExecution=False,
        readbackVerified=True,duplicateOwnerOrOriginalCollision=False,
        classpathOrder=[str(OWN/'dependencies/original-dependency-view.jar'),str(out)]))
    print('Exact external declaration entries',len(entries))

def emitted(out):
    return [dict(entry=str(p.relative_to(out)).replace('\\','/'),**rec(p)) for p in sorted(Path(out).rglob('*.class'))]

def strict(label,out):
    inventory=emitted(out)
    if not inventory:return None
    report=EVIDENCE/(label+'.strict-full.json')
    p=invoke(label+'-strict',[JAVA,'-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar',
        '--recompiled',out,'--output',report],'unchanged strict structural oracle',[ROOT/'lunar-original.jar',TOOLS[1],*[r['path'] for r in inventory]])
    assert p.returncode in (0,1)
    data=json.loads(report.read_text())
    assert sorted(r['entry'] for r in data['results'])==sorted(r['entry'] for r in inventory)
    print(label,{k:data.get(k) for k in ['selected','matched','mismatched','unresolved','original_missing']},flush=True)
    if not data['unresolved'] and not data.get('original_missing',0):
        p=invoke(label+'-facts',[JAVA,'-Xmx768m','-cp',CP,'PipelineFacts',ROOT/'lunar-original.jar',out,EVIDENCE/(label+'.facts.json'),label],
            'complete static original/candidate parser facts',[ROOT/'lunar-original.jar',*TOOLS,*ASMDEPS,*[r['path'] for r in inventory]])
        assert p.returncode==0
    return data

def trial(label,source_dir,hypothesis):
    assert label in ['01','02','03','04-final']
    out=BUILD/('trial-'+label)
    assert not out.exists()
    (out/'raw').mkdir(parents=True);(out/'empty-sourcepath').mkdir()
    rows=selected() if label!='04-final' else [r for r in selected() if r['module']=='2d-items']
    if label=='04-final':assert (EVIDENCE/'subset-preregistration.json').is_file()
    sources=[OWN/source_dir/(r['owner']+'.java') for r in rows]
    for source in sources:
        p=EVIDENCE/('trial-'+label)/'source-snapshot'/source.relative_to(OWN/source_dir)
        p.parent.mkdir(parents=True,exist_ok=True);p.write_bytes(source.read_bytes())
    config=OWN/('candidate-namespace.json' if label=='01' else 'candidate-namespace-02.json')
    dependencies=[OWN/'dependencies'/('original-dependency-view.jar' if label=='01' else 'original-dependency-view-02.jar'),OWN/'dependencies/external-declarations.jar']
    if label!='01':dependencies.append(OWN/'dependencies/joml-quaternion-declarations.jar')
    save(EVIDENCE/('trial-'+label)/'hypothesis.json',dict(hypothesis=hypothesis,sources=[rec(s) for s in sources],
        compilerNamespace=rec(config),classpath=[rec(p) for p in dependencies],
        fullClosure=True,materialTargetHypothesis=label if label!='04-final' else None,optionalSubset=label=='04-final',modules=[r['module'] for r in rows]))
    p=invoke('trial-'+label+'-compile',[JAVAC,'-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',
        '-XDdeduplicateLambdas=false','-sourcepath',out/'empty-sourcepath','-classpath',';'.join(map(str,dependencies)),'-d',out/'raw',*sources],
        'material target compiler hypothesis',[*sources,*dependencies])
    save(EVIDENCE/('trial-'+label)/'emitted.json',dict(exitCode=p.returncode,classes=emitted(out/'raw'),allEmittedClassesSelected=True,
        scope='Complete two-module hypothesis; failed compiler outputs never admitted.'))
    assert p.returncode in (0,1)
    if not emitted(out/'raw'):return
    strict('trial-'+label+'-raw',out/'raw')
    p=invoke('trial-'+label+'-inverse',[JAVA,'-Xmx768m','-cp',CP,'CompilationNamespaceView','restore','--config',config,
        '--input',out/'raw','--output',out/'inverse','--tool-source',TOOLS[0]],'candidate typed namespace inverse',
        [config,*TOOLS,*ASMDEPS,*[r['path'] for r in emitted(out/'raw')]])
    assert p.returncode==0
    strict('trial-'+label+'-inverse',out/'inverse/classes')

def prepare02():
    from abi import declarations
    config=json.loads((OWN/'dependency-namespace.json').read_text())
    owner='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
    with checked_zip(ROOT/'lunar-original.jar') as z:
        config['aliases'].append(dict(original=owner,temporary='recovery/hudmodules/v9/rendererroot/OOOIOHCCCRHHIIRHHIORRIOIRORICO',originalClassSha256=sha(z.read(owner+'.class'))))
        save(EVIDENCE/'renderer-package-collision.json',dict(canonicalSourceName=(owner+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC').replace('/','.'),
            competingOriginalEntries=[dict(entry=n,sha256=sha(z.read(n)),facts=declarations(z.read(n))) for n in [owner+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',owner+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class']],
            selectedByOriginalCCHHCOOCCCIHHHOOIHHOHHOROOIOHIReturn=owner+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
            rootCause='Canonical dot string erases $ versus / distinction; original class masks a real package. Initial source scan missed this alias.',
            repair='Alias masking root declaration only; target source keeps actual package-qualified renderer declaration.',
            witness=rec(EVIDENCE/'commands/04-original-selected-javap.stdout.txt')))
    save(OWN/'dependency-namespace-02.json',config)
    prior=json.loads((OWN/'candidate-namespace.json').read_text())
    candidate=dict(config,aliases=config['aliases']+prior['aliases'][-2:])
    save(OWN/'candidate-namespace-02.json',candidate)
    rows=selected();patches=[]
    for row in rows:
        src=OWN/'sources-01'/(row['owner']+'.java');text=src.read_text()
        out=text
        if row['module']=='2d-items':
            out=out.replace('(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(',
                '(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(')
        dest=OWN/'sources-02'/(row['owner']+'.java');dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding='utf-8')
        patches.append(dict(module=row['module'],input=rec(src),output=rec(dest),
            diff=''.join(difflib.unified_diff(text.splitlines(True),out.splitlines(True),fromfile='sources-01',tofile='sources-02')),
            basis='Explicit lambda parameter matches exact original bootstrap instantiated method type and chooses original Consumer overload; no invented declaration. Bossbar source unchanged.'))
    save(EVIDENCE/'source-repairs-02.json',patches)
    assert invoke('07-dependency-namespace-view-02',[JAVA,'-Xmx1024m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'dependency-namespace-02.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace-02','--tool-source',TOOLS[0]],
        'new dependency view hypothesis: real class/package collision',[OWN/'dependency-namespace-02.json',ROOT/'lunar-original.jar',*TOOLS,*ASMDEPS]).returncode==0
    target={x['entry'] for r in json.loads((EVIDENCE/'selection-active.json').read_text())['selected'] for x in r['originalClosure']}
    inventory=[];out=OWN/'dependencies/original-dependency-view-02.jar'
    with checked_zip(BUILD/'namespace-02/view.jar') as a,zipfile.ZipFile(out,'x',compression=zipfile.ZIP_DEFLATED) as b:
        for n in a.namelist():
            if n in target:continue
            data=a.read(n);b.writestr(n,data);inventory.append(dict(entry=n,sha256=sha(data),length=len(data)))
    with checked_zip(out) as z:
        assert not target.intersection(z.namelist())
        assert all(sha(z.read(r['entry']))==r['sha256'] for r in inventory)
    save(EVIDENCE/'original-dependency-view-02.json',dict(input=rec(BUILD/'namespace-02/view.jar'),output=rec(out),entries=inventory,
        excludedSelectedImplementations=sorted(target),readbackVerified=True))
    donor=Path('C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.joml/joml/1.10.5/22566d58af70ad3d72308bab63b8339906deb649/joml-1.10.5.jar')
    pin(donor,'genuine already-local JOML supplier')
    entries={};facts={};outside=set()
    with checked_zip(donor) as z:
        available=set(z.namelist());queue=['org/joml/Quaternionf']
        while queue:
            owner=queue.pop()
            if owner in entries:continue
            assert owner.startswith('org/joml/')
            data=z.read(owner+'.class');f=declarations(data);assert f['owner']==owner
            entries[owner]=data;facts[owner]=f
            for ref in f['refs']:
                if ref+'.class' in available:queue.append(ref)
                else:outside.add(ref)
    assert all(r.startswith('java/') for r in outside),outside
    dest=OWN/'dependencies/joml-quaternion-declarations.jar'
    with zipfile.ZipFile(dest,'x',compression=zipfile.ZIP_DEFLATED) as z:
        for n,b in sorted(entries.items()):z.writestr(n+'.class',b)
    with checked_zip(dest) as z:
        assert set(z.namelist())=={n+'.class' for n in entries}
        assert all(z.read(n+'.class')==b for n,b in entries.items())
    save(EVIDENCE/'joml-declaration-view.json',dict(donor=rec(donor),output=rec(dest),root='org/joml/Quaternionf',
        entries=[dict(entry=n+'.class',sha256=sha(b),length=len(b),facts=facts[n]) for n,b in sorted(entries.items())],
        externalReferences=sorted(outside),readbackVerified=True,codeOpaque=True))
    print('JOML declaration closure',len(entries),flush=True)

def prepare03():
    patches=[]
    leaf='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    parent='com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH'
    for row in selected():
        src=OWN/'sources-02'/(row['owner']+'.java');text=src.read_text();out=text
        if row['module']=='2d-items':
            old='this.'+leaf+'(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HOORORIIHHIHOORRCIICCCOCOOCRRI,'
            new='this.<'+parent+', '+parent+'.'+leaf+'>'+leaf+'(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HOORORIIHHIHOORRCIICCCOCOOCRRI,'
            assert out.count(old)==1;out=out.replace(old,new)
        else:
            # The original stores each of the three color branches in local 5.
            old='int n = '+leaf+'.this.IHCRRIIOHHHCOROCCORCHHRIIRROIR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() != false ? '+leaf+'.this.HHRRCIHIHRRHRCRHICIRCOCCRCOHCI.HHOOHHCICIICOHRRCORRHIOOCORHII(f + f2) : (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19 ? HCOHCIROHOCOOIIOIOIORHOHIRIRHH : -1);'
            new='int n;\n                if ('+leaf+'.this.IHCRRIIOHHHCOROCCORCHHRIIRROIR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {\n                    n = '+leaf+'.this.HHRRCIHIHRRHRCRHICIRCOCCRCOHCI.HHOOHHCICIICOHRRCORRHIOOCORHII(f + f2);\n                } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19) {\n                    n = HCOHCIROHOCOOIIOIOIORHOHIRIRHH;\n                } else {\n                    n = -1;\n                }'
            assert out.count(old)==1;out=out.replace(old,new)
            # Original float locals occupy slots 6/7/8, then text uses 6/7/8/9.
            old='                Component component;\n                float f3;\n'
            assert out.count(old)==1;out=out.replace(old,'')
            old='                    f3 = '+leaf+'.this.IHCRRIIOHHHCOROCCORCHHRIIRROIR'
            assert out.count(old)==1;out=out.replace(old,'                    float f3 = '+leaf+'.this.IHCRRIIOHHHCOROCCORCHHRIIRROIR')
            old='                if ('+leaf+'.this.HOHCCOORIHHORICOOIOOCHRRIROOCH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && (component = (Component)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHHHCOHROORHROHRIRHHRIRORRHCR().orElse(null)) != null) {'
            new='                if ('+leaf+'.this.HOHCCOORIHHORICOOIOOCHRRIROOCH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {\n                    Component component = (Component)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHHHCOHROORHROHRIRHHRIRORRHCR().orElse(null);\n                    if (component != null) {'
            assert out.count(old)==1;out=out.replace(old,new)
            out=out.replace('                    f3 = this.getWidth() / 2.0f + f;','                    float f3 = this.getWidth() / 2.0f + f;')
            old='                }\n                f2 += 19.0f;'
            assert out.count(old)==1;out=out.replace(old,'                    }\n                }\n                f2 += 19.0f;')
        dest=OWN/'sources-03'/(row['owner']+'.java');dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(out,encoding='utf-8')
        patches.append(dict(module=row['module'],input=rec(src),output=rec(dest),
            diff=''.join(difflib.unified_diff(text.splitlines(True),out.splitlines(True),fromfile='sources-02',tofile='sources-03')),
            basis='2D Items exact two generic type arguments from original CRHIC field Signature and NativeBase overload; Bossbar integer branch stores at 54/70/76, color float stores 98/146/191, component store/load 246/248 and text float slots 8/9 in saved original javap.',
            witnesses=[rec(EVIDENCE/('commands/'+name+'.stdout.txt')) for name in ['04-original-selected-javap','05-original-bossbar-and-native-javap','08-original-overload-types-javap']]))
    save(EVIDENCE/'source-repairs-03.json',patches)
    save(EVIDENCE/'trial-03-preregistration.json',dict(materialHypothesis=3,scopeModules=ACTIVE,sourceDirectory='sources-03',
        flagsUnchanged=True,dependenciesUnchangedFromTrial02=True,
        optionalSubsetRule='Only an entire complete passing source closure from successful trial-03 may be preregistered for one unchanged dependency-closed subset compile; otherwise unused.',
        knownQualification='Bossbar has a genuine obfuscated synthetic enclosing-instance field; no field or metadata patch is authorized. Any residual difference remains a failed full closure.'))

def resume03():
    out=BUILD/'trial-03';config=OWN/'candidate-namespace-02.json'
    save(EVIDENCE/'trial-03-raw-facts-failure.json',dict(
        exitCode=1,wrapperExitCode=1,role='optional raw full-parser-facts export',
        cause='Raw compiler nested aliases have no original archive entry; PipelineFacts requires all originals and threw NullPointerException.',
        evidence=rec(EVIDENCE/'commands/trial-03-raw-facts.stderr.txt'),
        impact='Raw strict report with all four results already retained. Compiler succeeded. No failed helper output used for admission.',
        recovery='Do not replay compiler, raw oracle, or facts call. Continue pending inverse only; export facts after original owners are restored.'))
    assert json.loads((EVIDENCE/'commands/trial-03-compile.json').read_text())['exitCode']==0
    assert len(emitted(out/'raw'))==4 and not (out/'inverse').exists()
    p=invoke('trial-03-inverse',[JAVA,'-Xmx768m','-cp',CP,'CompilationNamespaceView','restore','--config',config,
        '--input',out/'raw','--output',out/'inverse','--tool-source',TOOLS[0]],'candidate typed namespace inverse',
        [config,*TOOLS,*ASMDEPS,*[r['path'] for r in emitted(out/'raw')]])
    assert p.returncode==0
    strict('trial-03-inverse',out/'inverse/classes')

def names(label):
    facts=json.loads((EVIDENCE/('trial-'+label+'-inverse.facts.json')).read_text())
    inp=BUILD/('trial-'+label)/'inverse/classes';out=BUILD/('trial-'+label)/'named'
    spec=['synthetic-method-names-v1'];mappings=[];unmapped=[]
    for row in facts['results']:
        owner=row['entry'][:-6]
        spec.append('\t'.join(['class',owner,sha((inp/row['entry']).read_bytes())]))
        old={};new={}
        for d in row['allDifferences']:
            if d['fact'].startswith('method/') and d['fact'].endswith('/declaration'):
                name,descriptor=json.loads(d['fact'][7:-12])
                for key,dest in [('baseline',old),('candidate',new)]:
                    flags=int(d[key]) if d.get(key) is not None else None
                    if flags is not None and flags&0x1000:
                        dest.setdefault(descriptor,[]).append((name,flags))
        assert old.keys()==new.keys()
        for descriptor,originals in sorted(old.items()):
            candidates=new[descriptor]
            if len(originals)!=1 or len(candidates)!=1:
                unmapped.append(dict(owner=owner,descriptor=descriptor,originals=originals,candidates=candidates,
                    reason='Descriptor is not a unique bijection; leave unchanged, no guessed synthetic pairing.'))
                continue
            original_name,access=originals[0];candidate_name,candidate_access=candidates[0]
            assert candidate_access==access and candidate_name.startswith('lambda$') and candidate_name!=original_name
            spec.append('\t'.join(['method',owner,candidate_name,original_name,descriptor,f'{access:04x}']))
            mappings.append(dict(owner=owner,descriptor=descriptor,originalName=original_name,candidateName=candidate_name,access=access,
                basis='Unique exact synthetic descriptor/access declaration pair in complete original/candidate facts, backed by original bytecode disassembly.'))
    assert mappings
    specpath=OWN/('method-names-'+label+'.tsv');specpath.write_text('\n'.join(spec)+'\n',encoding='utf-8')
    save(EVIDENCE/('trial-'+label+'-method-name-basis.json'),dict(mappings=mappings,unmappedAmbiguities=unmapped,
        facts=rec(EVIDENCE/('trial-'+label+'-inverse.facts.json')),allClassesPinned=True))
    p=invoke('trial-'+label+'-names',[JAVA,'-Xmx768m','-cp',CP,'RestoreSyntheticMethodNames',inp,specpath,out,EVIDENCE/('trial-'+label+'-names.audit.json')],
        'candidate-only explicit synthetic method names',[specpath,*[r['path'] for r in emitted(inp)],TOOLS[2],*ASMDEPS])
    assert p.returncode==0
    strict('trial-'+label+'-named',out)

def prune(label):
    inp=BUILD/('trial-'+label)/'named';out=BUILD/('trial-'+label)/'pruned'
    spec=OWN/('prune-input-'+label+'.tsv')
    spec.write_text('# prune-dead-frame-locals-input-v1\n'+''.join(r['sha256']+'\t'+r['entry']+'\n' for r in emitted(inp)),encoding='utf-8')
    report=BUILD/('trial-'+label)/'prune.audit.json'
    p=invoke('trial-'+label+'-prune',[JAVA,'-Xmx768m','-cp',CP,'PruneDeadFrameLocals','--input',inp,'--expect-input',spec,
        '--source',TOOLS[3],'--encoding','compact','--output',out,'--report',report],
        'candidate-only dead-frame-local proof pruning',[spec,*[r['path'] for r in emitted(inp)],TOOLS[3],*ASMDEPS])
    assert p.returncode in (0,2)
    if report.exists():shutil.copyfile(report,EVIDENCE/('trial-'+label+'-prune.audit.json'))
    save(EVIDENCE/('trial-'+label+'-prune-emitted.json'),dict(exitCode=p.returncode,classes=emitted(out),
        promotionAllowed=p.returncode==0,completeScopeCount=len(emitted(inp))))
    if emitted(out):
        strict('trial-'+label+'-pruned',out)
        if p.returncode==0:
            f=EVIDENCE/('trial-'+label+'-prune-preservation.facts.json')
            p=invoke('trial-'+label+'-prune-preservation',[JAVA,'-Xmx768m','-cp',CP,'PipelineFacts',inp,out,f,'candidate-frame-preservation'],
                'candidate structural preservation: frames only',[*[r['path'] for r in emitted(inp)],*[r['path'] for r in emitted(out)],*TOOLS,*ASMDEPS])
            assert p.returncode==0
            assert all(d['fact'].endswith('/StackMapTable') for r in json.loads(f.read_text())['results'] for d in r['allDifferences'])

def preregister_subset():
    row=next(r for r in json.loads((EVIDENCE/'selection-active.json').read_text())['selected'] if r['module']=='2d-items')
    closure={r['entry'] for r in row['originalClosure']}
    full=json.loads((EVIDENCE/'trial-03-pruned.strict-full.json').read_text())
    passing={r['entry'] for r in full['results'] if r['status']=='MATCH'}
    assert closure<=passing and len(closure)==2
    assert json.loads((EVIDENCE/'commands/trial-03-compile.json').read_text())['exitCode']==0
    assert not (BUILD/'trial-04-final').exists()
    jars=[OWN/'dependencies'/p for p in ['original-dependency-view-02.jar','external-declarations.jar','joml-quaternion-declarations.jar']]
    entries={};views=[]
    for jar in jars:
        with checked_zip(jar) as z:
            classes={n for n in z.namelist() if n.endswith('.class')}
            assert not classes.intersection(entries)
            for n in classes:entries[n]=str(jar)
            views.append(dict(container=rec(jar),classCount=len(classes)))
    alltargets={e['entry'] for r in json.loads((EVIDENCE/'selection-active.json').read_text())['selected'] for e in r['originalClosure']}
    assert not alltargets.intersection(entries)
    source=OWN/'sources-03'/(row['owner']+'.java')
    assert rec(source)['sha256']==json.loads((EVIDENCE/'trial-03/hypothesis.json').read_text())['sources'][0]['sha256']
    save(EVIDENCE/'subset-preregistration.json',dict(preregisteredUtc=now(),module=row,source=rec(source),
        originalClosure=sorted(closure),passingFullScopeReport=rec(EVIDENCE/'trial-03-pruned.strict-full.json'),
        compilerInputsUnchanged=True,orderedClasspath=views,duplicateClassOwners=0,selectedOriginalImplementationsOnClasspath=[],
        dependencyBoundary='Every original selected target implementation is absent from all compiler views. Both source and complete original nested closure are selected; successful subset javac will separately establish static compilation against only the listed genuine binary declaration boundary.',
        noRuntimeDependencyClosureClaim=True,optionalSubsetOrdinal=1,remainingMaterialHypotheses=0,
        rejectedModule='Bossbar outer MATCH is not admitted because its nested display fails; retain entire failed four-class reports.'))

def bootstrap():
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    late = ['decompiled/roundtrip-candidates/cycle-v9-coordination/README.md',
            'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
            '.gitignore']
    for path in late:
        pin(path, 'mandatory coordination / ignore evidence', 'late-first-read-pin: already read before this durable log')
    early = ['fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',
             'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md',
             'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v7.md',
             'decompiled/roundtrip-candidates/hud-modules-v8/RESULT.md',
             'decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/RESULT.md',
             'decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md',
             'fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1',
             'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',
             'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
             'render-name-map.json', 'lunar-original.jar']
    for path in early:
        pin(path, 'previously shell-pinned input; initial receipts in session history',
            'before-substantive-read shell observation; durable-reobservation')
    save(EVIDENCE / 'setup-failures.json', [dict(
        label='setup-powershell-01', exitCode=1, childExitKnown=True,
        role='read-only pin-discovery wrapper', occurredBefore='first durable Python driver invocation',
        timestamps='unavailable, not reconstructed',
        error='PowerShell ParserError: foreach statement piped directly to ConvertTo-Json; no inputs read and no writes',
        rawOutput='ParserError: An empty pipe element is not allowed. Localized renderer output retained in session history.',
        correction='Use Python pin() for subsequent inputs; do not repeat old compiler or oracle work.')])
    pin(PYTHON, 'actual Python interpreter', 'after-only-environment: running bootstrap before first durable executable hash')
    print(json.dumps({'root': str(ROOT), 'python': str(PYTHON), 'utc': now()}))

if __name__ == '__main__':
    if (OWN/'inventory.json').exists():
        raise RuntimeError('Scope is sealed')
    if len(sys.argv) == 2 and sys.argv[1] == 'bootstrap':
        bootstrap()
    elif len(sys.argv) == 2 and sys.argv[1] == 'init':
        init()
    elif sys.argv[1] == 'revise-selection':
        revise_selection()
    elif sys.argv[1] == 'setup':
        setup()
    elif sys.argv[1] == 'dependencies':
        dependencies()
    elif sys.argv[1] == 'trial01':
        trial('01','sources-01','Two new complete 2D Items/Bossbar modules; exact nested source identifier bridges, inferred lambda typing, original-witnessed explicit setting arrays and integer-zero local. Genuine exact dependency entries, pinned javac17 and no-dedup flag.')
    elif sys.argv[1] == 'prepare02':
        prepare02()
    elif sys.argv[1] == 'trial02':
        trial('02','sources-02','Same complete scope: original exact bootstrap lambda parameter for Consumer overload; namespace view additionally aliases actual renderer masking class; genuine exact local JOML Quaternionf declaration closure supplied. All compiler flags unchanged.')
    elif sys.argv[1] == 'prepare03':
        prepare03()
    elif sys.argv[1] == 'trial03':
        trial('03','sources-03','Final material hypothesis: exact original two-parameter generic overload selection for 2D Items; Bossbar original-witnessed explicit integer branch stores, independent color/text local lifetimes and component store/load. Complete four-class scope and all dependency/compiler flags unchanged.')
    elif sys.argv[1] == 'resume03':
        resume03()
    elif sys.argv[1] == 'names03':
        names('03')
    elif sys.argv[1] == 'prune03':
        prune('03')
    elif sys.argv[1] == 'preregister-subset':
        preregister_subset()
    elif sys.argv[1] == 'subset':
        trial('04-final','sources-03','Preregistered unchanged complete 2D Items source unit and its two-class original closure; previously passing after inverse names, now separately compiled against identical ordered genuine dependencies without Bossbar source or original implementations.')
    elif sys.argv[1] == 'names-final':
        names('04-final')
    elif sys.argv[1] == 'prune-final':
        prune('04-final')
