"""Record protected input hashes before reads; never executes client classes."""
import hashlib
import json
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent


def sha256(path):
    h = hashlib.sha256()
    with path.open('rb') as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()


def main():
    evidence = OWN / 'evidence'
    evidence.mkdir(exist_ok=True)
    target = evidence / 'initial-input-pins.json'
    if target.exists():
        raise SystemExit('Refuse to overwrite initial observations')
    started = datetime.now(timezone.utc).isoformat()
    paths = {
        ROOT / 'lunar-original.jar',
        ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json',
        ROOT / 'decompiled/roundtrip-candidates/cycle-v8-coordination/README.md',
        ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/SEVENTH-CYCLE.md',
    }
    for folder in (ROOT / 'decompiled/roundtrip-candidates').glob('apollo-*'):
        if folder != OWN:
            paths.update(p for p in folder.rglob('*') if p.is_file())
    paths.update(p for p in (ROOT / 'fabric-mod/tools/deobfuscation').rglob('*') if p.is_file())
    paths.update((ROOT / 'fabric-mod/docs/deobfuscation/roundtrip').glob('apollo-*.md'))
    rows = []
    unique = set()
    for path in sorted(paths):
        key = str(path.resolve()).casefold()
        if key in unique:
            continue
        unique.add(key)
        role = 'before-substantive-consumption candidate input superset'
        if path.name == 'README.md' and path.parent.name == 'cycle-v8-coordination':
            role = 'late observation: fully read before pinning, as first required action'
        rows.append({
            'path': path.relative_to(ROOT).as_posix(),
            'resolvedPath': str(path.resolve()),
            'sha256': sha256(path),
            'size': path.stat().st_size,
            'observedAtUtc': datetime.now(timezone.utc).isoformat(),
            'role': role,
        })
    expected = {
        'lunar-original.jar': '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
        'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java': 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
    }
    for row in rows:
        if row['path'] in expected and row['sha256'] != expected[row['path']]:
            raise SystemExit('Protected expected SHA mismatch: ' + row['path'])
    target.write_text(json.dumps({'startedAtUtc': started, 'finishedAtUtc': datetime.now(timezone.utc).isoformat(), 'scope': 'apollo-api-v8', 'rows': rows}, indent=2) + '\n', encoding='utf-8')
    print(json.dumps({'pins': len(rows), 'output': str(target), 'sha256': sha256(target)}))


if __name__ == '__main__':
    main()
