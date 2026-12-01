'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const cp = require('node:child_process');

const root = path.resolve(__dirname, '../../..');
const review = 'decompiled/agent45-wave3/coordinator-review-23';
const build = 'fabric-mod/build/agent45-wave3/coordinator-review-23';
const staging = `${build}/recompiled`;
const abs = p => path.resolve(root, p);
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b = read(p); return {path: p, bytes: b.length, sha256: sha(b)}; };
const write = (p, value) => fs.writeFileSync(abs(p), typeof value === 'string' ? value : JSON.stringify(value, null, 2) + '\n', {flag: 'wx'});
const ensureDir = p => fs.mkdirSync(abs(p), {recursive: true});
const copy = (source, target) => { ensureDir(path.posix.dirname(target)); fs.copyFileSync(abs(source), abs(target)); };
const rel = p => path.relative(root, p).replace(/\\/g, '/');
const currentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const historicalVerifier = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const currentVerifierSha = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const historicalVerifierSha = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const jarSha = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const policy = 'resolved-class-structure-v1';

function walk(base, relative = '') {
  const directory = path.join(abs(base), relative);
  return fs.readdirSync(directory, {withFileTypes: true}).sort((a, b) => a.name.localeCompare(b.name)).flatMap(entry => {
    const next = relative ? `${relative}/${entry.name}` : entry.name;
    if (entry.isDirectory()) return walk(base, next);
    if (entry.isFile()) return [next.replace(/\\/g, '/')];
    throw new Error(`Non-regular path: ${base}/${next}`);
  });
}

function verifyRelativeInventory(inventoryPath, base) {
  const inventory = json(inventoryPath);
  const rows = inventory.files || inventory.rows || inventory.durable_files;
  assert(Array.isArray(rows), `${inventoryPath}: no file rows`);
  const expected = new Set(walk(base).filter(p => p !== 'inventory.json'));
  const seen = new Set();
  let bytes = 0;
  for (const row of rows) {
    assert(typeof row.path === 'string' && !path.isAbsolute(row.path), `${inventoryPath}: invalid path`);
    const name = row.path.replace(/\\/g, '/');
    assert(expected.has(name), `${inventoryPath}: path outside owned root or missing ${name}`);
    assert(!seen.has(name), `${inventoryPath}: duplicate ${name}`);
    const b = fs.readFileSync(path.join(abs(base), name));
    const length = row.bytes === undefined ? row.length : row.bytes;
    assert.equal(b.length, length, `${inventoryPath}: byte length ${name}`);
    assert.equal(sha(b), row.sha256, `${inventoryPath}: hash ${name}`);
    seen.add(name); bytes += b.length;
  }
  assert.deepEqual([...expected].sort(), [...seen].sort(), `${inventoryPath}: incomplete ownership`);
  assert.equal(inventory.fileCount, seen.size, `${inventoryPath}: file count`);
  assert.equal(inventory.totalBytes, bytes, `${inventoryPath}: total bytes`);
  return {inventory: inventoryPath, files: seen.size, bytes, inventory_sha256: sha(read(inventoryPath))};
}

function verifyRepoInventory(inventoryPath, ownedPath) {
  const verifier = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
  return verifier.verifySeal(root, inventoryPath, [ownedPath]);
}

function fileCheck(relativePath, expectedBytes, expectedSha) {
  const b = read(relativePath);
  if (expectedBytes !== undefined) assert.equal(b.length, expectedBytes, relativePath);
  if (expectedSha !== undefined) assert.equal(sha(b), expectedSha, relativePath);
  return {path: relativePath, bytes: b.length, sha256: sha(b)};
}

