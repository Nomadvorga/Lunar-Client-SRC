'use strict';

// Independent, read-only reconstruction of the source admission chain and the
// proposal's input evidence. Writes only beneath this task-owned directory.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');

const task = __dirname;
const root = path.resolve(task, '../../..');
const outDir = path.join(task, 'evidence');
const readBytes = relative => fs.readFileSync(path.resolve(root, relative));
const readJson = relative => JSON.parse(readBytes(relative).toString('utf8').replace(/^\uFEFF/, ''));
const hashBytes = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const hashFile = relative => hashBytes(readBytes(relative));
const pin = relative => {
  const bytes = readBytes(relative);
  return {path: relative, bytes: bytes.length, sha256: hashBytes(bytes)};
};
const fail = message => { throw new Error(message); };
const assert = (condition, message) => { if (!condition) fail(message); };
const writeJson = (name, value) => fs.writeFileSync(path.join(outDir, name), `${JSON.stringify(value, null, 2)}\n`, 'utf8');

const owners = [
  'com/lunarclient/apollo/beam/v1/ResetBeaconBeamsMessageOrBuilder',
  'com/lunarclient/apollo/border/v1/ResetBordersMessageOrBuilder',
  'com/lunarclient/apollo/hologram/v1/ResetHologramsMessageOrBuilder',
  'com/lunarclient/apollo/nametag/v1/ResetNametagsMessageOrBuilder',
  'com/lunarclient/apollo/vignette/v1/ResetVignetteMessageOrBuilder'
];
const entries = owners.map(owner => `${owner}.class`);
const upstream = 'decompiled/agent45-wave3/13-world-render-batch';
const admissionDir = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const rowsOf = manifest => {
  for (const key of ['classes', 'accepted', 'entries', 'rows', 'ordinary', 'adapted']) {
    if (Array.isArray(manifest[key])) return manifest[key];
  }
  const archived = manifest.archive;
  if (archived) return [...(Array.isArray(archived.members) ? archived.members : []), ...(Array.isArray(archived.entries) ? archived.entries : [])];
  return [];
};
const entryOf = row => row && (typeof row.entry === 'string' ? row.entry : row.originalEntry);
const seen = new Map();
const appendRows = (rows, provenance, declared) => {
  const names = new Set();
  for (const row of rows) {
    const entry = entryOf(row);
    if (typeof entry !== 'string' || !entry.endsWith('.class')) continue;
    names.add(entry);
  }
  const overlaps = [];
  for (const entry of names) {
    if (seen.has(entry)) overlaps.push(entry);
    else seen.set(entry, provenance);
  }
  return {uniqueRows: names.size, added: names.size - overlaps.length, overlaps, declared};
};

const cyclePath = 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const cycleIndex = readJson(cyclePath);
assert(Array.isArray(cycleIndex.classes), 'cycle-index-v8 classes missing');
const cycleEntries = new Set(cycleIndex.classes.map(row => row.entry).filter(entry => typeof entry === 'string' && entry.endsWith('.class')));
assert(cycleEntries.size === cycleIndex.summary.baseline_union + cycleIndex.summary.new_union, 'cycle-index class count does not match declared union');
for (const entry of cycleEntries) seen.set(entry, cyclePath);

const v9Path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const v9 = readJson(v9Path);
const v9Contributions = [];
for (const contribution of v9.contributions) {
  const manifestPath = contribution.path;
  const manifest = readJson(manifestPath);
  const declared = contribution.new_union ?? (contribution.new_ordinary + contribution.new_adapted);
  const delta = appendRows(rowsOf(manifest), manifestPath, declared);
  v9Contributions.push({admission: 'v9-008', manifest: pin(manifestPath), ...delta});
  assert(delta.overlaps.length === 0 && delta.added === declared, `v9 contribution mismatch: ${manifestPath}`);
}
assert(seen.size === v9.current.union && seen.size === 598, 'v9 union mismatch');

