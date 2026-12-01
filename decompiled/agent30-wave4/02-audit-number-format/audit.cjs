'use strict';

// Task02 orchestration: static archive inspection and isolated tool invocations only.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = 'decompiled/agent30-wave4/02-audit-number-format';
const BUILD = 'fabric-mod/build/agent30-wave4/02-audit-number-format';
const UP = 'decompiled/agent45-wave2/50-number-format-recovery';
const OWNER = 'com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR';
const ENTRY = OWNER + '.class';
const J17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const J21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const abs = p => path.isAbsolute(p) ? p : path.resolve(ROOT, p);
const slash = p => p.replace(/\\/g, '/');
const digest = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const meta = p => { const b = read(p); return {path: slash(p), bytes: b.length, sha256: digest(b)}; };
function owned(p) {
  const rel = slash(path.relative(ROOT, abs(p)));
  assert([OWN, BUILD].some(root => rel.startsWith(root + '/')), 'Write outside ownership: ' + p);
  return abs(p);
}
function write(p, value) {
  const dest = owned(p); fs.mkdirSync(path.dirname(dest), {recursive: true});
  const bytes = typeof value === 'string' || Buffer.isBuffer(value) ? value : JSON.stringify(value, null, 2) + '\n';
  if (fs.existsSync(dest)) {
    if ([OWN + '/REPORT.md', OWN + '/result.json', OWN + '/inventory.json', OWN + '/evidence/commands-index.json', OWN + '/evidence/final-seal-check.json'].includes(p)) {
      fs.writeFileSync(dest, bytes); return;
    }
    assert.deepEqual(fs.readFileSync(dest), Buffer.isBuffer(bytes) ? bytes : Buffer.from(bytes)); return;
  }
  fs.writeFileSync(dest, bytes, {flag: 'wx'});
}
function walk(p) {
  const out = [];
  function visit(rel) {
    const stat = fs.lstatSync(abs(rel)); assert(!stat.isSymbolicLink(), 'Symlink: ' + rel);
    if (stat.isDirectory()) for (const name of fs.readdirSync(abs(rel)).sort()) visit(rel + '/' + name);
    else { assert(stat.isFile()); out.push(slash(rel)); }
  }
  visit(p); return out;
}
const pins = new Map();
function pin(p, expected) {
  const m = meta(p);
  if (expected?.sha256) assert.equal(m.sha256, expected.sha256, 'Hash: ' + p);
  if (expected?.bytes !== undefined) assert.equal(m.bytes, expected.bytes, 'Length: ' + p);
  if (pins.has(m.path)) assert.deepEqual(m, pins.get(m.path));
  pins.set(m.path, m); return m;
}
function load(p, expected) { pin(p, expected); return json(p); }
function command(label, executable, args, expectedExit = 0) {
  const dir = OWN + '/evidence/commands/' + label;
  if (fs.existsSync(abs(dir))) {
    const old = json(dir + '/receipt.json');
    assert.equal(old.label, label); assert.deepEqual(old.argv, [slash(executable), ...args]); assert.equal(old.exit, expectedExit);
    assert.deepEqual(meta(dir + '/stdout.log'), old.stdout); assert.deepEqual(meta(dir + '/stderr.log'), old.stderr);
    console.log(label + ': retained exit ' + old.exit); return old;
  }
  const started = new Date().toISOString();
  const executablePin = meta(executable);
  // Keep the environment bounded, and suppress inherited JVM/compiler injection.
  const env = {};
  for (const key of ['SystemRoot', 'WINDIR', 'PATH', 'PATHEXT', 'TEMP', 'TMP', 'COMSPEC']) {
    const found = Object.keys(process.env).find(k => k.toLowerCase() === key.toLowerCase());
    if (found) env[key] = process.env[found];
  }
  const result = cp.spawnSync(abs(executable), args, {
    cwd: ROOT, env, encoding: null, windowsHide: true, timeout: 60000, maxBuffer: 16 * 1024 * 1024
  });
  write(dir + '/stdout.log', result.stdout || Buffer.alloc(0));
  write(dir + '/stderr.log', result.stderr || Buffer.alloc(0));
  const receipt = {
    schema: 'wave4-task02-native-command-v1', label, started_at: started, completed_at: new Date().toISOString(),
    cwd: slash(ROOT), executable: executablePin, argv: [slash(executable), ...args],
    environment_keys: Object.keys(env), inherited_java_options: false,
    exit: result.status, signal: result.signal, error: result.error?.message || null,
    stdout: meta(dir + '/stdout.log'), stderr: meta(dir + '/stderr.log'),
    expected_exit: expectedExit, target_classes_loaded_or_executed: false
  };
  write(dir + '/receipt.json', receipt);
  assert.equal(result.error, undefined, label + ' spawn failure');
  assert.equal(result.status, expectedExit, label + ' exit (see retained logs)');
  console.log(label + ': exit ' + result.status);
  return receipt;
}

