"""Owned offline evidence driver. Never imports or executes target classes."""
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import struct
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
TARGETS = ['OCOCOCCRHCHOHCCHOROCHRHOIIIIRR', 'CCOICHHORHHIHOCCROHHOHORCOOCII',
           'RORRORIHIIOIOOIRHIHIIIHROCOHHR',
           'COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
           'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
           'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC']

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

def scan_nested():
    excluded = load(EV / 'frozen-exclusions.json')
    exclusion_set = set(excluded['ordinaryAndAdapted'] + excluded['historical92'])
    inventory = []
    with zipfile.ZipFile(ORIGINAL) as z:
        names = z.namelist()
        for p in sorted(RAW.rglob('*.java')):
            if p.parent == RAW:
                continue
            text = read_pinned(p)
            entry = PREFIX + p.relative_to(RAW).as_posix()[:-5] + '.class'
            closure = sorted(n for n in names if n == entry or n.startswith(entry[:-6] + '$') and n.endswith('.class'))
            inventory.append({'source': rel(p), 'sha256': filehash(p), 'chars': len(text),
                              'entry': entry, 'closure': closure,
                              'overlap': sorted(set(closure) & exclusion_set), 'text': text})
    put(EV / 'raw-nested-utility-inventory.json', inventory)
    brief = [{'source': r['source'], 'chars': r['chars'], 'classes': len(r['closure']),
              'text': r['text']} for r in inventory if r['closure'] and not r['overlap']]
    put(EV / 'fresh-nested-candidates.json', brief)
    print(json.dumps({'nestedFiles': len(inventory), 'freshFiles': len(brief),
        'candidates': [{'source': r['source'], 'chars': r['chars'], 'classes': r['classes']} for r in brief]}, indent=2))

def metadata(data):
    """Read constant-pool declarations only, without loading any target."""
    assert data[:4] == b'\xca\xfe\xba\xbe'
    count = struct.unpack_from('>H', data, 8)[0]
    cp = [None] * count
    pos, i = 10, 1
    while i < count:
        tag = data[pos]
        pos += 1
        if tag == 1:
            size = struct.unpack_from('>H', data, pos)[0]
            pos += 2
            cp[i] = (tag, data[pos:pos+size].decode('utf-8',errors='replace'))
            pos += size
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = (tag, struct.unpack_from('>H',data,pos)[0])
            pos += 2
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            cp[i] = (tag, None)
            pos += 4
        elif tag in (5, 6):
            cp[i] = (tag, None)
            pos += 8
            i += 1
        elif tag == 15:
            cp[i] = (tag, None)
            pos += 3
        else:
            raise RuntimeError('Unknown classfile constant tag')
        i += 1
    flags, this_class, superclass = struct.unpack_from('>HHH', data, pos)
    owner = cp[cp[this_class][1]][1]
    refs = set()
    for item in cp:
        if item and item[0] == 7:
            refs.add(cp[item[1]][1])
        if item and item[0] == 1:
            refs.update(re.findall(r'L([A-Za-z0-9_$/]+)[;<]', item[1]))
    return {'owner': owner, 'flags': flags, 'major': int.from_bytes(data[6:8],'big'),
            'referencedOwners': sorted(refs)}

