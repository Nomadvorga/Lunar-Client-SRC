'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const cp = require('node:child_process');

const root = path.resolve(__dirname, '../../..');
const review = 'decompiled/agent45-wave3/coordinator-review-task03';
const build = 'fabric-mod/build/agent45-wave3/coordinator-review-task03';
const staging = `${build}/recompiled`;
const task = 'decompiled/agent45-wave3/03-core-utilities';
const ledger = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const abs = p => path.resolve(root, p);
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b = read(p); return {path: p, bytes: b.length, sha256: sha(b)}; };
const write = (p, value) => fs.writeFileSync(abs(p), typeof value === 'string' ? value : JSON.stringify(value, null, 2) + '\n', {flag: 'wx'});
const ensureDir = p => fs.mkdirSync(abs(p), {recursive: true});
const copy = (src, dst) => { ensureDir(path.posix.dirname(dst)); fs.copyFileSync(abs(src), abs(dst)); };
const currentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const historicalVerifier = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const currentVerifierSha = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const historicalVerifierSha = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const jarSha = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const policy = 'resolved-class-structure-v1';
const {verifySeal} = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows = require(abs(`${ledger}/admission-rows.cjs`));

function walk(base, relative = '') {
  const dir = path.join(abs(base), relative);
  return fs.readdirSync(dir, {withFileTypes: true}).sort((a, b) => a.name.localeCompare(b.name)).flatMap(item => {
    const next = relative ? `${relative}/${item.name}` : item.name;
    if (item.isDirectory()) return walk(base, next);
    if (item.isFile()) return [next.replace(/\\/g, '/')];
    throw new Error(`Non-regular path ${base}/${next}`);
  });
}
function fileCheck(p, bytes, digest) {
  const b = read(p);
  if (bytes !== undefined) assert.equal(b.length, bytes, p);
  if (digest !== undefined) assert.equal(sha(b), digest, p);
  return {path: p, bytes: b.length, sha256: sha(b)};
}

// Rebuild the append-only identity union and validate all referenced pins.
const seen = new Set();
const references = new Set();
function inspect(value) {
  if (!value || typeof value !== 'object') return;
  if (typeof value.path === 'string' && /^[0-9a-f]{64}$/.test(value.sha256 || '')) {
    const actual = ref(value.path);
    assert.equal(actual.sha256, value.sha256, value.path);
    if (value.bytes !== undefined) assert.equal(actual.bytes, value.bytes, value.path);
    references.add(`${value.path}:${value.sha256}`);
  }
  for (const child of Object.values(value)) if (child && typeof child === 'object') inspect(child);
}
function add(rows) {
  assert(Array.isArray(rows));
  for (const row of rows) {
    assert(typeof row.entry === 'string' && row.entry.endsWith('.class'));
    assert(!seen.has(row.entry), `duplicate chain identity ${row.entry}`);
    seen.add(row.entry);
  }
}
function chain(p) {
  const record = json(p);
  if (record.previous) {
    inspect(record.previous);
    const before = chain(record.previous.path);
    inspect(record.contribution);
    const rows = admissionRows(json(record.contribution.path));
    assert.equal(rows.length, record.contribution.new_union);
    add(rows);
    assert.equal(record.current.ordinary, before.ordinary + record.contribution.new_ordinary);
    assert.equal(record.current.adapted, before.adapted + record.contribution.new_adapted);
  } else {
    inspect(record.baseline);
    add(json(record.baseline.path).classes);
    for (const contribution of record.contributions) {
      inspect(contribution);
      add(admissionRows(json(contribution.path)));
    }
  }
  assert.equal(seen.size, record.current.union);
  assert.equal(record.current.ordinary + record.current.adapted, record.current.union);
  return record.current;
}

const heads = fs.readdirSync(abs(ledger)).filter(name => /^admissions-\d+\.json$/.test(name)).sort();
assert.equal(heads.at(-1), 'admissions-021.json', 'admission chain advanced; rerun reconciliation');
const before = chain(`${ledger}/admissions-021.json`);
assert.deepEqual(before, {ordinary: 359, adapted: 346, union: 705});
const headEntries = new Set(seen);
const headOwners = new Set([...seen].map(entry => entry.replace(/\.class$/, '').split('$')[0]));
const jar = fileCheck('lunar-original.jar', 58984756, jarSha);

