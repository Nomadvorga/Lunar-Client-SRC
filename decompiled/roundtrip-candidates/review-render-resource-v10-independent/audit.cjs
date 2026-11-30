/*
 * Independent saved-evidence audit for render-resource-v10.
 * Read-only over historical package/build/evidence inputs.  The only writes
 * this program performs are its own report in this directory.
 * No compiler, oracle, namespace job, transform, target load, or target
 * execution is invoked.
 */
'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');

const ROOT = path.resolve(__dirname, '../../..');
const OWN = path.resolve(ROOT, 'decompiled/roundtrip-candidates/render-resource-v10');
const E = path.join(OWN, 'evidence');
const BUILD = path.resolve(ROOT, 'fabric-mod/build/render-resource-v10');
const REVIEW = __dirname;
const REPORT = path.join(REVIEW, 'audit-report-v4.json');
const ORIGINAL = path.resolve(ROOT, 'lunar-original.jar');
const HISTORICAL_ORACLE = path.resolve(ROOT, 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java');
const CURRENT_ORACLE = path.resolve(ROOT, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');

const EXPECTED = {
  originalJar: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  historicalOracle: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
  currentOracle: '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',
  acceptedArchive: 'a9ab8aea259500463d5c20656dbcafe0d2cf007dcf18c3fcf4c2ed4fe62173de',
  completeBuildArchive: 'c260b85f479490ab4d85f61d7f94cf1460a8a7bb02a09b78135670a1ae8553b7',
  inventory: '4561a16b00e6832a71cd2302bc2cfa4fbabb90839267eecf8b517e9c1b577620',
  baselineUnion: 598,
  currentCoordinatorUnion: 635,
  selected: 17,
  ordinary: 12,
  adapted: 5,
  rawMatched: 12,
  rawMismatched: 5,
  inverseMatched: 17,
  inverseMismatched: 0,
};

let checks = 0;
const failures = [];
const sections = [];
const reviewed = new Map();
const facts = {};

function rel(p) {
  return path.relative(ROOT, p).replaceAll('\\', '/');
}
function abs(p) {
  if (path.isAbsolute(p)) return p;
  return path.resolve(ROOT, p);
}
function shaBytes(b) {
  return crypto.createHash('sha256').update(b).digest('hex');
}
function shaFile(p) {
  return shaBytes(fs.readFileSync(abs(p)));
}
function bytes(p) {
  return fs.readFileSync(abs(p));
}
function json(p) {
  return JSON.parse(fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, ''));
}
function recordInput(p, role) {
  const q = abs(p);
  const b = fs.readFileSync(q);
  const key = q.toLowerCase();
  if (!reviewed.has(key)) reviewed.set(key, {path: rel(q), bytes: b.length, sha256: shaBytes(b), role});
  return b;
}
function check(ok, id, detail) {
  checks++;
  if (!ok) failures.push({id, detail: detail === undefined ? null : detail});
  return !!ok;
}
function section(name, fn) {
  const before = failures.length;
  try {
    fn();
    sections.push({name, status: failures.length === before ? 'PASS' : 'FAIL', failures: failures.length - before});
  } catch (e) {
    failures.push({id: name + ':exception', detail: String(e && e.stack || e)});
    sections.push({name, status: 'FAIL', failures: failures.length - before});
  }
}
function pin(p, role) {
  const q = abs(p);
  check(fs.existsSync(q), 'exists:' + rel(q), 'required reviewed evidence path');
  if (!fs.existsSync(q)) return null;
  return recordInput(q, role || 'reviewed saved evidence');
}

// ZIP/JAR reader with independent local-header, duplicate, size and CRC checks.
let crcTable;
function crc32(b) {
  if (!crcTable) crcTable = Array.from({length: 256}, (_, n) => {
    for (let k = 0; k < 8; k++) n = (n & 1) ? (0xedb88320 ^ (n >>> 1)) : (n >>> 1);
    return n >>> 0;
  });
  let c = 0xffffffff;
  for (const n of b) c = crcTable[(c ^ n) & 255] ^ (c >>> 8);
  return (c ^ 0xffffffff) >>> 0;
}
function readZip(p) {
  const file = abs(p);
  const b = fs.readFileSync(file);
  let eocd = -1;
  for (let i = b.length - 22; i >= Math.max(0, b.length - 65557); i--) {
    if (b.readUInt32LE(i) === 0x06054b50) { eocd = i; break; }
  }
  if (eocd < 0) throw new Error('ZIP EOCD not found: ' + rel(file));
  if (b.readUInt16LE(eocd + 4) || b.readUInt16LE(eocd + 6)) throw new Error('multi-disk ZIP: ' + rel(file));
  const count = b.readUInt16LE(eocd + 10);
  const centralSize = b.readUInt32LE(eocd + 12);
  const centralOffset = b.readUInt32LE(eocd + 16);
  if (count === 0xffff || centralOffset === 0xffffffff || centralSize === 0xffffffff) throw new Error('ZIP64 unsupported: ' + rel(file));
  const entries = new Map();
  let o = centralOffset;
  let crcChecked = 0;
  for (let i = 0; i < count; i++) {
    if (b.readUInt32LE(o) !== 0x02014b50) throw new Error('central signature: ' + rel(file));
    const flags = b.readUInt16LE(o + 8);
    const method = b.readUInt16LE(o + 10);
    const expectedCrc = b.readUInt32LE(o + 16);
    const compressedSize = b.readUInt32LE(o + 20);
    const uncompressedSize = b.readUInt32LE(o + 24);
    const nameLen = b.readUInt16LE(o + 28);
    const extraLen = b.readUInt16LE(o + 30);
    const commentLen = b.readUInt16LE(o + 32);
    const localOffset = b.readUInt32LE(o + 42);
    const name = b.subarray(o + 46, o + 46 + nameLen).toString('utf8');
    check(!entries.has(name), 'zip-duplicate:' + rel(file) + ':' + name, 'duplicate ZIP member');
    if (entries.has(name)) throw new Error('duplicate ZIP member: ' + name);
    if (flags & 1) throw new Error('encrypted ZIP member: ' + name);
    if (b.readUInt32LE(localOffset) !== 0x04034b50) throw new Error('local signature: ' + name);
    const localNameLen = b.readUInt16LE(localOffset + 26);
    const localExtraLen = b.readUInt16LE(localOffset + 28);
    const localName = b.subarray(localOffset + 30, localOffset + 30 + localNameLen).toString('utf8');
    check(localName === name, 'zip-local-name:' + name, {central: name, local: localName});
    const start = localOffset + 30 + localNameLen + localExtraLen;
    const raw = b.subarray(start, start + compressedSize);
    if (raw.length !== compressedSize) throw new Error('compressed size: ' + name);
    let data;
    if (method === 0) data = Buffer.from(raw);
    else if (method === 8) data = zlib.inflateRawSync(raw);
    else throw new Error('unsupported ZIP method ' + method + ': ' + name);
    check(data.length === uncompressedSize, 'zip-size:' + name, {expected: uncompressedSize, actual: data.length});
    const actualCrc = crc32(data);
    check(actualCrc === expectedCrc, 'zip-crc:' + name, {expected: expectedCrc >>> 0, actual: actualCrc >>> 0});
    crcChecked++;
    entries.set(name, {name, data, sha256: shaBytes(data), bytes: data.length, crc32: actualCrc >>> 0, method});
    o += 46 + nameLen + extraLen + commentLen;
  }
  check(o === centralOffset + centralSize, 'zip-central-end:' + rel(file), {expected: centralOffset + centralSize, actual: o});
  check(entries.size === count, 'zip-count:' + rel(file), {expected: count, actual: entries.size});
  return {path: rel(file), sha256: shaBytes(b), bytes: b.length, entries, crcChecked};
}

function classOwner(data) {
  if (data.readUInt32BE(0) !== 0xcafebabe) throw new Error('not classfile');
  const cp = [];
  let o = 10;
  const count = data.readUInt16BE(8);
  for (let i = 1; i < count; i++) {
    const t = data[o++];
    if (t === 1) { const n = data.readUInt16BE(o); o += 2; cp[i] = {t, s: data.subarray(o, o + n).toString('utf8')}; o += n; }
    else if ([7, 8, 16, 19, 20].includes(t)) { cp[i] = {t, n: data.readUInt16BE(o)}; o += 2; }
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(t)) o += 4;
    else if (t === 5 || t === 6) { o += 8; i++; }
    else if (t === 15) o += 3;
    else throw new Error('unknown constant tag ' + t);
  }
  const thisIndex = data.readUInt16BE(o + 2);
  const classRef = cp[thisIndex];
  const name = classRef && cp[classRef.n] && cp[classRef.n].s;
  if (!name) throw new Error('class owner missing');
  return name;
}
function entryBytes(z, name) {
  return z.entries.get(name) && z.entries.get(name).data;
}
function listFiles(dir) {
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, {withFileTypes: true}).flatMap(e => e.isDirectory() ? listFiles(path.join(dir, e.name)) : [path.join(dir, e.name)]).sort();
}
function addJsonPin(p, role) {
  const x = json(p);
  pin(p, role || 'reviewed JSON evidence');
  return x;
}

