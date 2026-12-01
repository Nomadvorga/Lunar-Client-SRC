'use strict';

// Offline identity accounting only. Never imports or executes repository tools.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');

const root = path.resolve(__dirname, '../../..');
const owned = path.relative(root, __dirname).replace(/\\/g, '/');
const base = 'decompiled/roundtrip-candidates';
const digest = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const sort = values => [...values].sort();
const ownerOf = entry => entry.slice(0, -6).split('$')[0];
const absolute = p => path.resolve(root, p.replace(/\\/g, '/'));
const canonicalPath = p => absolute(p).toLowerCase();
const relative = p => path.relative(root, absolute(p)).replace(/\\/g, '/');
const pins = new Map();
const observations = [];
const checks = [];
let finalRecheck = false;

function check(label, actual, expected) {
  assert.deepEqual(actual, expected, label);
  checks.push({check: label, status: 'PASS'});
}
function readBytes(p, expectedSha, expectedBytes) {
  p = relative(p);
  const bytes = fs.readFileSync(absolute(p));
  const pin = {path: p, bytes: bytes.length, sha256: digest(bytes)};
  if (pins.has(p)) assert.deepEqual(pin, pins.get(p), `Input changed during audit: ${p}`);
  pins.set(p, pin);
  if (expectedSha) check(`SHA-256 ${p}`, pin.sha256, expectedSha);
  if (expectedBytes !== undefined) check(`Byte length ${p}`, pin.bytes, expectedBytes);
  return bytes;
}
function readJson(p, sha, bytes) {
  return JSON.parse(readBytes(p, sha, bytes).toString('utf8').replace(/^\uFEFF/, ''));
}
function exists(p) {
  const present = fs.existsSync(absolute(p));
  observations.push({path: relative(p), present});
  return present;
}
function rowsOf(data, label) {
  const entries = new Map();
  const aliases = [];
  for (const key of ['classes', 'entries', 'rows', 'accepted', 'ordinary', 'adapted', 'accepted_classes']) {
    if (!Array.isArray(data[key])) continue;
    for (const row of data[key]) {
      const entry = typeof row === 'string' ? row : row && row.entry;
      if (typeof entry !== 'string' || !entry.endsWith('.class')) continue;
      assert.match(entry, /^(?:[A-Za-z0-9_$-]+\/)*[A-Za-z0-9_$-]+\.class$/, `${label}: noncanonical entry`);
      const values = typeof row === 'object' ? [row.pipeline, row.classification, key] : [key];
      const pipelines = new Set(values.map(x => typeof x === 'string' && /^(ordinary|adapted)(?:-|$)/.exec(x)).filter(Boolean).map(x => x[1]));
      assert(pipelines.size <= 1, `${label}: conflicting pipeline fields: ${entry}`);
      const pipeline = [...pipelines][0] || null;
      if (entries.has(entry)) {
        const prior = entries.get(entry);
        check(`${label}: repeated alias pipeline ${entry}`, pipeline, prior.pipeline);
        check(`${label}: repeated alias row ${entry}`, row, prior.row);
        aliases.push({entry, key});
      } else entries.set(entry, {entry, pipeline, row});
    }
  }
  return {entries, aliases};
}
function counts(entries) {
  const result = {ordinary: 0, adapted: 0, union: 0};
  for (const row of entries.values()) {
    assert(['ordinary', 'adapted'].includes(row.pipeline), `Missing pipeline for ${row.entry}`);
    result[row.pipeline]++;
    result.union++;
  }
  return result;
}
function mergeDisjoint(target, rows, label, stage) {
  const overlap = [...rows.keys()].filter(entry => target.has(entry));
  check(`${label}: zero prior admitted identities`, overlap, []);
  for (const [entry, value] of rows) {
    assert(value.pipeline, `${label}: pipeline unavailable for ${entry}`);
    target.set(entry, {entry, pipeline: value.pipeline, source_owner_root: ownerOf(entry), admission_stage: stage, contribution_manifest: label});
  }
  return overlap;
}
function compareSets(left, right) {
  const overlap = sort([...left].filter(e => right.has(e)));
  const leftOnly = sort([...left].filter(e => !right.has(e)));
  const rightOnly = sort([...right].filter(e => !left.has(e)));
  return {left_count: left.size, right_count: right.size, overlap_count: overlap.length, left_only_count: leftOnly.length, right_only_count: rightOnly.length,
    disjoint: overlap.length === 0, overlap_entries: overlap, left_only_entries: leftOnly, right_only_entries: rightOnly};
}
function inventoryBinding(manifest, inventory) {
  if (!inventory) return {status: 'NO_INVENTORY'};
  const data = readJson(inventory);
  const rows = data.files || data.rows;
  if (!Array.isArray(rows)) return {status: 'NO_EXHAUSTIVE_FILE_ROWS', inventory, qualification: 'Full seal audit belongs to task 44; no inference of integrity from prose.'};
  const found = rows.filter(row => row && typeof row.path === 'string' && canonicalPath(row.path) === canonicalPath(manifest));
  if (found.length !== 1) return {status: 'MANIFEST_NOT_UNIQUELY_BOUND', inventory, matches: found.length};
  const current = pins.get(relative(manifest));
  const match = found[0].sha256 === current.sha256 && (found[0].bytes ?? found[0].length ?? current.bytes) === current.bytes;
  return {status: match ? 'MANIFEST_HASH_AND_LENGTH_MATCH' : 'MANIFEST_HASH_OR_LENGTH_MISMATCH', inventory,
    recorded_sha256: found[0].sha256, current_sha256: current.sha256,
    qualification: 'Only this manifest binding was checked; not a complete candidate seal audit.'};
}
function writeJson(name, data) {
  fs.writeFileSync(path.join(__dirname, name), JSON.stringify(data, null, 2) + '\n', {flag: 'wx'});
}
function currentPin(p) {
  const bytes = fs.readFileSync(absolute(p));
  return {path: relative(p), bytes: bytes.length, sha256: digest(bytes)};
}
function verifyOutputs() {
  const inventoryPath = `${owned}/inventory.json`;
  const inventory = JSON.parse(fs.readFileSync(absolute(inventoryPath), 'utf8'));
  const actual = fs.readdirSync(__dirname).filter(name => name !== 'inventory.json').map(name => `${owned}/${name}`).sort();
  assert.deepEqual(actual, inventory.files.map(row => row.path).sort(), 'Owned inventory completeness');
  for (const pin of inventory.files) assert.deepEqual(currentPin(pin.path), pin, `Owned artifact drift: ${pin.path}`);
  const inputs = JSON.parse(fs.readFileSync(path.join(__dirname, 'input-hashes.json'), 'utf8'));
  for (const pin of inputs.files) assert.deepEqual(currentPin(pin.path), pin, `Input drift: ${pin.path}`);
  for (const observation of inputs.existence_observations) assert.equal(fs.existsSync(absolute(observation.path)), observation.present, `Existence drift: ${observation.path}`);
  const result = JSON.parse(fs.readFileSync(path.join(__dirname, 'result.json'), 'utf8'));
  const snapshot = JSON.parse(fs.readFileSync(path.join(__dirname, 'reserved-inputs-refreshed.json'), 'utf8'));
  const admitted = new Map(snapshot.admitted_entries.map(row => [row.entry, row]));
  assert.equal(admitted.size, snapshot.admitted_entries.length);
  assert.deepEqual(counts(admitted), {ordinary: 331, adapted: 332, union: 663});
  const pending = new Set(snapshot.unadmitted_proposal_entries.map(row => row.entry));
  assert.equal(pending.size, 9);
  for (const entry of pending) assert(!admitted.has(entry));
  assert.equal(new Set([...admitted.keys(), ...pending]).size, 672);
  const ownerRoots = sort(new Set([...admitted.keys(), ...pending].map(ownerOf)));
  assert.deepEqual(ownerRoots, snapshot.reserved_source_owner_roots);
  assert.deepEqual(result.baseline, snapshot.baseline);
  return {status: 'PASS', owned_files_verified: inventory.files.length, input_files_rehashed: inputs.files.length,
    existence_observations_verified: inputs.existence_observations.length, inventory: currentPin(inventoryPath),
    admitted: counts(admitted), pending: pending.size, reservations: 672, owner_roots: ownerRoots.length};
}

