"""Owned ninth-cycle evidence helper. Never imports or runs client code."""
import datetime
import hashlib
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
PINS = OWN / 'protected-hashes.json'

def utc():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(path):
    h = hashlib.sha256()
    with Path(path).open('rb') as f:
        for block in iter(lambda: f.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()

def pin(path, role, timing='before-substantive-read'):
    p = Path(path)
    if not p.is_absolute():
        p = ROOT / p
    p = p.resolve(strict=True)
    data = json.loads(PINS.read_text()) if PINS.exists() else {
        'schema': 'protected-hashes-v1', 'created_utc': utc(),
        'observations': [], 'unavailable_environment_paths': [],
        'timing_caveat': 'Current pins do not establish historical execution timing.'}
    existing = [x for x in data['observations'] if x['resolved_path'].casefold() == str(p).casefold()]
    digest = sha(p)
    if existing:
        if existing[0]['sha256'] != digest:
            raise RuntimeError('Protected input changed: ' + str(p))
        return existing[0]
    st = p.stat()
    row = dict(observed_path=str(path), resolved_path=str(p), sha256=digest,
               bytes=st.st_size, pin_utc=utc(), role=role, timing=timing,
               file_mtime_utc=datetime.datetime.fromtimestamp(st.st_mtime, datetime.timezone.utc).isoformat())
    data['observations'].append(row)
    PINS.write_text(json.dumps(data, indent=2) + '\n', encoding='utf-8')
    return row

if __name__ == '__main__':
    import sys
    for p in sys.argv[1:]:
        print(json.dumps(pin(p, 'discovery input')))
