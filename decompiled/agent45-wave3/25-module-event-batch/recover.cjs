'use strict';

const I = require('./inspect.cjs');
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');

const own = __dirname;
const build = path.join(I.root, 'fabric-mod/build/agent45-wave3/25-module-event-batch/attempt-05');
if (fs.existsSync(build)) throw Error('Build destination already exists; use a fresh attempt');

const owner = 'com/moonsworth/lunar/client/util/HCHOIHIRCROIOHHRHIOIOIOORRRIRC';
const entry = owner + '.class';
const candidate = I.candidates.find(x => x.owner === owner);
if (!candidate) throw Error('Selected owner is not in the disjoint inspection candidate set');
if (candidate.closure.length !== 1 || candidate.closure[0] !== entry) throw Error('Selected closure is not exactly one class');
if (I.admitted.has(entry) || I.priorExcluded.has(entry)) throw Error('Selected owner overlaps admission or prior event exclusions');

function put(dest, bytes) {
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.writeFileSync(dest, bytes);
}
function rel(p) { return path.relative(I.root, p).replaceAll('\\', '/'); }
function readText(p) { return fs.readFileSync(path.join(I.root, p), 'utf8'); }

function classHeader(bytes) {
  if (bytes.readUInt32BE(0) !== 0xcafebabe) throw Error('Bad classfile');
  const cpv = new Array(bytes.readUInt16BE(8));
  let p = 10;
  for (let i = 1; i < cpv.length; i++) {
    const tag = bytes[p++];
    if (tag === 1) { const n = bytes.readUInt16BE(p); p += 2; cpv[i] = bytes.toString('utf8', p, p + n); p += n; }
    else if (tag === 7) { cpv[i] = { name: bytes.readUInt16BE(p) }; p += 2; }
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) p += 4;
    else if ([5, 6].includes(tag)) { p += 8; i++; }
    else if ([8, 16, 19, 20].includes(tag)) p += 2;
    else if (tag === 15) p += 3;
    else throw Error(`Unsupported constant-pool tag ${tag}`);
  }
  const utf = i => typeof cpv[i] === 'string' ? cpv[i] : null;
  const name = i => cpv[i] && utf(cpv[i].name);
  const access = bytes.readUInt16BE(p);
  const thisName = name(bytes.readUInt16BE(p + 2));
  const superName = name(bytes.readUInt16BE(p + 4));
  const count = bytes.readUInt16BE(p + 6);
  const interfaces = [];
  for (let i = 0; i < count; i++) interfaces.push(name(bytes.readUInt16BE(p + 8 + i * 2)));
  const referenced = new Set();
  for (let i = 1; i < cpv.length; i++) {
    if (cpv[i] && typeof cpv[i] === 'object' && cpv[i].name) {
      const n = utf(cpv[i].name);
      if (n && /^[^\[]+(?:\/[^\[]+)+$/.test(n)) referenced.add(n);
    }
  }
  return { major: bytes.readUInt16BE(6), access, thisName, superName, interfaces, referenced: [...referenced].sort() };
}

const sourcePath = candidate.source;
const sourceBytes = I.read(sourcePath);
const rawSourcePath = candidate.raw;
const rawSourceBytes = I.read(rawSourcePath);
const sourceText = sourceBytes.toString('utf8');
const originalBytes = I.zip.get(entry).bytes();
const originalHeader = classHeader(originalBytes);
const originalClosure = candidate.closure.slice().sort();

const sourceImports = [...sourceText.matchAll(/^import\s+([\w.]+);/gm)]
  .map(m => m[1].replaceAll('.', '/'))
  .filter(n => !n.startsWith('java/') && !n.startsWith('javax/') && !n.startsWith('lombok/'));
const supplierOwners = new Set();
const supplierRows = [];
const queue = sourceImports.slice();
const dependencyNotes = [];
function addSupplierClass(name, bytes) {
  if (supplierOwners.has(name)) return;
  if (originalClosure.includes(name + '.class')) throw Error(`Selected closure reached as supplier: ${name}`);
  supplierOwners.add(name);
  const header = classHeader(bytes);
  const dest = path.join(build, 'dependencies-original', name + '.class');
  put(dest, bytes);
  supplierRows.push({ owner: name, entry: name + '.class', bytes: bytes.length, sha256: I.hash(bytes), originalJar: 'lunar-original.jar', ...header });
  if (header.superName && header.superName !== 'java/lang/Object') queue.push(header.superName);
  for (const itf of header.interfaces) queue.push(itf);
}
while (queue.length) {
  let name = queue.shift();
  if (!name || name === owner || supplierOwners.has(name)) continue;
  let bytes = I.zip.get(name + '.class')?.bytes();
  if (!bytes && name.includes('.')) {
    const parts = name.split('/');
    for (let cut = parts.length - 1; cut > 0 && !bytes; cut--) {
      const outer = parts.slice(0, cut).join('/');
      const nested = parts.slice(cut).join('$');
      const alternative = outer + '$' + nested;
      bytes = I.zip.get(alternative + '.class')?.bytes();
      if (bytes) name = alternative;
    }
  }
  if (!bytes) {
    dependencyNotes.push({ requested: name, status: 'not-in-original-jar' });
    continue;
  }
  const header = classHeader(bytes);
  const importedRoot = name.split('$')[0];
  const importedClosure = I.closure(importedRoot);
  if (importedClosure.length > 1) {
    for (const nestedEntry of importedClosure) {
      const nestedName = nestedEntry.slice(0, -'.class'.length);
      addSupplierClass(nestedName, I.zip.get(nestedEntry).bytes());
    }
  } else {
    addSupplierClass(name, bytes);
  }
  for (const ref of header.referenced) {
    if (!ref.startsWith('java/') && !ref.startsWith('javax/') && !ref.startsWith('lombok/') && ref !== owner) {
      // Constant-pool references are retained as a diagnostic frontier. Only imports and hierarchy
      // classes are materialized, so the isolated compiler path never becomes the original JAR.
      if (sourceImports.includes(ref)) queue.push(ref);
    }
  }
}

put(path.join(own, 'sources', owner + '.java'), sourceBytes);
put(path.join(own, 'sources', 'readable', owner + '.java'), sourceBytes);
put(path.join(own, 'sources', 'raw', owner + '.java'), rawSourceBytes);
put(path.join(own, 'evidence', 'original', entry), originalBytes);
const lombok = 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar';
I.read(lombok);
const fastutil = 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar';
const fastutilBytes = I.read(fastutil);
const fastutilCopy = path.join(build, 'dependencies-external', 'fastutil-8.5.15.jar');
put(fastutilCopy, fastutilBytes);
const verifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
I.read(verifier);
const reservationCheck = I.candidateAudit.find(x => x.owner === owner);
if (!reservationCheck || reservationCheck.reservationOverlap.length || reservationCheck.admittedOverlap.length || reservationCheck.priorEventOverlap.length) {
  throw Error('Selected owner does not pass the complete admission, event-family and reservation audit');
}

const selection = {
  schema: 'task25-module-event-batch-selection-v1',
  candidate: {
    owner, entry, pipeline: 'ordinary', sourcePath, sourceSha256: I.hash(sourceBytes), rawSourcePath, rawSourceSha256: I.hash(rawSourceBytes), byteIdenticalRawReadable: sourceBytes.equals(rawSourceBytes), sourceEdits: [],
    originalClosure, originalClass: { bytes: originalBytes.length, sha256: I.hash(originalBytes), ...originalHeader },
  },
  admissionHead: { ordinary: [...I.admitted.values()].filter(x => x.pipeline === 'ordinary').length, adapted: [...I.admitted.values()].filter(x => x.pipeline === 'adapted').length, union: I.admitted.size },
  exclusionAudit: {
    priorEventEntries: I.priorExcluded.size,
    priorOwnerRoots: I.priorOwnerRoots.size,
    reservations: I.reservationReports,
    registrationOwnersChecked: I.candidateAudit.length,
    selectedOwnerCheck: reservationCheck,
    disjoint: true,
    pendingOwner: I.pendingOwner,
  },
  registrationRows: I.registrationRows.filter(r => r.source_class === owner),
  supplierPolicy: 'Exact original classfiles for source imports and their superclass/interface hierarchy only; original JAR is never a compiler classpath entry.',
  suppliers: supplierRows,
  externalDependencies: [{ path: fastutil, version: '8.5.15', bytes: fastutilBytes.length, sha256: I.hash(fastutilBytes), copiedToBuild: rel(fastutilCopy), provenance: 'Existing repository production-smoke library; read-only input.' }],
  dependencyNotes,
};
I.save('selection.json', selection);
I.save('input-pins.json', I.pins);

const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const commands = [];
function run(label, executable, args) {
  const started = new Date().toISOString();
  const command = { executable, arguments: args, cwd: I.root };
  I.save(label + '-command.json', command);
  const r = cp.spawnSync(executable, args, { cwd: I.root, encoding: 'utf8', timeout: 120000, windowsHide: true });
  const stdout = Buffer.from(r.stdout || '', 'utf8');
  const stderr = Buffer.from(r.stderr || '', 'utf8');
  put(path.join(own, 'evidence', label + '-stdout.log'), stdout);
  put(path.join(own, 'evidence', label + '-stderr.log'), stderr);
  const receipt = {
    ...command,
    startedUtc: started,
    finishedUtc: new Date().toISOString(),
    exitCode: r.status,
    signal: r.signal,
    error: r.error?.message || null,
    stdout: { path: rel(path.join(own, 'evidence', label + '-stdout.log')), bytes: stdout.length, sha256: I.hash(stdout) },
    stderr: { path: rel(path.join(own, 'evidence', label + '-stderr.log')), bytes: stderr.length, sha256: I.hash(stderr) },
  };
  I.save(label + '-result.json', receipt);
  commands.push({ label, ...receipt });
  return r;
}

run('java-version', jdk + '/java.exe', ['-version']);
run('javac-version', jdk + '/javac.exe', ['-version']);
const originalJavap = run('original-javap', jdk + '/javap.exe', ['-v', '-p', '-c', '-s', '-classpath', path.join(I.root, 'lunar-original.jar'), owner.replaceAll('/', '.')]);
if (originalJavap.status !== 0) throw Error('Original javap failed');
const fastutilJavap = run('fastutil-pair-javap', jdk + '/javap.exe', ['-v', '-p', '-s', '-classpath', fastutilCopy, 'it.unimi.dsi.fastutil.Pair']);
if (fastutilJavap.status !== 0) throw Error('Pinned Fastutil Pair javap failed');

const raw = path.join(build, 'raw');
const empty = path.join(build, 'empty-sourcepath');
fs.mkdirSync(raw, { recursive: true });
fs.mkdirSync(empty, { recursive: true });
const classpath = path.join(build, 'dependencies-original') + ';' + path.join(I.root, lombok) + ';' + fastutilCopy;
const compileArgs = ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', empty, '-classpath', classpath, '-d', raw, path.join(own, 'sources', owner + '.java')];
const compiled = run('compile', jdk + '/javac.exe', compileArgs);

function files(dir) {
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(d => d.isDirectory() ? files(path.join(dir, d.name)) : [path.join(dir, d.name)]);
}
const emitted = files(raw).filter(p => p.endsWith('.class')).map(p => ({ entry: rel(path.relative(raw, p)), bytes: fs.statSync(p).size, sha256: I.hash(fs.readFileSync(p)) })).sort((a, b) => a.entry.localeCompare(b.entry));
const emittedEntries = emitted.map(x => x.entry).sort();
const closureMatches = JSON.stringify(emittedEntries) === JSON.stringify(originalClosure);
I.save('emitted.json', { compilerExit: compiled.status, sourceCount: 1, emitted, expectedClosure: originalClosure, closureMatches });

let strict = null;
if (compiled.status === 0 && closureMatches) {
  const rawJavap = run('raw-javap', jdk + '/javap.exe', ['-v', '-p', '-c', '-s', '-classpath', raw, owner.replaceAll('/', '.')]);
  if (rawJavap.status !== 0) throw Error('Raw javap failed');
  const strictPath = path.join(own, 'evidence', 'strict.json');
  const strictRun = run('strict', jdk + '/java.exe', ['-Xmx768m', path.join(I.root, verifier), '--original', path.join(I.root, 'lunar-original.jar'), '--recompiled', raw, '--output', strictPath]);
  if (!fs.existsSync(strictPath)) throw Error(`Strict verifier did not write ${strictPath}`);
  strict = JSON.parse(fs.readFileSync(strictPath, 'utf8'));
  if (strictRun.status !== 0 && strictRun.status !== 1) throw Error('Strict verifier fatal exit');
}
I.save('commands.json', commands);

const status = compiled.status === 0 && closureMatches && strict && strict.matched === 1 && strict.mismatched === 0 && strict.unresolved === 0
  ? 'RECOVERED_ONE_NEW_ORDINARY_COMPLETE_CLOSURE_PENDING_ADMISSION'
  : 'BLOCKED_OR_MISMATCH';
const result = {
  schema: 'agent45-wave3-task25-module-event-batch-v1', task: 25, status,
  scope: rel(own), buildScope: rel(build), owner, entry, pipeline: 'ordinary',
  baseline: selection.admissionHead, source: { readable: sourcePath, readableSha256: I.hash(sourceBytes), raw: rawSourcePath, rawSha256: I.hash(rawSourceBytes), byteIdenticalRawReadable: sourceBytes.equals(rawSourceBytes), sourceEdits: [] },
  original: { jar: 'lunar-original.jar', jarSha256: I.hash(I.read('lunar-original.jar')), classSha256: I.hash(originalBytes), closure: originalClosure },
  candidate: { completeSourceClosure: originalClosure, emittedClosure: emittedEntries, emitted, closureMatches, coordinatorAdmitted: false },
  compiler: { compiler: 'Eclipse Temurin javac 21.0.11.10-hotspot', release: 17, options: compileArgs, sourceCount: 1, emittedCount: emitted.length, exitCode: compiled.status, diagnostics: { stdout: rel(path.join(own, 'evidence/compile-stdout.log')), stderr: rel(path.join(own, 'evidence/compile-stderr.log')) } },
  verifier: strict ? { policy: 'resolved-class-structure-v1', selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched, unresolved: strict.unresolved, originalMissing: strict.original_missing, exitCode: commands.find(x => x.label === 'strict')?.exitCode, report: rel(path.join(own, 'evidence/strict.json')), unchanged: true } : null,
  staticEventEvidence: { index: 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv', rows: selection.registrationRows, activationProven: false, runtimeDeliveryProven: false },
  suppliers: supplierRows,
  externalDependencies: selection.externalDependencies,
  dependencyNotes,
  commands: rel(path.join(own, 'evidence/commands.json')),
  selection: rel(path.join(own, 'evidence/selection.json')),
  inputPins: rel(path.join(own, 'evidence/input-pins.json')),
  inventories: { taskOwned: 'decompiled/agent45-wave3/25-module-event-batch/inventory.json', buildOwned: 'decompiled/agent45-wave3/25-module-event-batch/build-inventory.json' },
  limits: ['Structural equality is not byte identity or runtime proof.', 'Supplier classfiles are lookup-only and are not counted as new identities.', 'No target/client/native code was executed and no network was used.', 'The pending wave-2 owner remains separate and was not recounted.'],
};
fs.writeFileSync(path.join(own, 'result.json'), JSON.stringify(result, null, 2) + '\n');

if (require.main === module) console.log(JSON.stringify({ status, owner, compiled: compiled.status, emitted: emitted.length, strict: strict && { selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched, unresolved: strict.unresolved } }, null, 2));
