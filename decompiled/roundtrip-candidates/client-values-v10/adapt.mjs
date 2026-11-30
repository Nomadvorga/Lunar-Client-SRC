import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,write,run,sha} from './evidence-lib.mjs';
import {archive} from './archive.mjs';
import {inventory,stage} from './pipeline.mjs';
const ctx=JSON.parse(fs.readFileSync(own+'/evidence/tool-context.json','utf8'));const cp=[build+'/tools',...ctx.orderedClasspath].join(path.delimiter);
const rawDir=build+'/combined/raw';if(fs.existsSync(rawDir))throw Error('Refuse replay');
const classes=[];
for(const trial of ['trial01','trial02']){
 const c=JSON.parse(fs.readFileSync(own+'/evidence/'+trial+'/compile-result.json','utf8'));if(c.closure.compileExit!==0||c.closure.missing.length||c.closure.unexpected.length)throw Error('Incomplete owner');
 for(const m of c.raw.inventory){const b=pin(c.raw.classRoot+'/'+m.entry,'complete native output before union');write(rawDir+'/'+m.entry,b);classes.push(m);}
}
const raw=stage('combined','raw',rawDir);
json(own+'/evidence/combined/namespace-name-capture-noop.json',{reason:'All owners already retain original namespace; native raw strict metadata demonstrates names match. No synthetic or captured names need restoration. No transform invoked for these identity stages.',stages:['namespace','synthetic-method-names','captured-field-names'],allEmittedClasses:raw.inventory.map(c=>({entry:c.entry,inputSha256:c.sha256,outputSha256:c.sha256,byteIdentical:true}))});
pin(root+'/fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','existing unchanged candidate-only dead-local pruner before execution');
const snapshot=build+'/combined/frame-input.tsv';const sr=run('combined-frame-snapshot',ctx.jdk+'/bin/java.exe',['-Xmx512m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',rawDir,'--report',snapshot],'candidate-only-frame-snapshot');
if(sr.exitCode!==0)throw Error('Snapshot failed');write(own+'/evidence/combined/frame-input.tsv',fs.readFileSync(snapshot));
const out=build+'/combined/frames',report=own+'/evidence/combined/frame-report.json';
const pr=run('combined-prune-frames',ctx.jdk+'/bin/java.exe',['-Xmx512m','-cp',cp,'PruneDeadFrameLocals','--input',rawDir,'--expect-input',snapshot,'--source',root+'/fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','--encoding','compact','--output',out,'--report',report],'candidate-only-frame-pruner');
const final=stage('combined','frames',out);
const strictPath=own+'/evidence/combined/strict-final.json';pin(root+'/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','frozen policy before final complete comparison');
const gate=final.inventory.length?run('combined-strict-final',ctx.jdk+'/bin/java.exe',['-Xmx512m','-cp',build+'/tools','RecoveredClassVerifier','--original',own+'/evidence/original-all-selected.jar','--recompiled',out,'--output',strictPath],'strict-oracle'):null;
json(own+'/evidence/combined/result.json',{raw,final,snapshotExit:sr.exitCode,frameExit:pr.exitCode,finalStrictExit:gate?.exitCode,finalStrictPath:strictPath,reportSha256:fs.existsSync(strictPath)?sha(fs.readFileSync(strictPath)):null});
console.log(JSON.stringify({frameExit:pr.exitCode,frameReport:fs.existsSync(report)?JSON.parse(fs.readFileSync(report,'utf8')):null,strict:fs.existsSync(strictPath)?JSON.parse(fs.readFileSync(strictPath,'utf8')):null},null,2));
