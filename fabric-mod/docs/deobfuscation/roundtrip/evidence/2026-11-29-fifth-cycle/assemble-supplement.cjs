// Run only after the adapted-cycle-index-v5 handoff is sealed and reviewed.
// This script copies saved evidence. It cannot run compilers or an oracle.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = process.cwd();
const output = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle';
const run = 'fabric-mod/build/deobfuscation/roundtrip-fifth-cycle-20261129-import-01';
const candidate = 'decompiled/roundtrip-candidates/';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const assert = (v, m) => { if (!v) throw new Error(m); };
const safe = p => typeof p === 'string' && p && !p.includes('\\') && !p.includes(':') && !p.startsWith('/') && p.split('/').every(x => x && x !== '.' && x !== '..');
const pending = new Map();
function add(source, saved, expected) {
  assert(safe(saved) && !pending.has(saved.toLowerCase()), 'Unsafe/duplicate saved path: ' + saved);
  assert(!fs.existsSync(output + '/' + saved), 'Refuse existing artifact: ' + saved);
  const b = fs.readFileSync(source);
  assert(b.length <= 32 * 1024 * 1024 && (!expected || sha(b) === expected), 'Input size/hash: ' + source);
  pending.set(saved.toLowerCase(), { path: saved, source, sha256: sha(b), bytes: b.length, content: b });
}
function generated(saved, value) {
  assert(safe(saved) && !pending.has(saved.toLowerCase()) && !fs.existsSync(output + '/' + saved), 'Generated path already exists');
  const b = Buffer.from(JSON.stringify(value, null, 2) + '\n');
  pending.set(saved.toLowerCase(), { path: saved, source: 'coordinator-generated-saved-evidence-aggregation', sha256: sha(b), bytes: b.length, content: b });
}
assert(!fs.existsSync(output + '/supplement-index.json'), 'Refuse sealed supplement');
const ordinaryPath = candidate + 'ordinary-cycle-index-v5/ordinary-union-index.json';
const ordinary = JSON.parse(fs.readFileSync(ordinaryPath));
assert(ordinary.unique_ordinary_matches === 192 && ordinary.new_unique_ordinary_matches === 37 && ordinary.unique_ordinary_matches_in_complete_scopes === 188, 'Ordinary totals');
const join = JSON.parse(fs.readFileSync(run + '/joined/cumulative-ledger.json'));
assert(join.unique_structurally_matched_classes_any_batch === 189 && join.unique_structurally_matched_classes_complete_batches === 185, 'Coordinator counts');
assert(join.delta.newly_matched_entries.length === 34 && !join.delta.previously_matched_entries_now_failing.length && !join.delta.previously_matched_entries_not_selected.length, 'Coordinator delta');

// The caller supplies the reviewed adapted terminal inventory and entry list.
const [inventoryArgument, adaptedEntriesArgument] = process.argv.slice(2);
assert(inventoryArgument && adaptedEntriesArgument, 'Pass sealed adapted inventory and reviewed entries JSON');
const adaptedEntries = JSON.parse(fs.readFileSync(adaptedEntriesArgument));
assert(Array.isArray(adaptedEntries) && adaptedEntries.length === 41 && new Set(adaptedEntries).size === 41, 'Adapted entry count');
const ordinaryEntries = new Set(ordinary.ordinary_entries);
assert(adaptedEntries.every(x => typeof x === 'string' && x.endsWith('.class') && !ordinaryEntries.has(x)), 'Adapted/ordinary overlap');
const baselinePath = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json';
const baseline = JSON.parse(fs.readFileSync(baselinePath));
const oldAdapted = new Set(baseline.classes.map(x => x.entry));
assert(oldAdapted.size === 23 && [...oldAdapted].every(x => adaptedEntries.includes(x)), 'Lost or omitted baseline adapted class');
assert(adaptedEntries.filter(x => !oldAdapted.has(x)).length === 18, 'New adapted identity count');

add(run + '/joined/cumulative-ledger.json', 'cumulative-ledger.json');
for (let i = 1; i <= 4; i++) add(run + '/joined/run-0' + i + '.json', 'checked-run-ledgers/run-0' + i + '.json');
add(run + '/imported/import-provenance.json', 'import-provenance.json');
add('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json', 'baseline-ordinary-cumulative-ledger.json');
add(baselinePath, 'baseline-adapted-class-index.json');
for (const n of ['manual-ordinary-index.json', 'ordinary-union-index.json', 'input-pins.json', 'inventory.json', 'README.md', 'assemble.cjs']) add(candidate + 'ordinary-cycle-index-v5/' + n, 'ordinary-union/' + n);
for (const n of ['launch-receipt.json', 'baseline-inputs.json']) add(candidate + 'cycle-v5-coordination/' + n, 'coordination/' + n);
for (const n of ['freeze-result.json', 'frozen-audit.json', 'match-entries.json']) add(candidate + 'verified-source-bundle-v5/' + n, 'source-bundle-baseline/' + n);
add('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/webosr-separate-jar.json', 'webosr-separate-jar-carried.json');
for (const n of ['audit-result.json', 'no-replay-receipt.json']) add(candidate + 'webosr-contract-v5/evidence/' + n, 'webosr-static-contract/' + n);

