"""Owned, bounded HUD editor recovery evidence driver; never loads target code."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import subprocess
import sys
from datetime import datetime, timezone

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/hud-editor-v9'
PINS = OWN / 'protected-pins.jsonl'

def now():
    return datetime.now(timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def pin(path, role='input', timing='before-first-substantive-read'):
    p = Path(path)
    if not p.is_absolute():
        p = ROOT / p
    row = {'observedUtc': now(), 'path': str(p.resolve()), 'role': role, 'timing': timing}
    if p.is_file():
        data = p.read_bytes()
        row.update(sha256=sha(data), length=len(data))
    else:
        row['unavailable'] = True
    with PINS.open('a', encoding='utf-8', newline='\n') as f:
        f.write(json.dumps(row, sort_keys=True) + '\n')
    return row

def read(path, role='input'):
    row = pin(path, role)
    p = Path(row['path'])
    print('PIN', json.dumps(row))
    print(p.read_text(encoding='utf-8-sig'))

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('action', choices=['read', 'pin'])
    parser.add_argument('paths', nargs='+')
    args = parser.parse_args()
    for p in args.paths:
        if args.action == 'read':
            read(p)
        else:
            print(json.dumps(pin(p)))
