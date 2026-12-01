const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const root = path.resolve(__dirname, '../../..');
const owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const expected = [owner + '.class', owner + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class', owner + '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'];
const visited = new Map();
const entries = new Map();
function hash(b) { return crypto.createHash('sha256').update(b).digest('hex'); }
function load(p, pin, kind = 'admission') {
  if (visited.has(p)) { if (pin && visited.get(p).sha256 !== pin) throw Error('Conflicting pin: ' + p); return; }
  const abs = path.resolve(root, p);
  if (!abs.startsWith(root + path.sep)) throw Error('Escaping path');
  const b = fs.readFileSync(abs), sha256 = hash(b);
  if (pin && pin !== sha256) throw Error('Pin mismatch: ' + p);
  const j = JSON.parse(b);
  visited.set(p, { path: p, sha256, bytes: b.length, suppliedPinVerified: !!pin });
  const rows = Array.isArray(j.classes) ? j.classes : Array.isArray(j.accepted) ? j.accepted : Array.isArray(j.rows) ? j.rows : Array.isArray(j.entries) ? j.entries : [];
  if (kind !== 'admission') for (const c of rows) {
    const entry = typeof c === 'string' ? c : c.entry;
    if (!entry || !entry.endsWith('.class')) throw Error('Unexpected class shape in ' + p);
    if (entries.has(entry)) throw Error('Duplicate admission: ' + entry);
    entries.set(entry, { entry, pipeline: c.pipeline || c.classification || c.kind || 'UNSPECIFIED', evidence: p });
  }
  if (kind === 'admission') {
    if (j.previous?.path) load(j.previous.path, j.previous.sha256);
    if (j.baseline?.path) load(j.baseline.path, j.baseline.sha256, 'baseline');
    if (j.contribution?.path) load(j.contribution.path, j.contribution.sha256, 'contribution');
    for (const c of j.contributions || []) if (c.path) load(c.path, c.sha256, 'contribution');
  }
}
load('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json');
const counts = [...entries.values()].reduce((a,c) => { a[c.pipeline] = (a[c.pipeline] || 0) + 1; return a; }, {});
if (entries.size !== 663) throw Error('Admission union does not reconcile: ' + entries.size);
const overlap = expected.filter(e => entries.has(e));
if (overlap.length) throw Error('Target already admitted');
const output = { schema: 'task06-admission-selection-audit-v1', baseline: 'admissions-016', union: entries.size, counts, targetOwner: owner, expectedClosure: expected.sort(), overlaps: overlap, manifests: [...visited.values()].sort((a,b)=>a.path.localeCompare(b.path)), limitations: ['Saved admission membership and contribution pins checked; this is not a replay of historical recovery measurements.','Source-selection/orientation reads preceded these current pins.'] };
const dest = path.join(__dirname, 'evidence', 'admission-audit.json');
fs.writeFileSync(dest, JSON.stringify(output, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({union: entries.size, counts, overlaps: overlap, manifests: visited.size}));
