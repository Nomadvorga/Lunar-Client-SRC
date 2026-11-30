"""Owned offline source experiment. Reads class bytes; never loads client classes."""
from pathlib import Path
import datetime
import difflib
import hashlib
import json
import shutil
import struct
import subprocess
import sys
import traceback
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/config-values-v8'
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/config-values-v8-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/config-values-v8.md'
ORIGINAL = ROOT / 'lunar-original.jar'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
INDEX = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
HOLDERS = ROOT / 'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json'
RAW = ROOT / 'decompiled/render-complete/raw'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
BASE = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/'
SELECTION = [
    (BASE + 'COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
     'Gson serialized radio-track representation: ten named fields and accessors'),
    (BASE + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
     'Radio configuration feature flag: identifier, enabled value and JSON registration'),
]
DONORS = {
    'gson': ROOT / 'fabric-mod/tools/production-smoke/libraries/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar',
    'lombok': ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar',
}
DEPENDENCIES = {
    'gson': ['com/google/gson/annotations/SerializedName.class',
             'com/google/gson/JsonElement.class', 'com/google/gson/JsonObject.class',
             'com/google/gson/JsonArray.class', 'com/google/gson/JsonPrimitive.class',
             'com/google/gson/JsonNull.class'],
    'lombok': ['lombok/Generated.class'],
}


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def sha(p):
    with Path(p).open('rb') as f:
        return hashlib.file_digest(f, 'sha256').hexdigest()


def digest(b):
    return hashlib.sha256(b).hexdigest()


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def pin(p):
    p = Path(p)
    return dict(path=rel(p), resolvedPath=p.resolve().as_posix(), sha256=sha(p), bytes=p.stat().st_size)


def put(p, text):
    p = Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        f.write(text)


def dump(p, data):
    put(p, json.dumps(data, indent=2, ensure_ascii=False) + '\n')


def load(p):
    return json.loads(Path(p).read_text(encoding='utf-8-sig'))


def command(label, argv, allowed=(0,)):
    args = [str(x) for x in argv]
    dump(EV / 'commands' / (label + '.started.json'),
         dict(argv=args, cwd=rel(ROOT), startedAt=now(), helper=pin(__file__)))
    out = EV / 'commands' / (label + '.stdout.log')
    err = EV / 'commands' / (label + '.stderr.log')
    code = None
    error = None
    with out.open('xb') as stdout, err.open('xb') as stderr:
        try:
            code = subprocess.run(args, cwd=ROOT, stdout=stdout, stderr=stderr,
                                  timeout=180, check=False).returncode
        except Exception as exc:
            error = type(exc).__name__ + ': ' + str(exc)
    dump(EV / 'commands' / (label + '.json'),
         dict(argv=args, cwd=rel(ROOT), endedAt=now(), exit=code, error=error,
              stdout=pin(out), stderr=pin(err)))
    print(label, 'exit', code, flush=True)
    assert error is None and code in allowed, label + ': see retained command receipt'
    return code