function latestAdmission() {
  const ledger = abs('decompiled/roundtrip-candidates/coordinator-admissions-v10');
  const names = fs.readdirSync(ledger).filter(name => /^admissions-\d+\.json$/.test(name)).sort();
  assert.deepEqual(names.slice(-1), ['admissions-020.json'], 'admission head advanced; stop before append');
  const head = json('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json');
  assert.deepEqual(head.current, {ordinary: 336, adapted: 346, union: 682});
  return {path: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json', ...ref('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json'), current: head.current};
}

function selectedWorkerInputs() {
  const seven = json('decompiled/agent45-wave3/07-event-payload-batch/result.json');
  const sevenReport = json('decompiled/agent45-wave3/07-event-payload-batch/evidence/current-strict.json');
  assert.equal(seven.status, 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION');
  assert.equal(seven.additions.ordinary, 17);
  assert.equal(seven.closure.all_singleton, true);
  assert.equal(seven.strict_verification.current.matched, 17);
  assert.equal(seven.strict_verification.historical.matched, 17);
  assert.deepEqual([sevenReport.selected, sevenReport.matched, sevenReport.mismatched, sevenReport.unresolved, sevenReport.original_missing], [17, 17, 0, 0, 0]);
  assert.equal(sevenReport.selected_scope_matches, true);
  assert.equal(sevenReport.target_classes_loaded_or_executed, false);

  const sevenRows = [];
  for (const unit of seven.source_units) {
    assert.equal(unit.classification, 'ordinary');
    assert.equal(unit.complete_original_owner, true);
    assert.deepEqual(unit.expected_entries, [`${unit.owner}.class`]);
    fileCheck(unit.source, undefined, unit.source_sha256);
    fileCheck(unit.raw_source, undefined, unit.raw_sha256);
    fileCheck(unit.readable_source, undefined, unit.readable_sha256);
    assert.equal(unit.source_sha256, unit.raw_sha256);
    assert.equal(unit.raw_sha256, unit.readable_sha256);
    const entry = unit.expected_entries[0];
    const output = `decompiled/agent45-wave3/07-event-payload-batch/build/classes/${entry}`;
    const outputRef = fileCheck(output);
    const row = sevenReport.results.find(item => item.entry === entry);
    assert(row, `Task07 strict result missing ${entry}`);
    assert.equal(row.status, 'MATCH', entry);
    sevenRows.push({entry, owner: unit.owner, source: unit.source, sourceSha256: unit.source_sha256, output, outputRef, originalSha256: row.original_sha256});
  }

  const seventeen = json('decompiled/agent45-wave3/17-chat-text-batch/result.json');
  const selection = json('decompiled/agent45-wave3/17-chat-text-batch/evidence/selection-and-inputs.json');
  const candidateHashes = json('decompiled/agent45-wave3/17-chat-text-batch/evidence/candidate-five.json');
  const accepted17 = [
    'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder.class',
    'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder.class',
    'com/lunarclient/apollo/mods/impl/ModBossbar.class'
  ];
  assert.equal(seventeen.recommendation.count, 5);
  const fiveCurrent = json('decompiled/agent45-wave3/17-chat-text-batch/strict/five-current.json');
  const fiveHistorical = json('decompiled/agent45-wave3/17-chat-text-batch/strict/five-historical.json');
  for (const report of [fiveCurrent, fiveHistorical]) assert.deepEqual([report.selected, report.matched, report.mismatched, report.unresolved, report.original_missing], [5, 5, 0, 0, 0]);
  const seventeenRows = [];
  for (const entry of accepted17) {
    const selected = selection.candidates.find(item => item.entry === entry);
    assert(selected, `Task17 selection missing ${entry}`);
    fileCheck(`decompiled/agent45-wave3/17-chat-text-batch/${selected.cfrRawSource}`, undefined, selected.cfrRawSourceSha256);
    fileCheck(`decompiled/agent45-wave3/17-chat-text-batch/${selected.cfrReadableSource}`, undefined, selected.cfrReadableSourceSha256);
    const hashRow = candidateHashes.copied.find(item => item.entry === entry);
    assert(hashRow && hashRow.byteIdentical, `Task17 candidate hash missing ${entry}`);
    const output = `decompiled/agent45-wave3/17-chat-text-batch/build/candidate-five/classes/${entry}`;
    const outputRef = fileCheck(output, hashRow.candidate.bytes, hashRow.candidate.sha256);
    seventeenRows.push({entry, owner: entry.replace(/\.class$/, ''), source: `decompiled/agent45-wave3/17-chat-text-batch/${selected.cfrRawSource}`, sourceSha256: selected.cfrRawSourceSha256, output, outputRef, originalSha256: selected.originalClassSha256, originalBytes: selected.originalClassBytes});
  }

  const twentyFive = json('decompiled/agent45-wave3/25-module-event-batch/result.json');
  const twentyFiveSelection = json('decompiled/agent45-wave3/25-module-event-batch/evidence/selection.json');
  const twentyFiveReport = json('decompiled/agent45-wave3/25-module-event-batch/evidence/strict.json');
  assert.equal(twentyFive.status, 'RECOVERED_ONE_NEW_ORDINARY_COMPLETE_CLOSURE_PENDING_ADMISSION');
  assert.equal(twentyFive.verifier.matched, 1);
  assert.deepEqual([twentyFiveReport.selected, twentyFiveReport.matched, twentyFiveReport.mismatched, twentyFiveReport.unresolved, twentyFiveReport.original_missing], [1, 1, 0, 0, 0]);
  assert.equal(twentyFiveReport.target_classes_loaded_or_executed, false);
  const t25 = twentyFiveSelection.candidate;
  assert.equal(t25.pipeline, 'ordinary');
  fileCheck(t25.sourcePath, undefined, t25.sourceSha256);
  fileCheck(t25.rawSourcePath, undefined, t25.rawSourceSha256);
  const t25Output = `fabric-mod/build/agent45-wave3/25-module-event-batch/attempt-05/raw/${t25.entry}`;
  const t25OutputRef = fileCheck(t25Output, twentyFive.candidate.emitted[0].bytes, twentyFive.candidate.emitted[0].sha256);
  const twentyFiveRows = [{entry: t25.entry, owner: t25.owner, source: t25.sourcePath, sourceSha256: t25.sourceSha256, output: t25Output, outputRef: t25OutputRef, originalSha256: twentyFive.original.classSha256, originalBytes: t25.originalClass.bytes}];
  return {sevenRows, seventeenRows, twentyFiveRows, workerReports: {seven, seventeen, twentyFive}};
}

function runOriginalClosure(rows) {
  const owners = [...new Set(rows.map(row => row.owner))].sort();
  const ps = `${review}/original-closure-check.ps1`;
  const ownerLines = owners.map(owner => `  '${owner.replace(/'/g, "''")}'`).join(',\n');
  const script = `$ErrorActionPreference = 'Stop'\nAdd-Type -AssemblyName System.IO.Compression.FileSystem\n$owners = @(\n${ownerLines}\n)\n$zip = [System.IO.Compression.ZipFile]::OpenRead('${abs('lunar-original.jar').replace(/'/g, "''")}')\ntry {\n  $rows = @()\n  $classCount = 0\n  foreach ($entry in $zip.Entries) {\n    if (!$entry.FullName.EndsWith('.class')) { continue }\n    $classCount++\n    $owner = ($entry.FullName.Split([char]36)[0] -replace '\\.class$','')\n    if (!($owners -contains $owner)) { continue }\n    $stream = $entry.Open(); $hash = [System.Security.Cryptography.SHA256]::Create()\n    try { $digest = [Convert]::ToHexString($hash.ComputeHash($stream)).ToLowerInvariant() } finally { $hash.Dispose(); $stream.Dispose() }\n    $rows += [ordered]@{entry=$entry.FullName; owner=$owner; bytes=[int64]$entry.Length; sha256=$digest}\n  }\n  [ordered]@{class_entries=$classCount; rows=@($rows)} | ConvertTo-Json -Depth 5 -Compress\n} finally { $zip.Dispose() }\n`;
  write(ps, script);
  const receipt = {executable: 'pwsh.exe', arguments: ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(ps)], started: new Date().toISOString()};
  const process = cp.spawnSync('pwsh.exe', ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(ps)], {cwd: root, encoding: 'utf8', timeout: 120000, maxBuffer: 8 * 1024 * 1024});
  receipt.ended = new Date().toISOString(); receipt.status = process.status; receipt.signal = process.signal; receipt.error = process.error?.message || null;
  write(`${review}/original-closure-check.receipt.json`, receipt);
  write(`${review}/original-closure-check.stdout.txt`, process.stdout || '');
  write(`${review}/original-closure-check.stderr.txt`, process.stderr || '');
  assert.equal(process.status, 0, process.stderr || process.error?.message);
  const result = JSON.parse(process.stdout.trim());
  assert.equal(result.class_entries, 17432);
  assert.deepEqual(result.rows.map(row => row.entry).sort(), rows.map(row => row.entry).sort());
  for (const row of result.rows) {
    const expected = rows.find(item => item.entry === row.entry);
    assert.equal(row.sha256, expected.originalSha256, row.entry);
    if (expected.originalBytes !== undefined) assert.equal(row.bytes, expected.originalBytes, row.entry);
  }
  write(`${review}/original-closure-check.json`, result);
  return {owners, result};
}

