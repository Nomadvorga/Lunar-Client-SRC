// New sixth-cycle publication only; no compiler, transform or oracle execution.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const output = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-sixth-cycle';
const run = 'fabric-mod/build/deobfuscation/roundtrip-sixth-cycle-20261129-import-01';
const candidate = 'decompiled/roundtrip-candidates/';
const previous = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const assert = (v, m) => { if (!v) throw new Error(m); };
const safe = p => typeof p === 'string' && p && !p.includes('\\') && !p.includes(':') && !p.startsWith('/') && p.split('/').every(x => x && x !== '.' && x !== '..');
const pending = new Map();
function add(source, saved, expected) {
  assert(safe(saved) && !pending.has(saved.toLowerCase()), 'Unsafe or duplicate saved path: ' + saved);
  assert(!fs.existsSync(output + '/' + saved), 'Refuse existing artifact: ' + saved);
  const content = fs.readFileSync(source), h = sha(content);
  assert(content.length <= 64 * 1024 * 1024 && (!expected || h === expected), 'Input size/hash: ' + source);
  pending.set(saved.toLowerCase(), { path: saved, source, sha256: h, bytes: content.length, content });
}
function generated(saved, value) {
  assert(safe(saved) && !pending.has(saved.toLowerCase()) && !fs.existsSync(output + '/' + saved), 'Generated path already exists');
  const content = Buffer.from(JSON.stringify(value, null, 2) + '\n');
  pending.set(saved.toLowerCase(), { path: saved, source: 'coordinator-saved-evidence-aggregation', sha256: sha(content), bytes: content.length, content });
}
const [inventoryPath, reviewedPath] = process.argv.slice(2);
assert(inventoryPath && reviewedPath, 'Pass sealed cycle-index inventory and reviewed coordinator summary');
assert(!fs.existsSync(output + '/supplement-index.json'), 'Refuse sealed supplement');
assert(path.resolve(inventoryPath) === path.resolve(candidate + 'cycle-index-v6/inventory.json'), 'Wrong cycle inventory');
const review = JSON.parse(fs.readFileSync(reviewedPath));
assert(review.schema === 'sixth-cycle-coordinator-reviewed-entries-v1' && review.saved_evidence_review_complete === true, 'Unreviewed cycle index');
const ordinary = review.ordinary_entries, adapted = review.adapted_entries;
assert(Array.isArray(ordinary) && ordinary.length === 204 && new Set(ordinary).size === 204, 'Ordinary count');
assert(Array.isArray(adapted) && adapted.length === 126 && new Set(adapted).size === 126, 'Adapted count');
const ordinarySet = new Set(ordinary);
assert([...ordinary, ...adapted].every(x => typeof x === 'string' && safe(x) && x.endsWith('.class')), 'Class entry shape');
assert(adapted.every(x => !ordinarySet.has(x)), 'Ordinary/adapted overlap');
const oldOrdinary = JSON.parse(fs.readFileSync(previous + '/ordinary-union/ordinary-union-index.json')).ordinary_entries;
const oldAdapted = JSON.parse(fs.readFileSync(previous + '/adapted-reviewed-entries.json'));
assert(oldOrdinary.length === 192 && oldOrdinary.every(x => ordinarySet.has(x)), 'Lost baseline ordinary identity');
assert(oldAdapted.length === 41 && oldAdapted.every(x => adapted.includes(x)), 'Lost baseline adapted identity');
assert(ordinary.filter(x => !oldOrdinary.includes(x)).length === 12 && adapted.filter(x => !oldAdapted.includes(x)).length === 85, 'Measured gain');
const join = JSON.parse(fs.readFileSync(run + '/joined/cumulative-ledger.json'));
assert(join.unique_structurally_matched_classes_any_batch === 190 && join.unique_structurally_matched_classes_complete_batches === 186, 'Coordinator count');
assert(join.delta.newly_matched_entries.length === 1 && !join.delta.previously_matched_entries_now_failing.length && !join.delta.previously_matched_entries_not_selected.length, 'Coordinator regression/omission');
assert(join.structurally_matched_entries_any_batch.every(x => ordinarySet.has(x)), 'Coordinator/ordinary union disagreement');
assert(ordinary.filter(x => !join.structurally_matched_entries_any_batch.includes(x)).length === 14, 'Manual ordinary count');
add(run + '/joined/cumulative-ledger.json', 'cumulative-ledger.json');
for (let n = 1; n <= 5; n++) add(run + '/joined/run-0' + n + '.json', 'checked-run-ledgers/run-0' + n + '.json');
add(run + '/imported/import-provenance.json', 'import-provenance.json');
add(run + '/initial-tracked-membership.json', 'initial-workstream-tracked-membership.json');
add(previous + '/cumulative-ledger.json', 'baseline-coordinator-ledger.json');
add(previous + '/ordinary-union/ordinary-union-index.json', 'baseline-ordinary-union.json');
add(previous + '/ordinary-union/manual-ordinary-index.json', 'baseline-manual-ordinary.json');
add(previous + '/adapted-reviewed-entries.json', 'baseline-adapted-entries.json');
add(previous + '/cycle-metrics.json', 'baseline-cycle-metrics.json');
for (const name of ['launch-receipt.json', 'baseline-inputs.json', 'README.md']) add(candidate + 'cycle-v6-coordination/' + name, 'coordination/' + name);
for (const name of ['freeze-result.json', 'frozen-audit.json', 'binding-completion.json', 'complete-source-unit-closures.json', 'unavailable-config-audits.json', 'metadata-controls.json', 'RESULT.md']) add(candidate + 'verified-source-bundle-v6/' + name, 'source-bundle-baseline/' + name);
add(previous + '/webosr-separate-jar-carried.json', 'webosr-separate-jar-carried.json');
const launch = JSON.parse(fs.readFileSync(candidate + 'cycle-v6-coordination/launch-receipt.json'));
assert(launch.agents.length === 15 && new Set(launch.agents.map(x => x.session_id)).size === 15, 'Fifteen original agents');
const scopes = [...launch.agents.map(x => x.scope), 'cycle-index-v6'];
assert(new Set(scopes).size === 16, 'Terminal scope inventory');
for (const scope of scopes) add(candidate + scope + '/inventory.json', 'workstream-inventories/' + scope + '.json');
const inventory = JSON.parse(fs.readFileSync(inventoryPath));
const rows = inventory.files || inventory.artifacts || inventory.records;
assert(Array.isArray(rows) && rows.length > 0 && rows.length <= 2048, 'Cycle index inventory rows');
const prefix = candidate + 'cycle-index-v6/';
for (const row of rows) {
  const document = row.path === 'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v6.md';
  assert(safe(row.path) && (row.path.startsWith(prefix) || document) && /^[a-f0-9]{64}$/.test(row.sha256), 'Cycle artifact ownership/hash');
  add(row.path, 'cycle-index/' + (document ? 'public-documentation.md' : row.path.slice(prefix.length)), row.sha256);
}
add(inventoryPath, 'cycle-index/inventory.json');
add(reviewedPath, 'coordinator-review.json');
generated('cycle-metrics.json', {
  schema: 'recovery-cycle-metrics-v6',
  original_jar_sha256: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  oracle_sha256: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
  ordinary: { previous: 192, current: 204, new_unique: 12, coordinator_current: 190, manual_additional: 14, new_coordinator: 1, new_manual: 11 },
  coordinator_complete_matching_batches: { previous: 185, current: 186, new_unique: 1, manual_measurements_excluded: true },
  adapted_excluding_ordinary: { previous: 41, current: 126, new_unique: 85 },
  source_derived_union: { previous: 233, current: 330, new_unique: 97 },
  ordinary_class_coverage_gain_percentage_points: 100 * 12 / 17432,
  expert_whole_project_estimate: { completed_percent: 52, remaining_percent: 48, previous_completed_percent: 50, gain_percentage_points: 2, completed_plausible_range: [42, 62], measured_algorithm_completion: false, time_forecast: false },
  separate_webosr_jar: { matched: 35, selected: 37, unresolved: 2, new_matches_this_cycle: 0 },
  materialized_source_baseline: { ordinary: 192, adapted: 41, union: 233, lexical_selected_source_units: 175, selected_source_byte_versions: 176, complete_source_byte_version_bindings: 174, historical_individual_only_versions: 2, includes_sixth_cycle_additions: false },
  source_unit_qualifications: { hud_accepted_units_from_partially_failed_compiler: 4, client_ordinary_nested_classes_with_adapted_outers: 2, network_ordinary_outer_with_adapted_anonymous_sibling: 1, individual_match_does_not_prove_full_compile: true },
  original_workstreams: 15, saved_terminal_scopes: 16,
  compiler_or_oracle_replayed: false, target_classes_loaded_or_executed: false, jvm_verification_proven: false, runtime_parity_proven: false, whole_client_parity_proven: false
});
add(__filename, 'assemble-supplement.cjs');
for (const item of pending.values()) if (item.source !== 'coordinator-saved-evidence-aggregation') assert(sha(fs.readFileSync(item.source)) === item.sha256, 'Input changed before publication: ' + item.source);
for (const item of pending.values()) {
  const destination = output + '/' + item.path;
  fs.mkdirSync(path.dirname(destination), { recursive: true });
  fs.writeFileSync(destination, item.content, { flag: 'wx' });
  assert(sha(fs.readFileSync(destination)) === item.sha256, 'Saved byte mismatch');
}
const files = [...pending.values()].map(({ content, ...item }) => item);
fs.writeFileSync(output + '/supplement-index.json', JSON.stringify({ schema: 'recovery-evidence-supplement-v1', original_workstreams: 15, compiler_or_oracle_replayed: false, files, limits: 'Saved-evidence union only. Coordinator/manual measurements, mixed source closures, partial compiler failures, unsupported attributes and subjective readiness remain explicit.' }, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ status: 'SIXTH_SUPPLEMENT_SAVED', supplemental_artifacts: files.length, ordinary: 204, adapted: 126, union: 330, materialized_baseline: 233 }));
