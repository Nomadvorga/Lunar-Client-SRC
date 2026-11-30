import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {spawnSync} from 'node:child_process';
export const root='D:/projects/Lunar-client-crack';
export const own=root+'/decompiled/roundtrip-candidates/render-math-v9';
export const build=root+'/fabric-mod/build/render-math-v9';
export const now=()=>new Date().toISOString();
export const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
export function write(rel,data){const p=path.isAbsolute(rel)?rel:own+'/'+rel; if(!(p.startsWith(own+'/')||p.startsWith(build+'/')||p===root+'/fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V9.md'))throw Error('Outside owned scope: '+p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof data==='string'||Buffer.isBuffer(data)?data:JSON.stringify(data,null,2)+'\n');}
export function pin(p,role,category='before-substantive-read'){p=path.resolve(root,p);const observedAt=now();const b=fs.readFileSync(p);const s=fs.statSync(p);const row={observedPath:p.replaceAll('\\','/'),resolvedPath:fs.realpathSync.native(p).replaceAll('\\','/'),role,category,observedAt,bytes:b.length,mtimeUtc:s.mtime.toISOString(),sha256:sha(b)};fs.mkdirSync(own+'/evidence',{recursive:true});fs.appendFileSync(own+'/evidence/pin-observations.jsonl',JSON.stringify(row)+'\n');return b;}
export function read(p,role='consumed input'){return pin(p,role).toString('utf8');}
export function walk(p){return fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.join(p,e.name)]);}
export function invoke(id,exe,args,kind){pin(exe,'executable '+kind);const start=now();const r=spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:64*1024*1024,windowsHide:true});const end=now();write('evidence/'+id+'.stdout.txt',r.stdout??'');write('evidence/'+id+'.stderr.txt',r.stderr??'');const item={id,kind,executable:exe,argv:args,cwd:root,startUtc:start,endUtc:end,numericExit:r.status,signal:r.signal,error:r.error?String(r.error):null,stdout:'evidence/'+id+'.stdout.txt',stderr:'evidence/'+id+'.stderr.txt'};write('evidence/'+id+'.invocation.json',item);fs.appendFileSync(own+'/evidence/invocations.jsonl',JSON.stringify(item)+'\n');return item;}
