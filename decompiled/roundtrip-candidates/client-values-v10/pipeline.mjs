import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,write,walk,sha,run} from './evidence-lib.mjs';
import {metadata,archive} from './archive.mjs';
const ctx=JSON.parse(fs.readFileSync(own+'/evidence/tool-context.json','utf8'));
const sel=JSON.parse(fs.readFileSync(own+'/selection.json','utf8'));
const toolsCp=[build+'/tools',...ctx.orderedClasspath].join(path.delimiter);
export function inventory(dir){return walk(dir).filter(p=>p.endsWith('.class')).sort().map(p=>{const b=fs.readFileSync(p);return {entry:path.relative(dir,p).replaceAll('\\','/'),sha256:sha(b),bytes:b.length,metadata:metadata(b)};});}
export function stage(trial,name,dir){const inv=inventory(dir);const a=archive(own+'/evidence/'+trial+'/'+name+'.jar',inv.map(c=>({name:c.entry,bytes:fs.readFileSync(dir+'/'+c.entry)})));const out={name,classRoot:dir,inventory:inv,archive:a};json(own+'/evidence/'+trial+'/'+name+'-stage.json',out);return out;}
export function strict(trial,name,dir){const out=own+'/evidence/'+trial+'/strict-'+name+'.json';pin(root+'/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','frozen oracle before strict gate');const r=run(trial+'-strict-'+name,ctx.jdk+'/bin/java.exe',['-Xmx512m','-cp',build+'/tools','RecoveredClassVerifier','--original',own+'/evidence/'+trial+'/original-selected.jar','--recompiled',dir,'--output',out],'strict-oracle');if(!fs.existsSync(out))throw Error('No strict report');const report=JSON.parse(fs.readFileSync(out,'utf8'));const actual=inventory(dir);if(report.selected!==actual.length||report.results.length!==actual.length)throw Error('strict closure');return {path:out,sha256:sha(fs.readFileSync(out)),exitCode:r.exitCode,report};}
export function compile(trial){
 const sources=sel.sources.filter(s=>s.trial===trial),dir=build+'/'+trial+'/raw';if(fs.existsSync(dir))throw Error('Refuse compile replay');fs.mkdirSync(dir,{recursive:true});
 const bridge=sources.map(s=>{const bytes=pin(s.candidateSource,'candidate source before actual javac input');const p=own+'/compiler-input/'+trial+'/'+s.owner+'.java';write(p,bytes);pin(p,'actual compiler input before compilation');return {...s,compilerInput:p,compilerInputSha256:sha(bytes),identifierBridge:'identity'};});
 const reg=own+'/hypothesis-'+trial+'.json';pin(reg,'hypothesis registered before compiler');for(const cp of ctx.targetClasspath)pin(cp,'ordered genuine target declaration supplier before compiler');
 const args=['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',ctx.targetClasspath.join(path.delimiter),'-sourcepath',build+'/empty-sourcepath','-d',dir,...bridge.map(s=>s.compilerInput)];
 json(own+'/evidence/'+trial+'/compiler-input-bridge.json',{sources:bridge,orderedClasspath:ctx.targetClasspath,sourcepath:build+'/empty-sourcepath',argv:args,argfiles:[],selectedImplementationsExcluded:true});
 const receipt=run(trial+'-compile',ctx.jdk+'/bin/javac.exe',args,'target-compiler');const raw=stage(trial,'raw',dir),actual=raw.inventory.map(c=>c.entry).sort(),expected=sources.flatMap(s=>s.closure.map(c=>c.entry)).sort();
 const closure={compileExit:receipt.exitCode,expected,actual,missing:expected.filter(e=>!actual.includes(e)),unexpected:actual.filter(e=>!expected.includes(e))};json(own+'/evidence/'+trial+'/source-closure.json',closure);
 const gate=actual.length?strict(trial,'raw',dir):null;
 const out={trial,bridge,closure,raw,gate};json(own+'/evidence/'+trial+'/compile-result.json',out);return out;
}
if(process.argv[2]==='compile'){
 for(const trial of ['trial01','trial02']){
  const r=compile(trial);console.log(JSON.stringify({trial,compileExit:r.closure.compileExit,missing:r.closure.missing,unexpected:r.closure.unexpected,results:r.gate?.report.results.map(x=>({entry:x.entry,status:x.status,differences:x.differences}))},null,2));
 }
}
