'use strict';
// New synthetic metadata fixtures only; never invokes historical tests or target tools.
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const {plan} = require('./closure-planner.cjs');
const checks = [];
function unit(id, extra = {}) {
  return {id, members: ['fixture/' + id], closure_complete: true, edges_complete: true,
    eligible: true, blockers: [], selected_before: true, evidence: 'synthetic#/' + id, ...extra};
}
function edge(from, to, extra = {}) {
  return {id: from + '->' + to, from: 'fixture/' + from, to: 'fixture/' + to,
    kind: 'inheritance', strength: 'hard', evidence: 'synthetic#/' + from + '/' + to, ...extra};
}
function spec(units, edges = [], extra = {}) {
  return {schema: 'owner-closure-plan-input-v1', compiler_context: 'synthetic-context',
    target_universe: units.flatMap(u => u.members), externals: [], units, edges, ...extra};
}
function check(name, test) { test(); checks.push({name, passed: true}); }

check('independent units retained', () => assert.deepEqual(
  plan(spec([unit('A'), unit('B')])).selected_units, ['A', 'B']));
check('direct retained-parent exclusion has actual edge witness', () => {
  const out = plan(spec([unit('Parent', {eligible: false}), unit('Child'), unit('Free')],
    [edge('Child', 'Parent')]));
  assert.deepEqual(out.selected_units, ['Free']);
  assert.deepEqual(out.previously_selected_dependency_witnesses[0].unit_path, ['Child', 'Parent']);
});
check('transitive exclusions propagate toward dependents only', () => {
  const out = plan(spec([unit('A'), unit('B'), unit('C', {eligible: false}), unit('Free')],
    [edge('A', 'B'), edge('B', 'C')]));
  assert.deepEqual(out.selected_units, ['Free']);
  assert.deepEqual(out.rejections.find(r => r.unit === 'A').unit_path, ['A', 'B', 'C']);
  assert.equal(out.rejections.find(r => r.unit === 'A').dependency_edges.length, 2);
});
check('dropping consumer does not drop needed provider', () => assert.deepEqual(
  plan(spec([unit('A', {eligible: false}), unit('B')], [edge('A', 'B')])).selected_units, ['B']));
