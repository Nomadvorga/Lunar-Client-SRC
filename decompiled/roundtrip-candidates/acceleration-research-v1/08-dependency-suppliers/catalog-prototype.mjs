// Metadata-only research prototype. Never opens archives or approves real byte use.
import assert from 'node:assert/strict';

export const hashPattern = /^[0-9a-f]{64}$/;
export function exactOwner(owner) {
  return typeof owner === 'string' && owner.length > 0 && !owner.endsWith('.class') &&
    !/[.\\:\s\x00-\x1f]/.test(owner) && owner.split('/').every(p => p.length > 0);
}

export function normalize(records) {
  const providers = new Map();
  for (const r of records) {
    assert(exactOwner(r.owner), 'invalid exact owner');
    assert.equal(r.entry, r.owner + '.class', 'non-base or mismatched entry');
    assert(hashPattern.test(r.archiveSha256) && hashPattern.test(r.classSha256), 'missing hash');
    const id = [r.owner, r.archiveSha256, r.entry, r.classSha256].join('|');
    let row = providers.get(id);
    if (!row) {
      row = { id, owner: r.owner, entry: r.entry, archiveSha256: r.archiveSha256,
        classSha256: r.classSha256, pathAliases: [], observations: [],
        status: 'SAVED_METADATA_CANDIDATE', freshByteUseApproved: false };
      providers.set(id, row);
    }
    if (!row.pathAliases.includes(r.path)) row.pathAliases.push(r.path);
    row.observations.push(r.observation);
  }
  return [...providers.values()].sort((a,b) => a.id.localeCompare(b.id, 'en')).map(r => ({
    ...r, pathAliases: r.pathAliases.sort(),
    observations: r.observations.sort((a,b) => JSON.stringify(a).localeCompare(JSON.stringify(b), 'en')),
  }));
}

// Checks a proposed probe RECEIPT, not archive bytes. Integration must produce the
// receipt using a separately trusted byte reader and bind it to an invocation.
export function checkProbe(provider, probe, requirements = []) {
  if (!probe) return 'FRESH_PROBE_REQUIRED';
  if (probe.archiveBeforeSha256 !== provider.archiveSha256 ||
      probe.archiveAfterSha256 !== provider.archiveSha256 ||
      probe.classSha256 !== provider.classSha256) return 'BYTE_PIN_MISMATCH';
  if (probe.entry !== provider.entry || probe.declaredOwner !== provider.owner) return 'IDENTITY_MISMATCH';
  if (probe.exactBaseCount !== 1) return 'DUPLICATE_OR_ABSENT';
  if (probe.classCaseCollision !== false || probe.safePath !== true) return 'PATH_OR_CASE_UNQUALIFIED';
  if (!Array.isArray(probe.versionedAlternatives) || probe.versionedAlternatives.length) return 'MR_REFUSED';
  if (probe.pinnedBeforeContentUse !== true) return 'PIN_TIMING_UNQUALIFIED';
  for (const req of requirements) {
    if (!Array.isArray(probe.methods)) return 'ABI_UNKNOWN';
    const found = probe.methods.find(m => m.name === req.name && m.descriptor === req.descriptor &&
      (m.access & req.requiredFlags) === req.requiredFlags &&
      (m.access & req.forbiddenFlags) === 0);
    if (!found) return 'ABI_MISMATCH';
  }
  return 'PROBE_CONTRACT_SATISFIED';
}

export function partitionPlan({ units, activeUnitIds, edges, providers, choices = {}, probes = {}, platform = [] }) {
  const active = new Set(activeUnitIds), reserved = new Set(units.flatMap(u => u.entries));
  const selected = new Set(units.filter(u => active.has(u.id)).flatMap(u => u.entries));
  const pmap = new Map(providers.map(p => [p.id, p]));
  const result = { selectedSourceEdges: [], acceptedReusableByteSuppliers: [], unknownDependencies: [],
    resources: [], platformEdges: [], informationalEdges: [], runtimeClosureProven: false,
    realByteUseApproved: false };
  for (const e of edges) {
    if (!selected.has(e.from)) continue;
    if (e.required === false || e.kind === 'reflectionstring') { result.informationalEdges.push(e); continue; }
    if (e.kind === 'resource') { result.resources.push({ ...e, status: 'RESOURCE_UNPROBED' }); continue; }
    if (selected.has(e.to)) { result.selectedSourceEdges.push(e); continue; }
    if (reserved.has(e.to)) { result.unknownDependencies.push({ ...e, reason: 'EXCLUDED_SELECTED_SOURCE' }); continue; }
    if (platform.includes(e.to)) { result.platformEdges.push(e); continue; }
    const candidate = pmap.get(choices[e.to]);
    if (!candidate || candidate.owner !== e.to) {
      result.unknownDependencies.push({ ...e, reason: providers.some(p => p.owner === e.to) ?
        'EXPLICIT_PROVIDER_CHOICE_REQUIRED' : 'NO_IMPORTED_SUPPLIER' }); continue;
    }
    const reason = checkProbe(candidate, probes[candidate.id], e.requiredMethods);
    if (reason !== 'PROBE_CONTRACT_SATISFIED') result.unknownDependencies.push({ ...e, reason });
    else result.acceptedReusableByteSuppliers.push({ ...e, providerId: candidate.id,
      qualification: 'SYNTHETIC_RECEIPT_CONTRACT_ONLY_NOT_REAL_BYTE_APPROVAL' });
  }
  result.compilePreflightSatisfied = result.unknownDependencies.length === 0;
  return result;
}

// Remove complete units and reverse dependents until no required selected-source
// edge points outside the active source set. Dependency suppliers cannot mask it.
export function closedSubset(units, edges, rejectedUnitIds) {
  const removed = new Set(rejectedUnitIds), ownerUnit = new Map();
  for (const u of units) for (const e of u.entries) ownerUnit.set(e, u.id);
  let changed;
  do {
    changed = false;
    for (const e of edges) {
      if (e.required === false || e.kind === 'reflectionstring' || e.kind === 'resource') continue;
      const a = ownerUnit.get(e.from), b = ownerUnit.get(e.to);
      if (a && b && removed.has(b) && !removed.has(a)) { removed.add(a); changed = true; }
    }
  } while (changed);
  return { retainedUnitIds: units.filter(u => !removed.has(u.id)).map(u => u.id).sort(),
    removedUnitIds: [...removed].sort() };
}
