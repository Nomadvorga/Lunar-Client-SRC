"""Terminal evidence seal. No target process, compiler, transform, or Git calls."""
import collections, gzip, json, pathlib, platform, sys
from audit import ROOT, SCOPE, now, sha, save
from workflow import BUILD, ENTRY, SOURCE, JDK8, JDK21, safe_read, relative, binarysha

DOC = ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v8.md'

def checked_report(directory):
    pins = json.loads((directory/'strict.report-pins.json').read_text())
    gz = directory/'strict.full.json.gz'
    assert sha(gz) == pins['gzipSha256']
    data = gzip.decompress(gz.read_bytes())
    assert binarysha(data) == pins['fullSha256'] and len(data) == pins['fullBytes']
    return json.loads(data), {'path':relative(gz),'sha256':sha(gz),
                              'expandedSha256':binarysha(data),'expandedBytes':len(data)}

def seal():
    if (SCOPE/'inventory.json').exists():
        raise RuntimeError('Already sealed; no postseal writes')
    started = now()
    selection = json.loads((SCOPE/'selection.json').read_text())
    rawdir = SCOPE/'evidence/trials/hypothesis-1'
    finaldir = SCOPE/'evidence/adapted'
    trial = json.loads((rawdir/'trial.json').read_text())
    rawreport, rawbinding = checked_report(rawdir)
    finalreport, finalbinding = checked_report(finaldir)
    assert trial['compiler']['exit'] == 0
    assert rawreport['selected'] == rawreport['mismatched'] == 1
    assert finalreport['selected'] == finalreport['matched'] == 1
    assert finalreport['mismatched'] == finalreport['unresolved'] == 0
    assert not trial['closure']['missing'] and not trial['closure']['extra']
    rawarchive, finalarchive = rawdir/'emitted-classes.zip', finaldir/'whole-stage-output.zip'
    raw, final = safe_read(rawarchive),safe_read(finalarchive)
    assert set(raw) == set(final) == {ENTRY}
    result = finalreport['results'][0]
    assert binarysha(final[ENTRY]) == result['recompiled_sha256']
    assert binarysha(raw[ENTRY]) == rawreport['results'][0]['recompiled_sha256']
    src = SCOPE/'sources'/SOURCE
    snap = rawdir/'sources'/SOURCE
    expectedsource = selection['sourceUnits'][0]['sourceSha256']
    assert sha(src) == sha(snap) == expectedsource
    oldscreenpath = ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v7/evidence/screening.json'
    oldscreen = json.loads(oldscreenpath.read_text())
    save(SCOPE/'evidence/historical-no-replay.json', {
        'observedAtUtc':now(),'operation':'Read saved evidence only; no historical trial replay',
        'screening':{'path':relative(oldscreenpath),'sha256':sha(oldscreenpath)},
        'relevantRows':[r for r in oldscreen['rows'] if any(x in r['source'] for x in ['EventBus.java','ReflectiveConsumer.java','roundtrip/ApolloRequest.java'])],
        'acceptedOwnersNotRecompiled':['ApolloRoundtripManager','ApolloPaginationManager','UncertainFuture','ApolloModule','ApolloStatsThread'],
        'earlierKnownFailuresNotRetried':['ApolloStatsManager','AbstractApolloPlayer','ApolloVersionManager'],
        'unsupportedAttributeStripping':False})
    baselinepath = ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
    historicalpath = ROOT/'decompiled/roundtrip-candidates/apollo-protobuf-v6/selection.json'
    baseline = json.loads(baselinepath.read_text())
    historical = json.loads(historicalpath.read_text())['historical92_entries']
    assert len(baseline['classes']) == 449 and len(set(historical)) == 92
    overlap = sorted(set(final) & ({r['entry'] for r in baseline['classes']}|set(historical)))
    assert not overlap
    save(SCOPE/'evidence/deduplication.json', {
        'baseline':{'path':relative(baselinepath),'sha256':sha(baselinepath),
                    'ordinary':251,'adapted':198,'union':449},
        'historical':{'path':relative(historicalpath),'sha256':sha(historicalpath),'excludedDistinct':92},
        'selected':sorted(final),'baselineOrHistoricalOverlap':overlap,
        'concurrentCycleEightTreesConsumed':False})
    prune = json.loads((finaldir/'pruning.json').read_text())
    assert prune['status'] == 'PRUNED_PENDING_EXTERNAL_STRICT_GATE'
    assert prune['protected_inputs_unchanged'] and len(prune['classes']) == 1
    assert prune['classes'][0]['only_stackmap_attribute_bytes_and_lengths_changed']
    assert prune['classes'][0]['idempotent']
    accepted = {'entry':ENTRY,'pipeline':'adapted',
        'source':relative(src),'sourceSha256':expectedsource,'sourceUnitComplete':True,
        'originalArchive':'lunar-original.jar','originalArchiveSha256':sha(ROOT/'lunar-original.jar'),
        'originalClassSha256':result['original_sha256'],
        'rawCompilerClassSha256':binarysha(raw[ENTRY]),'candidateSha256':binarysha(final[ENTRY]),
        'rawArchive':{'path':relative(rawarchive),'sha256':sha(rawarchive)},
        'finalArchive':{'path':relative(finalarchive),'sha256':sha(finalarchive)},
        'strictReport':finalbinding,'strictResult':result,
        'sourceCompilerInputBridge':{'kind':'identity/no-op','sourceSha256':expectedsource,
                                     'compilerInputSha256':expectedsource},
        'transformation':{'kind':'existing candidate-only uniform compact dead-local pruning',
                          'report':relative(finaldir/'pruning.json'),
                          'reportSha256':sha(finaldir/'pruning.json')},
        'finalSelectionStage':{'kind':'identity/no-op','inputSha256':binarysha(final[ENTRY]),
                               'outputSha256':binarysha(final[ENTRY]),'classBytesRewritten':False}}
    save(SCOPE/'accepted-entries.json', {'newOrdinary':0,'newAdapted':1,
        'newDistinctIdentities':1,'completeSourceUnits':1,'whollyAdaptedCompleteUnits':1,
        'mixedUnits':0,'partialUnits':0,'individualOnlyUnits':0,'entries':[accepted]})
    save(SCOPE/'evidence/source-unit-closure-and-stages.json', {
        'source':SOURCE,'sourceSha256':expectedsource,'compilerInputSha256':expectedsource,
        'sourceRepair':'none; raw CFR bytes copied unchanged','originalClosure':[ENTRY],
        'compilerEmittedClosure':sorted(raw),'adaptedClosure':sorted(final),
        'syntheticMethodsRetained':['accept(Ljava/lang/Object;)V'],
        'originalNestedAnonymousClassEntries':[],'emittedNestedAnonymousClassEntries':[],
        'stages':[
          {'stage':'raw-source-to-compiler-input','kind':'identity/no-op','inputSha256':expectedsource,'outputSha256':expectedsource},
          {'stage':'JDK8 compiler','inputSourceSha256':expectedsource,'outputArchive':relative(rawarchive),'outputArchiveSha256':sha(rawarchive),'classes':trial['outputArchive']['entries'],'compilerExit':0,'strictExit':1,'strictReport':rawbinding},
          {'stage':'candidate-only-dead-local-adaptation','inputClassSha256':binarysha(raw[ENTRY]),'outputClassSha256':binarysha(final[ENTRY]),'byteIdentical':False,'report':relative(finaldir/'pruning.json'),'reportSha256':sha(finaldir/'pruning.json'),'strictExit':0,'strictReport':finalbinding},
          {'stage':'accepted-selection','kind':'identity/no-op','inputClassSha256':binarysha(final[ENTRY]),'outputClassSha256':binarysha(final[ENTRY]),'archive':relative(finalarchive),'archiveSha256':sha(finalarchive)}],
        'completeCompilerScopeSucceeded':True,'rawStrictScopeFailed':True,
        'completeAdaptedStrictScopeSucceeded':True,'mixedSourceUnit':False,
        'failedFullCompilerScope':False,'ordinaryPromotion':False})
    invocations = []
    for p in sorted((SCOPE/'evidence').rglob('*.invocation.json')):
        rec = json.loads(p.read_text())
        assert isinstance(rec['exit'],int)
        invocations.append({'path':relative(p),'sha256':sha(p),**rec})
    assert len(invocations) == 9
    save(SCOPE/'evidence/invocation-inventory.json', {
        'childInvocations':invocations,'childInvocationCount':len(invocations),
        'newTargetCompilerHypotheses':1,'optionalPassingSubsetCompiles':0,
        'compilerInvocations':1,'strictInvocations':2,'adapterInvocations':1,
        'javapInvocations':3,'versionInvocations':2,'historicalTrialsReplayed':0,
        'foregroundWrappers':[
          {'argv':['py','-3','-B','decompiled/roundtrip-candidates/apollo-runtime-v8/workflow.py','prepare'],'shellExit':0},
          {'argv':['py','-3','-B','decompiled/roundtrip-candidates/apollo-runtime-v8/workflow.py','trial'],'shellExit':0},
          {'argv':['py','-3','-B','decompiled/roundtrip-candidates/apollo-runtime-v8/workflow.py','adapt'],'shellExit':0},
          {'argv':['py','-3','-B','decompiled/roundtrip-candidates/apollo-runtime-v8/inspect_bytes.py'],'shellExit':0}],
        'wrapperQualification':'Shell exits confirmed in tool results; wrapper start/end timestamps and top-level stdout were not separately captured. Every target compiler/oracle/adapter/disassembly/version child has native argv, exact numeric exit, timestamps and complete stdout/stderr.',
        'initialSetupFailures':'evidence/initial-discovery-receipt.json',
        'newHelperFailures':['evidence/seal-failure-001.json'],'backgroundProcessesStarted':0})
    # Preserve the initial helper revision from the exact recorded additive patch.
    # It is retrospective reconstruction, not a fabricated pre-execution snapshot.
    driver = (SCOPE/'workflow.py').read_text(encoding='utf-8')
    prior = driver.split('\ndef adapt():',1)[0] + "\nif __name__ == '__main__':\n    {'prepare': prepare, 'trial': trial}[sys.argv[1]]()\n"
    priorpath = SCOPE/'evidence/helper-development/workflow-before-adapt.reconstructed.py'
    priorpath.parent.mkdir(parents=True, exist_ok=True)
    priorpath.write_text(prior,encoding='utf-8')
    save(SCOPE/'evidence/helper-development/revisions.json', {
        'initialDriver':{'path':relative(priorpath),'sha256':sha(priorpath),
                         'role':'Reconstructed from exact initial Add File patch and subsequent additive adapter patch; not contemporaneously hashed.'},
        'finalDriver':{'path':relative(SCOPE/'workflow.py'),'sha256':sha(SCOPE/'workflow.py')},
        'targetSourceChanged':False,'targetCompilerTrialsRepeated':False})
    # Account for every ignored build artifact by an exact durable representation.
    buildrows = []
    for p in sorted(BUILD.rglob('*')):
        if not p.is_file():
            continue
        rel = p.relative_to(BUILD).as_posix()
        if p.suffix == '.class':
            if rel.startswith('hypothesis-1/classes/'):
                durable, entry = rawarchive, rel[len('hypothesis-1/classes/'):]
            elif rel.startswith('adapted/compiler-input/'):
                durable, entry = rawarchive, rel[len('adapted/compiler-input/'):]
            elif rel.startswith('adapted/pruned-classes/'):
                durable, entry = finalarchive, rel[len('adapted/pruned-classes/'):]
            else:
                raise RuntimeError('Unmapped build class ' + rel)
            assert binarysha(safe_read(durable)[entry]) == sha(p)
            binding = {'kind':'exact-archive-entry','archive':relative(durable),
                       'archiveSha256':sha(durable),'entry':entry}
        elif p.name == 'strict.full.json':
            directory = rawdir if rel.startswith('hypothesis-1/') else finaldir
            durable = directory/'strict.full.json.gz'
            assert gzip.decompress(durable.read_bytes()) == p.read_bytes()
            binding = {'kind':'lossless-gzip','path':relative(durable),'sha256':sha(durable)}
        elif rel == 'adapted/pruning.json':
            durable = finaldir/'pruning.json'
            assert sha(durable) == sha(p)
            binding = {'kind':'exact-file','path':relative(durable),'sha256':sha(durable)}
        else:
            raise RuntimeError('Unmapped ignored build file ' + rel)
        buildrows.append({'ephemeralPath':relative(p),'sha256':sha(p),'bytes':p.stat().st_size,'durableBinding':binding})
    save(SCOPE/'evidence/ignored-build-preservation.json', {
        'observedAtUtc':now(),'allFilesPreserved':True,'rows':buildrows,
        'terminalInventoryContainsOnlyDurableArtifacts':True})
    before = json.loads((SCOPE/'evidence/protected-before.json').read_text())
    pairs = []
    seen = {}
    for row in before['observations']:
        p = pathlib.Path(row['resolvedPath']).resolve()
        key = str(p).casefold()
        if key in seen and seen[key] != row['sha256']:
            raise RuntimeError('Conflicting path aliases')
        seen[key] = row['sha256']
        current = sha(p)
        assert current == row['sha256']
        pairs.append({**row,'beforeSha256':row['sha256'],'afterSha256':current,
                      'afterObservedAtUtc':now(),'unchanged':True,
                      'timingQualification':('Mandatory initial README read preceded its before-experiment pin; not a before-first-read guarantee.' if row['path'].endswith('cycle-v8-coordination/README.md') else 'Pinned before substantive consumption/execution; generated source identity is bound separately to the pinned raw source.')})
    afteronlypaths = [JDK21/'bin/server/jvm.dll',JDK21/'bin/java.dll',
                      JDK8/'jre/bin/server/jvm.dll',
                      pathlib.Path('C:/Users/PC/AppData/Local/Microsoft/WindowsApps/py.exe')]
    afteronly = []
    for p in afteronlypaths:
        if p.is_file():
            row = {'resolvedPath':str(p.resolve()),'path':str(p),
                   'observedAtUtc':now(),'role':'after-only environment; no retrospective before guarantee'}
            try:
                row['sha256'] = sha(p)
                row['hashStatus'] = 'HASHED'
            except OSError as error:
                row['sha256'] = None
                row['hashStatus'] = 'UNAVAILABLE'
                row['diagnostic'] = str(error)
            afteronly.append(row)
    save(SCOPE/'protected-hashes.json', {
        'schema':'apollo-runtime-v8-protected-input-pairs','assignmentDate':'2026-11-30',
        'actualSealStartedAtUtc':started,'actualObservedAtUtc':now(),
        'clockQualification':'Actual system UTC is preserved even when its date precedes the harness assignment date.',
        'pairs':pairs,'uniqueResolvedWindowsPaths':len(seen),'allPairedUnchanged':True,
        'afterOnlyEnvironment':afteronly,
        'environment':{'pythonExecutable':sys.executable,'pythonVersion':sys.version,
                       'platform':platform.platform(),'cwd':str(ROOT)},
        'environmentCoverage':'Specified executables/JDK archives and after-only DLL observations; not an exhaustive loaded-system-library attestation.',
        'generatedSources':{'beforeEvidence':'selection.json','sourceSha256':expectedsource,
                            'afterSha256':sha(src),'unchanged':True},
        'discoveryBeforePins':'Mandatory coordination read, directory names, tool executable lookup and initial failed Python alias; no target execution or substantive raw-source/archive inspection.'})
    text = f'''# Apollo runtime v8 — complete ReflectiveConsumer recovery

Assignment date: November 30, 2026. Original cycle-eight agent 3 of 15. Actual evidence timestamps retain the machine UTC clock (beginning November 29, 2026); they are not relabeled as the assignment date.

**New ordinary: 0. New adapted: 1. New distinct classes: 1. Complete source units: 1, wholly adapted. Mixed, partial, and individual-only units: 0.**

The exact accepted entry is `{ENTRY}`. It is absent from all 449 frozen seventh-cycle identities (251 ordinary / 198 adapted) and the separate 92 historical option-holder exclusions. The frozen HEAD is the coordinator-provided `f6236bd3d781cfab851946397d3eccfc41320677`; this agent ran no Git command and did not independently query HEAD. Concurrent eighth-cycle trees were not consumed.

The unchanged raw CFR source `{SOURCE}` compiled with the installed JDK8 javac, `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none` and an empty sourcepath. Compiler exit **0**, complete emitted closure **one class**. The compiler-generated `accept(Object)` Consumer bridge is retained inside that class; the original has no nested or anonymous class outputs. No source repair or compiler-input identifier bridge was needed. Source and compiler-input SHA-256: `{expectedsource}`.

The compiler classpath is a new genuine two-entry declaration view: unchanged original `Event.class` and unchanged local Lombok 1.18.30 `Generated.class`. Donor archive and class hashes, exact view entries, selected-owner exclusion, duplicate-entry rejection and selected multi-release ambiguity rejection are saved in `evidence/declaration-view.json`. No entire donor archive was appended, no stub was fabricated, and no selected original implementation replaced a source output. These dependencies supply ABI only; their behavior is not newly verified.

| Stage | Compiler exit | Strict exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| New hypothesis 1, complete JDK8 output | 0 | 1 | 1 | 0 | 1 | 0 |
| Existing candidate-only dead-local adapter | — | 0 | 1 | 1 | 0 | 0 |

Original class SHA-256: `{result['original_sha256']}`. Raw compiler class SHA-256: `{binarysha(raw[ENTRY])}`. Accepted adapted class SHA-256: `{binarysha(final[ENTRY])}`.

The failed raw strict report contains exactly one StackMapTable fact difference in `accept(Event)`. The unchanged existing `PruneDeadFrameLocals` uniform compact policy prunes **{prune['classes'][0]['pruned_slots']} dead local slots across {prune['classes'][0]['changed_frames']} frames**, using candidate instructions only. It receives no original archive, does not insert constant-pool entries and preserves all non-frame bytes. Its native liveness, category, idempotence and preservation checks passed. The independent inspection helper confirms byte-for-byte preservation of the constant pool, instructions, maxima, exception tables and every non-StackMapTable byte; malformed/truncated inspection controls are also retained. The unchanged source-launched oracle then reports one MATCH, exit 0, under `resolved-class-structure-v1`. This is adapted evidence; no ordinary manifest or coordinator report was fabricated.

One of at most three target compiler hypotheses was used; no optional passing-subset compilation was needed. Actual child invocations: **9** — one compiler, two strict oracle checks, one adapter, three javap disassemblies and two version checks. All child invocations have native executable/argv, numeric exit, actual UTC timestamps and full stdout/stderr. There was no failed full compiler scope. The full raw strict failure and successful adapted scope are both retained, including all selected differences/errors and complete original-only lists in lossless, SHA-pinned gzip reports with checked readback. Exact source snapshots, emitted class archives, full nested sets, declaration-view provenance, archive readbacks, candidate-only preservation, transformation/native SHA links and identity/no-op stages are durable. The initial unavailable `python` alias and unavailable `rg` search are honestly recorded; their uncaptured child exit/time details are not invented. The initial seal helper exited 1 because the WindowsApps py.exe alias cannot be opened as an ordinary file. Its exact failed helper and traceback are preserved in `evidence/seal-failure-001.json`; partial-state readback preceded the narrow recovery, which records an after-only unavailable hash and reruns evidence assembly only. No compiler, adapter or oracle was replayed. Top-level wrapper stdout/timestamps were not independently captured; shell exits are recorded from tool results. The initial driver revision is explicitly marked as reconstructed from the exact edit patches, not a contemporaneous hash.

Saved seventh-cycle screening was inspected rather than replayed. EventBus remains excluded because the enclosing class has unsupported RuntimeInvisibleTypeAnnotations; its EventResult nested class was not harvested as a partial unit. ApolloRequest is similarly excluded for its unsupported field type annotation. Accepted module/stats/roundtrip/pagination/future owners were not recompiled. Known stats declaration-order, Deprecated metadata, version-switch and configuration-frame failures were not retried. Public APIs, event payloads, common/Timer values and protobuf owners remain outside this helper selection. No scheduler, event consumer, reflection, original client class or candidate class was loaded or executed.

Durable root: `decompiled/roundtrip-candidates/apollo-runtime-v8/`. Main handoff: `accepted-entries.json`, `selection.json`, `protected-hashes.json`, `evidence/source-unit-closure-and-stages.json`, `evidence/invocation-inventory.json` and terminal `inventory.json`. Exact compiler arguments are in `evidence/trials/hypothesis-1/compiler.expanded.args`. Disposable `fabric-mod/build/apollo-runtime-v8-measurements/` has every file bound to an exact durable archive, gzip report or byte-identical file in `evidence/ignored-build-preservation.json`. The matching Fabric document is `fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v8.md`.

Protected inputs have **{len(seen)} unique resolved Windows paths** with genuine before-experiment/after SHA pairs, all unchanged. Mandatory initial README reading preceded its pin and is qualified. Additional DLL/launcher observations are separately after-only and do not manufacture a retrospective guarantee. Original archive SHA remains `{sha(ROOT/'lunar-original.jar')}`; unchanged oracle source SHA remains `{sha(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')}`. The protected set is not an exhaustive loaded-system-library attestation.

This establishes resolved structural equality for one complete adapted source closure. It does not establish source-text identity with upstream, raw class-byte equality with the original, full JVM verification, runtime/dependency linkage, scheduler timing or race behavior, event behavior, integration, networking/native behavior or whole-client completion. All work stayed in the assigned new candidate tree, matching new document and uniquely prefixed ignored builds. No Git, delegation, download, shared/old-sealed edit, metadata stripping/grafting, original instruction/frame copying or oracle weakening occurred. All children ran synchronously and finished. No background mutations remain. Inventory covers every durable owned artifact plus the matching document, excluding only inventory itself. No writes follow the terminal seal.
'''
    (SCOPE/'RESULT.md').write_text(text,encoding='utf-8')
    DOC.parent.mkdir(parents=True, exist_ok=True)
    if DOC.exists():
        raise RuntimeError('Matching document unexpectedly exists')
    DOC.write_text(text,encoding='utf-8')
    save(SCOPE/'evidence/seal-validation.json', {
        'observedAtUtc':now(),'completeSourceClosure':True,'strictReportsCompleteReadback':True,
        'allClassArchivesCompleteReadback':True,'allProtectedPairsUnchanged':True,
        'sourceCompilerInputIdentity':True,'selectedCount':1,'newOrdinary':0,'newAdapted':1,
        'completeSourceUnits':1,'mixedUnits':0,'partialUnits':0,
        'backgroundProcessesStarted':0,'backgroundProcessesPending':0,
        'newTargetCompilerHypotheses':1,'optionalPassingSubsetCompiles':0,
        'matchingDocumentSha256':sha(DOC),'resultSha256':sha(SCOPE/'RESULT.md'),
        'terminalInventoryWrittenNext':True})
    files = sorted([p for p in SCOPE.rglob('*') if p.is_file()] + [DOC], key=relative)
    rows = []
    aliases = {}
    for p in files:
        name, value = relative(p),sha(p)
        key = str(p.resolve()).casefold()
        if key in aliases:
            raise RuntimeError('Duplicate/conflicting inventory alias: '+name)
        aliases[key] = value
        rows.append({'path':name,'sha256':value,'bytes':p.stat().st_size,
                     'classification':'durable-owned-artifact' if p != DOC else 'matching-document'})
    invpath = SCOPE/'inventory.json'
    save(invpath,{'schema':'apollo-runtime-v8-terminal-durable-inventory',
        'observedAtUtc':now(),'excludedOnly':relative(invpath),'artifacts':rows})
    # Read-only terminal validation. No writes after inventory.
    check = json.loads(invpath.read_text())
    actual = {relative(p) for p in SCOPE.rglob('*') if p.is_file() and p != invpath} | {relative(DOC)}
    assert {r['path'] for r in check['artifacts']} == actual
    assert all(sha(ROOT/r['path']) == r['sha256'] for r in check['artifacts'])
    print(json.dumps({'sealed':True,'inventory':relative(invpath),'inventorySha256':sha(invpath),
        'durableArtifactCount':len(rows),'newOrdinary':0,'newAdapted':1,
        'newDistinctClasses':1,'completeSourceUnits':1,'mixedUnits':0,'partialUnits':0,
        'protectedUniquePairedPaths':len(seen),'childInvocations':len(invocations),
        'backgroundMutationsRemaining':0},indent=2))

if __name__ == '__main__':
    seal()
