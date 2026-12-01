'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');

const root = path.resolve(__dirname, '../../..');
const task = path.relative(root, __dirname).replaceAll('\\', '/');
const pins = [];
const hash = b => crypto.createHash('sha256').update(b).digest('hex');

function abs(p) { return path.join(root, p); }
function read(p) {
  const b = fs.readFileSync(abs(p));
  if (!pins.some(x => x.path === p)) pins.push({ path: p, bytes: b.length, sha256: hash(b) });
  return b;
}
function json(p, expected) {
  const b = read(p);
  if (expected && hash(b) !== expected) throw Error(`Input hash mismatch: ${p}`);
  return JSON.parse(b.toString('utf8').replace(/^\uFEFF/, ''));
}
function save(name, value) {
  const p = path.join(__dirname, 'evidence', name);
  fs.mkdirSync(path.dirname(p), { recursive: true });
  fs.writeFileSync(p, JSON.stringify(value, null, 2) + '\n');
}
function rowsOf(j, p) {
  for (const k of ['classes', 'accepted', 'rows', 'entries']) {
    if (Array.isArray(j[k])) return j[k];
  }
  throw Error(`No explicit class array: ${p}`);
}

const admitted = new Map();
const manifests = [];
function addManifest(p, expected) {
  const j = json(p, expected);
  const rows = rowsOf(j, p);
  for (const row of rows) {
    if (typeof row === 'string') throw Error(`String-only admission row: ${p}`);
    if (!row.entry) throw Error(`Admission row lacks entry: ${p}`);
    if (admitted.has(row.entry)) throw Error(`Duplicate admitted entry: ${row.entry}`);
    const label = row.pipeline || row.classification || '';
    const pipeline = label.startsWith('ordinary') ? 'ordinary' : label.startsWith('adapted') ? 'adapted' : null;
    if (!pipeline) throw Error(`Unknown admission pipeline for ${row.entry}: ${label}`);
    admitted.set(row.entry, { entry: row.entry, pipeline, manifest: p });
  }
  manifests.push({ path: p, count: rows.length });
}