const launch = JSON.parse(fs.readFileSync(candidate + 'cycle-v5-coordination/launch-receipt.json'));
const scopes = [...launch.workstreams.map(x => x.scope), 'apollo-api-frame-v5', 'events-dependency-v5', 'hud-switch-field-v5', 'ordinary-cycle-index-v5', 'adapted-cycle-index-v5'];
assert(scopes.length === 20 && new Set(scopes).size === 20, 'Twenty terminal scopes required');
for (const scope of scopes) add(candidate + scope + '/inventory.json', 'workstream-inventories/' + scope + '.json');
assert(path.resolve(inventoryArgument) === path.resolve(candidate + 'adapted-cycle-index-v5/inventory.json'), 'Wrong adapted inventory');
const adaptedInventory = JSON.parse(fs.readFileSync(inventoryArgument));
const rows = adaptedInventory.files || adaptedInventory.artifacts;
assert(Array.isArray(rows) && rows.length > 0 && rows.length <= 1000, 'Adapted inventory rows');
const prefix = candidate + 'adapted-cycle-index-v5/';
for (const row of rows) {
  const document = row.path === 'fabric-mod/docs/deobfuscation/roundtrip/adapted-cycle-index-v5.md';
  assert(safe(row.path) && (row.path.startsWith(prefix) || document) && /^[a-f0-9]{64}$/.test(row.sha256), 'Adapted artifact path/hash');
  add(row.path, 'adapted-cycle-index/' + (document ? 'public-documentation.md' : row.path.slice(prefix.length)), row.sha256);
}
add(inventoryArgument, 'adapted-cycle-index/inventory.json');
add(adaptedEntriesArgument, 'adapted-reviewed-entries.json');
generated('coordinator-review.json', {
  schema: 'fifth-cycle-coordinator-saved-evidence-review-v1',
  adapted_inventory: { path: inventoryArgument, sha256: sha(fs.readFileSync(inventoryArgument)) },
  ordinary_union: { path: ordinaryPath, sha256: sha(fs.readFileSync(ordinaryPath)) },
  manual_ordinary_binding: { independently_checked_by_main: true, classes: 3, complete_source_units: 2, compiler_or_oracle_replayed: false },
  adapted_metadata_controls_recorded: 18,
  adapted_reports_bound: 37,
  adapted_stage_observations: 114,
  adapted_nonmatch_observations_preserved: 63,
  adapted_complete_current_source_units: 12,
  adapted_config_plain_inverse_audit_bytes_available: false,
  adapted_config_stage_binding: 'Preserved summary inputs/tool/spec pins plus complete output inventory and archived class bytes; missing plain audit bytes are not claimed verified.',
  checks_performed: 'Main reviewed the new saved-index adapter, hashes of all 24 terminal artifacts and 1770 protected inputs, ordinary manual command/source/archive bindings and disjoint exact class entry sets.',
  proves_runtime_or_source_text_equivalence: false
});
generated('cycle-metrics.json', {
  schema: 'recovery-cycle-metrics-v5',
  original_jar_sha256: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  oracle_sha256: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
  ordinary: { previous: 155, current: 192, new_unique: 37, coordinator_current: 189, manual_additional: 3 },
  ordinary_in_complete_matching_scopes: { previous: 151, current: 188, new_unique: 37, coordinator_current: 185, manual_additional: 3 },
  adapted_excluding_ordinary: { previous: 23, current: 41, new_unique: 18 },
  source_derived_union: { previous: 178, current: 233, new_unique: 55 },
  ordinary_class_coverage_gain_percentage_points: 100 * 37 / 17432,
  expert_whole_project_estimate: { completed_percent: 50, remaining_percent: 50, previous_completed_percent: 48, gain_percentage_points: 2, completed_plausible_range: [40, 60], measured_algorithm_completion: false, time_forecast: false },
  separate_webosr_jar: { matched: 35, selected: 37, unresolved: 2, new_matches_this_cycle: 0 },
  materialized_source_baseline: { ordinary: 155, adapted: 23, union: 178, java_units: 128, includes_fifth_cycle_additions: false },
  original_workstreams: 15, saved_terminal_scopes: 20,
  aggregation_replayed_compiler_or_oracle: false, runtime_parity_proven: false, whole_client_parity_proven: false
});
add(__filename, 'assemble-supplement.cjs');
for (const r of pending.values()) if (r.source !== 'coordinator-generated-saved-evidence-aggregation') assert(sha(fs.readFileSync(r.source)) === r.sha256, 'Input changed before publication: ' + r.source);
for (const r of pending.values()) {
  const destination = output + '/' + r.path;
  fs.mkdirSync(path.dirname(destination), { recursive: true });
  fs.writeFileSync(destination, r.content, { flag: 'wx' });
  assert(sha(fs.readFileSync(destination)) === r.sha256, 'Saved copy mismatch: ' + r.path);
}
const records = [...pending.values()].map(({ content, ...r }) => r);
fs.writeFileSync(output + '/supplement-index.json', JSON.stringify({ schema: 'recovery-evidence-supplement-v1', original_workstreams: 15, compiler_or_oracle_replayed: false, files: records, limits: 'Saved-evidence aggregation; ordinary manual records remain distinct from coordinator records, all adapted failures and source closure limits remain explicit, and expert readiness is subjective.' }, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ status: 'FIFTH_SUPPLEMENT_SAVED', supplemental_artifacts: records.length, ordinary: 192, adapted_excluding_ordinary: 41, union: 233, source_baseline: 178 }));
