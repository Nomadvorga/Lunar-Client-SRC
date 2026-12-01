"""Task 11: bounded offline source experiments; never loads target classes."""
import datetime
import difflib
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
EXTRA = PREFIX + 'RRHICHRIRRRCORIIIOICHIOIROCCRO'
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
        for key in ('classes', 'accepted_classes', 'accepted', 'entries', 'rows'):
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

def prepare():
    from class_headers import header
    existing = ROOT / 'decompiled/roundtrip-candidates/lifecycle-settings-v10/compiler-supplier-audit.json'
    audit = json.loads(pin(existing, 'prior genuine dependency supplier manifest'))
    selected = {x + '.class' for x in TARGETS}
    suppliers = {}
    with zipfile.ZipFile(ORIGINAL) as jar:
        for row in audit['suppliers']:
            entry = row['entry']
            if entry in selected or any(entry.startswith(t + '$') for t in TARGETS):
                continue
            if row['container'] == 'lunar-original.jar':
                data = jar.read(entry)
                container = ORIGINAL
            else:
                donor = ROOT / row['classpath_archive']
                pin(donor, 'prior genuine Lombok supplier archive')
                with zipfile.ZipFile(donor) as archive:
                    data = archive.read(entry)
                container = donor
            assert sha(data) == row['sha256']
            suppliers[entry] = (data, container)
        witness_owners = json.loads((OWN / 'inspection.json').read_text())['javap_owners']
        for owner in witness_owners:
            info = header(jar.read(owner + '.class'))
            for ref in info['abi_refs'] + info['direct_refs']:
                entry = ref + '.class'
                if entry in jar.namelist() and entry not in selected and not any(entry.startswith(t + '$') for t in TARGETS):
                    suppliers[entry] = (jar.read(entry), ORIGINAL)
        view = OWN / 'dependencies/genuine-declarations.zip'
        view.parent.mkdir(exist_ok=True)
        assert not view.exists()
        with zipfile.ZipFile(view, 'w', zipfile.ZIP_DEFLATED) as archive:
            for entry, (data, _) in sorted(suppliers.items()):
                archive.writestr(entry, data)
        with zipfile.ZipFile(view) as archive:
            assert set(archive.namelist()) == set(suppliers)
            for entry, (data, _) in suppliers.items():
                assert archive.read(entry) == data
    dump(OWN / 'dependency-inputs.json', dict(classpath=[label(view)], selected_overlap=sorted(set(suppliers) & selected),
         count=len(suppliers), entries=[dict(entry=n, bytes=len(d), sha256=sha(d), container=label(c))
                                      for n, (d, c) in sorted(suppliers.items())],
         scope='Genuine compile-time declaration slice, not runtime closure or recovery gains'))
    repairs = []
    context = 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    for owner in TARGETS:
        raw = (OWN / 'sources/raw' / (owner + '.java')).read_bytes()
        text = raw.decode('utf-8')
        text = text.replace('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIO',
                            'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(' + context + ' cIO')
        reason = ['Fully qualified renderer-context parameter; exact original descriptor and renderer constructor witnessed by javap.']
        if owner == TARGETS[0]:
            text = text.replace('<T extends Enum<T>>', '<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR>')
            reason.append('Restored original class Signature intersection bound, witnessed in original-javap-0 stdout lines 4 and 648.')
        dest = OWN / 'sources/h1' / (owner + '.java')
        dest.parent.mkdir(parents=True, exist_ok=True)
        assert not dest.exists()
        dest.write_bytes(text.encode('utf-8'))
        repairs.append(dict(owner=owner, raw_sha256=sha(raw), input_sha256=sha(dest.read_bytes()), reasons=reason,
                            diff=''.join(difflib.unified_diff(raw.decode().splitlines(True), text.splitlines(True), fromfile='raw', tofile='h1'))))
    dump(OWN / 'source-repairs-h1.json', repairs)

def compile_trial(trial, indices):
    out = BUILD / trial / 'classes'
    out.mkdir(parents=True, exist_ok=False)
    sources = [OWN / 'sources' / trial / ((TARGETS + [EXTRA])[i] + '.java') for i in indices]
    view = OWN / ('dependencies/genuine-declarations-h2.zip' if trial == 'h2' else 'dependencies/genuine-declarations.zip')
    for path in sources + [view, OWN / 'tools/RecoveredClassVerifier.java', ORIGINAL]:
        pin(path, 'trial input before compilation/oracle')
    compiler = [JDK17 / 'javac.exe', '-J-Xmx512m', '--release', '17', '-g:none', '-proc:none', '-implicit:none',
                '-encoding', 'UTF-8', '-verbose', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', view,
                '-d', out, *sources]
    result = run(trial + '-compile', compiler)
    emitted = sorted(out.rglob('*.class'))
    inventory = [dict(entry=p.relative_to(out).as_posix(), sha256=sha(p.read_bytes()), bytes=p.stat().st_size) for p in emitted]
    dump(OWN / 'trials' / (trial + '-emitted.json'), dict(compiler_exit=result.returncode, sources=[label(p) for p in sources], emitted=inventory))
    with zipfile.ZipFile(OWN / 'trials' / (trial + '-emitted.zip'), 'w', zipfile.ZIP_DEFLATED) as archive:
        for path in emitted:
            archive.writestr(path.relative_to(out).as_posix(), path.read_bytes())
    if emitted:
        oracle = run(trial + '-strict', [JDK / 'java.exe', '-Xmx512m', OWN / 'tools/RecoveredClassVerifier.java',
                     '--original', ORIGINAL, '--recompiled', out, '--output', OWN / 'trials' / (trial + '-strict.json')])
        print(oracle.stdout.decode(errors='replace')[:1500])
    print(result.stderr.decode(errors='replace')[-6500:])