if (process.argv.includes('--verify')) {
  console.log(JSON.stringify(verifyOutputs(), null, 2));
  process.exit(0);
}

// New output only. Refuse to overwrite even our own previous completed attempt.
const outputNames = ['admitted-identities.json', 'reserved-inputs-refreshed.json', 'overlap-disjoint.json', 'candidate-comparison.json', 'unresolved-cases.json', 'input-hashes.json', 'REPORT.md', 'result.json', 'inventory.json'];
for (const name of outputNames) assert(!fs.existsSync(path.join(__dirname, name)), `Use a new attempt subdirectory; already exists: ${name}`);

const start = new Date().toISOString();
readBytes(`${owned}/audit.cjs`);
readBytes('decompiled/agent45-wave2/README.md');
readBytes('fabric-mod/docs/deobfuscation/README.md');
const nodeExecutable = {path: process.execPath, bytes: fs.statSync(process.execPath).size, sha256: digest(fs.readFileSync(process.execPath)), version: process.version};

const indexPath = `${base}/cycle-index-v8/class-index.json`;
const index = readJson(indexPath);
const admitted = new Map();
mergeDisjoint(admitted, rowsOf(index, indexPath).entries, indexPath, 'sealed-cycle-index-v8');
check('Sealed cycle-index-v8 counts', counts(admitted), {ordinary: 279, adapted: 223, union: 502});
const checkpoints = [];
let previousV9 = null;
let previousContributions = [];
for (let n = 1; n <= 8; n++) {
  const ledgerPath = `${base}/coordinator-admissions-v9/${n === 1 ? 'admissions.json' : `admissions-${String(n).padStart(3, '0')}.json`}`;
  const ledger = readJson(ledgerPath);
  check(`${ledgerPath}: baseline path`, ledger.baseline.path, indexPath);
  check(`${ledgerPath}: baseline hash`, ledger.baseline.sha256, pins.get(indexPath).sha256);
  check(`${ledgerPath}: baseline totals`, {ordinary: ledger.baseline.ordinary, adapted: ledger.baseline.adapted, union: ledger.baseline.union}, {ordinary: 279, adapted: 223, union: 502});
  if (previousV9) {
    check(`${ledgerPath}: previous path`, ledger.previous_admission_ledger.path, previousV9);
    readBytes(previousV9, ledger.previous_admission_ledger.sha256);
  }
  check(`${ledgerPath}: append-only contribution prefix`, ledger.contributions.slice(0, previousContributions.length), previousContributions);
  const added = ledger.contributions.slice(previousContributions.length);
  for (const contribution of added) {
    const manifest = readJson(contribution.path);
    const rows = rowsOf(manifest, contribution.path).entries;
    check(`${ledgerPath}: ${contribution.scope} contribution totals`, counts(rows), {ordinary: contribution.new_ordinary, adapted: contribution.new_adapted, union: contribution.new_ordinary + contribution.new_adapted});
    const inv = `${path.posix.dirname(contribution.path)}/inventory.json`;
    const binding = inventoryBinding(contribution.path, exists(inv) ? inv : null);
    check(`${contribution.path}: current terminal manifest binding`, binding.status, 'MANIFEST_HASH_AND_LENGTH_MATCH');
    mergeDisjoint(admitted, rows, contribution.path, ledgerPath);
  }
  check(`${ledgerPath}: reconstructed totals`, counts(admitted), ledger.current);
  checkpoints.push({ledger: pins.get(ledgerPath), current: counts(admitted), added_contributions: added.map(c => c.scope)});
  previousContributions = ledger.contributions;
  previousV9 = ledgerPath;
}
check('Reconstructed complete v9 baseline', counts(admitted), {ordinary: 286, adapted: 312, union: 598});
const v9Baseline = counts(admitted);
const v9EntrySet = new Set(admitted.keys());