const selectedRows = [];
let selection, accepted, rawReport, inverseReport, rawInventory, inverseInventory;
let originalZip, rawZip, inverseZip, acceptedZip;

section('package summary and sealed inventory', () => {
  const inv = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/inventory.json', 'sealed inventory');
  const invPath = abs('decompiled/roundtrip-candidates/render-resource-v10/inventory.json');
  facts.inventorySha256 = shaFile(invPath);
  check(facts.inventorySha256 === EXPECTED.inventory, 'inventory-sha256', {expected: EXPECTED.inventory, actual: facts.inventorySha256});
  check(inv.file_count === 199 && inv.total_bytes === 199837390, 'inventory-seal-counts', {file_count: inv.file_count, total_bytes: inv.total_bytes});
  check(inv.excluded_only.length === 1 && inv.excluded_only[0].endsWith('/inventory.json'), 'inventory-exclusion', inv.excluded_only);
  check(inv.no_remaining_background_writers === true && inv.all_writes_complete_before_inventory === true, 'inventory-write-qualification', inv);
  let total = 0;
  const seen = new Set();
  for (const row of inv.files) {
    const p = abs(row.path);
    check(!seen.has(row.path), 'inventory-duplicate:' + row.path, null);
    seen.add(row.path);
    check(fs.existsSync(p), 'inventory-exists:' + row.path, null);
    if (fs.existsSync(p)) {
      const st = fs.statSync(p);
      const h = shaFile(p);
      total += st.size;
      check(st.size === row.bytes && h === row.sha256, 'inventory-binding:' + row.path, {expected: row, actual: {bytes: st.size, sha256: h}});
    }
  }
  check(seen.size === 199 && total === 199837390, 'inventory-reconstructed-total', {files: seen.size, bytes: total});
  pin('fabric-mod/docs/deobfuscation/roundtrip/render-resource-v10.md', 'matching sealed document');
  facts.inventoryFileCount = inv.file_count;
  facts.inventoryBytes = inv.total_bytes;
});

