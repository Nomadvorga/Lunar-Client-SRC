"""Bounded offline lifecycle-v5 settings proof; no target class loading/execution.

Historical v2/v3/v4 measurements are read-only. Each command has a non-replay
receipt. The new pipeline measures a two-unit source closure and applies the
unchanged candidate-only liveness transformer, never original code/frame bytes.
"""
from pathlib import Path
import hashlib
import json
import os
import shutil
import subprocess
import sys
import zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/lifecycle-v5-settings'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
OLD = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v2'
BASE = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
P = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
NAMES = [P + '/COCIOCRRHIIRIROIHICIROOIIHCHIR.java',
         P + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR.java']
HIDDEN = [P + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
          'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC']
JAR_HASH = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE_HASH = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''):
            h.update(b)
    return h.hexdigest()


def rec(p):
    return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)


def save(p, obj):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(obj, f, indent=2)
        f.write('\n')


def text(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        f.write(value)


def read(p):
    return json.loads(p.read_text(encoding='utf-8'))


def checked(records):
    for r in records:
        if sha(ROOT / r['path']) != r['sha256']:
            raise RuntimeError('Protected input changed: ' + r['path'])


def command(label, argv, inputs=(), allowed=(0,), role='tool', timeout=240):
    receipt = EV / 'commands' / (label + '.json')
    argv = list(map(str, argv))
    pins = [rec(p) for p in inputs]
    if receipt.exists():
        old = read(receipt)
        if old.get('status') != 'COMPLETED' or old['command'] != argv or old['inputs'] != pins or old['exit_code'] not in allowed:
            raise RuntimeError('Incomplete/drifted receipt; refusing command replay: ' + rel(receipt))
        checked(old['inputs'])
        print('Read completed receipt without execution:', label, flush=True)
        return old
    value = dict(status='STARTED', role=role, command=argv, cwd=rel(ROOT), inputs=pins)
    save(receipt, value)
    try:
        result = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=timeout)
    except Exception as error:
        value.update(status='INTERRUPTED', error=str(error))
        receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
        raise
    value.update(status='COMPLETED', exit_code=result.returncode,
                 stdout=result.stdout.decode('utf-8', errors='replace'),
                 stderr=result.stderr.decode('utf-8', errors='replace'))
    receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
    checked(pins)
    print(label, 'exit=' + str(result.returncode), (value['stdout'] + value['stderr'])[-900:].strip(), flush=True)
    if result.returncode not in allowed:
        raise RuntimeError(label + ' failed; inspect durable receipt')
    return value


def inputs():
    return read(EV / 'inputs.json')


def cp():
    return os.pathsep.join([str(BUILD / 'tools')] + [str(ROOT / r['path']) for r in inputs()['asm']])


