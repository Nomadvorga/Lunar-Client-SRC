'use strict';
const fs=require('node:fs');
const path=require('node:path');
const crypto=require('node:crypto');
const assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../../..');
const base=path.relative(root,__dirname).replace(/\\/g,'/');
const run=`${base}/run-02`;
const build='fabric-mod/build/agent45-wave2/coordinator-ordinary-batch02';
const ledger='decompiled/roundtrip-candidates/coordinator-admissions-v10';
const previous=`${ledger}/admissions-017.json`;
const output=`${ledger}/admissions-018.json`;
const inventory=`${base}/inventory.json`;
const abs=p=>path.resolve(root,p);
const read=p=>fs.readFileSync(abs(p));
const json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const ref=p=>{const b=read(p);return {path:p,bytes:b.length,sha256:crypto.createHash('sha256').update(b).digest('hex')};};
const {verifySeal}=require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows=require(abs(`${ledger}/admission-rows.cjs`));
assert(!fs.existsSync(abs(output)),'Append already exists');
assert(!fs.existsSync(abs(inventory)),'Review already sealed');
assert.deepEqual(fs.readdirSync(abs(ledger)).filter(p=>/^admissions-\d+\.json$/.test(p)).sort().slice(-1),['admissions-017.json']);
const seen=new Set(),checked=new Set();
function inspect(v){
  if(!v||typeof v!=='object')return;
  if(typeof v.path==='string'&&/^[0-9a-f]{64}$/.test(v.sha256||'')){
    const r=ref(v.path);assert.equal(r.sha256,v.sha256,v.path);if(v.bytes!==undefined)assert.equal(r.bytes,v.bytes,v.path);checked.add(v.path+':'+v.sha256);
  }
  for(const c of Object.values(v))if(c&&typeof c==='object')inspect(c);
}
function add(rows){assert(Array.isArray(rows));for(const c of rows){assert(typeof c.entry==='string'&&c.entry.endsWith('.class'));assert(!seen.has(c.entry),`Duplicate ${c.entry}`);seen.add(c.entry);}}
function chain(p){const a=json(p);if(a.previous){inspect(a.previous);chain(a.previous.path);inspect(a.contribution);add(admissionRows(json(a.contribution.path)));}else{inspect(a.baseline);add(json(a.baseline.path).classes);for(const c of a.contributions){inspect(c);add(admissionRows(json(c.path)));}}assert.equal(seen.size,a.current.union);return a.current;}
const before=chain(previous);assert.deepEqual(before,{ordinary:335,adapted:332,union:667});
const first=json(`${base}/run-01/summary.json`),second=json(`${run}/summary.json`);
assert.equal(first.status,'MEASUREMENTS_COMPLETE');assert.equal(second.status,'MEASUREMENTS_COMPLETE');
assert.deepEqual([first.ordinary_candidates,first.compiler_replays,first.strict_comparisons],[0,2,2]);
assert.deepEqual([second.ordinary_candidates,second.compiler_replays,second.strict_comparisons],[1,1,2]);
assert.deepEqual(first.measurements.map(m=>m.status),['COMPILE_FAILED','NOT_ACCEPTED']);
assert.deepEqual(second.measurements.map(m=>m.status),['BOTH_ORACLES_MATCH']);
for(const p of [`${base}/run-01/input-pins.json`,`${run}/input-pins.json`])inspect(json(p));
const acceptedPath=`${run}/accepted-classes.json`,accepted=json(acceptedPath);inspect(accepted);
assert.equal(accepted.policy,'resolved-class-structure-v1');
assert.equal(accepted.original_jar_sha256,'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
assert.equal(ref('lunar-original.jar').sha256,accepted.original_jar_sha256);
assert.equal(accepted.oracle_source_sha256,'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
assert.equal(accepted.verifier_source_sha256,'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
assert.equal(accepted.classes.length,1);
for(const c of accepted.classes){
  assert.equal(c.pipeline,'ordinary');assert.deepEqual(c.adapters,[]);
  assert.deepEqual(c.original_owner_closure,[c.entry]);assert.deepEqual(c.emitted_owner_closure,[c.entry]);
  for(const name of ['historical','current']){
    const r=json(c.strict_reports[name].path);assert.equal(r.policy,accepted.policy);assert.equal(r.original_jar_sha256,accepted.original_jar_sha256);
    assert.deepEqual([r.selected,r.matched,r.mismatched,r.unresolved,r.original_missing],[1,1,0,0,0]);
    assert.equal(r.results[0].entry,c.entry);assert.equal(r.results[0].recompiled_sha256,c.raw_compiler_output.sha256);assert.equal(r.results[0].original_sha256,c.original_class_sha256);
  }
}
add(accepted.classes);
const owned=[base,build];
function walk(p){return fs.readdirSync(abs(p),{withFileTypes:true}).sort((a,b)=>a.name.localeCompare(b.name)).flatMap(d=>d.isDirectory()?walk(`${p}/${d.name}`):[`${p}/${d.name}`]);}
const files=owned.flatMap(walk).map(ref);
fs.writeFileSync(abs(inventory),JSON.stringify({schema:'coordinator-ordinary-review-seal-v1',files,fileCount:files.length,totalBytes:files.reduce((n,r)=>n+r.bytes,0)},null,2)+'\n',{flag:'wx'});
const seal=verifySeal(root,inventory,owned);
const current={ordinary:before.ordinary+1,adapted:before.adapted,union:seen.size};assert.deepEqual(current,{ordinary:336,adapted:332,union:668});
const record={schema:'append-only-recovery-admission-v1',status:'ADMITTED_WITH_PRESERVED_QUALIFICATIONS',previous:{...ref(previous),...before},contribution:{scope:'agent45-wave2/coordinator-ordinary-batch02',...ref(acceptedPath),new_ordinary:1,new_adapted:0,new_union:1,complete_source_units:1,duplicate_identities:[]},coordinator_checks:{seals:[seal],pinned_evidence_references:checked.size,disjoint_union:true,proof_review:{...ref(`${base}/AUDIT.md`),successful_summary:ref(`${run}/summary.json`),earlier_probe_summary:ref(`${base}/run-01/summary.json`),input_pins:ref(`${run}/input-pins.json`)},compiler_invocations_replayed:1,additional_compiler_probes:2,total_compiler_invocations:3,strict_verifier_invocations_replayed:2,additional_strict_probes:2,total_strict_verifier_invocations:4,verifier_compilations:4,compiler_worker_compilations:1,raw_output_hashes_reproduced:1,target_executions:0},current,main_jar_classes:17432,whole_client_readiness:'UNKNOWN',qualifications:['One complete F3 profiler-list helper singleton source owner, not a complete module.','No target post-compiler adapter; exact three lookup-only OriginalSourceCompiler exclusions reproduce the namespace boundary without altering bytes. Original JAR suppliers are excluded from recovery.','Both unchanged strict verifier versions MATCH the reproduced raw worker output. Structural equality is not byte identity, source identity, runtime equivalence or standalone readiness.','Earlier direct-javac F3 failure and numeric utility eight StackMapTable differences are preserved and sealed. The numeric probe contributes zero identities.','No target/native execution; runtime delivery and client activation remain unproven.'],qualification:'Only this one ordinary F3 helper identity is admitted. Other worker proposals, including the Apollo API nine, require separate review.'};
fs.writeFileSync(abs(output),JSON.stringify(record,null,2)+'\n',{flag:'wx'});
assert.deepEqual(json(output).current,current);verifySeal(root,inventory,owned);
console.log(JSON.stringify({status:'ADMITTED',output,current,sealed_files:seal.files,evidence_references:checked.size,successful_compiler_replays:1,successful_strict_comparisons:2,target_executions:0}));
