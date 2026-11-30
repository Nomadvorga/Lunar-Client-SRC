"""Resume after the recorded ancillary .gitignore drift; do not replay completed proof jobs."""
import collections
import json
from pathlib import Path
import sys
import traceback
import run as r
import seal as s

HERE, ROOT, EV, DOC = s.HERE, s.ROOT, s.EV, s.DOC
load, row, rel = s.load, s.row, s.rel

def recover():
    assert load(EV/'review.failed.json')['exit']==1
    assert not (EV/'review.finished.json').exists()
    assert not (HERE/'RESULT.json').exists()
    # These completed phase outputs are consumed, not regenerated or rerun.
    checks=load(EV/'independent-framing-check.json')
    assert checks['onlyExistingStackMapPayloadsAndDerivedLengthsDiffer']
    assert len(checks['controls'])==6 and all(x['passed'] for x in checks['controls'])
    accepted=load(HERE/'accepted-entries.json')
    assert accepted['counts']==dict(ordinary=0,adapted=1,union=1,completeSourceUnits=1)
    assert accepted['adapted'][0]['entry']==s.ENTRY and accepted['adapted'][0]['strictResult']['status']=='MATCH'
    experiments=load(HERE/'experiment-register.json')
    assert experiments['totalPipelineChildCommands']==14 and experiments['materiallyNewTargetCompilerHypotheses']==1
    preservation=load(HERE/'build-preservation.json')
    archives=load(EV/'archive-checks.json')
    assert archives['completeBuildArchive']==preservation['archive']
    assert preservation['completeReadback']
    dedup=load(EV/'deduplication.json')
    assert dedup['overlaps']==[] and dedup['confirmedCount']==453 and dedup['historicalHoldersCount']==92
    native=load(EV/'adapt01-native-audit.json')
    assert native['classes'][0]['idempotent']
    report=load(EV/'adapt01-strict-full.json')
    rawreport=load(EV/'trial01-strict-full.json')
    selection=load(EV/'trial01-selection.json')

    observations=[json.loads(line) for line in r.PINS.read_text().splitlines()]
    groups=collections.defaultdict(list)
    for observation in observations:
        groups[str(Path(observation['path']).resolve()).casefold()].append(observation)
    protected=[]
    ancillary_drift=[]
    for key, seen in sorted(groups.items()):
        p=Path(seen[0]['path']).resolve(strict=True)
        identities={(x['sha256'],x['bytes']) for x in seen}
        assert len(identities)==1, f'conflicting earlier alias/time observations: {p}'
        after=r.identity(p)
        unchanged=(after['sha256'],after['bytes'])==next(iter(identities))
        if not unchanged:
            assert p==ROOT/'.gitignore', f'execution or substantive protected input changed: {p}'
            ancillary_drift.append(dict(path=str(p),beforeObservations=seen,after=after,afterObservedUtc=r.now(),
                afterLastWriteUtc=r.datetime.datetime.fromtimestamp(p.stat().st_mtime,r.datetime.timezone.utc).isoformat(),
                role='Ancillary ignore-convention input, never passed to javac, pruner or oracle',
                actor='Unknown; this task did not write this shared file',
                effect='Does not alter source/compiler/classpath/helper/oracle proof inputs',
                historicalContentAvailable=False))
            snapshot=EV/'shared-ignore-after.txt'
            snapshot.write_bytes(p.read_bytes())
            assert r.identity(snapshot)['sha256']==after['sha256']
        protected.append(dict(resolvedWindowsPath=str(p),casefoldKey=key,aliases=sorted({x['path'] for x in seen}),
            observations=seen,after=after,afterObservedUtc=r.now(),unchanged=unchanged,
            category='ancillary-input-drift' if not unchanged else 'unchanged-protected-input',
            timingCategories=sorted({x['timing'] for x in seen}),
            timingCaveat=('Mandatory read preceded first recorded hash.' if any(x['timing']=='late-first-read' for x in seen) else
                'Direct baseline check first consumed at terminal review, after experiments.' if any(x['timing']=='before-terminal-deduplication' for x in seen) else
                'Current paired hashes establish stability since recorded observations, not earlier unrecorded timing.')))
    assert len(ancillary_drift)==1
    r.write_json(EV/'ancillary-input-drift.json',dict(checkedUtc=r.now(),observations=ancillary_drift,
        sharedWritesByThisTask=False,recovery='Resume after completed archive/ledger/review checks; no completed pipeline job replayed.',
        failedReview=row(EV/'review.failed.json'),failedReviewSource=row(HERE/'seal.py')))
    r.write_json(HERE/'protected-hashes.json',dict(schema='config-values-v9-temporal-protected-hashes-v1',
        checkedAtUtc=r.now(),observationCount=len(observations),uniqueResolvedWindowsPaths=len(protected),
        timingCategoryCounts=dict(collections.Counter(x['timing'] for x in observations)),
        unchangedPathCount=sum(x['unchanged'] for x in protected),changedAncillaryPathCount=len(ancillary_drift),
        executionAndSubstantiveInputsUnchanged=True,allProtectedPathsUnchanged=False,
        conflictingAliases=[],afterOnlyPaths=[],ancillaryDrift=row(EV/'ancillary-input-drift.json'),
        unavailableHistoricalAuditStreams=dict(count=4,status='unavailable/unverified; not opened, reconstructed or relabeled'),
        unavailableEnvironmentPaths=[dict(path='D:/projects/Lunar-client-crack/cycle-v9-coordination/README.md',
            role='Initial incorrect root-relative coordination lookup',result='file not found',childExit=None,
            timing='setup tool error before corrected coordination-path discovery; no child exit invented')],inputs=protected))
    r.write_json(EV/'recovery-notes.json',dict(createdUtc=r.now(),
        failedReview=dict(exit=1,receipt=row(EV/'review.failed.json'),source=row(HERE/'seal.py'),
            reached='Completed deduplication, independent framing controls, command receipts, full build/class archive checks and accepted ledger; failed during protected input comparison.'),
        retainedPhaseArtifacts=[row(p) for p in [EV/'deduplication.json',EV/'independent-framing-check.json',
            HERE/'experiment-register.json',HERE/'build-preservation.json',EV/'archive-checks.json',HERE/'accepted-entries.json']],
        recovery='Classify only observed .gitignore drift as ancillary; require every other protected path to match its earlier observations. Preserve failed script, failure, shared-file after snapshot, hashes and real timestamps.',
        replayedCompilerOracleTransformFixtureJobs=0,modifiedSharedFiles=0,
        earlyWrapperEvidence='Harness records successful inspect/witnesses/declarations/prepare wrapper exits. These early runner versions had no durable wrapper recorder. Later wrapper snapshots/receipts are retained. No missing early wrapper source bytes are claimed.',
        setupError=dict(path='D:/projects/Lunar-client-crack/cycle-v9-coordination/README.md',kind='read tool file-not-found',numericChildExit=None),
        historicalUnavailable=dict(count=4,status='unavailable/unverified')))

    limitations=list(report['limits'])+[
        'Structural equality is neither source/comment identity nor JVM verification, runtime/dependency closure, full-client build, behavioral, native or pixel parity.',
        'Four historical inverse configuration-audit JSONL streams remain unavailable/unverified.',
        'Raw javac scope remains MISMATCH; the sole accepted entry is adapted only.',
        'No main-session class index or shared project totals were modified; coordinator review remains pending.',
        'Mandatory coordination/reservation reads predate first recorded hashes; direct baseline/historical checks were terminal only.',
        'Ancillary shared .gitignore changed during the session; before/after identities are retained. All other protected paths, including proof execution inputs, match earlier pins.',
        'Early successful wrapper commands are known from harness results; their early runner byte versions were not snapshotted.']
    result=dict(schema='config-values-v9-result-v1',assignment='13/15',taskDate='2026-11-30',status='PASS_WITH_RETAINED_NATIVE_MISMATCH_AND_ANCILLARY_DRIFT',
        ordinaryGain=0,adaptedGain=1,identityGain=1,completeSourceUnitGain=1,mixedSourceUnits=0,partialSourceUnits=0,
        exactOrdinaryEntries=[],exactAdaptedEntries=[s.ENTRY],acceptedLedger=row(HERE/'accepted-entries.json'),
        sourceUnits=accepted['sourceUnits'],
        sourceVersions=dict(raw=selection['rawSource'],accepted=selection['source'],compiler=selection['compilerSource']),
        baseline=dict(ordinary=254,adapted=199,union=453),blockOnlyProjectedTotals=dict(ordinary=254,adapted=200,union=454),
        projectedTotalsAreNotCoordinatorAdmission=True,wholeClientReadiness='UNKNOWN',
        targetCompilerHypotheses=1,maximumTargetCompilerHypotheses=3,optionalSubsetUsed=False,
        commandCounts=experiments['counts'],pipelineChildCommandCount=14,
        rawStrict=dict(exit=1,selected=1,matched=0,mismatched=1,unresolved=0,errors=0,report=row(EV/'trial01-strict-full.json')),
        adaptedStrict=dict(exit=0,selected=1,matched=1,mismatched=0,unresolved=0,errors=0,report=row(EV/'adapt01-strict-full.json')),
        protectedUniquePaths=len(protected),protectedObservations=len(observations),
        protectedUnchangedPaths=sum(x['unchanged'] for x in protected),changedAncillaryPaths=1,
        actualJdk='Eclipse Adoptium 17.0.19.10; release 17',actualAsm='9.7.1',
        nativeFrameChanges=dict(frames=16,slots=23,idempotent=True,onlyStackMapPayloadsAndDerivedLengths=True),
        selectedOriginalImplementationsOnCompilerClasspath=False,noOriginalFramesConsulted=True,
        targetLoadedOrExecuted=False,gitCommands=0,delegation=0,downloads=0,sharedOrSealedMutationsByTask=0,backgroundWriters=0,
        retainedReviewFailure=dict(exit=1,receipt=row(EV/'review.failed.json')),recovery=row(EV/'recovery-notes.json'),
        limitations=limitations,terminalInventory='inventory.json',terminalShaReportedExternally=True)
    r.write_json(HERE/'RESULT.json',result)
    changed=ancillary_drift[0]
    text=f'''# Configuration feature values v9

Assignment 13/15, ninth cycle, **November 30, 2026**.
**PASS: 0 ordinary gains, 1 adapted identity, 1 complete source unit.**
The native strict mismatch and an ancillary shared-input drift are retained.
Zero mixed or partial source units are admitted by this block.

## Accepted identity and source closure

`{s.ENTRY}`

This feature-override value holds nullable feature/category/language sets and a
language-path prefix. Its complete original owner-plus-`$` closure is this singleton
entry. The source-to-compiler identifier/namespace bridge is identity. Both the
raw CFR source and actual compiler-input byte versions, their hashes and a justified
source patch are preserved. Only the adapted representation is accepted.

## Actual bounded experiments

| Scope | Target compiler exit | Strict exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| `trial01`, repaired source | 0 | 1 | 1 | 0 | 1 | 0 |
| `adapt01`, unchanged candidate-only liveness | no new target compile | 0 | 1 | 1 | 0 | 0 |

Exactly **1 of at most 3 materially new target compiler hypotheses** ran; the
optional preregistered subset was unused. The successful compiler emitted exactly
the complete singleton closure. No failed-compiler partial output is promoted.
Both full strict reports retain all 17,431 original-only entries, original/candidate
hashes, failed selected results, errors and policy limits.

There are **14 recorded pipeline child commands**: 1 target compiler, 2 helper
compilers, 2 strict comparisons, 1 native pruner snapshot, 1 native transform,
5 javap witnesses and 2 version probes. The native strict exit is numeric 1;
all other pipeline child exits are numeric 0. Review/finalization Python wrappers
are separate. No completed compiler, oracle, transform or fixture was replayed.

## Genuine compilation and witnessed source repair

The actual local Eclipse Adoptium **JDK 17.0.19.10** used `--release 17`,
`-g:none -proc:none -implicit:none -encoding UTF-8`, an empty sourcepath and a
single exact **ten-entry genuine supplier archive**. That archive contains two
Guava hierarchy declarations, six genuine annotation/meta declarations, one
nonselected client category declaration and its genuine interface. Every entry
is unchanged and pinned to its already-local donor/container; exact bytes are read
back. Duplicate/case aliases and selected multi-release alternatives are rejected.
No selected original implementation replaces source; its only parent is
`java/lang/Object`. No runtime dependency-closure claim follows from this view.

The repair removes CFR's extra alias/incorrect generic Set local and restores two
witnessed if/else loop joins. Saved original disassembly supports the generic
signature, local slots, maxima and branch targets. Successful raw javac output
differs in exactly three `StackMapTable` facts. Its native mismatch remains explicit
and is never counted as ordinary.

The existing unchanged `PruneDeadFrameLocals.java` receives only candidate input,
using uniform compact encoding and actual local **ASM 9.7.1**. Its native per-class
audit records **16 changed frames, 23 pruned slots**, idempotence and unchanged
protected source/dependency/input hashes. Only StackMap payloads and derived
lengths change. An independent read-only parser confirms identical constant-pool
and non-frame bytes, with **six** in-memory preservation/rejection controls and no
class emission. All raw/namespace/synthetic-name/captured-field/frame/oracle stages,
including NOOPs, preserve exact SHA chains.

There is no original code/frame graft, metadata stripping, COMPUTE_FRAMES/MAXS,
constant-pool insertion, rejection bypass or oracle weakening. The adapted entire
selected scope passes unchanged `resolved-class-structure-v1`: selected 1, matched
1, mismatched 0, unresolved 0, original missing 0, errors 0, actual strict exit 0.
`accepted-entries.json` binds that result to complete source and compiler versions,
specifications, durable class archives, stage chains and original/candidate hashes.

## Deduplication, protection and retained failure

This entry is absent from **621 reserved entries / 429 reserved owners**, the
confirmed **453 identities**, frozen **449** index and separate **92** historical
holders. Reservations were checked before compilation. Direct frozen-index and
historical-holder checks occurred only at terminal review; they are not labeled
pretrial pins. This block alone would yield **254 ordinary + 200 adapted = 454**,
pending coordinator admission and excluding concurrent v9 work. Readiness remains
**UNKNOWN**. No shared class index or project totals were edited.

`protected-hashes.json` retains **{len(observations)} observations across {len(protected)} unique resolved
Windows paths**, aliases, roles, real timestamps and timing categories. Of those,
**{sum(x['unchanged'] for x in protected)} paths are unchanged; one ancillary path changed**. Mandatory coordination
and reservation reads preceded their first recorded hashes and are labeled
late-first-read. Claimed earlier tool pins are distinguished from direct recorded
before-read and before-execution observations. Direct baseline/historical checks
are terminal only. Current hashes never imply earlier unrecorded timing.

The first review wrapper exited **1** after completing deduplication, framing
controls, all command receipt checks, complete archive/build preservation and the
accepted ledger. Its protected-input comparison detected shared `.gitignore`
drift: initial SHA `{changed['beforeObservations'][0]['sha256']}`
({changed['beforeObservations'][0]['bytes']} bytes), later SHA
`{changed['after']['sha256']}` ({changed['after']['bytes']} bytes).
The observed later modification time is `{changed['afterLastWriteUtc']}`.
The actor is unknown; this task did not write that shared file. The file was an
ancillary ignore-convention reference, never a compiler/pruner/oracle input. Every
other protected source, donor, executable, helper, original and oracle path matches
its earlier pins. The failed wrapper/source, traceback, before/after observations
and current ignore-file byte snapshot remain durable. Recovery resumes at that
failed protection phase, explicitly records the drift and never reruns completed
proof jobs or masks the changed path as unchanged.

An initial incorrect root-level coordination lookup also returned file-not-found;
the correct nested path was used. Its child exit is unknown and is not invented.
The early successful inspect/witnesses/declarations/prepare wrapper exits are known
from harness results; these early runner versions had no durable wrapper snapshot.
The later compiler/adaptation runner versions, precise child argv/logs and actual
exits are preserved. Missing early wrapper byte versions are not claimed.

Reserved v8 radio/enum owners and the known live config-store LinkedHashSet/Set
frame failure were excluded. Four historical configuration inverse-audit JSONL
streams remain unavailable/unverified and were not reconstructed or relabeled.
No active peer was read. No Git command, delegation, download, target/client
execution, shared/sealed mutation by this task or background writer occurred.

## Durable handoff and limitations

`build-preservation.json` maps all **{preservation['completeFileCount']}** scope-owned ignored build files to
the fully read-back `evidence/build-complete.zip`, alongside separate checked raw,
adapted, original-selected and helper class ZIPs. Full failed/passing strict
reports, native audits, compiler bridges, emissions, logs, source patch and ledger
are durable. The matching Fabric document contains this exact handoff text.

`RESULT.json` records exact gains/classes/source units and provisional block-only
totals. The terminal `inventory.json` includes every durable owned candidate file
and the matching Fabric document, including ignored archives and empty logs,
excluding only itself. Loose ignored build files have complete archive-entry
preservation; the terminal SHA is returned externally. No background writes remain.
Coordinator review and Git admission are separate.

These strict structural matches establish neither original author text/comments,
JVM type-flow verification, runtime/dependency closure, behavior, full-client build,
native nor pixel parity. Unknown metadata is not weakened into acceptance.
'''
    assert not (HERE/'RESULT.md').exists() and not DOC.exists()
    (HERE/'RESULT.md').write_text(text,encoding='utf-8',newline='\n')
    DOC.write_text(text,encoding='utf-8',newline='\n')
    print(json.dumps(dict(recovery='PASS_WITH_RECORDED_ANCILLARY_DRIFT',ordinaryGain=0,adaptedGain=1,
        completeSourceUnits=1,protectedPaths=len(protected),unchanged=sum(x['unchanged'] for x in protected),changedAncillary=1)))

