from support import *
import collections, re

DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/input-controls-v9.md'
assert not (OWN / 'inventory.json').exists(), 'Already sealed'
assert not DOC.exists(), 'Document already exists'
selection = json.loads((OWN / 'selection.json').read_text(encoding='utf-8'))
report_path = EVID / 'h1-raw-strict-full.json'
report = json.loads(report_path.read_text(encoding='utf-8'))
commands = [json.loads(p.read_text(encoding='utf-8')) for p in sorted((EVID / 'commands').glob('*.json'))]
assert len(commands) == 11
assert all(type(c['exitCode']) is int and c['exitCode'] == 0 and c['status'] == 'completed' for c in commands)
assert len([c for c in commands if c['role'].startswith('target source compilation')]) == 1
assert report['policy'] == 'resolved-class-structure-v1'
assert report['selected_scope_matches'] is True
assert (report['selected'], report['matched'], report['mismatched'], report['unresolved'], report['original_missing']) == (3, 3, 0, 0, 0)
assert report['errors'] == []
assert sorted(r['entry'] for r in report['results']) == selection['expectedEntries']
assert len(report['original_only']) == report['original_only_count'] == 17429
assert all(r['status'] == 'MATCH' and r['differences'] == [] for r in report['results'])

# Validate every recorded byte binding without replaying any compiler/oracle/static-inspection job.
command_checks = []
for c in commands:
    for inp in c['inputs']:
        p = pathlib.Path(inp['resolvedPath'])
        assert p.is_file() and sha(p.read_bytes()) == inp['sha256'], str(p)
    for stream in ['stdout', 'stderr']:
        v = c[stream]
        p = ROOT / v['path']
        b = p.read_bytes()
        assert len(b) == v['bytes'] and sha(b) == v['sha256']
    command_checks.append(dict(label=c['label'], exitCode=c['exitCode'], inputCount=len(c['inputs']),
                               command=rel(EVID / 'commands' / (c['label'] + '.json')), allInputsAndStreamsUnchanged=True))
write(EVID / 'command-validation.json', dict(checkedAtUtc=now(), replayedJobs=0, commands=command_checks))

# Preserve the complete build tree, including all offline-tool and raw target emissions.
build_members = archive_dir(BUILD, OWN / 'archives/all-build-outputs.zip')
raw_members = zip_inventory(OWN / 'archives/h1-all-emitted.jar')
assert [r['entry'] for r in raw_members] == selection['expectedEntries']
source_by_owner = {r['owner']: r for r in selection['sourceUnits']}
closure_by_entry = {r['entry']: r for r in selection['originalClosures']}
raw_by_entry = {r['entry']: r for r in raw_members}
entries = []
units = []
paths = []
for i, row in enumerate(report['results']):
    entry = row['entry']
    owner = entry.removesuffix('.class')
    src = source_by_owner[owner]
    original = closure_by_entry[entry]
    raw = raw_by_entry[entry]
    assert raw['sha256'] == row['recompiled_sha256']
    assert original['originalSha256'] == row['original_sha256']
    for k in ['finalSource', 'compilerInput']:
        assert sha((ROOT / src[k]).read_bytes()) == src['sourceSha256']
    path = dict(entry=entry, originalSha256=row['original_sha256'],
        rawJavacSha256=raw['sha256'], finalSha256=raw['sha256'], pipeline='ordinary',
        compilerInvocation='evidence/commands/05-h1-target-compile.json', compilerExit=0,
        sourceOwner=owner, source=src['finalSource'], compilerInput=src['compilerInput'],
        sourceSha256=src['sourceSha256'], compilerInputSha256=src['compilerInputSha256'],
        sourceCompilerIdentity=True, sourceIdentifierBridge=[],
        originalClosure=[entry], emittedClosure=[entry], acceptedClosure=[entry],
        archive=dict(path='archives/h1-all-emitted.jar', member=entry, sha256=raw['sha256'], bytes=raw['bytes']),
        orderedStagePath=[dict(ordinal=0, kind='RAW_JAVAC_EMISSION', entry=entry, sha256=raw['sha256'])],
        nativeAdaptationAuditRefs=[], nativeAdaptationInvocations=0, nativeAdaptationNoops=0,
        skippedStages=[dict(ordinal=1, kind='namespace-alias', status='NOT_INVOKED', reason='Source and compiler namespace identical'),
                       dict(ordinal=2, kind='member-name', status='NOT_INVOKED', reason='No member identities differ in strict raw comparison'),
                       dict(ordinal=3, kind='frame', status='NOT_INVOKED', reason='All raw frame facts already match')],
        strictReport='evidence/h1-raw-strict-full.json', strictResultPointer='/results/' + str(i), strictStatus='MATCH',
        scopeRule='COMPLETE_SELECTED_SCOPE', coordinatorAdmission='PENDING')
    paths.append(path)
    entries.append(dict(entry=entry, pipeline='ordinary', sourceOwner=owner,
                        originalSha256=row['original_sha256'], candidateSha256=raw['sha256'],
                        sourceSha256=src['sourceSha256'], strictResultPointer='/results/' + str(i),
                        evidencePath='evidence/accepted-stage-paths.json#/classes/' + str(i)))
    units.append(dict(owner=owner, originalClosure=[entry], compiledClosure=[entry], proposedAcceptedClosure=[entry],
                      source=src['finalSource'], compilerInput=src['compilerInput'], sourceSha256=src['sourceSha256'],
                      compilerInputSha256=src['compilerInputSha256'], completeCompiledClosure=True,
                      completeProposedAcceptedClosure=True, kind='ordinary', mixed=False, partial=False))
