'use strict';

// A deliberately narrow source-block mover. It never edits inputs, class files or attributes.
// The span preconditions follow the sealed declaration-order research, reviewed by the coordinator.
const fs = require('node:fs');
const path = require('node:path');
const {digest, pinnedReader} = require('./plan.cjs');
const jsonBytes = value => Buffer.from(JSON.stringify(value, null, 2)+'\n');
const check = (condition, message) => { if (!condition) throw Error(message); };
const equal = (a,b) => JSON.stringify(a) === JSON.stringify(b);
const setEqual = (a,b) => equal([...a].sort(), [...b].sort());
const hashPattern = /^[a-f0-9]{64}$/;
const MAX_SOURCE = 2*1024*1024;

function mask(source) {
  check(!/[^\x09\x0a\x0d\x20-\x7e]/.test(source), 'Only bounded ASCII Java is supported');
  check(!/\\u+[0-9a-fA-F]{4}/.test(source), 'Unicode preprocessing is unsupported');
  const chars=source.split('');
  const hide=(a,b)=>{ for(let k=a;k<b;k++) if(chars[k]!=='\r'&&chars[k]!=='\n') chars[k]=' '; };
  let i=0;
  while(i<source.length) {
    const start=i;
    if(source.startsWith('//',i)) { while(i<source.length&&source[i]!=='\n') i++; hide(start,i); }
    else if(source.startsWith('/*',i)) { const end=source.indexOf('*/',i+2); check(end>=0,'Unterminated comment'); i=end+2; hide(start,i); }
    else if(source[i]==='"'||source[i]==="'") {
      check(!source.startsWith('"""',i),'Text blocks are unsupported');
      const quote=source[i++]; let closed=false;
      while(i<source.length) {
        check(source[i]!=='\n'&&source[i]!=='\r','Newline in literal');
        if(source[i]==='\\') { check(i+1<source.length,'Unterminated escape'); i+=2; continue; }
        if(source[i++]===quote) { closed=true; break; }
      }
      check(closed,'Unterminated literal'); hide(start,i);
    } else i++;
  }
  return chars.join('');
}

function inspect(bytes) {
  check(Buffer.isBuffer(bytes)&&bytes.length>0&&bytes.length<=MAX_SOURCE,'Source byte bound');
  const source=bytes.toString('latin1'), masked=mask(source);
  check(!/\b(?:new|enum|interface|record)\b/.test(masked),'Allocation or unsupported declaration');
  const tokens=[...masked.matchAll(/[A-Za-z_$][A-Za-z0-9_$]*|[^\s]/g)].map(m=>({text:m[0],at:m.index}));
  const stack=[], pairs=new Map(); let depth=0;
  for(let i=0;i<tokens.length;i++) {
    const t=tokens[i]; t.depth=depth;
    if(t.text==='{') { stack.push(i); depth++; }
    if(t.text==='}') { check(stack.length,'Unbalanced braces'); depth--; pairs.set(stack.pop(),i); }
  }
  check(depth===0,'Unbalanced braces');
  const classes=[];
  for(let i=0;i<tokens.length;i++) {
    const t=tokens[i]; if(t.text!=='class'||tokens[i-1]?.text==='.') continue;
    check(t.depth<=1,'Local/deeper classes are unsupported');
    const name=tokens[i+1]?.text;
    check(/^[A-Za-z_$][A-Za-z0-9_$]*$/.test(name||''),'Missing class name');
    let open=i+2; while(open<tokens.length&&tokens[open].text!=='{') open++;
    const close=pairs.get(open); check(close!==undefined,'Missing class body');
    const start=source.lastIndexOf('\n',t.at)+1;
    classes.push({name,depth:t.depth,start,end:tokens[close].at+1,open,close,header:masked.slice(start,tokens[open].at)});
  }
  const outers=classes.filter(c=>c.depth===0), members=classes.filter(c=>c.depth===1);
  check(outers.length===1&&members.length>=2&&members.length<=6,'Require one owner and 2..6 direct classes');
  const outer=outers[0];
  check(new Set(members.map(m=>m.name)).size===members.length,'Duplicate member name');
  const escaped=value=>value.replace(/[.*+?^${}()|[\]\\]/g,'\\$&');
  for(const m of members) {
    check(new RegExp('^[ \\t]*public\\s+static\\s+class\\s+'+escaped(m.name)+'\\s+extends\\s+'+escaped(outer.name)+'\\s*$').test(m.header),'Unsupported direct member header');
    let previous=m.open; while(previous>=0&&tokens[previous].at>=m.start) previous--;
    const t=tokens[previous];
    check(t&&((t.text===';'&&t.depth===1)||(t.text==='}'&&t.depth===2)||(t.text==='{'&&t.depth===0)),'Attached annotation or member prefix');
    check(/^\s*$/.test(source.slice(t.at+t.text.length,m.start)),'Attached comment or annotation');
  }
  for(let i=1;i<members.length;i++) check(/^\s*$/.test(source.slice(members[i-1].end,members[i].start)),'Interleaved member/comment');
  check(/^\s*$/.test(source.slice(members.at(-1).end,tokens[outer.close].at)),'Member after trailing nested classes');
  const packageMatch=/\bpackage\s+([A-Za-z_$][A-Za-z0-9_$.]*)\s*;/.exec(masked);
  check(packageMatch,'Package declaration is required');
  return {owner:packageMatch[1].replaceAll('.','/')+'/'+outer.name, lexical:members.map(m=>m.name),
    prefix:bytes.subarray(0,members[0].start), suffix:bytes.subarray(members.at(-1).end),
    gaps:members.slice(1).map((m,i)=>bytes.subarray(members[i].end,m.start)),
    members:members.map(m=>({name:m.name,start:m.start,end:m.end,bytes:bytes.subarray(m.start,m.end),sha256:digest(bytes.subarray(m.start,m.end))}))};
}

