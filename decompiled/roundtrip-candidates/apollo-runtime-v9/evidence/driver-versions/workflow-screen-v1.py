"""Assignment 3/15: bounded static recovery evidence. Never imports target code."""
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import struct
import subprocess
import sys
import traceback
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
PINS = OWN / 'protected-before.json'
JDK8 = Path('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot')
JDK21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')

def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def write(path, value):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=True) + '\n', encoding='utf-8')

def pin(path, role, timing='before-substantive-read'):
    path = Path(path).resolve()
    records = json.loads(PINS.read_text('utf-8')) if PINS.exists() else []
    key = str(path).casefold()
    if not any(r['resolvedPath'].casefold() == key for r in records):
        record = dict(resolvedPath=str(path), role=role, observedAtUtc=now(), timing=timing)
        if path.is_file():
            data = path.read_bytes()
            record.update(sha256=sha(data), bytes=len(data), lastWriteUtc=dt.datetime.fromtimestamp(path.stat().st_mtime, dt.timezone.utc).isoformat())
        else:
            record['availability'] = 'unavailable'
        records.append(record)
        write(PINS, records)
    return path

class Reader:
    def __init__(self, data):
        self.data = data
        self.pos = 0
    def take(self, n):
        out = self.data[self.pos:self.pos+n]
        if len(out) != n:
            raise ValueError('truncated classfile')
        self.pos += n
        return out
    def u1(self): return self.take(1)[0]
    def u2(self): return struct.unpack('>H', self.take(2))[0]
    def u4(self): return struct.unpack('>I', self.take(4))[0]

def classinfo(data):
    r = Reader(data)
    if r.u4() != 0xcafebabe:
        raise ValueError('wrong class magic')
    minor, major, count = r.u2(), r.u2(), r.u2()
    cp = [None] * count
    i = 1
    while i < count:
        tag = r.u1()
        if tag == 1:
            cp[i] = ('Utf8', r.take(r.u2()).decode('utf-8', errors='replace'))
        elif tag in (7,8,16,19,20): cp[i] = (tag, r.u2())
        elif tag in (3,4): cp[i] = (tag, r.take(4).hex())
        elif tag in (5,6):
            cp[i] = (tag, r.take(8).hex())
            i += 1
        elif tag in (9,10,11,12,17,18): cp[i] = (tag, r.u2(), r.u2())
        elif tag == 15: cp[i] = (tag, r.u1(), r.u2())
        else: raise ValueError(f'unknown CP tag {tag}')
        i += 1
    def utf(idx): return cp[idx][1]
    def cls(idx): return utf(cp[idx][1]) if idx else None
    flags, this, parent = r.u2(), r.u2(), r.u2()
    interfaces = [cls(r.u2()) for _ in range(r.u2())]
    attrs = []
    def attributes(reader, location):
        answer = []
        for _ in range(reader.u2()):
            name = utf(reader.u2())
            payload = reader.take(reader.u4())
            attrs.append(dict(location=location, name=name, bytes=len(payload), sha256=sha(payload)))
            answer.append(dict(name=name, sha256=sha(payload)))
            if name == 'Code':
                code = Reader(payload)
                code.take(4)
                code.take(code.u4())
                code.take(8 * code.u2())
                attributes(code, location + '/Code')
                if code.pos != len(payload): raise ValueError('Code trailing bytes')
        return answer
    members = []
    for kind in ('field', 'method'):
        for _ in range(r.u2()):
            access, name, desc = r.u2(), utf(r.u2()), utf(r.u2())
            ma = attributes(r, kind + ':' + name + desc)
            members.append(dict(kind=kind, flags=access, name=name, descriptor=desc, attributes=ma))
    attributes(r, 'class')
    if r.pos != len(data): raise ValueError('class trailing bytes')
    return dict(name=cls(this), parent=cls(parent), interfaces=interfaces, major=major, minor=minor, flags=flags,
                sha256=sha(data), bytes=len(data), attributes=attrs, members=members,
                unsupported=[a for a in attrs if a['name'] in ('RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','Record')])

