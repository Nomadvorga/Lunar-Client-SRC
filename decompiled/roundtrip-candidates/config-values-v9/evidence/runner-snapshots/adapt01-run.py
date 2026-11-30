"""Owned, bounded recovery runner. Never executes original or candidate classes."""
from pathlib import Path
import datetime, difflib, hashlib, json, os, re, shutil, struct, subprocess, sys, traceback, zipfile

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[2]
BUILD = ROOT / 'fabric-mod/build/config-values-v9-proof'
EVIDENCE = HERE / 'evidence'
RAW = ROOT / 'decompiled/render-complete/raw'
PINS = EVIDENCE / 'input-pins.jsonl'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
OWNER = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
ORIGINAL = ROOT / 'lunar-original.jar'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
CLIENT_DEP = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
DONORS = {
    'guava': ROOT / 'fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar',
    'annotations': ROOT / 'decompiled/roundtrip-candidates/config-values-v7/dependencies/annotations-exact.jar',
    'original': ORIGINAL,
}

def identity(path):
    path = Path(path).resolve(strict=True)
    return dict(path=str(path), sha256=sha(path.read_bytes()), bytes=path.stat().st_size)

def command(label, argv, allowed=(0,)):
    argv = [str(a) for a in argv]
    receipt = EVIDENCE / 'commands' / label
    write_json(receipt.with_suffix('.started.json'), dict(argv=argv, cwd=str(ROOT), startedUtc=now(), runner=identity(__file__), expandedArgfiles=[]))
    output, errors = receipt.with_suffix('.stdout.log'), receipt.with_suffix('.stderr.log')
    exitcode, error = None, None
    with output.open('xb') as out, errors.open('xb') as err:
        try:
            exitcode = subprocess.run(argv, cwd=ROOT, stdout=out, stderr=err, timeout=180, check=False).returncode
        except Exception as exc:
            error = repr(exc)
    write_json(receipt.with_suffix('.json'), dict(argv=argv, cwd=str(ROOT), endedUtc=now(), exit=exitcode, error=error,
               stdout=identity(output), stderr=identity(errors), expandedArgfiles=[]))
    print(label, 'exit', exitcode, flush=True)
    assert error is None and exitcode in allowed, f'{label}: retained command failure'
    return exitcode

def archive(label, folder):
    target = EVIDENCE / 'classes' / (label + '.zip')
    target.parent.mkdir(parents=True, exist_ok=True)
    rows = []
    with zipfile.ZipFile(target, 'x', zipfile.ZIP_DEFLATED) as z:
        for p in sorted(folder.rglob('*')):
            if p.is_file():
                assert p.suffix == '.class'
                b = p.read_bytes()
                name = p.relative_to(folder).as_posix()
                z.writestr(name, b)
                rows.append(dict(entry=name, sha256=sha(b), bytes=len(b)))
    with zipfile.ZipFile(target) as z:
        assert z.namelist() == [r['entry'] for r in rows]
        assert all(sha(z.read(r['entry'])) == r['sha256'] for r in rows)
    write_json(target.with_suffix('.inventory.json'), dict(archive=identity(target), entries=rows, completeReadback=True))
    return rows

def hierarchy(data):
    count = struct.unpack_from('>H', data, 8)[0]
    cp, pos, i = [None] * count, 10, 1
    while i < count:
        tag = data[pos]; pos += 1
        if tag == 1:
            n = struct.unpack_from('>H', data, pos)[0]; pos += 2
            cp[i] = data[pos:pos+n].decode('utf-8', errors='replace'); pos += n
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = (tag, struct.unpack_from('>H', data, pos)[0]); pos += 2
        elif tag in (3,4,9,10,11,12,17,18): pos += 4
        elif tag in (5,6): pos += 8; i += 1
        elif tag == 15: pos += 3
        else: raise ValueError('unknown constant pool tag ' + str(tag))
        i += 1
    flags, this, parent, n = struct.unpack_from('>HHHH', data, pos)
    def name(index): return cp[cp[index][1]] if index else None
    interfaces = [name(struct.unpack_from('>H', data, pos + 8 + j * 2)[0]) for j in range(n)]
    return dict(name=name(this), superclass=name(parent), interfaces=interfaces, access=flags, major=struct.unpack_from('>H',data,6)[0])

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def write_json(path, value):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    assert not path.exists(), f'STALE_ARTIFACT: {path}'
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')

