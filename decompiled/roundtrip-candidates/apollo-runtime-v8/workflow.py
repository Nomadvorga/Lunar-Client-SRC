"""Offline, bounded compiler/strict evidence; no client class loading."""
import datetime, gzip, hashlib, json, pathlib, shutil, subprocess, sys, zipfile
from audit import ROOT, SCOPE, now, pin, save, sha

BUILD = ROOT / 'fabric-mod/build/apollo-runtime-v8-measurements'
JDK8 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot')
JDK21 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVAC = JDK8 / 'bin/javac.exe'
JAVAP = JDK8 / 'bin/javap.exe'
JAVA = JDK21 / 'bin/java.exe'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
LOMBOK = ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
OWNER = 'com/lunarclient/apollo/event/ReflectiveConsumer'
SOURCE = OWNER + '.java'
ENTRY = OWNER + '.class'

def relative(path):
    path = pathlib.Path(path).resolve()
    return path.relative_to(ROOT).as_posix() if path.is_relative_to(ROOT) else str(path)

def binarysha(data):
    return hashlib.sha256(data).hexdigest()

def run(label, exe, args, evidence):
    evidence.mkdir(parents=True, exist_ok=True)
    receipt = {'label': label, 'executable': str(exe), 'argv': [str(x) for x in args],
               'cwd': str(ROOT), 'startedAtUtc': now()}
    save(evidence / (label + '.started.json'), receipt)
    result = subprocess.run([str(exe), *map(str, args)], cwd=ROOT,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    (evidence / (label + '.stdout.txt')).write_bytes(result.stdout)
    (evidence / (label + '.stderr.txt')).write_bytes(result.stderr)
    receipt.update({'finishedAtUtc': now(), 'exit': result.returncode,
                    'stdoutSha256': binarysha(result.stdout),
                    'stderrSha256': binarysha(result.stderr)})
    save(evidence / (label + '.invocation.json'), receipt)
    return receipt

def safe_read(archive):
    with zipfile.ZipFile(archive) as z:
        names = z.namelist()
        if len(names) != len(set(names)):
            raise RuntimeError('Duplicate archive entries: ' + str(archive))
        if any(n.startswith('/') or '\\' in n or '..' in n.split('/') for n in names):
            raise RuntimeError('Unsafe archive entry: ' + str(archive))
        return {n: z.read(n) for n in names if not n.endswith('/')}

def archive(path, entries):
    path.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(path, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for name, data in sorted(entries.items()):
            z.writestr(name, data)
    back = safe_read(path)
    if back != entries:
        raise RuntimeError('Archive complete readback failed')
    return {'path': relative(path), 'sha256': sha(path), 'completeReadback': True,
            'entries': [{'entry': n, 'sha256': binarysha(b), 'bytes': len(b)}
                        for n, b in sorted(entries.items())]}

def prepare():
    marker = SCOPE / 'selection.json'
    if marker.exists():
        raise RuntimeError('Already prepared')
    envfiles = [JAVAC, JAVAP, JAVA, JDK21/'bin/javac.exe', JDK8/'lib/tools.jar',
                JDK8/'jre/lib/rt.jar', JDK8/'release', JDK21/'release',
                JDK21/'lib/modules', pathlib.Path(sys.executable)]
    pin([str(p) for p in envfiles])
    original = safe_read(ROOT / 'lunar-original.jar')
    lombok = safe_read(LOMBOK)
    baseline = json.loads((ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json').read_text())
    historical = json.loads((ROOT / 'decompiled/roundtrip-candidates/apollo-protobuf-v6/selection.json').read_text())['historical92_entries']
    excluded = {r['entry'] for r in baseline['classes']} | set(historical)
    expected = sorted(n for n in original if n == ENTRY or n.startswith(OWNER + '$'))
    assert expected == [ENTRY] and not (set(expected) & excluded)
    dependencies = [('lunar-original.jar', 'com/lunarclient/apollo/event/Event.class', original),
                    (relative(LOMBOK), 'lombok/Generated.class', lombok)]
    view = {}
    donors = []
    for donor, entry, contents in dependencies:
        if any(n.startswith('META-INF/versions/') and n.endswith('/' + entry) for n in contents):
            raise RuntimeError('Ambiguous multi-release donor ' + entry)
        if entry in expected or entry in view:
            raise RuntimeError('Ownership overlap ' + entry)
        view[entry] = contents[entry]
        donors.append({'archive': donor, 'archiveSha256': sha(ROOT/donor), 'entry': entry,
                       'entrySha256': binarysha(contents[entry]), 'entryBytes': len(contents[entry])})
    viewpath = SCOPE / 'dependencies/genuine-event-annotations-view.zip'
    viewarchive = archive(viewpath, view)
    save(SCOPE / 'evidence/declaration-view.json', {
        'policy': 'unchanged selected genuine donor entries; no implementation replacements',
        'duplicatesRejected': True, 'multiReleaseOwnersRejected': True,
        'selectedOwnershipOverlap': [], 'donors': donors, 'archive': viewarchive})
    raw = ROOT / 'decompiled/render-complete/raw' / SOURCE
    src = SCOPE / 'sources' / SOURCE
    src.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(raw, src)
    save(marker, {'schema': 'apollo-runtime-v8-source-selection',
        'assignmentDate': '2026-11-30', 'actualPreparedAtUtc': now(),
        'frozenHead': 'f6236bd3d781cfab851946397d3eccfc41320677',
        'baseline': {'ordinary': 251, 'adapted': 198, 'union': 449, 'historicalExcluded': len(historical)},
        'newHypothesesAllowed': 3, 'plannedTargetHypotheses': 1,
        'hypothesis': 'Compile the unchanged CFR ReflectiveConsumer implementation with genuine JDK8; preserve multi-catch, generic signature, Generated annotation and compiler-emitted synthetic Consumer bridge.',
        'sourceUnits': [{'source': SOURCE, 'rawPath': relative(raw), 'rawSha256': sha(raw),
                         'compilerInput': relative(src), 'sourceSha256': sha(src),
                         'sourceChanges': [], 'expectedEntries': expected,
                         'originalClasses': [{'entry': n, 'sha256': binarysha(original[n])} for n in expected]}],
        'screenedNotSelected': [
          {'owner': 'EventBus', 'reason': 'Saved v7 screening proves unsupported RuntimeInvisibleTypeAnnotations on enclosing owner; no unsupported-only trial or partial nested recovery.'},
          {'owner': 'ApolloRequest', 'reason': 'Saved v7 screening proves unsupported field RuntimeInvisibleTypeAnnotations; no trial.'},
          {'owner': 'ApolloRoundtripManager/ApolloPaginationManager/UncertainFuture/ApolloModule/ApolloStatsThread', 'reason': 'Frozen accepted identities; not recompiled.'},
          {'owner': 'Event payloads, API contracts, common values, Timer values, protobuf messages', 'reason': 'Other assignments or outside runtime helper selection.'}],
        'limitations': 'Structural comparison only; no reflection invocation, event dispatch, scheduler execution, race, runtime or JVM verification claim.'})
    BUILD.mkdir(parents=True, exist_ok=True)
    e = SCOPE / 'evidence/environment-before'
    run('javac-version', JAVAC, ['-version'], e)
    run('java-version', JAVA, ['-version'], e)
    run('original-javap', JAVAP, ['-classpath', ROOT/'lunar-original.jar', '-p', '-c', '-s', '-verbose', OWNER.replace('/', '.')], SCOPE/'evidence/inspection')
    print(json.dumps({'prepared': True, 'expected': expected}))

def trial():
    evidence = SCOPE / 'evidence/trials/hypothesis-1'
    output = BUILD / 'hypothesis-1'
    if evidence.exists() or output.exists():
        raise RuntimeError('Never replay completed/partial trials')
    classes = output / 'classes'
    classes.mkdir(parents=True)
    empty = output / 'empty-sourcepath'
    empty.mkdir()
    src = SCOPE / 'sources' / SOURCE
    snapshot = evidence / 'sources' / SOURCE
    snapshot.parent.mkdir(parents=True)
    shutil.copyfile(src, snapshot)
    args = ['-J-Xmx512m', '-source', '8', '-target', '8', '-proc:none', '-implicit:none',
            '-encoding', 'UTF-8', '-g:none', '-sourcepath', empty,
            '-classpath', SCOPE/'dependencies/genuine-event-annotations-view.zip', '-d', classes, src]
    (evidence/'compiler.expanded.args').write_text('\n'.join('"'+str(x).replace('\\','/')+'"' for x in args)+'\n', encoding='utf-8')
    compiler = run('compiler', JAVAC, args, evidence)
    emitted = {p.relative_to(classes).as_posix(): p.read_bytes() for p in classes.rglob('*.class')}
    saved = archive(evidence/'emitted-classes.zip', emitted)
    report = None
    strict = None
    if emitted:
        reportpath = output / 'strict.full.json'
        # Source launcher compiles only the unchanged verifier, never a target class.
        strict = run('strict', JAVA, ['-Xmx768m', '-Djava.io.tmpdir='+str(output), str(ORACLE),
            '--original', ROOT/'lunar-original.jar', '--recompiled', classes,
            '--output', reportpath], evidence)
        if reportpath.exists():
            data = reportpath.read_bytes()
            report = json.loads(data)
            compressed = gzip.compress(data, mtime=0)
            gz = evidence / 'strict.full.json.gz'
            gz.write_bytes(compressed)
            assert gzip.decompress(gz.read_bytes()) == data
            save(evidence/'strict.report-pins.json', {'fullSha256': binarysha(data),
                'fullBytes': len(data), 'gzipSha256': sha(gz), 'completeReadback': True})
            projection = {k:v for k,v in report.items() if k != 'original_only'}
            projection['originalOnlyOmission'] = {'count': len(report.get('original_only', [])),
                'completeSource': relative(gz), 'fullSha256': binarysha(data)}
            save(evidence/'strict.selected.json', projection)
        run('candidate-javap', JAVAP, ['-classpath', classes, '-p', '-c', '-s', '-verbose',
            *[n[:-6].replace('/', '.') for n in sorted(emitted)]], evidence)
    expected = json.loads((SCOPE/'selection.json').read_text())['sourceUnits'][0]['expectedEntries']
    matches = {r['entry'] for r in (report or {}).get('results', []) if r['status'] == 'MATCH'}
    closure = {'source': SOURCE, 'expected': expected, 'emitted': sorted(emitted),
        'missing': sorted(set(expected)-set(emitted)), 'extra': sorted(set(emitted)-set(expected)),
        'compilerSucceeded': compiler['exit'] == 0,
        'fullyPassing': compiler['exit'] == 0 and set(expected) == set(emitted) and set(expected) <= matches}
    save(evidence/'trial.json', {'hypothesis': 1, 'compiler': compiler, 'strict': strict,
        'sourceSha256': sha(src), 'snapshot': relative(snapshot), 'snapshotSha256': sha(snapshot),
        'outputArchive': saved, 'closure': closure,
        'summary': {k: (report or {}).get(k) for k in ['selected','matched','mismatched','unresolved','selected_scope_matches']}})
    print(json.dumps({'compilerExit': compiler['exit'], 'strictExit': strict and strict['exit'],
                      'closure': closure, 'results': (report or {}).get('results', [])}, indent=2))

def adapt():
    evidence = SCOPE / 'evidence/adapted'
    output = BUILD / 'adapted'
    if evidence.exists() or output.exists():
        raise RuntimeError('Never replay completed/partial adaptations')
    trialpath = SCOPE / 'evidence/trials/hypothesis-1/trial.json'
    trialdata = json.loads(trialpath.read_text())
    rawreport = json.loads((trialpath.parent/'strict.selected.json').read_text())
    assert trialdata['compiler']['exit'] == 0
    assert not trialdata['closure']['missing'] and not trialdata['closure']['extra']
    assert all(r['status'] == 'MISMATCH' and r['differences'] and
               all(d['fact'].endswith('/Code/StackMapTable') for d in r['differences'])
               for r in rawreport['results'])
    toolsource = ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6/tools/source/PruneDeadFrameLocals.java'
    tooljar = ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6/tools/unchanged-precompiled-tools.jar'
    assert sha(toolsource) == '432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'
    asms = [ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6/dependencies'/n
            for n in ['asm-9.8.jar', 'asm-analysis-9.8.jar', 'asm-tree-9.8.jar']]
    entries = safe_read(trialpath.parent/'emitted-classes.zip')
    assert set(entries) == {ENTRY}
    assert binarysha(entries[ENTRY]) == rawreport['results'][0]['recompiled_sha256']
    inputdir = output/'compiler-input'
    inputdir.mkdir(parents=True)
    for name, data in entries.items():
        p = inputdir/name
        p.parent.mkdir(parents=True, exist_ok=True)
        p.write_bytes(data)
    evidence.mkdir(parents=True)
    snapshot = evidence/'expected-input.tsv'
    snapshot.write_text('# prune-dead-frame-locals-input-v1\n'+
                        ''.join(binarysha(b)+'\t'+n+'\n' for n,b in sorted(entries.items())), encoding='utf-8')
    save(evidence/'stage-input-bindings.json', {'classification': 'ADAPTED',
        'compilerTrial': relative(trialpath), 'compilerTrialSha256': sha(trialpath),
        'toolSource': {'path': relative(toolsource), 'sha256': sha(toolsource)},
        'toolJar': {'path': relative(tooljar), 'sha256': sha(tooljar)},
        'asm': [{'path': relative(p), 'sha256': sha(p)} for p in asms],
        'originalProvidedToAdapter': False, 'constantPoolInsertion': False,
        'sourceChanges': [], 'newTransformTool': False,
        'policy': 'Existing uniform-compact candidate-instruction liveness; no original frame or code copying.'})
    classes = output/'pruned-classes'
    reportpath = output/'pruning.json'
    command = run('prune', JAVA, ['-Xmx768m', '-cp', ';'.join(str(p) for p in [tooljar,*asms]),
        'PruneDeadFrameLocals', '--input', inputdir, '--expect-input', snapshot,
        '--source', toolsource, '--encoding', 'compact', '--output', classes,
        '--report', reportpath], evidence)
    if reportpath.exists():
        shutil.copyfile(reportpath, evidence/'pruning.json')
    emitted = {p.relative_to(classes).as_posix():p.read_bytes() for p in classes.rglob('*.class')} if classes.exists() else {}
    saved = archive(evidence/'whole-stage-output.zip', emitted)
    save(evidence/'stage-result.json', {'command': command, 'archive': saved,
        'inputs': [{'entry':n,'sha256':binarysha(b)} for n,b in sorted(entries.items())],
        'outputs': [{'entry':n,'sha256':binarysha(b),'byteIdenticalToInput':b==entries.get(n)} for n,b in sorted(emitted.items())]})
    if command['exit'] != 0 or set(entries) != set(emitted):
        raise RuntimeError('Failed adapter retained; no strict acceptance')
    fullreport = output/'strict.full.json'
    strict = run('strict', JAVA, ['-Xmx768m', '-Djava.io.tmpdir='+str(output), ORACLE,
        '--original', ROOT/'lunar-original.jar', '--recompiled', classes, '--output', fullreport], evidence)
    data = fullreport.read_bytes()
    report = json.loads(data)
    gz = evidence/'strict.full.json.gz'
    gz.write_bytes(gzip.compress(data, mtime=0))
    assert gzip.decompress(gz.read_bytes()) == data
    save(evidence/'strict.report-pins.json', {'fullSha256':binarysha(data),'fullBytes':len(data),
        'gzipSha256':sha(gz),'completeReadback':True})
    projection = {k:v for k,v in report.items() if k != 'original_only'}
    projection['originalOnlyOmission'] = {'count':len(report.get('original_only',[])),
        'completeSource':relative(gz),'fullSha256':binarysha(data)}
    save(evidence/'strict.selected.json', projection)
    run('candidate-javap', JAVAP, ['-classpath',classes,'-p','-c','-s','-verbose',
        *[n[:-6].replace('/','.') for n in sorted(emitted)]], evidence)
    save(evidence/'result.json', {'strict':strict,'selected':report['selected'],
        'matched':report['matched'],'mismatched':report['mismatched'],
        'unresolved':report['unresolved'],'results':report['results']})
    print(json.dumps({'adapterExit':command['exit'],'strictExit':strict['exit'],
                      'results':report['results']},indent=2))

if __name__ == '__main__':
    {'prepare': prepare, 'trial': trial, 'adapt': adapt}[sys.argv[1]]()
