'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');

const root = path.resolve(__dirname, '../../..');
const ledger = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const previous = `${ledger}/admissions-020.json`;
const output = `${ledger}/admissions-021.json`;
const review = 'decompiled/agent45-wave3/coordinator-review-23';
const build = 'fabric-mod/build/agent45-wave3/coordinator-review-23';
const abs = p => path.resolve(root, p);
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b = read(p); return {path: p, bytes: b.length, sha256: sha(b)}; };
const write = (p, v) => fs.writeFileSync(abs(p), JSON.stringify(v, null, 2) + '\n', {flag: 'wx'});
const {verifySeal} = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows = require(abs(`${ledger}/admission-rows.cjs`));

const seen = new Set();
const checked = new Set();
function inspect(value) {
  if (!value || typeof value !== 'object') return;
  if (typeof value.path === 'string' && /^[0-9a-f]{64}$/.test(value.sha256 || '')) {
    const actual = ref(value.path);
    assert.equal(actual.sha256, value.sha256, value.path);
    if (value.bytes !== undefined) assert.equal(actual.bytes, value.bytes, value.path);
    checked.add(`${value.path}:${value.sha256}`);
  }
  for (const child of Object.values(value)) if (child && typeof child === 'object') inspect(child);
}
function add(rows) {
  assert(Array.isArray(rows));
  for (const row of rows) {
    assert(typeof row.entry === 'string' && row.entry.endsWith('.class'));
    assert(!seen.has(row.entry), `duplicate admission identity ${row.entry}`);
    seen.add(row.entry);
  }
}
function verifyChain(p) {
  const record = json(p);
  if (record.previous) {
    inspect(record.previous);
    const before = verifyChain(record.previous.path);
    inspect(record.contribution);
    const rows = admissionRows(json(record.contribution.path));
    assert.equal(rows.length, record.contribution.new_union);
    add(rows);
    assert.equal(record.current.ordinary, before.ordinary + record.contribution.new_ordinary);
    assert.equal(record.current.adapted, before.adapted + record.contribution.new_adapted);
  } else {
    inspect(record.baseline);
    add(json(record.baseline.path).classes);
    for (const contribution of record.contributions) {
      inspect(contribution);
      add(admissionRows(json(contribution.path)));
    }
  }
  assert.equal(seen.size, record.current.union);
  assert.equal(record.current.ordinary + record.current.adapted, record.current.union);
  return record.current;
}

assert(!fs.existsSync(abs(output)), 'admissions-021 already exists; do not overwrite');
const admissionFiles = fs.readdirSync(abs(ledger)).filter(name => /^admissions-\d+\.json$/.test(name)).sort();
assert.equal(admissionFiles.at(-1), 'admissions-020.json', 'admission head advanced; reconcile again');
const before = verifyChain(previous);
assert.deepEqual(before, {ordinary: 336, adapted: 346, union: 682});

