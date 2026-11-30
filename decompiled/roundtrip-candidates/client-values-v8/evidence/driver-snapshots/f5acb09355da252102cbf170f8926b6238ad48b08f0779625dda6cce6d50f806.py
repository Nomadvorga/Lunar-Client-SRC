"""Owned offline evidence driver. Never imports or executes target classes."""
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/client-values-v8'
EV = OWN / 'evidence'
RAW = ROOT / 'decompiled/render-complete/raw/com/moonsworth/lunar/client/util'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
ORIGINAL = ROOT / 'lunar-original.jar'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
PREFIX = 'com/moonsworth/lunar/client/util/'
NAMES = ['CCHCCRIHHCROOCROOIHHOOORCOOHIO', 'HHOROIOROHOCRHCRCCCHORRCIORIRI',
         'OCOCOCCRHCHOHCCHOROCHRHOIIIIRR', 'CCOICHHORHHIHOCCROHHOHORCOOCII',
         'RCRCIRCCHIIHOCCRRICHICCCRHRHIH']

def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def filehash(path):
    h = hashlib.sha256()
    with Path(path).open('rb') as f:
        for block in iter(lambda: f.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()

def rel(path):
    p = Path(path).resolve()
    try:
        return p.relative_to(ROOT).as_posix()
    except ValueError:
        return p.as_posix()

def put(path, value):
    p = Path(path)
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2, ensure_ascii=True) + '\n', encoding='utf-8')

def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8-sig'))

def pin(path, role='before-substantive-read-or-use'):
    p = Path(path).resolve()
    dest = EV / 'consumed-inputs-before.json'
    rows = load(dest) if dest.exists() else []
    key = str(p).casefold()
    old = next((r for r in rows if r['resolvedPath'].casefold() == key), None)
    digest = filehash(p)
    if old:
        if old['sha256'] != digest:
            raise RuntimeError('Protected input changed: ' + str(p))
        return old
    row = {'path': rel(p), 'resolvedPath': str(p), 'sha256': digest,
           'bytes': p.stat().st_size, 'observedAtUtc': now(), 'role': role}
    rows.append(row)
    put(dest, rows)
    return row

def read_pinned(path):
    pin(path)
    return Path(path).read_text(encoding='utf-8-sig')