function runVerifier(source, sourceSha256, label) {
  assert.equal(sha(read(source)), sourceSha256, `${label} verifier source changed`);
  const report = `${review}/${label}-strict.json`;
  const stdout = `${review}/${label}-strict.stdout.txt`;
  const stderr = `${review}/${label}-strict.stderr.txt`;
  const args = ['-Xmx768m', abs(source), '--original', abs('lunar-original.jar'), '--recompiled', abs(staging), '--output', abs(report)];
  const receipt = {executable: 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe', arguments: args, cwd: root, started: new Date().toISOString()};
  const process = cp.spawnSync(receipt.executable, args, {cwd: root, encoding: 'utf8', timeout: 120000, maxBuffer: 8 * 1024 * 1024});
  receipt.ended = new Date().toISOString(); receipt.status = process.status; receipt.signal = process.signal; receipt.error = process.error?.message || null;
  write(`${review}/${label}-strict.command.json`, receipt);
  write(stdout, process.stdout || ''); write(stderr, process.stderr || '');
  assert.equal(process.status, 0, process.stderr || process.error?.message);
  const result = JSON.parse(fs.readFileSync(abs(report), 'utf8'));
  assert.equal(result.policy, policy); assert.equal(result.original_jar_sha256, jarSha);
  assert.deepEqual([result.selected, result.matched, result.mismatched, result.unresolved, result.original_missing], [23, 23, 0, 0, 0]);
  assert.equal(result.selected_scope_matches, true); assert.equal(result.target_classes_loaded_or_executed, false); assert.deepEqual(result.errors, []);
  assert.deepEqual(result.results.map(row => row.entry).sort(), stagedEntries.slice().sort());
  return {label, report: ref(report), command: ref(`${review}/${label}-strict.command.json`), selected: result.selected, matched: result.matched, mismatched: result.mismatched, unresolved: result.unresolved, target_classes_loaded_or_executed: result.target_classes_loaded_or_executed};
}

const latest = latestAdmission();
assert.equal(sha(read('lunar-original.jar')), jarSha); assert.equal(read('lunar-original.jar').length, 58984756);
const headBytes = read('decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json');
assert.equal(sha(headBytes), 'a31129c17912d7a34500b12271e510f9dc003e8b191c8af17d27a31a9b5f8305');
const headRows = JSON.parse(headBytes.toString('utf8')); assert.equal(headRows.length, 682);
const inventoryChecks = [
  verifyRepoInventory('decompiled/agent45-wave3/07-event-payload-batch/inventory.json', 'decompiled/agent45-wave3/07-event-payload-batch'),
  verifyRelativeInventory('decompiled/agent45-wave3/17-chat-text-batch/inventory.json', 'decompiled/agent45-wave3/17-chat-text-batch'),
  verifyRepoInventory('decompiled/agent45-wave3/25-module-event-batch/inventory.json', 'decompiled/agent45-wave3/25-module-event-batch'),
  verifyRepoInventory('decompiled/agent45-wave3/25-module-event-batch/build-inventory.json', 'fabric-mod/build/agent45-wave3/25-module-event-batch')
];
const selected = selectedWorkerInputs();
const rows = [...selected.sevenRows, ...selected.seventeenRows, ...selected.twentyFiveRows];
assert.equal(rows.length, 23); assert.equal(new Set(rows.map(row => row.entry)).size, 23); assert.equal(new Set(rows.map(row => row.owner)).size, 23);
const headEntries = new Set(headRows.map(row => row.entry)); const headOwners = new Set(headRows.map(row => row.entry.replace(/\.class$/, '').split('$')[0]));
for (const row of rows) { assert(!headEntries.has(row.entry), `head entry overlap ${row.entry}`); assert(!headOwners.has(row.owner), `head owner overlap ${row.owner}`); }
const v9Path = 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json';
const v11Path = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const v9 = json(v9Path), v11 = json(v11Path);
const normalize = value => String(value).replace(/\.class$/, '');
const v9Reserved = new Set([...(v9.reserved_entries || []), ...(v9.reserved_owners || [])].map(normalize));
const v11Reserved = new Set([...(v11.reserved_source_owner_roots || []), ...(v11.unadmitted_v10_proposal_entries || []).map(item => item.entry)].map(normalize));
const historicalReservationOverlaps = rows.filter(row => v9Reserved.has(row.entry) || v9Reserved.has(row.owner)).map(row => row.entry);
const v11ReservationOverlaps = rows.filter(row => v11Reserved.has(row.entry) || v11Reserved.has(row.owner)).map(row => row.entry);
assert.deepEqual(v11ReservationOverlaps, [], 'current v11 reservation snapshot overlap');

assert(!fs.existsSync(abs(`${review}/inventory.json`)), 'coordinator review inventory already exists; use a new attempt');
assert(!fs.existsSync(abs(`${review}/accepted-classes.json`)), 'coordinator review outputs already exist; use a new attempt');
assert(!fs.existsSync(abs(build)), 'coordinator build already exists; use a new attempt');
ensureDir(staging); ensureDir(review);
const stagedEntries = rows.map(row => row.entry);
for (const row of rows) copy(row.output, `${staging}/${row.entry}`);
const closure = runOriginalClosure(rows);
const verifierResults = [runVerifier(currentVerifier, currentVerifierSha, 'current'), runVerifier(historicalVerifier, historicalVerifierSha, 'historical')];

const classes = rows.map(row => ({
  entry: row.entry, owner: row.owner, pipeline: 'ordinary', original_class_sha256: row.originalSha256, original_class_bytes: row.originalBytes,
  source: {path: row.source, sha256: row.sourceSha256}, compiler_output: row.outputRef,
  original_owner_closure: [row.entry], emitted_owner_closure: [row.entry],
  strict_reports: {current: verifierResults[0].report, historical: verifierResults[1].report},
  worker_results: row.entry.includes('/evnt/') ? ['decompiled/agent45-wave3/07-event-payload-batch/result.json'] : row.entry.includes('ModBossbar') || row.entry.includes('MessageOrBuilder') || row.entry.includes('LoadTabLogos') ? ['decompiled/agent45-wave3/17-chat-text-batch/result.json'] : ['decompiled/agent45-wave3/25-module-event-batch/result.json']
}));
write(`${review}/accepted-classes.json`, {schema: 'coordinator-reviewed-source-unit-manifest-v1', status: 'QUALIFIED_REVIEW_COMPLETE_PENDING_APPEND', policy, original_jar_sha256: jarSha, current_verifier_source_sha256: currentVerifierSha, historical_verifier_source_sha256: historicalVerifierSha, new_ordinary: 23, new_adapted: 0, new_union: 23, complete_source_units: 23, classes});
write(`${review}/coordinator-checks.json`, {schema: 'coordinator-wave3-review-23-v1', status: 'PASS', before: latest.current, projection: {ordinary: 359, adapted: 346, union: 705}, inventory_checks: inventoryChecks, original_jar: ref('lunar-original.jar'), head020: ref('decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json'), selected_entries: 23, singleton_closures: 23, original_closure_check: ref(`${review}/original-closure-check.json`), disjoint_admission_entries: true, disjoint_admission_owners: true, reservation_reconciliation: {historical_v9: {path: v9Path, ...ref(v9Path), overlaps: historicalReservationOverlaps}, snapshot_v11: {path: v11Path, ...ref(v11Path), overlaps: v11ReservationOverlaps, baseline: v11.baseline}, note: 'One Task17 ModBossbar entry appears in the older v9 reservation snapshot. It is absent from the v11 unadmitted/reserved sets and current admissions-020/head020; retained as historical provenance and reconciled rather than hidden.'}, verifier_results: verifierResults, coordinator_compiler_replays: 0, coordinator_strict_replays: 2, target_executions: 0, runtime_proof: false});
write(`${review}/AUDIT.md`, `# Coordinator review — wave3 Tasks 07 + 17 + 25\n\nStatus: **PASS; pending append-only admission**.\n\nThis review independently checked 23 ordinary singleton owner closures from Tasks 07, 17 and 25 against the unchanged original JAR, admissions-020/head020, reservation snapshots, worker inventories and worker evidence. Task17's ModBossbar entry appears in the older v9 reservation snapshot; it is absent from the v11 snapshot's reserved/unadmitted sets and from current admissions-020/head020. The historical reservation is retained in the machine-readable reconciliation. The coordinator staged existing emitted classfiles without recompiling them. The current and historical unchanged strict verifiers were then run over the combined 23-entry staging directory: both selected 23, matched 23, mismatched 0, unresolved 0, with target execution false.\n\nThe result is structural evidence only. It does not prove source-text identity, JVM verification, dependency resolution, runtime activation, native behavior or whole-client readiness. No worker tree was modified.\n`);
const ownedFiles = [...walk(review).map(p => `${review}/${p}`), ...walk(build).map(p => `${build}/${p}`)];
const inventoryRows = ownedFiles.filter(p => p !== `${review}/inventory.json`).map(p => ref(p));
write(`${review}/inventory.json`, {schema: 'coordinator-wave3-review-seal-v1', files: inventoryRows, fileCount: inventoryRows.length, totalBytes: inventoryRows.reduce((n, row) => n + row.bytes, 0)});
const seal = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs')).verifySeal(root, `${review}/inventory.json`, [review, build]);
console.log(JSON.stringify({status: 'REVIEW_COMPLETE', before: latest.current, projection: {ordinary: 359, adapted: 346, union: 705}, selected: 23, current: verifierResults[0], historical: verifierResults[1], seal: {files: seal.files, bytes: seal.bytes}}));
