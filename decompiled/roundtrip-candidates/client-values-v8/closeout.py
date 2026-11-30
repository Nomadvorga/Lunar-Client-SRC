"""Read back existing evidence, then write the terminal owned seal once."""
import collections
import json
from pathlib import Path
import shutil
import sys
import zipfile

sys.dont_write_bytecode = True
import workflow as w

ROOT, OWN, EV = w.ROOT, w.OWN, w.EV
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/client-values-v8.md'

if (OWN/'inventory.json').exists() or DOC.exists():
    raise RuntimeError('Seal/document already exists; do not replay')

selection = w.load(OWN/'selection.json')
rawdir = EV/'trials/trial01'
finaldir = EV/'adaptations'
raw = w.load(rawdir/'strict-raw.json')
final = w.load(finaldir/'strict-final.json')
emitted = w.load(rawdir/'emitted.json')
stages = w.load(finaldir/'class-stages.json')
proof = w.load(finaldir/'frame-report.json')
exclusions = w.load(EV/'frozen-exclusions.json')
expected = sorted(c['entry'] for s in selection['sources'] for c in s['closure'])
assert len(expected)==len(set(expected))==6
assert emitted['successfulFullCompilation'] and emitted['compileExit']==0
assert emitted['expected']==expected and not emitted['missing'] and not emitted['extra']
assert raw['selected']==6 and raw['matched']==5 and raw['mismatched']==1 and raw['unresolved']==0 and not raw['errors']
assert final['selected']==6 and final['matched']==6 and final['mismatched']==0 and final['unresolved']==0 and not final['errors']
assert final['selected_scope_matches'] and not raw['selected_scope_matches']
assert raw['original_jar_sha256']==final['original_jar_sha256']==w.filehash(w.ORIGINAL)
assert not set(expected).intersection(exclusions['ordinaryAndAdapted']+exclusions['historical92'])
assert len(selection['sources'])==6 and selection['closureCount']==6
assert all(c['major']==61 and not c['unsupported'] for s in selection['sources'] for c in s['closure'])
assert proof['protected_inputs_unchanged'] and not proof['original_code_or_frames_consulted']
assert not proof['target_class_loading_or_execution']
rawmap = {r['entry']:r for r in raw['results']}
finalmap = {r['entry']:r for r in final['results']}
stagemap = {r['entry']:r for r in stages}
assert sorted(rawmap)==sorted(finalmap)==sorted(stagemap)==expected

archives = []
for manifest in sorted(EV.rglob('*.zip.json')) + sorted(EV.rglob('*.jar.json')):
    row = w.load(manifest)
    p = ROOT/row['path']
    assert w.filehash(p)==row['sha256']
    with zipfile.ZipFile(p) as z:
        assert z.testzip() is None
        assert sorted(z.namelist())==sorted(r['entry'] for r in row['entries'])
        for r in row['entries']:
            b = z.read(r['entry'])
            assert w.sha(b)==r['sha256'] and len(b)==r['bytes']
    archives.append({'manifest':w.rel(manifest),'path':row['path'],'sha256':row['sha256'],
                     'entryCount':len(row['entries']),'fullCheckedReadback':True})
assert len(archives)==4

