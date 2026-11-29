"""Bounded, offline config-v5 measurements. Never loads target classes.

py -3 -B decompiled/roundtrip-candidates/config-v5/run.py ACTION
All external commands have immutable receipts; completed calls cannot replay.
"""
from pathlib import Path
import difflib
import hashlib
import json
import os
import shutil
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/config-v5'
OLD = ROOT / 'decompiled/roundtrip-candidates/config-v4'
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/config-v5-measurements'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
ORIGINAL = ROOT / 'lunar-original.jar'
ORIGINAL_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE_SHA = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
STORE = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
MP = 'com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
DISPATCH = MP + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
SELECTED = [STORE, DISPATCH]
EXPECTED = sorted([x + '.class' for x in SELECTED] + [DISPATCH + '$1.class'])
BASE = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
LIB = ROOT / 'fabric-mod/tools/production-smoke/libraries'
DEPS = [ORIGINAL, LIB / 'com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar',
        LIB / 'it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar',
        ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar']
ASMROOT = ROOT / 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies'
ASM = [ASMROOT / ('asm' + x + '-9.8.jar') for x in ['', '-tree', '-commons']]
ASM += [Path(os.environ['USERPROFILE']) / '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar']
USED_TOOLS = ['CompilationNamespaceView.java', 'RestoreSyntheticMethodNames.java',
              'PruneDeadFrameLocals.java', 'RecoveredClassVerifier.java',
              'OriginalRoundtrip.java', 'OriginalSourceCompiler.java']

def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as stream:
        for b in iter(lambda: stream.read(1 << 20), b''): h.update(b)
    return h.hexdigest()

def rel(p):
    p = Path(p).resolve()
    if p.is_relative_to(ROOT): return p.relative_to(ROOT).as_posix()
    return str(p).replace(str(Path(os.environ['USERPROFILE'])), '%USERPROFILE%').replace('\\', '/')

def safe(s):
    return str(s).replace(str(Path(os.environ['USERPROFILE'])), '%USERPROFILE%')

def write(p, text):
    p = Path(p)
    assert not p.exists(), f'Refusing overwrite: {p}'
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(text, encoding='utf-8', newline='\n')

def dump(p, data): write(p, json.dumps(data, ensure_ascii=False, indent=2) + '\n')

def readj(p): return json.loads(Path(p).read_text(encoding='utf-8'))

def hashes(paths):
    return [{'path': rel(p), 'sha256': sha(p), 'bytes': p.stat().st_size}
            for p in sorted(set(Path(x).resolve() for x in paths))]

def cmd(label, args, allowed=(0,)):
    receipt = EV / 'commands' / (label + '.json')
    log = EV / 'commands' / (label + '.log')
    assert not receipt.exists(), 'Completed command cannot replay: ' + label
    assert not log.exists(), 'Uncertain command must be inspected: ' + label
    log.parent.mkdir(parents=True, exist_ok=True)
    args = list(map(str, args))
    try:
        with log.open('xb') as out:
            result = subprocess.run(args, cwd=ROOT, stdout=out, stderr=subprocess.STDOUT, timeout=240)
        code = result.returncode
    except subprocess.TimeoutExpired:
        code = 'TIMEOUT'
    dump(receipt, {'command': [safe(x) for x in args], 'cwd': rel(ROOT), 'exit': code,
                   'log': rel(log), 'logSha256': sha(log)})
    print(label, code, flush=True)
    assert code in allowed, log.read_text(encoding='utf-8', errors='replace')
    return code

def cp(): return os.pathsep.join(map(str, [BUILD / 'tool-classes'] + ASM))

def compact_report(src, dst):
    report = readj(src)
    for key in ['original_only', 'original_only_entries']: report.pop(key, None)
    dump(dst, report)
    return report

def class_entries(classes): return sorted(p.relative_to(classes).as_posix() for p in classes.rglob('*.class'))

def strict(label, classes, original=ORIGINAL, expected=EXPECTED):
    output = BUILD / (label + '.json')
    code = cmd(label, [J21 / 'bin/java.exe', '-Xmx768m', '-cp', BUILD / 'tool-classes', 'RecoveredClassVerifier',
        '--original', original, '--recompiled', classes, '--output', output], (0, 1))
    result = compact_report(output, EV / (label + '.json'))
    entries = class_entries(classes)
    assert entries == expected == sorted(x['entry'] for x in result['results'])
    assert result['selected'] == len(expected) and not result['errors']
    return result

def archive(label, classes, expected=EXPECTED):
    files = sorted(classes.rglob('*.class'))
    size = 'three' if len(expected) == 3 else 'two'
    p = EV / 'class-bytes' / (label + '-all-' + size + '.zip')
    p.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(p, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for f in files: z.write(f, f.relative_to(classes).as_posix())
    dump(EV / 'class-bytes' / (label + '-inventory.json'), {'archive': rel(p), 'archiveSha256': sha(p),
        'selectedEntries': class_entries(classes), 'classes': hashes(files),
        'allAnonymousNestedSyntheticOutputsRetained': True})

def setup():
    assert not BUILD.exists()
    assert sha(ORIGINAL) == ORIGINAL_SHA
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == ORACLE_SHA
    for p in DEPS + ASM: assert p.is_file(), p
    BUILD.mkdir(parents=True)
    (BUILD / 'tmp').mkdir()
    protected = [TOOLS / x for x in USED_TOOLS] + DEPS + ASM
    protected += [p for p in OLD.rglob('*') if p.is_file()]
    protected += [ROOT / 'fabric-mod/docs/deobfuscation/roundtrip' / x for x in ['config-v4.md', 'config-v3.md']]
    protected += [BASE / 'cumulative-ledger.json', BASE / 'adapted-class-index.json']
    protected += [ROOT / 'decompiled/render-complete/raw' / (x + '.java') for x in SELECTED]
    for jdk in [J17, J21]:
        protected += [jdk / ('bin/' + x + '.exe') for x in ['java', 'javac', 'javap']]
        protected += [jdk / 'lib/modules', jdk / 'lib/src.zip', jdk / 'release']
    dump(EV / 'protected-before.json', hashes(protected))
    srcpath = 'jdk.compiler/com/sun/tools/javac/comp/LambdaToMethod.java'
    with zipfile.ZipFile(J17 / 'lib/src.zip') as z: compiler_source = z.read(srcpath)
    lines = compiler_source.decode('utf-8').splitlines()
    dump(EV / 'compiler-option-evidence.json', {'jdkSourceArchive': rel(J17 / 'lib/src.zip'),
        'archiveSha256': sha(J17 / 'lib/src.zip'), 'entry': srcpath,
        'entrySha256': hashlib.sha256(compiler_source).hexdigest(),
        'selectedLines': [{'line': i + 1, 'text': l} for i,l in enumerate(lines) if 118 <= i+1 <= 128 or 164 <= i+1 <= 178 or 389 <= i+1 <= 406],
        'option': '-XDdeduplicateLambdas=false', 'usedInTrials': ['trial-02', 'trial-03', 'final-subset'],
        'reason': 'Preserve separate lambda implementation methods for distinct call sites without changing source behavior, metadata stripping or generated instruction rewriting.'})
    historical = [OLD / 'evidence/commands/original-00-javap.log', OLD / 'evidence/commands/original-01-javap.log',
        OLD / 'evidence/final-uncapped-facts.json', OLD / 'evidence/residual-handoff.json']
    for p in historical:
        dest = EV / 'v4-carried-evidence' / p.name
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(p, dest)
        assert sha(p) == sha(dest)
    dump(EV / 'historical-no-replay-receipt.json', {'inputs': hashes(historical),
        'carriedByteIdentically': True, 'oldClassBytesCarried': False,
        'oldCompilerOracleAndFixtureCallsReplayed': False,
        'v4ResidualDifferences': {STORE: 21, DISPATCH: 26},
        'notSelectedOrCompiled': ['configuration manager', 'migration helper sources', 'annotation-blocked context']})
    changes_raw = []
    changes_v4 = []
    for owner in SELECTED:
        raw = (ROOT / 'decompiled/render-complete/raw' / (owner + '.java')).read_text(encoding='utf-8')
        before = (OLD / 'adapted/sources' / (owner + '.java')).read_text(encoding='utf-8')
        after = before
        if owner == STORE:
            a = '        LinkedHashSet linkedHashSet = new LinkedHashSet();'
            b = '        Set<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> linkedHashSet = new LinkedHashSet<>();'
            assert after.count(a) == 1
            after = after.replace(a, b).replace('recovery.configv4.', 'recovery.configv5.')
        else:
            a = '        if ((cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ROORORRCOCCHHROCCIRCIROICOOOII(--n)) == null) {'
            b = '        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ROORORRCOCCHHROCCIRCIROICOOOII(--n);\n        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC == null) {'
            assert after.count(a) == 1
            after = after.replace(a, b)
            a = '        ArrayList<String> arrayList = new ArrayList<String>();'
            b = '        List<String> arrayList = new ArrayList<String>();'
            assert after.count(a) == 1
            after = after.replace(a, b)
            a = '            if (!predicate.test(string2)) continue;\n            return string2;'
            b = '            if (predicate.test(string2)) {\n                return string2;\n            }'
            assert after.count(a) == 1
            after = after.replace(a, b)
        write(OWN / 'sources' / (owner + '.java'), after)
        changes_raw.append(''.join(difflib.unified_diff(raw.splitlines(True), after.splitlines(True), fromfile='original-raw/' + owner + '.java', tofile='config-v5/' + owner + '.java')))
        changes_v4.append(''.join(difflib.unified_diff(before.splitlines(True), after.splitlines(True), fromfile='config-v4-adapted/' + owner + '.java', tofile='config-v5/' + owner + '.java')))
    write(OWN / 'source-from-original.patch', ''.join(changes_raw))
    write(OWN / 'source-from-v4.patch', ''.join(changes_v4))
    oldns = readj(OLD / 'adapted/namespace.json')
    for alias in oldns['aliases']: alias['temporary'] = alias['temporary'].replace('configv4', 'configv5')
    dump(OWN / 'namespace.json', oldns)
    cmd('build-unchanged-tools', [J21 / 'bin/javac.exe', '-proc:none', '-implicit:none', '-encoding', 'UTF-8',
        '-cp', os.pathsep.join(map(str, ASM)), '-d', BUILD / 'tool-classes'] +
        [TOOLS / x for x in USED_TOOLS[:4]] + [OLD / 'ConfigV4Evidence.java'])
    cmd('build-namespace-view', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'CompilationNamespaceView',
        'build-view', '--config', OWN / 'namespace.json', '--input', ORIGINAL, '--output', BUILD / 'namespace-view',
        '--tool-source', TOOLS / 'CompilationNamespaceView.java'])
    for name in ['summary.json', 'config.json']:
        p = BUILD / 'namespace-view' / name
        if p.exists(): shutil.copyfile(p, EV / ('namespace-' + name))
    manifest = {'schema': 'original-roundtrip-batch-v1', 'id': 'config-v5-sequencing', 'release': 17,
        'sourceRoot': rel(OWN / 'sources'), 'sources': [o + '.java' for o in SELECTED],
        'classpath': [rel(BUILD / 'namespace-view/view.jar')] + [rel(p) for p in DEPS],
        'hiddenClasspathClasses': [x['original'].replace('/', '.') for x in oldns['aliases']]}
    dump(OWN / 'manifest-trial-01.json', manifest)
    dump(EV / 'source-provenance.json', {'sourceOwners': SELECTED, 'expectedCompleteEmittedSet': EXPECTED,
        'sources': hashes([OWN / 'sources' / (o + '.java') for o in SELECTED]),
        'rawOriginalSources': hashes([ROOT / 'decompiled/render-complete/raw' / (o + '.java') for o in SELECTED]),
        'inheritedV4Sources': hashes([OLD / 'adapted/sources' / (o + '.java') for o in SELECTED]),
        'sourceExperimentLimit': 3, 'separateFinalSubsetLimit': 1, 'targetClassesLoadedOrExecuted': False,
        'acceptedManagerAndMigrationHelpersExcluded': True,
        'anonymousClassRetainedAsUnavoidableDispatcherOutput': DISPATCH + '$1.class'})
    cmd('java21-version', [J21 / 'bin/java.exe', '-version'])
    cmd('javac17-version', [J17 / 'bin/javac.exe', '-version'])

def trial01():
    cmd('trial-01-sequencing-compile-coordinator', [J21 / 'bin/java.exe', '-Xmx768m', '-Djava.io.tmpdir=' + str(BUILD / 'tmp'),
        TOOLS / 'OriginalRoundtrip.java', '--workspace-root', ROOT, '--manifest', OWN / 'manifest-trial-01.json',
        '--output', BUILD / 'trial-01/coordinator', '--javac', J17 / 'bin/javac.exe', '--timeout-seconds', '180'], (0, 1))
    report = compact_report(BUILD / 'trial-01/coordinator/report.json', EV / 'trial-01-compiler-report.json')
    assert report['compile_exit'] == 0 and report['generated_class_entries'] == EXPECTED
    compact_report(BUILD / 'trial-01/coordinator/class-equivalence.json', EV / 'trial-01-strict-raw.json')
    collect_compile(BUILD / 'trial-01/coordinator', EV / 'compiler/trial-01')
    stages('trial-01', BUILD / 'trial-01/coordinator/classes')

def collect_compile(src, dest):
    dest.mkdir(parents=True, exist_ok=True)
    for name in ['compile.log', 'javac-version.log', 'compiler.args', 'compiler-worker.args', 'compiler-worker-build.log',
                 'verifier-compile.log', 'class-equivalence.log']:
        p = src / name
        if p.exists(): shutil.copyfile(p, dest / name)

def trial02():
    trial = BUILD / 'trial-02'
    assert not trial.exists()
    (trial / 'classes').mkdir(parents=True)
    (trial / 'empty-sourcepath').mkdir()
    view = BUILD / 'namespace-view/view.jar'
    # The complete canonical-audited view replaces the original ONLY for lookup.
    # No fallback original JAR is present, so a hidden-class worker is unnecessary.
    lookup = [view] + DEPS[1:]
    args = ['-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none', '--release', '17',
        '-XDdeduplicateLambdas=false', '-sourcepath', str(trial / 'empty-sourcepath'),
        '-classpath', os.pathsep.join(map(str, lookup)), '-d', str(trial / 'classes')]
    args += [str(OWN / 'sources' / (x + '.java')) for x in SELECTED]
    dump(OWN / 'manifest-trial-02.json', {'schema': 'config-v5-explicit-compiler-trial-v1',
        'id': 'config-v5-separate-predicates', 'release': 17,
        'sourceRoot': rel(OWN / 'sources'), 'sources': [x + '.java' for x in SELECTED],
        'classpath': [rel(x) for x in lookup], 'compilerArguments': args,
        'originalJarUsedOnlyAsNamespaceViewInputAndOracleReference': True,
        'ordinary': False, 'adapted': True, 'reason': 'Audited complete compiler view and explicit no-deduplication compiler option.'})
    dump(EV / 'compiler/trial-02-arguments.json', {'arguments': args, 'inputFiles': hashes(lookup + [OWN / 'sources' / (x + '.java') for x in SELECTED]),
        'javac': rel(J17 / 'bin/javac.exe'), 'javacSha256': sha(J17 / 'bin/javac.exe')})
    code = cmd('trial-02-separate-predicates-compile', [J17 / 'bin/javac.exe', '-J-Xmx768m'] + args, (0, 1))
    emitted = class_entries(trial / 'classes')
    dump(EV / 'trial-02-compiler-report.json', {'schema': 'config-v5-compiler-report-v1', 'compile_exit': code,
        'generated_class_entries': emitted, 'sourceOwners': SELECTED, 'ordinary': False,
        'adapted': True, 'compilerOption': '-XDdeduplicateLambdas=false',
        'targetClassesLoadedOrExecuted': False})
    assert emitted == EXPECTED
    strict('trial-02-strict-raw', trial / 'classes')
    stages('trial-02', trial / 'classes')

def trial03():
    source = OWN / 'sources-trial-03'
    assert not source.exists()
    shutil.copytree(OWN / 'sources', source)
    p = source / (DISPATCH + '.java')
    before = p.read_text(encoding='utf-8')
    after = before.replace('        List<String> arrayList = new ArrayList<String>();',
        '        ArrayList<String> arrayList = new ArrayList<String>();')
    a = '                arrayList.addAll(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.'
    b = '                ((List<String>) arrayList).addAll(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.'
    assert before.count(a) == 1 and before != after
    after = after.replace(a, b)
    p.write_text(after, encoding='utf-8', newline='\n')
    write(OWN / 'source-trial-03-from-trial-02.patch', ''.join(difflib.unified_diff(before.splitlines(True), after.splitlines(True),
        fromfile='trial-02/' + DISPATCH + '.java', tofile='trial-03/' + DISPATCH + '.java')))
    raw = (ROOT / 'decompiled/render-complete/raw' / (DISPATCH + '.java')).read_text(encoding='utf-8')
    write(OWN / 'source-final-dispatcher-from-original.patch', ''.join(difflib.unified_diff(raw.splitlines(True), after.splitlines(True),
        fromfile='original-raw/' + DISPATCH + '.java', tofile='final-source/' + DISPATCH + '.java')))
    with zipfile.ZipFile(J17 / 'lib/src.zip') as z:
        code_source = z.read('jdk.compiler/com/sun/tools/javac/jvm/Code.java')
    lines = code_source.decode('utf-8').splitlines()
    dump(EV / 'compiler-frame-type-evidence.json', {'jdkSourceArchive': rel(J17 / 'lib/src.zip'),
        'archiveSha256': sha(J17 / 'lib/src.zip'), 'entry': 'jdk.compiler/com/sun/tools/javac/jvm/Code.java',
        'entrySha256': hashlib.sha256(code_source).hexdigest(),
        'selectedLines': [{'line': i+1, 'text': text} for i,text in enumerate(lines) if 1290 <= i+1 <= 1304 or 1324 <= i+1 <= 1336],
        'fact': 'javac frame locals are derived from each defined local symbol type, then erased; they are not refined to the new-expression allocation type.'})
    explicit_trial('trial-03', source, SELECTED, EXPECTED, False)

def finalsubset():
    latest = readj(EV / 'trial-03-strict-final-all-three.json')
    by_entry = {x['entry']: x for x in latest['results']}
    expected = sorted([DISPATCH + '.class', DISPATCH + '$1.class'])
    assert all(by_entry[x]['status'] == 'MATCH' for x in expected)
    assert by_entry[STORE + '.class']['status'] != 'MATCH'
    dump(EV / 'final-subset-registration.json', {'schema': 'config-v5-final-subset-registration-v1',
        'registeredBeforeInvocation': True, 'extraFinalSubsetUsed': True,
        'compilerExperimentBudgetAlreadyUsed': 3, 'sourceOwners': [DISPATCH],
        'completeExpectedOutput': expected, 'genuinelyNewPassingIdentity': DISPATCH + '.class',
        'supportingFullScopeReport': rel(EV / 'trial-03-strict-final-all-three.json'),
        'supportingFullScopeReportSha256': sha(EV / 'trial-03-strict-final-all-three.json'),
        'fullScopeFailureRetained': STORE + '.class', 'sourceChangedFromTrial03': False,
        'reason': 'Preserve a genuinely new complete passing dispatcher source closure, including its anonymous registry; full-scope store failure remains recorded.'})
    explicit_trial('final-subset', OWN / 'sources-trial-03', [DISPATCH], expected, True)

def explicit_trial(label, source, owners, expected, final_subset):
    trial = BUILD / label
    assert not trial.exists()
    (trial / 'classes').mkdir(parents=True)
    (trial / 'empty-sourcepath').mkdir()
    lookup = [BUILD / 'namespace-view/view.jar'] + DEPS[1:]
    args = ['-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none', '--release', '17',
        '-XDdeduplicateLambdas=false', '-sourcepath', str(trial / 'empty-sourcepath'),
        '-classpath', os.pathsep.join(map(str, lookup)), '-d', str(trial / 'classes')]
    sources = [source / (x + '.java') for x in owners]
    args += list(map(str, sources))
    dump(OWN / ('manifest-' + label + '.json'), {'schema': 'config-v5-explicit-compiler-trial-v1',
        'id': 'config-v5-' + label, 'release': 17, 'sourceRoot': rel(source),
        'sources': [x + '.java' for x in owners], 'sourceHashes': hashes(sources),
        'classpath': [rel(x) for x in lookup], 'compilerArguments': args,
        'ordinary': False, 'adapted': True, 'registeredExtraFinalSubset': final_subset,
        'completeExpectedOutput': expected})
    dump(EV / 'compiler' / (label + '-arguments.json'), {'arguments': args,
        'inputFiles': hashes(lookup + sources), 'javac': rel(J17 / 'bin/javac.exe'),
        'javacSha256': sha(J17 / 'bin/javac.exe')})
    code = cmd(label + '-compile', [J17 / 'bin/javac.exe', '-J-Xmx768m'] + args, (0, 1))
    emitted = class_entries(trial / 'classes')
    dump(EV / (label + '-compiler-report.json'), {'schema': 'config-v5-compiler-report-v1',
        'compile_exit': code, 'generated_class_entries': emitted, 'sourceOwners': owners,
        'ordinary': False, 'adapted': True, 'registeredExtraFinalSubset': final_subset,
        'targetClassesLoadedOrExecuted': False})
    assert emitted == expected
    strict(label + '-strict-raw', trial / 'classes', expected=expected)
    stages(label, trial / 'classes', expected)

def stages(label, raw, expected=EXPECTED):
    size = 'three' if len(expected) == 3 else 'two'
    archive(label + '-raw', raw, expected)
    restored_root = BUILD / label / 'restored'
    restored = restored_root / 'classes'
    cmd(label + '-inverse-type-restore', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'CompilationNamespaceView',
        'restore', '--config', OWN / 'namespace.json', '--input', raw, '--output', restored_root,
        '--tool-source', TOOLS / 'CompilationNamespaceView.java'])
    strict(label + '-strict-restored', restored, expected=expected)
    archive(label + '-restored', restored, expected)
    mapping = OWN / label / 'names.tsv'
    mapping.parent.mkdir(parents=True)
    cmd(label + '-readonly-correspondence', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'ConfigV4Evidence',
        'map', ORIGINAL, restored, EV / (label + '-restored-uncapped-facts-and-names.json'), mapping])
    named = BUILD / label / 'named-classes'
    cmd(label + '-restore-synthetic-names', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'RestoreSyntheticMethodNames',
        restored, mapping, named, EV / (label + '-name-audit.json')])
    strict(label + '-strict-named', named, expected=expected)
    archive(label + '-named', named, expected)
    snap = BUILD / label / 'prune-input.tsv'
    cmd(label + '-prune-snapshot', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'PruneDeadFrameLocals',
        '--snapshot', '--input', named, '--report', snap])
    final = BUILD / label / 'final-classes'
    cmd(label + '-prune-compact-once', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'PruneDeadFrameLocals',
        '--input', named, '--expect-input', snap, '--source', TOOLS / 'PruneDeadFrameLocals.java', '--encoding', 'compact',
        '--output', final, '--report', BUILD / label / 'pruning.json'])
    shutil.copyfile(snap, EV / (label + '-prune-input.tsv'))
    shutil.copyfile(BUILD / label / 'pruning.json', EV / (label + '-pruning.json'))
    strict(label + '-strict-final-all-' + size, final, expected=expected)
    archive(label + '-final', final, expected)
    cmd(label + '-final-uncapped-facts', [J21 / 'bin/java.exe', '-Xmx768m', '-cp', cp(), 'ConfigV4Evidence',
        'facts', ORIGINAL, final, EV / (label + '-final-uncapped-facts.json')])
    for i, entry in enumerate(expected):
        cmd(label + '-final-javap-' + str(i), [J17 / 'bin/javap.exe', '-v', '-p', '-c', '-s', '-classpath', final, entry[:-6].replace('/', '.')])
    # A candidate/candidate strict gate independently confirms frame-only changes.
    named_archive = EV / 'class-bytes' / (label + '-named-all-' + size + '.zip')
    gate = strict(label + '-strict-pruning-preservation', final, named_archive, expected)
    assert gate['unresolved'] == gate['original_missing'] == 0
    assert all(d['fact'].endswith('/Code/StackMapTable') for r in gate['results'] for d in r['differences'])
    dump(EV / (label + '-preservation-gate.json'), {'everyEmittedClassCompared': True, 'selected': len(expected),
        'onlyStackMapTableDiffers': True, 'rawByteGuardAndIdempotence': rel(EV / (label + '-pruning.json')),
        'originalInstructionsOrFramesReadByTransformer': False})
    for p in restored_root.rglob('*.json'):
        dest = EV / 'namespace-audits' / label / p.relative_to(restored_root)
        dest.parent.mkdir(parents=True, exist_ok=True)
        assert not dest.exists()
        shutil.copyfile(p, dest)

if __name__ == '__main__':
    assert len(sys.argv) == 2 and sys.argv[1] in ['setup', 'trial01', 'trial02', 'trial03', 'finalsubset']
    globals()[sys.argv[1]]()
