"""File-only preservation and terminal sealing of completed HUD-v7 measurements."""
import datetime
import hashlib
import json
import pathlib
import sys
import zipfile

sys.dont_write_bytecode = True
import work as w

OWN, EV, ROOT, BUILD = w.OWN, w.EV, w.ROOT, w.BUILD

def zip_files(output, base, paths):
    assert not output.exists()
    rows=[]
    output.parent.mkdir(parents=True,exist_ok=True)
    with zipfile.ZipFile(output,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for p in sorted(paths):
            entry=p.relative_to(base).as_posix()
            assert not entry.startswith('/') and '..' not in entry.split('/')
            b=p.read_bytes(); z.writestr(entry,b)
            rows.append({'entry':entry,'sha256':w.sha_bytes(b),'bytes':len(b)})
    with zipfile.ZipFile(output) as z:
        assert z.namelist()==[r['entry'] for r in rows]
        for row in rows:
            b=z.read(row['entry'])
            assert len(b)==row['bytes'] and w.sha_bytes(b)==row['sha256']
    return {'archive':w.rec(output),'members':rows,'completeReadBack':True}

def preserve():
    assert not (EV/'preservation.json').exists()
    final=w.load(EV/'trial-02-pruned.strict-full.json')
    assert final['selected']==final['matched']==2 and not final['mismatched'] and not final['unresolved']
    scope1=w.load(EV/'trial-01/emitted.json'); scope2=w.load(EV/'trial-02/emitted.json')
    assert scope1['exitCode']==1 and scope1['classes']==[]
    assert scope2['exitCode']==0 and len(scope2['classes'])==2
    baseline=w.load(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')
    accepted_base={c['entry'] for c in baseline['classes']}
    holders=set(w.load(EV/'selection.json')['historicalHolders'])
    selected={w.OWNERS[m]+'.class' for m in w.ACTIVE}
    assert selected=={r['entry'] for r in final['results']} and not selected&(accepted_base|holders)
    stage_paths={'trial-01-raw':BUILD/'trial-01/raw','trial-02-raw':BUILD/'trial-02/raw','trial-02-inverse':BUILD/'trial-02/inverse/classes','trial-02-named':BUILD/'trial-02/named','trial-02-pruned':BUILD/'trial-02/pruned','offline-tools':BUILD/'tools'}
    archives={name:zip_files(EV/'class-zips'/(name+'.zip'),p,p.rglob('*.class')) for name,p in stage_paths.items()}
    complete=zip_files(EV/'complete-build-proof.zip',BUILD,w.files(BUILD))
    w.save(EV/'build-archive-index.json',complete)
    w.save(EV/'class-archive-index.json',archives)
    commands=[]
    scripts={w.sha(p):w.rec(p) for p in [OWN/'work.py',*EV.glob('driver-*.py')]}
    for p in sorted((EV/'commands').glob('*.command.json')):
        j=w.load(p); result=w.load(p.with_name(p.name.replace('.command.json','.result.json')))
        assert j['driver']['sha256'] in scripts, 'lost driver revision'
        for r in [j['executable'],*j['inputs'],result['stdout'],result['stderr']]:
            path=pathlib.Path(r['path']) if pathlib.Path(r['path']).is_absolute() else ROOT/r['path']
            assert w.sha(path)==r['sha256'], 'command input/output drift '+r['path']
        commands.append({'command':w.rec(p),'result':w.rec(p.with_name(p.name.replace('.command.json','.result.json'))),
                         'kind':j['kind'],'exitCode':result['exitCode'],'driverSnapshot':scripts[j['driver']['sha256']]})
    assert len(commands)==20
    w.save(EV/'invocations.json',{'nativeCommands':commands,'targetCompilerHypotheses':2,'optionalFinalSubsetCompiles':0,
         'wrappers':[{'command':'work.py names02','exitCode':1,'evidence':w.rec(EV/'names-wrapper-failure.log'),'exactFailedHelper':w.rec(EV/'driver-names-failed.py'),'status':'no subprocess/spec/output before failure; fixed declaration access string decoding'},
                     {'command':'work.py prune02','wrapperExitCode':0,'nativeExitCode':2,'evidence':w.rec(EV/'commands/trial-02-prune.stderr.log'),'exactHelper':w.rec(EV/'driver-prune-path-rejected.py'),'status':'destination guard rejected report outside build before class output; repaired invocation uses same inputs, new command receipt, build-local report'}],
         'oldTargetCompilerOrOracleReplays':0,'targetClassLoading':False,'backgroundProcesses':0})
    rows=[]
    prune=w.load(EV/'trial-02-prune.audit.json')
    for mod in w.ACTIVE:
        owner=w.OWNERS[mod]; entry=owner+'.class'; stages=[]
        for stage in ['raw','inverse','named','pruned']:
            label='trial-02-'+stage; path=stage_paths[label]/entry
            report=w.load(EV/(label+'.strict-full.json')); result=next(r for r in report['results'] if r['entry']==entry)
            assert result['recompiled_sha256']==w.sha(path)
            stages.append({'stage':stage,'entry':entry,'sha256':w.sha(path),'archive':archives[label]['archive'],'archiveMember':entry,
                           'strictReport':w.rec(EV/(label+'.strict-full.json')),'strictResult':result,
                           'byteIdenticalToPrevious':bool(stages) and stages[-1]['sha256']==w.sha(path)})
        initial=next(r for r in w.load(EV/'selection.json')['selected'] if r['module']==mod)
        assert [r['entry'] for r in initial['closure']]==[entry]
        candidate=OWN/'sources-01'/(owner+'.java'); snapshot=EV/'trial-02/source-snapshot'/(owner+'.java')
        assert w.sha(candidate)==w.sha(snapshot)
        pr=next(r for r in prune['classes'] if r['entry']==entry)
        rows.append({'module':mod,'entry':entry,'classification':'adapted','completeSourceUnit':True,'compilerScopeSucceeded':True,
                     'source':w.rec(candidate),'actualCompilerSnapshot':w.rec(snapshot),'rawSourceSnapshot':w.rec(OWN/'source-inputs'/(owner+'.java')),
                     'originalEntrySha256':initial['closure'][0]['sha256'],'originalAndEmittedClosure':[entry],
                     'compilerCommand':w.rec(EV/'commands/trial-02-compile.command.json'),'compilerResult':w.rec(EV/'commands/trial-02-compile.result.json'),
                     'stages':stages,'pruning':{'changedFrames':pr['changed_frames'],'prunedSlots':pr['pruned_slots'],'byteIdentical':pr['input_sha256']==pr['output_sha256']},
                     'newOrdinary':False,'newAdapted':True,'fullFeatureBehaviorProven':False})
    w.save(EV/'accepted-new-identities.json',{'schema':'hud-modules-v7-new-source-closures-v1','ordinary':0,'adapted':2,'completeUnits':2,
         'frozenBaseline':{'ordinary':204,'adapted':126,'union':330},'historicalHolderExclusions':92,'overlap':[],
         'targetCompilerHypothesesUsed':2,'remainingMaterialSlotUnused':True,'optionalFinalSubsetUsed':False,'entries':rows})
    w.save(EV/'toolchain-binding.json',{'helperCompileCommand':w.rec(EV/'commands/03-tools-compile.command.json'),
         'helperCompileResult':w.rec(EV/'commands/03-tools-compile.result.json'),'emittedHelperArchive':archives['offline-tools'],
         'binaryPinTiming':'Compiled helper binary bytes were preserved and pinned after all native operations, not captured individually before every process. They came from the sole successful helper compile, were never rewritten, and are retained in the complete build archive. Every native process pins the tool source/dependencies and exact driver revision.',
         'executedJava':w.rec(w.JAVA),'executedJavac':w.rec(w.JAVAC),'parserAndTransformSources':[w.rec(p) for p in w.TOOLS],
         'dependencies':[w.rec(p) for p in w.DEPS],'namespaceSpec':w.rec(OWN/'namespace.json'),'nameSpec':w.rec(OWN/'method-names-02.tsv'),'frameSpec':w.rec(OWN/'prune-input-02.tsv')})
    # Current pins for read-only inspection inputs not observed before their first read.
    late=[ROOT/'decompiled/roundtrip-candidates/fps-v3/reproduce.ps1',ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/MethodNameProvenance.java',ROOT/'decompiled/roundtrip-candidates/hud-editor-v6/tools/prune.cjs']
    late += [ROOT/'decompiled/render-complete/raw'/(w.FEATURE+p+'/'+w.LEAF+'.java') for p in ['COOCOOOHIOOOOCHRIRIRORHOHIOCHR','COCIOCRRHIIRIROIHICIROOIIHCHIR']]
    late += [ROOT/'decompiled/render-complete/raw'/(w.BASE+'/'+w.LEAF+'.java'),ROOT/'decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java']
    w.save(EV/'late-inspection-pins.json',{'timing':'Current after-inspection-only pins; no before-read protection claim. These inputs were read for selection/context and were not target compiler sources.', 'records':[w.rec(p) for p in late],
         'discoveryLimit':'Initial directory listings and broad old-document grep previews were read-only discovery, not complete hashed historical evidence bundles. Historical native trials, fixtures and ledgers were not replayed.'})
    w.save(EV/'preservation.json',{'status':'PASS','when':w.now(),'completeBuildArchive':complete['archive'],'stageArchives':[r['archive'] for r in archives.values()],
         'fullStrictReports':[w.rec(p) for p in sorted(EV.glob('*.strict-full.json'))],
         'selectedResultsOmitted':False,'originalOnlyListsOmitted':False,'allFailedScopesRetained':True,'allClassStagesIncludingNoOpsRetained':True,
         'newOrdinary':0,'newAdapted':2,'completeUnits':2,'allWritesLimitedToAssignedScopeAndMatchingNewDoc':True})
    print(json.dumps({'preservedFiles':len(complete['members']),'stageArchives':len(archives),'newOrdinary':0,'newAdapted':2,'completeUnits':2},indent=2))

def seal():
    assert (OWN/'RESULT.md').exists() and w.DOC.exists() and (EV/'preservation.json').exists()
    before=w.load(EV/'protected-before.json'); pairs=[]
    for r in before['records']:
        p=pathlib.Path(r['path']) if pathlib.Path(r['path']).is_absolute() else ROOT/r['path']
        after=w.sha(p); assert after==r['sha256'], 'protected input drift '+r['path']
        pairs.append({'path':r['path'],'beforeSha256':r['sha256'],'afterSha256':after,'unchanged':True,'beforeCapturedUtc':r['capturedUtc'],'timing':r['timing']})
    w.save(OWN/'protected-hashes.json',{'schema':'hud-modules-v7-before-after-v1','finishedUtc':w.now(),'allUnchanged':True,'initialTiming':before['initialTiming'],'pairs':pairs,
         'lateInspectionPinsAfterOnly':w.rec(EV/'late-inspection-pins.json'),'originalArchiveUnchanged':True,'strictOracleUnchanged':True})
    # Validate all durable ZIPs, preserving deliberately invalid guard fixtures only inside the full build archive.
    for p in [*sorted((EV/'class-zips').glob('*.zip')),OWN/'dependencies/fastutil-declarations-view.jar']:
        with w.checked_zip(p) as z:
            for n in z.namelist(): z.read(n)
    build=w.load(EV/'build-archive-index.json')
    assert w.sha(EV/'complete-build-proof.zip')==build['archive']['sha256']
    with zipfile.ZipFile(EV/'complete-build-proof.zip') as z:
        for r in build['members']: assert w.sha_bytes(z.read(r['entry']))==r['sha256']
    for p in sorted(EV.glob('*.strict-full.json')):
        j=w.load(p); assert j['selected']==len(j['results'])==2
    w.save(EV/'terminal-validation.json',{'status':'PASS','validatedUtc':w.now(),'protectedInputs':len(pairs),'protectedInputsUnchanged':True,
         'allRetainedBuildMembersRehashed':len(build['members']),'allSelectedReportRecordsPresent':True,'backgroundMutationsRemaining':False,
         'counts':{'ordinary':0,'adapted':2,'completeUnits':2},'finalWrite':'inventory.json immediately follows this receipt; no later file mutation authorized'})
    durable=[p for p in w.files(OWN) if p.name!='inventory.json']+[w.DOC]
    assert not any(p.suffix=='.class' for p in durable), 'loose target/tool class leaked'
    records=sorted([w.rec(p) for p in durable],key=lambda r:r['path'])
    assert len({r['path'] for r in records})==len(records)
    w.save(OWN/'inventory.json',{'schema':'hud-modules-v7-terminal-inventory-v1','files':records,'excluded':['decompiled/roundtrip-candidates/hud-modules-v7/inventory.json'],
         'matchingNewFabricDoc':w.rel(w.DOC),'ordinaryManifest':None,'backgroundMutationsRemaining':False})
    inv=w.load(OWN/'inventory.json')
    assert len(inv['files'])==len(durable)
    for r in inv['files']: assert w.sha(ROOT/r['path'])==r['sha256']
    print(json.dumps({'terminalInventory':w.rec(OWN/'inventory.json'),'durableFiles':len(records),'newOrdinary':0,'newAdapted':2,'completeUnits':2,'backgroundMutationsRemaining':False},indent=2))

if __name__=='__main__':
    assert not (OWN/'inventory.json').exists(), 'sealed scope'
    if sys.argv[1]=='preserve': preserve()
    elif sys.argv[1]=='seal': seal()
    else: raise ValueError(sys.argv[1])