def setup():
    if EV.exists() or BUILD.exists():
        raise RuntimeError('Setup output exists; inspect before continuing')
    EV.mkdir(parents=True)
    BUILD.mkdir(parents=True)
    prior = read(ROOT / 'decompiled/roundtrip-candidates/lifecycle-v3/evidence/setup/inputs.json')
    deps = [ROOT / r['path'] for r in prior['dependencies']]
    checked(prior['dependencies'])
    asm = [ROOT / r['copy'] for r in prior['asm_helper_only']]
    asm += [ROOT / 'decompiled/roundtrip-candidates/verified-source-bundle-v4/dependencies/asm-analysis-9.8.jar']
    shared = [TOOLS / (n + '.java') for n in ('OriginalSourceCompiler', 'RecoveredClassVerifier', 'PruneDeadFrameLocals')]
    executables = [J17 / 'javac.exe', J17 / 'java.exe', J17 / 'javap.exe', J21 / 'java.exe']
    assert sha(ROOT / 'lunar-original.jar') == JAR_HASH
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == ORACLE_HASH
    oldfiles = set()
    roots = [ROOT / ('decompiled/roundtrip-candidates/lifecycle-' + version) for version in ('v2', 'v3', 'v4')]
    for oldroot in roots:
        oldfiles.update(p.resolve() for p in oldroot.rglob('*') if p.is_file())
    oldfiles.update(deps + asm + shared + executables)
    for version in ('v2', 'v3', 'v4'):
        oldfiles.add(ROOT / ('fabric-mod/docs/deobfuscation/roundtrip/lifecycle-' + version + '.md'))
    oldfiles.update([BASE / 'cumulative-ledger.json', BASE / 'adapted-class-index.json',
                     ROOT / 'decompiled/roundtrip-candidates/cycle-v5-coordination/README.md'])
    save(EV / 'protected-before.json', dict(roots=[rel(p) for p in roots],
         files=[rec(p) for p in sorted(oldfiles)]))
    save(EV / 'inputs.json', dict(dependencies=[rec(p) for p in deps], asm=[rec(p) for p in asm],
         shared_tools=[rec(p) for p in shared], executables=[rec(p) for p in executables]))
    provenance = []
    for name in NAMES:
        src = OLD / 'sources' / name
        dst = OWN / 'sources' / name
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(src, dst)
        provenance.append(dict(previous=rec(src), candidate=rec(dst), byte_identical=True,
                               source_repairs='None: prior complete sources have only proven frame differences.'))
    ordinary = read(BASE / 'cumulative-ledger.json')['structurally_matched_entries_any_batch']
    adapted = [r['entry'] for r in read(BASE / 'adapted-class-index.json')['classes']]
    assert len(set(ordinary)) == 155 and len(set(adapted)) == 23
    selected = [n[:-5] + '.class' for n in NAMES]
    assert not set(selected) & (set(ordinary) | set(adapted))
    save(EV / 'source-provenance.json', dict(units=provenance,
         inherited_proof_read_not_replayed=[rec(OLD / 'evidence' / n) for n in ('support-isolated-seven.json', 'support-seven-two-collisions.json')]))
    save(EV / 'baseline-dedup.json', dict(ordinary_ledger=rec(BASE / 'cumulative-ledger.json'),
         adapted_index=rec(BASE / 'adapted-class-index.json'), baseline_ordinary=155, baseline_adapted=23,
         selected_entries=selected, ordinary_overlaps=[], adapted_overlaps=[], all_selected_new=True))
    save(OWN / 'selection.json', dict(schema='lifecycle-v5-adapted-source-selection-v1', release=17,
         sourceRoot=rel(OWN / 'sources'), sources=NAMES, selectedEntries=selected,
         classpath=[rel(p) for p in deps], hiddenClasspathClasses=[n.replace('/', '.') for n in HIDDEN],
         classification='source-derived-adapted', candidateOnlyTransformation='PruneDeadFrameLocals --encoding compact',
         maximum_source_compiler_experiments=3, maximum_optional_final_registered_subset=1,
         reason_new='New two-unit complete settings source closure plus candidate-only frame liveness, absent from sealed lifecycle trials.',
         excluded_annotation_blocked_controllers=True))
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        names = set(jar.namelist())
        collision = []
        for n in HIDDEN:
            witness = sorted(e for e in names if e.startswith(n + '/') and e.endswith('.class'))[0]
            collision.append(dict(hidden_class=n + '.class', hidden_sha256=hashlib.sha256(jar.read(n + '.class')).hexdigest(),
                 package_witness=witness, witness_sha256=hashlib.sha256(jar.read(witness)).hexdigest()))
        selected_hashes = [dict(entry=n, sha256=hashlib.sha256(jar.read(n)).hexdigest()) for n in selected]
    save(EV / 'original-class-and-collision-identities.json', dict(original_jar=rec(ROOT / 'lunar-original.jar'),
         selected=selected_hashes, lookup_only_exclusions=collision, original_bytes_rewritten=False))
    command('javac17-version', [J17 / 'javac.exe', '-version'], [J17 / 'javac.exe'], role='version')
    command('java17-version', [J17 / 'java.exe', '-version'], [J17 / 'java.exe'], role='version')
    command('java21-version', [J21 / 'java.exe', '-version'], [J21 / 'java.exe'], role='version')
    (BUILD / 'tools').mkdir()
    (BUILD / 'empty-sourcepath').mkdir()
    command('compile-unchanged-tools', [J17 / 'javac.exe', '-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none', '-g:none',
         '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', os.pathsep.join(map(str, asm)), '-d', BUILD / 'tools'] + shared,
         shared + asm, role='tool-compile')
    for n in selected:
        value = command('original-' + n.rsplit('/', 1)[1][:-6] + '-javap',
             [J17 / 'javap.exe', '-v', '-p', '-c', '-s', '-classpath', ROOT / 'lunar-original.jar', n[:-6].replace('/', '.')],
             [J17 / 'javap.exe', ROOT / 'lunar-original.jar'], role='disassembly')
        text(EV / 'disassembly' / ('original-' + n.rsplit('/', 1)[1][:-6] + '.txt'), value['stdout'])
    print('Setup complete; no target-source compilation or strict oracle run yet.', flush=True)


def verify(stage, classes):
    files = sorted(classes.rglob('*.class'))
    assert files, 'No emitted classes to verify'
    full = BUILD / (stage + '-strict-full.json')
    command(stage + '-strict', [J21 / 'java.exe', '-Xmx768m', '-cp', BUILD / 'tools', 'RecoveredClassVerifier',
         '--original', ROOT / 'lunar-original.jar', '--recompiled', classes, '--output', full],
         [TOOLS / 'RecoveredClassVerifier.java', ROOT / 'lunar-original.jar'] + files, allowed=(0, 1), role='strict-oracle')
    report = read(full)
    entries = [p.relative_to(classes).as_posix() for p in files]
    assert sorted(entries) == sorted(r['entry'] for r in report['results'])
    assert report['selected'] == len(files)
    report.pop('original_only', None)
    report['full_report'] = rec(full)
    report['all_emitted_classes_verified'] = True
    save(EV / (stage + '-strict.json'), report)
    print(stage, {k: report[k] for k in ('selected', 'matched', 'mismatched', 'unresolved')}, flush=True)


