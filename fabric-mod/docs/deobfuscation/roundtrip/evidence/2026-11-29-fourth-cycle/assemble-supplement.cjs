const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = process.cwd();
const build = 'fabric-mod/build/deobfuscation/roundtrip-fourth-cycle-20261129-import-01';
const snapshot = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle';
const originalSha = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const oracleSha = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(path.resolve(root, p))).digest('hex');
const read = p => JSON.parse(fs.readFileSync(path.resolve(root, p), 'utf8').replace(/^\uFEFF/, ''));
const requireFact = (fact, text) => { if (!fact) throw new Error(text); };
const additions = [];
const pending = new Map();
const bytesHash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const json = (name, value) => {
  requireFact(!pending.has(name), 'Duplicate supplement name');
  const bytes = Buffer.from(JSON.stringify(value, null, 2) + '\n');
  pending.set(name, bytes);
  additions.push({ source: 'coordinator aggregation of saved measurements', saved: name, sha256: bytesHash(bytes) });
};
const copy = (source, name) => {
  requireFact(!pending.has(name), 'Duplicate supplement name');
  const sha = hash(source), bytes = fs.readFileSync(path.resolve(root, source));
  requireFact(hash(source) === sha && bytesHash(bytes) === sha, 'Copy drift: ' + source);
  pending.set(name, bytes);
  additions.push({ source, saved: name, sha256: sha });
};
requireFact(hash('lunar-original.jar') === originalSha, 'Original JAR drift');
requireFact(hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') === oracleSha, 'Oracle drift');
const ledgerPath = build + '/joined/cumulative-ledger.json';
const ledger = read(ledgerPath);
requireFact(ledger.unique_structurally_matched_classes_any_batch === 155 && ledger.unique_structurally_matched_classes_complete_batches === 151, 'Ordinary counts');
requireFact(ledger.delta.newly_matched_entries.length === 16 && ledger.delta.previously_matched_entries_now_failing.length === 0 && ledger.delta.previously_matched_entries_not_selected.length === 0, 'Ordinary delta');
const ordinary = new Set(ledger.structurally_matched_entries_any_batch);
const selectionPath = 'decompiled/roundtrip-candidates/verified-source-bundle-v4/selection.json';
const selection = read(selectionPath);
const baselineAdapted = selection.classes.filter(x => x.pipeline === 'adapted');
requireFact(baselineAdapted.length === 7, 'Old adapted baseline');
const profiles = [];
for (const source of new Set(baselineAdapted.map(x => x.verificationReport.path))) {
  for (const row of baselineAdapted.filter(x => x.verificationReport.path === source)) {
    requireFact(hash(source) === row.verificationReport.sha256 && hash(row.verifiedClass.path) === row.verifiedClass.sha256, 'Old adapted proof drift');
  }
  profiles.push({ id: 'previous-' + (profiles.length + 1), scope: 'previous-seven', source });
}
const hud = read('decompiled/roundtrip-candidates/hud-editor-v4/evidence/summary.json');
hud.experiments.forEach((x, i) => profiles.push({ id: 'hud-' + (i + 1), scope: 'hud-editor-v4', source: x.strict_report }));
profiles.push(
  { id: 'coordinates', scope: 'coordinates-v4', source: 'decompiled/roundtrip-candidates/coordinates-v4/evidence/trial-02-renderer-sequence/captured-strict.json' },
  { id: 'events-enum', scope: 'events-v4', source: 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01/02-frames-pruned-strict.json' },
  { id: 'events-debug', scope: 'events-v4', source: 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01/debug-frames-pruned-strict.json' },
  { id: 'config', scope: 'config-v4', source: 'decompiled/roundtrip-candidates/config-v4/evidence/strict-final-all-seven.json' },
  { id: 'render-input', scope: 'render-input-v4', source: 'decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-named-strict.json' },
  { id: 'captured-fields', scope: 'captured-fields-v4', source: 'decompiled/roundtrip-candidates/captured-fields-v4/real-trial/restored-vs-original-strict.json' }
);
const matched = new Map(), summaries = [], ordinaryOverlaps = [];
for (const profile of profiles) {
  const report = read(profile.source), sourceSha = hash(profile.source);
  requireFact(report.policy === 'resolved-class-structure-v1' && report.original_jar_sha256 === originalSha, 'Wrong comparison identity: ' + profile.id);
  requireFact(Array.isArray(report.results) && report.results.length === report.selected && report.errors.length === 0, 'Incomplete comparison: ' + profile.id);
  requireFact(new Set(report.results.map(x => x.entry)).size === report.results.length, 'Duplicate entry: ' + profile.id);
  requireFact(report.results.filter(x => x.status === 'MATCH').length === report.matched, 'Match count: ' + profile.id);
  const compact = { ...report };
  delete compact.original_only;
  compact.original_only_name_list_omitted = true;
  compact.source_full_report = { path: profile.source, sha256: sourceSha };
  json('adapted/' + profile.id + '.json', compact);
  summaries.push({ ...profile, report_sha256: sourceSha, selected: report.selected, matched: report.matched, mismatched: report.mismatched, unresolved: report.unresolved, original_missing: report.original_missing });
  for (const result of report.results.filter(x => x.status === 'MATCH')) {
    requireFact(result.differences.length === 0 && /^[0-9a-f]{64}$/.test(result.original_sha256) && /^[0-9a-f]{64}$/.test(result.recompiled_sha256), 'Invalid accepted result');
    const observation = { profile: profile.id, scope: profile.scope, report: profile.source, report_sha256: sourceSha, original_sha256: result.original_sha256, recompiled_sha256: result.recompiled_sha256 };
    if (ordinary.has(result.entry)) { ordinaryOverlaps.push({ entry: result.entry, ...observation }); continue; }
    const record = matched.get(result.entry) || { entry: result.entry, original_sha256: result.original_sha256, observations: [] };
    requireFact(record.original_sha256 === result.original_sha256, 'Conflicting original identity');
    record.observations.push(observation);
    matched.set(result.entry, record);
  }
  requireFact(hash(profile.source) === sourceSha, 'Report changed while reading');
}
const oldEntries = new Set(baselineAdapted.map(x => x.entry));
const allEntries = [...matched.keys()].sort();
const newEntries = allEntries.filter(x => !oldEntries.has(x));
requireFact([...oldEntries].every(x => matched.has(x)), 'Lost prior adapted match');
requireFact(allEntries.length === 23 && newEntries.length === 16, 'Unexpected deduplicated adapted counts');
json('adapted-class-index.json', {
  schema: 'recovery-adapted-class-index-v1', pipeline: 'source-derived-adapted',
  original_jar_sha256: originalSha, oracle_sha256: oracleSha,
  ordinary_ledger: { source: ledgerPath, sha256: hash(ledgerPath) },
  counts: { prior_unique: oldEntries.size, current_unique_excluding_ordinary: allEntries.length, new_unique: newEntries.length, overlapping_ordinary_observations_excluded: ordinaryOverlaps.length },
  new_entries: newEntries, ordinary_overlaps: ordinaryOverlaps,
  duplicate_adapted_observations: [...matched.values()].filter(x => x.observations.length > 1),
  classes: [...matched.values()].sort((a, b) => a.entry.localeCompare(b.entry)), comparisons: summaries,
  source_compilation_repeated: false, oracle_execution_repeated: false, runtime_tested: false, whole_client_parity: false,
  limits: ['Aggregates saved strict measurements already reviewed with upstream inventories; does not re-execute the oracle.', 'Partial failing scopes remain visible. A MATCH entry does not certify its siblings.', 'Type, member-name, frame-local and metadata adaptations remain distinct from ordinary compilation.']
});
const webSource = read('decompiled/roundtrip-candidates/webosr-v4/evidence/final-selected-classes.json').report;
const web = read(webSource);
requireFact(web.original_jar_sha256 === '9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392' && web.selected === 37 && web.matched === 35 && web.unresolved === 2 && web.mismatched === 0, 'WebOSR counts');
const webCompact = { ...web }; delete webCompact.original_only;
webCompact.original_only_name_list_omitted = true;
webCompact.source_full_report = { path: webSource, sha256: hash(webSource) };
json('webosr-separate-jar.json', webCompact);
copy(ledgerPath, 'cumulative-ledger.json');
copy('fabric-mod/build/deobfuscation/roundtrip-third-cycle-20261129-import-01/joined/cumulative-ledger.json', 'baseline-cumulative-ledger.json');
for (let i = 1; i <= 3; i++) copy(build + '/joined/run-0' + i + '.json', 'run-0' + i + '.json');
copy(build + '/imported/import-provenance.json', 'import-provenance.json');
copy(selectionPath, 'baseline-source-bundle-selection.json');
copy('decompiled/roundtrip-candidates/verified-source-bundle-v4/freeze-result.json', 'source-bundle-freeze.json');
copy('decompiled/roundtrip-candidates/verified-source-bundle-v4/frozen-audit.json', 'source-bundle-audit.json');
copy(__filename, 'assemble-supplement.cjs');
json('cycle-metrics.json', {
  schema: 'recovery-cycle-metrics-v1', original_class_count: 17432,
  ordinary: { previous: 139, current: 155, newly_matched: 16, current_complete_batch_classes: 151, class_coverage_gain_percentage_points: 100 * 16 / 17432 },
  adapted_excluding_ordinary: { previous: 7, current: 23, newly_matched: 16 },
  source_derived_union: { current: 178, previous: 146, newly_matched: 32 },
  other_jar_webosr: { previous: 30, current: 35, selected: 37, unresolved: 2 },
  expert_whole_project_estimate: { previous_completed_percent: 46, completed_percent: 48, remaining_percent: 52, approximate_gain_percentage_points: 2, measured: false, broad_completed_range_percent: [38, 58] },
  runtime_tested: false, whole_client_parity: false
});
for (const name of pending.keys()) requireFact(!fs.existsSync(path.resolve(root, snapshot, name)), 'Refuse overwrite: ' + name);
requireFact(!fs.existsSync(path.resolve(root, snapshot, 'supplement-index.json')), 'Refuse existing supplement index');
for (const [name, bytes] of pending) {
  const dest = path.resolve(root, snapshot, name);
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.writeFileSync(dest, bytes, { flag: 'wx' });
}
for (const file of additions) requireFact(hash(path.join(snapshot, file.saved)) === file.sha256, 'Supplement read-back');
const supplement = { schema: 'recovery-evidence-supplement-v1', files: additions, source_compilation_repeated: false, oracle_execution_repeated: false, runtime_tested: false, whole_client_parity: false };
const supplementPath = path.resolve(root, snapshot, 'supplement-index.json');
fs.writeFileSync(supplementPath, JSON.stringify(supplement, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ status: 'SUPPLEMENT_SAVED_AND_HASH_CHECKED', ordinary: 155, new_ordinary: 16, adapted_excluding_ordinary: allEntries.length, new_adapted: newEntries.length, saved_supplements: additions.length }));
