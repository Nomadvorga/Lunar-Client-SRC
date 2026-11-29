"""Offline config-values-v7 source recovery. No client class loading or execution.

Run with py -3 -B .../run.py setup|trial01|seal. Completed commands never replay.
All generated evidence lives in this owned subtree or its uniquely owned build.
"""
from pathlib import Path
import datetime
import difflib
import hashlib
import json
import os
import shutil
import struct
import subprocess
import sys
import traceback
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/config-values-v7'
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/config-values-v7-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/config-values-v7.md'
ORIGINAL = ROOT / 'lunar-original.jar'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
INDEX = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'
HOLDERS = ROOT / 'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
BASE = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/'
STATS = BASE + 'OOOIOHCCCRHHIIRHHIORRIOIRORICO/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/'
NAMES = ['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
         'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI',
         'ICOIIRIRRICCHHCCHRIHCHIROCOOHO', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
         'OOOIOHCCCRHHIIRHHIORRIOIRORICO']
OWNERS = [BASE + x for x in ['HRIIORRRCCIIHRRIOHOHHIHROCIOHI', 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO']]
OWNERS += [STATS + x for x in NAMES]
RAW = ROOT / 'decompiled/render-complete/raw'
DONORS = {
    'gson': ROOT / 'fabric-mod/tools/production-smoke/libraries/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar',
    'lombok': ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar',
    'jsr305': ROOT / 'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.code.findbugs/jsr305/3.0.2/25ea2e8b0c338a877313bd4672d3fe056ea78f0d/jsr305-3.0.2.jar',
}
DEP_ENTRIES = {
    'gson': ['com/google/gson/annotations/SerializedName.class'],
    'lombok': ['lombok/Generated.class'],
    'jsr305': ['javax/annotation/Nullable.class', 'javax/annotation/Nonnull.class',
               'javax/annotation/meta/TypeQualifier.class', 'javax/annotation/meta/TypeQualifierNickname.class',
               'javax/annotation/meta/When.class'],
}

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(path):
    with Path(path).open('rb') as f: return hashlib.file_digest(f, 'sha256').hexdigest()
def digest(data): return hashlib.sha256(data).hexdigest()
def rel(path):
    p = Path(path).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p).replace('\\', '/')
def pin(path):
    p = Path(path)
    return {'path': rel(p), 'sha256': sha(p), 'bytes': p.stat().st_size}
def put(path, text):
    p = Path(path)
    assert not p.exists(), 'Refusing overwrite: ' + str(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: f.write(text)
def dump(path, data): put(path, json.dumps(data, indent=2, ensure_ascii=False) + '\n')
def load(path): return json.loads(Path(path).read_text(encoding='utf-8'))
def archive_classes(label, classes):
    files = sorted(classes.rglob('*.class'))
    archive = EV / 'classes' / (label + '.zip')
    archive.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(archive, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for f in files: z.write(f, f.relative_to(classes).as_posix())
    entries = [{'entry': f.relative_to(classes).as_posix(), 'sha256': sha(f), 'bytes': f.stat().st_size} for f in files]
    with zipfile.ZipFile(archive) as z:
        assert sorted(z.namelist()) == [r['entry'] for r in entries]
        for r in entries: assert digest(z.read(r['entry'])) == r['sha256']
    dump(EV / 'classes' / (label + '.inventory.json'), {'archive': pin(archive), 'classes': entries, 'completeReadback': True})
    return entries

def command(label, args, allowed=(0,)):
    start = EV / 'commands' / (label + '.started.json')
    args = [str(x) for x in args]
    dump(start, {'command': args, 'cwd': rel(ROOT), 'started': now(), 'helper': pin(__file__)})
    out = EV / 'commands' / (label + '.stdout.log')
    err = EV / 'commands' / (label + '.stderr.log')
    code = None
    problem = None
    with out.open('xb') as stdout, err.open('xb') as stderr:
        try:
            result = subprocess.run(args, cwd=ROOT, stdout=stdout, stderr=stderr, timeout=180)
            code = result.returncode
        except Exception as exc:
            problem = type(exc).__name__ + ': ' + str(exc)
    dump(EV / 'commands' / (label + '.json'), {'command': args, 'cwd': rel(ROOT), 'ended': now(),
         'exit': code, 'error': problem, 'stdout': pin(out), 'stderr': pin(err)})
    print(label, 'exit', code, flush=True)
    assert problem is None and code in allowed, f'{label}: {code}; see durable logs'
    return code

def protect_setup():
    assert not BUILD.exists(), 'Owned build already exists'
    paths = [ORIGINAL, ORACLE, INDEX, HOLDERS, *DONORS.values()]
    paths += [JDK / x for x in ['bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'bin/server/jvm.dll', 'lib/modules', 'lib/src.zip', 'lib/ct.sym', 'release']]
    paths += [Path(sys.executable)]
    paths += list((RAW / BASE).rglob('*.java'))
    paths += [ROOT / x for x in [
        'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',
        'decompiled/roundtrip-candidates/cycle-v7-coordination/launch-receipt.json',
        'decompiled/roundtrip-candidates/config-store-v6/RESULT.md',
        'decompiled/roundtrip-candidates/config-store-v6/audit.py',
        'decompiled/roundtrip-candidates/config-v5/RESULT.md',
        'decompiled/roundtrip-candidates/config-v5/run.py',
        'decompiled/roundtrip-candidates/config-v5/namespace.json',
        'decompiled/roundtrip-candidates/config-v5/source-justification.md',
        'decompiled/roundtrip-candidates/config-v5/manifest-trial-03.json',
        'decompiled/roundtrip-candidates/config-v4/evidence/residual-handoff.json',
        'decompiled/roundtrip-candidates/dependency-inputs-v5/local-supplier-catalog.json',
        'decompiled/roundtrip-candidates/cycle-index-v6/RESULT.json',
        'decompiled/roundtrip-candidates/cycle-index-v6/original-class-index.json',
        'decompiled/roundtrip-candidates/cycle-index-v6/metadata-index.json',
        'fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md',
        'fabric-mod/docs/deobfuscation/roundtrip/README.md',
        'fabric-mod/docs/deobfuscation/roundtrip/apollo-options-v5.md',
    ]]
    dump(EV / 'protected-before.json', {'time': now(),
         'timing': 'Before source materialization, helper tools, target compiler, oracle, or dependency extraction; files inspected during orientation are late-inspection pins, not before-first-read claims.',
         'files': [pin(p) for p in sorted(set(paths))]})
    assert sha(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(ORACLE) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    BUILD.mkdir(parents=True)
    (BUILD / 'empty-sourcepath').mkdir()

def setup():
    protect_setup()
    index = load(INDEX)
    baseline = {r['entry'] for r in index['classes']}
    assert len(baseline) == 330 and index['summary']['ordinary'] == 204 and index['summary']['adapted'] == 126
    holders = load(HOLDERS)
    holder_rows = holders['results']
    assert len(holder_rows) == 92 and all(x['status'] == 'MATCH' for x in holder_rows)
    excluded = {x['entry'] for x in holder_rows}
    selected = []
    with zipfile.ZipFile(ORIGINAL) as z:
        names = z.namelist()
        assert len(names) == len(set(names)), 'Duplicate original archive entries'
        for owner in OWNERS:
            expected = sorted(n for n in names if n == owner + '.class' or (n.startswith(owner + '$') and n.endswith('.class')))
            assert expected == [owner + '.class'], 'Unexpected nested output set'
            assert not (set(expected) & (baseline | excluded)), 'Not a new identity'
            b = z.read(owner + '.class')
            source = RAW / (owner + '.java')
            dest = OWN / 'sources-trial01' / (owner + '.java')
            dest.parent.mkdir(parents=True, exist_ok=True)
            assert not dest.exists()
            shutil.copyfile(source, dest)
            assert sha(dest) == sha(source)
            selected.append({'owner': owner, 'source': pin(dest), 'rawSource': pin(source),
                'originalEntry': owner + '.class', 'originalSha256': digest(b),
                'major': struct.unpack('>H', b[6:8])[0], 'expectedCompleteOutput': expected,
                'sourceRepairs': [], 'role': 'storage lifecycle contract' if owner == OWNERS[0] else 'configuration pattern registry' if owner == OWNERS[1] else 'serialized statistics persistence value/support'})
    dump(EV / 'selection.json', {'schema': 'config-values-v7-source-selection-v1', 'baseline': pin(INDEX),
        'baselineOrdinary': 204, 'baselineAdaptedExcludingOrdinary': 126, 'baselineUnion': 330,
        'historicalHolders': pin(HOLDERS), 'historicalHolderCount': 92,
        'baselineOverlap': [], 'historicalHolderOverlap': [], 'sourceUnits': selected,
        'otherAgentBoundaries': ['No Apollo, generic settings/reactive, HUD feature, or session/profile sources selected'],
        'hypothesisBudget': {'maximumNewTargetCompilerHypotheses': 3, 'optionalNewPassingSubset': 1},
        'hypothesis01': 'Raw self-contained serialized statistics value closure plus two adjacent JDK-only storage contracts; actual JDK17 release17, debug none, genuine exact-entry annotations only.'})
    dump(EV / 'historical-no-replay.json', {'store': 'Not selected. Saved v6 assessment blocks known Set vs LinkedHashSet live-frame representation.',
        'acceptedManagersMigrationsDispatcherSettings': 'Not selected or recounted.',
        'fourHistoricalMissingConfigurationPlainAuditJsonlStreams': 'Still unavailable; not reconstructed, regenerated, or claimed verified.',
        'historicalCompilerOracleFixtureCallsReplayed': 0, 'originalMetadataGrafting': False,
        'existingGenericAdaptationsApplied': []})
    command('java-version', [JDK / 'bin/java.exe', '-version'])
    command('javac-version', [JDK / 'bin/javac.exe', '-version'])
    for i, owner in enumerate(OWNERS):
        command(f'original-{i:02}-javap', [JDK / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, owner.replace('/', '.')])
    command('compile-oracle-helper', [JDK / 'bin/javac.exe', '-proc:none', '-g:none', '--release', '17', '-d', BUILD / 'tool-classes', ORACLE])
    archive_classes('oracle-helper', BUILD / 'tool-classes')
    print('setup complete; inspect original disassemblies before trial', flush=True)

def dependency_view():
    output = OWN / 'dependencies' / 'annotations-exact.jar'
    output.parent.mkdir(parents=True, exist_ok=True)
    rows = []
    seen = set()
    with zipfile.ZipFile(output, 'x', compression=zipfile.ZIP_DEFLATED) as out:
        for donor, entries in DEP_ENTRIES.items():
            archive = DONORS[donor]
            with zipfile.ZipFile(archive) as z:
                names = z.namelist()
                assert len(names) == len(set(names)), 'Duplicate donor archive entry'
                for entry in entries:
                    assert entry not in seen, 'Unexpected duplicate ownership'
                    assert names.count(entry) == 1, 'Missing or duplicate exact base entry'
                    assert not any(n.startswith('META-INF/versions/') and n.endswith('/' + entry) for n in names), 'Ambiguous multi-release dependency'
                    assert not entry.startswith('com/moonsworth/'), 'Selected code forbidden as replacement'
                    b = z.read(entry)
                    out.writestr(entry, b)
                    rows.append({'donor': pin(archive), 'entry': entry, 'sha256': digest(b), 'bytes': len(b), 'unchanged': True})
                    seen.add(entry)
    with zipfile.ZipFile(output) as z:
        assert sorted(z.namelist()) == sorted(seen)
        for r in rows: assert digest(z.read(r['entry'])) == r['sha256']
    dump(EV / 'dependency-view.json', {'view': pin(output), 'entries': rows, 'exactSelectedOwners': sorted(seen),
         'duplicatePolicy': 'reject entire donor with any duplicate ZIP entry',
         'multiReleasePolicy': 'reject any selected owner version alternative',
         'unexpectedOwnershipPolicy': 'only explicit seven annotation/meta owners; reject overlaps and client owners',
         'readback': 'all entries SHA checked; no whole donor jar on classpath; no original client jar on classpath'})
    return output

def trial01():
    selection = load(EV / 'selection.json')
    source_rows = selection['sourceUnits']
    for r in source_rows:
        assert sha(ROOT / r['source']['path']) == r['source']['sha256']
    dep = dependency_view()
    classes = BUILD / 'trial01' / 'classes'
    classes.mkdir(parents=True)
    args = [JDK / 'bin/javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none',
            '--release', '17', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', dep, '-d', classes]
    args += [ROOT / r['source']['path'] for r in source_rows]
    dump(OWN / 'spec-trial01.json', {'schema': 'config-values-v7-manual-ordinary-compiler-spec',
        'authenticCoordinatorReport': False, 'ordinaryIntended': True, 'sources': [r['source'] for r in source_rows],
        'command': [str(x) for x in args], 'jdk': [pin(JDK / x) for x in ['bin/javac.exe', 'lib/modules', 'lib/ct.sym', 'release']],
        'classpath': [pin(dep)], 'expectedEntries': sorted(r['originalEntry'] for r in source_rows),
        'sourceRepairs': [], 'adaptations': [], 'preregisteredBeforeCompile': now()})
    code = command('trial01-target-javac', args, (0, 1))
    emitted = archive_classes('trial01-raw-compiler', classes)
    report = EV / 'trial01-strict-full.json'
    oracle_exit = command('trial01-strict', [JDK / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tool-classes',
        'RecoveredClassVerifier', '--original', ORIGINAL, '--recompiled', classes, '--output', report], (0, 1))
    strict = load(report)
    assert sorted(r['entry'] for r in strict['results']) == [r['entry'] for r in emitted]
    expected = sorted(r['originalEntry'] for r in source_rows)
    all_emitted = [r['entry'] for r in emitted]
    dump(EV / 'trial01-scope.json', {'compilerExit': code, 'oracleExit': oracle_exit, 'strictReport': pin(report),
        'expectedEntries': expected, 'emittedEntries': all_emitted, 'exactCompleteOutputSet': expected == all_emitted,
        'sourceUnits': [{'owner': r['owner'], 'source': r['source'], 'emitted': [e for e in emitted if e['entry'] in r['expectedCompleteOutput']],
             'allExpectedEmitted': all(e in all_emitted for e in r['expectedCompleteOutput']),
             'compilerScopeSuccessful': code == 0,
             'strictResults': [x for x in strict['results'] if x['entry'] in r['expectedCompleteOutput']]} for r in source_rows],
        'noOpStageChain': [{'entry': e['entry'], 'rawCompilerSha256': e['sha256'], 'submittedOracleSha256': e['sha256'],
            'bytesUnchanged': True, 'adaptations': []} for e in emitted]})
    print(json.dumps({k: v for k, v in strict.items() if k not in ['results', 'original_only_entries', 'original_only']}), flush=True)

def main():
    action = sys.argv[1]
    if action == 'seal':
        raise RuntimeError('Seal implementation not yet installed; no seal attempted')
    started = EV / 'wrappers' / (action + '.started.json')
    dump(started, {'command': [sys.executable, '-B', rel(__file__), action], 'started': now(), 'helper': pin(__file__)})
    snapshot = EV / 'helper-snapshots' / (action + '-run.py')
    snapshot.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(__file__, snapshot)
    try:
        {'setup': setup, 'trial01': trial01}[action]()
    except BaseException:
        dump(EV / 'wrappers' / (action + '.failed.json'), {'ended': now(), 'traceback': traceback.format_exc()})
        raise
    dump(EV / 'wrappers' / (action + '.finished.json'), {'ended': now(), 'exit': 0, 'helper': pin(snapshot)})

if __name__ == '__main__': main()
