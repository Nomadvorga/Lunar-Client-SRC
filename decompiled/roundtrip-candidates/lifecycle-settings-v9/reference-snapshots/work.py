"""Cycle-eight agent7 owned offline evidence driver. Never loads target classes."""
from pathlib import Path
import datetime, difflib, hashlib, json, os, shutil, struct, subprocess, sys, zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/lifecycle-settings-v8-proof'
RAW = ROOT / 'decompiled/render-complete/raw'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v8.md'
P = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
Q = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1048576), b''): h.update(b)
    return h.hexdigest()
def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def pin(p): return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)
def read(p): return json.loads(Path(p).read_text(encoding='utf-8-sig'))
def save(p, obj):
    p = Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(obj, f, indent=2); f.write('\n')
def text(p, value):
    p = Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: f.write(value)
def checked(rows):
    for r in rows: assert sha(ROOT / r['path']) == r['sha256'], r['path']
def protect(label, paths, timing='Before consumption and all subsequent experiments'):
    save(EV / ('protected-before-' + label + '.json'), dict(at=now(), timing=timing, files=[dict(**pin(p), observedAt=now()) for p in sorted(set(map(Path, paths)))]))
def command(label, args, inputs=(), allowed=(0,), role='tool'):
    receipt = EV / 'commands' / (label + '.json')
    assert not receipt.exists(), 'Completed or started labels must never replay: ' + label
    args = list(map(str, args))
    r = dict(started=now(), role=role, argv=args, cwd=rel(ROOT), status='STARTED', inputs=[pin(p) for p in inputs])
    save(receipt, r)
    try:
        c = subprocess.run(args, cwd=ROOT, capture_output=True, timeout=240)
        text(EV / 'commands' / (label + '.stdout.log'), c.stdout.decode('utf-8', errors='replace'))
        text(EV / 'commands' / (label + '.stderr.log'), c.stderr.decode('utf-8', errors='replace'))
        r.update(status='COMPLETED', finished=now(), exit_code=c.returncode)
    except Exception as e:
        r.update(status='INTERRUPTED', finished=now(), error=repr(e))
        receipt.write_text(json.dumps(r, indent=2) + '\n', encoding='utf-8'); raise
    receipt.write_text(json.dumps(r, indent=2) + '\n', encoding='utf-8')
    checked(r['inputs']); print(label, c.returncode, flush=True)
    assert c.returncode in allowed, label
    return r
def inputs(): return read(ROOT / 'decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json')
def dependencies(): return [ROOT / r['path'] for r in inputs()['dependencies']]
N = Q + '/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
CONTRACTS = [
    N+'/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    N+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
    N+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
    N+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    N+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI',
    N+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
]
def prepare():
    assert not BUILD.exists()
    for n in ('tools', 'empty-sourcepath'): (BUILD/n).mkdir(parents=True)
    for label, exe in [('javac17-version', J17/'bin/javac.exe'), ('java21-version', J21/'bin/java.exe')]:
        command(label, [exe, '-version'], [exe], role='environment-version')
    helpers = [TOOLS/(n+'.java') for n in ('RecoveredClassVerifier', 'CompilationNamespaceView', 'RestoreSyntheticMethodNames', 'PruneDeadFrameLocals')]
    asm = [ROOT/r['path'] for r in inputs()['asm']]
    command('compile-unchanged-helpers', [J17/'bin/javac.exe', '-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none', '-g:none',
        '-classpath', os.pathsep.join(map(str, asm)), '-sourcepath', BUILD/'empty-sourcepath', '-d', BUILD/'tools']+helpers,
        helpers+asm+[J17/'bin/javac.exe'], role='helper-compiler')
    archive_stage('unchanged-helper-classes', BUILD/'tools')