const jar = ref('lunar-original.jar');
assert.deepEqual([jar.bytes, jar.sha256], [58984756, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441']);
const checks = json(`${review}/coordinator-checks.json`);
const reviewedPath = `${review}/accepted-classes.json`;
const acceptedPath = 'decompiled/agent45-wave3/coordinator-admission-021/accepted-classes.json';
const accepted = json(reviewedPath);
assert.equal(checks.status, 'PASS');
assert.deepEqual(checks.before, before);
assert.deepEqual(checks.projection, {ordinary: 359, adapted: 346, union: 705});
assert.equal(accepted.status, 'QUALIFIED_REVIEW_COMPLETE_PENDING_APPEND');
assert.deepEqual([accepted.new_ordinary, accepted.new_adapted, accepted.new_union, accepted.complete_source_units], [23, 0, 23, 23]);
assert.equal(accepted.original_jar_sha256, jar.sha256);
assert.equal(accepted.classes.length, 23);
inspect(accepted);

const ownSeal = verifySeal(root, `${review}/inventory.json`, [review, build]);
const storedReviewSeal = checks.coordinator_review_seal;
assert.equal(storedReviewSeal, undefined, 'unexpected embedded seal field');
const currentVerifier = ref('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const historicalVerifier = ref('decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java');
assert.equal(currentVerifier.sha256, '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
assert.equal(historicalVerifier.sha256, 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');

const stagedEntries = accepted.classes.map(row => row.entry).sort();
assert.equal(new Set(stagedEntries).size, 23);
for (const row of accepted.classes) {
  assert.equal(row.pipeline, 'ordinary');
  assert.deepEqual(row.original_owner_closure, [row.entry]);
  assert.deepEqual(row.emitted_owner_closure, [row.entry]);
  assert.equal(ref(row.compiler_output.path).sha256, row.compiler_output.sha256);
  assert(!seen.has(row.entry), `already admitted ${row.entry}`);
}

const closure = json(`${review}/original-closure-check.json`);
assert.equal(closure.class_entries, 17432);
assert.deepEqual(closure.rows.map(row => row.entry).sort(), stagedEntries);
for (const row of closure.rows) {
  const candidate = accepted.classes.find(item => item.entry === row.entry);
  assert.equal(row.sha256, candidate.original_class_sha256, row.entry);
  if (candidate.original_class_bytes !== undefined) assert.equal(row.bytes, candidate.original_class_bytes, row.entry);
  candidate.original_class_bytes = row.bytes;
}

const verifierResults = [];
for (const [label, expectedHash] of [['current', currentVerifier.sha256], ['historical', historicalVerifier.sha256]]) {
  const reportPath = `${review}/${label}-strict.json`;
  const commandPath = `${review}/${label}-strict.command.json`;
  const report = json(reportPath);
  assert.equal(report.policy, 'resolved-class-structure-v1');
  assert.equal(report.original_jar_sha256, jar.sha256);
  assert.equal(report.selected_scope_matches, true);
  assert.equal(report.target_classes_loaded_or_executed, false);
  assert.deepEqual([report.selected, report.matched, report.mismatched, report.unresolved, report.original_missing], [23, 23, 0, 0, 0]);
  assert.deepEqual(report.errors, []);
  assert.deepEqual(report.results.map(row => row.entry).sort(), stagedEntries);
  for (const candidate of accepted.classes) {
    const result = report.results.find(row => row.entry === candidate.entry);
    assert.equal(result.status, 'MATCH', candidate.entry);
    assert.equal(result.original_sha256, candidate.original_class_sha256, candidate.entry);
    assert.equal(result.recompiled_sha256, candidate.compiler_output.sha256, candidate.entry);
    assert.deepEqual(result.differences, [], candidate.entry);
  }
  assert.equal(expectedHash, label === 'current' ? currentVerifier.sha256 : historicalVerifier.sha256);
  verifierResults.push({label, verifier_source_sha256: expectedHash, report: ref(reportPath), command: ref(commandPath), selected: 23, matched: 23, mismatched: 0, unresolved: 0, target_classes_loaded_or_executed: false});
}

const reservation = checks.reservation_reconciliation;
assert.deepEqual(reservation.historical_v9.overlaps, ['com/lunarclient/apollo/mods/impl/ModBossbar.class']);
assert.deepEqual(reservation.snapshot_v11.overlaps, []);
const current = {ordinary: 359, adapted: 346, union: 705};
const qualifications = [
  'Twenty-three ordinary singleton owner closures from wave3 Tasks 07, 17 and 25; both unchanged structural verifiers independently MATCH all 23 staged outputs.',
  'The older v9 reservation snapshot lists ModBossbar; the overlap is preserved in coordinator evidence. The later v11 snapshot and current admissions-020/head020 contain no selected identity or owner overlap.',
  'Strict structural matches do not prove original source text, byte identity, full JVM verification, dependency closure, runtime activation, native behavior, complete module recovery or whole-client readiness.',
  'No target/client/native code was executed. No target compiler was replayed by the coordinator; the two strict verifiers were run over the combined staged classes.'
];

write(acceptedPath, {...accepted, reviewed_manifest: ref(reviewedPath), original_closure: ref(`${review}/original-closure-check.json`), qualification: 'Original byte lengths are filled from the independently hashed original-JAR closure; the sealed review manifest is preserved unchanged.'});
const appendInventory = 'decompiled/agent45-wave3/coordinator-admission-021/inventory.json';
const appendFiles = ['decompiled/agent45-wave3/coordinator-admission-021/append.cjs', acceptedPath].map(ref);
write(appendInventory, {schema: 'coordinator-admission-seal-v1', files: appendFiles, fileCount: appendFiles.length, totalBytes: appendFiles.reduce((sum, item) => sum + item.bytes, 0)});
const appendSeal = verifySeal(root, appendInventory, ['decompiled/agent45-wave3/coordinator-admission-021']);
const record = {
  schema: 'append-only-recovery-admission-v1',
  status: 'ADMITTED_WITH_PRESERVED_QUALIFICATIONS',
  previous: {...ref(previous), ...before},
  contribution: {
    scope: 'agent45-wave3/coordinator-review-23',
    ...ref(acceptedPath),
    new_ordinary: 23,
    new_adapted: 0,
    new_union: 23,
    complete_source_units: 23,
    duplicate_identities: []
  },
  coordinator_checks: {
    seals: [...checks.inventory_checks, ownSeal, appendSeal],
    proof_review: {audit: ref(`${review}/AUDIT.md`), checks: ref(`${review}/coordinator-checks.json`), original_closure: ref(`${review}/original-closure-check.json`), accepted_manifest: ref(acceptedPath)},
    verifier_results: verifierResults,
    disjoint_union: true,
    historical_reservation_overlap_preserved: true,
    original_entry_rehashes: 23,
    original_singleton_closures: 23,
    coordinator_compiler_invocations: 0,
    coordinator_strict_verifier_invocations: 2,
    target_executions: 0
  },
  current,
  main_jar_classes: 17432,
  whole_client_readiness: 'UNKNOWN',
  qualifications
};
write(output, record);
assert.deepEqual(json(output).current, current);
console.log(JSON.stringify({status: 'ADMITTED', output, before, current, accepted: accepted.classes.length, current_matches: 23, historical_matches: 23, original_entry_rehashes: 23, coordinator_compiler_invocations: 0, coordinator_strict_verifier_invocations: 2, target_executions: 0, verified_references: checked.size}));
