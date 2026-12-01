const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const root = path.resolve(__dirname, '../../..');
const owned = path.relative(root, __dirname).replaceAll('\\', '/');
const pins = [];
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
function read(p) {
  const b = fs.readFileSync(path.join(root, p));
  if (!pins.some(x => x.path === p)) pins.push({ path: p, bytes: b.length, sha256: hash(b) });
  return b;
}
function json(p, expected) {
  const b = read(p);
  if (expected && hash(b) !== expected) throw Error('Input hash mismatch: ' + p);
  return JSON.parse(b.toString('utf8').replace(/^\uFEFF/, ''));
}
function save(name, value) {
  const dest = path.join(__dirname, 'evidence', name);
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.writeFileSync(dest, JSON.stringify(value, null, 2) + '\n');
}
const baseline = new Map();
const manifests = [];
function addManifest(p, expected) {
  const j = json(p, expected);
  let n = 0;
  const entries = [j.classes, j.accepted, j.rows, j.entries].find(Array.isArray);
  if (!entries) throw Error('No explicit class array: ' + p);
  for (const row of entries) {
    if (typeof row === 'string') throw Error('Need explicit pipeline for manifest entry: ' + p);
    if (baseline.has(row.entry)) throw Error('Duplicate admitted identity: ' + row.entry);
    const label = row.pipeline || row.classification;
    const pipeline = label?.startsWith('ordinary') ? 'ordinary' : label?.startsWith('adapted') ? 'adapted' : null;
    if (!pipeline) throw Error('Unknown pipeline for ' + row.entry);
    baseline.set(row.entry, { entry: row.entry, pipeline, manifest: p });
    n++;
  }
  manifests.push({ path: p, count: n });
}
const v9 = json('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
addManifest(v9.baseline.path, v9.baseline.sha256);
for (const c of v9.contributions) addManifest(c.path, c.sha256);
for (let i = 1; i <= 16; i++) {
  const p = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
  const j = json(p);
  if (j.previous?.sha256) json(j.previous.path, j.previous.sha256);
  addManifest(j.contribution.path, j.contribution.sha256);
  if (baseline.size !== j.current.union) throw Error('Admission total mismatch: ' + p);
}
if (baseline.size !== 663) throw Error('Expected 663 admitted identities');
const count = p => [...baseline.values()].filter(x => x.pipeline === p).length;
if (count('ordinary') !== 331 || count('adapted') !== 332) throw Error('Expected 331 ordinary / 332 adapted');
save('current-admitted-identities.json', { ordinary: count('ordinary'), adapted: count('adapted'), union: baseline.size, manifests, classes: [...baseline.values()] });
const original = read('lunar-original.jar');
if (hash(original) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original jar hash mismatch');
function zipEntries(buf) {
  let e = buf.length - 22;
  while (e >= Math.max(0, buf.length - 65557) && buf.readUInt32LE(e) !== 0x06054b50) e--;
  if (e < 0) throw Error('ZIP EOCD missing');
  let p = buf.readUInt32LE(e + 16), n = buf.readUInt16LE(e + 10);
  const map = new Map();
  for (let i = 0; i < n; i++) {
    if (buf.readUInt32LE(p) !== 0x02014b50) throw Error('ZIP central directory invalid');
    const nameLen = buf.readUInt16LE(p + 28), extra = buf.readUInt16LE(p + 30), comment = buf.readUInt16LE(p + 32);
    const name = buf.toString('utf8', p + 46, p + 46 + nameLen);
    const method = buf.readUInt16LE(p + 10), size = buf.readUInt32LE(p + 20), at = buf.readUInt32LE(p + 42);
    const start = at + 30 + buf.readUInt16LE(at + 26) + buf.readUInt16LE(at + 28);
    map.set(name, { name, bytes: () => method === 0 ? buf.subarray(start, start + size) : zlib.inflateRawSync(buf.subarray(start, start + size)) });
    p += 46 + nameLen + extra + comment;
  }
  return map;
}
const zip = zipEntries(original);
const selectionPath = 'decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json';
const prior = json(selectionPath);
const rows = prior.rows.map(r => {
  const closure = [...zip.keys()].filter(n => n === r.owner + '.class' || n.startsWith(r.owner + '$') && n.endsWith('.class'));
  const source = read(r.source).toString('utf8');
  return { owner: r.owner, source: r.source, decision: r.decision, closure, admitted: closure.filter(n => baseline.has(n)), bytes: Buffer.byteLength(source), imports: source.split(/\r?\n/).filter(l => /^import |^public |^extends |^implements /.test(l)), missingDirectReferences: r.missingDirectReferences };
});
save('event-selection-audit.json', { schema: 'task12-current-native-event-selection-v1', baseline: { ordinary: count('ordinary'), adapted: count('adapted'), union: baseline.size }, originalClassCount: [...zip.keys()].filter(n => n.endsWith('.class')).length, priorSelection: selectionPath, rows });
save('input-pins.json', pins);
if (require.main === module) console.log(JSON.stringify({ owned, counts: { ordinary: count('ordinary'), adapted: count('adapted'), union: baseline.size }, unadmitted: rows.filter(r => !r.admitted.length).map(r => ({ owner: r.owner, bytes: r.bytes, closure: r.closure.length, decision: r.decision, missing: r.missingDirectReferences })) }, null, 2));
module.exports = { root, owned, hash, read, json, save, zipEntries, baseline, zip, pins };
