// Read-only byte audit. No Java compilation, target loading, transformation or oracle invocation.
const fs=require('fs'),path=require('path'),crypto=require('crypto'),zlib=require('zlib');
const own=__dirname,root=path.resolve(own,'../../..');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const load=p=>JSON.parse(fs.readFileSync(path.join(own,p),'utf8'));
const need=(test,msg)=>{if(!test)throw Error(msg)};
const destination=path.join(own,'evidence/preservation-readback.json');
need(!fs.existsSync(destination),'Audit receipt exists; no overwrite.');
function zip(relative){
 const file=path.join(root,relative),b=fs.readFileSync(file);let end=b.length-22;
 while(end>=Math.max(0,b.length-65558)&&b.readUInt32LE(end)!==0x06054b50)end--;
 need(end>=0,'ZIP EOCD absent');const count=b.readUInt16LE(end+10),entries=new Map();let at=b.readUInt32LE(end+16);
 for(let i=0;i<count;i++){
  need(b.readUInt32LE(at)===0x02014b50,'ZIP central signature');
  const method=b.readUInt16LE(at+10),compressed=b.readUInt32LE(at+20),size=b.readUInt32LE(at+24),nl=b.readUInt16LE(at+28),xl=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),offset=b.readUInt32LE(at+42);
  const name=b.toString('utf8',at+46,at+46+nl);need(/^[A-Za-z0-9_$/.-]+\.class$/.test(name)&&!name.includes('..')&&!name.startsWith('/')&&!entries.has(name),'Unsafe/duplicate/non-class ZIP entry');
  need(b.readUInt32LE(offset)===0x04034b50,'ZIP local signature');const start=offset+30+b.readUInt16LE(offset+26)+b.readUInt16LE(offset+28),raw=b.subarray(start,start+compressed);
  const bytes=method===0?raw:method===8?zlib.inflateRawSync(raw):null;need(bytes&&bytes.length===size,'ZIP payload length/compression');entries.set(name,bytes);at+=46+nl+xl+cl;
 }
 return{path:relative,sha256:sha(b),entries};
}
function inspect(b){
 let p=0;const u1=()=>b.readUInt8(p++),u2=()=>{const n=b.readUInt16BE(p);p+=2;return n},u4=()=>{const n=b.readUInt32BE(p);p+=4;return n};
 need(u4()===0xcafebabe,'Class magic');const minor=u2(),major=u2(),cpCount=u2(),utf=new Map(),patches=[],methods=[];
 for(let i=1;i<cpCount;i++){
  const tag=u1();if(tag===1){const n=u2();utf.set(i,b.toString('utf8',p,p+n));p+=n}
  else if([3,4,9,10,11,12,17,18].includes(tag))p+=4;
  else if([5,6].includes(tag)){p+=8;i++}
  else if([7,8,16,19,20].includes(tag))p+=2;
  else if(tag===15)p+=3;else throw Error('Unknown CP tag '+tag);
 }
 const cpEnd=p,constantPoolSha256=sha(b.subarray(8,cpEnd));
 p+=6;const interfaceCount=u2();p+=2*interfaceCount;
 function attributes(codeAllowed,method){
  const count=u2();for(let a=0;a<count;a++){
   const name=utf.get(u2()),lengthPosition=p,length=u4(),start=p,end=start+length;need(end<=b.length,'Attribute bounds');
   if(name==='Code'){
    need(codeAllowed&&!method.code,'Unexpected/duplicate Code');const maxStack=u2(),maxLocals=u2(),codeLength=u4(),codeStart=p;p+=codeLength;
    const exceptionStart=p,exceptions=u2();p+=8*exceptions;const exceptionEnd=p,nestedCount=u2(),frames=[];let removed=0;
    for(let j=0;j<nestedCount;j++){
     const nestedName=utf.get(u2()),nestedLengthPosition=p,nestedLength=u4(),nestedStart=p,nestedEnd=p+nestedLength;need(nestedEnd<=end,'Code attribute bounds');
     if(nestedName==='StackMapTable'){
      need(!frames.length,'Duplicate StackMapTable');frames.push({bytes:nestedLength,sha256:sha(b.subarray(nestedStart,nestedEnd)),frameCount:b.readUInt16BE(nestedStart)});removed+=nestedLength;
      patches.push({start:nestedLengthPosition,end:nestedStart,replacement:Buffer.alloc(4)},{start:nestedStart,end:nestedEnd,replacement:Buffer.alloc(0)});
     }
     p=nestedEnd;
    }
    need(p===end,'Code length mismatch');const normalizedLength=Buffer.alloc(4);normalizedLength.writeUInt32BE(length-removed);patches.push({start:lengthPosition,end:lengthPosition+4,replacement:normalizedLength});
    method.code={maxStack,maxLocals,codeLength,codeSha256:sha(b.subarray(codeStart,codeStart+codeLength)),exceptionTableSha256:sha(b.subarray(exceptionStart,exceptionEnd)),stackMapTables:frames};
   }
   p=end;
  }
 }
 const fields=u2();for(let i=0;i<fields;i++){p+=6;attributes(false,null)}
 const methodCount=u2();for(let i=0;i<methodCount;i++){const access=u2(),name=utf.get(u2()),descriptor=utf.get(u2()),method={name,descriptor,access};attributes(true,method);methods.push(method)}
 attributes(false,null);need(p===b.length,'Trailing class bytes');
 const chunks=[];let cursor=0;for(const patch of patches.sort((a,b)=>a.start-b.start)){need(patch.start>=cursor,'Overlapping normalization ranges');chunks.push(b.subarray(cursor,patch.start),patch.replacement);cursor=patch.end}chunks.push(b.subarray(cursor));
 return{minor,major,cpCount,cpEnd,constantPoolSha256,nonStackMapBytesSha256:sha(Buffer.concat(chunks)),methods};
}
const carry=load('evidence/carry-receipt.json'),measurement=load('evidence/measurement.json'),pruning=load('evidence/pruning.json');
const raw=zip(carry.rawClassArchive.path);need(raw.sha256===carry.rawClassArchive.sha256,'Raw archive identity');
const newArchive=measurement.newClassArchive?zip(measurement.newClassArchive.path):null;
need(raw.entries.size===3,'Raw archive must retain all three complete closures');
const records=[];
if(newArchive){
 need(newArchive.sha256===measurement.newClassArchive.sha256&&newArchive.entries.size===3,'New archive identity/completeness');
 for(const closure of carry.selectedCompleteClosures){
  need(closure.completeEmittedEntries.length===1,'Unexpected source closure');const entry=closure.completeEmittedEntries[0],before=raw.entries.get(entry),after=newArchive.entries.get(entry);
  need(before&&after&&sha(before)===closure.authenticCompilerClassSha256,'Carried raw identity');const proof=pruning.classes.find(c=>c.entry===entry);need(proof&&sha(after)===proof.output_sha256,'New class proof binding');
  const a=inspect(before),b=inspect(after);need(a.major===b.major&&a.minor===b.minor&&a.cpCount===b.cpCount&&a.constantPoolSha256===b.constantPoolSha256,'Constant pool/version changed');
  need(before.subarray(0,a.cpEnd).equals(after.subarray(0,b.cpEnd)),'CP/header bytes changed');
  need(a.nonStackMapBytesSha256===b.nonStackMapBytesSha256&&a.nonStackMapBytesSha256===proof.non_stackmap_bytes_sha256,'Bytes outside frame tables/enclosing lengths changed');
  const beforeCode=a.methods.map(m=>({...m,code:m.code?{...m.code,stackMapTables:undefined}:undefined})),afterCode=b.methods.map(m=>({...m,code:m.code?{...m.code,stackMapTables:undefined}:undefined}));
  need(JSON.stringify(beforeCode)===JSON.stringify(afterCode),'Instruction, maxima or exception table bytes changed');
  records.push({entry,source:closure.source,sourceSha256:closure.sourceSha256,rawSha256:sha(before),newSha256:sha(after),originalSha256:closure.originalClassSha256,completeSourceClosure:true,constantPoolAddedOrChanged:false,codeInstructionsMaximaAndExceptionsChanged:false,allNonStackMapBytesIdentical:true,nonStackMapBytesSha256:a.nonStackMapBytesSha256,rawClass:a,newClass:b});
 }
}
const strict=measurement.newStrictInvocationCount?load('evidence/strict.compact.json'):null;
if(strict){need(strict.selected===records.length,'Strict selected completeness');for(const record of records){const r=strict.results.find(r=>r.entry===record.entry);need(r&&r.recompiled_sha256===record.newSha256&&r.original_sha256===record.originalSha256,'Strict archive/source result mismatch');record.strictResult=r}}
const result={schema:'apollo-api-frame-v5-independent-byte-readback-v1',compilerInvocations:0,javaInvocations:0,transformationsInvoked:0,strictInvocations:0,targetClassesLoadedOrExecuted:false,rawArchive:{path:raw.path,sha256:raw.sha256},newArchive:newArchive?{path:newArchive.path,sha256:newArchive.sha256}:null,classes:records};
fs.writeFileSync(destination,JSON.stringify(result,null,2)+'\n',{flag:'wx'});console.log('Read back '+records.length+' complete adapted closures; unchanged constant pools, instructions, maxima, exception tables and all non-frame bytes.');