def pin(path, role, timing='before-substantive-read'):
    path = Path(path).resolve(strict=True)
    # Active peer trees are never enumerated or read.
    if 'roundtrip-candidates' in path.parts:
        scope = path.parts[path.parts.index('roundtrip-candidates') + 1]
        assert not scope.endswith('-v9') or scope == 'config-values-v9', path
    data = path.read_bytes()
    row = dict(path=str(path), sha256=sha(data), bytes=len(data), observedUtc=now(),
               lastWriteUtc=datetime.datetime.fromtimestamp(path.stat().st_mtime, datetime.timezone.utc).isoformat(),
               role=role, timing=timing)
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    with PINS.open('a', encoding='utf-8') as f:
        f.write(json.dumps(row) + '\n')
    return data

def inspect():
    assert not (EVIDENCE / 'discovery.json').exists()
    for path, role, timing in [
        ('decompiled/roundtrip-candidates/cycle-v9-coordination/README.md', 'mandatory coordination', 'late-first-read'),
        ('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json', 'mandatory reservations', 'late-first-read'),
        ('fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md', 'research synthesis', 'prior-tool-pin-before-read'),
        ('decompiled/roundtrip-candidates/config-values-v8/RESULT.md', 'sealed prior exclusions', 'prior-tool-pin-before-read'),
        ('decompiled/roundtrip-candidates/config-values-v8/evidence/selection.json', 'sealed prior reserved owners', 'prior-tool-pin-before-read'),
        ('.gitignore', 'existing ignored build convention', 'prior-tool-pin-before-read'),
        ('fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java', 'unchanged compiler helper', 'prior-tool-pin-before-read'),
        ('fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1', 'existing pipeline reference', 'prior-tool-pin-before-read'),
        ('decompiled/roundtrip-candidates/config-values-v8/run.py', 'sealed implementation reference', 'before-substantive-read'),
        ('decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md', 'hypothesis research', 'before-substantive-read'),
        ('decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/RESULT.md', 'source frame research', 'before-substantive-read'),
        ('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', 'frozen structural oracle', 'before-substantive-read'),
        ('lunar-original.jar', 'original comparison archive', 'before-substantive-read'),
    ]:
        pin(ROOT / path, role, timing)
    reserved = json.loads((ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json').read_text())
    owners = set(reserved['reserved_owners'])
    package = RAW / 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI'
    rows = []
    for p in sorted(package.rglob('*.java')):
        rel = p.relative_to(RAW).as_posix()
        if '/OOOIOHCCCRHHIIRHHIORRIOIRORICO/' in rel or p.stat().st_size > 10000:
            continue
        owner = rel[:-5]
        if owner in owners:
            continue
        text = pin(p, 'bounded unreserved value source discovery').decode('utf-8-sig')
        rows.append(dict(owner=owner, bytes=p.stat().st_size, imports=re.findall(r'^import (.*);', text, re.M),
                         strings=re.findall(r'"([^"\n]{1,70})"', text),
                         declarations=re.findall(r'^public .*', text, re.M)))
    write_json(EVIDENCE / 'discovery.json', rows)
    print(json.dumps(rows, indent=2))

def witnesses():
    for rel in ['decompiled/roundtrip-candidates/config-values-v7/RESULT.md',
                'render-name-map.json']:
        data = pin(ROOT / rel, 'sealed scope and naming discovery reference')
        if rel.endswith('RESULT.md'):
            print(data.decode('utf-8-sig'))
        else:
            obj = json.loads(data)
            print(json.dumps(obj, ensure_ascii=False)[:4000])

def declarations():
    deps = ['com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java']
    for rel in deps:
        print(rel)
        print(pin(RAW / rel, 'genuine external declaration source witness').decode('utf-8-sig'))

def prepare():
    assert not BUILD.exists()
    for p in [Path(sys.executable), *[JDK / n for n in ['bin/java.exe','bin/javac.exe','bin/javap.exe','bin/server/jvm.dll','lib/modules','lib/ct.sym','lib/jvm.cfg','release']], *DONORS.values()]:
        pin(p, 'before execution genuine toolchain or donor')
    assert identity(ORIGINAL)['sha256'] == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert identity(ORACLE)['sha256'] == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    BUILD.mkdir(parents=True)
    (BUILD / 'empty-sourcepath').mkdir()
    reserved = json.loads((ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json').read_text())
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist()
        assert len(names) == len(set(names))
        closure = sorted(n for n in names if n == OWNER + '.class' or n.startswith(OWNER + '$') and n.endswith('.class'))
        assert closure == [OWNER + '.class']
        assert not set(closure) & set(reserved['reserved_entries'])
        original_entry=identity(ORIGINAL) | dict(entry=closure[0], entrySha256=sha(z.read(closure[0])), header=hierarchy(z.read(closure[0])))
    write_json(EVIDENCE / 'preselection.json', dict(registeredUtc=now(), owner=OWNER, completeOriginalClosure=closure,
        original=original_entry, reservedOverlap=[], confirmedBaseline=453, readiness='UNKNOWN', maximumTargetHypotheses=3,
        optionalSubsetUsed=False, purpose='Feature override sets and language-path configuration value',
        selectedOriginalImplementationsOnCompilerClasspath=False))
    command('java-version', [JDK/'bin/java.exe', '-version'])
    command('javac-version', [JDK/'bin/javac.exe', '-version'])
    command('original-value-javap', [JDK/'bin/javap.exe', '-v','-p','-c','-s','-classpath',ORIGINAL, OWNER.replace('/','.')])
    command('original-category-supplier-javap', [JDK/'bin/javap.exe', '-v','-p','-s','-classpath',ORIGINAL,CLIENT_DEP.replace('/','.')])
    print('Preparation complete; original bytecode witness retained before source hypothesis.')

def dependencies():
    requested = {'guava': ['com/google/common/collect/ImmutableSet.class'],
        'annotations': ['javax/annotation/Nullable.class','javax/annotation/Nonnull.class',
                        'javax/annotation/meta/TypeQualifier.class','javax/annotation/meta/TypeQualifierNickname.class',
                        'javax/annotation/meta/When.class','lombok/Generated.class'],
        'original': [CLIENT_DEP + '.class']}
    destination = HERE / 'dependencies/exact-suppliers.jar'
    destination.parent.mkdir(parents=True, exist_ok=True)
    rows, seen = [], set()
    with zipfile.ZipFile(destination, 'x', zipfile.ZIP_DEFLATED) as output:
        for donor, initial in requested.items():
            container=pin(DONORS[donor], 'exact supplier before archive entry read')
            with zipfile.ZipFile(DONORS[donor]) as z:
                names=z.namelist()
                assert len(names)==len(set(names)), 'duplicate donor entries'
                queue=[(e, 'explicitly required source declaration or annotation meta-declaration') for e in initial]
                while queue:
                    entry, reason = queue.pop(0)
                    if entry in seen:
                        continue
                    assert entry != OWNER + '.class' and not entry.startswith(OWNER+'$')
                    assert names.count(entry)==1
                    assert not any(n.startswith('META-INF/versions/') and n.endswith('/'+entry) for n in names), 'ambiguous selected MR entry'
                    assert entry.casefold() not in {e.casefold() for e in seen}, 'case alias conflict'
                    data=z.read(entry)
                    header=hierarchy(data)
                    assert header['name']+'.class' == entry
                    output.writestr(entry, data)
                    seen.add(entry)
                    rows.append(dict(entry=entry, sha256=sha(data), bytes=len(data), donor=identity(DONORS[donor]),
                                     unchanged=True, reason=reason, header=header))
                    for parent in [header['superclass'], *header['interfaces']]:
                        if parent and not parent.startswith(('java/','javax/')):
                            queue.append((parent+'.class', 'genuine hierarchy of '+entry))
    with zipfile.ZipFile(destination) as z:
        assert z.namelist()==[r['entry'] for r in rows]
        assert all(sha(z.read(r['entry']))==r['sha256'] for r in rows)
    write_json(EVIDENCE/'dependency-view.json', dict(createdUtc=now(), archive=identity(destination), entries=rows,
        completeReadback=True, orderedClasspath=[str(destination)], selectedOriginalImplementations=False,
        sourceParent='Selected target extends only java/lang/Object; no missing selected source parent',
        policy='Unchanged exact entries only; duplicate/case aliases and selected multi-release alternatives rejected. Guava hierarchy and explicit annotation meta closure; one nonselected client category declaration plus genuine interface hierarchy. No whole donor classpath.'))
    command('guava-supplier-javap', [JDK/'bin/javap.exe','-v','-p','-s','-classpath', destination,'com.google.common.collect.ImmutableSet'])
    command('compile-oracle-helper', [JDK/'bin/javac.exe','-proc:none','-g:none','--release','17','-d',BUILD/'oracle-helper',ORACLE])
    archive('oracle-helper', BUILD/'oracle-helper')

def run_target(label, source):
    output=BUILD/label/'classes'
    output.mkdir(parents=True, exist_ok=False)
    deps=HERE/'dependencies/exact-suppliers.jar'
    argv=[JDK/'bin/javac.exe','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17',
          '-sourcepath',BUILD/'empty-sourcepath','-classpath',deps,'-d',output,source]
    write_json(HERE/('spec-'+label+'.json'), dict(schema='config-values-v9-direct-compiler-spec-v1',registeredUtc=now(),
        argv=[str(a) for a in argv], expandedArgfiles=[], source=identity(source), sourceOrder=[str(source)],
        orderedClasspath=[identity(deps)], expectedCompleteEmissions=[OWNER+'.class'], sourceCompilerIdentifierBridge='identity: no identifier/name/package changes',
        actualJdk=[identity(JDK/n) for n in ['bin/javac.exe','lib/modules','lib/ct.sym','release']],
        originalImplementationsForSelectedOwnersExcluded=True, authenticSharedCoordinatorReport=False))
    for p in [source, deps, ORACLE, ORIGINAL]: pin(p, label+' execution input', 'before-execution')
    code=command(label+'-target-javac',argv,(0,1))
    emitted=archive(label+'-raw-compiler', output)
    strict=None; strictcode=None
    if emitted:
        report=EVIDENCE/(label+'-strict-full.json')
        strictcode=command(label+'-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'oracle-helper','RecoveredClassVerifier',
            '--original',ORIGINAL,'--recompiled',output,'--output',report], (0,1,2))
        if report.exists(): strict=json.loads(report.read_text())
    write_json(EVIDENCE/(label+'-scope.json'), dict(compilerExit=code, strictExit=strictcode,
        emitted=emitted, expected=[OWNER+'.class'], completeEmissions=[r['entry'] for r in emitted]==[OWNER+'.class'],
        compilerSuccessful=code==0, strictReport=identity(report) if strict is not None else None,
        selectedResults=strict['results'] if strict is not None else [],
        noFailedCompilerPromotion=True, source=identity(source),sourceCompilerBridge=dict(identity=True, identifiersRenamed=[],namespaceChanges=[]),
        nativeStages=[dict(entry=r['entry'], stages=[dict(stage=s,sha256=r['sha256'],disposition='NOOP',reason='native javac output; operation unnecessary') for s in
            ['raw-javac','namespace-inverse','synthetic-name-restoration','captured-field-restoration','frame-stage','oracle-input']]) for r in emitted]))
    if strict is not None:
        print(json.dumps({k:v for k,v in strict.items() if k!='results' and not k.startswith('original_only')}))

def trial01():
    raw=pin(RAW/(OWNER+'.java'), 'hypothesis01 raw CFR byte version').decode('utf-8-sig')
    before=HERE/'sources-raw'/(OWNER+'.java')
    before.parent.mkdir(parents=True,exist_ok=True)
    before.write_bytes((RAW/(OWNER+'.java')).read_bytes())
    text=raw
    old='            Set<Object> set3;\n            Set<Object> set4 = set3 = set == null ? Set.of() : set;'
    assert text.count(old)==1
    text=text.replace(old,'            Set<T> set3 = set == null ? Set.of() : set;')
    for receiver,item in [('set','cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'),('set3','t2')]:
        old=('                ' if receiver=='set' else '                ')
        if receiver=='set':
            old=('                if (set.contains('+item+')) {\n                    set.remove('+item+');\n                    continue;\n                }\n                set.add('+item+');')
            new=('                if (set.contains('+item+')) {\n                    set.remove('+item+');\n                } else {\n                    set.add('+item+');\n                }')
        else:
            old=('                if (set3.contains(t2)) {\n                    set3.remove(t2);\n                    continue;\n                }\n                set3.add(t2);')
            new=('                if (set3.contains(t2)) {\n                    set3.remove(t2);\n                } else {\n                    set3.add(t2);\n                }')
        assert text.count(old)==1
        text=text.replace(old,new)
    source=HERE/'sources-trial01'/(OWNER+'.java')
    source.parent.mkdir(parents=True,exist_ok=True)
    assert not source.exists()
    source.write_text(text,encoding='utf-8',newline='\n')
    patch=''.join(difflib.unified_diff(raw.splitlines(keepends=True),text.splitlines(keepends=True),fromfile=str(before),tofile=str(source)))
    (EVIDENCE/'trial01-source.patch').write_text(patch,encoding='utf-8')
    write_json(EVIDENCE/'trial01-selection.json', dict(registeredUtc=now(), owner=OWNER, rawSource=identity(before),
        source=identity(source),compilerSource=identity(source), completeClosure=[OWNER+'.class'],
        hypothesis='Genuine JDK17 release17, remove CFR extra alias/incorrect generic local and restore witnessed if/else loop joins. Predict original instructions/maxima; remaining dead-local frame differences may require candidate-only existing pruner.',
        bytecodeWitness=identity(EVIDENCE/'commands/original-value-javap.stdout.log'),
        witnesses=[dict(lines=[331,427],fact='Generic helper Signature returns ImmutableSet<T>, local slot2 stores selected Set directly with no DUP/extra local; locals=5.'),
                   dict(lines=[228,293],fact='Category loop ifeq 78; remove jumps to join87, add branch falls through; no direct continue jump29.'),
                   dict(lines=[359,385],fact='Generic loop slot4 Object, remove goto95 and add fallthrough; join95 loops to46.')],
        identifiersRenamed=[], selectedToCompilerSourceByteIdentity=True, sourceParentDependency='java/lang/Object only',
        notKnownStoreFrame='Different owner and no LinkedHashSet/Set retag hypothesis', optionalSubsetUsed=False))
    run_target('trial01',source)

def inspect_adapter():
    for rel in ['fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',
                'fabric-mod/tools/deobfuscation/StackMapFrameAudit.java',
                'decompiled/roundtrip-candidates/config-values-v7/evidence/dependency-view.json']:
        data=pin(ROOT/rel,'adapter and original annotation donor provenance before read')
        if rel.endswith('.java'):
            print(rel)
            print(data.decode('utf-8-sig')[:14000])
        else: print(data.decode('utf-8-sig'))

def adapt01():
    source=ROOT/'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
    asmroot=ROOT/'fabric-mod/.gradle-user/caches/modules-2/files-2.1/org.ow2.asm'
    asm=[asmroot/p for p in [
        'asm/9.7.1/f0ed132a49244b042cd0e15702ab9f2ce3cc8436/asm-9.7.1.jar',
        'asm-tree/9.7.1/3a53139787663b139de76b627fca0084ab60d32c/asm-tree-9.7.1.jar',
        'asm-analysis/9.7.1/f97a3b319f0ed6a8cd944dc79060d3912a28985f/asm-analysis-9.7.1.jar']]
    for p in [source,*asm]: pin(p,'before candidate-only frame adaptation helper compile and execution')
    previous=json.loads((EVIDENCE/'trial01-strict-full.json').read_text())
    assert previous['selected']==1 and previous['mismatched']==1 and previous['unresolved']==0 and previous['errors']==[]
    differences=previous['results'][0]['differences']
    assert len(differences)==3 and all(d['fact'].endswith('/Code/StackMapTable') for d in differences)
    write_json(EVIDENCE/'adapt01-preregistered.json',dict(registeredUtc=now(), previousStrict=identity(EVIDENCE/'trial01-strict-full.json'),
        adapter=identity(source),dependencies=[identity(p) for p in asm],actualAsmVersion='9.7.1',
        hypothesis='The sole raw mismatch contains exactly three StackMapTable facts. Apply unchanged candidate-only liveness pruning with uniform compact encoding; no original input is passed to adapter.',
        targetCompilerInvocations=0, noConstantPoolInsertion=True, rejectionPolicy='Preserve native rejection/partials; no modified adapter or bypass',
        sourceCompilerBridge=json.loads((EVIDENCE/'trial01-selection.json').read_text()), externalGate='unchanged resolved-class-structure-v1'))
    helpercp=';'.join(str(p) for p in asm)
    command('compile-pruner-helper',[JDK/'bin/javac.exe','-proc:none','-g:none','--release','17','-cp',helpercp,'-d',BUILD/'pruner-helper',source])
    archive('pruner-helper',BUILD/'pruner-helper')
    cp=str(BUILD/'pruner-helper')+';'+helpercp
    raw=BUILD/'trial01/classes'
    original_input=identity(raw/(OWNER+'.class'))
    snapshot=BUILD/'adapt01-input.tsv'
    command('adapt01-snapshot',[JDK/'bin/java.exe','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',raw,'--report',snapshot])
    shutil.copyfile(snapshot,EVIDENCE/'adapt01-input.tsv')
    output=BUILD/'adapt01/classes'
    report=BUILD/'adapt01-native-audit.json'
    adaptercode=command('adapt01-pruner',[JDK/'bin/java.exe','-cp',cp,'PruneDeadFrameLocals','--input',raw,'--expect-input',snapshot,
        '--source',source,'--encoding','compact','--output',output,'--report',report],(0,2))
    if report.exists(): shutil.copyfile(report,EVIDENCE/'adapt01-native-audit.json')
    emitted=archive('adapt01-output',output) if output.exists() else []
    partials=[]
    for directory in sorted(BUILD.rglob('prune-private-*')):
        if directory.is_dir(): partials.append(dict(path=str(directory),entries=archive('adapt01-rejected-private-'+str(len(partials)),directory)))
    strictcode=None; strict=None
    if adaptercode==0:
        strictpath=EVIDENCE/'adapt01-strict-full.json'
        strictcode=command('adapt01-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'oracle-helper','RecoveredClassVerifier',
            '--original',ORIGINAL,'--recompiled',output,'--output',strictpath],(0,1,2))
        if strictpath.exists(): strict=json.loads(strictpath.read_text())
    assert identity(raw/(OWNER+'.class'))==original_input
    write_json(EVIDENCE/'adapt01-scope.json',dict(adapterExit=adaptercode,strictExit=strictcode,emitted=emitted,partialStaging=partials,
        strictReport=identity(strictpath) if strict is not None else None,selectedResults=strict['results'] if strict else [],
        fullSourceClosure=[OWNER+'.class'],rawCandidateUnchanged=True,
        stages=[dict(entry=r['entry'],rawCompilerSha256=original_input['sha256'],namespaceInverse=dict(status='NOOP',sha256=original_input['sha256']),
            syntheticNames=dict(status='NOOP',sha256=original_input['sha256']),capturedFields=dict(status='NOOP',sha256=original_input['sha256']),
            framePruning=dict(status='TRANSFORMED' if r['sha256']!=original_input['sha256'] else 'NOOP',sha256=r['sha256'],nativeAudit=str(EVIDENCE/'adapt01-native-audit.json')),
            oracleInputSha256=r['sha256']) for r in emitted],
        accepted=adaptercode==0 and strictcode==0 and len(emitted)==1, classification='adapted only; never ordinary'))
    print(json.dumps({k:v for k,v in strict.items() if k!='results' and not k.startswith('original_only')})) if strict else None
    command('trial01-candidate-javap',[JDK/'bin/javap.exe','-v','-p','-c','-s','-classpath',raw,OWNER.replace('/','.')])
    if adaptercode==0:
        command('adapt01-candidate-javap',[JDK/'bin/javap.exe','-v','-p','-c','-s','-classpath',output,OWNER.replace('/','.')])

if __name__ == '__main__':
    action=sys.argv[1]
    if action in ['inspect','witnesses','declarations','prepare']:
        globals()[action]()
    else:
        snapshot=EVIDENCE/'runner-snapshots'/(action+'-run.py')
        snapshot.parent.mkdir(parents=True,exist_ok=True)
        assert not snapshot.exists()
        shutil.copyfile(__file__,snapshot)
        write_json(EVIDENCE/'wrappers'/(action+'.started.json'),dict(argv=[sys.executable,'-B',str(Path(__file__).resolve()),action],startedUtc=now(),runner=identity(snapshot)))
        try:
            globals()[action]()
        except BaseException:
            write_json(EVIDENCE/'wrappers'/(action+'.failed.json'),dict(endedUtc=now(),traceback=traceback.format_exc(),exit=1))
            raise
        write_json(EVIDENCE/'wrappers'/(action+'.finished.json'),dict(endedUtc=now(),exit=0))
