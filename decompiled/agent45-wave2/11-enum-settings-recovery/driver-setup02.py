"""Task 11: bounded offline source experiments; never loads target classes."""
import datetime
import hashlib
import json
import pathlib
import shutil
import subprocess
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/agent45-wave2/11-enum-settings-recovery'
PREFIX = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/'
TARGETS = [PREFIX + x for x in ('OHICCRROROHOORIOHHOIHIHHIRCOHC', 'HRRIHIOIRHRCOCIHRHIRIHRROCOOHI')]
JDK = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
JDK17 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
RAW = ROOT / 'decompiled/render-complete/raw'
ORIGINAL = ROOT / 'lunar-original.jar'

def sha(data):
    return hashlib.sha256(data).hexdigest()

def label(path):
    try:
        return pathlib.Path(path).resolve().relative_to(ROOT).as_posix()
    except ValueError:
        return str(path)

def dump(path, obj):
    path = pathlib.Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(obj, indent=2, ensure_ascii=True) + '\n', encoding='utf-8')

def pin(path, role):
    path = pathlib.Path(path)
    data = path.read_bytes()
    record = dict(path=label(path), role=role, bytes=len(data), sha256=sha(data),
                  observed_at=datetime.datetime.now(datetime.timezone.utc).isoformat())
    with (OWN / 'observations.jsonl').open('a', encoding='utf-8') as stream:
        stream.write(json.dumps(record) + '\n')
    return data

def copy(source, dest, role):
    data = pin(source, role)
    dest.parent.mkdir(parents=True, exist_ok=True)
    assert not dest.exists(), dest
    dest.write_bytes(data)
    assert dest.read_bytes() == data
    return data

def run(name, argv):
    logs = OWN / 'commands'
    logs.mkdir(exist_ok=True)
    receipt = logs / (name + '.json')
    assert not receipt.exists(), 'Never replay a completed command: ' + name
    for path in (argv[0],):
        pin(path, 'command executable before invocation')
    started = datetime.datetime.now(datetime.timezone.utc).isoformat()
    result = subprocess.run([str(x) for x in argv], cwd=ROOT, capture_output=True)
    (logs / (name + '.stdout.txt')).write_bytes(result.stdout)
    (logs / (name + '.stderr.txt')).write_bytes(result.stderr)
    dump(receipt, dict(argv=[str(x) for x in argv], cwd=str(ROOT), start=started,
                      end=datetime.datetime.now(datetime.timezone.utc).isoformat(), exit=result.returncode,
                      stdout_sha256=sha(result.stdout), stderr_sha256=sha(result.stderr)))
    print(name, 'exit', result.returncode)
    return result

def entries(obj):
    if isinstance(obj, dict):
        for key in ('classes', 'accepted_classes', 'accepted', 'entries'):
            rows = obj.get(key)
            if isinstance(rows, list) and all(isinstance(x, dict) and 'entry' in x for x in rows):
                return {x['entry'] for x in rows}
    raise ValueError('Unknown admission manifest schema')