const admissionRecords = [];
let expectedPreviousPath = v9Path;
let expectedPreviousHash = hashFile(v9Path);
let priorCounts = v9.current;
for (let i = 1; i <= 21; i++) {
  const ledgerPath = `${admissionDir}/admissions-${String(i).padStart(3, '0')}.json`;
  const ledger = readJson(ledgerPath);
  const ledgerPin = pin(ledgerPath);
  assert(ledger.previous && ledger.previous.path === expectedPreviousPath, `admission previous path mismatch at ${ledgerPath}`);
  assert(ledger.previous.sha256 === expectedPreviousHash, `admission previous hash mismatch at ${ledgerPath}`);
  assert(ledger.previous.union === priorCounts.union && ledger.previous.ordinary === priorCounts.ordinary && ledger.previous.adapted === priorCounts.adapted,
    `admission previous count mismatch at ${ledgerPath}`);
  const contributionPath = ledger.contribution.path;
  const contributionManifest = readJson(contributionPath);
  const declared = ledger.contribution.new_union ?? (ledger.contribution.new_ordinary + ledger.contribution.new_adapted);
  const delta = appendRows(rowsOf(contributionManifest), contributionPath, declared);
  const contributionPin = pin(contributionPath);
  assert(delta.overlaps.length === 0 && delta.added === declared, `admission contribution mismatch at ${ledgerPath}`);
  assert(ledger.current.union === seen.size, `admission cumulative count mismatch at ${ledgerPath}`);
  assert(ledger.current.ordinary + ledger.current.adapted === ledger.current.union, `admission pipeline sum mismatch at ${ledgerPath}`);
  admissionRecords.push({
    admission: ledgerPath,
    admissionPin: ledgerPin,
    previous: {path: expectedPreviousPath, sha256: expectedPreviousHash, counts: priorCounts},
    contribution: {manifest: contributionPin, declaredOrdinary: ledger.contribution.new_ordinary, declaredAdapted: ledger.contribution.new_adapted, ...delta},
    current: ledger.current
  });
  expectedPreviousPath = ledgerPath;
  expectedPreviousHash = ledgerPin.sha256;
  priorCounts = ledger.current;
}
assert(priorCounts.ordinary === 359 && priorCounts.adapted === 346 && priorCounts.union === 705 && seen.size === 705,
  'admissions-021 terminal counts do not reconcile to 705');

const admission021Path = 'decompiled/agent45-wave3/coordinator-admission-021/accepted-classes.json';
const admission021 = readJson(admission021Path);
assert(admission021.new_ordinary === 23 && admission021.new_adapted === 0 && admission021.classes.length === 23,
  'admission-021 contribution summary mismatch');

const reservations = [
  {
    role: 'cycle-v11 snapshot (predates admission-021)',
    path: 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
    manifest: readJson('decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'),
    admittedKey: 'admitted_entries', pendingKey: 'unadmitted_v10_proposal_entries', rootsKey: 'reserved_source_owner_roots'
  },
  {
    role: 'wave2 refreshed snapshot (predates admission-021)',
    path: 'decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json',
    manifest: readJson('decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json'),
    admittedKey: 'admitted_entries', pendingKey: 'unadmitted_proposal_entries', rootsKey: 'reserved_source_owner_roots'
  }
];
const ledgerFinal = readJson(`${upstream}/evidence/identity-ledger-final.json`);
const selected = owners.map(owner => {
  const entry = `${owner}.class`;
  const row = {owner, entry, in705: seen.has(entry), admission021Direct: admission021.classes.some(item => item.entry === entry)};
  for (const reservation of reservations) {
    const record = reservation.manifest;
    row[reservation.role] = {
      exactAdmittedEntry: record[reservation.admittedKey].some(item => item.entry === entry),
      exactPendingEntry: record[reservation.pendingKey].some(item => item.entry === entry),
      exactReservedOwner: record[reservation.rootsKey].includes(owner),
      ancestorOrDescendantReservedOwner: record[reservation.rootsKey].some(root => root !== owner && (owner.startsWith(`${root}/`) || root.startsWith(`${owner}/`)))
    };
  }
  row.upstreamPriorReferenceReservation = ledgerFinal.reservedReferenceEntries.some(item => item.entry === entry);
  return row;
});
assert(selected.every(row => !row.in705 && !row.admission021Direct && !row.upstreamPriorReferenceReservation), 'candidate admission overlap detected');
assert(selected.every(row => Object.values(row).filter(value => value && typeof value === 'object').every(snapshot =>
  !snapshot.exactAdmittedEntry && !snapshot.exactPendingEntry && !snapshot.exactReservedOwner && !snapshot.ancestorOrDescendantReservedOwner)),
'candidate reservation overlap detected');

