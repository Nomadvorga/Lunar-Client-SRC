'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const cp = require('node:child_process');

const ROOT = path.resolve(__dirname, '../../..');
const TASK = path.relative(ROOT, __dirname).replace(/\\/g, '/');
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const CURRENT_VERIFIER = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const HISTORICAL_VERIFIER = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const ORIGINAL = 'lunar-original.jar';
const ADMISSION_HEAD = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';
const RESERVATIONS = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';

function abs(p) { return path.resolve(ROOT, p); }
function rel(p) { return path.relative(ROOT, p).replace(/\\/g, '/'); }
function sha(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function assert(ok, message) { if (!ok) throw Error(message); }
function owned(p) {
  const q = path.relative(__dirname, abs(p));
  assert(q !== '..' && !q.startsWith('..' + path.sep) && !path.isAbsolute(q), 'write outside task: ' + p);
  return abs(p);
}
function write(p, data) {
  const q = owned(p);
  fs.mkdirSync(path.dirname(q), {recursive: true});
  fs.writeFileSync(q, data);
}
function json(p, value) { write(p, JSON.stringify(value, null, 2) + '\n'); }
function load(p) { return JSON.parse(fs.readFileSync(abs(p), 'utf8')); }
function pin(p) {
  const b = fs.readFileSync(abs(p));
  return {path: rel(abs(p)), bytes: b.length, sha256: sha(b)};
}
function files(p) {
  const q = abs(p);
  if (!fs.existsSync(q)) return [];
  return fs.readdirSync(q, {withFileTypes: true}).flatMap(e => {
    const child = p + '/' + e.name;
    assert(!e.isSymbolicLink(), 'symbolic link in owned tree: ' + child);
    return e.isDirectory() ? files(child) : [child];
  }).sort();
}
function copyTree(src, dst) {
  const st = fs.statSync(src);
  if (st.isDirectory()) {
    fs.mkdirSync(dst, {recursive: true});
    for (const e of fs.readdirSync(src, {withFileTypes: true})) {
      assert(!e.isSymbolicLink(), 'symbolic link in control input: ' + src);
      copyTree(path.join(src, e.name), path.join(dst, e.name));
    }
  } else {
    fs.mkdirSync(path.dirname(dst), {recursive: true});
    fs.copyFileSync(src, dst);
  }
}

const crcTable = Uint32Array.from({length: 256}, (_, n) => {
  for (let k = 0; k < 8; k++) n = n & 1 ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
  return n >>> 0;
});
function crc32(b) { let c = 0xffffffff; for (const x of b) c = crcTable[(c ^ x) & 255] ^ (c >>> 8); return (c ^ 0xffffffff) >>> 0; }
function safeEntry(s) { return s && !/[:\\]/.test(s) && !s.startsWith('/') && s.split('/').every(x => x && x !== '.' && x !== '..'); }
function zipRead(p) {
  const b = fs.readFileSync(abs(p));
  let end = b.length - 22;
  while (end >= Math.max(0, b.length - 65557) && b.readUInt32LE(end) !== 0x06054b50) end--;
  assert(end >= 0, 'ZIP end missing: ' + p);
  assert(b.readUInt16LE(end + 4) === 0 && b.readUInt16LE(end + 6) === 0, 'split ZIP');
  const count = b.readUInt16LE(end + 10);
  assert(count < 65535, 'ZIP64 not supported by static extractor');
  let at = b.readUInt32LE(end + 16); const entries = new Map();
  for (let i = 0; i < count; i++) {
    assert(b.readUInt32LE(at) === 0x02014b50, 'bad ZIP directory');
    const method = b.readUInt16LE(at + 10), crc = b.readUInt32LE(at + 16);
    const compressed = b.readUInt32LE(at + 20), size = b.readUInt32LE(at + 24);
    const nl = b.readUInt16LE(at + 28), xl = b.readUInt16LE(at + 30), cl = b.readUInt16LE(at + 32);
    const name = b.toString('utf8', at + 46, at + 46 + nl), offset = b.readUInt32LE(at + 42);
    assert(!entries.has(name), 'duplicate ZIP entry: ' + name);
    entries.set(name, {name, method, crc, compressed, size, offset});
    at += 46 + nl + xl + cl;
  }
  function read(name) {
    const e = entries.get(name);
    assert(e && safeEntry(name), 'missing or unsafe ZIP entry: ' + name);
    assert(b.readUInt32LE(e.offset) === 0x04034b50, 'bad local ZIP header');
    const start = e.offset + 30 + b.readUInt16LE(e.offset + 26) + b.readUInt16LE(e.offset + 28);
    const data = b.subarray(start, start + e.compressed);
    const out = e.method === 0 ? Buffer.from(data) : e.method === 8 ? zlib.inflateRawSync(data) : null;
    assert(out && out.length === e.size && crc32(out) === e.crc, 'ZIP content/CRC failure: ' + name);
    return out;
  }
  return {entries, read, sha256: sha(b)};
}
function zipWrite(p, rows) {
  const locals = [], central = []; let offset = 0;
  assert(rows.length < 65535, 'ZIP64 output not supported');
  for (const {entry, bytes} of rows.slice().sort((a, b) => a.entry.localeCompare(b.entry, 'en'))) {
    assert(safeEntry(entry), 'unsafe output entry: ' + entry);
    const n = Buffer.from(entry), compressed = zlib.deflateRawSync(bytes), crc = crc32(bytes);
    const h = Buffer.alloc(30); h.writeUInt32LE(0x04034b50); h.writeUInt16LE(20, 4); h.writeUInt16LE(0x800, 6);
    h.writeUInt16LE(8, 8); h.writeUInt16LE(33, 12); h.writeUInt32LE(crc, 14);
    h.writeUInt32LE(compressed.length, 18); h.writeUInt32LE(bytes.length, 22); h.writeUInt16LE(n.length, 26);
    locals.push(h, n, compressed);
    const c = Buffer.alloc(46); c.writeUInt32LE(0x02014b50); c.writeUInt16LE(20, 4); c.writeUInt16LE(20, 6);
    c.writeUInt16LE(0x800, 8); c.writeUInt16LE(8, 10); c.writeUInt16LE(33, 14); c.writeUInt32LE(crc, 16);
    c.writeUInt32LE(compressed.length, 20); c.writeUInt32LE(bytes.length, 24); c.writeUInt16LE(n.length, 28); c.writeUInt32LE(offset, 42);
    central.push(c, n); offset += h.length + n.length + compressed.length;
  }
  const directory = Buffer.concat(central), end = Buffer.alloc(22); end.writeUInt32LE(0x06054b50);
  end.writeUInt16LE(rows.length, 8); end.writeUInt16LE(rows.length, 10); end.writeUInt32LE(directory.length, 12); end.writeUInt32LE(offset, 16);
  write(p, Buffer.concat([...locals, directory, end]));
  const reopened = zipRead(p); assert(reopened.entries.size === rows.length, 'ZIP count');
  for (const r of rows) assert(reopened.read(r.entry).equals(r.bytes), 'ZIP roundtrip: ' + r.entry);
  return pin(p);
}

// Metadata-only class reader. It never defines or loads a target class.
function classInfo(b) {
  let at = 0;
  const u1 = () => b.readUInt8(at++);
  const u2 = () => { const x = b.readUInt16BE(at); at += 2; return x; };
  const u4 = () => { const x = b.readUInt32BE(at); at += 4; return x; };
  assert(u4() === 0xcafebabe, 'bad class header');
  const minor = u2(), major = u2(), count = u2(), pool = [];
  for (let i = 1; i < count; i++) {
    const tag = u1();
    if (tag === 1) { const n = u2(); pool[i] = {tag, text: b.toString('utf8', at, at + n)}; at += n; }
    else if ([7, 8, 16, 19, 20].includes(tag)) pool[i] = {tag, index: u2()};
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) { pool[i] = {tag}; at += 4; }
    else if (tag === 5 || tag === 6) { pool[i] = {tag}; at += 8; i++; }
    else if (tag === 15) { pool[i] = {tag}; at += 3; }
    else throw Error('unknown constant-pool tag ' + tag);
  }
  const utf = i => i ? pool[i].text : null;
  const cls = i => i ? utf(pool[i].index) : null;
  function attrs() {
    const a = [];
    for (let n = u2(); n; n--) { const name = utf(u2()), size = u4(), start = at; at += size; a.push({name, size, bytes: b.subarray(start, at)}); }
    return a;
  }
  const access = u2(), name = cls(u2()), superclass = cls(u2()), interfaces = [];
  for (let n = u2(); n; n--) interfaces.push(cls(u2()));
  function members() {
    const rows = [];
    for (let n = u2(); n; n--) {
      const access = u2(), memberName = utf(u2()), descriptor = utf(u2()), a = attrs();
      rows.push({name: memberName, descriptor, access, attributes: a.map(x => ({name: x.name, bytes: x.size, sha256: sha(x.bytes)}))});
    }
    return rows;
  }
  const fields = members(), methods = members(), attributes = attrs(), innerClasses = [];
  for (const a of attributes.filter(x => x.name === 'InnerClasses')) {
    for (let n = a.bytes.readUInt16BE(0), off = 2; n; n--, off += 8) {
      innerClasses.push({inner: cls(a.bytes.readUInt16BE(off)), outer: cls(a.bytes.readUInt16BE(off + 2)), innerName: utf(a.bytes.readUInt16BE(off + 4)), access: a.bytes.readUInt16BE(off + 6)});
    }
  }
  const get = n => attributes.find(a => a.name === n)?.bytes;
  const nest = get('NestMembers'), nestMembers = [];
  if (nest) for (let n = nest.readUInt16BE(0), off = 2; n; n--, off += 2) nestMembers.push(cls(nest.readUInt16BE(off)));
  assert(at === b.length, 'trailing class bytes: ' + name);
  return {name, minor, major, access, superclass, interfaces, fields, methods,
    attributes: attributes.map(a => ({name: a.name, bytes: a.size, sha256: sha(a.bytes)})),
    innerClasses, nestHost: get('NestHost') ? cls(get('NestHost').readUInt16BE(0)) : null,
    nestMembers, enclosingClass: get('EnclosingMethod') ? cls(get('EnclosingMethod').readUInt16BE(0)) : null};
}

