import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,write,walk,run,sha,now} from './evidence-lib.mjs';
import {archive,metadata} from './archive.mjs';
export const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const context=JSON.parse(fs.readFileSync(own+'/evidence/helper-context.json','utf8'));
const deps=JSON.parse(fs.readFileSync(own+'/evidence/compile-dependencies.json','utf8'));
const toolsCp=[build+'/tools',...context.orderedClasspath].join(path.delimiter);
export function inventory(dir){if(!fs.existsSync(dir))return [];return walk(dir).filter(p=>p.endsWith('.class')).sort().map(p=>{const b=fs.readFileSync(p);return {entry:path.relative(dir,p).replaceAll('\\','/'),sha256:sha(b),bytes:b.length,metadata:metadata(b)};});}
function saveStage(id,name,dir){const inv=inventory(dir);const a=archive(own+'/evidence/'+id+'/'+name+'.jar',inv.map(r=>({name:r.entry,bytes:fs.readFileSync(dir+'/'+r.entry)})));json(own+'/evidence/'+id+'/'+name+'-classes.json',{classRoot:dir,completeEmittedClasses:inv,archive:a});return {name,classRoot:dir,inventory:inv,archive:a};}
export function strict(id,stage,dir){const out=own+'/evidence/'+id+'/strict-'+stage+'.json';pin(root+'/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','unchanged oracle before gate','before-execution');const receipt=run(id+'-strict-'+stage,jdk+'/bin/java.exe',['-Xmx768m','-cp',build+'/tools','RecoveredClassVerifier','--original',own+'/evidence/original-compile-selected.jar','--recompiled',dir,'--output',out],'oracle');if(!fs.existsSync(out))throw Error('Missing strict result');const report=JSON.parse(fs.readFileSync(out,'utf8'));const inv=inventory(dir);if(report.selected!==inv.length||report.results.length!==inv.length)throw Error('Strict inventory mismatch');return {path:out,sha256:sha(fs.readFileSync(out)),exitCode:receipt.exitCode,report};}
export function compile(id,sources,registration){
  if(fs.existsSync(build+'/'+id))throw Error('Refuse trial replay');const tb=build+'/'+id;fs.mkdirSync(tb+'/raw',{recursive:true});const bridge=[];
  for(const s of sources){const b=pin(s.candidateSource,id+' candidate source before actual compiler input');const target=own+'/compiler-input/'+id+'/'+s.owner+'.java';write(target,b);pin(target,id+' actual compiler input','before-execution');bridge.push({owner:s.owner,rawSource:s.source,rawSourceSha256:s.sourceSha256,candidateSource:s.candidateSource,candidateSourceSha256:sha(b),actualCompilerInput:target,actualCompilerInputSha256:sha(b),identifierBridge:'identity',patches:s.repairs??[],allExpectedEmissions:s.closure.map(c=>c.entry)});}
  for(const d of deps.orderedClasspath)pin(d,id+' exact target lookup view','before-execution');pin(registration,id+' preregistered hypothesis','before-execution');
  const argv=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',deps.orderedClasspath.join(path.delimiter),'-sourcepath',build+'/empty-sourcepath','-d',tb+'/raw',...bridge.map(b=>b.actualCompilerInput)];
  json(own+'/evidence/'+id+'/compiler-input-bridge.json',{registeredHypothesis:registration,registrationSha256:sha(fs.readFileSync(registration)),sources:bridge,orderedClasspath:deps.orderedClasspath,argv,argfiles:[],originalSelectedImplementationsExcluded:true,allSourceInputsExplicit:true});
  const receipt=run(id+'-compile',jdk+'/bin/javac.exe',argv,'target-compiler');const raw=saveStage(id,'raw',tb+'/raw'),expected=sources.flatMap(s=>s.closure.map(c=>c.entry)).sort(),actual=raw.inventory.map(c=>c.entry).sort();
  const closure={compileExit:receipt.exitCode,expected,actual,missing:expected.filter(x=>!actual.includes(x)),unexpected:actual.filter(x=>!expected.includes(x)),sources:bridge};json(own+'/evidence/'+id+'/source-closure.json',closure);
  const rawStrict=actual.length?strict(id,'raw',tb+'/raw'):null;
  const result={id,compileReceipt:receipt,closure,stages:[raw],rawStrict};json(own+'/evidence/'+id+'/compile-result.json',result);return result;
}
export function adapt(id,compileResult){
  const tb=build+'/'+id,ev=own+'/evidence/'+id,stages=[...compileResult.stages],base=compileResult.stages[0];
  if(!base.inventory.length)throw Error('No emitted classes');
  // No type aliases are needed. Record a complete identity inventory, without a fictitious native namespace transform.
  json(ev+'/namespace-noop.json',{stage:'namespace',status:'NOOP',reason:'Selected sources and all dependencies already use original JVM owners. No temporary namespace or visibility view is needed.',classes:base.inventory.map(c=>({entry:c.entry,inputSha256:c.sha256,outputSha256:c.sha256,byteIdentical:true})),nativeTransformInvoked:false});
  stages.push({name:'namespace',status:'NOOP',classRoot:base.classRoot,inventory:base.inventory,archive:base.archive,audit:ev+'/namespace-noop.json'});
  const names='synthetic-method-names-v1\n'+base.inventory.map(c=>'class\t'+c.metadata.owner+'\t'+c.sha256).join('\n')+'\n';write(ev+'/synthetic-names.tsv',names);pin(ev+'/synthetic-names.tsv',id+' no-op synthetic specification','before-execution');
  const nr=run(id+'-synthetic-names',jdk+'/bin/java.exe',['-Xmx768m','-cp',toolsCp,'RestoreSyntheticMethodNames',base.classRoot,ev+'/synthetic-names.tsv',tb+'/names',ev+'/synthetic-names-audit.json'],'transform-synthetic-names');
  if(nr.exitCode!==0){json(ev+'/stage-failure.json',{stage:'synthetic-names',exitCode:nr.exitCode});return {stages,failed:'synthetic-names'};}
  const named=saveStage(id,'names',tb+'/names');stages.push({...named,status:'NOOP_RULES_NATIVE_AUDIT',nativeExit:nr.exitCode,audit:ev+'/synthetic-names-audit.json'});
  const field='captured-field-names-v1\n'+named.inventory.map(c=>'class\t'+c.metadata.owner+'\t'+c.sha256).join('\n')+'\n';write(ev+'/captured-fields.tsv',field);pin(ev+'/captured-fields.tsv',id+' no-op capture specification','before-execution');
  const fr=run(id+'-captured-fields',jdk+'/bin/java.exe',['-Xmx768m','-cp',toolsCp,'RestoreCapturedFieldNames',named.classRoot,ev+'/captured-fields.tsv',tb+'/fields',ev+'/captured-fields-audit.json'],'transform-captured-fields');
  if(fr.exitCode!==0){json(ev+'/stage-failure.json',{stage:'captured-fields',exitCode:fr.exitCode});return {stages,failed:'captured-fields'};}
  const fields=saveStage(id,'fields',tb+'/fields');stages.push({...fields,status:'NOOP_RULES_NATIVE_AUDIT',nativeExit:fr.exitCode,audit:ev+'/captured-fields-audit.json'});
  const preFrame=strict(id,'names-fields',fields.classRoot);
  const sr=run(id+'-frame-snapshot',jdk+'/bin/java.exe',['-Xmx768m','-cp',toolsCp,'PruneDeadFrameLocals','--snapshot','--input',fields.classRoot,'--report',tb+'/frame-input.tsv'],'transform-snapshot');
  if(sr.exitCode!==0)throw Error('Frame snapshot failed');write(ev+'/frame-input.tsv',fs.readFileSync(tb+'/frame-input.tsv'));
  pin(root+'/fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','unchanged candidate-only frame pruner','before-execution');
  const pr=run(id+'-prune-frames',jdk+'/bin/java.exe',['-Xmx768m','-cp',toolsCp,'PruneDeadFrameLocals','--input',fields.classRoot,'--expect-input',tb+'/frame-input.tsv','--source',root+'/fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','--encoding','compact','--output',tb+'/frames','--report',tb+'/frame-report.json'],'transform-frame-pruner');
  if(fs.existsSync(tb+'/frame-report.json'))write(ev+'/frame-report.json',fs.readFileSync(tb+'/frame-report.json'));
  const frames=saveStage(id,'frames',tb+'/frames');stages.push({...frames,status:pr.exitCode===0?'NATIVE_AUDITED':'REJECTED',nativeExit:pr.exitCode,audit:ev+'/frame-report.json'});
  const finalStrict=frames.inventory.length?strict(id,'final',frames.classRoot):null;
  const result={id,compileExit:compileResult.compileReceipt.exitCode,stages,preFrame,finalStrict,frameExit:pr.exitCode,failed:pr.exitCode===0?null:'frames',allClassesAccounted:frames.inventory.length===fields.inventory.length};json(ev+'/adapted-result.json',result);return result;
}
if(process.argv[2]==='trial01'){const sel=JSON.parse(fs.readFileSync(own+'/compile-selection.json','utf8'));const c=compile('trial01',sel.sources,own+'/hypothesis-trial01.json');const a=adapt('trial01',c);console.log(JSON.stringify({compilerExit:c.compileReceipt.exitCode,emitted:c.closure.actual.length,raw:c.rawStrict?.report.results.map(r=>({entry:r.entry,status:r.status,differences:r.differences})),frameExit:a.frameExit,final:a.finalStrict?.report.results.map(r=>({entry:r.entry,status:r.status,differences:r.differences}))},null,2));}
