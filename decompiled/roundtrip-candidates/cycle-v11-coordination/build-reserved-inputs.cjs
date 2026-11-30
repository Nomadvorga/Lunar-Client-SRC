'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');

const root = path.resolve(__dirname, '../../..');
const relative = p => path.relative(root, p).split(path.sep).join('/');
const digest = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const pins = new Map();
function readPinnedFile(rel, expectedSha256) {
  const bytes = fs.readFileSync(path.resolve(root, rel));
  const sha256 = digest(bytes);
  if (expectedSha256) assert.equal(sha256, expectedSha256, `frozen input digest changed: ${rel}`);
  pins.set(rel, {path: rel, bytes: bytes.length, sha256});
  return bytes;
}
function readJson(rel) {
  const bytes = readPinnedFile(rel);
  return JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
}
function directRows(value) {
  const result = new Map();
  for (const key of ['classes', 'entries', 'rows', 'accepted', 'ordinary', 'adapted']) {
    if (!Array.isArray(value[key])) continue;
    for (const row of value[key]) {
      const entry = typeof row === 'string' ? row : row && row.entry;
      if (typeof entry === 'string' && entry.endsWith('.class')) result.set(entry, row);
    }
  }
  return [...result.entries()];
}
function pipelineOf(row) {
  if (!row || typeof row !== 'object') return null;
  const value = row.pipeline || row.classification;
  if (value === 'ordinary' || (typeof value === 'string' && value.startsWith('ordinary-'))) return 'ordinary';
  if (value === 'adapted' || (typeof value === 'string' && value.startsWith('adapted-'))) return 'adapted';
  return null;
}
function addRows(target, rows, label) {
  for (const [entry, row] of rows) {
    assert.match(entry, /^(?:[A-Za-z0-9_$-]+\/)*[A-Za-z0-9_$-]+\.class$/,
      `noncanonical class entry in ${label}: ${entry}`);
    const pipeline = pipelineOf(row);
    const prior = target.get(entry);
    if (prior && prior.pipeline && pipeline) {
      assert.equal(prior.pipeline, pipeline, `pipeline conflict for ${entry}`);
    }
    if (!prior) target.set(entry, {entry, pipeline, sources: [label]});
    else if (!prior.sources.includes(label)) prior.sources.push(label);
  }
}

const indexPath = 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const index = readJson(indexPath);
const admitted = new Map();
addRows(admitted, directRows(index), indexPath);
assert.equal(admitted.size, 502, 'cycle-index-v8 baseline changed');
assert.equal([...admitted.values()].filter(x => x.pipeline === 'ordinary').length, 279);
assert.equal([...admitted.values()].filter(x => x.pipeline === 'adapted').length, 223);

const v9Path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const v9 = readJson(v9Path);
assert.deepEqual(v9.current, {ordinary: 286, adapted: 312, union: 598});
for (const contribution of v9.contributions) {
  const rows = readJson(contribution.path);
  addRows(admitted, directRows(rows), contribution.path);
}
assert.equal(admitted.size, 598, 'cycle-v9 contribution union changed');

