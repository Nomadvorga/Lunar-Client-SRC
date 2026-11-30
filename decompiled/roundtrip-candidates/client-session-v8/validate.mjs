import fs from 'node:fs';
import path from 'node:path';
import assert from 'node:assert/strict';
import {root, scope, evidence, save, sha, digest, label, files, now} from './workflow.mjs';
import {original, oracle, wanted, zipRead, classInfo, javac} from './prepare.mjs';

const checks=[];
function check(condition,description){assert(condition,description);checks.push(description);}
const read=p=>JSON.parse(fs.readFileSync(p));
const selection=read(path.join(scope,'selection.json'));
const indexPath=path.join(root,'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const baseline=read(indexPath),originalJar=zipRead(original);
const holders=read(path.join(root,'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json')).results.map(r=>r.entry);
check(baseline.classes.length===449&&holders.length===92,'Frozen 449 union and exact 92 historical holders retained');
check(sha(original)==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Original archive matches frozen SHA');
check(sha(oracle)==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','Unchanged strict oracle matches frozen SHA');
for(const unit of selection.sources){
  const actual=[...originalJar.keys()].filter(n=>n===unit.entry||n.startsWith(unit.entry.slice(0,-6)+'$')&&n.endsWith('.class')).sort();
  check(JSON.stringify(actual)===JSON.stringify(unit.closure.map(c=>c.entry).sort()),'Full original nested closure: '+unit.entry);
  for(const c of unit.closure){
    check(!baseline.classes.some(b=>b.entry===c.entry)&&!holders.includes(c.entry),'No frozen or historical holder duplicate: '+c.entry);
    check(digest(originalJar.get(c.entry)())===c.originalSha256,'Original selected class hash: '+c.entry);
  }
}
const trials=['01-raw','02-source-branch'].map(id=>({id,dir:path.join(evidence,'trials',id)}));
const archiveRows=[];
function verifyArchive(p){
  const map=zipRead(p),inventory=read(p.replace(/\.[^./\\]+$/,'')+'.inventory.json');
  check(sha(p)===inventory.sha256,'Archive container SHA: '+label(p));
  check(map.size===inventory.entries.length,'Archive entry count: '+label(p));
  for(const r of inventory.entries){
    const b=map.get(r.entry)();
    check(digest(b)===r.sha256&&b.length===r.bytes,'Exact archive entry readback: '+label(p)+'!'+r.entry);
    if(r.entry.endsWith('.class'))check(classInfo(b).owner+'.class'===r.entry,'Declared archive owner: '+label(p)+'!'+r.entry);
  }
  archiveRows.push({path:label(p),sha256:sha(p),entries:inventory.entries.length,checkedReadback:true});
  return {map,inventory};
}
for(const p of files(scope).filter(p=>p.endsWith('.zip')||p.endsWith('.jar')))verifyArchive(p);
const results=[];
for(const {id,dir} of trials){
  const spec=read(path.join(dir,'spec.json')),outcome=read(path.join(dir,'outcome.json')),report=read(path.join(dir,'strict.json'));
  const command=read(path.join(dir,'compile/command.json')),strictCommand=read(path.join(dir,'strict/command.json'));
  check(command.numericExit===0&&outcome.successfulCompilerScope,'Successful complete compiler scope: '+id);
  check(report.selected===2&&report.results.length===2&&outcome.archive.entries.length===2,'Every emitted class selected by strict oracle: '+id);
  check(strictCommand.numericExit===1&&report.matched===0&&report.mismatched===2&&report.unresolved===0,'Retained full strict failure, zero accepted raw matches: '+id);
  for(const source of spec.sourceRows){
    const p=path.join(root,source.compilerInput);
    check(sha(p)===source.compilerInputSha256&&source.currentSourceSha256===source.compilerInputSha256,'Actual source/compiler input binding: '+id+' '+source.entry);
    check(command.argv.includes(p),'Actual javac argv includes source snapshot: '+id+' '+source.entry);
  }
  const map=zipRead(path.join(dir,'emitted.zip'));
  for(const r of report.results){
    check(digest(map.get(r.entry)())===r.recompiled_sha256&&digest(originalJar.get(r.entry)())===r.original_sha256,'Strict report/archive/original binding: '+id+' '+r.entry);
  }
  results.push({id,compilerExit:command.numericExit,strictExit:strictCommand.numericExit,selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved});
}
const finalDir=path.join(evidence,'adapt-skin-only'),final=read(path.join(finalDir,'strict.json')),outcome=read(path.join(finalDir,'outcome.json'));
const adapter=read(path.join(finalDir,'report.json')),links=read(path.join(finalDir,'stage-links.json'));
check(outcome.accepted&&outcome.completeClosure&&outcome.strictExit===0&&final.selected===1&&final.matched===1&&final.unresolved===0,'Complete registered adapted subset passes unchanged strict oracle');
check(adapter.original_code_or_frames_consulted===false&&adapter.target_class_loading_or_execution===false,'Candidate-only adapter does not consult original code/frames or load target');
check(adapter.classes.length===1&&adapter.classes[0].only_stackmap_attribute_bytes_and_lengths_changed&&adapter.classes[0].idempotent,'Adapter preservation and idempotence checks pass');
const rawSpec=read(path.join(evidence,'trials/02-source-branch/spec.json'));
const source=rawSpec.sourceRows.find(s=>s.entry===wanted[1]),result=final.results[0];
const accepted={entry:result.entry,pipeline:'adapted',provenance_kind:'manual-command-existing-generic-adaptation',
  original_archive_sha256:sha(original),original_class_sha256:result.original_sha256,candidate_sha256:result.recompiled_sha256,
  source:{path:source.source,sha256:source.currentSourceSha256,rawPath:source.raw,rawSha256:source.rawSha256},
  compilerInput:{path:source.compilerInput,sha256:source.compilerInputSha256,nativeIdentifierBridge:null},
  compilerSpec:{path:label(path.join(evidence,'trials/02-source-branch/spec.json')),sha256:sha(path.join(evidence,'trials/02-source-branch/spec.json'))},
  compilerReceipt:{path:label(path.join(evidence,'trials/02-source-branch/compile/command.json')),sha256:sha(path.join(evidence,'trials/02-source-branch/compile/command.json'))},
  rawStrict:{path:label(path.join(evidence,'trials/02-source-branch/strict.json')),sha256:sha(path.join(evidence,'trials/02-source-branch/strict.json')),status:'MISMATCH'},
  finalStrict:{path:label(path.join(finalDir,'strict.json')),sha256:sha(path.join(finalDir,'strict.json')),result},
  completeSourceClosure:source.closure.map(c=>c.entry),adapterSource:{path:label(path.join(root,'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java')),sha256:sha(path.join(root,'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'))},
  stages:links,ordinary:false};
check(sha(path.join(root,source.source))===source.currentSourceSha256&&source.rawSha256===source.currentSourceSha256,'Accepted source remains identical to raw source snapshot');
check(result.entry===wanted[1]&&result.status==='MATCH','Only skin descriptor accepted; rejected enum cannot enter accepted entries');
const emitted=zipRead(path.join(finalDir,'emitted.zip'));
check(digest(emitted.get(result.entry)())===result.recompiled_sha256,'Final report matches durable adapted class bytes');
save(path.join(scope,'accepted-entries.json'),[accepted]);
const view=read(path.join(evidence,'dependency-view.json')),viewJar=zipRead(path.join(scope,'dependencies/exact-compile-only.jar'));
const donorCache=new Map();
for(const row of view.entries){
  const p=path.resolve(root,row.donor);
  if(!donorCache.has(p))donorCache.set(p,zipRead(p));
  const donor=donorCache.get(p);
  check(sha(p)===row.donorSha256&&digest(donor.get(row.entry)())===row.sha256&&digest(viewJar.get(row.entry)())===row.sha256,'Unchanged exact genuine donor entry: '+row.entry);
  check(!wanted.includes(row.entry)&&![...donor.keys()].some(n=>n.startsWith('META-INF/versions/')&&n.endsWith('/'+row.entry)),'No selected implementation or multi-release ambiguity: '+row.entry);
}
const buildBindings=[
 ['client-session-v8-dependencies','evidence/dependency-setup-01/partial-view.zip'],
 ['client-session-v8-dependencies-02','evidence/dependency-setup-02/partial-view.zip'],
 ['client-session-v8-dependencies-03','dependencies/exact-compile-only.jar'],
 ['client-session-v8-01-raw/classes','evidence/trials/01-raw/emitted.zip'],
 ['client-session-v8-02-source-branch/classes','evidence/trials/02-source-branch/emitted.zip'],
 ['client-session-v8-adapt-skin-only/helper','evidence/adapt-skin-only/helper-outputs.zip'],
 ['client-session-v8-adapt-skin-only/input','evidence/adapt-skin-only/selected-input.zip'],
 ['client-session-v8-adapt-skin-only/classes','evidence/adapt-skin-only/emitted.zip']
];
const buildRows=[];
for(const [relative,archivePath]of buildBindings){
  const dir=path.join(root,'fabric-mod/build',relative),archive=zipRead(path.join(scope,archivePath));
  for(const p of files(dir)){
    const entry=path.relative(dir,p).replaceAll('\\','/'),hash=sha(p);
    check(archive.has(entry)&&digest(archive.get(entry)())===hash,'Ignored working output fully preserved: '+label(p));
    buildRows.push({path:label(p),sha256:hash,bytes:fs.statSync(p).size,classification:'ephemeral-working-output',durableArchive:label(path.join(scope,archivePath)),entry});
  }
}
for(const name of ['input.tsv','report.json']){
  const p=path.join(root,'fabric-mod/build/client-session-v8-adapt-skin-only',name),durable=path.join(finalDir,name);
  check(sha(p)===sha(durable),'Native adapter metadata preserved: '+name);
  buildRows.push({path:label(p),sha256:sha(p),bytes:fs.statSync(p).size,classification:'ephemeral-working-output',durableCopy:label(durable)});
}
const scopeBuildRoots=fs.readdirSync(path.join(root,'fabric-mod/build'),{withFileTypes:true}).filter(d=>d.isDirectory()&&d.name.startsWith('client-session-v8-')).map(d=>path.join(root,'fabric-mod/build',d.name));
const actualBuildFiles=scopeBuildRoots.flatMap(files);
check(actualBuildFiles.length===buildRows.length&&actualBuildFiles.every(p=>buildRows.some(r=>path.resolve(root,r.path)===p)),'Every owned prefixed build file inventoried and durably preserved');
save(path.join(evidence,'build-artifacts.json'),{rows:buildRows,total:buildRows.length,allDurablyPreserved:true});
const records=files(evidence).filter(p=>path.basename(p)==='command.json').map(p=>({path:label(p),sha256:sha(p),...read(p)}));
const native=records.filter(r=>!r.executable.toLowerCase().endsWith('node.exe')),wrappers=records.filter(r=>r.executable.toLowerCase().endsWith('node.exe'));
check(native.length===20&&wrappers.length===5,'Twenty captured native invocations and five captured Node orchestration invocations');
for(const r of records){
  const dir=path.dirname(path.join(root,r.path));
  check(Number.isInteger(r.numericExit),'Numeric exit retained: '+r.path);
  check(sha(path.join(dir,'stdout.log'))===r.stdoutSha256&&sha(path.join(dir,'stderr.log'))===r.stderrSha256,'Exact command stdout/stderr retained: '+r.path);
}
save(path.join(evidence,'command-index.json'),{nativeInvocations:native,orchestrationInvocations:wrappers,
  nativeCounts:{targetCompiler:2,supportHelperCompiler:1,strictOracle:3,adapterSnapshot:1,adapter:1,javap:10,versionQueries:2,total:20},
  priorUnwrappedSetupFailures:[{path:label(path.join(evidence,'setup-failure.md')),numericExit:1,kind:'Python launcher unavailable'},
    {path:label(path.join(evidence,'dependency-setup-01/failure.json')),numericExit:1,kind:'Missing exact dependency supplier'}],
  capturedNodeSetupFailures:wrappers.filter(r=>r.numericExit!==0).map(r=>r.path),
  excludes:'Read-only shell reconnaissance and synchronous evidence pin/archive/validation/seal driver launches are not target compiler invocations.'});
const beforeText=fs.readFileSync(path.join(root,selection.sources[0].raw),'utf8'),afterText=fs.readFileSync(path.join(root,selection.sources[0].source),'utf8');
save(path.join(evidence,'source-patches.json'),[{entry:wanted[0],before:{path:selection.sources[0].raw,sha256:selection.sources[0].rawSha256,text:beforeText},
  after:{path:selection.sources[0].source,sha256:sha(path.join(root,selection.sources[0].source)),text:afterText},
  change:'Insert @Deprecated on MOJANG, justified by original RuntimeVisibleAnnotations',accepted:false,
  failure:'Javac also emits a Deprecated marker attribute absent in the original; no attribute-stripping workaround.'}]);
const summary={purposeDate:'2026-11-30',actualValidationUtc:now(),status:'PASS-BOUNDED-ADAPTED-SUBSET',newOrdinary:0,newAdapted:1,newDistinctClasses:1,
  newAcceptedSourceUnits:1,completeAcceptedUnits:1,mixedAcceptedUnits:0,partialAcceptedUnits:0,
  selectedOwners:2,rejectedCompleteOwners:1,materialTargetCompilerHypotheses:2,optionalFinalSubsetTargetCompilations:0,
  registeredAdaptedSubsetCount:1,ordinaryCoordinatorRegistrations:0,fullStrictComparisons:3,
  results,final:{selected:final.selected,matched:final.matched,mismatched:final.mismatched,unresolved:final.unresolved,reportSha256:sha(path.join(finalDir,'strict.json'))},
  adapter:{changedFrames:adapter.classes[0].changed_frames,prunedSlots:adapter.classes[0].pruned_slots,idempotent:adapter.classes[0].idempotent},
  artifacts:{archives:archiveRows,workingFiles:buildRows.length},nativeInvocations:20,capturedNodeInvocations:5,
  failures:{pythonSetup:1,dependencySetup:2,targetCompiler:0,strictScope:2,adapter:0},
  checks,checkCount:checks.length,noBackgroundProcessesStarted:true,targetClassesLoadedOrExecuted:false};
save(path.join(evidence,'validation.json'),summary);
console.log(JSON.stringify({...summary,checks:undefined,artifacts:undefined,results:undefined}));
