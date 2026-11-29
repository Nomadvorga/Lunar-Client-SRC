const fs = require('node:fs');
const assert = (ok, message) => { if (!ok) throw Error(message); };
const read = p => JSON.parse(fs.readFileSync(p));
const root = 'decompiled/roundtrip-candidates/cycle-index-v7/';
const work = 'fabric-mod/build/deobfuscation/roundtrip-seventh-cycle-20261129-import-01/';
const output = work + 'coordinator-reviewed-entries.json';
assert(!fs.existsSync(output), 'Refuse to replace a completed review');
const independent = read(work + 'independent-class-review.json');
const result = read(root + 'RESULT.json'), inventory = read(root + 'inventory.json');
const sources = read(root + 'cumulative-source-version-index.json').summary;
const operations = read(root + 'operation-class-bindings.json').summary;
const controls = read(root + 'metadata-rejection-controls.json');
const schema = read(work + 'main-index-schema.json');
const classRow = inventory.files.find(row => row.path === root + 'class-index.json');
assert(classRow && classRow.sha256 === independent.class_index.sha256, 'Independent class review and verified inventory disagree');
assert(independent.status === 'SAVED_IDENTITY_SETS_CHECKED' && independent.baseline_identities_preserved === 330, 'Independent identity check incomplete');
assert(result.status === 'PASS' && controls.positive_authentic_saved_metadata === 'PASS' && controls.new_controls === 26 && controls.rejected === 26, 'Saved contract or recorded rejection controls failed');
assert(independent.ordinary_entries.length === result.class_summary.cumulative_ordinary && independent.adapted_entries.length === result.class_summary.cumulative_adapted, 'Reviewed and saved totals disagree');
assert(inventory.files.length === 132 && result.protected_inputs.files === 12574 && result.protected_inputs.changed === 0 && result.protected_inputs.missing === 0, 'Protected inventory changed');
assert(operations.native_audited_links === 289 && operations.byte_identical_links === 130 && operations.unavailable_new_operation_audits === 0, 'Incomplete transformation provenance');
const review = {
  schema:'seventh-cycle-coordinator-reviewed-entries-v1',
  saved_evidence_review_complete:true,
  class_index:independent.class_index,
  terminal_inventory:{path:root+'inventory.json',sha256:'c8d83f117389baa91955c03dc92ce71b6828c3ff63b7d5da8811feb7e15c3960',artifact_rows:132},
  ordinary_entries:independent.ordinary_entries,
  adapted_entries:independent.adapted_entries,
  independently_rehashed_index_artifacts_and_after_only_pin:133,
  independently_rehashed_protected_inputs:12563,
  protected_pair_observations:12574,
  consistent_resolved_path_alias_observations:11,
  protected_declared_observation_bytes:2231679482,
  after_only_python_pin:'Current bytes verified through the artifact suite; no before-execution guarantee is asserted.',
  metadata_rejection_controls_recorded:26,
  historical_controls_reexecuted:0,
  original_workstreams:15,
  baseline_native_records_preserved_exactly:330,
  source_byte_versions:sources.selected_source_byte_versions,
  lexical_source_units:sources.lexical_source_units,
  complete_source_byte_versions:sources.complete_source_byte_versions,
  historical_individual_only_versions:2,
  new_individual_only_versions:1,
  total_individual_only_versions:sources.individual_only_source_versions,
  new_transformation_class_links:operations.native_audited_links,
  new_byte_identical_transformation_class_links:operations.byte_identical_links,
  baseline_transformation_links_carried_separately:215,
  baseline_native_audits:214,
  baseline_explicit_byte_identical_carry_without_invented_audit:1,
  core_reviewed:[
    'Native proposals, original/pipeline/source/strict-result joins, complete nested closures, coordinator qualification and unchanged 330-record carry.',
    'Saved commands, numeric compiler exits, complete emitted inventories and safe archives, source/compiler bridges, full strict and lossless-gzip report bindings.',
    'Ordered transformation graph, exact endpoints and native per-class audits including no-ops; accepted paths begin at successful compiler scopes and exclude failed transformations.',
    'Metadata contract, all 26 recorded mutation controls, rejected partial-output gating, source/namespace bridges, timing qualifications and terminal sealing guards.'
  ],
  main_review_development_history:[
    {stage:'schema-preflight',outcome:'Initial string-path uniqueness assumption failed before any hash suite. Consistent same-byte aliases were then classified without editing the sealed receipt.'},
    {stage:'independent-class-review',outcome:'Initial source-field assumption failed before writing its receipt. Ninety-seven exact baseline records use compiler_source_bindings instead; the corrected review validates those digests and preserves all 330 baseline records byte-for-byte in JSON form.'}
  ],
  qualifications:[
    '12574 protected observations normalize to 12563 Windows file paths: one case alias and ten repeated slash aliases have identical expected hashes and bytes. Observation counts do not mean unique physical files.',
    'API carried compiler evidence and three new mixed source units remain explicit. All 30 saved compiler scopes retain complete outputs, including eight nonzero scopes and six zero-output scopes.',
    'The two accepted network blocklist identities remain individual-only in a failed three-class enclosing closure; mixed/nested ordinary identities do not promote whole units.',
    'Two resource selected source versions differ from actual namespace compiler inputs and retain native identifier-change bridges, rather than asserted byte equality. Failed image-transform output remains retained and never oracle-gated.',
    'First-40 fact display caps, all selected failures, four unavailable historical configuration plain audits, actual late/current-only pins and symbolic dependency-search limits remain unchanged.',
    'The immutable seventh source bundle freezes preceding 330 identities, not the cumulative 449. WebOSR remains a separate archive with 35 of 37 matches and two unresolved classes.',
    'Current byte checks and saved metadata establish no source-text identity, JVM verification, runtime dependency closure, full-client behavior, native or pixel parity.'
  ],
  compiler_or_oracle_replayed:false,
  target_classes_loaded_or_executed:false,
  whole_client_parity_proven:false
};
fs.writeFileSync(output, JSON.stringify(review,null,2)+'\n', {flag:'wx'});
const saved=read(output);
assert(saved.saved_evidence_review_complete && saved.ordinary_entries.length===251 && saved.adapted_entries.length===198 && saved.independently_rehashed_protected_inputs===12563, 'Final review readback differs');
console.log(JSON.stringify({status:'SEVENTH_COORDINATOR_REVIEW_COMPLETE',ordinary:saved.ordinary_entries.length,adapted:saved.adapted_entries.length,union:saved.ordinary_entries.length+saved.adapted_entries.length,review:output,source_versions:saved.source_byte_versions,complete_versions:saved.complete_source_byte_versions,partial_versions:saved.total_individual_only_versions}));
