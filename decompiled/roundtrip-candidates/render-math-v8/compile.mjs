import fs from 'node:fs';
import {S,B,E,JDK,pin,readj,json,write,files,zipWrite,classInfo,sha,hash,run,now} from './workbench.mjs';
const h=process.argv[2];if(!['h1','h2','h3'].includes(h))throw Error('Unknown allocated hypothesis');
const spec=readj(E+'/'+h+'-spec.json'),sel=readj(S+'/selection.json').units.filter(x=>x.hypothesis===h);
for(const s of spec.sourceUnits)if(hash(s.path)!==s.sha256)throw Error('Source changed since hypothesis registered');
for(const s of spec.dependencies)if(hash(s.path)!==s.sha256)throw Error('Dependency changed');
pin(spec.actualArgfile,'actual native javac argfile','before target compiler execution');
const output=B+'/'+h+'/classes';fs.mkdirSync(output,{recursive:true});
if(files(output).length)throw Error('Target output not empty');
const result=run(h+'-javac',JDK+'/bin/javac.exe',['@'+spec.actualArgfile]);
const emitted=files(output).filter(p=>p.endsWith('.class')).map(p=>({entry:p.slice(output.length+1),path:p,sha256:hash(p),bytes:fs.statSync(p).size,info:classInfo(fs.readFileSync(p))}));
json(E+'/'+h+'-emitted-inventory.json',emitted);
json(E+'/'+h+'-raw-classes.zip.json',zipWrite(E+'/'+h+'-raw-classes.zip',files(output).map(p=>[p.slice(output.length+1),fs.readFileSync(p)])));
if(emitted.length){
  run(h+'-strict',JDK+'/bin/java.exe',['-cp',B+'/tools','RecoveredClassVerifier','--original','lunar-original.jar','--recompiled',output,'--output',E+'/'+h+'-strict.json']);
  run(h+'-candidate-javap',JDK+'/bin/javap.exe',['-v','-p','-c','-classpath',output,...emitted.map(x=>x.entry.slice(0,-6).replaceAll('/','.'))]);
}
const report=fs.existsSync(E+'/'+h+'-strict.json')?readj(E+'/'+h+'-strict.json'):null;
const chains=emitted.map(x=>{const u=sel.find(s=>s.originalClosure.some(c=>c.entry===x.entry));return {entry:x.entry,sourceUnit:u?.owner||null,source:u?.source,compilerInput:u?.compilerInput,sourceToCompilerBridge:u?.sourceToCompilerBridge,stages:[{stage:'native javac emission',sha256:x.sha256,archive:E+'/'+h+'-raw-classes.zip',archiveEntry:x.entry},{stage:'final strict input; identity no-op, no post-compiler transform',sha256:x.sha256,byteIdenticalToPrior:true,archive:E+'/'+h+'-raw-classes.zip',archiveEntry:x.entry}],candidatePreservedAcrossOracle:hash(x.path)===x.sha256,strictResult:report?.results.find(r=>r.entry===x.entry)||null,classification:result.exit===0&&report?.selected_scope_matches?'ordinary':'not accepted from failed full scope'};});
if(chains.some(x=>!x.candidatePreservedAcrossOracle))throw Error('Oracle altered candidate');
const originalClosure=sel.flatMap(x=>x.originalClosure.map(c=>c.entry)).sort(),actual=emitted.map(x=>x.entry).sort();
json(E+'/'+h+'-class-stage-chains.json',chains);
json(E+'/'+h+'-outcome.json',{completedUtc:now(),compilerExit:result.exit,strictScopeMatches:report?.selected_scope_matches||false,emittedClasses:emitted.length,expectedOriginalClosure:originalClosure,actualEmittedClosure:actual,missingOriginalClosure:originalClosure.filter(x=>!actual.includes(x)),unexpectedOutput:actual.filter(x=>!originalClosure.includes(x)),allEmissionsCompared:report?emitted.length===report.results.length:emitted.length===0,sourceUnits:sel.length,acceptedOrdinary:result.exit===0&&report?.selected_scope_matches?emitted.length:0,acceptedAdapted:0,bytecodeTransformInvocations:0});
console.log(JSON.stringify(readj(E+'/'+h+'-outcome.json')));
