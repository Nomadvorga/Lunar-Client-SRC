"""Preserve once, report actual retained evidence, then terminally inventory once."""
import collections
import datetime
import os
import platform
from work import *

DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md'
ARCHIVE=EV/'complete-build-proof.zip'

def preserved():
    assert not ARCHIVE.exists()
    build_files=files(BUILD); objects={}; rows=[]
    for p in build_files:
        data=p.read_bytes(); digest=sha_bytes(data)
        if digest in objects: assert objects[digest]==data
        else: objects[digest]=data
        rows.append(dict(path=rel(p),buildRelativePath=p.relative_to(BUILD).as_posix(),sha256=digest,bytes=len(data),
                         classification='ephemeral-owned-build-file-exactly-preserved',archiveMember='objects/'+digest))
    with zipfile.ZipFile(ARCHIVE,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for digest,data in sorted(objects.items()): z.writestr('objects/'+digest,data)
    with checked_zip(ARCHIVE) as z:
        assert set(z.namelist())=={'objects/'+s for s in objects}
        for row in rows:
            data=z.read(row['archiveMember'])
            assert len(data)==row['bytes'] and sha_bytes(data)==row['sha256']
        for p in build_files: assert sha(p)==next(r['sha256'] for r in rows if r['path']==rel(p))
    save(EV/'build-archive-index.json',dict(archive=rec(ARCHIVE),encoding='Content-addressed ZIP objects/<sha256>; map each original build file through this index. Identical bytes stored once.',
         buildDirectory=rel(BUILD),fileCount=len(rows),uniqueStoredObjects=len(objects),
         fileBytes=sum(r['bytes'] for r in rows),uniqueObjectBytes=sum(len(b) for b in objects.values()),
         files=rows,emptyDirectories=[p.relative_to(BUILD).as_posix() for p in sorted(BUILD.rglob('*')) if p.is_dir() and not any(p.iterdir())],
         checkedReadback=True,allIgnoredBuildFilesIncluded=True,removedBuildFiles=False,backgroundProcesses=False))
    print('Preserved build files',len(rows),'unique objects',len(objects),flush=True)

def build_record(p,index):
    row=next(x for x in index['files'] if x['path']==rel(p))
    assert sha(p)==row['sha256']
    return dict(path=rel(p),sha256=row['sha256'],bytes=row['bytes'],archive=rel(ARCHIVE),archiveMember=row['archiveMember'])

def summarize():
    index=load(EV/'build-archive-index.json')
    assert sha(ARCHIVE)==index['archive']['sha256']
    final=load(EV/'trial-03-pruned.strict-full.json')
    assert (final['selected'],final['matched'],final['mismatched'],final['unresolved'],final['original_missing'])==(4,4,0,0,0)
    assert not final['errors'] and final['policy']=='resolved-class-structure-v1'
    expected={o+'.class' for o in OWNERS.values()}
    assert {r['entry'] for r in final['results']}==expected
    assert all(r['status']=='MATCH' and not r['differences'] for r in final['results'])
    baseline=load(ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json')
    assert len(baseline['classes'])==449
    assert not expected & {c['entry'] for c in baseline['classes']}
    assert not expected & set(DISCOVERY['historicalHolders'])
    commands=[]
    for path in sorted((EV/'commands').glob('*.command.json')):
        command=load(path); result_path=path.with_name(path.name.replace('.command.json','.result.json')); result=load(result_path)
        for log in ['stdout','stderr']:
            assert sha(ROOT/result[log]['path'])==result[log]['sha256']
        commands.append(dict(label=path.name[:-13],command=rec(path),result=rec(result_path),kind=command['kind'],
                             executable=command['executable'],argv=command['argv'],startedUtc=command['startedUtc'],finishedUtc=result['finishedUtc'],exitCode=result['exitCode']))
    counts=dict(collections.Counter(c['kind'] for c in commands))
    assert counts['target-compiler']==3 and counts['helper-compiler']==1 and counts['strict-oracle']==7
    save(EV/'invocations.json',dict(nativeCount=len(commands),byKind=counts,commands=commands,
         targetHypotheses=3,optionalFinalSubset=0,oldTrialsReplayed=False,postSealWork='none',argfilesUsed=False))
    report_stages=[]; audits=[]; sources=[]; compiler_scopes=[]
    selected_payloads=set()
    for trial in ['01','02','03']:
        emitted=load(EV/('trial-'+trial)/'emitted.json')
        compiler_scopes.append(dict(trial=trial,exitCode=emitted['exitCode'],emittedCount=len(emitted['classes']),
                                  completeCompilerScope=emitted['completeCompilerScope'],sourceUnitCount=4,
                                  qualification='Failed compiler scope, no emitted class and no acceptance.' if emitted['exitCode'] else 'Successful full compiler scope; all emitted classes retained and compared at every actual stage.'))
        for source in sorted((EV/('trial-'+trial)/'source-snapshot').rglob('*.java')):
            entry=source.relative_to(EV/('trial-'+trial)/'source-snapshot').as_posix()
            compiler_source=OWN/('sources-'+trial)/entry
            assert source.read_bytes()==compiler_source.read_bytes()
            owner=entry[:-5]; raw_source=OWN/'source-inputs'/entry
            sources.append(dict(trial=trial,owner=owner,sourceSnapshot=rec(raw_source),compilerInput=rec(compiler_source),
                                immutableInvocationSnapshot=rec(source),sourceCompilerBridge='Exact reversible dependency identifier aliases plus explicit retained CFR/source-structure repairs. See initial/second/third-hypothesis-source-repairs.json; no hidden byte bridge.',
                                sameByteInputAsPriorTrial=(trial!='01' and sha(source)==sha(OWN/('sources-'+('01' if trial=='02' else '02'))/entry))))
        if trial=='01':
            assert emitted['exitCode']==1 and not emitted['classes']
            continue
        assert emitted['exitCode']==0
        inverse_rows=[json.loads(line) for line in (BUILD/('trial-'+trial)/'inverse/audit.jsonl').read_text(encoding='utf-8').splitlines()]
        native_inverse={r['outputEntry']:r for r in inverse_rows}
        named=load(EV/('trial-'+trial+'-names.audit.json'))
        native_names={r['entry']:r for r in named['classes']}
        assert named['mappingCount']==6 and named['allEmittedClassesRetained']
        stage_paths={'raw':BUILD/('trial-'+trial)/'raw','inverse':BUILD/('trial-'+trial)/'inverse/classes','named':BUILD/('trial-'+trial)/'named'}
        if trial=='03': stage_paths['pruned']=BUILD/'trial-03/pruned'
        for stage,directory in stage_paths.items():
            strict_report=EV/('trial-'+trial+'-'+stage+'.strict-full.json'); measured=load(strict_report)
            assert {r['entry'] for r in measured['results']}==expected
            assert {p.relative_to(directory).as_posix() for p in directory.rglob('*.class')}==expected
            report_stages.append(dict(trial=trial,stage=stage,selected=measured['selected'],matched=measured['matched'],mismatched=measured['mismatched'],unresolved=measured['unresolved'],report=rec(strict_report),originalOnlyArrayRetained=True))
            for row in measured['results']:
                file=directory/row['entry']; record=build_record(file,index); selected_payloads.add(record['sha256'])
                assert record['sha256']==row['recompiled_sha256']
                audit=dict(trial=trial,stage=stage,entry=row['entry'],output=record,strictResult=row,
                           fullStrictReport=rec(strict_report),compilerExit=emitted['exitCode'])
                if stage=='raw':
                    assert record['sha256']==next(r['sha256'] for r in emitted['classes'] if r['entry']==row['entry'])
                    audit['nativeOperation']='Successful explicit-source javac output; full emitted inventory and exact command retained.'
                elif stage=='inverse':
                    native=native_inverse[row['entry']]
                    assert native['inputSha256']==sha(stage_paths['raw']/row['entry']) and native['outputSha256']==record['sha256']
                    assert native['inverseForwardCanonicalIdentity'] and not native['flagChanges']
                    audit['nativeAudit']=native; audit['byteIdentical']=native['inputSha256']==native['outputSha256']
                elif stage=='named':
                    native=native_names[row['entry']]
                    assert native['inputSha256']==sha(stage_paths['inverse']/row['entry']) and native['outputSha256']==record['sha256']
                    assert native['candidateInverseSerializationEqual']
                    audit['nativeAudit']=native; audit['byteIdentical']=native['byteIdentical']
                else:
                    native=next(r for r in load(EV/'trial-03-prune.audit.json')['classes'] if r['entry']==row['entry'])
                    assert native['input_sha256']==sha(stage_paths['named']/row['entry']) and native['output_sha256']==record['sha256']
                    assert native['only_stackmap_attribute_bytes_and_lengths_changed']
                    audit['nativeAudit']=native; audit['byteIdentical']=native['input_sha256']==native['output_sha256']
                audits.append(audit)
    save(EV/'stage-audits.json',dict(compilerScopes=compiler_scopes,classes=audits,completeEmittedStageOccurrences=len(audits),distinctCandidateClassBytePayloads=len(selected_payloads),
         noOpPolicy='Every native class row retained, including Hit Color/Hurt Cam byte-identical synthetic-name stages in both successful hypotheses.',
         absentStages='No emitted output, inverse, name, prune or strict stage for failed hypothesis 01. No prune was run for hypothesis 02.'))
    save(EV/'source-compiler-bridges.json',dict(sources=sources,namespace=rec(OWN/'namespace.json'),namespaceBasis=rec(EV/'namespace-basis.json'),
         rawSourceSnapshots=4,compilerSourceVersions=len({r['compilerInput']['sha256'] for r in sources}),materialHypotheses=3))
    accepted=[]
    for row in final['results']:
        owner=row['entry'][:-6]; module=next(m for m,o in OWNERS.items() if o==owner)
        selected=next(r for r in SELECTED if r['owner']==owner)
        assert selected['closure']==[dict(entry=row['entry'],sha256=row['original_sha256'])]
        stages={a['stage']:a['output'] for a in audits if a['trial']=='03' and a['entry']==row['entry']}
        accepted.append(dict(module=module,entry=row['entry'],classification='adapted',source=rec(OWN/'sources-03'/(owner+'.java')),
             compilerSnapshot=rec(EV/'trial-03/source-snapshot'/(owner+'.java')),originalSha256=row['original_sha256'],
             compiledScope=rec(EV/'commands/trial-03-compile.result.json'),strictReport=rec(EV/'trial-03-pruned.strict-full.json'),
             strictResult=row,stages=stages,completeOriginalOwnedClosure=[row['entry']],completeUnit=True,
             mixedUnit=False,partialUnit=False,ordinaryGain=False,adaptedGain=True))
    save(EV/'accepted-new-identities.json',dict(schema='hud-modules-v8-accepted-v1',newOrdinary=0,newAdapted=4,newDistinctClasses=4,newCompleteSourceUnits=4,
         completeUnits=4,mixedUnits=0,partialUnits=0,individualOnlyMatches=0,duplicates=0,accepted=accepted,
         classificationBasis='Reversible compiler namespace inverse, reviewed synthetic method-name mapping, candidate-only frame-liveness pruning; all four are adapted units even the two no-op name stages.'))
    save(EV/'selected-failures.json',dict(finalFailures=[],retainedCompilerScopes=compiler_scopes,strictStages=report_stages,
         initialCompilerFailure='Hurt Cam ambiguous varargs overloads; missing genuine native-version ABI in Momentum overload lookup. Zero emitted classes.',
         trial02='Successful complete compiler scope, four MISMATCH results and zero UNRESOLVED results at every actual raw/inverse/named stage. No gain counted from it.',
         wrapperFailures=[rec(p) for p in sorted(EV.glob('setup-failure-*.json'))],unsupportedOriginalAttributesIgnored=False))
    save(EV/'summary.json',dict(newOrdinary=0,newAdapted=4,newClasses=4,newCompleteUnits=4,mixed=0,partial=0,individualOnly=0,
         frozenBaseline=dict(ordinary=251,adapted=198,union=449),scopeOnlyArithmetic=dict(ordinary=251,adapted=202,union=453),
         nativeInvocations=len(commands),nativeKinds=counts,compilerScopes=compiler_scopes,strictStages=report_stages,
         retainedClassStageOccurrences=len(audits),distinctCandidatePayloads=len(selected_payloads),
         actualMachineUtc=now(),actualMachineLocal=datetime.datetime.now().astimezone().isoformat(),taskDate='2026-11-30',
         noBackgroundMutations=True,optionalSubsetUsed=False))
    print('Summary native invocations',len(commands),'accepted adapted classes/units',len(accepted),flush=True)

def report():
    summary=load(EV/'summary.json'); accepted=load(EV/'accepted-new-identities.json')['accepted']; stages=summary['strictStages']
    archive=load(EV/'build-archive-index.json'); prune=load(EV/'trial-03-prune.audit.json')
    rows='\n'.join('| '+r['module']+' | `'+r['entry']+'` |' for r in accepted)
    hashes='\n'.join('| '+r['module']+' | `'+r['originalSha256']+'` | `'+r['strictResult']['recompiled_sha256']+'` |' for r in accepted)
    stage_table='\n'.join(f"| {r['trial']} / {r['stage']} | {r['selected']} | {r['matched']} | {r['mismatched']} | {r['unresolved']} |" for r in stages)
    frame_table='\n'.join('| '+next(m for m,o in OWNERS.items() if o+'.class'==r['entry'])+f" | {r['changed_frames']} | {r['pruned_slots']} |" for r in prune['classes'])
    text=f'''# HUD modules v8 — original agent 5/15

Task date **2026-11-30**, frozen seventh-cycle HEAD `f6236bd3d781cfab851946397d3eccfc41320677`. Result: **0 new ordinary / 4 new adapted identities, four complete implementation source units**. Final unchanged strict oracle: **4 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing**. All four original owned closures consist solely of the owning class; there are no omitted nested, anonymous or synthetic class files. Six synthetic lambda methods are retained inside their owning classes. **Mixed units 0; partial units 0; individual-only matches 0; duplicate gains 0.**

| Feature implementation | Exact accepted entry |
| --- | --- |
{rows}

| Feature | Original class SHA-256 | Accepted adapted class SHA-256 |
| --- | --- | --- |
{hashes}

## Selection, scope and frozen accounting

`evidence/discovery.json` records eleven genuinely unaccepted feature-owner candidates, every original owned closure and its hashes, the exact frozen index, and all 92 separately excluded historical Apollo holders. Four one-class implementation closures were selected. `selection.json` checks their disjointness from all **251 ordinary + 198 adapted = 449** frozen identities and all holders. Accepted FPS/Coordinates/Combo/Playtime, known Clock unsupported annotations and CPS/Day Counter bridge cases were excluded; saved failures were read without replay. The unchanged original javap output for these four new owners has no type-annotation attribute headings. The seven other reconnaissance candidates were not compiled and have no new oracle disposition.

Hurt Cam includes its three feature settings, registration, details, public accessors and intensity calculation. Hit Color includes its armor-event callback, color derivation and override methods, settings and registration. Momentum includes its scalar velocity calculations, averaging state, settings and string callback. Reach Display includes its formatting, hit/distance state and callback bodies, settings and highlighting predicate. Shared setting/event/input/resource/math implementations and Momentum's sibling rounding enum are genuine binary boundaries, never edited or counted as recovered sources. The task's editor/layout, event, generic lifecycle/settings, input, resources and math owners remain separate.

Adding only this exclusive delta would give **251 ordinary / 202 adapted / 453 main-JAR union**. That arithmetic excludes concurrent cycle-eight work and is not a cumulative checkpoint. No ordinary manifest or fabricated coordinator report is created.

## All actual target compiler hypotheses

| Hypothesis | Full source scope | Compiler exit | Emitted classes | Disposition |
| --- | --- | ---: | ---: | --- |
| 01 | All four selected owners | 1 | 0 | Hurt Cam's ambiguous varargs overloads and missing native-version declaration during Momentum overload lookup. Full diagnostics, sources and explicit empty output inventory retained. |
| 02 | Same four owners, three exact Hurt Cam array repairs and genuine native-version ABI view | 0 | 4 | Successful full compiler scope; all four remain MISMATCH through raw, inverse and named comparisons. Not counted as accepted. |
| 03 | Same four owners, explicit branch stores/local ordering/cast assignment repairs | 0 | 4 | Successful full compiler scope; complete four-class adapted chain passes the unchanged strict oracle. |

**All three permitted material compiler hypotheses were used. Optional registered passing-subset slot unused.** Reach Display's source is unchanged in hypothesis 03 and is independently recompiled inside that full scope; its repeated byte-identical payload is explicit in the source/stage bindings and counted only once as a new identity. No MATCH comes from a failed compiler scope. Each accepted unit is complete; there is no mixed or partial unit promoted by filtering.

| Trial / full emitted stage | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: |
{stage_table}

Every full strict report is retained unchanged as `evidence/trial-*.strict-full.json`, including all selected differences/errors/limits and original-only arrays. The independent full parser-fact exports are also retained. There is no inverse/name/strict stage for hypothesis 01's empty output, and no pruning stage for hypothesis 02. Earlier failures are not overwritten by the passing endpoint.

## Source and native adaptation chain

`source-inputs/` preserves exact raw upstream source bytes. `sources-01/`, `sources-02/`, `sources-03/` and immutable per-invocation source snapshots preserve every attempted representation. `initial-source-repairs.json`, `second-hypothesis-source-repairs.json`, `third-hypothesis-source-repairs.json` and `source-compiler-bridges.json` bind source hashes, full diffs, compiler-input hashes and original bytecode witnesses.

Nine exact dependency owners that mask descendant source packages receive reversible compiler-only aliases through the unchanged `CompilationNamespaceView`. `namespace-basis.json` supplies actual owner/descendant witnesses, and `namespace.json` pins original owner hashes. Target definition names and packages remain original. The established NativeBase public synthetic `RRHOIIORCCIIIOHRICCCOIRCCORIII` bridge is made visible only inside the compiler lookup view; no candidate receives that dependency visibility change. CFR `Parent` placeholders are omitted for genuine target typing. Hurt Cam's three explicit one-element setting arrays follow the retained original invocations exactly. The final source hypothesis expresses original-witnessed separate conditional stores, puts Momentum's player/X/Y/Z locals in their observed order, and separates Hit Color's cast assignment from its predicate. These are source rewrites compiled by javac, never instruction/frame grafts.

The unchanged synthetic-name restorer applies six exact mappings. Momentum and Reach Display each have two settings lambdas with the same descriptor; descriptor alone is explicitly insufficient. `names_bound.py` verifies the actual reviewed pairing using synthetic descriptor/access plus a nonempty exact field-reference set unique among same-shape methods, with complete original/candidate facts retained. The native transformer receives candidate bytes and the pinned typed-name spec only. Both successful hypotheses retain all four per-class inverse/name audits. **Hit Color and Hurt Cam are byte-identical no-ops at each name stage**, preserved and reported rather than omitted.

The unchanged candidate-only `PruneDeadFrameLocals` runs once, on all four hypothesis-03 named classes, with `--encoding compact` / `uniform-compact-v1`. It changes **{sum(r['changed_frames'] for r in prune['classes'])} frames / {sum(r['pruned_slots'] for r in prune['classes'])} local slots**:

| Feature | Changed frames | Pruned local slots |
| --- | ---: | ---: |
{frame_table}

Its native non-StackMap byte guard and idempotence gates pass. `trial-03-prune-preservation.facts.json` independently confirms that only StackMapTable facts differ between complete named/pruned candidate scopes. The separate final original comparison then passes all four. No CP workaround, original frame/code graft, metadata removal, original selected implementation replacement, compute-frames/maxs, new transformer, class loading or target execution occurs.

## Actual local toolchain and exact suppliers

Target compiler: installed Temurin **javac 17.0.19**, `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -XDdeduplicateLambdas=false`, explicit four-source lists and an empty sourcepath. Offline tools run on installed Temurin **Java 21.0.11**; helper sources compile once using JDK 17. `evidence/commands/` stores each actual executable, expanded argument array (no argfiles), driver revision, input hashes, start/finish UTC, numeric exit, raw stdout and raw stderr. There are **{summary['nativeInvocations']} native invocations**: 3 target compilers, 1 helper compiler, 7 strict comparisons, 8 parser-fact operations (including preservation), 3 disassemblies, 2 version queries, 1 dependency namespace view, 2 candidate namespace inverses, 2 synthetic-name operations and 1 frame pruner.

The carried genuine fastutil declaration view is checked byte-for-byte against all **100 exact donor entries** and its sealed v7 audit. The new JOML view contains **one unchanged `org/joml/Math.class`** entry from the already local JOML 1.10.5 archive. The newly located missing native-version owner and its two nested declarations are **three unchanged exact entries** from the already local `genesis-0.1.0-SNAPSHOT-all.jar`; Gson remains an existing original-view boundary. Every donor archive/class SHA, declared owner, closure edge, duplicate/case/MR/path/ownership/collision guard and checked readback is retained in the dependency audits. No whole external donor JAR is appended. Seven new malformed-parser/archive rejection controls pass; their invalid payload archives are preserved inside the build proof and were never target compiler suppliers. No downloads, generated declarations or stubs are used.

## Retained setup/development failures and timing

`setup-failure-01.json` records the Windows Store Python alias failure, exit 1. The actual installed interpreter path used thereafter is `C:/Users/PC/AppData/Local/Python/pythoncore-3.14-64/python.exe`. `discovery-shell-failure.json` records one additional read-only PowerShell environment-discovery command with exit 1 because some searched directories were absent. That receipt is a historical checkpoint transcription: the exact command, full output and execution timestamps are unavailable in the resumed context and are not fabricated. `setup-failure-02` preserves the localized javap UTF-8 decode failure, exit 1, before native setup work. The already-saved raw localized output is inspected losslessly as Latin-1 for ASCII headings; javap was not repeated. `setup-failure-03` preserves the too-broad archive case guard, exit 1, before native setup work; the correction checks class ownership ambiguity and leaves unrelated case-distinct resources untouched. `setup-failure-04` preserves the donor closure guard rejecting an out-of-namespace Gson traversal before any dependency/source output; the corrected builder resolves genuine existing original-view declarations and never selects donor duplicates. Earlier script revisions, transcribed tracebacks and actual partial artifacts remain. None of these failures invokes a target compiler.

The supplied task date is November 30, 2026. Process timestamps preserve the machine's actual UTC clock, which can have the preceding UTC calendar date; no date or retrospective timing is fabricated. `protected-before.json` pins the original/oracle/frozen index/checkpoint before substantive work. The coordination README was necessarily fully read first and is explicitly qualified as after-first-read. Every further consumed sealed input, genuine donor and JDK input is pinned before content use; `protected-hashes.json` retains all consistent observations, unique resolved Windows paths, actual before/after pairs and unchanged status. The Python executable was first measured after its initial use and is **separately after-only environment evidence**. Compiled helper binaries are likewise preserved/current-pinned after the operations, not falsely claimed to have individual before-use hashes; they bind to the single successful helper compilation, pinned source/JDK/dependencies and retained exact output archive.

## Durable seal and limits

`complete-build-proof.zip` preserves all **{archive['fileCount']} build files** as **{archive['uniqueStoredObjects']} deduplicated content-addressed objects**, including the full lookup view, exhaustive namespace audits, all emitted target classes, every helper class, guard archives and transformation metadata. `build-archive-index.json` maps every original ephemeral path to `objects/<sha256>` and verifies the full readback. `stage-audits.json` binds all **{summary['retainedClassStageOccurrences']} emitted target-stage occurrences / {summary['distinctCandidatePayloads']} distinct candidate byte payloads**, including all no-ops and failures. Empty hypothesis-01 output is explicitly retained. Ignored build paths are ephemeral; no ignored byte or log is sole durable evidence. Byte-identical build files share one archive object; required source and audit snapshots remain separately retained.

`accepted-new-identities.json` binds every accepted source/compiler/stage/class/original/strict identity and full owned closure. `selected-failures.json`, `invocations.json`, `source-compiler-bridges.json` and `summary.json` retain accounting and qualifications. `inventory.json` is the final write and hashes every durable owned artifact plus the matching NEW Fabric document, excluding only itself. Its SHA-256 is returned separately to avoid circular self-reference. All writes stay in this new candidate tree, that new document and uniquely scope-prefixed ignored build directory. **No Git command, delegation, shared/prior/other-active-scope edit, download, browser/client/target launch or background mutation occurs. No writes after seal.**

A MATCH means only unchanged `resolved-class-structure-v1` structural equality. It proves neither original source identity nor plain-javac equality, full JVM verification, dependency/runtime closure, feature behavior, event delivery, persistence, networking/native behavior, pixels, a complete HUD subsystem or whole-client equivalence.
'''
    assert not DOC.exists()
    write(OWN/'RESULT.md',text); write(DOC,text)
    print('Wrote matching RESULT and Fabric document',flush=True)

def seal():
    assert (OWN/'RESULT.md').read_bytes()==DOC.read_bytes()
    assert not (OWN/'inventory.json').exists()
    before=load(EV/'protected-before.json')['observations']+load(EV/'consumed-before.json')
    grouped={}
    for observation in before:
        resolved=pathlib.Path(observation['resolvedPath']).resolve(strict=True)
        key=os.path.normcase(str(resolved)).replace('\\','/').casefold()
        row=grouped.setdefault(key,dict(path=rel(resolved),resolvedPath=str(resolved),observations=[],expectedSha256=observation['sha256']))
        assert row['expectedSha256']==observation['sha256'], 'Conflicting expected aliases'
        row['observations'].append(observation)
    pairs=[]
    for key,row in sorted(grouped.items()):
        start=now(); measured=sha(row['resolvedPath'])
        assert measured==row['expectedSha256'], 'Protected drift: '+row['path']
        pairs.append(dict(**row,after=dict(startedUtc=start,finishedUtc=now(),sha256=measured),unchanged=True))
    environment=load(EV/'environment-after-initial-use.json')
    python_path=pathlib.Path(environment['executable']['path'])
    assert sha(python_path)==environment['executable']['sha256']
    index=load(EV/'build-archive-index.json')
    assert sha(ARCHIVE)==index['archive']['sha256']
    assert {rel(p) for p in files(BUILD)}=={r['path'] for r in index['files']}
    for row in index['files']: assert sha(ROOT/row['path'])==row['sha256']
    helper_paths=sorted((BUILD/'tools').rglob('*.class'))
    after_only=[dict(path=rel(python_path),resolvedPath=str(python_path.resolve()),sha256=sha(python_path),observedUtc=now(),role='after-only-environment',
                    earlierAfterOnlyObservation=environment['executable'],qualification='Already executed before initial measurement; no genuine before-first-use pair claimed.')]
    after_only.extend(dict(**build_record(p,index),observedUtc=now(),role='after-only-compiled-helper-output',qualification='Preserved exact output of sole helper compile, measured after native operations; not individually before-use pinned.') for p in helper_paths)
    save(OWN/'protected-hashes.json',dict(schema='hud-modules-v8-protected-v1',taskDate='2026-11-30',
         observations=len(before),uniqueResolvedWindowsPaths=len(pairs),pairs=pairs,afterOnly=after_only,
         sourceTimingQualification='Coordination README first-read exception is explicit; exact consumed inputs/JDKs pinned before substantive use. Current compiled-helper/Python hashes cannot establish retrospective protection.',
         allPairedUnchanged=True,conflictingAliases=[],actualFinalUtc=now(),actualFinalLocal=datetime.datetime.now().astimezone().isoformat()))
    all_owned=files(OWN)+[DOC]
    assert not any(p.suffix=='.class' for p in files(OWN)), 'Loose durable class evidence'
    names=[rel(p).casefold() for p in all_owned]
    assert len(names)==len(set(names)), 'Conflicting owned path aliases'
    save(EV/'terminal-validation.json',dict(protectedObservations=len(before),protectedUniquePaths=len(pairs),protectedAllUnchanged=True,
         acceptedClasses=4,acceptedCompleteUnits=4,newOrdinary=0,newAdapted=4,mixedUnits=0,partialUnits=0,
         strictEndpoint=rec(EV/'trial-03-pruned.strict-full.json'),allBuildFilesPreserved=True,buildArchive=rec(ARCHIVE),
         resultMatchesFabricDocument=True,backgroundMutations=False,targetLoadingOrExecution=False,gitCommands=0,delegations=0,
         inventoryIsNextAndFinalWrite=True,actualUtc=now()))
    all_owned=files(OWN)+[DOC]
    rows=[dict(**rec(p),classification='durable-owned-artifact' if p.is_relative_to(OWN) else 'durable-matching-document') for p in sorted(all_owned)]
    inventory=dict(schema='hud-modules-v8-terminal-inventory-v1',scope=rel(OWN),taskDate='2026-11-30',
         excludedOnly=rel(OWN/'inventory.json'),files=rows,durableArtifactCount=len(rows),
         ephemeralBuildPreservationIndex=rec(EV/'build-archive-index.json'),ephemeralClassification='Every scope-prefixed ignored build file is exactly archived; not a separate durable artifact.',
         newDistinctClasses=4,newCompleteSourceUnits=4,newOrdinary=0,newAdapted=4,noBackgroundMutations=True,terminalUtc=now())
    save(OWN/'inventory.json',inventory)
    print(json.dumps(dict(inventory=rel(OWN/'inventory.json'),sha256=sha(OWN/'inventory.json'),artifacts=len(rows),
                          protectedUniquePaths=len(pairs),newOrdinary=0,newAdapted=4,newClasses=4,newCompleteUnits=4,noBackgroundMutations=True),indent=2),flush=True)

if __name__=='__main__':
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed; no replay')
    if sys.argv[1]=='preserve': preserved()
    elif sys.argv[1]=='summarize': summarize()
    elif sys.argv[1]=='report': report()
    elif sys.argv[1]=='seal': seal()
    else: raise ValueError(sys.argv[1])
