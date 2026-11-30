"""Owned static input-helper trial runner, with once-only invocation receipts."""
import collections
import difflib
import hashlib
import json
import os
from pathlib import Path
import shutil
import struct
import subprocess
import sys
import zipfile

sys.dont_write_bytecode = True
sys.path.insert(0, str(Path(__file__).resolve().parent / 'tools'))
from evidence import ROOT, OWN, EVIDENCE as EV, now, pin, sha, write_json

BUILD = ROOT / 'fabric-mod/build/input-controls-v8-proof'
RAW = ROOT / 'decompiled/render-complete/raw'
ORIGINAL = ROOT / 'lunar-original.jar'
INDEX = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
OWNER = 'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
PREFIX = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/'
ENUM = PREFIX + 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
CONTRACT = PREFIX + 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
BRIDGE = PREFIX + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
GAME = PREFIX + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
LWJGL = ROOT / 'fabric-mod/tools/production-smoke/libraries/org/lwjgl/lwjgl-glfw/3.3.3/lwjgl-glfw-3.3.3.jar'
ASM = [ROOT / r['path'] for r in json.loads((ROOT / 'decompiled/roundtrip-candidates/lifecycle-v5/evidence/inputs.json').read_text(encoding='utf-8-sig'))['asm']]


def load(p):
    return json.loads(Path(p).read_text(encoding='utf-8-sig'))


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)


def rec(p):
    return {'path': rel(p), 'sha256': sha(p), 'bytes': Path(p).stat().st_size}


def save(p, value):
    assert not Path(p).exists(), 'Refuse overwrite: ' + str(p)
    write_json(Path(p), value)


def text(p, value):
    p = Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        f.write(value)


def command(label, argv, inputs, role, allowed=(0,)):
    receipt = EV / 'commands' / (label + '.json')
    argv = list(map(str, argv))
    value = {'status': 'STARTED', 'startedAtUtc': now(), 'role': role,
             'executable': argv[0], 'argv': argv, 'cwd': str(ROOT),
             'inputs': [rec(p) for p in sorted(set(map(Path, inputs)))]}
    save(receipt, value)
    try:
        completed = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    except Exception as e:
        value.update(status='INTERRUPTED', endedAtUtc=now(), error=repr(e))
        write_json(receipt, value)
        raise
    stdout = EV / 'logs' / (label + '-stdout.log')
    stderr = EV / 'logs' / (label + '-stderr.log')
    stdout.parent.mkdir(parents=True, exist_ok=True)
    stdout.write_bytes(completed.stdout)
    stderr.write_bytes(completed.stderr)
    value.update(status='COMPLETED', endedAtUtc=now(), numericExit=completed.returncode,
                 stdout=rec(stdout), stderr=rec(stderr))
    write_json(receipt, value)
    for r in value['inputs']:
        assert sha(ROOT / r['path']) == r['sha256'], r['path']
    print(label, 'exit', completed.returncode,
          (completed.stdout + completed.stderr).decode('utf-8', errors='replace')[-1200:], flush=True)
    assert completed.returncode in allowed, 'Unexpected exit; inspect retained evidence.'
    return value


def classes(directory):
    return [dict(entry=p.relative_to(directory).as_posix(), **rec(p))
            for p in sorted(Path(directory).rglob('*.class'))]


def owner_of(data):
    assert data[:4] == b'\xca\xfe\xba\xbe'
    n = int.from_bytes(data[8:10], 'big')
    cp = [None] * n
    p, i = 10, 1
    while i < n:
        tag = data[p]
        p += 1
        if tag == 1:
            size = int.from_bytes(data[p:p+2], 'big')
            p += 2
            cp[i] = data[p:p+size].decode('utf-8', errors='replace')
            p += size
        elif tag == 7:
            cp[i] = int.from_bytes(data[p:p+2], 'big')
            p += 2
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            p += 4
        elif tag in (5, 6):
            p += 8
            i += 1
        elif tag in (8, 16, 19, 20):
            p += 2
        elif tag == 15:
            p += 3
        else:
            raise ValueError(tag)
        i += 1
    return cp[cp[int.from_bytes(data[p+2:p+4], 'big')]]