write(EVID / 'accepted-stage-paths.json', dict(classes=paths, orderedStages=['RAW_JAVAC_EMISSION'],
      adaptationStagesInvoked=[], nativeTransformationLinks=0, nativeNoopLinks=0,
      ordinaryRawByteIdentityLinks=3, clarification='Skipped stages are not claimed as native no-op executions'))
write(OWN / 'accepted-entries.json', dict(schema='input-controls-v9-qualified-entries-v1', entries=entries,
      scopeRule='COMPLETE_SELECTED_SCOPE', agentQualification='3 ordinary complete units from one successful full scope',
      coordinatorAdmission='PENDING', updatesSharedLedger=False))
write(EVID / 'source-unit-closures.json', dict(units=units, sourceRepairCount=0, sourceCompilerBridgeCount=0,
      completeOrdinaryUnits=3, completeAdaptedUnits=0, mixedUnits=0, partialUnits=0, individualOnlyUnits=0,
      closureRule="entry == owner + '.class' or entry.startswith(owner + '$') against complete original central directory"))
write(EVID / 'invocation-inventory.json', dict(commands=commands, subprocessCount=len(commands),
      roleCounts=dict(collections.Counter(c['role'] for c in commands)), numericExitCounts={'0': len(commands)},
      materialTargetHypotheses=1, targetCompilations=1, optionalSubsetCompilations=0,
      offlineToolCompilations=1, versionObservations=2, staticDisassemblies=6, strictOracleInvocations=1,
      adaptations=0, allFactsExporterInvocations=0, argfiles=[], noBackgroundJobs=True))

# Explicitly retain setup/development limitations rather than reconstructing missing historical timing.
write(EVID / 'setup-retention.json', dict(
    pythonStoreAlias=dict(command='python --version', exitCode=1,
      stdout='Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases.\n',
      source='Observed foreground shell output; stream separation and start/end times were not captured',
      receipt='python-discovery.json', targetCompilerInvoked=False),
    initialSurvey=dict(status='completed without candidates', searchedRoot='decompiled/original-full',
      sourceFilesFound=0, originalEvidence='evidence/raw-input-family-survey.json',
      correction='Raw CFR sources are in decompiled/render-complete/raw; corrected before any target hypothesis',
      wrapperNumericExit=0, exactStartEndTimesUnavailable=True),
    correctedSurvey=dict(rawSourceFilesPinnedAndSurveyed=620, reservedOwners=11, unreservedOwners=609,
      evidence='evidence/raw-input-family-survey-02.json', targetCompilerInvoked=False),
    researchTiming=dict(synthesis='Pinned/read before target setup',
      detailedReports='Pinned/read after successful target trial, before sealing; not retrospectively pretrial'),
    orchestration=dict(proofSubprocessCount=11, separatelyCapturedSetupWrapperExit=0,
      separatelyCapturedTrialWrapperExit=0, otherReadPinSurveyFinalizerWrappers='Outside proof subprocess count; not presented as proof invocations',
      earlierUnpinnedPythonRuntime='Initial executable pin precedes real Python use; Python runtime DLL pins are current-only after survey'),
    failures=dict(targetCompileFailures=0, strictFailures=0, transformationFailures=0,
      retainedSetupAliasFailure=1, unknownChildExits=[]),
    nativeStageBoundary='No transformations were required or invoked; no skipped stage is relabeled as a native no-op'))

