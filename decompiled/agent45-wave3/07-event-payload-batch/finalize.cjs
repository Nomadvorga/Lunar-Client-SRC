'use strict';
const L = require('./lib.cjs');
const {fs, path, ROOT, TASK, JDK, abs, rel, sha, assert, write, json, load, pin, files} = L;
const selection = load(TASK + '/selection.json');
const compile = load(TASK + '/evidence/compile-result.json');
const strict = load(TASK + '/evidence/strict-result.json');
const negative = load(TASK + '/evidence/negative-controls.json');
const before = load(TASK + '/evidence/input-pins-before.json');
const after = before.files.map(f => pin(f.path));
const beforeMap = new Map(before.files.map(f => [f.path, f.sha256]));
const changes = after.filter(f => beforeMap.get(f.path) !== f.sha256);
const coordinationLog = 'decompiled/agent45-wave3/dispatch.json';
const protectedChanges = changes.filter(f => f.path !== coordinationLog);
assert(!protectedChanges.length, 'protected input changed after use: ' + protectedChanges.map(x => x.path).join(', '));
json(TASK + '/evidence/input-pins-after.json', {schema: 'post-use-protected-input-pins-v1', captured_utc: new Date().toISOString(),
  compared_to: pin(TASK + '/evidence/input-pins-before.json'), all_pinned_inputs_unchanged: changes.length === 0, protected_inputs_unchanged: true,
  unchanged_count: after.length - changes.length,
  changes: changes.map(f => ({before: before.files.find(b => b.path === f.path), after: f,
    role: 'shared coordination progress log; not a compiler, verifier, selection, admission, or reservation input',
    disposition: 'Recorded without editing the shared file. Recovery gates do not depend on progress-log contents.'})),
  files: after.sort((a, b) => a.path.localeCompare(b.path))});
