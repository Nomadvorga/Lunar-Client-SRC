"""Task-owned bounded offline Direction NORMAL compilation probe."""
import collections
import datetime
import difflib
import hashlib
import json
import pathlib
import re
import struct
import subprocess
import sys
import traceback
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/agent45-wave3/05-hud-module-batch/normal-namespace'
EV = OWN / 'evidence/normal-namespace'
JAR = ROOT / 'lunar-original.jar'
J17 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
BASE = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/'
SIMPLE = BASE + 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
MARKER = BASE + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
MODULE = BASE + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
SELECTED = BASE + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
TOOLDIR = ROOT / 'fabric-mod/tools/deobfuscation'
TOOLS = [TOOLDIR / (n + '.java') for n in ['RecoveredClassVerifier', 'CompilationNamespaceView']]
HISTORICAL_VERIFIER = ROOT / 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java'
ASM = [ROOT / 'decompiled/roundtrip-candidates/hud-editor-v5/dependencies' / n for n in ['asm-9.8.jar', 'asm-commons-9.8.jar', 'asm-tree-9.8.jar']]
EXTRA_CP = [
    ROOT / 'decompiled/roundtrip-candidates/client-values-v9/evidence/dependencies/genuine-annotations.jar',
    ROOT / 'decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar',
]


def sha(b):
    return hashlib.sha256(b).hexdigest()


def rel(p):
    p = pathlib.Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def record(p):
    p = pathlib.Path(p)
    b = p.read_bytes()
    return {'path': rel(p), 'sha256': sha(b), 'bytes': len(b)}


def put(p, value):
    p = pathlib.Path(p)
    assert p.is_relative_to(OWN) or p.is_relative_to(BUILD), p
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('xb') as f:
        f.write(value.encode('utf-8') if isinstance(value, str) else value)


def save(p, value):
    put(p, json.dumps(value, indent=2, ensure_ascii=True) + '\n')


def load(p):
    return json.loads(pathlib.Path(p).read_text(encoding='utf-8-sig'))


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def run(label, exe, args, inputs=(), allowed=(0,)):
    stem = EV / 'commands' / label
    assert not stem.with_suffix('.command.json').exists(), 'refuse replay'
    cmd = [str(exe), *map(str, args)]
    save(stem.with_suffix('.command.json'), {
        'cwd': rel(ROOT), 'argv': cmd, 'executable': record(exe),
        'inputs': [record(p) for p in inputs], 'driver': record(__file__),
        'startedUtc': now(), 'targetClassesLoadedOrExecuted': False,
    })
    r = subprocess.run(cmd, cwd=ROOT, capture_output=True, timeout=180)
    put(stem.with_suffix('.stdout.log'), r.stdout)
    put(stem.with_suffix('.stderr.log'), r.stderr)
    save(stem.with_suffix('.result.json'), {
        'exitCode': r.returncode, 'finishedUtc': now(),
        'stdout': record(stem.with_suffix('.stdout.log')),
        'stderr': record(stem.with_suffix('.stderr.log')),
    })
    print(label, 'exit', r.returncode, flush=True)
    assert r.returncode in allowed, r.stderr.decode('utf-8', 'replace')
    return r.returncode


def rows(manifest):
    for key in ['classes', 'accepted', 'entries', 'rows']:
        if isinstance(manifest.get(key), list):
            return manifest[key]
    raise ValueError('unknown admission manifest shape')


def admission_inventory():
    pinned = []
    basep = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'
    base = load(basep)
    admitted = {r['entry'] for r in rows(base)}
    assert len(admitted) == 502
    pinned.append(record(basep))
    v9p = ROOT / 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json'
    v9 = load(v9p)
    assert sha(basep.read_bytes()) == v9['baseline']['sha256']
    pinned.append(record(v9p))
    manifests = list(v9['contributions'])
    lastp = v9p
    for i in range(1, 17):
        p = ROOT / f'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{i:03}.json'
        a = load(p)
        assert a['previous']['path'] == rel(lastp)
        assert a['previous']['sha256'] == sha(lastp.read_bytes())
        manifests.append(a['contribution'])
        pinned.append(record(p))
        lastp = p
    for contribution in manifests:
        p = ROOT / contribution['path']
        if 'sha256' in contribution:
            assert contribution['sha256'] == sha(p.read_bytes())
        r = rows(load(p))
        entries = {x['entry'] if isinstance(x, dict) else x for x in r}
        assert not entries & admitted, (p, entries & admitted)
        assert len(entries) == contribution['new_ordinary'] + contribution['new_adapted']
        admitted.update(entries)
        pinned.append(record(p))
    assert len(admitted) == 663
    return admitted, pinned


