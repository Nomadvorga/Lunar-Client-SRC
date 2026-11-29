import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import {spawnSync} from 'node:child_process';
import {fileURLToPath} from 'node:url';
export const OWN=path.dirname(fileURLToPath(import.meta.url));
export const ROOT=path.resolve(OWN,'../../..');
export const EV=path.join(OWN,'evidence');
fs.mkdirSync(EV,{recursive:true});
const PINS=path.join(EV,'inputs-before.json');
export const now=()=>new Date().toISOString();
export const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
export const sha=p=>hash(fs.readFileSync(p));
export const rel=p=>{const r=path.relative(ROOT,p).replaceAll('\\','/');return r.startsWith('../')?path.resolve(p).replaceAll('\\','/'):r;};
export function save(p,v){fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');}
export function pin(paths,timing='before substantive consumption'){
 const rows=fs.existsSync(PINS)?JSON.parse(fs.readFileSync(PINS)):{};
 for(const p of paths){const k=rel(p);if(!rows[k])rows[k]={sha256:sha(p),time:now(),timing};}
 save(PINS,rows);
}
export function text(p){pin([p]);return fs.readFileSync(p,'utf8').replace(/^\uFEFF/,'');}
export function walk(p){if(!fs.existsSync(p))return[];return fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.join(p,e.name)]);}
export function zipRead(p){
 const b=fs.readFileSync(p);let e=b.length-22;while(e>=Math.max(0,b.length-65557)&&b.readUInt32LE(e)!==0x06054b50)e--;if(e<0)throw Error('no ZIP EOCD');
 const n=b.readUInt16LE(e+10);let c=b.readUInt32LE(e+16);const entries=new Map();
 for(let i=0;i<n;i++){if(b.readUInt32LE(c)!==0x02014b50)throw Error('bad ZIP central header');const method=b.readUInt16LE(c+10),size=b.readUInt32LE(c+20),nl=b.readUInt16LE(c+28),el=b.readUInt16LE(c+30),cl=b.readUInt16LE(c+32),off=b.readUInt32LE(c+42),name=b.subarray(c+46,c+46+nl).toString();if(entries.has(name))throw Error('duplicate ZIP '+name);const start=off+30+b.readUInt16LE(off+26)+b.readUInt16LE(off+28);const raw=b.subarray(start,start+size);entries.set(name,{method,bytes:()=>method===0?raw:method===8?zlib.inflateRawSync(raw):(()=>{throw Error('ZIP method '+method)})()});c+=46+nl+el+cl;}
 return entries;
}
export function zipWrite(p,entries){
 const names=new Set(),locals=[],centrals=[];let off=0;
 const table=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
 for(const [name,bytes]of entries){if(names.has(name)||name.includes('..')||name.startsWith('/')||name.includes('\\'))throw Error('unsafe/duplicate output ZIP '+name);names.add(name);const b=Buffer.from(bytes),nb=Buffer.from(name);let crc=0xffffffff;for(const v of b)crc=table[(crc^v)&255]^(crc>>>8);crc=(crc^0xffffffff)>>>0;
  const h=Buffer.alloc(30);h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(0x800,6);h.writeUInt32LE(crc,14);h.writeUInt32LE(b.length,18);h.writeUInt32LE(b.length,22);h.writeUInt16LE(nb.length,26);locals.push(h,nb,b);
  const c=Buffer.alloc(46);c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(0x800,8);c.writeUInt32LE(crc,16);c.writeUInt32LE(b.length,20);c.writeUInt32LE(b.length,24);c.writeUInt16LE(nb.length,28);c.writeUInt32LE(off,42);centrals.push(c,nb);off+=h.length+nb.length+b.length;
 }
 const cent=Buffer.concat(centrals),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(names.size,8);end.writeUInt16LE(names.size,10);end.writeUInt32LE(cent.length,12);end.writeUInt32LE(off,16);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,Buffer.concat([...locals,cent,end]));
 const readback=zipRead(p);if(readback.size!==entries.length)throw Error('ZIP coverage');const rows=entries.map(([entry,b])=>{const expected=hash(b),actual=hash(readback.get(entry).bytes());if(expected!==actual)throw Error('ZIP readback mismatch');return{entry,sha256:actual,bytes:b.length};});return{archive:rel(p),sha256:sha(p),entries:rows,checked_complete_readback:true};
}
export function classOwner(b){
 if(b.readUInt32BE(0)!==0xcafebabe)throw Error('class magic');const cp=[null];let i=10;const n=b.readUInt16BE(8);
 for(let k=1;k<n;k++){const tag=b[i++];if(tag===1){const len=b.readUInt16BE(i);i+=2;cp[k]=b.subarray(i,i+len).toString();i+=len;}else if([7,8,16,19,20].includes(tag)){cp[k]={tag,index:b.readUInt16BE(i)};i+=2;}else if([3,4,9,10,11,12,17,18].includes(tag)){i+=4;}else if([5,6].includes(tag)){i+=8;k++;}else if(tag===15)i+=3;else throw Error('CP tag '+tag);}
 const index=b.readUInt16BE(i+2);return cp[cp[index].index];
}
export function command(label,exe,args,cwd=ROOT){
 pin([exe]);const before=now();const spec={executable:exe,executable_sha256:sha(exe),args,cwd,time:before};save(path.join(EV,label+'-command.json'),spec);
 const r=spawnSync(exe,args,{cwd,encoding:'utf8',timeout:120000,maxBuffer:100*1024*1024,windowsHide:true});
 fs.writeFileSync(path.join(EV,label+'.stdout.log'),r.stdout||'');fs.writeFileSync(path.join(EV,label+'.stderr.log'),r.stderr||'');
 const result={exit:r.status,signal:r.signal,error:r.error?String(r.error):null,started:before,finished:now(),command_sha256:sha(path.join(EV,label+'-command.json')),stdout_sha256:sha(path.join(EV,label+'.stdout.log')),stderr_sha256:sha(path.join(EV,label+'.stderr.log'))};save(path.join(EV,label+'-result.json'),result);return r;
}
function init(sourceBase='decompiled/original-full',tag='discovery'){
 pin([path.join(ROOT,'lunar-original.jar'),path.join(ROOT,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'),path.join(ROOT,'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md')],'initial baseline pin; coordination/index orientation preceded pin');
 const files=walk(path.join(ROOT,sourceBase,'com/moonsworth/lunar/client')).filter(p=>p.endsWith('.java'));pin(files);
 const idx=JSON.parse(text(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')));
 const excluded=new Set(idx.classes.map(x=>x.entry.replace(/\.class$/,'')));
 const keys=['Matrix4','Matrix3','Quaternion','Vector3','Vector2','Vector4','java.awt.Color','Color.HSB','Color.RGB','Math.sin(','Math.cos(','Math.sqrt(','toRGBA','toARGB','float red','float alpha','int red','int alpha','FloatBuffer','org.joml','javax.vecmath','Rectangle'];
 const ranked=[];
 for(const p of files){const s=fs.readFileSync(p,'utf8'),owner=path.relative(path.join(ROOT,sourceBase),p).replaceAll('\\','/').slice(0,-5);if(excluded.has(owner))continue;const hits=keys.filter(k=>s.includes(k));if(hits.length)ranked.push({owner,source:rel(p),lines:s.split('\n').length,bytes:s.length,hits,imports:[...s.matchAll(/^import (.*);/gm)].map(x=>x[1])});}
 ranked.sort((a,b)=>a.lines-b.lines||a.owner.localeCompare(b.owner));save(path.join(EV,tag+'.json'),{time:now(),pinned_client_sources:files.length,baseline_exclusions:excluded.size,candidates:ranked});console.log(JSON.stringify(ranked.slice(0,85),null,2));
}
if(process.argv[2]==='init')init();
if(process.argv[2]==='render-discover')init('decompiled/render-complete/raw','render-discovery');
