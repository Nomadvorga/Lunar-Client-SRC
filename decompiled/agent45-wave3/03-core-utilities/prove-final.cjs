'use strict';
const r = require('./recover.cjs');
const m = require('./recover-more.cjs');
const fs = require('fs');
const path = require('path');

r.loadCalls();
const float = JSON.parse(r.read(r.task + '/evidence/float-scope-slot-repair-summary.json'));
const more = JSON.parse(r.read(r.task + '/evidence/additional-verification-summary.json'));
const dependency = JSON.parse(r.read(r.task + '/evidence/additional-selection.json'));
const selected = [
  {c: r.candidates.find(c => c.id === 'float-array-buffer'), variant: float.variant, verification: float.verification},
  ...m.additional.map(c => {
    const work = more.candidates.find(x => x.id === c.id);
    return {c, variant: work.variants.find(x => x.variant === 'cfr-readable'), verification: work.verification.filter(x => x.variant === 'cfr-readable')};
  }),
];
const expected = selected.flatMap(x => x.c.expectedClosure).sort();
function emission(output) {
  return r.list(output, '.class').map(p => ({entry: path.relative(r.abs(output), r.abs(p)).replaceAll('\\', '/'), ...r.pin(p)}));
}
function complete(rows) { return JSON.stringify(rows.map(x => x.entry).sort()) === JSON.stringify(expected); }
function strict(item) {
  return [['current', r.currentVerifier], ['historical', r.historicalVerifier]].map(([label, verifier]) => r.verifyVariant(item, label, verifier));
}
for (const x of selected) {
  r.check(x.variant.receipt.exit_code === 0, 'Selected compiler failed');
  r.check(JSON.stringify(x.variant.emitted.map(e => e.entry).sort()) === JSON.stringify(x.c.expectedClosure.slice().sort()), 'Selected owner incomplete');
  r.check(x.verification.length === 2 && x.verification.every(v => v.receipt.exit_code === 0 && v.summary.matched === x.c.expectedClosure.length && v.summary.mismatched === 0 && v.summary.unresolved === 0 && v.summary.original_missing === 0 && v.summary.errors === 0), 'Selected owner lacks both strict passes');
}
const output = r.build + '/final-classes';
r.mkdir(output);
for (const x of selected) for (const e of x.variant.emitted) {
  r.copy(e.path, output + '/' + e.entry);
  r.check(r.sha(output + '/' + e.entry) === e.sha256, 'Final staging changed direct compiler output');
}
const emitted = emission(output);
r.check(complete(emitted), 'Final aggregate owner closure incomplete');
const positive = {candidate: 'final-selection', variant: 'positive', output, emitted};
const verification = strict(positive);
r.check(verification.every(v => v.receipt.exit_code === 0 && v.summary.selected === 3 && v.summary.matched === 3 && v.summary.mismatched === 0 && v.summary.unresolved === 0 && v.summary.original_missing === 0 && v.summary.errors === 0), 'Final strict scope failed');

const controls = [];
for (const x of selected) {
  const c = x.c;
  const text = r.read(x.variant.source);
  const [needle, replacement, rationale] = c.id === 'float-array-buffer'
    ? ['new float[16]', 'new float[17]', 'Change initial buffer capacity from 16 to 17.']
    : c.id === 'filename-extension-filter'
    ? ['.contains(', '.equals(', 'Replace extension-set membership with object equality.']
    : ['public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {', 'public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {\n    void task03NegativeControl();', 'Add an abstract interface member.'];
  r.check(text.split(needle).length === 2, 'Negative-control source needle is not unique');
  const source = r.task + '/sources/negative-' + c.id + '/' + c.owner + '.java';
  r.writeText(source, text.replace(needle, replacement));
  r.write(r.task + '/evidence/negative-plan-' + c.id + '.json', {candidate: c.id, baseline_source: r.pin(x.variant.source), control_source: r.pin(source), needle, replacement, rationale, positive_classfile_transformations: 0});
  const options = c.id === 'filename-extension-filter' ? {classpath: [m.dependencyDir], inputs: dependency.dependencies.flatMap(d => d.selected_entries.map(e => e.path))} : {};
  const compiled = r.compileVariant({c, closure: c.expectedClosure}, 'negative-source', source, options);
  r.check(compiled.receipt.exit_code === 0 && compiled.emitted.length === 1, 'Negative-control compilation failed');
  const controlOutput = r.build + '/controls/' + c.id;
  for (const e of emitted) r.copy(e.path, controlOutput + '/' + e.entry);
  const replacementClass = compiled.emitted.find(e => e.entry === c.entry);
  r.check(replacementClass && replacementClass.sha256 !== emitted.find(e => e.entry === c.entry).sha256, 'Control class did not change');
  r.copy(replacementClass.path, controlOutput + '/' + c.entry);
  const controlEmitted = emission(controlOutput);
  r.check(complete(controlEmitted), 'Negative-control aggregate closure incomplete');
  const results = strict({candidate: 'final-control-' + c.id, variant: 'negative', output: controlOutput, emitted: controlEmitted});
  for (const v of results) {
    r.check(v.receipt.exit_code === 1 && v.summary.selected === 3 && v.summary.matched === 2 && v.summary.mismatched === 1 && v.summary.unresolved === 0 && v.summary.original_missing === 0 && v.summary.errors === 0, 'Control did not give one attributable strict mismatch');
    r.check(v.parsed.results.find(e => e.entry === c.entry)?.status === 'MISMATCH', 'Wrong control owner rejected');
  }
  controls.push({candidate: c.id, mutation: rationale, compiled, output: controlOutput, emitted: controlEmitted, verification: results, expected_rejection_observed: true});
}
const missingOutput = r.build + '/controls/missing-owner';
const omitted = selected.find(x => x.c.id === 'utility-state-marker').c.entry;
for (const e of emitted.filter(e => e.entry !== omitted)) r.copy(e.path, missingOutput + '/' + e.entry);
const missingRows = emission(missingOutput);
const missing = expected.filter(e => !missingRows.some(x => x.entry === e));
r.check(!complete(missingRows) && missing.length === 1 && missing[0] === omitted, 'Closure guard did not reject missing owner');

r.write(r.task + '/evidence/final-proof.json', {
  schema: 'agent45-wave3-task03-final-proof-v2',
  status: 'THREE_DISJOINT_OWNERS_STRICT_MATCH',
  selected: selected.map(x => ({id: x.c.id, owner: x.c.owner, closure: x.c.expectedClosure, chosen_variant: x.variant, verification: x.verification})),
  aggregate: {output, expected_closure: expected, emitted, complete_owner_closure: true, direct_compiler_output_byte_preserved: true, verification},
  negative_controls: controls,
  missing_owner_control: {output: missingOutput, expected_closure: expected, emitted: missingRows, missing, closure_guard_rejected: true, strict_verifier_run: false, rationale: 'The strict verifier selects entries present in its input directory; the independent exact-closure gate must reject omissions.'},
  former_negative_control: {path: r.task + '/evidence/verification-summary.json', disposition: 'Retained from the nonmatching first attempt; not counted as attributable sensitivity proof.'},
});
console.log(JSON.stringify({status: 'THREE_DISJOINT_OWNERS_STRICT_MATCH', aggregate: verification.map(v => ({verifier: v.verifier, ...v.summary})), negative_controls: controls.map(c => ({candidate: c.candidate, rejected_by_both: c.expected_rejection_observed})), missing_owner_rejected_by_closure_guard: true}, null, 2));
