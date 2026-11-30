import fs from 'node:fs';
import {root,own,build,pin,read,sha,write,walk,invoke,now} from './evidence-lib.mjs';
import {Zip,info,pack} from './class-bytes.mjs';
for(const name of ['trial.mjs','evidence-lib.mjs','class-bytes.mjs'])pin(own+'/'+name,'current trial driver before target work');
const hypotheses=JSON.parse(read(own+'/evidence/hypotheses.json','preregistered material hypotheses'));
const selected=JSON.parse(read(own+'/evidence/selected-original-closure.json','expected original source/nested closures'));
const id=process.argv[2],mode=process.argv[3];if(!['h1','h2','h3'].includes(id)||!hypotheses[id])throw Error('Unregistered hypothesis');
const h=hypotheses[id],jdk=hypotheses.jdk;const scope=selected.closures.find(c=>c.owner===h.owner);if(!scope)throw Error('Unknown selected owner');
function inventory(label,dir){const files=walk(dir).filter(p=>p.endsWith('.class')).sort();const rows=files.map(p=>{const bytes=pin(p,id+' '+label+' actual output');const entry=p.slice(dir.length+1).replaceAll('\\','/');const parsed=info(bytes);if(parsed.owner+'.class'!==entry)throw Error('Output owner/path mismatch');return {entry,bytes:bytes.length,sha256:sha(bytes),info:parsed};});const archive=pack(files.map(p=>({name:p.slice(dir.length+1).replaceAll('\\','/'),bytes:fs.readFileSync(p)})));write('evidence/'+id+'-'+label+'-classes.zip',archive);const z=new Zip(fs.readFileSync(own+'/evidence/'+id+'-'+label+'-classes.zip'));const results=rows.map(r=>({entry:r.entry,sha256:sha(z.get(r.entry)),matches:r.sha256===sha(z.get(r.entry))}));if(!results.every(r=>r.matches))throw Error('Durable class archive drift');const data={id,stage:label,observedAt:now(),classCount:rows.length,allNonclassOutput:walk(dir).filter(p=>!p.endsWith('.class')),archive:'evidence/'+id+'-'+label+'-classes.zip',archiveSha256:sha(archive),completeMemberReadback:results,classes:rows};write('evidence/'+id+'-'+label+'-inventory.json',data);return data;}
function oracle(label,dir){const report=own+'/evidence/'+id+'-'+label+'-strict.json';const run=invoke(id+'-'+label+'-oracle',jdk+'/bin/java.exe',['-cp',build+'/oracle','RecoveredClassVerifier','--original',root+'/lunar-original.jar','--recompiled',dir,'--output',report],'strict-oracle');if(run.numericExit!==0&&run.numericExit!==1)throw Error('Oracle fatal '+run.numericExit);const bytes=pin(report,id+' '+label+' full unchanged oracle report');const result=JSON.parse(bytes);write('evidence/'+id+'-'+label+'-strict-summary.json',{report,sha256:sha(bytes),bytes:bytes.length,numericExit:run.numericExit,policy:result.policy,keys:Object.keys(result),selected:result.selected,counts:result.results?.reduce((a,r)=>(a[r.status]=(a[r.status]??0)+1,a),{}),errors:result.errors});console.log(id,label,'oracle',run.numericExit,JSON.stringify(result.results?.reduce((a,r)=>(a[r.status]=(a[r.status]??0)+1,a),{})));return {run,result,report,sha256:sha(bytes)};}
function javap(label,dir,inv){const run=invoke(id+'-'+label+'-javap',jdk+'/bin/javap.exe',['-v','-p','-c','-classpath',dir,...inv.classes.map(c=>c.info.owner.replaceAll('/','.'))],'candidate-byte-disassembly');if(run.numericExit!==0)throw Error('Candidate javap failed');}
const raw=build+'/'+id+'-raw';
if(mode==='compile'){
 if(fs.existsSync(raw))throw Error('Refuse to rerun existing target output');fs.mkdirSync(raw,{recursive:true});fs.mkdirSync(build+'/empty-classpath',{recursive:true});
 const sourceBytes=pin(h.source,id+' full authored source before javac'),inputBytes=pin(h.compilerInput,id+' actual compiler input before javac');
 const cp=h.classpath.length?h.classpath:[build+'/empty-classpath'];for(const p of h.classpath)pin(p,id+' exact ordered classpath before compiler');
 const args=['--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',build+'/empty-sourcepath','-classpath',cp.join(';'),'-d',raw,h.compilerInput];
 const argfile=own+'/evidence/'+id+'-javac.args';write(argfile,args.map(x=>JSON.stringify(x)).join('\n')+'\n');pin(argfile,id+' expanded compiler argfile');
 write('evidence/'+id+'-compiler-spec.json',{id,registeredMaterial:h.material,jdk,release:17,source:{path:h.source,sha256:sha(sourceBytes)},compilerInput:{path:h.compilerInput,sha256:sha(inputBytes)},sourceEqualsCompilerInput:sourceBytes.equals(inputBytes),expandedArgv:args,actualArgv:['@'+argfile],orderedClasspath:cp,implicitSelectedImplementation:false,expectedOriginalClosure:scope.originalClosure.map(x=>x.entry),registeredBeforeCompilerAt:now()});
 const compile=invoke(id+'-target-javac',jdk+'/bin/javac.exe',['@'+argfile],'target-compiler');const inv=inventory('raw',raw);write('evidence/'+id+'-compiler-outcome.json',{compilerExit:compile.numericExit,emitted:inv.classCount,completeExpectedClassCount:scope.originalClosure.length});
 if(inv.classCount){oracle('raw',raw);javap('raw',raw,inv);}if(compile.numericExit!==0)console.log('FAILED COMPILER',id,compile.numericExit);
}else if(mode==='namespace'){
 if(id==='h1')throw Error('h1 namespace is audited identity no-op, not executable transform');
 const config=own+'/evidence/'+id+'-namespace-config.json';pin(config,'exact namespace bridge before restoration');
 const dest=build+'/'+id+'-namespace';if(fs.existsSync(dest))throw Error('No namespace replay');
 const transform=invoke(id+'-namespace-restore',jdk+'/bin/java.exe',['-cp',hypotheses.toolClasspath.join(';'),'CompilationNamespaceView','restore','--config',config,'--input',raw,'--output',dest,'--tool-source',root+'/fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'],'namespace-restoration');
 if(transform.numericExit!==0)throw Error('Namespace restoration rejected '+transform.numericExit);
 const inv=inventory('namespace',dest+'/classes');for(const name of ['summary.json','audit.jsonl','artifacts.json','provenance.json'])if(fs.existsSync(dest+'/'+name))write('evidence/'+id+'-namespace-native-'+name,read(dest+'/'+name,'native namespace '+name));
 oracle('namespace',dest+'/classes');javap('namespace',dest+'/classes',inv);
}else if(mode==='prune'){
 const input=id==='h1'?raw:build+'/'+id+'-namespace/classes',dest=build+'/'+id+'-frames',report=build+'/'+id+'-frame-native.json',snapshot=build+'/'+id+'-frame-input.tsv';
 if(fs.existsSync(dest)||fs.existsSync(report)||fs.existsSync(snapshot))throw Error('No frame-stage replay');
 const before=invoke(id+'-frame-snapshot',jdk+'/bin/java.exe',['-cp',hypotheses.toolClasspath.join(';'),'PruneDeadFrameLocals','--snapshot','--input',input,'--report',snapshot],'candidate-input-snapshot');
 if(before.numericExit!==0)throw Error('Snapshot rejected '+before.numericExit);write('evidence/'+id+'-frame-input.tsv',read(snapshot,'native frame input snapshot'));pin('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','actual frame tool source before candidate-only run');
 const transform=invoke(id+'-frame-prune',jdk+'/bin/java.exe',['-cp',hypotheses.toolClasspath.join(';'),'PruneDeadFrameLocals','--input',input,'--expect-input',snapshot,'--source',root+'/fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','--encoding','compact','--output',dest,'--report',report],'candidate-only-dead-local-pruning');
 if(fs.existsSync(report))write('evidence/'+id+'-frame-native.json',read(report,'complete native frame pruning audit including no-ops'));
 if(transform.numericExit!==0){write('evidence/'+id+'-frame-failure.json',{numericExit:transform.numericExit,reportExists:fs.existsSync(report),outputExists:fs.existsSync(dest),accepted:false});console.log('Frame rejection retained',id,transform.numericExit);}
 else{const inv=inventory('frames',dest);oracle('frames',dest);javap('frames',dest,inv);}
}else throw Error('Unknown trial stage');