# Current after-only observations of owned orchestration are deliberately not execution-time attestations.
for p in sorted(OWN.rglob('*.py')):
    pin(p, 'owned orchestration source current snapshot', 'after-only-current-orchestration')

observations = []
for name in ['initial-pins.json', 'tool-pins.json', 'python-pin.json', 'sealed-location-pin.json', 'research-pins.json']:
    value = json.loads((OWN / name).read_text(encoding='utf-8-sig'))
    observations.extend(value if isinstance(value, list) else [value])
observations.extend(json.loads(line) for line in (EVID / 'input-observations.jsonl').read_text(encoding='utf-8').splitlines())
unique = {}
for obs in observations:
    key = str(pathlib.Path(obs['resolvedPath']).resolve()).casefold()
    if obs.get('sha256'):
        if key in unique:
            assert unique[key]['sha256'] == obs['sha256'], 'Conflicting alias/content observations: ' + key
        unique[key] = obs
terminal = []
for key, obs in sorted(unique.items()):
    p = pathlib.Path(obs['resolvedPath'])
    b = p.read_bytes()
    assert len(b) == obs['bytes'] and sha(b) == obs['sha256'], 'Protected input changed: ' + str(p)
    category = ('owned-derived-build' if p.is_relative_to(BUILD) else
                'owned-orchestration-or-source' if p.is_relative_to(OWN) else 'external-protected-input')
    terminal.append(dict(path=rel(p), resolvedPath=str(p.resolve()), sha256=sha(b), bytes=len(b),
                         observedAtUtc=now(), unchanged=True, category=category))
protection = dict(schema='input-controls-v9-protected-hashes-v1', observations=observations,
      observationCount=len(observations), uniqueResolvedWindowsPaths=len(unique),
      timingCategories=dict(collections.Counter(o['timingCategory'] for o in observations)),
      unavailableEnvironmentPaths=[o for o in observations if o.get('exists') is False],
      terminalChecks=terminal, allUnchanged=True,
      note='Late/current/after-only observations do not prove earlier read/execution timing; aliases normalized by resolved Windows path and conflicting bytes fail')
write(OWN / 'protected-hashes.json', protection)

build_classes = sum(m['entry'].endswith('.class') for m in build_members)
raw_archive = OWN / 'archives/h1-all-emitted.jar'
build_archive = OWN / 'archives/all-build-outputs.zip'
structured = dict(schema='input-controls-v9-result-v1', date='2026-11-30',
    status='THREE_COMPLETE_NEW_ORDINARY_INPUT_CONTRACT_UNITS_MATCH_PENDING_COORDINATOR_ADMISSION',
    baseline=selection['baseline'], confirmedBaselineRemains=453, wholeClientReadiness='UNKNOWN',
    qualifiedNewOrdinary=3, qualifiedNewAdaptedExcludingOrdinary=0, qualifiedNewUnion=3,
    proposedAcceptedEntries=entries, proposedAcceptedSourceUnits=units,
    compiler=dict(hypotheses=1, maximum=3, optionalSubset=0, exitCode=0, genuineNonJdkDependencyEntries=0),
    strict=dict(invocations=1, exitCode=0, selected=3, matched=3, mismatched=0, unresolved=0,
      originalMissing=0, errors=0, retainedOriginalOnly=17429, report=rel(report_path), reportSha256=sha(report_path.read_bytes())),
    sourcePatches=0, sourceIdentifierBridges=0, nativeAdaptationLinks=0, nativeAdaptationNoopLinks=0,
    ordinaryByteIdentityLinks=3, proofSubprocesses=11, proofNumericExit0=11,
    archives=[dict(path=rel(raw_archive), sha256=sha(raw_archive.read_bytes()), bytes=raw_archive.stat().st_size,
                   memberCount=len(raw_members), classCount=3, completeEmittedScope=True),
              dict(path=rel(build_archive), sha256=sha(build_archive.read_bytes()), bytes=build_archive.stat().st_size,
                   memberCount=len(build_members), classCount=build_classes, completeBuild=True)],
    protection=dict(observations=len(observations), uniqueResolvedWindowsPaths=len(unique), allUnchanged=True),
    exclusions=dict(pendingGlfwOuterAndNested=True, allReservedOwners=True, historicalApolloHolders=True),
    coordinatorAdmission='PENDING; no Git, shared ledger, ordinary shared manifest or existing artifact was modified',
    noBackgroundWrites=True,
    limitations=report['limits'] + ['No input delivery, GLFW/native or client execution; structural scope only',
      'Detailed research reports were first read after target trial; preserved timing is not retroactive',
      'Setup alias output stream separation/start-end timing and exact early survey wrapper timing unavailable'])
