import datetime, hashlib, json, os, pathlib, subprocess, sys, zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/input-controls-v10-proof'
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

def pin(path, role, timing='before-substantive-use'):
    p = pathlib.Path(path).resolve()
    data = p.read_bytes()
    row = dict(path=rel(p), resolvedPath=str(p), role=role, timing=timing,
               observedAtUtc=now(), bytes=len(data), sha256=sha(data))
    with (EVID / 'input-observations.jsonl').open('a', encoding='utf-8') as f:
        f.write(json.dumps(row, ensure_ascii=False) + '\n')
    return row

def read(path, role, timing='before-substantive-use'):
    pin(path, role, timing)
    return pathlib.Path(path).read_text(encoding='utf-8-sig')

def cmd(label, argv, role, inputs=()):
    folder = EVID / 'commands'
    folder.mkdir(exist_ok=True)
    output = folder / (label + '.json')
    assert not output.exists(), 'Refusing replay: ' + label
    receipt = dict(label=label, role=role, argv=[str(a) for a in argv], cwd=str(ROOT),
                   startedAtUtc=now(), inputs=[pin(p, 'command input: ' + role) for p in inputs],
                   exitCode=None, status='started')
    write(output, receipt)
    env = os.environ.copy()
    receipt['removedEnvironment'] = {k:env.pop(k) for k in
        ['JAVA_TOOL_OPTIONS','JDK_JAVA_OPTIONS','_JAVA_OPTIONS','CLASSPATH','JDK_JAVAC_OPTIONS'] if k in env}
    try:
        result = subprocess.run(receipt['argv'], cwd=ROOT, capture_output=True, env=env)
        for stream in ['stdout', 'stderr']:
            data = getattr(result, stream)
            p = folder / (label + '.' + stream + '.txt')
            p.write_bytes(data)
            receipt[stream] = dict(path=rel(p), bytes=len(data), sha256=sha(data))
        receipt.update(exitCode=result.returncode, status='completed', endedAtUtc=now())
    except BaseException as e:
        receipt.update(status='wrapper-failed', error=repr(e), endedAtUtc=now())
        write(output, receipt)
        raise
    write(output, receipt)
    print(json.dumps(dict(label=label, exitCode=receipt['exitCode'])), flush=True)
    return receipt

def members(path):
    rows = []
    with zipfile.ZipFile(path) as z:
        names = z.namelist()
        assert len(names) == len(set(names)) == len(set(n.casefold() for n in names))
        for info in z.infolist():
            if info.is_dir():
                continue
            assert not info.filename.startswith('/') and '..' not in pathlib.PurePosixPath(info.filename).parts
            data = z.read(info)
            rows.append(dict(entry=info.filename, bytes=len(data), sha256=sha(data)))
    return rows

def archive(directory, output):
    assert not output.exists()
    output.parent.mkdir(parents=True, exist_ok=True)
    expected = []
    with zipfile.ZipFile(output, 'w', zipfile.ZIP_DEFLATED) as z:
        for p in sorted(directory.rglob('*')):
            if p.is_file():
                data = p.read_bytes()
                entry = p.relative_to(directory).as_posix()
                z.writestr(entry, data)
                expected.append(dict(entry=entry, bytes=len(data), sha256=sha(data)))
    assert members(output) == expected
    write(EVID / (output.stem + '-archive-readback.json'), dict(path=rel(output),
          bytes=output.stat().st_size, sha256=sha(output.read_bytes()), members=expected,
          completeSourceDirectory=rel(directory)))
    return expected
