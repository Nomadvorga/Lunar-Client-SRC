'use strict';
const {fs,path,own,build,base,targets,abs,rel,sha,pin,json,save,zip} = require('./lib.cjs');
function javap(label,owner) {
  const p=path.join(own,'evidence/commands/javap-'+label+'.stdout.txt');
  const text=fs.readFileSync(p,'utf8');
  const lines=text.split(/\r?\n/); const methods=[];let current=null;
  for(let i=0;i<lines.length;i++){
    if(/^  \S.*\);$/.test(lines[i])){
      const signature=lines[i].trim();const n=signature.slice(0,signature.indexOf('(')).split(' ').at(-1);
      current={name:n===owner.replaceAll('/','.')?'<init>':n,signature,javapLine:i+1,instructions:[]};methods.push(current);
    } else if(current && /^    descriptor: /.test(lines[i])) current.descriptor=lines[i].trim().slice('descriptor: '.length);
    else if(current && /stack=\d+, locals=\d+, args_size=\d+/.test(lines[i])){
      const m=/stack=(\d+), locals=(\d+), args_size=(\d+)/.exec(lines[i]);current.maxStack=+m[1];current.maxLocals=+m[2];
    }else if(current){
      const m=/^\s+(\d+):\s+([a-z][a-z0-9_]*)\b(.*)$/.exec(lines[i]);
      if(m)current.instructions.push({pc:+m[1],opcode:m[2],operand:m[3].trim(),javapLine:i+1});
    }
    if(lines[i]==='}') current=null;
  }
  for(const m of methods)if(!m.descriptor)throw Error('Unparsed method descriptor');
  return {owner,javap:pin(p),methods,text};
}
const dispatcher=base+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO';
const supplier=javap('original-suppliers',dispatcher+'$1');
const boot=supplier.text.split('BootstrapMethods:')[1];
if(!boot)throw Error('No bootstrap table');
const owners=new Map();
for(const m of boot.matchAll(/^  (\d+):[^\n]*\n[\s\S]*?REF_newInvokeSpecial ([^\s]+)\."<init>":\(\)V/gm))owners.set(+m[1],m[2]);
const ctor=supplier.methods.find(m=>m.name==='<init>');
const registrations=ctor.instructions.filter(i=>i.opcode==='invokedynamic').map((i,slot)=>{
  const m=/InvokeDynamic #(\d+):get:\(\)Ljava\/util\/function\/Supplier;/.exec(i.operand);if(!m)throw Error('Unexpected supplier descriptor');
  const bootstrap=+m[1];const owner=owners.get(bootstrap);if(!owner)throw Error('No bootstrap owner');
  return {slot,constructorPc:i.pc,bootstrap,owner,constructorDescriptor:'()V',supplierDescriptor:'()Ljava/util/function/Supplier;'};
});
if(registrations.length!==26||owners.size!==26||targets.some(t=>registrations[t.slot]?.owner!==t.owner))throw Error('Supplier order/count mismatch');
save(path.join(own,'evidence/supplier-order.json'),{status:'ORIGINAL_BYTECODE_CONFIRMS_26_ORDERED_SUPPLIERS',owner:supplier.owner,constructorDescriptor:ctor.descriptor,originalJavap:supplier.javap,registrations});
const original=zip('lunar-original.jar');
const closure=targets.map(t=>({slot:t.slot,owner:t.owner,entries:[...original.entries.keys()].filter(e=>e===t.owner+'.class'||(e.startsWith(t.owner+'$')&&e.endsWith('.class'))).sort().map(entry=>({entry,bytes:original.get(entry).length,sha256:sha(original.get(entry))}))}));
save(path.join(own,'evidence/original-source-closure.json'),{originalArchive:{path:'lunar-original.jar',bytes:original.bytes,sha256:original.sha256},closure,missingNestedClasses:[],classification:'Both complete source-owner closures are singletons; no original owner$*.class entry exists.'});
const flagDescriptor='(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Ljava/lang/String;ZLjava/lang/String;)V';
const copyDescriptor='(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)V';
const contracts=targets.map(t=>{
  const d=javap('original-'+t.slot,t.owner);
  const main=d.methods.find(m=>m.descriptor.includes('Ljava/lang/Object;Lcom/google/gson/JsonObject;'));
  if(!main)throw Error('Missing migration main method');
  const mappings=[];
  function literal(i){const s=/\/\/ String (.*)$/.exec(i.operand);if(!s)throw Error('Not a literal');return s[1];}
  main.instructions.forEach((ins,k)=>{
    if(ins.opcode!=='invokevirtual')return;
    if(ins.operand.includes(':'+flagDescriptor)){
      const b=main.instructions[k-2];if(!['iconst_0','iconst_1'].includes(b.opcode))throw Error('Nonliteral default');
      mappings.push({kind:'boolean-enabled-and-remove',key:literal(main.instructions[k-3]),default:b.opcode==='iconst_1',target:literal(main.instructions[k-1]),callPc:ins.pc,helperDescriptor:flagDescriptor});
    }else if(ins.operand.includes(':'+copyDescriptor))mappings.push({kind:'present-key-copy-and-remove',key:literal(main.instructions[k-2]),target:literal(main.instructions[k-1]),callPc:ins.pc,helperDescriptor:copyDescriptor});
  });
  const {text,...record}=d;
  return {slot:t.slot,...record,mainDescriptor:main.descriptor,booleanMappings:mappings.filter(m=>m.kind==='boolean-enabled-and-remove'),optionMappings:mappings.filter(m=>m.kind==='present-key-copy-and-remove')};
});
if(contracts[0].methods.length!==2||contracts[1].methods.length!==8)throw Error('Unexpected original method closure');
save(path.join(own,'evidence/bytecode-contracts.json'),{source:'Original JDK21 javap -p -c -s -v output, parsed statically; no target execution',contracts});