check('safe cycles remain one atomic SCC', () => {
  const out = plan(spec([unit('A'), unit('B')], [edge('A', 'B'), edge('B', 'A')]));
  assert.equal(out.components.length, 1);
  assert.deepEqual(out.components[0].units, ['A', 'B']);
  assert.deepEqual(out.selected_units, ['A', 'B']);
});
check('one failed cycle member rejects cycle and incoming dependent', () => {
  const out = plan(spec([unit('A'), unit('B', {eligible: false}), unit('C'), unit('Free')],
    [edge('A', 'B'), edge('B', 'A'), edge('C', 'A')]));
  assert.deepEqual(out.selected_units, ['Free']);
  assert.deepEqual(out.rejections.find(r => r.unit === 'C').unit_path, ['C', 'A', 'B']);
});
check('nested match cannot survive bad enclosing source unit', () => {
  const out = plan(spec([unit('Outer', {members: ['fixture/Outer', 'fixture/Outer$Inner'],
    blockers: [{code: 'member_mismatch', evidence: 'synthetic#/Outer'}]})]));
  assert.deepEqual(out.selected_classes, []);
  assert.deepEqual(out.rejections[0].atomic_members, ['fixture/Outer', 'fixture/Outer$Inner']);
});
check('dependency on nested member resolves to its actual unit', () => {
  const out = plan(spec([unit('Outer', {members: ['fixture/Outer', 'fixture/Outer$Inner'],
    eligible: false}), unit('Use')], [edge('Use', 'Outer$Inner')]));
  assert.deepEqual(out.selected_units, []);
  assert.deepEqual(out.rejections.find(r => r.unit === 'Use').unit_path, ['Use', 'Outer']);
});
check('retained passing outer preserves exact failing nested-member witness', () => {
  const out = plan(spec([unit('Outer', {members: ['fixture/Outer', 'fixture/Outer$Inner'],
    blockers: [{code: 'member_not_match', entry: 'fixture/Outer$Inner.class',
      evidence: 'synthetic#/strict/results/1'}]})]));
  assert.deepEqual(out.selected_units, []);
  assert.equal(out.rejections[0].previously_selected, true);
  assert.equal(out.rejections[0].seed_reason.entry, 'fixture/Outer$Inner.class');
  assert.deepEqual(out.rejections[0].atomic_members, ['fixture/Outer', 'fixture/Outer$Inner']);
});
check('dollar is not an ownership heuristic', () => {
  const out = plan(spec([unit('Top$Dollar')], [edge('Top$Dollar', 'Top')]));
  assert.equal(out.rejections[0].seed_reason.code, 'unqualified_external_dependency');
});
check('fixed original target exclusion defeats qualified donor bypass', () => {
  const s = spec([unit('A')], [edge('A', 'Failed')]);
  s.target_universe.push('fixture/Failed');
  s.externals.push({owner: 'fixture/Failed', status: 'qualified', compiler_context: s.compiler_context,
    evidence: 'synthetic#/unpermitted-target-donor'});
  assert.equal(plan(s).rejections[0].seed_reason.code, 'excluded_target_dependency');
});
check('qualified real dependency metadata is context specific', () => {
  const s = spec([unit('A')], [edge('A', 'Library')]);
  s.externals.push({owner: 'fixture/Library', status: 'qualified', compiler_context: s.compiler_context,
    evidence: 'synthetic#/qualified-input'});
  assert.deepEqual(plan(s).selected_units, ['A']);
  s.externals[0].compiler_context = 'stale-context';
  assert.deepEqual(plan(s).selected_units, []);
});
check('reflection strings remain advisory and hard strings reject', () => {
  const s = spec([unit('A')], [edge('A', 'Absent', {kind: 'reflectionstring', strength: 'advisory'})]);
  assert.deepEqual(plan(s).selected_units, ['A']);
  s.edges[0].strength = 'hard';
  assert.throws(() => plan(s), /reflection strings/);
});
check('typed dependencies cannot be silently downgraded to advisory', () => {
  assert.throws(() => plan(spec([unit('A')], [edge('A', 'Absent', {strength: 'advisory'})])), /downgraded/);
});
check('self dependency is retained without producing a scheduling cycle', () => {
  const out = plan(spec([unit('A')], [edge('A', 'A')]));
  assert.deepEqual(out.selected_units, ['A']);
  assert.equal(out.components[0].requires.length, 0);
});
check('unknown terminal witness is preserved for an old retained dependent', () => {
  const out = plan(spec([unit('A'), unit('B')], [edge('A', 'B'), edge('B', 'Missing')]));
  const r = out.previously_selected_dependency_witnesses.find(r => r.unit === 'A');
  assert.deepEqual(r.unit_path, ['A', 'B']);
  assert.equal(r.seed_reason.terminal_edge.to, 'fixture/Missing');
});
check('bounded or opaque frontier cannot claim complete safe scope', () => {
  const out = plan(spec([unit('A', {edges_complete: false}), unit('B')], [edge('B', 'A')]));
  assert.deepEqual(out.selected_units, []);
  assert.deepEqual(out.known_edge_upper_bound.units, ['A', 'B']);
  assert.equal(out.rejections.find(r => r.unit === 'B').seed_reason.code, 'edge_coverage_incomplete');
});
check('incomplete nested inventory rejects owner and consumers', () => assert.deepEqual(
  plan(spec([unit('A', {closure_complete: false}), unit('B')], [edge('B', 'A')])).selected_units, []));
