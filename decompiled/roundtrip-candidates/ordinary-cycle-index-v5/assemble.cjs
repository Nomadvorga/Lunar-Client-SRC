// Saved-evidence aggregation only. Never invokes javac, transformations or an oracle.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const root = process.cwd();
const own = 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5';
const jarSha = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const oracleSha = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const assert = (v, message) => { if (!v) throw new Error(message); };
const pins = new Map();
function bytes(p, expected) {
  const b = fs.readFileSync(p), h = sha(b);
  assert(!expected || h === expected, 'Input drift: ' + p);
  const previous = pins.get(p);
  assert(!previous || previous.sha256 === h, 'Conflicting pin: ' + p);
  pins.set(p, { path: p, sha256: h, bytes: b.length });
  return b;
}
const json = p => JSON.parse(bytes(p));
const crcTable = Array.from({ length: 256 }, (_, n) => {
  for (let i = 0; i < 8; i++) n = (n & 1) ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
  return n >>> 0;
});
function crc32(b) {
  let c = 0xffffffff;
  for (const v of b) c = crcTable[(c ^ v) & 255] ^ (c >>> 8);
  return (c ^ 0xffffffff) >>> 0;
}
function zip(b) {
  let end = -1;
  for (let i = b.length - 22; i >= Math.max(0, b.length - 65557); i--) {
    if (b.readUInt32LE(i) === 0x06054b50 && i + 22 + b.readUInt16LE(i + 20) === b.length) { end = i; break; }
  }
  assert(end >= 0 && b.readUInt16LE(end + 4) === 0 && b.readUInt16LE(end + 6) === 0, 'ZIP end/disk');
  const count = b.readUInt16LE(end + 10), size = b.readUInt32LE(end + 12), start = b.readUInt32LE(end + 16);
  assert(count !== 65535 && count === b.readUInt16LE(end + 8) && start + size === end, 'ZIP64 or invalid directory');
  const entries = new Map();
  let p = start;
  for (let i = 0; i < count; i++) {
    assert(p + 46 <= end && b.readUInt32LE(p) === 0x02014b50, 'ZIP directory entry');
    const flags = b.readUInt16LE(p + 8), method = b.readUInt16LE(p + 10), crc = b.readUInt32LE(p + 16);
    const packed = b.readUInt32LE(p + 20), length = b.readUInt32LE(p + 24), n = b.readUInt16LE(p + 28);
    const extra = b.readUInt16LE(p + 30), comment = b.readUInt16LE(p + 32), offset = b.readUInt32LE(p + 42);
    assert(p + 46 + n + extra + comment <= end && !(flags & 1) && [0, 8].includes(method), 'Unsupported ZIP entry');
    const nameBytes = b.subarray(p + 46, p + 46 + n), name = nameBytes.toString('utf8');
    assert(name && !name.includes('\\') && !name.startsWith('/') && !name.split('/').some(x => x === '..' || x === '.'), 'Unsafe ZIP name');
    assert(!entries.has(name) && offset + 30 <= start && b.readUInt32LE(offset) === 0x04034b50, 'Duplicate or invalid local ZIP entry');
    const ln = b.readUInt16LE(offset + 26), le = b.readUInt16LE(offset + 28), data = offset + 30 + ln + le;
    assert(b.readUInt16LE(offset + 6) === flags && b.readUInt16LE(offset + 8) === method && b.subarray(offset + 30, offset + 30 + ln).equals(nameBytes), 'ZIP local/central mismatch');
    assert(data + packed <= start && length <= 8 * 1024 * 1024, 'ZIP entry bounds');
    entries.set(name, { name, method, crc, packed, length, data });
    p += 46 + n + extra + comment;
  }
  assert(p === end, 'ZIP trailing directory bytes');
  return { entries, read(name) {
    const e = entries.get(name);
    assert(e, 'Missing ZIP entry: ' + name);
    const compressed = b.subarray(e.data, e.data + e.packed);
    const result = e.method === 0 ? compressed : zlib.inflateRawSync(compressed, { maxOutputLength: 8 * 1024 * 1024 });
    assert(result.length === e.length && crc32(result) === e.crc, 'ZIP length/CRC mismatch: ' + name);
    return result;
  } };
}
function classOwner(b) {
  assert(b.length >= 16 && b.readUInt32BE(0) === 0xcafebabe, 'Class header');
  const cp = [], count = b.readUInt16BE(8);
  let p = 10;
  for (let i = 1; i < count; i++) {
    assert(p < b.length, 'Truncated constant pool');
    const tag = b[p++];
    if (tag === 1) { const n = b.readUInt16BE(p); p += 2; assert(p + n <= b.length, 'UTF8 bound'); cp[i] = { text: b.subarray(p, p + n).toString('utf8') }; p += n; }
    else if ([7, 8, 16, 19, 20].includes(tag)) { cp[i] = { tag, index: b.readUInt16BE(p) }; p += 2; }
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) p += 4;
    else if ([5, 6].includes(tag)) { p += 8; i++; }
    else if (tag === 15) p += 3;
    else throw new Error('Unsupported constant-pool tag');
    assert(p <= b.length, 'Constant-pool bound');
  }
  assert(p + 6 <= b.length, 'Class declaration bound');
  const c = cp[b.readUInt16BE(p + 2)];
  assert(c?.tag === 7 && cp[c.index]?.text, 'this_class identity');
  return cp[c.index].text;
}
function sameResults(a, b) {
  const canonical = r => r.map(x => ({ entry: x.entry, status: x.status, original_sha256: x.original_sha256, recompiled_sha256: x.recompiled_sha256, differences: x.differences })).sort((x, y) => x.entry.localeCompare(y.entry));
  return JSON.stringify(canonical(a)) === JSON.stringify(canonical(b));
}
const outputNames = ['manual-ordinary-index.json', 'ordinary-union-index.json', 'input-pins.json', 'inventory.json'];
for (const n of outputNames) assert(!fs.existsSync(own + '/' + n), 'Refuse existing output: ' + n);
const original = zip(bytes('lunar-original.jar', jarSha));
bytes('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', oracleSha);
const ledgerPath = 'fabric-mod/build/deobfuscation/roundtrip-fifth-cycle-20261129-import-01/joined/cumulative-ledger.json';
const ledger = json(ledgerPath);
assert(ledger.pipeline === 'ordinary-source-compilation' && ledger.original_jar_sha256 === jarSha && ledger.oracle_sha256 === oracleSha, 'Coordinator identity');
assert(ledger.unique_structurally_matched_classes_any_batch === 189 && ledger.unique_structurally_matched_classes_complete_batches === 185, 'Coordinator counts');
assert(ledger.delta.newly_matched_entries.length === 34 && !ledger.delta.previously_matched_entries_now_failing.length && !ledger.delta.previously_matched_entries_not_selected.length, 'Coordinator baseline delta');
const scopes = [
  { id: 'events-result', base: 'decompiled/roundtrip-candidates/events-v5/evidence/', input: '01-result-event-inputs.json', command: '01-result-event-compile-command.json', result: '01-result-event-compile-result.json', report: '01-result-event-strict.json', archive: '01-result-event-classes.zip', count: 2 },
  { id: 'hud-padding-contract', base: 'decompiled/roundtrip-candidates/hud-editor-v5/evidence/', input: 'padding-contract-input.json', command: 'commands/trial-03-padding-contract-compile.command.json', result: 'commands/trial-03-padding-contract-compile.result.json', report: 'trial-03-padding-contract.selected.json', archive: 'class-archives/trial-03-padding-contract.zip', count: 1 }
];
const coordinatorEntries = new Set(ledger.structurally_matched_entries_any_batch), manualEntries = new Set();
const manual = [];
for (const s of scopes) {
  const input = json(s.base + s.input), command = json(s.base + s.command), result = json(s.base + s.result), report = json(s.base + s.report);
  const source = input.snapshot || input.source;
  bytes(source.path, source.sha256);
  const rawPath = input.snapshot ? input.source.path : 'decompiled/render-complete/raw/' + source.path.split('/sources/')[1];
  bytes(rawPath, source.sha256);
  if (input.manifest) bytes(input.manifest.path, input.manifest.sha256);
  for (const dep of input.dependencies || []) bytes(dep.path, dep.sha256);
  const compiler = typeof command.executable === 'string' ? { path: command.executable, sha256: command.sha256 } : command.executable;
  bytes(compiler.path, compiler.sha256);
  assert(result.exitCode === 0 && !result.error && !result.signal && command.arguments.includes('-proc:none') && command.arguments.includes('-implicit:none'), 'Compiler receipt/options');
  const javaArgs = command.arguments.filter(x => x.endsWith('.java'));
  assert(javaArgs.length === 1 && path.resolve(javaArgs[0]) === path.resolve(source.path), 'Single complete compiler source');
  if (input.options) assert(JSON.stringify(input.options) === JSON.stringify(command.arguments), 'Compiler argument receipt mismatch');
  if (input.snapshot) assert(input.classification === 'ordinary' && input.sourceChanged === false && input.namespaceViewUsed === false && input.postbuildTransformation === false, 'HUD ordinary classification');
  assert(report.policy === 'resolved-class-structure-v1' && report.original_jar_sha256 === jarSha && report.target_classes_loaded_or_executed === false && report.whole_original_jar_proven === false, 'Strict report identity');
  assert(report.selected === s.count && report.matched === s.count && !report.mismatched && !report.unresolved && !report.original_missing && !report.errors.length && report.selected_scope_matches === true, 'Complete passing compiler scope');
  if (report.fullReport) {
    const packed = bytes(report.fullReport.compressedPath, report.fullReport.compressedSha256), fullBytes = zlib.gunzipSync(packed, { maxOutputLength: 16 * 1024 * 1024 });
    assert(sha(fullBytes) === report.fullReport.uncompressedSha256 && sameResults(report.results, JSON.parse(fullBytes).results), 'Full/selected report mismatch');
  }
  const archive = zip(bytes(s.base + s.archive));
  const actual = [...archive.entries.keys()].filter(x => !x.endsWith('/'));
  const selected = report.results.map(x => x.entry);
  assert(actual.length === s.count && new Set(selected).size === s.count && actual.every(x => selected.includes(x)), 'Complete emitted inventory');
  const owner = source.path.split('/sources/')[1] || source.path.split('/ordinary-sources/')[1];
  assert(owner?.endsWith('.java'), 'Source owner path');
  const top = owner.slice(0, -5);
  for (const r of report.results) {
    assert(r.status === 'MATCH' && !r.differences.length && (r.entry === top + '.class' || r.entry.startsWith(top + '$')), 'Source/class closure binding');
    const candidate = archive.read(r.entry), originalBytes = original.read(r.entry);
    assert(classOwner(candidate) + '.class' === r.entry && classOwner(originalBytes) + '.class' === r.entry, 'Typed class owner identity');
    assert(sha(candidate) === r.recompiled_sha256 && sha(originalBytes) === r.original_sha256, 'Class/report SHA binding');
    assert(!coordinatorEntries.has(r.entry) && !manualEntries.has(r.entry), 'Duplicate ordinary identity');
    manualEntries.add(r.entry);
  }
  manual.push({ id: s.id, classification: 'ordinary-source-compilation-manual-command', source: { path: source.path, sha256: source.sha256 }, raw_source: { path: rawPath, sha256: source.sha256 }, compiler, command: s.base + s.command, result: s.base + s.result, report: s.base + s.report, generated_archive: s.base + s.archive, complete_emitted_scope: true, postbuild_transformation: false, selected: s.count, results: report.results });
}
assert(manualEntries.size === 3, 'Manual ordinary total');
const union = [...coordinatorEntries, ...manualEntries].sort();
assert(union.length === 192, 'Ordinary union total');
const manualIndex = { schema: 'saved-manual-ordinary-index-v5', original_jar_sha256: jarSha, oracle_sha256: oracleSha, selected_classes: 3, complete_source_units: 2, scopes: manual, compiler_replayed: false, oracle_replayed: false, target_classes_loaded_or_executed: false, limits: ['Saved command/report/archive/source binding; no new compilation, structural comparison, JVM verification or runtime proof.', 'These three classes are separate manual measurements, not invented OriginalRoundtrip coordinator records.'] };
const unionIndex = { schema: 'ordinary-union-index-v5', original_jar_sha256: jarSha, oracle_sha256: oracleSha, coordinator_ledger: { path: ledgerPath, sha256: sha(fs.readFileSync(ledgerPath)), any_match: 189, in_complete_matching_batches: 185 }, manual_index: 'manual-ordinary-index.json', manual_additional_unique_classes: 3, unique_ordinary_matches: 192, unique_ordinary_matches_in_complete_scopes: 188, baseline_ordinary_matches: 155, new_unique_ordinary_matches: 37, ordinary_entries: union, compiler_replayed: false, oracle_replayed: false, runtime_tested: false, whole_client_parity: false };
bytes(own + '/assemble.cjs');
bytes(own + '/README.md');
for (const p of pins.values()) assert(sha(fs.readFileSync(p.path)) === p.sha256, 'Input changed during aggregation: ' + p.path);
const write = (name, value) => fs.writeFileSync(own + '/' + name, JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
write('manual-ordinary-index.json', manualIndex);
write('ordinary-union-index.json', unionIndex);
write('input-pins.json', { schema: 'ordinary-cycle-index-inputs-v5', input_files: [...pins.values()], current_bytes_verified: true, original_and_oracle_unchanged: true });
const files = fs.readdirSync(own).filter(x => x !== 'inventory.json').sort().map(n => { const p = own + '/' + n, b = fs.readFileSync(p); return { path: p, sha256: sha(b), bytes: b.length }; });
write('inventory.json', { schema: 'ordinary-cycle-index-inventory-v5', excludes: ['inventory.json'], files });
console.log(JSON.stringify({ status: 'SAVED_ORDINARY_SCOPES_BOUND', coordinator: 189, manual: 3, union: 192, complete_scope_union: 188, new_unique: 37, input_pins: pins.size, compiler_or_oracle_replayed: false }));