def exact_view(label, selections):
    target = OWN / 'dependencies' / (label + '.jar')
    assert not target.exists()
    target.parent.mkdir(parents=True, exist_ok=True)
    selected = {OWNER + '.class', OWNER + '$1.class'}
    entries = []
    with zipfile.ZipFile(target, 'x', zipfile.ZIP_DEFLATED) as out:
        for entry, donor in selections:
            assert entry not in selected
            with zipfile.ZipFile(donor) as z:
                names = z.namelist()
                assert len(names) == len(set(names)), 'Donor duplicates'
                assert names.count(entry) == 1, 'Donor entry missing/ambiguous: ' + entry
                assert not any(n.startswith('META-INF/versions/') and n.endswith('/' + entry) for n in names), 'Multi-release ambiguity'
                data = z.read(entry)
            assert owner_of(data) + '.class' == entry
            assert entry.casefold() not in {r['entry'].casefold() for r in entries}
            out.writestr(zipfile.ZipInfo(entry, (1980, 1, 1, 0, 0, 0)), data)
            entries.append({'entry': entry, 'owner': owner_of(data), 'donor': rec(donor),
                            'sha256': hashlib.sha256(data).hexdigest(), 'bytes': len(data)})
    with zipfile.ZipFile(target) as z:
        assert sorted(z.namelist()) == sorted(r['entry'] for r in entries)
        for r in entries:
            assert hashlib.sha256(z.read(r['entry'])).hexdigest() == r['sha256']
    save(EV / (label + '-dependency-view.json'), {
        'view': rec(target), 'entries': entries, 'unchangedDonorBytes': True,
        'targetImplementationsExcluded': sorted(selected), 'ownershipChecked': True,
        'duplicatesAndMultiReleaseRejected': True, 'wholeDonorJarAppended': False,
        'compileOnly': True, 'dependencyRecoveryClaims': 0})
    return target


def setup():
    assert not BUILD.exists()
    assert sha(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    frozen = load(INDEX)
    accepted = {r['entry'] for r in frozen['classes']}
    assert len(accepted) == 449
    historical_path = ROOT / 'decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json'
    historical = load(historical_path)['historicalHolderEntries']
    assert len(historical) == len(set(historical)) == 92
    with zipfile.ZipFile(ORIGINAL) as z:
        names = z.namelist()
        assert len(names) == len(set(names))
        closure = sorted(n for n in names if n == OWNER + '.class' or n.startswith(OWNER + '$') and n.endswith('.class'))
        assert closure == [OWNER + '$1.class', OWNER + '.class']
        assert not set(closure).intersection(accepted | set(historical))
        originals = [{'entry': n, 'sha256': hashlib.sha256(z.read(n)).hexdigest(),
                      'bytes': len(z.read(n)), 'major': int.from_bytes(z.read(n)[6:8], 'big')} for n in closure]
    versions_path = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/cumulative-source-version-index.json'
    versions = load(versions_path)
    prior_units = [u for u in versions['units'] if OWNER in u['declared_owners']]
    assert not prior_units
    save(EV / 'selection-and-deduplication.json', {
        'selectedOwner': OWNER, 'originalClosure': originals, 'completeLexicalUnits': 1,
        'frozenIndex': rec(INDEX), 'ordinary': 251, 'adaptedExcludingOrdinary': 198,
        'union': 449, 'historicalHolderList': rec(historical_path), 'excludedHolders': 92,
        'classOverlap': [], 'sourceVersionIndex': rec(versions_path), 'priorOwnerVersions': [],
        'concurrentGainsCounted': 0, 'nativeOrClientLoading': False})
    source = RAW / (OWNER + '.java')
    copied = OWN / 'sources' / (OWNER + '.java')
    copied.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, copied)
    save(EV / 'source-provenance.json', {'source': rec(source), 'candidate': rec(copied),
        'byteIdentical': sha(source) == sha(copied), 'sourceChanges': [], 'completeClosure': originals})
    BUILD.mkdir(parents=True)
    (BUILD / 'empty-sourcepath').mkdir()
    (BUILD / 'tools').mkdir()
    exact_view('h1-exact', [(n + '.class', ORIGINAL) for n in (ENUM, CONTRACT, BRIDGE, GAME)] + [('org/lwjgl/glfw/GLFW.class', LWJGL)])
    tool_sources = [TOOLS / 'RecoveredClassVerifier.java', TOOLS / 'RestoreSyntheticMethodNames.java',
                    TOOLS / 'PruneDeadFrameLocals.java', ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
    command('jdk17-javac-version', [J17 / 'bin/javac.exe', '-version'], [J17 / 'bin/javac.exe', J17 / 'release'], 'version')
    command('jdk21-java-version', [J21 / 'bin/java.exe', '-version'], [J21 / 'bin/java.exe', J21 / 'release'], 'version')
    command('compile-unchanged-tools', [J17 / 'bin/javac.exe', '--release', '17', '-proc:none', '-implicit:none', '-g:none',
        '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', os.pathsep.join(map(str, ASM)), '-d', BUILD / 'tools'] + tool_sources,
        tool_sources + ASM + [J17 / 'bin/javac.exe', J17 / 'lib/modules'], 'offline-tool-compile')
    save(EV / 'offline-tool-outputs.json', classes(BUILD / 'tools'))
    for i, n in enumerate([OWNER, OWNER + '$1'], 1):
        command('original-' + str(i) + '-javap', [J17 / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, n.replace('/', '.')],
                [ORIGINAL, J17 / 'bin/javap.exe', J17 / 'lib/modules'], 'static-original-disassembly')


def verify(label, directory):
    files = [ROOT / r['path'] for r in classes(directory)]
    offline = list((BUILD / 'tools').rglob('*.class'))
    output = EV / (label + '-strict-full.json')
    command(label + '-strict', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tools', 'RecoveredClassVerifier',
        '--original', ORIGINAL, '--recompiled', directory, '--output', output],
        files + offline + [ORIGINAL, TOOLS / 'RecoveredClassVerifier.java', J21 / 'bin/java.exe', J21 / 'lib/modules'], 'strict-unchanged-oracle', (0, 1))
    result = load(output)
    assert sorted(r['entry'] for r in result['results']) == sorted(r['entry'] for r in classes(directory))
    command(label + '-all-facts', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', os.pathsep.join(map(str, [BUILD / 'tools'] + ASM)),
        'PipelineFacts', ORIGINAL, directory, EV / (label + '-all-differences.json'), label],
        files + offline + ASM + [ORIGINAL, TOOLS / 'RecoveredClassVerifier.java', ROOT / 'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java',
                                 J21 / 'bin/java.exe', J21 / 'lib/modules'], 'complete-all-facts-export')


