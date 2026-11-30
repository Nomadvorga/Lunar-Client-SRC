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

def checked_zip(path, payloads):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists(): raise RuntimeError('Refuse archive overwrite: ' + str(path))
    with zipfile.ZipFile(path, 'w', zipfile.ZIP_DEFLATED) as z:
        for name, data in sorted(payloads.items()):
            zi = zipfile.ZipInfo(name, (2026,11,30,0,0,0))
            zi.compress_type = zipfile.ZIP_DEFLATED
            z.writestr(zi, data)
    with zipfile.ZipFile(path) as z:
        assert set(z.namelist()) == set(payloads)
        for name,data in payloads.items(): assert z.read(name) == data
    return dict(path=str(path.relative_to(ROOT)), sha256=sha(path.read_bytes()), bytes=path.stat().st_size,
                readback='all exact payload bytes verified', entries=[dict(entry=n, sha256=sha(d), bytes=len(d)) for n,d in sorted(payloads.items())])

def prepare():
    if (OWN / 'evidence/preparation.json').exists(): raise RuntimeError('Refuse preparation replay')
    pin(OWN / 'workflow.py', 'prepare driver version', 'before-execution')
    pin(sys.executable, 'Python executable', 'before-execution')
    pin(Path(sys.executable).parent / 'python314.dll', 'Python runtime implementation', 'before-execution')
    environment = []
    for relative in ('release','bin/javac.exe','bin/java.exe','bin/javap.exe','bin/jli.dll','jre/bin/java.dll',
                     'jre/bin/verify.dll','jre/bin/zip.dll','jre/bin/jvm.dll','jre/bin/server/jvm.dll',
                     'lib/tools.jar','jre/lib/rt.jar','jre/lib/charsets.jar','jre/lib/resources.jar',
                     'jre/lib/jce.jar','jre/lib/jsse.jar','jre/lib/jvm.cfg'):
        p = pin(JDK8 / relative, 'JDK8 disassembler/compiler-version context', 'before-execution')
        environment.append(dict(path=str(p), available=p.is_file()))
    for p in sorted((JDK8 / 'jre/lib/ext').glob('*.jar')):
        pin(p, 'JDK8 default extension archive', 'before-execution')
    oracle = pin(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', 'frozen oracle source; not executed')
    oracle_data = oracle.read_bytes()
    assert sha(oracle_data) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    oracle_lines = oracle_data.decode('utf-8').splitlines()
    oracle_witness = [dict(line=i, text=line) for i,line in enumerate(oracle_lines,1)
                      if 'resolved-class-structure-v1' in line or 'unsupported ' in line and 'attribute' in line]
    write(OWN / 'evidence/frozen-oracle-witness.json', dict(sha256=sha(oracle_data), lines=oracle_witness, executed=False, modified=False))
    rawroot = ROOT / 'decompiled/render-complete/raw'
    owners = [x['owner'] for x in json.loads((OWN / 'evidence/original-screen.json').read_text('utf-8'))]
    owners += ['com/lunarclient/apollo/ApolloConfig','com/lunarclient/apollo/option/ConfigOptions','com/lunarclient/apollo/option/config/CommonSerializers']
    sources = {}
    for owner in owners:
        p = pin(rawroot / (owner + '.java'), 'raw screened source')
        sources[owner + '.java'] = p.read_bytes()
    source_archive = checked_zip(OWN / 'evidence/raw-screened-sources.zip', sources)
    archive = ROOT / 'lunar-original.jar'
    original_payloads = {}
    dependency_rows = []
    with zipfile.ZipFile(archive) as z:
        names = z.namelist()
        for owner in owners:
            entries = [n for n in names if n == owner+'.class' or n.startswith(owner+'$') and n.endswith('.class')]
            for name in entries:
                assert names.count(name) == 1
                original_payloads[name] = z.read(name)
            if owner not in [x['owner'] for x in json.loads((OWN / 'evidence/original-screen.json').read_text('utf-8'))]:
                dependency_rows.append(dict(owner=owner, originalClosure=[dict(entry=n, metadata=classinfo(original_payloads[n])) for n in entries]))
        missing = 'org/spongepowered/configurate/CommentedConfigurationNode.class'
        mr = [n for n in names if n.startswith('META-INF/versions/') and n.endswith('/' + missing)]
        frontier = dict(requiredEntry=missing, requiredBy=[
            dict(owner='com/lunarclient/apollo/ApolloConfig', method='node', descriptor='()Lorg/spongepowered/configurate/CommentedConfigurationNode;'),
            dict(owner='com/lunarclient/apollo/option/ConfigOptions', method='loadOptions', descriptor='(Lcom/lunarclient/apollo/option/Options;Lorg/spongepowered/configurate/CommentedConfigurationNode;Ljava/util/Collection;)V'),
            dict(owner='com/lunarclient/apollo/option/ConfigOptions', method='saveOptions', descriptor='(Lcom/lunarclient/apollo/option/Options;Lorg/spongepowered/configurate/CommentedConfigurationNode;Ljava/util/Collection;)V')],
            originalEntryCount=names.count(missing), originalMultiReleaseAliases=mr,
            proposedCompilerClasspath=[], declarationView=None,
            boundary='No complete genuine declaration supplier established. No target javac invocation or partial donor view is authorized by these facts.')
        assert frontier['originalEntryCount'] == 0 and not mr
    original_archive = checked_zip(OWN / 'evidence/static-original-closures.zip', original_payloads)
    write(OWN / 'evidence/dependency-frontier.json', dict(frontier=frontier, originalDependencyMetadata=dependency_rows,
          localSearches=[dict(root=p, glob='**/*configurate*.jar', result=r, timing='Earlier direct glob tool observation; UTC was not separately captured') for p,r in [
              ('D:/projects/Lunar-client-crack/fabric-mod','no matches'),
              ('C:/Users/PC/.gradle/caches','no matches'),
              ('C:/Users/PC/.m2/repository','search path does not exist; tool.execution error'),
              ('C:/Users/PC/.lunarclient','no matches'),
              ('C:/Users/PC/AppData/Roaming/PrismLauncher/libraries','no matches'),
              ('C:/Users/PC/AppData/Roaming/.minecraft/libraries','no matches')]],
          limitation='Bounded name searches only. Does not exclude differently named or shaded archives, unpacked classes, or other unsearched local paths. No fabricated declaration, entire donor jar, or selected target implementation was supplied.'))
    commands = []
    commands.append(invoke('javac-version', JDK8 / 'bin/javac.exe', ['-version'], OWN / 'evidence/environment'))
    commands.append(invoke('java-version', JDK8 / 'bin/java.exe', ['-version'], OWN / 'evidence/environment'))
    commands.append(invoke('original-javap', JDK8 / 'bin/javap.exe', ['-classpath', str(archive), '-p', '-c', '-s', '-verbose',
        'com.lunarclient.apollo.ApolloManager','com.lunarclient.apollo.ApolloConfig','com.lunarclient.apollo.option.ConfigOptions'], OWN / 'evidence/inspection'))
    assert all(c['exit'] == 0 for c in commands)
    source_path = OWN / 'sources/com/lunarclient/apollo/ApolloManager.java'
    source_path.parent.mkdir(parents=True, exist_ok=True)
    source_path.write_bytes(sources['com/lunarclient/apollo/ApolloManager.java'])
    write(OWN / 'evidence/preparation.json', dict(atUtc=now(), sourceArchive=source_archive, originalArchive=original_archive,
          environment=environment, childInvocationCount=len(commands), targetCompilerInvocations=0,
          preparedRawSource=dict(path=str(source_path.relative_to(ROOT)), sha256=sha(source_path.read_bytes())),
          status='UNCOMPILED_DEPENDENCY_FRONTIER'))
    print(json.dumps(dict(status='UNCOMPILED_DEPENDENCY_FRONTIER', rawSources=len(sources), originalEntries=len(original_payloads),
          childInvocations=len(commands), numericExits=[c['exit'] for c in commands], missingDeclaration=frontier['requiredEntry']), indent=2))

if __name__ == '__main__':
    action = sys.argv[1]
    try:
        if action == 'screen': screen()
        elif action == 'prior-screen': prior_screen()
        elif action == 'prepare': prepare()
        else: raise ValueError('unknown action: ' + action)
    except BaseException:
        failure = OWN / 'evidence' / ('wrapper-failure-' + action + '-' + dt.datetime.now().strftime('%Y%m%dT%H%M%S%f') + '.json')
        write(failure, dict(action=action, atUtc=now(), argv=sys.argv, traceback=traceback.format_exc(), exit=1))
        raise