def prepare():
    initial = load(OWN / 'selection.json')
    if (EV / 'initial-screening.json').exists():
        raise RuntimeError('No preparation replay')
    put(EV / 'initial-screening.json', initial)
    inventory = load(EV / 'raw-utility-inventory.json') + load(EV / 'raw-nested-utility-inventory.json')
    excluded = load(EV / 'frozen-exclusions.json')
    exclusion_set = set(excluded['ordinaryAndAdapted'] + excluded['historical92'])
    sources = []
    collision_rows = []
    prior_dirs = [p for p in (ROOT / 'decompiled/roundtrip-candidates').iterdir()
                  if p.is_dir() and not p.name.endswith('-v8') and p.name != 'cycle-v8-coordination'
                  and 'verified-source-bundle' not in p.name]
    suffixes = {PREFIX + t + '.java' for t in TARGETS}
    for base in prior_dirs:
        for p in base.rglob('*.java'):
            if '/payload/' in p.as_posix() or '/proof-workspace/' in p.as_posix():
                continue
            if any(p.as_posix().endswith('/' + s) for s in suffixes):
                collision_rows.append(pin(p,'before-prior-final-selection-collision-inspection'))
    put(EV / 'target-prior-source-collisions.json', {'collisions': collision_rows, 'activeV8DirectoriesExcluded': True})
    assert not collision_rows
    initial_classes = {c['entry']:c for s in initial['sources'] for c in s['closure']}
    with zipfile.ZipFile(ORIGINAL) as z:
        for target in TARGETS:
            entry = PREFIX + target + '.class'
            raw = next(r for r in inventory if r['entry'] == entry)
            assert not raw['overlap'] and not (set(raw['closure']) & exclusion_set)
            classes = []
            for e in raw['closure']:
                data = z.read(e)
                assert metadata(data)['owner'] + '.class' == e
                if e in initial_classes:
                    cls = initial_classes[e]
                else:
                    label = e[len(PREFIX):-6].replace('/','__')
                    r = invoke(label, JDK / 'bin/javap.exe', ['-v','-p','-c','-classpath',ORIGINAL,e[:-6].replace('/','.')], EV / 'original-disassembly')
                    assert r.returncode == 0
                    text = r.stdout.decode('utf-8',errors='replace')
                    cls = {'entry':e,'sha256':sha(data),'bytes':len(data),'major':metadata(data)['major'],
                           'unsupported':[a for a in ['RuntimeVisibleTypeAnnotations:','RuntimeInvisibleTypeAnnotations:','\nRecord:'] if a in text],
                           'disassembly':rel(EV / 'original-disassembly' / (label + '.stdout.log'))}
                assert not cls['unsupported'], 'Unsupported target must remain screened, not compiled'
                classes.append(cls)
            src = OWN / 'src' / (PREFIX + target + '.java')
            src.parent.mkdir(parents=True,exist_ok=True)
            data = (ROOT / raw['source']).read_bytes()
            assert sha(data) == raw['sha256']
            src.write_bytes(data)
            sources.append({'source':raw['source'],'sourceSha256':raw['sha256'],
                            'candidateSource':rel(src),'candidateSourceSha256':filehash(src),
                            'entry':entry,'closure':classes})
    put(OWN / 'selection.json', {'frozenBaseline':449,'historicalHoldersExcluded':92,
        'sources':sources,'closureCount':sum(len(s['closure']) for s in sources),'overlap':[],
        'initialScreening':rel(EV / 'initial-screening.json'),
        'screenedUnsupportedSourceUnits':3,'screenedUnsupportedIdentities':15,
        'scope':'Complete general collection-builder interfaces, exception-consumer, regex constants, UUID string/int-array conversion, message exception. UUID helper has no session/auth/network dependencies or owner logic.',
        'targetCompilerBudget':3,'optionalRegisteredPassingSubsetBudget':1})
    roots = [('org/intellij/lang/annotations/RegExp.class',ORIGINAL),
             ('org/jetbrains/annotations/Contract.class',ORIGINAL),
             ('lombok/Generated.class',ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar')]
    entries, donor_rows, seen = [], [], set()
    for first, donor in roots:
        pin(donor,'before-exact-donor-declaration-extraction')
        with zipfile.ZipFile(donor) as z:
            names = z.namelist()
            assert len(names) == len(set(names)), 'duplicate donor entries'
            pending = [first]
            while pending:
                entry = pending.pop()
                if entry in seen:
                    continue
                assert entry in names
                assert not any(n.startswith('META-INF/versions/') and n.endswith('/'+entry) for n in names), 'multi-release donor owner'
                data = z.read(entry)
                info = metadata(data)
                assert info['owner'] + '.class' == entry
                assert info['flags'] & 0x2000, 'only genuine annotation declarations allowed'
                assert not entry.startswith(PREFIX)
                seen.add(entry)
                entries.append((entry,data))
                donor_rows.append({'archive':rel(donor),'archiveSha256':filehash(donor),'entry':entry,
                                   'classSha256':sha(data),'bytes':len(data),'declaration':info,
                                   'unchangedDonorBytes':True})
                for ref in info['referencedOwners']:
                    if ref.startswith(('org/intellij/lang/annotations/','org/jetbrains/annotations/')) and ref+'.class' not in seen:
                        pending.append(ref+'.class')
                    elif not ref.startswith(('java/','[','org/intellij/lang/annotations/','org/jetbrains/annotations/','lombok/')):
                        raise RuntimeError('Unresolved annotation dependency ' + ref)
    archive = checked_zip(EV / 'dependencies' / 'genuine-annotations.jar', entries)
    target_entries = {c['entry'] for s in sources for c in s['closure']}
    assert not target_entries.intersection(seen)
    put(EV / 'dependencies.json', {'classPath':[archive['path']],'viewArchive':archive,
        'donors':donor_rows,'selectedClientOverlap':[],'duplicateEntriesRejected':True,
        'multiReleaseOwnersRejected':True,'ownershipChecked':True,'unchangedSelectedDonorBytes':True,
        'policy':'Exact annotation-only declaration view. No all-in-one donor archive, target class implementations, stubs, processors or downloads.'})
    print(json.dumps({'selectedSources':len(sources),'selectedClasses':len(target_entries),'annotationDeclarations':len(entries)},indent=2))

def compile_trial():
    mode = sys.argv[1]
    assert mode in ('trial01','trial02','trial03')
    trial = EV / 'trials' / mode
    build = ROOT / ('fabric-mod/build/client-values-v8-' + mode)
    assert not trial.exists() and not build.exists(), 'No compiler replay/overwrite'
    selection = load(OWN / 'selection.json')
    hypothesis_path = OWN / ('hypothesis-' + mode + '.json')
    hypothesis = load(hypothesis_path)
    number = int(mode[-1])
    assert hypothesis['number'] == number
    previous = list((EV / 'trials').glob('*/compile.invocation.json')) if (EV / 'trials').exists() else []
    assert len(previous) == number - 1 and len(previous) < 3
    sources = selection['sources']
    dependencies = load(EV / 'dependencies.json')
    trial.mkdir(parents=True)
    shutil.copyfile(hypothesis_path, trial / 'hypothesis.json')
    files, bridge = [], []
    for s in sources:
        src = ROOT / s['candidateSource']
        dst = trial / 'sources' / (s['entry'][:-6] + '.java')
        dst.parent.mkdir(parents=True,exist_ok=True)
        shutil.copyfile(src,dst)
        files.append(dst)
        bridge.append({'source':rel(src),'sourceSha256':filehash(src),
                       'compilerInput':rel(dst),'compilerInputSha256':filehash(dst),
                       'compilerNamespace':s['entry'][:-6], 'sourceNamespace':s['entry'][:-6],
                       'bridge':'IDENTITY_NOOP','sourceBytesEqualCompilerInput':src.read_bytes()==dst.read_bytes()})
    (build / 'classes').mkdir(parents=True)
    (build / 'empty-sourcepath').mkdir()
    args = ['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8',
            '-classpath',os.pathsep.join(str(ROOT/p) for p in dependencies['classPath']),
            '-sourcepath',str(build / 'empty-sourcepath'),'-d',str(build / 'classes'), *map(str,files)]
    put(trial / 'inputs.json', {'hypothesis':rel(hypothesis_path),'hypothesisSha256':filehash(hypothesis_path),
        'sourceCompilerBridge':bridge,'compiler':pin(JDK / 'bin/javac.exe'),
        'jdkRelease':pin(JDK / 'release'),'jdkModules':pin(JDK / 'lib/modules'),
        'dependencies':[{'path':p,'sha256':filehash(ROOT/p)} for p in dependencies['classPath']],
        'originalArchiveSha256':filehash(ORIGINAL),'oracleSha256':filehash(ORACLE),
        'argfiles':[],'implicitSourceLoading':False,'targetClassesLoadedOrExecuted':False})
    result = invoke('compile',JDK / 'bin/javac.exe',args,trial)
    emitted = []
    for p in sorted((build / 'classes').rglob('*.class')):
        entry = p.relative_to(build / 'classes').as_posix()
        info = metadata(p.read_bytes())
        assert info['owner']+'.class' == entry
        emitted.append({'entry':entry,'sha256':filehash(p),'bytes':p.stat().st_size})
    expected = sorted(c['entry'] for s in sources for c in s['closure'])
    actual = sorted(c['entry'] for c in emitted)
    inventory = {'compileExit':result.returncode,'expected':expected,'emitted':emitted,
        'missing':sorted(set(expected)-set(actual)),'extra':sorted(set(actual)-set(expected)),
        'completeOriginalNestedSet':expected==actual,'allOutputsPreserved':True,
        'successfulFullCompilation':result.returncode==0 and expected==actual}
    put(trial / 'emitted.json',inventory)
    archive = checked_zip(trial / 'raw-classes.zip',[(c['entry'],(build/'classes'/c['entry']).read_bytes()) for c in emitted])
    stages = [{'entry':c['entry'],'stage':'native-compiler-output','sha256':c['sha256'],
        'nativeNamespaceSha256':c['sha256'],'archivedEntry':c['entry'],'archive':archive['path'],
        'archiveSha256':archive['sha256'],'namespaceBridge':'IDENTITY_NOOP',
        'namespaceBridgeInputSha256':c['sha256'],'namespaceBridgeOutputSha256':c['sha256'],
        'adaptations':[],'noOpPreserved':True} for c in emitted]
    put(trial / 'class-stages.json',stages)
    if emitted:
        strict = invoke('strict-raw',JDK / 'bin/java.exe',['-Xmx768m',ORACLE,'--original',ORIGINAL,
                        '--recompiled',build/'classes','--output',trial/'strict-raw.json'],trial)
        assert strict.returncode in (0,1), 'Strict fatal; retain every partial artifact'
        for c in emitted:
            label = c['entry'][len(PREFIX):-6].replace('/','__')
            r = invoke(label,JDK/'bin/javap.exe',['-v','-p','-c','-classpath',build/'classes',c['entry'][:-6].replace('/','.')],trial/'raw-disassembly')
            assert r.returncode == 0
        report = load(trial/'strict-raw.json')
        print(json.dumps({'trial':mode,'compilerExit':result.returncode,'emitted':len(emitted),
                          'missing':inventory['missing'],'extra':inventory['extra'],
                          'strictExit':strict.returncode,'summary':report.get('summary'),
                          'results':report.get('results')},indent=2))
    else:
        print(json.dumps(inventory,indent=2))

def adapt():
    directory = EV / 'adaptations'
    build = ROOT / 'fabric-mod/build/client-values-v8-adaptations'
    original_input = ROOT / 'fabric-mod/build/client-values-v8-trial01/classes'
    assert not directory.exists() and not build.exists(), 'No adaptation replay'
    assert load(EV/'trials/trial01/emitted.json')['successfulFullCompilation']
    tool = ROOT / 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
    libraries = [ROOT / ('decompiled/roundtrip-candidates/hud-editor-v5/dependencies/' + n + '-9.8.jar')
                 for n in ('asm','asm-tree','asm-analysis')]
    pins = [pin(p,'before-existing-helper-compile-and-execution') for p in [tool,*libraries]]
    librows, owners = [], set()
    for p in libraries:
        with zipfile.ZipFile(p) as z:
            names = z.namelist()
            assert len(names)==len(set(names))
            classes = [n for n in names if n.endswith('.class')]
            for n in classes:
                if n == 'module-info.class':
                    continue
                assert n not in owners and not n.startswith(PREFIX)
                owners.add(n)
            librows.append({'path':rel(p),'sha256':filehash(p),'classes':classes,
                'moduleDescriptorSeparatelyExcludedFromOwnerDedup':'module-info.class' in classes,
                'noClientImplementations':True})
    directory.mkdir(parents=True)
    build.mkdir(parents=True)
    shutil.copyfile(OWN/'adaptation-spec.json',directory/'spec.json')
    put(directory/'tool-inputs.json',{'pins':pins,'libraries':librows,
        'selectedTargetClassesOnHelperClasspath':False,'existingToolUnchanged':True})
    toolclasses = build/'tool-classes'
    toolclasses.mkdir()
    cp = os.pathsep.join(str(p) for p in libraries)
    r = invoke('compile-helper',JDK/'bin/javac.exe',['--release','17','-proc:none','-implicit:none',
              '-encoding','UTF-8','-classpath',cp,'-d',toolclasses,tool],directory)
    helpers = [(p.relative_to(toolclasses).as_posix(),p.read_bytes()) for p in sorted(toolclasses.rglob('*.class'))]
    checked_zip(directory/'helper-classes.zip',helpers)
    assert r.returncode==0
    helpercp = str(toolclasses)+os.pathsep+cp
    snapshot = build/'frame-input.tsv'
    r = invoke('snapshot',JDK/'bin/java.exe',['-Xmx768m','-cp',helpercp,'PruneDeadFrameLocals',
               '--snapshot','--input',original_input,'--report',snapshot],directory)
    if snapshot.exists():
        shutil.copyfile(snapshot,directory/'frame-input.tsv')
    assert r.returncode==0
    output = build/'frame-classes'
    proof = build/'frame-report.json'
    r = invoke('prune',JDK/'bin/java.exe',['-Xmx768m','-cp',helpercp,'PruneDeadFrameLocals',
        '--input',original_input,'--expect-input',snapshot,'--source',tool,'--encoding','compact',
        '--output',output,'--report',proof],directory)
    if proof.exists():
        shutil.copyfile(proof,directory/'frame-report.json')
    # Preserve any committed output, including on helper failure; never accept failed stages.
    emitted = [{'entry':p.relative_to(output).as_posix(),'sha256':filehash(p),'bytes':p.stat().st_size}
               for p in sorted(output.rglob('*.class'))] if output.exists() else []
    put(directory/'emitted.json',{'helperExit':r.returncode,'emitted':emitted,
        'expected':load(EV/'trials/trial01/emitted.json')['expected'],
        'acceptedPendingStrictGate':False})
    archive = checked_zip(directory/'frame-classes.zip',[(c['entry'],(output/c['entry']).read_bytes()) for c in emitted])
    assert r.returncode==0, 'Rejected transformation remains evidence only'
    report = load(proof)
    raw = load(EV/'trials/trial01/emitted.json')['emitted']
    rawmap = {c['entry']:c for c in raw}
    proofmap = {c['entry']:c for c in report['classes']}
    assert sorted(rawmap)==sorted(c['entry'] for c in emitted)==sorted(proofmap)
    assert report['status']=='PRUNED_PENDING_EXTERNAL_STRICT_GATE' and report['protected_inputs_unchanged']
    stages = []
    for c in emitted:
        e = c['entry']
        assert proofmap[e]['input_sha256']==rawmap[e]['sha256'] and proofmap[e]['output_sha256']==c['sha256']
        assert proofmap[e]['only_stackmap_attribute_bytes_and_lengths_changed'] and proofmap[e]['idempotent']
        assert filehash(original_input/e)==rawmap[e]['sha256']
        stages.append({'entry':e,'rawSha256':rawmap[e]['sha256'],'sourceCompilerNamespaceBridge':'IDENTITY_NOOP',
            'frameInputSha256':proofmap[e]['input_sha256'],'frameOutputSha256':c['sha256'],
            'frameStageDisposition':'NOOP' if c['sha256']==rawmap[e]['sha256'] else 'CHANGED_ADAPTED',
            'originalInstructionsOrFramesSupplied':False,'candidateInputPreserved':True,
            'archive':archive['path'],'archiveSha256':archive['sha256'],'archiveEntry':e,
            'proof':rel(directory/'frame-report.json'),'proofSha256':filehash(directory/'frame-report.json')})
    put(directory/'class-stages.json',stages)
    strict = invoke('strict-final',JDK/'bin/java.exe',['-Xmx768m',ORACLE,'--original',ORIGINAL,
                '--recompiled',output,'--output',directory/'strict-final.json'],directory)
    assert strict.returncode in (0,1)
    for c in emitted:
        label = c['entry'][len(PREFIX):-6].replace('/','__')
        r = invoke(label,JDK/'bin/javap.exe',['-v','-p','-c','-classpath',output,c['entry'][:-6].replace('/','.')],directory/'final-disassembly')
        assert r.returncode==0
    put(directory/'build-file-bindings.json',[
        {'ephemeral':rel(snapshot),'durable':rel(directory/'frame-input.tsv'),'sha256':filehash(snapshot)},
        {'ephemeral':rel(proof),'durable':rel(directory/'frame-report.json'),'sha256':filehash(proof)}])
    print(json.dumps({'strictExit':strict.returncode,'changed':sum(s['frameStageDisposition']=='CHANGED_ADAPTED' for s in stages),
        'noops':sum(s['frameStageDisposition']=='NOOP' for s in stages),
        'results':load(directory/'strict-final.json')['results']},indent=2))

if __name__ == '__main__':
    {'scan': scan, 'select': select, 'scan-nested': scan_nested, 'prepare': prepare,
     'trial01':compile_trial,'trial02':compile_trial,'trial03':compile_trial,'adapt':adapt}[sys.argv[1]]()
