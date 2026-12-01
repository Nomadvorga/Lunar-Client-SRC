'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),cp=require('node:child_process'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'),relative=p=>path.relative(root,p).replaceAll('\\','/');
const sha=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const jdk='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const inputs=['Task41ExactFrontier.java','measurement-spec.json'].map(p=>path.join(__dirname,p)).concat(['fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java','fabric-mod/tools/deobfuscation/BytecodeIndex.java'].map(p=>path.join(root,p)));
const before=inputs.map(p=>({path:relative(p),sha256:sha(p)}));
function save(n,d){fs.writeFileSync(path.join(__dirname,n),JSON.stringify(d,null,2)+'\n',{flag:'wx'});}
function run(name,exe,args){
 const receipt={executable:exe,arguments:args,cwd:root,started:new Date().toISOString(),purpose:'Compile/run static analysis tools only; target JAR is not on executable classpath.'};save(name+'.start.json',receipt);
 const r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:8*1024*1024,timeout:60000});
 for(const k of ['stdout','stderr'])fs.writeFileSync(path.join(__dirname,name+'.'+k+'.txt'),r[k]||'',{flag:'wx'});
 const result={...receipt,finished:new Date().toISOString(),exit:r.status,signal:r.signal,error:r.error?.message||null,stdout_sha256:sha(path.join(__dirname,name+'.stdout.txt')),stderr_sha256:sha(path.join(__dirname,name+'.stderr.txt'))};save(name+'.exit.json',result);
 console.log(JSON.stringify({name,exit:r.status,stdout:r.stdout,stderr:r.stderr,error:r.error?.message}));assert.equal(r.status,0,name+' failed');
}
run('toolchain-version',jdk+'/javac.exe',['-version']);
const classes=path.join(__dirname,'tool-classes');fs.mkdirSync(classes);
run('compile-static-tools',jdk+'/javac.exe',['-proc:none','-g:none','-encoding','UTF-8','-d',classes,...inputs.filter(p=>p.endsWith('.java'))]);
run('measure-exact-entries',jdk+'/java.exe',['-Xmx512m','-cp',classes,'Task41ExactFrontier']);
for(const p of before)assert.equal(sha(path.join(root,p.path)),p.sha256,'analysis input changed');
save('tool-input-preservation.json',{inputs:before,unchanged:true,target_execution:false});
