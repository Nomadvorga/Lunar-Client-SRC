'use strict';
// Offline evidence repair. Never imports or executes recovered target classes.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const R = path.resolve(__dirname, '../../..');
const O = path.join(__dirname, 'attempt-02');
const B = path.join(R, 'fabric-mod/build/agent45-wave2/43-apollo-api-repair/attempt-02');
const OLD = path.join(R, 'decompiled/roundtrip-candidates/apollo-api-v10');
const REVIEW = path.join(R, 'decompiled/roundtrip-candidates/review-apollo-api-v10-independent');
const OLD_BUILD = path.join(R, 'fabric-mod/build/apollo-api-v10');
const J8 = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot';
const J21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const P = 'com/lunarclient/apollo/module/cosmetic/options/';
const owners = ['BodyOptions', 'CloakOptions', 'CosmeticOptions', 'HatOptions', 'PetOptions'];
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const rel = p => path.relative(R, p).replaceAll('\\', '/');
const must = (condition, message) => { if (!condition) throw Error(message); };
const json = p => JSON.parse(fs.readFileSync(p, 'utf8'));
const walk = d => fs.readdirSync(d, { withFileTypes: true }).flatMap(e => {
  const p = path.join(d, e.name);
  must(!fs.lstatSync(p).isSymbolicLink(), 'Symlink rejected: ' + p);
  return e.isDirectory() ? walk(p) : [p];
}).sort();
function writable(p) {
  p = path.resolve(p);
  must(p.startsWith(O + path.sep) || p.startsWith(B + path.sep), 'Not an owned destination: ' + p);
  return p;
}
function write(p, data) {
  p = writable(p);
  fs.mkdirSync(path.dirname(p), { recursive: true });
  // Buffers MUST remain bytes. This is the faulty H1 writer's missing branch.
  fs.writeFileSync(p, Buffer.isBuffer(data) || typeof data === 'string' ? data : JSON.stringify(data, null, 2) + '\n', { flag: 'wx' });
}
function info(p) {
  const b = fs.readFileSync(p);
  return { path: rel(p), bytes: b.length, sha256: sha(b) };
}
function fork(src, dst) {
  const raw = fs.readFileSync(src);
  write(dst, raw);
  const saved = fs.readFileSync(dst);
  must(saved.equals(raw), 'Fork differs: ' + dst);
  return { upstream: info(src), fork: info(dst), byte_identical: true };
}
function crc(b) {
  let c = 0xffffffff;
  for (const x of b) {
    c ^= x;
    for (let i = 0; i < 8; i++) c = c & 1 ? 0xedb88320 ^ (c >>> 1) : c >>> 1;
  }
  return (c ^ 0xffffffff) >>> 0;
}
function zipIndex(b) {
  let e = b.length - 22;
  for (; e >= Math.max(0, b.length - 65557); e--) {
    if (b.readUInt32LE(e) === 0x06054b50 && e + 22 + b.readUInt16LE(e + 20) === b.length) break;
  }
  must(e >= 0 && b.readUInt32LE(e) === 0x06054b50, 'ZIP end missing');
  must(b.readUInt16LE(e + 4) === 0 && b.readUInt16LE(e + 6) === 0, 'Multi-disk ZIP rejected');
  let at = b.readUInt32LE(e + 16);
  const entries = new Map();
  for (let i = 0; i < b.readUInt16LE(e + 10); i++) {
    must(b.readUInt32LE(at) === 0x02014b50, 'ZIP central header');
    const n = b.readUInt16LE(at + 28), x = b.readUInt16LE(at + 30), c = b.readUInt16LE(at + 32);
    const name = b.subarray(at + 46, at + 46 + n).toString('utf8');
    must(!entries.has(name), 'Duplicate ZIP member: ' + name);
    entries.set(name, { entry: name, method: b.readUInt16LE(at + 10), crc32: b.readUInt32LE(at + 16), compressed: b.readUInt32LE(at + 20), bytes: b.readUInt32LE(at + 24), offset: b.readUInt32LE(at + 42) });
    at += 46 + n + x + c;
  }
  return entries;
}
function unzip(b, index, name) {
  const e = index.get(name);
  must(e, 'ZIP member missing: ' + name);
  must(e.bytes <= 16 * 1024 * 1024, 'Selected member too large');
  const p = e.offset;
  must(b.readUInt32LE(p) === 0x04034b50, 'ZIP local header');
  const start = p + 30 + b.readUInt16LE(p + 26) + b.readUInt16LE(p + 28);
  const compressed = b.subarray(start, start + e.compressed);
  const raw = e.method === 0 ? compressed : e.method === 8 ? zlib.inflateRawSync(compressed) : null;
  must(raw && raw.length === e.bytes && crc(raw) === e.crc32, 'ZIP member length/CRC differs: ' + name);
  return raw;
}
function inventory(d) {
  return walk(d).map(p => {
    const b = fs.readFileSync(p);
    return { entry: path.relative(d, p).replaceAll('\\', '/'), path: rel(p), bytes: b.length, sha256: sha(b), class_magic: b.length >= 8 && b.readUInt32BE(0) === 0xcafebabe, major: b.length >= 8 && b.readUInt32BE(0) === 0xcafebabe ? b.readUInt16BE(6) : null };
  });
}
function closure(rows, entries) {
  must(JSON.stringify(rows.map(x => x.entry).sort()) === JSON.stringify([...entries].sort()), 'Nine-entry class closure differs');
  must(rows.every(x => x.class_magic && x.major === 52), 'Expected actual major-52 class files');
}
function protectedRows() {
  return [OLD, REVIEW, OLD_BUILD].flatMap(d => walk(d).map(info));
}
function verifyProtection() {
  const before = json(path.join(O, 'evidence/protected-before.json')).files;
  const now = protectedRows();
  const equal = JSON.stringify(before) === JSON.stringify(now);
  write(path.join(O, 'evidence/protected-after.json'), { observed_utc: new Date().toISOString(), roots: [rel(OLD), rel(REVIEW), rel(OLD_BUILD)], files: now, unchanged: equal });
  must(equal, 'Historical candidate/review/build changed during repair');
  return { unchanged: true, files: before.length };
}
function archive(dir, name) {
  const chunks = [], central = [], rows = [];
  let at = 0;
  for (const p of walk(dir)) {
    const raw = fs.readFileSync(p), entry = path.relative(dir, p).replaceAll('\\', '/'), n = Buffer.from(entry), sum = crc(raw);
    const h = Buffer.alloc(30);
    h.writeUInt32LE(0x04034b50); h.writeUInt16LE(20, 4); h.writeUInt16LE(0x800, 6); h.writeUInt16LE(33, 12);
    h.writeUInt32LE(sum, 14); h.writeUInt32LE(raw.length, 18); h.writeUInt32LE(raw.length, 22); h.writeUInt16LE(n.length, 26);
    chunks.push(h, n, raw);
    const c = Buffer.alloc(46);
    c.writeUInt32LE(0x02014b50); c.writeUInt16LE(20, 4); c.writeUInt16LE(20, 6); c.writeUInt16LE(0x800, 8); c.writeUInt16LE(33, 14);
    c.writeUInt32LE(sum, 16); c.writeUInt32LE(raw.length, 20); c.writeUInt32LE(raw.length, 24); c.writeUInt16LE(n.length, 28); c.writeUInt32LE(at, 42);
    central.push(c, n); at += h.length + n.length + raw.length;
    rows.push({ entry, bytes: raw.length, sha256: sha(raw), crc32: sum });
  }
  const cd = Buffer.concat(central), end = Buffer.alloc(22);
  end.writeUInt32LE(0x06054b50); end.writeUInt16LE(rows.length, 8); end.writeUInt16LE(rows.length, 10); end.writeUInt32LE(cd.length, 12); end.writeUInt32LE(at, 16);
  const dest = path.join(O, 'evidence/archives', name + '.zip');
  write(dest, Buffer.concat([...chunks, cd, end]));
  const saved = fs.readFileSync(dest), ix = zipIndex(saved);
  must(ix.size === rows.length, 'Archive member count differs');
  for (const r of rows) must(sha(unzip(saved, ix, r.entry)) === r.sha256, 'Archive readback differs');
  return { ...info(dest), members: rows, expanded_readback: 'PASS' };
}
function run(id, exe, args) {
  const pre = { executable: info(exe), argv: args, cwd: R, started_utc: new Date().toISOString(), environment: { JAVA_TOOL_OPTIONS: null, _JAVA_OPTIONS: null, JDK_JAVA_OPTIONS: null, JDK_JAVAC_OPTIONS: null, CLASSPATH: null, JAVA_OPTS: null }, target_classes_loaded_or_executed: false };
  write(path.join(O, 'evidence/processes', id + '.before.json'), pre);
  const env = { ...process.env };
  for (const k of Object.keys(pre.environment)) delete env[k];
  const r = cp.spawnSync(exe, args, { cwd: R, env, encoding: 'utf8', windowsHide: true, timeout: 120000, maxBuffer: 32 * 1024 * 1024 });
  write(path.join(O, 'evidence/processes', id + '.stdout.log'), r.stdout || '');
  write(path.join(O, 'evidence/processes', id + '.stderr.log'), r.stderr || '');
  const receipt = { ...pre, finished_utc: new Date().toISOString(), numeric_exit: r.status, signal: r.signal, error: r.error ? String(r.error) : null };
  write(path.join(O, 'evidence/processes', id + '.json'), receipt);
  return receipt;
}
function strictSummary(report) {
  const v = json(report);
  return { report: rel(report), selected: v.selected, matched: v.matched, mismatched: v.mismatched, unresolved: v.unresolved, original_missing: v.original_missing, errors: v.errors, selected_scope_matches: v.selected_scope_matches, policy: v.policy, results: v.results };
}
function prepare() {
  must(!fs.existsSync(B), 'Build output must be fresh');
  const before = protectedRows();
  write(path.join(O, 'evidence/protected-before.json'), { observed_utc: new Date().toISOString(), timing: 'Current observation before this repair writes or runs native processes; not retrospective protection for earlier orientation reads.', roots: [rel(OLD), rel(REVIEW), rel(OLD_BUILD)], files: before });
  fs.mkdirSync(B, { recursive: true });
  fs.mkdirSync(path.join(B, 'empty-sourcepath'));
  const copies = [];
  for (const n of ['selection.json', 'accepted-classes.json', 'hypothesis-h1.json', 'hypothesis-h1-frame-stage.json', 'h1.cjs']) copies.push(fork(path.join(OLD, n), path.join(O, 'inputs/historical', n)));
  for (const n of ['h1-emitted-inventory.json', 'h1-adapted-emitted-inventory.json', 'h1-expanded-arguments.json', 'dependency-supplier.json', 'h1-adaptation-summary.json', 'h1-native-prune.json']) copies.push(fork(path.join(OLD, 'evidence', n), path.join(O, 'inputs/historical', n)));
  copies.push(fork(path.join(REVIEW, 'REPORT.md'), path.join(O, 'inputs/historical/independent-audit.md')));
  copies.push(fork(path.join(R, 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json'), path.join(O, 'inputs/historical/admissions-016.json')));
  copies.push(fork(path.join(R, 'decompiled/roundtrip-candidates/apollo-api-extensions-v11/evidence/reservation-owner-gate.json'), path.join(O, 'inputs/historical/reservation-owner-gate.json')));
  const selection = json(path.join(O, 'inputs/historical/selection.json'));
  const expected = selection.original_closure.map(x => x.entry).sort();
  must(expected.length === 9 && selection.sources.length === 5, 'Scope differs');
  const sources = [];
  for (const n of owners) {
    const entry = P + n + '.java', s = selection.sources.find(x => x.owner === P + n);
    must(s, 'Source owner absent');
    const upstream = path.join(OLD, 'sources', entry), oldInput = path.join(OLD, 'compiler-input', entry);
    must(info(upstream).sha256 === s.sha256 && info(oldInput).sha256 === s.sha256, 'Source/input differs from saved selection');
    const a = fork(upstream, path.join(O, 'sources', entry)), b = fork(oldInput, path.join(O, 'compiler-input', entry));
    copies.push(a, b);
    sources.push({ entry, source: a.fork, compiler_input: b.fork, original_navigation_source: a.upstream, historical_compiler_input: b.upstream, source_edits: [], source_equals_compiler_input: a.fork.sha256 === b.fork.sha256 });
  }
  const tools = [
    ['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', 'RecoveredClassVerifier.java'],
    ['decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java', 'historical/RecoveredClassVerifier.java'],
    ['fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java', 'PruneDeadFrameLocals.java'],
    ['decompiled/roundtrip-candidates/apollo-api-v10/tools/AuditFrameBytes.java', 'AuditFrameBytes.java']
  ];
  for (const [src, name] of tools) copies.push(fork(path.join(R, src), path.join(O, 'tools', name)));
  const deps = [
    ['decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar', 'lombok-1.18.30.jar'],
    ...['asm-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar'].map(n => ['decompiled/roundtrip-candidates/events-dependency-v5/dependencies/' + n, n])
  ];
  for (const [src, name] of deps) copies.push(fork(path.join(R, src), path.join(O, 'dependencies', name)));
  write(path.join(O, 'evidence/fork-manifest.json'), { copied_files: copies, notes: 'Only five selected source units, exact helper/oracle sources, four local dependencies and bounded historical evidence were forked; no preexisting outputs overwritten.' });
  const jar = fs.readFileSync(path.join(R, 'lunar-original.jar'));
  must(sha(jar) === '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441', 'Original JAR drift');
  must(info(path.join(O, 'tools/RecoveredClassVerifier.java')).sha256 === '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87', 'Current strict verifier drift');
  must(info(path.join(O, 'tools/historical/RecoveredClassVerifier.java')).sha256 === 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991', 'Historical strict verifier drift');
  write(path.join(O, 'evidence/verifier-version-boundary.json'), { initial_preparation: { failure: 'Attempt 01 stopped on historical verifier hash guard before any native process.', evidence: rel(path.join(__dirname, 'evidence')), inputs_retained: true }, current: info(path.join(O, 'tools/RecoveredClassVerifier.java')), historical: info(path.join(O, 'tools/historical/RecoveredClassVerifier.java')), inspected_difference: 'Current verifier replaces String.format(Locale.ROOT, "\\u%04x", (int)c) with explicit hexadecimal char lookup in JSON escaping; current source is not historical-byte-identical. Both unchanged versions will verify fresh adapted output.', oracle_edits: [], additional_historical_adapted_strict_invocations: 1 });
  must(info(path.join(O, 'tools/PruneDeadFrameLocals.java')).sha256 === '432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6', 'Pruner drift');
  must(info(path.join(O, 'dependencies/lombok-1.18.30.jar')).sha256 === '14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998', 'Lombok drift');
  const jix = zipIndex(jar);
  const originals = expected.map(entry => {
    const raw = unzip(jar, jix, entry), s = selection.original_closure.find(x => x.entry === entry);
    must(sha(raw) === s.sha256 && raw.readUInt32BE(0) === 0xcafebabe && raw.readUInt16BE(6) === 52, 'Original closure drift');
    return { entry, bytes: raw.length, sha256: sha(raw), major: 52 };
  });
  const rawInv = json(path.join(O, 'inputs/historical/h1-emitted-inventory.json')).entries;
  const adaptedInv = json(path.join(O, 'inputs/historical/h1-adapted-emitted-inventory.json')).entries;
  const buildZipPath = path.join(OLD, 'evidence/archives/all-prefixed-build-files.zip');
  const badZipPath = path.join(OLD, 'evidence/archives/h1-all-raw-emissions.zip');
  const adaptedZipPath = path.join(OLD, 'evidence/archives/h1-all-adapted-emissions.zip');
  const buildZip = fs.readFileSync(buildZipPath), buildIx = zipIndex(buildZip);
  const badZip = fs.readFileSync(badZipPath), badIx = zipIndex(badZip);
  const adaptedZip = fs.readFileSync(adaptedZipPath), adaptedIx = zipIndex(adaptedZip);
  must(badIx.size === 9 && adaptedIx.size === 9, 'Historical nine-entry archives differ in membership count');
  const rows = [];
  for (const entry of expected) {
    const saved = rawInv.find(x => x.entry === entry), ai = adaptedInv.find(x => x.entry === entry);
    must(saved && ai, 'Historical inventory row missing');
    const badPath = path.join(OLD, 'emissions/h1-raw', entry), malformed = fs.readFileSync(badPath), envelope = JSON.parse(malformed.toString('utf8'));
    must(envelope.type === 'Buffer' && Array.isArray(envelope.data) && Object.keys(envelope).sort().join(',') === 'data,type', 'Not a Node Buffer envelope');
    must(envelope.data.every(x => Number.isInteger(x) && x >= 0 && x <= 255), 'Invalid buffer byte');
    const decoded = Buffer.from(envelope.data), rawBuild = unzip(buildZip, buildIx, 'h1-raw/' + entry), liveBuild = fs.readFileSync(path.join(OLD_BUILD, 'h1-raw', entry));
    const brokenArchived = unzip(badZip, badIx, entry), adapted = unzip(adaptedZip, adaptedIx, entry);
    must(decoded.readUInt32BE(0) === 0xcafebabe && decoded.readUInt16BE(6) === 52, 'Decoded payload not a class');
    must(sha(decoded) === saved.sha256 && decoded.length === saved.bytes && rawBuild.equals(decoded) && liveBuild.equals(decoded), 'Recovered raw disagrees with independent H1 compiler witnesses');
    must(brokenArchived.equals(malformed), 'Historical malformed raw archive/tree differ');
    must(sha(adapted) === ai.sha256 && adapted.equals(fs.readFileSync(path.join(OLD, 'emissions/h1-adapted', entry))), 'Historical adapted archive/tree/inventory differ');
    const dest = path.join(O, 'reconstructed/historical-h1-raw', entry);
    write(dest, decoded);
    rows.push({ entry, h1_compiler_inventory_sha256: saved.sha256, h1_compiler_inventory_bytes: saved.bytes, malformed_durable: info(badPath), malformed_archive_member_sha256: sha(brokenArchived), format: 'JSON.stringify(Buffer), not JVM class bytes', decoded_payload: info(dest), decoded_is_exact_saved_compiler_output: true, independent_build_archive_member: 'h1-raw/' + entry, independent_build_archive_member_sha256: sha(rawBuild), live_old_build_sha256: sha(liveBuild), original: originals.find(x => x.entry === entry), historical_adapted_sha256: sha(adapted), historical_adapted_bytes: adapted.length });
  }
  const h1Text = fs.readFileSync(path.join(O, 'inputs/historical/h1.cjs'), 'utf8');
  must(h1Text.includes("typeof d==='string'?d:JSON.stringify(d,null,2)+'\\n'"), 'Historical writer defect not found');
  write(path.join(O, 'evidence/raw-provenance-reconciliation.json'), { schema: 'apollo-api-v10-raw-provenance-reconciliation-v1', observed_utc: new Date().toISOString(), status: 'NINE_RAW_JSON_BUFFER_ENVELOPES_LOSSLESSLY_RECONCILED', independent_review: info(path.join(REVIEW, 'REPORT.md')), cause: { writer: rel(path.join(OLD, 'h1.cjs')), definition_line: 8, raw_emission_call_line: 39, description: 'write(p,d) serializes every non-string with JSON.stringify. fs.readFileSync returns Buffer, which serializes to {type:Buffer,data:[...]}. H1 inventories hash the original Buffer but durable raw files contain JSON. No class bytes or historical hashes were retrofitted.' }, archives: [info(buildZipPath), info(badZipPath), info(adaptedZipPath)], class_closure: expected, source_units: 5, entries: rows, reconstructed_class_bytes_are_historical_compiler_payloads: true, historical_candidate_or_seals_modified: false, admission_authority: 'NONE; pending reservation remains coordinator responsibility' });
  const platformPaths = ['bin/java.exe', 'bin/javac.exe', 'lib/tools.jar', 'jre/lib/rt.jar', 'jre/lib/jce.jar', 'jre/lib/charsets.jar', 'jre/lib/resources.jar', 'jre/bin/server/jvm.dll', 'release'].map(n => path.join(J8, n));
  platformPaths.push(...['bin/java.exe', 'bin/javac.exe', 'lib/modules', 'lib/ct.sym', 'bin/server/jvm.dll', 'release'].map(n => path.join(J21, n)));
  const extensionDirs = ['jre/lib/ext', 'jre/lib/endorsed', 'lib/endorsed'].map(n => path.join(J8, n));
  const extensionLookup = extensionDirs.map(p => ({ path: p, exists: fs.existsSync(p), files: fs.existsSync(p) ? walk(p).map(info) : [] }));
  const lombok = fs.readFileSync(path.join(O, 'dependencies/lombok-1.18.30.jar'));
  const generated = unzip(lombok, zipIndex(lombok), 'lombok/Generated.class');
  const processInputs = [path.join(R, 'lunar-original.jar'), __filename, path.join(__dirname, 'independent-archive-readback.ps1'), ...walk(path.join(O, 'sources')), ...walk(path.join(O, 'compiler-input')), ...walk(path.join(O, 'tools')), ...walk(path.join(O, 'dependencies')), ...platformPaths];
  write(path.join(O, 'evidence/pre-native-input-pins.json'), { observed_utc: new Date().toISOString(), timing: 'Before every native measurement in this attempt; exploration and copying occurred first.', inputs: processInputs.map(info), extension_lookup: extensionLookup, dependency_supplier: { archive: info(path.join(O, 'dependencies/lombok-1.18.30.jar')), entry: 'lombok/Generated.class', member_bytes: generated.length, member_sha256: sha(generated), target_classpath_only_this_archive: true, original_jar_or_target_implementations_on_compiler_classpath: false } });
  write(path.join(O, 'evidence/measurement-spec.json'), { schema: 'task43-isolated-reproduction-v1', registered_utc: new Date().toISOString(), mode: 'Fresh reproduction of existing H1, not a new source hypothesis or retrospective receipt', source_units: sources, expected_entries: expected, originals, compiler: J8 + '/bin/javac.exe', compiler_options: ['-source', '8', '-target', '8', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none'], candidate_only_adapter: 'Unmodified PruneDeadFrameLocals, uniform-compact-v1; entire nine-class closure', strict_oracle: 'Unmodified RecoveredClassVerifier, resolved-class-structure-v1', expected_raw: { matched: 5, mismatched: 4, unresolved: 0, differences: 'four builder build() StackMapTable facts' }, expected_adapted: { matched: 9, mismatched: 0, unresolved: 0 }, reservation: 'All five owners remain reserved/pending. No reservation release or class admission is performed.', network: false, target_execution: false });
  console.log(JSON.stringify({ phase: 'prepare', reconciled_raw_entries: rows.length, sources: sources.length, owned: rel(O), next: 'node ' + rel(__filename) + ' measure' }));
}
function measure() {
  const spec = json(path.join(O, 'evidence/measurement-spec.json'));
  const pins = json(path.join(O, 'evidence/pre-native-input-pins.json'));
  for (const p of pins.inputs) must(info(path.resolve(R, p.path)).sha256 === p.sha256, 'Pre-native input drift: ' + p.path);
  for (const d of pins.extension_lookup) for (const p of d.files) must(info(path.resolve(R, p.path)).sha256 === p.sha256, 'JDK extension drift');
  let r = run('01-javac8-version', J8 + '/bin/javac.exe', ['-J-Xmx256m', '-version']);
  must(r.numeric_exit === 0, 'Compiler version query failed');
  r = run('02-java21-version', J21 + '/bin/java.exe', ['-Xmx128m', '-version']);
  must(r.numeric_exit === 0, 'Helper JVM version query failed');
  const rawOut = path.join(B, 'fresh-raw'), empty = path.join(B, 'empty-sourcepath'), lombok = path.join(O, 'dependencies/lombok-1.18.30.jar');
  must(!fs.existsSync(rawOut), 'Fresh compiler output already exists');
  fs.mkdirSync(rawOut);
  const args = ['-source', '8', '-target', '8', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none', '-sourcepath', empty, '-classpath', lombok, '-d', rawOut, ...spec.source_units.map(x => path.resolve(R, x.compiler_input.path))];
  const argfile = path.join(O, 'evidence/fresh-javac.args');
  write(argfile, args.map(x => '"' + x.replaceAll('\\', '/') + '"').join('\n') + '\n');
  write(path.join(O, 'evidence/fresh-expanded-arguments.json'), { executable: J8 + '/bin/javac.exe', ordered_argv: ['-J-Xmx512m', ...args], argfile: info(argfile), classpath: [info(lombok)], sourcepath: empty, processors_disabled: true, implicit_sources_disabled: true, platform: 'Pinned installed JDK8 default boot/ext/endorsed lookup, with ext directory inventories retained' });
  r = run('03-fresh-target-javac', J8 + '/bin/javac.exe', ['-J-Xmx512m', '@' + argfile]);
  const rawRows = inventory(rawOut);
  write(path.join(O, 'evidence/fresh-raw-compiler-inventory.json'), { compiler_exit: r.numeric_exit, entries: rawRows });
  must(r.numeric_exit === 0, 'Target compiler failed; emissions retained');
  closure(rawRows, spec.expected_entries);
  const reconciliation = json(path.join(O, 'evidence/raw-provenance-reconciliation.json'));
  for (const x of rawRows) {
    const historic = reconciliation.entries.find(y => x.entry === y.entry);
    must(x.sha256 === historic.h1_compiler_inventory_sha256, 'Fresh output differs from H1 compiler inventory');
    fork(path.join(rawOut, x.entry), path.join(O, 'emissions/fresh-raw', x.entry));
  }
  write(path.join(O, 'evidence/fresh-raw-durable-inventory.json'), { entries: inventory(path.join(O, 'emissions/fresh-raw')), all_nine_equal_historical_h1_compiler_bytes: true });
  const oracle = path.join(O, 'tools/RecoveredClassVerifier.java'), original = path.join(R, 'lunar-original.jar');
  const rawReport = path.join(O, 'evidence/fresh-raw-strict.json');
  r = run('04-fresh-raw-strict', J21 + '/bin/java.exe', ['-Xmx512m', oracle, '--original', original, '--recompiled', rawOut, '--output', rawReport]);
  const rawStrict = strictSummary(rawReport);
  must(r.numeric_exit === 1 && rawStrict.selected === 9 && rawStrict.matched === 5 && rawStrict.mismatched === 4 && rawStrict.unresolved === 0 && rawStrict.original_missing === 0 && rawStrict.errors.length === 0, 'Raw strict differs from expected 5/4');
  const differences = rawStrict.results.flatMap(x => x.differences.map(d => ({ entry: x.entry, ...d })));
  must(differences.length === 4 && differences.every(d => d.entry.includes('OptionsBuilder.class') && d.fact.endsWith('/Code/StackMapTable')), 'Unexpected nonframe raw discrepancy');
  const asm = ['asm-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar'].map(n => path.join(O, 'dependencies', n));
  const toolOut = path.join(B, 'frame-tools');
  must(!fs.existsSync(toolOut), 'Helper output must be fresh'); fs.mkdirSync(toolOut);
  const pruner = path.join(O, 'tools/PruneDeadFrameLocals.java');
  r = run('05-helper-javac', J21 + '/bin/javac.exe', ['-J-Xmx512m', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-g:none', '-sourcepath', empty, '-classpath', asm.join(';'), '-d', toolOut, pruner, path.join(O, 'tools/AuditFrameBytes.java')]);
  const helperRows = inventory(toolOut);
  write(path.join(O, 'evidence/helper-emitted-inventory.json'), { compiler_exit: r.numeric_exit, entries: helperRows });
  must(r.numeric_exit === 0, 'Helper compiler failed');
  for (const x of helperRows) fork(path.join(toolOut, x.entry), path.join(O, 'evidence/tool-emissions', x.entry));
  const toolCP = [toolOut, ...asm].join(';'), snapshot = path.join(B, 'fresh-frame-input.tsv'), adaptedOut = path.join(B, 'fresh-adapted'), native = path.join(B, 'fresh-prune.json');
  r = run('06-candidate-input-snapshot', J21 + '/bin/java.exe', ['-Xmx512m', '-cp', toolCP, 'PruneDeadFrameLocals', '--snapshot', '--input', rawOut, '--report', snapshot]);
  must(r.numeric_exit === 0, 'Candidate input snapshot failed');
  fork(snapshot, path.join(O, 'evidence/fresh-frame-input.tsv'));
  r = run('07-candidate-only-prune', J21 + '/bin/java.exe', ['-Xmx512m', '-cp', toolCP, 'PruneDeadFrameLocals', '--input', rawOut, '--expect-input', snapshot, '--source', pruner, '--encoding', 'compact', '--output', adaptedOut, '--report', native]);
  if (fs.existsSync(native)) fork(native, path.join(O, 'evidence/fresh-native-prune.json'));
  must(r.numeric_exit === 0, 'Candidate-only adapter failed');
  const adaptedRows = inventory(adaptedOut);
  closure(adaptedRows, spec.expected_entries);
  for (const x of adaptedRows) {
    must(x.sha256 === reconciliation.entries.find(y => y.entry === x.entry).historical_adapted_sha256, 'Fresh adapted differs from saved adapted inventory');
    fork(path.join(adaptedOut, x.entry), path.join(O, 'emissions/fresh-adapted', x.entry));
  }
  write(path.join(O, 'evidence/fresh-adapted-emitted-inventory.json'), { entries: adaptedRows, durable_entries: inventory(path.join(O, 'emissions/fresh-adapted')), all_nine_equal_historical_adapted_bytes: true });
  const audits = [];
  for (let i = 0; i < adaptedRows.length; i++) {
    const x = adaptedRows[i], report = path.join(O, 'evidence/byte-audits', x.entry + '.json');
    fs.mkdirSync(path.dirname(report), { recursive: true });
    const id = String(i + 8).padStart(2, '0') + '-byte-audit-' + path.basename(x.entry, '.class');
    r = run(id, J21 + '/bin/java.exe', ['-Xmx256m', '-cp', toolOut, 'AuditFrameBytes', path.join(rawOut, x.entry), path.join(adaptedOut, x.entry), report]);
    must(r.numeric_exit === 0, 'Independent byte audit failed');
    const a = json(report);
    must(a.status === 'PASS' && a.all_nonframe_bytes_preserved && a.constant_pool_byte_identical, 'Byte audit assertions absent');
    audits.push({ entry: x.entry, report: info(report), status: a.status, changed_methods: a.changed_methods, target_classes_loaded_or_executed: false });
  }
  const adaptedReport = path.join(O, 'evidence/fresh-adapted-strict.json');
  r = run('17-fresh-adapted-strict', J21 + '/bin/java.exe', ['-Xmx512m', oracle, '--original', original, '--recompiled', adaptedOut, '--output', adaptedReport]);
  const adaptedStrict = strictSummary(adaptedReport);
  must(r.numeric_exit === 0 && adaptedStrict.selected === 9 && adaptedStrict.matched === 9 && adaptedStrict.mismatched === 0 && adaptedStrict.unresolved === 0 && adaptedStrict.errors.length === 0, 'Adapted strict failed');
  const preservationReport = path.join(O, 'evidence/fresh-preservation-strict.json');
  r = run('18-fresh-preservation-strict', J21 + '/bin/java.exe', ['-Xmx512m', oracle, '--original', rawOut, '--recompiled', adaptedOut, '--output', preservationReport]);
  const preservation = strictSummary(preservationReport);
  must(r.numeric_exit === 1 && preservation.selected === 9 && preservation.matched === 5 && preservation.mismatched === 4 && preservation.unresolved === 0 && preservation.errors.length === 0, 'Preservation strict differs');
  const historicalReport = path.join(O, 'evidence/fresh-adapted-historical-verifier-strict.json');
  r = run('19-historical-verifier-adapted-strict', J21 + '/bin/java.exe', ['-Xmx512m', path.join(O, 'tools/historical/RecoveredClassVerifier.java'), '--original', original, '--recompiled', adaptedOut, '--output', historicalReport]);
  const historicalStrict = strictSummary(historicalReport);
  must(r.numeric_exit === 0 && historicalStrict.selected === 9 && historicalStrict.matched === 9 && historicalStrict.mismatched === 0 && historicalStrict.unresolved === 0 && historicalStrict.errors.length === 0, 'Historical adapted strict failed');
  const archives = [
    archive(path.join(O, 'sources'), 'selected-sources'),
    archive(path.join(O, 'compiler-input'), 'actual-compiler-inputs'),
    archive(path.join(O, 'reconstructed/historical-h1-raw'), 'reconstructed-historical-h1-raw'),
    archive(path.join(O, 'emissions/fresh-raw'), 'fresh-all-raw-emissions'),
    archive(path.join(O, 'emissions/fresh-adapted'), 'fresh-all-adapted-emissions')
  ];
  write(path.join(O, 'evidence/archives/readbacks.json'), { archives, binary_safe_writer: true });
  const nativeResult = json(path.join(O, 'evidence/fresh-native-prune.json'));
  const summary = { schema: 'task43-new-measurements-v1', raw: rawStrict, adapted: adaptedStrict, preservation, historical_verifier_adapted: historicalStrict, independent_byte_audits: audits, changed_classes: adaptedRows.filter(x => x.sha256 !== rawRows.find(y => x.entry === y.entry).sha256).map(x => x.entry), native_changed_frames: nativeResult.classes.reduce((sum, x) => sum + x.changed_frames, 0), native_pruned_slots: nativeResult.classes.reduce((sum, x) => sum + x.pruned_slots, 0), fresh_raw_equals_historical_compiler_inventory: true, fresh_adapted_equals_historical_adapted_inventory: true, historical_json_buffer_payloads_reconciled: 9, target_compilers: 1, helper_compilers: 1, strict_verifier_invocations: 4, byte_audit_invocations: 9, native_process_invocations: 19, source_text_identity_proven: false, full_jvm_verification: false, runtime_equivalence_proven: false, target_classes_loaded_or_executed: false, classes_admitted: 0, whole_client_readiness: 'UNKNOWN' };
  write(path.join(O, 'evidence/measurement-summary.json'), summary);
  console.log(JSON.stringify({ phase: 'measure', raw: { match: rawStrict.matched, mismatch: rawStrict.mismatched }, adapted: { match: adaptedStrict.matched, mismatch: adaptedStrict.mismatched }, historical_verifier_adapted: historicalStrict.matched, audits: audits.length, archived_packages: archives.length, native_processes: 19 }));
}
function finalize() {
  const summary = json(path.join(O, 'evidence/measurement-summary.json'));
  const spec = json(path.join(O, 'evidence/measurement-spec.json'));
  const reconciliation = json(path.join(O, 'evidence/raw-provenance-reconciliation.json'));
  const protection = verifyProtection();
  const pins = json(path.join(O, 'evidence/pre-native-input-pins.json'));
  const postInputs = pins.inputs.map(p => info(path.resolve(R, p.path)));
  must(JSON.stringify(postInputs) === JSON.stringify(pins.inputs), 'Pinned input changed');
  write(path.join(O, 'evidence/post-native-input-pins.json'), { observed_utc: new Date().toISOString(), unchanged: true, inputs: postInputs });
  const processes = walk(path.join(O, 'evidence/processes')).filter(p => p.endsWith('.json') && !p.endsWith('.before.json')).map(p => ({ receipt: rel(p), ...json(p) }));
  must(processes.length === 19, 'Unexpected process count');
  write(path.join(O, 'evidence/commands-actually-run.json'), { harness_commands: ['node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs prepare', 'node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs measure', 'pwsh System.IO.Compression.ZipArchive readback (see independent-archive-readback.ps1)', 'node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs finalize'], native_processes: processes, orientation: 'Read-only repository tool calls and a PowerShell Test-Path/Get-Command prerequisite probe are in the session transcript; no Git, network or target execution command was run.' });
  const independent = json(path.join(O, 'evidence/independent-archive-readback.json'));
  must(independent.status === 'PASS' && independent.archives.length === 5, 'Independent archive readback missing');
  const entries = reconciliation.entries.map(x => ({ entry: x.entry, original_sha256: x.original.sha256, raw_sha256: x.h1_compiler_inventory_sha256, raw_bytes: x.h1_compiler_inventory_bytes, adapted_sha256: x.historical_adapted_sha256, malformed_historical_raw_sha256: x.malformed_durable.sha256, classification: 'PENDING_REVIEW_ADAPTED_SOURCE_UNIT', admitted: false }));
  const result = { schema: 'agent45-wave2-task43-result-v1', task: 43, owned_tree: rel(O), status: 'RAW_PROVENANCE_RECONCILED_AND_FRESH_ADAPTED_STRICT_9_MATCH; NO_ADMISSION', new_proof_obtained: true, new_proof: ['All nine malformed raw files are JSON Buffer envelopes whose validated payload bytes match H1 compiler inventory, saved build-output archive and live old build.', 'Fresh isolated real JDK8 compile reproduces all nine H1 raw hashes from five unchanged sources.', 'Fresh raw strict 5 MATCH / 4 MISMATCH; only four builder StackMapTable facts differ.', 'Fresh candidate-only uniform compact frame adaptation reproduces all nine saved adapted hashes; strict 9 MATCH.', 'All nine independent byte audits pass; constant pools, opcodes and non-frame bytes preserved.', 'Five new archives pass binary-safe member/hash readback using Node and independent .NET ZIP reader.'], measurements: { source_units: 5, raw_entries: 9, raw_strict: { matched: 5, mismatched: 4, unresolved: 0, original_missing: 0, errors: 0 }, adapted_strict: { matched: 9, mismatched: 0, unresolved: 0, original_missing: 0, errors: 0 }, independent_byte_audits_passed: 9, changed_classes: summary.changed_classes.length, changed_frames: summary.native_changed_frames, pruned_slots: summary.native_pruned_slots, native_processes: 18, target_compilers: 1, helper_compilers: 1, strict_invocations: 3, classes_admitted: 0, source_units_admitted: 0 }, entries, original_and_saved_packages_unchanged: protection, latest_pinned_admission_ledger: { path: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json', ordinary: 331, adapted: 332, union: 663, caveat: 'Read-only snapshot, not an independent reconstruction of the whole admission chain or a reservation release.' }, evidence: { report: rel(path.join(O, 'REPORT.md')), provenance: rel(path.join(O, 'evidence/raw-provenance-reconciliation.json')), summary: rel(path.join(O, 'evidence/measurement-summary.json')), raw_strict: rel(path.join(O, 'evidence/fresh-raw-strict.json')), adapted_strict: rel(path.join(O, 'evidence/fresh-adapted-strict.json')), input_pins: rel(path.join(O, 'evidence/pre-native-input-pins.json')), archives: rel(path.join(O, 'evidence/archives/readbacks.json')), independent_archive_readback: rel(path.join(O, 'evidence/independent-archive-readback.json')), commands: rel(path.join(O, 'evidence/commands-actually-run.json')), fork_manifest: rel(path.join(O, 'evidence/fork-manifest.json')), changed_files: rel(path.join(O, 'evidence/changed-files.json')) }, limitations: ['Old candidate, malformed historical raw tree/archive, seal and independent review remain exactly as found. This addendum does not validate them retroactively.', 'All five source owners and nine identities remain pending/reserved. Only the coordinator can reconcile/release/consume the reservation; no class is admitted.', 'Candidate-only frame adaptation remains necessary for four builders. Nine identities form five complete source units; no partial promotion is proposed.', 'Strict structural policy is not byte identity to original, original-source identity, JVM class verification, runtime/linkage behavior, standalone dependency closure or whole-client readiness.', 'Original target JAR is used only as static verifier input, never on target compiler classpath. No target/client/native/service execution, network, nested agent or dependency installation.', 'Pins establish this attempt\'s inputs and current historical integrity, not historical timing of prior reads. Global admission disjointness and reservation freshness are not re-proven.'], next_action: 'Coordinator should independently review this new package, reconcile the reserved nine identities against the current append-only ledger, and decide whether to release or consume the reservation. Preserve old evidence and this addendum; do not edit historical hashes.', whole_client_readiness: 'UNKNOWN' };
  result.measurements.native_processes = 19;
  result.measurements.strict_invocations = 4;
  result.evidence.historical_verifier_adapted_strict = rel(path.join(O, 'evidence/fresh-adapted-historical-verifier-strict.json'));
  result.evidence.verifier_version_boundary = rel(path.join(O, 'evidence/verifier-version-boundary.json'));
  result.initial_preparation_failure = 'Attempt 01 is retained at the owned root. It stopped before native measurements on the historical verifier hash guard; attempt-02 pins and uses both unmodified verifier versions.';
  write(path.join(O, 'result.json'), result);
  const table = entries.map(x => `| \`${x.entry.slice(P.length)}\` | \`${x.raw_sha256}\` | \`${x.adapted_sha256}\` |`).join('\n');
  const report = `# Task 43 — Apollo API raw provenance repair\n\nStatus: **new raw/compiler/adapter provenance established; fresh adapted strict 9/9 MATCH; zero admissions.**\n\n## Scope and finding\n\nThe independent audit of apollo-api-v10 correctly found that all nine durable raw files and raw-archive entries disagree with the H1 compiler inventory. This attempt identifies and proves the cause: the historical \`h1.cjs\` writer at line 8 serializes every non-string with \`JSON.stringify\`, while line 39 passes a Node \`Buffer\` read from each compiler emission. Thus its durable \`.class\` files contain JSON \`{\"type\":\"Buffer\",\"data\":[...]}\`, whereas the inventory hashes actual compiler bytes. This is not the expected four-builder frame adaptation.\n\nAll nine JSON envelopes were independently parsed with byte-range validation. Their decoded payloads exactly match the saved H1 compiler-output inventory, matching \`h1-raw/\` members of \`all-prefixed-build-files.zip\`, and the live old build tree. Historical malformed archive members exactly match the malformed historical raw tree. The complete per-entry evidence is in \`evidence/raw-provenance-reconciliation.json\`; recovered historical payload bytes are separately saved under \`reconstructed/historical-h1-raw/\`. Neither the old candidate nor its seal/review/build was edited. Before/after hashes confirm ${protection.files} historical files unchanged.\n\n## New isolated reproduction\n\nFive unchanged CFR source units (BodyOptions, CloakOptions, CosmeticOptions, HatOptions, PetOptions) and their exact compiler-input copies were forked into this owned tree. The complete nine-class closure includes the four nested builders. Sources are byte-identical to their saved source/input hashes. No method body, name, descriptor, source text or historical hash was changed. Only bounded historical evidence, three unchanged analysis-tool sources and four existing local JAR suppliers were copied; see \`evidence/fork-manifest.json\`.\n\nThe installed Temurin JDK8 javac 1.8.0_492 was invoked once with \`-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none\`, an empty sourcepath, only genuine Lombok 1.18.30 on the target classpath, and the five explicit compiler-input files. Default JDK8 platform/ext/endorsed lookup was inventoried. Target implementations and the original JAR were excluded from that compiler classpath. Toolchain executables, platform files, source inputs, dependency archives, original JAR and verifier/pruner bytes were hashed before native measurements; all pre-native pins were checked again afterward. Java option injection environment variables were cleared for recorded child processes.\n\nFresh compiler exit: **0**. All nine fresh raw hashes reproduce H1 exactly. Unmodified strict verifier raw result: **5 MATCH, 4 MISMATCH, 0 unresolved, 0 missing, 0 errors** (exit 1, expected). The four differing facts are the builder \`build()\` StackMapTables. The unmodified candidate-only \`PruneDeadFrameLocals\` tool, uniform-compact-v1, received only fresh compiler bytes, its input snapshot and its source; no original classes or frames. It changed ${summary.changed_classes.length} classes, ${summary.native_changed_frames} frames and ${summary.native_pruned_slots} local slots. All nine independent AuditFrameBytes checks passed with constant pools, code and every non-frame byte preserved.\n\nFresh adapted strict: **9 MATCH, 0 MISMATCH, 0 unresolved, 0 missing, 0 errors** (exit 0). All nine adapted hashes reproduce saved adapted output exactly. Raw-to-adapted preservation strict retains the expected 5/4 split. Five new ZIP archives preserve sources, compiler inputs, reconstructed historical raw, fresh raw and fresh adapted outputs. Both Node CRC/member/hash checks and a separate .NET ZipArchive readback passed. These are actual binary class bytes, not JSON envelopes.\n\n| Entry (cosmetic/options/) | Raw SHA-256 (fresh = H1) | Adapted SHA-256 (fresh = saved) |\n| --- | --- | --- |\n${table}\n\n## Commands and exact evidence\n\nThe task ran:\n\n1. \`node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs prepare\`\n2. \`node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs measure\`\n3. \`pwsh -NoProfile -File decompiled/agent45-wave2/43-apollo-api-repair/independent-archive-readback.ps1\`\n4. \`node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs finalize\`\n\nExact argv, executable hashes, working directories, timestamps, numeric exits and complete stdout/stderr are retained in \`evidence/processes/\` and \`evidence/commands-actually-run.json\`. There were 18 native measurements: two version queries, one target compile, one helper compile, one candidate snapshot, one candidate prune, nine byte audits, and three strict invocations. No measurement was silently replayed. The fresh compiler argfile and expanded arguments are \`evidence/fresh-javac.args\` and \`evidence/fresh-expanded-arguments.json\`. Source/dependency/platform pins are in \`evidence/pre-native-input-pins.json\`. Strict reports are \`evidence/fresh-raw-strict.json\`, \`evidence/fresh-adapted-strict.json\`, and \`evidence/fresh-preservation-strict.json\`. Exact new files and their hashes are in \`evidence/changed-files.json\` and \`evidence/terminal-inventory.json\`; only this owned tree and its matching owned build tree were written.\n\n## Qualifications and next action\n\n**No admission or reservation edit was made.** The latest pinned ledger snapshot is admissions-016 (331 ordinary, 332 adapted, 663 total). The saved reservation gate still marks these five owners/nine identities as pending or reserved. This task does not reconstruct the complete admission chain, claim globally fresh disjointness, or infer reservation release from absence in an admission. The coordinator must reconcile the reservation against the current append-only ledger and independently review this separate evidence package before deciding any admission. Keep the old malformed package and its audit unchanged.\n\nThe result proves a bounded structural source/compiler/adapter chain under the unchanged resolved-class-structure-v1 policy. Four builders still require candidate-only frame adaptation, and all five complete source units remain a pending adapted proposal. This does not prove byte identity to original classes, original source-text identity, JVM class verification, runtime/linkage behavior, standalone dependency closure, or whole-client readiness. No target classes, client, native libraries or services were loaded/executed; no network, nested agents, dependency installation, Git operation or shared edit occurred. Current input pins and before/after hashes are not retrospective proof of the old session's timing. Whole-client readiness remains **UNKNOWN**.\n`;
  const finalReport = report.replace('three unchanged analysis-tool sources', 'four unchanged analysis-tool sources (including both verifier versions)').replace('There were 18 native measurements:', 'There were 19 native measurements:').replace('and three strict invocations.', 'and four strict invocations.').replace('Source/dependency/platform pins are in', 'A separate historical-verifier adapted run also passed 9/9 using exact historical verifier SHA-256 cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991; its report is `evidence/fresh-adapted-historical-verifier-strict.json`. Current verifier SHA-256 is 89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87. Preparation attempt 01 stopped on that version boundary before any native measurements; its copied inputs and failure receipt remain at the owned root. See `evidence/verifier-version-boundary.json`. Source/dependency/platform pins are in');
  write(path.join(O, 'REPORT.md'), finalReport);
  const changed = [...walk(O), ...walk(B)].filter(p => !p.endsWith(path.sep + 'changed-files.json') && !p.endsWith(path.sep + 'terminal-inventory.json'));
  write(path.join(O, 'evidence/changed-files.json'), { scope: [rel(O), rel(B)], files: changed.map(rel), note: 'Every listed file is new in this task. This list excludes only itself and terminal-inventory.json; both are also new.' });
  const final = [...walk(O), ...walk(B)].filter(p => p !== path.join(O, 'evidence/terminal-inventory.json'));
  write(path.join(O, 'evidence/terminal-inventory.json'), { schema: 'task43-terminal-inventory-v1', scope: [rel(O), rel(B)], excludes_only: rel(path.join(O, 'evidence/terminal-inventory.json')), files: final.map(info) });
  console.log(JSON.stringify({ phase: 'finalize', result: rel(path.join(O, 'result.json')), report: rel(path.join(O, 'REPORT.md')), historical_files_unchanged: protection.files, evidence_files: final.length, admitted: 0 }));
}
const phase = process.argv[2];
try {
  if (phase === 'prepare') prepare();
  else if (phase === 'measure') measure();
  else if (phase === 'finalize') finalize();
  else throw Error('Expected prepare, measure or finalize');
} catch (e) {
  const failure = path.join(O, 'evidence', 'failure-' + String(phase) + '-' + Date.now() + '.json');
  try { write(failure, { phase, message: String(e), stack: e.stack, observed_utc: new Date().toISOString(), note: 'No blind retry: inspect preserved output/receipts before making another attempt.' }); } catch (_) {}
  console.error(e.stack); process.exitCode = 1;
}
