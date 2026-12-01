"""Preserve Task 04 evidence without replaying compilation or comparisons."""
import json
import pathlib
import zipfile

import recover as r


def files(p):
    return sorted(x for x in p.rglob('*') if x.is_file())


def archive(directory, target):
    index = []
    with zipfile.ZipFile(target, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for p in files(directory):
            entry = p.relative_to(directory).as_posix()
            b = p.read_bytes()
            z.writestr(entry, b)
            index.append({'entry': entry, 'sha256': r.sha(b), 'bytes': len(b)})
    with zipfile.ZipFile(target) as z:
        assert z.namelist() == [row['entry'] for row in index]
        for row in index:
            b = z.read(row['entry'])
            assert r.sha(b) == row['sha256'] and len(b) == row['bytes']
    return {'archive': r.record(target), 'entries': index, 'readbackVerified': True}


def preserve():
    # New, bounded static witnesses; no completed measurement is replayed.
    r.run('07-style-and-interface-javap', r.J21 / 'bin/javap.exe', [
        '-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', r.JAR,
        (r.MODULE + '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO').replace('/', '.'),
        (r.MODULE + '$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC').replace('/', '.'),
    ], [r.JAR, pathlib.Path(__file__)])
    protection = r.load(r.EV / 'protected-before.json')
    after = []
    for before in protection['files']:
        path = pathlib.Path(before['path'])
        if not path.is_absolute():
            path = r.ROOT / path
        current = r.record(path)
        after.append({'before': before, 'after': current, 'unchanged': current == before})
    assert all(row['unchanged'] for row in after)
    r.save(r.EV / 'protected-after.json', {'files': after, 'allUnchanged': True,
        'qualification': 'Endpoint equality after disclosed orientation reads, not retrospective proof of before-read capture.'})
    raw = r.BUILD / 'trial-02/raw'
    expected = [r.SELECTED + '.class']
    assert [p.relative_to(raw).as_posix() for p in files(raw)] == expected
    with zipfile.ZipFile(r.JAR) as z:
        closure = sorted(n for n in z.namelist() if n == r.SELECTED + '.class' or n.startswith(r.SELECTED + '$') and n.endswith('.class'))
        assert closure == expected
        original = z.read(expected[0])
    report = r.load(r.EV / 'trial-02-raw.strict-full.json')
    assert report['selected_scope_matches'] and report['selected'] == report['matched'] == 1
    assert report['mismatched'] == report['unresolved'] == report['original_missing'] == 0
    row = report['results'][0]
    assert row['entry'] == expected[0] and row['status'] == 'MATCH' and row['differences'] == []
    candidate = (raw / expected[0]).read_bytes()
    assert r.sha(original) == row['original_sha256']
    assert r.sha(candidate) == row['recompiled_sha256']
    (r.OWN / 'artifacts').mkdir(exist_ok=True)
    a = archive(raw, r.OWN / 'artifacts/candidate-raw.jar')
    r.save(r.EV / 'candidate-raw-inventory.json', a)
    build = archive(r.BUILD, r.OWN / 'artifacts/build-snapshot.zip')
    r.save(r.EV / 'build-snapshot-inventory.json', build)
    invocations = []
    for p in sorted((r.EV / 'commands').glob('*.command.json')):
        label = p.name[:-len('.command.json')]
        outcome = r.EV / 'commands' / (label + '.result.json')
        invocations.append({'label': label, 'command': r.record(p), 'result': r.record(outcome),
                            'exitCode': r.load(outcome)['exitCode']})
    r.save(r.EV / 'invocations.json', {'nativeProcessCount': len(invocations), 'invocations': invocations,
        'targetCompilers': 2, 'strictComparisons': 2, 'targetClassesLoadedOrExecuted': False})
    source = r.OWN / 'sources-01' / (r.SELECTED + '.java')
    upstream = r.ROOT / 'decompiled/render-complete/readable' / (r.SELECTED + '.java')
    assert source.read_bytes() == upstream.read_bytes()
    r.save(r.OWN / 'candidate.json', {
        'schema': 'task04-direction-local-candidate-v1', 'status': 'LOCAL_STRICT_MATCH_PENDING_COORDINATOR_REVIEW',
        'pipeline': 'ordinary-raw-javac', 'entry': expected[0], 'completeOriginalOwnerClosure': closure,
        'nestedOrAnonymousClasses': [], 'source': r.record(source), 'upstream': r.record(upstream),
        'sourceBytesUnchanged': True, 'originalJar': r.record(r.JAR),
        'originalClassSha256': r.sha(original), 'candidateClassSha256': r.sha(candidate),
        'byteIdenticalToOriginal': original == candidate, 'compilerExit': 0,
        'compilerCommand': r.record(r.EV / 'commands/trial-02-compile.command.json'),
        'compilerResult': r.record(r.EV / 'commands/trial-02-compile.result.json'),
        'candidateArchive': r.record(r.OWN / 'artifacts/candidate-raw.jar'),
        'strictReport': r.record(r.EV / 'trial-02-raw.strict-full.json'),
        'oracleSource': r.record(r.TOOLS[0]), 'policy': report['policy'],
        'boundary': '525-class genuine original-JAR bounded compiler dependency view; three class/package prefix aliases occur only in dependency lookup. Target original implementation excluded. Raw candidate requires no inverse, synthetic-name restoration, flag edits, frame edits or metadata stripping.',
        'admissionsModified': False, 'runtimeBehaviorOrOriginalSourceTextIdentityProven': False,
    })
    print(json.dumps({'candidate': r.record(r.OWN / 'candidate.json'), 'buildArchive': build['archive'],
                      'buildFiles': len(build['entries']), 'invocations': len(invocations),
                      'protectionChecks': len(after)}, indent=2))


def seal():
    assert (r.OWN / 'REPORT.md').exists() and (r.OWN / 'result.json').exists()
    before = r.load(r.EV / 'protected-after.json')
    for row in before['files']:
        p = pathlib.Path(row['after']['path'])
        if not p.is_absolute():
            p = r.ROOT / p
        assert r.record(p) == row['after']
    r.save(r.OWN / 'inventory.json', {'schema': 'task04-owned-artifact-inventory-v1', 'selfExcluded': True,
        'files': [r.record(p) for p in files(r.OWN) if p.name != 'inventory.json'],
        'ownedBuildArchiveInventory': r.record(r.EV / 'build-snapshot-inventory.json')})
    print(json.dumps({'status': 'SEALED', 'inventory': r.record(r.OWN / 'inventory.json')}, indent=2))


if __name__ == '__main__':
    import sys
    {'preserve': preserve, 'seal': seal}[sys.argv[1]]()