const v10AdmissionPaths = [];
for (let n = 1; n <= 8; n++) {
  const ledgerPath = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(n).padStart(3, '0')}.json`;
  const ledger = readJson(ledgerPath);
  if (ledger.previous) {
    readJson(ledger.previous.path);
    assert.equal(pins.get(ledger.previous.path).sha256, ledger.previous.sha256,
      `previous ledger digest mismatch at ${ledgerPath}`);
    assert.equal(ledger.previous.union, ledger.previous.ordinary + ledger.previous.adapted);
  }
  const acceptedPath = ledger.contribution.path;
  const accepted = readJson(acceptedPath);
  assert.equal(pins.get(acceptedPath).sha256, ledger.contribution.sha256, `contribution digest mismatch: ${ledgerPath}`);
  const rows = directRows(accepted);
  assert.equal(rows.length, ledger.contribution.new_union, `contribution row count changed: ${ledgerPath}`);
  addRows(admitted, rows, acceptedPath);
  assert.equal(admitted.size, ledger.current.union, `admitted union mismatch: ${ledgerPath}`);
  v10AdmissionPaths.push(ledgerPath);
}
assert.equal(admitted.size, 622);
assert.equal([...admitted.values()].filter(x => x.pipeline === 'ordinary').length, 303);
assert.equal([...admitted.values()].filter(x => x.pipeline === 'adapted').length, 319);

const originalJarPath = 'lunar-original.jar';
readPinnedFile(originalJarPath, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const verifierPath = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
readPinnedFile(verifierPath, '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');

// These are historical terminal v10 proposals. Reserve their direct top-level
// class rows even where they remain unreviewed; this never promotes them.
const v10ProposalScopes = [
  'apollo-api-v10', 'apollo-common-v10', 'apollo-runtime-v10', 'client-values-v10',
  'events-payload-v10', 'hud-editor-v10', 'hud-modules-v10', 'input-controls-v10',
  'lifecycle-settings-v10', 'render-resource-v10'
];
const proposals = new Map();
const proposalCounts = new Map();
for (const scope of v10ProposalScopes) {
  const rel = `decompiled/roundtrip-candidates/${scope}/accepted-classes.json`;
  const manifest = readJson(rel);
  const inventoryPath = `decompiled/roundtrip-candidates/${scope}/inventory.json`;
  const inventory = readJson(inventoryPath);
  const listedFiles = inventory.files || inventory.rows;
  assert(Array.isArray(listedFiles), `terminal inventory has no exhaustive rows: ${scope}`);
  const manifestPath = path.resolve(root, rel);
  const inventoryRow = listedFiles.find(row => {
    if (!row || typeof row.path !== 'string') return false;
    const recorded = path.resolve(root, row.path.replace(/\\/g, path.sep));
    return recorded === manifestPath;
  });
  assert(inventoryRow, `proposal manifest is not in its terminal inventory: ${scope}`);
  assert.equal(inventoryRow.sha256, pins.get(rel).sha256, `proposal manifest SHA differs from terminal inventory: ${scope}`);
  const inventoryBytes = inventoryRow.bytes ?? inventoryRow.length;
  if (inventoryBytes !== undefined) assert.equal(inventoryBytes, pins.get(rel).bytes, `proposal manifest byte length differs from inventory: ${scope}`);
  const scopeEntries = directRows(manifest);
  proposalCounts.set(scope, scopeEntries.length);
  for (const [entry] of scopeEntries) {
    const scopes = proposals.get(entry) || [];
    if (!scopes.includes(scope)) scopes.push(scope);
    proposals.set(entry, scopes);
  }
}
const proposalOnly = [...proposals.keys()].filter(entry => !admitted.has(entry));
assert.equal(proposalOnly.length, 43, 'unadmitted v10 proposal reservation set changed; coordinator review required');

const owners = new Set();
for (const entry of [...admitted.keys(), ...proposals.keys()]) {
  owners.add(entry.slice(0, -'.class'.length).split('$', 1)[0]);
}

// Re-read all pinned inputs before publishing the snapshot.
for (const pin of pins.values()) {
  const bytes = fs.readFileSync(path.resolve(root, pin.path));
  assert.equal(bytes.length, pin.bytes, `reservation input length drift: ${pin.path}`);
  assert.equal(digest(bytes), pin.sha256, `reservation input SHA drift: ${pin.path}`);
}

const output = {
  schema: 'cycle-v11-owner-reservations-v1',
  generated_from: 'append-only accepted ledgers plus direct rows from terminal v10 proposal manifests',
  baseline: {ordinary: 303, adapted: 319, union: 622, whole_client_readiness: 'UNKNOWN'},
  admitted_entries: [...admitted.values()].sort((a, b) => a.entry.localeCompare(b.entry)),
  unadmitted_v10_proposal_entries: proposalOnly.map(entry => ({entry, scopes: proposals.get(entry).sort()})).sort((a, b) => a.entry.localeCompare(b.entry)),
  proposal_only_count: proposalOnly.length,
  reserved_source_owner_roots: [...owners].sort(),
  verifier: {path: verifierPath, sha256: pins.get(verifierPath).sha256, policy: 'resolved-class-structure-v1', source_optimization: 'semantics-preserving JSON escaping optimization; independently differential-tested'},
  original_jar: {path: originalJarPath, sha256: pins.get(originalJarPath).sha256},
  v9_ledger: {path: v9Path, sha256: pins.get(v9Path).sha256, bytes: pins.get(v9Path).bytes},
  v10_admission_ledgers: v10AdmissionPaths.map(p => ({path: p, sha256: pins.get(p).sha256, bytes: pins.get(p).bytes})),
  terminal_v10_proposal_manifests: v10ProposalScopes.map(scope => {
    const manifest = `decompiled/roundtrip-candidates/${scope}/accepted-classes.json`;
    const inventory = `decompiled/roundtrip-candidates/${scope}/inventory.json`;
    return {scope, manifest: pins.get(manifest), inventory: pins.get(inventory), claimed_entries: proposalCounts.get(scope)};
  }),
  pinned_inputs: [...pins.values()].sort((a, b) => a.path.localeCompare(b.path)),
  qualification: 'Reservation snapshot only. V10 proposals are not admissions. Rebuild and re-check before selecting sources if any pinned ledger or proposal manifest changes.'
};
const outPath = path.join(__dirname, 'reserved-inputs.json');
fs.writeFileSync(outPath, JSON.stringify(output, null, 2) + '\n', {flag: 'wx'});
console.log(JSON.stringify({status: 'RESERVATIONS_WRITTEN', output: relative(outPath), admitted: admitted.size, proposal_only: proposalOnly.length, owner_roots: owners.size, pinned_inputs: pins.size}));
