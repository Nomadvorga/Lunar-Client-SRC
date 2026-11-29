// Owned orchestration only. Reads classfiles as inert bytes; never loads targets.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');
const zlib = require('zlib');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const BUILD = path.join(ROOT, 'fabric-mod/build/render-resource-v7-recovery');
const EVIDENCE = path.join(OWN, 'evidence');
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const ORACLE = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const abs = p => path.isAbsolute(p) ? p : path.join(ROOT, p);
const rel = p => path.relative(ROOT, abs(p)).replaceAll('\\', '/');
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const hash = p => sha(fs.readFileSync(abs(p)));
const json = p => JSON.parse(fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, ''));
const write = (p, value) => { p = abs(p); fs.mkdirSync(path.dirname(p), {recursive:true}); fs.writeFileSync(p, JSON.stringify(value, null, 2) + '\n'); };
const walk = d => fs.existsSync(abs(d)) ? fs.readdirSync(abs(d), {withFileTypes:true}).flatMap(e => e.isDirectory() ? walk(path.join(abs(d),e.name)) : [path.join(abs(d),e.name)]).sort() : [];
const inventory = d => walk(d).map(p => ({path:rel(p), sha256:hash(p), bytes:fs.statSync(p).size}));
function pin(paths, timing='before substantive consumption') {
  const file=path.join(EVIDENCE,'protected-before.json');
  const rows=fs.existsSync(file)?json(file):[];
  for(const p of paths) if(!rows.some(r=>r.path===rel(p))) rows.push({path:rel(p),sha256:hash(p),bytes:fs.statSync(abs(p)).size,timing,utc:new Date().toISOString()});
  write(file,rows);
}
function run(id, exe, args, inputs=[], allowed=[0]) {
  const base=path.join(EVIDENCE,id);
  if(fs.existsSync(base+'-command.json')||fs.existsSync(base+'-result.json')) throw Error('No replay: '+id);
  pin([exe,...inputs]);
  write(base+'-command.json',{id,executable:exe,executable_sha256:hash(exe),arguments:args,working_directory:rel(ROOT),start_utc:new Date().toISOString(),inputs:inputs.map(p=>({path:rel(p),sha256:hash(p)}))});
  const r=cp.spawnSync(exe,args,{cwd:ROOT,encoding:'utf8',maxBuffer:80*1024*1024,windowsHide:true});
  fs.writeFileSync(base+'-stdout.log',r.stdout||''); fs.writeFileSync(base+'-stderr.log',r.stderr||'');
  write(base+'-result.json',{id,exit_code:r.status,signal:r.signal,error:r.error?String(r.error):null,end_utc:new Date().toISOString(),command_sha256:hash(base+'-command.json'),stdout_sha256:hash(base+'-stdout.log'),stderr_sha256:hash(base+'-stderr.log')});
  console.log(id+' exit='+r.status);
  if(!allowed.includes(r.status)) throw Error('Unexpected exit '+r.status+' at '+id);
  return r.status;
}
let crcTable;
function crc32(b){if(!crcTable)crcTable=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=(n&1)?0xedb88320^(n>>>1):n>>>1;return n>>>0;});let c=0xffffffff;for(const n of b)c=crcTable[(c^n)&255]^(c>>>8);return (c^0xffffffff)>>>0;}
function zipRead(p){
  const b=fs.readFileSync(abs(p));let e=b.length-22;
  while(e>=Math.max(0,b.length-65557)&&b.readUInt32LE(e)!==0x06054b50)e--;
  if(e<0||b.readUInt16LE(e+4)||b.readUInt16LE(e+6))throw Error('Unsupported ZIP end/disk');
  const count=b.readUInt16LE(e+10),out=new Map(); let o=b.readUInt32LE(e+16);
  if(count===65535||o===0xffffffff)throw Error('ZIP64 unsupported');
  for(let i=0;i<count;i++){
    if(b.readUInt32LE(o)!==0x02014b50)throw Error('Bad central directory');
    const flags=b.readUInt16LE(o+8),method=b.readUInt16LE(o+10),crc=b.readUInt32LE(o+16),len=b.readUInt32LE(o+20),size=b.readUInt32LE(o+24),nl=b.readUInt16LE(o+28),xl=b.readUInt16LE(o+30),cl=b.readUInt16LE(o+32),lo=b.readUInt32LE(o+42);
    const name=b.subarray(o+46,o+46+nl).toString('utf8');
    if(out.has(name))throw Error('Duplicate ZIP entry '+name);
    if(flags&1)throw Error('Encrypted ZIP');
    if(b.readUInt32LE(lo)!==0x04034b50)throw Error('Bad local header');
    const start=lo+30+b.readUInt16LE(lo+26)+b.readUInt16LE(lo+28),raw=b.subarray(start,start+len);
    const bytes=method===0?Buffer.from(raw):method===8?zlib.inflateRawSync(raw):null;
    if(!bytes||bytes.length!==size||crc32(bytes)!==crc)throw Error('ZIP integrity '+name);
    out.set(name,bytes);o+=46+nl+xl+cl;
  }
  return out;
}
function zipWrite(p, entries){
  if(fs.existsSync(abs(p)))throw Error('Refuse overwrite ZIP '+p);
  const parts=[],central=[];let offset=0;const names=new Set();
  for(const [name,bytes]of entries){
    if(names.has(name)||name.startsWith('/')||name.split('/').includes('..'))throw Error('Unsafe/duplicate output '+name);names.add(name);
    const n=Buffer.from(name),h=Buffer.alloc(30),c=Buffer.alloc(46),crc=crc32(bytes);
    h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(0x800,6);h.writeUInt32LE(crc,14);h.writeUInt32LE(bytes.length,18);h.writeUInt32LE(bytes.length,22);h.writeUInt16LE(n.length,26);
    c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(0x800,8);c.writeUInt32LE(crc,16);c.writeUInt32LE(bytes.length,20);c.writeUInt32LE(bytes.length,24);c.writeUInt16LE(n.length,28);c.writeUInt32LE(offset,42);
    parts.push(h,n,bytes);central.push(c,n);offset+=h.length+n.length+bytes.length;
  }
  const end=Buffer.alloc(22),cd=Buffer.concat(central);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(names.size,8);end.writeUInt16LE(names.size,10);end.writeUInt32LE(cd.length,12);end.writeUInt32LE(offset,16);
  fs.mkdirSync(path.dirname(abs(p)),{recursive:true});fs.writeFileSync(abs(p),Buffer.concat([...parts,cd,end]));
  const back=zipRead(p);if(back.size!==names.size)throw Error('ZIP readback count');for(const[n,b]of entries)if(sha(back.get(n))!==sha(b))throw Error('ZIP readback '+n);
  return {path:rel(p),sha256:hash(p),entries:[...back].map(([entry,b])=>({entry,sha256:sha(b),bytes:b.length})),complete_readback:true};
}
function classInfo(b){
 if(b.readUInt32BE(0)!==0xcafebabe)throw Error('Not a classfile');const cp=[];let o=10;
 for(let i=1;i<b.readUInt16BE(8);i++){
  const t=b[o++];if(t===1){const n=b.readUInt16BE(o);o+=2;cp[i]={t,s:b.subarray(o,o+n).toString('utf8')};o+=n;}
  else if(t===7||t===8||t===16||t===19||t===20){cp[i]={t,n:b.readUInt16BE(o)};o+=2;}
  else if(t===3||t===4||t===9||t===10||t===11||t===12||t===17||t===18)o+=4;
  else if(t===5||t===6){o+=8;i++;}else if(t===15)o+=3;else throw Error('Unknown constant '+t);
 }
 const access=b.readUInt16BE(o),thisIndex=b.readUInt16BE(o+2);o+=6;const owner=cp[cp[thisIndex].n].s;const interfaces=b.readUInt16BE(o);o+=2+interfaces*2;
 const attrs=()=>{const ns=[];const n=b.readUInt16BE(o);o+=2;for(let i=0;i<n;i++){ns.push(cp[b.readUInt16BE(o)].s);const l=b.readUInt32BE(o+2);o+=6+l;}return ns;};
 const members=()=>{const rows=[];const n=b.readUInt16BE(o);o+=2;for(let i=0;i<n;i++){const access=b.readUInt16BE(o),name=cp[b.readUInt16BE(o+2)].s,descriptor=cp[b.readUInt16BE(o+4)].s;o+=6;rows.push({access,name,descriptor,attributes:attrs()});}return rows;};
 const fields=members(),methods=members(),attributes=attrs();if(o!==b.length)throw Error('Class parse length');
 return {owner,major:b.readUInt16BE(6),access,synthetic:!!(access&0x1000),attributes,fields,methods};
}
module.exports={fs,path,ROOT,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,sha,hash,json,write,walk,inventory,pin,run,zipRead,zipWrite,classInfo};
