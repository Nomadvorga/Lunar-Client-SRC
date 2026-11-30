'use strict';
const {fs,zlib,assert,sha}=require('./LunarV8ReviewPrimitives.cjs');
const table=Array.from({length:256},(_,v)=>{for(let k=0;k<8;k++)v=v&1?0xedb88320^(v>>>1):v>>>1;return v>>>0;});
function crc(b){let c=0xffffffff;for(const v of b)c=table[(c^v)&255]^(c>>>8);return(c^0xffffffff)>>>0;}
const cache=new Map();
function zip(file){
 if(cache.has(file))return cache.get(file);
 assert(!/[\\/]events-payload-v8[\\/]evidence[\\/]controls[\\/]/i.test(file),'Quarantined selector control must not be parsed');
 const b=fs.readFileSync(file);assert(b.length<=128*1024*1024&&b.length>=22,'Archive packed bound');let end=-1;
 for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--)if(b.readUInt32LE(i)===0x06054b50&&i+22+b.readUInt16LE(i+20)===b.length){end=i;break;}
 assert(end>=0&&!b.readUInt16LE(end+4)&&!b.readUInt16LE(end+6),'ZIP single-disk end');const count=b.readUInt16LE(end+10),start=b.readUInt32LE(end+16),length=b.readUInt32LE(end+12);
 assert(count<=20000&&count===b.readUInt16LE(end+8)&&start+length===end,'ZIP central bounds');let at=start,total=0;const rows=new Map(),names=new Set(),spans=[];
 for(let i=0;i<count;i++){
  assert(at+46<=end&&b.readUInt32LE(at)===0x02014b50,'ZIP central signature');const flags=b.readUInt16LE(at+8),method=b.readUInt16LE(at+10),sum=b.readUInt32LE(at+16),packed=b.readUInt32LE(at+20),size=b.readUInt32LE(at+24),n=b.readUInt16LE(at+28),extra=b.readUInt16LE(at+30),comment=b.readUInt16LE(at+32),local=b.readUInt32LE(at+42);
  assert(at+46+n+extra+comment<=end&&n>0,'ZIP central name bounds');const nb=b.subarray(at+46,at+46+n),name=nb.toString('utf8');
  assert(Buffer.from(name,'utf8').equals(nb)&&!(flags&1)&&[0,8].includes(method)&&size<=32*1024*1024&&packed!==0xffffffff&&local!==0xffffffff&&!b.readUInt16LE(at+34),'ZIP encoding, method, disk and size');
  assert(!/[\\:\x00]/.test(name)&&!name.split('/').some(p=>!p||p==='.'||p==='..')&&!names.has(name.toLowerCase()),'ZIP safe unique relative member');names.add(name.toLowerCase());
  total+=size;assert(total<=128*1024*1024&&local+30<=start&&b.readUInt32LE(local)===0x04034b50&&b.readUInt16LE(local+6)===flags&&b.readUInt16LE(local+8)===method,'ZIP local header and expansion bound');
  const ln=b.readUInt16LE(local+26),le=b.readUInt16LE(local+28),data=local+30+ln+le;assert(data+packed<=start&&b.subarray(local+30,local+30+ln).equals(nb),'ZIP local name/data binding');
  if(!(flags&8))assert(b.readUInt32LE(local+14)===sum&&b.readUInt32LE(local+18)===packed&&b.readUInt32LE(local+22)===size,'ZIP local size/CRC binding');
  const bytes=method===8?zlib.inflateRawSync(b.subarray(data,data+packed),{maxOutputLength:32*1024*1024}):b.subarray(data,data+packed);assert(bytes.length===size&&crc(bytes)===sum,'ZIP expanded CRC/size');rows.set(name,{sha256:sha(bytes),bytes:size});spans.push([local,data+packed]);at+=46+n+extra+comment;
 }
 assert(at===end,'ZIP complete central membership');spans.sort((a,b)=>a[0]-b[0]);for(let i=1;i<spans.length;i++)assert(spans[i-1][1]<=spans[i][0],'ZIP overlapping members');cache.set(file,rows);return rows;
}
module.exports={zip,cache};