def invoke(label, executable, args, directory):
    directory = Path(directory)
    directory.mkdir(parents=True, exist_ok=True)
    receipt = directory / (label + '.invocation.json')
    if receipt.exists(): raise RuntimeError('Refuse replay: ' + str(receipt))
    executable = pin(executable, 'child executable', 'before-execution')
    command = [str(executable), *map(str, args)]
    record = dict(label=label, executable=str(executable), executableSha256=sha(executable.read_bytes()), argv=command[1:], cwd=str(ROOT), startedAtUtc=now())
    proc = subprocess.run(command, cwd=ROOT, stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=False)
    record.update(finishedAtUtc=now(), exit=proc.returncode)
    for stream, data in (('stdout',proc.stdout),('stderr',proc.stderr)):
        output = directory / (label + '.' + stream + '.log')
        output.write_bytes(data)
        record[stream] = dict(path=str(output.relative_to(ROOT)), sha256=sha(data), bytes=len(data))
    write(receipt, record)
    return record

def screen():
    archive = pin(ROOT / 'lunar-original.jar', 'original archive')
    reservation = pin(ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json', 'reservations', 'late-first-read-pin')
    reserved = json.loads(reservation.read_text('utf-8-sig'))
    names = ['Apollo','ApolloManager','world/ApolloWorldManagerImpl','player/ApolloPlayerManagerImpl','player/ApolloPlayerManager',
             'recipients/ForwardingRecipients','stats/ApolloStatsManager','version/ApolloVersionManager','command/AbstractApolloCommand']
    result = []
    with zipfile.ZipFile(archive) as z:
        entries = z.namelist()
        for suffix in names:
            owner = 'com/lunarclient/apollo/' + suffix
            selected = [n for n in entries if n == owner + '.class' or n.startswith(owner + '$') and n.endswith('.class')]
            if any(entries.count(n) != 1 for n in selected): raise ValueError('ambiguous original entry')
            if any(n.startswith('META-INF/versions/') and n.endswith('/' + owner + '.class') for n in entries): raise ValueError('MR target ambiguity')
            result.append(dict(owner=owner, reservedOwner=owner in reserved['reserved_owners'],
                               classes=[dict(entry=n, reservedEntry=n in reserved['reserved_entries'], metadata=classinfo(z.read(n))) for n in selected]))
    write(OWN / 'evidence/original-screen.json', result)
    print(json.dumps([dict(owner=x['owner'], reserved=x['reservedOwner'], classes=len(x['classes']), unsupported=[dict(entry=c['entry'], attributes=[a['name'] for a in c['metadata']['unsupported']]) for c in x['classes'] if c['metadata']['unsupported']]) for x in result], indent=2))

def prior_screen():
    docroot = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip'
    files = sorted(p for p in docroot.iterdir() if p.is_file() and p.name.startswith('apollo') and not ('v9' in p.name))
    names = ('ApolloWorldManagerImpl','ForwardingRecipients','ApolloPlayerManager','ApolloManager','AbstractApolloCommand')
    rows = []
    for p in files:
        pin(p, 'sealed historical Apollo novelty screen')
        text = p.read_text('utf-8-sig')
        matches = [dict(line=i, text=line) for i,line in enumerate(text.splitlines(),1) if any(n in line for n in names)]
        if matches: rows.append(dict(path=str(p.relative_to(ROOT)), matches=matches))
    write(OWN / 'evidence/historical-novelty-screen.json', dict(files=[str(p.relative_to(ROOT)) for p in files], matchedRows=rows))
    print(json.dumps(rows, indent=2))

if __name__ == '__main__':
    action = sys.argv[1]
    try:
        if action == 'screen': screen()
        elif action == 'prior-screen': prior_screen()
        else: raise ValueError('unknown action: ' + action)
    except BaseException:
        failure = OWN / 'evidence' / ('wrapper-failure-' + action + '-' + dt.datetime.now().strftime('%Y%m%dT%H%M%S%f') + '.json')
        write(failure, dict(action=action, atUtc=now(), argv=sys.argv, traceback=traceback.format_exc(), exit=1))
        raise
