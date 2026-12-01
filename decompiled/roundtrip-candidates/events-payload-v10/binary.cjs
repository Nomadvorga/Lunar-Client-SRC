const zlib=require('node:zlib');
const {sha}=require('./lib.cjs');
const crcTable=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
function crc(b){let n=0xffffffff;for(const x of b)n=crcTable[(n^x)&255]^(n>>>8);return (n^0xffffffff)>>>0;}
function need(x,m){if(!x)throw Error(m);}
function unzip(b){
 let e=b.length-22;while(e>=Math.max(0,b.length-65557)&&b.readUInt32LE(e)!==0x06054b50)e--;
 need(e>=0,'ZIP end missing');need(b.readUInt16LE(e+4)===0&&b.readUInt16LE(e+6)===0,'multi-disk ZIP');
 const n=b.readUInt16LE(e+10), start=b.readUInt32LE(e+16);need(n!==65535&&start!==0xffffffff,'ZIP64 unsupported');
 const out=new Map(),fold=new Set();let p=start;
 for(let j=0;j<n;j++){
  need(b.readUInt32LE(p)===0x02014b50,'ZIP central signature');
  const flag=b.readUInt16LE(p+8),method=b.readUInt16LE(p+10),c=b.readUInt32LE(p+16),packed=b.readUInt32LE(p+20),size=b.readUInt32LE(p+24),nl=b.readUInt16LE(p+28),xl=b.readUInt16LE(p+30),cl=b.readUInt16LE(p+32),off=b.readUInt32LE(p+42);
  const name=b.subarray(p+46,p+46+nl).toString('utf8');
  need(!out.has(name),'duplicate ZIP member '+name);need(!name.startsWith('/')&&!name.includes('\\')&&!name.includes(':')&&!name.split('/').some(x=>x==='..'||x==='.'),'unsafe ZIP member');need(!(flag&1),'encrypted ZIP');
  if(name.endsWith('.class')){need(!fold.has(name.toLowerCase()),'case-fold collision '+name);fold.add(name.toLowerCase());need(!name.startsWith('META-INF/versions/'),'multi-release class selection rejected');}
  need(b.readUInt32LE(off)===0x04034b50,'ZIP local signature');const data=off+30+b.readUInt16LE(off+26)+b.readUInt16LE(off+28);
  out.set(name,{name,size,crc:c,get(){const packedBytes=b.subarray(data,data+packed);const result=method===0?packedBytes:method===8?zlib.inflateRawSync(packedBytes):(()=>{throw Error('ZIP method '+method);})();need(result.length===size&&crc(result)===c,'ZIP size/CRC '+name);return result;}});
  p+=46+nl+xl+cl;
 }
 need(p===start+b.readUInt32LE(e+12),'ZIP central length');return out;
}
function zip(entries){
 const locals=[],centrals=[];let pos=0;
 for(const [name,b] of [...entries].sort(([a],[b])=>a.localeCompare(b))){
  const n=Buffer.from(name),data=zlib.deflateRawSync(b,{level:6}),c=crc(b);const h=Buffer.alloc(30);
  h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(0x800,6);h.writeUInt16LE(8,8);h.writeUInt16LE(33,12);h.writeUInt32LE(c,14);h.writeUInt32LE(data.length,18);h.writeUInt32LE(b.length,22);h.writeUInt16LE(n.length,26);
  const d=Buffer.alloc(46);d.writeUInt32LE(0x02014b50);d.writeUInt16LE(20,4);d.writeUInt16LE(20,6);d.writeUInt16LE(0x800,8);d.writeUInt16LE(8,10);d.writeUInt16LE(33,14);d.writeUInt32LE(c,16);d.writeUInt32LE(data.length,20);d.writeUInt32LE(b.length,24);d.writeUInt16LE(n.length,28);d.writeUInt32LE(pos,42);
  locals.push(h,n,data);centrals.push(d,n);pos+=h.length+n.length+data.length;
 }
 const cs=Buffer.concat(centrals),e=Buffer.alloc(22);e.writeUInt32LE(0x06054b50);e.writeUInt16LE(entries.size,8);e.writeUInt16LE(entries.size,10);e.writeUInt32LE(cs.length,12);e.writeUInt32LE(pos,16);return Buffer.concat([...locals,cs,e]);
}
function info(b){
 let p=0;const u1=()=>b[p++],u2=()=>{const n=b.readUInt16BE(p);p+=2;return n;},u4=()=>{const n=b.readUInt32BE(p);p+=4;return n;};
 need(u4()===0xcafebabe,'class magic');const minor=u2(),major=u2(),count=u2(),cp=Array(count),tags=Array(count);
 for(let i=1;i<count;i++){const t=tags[i]=u1();switch(t){case 1:{const n=u2();cp[i]=b.subarray(p,p+n).toString('utf8');p+=n;break;}case 3:case 4:p+=4;break;case 5:case 6:p+=8;i++;break;case 7:case 8:case 16:case 19:case 20:cp[i]=u2();break;case 9:case 10:case 11:case 12:case 17:case 18:cp[i]=[u2(),u2()];break;case 15:cp[i]=[u1(),u2()];break;default:throw Error('CP tag '+t);}}
 const cls=i=>i?cp[cp[i]]:null,access=u2(),name=cls(u2()),parent=cls(u2());const interfaces=Array.from({length:u2()},()=>cls(u2()));
 function attrs(){return Array.from({length:u2()},()=>{const name=cp[u2()],size=u4(),start=p;p+=size;need(p<=b.length,'attribute bounds');return {name,bytes:size,sha256:sha(b.subarray(start,p)),start,end:p};});}
 function members(){return Array.from({length:u2()},()=>({access:u2(),name:cp[u2()],descriptor:cp[u2()],attributes:attrs()}));}
 const fields=members(),methods=members(),attributes=attrs();need(p===b.length,'class trailing bytes');
 const data={name,super:parent,major,minor,access,interfaces,fields,methods,attributes,nestHost:null,nestMembers:[],innerClasses:[],enclosing:null,sourceFile:null};
 for(const a of attributes){p=a.start;switch(a.name){case 'NestHost':data.nestHost=cls(u2());break;case 'NestMembers':data.nestMembers=Array.from({length:u2()},()=>cls(u2()));break;case 'InnerClasses':data.innerClasses=Array.from({length:u2()},()=>({name:cls(u2()),outer:cls(u2()),inner:cp[u2()]||null,access:u2()}));break;case 'SourceFile':data.sourceFile=cp[u2()];break;case 'EnclosingMethod':data.enclosing=cls(u2());break;}}
 data.classReferences=cp.flatMap((x,i)=>tags[i]===7?[cls(i)]:[]);data.utf8=cp.filter((x,i)=>tags[i]===1);data.sha256=sha(b);data.bytes=b.length;return data;
}
module.exports={unzip,zip,info,need};