const entries = selection.expected_entries.slice().sort();
assert(entries.length === 17 && new Set(entries).size === 17, 'registered selection changed');
let verifiedPinReferences = 0;
function verifyPins(value) {
  if (!value || typeof value !== 'object') return;
  if (typeof value.path === 'string' && typeof value.sha256 === 'string' && Number.isInteger(value.bytes)) {
    const actual = pin(value.path);
    assert(actual.sha256 === value.sha256 && actual.bytes === value.bytes, 'artifact pin differs: ' + value.path);
    verifiedPinReferences++;
  }
  for (const v of Object.values(value)) if (v && typeof v === 'object') verifyPins(v);
}
for (const value of [selection, compile, strict, negative]) verifyPins(value);
const commandPins = files(TASK + '/commands').filter(p => p.endsWith('.json')).map(p => {
  const command = load(p); verifyPins(command); return pin(p);
});
assert(commandPins.length === 10, 'expected ten actual Java tool receipts');
const metadata = load(TASK + '/evidence/original-metadata.json');
const originalRows = new Map(metadata.selected.map(r => [r.entry, r]));
const positiveReports = ['current', 'historical'].map(tag => {
  const report = load(TASK + '/evidence/' + tag + '-strict.json');
  assert(report.selected_scope_matches && report.selected === 17 && report.matched === 17 &&
    report.mismatched === 0 && report.unresolved === 0 && report.original_missing === 0 && report.errors.length === 0,
    'positive strict gate changed: ' + tag);
  assert(JSON.stringify(report.results.map(r => r.entry).sort()) === JSON.stringify(entries), 'strict entry set differs: ' + tag);
  return {tag, report, rows: new Map(report.results.map(r => [r.entry, r]))};
});
const emitted = files(TASK + '/build/classes').map(p => p.slice((TASK + '/build/classes/').length)).sort();
assert(JSON.stringify(emitted) === JSON.stringify(entries), 'emitted owner inventory differs');
const outputRows = entries.map(entry => {
  const original = pin(TASK + '/evidence/original-static/' + entry), recompiled = pin(TASK + '/build/classes/' + entry);
  assert(original.sha256 === originalRows.get(entry).sha256, 'original static bytes differ: ' + entry);
  for (const {tag, rows} of positiveReports) {
    const r = rows.get(entry);
    assert(r.status === 'MATCH' && r.original_sha256 === original.sha256 && r.recompiled_sha256 === recompiled.sha256,
      'strict class hash differs: ' + tag + ' ' + entry);
  }
  return {entry, original, recompiled, current: 'MATCH', historical: 'MATCH'};
});
const minorRoot = TASK + '/build/control-minor-version';
const minorEntry = negative.parser_rejection_probe.tampered_entry;
const minorRows = entries.map(entry => {
  const bytes = fs.readFileSync(abs(TASK + '/build/classes/' + entry));
  if (entry === minorEntry) { assert(bytes.readUInt16BE(4) === 0, 'unexpected positive minor version'); bytes.writeUInt16BE(1, 4); }
  const p = minorRoot + '/' + entry;
  if (fs.existsSync(abs(p))) assert(sha(fs.readFileSync(abs(p))) === sha(bytes), 'retained minor control changed');
  else write(p, bytes);
  return {entry, ...pin(p)};
});
const controlInputs = [];
for (const [probe, rows, tags] of [
  ['parser_rejection_probe', minorRows, ['negative-current', 'negative-historical']],
  ['structural_mismatch_probe', entries.map(entry => ({entry, ...pin(TASK + '/build/control-tampered/' + entry)})), ['negative-access-current', 'negative-access-historical']]
]) {
  const expectedStatus = probe === 'parser_rejection_probe' ? 'UNRESOLVED' : 'MISMATCH';
  for (const tag of tags) {
    const r = load(TASK + '/evidence/' + tag + '.json');
    assert(!r.selected_scope_matches && r.selected === 17 && r.matched === 16 && r.errors.length === 0, 'negative report changed: ' + tag);
    const actualRows = new Map(r.results.map(v => [v.entry, v]));
    assert(JSON.stringify([...actualRows.keys()].sort()) === JSON.stringify(entries), 'negative entry set differs');
    for (const row of rows) {
      const actual = actualRows.get(row.entry);
      assert(actual.recompiled_sha256 === row.sha256, 'negative class bytes differ: ' + tag + ' ' + row.entry);
      assert(actual.status === (row.entry === negative[probe].tampered_entry ? expectedStatus : 'MATCH'), 'negative status differs');
    }
  }
  controlInputs.push({probe, retained_rows: rows,
    provenance: probe === 'parser_rejection_probe'
      ? 'Reconstructed after the original control directory was reused; every retained byte hash equals both actual verifier reports.'
      : 'Retained from the actual access-flag control runs; every class hash equals both verifier reports.',
    verifier_reports: tags.map(tag => pin(TASK + '/evidence/' + tag + '.json'))});
}
json(TASK + '/evidence/negative-control-inputs.json', {schema: 'retained-negative-control-inputs-v1', selected_class_set_unmodified: true, controls: controlInputs});
json(TASK + '/evidence/artifact-integrity.json', {schema: 'recovery-artifact-crosscheck-v1', captured_utc: new Date().toISOString(),
  verified_pin_references: verifiedPinReferences, actual_tool_receipts: commandPins,
  source_units: selection.source_units.map(x => ({owner: x.owner, source: pin(x.compiler_input.path), expected_entries: x.expected_entries})),
  outputs: outputRows, complete_emitted_inventory: true, negative_control_inputs: pin(TASK + '/evidence/negative-control-inputs.json'),
  protected_inputs_unchanged: true, changed_coordination_logs: changes.map(f => f.path)});
const vineflower = pin('decompiled/tools/vineflower/vineflower-1.12.0.jar');
assert(vineflower.sha256 === '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d' && vineflower.bytes === 1633863, 'unused local Vineflower pin differs');
const finalPins = {
  original_jar: pin('lunar-original.jar'),
  current_verifier: pin(selection.current_verifier.path),
  historical_verifier: pin(selection.historical_verifier.path),
  reservation_snapshot: pin('decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'),
  vineflower_pinned_unused: vineflower,
  input_pins_before: pin(TASK + '/evidence/input-pins-before.json'),
  input_pins_after: pin(TASK + '/evidence/input-pins-after.json')
};
const sourceRows = selection.source_units.map(x => ({owner: x.owner, source: x.compiler_input.path, source_sha256: x.compiler_input.sha256,
  raw_source: x.raw.path, raw_sha256: x.raw.sha256, readable_source: x.readable.path, readable_sha256: x.readable.sha256,
  byte_identical_raw_readable: x.raw.sha256 === x.readable.sha256, compiler_input_sha256: x.compiler_input.sha256,
  expected_entries: x.expected_entries, complete_original_owner: x.complete_original_owner, classification: 'ordinary'}));
