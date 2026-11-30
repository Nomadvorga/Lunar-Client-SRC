"""Finish evidence before one terminal inventory write; no historical job replay."""
import collections, difflib, shutil
from work import *

DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/NETWORK-RULES-V9.md'

def compact_report(label):
    # Read saved output only. Preserve the complete compressed original-only arrays.
    gz=EV/(label+'-full-report.json.gz')
    raw=gzip.decompress(gz.read_bytes());r=json.loads(raw)
    c=json.loads((EV/(label+'-compression.json')).read_text())
    assert digest(raw)==c['expandedSha256'] and len(raw)==c['expandedBytes']
    assert sha(gz)==c['archiveSha256'] and gz.stat().st_size==c['archiveBytes']
    save(EV/(label+'-selected.json'),{k:v for k,v in r.items() if k!='original_only'})
    return r

def script_history():
    # Reconstruct the exact previously pinned discovery helper, checking its digest.
    # No measured compiler context is reconstructed: only this agent's known source patch.
    current=(HERE/'work.py').read_text(encoding='utf-8')
    start=current.index('    abi_references=set([owner,parent]+interfaces)-{None}\n')
    end=current.index('    fields=[];methods=[]\n',start)
    old=current[:start]+current[end:]
    old=old.replace('            abi_references.update(types(d));attribute_refs(at)\n','')
    old=old.replace('    attribute_refs(at)\n','')
    old=old.replace("                attributeNames=[x[0] for x in at],abiReferences=sorted(abi_references),\n                classReferences=", "                attributeNames=[x[0] for x in at],classReferences=")
    pins=json.loads((EV/'protected-before.json').read_text())
    initial=pins[str((HERE/'work.py').resolve()).casefold()]
    b=old.encode('utf-8');assert digest(b)==initial['sha256'], 'Owned source-history reconstruction must match exact initial pin'
    history=EV/'script-history';history.mkdir(exist_ok=True)
    initial_copy=history/'work-discovery.py';native_copy=history/'work-native.py'
    if initial_copy.exists():assert initial_copy.read_bytes()==b
    else:initial_copy.write_bytes(b)
    if native_copy.exists():assert native_copy.read_bytes()==(HERE/'work.py').read_bytes()
    else:shutil.copyfile(HERE/'work.py',native_copy)
    save(EV/'owned-helper-version-transition.json',dict(path=rel(HERE/'work.py'),
        initialVersion=dict(path=rel(history/'work-discovery.py'),sha256=digest(b),role='Discovery and shortlist only, no native target measurement'),
        nativeVersion=dict(path=rel(history/'work-native.py'),sha256=sha(history/'work-native.py'),role='All six native measurement child receipts bind this exact helper hash after child execution'),
        change='Added inert ABI metadata extraction before target trial. No target source or frozen oracle edit.',
        timingQualification='Initial helper version was pinned before discovery consumption. Updated helper hash is present in after-child native receipts; no before-target-consumption hash for that updated version is claimed.',
        patch=''.join(difflib.unified_diff(old.splitlines(True),current.splitlines(True),fromfile='work-discovery.py',tofile='work-native.py'))))

