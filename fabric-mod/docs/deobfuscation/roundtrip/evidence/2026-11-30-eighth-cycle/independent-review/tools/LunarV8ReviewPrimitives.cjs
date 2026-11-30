'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),zlib=require('node:zlib'),cp=require('node:child_process');
const assert=(v,m)=>{if(!v)throw Error(m);},sha=b=>crypto.createHash('sha256').update(b).digest('hex'),json=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,'')),validSha=v=>typeof v==='string'&&/^[a-f0-9]{64}$/.test(v),norm=p=>path.resolve(p).toLowerCase();
const write=(p,v)=>{const text=JSON.stringify(v,null,2)+'\n';fs.writeFileSync(p,text,{flag:'wx'});assert(fs.readFileSync(p,'utf8')===text,'New receipt readback');};
const walk=p=>fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.relative(process.cwd(),path.join(p,e.name)).replaceAll('\\','/')]);
const table=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;}),crc=b=>{let c=0xffffffff;for(const x of b)c=table[(c^x)&255]^(c>>>8);return(c^0xffffffff)>>>0;};
const cache=new Map();
function zip(p){
 if(cache.has(p))return cache.get(p);const b=fs.readFileSync(p);let end=-1;
 for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--)if(b.readUInt32LE(i)===0x06054b50&&i+22+b.readUInt16LE(i+20)===b.length){end=i;break;}
 assert(end>=0&&!b.readUInt16LE(end+4)&&!b.readUInt16LE(end+6),'ZIP end/disk');const count=b.readUInt16LE(end+10),start=b.readUInt32LE(end+16);let at=start;const entries=new Map();
 assert(count===b.readUInt16LE(end+8)&&count<4096&&start+b.readUInt32LE(end+12)===end,'ZIP directory bounds');
 for(let i=0;i<count;i++){
  assert(b.readUInt32LE(at)===0x02014b50,'ZIP central signature');const flags=b.readUInt16LE(at+8),method=b.readUInt16LE(at+10),checksum=b.readUInt32LE(at+16),packedSize=b.readUInt32LE(at+20),size=b.readUInt32LE(at+24),n=b.readUInt16LE(at+28),extra=b.readUInt16LE(at+30),comment=b.readUInt16LE(at+32),local=b.readUInt32LE(at+42),name=b.subarray(at+46,at+46+n).toString('utf8');
  assert(!(flags&1)&&[0,8].includes(method)&&size<=32*1024*1024&&!entries.has(name)&&!/[\\:]/.test(name)&&!name.split('/').some(x=>!x||x==='.'||x==='..'),'ZIP member safety');
  assert(b.readUInt32LE(local)===0x04034b50&&b.readUInt16LE(local+8)===method,'ZIP local header');const ln=b.readUInt16LE(local+26),data=local+30+ln+b.readUInt16LE(local+28);
  assert(b.subarray(local+30,local+30+ln).toString('utf8')===name&&data+packedSize<=start,'ZIP local binding');const packed=b.subarray(data,data+packedSize),bytes=method?zlib.inflateRawSync(packed,{maxOutputLength:32*1024*1024}):packed;
  assert(bytes.length===size&&crc(bytes)===checksum,'ZIP member CRC/size');entries.set(name,{sha256:sha(bytes),bytes:size});at+=46+n+extra+comment;
 }
 assert(at===end,'ZIP complete membership');cache.set(p,entries);return entries;
}
function archive(meta){const p=typeof meta.archive==='string'?meta.archive:meta.archive.path,h=meta.sha256||meta.archive.sha256;assert(sha(fs.readFileSync(p))===h,'Bound archive SHA');const entries=zip(p);assert(entries.size===meta.entries.length,'Bound archive count');for(const r of meta.entries)assert(entries.get(r.entry)?.sha256===r.sha256&&entries.get(r.entry)?.bytes===r.bytes,'Bound archive member');return entries;}
function safe(p,scope){const relative=path.relative(process.cwd(),path.resolve(p)).replaceAll('\\','/'),m=/^decompiled\/roundtrip-candidates\/([^/]*-v8)\//.exec(relative);assert(!m||m[1]===scope,'Reference reaches another eighth-cycle scope');}
function inventory(scope,hash,count){const root='decompiled/roundtrip-candidates/'+scope+'/',doc='fabric-mod/docs/deobfuscation/roundtrip/'+scope+'.md',bytes=fs.readFileSync(root+'inventory.json'),inv=JSON.parse(bytes),rows=inv.files||inv.artifacts||inv.rows||inv.durableArtifacts;assert(sha(bytes)===hash&&Array.isArray(rows)&&rows.length===count,'Terminal inventory SHA/count');const ids=new Set();for(const r of rows){assert((r.path.startsWith(root)||r.path===doc)&&!/[\\:]/.test(r.path)&&!r.path.split('/').some(x=>!x||x==='.'||x==='..')&&validSha(r.sha256)&&!ids.has(norm(r.path)),'Artifact ownership/path/SHA');ids.add(norm(r.path));}assert(JSON.stringify([...walk(root).filter(p=>p!==root+'inventory.json'),doc].sort())===JSON.stringify(rows.map(r=>r.path).sort()),'Full durable filesystem membership');const ignored=cp.spawnSync('git',['--no-pager','check-ignore','--no-index','--stdin'],{input:rows.map(r=>r.path).join('\n')+'\n',encoding:'utf8'});assert(!ignored.error&&[0,1].includes(ignored.status),'Ignore query');return{root,doc,rows,ignored:(ignored.stdout||'').trim().split(/\r?\n/).filter(Boolean)};}
module.exports={fs,path,zlib,assert,sha,json,validSha,norm,write,walk,zip,archive,safe,inventory,cache};
