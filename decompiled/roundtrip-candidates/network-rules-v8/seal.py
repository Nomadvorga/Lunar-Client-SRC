"""Validate durable receipts and seal the exclusively owned cycle-eight tree once."""
import collections
from trial01 import PREFIX, NAMES, ALIASES
from work import *

DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/network-rules-v8.md'

def require(ok,message):
    if not ok: raise RuntimeError(message)

def inspect_archive(meta):
    path=ROOT/meta['archive']; require(sha(path)==meta['sha256'],'archive SHA mismatch '+rel(path))
    with zipfile.ZipFile(path) as z:
        names=z.namelist();require(len(names)==len(set(names)),'duplicate archive entries')
        actual=[]
        for name in names:
            require(name.endswith('.class') and '..' not in name and not name.startswith(('/', 'META-INF/')),
                    'unsafe archive entry')
            data=z.read(name);actual.append(dict(entry=name,sha256=digest(data),bytes=len(data)))
        require(actual==meta['entries'],'archive complete checked readback mismatch')
    return actual

def main():
    require(not (HERE/'inventory.json').exists(),'already sealed; no post-seal writes')
    expected={PREFIX+n+'.class' for n in NAMES}
    baseline=json.loads(BASE.read_text())
    frozen={r['entry'] for r in baseline['classes']}
    require(len(frozen)==449 and not frozen&expected,'frozen union or disjointness')
    require(baseline['summary']['cumulative_ordinary']==251 and baseline['summary']['cumulative_adapted']==198,
            'frozen classification counts')
    require(not any(n.startswith('com/lunarclient/apollo/mods/impl/') for n in expected),'historical holders')

    reports={};observations=[];stage_meta={}
    for label in ['trial-01-raw','trial-02-raw','trial-02-pruned']:
        name=label+'-strict';compressed=EV/(name+'-full-report.json.gz')
        receipt=json.loads((EV/(name+'-compression.json')).read_text())
        raw=gzip.decompress(compressed.read_bytes())
        require(digest(raw)==receipt['expandedSha256'] and len(raw)==receipt['expandedBytes'],'expanded report receipt')
        require(sha(compressed)==receipt['archiveSha256'],'compressed report receipt')
        report=json.loads(raw);reports[label]=report
        require(report['policy']=='resolved-class-structure-v1','strict oracle policy')
        require(report['original_jar_sha256']==sha(ORIGINAL),'original archive pin')
        require({r['entry'] for r in report['results']}==expected,'strict full selection')
        require(report['selected']==7 and report['unresolved']==0 and report['original_missing']==0 and not report['errors'],
                'unexpected strict error or incomplete scope')
        meta=json.loads((EV/'archives'/(label+'.json')).read_text());entries=inspect_archive(meta)
        require({r['entry'] for r in entries}==expected,'archive emitted closure')
        by_entry={r['entry']:r['sha256'] for r in entries}
        for row in report['results']:
            require(row['recompiled_sha256']==by_entry[row['entry']],'class/archive/report SHA binding')
            observations.append(dict(stage=label,**row))
        command=json.loads((EV/'commands'/(name+'.json')).read_text())
        require(command['exit']==(0 if report['selected_scope_matches'] else 1),'strict numeric exit')
        stage_meta[label]=meta
    require(reports['trial-01-raw']['matched']==3 and reports['trial-01-raw']['mismatched']==4,'retained trial one failure')
    require(reports['trial-02-raw']['matched']==4 and reports['trial-02-raw']['mismatched']==3,'retained raw trial two failure')
    require(reports['trial-02-pruned']['matched']==7 and reports['trial-02-pruned']['mismatched']==0,
            'full final strict success')
    require(reports['trial-02-pruned']['selected_scope_matches'],'final strict boolean')
    rawrows={r['entry']:r for r in reports['trial-02-raw']['results']}
    finalrows={r['entry']:r for r in reports['trial-02-pruned']['results']}
    ordinary=sorted(n for n,r in rawrows.items() if r['status']=='MATCH')
    adapted=sorted(expected-set(ordinary));require(len(ordinary)==4 and len(adapted)==3,'final disjoint counts')

    commands=[]
    for path in sorted((EV/'commands').glob('*.json')):
        c=json.loads(path.read_text());require(isinstance(c['exit'],int),'numeric exit absent')
        require(sha(c['argv'][0])==c['executableSha256'],'command executable drift')
        require(c['wrapperSha256']==sha(HERE/'work.py'),'wrapper source drift')
        commands.append(dict(receipt=rel(path),sha256=sha(path),**c))
    require(len(commands)==8,'unexpected actual subprocess invocation count')
    require(sum('javac' in c['receipt'] and 'helper' not in c['receipt'] for c in commands)==2,'target compiler count')
    require(sum('-strict.json' in c['receipt'] for c in commands)==3,'strict invocation count')

    sources=[];compile_inputs=[]
    for trial in [1,2]:
        ins=json.loads((EV/f'trial-{trial:02d}-inputs.json').read_text())
        emission=json.loads((EV/f'trial-{trial:02d}-emission.json').read_text())
        require(emission['compilerExit']==0 and emission['exactClosure'],'successful compiler closure')
        require(not ins['classpath'] and not ins['expandedArgfiles'],'actual empty target classpath/argfiles')
        require(not list((ROOT/ins['classpathDirectory']).iterdir()),'empty classpath drift')
        for pinrow in ins['sourcePins']+ins['helperPins']+ins['jdkPins']:
            require(sha(ROOT/pinrow['path'])==pinrow['sha256'],'compiler input drift '+pinrow['path'])
        compile_inputs.append(dict(trial=trial,**ins))
    closures=json.loads((EV/'source-unit-closures-input.json').read_text())
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist();require(len(names)==len(set(names)),'original duplicate entries')
        for row in closures:
            entry=row['originalClosure'][0]
            actual=[n for n in names if n==entry or n.startswith(entry[:-6]+'$') and n.endswith('.class')]
            require(actual==row['originalClosure']==[entry],'complete original nested closure')
            require(sha(ROOT/row['source'])==row['sourceSha256']==row['donorSourceSha256'],
                    'untouched initial CFR snapshot')
            require(sha(ROOT/row['donorSource'])==row['donorSourceSha256'],'protected readable source drift')
            finalsource=HERE/'sources-trial-02'/(entry[:-6]+'.java')
            sources.append(dict(alias=row['alias'],source=rel(finalsource),sourceSha256=sha(finalsource),
                 compilerInputSha256=sha(finalsource),namespaceSourceCompilerBridge=False,
                 originalClosure=[entry],emittedClosure=[entry],complete=True,
                 classification='ordinary' if entry in ordinary else 'adapted',
                 matchingRaw=entry in ordinary,matchingFinal=True,
                 originalSha256=finalrows[entry]['original_sha256'],rawSha256=rawrows[entry]['recompiled_sha256'],
                 finalSha256=finalrows[entry]['recompiled_sha256'],
                 initialSource=row['source'],initialSourceSha256=row['sourceSha256'],
                 editedSource=sha(finalsource)!=row['sourceSha256'],
                 sourceTextChanged=finalsource.read_text()!=(ROOT/row['source']).read_text(),
                 newlineSerializationOnly=sha(finalsource)!=row['sourceSha256'] and
                     finalsource.read_text()==(ROOT/row['source']).read_text()))

    prune=json.loads((EV/'trial-02-prune-audit.json').read_text())
    require(prune['protected_inputs_unchanged'] and not prune['original_code_or_frames_consulted'] and
            not prune['target_class_loading_or_execution'],'candidate-only pruner preservation')
    require({r['entry'] for r in prune['classes']}==expected,'pruner includes all seven outputs')
    for row in prune['classes']:
        e=row['entry'];require(row['input_sha256']==rawrows[e]['recompiled_sha256'] and
              row['output_sha256']==finalrows[e]['recompiled_sha256'],'pruner endpoint SHA')
        if e in ordinary:require(row['input_sha256']==row['output_sha256'] and row['changed_frames']==0,
                               'ordinary candidate unexpectedly adapted')
    full=json.loads((EV/'selected-full-facts.json').read_text())
    require(len(full['stages'])==4 and len(full['new_path_rejection_controls'])==5,'full fact stages/controls')
    factsby={s['stage']:s for s in full['stages']}
    for stage in ['original','trial-01-raw','trial-02-raw','trial-02-pruned']:
        rows=factsby[stage]['classes'];require({r['entry'] for r in rows}==expected,'full facts selected closure')
        for r in rows:
            expectedsha=(finalrows[r['entry']]['original_sha256'] if stage=='original' else
                         next(o['recompiled_sha256'] for o in reports[stage]['results'] if o['entry']==r['entry']))
            require(r['sha256']==expectedsha,'full facts/archive SHA endpoint')
            if stage!='original':
                strict=next(o for o in reports[stage]['results'] if o['entry']==r['entry'])
                require((not r['all_differences_unclipped'])==(strict['status']=='MATCH'),'full facts/oracle agreement')

    tools_meta=json.loads((EV/'archives/facts-helper-tools.json').read_text());inspect_archive(tools_meta)
    build_map={
        'fabric-mod/build/network-rules-v8-trial-01/raw':stage_meta['trial-01-raw'],
        'fabric-mod/build/network-rules-v8-trial-02/raw':stage_meta['trial-02-raw'],
        'fabric-mod/build/network-rules-v8-trial-02/pruned':stage_meta['trial-02-pruned'],
        'fabric-mod/build/network-rules-v8-facts/tools':tools_meta,
    }
    for directory,meta in build_map.items():
        actual={p.relative_to(ROOT/directory).as_posix():sha(p) for p in (ROOT/directory).rglob('*.class')}
        require(actual=={r['entry']:r['sha256'] for r in meta['entries']},'ephemeral byte/archive preservation')
    ephemeral=[]
    for build in [ROOT/'fabric-mod/build/network-rules-v8-trial-01',ROOT/'fabric-mod/build/network-rules-v8-trial-02',
                  ROOT/'fabric-mod/build/network-rules-v8-facts']:
        for p in sorted(build.rglob('*')):
            if not p.is_file():continue
            row=dict(path=rel(p),sha256=sha(p),bytes=p.stat().st_size,classification='ephemeral build artifact')
            if p.suffix=='.class':
                directory=next(d for d in build_map if p.is_relative_to(ROOT/d))
                row.update(durableArchive=build_map[directory]['archive'],archiveEntry=p.relative_to(ROOT/directory).as_posix())
            else:
                require(p==ROOT/'fabric-mod/build/network-rules-v8-trial-02/prune-audit.json','unpreserved build file')
                require(sha(p)==sha(EV/'trial-02-prune-audit.json'),'prune audit copy differs')
                row['durableCopy']=rel(EV/'trial-02-prune-audit.json')
            ephemeral.append(row)
    save(EV/'ephemeral-build-inventory.json',dict(artifacts=ephemeral,allClassBytesDurablyArchived=True))

    observations_path=EV/'all-selected-observations.json';save(observations_path,observations)
    save(EV/'source-unit-closures.json',sources)
    save(EV/'new-identities.json',dict(ordinary=[finalrows[n] for n in ordinary],adaptedExcludingOrdinary=[finalrows[n] for n in adapted],
         baselineIntersection=[],historical92Intersection=[],ordinaryCount=4,adaptedCount=3,unionCount=7,
         completeOrdinarySourceUnits=4,completeAdaptedSourceUnits=3,mixedUnits=0,partialUnits=0))
    save(EV/'invocation-inventory.json',dict(commands=commands,actualChildProcesses=8,targetCompilerInvocations=2,
         strictInvocations=3,adapterInvocations=1,infrastructureCompilerInvocations=1,factExportInvocations=1,
         registeredSubsetInvocations=0,thirdTargetHypothesisUsed=False,backgroundProcessesStarted=0))
    save(EV/'all-candidate-stages.json',dict(stages=stage_meta,
         trial02Sequence=json.loads((EV/'trial-02-adapter-binding.json').read_text())['stageOrder'],
         namespaceNameCaptureStages='Not applicable identity observations reference the exact raw archive; no adapters invoked.',
         everyEmittedClassRetained=True,toolOutputArchive=tools_meta))
    save(EV/'scope-results.json',dict(frozenBaseline=dict(commit='f6236bd3d781cfab851946397d3eccfc41320677',ordinary=251,adapted=198,union=449),
         newOrdinary=4,newAdapted=3,newDistinctClasses=7,newCompleteSourceUnits=7,mixedUnits=0,partialUnits=0,
         actualTargetCompilerHypotheses=2,optionalRegisteredSubsetInvocations=0,
         finalStrict=dict(selected=7,matched=7,mismatched=0,unresolved=0,originalMissing=0,errors=[]),
         selectedStrictObservations=21,selectedMatches=14,selectedMismatches=7,
         originalAndCandidateFullFactObservations=28,sourceCompilerInputs=14,
         distinctSourceByteVersions=len({r['sha256'] for x in compile_inputs for r in x['sourcePins']}),
         noGlobalConcurrentAggregation=True,oldPartialBlocklistPromoted=False))
    distinct_source_versions=len({r['sha256'] for x in compile_inputs for r in x['sourcePins']})
    save(EV/'environment.json',dict(assignmentDate='2026-11-30',observedAtUtc=now(),
         pythonExecutable=sys.executable,pythonVersion=sys.version,pythonExecutableSha256=sha(sys.executable),
         jdkHome=str(JDK),jdkReleaseFile=rel(JDK/'release'),jdkReleaseSha256=sha(JDK/'release'),
         jdkReleaseContents=(JDK/'release').read_text(),
         actualPrunerJavaVersion=prune['java_version'],actualPrunerJavaHome=prune['java_home'],
         cwd=str(ROOT),networkActivity=False,clientClassesLoaded=False))

    # Merge initial shell pins and subsequent native script pins by resolved Windows identity.
    protected={}
    def add(p, observation):
        path=pathlib.Path(p)
        if not path.is_absolute():path=ROOT/path
        path=path.resolve();key=str(path).replace('\\','/').casefold()
        h=observation['sha256']
        if key in protected:
            require(protected[key]['before']['sha256']==h,'conflicting protected path aliases')
            protected[key]['observations'].append(observation)
        else:
            protected[key]=dict(path=rel(path),resolvedPath=str(path),before=observation,observations=[observation])
    for p in [EV/'before-baseline.json',EV/'before-sealed-network.json']:
        for row in json.loads(p.read_text(encoding='utf-8-sig')):
            obs=dict(**row['before'],role=row['role'],category='before-consumption')
            if row['path']=='decompiled/roundtrip-candidates/cycle-v8-coordination/README.md':
                obs['category']='after-required-initial-read-before-further-consumption'
                obs['limitation']='Required first full README read preceded the first timestamped hash; no retrospective first-read protection claimed.'
            add(row['resolvedPath'],obs)
    for row in json.loads((EV/'protected-before.json').read_text()).values():
        add(row['resolvedPath'],dict(sha256=row['sha256'],observedAtUtc=row['observedAtUtc'],role=row['role'],category=row['category']))
    for row in protected.values():
        p=pathlib.Path(row['resolvedPath']);h=sha(p)
        row['after']=dict(sha256=h,observedAtUtc=now());row['unchanged']=h==row['before']['sha256']
        require(row['unchanged'],'protected input changed: '+row['path'])
    regular=sum(r['before']['category']=='before-consumption' for r in protected.values())
    save(HERE/'protected-hashes.json',dict(schema='network-rules-v8-protected-hashes-v1',
         assignmentDate='2026-11-30',machineClockNote='Observed UTC timestamps are retained verbatim; they can precede the assignment date.',
         genuineBeforeAfterPairs=regular,lateInitialReadPairs=len(protected)-regular,
         afterOnlyObservations=[],currentOnlyObservations=[],
         distinctResolvedWindowsPaths=len(protected),conflictingAliases=[],allUnchanged=True,
         inputs=sorted(protected.values(),key=lambda x:x['path'].casefold())))

    entries_text='\n'.join('    '+n for n in sorted(expected))
    rows_text='\n'.join('| '+s['alias']+' | '+s['originalClosure'][0].split('/')[-1]+' | '+s['classification']+' | complete |' for s in sources)
    result=f'''# Network rules v8 — original agent 11 of 15

Assignment date: 2026-11-30. **PASS: seven new identities and seven complete source units — four ordinary/manual and three adapted, zero mixed or partial units.** All seven final outputs pass the unchanged strict oracle, exit 0, selected 7 / matched 7 / mismatched 0 / unresolved 0 / original missing 0 / errors empty. Machine UTC timestamps are retained exactly, including their November 29 UTC date; the assignment date is not substituted into execution receipts.

The frozen seventh-cycle baseline is commit `f6236bd3d781cfab851946397d3eccfc41320677`: 251 ordinary (196 authentic coordinator + 55 manual/carried), 198 adapted, union 449. All seven identities are absent from that frozen index and outside the separately excluded 92 historical Apollo holders. Concurrent additions are not inspected or aggregated. These four ordinary identities are genuine direct javac/oracle measurements; no coordinator report or registered manifest is fabricated.

## Complete accepted source units

Navigation aliases describe source responsibilities and do not claim original source names. Every original and emitted closure contains exactly the listed single class: no omitted nested, anonymous, or synthetic sibling. `evidence/source-unit-closures.json` binds exact source/compiler-input/raw/final SHA-256 values, original class SHA values, source modifications, closure and classification.

| Navigation alias | Exact class basename | Classification | Unit |
| --- | --- | --- | --- |
{rows_text}

All exact accepted main-JAR entries share their literal original names:

{entries_text}

`evidence/new-identities.json` separates the four ordinary identities from the three adapted identities. Three ordinary units use unchanged CFR source. HttpResponseException is ordinary from explicit source casts; it does not require class adaptation. The three adapted units are RequestNameValue, RequestStringHelpers and ServerUrlTemplate. Ordinary outputs are byte-identical no-ops through pruning; their unmodified compiler bytes already match. None is promoted from a failed compiler scope: both target javac invocations exit 0 and emit the exact full seven-class closure.

## Bounded experiments and retained failures

| Material target hypothesis | javac exit | Emitted | Strict raw | Strict after pruning |
| --- | ---: | ---: | --- | --- |
| 01: untouched genuine CFR JDK-only HTTP values/contracts | 0 | 7 | exit 1; 3 MATCH / 4 MISMATCH | not invoked |
| 02: bytecode-justified source branch/cast representations | 0 | 7 | exit 1; 4 MATCH / 3 MISMATCH | exit 0; 7 MATCH / 0 MISMATCH |

Exactly **two materially new target compiler hypotheses** were used. The third allowance and optional registered passing subset are unused. Actual child-process receipts: two target javac, three strict oracle, one unchanged candidate-only pruner, one infrastructure javac and one inert full-fact export = eight. There are 21 strict selected observations: 14 MATCH and seven retained MISMATCH. No UNRESOLVED, missing original, compiler failure, setup execution failure or adapter rejection occurred in this workstream. One pre-execution seal-helper editor patch was rejected for a context mismatch, then read back and corrected; its actual rejection is preserved in `evidence/editor-rejection-01.json` and consumed no native invocation. The two failed raw full strict scopes remain failed in their complete saved reports; later success does not rewrite them.

Trial 02 expresses the original name/value null check with an explicit early false return, puts `(Throwable)null` at exactly two delegating response-exception constructors, and expresses the request-string case-insensitive match as a positive nested condition instead of the decompiler's inverted `continue`. The source patch and every source version remain saved. All instruction differences are thereby resolved; the remaining three classes differ only in dead frame-local structure. The unchanged `PruneDeadFrameLocals.java` applies uniform compact candidate-only liveness pruning across all seven outputs and resolves them. No new constant-pool entry, original Code/frame graft, attribute stripping or invented declaration is used.

No namespace/source-identifier bridge, synthetic method-name restoration or captured-field restoration is required. Their ordered identity observations are explicit in the stage binding: raw → namespace (not applicable, same raw bytes) → names (not applicable, same raw bytes) → capture (not applicable, same raw bytes) → prune. Byte-identical ordinary no-ops remain retained by exact archive references. All native class SHA endpoints, complete selected original instruction facts, raw discrepancies and complete untruncated canonical facts remain in evidence; `NetworkSelectedFactsV8.java` loads only the unchanged oracle infrastructure, never a client class.

## Actual toolchain and dependency boundary

Installed Temurin JDK 17.0.19+10 supplies javac/java; target release 17, UTF-8, `-proc:none -implicit:none -g:none`, explicit empty source path and explicit empty classpath. The seven selected source units depend only on JDK declarations and each other. The original JAR is read by the inert oracle/parser and never appears on the target compiler classpath. No donor view, stub, fabricated annotation, external supplier, network download or client implementation replacement is needed. Existing ASM 9.8 artifacts are solely on the unchanged pruner's tool classpath. Exact executable, modules, ct.sym, release, ASM, oracle, parser and consumed-source hashes are protected.

Source SHA equals native compiler-input SHA for both trials. Fourteen compiler source inputs represent {distinct_source_versions} distinct source-byte versions across seven lexical units. Complete source snapshots and the exact trial-02 diff are retained; the closure receipt separately identifies any newline serialization changes. All exact subprocess argv, numeric exits, timing, cwd, stdout/stderr, executable SHA and wrapper SHA are in `evidence/commands/` and the invocation inventory. No argfiles were used. The helper compiler's entire emitted oracle/helper nested closure is safely archived as infrastructure and contributes zero recovered identities.

## Preservation, archive and scope limits

Every emitted target class is retained in checked ZIPs for trial-01 raw, trial-02 raw and trial-02 pruned, including all failed strict candidates. Complete original-only arrays and every selected result/error/limit remain in the three lossless gzip strict reports with compressed and expanded SHA pins and full checked readback. The supplemental full-fact export retains all 28 original/candidate stage observations and every untruncated difference; it is an inert export from saved bytes, not a replayed strict trial. Five path rejection controls pass. Existing ignored build files are explicitly classified ephemeral and mapped by exact SHA and entry to their durable archives/copy in `evidence/ephemeral-build-inventory.json`; no ignored evidence log is omitted.

`protected-hashes.json` records {regular} genuine before-consumption/after pairs plus {len(protected)-regular} explicitly qualified late-initial-read pair, {len(protected)} unique resolved Windows paths, zero conflicting aliases and all unchanged. The coordination README's mandatory first read preceded its first timed hash; that limitation is stated, not backdated. There are no after-only or current-only observations requiring a retrospective claim. Original JAR SHA remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; oracle SHA remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

The v7 blocklist remains partial: its two adapted matching siblings are not a whole recovered unit, and the lazy-holder AtomicReference-versus-Object monitor mismatch was not retried. The legacy `HostAndPort.getHostText` boundary and old unsupported Record/type-annotation cases are not retried. Authentication/session, event payload and Apollo implementations are outside the selected source scope. Discovery hits alone contribute zero identities. No historical trial was rerun to recover its results.

Writes are limited to this new owned candidate tree, its matching new Fabric document and uniquely scope-prefixed ignored build directories. No Git commands or mutations, delegation, downloads, network activity, native execution, client class loading or shared/old-sealed edits occurred. No background processes were started and **no background mutations remain**. Seven complete source outputs establish bounded structural equality only; they do not establish source-text identity, JVM verification, linking/dependency closure, runtime/network behavior, safety-gate behavior or whole-client parity.

`inventory.json` is the terminal durable write, enumerating every owned artifact and the matching Fabric document with repository-relative forward-slash paths and SHA-256, excluding only itself. Its final SHA is printed in the terminal handoff. No registered manifest exists for this manual measurement.
'''
    (HERE/'RESULT.md').write_text(result,encoding='utf-8',newline='\n')
    DOC.parent.mkdir(parents=True,exist_ok=True);require(not DOC.exists(),'matching new document already exists')
    DOC.write_text(result,encoding='utf-8',newline='\n')
    audit=dict(status='PASS',observedAtUtc=now(),newOrdinary=4,newAdapted=3,newCompleteUnits=7,
         sourceClosuresVerified=7,sourceCompilerInputBindings=14,strictSelectedObservations=21,
         completeUnclippedFactObservations=28,protectedPaths=len(protected),protectedUnchanged=True,
         archivesChecked=4,ignoredArtifactsDurablyPreserved=len(ephemeral),
         matchingDocumentEqualsResult=sha(DOC)==sha(HERE/'RESULT.md'),noBackgroundProcessesStarted=True,
         inventoryWillBeFinalDurableWrite=True,sealSourceSha256=sha(__file__))
    save(EV/'seal-audit.json',audit)
    owned=sorted([p for p in HERE.rglob('*') if p.is_file()]+[DOC],key=lambda p:rel(p).casefold())
    paths=[rel(p) for p in owned]
    require(len(paths)==len(set(s.casefold() for s in paths)),'conflicting inventory path aliases')
    require(not any(p.suffix=='.class' or '__pycache__' in p.parts for p in owned),'loose ignored class/cache in durable tree')
    rows=[dict(path=rel(p),sha256=sha(p),bytes=p.stat().st_size,classification='durable owned artifact') for p in owned]
    inventory=dict(schema='network-rules-v8-terminal-inventory-v1',sealedAtUtc=now(),
         excludeOnly=rel(HERE/'inventory.json'),artifactCount=len(rows),artifacts=rows,
         newOrdinary=4,newAdapted=3,newDistinctClasses=7,newCompleteUnits=7,mixedUnits=0,partialUnits=0,
         backgroundMutationsRemaining=False)
    save(HERE/'inventory.json',inventory)
    # Read-only final verification after the terminal write; absolutely no more writes.
    reread=json.loads((HERE/'inventory.json').read_text())
    require(all(sha(ROOT/r['path'])==r['sha256'] for r in reread['artifacts']),'terminal durable inventory verification')
    require(set(rel(p) for p in HERE.rglob('*') if p.is_file())|{rel(DOC)}==set(paths)|{rel(HERE/'inventory.json')},
            'terminal inventory missing an owned file')
    print(json.dumps(dict(status='SEALED',inventory=rel(HERE/'inventory.json'),inventorySha256=sha(HERE/'inventory.json'),
         artifactCount=len(rows),newOrdinary=4,newAdapted=3,newDistinctClasses=7,newCompleteSourceUnits=7,
         mixedUnits=0,partialUnits=0,targetCompilerHypotheses=2,optionalRegisteredSubset=0,
         backgroundMutationsRemaining=False)),flush=True)

if __name__=='__main__':main()
