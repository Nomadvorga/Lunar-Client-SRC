"""Seal only complete successful independently measured source units; no native replay."""
import recover as w
from pathlib import Path
import json,zipfile,sys,collections,shutil
O,E,B,R=w.OWN,w.EV,w.BUILD,w.ROOT
def main(label):
 assert not (O/'inventory.json').exists()
 selected=w.rows();finalstage='inverse';out=B/('trial-'+label)/'inverse/classes';report=E/('trial-'+label+'-inverse.strict-full.json')
 full=json.loads(report.read_text());compiler=json.loads((E/'commands'/('trial-'+label+'-compile.json')).read_text());assert compiler['exitCode']==0
 assert full['matched']==full['selected']==len(w.emitted(out)) and full['mismatched']==full['unresolved']==full.get('original_missing',0)==0
 expected={c['entry'] for r in selected for c in r['closure']}
 assert expected=={x['entry'] for x in full['results']}=={x['entry'] for x in w.emitted(out)}
 # Archive all ignored build artifacts before any seal. Every file has expanded member identity/readback.
 archive=O/'artifacts/build-snapshot.zip';archive.parent.mkdir(exist_ok=True);allbuild=[]
 with zipfile.ZipFile(archive,'x',compression=zipfile.ZIP_DEFLATED,compresslevel=6) as z:
  for p in sorted(B.rglob('*')):
   if p.is_file():
    name=p.relative_to(B).as_posix();data=p.read_bytes();z.writestr(name,data);allbuild.append(dict(member=name,sha256=w.sha(data),length=len(data),originalBuildPath=str(p)))
 with zipfile.ZipFile(archive) as z:
  assert set(z.namelist())=={r['member'] for r in allbuild}
  assert all(w.sha(z.read(r['member']))==r['sha256'] for r in allbuild)
 w.save(E/'build-archive.json',dict(archive=w.rec(archive),entries=allbuild,readbackVerified=True,includesEveryBuildFile=True))
 stageRows=[]
 for trialdir in sorted(B.glob('trial-*')):
  for name,path in [('raw',trialdir/'raw'),('inverse',trialdir/'inverse/classes'),('named',trialdir/'named'),('pruned',trialdir/'pruned')]:
   if path.exists():
    inv=w.emitted(path);jar=O/'artifacts'/(trialdir.name+'-'+name+'.jar')
    with zipfile.ZipFile(jar,'x',compression=zipfile.ZIP_DEFLATED) as z:
     for item in inv:z.writestr(item['entry'],Path(item['path']).read_bytes())
    with zipfile.ZipFile(jar) as z:
     assert set(z.namelist())=={x['entry'] for x in inv};assert all(w.sha(z.read(x['entry']))==x['sha256'] for x in inv)
    stageRows.append(dict(trial=trialdir.name,stage=name,archive=w.rec(jar),entries=inv,completeEmission=True,readbackVerified=True))
 w.save(E/'stage-archives.json',stageRows)
 acceptedjar=O/'accepted/classes.jar';acceptedjar.parent.mkdir(exist_ok=True);accepted=[];hyp=json.loads((E/('trial-'+label)/'hypothesis.json').read_text());sourceByOwner={s['path'].replace('\\','/').split('/sources-')[-1].split('/',1)[-1][:-5]:s for s in hyp['sources']}
 with zipfile.ZipFile(acceptedjar,'x',compression=zipfile.ZIP_DEFLATED) as z:
  for row in selected:
   compilerSource=next(s for s in hyp['sources'] if s['path'].replace('\\','/').endswith(row['owner']+'.java'))
   for item in row['closure']:
    n=item['entry'];data=(out/n).read_bytes();z.writestr(n,data);stages=[]
    for stage,path in [('raw',B/('trial-'+label)/'raw'),('inverse',out)]:
     stages.append(dict(stage=stage,sha256=w.sha((path/n).read_bytes()),archive='artifacts/trial-'+label+'-'+stage+'.jar',member=n))
    rawreport=json.loads((E/('trial-'+label+'-raw.strict-full.json')).read_text());rawrow=next(r for r in rawreport['results'] if r['entry']==n);pipeline='ordinary' if rawrow['status']=='MATCH' else 'adapted'
    snapshot=O/'accepted-source'/(row['owner']+'.java');snapshot.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(compilerSource['path'],snapshot)
    accepted.append(dict(entry=n,module=row['module'],owner=row['owner'],pipeline=pipeline,original_archive_sha256=w.rec(R/'lunar-original.jar')['sha256'],original_class_sha256=item['sha256'],candidate_sha256=w.sha(data),source=w.rec(snapshot),upstream_source=row['source'],actual_compiler_source=compilerSource,compiler_input_snapshot=w.rec(E/('trial-'+label)/'compiler-inputs'/(row['owner']+'.java')),source_unit_closure=row['closure'],complete_source_unit=True,archive='accepted/classes.jar',member=n,stages=stages,finalStage=finalstage,syntheticNameTransform='unneeded: zero synthetic method differences',frameTransform='unneeded: namespace inverse already complete MATCH',strict_report=w.rec(report),compiler_receipt=w.rec(E/'commands'/('trial-'+label+'-compile.json'))))
 with zipfile.ZipFile(acceptedjar) as z:assert all(w.sha(z.read(r['entry']))==r['candidate_sha256'] for r in accepted)
 w.save(O/'accepted-classes.json',dict(schema='hud-modules-v10-complete-class-proposal-v1',classes=accepted,sourceUnits=len(selected),newOrdinary=sum(r['pipeline']=='ordinary' for r in accepted),newAdapted=sum(r['pipeline']=='adapted' for r in accepted),coordinatorAdmissionPending=True))
 commands=[json.loads(p.read_text()) for p in sorted((E/'commands').glob('*.json'))];roles=collections.Counter(c['role'] for c in commands);w.save(E/'invocation-inventory.json',dict(nativeInvocations=commands,countsByRole=dict(roles),nativeInvocationCount=len(commands),scope='Managed JDK children only; orchestration/read-only tool calls are separate. Actual numeric exits and full streams retained.'))
 # Recheck every consumed protected path. This is current endpoint evidence, never historical timing proof.
 observations=[json.loads(s) for s in (E/'pins.jsonl').read_text().splitlines()];by={}
 for r in observations:by.setdefault(r['path'].casefold(),[]).append(r)
 protected=[]
 for key,rs in sorted(by.items()):
  p=Path(rs[0]['path']);current=w.rec(p);hashes={r['sha256'] for r in rs};protected.append(dict(path=str(p),observations=rs,current=current,allObservedHashes=sorted(hashes),unchangedAgainstAllObservations=len(hashes)==1 and current['sha256'] in hashes))
 external=[r for r in protected if not Path(r['path']).is_relative_to(O) and not Path(r['path']).is_relative_to(B)]
 exceptions=[r for r in external if not r['unchangedAgainstAllObservations']]
 w.save(O/'protected-hashes.json',dict(observedUtc=w.now(),uniquePaths=len(protected),observationCount=len(observations),paths=protected,externalExceptions=exceptions,qualifications=['Coordination, prior notes, inventory, earlier source previews and specified sealed reference files were read before durable pins; marked after-first-read.','Python executable is after-first-use environment evidence.','Endpoint equality cannot reconstruct protection before first read; build helper binaries are retained exact compilation output, not claimed before-use protected inputs.','Raw-source previews of Lighting/Inventory Mod/PVP Info were read only and not selected or compiled; their first-read hashes were not recorded.'],allExplicitNativeInputsEndpointStable=not exceptions))
 reports=[]
 for p in sorted(E.glob('*.strict-full.json')):
  d=json.loads(p.read_text());reports.append(dict(path=p.name,**{k:d.get(k) for k in ['selected','matched','mismatched','unresolved','original_missing']}))
 result=dict(scope='hud-modules-v10',worker='09/15',newOrdinary=sum(r['pipeline']=='ordinary' for r in accepted),newAdapted=sum(r['pipeline']=='adapted' for r in accepted),newClasses=len(accepted),completeSourceUnits=len(selected),modules=[r['module'] for r in selected],baselineAtLaunch=dict(ordinary=286,adapted=312,union=598),materialTargetHypotheses=sum(c['role']=='material target compiler hypothesis' for c in commands),optionalSubsetCompiles=sum(c['role']=='optional preregistered subset compiler' for c in commands),nativeInvocations=len(commands),nativeNonzero=[dict(label=c['label'],exitCode=c['exitCode']) for c in commands if c['exitCode']],strictReports=reports,externalProtectionExceptions=len(exceptions),coordinatorAdmissionPending=True,wholeClientReadiness='UNKNOWN',validation='unchanged resolved-class-structure-v1 complete selected closure MATCH; full native reports and sources retained',limits=['No original source text identity, JVM/runtime/native/network/render/pixel equivalence or whole-client completion assertion.','Fog stopped before target compilation due to unsupported RuntimeInvisibleTypeAnnotations; Audio Subtitles/Bossbar not retried.','Compiler dependency views contain genuine nonselected original declarations and authenticated exact local suppliers; selected implementations absent.'],noGit=True,noDelegation=True,noDownloads=True,noTargetExecution=True)
 w.save(O/'result.json',result)
 text=f'''# HUD modules v10 — worker 09/15

Sealed proposal: **{result['newOrdinary']} new ordinary classes / {result['newAdapted']} new adapted classes / {result['completeSourceUnits']} complete source units**: {', '.join(result['modules'])}. Coordinator admission remains pending; the launch baseline remains 598 independently admitted identities.

The final complete selected closure passes the unchanged `resolved-class-structure-v1` oracle: {full['matched']} MATCH, zero MISMATCH, zero UNRESOLVED, zero original-missing. Every nested output is included; the selected original closures and complete emitted inventories are explicit. No partial-owner filtering or failed-compiler promotion is allowed. `accepted-classes.json` binds actual compiler inputs, upstream source versions, accepted source snapshots, original/candidate hashes, every stage and strict/native receipts.

The compiler budget used {result['materialTargetHypotheses']} materially justified hypotheses and {result['optionalSubsetCompiles']} preregistered complete subset compiles, within the allowed 3+1. All failed source hypotheses, native diagnostics, numeric exits, immutable driver revisions, full strict reports and full parser-fact differences remain in `evidence/`. `evidence/invocation-inventory.json` records {len(commands)} managed JDK child processes; read-only orchestration calls are not claimed as native measurements. The initial bootstrap missing proposal filename and the Fog unsupported-metadata preflight stop are retained separately. Exact full wrapper tracebacks remain only in session tool responses: a later attempt to copy harness wrapper logs failed because the indicated temporary output path no longer existed (exit 1, retained in `evidence/orchestration-log-retention-failure.json`). Those wrapper streams are not falsely claimed durable. All managed native child streams are durable. No completed measurement was replayed.

Pack Organizer includes its constructor, setting registration, metadata flag and Generated accessor. Its immutable complete owner closure contains one original class and no nested outputs. Color Saturation is excluded: its genuine shader bridge declaration does not declare checked IOException, so javac rejects the real original IOException handler. Full source versions, failed diagnostics, original handler and bridge declaration witnesses are retained in `evidence/color-saturation-blocker.json`; no throws declaration or exception was invented. Genuine setting/event/resource/error/lifecycle declarations are binary dependency boundaries; they are not counted as recovered source units.

Source changes have complete unified diffs and original `javap -p -c -s -v` witnesses. The existing unchanged namespace inverse alone produces final MATCH. Synthetic-name restoration and frame pruning are unnecessary and were not invoked. No original code/frames are grafted, metadata stripped, flags restored or oracle extended. The only compiler lookup visibility adjustment is the genuine preexisting NativeBase public synthetic bridge, never a candidate flag patch. Original selected implementations are excluded from all dependency views. Exact external entry bytes are authenticated against already-local supplier archives, including Sentry. Classpath order and duplicate/selected-owner checks are retained. This is static compilation dependency closure, not runtime dependency closure.

Target javac is installed Adoptium 17.0.19 (`--release 17`, no debug/processing/implicit sources, lambda deduplication disabled). Static tools run installed Java 21.0.11. Every Java/tool process is bounded at 256–512 MiB, javac at 512 MiB. JDK binaries/modules/ct.sym/release and helper/ASM inputs are pinned before first native use; each native call pins its explicitly enumerated compiler, source, configuration and dependency inputs. Tool compilation outputs and every ignored scratch file are retained in `artifacts/build-snapshot.zip` with expanded hashes and readback verification. Every actual raw/inverse emission has its own durable archive and complete inventory, including the incidental Pack Organizer output from failed trial02, which is not used for admission.

Protection endpoint checks report {len(exceptions)} external exceptions. Early mandatory reads/prior notes/inventory/source previews precede durable pins and are explicitly after-first-read evidence; endpoint equality is not historical timing proof. Python is after-first-use environment evidence. See `protected-hashes.json` for every observation and qualification. No active peer tree was scanned. Writes stay in this new candidate tree, matching new document and owned scratch. No Git, delegation, download, shared edit or target/client/native execution occurred.

Fog's complete original owner contains unsupported RuntimeInvisibleTypeAnnotations and was removed before any target compiler. 2D Items remains reserved; Bossbar and Audio Subtitles were not retried. The unchanged original JAR SHA is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; oracle SHA is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

MATCH establishes structural equality under that unchanged policy only. Original text/comments, runtime/behavior/native/network/render/pixel equivalence and whole-client readiness remain unproven. Terminal `inventory.json` hashes all durable owned artifacts and the matching document, excluding itself. No background work or subsequent write remains after seal.
'''
 (O/'RESULT.md').write_text(text,encoding='utf-8');doc=R/'fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v10.md';doc.write_text(text,encoding='utf-8')
 allfiles=[p for p in sorted(O.rglob('*')) if p.is_file() and p.name!='inventory.json']+[doc]
 inv=[dict(path=p.relative_to(R).as_posix(),sha256=w.rec(p)['sha256'],length=p.stat().st_size) for p in allfiles]
 w.save(O/'inventory.json',dict(schema='hud-modules-v10-terminal-inventory-v1',createdUtc=w.now(),files=inv,excludesOnly='self inventory.json',backgroundWritesRemaining=False))
 for r in inv:assert w.rec(R/r['path'])['sha256']==r['sha256']
 print(json.dumps(dict(newOrdinary=result['newOrdinary'],newAdapted=result['newAdapted'],sourceUnits=len(selected),modules=result['modules'],inventorySha256=w.rec(O/'inventory.json')['sha256'],files=len(inv),validation=full['matched'],protectionExceptions=len(exceptions)),indent=2))
if __name__=='__main__':main(sys.argv[1])