// Seal and read Task03's complete worker/build ownership before relying on evidence.
const worker = json(`${task}/result.json`);
assert.equal(worker.status, 'RECOVERED_THREE_DISJOINT_OWNERS_STRICT_MATCH');
assert.equal(worker.original_jar.sha256, jarSha);
assert.deepEqual(worker.admission_reconciliation.exact_head020_match, true);
assert.equal(worker.selected.length, 3);
const workerSeal = verifySeal(root, `${task}/inventory.json`, worker.owned_paths);
const inventory = json(`${task}/inventory.json`);
assert.equal(inventory.files.length, 437);

const candidates = worker.selected.map(candidate => {
  assert.deepEqual(candidate.admission_overlap, []);
  assert.deepEqual(candidate.reservation_overlap, []);
  assert.deepEqual(candidate.closure, [candidate.original_classes[0].entry]);
  const original = candidate.original_classes[0];
  const emitted = candidate.chosen_emission[0];
  assert.equal(candidate.closure.length, 1);
  assert.equal(candidate.chosen_emission.length, 1);
  assert.equal(original.entry, emitted.entry);
assert.equal(worker.original_jar.sha256, jarSha);
  fileCheck(original.path, original.bytes, original.sha256);
  fileCheck(candidate.chosen_source.path, candidate.chosen_source.bytes, candidate.chosen_source.sha256);
  fileCheck(emitted.path, emitted.bytes, emitted.sha256);
  assert.equal(candidate.compiler_receipt.exit_code, 0);
  assert.equal(candidate.compiler_receipt.error, null);
  assert(candidate.compiler_receipt.inputs.some(input => input.path === candidate.chosen_source.path && input.sha256 === candidate.chosen_source.sha256));
  const owner = original.entry.replace(/\.class$/, '').split('$')[0];
  assert(!headEntries.has(original.entry), `admission entry overlap ${original.entry}`);
  assert(!headOwners.has(owner), `admission owner overlap ${owner}`);
  return {id: candidate.id, entry: original.entry, owner, original, source: candidate.chosen_source, emitted, candidate};
});
assert.equal(new Set(candidates.map(row => row.entry)).size, 3);

const v9Path = 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json';
const v11Path = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const v9 = json(v9Path), v11 = json(v11Path);
const normalize = value => String(value).replace(/\.class$/, '').replace(/\./g, '/');
const v9Reserved = new Set([...(v9.reserved_entries || []), ...(v9.reserved_owners || [])].map(normalize));
const v11Reserved = new Set([...(v11.reserved_source_owner_roots || []), ...(v11.unadmitted_v10_proposal_entries || []).map(item => item.entry)].map(normalize));
const v9Overlaps = candidates.filter(row => v9Reserved.has(row.entry.replace(/\.class$/, '')) || v9Reserved.has(row.owner)).map(row => row.entry);
const v11Overlaps = candidates.filter(row => v11Reserved.has(row.entry.replace(/\.class$/, '')) || v11Reserved.has(row.owner)).map(row => row.entry);
assert.deepEqual(v9Overlaps, []);
assert.deepEqual(v11Overlaps, []);

assert(!fs.existsSync(abs(`${review}/inventory.json`)), 'review output already exists');
assert(!fs.existsSync(abs(`${build}/recompiled`)), 'review build output already exists');
ensureDir(staging);
for (const row of candidates) copy(row.emitted.path, `${staging}/${row.entry}`);

