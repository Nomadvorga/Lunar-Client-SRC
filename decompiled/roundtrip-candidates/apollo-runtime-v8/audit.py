"""Owned cycle-eight evidence helper. Never loads client classes."""
import datetime, hashlib, json, pathlib, sys

ROOT = pathlib.Path(__file__).resolve().parents[3]
SCOPE = pathlib.Path(__file__).resolve().parent

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(path):
    h = hashlib.sha256()
    with open(path, 'rb') as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()

def save(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(data, indent=2) + '\n', encoding='utf-8')

def pin(paths, role='before-consumption'):
    dest = SCOPE / 'evidence/protected-before.json'
    data = json.loads(dest.read_text()) if dest.exists() else {'observations': []}
    seen = {r['resolvedPath'].casefold(): r for r in data['observations']}
    for name in paths:
        path = (ROOT / name).resolve()
        if not path.is_file():
            raise FileNotFoundError(path)
        value = sha(path)
        previous = seen.get(str(path).casefold())
        if previous:
            if previous['sha256'] != value:
                raise RuntimeError('Protected input changed: ' + str(path))
            continue
        row = {'path': path.relative_to(ROOT).as_posix() if path.is_relative_to(ROOT) else str(path),
               'resolvedPath': str(path), 'sha256': value,
               'observedAtUtc': now(), 'role': role}
        data['observations'].append(row)
        seen[str(path).casefold()] = row
    save(dest, data)
    return {'pinned': len(data['observations']), 'observedAtUtc': now()}

if __name__ == '__main__':
    if sys.argv[1] == 'pin':
        print(json.dumps(pin(sys.argv[2:])))
    else:
        raise ValueError(sys.argv[1])