write(OWN / 'RESULT.json', structured)

class_lines = '\n'.join('- `' + e['entry'] + '`' for e in entries)
table_lines = '\n'.join('| `' + pathlib.PurePosixPath(e['entry']).name + '` | `' + e['candidateSha256'] + '` |' for e in entries)
text = f'''# Input controls v9: three complete ordinary contracts

November 30, 2026. Source recovery assignment 8 of 15.

**3 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing / 0 errors** under
the unchanged `resolved-class-structure-v1` oracle. One successful target compiler
hypothesis emits exactly three complete single-class source units. The qualified
gain is **3 ordinary identities, 0 adapted identities, 3 complete ordinary units**,
pending coordinator admission. There are zero mixed, partial or individual-only
units. The confirmed shared baseline remains **453** (254 ordinary and 199 adapted);
no new cumulative total is asserted. Whole-client readiness remains **UNKNOWN**.

## Exact scope and source proof

{class_lines}

The first lexical unit exposes movement input state: strafe/forward speed,
sneak/jump flags, their setters and an empty default method. The other two units
are a GUI optional-title provider and its `Optional.of("Controls")` specialization.
The latter's actual source parent is included in the same compiler invocation.
They are contracts only; no input is delivered or exercised.

Every unit has one top-level interface and exactly one original class entry, with
no nested/anonymous/synthetic sibling outputs. `selection.json` preregisters the
complete original owner-prefix closures, source bytes, exact compiler inputs and
zero non-JDK dependencies before target compilation. The complete original central
directory was checked for duplicate names, case aliases and selected multi-release
ambiguity. All selected owners are outside the coordination reserved sets, including
the explicitly excluded pending GLFW outer and nested closure. The historical 92
Apollo holders are namespace-disjoint. No prior accepted input source was compiled.

All three selected CFR source files are unchanged. Each final source is byte-identical
to its retained `compiler-inputs/h1/` version; there are zero patches or identifier
bridges. Exact source hashes and compiler/emitted/accepted closure joins are in
`selection.json`, `evidence/source-unit-closures.json` and
`evidence/accepted-stage-paths.json`.

## Compiler, oracle and stage accounting

Installed compiler and tool JVM: genuine Temurin 17.0.19 at
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/`. All installed JDK files
were pinned before the first Java invocation, including executable, implementation
and platform bytes. Target options are `-J-Xmx768m -proc:none -implicit:none -g:none
-encoding UTF-8 --release 17`, an explicit empty sourcepath, an explicit empty
classpath and exactly the three retained source filenames in their recorded order.
There are **zero genuine non-JDK dependency entries, zero whole donor JARs and zero
argfiles**. Environment Java option/classpath overrides are removed and recorded.

There are **1 of at most 3 material target hypotheses**, **0 optional-subset compiles**,
**0 compiler failures** and **0 strict failures**. The one raw strict invocation exits
0 over the entire three-entry scope. Its full JSON preserves all three result rows,
all 17,429 unselected original-only entries, ignored facts, errors and policy limits.
No passing subset was harvested or substituted. The raw successful javac bytes are
the final ordinary endpoints.

No namespace, member-name or frame transformer was required or invoked. The ordered
per-class paths contain the raw compiler emission and explicitly mark those three
stages NOT_INVOKED. There are **0 native adaptation links and 0 native adaptation
no-op links**; skipped stages are not fabricated native audits. The **3 ordinary
byte-identity links** bind the complete archive members to the successful raw oracle
rows. No metadata stripping, source stubs, invented annotations/exceptions, flags,
code/frame grafts, constant-pool insertion or pruner bypass occurred.

| Entry basename (full owner above) | Untouched javac / final SHA-256 |
| --- | --- |
{table_lines}

`evidence/invocation-inventory.json` preserves **11 proof subprocesses**: 2 version
observations, 1 offline frozen-oracle compilation, 6 static javap inspections,
1 target compilation and 1 strict oracle invocation. All have numeric exit 0.
Every actual executable/argv/cwd, input pin, complete stdout/stderr and timestamp is
retained under `evidence/commands/`; read-back validates all recorded bytes. No
target code was loaded or executed. There were no transformation or all-facts
exporter invocations and no background jobs.

## Complete retention and limitations

`archives/h1-all-emitted.jar` retains all **3** target emissions, SHA-256
`{sha(raw_archive.read_bytes())}`. `archives/all-build-outputs.zip`
retains all **{len(build_members)} build files / {build_classes} class files**, including every offline-tool
output and every raw target class, SHA-256
`{sha(build_archive.read_bytes())}`. Both archives have complete expanded
member/length/SHA read-back, duplicate/path checks and source-directory comparisons.
Class payloads are durably retained in checked archives rather than loose ignored
files. No report compression or report truncation was used.

The early `python --version` Store-alias failure has actual numeric exit 1 in
`python-discovery.json`. Its observed message is retained in
`evidence/setup-retention.json`; separate stdout/stderr and exact start/end timestamps
were not captured. The first source-location survey completed with zero candidates
because `original-full/` holds classes, then the corrected raw-source survey pinned
and inspected 620 files. Those are discovery observations, not target hypotheses.
No failed compiler, oracle, transformation or prior completed job was replayed.

The coordination README/reservations and ignore rules have explicitly late pins.
The Python executable was pinned before genuine Python use, while runtime DLL pins
are current-only after discovery. The acceleration synthesis was pinned/read before
setup; detailed compiler/proof reports were pinned/read after the successful trial
and before sealing. This timing is retained, not retroactively upgraded.
`protected-hashes.json` has **{len(observations)} observations / {len(unique)} unique resolved Windows
paths**, with real timing categories and terminal checks; all protected bytes agree.
Owned orchestration pins are after-only current snapshots. Unknown past timing and
stream details stay unknown. Conflicting path aliases fail closed.

The original archive remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the frozen oracle source remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
No Git, delegation, network/download, shared/old sealed mutation, active peer scan,
client launch, reflection target, native library or GLFW execution occurred.
Writes are confined to the new `input-controls-v9/` tree, this matching new Fabric
document and `fabric-mod/build/input-controls-v9-proof/`. No ordinary shared batch
manifest is created. Coordinator admission is separate from these measurements.

`RESULT.json` and `accepted-entries.json` enumerate exact endpoints. The terminal
`inventory.json` covers every durable owned artifact and the matching Fabric document,
excluding only itself; its count and SHA are returned separately to avoid a self-hash
cycle. There are no remaining background writes. The unavailable historical four
configuration JSONL streams were not consumed or reconstructed.

Structural equality does not establish original text/comments, JVM verification,
runtime or recursive dependency closure, behavior, input delivery, native/pixel
parity, launchability, complete client builds or whole-client equivalence.
'''
(OWN / 'RESULT.md').write_text(text, encoding='utf-8')
DOC.write_text(text, encoding='utf-8')
assert DOC.read_bytes() == (OWN / 'RESULT.md').read_bytes()

