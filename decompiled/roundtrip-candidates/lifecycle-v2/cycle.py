"""Bounded lifecycle original-name probes; never loads target classes."""
from pathlib import Path
import hashlib
import difflib
import json
import shutil
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v2'
EVIDENCE = OWN / 'evidence'
RAW = ROOT / 'decompiled/render-complete/raw'
SOURCES = OWN / 'sources'
PKG = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
SUB = PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
JDK17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
JDK21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
DEPS = [
    'lunar-original.jar',
    'fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar',
    'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar',
    'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar',
]

def rel(path):
    return Path(path).resolve().relative_to(ROOT).as_posix()

def digest(path):
    return hashlib.sha256(Path(path).read_bytes()).hexdigest()

def save(path, obj):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(obj, indent=2) + '\n', encoding='utf-8')

def run(command, log):
    command = list(map(str, command))
    p = subprocess.run(command, cwd=ROOT, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=240)
    log.parent.mkdir(parents=True, exist_ok=True)
    log.write_bytes(p.stdout)
    return {'command': command, 'exit_code': p.returncode, 'log': rel(log)}

def copy_source(name, previous=False):
    dst = SOURCES / name
    src = ROOT / 'decompiled/roundtrip-candidates/lifecycle/sources' / name if previous else RAW / name
    if not dst.exists():
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(src, dst)

def manifest(label, names, hidden=(), deps=DEPS):
    obj = dict(schema='original-roundtrip-batch-v1', id=label, release=17,
               sourceRoot=rel(SOURCES), sources=names, classpath=deps)
    if hidden:
        obj['hiddenClasspathClasses'] = list(hidden)
    path = OWN / 'manifests' / (label + '.json')
    save(path, obj)
    return path

