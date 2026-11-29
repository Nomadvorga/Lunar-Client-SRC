"""Bounded offline receipts for the new FPS module-detail implementation scope."""
import datetime
import hashlib
import json
import pathlib
import subprocess
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
EVIDENCE = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/fps-neighbors-v6-work'
JAVA_HOME = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA = JAVA_HOME / 'bin/java.exe'
JAVAC = JAVA_HOME / 'bin/javac.exe'
BASE = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
READABLE = ROOT / 'decompiled/render-complete/readable'


def sha(p):
    with pathlib.Path(p).open('rb') as f:
        return hashlib.file_digest(f, 'sha256').hexdigest()


def rel(p):
    p = pathlib.Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def record(p):
    p = pathlib.Path(p)
    return {'path': rel(p), 'sha256': sha(p), 'bytes': p.stat().st_size}


def save(p, obj):
    p = pathlib.Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    if p.exists():
        raise RuntimeError('Refuse overwrite: ' + str(p))
    p.write_text(json.dumps(obj, indent=2, ensure_ascii=True) + '\n', encoding='utf-8')


def pin(paths):
    dest = EVIDENCE / 'protected-before.json'
    old = json.loads(dest.read_text()) if dest.exists() else {}
    for p in paths:
        p = pathlib.Path(p)
        files = sorted(p.rglob('*')) if p.is_dir() else [p]
        for file in files:
            if file.is_file():
                key = rel(file)
                if key in old and old[key]['sha256'] != sha(file):
                    raise RuntimeError('Protected input drift: ' + key)
                old.setdefault(key, record(file))
    dest.parent.mkdir(parents=True, exist_ok=True)
    dest.write_text(json.dumps(old, indent=2) + '\n', encoding='utf-8')


def run(name, args, inputs=(), kind='offline', allowed=(0,)):
    cmd = EVIDENCE / 'commands' / (name + '.command.json')
    if cmd.exists():
        raise RuntimeError('Command already started; inspect instead of replay: ' + name)
    pin(inputs)
    save(cmd, {'name': name, 'kind': kind, 'cwd': rel(ROOT),
               'argv': [str(a) for a in args], 'inputs': [record(p) for p in inputs],
               'started_utc': datetime.datetime.now(datetime.timezone.utc).isoformat()})
    proc = subprocess.run([str(a) for a in args], cwd=ROOT, capture_output=True, timeout=240)
    out = cmd.with_name(name + '.stdout.log')
    err = cmd.with_name(name + '.stderr.log')
    out.write_bytes(proc.stdout)
    err.write_bytes(proc.stderr)
    save(cmd.with_name(name + '.exit.json'), {'exit': proc.returncode,
         'stdout': record(out), 'stderr': record(err),
         'ended_utc': datetime.datetime.now(datetime.timezone.utc).isoformat()})
    print(name, 'exit', proc.returncode, flush=True)
    if proc.returncode not in allowed:
        raise RuntimeError('Command failed: ' + name + '\n' + proc.stderr.decode('utf-8', 'replace'))
    return proc.returncode


