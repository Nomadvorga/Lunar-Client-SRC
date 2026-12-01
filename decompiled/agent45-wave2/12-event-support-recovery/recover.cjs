const I = require('./inspect.cjs');
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const own = __dirname;
const build = path.join(I.root, 'fabric-mod/build/agent45-wave2/12-event-support-recovery');
if (fs.existsSync(build)) throw Error('Build destination already exists; use a fresh attempt');
const base = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO';
const owner = base + '/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const entry = owner + '.class';
const sourcePath = 'decompiled/render-complete/readable/' + owner + '.java';
const originalClosure = [...I.zip.keys()].filter(n => n === entry || n.startsWith(owner + '$') && n.endsWith('.class'));
if (originalClosure.length !== 1 || originalClosure.some(n => I.baseline.has(n))) throw Error('Candidate closure not exactly one unadmitted class');
function csv(text) {
  const records = []; let fields = [], field = '', quoted = false;
  for (let i = 0; i < text.length; i++) {
    const c = text[i];
    if (quoted) { if (c === '"' && text[i + 1] === '"') { field += '"'; i++; } else if (c === '"') quoted = false; else field += c; }
    else if (c === '"') quoted = true;
    else if (c === ',') { fields.push(field); field = ''; }
    else if (c === '\n') { fields.push(field.replace(/\r$/, '')); records.push(fields); fields = []; field = ''; }
    else field += c;
  }
  if (field || fields.length) { fields.push(field.replace(/\r$/, '')); records.push(fields); }
  const headers = records.shift();
  return records.map(row => Object.fromEntries(headers.map((h, i) => [h, row[i]])));
}
const eventIndex = 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv';
const registrationRows = csv(I.read(eventIndex).toString('utf8')).filter(row => Object.values(row).includes(owner));
if (registrationRows.length !== 2) throw Error('Expected two exact native event registration rows');
const reservationsPath = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const reservations = I.json(reservationsPath);
let reservationStrings = [];
function gather(v) { if (typeof v === 'string') reservationStrings.push(v); else if (v && typeof v === 'object') for (const x of Object.values(v)) gather(x); }
gather(reservations);
const exactReservations = reservationStrings.filter(x => x === owner || x === entry || x.startsWith(owner + '$'));
if (exactReservations.length) throw Error('Candidate directly reserved');
function put(dest, b) { fs.mkdirSync(path.dirname(dest), { recursive: true }); fs.writeFileSync(dest, b); }
function classHeader(b) {
  if (b.readUInt32BE(0) !== 0xcafebabe) throw Error('Bad class');
  const constants = new Array(b.readUInt16BE(8)); let p = 10;
  for (let i = 1; i < constants.length; i++) {
    const tag = b[p++];
    if (tag === 1) { const n = b.readUInt16BE(p); p += 2; constants[i] = b.toString('utf8', p, p + n); p += n; }
    else if (tag === 7) { constants[i] = { className: b.readUInt16BE(p) }; p += 2; }
    else if ([3,4,9,10,11,12,17,18].includes(tag)) p += 4;
    else if ([5,6].includes(tag)) { p += 8; i++; }
    else if ([8,16,19,20].includes(tag)) p += 2;
    else if (tag === 15) p += 3;
    else throw Error('Unsupported CP tag ' + tag);
  }
  const name = n => n ? constants[constants[n].className] : null;
  const thisName = name(b.readUInt16BE(p + 2)), superName = name(b.readUInt16BE(p + 4)), n = b.readUInt16BE(p + 6);
  const interfaces = [];
  for (let i = 0; i < n; i++) interfaces.push(name(b.readUInt16BE(p + 8 + i * 2)));
  return { thisName, superName, interfaces, major: b.readUInt16BE(6) };
}
const suppliers = [base + '/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO', 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'];
const supplierRows = [];
for (let i = 0; i < suppliers.length; i++) {
  const n = suppliers[i];
  if (supplierRows.some(r => r.owner === n)) continue;
  const b = I.zip.get(n + '.class')?.bytes();
  if (!b) throw Error('Missing original supplier: ' + n);
  const h = classHeader(b);
  if (h.thisName !== n || originalClosure.includes(n + '.class')) throw Error('Invalid/excluded supplier');
  const dest = path.join(build, 'dependencies-original', n + '.class');
  put(dest, b);
  supplierRows.push({ owner: n, entry: n + '.class', bytes: b.length, sha256: I.hash(b), originalJar: 'lunar-original.jar', ...h });
  for (const dep of [h.superName, ...h.interfaces]) if (dep && !dep.startsWith('java/')) suppliers.push(dep);
}
const source = I.read(sourcePath);
const compilerInput = path.join(own, 'sources', owner + '.java');
put(compilerInput, source);
const originalBytes = I.zip.get(entry).bytes();
put(path.join(own, 'evidence/original', entry), originalBytes);
const lombok = 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar';
I.read(lombok);
const verifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
I.read(verifier);
const selection = {
  schema: 'task12-unadmitted-original-supplier-recovery-v1', owner, entry, sourcePath,
  sourceSha256: I.hash(source), compilerInput: path.relative(I.root, compilerInput).replaceAll('\\', '/'), sourceEdits: [],
  originalJarSha256: I.hash(I.read('lunar-original.jar')), originalClosure,
  originalClass: { bytes: originalBytes.length, sha256: I.hash(originalBytes), ...classHeader(originalBytes) },
  baseline: { ordinary: 331, adapted: 332, union: 663, candidateOverlap: 0 },
  excludedAlreadyAdmittedEventsPayloadV10: 11,
  reservationSnapshot: reservationsPath, directReservationMatches: exactReservations,
  eventIndex, registrationRows, suppliers: supplierRows,
  rationale: 'One-class native event payload with exact indexed module/resource registrations. Earlier inventory excluded its source-package parent collision. The isolated class-only supplier path contains only exact original superclass/parameter hierarchy bytes, excluding colliding event package-parent classes and the candidate itself.'
};
I.save('selection.json', selection);
I.save('input-pins.json', I.pins);
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const commands = [];
function run(label, exe, args) {
  const startUtc = new Date().toISOString();
  const command = { executable: exe, arguments: args, cwd: I.root };
  I.save(label + '-command.json', command);
  const r = cp.spawnSync(exe, args, { cwd: I.root, encoding: 'utf8', timeout: 60000, windowsHide: true });
  put(path.join(own, 'evidence', label + '-stdout.log'), r.stdout || '');
  put(path.join(own, 'evidence', label + '-stderr.log'), r.stderr || '');
  const receipt = { ...command, startUtc, finishUtc: new Date().toISOString(), exitCode: r.status, signal: r.signal, error: r.error?.message || null };
  I.save(label + '-result.json', receipt); commands.push({ label, ...receipt });
  return r;
}
run('java-version', jdk + '/java.exe', ['-version']);
run('javac-version', jdk + '/javac.exe', ['-version']);
const originalJavap = run('original-javap', jdk + '/javap.exe', ['-v', '-p', '-c', '-s', '-classpath', path.join(I.root, 'lunar-original.jar'), owner.replaceAll('/', '.')]);
if (originalJavap.status !== 0) throw Error('Original javap failed');
const raw = path.join(build, 'h1-raw');
const empty = path.join(build, 'empty-sourcepath');
fs.mkdirSync(raw, { recursive: true }); fs.mkdirSync(empty, { recursive: true });
const args = ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', empty, '-classpath', path.join(build, 'dependencies-original') + ';' + path.join(I.root, lombok), '-d', raw, compilerInput];
const compiled = run('h1-compile', jdk + '/javac.exe', args);
function files(dir) { return fs.readdirSync(dir, { withFileTypes: true }).flatMap(d => d.isDirectory() ? files(path.join(dir, d.name)) : [path.join(dir, d.name)]); }
const emitted = files(raw).filter(p => p.endsWith('.class')).map(p => ({ entry: path.relative(raw, p).replaceAll('\\', '/'), bytes: fs.statSync(p).size, sha256: I.hash(fs.readFileSync(p)) }));
I.save('h1-emitted.json', { compilerExit: compiled.status, sourceCount: 1, emitted, completeOriginalClosure: originalClosure, completeEmittedClosure: emitted.map(r => r.entry).sort().join('\n') === [...originalClosure].sort().join('\n') });
if (emitted.length) {
  run('h1-raw-javap', jdk + '/javap.exe', ['-v', '-p', '-c', '-s', '-classpath', raw, owner.replaceAll('/', '.')]);
  run('h1-raw-strict', jdk + '/java.exe', ['-Xmx768m', path.join(I.root, verifier), '--original', path.join(I.root, 'lunar-original.jar'), '--recompiled', raw, '--output', path.join(own, 'evidence/h1-raw-strict-full.json')]);
  const strict = JSON.parse(fs.readFileSync(path.join(own, 'evidence/h1-raw-strict-full.json'), 'utf8'));
  console.log(JSON.stringify(Object.fromEntries(Object.entries(strict).filter(([k]) => !['original_only'].includes(k))), null, 2));
}
I.save('commands.json', commands);
console.log(JSON.stringify({ owner, compiled: compiled.status, emitted: emitted.length, supplierCount: supplierRows.length }));
