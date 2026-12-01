'use strict';
function need(ok,message){if(!ok)throw Error(message);}
function crc32(bytes){let value=0xffffffff;for(const byte of bytes){value^=byte;for(let i=0;i<8;i++)value=(value>>>1)^((value&1)?0xedb88320:0);}return(value^0xffffffff)>>>0;}
function zip(bytes){
  const zlib=require('node:zlib');
  let end=bytes.length-22;while(end>=Math.max(0,bytes.length-65557)&&bytes.readUInt32LE(end)!==0x06054b50)end--;
  need(end>=0,'ZIP end record');const count=bytes.readUInt16LE(end+10),central=bytes.readUInt32LE(end+16);need(count<65535&&central!==0xffffffff,'ZIP64 is not supported by this bounded reader');
  const entries=new Map();let at=central;
  for(let i=0;i<count;i++){
    need(bytes.readUInt32LE(at)===0x02014b50,'ZIP central header');
    const nameLength=bytes.readUInt16LE(at+28),extraLength=bytes.readUInt16LE(at+30),commentLength=bytes.readUInt16LE(at+32),name=bytes.toString('utf8',at+46,at+46+nameLength);
    need(!entries.has(name),'Duplicate ZIP entry '+name);
    entries.set(name,{method:bytes.readUInt16LE(at+10),crc:bytes.readUInt32LE(at+16),compressed:bytes.readUInt32LE(at+20),size:bytes.readUInt32LE(at+24),local:bytes.readUInt32LE(at+42)});
    at+=46+nameLength+extraLength+commentLength;
  }
  return{entries,get(name){const entry=entries.get(name);need(entry,'Missing ZIP entry '+name);need(bytes.readUInt32LE(entry.local)===0x04034b50,'ZIP local header '+name);const start=entry.local+30+bytes.readUInt16LE(entry.local+26)+bytes.readUInt16LE(entry.local+28),payload=bytes.subarray(start,start+entry.compressed),out=entry.method===0?payload:entry.method===8?zlib.inflateRawSync(payload):null;need(out&&out.length===entry.size,'ZIP size '+name);need(crc32(out)===entry.crc,'ZIP CRC '+name);return out;}};
}
function parse(bytes){
  let at=0;const take=n=>{need(at+n<=bytes.length,'Truncated class');const value=bytes.subarray(at,at+n);at+=n;return value;},u1=()=>take(1)[0],u2=()=>take(2).readUInt16BE(),u4=()=>take(4).readUInt32BE();
  need(u4()===0xcafebabe,'Class magic');const minor=u2(),major=u2(),constantCount=u2(),constant=[];
  for(let i=1;i<constantCount;i++){
    const tag=u1();
    if(tag===1)constant[i]={tag,value:take(u2()).toString('utf8')};
    else if([7,8,16,19,20].includes(tag))constant[i]={tag,index:u2()};
    else if([3,4,9,10,11,12,17,18].includes(tag))constant[i]={tag,raw:take(4).toString('hex')};
    else if(tag===5||tag===6){constant[i]={tag,raw:take(8).toString('hex')};i++;}
    else if(tag===15)constant[i]={tag,raw:take(3).toString('hex')};
    else throw Error('Unsupported constant-pool tag '+tag);
  }
  const utf=index=>{need(constant[index]?.tag===1,'UTF constant '+index);return constant[index].value;};
  const className=index=>{const row=constant[index];need(row?.tag===7,'Class constant '+index);return utf(row.index);};
  function attribute(){const name=utf(u2()),length=u4(),start=at,info=take(length);return{name,length,start,info};}
  function attributes(){const rows=[];for(let count=u2();count>0;count--)rows.push(attribute());return rows;}
  function codeAttribute(row){const info=row.info;let p=0;const read2=()=>{const v=info.readUInt16BE(p);p+=2;return v;},read4=()=>{const v=info.readUInt32BE(p);p+=4;return v;};const maxStack=read2(),maxLocals=read2(),codeLength=read4(),code=info.subarray(p,p+codeLength);p+=codeLength;const handlers=[];for(let count=read2();count>0;count--)handlers.push({start_pc:read2(),end_pc:read2(),handler_pc:read2(),catch_type:read2()});const nested=[];for(let count=read2();count>0;count--){const name=utf(read2()),length=read4(),raw=info.subarray(p,p+length);p+=length;nested.push({name,length,sha256:require('node:crypto').createHash('sha256').update(raw).digest('hex')});}need(p===info.length,'Code attribute length');return{max_stack:maxStack,max_locals:maxLocals,code_length:codeLength,code_sha256:require('node:crypto').createHash('sha256').update(code).digest('hex'),code,exception_table:handlers,nested_attributes:nested};}
  const access=u2(),thisIndex=u2(),superIndex=u2();
  for(let count=u2();count>0;count--)take(2);
  const fields=[];for(let count=u2();count>0;count--)fields.push({access:u2(),name:utf(u2()),descriptor:utf(u2()),attributes:attributes().map(x=>({name:x.name,length:x.length}))});
  const methods=[];for(let count=u2();count>0;count--){const method={access:u2(),name:utf(u2()),descriptor:utf(u2()),attributes:attributes()};const code=method.attributes.find(x=>x.name==='Code'),exceptions=method.attributes.find(x=>x.name==='Exceptions');if(code)method.code=codeAttribute(code);method.exceptions=[];if(exceptions){let p=0;const count=exceptions.info.readUInt16BE(p);p+=2;for(let i=0;i<count;i++){method.exceptions.push(className(exceptions.info.readUInt16BE(p)));p+=2;}}method.attribute_names=method.attributes.map(x=>x.name);delete method.attributes;methods.push(method);}
  const classAttributes=attributes();need(at===bytes.length,'Class trailing data');
  const references=[...new Set(constant.filter(x=>x?.tag===7).map(x=>utf(x.index)))].sort();
  return{minor,major,access,this_name:className(thisIndex),super_name:className(superIndex),fields,methods,class_attributes:classAttributes.map(x=>({name:x.name,length:x.length})),class_references:references};
}
module.exports={zip,parse,crc32};
