import datetime, hashlib, json, os, pathlib, subprocess, sys, zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/input-controls-v9-proof'
EVID = OWN / 'evidence'
EVID.mkdir(exist_ok=True)

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def rel(path):
    p = pathlib.Path(path).resolve()
    try:
        return p.relative_to(ROOT).as_posix()
    except ValueError:
        return str(p)

def write(path, data):
    p = pathlib.Path(path)
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')

def pin(path, role, timing='before-substantive-read'):
    p = pathlib.Path(path).resolve()
    started = now()
    if not p.is_file():
        row = dict(path=rel(p), resolvedPath=str(p), observedAtUtc=started,
                   role=role, timingCategory='unavailable-environment-path', exists=False)
    else:
        b = p.read_bytes()
        row = dict(path=rel(p), resolvedPath=str(p), observedAtUtc=started, role=role,
                   timingCategory=timing, exists=True, bytes=len(b), sha256=sha(b),
                   lastWriteTimeUtc=datetime.datetime.fromtimestamp(p.stat().st_mtime, datetime.timezone.utc).isoformat())
    with (EVID / 'input-observations.jsonl').open('a', encoding='utf-8') as f:
        f.write(json.dumps(row, ensure_ascii=False) + '\n')
    return row

def read(path, role):
    pin(path, role)
    return pathlib.Path(path).read_text(encoding='utf-8-sig')

def cmd(label, argv, role, inputs=()):
    commands = EVID / 'commands'
    commands.mkdir(exist_ok=True)
    path = commands / (label + '.json')
    if path.exists():
        raise RuntimeError('Refusing to replay ' + label)
    inp = [pin(p, 'command input: ' + role) for p in inputs]
    started = now()
    receipt = dict(label=label, role=role, argv=[str(a) for a in argv], cwd=str(ROOT),
                   startedAtUtc=started, inputs=inp, exitCode=None, status='started')
    write(path, receipt)
    try:
        environment = os.environ.copy()
        removed_environment = {}
        for key in ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH', 'JDK_JAVAC_OPTIONS']:
            if key in environment:
                removed_environment[key] = environment.pop(key)
        receipt['removedEnvironment'] = removed_environment
        result = subprocess.run(receipt['argv'], cwd=ROOT, capture_output=True, env=environment)
        for stream in ['stdout', 'stderr']:
            data = getattr(result, stream)
            out = commands / (label + '.' + stream + '.txt')
            out.write_bytes(data)
            receipt[stream] = dict(path=rel(out), bytes=len(data), sha256=sha(data))
        receipt.update(exitCode=result.returncode, status='completed', endedAtUtc=now())
    except BaseException as e:
        receipt.update(status='wrapper-failed', error=repr(e), endedAtUtc=now())
        write(path, receipt)
        raise
    write(path, receipt)
    print(json.dumps(dict(label=label, exitCode=receipt['exitCode'])), flush=True)
    return receipt

def zip_inventory(path):
    rows = []
    with zipfile.ZipFile(path) as z:
        infos = z.infolist()
        names = [i.filename for i in infos]
        if len(names) != len(set(names)) or len(names) != len(set(n.casefold() for n in names)):
            raise RuntimeError('Duplicate/alias ZIP entries: ' + str(path))
        for i in infos:
            if i.is_dir():
                continue
            if i.filename.startswith('/') or '..' in pathlib.PurePosixPath(i.filename).parts:
                raise RuntimeError('Unsafe member path')
            data = z.read(i)
            rows.append(dict(entry=i.filename, bytes=len(data), sha256=sha(data)))
    return rows

def archive_dir(directory, output):
    directory, output = pathlib.Path(directory), pathlib.Path(output)
    output.parent.mkdir(parents=True, exist_ok=True)
    if output.exists():
        raise RuntimeError('Archive exists: ' + str(output))
    expected = []
    with zipfile.ZipFile(output, 'w', zipfile.ZIP_DEFLATED) as z:
        for p in sorted(directory.rglob('*')):
            if p.is_file():
                data = p.read_bytes()
                entry = p.relative_to(directory).as_posix()
                z.writestr(entry, data)
                expected.append(dict(entry=entry, bytes=len(data), sha256=sha(data)))
    actual = zip_inventory(output)
    assert expected == actual
    write(EVID / (output.stem + '-archive-readback.json'),
          dict(path=rel(output), bytes=output.stat().st_size, sha256=sha(output.read_bytes()),
               members=actual, completeSourceDirectory=rel(directory)))
    return actual
