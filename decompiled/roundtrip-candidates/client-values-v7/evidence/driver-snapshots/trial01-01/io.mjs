import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import {spawnSync} from 'node:child_process';
export const root=process.cwd(),own='decompiled/roundtrip-candidates/client-values-v7',ev=own+'/evidence';
export const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
export const hashBytes=b=>crypto.createHash('sha256').update(b).digest('hex');
export const hash=p=>hashBytes(fs.readFileSync(p));
export const walk=p=>fs.existsSync(p)?fs.readdirSync(p,{withFileTypes:true}).flatMap(x=>x.isDirectory()?walk(p+'/'+x.name):[p+'/'+x.name]):[];
export const write=(p,s)=>{if(!p.replaceAll('\\','/').startsWith(own+'/')&&!p.replaceAll('\\','/').startsWith('fabric-mod/build/client-values-v7-')&&p!=='fabric-mod/docs/deobfuscation/roundtrip/client-values-v7.md')throw Error('Write scope '+p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,s);};
export const json=(p,v)=>write(p,JSON.stringify(v,null,2)+'\n');
export function pin(p,timing='before substantive work'){
 p=p.replaceAll('\\','/');const file=ev+'/protected-before.json',all=fs.existsSync(file)?JSON.parse(fs.readFileSync(file)):{};
 const h=hash(p);if(all[p]&&all[p].sha256!==h)throw Error('Protected drift '+p);
 if(!all[p]){all[p]={sha256:h,bytes:fs.statSync(p).size,at:new Date().toISOString(),timing};json(file,all);}return p;
}
export function read(p,timing){pin(p,timing);return fs.readFileSync(p,'utf8');}
export function invoke(label,exe,args,dir=ev){
 fs.mkdirSync(dir,{recursive:true});if(fs.existsSync(dir+'/'+label+'.invocation.json'))throw Error('No invocation replay '+dir+'/'+label);
 pin(exe,'before first invocation');const start=new Date().toISOString();
 json(dir+'/'+label+'.command.json',{executable:exe,arguments:args,cwd:root,start,driver:own+'/workflow.mjs',driverSha256:fs.existsSync(own+'/workflow.mjs')?hash(own+'/workflow.mjs'):null,ioSha256:hash(own+'/io.mjs')});
 const r=spawnSync(exe,args,{cwd:root,encoding:'utf8',timeout:180000,maxBuffer:96*1024*1024});
 write(dir+'/'+label+'.stdout.log',r.stdout||'');write(dir+'/'+label+'.stderr.log',r.stderr||'');
 json(dir+'/'+label+'.invocation.json',{executable:exe,executableSha256:hash(exe),arguments:args,cwd:root,start,end:new Date().toISOString(),exit:r.status,signal:r.signal,error:r.error?.message??null});
 if(r.error)throw r.error;return r;
}
export function crc32(b){let c=0xffffffff;for(const v of b){c^=v;for(let i=0;i<8;i++)c=(c>>>1)^(c&1?0xedb88320:0);}return(c^0xffffffff)>>>0;}
export function zipRead(file,protect=true){
 if(protect)pin(file,'before archive use');const b=fs.readFileSync(file);let end=b.length-22;
 while(end>=Math.max(0,b.length-65557)&&b.readUInt32LE(end)!==0x06054b50)end--;if(end<0)throw Error('ZIP EOCD '+file);
 const count=b.readUInt16LE(end+10),out=new Map();let at=b.readUInt32LE(end+16);
 for(let n=0;n<count;n++){
  if(b.readUInt32LE(at)!==0x02014b50)throw Error('ZIP directory');const method=b.readUInt16LE(at+10),size=b.readUInt32LE(at+20),len=b.readUInt32LE(at+24),crc=b.readUInt32LE(at+16),nl=b.readUInt16LE(at+28),el=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),local=b.readUInt32LE(at+42),name=b.subarray(at+46,at+46+nl).toString('utf8');
  if(out.has(name))throw Error('Duplicate exact entry '+name);const start=local+30+b.readUInt16LE(local+26)+b.readUInt16LE(local+28),packed=b.subarray(start,start+size);
  out.set(name,{name,bytes:()=>{const bytes=method===0?packed:method===8?zlib.inflateRawSync(packed):(()=>{throw Error('Unsupported ZIP method')})();if(bytes.length!==len||crc32(bytes)!==crc)throw Error('ZIP length/CRC '+name);return bytes;}});at+=46+nl+el+cl;
 }return out;
}
export function zipWrite(file,files){
 const local=[],central=[],names=new Set();let offset=0;
 for(const f of files){if(names.has(f.name))throw Error('Duplicate output ZIP name');names.add(f.name);const n=Buffer.from(f.name),b=f.bytes,p=zlib.deflateRawSync(b),crc=crc32(b),h=Buffer.alloc(30),c=Buffer.alloc(46);
  h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(8,8);h.writeUInt32LE(crc,14);h.writeUInt32LE(p.length,18);h.writeUInt32LE(b.length,22);h.writeUInt16LE(n.length,26);
  c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(8,10);c.writeUInt32LE(crc,16);c.writeUInt32LE(p.length,20);c.writeUInt32LE(b.length,24);c.writeUInt16LE(n.length,28);c.writeUInt32LE(offset,42);
  local.push(h,n,p);central.push(c,n);offset+=h.length+n.length+p.length;
 }const cd=Buffer.concat(central),e=Buffer.alloc(22);e.writeUInt32LE(0x06054b50);e.writeUInt16LE(files.length,8);e.writeUInt16LE(files.length,10);e.writeUInt32LE(cd.length,12);e.writeUInt32LE(offset,16);write(file,Buffer.concat([...local,cd,e]));
 const back=zipRead(file,false);if(back.size!==files.length)throw Error('ZIP readback count');for(const f of files)if(hashBytes(back.get(f.name).bytes())!==hashBytes(f.bytes))throw Error('ZIP readback bytes');return{path:file,sha256:hash(file),entries:files.map(f=>({entry:f.name,sha256:hashBytes(f.bytes),bytes:f.bytes.length})),checkedCompleteReadback:true};
}