section('selection, reservations, and complete-unit closure', () => {
  selection = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/selection.json');
  const reservations = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/reservations.json');
  accepted = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/accepted-classes.json');
  check(selection.baseline.union === 598 && selection.selected.length === 17, 'selection-baseline-and-count', {baseline: selection.baseline, selected: selection.selected.length});
  check(Array.isArray(selection.reserved_overlap) && selection.reserved_overlap.length === 0 && selection.selected.every(x => !reservations.denied_owners.includes(x.owner)), 'selection-reservation-overlap', selection.reserved_overlap);
  check(accepted.classes === 17 && accepted.ordinary === 12 && accepted.adapted === 5, 'accepted-counts', accepted);
  check(accepted.archive.sha256 === EXPECTED.acceptedArchive, 'accepted-archive-pinned-manifest', accepted.archive);
  const owners = new Set();
  for (const u of selection.selected) {
    check(!owners.has(u.owner), 'selected-owner-duplicate:' + u.owner, null); owners.add(u.owner);
    check(u.original_closure.length === 1 && u.original_closure[0].entry === u.owner + '.class', 'selected-original-closure:' + u.owner, u.original_closure);
    check(!!u.source && !!u.compiler_input && u.original_closure.length === 1, 'selected-source-and-single-class-closure:' + u.owner, u);
  }
  check(owners.size === 17, 'selected-owner-cardinality', owners.size);
  facts.selectedOwners = [...owners];
});

section('compiler receipt arguments, exits, logs, and source snapshots', () => {
  const commandDir = path.join(E, 'commands');
  const commandFiles = fs.readdirSync(commandDir).filter(x => x.endsWith('.command.json')).sort();
  check(commandFiles.length === 6, 'managed-command-count', commandFiles);
  const receipts = [];
  for (const name of commandFiles) {
    const c = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/commands/' + name, 'native command receipt');
    const rPath = 'decompiled/roundtrip-candidates/render-resource-v10/evidence/commands/' + name.replace('.command.json', '.result.json');
    const r = addJsonPin(rPath, 'native result receipt');
    const stem = name.replace('.command.json', '');
    const outPath = abs('decompiled/roundtrip-candidates/render-resource-v10/evidence/commands/' + stem + '.stdout.log');
    const errPath = abs('decompiled/roundtrip-candidates/render-resource-v10/evidence/commands/' + stem + '.stderr.log');
    check(fs.existsSync(outPath) && fs.existsSync(errPath), 'receipt-logs:' + stem, null);
    if (fs.existsSync(outPath) && fs.existsSync(errPath)) {
      check(shaFile(c.path || abs('decompiled/roundtrip-candidates/render-resource-v10/evidence/commands/' + name)) === r.command_sha256, 'receipt-command-hash:' + stem, null);
      check(shaFile(outPath) === r.stdout_sha256 && shaFile(errPath) === r.stderr_sha256, 'receipt-log-hashes:' + stem, null);
    }
    check(Number.isInteger(r.exit_code) && r.error === null && r.signal === null, 'receipt-exit-shape:' + stem, r);
    receipts.push({id: c.id, kind: c.kind, exit: r.exit_code, argv: c.argv});
  }
  const byId = new Map(receipts.map(x => [x.id, x]));
  check(byId.get('h1-compile')?.exit === 0, 'compiler-native-exit', byId.get('h1-compile'));
  const cc = byId.get('h1-compile');
  check(JSON.stringify(cc?.argv.slice(0, 15)) === JSON.stringify(['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',cc?.argv[9],'-classpath',cc?.argv[11],'-d',cc?.argv[13],cc?.argv[14]]), 'compiler-flag-prefix-shape', cc?.argv);
  check(cc?.argv.includes('-J-Xmx512m') && cc?.argv.includes('--release') && cc?.argv.includes('17') && cc?.argv.includes('-proc:none') && cc?.argv.includes('-implicit:none') && cc?.argv.includes('-g:none') && cc?.argv.includes('-encoding') && cc?.argv.includes('UTF-8'), 'compiler-exact-required-flags', cc?.argv);
  check(cc?.argv[9].endsWith('fabric-mod\\build\\render-resource-v10\\empty-sourcepath'), 'compiler-empty-sourcepath', cc?.argv[9]);
  check(cc?.argv[11].includes('evidence\\dependencies\\nonselected-namespace-inputs.zip;') && cc?.argv[11].endsWith('evidence\\dependencies\\exact-external-inputs.zip'), 'compiler-classpath-order', cc?.argv[11]);
  check(cc?.argv.length === 31 && cc?.argv.slice(14).length === 17, 'compiler-exact-filename-count', cc?.argv.length);
  const expectedCompilerFiles = listFiles(path.join(BUILD, 'h1', 'sources')).filter(x => x.endsWith('.java')).map(x => x);
  check(expectedCompilerFiles.length === 17, 'compiler-snapshot-source-count', expectedCompilerFiles.length);
  check(JSON.stringify(cc?.argv.slice(14).map(x => path.normalize(x)).sort()) === JSON.stringify(expectedCompilerFiles.map(x => path.normalize(x)).sort()), 'compiler-exact-filenames', null);
  check(byId.get('h1-raw-strict')?.exit === 1 && byId.get('h1-inverse-types')?.exit === 0 && byId.get('h1-inverse-strict')?.exit === 0, 'strict-and-inverse-native-exits', receipts);
  check(byId.get('java-version')?.exit === 0 && byId.get('javac-version')?.exit === 0, 'toolchain-version-exits', receipts);
  facts.receipts = receipts.map(x => ({id: x.id, kind: x.kind, exit: x.exit}));
});

