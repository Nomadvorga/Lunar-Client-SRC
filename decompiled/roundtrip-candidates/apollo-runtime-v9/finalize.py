"""Finalize this static, uncompiled assignment exactly once; write inventory last."""
import datetime as dt
import difflib
import hashlib
import json
from pathlib import Path
import sys
import traceback
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v9.md'

def now(): return dt.datetime.now(dt.timezone.utc).isoformat()
def sha(data): return hashlib.sha256(data).hexdigest()
def load(p): return json.loads(Path(p).read_text('utf-8-sig'))
def rel(p): return str(Path(p).relative_to(ROOT)).replace('\\','/')
def write(p, obj):
    p = Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(obj, indent=2, ensure_ascii=True)+'\n', encoding='utf-8')
def file_record(p):
    b = Path(p).read_bytes()
    return dict(path=rel(p), sha256=sha(b), bytes=len(b))

def main():
    if (OWN / 'inventory.json').exists(): raise RuntimeError('Already sealed; refuse any write')
    if DOC.exists() or (OWN / 'RESULT.md').exists(): raise RuntimeError('Final handoff already exists')
    start = now()
    screen = load(OWN / 'evidence/original-screen.json')
    prep = load(OWN / 'evidence/preparation.json')
    with zipfile.ZipFile(OWN / 'evidence/raw-screened-sources.zip') as z:
        raw = z.read('com/lunarclient/apollo/ApolloManager.java')
    candidate_path = OWN / 'sources/com/lunarclient/apollo/ApolloManager.java'
    candidate = candidate_path.read_bytes()
    raw_text = raw.decode('utf-8').replace('\r\n','\n')
    candidate_text = candidate.decode('utf-8').replace('\r\n','\n')
    before1 = '        ApolloConfig apolloConfig2;\n        for (ApolloConfig apolloConfig2 : ApolloConfig.configs()) {'
    after1 = '        for (ApolloConfig apolloConfig2 : ApolloConfig.configs()) {'
    before2 = '        apolloConfig2 = ApolloConfig.compute(configPath, ConfigTarget.GENERAL_SETTINGS);'
    after2 = '        ApolloConfig apolloConfig2 = ApolloConfig.compute(configPath, ConfigTarget.GENERAL_SETTINGS);'
    assert raw_text.count(before1) == 1 and raw_text.count(before2) == 1
    assert raw_text.replace(before1, after1).replace(before2, after2) == candidate_text
    for token in ('@Generated','bootstrap(','loadConfiguration(','saveConfiguration('):
        assert raw_text.count(token) == candidate_text.count(token)
    patch = ''.join(difflib.unified_diff(raw.decode('utf-8').splitlines(keepends=True), candidate.decode('utf-8').splitlines(keepends=True),
                                        fromfile='raw/ApolloManager.java', tofile='prepared/ApolloManager.java'))
    normalized_patch = ''.join(difflib.unified_diff(raw_text.splitlines(keepends=True), candidate_text.splitlines(keepends=True),
                                                   fromfile='raw/ApolloManager.java', tofile='prepared/ApolloManager.java'))
    (OWN / 'evidence/source-repair.byte-text.patch').write_text(patch, encoding='utf-8', newline='')
    (OWN / 'evidence/source-repair.normalized.patch').write_text(normalized_patch, encoding='utf-8', newline='')
    target = next(x for x in screen if x['owner'] == 'com/lunarclient/apollo/ApolloManager')
    assert len(target['classes']) == 1 and target['classes'][0]['metadata']['unsupported'] == []
    assert not target['reservedOwner'] and not target['classes'][0]['reservedEntry']
    original = target['classes'][0]
    repaired = dict(source='com/lunarclient/apollo/ApolloManager.java', status='PREPARED_UNCOMPILED_NOT_ACCEPTED',
                    rawSha256=sha(raw), rawBytes=len(raw), preparedSource=file_record(candidate_path), actualCompilerInputs=[],
                    originalClosure=[dict(entry=original['entry'], sha256=original['metadata']['sha256'], bytes=original['metadata']['bytes'])],
                    emittedClosure=[], emittedClassArchives=[], sourceIdentifierBridge=None,
                    sourceRepair=dict(changes=[dict(before=before1, after=after1),dict(before=before2, after=after2)],
                      witness='evidence/inspection/original-javap.stdout.log:450-497: iterator in slot 0; loop value in slot 1; after loop collection in slot 0 and new config in slot 1.',
                      claim='Local declaration scope only. Proposed JDK8 lowering is unmeasured. No compiler or strict equality claim.',
                      rawCRLF=raw.count(b'\r\n'), candidateCRLF=candidate.count(b'\r\n'),
                      rawLF=raw.count(b'\n'), candidateLF=candidate.count(b'\n'),
                      normalizedTextCheck='exactly two asserted replacements; all other normalized source text unchanged'),
                    candidateStageChain=[dict(stage='source-local-scope-repair',inputSha256=sha(raw),outputSha256=sha(candidate),classification='source proposal; not emitted class adaptation')],
                    compilerHypothesesExecuted=0, compilerHypothesesPrepared=1, wholeClosureAccepted=False)
    write(OWN / 'evidence/source-unit-closure-and-stages.json', repaired)
    selection = dict(schema='apollo-runtime-v9-bounded-source-selection-v1', assignment=3, group=15, assignmentDate='2026-11-30',
                     frozenLaunchCommit='798a2808ebbf164e74173faac38a36effdab06e8',
                     baseline=dict(ordinary=254, adapted=199, union=453, readiness='UNKNOWN', pendingV8IsReservationNotAcceptance=True),
                     budget=dict(maxTargetCompilerHypotheses=3, prepared=1, executed=0, optionalPreregisteredSubsetCompiles=0),
                     preparedSourceUnits=[repaired], selectedCompilerSourceUnits=[], acceptedSourceUnits=[],
                     novelty='ApolloManager was previously explicitly unattempted in sealed Apollo API v8; raw source local-scope defect newly repaired, but no complete genuine Configurate supplier established.',
                     frozenOracle=dict(path='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',policy='resolved-class-structure-v1',invocations=0),
                     dependencyFrontier='evidence/dependency-frontier.json', status='BOUNDED_STOP_NO_GENUINE_CONFIGURATE_SUPPLIER')
    write(OWN / 'selection.json', selection)
    dispositions = []
    unsupported = {'Apollo','world/ApolloWorldManagerImpl','player/ApolloPlayerManagerImpl','player/ApolloPlayerManager','command/AbstractApolloCommand'}
    for row in screen:
        suffix = row['owner'].removeprefix('com/lunarclient/apollo/')
        if suffix == 'ApolloManager': reason = 'Novel source proposal prepared; blocked on exact missing Configurate declaration; no javac.'
        elif suffix in unsupported: reason = 'Original RuntimeInvisibleTypeAnnotations; metadata-only screen; no frozen-oracle extension or unsupported retry.'
        elif suffix == 'recipients/ForwardingRecipients': reason = 'Known public-v2 StackMapTable failure; no unchanged retry and no new adaptation.'
        elif suffix == 'stats/ApolloStatsManager': reason = 'Known v6 byte-identical declaration-order failure; no retry.'
        elif suffix == 'version/ApolloVersionManager': reason = 'Known v5 failure including complete synthetic $1; no retry or nested harvesting.'
        else: raise AssertionError(suffix)
        dispositions.append(dict(owner=row['owner'], originalClosure=[dict(entry=c['entry'],sha256=c['metadata']['sha256']) for c in row['classes']],
                                 reason=reason, compilerInputs=[], compilerInvocations=0, emittedClasses=[], strictResults=[], acceptedEntries=[]))
    dispositions += [dict(owner='com/lunarclient/apollo/event/ReflectiveConsumer', reason='Reserved confirmed v8 identity; source/target not recompiled or transformed.'),
                     dict(owner='com/lunarclient/apollo/event/EventBus', reason='Known unsupported original enclosing metadata; no source trial or nested harvesting.'),
                     dict(owner='com/lunarclient/apollo/roundtrip/ApolloRequest', reason='Known unsupported field type annotation; no source trial.'),
                     dict(owner='already confirmed futures/roundtrip/module/stats support',reason='453 baseline and 621-entry reservations remain exclusions; no acceptance inferred from pending v8 claims.')]
    write(OWN / 'evidence/source-dispositions.json', dispositions)
    processes = [load(p) for p in sorted((OWN / 'evidence').rglob('*.invocation.json')) if p.name != 'prepare-wrapper.invocation.json']
    assert len(processes) == 3 and all(x['exit'] == 0 for x in processes)
    assert sum(x['label']=='original-javap' for x in processes) == 1
    inventory_commands = dict(nativeMeasurementChildren=processes,nativeMeasurementChildCount=3,
          targetCompilerInvocations=0,helperCompilerInvocations=0,strictOracleInvocations=0,transformationInvocations=0,
          disassemblyInvocations=1, versionInvocations=2, syntheticFixtureInvocations=0, historicalTrialsReplayed=0,
          completedPythonWrappers=[dict(argv=['-B',rel(OWN/'workflow.py'),'screen'],exit=0,timing='not separately captured'),
                                   dict(argv=['-B',rel(OWN/'workflow.py'),'prior-screen'],exit=0,timing='not separately captured'),
                                   load(OWN/'evidence/prepare-wrapper.invocation.json')],
          finalizer=dict(executable=sys.executable,argv=sys.argv,cwd=str(ROOT),startedAtUtc=start,source=file_record(Path(__file__)),
                         scope='new metadata/evidence assembly only; no target job replay',exitReceipt='caller shell tool result; cannot self-attest its future exit'),
          failedEvidenceAssemblyWrappers=[load(OWN/'evidence/finalizer-recovery-receipt.json')['failedWrapper'],
                                         load(OWN/'evidence/finalizer-recovery-02.json')['secondFailedWrapper']],
          topLevelShellToolsIncludingFinalizer=15,
          childCountBoundary='Three JDK children launched by preparation; Python wrappers and PowerShell tool shells reported separately. No background process.')
    write(OWN/'evidence/invocation-inventory.json',inventory_commands)
    setup = dict(schema='setup-observations-v1', shellDiscoveryFailure=dict(exit=1,stage='optional path discovery',
             exactPowerShellCommand="""$ErrorActionPreference='Stop'
$o='decompiled/roundtrip-candidates/apollo-runtime-v9'
$rels=@('ApolloManager.java','Apollo.java','world/ApolloWorldManagerImpl.java','player/ApolloPlayerManagerImpl.java','player/ApolloPlayerManager.java','recipients/ForwardingRecipients.java','stats/ApolloStatsManager.java','version/ApolloVersionManager.java','command/AbstractApolloCommand.java')
$paths=@($rels|ForEach-Object{'decompiled/render-complete/raw/com/lunarclient/apollo/'+$_})
$paths+=@('decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md','lunar-original.jar')
$pins=foreach($p in $paths){$i=Get-Item -LiteralPath $p;[ordered]@{path=$i.FullName;sha256=(Get-FileHash -LiteralPath $p).Hash.ToLowerInvariant();length=$i.Length;observedUtc=[DateTime]::UtcNow.ToString('o');timing='before-substantive-read';role='source-screen/archive'}}
$pins|ConvertTo-Json -Depth 6|Set-Content \"$o/pins-04.json\" -Encoding utf8
foreach($p in $paths|Where-Object{$_ -like '*.java'}){Write-Output \"SOURCE $p\";Get-Content -LiteralPath $p}
Get-Command py -ErrorAction SilentlyContinue|Select-Object Name,Source
Get-ChildItem 'C:/Users/PC/AppData/Local/Python' -ErrorAction SilentlyContinue -Name
Get-ChildItem 'C:/Python314' -ErrorAction SilentlyContinue -Name""",
             toolWorkdir='D:/projects/Lunar-client-crack',toolTimeoutMilliseconds=10000,
             commandTail="Get-ChildItem 'C:/Users/PC/AppData/Local/Python' -ErrorAction SilentlyContinue -Name\nGet-ChildItem 'C:/Python314' -ErrorAction SilentlyContinue -Name",
             missingPath='C:/Python314', explanation='The optional final absent-directory probe left PowerShell exit 1; preceding source reads and pins succeeded. No child compiler was invoked.',
             timestamp=None, childExit=None, stdout='Tool returned full raw-source/discovery text; standalone contemporaneous stdout file not available.',
             stderr='Final optional probe explicitly suppressed diagnostics; no extra stderr was observed.',
             preservation='Exact failed command suffix and numeric shell exit retained; no diagnostic or timing reconstructed.'),
             globFailure=dict(root='C:/Users/PC/.m2/repository',pattern='**/*configurate*.jar',
                 toolError={'type':'tool.execution','message':'Search path does not exist: C:/Users/PC/.m2/repository'},
                 processExit=None,explanation='Read-only tool error, not a native child invocation.'),
             wrapperFailures=[dict(stage='two terminal evidence assembly attempts',exits=[1,1],
                 receipts=['evidence/finalizer-recovery-receipt.json','evidence/finalizer-recovery-02.json'],
                 tracebacks=[rel(p) for p in sorted((OWN/'evidence').glob('finalizer-failure-*.json'))],
                 exactFailedDrivers=['evidence/driver-versions/finalize-failed-v1.py','evidence/driver-versions/finalize-failed-v2.py'],
                 exactFailedSource='evidence/driver-versions/ApolloManager-before-eof-repair.java',
                 reason='Patch tool removed one terminal blank line; exact source-change assertion failed before RESULT/doc/inventory writes.',
                 recovery='First patch-tool attempt again normalized the terminal blank line. Then read back exact state and append exactly one LF with a guarded .NET write; full normalized source equality verified. Rerun evidence assembly only.')],
             targetFailures=[],strictFailures=[],transformFailures=[],
             logsDirectoryObservation='A read of the shell output directory returned filenames only. No unassigned transcript contents were read or used.',
             limitations=['Early read-only PowerShell wrappers lack independently captured timestamps and complete durable stdout/stderr. Their tool exits are known; unknown child exits remain null.',
                          'No compiler, oracle, adapter, fixture or historical hashing job was rerun merely to retrieve a result.'])
    write(OWN/'evidence/setup-and-failures.json',setup)
    stages = [dict(stage=s,invocations=0,inputClasses=[],outputClasses=[],nativeAudits=[],
                   status='NOT_RUN_NO_EMITTED_CANDIDATES',qualification='Not an identity/no-op transform; no candidate class exists.') for s in
              ['raw-javac','namespace','synthetic-name','captured-field-name','frame-pruning','null-refinement','final-strict-oracle']]
    write(OWN/'evidence/unexecuted-stage-receipt.json',stages)
    write(OWN/'accepted-entries.json',dict(schema='apollo-runtime-v9-accepted-entries-v1',ordinaryEntries=[],adaptedEntries=[],acceptedEntries=[],sourceUnits=[],
          counts=dict(ordinary=0,adapted=0,distinct=0,completeSourceUnits=0,mixedSourceUnits=0,partialSourceUnits=0),
          status='EMPTY_ACCEPTANCE_SET',qualification='Prepared source is uncompiled; no saved MATCH observation is promoted. Coordinator alone admits future gains.'))
    # Aggregate consumed external inputs without mistaking intentionally versioned owned drivers for protected inputs.
    observations = []
    for p in [OWN/'initial-pins.json',*sorted(OWN.glob('pins-*.json')),OWN/'protected-before.json']:
        for item in load(p):
            source = dict(item)
            source['observationFile'] = rel(p)
            observations.append(source)
    grouped, own_versions, unavailable = {}, [], []
    for item in observations:
        raw_path = item.get('resolvedPath',item.get('path'))
        p = Path(raw_path)
        if not p.is_absolute(): p = ROOT / p
        p = p.resolve()
        key = str(p).casefold()
        if p.is_relative_to(OWN):
            own_versions.append(item)
            continue
        if not item.get('sha256'):
            unavailable.append(dict(path=str(p),observation=item,availabilityNow='exists' if p.exists() else 'unavailable'))
            continue
        entry = grouped.setdefault(key,dict(resolvedPath=str(p),observations=[]))
        entry['observations'].append(item)
    protected = []
    for key, record in sorted(grouped.items()):
        p = Path(record['resolvedPath'])
        prior = {i['sha256'] for i in record['observations']}
        if len(prior) != 1: raise RuntimeError('Conflicting external aliases/observations: '+str(p))
        first = record['observations'][0]
        data = p.read_bytes()
        after = dict(observedAtUtc=now(),sha256=sha(data),bytes=len(data))
        if after['sha256'] not in prior: raise RuntimeError('Protected input drift: '+str(p))
        record.update(firstPinTiming=first.get('timing'),after=after,unchanged=True)
        protected.append(record)
    initial_driver = load(OWN/'pins-06.json')[-1]
    screen_version = file_record(OWN/'evidence/driver-versions/workflow-screen-v1.py')
    assert screen_version['sha256'] == initial_driver['sha256']
    protected_receipt = dict(schema='apollo-runtime-v9-protected-hashes-v1',assignmentDate='2026-11-30',
         createdAtUtc=now(),uniqueResolvedExternalPaths=len(protected),observationCount=sum(len(x['observations']) for x in protected),
         allPinnedExternalInputsUnchanged=True,aliasesConflict=False,files=protected,unavailable=unavailable,
         versionedOwnedDriverObservations=own_versions,screenDriverVersion=screen_version,prepareDriverVersion=file_record(OWN/'workflow.py'),
         lateFirstReadQualification='Mandatory coordination README and reservations were first read before their initial SHA pins; no retrospective pre-read guarantee.',
         afterOnly=[dict(path=rel(Path(__file__)),role='finalizer source self-identity after entering script',sha256=sha(Path(__file__).read_bytes()))],
         runtimeQualification='JDK launcher/tools.jar/rt.jar/default extension archives and selected libraries are pinned before the three JDK children. Not an exhaustive loaded-OS-library or Python-standard-library attestation.',
         noTargetExecution=True,noBackgroundWrites=True)
    write(OWN/'protected-hashes.json',protected_receipt)
    result = dict(schema='apollo-runtime-v9-terminal-result-v1',assignmentDate='2026-11-30',actualFinalizedAtUtc=now(),
         status='BOUNDED_STOP_NO_GENUINE_CONFIGURATE_SUPPLIER',baseline=dict(ordinary=254,adapted=199,union=453,readiness='UNKNOWN'),
         accepted=dict(ordinary=0,adapted=0,distinctClasses=0,completeSourceUnits=0,mixedSourceUnits=0,partialSourceUnits=0,entries=[],sourceUnits=[]),
         screened=dict(runtimeOwners=9,runtimeOriginalClasses=10,additionalDependencySourceOwners=3,additionalDependencyOriginalClasses=5,
                       totalRawSourceSnapshots=12,totalOriginalClassSnapshots=15),
         hypotheses=dict(prepared=1,executed=0,limit=3,optionalPreregisteredSubsets=0),
         actualInvocations=dict(targetCompiler=0,helperCompiler=0,oracle=0,adapter=0,fixture=0,javap=1,version=2,nativeMeasurementChildren=3,
                                pythonWrappersIncludingFinalizer=6,topLevelShellToolsIncludingFinalizer=15,failedEvidenceAssemblyWrappers=2),
         sourceProposal=repaired,protectedExternalUniquePaths=len(protected),originalArchiveSha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
         oracleSha256=selection['frozenOracle']['sha256'],policy='resolved-class-structure-v1',
         limitations=['No target compilation or strict comparison; prepared source is not recovered/accepted.',
                      'Supplier search is bounded, name-based, and not exhaustive over local content.',
                      'Early setup wrapper output/timing preservation is partial; exact known shell exit is retained.',
                      'No JVM verification, dependency/runtime closure, behavior, scheduler timing, native/network/pixel parity or whole-client readiness established.'],
         durableRoot=rel(OWN),fabricDocument=rel(DOC),ordinaryManifest=None,ignoredBuildDirectory=None,
         invariants=dict(noGit=True,noDelegation=True,noDownloads=True,noTargetLoading=True,noPeerActiveTreeContentRead=True,
                         noSharedOrSealedMutation=True,noAttributeStripping=True,noCodeOrFrameGraft=True,noCpInsertion=True,noBackgroundWrites=True),
         terminalInventory='inventory.json; excludes itself only; SHA supplied in final handoff')
    write(OWN/'result.json',result)
    text = f'''# Apollo runtime v9 — bounded bootstrap source proposal

Assignment **3/15**, November 30, 2026. Actual UTC observation times are preserved in the evidence. Coordinator-provided launch commit: `798a2808ebbf164e74173faac38a36effdab06e8`; no Git command was run.

**New ordinary 0; new adapted 0; distinct accepted classes 0; complete, mixed and partial accepted source units 0.** The acceptance lists are empty. Confirmed coverage remains **453 structural classes: 254 ordinary and 199 adapted**. Readiness remains **UNKNOWN**. Pending eighth-cycle exclusions are reservations, not new acceptance.

The novel in-scope proposal is the previously unattempted runtime/bootstrap owner `com/lunarclient/apollo/ApolloManager.java`. Its complete original closure is exactly **one class**, original SHA-256 `{original['metadata']['sha256']}`. It is absent from the coordination reservations. Its static metadata screen has no known unsupported attribute; this is an inspection result, not a frozen-oracle success. Sealed `apollo-api-v8.md:29-32` explicitly left it uncompiled at the configuration boundary.

The prepared source removes CFR's duplicated enclosing `ApolloConfig apolloConfig2;` declaration and declares the later configuration value at its post-loop assignment. Original JDK8 disassembly at `evidence/inspection/original-javap.stdout.log:450-497` witnesses iterator/value slots 0/1 followed by collection/configuration slots 0/1. All other normalized source text is unchanged. Raw source SHA-256 `{sha(raw)}`; prepared source SHA-256 `{sha(candidate)}`. Both actual byte versions, the byte-text and normalized patches, line-ending counts and source-stage hashes are preserved. No identifier renaming or compiler-input bridge was applied. **This source is uncompiled and unaccepted.**

Preflight stops at the exact ABI `org/spongepowered/configurate/CommentedConfigurationNode.class`, absent from the original archive. `ApolloConfig.node()` returns it and both invoked `ConfigOptions` methods take it. Six bounded local filename searches found no Configurate-named JAR; the Maven repository path was unavailable. The search does not rule out differently named/shaded archives, unpacked classes or unsearched paths. There is no complete genuine donor supplier, no declaration view and no compiler classpath. No stub or selected original implementation was substituted. The known missing-dependency compile was not run.

**Target hypotheses executed 0/3; one source proposal prepared; optional preregistered subset compiles 0/1.** Target compilers, helper compilers, strict oracle calls, transformations and fixtures are all **0**. Actual measurement children are **3**, all exit **0**: genuine local JDK8 `javac -version`, `java -version`, and one inspection-only verbose `javap` invocation on ApolloManager/ApolloConfig/ConfigOptions. Compiler identity is `javac 1.8.0_492` at `C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe`; `tools.jar`, `rt.jar`, release/default-extension/library identities and exact executable/argv/times/full stdout/stderr are pinned. Version queries are not target compilations. There are six Python wrappers including two failed terminal assemblies and fifteen top-level PowerShell tool calls; early wrapper timing/output is qualified rather than invented.

The screen retains **9 runtime source owners / 10 complete original classes**, plus **3 dependency source owners / 5 original classes**: **12 raw-source snapshots and 15 static original-class snapshots** in checked ZIPs. Every archive payload was read back. These are original inspection snapshots, not emitted or accepted candidates. There are **zero emitted candidate classes**. Explicit raw/namespace/name/frame/null/strict stage records say **NOT_RUN**, with empty arrays; no class-level NOOP or native-audit success is fabricated when no output exists.

ReflectiveConsumer is reserved and was not retried. EventBus and ApolloRequest retain their known unsupported enclosing/field metadata; no nested class was harvested. Newly inspected world/player/command neighbors also contain original RuntimeInvisibleTypeAnnotations and received no target trial. ForwardingRecipients' saved frame failure, StatsManager's byte-identical declaration-order failure and VersionManager's complete two-class failure remain carry-only observations. No unchanged historical compiler/oracle/adapter/fixture job was replayed.

`evidence/setup-and-failures.json` preserves the optional-path PowerShell discovery exit **1**, its exact full command and unavailable timing/stdout qualification, plus the read-only Maven-search tool error (no process exit). Two evidence-finalizer attempts also exited **1**: the patch tool removed one original terminal source blank line and normalized it again on the first repair, so the strict source-change assertion failed before RESULT/doc/inventory writes. Both exact driver versions, the failed prepared source, full tracebacks, numeric exits and partial-state readbacks are retained. After confirming the exact state, a guarded .NET append restored exactly one LF; complete normalized source equality against the two intended edits was verified. Repeating evidence assembly does not replay a target job. There were no failed target compilations, strict scopes or adaptations. Early discovery stdout was not separately captured as a complete durable transcript; that limitation is explicit. Native JDK child logs and numeric exits are complete. No unknown child exit is guessed.

`protected-hashes.json` records **{len(protected)} unique resolved external paths**, all pinned bytes unchanged, with individual observations and timing categories. The mandatory coordination documents were first read before their initial pins; no retrospective pre-read guarantee is claimed. Intentionally edited owned driver versions are separately bound, with the exact screen driver archived before the prepare revision. The receipt is not an exhaustive loaded system/Python library attestation. Original archive SHA remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; frozen oracle SHA remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`, policy `resolved-class-structure-v1`; oracle invocations **0**.

Handoff: `result.json`, `selection.json`, `accepted-entries.json`, `protected-hashes.json`, `evidence/source-unit-closure-and-stages.json`, `evidence/dependency-frontier.json`, full disassembly/invocation receipts and terminal `inventory.json`. Matching Fabric document: `fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v9.md`. There is no ordinary manifest or ignored build directory. Inventory covers every durable owned file plus that document, excluding only inventory itself. All work finishes synchronously before the final seal; no background writes remain.

No Git operation, delegation, download, client/reflection/scheduler/native execution, shared or sealed mutation, active-peer tree-content read, attribute stripping, code/frame graft, CP insertion or oracle weakening occurred. Static source recovery proposals do not establish original text/comments, compiler success, structural equality, JVM verification, complete dependencies, runtime behavior, scheduler/race timing, network/native/pixel parity or whole-client readiness. This assignment adds **zero** measured classes.
'''
    (OWN/'RESULT.md').write_text(text,encoding='utf-8')
    DOC.parent.mkdir(parents=True,exist_ok=True)
    DOC.write_text(text,encoding='utf-8')
    # Verify content and durable native receipts, without replaying any measurement.
    assert load(OWN/'accepted-entries.json')['acceptedEntries'] == []
    assert load(OWN/'result.json')['accepted']['distinctClasses'] == 0
    assert (OWN/'RESULT.md').read_bytes() == DOC.read_bytes()
    for receipt in processes:
        for stream in ('stdout','stderr'):
            record=receipt[stream]
            b=(ROOT/record['path']).read_bytes()
            assert sha(b)==record['sha256'] and len(b)==record['bytes']
    assert not list(OWN.rglob('*.class'))
    write(OWN/'evidence/terminal-readback.json',dict(atUtc=now(),acceptedEntriesEmpty=True,preparedSourceChangesVerified=True,
          allThreeNativeLogsBound=True,docByteIdentical=True,looseClassFiles=0,backgroundChildren=0,
          sourceCandidateHash=sha(candidate),protectedExternalUniquePaths=len(protected),checks='PASS',
          qualification='Evidence/readback checks only; no target compiler, oracle, runtime or fixture execution.'))
    durable = sorted([p for p in OWN.rglob('*') if p.is_file() and p.name!='inventory.json']+[DOC],key=lambda p:rel(p))
    files = [file_record(p) for p in durable]
    inventory = dict(schema='apollo-runtime-v9-terminal-inventory-v1',sealedAtUtc=now(),ownedRoot=rel(OWN),
                     exclusions=[rel(OWN/'inventory.json')],fileCount=len(files),files=files,
                     qualification='All durable owned files plus matching Fabric document; no build directory or manifest. No writes after this inventory.')
    inventory_path=OWN/'inventory.json'
    write(inventory_path,inventory)
    readback=load(inventory_path)
    assert readback==inventory and readback['fileCount']==len(durable)
    # No further writes of any kind in this script.
    return dict(status=result['status'],acceptedOrdinary=0,acceptedAdapted=0,acceptedDistinct=0,acceptedCompleteSourceUnits=0,
                preparedUncompiledSourceUnits=1,targetCompilerInvocations=0,strictOracleInvocations=0,nativeMeasurementChildren=3,
                protectedExternalUniquePaths=len(protected),inventoryFiles=len(files),inventorySha256=sha(inventory_path.read_bytes()),
                inventory=rel(inventory_path),result=rel(OWN/'RESULT.md'))

if __name__=='__main__':
    try:
        print(json.dumps(main(),indent=2))
    except BaseException:
        if not (OWN/'inventory.json').exists():
            write(OWN/('evidence/finalizer-failure-'+dt.datetime.now().strftime('%Y%m%dT%H%M%S%f')+'.json'),
                  dict(atUtc=now(),argv=sys.argv,traceback=traceback.format_exc(),exit=1))
        raise