source_closures, additions = [], []
with zipfile.ZipFile(w.ORIGINAL) as original, zipfile.ZipFile(rawdir/'raw-classes.zip') as rawzip, zipfile.ZipFile(finaldir/'frame-classes.zip') as finalzip:
    names = original.namelist()
    for s in selection['sources']:
        e = s['entry']
        src = ROOT/s['candidateSource']
        original_closure = sorted(n for n in names if n==e or n.startswith(e[:-6]+'$') and n.endswith('.class'))
        assert original_closure==[c['entry'] for c in s['closure']]==[e]
        assert w.filehash(ROOT/s['source'])==s['sourceSha256']==w.filehash(src)==s['candidateSourceSha256']
        assert w.sha(original.read(e))==s['closure'][0]['sha256']==finalmap[e]['original_sha256']==rawmap[e]['original_sha256']
        assert w.sha(rawzip.read(e))==rawmap[e]['recompiled_sha256']==stagemap[e]['rawSha256']
        assert w.sha(finalzip.read(e))==finalmap[e]['recompiled_sha256']==stagemap[e]['frameOutputSha256']
        ordinary = rawmap[e]['status']=='MATCH'
        assert (stagemap[e]['frameStageDisposition']=='NOOP')==ordinary
        pipeline = 'ordinary' if ordinary else 'adapted'
        row = {'entry':e,'pipeline':pipeline,'newDistinctAgainstFrozen449AndHistorical92':True,
            'originalArchive':w.rel(w.ORIGINAL),'originalArchiveSha256':w.filehash(w.ORIGINAL),
            'originalClassSha256':s['closure'][0]['sha256'],
            'source':{'path':s['candidateSource'],'sha256':w.filehash(src),
                      'rawSource':s['source'],'rawSha256':s['sourceSha256'],
                      'sourceEqualsCompilerInput':True,'namespaceBridge':'IDENTITY_NOOP'},
            'authenticCompilerEvidence':{'receipt':w.rel(rawdir/'compile.invocation.json'),
                'exitCode':0,'successfulCompleteScope':True,'registeredCoordinatorReport':False},
            'rawStrictResult':rawmap[e],'finalStrictResult':finalmap[e],
            'nativeArchive':w.rel(rawdir/'raw-classes.zip'),'nativeArchiveSha256':w.filehash(rawdir/'raw-classes.zip'),
            'finalArchive':w.rel(finaldir/'frame-classes.zip'),'finalArchiveSha256':w.filehash(finaldir/'frame-classes.zip'),
            'nativeRawCandidateSha256':rawmap[e]['recompiled_sha256'],
            'candidateSha256':finalmap[e]['recompiled_sha256'],'classStages':stagemap[e],
            'sourceUnitComplete':True,'sourceIdentityOrRuntimeSemanticsProven':False}
        additions.append(row)
        source_closures.append({'source':s['candidateSource'],'sourceSha256':w.filehash(src),
            'closure':[e],'ordinary':int(ordinary),'adapted':int(not ordinary),
            'complete':True,'mixed':False,'partial':False,'individualOnly':False,
            'classification':'complete-'+pipeline})

assert sum(r['pipeline']=='ordinary' for r in additions)==5
assert sum(r['pipeline']=='adapted' for r in additions)==1
w.put(EV/'class-additions.json',{'schema':'client-values-v8-authentic-manual-additions-v1',
    'cycleDate':'2026-11-30','frozenHead':'f6236bd3d781cfab851946397d3eccfc41320677',
    'ordinary':5,'adaptedExcludingOrdinary':1,'union':6,'classes':additions})
w.put(EV/'source-closures.json',{'selectedUnits':6,'completeUnits':6,'completeOrdinary':5,
    'completeAdapted':1,'mixedUnits':0,'partialUnits':0,'individualOnlyUnits':0,
    'failedFullCompilePartialUnits':0,'units':source_closures})
w.put(EV/'failure-scopes.json',{'retainedRawScope':{
    'path':w.rel(rawdir/'strict-raw.json'),'sha256':w.filehash(rawdir/'strict-raw.json'),
    'compilerExit':0,'strictExit':1,'selected':6,'matched':5,'mismatched':1,'unresolved':0,
    'allSelectedResultsAndOriginalOnlyPreserved':True},
    'screenedClosures':{'path':w.rel(EV/'initial-screening.json'),'sha256':w.filehash(EV/'initial-screening.json'),
        'unsupportedClasses':6,'wholeExcludedClosureClasses':15,'excludedUnits':3,
        'targetCompiles':0,'classification':'screening only, no compiler failure or accepted partial'},
    'failedCompilerInvocations':0,'failedHelperInvocations':0,'failedNonJavaCloseoutAttempts':1,
    'retainedCloseoutFailure':w.rel(EV/'closeout-attempt01.receipt.json'),
    'finalStrictExit':0,'oracleUnmodified':True})