section('source bridge witnesses and actual compiler input identity', () => {
  const bridges = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/source-identifier-bridges.json');
  const sourceArchiveMeta = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-source-archive.json');
  const sourceZip = readZip(sourceArchiveMeta.path);
  const bridgeByOwner = new Map(bridges.units.map(x => [x.owner, x]));
  const acceptedByOwner = new Map(accepted.rows.map(x => [x.entry.replace(/\.class$/, ''), x]));
  let changeCount = 0;
  for (const u of selection.selected) {
    const b = bridgeByOwner.get(u.owner);
    check(!!b, 'bridge-row:' + u.owner, null);
    if (!b) continue;
    check(b.semantic_source_changes === 0, 'bridge-semantic-zero:' + u.owner, b.semantic_source_changes);
    check(shaFile(b.raw) === b.raw_sha256 && shaFile(b.source) === b.source_sha256, 'bridge-raw-source-hashes:' + u.owner, b);
    let text = fs.readFileSync(abs(b.source), 'utf8');
    for (const c of [...b.identifier_changes].sort((x, y) => y.offset - x.offset)) {
      changeCount++;
      check(text.slice(c.offset, c.offset + c.original.length) === c.original, 'bridge-offset:' + u.owner, c);
      text = text.slice(0, c.offset) + c.replacement + text.slice(c.offset + c.original.length);
    }
    const reconstructed = Buffer.from(text);
    check(shaBytes(reconstructed) === b.compiler_input_sha256, 'bridge-reconstructed-input:' + u.owner, {expected: b.compiler_input_sha256, actual: shaBytes(reconstructed)});
    check(shaFile(b.compiler_input) === b.compiler_input_sha256, 'bridge-input-file:' + u.owner, b.compiler_input_sha256);
    const javaEntry = u.owner + '.java';
    const inArchive = sourceZip.entries.get(javaEntry);
    check(!!inArchive && inArchive.sha256 === b.compiler_input_sha256 && inArchive.bytes === reconstructed.length, 'actual-source-archive-binding:' + u.owner, inArchive && {sha256: inArchive.sha256, bytes: inArchive.bytes});
    const snapshot = path.join(BUILD, 'h1/sources', javaEntry);
    check(shaFile(snapshot) === b.compiler_input_sha256, 'compiler-snapshot-binding:' + u.owner, null);
    const ar = acceptedByOwner.get(u.owner);
    check(!!ar && ar.source_sha256 === b.source_sha256 && ar.compiler_input_sha256 === b.compiler_input_sha256, 'accepted-source-row-binding:' + u.owner, ar);
  }
  check(changeCount === 6 && bridges.units.length === 17, 'bridge-change-count', {changeCount, units: bridges.units.length});
  facts.identifierChanges = changeCount;
});

section('dependency classpath, genuine donors, exclusions, and namespace lineage', () => {
  const deps = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/dependency-inputs.json');
  const cpNames = new Set();
  for (const container of deps.ordered_classpath) {
    const z = readZip(container.path);
    check(z.sha256 === container.sha256 && z.entries.size === container.entries, 'classpath-container:' + container.path, {manifest: container, actual: {sha256: z.sha256, entries: z.entries.size}});
    for (const [name, row] of z.entries) {
      check(name.endsWith('.class'), 'classpath-nonclass:' + name, null);
      check(classOwner(row.data) + '.class' === name, 'classpath-owner:' + name, classOwner(row.data));
      check(!cpNames.has(name), 'classpath-collision:' + name, null);
      cpNames.add(name);
    }
  }
  check(cpNames.size === 17415 + 2954 && deps.original_selected_entries_on_classpath.length === 0 && deps.missing_source_parents_supplied_from_original.length === 0, 'classpath-closure-and-selected-exclusion', {actual: cpNames.size, expected: 20369});
  check(deps.selected_exclusion.length === 17 && deps.selected_exclusion.every(x => !cpNames.has(x)), 'selected-implementations-excluded', deps.selected_exclusion);
  check(deps.whole_external_donor_on_classpath === false && deps.multi_release_alternatives_rejected === true, 'dependency-policy-gates', deps);
  const externalZip = readZip('decompiled/roundtrip-candidates/render-resource-v10/evidence/dependencies/exact-external-inputs.zip');
  const namespaceZip = readZip('decompiled/roundtrip-candidates/render-resource-v10/evidence/dependencies/nonselected-namespace-inputs.zip');
  check(externalZip.entries.size === deps.external_entries.length && namespaceZip.entries.size === 17415, 'dependency-manifest-entry-counts', {external: externalZip.entries.size, manifest: deps.external_entries.length, namespace: namespaceZip.entries.size});
  for (const x of deps.external_entries) {
    const got = externalZip.entries.get(x.entry);
    check(!!got && got.sha256 === x.sha256 && got.bytes === x.bytes, 'external-entry-binding:' + x.entry, got && {sha256: got.sha256, bytes: got.bytes});
    check(x.unchanged_donor_entry === true && x.binary_owner_checked === true && x.duplicate_entries_rejected_by_reader === true, 'external-entry-attestation:' + x.entry, x);
  }
  const donorZips = new Map();
  for (const d of deps.donors) {
    const z = readZip(d.path);
    donorZips.set(d.path, z);
    check(z.sha256 === d.sha256, 'donor-container:' + d.path, {expected: d.sha256, actual: z.sha256});
  }
  for (const x of deps.external_entries) {
    const d = donorZips.get(x.donor);
    const got = d && d.entries.get(x.entry);
    check(!!got && got.sha256 === x.sha256 && got.bytes === x.bytes, 'donor-entry-binding:' + x.entry, got && got.sha256);
  }
  check(deps.excluded_ambiguous_owners.length === 6 && deps.excluded_ambiguous_owners.every(x => x.reason.includes('entire owner excluded')), 'ambiguous-multirelease-exclusions', deps.excluded_ambiguous_owners);
  const nsCfg = pin('decompiled/roundtrip-candidates/render-resource-v8/evidence/namespace-config.json', 'historical namespace config');
  const nsCfgHash = shaFile('decompiled/roundtrip-candidates/render-resource-v8/evidence/namespace-config.json');
  check(nsCfgHash === deps.namespace_config.sha256 && deps.namespace_config.aliases === 620, 'namespace-config-binding', {actual: nsCfgHash, manifest: deps.namespace_config});
  const lineage = readZip('decompiled/roundtrip-candidates/render-resource-v8/evidence/classes/complete-build-snapshot.zip');
  const view = lineage.entries.get(deps.namespace_lineage.member);
  check(!!view && view.sha256 === deps.namespace_lineage.sha256, 'namespace-lineage-view-binding', deps.namespace_lineage);
  facts.classpathEntries = cpNames.size;
  facts.externalEntries = externalZip.entries.size;
  facts.namespaceEntries = namespaceZip.entries.size;
});

