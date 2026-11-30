"""Terminal evidence assembly. Does not repeat any compiler, oracle or adapter."""
import importlib.util, json, sys, zipfile
from pathlib import Path
sys.dont_write_bytecode=True
spec=importlib.util.spec_from_file_location('worker_workflow',Path(__file__).with_name('workflow.py'))
w=importlib.util.module_from_spec(spec);spec.loader.exec_module(w)
ROOT,OWN,BUILD=w.ROOT,w.OWN,w.BUILD
assert not (OWN/'inventory.json').exists(), 'Terminal inventory already exists'
selection=json.loads((OWN/'selection.json').read_text());unit=selection['sourceUnits'][0]
trial=json.loads((OWN/'evidence/hypothesis-1/trial.json').read_text())
final=json.loads((OWN/'evidence/adapted/strict-result.json').read_text())
stage=json.loads((OWN/'evidence/adapted/stage.json').read_text())
pruning=json.loads((OWN/'evidence/adapted/pruning.json').read_text())
preservation=json.loads((OWN/'evidence/adapted/independent-preservation.json').read_text())
assert trial['compiler']['exit']==0 and trial['strict']['exit']==1 and final['command']['exit']==0
assert not trial['missing'] and not trial['extra'] and trial['emittedEntries']==[w.ENTRY]
assert final['summary']==dict(selected=1,matched=1,mismatched=0,unresolved=0,selected_scope_matches=True)
assert final['results'][0]['status']=='MATCH' and not final['results'][0]['differences']
assert all(preservation[x] for x in ['constantPoolBytesUnchanged','instructionsMaximaExceptionTablesUnchanged','allNonStackMapBytesUnchanged'])
assert w.digest((ROOT/unit['source']).read_bytes())==unit['sourceSha256']
assert w.digest((ROOT/trial['sourceSnapshot']['path']).read_bytes())==unit['sourceSha256']
for record in [trial['outputArchive'],stage['archive']]:
    p=ROOT/record['path'];assert w.digest(p.read_bytes())==record['sha256']
    with zipfile.ZipFile(p) as z:
        assert z.namelist()==[w.ENTRY]
        assert w.digest(z.read(w.ENTRY))==record.get('members',record.get('entries'))[0]['sha256']
for suffix in ['decompiled/render-complete/raw/com/lunarclient/apollo/command/type/LunarClientCommand.java','decompiled/render-complete/raw/com/lunarclient/apollo/stats/metadata/ApolloMetadataManager.java','decompiled/roundtrip-candidates/apollo-public-v3/evidence/preparation.json','decompiled/roundtrip-candidates/apollo-common-v8/RESULT.md','decompiled/roundtrip-candidates/apollo-runtime-v8/evidence/adapted/pruning.json']:
    w.pin(ROOT/suffix,'supplemental consumed orientation input','after-read/use-current-only-observation')
commands=[]
for p in sorted((OWN/'evidence').rglob('*.invocation.json')):
    r=json.loads(p.read_text()); assert isinstance(r['exit'],int)
    for name in ['stdout','stderr']:
        s=r[name];assert w.digest((ROOT/s['path']).read_bytes())==s['sha256']
    commands.append(dict(receipt=w.rel(p),receiptSha256=w.digest(p.read_bytes()),**r))
assert len(commands)==10 and sum('compiler.invocation' in r['receipt'] for r in commands)==1
w.save(OWN/'evidence/invocation-inventory.json',dict(children=commands,nativeChildren=10,targetCompilers=1,strictOracleInvocations=2,adapterInvocations=1,snapshotInvocations=1,javapInvocations=3,versionQueries=2,allSynchronous=True,heapsMiB=dict(javac=512,javaTools=512)))
# Preserve every ignored scratch file, including expanded strict JSON and complete emitted stages.
scratch={p.relative_to(BUILD).as_posix():p.read_bytes() for p in BUILD.rglob('*') if p.is_file()}
scratcharchive=w.archive(OWN/'evidence/all-scratch-files.zip',scratch)
w.save(OWN/'evidence/scratch-preservation.json',dict(root=w.rel(BUILD),archive=scratcharchive,allFilesDurablyPreserved=True))
archives=[]
for p in sorted(OWN.rglob('*.zip')):
    with zipfile.ZipFile(p) as z:
        assert len(z.namelist())==len(set(z.namelist())) and z.testzip() is None
        members=[dict(entry=n,sha256=w.digest(z.read(n)),bytes=len(z.read(n))) for n in z.namelist()]
    archives.append(dict(path=w.rel(p),sha256=w.digest(p.read_bytes()),members=members,completeReadback=True))