function reorder(bytes, order, expected={}) {
  const before=inspect(bytes);
  check(Array.isArray(order)&&order.length===before.members.length&&new Set(order).size===order.length&&setEqual(order,before.lexical),'Permutation must contain every member exactly once');
  check(!equal(order,before.lexical),'No-op permutation is not a new hypothesis');
  if(expected.owner!==undefined) check(before.owner===expected.owner,'Source owner differs');
  if(expected.sha256!==undefined) check(digest(bytes)===expected.sha256,'Source pin differs');
  const byName=new Map(before.members.map(m=>[m.name,m]));
  const parts=[before.prefix];
  order.forEach((name,i)=>{ parts.push(byName.get(name).bytes); if(i<before.gaps.length) parts.push(before.gaps[i]); });
  parts.push(before.suffix);
  const output=Buffer.concat(parts), after=inspect(output);
  check(output.length===bytes.length&&equal(after.lexical,order)&&after.owner===before.owner,'Output lexical/length/owner guard');
  check(before.prefix.equals(after.prefix)&&before.suffix.equals(after.suffix)&&before.gaps.every((g,i)=>g.equals(after.gaps[i])),'External bytes changed');
  check(equal(before.members.map(m=>[m.name,m.sha256]).sort(),after.members.map(m=>[m.name,m.sha256]).sort()),'Declaration bytes changed');
  return {bytes:output, audit:{owner:before.owner,input_sha256:digest(bytes),output_sha256:digest(output),bytes:bytes.length,
    old_order:before.lexical,new_order:order,prefix_sha256:digest(before.prefix),suffix_sha256:digest(before.suffix),gap_sha256:before.gaps.map(digest),
    members:before.members.map(m=>({name:m.name,sha256:m.sha256,input_start:m.start,input_end:m.end,output_start:after.members.find(a=>a.name===m.name).start,output_end:after.members.find(a=>a.name===m.name).end})),
    exact_block_multiset_preserved:true,external_bytes_preserved:true,compiled:false,strict_compared:false,accepted:false}};
}

function indexProposals(proposed) {
  const byOwner=new Map();
  for(const row of proposed) {
    // Preserve legacy .find() failure timing for malformed JSON null entries by
    // letting the caller use the original scan path for this array.
    if(row===null) return null;
    if(!byOwner.has(row.owner)) byOwner.set(row.owner,row);
  }
  return byOwner;
}