# Final durable write. Nothing is written after this inventory is created.
files = sorted([p for p in OWN.rglob('*') if p.is_file() and p.name != 'inventory.json'] + [DOC], key=lambda p: rel(p))
rows = []
seen = set()
for p in files:
    key = str(p.resolve()).casefold()
    assert key not in seen
    seen.add(key)
    b = p.read_bytes()
    rows.append(dict(path=rel(p), bytes=len(b), sha256=sha(b)))
inventory = dict(schema='input-controls-v9-terminal-inventory-v1', terminalAtUtc=now(),
      selfExcluded=True, excludesOnly='decompiled/roundtrip-candidates/input-controls-v9/inventory.json',
      durableFileCount=len(rows), ownedArtifactCount=len(rows)-1, matchingDocumentCount=1,
      ephemeralBuildRows=0, files=rows, noPendingBackgroundWrites=True)
inventory_path = OWN / 'inventory.json'
write(inventory_path, inventory)
readback = json.loads(inventory_path.read_text(encoding='utf-8'))
assert readback == inventory
for row in rows:
    b = (ROOT / row['path']).read_bytes()
    assert len(b) == row['bytes'] and sha(b) == row['sha256']
print(json.dumps(dict(status='SEALED', durableFiles=len(rows), ownedArtifacts=len(rows)-1,
      matchingDocuments=1, ordinary=3, adapted=0, completeUnits=3, targetHypotheses=1,
      optionalSubsets=0, proofSubprocesses=11, strictInvocations=1,
      buildFiles=len(build_members), buildClassFiles=build_classes,
      protectedObservations=len(observations), uniqueResolvedWindowsPaths=len(unique),
      inventorySha256=sha(inventory_path.read_bytes()), inventoryBytes=inventory_path.stat().st_size,
      resultSha256=sha((OWN / 'RESULT.json').read_bytes()),
      emittedArchiveSha256=sha(raw_archive.read_bytes()), buildArchiveSha256=sha(build_archive.read_bytes())), indent=2))
