"""Owned cycle-eight offline network evidence. Never executes client classes."""
import datetime, gzip, hashlib, importlib.util, json, pathlib, subprocess, sys, time, zipfile

HERE = pathlib.Path(__file__).resolve().parent
ROOT = HERE.parents[2]
EV = HERE / 'evidence'
JDK = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA = JDK / 'bin/java.exe'
JAVAC = JDK / 'bin/javac.exe'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
ORIGINAL = ROOT / 'lunar-original.jar'
BASE = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
SOURCE_ROOT = ROOT / 'decompiled/render-complete/readable'
LOMBOK = ROOT / 'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/lombok-1.18.30.jar'

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(p):
    with open(p, 'rb') as f: return hashlib.file_digest(f, 'sha256').hexdigest()
def digest(b): return hashlib.sha256(b).hexdigest()
def rel(p):
    p = pathlib.Path(p).resolve()
    try: return p.relative_to(ROOT).as_posix()
    except ValueError: return p.as_posix()
def save(p, value):
    p = pathlib.Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
def pin(paths, role='consumed input', category='before-consumption'):
    dest = EV / 'protected-before.json'
    rows = json.loads(dest.read_text()) if dest.exists() else {}
    for p in paths:
        p = pathlib.Path(p).resolve(); key = rel(p); h = sha(p)
        if key in rows: assert rows[key]['sha256'] == h, key
        else: rows[key] = dict(path=key, resolvedPath=str(p), sha256=h, bytes=p.stat().st_size,
                              observedAtUtc=now(), role=role, category=category)
    save(dest, rows)
def run(label, argv):
    dest = EV / 'commands' / (label + '.json')
    assert not dest.exists(), 'No replay: ' + label
    argv = [str(p) for p in argv]; pin([argv[0]], 'command executable')
    begin = now(); tick = time.monotonic()
    p = subprocess.run(argv, cwd=ROOT, capture_output=True)
    row = dict(argv=argv, cwd=str(ROOT), startedAtUtc=begin, endedAtUtc=now(),
               elapsedSeconds=time.monotonic()-tick, exit=p.returncode,
               stdout=p.stdout.decode('utf-8','replace'), stderr=p.stderr.decode('utf-8','replace'),
               executableSha256=sha(argv[0]), wrapperSha256=sha(__file__), clientClassesExecuted=False)
    save(dest, row)
    print(json.dumps(dict(label=label, exit=p.returncode, stdout=row['stdout'][:1000], stderr=row['stderr'][:12000])), flush=True)
    return row
def archive(directory, label):
    dest = EV / 'archives' / (label + '.zip'); dest.parent.mkdir(parents=True, exist_ok=True)
    entries = []
    with zipfile.ZipFile(dest, 'x', zipfile.ZIP_DEFLATED) as z:
        for p in sorted(pathlib.Path(directory).rglob('*.class')):
            b = p.read_bytes(); name = p.relative_to(directory).as_posix()
            z.writestr(name, b); entries.append(dict(entry=name, sha256=digest(b), bytes=len(b)))
    with zipfile.ZipFile(dest) as z:
        assert [(n, digest(z.read(n))) for n in z.namelist()] == [(r['entry'],r['sha256']) for r in entries]
    receipt = dict(archive=rel(dest), sha256=sha(dest), entries=entries, completeReadbackEqual=True)
    save(EV / 'archives' / (label + '.json'), receipt)
    return receipt
def compare(label, classes):
    dest = EV / (label + '-full-report.json')
    command = run(label, [JAVA, TOOLS/'RecoveredClassVerifier.java', '--original', ORIGINAL,
                          '--recompiled', classes, '--output', dest])
    if not dest.exists(): return dict(commandExit=command['exit'], reportMissing=True)
    raw = dest.read_bytes(); report = json.loads(raw); packed = gzip.compress(raw, mtime=0)
    assert gzip.decompress(packed) == raw
    gz = dest.with_suffix('.json.gz'); gz.write_bytes(packed)
    save(EV/(label+'-compression.json'), dict(expandedSha256=digest(raw), expandedBytes=len(raw),
         archive=rel(gz), archiveSha256=digest(packed), archiveBytes=len(packed), completeReadbackEqual=True))
    dest.unlink()
    view = {k:v for k,v in report.items() if k != 'originalOnlyClasses'}
    save(EV/(label+'-selected.json'), view)
    print('STRICT', label, json.dumps(report.get('summary',{})), flush=True)
    return report
def parser():
    path = ROOT/'decompiled/roundtrip-candidates/module-behavior-v5/audit.py'
    pin([path], 'inert class-file parser')
    spec=importlib.util.spec_from_file_location('network_v8_inert_reader',path)
    mod=importlib.util.module_from_spec(spec); spec.loader.exec_module(mod); return mod

def discover():
    pin([sys.executable,JAVA,JAVAC,JDK/'bin/javap.exe',JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release',
         TOOLS/'RecoveredClassVerifier.java',ORIGINAL,BASE,LOMBOK], 'toolchain or frozen input')
    assert sha(ORIGINAL)=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS/'RecoveredClassVerifier.java')=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    base=json.loads(BASE.read_text()); print('BASE',base['summary'])
    excluded={r['entry'] for r in base['classes']}; assert len(excluded)==449
    needles=[b'java/net/Proxy',b'java/net/HttpURLConnection',b'java/net/http/HttpRequest',
             b'org/apache/http/',b'okhttp3/',b'javax/net/ssl/',b'java/net/InetSocketAddress',
             b'java/net/URLConnection',b'io/netty/handler/proxy/',b'java/net/SocketAddress']
    rows=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist(); assert len(names)==len(set(names))
        for n in names:
            if not n.endswith('.class') or '$' in n or n in excluded or not n.startswith('com/moonsworth/lunar/'): continue
            b=z.read(n); hits=[x.decode() for x in needles if x in b]
            if not hits: continue
            source=SOURCE_ROOT/(n[:-6]+'.java')
            if not source.exists(): continue
            pin([source], 'network discovery source before reading')
            text=source.read_text(encoding='utf-8'); closure=[s for s in names if s==n or s.startswith(n[:-6]+'$') and s.endswith('.class')]
            rows.append(dict(entry=n, originalSha256=digest(b), source=rel(source), sourceSha256=sha(source),
                             lines=len(text.splitlines()), hits=hits, originalClosure=closure,
                             baselineIntersection=sorted(set(closure)&excluded),
                             declarations=[s.strip() for s in text.splitlines() if s.startswith(('public ','final ','abstract '))][:8]))
    save(EV/'discovery.json',rows)
    for r in sorted(rows,key=lambda r:r['lines']): print(r['lines'],r['entry'],','.join(r['hits']))
    save(EV/'setup.json',dict(assignmentDate='2026-11-30',observedClockUtc=now(),
         timestampNote='Machine UTC dates are retained verbatim; assignment date is 2026-11-30.',
         frozenOrdinary=251,frozenAdapted=198,frozenUnion=449,oraclePolicy='resolved-class-structure-v1',
         originalDuplicateEntries=0,discoveryCount=len(rows),clientClassesExecuted=False))

if __name__=='__main__':
    if sys.argv[1]=='discover': discover()