def init():
    if OWN.joinpath('inventory.json').exists():
        raise RuntimeError('Sealed scope')
    assert not BUILD.exists()
    BUILD.mkdir(parents=True)
    paths = [ROOT / 'lunar-original.jar', ROOT / 'fabric-mod/tools/deobfuscation',
             ROOT / 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md',
             ROOT / 'decompiled/roundtrip-candidates/module-behavior-v5',
             ROOT / 'decompiled/roundtrip-candidates/fps-v3',
             ROOT / 'decompiled/roundtrip-candidates/frame-liveness',
             ROOT / 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5',
             ROOT / 'decompiled/roundtrip-candidates/lifecycle-v5',
             ROOT / 'decompiled/roundtrip-candidates/dependency-inputs-v5',
             ROOT / 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/reproduce.ps1',
             ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json']
    paths += [ROOT / ('fabric-mod/docs/deobfuscation/roundtrip/' + f + '.md')
              for f in ['FIFTH-CYCLE', 'module-behavior-v5', 'fps-v3', 'dependency-inputs-v5']]
    paths += list((READABLE / BASE).glob('*.java'))
    paths += list((READABLE / BASE / 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC').glob('*.java'))
    paths += [JAVA_HOME / p for p in ['bin/java.exe', 'bin/javac.exe', 'lib/modules', 'lib/ct.sym', 'release']]
    paths += [pathlib.Path(sys.executable)]
    pin(paths)
    before = json.loads((EVIDENCE / 'protected-before.json').read_text())
    assert before['lunar-original.jar']['sha256'] == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert before['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']['sha256'] == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    save(EVIDENCE / 'environment.json', {'python': sys.version, 'executable': record(sys.executable),
         'setup_failure': {'command': 'python -c ...', 'exit': 1,
                           'reason': 'Windows Store alias, interpreter did not start'},
         'date': '2026-11-29', 'no_git': True, 'no_delegation': True})
    run('01-jdk-version', [JAVA, '-version'], [JAVA])
    ordinary = json.loads((ROOT / 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json').read_text())
    adapted = json.loads((ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json').read_text())
    print('ADAPTED COUNT', len(adapted['cumulative_adapted_entries']))
    print('\n'.join(adapted['cumulative_adapted_entries']))
    save(EVIDENCE / 'baseline.json', {'ordinary_count': ordinary['unique_ordinary_matches'],
         'ordinary_entries': ordinary['ordinary_entries'], 'adapted_count': len(adapted['cumulative_adapted_entries']),
         'adapted_entries': adapted['cumulative_adapted_entries'],
         'no_historical_replay': True})


def prepare():
    sources = [BASE + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/' + name + '.java'
               for name in ['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC']]
    baseline = json.loads((EVIDENCE / 'baseline.json').read_text())
    accepted = set(baseline['ordinary_entries'] + baseline['adapted_entries'])
    rows = []
    for name in sources:
        assert name[:-5] + '.class' not in accepted
        source = READABLE / name
        pin([source])
        dest = OWN / 'sources' / name
        assert not dest.exists()
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(source.read_bytes())
        rows.append({'input': record(source), 'candidate': record(dest), 'changes': [],
                     'closure': [name[:-5] + '.class']})
    save(EVIDENCE / 'source-selection.json', {'sources': rows,
         'hypothesis': 'Two new complete FeatureDetails implementation units on the inherited FPS localization path. CFR source is unchanged. JDK17 preserves original Java17 concatenation, and only proven class/package lookup conflicts are excluded.',
         'boundaries': ['FPS already adapted MATCH; never compiled', 'NativeBase/NativeContract are existing binary inputs only',
                        'Apollo/HUD/editor/Coordinates/settings/lifecycle/config/events/input/render/resource/value owners are excluded; no source selected'],
         'baseline': {'ordinary': 192, 'adapted': 41, 'new_entries_selected': [n[:-5] + '.class' for n in sources]}})
    lombok = ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
    pin([lombok])
    worker = ROOT / 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
    tools = BUILD / 'tools'
    tools.mkdir()
    empty = BUILD / 'empty-sourcepath'
    empty.mkdir()
    oracle = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
    run('02-compile-worker-oracle', [JAVAC, '--release', '17', '-proc:none', '-implicit:none',
         '-g:none', '-d', tools, worker, oracle], [JAVAC, worker, oracle], kind='helper-compiler')
    # Static compiler name-resolution exclusions: a class with the package prefix
    # masks child packages in source even though both coexist in the original ZIP.
    hidden = [BASE + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
              'com/moonsworth/lunar/client/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC']
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as z:
        for owner in hidden:
            assert len([i for i in z.infolist() if i.filename == owner + '.class']) == 1
    save(EVIDENCE / 'lookup-exclusions.json', {'hidden': hidden,
         'reason': 'Binary class/package name coexistence blocks javac source package selection; no class bytes rewritten or dependencies fabricated.'})
    run('03-original-feature-details-javap', [JAVA_HOME / 'bin/javap.exe', '-p', '-c', '-s',
        '-v', '-classpath', ROOT / 'lunar-original.jar', *[n[:-5].replace('/', '.') for n in sources]],
        [JAVA_HOME / 'bin/javap.exe', ROOT / 'lunar-original.jar'])


def trial_one():
    selection = json.loads((EVIDENCE / 'source-selection.json').read_text())
    sources = [ROOT / r['candidate']['path'] for r in selection['sources']]
    out = BUILD / 'trial-01-raw'
    out.mkdir()
    args = ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '--release', '17',
            '-sourcepath', str(BUILD / 'empty-sourcepath'), '-classpath',
            str(ROOT / 'lunar-original.jar') + ';' + str(ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'),
            '-d', str(out)] + [str(p) for p in sources]
    argfile = EVIDENCE / 'trial-01-compiler.args'
    argfile.write_bytes('\0'.join(args).encode())
    save(EVIDENCE / 'trial-01-compiler-arguments.json', args)
    hidden = json.loads((EVIDENCE / 'lookup-exclusions.json').read_text())['hidden']
    code = run('04-target-compile-01', [JAVA, '-Xmx768m', '-classpath', BUILD / 'tools',
               'OriginalSourceCompiler', '--arguments', argfile, '--source-count', str(len(sources)),
               '--hidden-classes', ','.join(n.replace('/', '.') for n in hidden)],
               [JAVA, *sources, argfile, ROOT / 'lunar-original.jar', ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'],
               kind='target-compiler', allowed=(0, 1))
    classes = sorted(out.rglob('*.class'))
    save(EVIDENCE / 'trial-01-emitted.json', {'compile_exit': code,
         'classes': [record(p) for p in classes], 'selected_all_emitted': True})
    if classes:
        run('05-trial-01-raw-oracle', [JAVA, '-Xmx768m', '-classpath', BUILD / 'tools',
             'RecoveredClassVerifier', '--original', ROOT / 'lunar-original.jar',
             '--recompiled', out, '--output', BUILD / 'trial-01-raw-strict-full.json'],
             [JAVA, ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
              ROOT / 'lunar-original.jar', *classes], kind='strict-oracle', allowed=(0, 1))
        report = json.loads((BUILD / 'trial-01-raw-strict-full.json').read_text())
        print(json.dumps({k: v for k, v in report.items() if k != 'original_only'}, indent=2))


def trial_two():
    selection = json.loads((EVIDENCE / 'source-selection.json').read_text())
    sources = []
    changes = []
    for row in selection['sources']:
        original = ROOT / row['candidate']['path']
        name = original.relative_to(OWN / 'sources')
        dest = OWN / 'experiments/02/sources' / name
        text = original.read_text()
        old = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()'
        new = 'com.moonsworth.lunar.client.' + old
        count = text.count(old)
        assert count == (2 if name.stem == 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC' else 0)
        dest.parent.mkdir(parents=True, exist_ok=True)
        assert not dest.exists()
        dest.write_text(text.replace(old, new), encoding='utf-8')
        sources.append(dest)
        changes.append({'from': record(original), 'to': record(dest), 'qualified_calls': count,
                        'justification': 'The inherited FeatureDetails builder nested name shadows the imported client singleton. Original invokestatic operands in retained javap identify the exact singleton owner. Qualification changes only javac symbol resolution.'})
    save(EVIDENCE / 'trial-02-source-changes.json', changes)
    compile_scope('02', sources, '06-target-compile-02', '07-trial-02-raw-oracle')


def compile_scope(label, sources, compile_name, oracle_name):
    out = BUILD / ('trial-' + label + '-raw')
    out.mkdir()
    args = ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '--release', '17',
            '-sourcepath', str(BUILD / 'empty-sourcepath'), '-classpath',
            str(ROOT / 'lunar-original.jar') + ';' + str(ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'),
            '-d', str(out)] + [str(p) for p in sources]
    argfile = EVIDENCE / ('trial-' + label + '-compiler.args')
    assert not argfile.exists()
    argfile.write_bytes('\0'.join(args).encode())
    save(EVIDENCE / ('trial-' + label + '-compiler-arguments.json'), args)
    hidden = json.loads((EVIDENCE / 'lookup-exclusions.json').read_text())['hidden']
    code = run(compile_name, [JAVA, '-Xmx768m', '-classpath', BUILD / 'tools',
               'OriginalSourceCompiler', '--arguments', argfile, '--source-count', str(len(sources)),
               '--hidden-classes', ','.join(n.replace('/', '.') for n in hidden)],
               [JAVA, *sources, argfile, ROOT / 'lunar-original.jar', ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'],
               kind='target-compiler', allowed=(0, 1))
    classes = sorted(out.rglob('*.class'))
    save(EVIDENCE / ('trial-' + label + '-emitted.json'), {'compile_exit': code,
         'classes': [record(p) for p in classes], 'selected_all_emitted': True})
    if classes:
        reportpath = BUILD / ('trial-' + label + '-raw-strict-full.json')
        run(oracle_name, [JAVA, '-Xmx768m', '-classpath', BUILD / 'tools',
             'RecoveredClassVerifier', '--original', ROOT / 'lunar-original.jar',
             '--recompiled', out, '--output', reportpath],
             [JAVA, ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
              ROOT / 'lunar-original.jar', *classes], kind='strict-oracle', allowed=(0, 1))
        report = json.loads(reportpath.read_text())
        selected = {k: v for k, v in report.items() if k != 'original_only'}
        selected['full_report'] = record(reportpath)
        selected['original_only_list_omitted'] = True
        save(EVIDENCE / ('trial-' + label + '-raw-strict.json'), selected)
        print(json.dumps(selected, indent=2))


def final_subset():
    # The subclass has an unsupported original type-annotation attribute. It is
    # retained from trial 02 and is deliberately never compiled again.
    failed = json.loads((EVIDENCE / 'trial-02-raw-strict.json').read_text())
    assert failed['matched'] == 1 and failed['unresolved'] == 1
    assert failed['results'][1]['reason'] == 'unsupported field attribute RuntimeInvisibleTypeAnnotations'
    manifest = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-neighbors-v6.json'
    runner = ROOT / 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
    pin([ROOT / 'decompiled/roundtrip-candidates/hud-editor-v5/evidence/commands/trial-03-padding-contract-compile.command.json',
         ROOT / 'decompiled/roundtrip-candidates/events-v5/evidence/01-result-event-compile-command.json'])
    toolout = BUILD / 'coordinator-tools'
    toolout.mkdir()
    run('08-compile-coordinator', [JAVAC, '--release', '17', '-proc:none', '-implicit:none',
         '-encoding', 'UTF-8', '-d', toolout, runner], [JAVAC, runner], kind='helper-compiler')
    source = OWN / 'experiments/02/sources' / (BASE + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java')
    run('09-final-registered-subset', [JAVA, '-Xmx768m', '-cp', toolout, 'OriginalRoundtrip',
         '--workspace-root', ROOT, '--manifest', manifest, '--output', BUILD / 'final-registered',
         '--javac', JAVAC, '--timeout-seconds', '180'],
        [JAVA, JAVAC, runner, manifest, source, ROOT / 'lunar-original.jar',
         ROOT / 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
         ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
         ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'],
        kind='final-subset-compiler-and-oracle')
    report = json.loads((BUILD / 'final-registered/report.json').read_text())
    strict = json.loads((BUILD / 'final-registered/class-equivalence.json').read_text())
    assert report['status'] == 'STRUCTURAL_MATCH'
    assert strict['selected'] == strict['matched'] == 1 and strict['selected_scope_matches']
    assert len(report['generated_class_entries']) == 1
    assert strict['results'][0]['recompiled_sha256'] == failed['results'][0]['recompiled_sha256']
    print(json.dumps(report, indent=2))


def evidence():
    """Archive completed measurements and derive the narrow handoff, no replay."""
    # Extend the consumed-source pins before any further processing.
    before = json.loads((EVIDENCE / 'protected-before.json').read_text())
    assert before
    observed = json.loads((EVIDENCE / 'baseline.json').read_text())
    assert observed['ordinary_count'] == 192 and observed['adapted_count'] == 41
    report = json.loads((BUILD / 'final-registered/report.json').read_text())
    strict = json.loads((BUILD / 'final-registered/class-equivalence.json').read_text())
    failed = json.loads((EVIDENCE / 'trial-02-raw-strict.json').read_text())
    entry = strict['results'][0]['entry']
    assert entry not in observed['ordinary_entries'] + observed['adapted_entries']
    assert report['generated_class_entries'] == [entry]
    emitted = sorted((BUILD / 'final-registered/classes').rglob('*.class'))
    assert len(emitted) == 1
    assert sha(emitted[0]) == strict['results'][0]['recompiled_sha256']
    for label in ['trial-01-raw', 'trial-02-raw']:
        files = sorted((BUILD / label).rglob('*.class'))
        expected = json.loads((EVIDENCE / ('trial-' + label[6:8] + '-emitted.json')).read_text())['classes']
        assert [record(p) for p in files] == expected
    commands = []
    for path in sorted((EVIDENCE / 'commands').glob('*.command.json')):
        data = json.loads(path.read_text())
        receipt = path.with_name(path.name.replace('.command.json', '.exit.json'))
        assert receipt.exists()
        code = json.loads(receipt.read_text())
        for key in ['stdout', 'stderr']:
            assert record(ROOT / code[key]['path']) == code[key]
        commands.append({'command': record(path), 'receipt': record(receipt), 'kind': data['kind'], 'exit': code['exit']})
    save(EVIDENCE / 'invocations.json', {'commands': commands,
        'target_compilers': [
            {'id': '04-target-compile-01', 'scope': 'two unchanged implementation sources', 'exit': 1, 'classes': 0},
            {'id': '06-target-compile-02', 'scope': 'two implementation sources; two singleton qualifications', 'exit': 0, 'classes': 2},
            {'id': '09-final-registered-subset', 'scope': 'permitted final complete one-source subset', 'exit': 0, 'classes': 1}],
        'experimental_target_compiles': 2, 'experimental_budget': 3, 'optional_final_subset_compiles': 1,
        'strict_oracle_invocations': 2, 'top_level_helper_compilers': 2,
        'internal_final_helper_compilers': [{'source': 'OriginalSourceCompiler.java', 'release': 8, 'exit': 0,
            'basis': 'OriginalRoundtrip fails closed before target compile unless workerExit == 0; saved worker build log/classes'},
            {'source': 'RecoveredClassVerifier.java', 'exit': 0,
             'basis': 'OriginalRoundtrip fails closed before oracle unless verifierCompile == 0; saved verifier build log/classes'}],
        'static_javap_invocations': 1, 'version_invocations': 2,
        'driver_launches': ['init', 'prepare', 'trial-one', 'trial-two', 'final-subset', 'evidence', 'seal'],
        'driver_launch_history': 'Phases invoke only the commands listed. Evidence/seal perform archive/JSON/hash operations, never target code. Session shell launch receipts remain session history.',
        'setup_notes': 'One python Store-alias launch failed before starting an interpreter. A missing old command-file read and missing source-path reads were discovery errors, not compiler experiments. One read-only PowerShell discovery command completed in the background before sealing.',
        'historical_compiler_oracle_transform_fixture_replays': 0,
        'postbuild_transformations': 0, 'all_target_outputs_compared': True})
    save(EVIDENCE / 'final-registered-report.json', report)
    selected = {k: v for k, v in strict.items() if k != 'original_only'}
    selected['full_report'] = record(BUILD / 'final-registered/class-equivalence.json')
    selected['original_only_list_omitted'] = True
    save(EVIDENCE / 'final-registered-strict.json', selected)
    # Preserve every generated helper, target, nested, and synthetic class, every
    # full report and diagnostic. Unsuccessful empty scope is recorded explicitly.
    archive = EVIDENCE / 'complete-build-proof.zip'
    assert not archive.exists()
    buildfiles = sorted(p for p in BUILD.rglob('*') if p.is_file())
    archive_rows = []
    with zipfile.ZipFile(archive, 'x', compression=zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for path in buildfiles:
            assert not path.is_symlink()
            name = path.relative_to(BUILD).as_posix()
            assert '..' not in pathlib.PurePosixPath(name).parts
            z.write(path, name)
            archive_rows.append({'entry': name, 'sha256': sha(path), 'bytes': path.stat().st_size})
        z.writestr('trial-01-raw/EMPTY-SCOPE.txt', 'Compiler exit 1; no target class emitted. All failed diagnostics are in the durable commands directory.\n')
    with zipfile.ZipFile(archive) as z:
        assert z.testzip() is None
        assert len(z.namelist()) == len(set(z.namelist()))
        for row in archive_rows:
            data = z.read(row['entry'])
            assert hashlib.sha256(data).hexdigest() == row['sha256'] and len(data) == row['bytes']
    save(EVIDENCE / 'build-archive-inventory.json', {'archive': record(archive), 'files': archive_rows,
         'additional_explicit_empty_scope_entry': 'trial-01-raw/EMPTY-SCOPE.txt',
         'all_build_files_archived': True, 'no_target_loading': True})
    save(EVIDENCE / 'source-closure.json', {'new_ordinary_entries': [entry], 'new_adapted_entries': [],
         'baseline': {'ordinary': 192, 'adapted_excluding_ordinary': 41, 'union': 233},
         'scope_only_additive_totals': {'ordinary': 193, 'adapted_excluding_ordinary': 41, 'union': 234},
         'concurrent_v6_additions_not_aggregated': True,
         'ordinary_definition': 'Unchanged OriginalRoundtrip ordinary registered pipeline; javac source compilation with supported lookup-only exclusions; no generated class postprocessing.',
         'complete_passing_source_units': [{'source': report['inputs'][3], 'entry': entry,
              'nested_anonymous_synthetic_emissions': [], 'selected_every_output': True, 'result': strict['results'][0]}],
         'failed_scopes': [
              {'id': 'trial-01', 'compile_exit': 1, 'selected_classes': 0, 'result': 'COMPILE_FAILED; no selected class to compare'},
              {'id': 'trial-02', 'compile_exit': 0, 'selected_classes': 2, 'match': 1, 'mismatch': 0, 'unresolved': 1,
               'complete_selected_scope': False, 'results': failed['results']}],
         'unsupported_source_retained_never_recompiled': failed['results'][1],
         'whole_client_source_linking_runtime_or_pixel_parity': False})
    # Extract existing trace witnesses instead of re-running the old capture or checker.
    tracepath = ROOT / 'decompiled/roundtrip-candidates/module-behavior-v5/evidence/selected-bytecode-extended.json'
    trace = json.loads(tracepath.read_text())
    selected_methods = []
    for cl in trace:
        if cl['alias'] not in ['FPS', 'NativeBase', 'NativeContract']:
            continue
        for method in cl['methods']:
            calls = [i for i in method.get('instructions', []) if
                     i.get('operand', {}).get('name') in ['ICCRRORCICHHCRHROIOHOIOROHHROH', 'HHIIRCIRHHCHRCOIOOIORCIROOOCHH',
                     'CCCHHHHOHHHIIHHHOCICOROHICORII']]
            isfps = cl['alias'] == 'FPS' and method.get('descriptor') == '(Z)Ljava/lang/String;'
            isformat = cl['alias'] == 'NativeBase' and method.get('name') == 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' and method.get('descriptor') == '(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;'
            if calls or isfps or isformat:
                selected_methods.append({'alias': cl['alias'], 'owner': cl['owner'], 'method': method})
    save(EVIDENCE / 'saved-trace-priority.json', {'input': record(tracepath),
         'historical_capture_reexecuted': False, 'methods': selected_methods,
         'reviewed_static_route': [
             'FPS boolean-to-string callback -> inherited NativeBase module-info formatting method',
             'NativeBase formatting cache loader -> FeatureDetails.ICCRRORCICHHCRHROIOHOIOROHHROH(String)',
             'NativeBase details factory -> FeatureDetails builder; builder selects normal or supplier-backed FeatureDetails implementation',
             'Normal FeatureDetailsImpl resolves languagePath + .info using the client localization manager and parser'],
         'new_source_is_module_details_implementation': entry,
         'boundary': 'Localization manager, parsed resource/value classes, NativeBase initialization, full builder gates, supplier execution, settings, HUD and external delivery are binary boundaries, not new source claims.'})
    save(EVIDENCE / 'source-bytecode-justifications.json', {
         'source_edits': json.loads((EVIDENCE / 'trial-02-source-changes.json').read_text()),
         'type_name_frame_member_adaptations': [],
         'lookup_only_compiler_adaptations': json.loads((EVIDENCE / 'lookup-exclusions.json').read_text()),
         'original_javap': record(EVIDENCE / 'commands/03-original-feature-details-javap.stdout.log'),
         'supported_complete_class': {'entry': entry, 'original_major': 61, 'fields': 5, 'methods': 11,
             'equality': 'The unchanged strict oracle compares every supported structural fact: method bodies/operands, attributes, annotations, bootstrap, fields, generic signatures, and constructor. No original code/frame bytes are inserted.',
             'source_repairs': 'Two singleton references fully qualified to the exact original invokestatic owner; all other source text is unchanged.',
             'compiler_version': report['compiler_version'], 'source_sha256': report['inputs'][3]['sha256'],
             'original_class_sha256': strict['results'][0]['original_sha256'],
             'raw_and_final_class_sha256': strict['results'][0]['recompiled_sha256']},
         'unresolved_subclass': {'entry': failed['results'][1]['entry'],
             'reason': failed['results'][1]['reason'], 'metadata_removed': False, 'retry': False},
         'complete_dependency_closure': False,
         'genuine_dependencies': [r for r in report['inputs'] if r['path'].endswith('.jar')],
         'no_shaded_donor_used': True, 'no_download_stubs_graft_or_target_loading': True,
         'driver_source_provenance_limit': 'Commands bind actual sealed compiler/oracle sources, actual binaries and candidate source hashes. Earlier revisions of this new orchestration driver were not snapshotted per command; final driver source is sealed. No per-stage driver identity is claimed.'})
    print('ARCHIVED', len(buildfiles), 'build files; new ordinary entry', entry)


def seal():
    assert not (OWN / 'inventory.json').exists(), 'Already sealed'
    deltas = []
    for source in sorted((OWN / 'sources').rglob('*.java')):
        candidate = OWN / 'experiments/02/sources' / source.relative_to(OWN / 'sources')
        a, b = source.read_bytes(), candidate.read_bytes()
        old = b'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()'
        new = b'com.moonsworth.lunar.client.' + old
        expected = a.replace(old, new)
        assert expected.replace(b'\r\n', b'\n') == b.replace(b'\r\n', b'\n')
        deltas.append({'original_source': record(source), 'compiled_source': record(candidate),
                       'code_replacements': a.count(old),
                       'original_crlf': a.count(b'\r\n'), 'original_lf_total': a.count(b'\n'),
                       'compiled_crlf': b.count(b'\r\n'), 'compiled_lf_total': b.count(b'\n'),
                       'normalized_text_equals_only_exact_qualification_repair': True})
    save(EVIDENCE / 'source-byte-delta.json', {'files': deltas, 'line_endings': 'Original LF -> Windows-native CRLF in both experiment-02 files; no other text changes.'})
    catalogpath = ROOT / 'decompiled/roundtrip-candidates/module-behavior-v5/evidence/catalog-extended.json'
    catalog = json.loads(catalogpath.read_text())
    byalias = {c['alias']: c for c in catalog['classes']}
    boundary_groups = {
        'accepted-FPS-no-replay': ['FPS'],
        'HUD-editor-render-boundary': ['TypedHud', 'HudRenderer', 'HudContract', 'Anchor', 'SizeLimits'],
        'Coordinates-owner-boundary': ['Coordinates', 'Combined', 'CoordinateChild', 'BiomeChild', 'DirectionChild', 'BiomeResource'],
        'lifecycle-settings-boundary': ['NativeBase', 'NativeContract', 'Scope', 'ScopeContract', 'EnabledContract', 'EnabledStorage', 'EnabledOverride', 'OverrideContract', 'SettingValue', 'BooleanSetting', 'LifecycleStage'],
        'config-boundary': ['Manager', 'Store', 'Migration', 'BracketMigration'],
        'events-input-boundary': ['EventBus', 'Keybind', 'KeyValue'],
        'Apollo-boundary': ['ApolloAdapter', 'ApolloBroadcast', 'ApolloFps', 'ApolloCoordinates'],
        'client-values-boundary': ['MathHelper']}
    boundaries = []
    for reason, aliases in boundary_groups.items():
        for alias in aliases:
            assert alias in byalias, alias
            boundaries.append({'alias': alias, 'owner': byalias[alias]['owner'], 'boundary': reason,
                               'compiled_here': False, 'new_count_here': 0})
    save(EVIDENCE / 'boundaries.json', {'catalog_input': record(catalogpath),
         'meaning': 'Navigation to excluded existing trace owners, not a rerun, recovery count, or new ownership allocation.',
         'excluded_trace_owners': boundaries,
         'additional_binary_boundaries': [
             {'owner': BASE + '/OOOIOHCCCRHHIIRHHIORRIOIRORICO', 'reason': 'FeatureDetails contract/builder; not selected source; feature/server gate implementation not edited'},
             {'owner': 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRHICOOOCRHRIIHHOHHCRHICHIHROC', 'reason': 'Localization manager; resource owner not edited'},
             {'owner': 'com/moonsworth/lunar/client/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', 'reason': 'Parsed format resource/value owner not edited'},
             {'owner': 'com/moonsworth/lunar/client/util/HHCRICOHICCHRIORHROHRICHRCRRCH', 'reason': 'Format parser; resource/value owner not edited'}],
         'no_neighbor_scope_edited_or_recounted': True})
    dep_paths = [ROOT / 'lunar-original.jar', ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar']
    archive_names = []
    dep_rows = []
    for p in dep_paths:
        with zipfile.ZipFile(p) as z:
            names = z.namelist()
            assert len(names) == len(set(names)), 'Duplicate dependency archive entries'
            base = {n for n in names if n.endswith('.class') and not n.startswith('META-INF/versions/')}
            mr = [n for n in names if n.startswith('META-INF/versions/')]
            archive_names.append(base)
            dep_rows.append({'archive': record(p), 'class_entries': len(base), 'duplicate_entries': [],
                             'multi_release_entries': mr,
                             'policy': 'Original archives used directly; no shaded donor, extraction view, multi-release flattening or class rewriting.'})
            if p == dep_paths[1]:
                data = z.read('lombok/Generated.class')
                dep_rows[-1]['genuine_annotation_entry'] = {'entry': 'lombok/Generated.class', 'sha256': hashlib.sha256(data).hexdigest(), 'bytes': len(data)}
    overlaps = sorted(archive_names[0] & archive_names[1])
    save(EVIDENCE / 'dependency-audit.json', {'archives': dep_rows, 'cross_archive_base_class_overlaps': overlaps,
         'no_exact_entry_view_used': True, 'annotation_processors_enabled': False,
         'abi_or_transitive_source_closure_claimed': False})
    assert not overlaps, 'Unexpected classpath conflict'
    # Every previous entry is immutable. New files created concurrently in other
    # v6 scopes are not consumed, re-enumerated, or added to this protection set.
    before = json.loads((EVIDENCE / 'protected-before.json').read_text())
    checked = []
    for path, rec in sorted(before.items()):
        p = ROOT / path
        after = record(p)
        assert after == rec, 'Protected input changed: ' + path
        checked.append({'path': path, 'bytes': rec['bytes'], 'before_sha256': rec['sha256'],
                        'after_sha256': after['sha256'], 'unchanged': True})
    save(OWN / 'protected-hashes.json', {'schema': 'fps-neighbors-v6-protected-hashes-1',
         'before': record(EVIDENCE / 'protected-before.json'), 'all_unchanged': True,
         'original_sha256': before['lunar-original.jar']['sha256'],
         'oracle_sha256': before['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']['sha256'],
         'files_checked': len(checked), 'files': checked,
         'scope': 'Includes all consumed sealed directories, original and oracle, read-only tools, compiler/platform, genuine dependency inputs, and measured candidate inputs. Additional unconsumed files in protected directories are not constrained.'})
    archive_info = json.loads((EVIDENCE / 'build-archive-inventory.json').read_text())
    assert record(ROOT / archive_info['archive']['path']) == archive_info['archive']
    with zipfile.ZipFile(ROOT / archive_info['archive']['path']) as z:
        assert z.testzip() is None
        assert len(z.namelist()) == len(set(z.namelist()))
        for row in archive_info['files']:
            assert '..' not in pathlib.PurePosixPath(row['entry']).parts
            assert not pathlib.PurePosixPath(row['entry']).is_absolute()
            assert hashlib.sha256(z.read(row['entry'])).hexdigest() == row['sha256']
    final = json.loads((EVIDENCE / 'final-registered-strict.json').read_text())
    failed = json.loads((EVIDENCE / 'trial-02-raw-strict.json').read_text())
    assert final['selected'] == final['matched'] == 1 and final['unresolved'] == 0
    assert failed['selected'] == 2 and failed['matched'] == 1 and failed['unresolved'] == 1
    assert len(json.loads((EVIDENCE / 'invocations.json').read_text())['commands']) == 8
    # Final write before the terminal inventory: validation report.
    save(EVIDENCE / 'seal-validation.json', {'status': 'PASS', 'protected_files': len(checked),
         'archive_files': len(archive_info['files']), 'complete_selected_final_scope': True,
         'failed_full_scopes_preserved': True, 'source_byte_delta_checked': True,
         'baseline': {'ordinary': 192, 'adapted': 41}, 'new': {'ordinary': 1, 'adapted': 0},
         'only_owned_candidate_new_doc_and_manifest_written': True,
         'pending_background_writers': 0, 'no_old_oracle_compiler_replay': True,
         'limits': ['No target loading/JVM or runtime verification', 'One metadata-unsupported subclass remains unresolved',
                    'Original dependencies remain binary inputs', 'Earlier driver revision snapshots unavailable; no false source-stage claim']})
    doc = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/fps-neighbors-v6.md'
    manifest = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-neighbors-v6.json'
    paths = sorted([p for p in OWN.rglob('*') if p.is_file()] + [doc, manifest], key=rel)
    assert len(paths) == len(set(paths))
    assert not any('__pycache__' in p.parts for p in paths)
    rows = [record(p) for p in paths]
    save(OWN / 'inventory.json', {'schema': 'fps-neighbors-v6-terminal-inventory-1',
         'self_excluded': True, 'terminal_write': True, 'files': rows})
    # Read-only read-back of every durable row and exact owned membership.
    inv = json.loads((OWN / 'inventory.json').read_text())
    for row in inv['files']:
        assert record(ROOT / row['path']) == row
    actual = {rel(p) for p in OWN.rglob('*') if p.is_file() and p.name != 'inventory.json'} | {rel(doc), rel(manifest)}
    assert actual == {row['path'] for row in inv['files']}
    print(json.dumps({'seal': 'PASS', 'protected_files': len(checked), 'durable_artifacts_excluding_inventory': len(rows),
          'inventory': record(OWN / 'inventory.json'), 'new_ordinary': final['results'][0]['entry'],
          'new_adapted': []}, indent=2))


if __name__ == '__main__':
    if sys.argv[1:] == ['init']:
        init()
    elif sys.argv[1:] == ['prepare']:
        prepare()
    elif sys.argv[1:] == ['trial-one']:
        trial_one()
    elif sys.argv[1:] == ['trial-two']:
        trial_two()
    elif sys.argv[1:] == ['final-subset']:
        final_subset()
    elif sys.argv[1:] == ['evidence']:
        evidence()
    elif sys.argv[1:] == ['seal']:
        seal()
    else:
        raise SystemExit('Use init; other phases are explicit functions called by the session.')