const sourceInventoryPath = `${upstream}/evidence/source-inventory-final.json`;
const sourceInventory = readJson(sourceInventoryPath);
const sources = sourceInventory.sourceUnits.map(unit => {
  const readablePath = `${upstream}/${unit.readablePath}`;
  const rawPath = `${upstream}/${unit.rawPath}`;
  const readable = readBytes(readablePath);
  const raw = readBytes(rawPath);
  assert(readable.length === unit.readableBytes && hashBytes(readable) === unit.readableSha256, `readable source pin mismatch: ${unit.owner}`);
  assert(raw.length === unit.rawBytes && hashBytes(raw) === unit.rawSha256, `raw source pin mismatch: ${unit.owner}`);
  assert(readable.equals(raw) && unit.readableRawIdentical === true, `readable/raw source mismatch: ${unit.owner}`);
  return {owner: unit.owner, readable: pin(readablePath), raw: pin(rawPath), byteIdentical: true, claimedClosure: unit.closureEntries};
});
assert(sources.length === 5 && sources.every(row => owners.includes(row.owner)), 'source manifest does not match the five selected owners');

const proposalPath = `${upstream}/result.json`;
const proposal = readJson(proposalPath);
assert(proposal.scope.adapted === 5 && proposal.scope.ordinary === 0 && proposal.qualified.length === 5, 'upstream classification/count mismatch');
for (const item of proposal.qualified) {
  assert(item.pipeline === 'adapted' && owners.includes(item.owner), `unexpected proposal row: ${item.owner}`);
  assert(item.closure.length === 1 && item.closure[0] === `${item.owner}.class`, `unexpected owner closure: ${item.owner}`);
}
assert(Array.isArray(proposal.compilation.sourcePatches) && proposal.compilation.sourcePatches.length === 0,
  'proposal unexpectedly records source patches');

const provenance = {
  schema: 'agent30-world-render-independent-provenance-v1',
  baseline: {path: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json', counts: priorCounts},
  reconstructed: {
    frozenCycleIndex: {...pin(cyclePath), uniqueIdentities: cycleEntries.size},
    v9Head: {...pin(v9Path), resultingUnion: v9.current.union, contributionCount: v9Contributions.length, contributions: v9Contributions},
    v10Admissions: admissionRecords,
    terminal705: {ordinary: priorCounts.ordinary, adapted: priorCounts.adapted, union: priorCounts.union, uniqueIdentities: seen.size, duplicateAppendRows: 0}
  },
  proposal: {
    result: pin(proposalPath),
    inventory: pin(`${upstream}/inventory.json`),
    sourceInventory: pin(sourceInventoryPath),
    originalClosureManifest: pin(`${upstream}/evidence/original-protocol-closure.json`),
    finalIdentityLedger: pin(`${upstream}/evidence/identity-ledger-final.json`),
    owners: sources,
    declaredPipeline: 'adapted',
    recordedSourcePatches: [],
    adaptationRationale: 'No source-level patch or separate byte transformation is listed for these five final units; the upstream result explicitly labels them adapted but does not identify a transformation. Preserve the adapted label; rationale remains unsubstantiated by this proposal record.'
  },
  reservations: reservations.map(item => ({role: item.role, ...pin(item.path), admittedEntryCount: item.manifest[item.admittedKey].length,
    pendingEntryCount: item.manifest[item.pendingKey].length, reservedOwnerRootCount: item.manifest[item.rootsKey].length})),
  candidateDisjointness: selected,
  limits: [
    'The cycle-v11 and wave2 refreshed reservation snapshots predate admission-021; admission-021 is independently included in the 705-entry chain.',
    'A source-level ADAPTED rationale is not established by a classifier string alone.',
    'Structural matching is not byte identity, source-text identity, runtime evidence or whole-client readiness.'
  ]
};
writeJson('provenance-and-admission-reconstruction.json', provenance);
writeJson('selected-entries.json', {schema: 'agent30-world-render-selected-identities-v1', entries: owners.map(owner => ({owner, entry: `${owner}.class`, pipeline: 'adapted', closure: [`${owner}.class`]}))});
console.log(JSON.stringify({status: 'PASS', baseline: priorCounts, v9Union: v9.current.union, v10Admissions: admissionRecords.length, selected: selected.length, admissionOverlaps: 0, reservationOverlaps: 0, output: path.join(outDir, 'provenance-and-admission-reconstruction.json')}, null, 2));
