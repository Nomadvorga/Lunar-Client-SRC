"""Record a genuine observation before consuming protected inputs in this scope."""
import datetime
import hashlib
import json
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parents[3]
SCOPE = pathlib.Path(__file__).resolve().parent
LOG = SCOPE / 'evidence' / 'consumed-before.json'

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def pin(paths):
    old = json.loads(LOG.read_text(encoding='utf-8-sig')) if LOG.exists() else []
    known = {x['resolvedPath'].casefold(): x for x in old}
    result = []
    for value in paths:
        target = pathlib.Path(value)
        if not target.is_absolute():
            target = ROOT / target
        target = target.resolve(strict=True)
        files = sorted(p for p in target.rglob('*') if p.is_file()) if target.is_dir() else [target]
        for path in files:
            key = str(path).casefold()
            start = now()
            sha = hashlib.sha256(path.read_bytes()).hexdigest()
            if key in known:
                if known[key]['sha256'] != sha:
                    raise RuntimeError(f'Conflicting protected path: {path}')
                continue
            try:
                relative = path.relative_to(ROOT).as_posix()
            except ValueError:
                relative = str(path)
            row = dict(path=relative, resolvedPath=str(path), sha256=sha,
                       startedUtc=start, finishedUtc=now(),
                       role='before-consumption', qualification='Pinned before content read/use by this session.')
            old.append(row)
            known[key] = row
            result.append(row)
    LOG.write_text(json.dumps(old, indent=2) + '\n', encoding='utf-8')
    return result

if __name__ == '__main__':
    rows = pin(sys.argv[1:])
    print(json.dumps(dict(newPins=len(rows), paths=[r['path'] for r in rows]), indent=2))
