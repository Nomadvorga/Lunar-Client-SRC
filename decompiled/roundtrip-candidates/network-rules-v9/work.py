"""Offline v9 network recovery: parse class bytes, compile sources, never load targets."""
import datetime, gzip, hashlib, json, os, pathlib, re, struct, subprocess, sys, time, zipfile

HERE = pathlib.Path(__file__).resolve().parent
ROOT = HERE.parents[2]
EV = HERE / 'evidence'
BUILD = ROOT / 'fabric-mod/build/network-rules-v9-work'
JDK = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA, JAVAC = JDK / 'bin/java.exe', JDK / 'bin/javac.exe'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
ORIGINAL = ROOT / 'lunar-original.jar'
NETWORK = 'com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
SOURCES = ROOT / 'decompiled/render-complete/readable'
RESERVATIONS = ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def digest(b): return hashlib.sha256(b).hexdigest()
def sha(p):
    with open(p, 'rb') as f: return hashlib.file_digest(f, 'sha256').hexdigest()
def rel(p):
    p = pathlib.Path(p).resolve()
    try: return p.relative_to(ROOT).as_posix()
    except ValueError: return p.as_posix()
def save(p, value):
    p = pathlib.Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')
def pin(paths, role='consumed input', category='before-consumption'):
    dest = EV / 'protected-before.json'
    rows = json.loads(dest.read_text(encoding='utf-8')) if dest.exists() else {}
    for p in paths:
        p = pathlib.Path(p).resolve(); key = str(p).casefold(); h = sha(p)
        if key in rows:
            assert rows[key]['sha256'] == h, str(p)
        else:
            rows[key] = dict(path=rel(p), resolvedPath=str(p), sha256=h, bytes=p.stat().st_size,
                             observedAtUtc=now(), role=role, category=category)
    save(dest, rows)
def run(label, argv, kind):
    dest = EV / 'commands' / (label + '.json')
    assert not dest.exists(), 'No replay: ' + label
    argv = [str(p) for p in argv]; pin([argv[0]], 'command executable')
    begin = now(); tick = time.monotonic()
    p = subprocess.run(argv, cwd=ROOT, capture_output=True)
    row = dict(label=label, kind=kind, argv=argv, expandedArgfiles=[], cwd=str(ROOT),
               startedAtUtc=begin, endedAtUtc=now(), elapsedSeconds=time.monotonic()-tick,
               exit=p.returncode, stdout=p.stdout.decode('utf-8','replace'),
               stderr=p.stderr.decode('utf-8','replace'), executableSha256=sha(argv[0]),
               wrapper=rel(__file__), wrapperSha256=sha(__file__), clientClassesExecuted=False)
    save(dest, row)
    print(json.dumps(dict(label=label, exit=p.returncode, stdout=row['stdout'][:1500], stderr=row['stderr'][:10000])), flush=True)
    return row
def archive(directory, label):
    dest = EV / 'archives' / (label + '.zip'); dest.parent.mkdir(parents=True, exist_ok=True)
    entries = []
    with zipfile.ZipFile(dest, 'x', zipfile.ZIP_DEFLATED) as z:
        for p in sorted(pathlib.Path(directory).rglob('*.class')):
            b = p.read_bytes(); name = p.relative_to(directory).as_posix()
            z.writestr(name, b); entries.append(dict(entry=name, sha256=digest(b), bytes=len(b)))
    with zipfile.ZipFile(dest) as z:
        assert z.testzip() is None
        assert [(n, digest(z.read(n))) for n in z.namelist()] == [(r['entry'],r['sha256']) for r in entries]
    receipt = dict(archive=rel(dest), sha256=sha(dest), entries=entries, completeReadbackEqual=True)
    save(EV / 'archives' / (label + '.json'), receipt)
    return receipt
def compare(label, classes):
    dest = EV / (label + '-full-report.json')
    command = run(label, [JAVA, TOOLS/'RecoveredClassVerifier.java', '--original', ORIGINAL,
                          '--recompiled', classes, '--output', dest], 'strict-oracle')
    if not dest.exists(): return dict(commandExit=command['exit'], reportMissing=True)
    raw = dest.read_bytes(); report = json.loads(raw); packed = gzip.compress(raw, mtime=0)
    gz = dest.with_suffix('.json.gz'); gz.write_bytes(packed)
    assert gzip.decompress(gz.read_bytes()) == raw
    save(EV/(label+'-compression.json'), dict(expandedSha256=digest(raw), expandedBytes=len(raw),
         archive=rel(gz), archiveSha256=sha(gz), archiveBytes=len(packed), completeReadbackEqual=True))
    dest.unlink()
    save(EV/(label+'-selected.json'), {k:v for k,v in report.items() if k != 'originalOnlyClasses'})
    print('STRICT', label, json.dumps(report.get('summary',{})), flush=True)
    return report