receipts = []
for p in sorted(EV.rglob('*.invocation.json')):
    r = w.load(p)
    assert w.filehash(ROOT/r['stdout'])==r['stdoutSha256']
    assert w.filehash(ROOT/r['stderr'])==r['stderrSha256']
    assert w.filehash(ROOT/r['driverSnapshot'])==r['driverSha256']
    assert isinstance(r['exitCode'],int)
    receipts.append({'path':w.rel(p),'sha256':w.filehash(p),'label':r['label'],
        'exitCode':r['exitCode'],'startedAtUtc':r['startedAtUtc'],'endedAtUtc':r['endedAtUtc'],
        'executable':r['executable'],'argv':r['argv']})
assert len(receipts)==41
assert sum(r['label']=='compile' for r in receipts)==1
assert [(r['label'],r['exitCode']) for r in receipts if r['exitCode']] == [('strict-raw',1)]
w.put(EV/'invocation-inventory.json',{'javaProcesses':len(receipts),
    'counts':{'targetCompilerHypotheses':1,'helperCompiles':1,'strictComparisons':2,
        'originalJavap':21,'candidateJavap':12,'versionQueries':2,
        'candidateSnapshots':1,'candidateFrameTransforms':1,'clientExecution':0,
        'fixtures':0,'optionalRegisteredPassingSubset':0},'invocations':receipts})

# Bind every ephemeral owned build file to byte-exact durable archive content or durable file.
build_rows = []
build_bindings = [
    (ROOT/'fabric-mod/build/client-values-v8-trial01/classes',rawdir/'raw-classes.zip'),
    (ROOT/'fabric-mod/build/client-values-v8-adaptations/tool-classes',finaldir/'helper-classes.zip'),
    (ROOT/'fabric-mod/build/client-values-v8-adaptations/frame-classes',finaldir/'frame-classes.zip')]
for buildroot, archive in build_bindings:
    with zipfile.ZipFile(archive) as z:
        for p in sorted(buildroot.rglob('*')):
            if p.is_file():
                entry = p.relative_to(buildroot).as_posix()
                assert p.read_bytes()==z.read(entry)
                build_rows.append({'path':w.rel(p),'sha256':w.filehash(p),'bytes':p.stat().st_size,
                    'classification':'ephemeral-build-exactly-preserved-by-durable-archive',
                    'archive':w.rel(archive),'archiveSha256':w.filehash(archive),'entry':entry})
for r in w.load(finaldir/'build-file-bindings.json'):
    p = ROOT/r['ephemeral']
    assert p.read_bytes()==(ROOT/r['durable']).read_bytes() and w.filehash(p)==r['sha256']
    build_rows.append({'path':r['ephemeral'],'sha256':r['sha256'],'bytes':p.stat().st_size,
                       'classification':'ephemeral-build-exactly-preserved-by-durable-file','durable':r['durable']})
actual_build = sorted(w.rel(p) for root in ['client-values-v8-trial01','client-values-v8-adaptations']
                      for p in (ROOT/'fabric-mod/build'/root).rglob('*') if p.is_file())
assert actual_build==sorted(r['path'] for r in build_rows)
w.put(EV/'ephemeral-build-inventory.json',{'files':build_rows,'filesCount':len(build_rows),
    'allEphemeralFilesExactlyPreserved':True,'unaccountedBuildFiles':[]})

dependencies = w.load(EV/'dependencies.json')
with zipfile.ZipFile(ROOT/dependencies['viewArchive']['path']) as view:
    for d in dependencies['donors']:
        assert w.filehash(ROOT/d['archive'])==d['archiveSha256']
        with zipfile.ZipFile(ROOT/d['archive']) as donor:
            assert view.read(d['entry'])==donor.read(d['entry'])
            assert w.sha(view.read(d['entry']))==d['classSha256']
            assert w.metadata(view.read(d['entry']))['owner']+'.class'==d['entry']
assert len(dependencies['donors'])==5

