'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto'),cp=require('child_process');
const R=path.resolve(__dirname,'../../..'),O=__dirname,B=path.join(R,'fabric-mod/build/apollo-api-v10');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');const rel=p=>path.relative(R,p).replaceAll('\\','/');
const must=(v,m)=>{if(!v)throw Error(m);};const pins=[];
function write(p,d){fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,Buffer.isBuffer(d)||typeof d==='string'?d:JSON.stringify(d,null,2)+'\n',{flag:'wx'});}
function pin(p){const b=fs.readFileSync(p);pins.push({path:rel(p),sha256:sha(b),bytes:b.length,observed_utc:new Date().toISOString(),timing:'Before candidate-only adaptation invocation; no historical timing assertion.'});return b;}
function run(id,exe,args){pin(exe);write(path.join(O,'evidence/processes',id+'.pre-execution.json'),{exe,args,pins:[...pins]});const start=new Date().toISOString(),r=cp.spawnSync(exe,args,{cwd:R,encoding:'utf8',maxBuffer:32*1024*1024,windowsHide:true});write(path.join(O,'evidence/processes',id+'.stdout.log'),r.stdout||'');write(path.join(O,'evidence/processes',id+'.stderr.log'),r.stderr||'');const row={exe,args,working_directory:R,started_utc:start,finished_utc:new Date().toISOString(),numeric_exit:r.status,error:r.error?String(r.error):null};write(path.join(O,'evidence/processes',id+'.json'),row);return row;}
const raw=JSON.parse(pin(path.join(O,'evidence/h1-ordinary-full-strict.json')));
must(raw.selected===9&&raw.matched===5&&raw.mismatched===4&&raw.unresolved===0&&!raw.errors.length,'Unexpected raw outcome');
for(const x of raw.results)for(const d of x.differences)must(d.fact.endsWith('/Code/StackMapTable'),'Nonframe difference');
const j21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
for(const p of ['bin/java.exe','bin/javac.exe','bin/server/jvm.dll','lib/modules','lib/ct.sym','release'])pin(path.join(j21,p));
const deps=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>path.join(R,'decompiled/roundtrip-candidates/events-dependency-v5/dependencies',n));
for(const p of deps)pin(p);
const pruner=path.join(R,'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java');pin(pruner);
const oldAudit=path.join(R,'decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java');
const audit=path.join(O,'tools/AuditFrameBytes.java');write(audit,pin(oldAudit));pin(audit);
write(path.join(O,'hypothesis-h1-frame-stage.json'),{registered_utc:new Date().toISOString(),scope:'Entire nine-class emission closure; raw javac bytes remain preserved.',basis:'Four raw strict mismatches are only build() StackMapTable. Original final frames mark receiver TOP once field reads cease; candidate-only liveness can prove the receiver dead. Existing unchanged uniform-compact policy; no original supplied to pruner.',source:rel(pruner),ordered_tool_dependencies:deps.map(rel),independent_audit:rel(audit),strict_acceptance_required:true});
const toolOut=path.join(B,'frame-tools');fs.mkdirSync(toolOut);
let r=run('05-frame-tools-compile',j21+'/bin/javac.exe',['-J-Xmx512m','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',path.join(B,'empty'),'-classpath',deps.join(';'),'-d',toolOut,pruner,audit]);must(r.numeric_exit===0,'Tool compile failed');
function files(d){return fs.readdirSync(d,{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(path.join(d,e.name)):[path.join(d,e.name)]);}
function preserve(dir,durable,report){const rows=files(dir).map(p=>{const b=fs.readFileSync(p),entry=path.relative(dir,p).replaceAll('\\','/');write(path.join(O,durable,entry),b);return{entry,bytes:b.length,sha256:sha(b),durable_path:rel(path.join(O,durable,entry))};});write(path.join(O,report),{entries:rows});return rows;}
preserve(toolOut,'evidence/tool-emissions/frame-tools','evidence/frame-tool-emitted-inventory.json');
const toolCP=[toolOut,...deps].join(';'),input=path.join(B,'h1-raw'),snapshot=path.join(B,'frame-input.tsv'),output=path.join(B,'h1-adapted'),native=path.join(B,'h1-native-prune.json');
for(const p of files(input))pin(p);
r=run('06-candidate-input-snapshot',j21+'/bin/java.exe',['-Xmx512m','-cp',toolCP,'PruneDeadFrameLocals','--snapshot','--input',input,'--report',snapshot]);must(r.numeric_exit===0,'Snapshot failed');write(path.join(O,'evidence/frame-input.tsv'),pin(snapshot));
r=run('07-candidate-only-prune',j21+'/bin/java.exe',['-Xmx512m','-cp',toolCP,'PruneDeadFrameLocals','--input',input,'--expect-input',snapshot,'--source',pruner,'--encoding','compact','--output',output,'--report',native]);
if(fs.existsSync(native))write(path.join(O,'evidence/h1-native-prune.json'),fs.readFileSync(native));must(r.numeric_exit===0,'Candidate-only pruning rejected');
const adapted=preserve(output,'emissions/h1-adapted','evidence/h1-adapted-emitted-inventory.json');must(adapted.length===9,'Adapted closure differs');
const auditRows=[];let number=8;
for(const e of adapted){const dest=path.join(O,'evidence/byte-audits',e.entry+'.json');r=run(String(number++).padStart(2,'0')+'-byte-audit-'+path.basename(e.entry,'.class'),j21+'/bin/java.exe',['-Xmx256m','-cp',toolOut,'AuditFrameBytes',path.join(input,e.entry),path.join(output,e.entry),dest]);must(r.numeric_exit===0,'Independent byte audit failed');auditRows.push({entry:e.entry,report:rel(dest),sha256:sha(fs.readFileSync(dest)),numeric_exit:r.numeric_exit});}
const oracle=path.join(R,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),jar=path.join(R,'lunar-original.jar');
must(sha(pin(oracle))==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','Oracle drift');
must(sha(pin(jar))==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Original drift');
r=run('17-h1-adapted-strict',j21+'/bin/java.exe',['-Xmx512m',oracle,'--original',jar,'--recompiled',output,'--output',path.join(O,'evidence/h1-adapted-full-strict.json')]);
const finalExit=r.numeric_exit;
r=run('18-before-after-strict',j21+'/bin/java.exe',['-Xmx512m',oracle,'--original',input,'--recompiled',output,'--output',path.join(O,'evidence/h1-preservation-full-strict.json')]);
write(path.join(O,'evidence/h1-adaptation-summary.json'),{adapted_strict_exit:finalExit,preservation_strict_exit:r.numeric_exit,byte_audits:auditRows,additional_target_compilers:0,tool_compilers:1,adaptation_native_invocations:14,ordered_tool_classpath:[toolOut,...deps],original_code_frames_consulted:false,namespace_transform:'NOT_INVOKED',name_transform:'NOT_INVOKED'});
write(path.join(O,'evidence/adapt-input-observations.json'),{observations:pins});
console.log(JSON.stringify({adapted_strict_exit:finalExit,preservation_strict_exit:r.numeric_exit,adapted_classes:adapted.length}));