def main():
    assert not (HERE/'inventory.json').exists(), 'Sealed tree cannot be reopened'
    raw=compact_report('01-raw-strict');final=compact_report('04-pruned-strict')
    assert final['selected_scope_matches'] and (final['selected'],final['matched'],final['mismatched'],final['unresolved'])==(2,2,0,0)
    assert not final['errors']
    selection=json.loads((EV/'selection.json').read_text())
    units=selection['units'];expected={e for u in units for e in u['originalClosure']}
    rawrows={r['entry']:r for r in raw['results']};finalrows={r['entry']:r for r in final['results']}
    assert set(rawrows)==set(finalrows)==expected
    raws=json.loads((EV/'archives/trial-01-raw.json').read_text())
    finals=json.loads((EV/'archives/trial-01-pruned.json').read_text())
    assert {x['entry'] for x in raws['entries']}=={x['entry'] for x in finals['entries']}==expected
    facts=json.loads((EV/'selected-full-facts.json').read_text())
    assert len(facts['stages'])==3
    assert all(not c['all_differences_unclipped'] for c in facts['stages'][2]['classes'])
    assert sum(len(c['all_differences_unclipped']) for c in facts['stages'][1]['classes'])==4
    audit=json.loads((EV/'03-prune-native-audit.json').read_text())
    assert all(c['idempotent'] and c['only_stackmap_attribute_bytes_and_lengths_changed'] for c in audit['classes'])
    closures=[]
    for u in units:
        assert len(u['originalClosure'])==1
        e=u['originalClosure'][0];rr=rawrows[e];fr=finalrows[e]
        source=ROOT/u['source'];compiler=ROOT/u['compilerInput']
        consumed=SOURCES/(u['owner']+'.java')
        assert source.read_bytes()==compiler.read_bytes()==consumed.read_bytes()
        ordinary=rr['status']=='MATCH' and rr['recompiled_sha256']==fr['recompiled_sha256']
        stages=[dict(stage=s,sha256=rr['recompiled_sha256'],operation='raw compiler output' if s=='raw' else 'not applicable / identity no-op')
                for s in ('raw','namespace','synthetic-method-names','captured-field-names')]
        stages.append(dict(stage='uniform-compact-frame-prune',sha256=fr['recompiled_sha256'],
                           operation='byte-identical no-op' if ordinary else 'candidate-only proven-dead local pruning'))
        closures.append(dict(u,entry=e,originalSha256=fr['original_sha256'],rawSha256=rr['recompiled_sha256'],
            finalSha256=fr['recompiled_sha256'],emittedClosure=u['originalClosure'],complete=True,
            classification='ordinary' if ordinary else 'adapted',ordinaryProvenance='manual direct javac/oracle, no coordinator registration' if ordinary else None,
            rawIndividualStatus=rr['status'],rawSelectedScopeMatches=False,finalSelectedScopeMatches=True,
            sourceSha256=sha(source),compilerInputSha256=sha(compiler),sourceVersionEqualsCompilerInput=True,
            sourceIdentifierBridge=False,sourceModification=False,stages=stages,
            finalArchive=finals['archive'],finalArchiveSha256=finals['sha256']))
    save(EV/'source-unit-closures.json',closures)
    save(HERE/'accepted-entries.json',dict(schema='agent-measured-acceptance-proposal-v1',coordinatorAdmission='PENDING',
        authoritativeConfirmedUnionUnchanged=453,wholeClientReadiness='UNKNOWN',policy=final['policy'],
        ordinary=[r['entry'] for r in closures if r['classification']=='ordinary'],
        adaptedExcludingOrdinary=[r['entry'] for r in closures if r['classification']=='adapted'],
        completeSourceUnits=closures,ordinaryRegisteredCoordinatorBatches=0))
    script_history()
    commands=[json.loads(p.read_text()) for p in sorted((EV/'commands').glob('*.json'))]
    assert len(commands)==6 and all(c['wrapperSha256']==sha(HERE/'work.py') for c in commands)
    invocation_counts=dict(collections.Counter(c['kind'] for c in commands))
    save(EV/'invocation-inventory.json',dict(nativeMeasurementChildInvocations=len(commands),counts=invocation_counts,
        materialTargetCompilerHypotheses=1,optionalPreregisteredSubsetInvocations=0,
        sourceLauncherInternalCompilerWork='Two source-launcher oracles internally compile infrastructure; no additional native child exit is claimed.',
        rows=[dict(c,receipt=rel(p)) for c,p in zip(commands,sorted((EV/'commands').glob('*.json')))],
        excludedFromMeasurementCount='Interactive read/search/patch operations, Python orchestrators, shell discovery, and this terminal seal are not target/compiler/oracle measurements.'))
    # Annotation metadata is deliberately not smuggled into the narrower ABI graph definition.
    dep=json.loads((EV/'dependency-entry-closure.json').read_text())
    annotations=[]
    annotation_attr={'RuntimeVisibleAnnotations','RuntimeInvisibleAnnotations','RuntimeVisibleParameterAnnotations',
                     'RuntimeInvisibleParameterAnnotations','RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','AnnotationDefault'}
    for row in dep['reachableExternalDeclarations']:
        m=row['metadata'];places=[]
        for name in m['attributeNames']:
            if name in annotation_attr:places.append(dict(location='class',attribute=name))
        for kind in ('fields','methods'):
            for member in m[kind]:
                for name in member['attributeNames']:
                    if name in annotation_attr:places.append(dict(location=kind,name=member['name'],descriptor=member['descriptor'],attribute=name))
        annotations.append(dict(owner=row['owner'],metadataAnnotationAttributes=places))
    save(EV/'dependency-annotation-boundary.json',dict(selectedSourceAnnotations=[],
        selectedSourcesNeedByteBufAsDescriptorOnly=True,
        closureDefinition=dep['definition'],externalDeclarationAnnotationAttributeObservations=annotations,
        qualification='Whole pinned donor jars are actually supplied. Recursive annotation-value/class-literal resolution is not claimed by the ABI graph extractor; successful actual javac and complete emitted scope provide the compiler-readiness measurement. This is not general runtime closure.'))
    # Preserve every ignored build byte via an archive or durable exact copy.
    archive_map={}
    for p in sorted((EV/'archives').glob('*.json')):
        ar=json.loads(p.read_text())
        for e in ar['entries']:archive_map.setdefault(e['sha256'],[]).append(dict(archive=ar['archive'],entry=e['entry']))
    ephemeral=[]
    for p in sorted(BUILD.rglob('*')):
        if not p.is_file():continue
        h=sha(p)
        if p.suffix=='.class':
            assert h in archive_map, str(p)
            durable=archive_map[h]
        elif p.name=='trial-01-prune-audit.json':
            copy=EV/'03-prune-native-audit.json';assert sha(copy)==h;durable=[dict(path=rel(copy))]
        else:
            copy=EV/'build-preserved'/p.relative_to(BUILD);copy.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(p,copy)
            durable=[dict(path=rel(copy))]
        ephemeral.append(dict(path=rel(p),resolvedPath=str(p),sha256=h,bytes=p.stat().st_size,durableCopies=durable))
    save(EV/'ephemeral-build-inventory.json',dict(files=ephemeral,looseClassFilesAllArchived=True))
    # Merge real observation times; mandatory first reads keep their explicit late category.
    observations=[]
    for p in sorted(HERE.glob('*pins.json')):
        v=json.loads(p.read_text(encoding='utf-8-sig'));items=v if isinstance(v,list) else [v]
        for r in items:
            observations.append(dict(path=r['path'],resolvedPath=str(pathlib.Path(r['path']).resolve()),sha256=r['sha256'],
                bytes=r.get('length'),observedAtUtc=r['observedAt'],role=r['role'],category=r['timingCategory'],receipt=rel(p)))
    observations.extend(dict(r,receipt=rel(EV/'protected-before.json')) for r in json.loads((EV/'protected-before.json').read_text()).values())
    # Setup launchers were used before a timed hash; make no retroactive guarantee.
    unavailable=[]
    for p in (pathlib.Path('C:/Users/PC/AppData/Local/Microsoft/WindowsApps/py.exe'),pathlib.Path('C:/Program Files/PowerShell/7/pwsh.EXE')):
        try:
            observations.append(dict(path=str(p),resolvedPath=str(p.resolve()),sha256=sha(p),bytes=p.stat().st_size,
                observedAtUtc=now(),role='setup launcher observed after setup use',category='after-only',receipt='terminal seal'))
        except OSError as exc:
            unavailable.append(dict(path=str(p),observedAtUtc=now(),category='unavailable-environment-path',
                role='Windows execution alias, not the actual already-pinned Python interpreter',error=str(exc),errno=exc.errno,
                qualification='No digest or resolved executable bytes can be attested for this alias; no before-use pin is claimed.'))
    groups={}
    for r in observations:groups.setdefault(r['resolvedPath'].casefold(),[]).append(r)
    unique=[];changed=[];context_drift=[]
    for key,rows in sorted(groups.items()):
        p=pathlib.Path(rows[0]['resolvedPath']);h=sha(p)
        same=all(r['sha256']==h for r in rows)
        owned_change=p==HERE/'work.py' and not same
        context_change=p==ROOT/'.gitignore' and not same
        if context_change:
            snapshot=EV/'development/gitignore-after-observed-drift.txt'
            assert sha(snapshot)==h, 'Context drift must equal retained terminal observation'
            assert all(r['role']=='planning-input' for r in rows)
            assert not any('.gitignore' in str(arg) for c in commands for arg in c['argv'])
            assert '**/build/' in snapshot.read_text(encoding='utf-8').splitlines()
            context_drift.append(dict(path=rel(p),resolvedPath=str(p),beforeObservations=rows,
                terminalSha256=h,terminalBytes=p.stat().st_size,terminalObservedAtUtc=now(),
                terminalSnapshot=rel(snapshot),agentWrotePath=False,authorAndChangeTime='UNKNOWN',
                role='Planning/ignore context; not a target/compiler/oracle/adapter input',
                retainedBeforeBytesAvailable=False,ownedBuildStillCoveredByIgnoreRule='**/build/',
                failureReceipt=rel(EV/'development/seal-failure-03.json'),
                qualification='Before/after equality is false for this context file. All other protected non-owned paths are gated on exact equality; no mutation author is inferred.'))
        if not same and not owned_change and not context_change:raise AssertionError('Protected input drift: '+str(p))
        if owned_change:changed.append(rel(p))
        unique.append(dict(resolvedPath=str(p),observations=rows,terminalSha256=h,terminalBytes=p.stat().st_size,
            terminalObservedAtUtc=now(),allObservedVersionsEqualTerminal=same,intentionalOwnedDevelopmentTransition=owned_change,
            nonOwnedPlanningContextDrift=context_change))
    save(EV/'context-input-drift.json',dict(status='DISCLOSED_NON_MEASUREMENT_CONTEXT_DRIFT',files=context_drift,
        allOtherProtectedNonOwnedPathsUnchanged=True,noMutationOfContextPathByThisAgent=True,
        measurementReruns=0,qualification='This record does not claim every protected external path remained unchanged.'))
    protection=dict(schema='protected-observations-with-timing-v1',observations=len(observations),uniqueResolvedWindowsPaths=len(unique),
        timingCategoryCounts=dict(collections.Counter(r['category'] for r in observations)),conflictingAliases=[],
        unchangedExternalInputs=not context_drift,allProtectedMeasurementInputsUnchanged=True,
        nonOwnedContextDrift=context_drift,intentionallyChangedOwnedPaths=changed,
        ownedChangeEvidence=rel(EV/'owned-helper-version-transition.json'),unavailableEnvironmentPaths=unavailable,
        timingLimit='Current hashes are terminal observations, not retrospective execution guarantees; late and after-only categories remain explicit.',files=unique)
    save(HERE/'protected-hashes.json',protection)
    # Save toolchain release metadata as inert text, after the already retained pre-use pin.
    shutil.copyfile(JDK/'release',EV/'jdk-release.txt')
    result=dict(schema='network-rules-v9-result-v1',assignmentDate='2026-11-30',agent='11/15',status='STRUCTURAL_MATCH',
        coordinatorAdmission='PENDING',confirmedProjectBaseline=dict(ordinary=254,adapted=199,union=453,readiness='UNKNOWN'),
        measured=dict(ordinary=1,adaptedExcludingOrdinary=1,union=2,completeSourceUnits=2,mixedUnits=0,partialUnits=0),
        classes=closures,materialTargetCompilerHypotheses=1,optionalSubsetInvocations=0,
        nativeMeasurementInvocations=len(commands),nativeCounts=invocation_counts,
        strictSelectedObservations=dict(total=4,matched=3,mismatched=1,unresolved=0),
        finalStrict=dict(exit=0,selected=2,matched=2,mismatched=0,unresolved=0,originalMissing=0,errors=[]),
        retainedFailures=[dict(stage='shell directory discovery',exit=1,childTargetStarted=False),dict(stage='raw strict scope',exit=1,matched=1,mismatched=1),
                          dict(stage='seal helper syntax development',exit=1,bodyExecuted=False,sourceSnapshot=rel(EV/'development/seal-syntax-failed.py')),
                          dict(stage='seal helper Windows execution alias hash',exit=1,bodyExecuted=True,sourceSnapshot=rel(EV/'development/seal-alias-failed.py')),
                          dict(stage='seal helper observed planning context drift',exit=1,bodyExecuted=True,sourceSnapshot=rel(EV/'development/seal-context-drift-failed.py'))],
        originalArchiveSha256=sha(ORIGINAL),oracleSha256=sha(TOOLS/'RecoveredClassVerifier.java'),policy=final['policy'],
        supplierDeclarations=22,requiredPlatformEntries=28,donorClassEntries=691,
        protection=dict(observations=len(observations),uniqueResolvedPaths=len(unique),unchangedExternal=not context_drift,
            allProtectedMeasurementInputsUnchanged=True,nonOwnedContextDrift=[r['path'] for r in context_drift],intentionalOwnedChanges=changed),
        document=rel(DOC),ordinaryRegisteredManifest=None,noBackgroundWritesRemain=True,
        limitations=['Structural only; original text/comments unknown','No JVM verification, runtime/linking, behavior, native/network or visual parity',
                    'No whole-client build or readiness proof','Two initial coordination pins are late-first-read',
                    'Updated owned helper hash timing is qualified; exact versions retained',
                    'PowerShell launcher hash observed after-only; Windows py execution alias bytes unavailable; actual Python interpreter is pinned',
                    'Setup error native stderr bytes unavailable; tool-display text retained',
                    'Pinned .gitignore planning context changed; author/time unknown; before bytes unavailable; all measurement input hashes unchanged',
                    'ABI graph excludes implementation Code and recursive annotation-value graph; actual compiler closure measured'],
        historicalFailuresRetried=False,activePeerFilesRead=False,gitUsed=False,delegationUsed=False,downloads=False,
        networkCalls=False,authenticationActions=False,clientClassesExecuted=False)
    save(HERE/'result.json',result)
    # Validate all owned durable payloads, checked ZIPs and final closure before sealing.
    checked=[]
    for p in sorted((EV/'archives').glob('*.json')):
        ar=json.loads(p.read_text());archivepath=ROOT/ar['archive'];assert sha(archivepath)==ar['sha256']
        with zipfile.ZipFile(archivepath) as z:
            assert z.testzip() is None
            assert z.namelist()==[x['entry'] for x in ar['entries']]
            for x in ar['entries']:
                b=z.read(x['entry']);assert digest(b)==x['sha256'] and len(b)==x['bytes']
        checked.append(dict(archive=ar['archive'],entries=len(ar['entries']),readback=True))
    assert DOC.is_file() and (HERE/'RESULT.md').is_file()
    save(EV/'terminal-validation.json',dict(validatedAtUtc=now(),archives=checked,strictReportsLossless=True,
        completeOriginalAndEmittedSingletonUnits=2,actualCompilerSourceEqualSavedSource=True,
        allFinalUnclippedDifferencesEmpty=True,allExternalProtectedInputsUnchanged=not context_drift,
        allProtectedMeasurementInputsUnchanged=True,disclosedNonOwnedContextDrift=[r['path'] for r in context_drift],
        noPendingBackgroundJobs=True,writeBoundary='Only terminal inventory write remains after this file.'))
    # LAST owned write. Include all candidate artifacts + matching doc + every ignored build file.
    files=[]
    paths=sorted([p for p in HERE.rglob('*') if p.is_file()]+[DOC]+[p for p in BUILD.rglob('*') if p.is_file()],key=lambda p:rel(p))
    assert len(paths)==len({str(p.resolve()).casefold() for p in paths})
    for p in paths:
        files.append(dict(path=rel(p),resolvedPath=str(p.resolve()),sha256=sha(p),bytes=p.stat().st_size,
                          category='ephemeral-build-archived-or-copied' if BUILD in p.parents else 'durable'))
    inventory=dict(schema='network-rules-v9-terminal-inventory-v1',sealedAtUtc=now(),excludesOnly=rel(HERE/'inventory.json'),
        artifactCount=len(files),durableArtifactCount=sum(r['category']=='durable' for r in files),
        ephemeralBuildArtifactCount=sum(r['category']!='durable' for r in files),files=files,
        noRemainingBackgroundWrites=True,terminalInventoryIsLastOwnedWrite=True)
    save(HERE/'inventory.json',inventory)
    print(json.dumps(dict(status='SEALED',measuredUnion=2,ordinary=1,adapted=1,completeSourceUnits=2,
        materialHypotheses=1,nativeMeasurementInvocations=6,artifactCount=len(files),
        durableArtifactCount=inventory['durableArtifactCount'],ephemeralBuildArtifactCount=inventory['ephemeralBuildArtifactCount'],
        inventory=rel(HERE/'inventory.json'),inventorySha256=sha(HERE/'inventory.json'),
        protectedObservations=len(observations),uniqueProtectedResolvedWindowsPaths=len(unique))),flush=True)

if __name__=='__main__':main()
