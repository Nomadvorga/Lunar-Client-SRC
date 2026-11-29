'use strict';
// PROTOTYPE: inspect saved JSON/text only, never compile or reconstruct target classfiles.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const {plan} = require('./closure-planner.cjs');
const root = path.resolve(__dirname, '../../../..');
const base = 'decompiled/roundtrip-candidates/events-payload-v8/';
const pins = [];
function text(relative) {
  const bytes = fs.readFileSync(path.join(root, relative));
  pins.push({path: relative, bytes: bytes.length,
    sha256: crypto.createHash('sha256').update(bytes).digest('hex')});
  return bytes.toString('utf8').replace(/^\uFEFF/, '');
}
const json = relative => JSON.parse(text(relative));
const selection = json(base + 'evidence/selection.json');
const registration = json(base + 'subset-04-registration.json');
const report = json(base + 'evidence/03-frames-strict-full.json');
const compile03 = json(base + 'evidence/03-compilation.json');
const compile04 = json(base + 'evidence/04-compilation.json');
const diagnostic = text(base + 'evidence/04-compile-stderr.log');
const scope = new Set(text(base + 'owners-03.txt').trim().split(/\r?\n/));
const frontierPath = 'decompiled/roundtrip-candidates/dependency-frontier-v4/evidence/measured-01/report.json';
const frontier = json(frontierPath);
const knownOwners = new Map(), classes = new Map(), rows = new Map();
selection.selected.forEach((u, ui) => {
  assert(!knownOwners.has(u.owner)); knownOwners.set(u.owner, {u, ui});
  assert.deepEqual([...u.expectedEntries].sort(), u.originalClasses.map(c => c.entry).sort());
  u.originalClasses.forEach((c, ci) => {
    const owner = c.entry.replace(/\.class$/, '');
    assert(!classes.has(owner));
    assert.equal(c.originalSnapshot.name, owner);
    classes.set(owner, {u, ui, c, ci});
  });
});
report.results.forEach((r, ri) => {
  assert(!rows.has(r.entry)); rows.set(r.entry, {r, ri});
});
const strictPin = pins.find(p => p.path.endsWith('03-frames-strict-full.json'));
assert.equal(strictPin.sha256, registration.basisReportSha256);
assert.deepEqual([...registration.entries].sort(), [...compile04.expectedEntries].sort());
assert.equal(compile03.exitCode, 0);
assert.equal(compile04.exitCode, 1);
assert.equal(compile04.emittedClassCount, 0);
assert.equal(report.selected_scope_matches, false);
const allTargets = [...classes.keys()].sort();
const previouslyRetained = new Set(registration.owners);
const units = [], edges = [], negativeWitnesses = [];
for (const [owner, {u, ui}] of knownOwners) {
  if (!scope.has(owner)) continue;
  const missing = u.expectedEntries.filter(e => !rows.has(e));
  const failed = u.expectedEntries.filter(e => rows.has(e) && rows.get(e).r.status !== 'MATCH');
  const blockers = [...missing.map(entry => ({code: 'missing_saved_result',
    evidence: base + 'evidence/selection.json#/selected/' + ui + '/expectedEntries', entry})),
  ...failed.map(entry => ({code: 'member_not_match', evidence: base +
    'evidence/03-frames-strict-full.json#/results/' + rows.get(entry).ri, entry}))];
  units.push({id: owner, members: u.expectedEntries.map(e => e.replace(/\.class$/, '')),
    closure_complete: true, edges_complete: false, eligible: true, blockers,
    selected_before: previouslyRetained.has(owner),
    evidence: base + 'evidence/selection.json#/selected/' + ui});
  u.originalClasses.forEach((c, ci) => {
    const snapshot = c.originalSnapshot;
    const references = [{to: snapshot.super, kind: 'inheritance', field: 'super'},
      ...(snapshot.interfaces || []).map((to, i) => ({to, kind: 'interfaces', field: 'interfaces/' + i}))];
    for (const ref of references) {
      // Deliberately partial graph: no invented external qualification or complete-coverage assertion.
      if (!ref.to || !classes.has(ref.to)) continue;
      const evidence = base + 'evidence/selection.json#/selected/' + ui +
        '/originalClasses/' + ci + '/originalSnapshot/' + ref.field;
      const e = {id: 'saved-' + ui + '-' + ci + '-' + ref.field.replace('/', '-'),
        from: snapshot.name, to: ref.to, kind: ref.kind, strength: 'hard', evidence};
      edges.push(e);
      const targetUnit = classes.get(ref.to).u.owner;
      if (previouslyRetained.has(owner) && !previouslyRetained.has(targetUnit)) {
        const target = knownOwners.get(targetUnit);
        negativeWitnesses.push({retained_unit: owner, retained_members: u.expectedEntries,
          excluded_unit: targetUnit, excluded_members: target.u.expectedEntries, edge: e,
          retained_registration_pointer: '/owners/' + registration.owners.indexOf(owner),
          excluded_registration_pointer: '/excludedFailures/' +
            registration.excludedFailures.findIndex(f => f.owner === targetUnit)});
      }
    }
  });
}
const input = {schema: 'owner-closure-plan-input-v1',
  compiler_context: 'saved-events-payload-v8-scope03-adapted-NOT-current-qualified-context',
  target_universe: allTargets, externals: [], units, edges};
