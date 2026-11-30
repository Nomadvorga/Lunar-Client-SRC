from support import *
import shutil, struct

JDK = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVAC = JDK / 'bin/javac.exe'
JAVA = JDK / 'bin/java.exe'
JAVAP = JDK / 'bin/javap.exe'
ORIGINAL = ROOT / 'lunar-original.jar'
VERIFIER = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
BASE = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/'
GUI = BASE + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/'
OWNERS = [
    BASE + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    GUI + 'RRHICHRIRRRCORIIIOICHIOIROCCRO',
    GUI + 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH',
]
SOURCES = [OWN / 'sources' / (o + '.java') for o in OWNERS]
EXPECTED = sorted(o + '.class' for o in OWNERS)

def setup():
    assert not BUILD.exists(), 'Fresh build prefix required'
    BUILD.mkdir(parents=True)
    for name in ['empty-classpath', 'empty-sourcepath', 'tools', 'h1-raw']:
        (BUILD / name).mkdir()
    expected = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert pin(ORIGINAL, 'original archive before central directory or class read')['sha256'] == expected
    assert pin(VERIFIER, 'unchanged frozen oracle source')['sha256'] == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    # Every installed JDK file is pinned before any Java executable is invoked.
    jdk_paths = [p for p in sorted(JDK.rglob('*')) if p.is_file()]
    for p in jdk_paths:
        pin(p, 'installed JDK 17 compilation/static inspection/oracle execution context', 'before-JDK-execution')
    pin(sys.executable, 'Python executable (additional observation)', 'current-only-after-initial-survey-execution')
    for p in [pathlib.Path(sys.base_prefix) / 'python312.dll', pathlib.Path(sys.base_prefix) / 'python3.dll']:
        pin(p, 'Python runtime library', 'current-only-after-initial-survey-execution')
    reservation = json.loads(read(ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json', 'selection reservation validation'))
    reserved = set(reservation['reserved_owners'])
    for field in ['confirmed_entries', 'reserved_entries']:
        for row in reservation[field]:
            entry = row if isinstance(row, str) else row['entry']
            reserved.add(entry.removesuffix('.class').split('$')[0])
    # The whole pending GLFW outer/nested closure is explicitly reserved even if absent from the aggregate JSON.
    pending_glfw = 'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    reserved.add(pending_glfw)
    assert not set(OWNERS) & reserved
    source_rows = []
    for owner, dest in zip(OWNERS, SOURCES):
        src = ROOT / 'decompiled/render-complete/raw' / (owner + '.java')
        p = pin(src, 'selected unchanged raw source before snapshot')
        data = src.read_bytes()
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(data)
        exact_input = OWN / 'compiler-inputs/h1' / (owner + '.java')
        exact_input.parent.mkdir(parents=True, exist_ok=True)
        exact_input.write_bytes(data)
        assert dest.read_bytes() == exact_input.read_bytes() == data
        source_rows.append(dict(owner=owner, originalSource=p, finalSource=rel(dest), compilerInput=rel(exact_input),
                                sourceSha256=sha(data), compilerInputSha256=sha(data),
                                changes=[], identifierBridge=[], ordinaryEligibility='unchanged source and unadapted javac bytes required'))
    closure = []
    with zipfile.ZipFile(ORIGINAL) as z:
        names = [i.filename for i in z.infolist()]
        classes = [n for n in names if n.endswith('.class')]
        assert len(classes) == len(set(classes))
        assert len(classes) == len(set(n.casefold() for n in classes))
        for owner in OWNERS:
            selected = sorted(n for n in classes if n == owner + '.class' or n.startswith(owner + '$'))
            assert selected == [owner + '.class']
            assert not any(n.startswith('META-INF/versions/') and n.endswith('/' + owner + '.class') for n in classes)
            for entry in selected:
                data = z.read(entry)
                assert struct.unpack('>H', data[6:8])[0] == 61
                closure.append(dict(owner=owner, entry=entry, originalSha256=sha(data), bytes=len(data), major=61))
    selection = dict(schema='input-controls-v9-preregistered-selection-v1', registeredAtUtc=now(),
        hypothesis='H1: unchanged three complete CFR input-state/title/Controls source units; installed javac 17 --release 17',
        evidence='source signatures are primitive/java.util.Optional only; Controls parent included as source; original class major 61',
        expectedEntries=EXPECTED, originalClosures=closure, sourceUnits=source_rows,
        dependencies=[], classpath=[str(BUILD / 'empty-classpath')],
        dependencyClosure='No non-JDK referenced symbols; selected source parent is included; no original donor classes on classpath',
        reservedIntersection=[], pendingGlfwOwnerExcluded=pending_glfw,
        counts=dict(materialTargetHypotheses=1, maximumHypotheses=3, optionalSubsetPreregistered=False),
        baseline=dict(ordinary=254, adaptedExcludingOrdinary=199, union=453, readiness='UNKNOWN'),
        historical92HolderExclusion='Selected com/moonsworth bridge interfaces are namespace-disjoint from historical Apollo holders',
        sourceNamespaceChanges=[], memberNameChanges=[], sourcePatches=[], donorEntries=[],
        noClientExecution=True, frozenPolicy='resolved-class-structure-v1')
    write(OWN / 'selection.json', selection)
    write(EVID / 'environment.json', dict(pythonExecutable=sys.executable, pythonVersion=sys.version,
        pythonPrefix=sys.base_prefix, java=str(JAVA), javac=str(JAVAC), javap=str(JAVAP),
        pinnedJdkFiles=len(jdk_paths), sourcepath=str(BUILD / 'empty-sourcepath'),
        compileClasspath=[str(BUILD / 'empty-classpath')], compileDonorEntries=0,
        argfiles=[], actualShell='Windows PowerShell pwsh', clientExecution=False))
    cmd('01-javac-version', [JAVAC, '-version'], 'installed compiler version', [JAVAC, JDK / 'release'])
    cmd('02-java-version', [JAVA, '-version'], 'installed tool JVM version', [JAVA, JDK / 'release'])
    r = cmd('03-compile-frozen-oracle', [JAVAC, '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
        '--release', '17', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', BUILD / 'empty-classpath',
        '-d', BUILD / 'tools', VERIFIER], 'offline frozen-tool compilation', [JAVAC, VERIFIER])
    assert r['exitCode'] == 0
    for i, owner in enumerate(OWNERS):
        r = cmd('04-original-javap-' + str(i + 1), [JAVAP, '-v', '-p', '-c', '-s', '-classpath', ORIGINAL, owner.replace('/', '.')],
                'original static disassembly (no target class loading)', [JAVAP, ORIGINAL])
        assert r['exitCode'] == 0
    print('Registered', len(OWNERS), 'complete single-class units; zero donors', flush=True)

def trial():
    s = json.loads((OWN / 'selection.json').read_text(encoding='utf-8'))
    assert s['expectedEntries'] == EXPECTED
    exact = [OWN / 'compiler-inputs/h1' / (o + '.java') for o in OWNERS]
    for p, row in zip(exact, s['sourceUnits']):
        assert sha(p.read_bytes()) == row['compilerInputSha256']
    r = cmd('05-h1-target-compile', [JAVAC, '-J-Xmx768m', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
        '--release', '17', '-sourcepath', BUILD / 'empty-sourcepath', '-classpath', BUILD / 'empty-classpath',
        '-d', BUILD / 'h1-raw'] + exact, 'target source compilation H1', [JAVAC, OWN / 'selection.json'] + exact)
    emitted = []
    for p in sorted((BUILD / 'h1-raw').rglob('*')):
        if p.is_file():
            b = p.read_bytes()
            emitted.append(dict(entry=p.relative_to(BUILD / 'h1-raw').as_posix(), bytes=len(b), sha256=sha(b)))
    write(EVID / 'h1-complete-emitted-inventory.json', dict(compilerExit=r['exitCode'], files=emitted,
          expectedEntries=EXPECTED, emittedExactClosure=[e['entry'] for e in emitted] == EXPECTED))
    archive_dir(BUILD / 'h1-raw', OWN / 'archives/h1-all-emitted.jar')
    assert r['exitCode'] == 0
    assert [e['entry'] for e in emitted] == EXPECTED
    tool_inputs = sorted((BUILD / 'tools').rglob('*.class'))
    r = cmd('06-h1-raw-strict', [JAVA, '-Xmx768m', '-cp', BUILD / 'tools', 'RecoveredClassVerifier',
        '--original', ORIGINAL, '--recompiled', BUILD / 'h1-raw', '--output', EVID / 'h1-raw-strict-full.json'],
        'unchanged strict oracle H1 complete emitted scope', [JAVA, ORIGINAL, VERIFIER] + tool_inputs + sorted((BUILD / 'h1-raw').rglob('*.class')))
    report = json.loads((EVID / 'h1-raw-strict-full.json').read_text(encoding='utf-8'))
    write(EVID / 'h1-strict-observation.json', dict(exitCode=r['exitCode'], topLevelKeys=list(report),
          reportSha256=sha((EVID / 'h1-raw-strict-full.json').read_bytes())))
    print(json.dumps({k:v for k,v in report.items() if not isinstance(v, list)}, indent=2), flush=True)
    for i, owner in enumerate(OWNERS):
        r = cmd('07-candidate-javap-' + str(i + 1), [JAVAP, '-v', '-p', '-c', '-s', '-classpath', BUILD / 'h1-raw', owner.replace('/', '.')],
                'candidate static disassembly (no target class loading)', [JAVAP, BUILD / 'h1-raw' / (owner + '.class')])
        assert r['exitCode'] == 0

if __name__ == '__main__':
    try:
        {'setup': setup, 'trial': trial}[sys.argv[1]]()
    except BaseException as e:
        failure = EVID / ('runner-failure-' + sys.argv[1] + '-' + now().replace(':', '-') + '.json')
        import traceback
        write(failure, dict(error=repr(e), traceback=traceback.format_exc(), argv=sys.argv, observedAtUtc=now()))
        raise