def archive(label, folder):
    entries = []
    output = EV / 'classes' / (label + '.zip')
    output.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(output, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for p in sorted(folder.rglob('*.class')):
            name = p.relative_to(folder).as_posix()
            b = p.read_bytes()
            z.writestr(name, b)
            entries.append(dict(entry=name, sha256=digest(b), bytes=len(b)))
    with zipfile.ZipFile(output) as z:
        assert z.namelist() == [x['entry'] for x in entries]
        for row in entries:
            assert digest(z.read(row['entry'])) == row['sha256']
    dump(EV / 'classes' / (label + '.inventory.json'),
         dict(archive=pin(output), entries=entries, completeReadback=True))
    return entries


def protect_before_execution():
    paths = [ORIGINAL, ORACLE, INDEX, HOLDERS, *DONORS.values(), Path(sys.executable)]
    paths += [RAW / (owner + '.java') for owner, _ in SELECTION]
    paths += [JDK / name for name in [
        'bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'bin/server/jvm.dll',
        'lib/modules', 'lib/ct.sym', 'lib/jvm.cfg', 'release']]
    paths += [ROOT / 'decompiled/roundtrip-candidates/config-values-v7/dependencies/annotations-exact.jar']
    rows = [dict(**pin(p), observedAt=now(), role='before-tool-execution') for p in sorted(set(paths))]
    dump(EV / 'execution-inputs-before.json', rows)
    assert sha(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(ORACLE) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    assert sha(INDEX) == 'a794bc11fd0ff6d265941a34b35bc4bfa2ca194542752cff35e515000bd95c7f'


def dependency_view():
    out = OWN / 'dependencies' / 'gson-json-annotations-exact.jar'
    out.parent.mkdir(parents=True, exist_ok=True)
    rows = []
    seen = set()
    with zipfile.ZipFile(out, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for donor, names in DEPENDENCIES.items():
            p = DONORS[donor]
            with zipfile.ZipFile(p) as src:
                full = src.namelist()
                assert len(full) == len(set(full)), 'Duplicate donor ZIP entry'
                for name in names:
                    assert name not in seen and full.count(name) == 1
                    assert not name.startswith('com/moonsworth/')
                    assert not any(x.startswith('META-INF/versions/') and x.endswith('/' + name) for x in full)
                    b = src.read(name)
                    z.writestr(name, b)
                    rows.append(dict(donor=pin(p), entry=name, sha256=digest(b), bytes=len(b), unchanged=True))
                    seen.add(name)
    with zipfile.ZipFile(out) as z:
        assert set(z.namelist()) == seen
        for row in rows:
            assert digest(z.read(row['entry'])) == row['sha256']
    dump(EV / 'dependency-view.json', dict(
        archive=pin(out), entries=rows, completeReadback=True,
        policy='Explicit seven unchanged non-client owners only; reject duplicate archives, duplicate owners and selected multi-release alternatives; no whole donor on compiler classpath.'))


def prepare():
    assert not BUILD.exists(), 'Owned build already exists'
    protect_before_execution()
    index = load(INDEX)
    baseline = {r['entry'] for r in index['classes']}
    assert len(baseline) == 449
    assert index['summary']['cumulative_ordinary'] == 251
    assert index['summary']['cumulative_adapted'] == 198
    holders = load(HOLDERS)['results']
    assert len(holders) == 92 and all(x['status'] == 'MATCH' for x in holders)
    excluded = {x['entry'] for x in holders}
    units = []
    with zipfile.ZipFile(ORIGINAL) as z:
        names = z.namelist()
        assert len(names) == len(set(names)), 'Duplicate original entry'
        for owner, role in SELECTION:
            expected = sorted(n for n in names if n == owner + '.class' or (n.startswith(owner + '$') and n.endswith('.class')))
            assert expected == [owner + '.class'], 'Reassess full lexical closure before compile'
            assert not set(expected) & (baseline | excluded)
            source = RAW / (owner + '.java')
            dest = OWN / 'sources-trial01' / (owner + '.java')
            dest.parent.mkdir(parents=True, exist_ok=True)
            assert not dest.exists()
            shutil.copyfile(source, dest)
            assert sha(dest) == sha(source)
            b = z.read(owner + '.class')
            units.append(dict(owner=owner, role=role, rawSource=pin(source), source=pin(dest),
                              compilerSource=pin(dest), originalEntry=owner + '.class', originalSha256=digest(b),
                              major=struct.unpack('>H', b[6:8])[0], expectedCompleteOutput=expected, sourceRepairs=[]))
    dump(EV / 'selection.json', dict(
        schema='config-values-v8-preregistered-selection-v1', registeredAt=now(),
        frozenHead='f6236bd3d781cfab851946397d3eccfc41320677', baseline=pin(INDEX),
        baselineOrdinary=251, baselineAdapted=198, baselineUnion=449,
        historicalHolders=pin(HOLDERS), historicalHolderCount=92,
        baselineOverlap=[], historicalHolderOverlap=[], sourceUnits=units,
        hypothesis01='Raw CFR sources for two radio serialization/configuration values; JDK17 release17 debug-none; genuine exact-entry Gson/Lombok dependency view only.',
        maximumTargetHypotheses=3, maximumOptionalRegisteredSubset=1,
        exclusions=['Known live LinkedHashSet/Set config-store frame failure',
                    'Records and type-annotation unsupported-only trials',
                    'Generic lifecycle/UI settings (assignment 7)',
                    'Client general utilities (assignment 14)',
                    'Profiles/accounts/session support',
                    'All frozen 449 identities and historical 92 holders']))
    dump(EV / 'orientation-and-timing.json', dict(
        note='Assigned coordination README read first. Its initial hash was taken after that required read; other core inputs pinned before substantive read. Old v7 helper/result and v6 result read after sealed-input protection. Raw config branch pinned before content inspection. Selected sources are late-inspection pins in execution-inputs-before, with genuine earlier raw-before pins available.',
        clock='Task date is 2026-11-30. Unmodified machine UTC clock receipts are on 2026-11-29; no timestamp backdating.',
        historicalInverseJsonl='Four historical inverse JSONL streams remain unavailable/unverified; not reconstructed or relabeled.',
        preliminaryReads='Directory/command listings, static raw-source/import discovery and frozen-index membership only; no target compiler or target execution.',
        genericAdaptationToolsUsed=[], targetClassesLoaded=False, configIOExecuted=False))
    BUILD.mkdir(parents=True)
    (BUILD / 'empty-sourcepath').mkdir()
    dependency_view()
    command('java-version', [JDK / 'bin/java.exe', '-version'])
    command('javac-version', [JDK / 'bin/javac.exe', '-version'])
    for i, unit in enumerate(units):
        command('original-%02d-javap' % i, [JDK / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, unit['owner'].replace('/', '.')])
    command('compile-oracle-helper', [JDK / 'bin/javac.exe', '-proc:none', '-g:none', '--release', '17', '-d', BUILD / 'tool-classes', ORACLE])
    archive('oracle-helper', BUILD / 'tool-classes')
    print('Prepared two new complete owner selections; inspect original disassembly before target trial.', flush=True)


def run_target(label, units):
    classes = BUILD / label / 'classes'
    classes.mkdir(parents=True, exist_ok=False)
    deps = OWN / 'dependencies/gson-json-annotations-exact.jar'
    for unit in units:
        assert sha(ROOT / unit['source']['path']) == unit['source']['sha256']
        assert unit['source']['sha256'] == unit['compilerSource']['sha256']
    assert sha(deps) == load(EV / 'dependency-view.json')['archive']['sha256']
    args = [JDK / 'bin/javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none',
            '--release', '17', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', deps, '-d', classes]
    args += [ROOT / u['source']['path'] for u in units]
    dump(OWN / ('spec-' + label + '.json'), dict(
        schema='config-values-v8-manual-ordinary-compiler-spec', createdAt=now(),
        authenticCoordinatorReport=False, intendedClassification='ordinary',
        argv=[str(x) for x in args], sourceUnits=units, classpath=[pin(deps)],
        jdk=[pin(JDK / p) for p in ['bin/java.exe','bin/javac.exe','lib/modules','lib/ct.sym','release']],
        expectedEntries=sorted(x for u in units for x in u['expectedCompleteOutput']),
        transformations=[], expandedArgfiles=[]))
    exitcode = command(label + '-target-javac', args, (0, 1))
    emitted = archive(label + '-raw-compiler', classes)
    report = EV / (label + '-strict-full.json')
    oracle_exit = command(label + '-strict', [JDK / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tool-classes',
        'RecoveredClassVerifier', '--original', ORIGINAL, '--recompiled', classes, '--output', report], (0, 1))
    strict = load(report)
    assert sorted(x['entry'] for x in strict['results']) == [x['entry'] for x in emitted]
    expected = sorted(x for u in units for x in u['expectedCompleteOutput'])
    dump(EV / (label + '-scope.json'), dict(
        compilerExit=exitcode, oracleExit=oracle_exit, strictReport=pin(report),
        expectedEntries=expected, emittedEntries=[x['entry'] for x in emitted],
        exactCompleteOutput=expected == [x['entry'] for x in emitted],
        sourceUnits=[dict(owner=u['owner'], source=u['source'], compilerSource=u['compilerSource'],
                          compilerScopeSuccessful=exitcode == 0,
                          allExpectedEmitted=all(x in [e['entry'] for e in emitted] for x in u['expectedCompleteOutput']),
                          strictResults=[x for x in strict['results'] if x['entry'] in u['expectedCompleteOutput']]) for u in units],
        nativeStageAudit=[dict(entry=e['entry'], rawCompilerSha256=e['sha256'],
                               oracleInputSha256=e['sha256'], byteIdenticalNoOp=True, transformations=[]) for e in emitted]))
    print(json.dumps({k:v for k,v in strict.items() if k not in ['results','original_only_entries','original_only']}), flush=True)


def trial01():
    run_target('trial01', load(EV / 'selection.json')['sourceUnits'])


def trial02():
    unit = load(EV / 'selection.json')['sourceUnits'][1]
    before = (ROOT / unit['source']['path']).read_text(encoding='utf-8')
    after = before.replace('        String string;\n', '')
    assert after != before
    for label in ['block0', 'block2']:
        old = label + ': for (JsonElement'
        assert after.count(old) == 1
        after = after.replace(old, 'for (JsonElement')
    assert after.count('            string = jsonElement.getAsString().toLowerCase();') == 2
    after = after.replace('            string = jsonElement.getAsString().toLowerCase();',
                          '            String string = jsonElement.getAsString().toLowerCase();')
    for value, label in [('true', 'block0'), ('false', 'block2')]:
        old = ('                if (!string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) continue;\n'
               '                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(' + value + ');\n'
               '                continue ' + label + ';')
        new = ('                if (string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) {\n'
               '                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(' + value + ');\n'
               '                    break;\n'
               '                }')
        assert after.count(old) == 1
        after = after.replace(old, new)
    dest = OWN / 'sources-trial02' / (unit['owner'] + '.java')
    put(dest, after)
    put(EV / 'trial02-source.patch', ''.join(difflib.unified_diff(
        before.splitlines(keepends=True), after.splitlines(keepends=True),
        fromfile=unit['source']['path'], tofile=rel(dest))))
    unit = dict(unit, source=pin(dest), compilerSource=pin(dest), sourceRepairs=[
        'Declare string inside each JSON element loop: original values array slot 1, Iterator slot 2, JsonElement slot 3, String slot 4.',
        'Replace CFR negated guard / labeled outer continue with positive guard / inner break: original ifeq skips setter; goto targets inner-loop end.'])
    dump(EV / 'trial02-selection.json', dict(
        registeredAt=now(), sourceUnits=[unit], bytecodeWitness=pin(EV / 'commands/original-01-javap.stdout.log'),
        originalLineRanges=[[211,256],[257,301],[321,350]],
        hypothesis='Native loop-variable scope and break repair only. No bytecode adaptations. Selected owner remains genuinely new against frozen449 and historical92.'))
    run_target('trial02', [unit])
    for label in ['trial01', 'trial02']:
        command(label + '-candidate-enum-javap', [JDK / 'bin/javap.exe', '-v', '-p', '-c', '-s',
            '-classpath', BUILD / label / 'classes', unit['owner'].replace('/', '.')])


def adapt02():
    source = ROOT / 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
    asmroot = ROOT / 'fabric-mod/.gradle-user/caches/modules-2/files-2.1/org.ow2.asm'
    deps = [asmroot / p for p in [
        'asm/9.7.1/f0ed132a49244b042cd0e15702ab9f2ce3cc8436/asm-9.7.1.jar',
        'asm-tree/9.7.1/3a53139787663b139de76b627fca0084ab60d32c/asm-tree-9.7.1.jar',
        'asm-analysis/9.7.1/f97a3b319f0ed6a8cd944dc79060d3912a28985f/asm-analysis-9.7.1.jar']]
    dump(EV / 'adapt02-inputs-before.json', [dict(**pin(p), observedAt=now(), role='before-helper-compile-and-adaptation') for p in [source, *deps]])
    assert sha(source) == load(EV / 'pruner-before.json')['sha256']
    raw = BUILD / 'trial02/classes'
    before = {rel(p):sha(p) for p in raw.rglob('*.class')}
    dump(EV / 'adapt02-preregistered.json', dict(
        registeredAt=now(), priorStrictReport=pin(EV / 'trial02-strict-full.json'),
        source=pin(source), helperDependencies=[pin(p) for p in deps],
        actualHelperAsmVersion='9.7.1; actual already-local jars, not documentation example 9.8',
        targetCompilerInvocationsInThisAction=0,
        policy='Existing unmodified candidate-only liveness pruner, uniform compact encoding; external unchanged strict gate required.',
        hypothesis='Native repaired enum differs only in StackMapTable. Dead JsonElement slot3 and second-loop JsonObject slot0 can be pruned from candidate liveness without consulting original bytes.',
        rejectionPolicy='Preserve report and partial staging on any rejection; no CP insertion, bypass, modified pruner or retry.',
        helperClasspathRole='ASM jars only for the analysis helper; no target compile consumes these jars.',
        candidateBefore=before))
    helpercp = ';'.join(str(x) for x in deps)
    command('compile-pruner-helper', [JDK / 'bin/javac.exe', '-proc:none', '-g:none', '--release', '17',
        '-cp', helpercp, '-d', BUILD / 'pruner-tool-classes', source])
    archive('pruner-helper', BUILD / 'pruner-tool-classes')
    cp = str(BUILD / 'pruner-tool-classes') + ';' + helpercp
    snapshot = BUILD / 'adapt02-input.tsv'
    command('adapt02-snapshot', [JDK / 'bin/java.exe', '-cp', cp, 'PruneDeadFrameLocals',
        '--snapshot', '--input', raw, '--report', snapshot])
    shutil.copyfile(snapshot, EV / 'adapt02-input.tsv')
    native_report = BUILD / 'adapt02-native-audit.json'
    adapted = BUILD / 'trial02-adapted/classes'
    exitcode = command('adapt02-pruner', [JDK / 'bin/java.exe', '-cp', cp, 'PruneDeadFrameLocals',
        '--input', raw, '--expect-input', snapshot, '--source', source, '--encoding', 'compact',
        '--output', adapted, '--report', native_report], (0, 2))
    assert native_report.exists(), 'Missing native audit; preserve wrapper failure'
    shutil.copyfile(native_report, EV / 'adapt02-native-audit.json')
    native = load(native_report)
    emitted = archive('adapt02-pruned', adapted)
    partials = []
    for p in sorted(BUILD.rglob('prune-private-*')):
        if p.is_dir():
            label = 'adapt02-rejected-private-' + str(len(partials))
            partials.append(dict(path=rel(p), entries=archive(label, p)))
    after = {rel(p):sha(p) for p in raw.rglob('*.class')}
    assert before == after, 'Candidate input modified'
    oracle_exit = None
    strict = None
    if exitcode == 0:
        report = EV / 'adapt02-strict-full.json'
        oracle_exit = command('adapt02-strict', [JDK / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tool-classes',
            'RecoveredClassVerifier', '--original', ORIGINAL, '--recompiled', adapted, '--output', report], (0, 1))
        strict = load(report)
        assert [r['entry'] for r in strict['results']] == [r['entry'] for r in emitted]
    dump(EV / 'adapt02-scope.json', dict(
        prunerExit=exitcode, oracleExit=oracle_exit,
        nativeAudit=pin(EV / 'adapt02-native-audit.json'),
        strictReport=pin(EV / 'adapt02-strict-full.json') if strict is not None else None,
        emitted=emitted, rejectedPrivateStaging=partials,
        candidateInputUnchanged=before == after,
        selectedResults=strict['results'] if strict is not None else [],
        nativeStageAudit=[dict(entry=e['entry'],
            rawCompilerSha256=next(r['sha256'] for r in load(EV / 'classes/trial02-raw-compiler.inventory.json')['entries'] if r['entry'] == e['entry']),
            adaptedSha256=e['sha256'], oracleInputSha256=e['sha256'],
            originalInstructionsOrFramesConsulted=False) for e in emitted],
        acceptance=exitcode == 0 and oracle_exit == 0,
        classification='adapted only if strict MATCH; never ordinary'))
    if strict is not None:
        print(json.dumps({k:v for k,v in strict.items() if k not in ['results','original_only_entries','original_only']}), flush=True)


def main():
    action = sys.argv[1]
    dump(EV / 'wrappers' / (action + '.started.json'),
         dict(argv=[sys.executable, '-B', rel(__file__), action], startedAt=now(), helper=pin(__file__)))
    snapshot = EV / 'helper-snapshots' / (action + '-run.py')
    snapshot.parent.mkdir(parents=True, exist_ok=True)
    assert not snapshot.exists()
    shutil.copyfile(__file__, snapshot)
    try:
        {'prepare': prepare, 'trial01': trial01, 'trial02': trial02, 'adapt02': adapt02}[action]()
    except BaseException:
        dump(EV / 'wrappers' / (action + '.failed.json'), dict(endedAt=now(), traceback=traceback.format_exc()))
        raise
    dump(EV / 'wrappers' / (action + '.finished.json'), dict(endedAt=now(), exit=0, executedHelper=pin(snapshot)))


if __name__ == '__main__':
    main()