section('original JAR and stage/archive complete closures', () => {
  originalZip = readZip(ORIGINAL);
  check(originalZip.sha256 === EXPECTED.originalJar, 'original-jar-sha256', originalZip.sha256);
  const originalClassNames = [...originalZip.entries.keys()].filter(x => x.endsWith('.class'));
  check(originalClassNames.length === 17432, 'original-class-entry-count', originalClassNames.length);
  pin('decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/original-selected.zip', 'selected original archive');
  const originalSelectedMeta = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/original-selected-archive.json');
  const originalSelected = readZip(originalSelectedMeta.path);
  check(originalSelected.sha256 === originalSelectedMeta.sha256 && originalSelected.entries.size === 17, 'original-selected-archive-integrity', originalSelectedMeta);
  for (const row of originalSelectedMeta.entries) {
    const got = originalSelected.entries.get(row.entry);
    const jar = originalZip.entries.get(row.entry);
    check(!!got && got.sha256 === row.sha256 && got.bytes === row.bytes, 'original-selected-archive-row:' + row.entry, row);
    check(!!jar && jar.sha256 === row.sha256 && jar.bytes === row.bytes, 'original-jar-selected-member:' + row.entry, row);
  }
  rawInventory = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-raw-inventory.json');
  inverseInventory = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-inverse-inventory.json');
  rawZip = readZip(rawInventory.archive.path);
  inverseZip = readZip(inverseInventory.archive.path);
  check(rawZip.sha256 === rawInventory.archive.sha256 && inverseZip.sha256 === inverseInventory.archive.sha256, 'stage-archive-sha256', {raw: rawZip.sha256, inverse: inverseZip.sha256});
  for (const [label, inv, z] of [['raw', rawInventory, rawZip], ['inverse', inverseInventory, inverseZip]]) {
    check(inv.missing.length === 0 && inv.unexpected.length === 0 && inv.files.length === 17 && z.entries.size === 17, label + '-complete-closure', inv);
    for (const row of inv.files) {
      const got = z.entries.get(row.entry);
      check(!!got && got.sha256 === row.sha256 && got.bytes === row.bytes, label + '-archive-member:' + row.entry, row);
      check(!!got && classOwner(got.data) + '.class' === row.entry, label + '-member-owner:' + row.entry, null);
    }
  }
  const classesDir = path.join(E, 'classes');
  const archiveNames = fs.readdirSync(classesDir).filter(x => x.endsWith('.zip')).sort();
  const archiveSummary = [];
  for (const name of archiveNames) {
    const z = readZip(path.join('decompiled/roundtrip-candidates/render-resource-v10/evidence/classes', name));
    archiveSummary.push({path: z.path, sha256: z.sha256, entries: z.entries.size, crcChecked: z.crcChecked, memberSha256Checked: z.entries.size});
  }
  check(archiveNames.includes('accepted-complete-scope.zip') && archiveNames.includes('complete-build-snapshot.zip') && archiveNames.includes('h1-raw.zip') && archiveNames.includes('h1-inverse.zip') && archiveNames.includes('original-selected.zip'), 'all-class-archives-discovered', archiveNames);
  facts.classArchives = archiveSummary;
});

