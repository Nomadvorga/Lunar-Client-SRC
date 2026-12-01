'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../../..');
const base = path.relative(root, __dirname).replace(/\\/g, '/');
const run = `${base}/run-01`;
const build = 'fabric-mod/build/agent45-wave2/coordinator-ordinary-batch01/run-01';
const ledger = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const previous = `${ledger}/admissions-016.json`;
const output = `${ledger}/admissions-017.json`;
const inventory = `${base}/inventory.json`;
const abs = p => path.resolve(root, p);
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b=read(p); return {path:p, bytes:b.length, sha256:sha(b)}; };
const {verifySeal} = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows = require(abs(`${ledger}/admission-rows.cjs`));
assert(!fs.existsSync(abs(output)), 'Append-only admission already exists');
assert(!fs.existsSync(abs(inventory)), 'Review already sealed; inspect instead of overwriting');
assert.deepEqual(fs.readdirSync(abs(ledger)).filter(p=>/^admissions-\d+\.json$/.test(p)).sort().slice(-1), ['admissions-016.json']);
const seen = new Set();
const checked = new Set();
function inspect(v) {
  if (!v || typeof v!=='object') return;
  if (typeof v.path==='string' && /^[0-9a-f]{64}$/.test(v.sha256 || '')) {
    const r=ref(v.path); assert.equal(r.sha256,v.sha256,v.path);
    if (v.bytes!==undefined) assert.equal(r.bytes,v.bytes,v.path);
    checked.add(v.path+':'+v.sha256);
  }
  for (const child of Object.values(v)) if (child && typeof child==='object') inspect(child);
}
function add(rows) {
  assert(Array.isArray(rows));
  for (const c of rows) { assert(typeof c.entry==='string' && c.entry.endsWith('.class')); assert(!seen.has(c.entry),c.entry); seen.add(c.entry); }
}
function chain(p) {
  const a=json(p);
  if (a.previous) { inspect(a.previous); chain(a.previous.path); inspect(a.contribution); add(admissionRows(json(a.contribution.path))); }
  else { inspect(a.baseline); add(json(a.baseline.path).classes); for (const c of a.contributions) { inspect(c); add(admissionRows(json(c.path))); } }
  assert.equal(seen.size,a.current.union); return a.current;
}
const before=chain(previous);
assert.deepEqual(before,{ordinary:331,adapted:332,union:663});
const summary=json(`${run}/summary.json`);
assert.equal(summary.status,'PASS');
assert.deepEqual([summary.compiler_replays,summary.strict_comparisons,summary.raw_output_hashes_reproduced,summary.target_executions,summary.admissions_written],[4,8,4,0,0]);
const acceptedPath=`${run}/accepted-classes.json`;
const accepted=json(acceptedPath);
inspect(accepted);
inspect(json(`${run}/input-pins.json`));
assert.equal(accepted.policy,'resolved-class-structure-v1');
assert.equal(accepted.original_jar_sha256,'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
assert.equal(ref('lunar-original.jar').sha256,accepted.original_jar_sha256);
assert.equal(accepted.oracle_source_sha256,'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
assert.equal(accepted.verifier_source_sha256,'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
assert.equal(accepted.classes.length,4);
for (const c of accepted.classes) {
  assert.equal(c.pipeline,'ordinary'); assert.deepEqual(c.adapters,[]);
  assert.deepEqual(c.original_owner_closure,[c.entry]); assert.deepEqual(c.emitted_owner_closure,[c.entry]);
  for (const name of ['historical','current']) {
    const r=json(c.strict_reports[name].path);
    assert.equal(r.policy,accepted.policy); assert.equal(r.original_jar_sha256,accepted.original_jar_sha256);
    assert.deepEqual([r.selected,r.matched,r.mismatched,r.unresolved,r.original_missing],[1,1,0,0,0]);
    assert.equal(r.results[0].entry,c.entry); assert.equal(r.results[0].recompiled_sha256,c.raw_compiler_output.sha256);
    assert.equal(r.results[0].original_sha256,c.original_class_sha256);
  }
}
add(accepted.classes);
const owned=[base,build];
function walk(p) { return fs.readdirSync(abs(p),{withFileTypes:true}).sort((a,b)=>a.name.localeCompare(b.name)).flatMap(d=>d.isDirectory()?walk(`${p}/${d.name}`):[`${p}/${d.name}`]); }
const files=owned.flatMap(walk).map(ref);
fs.writeFileSync(abs(inventory),JSON.stringify({schema:'coordinator-ordinary-review-seal-v1',files,fileCount:files.length,totalBytes:files.reduce((n,r)=>n+r.bytes,0)},null,2)+'\n',{flag:'wx'});
const seal=verifySeal(root,inventory,owned);
const current={ordinary:before.ordinary+4,adapted:before.adapted,union:seen.size};
assert.deepEqual(current,{ordinary:335,adapted:332,union:667});
const record={schema:'append-only-recovery-admission-v1',status:'ADMITTED_WITH_PRESERVED_QUALIFICATIONS',previous:{...ref(previous),...before},contribution:{scope:'agent45-wave2/coordinator-ordinary-batch01',...ref(acceptedPath),new_ordinary:4,new_adapted:0,new_union:4,complete_source_units:4,duplicate_identities:[]},coordinator_checks:{seals:[seal],pinned_evidence_references:checked.size,disjoint_union:true,proof_review:{...ref(`${base}/AUDIT.md`),summary:ref(`${run}/summary.json`),input_pins:ref(`${run}/input-pins.json`)},compiler_invocations_replayed:4,strict_verifier_invocations_replayed:8,verifier_compilations:2,raw_output_hashes_reproduced:4,target_executions:0},current,main_jar_classes:17432,whole_client_readiness:'UNKNOWN',qualifications:['Four complete singleton source owners, not four complete modules.','No post-compiler adapters. Task04 uses the pinned dependency-only namespace view; it was not independently regenerated. Compiler suppliers are excluded.','Historical and current unchanged verifiers both MATCH; comparison policy is structural, not byte-identical or original source-text identity.','No target/native execution; runtime activation, full runtime equivalence and standalone client readiness remain unproven.','Earlier failed worker attempts and worker limitations remain preserved in linked reports.'],qualification:'Only these four disjoint ordinary identities are admitted. Broader modules, adapted candidates and the Apollo API nine require separate coordinator review.'};
fs.writeFileSync(abs(output),JSON.stringify(record,null,2)+'\n',{flag:'wx'});
assert.equal(json(output).current.union,667);
verifySeal(root,inventory,owned);
console.log(JSON.stringify({status:'ADMITTED',output,current,sealed_files:seal.files,evidence_references:checked.size,compiler_replays:4,strict_comparisons:8,target_executions:0}));
