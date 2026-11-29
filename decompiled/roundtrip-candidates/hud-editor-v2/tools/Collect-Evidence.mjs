// Read-only classfile inspection plus JSON/text evidence. Never writes classfiles.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';

const root = 'D:/projects/Lunar-client-crack';
process.chdir(root);
const candidate = 'decompiled/roundtrip-candidates/hud-editor-v2';
const build = 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2';
const manifestPath = 'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json';
const json = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const writeJson = (p, value) => fs.writeFileSync(p, JSON.stringify(value, null, 2) + '\n');
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const hashFile = p => ({path:p.replaceAll('\\','/'),size:fs.statSync(p).size,sha256:sha(fs.readFileSync(p))});
const manifest = json(manifestPath);
const jar = fs.readFileSync('lunar-original.jar');
const entryIndex = new Map();
let eocd = jar.length - 22;
while (eocd >= Math.max(0, jar.length - 65557) && jar.readUInt32LE(eocd) !== 0x06054b50) eocd--;
if (eocd < 0) throw Error('ZIP end record missing');
let central = jar.readUInt32LE(eocd + 16);
const entryCount = jar.readUInt16LE(eocd + 10);
for (let i = 0; i < entryCount; i++) {
  if (jar.readUInt32LE(central) !== 0x02014b50) throw Error('Bad ZIP central header');
  const nameLen = jar.readUInt16LE(central+28), extraLen = jar.readUInt16LE(central+30), commentLen = jar.readUInt16LE(central+32);
  const name = jar.toString('utf8', central+46, central+46+nameLen);
  entryIndex.set(name, {method:jar.readUInt16LE(central+10), compressed:jar.readUInt32LE(central+20), offset:jar.readUInt32LE(central+42)});
  central += 46 + nameLen + extraLen + commentLen;
}
function originalBytes(name) {
  const e = entryIndex.get(name);
  if (!e) throw Error('Original entry missing: '+name);
  const start = e.offset + 30 + jar.readUInt16LE(e.offset+26) + jar.readUInt16LE(e.offset+28);
  const compressed = jar.subarray(start, start+e.compressed);
  if (e.method === 0) return compressed;
  if (e.method === 8) return zlib.inflateRawSync(compressed);
  throw Error('Unsupported ZIP method '+e.method);
}
function parseClass(bytes) {
  let p = 0;
  const u1 = () => bytes.readUInt8(p++);
  const u2 = () => {const n=bytes.readUInt16BE(p);p+=2;return n;};
  const u4 = () => {const n=bytes.readUInt32BE(p);p+=4;return n;};
  const skip = n => {p+=n;};
  if (u4() !== 0xcafebabe) throw Error('Invalid class magic');
  const minor=u2(), major=u2(), cpCount=u2(), cp=Array(cpCount);
  for (let i=1;i<cpCount;i++) {
    const tag=u1();
    if (tag===1) {const n=u2();cp[i]={tag,text:bytes.toString('utf8',p,p+n)};skip(n);}
    else if ([7,8,16,19,20].includes(tag)) cp[i]={tag,index:u2()};
    else if ([9,10,11,12,17,18].includes(tag)) cp[i]={tag,a:u2(),b:u2()};
    else if ([3,4].includes(tag)) {cp[i]={tag};skip(4);}
    else if ([5,6].includes(tag)) {cp[i]={tag};skip(8);i++;}
    else if (tag===15) cp[i]={tag,kind:u1(),index:u2()};
    else throw Error('Unknown CP tag '+tag);
  }
  const utf = index => cp[index].text;
  const cls = index => utf(cp[index].index);
  const access=u2(), owner=cls(u2());u2();
  for (let i=u2();i>0;i--) u2();
  function attributes() {
    const list=[];
    for (let count=u2();count>0;count--) {
      const name=utf(u2()), len=u4(), start=p;skip(len);
      list.push({name,start,end:p});
    }
    return list;
  }
  for (let fields=u2();fields>0;fields--) {u2();u2();u2();attributes();}
  const methods=[];
  for (let count=u2();count>0;count--) {
    const flags=u2(), name=utf(u2()), descriptor=utf(u2()), attrs=attributes();
    const saved=p;
    const method={name,descriptor,flags};
    const code=attrs.find(a=>a.name==='Code');
    if (code) {
      p=code.start;
      method.max_stack=u2();method.max_locals=u2();
      const length=u4();method.code_length=length;method.raw_code_sha256=sha(bytes.subarray(p,p+length));skip(length);
      const handlers=u2();skip(handlers*8);
      const nested=attributes(), table=nested.find(a=>a.name==='StackMapTable');
      if (table) {
        p=table.start;
        const initial=[];
        if (!(flags&8)) initial.push(name==='<init>'?'uninitializedThis':owner);
        let d=1;
        while (descriptor[d]!==')') {
          let start=d;
          while (descriptor[d]==='[') d++;
          if (descriptor[d]==='L') d=descriptor.indexOf(';',d)+1; else d++;
          const type=descriptor.slice(start,d);
          initial.push(type[0]==='L'?type.slice(1,-1):type[0]==='['?type:({J:'long',D:'double',F:'float'}[type]??'int'));
        }
        const verificationType=()=>{
          const tag=u1();
          if (tag===7) return cls(u2());
          if (tag===8) return {uninitialized_offset:u2()};
          return ['top','int','float','double','long','null','uninitializedThis'][tag];
        };
        let locals=[...initial], pc=-1;
        const frames=[];
        for(let n=u2();n>0;n--) {
          const tag=u1();let delta;const stack=[];
          if(tag<=63) delta=tag;
          else if(tag<=127) {delta=tag-64;stack.push(verificationType());}
          else if(tag===247) {delta=u2();stack.push(verificationType());}
          else if(tag>=248 && tag<=250) {delta=u2();locals=locals.slice(0,locals.length-(251-tag));}
          else if(tag===251) delta=u2();
          else if(tag>=252 && tag<=254) {delta=u2();for(let k=0;k<tag-251;k++)locals.push(verificationType());}
          else if(tag===255) {delta=u2();locals=[];for(let k=u2();k>0;k--)locals.push(verificationType());for(let k=u2();k>0;k--)stack.push(verificationType());}
          else throw Error('Invalid frame tag '+tag);
          pc+=delta+1;
          frames.push({pc,tag,offset_delta:delta,locals:[...locals],stack});
        }
        method.stack_map_frames=frames;
      }
    }
    p=saved;
    methods.push(method);
  }
  return {owner,major,minor,access,method_count:methods.length,methods};
}
// Exact whole-file line diff: one hunk, LCS alignment, no Git invocation.
function unifiedDiff(oldText,newText,oldName,newName) {
  const a=oldText.replaceAll('\r\n','\n').trimEnd().split('\n');
  const b=newText.replaceAll('\r\n','\n').trimEnd().split('\n');
  if (a.join('\n')===b.join('\n')) return `--- ${oldName}\n+++ ${newName}\n# No line-content changes (line-ending differences tracked by SHA-256).\n`;
  const dp=Array.from({length:a.length+1},()=>new Uint16Array(b.length+1));
  for(let i=a.length-1;i>=0;i--)for(let j=b.length-1;j>=0;j--)dp[i][j]=a[i]===b[j]?dp[i+1][j+1]+1:Math.max(dp[i+1][j],dp[i][j+1]);
  const lines=[`--- ${oldName}`,`+++ ${newName}`,`@@ -1,${a.length} +1,${b.length} @@`];
  let i=0,j=0;
  while(i<a.length||j<b.length){
    if(i<a.length&&j<b.length&&a[i]===b[j]){lines.push(' '+a[i]);i++;j++;}
    else if(j<b.length&&(i===a.length||dp[i][j+1]>=dp[i+1][j]))lines.push('+'+b[j++]);
    else lines.push('-'+a[i++]);
  }
  return lines.join('\n')+'\n';
}
const runs=['scoped-loop','final','matched-units'].map(id=>{
  const base=`${candidate}/evidence/${id}`;
  const report=json(`${base}/report.json`), proof=json(`${base}/class-equivalence.compact.json`);
  const generated=[...report.generated_class_entries].sort(), compared=proof.results.map(x=>x.entry).sort();
  if(JSON.stringify(generated)!==JSON.stringify(compared))throw Error('Scope mismatch '+id);
  const inputRecheck=report.inputs.map(before=>{const now=hashFile(before.path);return {...now,recorded_sha256:before.sha256,unchanged:now.sha256===before.sha256};});
  if(inputRecheck.some(p=>!p.unchanged))throw Error('Run proof inputs changed: '+id);
  return {id,launcher:json(`${base}/launcher-command.json`),launcher_exit:json(`${base}/exit.json`).exit_code,
    report,compile_log:fs.readFileSync(`${base}/compile.log`,'utf8'),
    compiler_args:fs.readFileSync(`${base}/compiler.args`,'utf8'),strict:proof,
    generated_class_hashes:generated.map(entry=>({entry,...hashFile(`${build}/${id}/classes/${entry}`)})),
    every_generated_class_compared:true,post_run_input_recheck:inputRecheck};
});
const originalClasses=json(`${candidate}/evidence/original-classes.json`);
const inputFiles=new Set([manifestPath,`${candidate}/matched-units.json`,'lunar-original.jar',
  'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor.json','fabric-mod/docs/deobfuscation/roundtrip/hud-editor.md',
  `${candidate}/dependencies/lombok-1.18.30.jar`]);
