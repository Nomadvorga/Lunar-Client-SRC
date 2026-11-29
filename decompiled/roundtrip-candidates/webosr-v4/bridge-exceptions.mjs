import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';

export const hashBytes=b=>crypto.createHash('sha256').update(b).digest('hex');
export function parseClass(b) {
  let p=0;
  const u1=()=>b.readUInt8(p++),u2=()=>{const v=b.readUInt16BE(p);p+=2;return v;},u4=()=>{const v=b.readUInt32BE(p);p+=4;return v;};
  if(u4()!==0xcafebabe) throw Error('Bad class magic');
  const minor=u2(),major=u2(),cp=Array(u2()),tags=[];
  for(let i=1;i<cp.length;i++) {
    const t=tags[i]=u1();
    switch(t) {
      case 1:{const n=u2();cp[i]=b.subarray(p,p+n).toString('utf8');p+=n;break;}
      case 3:case 4:p+=4;break;
      case 5:case 6:p+=8;i++;break;
      case 7:case 8:case 16:case 19:case 20:cp[i]=u2();break;
      case 9:case 10:case 11:case 12:case 17:case 18:p+=4;break;
      case 15:p+=3;break;
      default:throw Error('Unsupported CP tag '+t);
    }
    if(p>b.length) throw Error('Truncated CP');
  }
  const utf=i=>{if(tags[i]!==1) throw Error('Invalid UTF ref');return cp[i];};
  const cls=i=>{if(tags[i]!==7) throw Error('Invalid class ref');return utf(cp[i]);};
  const attrs=()=>{
    const countOffset=p,n=u2(),items=[];
    for(let i=0;i<n;i++){const start=p,name=utf(u2()),len=u4(),data=p;p+=len;if(p>b.length)throw Error('Truncated attribute');items.push({name,start,data,end:p,length:len});}
    return {countOffset,count:n,items};
  };
  const flags=u2(),name=cls(u2()),superIndex=u2(),parent=superIndex?cls(superIndex):null;
  const interfaces=[];for(let n=u2();n>0;n--)interfaces.push(cls(u2()));
  const members=()=>{const a=[];for(let n=u2();n>0;n--){const access=u2(),name=utf(u2()),descriptor=utf(u2()),attributes=attrs();a.push({access,name,descriptor,attributes});}return a;};
  const fields=members(),methods=members(),attributes=attrs();
  if(p!==b.length) throw Error('Class framing mismatch');
  return {minor,major,flags,name,parent,interfaces,fields,methods,attributes,cp,tags,cls,utf};
}

export function stripBridgeExceptions(input,output,receipt) {
  if(fs.existsSync(output)||fs.existsSync(receipt)) throw Error('Destination exists');
  const b=fs.readFileSync(input),c=parseClass(b);
  if(c.name!=='com/moonsworth/webosr/wrappers/NativeFuture') throw Error('Unexpected owner');
  const expected=new Map([
    ['()Ljava/lang/Object;',['java/lang/InterruptedException','java/util/concurrent/ExecutionException']],
    ['(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;',['java/lang/InterruptedException','java/util/concurrent/ExecutionException','java/util/concurrent/TimeoutException']]
  ]);
  const edits=[],removed=[];
  for(const m of c.methods) {
    if(m.name!=='get'||!expected.has(m.descriptor)) continue;
    if(m.access!==0x1041) throw Error('Expected public synthetic bridge flags');
    const matches=m.attributes.items.filter(a=>a.name==='Exceptions');
    if(matches.length!==1) throw Error('Expected one Exceptions attribute');
    const a=matches[0],n=b.readUInt16BE(a.data),exceptions=[];
    if(a.length!==2+2*n) throw Error('Bad Exceptions length');
    for(let i=0;i<n;i++) exceptions.push(c.cls(b.readUInt16BE(a.data+2+2*i)));
    if(JSON.stringify(exceptions)!==JSON.stringify(expected.get(m.descriptor))) throw Error('Unexpected bridge exceptions');
    const count=Buffer.alloc(2);count.writeUInt16BE(m.attributes.count-1);
    edits.push({start:m.attributes.countOffset,end:m.attributes.countOffset+2,bytes:count},{start:a.start,end:a.end,bytes:Buffer.alloc(0)});
    removed.push({name:m.name,descriptor:m.descriptor,flags:m.access,exceptions,attribute_offset:a.start,attribute_bytes:a.end-a.start,attribute_sha256:hashBytes(b.subarray(a.start,a.end))});
  }
  if(removed.length!==2) throw Error('Expected exactly two bridges');
  edits.sort((a,b)=>a.start-b.start);let at=0;const chunks=[];
  for(const e of edits){if(e.start<at)throw Error('Overlapping edits');chunks.push(b.subarray(at,e.start),e.bytes);at=e.end;}
  chunks.push(b.subarray(at));const out=Buffer.concat(chunks),parsed=parseClass(out);
  const code=c.methods.map(m=>m.attributes.items.filter(a=>a.name==='Code').map(a=>hashBytes(b.subarray(a.start,a.end))));
  const afterCode=parsed.methods.map(m=>m.attributes.items.filter(a=>a.name==='Code').map(a=>hashBytes(out.subarray(a.start,a.end))));
  if(JSON.stringify(code)!==JSON.stringify(afterCode))throw Error('Code attribute changed');
  fs.mkdirSync(path.dirname(output),{recursive:true});fs.writeFileSync(output,out,{flag:'wx'});
  const r={policy:'candidate-only-remove-exceptions-on-two-validated-synthetic-bridges-v1',original_input_accepted:false,input,input_sha256:hashBytes(b),output,output_sha256:hashBytes(out),removed,bytes_before:b.length,bytes_after:out.length,code_attributes_byte_identical:true,all_other_bytes_preserved:true,allowed_edits:edits.map(e=>({start:e.start,end:e.end,replacement_hex:e.bytes.toString('hex')}))};
  fs.mkdirSync(path.dirname(receipt),{recursive:true});fs.writeFileSync(receipt,JSON.stringify(r,null,2)+'\n',{flag:'wx'});return r;
}

if(process.argv[2]==='strip') stripBridgeExceptions(process.argv[3],process.argv[4],process.argv[5]);
