"""Bounded static HUD recovery, assignment 5/15. Never imports client code."""
from pathlib import Path
import datetime, hashlib, json, os, subprocess, sys, time, zipfile
import re, struct, difflib, shutil

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/hud-modules-v9'
EVIDENCE = OWN / 'evidence'
PYTHON = Path(sys.executable)

def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def save(path, value):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')

def pin(path, role='consumed static input', timing='before-content-use'):
    path = Path(path)
    if not path.is_absolute():
        path = ROOT / path
    resolved = path.resolve(strict=True)
    data = resolved.read_bytes()
    item = dict(observedUtc=now(), suppliedPath=str(path), resolvedPath=str(resolved),
                sha256=sha(data), length=len(data), role=role, timingCategory=timing)
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    with (EVIDENCE / 'pins.jsonl').open('a', encoding='utf-8') as f:
        f.write(json.dumps(item, ensure_ascii=False) + '\n')
    return data

def read(path, role='consumed static input'):
    return pin(path, role).decode('utf-8-sig')

def invoke(label, argv, role, inputs=()):
    commanddir = EVIDENCE / 'commands'
    commanddir.mkdir(parents=True, exist_ok=True)
    output = commanddir / label
    if output.with_suffix('.json').exists():
        raise RuntimeError('Refuse replay of completed invocation: ' + label)
    executable = Path(argv[0]).resolve(strict=True)
    revisions = EVIDENCE / 'driver-revisions'
    revisions.mkdir(parents=True, exist_ok=True)
    current = Path(__file__).read_bytes()
    snapshot = revisions / (sha(current) + '.py')
    if not snapshot.exists():
        snapshot.write_bytes(current)
    pin(executable, 'native executable', 'before-this-invocation')
    for path in inputs:
        pin(path, 'invocation input', 'before-this-invocation')
    start, tick = now(), time.perf_counter()
    p = subprocess.run([str(x) for x in argv], cwd=ROOT, capture_output=True)
    end, elapsed = now(), time.perf_counter() - tick
    output.with_suffix('.stdout.txt').write_bytes(p.stdout)
    output.with_suffix('.stderr.txt').write_bytes(p.stderr)
    receipt = dict(label=label, role=role, executable=str(executable), argv=[str(x) for x in argv],
                   cwd=str(ROOT), expandedArgfiles=[], startUtc=start, finishUtc=end,
                   elapsedSeconds=elapsed, exitCode=p.returncode, childExitKnown=True,
                   stdoutSha256=sha(p.stdout), stderrSha256=sha(p.stderr),
                   driverSha256=sha(Path(__file__).read_bytes()))
    save(output.with_suffix('.json'), receipt)
    print(json.dumps(dict(label=label, exitCode=p.returncode, elapsedSeconds=elapsed)), flush=True)
    return p