const result = {
  schema: 'agent45-wave3-07-event-payload-batch-result-v1',
  status: 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION',
  task: '07-event-payload-batch',
  scope: 'Apollo evnt/v1 top-level OrBuilder interfaces from existing CFR raw/readable sources',
  generated_utc: new Date().toISOString(),
  admission_baseline: {head: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json', ordinary: 336, adapted: 346, union: 682},
  additions: {ordinary: 17, adapted: 0, distinct_classes: 17, complete_source_units: 17, complete_original_owner_closures: 17, partial_source_units: 0, dependencies_counted: 0},
  selected_entries: entries,
  source_units: sourceRows,
  closure: {all_singleton: true, original_entry_count: 17, emitted_entry_count: 17, nested_entries: 0, missing_entries: [], extra_emitted_entries: [], reverse_owner_metadata_references: []},
  overlap: {exact_admission_and_proposal_identities: 0, reserved_owner_roots: 0, prior_event_manifest_identities: 0, selected_entries: [], selected_owners: [], exclusion_evidence: pin(TASK + '/evidence/exclusions.json')},
  original_jar: finalPins.original_jar,
  compiler: {executable: 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe', executable_sha256: pin(JDK + '/bin/javac.exe').sha256, release: '8', flags: ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8'], result: pin(TASK + '/evidence/compile-result.json'), exit_code: compile.compile_exit, emitted_entries: 17},
  strict_verification: {policy: 'resolved-class-structure-v1', current: strict.current, historical: strict.historical, positive_gate: 'PASS', target_classes_loaded_or_executed: false},
  negative_controls: negative,
  negative_control_inputs: pin(TASK + '/evidence/negative-control-inputs.json'),
  artifact_integrity: pin(TASK + '/evidence/artifact-integrity.json'),
  coordination_log_changes: changes.map(f => ({path: f.path, before_sha256: beforeMap.get(f.path), after_sha256: f.sha256})),
  static_evidence: {original_javap_receipt: pin(TASK + '/commands/003-original-javap.json'), original_metadata: pin(TASK + '/evidence/original-metadata.json'), original_class_entries: pin(TASK + '/evidence/original-class-entries.txt'), supplier_slice: pin(TASK + '/evidence/dependencies/original-suppliers-without-selected.zip')},
  protected_inputs: finalPins,
  artifacts: {report: TASK + '/REPORT.md', selection: pin(TASK + '/selection.json'), commands_directory: TASK + '/commands', source_directory: TASK + '/sources', classes_directory: TASK + '/build/classes', evidence_directory: TASK + '/evidence'},
  qualifications: [
    'Structural MATCH under the unchanged current and historical resolved-class-structure-v1 verifiers; not source-text identity, runtime equivalence, JVM verification, dependency-resolution proof, or whole-client readiness.',
    'All seventeen selected owners are top-level interfaces with exactly one original class entry and no nested, NestHost, NestMembers, EnclosingMethod, or InnerClasses owner references.',
    'The source is existing CFR raw/readable material; raw and readable bytes are identical for every selected unit. No Vineflower output or source repair was used.',
    'The supplier ZIP is task-owned and excludes all seventeen selected entries. The selected compilation emitted exactly the registered singleton closure.',
    'No client, target, recovered class, native implementation, or runtime behavior was loaded or executed. The original JAR was read statically only.',
    'This task does not modify coordinator admissions; the 17 ordinary identities remain pending coordinator review.'
  ],
  work_boundaries: {network: false, downloads: false, git: false, delegation: false, shared_tool_edits: false, target_execution: false, native_execution: false, frame_patching: false}
};
json(TASK + '/result.json', result);
const lines = [
  '# Event payload batch 07 — recovery report', '',
  '## Outcome', '',
  '**Locally qualified:** 17 new ordinary Apollo event-support interfaces, each with a complete singleton original owner closure. Coordinator admission is intentionally not performed by this task.', '',
  '| Gate | Result |', '|---|---|',
  '| Admission baseline | admissions-020: 336 ordinary, 346 adapted, 682 union |',
  '| Exact overlap | 0 selected identities; 0 selected owner roots |',
  '| Original-JAR closure | 17/17 singleton owners; 0 nested entries |',
  '| JDK 17 compilation | exit 0; Java 8 target; exactly 17 emitted classes |',
  '| Current strict verifier | 17 selected, 17 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |',
  '| Historical strict verifier | 17 selected, 17 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |',
  '| Negative controls | parser rejection and direct structural mismatch both fail closed under both verifiers |', '',
  '## Selected entries', '',
  ...entries.map(e => '- `' + e + '`'), '',
  '## Evidence and reproducibility', '',
  '- Frozen selection and exclusions: [`selection.json`](selection.json), [`evidence/exclusions.json`](evidence/exclusions.json).',
  '- Existing raw CFR sources copied without edits under `sources/cfr/`; raw/readable SHA-256 values are recorded per unit.',
  '- Original static metadata and descriptors: [`evidence/original-metadata.json`](evidence/original-metadata.json) and [`commands/003-original-javap.json`](commands/003-original-javap.json).',
  '- Compiler receipt and result: [`commands/004-javac-selected.json`](commands/004-javac-selected.json), [`evidence/compile-result.json`](evidence/compile-result.json).',
  '- Positive strict reports: [`evidence/current-strict.json`](evidence/current-strict.json) and [`evidence/historical-strict.json`](evidence/historical-strict.json); summary [`evidence/strict-result.json`](evidence/strict-result.json).',
  '- Negative controls: [`evidence/negative-controls.json`](evidence/negative-controls.json); both input class sets are retained and cross-checked against the actual reports in [`evidence/negative-control-inputs.json`](evidence/negative-control-inputs.json).',
  '- Source, original, emitted and negative-control file hashes checked against the receipts and strict reports: [`evidence/artifact-integrity.json`](evidence/artifact-integrity.json).',
  '- Protected-input recheck: [`evidence/input-pins-before.json`](evidence/input-pins-before.json) and [`evidence/input-pins-after.json`](evidence/input-pins-after.json).',
  '- Complete task-owned file inventory: [`inventory.json`](inventory.json).', '',
  '## Execution notes', '',
  'The task controller initially needed a source-path field correction and a directory-output receipt correction. Both were fixed before the successful recorded compilation. The first negative probe was rejected as UNRESOLVED for an unsupported minor classfile version; a separate access-flag mutation then produced the intended direct MISMATCH. A preliminary access-flag offset assertion was corrected to walk the constant pool before the recorded direct-control runs. Compiler and verifier diagnostics are preserved in the actual command logs.', '',
  ...(changes.length ? ['The shared dispatch progress log changed during this task. Its before/after hashes are retained; all ' + (after.length - changes.length) + ' other pinned inputs are unchanged, including the original JAR, admission/reservation manifests, raw/readable sources and compiler/verifier files. The progress log is not used by the recovery gates.', ''] : []),
  '## Limits', '',
  ...result.qualifications.map(x => '- ' + x), '',
  'No existing admissions, sealed trees, coordinator ledgers, shared tools, or other task directories were modified.'
];
write(TASK + '/REPORT.md', lines.join('\n') + '\n');
// Inventory deliberately excludes itself to avoid a self-hash recursion. Every other task-owned file is listed with bytes and SHA-256.
const all = files(TASK).filter(p => rel(abs(p)) !== TASK + '/inventory.json');
const rows = all.map(p => pin(p));
function directories(p) {
  return [p, ...fs.readdirSync(abs(p), {withFileTypes: true}).filter(e => e.isDirectory()).flatMap(e => directories(p + '/' + e.name))];
}
json(TASK + '/inventory.json', {schema: 'complete-task-owned-inventory-v1', generated_utc: new Date().toISOString(), root: TASK,
  self_excluded: true, self: {path: TASK + '/inventory.json', hash_omitted_reason: 'Avoid recursive self-hashing; every other task-owned file is hashed.'},
  file_count_including_inventory: rows.length + 1, file_count_excluding_inventory: rows.length,
  byte_count_excluding_inventory: rows.reduce((n, x) => n + x.bytes, 0), directories: directories(TASK).sort(), files: rows});
console.log(JSON.stringify({status: result.status, report: pin(TASK + '/REPORT.md'), result: pin(TASK + '/result.json'), inventory: pin(TASK + '/inventory.json'), files: rows.length + 1, protected_inputs_unchanged: true, changed_coordination_logs: changes.map(f => f.path)}));
