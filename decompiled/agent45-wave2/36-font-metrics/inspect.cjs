// Static repository-only evidence collection. Does not load or execute target classes.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const { spawnSync } = require('child_process');
const root = path.resolve(__dirname, '../../..');
const out = path.join(__dirname, 'attempt03');
if (fs.existsSync(out)) throw new Error('Preserve previous evidence: attempt03 already exists');
fs.mkdirSync(out, { recursive: true });
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const pins = [];
function pin(p) {
  p = path.resolve(root, p);
  const b = fs.readFileSync(p);
  const row = { path: rel(p), bytes: b.length, sha256: hash(b) };
  if (!pins.some(x => x.path === row.path)) pins.push(row);
  return b;
}
function write(p, data) {
  p = path.join(out, p);
  fs.mkdirSync(path.dirname(p), { recursive: true });
  fs.writeFileSync(p, data, { flag: 'wx' });
}
function json(p, v) { write(p, JSON.stringify(v, null, 2) + '\n'); }
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const commands = [];
function run(label, tool, args) {
  const r = spawnSync(path.join(jdk, tool + '.exe'), args, { cwd: root, encoding: 'utf8', maxBuffer: 16 * 1024 * 1024, windowsHide: true });
  write(label + '.stdout.txt', r.stdout || '');
  write(label + '.stderr.txt', r.stderr || '');
  commands.push({ label, executable: path.join(jdk, tool + '.exe'), arguments: args, cwd: rel(root) || '.', exit: r.status, signal: r.signal, error: r.error?.message || null });
  if (r.status !== 0) throw new Error(`${label} failed: ${r.status}`);
}
const pkg = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/';
const base = pkg + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const renderer = pkg + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const wanted = [base + '.class', base + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class', renderer + '.class', renderer + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class', renderer + '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'];
const admitted = new Set();
const admissionInputs = [];
const seen = new Set();
function readAdmission(p) {
  if (seen.has(p)) return;
  seen.add(p);
  const b = pin(p), j = JSON.parse(b.toString('utf8').replace(/^\uFEFF/, ''));
  admissionInputs.push(p);
  const rows = Array.isArray(j.classes) ? j.classes : Array.isArray(j.accepted) ? j.accepted : j.entries || j.archive?.entries || [];
  if (rows.length) {
    for (const c of rows) {
      if (typeof c.entry !== 'string') throw new Error('Unrecognized admission row: ' + p);
      admitted.add(c.entry);
    }
  }
  if (j.previous?.path) readAdmission(j.previous.path);
  if (j.baseline?.path) readAdmission(j.baseline.path);
  if (j.contribution?.path) readAdmission(j.contribution.path);
  for (const c of j.contributions || []) if (c.path) readAdmission(c.path);
}
readAdmission('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json');
if (admitted.size !== 663) throw new Error('Unexpected admission union: ' + admitted.size);
const overlap = wanted.filter(x => admitted.has(x));
if (overlap.length) throw new Error('Selected admitted identity: ' + overlap.join(', '));
json('admission-preflight.json', { basis: admissionInputs[0], reconstructedUnion: admitted.size, inputs: admissionInputs, selectedOriginalEntries: wanted, overlap, qualification: 'Read-only admission check. No admission or reservation changes.' });
const protectedFiles = [
  'decompiled/agent45-wave2/README.md',
  'fabric-mod/docs/deobfuscation/README.md',
  'fabric-mod/docs/deobfuscation/RESOURCE-LOADING.md',
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'decompiled/roundtrip-candidates/text-font-rendering-v11/RESULT.md',
  'decompiled/roundtrip-candidates/text-font-rendering-v11/evidence/official-roundtrip/compile.log',
  'decompiled/roundtrip-candidates/text-font-rendering-v11/evidence/official-roundtrip/report.json',
  'decompiled/roundtrip-candidates/text-font-rendering-v11-retry/RESULT.md',
  'decompiled/roundtrip-candidates/text-font-rendering-v11-retry/evidence/failure-analysis.json'
];
for (const p of protectedFiles) pin(p);
for (const owner of [base, renderer]) {
  const p = 'decompiled/render-complete/raw/' + owner + '.java';
  write('source-snapshots/' + owner + '.java', pin(p));
}
const jar = pin('lunar-original.jar');
if (hash(jar) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw new Error('Original JAR hash mismatch');
// Read central directory, then inflate only the five selected entries.
let eocd = jar.length - 22;
for (; eocd >= Math.max(0, jar.length - 65557); eocd--) if (jar.readUInt32LE(eocd) === 0x06054b50) break;
if (eocd < 0) throw new Error('ZIP EOCD absent');
let cp = jar.readUInt32LE(eocd + 16);
const count = jar.readUInt16LE(eocd + 10), entries = [];
for (let i = 0; i < count; i++) {
  if (jar.readUInt32LE(cp) !== 0x02014b50) throw new Error('Bad ZIP central directory');
  const method = jar.readUInt16LE(cp + 10), size = jar.readUInt32LE(cp + 20), uncompressed = jar.readUInt32LE(cp + 24);
  const nl = jar.readUInt16LE(cp + 28), xl = jar.readUInt16LE(cp + 30), cl = jar.readUInt16LE(cp + 32), local = jar.readUInt32LE(cp + 42);
  const name = jar.toString('utf8', cp + 46, cp + 46 + nl);
  if (wanted.includes(name)) {
    if (jar.readUInt32LE(local) !== 0x04034b50) throw new Error('Bad ZIP local header');
    const start = local + 30 + jar.readUInt16LE(local + 26) + jar.readUInt16LE(local + 28);
    const compressed = jar.subarray(start, start + size);
    const b = method === 0 ? compressed : method === 8 ? zlib.inflateRawSync(compressed) : null;
    if (!b || b.length !== uncompressed) throw new Error('Unsupported ZIP entry');
    write('original-classes/' + name, b);
    entries.push({ entry: name, bytes: b.length, sha256: hash(b) });
  }
  cp += 46 + nl + xl + cl;
}
if (entries.length !== wanted.length) throw new Error('Incomplete selected closure');
json('original-entry-hashes.json', entries);
run('javac-version', 'javac', ['-version']);
run('java-version', 'java', ['-version']);
for (let i = 0; i < wanted.length; i++) {
  run('javap-' + ['base', 'glyph-metrics', 'renderer', 'glyph-command', 'decoration-command'][i], 'javap', ['-p', '-c', '-s', '-v', '-classpath', path.join(out, 'original-classes'), wanted[i].slice(0, -6).replaceAll('/', '.')]);
}
json('commands.json', commands);
json('input-pins.json', pins);
console.log(JSON.stringify({ status: 'STATIC_EVIDENCE_COLLECTED', admittedUnion: admitted.size, selectedClasses: entries.length, sourceSnapshots: 2, targetExecutions: 0, output: rel(out) }));
