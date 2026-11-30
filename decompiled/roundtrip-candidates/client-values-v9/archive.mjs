import zlib from 'node:zlib';
import fs from 'node:fs';
import {sha,write,json} from './evidence-lib.mjs';
const table=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=(n&1)?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
function crc(b){let n=0xffffffff;for(const v of b)n=table[(n^v)&255]^(n>>>8);return (n^0xffffffff)>>>0;}
export function unzip(b){
  let end=b.length-22;while(end>=Math.max(0,b.length-65557)&&b.readUInt32LE(end)!==0x06054b50)end--;
  if(end<0)throw Error('ZIP EOCD missing');
  const count=b.readUInt16LE(end+10),entries=[];let p=b.readUInt32LE(end+16);
  for(let i=0;i<count;i++){
    if(b.readUInt32LE(p)!==0x02014b50)throw Error('ZIP central record');
    const method=b.readUInt16LE(p+10),compressed=b.readUInt32LE(p+20),length=b.readUInt32LE(p+24),nl=b.readUInt16LE(p+28),el=b.readUInt16LE(p+30),cl=b.readUInt16LE(p+32),off=b.readUInt32LE(p+42),name=b.subarray(p+46,p+46+nl).toString('utf8'),checksum=b.readUInt32LE(p+16);
    entries.push({name,length,compressed,method,index:i,bytes(){if(b.readUInt32LE(off)!==0x04034b50)throw Error('ZIP local record');const start=off+30+b.readUInt16LE(off+26)+b.readUInt16LE(off+28),data=b.subarray(start,start+compressed);const out=method===0?data:method===8?zlib.inflateRawSync(data):null;if(!out||out.length!==length||crc(out)!==checksum)throw Error('ZIP payload integrity '+name);return out;}});p+=46+nl+el+cl;
  }return entries;
}
export function exact(entries,name){const hits=entries.filter(e=>e.name===name),aliases=entries.filter(e=>e.name.toLowerCase()===name.toLowerCase()),mr=entries.filter(e=>/^META-INF\/versions\/\d+\//.test(e.name)&&e.name.replace(/^META-INF\/versions\/\d+\//,'')===name);if(hits.length!==1||aliases.length!==1||mr.length)throw Error('Ambiguous/missing/MR supplier '+name);return hits[0].bytes();}
export function archive(file,entries){
  const parts=[],central=[];let offset=0;const seen=new Set();
  for(const {name,bytes} of entries){if(seen.has(name.toLowerCase())||name.includes('..')||name.startsWith('/'))throw Error('Unsafe ZIP entry '+name);seen.add(name.toLowerCase());const nb=Buffer.from(name),checksum=crc(bytes),l=Buffer.alloc(30);l.writeUInt32LE(0x04034b50);l.writeUInt16LE(20,4);l.writeUInt16LE(0x800,6);l.writeUInt32LE(checksum,14);l.writeUInt32LE(bytes.length,18);l.writeUInt32LE(bytes.length,22);l.writeUInt16LE(nb.length,26);parts.push(l,nb,bytes);const c=Buffer.alloc(46);c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(0x800,8);c.writeUInt32LE(checksum,16);c.writeUInt32LE(bytes.length,20);c.writeUInt32LE(bytes.length,24);c.writeUInt16LE(nb.length,28);c.writeUInt32LE(offset,42);central.push(c,nb);offset+=30+nb.length+bytes.length;}
  const cb=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(entries.length,8);end.writeUInt16LE(entries.length,10);end.writeUInt32LE(cb.length,12);end.writeUInt32LE(offset,16);const bytes=Buffer.concat([...parts,cb,end]);write(file,bytes);
  const loaded=unzip(fs.readFileSync(file));if(loaded.length!==entries.length)throw Error('Archive entry count');
  const inventory=loaded.map((e,i)=>{const b=e.bytes();if(e.name!==entries[i].name||!b.equals(entries[i].bytes))throw Error('Archive readback');return {entry:e.name,sha256:sha(b),bytes:b.length};});
  const report={path:file,sha256:sha(bytes),bytes:bytes.length,entryCount:inventory.length,fullReadbackVerified:true,entries:inventory};json(file+'.inventory.json',report);return report;
}
export function metadata(b){
  let p=0;const u1=()=>b[p++],u2=()=>{const v=b.readUInt16BE(p);p+=2;return v;},u4=()=>{const v=b.readUInt32BE(p);p+=4;return v;};
  if(u4()!==0xcafebabe)throw Error('Class magic');const minor=u2(),major=u2(),count=u2(),cp=Array(count);
  for(let i=1;i<count;i++){const tag=u1();switch(tag){case 1:{const n=u2();cp[i]={tag,text:b.subarray(p,p+n).toString('utf8')};p+=n;break;}case 3:case 4:p+=4;break;case 5:case 6:p+=8;i++;break;case 7:case 8:case 16:case 19:case 20:cp[i]={tag,index:u2()};break;case 9:case 10:case 11:case 12:case 17:case 18:cp[i]={tag,a:u2(),b:u2()};break;case 15:p+=3;break;default:throw Error('CP tag '+tag);}}
  const utf=i=>cp[i]?.text;const cn=i=>utf(cp[i]?.index);const flags=u2(),owner=cn(u2()),parent=cn(u2());const interfaces=Array.from({length:u2()},()=>cn(u2()));
  const unsupported=[];let sourceFile=null,nestMembers=[];const allAttrs=[];
  function attrs(place){const rows=[];for(let i=0,n=u2();i<n;i++){const name=utf(u2()),len=u4(),start=p,end=p+len;allAttrs.push({place,name,bytes:len});if(['Record','RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations'].includes(name))unsupported.push({place,name});if(name==='SourceFile')sourceFile=utf(u2());if(name==='NestMembers')nestMembers=Array.from({length:u2()},()=>cn(u2()));if(name==='Code'){u2();u2();const codeLen=u4();p+=codeLen;const exceptions=u2();p+=exceptions*8;attrs(place+'/Code');}p=end;rows.push({name,bytes:len});}return rows;}
  const members=kind=>Array.from({length:u2()},()=>{const access=u2(),name=utf(u2()),descriptor=utf(u2()),attributes=attrs(kind+':'+name+descriptor);return {access,name,descriptor,attributes};});
  const fields=members('field'),methods=members('method');attrs('class');
  const refs=new Set(cp.filter(x=>x?.tag===7).map(x=>utf(x.index)).filter(Boolean));for(const c of cp)if(c?.text)for(const m of c.text.matchAll(/L([A-Za-z_$][A-Za-z0-9_$/]*)(?:;|<)/g))refs.add(m[1]);
  if(p!==b.length)throw Error('Class trailing bytes');return {owner,major,minor,flags,parent,interfaces,sourceFile,nestMembers,fields,methods,unsupported,referencedOwners:[...refs].sort(),attributes:allAttrs};
}
