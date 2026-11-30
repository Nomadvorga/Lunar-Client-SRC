'use strict';
// Read-only original-container inspection preserves its two distinct license resources.
// This exception is pinned to the exact original SHA and never applies to class paths.
const fs=require('node:fs'),zlib=require('node:zlib'),assert=require('node:assert/strict');
const {sha}=require('./LunarSavedBinaryReviewV9.cjs'),need=(x,m)=>assert(x,m);
const table=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=(n&1)?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
const crc=b=>{let n=0xffffffff;for(const v of b)n=table[(n^v)&255]^(n>>>8);return (n^0xffffffff)>>>0;};
module.exports=function original(file){
 const b=fs.readFileSync(file);need(sha(b)==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Exact original SHA only');
 need(b.length>=22&&b.length<=128*1024*1024,'Packed bound');const u16=p=>b.readUInt16LE(p),u32=p=>b.readUInt32LE(p);let end=-1;
 for(let p=b.length-22;p>=Math.max(0,b.length-65557);p--)if(u32(p)===0x06054b50&&p+22+u16(p+20)===b.length){end=p;break;}
 need(end>=0&&u16(end+4)===0&&u16(end+6)===0&&u16(end+8)===u16(end+10),'Single disk');const count=u16(end+10),cd=u32(end+16),cdSize=u32(end+12);need(count<20000&&cd!==0xffffffff&&cdSize!==0xffffffff&&cd+cdSize===end,'Bounded non-ZIP64 directory');
 const out=new Map(),fold=new Map(),ranges=[],resourceCasePairs=[];let p=cd,total=0;
 for(let i=0;i<count;i++){
  need(p+46<=end&&u32(p)===0x02014b50,'Central header');const flags=u16(p+8),method=u16(p+10),c=u32(p+16),packed=u32(p+20),size=u32(p+24),nl=u16(p+28),xl=u16(p+30),cl=u16(p+32),local=u32(p+42);
  need(u16(p+34)===0&&u16(p+6)<45&&!(flags&~0x80e)&&(method===0||method===8)&&size<=32*1024*1024&&packed<=128*1024*1024&&local!==0xffffffff,'Member bounds/flags/method');need(p+46+nl+xl+cl<=end,'Central name bounds');
  const raw=b.subarray(p+46,p+46+nl),name=raw.toString('utf8'),directory=name.endsWith('/'),safe=directory?name.slice(0,-1):name;
  need(name.length>0&&Buffer.from(name).equals(raw)&&!/[\\:\x00-\x1f]/.test(name)&&!name.startsWith('/')&&safe.split('/').every(s=>s&&s!=='.'&&s!=='..')&&!out.has(name),'Safe exact-unique names');const prior=fold.get(name.toLowerCase());
  if(prior){need(prior==='META-INF/LICENSE.txt'&&name==='META-INF/license.txt','Only known distinct nonclass license resource pair');resourceCasePairs.push([prior,name]);}fold.set(name.toLowerCase(),name);
  need(local+30<=cd&&u32(local)===0x04034b50&&u16(local+6)===flags&&u16(local+8)===method,'Local-central header');const ln=u16(local+26),lx=u16(local+28),start=local+30+ln+lx,stop=start+packed;need(stop<=cd&&b.subarray(local+30,local+30+ln).equals(raw),'Local name/bounds');
  const lc=u32(local+14),lp=u32(local+18),ls=u32(local+22);let boundary=stop;
  if(flags&8){need((lc===0||lc===c)&&(lp===0||lp===packed)&&(ls===0||ls===size),'Descriptor header agreement');let d=stop;if(u32(d)===0x08074b50)d+=4;need(d+12<=cd&&u32(d)===c&&u32(d+4)===packed&&u32(d+8)===size,'Descriptor CRC-size');boundary=d+12;}else need(lc===c&&lp===packed&&ls===size,'Local CRC-size');
  total+=size;need(total<=128*1024*1024,'Expanded bound');const data=method===0?b.subarray(start,stop):zlib.inflateRawSync(b.subarray(start,stop),{maxOutputLength:32*1024*1024});need(data.length===size&&crc(data)===c&&(!directory||size===0),'Readback CRC-size');out.set(name,{sha256:sha(data),bytes:size,data,directory});ranges.push([local,boundary]);p+=46+nl+xl+cl;
 }
 need(p===cd+cdSize&&resourceCasePairs.length===1,'Complete directory and preserved original resource qualification');ranges.sort((a,b)=>a[0]-b[0]);for(let i=0;i<ranges.length;i++)need(ranges[i][1]<=cd&&(!i||ranges[i-1][1]<=ranges[i][0]),'No overlapping members');return {sha256:sha(b),bytes:b.length,expanded:total,members:out,resourceCasePairs,extracted:false};
};