const ps = `${review}/original-closure-check.ps1`;
const owners = [...new Set(candidates.map(row => row.owner))].sort();
const ownerLines = owners.map(owner => `  '${owner.replace(/'/g, "''")}'`).join(',\n');
const script = `$ErrorActionPreference = 'Stop'\nAdd-Type -AssemblyName System.IO.Compression.FileSystem\n$owners = @(\n${ownerLines}\n)\n$zip = [System.IO.Compression.ZipFile]::OpenRead('${abs('lunar-original.jar').replace(/'/g, "''")}')\ntry {\n  $rows = @(); $classCount = 0\n  foreach ($entry in $zip.Entries) {\n    if (!$entry.FullName.EndsWith('.class')) { continue }; $classCount++\n    $owner = ($entry.FullName.Split([char]36)[0] -replace '\\.class$','')\n    if (!($owners -contains $owner)) { continue }\n    $stream = $entry.Open(); $hash = [System.Security.Cryptography.SHA256]::Create()\n    try { $digest = [Convert]::ToHexString($hash.ComputeHash($stream)).ToLowerInvariant() } finally { $hash.Dispose(); $stream.Dispose() }\n    $rows += [ordered]@{entry=$entry.FullName; owner=$owner; bytes=[int64]$entry.Length; sha256=$digest}\n  }\n  [ordered]@{class_entries=$classCount; rows=@($rows)} | ConvertTo-Json -Depth 5 -Compress\n} finally { $zip.Dispose() }\n`;
write(ps, script);
const proc = cp.spawnSync('pwsh.exe', ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(ps)], {cwd: root, encoding: 'utf8', timeout: 120000, maxBuffer: 4 * 1024 * 1024});
write(`${review}/original-closure-check.receipt.json`, {executable: 'pwsh.exe', arguments: ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(ps)], status: proc.status, signal: proc.signal, error: proc.error?.message || null});
write(`${review}/original-closure-check.stdout.txt`, proc.stdout || '');
write(`${review}/original-closure-check.stderr.txt`, proc.stderr || '');
assert.equal(proc.status, 0, proc.stderr || proc.error?.message);
const closure = JSON.parse(proc.stdout.trim());
assert.equal(closure.class_entries, 17432);
assert.deepEqual(closure.rows.map(row => row.entry).sort(), candidates.map(row => row.entry).sort());
for (const row of closure.rows) {
  const candidate = candidates.find(item => item.entry === row.entry);
  assert.equal(row.sha256, candidate.original.sha256, row.entry);
  assert.equal(row.bytes, candidate.original.bytes, row.entry);
}
write(`${review}/original-closure-check.json`, closure);

