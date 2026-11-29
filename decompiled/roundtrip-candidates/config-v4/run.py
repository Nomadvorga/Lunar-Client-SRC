"""Offline bounded config-v4. py -3 -B run.py ACTION. No client execution."""
from pathlib import Path
import hashlib, json, os, shutil, subprocess, sys, zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/config-v4'
BUILD = ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-config-v4'
EV = OWN / 'evidence'
RAW = ROOT / 'decompiled/render-complete/raw'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
ORIGINAL = ROOT / 'lunar-original.jar'
ORIGINAL_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
STORE = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
MP = 'com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
DISPATCH = MP + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
CONTEXT = MP + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
QUERY = MP + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
CONTRACT = MP + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
MIGRATION = MP + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR'
SELECTED = [STORE, DISPATCH, CONTEXT, QUERY, CONTRACT, MIGRATION]
LIB = ROOT / 'fabric-mod/tools/production-smoke/libraries'
DEPS = [ORIGINAL, LIB / 'com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar',
        LIB / 'it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar',
        ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar']
ASMROOT = ROOT / 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies'
ASM = [ASMROOT / ('asm' + suffix + '-9.8.jar') for suffix in ['', '-tree', '-commons']]
ASM += [Path(os.environ['USERPROFILE']) / '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar']
MANIFEST = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v4.json'

def sha(path):
    h = hashlib.sha256()
    with Path(path).open('rb') as stream:
        for chunk in iter(lambda: stream.read(1 << 20), b''): h.update(chunk)
    return h.hexdigest()

def relative(path):
    path = Path(path).resolve()
    return path.relative_to(ROOT).as_posix() if path.is_relative_to(ROOT) else str(path)

def write(path, text):
    path = Path(path)
    assert not path.exists(), f'Refusing overwrite: {path}'
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(text, encoding='utf-8', newline='\n')

def dump(path, data): write(path, json.dumps(data, ensure_ascii=False, indent=2) + '\n')

def hashes(paths):
    return [{'path': relative(p), 'sha256': sha(p), 'bytes': p.stat().st_size}
            for p in sorted(set(Path(p).resolve() for p in paths))]

def command(label, args, allowed=(0,)):
    receipt = EV / 'commands' / (label + '.json')
    log = EV / 'commands' / (label + '.log')
    assert not receipt.exists(), f'Completed command exists: {receipt}'
    assert not log.exists(), f'Inspect uncertain command before retry: {log}'
    log.parent.mkdir(parents=True, exist_ok=True)
    args = [str(arg) for arg in args]
    with log.open('wb') as out:
        result = subprocess.run(args, cwd=ROOT, stdout=out, stderr=subprocess.STDOUT, timeout=240)
    dump(receipt, {'command': args, 'cwd': str(ROOT), 'exit': result.returncode,
                   'log': relative(log), 'logSha256': sha(log)})
    print(label, result.returncode, flush=True)
    assert result.returncode in allowed, log.read_text(encoding='utf-8', errors='replace')
    return result.returncode

def save_report(src, dst):
    report = json.loads(Path(src).read_text(encoding='utf-8'))
    strict_path = Path(src).parent / 'class-equivalence.json'
    if strict_path.exists():
        strict = json.loads(strict_path.read_text(encoding='utf-8'))
        strict.pop('original_only', None)
        strict.pop('original_only_entries', None)
        report['strictReport'] = strict
    dump(dst, report)

def setup():
    assert not BUILD.exists() and not MANIFEST.exists()
    assert sha(ORIGINAL) == ORIGINAL_SHA
    for path in DEPS + ASM: assert path.is_file(), path
    BUILD.mkdir(parents=True)
    (BUILD / 'tmp').mkdir()
    protected = [p for p in TOOLS.rglob('*') if p.is_file()]
    protected += DEPS + ASM + [J17 / 'java.exe', J17 / 'javac.exe', J17 / 'javap.exe', J21 / 'java.exe', J21 / 'javac.exe']
    for scope in ['config-v3', 'lifecycle-v3']:
        protected += [p for p in (ROOT / 'decompiled/roundtrip-candidates' / scope).rglob('*') if p.is_file()]
    protected += [ROOT / 'fabric-mod/docs/deobfuscation/roundtrip' / n for n in ['THIRD-CYCLE.md', 'config-v3.md', 'lifecycle-v3.md']]
    protected += [RAW / (owner + '.java') for owner in SELECTED]
    dump(EV / 'protected-before.json', hashes(protected))
    for owner in SELECTED:
        dest = OWN / 'plain/sources' / (owner + '.java')
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(RAW / (owner + '.java'), dest)
    dump(MANIFEST, {'schema': 'original-roundtrip-batch-v1', 'id': 'config-v4', 'release': 17,
        'sourceRoot': relative(OWN / 'plain/sources'), 'sources': [o + '.java' for o in SELECTED],
        'classpath': [relative(p) for p in DEPS]})
    dump(EV / 'source-provenance.json', {'selectedOriginalOwners': SELECTED, 'originalJarSha256': ORIGINAL_SHA,
        'copiedByteIdentically': True, 'sources': hashes([RAW / (o + '.java') for o in SELECTED]),
        'managerSelectedOrCompiled': False, 'sourceExperimentLimit': 3, 'distinctOriginalSourceCount': len(SELECTED),
        'plainAndAdaptedSeparate': True, 'targetLoadedOrExecuted': False})
    with zipfile.ZipFile(ORIGINAL) as jar:
        names = set(jar.namelist())
        prefixes = set()
        for owner in SELECTED:
            bits = owner.split('/')
            for end in range(1, len(bits)):
                name = '/'.join(bits[:end])
                if name + '.class' in names: prefixes.add(name)
        relevant = {n: hashlib.sha256(jar.read(n)).hexdigest() for n in sorted(names)
                    if n in [o + '.class' for o in SELECTED] or n[:-6] in prefixes}
        dump(EV / 'dependency-preflight.json', {'requiredSentry': {n: n in names for n in ['io/sentry/Attachment.class', 'io/sentry/Hint.class']},
            'realLocalDependencyFiles': hashes(DEPS + ASM), 'prefixTypePackageCollisions': sorted(prefixes),
            'originalEntriesSha256': relevant, 'savableExcluded': True,
            'savableBlocker': 'Real io.sentry.Attachment and io.sentry.Hint absent; no stub, body deletion or download permitted.'})
    command('java21-version', [J21 / 'java.exe', '-version'])
    command('javac17-version', [J17 / 'javac.exe', '-version'])
    for i, owner in enumerate(SELECTED):
        command(f'original-{i:02}-javap', [J17 / 'javap.exe', '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, owner.replace('/', '.')])
    print('SETUP COMPLETE')

def plain():
    command('trial-01-plain', [J21 / 'java.exe', '-Xmx768m', '-Djava.io.tmpdir=' + str(BUILD / 'tmp'),
        TOOLS / 'OriginalRoundtrip.java', '--workspace-root', ROOT, '--manifest', MANIFEST,
        '--output', BUILD / 'trial-01-plain/coordinator', '--javac', J17 / 'javac.exe', '--timeout-seconds', '180'], (0, 1))
    save_report(BUILD / 'trial-01-plain/coordinator/report.json', EV / 'trial-01-plain.json')

def lookup():
    data = json.loads(MANIFEST.read_text(encoding='utf-8'))
    data['id'] = 'config-v4-lookup'
    data['hiddenClasspathClasses'] = [o.replace('/', '.') for o in [
        'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
        MP + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC']]
    manifest = OWN / 'lookup/manifest.json'
    dump(manifest, data)
    command('trial-02-lookup', [J21 / 'java.exe', '-Xmx768m', '-Djava.io.tmpdir=' + str(BUILD / 'tmp'),
        TOOLS / 'OriginalRoundtrip.java', '--workspace-root', ROOT, '--manifest', manifest,
        '--output', BUILD / 'trial-02-lookup/coordinator', '--javac', J17 / 'javac.exe', '--timeout-seconds', '180'], (0, 1))
    save_report(BUILD / 'trial-02-lookup/coordinator/report.json', EV / 'trial-02-lookup.json')

def adapted_prepare():
    import difflib
    toolclasses = BUILD / 'tool-classes'
    toolclasses.mkdir()
    shared = ['CompilationNamespaceView.java', 'RestoreSyntheticMethodNames.java', 'PruneDeadFrameLocals.java', 'RecoveredClassVerifier.java']
    command('build-unchanged-tools', [J21 / 'javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-cp', os.pathsep.join(map(str, ASM)), '-d', toolclasses] + [TOOLS / s for s in shared])
    cp = os.pathsep.join(map(str, [toolclasses] + ASM))
    old = json.loads((OWN / 'lookup/manifest.json').read_text(encoding='utf-8'))
    aliases = [(o.replace('.', '/'), 'recovery/configv4/prefix' + str(i) + '/' + o.split('.')[-1])
               for i, o in enumerate(old['hiddenClasspathClasses'])]
    bp = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/'
    aliases += [(bp + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', 'recovery/configv4/builder/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'),
                (bp + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', 'recovery/configv4/SettingGroupFactory')]
    with zipfile.ZipFile(ORIGINAL) as jar:
        config = {'schemaVersion': 1, 'originalJarSha256': ORIGINAL_SHA,
            'aliases': [{'original': a, 'temporary': b, 'originalClassSha256': hashlib.sha256(jar.read(a + '.class')).hexdigest()}
                        for a, b in aliases]}
    spec = OWN / 'adapted/namespace.json'
    dump(spec, config)
    command('build-namespace-view', [J21 / 'java.exe', '-Xmx768m', '-cp', cp, 'CompilationNamespaceView',
        'build-view', '--config', spec, '--input', ORIGINAL, '--output', BUILD / 'namespace-view',
        '--tool-source', TOOLS / 'CompilationNamespaceView.java'])
    changes = []
    for owner in SELECTED:
        before = (OWN / 'plain/sources' / (owner + '.java')).read_text(encoding='utf-8')
        after = before
        if owner == STORE:
            a, b = aliases[-2]
            oldimport = 'import ' + a.replace('/', '.') + ';'
            assert after.count(oldimport) == 1
            after = after.replace(oldimport, 'import ' + b.replace('/', '.') + ';')
            a, b = aliases[-1]
            expression = a.replace('/', '.') + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC('
            assert after.count(expression) == 1
            after = after.replace(expression, b.replace('/', '.') + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(')
        if owner == DISPATCH:
            oldlocals = '        int n;\n        int n2 = n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;'
            assert after.count(oldlocals) == 1
            after = after.replace(oldlocals, '        int n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;')
        write(OWN / 'adapted/sources' / (owner + '.java'), after)
        if before != after:
            changes.append(''.join(difflib.unified_diff(before.splitlines(True), after.splitlines(True),
                fromfile='plain/' + owner + '.java', tofile='adapted/' + owner + '.java')))
    write(OWN / 'adapted/source.patch', ''.join(changes))
    old['id'] = 'config-v4-adapted'
    old['sourceRoot'] = relative(OWN / 'adapted/sources')
    old['classpath'].insert(0, relative(BUILD / 'namespace-view/view.jar'))
    old['hiddenClasspathClasses'] = [a.replace('/', '.') for a, b in aliases]
    dump(OWN / 'adapted/manifest.json', old)

def adapted_compile():
    command('trial-03-adapted', [J21 / 'java.exe', '-Xmx768m', '-Djava.io.tmpdir=' + str(BUILD / 'tmp'),
        TOOLS / 'OriginalRoundtrip.java', '--workspace-root', ROOT, '--manifest', OWN / 'adapted/manifest.json',
        '--output', BUILD / 'trial-03-adapted/coordinator', '--javac', J17 / 'javac.exe', '--timeout-seconds', '180'], (0, 1))
    save_report(BUILD / 'trial-03-adapted/coordinator/report.json', EV / 'trial-03-adapted.json')

def toolcp(): return os.pathsep.join(map(str, [BUILD / 'tool-classes'] + ASM))

def strict(label, classes, original=ORIGINAL):
    output = BUILD / (label + '.json')
    command(label, [J21 / 'java.exe', '-Xmx768m', '-cp', BUILD / 'tool-classes', 'RecoveredClassVerifier',
        '--original', original, '--recompiled', classes, '--output', output], (0, 1))
    data = json.loads(output.read_text(encoding='utf-8'))
    for key in ['original_only', 'original_only_entries']: data.pop(key, None)
    dump(EV / (label + '.json'), data)
    emitted = sorted(p.relative_to(classes).as_posix() for p in Path(classes).rglob('*.class'))
    assert emitted == sorted(r['entry'] for r in data['results'])
    assert len(emitted) == data['selected'] == 7
    return data

def restore():
    command('inverse-type-restore', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'CompilationNamespaceView',
        'restore', '--config', OWN / 'adapted/namespace.json', '--input', BUILD / 'trial-03-adapted/coordinator/classes',
        '--output', BUILD / 'restored', '--tool-source', TOOLS / 'CompilationNamespaceView.java'])
    strict('strict-restored', BUILD / 'restored/classes')

def names():
    command('build-readonly-evidence-tool', [J21 / 'javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-cp', toolcp(), '-d', BUILD / 'tool-classes', OWN / 'ConfigV4Evidence.java'])
    command('metadata-name-correspondence', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'ConfigV4Evidence',
        'map', ORIGINAL, BUILD / 'restored/classes', EV / 'restored-facts-and-name-correspondence.json', OWN / 'adapted/names.tsv'])

def names_resume():
    command('build-readonly-evidence-tool-02', [J21 / 'javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-cp', toolcp(), '-d', BUILD / 'tool-classes', OWN / 'ConfigV4Evidence.java'])
    command('metadata-name-correspondence-02', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'ConfigV4Evidence',
        'map', ORIGINAL, BUILD / 'restored/classes', EV / 'restored-facts-and-name-correspondence.json', OWN / 'adapted/names.tsv'])

def names_recover():
    command('build-readonly-evidence-tool-03', [J21 / 'javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-cp', toolcp(), '-d', BUILD / 'tool-classes', OWN / 'ConfigV4Evidence.java'])
    command('metadata-name-correspondence-03', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'ConfigV4Evidence',
        'map', ORIGINAL, BUILD / 'restored/classes', EV / 'restored-facts-and-name-correspondence.json', EV / 'names-recovery.tsv'])
    assert (OWN / 'adapted/names.tsv').read_bytes() == (EV / 'names-recovery.tsv').read_bytes()
    command('restore-synthetic-names', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'RestoreSyntheticMethodNames',
        BUILD / 'restored/classes', OWN / 'adapted/names.tsv', BUILD / 'named-classes', BUILD / 'names-audit.json'])
    strict('strict-named', BUILD / 'named-classes')
    command('named-uncapped-facts', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'ConfigV4Evidence',
        'facts', ORIGINAL, BUILD / 'named-classes', EV / 'named-uncapped-facts.json'])

def prune():
    command('prune-input-snapshot', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'PruneDeadFrameLocals',
        '--snapshot', '--input', BUILD / 'named-classes', '--report', BUILD / 'prune-input.tsv'])
    command('prune-compact-once', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'PruneDeadFrameLocals',
        '--input', BUILD / 'named-classes', '--expect-input', BUILD / 'prune-input.tsv',
        '--source', TOOLS / 'PruneDeadFrameLocals.java', '--encoding', 'compact',
        '--output', BUILD / 'pruned-classes', '--report', BUILD / 'pruning.json'])
    strict('strict-final-all-seven', BUILD / 'pruned-classes')
    command('final-uncapped-facts', [J21 / 'java.exe', '-Xmx768m', '-cp', toolcp(), 'ConfigV4Evidence',
        'facts', ORIGINAL, BUILD / 'pruned-classes', EV / 'final-uncapped-facts.json'])
    packed = BUILD / 'named-candidate-preservation-input.jar'
    assert not packed.exists()
    with zipfile.ZipFile(packed, 'x', compression=zipfile.ZIP_DEFLATED) as jar:
        for path in sorted((BUILD / 'named-classes').rglob('*.class')):
            jar.write(path, path.relative_to(BUILD / 'named-classes').as_posix())
    gate = strict('strict-named-to-pruned-preservation', BUILD / 'pruned-classes', packed)
    assert gate['unresolved'] == gate['original_missing'] == 0 and not gate['errors']
    assert all(d['fact'].endswith('/Code/StackMapTable') for r in gate['results'] for d in r['differences'])
    dump(EV / 'preservation-gate.json', {'everyEmittedClassCompared': True, 'selected': 7,
        'onlyStackMapTableDiffers': True, 'candidateInputJar': relative(packed), 'candidateInputJarSha256': sha(packed),
        'rawByteGuard': relative(BUILD / 'pruning.json'), 'noOriginalCodeOrFrameInputToPruner': True})

if __name__ == '__main__':
    globals()[sys.argv[1]]()