let previousLedger = previousV9;
let checkpoint008;
const v10Checkpoints = [];
for (let n = 1; n <= 16; n++) {
  const ledgerPath = `${base}/coordinator-admissions-v10/admissions-${String(n).padStart(3, '0')}.json`;
  const ledger = readJson(ledgerPath);
  check(`${ledgerPath}: consecutive previous path`, ledger.previous.path, previousLedger);
  readBytes(previousLedger, ledger.previous.sha256, ledger.previous.bytes);
  check(`${ledgerPath}: previous reconstructed counts`, {ordinary: ledger.previous.ordinary, adapted: ledger.previous.adapted, union: ledger.previous.union}, counts(admitted));
  const contribution = ledger.contribution;
  const manifest = readJson(contribution.path, contribution.sha256);
  const parsed = rowsOf(manifest, contribution.path);
  const contributionCounts = counts(parsed.entries);
  check(`${ledgerPath}: direct contribution counts`, contributionCounts, {ordinary: contribution.new_ordinary, adapted: contribution.new_adapted, union: contribution.new_union});
  const overlap = mergeDisjoint(admitted, parsed.entries, contribution.path, ledgerPath);
  check(`${ledgerPath}: reported duplicate identities`, contribution.duplicate_identities, []);
  check(`${ledgerPath}: reconstructed current counts`, counts(admitted), ledger.current);
  v10Checkpoints.push({ledger: pins.get(ledgerPath), scope: contribution.scope, contribution: pins.get(relative(contribution.path)), added: contributionCounts, overlap_count: overlap.length, duplicate_alias_rows: parsed.aliases, current: counts(admitted)});
  if (n === 8) checkpoint008 = new Map(admitted);
  previousLedger = ledgerPath;
}
check('Latest bounded ledger counts', counts(admitted), {ordinary: 331, adapted: 332, union: 663});
const admission017 = `${base}/coordinator-admissions-v10/admissions-017.json`;
const laterLedgerObserved = exists(admission017);
const admittedSet = new Set(admitted.keys());
const admittedRoots = new Set([...admittedSet].map(ownerOf));
const ordinary = new Set([...admitted.values()].filter(row => row.pipeline === 'ordinary').map(row => row.entry));
const adapted = new Set([...admitted.values()].filter(row => row.pipeline === 'adapted').map(row => row.entry));
check('Ordinary and adapted identity sets disjoint', [...ordinary].filter(entry => adapted.has(entry)), []);

const oldPath = `${base}/cycle-v11-coordination/reserved-inputs.json`;
const old = readJson(oldPath, '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc');
readBytes(`${base}/cycle-v11-coordination/build-reserved-inputs.cjs`);
readBytes(`${base}/cycle-v11-coordination/README.md`);
readBytes(`${base}/cycle-v10-coordination/README.md`);
const staleInputObservations = [];
for (const expected of old.pinned_inputs) {
  readBytes(expected.path);
  const observed = pins.get(relative(expected.path));
  staleInputObservations.push({path: expected.path, expected_sha256: expected.sha256, observed_sha256: observed.sha256,
    expected_bytes: expected.bytes, observed_bytes: observed.bytes, unchanged: expected.sha256 === observed.sha256 && expected.bytes === observed.bytes});
}
const oldAdmitted = new Map(old.admitted_entries.map(row => [row.entry, row]));
check('Stale snapshot admitted identity closure equals admission 008', sort(oldAdmitted.keys()), sort(checkpoint008.keys()));
check('Stale snapshot admitted count without duplicate rows', oldAdmitted.size, old.admitted_entries.length);
for (const [entry, row] of oldAdmitted) check(`Stale admitted pipeline: ${entry}`, row.pipeline, checkpoint008.get(entry).pipeline);
check('Stale snapshot pipeline totals', counts(oldAdmitted), {ordinary: 303, adapted: 319, union: 622});