// ZIP central directory, local header, deflate, length and CRC checks. No JAR execution.
const crcTable = Array.from({length: 256}, (_, n) => {
  for (let k = 0; k < 8; k++) n = n & 1 ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
  return n >>> 0;
});
function crc32(b) { let c = 0xffffffff; for (const n of b) c = crcTable[(c ^ n) & 255] ^ (c >>> 8); return (c ^ 0xffffffff) >>> 0; }
function zip(p) {
  const b = read(p); let eocd = -1;
  for (let i = b.length - 22; i >= Math.max(0, b.length - 65557); i--) {
    if (b.readUInt32LE(i) === 0x06054b50 && i + 22 + b.readUInt16LE(i + 20) === b.length) { eocd = i; break; }
  }
  assert(eocd >= 0, 'ZIP EOCD: ' + p);
  assert.equal(b.readUInt16LE(eocd + 4), 0); assert.equal(b.readUInt16LE(eocd + 6), 0);
  const count = b.readUInt16LE(eocd + 10), length = b.readUInt32LE(eocd + 12), start = b.readUInt32LE(eocd + 16);
  assert(count < 65535 && start !== 0xffffffff, 'ZIP64 is outside this bounded reader');
  assert.equal(b.readUInt16LE(eocd + 8), count); assert.equal(start + length, eocd);
  let at = start; const entries = new Map();
  for (let i = 0; i < count; i++) {
    assert.equal(b.readUInt32LE(at), 0x02014b50);
    const flags = b.readUInt16LE(at + 8), method = b.readUInt16LE(at + 10), crc = b.readUInt32LE(at + 16);
    const packed = b.readUInt32LE(at + 20), size = b.readUInt32LE(at + 24);
    const n = b.readUInt16LE(at + 28), extra = b.readUInt16LE(at + 30), comment = b.readUInt16LE(at + 32);
    const local = b.readUInt32LE(at + 42), name = b.subarray(at + 46, at + 46 + n).toString('utf8');
    assert(!entries.has(name), 'Duplicate ZIP member: ' + name); assert.equal(flags & 1, 0, 'Encrypted ZIP');
    entries.set(name, {name, method, crc, packed, size, local}); at += 46 + n + extra + comment;
  }
  assert.equal(at, start + length);
  return {
    names: [...entries.keys()].sort(),
    member(name) {
      const e = entries.get(name); assert(e, 'Missing ZIP member: ' + name);
      const o = e.local; assert.equal(b.readUInt32LE(o), 0x04034b50); assert.equal(b.readUInt16LE(o + 8), e.method);
      const n = b.readUInt16LE(o + 26), ex = b.readUInt16LE(o + 28);
      assert.equal(b.subarray(o + 30, o + 30 + n).toString('utf8'), name);
      const data = b.subarray(o + 30 + n + ex, o + 30 + n + ex + e.packed);
      assert.equal(data.length, e.packed);
      const out = e.method === 0 ? Buffer.from(data) : e.method === 8 ? zlib.inflateRawSync(data) : assert.fail('ZIP compression');
      assert.equal(out.length, e.size); assert.equal(crc32(out), e.crc); return out;
    }
  };
}
const ownerOf = entry => entry.replace(/\.class$/, '').split('$')[0];
const inOwner = entry => entry === ENTRY || entry.startsWith(OWNER + '$') && entry.endsWith('.class');
function rowsOf(j) {
  for (const key of ['classes', 'accepted', 'entries', 'rows']) if (Array.isArray(j[key])) return j[key];
  throw Error('No direct class array');
}
function normalize(row, origin) {
  const entry = row.entry;
  assert(typeof entry === 'string' && entry.endsWith('.class'), 'Class identity: ' + origin);
  const label = row.pipeline || row.classification;
  const pipeline = label === 'ordinary' || label?.startsWith('ordinary-') ? 'ordinary'
    : label === 'adapted' || label?.includes('adapted') ? 'adapted' : assert.fail('Unknown classification: ' + label);
  const original = row.original_class_sha256 || row.original_sha256 || row.originalSha256 || row.originalClassSha256
    || row.strict_result?.original_sha256 || row.strict?.original_sha256;
  assert(/^[a-f0-9]{64}$/.test(original), 'Missing original hash: ' + entry);
  return {entry, pipeline, source_owner_root: ownerOf(entry), original_sha256: original, origin};
}
function counts(rows) {
  const values = [...rows]; const ordinary = values.filter(r => r.pipeline === 'ordinary').length;
  return {ordinary, adapted: values.length - ordinary, union: values.length};
}
function countCheck(actual, expected) {
  for (const key of ['ordinary', 'adapted', 'union']) assert.equal(actual[key], expected[key], 'Counts ' + key);
}