def metadata(b):
    assert b[:4] == b'\xca\xfe\xba\xbe'
    pos=8
    def u1():
        nonlocal pos
        v=b[pos];pos+=1;return v
    def u2():
        nonlocal pos
        v=struct.unpack_from('>H',b,pos)[0];pos+=2;return v
    def u4():
        nonlocal pos
        v=struct.unpack_from('>I',b,pos)[0];pos+=4;return v
    cp=[None]*u2(); i=1
    while i<len(cp):
        tag=u1()
        if tag==1:
            n=u2(); cp[i]=(tag,b[pos:pos+n].decode('utf-8','replace'));pos+=n
        elif tag in (3,4): cp[i]=(tag,b[pos:pos+4].hex());pos+=4
        elif tag in (5,6): cp[i]=(tag,b[pos:pos+8].hex());pos+=8;i+=1
        elif tag in (7,8,16,19,20): cp[i]=(tag,u2())
        elif tag in (9,10,11,12,17,18): cp[i]=(tag,u2(),u2())
        elif tag==15: cp[i]=(tag,u1(),u2())
        else: raise ValueError(tag)
        i+=1
    def utf(i):return cp[i][1]
    def cls(i):return utf(cp[i][1]) if i else None
    access=u2(); owner=cls(u2()); parent=cls(u2()); interfaces=[cls(u2()) for _ in range(u2())]
    def attrs():
        nonlocal pos
        result=[]
        for _ in range(u2()):
            name=utf(u2());n=u4();data=b[pos:pos+n];pos+=n
            result.append((name,data))
        return result
    abi_references=set([owner,parent]+interfaces)-{None}
    def types(text):
        return set(re.findall(r'L([^;<:]+)',text))
    def attribute_refs(at):
        for name,data in at:
            if name=='Signature':abi_references.update(types(utf(struct.unpack('>H',data)[0])))
            elif name=='Exceptions':
                count=struct.unpack_from('>H',data)[0]
                abi_references.update(cls(struct.unpack_from('>H',data,2+j*2)[0]) for j in range(count))
    fields=[];methods=[]
    for target in (fields, methods):
        for _ in range(u2()):
            a=u2();n=utf(u2());d=utf(u2());at=attrs()
            abi_references.update(types(d));attribute_refs(at)
            target.append(dict(access=a,name=n,descriptor=d,attributeNames=[x[0] for x in at]))
    at=attrs(); assert pos==len(b)
    attribute_refs(at)
    return dict(owner=owner,major=struct.unpack_from('>H',b,6)[0],minor=struct.unpack_from('>H',b,4)[0],
                access=access,parent=parent,interfaces=interfaces,fields=fields,methods=methods,
                sourceFile=next((utf(struct.unpack('>H',x[1])[0]) for x in at if x[0]=='SourceFile'),None),
                attributeNames=[x[0] for x in at],abiReferences=sorted(abi_references),
                classReferences=sorted({cls(i) for i,x in enumerate(cp) if x and x[0]==7}))

def discover():
    pin([sys.executable, __file__, ORIGINAL, RESERVATIONS, JAVA, JAVAC, JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release',
         TOOLS/'RecoveredClassVerifier.java'], 'frozen inputs and installed toolchain')
    assert sha(ORIGINAL)=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS/'RecoveredClassVerifier.java')=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    reservations=json.loads(RESERVATIONS.read_text())
    reserved=set(reservations['reserved_owners'])
    prior=ROOT/'decompiled/roundtrip-candidates/network-rules-v8/evidence/source-unit-closures.json'
    pin([prior], 'seven v8 source units explicitly excluded')
    reserved.update(e[:-6] for row in json.loads(prior.read_text()) for e in row['originalClosure'])
    rows=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist(); assert len(names)==len(set(names))
        for n in names:
            if not n.startswith(NETWORK) or not n.endswith('.class') or '$' in n:continue
            if n[:-6] in reserved:continue
            source=SOURCES/(n[:-6]+'.java')
            if not source.is_file():continue
            pin([source], 'novel network source discovery')
            b=z.read(n);text=source.read_text(encoding='utf-8')
            closure=[s for s in names if s==n or s.startswith(n[:-6]+'$') and s.endswith('.class')]
            rows.append(dict(entry=n,source=rel(source),sourceSha256=sha(source),originalSha256=digest(b),
                             lines=len(text.splitlines()),originalClosure=closure,
                             imports=re.findall(r'^import .*;',text,re.M),metadata=metadata(b)))
    save(EV/'discovery.json',rows)
    for r in sorted(rows,key=lambda r:r['lines']):
        print(r['lines'],r['entry'], ' '.join(r['imports']))
    save(EV/'discovery-context.json',dict(observedAtUtc=now(),reservedOwners=len(reserved),novelNetworkOwners=len(rows),
         policy='resolved-class-structure-v1',confirmedUnion=453,wholeClientReadiness='UNKNOWN',
         reservationCheck='All reserved owners plus all seven v8 units excluded; no active peer read.'))

if __name__=='__main__':
    if sys.argv[1]=='discover': discover()