w.put(EV/'setup-and-control-observations.json',{
    'shell':'Windows pwsh through permitted client shell tool',
    'python':sys.executable,'pythonVersion':sys.version,
    'controlCommands':[{'command':'py -3.14 decompiled/roundtrip-candidates/client-values-v8/workflow.py '+mode,
        'observedNumericShellExit':0,'completeJavaChildReceiptsRetained':True}
        for mode in ['scan','select','scan-nested','prepare','trial01','adapt']],
    'closeoutCommand':'py -3.14 decompiled/roundtrip-candidates/client-values-v8/closeout.py',
    'controlLogLimitation':'Bootstrap directory/JDK/Python discovery and Python top-level stdout were observed through client shell results, not separately fully timestamped raw invocation receipts. No retrospective full shell transcript is claimed. All 41 Java subprocess invocations have exact argv, numeric exits, full stdout/stderr, timestamps and driver/executable SHA evidence.',
    'initialSourceSelectionReadFirst':'Coordination README was fully read as required before its initial hash capture; its later pin is not a pre-read guarantee.',
    'failedSetupOrWrapperOrHelperDevelopmentObserved':True,
    'failedNonJavaCloseoutAttempts':1,'closeoutFailureReceipt':w.rel(EV/'closeout-attempt01.receipt.json'),
    'noOldCompilerOrFixtureReplay':True,'noGitCommands':True,'noDelegation':True,'noDownloads':True,
    'scope':'Only owned new scope, matching new document and scope-prefixed build paths written.',
    'historicalUnavailableConfigJsonl':'Remains unavailable and unverified; none consumed or claimed.'})

# Preserve observations as they were made; coalesce consistent resolved Windows path aliases.
observations = []
for p in [EV/'initial-protected-before.json',EV/'selected-inputs-before.json',EV/'prior-discovery-inputs-before.json',EV/'consumed-inputs-before.json']:
    data = w.load(p)
    rows = data['files'] if isinstance(data,dict) else data
    for row in rows:
        observations.append(dict(row,observationFile=w.rel(p)))
groups = {}
for r in observations:
    resolved = str(Path(r['resolvedPath']).resolve())
    key = resolved.replace('\\','/').casefold()
    if key in groups:
        assert groups[key]['sha256']==r['sha256'], 'Conflicting path alias expectations'
        groups[key]['observations'].append(r)
    else:
        groups[key] = {'path':w.rel(resolved),'resolvedPath':resolved,'sha256':r['sha256'],'observations':[r]}
protected = []
for g in groups.values():
    digest = w.filehash(g['resolvedPath'])
    assert digest==g['sha256'], 'Protected file changed: '+g['path']
    timing = 'genuine-before-after'
    caveat = None
    if g['path'].endswith('cycle-v8-coordination/README.md'):
        timing = 'post-initial-read-before-java-execution-and-after'
        caveat = 'Initial mandated full README read preceded capture; no pre-read guarantee.'
    if Path(g['resolvedPath']).resolve()==Path(sys.executable).resolve():
        timing = 'after-python-driver-startup-before-substantive-scan-and-after'
        caveat = 'The interpreter was already executing when pinned; no before-startup guarantee.'
    protected.append({'path':g['path'],'resolvedPath':g['resolvedPath'],
        'beforeSha256':g['sha256'],'afterSha256':digest,'unchanged':True,
        'afterObservedAtUtc':w.now(),'timingClassification':timing,'caveat':caveat,
        'observations':g['observations']})
after_only = []
launcher = shutil.which('py')
if launcher:
    launcher_row = {'path':str(Path(launcher).resolve()),
        'observedAtUtc':w.now(),'classification':'after-only-environment-observation',
        'role':'Used launcher discovered late; not a before-use pin'}
    try:
        launcher_row['sha256'] = w.filehash(launcher)
    except OSError as exc:
        launcher_row['sha256'] = None
        launcher_row['hashStatus'] = 'UNAVAILABLE_APPLICATION_EXECUTION_ALIAS'
        launcher_row['diagnostic'] = str(exc)
        launcher_row['failureReceipt'] = w.rel(EV/'closeout-attempt01.receipt.json')
    after_only.append(launcher_row)