def terminal():
    assert not (HERE/'inventory.json').exists()
    assert (HERE/'RESULT.md').read_bytes()==DOC.read_bytes()
    assert load(EV/'recovery.finished.json')['exit']==0
    result=load(HERE/'RESULT.json')
    assert (result['ordinaryGain'],result['adaptedGain'],result['identityGain'])==(0,1,1)
    assert not list(HERE.rglob('*.class'))
    protected=load(HERE/'protected-hashes.json')
    assert protected['executionAndSubstantiveInputsUnchanged']
    assert protected['changedAncillaryPathCount']==1 and not protected['allProtectedPathsUnchanged']
    r.write_json(EV/'seal-preflight.json',dict(checkedUtc=r.now(),status='ALL_PREINVENTORY_CHECKS_COMPLETED',
        argv=[sys.executable,'-B',str(Path(__file__).resolve()),'terminal'],runner=row(__file__),
        result=row(HERE/'RESULT.json'),document=row(DOC),allTaskWritesPrecedeInventory=True,
        retainedReviewExit=1,recoveryExit=0,ancillaryInputDriftRecorded=True,backgroundWriters=0,
        terminalWrapperExit='Actual numeric exit reported by invoking harness; no anticipatory receipt.'))
    paths=sorted([p for p in HERE.rglob('*') if p.is_file()]+[DOC],key=lambda p:rel(p).casefold())
    items=[row(p) for p in paths]
    assert len(items)==len({x['path'].casefold() for x in items})
    inventory=dict(schema='config-values-v9-terminal-inventory-v1',createdUtc=r.now(),root=str(ROOT),scope=rel(HERE),
        fileCount=len(items),files=items,includedDocument=rel(DOC),excludedOnly=rel(HERE/'inventory.json'),
        ignoredBuildRepresentation='build-preservation.json and complete read-back evidence/build-complete.zip; loose build is ephemeral',
        ancillarySharedInputDriftRecorded=True,backgroundWriters=0)
    r.write_json(HERE/'inventory.json',inventory)
    # Final write above. Verify persistence and complete file coverage without mutating anything.
    sealed=load(HERE/'inventory.json')
    assert sealed==inventory
    for item in sealed['files']: assert row(ROOT/item['path'])==item
    actual={rel(p) for p in HERE.rglob('*') if p.is_file()}|{rel(DOC)}
    assert actual=={x['path'] for x in items}|{rel(HERE/'inventory.json')}
    print(json.dumps(dict(status='SEALED',ordinaryGain=0,adaptedGain=1,identityGain=1,completeSourceUnitGain=1,
        fileCount=len(items),inventory=row(HERE/'inventory.json'),remainingBackgroundWrites=0)))

if __name__=='__main__':
    action=sys.argv[1]
    if action=='terminal':
        terminal()
    elif action=='recover':
        r.write_json(EV/'recovery.started.json',dict(startedUtc=r.now(),argv=[sys.executable,'-B',str(Path(__file__).resolve()),action],runner=row(__file__)))
        try: recover()
        except BaseException:
            r.write_json(EV/'recovery.failed.json',dict(endedUtc=r.now(),exit=1,traceback=traceback.format_exc()))
            raise
        r.write_json(EV/'recovery.finished.json',dict(endedUtc=r.now(),exit=0))
    else: raise ValueError('unknown finalization action')