const stagedEntries = candidates.map(row => row.entry).sort();
function verify(source, sourceSha, label) {
  assert.equal(sha(read(source)), sourceSha);
  const reportPath = `${review}/${label}-strict.json`;
  const args = ['-Xmx768m', abs(source), '--original', abs('lunar-original.jar'), '--recompiled', abs(staging), '--output', abs(reportPath)];
  const receipt = {executable: 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe', arguments: args, cwd: root};
  const run = cp.spawnSync(receipt.executable, args, {cwd: root, encoding: 'utf8', timeout: 120000, maxBuffer: 4 * 1024 * 1024});
  receipt.status = run.status; receipt.signal = run.signal; receipt.error = run.error?.message || null;
  write(`${review}/${label}-strict.command.json`, receipt);
  write(`${review}/${label}-strict.stdout.txt`, run.stdout || '');
  write(`${review}/${label}-strict.stderr.txt`, run.stderr || '');
  assert.equal(run.status, 0, run.stderr || run.error?.message);
  const report = json(reportPath);
  assert.equal(report.policy, policy); assert.equal(report.original_jar_sha256, jarSha);
  assert.equal(report.target_classes_loaded_or_executed, false);
  assert.deepEqual([report.selected, report.matched, report.mismatched, report.unresolved, report.original_missing], [3, 3, 0, 0, 0]);
  assert.deepEqual(report.errors, []);
  assert.deepEqual(report.results.map(row => row.entry).sort(), stagedEntries);
  for (const row of candidates) {
    const actual = report.results.find(item => item.entry === row.entry);
    assert.equal(actual.status, 'MATCH', row.entry);
    assert.equal(actual.original_sha256, row.original.sha256, row.entry);
    assert.equal(actual.recompiled_sha256, row.emitted.sha256, row.entry);
    assert.deepEqual(actual.differences, [], row.entry);
  }
  return {label, verifier_sha256: sourceSha, report: ref(reportPath), command: ref(`${review}/${label}-strict.command.json`), selected: 3, matched: 3, mismatched: 0, unresolved: 0, target_classes_loaded_or_executed: false};
}
const strict = [verify(currentVerifier, currentVerifierSha, 'current'), verify(historicalVerifier, historicalVerifierSha, 'historical')];

const classes = candidates.map(row => ({
  entry: row.entry,
  owner: row.owner,
  pipeline: 'ordinary',
  original_class_bytes: row.original.bytes,
  original_class_sha256: row.original.sha256,
  source: {path: row.source.path, bytes: row.source.bytes, sha256: row.source.sha256},
  compiler_output: {path: row.emitted.path, bytes: row.emitted.bytes, sha256: row.emitted.sha256},
  original_owner_closure: [row.entry],
  emitted_owner_closure: [row.entry],
  source_repair: row.candidate.source_repair || null,
  worker_result: `${task}/result.json`
}));
const projected = {ordinary: before.ordinary + 3, adapted: before.adapted, union: before.union + 3};
write(`${review}/accepted-classes.json`, {schema: 'coordinator-reviewed-source-unit-manifest-v1', status: 'QUALIFIED_REVIEW_COMPLETE_PENDING_APPEND', policy, original_jar_sha256: jarSha, current_verifier_source_sha256: currentVerifierSha, historical_verifier_source_sha256: historicalVerifierSha, new_ordinary: 3, new_adapted: 0, new_union: 3, complete_source_units: 3, classes});
write(`${review}/coordinator-checks.json`, {
  schema: 'coordinator-wave3-task03-review-v1', status: 'PASS', before, projected,
  worker_inventory_seal: workerSeal,
  original_jar: jar,
  current_head: ref(`${ledger}/admissions-021.json`),
  selected_entries: stagedEntries,
  identity_disjoint_from_head021: true,
  original_entry_rehashes: closure.rows.length,
  original_singleton_closures: closure.rows.length,
  reservation_reconciliation: {
    historical_v9: {path: v9Path, ...ref(v9Path), overlaps: v9Overlaps},
    snapshot_v11: {path: v11Path, ...ref(v11Path), overlaps: v11Overlaps, baseline: v11.baseline}
  },
  verifier_results: strict,
  coordinator_compiler_invocations: 0,
  coordinator_strict_verifier_invocations: 2,
  target_executions: 0,
  runtime_proof: false
});
write(`${review}/AUDIT.md`, `# Coordinator review — wave3 Task03 core utilities\n\nStatus: **PASS; pending append-only admission**.\n\nThree ordinary singleton utility owners from Task03 were independently reconciled against the current admissions-021 chain and original JAR. The coordinator verified the complete Task03 worker inventory, each selected source/output pin, all three original JAR entries and singleton closures, and current disjointness. The v9 and v11 reservation snapshots contain no selected identity/owner overlap. Existing worker outputs were staged without recompiling. Both unchanged structural verifiers independently returned 3 MATCH, zero mismatches and zero unresolved entries; target code was not executed.\n\nThis is structural evidence only; it does not prove source-text identity, full JVM verification, runtime activation, native behavior, dependency closure or whole-client readiness.\n`);

const owned = [...walk(review).map(p => `${review}/${p}`), ...walk(build).map(p => `${build}/${p}`)];
const invRows = owned.filter(p => p !== `${review}/inventory.json`).map(p => ref(p));
write(`${review}/inventory.json`, {schema: 'coordinator-wave3-task03-review-seal-v1', files: invRows, fileCount: invRows.length, totalBytes: invRows.reduce((n, row) => n + row.bytes, 0)});
const seal = verifySeal(root, `${review}/inventory.json`, [review, build]);
console.log(JSON.stringify({status: 'REVIEW_COMPLETE', before, projected, selected: 3, current: strict[0], historical: strict[1], seal: {status: seal.status, files: seal.files, bytes: seal.bytes}, v9Overlaps, v11Overlaps}));
