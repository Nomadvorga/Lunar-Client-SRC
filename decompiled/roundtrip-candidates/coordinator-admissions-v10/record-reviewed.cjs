'use strict';
// Records coordinator-reviewed proof; file integrity alone never establishes admission.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const {verifySeal} = require('../../../fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs');
const root = path.resolve(__dirname, '../../..');
const read = p => fs.readFileSync(path.resolve(root, p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => ({path: p, sha256: sha(read(p)), bytes: read(p).length});
const rows = a => Array.isArray(a.classes) ? a.classes : (Array.isArray(a.accepted) ? a.accepted : a.entries);
const spec = json(process.argv[2]);
assert(spec.proof_review && spec.qualifications && spec.output && spec.previous);
assert(!fs.existsSync(path.resolve(root, spec.output)), 'Append-only output already exists');
const seen = new Set();
function add(list) {
  for (const c of list) {
    assert(typeof c.entry === 'string' && c.entry.endsWith('.class'));
    assert(!seen.has(c.entry), 'Duplicate identity: ' + c.entry);
    seen.add(c.entry);
  }
}
function chain(p) {
  const a = json(p);
  if (a.previous) {
    assert.equal(sha(read(a.previous.path)), a.previous.sha256);
    chain(a.previous.path);
    assert.equal(sha(read(a.contribution.path)), a.contribution.sha256);
    add(rows(json(a.contribution.path)));
  } else {
    assert.equal(sha(read(a.baseline.path)), a.baseline.sha256);
    add(json(a.baseline.path).classes);
    for (const c of a.contributions) add(rows(json(c.path)));
  }
  assert.equal(seen.size, a.current.union);
  return a.current;
}
const before = chain(spec.previous);
const seals = spec.seals.map(s => verifySeal(root, s.inventory, s.owned));
const accepted = json(spec.accepted);
assert.equal(accepted.policy ?? spec.policy, 'resolved-class-structure-v1');
assert.equal(accepted.original_jar_sha256 ?? spec.original_jar_sha256, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
assert.equal(accepted.oracle_source_sha256 ?? spec.oracle_source_sha256, 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
if (spec.verifier_source_sha256 !== undefined) {
  assert.match(spec.verifier_source_sha256, /^[0-9a-f]{64}$/);
  assert.equal(sha(read('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')), spec.verifier_source_sha256);
  if (accepted.verifier_source_sha256 !== undefined) assert.equal(accepted.verifier_source_sha256, spec.verifier_source_sha256);
}
const classes = rows(accepted);
assert(Array.isArray(classes));
let ordinary = 0, adapted = 0;
for (const c of classes) {
  const pipeline = c.pipeline || c.classification;
  if (pipeline === 'ordinary') ordinary++;
  else { assert.equal(pipeline, 'adapted'); adapted++; }
}
const sourceUnitValue = accepted.new_complete_source_units ?? accepted.source_units
  ?? accepted.completeSourceUnits ?? accepted.complete_source_units ?? accepted.sourceUnits;
const sourceUnits = Array.isArray(sourceUnitValue) ? sourceUnitValue.length : sourceUnitValue;
assert.deepEqual([ordinary, adapted, sourceUnits], spec.counts);
// Rehash all explicit pinned evidence references in the accepted handoff.
const checked = new Set();
function inspect(v) {
  if (!v || typeof v !== 'object') return;
  if (typeof v.path === 'string' && /^[0-9a-f]{64}$/.test(v.sha256 || '')) {
    const key = v.path + ':' + v.sha256;
    if (!checked.has(key)) {
      const b = read(v.path);
      assert.equal(sha(b), v.sha256, v.path);
      if (v.bytes !== undefined) assert.equal(b.length, v.bytes, v.path);
      checked.add(key);
    }
  }
  for (const child of Object.values(v)) if (child && typeof child === 'object') inspect(child);
}
inspect(accepted);
for (const pin of spec.reviewed_evidence ?? []) {
  assert(pin && typeof pin.path === 'string' && /^[0-9a-f]{64}$/.test(pin.sha256 || ''));
  const b = read(pin.path);
  assert.equal(sha(b), pin.sha256, pin.path);
  if (pin.bytes !== undefined) assert.equal(b.length, pin.bytes, pin.path);
  checked.add(pin.path + ':' + pin.sha256);
}
add(classes);
const current = {ordinary: before.ordinary + ordinary, adapted: before.adapted + adapted, union: seen.size};
assert.equal(current.ordinary + current.adapted, current.union);
const output = {
  schema: 'append-only-recovery-admission-v1',
  status: 'ADMITTED_WITH_PRESERVED_QUALIFICATIONS',
  previous: {...ref(spec.previous), ...before},
  contribution: {scope: spec.scope, path: spec.accepted, sha256: sha(read(spec.accepted)),
    new_ordinary: ordinary, new_adapted: adapted, new_union: classes.length,
    complete_source_units: spec.counts[2], duplicate_identities: []},
  coordinator_checks: {seals, pinned_evidence_references: checked.size,
    disjoint_union: true, proof_review: spec.proof_review, native_measurements_replayed: 0},
  current, main_jar_classes: 17432, whole_client_readiness: 'UNKNOWN',
  qualifications: spec.qualifications,
  qualification: 'The sealed native/review handoffs retain all historical limits. Structural coverage does not establish complete original source text, runtime equivalence or a standalone client build.'
};
fs.writeFileSync(path.resolve(root, spec.output), JSON.stringify(output, null, 2) + '\n', {flag: 'wx'});
console.log(JSON.stringify({status: 'RECORDED', output: spec.output, current, evidence_references: checked.size}));
