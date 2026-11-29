"""Owned offline measurement utilities. Never import or execute target code."""
import argparse
import hashlib
import json
from pathlib import Path
import subprocess
import sys
import time
import zipfile

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]
EVIDENCE = HERE / 'evidence'

def sha(path):
    h = hashlib.sha256()
    with Path(path).open('rb') as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b''):
            h.update(chunk)
    return h.hexdigest()

def rel(path):
    p = Path(path).resolve()
    try:
        return p.relative_to(ROOT).as_posix()
    except ValueError:
        return str(p)

def save(path, data):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(data, indent=2) + '\n', encoding='utf-8')

def pin(paths):
    dest = EVIDENCE / 'protected-before.json'
    old = json.loads(dest.read_text()) if dest.exists() else {}
    for path in paths:
        p = Path(path)
        if not p.is_absolute():
            p = ROOT / p
        key = rel(p)
        value = {'sha256': sha(p), 'bytes': p.stat().st_size}
        if key in old and old[key] != value:
            raise ValueError('Protected input drift: ' + key)
        old[key] = value
    save(dest, dict(sorted(old.items())))
    return old

def run(label, command, cwd=None):
    dest = EVIDENCE / 'commands' / (label + '.json')
    if dest.exists():
        raise ValueError('Refuse to replay ' + label)
    exe = Path(command[0])
    pin([exe])
    started = time.time()
    result = subprocess.run(command, cwd=cwd or ROOT, capture_output=True)
    record = {'command': command, 'cwd': rel(cwd or ROOT),
              'executable_sha256': sha(exe), 'elapsed_seconds': time.time()-started,
              'exit': result.returncode, 'stdout': result.stdout.decode('utf-8', 'replace'),
              'stderr': result.stderr.decode('utf-8', 'replace'),
              'script_inputs': [{'path': rel(Path(s)), 'sha256': sha(Path(s))}
                                for s in command[1:] if Path(s).suffix in ['.py','.java'] and Path(s).is_file()],
              'target_classes_loaded_or_executed': False}
    save(dest, record)
    print(json.dumps({'label': label, 'exit': result.returncode,
                      'stdout': record['stdout'][:8000], 'stderr': record['stderr'][:12000]}))
    return record

def main():
    ap = argparse.ArgumentParser()
    sub = ap.add_subparsers(dest='action', required=True)
    p = sub.add_parser('pin')
    p.add_argument('paths', nargs='+')
    p = sub.add_parser('scan')
    p.add_argument('--pattern', default='server|network|config|SERVER')
    args = ap.parse_args()
    if args.action == 'pin':
        print(json.dumps({'protected_count': len(pin(args.paths))}))
    elif args.action == 'scan':
        import re
        base = ROOT / 'decompiled/render-complete/readable/com/moonsworth/lunar/client'
        rows = []
        for p in base.rglob('*.java'):
            data = p.read_bytes()
            text = data.decode('utf-8')
            if re.search(args.pattern, text) and len(text.splitlines()) <= 160:
                rows.append({'path': rel(p), 'lines': len(text.splitlines()),
                             'sha256': hashlib.sha256(data).hexdigest(),
                             'hits': [s.strip() for s in text.splitlines() if re.search(args.pattern,s)][:8]})
        pin([ROOT / r['path'] for r in rows])
        save(EVIDENCE / 'discovery-small-source-candidates.json', rows)
        print(json.dumps(rows, indent=2))

if __name__ == '__main__':
    main()