def trial():
    checked(read(EV / 'protected-before.json')['files'])
    raw = BUILD / 'raw-classes'
    if raw.exists():
        raise RuntimeError('Trial output already exists; no automatic replay')
    raw.mkdir()
    deps = [ROOT / r['path'] for r in inputs()['dependencies']]
    sources = [OWN / 'sources' / n for n in NAMES]
    args = ['--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
            '-sourcepath', str(BUILD / 'empty-sourcepath'), '-classpath', os.pathsep.join(map(str, deps)), '-d', str(raw)] + list(map(str, sources))
    argfile = EV / 'compiler-worker.args'
    text(argfile, '\0'.join(args))
    save(EV / 'compiler-arguments.json', dict(options_and_explicit_sources=args, compiler_worker_source=rec(TOOLS / 'OriginalSourceCompiler.java'),
         source_count=len(sources), actual_jdk=rec(J17 / 'java.exe'), proc_none=True, implicit_none=True, empty_sourcepath=True))
    command('trial-01-two-settings-compile', [J17 / 'java.exe', '-Xmx768m', '-cp', BUILD / 'tools', 'OriginalSourceCompiler',
         '--arguments', argfile, '--source-count', str(len(sources)), '--hidden-classes', ','.join(n.replace('/', '.') for n in HIDDEN)],
         sources + deps + [argfile, TOOLS / 'OriginalSourceCompiler.java', J17 / 'java.exe'], allowed=(0, 1), role='target-source-compile')
    emitted = sorted(raw.rglob('*.class'))
    save(EV / 'emitted-source-closure.json', dict(source_units=[rec(p) for p in sources],
         emitted=[dict(entry=p.relative_to(raw).as_posix(), sha256=sha(p)) for p in emitted],
         no_other_sources_compiled=True, target_classes_loaded_or_executed=False))
    if emitted:
        verify('raw', raw)
    if not emitted:
        raise RuntimeError('No emitted classes; compile failure preserved')
    snapshot = BUILD / 'raw-input-snapshot.tsv'
    command('prune-input-snapshot', [J21 / 'java.exe', '-Xmx768m', '-cp', cp(), 'PruneDeadFrameLocals',
         '--snapshot', '--input', raw, '--report', snapshot], emitted + [TOOLS / 'PruneDeadFrameLocals.java'], role='candidate-transform-snapshot')
    transformed = BUILD / 'pruned-classes'
    report = BUILD / 'frame-pruning.json'
    command('prune-compact-candidate-frames', [J21 / 'java.exe', '-Xmx768m', '-cp', cp(), 'PruneDeadFrameLocals',
         '--input', raw, '--expect-input', snapshot, '--source', TOOLS / 'PruneDeadFrameLocals.java',
         '--encoding', 'compact', '--output', transformed, '--report', report],
         emitted + [snapshot, TOOLS / 'PruneDeadFrameLocals.java'], role='candidate-transform')
    shutil.copyfile(snapshot, EV / snapshot.name)
    shutil.copyfile(report, EV / report.name)
    verify('adapted', transformed)
    for p in sorted(transformed.rglob('*.class')):
        value = command('adapted-' + p.stem + '-javap', [J17 / 'javap.exe', '-v', '-p', '-c', '-s', p],
                        [J17 / 'javap.exe', p], role='disassembly')
        text(EV / 'disassembly' / ('adapted-' + p.stem + '.txt'), value['stdout'])
    with zipfile.ZipFile(OWN / 'class-and-full-report-proof.zip', 'x', compression=zipfile.ZIP_DEFLATED, compresslevel=9) as archive:
        for stage, folder in [('raw', raw), ('adapted', transformed)]:
            for p in sorted(folder.rglob('*.class')):
                archive.write(p, stage + '/' + p.relative_to(folder).as_posix())
            archive.write(BUILD / (stage + '-strict-full.json'), stage + '/strict-full.json')
    with zipfile.ZipFile(OWN / 'class-and-full-report-proof.zip') as archive:
        assert archive.testzip() is None
        expected = set()
        for stage, folder in [('raw', raw), ('adapted', transformed)]:
            for p in sorted(folder.rglob('*.class')):
                key = stage + '/' + p.relative_to(folder).as_posix()
                expected.add(key)
                assert hashlib.sha256(archive.read(key)).hexdigest() == sha(p)
            key = stage + '/strict-full.json'
            expected.add(key)
            assert hashlib.sha256(archive.read(key)).hexdigest() == sha(BUILD / (stage + '-strict-full.json'))
        assert expected == set(archive.namelist())
    checked(read(EV / 'protected-before.json')['files'])
    print('Trial and all-emitted-class comparison complete; durable proof archive checked.', flush=True)


if __name__ == '__main__':
    {'setup': setup, 'trial': trial}[sys.argv[1]]()