def prepare():
    BUILD.mkdir(parents=True, exist_ok=True)
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    runner = BUILD / 'runner-classes'
    if not runner.exists():
        runner.mkdir()
        result = run([JDK21 / 'javac.exe', '-J-Xmx768m', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
                      '-d', runner, ROOT / 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'], BUILD / 'runner-compile.log')
        result['compiler_sha256'] = digest(JDK21 / 'javac.exe')
        result['runner_source_sha256'] = digest(ROOT / 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java')
        save(EVIDENCE / 'runner-build.json', result)
        if result['exit_code']:
            raise RuntimeError(result)

def probe(label, path):
    out = BUILD / label
    if out.exists():
        raise RuntimeError('Refusing to reuse output: ' + str(out))
    execution = run([JDK21 / 'java.exe', '-Xmx768m', '-cp', BUILD / 'runner-classes',
                     'OriginalRoundtrip', '--workspace-root', ROOT, '--manifest', path,
                     '--output', out, '--javac', JDK17 / 'javac.exe', '--timeout-seconds', '180'],
                    BUILD / (label + '-launcher.log'))
    execution['java_launcher_sha256'] = digest(JDK21 / 'java.exe')
    report = json.loads((out / 'report.json').read_text(encoding='utf-8'))
    execution['report'] = report
    for log in ('compile.log', 'javac-version.log', 'compiler-worker-build.log', 'class-equivalence.log', 'verifier-compile.log'):
        if (out / log).exists():
            execution[log] = (out / log).read_text(encoding='utf-8', errors='replace')
    for args in ('compiler.args', 'compiler-worker.args'):
        if (out / args).exists():
            value = (out / args).read_text(encoding='utf-8')
            execution[args] = value.split('\0') if '\0' in value else value
    if (out / 'class-equivalence.json').exists():
        strict = json.loads((out / 'class-equivalence.json').read_text(encoding='utf-8'))
        strict.pop('original_only', None)
        execution['strict'] = strict
    save(EVIDENCE / (label + '.json'), execution)
    print(label, report['status'], {k: report[k] for k in ('compile_exit', 'selected', 'matched', 'mismatched', 'unresolved') if k in report})
    if 'compile.log' in execution and report.get('compile_exit'):
        text = execution['compile.log']
        print('\n'.join([line for line in text.splitlines() if ': error:' in line][:8] + text.splitlines()[-4:]))
    return execution

def collision_evidence(hidden):
    records = []
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        entries = jar.namelist()
        for name in hidden:
            entry = name.replace('.', '/') + '.class'
            children = [x for x in entries if x.startswith(name.replace('.', '/') + '/') and x.endswith('.class')]
            if not children:
                raise RuntimeError('Not an actual package/class collision: ' + name)
            records.append(dict(binary_name=name, entry=entry, sha256=hashlib.sha256(jar.read(entry)).hexdigest(),
                                package_class_count=len(children), package_witness=children[0],
                                package_witness_sha256=hashlib.sha256(jar.read(children[0])).hexdigest()))
    save(EVIDENCE / 'collision-hashes.json', {'original_jar_sha256': digest(ROOT / 'lunar-original.jar'), 'collisions': records})

def initial():
    prepare()
    full = [PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java', SUB + '/OHICCRROROHOORIOHHOIHIHHIRCOHC.java', PKG + '/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java']
    for name in full:
        copy_source(name, True)
    # Persist old real diagnostics, explicitly labelled inherited rather than rerun.
    for name in ('original-only-blocked-batch-result.json', 'blocked-batch-result.json', 'subscription-before-errors.json'):
        source = ROOT / 'decompiled/roundtrip-candidates/lifecycle/evidence' / name
        save(EVIDENCE / ('inherited-' + name), {'inherited_from': rel(source), 'sha256': digest(source),
                                              'data': json.loads(source.read_text(encoding='utf-8-sig'))})
    probe('full-three-dependencies', manifest('lifecycle-v2-full-three', full))
    support = [PKG + '/' + n + '.java' for n in ('COIRICIRIIORIRCORHOHICHOHHHRHO', 'CRHICOOOCRHRIIHHOHHCRHICHIHROC', 'ROHRORIOICHORHHHCRCIIRRHCCCOIR', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')]
    support += [SUB + '/' + n + '.java' for n in ('COOCOOOHIOOOOCHRIRIRORHOHIOCHR', 'RHRIIIOICIOOICOHOIHHIIRORHORIR', 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH')]
    for name in support:
        copy_source(name)
    hidden = [SUB.replace('/', '.')]
    collision_evidence(hidden)
    probe('support-seven-baseline', manifest('lifecycle-v2-support-seven', support))
    probe('support-seven-collision', manifest('lifecycle-v2-support-seven-filtered', support, hidden))

def focused():
    prepare()
    support_manifest = json.loads((OWN / 'manifests/lifecycle-v2-support-seven.json').read_text())
    hidden = [SUB.replace('/', '.'), 'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC']
    contract_hidden = ['com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
    collision_evidence(hidden + contract_hidden)
    probe('support-seven-two-collisions', manifest('lifecycle-v2-support-seven-two-collisions', support_manifest['sources'], hidden))
    contract = [PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java']
    probe('contract-original-only', manifest('lifecycle-v2-contract-baseline', contract, deps=['lunar-original.jar']))
    probe('contract-collision', manifest('lifecycle-v2-contract-filtered', contract, contract_hidden, deps=['lunar-original.jar']))

def extend():
    prepare()
    names = [PKG + '/' + n + '.java' for n in ('COIRICIRIIORIRCORHOHICHOHHHRHO', 'CRHICOOOCRHRIIHHOHHCRHICHIHROC', 'ROHRORIOICHORHHHCRCIIRRHCCCOIR', 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', 'COCIOCRRHIIRIROIHICIROOIIHCHIR')]
    names += [SUB + '/' + n + '.java' for n in ('COOCOOOHIOOOOCHRIRIRORHOHIOCHR', 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH', 'OOOIOHCCCRHHIIRHHIORRIOIRORICO', 'COIRICIRIIORIRCORHOHICHOHHHRHO', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')]
    for name in names:
        copy_source(name)
    hidden = [SUB.replace('/', '.'), 'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC']
    probe('support-ten', manifest('lifecycle-v2-support-ten', names, hidden))
    controller = PKG + '/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java'
    copy_source(controller)
    probe('controller-independent', manifest('lifecycle-v2-controller', [controller]))
    scope = SUB + '/OHICCRROROHOORIOHHOIHIHHIRCOHC.java'
    probe('scope-independent', manifest('lifecycle-v2-scope', [scope]))
    # javap is a parser/disassembler, not target execution. Keep full dumps in fresh build only.
    records = []
    for label, name in [('contract', PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'), ('scope', scope[:-5]),
                        ('controller', controller[:-5]), ('panel-helper', SUB + '/RHRIIIOICIOOICOHOIHHIIRORHORIR')]:
        result = run([JDK17 / 'javap.exe', '-classpath', ROOT / 'lunar-original.jar', '-v', '-p', '-c', name.replace('/', '.')], BUILD / 'disassembly' / (label + '.txt'))
        records.append(result)
    save(EVIDENCE / 'disassembly-commands.json', records)

def isolate():
    prepare()
    names = [PKG + '/' + n + '.java' for n in ('COIRICIRIIORIRCORHOHICHOHHHRHO', 'CRHICOOOCRHRIIHHOHHCRHICHIHROC', 'ROHRORIOICHORHHHCRCIIRRHCCCOIR', 'COCIOCRRHIIRIROIHICIROOIIHCHIR')]
    names += [SUB + '/' + n + '.java' for n in ('COOCOOOHIOOOOCHRIRIRORHOHIOCHR', 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH', 'OOOIOHCCCRHHIIRHHIORRIOIRORICO')]
    hidden = [SUB.replace('/', '.'), 'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC']
    probe('support-isolated-seven', manifest('lifecycle-v2-support-isolated-seven', names, hidden))
    source = SOURCES / SUB / 'OHICCRROROHOORIOHHOIHIHHIRCOHC.java'
    snap = OWN / 'snapshots/scope-before.java.txt'
    if not snap.exists():
        snap.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(source, snap)
    all_hidden = hidden + ['com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
                           'com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
                           'com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        all_hidden = [x for x in all_hidden if x.replace('.', '/') + '.class' in jar.namelist()]
    collision_evidence(all_hidden)
    event_hidden = [x for x in all_hidden if '.OOOIOHCCCRHHIIRHHIORRIOIRORICO.' in x]
    manifest('lifecycle-v2-scope-repaired', [SUB + '/OHICCRROROHOORIOHHOIHIHHIRCOHC.java'], event_hidden)

def finish():
    prepare()
    probe('scope-repaired-no-filter', OWN / 'manifests/lifecycle-v2-scope.json')
    probe('full-three-repaired', OWN / 'manifests/lifecycle-v2-full-three.json')
    final_manifest = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v2.json'
    result = probe('selected-six', final_manifest)
    if result['report']['status'] != 'STRUCTURAL_MATCH':
        raise RuntimeError('Final selected proof failed')
    versions = {}
    for label, binary in [('java21', JDK21 / 'java.exe'), ('javac17', JDK17 / 'javac.exe')]:
        info = run([binary, '-version'], BUILD / (label + '-version.txt'))
        info['sha256'] = digest(binary)
        info['version'] = (BUILD / (label + '-version.txt')).read_text()
        versions[label] = info
    save(EVIDENCE / 'toolchains.json', versions)
    inventory = []
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        entries = jar.namelist()
        for file in sorted(SOURCES.rglob('*.java')):
            name = file.relative_to(SOURCES).as_posix()
            raw = RAW / name
            previous = ROOT / 'decompiled/roundtrip-candidates/lifecycle/sources' / name
            record = dict(source=rel(file), sha256=digest(file), raw_source=rel(raw), raw_sha256=digest(raw),
                          source_identical_to_raw=file.read_bytes() == raw.read_bytes())
            if previous.exists():
                record['previous_source'] = rel(previous)
                record['previous_sha256'] = digest(previous)
                record['diff_from_previous'] = ''.join(difflib.unified_diff(previous.read_text().splitlines(True), file.read_text().splitlines(True), fromfile=rel(previous), tofile=rel(file)))
                # Freeze the complete original blocked batch, without overwriting previous work.
                if name in json.loads((OWN / 'manifests/lifecycle-v2-full-three.json').read_text())['sources']:
                    snap = OWN / 'baselines/full-three/sources' / name
                    snap.parent.mkdir(parents=True, exist_ok=True)
                    if not snap.exists():
                        shutil.copyfile(previous, snap)
                    record['previous_snapshot'] = rel(snap)
            stem = name[:-5]
            original_entries = [x for x in entries if x == stem + '.class' or (x.startswith(stem + '$') and x.endswith('.class'))]
            record['original_classes'] = [{'entry': x, 'sha256': hashlib.sha256(jar.read(x)).hexdigest(),
                                            'major_version': int.from_bytes(jar.read(x)[6:8], 'big')} for x in original_entries]
            inventory.append(record)
    save(EVIDENCE / 'source-inventory.json', inventory)
    deps = [{'path': x, 'sha256': digest(ROOT / x)} for x in DEPS]
    tools = ['fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java', 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']
    save(EVIDENCE / 'input-hashes.json', {'dependencies': deps, 'tools': [{'path': x, 'sha256': digest(ROOT / x)} for x in tools]})
    summary = []
    for path in sorted(EVIDENCE.glob('*.json')):
        obj = json.loads(path.read_text())
        if not isinstance(obj, dict) or 'report' not in obj:
            continue
        report = obj['report']
        record = {k: report[k] for k in ('status', 'compile_exit', 'verification_exit', 'selected', 'matched', 'mismatched', 'unresolved', 'original_missing') if k in report}
        record.update(probe=path.stem, evidence=rel(path), generated_class_entries=report['generated_class_entries'])
        diagnostics = obj.get('compile.log', '')
        record['diagnostic_error_lines'] = [x for x in diagnostics.splitlines() if ': error:' in x or x.startswith('error:') or __import__('re').match(r'^\d+ errors?$', x)]
        if report['generated_class_entries']:
            strict_entries = sorted(x['entry'] for x in obj['strict']['results'])
            if strict_entries != sorted(report['generated_class_entries']):
                raise RuntimeError('Not every emitted class was verified: ' + path.stem)
            record['every_emitted_class_verified'] = True
            record['generated_nested_or_synthetic_named_entries'] = [x for x in report['generated_class_entries'] if '$' in x]
        summary.append(record)
    save(EVIDENCE / 'probe-summary.json', summary)
    bytecode = (BUILD / 'disassembly/scope.txt').read_text().splitlines()
    chunks = [(403, 410), (518, 566), (1028, 1097), (1113, 1148), (1286, 1326), (1370, 1410), (1430, 1476), (1504, 1525)]
    save(EVIDENCE / 'scope-repair-bytecode.json', {'source': rel(BUILD / 'disassembly/scope.txt'),
          'sha256': digest(BUILD / 'disassembly/scope.txt'),
          'excerpts': [{'lines': [a, b], 'text': '\n'.join(bytecode[a-1:b])} for a,b in chunks]})
    selected_names = json.loads(final_manifest.read_text())['sources']
    save(EVIDENCE / 'selected-source-proof.json', {'all_six_sources_byte_identical_to_raw': all((SOURCES / x).read_bytes() == (RAW / x).read_bytes() for x in selected_names),
        'prior_enum_not_selected': PKG + '/COOCOOOHIOOOOCHRIRIRORHOHIOCHR.java' not in selected_names,
        'proof': result['strict'], 'source_records': [x for x in inventory if x['source'] in [rel(SOURCES / n) for n in selected_names]]})

if __name__ == '__main__':
    if len(sys.argv) == 1 or sys.argv[1] == 'initial':
        initial()
    elif sys.argv[1] == 'focused':
        focused()
    elif sys.argv[1] == 'extend':
        extend()
    elif sys.argv[1] == 'isolate':
        isolate()
    elif sys.argv[1] == 'finish':
        finish()
    elif sys.argv[1] == 'probe':
        prepare()
        probe(sys.argv[2], ROOT / sys.argv[3])
    else:
        raise SystemExit('initial | probe LABEL MANIFEST')
