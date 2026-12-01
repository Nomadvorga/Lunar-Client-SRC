const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const root = path.resolve(__dirname, '../../..');
const out = __dirname;
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(path.join(root, p))).digest('hex');
const read = p => JSON.parse(fs.readFileSync(path.join(root, p), 'utf8'));
const event = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC';
const moduleOwner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const keyEvent = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const action = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const manifests = ['decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'];
const ledger9 = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
manifests.push(...read(ledger9).contributions.map(c => c.path));
const ledgers = [ledger9];
for (let i = 1; i <= 16; i++) {
  const p = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
  ledgers.push(p);
  manifests.push(read(p).contribution.path);
}
const admitted = new Map();
const manifestDetails = [];
for (const p of manifests) {
  const d = read(p);
  const rows = [d.classes, d.accepted, d.entries, d.rows].find(Array.isArray);
  if (!Array.isArray(rows)) throw new Error(`Unknown admission schema: ${p}`);
  for (const row of rows) {
    if (admitted.has(row.entry)) throw new Error(`Duplicate admission: ${row.entry}`);
    admitted.set(row.entry, { manifest: p, pipeline: row.pipeline || row.classification, source: row.source || row.source_unit });
  }
  manifestDetails.push({ path: p, sha256: sha(p), entries: rows.length });
}
const candidates = [event, keyEvent, moduleOwner, action].map(owner => ({ owner, admitted: admitted.has(owner + '.class'), admission: admitted.get(owner + '.class') || null }));
const priorCandidates = [];
for (const dir of fs.readdirSync(path.join(root, 'decompiled/roundtrip-candidates'), { withFileTypes: true })) {
  if (!dir.isDirectory() || !/^(events|event-payload|hud-modules|render-resource)/.test(dir.name)) continue;
  const base = path.join(root, 'decompiled/roundtrip-candidates', dir.name);
  function walk(p) {
    for (const ent of fs.readdirSync(p, { withFileTypes: true })) {
      const full = path.join(p, ent.name);
      if (ent.isDirectory()) {
        if (/^(sources|source|compiler-input|h[0-9])/.test(ent.name) || p !== base) walk(full);
      } else if (ent.name.endsWith('.java')) {
        const t = fs.readFileSync(full, 'utf8');
        if (candidates.some(c => t.includes('package ' + c.owner.substring(0, c.owner.lastIndexOf('/')).replaceAll('/', '.') + ';') && ent.name === c.owner.substring(c.owner.lastIndexOf('/') + 1) + '.java')) {
          priorCandidates.push({ path: path.relative(root, full).replaceAll('\\', '/'), sha256: sha(path.relative(root, full)) });
        }
      }
    }
  }
  walk(base);
}
const result = {
  schema: 'task07-admission-selection-v1',
  admissionCount: admitted.size,
  expectedCount: 663,
  matchesKnownBaseline: admitted.size === 663,
  ledgers: ledgers.map(p => ({ path: p, sha256: sha(p) })),
  manifests: manifestDetails,
  candidates,
  priorCandidates,
  scope: 'Exact class identities from the pinned v8 index, cumulative v9 admission 008, and v10 admissions 001 through 016; proposals outside this chain are not admissions.'
};
fs.writeFileSync(path.join(out, 'selection.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify({ admissionCount: admitted.size, candidates, priorCandidates }, null, 2));