def extra():
    from class_headers import header
    baseline = json.loads((ROOT / 'decompiled/roundtrip-candidates/verified-source-bundle-v10/accepted-classes.json').read_text())
    admitted = entries(baseline)
    for number in range(1, 17):
        obj = json.loads((ROOT / f'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{number:03}.json').read_text())
        admitted.update(entries(json.loads((ROOT / obj['contribution']['path']).read_text())))
    assert len(admitted) == 663 and EXTRA + '.class' not in admitted
    raw = copy(RAW / (EXTRA + '.java'), OWN / 'sources/raw' / (EXTRA + '.java'), 'concrete string-list raw source')
    context = 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    text = raw.decode('utf-8').replace('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIO',
                                     'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(' + context + ' cIO')
    dest = OWN / 'sources/h2' / (EXTRA + '.java')
    dest.parent.mkdir(parents=True, exist_ok=True)
    assert not dest.exists()
    dest.write_bytes(text.encode('utf-8'))
    dump(OWN / 'source-repairs-h2.json', dict(owner=EXTRA, raw_sha256=sha(raw), input_sha256=sha(dest.read_bytes()),
         reason='Renderer-context qualification only, verified against original method descriptor and row constructor.',
         diff=''.join(difflib.unified_diff(raw.decode().splitlines(True), text.splitlines(True), fromfile='raw', tofile='h2'))))
    renderer = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
    generic_interface = 'com/moonsworth/lunar/client/COOCOOOHIOOOOCHRIRIRORHOHIOCHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    for i, owner in enumerate([EXTRA, renderer, generic_interface], 6):
        result = run('original-javap-' + str(i), [JDK / 'javap.exe', '-classpath', ORIGINAL, '-p', '-s', '-c', '-v', owner.replace('/', '.')])
        assert result.returncode == 0
    with zipfile.ZipFile(ORIGINAL) as jar:
        closure = sorted(n for n in jar.namelist() if n == EXTRA + '.class' or n.startswith(EXTRA + '$') and n.endswith('.class'))
        with zipfile.ZipFile(OWN / 'original-extra-selected.zip', 'w', zipfile.ZIP_DEFLATED) as archive:
            for entry in closure:
                archive.writestr(entry, jar.read(entry))
        dump(OWN / 'extra-owner-closure.json', dict(owner=EXTRA, admitted=False, admission_count_checked=663,
             original_entries=[dict(entry=n, sha256=sha(jar.read(n))) for n in closure], header=header(jar.read(EXTRA + '.class'))))
        old = OWN / 'dependencies/genuine-declarations.zip'
        pin(old, 'H1 dependency archive reused without mutation')
        with zipfile.ZipFile(old) as archive:
            suppliers = {n:archive.read(n) for n in archive.namelist() if n not in closure}
        added = []
        for owner in (EXTRA, renderer):
            info = header(jar.read(owner + '.class'))
            for ref in info['abi_refs'] + info['direct_refs']:
                entry = ref + '.class'
                if entry in jar.namelist() and entry not in closure:
                    data = jar.read(entry)
                    if entry not in suppliers:
                        added.append(dict(entry=entry, sha256=sha(data), container=label(ORIGINAL)))
                    suppliers[entry] = data
        view = OWN / 'dependencies/genuine-declarations-h2.zip'
        with zipfile.ZipFile(view, 'w', zipfile.ZIP_DEFLATED) as archive:
            for entry, data in sorted(suppliers.items()):
                archive.writestr(entry, data)
        with zipfile.ZipFile(view) as archive:
            assert set(archive.namelist()) == set(suppliers)
            assert not set(closure) & set(suppliers)
            assert all(archive.read(n) == b for n, b in suppliers.items())
        dump(OWN / 'dependency-inputs-h2.json', dict(base=label(old), count=len(suppliers), added=added,
             selected_overlap=[], entries=[dict(entry=n, sha256=sha(d), bytes=len(d)) for n, d in sorted(suppliers.items())]))

if __name__ == '__main__':
    if sys.argv[1] == 'inspect':
        inspect()
    elif sys.argv[1] == 'prepare':
        prepare()
    elif sys.argv[1] == 'compile':
        compile_trial(sys.argv[2], [int(x) for x in sys.argv[3:]])
    elif sys.argv[1] == 'extra':
        extra()
    else:
        raise ValueError(sys.argv[1])