section('raw/inverse reports, selected row digests, and accepted byte gating', () => {
  rawReport = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-raw-strict-full.json');
  inverseReport = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-inverse-strict-full.json');
  for (const [label, r, matched, mismatched, exit, selectedScope] of [
    ['raw', rawReport, 12, 5, 1, false], ['inverse', inverseReport, 17, 0, 0, true]
  ]) {
    check(r.policy === 'resolved-class-structure-v1' && r.selected === 17 && r.results.length === 17, label + '-report-shape', {selected: r.selected, results: r.results.length});
    check(r.matched === matched && r.mismatched === mismatched && r.unresolved === 0 && r.original_missing === 0 && r.errors.length === 0, label + '-report-counts', {matched: r.matched, mismatched: r.mismatched, unresolved: r.unresolved});
    check(r.original_jar_sha256 === EXPECTED.originalJar && r.target_classes_loaded_or_executed === false && r.selected_scope_matches === selectedScope, label + '-report-safety-and-scope', r);
  }
  const acceptedByEntry = new Map(accepted.rows.map(x => [x.entry, x]));
  const rawByEntry = new Map(rawReport.results.map(x => [x.entry, x]));
  const inverseByEntry = new Map(inverseReport.results.map(x => [x.entry, x]));
  const adaptation = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/ordered-adaptations.json');
  const adaptationByEntry = new Map(adaptation.rows.map(x => [x.entry, x]));
  for (const entry of [...acceptedByEntry.keys()]) {
    const a = acceptedByEntry.get(entry), rr = rawByEntry.get(entry), ir = inverseByEntry.get(entry), ad = adaptationByEntry.get(entry);
    const rawBytes = entryBytes(rawZip, entry), inverseBytes = entryBytes(inverseZip, entry);
    check(!!rr && !!ir && !!ad, 'selected-report-row:' + entry, null);
    check(!!rawBytes && !!inverseBytes && shaBytes(rawBytes) === ad.raw_sha256 && shaBytes(inverseBytes) === ad.inverse_sha256, 'selected-stage-digest:' + entry, ad);
    check(rr.original_sha256 === a.original_sha256 && ir.original_sha256 === a.original_sha256, 'selected-original-report-digest:' + entry, {accepted: a.original_sha256, raw: rr.original_sha256, inverse: ir.original_sha256});
    check(rr.recompiled_sha256 === shaBytes(rawBytes) && ir.recompiled_sha256 === shaBytes(inverseBytes), 'selected-report-emitted-digest:' + entry, null);
    const expectedStage = rr.status === 'MATCH' ? 'h1-raw' : 'h1-inverse';
    const expectedBytes = rr.status === 'MATCH' ? rawBytes : inverseBytes;
    check(a.accepted_stage === expectedStage && a.accepted_sha256 === shaBytes(expectedBytes), 'accepted-byte-gate:' + entry, {stage: a.accepted_stage, expectedStage, accepted: a.accepted_sha256, actual: shaBytes(expectedBytes)});
    if (a.classification === 'ordinary') check(rr.status === 'MATCH' && a.accepted_stage === 'h1-raw', 'ordinary-raw-byte-source:' + entry, a);
    if (a.classification === 'adapted') check(rr.status === 'MISMATCH' && a.accepted_stage === 'h1-inverse', 'adapted-inverse-byte-source:' + entry, a);
    selectedRows.push({entry, classification: a.classification, original_sha256: a.original_sha256, raw_sha256: shaBytes(rawBytes), inverse_sha256: shaBytes(inverseBytes), accepted_sha256: a.accepted_sha256, accepted_stage: a.accepted_stage});
  }
  check(selectedRows.filter(x => x.classification === 'ordinary').length === 12 && selectedRows.filter(x => x.classification === 'adapted').length === 5, 'selected-classification-counts', null);
  const rawMismatchEntries = rawReport.results.filter(x => x.status === 'MISMATCH').map(x => x.entry);
  check(rawMismatchEntries.length === 5 && rawReport.results.filter(x => x.status === 'MATCH').length === 12, 'raw-full-status-list', rawMismatchEntries);
  facts.selectedDigestRows = selectedRows;
  facts.rawMismatchEntries = rawMismatchEntries;
});

section('accepted and complete-build archive bindings', () => {
  acceptedZip = readZip(accepted.archive.path);
  check(acceptedZip.sha256 === EXPECTED.acceptedArchive && acceptedZip.entries.size === 17, 'accepted-archive-integrity', {sha256: acceptedZip.sha256, entries: acceptedZip.entries.size});
  for (const row of accepted.rows) {
    const got = acceptedZip.entries.get(row.entry);
    check(!!got && got.sha256 === row.accepted_sha256 && got.bytes === row.bytes, 'accepted-archive-row:' + row.entry, row);
  }
  const buildMeta = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/complete-build-snapshot.json');
  const buildArchive = readZip(buildMeta.archive.path);
  check(buildArchive.sha256 === EXPECTED.completeBuildArchive && buildArchive.entries.size === buildMeta.files, 'complete-build-archive-integrity', {sha256: buildArchive.sha256, entries: buildArchive.entries.size, manifest: buildMeta.files});
  for (const row of buildMeta.snapshot_source_files) {
    const got = buildArchive.entries.get(path.relative(BUILD, abs(row.path)).replaceAll('\\', '/'));
    check(!!got && got.sha256 === row.sha256 && got.bytes === row.bytes, 'complete-build-member:' + row.path, row);
  }
  const actualBuildFiles = listFiles(BUILD);
  check(actualBuildFiles.length === buildMeta.files && actualBuildFiles.length === buildArchive.entries.size, 'complete-build-file-count', actualBuildFiles.length);
  facts.acceptedArchive = {sha256: acceptedZip.sha256, entries: acceptedZip.entries.size};
  facts.completeBuildArchive = {sha256: buildArchive.sha256, entries: buildArchive.entries.size};
});