w.put(OWN/'protected-hashes.json',{'schema':'client-values-v8-protected-inputs-v1',
    'cycleDate':'2026-11-30','observationClock':'Actual host UTC; recorded 2026-11-29 UTC timestamps are preserved, not relabelled to the cycle date.',
    'files':sorted(protected,key=lambda r:r['path'].casefold()),
    'beforeObservations':len(observations),'uniqueResolvedWindowsPaths':len(protected),
    'consistentAliasesCoalesced':True,'conflictingAliases':[],
    'allCapturedHashPairsUnchanged':True,'afterOnlyObservations':after_only})

w.put(EV/'evidence-readback.json',{'checkedAtUtc':w.now(),'archives':archives,
    'sourceUnits':6,'originalExactClosures':6,'rawSelected':6,'finalSelected':6,
    'nativeOrdinary':5,'adaptedExcludingOrdinary':1,'completeUnits':6,'mixedUnits':0,
    'partialUnits':0,'individualOnlyUnits':0,'failedFullCompilePartials':0,
    'newUnionAgainstFrozen449':6,'overlapWithFrozen449OrHistorical92':[],
    'rawSourcesEqualFinalAndCompilerInput':True,'sourceCompilerNamespaceBridge':'IDENTITY_NOOP',
    'allSelectedReportResultsAndErrorsRetained':True,'originalOnlyArraysRetained':True,
    'genuineDonorViewRechecked':True,'ephemeralFiles':len(build_rows),
    'allEphemeralBuildFilesDurablyPreserved':True,'processReceipts':41,
    'allExecutableAndDriverPinsPresent':True,'allCapturedProtectedPairsUnchanged':True,
    'targetLoadingOrExecution':False,'newCompilerOrOracleMeasurementByCloseout':False,
    'backgroundProcessesStartedByAgent':0,'pendingBackgroundMutations':0})

