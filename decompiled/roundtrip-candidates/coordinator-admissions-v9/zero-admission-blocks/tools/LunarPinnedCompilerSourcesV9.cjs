'use strict';
// Read four selected source members, validating the complete pinned ZIP directory.
// Unselected payloads are not expanded or claimed CRC-verified.
const fs=require('node:fs'),zlib=require('node:zlib'),assert=require('node:assert/strict'),crypto=require('node:crypto');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const crcTable=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=(n&1)?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
const crc=b=>{let v=0xffffffff;for(const c of b)v=crcTable[(v^c)&255]^(v>>>8);return(v^0xffffffff)>>>0;};
function compilerSources(file){
 assert(!/[\\/]evidence[\\/]controls[\\/]/i.test(file));const b=fs.readFileSync(file);
 assert.equal(sha(b),'25ec3c49d851fda19da74aacef8cf33a67918026b9ac49d55e3b03af1baf4d4f');assert(b.length>=22&&b.length<=128*1024*1024);
 const wanted=new Set(['jdk.compiler/com/sun/tools/javac/comp/Attr.java','jdk.compiler/com/sun/tools/javac/comp/Check.java','jdk.compiler/com/sun/tools/javac/comp/TypeEnter.java','jdk.compiler/com/sun/tools/javac/jvm/ClassWriter.java']);
 const u16=p=>{assert(p>=0&&p+2<=b.length);return b.readUInt16LE(p);},u32=p=>{assert(p>=0&&p+4<=b.length);return b.readUInt32LE(p);};let end=-1;
 for(let q=b.length-22;q>=Math.max(0,b.length-65557);q--)if(u32(q)===0x06054b50&&q+22+u16(q+20)===b.length){end=q;break;}
 assert(end>=0&&u16(end+4)===0&&u16(end+6)===0&&u16(end+8)===u16(end+10));const count=u16(end+10),cdSize=u32(end+12),cd=u32(end+16);assert(count<20000&&cd+cdSize===end);
 let p=cd,total=0,selectedBytes=0;const seen=new Set(),ranges=[],members=new Map();
 for(let k=0;k<count;k++){
  assert(p+46<=end&&u32(p)===0x02014b50);const flags=u16(p+8),method=u16(p+10),checksum=u32(p+16),packed=u32(p+20),size=u32(p+24),nl=u16(p+28),xl=u16(p+30),cl=u16(p+32),local=u32(p+42);
  assert(u16(p+34)===0&&u16(p+6)<45&&!(flags&~0x80e)&&(method===0||method===8)&&size<=32*1024*1024&&packed<=128*1024*1024&&local!==0xffffffff);
  assert(p+46+nl+xl+cl<=end);const raw=b.subarray(p+46,p+46+nl),name=raw.toString('utf8'),directory=name.endsWith('/'),safe=directory?name.slice(0,-1):name;
  assert(name&&Buffer.from(name,'utf8').equals(raw)&&!/[\\:\x00-\x1f]/.test(name)&&!name.startsWith('/')&&safe.split('/').every(s=>s&&s!=='.'&&s!=='..')&&!seen.has(name.toLowerCase()));seen.add(name.toLowerCase());
  assert(local+30<=cd&&u32(local)===0x04034b50&&u16(local+6)===flags&&u16(local+8)===method);const ln=u16(local+26),lx=u16(local+28),start=local+30+ln+lx,stop=start+packed;assert(stop<=cd&&b.subarray(local+30,local+30+ln).equals(raw));
  const lc=u32(local+14),lp=u32(local+18),ls=u32(local+22);let bound=stop;
  if(flags&8){assert((lc===0||lc===checksum)&&(lp===0||lp===packed)&&(ls===0||ls===size));let d=stop;if(u32(d)===0x08074b50)d+=4;assert(d+12<=cd&&u32(d)===checksum&&u32(d+4)===packed&&u32(d+8)===size);bound=d+12;}
  else assert(lc===checksum&&lp===packed&&ls===size);
  total+=size;assert(total<=256*1024*1024&&(!directory||size===0));ranges.push([local,bound]);
  if(wanted.has(name)){const data=method===0?b.subarray(start,stop):zlib.inflateRawSync(b.subarray(start,stop),{maxOutputLength:4*1024*1024});selectedBytes+=data.length;assert(data.length===size&&crc(data)===checksum&&selectedBytes<=4*1024*1024);members.set(name,{data,bytes:size,sha256:sha(data)});}
  p+=46+nl+xl+cl;
 }
 assert.equal(p,cd+cdSize);ranges.sort((a,b)=>a[0]-b[0]);for(let i=0;i<ranges.length;i++)assert(ranges[i][1]<=cd&&(!i||ranges[i-1][1]<=ranges[i][0]));assert.equal(members.size,wanted.size);
 return{sha256:sha(b),bytes:b.length,centralMembers:count,declaredExpandedBytes:total,selectedBytes,members,unselectedPayloadsExpanded:false};
}
module.exports={compilerSources};