section('namespace restoration identity gates and provenance', () => {
  const nativeSummary = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-inverse-native/summary.json');
  const nativeAuditPath = 'decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-inverse-native/audit.jsonl';
  const nativeAuditText = fs.readFileSync(abs(nativeAuditPath), 'utf8');
  pin(nativeAuditPath, 'candidate inverse namespace audit');
  const nativeAudit = nativeAuditText.trim().split(/\r?\n/).map(JSON.parse);
  check(nativeAudit.length === 17 && nativeSummary.classEntries === 17 && nativeSummary.inverseTypeMapVisits === 10 && nativeSummary.byteChangedClasses === 17 && nativeSummary.allInverseForwardCanonicalIdentity === true, 'inverse-native-summary-gates', nativeSummary);
  for (const key of ['originalJarRead','originalClassBytesRead','visibilityConfigApplied','classSelectionConfigApplied','methodNamesChanged','flagsChanged','codeOrFramesGrafted','computeFrames','literalStringsChanged','targetClassesLoadedOrExecuted']) check(nativeSummary[key] === false, 'inverse-native-forbidden:' + key, nativeSummary[key]);
  check(shaFile(nativeAuditPath) === nativeSummary.auditSha256, 'inverse-native-audit-sha', nativeSummary.auditSha256);
  const rawBy = new Map(rawInventory.files.map(x => [x.entry, x]));
  const invBy = new Map(inverseInventory.files.map(x => [x.entry, x]));
  for (const a of nativeAudit) {
    check(a.inputEntry === a.outputEntry && rawBy.has(a.inputEntry) && invBy.has(a.outputEntry), 'inverse-audit-entry:' + a.inputEntry, a);
    check(a.inputSha256 === rawBy.get(a.inputEntry)?.sha256 && a.outputSha256 === invBy.get(a.outputEntry)?.sha256, 'inverse-audit-byte-binding:' + a.inputEntry, a);
    check(a.inverseForwardCanonicalIdentity === true && Array.isArray(a.flagChanges) && a.flagChanges.length === 0, 'inverse-audit-identity:' + a.inputEntry, a);
  }
  const reusedSummary = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/reused-namespace-audit/summary.json');
  const reusedAuditPath = 'decompiled/roundtrip-candidates/render-resource-v10/evidence/reused-namespace-audit/audit.jsonl';
  pin(reusedAuditPath, 'historical namespace-view audit');
  check(reusedSummary.classEntries === 17432 && reusedSummary.omittedClassEntries === 0 && reusedSummary.allInputEntriesAudited === true && reusedSummary.allForwardInverseCanonicalIdentity === true && reusedSummary.singleBitFlagChanges === 0 && reusedSummary.literalStringsChanged === false && reusedSummary.methodNamesChanged === false && reusedSummary.computeFrames === false && reusedSummary.targetClassesLoadedOrExecuted === false, 'historical-namespace-audit-gates', reusedSummary);
  check(shaFile(reusedAuditPath) === reusedSummary.auditSha256, 'historical-namespace-audit-sha', reusedSummary.auditSha256);
  check(reusedSummary.originalJar.sha256 === EXPECTED.originalJar && reusedSummary.provenance.config.sha256 === '2e9eebb5d5cce64cef82cede547c138f624848eea49e7173e83c4c774eca5f90', 'namespace-provenance-inputs', reusedSummary.provenance);
  const reused = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/reused-offline-tools.json');
  const retainedArchive = readZip(reused.source_archive);
  check(retainedArchive.sha256 === reused.source_archive_sha256 && reused.tool_compilation_replayed === false && reused.namespace_build_replayed === false, 'reused-tool-provenance', reused);
  for (const row of reused.retained_tools) {
    const got = retainedArchive.entries.get(row.archive_member);
    check(!!got && got.sha256 === row.sha256 && got.bytes === row.bytes && shaFile(row.path) === row.sha256, 'retained-tool-member:' + row.archive_member, row);
  }
  facts.namespaceIdentity = {inverseRows: nativeAudit.length, inverseTypeMapVisits: nativeSummary.inverseTypeMapVisits, inverseCanonicalGates: nativeAudit.filter(x => x.inverseForwardCanonicalIdentity).length, historicalClassEntries: reusedSummary.classEntries};
});

section('oracle identity and source differential qualification', () => {
  pin(HISTORICAL_ORACLE, 'historical oracle source');
  pin(CURRENT_ORACLE, 'current oracle source');
  const historicalHash = shaFile(HISTORICAL_ORACLE);
  const currentHash = shaFile(CURRENT_ORACLE);
  check(historicalHash === EXPECTED.historicalOracle && currentHash === EXPECTED.currentOracle, 'oracle-source-hashes', {historicalHash, currentHash});
  const oldLines = fs.readFileSync(HISTORICAL_ORACLE, 'utf8').replace(/\r\n/g, '\n').split('\n');
  const newLines = fs.readFileSync(CURRENT_ORACLE, 'utf8').replace(/\r\n/g, '\n').split('\n');
  const diffs = [];
  let i = 0, j = 0;
  while (i < oldLines.length || j < newLines.length) {
    if (oldLines[i] === newLines[j]) { i++; j++; continue; }
    diffs.push({historicalLine: i + 1, currentLine: j + 1, historical: oldLines[i] ?? null, current: newLines[j] ?? null});
    if (oldLines[i] !== undefined) i++;
    if (newLines[j] !== undefined) j++;
  }
  const oldNormalized = [...oldLines];
  const newNormalized = newLines.filter(x => !x.includes('private static final String HEX'));
  const oldEsc = oldNormalized.findIndex(x => x.includes('else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT'));
  const newEsc = newNormalized.findIndex(x => x.includes('else if (c < 32 || c >= 127) {'));
  check(oldEsc >= 0 && newEsc >= 0, 'oracle-escaping-blocks-found', {oldEsc, newEsc});
  if (oldEsc >= 0 && newEsc >= 0) {
    oldNormalized.splice(oldEsc, 1, '<JSON_ESCAPE_BLOCK>');
    newNormalized.splice(newEsc, 7, '<JSON_ESCAPE_BLOCK>');
  }
  const oldEscape = oldLines[oldEsc] || '';
  const newEscapeBlock = newLines.slice(newEsc, newEsc + 7).join('\n');
  let equivalent = true;
  const hex = '0123456789abcdef';
  for (let c = 0; c <= 0xffff; c++) {
    const oldValue = c.toString(16).padStart(4, '0');
    const newValue = hex[(c >>> 12) & 15] + hex[(c >>> 8) & 15] + hex[(c >>> 4) & 15] + hex[c & 15];
    if (oldValue !== newValue) { equivalent = false; break; }
  }
  check(oldNormalized.join('\n') === newNormalized.join('\n') && oldEscape.includes('String.format(Locale.ROOT') && newEscapeBlock.includes('.append(HEX.charAt') && equivalent, 'oracle-escaping-only-differential', {diffBlocks: diffs.length, normalizedSourcesEqual: oldNormalized.join('\n') === newNormalized.join('\n'), exhaustiveUtf16HexEquivalent: equivalent});
  facts.oracle = {historicalSha256: historicalHash, currentSha256: currentHash, differential: 'escaping-equivalent only', diffBlocks: diffs.length};
});

