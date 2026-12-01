'use strict';
const fs=require('node:fs');
const path=require('node:path');
const crypto=require('node:crypto');
const cp=require('node:child_process');

const root=path.resolve(__dirname,'../../..');
const owned='decompiled/agent45-wave2/52-buffered-stream-recovery';
const build='fabric-mod/build/agent45-wave2/52-buffered-stream-recovery';
const abs=p=>path.isAbsolute(p)?p:path.join(root,p);
const rel=p=>path.relative(root,p).replaceAll('\\','/');
function check(ok,message){if(!ok)throw Error(message);}
const sha=bytes=>crypto.createHash('sha256').update(bytes).digest('hex');
function safe(p){const r=rel(abs(p));check(r===owned||r.startsWith(owned+'/')||r===build||r.startsWith(build+'/'),'Unowned output '+r);return abs(p);}
function write(p,value){const target=safe(p);fs.mkdirSync(path.dirname(target),{recursive:true});fs.writeFileSync(target,value);}
function json(p,value){write(p,JSON.stringify(value,null,2)+'\n');}

const pinPath=owned+'/input-pins.json';
const pinData=fs.existsSync(abs(pinPath))?JSON.parse(fs.readFileSync(abs(pinPath),'utf8')):{
  schema:'buffered-stream-recovery-input-pins-v1',
  started_at_utc:new Date().toISOString(),
  qualification:'Wave README, main guide and Task41 selection evidence were read before this ledger. Pins prove current-byte preservation, not historical execution timing.',
  files:[]
};
const pins=new Map(pinData.files.map(row=>[row.path,row]));
function input(p,expected){
  const full=abs(p),bytes=fs.readFileSync(full),r=rel(full),current={path:r,bytes:bytes.length,sha256:sha(bytes)};
  const previous=pins.get(r);
  if(previous)check(previous.bytes===current.bytes&&previous.sha256===current.sha256,'Input drift '+r);
  else{pins.set(r,{...current,first_pinned_at_utc:new Date().toISOString()});pinData.files=[...pins.values()].sort((a,b)=>a.path.localeCompare(b.path));json(pinPath,pinData);}
  if(expected){if(expected.bytes!==undefined)check(current.bytes===expected.bytes,'Declared bytes '+r);if(expected.sha256)check(current.sha256===expected.sha256,'Declared SHA '+r);}
  return bytes;
}
const read=p=>input(p).toString('utf8');
const load=p=>JSON.parse(read(p));
function walk(p){
  const result=[];
  function visit(dir){for(const entry of fs.readdirSync(abs(dir),{withFileTypes:true})){
    check(!entry.isSymbolicLink(),'Symlink '+dir+'/'+entry.name);
    const child=dir+'/'+entry.name;
    if(entry.isDirectory())visit(child);else if(entry.isFile())result.push(child);
  }}
  visit(p);return result.sort();
}
function snapshot(p){return walk(p).map(q=>{const bytes=input(q);return{path:q,bytes:bytes.length,sha256:sha(bytes)};});}
function run(name,executable,args,options={}){
  const base=owned+'/commands';
  check(!fs.existsSync(abs(base+'/'+name+'.json')),'Completed command already exists '+name);
  const started=new Date().toISOString();
  const result=cp.spawnSync(executable,args,{cwd:root,encoding:'utf8',timeout:options.timeout||120000,maxBuffer:64*1024*1024,windowsHide:true,env:{...process.env,JAVA_TOOL_OPTIONS:'',JDK_JAVA_OPTIONS:'',CLASSPATH:''}});
  write(base+'/'+name+'.stdout.txt',result.stdout||'');
  write(base+'/'+name+'.stderr.txt',result.stderr||'');
  const receipt={name,executable,args,cwd:root,started_at_utc:started,ended_at_utc:new Date().toISOString(),exit_code:result.status,signal:result.signal,error:result.error?String(result.error):null,stdout:base+'/'+name+'.stdout.txt',stderr:base+'/'+name+'.stderr.txt',environment_overrides:{JAVA_TOOL_OPTIONS:'',JDK_JAVA_OPTIONS:'',CLASSPATH:''}};
  json(base+'/'+name+'.json',receipt);
  console.log(JSON.stringify({name,exit:result.status,error:receipt.error}));
  return receipt;
}
module.exports={fs,path,root,owned,build,abs,rel,check,sha,safe,write,json,input,read,load,walk,snapshot,run,pins};