def archive_stage(label, folder, originals=False):
    files = sorted(folder.rglob('*'))
    files = [p for p in files if p.is_file()]
    archive = OWN/'archives'/(label+'.zip'); archive.parent.mkdir(exist_ok=True)
    records = []
    with zipfile.ZipFile(archive, 'x', compression=zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for p in files:
            name = p.relative_to(folder).as_posix(); z.write(p, name)
            records.append(dict(entry=name, **pin(p)))
    with zipfile.ZipFile(archive) as z:
        assert z.namelist() == [r['entry'] for r in records] and z.testzip() is None
        for r in records: assert hashlib.sha256(z.read(r['entry'])).hexdigest() == r['sha256']
    save(EV/(label+'-archive.json'), dict(archive=pin(archive), fully_readback_verified=True, files=records))
    return records
def snapshot(label, owners, hypothesis):
    assert len(owners) == len(set(owners))
    accepted = {r['entry'] for r in read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json')['classes']}
    rows = []; originals = {}
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        for owner in owners:
            p = RAW/(owner+'.java'); dst = OWN/'sources'/label/(owner+'.java')
            dst.parent.mkdir(parents=True, exist_ok=True); assert not dst.exists(); dst.write_bytes(p.read_bytes())
            entries = sorted(n for n in z.namelist() if n == owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert entries and not set(entries)&accepted and not any(n.startswith('com/lunarclient/apollo/mods/impl/') for n in entries)
            for n in entries: originals[n] = z.read(n)
            rows.append(dict(owner=owner, raw=pin(p), snapshot=pin(dst), source_sha_equals_raw=True,
                original_closure=[dict(entry=n,sha256=hashlib.sha256(originals[n]).hexdigest()) for n in entries]))
    archive = OWN/'archives'/(label+'-originals.zip'); archive.parent.mkdir(exist_ok=True)
    with zipfile.ZipFile(archive, 'x', zipfile.ZIP_DEFLATED) as z:
        for n,b in sorted(originals.items()): z.writestr(n,b)
    with zipfile.ZipFile(archive) as z:
        assert z.testzip() is None and {n:z.read(n) for n in z.namelist()} == originals
    save(OWN/(label+'-selection.json'), dict(at=now(), hypothesis=hypothesis, frozen_union=449, duplicate_entries=[], historical_holder_overlap=[],
        units=rows, original_archive=pin(archive), expected_entries=sorted(originals), maximum_material_hypotheses=3, optional_subset_limit=1))
    return rows
def verify(label, folder):
    files = sorted(folder.rglob('*.class')); assert files
    output = EV/(label+'-strict-full.json')
    command(label+'-strict', [J21/'bin/java.exe', '-Xmx768m', '-cp', BUILD/'tools', 'RecoveredClassVerifier',
        '--original', ROOT/'lunar-original.jar', '--recompiled', folder, '--output', output],
        [ROOT/'lunar-original.jar', TOOLS/'RecoveredClassVerifier.java']+files, allowed=(0,1), role='strict-oracle')
    r = read(output)
    assert sorted(v['entry'] for v in r['results']) == sorted(p.relative_to(folder).as_posix() for p in files)
    print(label, {k:r[k] for k in ('selected','matched','mismatched','unresolved')}, flush=True)
    return r
def compile_scope(label, rows, sources=None, deps=None, options=(), expected_compiler_entries=None):
    sources = sources or [ROOT/r['snapshot']['path'] for r in rows]
    deps = dependencies() if deps is None else deps
    out = BUILD/label/'raw'; out.mkdir(parents=True)
    args = [J17/'bin/javac.exe', '-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
        *options, '-sourcepath', BUILD/'empty-sourcepath', '-classpath', os.pathsep.join(map(str,deps)), '-d', out]+sources
    argfile = EV/(label+'-expanded-arguments.json'); save(argfile, dict(argv=list(map(str,args)), compiler_sources=[pin(p) for p in sources], dependencies=[pin(p) for p in deps]))
    r = command(label+'-target-compiler', args, sources+deps+[J17/'bin/javac.exe'], allowed=(0,1), role='target-source-compiler')
    records = archive_stage(label+'-raw-classes', out)
    expected = sorted(c['entry'] for u in rows for c in u['original_closure'])
    save(EV/(label+'-emitted.json'), dict(compiler_exit=r['exit_code'], expected_original_closure=expected,
        emitted=records, compiler_sources=[pin(p) for p in sources], complete_emission=[x['entry'] for x in records] == expected,
        expected_compiler_entries=expected_compiler_entries or expected,
        complete_compiler_namespace_emission=[x['entry'] for x in records] == (expected_compiler_entries or expected),
        no_implicit_sources=True, failure_outputs_preserved=True))
    save(EV/(label+'-raw-native-stage-audit.json'), dict(kind='Native compiler emission; no bytecode transformations applied',
        classes=[dict(entry=x['entry'], before_sha256=x['sha256'], after_sha256=x['sha256'], operation='no-op; raw output retained') for x in records]))
    if records: verify(label+'-raw', out)
    return r
def trial01():
    rows = snapshot('trial-01', CONTRACTS, 'Genuinely new category-node, factory, recursive child, callback/grouping and override notification contracts. Raw CFR with genuine original binaries and exact local dependencies; complete owner closures, no metadata-only retries.')
    for i,r in enumerate(rows):
        command('original-contract-'+str(i)+'-javap', [J17/'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', ROOT/'lunar-original.jar', r['owner'].replace('/','.')],
            [J17/'bin/javap.exe', ROOT/'lunar-original.jar'], role='static-disassembly')
    compile_scope('trial-01', rows)
def toolcp(): return os.pathsep.join([str(BUILD/'tools')]+[str(ROOT/r['path']) for r in inputs()['asm']])
def trial02():
    failure = read(EV/'trial-01-emitted.json'); assert failure['compiler_exit'] == 1 and not failure['emitted']
    aliases = []
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        names = set(z.namelist())
        for i, owner in enumerate([N, N+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC']):
            witness = next(n for n in sorted(names) if n.startswith(owner+'/') and n.endswith('.class'))
            aliases.append(dict(original=owner, temporary='lifecyclesettingsv8/compiler/collision'+str(i)+'/'+owner.rsplit('/',1)[1],
                originalClassSha256=hashlib.sha256(z.read(owner+'.class')).hexdigest()))
    save(OWN/'namespace.json', dict(schemaVersion=1, originalJarSha256=sha(ROOT/'lunar-original.jar'), aliases=aliases, visibility=[]))
    command('build-namespace-view', [J21/'bin/java.exe', '-Xmx768m', '-cp', toolcp(), 'CompilationNamespaceView', 'build-view',
        '--config', OWN/'namespace.json', '--input', ROOT/'lunar-original.jar', '--output', BUILD/'namespace',
        '--tool-source', TOOLS/'CompilationNamespaceView.java'], [ROOT/'lunar-original.jar', OWN/'namespace.json', TOOLS/'CompilationNamespaceView.java'], role='compiler-namespace-view')
    archive_stage('namespace-view-and-full-audit', BUILD/'namespace')
    rows = snapshot('trial-02', CONTRACTS, 'Two exact class/package aliases remove native namespace clashes; restore original generic IN casts in two default category-conversion loops, preserving erased target types and all operations. Complete six-owner scope, unchanged JDK/options and genuine local dependencies.')
    sources = []; patches = []; bridges = []; expected = []
    for r in rows:
        owner = r['owner']; src = ROOT/r['snapshot']['path']; raw = src.read_text(encoding='utf-8'); s = raw
        if owner == CONTRACTS[2]:
            edits = [
                ('((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)entry.getValue())', '((IN)entry.getValue())'),
                ('this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)', 'this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((IN)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)'),
            ]
            for a,b in edits: assert s.count(a)==1; s=s.replace(a,b)
            patches.append(dict(owner=owner, edits=[dict(old=a,new=b) for a,b in edits],
                reason='Original generic Signature uses IN and default-method descriptors erase IN to the identical recursive-node interface. The casts retain original checkcast owners at offsets 59 and 35; no fabricated exception or metadata repair.',
                original_disassembly=pin(EV/'commands/original-contract-2-javap.stdout.log')))
        recovered = OWN/'recovered-sources/trial-02'/(owner+'.java'); text(recovered,s)
        text(EV/'source-patches'/('trial-02-'+str(len(sources))+'.patch'), ''.join(difflib.unified_diff(raw.splitlines(True),s.splitlines(True),fromfile=rel(src),tofile=rel(recovered))))
        original_source=s; emitted_owner=owner
        if owner == aliases[1]['original']:
            a='package '+owner.rsplit('/',1)[0].replace('/','.')+';'
            b='package '+aliases[1]['temporary'].rsplit('/',1)[0].replace('/','.')+';'
            assert s.count(a)==1; s=s.replace(a,b); emitted_owner=aliases[1]['temporary']
        dst=OWN/'compiler-sources/trial-02'/(emitted_owner+'.java'); text(dst,s); sources.append(dst); expected.append(emitted_owner+'.class')
        bridges.append(dict(owner=owner, emitted_owner=emitted_owner, source=pin(recovered), compiler_input=pin(dst),
            operation='Exact package identifier bridge' if s!=original_source else 'no-op; byte-identical',
            source_to_compiler_diff=''.join(difflib.unified_diff(original_source.splitlines(True),s.splitlines(True)))))
    save(EV/'trial-02-source-repairs.json', dict(patches=patches, raw_failure=pin(EV/'commands/trial-01-target-compiler.stderr.log')))
    save(EV/'trial-02-native-identifier-bridges.json',dict(namespace=pin(OWN/'namespace.json'), units=bridges))
    deps = [BUILD/'namespace/view.jar']+[p for p in dependencies() if p.name!='lunar-original.jar']
    compile_scope('trial-02', rows, sources, deps, expected_compiler_entries=sorted(expected))
def restore02():
    assert read(EV/'commands/trial-02-target-compiler.json')['exit_code']==0
    raw = BUILD/'trial-02/raw'; output=BUILD/'trial-02/restored'
    command('trial-02-inverse-types', [J21/'bin/java.exe','-Xmx768m','-cp',toolcp(),'CompilationNamespaceView','restore',
        '--config',OWN/'namespace.json','--input',raw,'--output',output,'--tool-source',TOOLS/'CompilationNamespaceView.java'],
        [OWN/'namespace.json',TOOLS/'CompilationNamespaceView.java']+sorted(raw.rglob('*.class')),role='candidate-only-type-restoration')
    archive_stage('trial-02-restored-full',output)
    verify('trial-02-restored', output/'classes')
def trial03():
    previous = read(EV/'trial-02-restored-strict-full.json')
    assert previous['matched']==5 and previous['mismatched']==1 and previous['unresolved']==0
    rows = snapshot('trial-03', CONTRACTS, 'Final material hypothesis: retain concrete collection locals but use original Map/List interface receiver types for default category conversions. Typed Map key retains original HHIICH... checkcast. Original instructions/disassembly justify source lowering; no code or frames are copied.')
    bridges2 = read(EV/'trial-02-native-identifier-bridges.json')['units']
    sources = []; patches=[]; bridges=[]; expected=[]
    for r,b in zip(rows,bridges2):
        assert r['owner']==b['owner']; owner=r['owner']; old=ROOT/b['source']['path']; s=old.read_text(encoding='utf-8'); before=s
        if owner==CONTRACTS[2]:
            edits=[
                ('linkedHashMap.put(entry.getKey(),', '((Map<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, OUT>)linkedHashMap).put(entry.getKey(),'),
                ('linkedList.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(', '((List<Child>)linkedList).add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC('),
            ]
            for a,c in edits: assert s.count(a)==1; s=s.replace(a,c)
            patches.append(dict(owner=owner, edits=[dict(old=a,new=c) for a,c in edits], reason='Original javap uses invokeinterface Map.put and List.add plus HHIICH... key checkcast, while retaining concrete LinkedHashMap/LinkedList locals. Receiver upcasts preserve that source lowering.', original_disassembly=pin(EV/'commands/original-contract-2-javap.stdout.log')))
        recovered=OWN/'recovered-sources/trial-03'/(owner+'.java'); text(recovered,s)
        text(EV/'source-patches'/('trial-03-'+str(len(sources))+'.patch'), ''.join(difflib.unified_diff(before.splitlines(True),s.splitlines(True),fromfile=rel(old),tofile=rel(recovered))))
        source=s; emitted_owner=b['emitted_owner']
        if emitted_owner!=owner:
            a='package '+owner.rsplit('/',1)[0].replace('/','.')+';'; c='package '+emitted_owner.rsplit('/',1)[0].replace('/','.')+';'
            assert s.count(a)==1; s=s.replace(a,c)
        dst=OWN/'compiler-sources/trial-03'/(emitted_owner+'.java'); text(dst,s); sources.append(dst); expected.append(emitted_owner+'.class')
        bridges.append(dict(owner=owner,emitted_owner=emitted_owner,source=pin(recovered),compiler_input=pin(dst),
            operation='Exact package identifier bridge' if s!=source else 'no-op; byte-identical',source_to_compiler_diff=''.join(difflib.unified_diff(source.splitlines(True),s.splitlines(True)))))
    save(EV/'trial-03-source-repairs.json',dict(patches=patches,prior_strict=pin(EV/'trial-02-restored-strict-full.json')))
    save(EV/'trial-03-native-identifier-bridges.json',dict(namespace=pin(OWN/'namespace.json'),units=bridges))
    deps=[BUILD/'namespace/view.jar']+[p for p in dependencies() if p.name!='lunar-original.jar']
    compile_scope('trial-03',rows,sources,deps,expected_compiler_entries=sorted(expected))
def restore03():
    assert read(EV/'commands/trial-03-target-compiler.json')['exit_code']==0
    raw=BUILD/'trial-03/raw'; output=BUILD/'trial-03/restored'
    command('trial-03-inverse-types',[J21/'bin/java.exe','-Xmx768m','-cp',toolcp(),'CompilationNamespaceView','restore',
        '--config',OWN/'namespace.json','--input',raw,'--output',output,'--tool-source',TOOLS/'CompilationNamespaceView.java'],
        [OWN/'namespace.json',TOOLS/'CompilationNamespaceView.java']+sorted(raw.rglob('*.class')),role='candidate-only-type-restoration')
    archive_stage('trial-03-restored-full',output)
    verify('trial-03-restored',output/'classes')
    for i,p in enumerate(sorted((output/'classes').rglob('*.class'))):
        command('trial-03-restored-'+str(i)+'-javap',[J17/'bin/javap.exe','-v','-p','-c','-s',p],[J17/'bin/javap.exe',p],role='static-disassembly')
def adapt03():
    prior=read(EV/'trial-03-restored-strict-full.json')
    bad=[r for r in prior['results'] if r['status']!='MATCH']; assert len(bad)==1
    assert len(bad[0]['differences'])==2 and all(d['fact'].endswith('/Code/StackMapTable') for d in bad[0]['differences'])
    source=BUILD/'trial-03/restored/classes'; snapshot=BUILD/'trial-03/frame-input.tsv'; out=BUILD/'trial-03/compact'; report=BUILD/'trial-03/frame-audit.json'
    command('trial-03-frame-snapshot',[J21/'bin/java.exe','-Xmx768m','-cp',toolcp(),'PruneDeadFrameLocals','--snapshot','--input',source,'--report',snapshot],
        [TOOLS/'PruneDeadFrameLocals.java']+sorted(source.rglob('*.class')),role='candidate-only-frame-snapshot')
    command('trial-03-frame-pruning',[J21/'bin/java.exe','-Xmx768m','-cp',toolcp(),'PruneDeadFrameLocals','--input',source,'--expect-input',snapshot,
        '--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact','--output',out,'--report',report],
        [TOOLS/'PruneDeadFrameLocals.java',snapshot]+sorted(source.rglob('*.class')),allowed=(0,2),role='candidate-only-uniform-compact-frame-pruning')
    text(EV/'trial-03-frame-input.tsv',snapshot.read_text(encoding='utf-8'))
    if report.exists(): text(EV/'trial-03-frame-audit.json',report.read_text(encoding='utf-8'))
    if out.exists():
        archive_stage('trial-03-compact-full',out)
        if list(out.rglob('*.class')): verify('trial-03-compact',out)
def discover():
    protect('runtime', [Path(sys.executable), J17/'bin/javap.exe'])
    baseline = read(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json')
    accepted = {r['entry'] for r in baseline['classes']}
    rows = []
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as z:
        names = z.namelist(); assert len(names) == len(set(names))
        for base in (P, Q):
            for p in sorted((RAW/base).rglob('*.java')):
                owner = p.relative_to(RAW).as_posix()[:-5]
                entries = sorted(n for n in names if n == owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
                facts = []
                for n in entries:
                    b = z.read(n)
                    facts.append(dict(entry=n, sha256=hashlib.sha256(b).hexdigest(), accepted=n in accepted,
                        conservative_unsupported_markers=[m for m in ('RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','Record') if m.encode() in b]))
                s = p.read_text(encoding='utf-8')
                rows.append(dict(owner=owner, source=pin(p), entries=facts, bytes=p.stat().st_size,
                    declarations=[line.strip() for line in s.splitlines() if any(t in line for t in (' class ', ' interface ', ' enum '))][:8]))
    save(EV/'discovery.json', dict(at=now(), frozen_index=pin(ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'), frozen_unique_count=len(accepted),
        historical92_exclusion='Exclude entire com/lunarclient/apollo/mods/impl/ prefix; selected source packages are disjoint',
        marker_screen='Conservative inert classfile UTF8 screen, not an oracle decision', units=rows))
    for r in rows:
        if r['entries'] and not any(e['accepted'] for e in r['entries']):
            print(r['owner'].replace('com/moonsworth/lunar/client/', ''), r['bytes'], len(r['entries']),
                sorted({m for e in r['entries'] for m in e['conservative_unsupported_markers']}), ' | '.join(r['declarations']))

if __name__ == '__main__': globals()[sys.argv[1]]()
