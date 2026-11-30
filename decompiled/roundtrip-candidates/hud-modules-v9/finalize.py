"""Terminal evidence assembly only: never compiles, transforms, or executes targets."""
import sys
sys.dont_write_bytecode = True
from pathlib import Path
import collections, datetime, difflib, hashlib, json, shutil, zipfile

ROOT=Path(__file__).resolve().parents[3]
OWN=Path(__file__).resolve().parent
EV=OWN/'evidence'
BUILD=ROOT/'fabric-mod/build/hud-modules-v9'
DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v9.md'
ORIGINAL='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'

def now():return datetime.datetime.now(datetime.timezone.utc).isoformat()
def digest(b):return hashlib.sha256(b).hexdigest()
def rel(p):
    p=Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def info(p):
    p=Path(p)
    with p.open('rb') as f:h=hashlib.file_digest(f,'sha256').hexdigest()
    return dict(path=rel(p),sha256=h,bytes=p.stat().st_size)
def load(p):return json.loads(Path(p).read_text(encoding='utf-8-sig'))
def save(p,v):
    p=Path(p);assert not p.exists(),str(p)
    p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(v,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')
def files(p):return sorted(q for q in Path(p).rglob('*') if q.is_file())
def classfiles(p):return [q for q in files(p) if q.suffix=='.class']
def late_pin(p,role,qualification):
    p=Path(p).resolve(strict=True);r=info(p)
    row=dict(observedUtc=now(),suppliedPath=str(p),resolvedPath=str(p),sha256=r['sha256'],length=r['bytes'],
        role=role,timingCategory='late-first-read-pin' if qualification else 'before-content-use',qualification=qualification)
    with (EV/'pins.jsonl').open('a',encoding='utf-8') as f:f.write(json.dumps(row,ensure_ascii=False)+'\n')
    return row

def checked_archive(output,items):
    """Archive every supplied file and independently read every expanded entry back."""
    output.parent.mkdir(parents=True,exist_ok=True)
    assert not output.exists()
    rows=[]
    with zipfile.ZipFile(output,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=6) as z:
        for entry,p in items:
            assert not p.is_symlink() and '..' not in entry.split('/') and '\\' not in entry
            data=p.read_bytes();z.writestr(entry,data)
            rows.append(dict(entry=entry,expandedSha256=digest(data),expandedBytes=len(data),sourcePath=rel(p)))
    with zipfile.ZipFile(output) as z:
        assert len(z.namelist())==len(set(z.namelist()))==len(rows)
        assert {r['entry'] for r in rows}==set(z.namelist())
        for row in rows:
            data=z.read(row['entry'])
            assert digest(data)==row['expandedSha256'] and len(data)==row['expandedBytes']
            row['compressedBytes']=z.getinfo(row['entry']).compress_size
    return dict(archive=info(output),entries=rows,expandedReadbackVerified=True)

def audit_links(label):
    trial=BUILD/('trial-'+label)
    inverse=[json.loads(line) for line in (trial/'inverse/audit.jsonl').read_text().splitlines()]
    names=load(EV/('trial-'+label+'-names.audit.json'))
    prune=load(EV/('trial-'+label+'-prune.audit.json'))
    named={r['entry']:r for r in names['classes']};pruned={r['entry']:r for r in prune['classes']}
    assert len(named)==len(pruned)==len(inverse)
    stages={s:load(EV/('trial-'+label+'-'+s+'.strict-full.json')) for s in ['raw','inverse','named','pruned']}
    rows=[]
    for inv in inverse:
        entry=inv['outputEntry'];na=named[entry];pr=pruned[entry]
        raw=info(trial/'raw'/inv['inputEntry']);invfile=info(trial/'inverse/classes'/entry)
        nafile=info(trial/'named'/entry);prfile=info(trial/'pruned'/entry)
        assert raw['sha256']==inv['inputSha256'] and invfile['sha256']==inv['outputSha256']==na['inputSha256']
        assert nafile['sha256']==na['outputSha256']==pr['input_sha256'] and prfile['sha256']==pr['output_sha256']
        assert inv['inverseForwardCanonicalIdentity'] and not inv['flagChanges'] and na['candidateInverseSerializationEqual']
        results={}
        for stage,report in stages.items():
            e=inv['inputEntry'] if stage=='raw' else entry
            found=[r for r in report['results'] if r['entry']==e];assert len(found)==1
            results[stage]=found[0]
        rows.append(dict(entry=entry,rawCompilerEntry=inv['inputEntry'],raw=raw,inverse=invfile,named=nafile,pruned=prfile,
            nativeInverseAudit=inv,nativeNamesAudit=na,nativePruneAudit=pr,strictResults=results,
            frameStageNoop=pr['input_sha256']==pr['output_sha256']))
    save(EV/('trial-'+label+'-ordered-stage-links.json'),dict(classes=rows,allNativeAuditsIncluded=True,
        stages=['untouched successful javac','typed namespace inverse','explicit synthetic method names','candidate-only dead frame locals'],
        noOriginalImplementationOrFramesGrafted=True))
    return rows

def protect():
    observations=[json.loads(l) for l in (EV/'pins.jsonl').read_text().splitlines()]
    groups=collections.defaultdict(list)
    for r in observations:groups[str(Path(r['resolvedPath']).resolve()).casefold()].append(r)
    unique=[];changed=[];missing=[]
    for _,rows in sorted(groups.items()):
        p=Path(rows[0]['resolvedPath']).resolve()
        owned=p.is_relative_to(OWN) or p.is_relative_to(BUILD)
        if owned:continue
        old={r['sha256'] for r in rows}
        assert len(old)==1,'conflicting recorded aliases: '+str(p)
        if not p.exists():
            missing.append(str(p));continue
        current=info(p)
        if current['sha256'] not in old:
            changed.append(dict(current,recordedSha256=next(iter(old)),observedUtc=now(),
                attribution='Unknown; this agent did not write this path.'))
        unique.append(dict(resolvedPath=str(p),suppliedPaths=sorted({r['suppliedPath'] for r in rows}),
            observationCount=len(rows),firstObservedUtc=rows[0]['observedUtc'],
            recordedTimingCategories=sorted({r['timingCategory'] for r in rows}),
            sha256=current['sha256'],bytes=current['bytes'],unchangedSinceFirstDurableObservation=current['sha256'] in old))
    assert next(r for r in unique if Path(r['resolvedPath'])==ROOT/'lunar-original.jar')['sha256']==ORIGINAL
    assert next(r for r in unique if Path(r['resolvedPath'])==ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')['sha256']==ORACLE
    report=dict(schema='hud-modules-v9-protected-observations-v1',checkedUtc=now(),
        inputObservationCount=len(observations),uniqueResolvedInputPaths=len(groups),
        protectedUniqueResolvedPaths=len(unique),protectedObservationCount=sum(r['observationCount'] for r in unique),
        changedProtectedFiles=changed,unavailablePreviouslyObservedPaths=missing,conflictingResolvedAliasGroups=[],files=unique,
        scope='Only consumed protected inputs and explicitly pinned coordination files; this is not a repository-wide or active-peer scan.',
        timingQualification='Current hashes prove equality only to recorded observations. They do not establish unrecorded earlier timing. First shell previews, durable reobservations, per-invocation pins and late pins are not conflated.',
        knownLateFirstReads=['coordination README/reservations and .gitignore before durable bootstrap',
            'sealed v8 work.py/dependencies.py/namespace.json read as pipeline references before final late pin',
            'selected raw source previews and sealed native-version audit preview preceded durable setup pins'],
        noGitOperations=True,noPeerActiveTreesScanned=True,noSharedFilesWritten=True,
        previousTerminalAttempt='The first terminal scan stopped on .gitignore drift before saving this report. Its exception and version are retained separately. This is a new endpoint observation, not a reconstruction of missing prior scan rows.',
        driftQualification='Ignore-rule drift does not alter the explicit javac inputs or unchanged oracle. It remains a protection exception for coordinator review; no root file is repaired or attributed to another actor.')
    save(OWN/'protected-hashes.json',report)
    assert not missing and all(r['path']=='.gitignore' for r in changed), 'Critical protected input drift'
    return report

def main():
    assert not (OWN/'inventory.json').exists() and not (OWN/'result.json').exists() and not DOC.exists()
    # These are honest late observations; never backdate them as initial pins.
    for name in ['work.py','dependencies.py','namespace.json']:
        late_pin(ROOT/'decompiled/roundtrip-candidates/hud-modules-v8'/name,
            'sealed v8 pipeline reference: late durable observation',
            'Read in earlier shell/read-tool previews; an earlier durable SHA observation is unavailable in this scope.')
    for row in load(EV/'selection-active.json')['selected']:
        late_pin(Path(row['source']),'selected raw source endpoint and first-read timing correction',
            'Source preview preceded setup pin; setup/invocation pins precede repair/compiler use, not the first reconnaissance read.')
    late_pin(ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','terminal reservation recheck','')
    reservations=load(ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json')
    active=load(EV/'selection-active.json')['selected']
    reserved={r['entry'] if isinstance(r,dict) else r for r in reservations['reserved_entries']}
    for row in active:
        assert row['owner'] not in reservations['reserved_owners']
        assert not {r['entry'] for r in row['originalClosure']}.intersection(reserved)
    save(EV/'terminal-reservation-check.json',dict(input=info(ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'),
        allSelectedOwnersDisjoint=True,allSelectedNestedClosuresDisjoint=True,confirmedBaseline=reservations['confirmed'],
        confirmation='No local result is added to the coordinator-confirmed baseline by this handoff.'))

    # Inverse and native audit files are durable individually as well as in the build archive.
    for label in ['03','04-final']:
        target=EV/'native-stages'/('trial-'+label);target.mkdir(parents=True)
        for name in ['audit.jsonl','summary.json','artifacts.json']:
            shutil.copyfile(BUILD/('trial-'+label)/'inverse'/name,target/('inverse-'+name))
    links={label:audit_links(label) for label in ['03','04-final']}
    final=load(EV/'trial-04-final-pruned.strict-full.json')
    assert final['policy']=='resolved-class-structure-v1' and final['original_jar_sha256']==ORIGINAL
    assert final['selected']==final['matched']==2 and final['selected_scope_matches']
    assert not final['mismatched'] and not final['unresolved'] and not final['original_missing']
    assert all(not r['allDifferences'] for r in load(EV/'trial-04-final-pruned.facts.json')['results'])
    assert all(not r['allDifferences'] for r in load(EV/'trial-04-final-prune-preservation.facts.json')['results'])
    assert all(r['frameStageNoop'] for r in links['04-final'])
    winner=next(r for r in active if r['module']=='2d-items')
    expected={r['entry'] for r in winner['originalClosure']}
    assert expected=={r['entry'] for r in final['results']}
    for label in ['03','04-final']:
        assert load(EV/('commands/trial-'+label+'-compile.json'))['exitCode']==0
    raw3={p.relative_to(BUILD/'trial-03/raw').as_posix():p for p in classfiles(BUILD/'trial-03/raw')}
    raw4=classfiles(BUILD/'trial-04-final/raw')
    assert all(p.read_bytes()==raw3[p.relative_to(BUILD/'trial-04-final/raw').as_posix()].read_bytes() for p in raw4)

    source=OWN/'sources-03'/(winner['owner']+'.java')
    dest=OWN/'accepted-source'/(winner['owner']+'.java');dest.parent.mkdir(parents=True)
    shutil.copyfile(source,dest)
    assert dest.read_bytes()==source.read_bytes()
    accepted_archive=checked_archive(OWN/'accepted/classes.jar',[(p.relative_to(BUILD/'trial-04-final/pruned').as_posix(),p) for p in classfiles(BUILD/'trial-04-final/pruned')])
    save(EV/'accepted-class-archive.json',accepted_archive)
    bridges=[]
    for row in active:
        original=OWN/'source-inputs'/(row['owner']+'.java');compiler=OWN/'sources-03'/(row['owner']+'.java')
        bridges.append(dict(module=row['module'],upstream=info(Path(row['source'])),sourceSnapshot=info(original),compilerInput=info(compiler),
            diff=''.join(difflib.unified_diff(original.read_text(encoding='utf-8-sig').splitlines(True),compiler.read_text(encoding='utf-8-sig').splitlines(True),fromfile='exact-upstream-snapshot',tofile='actual-final-compiler-input')),
            repairedSourceVersions=[info(OWN/('sources-'+n)/(row['owner']+'.java')) for n in ['01','02','03']],
            namespaceConfig=info(OWN/'candidate-namespace-02.json'),dependencyNamespaceConfig=info(OWN/'dependency-namespace-02.json'),
            sourcePatchEvidence=[rel(EV/('source-repairs-'+n+'.json')) for n in ['01','02','03']],
            sourceNestedName='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',compilerNestedName='RenderMode' if row['module']=='2d-items' else 'BossDisplay',
            methodIdentifierBridge=info(OWN/'method-names-04-final.tsv') if row['module']=='2d-items' else info(OWN/'method-names-03.tsv'),
            ordinaryCompilerOutputClaim=False))
    save(EV/'source-compiler-bridges.json',dict(units=bridges,allVersionsRetained=True,
        qualification='Source repairs are evidence-backed hypotheses; structural matches do not establish original text. Typed inverse and synthetic method mapping change candidate bytes, so all admitted classes are adapted.'))

    admissions=[]
    original_rows={r['entry']:r for r in winner['originalClosure']}
    for r in final['results']:
        assert original_rows[r['entry']]['sha256']==r['original_sha256']
        admissions.append(dict(entry=r['entry'],owner=r['entry'][:-6],module='2d-items',classification='adapted',
            originalSha256=r['original_sha256'],candidateSha256=r['recompiled_sha256'],
            candidateArchive=rel(OWN/'accepted/classes.jar'),archiveEntry=r['entry'],
            successfulCompilerReceipt=rel(EV/'commands/trial-04-final-compile.json'),
            strictReport=rel(EV/'trial-04-final-pruned.strict-full.json'),sourceUnit=info(dest),completeOriginalClosure=sorted(expected),
            fullSourceUnitAdmitted=True,coordinatorReviewPending=True))
    boss=next(r for r in active if r['module']=='bossbar')
    boss_results=[r for r in load(EV/'trial-03-pruned.strict-full.json')['results'] if r['entry'] in {q['entry'] for q in boss['originalClosure']}]
    assert sorted(r['status'] for r in boss_results)==['MATCH','MISMATCH']
    boss_facts=next(r for r in load(EV/'trial-03-pruned.facts.json')['results'] if r['allDifferences'])
    save(EV/'bossbar-full-closure-rejection.json',dict(module=boss,results=boss_results,acceptedClasses=[],
        allResidualFacts=boss_facts,unmappedNames=load(EV/'trial-03-method-name-basis.json')['unmappedAmbiguities'],
        reason='One nested class fails: original obfuscated synthetic outer-instance field differs from this$0, two non-unique synthetic Integer-lambda descriptors remain unmapped, and residual instruction/frame differences are preserved. No metadata, field, flag, code or frame graft repairs attempted.',
        originalDisassembly=info(EV/'commands/05-original-bossbar-and-native-javap.stdout.txt'),
        noPromotionOfOuterMatch=True))
    save(OWN/'accepted-classes.json',dict(schema='hud-modules-v9-admission-v1',policy='resolved-class-structure-v1',
        accepted=admissions,counts=dict(ordinary=0,adapted=2,classes=2,sourceUnits=1,completeFeatureModules=1),
        rejectedSourceUnits=[dict(module='bossbar',admittedClasses=0,reason='Complete nested closure fails'),
            dict(module='audio-subtitles',admittedClasses=0,reason='Preflight exclusion before compiler use: unsupported original type annotations')],
        admissionScope='Local evidence admission only; coordinator independently reviews before any baseline change.'))

    receipts=[]
    for path in sorted((EV/'commands').glob('*.json')):
        r=load(path);assert r['childExitKnown'] and isinstance(r['exitCode'],int)
        stdout=path.with_suffix('.stdout.txt');stderr=path.with_suffix('.stderr.txt')
        assert info(stdout)['sha256']==r['stdoutSha256'] and info(stderr)['sha256']==r['stderrSha256']
        assert (EV/'driver-revisions'/(r['driverSha256']+'.py')).is_file()
        category=('optional-subset-compiler' if r['label']=='trial-04-final-compile' else
            'material-target-compiler' if r['label'] in ['trial-01-compile','trial-02-compile','trial-03-compile'] else
            'helper-compiler' if r['label']=='03-tools-compile' else
            'strict-oracle' if r['label'].endswith('-strict') else
            'facts-export' if r['label'].endswith('-facts') or r['label'].endswith('-preservation') else
            'namespace-view' if r['label'] in ['06-dependency-namespace-view','07-dependency-namespace-view-02'] else
            'namespace-inverse' if r['label'].endswith('-inverse') else
            'synthetic-names' if r['label'].endswith('-names') else
            'frame-prune' if r['label'].endswith('-prune') else
            'javap-disassembly' if 'javap' in r['label'] else 'tool-version')
        receipts.append(dict(label=r['label'],category=category,exitCode=r['exitCode'],elapsedSeconds=r['elapsedSeconds'],
            command=info(path),stdout=info(stdout),stderr=info(stderr),actualArgv=r['argv'],expandedArgfiles=r['expandedArgfiles'],driverSha256=r['driverSha256']))
    counts=dict(collections.Counter(r['category'] for r in receipts))
    assert len(receipts)==35 and counts['material-target-compiler']==3 and counts['optional-subset-compiler']==1 and counts['strict-oracle']==8
    save(EV/'native-invocation-index.json',dict(recordedNativeChildInvocations=len(receipts),counts=counts,
        nonzeroNativeExits=[dict(label=r['label'],exitCode=r['exitCode']) for r in receipts if r['exitCode']],
        commands=receipts,completedCallsReplayed=False,
        roleCorrection='The shared trial helper retained its generic material-target role string in trial-04-final-compile.json. The label, preregistration and hypothesis identify the one optional subset. Three material hypotheses plus one optional subset were actually run.',
        wrapperAccounting='These 35 are recorded Java/javac/javap child invocations, not a fabricated count of all interactive PowerShell/Python read and orchestration wrappers. Tool-call wrappers are retained in conversation history; known failures are separately preserved.'))
    save(EV/'orchestration-failures.json',dict(failures=[
        dict(label='setup-powershell-01',exitCode=1,source=rel(EV/'setup-failures.json')),
        dict(label='trial-03-raw-facts',nativeExitCode=1,driverWrapperExitCode=1,source=rel(EV/'trial-03-raw-facts-failure.json'))],
        noFailuresDiscardedFromEvidence=True,
        expectedNonzeroResults='Two target compiler failures and six strict mismatch results are retained separately in the native invocation index.'))

    # Preserve every ignored build file, including complete native namespace audit streams.
    build_files=files(BUILD)
    build_archive=checked_archive(OWN/'artifacts/build-snapshot.zip',[(p.relative_to(BUILD).as_posix(),p) for p in build_files])
    build_archive['emptyDirectories']=[p.relative_to(BUILD).as_posix() for p in sorted(BUILD.rglob('*')) if p.is_dir() and not any(p.iterdir())]
    build_archive['allBuildFilesIncluded']=True
    build_archive['looseBuildPayloadsExpendableAfterSeal']=True
    save(EV/'build-archive-inventory.json',build_archive)
    removed=[]
    cache=OWN/'__pycache__'
    if cache.exists():
        for p in sorted(cache.iterdir()):
            assert p.is_file() and p.name.startswith(('recover.','abi.')) and p.suffix=='.pyc'
            removed.append(info(p));p.unlink()
        cache.rmdir()
    save(EV/'owned-ephemeral-cleanup.json',dict(removedInterpreterCaches=removed,
        scope='Only this new assignment tree; no user or shared files removed. No loose class payload is relied on outside the checked archives.'))

    finish(protect())

def finish(protection):
    # Recovery enters here without replaying completed archives, joins, or checks.
    reservations=dict(confirmed=load(EV/'terminal-reservation-check.json')['confirmedBaseline'])
    admissions=load(OWN/'accepted-classes.json')['accepted']
    counts=load(EV/'native-invocation-index.json')['counts']
    stages=[]
    for label in ['03','04-final']:
        for stage in ['raw','inverse','named','pruned']:
            report=load(EV/('trial-'+label+'-'+stage+'.strict-full.json'))
            stages.append(dict(trial=label,stage=stage,report=info(EV/('trial-'+label+'-'+stage+'.strict-full.json')),
                **{k:report[k] for k in ['selected','matched','mismatched','unresolved','original_missing']}))
    result=dict(schema='hud-modules-v9-result-v1',assignment='5/15',taskDate='2026-11-30',createdUtc=now(),
        status='SEALED_COMPLETE_PASSING_SUBSET_WITH_PROTECTION_EXCEPTION',module='2d-items',counts=dict(newClasses=2,ordinary=0,adapted=2,sourceUnits=1,completeFeatureModules=1),
        baselineConfirmed=reservations['confirmed'],baselineChangeClaimed=False,coordinatorReviewPending=True,
        originalArchiveSha256=ORIGINAL,unchangedOracleSha256=ORACLE,policy='resolved-class-structure-v1',
        accepted=admissions,admissionLedger=info(OWN/'accepted-classes.json'),acceptedArchive=info(OWN/'accepted/classes.jar'),
        successfulMaterialScope=dict(modules=['2d-items','bossbar'],compilerExit=0,emittedClasses=4,finalObservedMatches=3,admittedFromMixedScope=0),
        independentSubset=dict(module='2d-items',compilerExit=0,emittedClasses=2,matches=2,mismatches=0,unresolved=0,originalMissing=0,rawBytesEqualCorrespondingTrial03Outputs=True,framePruneNoops=2),
        targetCompilerHypotheses=3,optionalPreregisteredSubsets=1,recordedNativeChildInvocations=35,nativeInvocationCounts=counts,
        stages=stages,ignoredBuildArchive=info(OWN/'artifacts/build-snapshot.zip'),protectedFiles=info(OWN/'protected-hashes.json'),
        protectedUniqueResolvedPaths=protection['protectedUniqueResolvedPaths'],changedProtectedFiles=len(protection['changedProtectedFiles']),
        protectionExceptions=protection['changedProtectedFiles'],
        limitations=['Bossbar is excluded in full despite the matching outer class; nested field/synthetic and instruction/frame differences remain.',
            'Audio Subtitles is excluded before compiler use because original RuntimeInvisibleTypeAnnotations are unsupported by the frozen oracle.',
            'Two failed target compiler hypotheses, one failed optional raw facts export and its wrapper, the setup parser failure, and every failed strict report are retained.',
            'Late durable observations are explicitly qualified; current hashes do not prove unrecorded earlier read timing.',
            '.gitignore changed between initial and terminal observations. This agent did not modify it; attribution is unknown. The first finalizer stopped with exit 1 and was resumed only at the unfinished protection/document/inventory phase.',
            'Exact-entry genuine local binary dependencies establish the listed static compilation boundary only; no runtime/dependency closure assertion.',
            'No original text/comments, whole-client build, JVM verification, execution, behavioral, native, rendering or pixel parity is established.',
            'The confirmed baseline is structural evidence only; no project completion/readiness percentage is asserted.'],
        noGit=True,noDelegation=True,noNetwork=True,noTargetExecution=True,noBackgroundWritesRemaining=True,
        terminalInventory='inventory.json (self-excluded only; includes matching Fabric document)',
        sealRule='All durable writes finish before inventory.json. Its terminal SHA is printed, never embedded into a hashed artifact.')
    save(OWN/'result.json',result)
    stage_lines='\n'.join('| '+r['trial']+' | '+r['stage']+' | '+' | '.join(str(r[k]) for k in ['selected','matched','mismatched','original_missing','unresolved'])+' |' for r in stages)
    prose=f'''# HUD modules v9 — assignment 5/15

Sealed local admission: **2 new adapted classes, 0 ordinary classes, 1 complete source unit / feature module: 2D Items**. The independent preregistered subset compiled successfully and both complete original owner/nested entries MATCH under the unchanged `resolved-class-structure-v1` oracle. Coordinator review is pending; this handoff does not change the confirmed baseline.

## Scope and compiler budget

The active material scope was 2D Items and Bossbar, four original classes in two complete source units, all disjoint from the pinned reservations. The first two material hypotheses failed with exit 1 and emitted zero classes. The third succeeded with four emissions. Its final observation was three MATCH rows and one MISMATCH, so no class was admitted directly from that mixed scope. One unchanged, preregistered 2D Items subset then compiled with exit 0 and emitted exactly its original two-class closure. Its raw class bytes equal the corresponding third-hypothesis outputs.

Exactly three material target compiler hypotheses and one optional subset were used. There are 35 recorded Java/javac/javap child invocations: {json.dumps(counts,sort_keys=True)}. Each has actual executable/argv, empty expanded-argfile list, numeric exit, stdout/stderr, actual UTC times, input observations and immutable driver revision. The optional subset receipt retains a generic helper role string; its distinct label, hypothesis and preregistration establish its actual category. Interactive read/orchestration wrappers are not misrepresented as part of the 35 child count.

## Full strict observations

| Trial | Stage | Selected | MATCH | MISMATCH | Original missing | UNRESOLVED |
|---|---|---:|---:|---:|---:|---:|
{stage_lines}

Original missing at raw stages is the explicitly recorded temporary nested-name namespace. The complete raw reports remain preserved. Final subset frame pruning was a native per-class byte-identical NOOP for both classes. The final named and pruned stages each MATCH both originals. Namespace inversion and four exact synthetic method-name restorations make both classes adapted, including the enum that needed only its typed namespace inverse.

## Sources and dependencies

Exact upstream snapshots, all three source hypotheses and actual compiler-input snapshots remain under this tree. `evidence/source-compiler-bridges.json` includes full upstream-to-compiler diffs and links to each patch witness. The genuine original enum name duplicates its enclosing source identifier; the compiler uses `RenderMode`, with explicit original/temporary mappings restored by the unchanged namespace tool. Dependency class/package collisions use separate reversible aliases. Exact original bootstrap/generic declarations justify typed lambda repair and explicit overload selection; original bytecode witnesses justify Bossbar branch stores and local lifetimes.

The target compiler is local Adoptium javac 17.0.19, release 17, no annotation processing, no implicit sources, no debug output and lambda deduplication disabled. Static tools use local JDK 21.0.11. Executables, `lib/modules`, `ct.sym`, release files, unchanged helper sources, ASM jars, exact ordered classpaths and per-invocation compiler sources are SHA-bound. Original selected implementations are absent from compiler dependency views. The only visibility adjustment is the real preexisting NativeBase synthetic bridge in the compiler dependency view; no candidate flags are patched.

Dependencies are genuine exact entries from local donors: the carried fastutil and native-version views are checked against original local suppliers, plus Lombok Generated, Commons Lang WordUtils declaration closure, and JOML Quaternionf declaration closure. Their container identities, selected entry bytes, owners, declaration facts, duplicate/case/multi-release/collision guards and readbacks are retained. Final classpaths have no duplicate selected owner and contain no selected original implementation. This is a static binary declaration boundary, not a runtime dependency closure claim.

## Exclusions and failures

Bossbar's outer class MATCH is excluded because its complete display closure fails. The nested class retains an obfuscated synthetic outer-instance field instead of javac's `this$0`, two ambiguous Integer-lambda name pairings remain unmapped, and the exact residual instruction/frame differences are preserved in full. No field, flag or metadata patch was introduced. Audio Subtitles was stopped before any compiler hypothesis because its original sample nested class contains unsupported `RuntimeInvisibleTypeAnnotations`; the oracle was not extended.

The setup PowerShell parser failure (exit 1), two compiler failures (exit 1), six expected nonzero strict mismatch results, and the optional raw facts-export failure (exit 1) are preserved. The raw facts exporter could not find temporary aliased original entries and threw NullPointerException, stopping its Python wrapper with exit 1. Recovery continued only with the pending inverse; no completed compiler, oracle, transform or failed export was replayed. The successful inverse-stage facts export supplies complete parser facts.

## Durable proof and protection

`accepted/classes.jar` holds only the two admitted canonical class entries. `artifacts/build-snapshot.zip` preserves every ignored build file, all helper classes, dependency namespace outputs, raw/inverse/named/pruned candidate bytes, original native audit streams and complete metadata; its inventory includes every expanded SHA/length and readback check. `evidence/trial-*-ordered-stage-links.json` binds every emitted class through all four stages, including native NOOP rows. Full strict reports and full parser fact differences are kept without truncation.

`protected-hashes.json` checks {protection['protectedUniqueResolvedPaths']} unique resolved protected inputs against recorded observations. **One protection exception is retained: `.gitignore` drifted from its recorded identity.** This agent did not write that path; attribution is unknown. The first finalizer stopped with exit 1 before saving the protection report. Its finalizer revision and exception are retained, and recovery resumes only the unfinished protection/document/inventory phase. The new endpoint check does not reconstruct missing old scan rows or replay completed compilation, transformation, archives or oracle work. All explicit source/compiler/oracle/dependency inputs remain unchanged; no conflicting aliases were found. Ignore-rule drift cannot change the explicitly enumerated static compiler inputs, but remains a coordinator-review qualification.

Observation counts and unique paths are separate. Mandatory coordination/ignore first reads, selected raw-source previews, the native-version audit preview, and sealed v8 reference-script late pins are explicitly qualified. Endpoint equality does not retroactively prove earlier pin timing. No active peer tree was scanned. Writes were confined to this new tree, the matching Fabric document and this scope's ignored build directory; no Git, delegation, downloads or target/native/render/client execution occurred.

The original archive SHA is `{ORIGINAL}`; unchanged oracle SHA is `{ORACLE}`. The confirmed baseline of 453 is structural evidence only. No original text/comments, whole-client build, JVM verification, runtime/behavior/native/render/pixel parity, or overall completion percentage is asserted.

All writes finish before terminal `inventory.json`, which lists every durable owned artifact plus the matching Fabric document and excludes only itself. The terminal digest is emitted in the handoff, avoiding a self-referential hash. There are no remaining background writes.
'''
    (OWN/'RESULT.md').write_text(prose,encoding='utf-8')
    DOC.parent.mkdir(parents=True,exist_ok=True)
    DOC.write_text(prose+'\nCandidate evidence root: `decompiled/roundtrip-candidates/hud-modules-v9/`.\n',encoding='utf-8')
    # Validate the coherent deliverable before the last durable write.
    saved_result=load(OWN/'result.json');saved_ledger=load(OWN/'accepted-classes.json')
    assert all(saved_result['counts'][k]==saved_ledger['counts'][k] for k in ['ordinary','adapted','sourceUnits','completeFeatureModules'])
    assert saved_result['counts']['newClasses']==saved_ledger['counts']['classes']==len(saved_ledger['accepted'])==2
    assert DOC.read_text(encoding='utf-8').startswith((OWN/'RESULT.md').read_text(encoding='utf-8'))
    assert not classfiles(OWN),'Durable loose class file outside checked archives'
    durable=files(OWN)+[DOC]
    assert not any(p.is_symlink() for p in durable)
    inventory=dict(schema='hud-modules-v9-terminal-inventory-v1',sealedUtc=now(),selfExcludedOnly=True,
        artifactCount=len(durable),files=[info(p) for p in sorted(durable)],
        scopeRoot=rel(OWN),matchingDocument=rel(DOC),allWritesComplete=True,noRemainingBackgroundWrites=True)
    save(OWN/'inventory.json',inventory)
    print(json.dumps(dict(status='SEALED',counts=result['counts'],nativeChildInvocations=35,
        artifactCount=inventory['artifactCount'],inventory=info(OWN/'inventory.json')),indent=2))

if __name__=='__main__':
    if len(sys.argv)==2 and sys.argv[1]=='resume':
        assert not (OWN/'inventory.json').exists() and not (OWN/'result.json').exists() and not DOC.exists()
        assert (EV/'build-archive-inventory.json').is_file() and (OWN/'accepted-classes.json').is_file()
        finish(protect())
    else:main()