function run(name, executable, args, role, outputs = []) {
  const stem = TASK + '/commands/' + name;
  assert(!fs.existsSync(abs(stem + '.json')), 'receipt already exists: ' + name);
  const command = {schema: 'actual-command-receipt-v1', name, role, executable,
    executable_sha256: pin(executable).sha256, arguments: args, working_directory: ROOT,
    shell: false, started_utc: new Date().toISOString(), controller: pin(TASK + '/run.cjs')};
  const env = {...process.env};
  for (const n of ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH']) delete env[n];
  command.sanitized_environment_names = ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH'];
  const r = cp.spawnSync(executable, args, {cwd: ROOT, shell: false, encoding: null, maxBuffer: 64 * 1024 * 1024, timeout: 120000, env});
  write(stem + '.stdout.log', r.stdout || Buffer.alloc(0));
  write(stem + '.stderr.log', r.stderr || Buffer.alloc(0));
  Object.assign(command, {finished_utc: new Date().toISOString(), exit_code: r.status, signal: r.signal,
    spawn_error: r.error ? {code: r.error.code, message: r.error.message} : null,
    stdout: pin(stem + '.stdout.log'), stderr: pin(stem + '.stderr.log'),
    outputs: outputs.filter(p => fs.existsSync(abs(p))).map(pin)});
  json(stem + '.json', command);
  console.log(name + ': exit=' + r.status + (r.stdout?.length ? ' ' + r.stdout.toString('utf8').trim().slice(0, 220) : ''));
  return command;
}

const targets = [
  {owner: 'com/lunarclient/apollo/tntcountdown/v1/SetTntCountdownMessageOrBuilder', id: 'set-tnt-countdown-orbuilder'},
  {owner: 'com/lunarclient/apollo/staffmod/v1/DisableStaffModsMessageOrBuilder', id: 'disable-staff-mods-orbuilder'},
  {owner: 'com/lunarclient/apollo/staffmod/v1/EnableStaffModsMessageOrBuilder', id: 'enable-staff-mods-orbuilder'}
];
const expected = targets.map(x => x.owner + '.class').sort();

// ---------- preflight, exact exclusions, and static original-JAR evidence ----------
const protectedPins = [];
function protect(p, expectedSha) {
  const x = pin(p); if (expectedSha) assert(x.sha256 === expectedSha, 'protected hash mismatch: ' + p); protectedPins.push(x); return x;
}
const originalPin = protect(ORIGINAL, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const currentPin = protect(CURRENT_VERIFIER, '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
const historicalPin = protect(HISTORICAL_VERIFIER, 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
protect('decompiled/agent30-wave4/README.md');
protect('decompiled/agent30-wave4/tasks.json');
protect('fabric-mod/docs/deobfuscation/README.md');
const head = load(ADMISSION_HEAD), reservation = load(RESERVATIONS);
const admissionPins = [protect(ADMISSION_HEAD), protect(RESERVATIONS)];
const admitted = new Set(reservation.admitted_entries.map(x => x.entry));
const admissionRows = [];
function manifestRows(x) {
  for (const k of ['classes', 'accepted', 'entries', 'rows']) if (Array.isArray(x[k]) && x[k].length) return x[k].map(v => typeof v === 'string' ? {entry: v} : v);
  throw Error('contribution has no exact class rows');
}
for (let i = 1; i <= 21; i++) {
  const p = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
  const a = load(p), cpPath = a.contribution.path, m = load(cpPath), rows = manifestRows(m);
  const ap = protect(p), mp = protect(cpPath, a.contribution.sha256);
  assert(rows.length === a.contribution.new_union, 'admission contribution row count: ' + p);
  const exactEntries = rows.map(row => {
    assert(typeof row.entry === 'string' && row.entry.endsWith('.class'), 'invalid admitted identity');
    return row.entry;
  });
  assert(new Set(exactEntries).size === exactEntries.length, 'duplicate identity within contribution: ' + p);
  const overlapBefore = exactEntries.filter(entry => admitted.has(entry));
  for (const entry of exactEntries) admitted.add(entry);
  admissionRows.push({admission: ap, contribution: mp, entries: exactEntries.sort(), overlap_with_reservation_or_prior_rows: overlapBefore.sort(), counts: a.current});
}
assert(admitted.size === 705, 'reconstructed admission union is ' + admitted.size + ', expected 705');
assert(head.current.union === 705 && head.current.ordinary === 359 && head.current.adapted === 346, 'admissions-021 current count mismatch');
const pending = new Set((reservation.unadmitted_v10_proposal_entries || []).map(x => x.entry));
const reservedRoots = new Set(reservation.reserved_source_owner_roots || []);
const selectedOverlap = expected.filter(x => admitted.has(x) || pending.has(x));
const selectedOwners = targets.map(x => x.owner);
const ownerOverlap = selectedOwners.filter(x => reservedRoots.has(x) || admitted.has(x + '.class') || pending.has(x + '.class'));
assert(!selectedOverlap.length && !ownerOverlap.length, 'selected owner overlaps admission or pending reservation');
json(TASK + '/evidence/exclusions.json', {schema: 'wave4-task15-exact-identity-exclusion-v1',
  baseline: {head: admissionPins[0], ordinary: 359, adapted: 346, union: 705},
  reservation_snapshot: admissionPins[1], reconstructed_admitted_count: admitted.size,
  admitted_entries: [...admitted].sort(), pending_proposal_entries: [...pending].sort(),
  reserved_source_owner_roots: [...reservedRoots].sort(), admissions: admissionRows,
  selected_entries: expected, selected_owners: selectedOwners,
  selected_entry_overlap: selectedOverlap, selected_owner_overlap: ownerOverlap,
  method: 'admissions-001..021 exact contribution rows plus cycle-v11 admitted entries; pending and owner-root exclusions from the pinned reservation snapshot'});
const exclusionsPin = pin(TASK + '/evidence/exclusions.json');

for (const n of ['java.exe', 'javac.exe', 'javap.exe', 'jar.exe']) protect(JDK + '/bin/' + n);
for (const n of ['release', 'lib/modules', 'lib/ct.sym', 'bin/server/jvm.dll']) protect(JDK + '/' + n);
const originalZip = zipRead(ORIGINAL);
const originalEntries = [...originalZip.entries.keys()].filter(x => x.endsWith('.class')).sort();
assert(originalEntries.length === 17432, 'original class count changed: ' + originalEntries.length);
write(TASK + '/evidence/original-class-entries.txt', originalEntries.join('\n') + '\n');
const selectedSet = new Set(expected), ownerSet = new Set(selectedOwners);
const metadata = [], reverseOwnerReferences = [];
for (const entry of originalEntries) {
  const info = classInfo(originalZip.read(entry));
  if (selectedSet.has(entry)) metadata.push({entry, bytes: originalZip.entries.get(entry).size, sha256: sha(originalZip.read(entry)), ...info});
  if ((info.nestHost && ownerSet.has(info.nestHost)) || (info.enclosingClass && ownerSet.has(info.enclosingClass)) || info.innerClasses.some(x => ownerSet.has(x.outer))) {
    reverseOwnerReferences.push({entry, nestHost: info.nestHost, enclosingClass: info.enclosingClass, innerClasses: info.innerClasses.filter(x => ownerSet.has(x.outer))});
  }
}
assert(metadata.length === targets.length && !reverseOwnerReferences.length, 'selected metadata or reverse owner closure failed');
for (const m of metadata) {
  const owner = m.entry.slice(0, -6), closure = originalEntries.filter(x => x === m.entry || x.startsWith(owner + '$'));
  assert(closure.length === 1, 'non-singleton owner closure: ' + owner);
  assert(m.major === 52 && m.access === 0x601 && !m.fields.length && m.methods.every(x => x.access === 0x401 && !x.attributes.some(a => a.name === 'Code')), 'unexpected OrBuilder shape: ' + owner);
  write(TASK + '/evidence/original-static/' + m.entry, originalZip.read(m.entry));
}
json(TASK + '/evidence/original-metadata.json', {schema: 'static-original-owner-metadata-v1', original: originalPin,
  original_class_entries: originalEntries.length, whole_jar_reverse_owner_metadata_scan: {parsed: originalEntries.length, matching: reverseOwnerReferences}, selected: metadata});
const originalSelectedSlice = zipWrite(TASK + '/evidence/original-selected.zip', expected.map(entry => ({entry, bytes: originalZip.read(entry)})));
for (const target of targets) {
  const javaPath = target.owner + '.java';
  const rawPath = 'decompiled/render-complete/raw/' + javaPath;
  const readablePath = 'decompiled/render-complete/readable/' + javaPath;
  const raw = protect(rawPath), readable = protect(readablePath);
  assert(raw.sha256 === readable.sha256, 'raw/readable source differs: ' + target.owner);
  const sourceBytes = fs.readFileSync(abs(rawPath));
  write(TASK + '/sources/cfr-raw/' + javaPath, sourceBytes);
  write(TASK + '/sources/cfr-readable/' + javaPath, fs.readFileSync(abs(readablePath)));
  target.raw = raw; target.readable = readable;
  target.compiler_input = pin(TASK + '/sources/cfr-raw/' + javaPath);
  target.expected_entries = [target.owner + '.class'];
  target.complete_original_owner = true;
}

// Genuine dependency supplier slice: original protobuf/common declarations and the referenced StaffMod enum,
// with all three selected owners absent. No generated stub or target class is supplied.
const supplierRows = originalEntries.filter(entry => !selectedSet.has(entry) && (
  entry.startsWith('com/google/protobuf/') || entry.startsWith('com/lunarclient/apollo/common/v1/') ||
  entry === 'com/lunarclient/apollo/staffmod/v1/StaffMod.class' || entry === 'com/lunarclient/apollo/staffmod/v1/StaffMod$1.class'))
  .map(entry => ({entry, bytes: originalZip.read(entry)}));
assert(supplierRows.some(x => x.entry === 'com/google/protobuf/MessageOrBuilder.class'), 'missing protobuf supplier');
assert(supplierRows.some(x => x.entry === 'com/lunarclient/apollo/common/v1/EntityId.class'), 'missing EntityId supplier');
assert(supplierRows.every(x => !selectedSet.has(x.entry)), 'selected class leaked into supplier');
const supplierZip = zipWrite(TASK + '/evidence/dependencies/original-suppliers-without-selected.zip', supplierRows);
json(TASK + '/evidence/dependencies/supplier-index.json', {schema: 'genuine-original-supplier-slice-v1', original: originalPin,
  selected_absent: expected.every(x => !supplierRows.some(y => y.entry === x)), rows: supplierRows.map(x => ({entry: x.entry, bytes: x.bytes.length, sha256: sha(x.bytes), byte_identical_to_original: true})), archive: supplierZip});

const selection = {schema: 'wave4-task15-tnt-staffmod-selection-v1', registered_utc: new Date().toISOString(),
  task: 15, scope: ['com/lunarclient/apollo/tntcountdown', 'com/lunarclient/apollo/staffmod'],
  hypothesis: 'Unmodified existing CFR declaration-only OrBuilder sources compile to the exact singleton original owner closures.',
  baseline: {head: admissionPins[0], ordinary: 359, adapted: 346, union: 705}, original: originalPin,
  current_verifier: currentPin, historical_verifier: historicalPin, expected_entries: expected,
  source_units: targets.map(x => ({owner: x.owner, raw: x.raw, readable: x.readable, compiler_input: x.compiler_input,
    expected_entries: x.expected_entries, complete_original_owner: x.complete_original_owner})),
  dependencies: supplierZip, exclusions: exclusionsPin, original_selected_slice: originalSelectedSlice,
  compiler_release: '8', compiler_flags: ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8'], transformations: [], claim: 'selection only; compilation and both strict gates pending'};
json(TASK + '/selection.json', selection);

const before = {schema: 'pre-use-protected-input-pins-v1', captured_utc: new Date().toISOString(),
  qualification: 'Pins precede compiler and verifier use in this task; only task-owned outputs are written.',
  files: protectedPins.concat(targets.flatMap(x => [x.raw, x.readable])).sort((a, b) => a.path.localeCompare(b.path))};
json(TASK + '/evidence/input-pins-before.json', before);
run('001-java-version', JDK + '/bin/java.exe', ['-version'], 'compiler/runtime version');
run('002-javac-version', JDK + '/bin/javac.exe', ['-version'], 'compiler version');
const javap = run('003-original-javap', JDK + '/bin/javap.exe', ['-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', abs(ORIGINAL), ...selectedOwners.map(x => x.replace(/\//g, '.'))], 'original JAR static member/descriptor/attribute evidence; no target loading');
assert(javap.exit_code === 0, 'javap failed');

// ---------- isolated compilation ----------
const emptySourcepath = TASK + '/evidence/empty-sourcepath';
fs.mkdirSync(abs(emptySourcepath), {recursive: true});
const output = TASK + '/build/classes';
fs.mkdirSync(abs(output), {recursive: true});
const compileArgs = ['-J-Xmx512m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-Xmaxerrs', '1000',
  '-sourcepath', abs(emptySourcepath), '-classpath', abs(supplierZip.path), '-d', abs(output), ...targets.map(x => abs(x.compiler_input.path))];
const compile = run('004-javac-selected', JDK + '/bin/javac.exe', compileArgs, 'isolated selected-owner compilation; Java 8 classfile target');
assert(compile.exit_code === 0, 'selected compilation failed');
const emitted = files(output).map(p => p.slice((TASK + '/build/classes/').length)).sort();
assert(JSON.stringify(emitted) === JSON.stringify(expected), 'emitted closure differs: ' + JSON.stringify(emitted));
json(TASK + '/evidence/compile-result.json', {schema: 'isolated-javac-result-v1', command: pin(TASK + '/commands/004-javac-selected.json'),
  compiler_executable: pin(JDK + '/bin/javac.exe'), sourcepath: abs(emptySourcepath), classpath_supplier: supplierZip,
  source_units: targets.map(x => x.compiler_input.path), expected_entries: expected, emitted_entries: emitted,
  emitted_count: emitted.length, compile_exit: compile.exit_code, classfile_target: 'Java 8 / major 52', target_or_native_execution: false, shared_tool_edits: false});

// ---------- unchanged positive strict gates ----------
function verifierArgs(source, report) { return ['-Xmx768m', abs(source), '--original', abs(ORIGINAL), '--recompiled', abs(output), '--output', abs(report)]; }
const current = run('005-current-strict', JDK + '/bin/java.exe', verifierArgs(CURRENT_VERIFIER, TASK + '/evidence/current-strict.json'), 'unchanged current strict structural verifier source launcher', [TASK + '/evidence/current-strict.json']);
const historical = run('006-historical-strict', JDK + '/bin/java.exe', verifierArgs(HISTORICAL_VERIFIER, TASK + '/evidence/historical-strict.json'), 'unchanged historical strict structural verifier source launcher', [TASK + '/evidence/historical-strict.json']);
assert(current.exit_code === 0 && historical.exit_code === 0, 'positive strict verifier failed');
const currentReport = load(TASK + '/evidence/current-strict.json'), historicalReport = load(TASK + '/evidence/historical-strict.json');
for (const [tag, report] of [['current', currentReport], ['historical', historicalReport]]) {
  assert(report.selected_scope_matches && report.selected === 3 && report.matched === 3 && report.mismatched === 0 && report.unresolved === 0 && report.original_missing === 0 && report.errors.length === 0, tag + ' strict counts failed');
  assert(JSON.stringify(report.results.map(x => x.entry).sort()) === JSON.stringify(expected), tag + ' strict entries differ');
}
json(TASK + '/evidence/strict-result.json', {schema: 'dual-unchanged-strict-result-v1', policy: 'resolved-class-structure-v1',
  current: {command: pin(TASK + '/commands/005-current-strict.json'), report: pin(TASK + '/evidence/current-strict.json'), exit_code: current.exit_code, selected: currentReport.selected, matched: currentReport.matched, mismatched: currentReport.mismatched, unresolved: currentReport.unresolved, original_missing: currentReport.original_missing, errors: currentReport.errors.length},
  historical: {command: pin(TASK + '/commands/006-historical-strict.json'), report: pin(TASK + '/evidence/historical-strict.json'), exit_code: historical.exit_code, selected: historicalReport.selected, matched: historicalReport.matched, mismatched: historicalReport.mismatched, unresolved: historicalReport.unresolved, original_missing: historicalReport.original_missing, errors: historicalReport.errors.length},
  target_classes_loaded_or_executed: false, status: 'PASS'});

// ---------- retained negative controls ----------
const first = expected[0];
const minorRoot = abs(TASK + '/build/control-minor-version');
copyTree(abs(output), minorRoot);
const minorFile = path.join(minorRoot, first);
const minorBytes = fs.readFileSync(minorFile); assert(minorBytes.readUInt16BE(4) === 0, 'unexpected positive minor version'); minorBytes.writeUInt16BE(1, 4); fs.writeFileSync(minorFile, minorBytes);
const negativeCurrent = run('007-negative-current', JDK + '/bin/java.exe', verifierArgs(CURRENT_VERIFIER, TASK + '/evidence/negative-current.json').map(x => x.replace(abs(output), minorRoot)), 'negative parser-rejection control; classfile minor version changed', [TASK + '/evidence/negative-current.json']);
const negativeHistorical = run('008-negative-historical', JDK + '/bin/java.exe', verifierArgs(HISTORICAL_VERIFIER, TASK + '/evidence/negative-historical.json').map(x => x.replace(abs(output), minorRoot)), 'negative parser-rejection control; classfile minor version changed', [TASK + '/evidence/negative-historical.json']);
assert(negativeCurrent.exit_code === 1 && negativeHistorical.exit_code === 1, 'parser negative did not fail closed');
const ncr = load(TASK + '/evidence/negative-current.json'), nhr = load(TASK + '/evidence/negative-historical.json');
assert(ncr.selected === 3 && ncr.matched === 2 && ncr.unresolved === 1 && nhr.selected === 3 && nhr.matched === 2 && nhr.unresolved === 1, 'parser negative counts');
const accessRoot = abs(TASK + '/build/control-tampered');
copyTree(abs(output), accessRoot);
const accessFile = path.join(accessRoot, first), accessBytes = fs.readFileSync(accessFile);
let cpAt = 8, cpCount = accessBytes.readUInt16BE(cpAt); cpAt += 2;
for (let i = 1; i < cpCount; i++) {
  const tag = accessBytes[cpAt++];
  if (tag === 1) { const n = accessBytes.readUInt16BE(cpAt); cpAt += 2 + n; }
  else if ([7, 8, 16, 19, 20].includes(tag)) cpAt += 2;
  else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) cpAt += 4;
  else if (tag === 5 || tag === 6) { cpAt += 8; i++; }
  else if (tag === 15) cpAt += 3;
  else throw Error('unsupported control constant-pool tag: ' + tag);
}
assert(accessBytes.readUInt16BE(cpAt) === 0x0601, 'unexpected interface flags'); accessBytes[cpAt] ^= 0x04; fs.writeFileSync(accessFile, accessBytes);
const accessCurrent = run('009-negative-access-current', JDK + '/bin/java.exe', verifierArgs(CURRENT_VERIFIER, TASK + '/evidence/negative-access-current.json').map(x => x.replace(abs(output), accessRoot)), 'negative structural control; ACC_ABSTRACT bit flipped', [TASK + '/evidence/negative-access-current.json']);
const accessHistorical = run('010-negative-access-historical', JDK + '/bin/java.exe', verifierArgs(HISTORICAL_VERIFIER, TASK + '/evidence/negative-access-historical.json').map(x => x.replace(abs(output), accessRoot)), 'negative structural control; ACC_ABSTRACT bit flipped', [TASK + '/evidence/negative-access-historical.json']);
assert(accessCurrent.exit_code === 1 && accessHistorical.exit_code === 1, 'access negative did not fail closed');
const acr = load(TASK + '/evidence/negative-access-current.json'), ahr = load(TASK + '/evidence/negative-access-historical.json');
assert(acr.selected === 3 && acr.matched === 2 && acr.mismatched === 1 && acr.unresolved === 0 && ahr.selected === 3 && ahr.matched === 2 && ahr.mismatched === 1 && ahr.unresolved === 0, 'access negative counts');
json(TASK + '/evidence/negative-controls.json', {schema: 'strict-negative-controls-v1', target_execution_or_loading: false, acceptance_effect: 'none',
  parser_rejection_probe: {tampered_entry: first, mutation: 'minor_version changed from 0 to 1', current: {command: pin(TASK + '/commands/007-negative-current.json'), report: pin(TASK + '/evidence/negative-current.json'), exit_code: negativeCurrent.exit_code, selected: ncr.selected, matched: ncr.matched, mismatched: ncr.mismatched, unresolved: ncr.unresolved}, historical: {command: pin(TASK + '/commands/008-negative-historical.json'), report: pin(TASK + '/evidence/negative-historical.json'), exit_code: negativeHistorical.exit_code, selected: nhr.selected, matched: nhr.matched, mismatched: nhr.mismatched, unresolved: nhr.unresolved}, outcome: 'fail-closed-unresolved'},
  structural_mismatch_probe: {tampered_entry: first, mutation: 'classfile ACC_ABSTRACT bit flipped from 1 to 0', current: {command: pin(TASK + '/commands/009-negative-access-current.json'), report: pin(TASK + '/evidence/negative-access-current.json'), exit_code: accessCurrent.exit_code, selected: acr.selected, matched: acr.matched, mismatched: acr.mismatched, unresolved: acr.unresolved}, historical: {command: pin(TASK + '/commands/010-negative-access-historical.json'), report: pin(TASK + '/evidence/negative-access-historical.json'), exit_code: accessHistorical.exit_code, selected: ahr.selected, matched: ahr.matched, mismatched: ahr.mismatched, unresolved: ahr.unresolved}, outcome: 'mismatch-rejected'}});

// ---------- final cross-checks and durable report ----------
const beforeMap = new Map(before.files.map(x => [x.path, x.sha256]));
const after = before.files.map(x => pin(x.path));
const changes = after.filter(x => beforeMap.get(x.path) !== x.sha256);
assert(!changes.length, 'protected input changed after use: ' + changes.map(x => x.path).join(', '));
json(TASK + '/evidence/input-pins-after.json', {schema: 'post-use-protected-input-pins-v1', captured_utc: new Date().toISOString(),
  compared_to: pin(TASK + '/evidence/input-pins-before.json'), all_pinned_inputs_unchanged: true, protected_inputs_unchanged: true,
  unchanged_count: after.length, changes: [], files: after.sort((a, b) => a.path.localeCompare(b.path))});
const originalMap = new Map(metadata.map(x => [x.entry, x]));
const positiveRows = expected.map(entry => {
  const original = pin(TASK + '/evidence/original-static/' + entry), recompiled = pin(TASK + '/build/classes/' + entry);
  assert(original.sha256 === originalMap.get(entry).sha256, 'original static hash changed: ' + entry);
  for (const report of [currentReport, historicalReport]) {
    const row = report.results.find(x => x.entry === entry);
    assert(row.status === 'MATCH' && row.original_sha256 === original.sha256 && row.recompiled_sha256 === recompiled.sha256, 'strict row mismatch: ' + entry);
  }
  return {entry, original, recompiled, current: 'MATCH', historical: 'MATCH'};
});
json(TASK + '/evidence/artifact-integrity.json', {schema: 'recovery-artifact-crosscheck-v1', captured_utc: new Date().toISOString(),
  source_units: targets.map(x => ({owner: x.owner, raw: x.raw, readable: x.readable, compiler_input: pin(x.compiler_input.path), expected_entries: x.expected_entries})),
  outputs: positiveRows, complete_emitted_inventory: JSON.stringify(emitted) === JSON.stringify(expected),
  original_selected_slice: pin(TASK + '/evidence/original-selected.zip'), supplier_slice: pin(TASK + '/evidence/dependencies/original-suppliers-without-selected.zip'),
  positive_strict_reports: [pin(TASK + '/evidence/current-strict.json'), pin(TASK + '/evidence/historical-strict.json')],
  negative_control_reports: [pin(TASK + '/evidence/negative-current.json'), pin(TASK + '/evidence/negative-historical.json'), pin(TASK + '/evidence/negative-access-current.json'), pin(TASK + '/evidence/negative-access-historical.json')],
  protected_inputs_unchanged: true});
const vineflower = pin('decompiled/tools/vineflower/vineflower-1.12.0.jar');
assert(vineflower.sha256 === '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d', 'Vineflower pin mismatch');
const strict = load(TASK + '/evidence/strict-result.json'), negative = load(TASK + '/evidence/negative-controls.json');
const result = {schema: 'agent30-wave4-task15-tnt-staffmod-result-v1', status: 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION',
  task: 15, scope: ['com/lunarclient/apollo/tntcountdown', 'com/lunarclient/apollo/staffmod'], generated_utc: new Date().toISOString(),
  admission_baseline: {head: admissionPins[0], ordinary: 359, adapted: 346, union: 705},
  additions: {ordinary: 3, adapted: 0, distinct_classes: 3, complete_source_units: 3, complete_original_owner_closures: 3, partial_source_units: 0, dependencies_counted: 0},
  selected_entries: expected, source_units: targets.map(x => ({owner: x.owner, source: x.compiler_input.path, source_sha256: x.compiler_input.sha256, raw_source: x.raw.path, raw_sha256: x.raw.sha256, readable_source: x.readable.path, readable_sha256: x.readable.sha256, byte_identical_raw_readable: x.raw.sha256 === x.readable.sha256, expected_entries: x.expected_entries, complete_original_owner: true, classification: 'ordinary'})),
  closure: {all_singleton: true, original_entry_count: 3, emitted_entry_count: 3, nested_entries: 0, missing_entries: [], extra_emitted_entries: [], reverse_owner_metadata_references: []},
  overlap: {exact_admission_and_pending_identities: 0, reserved_owner_roots: 0, selected_entries: [], selected_owners: [], exclusion_evidence: exclusionsPin},
  original_jar: originalPin, compiler: {executable: JDK + '/bin/javac.exe', executable_sha256: pin(JDK + '/bin/javac.exe').sha256, release: '8', flags: ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8'], result: pin(TASK + '/evidence/compile-result.json'), exit_code: compile.exit_code, emitted_entries: expected},
  strict_verification: {policy: 'resolved-class-structure-v1', current: strict.current, historical: strict.historical, positive_gate: 'PASS', target_classes_loaded_or_executed: false},
  negative_controls: negative, artifact_integrity: pin(TASK + '/evidence/artifact-integrity.json'),
  static_evidence: {original_javap_receipt: pin(TASK + '/commands/003-original-javap.json'), original_metadata: pin(TASK + '/evidence/original-metadata.json'), original_class_entries: pin(TASK + '/evidence/original-class-entries.txt'), supplier_slice: pin(TASK + '/evidence/dependencies/original-suppliers-without-selected.zip')},
  protected_inputs: {original_jar: originalPin, current_verifier: currentPin, historical_verifier: historicalPin, admission_head: admissionPins[0], reservation_snapshot: admissionPins[1], input_pins_before: pin(TASK + '/evidence/input-pins-before.json'), input_pins_after: pin(TASK + '/evidence/input-pins-after.json'), vineflower_pinned_unused: vineflower},
  artifacts: {report: TASK + '/REPORT.md', selection: pin(TASK + '/selection.json'), commands_directory: TASK + '/commands', source_directory: TASK + '/sources', classes_directory: TASK + '/build/classes', evidence_directory: TASK + '/evidence'},
  qualifications: ['Structural MATCH under both unchanged current and historical resolved-class-structure-v1 verifiers; not source-text identity, runtime equivalence, JVM-wide verification, dependency-resolution proof or whole-client readiness.', 'Each selected top-level interface has exactly one original and emitted owner entry, with no nested, NestHost, NestMembers, EnclosingMethod or reverse InnerClasses owner references.', 'Compiler input is unchanged existing CFR raw material; raw and readable source bytes are identical. No source repair, frame patching, byte substitution or Vineflower output was used.', 'The supplier archive is a task-owned slice of genuine original-JAR declarations and excludes all three selected entries; the isolated compiler used an empty sourcepath.', 'No target, recovered class, client, native implementation or runtime behavior was loaded or executed; original-JAR access was static only.', 'This task does not modify admissions or reservations; the three ordinary identities remain pending coordinator review.'],
  work_boundaries: {network: false, downloads: false, git: false, delegation: false, shared_tool_edits: false, target_execution: false, native_execution: false, frame_patching: false}};
json(TASK + '/result.json', result);
const reportLines = ['# Wave4 Task15 — TNT countdown and staffmod', '', '## Outcome', '', '**Locally qualified:** three new ordinary Apollo OrBuilder interfaces, each with a complete singleton original owner closure. Coordinator admission is intentionally not performed by this task.', '', '| Gate | Result |', '|---|---|', '| Admission baseline | admissions-021: 359 ordinary, 346 adapted, 705 union |', '| Exact admission/pending overlap | 0 selected identities; 0 selected owner roots |', '| Original-JAR closure | 3/3 singleton owners; 0 nested or reverse owner references |', '| JDK 17 compilation | exit 0; Java 8 target; exactly 3 emitted classes |', '| Current strict verifier | 3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |', '| Historical strict verifier | 3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |', '| Negative controls | parser rejection and direct structural mismatch fail closed under both verifiers |', '', '## Selected entries', '', ...expected.map(x => '- `' + x + '`'), '', '## Evidence', '', '- Frozen selection and exact exclusion reconstruction: [`selection.json`](selection.json), [`evidence/exclusions.json`](evidence/exclusions.json).', '- Existing raw/readable CFR sources and hashes: [`sources/`](sources/), [`selection.json`](selection.json).', '- Original static metadata, singleton closures and original bytes: [`evidence/original-metadata.json`](evidence/original-metadata.json), [`evidence/original-static/`](evidence/original-static/).', '- Genuine supplier slice and isolated compiler receipt: [`evidence/dependencies/`](evidence/dependencies/), [`commands/004-javac-selected.json`](commands/004-javac-selected.json), [`evidence/compile-result.json`](evidence/compile-result.json).', '- Positive strict reports: [`evidence/current-strict.json`](evidence/current-strict.json), [`evidence/historical-strict.json`](evidence/historical-strict.json), and [`evidence/strict-result.json`](evidence/strict-result.json).', '- Retained negative probes: [`evidence/negative-controls.json`](evidence/negative-controls.json) and the four verifier reports.', '- Protected-input recheck and artifact hashes: [`evidence/input-pins-before.json`](evidence/input-pins-before.json), [`evidence/input-pins-after.json`](evidence/input-pins-after.json), [`evidence/artifact-integrity.json`](evidence/artifact-integrity.json).', '- Complete task-owned file inventory: [`inventory.json`](inventory.json).', '', '## Limits', '', ...result.qualifications.map(x => '- ' + x), '', 'No existing admissions, sealed trees, coordinator ledgers, shared tools, or other task directories were modified.'];
write(TASK + '/REPORT.md', reportLines.join('\n') + '\n');
const inventoryRows = files(TASK).filter(p => rel(abs(p)) !== TASK + '/inventory.json').map(pin);
json(TASK + '/inventory.json', {schema: 'complete-task-owned-inventory-v1', generated_utc: new Date().toISOString(), root: TASK, self_excluded: true, self: {path: TASK + '/inventory.json', hash_omitted_reason: 'Avoid recursive self-hashing; every other task-owned file is hashed.'}, file_count_including_inventory: inventoryRows.length + 1, file_count_excluding_inventory: inventoryRows.length, byte_count_excluding_inventory: inventoryRows.reduce((n, x) => n + x.bytes, 0), files: inventoryRows});
console.log(JSON.stringify({status: result.status, selected: expected, report: pin(TASK + '/REPORT.md'), result: pin(TASK + '/result.json'), inventory: pin(TASK + '/inventory.json'), files: inventoryRows.length + 1, protected_inputs_unchanged: true}));