function preflight() {
  const existingBuildFiles = walk(BUILD);
  assert(existingBuildFiles.length === 0 || (existingBuildFiles.length === 1 && existingBuildFiles[0] === BUILD + '/original/' + ENTRY),
    'Build directory contains unexpected files');
  const original = pin('lunar-original.jar', {bytes: 58984756, sha256: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'});
  const upstreamInventory = load(UP + '/inventory.json');
  for (const row of upstreamInventory.files) pin(row.path, row);
  for (const p of ['fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs', 'fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs']) pin(p);
  command('00-upstream-complete-seal', process.execPath, [abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'), ROOT,
    UP + '/inventory.json', UP, 'fabric-mod/build/agent45-wave2/50-number-format-recovery']);
  const upstreamSeal = json(OWN + '/evidence/commands/00-upstream-complete-seal/stdout.log');
  assert.equal(upstreamSeal.status, 'INTEGRITY_AND_COMPLETENESS_PASS'); assert.equal(upstreamSeal.files, 129);
  write(OWN + '/evidence/upstream-seal.json', upstreamSeal);
  const archive = zip('lunar-original.jar');
  const classEntries = archive.names.filter(n => n.endsWith('.class'));
  assert.equal(classEntries.length, 17432);
  const originalClosure = classEntries.filter(inOwner); assert.deepEqual(originalClosure, [ENTRY]);
  write(BUILD + '/original/' + ENTRY, archive.member(ENTRY));
  assert.equal(meta(BUILD + '/original/' + ENTRY).sha256, '64df7fe21f93e4a59571607f0303a064d399f9dace38b6ddfc2dc397b8301044');
  write(OWN + '/selected-entries.txt', ENTRY + '\n');

  const baseline = 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
  const v8 = load(baseline, {sha256: 'ca8ebfcab61997a429643673ffbe77854f894c797e582b5fdb2f3b5598ad5e86'});
  const admitted = new Map(); const contributions = []; const ledgers = [];
  function add(manifest, descriptor) {
    const m = load(manifest, descriptor); const rows = rowsOf(m).map(r => normalize(r, manifest));
    assert.equal(new Set(rows.map(r => r.entry)).size, rows.length, 'Duplicate contribution identities');
    for (const r of rows) { assert(!admitted.has(r.entry), 'Admission overlap ' + r.entry); admitted.set(r.entry, r); }
    const c = counts(rows);
    if (descriptor) { assert.equal(c.ordinary, descriptor.new_ordinary); assert.equal(c.adapted, descriptor.new_adapted); }
    contributions.push({manifest: pin(manifest), counts: c, historical_hash_present: !!descriptor?.sha256});
  }
  add(baseline); countCheck(counts(admitted.values()), {ordinary: 279, adapted: 223, union: 502});
  let previousPath = null, previousContributions = [];
  for (let i = 1; i <= 8; i++) {
    const p = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/' + (i === 1 ? 'admissions.json' : `admissions-${String(i).padStart(3, '0')}.json`);
    const l = load(p); pin(l.baseline.path, l.baseline); assert.equal(l.baseline.path, baseline);
    if (previousPath) { assert.equal(l.previous_admission_ledger.path, previousPath); pin(previousPath, l.previous_admission_ledger); }
    assert.deepEqual(l.contributions.slice(0, previousContributions.length), previousContributions, 'v9 append-only prefix');
    for (const c of l.contributions.slice(previousContributions.length)) add(c.path, c);
    countCheck(counts(admitted.values()), l.current);
    ledgers.push({manifest: pin(p), counts: counts(admitted.values())}); previousPath = p; previousContributions = l.contributions;
  }
  countCheck(counts(admitted.values()), {ordinary: 286, adapted: 312, union: 598});
  for (let i = 1; i <= 21; i++) {
    const p = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
    const l = load(p); assert.equal(l.previous.path, previousPath); pin(previousPath, l.previous);
    countCheck(counts(admitted.values()), l.previous); add(l.contribution.path, l.contribution);
    countCheck(counts(admitted.values()), l.current);
    ledgers.push({manifest: pin(p), counts: counts(admitted.values())}); previousPath = p;
  }
  countCheck(counts(admitted.values()), {ordinary: 359, adapted: 346, union: 705});
  const identities = [...admitted.values()].sort((a, b) => a.entry.localeCompare(b.entry));
  for (const r of identities) assert.equal(digest(archive.member(r.entry)), r.original_sha256, 'Baseline original member hash: ' + r.entry);
  assert.equal(identities.filter(r => r.source_owner_root === OWNER).length, 0);
  const admissionEvidence = {
    schema: 'wave4-task02-independent-baseline021-v1', head: pin(previousPath), counts: counts(identities),
    ledgers, contributions, identities, duplicate_identities: [], ordinary_adapted_disjoint: true,
    all_705_original_member_hashes_verified: true, selected_owner: OWNER, admitted_owner_overlap: [],
    qualification: 'Historical v9 contribution references without a hash are pinned at audit time only; sealed v8 is the reconstruction boundary.'
  };
  write(OWN + '/evidence/baseline021.json', admissionEvidence);

  const reservationPaths = [
    'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
    'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
    'decompiled/roundtrip-candidates/config-persistence-v11-retry/evidence/inputs/reserved-inputs.json',
    'decompiled/roundtrip-candidates/render-resource-extensions-v11-retry/evidence/reserved-inputs.json',
    'decompiled/roundtrip-candidates/render-math-v11-retry/evidence/reserved-inputs.json',
    'decompiled/agent45-wave2/42-reservation-refresh/reserved-inputs-refreshed.json',
    'decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json',
    'decompiled/agent45-wave2/44b-apollo-api-audit/attempt-03/inputs/task42/reserved-inputs-refreshed.json'
  ];
  function exactRefs(value, pointer = '', result = []) {
    if (typeof value === 'string' && (value === OWNER || inOwner(value))) result.push({pointer, value});
    else if (Array.isArray(value)) value.forEach((v, i) => exactRefs(v, pointer + '/' + i, result));
    else if (value && typeof value === 'object') for (const [k, v] of Object.entries(value)) {
      // The unselected remainder of a full-JAR strict report is not a proposal.
      if (k !== 'original_only') exactRefs(v, pointer + '/' + k, result);
    }
    return result;
  }
  const reservations = reservationPaths.map(p => ({snapshot: pin(p), exact_owner_or_entry_references: exactRefs(load(p))}));
  assert(reservations.every(r => r.exact_owner_or_entry_references.length === 0));
  const frontierPath = 'decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json';
  const frontier = load(frontierPath, {bytes: 119190, sha256: '900c2fa263b8d09cacd9f8dc8282b020a6d51af2720595a821380675ece24c3d'});
  const candidates = frontier.selections || [];
  const selected = candidates.find(x => x.owner === OWNER);
  assert(selected, 'Selected candidate absent from pinned frontier');
  const prior = load(UP + '/evidence/admissions.json');
  assert.equal(prior.selected_full_owner, OWNER); assert.equal(prior.counts.union, 682);
  assert.equal(prior.selected_disjoint, true); assert.deepEqual(prior.admitted_overlap, []);
  write(OWN + '/evidence/reservations-and-prior-proposals.json', {
    schema: 'wave4-task02-owner-reservation-audit-v1', selected_owner: OWNER, baseline_owner_overlap: [],
    historical_snapshots: reservations, selected_frontier_record: {frontier: pin(frontierPath), rank: 1, owner: selected.owner, selected_entries: selected.complete_source_owner_closure},
    earlier_wave2_reconstruction: pin(UP + '/evidence/admissions.json'), audited_pending_proposal: UP,
    qualification: 'Task02 explicitly audits the pending Task50 proposal. Frontier is selection metadata; original_only verifier entries are unselected controls. No reservation is released.'
  });

  const source = OWN + '/sources/unchanged/' + OWNER + '.java';
  const sourceHash = 'e68a81ac49a6794e30f2d470252ef66993d1cd7aad48bb86150efb8404376bd0';
  const sourceOrigins = [source, UP + '/sources/unchanged/' + OWNER + '.java', 'decompiled/render-complete/raw/' + OWNER + '.java'];
  const sources = sourceOrigins.map(p => pin(p, {sha256: sourceHash, bytes: 4358}));
  const helperDir = OWN + '/dependencies/genuine-original';
  const suppliers = walk(helperDir).map(p => {
    const entry = p.slice(helperDir.length + 1), bytes = archive.member(entry), m = pin(p);
    assert.equal(m.sha256, digest(bytes)); assert.equal(m.bytes, bytes.length); assert(!inOwner(entry));
    return {entry, artifact: m, original_archive: original, original_member: entry, original_bytes_identical: true};
  });
  assert.equal(suppliers.length, 2);
  const lombok = pin(OWN + '/dependencies/lombok-1.18.30.jar', {sha256: '14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998', bytes: 2011339});
  pin('decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar', lombok);
  const lombokZip = zip(lombok.path); assert.equal(lombokZip.names.filter(inOwner).length, 0);
  const generated = lombokZip.member('lombok/Generated.class');
  assert.equal(digest(generated), 'c06c360b68ff84263faf2108427b9a76cecac033a274fd5d5472094f32f668d9');
  const tools = [
    [OWN + '/tools/PruneDeadFrameLocals.java', 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java', '432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'],
    [OWN + '/tools/current/RecoveredClassVerifier.java', 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'],
    [OWN + '/tools/historical/RecoveredClassVerifier.java', 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java', 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'],
    [OWN + '/tools/AuditFrameBytes.java', UP + '/tools/AuditFrameBytes.java', 'a754ba805c6e7f5029ce6c8cbc364a15c9151b21a7e720b036cc847fa82607ad']
  ].map(([copy, origin, sha256]) => ({copy: pin(copy, {sha256}), origin: pin(origin, {sha256}), unchanged: true}));
  const asm = ['asm-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar'].map(name => {
    const copy = pin(OWN + '/dependencies/' + name), origin = pin('decompiled/roundtrip-candidates/hud-editor-v5/dependencies/' + name, copy);
    return {copy, origin, unchanged: true};
  });
  const jdk = [];
  for (const [dir, names] of [[J17, ['bin/javac.exe', 'bin/java.exe', 'bin/server/jvm.dll', 'lib/modules', 'lib/ct.sym', 'release']],
    [J21, ['bin/javac.exe', 'bin/java.exe', 'bin/javap.exe', 'bin/server/jvm.dll', 'lib/modules', 'lib/ct.sym', 'release']]]) {
    for (const name of names) jdk.push(pin(dir + '/' + name));
  }
  pin(process.execPath);
  for (const p of ['decompiled/agent30-wave4/README.md', 'decompiled/agent30-wave4/tasks.json', 'fabric-mod/docs/deobfuscation/README.md']) pin(p);
  write(OWN + '/evidence/closure-and-provenance.json', {
    schema: 'wave4-task02-closure-and-compiler-inputs-v1', original_archive: original, original_class_entries: classEntries.length,
    owner: OWNER, original_closure: originalClosure.map(entry => ({entry, artifact: meta(BUILD + '/original/' + entry)})),
    source_origins: sources, unchanged_source: true, source_repairs: [], sources_passed_to_javac: [source],
    suppliers, lombok, generated_annotation: {entry: 'lombok/Generated.class', bytes: generated.length, sha256: digest(generated)},
    selected_implementation_in_classpath: false, classpath_roots: [helperDir, lombok.path],
    empty_sourcepath: BUILD + '/empty-sourcepath', processor_execution: false, implicit_compilation: false,
    custom_compiler: false, namespace_rewrite: false, tools, asm, jdk, dependency_supplier_credit: 0,
    target_classes_loaded_or_executed: false
  });
  write(OWN + '/evidence/inputs-before.json', {schema: 'wave4-task02-protected-inputs-v1', pinned_at: new Date().toISOString(),
    qualification: 'Read-only discovery preceded these pins; reproduction starts after this record.', files: [...pins.values()].sort((a, b) => a.path.localeCompare(b.path))});
  console.log('Preflight PASS: upstream 129-file seal; baseline 359 + 346 = 705; complete singleton closure.');
}

function reproduce() {
  const p = json(OWN + '/evidence/closure-and-provenance.json');
  for (const m of json(OWN + '/evidence/inputs-before.json').files) assert.deepEqual(meta(m.path), m, 'Pre-reproduction input drift');
  const empty = abs(BUILD + '/empty-sourcepath'); fs.mkdirSync(owned(BUILD + '/empty-sourcepath'), {recursive: true});
  const asm = p.asm.map(x => abs(x.copy.path)).join(path.delimiter);
  const javac = J21 + '/bin/javac.exe', java = J21 + '/bin/java.exe';
  command('02-jdk17-compiler-version', J17 + '/bin/javac.exe', ['-version']);
  command('03-jdk21-runtime-version', java, ['-version']);
  const flags = ['-J-Xmx512m', '--release', '21', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', empty];
  command('04-build-unchanged-frame-tools', javac, [...flags, '-classpath', asm, '-d', abs(BUILD + '/tools/adapters'),
    abs(OWN + '/tools/PruneDeadFrameLocals.java'), abs(OWN + '/tools/AuditFrameBytes.java')]);
  for (const version of ['current', 'historical']) command('05-build-' + version + '-verifier', javac,
    [...flags, '-classpath', empty, '-d', abs(BUILD + '/tools/' + version), abs(OWN + '/tools/' + version + '/RecoveredClassVerifier.java')]);
  command('06-isolated-clean-view-compile', J17 + '/bin/javac.exe', [
    '-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-verbose',
    '-sourcepath', empty, '-classpath', p.classpath_roots.map(abs).join(path.delimiter), '-d', abs(BUILD + '/raw'),
    abs(OWN + '/sources/unchanged/' + OWNER + '.java')
  ]);
  const rawFiles = walk(BUILD + '/raw'); assert.deepEqual(rawFiles.map(x => x.slice((BUILD + '/raw/').length)), [ENTRY]);
  assert.equal(meta(rawFiles[0]).sha256, '8bd21f8e9941983b17da3b05cdedce898eed7888d5d819ee8ec63c89d9472444');
  for (const version of ['current', 'historical']) command('07-' + version + '-raw-strict', java,
    ['-Xmx512m', '-cp', abs(BUILD + '/tools/' + version), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'),
      '--recompiled', abs(BUILD + '/raw'), '--output', abs(OWN + '/evidence/' + version + '-raw-strict.json')], 1);
  const toolCp = abs(BUILD + '/tools/adapters') + path.delimiter + asm;
  command('08-candidate-only-frame-snapshot', java, ['-Xmx512m', '-cp', toolCp, 'PruneDeadFrameLocals', '--snapshot',
    '--input', abs(BUILD + '/raw'), '--report', abs(BUILD + '/frame-input.tsv')]);
  command('09-candidate-only-frame-adaptation', java, ['-Xmx512m', '-cp', toolCp, 'PruneDeadFrameLocals',
    '--input', abs(BUILD + '/raw'), '--expect-input', abs(BUILD + '/frame-input.tsv'), '--source', abs(OWN + '/tools/PruneDeadFrameLocals.java'),
    '--encoding', 'compact', '--output', abs(BUILD + '/final'), '--report', abs(BUILD + '/frame-audit.json')]);
  assert.deepEqual(walk(BUILD + '/final').map(x => x.slice((BUILD + '/final/').length)), [ENTRY]);
  assert.equal(meta(BUILD + '/final/' + ENTRY).sha256, '0b61fc247a078f0fce9d8287c37d19e7add03361ad7db6f5c3d77513616d9c86');
  command('10-independent-nonframe-audit', java, ['-Xmx512m', '-cp', abs(BUILD + '/tools/adapters'), 'AuditFrameBytes',
    abs(BUILD + '/raw/' + ENTRY), abs(BUILD + '/final/' + ENTRY), abs(OWN + '/evidence/independent-nonframe-audit.json')]);
  for (const version of ['current', 'historical']) command('11-' + version + '-final-strict', java,
    ['-Xmx512m', '-cp', abs(BUILD + '/tools/' + version), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'),
      '--recompiled', abs(BUILD + '/final'), '--output', abs(OWN + '/evidence/' + version + '-final-strict.json')]);
  for (const stage of ['original', 'raw', 'final']) command('12-javap-' + stage, J21 + '/bin/javap.exe',
    ['-J-Xmx512m', '-p', '-s', '-c', '-v', abs(BUILD + '/' + stage + '/' + ENTRY)]);
  console.log('Reproduction complete; fresh raw and final comparisons retained.');
}

if (require.main === module) {
  const phase = process.argv[2];
  if (phase === 'preflight') preflight();
  else if (phase === 'reproduce') reproduce();
  else throw Error('Expected preflight or reproduce');
}
module.exports = {ROOT, OWN, BUILD, UP, OWNER, ENTRY, abs, read, json, meta, write, walk, command, digest};