def invoke(label, exe, args, directory=EV / 'processes'):
    directory.mkdir(parents=True, exist_ok=True)
    receipt = directory / (label + '.invocation.json')
    if receipt.exists():
        raise RuntimeError('No invocation replay: ' + str(receipt))
    pin(exe, 'before-process-execution')
    driver = Path(__file__)
    driver_sha = filehash(driver)
    snap = EV / 'driver-snapshots' / (driver_sha + '.py')
    snap.parent.mkdir(parents=True, exist_ok=True)
    if not snap.exists():
        shutil.copyfile(driver, snap)
    start = now()
    result = subprocess.run([str(exe), *map(str, args)], cwd=ROOT,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    end = now()
    stdout = directory / (label + '.stdout.log')
    stderr = directory / (label + '.stderr.log')
    stdout.write_bytes(result.stdout)
    stderr.write_bytes(result.stderr)
    put(receipt, {'label': label, 'executable': str(exe), 'argv': list(map(str,args)),
                  'windowsCommandLine': subprocess.list2cmdline([str(exe), *map(str,args)]),
                  'cwd': str(ROOT), 'startedAtUtc': start, 'endedAtUtc': end,
                  'exitCode': result.returncode, 'stdout': rel(stdout),
                  'stdoutSha256': filehash(stdout), 'stderr': rel(stderr),
                  'stderrSha256': filehash(stderr), 'executableSha256': filehash(exe),
                  'driverSnapshot': rel(snap), 'driverSha256': driver_sha})
    return result

def checked_zip(path, entries):
    """Preserve exact bytes of every supplied entry; read back all entries."""
    path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists():
        raise RuntimeError('No archive overwrite: ' + str(path))
    names = [n for n, b in entries]
    if len(names) != len(set(names)) or len(names) != len(set(n.casefold() for n in names)):
        raise RuntimeError('Duplicate archive entries')
    rows = []
    with zipfile.ZipFile(path, 'w', zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for name, data in sorted(entries):
            if name.startswith('/') or '\\' in name or '..' in name.split('/'):
                raise RuntimeError('Unsafe entry')
            z.writestr(name, data)
            rows.append({'entry': name, 'sha256': sha(data), 'bytes': len(data)})
    with zipfile.ZipFile(path) as z:
        assert z.testzip() is None
        assert sorted(z.namelist()) == sorted(names)
        for row in rows:
            assert sha(z.read(row['entry'])) == row['sha256']
    result = {'path': rel(path), 'sha256': filehash(path), 'bytes': path.stat().st_size,
              'entries': rows, 'fullReadback': True}
    put(path.with_suffix(path.suffix + '.json'), result)
    return result

def scan():
    for p in [sys.executable, ORIGINAL, ORACLE, JDK / 'release', JDK / 'lib/modules',
              JDK / 'lib/jrt-fs.jar', JDK / 'lib/jvm.cfg', JDK / 'bin/server/jvm.dll',
              JDK / 'bin/java.exe', JDK / 'bin/javac.exe', JDK / 'bin/javap.exe']:
        pin(p)
    assert filehash(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert filehash(ORACLE) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    baseline_path = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
    facts_path = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6/native-disposition-and-failure-facts.json'
    baseline = json.loads(read_pinned(baseline_path))
    facts = json.loads(read_pinned(facts_path))
    holders = []
    def find(value):
        nonlocal holders
        if isinstance(value, dict):
            if isinstance(value.get('historical92_entries'), list):
                holders = value['historical92_entries']
            for v in value.values():
                find(v)
        elif isinstance(value, list):
            for v in value:
                find(v)
    find(facts)
    assert len(baseline['classes']) == 449 and len(set(holders)) == 92
    accepted = {c['entry'] for c in baseline['classes']}
    assert len(accepted) == 449
    exclusions = accepted | set(holders)
    put(EV / 'frozen-exclusions.json', {'frozenHead': 'f6236bd3d781cfab851946397d3eccfc41320677',
        'baseline': rel(baseline_path), 'baselineSha256': filehash(baseline_path),
        'ordinary': 251, 'adaptedExcludingOrdinary': 198, 'union': 449,
        'ordinaryAndAdapted': sorted(accepted), 'historical92': sorted(holders),
        'historicalSource': rel(facts_path), 'historicalSourceSha256': filehash(facts_path)})
    inventory = []
    with zipfile.ZipFile(ORIGINAL) as z:
        assert len(z.namelist()) == len(set(z.namelist()))
        names = z.namelist()
        for p in sorted(RAW.glob('*.java')):
            text = read_pinned(p)
            entry = PREFIX + p.stem + '.class'
            stem = entry[:-6]
            closure = sorted(n for n in names if n == entry or n.startswith(stem + '$') and n.endswith('.class'))
            row = {'source': rel(p), 'sha256': filehash(p), 'chars': len(text), 'entry': entry,
                   'closure': closure, 'overlap': sorted(set(closure) & exclusions), 'text': text}
            inventory.append(row)
    put(EV / 'raw-utility-inventory.json', inventory)
    fresh = [r for r in inventory if r['closure'] and not r['overlap']]
    brief = []
    for r in fresh:
        text = r['text']
        lines = [s.strip() for s in text.splitlines() if s.strip().startswith(('import ', 'public class ', 'public interface ', 'public abstract ', 'public final ', 'extends ', 'implements ', 'public enum ', 'public static class '))]
        brief.append({'name': Path(r['source']).stem, 'chars': r['chars'], 'classes': len(r['closure']), 'declarations': lines})
    put(EV / 'fresh-candidate-brief.json', brief)
    print(json.dumps({'rawUnits': len(inventory), 'freshUnits': len(fresh), 'brief': rel(EV / 'fresh-candidate-brief.json')}, indent=2))

def select():
    if (OWN / 'selection.json').exists():
        raise RuntimeError('Selection already recorded')
    inventory = load(EV / 'raw-utility-inventory.json')
    excluded = load(EV / 'frozen-exclusions.json')
    exclusion_set = set(excluded['ordinaryAndAdapted'] + excluded['historical92'])
    prior_dirs = [p for p in (ROOT / 'decompiled/roundtrip-candidates').iterdir()
                  if p.is_dir() and not p.name.endswith('-v8') and p.name != 'cycle-v8-coordination']
    collisions = []
    for base in prior_dirs:
        if 'verified-source-bundle' in base.name:
            continue
        for p in base.rglob('*.java'):
            if '/payload/' in p.as_posix() or '/proof-workspace/' in p.as_posix():
                continue
            if p.stem in NAMES and p.as_posix().endswith('/com/moonsworth/lunar/client/util/' + p.name):
                collisions.append(pin(p, 'before-prior-source-collision-inspection'))
    put(EV / 'prior-source-collisions.json', {'collisions': collisions, 'scope': 'Only sealed pre-v8 directories, no active peer traversal'})
    selection = []
    with zipfile.ZipFile(ORIGINAL) as z:
        for name in NAMES:
            raw = next(r for r in inventory if Path(r['source']).stem == name)
            assert not raw['overlap'] and not (set(raw['closure']) & exclusion_set)
            classes = []
            for entry in raw['closure']:
                data = z.read(entry)
                label = entry.rsplit('/',1)[-1][:-6]
                r = invoke(label, JDK / 'bin/javap.exe', ['-v','-p','-c','-classpath', ORIGINAL, entry[:-6].replace('/','.')], EV / 'original-disassembly')
                assert r.returncode == 0
                text = r.stdout.decode('utf-8',errors='replace')
                unsupported = [a for a in ['RuntimeVisibleTypeAnnotations:', 'RuntimeInvisibleTypeAnnotations:', '\nRecord:'] if a in text]
                classes.append({'entry': entry, 'sha256': sha(data), 'bytes': len(data),
                                'major': int.from_bytes(data[6:8], 'big'), 'unsupported': unsupported,
                                'disassembly': rel(EV / 'original-disassembly' / (label + '.stdout.log'))})
            selection.append({'source': raw['source'], 'sourceSha256': raw['sha256'],
                              'entry': raw['entry'], 'closure': classes})
    put(OWN / 'selection.json', {'frozenBaseline': 449, 'historicalHoldersExcluded': 92,
        'sources': selection, 'closureCount': sum(len(s['closure']) for s in selection),
        'overlap': [], 'priorSourceCollisions': len(collisions), 'targetCompilerBudget': 3,
        'optionalRegisteredPassingSubsetBudget': 1,
        'scope': 'General queue/map collections, exception consumer, regex string constants, tri-state value container. No specialized callback owners selected.'})
    for s in selection:
        print(json.dumps({'source': s['source'], 'classes': len(s['closure']), 'unsupported': [c for c in s['closure'] if c['unsupported']]}))
    invoke('java-version', JDK / 'bin/java.exe', ['-version'])
    invoke('javac-version', JDK / 'bin/javac.exe', ['-version'])
    print('prior collisions: ' + str(len(collisions)))

if __name__ == '__main__':
    {'scan': scan, 'select': select}[sys.argv[1]]()
