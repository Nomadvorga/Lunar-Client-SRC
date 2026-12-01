'use strict';

// Task09 only. Reads sealed inputs and writes below this task directory.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');

const ROOT = path.resolve(__dirname, '../../..');
const TASK = path.relative(ROOT, __dirname).replace(/\\/g, '/');
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const CURRENT = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const HISTORICAL = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const CURRENT_SHA = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const HISTORICAL_SHA = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const ORIGINAL = 'lunar-original.jar';
const ORIGINAL_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const V8_SHA = 'ca8ebfcab61997a429643673ffbe77854f894c797e582b5fdb2f3b5598ad5e86';
const BASELINE = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';
const BASELINE_SHA = '83fa9d8e4b45133df20b31ee3de35dcf1ab42a910ba914cddef23ff4e46fcf0a';
const V11_RESERVATIONS = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const SELECTED = [
  'com/lunarclient/apollo/player/v1/ModMessageOrBuilder',
  'com/lunarclient/apollo/player/v1/PlayerHandshakeMessageOrBuilder',
  'com/lunarclient/apollo/player/v1/UpdatePlayerWorldMessageOrBuilder',
  'com/lunarclient/apollo/team/v1/ResetTeamMembersMessageOrBuilder',
  'com/lunarclient/apollo/team/v1/TeamMemberOrBuilder',
  'com/lunarclient/apollo/team/v1/UpdateTeamMembersMessageOrBuilder'
];

const abs = p => path.resolve(ROOT, p);
const rel = p => path.relative(ROOT, p).replace(/\\/g, '/');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const assert = (ok, m) => { if (!ok) throw Error(m); };
const pin = p => { const b = fs.readFileSync(abs(p)); return {path: rel(abs(p)), bytes: b.length, sha256: sha(b)}; };
function write(p, bytes) {
  const q = abs(p), relp = path.relative(__dirname, q);
  assert(relp !== '..' && !relp.startsWith('..' + path.sep) && !path.isAbsolute(relp), 'write outside owned task: ' + p);
  fs.mkdirSync(path.dirname(q), {recursive: true});
  fs.writeFileSync(q, bytes);
}
function json(p, value) { write(p, Buffer.from(JSON.stringify(value, null, 2) + '\n', 'utf8')); }
function load(p) { return JSON.parse(fs.readFileSync(abs(p), 'utf8')); }
function walk(p) {
  if (!fs.existsSync(abs(p))) return [];
  return fs.readdirSync(abs(p), {withFileTypes: true}).flatMap(e => {
    assert(!e.isSymbolicLink(), 'symbolic link in owned tree: ' + p + '/' + e.name);
    return e.isDirectory() ? walk(p + '/' + e.name) : [p + '/' + e.name];
  }).sort();
}

const crcTable = Uint32Array.from({length: 256}, (_, n) => {
  for (let k = 0; k < 8; k++) n = n & 1 ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
  return n >>> 0;
});
function crc32(b) { let c = 0xffffffff; for (const x of b) c = crcTable[(c ^ x) & 255] ^ (c >>> 8); return (c ^ 0xffffffff) >>> 0; }
function safeEntry(s) { return !!s && !/[:\\]/.test(s) && !s.startsWith('/') && s.split('/').every(x => x && x !== '.' && x !== '..'); }

function readZip(p) {
  const bytes = fs.readFileSync(abs(p));
  let eocd = bytes.length - 22;
  while (eocd >= Math.max(0, bytes.length - 65557) && bytes.readUInt32LE(eocd) !== 0x06054b50) eocd--;
  assert(eocd >= 0, 'ZIP end record not found: ' + p);
  assert(bytes.readUInt16LE(eocd + 4) === 0 && bytes.readUInt16LE(eocd + 6) === 0, 'split ZIP not supported');
  const count = bytes.readUInt16LE(eocd + 10); assert(count < 65535, 'ZIP64 not supported by bounded reader');
  let at = bytes.readUInt32LE(eocd + 16); const entries = new Map();
  for (let i = 0; i < count; i++) {
    assert(bytes.readUInt32LE(at) === 0x02014b50, 'bad central directory');
    const method = bytes.readUInt16LE(at + 10), crc = bytes.readUInt32LE(at + 16);
    const compressed = bytes.readUInt32LE(at + 20), size = bytes.readUInt32LE(at + 24);
    const nl = bytes.readUInt16LE(at + 28), xl = bytes.readUInt16LE(at + 30), cl = bytes.readUInt16LE(at + 32);
    const name = bytes.toString('utf8', at + 46, at + 46 + nl), offset = bytes.readUInt32LE(at + 42);
    assert(safeEntry(name) && !entries.has(name), 'unsafe or duplicate ZIP entry: ' + name);
    entries.set(name, {name, method, crc, compressed, size, offset}); at += 46 + nl + xl + cl;
  }
  function read(name) {
    const e = entries.get(name); assert(e, 'missing original entry: ' + name);
    assert(bytes.readUInt32LE(e.offset) === 0x04034b50, 'bad local header: ' + name);
    const start = e.offset + 30 + bytes.readUInt16LE(e.offset + 26) + bytes.readUInt16LE(e.offset + 28);
    const data = bytes.subarray(start, start + e.compressed);
    const out = e.method === 0 ? Buffer.from(data) : e.method === 8 ? zlib.inflateRawSync(data) : null;
    assert(out && out.length === e.size && crc32(out) === e.crc, 'original member integrity failed: ' + name);
    return out;
  }
  return {entries, read, sha256: sha(bytes), bytes: bytes.length};
}

