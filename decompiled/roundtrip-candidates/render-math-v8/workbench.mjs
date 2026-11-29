import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import cp from 'node:child_process';
import zlib from 'node:zlib';
export const ROOT = path.resolve('.');
export const S = 'decompiled/roundtrip-candidates/render-math-v8';
export const B = 'fabric-mod/build/render-math-v8-proof';
export const E = S + '/evidence';
export const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
export const sha = b => crypto.createHash('sha256').update(b).digest('hex');
export const hash = p => sha(fs.readFileSync(p));
export const now = () => new Date().toISOString();
export function write(p, data) { fs.mkdirSync(path.dirname(p), {recursive:true}); fs.writeFileSync(p, data); }
export function json(p, data) { write(p, JSON.stringify(data, null, 2) + '\n'); }
export function readj(p) { return JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, '')); }
export function pin(p, role='consumed read-only input', timing='before substantive read and before target compiler use') {
  const f=S+'/protected-hashes.json', d=readj(f), resolvedPath=fs.realpathSync(p);
  const key=resolvedPath.replaceAll('\\','/').toLowerCase();
  const old=d.observations.find(x=>x.resolvedPath.replaceAll('\\','/').toLowerCase()===key);
  const h=hash(p); if(old){ if(old.beforeSha256!==h) throw Error('Protected input changed: '+p); return h; }
  d.observations.push({path:p.replaceAll('\\','/'),resolvedPath,role,beforeUtc:now(),beforeSha256:h,timing}); json(f,d); return h;
}
export function run(label, exe, args, cwd=ROOT) {
  const prefix=E+'/'+label;
  if(fs.existsSync(prefix+'-command.json')) throw Error('Refusing invocation replay '+label);
  const command={label,executable:exe,executableSha256:pin(exe,'actual subprocess executable','before invocation'),argv:args,cwd,startUtc:now()};
  json(prefix+'-command.json',command);
  const r=cp.spawnSync(exe,args,{cwd,encoding:null,maxBuffer:128*1024*1024,windowsHide:true});
  write(prefix+'.stdout.log',r.stdout||Buffer.alloc(0));write(prefix+'.stderr.log',r.stderr||Buffer.alloc(0));
  const result={...command,endUtc:now(),exit:r.status,signal:r.signal,error:r.error?String(r.error):null,stdout:{path:prefix+'.stdout.log',bytes:(r.stdout||[]).length,sha256:hash(prefix+'.stdout.log')},stderr:{path:prefix+'.stderr.log',bytes:(r.stderr||[]).length,sha256:hash(prefix+'.stderr.log')}};
  json(prefix+'-result.json',result);console.log(label+': exit '+r.status);return result;
}
export function files(p) { if(!fs.existsSync(p)) return [];return fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort(); }
const table=Array.from({length:256},(_,i)=>{let c=i;for(let j=0;j<8;j++) c=c&1?0xedb88320^(c>>>1):c>>>1;return c>>>0;});
function crc32(b){let c=0xffffffff;for(const x of b)c=table[(c^x)&255]^(c>>>8);return (c^0xffffffff)>>>0;}
export function zipRead(p, protect=true) {
  if(protect) pin(p,'archive read-only input'); const b=fs.readFileSync(p);let end=-1;
  for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--)if(b.readUInt32LE(i)===0x06054b50&&i+22+b.readUInt16LE(i+20)===b.length){end=i;break;}
  if(end<0||b.readUInt16LE(end+4)!==0||b.readUInt16LE(end+6)!==0)throw Error('Unsupported ZIP layout');
  const n=b.readUInt16LE(end+10);let pos=b.readUInt32LE(end+16);const out=new Map();
  for(let i=0;i<n;i++){
    if(b.readUInt32LE(pos)!==0x02014b50)throw Error('ZIP central header');
    const flags=b.readUInt16LE(pos+8),method=b.readUInt16LE(pos+10),crc=b.readUInt32LE(pos+16),compressed=b.readUInt32LE(pos+20),size=b.readUInt32LE(pos+24),nl=b.readUInt16LE(pos+28),el=b.readUInt16LE(pos+30),cl=b.readUInt16LE(pos+32),offset=b.readUInt32LE(pos+42);
    const name=b.subarray(pos+46,pos+46+nl).toString('utf8');pos+=46+nl+el+cl;
    if(out.has(name))throw Error('Duplicate ZIP entry: '+name);
    if(name.startsWith('/')||name.includes('\\')||name.includes(':')||name.split('/').some(x=>x==='..'||x==='.')||flags&1)throw Error('Unsafe ZIP entry: '+name);
    if(b.readUInt32LE(offset)!==0x04034b50)throw Error('ZIP local header');
    const start=offset+30+b.readUInt16LE(offset+26)+b.readUInt16LE(offset+28),data=b.subarray(start,start+compressed);
    const expanded=method===0?Buffer.from(data):method===8?zlib.inflateRawSync(data):null;
    if(!expanded||expanded.length!==size||crc32(expanded)!==crc)throw Error('ZIP integrity '+name);
    out.set(name,expanded);
  }return out;
}
export function zipWrite(p, entries) {
  if(fs.existsSync(p))throw Error('Archive already exists '+p);
  const local=[],central=[];let offset=0;const names=new Set();
  for(const [name,data] of entries){
    if(names.has(name)||name.startsWith('/')||name.includes('\\')||name.split('/').includes('..'))throw Error('Archive unsafe/duplicate');names.add(name);
    const nb=Buffer.from(name),b=Buffer.from(data),crc=crc32(b),l=Buffer.alloc(30),c=Buffer.alloc(46);
    l.writeUInt32LE(0x04034b50);l.writeUInt16LE(20,4);l.writeUInt16LE(0x800,6);l.writeUInt32LE(crc,14);l.writeUInt32LE(b.length,18);l.writeUInt32LE(b.length,22);l.writeUInt16LE(nb.length,26);
    c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(0x800,8);c.writeUInt32LE(crc,16);c.writeUInt32LE(b.length,20);c.writeUInt32LE(b.length,24);c.writeUInt16LE(nb.length,28);c.writeUInt32LE(offset,42);
    local.push(l,nb,b);central.push(c,nb);offset+=l.length+nb.length+b.length;
  }
  const cb=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(names.size,8);end.writeUInt16LE(names.size,10);end.writeUInt32LE(cb.length,12);end.writeUInt32LE(offset,16);write(p,Buffer.concat([...local,cb,end]));
  const rb=zipRead(p,false);for(const [n,b] of entries)if(sha(rb.get(n))!==sha(b))throw Error('Readback failed '+n);
  return {path:p,sha256:hash(p),entries:[...rb].map(([entry,b])=>({entry,bytes:b.length,sha256:sha(b)})),completeReadback:true};
}
export function classInfo(b) {
  if(b.readUInt32BE(0)!==0xcafebabe)throw Error('Not a class');let i=8;const u1=()=>b[i++],u2=()=>{const n=b.readUInt16BE(i);i+=2;return n;},u4=()=>{const n=b.readUInt32BE(i);i+=4;return n;};const n=u2(),pool=Array(n);
  for(let j=1;j<n;j++){const tag=u1();if(tag===1){const len=u2();pool[j]=b.subarray(i,i+len).toString('utf8');i+=len;}else if([7,8,16,19,20].includes(tag))pool[j]={tag,index:u2()};else if([9,10,11,12,17,18].includes(tag))pool[j]={tag,a:u2(),b:u2()};else if([3,4].includes(tag))i+=4;else if([5,6].includes(tag)){i+=8;j++;}else if(tag===15)i+=3;else throw Error('CP tag '+tag);}
  const ownerOf=j=>j?pool[pool[j].index]:null;
  const access=u2(),owner=ownerOf(u2()),superOwner=ownerOf(u2()),interfaces=Array.from({length:u2()},()=>ownerOf(u2()));
  const attrs=()=>Array.from({length:u2()},()=>{const name=pool[u2()],len=u4(),start=i;i+=len;return {name,length:len,start};});
  const members=()=>Array.from({length:u2()},()=>({access:u2(),name:pool[u2()],descriptor:pool[u2()],attributes:attrs()}));
  const fields=members(),methods=members(),attributes=attrs();if(i!==b.length)throw Error('Class bounds');
  return {major:b.readUInt16BE(6),owner,access,superOwner,interfaces,fields,methods,attributes,classes:pool.filter(x=>x?.tag===7).map(x=>pool[x.index]),utf8:pool.filter(x=>typeof x==='string')};
}
