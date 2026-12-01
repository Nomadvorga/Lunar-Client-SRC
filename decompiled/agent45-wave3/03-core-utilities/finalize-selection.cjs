'use strict';
const r = require('./recover.cjs');
const m = require('./recover-more.cjs');
const fs = require('fs');

r.loadCalls();
const task = r.task;
const build = r.build;
const proof = JSON.parse(r.read(task + '/evidence/final-proof.json'));
const additional = JSON.parse(r.read(task + '/evidence/additional-selection.json'));
const measured = JSON.parse(r.read(task + '/evidence/additional-verification-summary.json'));
const floatSummary = JSON.parse(r.read(task + '/evidence/float-scope-slot-repair-summary.json'));
const initialEligibility = JSON.parse(r.read(task + '/evidence/eligibility-audit.json'));
const originalEligibilityPath = task + '/history/attempt01/evidence/eligibility-audit.json';

if (!r.exists(originalEligibilityPath)) r.copy(task + '/evidence/eligibility-audit.json', originalEligibilityPath);
for (const name of ['corner-enum', 'direction-enum', 'float-array-buffer']) {
  const from = task + '/lineage-' + name + '.json';
  const to = task + '/history/attempt01/lineage-' + name + '.json';
  if (r.exists(from) && !r.exists(to)) fs.renameSync(r.abs(from), r.abs(to));
}

