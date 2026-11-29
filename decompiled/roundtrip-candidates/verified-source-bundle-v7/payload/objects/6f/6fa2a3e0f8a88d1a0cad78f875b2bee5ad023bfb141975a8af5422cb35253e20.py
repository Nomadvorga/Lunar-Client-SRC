"""Offline config-store-v6 evidence audit. Does not invoke target compilers or load targets."""
from pathlib import Path
import hashlib
import json
import os
import shutil
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = ROOT / 'decompiled/roundtrip-candidates/config-store-v6'
EV = OWN / 'evidence'
DOCS = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
STORE = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
OLD = ROOT / 'decompiled/roundtrip-candidates/config-v5'


def sha(path):
    h = hashlib.sha256()
    with Path(path).open('rb') as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(chunk)
    return h.hexdigest()


def display(path):
    path = Path(path).resolve()
    if path.is_relative_to(ROOT):
        return path.relative_to(ROOT).as_posix()
    return str(path).replace(str(Path(os.environ['USERPROFILE'])), '${USERPROFILE}').replace('\\', '/')


def resolve(path):
    return Path(path.replace('${USERPROFILE}', os.environ['USERPROFILE'])) if ':' in path or path.startswith('${') else ROOT / path


def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8'))


def write(path, value):
    path = Path(path)
    if path.exists():
        raise FileExistsError(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2) + '\n', encoding='utf-8', newline='\n')


def record(path):
    return {'path': display(path), 'sha256': sha(path), 'bytes': Path(path).stat().st_size}