const classFacts=[];
for(const source of manifest.sources){
  const candidatePath=`${manifest.sourceRoot}/${source}`;
  const raw=`decompiled/render-complete/raw/${source}`, readable=`decompiled/render-complete/readable/${source}`;
  [candidatePath,raw,readable].forEach(p=>inputFiles.add(p));
  const entry=source.replace(/\.java$/,'.class');
  const before=parseClass(originalBytes(entry));
  const after=parseClass(fs.readFileSync(`${build}/final/classes/${entry}`));
  const differences=[];
  for(const method of before.methods){
    const rebuilt=after.methods.find(m=>m.name===method.name&&m.descriptor===method.descriptor);
    if(!rebuilt)throw Error('Missing generated method '+entry+' '+method.name);
    if(JSON.stringify(method.stack_map_frames)!==JSON.stringify(rebuilt.stack_map_frames))
      differences.push({method:method.name,descriptor:method.descriptor,original:method.stack_map_frames,recompiled:rebuilt.stack_map_frames});
  }
  classFacts.push({entry,original:{sha256:sha(originalBytes(entry)),major:before.major,minor:before.minor,method_count:before.method_count},
    recompiled:{sha256:sha(fs.readFileSync(`${build}/final/classes/${entry}`)),major:after.major,minor:after.minor,method_count:after.method_count},
    stack_map_differences_complete:differences,
    method_inventory:before.methods.map(m=>({name:m.name,descriptor:m.descriptor,flags:m.flags,code_length:m.code_length,max_stack:m.max_stack,max_locals:m.max_locals}))});
  const label=source.includes('/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/')?'component-'+path.basename(source):path.basename(source);
  fs.writeFileSync(`${candidate}/evidence/${label}.raw-to-candidate.diff`,unifiedDiff(fs.readFileSync(raw,'utf8'),fs.readFileSync(candidatePath,'utf8'),raw,candidatePath));
}
const anchor=manifest.sources[0];
const oldAnchor=`decompiled/roundtrip-candidates/hud-editor/sources/${anchor}`;
const finalAnchor=`${manifest.sourceRoot}/${anchor}`;
const scopedAnchor=`${candidate}/experiments/scoped-loop/sources/${anchor}`;
fs.writeFileSync(`${candidate}/evidence/anchor-prior-to-v2.diff`,unifiedDiff(fs.readFileSync(oldAnchor,'utf8'),fs.readFileSync(finalAnchor,'utf8'),oldAnchor,finalAnchor));
fs.writeFileSync(`${candidate}/evidence/anchor-scope-experiment.diff`,unifiedDiff(fs.readFileSync(finalAnchor,'utf8'),fs.readFileSync(scopedAnchor,'utf8'),finalAnchor,scopedAnchor));
const generatedByteEquality=runs[1].generated_class_hashes.map(final=>{
  const scoped=runs[0].generated_class_hashes.find(s=>s.entry===final.entry);
  return {entry:final.entry,scoped_sha256:scoped.sha256,final_sha256:final.sha256,identical:scoped.sha256===final.sha256};
});
const protectedBefore=json(`${candidate}/evidence/protected-before.json`);
const protectedAfter=protectedBefore.map(before=>{const now=hashFile(before.path);return {...now,before_sha256:before.sha256,unchanged:now.sha256===before.sha256};});
const observedDrift=protectedAfter.filter(p=>!p.unchanged);
const usedTools=['fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'];
const criticalDrift=observedDrift.filter(p=>!p.path.startsWith('fabric-mod/tools/deobfuscation/')||usedTools.includes(p.path)||p.path.includes('/roundtrip-batches/'));
if(criticalDrift.length)throw Error('A proof input or prior-cycle file changed: '+criticalDrift.map(p=>p.path).join(', '));
writeJson(`${candidate}/evidence/protected-after.json`,protectedAfter);
writeJson(`${candidate}/evidence/class-facts.json`,classFacts);
const baseline=json('decompiled/roundtrip-candidates/hud-editor/evidence/evidence.json').integrated_runs.find(r=>r.id==='hud-editor');
const newMatches=runs[1].strict.results.filter(r=>r.status==='MATCH'&&!baseline.selected_entries.some(b=>b.entry===r.entry&&b.status==='MATCH')).map(r=>r.entry);
const evidence={schema:'original-roundtrip-agent-evidence-v2',id:'hud-editor-v2',status:runs[1].report.status,
  scope:'Original HUD direction/ten-anchor enums, six-integer HudSize, component geometry contract and null-safe component geometry delegate; all five generated classes compared.',
  baseline:{selected:baseline.selected,matched:baseline.matched,mismatched:baseline.mismatched,unresolved:baseline.unresolved,results:baseline.selected_entries},
  improvement:{selected_delta:runs[1].strict.selected-baseline.selected,matched_delta:runs[1].strict.matched-baseline.matched,new_strict_matches:newMatches,direction_was_already_match:true,anchor_newly_matched:false},
  compiler:{coordinator:'Temurin 21.0.11',actual_javac:'Temurin 17.0.19',release:17,annotation_processing:false,rewriting:false},
  manifest:manifest,inputs:[...inputFiles].sort().map(hashFile),original_classes:originalClasses,
  runs,scoped_loop_generated_byte_equality:generatedByteEquality,
  actual_errors:`${candidate}/evidence/tool-errors.json`,
  complete_stack_map_differences:'decompiled/roundtrip-candidates/hud-editor-v2/evidence/class-facts.json',
  source_edits:[
    {scope:'Direction and anchor',change:'Byte-identical copies of prior candidate; existing semantics and annotation types retained.'},
    {scope:'Scoped-loop experiment only',change:'One extra lexical block around foreach; no instruction changes; discarded because it does not change final frame. All generated bytes identical to final.'},
    {scope:'HudSize',change:'Remove CFR banner; express final getMaxWidth equality as if-not-equal return false, then return true to reproduce original PCs104/107/109. No field/method/name/type/annotation/math changes.'},
    {scope:'Component contract and delegate',change:'Remove CFR banner only. Preserve exact original context and component descriptors, null checks, delegation and names.'}
  ],
  boundary:{anchor:'For this fixed JDK17 compiler and required original instructions, lexical blocks cannot end the method parameter scope. Gen.java1057-1061 marks parameters defined; visitBlock1094-1102 and Code.endScopes2231-2234 end only new block locals. Original slot0 is String through PC25 and is never reassigned; original terminal PC40 frame has no locals. Stock javac retains slot0. No exhaustive claim about every Java compiler or untested language transformation.',
    hudSize:'Original equals PC31 drops the Object parameter to TOP while retaining this and local2; final PC109 drops all locals. javac retains parameters and local2. Instruction sequence now matches; only one StackMapTable fact differs. No source-only success claimed.',
    rejected_generic_delegate:'Inspected original getWidth/getHeight: merged return frames have no locals and float on stack. javac would retain this. Did not spend a source variant on this pre-identified frame issue.',
    count_of_anchor_source_shape_tests:1},
  protected_inputs:{count:protectedAfter.length,unchanged_count:protectedAfter.filter(p=>p.unchanged).length,all_unchanged:observedDrift.length===0,
    proof_inputs_and_prior_cycle_unchanged:criticalDrift.length===0,observed_concurrent_drift_outside_agent_write_set:observedDrift,
    drift_note:'Four unrelated shared tools changed during concurrent work. This agent did not write or invoke them; no revert was performed. Coordinator/compiler/verifier, original JAR, prior candidate and prior HUD documentation remain byte-identical.',details:`${candidate}/evidence/protected-after.json`},
  limitations:['Full five-class batch fails strict verification: three MATCH, two MISMATCH, zero unresolved.','The unchanged verifier truncates long differing-fact value strings to its existing limit; this evidence retains its results verbatim. Independently parsed complete frames and full javap output supplement both mismatches.','Only the original_only names array was omitted from copied strict reports; original_only_count and every other report property are retained. Full unmodified reports remain under the fresh build root.','No original client execution, original-only verification, general runtime equivalence or whole-client parity. Real JAR dependencies are used for compile-time lookup only.','No network, downloads, Gradle, Fabric edits, Git operations, shared-tool edits, prior-cycle edits, classfile rewriting, frame copying, arbitrary null assignments, stub dependencies or nested agents.']};
writeJson(`${candidate}/evidence/evidence.json`,evidence);
console.log(JSON.stringify({status:evidence.status,selected:runs[1].strict.selected,matched:runs[1].strict.matched,mismatched:runs[1].strict.mismatched,new_strict_matches:newMatches.length,protected_files_unchanged:protectedAfter.filter(p=>p.unchanged).length,observed_concurrent_drift:observedDrift.length,proof_inputs_and_prior_cycle_unchanged:criticalDrift.length===0,all_scoped_generated_bytes_identical:generatedByteEquality.every(x=>x.identical)},null,2));
