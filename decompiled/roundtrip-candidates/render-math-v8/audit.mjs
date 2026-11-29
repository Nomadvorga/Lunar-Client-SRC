import fs from 'node:fs';
import path from 'node:path';
import {S,B,E,JDK,pin,readj,json,write,files,zipRead,zipWrite,classInfo,sha,hash,now} from './workbench.mjs';
if(fs.existsSync(E+'/preseal-audit.json'))throw Error('Audit already completed');
const selection=readj(S+'/selection.json'),frozen=readj('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const exclusions=new Set(readj(E+'/discovery.json').excluded);
const original=zipRead('lunar-original.jar');
const expectedOriginal='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const expectedOracle='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
if(hash('lunar-original.jar')!==expectedOriginal||hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')!==expectedOracle)throw Error('Frozen protected digest mismatch');
if(frozen.classes.length!==449)throw Error('Frozen index count changed');
const liveBefore=files(B).map(p=>({path:p,sha256:hash(p)}));
const controls=[],sample=fs.readFileSync(B+'/h3/classes/'+selection.units.find(x=>x.hypothesis==='h3').owner+'.class');
for(const [label,b] of [['valid-exact-candidate',sample],['wrong-magic',Buffer.concat([Buffer.alloc(4),sample.subarray(4)])],['truncated-class',sample.subarray(0,sample.length-1)]]){
  let error=null;try{classInfo(b);}catch(e){error=String(e);}
  const reject=label!=='valid-exact-candidate';if(!!error!==reject)throw Error('Class parser control '+label);controls.push({label,expectedReject:reject,rejected:!!error,error});
}
const validPath=E+'/controls/archive-valid.zip',valid=zipWrite(validPath,[['control/One.bin',Buffer.from('unchanged archive control')],['control/Two.bin',Buffer.from('second unchanged control')]]);
const vb=fs.readFileSync(validPath),duplicate=Buffer.from(vb),one=Buffer.from('control/One.bin'),two=Buffer.from('control/Two.bin');let offset=0,replacements=0;
while((offset=duplicate.indexOf(two,offset))!==-1){one.copy(duplicate,offset);offset+=two.length;replacements++;}
if(replacements!==2)throw Error('Duplicate fixture did not update local and central names');
write(E+'/controls/archive-duplicate.zip',duplicate);
const corrupt=Buffer.from(vb),dataStart=30+corrupt.readUInt16LE(26)+corrupt.readUInt16LE(28);corrupt[dataStart]^=1;write(E+'/controls/archive-crc-corrupt.zip',corrupt);
for(const name of ['archive-duplicate','archive-crc-corrupt']){
  let error=null;try{zipRead(E+'/controls/'+name+'.zip',false);}catch(e){error=String(e);}if(!error)throw Error('ZIP negative control accepted '+name);controls.push({label:name,expectedReject:true,rejected:true,error,fixture:E+'/controls/'+name+'.zip',fixtureSha256:hash(E+'/controls/'+name+'.zip')});
}
json(E+'/offline-helper-controls.json',{controls,validArchive:valid,allPassed:true,syntheticClientClassesCreated:false,candidateBytesChanged:false});
const preservation=[],stageRows=[],outcomes=[],accepted=[];
for(const h of ['h1','h2','h3']){
  const report=readj(E+'/'+h+'-strict.json'),outcome=readj(E+'/'+h+'-outcome.json'),spec=readj(E+'/'+h+'-spec.json'),emitted=readj(E+'/'+h+'-emitted-inventory.json'),archive=zipRead(E+'/'+h+'-raw-classes.zip',false);
  const scopeUnits=selection.units.filter(x=>x.hypothesis===h);
  if(report.original_jar_sha256!==expectedOriginal||report.policy!=='resolved-class-structure-v1'||report.target_classes_loaded_or_executed!==false)throw Error('Strict report provenance');
  if(archive.size!==emitted.length||report.results.length!==emitted.length||!outcome.allEmissionsCompared||outcome.missingOriginalClosure.length||outcome.unexpectedOutput.length)throw Error('Incomplete class closure');
  for(const dep of spec.dependencies)if(hash(dep.path)!==dep.sha256)throw Error('Dependency drift');
  for(const u of scopeUnits){
    if(hash(u.source.path)!==u.source.sha256||hash(u.compilerInput.path)!==u.compilerInput.sha256||u.source.sha256!==u.compilerInput.sha256)throw Error('Source/input bridge drift');
    const jarClosure=[...original.keys()].filter(n=>n===u.owner+'.class'||n.startsWith(u.owner+'$')&&n.endsWith('.class')).sort();
    if(JSON.stringify(jarClosure)!==JSON.stringify(u.originalClosure.map(x=>x.entry).sort()))throw Error('Original nested closure drift');
  }
  for(const c of emitted){
    const bytes=archive.get(c.entry),strict=report.results.find(x=>x.entry===c.entry),unit=scopeUnits.find(u=>u.originalClosure.some(x=>x.entry===c.entry));
    if(!bytes||sha(bytes)!==c.sha256||hash(c.path)!==c.sha256||strict.recompiled_sha256!==c.sha256||sha(original.get(c.entry))!==strict.original_sha256||classInfo(bytes).owner+'.class'!==c.entry)throw Error('Stage/original/report/archive binding mismatch');
    preservation.push({ephemeralBuildPath:c.path,sha256:c.sha256,bytes:c.bytes,durableArchive:E+'/'+h+'-raw-classes.zip',archiveSha256:hash(E+'/'+h+'-raw-classes.zip'),archiveEntry:c.entry,readbackVerified:true});
    const stage={hypothesis:h,entry:c.entry,sourceUnit:unit.owner,source:unit.source,compilerInput:unit.compilerInput,nativeIdentifierBridge:unit.sourceToCompilerBridge,originalSha256:strict.original_sha256,rawJavacSha256:c.sha256,finalStrictInputSha256:c.sha256,postCompilerStage:'identity no-op; no bytes modified',strictStatus:strict.status,compilerExit:outcome.compilerExit,strictExit:readj(E+'/'+h+'-strict-result.json').exit,completeClosure:true,accepted:h==='h3'&&outcome.compilerExit===0&&report.selected_scope_matches,adapted:false,mixedUnit:false,independentlyRecompiledCarry:h==='h3'&&unit.source.sha256===unit.priorSnapshot.sha256};stageRows.push(stage);
    if(stage.accepted){if(exclusions.has(c.entry))throw Error('Accepted frozen overlap');accepted.push({...stage,pipeline:'ordinary',classification:'complete wholly ordinary source unit',candidateArchive:E+'/'+h+'-raw-classes.zip',candidateArchiveSha256:hash(E+'/'+h+'-raw-classes.zip'),candidateArchiveEntry:c.entry,strictReport:E+'/'+h+'-strict.json',strictReportSha256:hash(E+'/'+h+'-strict.json')});}
  }
  outcomes.push({...outcome,hypothesis:h,strictCounts:report.results.reduce((a,r)=>(a[r.status]=(a[r.status]||0)+1,a),{}),strictReportSha256:hash(E+'/'+h+'-strict.json')});
}
const toolArchive=zipRead(E+'/oracle-tool-classes.zip',false);
for(const p of files(B+'/tools')){const entry=p.slice((B+'/tools/').length),bytes=toolArchive.get(entry);if(!bytes||sha(bytes)!==hash(p))throw Error('Tool class archive binding');preservation.push({ephemeralBuildPath:p,sha256:hash(p),bytes:fs.statSync(p).size,durableArchive:E+'/oracle-tool-classes.zip',archiveSha256:hash(E+'/oracle-tool-classes.zip'),archiveEntry:entry,readbackVerified:true});}
const liveAfter=files(B).map(p=>({path:p,sha256:hash(p)}));
if(JSON.stringify(liveBefore)!==JSON.stringify(liveAfter)||liveAfter.some(x=>!preservation.some(y=>y.ephemeralBuildPath===x.path&&y.sha256===x.sha256)))throw Error('Build candidate preservation failure');
json(E+'/build-preservation.json',{completeBuildFiles:liveAfter.length,coveredFiles:preservation.length,allBuildBytesDurablyArchived:true,allCandidatesUnchangedByOracleAndControls:true,rows:preservation});
json(E+'/all-class-stage-bindings.json',stageRows);
json(E+'/accepted-entries.json',{schema:'render-math-v8-accepted-entries-v1',ordinary:accepted.length,adapted:0,entries:accepted});
const measured=files(E).filter(p=>p.endsWith('-result.json')).map(p=>({resultPath:p,...readj(p)})).filter(x=>x.executable&&Array.isArray(x.argv));
if(measured.length!==12||measured.filter(x=>/^h[123]-javac$/.test(x.label)).length!==3)throw Error('Invocation count discrepancy');
for(const m of measured){if(!Number.isInteger(m.exit)||hash(m.stdout.path)!==m.stdout.sha256||hash(m.stderr.path)!==m.stderr.sha256||hash(m.executable)!==m.executableSha256)throw Error('Invocation evidence drift');}
json(E+'/all-measured-invocations.json',measured.sort((a,b)=>a.startUtc.localeCompare(b.startUtc)));
const current=fs.readFileSync(S+'/compile.mjs','utf8'),earlier=current.replace("['h1','h2','h3'].includes(h)","['h1','h2'].includes(h)");
if(current===earlier)throw Error('Wrapper version delta not identified');
write(E+'/workflow-versions/compile-h1-h2-reconstructed.mjs',earlier);
json(E+'/workflow-source-history.json',{compileH1H2:{path:E+'/workflow-versions/compile-h1-h2-reconstructed.mjs',sha256:hash(E+'/workflow-versions/compile-h1-h2-reconstructed.mjs'),timing:'reconstructed after H3 from the exact recorded one-line allowed-hypothesis-list development patch; not a pre-execution source hash'},compileH3:{path:S+'/compile.mjs',sha256:hash(S+'/compile.mjs'),timing:'current inspection after H3; not a pre-execution wrapper-source hash'},note:'Native executable/argv, expanded target argfiles, target source SHA, dependencies and numeric results were preserved separately at each measured subprocess invocation. No failed wrapper process occurred. The six earlier Node orchestration launches were foreground terminal calls; their independent numeric wrapper exits were not separately captured. Twelve measured subprocesses have actual numeric exits.'});
json(E+'/environment.json',{assignmentDate:'2026-11-30',observedUtc:now(),localWallClock:new Date().toString(),timeZone:Intl.DateTimeFormat().resolvedOptions().timeZone,nodeExecutable:process.execPath,nodeVersion:process.version,nodeSha256:hash(process.execPath),platform:process.platform,workingDirectory:process.cwd(),jdkHome:JDK,jdkVersionLog:E+'/jdk17-version.stderr.log',timeNote:'Assignment/report date is 2026-11-30. All UTC timestamps preserve the actual machine clock and may carry the preceding UTC date.',targetExecution:false,backgroundProcessesStarted:0});
const unitVersions=new Set(selection.units.map(x=>x.owner+'\0'+x.source.sha256));
const summary={schema:'render-math-v8-result-v1',assignment:'original cycle-eight agent10/15',date:'2026-11-30',frozenCommit:'f6236bd3d781cfab851946397d3eccfc41320677',baseline:{ordinary:251,adapted:198,union:449,historical92SeparatelyExcluded:92},gains:{newDistinctOrdinaryClasses:accepted.length,newDistinctAdaptedClasses:0,newDistinctMainJarClasses:accepted.length,newCompleteSourceUnits:accepted.length,newCompleteWhollyOrdinarySourceUnits:accepted.length,newCompleteAdaptedSourceUnits:0,newMixedUnits:0,newPartialUnits:0,acceptedSelectedTypeAliases:0},attempted:{distinctLexicalUnits:new Set(selection.units.map(x=>x.owner)).size,sourceSnapshots:selection.units.length,distinctSourceByteVersions:unitVersions.size,targetCompilerHypotheses:3,optionalRegisteredSubsetCompilations:0,emittedTargetClassVersions:stageRows.length,distinctEmittedTargetBytes:new Set(stageRows.map(x=>x.rawJavacSha256)).size,failedCompilerScopes:0,failedStrictScopes:2,individuallyMatchedButNotAcceptedFromFailedStrictScope:1,independentlyRecompiledMatrixInterfaceCarries:1},measuredInvocationCounts:{total:12,targetJavac:3,oracleToolJavac:1,strictOracle:3,javap:4,jdkVersion:1,bytecodeTransforms:0,runtimeClientMethods:0,finiteInterpreterFixtures:0},outcomes,acceptedEntries:accepted,ordinaryProvenance:'manual-command strict measurements; no genuine coordinator run and no ordinary manifest created',sourceRepairs:'Three explicit Object[] casts removed from complete native H3 source snapshots; compiler inputs byte-identical to source snapshots; no type aliases or bytecode adaptation',retainedFailures:'H1 1 MATCH / 2 MISMATCH due to explicit widening casts; H2 2 MISMATCH due to stack-map liveness and reset chained-assignment facts; no retry or transformation of H2',sourceAndCompilerBridge:'native Java identity at every measured source version; raw CFR and repaired H3 authored sources explicitly distinct',limitations:['resolved-class-structure-v1 parity only','not original-source identity, byte equality, JVM verification, linking/runtime, behavior, client integration or pixel/math parity','strict reports retain full original-only arrays and unchanged oracle truncation policy; full selected javap evidence retained','helper wrapper-source version pins are current/reconstructed, not retrospectively pre-execution; measured native compiler/oracle processes have actual numeric exits, argv and preserved output'],backgroundMutationsRemaining:false};
if(accepted.length!==3)throw Error('Unexpected final gain');
json(S+'/RESULT.json',summary);
json(E+'/preseal-audit.json',{timeUtc:now(),allPassed:true,baselineAndHistoricalOverlap:[],sourceClosuresComplete:true,allEightEmissionsPreservedAndCompared:true,allMeasuredNumericExitsPreserved:true,selectedSourceShaEqualsCompilerInputSha:true,postCompilerTransforms:0,newControlsPassed:controls.length+readj(E+'/dependency-guard-controls.json').controls.length,allBuildArtifactsDurablyArchived:true,acceptedOrdinary:accepted.length,acceptedAdapted:0,acceptedSourceUnits:accepted.length,noBackgroundMutations:true});
console.log(JSON.stringify({acceptedOrdinary:accepted.length,acceptedAdapted:0,acceptedUnits:accepted.length,allMeasuredInvocations:measured.length,archiveCoveredBuildFiles:preservation.length,readyForSeal:true}));
