'use strict';

// PROTOTYPE: metadata only. No archives, compiler, verifier, class loading, or ledger writes.
const assert = require('node:assert/strict');

function requireThat(ok, message) {
  if (!ok) throw new Error(message);
}
function exactOwner(value) {
  return typeof value === 'string' && value.length > 0 && value.length < 4097 &&
    !/[.\\:\s\x00-\x1f]/.test(value) && !value.startsWith('/') &&
    !value.endsWith('/') && !value.includes('//') && !value.endsWith('.class');
}
const lexical = (a, b) => a < b ? -1 : a > b ? 1 : 0;
const hardKinds = new Set([
  'inheritance', 'interfaces', 'descriptor', 'annotation', 'methodcode',
  'bootstrap', 'metadata', 'source-import', 'source-type', 'signature',
  'compiler-diagnostic', 'lookup-abi',
]);

// Iterative Kosaraju, avoiding a JavaScript recursion limit on long dependency chains.
function stronglyConnected(ids, adjacency) {
  const reverse = new Map(ids.map(id => [id, []]));
  for (const id of ids) for (const to of adjacency.get(id)) reverse.get(to).push(id);
  for (const row of reverse.values()) row.sort(lexical);
  const visited = new Set(), finish = [];
  for (const root of ids) {
    if (visited.has(root)) continue;
    visited.add(root);
    const stack = [[root, 0]];
    while (stack.length) {
      const frame = stack[stack.length - 1], successors = adjacency.get(frame[0]);
      if (frame[1] < successors.length) {
        const next = successors[frame[1]++];
        if (!visited.has(next)) { visited.add(next); stack.push([next, 0]); }
      } else { finish.push(frame[0]); stack.pop(); }
    }
  }
  visited.clear();
  const groups = [];
  for (const root of finish.reverse()) {
    if (visited.has(root)) continue;
    const group = [], stack = [root];
    visited.add(root);
    while (stack.length) {
      const id = stack.pop(); group.push(id);
      for (const next of reverse.get(id)) if (!visited.has(next)) {
        visited.add(next); stack.push(next);
      }
    }
    groups.push(group.sort(lexical));
  }
  return groups.sort((a, b) => lexical(a[0], b[0]));
}