const v10Scopes = ['apollo-api-v10', 'apollo-common-v10', 'apollo-runtime-v10', 'client-values-v10', 'events-payload-v10', 'hud-editor-v10', 'hud-modules-v10', 'input-controls-v10', 'lifecycle-settings-v10', 'render-resource-v10'];
const v11Scopes = fs.readdirSync(absolute(base), {withFileTypes: true}).filter(e => e.isDirectory() && /(?:^|-)v11(?:-retry)?$/.test(e.name)).map(e => e.name).sort();
const candidates = [];
const proposalUnion = new Map();
const historicalV10ProposalUnion = new Set();
for (const scope of [...v10Scopes, ...v11Scopes]) {
  const dir = `${base}/${scope}`;
  const manifestPath = `${dir}/accepted-classes.json`;
  const hasManifest = exists(manifestPath);
  const resultPath = [`${dir}/result.json`, `${dir}/RESULT.json`].find(p => exists(p)) || null;
  const inventoryPath = [`${dir}/inventory.json`, `${dir}/terminal-inventory.json`].find(p => exists(p)) || null;
  const result = resultPath ? readJson(resultPath) : null;
  const data = hasManifest ? readJson(manifestPath) : null;
  const parsed = data ? rowsOf(data, manifestPath) : {entries: new Map(), aliases: []};
  const entries = sort(parsed.entries.keys());
  const roots = new Set(entries.map(ownerOf));
  const overlap = entries.filter(entry => admittedSet.has(entry));
  const unadmitted = entries.filter(entry => !admittedSet.has(entry));
  const ownerOverlap = sort([...roots].filter(owner => admittedRoots.has(owner)));
  const binding = data ? inventoryBinding(manifestPath, inventoryPath) : {status: 'NO_ACCEPTED_CLASS_MANIFEST'};
  if (scope.endsWith('-v10')) for (const entry of entries) historicalV10ProposalUnion.add(entry);
  for (const [entry, row] of parsed.entries) {
    const value = proposalUnion.get(entry) || {entry, pipeline: row.pipeline, scopes: []};
    if (value.pipeline && row.pipeline) check(`Proposal/admission classification: ${scope}: ${entry}`, value.pipeline, row.pipeline);
    if (admitted.has(entry)) check(`Admitted proposal classification: ${scope}: ${entry}`, row.pipeline, admitted.get(entry).pipeline);
    value.scopes.push(scope);
    proposalUnion.set(entry, value);
  }
  const summary = result && Object.fromEntries(Object.entries(result).filter(([k, v]) => v === null || ['string', 'number', 'boolean'].includes(typeof v)));
  candidates.push({scope, campaign: scope.endsWith('-v10') ? 'v10' : 'v11', manifest: data ? pins.get(manifestPath) : null,
    saved_manifest_status: data?.status ?? null, saved_reason: data?.reason ?? data?.emptyReason ?? result?.blocker ?? result?.reason ?? result?.attemptOutcome ?? null,
    saved_result: resultPath ? pins.get(resultPath) : null, saved_result_scalars: summary,
    inventory: inventoryPath ? (readBytes(inventoryPath), pins.get(inventoryPath)) : null,
    manifest_inventory_binding: binding, direct_class_rows: entries.length, duplicate_alias_rows: parsed.aliases,
    admitted_overlap_count: overlap.length, disjoint_unadmitted_count: unadmitted.length,
    source_owner_root_count: roots.size, owner_overlap_with_admitted_count: ownerOverlap.length,
    entries, admitted_overlap_entries: overlap, disjoint_unadmitted_entries: unadmitted, owner_overlap_with_admitted: ownerOverlap,
    disposition: !data ? 'UNRESOLVED_MISSING_IDENTITY_MANIFEST' : !entries.length ? 'ZERO_DIRECT_CLAIMS_NOT_AVAILABILITY_PROOF' : unadmitted.length ? 'RESERVED_UNADMITTED_DO_NOT_RELEASE' : 'ALL_DIRECT_CLAIMS_ALREADY_ADMITTED',
    qualification: 'Saved worker status may predate coordinator admission. Only direct class rows are candidate claims; attempted/emitted/expected closure arrays are not admissions. No compiler, verifier, transformation or full seal rerun.'});
}
const oldProposalSet = new Set(old.unadmitted_v10_proposal_entries.map(row => row.entry));
const reconstructOldProposals = new Set([...historicalV10ProposalUnion].filter(entry => !checkpoint008.has(entry)));
check('Stale proposal-only identity set independently reconstructed', sort(oldProposalSet), sort(reconstructOldProposals));
check('Stale proposal-only count', oldProposalSet.size, 43);
for (const row of old.unadmitted_v10_proposal_entries) {
  const currentScopes = proposalUnion.get(row.entry)?.scopes.filter(scope => v10Scopes.includes(scope)) || [];
  check(`Stale proposal scope provenance: ${row.entry}`, sort(row.scopes), sort(currentScopes));
}
const pending = [...proposalUnion.values()].filter(row => !admittedSet.has(row.entry)).sort((a, b) => a.entry.localeCompare(b.entry));
check('Remaining proposal-only identities', pending.length, 9);
check('Remaining unadmitted proposal scopes', sort(new Set(pending.flatMap(row => row.scopes))), ['apollo-api-v10']);
const reservedSet = new Set([...admittedSet, ...pending.map(row => row.entry)]);
const oldReservedSet = new Set([...oldAdmitted.keys(), ...oldProposalSet]);
const reservedRoots = new Set([...reservedSet].map(ownerOf));
check('Stale reserved owner roots independently reconstructed', old.reserved_source_owner_roots, sort(new Set([...oldReservedSet].map(ownerOf))));
check('Current admitted plus pending exact reservation union', reservedSet.size, 672);
const oldVsNew = compareSets(oldReservedSet, admittedSet);
const consumed = sort([...oldProposalSet].filter(entry => admittedSet.has(entry)));
check('Old pending reservations consumed by admissions', consumed.length, 34);
check('New admitted identities absent from stale reservation union', oldVsNew.right_only_count, 7);
check('All stale exact reservations retained conservatively', [...oldReservedSet].filter(entry => !reservedSet.has(entry)), []);
const apiReviewPath = `${base}/review-apollo-api-v10-independent/REPORT.md`;
const apiPinsPath = `${base}/review-apollo-api-v10-independent/evidence-pins.json`;
readBytes(apiReviewPath);
const apiReviewPins = readJson(apiPinsPath);
const apiReservedOwners = sort(new Set(pending.map(row => ownerOf(row.entry))));
check('Nine API candidates are disjoint from admitted source owners', apiReservedOwners.filter(owner => admittedRoots.has(owner)), []);
check('API reviewer and current reservation owner agreement', sort(apiReviewPins.reservation_and_ledger.reserved_owners), apiReservedOwners);
check('API reviewer complete claimed identity closure', sort(apiReviewPins.claimed_source_units.flatMap(row => row.closure)), pending.map(row => row.entry).sort());
for (const pin of apiReviewPins.strict_reports) readBytes(pin.path, pin.sha256);

