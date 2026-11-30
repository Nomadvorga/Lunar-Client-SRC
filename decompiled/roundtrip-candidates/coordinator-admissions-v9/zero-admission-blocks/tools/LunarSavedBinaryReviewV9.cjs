'use strict';
// Independent static readers. No sealed agent module, class loading or JVM call.
const fs=require('node:fs'),zlib=require('node:zlib'),crypto=require('node:crypto'),assert=require('node:assert/strict');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const need=(v,m)=>assert(v,m);
const crcTable=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=(n&1)?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
function crc(b){let n=0xffffffff;for(const c of b)n=crcTable[(n^c)&255]^(n>>>8);return (n^0xffffffff)>>>0;}
function zip(file){
 need(!/[\\/]evidence[\\/]controls[\\/]/i.test(file),'Quarantine all selector/control archives before parsing');
 const b=fs.readFileSync(file),u16=p=>b.readUInt16LE(p),u32=p=>b.readUInt32LE(p);
 need(b.length>=22&&b.length<=128*1024*1024,'ZIP packed bound');let end=-1;
 for(let p=b.length-22;p>=Math.max(0,b.length-65557);p--)if(u32(p)===0x06054b50&&p+22+u16(p+20)===b.length){end=p;break;}
 need(end>=0&&u16(end+4)===0&&u16(end+6)===0&&u16(end+8)===u16(end+10),'Single-disk ZIP');
 const count=u16(end+10),cdSize=u32(end+12),cd=u32(end+16);need(count<20000&&cd!==0xffffffff&&cdSize!==0xffffffff&&cd+cdSize===end,'Bounded non-ZIP64 central directory');
 const out=new Map(),fold=new Set(),ranges=[];let p=cd,total=0;
 for(let i=0;i<count;i++){
  need(p+46<=end&&u32(p)===0x02014b50,'Central header');const flags=u16(p+8),method=u16(p+10),c=u32(p+16),packed=u32(p+20),size=u32(p+24),nl=u16(p+28),xl=u16(p+30),cl=u16(p+32),local=u32(p+42);
  need(u16(p+34)===0&&u16(p+6)<45&&!(flags&~0x80e)&&(method===0||method===8)&&size<=32*1024*1024&&packed<=128*1024*1024&&local!==0xffffffff,'Supported bounded ZIP member');
  need(p+46+nl+xl+cl<=end,'Central name bounds');const raw=b.subarray(p+46,p+46+nl),name=raw.toString('utf8'),directory=name.endsWith('/'),safe=directory?name.slice(0,-1):name;
  need(name.length>0&&Buffer.from(name,'utf8').equals(raw)&&!/[\\:\x00-\x1f]/.test(name)&&!name.startsWith('/')&&safe.split('/').every(s=>s&&s!=='.'&&s!=='..')&&!fold.has(name.toLowerCase()),'Safe casefold-unique member');fold.add(name.toLowerCase());
  need(local+30<=cd&&u32(local)===0x04034b50&&u16(local+6)===flags&&u16(local+8)===method,'Local/central identity');const ln=u16(local+26),lx=u16(local+28),start=local+30+ln+lx,stop=start+packed;
  need(stop<=cd&&b.subarray(local+30,local+30+ln).equals(raw),'Local name/bounds');
  const lc=u32(local+14),lp=u32(local+18),ls=u32(local+22);let boundary=stop;
  if(flags&8){need((lc===0||lc===c)&&(lp===0||lp===packed)&&(ls===0||ls===size),'Descriptor header agreement');let d=stop;if(u32(d)===0x08074b50)d+=4;need(d+12<=cd&&u32(d)===c&&u32(d+4)===packed&&u32(d+8)===size,'Data descriptor');boundary=d+12;}
  else need(lc===c&&lp===packed&&ls===size,'Local CRC and sizes');
  total+=size;need(total<=128*1024*1024,'ZIP total expanded bound');
  const data=method===0?b.subarray(start,stop):zlib.inflateRawSync(b.subarray(start,stop),{maxOutputLength:32*1024*1024});
  need(data.length===size&&crc(data)===c&&(!directory||size===0),'Expanded size and CRC');out.set(name,{sha256:sha(data),bytes:size,data,directory});ranges.push([local,boundary]);p+=46+nl+xl+cl;
 }
 need(p===cd+cdSize,'Complete central directory');ranges.sort((a,b)=>a[0]-b[0]);for(let i=0;i<ranges.length;i++)need(ranges[i][1]<=cd&&(!i||ranges[i-1][1]<=ranges[i][0]),'Nonoverlapping local members');
 return {sha256:sha(b),bytes:b.length,expanded:total,members:out};
}
function mutf(b){let s='';for(let p=0;p<b.length;){const a=b[p++];if(a<128)s+=String.fromCharCode(a);else if((a&224)===192){need(p<b.length&&(b[p]&192)===128,'Modified UTF8');s+=String.fromCharCode(((a&31)<<6)|(b[p++]&63));}else{need((a&240)===224&&p+1<b.length&&(b[p]&192)===128&&(b[p+1]&192)===128,'Modified UTF8 triplet');s+=String.fromCharCode(((a&15)<<12)|((b[p++]&63)<<6)|(b[p++]&63));}}return s;}
function clazz(b){
 need(b.length<=32*1024*1024,'Class length');let p=0;const take=n=>{need(Number.isSafeInteger(n)&&n>=0&&p+n<=b.length,'Class bounds');const x=b.subarray(p,p+n);p+=n;return x;},u1=()=>take(1)[0],u2=()=>take(2).readUInt16BE(),u4=()=>take(4).readUInt32BE();
 need(u4()===0xcafebabe,'Class magic');const minor=u2(),major=u2(),count=u2(),cp=new Array(count);
 for(let i=1;i<count;i++){const tag=u1();switch(tag){case 1:cp[i]={tag,value:mutf(take(u2()))};break;case 3:case 4:take(4);cp[i]={tag};break;case 5:case 6:take(8);cp[i]={tag};i++;break;case 7:case 8:case 16:case 19:case 20:cp[i]={tag,index:u2()};break;case 9:case 10:case 11:case 12:case 17:case 18:cp[i]={tag,a:u2(),b:u2()};break;case 15:cp[i]={tag,kind:u1(),index:u2()};break;default:throw Error('Unsupported constant pool tag '+tag);}}
 const headerSha=sha(b.subarray(0,p)),utf=i=>{need(cp[i]?.tag===1,'UTF8 constant');return cp[i].value;},cls=i=>{if(!i)return null;need(cp[i]?.tag===7,'Class constant');return utf(cp[i].index);};
 function attrs(){const rows=[];for(let n=u2();n--;){const name=utf(u2()),length=u4(),start=p,data=take(length);rows.push({name,start,data});}return rows;}
 function codeAttrs(data){let q=0;const get=n=>{need(q+n<=data.length,'Code attribute bounds');const x=data.subarray(q,q+n);q+=n;return x;},v2=()=>get(2).readUInt16BE(),v4=()=>get(4).readUInt32BE();const limits=get(4),code=get(v4()),exceptions=get(v2()*8),nested=[];for(let n=v2();n--;){const name=utf(v2()),d=get(v4());if(name!=='StackMapTable')nested.push([name,sha(d)]);}need(q===data.length,'Code complete');return {limits:limits.toString('hex'),code:sha(code),exceptions:sha(exceptions),nested};}
 const normalized=a=>a.filter(x=>x.name!=='StackMapTable').map(x=>[x.name,x.name==='Code'?codeAttrs(x.data):sha(x.data)]);
 const access=u2(),name=cls(u2()),superName=cls(u2()),interfaces=[];for(let n=u2();n--;)interfaces.push(cls(u2()));
 const memberList=()=>{const list=[];for(let n=u2();n--;){const access=u2(),name=utf(u2()),descriptor=utf(u2()),a=attrs();list.push({access,name,descriptor,attributes:normalized(a)});}return list;};
 const fields=memberList(),methods=memberList(),a=attrs();need(p===b.length,'Class complete consumption');
 let nestHost=null,nestMembers=[],innerClasses=[],enclosing=null,sourceFile=null;
 for(const x of a){let q=0;const v=()=>{need(q+2<=x.data.length,'Native nesting attribute bounds');const n=x.data.readUInt16BE(q);q+=2;return n;};
  if(x.name==='NestHost')nestHost=cls(v());else if(x.name==='NestMembers'){for(let n=v();n--;)nestMembers.push(cls(v()));}
  else if(x.name==='InnerClasses'){for(let n=v();n--;)innerClasses.push({name:cls(v()),outer:cls(v()),inner:(()=>{const i=v();return i?utf(i):null;})(),access:v()});}
  else if(x.name==='EnclosingMethod'){const owner=cls(v()),i=v();if(i){need(cp[i]?.tag===12,'Enclosing name/type');enclosing={owner,name:utf(cp[i].a),descriptor:utf(cp[i].b)};}else enclosing={owner,name:null,descriptor:null};}
  else if(x.name==='SourceFile')sourceFile=utf(v());else continue;need(q===x.data.length,'Nesting attribute complete');
 }
 const nonStackMapDigest=sha(Buffer.from(JSON.stringify({headerSha,access,name,superName,interfaces,fields,methods,attributes:normalized(a)})));
 return {minor,major,access,name,super:superName,interfaces,nestHost,nestMembers,innerClasses,enclosing,sourceFile,nonStackMapDigest,sha256:sha(b),bytes:b.length};
}
module.exports={zip,clazz,sha,need};