ordinary = [r['entry'] for r in additions if r['pipeline']=='ordinary']
adapted = [r['entry'] for r in additions if r['pipeline']=='adapted']
result = f'''# Client values v8 result

Cycle date: **2026-11-30**. Original cycle-eight agent14 of15.

**Six genuinely new class identities across six complete source units: five
ordinary manual matches and one additional adapted match.** The final unchanged
strict oracle reports **6 MATCH / 0 MISMATCH / 0 UNRESOLVED**, no errors or
missing originals, exit 0. Five source units are wholly ordinary and one is
wholly adapted. There are **0 mixed, 0 partial, 0 individual-only and 0
failed-full-compile partial units**. All six selected original nested closures
are single-class sets; every compiler output is preserved and accounted for.

Frozen baseline: final-seven HEAD
`f6236bd3d781cfab851946397d3eccfc41320677`, 251 ordinary plus 198 adapted
excluding ordinary = 449 accepted main-JAR identities. All six additions are
disjoint from those 449 and the separate 92 historical metadata-restored
holders. No concurrent cycle-eight additions or separate WebOSR entries are
included. No aggregate cycle total is claimed.

## Exact accepted identities

Ordinary, authentic direct successful compiler output:

```text
{chr(10).join(ordinary)}
```

Adapted, excluding ordinary:

```text
{chr(10).join(adapted)}
```

The source units are general regex string constants, a message exception,
an exception-consumer interface, two collection-builder interfaces and a
UUID/string/int-array utility. The UUID helper has no session/authentication
owner logic or dependencies. Specialized Apollo, HUD, event, lifecycle,
input, resource/rendering/math, network, session and configuration owners
are outside this selection.

## Compiler budget, retained failure and complete closure

| Scope | Source units | Emitted classes | Compiler exit | Strict exit | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| Trial01: new raw complete scope | 6 | 6 | 0 | 1 | 5 | 1 | 0 |
| Same six outputs, existing uniform frame stage | 6 | 6 | — | 0 | 6 | 0 | 0 |

Exactly **one materially new target compiler hypothesis** was used. Two
allowed target hypotheses and the optional registered passing subset remain
unused. There are no failed target/helper compilations, missing compiler
outputs or extra nested classes. The one full failed raw strict scope is
preserved, including every selected result, difference, error, limit and
the full original-only array. No passing-only recompilation masks a failure.

The raw mismatch is solely the consumer's StackMapTable fact. The read-only
existing `PruneDeadFrameLocals.java` applies its unchanged candidate-only
uniform compact liveness policy to all six classes. It changes two frame
sites in one class (four dead-local-slot occurrences) and preserves five
classes byte-identically. Its proof checks idempotence, unchanged input and
tool bytes, and changes confined to StackMapTable bytes and enclosing
lengths. Both changed and NOOP per-class stage hashes are retained. No
original instructions/frames, constant-pool insertion, arbitrary stripping,
new transformation or known pruner-rejection workaround is used.

Initial static screening excluded three unsupported type-annotation source
closures covering fifteen identities (six directly unsupported class files).
They were never target-compiled. Their full original disassemblies and
screening dispositions remain durable, separate from the six accepted units.
No earlier compiler, strict, adaptation or fixture measurement was replayed.

## Exact sources, classpath and native stages

All six final sources retain their raw CFR bytes, including comments. Source
SHA equals actual compiler-input SHA through an explicit identity namespace
bridge; no source or class namespace remapping is needed. `selection.json`,
`source-justification.md`, and `evidence/source-closures.json` identify every
full original and emitted nested set. `evidence/class-additions.json` binds
the six original/source/native/final hashes to their authentic manual
compiler/strict evidence. This is not a fabricated coordinator report.

The actual installed JDK is Eclipse Adoptium **17.0.19** at
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot`; selected original
and compiled classes have major version 61. Actual target arguments include
`--release 17 -proc:none -implicit:none -encoding UTF-8`, an explicit empty
sourcepath and only an owned annotation declaration view on the classpath.
That view contains five unchanged genuine donor classes: original-JAR
`RegExp`, `Language`, `NonNls`, `Contract`, and already-local Lombok 1.18.30
`Generated`. Archive/class ownership, hashes, closure references, duplicate
entries, selected multi-release variants and target-owner absence are
checked and retained. Neither entire donor JAR is added to the target
classpath. No stubs, fabricated annotations, throws additions or downloads
are used. Standalone genuine ASM 9.8 core/tree/analysis are used solely for
the unchanged helper.

There are **41 actual Java process receipts**: one target compile, one helper
compile, two strict comparisons, 21 original static javap inspections,
twelve candidate static javap inspections, two version queries, one input
snapshot and one frame transformation. Each has the actual executable,
full argv (no argfiles), numeric exit, cwd, start/end UTC, full stdout/stderr
and driver/executable SHA pins. The only nonzero child exit is raw strict
exit 1. Bootstrap discovery and top-level Python control stdout were observed
through client shell results; no retrospective fully timestamped raw shell
receipt is claimed. One non-Java closeout attempt exited 1 while hashing the
Windows Python launcher alias. Its exact observed traceback, failed driver
and six partial generated artifacts are retained. Recovery marks the late
launcher hash unavailable and repeats only evidence readback/sealing, with
no compiler, oracle or transformation replay. A failed recovery-patch context
validation applied no changes and is recorded in the failure receipt. The
setup/control observations and closeout-failure receipt record this boundary.

The six actual synchronous Python driver commands use `py -3.14` and
`decompiled/roundtrip-candidates/client-values-v8/workflow.py`, respectively
with `scan`, `select`, `scan-nested`, `prepare`, `trial01` and `adapt`.
The terminal command is `py -3.14
decompiled/roundtrip-candidates/client-values-v8/closeout.py`.

## Durable handoff, timing and limits

Three checked ZIPs retain every raw output, every final frame-stage output
and all eleven compiled helper classes; the fourth checked archive is the
exact five-entry annotation JAR. All 25 ephemeral build files have byte-exact
durable archive/file bindings. Only
`fabric-mod/build/client-values-v8-trial01` and
`fabric-mod/build/client-values-v8-adaptations` are disposable build scopes.
All logs, receipts, failed selected results, full reports and snapshots are
under the owned candidate evidence tree, including ignored files.

`protected-hashes.json` preserves genuine captured before/after SHA pairs
and exact resolved Windows paths; all pairs remain unchanged. Consistent
case/slash aliases are coalesced without conflicting expectations. The
mandated first README read preceded its capture; the Python interpreter was
already executing when first pinned. Those timings and the launcher late
after-only observation are explicit and are not promoted to earlier
guarantees. Actual host UTC observations fall on 2026-11-29 while the assigned
cycle date is 2026-11-30; actual timestamps are preserved without relabelling.
Original, oracle, baseline, raw sources, JDK compilation inputs and genuine
dependency/tool inputs are captured before their substantive use or Java
execution as recorded. The unavailable old configuration JSONL streams
remain unavailable and unverified.

`inventory.json` is the terminal SHA-256/length inventory of every durable
owned artifact and the matching NEW Fabric document, excluding only itself.
The separate ephemeral inventory covers every scope-owned build file.
The terminal inventory SHA is returned in the handoff to avoid self-reference.
No ordinary-batch manifest or coordinator result was registered.

Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Unchanged strict oracle SHA-256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

MATCH establishes only selected structural equality under the unchanged
`resolved-class-structure-v1` policy. It does not prove source-text identity,
runtime semantics, JVM verification, linking, full dependency/runtime closure,
whole-client compilation, or native/network/pixel parity. Existing oracle
bounds and unsupported structures remain unchanged.

No Git command, delegation, protected/shared/old-sealed edit, download,
target loading/execution or client/native launch occurred. All agent-started
processes are synchronous and complete. **No background mutations or
post-seal writes remain.** The coordinator alone handles Git and retention.
'''
(OWN/'RESULT.md').write_text(result,encoding='utf-8')
DOC.parent.mkdir(parents=True,exist_ok=True)
DOC.write_text(result,encoding='utf-8')
assert (OWN/'RESULT.md').read_bytes()==DOC.read_bytes()