w.save(OWN/'evidence/archive-readbacks.json',archives)
before=json.loads((OWN/'evidence/protected-before.json').read_text());protected=[];ownedVersions=[]
for r in before:
    p=ROOT/r['path'] if not Path(r['path']).is_absolute() else Path(r['path'])
    after=w.digest(p.read_bytes());record=dict(**r,afterSha256=after,checkedAtUtc=w.now(),unchanged=after==r['sha256'])
    if p.resolve().is_relative_to(OWN):
        record['qualification']='Owned driver/prepared evidence; driver intentionally evolved across saved edit patches. Early driver byte versions were not separately archived; hashes are observations, not historical source archives.'
        ownedVersions.append(record)
    else:
        if r['path'].endswith('/raw/com/lunarclient/apollo/network/NetworkTypes.java'):
            record['qualification']='First interactive source read preceded this pin; before compilation only.'
        assert record['unchanged'],record['path'];protected.append(record)
w.save(OWN/'protected-hashes.json',dict(schema='timing-qualified-protected-hashes-v1',externalInputs=protected,externalCount=len(protected),allExternalPinnedBytesUnchanged=True,ownedObservations=ownedVersions,qualification='Current paired byte checks are not retroactive pre-read guarantees. Mandatory initial reads are labeled after-initial-tool-read. Not an exhaustive loaded operating system/Python/JVM library attestation.',originalArchiveSha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',oracleSha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'))
accepted=dict(entry=w.ENTRY,owner=w.TARGET,pipeline='adapted',classification='manual-adapted-complete-source-unit',original_archive=dict(path='lunar-original.jar',sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',member=w.ENTRY),original_sha256=unit['originalSha256'],source=dict(path=unit['source'],sha256=unit['sourceSha256'],compiler_input_path=unit['compilerInput'],compiler_input_sha256=unit['sourceSha256'],raw_source_path=unit['rawSource'],raw_sha256=unit['rawSha256'],identifier_bridge=None,complete_source_closure=[w.ENTRY]),raw_compiler=dict(archive=trial['outputArchive']['path'],archive_sha256=trial['outputArchive']['sha256'],member=w.ENTRY,sha256=trial['results'][0]['recompiled_sha256'],invocation='decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/hypothesis-1/compiler.invocation.json',exit=0),candidate=dict(archive=stage['archive']['path'],archive_sha256=stage['archive']['sha256'],member=w.ENTRY,sha256=final['results'][0]['recompiled_sha256']),candidate_sha256=final['results'][0]['recompiled_sha256'],strict=dict(policy='resolved-class-structure-v1',status='MATCH',exit=0,full_report='decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/adapted/strict.full.json.gz',full_report_pins='decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/adapted/strict.report-pins.json',invocation='decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/adapted/strict.invocation.json'),dependency_view='decompiled/roundtrip-candidates/apollo-runtime-v10/evidence/declaration-view.json',checks=dict(no_reserved_overlap=True,original_closure_equals_emitted_closure=True,selected_implementations_excluded_from_classpath=True,genuine_dependency_entries=674,source_and_actual_input_identical=True,constant_pool_preserved=True,instructions_maxima_exception_tables_preserved=True,all_non_stackmap_bytes_preserved=True,no_target_execution=True))
w.save(OWN/'accepted-classes.json',dict(schema='apollo-runtime-v10-accepted-classes-v1',ordinary=0,adapted=1,complete_source_units=1,classes=[accepted]))
w.save(OWN/'evidence/source-unit-closure-and-stages.json',dict(sourceUnits=[dict(source=unit['source'],sourceSha256=unit['sourceSha256'],rawSource=unit['rawSource'],rawSha256=unit['rawSha256'],expected=[w.ENTRY],emitted=[w.ENTRY],accepted=[w.ENTRY],missing=[],extra=[],partial=False)],stages=[dict(name='raw-javac',classification='unaccepted',archive=trial['outputArchive'],strictExit=1,differences=trial['results'][0]['differences']),dict(name='namespace',status='NOT_APPLIED',reason='already original namespace'),dict(name='identifier/name bridge',status='NOT_APPLIED',reason='no obfuscated identifier rewrite required'),dict(name='candidate-only dead-local pruning',status='APPLIED',archive=stage['archive'],changedFrames=pruning['classes'][0]['changed_frames'],prunedSlots=pruning['classes'][0]['pruned_slots'],strictExit=0),dict(name='null/metadata/instruction transforms',status='NOT_APPLIED',reason='not needed; no bytes changed outside permitted stack-map lengths/payloads')]))
screen=json.loads((OWN/'evidence/screen.json').read_text());rows=screen['owners'];newrows=[r for r in rows if not r['reserved']]
limitations=['Resolved structural equality only; no raw-byte/source-text identity claim','No JVM verification, target loading/execution, dependency behavior/linkage or network/native/runtime parity claim','No whole-client readiness or coordinator admission/publication claim','Early wrapper tool output was not separately durably captured; exact commands and observed exits retained with timing qualification','Early owned driver versions have observation hashes but were not separately archived']
w.save(OWN/'evidence/setup-and-qualifications.json',dict(topLevelWrappers=[dict(command='py -3 decompiled/roundtrip-candidates/apollo-runtime-v10/workflow.py'+suffix,observedExit=0,timing='tool transcript only; no independent UTC wrapper receipt',stdout='tool transcript; native child streams separately durable') for suffix in ['', ' inspect',' prepare',' trial',' adapt']],unavailableRead=dict(path='decompiled/roundtrip-candidates/apollo-public-v3/evidence/trials/typed-helpers/strict-selected.json',result='tool File not found; no native process/exit',resolution='read real strict.compact.json, no historical measurement replay'),targetCompileFailures=0,rawStrictFailures=1,nativeChildFailures=[dict(receipt='evidence/hypothesis-1/strict.invocation.json',exit=1,reason='eight expected StackMapTable fact differences')],limitations=limitations))
result=dict(schema='apollo-runtime-v10-result-v1',worker='07/15',status='COMPLETE_ADAPTED_PROPOSAL',new_ordinary=0,new_adapted=1,new_distinct=1,complete_source_units=1,wholly_adapted_units=1,wholly_ordinary_units=0,mixed_units=0,partial_units=0,individual_only_units=0,target_hypotheses_executed=1,target_hypothesis_limit=3,optional_subset_compiles=0,native_children=10,compiler_exit=0,raw_strict_exit=1,adapted_strict_exit=0,strict_summary=final['summary'],changed_frames=pruning['classes'][0]['changed_frames'],pruned_slots=pruning['classes'][0]['pruned_slots'],screen=dict(owners=len(rows),unreservedOwners=len(newrows),unreservedClasses=sum(len(r['classes']) for r in newrows),unsupportedOwners=sum(any(c['metadata']['unsupported'] for c in r['classes']) for r in newrows)),accepted_entries=[w.ENTRY],source_sha256=unit['sourceSha256'],original_sha256=unit['originalSha256'],raw_compiler_sha256=trial['results'][0]['recompiled_sha256'],candidate_sha256=final['results'][0]['recompiled_sha256'],protected_external_inputs=len(protected),all_external_pinned_bytes_unchanged=True,scratch_file_count=len(scratch),archive_count=len(archives),background_writers=0,limitations=limitations)
w.save(OWN/'result.json',result)
text=f'''# Apollo runtime v10 — complete NetworkTypes codec helper

Worker 07/15, 2026-11-30. **New ordinary 0; new adapted 1; distinct additions 1; complete source units 1, wholly adapted.** No mixed, partial or individual-only units. Coordinator admission remains separate.

Exact addition: `{w.ENTRY}`. Original closure and complete emitted closure are both exactly this one class. The owner is absent from cycle-index-v8, coordinator admissions-008, ninth-cycle reserved entries and sealed pending selections. Immutable launch baseline remains 598 classes (286 ordinary / 312 adapted); this proposal does not rewrite that baseline.

| Check | Actual result |
| --- | --- |
| Genuine JDK8 target javac | exit 0; exactly one class |
| Full unchanged raw structural comparison | exit 1; one MISMATCH, eight StackMapTable facts |
| Existing uniform compact dead-local adapter | exit 0; 10 changed frames / 10 pruned slots |
| Full unchanged adapted structural comparison | exit 0; selected 1 / MATCH 1 / MISMATCH 0 / UNRESOLVED 0 |
| Independent byte preservation inspection | constant pool, instructions, maxima, exception tables and every non-StackMapTable byte preserved |

Original class SHA-256: `{unit['originalSha256']}`. Raw compiler class SHA-256: `{trial['results'][0]['recompiled_sha256']}`. Accepted adapted SHA-256: `{final['results'][0]['recompiled_sha256']}`. Compiler source SHA-256: `{unit['sourceSha256']}`.

The source preserves the prior type-name disambiguation: remove three colliding imports and qualify four builder declarations. Exact raw, prepared and actual compiler snapshot bytes and unified changes are retained. There is no control-flow edit, invented stub, exception, identifier bridge, namespace transform, metadata strip, original frame/code graft or flag patch. Source repair only resolves CFR API/protobuf name collisions witnessed in original method descriptors and unchanged disassembly. Actual javac input is byte-identical to the prepared source.

A new original-only static reference preflight establishes the local codec supplier graph; genuine local Lombok supplies Generated. The ordered classpath contains one new declaration ZIP with 674 unchanged, hashed donor members. It excludes NetworkTypes and every selected implementation. Exact member/archive hashes, duplicate and multi-release rejection and classpath order are durable. Dependencies supply ABI only; their behavior is not newly verified.

The genuinely new measurement compiles the complete owner under the selected-implementation exclusion, then applies the existing candidate-only dead-local tool, never supplied an original archive. The historical eight-fact failure is only a saved hypothesis witness. Its old compiler, transforms and comparisons were not replayed to reconstruct logs. The one fresh target hypothesis is registered before javac. At most three were permitted; an optional subset is preregistered empty because a single owner has no independent complete subset. No subset compile ran.

The bounded screen inspected {len(rows)} runtime/dispatch owners; {len(newrows)} are unreserved and {result['screen']['unsupportedOwners']} unreserved owners carry unsupported type annotations. WaypointModuleImpl's complete three-class closure stays excluded; its apparently supported anonymous child is not harvested. OptionsImpl/StatusOptionsImpl are adjacent option-domain observations only and were not selected. Known StatsManager/version/bootstrap failures stay carry-only. No Configurate supplier search was repeated.

There are ten native measurement children: one target javac, two strict source-launched unchanged verifiers, one snapshot, one adapter, three static javap invocations and two version queries. Every native command/argv, actual UTC timestamp, numeric exit and complete stdout/stderr is durable. Javac and JVM tools use heaps capped at 512 MiB. Raw and adapted emitted class archives, complete failed/successful JSON (lossless gzip with full original-only lists), stage receipts, native adapter checks and independent preservation evidence remain intact. All {len(scratch)} scratch files are additionally archived with checked complete readback. No output stage is silently dropped.

Protected hashes cover {len(protected)} external files with initial and terminal observations, all unchanged. Initial required documents and previously read sources have explicit late-read timing qualifications. Early owned driver versions evolved and were not separately archived; observed driver hashes do not claim complete historical source-version custody. Early top-level wrapper streams/timestamps were not independently captured; their exact commands/exits are transcript-qualified. One read-only guessed report filename was unavailable; the real compact report was then read. No failed target compilation occurred; the full raw strict failure is retained.

Frozen oracle SHA remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`, policy `resolved-class-structure-v1`. Original JAR SHA remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Handoff: RESULT.md, result.json, accepted-classes.json, protected-hashes.json, selection.json, complete evidence and terminal inventory.json. Matching document: fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v10.md. All children completed synchronously. No background writes remain. No Git, delegation, downloads, shared/historical edits, oracle changes, target loading or target execution occurred. This establishes resolved structural equality only, without original source-text/raw-byte identity, JVM/linkage verification, runtime/network/native behavior, whole-client readiness or publication claims.
'''
(OWN/'RESULT.md').write_text(text,encoding='utf-8')
doc=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v10.md';assert not doc.exists();doc.write_text(text,encoding='utf-8')
w.save(OWN/'evidence/terminal-validation.json',dict(atUtc=w.now(),status='PASS',checks=dict(compilerExitAndFullClosure=True,rawFailurePreserved=True,adaptedFullStrictMatch=True,sourceInputAndSnapshotHashes=True,genuineDependencyMemberHashes=True,selectedOwnerExcluded=True,archiveCompleteReadbacks=True,nativeCommandStreamHashes=True,independentNonFramePreservation=True,externalPairedHashesUnchanged=True,allScratchPreserved=True),backgroundWriters=0,terminalInventoryWillBeWrittenLast=True))
# Final mutation: inventory itself is excluded by definition.
files=sorted([p for p in OWN.rglob('*') if p.is_file()]+[doc])
inventory=dict(schema='apollo-runtime-v10-terminal-inventory-v1',atUtc=w.now(),selfExcluded=True,files=[dict(path=w.rel(p),sha256=w.digest(p.read_bytes()),bytes=p.stat().st_size) for p in files])
w.save(OWN/'inventory.json',inventory)
print(json.dumps(dict(ordinary=0,adapted=1,completeSourceUnits=1,inventorySha256=w.digest((OWN/'inventory.json').read_bytes()),inventoryFiles=len(files),nativeChildren=10,externalProtected=len(protected),status='SEALED'),indent=2))
