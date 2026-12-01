'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const ROOT = path.resolve(__dirname, '../../..');
const REL = 'decompiled/agent45-wave2/40-parameter-alignment';
const ATTEMPT = `${REL}/attempt-02`;
const BUILD = 'fabric-mod/build/agent45-wave2/40-parameter-alignment';
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const full = p => path.resolve(ROOT,p);
const get = p => fs.readFileSync(full(p));
const json = p => JSON.parse(get(p));
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const fingerprint = p => { const b=get(p);return {path:p,bytes:b.length,sha256:hash(b)}; };
const put = (p,v) => fs.writeFileSync(full(p),JSON.stringify(v,null,2)+'\n',{flag:'wx'});
const evidence=json(`${ATTEMPT}/constructor-evidence.json`),run=json(`${ATTEMPT}/result.json`);
assert(!fs.existsSync(full(`${REL}/result.json`)),'final result exists; preserve it');
const originalChecks=[];
for(const c of evidence.classes) {
  const args=['-classpath',full('lunar-original.jar'),'-p','-v','-c',c.owner.replaceAll('/','.')];
  const output=cp.spawnSync(`${JDK}/javap.exe`,args,{cwd:ROOT,encoding:'utf8',windowsHide:true,maxBuffer:8*1024*1024,timeout:30000});
  assert.equal(output.status,0);const text=output.stdout,lines=text.split(/\r?\n/),methods=[];
  for(const m of c.methods) {
    const di=lines.findIndex((line,i)=>line.trim()===`descriptor: ${m.descriptor}`&&lines[i-1]?.includes(c.owner.replaceAll('/','.')+'('));
    assert(di>=0,`constructor descriptor absent in javap: ${c.owner} ${m.descriptor}`);
    let end=di+1;while(end<lines.length&&!/^  \S/.test(lines[end])&&!/^}$/.test(lines[end]))++end;
    const block=lines.slice(di,end).join('\n');
    const instructions=[...block.matchAll(/^\s+(\d+):\s+([a-z][a-z0-9_]*)\b/gm)].map(x=>({offset:Number(x[1]),mnemonic:x[2]}));
    assert.deepEqual(instructions,m.code.instructions.map(x=>({offset:x.offset,mnemonic:x.mnemonic})));
    assert(!block.includes('MethodParameters:'));if(m.signature)assert(block.includes(m.signature));
    const paramIndices=[...block.matchAll(/^\s+parameter (\d+):/gm)].map(x=>Number(x[1]));
    assert.equal(m.parameter_tables.length,1);assert.deepEqual(paramIndices,m.parameter_tables[0].table.map((_,i)=>i));
    methods.push({name:m.name,descriptor:m.descriptor,code_instruction_count:instructions.length,
      exact_instruction_offsets_and_mnemonics_match:true,parameter_table_count:paramIndices.length,
      parameter_attribute_name:m.parameter_tables[0].name,method_parameters_absent:true,
      signature_matches:m.signature?true:null});
  }
  originalChecks.push({entry:c.entry,owner:c.owner,exit_code:output.status,executable:`${JDK}/javap.exe`,arguments:args,
    stdout_bytes:Buffer.byteLength(text),stdout_sha256:hash(text),stderr:output.stderr,
    raw_stdout_persisted:false,reason:'Avoid exporting unrelated original literal constants.',methods});
}
put(`${ATTEMPT}/original-javap-checks.json`,{schema_version:1,classes:originalChecks.length,
  methods:originalChecks.flatMap(c=>c.methods).length,checks:originalChecks});
const protectedBefore=json(`${ATTEMPT}/protected-before.json`),protectedFinal=protectedBefore.map(p=>fingerprint(p.path));
assert.deepEqual(protectedFinal,protectedBefore);put(`${ATTEMPT}/protected-final.json`,protectedFinal);
const ambiguous=json(`${ATTEMPT}/ambiguous.json`),resolved=json(`${ATTEMPT}/resolved.json`);
assert.equal(resolved.count,0);assert.equal(resolved.mappings.length,0);assert.equal(ambiguous.count,26);
assert(ambiguous.mappings.every(m=>m.status==='ambiguous'&&m.formal_parameter_index===null&&m.local_variable_slot===null));
const tested=json(`${ATTEMPT}/regression-results.json`);assert.equal(tested.passed,44);assert.equal(tested.failed,0);
function filesUnder(rel) {
  const result=[];
  for(const entry of fs.readdirSync(full(rel),{withFileTypes:true})) {
    const p=`${rel}/${entry.name}`;
    if(entry.isDirectory())result.push(...filesUnder(p));else if(entry.isFile())result.push(p);else throw new Error('unexpected redirected output');
  }
  return result;
}
const changed=[...filesUnder(REL),...filesUnder(BUILD),`${REL}/result.json`,`${REL}/FILES.json`].sort();
const final={...run,artifacts:{...run.artifacts,report:`${REL}/REPORT.md`,
  independent_original_disassembly:`${ATTEMPT}/original-javap-checks.json`,file_inventory:`${REL}/FILES.json`},
  counts:{...run.counts,independently_disassembled_original_classes:originalChecks.length,
    independently_disassembled_original_constructors:originalChecks.flatMap(c=>c.methods).length,
    independently_checked_original_instructions:originalChecks.flatMap(c=>c.methods).reduce((n,m)=>n+m.code_instruction_count,0),
    owned_created_files:changed.length},
  changed_files:changed,changed_file_policy:'All listed files were created within the two task-owned trees; initial inspection artifacts are retained unchanged.',
  completed_attempt:`${ATTEMPT}/result.json`,
  completion_command:['C:/Program Files/nodejs/node.exe',`${REL}/finalize.cjs`],
  independent_disassembly_command_receipts:`${ATTEMPT}/original-javap-checks.json`,
  protected_final_comparison:`${ATTEMPT}/protected-final.json`};
put(`${REL}/result.json`,final);
const inventoryPaths=[...filesUnder(REL),...filesUnder(BUILD)].filter(p=>p!==`${REL}/FILES.json`).sort();
put(`${REL}/FILES.json`,{schema_version:1,scope:'Exact Task 40 created-file inventory; inventory self-hash intentionally omitted.',
  entries:inventoryPaths.map(fingerprint),self:{path:`${REL}/FILES.json`,sha256:null,reason:'self-reference'}});
console.log(JSON.stringify({status:final.status,counts:final.counts,result:`${REL}/result.json`},null,2));
