const p = require('./proof.cjs');
const { inspect } = require('./class-inspect.cjs');
const carry = p.json(p.scope + '/evidence/carry.json');
const stage = p.json(p.scope + '/evidence/stage.json');
const strictPath = p.scope + '/evidence/stages/adapted-strict.json';
const preservationPath = p.scope + '/evidence/stages/preservation-strict.json';
const strict = p.json(strictPath), preservation = p.json(preservationPath), prune = p.json(stage.adaptation_report);
if (stage.adaptation_exit !== 0 || stage.strict_exit !== 0 || strict.selected !== 1 || strict.matched !== 1 || strict.mismatched !== 0 || strict.unresolved !== 0 || strict.original_missing !== 0 || strict.errors.length || !strict.selected_scope_matches || strict.policy !== 'resolved-class-structure-v1' || strict.target_classes_loaded_or_executed !== false) throw Error('strict acceptance gate');
if (stage.preservation_exit !== 1 || preservation.selected !== 1 || preservation.mismatched !== 1 || preservation.errors.length || preservation.unresolved || preservation.results[0].differences.length !== 4 || preservation.results[0].differences.some(x => !x.fact.endsWith('/Code/StackMapTable'))) throw Error('preservation oracle differs beyond four frames');
if (prune.original_code_or_frames_consulted !== false || prune.target_class_loading_or_execution !== false || prune.compute_frames_or_maxs !== false || prune.protected_inputs_unchanged !== true || prune.classes.length !== 1 || prune.classes[0].changed_frames !== 4 || prune.classes[0].pruned_slots !== 6 || !prune.classes[0].only_stackmap_attribute_bytes_and_lengths_changed) throw Error('pruner claims not supported');
const rawZip = p.zipRead(carry.selectedArchive.path), inputZip = p.zipRead(stage.sourceDerived.path), adaptedZip = p.zipRead(stage.adaptedArchive.path);
const input = inputZip.entries.get(carry.selected).bytes(), output = adaptedZip.entries.get(carry.selected).bytes();
if (!input.equals(rawZip.entries.get(carry.selected).bytes())) throw Error('no-op staging changed compiler bytes');
const before = inspect(input), after = inspect(output);
if (!before.constant_pool_bytes.equals(after.constant_pool_bytes)) throw Error('constant pool changed');
if (JSON.stringify(before.methods) !== JSON.stringify(after.methods)) throw Error('instructions/maxima/exception table changed');
if (!before.nonframe_projection.equals(after.nonframe_projection)) throw Error('non-frame byte projection changed');
if (before.major !== 52 || after.major !== 52 || before.owner + '.class' !== carry.selected || after.owner !== before.owner) throw Error('selected owner/version');
const sourceBytes = p.read(carry.source_path, 'selected-source-readback');
const raw = p.read('decompiled/render-complete/raw/' + carry.unit, 'selected-raw-source-readback');
if (!sourceBytes.equals(raw)) throw Error('source text changed');
const baseline = p.json('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const baselineSet = new Set(baseline.classes.map(x => x.entry));
const screening = p.json(p.scope + '/evidence/screening.json');
const selectedScreen = screening.units.find(x => x.unit === carry.unit);
if (baselineSet.has(carry.selected) || screening.excluded_historical_holders.includes(carry.selected) || selectedScreen.original_closure.length !== 1) throw Error('new complete closure deduplication failed');
const result = strict.results.find(x => x.entry === carry.selected);
if (result.status !== 'MATCH' || result.original_sha256 !== carry.original_class_sha256 || result.recompiled_sha256 !== p.sha(output)) throw Error('strict class hash binding');
function validateBinding(model) {
  if (model.source_sha256 !== p.sha(sourceBytes)) throw Error('source SHA mismatch');
  if (JSON.stringify([...model.entries].sort()) !== JSON.stringify([...carry.original_closure].sort())) throw Error('complete closure mismatch');
  if (model.output_sha256 !== p.sha(output)) throw Error('output SHA mismatch');
  if (model.original_sha256 !== carry.original_class_sha256) throw Error('original SHA mismatch');
  if (model.pipeline !== 'adapted' || model.ordinary_count !== 0) throw Error('transformed owner mislabeled ordinary');
}
const binding = { source_sha256: p.sha(sourceBytes), entries: [...adaptedZip.entries.keys()], output_sha256: p.sha(output), original_sha256: carry.original_class_sha256, pipeline: 'adapted', ordinary_count: 0 };
validateBinding(binding);
const controls = [];
for (const [name, invalid] of [
  ['missing-complete-output', { ...binding, entries: [] }],
  ['extra-unowned-output', { ...binding, entries: [...binding.entries, 'unowned/Extra.class'] }],
  ['wrong-source-snapshot-hash', { ...binding, source_sha256: '0'.repeat(64) }],
  ['wrong-selected-class-hash', { ...binding, output_sha256: '0'.repeat(64) }],
  ['wrong-original-class-hash', { ...binding, original_sha256: '0'.repeat(64) }],
  ['misleading-ordinary-classification', { ...binding, pipeline: 'ordinary', ordinary_count: 1 }],
]) {
  let error = null; try { validateBinding(invalid); } catch (e) { error = e.message; }
  if (!error) throw Error('binding rejection control unexpectedly accepted: ' + name);
  controls.push({ name, rejected: true, error, fixture_kind: 'metadata-only-binding-model-no-class-generation-or-target-execution' });
}
const archiveReadbacks = [];
for (const file of p.walk(p.scope).filter(x => x.endsWith('.zip'))) {
  const zip = p.zipRead(file);
  archiveReadbacks.push({ path: file, sha256: zip.sha256, entries: [...zip.entries].map(([entry, info]) => ({ entry, sha256: p.sha(info.bytes()), size: info.size })), checked_crc_size_and_sha256: true });
}
const full = p.zlib.gunzipSync(p.read(carry.full_report.path));
if (p.sha(full) !== carry.full_report.expanded_sha256 || full.length !== carry.full_report.expanded_size) throw Error('historical compressed full report');
const oldFull = JSON.parse(full);
const entireOldZip = p.zipRead(carry.classArchive.path), entireSourcesZip = p.zipRead(carry.sourceArchive.path);
if (entireOldZip.entries.size !== oldFull.results.length || entireOldZip.entries.size !== 35 || entireSourcesZip.entries.size !== 20) throw Error('historical full scope preservation incomplete');
for (const oldResult of oldFull.results) if (p.sha(entireOldZip.entries.get(oldResult.entry).bytes()) !== oldResult.recompiled_sha256) throw Error('historical full output/report hash drift');
const scratch = [];
const zipMaps = [
  [stage.build + '/source-derived/', inputZip, stage.sourceDerived.path],
  [stage.build + '/adapted/', adaptedZip, stage.adaptedArchive.path],
  [stage.build + '/verifier-classes/', p.zipRead(stage.verifierArchive.path), stage.verifierArchive.path],
];
for (const file of p.walk(stage.build)) {
  const bytes = p.read(file, 'ephemeral-build-file-preserved-durably');
  const mapping = zipMaps.find(([prefix]) => file.startsWith(prefix));
  if (mapping) {
    const entry = file.slice(mapping[0].length), exact = mapping[1].entries.get(entry);
    if (!exact || !bytes.equals(exact.bytes())) throw Error('unpreserved build byte stage ' + file);
    scratch.push({ ephemeral_path: file, sha256: p.sha(bytes), size: bytes.length, durable_archive: mapping[2], archive_entry: entry, exact_readback: true });
  } else {
    const durable = file.endsWith('/input.tsv') ? p.scope + '/evidence/stages/input.tsv' : file.endsWith('/prune-report.json') ? stage.adaptation_report : null;
    if (!durable || !bytes.equals(p.read(durable))) throw Error('unpreserved non-class build output ' + file);
    scratch.push({ ephemeral_path: file, sha256: p.sha(bytes), size: bytes.length, durable_file: durable, exact_readback: true });
  }
}
p.write(p.scope + '/evidence/preservation-readback.json', {
  schema: 'apollo-common-v8-independent-readback', checked_utc: p.now(),
  source_sha256: p.sha(sourceBytes), compiler_input_equals_source_equals_raw: true,
  complete_original_closure: carry.original_closure, complete_new_output: [...adaptedZip.entries.keys()],
  constant_pool_unchanged: true, exact_instructions_maxima_exception_tables_unchanged: true,
  all_non_frame_bytes_unchanged_except_enclosing_lengths: true,
  non_frame_projection_sha256: p.sha(before.nonframe_projection), constant_pool_sha256: p.sha(before.constant_pool_bytes),
  independent_method_observations: before.methods.map(x => ({ method: x.key, max_stack: x.maxStack, max_locals: x.maxLocals, instruction_bytes_sha256: p.sha(Buffer.from(x.instructions, 'hex')), exception_table_sha256: p.sha(Buffer.from(x.exception_table, 'hex')) })),
  before_frame_attributes: before.frameSpans.length, after_frame_attributes: after.frameSpans.length,
  four_stackmap_differences_only: preservation.results, no_op_methods_preserved: prune.classes[0].methods.filter(x => !x.changes.length).map(x => x.method),
  binding_rejection_controls: controls, archiveReadbacks,
  complete_historical_report_readback: { expanded_sha256: p.sha(full), selected: oldFull.selected, result_count: oldFull.results.length, original_only: oldFull.original_only.length, errors: oldFull.errors, limits: oldFull.limits },
  scratch_preservation: scratch,
});
const record = {
  schema: 'apollo-common-v8-accepted-entry-bindings', baseline: { head: 'f6236bd3d781cfab851946397d3eccfc41320677', ordinary: 251, adapted: 198, union: 449, excluded_historical_holders: 92 },
  ordinary_entries: [], adapted_entries: [carry.selected],
  counts: { new_ordinary: 0, new_adapted: 1, new_union: 1, new_complete_source_units: 1, wholly_ordinary_units: 0, wholly_adapted_units: 1, mixed_units: 0, partial_units: 0, individual_only_units: 0 },
  units: [{ unit: carry.unit, source: carry.source_path, source_sha256: p.sha(sourceBytes), compiler_input: p.scope + '/evidence/carry/compiler-input/' + carry.unit, compiler_input_sha256: p.sha(sourceBytes), original_closure: carry.original_closure, emitted_closure: [...adaptedZip.entries.keys()], complete: true, classification: 'wholly-adapted', no_nested_anonymous_or_synthetic_class_omitted: true, compiler_provenance: 'authentic-saved-v3-javac8-full-scope-exit0', compiler_exit: 0, current_compiler_invocations: 0 }],
  entries: [{ entry: carry.selected, pipeline: 'adapted', original_sha256: carry.original_class_sha256, compiler_sha256: p.sha(input), final_sha256: p.sha(output), ordinary: false, source: carry.source_path, source_sha256: p.sha(sourceBytes), compiler_archive: carry.selectedArchive.path, compiler_archive_sha256: carry.selectedArchive.sha256, input_stage_archive: stage.sourceDerived.path, input_stage_archive_sha256: stage.sourceDerived.sha256, final_archive: stage.adaptedArchive.path, final_archive_sha256: stage.adaptedArchive.sha256, transformation: { tool: 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java', tool_sha256: p.pin('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java').sha256, source_unchanged: true, report: stage.adaptation_report, report_sha256: p.pin(stage.adaptation_report).sha256, changed_frames: 4, pruned_slots: 6, instructions_or_frames_copied_from_original: false, constant_pool_insertion: false, no_op_methods_preserved: true }, strict_report: strictPath, strict_report_sha256: p.pin(strictPath).sha256, strict_result: result }],
  current_target_compiler_hypotheses: 0, current_target_compiler_invocations: 0, optional_registered_subset_invocations: 0,
  no_registered_manifest: true, manual_adapted_evidence: true,
};
p.write(p.scope + '/accepted-entries.json', record);
p.write(p.scope + '/source-dispositions.json', { units: screening.units, current_accepted_units: record.units, unselected_known_failures_replayed: false, cross_assignment_owners_selected: [], source_repairs: [], other_unaccepted_units_remain_unaccepted: true });
console.log(JSON.stringify({ counts: record.counts, accepted: record.entries.map(x => ({ entry: x.entry, original: x.original_sha256, compiler: x.compiler_sha256, final: x.final_sha256 })), rejection_controls: controls.length, retained_archives: archiveReadbacks.length, preserved_scratch_files: scratch.length }));