function writeZip(p, rows) {
  const q = abs(p); fs.mkdirSync(path.dirname(q), {recursive: true});
  if (fs.existsSync(q)) {
    const existing = readZip(p);
    assert(existing.entries.size === rows.length, 'existing owned ZIP entry count differs: ' + p);
    for (const row of rows) assert(existing.entries.has(row.entry) && sha(existing.read(row.entry)) === sha(row.bytes), 'existing owned ZIP bytes differ: ' + row.entry);
    return pin(p);
  }
  const fd = fs.openSync(q, 'wx'), central = []; let offset = 0;
  try {
    assert(rows.length < 65535, 'ZIP64 not supported by bounded writer');
    for (const row of rows.slice().sort((a, b) => a.entry.localeCompare(b.entry, 'en'))) {
      assert(safeEntry(row.entry), 'unsafe ZIP output entry');
      const n = Buffer.from(row.entry, 'utf8'), data = row.bytes, compressed = zlib.deflateRawSync(data, {level: 9}), crc = crc32(data);
      const h = Buffer.alloc(30); h.writeUInt32LE(0x04034b50, 0); h.writeUInt16LE(20, 4); h.writeUInt16LE(0x800, 6); h.writeUInt16LE(8, 8);
      h.writeUInt16LE(33, 10); h.writeUInt16LE(33, 12); h.writeUInt32LE(crc, 14); h.writeUInt32LE(compressed.length, 18); h.writeUInt32LE(data.length, 22); h.writeUInt16LE(n.length, 26);
      fs.writeSync(fd, h); fs.writeSync(fd, n); fs.writeSync(fd, compressed);
      const c = Buffer.alloc(46); c.writeUInt32LE(0x02014b50, 0); c.writeUInt16LE(20, 4); c.writeUInt16LE(20, 6); c.writeUInt16LE(0x800, 8); c.writeUInt16LE(8, 10);
      c.writeUInt16LE(33, 12); c.writeUInt16LE(33, 14); c.writeUInt32LE(crc, 16); c.writeUInt32LE(compressed.length, 20); c.writeUInt32LE(data.length, 24); c.writeUInt16LE(n.length, 28); c.writeUInt32LE(offset, 42);
      central.push(c, n); offset += h.length + n.length + compressed.length;
    }
    const dir = Buffer.concat(central), end = Buffer.alloc(22); end.writeUInt32LE(0x06054b50, 0); end.writeUInt16LE(rows.length, 8); end.writeUInt16LE(rows.length, 10); end.writeUInt32LE(dir.length, 12); end.writeUInt32LE(offset, 16);
    fs.writeSync(fd, dir); fs.writeSync(fd, end);
  } finally { fs.closeSync(fd); }
  const z = readZip(p); assert(z.entries.size === rows.length, 'supplier ZIP entry count mismatch');
  for (const row of rows) assert(sha(z.read(row.entry)) === sha(row.bytes), 'supplier ZIP readback mismatch: ' + row.entry);
  return pin(p);
}

function classInfo(b) {
  let at = 0; const u1 = () => b.readUInt8(at++), u2 = () => { const n = b.readUInt16BE(at); at += 2; return n; }, u4 = () => { const n = b.readUInt32BE(at); at += 4; return n; };
  assert(u4() === 0xcafebabe, 'invalid class magic'); const minor = u2(), major = u2(), count = u2(), pool = [];
  for (let i = 1; i < count; i++) {
    const tag = u1();
    if (tag === 1) { const n = u2(); pool[i] = {tag, text: b.toString('utf8', at, at + n)}; at += n; }
    else if ([7, 8, 16, 19, 20].includes(tag)) pool[i] = {tag, index: u2()};
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) { pool[i] = {tag}; at += 4; }
    else if (tag === 5 || tag === 6) { pool[i] = {tag}; at += 8; i++; }
    else if (tag === 15) { pool[i] = {tag}; at += 3; }
    else throw Error('unknown constant-pool tag ' + tag);
  }
  const utf = i => i ? pool[i]?.text : null, cls = i => i ? utf(pool[i]?.index) : null;
  function attrs() { const out = []; for (let n = u2(); n; n--) { const name = utf(u2()), size = u4(), start = at; at += size; assert(at <= b.length, 'truncated attribute'); out.push({name, size, bytes: b.subarray(start, at)}); } return out; }
  const accessOffset = at, access = u2(), name = cls(u2()), superclass = cls(u2()), interfaces = [];
  for (let n = u2(); n; n--) interfaces.push(cls(u2()));
  function members() { const out = []; for (let n = u2(); n; n--) { const accessOffset = at, access = u2(), memberName = utf(u2()), descriptor = utf(u2()), attributes = attrs(); out.push({accessOffset, access, name: memberName, descriptor, attributes: attributes.map(a => ({name: a.name, bytes: a.size, sha256: sha(a.bytes)}))}); } return out; }
  const fields = members(), methods = members(), attributes = attrs(), innerClasses = [];
  for (const a of attributes.filter(x => x.name === 'InnerClasses')) for (let n = a.bytes.readUInt16BE(0), off = 2; n; n--, off += 8) innerClasses.push({inner: cls(a.bytes.readUInt16BE(off)), outer: cls(a.bytes.readUInt16BE(off + 2)), innerName: utf(a.bytes.readUInt16BE(off + 4)), access: a.bytes.readUInt16BE(off + 6)});
  const get = n => attributes.find(a => a.name === n)?.bytes, nest = get('NestMembers'), nestMembers = [];
  if (nest) for (let n = nest.readUInt16BE(0), off = 2; n; n--, off += 2) nestMembers.push(cls(nest.readUInt16BE(off)));
  assert(at === b.length, 'trailing class bytes for ' + name);
  return {name, minor, major, accessOffset, access, superclass, interfaces, fields, methods, attributes: attributes.map(a => ({name: a.name, bytes: a.size, sha256: sha(a.bytes)})), innerClasses, nestHost: get('NestHost') ? cls(get('NestHost').readUInt16BE(0)) : null, nestMembers, enclosingClass: get('EnclosingMethod') ? cls(get('EnclosingMethod').readUInt16BE(0)) : null};
}