check('duplicate unit membership and edge IDs reject invalid input', () => {
  assert.throws(() => plan(spec([unit('A'), unit('B', {members: ['fixture/A']})])), /target universe|overlapping/);
  assert.throws(() => plan(spec([unit('A'), unit('B')], [edge('A', 'B'), edge('A', 'B')])), /edge ID/);
});
check('unmapped source and absent explicit gates fail closed', () => {
  assert.throws(() => plan(spec([unit('A')], [edge('Ghost', 'A')])), /source/);
  assert.throws(() => plan(spec([unit('A', {edges_complete: undefined})])), /gates/);
});
check('shortest witnesses stable under input permutations', () => {
  const s = spec([unit('A'), unit('B'), unit('C', {eligible: false})],
    [edge('A', 'B'), edge('B', 'C'), edge('A', 'C')]);
  const first = plan(s);
  s.units.reverse(); s.edges.reverse(); s.target_universe.reverse();
  assert.deepEqual(first, plan(s));
  assert.deepEqual(first.rejections.find(r => r.unit === 'A').unit_path, ['A', 'C']);
});
check('dependency first SCC order preserves prerequisite direction', () => {
  const out = plan(spec([unit('A'), unit('B'), unit('C')], [edge('A', 'B'), edge('B', 'C')]));
  const ids = out.dependency_first_scc_order.map(id => out.components.find(c => c.id === id).units[0]);
  assert.deepEqual(ids, ['C', 'B', 'A']);
});
check('long chain uses iterative SCC and witness propagation', () => {
  const us = Array.from({length: 1500}, (_, i) => unit(String(i).padStart(4, '0')));
  const es = us.slice(0, -1).map((u, i) => edge(u.id, us[i + 1].id));
  const out = plan(spec(us, es));
  assert.equal(out.selected_units.length, 1500);
  assert.equal(out.dependency_first_scc_order.length, 1500);
});

// Independently enumerate every subset, not another reverse-reachability implementation.
let graphCount = 0, seedConfigurations = 0, feasibleSubsets = 0;
check('exhaustive four-unit graph oracle proves greatest subset', () => {
  const names = ['A', 'B', 'C', 'D'];
  const possible = names.flatMap((a, i) => names.flatMap((b, j) => i === j ? [] : [[a, b, i, j]]));
  for (let mask = 0; mask < 2 ** possible.length; mask++) {
    graphCount++;
    const pairs = possible.filter((_, bit) => mask & (1 << bit));
    for (let excluded = 0; excluded < 16; excluded++) {
      seedConfigurations++;
      const s = spec(names.map((id, i) => unit(id, {eligible: !(excluded & (1 << i))})),
        pairs.map(([a, b]) => edge(a, b)));
      const actual = plan(s);
      let union = 0;
      for (let subset = 0; subset < 16; subset++) {
        if (subset & excluded) continue;
        if (pairs.some(([, , i, j]) => (subset & (1 << i)) && !(subset & (1 << j)))) continue;
        feasibleSubsets++; union |= subset;
      }
      assert.deepEqual(actual.selected_units, names.filter((_, i) => union & (1 << i)));
      for (const r of actual.rejections) {
        assert.equal(r.unit_path[0], r.unit);
        assert.equal(r.unit_path.at(-1), r.seed_unit);
        assert.equal(r.dependency_edges.length, r.unit_path.length - 1);
        for (let i = 0; i < r.dependency_edges.length; i++) {
          assert.equal(r.dependency_edges[i].from_unit, r.unit_path[i]);
          assert.equal(r.dependency_edges[i].to_unit, r.unit_path[i + 1]);
        }
      }
    }
  }
});
const result = {schema: 'dependency-closure-prototype-tests-v1', prototype: true,
  passed: checks.length, failed: 0, checks, exhaustive: {graphs: graphCount,
    exclusion_configurations: seedConfigurations, feasible_subsets_examined: feasibleSubsets},
  target_classes_loaded: false, target_compiler_or_oracle_invoked: false};
fs.writeFileSync(path.join(__dirname, 'test-results.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify({passed: checks.length, failed: 0, exhaustive: result.exhaustive}));