const v9 = json('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
addManifest(v9.baseline.path, v9.baseline.sha256);
for (const c of v9.contributions) addManifest(c.path, c.sha256);
for (let i = 1; i <= 20; i++) {
  const p = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
  const j = json(p);
  addManifest(j.contribution.path, j.contribution.sha256);
  if (admitted.size !== j.current.union) throw Error(`Admission total mismatch at ${p}`);
}
const count = pipeline => [...admitted.values()].filter(x => x.pipeline === pipeline).length;
if (admitted.size !== 682 || count('ordinary') !== 336 || count('adapted') !== 346) {
  throw Error(`Unexpected admission head ${count('ordinary')}/${count('adapted')}/${admitted.size}`);
}

function zipEntries(buf) {
  let e = buf.length - 22;
  while (e >= Math.max(0, buf.length - 65557) && buf.readUInt32LE(e) !== 0x06054b50) e--;
  if (e < 0) throw Error('ZIP EOCD missing');
  let p = buf.readUInt32LE(e + 16);
  const n = buf.readUInt16LE(e + 10);
  const map = new Map();
  for (let i = 0; i < n; i++) {
    if (buf.readUInt32LE(p) !== 0x02014b50) throw Error('ZIP central directory invalid');
    const nameLen = buf.readUInt16LE(p + 28);
    const extra = buf.readUInt16LE(p + 30);
    const comment = buf.readUInt16LE(p + 32);
    const name = buf.toString('utf8', p + 46, p + 46 + nameLen);
    const method = buf.readUInt16LE(p + 10);
    const size = buf.readUInt32LE(p + 20);
    const at = buf.readUInt32LE(p + 42);
    const start = at + 30 + buf.readUInt16LE(at + 26) + buf.readUInt16LE(at + 28);
    map.set(name, {
      name,
      bytes: () => method === 0 ? buf.subarray(start, start + size) : zlib.inflateRawSync(buf.subarray(start, start + size)),
    });
    p += 46 + nameLen + extra + comment;
  }
  return map;
}
const original = read('lunar-original.jar');
if (hash(original) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original JAR hash mismatch');
const zip = zipEntries(original);

function csv(text) {
  const out = [];
  let fields = [], field = '', quoted = false;
  for (let i = 0; i < text.length; i++) {
    const c = text[i];
    if (quoted) {
      if (c === '"' && text[i + 1] === '"') { field += '"'; i++; }
      else if (c === '"') quoted = false;
      else field += c;
    } else if (c === '"') quoted = true;
    else if (c === ',') { fields.push(field); field = ''; }
    else if (c === '\n') { fields.push(field.replace(/\r$/, '')); out.push(fields); fields = []; field = ''; }
    else field += c;
  }
  if (field || fields.length) { fields.push(field.replace(/\r$/, '')); out.push(fields); }
  const headers = out.shift();
  return out.filter(r => r.length > 1).map(r => Object.fromEntries(headers.map((h, i) => [h, r[i] ?? ''])));
}

function addExcludedEntry(set, entry) { if (typeof entry === 'string') set.add(entry); }
const priorExcluded = new Set();
const priorOwnerRoots = new Set();
const priorReports = [];
function addPriorOwner(owner) {
  if (typeof owner !== 'string' || !owner.includes('/') || owner.startsWith('decompiled/')) return;
  priorOwnerRoots.add(owner.replace(/\.class$/, ''));
}
function addPriorEntry(value) {
  if (typeof value === 'string') {
    addExcludedEntry(priorExcluded, value);
    if (value.endsWith('.class')) addPriorOwner(value);
  } else if (value && typeof value === 'object') {
    addPriorEntry(value.entry);
    addPriorOwner(value.owner);
  }
}
function addSelectionEntries(p, mode) {
  const j = json(p);
  let entries = [];
  if (mode === 'v6') {
    entries = j.expectedOriginalEntries || [];
    for (const row of j.excludedUnits || []) addPriorOwner(row.owner);
  }
  if (mode === 'v7') {
    for (const r of j.rows || []) {
      addPriorOwner(r.owner);
      for (const c of r.originalClasses || []) addPriorEntry(c);
    }
    entries = j.selected || [];
  }
  if (mode === 'v8') {
    for (const r of j.selected || []) {
      addPriorOwner(r.owner);
      for (const c of r.originalClasses || []) addPriorEntry(c);
      for (const c of r.expectedEntries || []) addPriorEntry(c);
    }
    for (const k of ['historicalHolders', 'baselineEntries', 'excludedSameNameFamily']) {
      for (const x of j[k] || []) addPriorEntry(x);
    }
    entries = j.selected || [];
  }
  if (mode === 'order') {
    entries = j.wholeOriginalAttemptedEntries || [];
    for (const x of j.wholeOriginalAttemptedOwners || []) addPriorOwner(x);
    for (const x of j.sourceUnits || []) addPriorOwner(x);
    addPriorOwner(j.excludedOwner);
    for (const x of j.closures || []) {
      addPriorOwner(x.owner);
      for (const e of x.expectedEntries || []) addPriorEntry(e);
    }
  }
  if (mode === 'payload10') {
    entries = j.expectedEntries || [];
    for (const x of j.sourceUnits || []) addPriorOwner(x);
    for (const x of j.sources || []) {
      addPriorOwner(x.owner);
      for (const e of x.expectedEntries || []) addPriorEntry(e);
    }
  }
  for (const x of entries) addPriorEntry(x);
  priorReports.push({ path: p, mode, directEntries: entries.length });
}
addSelectionEntries('decompiled/roundtrip-candidates/events-payload-v6/evidence/namespace-source-selection.json', 'v6');
addSelectionEntries('decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json', 'v7');
addSelectionEntries('decompiled/roundtrip-candidates/events-payload-v8/evidence/selection.json', 'v8');
addSelectionEntries('decompiled/roundtrip-candidates/events-order-v9/selection.json', 'order');
addSelectionEntries('decompiled/roundtrip-candidates/events-payload-v10/selection.json', 'payload10');
const pendingOwner = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const reserved = new Set([pendingOwner, pendingOwner + '.class']);
function addReservationValues(p) {
  const j = json(p);
  const values = [];
  function gather(v) {
    if (typeof v === 'string') values.push(v);
    else if (v && typeof v === 'object') for (const x of Object.values(v)) gather(x);
  }
  gather(j);
  for (const value of values) {
    if (!value.includes('/') || value.startsWith('decompiled/')) continue;
    const owner = value.replace(/\.class$/, '');
    if (/^[a-zA-Z0-9_$]+(?:\/[a-zA-Z0-9_$]+)+$/.test(owner)) reserved.add(owner + '.class');
  }
  return { path: p, values: values.length, classLike: values.filter(x => x.endsWith('.class')).length };
}
const reservationReports = [
  addReservationValues('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'),
  addReservationValues('decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'),
];

function closure(owner) {
  return [...zip.keys()].filter(n => n === owner + '.class' || n.startsWith(owner + '$') && n.endsWith('.class')).sort();
}
function sourcePath(base, owner) { return `${base}/${owner}.java`; }
const readableBase = 'decompiled/render-complete/readable';
const rawBase = 'decompiled/render-complete/raw';
const registrationRows = csv(read('fabric-mod/docs/generated/event-registration-flow/registration-sites.csv').toString('utf8'));
const sourceOwners = new Map();
for (const r of registrationRows) {
  if (!r.source_class || r.source_class.endsWith('.class')) continue;
  const owner = r.source_class;
  if (!sourceOwners.has(owner)) sourceOwners.set(owner, []);
  sourceOwners.get(owner).push(r);
}

const candidates = [];
const candidateAudit = [];
for (const owner of priorOwnerRoots) {
  for (const entry of closure(owner)) priorExcluded.add(entry);
}
for (const [owner, rows] of sourceOwners) {
  const cl = closure(owner);
  const readable = sourcePath(readableBase, owner);
  const raw = sourcePath(rawBase, owner);
  const hasReadable = fs.existsSync(abs(readable));
  const hasRaw = fs.existsSync(abs(raw));
  const admittedClosure = cl.filter(e => admitted.has(e));
  const priorClosure = cl.filter(e => priorExcluded.has(e) || priorOwnerRoots.has(e.slice(0, -6)));
  const reservedClosure = cl.filter(e => reserved.has(e));
  const audit = {
    owner,
    closure: cl,
    readableSource: hasReadable,
    rawSource: hasRaw,
    originalClosurePresent: cl.length > 0,
    admittedOverlap: admittedClosure,
    priorEventOverlap: priorClosure,
    reservationOverlap: reservedClosure,
    eligible: hasReadable && hasRaw && cl.length > 0 && !admittedClosure.length && !priorClosure.length && !reservedClosure.length,
  };
  candidateAudit.push(audit);
  if (!hasReadable || !hasRaw || !cl.length) continue;
  const direct = owner + '.class';
  if (!audit.eligible) continue;
  candidates.push({
    owner,
    source: readable,
    raw,
    closure: cl,
    closureCount: cl.length,
    registrationCount: rows.length,
    targetOwners: [...new Set(rows.map(r => r.target_owner).filter(Boolean))].sort(),
    operations: [...new Set(rows.map(r => r.operation).filter(Boolean))].sort(),
    methods: [...new Set(rows.map(r => r.source_method).filter(Boolean))].sort(),
    directClassAdmitted: !!admitted.get(direct),
  });
}
candidates.sort((a, b) => a.closureCount - b.closureCount || b.registrationCount - a.registrationCount || a.owner.localeCompare(b.owner));

const result = {
  schema: 'task25-event-owner-inspection-v1',
  task,
  admissionHead: { ordinary: count('ordinary'), adapted: count('adapted'), union: admitted.size },
  manifests,
  originalJar: { path: 'lunar-original.jar', bytes: original.length, sha256: hash(original), classCount: [...zip.keys()].filter(x => x.endsWith('.class')).length },
  priorReports,
  exclusions: { priorEventEntries: priorExcluded.size, priorOwnerRoots: priorOwnerRoots.size, pendingOwner, reservations: reservationReports },
  registrationIndex: { path: 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv', rows: registrationRows.length, sourceOwners: sourceOwners.size },
  candidates,
  inputPins: pins,
};
save('inspection.json', result);
save('current-admitted-identities.json', { ordinary: count('ordinary'), adapted: count('adapted'), union: admitted.size, classes: [...admitted.values()], manifests });
save('prior-event-exclusions.json', { priorReports, count: priorExcluded.size, entries: [...priorExcluded].sort() });
save('reservation-audit.json', {
  snapshots: reservationReports,
  pendingOwner,
  reservedClassEntries: [...reserved].filter(x => x.endsWith('.class')).sort(),
  registrationOwnersChecked: candidateAudit.length,
  candidates: candidateAudit,
});
save('registration-source-owners.json', [...sourceOwners.entries()].map(([owner, rows]) => ({ owner, rows: rows.length })));

if (require.main === module) {
  console.log(JSON.stringify({
    task,
    admissionHead: result.admissionHead,
    priorEventEntries: priorExcluded.size,
    candidates: candidates.slice(0, 120),
  }, null, 2));
}

module.exports = { root, task, hash, read, json, save, admitted, zip, closure, csv, registrationRows, candidates, candidateAudit, pins, pendingOwner, priorExcluded, priorOwnerRoots, reserved, reservationReports };
