"""Task 10 offline source recovery. Only owned writes; never load target classes."""
from pathlib import Path
import datetime, difflib, hashlib, json, os, shutil, subprocess, sys, zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
BUILD = ROOT / 'fabric-mod/build/agent45-wave2/10-numeric-settings-recovery'
BASE = ROOT / 'decompiled/roundtrip-candidates'
Q = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
OWNERS = [Q + '/' + n for n in ['CCIHRCIHIIRIRCCRORROORHRRRICCC', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']]
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(b): return hashlib.sha256(b).hexdigest()
def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def save(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2) + '\n', encoding='utf8')
def pin(p, role):
    p = Path(p).resolve(); b = p.read_bytes()
    row = dict(path=rel(p), sha256=sha(b), bytes=len(b), role=role, at=now(), timing='first scripted pin; earlier orientation reads may precede pin')
    with (OWN / 'input-observations.jsonl').open('a', encoding='utf8') as f: f.write(json.dumps(row) + '\n')
    return b
def load(p, role='read-only evidence input'): return json.loads(pin(p, role).decode('utf-8-sig'))
def native(label, argv):
    d = OWN / 'commands' / label
    d.mkdir(parents=True, exist_ok=False)
    args = list(map(str, argv)); pin(args[0], 'executed tool binary')
    receipt = dict(argv=args, cwd=str(ROOT), start=now(), numeric_exit=None, shell=False)
    save(d / 'receipt.json', receipt)
    c = subprocess.run(args, cwd=ROOT, capture_output=True, timeout=240)
    (d / 'stdout.log').write_bytes(c.stdout); (d / 'stderr.log').write_bytes(c.stderr)
    receipt.update(end=now(), numeric_exit=c.returncode, stdout_sha256=sha(c.stdout), stderr_sha256=sha(c.stderr))
    save(d / 'receipt.json', receipt)
    print(label, c.returncode, flush=True)
    return c.returncode
def archive(label, members):
    p = OWN / 'archives' / (label + '.zip'); p.parent.mkdir(exist_ok=True)
    with zipfile.ZipFile(p, 'x', zipfile.ZIP_DEFLATED) as z:
        for n, b in sorted(members.items()): z.writestr(n, b)
    with zipfile.ZipFile(p) as z:
        assert z.testzip() is None and {n:z.read(n) for n in z.namelist()} == members
    row = dict(path=rel(p), sha256=sha(p.read_bytes()), bytes=p.stat().st_size,
               members=[dict(entry=n, sha256=sha(b), bytes=len(b)) for n,b in sorted(members.items())], full_readback=True)
    save(OWN / 'archive-receipts' / (label + '.json'), row)
    return row
def folder_archive(label, folder): return archive(label, {relp.relative_to(folder).as_posix():relp.read_bytes() for relp in folder.rglob('*') if relp.is_file()})

def admissions():
    files = [BASE / 'cycle-index-v8/class-index.json']
    ledger = load(BASE / 'coordinator-admissions-v9/admissions-008.json')
    files += [ROOT / x['path'] for x in ledger['contributions']]
    for i in range(1,17):
        d = load(BASE / f'coordinator-admissions-v10/admissions-{i:03}.json')
        cp = ROOT / d['contribution']['path']
        assert sha(pin(cp, 'admitted contribution')) == d['contribution']['sha256']
        files.append(cp)
    entries = {}; duplicates = []
    for p in files:
        d = load(p, 'admission identity manifest')
        rows = next((d[k] for k in ['classes','accepted','entries','rows'] if isinstance(d.get(k),list)), [])
        for c in rows:
            e = c if isinstance(c,str) else next((c[k] for k in ['entry','original_entry','classEntry','originalEntry','name'] if isinstance(c.get(k),str)), None)
            assert e and e.endswith('.class'), (p,c)
            if e in entries: duplicates.append(e)
            entries[e] = rel(p)
    assert len(entries) == 663 and not duplicates
    selected = {n + '.class' for n in OWNERS}
    assert not selected.intersection(entries)
    reserved = load(BASE / 'cycle-v11-coordination/reserved-inputs.json')
    reserved_names = set()
    def walk(v):
        if isinstance(v,dict):
            for x in v.values(): walk(x)
        elif isinstance(v,list):
            for x in v: walk(x)
        elif isinstance(v,str) and v.startswith('com/'):
            if v.endswith('.class'): reserved_names.add(v)
            elif not any(c in v for c in '.;[<>() '): reserved_names.add(v + '.class')
    walk(reserved)
    assert not selected.intersection(reserved_names)
    save(OWN / 'admission-check.json', dict(at=now(), baseline=663, manifests=[rel(p) for p in files], entries=entries,
        selected=sorted(selected), admitted_overlap=[], reservation_overlap=[], reservation_names=len(reserved_names),
        qualifications='Reconstructs the current 663-identity union, not a new admission; no ledger or sealed candidate changed.'))

def prepare(resume=False):
    if not resume:
        BUILD.mkdir(parents=True, exist_ok=False)
        (BUILD / 'empty-sourcepath').mkdir()
        admissions()
        for p in [ROOT/'decompiled/agent45-wave2/README.md', ROOT/'fabric-mod/docs/deobfuscation/README.md',
                  BASE/'config-values-v7/RESULT.md', BASE/'config-values-v8/RESULT.md', BASE/'config-values-v9/RESULT.md']:
            if p.exists(): pin(p, 'scope and existing config-values evidence inspected')
        hp = BASE / 'lifecycle-settings-v10/class_headers.py'
        (OWN / 'class_headers.py').write_bytes(pin(hp, 'inert dependency/header parser'))
    else:
        assert (OWN/'admission-check.json').exists() and not (OWN/'tools').exists()
        save(OWN/'preparation-recovery.json',dict(prior_exit=1, phase='oracle expected-hash assertion before tool execution',
            observed_current_oracle_sha256='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',
            inspected_difference='Current shared oracle optimizes JSON Unicode escaping only; comparison policy unchanged.',
            recovery='Use unchanged sealed lifecycle-settings-v10 oracle bytes with known historical SHA; do not edit either supplier.',
            repeated_completed_measurements=False))
    from class_headers import header
    tool = (BASE/'lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java') if resume else (ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
    b = pin(tool, 'unchanged strict oracle source')
    assert sha(b) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    (OWN / 'tools').mkdir(); (OWN / 'tools/RecoveredClassVerifier.java').write_bytes(b)
    for p in [JDK/'release', JDK/'lib/modules', JDK/'bin/server/jvm.dll']: pin(p, 'JDK compiler/runtime identity')
    assert native('javac-version', [JDK/'bin/javac.exe', '-version']) == 0
    assert native('java-version', [JDK/'bin/java.exe', '-version']) == 0
    assert native('compile-oracle', [JDK/'bin/javac.exe','--release','17','-g:none','-proc:none','-implicit:none','-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools',OWN/'tools/RecoveredClassVerifier.java']) == 0
    folder_archive('oracle-classes', BUILD/'tools')
    jar = ROOT/'lunar-original.jar'
    assert sha(pin(jar, 'original bytecode and genuine declaration container')) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    prior = load(BASE/'lifecycle-settings-v10/compiler-supplier-audit.json')
    selection = []; originals = {}; seed = set(); ancestry = set()
    with zipfile.ZipFile(jar) as z:
        assert len(z.namelist()) == len(set(z.namelist()))
        names = set(z.namelist())
        for i, owner in enumerate(OWNERS):
            closure = sorted(n for n in names if n == owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert closure == [owner+'.class']
            raw = ROOT/'decompiled/render-complete/raw'/(owner+'.java')
            b = pin(raw, 'navigation raw source; before compiler')
            dst = OWN/'sources/raw'/(owner+'.java'); dst.parent.mkdir(parents=True,exist_ok=True); dst.write_bytes(b)
            originals.update({n:z.read(n) for n in closure})
            facts = header(z.read(owner+'.class')); seed.update(facts['abi_refs']); seed.update(facts['direct_refs'])
            selection.append(dict(owner=owner, role='numeric slider value/serializer' if i == 0 else 'Boolean checkbox value/serializer',
                raw_source=rel(raw), snapshot=rel(dst), raw_sha256=sha(b), closure=[dict(entry=n,sha256=sha(z.read(n)),bytes=len(z.read(n))) for n in closure]))
            assert native(f'original-{i}-javap', [JDK/'bin/javap.exe','-v','-p','-c','-s','-classpath',jar,owner.replace('/','.')]) == 0
        seed.update(r['entry'][:-6] for r in prior['suppliers'] if r['container']=='lunar-original.jar')
        pending = list(OWNERS) + list(seed)
        while pending:
            n = pending.pop()
            if n in ancestry or n+'.class' not in names: continue
            ancestry.add(n); f = header(z.read(n+'.class'))
            seed.update(f['abi_refs'])
            pending.extend(x for x in [f['parent']]+f['interfaces'] if x)
        selected = {n+'.class' for n in OWNERS}
        donor = {n+'.class':z.read(n+'.class') for n in seed if n+'.class' in names and n+'.class' not in selected}
        assert not selected.intersection(donor)
        dep = archive('genuine-declaration-view', donor)
        suppliers = [dict(entry=n,container='lunar-original.jar',sha256=sha(b),bytes=len(b)) for n,b in sorted(donor.items())]
    archive('original-selected', originals)
    lp = BASE/'events/dependencies/lombok-1.18.30.jar'
    pin(lp, 'genuine existing local annotation container')
    with zipfile.ZipFile(lp) as z:
        an = archive('lombok-generated', {'lombok/Generated.class':z.read('lombok/Generated.class')})
    suppliers.extend(dict(entry=m['entry'], container=rel(lp), sha256=m['sha256'], bytes=m['bytes']) for m in an['members'])
    save(OWN/'compiler-inputs.json',dict(ordered_classpath=[dep['path'],an['path']], selected_excluded=sorted(selected),
        suppliers=suppliers, inherited_parent_walk=sorted(ancestry), declaration_seed='prior genuine declaration view + selected direct/ABI references + superclass/interface declarations',
        missing_seed=[n for n in sorted(seed) if not n.startswith('java/') and n+'.class' not in names],
        runtime_closure_claim=False, minimum_view_claim=False))
    save(OWN/'selection.json',dict(at=now(), units=selection, complete_original_closures=True, selected_count=2,
        exclusions='enum/list owners including multi-number list and grouped Boolean list; migration slots24/25', no_target_execution=True))
    print('prepared',len(selection),'owners and',len(suppliers),'genuine supplier declarations',flush=True)

def compile_trial(label):
    from class_headers import header
    plan = load(OWN/'compiler-inputs.json')
    sources = [OWN/'sources'/label/(n+'.java') for n in OWNERS]
    for p in sources: pin(p, 'exact target compiler source')
    cps = [ROOT/p for p in plan['ordered_classpath']]
    if label != 'raw':
        cps[0] = BUILD/'namespace-view/view.jar' if label == 'repaired01' else BUILD/'inherited-api-view.jar'
    for p in cps: pin(p, 'complete ordered target classpath input')
    out = BUILD/label/'classes'; out.mkdir(parents=True,exist_ok=False)
    compiler = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe') if label == 'repaired03' else JDK/'bin/javac.exe'
    args = [compiler,'-J-Xmx768m','--release','17','-g:none','-proc:none','-implicit:none','-encoding','UTF-8','-verbose',
            '-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,cps)),'-d',out]+sources
    save(OWN/(label+'-spec.json'),dict(at=now(),argv=list(map(str,args)),sources=[dict(path=rel(p),sha256=sha(p.read_bytes())) for p in sources],
        classpath=[dict(path=rel(p),sha256=sha(p.read_bytes())) for p in cps],expected=[n+'.class' for n in OWNERS],compiler=str(compiler)+' --release 17',
        annotation_processing=False,sourcepath_empty=True))
    code = native(label+'-compile',args)
    ar = folder_archive(label+'-classes',out)
    emitted = [dict(entry=p.relative_to(out).as_posix(),sha256=sha(p.read_bytes()),facts=header(p.read_bytes())) for p in sorted(out.rglob('*.class'))]
    save(OWN/(label+'-emissions.json'),dict(compiler_exit=code,entries=emitted,archive=ar,complete=sorted(x['entry'] for x in emitted)==sorted(n+'.class' for n in OWNERS)))
    if code == 0:
        report = OWN/(label+'-strict.json')
        exitcode = native(label+'-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',out,'--output',report])
        d = json.loads(report.read_text())
        print('strict',exitcode,{k:d[k] for k in ['selected','matched','mismatched','unresolved']},flush=True)
    else: print('Compiler failure; no partial output can qualify.',flush=True)

if __name__ == '__main__':
    if sys.argv[1] == 'prepare': prepare()
    elif sys.argv[1] == 'resume-prepare': prepare(True)
    elif sys.argv[1] == 'compile': compile_trial(sys.argv[2])
    else: raise SystemExit('unknown phase')
