import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import cp from 'node:child_process';
export const root='D:/projects/Lunar-client-crack';
export const own=root+'/decompiled/roundtrip-candidates/client-values-v10';
export const build=root+'/fabric-mod/build/client-values-v10';
export const now=()=>new Date().toISOString();
export const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
export function write(p,b){fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b);}
export function json(p,o){write(p,JSON.stringify(o,null,2)+'\n');}
export function pin(p,role,category='before-substantive-use'){
  p=path.resolve(p);const real=fs.realpathSync.native(p),b=fs.readFileSync(real);
  const item={path:p,resolvedWindowsPath:real,sha256:sha(b),bytes:b.length,observedAt:now(),timingCategory:category,role};
  fs.appendFileSync(own+'/protected-observations.jsonl',JSON.stringify(item)+'\n');return b;
}
export function walk(p){return fs.existsSync(p)?fs.readdirSync(p,{withFileTypes:true}).flatMap(d=>d.isDirectory()?walk(path.join(p,d.name)):[path.join(p,d.name)]):[];}
export function run(id,exe,args,role){
  const receiptPath=own+'/evidence/native/'+id+'.receipt.json';if(fs.existsSync(receiptPath))throw Error('Refuse invocation replay '+id);
  const env={...process.env};const removedEnvironment={};for(const k of ['JAVA_TOOL_OPTIONS','JDK_JAVA_OPTIONS','_JAVA_OPTIONS','CLASSPATH','JDK_JAVAC_OPTIONS']){removedEnvironment[k]=Object.hasOwn(env,k)?env[k]:null;delete env[k];}
  const executableBytes=pin(exe,'native invocation executable','before-execution');
  const start=now();const result=cp.spawnSync(exe,args,{cwd:root,env,encoding:null,windowsHide:true,maxBuffer:256*1024*1024});
  const out=own+'/evidence/native/'+id;write(out+'.stdout.txt',result.stdout??Buffer.alloc(0));write(out+'.stderr.txt',result.stderr??Buffer.alloc(0));
  const receipt={id,role,executable:exe,executableSha256:sha(executableBytes),argv:args,cwd:root,removedEnvironment,startedAt:start,finishedAt:now(),exitCode:result.status,signal:result.signal,error:result.error?String(result.error):null,stdout:{path:out+'.stdout.txt',sha256:sha(result.stdout??Buffer.alloc(0)),bytes:result.stdout?.length??0},stderr:{path:out+'.stderr.txt',sha256:sha(result.stderr??Buffer.alloc(0)),bytes:result.stderr?.length??0}};
  json(out+'.receipt.json',receipt);fs.appendFileSync(own+'/invocations.jsonl',JSON.stringify(receipt)+'\n');return receipt;
}