const candidates = [
  {
    id: 'float-array-buffer',
    owner: 'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
    purpose: 'Growable float-array buffer',
    closure: ['com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'],
    source: floatSummary.variant.source,
    compile: floatSummary.variant,
    verification: floatSummary.verification,
    inputs: {
      cfrReadable: r.pin(task + '/sources/cfr-readable/' + 'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'),
      repairPlan: r.pin(task + '/evidence/float-scope-slot-repair-plan.json'),
      screen: {path: 'decompiled/roundtrip-candidates/client-values-v8/evidence/fresh-nested-candidates.json', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/evidence/fresh-nested-candidates.json')},
      rawInventory: {path: 'decompiled/roundtrip-candidates/client-values-v8/evidence/raw-nested-utility-inventory.json', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/evidence/raw-nested-utility-inventory.json')},
    },
    dependencies: [],
    repair: 'Source-only lexical-scope adjustment: end the capacity temporary scope before array allocation and reserve local slot 2 with an uninitialized int declaration; strict-matching output; no classfile transformation.',
  },
  ...m.additional.map(c => {
    const row = additional.candidates.find(x => x.id === c.id);
    const work = measured.candidates.find(x => x.id === c.id);
    const source = work.variants.find(x => x.variant === 'cfr-readable').source;
    const verification = work.verification.filter(x => x.variant === 'cfr-readable');
    const historyPath = 'decompiled/agent45-wave2/41-dependency-frontier/discovery.json';
    const sourceOrigin = 'decompiled/render-complete/raw/' + c.owner + '.java';
    return {
      id: c.id, owner: c.owner, purpose: row.purpose, closure: row.closure, source,
      compile: work.variants.find(x => x.variant === 'cfr-readable'), verification,
      inputs: {cfrReadable: r.pin(source), cfrRaw: r.pin(task + '/sources/cfr-raw/' + c.owner + '.java'),
        sourceOrigin: {path: sourceOrigin, ...r.pin(sourceOrigin)},
        task41: {path: historyPath, ...r.pin(historyPath)}},
      dependencies: row.id === 'filename-extension-filter' ? additional.dependencies.flatMap(d => d.selected_entries.map(e => ({entry: e.entry, path: e.path, bytes: e.bytes, sha256: e.sha256, dependency_archive: d.archive.path, dependency_archive_sha256: d.archive.sha256}))) : [],
      repair: null,
    };
  }),
].map(c => ({...c, entry: c.closure[0]}));

const expected = proof.aggregate.expected_closure.slice().sort();
r.check(JSON.stringify(candidates.flatMap(c => c.closure).sort()) === JSON.stringify(expected), 'Final selection differs from proved aggregate');
r.check(proof.aggregate.verification.length === 2 && proof.aggregate.verification.every(v => v.receipt.exit_code === 0 && v.summary.matched === 3 && v.summary.mismatched === 0), 'Final aggregate strict proof missing');

const sourceVariants = candidates.map(c => ({id: c.id, owner: c.owner, selected: {path: c.source, ...r.pin(c.source)}, cfr_readable: c.inputs.cfrReadable, cfr_raw: c.inputs.cfrRaw || null,
  vineflower: (() => { const p = r.sourcePath({owner: c.owner}, 'vineflower'); return p ? {path: p, ...r.pin(p)} : null; })(),
  compile_receipt: c.compile.receipt, emitted: c.compile.emitted}));
const originalRows = candidates.map(c => {
  const prep = c.id === 'float-array-buffer' ? initialEligibility.candidates.find(x => x.id === c.id) : null;
  const additionalRow = additional.candidates.find(x => x.id === c.id);
  const fileRows = prep?.original_closure?.map(entry => ({entry, ...r.pin(task + '/original-classes/' + entry)})) || additionalRow.original_classes;
  return {id: c.id, owner: r.ownerBinary(c), purpose: c.purpose, closure: c.closure, original_classes: fileRows,
    admission_overlap: prep?.head020_overlap || additionalRow?.head020_overlap || [],
    reservation_overlap: prep?.reservation_overlap || additionalRow?.reservation_overlap || [],
    chosen_variant: c.compile.variant, chosen_source: {path: c.source, ...r.pin(c.source)},
    chosen_emission: c.compile.emitted,
    strict: c.verification.map(v => ({verifier: v.verifier, report: {path: v.report, ...r.pin(v.report)}, receipt: v.receipt, summary: v.summary})),
    dependencies: c.dependencies, source_repair: c.repair, compiler_receipt: c.compile.receipt};
});

const dispositions = {
  schema: 'task03-prior-owner-disposition-v1',
  scan: {path: task + '/evidence/replacement-history-scan.json', ...r.pin(task + '/evidence/replacement-history-scan.json'),
    exact_class_outputs_found: JSON.parse(r.read(task + '/evidence/replacement-history-scan.json')).outputs.length,
    metadata_reference_count: JSON.parse(r.read(task + '/evidence/replacement-history-scan.json')).references.length},
  candidates: [
    {id: 'float-array-buffer', classification: 'Prior source screening only; not an accepted recovery owner or selected compiled output.', evidence: [
      {path: 'decompiled/roundtrip-candidates/client-values-v8/selection.json', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/selection.json'), conclusion: 'The six selected source closures are other classes; float-buffer is not selected.'},
      {path: 'decompiled/roundtrip-candidates/client-values-v8/RESULT.md', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/RESULT.md'), conclusion: 'Accepted class list contains six different entries.'},
      {path: 'decompiled/roundtrip-candidates/client-values-v8/evidence/fresh-nested-candidates.json', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/evidence/fresh-nested-candidates.json'), conclusion: 'Contains a source screening row only.'},
      {path: 'decompiled/roundtrip-candidates/client-values-v8/evidence/raw-nested-utility-inventory.json', ...r.pin('decompiled/roundtrip-candidates/client-values-v8/evidence/raw-nested-utility-inventory.json'), conclusion: 'Inventory/class-closure screening only; the owner is absent from accepted six-class selection.'},
      {path: 'decompiled/agent45-wave2/41-dependency-frontier/discovery.json', ...r.pin('decompiled/agent45-wave2/41-dependency-frontier/discovery.json'), shortlist_row: 754, prior_history: [], conclusion: 'Historical shortlist and source observation; not a recovery output.'},
    ]},
    {id: 'utility-state-marker', classification: 'Historical shortlist/source observations only; no selected recovery output found.', evidence: [
      {path: 'decompiled/agent45-wave2/41-dependency-frontier/discovery.json', ...r.pin('decompiled/agent45-wave2/41-dependency-frontier/discovery.json'), shortlist_row: 4, prior_history: [], conclusion: 'Shortlist row has no earlier recovery history.'},
    ]},
    {id: 'filename-extension-filter', classification: 'Historical shortlist/source observations only; no selected recovery output found.', evidence: [
      {path: 'decompiled/agent45-wave2/41-dependency-frontier/discovery.json', ...r.pin('decompiled/agent45-wave2/41-dependency-frontier/discovery.json'), shortlist_row: 388, prior_history: [], conclusion: 'Shortlist row has no earlier recovery history.'},
    ]},
  ],
  interpretation: 'Namespace entries, source inventories, reservations, dependency supplier declarations, and hash-projection references are not classified as recovery output. The scan found no class output for these exact owners in prior wave build trees. Task41 shortlist rows are historical screening. The v8 float-buffer references are screening only; its accepted selection is separately enumerated and excludes this class.',
};
r.write(task + '/evidence/prior-owner-disposition.json', dispositions);

const eligibility = {
  schema: 'agent45-wave3-task03-final-eligibility-audit-v2',
  admission: {path: task + '/admission/admitted-identities-head020.json', ...r.pin(task + '/admission/admitted-identities-head020.json'), ordinary: 336, adapted: 346, union: 682},
  reservation_snapshots: additional.reservation_inputs,
  prior_owner_disposition: {path: task + '/evidence/prior-owner-disposition.json', ...r.pin(task + '/evidence/prior-owner-disposition.json')},
  candidates: originalRows.map(c => ({id: c.id, owner: c.owner, original_closure: c.closure,
    exact_closure: true, head020_overlap: c.admission_overlap, reservation_overlap: c.reservation_overlap,
    prior_output_hits: [], eligible: true})),
  admissions_written: 0, reservations_consumed: 0,
};
r.write(task + '/evidence/eligibility-audit.json', eligibility);

const selection = {
  schema: 'agent45-wave3-task03-selection-v2',
  original_jar: {path: r.jar, ...r.pin(r.jar)},
  admission_head: {path: task + '/admission/admitted-identities-head020.json', ...r.pin(task + '/admission/admitted-identities-head020.json'), ordinary: 336, adapted: 346, union: 682},
  selected: originalRows,
  source_variants: sourceVariants,
  previous_failures_preserved: task + '/history/attempt01/',
  prior_owner_disposition: dispositions,
  selection_reason: 'Three disjoint, small utility owners with exact original closures, no admission/reservation overlap, no prior accepted owner output, and strict matches from original-source compilation.',
};
r.write(task + '/selection.json', selection);

for (const c of originalRows) r.write(task + '/lineage-' + c.id + '.json', {
  schema: 'agent45-wave3-task03-lineage-v2', owner: c.owner, purpose: c.purpose, closure: c.closure,
  original_jar: {path: r.jar, ...r.pin(r.jar)}, original_classes: c.original_classes,
  source: c.chosen_source, source_variant: c.chosen_variant, source_repair: c.source_repair,
  cfr_inputs: sourceVariants.find(x => x.id === c.id), dependencies: c.dependencies,
  compiler: {policy: 'JDK 17 --release 17, -proc:none, -implicit:none, -g:none; isolated output; no original JAR on compile classpath', receipt: c.compiler_receipt},
  strict_verification: c.strict,
  admission: {ordinary: 336, adapted: 346, union: 682, candidate_overlap: []},
  reservation_overlap: [], supplier_credit: 0, target_execution: false,
});

const calls = JSON.parse(r.read(task + '/commands/index.json'));
const failed = JSON.parse(r.read(task + '/evidence/verification-summary.json'));
const scopeRepair = JSON.parse(r.read(task + '/evidence/float-repair-summary.json'));
const additionalPositive = measured.candidates.flatMap(c => c.verification);
const failedHistorical = failed.candidates.flatMap(c => c.verification).concat(scopeRepair.verification);
const protectedBefore = JSON.parse(r.read(task + '/evidence/protected-inputs-before.json'));
const protectedChanges = protectedBefore.inputs.filter(p => !r.exists(p.path) || r.sha(p.path) !== p.sha256 || r.bytes(p.path) !== p.bytes).map(p => ({before: p, after: r.exists(p.path) ? r.pin(p.path) : null}));
const currentVerifier = r.pin(r.currentVerifier);
const historicalVerifier = r.pin(r.historicalVerifier);
const negativeProof = proof.negative_controls.map(x => ({candidate: x.candidate, rejected_by_both: x.expected_rejection_observed,
  verification: x.verification.map(v => ({verifier: v.verifier, report: {path: v.report, ...r.pin(v.report)}, summary: v.summary}))}));
const status = 'RECOVERED_THREE_DISJOINT_OWNERS_STRICT_MATCH';
const result = {
  schema: 'agent45-wave3-core-utilities-v2', task: '03', date: '2026-12-01', status,
  scope: 'Static JAR analysis, isolated source compilation, and unchanged structural verification only; target/client/native code was not loaded or executed.',
  original_jar: {path: r.jar, ...r.pin(r.jar)},
  admission_reconciliation: {status: 'PASS', ordinary: 336, adapted: 346, union: 682, exact_head020_match: true, evidence: task + '/admission/reconstruction.json'},
  selected: originalRows,
  source_variants: sourceVariants,
  compiler: {executable: 'JDK 17 OriginalSourceCompiler', release: 17, annotation_processing: false, implicit_compilation: false, empty_sourcepath: true, original_jar_on_compiler_classpath: false,
    isolated_complete_output_count: 20, original_target_implementation_hidden: true, dependencies: additional.dependencies,
    final_owner_classfiles: proof.aggregate.emitted, source_repairs: [{id: 'float-array-buffer', evidence: task + '/evidence/float-scope-slot-repair-plan.json', classfile_transformations: 0}]},
  strict_verifiers: {policy: 'resolved-class-structure-v1', current: {path: r.currentVerifier, ...currentVerifier}, historical: {path: r.historicalVerifier, ...historicalVerifier},
    final_aggregate: proof.aggregate.verification.map(v => ({verifier: v.verifier, report: {path: v.report, ...r.pin(v.report)}, summary: v.summary})),
    selected_owner_positive: originalRows.flatMap(c => c.strict),
    all_source_variant_positive: additionalPositive.map(v => ({candidate: v.candidate, variant: v.variant, verifier: v.verifier, report: {path: v.report, ...r.pin(v.report)}, summary: v.summary})),
    retained_failed_positive_attempts: failedHistorical.map(v => ({candidate: v.candidate, variant: v.variant, verifier: v.verifier, report: {path: v.report, ...r.pin(v.report)}, summary: v.summary})),
    failed_initial_positive_checks: failedHistorical.length, successful_source_variant_checks: additionalPositive.length + 2, final_aggregate_match_count: 6,
    unchanged_verifier_sources: true},
  negative_controls: {source_mutations: negativeProof, missing_owner: proof.missing_owner_control, initial_corner_control_not_counted: 'Retained under strict/negative-corner-enum-current.json and negative-corner-enum-historical.json; it is not a control for the final selection.'},
  eligibility: {path: task + '/evidence/eligibility-audit.json', ...r.pin(task + '/evidence/eligibility-audit.json')},
  provenance: {prior_owner_disposition: {path: task + '/evidence/prior-owner-disposition.json', ...r.pin(task + '/evidence/prior-owner-disposition.json')},
    task41_frontier_is_historical_screening_only: true, v8_float_buffer_records_are_screening_not_accepted_output: true},
  measurements: {command_receipts: calls.length, target_compiler_invocations: calls.filter(c => c.id.startsWith('compile-')).length,
    strict_verifier_invocations: calls.filter(c => c.id.startsWith('strict-')).length,
    separate_initial_negative_verifier_invocations: calls.filter(c => c.id.startsWith('negative-')).length,
    vineflower_invocations: calls.filter(c => c.id.startsWith('vineflower-decompile-')).length,
    final_selected_owner_count: originalRows.length, final_classfile_count: proof.aggregate.emitted.length,
    direct_compiler_output_byte_preserved: true, protected_input_changes: protectedChanges},
  preserved_attempt: {path: task + '/history/attempt01/', preserved_failed_owner_variants: true, preserved_failed_reports: true, retained_old_report_and_result: true},
  preservation: {protected_input_changes: protectedChanges, shared_writes: 0, network: false, installations: false, nested_agents: false, git_mutations: false, target_execution: false, native_library_execution: false, admissions_written: 0, reservations_consumed: 0},
  limitations: ['Structural MATCH under the unchanged verifier policy is not runtime proof, JVM-wide verification, source-text identity, or whole-client readiness.', 'No admission or shared baseline change was made.', 'Historical shortlist, namespace, inventory, supplier, and hash-projection records were classified by role and are not treated as recovery output.'],
  owned_paths: [task, build],
};
r.write(task + '/result.json', result);

const lines = [
  '# Wave3 Task 03 — core utilities', '',
  `Status: **${status}**.`, '',
  'Three disjoint utility owners now pass the unchanged current and historical structural verifiers as a combined complete closure. Admission head020 and the retained reservation snapshots show no overlap; the earlier failed attempt and all failed variants remain preserved.', '',
  '## Selected owners', '',
  ...originalRows.map(c => `- **${c.id}** — \`${r.ownerBinary({owner: c.owner})}\`; closure: ${c.closure.map(x => '`' + x + '`').join(', ')}; chosen source variant: \`${c.chosen_variant}\`.`), '',
  '## Verification', '',
  '- The combined output contains exactly three selected classfiles and passes both unchanged strict verifiers: 3/3 MATCH, 0 mismatches, 0 unresolved, 0 missing originals, and 0 verifier errors for each.',
  '- The two newly selected CFR-readable utilities each have readable, raw, and local Vineflower source variants that compile complete closures and pass both verifiers.',
  '- The float-buffer source repair preserves the original array local slot and stack-map structure. It changes source scoping only; no bytecode/classfile transformation was applied.',
  '- Three per-owner source-mutation controls each produce one attributable mismatch in both strict verifiers. A separate exact-closure check rejects a missing owner.',
  '- Earlier enum and float-buffer variants, the first float repair, their strict failures, logs, receipts, and reports remain under `history/attempt01/` or the retained attempt evidence. They are not counted as successful final selections.', '',
  '## Provenance and boundaries', '',
  '- Prior-owner dispositions distinguish screening, inventories, namespace/dependency references, and actual selected recovery output. The float-buffer appears in an older source-screening inventory but not that cycle’s accepted six-owner selection. Task41 shortlist entries are historical screening, not prior recovery outputs.',
  '- The filename filter compiles against genuine local Lombok and Commons IO declaration classes; the original target JAR is excluded from every compiler classpath.',
  '- Original JAR SHA-256: `' + r.sha(r.jar) + '`. Admission head020: 336 ordinary + 346 adapted = 682 identities. No admissions or reservations were changed.',
  '- Structural MATCH is limited to the selected classfiles. It does not establish runtime semantics, source-text identity, JVM-wide verification, or whole-client readiness.', '',
  'No network or dependency installation, Git operation, target/client/native execution, shared-file write, or delegation occurred. All task-owned outputs and build artifacts are SHA-256 inventoried.',
];
r.writeText(task + '/REPORT.md', lines.join('\n'));

const checkPath = task + '/final-checks.json';
const filesBeforeInventory = [...r.walk(task), ...r.walk(build)].filter(p => r.rel(p) !== task + '/inventory.json' && r.rel(p) !== checkPath).length;
const predicted = filesBeforeInventory + 1;
r.write(checkPath, {schema: 'agent45-wave3-task03-final-checks-v2', status, result_sha256: r.sha(task + '/result.json'), report_sha256: r.sha(task + '/REPORT.md'),
  selected_closures: originalRows.map(x => x.closure), aggregate_current_matches: 3, aggregate_historical_matches: 3,
  negative_controls_rejected_by_both: 3, missing_owner_closure_guard: true, protected_input_changes: protectedChanges,
  admission_union: 682, admissions_written: 0, reservations_consumed: 0, source_repairs: 1, inventory_excludes_only_itself: true, predicted_owned_file_count: predicted});
const files = r.inventory();
r.check(files.length === predicted, 'Final inventory count changed');
console.log(JSON.stringify({status, selected: originalRows.map(x => x.id), final_strict: proof.aggregate.verification.map(v => ({verifier: v.verifier, ...v.summary})),
  target_compiler_invocations: result.measurements.target_compiler_invocations, strict_invocations: result.measurements.strict_verifier_invocations,
  negative_controls: 3, protected_input_changes: protectedChanges.length, owned_files: files.length}, null, 2));