function run(root, manifestPin, outputDirectory) {
  const reader=pinnedReader(root), manifest=reader.json(manifestPin);
  check(manifest.schema==='source-declaration-order-input-v1'&&Array.isArray(manifest.selections)&&manifest.selections.length>0&&manifest.selections.length<=64,'Source order manifest schema/bounds');
  const research=reader.json(manifest.proposal_file), sourcePins=new Map(), outputs=[], identities=new Set();
  check(research.schema==='declaration-order-research-v1'&&research.status==='RESEARCH_ONLY_NO_PROMOTION'&&Array.isArray(research.proposed),'Pinned proposal schema');
  // Keep the cheaper original path for tiny manifests; avoid repeated full scans once
  // the proposal pool is materially larger than the selected ordering hypotheses.
  const proposalByOwner=research.proposed.length>manifest.selections.length*2 ? indexProposals(research.proposed) : null;
  const rootReal=fs.realpathSync(root), sourceRecords=[];
  for(const selection of manifest.selections) {
    const proposal=proposalByOwner ? proposalByOwner.get(selection.owner) : research.proposed.find(r=>r.owner===selection.owner);
    check(proposal&&!identities.has(selection.owner),'Missing/duplicate owner proposal'); identities.add(selection.owner);
    const pin=selection.source;
    check(pin&&typeof pin.path==='string'&&!/[\\:\x00-\x1f]/.test(pin.path)&&!pin.path.split('/').some(s=>!s||s==='.'||s==='..')&&hashPattern.test(pin.sha256||''),'Unsafe source pin');
    const absolute=path.resolve(rootReal,pin.path), relative=path.relative(rootReal,absolute);
    check(relative&&!relative.startsWith('..'+path.sep)&&!path.isAbsolute(relative)&&!fs.lstatSync(absolute).isSymbolicLink(),'Source path escape/symlink');
    const real=fs.realpathSync(absolute), realRelative=path.relative(rootReal,real);
    check(realRelative&&!realRelative.startsWith('..'+path.sep)&&!path.isAbsolute(realRelative)&&fs.statSync(real).size<=MAX_SOURCE,'Resolved source escape/size');
    check(!sourcePins.has(real.toLowerCase()),'Duplicate resolved source');
    const bytes=fs.readFileSync(real); check(digest(bytes)===pin.sha256,'Changed source input'); sourcePins.set(real.toLowerCase(),{real,...pin});
    check(proposal.sourcePath===pin.path&&proposal.sourceSha256===pin.sha256&&proposal.compilerSourceIdentical===true&&proposal.proposal.status==='PROPOSED_UNCOMPILED','Proposal/source binding');
    const inspected=inspect(bytes), expectedEntries=[selection.owner+'.class',...inspected.lexical.map(n=>selection.owner+'$'+n+'.class')];
    check(equal(inspected.lexical,proposal.inspection.lexicalOrder)&&proposal.inspection.members.length===inspected.members.length,'Proposal span membership');
    inspected.members.forEach((m,i)=>{ const r=proposal.inspection.members[i]; check(r.name===m.name&&r.startByte===m.start&&r.endByteExclusive===m.end&&r.blockSha256===m.sha256,'Proposal span/hash drift'); });
    check(setEqual(proposal.closure.map(c=>c.entry),expectedEntries)&&proposal.closure.length===expectedEntries.length,'Incomplete original/nested proposal closure');
    check(proposal.stageEvidence.length===3&&proposal.stageEvidence.every(s=>s.allDifferenceCount===2&&setEqual(s.differenceFacts,['class/InnerClasses','class/NestMembers'])),'Proposal has non-order differences');
    check(setEqual(proposal.savedOriginalInnerClasses.map(x=>JSON.stringify(x)),proposal.savedCandidateInnerClasses.map(x=>JSON.stringify(x)))&&proposal.savedOriginalInnerClasses.every(x=>x.outer===selection.owner),'InnerClasses differ beyond ordering');
    const result=reorder(bytes,proposal.proposal.proposedLexicalOrder,{owner:selection.owner,sha256:pin.sha256});
    outputs.push({name:'sources/'+selection.owner+'.java',bytes:result.bytes}); sourceRecords.push({...result.audit,input_path:pin.path,expected_entries:expectedEntries});
  }
  const inputPins=reader.verifyUnchanged();
  for(const row of sourcePins.values()) check(digest(fs.readFileSync(row.real))===row.sha256,'Source changed before publication');
  const rel=outputDirectory.replaceAll('\\','/');
  check(/^fabric-mod\/build\/deobfuscation\/acceleration\/[a-z0-9][a-z0-9-]*$/.test(rel),'Fresh direct acceleration output is required');
  const out=path.resolve(rootReal,rel); check(!fs.existsSync(out),'Output already exists');
  const parent=path.dirname(out); fs.mkdirSync(parent,{recursive:true}); check(fs.realpathSync(parent)===parent,'Output parent symlink');
  const tool_files=['order-source.cjs','plan.cjs','strict-json.cjs'].map(name=>({name,sha256:digest(fs.readFileSync(path.join(__dirname,name)))}));
  const audit={schema:'source-declaration-order-materialization-v1',status:'UNCOMPILED_SOURCE_HYPOTHESES',compiler_invocations:0,oracle_invocations:0,new_accepted_classes:0,source_count:sourceRecords.length,input_pins:inputPins,tool_files,sources:sourceRecords,
    limitation:'Exact source block movement only. Output order calibration, compiler behavior, complete dependencies and strict class equality still require a new experiment.'};
  outputs.push({name:'source-order-audit.json',bytes:jsonBytes(audit)});
  fs.mkdirSync(out);
  for(const row of outputs) { const dest=path.join(out,row.name); fs.mkdirSync(path.dirname(dest),{recursive:true}); fs.writeFileSync(dest,row.bytes,{flag:'wx'}); check(fs.readFileSync(dest).equals(row.bytes),'Published output readback'); }
  return {outputDirectory:rel,source_count:sourceRecords.length,block_count:sourceRecords.reduce((n,s)=>n+s.members.length,0),new_accepted_classes:0,audit_sha256:digest(outputs.at(-1).bytes)};
}

module.exports={mask,inspect,reorder,indexProposals,run};
if(require.main===module) {
  try { check(process.argv.length===4,'Usage: node order-source.cjs <pinned-manifest.json> <new-output-directory>'); const name=process.argv[2]; console.log(JSON.stringify(run(process.cwd(),{path:name,sha256:digest(fs.readFileSync(name))},process.argv[3]))); }
  catch(error) { console.error(error.stack); process.exitCode=1; }
}
