"""Owned, static-only evidence capture; never import or execute target classes."""
import datetime
import hashlib
import json
import pathlib
import subprocess
import sys
import zipfile

SCOPE = pathlib.Path(__file__).resolve().parent
ROOT = SCOPE.parents[2]
EVIDENCE = SCOPE / 'evidence'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/client-session-v8.md'

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(path):
    return hashlib.sha256(pathlib.Path(path).read_bytes()).hexdigest()

def label(path):
    path = pathlib.Path(path).resolve()
    try:
        return path.relative_to(ROOT).as_posix()
    except ValueError:
        return str(path)

def save(path, value):
    path = pathlib.Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')

def pin(paths, role='before-consumption'):
    dest = EVIDENCE / 'protected-before.json'
    rows = json.loads(dest.read_text(encoding='utf-8')) if dest.exists() else []
    known = {str(pathlib.Path(r['absolutePath'])).casefold(): r for r in rows}
    added = []
    for item in paths:
        path = pathlib.Path(item).resolve()
        files = sorted(p for p in path.rglob('*') if p.is_file()) if path.is_dir() else [path]
        for f in files:
            digest = sha(f)
            key = str(f).casefold()
            if key in known:
                if known[key]['sha256'] != digest:
                    raise RuntimeError('Protected input changed: ' + str(f))
                continue
            row = {'path': label(f), 'absolutePath': str(f), 'sha256': digest,
                   'bytes': f.stat().st_size, 'observedAtUtc': now(), 'role': role}
            rows.append(row)
            known[key] = row
            added.append(row)
    save(dest, rows)
    return {'added': len(added), 'protectedTotal': len(rows)}

def archive(directory, destination):
    directory, destination = pathlib.Path(directory), pathlib.Path(destination)
    rows = []
    destination.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(destination, 'w', zipfile.ZIP_DEFLATED) as z:
        for f in sorted(directory.rglob('*')):
            if not f.is_file():
                continue
            name = f.relative_to(directory).as_posix()
            content = f.read_bytes()
            z.writestr(name, content)
            rows.append({'entry': name, 'bytes': len(content),
                         'sha256': hashlib.sha256(content).hexdigest()})
    with zipfile.ZipFile(destination) as z:
        assert z.testzip() is None
        assert sorted(z.namelist()) == [r['entry'] for r in rows]
        for row in rows:
            assert hashlib.sha256(z.read(row['entry'])).hexdigest() == row['sha256']
    result = {'sourceDirectory': label(directory), 'archive': label(destination),
              'sha256': sha(destination), 'entries': rows, 'checkedReadback': True}
    save(destination.with_suffix('.inventory.json'), result)
    return result

def run(name, argv, emissions=None):
    dest = EVIDENCE / name
    dest.mkdir(parents=True, exist_ok=False)
    executable = pathlib.Path(argv[0]).resolve()
    if executable.is_file():
        pin([executable], 'before-execution-executable')
    argfiles = []
    for arg in argv[1:]:
        if arg.startswith('@'):
            f = pathlib.Path(arg[1:]).resolve()
            argfiles.append({'path': label(f), 'sha256': sha(f),
                             'expandedText': f.read_text(encoding='utf-8')})
    record = {'startedAtUtc': now(), 'workingDirectory': str(ROOT),
              'executable': str(executable), 'argv': argv, 'argfiles': argfiles}
    try:
        result = subprocess.run(argv, cwd=ROOT, capture_output=True, check=False)
        record['numericExit'] = result.returncode
        (dest / 'stdout.log').write_bytes(result.stdout)
        (dest / 'stderr.log').write_bytes(result.stderr)
    except Exception as error:
        record['numericExit'] = None
        record['launchError'] = repr(error)
        (dest / 'stdout.log').write_bytes(b'')
        (dest / 'stderr.log').write_text(repr(error), encoding='utf-8')
    record['finishedAtUtc'] = now()
    record['stdoutSha256'] = sha(dest / 'stdout.log')
    record['stderrSha256'] = sha(dest / 'stderr.log')
    if emissions:
        record['emissions'] = archive(emissions, dest / 'emissions.zip')
    save(dest / 'command.json', record)
    return record

def seal():
    before = json.loads((EVIDENCE / 'protected-before.json').read_text(encoding='utf-8'))
    after = []
    for row in before:
        f = pathlib.Path(row['absolutePath'])
        digest = sha(f)
        after.append({**row, 'beforeSha256': row['sha256'], 'afterSha256': digest,
                      'afterObservedAtUtc': now(), 'unchanged': digest == row['sha256']})
    assert all(r['unchanged'] for r in after)
    save(SCOPE / 'protected-hashes.json', {
        'purposeDate': '2026-11-30',
        'clockNote': 'Environment UTC observations retained verbatim; purpose date is the assigned cycle date.',
        'pairs': after, 'currentOnlyObservations': [],
        'initialCoordinationRead': 'README was fully read before its first hash; no retrospective before-read guarantee.',
        'noBackgroundProcessesStarted': True})
    files = sorted(p for p in SCOPE.rglob('*') if p.is_file() and p.name != 'inventory.json') + [DOC]
    seen = {}
    rows = []
    for f in files:
        key = str(f.resolve()).casefold()
        digest = sha(f)
        if key in seen:
            assert seen[key] == digest
            continue
        seen[key] = digest
        rows.append({'path': label(f), 'sha256': digest, 'bytes': f.stat().st_size,
                     'classification': 'durable-owned-artifact'})
    inventory = SCOPE / 'inventory.json'
    save(inventory, {'sealedAtUtc': now(), 'excludesOnly': label(inventory),
                     'artifacts': rows, 'artifactCount': len(rows)})
    check = json.loads(inventory.read_text(encoding='utf-8'))
    assert all(sha(ROOT / row['path']) == row['sha256'] for row in check['artifacts'])
    return {'inventorySha256': sha(inventory), 'artifacts': len(rows),
            'protectedUnchanged': len(after), 'noBackgroundMutations': True}

if __name__ == '__main__':
    mode, *args = sys.argv[1:]
    if mode == 'pin':
        print(json.dumps(pin(args)))
    elif mode == 'run':
        name, separator, *argv = args
        assert separator == '--'
        print(json.dumps(run(name, argv)))
    elif mode == 'seal':
        print(json.dumps(seal()))
    else:
        raise ValueError(mode)