def class_info(b):
    """Local declaration-only parser, following prior hud-modules-v7/work.py.

    Also exposes constant-pool class roots, without interpreting/executing Code.
    The JDK disassembler and unchanged strict verifier remain independent oracles.
    """
    assert b[:4] == b'\xca\xfe\xba\xbe'
    p = 8

    def u1():
        nonlocal p
        x = b[p]
        p += 1
        return x

    def u2():
        nonlocal p
        x = struct.unpack_from('>H', b, p)[0]
        p += 2
        return x

    def u4():
        nonlocal p
        x = struct.unpack_from('>I', b, p)[0]
        p += 4
        return x

    n = u2()
    cp = [None] * n
    tags = [0] * n
    i = 1
    while i < n:
        t = u1()
        tags[i] = t
        if t == 1:
            size = u2()
            cp[i] = b[p:p+size].decode('utf-8', 'replace')
            p += size
        elif t in (3, 4):
            p += 4
        elif t in (5, 6):
            p += 8
            i += 1
        elif t in (7, 8, 16, 19, 20):
            cp[i] = u2()
        elif t in (9, 10, 11, 12, 17, 18):
            p += 4
        elif t == 15:
            p += 3
        else:
            raise ValueError(t)
        i += 1
    u2()
    owner = cp[cp[u2()]]
    sup = u2()
    refs = set()
    if sup:
        refs.add(cp[cp[sup]])
    for _ in range(u2()):
        refs.add(cp[cp[u2()]])

    def types(s):
        refs.update(re.findall(r'L([^;<:]+)', s))

    def attrs():
        nonlocal p
        for _ in range(u2()):
            name = cp[u2()]
            size = u4()
            start = p
            if name == 'Signature':
                types(cp[u2()])
            elif name == 'Exceptions':
                for _ in range(u2()):
                    refs.add(cp[cp[u2()]])
            elif name == 'NestHost':
                refs.add(cp[cp[u2()]])
            p = start + size

    for _ in range(2):
        for _ in range(u2()):
            u2()
            u2()
            types(cp[u2()])
            attrs()
    attrs()
    assert p == len(b)
    # A nested declaration needs its enclosing lookup declaration too.
    if '$' in owner:
        refs.add(owner.rsplit('$', 1)[0])
    poolrefs = {cp[cp[i]] for i, t in enumerate(tags) if t == 7}
    return owner, refs, poolrefs