def protect():
    paths = [ROOT / 'lunar-original.jar', ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
             ROOT / 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md']
    paths += [DOCS / x for x in ['FIFTH-CYCLE.md', 'config-v5.md', 'dependency-inputs-v5.md']]
    for tree in ['config-v4', 'config-v5', 'ordinary-cycle-index-v5', 'dependency-inputs-v5']:
        paths += [p for p in (ROOT / 'decompiled/roundtrip-candidates' / tree).rglob('*') if p.is_file()]
    paths += [p for p in (DOCS / 'evidence/2026-11-29-fifth-cycle/adapted-cycle-index').rglob('*') if p.is_file()]
    paths += [ROOT / 'decompiled/render-complete/raw' / (STORE + '.java')]
    for tool in ['CompilationNamespaceView.java', 'RestoreSyntheticMethodNames.java', 'PruneDeadFrameLocals.java']:
        paths.append(ROOT / 'fabric-mod/tools/deobfuscation' / tool)
    for version in ['17.0.19.10', '21.0.11.10', '25.0.4.7', '8.0.492.9']:
        root = Path('C:/Program Files/Eclipse Adoptium') / ('jdk-' + version + '-hotspot')
        for name in ['release', 'bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'lib/src.zip', 'src.zip', 'lib/modules', 'lib/tools.jar', 'jre/lib/rt.jar']:
            if (root / name).is_file():
                paths.append(root / name)
    values = [record(p) for p in sorted(set(paths))]
    by_path = {x['path']: x['sha256'] for x in values}
    assert by_path['lunar-original.jar'] == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert by_path['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'] == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    write(EV / 'protected-before.json', {'schema': 'config-store-v6-protected-before-v1', 'files': values})
    print(json.dumps({'protectedInputs': len(values), 'originalAndOracleExpectedHashesConfirmed': True}))


def compiler_sources():
    selections = {
        'jdk.compiler/com/sun/tools/javac/jvm/Code.java': [(1270, 1350), (1820, 1885)],
        'jdk.compiler/com/sun/tools/javac/comp/LambdaToMethod.java': [(1, 1)],
        'jdk.compiler/com/sun/tools/javac/comp/TransTypes.java': [(1, 1)],
    }
    with zipfile.ZipFile(JDK / 'lib/src.zip') as archive:
        for name, ranges in selections.items():
            data = archive.read(name)
            lines = data.decode('utf-8').splitlines()
            needles = {
                'Code.java': ['types.erasure', 'lvar[i].sym.type', 'void emitStackMap', 'verification_type_info'],
                'LambdaToMethod.java': ['addSymbol(', 'CAPTURED_VAR', 'translateType', 'types.erasure', 'capturedVars', 'capturedLocals', 'capturedArgs'],
                'TransTypes.java': ['visitTypeCast', 'visitVarDef', 'types.erasure', 'visitIdent'],
            }[name.rsplit('/', 1)[1]]
            picked = set()
            for i, text in enumerate(lines):
                if any(needle in text for needle in needles):
                    picked.update(range(max(0, i - 10), min(len(lines), i + 15)))
            for start, end in ranges:
                picked.update(range(start - 1, min(len(lines), end)))
            write(EV / 'compiler' / (name.rsplit('/', 1)[1] + '.json'), {
                'sourceArchive': record(JDK / 'lib/src.zip'), 'entry': name,
                'entrySha256': hashlib.sha256(data).hexdigest(),
                'selection': 'Exact local installed source excerpts; no compiler invocation.',
                'lines': [{'line': i + 1, 'text': lines[i]} for i in sorted(picked)],
            })
    print(json.dumps({'compilerSourceEntriesRead': len(selections), 'targetCompilerInvocations': 0}))


def carry(source):
    """Carry authentic sealed bytes, without recompiling/replaying historical tools."""
    destination = EV / 'historical' / source.relative_to(OLD)
    if destination.exists():
        raise FileExistsError(destination)
    destination.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, destination)
    assert sha(source) == sha(destination)
    return {'source': record(source), 'carried': record(destination), 'byteIdentical': True}


def historical():
    old_inventory = load(OLD / 'inventory.json')
    for item in old_inventory['files']:
        assert sha(ROOT / item['path']) == item['sha256'], item['path']
    all_failures = load(OLD / 'evidence/all-selected-failure-observations.json')
    original_path = ROOT / 'lunar-original.jar'
    observations = []
    carried = []
    archive_count = 0
    class_count = 0
    with zipfile.ZipFile(original_path) as original:
        original_names = original.namelist()
        for observation in all_failures['observations']:
            report_path = ROOT / observation['report']
            assert sha(report_path) == observation['sha256']
            report = load(report_path)
            label = report_path.stem.split('-strict-', 1)[0]
            stage = report_path.stem.split('-strict-', 1)[1].split('-all-', 1)[0]
            inventory_path = OLD / 'evidence/class-bytes' / (label + '-' + stage + '-inventory.json')
            inventory = load(inventory_path)
            archive_path = ROOT / inventory['archive']
            assert sha(archive_path) == inventory['archiveSha256']
            expected = sorted(item['entry'] for item in report['results'])
            assert expected == inventory['selectedEntries']
            checks = []
            with zipfile.ZipFile(archive_path) as candidate:
                names = candidate.namelist()
                assert len(names) == len(set(names)) and sorted(names) == expected
                for name in names:
                    assert name.endswith('.class') and not name.startswith(('/', 'META-INF/')) and '..' not in name.split('/')
                for item in report['results']:
                    entry = item['entry']
                    digest = hashlib.sha256(candidate.read(entry)).hexdigest()
                    assert digest == item['recompiled_sha256']
                    assert original_names.count(entry) == 1
                    assert hashlib.sha256(original.read(entry)).hexdigest() == item['original_sha256']
                    recorded = [x for x in inventory['classes'] if x['path'].endswith('/' + entry)]
                    assert len(recorded) == 1 and recorded[0]['sha256'] == digest
                    checks.append({'entry': entry, 'candidateSha256': digest,
                                   'originalSha256': item['original_sha256'], 'savedStatus': item['status']})
            assert report['selected'] == len(expected) and not report['errors']
            assert report['unresolved'] == report['original_missing'] == 0
            for key in ['selected', 'matched', 'mismatched', 'unresolved', 'selected_scope_matches']:
                assert report[key] == observation[key]
            for source in [report_path, inventory_path, archive_path]:
                carried.append(carry(source))
            observations.append({'report': record(report_path), 'archive': record(archive_path),
                                 'selected': len(expected), 'matched': report['matched'],
                                 'mismatched': report['mismatched'], 'unresolved': report['unresolved'],
                                 'completeScopeMatches': report['selected_scope_matches'], 'classes': checks})
            archive_count += 1
            class_count += len(expected)
    for name in ['source-justification.md', 'namespace.json', 'evidence/all-selected-failure-observations.json',
                 'evidence/residual-analysis.json', 'evidence/trial-03-final-uncapped-facts.json',
                 'evidence/compiler-frame-type-evidence.json', 'evidence/compiler-option-evidence.json',
                 'evidence/experiment-register.json', 'evidence/evidence-path-redactions.json',
                 'evidence/v4-carried-evidence/original-00-javap.log',
                 'sources-trial-03/' + STORE + '.java']:
        carried.append(carry(OLD / name))
    assert len(observations) == 16 and archive_count == 16 and class_count == 44
    failed_observations = sum(not item['completeScopeMatches'] for item in observations)
    failures = sum(item['mismatched'] for item in observations)
    assert failures == len(all_failures['failures'])
    write(EV / 'historical-evidence-audit.json', {
        'schema': 'config-store-v6-saved-evidence-audit-v1', 'evidenceKind': 'metadata and byte-hash validation only',
        'sealedV5Inventory': record(OLD / 'inventory.json'), 'sealedV5InventoryFilesValidated': len(old_inventory['files']),
        'savedReports': len(observations), 'savedFailedScopeObservations': failed_observations,
        'savedNonmatchClassObservations': failures, 'savedStageClassObservations': class_count,
        'savedArchives': archive_count, 'completeHistoricalOutputClosuresRetained': True,
        'strictComparisonsReplayed': 0, 'newTargetClassFilesEmitted': 0,
        'historicalOriginalAndCandidateClassHashesChecked': True, 'carried': carried,
        'observations': observations,
        'unavailableEvidence': ['The four v5 inverse namespace audit.jsonl byte streams were not preserved in reviewed inventories. They remain unavailable; they are neither reconstructed nor claimed verified.'],
        'limits': ['Saved oracle statuses are carried, not remeasured.', 'Archive hash checks do not add strict structural matches or establish runtime/JVM verification.'],
    })
    ordinary_path = ROOT / 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
    manual_path = ordinary_path.with_name('manual-ordinary-index.json')
    adapted_path = DOCS / 'evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
    ordinary = load(ordinary_path)
    adapted = load(adapted_path)
    ordinary_entries = set(ordinary['ordinary_entries'])
    adapted_entries = set(adapted['cumulative_adapted_entries'])
    assert len(ordinary_entries) == 192 and len(adapted_entries) == 41
    assert not ordinary_entries.intersection(adapted_entries)
    assert STORE + '.class' not in ordinary_entries.union(adapted_entries)
    write(EV / 'new-identities.json', {
        'schema': 'config-store-v6-deduplicated-identities-v1',
        'ordinaryBaseline': record(ordinary_path), 'manualOrdinaryProofIndex': record(manual_path),
        'adaptedBaseline': record(adapted_path), 'baselineOrdinary': 192, 'baselineAdaptedExcludingOrdinary': 41,
        'baselineUnion': 233, 'newOrdinaryEntries': [], 'newAdaptedEntries': [],
        'newOrdinaryCount': 0, 'newAdaptedCount': 0, 'afterThisWorkstreamUnion': 233,
        'storeAlreadyCounted': False, 'historicalAcceptedDispatcherAndAnonymousNotRecounted': True,
    })
    print(json.dumps({'savedReportsValidated': len(observations), 'savedFailedScopes': failed_observations,
                      'savedNonmatchClassObservations': failures, 'archivedStageClasses': class_count,
                      'newOrdinary': 0, 'newAdapted': 0, 'targetCompilerInvocations': 0}))


def assess():
    compiler = {name: load(EV / 'compiler' / (name + '.json')) for name in ['Code.java', 'LambdaToMethod.java', 'TransTypes.java']}
    selected = {name: {line['line']: line['text'] for line in data['lines']} for name, data in compiler.items()}
    assert selected['Code.java'][1328] == '                Type vtype = lvar[i].sym.type;'
    assert selected['Code.java'][1330] == '                    vtype = types.erasure(vtype);'
    assert selected['LambdaToMethod.java'][2055] == '                        ret = new VarSymbol(SYNTHETIC | FINAL | PARAMETER, sym.name, types.erasure(sym.type), translatedSym) {'
    assert selected['LambdaToMethod.java'][432] == '                JCTree captured_local = make.Ident(fv).setType(fv.type);'
    with zipfile.ZipFile(JDK / 'lib/src.zip') as archive:
        for data in compiler.values():
            source = archive.read(data['entry'])
            assert hashlib.sha256(source).hexdigest() == data['entrySha256']
            lines = source.decode('utf-8').splitlines()
            for line in data['lines']:
                assert lines[line['line'] - 1] == line['text']
    residual = load(OLD / 'evidence/residual-analysis.json')['classes'][0]
    assert residual['entry'] == STORE + '.class' and residual['v5DifferenceCount'] == 1
    difference = residual['finalDifferences'][0]
    assert difference['fact'] == 'method/["IROOOHHROICCHORCICOCRCORHIRROH","()Ljava/util/Set;"]/Code/StackMapTable'
    write(EV / 'hypothesis-assessment.json', {
        'schema': 'config-store-v6-prior-to-compilation-assessment-v1',
        'disposition': 'BLOCKED_NO_DEFENSIBLE_NEW_REPRESENTATION_HYPOTHESIS',
        'newMaterialTargetHypothesesAdmitted': [], 'compilerExperimentsAdmitted': 0,
        'sourceTextChanged': False, 'newSourceUnitCreated': False,
        'newStaticEvidence': 'Both lambda capture parameters and live frame locals use erasure of the captured local symbol type in the installed JDK17 compiler. The lambda receiver expression does not substitute a new captured symbol.',
        'frameCompilerSource': {'artifact': record(EV / 'compiler/Code.java.json'), 'lines': [1328, 1329, 1330, 1331]},
        'captureCompilerSource': {'artifact': record(EV / 'compiler/LambdaToMethod.java.json'), 'lines': [430, 431, 432, 433, 2054, 2055, 2056, 2057, 2058, 2059, 2060, 2061]},
        'reviewedFamiliesNotExperiments': [
            {'family': 'Existing concrete local plus interface receiver upcast', 'new': False,
             'reason': 'Already ruled out in v5: receiver method selection can change to Set.add, but captured-symbol erasure still supplies LinkedHashSet to both synthetic helper and invokedynamic. Not an eligible retry.'},
            {'family': 'Inferred var, intersection or type-variable local with differently projected lambda use', 'newStaticAssessment': True,
             'reason': 'Changing the erased type of a single captured symbol changes both compiler paths together. An intersection or inferred local does not create a separately typed capture symbol. No material decoupling evidence, so no target compilation admitted.'},
            {'family': 'Separate Set alias or pattern variable whose slot could share a concrete local', 'newStaticAssessment': True,
             'reason': 'The original method has exactly one collection store at PC7, an iterator store at PC17, the loop element store at PC36, and direct aload_1 at PC47 before invokedynamic. A separate alias requires a material data-movement/control-flow change absent from these instructions. No demonstrated installed-compiler alias elision or safe source lowering, so no target compilation admitted.'},
            {'family': 'Different javac release, alternate compiler or whole-frame recomputation', 'newStaticAssessment': False,
             'reason': 'No original-bytecode-backed compiler-specific lowering hypothesis was established. Changing compiler version or recalculating/refining live frames without such a hypothesis is outside this bounded source-representation attempt. No alternative compiler availability or universal impossibility claim is made.'},
        ],
        'originalInstructionWitness': {
            'carriedDisassembly': record(EV / 'historical/evidence/v4-carried-evidence/original-00-javap.log'),
            'lineRanges': [[348, 400], [72, 72], [107, 110]],
            'allocation': {'pc': 0, 'owner': 'java/util/LinkedHashSet'},
            'collectionStorePc': 7, 'iteratorStorePc': 17, 'loopElementStorePc': 36,
            'addCallPc': 39, 'addCallOwner': 'java/util/Set', 'captureLoadPc': 47,
            'captureCallPc': 48, 'captureDescriptor': '(Ljava/util/Set;)Ljava/util/function/Predicate;',
            'originalLiveFramePcs': [18, 59], 'originalLiveFrameType': 'java/util/LinkedHashSet',
        },
        'savedRemainingDifference': difference,
        'boundedConclusion': 'No eligible new compiler experiment. Preserve the existing store MISMATCH. This is not a theorem excluding all Java sources or all compilers.',
    })
    pins = {item['path']: item for item in load(EV / 'protected-before.json')['files']}
    tools = []
    for name, role in [
        ('RecoveredClassVerifier.java', 'Unchanged strict oracle; historical reports carried, no invocation'),
        ('CompilationNamespaceView.java', 'Historical five-alias compiler lookup/inverse restoration; no new view or restore'),
        ('RestoreSyntheticMethodNames.java', 'Historical exact descriptor/access/name restoration; no new name map'),
        ('PruneDeadFrameLocals.java', 'Historical uniform-compact-v1 dead-local pruning; never refines live reference types; not run'),
    ]:
        tools.append({'source': pins['fabric-mod/tools/deobfuscation/' + name], 'role': role, 'newInvocations': 0})
    write(EV / 'tool-map.json', {
        'schema': 'config-store-v6-tool-map-v1', 'sharedToolsModified': False, 'sharedTools': tools,
        'ownedAuditTool': display(Path(__file__)),
        'ownedAuditRole': 'JSON/source-archive/ZIP hash and closure audit only; no class loading, target compilation, bytecode transformation or equivalence-oracle execution',
        'realInstalledCompilerSource': record(JDK / 'lib/src.zip'),
        'dependencyCatalog': record(ROOT / 'decompiled/roundtrip-candidates/dependency-inputs-v5/local-supplier-catalog.json'),
        'dependencyUse': 'Catalog read for boundary awareness only; no dependency view, classpath, download, stub or target compiler invocation in v6.',
        'historicalNamespaceSpecification': record(EV / 'historical/namespace.json'),
        'sourceOwner': STORE, 'outOfScopeAcceptedSourcesNotCompiled': ['dispatcher', 'dispatcher anonymous registry', 'helpers', 'manager', 'migrations'],
        'newClassStages': [], 'newTypeNameFrameMemberMaps': [],
    })
    write(EV / 'experiment-register.json', {
        'schema': 'config-store-v6-bounded-experiment-register-v1',
        'targetCompilerExperimentLimit': 3, 'targetCompilerExperimentsUsed': 0,
        'finalPassingCompleteSourceSubsetLimit': 1, 'finalSubsetCompilationsUsed': 0,
        'experiments': [], 'newTargetCompilerFailures': [], 'newOracleFailures': [],
        'newTargetClassFilesEmitted': 0, 'newClosureClassesStrictlyCompared': 0,
        'stopReason': 'No defensible genuinely new source/compiler representation hypothesis survived the installed-compiler and sealed-bytecode assessment.',
        'unchangedJavacOrLivenessRetries': 0, 'oldMeasurementsReplayed': 0,
        'originalFramesGrafted': False, 'liveTypeGuessesApplied': False,
        'constantPoolEntriesInserted': False, 'metadataStripped': False,
        'oracleWeakened': False, 'targetClassesLoadedOrExecuted': False,
    })
    history = load(EV / 'historical-evidence-audit.json')
    write(EV / 'all-failed-scopes.json', {
        'schema': 'config-store-v6-all-failed-scopes-v1',
        'newFailedScopes': [], 'newCompilerFailedScopes': [], 'newOracleFailedScopes': [],
        'savedV5FailedScopeObservations': history['savedFailedScopeObservations'],
        'savedV5NonmatchClassObservations': history['savedNonmatchClassObservations'],
        'carriedUnmodifiedFullFailureProof': record(EV / 'historical/evidence/all-selected-failure-observations.json'),
        'savedFinalFullScopeCounts': {'selected': 3, 'matched': 2, 'mismatched': 1, 'unresolved': 0},
        'savedStoreStatus': 'MISMATCH', 'savedStoreResidualFactCount': 1,
        'noHistoricalFailureReclassifiedAsPass': True,
    })
    write(EV / 'final-source-closure.json', {
        'schema': 'config-store-v6-source-closure-v1', 'sourceOwner': STORE,
        'newPassingCompleteSourceUnits': [], 'newPassingSubset': None,
        'newCompleteClosureProven': False, 'newTargetClassFilesEmitted': 0,
        'historicalStoreSource': record(EV / ('historical/sources-trial-03/' + STORE + '.java')),
        'historicalStoreSourceStatus': 'MISMATCH', 'historicalFullScopeFailureRetained': True,
        'allHistorical16StageClosureArchivesRetainedAndBoundToReports': True,
        'acceptedDispatcherClosureNotRerunOrCounted': True,
    })
    write(EV / 'historical-no-replay-receipt.json', {
        'schema': 'config-store-v6-historical-no-replay-v1',
        'evidenceAudit': record(EV / 'historical-evidence-audit.json'),
        'oldCompilerInvocationsReplayed': 0, 'oldTransformationsReplayed': 0,
        'oldOracleInvocationsReplayed': 0, 'oldInterpreterOrFixtureRunsReplayed': 0,
        'carriedHistoricalTargetClasses': 'All 44 stage-class observations in 16 authentic existing archives, hash-checked against saved full selected reports. These are old bytes, not new outputs or gains.',
        'fourHistoricalInverseAuditJsonlStreamsRemainUnavailable': True,
    })
    print(json.dumps({'assessment': 'BLOCKED_NO_DEFENSIBLE_NEW_REPRESENTATION_HYPOTHESIS',
                      'newCompilerExperiments': 0, 'newPassingCompleteSourceUnits': 0,
                      'newOrdinary': 0, 'newAdapted': 0}))


def seal():
    before = load(EV / 'protected-before.json')['files']
    after = []
    for item in before:
        now = record(resolve(item['path']))
        assert now == item, item['path']
        after.append({'path': item['path'], 'beforeSha256': item['sha256'], 'afterSha256': now['sha256'],
                      'bytes': now['bytes'], 'unchanged': True})
    assert len(after) == 536
    write(OWN / 'protected-hashes.json', {'schema': 'config-store-v6-protected-hashes-v1',
          'protectedInputCount': len(after), 'allUnchanged': True, 'files': after})
    history = load(EV / 'historical-evidence-audit.json')
    for pair in history['carried']:
        assert record(resolve(pair['source']['path'])) == pair['source']
        assert record(resolve(pair['carried']['path'])) == pair['carried']
    assert (OWN / 'RESULT.md').is_file() and (DOCS / 'config-store-v6.md').is_file()
    assert not list(OWN.rglob('*.class'))
    assert not (ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-store-v6.json').exists()
    register = load(EV / 'experiment-register.json')
    assert register['targetCompilerExperimentsUsed'] == register['finalSubsetCompilationsUsed'] == 0
    assert load(EV / 'new-identities.json')['afterThisWorkstreamUnion'] == 233
    assert len(history['observations']) == 16 and history['savedStageClassObservations'] == 44
    write(EV / 'final-validation.json', {
        'schema': 'config-store-v6-final-validation-v1', 'passed': True,
        'protectedInputsUnchanged': len(after), 'savedReportsValidated': 16,
        'savedArchivesValidated': 16, 'savedStageClassObservationsValidated': 44,
        'savedFailedScopeObservationsPreserved': 15, 'savedNonmatchClassObservationsPreserved': 26,
        'newTargetCompilerInvocations': 0, 'newFinalSubsetInvocations': 0, 'newOracleInvocations': 0,
        'newOrdinary': 0, 'newAdapted': 0, 'baselineOrdinary': 192,
        'baselineNonordinaryAdapted': 41, 'baselineUnionUnchangedByThisWorkstream': 233,
        'noLooseClassFiles': True, 'registeredManifestCreated': False,
        'terminalInventoryWrittenByParentAfterObservedAuditChildExit': True,
    })
    print(json.dumps({'passed': True, 'protectedInputsUnchanged': len(after), 'newMatches': 0}))


def run_action(action):
    """Record real subprocess exits before terminal inventory creation."""
    assert action in ['assess', 'seal']
    directory = EV / 'commands'
    directory.mkdir(parents=True, exist_ok=True)
    stdout_path = directory / (action + '.stdout.log')
    stderr_path = directory / (action + '.stderr.log')
    receipt_path = directory / (action + '.json')
    assert not any(p.exists() for p in [stdout_path, stderr_path, receipt_path])
    args = [sys.executable, '-B', str(Path(__file__).resolve()), action]
    with stdout_path.open('xb') as stdout, stderr_path.open('xb') as stderr:
        result = subprocess.run(args, cwd=ROOT, stdout=stdout, stderr=stderr, timeout=120)
    write(receipt_path, {'schema': 'config-store-v6-observed-command-v1',
          'command': [display(x) if i in [0, 2] else x for i, x in enumerate(args)],
          'pathAlias': '${USERPROFILE} is the existing user-profile directory; . is the repository root',
          'workingDirectory': '.', 'exit': result.returncode, 'pythonExecutable': record(Path(sys.executable)),
          'stdout': record(stdout_path), 'stderr': record(stderr_path), 'targetCompilerOrOracle': False})
    print(stdout_path.read_text(encoding='utf-8', errors='replace'), end='')
    if result.returncode:
        print(stderr_path.read_text(encoding='utf-8', errors='replace'), end='', file=sys.stderr)
        raise SystemExit(result.returncode)
    if action == 'seal':
        invocations = load(EV / 'prior-command-observations.json')['commands']
        for name in ['assess', 'seal']:
            receipt = directory / (name + '.json')
            invocations.append({'command': ['py', '-3', '-B', display(Path(__file__)), 'run', name],
                                'observedChildReceipt': record(receipt), 'observedChildExit': load(receipt)['exit']})
        write(EV / 'invocation-inventory.json', {
            'schema': 'config-store-v6-invocation-inventory-v1', 'commands': invocations,
            'allSevenOuterShellCommands': len(invocations), 'recordedChildAuditProcesses': 2,
            'newTargetCompilerExperiments': 0, 'finalPassingSourceSubsetCompilations': 0,
            'javaToolBuilds': 0, 'targetOracleInvocations': 0, 'transformerInvocations': 0,
            'fixtureOrInterpreterInvocations': 0, 'newCompilerFailures': [], 'newAuditFailures': [],
            'limits': 'The first five commands are retrospective observations of actual client tool results. The last two audit child process exits have direct subprocess receipts. Outer wrapper results are additionally confirmed by the client tool response.',
        })
        files = [p for p in OWN.rglob('*') if p.is_file() and p.name != 'inventory.json']
        files.append(DOCS / 'config-store-v6.md')
        write(OWN / 'inventory.json', {'schema': 'config-store-v6-terminal-inventory-v1',
              'root': '.', 'selfExcluded': True, 'files': [record(p) for p in sorted(files)]})
        inventory = load(OWN / 'inventory.json')
        assert len(inventory['files']) == len(files)
        for item in inventory['files']:
            assert record(resolve(item['path'])) == item
        print(json.dumps({'terminalInventory': record(OWN / 'inventory.json'),
                          'durableOwnedArtifactsExcludingInventory': len(files), 'terminalReadbackPassed': True}))


if __name__ == '__main__':
    actions = {'protect': protect, 'compiler-sources': compiler_sources, 'historical': historical,
               'assess': assess, 'seal': seal}
    if len(sys.argv) == 3 and sys.argv[1] == 'run':
        run_action(sys.argv[2])
    else:
        assert len(sys.argv) == 2 and sys.argv[1] in actions
        actions[sys.argv[1]]()