def inspect():
    BUILD.mkdir(parents=True, exist_ok=True)
    (BUILD / 'empty-sourcepath').mkdir(exist_ok=True)
    for filename in ('README.md',):
        pin(ROOT / 'decompiled/agent45-wave2' / filename, 'mandatory instructions; first read preceded pin')
    pin(ROOT / 'fabric-mod/docs/deobfuscation/README.md', 'mandatory instructions; first read preceded pin')
    baseline = ROOT / 'decompiled/roundtrip-candidates/verified-source-bundle-v10/accepted-classes.json'
    admitted = entries(json.loads(pin(baseline, '598-class baseline manifest')))
    assert len(admitted) == 598
    admission_receipts = []
    for number in range(1, 17):
        path = ROOT / f'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{number:03}.json'
        obj = json.loads(pin(path, 'admission chain'))
        contribution = obj['contribution']
        manifest = ROOT / contribution['path']
        data = pin(manifest, 'admitted contribution manifest')
        assert sha(data) == contribution['sha256']
        added = entries(json.loads(data))
        new = added - admitted
        assert len(new) == contribution['new_union'], (number, len(new))
        admitted.update(added)
        assert len(admitted) == obj['current']['union']
        admission_receipts.append(dict(path=label(path), manifest=label(manifest), new=len(new)))
    assert len(admitted) == 663
    dump(OWN / 'admission-check.json', dict(baseline=598, current=663, chain=admission_receipts,
         selected_admitted_overlap=sorted(admitted & {x + '.class' for x in TARGETS}),
         already_admitted_enum_button=PREFIX + 'RCORHCHCCORHIOICHIHCOOHHHOOHHH.class'))
    assert not admitted & {x + '.class' for x in TARGETS}
    diagnostics = []
    for path in sorted((ROOT / 'decompiled/recovered-overlay-evidence').glob('group-*.json')):
        obj = json.loads(pin(path, 'existing syntax-repair diagnostics'))
        hits = [x for x in obj.get('files', []) if x.get('source') in {o + '.java' for o in TARGETS}]
        diagnostics.append(dict(path=label(path), selected_rows=hits))
    for scope in ('config-values-v8', 'config-values-v9', 'config-persistence-v11-retry', 'lifecycle-settings-v9', 'lifecycle-settings-v10'):
        source = ROOT / 'decompiled/roundtrip-candidates' / scope / 'RESULT.md'
        copy(source, OWN / 'prior-evidence' / (scope + '-RESULT.md'), 'prior config/settings candidate result')
    copy(ROOT / 'decompiled/roundtrip-candidates/lifecycle-settings-v10/source-repairs.json',
         OWN / 'prior-evidence/lifecycle-settings-v10-source-repairs.json', 'prior renderer-context repair')
    dump(OWN / 'prior-evidence/overlay-diagnostic-check.json', diagnostics)
    helper = ROOT / 'decompiled/roundtrip-candidates/lifecycle-settings-v10/class_headers.py'
    copy(helper, OWN / 'class_headers.py', 'inert class-header reader, unchanged')
    oracle = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
    copy(oracle, OWN / 'tools/RecoveredClassVerifier.java', 'unchanged strict oracle source')
    original_hash = sha(pin(ORIGINAL, 'original JAR before any javap or compile'))
    assert original_hash == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    from class_headers import header
    with zipfile.ZipFile(ORIGINAL) as jar, zipfile.ZipFile(OWN / 'original-selected.zip', 'w', zipfile.ZIP_DEFLATED) as selected:
        names = jar.namelist()
        closures = []
        for owner in TARGETS:
            closure = sorted(n for n in names if n == owner + '.class' or n.startswith(owner + '$') and n.endswith('.class'))
            assert closure
            for n in closure:
                selected.writestr(n, jar.read(n))
            closures.append(dict(owner=owner, original_entries=[dict(entry=n, sha256=sha(jar.read(n))) for n in closure],
                                 header=header(jar.read(owner + '.class'))))
            copy(RAW / (owner + '.java'), OWN / 'sources/raw' / (owner + '.java'), 'raw original-name CFR source')
        dump(OWN / 'owner-closures.json', closures)
    run('jdk21-java-version', [JDK / 'java.exe', '-version'])
    run('jdk17-javac-version', [JDK17 / 'javac.exe', '-version'])
    witnesses = TARGETS + [PREFIX + 'HHIICHROIRHHCIRCIIOCOOHICCRIOC', PREFIX + 'COCIOCRRHIIRIROIHICIROOIIHCHIR',
        'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/COCIOCRRHIIRIROIHICIROOIIHCHIR',
        'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CORCRIRHROCICICHRHCIRCIHRHCIIO']
    for i, owner in enumerate(witnesses):
        result = run('original-javap-' + str(i), [JDK / 'javap.exe', '-classpath', ORIGINAL, '-p', '-s', '-c', '-v', owner.replace('/', '.')])
        assert result.returncode == 0
    dump(OWN / 'inspection.json', dict(status='INSPECTED', original_sha256=original_hash, selected=TARGETS,
         javap_owners=witnesses, note='No target class loading/execution. Initial tool reads precede recorded pins.'))

if __name__ == '__main__':
    if sys.argv[1] == 'inspect':
        inspect()
    else:
        raise ValueError(sys.argv[1])