files = sorted([p for p in OWN.rglob('*') if p.is_file() and p!=OWN/'inventory.json']+[DOC],key=lambda p:w.rel(p).casefold())
rows, seen = [], {}
for p in files:
    assert not p.is_symlink()
    path = w.rel(p)
    key = str(p.resolve()).replace('\\','/').casefold()
    digest = w.filehash(p)
    if key in seen:
        assert seen[key]==digest
        raise RuntimeError('Duplicate terminal resolved path')
    seen[key] = digest
    rows.append({'path':path,'sha256':digest,'bytes':p.stat().st_size,'classification':'durable-owned-artifact'})
w.put(OWN/'inventory.json',{'schema':'client-values-v8-terminal-inventory-v1','sealedAtUtc':w.now(),
    'cycleDate':'2026-11-30','excludedOnly':'decompiled/roundtrip-candidates/client-values-v8/inventory.json',
    'ordinary':5,'adaptedExcludingOrdinary':1,'newDistinctClasses':6,'completeUnits':6,
    'mixedUnits':0,'partialUnits':0,'individualOnlyUnits':0,'fileCount':len(rows),
    'backgroundMutations':0,'files':rows})
# Terminal checked readback only: no writes after this point.
saved = w.load(OWN/'inventory.json')
assert len(saved['files'])==len(files)
for r in saved['files']:
    assert w.filehash(ROOT/r['path'])==r['sha256'] and (ROOT/r['path']).stat().st_size==r['bytes']
assert sorted(r['path'] for r in saved['files'])==sorted(w.rel(p) for p in files)
print(json.dumps({'sealed':True,'newDistinctClasses':6,'ordinary':5,'adaptedExcludingOrdinary':1,
    'completeSourceUnits':6,'mixedUnits':0,'partialUnits':0,'individualOnlyUnits':0,
    'javaProcesses':41,'targetCompilerHypotheses':1,'terminalDurableFiles':len(rows),
    'ephemeralFilesDurablyPreserved':len(build_rows),
    'protectedUniqueResolvedPaths':len(protected),'protectedBeforeObservations':len(observations),
    'inventory':w.rel(OWN/'inventory.json'),'inventorySha256':w.filehash(OWN/'inventory.json'),
    'result':w.rel(OWN/'RESULT.md'),'document':w.rel(DOC),'pendingBackgroundMutations':0},indent=2))