// The historical apollo-api-v9 zero-contribution is distinct from the nine-class v10 API claim.
const historicalApiZero = `${base}/coordinator-admissions-v9/zero-admission-blocks/apollo-api-v9-accepted-classes.json`;
check('Historical Apollo API v9 admitted contribution remains zero', rowsOf(readJson(historicalApiZero), historicalApiZero).entries.size, 0);
const jarPath = 'lunar-original.jar';
readBytes(jarPath, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const verifierPath = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
readBytes(verifierPath, old.verifier.sha256);

const missingCases = candidates.filter(row => !row.manifest).map(row => ({scope: row.scope, case: row.saved_result ? 'MISSING_IDENTITY_MANIFEST_SAVED_RESULT_PRESENT' : 'NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT',
  missing_path: `${base}/${row.scope}/accepted-classes.json`, saved_result: row.saved_result, inventory: row.inventory,
  saved_status: row.saved_result_scalars?.status ?? null,
  action: 'Keep the assignment unresolved; coordinator must obtain or explicitly close the terminal identity handoff. Do not derive source availability from its absence.'}));
const bindingCases = candidates.filter(row => row.manifest && row.manifest_inventory_binding.status !== 'MANIFEST_HASH_AND_LENGTH_MATCH').map(row => ({scope: row.scope, case: 'MANIFEST_SEAL_BINDING_UNRESOLVED', ...row.manifest_inventory_binding}));
const inputDriftCases = staleInputObservations.filter(row => !row.unchanged);
const unresolved = {schema: 'task42-unresolved-reservation-cases-v1',
  pending_api: {case: 'NINE_RESERVED_UNADMITTED_API_IDENTITIES', scope: 'apollo-api-v10', claimed_ordinary: 0, claimed_adapted: 9, complete_source_owner_roots: apiReservedOwners,
    entries: pending.map(row => row.entry), admitted_overlap_count: 0, admitted_owner_overlap_count: 0,
    reservation_state: 'RETAINED_PENDING_COORDINATOR_CONSUMPTION_OR_EXPLICIT_RELEASE',
    proof_integrity_blocker: 'Saved independent audit reports all nine durable raw-emission entries disagree with h1 compiler-output inventory; adapted 9/9 structural matches do not cure the raw-stage evidence inconsistency.',
    blocker_evidence: [pins.get(apiReviewPath), pins.get(apiPinsPath)], blocker_rechecked_here: false,
    tasks: {repair: 'task43', seal_audit: 'task44', task42: 'Exact identity/owner disjointness and conservative reservation only'},
    next_action: 'Tasks 43/44 must produce and audit a corrected separately owned raw-stage package. Coordinator must review evidence and consume/release the existing reservation. No partial-owner promotion.'},
  historical_api_v9: {path: historicalApiZero, new_admitted_classes: 0, qualification: 'Historical v9 zero-admission block is not the v10 proposal containing nine classes.'},
  missing_terminal_handoffs: missingCases, manifest_binding_cases: bindingCases,
  stale_input_drift: inputDriftCases,
  later_admission_observed: laterLedgerObserved,
  zero_claim_scopes: candidates.filter(row => row.manifest && !row.direct_class_rows).map(row => ({scope: row.scope, status: row.saved_manifest_status, reason: row.saved_reason})),
  qualification: 'Missing/zero claim manifests do not expose an exhaustive set of attempted or active source reservations. This snapshot preserves all known exact entry and owner-root exclusions but cannot authorize selection from an unfinished assignment.'};

const baseline = {...counts(admitted), whole_client_readiness: 'UNKNOWN'};
const candidateClassification = {examined_scopes: candidates.length, v10_scopes: v10Scopes.length, v11_scopes: v11Scopes.length,
  positive_claim_scopes: candidates.filter(row => row.direct_class_rows > 0).length,
  all_claims_already_admitted_scopes: candidates.filter(row => row.disposition === 'ALL_DIRECT_CLAIMS_ALREADY_ADMITTED').length,
  unadmitted_claim_scopes: candidates.filter(row => row.disposition === 'RESERVED_UNADMITTED_DO_NOT_RELEASE').length,
  zero_claim_manifest_scopes: candidates.filter(row => row.manifest && row.direct_class_rows === 0).length,
  missing_identity_manifest_scopes: missingCases.length, binding_unresolved_scopes: bindingCases.length};
const comparison = {schema: 'task42-reservation-overlap-disjoint-v1', baseline: counts(admitted), v9_baseline: v9Baseline,
  admitted_since_v9: compareSets(v9EntrySet, admittedSet),
  ordinary_adapted_disjoint: true, v10_admission_contribution_overlaps: v10Checkpoints.map(row => ({scope: row.scope, overlap: row.overlap_count, added: row.added})),
  stale_snapshot: pins.get(oldPath), stale_baseline: old.baseline, stale_reserved_entries: oldReservedSet.size,
  stale_reserved_vs_current_admitted: oldVsNew,
  stale_proposals_now_admitted: {count: consumed.length, entries: consumed},
  stale_proposals_still_unadmitted: {count: pending.length, entries: pending.map(row => row.entry)},
  pending_vs_admitted: compareSets(new Set(pending.map(row => row.entry)), admittedSet),
  stale_vs_refreshed_reservations: compareSets(oldReservedSet, reservedSet),
  stale_vs_refreshed_owner_roots: compareSets(new Set(old.reserved_source_owner_roots), reservedRoots),
  refreshed_reserved_entries: reservedSet.size, refreshed_owner_roots: reservedRoots.size,
  candidate_classification: candidateClassification,
  qualification: 'Disjointness is an independently computed identity/owner set fact, not admission, proof-integrity repair, runtime proof or permission to reuse an active assignment.'};

// Fail closed if any input changes while accounting is in progress.
for (const pin of [...pins.values()]) check(`Final unchanged input: ${pin.path}`, currentPin(pin.path), pin);
for (const observation of observations) check(`Final existence observation: ${observation.path}`, fs.existsSync(absolute(observation.path)), observation.present);
const v11ScopesAfter = fs.readdirSync(absolute(base), {withFileTypes: true}).filter(e => e.isDirectory() && /(?:^|-)v11(?:-retry)?$/.test(e.name)).map(e => e.name).sort();
check('No v11 candidate directory discovery drift', v11ScopesAfter, v11Scopes);
check('Node executable unchanged during audit', digest(fs.readFileSync(process.execPath)), nodeExecutable.sha256);
finalRecheck = true;
const end = new Date().toISOString();
const inputList = [...pins.values()].sort((a, b) => a.path.localeCompare(b.path));

writeJson('admitted-identities.json', {schema: 'task42-independently-reconstructed-admitted-identities-v1', baseline, v9_baseline: v9Baseline,
  v9_checkpoints: checkpoints, v10_checkpoints: v10Checkpoints, classes: [...admitted.values()].sort((a, b) => a.entry.localeCompare(b.entry)),
  qualification: 'Reconstructed from sealed baseline and explicitly admitted contribution manifests; no new recovery or admission.'});
writeJson('reserved-inputs-refreshed.json', {schema: 'task42-owned-refreshed-owner-reservations-v1',
  status: 'OWNED_REFRESH_FOR_COORDINATOR_REVIEW_NOT_SHARED_POLICY', generated_at: end,
  baseline, admission_boundary: pins.get(previousLedger), admitted_entries: [...admitted.values()].sort((a, b) => a.entry.localeCompare(b.entry)),
  unadmitted_proposal_entries: pending, proposal_only_count: pending.length, reserved_entry_count: reservedSet.size,
  reserved_source_owner_roots: sort(reservedRoots), stale_snapshot: pins.get(oldPath),
  original_jar: pins.get(jarPath), verifier: {...pins.get(verifierPath), policy: 'resolved-class-structure-v1', executed: false},
  pinned_inputs: inputList, unresolved_cases: `${owned}/unresolved-cases.json`,
  qualification: 'Preserve every listed owner root and all nested $ classes. Nine API claims remain reserved. No reservation release, new admission or shared snapshot change. Missing terminal handoffs remain unresolved. Recheck input pins and admission boundary before source selection.'});
writeJson('overlap-disjoint.json', comparison);
writeJson('candidate-comparison.json', {schema: 'task42-remaining-candidate-comparison-v1', summary: candidateClassification, discovery: {directory: base, v10_scopes: v10Scopes, v11_directories: v11Scopes}, candidates,
  qualification: 'Root manifest/result accounting only, not full evidence/seal audit or a scan of active source/build trees. No task43/task44 work was read.'});
writeJson('unresolved-cases.json', unresolved);
writeJson('input-hashes.json', {schema: 'task42-input-hashes-v1', algorithm: 'SHA-256', files: inputList, existence_observations: observations,
  stale_snapshot_pinned_input_observations: staleInputObservations,
  current_audit_inputs_rechecked_unchanged: finalRecheck, node: nodeExecutable,
  qualification: 'Pins created by this audit precede its semantic processing and were rechecked at completion. Earlier orientation reads occurred before these pins; no retrospective first-read or historical execution protection is claimed.'});

const changedFiles = [...outputNames, 'audit.cjs'].map(name => `${owned}/${name}`).sort();
const commands = [
  {command: "PowerShell here-string | python -", purpose: 'Initial read-only schema probe', exit: 1, outcome: 'Windows Store Python alias unavailable; no repository files written.'},
  {command: "PowerShell here-string | node", purpose: 'Read-only admission totals and manifest schemas', exit: 1, outcome: 'Printed admission 001-016 data; stopped at absent historical apollo-api-v9/accepted-classes.json. Actual zero-admission path was then inspected.'},
  {command: "PowerShell here-string | node", purpose: 'Read-only v9 baseline, stale reservations, v10 common and candidate-manifest summary', exit: 0},
  {command: "PowerShell here-string | node", purpose: 'Read-only bounded v11 root filename/result summary', exit: 0},
  {command: "PowerShell here-string | node", purpose: 'Read-only contribution schema and source-owner samples', exit: 0},
  {command: "PowerShell here-string | node", purpose: 'Read-only terminal inventory schemas and saved API audit pins', exit: 0},
  {command: `node ${owned}/audit.cjs`, purpose: 'Build owned identity/accounting snapshot; built-in output verification runs before successful exit', expected_exit: 0},
  {command: `node ${owned}/audit.cjs --verify`, purpose: 'Separate read-only final artifact/input verification', expected_exit: 0, qualification: 'Planned command; completion is confirmed only by its separately returned tool result.'}
];
const result = {schema: 'task42-reservation-refresh-result-v1', task: 42, owned_directory: owned,
  status: 'REFRESH_COMPLETE_API_NINE_RESERVED_TERMINAL_GAPS_EXPLICIT', started_at: start, completed_at: end,
  baseline, v9_baseline: v9Baseline, v10_admissions_reconstructed: 16, admitted_contribution_duplicates: 0,
  added_by_this_task: {ordinary: 0, adapted: 0, union: 0}, new_proof: 'Independent current admitted identity/classification reconstruction, append-only link/hash checks, proposal reconciliation and exact owner-root set comparison.',
  stale_snapshot: {admitted: 622, pending_proposal_entries: 43, reserved_entries: oldReservedSet.size, owner_roots: old.reserved_source_owner_roots.length},
  refreshed_snapshot: {admitted: admitted.size, pending_proposal_entries: pending.length, reserved_entries: reservedSet.size, owner_roots: reservedRoots.size},
  stale_proposals_now_admitted: consumed.length, admitted_outside_stale_reservations: oldVsNew.right_only_count,
  candidate_summary: candidateClassification, unresolved: {api_class_identities: pending.length, api_source_owner_roots: apiReservedOwners.length,
    missing_terminal_identity_manifests: missingCases.map(row => row.scope), manifest_binding_cases: bindingCases.map(row => row.scope), stale_input_drift_count: inputDriftCases.length, later_admission_observed: laterLedgerObserved},
  validations: {status: 'PASS', checks: checks.length, inputs_rechecked_unchanged: finalRecheck, checks_detail: checks,
    owned_output_verification: 'Run in-process after terminal inventory; separate --verify read-back command also provided.'},
  execution_boundaries: {network: 0, target_execution: 0, compilers: 0, java_or_javap: 0, verifier_execution: 0, transforms: 0, nested_agents: 0, git_operations: 0,
    shared_edits: 0, admissions: 0, reservation_releases: 0, task43_or_task44_tree_reads: 0},
  exact_changed_files: changedFiles, commands,
  evidence: {admitted_identities: `${owned}/admitted-identities.json`, refreshed_reservations: `${owned}/reserved-inputs-refreshed.json`, overlap_disjoint: `${owned}/overlap-disjoint.json`, candidates: `${owned}/candidate-comparison.json`, unresolved_cases: `${owned}/unresolved-cases.json`, inputs: `${owned}/input-hashes.json`, report: `${owned}/REPORT.md`},
  limitations: ['This owned snapshot is reviewable evidence, not a shared coordinator reservation release or an admission.',
    'Task43 owns API raw-stage repair; task44 owns the seal audit. Saved API blockers were retained, not re-audited here.',
    'Zero/missing direct manifests do not prove source availability or exhaustive active owner coverage.',
    'Class structure and counts do not establish source-text identity, runtime behavior, JVM verification, standalone buildability or whole-client readiness.',
    'Any later admission/input drift requires another refresh. Earlier exploratory read failures are retained in commands.'],
  next_action: 'Coordinator may review/consume this exact owned snapshot; keep API five-owner/nine-entry reservations until tasks43/44 and independent admission review finish. Obtain explicit closure for the listed missing terminal identity handoffs.'};

const positiveRows = candidates.filter(row => row.direct_class_rows).map(row => `| ${row.scope} | ${row.direct_class_rows} | ${row.admitted_overlap_count} | ${row.disjoint_unadmitted_count} |`).join('\n');
const apiLines = pending.map(row => `- \`${row.entry}\``).join('\n');
const missingLines = missingCases.map(row => `- \`${row.scope}\`: ${row.case}; ${row.saved_status || 'no saved result status'}.`).join('\n');
const bindingLines = bindingCases.map(row => `- \`${row.scope}\`: ${row.status}.`).join('\n');
const report = `# Task 42 — owned reservation refresh\n\n` +
  `Status: **${result.status}**. The independently reconstructed admitted baseline is **663 identities: 331 ordinary and 332 adapted**. This task adds **0 identities** and changes no admission or shared reservation file. Whole-client readiness remains **UNKNOWN**.\n\n` +
  `## Reconstruction and set findings\n\n` +
  `The sealed cycle-index-v8 class index supplies 502 identities (279 ordinary, 223 adapted). All eight cumulative v9 checkpoints reconstruct to 598 (286 ordinary, 312 adapted), checking previous-ledger links, baseline hashes, append-only contribution prefixes and each contribution's terminal manifest binding. V10 admissions 001–016 add 65 distinct identities (45 ordinary, 20 adapted). Every previous-ledger digest/available byte length, contribution digest, contribution classification/count and current total was checked. Every contribution has zero overlap with the prior admitted set; the ordinary/adapted sets are disjoint. Identity rows and provenance are in \`admitted-identities.json\`.\n\n` +
  `The stale v11 snapshot is still the exact SHA-256-pinned 622-admitted/43-proposal snapshot ending at admission 008. Its admitted identity set equals the independently rebuilt checkpoint 008, and its 43 proposal-only entries reconstruct from the same ten terminal v10 manifests. ${inputDriftCases.length} of its ${staleInputObservations.length} pinned inputs show current drift.\n\n` +
  `| Comparison | Count |\n| --- | ---: |\n| Stale admitted identities | 622 |\n| Current admitted identities | 663 |\n| Admitted since stale checkpoint | 41 |\n| Old proposal reservations now admitted | 34 |\n| Old proposal reservations still pending | 9 |\n| Current admissions absent from stale exact reservations | 7 |\n| Stale exact reservations | ${oldReservedSet.size} |\n| Stale reservations intersect current admitted set | ${oldVsNew.overlap_count} |\n| Refreshed exact reservations (663 admitted + 9 pending) | ${reservedSet.size} |\n| Stale / refreshed source-owner roots | ${old.reserved_source_owner_roots.length} / ${reservedRoots.size} |\n\n` +
  `All old exact reservations and owner roots are retained. The seven newly represented reservations are the already admitted v11 retry contributions: network-protocol four, input-controls one, render-resource one and client-values one. The 34 old pending reservations consumed by later admissions are apollo-runtime-v10 one, client-values-v10 five, render-resource-v10 seventeen and events-payload-v10 eleven. \`overlap-disjoint.json\` contains exact intersection/difference lists, per-admission zero-overlap results and root comparisons.\n\n` +
  `## Positive candidate manifests\n\n| Scope | Direct claims | Already admitted overlap | Disjoint, unadmitted |\n| --- | ---: | ---: | ---: |\n${positiveRows}\n\n` +
  `Worker-level PENDING statuses are historical claims; their coordinator admission links determine current membership. In particular, all eleven events-payload-v10 identities are admitted by admission 016, not remaining gains. Across ${candidateClassification.examined_scopes} bounded v10/v11 scopes, ${candidateClassification.zero_claim_manifest_scopes} have zero direct claims and ${missingCases.length} have no accepted-class manifest. No attempted/emitted/expected closure was counted as accepted.\n\n` +
  `## Exact unresolved API reservation\n\n` +
  `The only positive unadmitted proposal is **apollo-api-v10: nine adapted claims in five source owners**, with **0 exact identity overlap and 0 owner-root overlap** against the 663 admitted identities. These are reservations, not additions or released work. The shorthand “API nine” refers to this nine-class v10 proposal; the historical apollo-api-v9 contribution remains a distinct zero-admission block. The exact reserved entries are:\n\n${apiLines}\n\n` +
  `The five source owners are BodyOptions, CloakOptions, CosmeticOptions, HatOptions and PetOptions under \`com/lunarclient/apollo/module/cosmetic/options/\`. Preserve all nested classes. The independently recomputed absence of admitted overlap resolves only the set question: task 42 does not consume or release their reservation.\n\n` +
  `The saved independent API audit reports a raw-stage integrity discrepancy for all nine durable raw-emission entries versus the h1 compiler-output inventory, while the saved adapted full-scope strict result is 9 MATCH / 0 MISMATCH / 0 UNRESOLVED. The saved raw result is 5 MATCH / 4 MISMATCH. This audit and its evidence-pins file were pinned here; the three saved strict-report file hashes were checked against that review. Raw/adapted archive byte/seal auditing was deliberately not repeated: task 43 owns the repair and task 44 the seal audit. A complete corrected, separately owned package and coordinator review remain prerequisites. No partial source-owner admission is recommended.\n\n` +
  `## Other unresolved terminal cases\n\n${missingLines || 'None.'}\n\n` +
  `Manifest seal-binding limitations, distinct from missing identity manifests:\n\n${bindingLines || 'None: every existing accepted-class manifest has a matching inventory row.'}\n\n` +
  `For missing/zero manifests, do not infer that attempted or active source owners are available. The exact file-presence observations, saved root statuses, failure reasons and next actions are retained in \`candidate-comparison.json\` and \`unresolved-cases.json\`. This is bounded root-manifest accounting, not an exhaustive active-work reservation registry.\n\n` +
  `## Inputs, commands and validation\n\n` +
  `All ${inputList.length} input files have current SHA-256 and byte lengths in \`input-hashes.json\` and were re-read unchanged before publication. Input pins include all chain/contribution manifests, relevant terminal inventories/results, the stale snapshot/generator, saved API review/report files, the original JAR and verifier source. Existence observations were also rechecked, and v11 root-directory discovery was stable. The owned script is pinned as an input. Earlier orientation reads preceded these pins; no historical timing protection is claimed.\n\n` +
  `- Original JAR: \`${pins.get(jarPath).sha256}\`.\n- Current verifier source: \`${pins.get(verifierPath).sha256}\`; policy \`resolved-class-structure-v1\`; never invoked.\n- Stale snapshot: \`${pins.get(oldPath).sha256}\`.\n- Admission 016: \`${pins.get(previousLedger).sha256}\`.\n- Node: ${nodeExecutable.version}; executable SHA-256 \`${nodeExecutable.sha256}\`.\n\n` +
  `Actual exploratory shell commands were five offline PowerShell here-strings piped to \`node\` plus one piped to \`python -\`. The Python alias failed (exit 1); the first Node probe stopped at a nonexistent historical API manifest after printing the requested ledger data (exit 1); four subsequent Node probes exited 0. These probes only read bounded repository metadata. Exact purposes and outcomes are in \`result.json\`. No Python dependency was installed.\n\n` +
  `Reproduction commands from the repository root:\n\n\`\`\`powershell\nnode ${owned}/audit.cjs\nnode ${owned}/audit.cjs --verify\n\`\`\`\n\n` +
  `Creation refuses existing outputs rather than overwriting a completed attempt; use a new owned attempt directory for another generation. The generator performs ${checks.length} assertion checks and verifies its complete owned inventory/input hashes before successful exit. The second command is a separate read-only verification; its actual tool result confirms completion, rather than a manufactured future receipt. \`inventory.json\` is the last durable write and binds every owned artifact except itself.\n\n` +
  `No compiler, java/javap, adapter, strict verifier, target/client/native code, network, nested agent, Git, admission or shared edit was run. No task43/task44 output was inspected. No new class-recovery proof was obtained; the new proof is independent identity reconstruction and set/hash reconciliation only. Source-text identity, runtime equivalence, JVM verification, standalone buildability and whole-client readiness remain unproved.\n\n` +
  `## Exact changed files and next action\n\n${changedFiles.map(p => `- \`${p}\``).join('\n')}\n\n` +
  `Coordinator can review this owned refreshed snapshot without modifying the stale shared evidence. Preserve the nine API identities and their five whole-owner reservations pending tasks 43/44 and coordinator admission. Obtain or explicitly close missing terminal handoffs before treating their owner domains as available. Refresh again if an input pin or admission boundary changes.\n`;
fs.writeFileSync(path.join(__dirname, 'REPORT.md'), report, {flag: 'wx'});
writeJson('result.json', result);
const inventoryFiles = fs.readdirSync(__dirname).filter(name => name !== 'inventory.json').map(name => currentPin(`${owned}/${name}`)).sort((a, b) => a.path.localeCompare(b.path));
writeJson('inventory.json', {schema: 'task42-owned-terminal-inventory-v1', excludes_only: `${owned}/inventory.json`, files: inventoryFiles,
  qualification: 'Owned task42 artifact integrity/completeness only; no candidate admission or task44 seal claim.'});
console.log(JSON.stringify({status: 'OWNED_REFRESH_WRITTEN_AND_VERIFIED', output: owned, validation: verifyOutputs(), candidate_summary: candidateClassification, checks: checks.length}, null, 2));
