// Explanatory javap comparison only. This does not alter or replace the strict oracle.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
const own=import.meta.dirname, ev=path.join(own,'evidence');
const sha=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
function parse(file) {
  const text=fs.readFileSync(file,'utf8').replaceAll('\r','');
  const lines=text.split('\n'), methods={};
  let active=null, inBody=false, code=false;
  for(let i=0;i<lines.length;i++) {
    const line=lines[i];
    if(line==='{'){inBody=true;continue;}
    if(line==='}'){inBody=false;active=null;continue;}
    if(!inBody)continue;
    if(/^  \S/.test(line)) {
      active=null;code=false;
      if(line.trim().endsWith(';')&&(line.includes('(')||line.trim()==='static {};')) {
        const signature=line.trim();
        const descriptor=lines[i+1]?.trim();
        if(!descriptor?.startsWith('descriptor: ('))throw new Error('Missing method descriptor');
        const name=signature==='static {};'?'<clinit>':signature.slice(0,signature.indexOf('(')).split(' ').at(-1);
        const key=name+' '+descriptor.slice('descriptor: '.length);
        if(methods[key])throw new Error('Duplicate method');
        active=methods[key]={signature,descriptor:descriptor.slice('descriptor: '.length),flags:lines[i+2]?.trim(),limits:null,instructions:[],frames:[]};
      }
    }
    if(!active)continue;
    if(line.trim()==='Code:'){code=true;continue;}
    if(/^    \S/.test(line)&&line.trim()!=='Code:')code=false;
    if(!code)continue;
    if(/^\s+stack=\d+, locals=\d+, args_size=\d+$/.test(line))active.limits=line.trim();
    if(/^\s+\d+:\s+[a-z][a-z0-9_]*/.test(line)) {
      // Retain PCs, opcode spelling, local slots and resolved operands. Only CP indices and spacing differ.
      const instruction=line.trim().replace(/#\d+/g,'#CP').replace(/\s+/g,' ');
      if(instruction.includes('#CP')&&!instruction.includes('//'))throw new Error('Unresolved CP operand');
      active.instructions.push(instruction);
    }
    if(/^\s+(StackMapTable:|frame_type =|offset_delta =|locals =|stack =)/.test(line))active.frames.push(line.trim());
  }
  if(Object.keys(methods).length===0)throw new Error('No methods');
  return {input:file,sha256:sha(file),methods};
}
const reports=[];
for(const attempt of ['attempt-02','attempt-03']) {
  for(const [kind,originalIndex,candidateIndex] of [['owner',0,1],['builder',1,0]]) {
    const a=parse(path.join(ev,'02-javap-'+originalIndex+'.stdout.log'));
    const b=parse(path.join(ev,attempt+'-javap-'+candidateIndex+'.stdout.log'));
    const all=[...new Set([...Object.keys(a.methods),...Object.keys(b.methods)])].sort();
    const comparisons=all.map(method=>{
      const x=a.methods[method],y=b.methods[method];
      const differing_fields=['descriptor','flags','limits','instructions','frames'].filter(f=>JSON.stringify(x?.[f])!==JSON.stringify(y?.[f]));
      return {method,original_instructions:x?.instructions.length??null,candidate_instructions:y?.instructions.length??null,differing_fields,...(differing_fields.length?{original:x,candidate:y}:{})};
    });
    reports.push({attempt,kind,original_input:{path:a.input,sha256:a.sha256},candidate_input:{path:b.input,sha256:b.sha256},methods:comparisons.length,equal_methods:comparisons.filter(c=>!c.differing_fields.length).length,total_original_instructions:comparisons.reduce((n,c)=>n+c.original_instructions,0),comparisons});
  }
}
const result={schema:'fps-helper-explanatory-javap-comparison-v1',strict_match_proven:false,runtime:false,limits:['Only method descriptors, flags, code limits, PC/opcode/resolved operands and rendered StackMapTable records are compared.','Only CP indices and whitespace normalize; method names, descriptors, PCs, local slots and frame encodings are retained.','No field/class metadata, annotations, exception-table proof, opaque attributes or source-identity proof. This never promotes strict UNRESOLVED.'],reports};
const dest=path.join(ev,'disassembly-comparison.json');
if(fs.existsSync(dest))throw new Error('Refusing to overwrite completed comparison');
fs.writeFileSync(dest,JSON.stringify(result,null,2)+'\n');
console.log(JSON.stringify(reports.map(({attempt,kind,methods,equal_methods,total_original_instructions})=>({attempt,kind,methods,equal_methods,total_original_instructions}))));
