"""Once-only static retention and terminal seal; never executes a subprocess."""
import collections
import datetime
import hashlib
import json
from pathlib import Path
import sys
import zipfile

sys.dont_write_bytecode = True
from evidence import ROOT, OWN, EVIDENCE as EV, now, sha, write_json

BUILD = ROOT / 'fabric-mod/build/input-controls-v8-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/input-controls-v8.md'
OWNER = 'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
STAGES = ('trial-01-raw', 'trial-02-raw', 'trial-02-field-named', 'trial-02-pruned')


def load(p):
    return json.loads(Path(p).read_text(encoding='utf-8-sig'))


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)


def rec(p):
    return {'path': rel(p), 'sha256': sha(p), 'bytes': Path(p).stat().st_size}


def save(p, value):
    assert not p.exists(), 'Refuse overwrite: ' + str(p)
    write_json(p, value)


def text(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        f.write(value)


def key(p):
    return str(Path(p).resolve()).replace('/', '\\').casefold()


def instant(s):
    return datetime.datetime.fromisoformat(s.replace('Z', '+00:00'))


def checked_inputs():
    rows = load(EV / 'input-observations.json')
    unique = {}
    checked = []
    for r in rows:
        p = Path(r['resolvedPath'])
        k = key(p)
        if k in unique:
            assert unique[k]['sha256'] == r['sha256'], 'Conflicting path alias'
        unique[k] = r
        digest = sha(p)
        assert digest == r['sha256'], 'Protected input changed: ' + str(p)
        checked.append(dict(r,
            beforeSha256=(r['sha256'] if r['role'] == 'before-substantive-read' else None),
            beforeObservedAtUtc=(r['observedAtUtc'] if r['role'] == 'before-substantive-read' else None),
            firstObservationSha256=r['sha256'], afterSha256=digest, afterObservedAtUtc=now(), unchanged=True,
            timingClassification=('paired-before-substantive-read-and-terminal-after'
                if r['role'] == 'before-substantive-read' else 'after-initial-read-and-terminal-after-only')))
    return rows, unique, checked


def archive(path, base, files):
    assert not path.exists()
    path.parent.mkdir(parents=True, exist_ok=True)
    members = []
    names = set()
    with zipfile.ZipFile(path, 'x', zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for p in sorted(files):
            entry = p.relative_to(base).as_posix()
            assert not entry.startswith('/') and '..' not in entry.split('/')
            assert entry.casefold() not in names
            names.add(entry.casefold())
            data = p.read_bytes()
            info = zipfile.ZipInfo(entry, (1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            z.writestr(info, data)
            members.append({'entry': entry, 'sourcePath': rel(p), 'bytes': len(data),
                'sha256': hashlib.sha256(data).hexdigest()})
    with zipfile.ZipFile(path) as z:
        assert z.testzip() is None
        assert z.namelist() == [r['entry'] for r in members]
        for r in members:
            assert hashlib.sha256(z.read(r['entry'])).hexdigest() == r['sha256']
            assert sha(ROOT / r['sourcePath']) == r['sha256']
    return {'archive': rec(path), 'members': members, 'completeExpandedReadback': True,
        'safeRelativePaths': True, 'duplicateAndCaseAliasesRejected': True}


def validate_commands(pins):
    commands = []
    own_key = key(OWN) + '\\'
    build_key = key(BUILD) + '\\'
    for p in sorted((EV / 'commands').glob('*.json')):
        r = load(p)
        assert r['status'] == 'COMPLETED' and isinstance(r['numericExit'], int)
        for stream in ('stdout', 'stderr'):
            assert sha(ROOT / r[stream]['path']) == r[stream]['sha256']
        external = []
        for value in r['inputs']:
            f = ROOT / value['path']
            assert sha(f) == value['sha256'], 'Command input drift: ' + str(f)
            k = key(f)
            if not (k.startswith(own_key) or k.startswith(build_key)):
                assert k in pins, 'Missing protected external input: ' + str(f)
                pin = pins[k]
                assert pin['sha256'] == value['sha256']
                assert pin['role'] == 'before-substantive-read'
                assert instant(pin['observedAtUtc']) <= instant(r['startedAtUtc'])
                external.append({'path': rel(f), 'pinObservedAtUtc': pin['observedAtUtc'],
                    'commandStartedAtUtc': r['startedAtUtc'], 'genuineBeforeCommand': True})
        commands.append({'receipt': rec(p), 'role': r['role'], 'numericExit': r['numericExit'],
            'allRecordedInputAndStreamHashesRechecked': True, 'externalInputTiming': external})
    counts = dict(sorted(collections.Counter(r['role'] for r in commands).items()))
    assert len(commands) == 23 and counts['target-source-compile'] == 2
    assert counts['strict-unchanged-oracle'] == 4 and counts['complete-all-facts-export'] == 4
    return {'commands': commands, 'recordedProofSubprocessCount': len(commands), 'roleCounts': counts,
        'numericExitCounts': dict(sorted(collections.Counter(str(r['numericExit']) for r in commands).items())),
        'scope': '23 subprocesses issued by run.py; excludes shell/read/pin/survey/finalizer wrappers and setup attempts',
        'noArgfilesUsed': True, 'targetHypotheses': 2, 'optionalSubsetInvocations': 0,
        'unrecordedSetupLimitations': 'See setup-retrospective.json; no retrospective exact argv/traceback invented.'}


def prepare():
    assert not (OWN / 'inventory.json').exists()
    _, pins, _ = checked_inputs()
    commands = validate_commands(pins)
    save(EV / 'command-validation.json', commands)
    save(EV / 'setup-retrospective.json', {
        'recordedAtUtc': now(), 'recordingMode': 'retrospective-from-preserved-conversation-checkpoint',
        'missingToolPinAttempt': {
            'operation': 'tools/evidence.py pin with a nonexistent tool path among requested paths',
            'nonexistentPath': 'fabric-mod/tools/deobfuscation/PrepareCompilerNamespace.java',
            'exceptionType': 'FileNotFoundError', 'ledgerWriteReached': False,
            'successfulReplacementTool': 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',
            'originalFullArgv': None, 'originalFullTraceback': None, 'originalNumericExit': None,
            'limitation': 'Failure is known; original exact call, traceback, exit and timestamp were not durably captured. Not replayed or reconstructed as exact.',
            'targetCompilerInvocations': 0, 'targetEmissions': 0},
        'pythonVersionEarlierObservation': {'reportedVersion': 'Python 3.12.13',
            'originalArgvAndStreamsRetained': False, 'originalTimestamp': None,
            'timing': 'retrospective observation; does not establish before-execution protection'},
        'currentPythonRuntimeObservation': {'observedAtUtc': now(), 'sysExecutable': sys.executable,
            'version': sys.version, 'prefix': sys.prefix, 'executable': rec(Path(sys.executable)),
            'timing': 'current-environment-only; no claim that the entire Python runtime was pinned before execution'},
        'pythonStoreAliasFailure': rec(EV / 'setup-python-alias-failure.json'),
        'unrecordedShellWrapperCounts': None,
        'proofInvocationCountMeaning': 'All 23 subprocesses spawned by run.py are recorded; not a claimed total of every shell/read/pin operation in the session.'})

    expected = sorted((OWNER + '.class', OWNER + '$1.class'))
    selection = load(EV / 'selection-and-deduplication.json')
    assert sorted(r['entry'] for r in selection['originalClosure']) == expected
    frozen = load(ROOT / selection['frozenIndex']['path'])
    assert len(frozen['classes']) == 449
    assert not set(expected) & {r['entry'] for r in frozen['classes']}
    reports = {}
    stage_summary = []
    for stage in STAGES:
        s = load(EV / (stage + '-strict-full.json'))
        f = load(EV / (stage + '-all-differences.json'))
        assert sorted(r['entry'] for r in s['results']) == expected
        assert sorted(r['entry'] for r in f['results']) == expected
        assert not s['errors'] and s['selected'] == 2 and s['unresolved'] == 0 and s['original_missing'] == 0
        assert s['target_classes_loaded_or_executed'] is False
        for r in s['results']:
            assert sha(BUILD / stage / r['entry']) == r['recompiled_sha256']
        reports[stage] = {r['entry']: r for r in s['results']}
        stage_summary.append({'stage': stage, 'selected': s['selected'], 'matched': s['matched'],
            'mismatched': s['mismatched'], 'unresolved': s['unresolved'], 'originalMissing': s['original_missing'],
            'originalOnly': s['original_only_count'], 'errors': len(s['errors']),
            'strictReport': rec(EV / (stage + '-strict-full.json')),
            'allFactsReport': rec(EV / (stage + '-all-differences.json')),
            'allDifferenceCounts': {r['entry']: r['allDifferenceCount'] for r in f['results']}})
    assert all(r['status'] == 'MATCH' for r in reports['trial-02-pruned'].values())
    for stage in ('trial-01', 'trial-02'):
        scope = load(EV / (stage + '-source-closure.json'))
        assert scope['compilerNumericExit'] == 0 and scope['exactClosure'] is True
        assert scope['source']['sha256'] == scope['compilerInput']['sha256']
    source = OWN / 'sources' / (OWNER + '.java')
    h1 = EV / 'source-snapshots/trial-01' / (OWNER + '.java')
    h2 = EV / 'source-snapshots/trial-02' / (OWNER + '.java')
    assert sha(source) == sha(h2) and sha(h1) != sha(h2)
    assert sha(h1) == load(EV / 'source-provenance.json')['source']['sha256']
    field_audit = load(EV / 'trial-02-static-field-audit.json')
    assert field_audit['allIdentityGatesPassed'] is True
    assert field_audit['originalJarRead'] is False and field_audit['targetClassesLoadedOrExecuted'] is False
    pruning = load(EV / 'trial-02-pruning.json')
    fields = {r['owner'] + '.class': r for r in field_audit['classes']}
    pruned = {r['entry']: r for r in pruning['classes']}

    build_files = sorted(p for p in BUILD.rglob('*') if p.is_file())
    build_archive = archive(OWN / 'archives/build-proof.zip', BUILD, build_files)
    accepted_archive = archive(OWN / 'archives/accepted-adapted.jar', BUILD / 'trial-02-pruned',
        [BUILD / 'trial-02-pruned' / e for e in expected])
    save(EV / 'archive-readback.json', {'build': build_archive, 'accepted': accepted_archive,
        'emptyBuildDirectories': [p.relative_to(BUILD).as_posix() for p in sorted(BUILD.rglob('*'))
            if p.is_dir() and not any(p.iterdir())],
        'ephemeralBuildFilesInventoriedAsDurableArchiveMembers': True,
        'buildTreeRetainedUnchanged': True, 'archiveCreationSubprocesses': 0})
    stage_rows = []
    for entry in expected:
        stages = []
        for stage in STAGES:
            r = reports[stage][entry]
            stages.append({'stage': stage, 'sha256': r['recompiled_sha256'], 'status': r['status'],
                'durableArchive': rec(OWN / 'archives/build-proof.zip'), 'archiveEntry': stage + '/' + entry})
        a, p = fields[entry], pruned[entry]
        assert a['inputSha256'] == reports['trial-02-raw'][entry]['recompiled_sha256']
        assert a['outputSha256'] == reports['trial-02-field-named'][entry]['recompiled_sha256']
        assert p['input_sha256'] == a['outputSha256']
        assert p['output_sha256'] == reports['trial-02-pruned'][entry]['recompiled_sha256']
        stage_rows.append({'entry': entry, 'originalSha256': reports['trial-02-pruned'][entry]['original_sha256'],
            'classification': 'new-adapted', 'stages': stages,
            'fieldIdentity': {'inputSha256': a['inputSha256'], 'outputSha256': a['outputSha256'],
                'byteIdentical': a['byteIdentical'], 'normalizedForwardIdentity': a['normalizedForwardIdentity'],
                'normalizedInverseIdentity': a['normalizedInverseIdentity'],
                'rawInverseNormalizedIdentity': a['rawInverseNormalizedIdentity'],
                'inverseForwardNormalizedIdentity': a['inverseForwardNormalizedIdentity'],
                'audit': rec(EV / 'trial-02-static-field-audit.json')},
            'framePruning': {'inputSha256': p['input_sha256'], 'outputSha256': p['output_sha256'],
                'byteIdentical': p['input_sha256'] == p['output_sha256'], 'changedFrames': p['changed_frames'],
                'prunedSlots': p['pruned_slots'], 'audit': rec(EV / 'trial-02-pruning.json')},
            'acceptedArchive': rec(OWN / 'archives/accepted-adapted.jar'), 'acceptedArchiveEntry': entry})
    assert sum(r['framePruning']['changedFrames'] for r in stage_rows) == 247
    assert sum(r['framePruning']['prunedSlots'] for r in stage_rows) == 259
    save(EV / 'per-class-stage-audit.json', {'schema': 'input-controls-v8-class-stage-bindings-v1',
        'classes': stage_rows, 'allStageInputsOutputsAndNoOpsBound': True, 'stages': stage_summary})
    source_unit = {'owner': OWNER, 'source': rec(source), 'compilerInput': rec(h2),
        'sourceAndCompilerInputIdentical': True, 'sourceNamespaceBridge': None,
        'initialUnchangedSource': rec(h1), 'sourcePatch': rec(EV / 'trial-02-source.patch'),
        'initialProvenanceIsHistoricalH1Observation': True,
        'originalCompleteClosure': selection['originalClosure'], 'acceptedEntries': expected,
        'sourceVersionsAttempted': 2, 'completeEmittedVersions': 2, 'acceptedCompleteVersions': 1,
        'newDistinctLexicalUnits': 1, 'newOrdinaryClasses': 0, 'newAdaptedClasses': 2,
        'newDistinctClassIdentities': 2, 'mixedUnits': 0, 'partialUnits': 0, 'individualOnlyAcceptedUnits': 0,
        'frozenCheckpoint': 'f6236bd3d781cfab851946397d3eccfc41320677',
        'frozenCounts': {'ordinary': 251, 'adaptedExcludingOrdinary': 198, 'union': 449},
        'historicalHoldersExcluded': 92, 'concurrentGainsCounted': 0,
        'ordinaryManifestCreated': False, 'optionalSubsetInvocations': 0,
        'targetClassesLoadedOrExecuted': False, 'runtimeOrBehaviorClaims': False}
    save(EV / 'accepted-source-unit.json', source_unit)
    save(EV / 'retention-summary.json', {'proofSubprocesses': commands['recordedProofSubprocessCount'],
        'roleCounts': commands['roleCounts'], 'numericExitCounts': commands['numericExitCounts'],
        'stages': stage_summary, 'buildArchiveMembers': len(build_archive['members']),
        'acceptedArchiveMembers': len(accepted_archive['members']), 'buildFiles': len(build_files),
        'buildClassFiles': sum(p.suffix == '.class' for p in build_files),
        'candidateStageClassOccurrences': 8, 'allStrictSelectedOccurrences': 8,
        'strictMatchOccurrences': 3, 'strictMismatchOccurrences': 5,
        'newDistinctClassIdentities': 2, 'newCompleteLexicalUnits': 1,
        'protectedObservationCount': len(pins), 'noTargetRecompilationDuringFinalization': True})
    print(json.dumps({'prepared': True, 'commands': 23, 'buildArchiveMembers': len(build_files),
        'buildClassFiles': sum(p.suffix == '.class' for p in build_files), 'accepted': 2,
        'protectedUniquePaths': len(pins)}, indent=2))


def seal():
    assert (OWN / 'RESULT.md').is_file() and DOC.is_file()
    assert (OWN / 'RESULT.md').read_bytes() == DOC.read_bytes(), 'Result/doc must match exactly'
    assert not (OWN / 'inventory.json').exists()
    rows, pins, checked = checked_inputs()
    verified_commands = validate_commands(pins)
    assert verified_commands['recordedProofSubprocessCount'] == 23
    for kind in ('build', 'accepted'):
        a = load(EV / 'archive-readback.json')[kind]
        assert sha(ROOT / a['archive']['path']) == a['archive']['sha256']
        with zipfile.ZipFile(ROOT / a['archive']['path']) as z:
            assert z.testzip() is None
            for m in a['members']:
                assert hashlib.sha256(z.read(m['entry'])).hexdigest() == m['sha256']
                assert sha(ROOT / m['sourcePath']) == m['sha256']
    late = [r for r in checked if r['role'] != 'before-substantive-read']
    current = load(EV / 'setup-retrospective.json')['currentPythonRuntimeObservation']
    save(OWN / 'protected-hashes.json', {'schema': 'input-controls-v8-protected-inputs-v1',
        'createdAtUtc': now(), 'observationCount': len(rows), 'uniqueResolvedWindowsPaths': len(pins),
        'beforeSubstantiveReadObservations': len(rows) - len(late), 'afterInitialReadOnlyObservations': len(late),
        'pairedUnchanged': len(checked), 'allUnchanged': True, 'conflictingPathAliases': [],
        'observations': checked, 'separateCurrentOnlyEnvironmentObservation': current,
        'timingLimitations': ['Coordination README first pinned after its mandatory initial read.',
            'Python Store alias failed before pinning; retained setup failure receipt.',
            'The missing-tool pin attempt failed before persisting that call; exact original traceback/argv/exit unavailable.',
            'Earlier Python version observation is retrospective; current runtime details are after-only.',
            'A file hash does not claim full OS/JDK/Python-runtime closure.'],
        'terminalPairMeans': 'Only first observations classified before-substantive-read form genuine before/terminal-after pairs.'})
    save(EV / 'seal-checks.json', {'completedAtUtc': now(), 'matchingResultAndFabricDoc': True,
        'allProtectedHashesRechecked': True, 'proofCommandCount': 23,
        'allCommandInputsAndStreamsRechecked': True, 'allArchivesFullyReadBack': True,
        'targetCompilerHypotheses': 2, 'optionalSubsetInvocations': 0,
        'newOrdinaryIdentities': 0, 'newAdaptedIdentities': 2, 'newCompleteLexicalUnits': 1,
        'mixedUnits': 0, 'partialUnits': 0, 'backgroundJobsStartedByThisSession': 0,
        'remainingBackgroundMutations': 0, 'gitCommandsRun': 0, 'delegations': 0,
        'targetClassesLoadedOrExecuted': False, 'writesAfterInventory': False,
        'scope': 'owned artifacts and the matching new document; prior sealed trees and shared inputs untouched'})
    inventory_path = OWN / 'inventory.json'
    durable = sorted([p for p in OWN.rglob('*') if p.is_file() and p != inventory_path] + [DOC])
    paths = [rel(p) for p in durable]
    assert len(paths) == len(set(p.casefold() for p in paths)), 'Conflicting inventory alias'
    assert not any(p.suffix == '.class' for p in durable), 'Loose ignored class must be archived'
    inventory = {'schema': 'input-controls-v8-terminal-inventory-v1', 'createdAtUtc': now(),
        'scope': [rel(OWN) + '/**', rel(DOC)], 'excludedOnly': rel(inventory_path),
        'durableFileCountExcludingInventory': len(durable), 'ownedFileCountExcludingInventory': len(durable) - 1,
        'matchingDocumentCount': 1, 'ephemeralRows': 0,
        'ephemeralBuildRetention': rec(EV / 'archive-readback.json'),
        'conflictingPathAliases': [], 'files': [rec(p) for p in durable]}
    save(inventory_path, inventory)
    # No writes beyond this point. Verify exact membership and every saved digest.
    saved = load(inventory_path)
    actual = {rel(p) for p in OWN.rglob('*') if p.is_file() and p != inventory_path} | {rel(DOC)}
    assert actual == {r['path'] for r in saved['files']}
    for r in saved['files']:
        assert sha(ROOT / r['path']) == r['sha256']
    print(json.dumps({'sealed': True, 'inventory': rel(inventory_path), 'inventorySha256': sha(inventory_path),
        'durableFilesExcludingInventory': len(durable), 'ownedFilesExcludingInventory': len(durable) - 1,
        'matchingDocuments': 1, 'protectedObservations': len(rows), 'protectedUniquePaths': len(pins),
        'newOrdinaryClasses': 0, 'newAdaptedClasses': 2, 'newCompleteUnits': 1,
        'remainingBackgroundMutations': 0}, indent=2))


if __name__ == '__main__':
    if sys.argv[1:] == ['prepare']:
        prepare()
    elif sys.argv[1:] == ['seal']:
        seal()
    else:
        raise RuntimeError('Use once: prepare, then write matching documents, then seal')