function plan(spec) {
  requireThat(spec.schema === 'owner-closure-plan-input-v1', 'wrong schema');
  requireThat(Array.isArray(spec.units) && Array.isArray(spec.edges), 'units/edges required');
  requireThat(Array.isArray(spec.target_universe) && Array.isArray(spec.externals),
    'target universe and explicit external qualifications required');
  requireThat(typeof spec.compiler_context === 'string' && spec.compiler_context.length > 0,
    'compiler context required');
  const targets = new Set(spec.target_universe);
  requireThat(targets.size === spec.target_universe.length && [...targets].every(exactOwner),
    'invalid or duplicate target universe');
  const units = new Map(), ownerToUnit = new Map(), externals = new Map();
  for (const u of spec.units) {
    requireThat(typeof u.id === 'string' && u.id.length > 0 && !units.has(u.id), 'duplicate/invalid unit');
    requireThat(Array.isArray(u.members) && u.members.length > 0, 'nonempty exact members required');
    requireThat(typeof u.closure_complete === 'boolean' && typeof u.edges_complete === 'boolean' &&
      typeof u.eligible === 'boolean', 'explicit unit gates required');
    requireThat(Array.isArray(u.blockers) && u.blockers.every(b =>
      typeof b.code === 'string' && b.code && typeof b.evidence === 'string' && b.evidence),
    'typed blockers with evidence required');
    for (const owner of u.members) {
      requireThat(exactOwner(owner) && targets.has(owner) && !ownerToUnit.has(owner),
        'invalid/non-target/overlapping member: ' + owner);
      ownerToUnit.set(owner, u.id);
    }
    units.set(u.id, u);
  }
  for (const q of spec.externals) {
    requireThat(exactOwner(q.owner) && !externals.has(q.owner), 'invalid/duplicate external');
    externals.set(q.owner, q);
  }
  const ids = [...units.keys()].sort(lexical);
  const adjacency = new Map(ids.map(id => [id, new Set()]));
  const reverseEdges = new Map(ids.map(id => [id, []]));
  const seeds = new Map(ids.map(id => [id, []]));
  const coverageSeeds = new Map(ids.map(id => [id, []]));
  const edgeIds = new Set(), warnings = [], terminalResolutions = [], classEdges = [];
  const seed = (id, code, evidence, details = {}) => seeds.get(id).push({code, evidence, ...details});
  for (const id of ids) {
    const u = units.get(id);
    if (!u.eligible) seed(id, 'unit_ineligible', u.evidence || 'input#/units', {unit: id});
    for (const b of u.blockers) {
      const {code, evidence, ...details} = b;
      seed(id, code, evidence, details);
    }
    if (!u.closure_complete) seed(id, 'source_closure_incomplete', u.evidence || 'input#/units');
    if (!u.edges_complete) coverageSeeds.get(id).push({
      code: 'edge_coverage_incomplete', evidence: u.evidence || 'input#/units',
    });
  }
  for (const e of [...spec.edges].sort((a, b) => lexical(a.id, b.id))) {
    requireThat(typeof e.id === 'string' && e.id && !edgeIds.has(e.id), 'duplicate/invalid edge ID');
    edgeIds.add(e.id);
    requireThat(exactOwner(e.from) && exactOwner(e.to) && ownerToUnit.has(e.from),
      'edge source must map to one exact unit, endpoints must be owners');
    requireThat(typeof e.evidence === 'string' && e.evidence, 'edge evidence required');
    requireThat(e.strength === 'hard' || e.strength === 'advisory', 'explicit edge strength required');
    requireThat(hardKinds.has(e.kind) || e.kind === 'reflectionstring', 'unknown edge kind');
    requireThat(e.kind !== 'reflectionstring' || e.strength === 'advisory',
      'reflection strings cannot be blocker proof');
    requireThat(e.kind === 'reflectionstring' || e.strength === 'hard',
      'required typed dependencies cannot be downgraded to advisory');
    if (e.strength === 'advisory') { warnings.push(e.id); continue; }
    const from = ownerToUnit.get(e.from), to = ownerToUnit.get(e.to);
    if (to !== undefined) {
      classEdges.push({...e, from_unit: from, to_unit: to});
      if (from !== to) {
        adjacency.get(from).add(to);
        reverseEdges.get(to).push({...e, from_unit: from, to_unit: to});
      }
    } else {
      const q = externals.get(e.to);
      // Fixed target universe never shrinks when a subset drops a failed owner.
      // An original target cannot re-enter as a donor, even if a caller marks it qualified.
      if (targets.has(e.to)) seed(from, 'excluded_target_dependency', e.evidence, {
        terminal_owner: e.to, terminal_edge: e,
      });
      else if (!q || q.status !== 'qualified' || q.compiler_context !== spec.compiler_context ||
        typeof q.evidence !== 'string' || !q.evidence) seed(from, 'unqualified_external_dependency',
        e.evidence, {terminal_owner: e.to, terminal_edge: e});
      else terminalResolutions.push({edge: e.id, owner: e.to, evidence: q.evidence});
    }
  }
  const sortedAdjacency = new Map(ids.map(id => [id, [...adjacency.get(id)].sort(lexical)]));
  for (const row of reverseEdges.values()) row.sort((a, b) =>
    lexical(a.from_unit, b.from_unit) || lexical(a.id, b.id));
  const groups = stronglyConnected(ids, sortedAdjacency);
  const componentOf = new Map();
  const components = groups.map((members, index) => {
    const id = 'scc-' + String(index).padStart(5, '0');
    for (const unit of members) componentOf.set(unit, id);
    return {id, units: members, classes: members.flatMap(u => units.get(u).members).sort(lexical)};
  });

  // Multi-source reverse BFS stores one shortest, deterministic actual-edge witness.
  // Unit membership is atomic before SCC selection: nested MATCH cannot escape a bad owner.
  function solve(includeCoverage) {
    const rejected = new Map(), queue = [];
    for (const id of ids) {
      const reasons = [...seeds.get(id), ...(includeCoverage ? coverageSeeds.get(id) : [])]
        .sort((a, b) => lexical(a.code, b.code) || lexical(a.evidence, b.evidence));
      if (reasons.length) {
        rejected.set(id, {seed_unit: id, seed_reason: reasons[0], next_unit: null, via: null,
          distance: 0, direct_reasons: reasons});
        queue.push(id);
      }
    }
    for (let cursor = 0; cursor < queue.length; cursor++) {
      const blocked = queue[cursor];
      for (const e of reverseEdges.get(blocked)) if (!rejected.has(e.from_unit)) {
        const tail = rejected.get(blocked);
        rejected.set(e.from_unit, {seed_unit: tail.seed_unit, seed_reason: tail.seed_reason,
          next_unit: blocked, via: e, distance: tail.distance + 1, direct_reasons: []});
        queue.push(e.from_unit);
      }
    }
    const selected = ids.filter(id => !rejected.has(id));
    const rejections = ids.filter(id => rejected.has(id)).map(id => {
      const head = rejected.get(id), unitPath = [id], edges = [];
      let current = id;
      while (rejected.get(current).next_unit !== null) {
        const link = rejected.get(current); edges.push(link.via);
        current = link.next_unit; unitPath.push(current);
      }
      return {unit: id, scc: componentOf.get(id), atomic_members: [...units.get(id).members].sort(lexical),
        previously_selected: units.get(id).selected_before === true,
        seed_unit: head.seed_unit, seed_reason: head.seed_reason, unit_path: unitPath,
        dependency_edges: edges, direct_reasons: head.direct_reasons};
    });
    return {selected, rejected, rejections};
  }
  const strict = solve(true), known = solve(false);
  for (const group of components) {
    group.safe = group.units.every(id => !strict.rejected.has(id));
    requireThat(group.safe || group.units.every(id => strict.rejected.has(id)), 'partial SCC rejection');
    group.requires = [...new Set(group.units.flatMap(id => sortedAdjacency.get(id))
      .map(id => componentOf.get(id)).filter(id => id !== group.id))].sort(lexical);
  }
  const safeComponents = components.filter(c => c.safe);
  const byComponent = new Map(safeComponents.map(c => [c.id, c]));
  const dependencyCount = new Map(safeComponents.map(c => [c.id, c.requires.length]));
  const consumers = new Map(safeComponents.map(c => [c.id, []]));
  for (const c of safeComponents) for (const dep of c.requires) {
    requireThat(byComponent.has(dep), 'retained component depends on rejected component');
    consumers.get(dep).push(c.id);
  }
  const ready = safeComponents.filter(c => dependencyCount.get(c.id) === 0).map(c => c.id).sort(lexical);
  const dependencyFirst = [];
  for (let cursor = 0; cursor < ready.length; cursor++) {
    const done = ready[cursor]; dependencyFirst.push(done);
    for (const consumer of consumers.get(done).sort(lexical)) {
      dependencyCount.set(consumer, dependencyCount.get(consumer) - 1);
      if (dependencyCount.get(consumer) === 0) ready.push(consumer);
    }
  }
  assert.equal(dependencyFirst.length, safeComponents.length);
  return {
    schema: 'owner-closure-plan-output-v1', prototype: true,
    scope: 'greatest closed subset of supplied metadata and qualifications only',
    selected_units: strict.selected,
    selected_classes: strict.selected.flatMap(id => units.get(id).members).sort(lexical),
    rejections: strict.rejections,
    previously_selected_dependency_witnesses: known.rejections.filter(r =>
      r.previously_selected && (r.dependency_edges.length || r.seed_reason.terminal_edge)),
    known_edge_upper_bound: {
      claim: 'NOT a safe dispatch plan when edge coverage is incomplete',
      units: known.selected,
      classes: known.selected.flatMap(id => units.get(id).members).sort(lexical),
      rejections: known.rejections,
    },
    components, dependency_first_scc_order: dependencyFirst,
    class_edge_count: classEdges.length, qualified_terminals: terminalResolutions,
    advisory_edges: warnings,
    coverage_gaps: ids.filter(id => !units.get(id).edges_complete),
    claims: {compiler_success: false, strict_match: false, accepted_additions: 0,
      runtime_closure: false, source_text_identity: false},
  };
}

module.exports = {plan, stronglyConnected};
if (require.main === module) {
  const fs = require('node:fs');
  requireThat(process.argv.length === 3, 'usage: node closure-planner.cjs input.json');
  process.stdout.write(JSON.stringify(plan(JSON.parse(fs.readFileSync(process.argv[2], 'utf8'))), null, 2) + '\n');
}