def inspect():
    assert not (EV / 'selection.json').exists()
    admitted, pins = admission_inventory()
    assert sha(JAR.read_bytes()) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS[0].read_bytes()) == '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
    with zipfile.ZipFile(JAR) as z:
        names = z.namelist()
        assert len(names) == len(set(names))
        candidates = []
        for owner in [SIMPLE, MARKER]:
            closure = sorted(n for n in names if n == owner + '.class' or n.startswith(owner + '$') and n.endswith('.class'))
            candidates.append({'owner': owner, 'closure': [{'entry': n, 'sha256': sha(z.read(n))} for n in closure],
                               'admittedOverlap': sorted(set(closure) & admitted)})
        assert candidates[0]['admittedOverlap'] == []
        assert len(candidates[0]['closure']) == 1
    for kind in ['raw', 'readable']:
        p = ROOT / ('decompiled/render-complete/' + kind) / (SELECTED + '.java')
        put(OWN / 'source-inputs' / kind / (SELECTED + '.java'), p.read_bytes())
        pins.append(record(p))
    prior = [
        'hud-modules-v7/RESULT.md', 'hud-modules-v8/RESULT.md', 'hud-modules-v9/RESULT.md',
        'hud-modules-v10/RESULT.md', 'hud-modules-extensions-v11-retry/RESULT.md',
        'hud-modules-v7/work.py',
    ]
    pins += [record(ROOT / 'decompiled/roundtrip-candidates' / p) for p in prior]
    pins += [record(p) for p in [JAR, *TOOLS, *ASM]]
    for j in [J17, J21]:
        pins += [record(j / p) for p in ['bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'lib/modules', 'lib/ct.sym', 'release']]
    save(EV / 'selection.json', {
        'schema': 'task04-direction-selection-v1', 'baseline': {'ordinary': 331, 'adapted': 332, 'union': len(admitted)},
        'selectedOwner': SELECTED, 'candidates': candidates,
        'excluded': ['Coordinates', 'F3', 'all already admitted identities'],
        'priorEvidenceRead': prior,
        'priorDisposition': 'No selected Direction owner in inspected admission manifests or top-level prior proposal references; prior HUD work documents namespace and dependency boundaries.',
    })
    save(EV / 'protected-before.json', {'timing': 'After disclosed orientation reads; before target compiler, disassembler, adapters and oracle.', 'files': pins})
    run('01-java-version', J21 / 'bin/java.exe', ['-version'])
    run('02-javac-version', J17 / 'bin/javac.exe', ['-version'])
    run('03-original-javap', J21 / 'bin/javap.exe', ['-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', JAR, SELECTED.replace('/', '.'), MODULE.replace('/', '.')], [JAR])
    print('Selected unadmitted SIMPLE owner; baseline=663; closure=1', flush=True)


def setup():
    BUILD.mkdir(parents=True, exist_ok=True)
    source = ROOT / 'decompiled/render-complete/readable' / (SELECTED + '.java')
    text = source.read_text(encoding='utf-8')
    with zipfile.ZipFile(JAR) as z:
        owners = {n[:-6] for n in z.namelist() if n.endswith('.class') and not n.startswith('META-INF/')}
        canonical = {o.replace('/', '.').replace('$', '.'): o for o in owners}
        roots = set(class_info(z.read(SELECTED + '.class'))[2]) - {SELECTED}
        token_re = r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*'
        for token in re.findall(token_re, text):
            while '.' in token:
                if token in canonical:
                    roots.add(canonical[token])
                    break
                token = token.rsplit('.', 1)[0]
        roots.discard(SELECTED)
        prefixes = sorted({o for r in roots for o in owners if r.startswith(o + '/')})
        aliases = [{'original': o, 'temporary': 'recovery/task04/c' + str(i) + '/' + o.rsplit('/', 1)[-1],
                    'originalClassSha256': sha(z.read(o + '.class'))} for i, o in enumerate(prefixes)]
        # Bounded declaration expansion: implementations are binary dependencies,
        # not new source recovery. No Code traversal or full-JAR regeneration.
        chosen, edges, unresolved = {}, {}, set()
        queue = collections.deque((o, 0) for o in sorted(roots | set(prefixes)))
        while queue:
            owner, depth = queue.popleft()
            if owner in chosen or owner == SELECTED:
                continue
            if owner not in owners:
                unresolved.add(owner)
                continue
            b = z.read(owner + '.class')
            actual, refs, _ = class_info(b)
            assert actual == owner
            chosen[owner] = b
            edges[owner] = {'depth': depth, 'refs': sorted(refs)}
            if depth < 2:
                queue.extend((r, depth + 1) for r in sorted(refs))
            assert len(chosen) <= 3000, 'bounded declaration scope exceeded'
        config = {'schemaVersion': 1, 'originalJarSha256': sha(JAR.read_bytes()), 'aliases': aliases, 'visibility': [],
                  'classEntries': sorted(o + '.class' for o in chosen)}
        save(OWN / 'namespace.json', config)
        save(EV / 'dependency-selection.json', {
            'roots': sorted(roots), 'maxDeclarationDepth': 2, 'selectedCount': len(chosen),
            'selectedOriginalExcluded': SELECTED + '.class' not in config['classEntries'],
            'source': record(JAR), 'externalOrMissing': sorted(unresolved),
            'classes': [{'entry': o + '.class', 'sha256': sha(b), **edges[o]} for o, b in sorted(chosen.items())],
            'qualification': 'Bounded lookup view; not complete runtime dependency closure. Unresolved deeper lookup may cause a precise compiler failure.',
        })
    mapping = {a['original']: a['temporary'] for a in aliases}

    def substitute(m):
        whole = token = m[0]
        while '.' in token:
            if token in canonical:
                owner = canonical[token]
                return mapping[owner].replace('/', '.').replace('$', '.') + whole[len(token):] if owner in mapping else whole
            token = token.rsplit('.', 1)[0]
        return whole

    out = '\n'.join(line if line.lstrip().startswith('package ') else re.sub(token_re, substitute, line) for line in text.split('\n'))
    target = OWN / 'sources-01' / (SELECTED + '.java')
    put(target, out)
    save(EV / 'source-repairs-01.json', {'upstream': record(source), 'candidate': record(target),
        'description': 'Only exact, reversible dependency type aliases where a genuine class masks a descendant package. No body, identity, descriptor or constant edits.',
        'aliases': aliases, 'diff': ''.join(difflib.unified_diff(text.splitlines(True), out.splitlines(True), fromfile='readable', tofile='sources-01'))})
    asmcp = ';'.join(map(str, ASM))
    run('04-compile-tools', J17 / 'bin/javac.exe', ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-classpath', asmcp, '-d', BUILD / 'tools', *TOOLS], [*TOOLS, *ASM])
    cp = str(BUILD / 'tools') + ';' + asmcp
    run('05-namespace-view', J21 / 'bin/java.exe', ['-Xmx512m', '-cp', cp, 'CompilationNamespaceView', 'build-view', '--config', OWN / 'namespace.json', '--input', JAR, '--output', BUILD / 'namespace-01', '--tool-source', TOOLS[1]], [OWN / 'namespace.json', JAR, *TOOLS, *ASM])
    print('Dependency entries', len(chosen), 'aliases', len(aliases), flush=True)


def expand_view():
    config = load(OWN / 'namespace.json')
    existing = {e[:-6] for e in config['classEntries']}
    roots = [
        'com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR',
        'com/moonsworth/lunar/client/util/CCCCROOICIHRIRRCOOHHRROHOHOOIH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
        'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
    ]
    added = {}
    with zipfile.ZipFile(JAR) as z:
        available = {n[:-6] for n in z.namelist() if n.endswith('.class')}
        queue = collections.deque((o, 0) for o in roots)
        while queue:
            owner, depth = queue.popleft()
            if owner in added or owner == SELECTED or owner not in available:
                continue
            b = z.read(owner + '.class')
            actual, refs, _ = class_info(b)
            assert owner == actual
            added[owner] = {'depth': depth, 'sha256': sha(b), 'refs': sorted(refs)}
            if depth < 2:
                queue.extend((r, depth + 1) for r in sorted(refs))
            assert len(added) + len(existing) < 3000
    config['classEntries'] = sorted(o + '.class' for o in existing | set(added))
    save(OWN / 'namespace-02.json', config)
    save(EV / 'dependency-expansion-02.json', {
        'basis': record(EV / 'commands/trial-01-compile.stderr.log'),
        'sourceChanged': False, 'roots': roots, 'declarationDepth': 2,
        'previousCount': len(existing), 'newCount': len(config['classEntries']),
        'newEntries': [{'entry': o + '.class', **a} for o, a in sorted(added.items()) if o not in existing],
        'selectedOriginalExcluded': SELECTED + '.class' not in config['classEntries'],
    })
    cp = str(BUILD / 'tools') + ';' + ';'.join(map(str, ASM))
    run('06-namespace-view-02', J21 / 'bin/java.exe', ['-Xmx512m', '-cp', cp, 'CompilationNamespaceView', 'build-view', '--config', OWN / 'namespace-02.json', '--input', JAR, '--output', BUILD / 'namespace-02', '--tool-source', TOOLS[1]], [OWN / 'namespace-02.json', JAR, TOOLS[1], *ASM])
    print('Expanded dependency entries', len(config['classEntries']), flush=True)


def compile_trial(trial, source_dir, view_dir, config_name='namespace.json'):
    dest = BUILD / trial
    assert not dest.exists()
    (dest / 'raw').mkdir(parents=True)
    (dest / 'empty-sourcepath').mkdir()
    source = OWN / source_dir / (SELECTED + '.java')
    view = BUILD / view_dir / 'view.jar'
    with zipfile.ZipFile(view) as z:
        assert SELECTED + '.class' not in z.namelist()
    put(EV / trial / 'compiler-input.java', source.read_bytes())
    classpath = ';'.join(map(str, [view, *EXTRA_CP]))
    code = run(trial + '-compile', J17 / 'bin/javac.exe', ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-XDdeduplicateLambdas=false', '-sourcepath', dest / 'empty-sourcepath', '-classpath', classpath, '-d', dest / 'raw', source], [source, view, *EXTRA_CP], allowed=(0, 1))
    emitted = sorted((dest / 'raw').rglob('*.class'))
    save(EV / trial / 'emitted.json', {'compilerExit': code, 'classes': [{'entry': p.relative_to(dest / 'raw').as_posix(), **record(p)} for p in emitted]})
    if code == 0:
        assert [p.relative_to(dest / 'raw').as_posix() for p in emitted] == [SELECTED + '.class']
        strict(trial + '-raw', dest / 'raw')
        cp = str(BUILD / 'tools') + ';' + ';'.join(map(str, ASM))
        run(trial + '-inverse', J21 / 'bin/java.exe', ['-Xmx512m', '-cp', cp, 'CompilationNamespaceView', 'restore', '--config', OWN / config_name, '--input', dest / 'raw', '--output', dest / 'inverse', '--tool-source', TOOLS[1]], [OWN / config_name, *emitted, TOOLS[1], *ASM])
        strict(trial + '-inverse', dest / 'inverse/classes')


def strict(label, classes):
    report = EV / (label + '.strict-full.json')
    run(label + '-strict', J21 / 'bin/java.exe', ['-Xmx512m', '-cp', BUILD / 'tools', 'RecoveredClassVerifier', '--original', JAR, '--recompiled', classes, '--output', report], [JAR, TOOLS[0], *sorted(classes.rglob('*.class'))], allowed=(0, 1))
    j = load(report)
    print(label, {k: j[k] for k in ['selected', 'matched', 'mismatched', 'unresolved']}, flush=True)
    historical_tools = BUILD / 'tools-historical' / label
    historical_tools.mkdir(parents=True)
    run(label + '-historical-verifier-javac', J21 / 'bin/javac.exe', ['--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-d', historical_tools, HISTORICAL_VERIFIER], [HISTORICAL_VERIFIER])
    historical_report = EV / (label + '.historical-strict-full.json')
    run(label + '-historical-strict', J21 / 'bin/java.exe', ['-Xmx512m', '-cp', historical_tools, 'RecoveredClassVerifier', '--original', JAR, '--recompiled', classes, '--output', historical_report], [JAR, HISTORICAL_VERIFIER, *sorted(classes.rglob('*.class'))], allowed=(0, 1))
    historical = load(historical_report)
    print(label + '-historical', {k: historical[k] for k in ['selected', 'matched', 'mismatched', 'unresolved']}, flush=True)


if __name__ == '__main__':
    try:
        action = sys.argv[1]
        if action == 'inspect':
            inspect()
        elif action == 'setup':
            setup()
        elif action == 'trial01':
            compile_trial('trial-01', 'sources-01', 'namespace-01')
        elif action == 'expand02':
            expand_view()
        elif action == 'trial02':
            compile_trial('trial-02', 'sources-01', 'namespace-02', 'namespace-02.json')
        else:
            raise ValueError(action)
    except Exception:
        failure = OWN / ('failure-' + datetime.datetime.now().strftime('%Y%m%d-%H%M%S') + '.log')
        put(failure, traceback.format_exc())
        raise
