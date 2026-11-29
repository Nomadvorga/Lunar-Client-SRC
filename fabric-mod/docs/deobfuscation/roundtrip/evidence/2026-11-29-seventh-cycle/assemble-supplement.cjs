// Publish a new saved-evidence snapshot; never execute compilers or proof tools.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const output = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-seventh-cycle';
const previous = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-sixth-cycle';
const run = 'fabric-mod/build/deobfuscation/roundtrip-seventh-cycle-20261129-import-01';
const candidate = 'decompiled/roundtrip-candidates/';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const assert = (ok, message) => { if (!ok) throw Error(message); };
const safe = p => typeof p === 'string' && p.length > 0 && !/[\\:]/.test(p) && !p.startsWith('/') && p.split('/').every(x => x && x !== '.' && x !== '..');
const json = p => JSON.parse(fs.readFileSync(p));
const pending = new Map();
function stage(saved, content, source) {
  assert(safe(saved) && !pending.has(saved.toLowerCase()) && !fs.existsSync(output + '/' + saved), 'Existing or unsafe saved path: ' + saved);
  assert(content.length <= 128 * 1024 * 1024, 'Oversized metadata artifact: ' + saved);
  pending.set(saved.toLowerCase(), {path:saved, source, sha256:sha(content), bytes:content.length, content});
}
function add(source, saved, expected) {
  const content = fs.readFileSync(source);
  assert(!expected || sha(content) === expected, 'Reviewed artifact changed: ' + source);
  stage(saved, content, source);
}
function generated(saved, value) {
  stage(saved, Buffer.from(JSON.stringify(value, null, 2) + '\n'), 'coordinator-saved-evidence-aggregation');
}
const [inventoryPath, reviewedPath] = process.argv.slice(2);
assert(inventoryPath && reviewedPath, 'Pass sealed index inventory and completed independent review');
assert(path.resolve(inventoryPath) === path.resolve(candidate + 'cycle-index-v7/inventory.json'), 'Wrong cycle index');
assert(!fs.existsSync(output + '/supplement-index.json'), 'Snapshot supplement is already sealed');
const base = json(output + '/index.json');
assert(base.schema === 'original-roundtrip-evidence-v1' && base.files.length === 17 && base.whole_client_parity === false, 'Wrong base snapshot');
const review = json(reviewedPath), prior = json(previous + '/coordinator-review.json');
assert(review.schema === 'seventh-cycle-coordinator-reviewed-entries-v1' && review.saved_evidence_review_complete === true, 'Independent review is incomplete');
assert(review.compiler_or_oracle_replayed === false && review.target_classes_loaded_or_executed === false, 'Unexpected measurement claims');
const ordinary = review.ordinary_entries, adapted = review.adapted_entries;
assert(Array.isArray(ordinary) && Array.isArray(adapted), 'Missing reviewed entry sets');
const ordinarySet = new Set(ordinary), adaptedSet = new Set(adapted);
assert(ordinarySet.size === ordinary.length && adaptedSet.size === adapted.length && [...ordinary, ...adapted].every(x => safe(x) && x.endsWith('.class')), 'Unsafe or duplicate class identities');
assert(adapted.every(x => !ordinarySet.has(x)), 'Ordinary/adapted overlap');
assert(prior.ordinary_entries.length === 204 && prior.adapted_entries.length === 126, 'Wrong sealed baseline');
assert(prior.ordinary_entries.every(x => ordinarySet.has(x)) && prior.adapted_entries.every(x => adaptedSet.has(x)), 'A baseline class was lost or reclassified');
const oldOrdinary = new Set(prior.ordinary_entries), oldAdapted = new Set(prior.adapted_entries);
const newOrdinary = ordinary.filter(x => !oldOrdinary.has(x)), newAdapted = adapted.filter(x => !oldAdapted.has(x));
const join = json(run + '/joined/cumulative-ledger.json');
assert(join.unique_structurally_matched_classes_any_batch === 196 && join.unique_structurally_matched_classes_complete_batches === 192, 'Genuine coordinator totals differ');
assert(join.delta.newly_matched_entries.length === 6 && !join.delta.previously_matched_entries_now_failing.length && !join.delta.previously_matched_entries_not_selected.length, 'Coordinator regression or omission');
const genuine = new Set(join.structurally_matched_entries_any_batch);
assert(genuine.size === 196 && [...genuine].every(x => ordinarySet.has(x)), 'Coordinator and reviewed ordinary identities disagree');
const manual = ordinary.filter(x => !genuine.has(x));
assert(manual.length === ordinary.length - 196, 'Manual ordinary partition differs');
const membership = json(run + '/initial-tracked-membership.json');
assert(membership.status === 'ALL_DURABLE_ARTIFACTS_TRACKED' && membership.original_workstreams === 15 && membership.ephemeral_build_rows === 165, 'Initial workstream membership was not checked');
add(run + '/joined/cumulative-ledger.json', 'cumulative-ledger.json');
for (let n = 1; n <= 6; n++) add(run + '/joined/run-0' + n + '.json', 'checked-run-ledgers/run-0' + n + '.json');
add(run + '/imported/import-provenance.json', 'import-provenance.json');
add(run + '/initial-tracked-membership.json', 'initial-workstream-tracked-membership.json');
add(previous + '/cumulative-ledger.json', 'baseline-coordinator-ledger.json');
add(previous + '/coordinator-review.json', 'baseline-coordinator-review.json');
add(previous + '/cycle-metrics.json', 'baseline-cycle-metrics.json');
add(previous + '/webosr-separate-jar-carried.json', 'webosr-separate-jar-carried.json');
for (const name of ['launch-receipt.json', 'baseline-inputs.json', 'README.md']) add(candidate + 'cycle-v7-coordination/' + name, 'coordination/' + name);
const launch = json(candidate + 'cycle-v7-coordination/launch-receipt.json');
assert(launch.agents.length === 15 && new Set(launch.agents.map(x => x.session_id)).size === 15, 'Expected fifteen original sessions');
const scopes = [...launch.agents.map(x => x.scope), 'cycle-index-v7'];
assert(new Set(scopes).size === 16 && scopes.every(safe), 'Terminal scope identities differ');
for (const scope of scopes) add(candidate + scope + '/inventory.json', 'workstream-inventories/' + scope + '.json');
const inventory = json(inventoryPath), rows = inventory.files || inventory.artifacts || inventory.records;
assert(Array.isArray(rows) && rows.length > 0 && rows.length <= 2048, 'Unexpected cycle-index inventory');
for (const row of rows) {
  const prefix = candidate + 'cycle-index-v7/', doc = row.path === 'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v7.md';
  assert(safe(row.path) && (row.path.startsWith(prefix) || doc) && /^[a-f0-9]{64}$/.test(row.sha256), 'Invalid cycle-index artifact ownership');
  add(row.path, 'cycle-index/' + (doc ? 'public-documentation.md' : row.path.slice(prefix.length)), row.sha256);
}
add(inventoryPath, 'cycle-index/inventory.json');
add(reviewedPath, 'coordinator-review.json');
add(run + '/independent-class-review.json', 'independent-class-review.json');
add(run + '/main-index-schema.json', 'main-index-schema.json');
add('C:/Users/PC/AppData/Local/Temp/opencode/Review-LunarSeventhClasses.cjs', 'independent-class-review.cjs');
add('C:/Users/PC/AppData/Local/Temp/opencode/Complete-LunarSeventhReview.cjs', 'complete-coordinator-review.cjs');
const freeze = json(candidate + 'verified-source-bundle-v7/freeze-result.json');
assert(freeze.status === 'PASS' && freeze.ordinary === 204 && freeze.adapted_nonordinary === 126 && freeze.union === 330 && freeze.new_matches === 0 && freeze.no_background_mutations_remain === true, 'Source freeze differs from the preceding baseline');
for (const name of ['freeze-result.json','source-unit-closures.json','unavailable-config-audits.json','metadata-controls.json','payload-java-classification.json','qualifications.json','lossless-report-checks.json','RESULT.md']) add(candidate + 'verified-source-bundle-v7/' + name, 'source-bundle-baseline/' + name);
generated('ordinary-union/ordinary-union-index.json', {schema:'saved-ordinary-union-v7', coordinator_identities:genuine.size, manual_additional:manual.length, ordinary_entries:ordinary, new_ordinary_entries:newOrdinary, manufactured_coordinator_reports:false});
generated('ordinary-union/manual-ordinary-index.json', {schema:'saved-manual-ordinary-v7', entries:manual, evidence:'See reviewed cycle-index class/compiler/report bindings; manual and carried commands remain distinct from coordinator reports.', compiler_replayed:false});
generated('adapted-reviewed-entries.json', adapted);
generated('cycle-metrics.json', {
  schema:'recovery-cycle-metrics-v7',
  original_jar_sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  oracle_sha256:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
  ordinary:{previous:204,current:ordinary.length,new_unique:newOrdinary.length,coordinator_current:196,manual_additional:manual.length,new_coordinator:6,new_manual:newOrdinary.length-6},
  coordinator_complete_matching_batches:{previous:186,current:192,new_unique:6,manual_measurements_excluded:true},
  adapted_excluding_ordinary:{previous:126,current:adapted.length,new_unique:newAdapted.length},
  source_derived_union:{previous:330,current:ordinary.length+adapted.length,new_unique:newOrdinary.length+newAdapted.length},
  ordinary_class_coverage_gain_percentage_points:100*newOrdinary.length/17432,
  expert_whole_project_estimate:{completed_percent:54,remaining_percent:46,previous_completed_percent:52,gain_percentage_points:2,completed_plausible_range:[44,64],measured_algorithm_completion:false,time_forecast:false},
  separate_webosr_jar:{matched:35,selected:37,unresolved:2,new_matches_this_cycle:0},
  materialized_source_baseline:{ordinary:204,adapted:126,union:330,lexical_selected_source_units:freeze.lexical_source_units,selected_source_byte_versions:freeze.selected_source_byte_versions,complete_source_byte_version_bindings:freeze.complete_source_byte_versions,historical_individual_only_versions:freeze.historical_individual_source_representations,includes_seventh_cycle_additions:false},
  source_unit_qualifications:{historical_hud_owned_units_from_exit1:4,prior_client_mixed_units:2,prior_network_mixed_units:1,new_client_mixed_units:2,new_apollo_api_mixed_units:1,network_blocklist_complete_source_closure:false,individual_match_does_not_prove_full_compile:true},
  original_workstreams:15,saved_terminal_scopes:16,initial_terminal_artifact_rows:membership.artifact_rows,initial_durable_artifacts:membership.unique_durable_artifacts,archived_ephemeral_build_rows:165,
  compiler_or_oracle_replayed:false,target_classes_loaded_or_executed:false,jvm_verification_proven:false,runtime_parity_proven:false,whole_client_parity_proven:false
});
add(__filename, 'assemble-supplement.cjs');
for (const item of pending.values()) if (item.source !== 'coordinator-saved-evidence-aggregation') assert(sha(fs.readFileSync(item.source)) === item.sha256, 'Input changed before publication: ' + item.source);
for (const item of pending.values()) {
  const destination = output + '/' + item.path;
  fs.mkdirSync(path.dirname(destination), {recursive:true});
  fs.writeFileSync(destination, item.content, {flag:'wx'});
  assert(sha(fs.readFileSync(destination)) === item.sha256, 'Saved bytes differ: ' + item.path);
}
const files = [...pending.values()].map(({content, ...item}) => item);
fs.writeFileSync(output + '/supplement-index.json', JSON.stringify({schema:'recovery-evidence-supplement-v1',original_workstreams:15,compiler_or_oracle_replayed:false,files,limits:'Saved-evidence aggregation. Coordinator and manual outputs, incomplete closures, mixed units, failed compilers, unavailable historical audits, pin timing and subjective readiness remain distinct.'}, null, 2)+'\n', {flag:'wx'});
console.log(JSON.stringify({status:'SEVENTH_SUPPLEMENT_SAVED',supplemental_artifacts:files.length,ordinary:ordinary.length,adapted:adapted.length,union:ordinary.length+adapted.length,materialized_baseline:330}));