function command(name, executable, args, role, outputs = []) {
  const stem = TASK + '/commands/' + name;
  assert(!fs.existsSync(abs(stem + '.json')), 'command receipt already exists: ' + name);
  const receipt = {schema: 'actual-command-receipt-v1', name, role, executable, executable_sha256: pin(executable).sha256, arguments: args,
    working_directory: ROOT, shell: false, started_utc: new Date().toISOString(), sanitized_environment_names: ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH']};
  const env = {...process.env}; for (const k of receipt.sanitized_environment_names) delete env[k];
  const result = cp.spawnSync(executable, args.map(x => String(x)), {cwd: ROOT, shell: false, encoding: null, maxBuffer: 64 * 1024 * 1024, timeout: 120000, env});
  write(stem + '.stdout.log', result.stdout || Buffer.alloc(0)); write(stem + '.stderr.log', result.stderr || Buffer.alloc(0));
  Object.assign(receipt, {finished_utc: new Date().toISOString(), exit_code: result.status, signal: result.signal || null,
    spawn_error: result.error ? {code: result.error.code, message: result.error.message} : null,
    stdout: pin(stem + '.stdout.log'), stderr: pin(stem + '.stderr.log'), outputs: outputs.filter(p => fs.existsSync(abs(p))).map(pin)});
  json(stem + '.json', receipt);
  console.log(name + ': exit=' + result.status + (result.stdout?.length ? ' ' + result.stdout.toString('utf8').trim().slice(0, 240) : ''));
  return receipt;
}

function rowsFromManifest(m, p) {
  for (const k of ['classes', 'accepted', 'entries', 'rows']) if (Array.isArray(m[k])) return m[k].map(r => typeof r === 'string' ? {entry: r} : r);
  throw Error('no exact identity array in manifest ' + p);
}
function addRows(set, manifest, expected, label) {
  const rows = rowsFromManifest(manifest, label); const before = set.size;
  assert(rows.length === expected, 'manifest row count mismatch in ' + label + ': expected ' + expected + ', got ' + rows.length);
  const local = new Set();
  for (const row of rows) { assert(typeof row.entry === 'string' && row.entry.endsWith('.class'), 'invalid admission identity in ' + label); set.add(row.entry); }
  for (const row of rows) { assert(!local.has(row.entry), 'duplicate identity within manifest ' + label + ': ' + row.entry); local.add(row.entry); }
  assert(set.size - before === expected, 'admission delta mismatch in ' + label + ': expected ' + expected + ', got ' + (set.size - before));
  return rows.length;
}

function priorIdentityScan() {
  const names = new Set(SELECTED.map(o => o + '.java'));
  const files = [
    'decompiled/roundtrip-candidates/apollo-api-v5/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/apollo-api-v7/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/apollo-api-v8/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/apollo-api-v9/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/apollo-protobuf-v6/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/apollo-contracts-v6/evidence/source-dispositions.json',
    'decompiled/roundtrip-candidates/events-payload-v10/result.json',
    'decompiled/roundtrip-candidates/events-order-v9/result.json',
    'decompiled/agent45-wave3/07-event-payload-batch/result.json',
    'decompiled/agent45-wave3/13-world-render-batch/result.json',
    'decompiled/agent45-wave3/17-chat-text-batch/result.json',
    'decompiled/agent45-wave2/43-apollo-api-repair/result.json',
    'decompiled/agent45-wave2/44b-apollo-api-audit/attempt-03/result.json'
  ];
  const roots = ['decompiled/roundtrip-candidates', 'decompiled/agent45-wave2', 'decompiled/agent45-wave3'];
  const excludedDirs = new Set(['build', 'classes', 'dependencies', 'node_modules', 'original-static', 'proof-workspace', 'payload', 'raw', 'readable']);
  const wantedFiles = /^(selection(?:-h\d+)?|source-dispositions|accepted-classes|accepted-adapted-entries|accepted-entries|result|qualified-entries)\.json$/i;
  function discover(dir) {
    if (!fs.existsSync(abs(dir))) return [];
    return fs.readdirSync(abs(dir), {withFileTypes: true}).flatMap(e => {
      const p = dir + '/' + e.name;
      if (e.isSymbolicLink()) return [];
      if (e.isDirectory()) return excludedDirs.has(e.name) ? [] : discover(p);
      if (wantedFiles.test(e.name) && e.name.endsWith('.json') && fs.statSync(abs(p)).size <= 3_000_000) return [p];
      return [];
    });
  }
  const scoped = [...new Set([...files, ...roots.flatMap(discover)])].filter(p => fs.existsSync(abs(p))).sort();
  const findings = [], read = [], historicalReferences = [];
  function normOwner(value) {
    if (typeof value !== 'string') return null;
    return value.replaceAll('\\', '/').replace(/\.java$/i, '').replace(/\.class$/i, '');
  }
  function recordOwner(value, p, key) {
    const normalized = normOwner(value); if (!normalized) return;
    for (const owner of SELECTED) if (normalized === owner || normalized.endsWith('/' + owner)) {
      const entry = {path: p, key, value, owner}; findings.push(entry);
    }
  }
  function scanIdentityRows(value, p, context = '$') {
    if (!value || typeof value !== 'object') return;
    if (Array.isArray(value)) { value.forEach((v, i) => scanIdentityRows(v, p, context + '[' + i + ']')); return; }
    for (const [k, v] of Object.entries(value)) {
      if (['owner', 'source_owner', 'sourceOwner', 'source', 'source_unit', 'sourceUnit', 'unit', 'source_path', 'compiler_source', 'compilerSource'].includes(k)) recordOwner(v, p, context + '.' + k);
      if (['owners', 'source_units', 'sourceUnits', 'sourceClosures', 'closures', 'attemptedCompleteUnits', 'selected'].includes(k)) scanIdentityRows(v, p, context + '.' + k);
      else if (v && typeof v === 'object') scanIdentityRows(v, p, context + '.' + k);
    }
  }
  for (const p of scoped) {
    if (!fs.existsSync(abs(p))) continue;
    const raw = fs.readFileSync(abs(p), 'utf8'); read.push(pin(p));
    let parsed = null; try { parsed = JSON.parse(raw); } catch {}
    if (parsed) scanIdentityRows(parsed, p);
    if (parsed && /(strict|javap|inventory|class-index|coordinator-admission)/i.test(path.basename(p))) {
      for (const owner of SELECTED) if (raw.includes(owner + '.class')) historicalReferences.push({path: p, owner, qualification: 'class-entry inventory or unstructured diagnostic reference; not treated as a source-owner attempt'});
    }
  }
  // This second search is schema-specific evidence, not a raw package-name grep.
  // JSON type/use inventories and strict reports mention original class entries
  // without selecting their Java source owners.
  return {files: read, schema_aware_prior_candidate_records_scanned: read.length, selected_owner_findings: findings,
    separate_historical_class_references: historicalReferences, known_same_package_other_owner_attempt: {
    owner: 'com/lunarclient/apollo/player/v1/EmbeddedCheckoutSupport',
    evidence: 'decompiled/roundtrip-candidates/apollo-protobuf-v6/selection.json and evidence/source-dispositions.json',
    disposition: 'excluded from selected six; separate enum owner and complete two-class closure previously failed'
  }};
}

function main() {
  const existing = fs.readdirSync(__dirname).filter(name => name !== 'run.cjs');
  // A prior invocation of this task-owned runner stopped after a successful
  // compiler invocation and left only its own partial artifacts. Reuse them
  // read-only where possible and write the corrected retry under attempt-02.
  assert(existing.every(name => ['REPORT.md', 'accepted-classes.json', 'build', 'commands', 'dependencies', 'evidence', 'inventory.json', 'result.json', 'selection.json', 'sources'].includes(name)), 'unexpected pre-existing Task09 artifact');
  assert(pin(ORIGINAL).sha256 === ORIGINAL_SHA, 'original archive hash mismatch');
  assert(pin(CURRENT).sha256 === CURRENT_SHA, 'current verifier hash mismatch');
  assert(pin(HISTORICAL).sha256 === HISTORICAL_SHA, 'historical verifier hash mismatch');
  assert(pin(BASELINE).sha256 === BASELINE_SHA, 'admissions-021 baseline hash mismatch');

  const baseline = load(BASELINE); assert(baseline.current.union === 705 && baseline.current.ordinary + baseline.current.adapted === 705, 'baseline021705 is not internally consistent');
  const v8Path = 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
  const v8 = load(v8Path); assert(v8.classes.length === 502 && pin(v8Path).sha256 === V8_SHA && v8.frozen_baseline.sha256 === 'a794bc11fd0ff6d265941a34b35bc4bfa2ca194542752cff35e515000bd95c7f', 'cycle-index-v8 baseline mismatch');
  const admitted = new Set(v8.classes.map(x => x.entry)); assert(admitted.size === 502, 'duplicate v8 identities');
  const v9Path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json', v9 = load(v9Path);
  const v9LedgerChain = [];
  {
    let p = v9Path, expectedPrevious = null;
    for (;;) {
      const a = load(p), currentPin = pin(p);
      if (expectedPrevious) {
        assert(currentPin.sha256 === expectedPrevious.sha256, 'v9 previous ledger hash mismatch: ' + p);
      }
      v9LedgerChain.push({path: p, pin: currentPin, current: a.current, baseline: a.baseline || null});
      const prev = a.previous_admission_ledger;
      if (!prev) break;
      assert(typeof prev.path === 'string' && typeof prev.sha256 === 'string', 'incomplete v9 previous-ledger link: ' + p);
      assert(fs.existsSync(abs(prev.path)), 'missing v9 previous ledger: ' + prev.path);
      assert(pin(prev.path).sha256 === prev.sha256, 'v9 linked previous ledger hash mismatch: ' + prev.path);
      const previousLedger = load(prev.path);
      if (prev.ordinary !== undefined || prev.adapted !== undefined || prev.union !== undefined) {
        assert(prev.ordinary === previousLedger.current.ordinary && prev.adapted === previousLedger.current.adapted && prev.union === previousLedger.current.union,
          'v9 linked previous ledger counts mismatch: ' + prev.path);
      }
      expectedPrevious = {sha256: prev.sha256}; p = prev.path;
    }
    assert(v9LedgerChain[v9LedgerChain.length - 1].path === 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions.json', 'v9 chain did not reach admissions.json');
  }
  let v9Added = 0;
  for (const c of v9.contributions) { const m = load(c.path); const n = addRows(admitted, m, c.new_ordinary + c.new_adapted, c.path); v9Added += n; }
  assert(admitted.size === 598 && v9.current.union === 598, 'reconstructed pre-v10 baseline does not reconcile to 598');
  const ledgers = [], v10Added = [];
  let previousV10 = {path: v9Path, sha256: pin(v9Path).sha256, ordinary: v9.current.ordinary, adapted: v9.current.adapted, union: v9.current.union};
  for (let i = 1; i <= 21; i++) {
    const p = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(i).padStart(3, '0') + '.json';
    const a = load(p); let delta = 0;
    assert(a.previous?.path === previousV10.path && a.previous?.sha256 === previousV10.sha256 && a.previous?.ordinary === previousV10.ordinary && a.previous?.adapted === previousV10.adapted && a.previous?.union === previousV10.union,
      'admission chain link mismatch at ' + p);
    assert(a.previous.bytes === undefined || a.previous.bytes === pin(previousV10.path).bytes, 'admission previous-byte count mismatch at ' + p);
    for (const c of a.contribution ? [a.contribution] : []) {
      assert(c.new_union === c.new_ordinary + c.new_adapted, 'admission contribution count mismatch: ' + c.path);
      const m = load(c.path); const n = addRows(admitted, m, c.new_union, c.path); delta += n;
      if (c.sha256) assert(pin(c.path).sha256 === c.sha256, 'admission manifest hash mismatch: ' + c.path);
    }
    assert(admitted.size === a.current.union, 'ledger union mismatch after ' + p + ': ' + admitted.size + ' vs ' + a.current.union);
    const currentPin = pin(p);
    ledgers.push({path: p, pin: currentPin, previous: a.previous, current: a.current, contribution: a.contribution?.path || null});
    v10Added.push({ledger: p, new_entries: delta});
    previousV10 = {path: p, sha256: currentPin.sha256, ordinary: a.current.ordinary, adapted: a.current.adapted, union: a.current.union};
  }
  assert(admitted.size === 705 && ledgers[20].current.ordinary === 359 && ledgers[20].current.adapted === 346, 'exact 705 admission union mismatch');

  const reservation = load(V11_RESERVATIONS), reservationPin = pin(V11_RESERVATIONS);
  assert(reservation.schema === 'cycle-v11-owner-reservations-v1', 'unexpected reservation schema');
  const pendingEntries = new Set(reservation.unadmitted_v10_proposal_entries.map(x => x.entry));
  const reservedRoots = new Set(reservation.reserved_source_owner_roots);
  const prior = priorIdentityScan();
  const selectedEntries = SELECTED.map(o => o + '.class');
  const overlaps = {
    admitted: selectedEntries.filter(x => admitted.has(x)),
    pending: selectedEntries.filter(x => pendingEntries.has(x)),
    reserved_owner: SELECTED.filter(o => [...reservedRoots].some(r => o === r || o.startsWith(r + '$'))),
    earlier_attempted: prior.selected_owner_findings
  };
  assert(!overlaps.admitted.length && !overlaps.pending.length && !overlaps.reserved_owner.length && !overlaps.earlier_attempted.length, 'candidate owner identity exclusion gate failed: ' + JSON.stringify(overlaps));

  const zip = readZip(ORIGINAL); assert(zip.sha256 === ORIGINAL_SHA, 'original changed during preparation');
  const originalNames = [...zip.entries.keys()].filter(n => n.endsWith('.class')).sort(); assert(originalNames.length === 17432, 'original class entry count changed');
  const ownerSet = new Set(SELECTED), selectedMetadata = [], reverse = [];
  for (const entry of originalNames) {
    const info = classInfo(zip.read(entry));
    if (ownerSet.has(info.name)) selectedMetadata.push({entry, bytes: zip.entries.get(entry).size, sha256: sha(zip.read(entry)), ...info});
    if ((info.nestHost && ownerSet.has(info.nestHost)) || (info.enclosingClass && ownerSet.has(info.enclosingClass)) || info.innerClasses.some(r => ownerSet.has(r.outer)))
      reverse.push({entry, nestHost: info.nestHost, enclosingClass: info.enclosingClass, innerClasses: info.innerClasses.filter(r => ownerSet.has(r.outer))});
  }
  assert(selectedMetadata.length === SELECTED.length && reverse.length === 0, 'missing selected owner or reverse nested-owner metadata');
  const originalClosures = SELECTED.map(owner => {
    const closure = originalNames.filter(e => e === owner + '.class' || e.startsWith(owner + '$'));
    const m = selectedMetadata.find(r => r.name === owner);
    const ownInnerRelations = m?.innerClasses.filter(r => r.inner === owner || r.outer === owner || r.inner?.startsWith(owner + '$')) || [];
    assert(closure.length === 1 && m && !m.nestHost && !m.nestMembers.length && !m.enclosingClass && !ownInnerRelations.length, 'selected owner is not singleton: ' + owner);
    return {owner, entries: closure.map(entry => ({entry, bytes: zip.entries.get(entry).size, sha256: sha(zip.read(entry))})), count: closure.length};
  });
  const selectedSet = new Set(selectedEntries);

  const sourceUnits = [];
  const supplierRows = [];
  const allRawFiles = ['decompiled/render-complete/raw/com/lunarclient/apollo/player', 'decompiled/render-complete/raw/com/lunarclient/apollo/team'].flatMap(walk).filter(p => p.endsWith('.java'));
  const allSourceOwners = allRawFiles.map(p => {
    const owner = p.slice('decompiled/render-complete/raw/'.length, -'.java'.length), r = pin(p), readable = 'decompiled/render-complete/readable/' + owner + '.java';
    const readablePin = fs.existsSync(abs(readable)) ? pin(readable) : null;
    const closure = originalNames.filter(e => e === owner + '.class' || e.startsWith(owner + '$'));
    return {owner, raw_source: r, readable_source: readablePin, byte_identical_raw_readable: !!readablePin && r.sha256 === readablePin.sha256,
      original_closure: closure.map(entry => ({entry, bytes: zip.entries.get(entry)?.size ?? null, sha256: zip.entries.has(entry) ? sha(zip.read(entry)) : null})),
      in_selected_batch: ownerSet.has(owner)};
  });
  assert(SELECTED.every(owner => allRawFiles.includes('decompiled/render-complete/raw/' + owner + '.java')), 'selected source missing from bounded raw trees');
  for (const owner of SELECTED) {
    const rawPath = 'decompiled/render-complete/raw/' + owner + '.java', readablePath = 'decompiled/render-complete/readable/' + owner + '.java';
    const raw = pin(rawPath), readable = pin(readablePath); assert(raw.sha256 === readable.sha256, 'raw/readable inputs differ: ' + owner);
    const sourceOut = TASK + '/sources/' + owner + '.java'; write(sourceOut, fs.readFileSync(abs(rawPath)));
    const compilerInput = pin(sourceOut); assert(compilerInput.sha256 === raw.sha256, 'copied compiler input changed: ' + owner);
    const metadata = selectedMetadata.find(r => r.name === owner);
    sourceUnits.push({owner, raw_source: raw, readable_source: readable, compiler_input: compilerInput, expected_entries: originalClosures.find(x => x.owner === owner).entries,
      original_class_access: metadata.access, original_class_major: metadata.major, source_classification: 'ordinary-raw-source'});
  }

  // A byte-identical subset of actual original class members is the entire target classpath.
  // Selected owners and every selected owner-dollar closure are absent by exact entry exclusion.
  for (const entry of originalNames) {
    if (SELECTED.some(o => entry === o + '.class' || entry.startsWith(o + '$'))) continue;
    supplierRows.push({entry, bytes: zip.read(entry)});
  }
  const suppliers = writeZip(TASK + '/dependencies/original-classes-with-selected-owners-removed.jar', supplierRows);
  const supplierRowsIndex = supplierRows.map(r => ({entry: r.entry, bytes: r.bytes.length, sha256: sha(r.bytes), byte_identical_to_original: true}));
  json(TASK + '/evidence/dependency-provenance.json', {schema: 'genuine-original-dependency-slice-v1', supplier_archive: suppliers,
    origin_archive: pin(ORIGINAL), origin_archive_sha256: zip.sha256, content: 'Every supplier class is a byte-for-byte original-JAR class entry; selected owner closures are absent. No stubs, borrowed recovered outputs, or dependency classes are counted.',
    selected_entries_absent: selectedEntries.every(e => !supplierRows.some(r => r.entry === e)),
    supplier_class_entries: supplierRowsIndex.length, rows: supplierRowsIndex});
  const selectedOriginalZip = writeZip(TASK + '/evidence/original-selected-closures.zip', originalClosures.flatMap(x => x.entries.map(r => ({entry: r.entry, bytes: zip.read(r.entry)}))));
  json(TASK + '/evidence/original-metadata.json', {schema: 'static-original-owner-metadata-v1', original: pin(ORIGINAL), class_entries: originalNames.length,
    whole_jar_owner_relation_scan: {class_entries_parsed: originalNames.length, selected_owner_reverse_relations: reverse}, selected: selectedMetadata.map(({entry, bytes, sha256, ...info}) => ({entry, bytes, sha256, ...info})),
    complete_owner_closures: originalClosures, selected_original_closure_archive: selectedOriginalZip});
  write(TASK + '/evidence/original-class-entries.txt', Buffer.from(originalNames.join('\n') + '\n', 'utf8'));

  const previousEvidence = {
    protobuf_v6: pin('decompiled/roundtrip-candidates/apollo-protobuf-v6/RESULT.md'),
    api_v8: pin('decompiled/roundtrip-candidates/apollo-api-v8/RESULT.md'),
    api_v9: pin('decompiled/roundtrip-candidates/apollo-api-v9/RESULT.md'),
    task07: pin('decompiled/agent45-wave3/07-event-payload-batch/REPORT.md'),
    task13: pin('decompiled/agent45-wave3/13-world-render-batch/REPORT.md'),
    task17: pin('decompiled/agent45-wave3/17-chat-text-batch/REPORT.md'),
    task17_result: pin('decompiled/agent45-wave3/17-chat-text-batch/result.json')
  };
  json(TASK + '/evidence/owner-exclusion-gate.json', {schema: 'task09-owner-eligibility-gate-v1', baseline: {ledger: pin(BASELINE), counts: baseline.current,
    exact_reconstructed_union: admitted.size, cycle_index_v8_entries: v8.classes.length, v9_added_entries: v9Added, v10_ledger_rows: ledgers, v10_added_rows: v10Added},
    v11_proposal_reservations: {file: reservationPin, admitted_rows_at_generation: reservation.admitted_entries.length, unadmitted_proposal_entry_count: pendingEntries.size,
      selected_owner_root_count: reservedRoots.size, target_owner_root_hits: [...reservedRoots].filter(r => SELECTED.some(o => o === r || o.startsWith(r + '$')))},
    candidate_entries: selectedEntries, overlaps, exact_prior_scope_evidence: previousEvidence, source_owner_attempt_scan: prior,
    boundaries: ['apollo-api-v8/v9 and earlier Apollo API scans exclude protobuf v1; v6 protobuf attempts only the separate EmbeddedCheckoutSupport enum in player/v1.',
      'Wave3 event-payload scope is apollo/evnt/v1, not player/v1 or team/v1.', 'Wave3 world-render team dependency is apollo/module/team, not apollo/team/v1.']});

  json(TASK + '/selection.json', {schema: 'wave4-task09-player-team-selection-v1', generated_utc: new Date().toISOString(),
    scope: ['com/lunarclient/apollo/player', 'com/lunarclient/apollo/team'], hypothesis: 'Compile six unmodified existing CFR OrBuilder sources as a bounded batch; each has one complete original class owner, and candidate source must emit the exact singleton closure.',
    baseline: {path: BASELINE, counts: baseline.current, exact_union: admitted.size}, source_inventory: allSourceOwners, selected: sourceUnits,
    exclusions: {gate: pin(TASK + '/evidence/owner-exclusion-gate.json'), admitted_entries: selectedEntries.filter(e => admitted.has(e)), pending_entries: selectedEntries.filter(e => pendingEntries.has(e)), reserved_owner_roots: [], prior_attempted_selected_owners: []},
    original: pin(ORIGINAL), original_selected_closure_archive: selectedOriginalZip, genuine_dependency_archive: suppliers,
    compiler: {jdk: JDK, release: '8', flags: ['--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8'], sourcepath: 'task-owned empty directory'},
    current_verifier: {path: CURRENT, sha256: CURRENT_SHA}, historical_verifier: {path: HISTORICAL, sha256: HISTORICAL_SHA}, transformations: [], classifications: {ordinary: 'raw source javac only', adapted: 'none'}});

  const pins = new Map();
  for (const p of [ORIGINAL, CURRENT, HISTORICAL, BASELINE, V11_RESERVATIONS, v8Path, ...v9LedgerChain.map(x => x.path), v9Path,
    ...ledgers.map(x => x.path), ...v9.contributions.map(c => c.path), ...v9LedgerChain.flatMap(x => load(x.path).contributions?.map(c => c.path) || []),
    ...ledgers.map(x => load(x.path).contribution?.path).filter(Boolean), ...prior.files.map(x => x.path), rel(__filename)]) pins.set(p, pin(p));
  for (const p of [JDK + '/bin/java.exe', JDK + '/bin/javac.exe', JDK + '/bin/server/jvm.dll', JDK + '/release', JDK + '/lib/modules', JDK + '/lib/ct.sym']) pins.set(p, pin(p));
  for (const u of sourceUnits) { pins.set(u.raw_source.path, pin(u.raw_source.path)); pins.set(u.readable_source.path, pin(u.readable_source.path)); }
  json(TASK + '/evidence/protected-inputs-before.json', {schema: 'task09-precompiler-input-hashes-v1', qualification: 'Captured after initial read-only discovery, before compile/verifier execution; hashes protect the actual target compiler and strict-verifier inputs from this point onward.', files: [...pins.values()].sort((a,b) => a.path.localeCompare(b.path))});

  // Attempt 01 compiled successfully but a path-prefix bug in this harness
  // rejected the otherwise correct six emitted entry names. Preserve that
  // receipt and rerun into a fresh owned output directory.
  json(TASK + '/evidence/attempt-01-harness-failure.json', {schema: 'preserved-task-attempt-failure-v1', prior_compiler_receipt: pin(TASK + '/commands/003-javac-selected.json'),
    compiler_exit: 0, disposition: 'javac emitted the six expected classes; a harness path normalization error prepended package-tail fragments to the entry names. No strict verifier was run on the malformed scope. The original classes and receipt are retained; retry uses a fresh isolated output directory.'});
  if (!fs.existsSync(abs(TASK + '/commands/010-java-version-retry.json')))
    command('010-java-version-retry', JDK + '/bin/java.exe', ['-version'], 'selected JDK launcher version for corrected isolated retry');
  else assert(load(TASK + '/commands/010-java-version-retry.json').exit_code === 0, 'saved JDK version receipt is not successful');
  if (!fs.existsSync(abs(TASK + '/commands/011-javac-version-retry.json')))
    command('011-javac-version-retry', JDK + '/bin/javac.exe', ['-version'], 'selected compiler version for corrected isolated retry');
  else assert(load(TASK + '/commands/011-javac-version-retry.json').exit_code === 0, 'saved javac version receipt is not successful');
  const out = TASK + '/build/attempt-02/classes', emptySource = TASK + '/build/empty-sourcepath'; fs.mkdirSync(abs(out), {recursive: true}); fs.mkdirSync(abs(emptySource), {recursive: true});
  const javacArgs = ['-J-Xmx512m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-Xmaxerrs', '1000', '-sourcepath', abs(emptySource), '-classpath', abs(suppliers.path), '-d', abs(out), ...sourceUnits.map(u => abs(u.compiler_input.path))];
  const compile = fs.existsSync(abs(TASK + '/commands/012-javac-selected-retry.json'))
    ? load(TASK + '/commands/012-javac-selected-retry.json')
    : command('012-javac-selected-retry', JDK + '/bin/javac.exe', javacArgs, 'isolated raw selected-owner compilation retry after harness-only path correction, Java 8 target');
  assert(compile.exit_code === 0, 'javac failed; retained command evidence and stopping without strict recovery claim');
  const emittedFiles = walk(out).filter(p => p.endsWith('.class'));
  const emittedEntries = emittedFiles.map(p => p.slice(out.length + 1).replace(/\\/g, '/')).sort();
  assert(JSON.stringify(emittedEntries) === JSON.stringify(selectedEntries.slice().sort()), 'emitted class closure is not exactly the selected six: ' + JSON.stringify(emittedEntries));
  const emittedRows = emittedFiles.map(p => ({path: rel(p), entry: p.slice(out.length + 1).replace(/\\/g, '/'), ...pin(p)}));
  json(TASK + '/evidence/compiler-result.json', {schema: 'isolated-javac-result-v1', command: pin(TASK + '/commands/012-javac-selected-retry.json'), prior_successful_compile_attempt: pin(TASK + '/commands/003-javac-selected.json'), source_units: sourceUnits.map(x => x.compiler_input.path),
    source_hashes: sourceUnits.map(x => ({owner: x.owner, sha256: x.compiler_input.sha256})), expected_entries: selectedEntries.slice().sort(), emitted_entries: emittedEntries,
    emitted_count: emittedEntries.length, emitted_hashes: emittedRows, compile_exit: compile.exit_code, compiler_sha256: compile.executable_sha256,
    classfile_target: 'Java 8 / major 52', classpath_supplier_sha256: suppliers.sha256, classpath_entries: supplierRowsIndex.length, target_execution_or_loading: false});

  const rawReports = [];
  for (const [name, verifier] of [['013-current-strict-retry', CURRENT], ['014-historical-strict-retry', HISTORICAL]]) {
    const report = TASK + '/evidence/' + (verifier === CURRENT ? 'current-strict.json' : 'historical-strict.json');
    const receiptPath = TASK + '/commands/' + name + '.json';
    const r = fs.existsSync(abs(receiptPath)) ? load(receiptPath) : command(name, JDK + '/bin/java.exe', ['-Xmx768m', abs(verifier), '--original', abs(ORIGINAL), '--recompiled', abs(out), '--output', abs(report)],
      verifier === CURRENT ? 'unchanged current strict verifier source launcher' : 'unchanged historical strict verifier source launcher', [report]);
    const q = load(report);
    assert((r.exit_code === 0 || r.exit_code === 1) && q.selected === 6 && q.unresolved === 0 && q.original_missing === 0 && q.errors.length === 0 && q.matched + q.mismatched === 6,
      name + ' produced invalid strict scope: ' + JSON.stringify({exit:r.exit_code,selected:q.selected,matched:q.matched,mismatched:q.mismatched,unresolved:q.unresolved,original_missing:q.original_missing,errors:q.errors.length}));
    rawReports.push({name, report: pin(report), command: pin(receiptPath), exit_code: r.exit_code, result: q});
  }
  const strictSummary = r => ({selected:r.result.selected, matched:r.result.matched, mismatched:r.result.mismatched, unresolved:r.result.unresolved,
    original_missing:r.result.original_missing, errors:r.result.errors.length, selected_scope_matches:r.result.selected_scope_matches});
  assert(JSON.stringify(rawReports[0].result.results.map(x => [x.entry,x.status])) === JSON.stringify(rawReports[1].result.results.map(x => [x.entry,x.status])), 'current and historical verifier class outcomes differ');
  const matchedEntries = rawReports[0].result.results.filter(x => x.status === 'MATCH').map(x => x.entry).sort();
  assert(matchedEntries.length === 3 && rawReports[0].result.mismatched === 3, 'expected preserved partial 3/6 strict outcome changed');
  json(TASK + '/evidence/strict-result.json', {schema: 'dual-unchanged-strict-result-v1', policy: 'resolved-class-structure-v1', current: {path: CURRENT, sha256: CURRENT_SHA, report: rawReports[0].report, exit_code: rawReports[0].exit_code, ...strictSummary(rawReports[0])},
    historical: {path: HISTORICAL, sha256: HISTORICAL_SHA, report: rawReports[1].report, exit_code: rawReports[1].exit_code, ...strictSummary(rawReports[1])},
    agreed_class_results: rawReports[0].result.results.map(x => ({entry:x.entry,status:x.status,differences:x.differences,reason:x.reason})), target_execution_or_loading: false});

  // A separate classfile copy changes only one public-access bit. Both unchanged
  // verifiers must reject it as a direct structural mismatch (not as recovery).
  const controlDir = TASK + '/build/attempt-02/negative-control'; fs.mkdirSync(abs(controlDir), {recursive: true});
  for (const p of emittedFiles) write(controlDir + '/' + p.slice(out.length + 1).replace(/\\/g, '/'), fs.readFileSync(p));
  const controlOwner = SELECTED[2], controlEntry = controlOwner + '.class', controlPath = controlDir + '/' + controlEntry;
  const controlBytes = fs.readFileSync(abs(controlPath)), controlInfo = classInfo(controlBytes);
  assert(controlInfo.name === controlOwner && (controlInfo.access & 0x0001), 'negative control expected a public interface');
  controlBytes.writeUInt16BE(controlInfo.access & ~0x0001, controlInfo.accessOffset); write(controlPath, controlBytes);
  const negative = [];
  for (const [name, verifier] of [['015-current-negative-control', CURRENT], ['016-historical-negative-control', HISTORICAL]]) {
    const report = TASK + '/evidence/' + name + '.json';
    const receiptPath = TASK + '/commands/' + name + '.json';
    const r = fs.existsSync(abs(receiptPath)) ? load(receiptPath) : command(name, JDK + '/bin/java.exe', ['-Xmx768m', abs(verifier), '--original', abs(ORIGINAL), '--recompiled', abs(controlDir), '--output', abs(report)],
      'unchanged verifier direct structural-mismatch negative control', [report]);
    const q = load(report); assert(r.exit_code === 1 && q.selected === 6 && q.mismatched === 4 && q.unresolved === 0, name + ' did not preserve three source mismatches plus the control mismatch');
    negative.push({command: pin(receiptPath), report: pin(report), exit_code: r.exit_code, selected: q.selected, matched: q.matched, mismatched: q.mismatched, unresolved: q.unresolved, mutated_entry: controlEntry, mutation: 'clear ACC_PUBLIC in the control copy only'});
  }
  json(TASK + '/evidence/negative-controls.json', {schema: 'strict-verifier-direct-mismatch-controls-v1', evidence_only_not_selected_recovery: true, controls: negative});

  const after = [...pins.values()].map(old => { const now = pin(old.path); return {...now, unchanged: old.sha256 === now.sha256 && old.bytes === now.bytes, before_sha256: old.sha256, before_bytes: old.bytes}; });
  json(TASK + '/evidence/protected-inputs-after.json', {schema: 'task09-post-execution-input-hashes-v1', all_unchanged: after.every(x => x.unchanged), files: after});
  assert(after.every(x => x.unchanged), 'protected source/tool/original inputs changed during task');

  const accepted = sourceUnits.filter(u => matchedEntries.includes(u.owner + '.class')).map(u => {
    const i = SELECTED.indexOf(u.owner);
    return {entry: selectedEntries[i], owner: u.owner, pipeline: 'ordinary',
    original_class_sha256: originalClosures[i].entries[0].sha256, compiler_output_sha256: emittedRows.find(r => r.entry === selectedEntries[i]).sha256,
    source: {path: u.compiler_input.path, sha256: u.compiler_input.sha256}, original_owner_closure: originalClosures[i].entries.map(x => x.entry),
    emitted_owner_closure: [selectedEntries[i]], classification: 'ordinary raw-source compilation', complete_source_unit: true,
    strict: {current: 'MATCH', historical: 'MATCH'}};
  });
  json(TASK + '/accepted-classes.json', {schema: 'task09-complete-source-owner-proposal-v1', status: 'PENDING_COORDINATOR_REVIEW', original_jar_sha256: ORIGINAL_SHA,
    current_verifier_sha256: CURRENT_SHA, historical_verifier_sha256: HISTORICAL_SHA, new_ordinary: accepted.length, new_adapted: 0, new_union: accepted.length,
    complete_source_units: accepted.length, classes: accepted, preserved_exclusions: rawReports[0].result.results.filter(x => x.status !== 'MATCH').map(x => ({entry:x.entry,status:x.status,reason:x.reason,differences:x.differences})), coordinator_admission_performed: false});
  const result = {schema: 'agent30-wave4-task09-player-team-result-v1', status: 'PARTIAL_STRUCTURAL_MATCHES_WITH_PRESERVED_MISMATCHES_PENDING_COORDINATOR_REVIEW', task: '09-player-team',
    scope: ['com/lunarclient/apollo/player', 'com/lunarclient/apollo/team'], baseline: {path: BASELINE, ordinary: 359, adapted: 346, union: 705},
    additions: {ordinary: accepted.length, adapted: 0, distinct_classes: accepted.length, complete_source_units: accepted.length, complete_original_owner_closures: accepted.length, partial_source_units: 0, dependencies_counted: 0},
    attempted: {sources: sourceUnits.length, classes: selectedEntries.length, current_matches: rawReports[0].result.matched, current_mismatches: rawReports[0].result.mismatched,
      historical_matches: rawReports[1].result.matched, historical_mismatches: rawReports[1].result.mismatched, exclusions: rawReports[0].result.results.filter(x => x.status !== 'MATCH').map(x => ({entry:x.entry,status:x.status,reason:x.reason,differences:x.differences}))},
    selected_entries: selectedEntries, compiler: {release: '8', executable: JDK + '/bin/javac.exe', executable_sha256: compile.executable_sha256, command: pin(TASK + '/commands/012-javac-selected-retry.json'), exit: compile.exit_code},
    strict: {current: {sha256: CURRENT_SHA, ...strictSummary(rawReports[0]), exit: rawReports[0].exit_code}, historical: {sha256: HISTORICAL_SHA, ...strictSummary(rawReports[1]), exit: rawReports[1].exit_code}},
    negative_controls: {both_unchanged_verifiers_rejected_direct_structural_mismatch: negative.length === 2, count: negative.length}, target_execution_or_loading: false,
    coordinator_admission_performed: false, whole_client_readiness: 'UNKNOWN'};
  json(TASK + '/result.json', result);

  const report = [
    '# Wave4 Task09 — player/team owner recovery', '',
    `**Qualified locally:** ${accepted.length} complete ordinary source owners; ${sourceUnits.length - accepted.length} strict mismatches preserved. Adapted additions: 0. Coordinator admission was not performed.`, '',
    '| Gate | Result |', '|---|---|',
    '| Baseline | admissions-021: 359 ordinary + 346 adapted = 705 distinct identities |',
    '| Candidate exclusion | Exact 705-entry chain reconstructed; no selected admitted, current pending-proposal, owner-root reservation, or earlier selected-source-owner overlap |',
    '| Original owner closures | 6/6 singleton closures; no nested, anonymous, enclosing, or nest-member output |',
    '| Source | Existing CFR raw source copied byte-for-byte; raw/readable source hashes agree for all six |',
    '| JDK 17 javac | `--release 8 -proc:none -implicit:none -g:none -encoding UTF-8`; exit 0; exactly 6 emitted classes |',
    `| Current strict verifier | ${rawReports[0].result.selected} selected, ${rawReports[0].result.matched} MATCH, ${rawReports[0].result.mismatched} MISMATCH, ${rawReports[0].result.unresolved} UNRESOLVED; exit ${rawReports[0].exit_code} |`,
    `| Historical strict verifier | ${rawReports[1].result.selected} selected, ${rawReports[1].result.matched} MATCH, ${rawReports[1].result.mismatched} MISMATCH, ${rawReports[1].result.unresolved} UNRESOLVED; exit ${rawReports[1].exit_code} |`,
    '| Negative controls | Both unchanged verifiers reject a public-access-bit mutation on a passing class; original mismatches remain |', '',
    '## Selected owner closures and strict dispositions', '', ...originalClosures.map((c, i) => { const sr = rawReports[0].result.results.find(x => x.entry === SELECTED[i] + '.class'); return `- \`${c.owner}\`: ${c.entries.map(x => `\`${x.entry}\` (original ${x.sha256}; emitted ${emittedRows.find(r => r.entry === x.entry).sha256})`).join(', ')}; source SHA-256 \`${sourceUnits[i].compiler_input.sha256}\`; ${sr.status}${sr.differences.length ? ` — ${sr.differences.map(d => d.fact).join('; ')}` : ''}.`; }), '',
    '## Genuine dependencies and reproducibility', '',
    `- The compiler classpath is a task-owned archive sliced byte-for-byte from the original JAR (supplier archive SHA-256 \`${suppliers.sha256}\`; origin archive SHA-256 \`${zip.sha256}\`), with all six selected owner closures removed. ${supplierRowsIndex.length} supplier class entries are individually hash-indexed; suppliers are not counted as recovered classes.`,
    '- Exact arguments, executable hashes, numeric exits, stdout/stderr, and strict output paths are in `commands/`; full machine reports and class inventories are in `evidence/`.',
    '- Original and emitted selected closures are retained separately. Source, dependency, original-member, emitted-class, verifier-report and complete tree hashes are preserved.',
    '- `evidence/negative-controls.json` records the deliberate mutation in an isolated copy; it is not part of the selected output or recovery count.', '',
    '## Scope and exclusions', '',
    '- The API v8/v9 screens place protobuf v1 outside their API recovery boundary. The previous protobuf v6 attempt selected only the distinct `EmbeddedCheckoutSupport` enum owner in player/v1; that failed two-class closure was excluded and not retried. The event payload batch uses `apollo/evnt/v1`, and the world-render batch team dependency uses `apollo/module/team`; neither is this exact player/team v1 contract scope.',
    '- The exact source-owner gate, append-only admission reconstruction, pending v10 proposal set, reserved owner roots, previous-scope scan, and complete bounded package source inventory are in `evidence/owner-exclusion-gate.json`, `evidence/original-metadata.json`, and `selection.json`.',
    '- Earlier read-only exploration preceded the protected-input snapshot. The before/after pins therefore qualify unchanged bytes from the recorded precompile snapshot onward; no retrospective pre-read guarantee is claimed.', '',
    '## Limitations', '',
    '- The unchanged strict policy establishes structural MATCH only. It does not prove source-text identity, byte-identical original output, full JVM verification, runtime/linkage behavior, standalone external dependency closure, activation, or whole-client readiness.',
    '- No target/client/native code was loaded or executed. No shared sources, tools, verifiers, admissions, sealed evidence, other worker directories, or original files were modified. No install, network, Git mutation, or delegation occurred.',
    `- ${accepted.length} ordinary proposals remain pending independent coordinator review; the other ${sourceUnits.length - accepted.length} candidate classes are excluded for their preserved structural mismatches. Whole-client readiness remains UNKNOWN.`, ''
  ].join('\n');
  write(TASK + '/REPORT.md', Buffer.from(report, 'utf8'));

  // Terminal inventory includes every durable task-owned file except itself.
  const files = walk(TASK).filter(p => p !== TASK + '/inventory.json').map(p => ({path: rel(p), bytes: fs.statSync(abs(p)).size, sha256: sha(fs.readFileSync(abs(p)))}));
  json(TASK + '/inventory.json', {schema: 'wave4-task-owned-inventory-v1', owned_paths: [TASK], fileCount: files.length,
    totalBytes: files.reduce((n, r) => n + r.bytes, 0), files});
  const check = load(TASK + '/inventory.json'); assert(check.files.length === files.length && check.files.every(r => pin(r.path).sha256 === r.sha256 && pin(r.path).bytes === r.bytes), 'terminal inventory readback failed');
  console.log(JSON.stringify({status: result.status, ordinary: accepted.length, adapted: 0, current: rawReports[0].result.matched + '/' + rawReports[0].result.selected + ' MATCH', historical: rawReports[1].result.matched + '/' + rawReports[1].result.selected + ' MATCH', files: files.length + 1, inventory_sha256: pin(TASK + '/inventory.json').sha256}));
}

try { main(); }
catch (e) {
  console.error(e && e.stack || String(e));
  process.exitCode = 1;
}