J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA, JAVAC, JAVAP = J21/'bin/java.exe', J17/'bin/javac.exe', J17/'bin/javap.exe'
TOOLDIR = ROOT/'fabric-mod/tools/deobfuscation'
TOOLS = [TOOLDIR/(n+'.java') for n in ['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]
TOOLS += [ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
ASMDEPS = [ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar']]
CP = ';'.join(str(p) for p in [BUILD/'tools',*ASMDEPS])
ACTIVE = ['2d-items','audio-subtitles']

def checked_zip(path):
    z = zipfile.ZipFile(path)
    names = z.namelist()
    assert len(names) == len(set(names)), 'duplicate entries'
    classes = [n for n in names if n.endswith('.class')]
    assert len(classes) == len({n.casefold() for n in classes}), 'ambiguous class case'
    assert not any(n.startswith('META-INF/versions/') and n.endswith('.class') for n in names), 'multi-release classes'
    assert not any(n.startswith('/') or '..' in n.split('/') or '\\' in n for n in names), 'unsafe path'
    return z

def rec(path):
    path = Path(path)
    return dict(path=str(path.resolve()),sha256=sha(path.read_bytes()),length=path.stat().st_size)

def selected():
    return [r for r in json.loads((EVIDENCE/'reconnaissance.json').read_text()) if r['module'] in ACTIVE]

def init():
    assert not BUILD.exists()
    BUILD.mkdir(parents=True)
    for path in [*TOOLS,*ASMDEPS]:
        pin(path)
    for jdk in [J17,J21]:
        for part in ['bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','release']:
            pin(jdk/part, 'exact installed JDK implementation/platform', 'before-first-native-tool-use')
    reservations=json.loads(read('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'))
    with checked_zip(ROOT/'lunar-original.jar') as z:
        rows=[]
        for row in selected():
            owner=row['owner']
            closure=sorted(n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert owner not in reservations['reserved_owners']
            reserved={r['entry'] if isinstance(r,dict) else r for r in reservations['reserved_entries']}
            assert not set(closure)&reserved
            row['originalClosure']=[dict(entry=n,sha256=sha(z.read(n)),length=len(z.read(n))) for n in closure]
            rows.append(row)
        save(EVIDENCE/'selection.json',dict(selected=rows,baseline=reservations['confirmed'],allDisjointFromReservations=True,
            materialHypothesisBudget=3,optionalPreregisteredSubsetBudget=1,
            exclusions=['v8 HurtCam','v8 HitColor','v8 Momentum','v8 ReachDisplay','FPS','Coordinates','Combo','Playtime'],
            claim='Complete implementation source closures only; no runtime or behavioral assertion.'))
    assert invoke('01-java-version',[JAVA,'-version'],'tool runtime version').returncode==0
    assert invoke('02-javac-version',[JAVAC,'-version'],'target compiler version').returncode==0
    assert invoke('03-tools-compile',[JAVAC,'--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',';'.join(map(str,ASMDEPS)),'-d',BUILD/'tools',*TOOLS],
        'helper compiler',[*TOOLS,*ASMDEPS]).returncode==0
    owners=[]
    for row in rows:
        owners.extend(r['entry'][:-6].replace('/','.') for r in row['originalClosure'])
    assert invoke('04-original-selected-javap',[JAVAP,'-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',*owners],
        'static original bytecode witness',[ROOT/'lunar-original.jar']).returncode==0
    print('Selected complete closure',sum(len(r['originalClosure']) for r in rows))

def bootstrap():
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    late = ['decompiled/roundtrip-candidates/cycle-v9-coordination/README.md',
            'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
            '.gitignore']
    for path in late:
        pin(path, 'mandatory coordination / ignore evidence', 'late-first-read-pin: already read before this durable log')
    early = ['fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',
             'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md',
             'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v7.md',
             'decompiled/roundtrip-candidates/hud-modules-v8/RESULT.md',
             'decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/RESULT.md',
             'decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md',
             'fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1',
             'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',
             'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
             'render-name-map.json', 'lunar-original.jar']
    for path in early:
        pin(path, 'previously shell-pinned input; initial receipts in session history',
            'before-substantive-read shell observation; durable-reobservation')
    save(EVIDENCE / 'setup-failures.json', [dict(
        label='setup-powershell-01', exitCode=1, childExitKnown=True,
        role='read-only pin-discovery wrapper', occurredBefore='first durable Python driver invocation',
        timestamps='unavailable, not reconstructed',
        error='PowerShell ParserError: foreach statement piped directly to ConvertTo-Json; no inputs read and no writes',
        rawOutput='ParserError: An empty pipe element is not allowed. Localized renderer output retained in session history.',
        correction='Use Python pin() for subsequent inputs; do not repeat old compiler or oracle work.')])
    pin(PYTHON, 'actual Python interpreter', 'after-only-environment: running bootstrap before first durable executable hash')
    print(json.dumps({'root': str(ROOT), 'python': str(PYTHON), 'utc': now()}))

if __name__ == '__main__':
    if (OWN/'inventory.json').exists():
        raise RuntimeError('Scope is sealed')
    if len(sys.argv) == 2 and sys.argv[1] == 'bootstrap':
        bootstrap()
    elif len(sys.argv) == 2 and sys.argv[1] == 'init':
        init()