// Independently hash every class-file byte except nested StackMapTable
// payload/length and the containing Code length. The transform is not involved.
function nonFrame(bytes){
  let p=0;const excluded=[];const utf=new Map();const code=[];
  function u1(){return bytes.readUInt8(p++);}function u2(){const n=bytes.readUInt16BE(p);p+=2;return n;}function u4(){const n=bytes.readUInt32BE(p);p+=4;return n;}
  if(u4()!==0xcafebabe)throw Error('Class magic');p+=4;
  const cp=u2();for(let i=1;i<cp;i++)switch(u1()){
    case 1:{const n=u2();utf.set(i,bytes.toString('utf8',p,p+n));p+=n;break;}
    case 3:case 4:p+=4;break;case 5:case 6:p+=8;i++;break;
    case 7:case 8:case 16:case 19:case 20:p+=2;break;
    case 9:case 10:case 11:case 12:case 17:case 18:p+=4;break;case 15:p+=3;break;default:throw Error('CP tag');
  }
  p+=6;const interfaces=u2();p+=2*interfaces;
  function attrs(count,method){for(let a=0;a<count;a++){
    const name=utf.get(u2()),lenPos=p,len=u4(),end=p+len;
    if(name==='Code'&&method){
      excluded.push([lenPos,lenPos+4]);const maxStack=u2(),maxLocals=u2(),codeLength=u4();const codeStart=p;
      p+=codeLength;const handlers=u2();p+=handlers*8;const nested=u2();
      const record={...method,maxStack,maxLocals,codeLength,instructionBytesSha256:sha(bytes.subarray(codeStart,codeStart+codeLength)),frames:0};
      for(let n=0;n<nested;n++){
        const attr=utf.get(u2()),nPos=p,size=u4(),nEnd=p+size;
        if(attr==='StackMapTable'){excluded.push([nPos,nEnd]);record.frames++;}
        p=nEnd;
      }
      code.push(record);if(p!==end)throw Error('Code attribute framing');
    }else p=end;
  }}
  function members(count,isMethod){for(let m=0;m<count;m++){const access=u2(),name=utf.get(u2()),descriptor=utf.get(u2()),count=u2();attrs(count,isMethod?{name,descriptor,access}:null);}}
  members(u2(),false);members(u2(),true);attrs(u2(),null);if(p!==bytes.length)throw Error('Class framing');
  excluded.sort((a,b)=>a[0]-b[0]);const chunks=[];let offset=0;
  for(const [start,end]of excluded){if(start<offset||end>bytes.length)throw Error('Excluded interval');chunks.push(bytes.subarray(offset,start));offset=end;}
  chunks.push(bytes.subarray(offset));return {nonFrameBytesSha256:sha(Buffer.concat(chunks)),code,excludedRegions:excluded.length};
}
const preservation=targets.map(t=>{
  const raw=path.join(own,'artifacts/repaired',t.owner+'.class'),pruned=path.join(own,'artifacts/pruned',t.owner+'.class');
  const a=nonFrame(fs.readFileSync(raw)),b=nonFrame(fs.readFileSync(pruned));
  const same=a.nonFrameBytesSha256===b.nonFrameBytesSha256&&JSON.stringify(a.code)===JSON.stringify(b.code);
  if(!same)throw Error('Non-frame mutation');
  return {slot:t.slot,entry:t.owner+'.class',raw:pin(raw),pruned:pin(pruned),nonFrameBytesEqual:true,instructionBytesAndMaximaEqual:true,nonFrameBytesSha256:a.nonFrameBytesSha256,methods:a.code};
});
save(path.join(own,'evidence/independent-frame-preservation.json'),{status:'PASS',method:'Independent Node class-file parser omits only StackMapTable payload/length and containing Code length; all remaining bytes, methods, instruction bytes, maxima and exception tables must be byte-identical.',classes:preservation});
const manifestPaths=['decompiled/roundtrip-candidates/config-v3/evidence/baseline-manifest.json','decompiled/roundtrip-candidates/config-v4/adapted/manifest.json','decompiled/roundtrip-candidates/config-values-v9/accepted-entries.json'];
save(path.join(own,'evidence/config-candidate-review.json'),{manifests:manifestPaths.map(p=>{const d=json(p);return {manifest:pin(p),schema:d.schema,sources:d.sources||null,acceptedEntries:[...(d.ordinary||[]),...(d.adapted||[])].filter(x=>x.entry).map(x=>x.entry),requestedSlotsPresent:targets.map(t=>({slot:t.slot,present:fs.readFileSync(abs(p),'utf8').includes(t.owner+'.java')||fs.readFileSync(abs(p),'utf8').includes(t.owner+'.class')}))};}),historicalPlainManifestAbsent:'decompiled/roundtrip-candidates/config-v4/plain/manifest.json',savedPlainReceipt:pin('decompiled/roundtrip-candidates/config-v4/evidence/trial-01-plain.json'),distinction:'Config-v4 context CRRRHIIOROHIIOHRHHHRHOHIHCROHC is in the parent package; it is not slot24 with the same simple name in the nested migration package.'});
const prune=json(path.join(own,'evidence/pruning.json'));
console.log(JSON.stringify({suppliers:registrations.length,slots:registrations.slice(-2),contracts:contracts.map(c=>({slot:c.slot,methods:c.methods.length,booleanMappings:c.booleanMappings.length,optionMappings:c.optionMappings.length})),prunerSummary:prune.summary,independentFramePreservation:preservation.map(r=>({slot:r.slot,pass:r.nonFrameBytesEqual})),closure:closure.map(c=>({slot:c.slot,classes:c.entries.length}))},null,2));