const output = plan(input);
const known = output.known_edge_upper_bound;
assert.equal(units.length, 41);
assert.equal(units.flatMap(u => u.members).length, 55);
assert.equal(registration.owners.length, 35);
assert.equal(registration.entries.length, 37);
assert.equal(negativeWitnesses.length, 1);
assert.equal(known.units.length, 34);
assert.equal(known.classes.length, 35);
assert.equal(output.selected_units.length, 0);
assert.equal(output.coverage_gaps.length, 41);
assert(diagnostic.includes('extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO'));
assert(diagnostic.includes('2 errors'));
const stopCounts = {};
for (const n of frontier.nodes) stopCounts[n.stop] = (stopCounts[n.stop] || 0) + 1;
const audit = {
  schema: 'dependency-closure-saved-evidence-audit-v1', prototype: true,
  meaning: 'new metadata inspection of sealed evidence, no new client measurement',
  observed: {
    attempted_units: selection.selected.length, attempted_classes: allTargets.length,
    scope03_units: units.length, scope03_classes: compile03.expectedEntries.length,
    scope03_compiler_exit: compile03.exitCode, scope03_strict_scope_matches: report.selected_scope_matches,
    scope03_class_matches: report.matched, scope03_class_mismatches: report.mismatched,
    registered_subset_units: registration.owners.length, registered_subset_classes: registration.entries.length,
    subset_compiler_exit: compile04.exitCode, subset_emitted_classes: compile04.emittedClassCount,
    removed_failure_units: registration.excludedFailures.length,
    removed_failure_classes: registration.excludedFailures.flatMap(f => f.entries).length,
    nested_MATCH_rows_removed_with_failed_units: registration.excludedFailures.flatMap(f => f.entries)
      .filter(entry => rows.get(entry)?.r.status === 'MATCH').length,
  },
  negative_witnesses: negativeWitnesses,
  partial_graph: {
    coverage: 'ONLY saved super/interfaces edges whose targets occur in the attempted target universe',
    owner_edges: edges.length, components: output.components.length,
    observed_edge_upper_bound_units: known.units.length,
    observed_edge_upper_bound_classes: known.classes.length,
    strict_metadata_plan_units: output.selected_units.length,
    coverage_gap_units: output.coverage_gaps.length,
    warning: '34 units / 35 classes is only an upper bound, not a proposed proven compiler scope',
  },
  saved_frontier: {
    evidence: frontierPath, schema: frontier.schema, budgets: frontier.budgets,
    claims: frontier.claims, max_classes_hit: frontier.max_classes_hit,
    node_count: frontier.nodes.length, edge_count: frontier.edges.length,
    stop_counts: stopCounts, opaque_attributes: frontier.opaque_attributes,
    interpretation: 'bounded reference evidence; cannot supply complete source-compiler closure',
  },
  assertions_passed: true, inputs: pins,
  accepted_client_additions: 0, historical_processes_rerun: 0,
  outputs: ['saved-metadata-input.json', 'saved-metadata-plan.json', 'saved-evidence-audit.json'],
};
for (const [name, value] of [['saved-metadata-input.json', input], ['saved-metadata-plan.json', output],
  ['saved-evidence-audit.json', audit]]) {
  fs.writeFileSync(path.join(__dirname, name), JSON.stringify(value, null, 2) + '\n');
}
console.log(JSON.stringify({assertions_passed: true, observed: audit.observed, partial_graph: audit.partial_graph,
  saved_frontier: {stop_counts: stopCounts, opaque_attributes: frontier.opaque_attributes}}));
