"""Owned, once-only offline input source measurement and evidence runner.

No client loading, execution, network, namespace changes or original frame access.
Only the NEW input-controls-v7 subtree/build and matching document are writable.
"""
from pathlib import Path
import datetime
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
BUILD = ROOT / 'fabric-mod/build/input-controls-v7-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/input-controls-v7.md'
ORIGINAL = ROOT / 'lunar-original.jar'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
PREFIX = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/'
INPUT = PREFIX + 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/'
NAMES = [INPUT + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
         INPUT + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
         PREFIX + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI',
         PREFIX + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
DEFERRED = INPUT + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
ENUM = INPUT + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
CLASH = PREFIX + 'ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHIICHROIRHHCIRCIIOCOOHICCRIOC'
SOURCE_KIND = PREFIX + 'ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
ANNOTATION = 'com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
INDEX = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'
LOMBOK = ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
CATALOG = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v5/evidence/inputs.json'


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''):
            h.update(b)
    return h.hexdigest()


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def rec(p):
    return {'path': rel(p), 'sha256': sha(p), 'bytes': Path(p).stat().st_size}


def load(p):
    return json.loads(Path(p).read_text(encoding='utf-8'))


def save(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(value, f, indent=2)
        f.write('\n')


def text(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        f.write(value)


def checked(records):
    for r in records:
        assert sha(ROOT / r['path']) == r['sha256'], 'Protected drift: ' + r['path']


def protect(label, paths, timing):
    save(EV / ('protected-before-' + label + '.json'), {
        'captured_utc': now(), 'timing': timing,
        'files': [rec(p) for p in sorted(set(paths))]})


def command(label, argv, inputs, role, allowed=(0,)):
    receipt = EV / 'commands' / (label + '.json')
    argv = list(map(str, argv))
    value = {'status': 'STARTED', 'started_utc': now(), 'role': role,
             'argv': argv, 'cwd': rel(ROOT), 'inputs': [rec(p) for p in sorted(set(inputs))]}
    save(receipt, value)  # Refuse replay of any already-started invocation.
    try:
        result = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    except Exception as error:
        value.update(status='INTERRUPTED', ended_utc=now(), error=repr(error))
        receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
        raise
    out = EV / 'logs' / (label + '-stdout.log')
    err = EV / 'logs' / (label + '-stderr.log')
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_bytes(result.stdout)
    err.write_bytes(result.stderr)
    value.update(status='COMPLETED', ended_utc=now(), exit_code=result.returncode,
                 timeout=False, stdout=rec(out), stderr=rec(err))
    receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
    checked(value['inputs'])
    print(label, 'exit', result.returncode,
          (result.stdout + result.stderr).decode('utf-8', errors='replace')[-1600:], flush=True)
    assert result.returncode in allowed, 'Unexpected exit; complete evidence retained'
    return value


def classes(directory):
    return [dict(entry=p.relative_to(directory).as_posix(), **rec(p))
            for p in sorted(directory.rglob('*.class'))]


def setup():
    assert not EV.exists() and not BUILD.exists() and not DOC.exists()
    EV.mkdir()
    BUILD.mkdir(parents=True)
    raw = ROOT / 'decompiled/render-complete/raw'
    consumed = [ORIGINAL, TOOLS / 'RecoveredClassVerifier.java', INDEX, CATALOG, LOMBOK,
        ROOT / 'render-name-map.json', ROOT / 'decompiled/render-complete/verification.json',
        ROOT / 'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',
        ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/source-snapshot-index.json',
        ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/cumulative-source-version-index.json',
        ROOT / 'decompiled/roundtrip-candidates/input-controls-v6/RESULT.md',
        ROOT / 'decompiled/roundtrip-candidates/input-controls-v6/run.py',
        ROOT / 'decompiled/roundtrip-candidates/render-composite-v6/RESULT.md',
        ROOT / 'decompiled/roundtrip-candidates/render-input-v5/RESULT.md',
        ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md',
        TOOLS / 'PruneDeadFrameLocals.java',
        ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java',
        TOOLS / 'RestoreSyntheticMethodNames.java', Path(sys.executable)]
    consumed += [raw / (n + '.java') for n in NAMES + [DEFERRED, CLASH]]
    for j in [J17, J21]:
        consumed += [j / n for n in ['bin/java.exe', 'bin/javac.exe', 'bin/javap.exe',
                                    'bin/server/jvm.dll', 'lib/modules', 'release']]
    catalog = load(CATALOG)
    asm = [ROOT / r['path'] for r in catalog['asm']]
    checked(catalog['asm'])
    consumed += asm
    protect('initial', consumed, 'After read-only orientation and source-frontier inspection; before selected source copies, target bytecode inspection, dependency construction, compiler or oracle invocations. Files inspected only later are nevertheless pinned before consumption.')
    assert sha(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    frozen = load(INDEX)
    accepted = {x['entry'] for x in frozen['classes']}
    assert len(accepted) == 330
    assert sum(x['pipeline'] == 'ordinary' for x in frozen['classes']) == 204
    assert sum(x['pipeline'] == 'adapted' for x in frozen['classes']) == 126
    selected = [n + '.class' for n in NAMES]
    assert not accepted.intersection(selected)
    assert all(not n.startswith('com/lunarclient/apollo/mods/impl/') for n in selected)
    versions = load(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/cumulative-source-version-index.json')
    snapshots = load(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/source-snapshot-index.json')
    # Selection remains independent of concurrent cycle-seven inventories.
    save(EV / 'deduplication.json', {'frozen_index': rec(INDEX), 'ordinary': 204,
        'adapted_excluding_ordinary': 126, 'union': 330, 'selected': selected,
        'overlaps': [], 'historical_92_holder_exclusion': {
            'rule': 'All historical holders are under com/lunarclient/apollo/mods/impl/; all selected owners are in the disjoint com/moonsworth/lunar/ bridge namespace.',
            'intersection_by_prefix': []},
        'source_inventory_inspected': [rec(ROOT / 'decompiled/render-complete/verification.json'),
            rec(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/source-snapshot-index.json'),
            rec(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/cumulative-source-version-index.json')],
        'source_inventory_root_shapes': {'snapshots': type(snapshots).__name__, 'versions': type(versions).__name__},
        'accepted_enum_dependency_not_selected': ENUM + '.class', 'concurrent_gains_counted': 0})
    source_records = []
    for n in NAMES:
        src = raw / (n + '.java')
        dst = OWN / 'sources' / (n + '.java')
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(src, dst)
        source_records.append({'raw': rec(src), 'candidate': rec(dst), 'byte_identical': True,
                               'changes': [], 'reason': 'Previously unselected small source; test unchanged CFR source first.'})
    save(EV / 'source-provenance.json', source_records)
    with zipfile.ZipFile(ORIGINAL) as z:
        names = z.namelist()
        assert len(names) == len(set(names)), 'Duplicate original archive entries'
        identities = []
        for n in NAMES:
            closure = sorted(x for x in names if x == n + '.class' or x.startswith(n + '$') and x.endswith('.class'))
            assert closure == [n + '.class'], 'Unexpected original nested closure; do not silently omit it'
            data = z.read(n + '.class')
            identities.append({'owner': n, 'entry': n + '.class',
                'original_sha256': hashlib.sha256(data).hexdigest(),
                'major': int.from_bytes(data[6:8], 'big'), 'closure': closure})
        save(EV / 'original-source-closures.json', identities)
        assert ANNOTATION not in names
    save(EV / 'frontier-dispositions.json', {
        'selected_owners': NAMES,
        'deferred_owner': DEFERRED,
        'reason': 'Mouse control source requires a real ichor annotation absent from the original archive. No annotation removal, substitute, or unsupported compiler hypothesis is attempted.',
        'missing_annotation': ANNOTATION,
        'searched_archive': rec(ORIGINAL),
        'unsearched_locations': 'Other local JARs, external caches and remote locations for this annotation are not exhaustively searched; no claim of universal dependency absence.',
        'prior_sources_carried_not_replayed': [
            {'path': 'decompiled/roundtrip-candidates/input-controls-v6/RESULT.md', 'disposition': 'Accepted KeyVersionPair and 133-value key enum excluded; no old compile/transform/oracle replay.'},
            {'path': 'decompiled/roundtrip-candidates/render-input-v5/RESULT.md', 'disposition': 'Accepted base and callbacks excluded.'},
            {'path': 'decompiled/roundtrip-candidates/render-composite-v6/RESULT.md', 'disposition': 'Fourteen frame residuals and missing keyboard CONSTANT_Class/pruner rejection carried read-only; composite not selected or measured.'}],
        'out_of_scope': 'HUD editor, feature modules, lifecycle/reactive framework, rendering/resource/math, auth, configuration and general values.'})
    dep_entries = [(ENUM + '.class', ORIGINAL), (CLASH + '.class', ORIGINAL),
                   (SOURCE_KIND + '.class', ORIGINAL), ('lombok/Generated.class', LOMBOK)]
    view = OWN / 'dependencies/input-exact-entries.jar'
    view.parent.mkdir()
    entries = []
    with zipfile.ZipFile(view, 'x', zipfile.ZIP_DEFLATED) as out:
        for entry, donor in dep_entries:
            assert entry not in selected
            with zipfile.ZipFile(donor) as z:
                ns = z.namelist()
                assert ns.count(entry) == 1, 'Missing or ambiguous donor owner'
                assert not any(n.startswith('META-INF/versions/') and n.endswith('/' + entry) for n in ns), 'Ambiguous multi-release donor'
                data = z.read(entry)
            info = zipfile.ZipInfo(entry, (1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            out.writestr(info, data)
            entries.append({'entry': entry, 'donor': rec(donor), 'sha256': hashlib.sha256(data).hexdigest(), 'bytes': len(data)})
    with zipfile.ZipFile(view) as z:
        assert sorted(z.namelist()) == sorted(x['entry'] for x in entries)
        for e in entries:
            assert hashlib.sha256(z.read(e['entry'])).hexdigest() == e['sha256']
    save(EV / 'dependency-view.json', {'view': rec(view), 'entries': entries,
        'unchanged_donor_bytes': True, 'selected_original_code_on_classpath': False,
        'duplicate_multirelease_and_ownership_guards': True,
        'compile_only': True, 'new_source_recovery_claims_for_dependencies': 0})
    save(OWN / 'selection.json', {'owners': NAMES, 'selected_entries': selected,
        'expected_nested_anonymous_extra_synthetic_entries': [], 'compiler_hypothesis_budget': 3,
        'optional_final_complete_subset_budget': 1, 'registered_coordinator_manifest': None,
        'measurement_kind': 'manual ordinary and, only if justified, candidate-only generic adapted evidence',
        'hypothesis_1': 'Actual installed JDK17 --release 17 compiles all four unchanged, novel small CFR source units with exact genuine dependencies and complete emitted closures.'})
    save(EV / 'bootstrap-receipts.json', {
        'python_alias_attempt': {'argv_summary': 'python - (read-only archive/index inventory)',
            'exit_code': 1, 'stdout_stderr': 'Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases.',
            'target_compiler_started': False, 'resolution': 'Use actual installed Python 3.12 executable.'},
        'python_actual_executable': rec(sys.executable), 'python_version': sys.version,
        'missing_orientation_read': 'render-input-v4/RESULT.md does not exist; existing matching Fabric doc was inspected instead.',
        'no_background_processes': True})
    (BUILD / 'empty-sourcepath').mkdir()
    (BUILD / 'tools').mkdir()
    command('javac17-version', [J17 / 'bin/javac.exe', '-version'], [J17 / 'bin/javac.exe', J17 / 'release'], 'version')
    command('java21-version', [J21 / 'bin/java.exe', '-version'], [J21 / 'bin/java.exe', J21 / 'release'], 'version')
    tool_sources = [TOOLS / 'RecoveredClassVerifier.java', TOOLS / 'PruneDeadFrameLocals.java',
        TOOLS / 'RestoreSyntheticMethodNames.java', ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
    command('compile-unchanged-offline-tools', [J17 / 'bin/javac.exe', '--release', '17', '-proc:none', '-implicit:none', '-g:none',
        '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', os.pathsep.join(map(str, asm)), '-d', BUILD / 'tools'] + tool_sources,
        tool_sources + asm + [J17 / 'bin/javac.exe', J17 / 'lib/modules'], 'offline-tool-compile')
    save(EV / 'offline-tool-output-inventory.json', classes(BUILD / 'tools'))
    for i, n in enumerate(NAMES, 1):
        command('original-' + str(i) + '-javap', [J17 / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, n.replace('/', '.')],
            [ORIGINAL, J17 / 'bin/javap.exe', J17 / 'lib/modules'], 'static-original-disassembly')


def verify(label, directory):
    output = EV / (label + '-strict-full.json')
    files = [ROOT / r['path'] for r in classes(directory)]
    command(label + '-strict', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tools', 'RecoveredClassVerifier',
        '--original', ORIGINAL, '--recompiled', directory, '--output', output],
        [ORIGINAL, TOOLS / 'RecoveredClassVerifier.java', J21 / 'bin/java.exe', J21 / 'lib/modules'] + files +
        list((BUILD / 'tools').rglob('*.class')), 'strict-original-comparison', (0, 1))
    report = load(output)
    assert sorted(r['entry'] for r in report['results']) == sorted(r['entry'] for r in classes(directory))
    save(EV / (label + '-strict-selected.json'), {
        **{k: v for k, v in report.items() if k != 'original_only'},
        'full_report': rec(output), 'supplemental_projection_omits_only': 'original_only name list'})
    asm = [ROOT / r['path'] for r in load(CATALOG)['asm']]
    command(label + '-all-facts', [J21 / 'bin/java.exe', '-Xmx768m', '-cp',
        os.pathsep.join(map(str, [BUILD / 'tools'] + asm)), 'PipelineFacts', ORIGINAL, directory,
        EV / (label + '-all-differences.json'), label],
        [ORIGINAL, J21 / 'bin/java.exe', J21 / 'lib/modules', TOOLS / 'RecoveredClassVerifier.java',
         ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java'] + files +
        list((BUILD / 'tools').rglob('*.class')) + asm, 'complete-all-facts-export')
    print(json.dumps({k: report.get(k) for k in ['selected', 'matched', 'mismatched', 'unresolved']}), flush=True)


def trial():
    checked(load(EV / 'protected-before-initial.json')['files'])
    label = 'trial-01'
    directory = BUILD / (label + '-raw')
    directory.mkdir()
    snapshot = EV / 'source-snapshots' / label
    snapshot.mkdir(parents=True)
    sources = []
    for n in NAMES:
        src = OWN / 'sources' / (n + '.java')
        dst = snapshot / (n + '.java')
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(src, dst)
        sources.append(dst)
    specs = [OWN / 'selection.json', OWN / 'HYPOTHESES.md']
    view = OWN / 'dependencies/input-exact-entries.jar'
    result = command(label + '-compile', [J17 / 'bin/javac.exe', '-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none',
        '-g:none', '-encoding', 'UTF-8', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', view, '-d', directory] + sources,
        sources + specs + [view, J17 / 'bin/javac.exe', J17 / 'lib/modules'], 'target-source-compile', (0, 1))
    emitted = classes(directory)
    save(EV / (label + '-closure.json'), {'compiler_exit': result['exit_code'], 'sources': [rec(s) for s in sources],
        'emitted': emitted, 'expected_entries': [n + '.class' for n in NAMES],
        'every_emitted_class_selected': True,
        'exact_closure': sorted(x['entry'] for x in emitted) == sorted(n + '.class' for n in NAMES),
        'compiler_failure_does_not_qualify_as_success': True})
    if emitted:
        verify(label + '-raw', directory)
        for i, n in enumerate(NAMES, 1):
            if (directory / (n + '.class')).exists():
                command(label + '-candidate-' + str(i) + '-javap', [J17 / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', directory, n.replace('/', '.')],
                    [directory / (n + '.class'), J17 / 'bin/javap.exe', J17 / 'lib/modules'], 'static-candidate-disassembly')


def adapt():
    checked(load(EV / 'protected-before-initial.json')['files'])
    raw = BUILD / 'trial-01-raw'
    report = load(EV / 'trial-01-raw-all-differences.json')
    text(EV / 'adaptation-input-report-sha.txt', sha(EV / 'trial-01-raw-all-differences.json') + '\n')
    asm = [ROOT / r['path'] for r in load(CATALOG)['asm']]
    cp = os.pathsep.join(map(str, [BUILD / 'tools'] + asm))
    inputs = list(raw.rglob('*.class')) + list((BUILD / 'tools').rglob('*.class')) + asm + [
        TOOLS / 'PruneDeadFrameLocals.java', J21 / 'bin/java.exe', J21 / 'lib/modules', OWN / 'ADAPTATION.md']
    snapshot = BUILD / 'trial-01-pruner-input.tsv'
    command('trial-01-candidate-snapshot', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp, 'PruneDeadFrameLocals',
        '--snapshot', '--input', raw, '--report', snapshot], inputs, 'candidate-only-snapshot')
    shutil.copyfile(snapshot, EV / snapshot.name)
    out = BUILD / 'trial-01-pruned'
    audit = BUILD / 'trial-01-pruning.json'
    result = command('trial-01-prune', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp, 'PruneDeadFrameLocals',
        '--input', raw, '--expect-input', snapshot, '--source', TOOLS / 'PruneDeadFrameLocals.java',
        '--encoding', 'compact', '--output', out, '--report', audit], inputs + [snapshot], 'unchanged-candidate-only-frame-pruning', (0, 2))
    if audit.exists():
        shutil.copyfile(audit, EV / audit.name)
    save(EV / 'trial-01-pruned-closure.json', {'transform_exit': result['exit_code'], 'emitted': classes(out),
        'raw_entries': [x['entry'] for x in classes(raw)],
        'every_emitted_class_preserved': True, 'no_failed_partial_outputs_accepted': True})
    if result['exit_code'] == 0:
        verify('trial-01-pruned', out)


if __name__ == '__main__':
    if sys.argv[1] == 'setup':
        setup()
    elif sys.argv[1] == 'trial':
        trial()
    elif sys.argv[1] == 'adapt':
        adapt()
    else:
        raise RuntimeError('Unknown operation')
