"""Task 05: isolated static recovery; never defines or executes target classes."""
from pathlib import Path
import datetime, hashlib, json, subprocess, sys, zipfile, re, difflib

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
EV = OWN / 'evidence'
ART = OWN / 'artifacts'
TD = ROOT / 'fabric-mod/tools/deobfuscation'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA = JDK / 'bin/java.exe'
JAVAC = JDK / 'bin/javac.exe'
JAVAP = JDK / 'bin/javap.exe'
JAR = ROOT / 'lunar-original.jar'
PREFIX = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
SIMPLE = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
HELPER = PREFIX + '/' + SIMPLE
OWNER = HELPER + '/' + SIMPLE
TOOLS = [TD / (x + '.java') for x in ['CompilationNamespaceView', 'RecoveredClassVerifier', 'RestoreSyntheticMethodNames']]
TOOLS += [ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
ASM = [ROOT / 'decompiled/roundtrip-candidates/hud-editor-v5/dependencies' / n for n in ['asm-9.8.jar', 'asm-commons-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar']]

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(b): return hashlib.sha256(b).hexdigest()
def rec(p):
    p = Path(p).resolve(); b = p.read_bytes()
    return dict(path=str(p), sha256=sha(b), bytes=len(b))
def save(p, v):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(v, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')
def observe(p, role='input'):
    r = rec(p); r.update(role=role, observedUtc=now())
    EV.mkdir(parents=True, exist_ok=True)
    with (EV / 'input-observations.jsonl').open('a', encoding='utf-8') as f: f.write(json.dumps(r) + '\n')
    return r
def load(p):
    observe(p)
    return json.loads(p.read_text(encoding='utf-8-sig'))
def run(label, args, inputs=()):
    base = EV / 'commands' / label
    base.parent.mkdir(parents=True, exist_ok=True)
    assert not base.with_suffix('.json').exists(), 'Completed measurements must not be replayed'
    pins = [observe(args[0], 'executable')] + [observe(p, 'invocation input') for p in inputs]
    revision = Path(__file__).read_bytes(); driver = EV / 'driver-revisions' / (sha(revision) + '.py')
    driver.parent.mkdir(exist_ok=True)
    if not driver.exists(): driver.write_bytes(revision)
    started = now()
    p = subprocess.run([str(a) for a in args], cwd=ROOT, capture_output=True, timeout=180)
    base.with_suffix('.stdout.txt').write_bytes(p.stdout)
    base.with_suffix('.stderr.txt').write_bytes(p.stderr)
    save(base.with_suffix('.json'), dict(argv=[str(a) for a in args], cwd=str(ROOT), startedUtc=started, finishedUtc=now(), exitCode=p.returncode, inputs=pins, driver=rec(driver), stdout=rec(base.with_suffix('.stdout.txt')), stderr=rec(base.with_suffix('.stderr.txt')), targetExecution=False))
    print(json.dumps(dict(label=label, exitCode=p.returncode)), flush=True)
    return p.returncode
def entries(value):
    out = set()
    if isinstance(value, dict):
        for k, v in value.items():
            if k == 'entry' and isinstance(v, str) and v.endswith('.class'): out.add(v)
            else: out.update(entries(v))
    elif isinstance(value, list):
        for v in value: out.update(entries(v))
    return out
def inventory(d):
    return [dict(entry=p.relative_to(d).as_posix(), **rec(p)) for p in sorted(d.rglob('*.class'))]
def checked_jar(p):
    z = zipfile.ZipFile(p); ns = z.namelist()
    cs = [n for n in ns if n.endswith('.class')]
    assert len(ns) == len(set(ns)) and len(cs) == len({n.casefold() for n in cs})
    assert not any('..' in n.split('/') or n.startswith('/') or '\\' in n for n in ns)
    return z
def cp(): return ';'.join(str(p) for p in [ART / 'tools', *ASM])

def prepare():
    assert not (EV / 'selection.json').exists()
    ART.mkdir(parents=True, exist_ok=True)
    for p in [JAR, *TOOLS, *ASM, JDK / 'release', JDK / 'lib/modules', JDK / 'lib/ct.sym', Path(sys.executable)]: observe(p)
    assert rec(JAR)['sha256'] == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    save(EV / 'oracle-version.json', dict(current=rec(TOOLS[1]), historicalHudReportSha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991', currentOracleEdited=False, qualification='Historical hash differs from current repository oracle; initial preflight assertion stopped before any compiler. Use and pin the existing current oracle without changing its policy or source.'))
    baseline = load(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json')
    admitted = {r['entry'] for r in baseline['classes']}; admission_inputs = []
    v9 = load(ROOT / 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json')
    for c in v9['contributions']:
        p = ROOT / c['path']; d = load(p); admitted.update(entries(d)); admission_inputs.append(rec(p))
    for i in range(1, 17):
        p = ROOT / f'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{i:03}.json'; d = load(p)
        c = d['contribution']; p2 = ROOT / c['path']; cdata = load(p2)
        assert rec(p2)['sha256'] == c['sha256']
        admitted.update(entries(cdata)); admission_inputs += [rec(p), rec(p2)]
    with checked_jar(JAR) as z:
        closure = sorted(n for n in z.namelist() if n == OWNER + '.class' or n.startswith(OWNER + '$') and n.endswith('.class'))
        assert closure and not admitted.intersection(closure)
        selected = []
        for n in closure:
            b = z.read(n); dest = EV / 'original-classes' / n; dest.parent.mkdir(parents=True, exist_ok=True); dest.write_bytes(b)
            selected.append(dict(entry=n, sha256=sha(b), bytes=len(b), snapshot=rec(dest)))
    source = ROOT / 'decompiled/render-complete/raw' / (OWNER + '.java')
    observe(source, 'navigation source; already previewed before first durable observation')
    dest = OWN / 'source-inputs' / (OWNER + '.java'); dest.parent.mkdir(parents=True, exist_ok=True); dest.write_bytes(source.read_bytes())
    save(EV / 'selection.json', dict(owner=OWNER, originalJar=rec(JAR), closure=selected, source=rec(source), fork=rec(dest), admissionIdentityCount=len(admitted), expectedBaseline=663, overlaps=sorted(admitted.intersection(closure)), admissionInputs=admission_inputs, originalSourceIdentityClaim=False))
    save(EV / 'admitted-identities.json', sorted(admitted))
    assert run('01-java-version', [JAVA, '-Xmx128m', '-version']) == 0
    assert run('02-javac-version', [JAVAC, '-J-Xmx128m', '-version']) == 0
    assert run('03-compile-static-tools', [JAVAC, '-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-cp', ';'.join(map(str, ASM)), '-d', ART / 'tools', *TOOLS], [*TOOLS, *ASM]) == 0
    assert run('04-original-complete-child-javap', [JAVAP, '-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', JAR, *[n[:-6].replace('/', '.') for n in closure]], [JAR]) == 0
    assert run('05-original-dependencies-javap', [JAVAP, '-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', JAR, HELPER.replace('/', '.'), (HELPER + '$' + SIMPLE).replace('/', '.'), 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'], [JAR]) == 0

def setup(stage='01'):
    source = OWN / 'source-inputs' / (OWNER + '.java'); old = source.read_text(encoding='utf-8-sig'); text = old
    selection = load(EV / 'selection.json')
    with checked_jar(JAR) as z:
        owners = {n[:-6] for n in z.namelist() if n.endswith('.class')}
        canonical = {o.replace('/', '.').replace('$', '.'): o for o in sorted(owners, key=lambda o: ('$' in o, o))}
        refs = set()
        for token in re.findall(r'com\.(?:[\w$]+\.)*[\w$]+', text):
            while '.' in token:
                if token in canonical: refs.add(canonical[token]); break
                token = token.rsplit('.', 1)[0]
        prefixes = sorted({o for r in refs for o in owners if r.startswith(o + '/')})
        mapping = {o: 'recovery/armor/task05/d' + str(i) + '/' + o.rsplit('/', 1)[-1] for i, o in enumerate(prefixes)}
        mapping[HELPER] = 'recovery/armor/task05/item/ArmorItemLayout'
        mapping[HELPER + '$' + SIMPLE] = 'recovery/armor/task05/item/ArmorItemLayout$ElementKind'
        mapping.pop(OWNER, None)
        config = dict(schemaVersion=1, originalJarSha256=rec(JAR)['sha256'], aliases=[dict(original=o, temporary=t, originalClassSha256=sha(z.read(o + '.class'))) for o, t in sorted(mapping.items())], visibility=[])
    save(OWN / 'namespace.json', config)
    # CFR confuses the imported helper with this child and the helper's same-name nested enum.
    text = text.replace('import ' + HELPER.replace('/', '.') + ';\n', '')
    text = '\n'.join(re.sub(r'(?<![\w.])' + SIMPLE + r'\.' + SIMPLE + r'(?![\w.])', 'recovery.armor.task05.item.ArmorItemLayout.ElementKind', line) if not line.startswith('package ') else line for line in text.split('\n'))
    def replace(m):
        whole = token = m[0]
        while '.' in token:
            if token in canonical:
                o = canonical[token]
                return mapping[o].replace('/', '.').replace('$', '.') + whole[len(token):] if o in mapping else whole
            token = token.rsplit('.', 1)[0]
        return whole
    text = '\n'.join(line if line.startswith('package ') else re.sub(r'com\.(?:[\w$]+\.)*[\w$]+', replace, line) for line in text.split('\n'))
    dest = OWN / ('sources-' + stage) / (OWNER + '.java'); dest.parent.mkdir(parents=True, exist_ok=True); dest.write_text(text, encoding='utf-8')
    save(EV / ('source-repair-' + stage + '.json'), dict(upstream=rec(source), compilerSource=rec(dest), diff=''.join(difflib.unified_diff(old.splitlines(True), text.splitlines(True), fromfile='upstream', tofile='sources-' + stage)), basis='Resolve CFR imported helper/self collision and class/package masks with reversible typed dependency aliases only. Original descriptors and complete child bytecode in commands/04 and 05.', noInventedBodies=True))
    namespace = ART / 'namespace' if stage == '01' else ROOT / 'fabric-mod/build/agent45-wave2/05-armor-recovery/namespace-02'
    namespace.parent.mkdir(parents=True, exist_ok=True)
    assert run('06-build-compiler-namespace' if stage == '01' else '07-build-compiler-namespace-build-location', [JAVA, '-Xmx512m', '-cp', cp(), 'CompilationNamespaceView', 'build-view', '--config', OWN / 'namespace.json', '--input', JAR, '--output', namespace, '--tool-source', TOOLS[0]], [OWN / 'namespace.json', JAR, *TOOLS, *ASM]) == 0
    excluded = {r['entry'] for r in selection['closure']}; dest = OWN / 'dependencies/original-without-child.jar'; dest.parent.mkdir(exist_ok=True); inv = []
    with checked_jar(namespace / 'view.jar') as a, zipfile.ZipFile(dest, 'x', compression=zipfile.ZIP_DEFLATED) as b:
        for n in a.namelist():
            if n in excluded: continue
            data = a.read(n); b.writestr(n, data); inv.append(dict(entry=n, sha256=sha(data), bytes=len(data)))
    with checked_jar(dest) as z:
        assert not excluded.intersection(z.namelist())
        assert all(sha(z.read(r['entry'])) == r['sha256'] for r in inv)
    save(EV / 'dependency-original.json', dict(output=rec(dest), input=rec(namespace / 'view.jar'), entries=inv, excludedCompleteOwner=sorted(excluded), readbackVerified=True))
    # Reuse sealed, repository-local genuine declarations. No external donor paths are opened.
    ext = ROOT / 'decompiled/roundtrip-candidates/hud-modules-v10/dependencies/external-view.jar'
    audit = load(ROOT / 'decompiled/roundtrip-candidates/hud-modules-v10/evidence/dependency-external.json')
    assert rec(ext)['sha256'] == audit['output']['sha256']
    observe(ext, 'existing sealed genuine external declarations; supplier provenance inherited, no outside-repository reads')
    out = OWN / 'dependencies/external-view.jar'; out.write_bytes(ext.read_bytes())
    with checked_jar(out) as z:
        extinv = [dict(entry=n, sha256=sha(z.read(n)), bytes=len(z.read(n))) for n in z.namelist()]
        assert not excluded.intersection(z.namelist())
    save(EV / 'dependency-external.json', dict(input=rec(ext), output=rec(out), inheritedSupplierAudit=audit, entries=extinv, outsideRepositoryInputsOpened=False))

def compile_trial(label='01', source_label=None, dep_label=None):
    source_label = source_label or label
    out = ART / ('trial-' + label); assert not out.exists(); (out / 'raw').mkdir(parents=True); (out / 'empty-sourcepath').mkdir()
    source = OWN / ('sources-' + source_label) / (OWNER + '.java')
    deps = [OWN / 'dependencies' / ('original-without-child' + ('-' + dep_label if dep_label else '') + '.jar'), OWN / 'dependencies/external-view.jar']
    save(EV / ('trial-' + label + '-inputs.json'), dict(source=rec(source), orderedClasspath=[rec(p) for p in deps], javaPlatform=[rec(JDK / n) for n in ['release', 'lib/modules', 'lib/ct.sym']], flags=['--release 17', '-g:none', '-proc:none', '-implicit:none', '-XDdeduplicateLambdas=false'], sourcepath='explicit empty directory', targetExecution=False))
    rc = run('trial-' + label + '-compile', [JAVAC, '-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-XDdeduplicateLambdas=false', '-sourcepath', out / 'empty-sourcepath', '-cp', ';'.join(map(str, deps)), '-d', out / 'raw', source], [source, *deps, JDK / 'lib/ct.sym'])
    inv = inventory(out / 'raw'); save(EV / ('trial-' + label + '-emitted.json'), dict(exitCode=rc, classes=inv))
    print(json.dumps(dict(trial=label, emitted=len(inv))))

def repair03():
    config = load(OWN / 'namespace.json')
    bridge_owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/' + SIMPLE
    with checked_jar(JAR) as z:
        bridge = dict(owner=bridge_owner, name='RRHOIIORCCIIIOHRICCCOIRCCORIII', descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;', expectedOriginalClassSha256=sha(z.read(bridge_owner + '.class')))
    config['visibility'] = [bridge]
    config['classEntries'] = sorted({a['original'] + '.class' for a in config['aliases']} | {bridge_owner + '.class'})
    save(OWN / 'namespace-bridge-03.json', config)
    out = ROOT / 'fabric-mod/build/agent45-wave2/05-armor-recovery/namespace-bridge-03'
    assert run('08-scoped-genuine-bridge-view', [JAVA, '-Xmx512m', '-cp', cp(), 'CompilationNamespaceView', 'build-view', '--config', OWN / 'namespace-bridge-03.json', '--input', JAR, '--output', out, '--tool-source', TOOLS[0]], [JAR, OWN / 'namespace-bridge-03.json', *TOOLS, *ASM]) == 0
    before = OWN / 'dependencies/original-without-child.jar'; after = OWN / 'dependencies/original-without-child-03.jar'
    with checked_jar(out / 'view.jar') as scoped, checked_jar(before) as a, zipfile.ZipFile(after, 'x', compression=zipfile.ZIP_DEFLATED) as b:
        changed = []
        for n in a.namelist():
            oldb = a.read(n); newb = scoped.read(n) if n == bridge_owner + '.class' else oldb
            b.writestr(n, newb)
            if oldb != newb: changed.append(dict(entry=n, beforeSha256=sha(oldb), afterSha256=sha(newb)))
    assert len(changed) == 1 and changed[0]['entry'] == bridge_owner + '.class'
    save(EV / 'bridge-dependency-view-03.json', dict(input=rec(before), output=rec(after), scopedView=rec(out / 'view.jar'), changes=changed, bridge=bridge, candidateFlagsEdited=False, witness='commands/05-original-dependencies-javap.stdout.txt:5346-5356; preexisting public synthetic implementation made visible in compiler lookup only'))
    src = OWN / 'sources-02' / (OWNER + '.java'); old = src.read_text(encoding='utf-8'); text = old.replace('CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HCCOOOCCIHOOOROIOHORHIHICRCORO)', 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.HCCOOOCCIHOOOROIOHORHIHICRCORO})')
    assert old != text
    dst = OWN / 'sources-03' / (OWNER + '.java'); dst.parent.mkdir(parents=True, exist_ok=True); dst.write_text(text, encoding='utf-8')
    save(EV / 'source-repair-03.json', dict(input=rec(src), output=rec(dst), diff=''.join(difflib.unified_diff(old.splitlines(True), text.splitlines(True), fromfile='sources-02', tofile='sources-03')), basis='Original child settings method PC 6..17 constructs one-element HHIICHROIRHHCIRCIIOCOOHICCRIOC array and invokes array-only descriptor. Explicit array selects that exact original overload.', witness='commands/04-original-complete-child-javap.stdout.txt:932-953', inventedBodies=False))

def compare(label):
    raw = ART / ('trial-' + label) / 'raw'; config = OWN / 'namespace.json'
    inv = inventory(raw); expected = {r['entry'] for r in load(EV / 'selection.json')['closure']}
    assert {r['entry'] for r in inv} == expected, 'Must compare the complete selected closure'
    strict(label + '-raw', raw)
    restored = ROOT / 'fabric-mod/build/agent45-wave2/05-armor-recovery' / ('trial-' + label + '-restored')
    assert run('trial-' + label + '-restore-namespace', [JAVA, '-Xmx512m', '-cp', cp(), 'CompilationNamespaceView', 'restore', '--config', config, '--input', raw, '--output', restored, '--tool-source', TOOLS[0]], [config, *TOOLS, *ASM, *[r['path'] for r in inv]]) == 0
    strict(label + '-restored', restored / 'classes')

def strict(label, path):
    report = EV / ('trial-' + label + '-strict.json'); inv = inventory(path)
    rc = run('trial-' + label + '-strict', [JAVA, '-Xmx512m', '-cp', ART / 'tools', 'RecoveredClassVerifier', '--original', JAR, '--recompiled', path, '--output', report], [JAR, TOOLS[1], *[r['path'] for r in inv]])
    assert rc in [0, 1]
    d = load(report)
    print(json.dumps({k: d.get(k) for k in ['selected', 'matched', 'mismatched', 'unresolved', 'original_missing']}), flush=True)
    assert run('trial-' + label + '-facts', [JAVA, '-Xmx512m', '-cp', cp(), 'PipelineFacts', JAR, path, EV / ('trial-' + label + '-facts.json'), label], [JAR, *TOOLS, *[r['path'] for r in inv]]) == 0

def final_witness():
    restored = ROOT / 'fabric-mod/build/agent45-wave2/05-armor-recovery/trial-02-restored/classes'
    inv = inventory(restored)
    assert run('09-compiled-complete-child-javap', [JAVAP, '-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', restored, *[r['entry'][:-6].replace('/', '.') for r in inv]], [*[r['path'] for r in inv]]) == 0
    save(EV / 'tool-emissions.json', inventory(ART / 'tools'))
    save(EV / 'restored-emissions.json', inv)

if __name__ == '__main__':
    action = sys.argv[1]
    if action == 'prepare': prepare()
    elif action == 'setup': setup(*sys.argv[2:])
    elif action == 'compile': compile_trial(*sys.argv[2:])
    elif action == 'repair03': repair03()
    elif action == 'compare': compare(sys.argv[2])
    elif action == 'final-witness': final_witness()
    else: raise ValueError(action)
