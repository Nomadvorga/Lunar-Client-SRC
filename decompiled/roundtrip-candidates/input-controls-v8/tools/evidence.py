"""Owned cycle-eight evidence recorder; never imports or executes target classes."""
import argparse
import datetime
import hashlib
import json
import pathlib
import subprocess
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[4]
OWN = ROOT / 'decompiled/roundtrip-candidates/input-controls-v8'
EVIDENCE = OWN / 'evidence'


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def sha(path):
    h = hashlib.sha256()
    with open(path, 'rb') as f:
        for block in iter(lambda: f.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()


def write_json(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')


def pin(paths, role='before-substantive-read'):
    ledger = EVIDENCE / 'input-observations.json'
    data = json.loads(ledger.read_text(encoding='utf-8-sig')) if ledger.exists() else []
    existing = {r['resolvedPath'].casefold(): r for r in data}
    added = []
    for supplied in paths:
        p = pathlib.Path(supplied)
        if not p.is_absolute():
            p = ROOT / p
        if not p.exists():
            raise FileNotFoundError(p)
        files = sorted(p.rglob('*')) if p.is_dir() else [p]
        for f in files:
            if not f.is_file():
                continue
            resolved = str(f.resolve())
            digest = sha(f)
            key = resolved.casefold()
            if key in existing:
                if existing[key]['sha256'] != digest:
                    raise RuntimeError('Protected input changed: ' + resolved)
                continue
            row = {'suppliedPath': str(f), 'resolvedPath': resolved,
                   'sha256': digest, 'size': f.stat().st_size,
                   'observedAtUtc': now(), 'role': role}
            data.append(row)
            existing[key] = row
            added.append(resolved)
    write_json(ledger, data)
    return {'newPins': len(added), 'totalPins': len(data)}


def main():
    parser = argparse.ArgumentParser()
    sub = parser.add_subparsers(dest='command', required=True)
    p = sub.add_parser('pin')
    p.add_argument('--role', default='before-substantive-read')
    p.add_argument('paths', nargs='+')
    args = parser.parse_args()
    if args.command == 'pin':
        print(json.dumps(pin(args.paths, args.role)))


if __name__ == '__main__':
    main()