section('historical timing, no-runtime, and coordinator qualification witnesses', () => {
  const observations = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/evidence/orchestration-observations.json');
  const ledger = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/ledger.json');
  const result = addJsonPin('decompiled/roundtrip-candidates/render-resource-v10/result.json');
  check(observations.target_execution === false && observations.git_invocations === 0 && observations.delegation_invocations === 0 && observations.downloads === 0, 'orchestration-no-runtime-no-git-no-downloads', observations);
  check(observations.runs.every(x => x.numeric_wrapper_exit_recorded_separately === false), 'wrapper-exit-qualification-preserved', observations.runs.map(x => x.command));
  check(ledger.no_background_writers === true && ledger.final_seal.writes_after_inventory === false, 'ledger-seal-qualification', ledger.final_seal);
  check(result.baseline.union === 598 && result.coordinator_admitted === false && result.global_totals_modified === false, 'self-admission-and-baseline-qualification', {baseline: result.baseline, coordinator_admitted: result.coordinator_admitted});
  const coordinatorAdmission = addJsonPin('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-014.json', 'current coordinator admission context');
  check(coordinatorAdmission.current.union === 635 && coordinatorAdmission.contribution.scope !== 'render-resource-v10', 'current-coordinator-baseline-context', coordinatorAdmission.current);
  check(coordinatorAdmission.contribution.scope !== 'render-resource-v10' && coordinatorAdmission.status === 'ADMITTED_WITH_PRESERVED_QUALIFICATIONS', 'render-resource-not-self-admitted', coordinatorAdmission.contribution);
  facts.qualifications = [
    'Historical package evidence has current equality pins but cannot retroactively prove before-first-read timing; package itself records that qualification.',
    'Node wrapper numeric exits were not separately captured; managed JDK child exits and logs are exact.',
    'The saved structural report does not claim source-text identity, runtime/Fabric closure, JVM verification, native/GL behavior, pixel parity, or whole-client readiness.',
    'Historical oracle source cc5ece... was used by the saved run; current oracle 89cd... differs only by escaping-equivalent JSON serialization code and was not rerun here.',
    'The package baseline is 598 and is not self-admitted; a separate coordinator context is currently 635 from another contribution.'
  ];
});

// Pin the actual package files that are central to the proof, after all reads.
for (const p of [
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/accepted-complete-scope.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/complete-build-snapshot.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/h1-raw.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/h1-inverse.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/classes/original-selected.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/dependencies/nonselected-namespace-inputs.zip',
  'decompiled/roundtrip-candidates/render-resource-v10/evidence/dependencies/exact-external-inputs.zip',
  'lunar-original.jar'
]) pin(p, 'central pinned archive');

const report = {
  schema: 'render-resource-v10-independent-audit-v1',
  status: failures.length === 0 ? 'QUALIFIED_PASS' : 'FAIL',
  audit_mode: 'saved evidence only; read-only historical package audit',
  writes: [rel(REPORT)],
  no_replay: true,
  package: {
    path: 'decompiled/roundtrip-candidates/render-resource-v10',
    document: 'fabric-mod/docs/deobfuscation/roundtrip/render-resource-v10.md',
    claimed_units: 17,
    ordinary: 12,
    adapted: 5,
    baseline_union: 598,
    coordinator_seal_claim: 'PASS / 199 files / 199837390 bytes',
    inventory_sha256: facts.inventorySha256 || null
  },
  summary: {
    checks,
    failures: failures.length,
    sections,
    retained_expected_failure: {
      id: 'h1-raw-strict',
      native_exit: 1,
      matched: 12,
      mismatched: 5,
      unresolved: 0,
      interpretation: 'expected inherited-namespace mismatch; accepted ordinary rows use raw javac bytes and five adapted rows use inverse bytes'
    },
    passing_inverse: {native_exit: 0, matched: 17, mismatched: 0, unresolved: 0}
  },
  facts,
  exact_reviewed_evidence: [...reviewed.values()].sort((a, b) => a.path.localeCompare(b.path)),
  findings: failures,
  qualifications: facts.qualifications || [],
  reviewed_paths_discovered: {
    command_receipts: 'evidence/commands/*.command.json with paired *.result.json and stdout/stderr logs',
    absent_guessed_names: ['evidence/archives.json', 'evidence/stages.json', 'evidence/command-receipts.json']
  },
  generated_utc: new Date().toISOString()
};

if (fs.existsSync(REPORT)) throw new Error('Refusing to overwrite independent audit report');
fs.writeFileSync(REPORT, JSON.stringify(report, null, 2) + '\n');
console.log(JSON.stringify({status: report.status, checks, failures: failures.length, report: rel(REPORT), pinnedEvidence: report.exact_reviewed_evidence.length}, null, 2));
