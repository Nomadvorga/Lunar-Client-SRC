'use strict';
// A fresh names/reservations join, not a replay of the v8 class metadata screen.
// Reads ZIP central-directory names only; no class parser, JVM, child process,
// dependency supplier, source transformation, or historical script import.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const readJson = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const rel = p => path.relative(ROOT, p).replaceAll('\\', '/');
const output = path.join(OWN, 'evidence/novelty-gate.json');
if (fs.existsSync(output)) throw Error('Completed gate exists; do not replay.');
const start = new Date().toISOString();
const pinFiles = ['initial-pins.json', 'original-pin.json', 'v8-boundary-pins.json', 'saved-evidence-pins.json', 'research-pins.json'];
const pins = new Map();
for (const name of pinFiles) {
  const data = readJson(path.join(OWN, name));
  const rows = Array.isArray(data) ? data : data.observations || [data];
  for (const row of rows) {
    const key = fs.realpathSync(path.join(ROOT, row.path)).toLowerCase();
    const old = pins.get(key);
    if (old && old.sha256 !== row.sha256) throw Error('Conflicting pin aliases: ' + row.path);
    pins.set(key, row);
  }
}
const consumed = [];
function checked(relative) {
  const p = path.join(ROOT, relative);
  const key = fs.realpathSync(p).toLowerCase();
  const pin = pins.get(key);
  if (!pin) throw Error('Unpinned input: ' + relative);
  const bytes = fs.readFileSync(p);
  if (sha(bytes) !== pin.sha256 || bytes.length !== pin.length) throw Error('Input drift: ' + relative);
  consumed.push({path: relative, resolvedPath: fs.realpathSync(p), sha256: sha(bytes), bytes: bytes.length, pinObservedUtc: pin.observed_utc, timing: pin.timing});
  return bytes;
}
const json = p => JSON.parse(checked(p).toString('utf8').replace(/^\uFEFF/, ''));
const reservations = json('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json');
const reserveEntries = new Set(reservations.reserved_entries);
const reserveOwners = new Set(reservations.reserved_owners);
if (reserveEntries.size !== reservations.reserved_entries.length) throw Error('Duplicate reserved entries.');
if (reserveOwners.size !== reservations.reserved_owners.length) throw Error('Duplicate reserved owners.');
const ownerOf = n => n.replace(/\.class$/, '').split('$')[0];
// These are two independent exclusion sets. Historical-holder reservations
// may have exact class rows without owner rows; neither set may be weakened.
const reservedEntriesWithoutOwnerRow = [...reserveEntries].filter(n => !reserveOwners.has(ownerOf(n)));
const confirmed = new Map();
const confirmedCounts = {ordinary: 0, adapted: 0, union: 0, sealedSeventh: 0, separatelyReviewedEighth: 0};
for (const c of reservations.confirmed_entries) {
  if (confirmed.has(c.entry)) throw Error('Duplicate confirmed identity.');
  if (!reserveEntries.has(c.entry)) throw Error('Confirmed identity not reserved.');
  confirmed.set(c.entry, c);
  if (!(c.pipeline in confirmedCounts)) throw Error('Unknown confirmed pipeline.');
  confirmedCounts[c.pipeline]++;
  if (c.classification === 'sealed-seventh-cycle-baseline') confirmedCounts.sealedSeventh++;
  else confirmedCounts.separatelyReviewedEighth++;
}
confirmedCounts.union = confirmed.size;
if (confirmedCounts.union !== reservations.confirmed.union || confirmedCounts.ordinary !== reservations.confirmed.ordinary || confirmedCounts.adapted !== reservations.confirmed.adapted_excluding_ordinary) throw Error('Confirmed summary drift.');
const savedPath = 'decompiled/roundtrip-candidates/apollo-api-v8/evidence/source-dispositions.json';
const saved = json(savedPath);
const savedAudit = json('decompiled/roundtrip-candidates/apollo-api-v8/evidence/bounded-audit-report.json');
const savedInventory = json('decompiled/roundtrip-candidates/apollo-api-v8/inventory.json');
for (const p of [savedPath, 'decompiled/roundtrip-candidates/apollo-api-v8/accepted-entries.json', 'decompiled/roundtrip-candidates/apollo-api-v8/evidence/bounded-audit-report.json']) {
  const row = savedInventory.files.find(r => r.path === p);
  const pin = pins.get(fs.realpathSync(path.join(ROOT, p)).toLowerCase());
  if (!row || row.sha256 !== pin.sha256 || row.bytes !== pin.length) throw Error('Saved seal member drift: ' + p);
}
const oldAccepted = json('decompiled/roundtrip-candidates/apollo-api-v8/accepted-entries.json');
const jar = checked('lunar-original.jar');
if (sha(jar) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original archive mismatch.');
function zipNames(bytes) {
  let eocd = -1;
  for (let p = bytes.length - 22; p >= Math.max(0, bytes.length - 65557); p--) {
    if (bytes.readUInt32LE(p) === 0x06054b50 && p + 22 + bytes.readUInt16LE(p + 20) === bytes.length) {eocd = p; break;}
  }
  if (eocd < 0) throw Error('Missing ZIP EOCD.');
  const count = bytes.readUInt16LE(eocd + 10);
  const size = bytes.readUInt32LE(eocd + 12);
  const offset = bytes.readUInt32LE(eocd + 16);
  if (bytes.readUInt16LE(eocd + 4) || bytes.readUInt16LE(eocd + 6) || bytes.readUInt16LE(eocd + 8) !== count || count === 65535 || size === 0xffffffff || offset === 0xffffffff || offset + size > eocd) throw Error('Unsupported split/ZIP64/invalid archive.');
  let p = offset;
  const names = [];
  for (let i = 0; i < count; i++) {
    if (p + 46 > bytes.length || bytes.readUInt32LE(p) !== 0x02014b50) throw Error('Invalid central directory.');
    const nl = bytes.readUInt16LE(p + 28), el = bytes.readUInt16LE(p + 30), cl = bytes.readUInt16LE(p + 32);
    if (p + 46 + nl + el + cl > offset + size) throw Error('Truncated central directory.');
    const name = bytes.subarray(p + 46, p + 46 + nl).toString('utf8');
    if (name.includes('\ufffd')) throw Error('Invalid UTF-8 archive name.');
    names.push(name);
    p += 46 + nl + el + cl;
  }
  if (p !== offset + size) throw Error('Central-directory size differs.');
  return names;
}
const inScope = n => n.endsWith('.class') && (/^com\/lunarclient\/apollo\/(api|async|client|command|module|player|recipients|roundtrip|stats|world)\//.test(n) || /^com\/lunarclient\/apollo\/[^/]+\.class$/.test(n)) && !/\/(v1|options|option|common|util|internal|relocate|mods)\//.test(n);
const allNames = zipNames(jar);
const names = allNames.filter(inScope).sort();
if (new Set(names).size !== names.length) throw Error('Ambiguous duplicate scoped original entry.');
const multiRelease = allNames.filter(n => /^META-INF\/versions\/\d+\//.test(n) && inScope(n.replace(/^META-INF\/versions\/\d+\//, '')));
if (multiRelease.length) throw Error('Multi-release scoped original selection is not permitted.');
const currentNames = new Set(names);
const savedOwners = new Set();
const savedEntries = new Set();
const rows = [];
const counts = {};
for (const s of saved) {
  const owner = s.source.replace(/\.java$/, '');
  if (savedOwners.has(owner)) throw Error('Duplicate saved source owner.');
  savedOwners.add(owner);
  const oldNames = s.originalClasses.map(c => c.entry).sort();
  const current = names.filter(n => ownerOf(n) === owner);
  if (JSON.stringify(oldNames) !== JSON.stringify(current)) throw Error('Saved/current owner name closure differs: ' + owner);
  for (const n of oldNames) { if (savedEntries.has(n)) throw Error('Duplicate saved class.'); savedEntries.add(n); }
  const entireReserved = oldNames.every(n => reserveEntries.has(n));
  const ownerReserved = reserveOwners.has(owner);
  let disposition;
  if (entireReserved || ownerReserved) disposition = 'CURRENT_RESERVATION_EXCLUDED';
  else if (s.finalDisposition === 'FROZEN_BASELINE_EXCLUDED') throw Error('Frozen baseline unexpectedly unreserved.');
  else disposition = 'CARRY_SAVED_' + s.finalDisposition;
  counts[disposition] = (counts[disposition] || 0) + 1;
  rows.push({source: s.source, owner, savedRawSha256: s.rawSha256, savedSourceSnapshot: s.sourceSnapshot, currentRawSourceRead: false, savedDisposition: s.finalDisposition, savedReason: s.reason, currentOwnerReserved: ownerReserved, disposition, originalClasses: s.originalClasses.map(c => ({entry:c.entry, originalSha256FromSaved:c.sha256, reserved:reserveEntries.has(c.entry), confirmed:confirmed.has(c.entry)})), compilerInputs:[], emittedClasses:[], rawNamespaceNameFrameStages:[], noOpStages:[], strictReports:[], acceptedEntries:[]});
}
const unsaved = names.filter(n => !savedEntries.has(n));
const novel = unsaved.filter(n => !reserveEntries.has(n) && !reserveOwners.has(ownerOf(n)));
if (novel.length) throw Error('New names require separate preregistered inspection: ' + novel.join(', '));
if (saved.length !== savedAudit.screenedSourceUnits || savedEntries.size !== savedAudit.screenedOriginalClasses) throw Error('Saved scope totals disagree.');
const unsupportedCarry = rows.filter(r => r.disposition === 'CARRY_SAVED_ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY');
const result = {
  schema:'apollo-api-v9-novelty-reservation-gate-v1', startedUtc:start, finishedUtc:new Date().toISOString(),
  result:'BOUNDED_NONMATCH_NO_NOVEL_SUPPORTED_API_TARGET',
  scope:'Inherited API/root, async, client, command, module, player, recipients, roundtrip, stats, world owner-name boundary; excludes common, options, util, protobuf v1, relocate, historical holders and runtime implementation acceptance.',
  method:'Join current central-directory names with sealed v8 owner dispositions and current conservative reservations; no class metadata reparsing, source rescreening, historical measurement or helper execution.',
  originalContainerSha256:sha(jar), currentScopedEntries:names.length, currentScopedOwners:new Set(names.map(ownerOf)).size,
  savedSourceUnits:saved.length, savedOriginalEntries:savedEntries.size, currentReservationEntries:reserveEntries.size, currentReservationOwners:reserveOwners.size,
  confirmedCounts, pendingReservationEntries:[...reserveEntries].filter(n => !confirmed.has(n)).length,
  reservedEntriesWithoutOwnerRow,
  newlyUnrepresentedNames:unsaved, novelUnreservedNames:novel, dispositionSourceUnitCounts:counts,
  carriedUnsupportedSourceUnits:unsupportedCarry.length, carriedUnsupportedOriginalEntries:unsupportedCarry.reduce((n,r)=>n+r.originalClasses.length,0),
  duplicateScopedEntries:0, scopedMultiReleaseEntries:multiRelease, savedMemberSealChecks:'PASS',
  oraclePolicy:'resolved-class-structure-v1', oracleInvocations:0, targetCompilerHypotheses:0, optionalSubsetCompiles:0, targetCompilerInvocations:0, helperCompilerInvocations:0, jvmInvocations:0, transformations:0, noOpTransformStages:0,
  selectedSourceUnits:[], compilerInputs:[], emittedEntries:[], candidateStageHashes:[], strictReports:[], newOrdinaryEntries:[], newAdaptedEntries:[], newAcceptedSourceUnits:[],
  consumedInputs:consumed, sourceUnits:rows,
  limitations:[
    'Saved facts are carried with pinned provenance, not independently rerun or promoted to fresh structural results.',
    'No current raw source content was reread; saved source/snapshot hashes remain historical evidence. No compiler-input source version exists in this workstream.',
    'An identical original container binds the historical metadata source; the frozen oracle still lacks type-annotation support. Unsupported metadata is not the only possible obstacle.',
    'Bounded nonmatch does not assert that every Apollo package or every possible source representation is exhausted.',
    'No empty strict comparison was run and no MATCH is claimed. No compiler suppliers/JDK context was selected or used.',
    'No source-text identity, JVM verification, dependency/runtime closure, behavior, native/network, pixel parity or overall readiness follows.'
  ]
};
fs.mkdirSync(path.dirname(output), {recursive:true});
fs.writeFileSync(output, JSON.stringify(result,null,2)+'\n', {flag:'wx'});
console.log(JSON.stringify({result:result.result, currentScopedEntries:result.currentScopedEntries, savedSourceUnits:result.savedSourceUnits, reservations:result.currentReservationEntries, confirmed:confirmedCounts, newlyUnrepresentedNames:unsaved.length, novelUnreservedNames:novel.length, counts},null,2));