def trial(number):
    assert number in (1, 2, 3)
    label = 'trial-' + str(number).zfill(2)
    directory = BUILD / (label + '-raw')
    assert not directory.exists()
    directory.mkdir()
    source = OWN / 'sources' / (OWNER + '.java')
    snapshot = EV / 'source-snapshots' / label / (OWNER + '.java')
    snapshot.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, snapshot)
    hypothesis = OWN / ('HYPOTHESES.md' if number == 1 else 'HYPOTHESIS-' + str(number).zfill(2) + '.md')
    shutil.copyfile(hypothesis, snapshot.parent / hypothesis.name)
    if number > 1:
        first = EV / 'source-snapshots/trial-01' / (OWNER + '.java')
        text(EV / (label + '-source.patch'), ''.join(difflib.unified_diff(
            first.read_text(encoding='utf-8').splitlines(True), snapshot.read_text(encoding='utf-8').splitlines(True),
            fromfile=rel(first), tofile=rel(snapshot))))
    view = OWN / 'dependencies/h1-exact.jar'
    result = command(label + '-target-compile', [J17 / 'bin/javac.exe', '-J-Xmx768m', '--release', '17', '-proc:none', '-implicit:none',
        '-g:none', '-encoding', 'UTF-8', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', view, '-d', directory, snapshot],
        [snapshot, view, hypothesis, J17 / 'bin/javac.exe', J17 / 'lib/modules'], 'target-source-compile', (0, 1))
    emitted = classes(directory)
    expected = [r['entry'] for r in load(EV / 'selection-and-deduplication.json')['originalClosure']]
    save(EV / (label + '-source-closure.json'), {'compilerNumericExit': result['numericExit'], 'source': rec(snapshot),
        'compilerInput': rec(snapshot), 'sourceNamespaceBridge': None, 'emitted': emitted, 'expected': expected,
        'exactClosure': sorted(r['entry'] for r in emitted) == expected, 'allPartialEmissionsRetained': True,
        'compilerScopeFailureNeverQualifiesAsSuccessfulCompilation': True})
    if emitted:
        verify(label + '-raw', directory)
        for i, r in enumerate(emitted, 1):
            command(label + '-candidate-' + str(i) + '-javap', [J17 / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', directory, r['entry'][:-6].replace('/', '.')],
                    [ROOT / r['path'], J17 / 'bin/javap.exe', J17 / 'lib/modules'], 'static-candidate-disassembly')


def adapt_fields(number):
    label = 'trial-' + str(number).zfill(2)
    raw = BUILD / (label + '-raw')
    tool = ROOT / 'decompiled/roundtrip-candidates/hud-switch-field-v5/tools/RestoreStaticSyntheticIntArrayFieldNamesV5.java'
    tool_output = BUILD / 'static-field-tool'
    tool_output.mkdir()
    command('compile-unchanged-static-field-tool', [J17 / 'bin/javac.exe', '--release', '17', '-proc:none', '-implicit:none', '-g:none',
        '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', ASM[0], '-d', tool_output, tool],
        [tool, ASM[0], J17 / 'bin/javac.exe', J17 / 'lib/modules'], 'offline-tool-compile')
    spec = EV / (label + '-static-field-mapping.tsv')
    rows = ['static-synthetic-int-array-field-names-v5']
    outputs = classes(raw)
    for r in outputs:
        rows.append('\t'.join(['class', r['entry'][:-6], r['sha256']]))
    old_name = '$SwitchMap$' + ENUM.replace('/', '$')
    helper = raw / (OWNER + '$1.class')
    rows.append('\t'.join(['field', OWNER + '$1', old_name, 'ORIHCHOOHOORCCHORCROORHRIHCOCC', '[I', '1018', sha(helper)]))
    text(spec, '\n'.join(rows) + '\n')
    out = BUILD / (label + '-field-named')
    audit = EV / (label + '-static-field-audit.json')
    result = command(label + '-static-field-identity', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', os.pathsep.join(map(str, [tool_output, ASM[0]])),
        'RestoreStaticSyntheticIntArrayFieldNamesV5', raw, spec, out, audit],
        [tool, spec, J21 / 'bin/java.exe', J21 / 'lib/modules', ASM[0]] + [ROOT / r['path'] for r in outputs] + list(tool_output.rglob('*.class')),
        'unchanged-candidate-only-static-field-identity', (0, 1, 2))
    save(EV / (label + '-field-named-closure.json'), {'numericExit': result['numericExit'], 'input': outputs, 'output': classes(out),
        'everyEmissionRetained': True, 'failedStageNeverAccepted': True})
    if result['numericExit'] == 0:
        verify(label + '-field-named', out)


def prune(number):
    label = 'trial-' + str(number).zfill(2)
    candidate = BUILD / (label + '-field-named')
    cp = os.pathsep.join(map(str, [BUILD / 'tools'] + ASM))
    inputs = [ROOT / r['path'] for r in classes(candidate)] + list((BUILD / 'tools').rglob('*.class')) + ASM + [
        TOOLS / 'PruneDeadFrameLocals.java', J21 / 'bin/java.exe', J21 / 'lib/modules', OWN / 'HYPOTHESIS-02.md']
    snapshot = BUILD / (label + '-pruner-input.tsv')
    command(label + '-candidate-snapshot', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp, 'PruneDeadFrameLocals',
        '--snapshot', '--input', candidate, '--report', snapshot], inputs, 'candidate-only-snapshot')
    shutil.copyfile(snapshot, EV / snapshot.name)
    output = BUILD / (label + '-pruned')
    audit = BUILD / (label + '-pruning.json')
    result = command(label + '-prune', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp, 'PruneDeadFrameLocals',
        '--input', candidate, '--expect-input', snapshot, '--source', TOOLS / 'PruneDeadFrameLocals.java',
        '--encoding', 'compact', '--output', output, '--report', audit], inputs + [snapshot], 'unchanged-candidate-only-frame-pruning', (0, 2))
    if audit.exists():
        shutil.copyfile(audit, EV / audit.name)
    save(EV / (label + '-pruned-closure.json'), {'numericExit': result['numericExit'], 'input': classes(candidate),
        'output': classes(output), 'allNoOpsAndFailuresRetained': True, 'failedStageNeverAccepted': True})
    if result['numericExit'] == 0:
        verify(label + '-pruned', output)


if __name__ == '__main__':
    if sys.argv[1] == 'setup':
        setup()
    elif sys.argv[1] == 'trial':
        trial(int(sys.argv[2]))
    elif sys.argv[1] == 'fields':
        adapt_fields(int(sys.argv[2]))
    elif sys.argv[1] == 'prune':
        prune(int(sys.argv[2]))
    else:
        raise RuntimeError('Unknown operation')
