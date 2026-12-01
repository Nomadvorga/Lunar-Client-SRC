'use strict';
const fs = require('node:fs'), path = require('node:path'), crypto = require('node:crypto');
const assert = require('node:assert/strict'), cp = require('node:child_process');
const root = path.resolve(__dirname, '../../../..');
const base = path.relative(root, __dirname).replace(/\\/g, '/');
const ledger = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const previous = `${ledger}/admissions-019.json`, output = `${ledger}/admissions-020.json`;
const w47 = 'decompiled/agent45-wave2/47-coordinates-time-audit';
const w48 = 'decompiled/agent45-wave2/48-numeric-setting-audit';
const w49 = 'decompiled/agent45-wave2/49-migration-audit';
const abs = p => path.resolve(root, p);
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b = read(p); return {path: p, bytes: b.length, sha256: hash(b)}; };
const write = (p, v) => fs.writeFileSync(abs(p), typeof v === 'string' ? v : JSON.stringify(v, null, 2) + '\n', {flag: 'wx'});
const {verifySeal} = require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows = require(abs(`${ledger}/admission-rows.cjs`));
const checked = new Set(), seen = new Set();
function inspect(v) {
  if (!v || typeof v !== 'object') return;
  if (typeof v.path === 'string' && /^[0-9a-f]{64}$/.test(v.sha256 || '')) {
    const actual = ref(v.path); assert.equal(actual.sha256, v.sha256, v.path);
    if (v.bytes !== undefined) assert.equal(actual.bytes, v.bytes, v.path);
    checked.add(`${v.path}:${v.sha256}`);
  }
  for (const child of Object.values(v)) if (child && typeof child === 'object') inspect(child);
}
function add(rows) {
  assert(Array.isArray(rows));
  for (const r of rows) { assert(r.entry.endsWith('.class')); assert(!seen.has(r.entry), `Duplicate ${r.entry}`); seen.add(r.entry); }
}
function chain(p) {
  const a = json(p);
  if (a.previous) {
    inspect(a.previous); const prior = chain(a.previous.path); inspect(a.contribution);
    const rows = admissionRows(json(a.contribution.path)); assert.equal(rows.length, a.contribution.new_union); add(rows);
    assert.equal(a.current.ordinary, prior.ordinary + a.contribution.new_ordinary);
    assert.equal(a.current.adapted, prior.adapted + a.contribution.new_adapted);
  } else {
    inspect(a.baseline); add(json(a.baseline.path).classes);
    for (const c of a.contributions) { inspect(c); add(admissionRows(json(c.path))); }
  }
  assert.equal(seen.size, a.current.union); assert.equal(a.current.ordinary + a.current.adapted, a.current.union);
  return a.current;
}
assert(!fs.existsSync(abs(output)), 'Admission already exists');
assert.equal(fs.readdirSync(abs(ledger)).filter(p => /^admissions-\d+\.json$/.test(p)).sort().at(-1), 'admissions-019.json');
const before = chain(previous); assert.deepEqual(before, {ordinary: 336, adapted: 341, union: 677});
const jar = ref('lunar-original.jar');
assert.equal(jar.sha256, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const mode = process.argv[2] || 'review'; assert(['review', 'admit'].includes(mode));
const r47 = json(`${w47}/result.json`), r48 = json(`${w48}/result.json`), r49 = json(`${w49}/result.json`);
assert.equal(r47.status, 'RECOMMEND_TWO_ADAPTED_SINGLETONS_NO_ADMISSION');
assert.equal(r48.status, 'INDEPENDENT_ADAPTED_STRUCTURAL_MATCH');
assert.equal(r49.status, 'INDEPENDENT_AUDIT_PASS_RECOMMEND_2_ADAPTED');
assert.deepEqual([r47.recommendation.adapted, r48.recommendation.adapted, r49.recommendation.adapted], [2, 1, 2]);

// Task47 declares two seal-metadata exclusions. Make a coordinator-owned full
// inventory including BOTH metadata files, then use the unchanged strict checker.
const i47 = json(`${w47}/inventory.json`), s47 = json(`${w47}/SEAL.json`);
assert.deepEqual(i47.exclusions.slice().sort(), [`${w47}/SEAL.json`, `${w47}/inventory.json`].sort());
inspect(s47); assert.equal(i47.files.length, 218);
const complete47 = {schema: 'coordinator-complete-upstream-inventory-v1', files: [...i47.files, ref(`${w47}/inventory.json`), ref(`${w47}/SEAL.json`)]};
const full47Path = `${base}/upstream47-complete-inventory.json`;
if (mode === 'review') write(full47Path, complete47); else assert.deepEqual(json(full47Path), complete47);
const seals = [
  verifySeal(root, full47Path, r47.owned_roots),
  verifySeal(root, `${w48}/inventory.json`, r48.constraints.writesConfinedTo),
  verifySeal(root, `${w49}/inventory.json`, r49.owned_paths)
];
inspect(r47); inspect(r48); inspect(r49);
const lineage = json(r47.lineage.path), compiles = json(r47.compiler_reproduction.path).results;
const adapters = json(r47.adapter_reproduction.path);
inspect(lineage); inspect(compiles); inspect(adapters);
assert.equal(lineage.selected_implementations_on_target_classpath, false);
assert.equal(lineage.supplier_identities_recommended, 0);
assert.equal(adapters.original_code_or_frames_passed_to_adapters, false);
for (const [key, src] of Object.entries(lineage.sources)) {
  let text = read(src.navigation.path).toString('utf8');
  for (const repair of src.repairs || []) {
    assert.equal(text.split(repair.old).length - 1, 1); text = text.replace(repair.old, repair.replacement);
  }
  assert.equal(hash(Buffer.from(text)), src.compiler.sha256, key);
  assert.equal(src.compiler.sha256, src.audit_copy.sha256);
}
const bindings48 = json(`${w48}/evidence/full-closure-stage-bindings.json`); inspect(bindings48);
assert.equal(bindings48.status, 'PASS'); assert.deepEqual(bindings48.extraEmittedOrFilteredClasses, []);
const stage48 = name => { const s = bindings48.stages.find(s => s.stage === name); assert.equal(s.entries.length, 1); return s.entries[0]; };
const source48 = json(`${w48}/inventory.json`).files.find(f => f.path.endsWith('.java') && f.sha256 === r48.hashes.finalSource);
assert(source48, 'Missing final numeric compiler source'); inspect(source48);
const sourceRepairs49 = json(`${w49}/source-repairs.json`);
for (const c of r49.candidates) {
  let text = read(c.raw_navigation_source.path).toString('utf8');
  for (const repair of sourceRepairs49.repairs.filter(r => r.slot === c.slot)) {
    assert.equal(text.split(repair.old).length - 1, 1); text = text.replace(repair.old, repair.replacement);
  }
  assert.equal(hash(Buffer.from(text)), c.source.sha256); inspect(c.source);
}
const classes = r47.recommended.map(c => {
  const raw = compiles.find(x => x.key === c.key && x.stage === 'raw');
  assert.equal(raw.compiler_exit, 0); assert.equal(raw.emitted.length, 1);
  return {entry: c.entry, owner: c.owner, pipeline: 'adapted', original_class_sha256: c.original.sha256, original_class_bytes: c.original.bytes,
    source: lineage.sources[c.key].audit_copy, raw_compiler_output: raw.emitted[0], frame_predecessor: c.frame_predecessor, adapted_output: c.final,
    adapters: c.key === 'time' ? ['RestoreSyntheticMethodNames/exact witnessed private synthetic mapping', 'PruneDeadFrameLocals/uniform-compact-v1'] : ['PruneDeadFrameLocals/uniform-compact-v1'],
    original_owner_closure: [c.entry], emitted_owner_closure: [c.entry],
    strict_reports: Object.fromEntries(c.strict.map(s => [s.verifier, s.report])), byte_audit: c.nonframe_audit, independent_audit: ref(`${w47}/result.json`)};
});
classes.push({entry: `${r48.selection.owner}.class`, owner: r48.selection.owner, pipeline: 'adapted',
  original_class_sha256: r48.hashes.originalClass, original_class_bytes: stage48('original').bytes,
  source: source48, raw_compiler_output: stage48('repaired03Jdk17Raw'), frame_predecessor: stage48('identityRestored'), adapted_output: stage48('final'),
  adapters: ['CompilationNamespaceView/candidate inverse', 'Task10MethodView/three witnessed numeric identity rules including bridge access', 'PruneDeadFrameLocals/uniform-compact-v1'],
  original_owner_closure: r48.selection.originalClosure, emitted_owner_closure: bindings48.originalSourceUnitClosure,
  strict_reports: Object.fromEntries(r48.verifiers.map(v => [v.sha256.startsWith('89cd') ? 'current' : 'historical', ref(`${w48}/${v.report}`)])),
  byte_audit: ref(`${w48}/${r48.adaptations.frameAudit}`), independent_audit: ref(`${w48}/result.json`)});
for (const c of r49.candidates) classes.push({entry: c.entry, owner: c.owner, pipeline: 'adapted', slot: c.slot,
  original_class_sha256: c.original.sha256, original_class_bytes: c.original.bytes, source: c.source,
  raw_compiler_output: c.raw_compiler_output, frame_predecessor: c.raw_compiler_output, adapted_output: c.candidate,
  adapters: ['PruneDeadFrameLocals/uniform-compact-v1'], original_owner_closure: c.complete_original_owner_closure,
  emitted_owner_closure: c.complete_emitted_owner_closure,
  strict_reports: Object.fromEntries(Object.entries(c.strict).map(([k, v]) => [k, ref(v.report)])), byte_audit: ref(c.byte_audit), independent_audit: ref(`${w49}/result.json`)});
assert.equal(classes.length, 5); assert.equal(new Set(classes.map(c => c.entry)).size, 5);
const priorOwners = new Set([...seen].map(e => e.replace(/\.class$/, '').split('$')[0]));
for (const c of classes) {
  assert(!seen.has(c.entry), `Admitted overlap ${c.entry}`); assert(!priorOwners.has(c.owner), `Owner overlap ${c.owner}`);
  assert.deepEqual(c.original_owner_closure, [c.entry]); assert.deepEqual(c.emitted_owner_closure, [c.entry]); inspect(c);
  for (const p of [c.raw_compiler_output.path, c.frame_predecessor.path, c.adapted_output.path]) assert.equal(read(p).readUInt32BE(0), 0xcafebabe);
  const b = json(c.byte_audit.path);
  assert.equal(b.status, 'PASS'); assert.equal(b.all_nonframe_bytes_preserved, true); assert.equal(b.constant_pool_byte_identical, true);
  assert.equal(b.before_class_sha256, c.frame_predecessor.sha256); assert.equal(b.after_class_sha256, c.adapted_output.sha256);
  assert(b.methods.every(m => m.code_bytes_unchanged));
}
const policy = 'resolved-class-structure-v1';
const currentVerifier = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const oracle = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
assert.equal(ref('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java').sha256, currentVerifier);
assert.equal(ref(r47.verifiers.historical.path).sha256, oracle);
for (const [version, expected] of [['current', currentVerifier], ['historical', oracle]]) {
  assert.equal(r47.verifiers[version].sha256, expected); assert.equal(r49.verifiers[version].sha256, expected);
  inspect(r49.verifiers[version]); assert(r48.verifiers.some(v => v.sha256 === expected && v.unchanged));
  for (const c of classes) {
    const report = json(c.strict_reports[version].path);
    assert.equal(report.policy, policy); assert.equal(report.original_jar_sha256, jar.sha256);
    assert.equal(report.selected_scope_matches, true); assert.equal(report.target_classes_loaded_or_executed, false);
    assert.deepEqual([report.selected, report.matched, report.mismatched, report.unresolved, report.original_missing], [report.results.length, report.results.length, 0, 0, 0]);
    assert.deepEqual(report.errors, []);
    const row = report.results.find(r => r.entry === c.entry); assert(row); assert.equal(row.status, 'MATCH');
    assert.equal(row.original_sha256, c.original_class_sha256); assert.equal(row.recompiled_sha256, c.adapted_output.sha256); assert.deepEqual(row.differences, []);
  }
}
const counts = {ordinary: before.ordinary, adapted: before.adapted + 5, union: before.union + 5};
assert.deepEqual(counts, {ordinary: 336, adapted: 346, union: 682});
const qualifications = [
  'Five adapted complete singleton source units only; zero ordinary identities and zero dependency suppliers counted.',
  'Source repairs, genuine dependency slices, lookup filtering and numeric compiler declaration views retain their exact independent-audit qualifications.',
  'Time synthetic naming and numeric namespace/method/access identity restoration are explicit candidate adaptations; nonframe-byte preservation applies to each final frame pass only.',
  'Candidate-derived uniform frame pruning reproduces both unchanged structural verifiers without original body/frame copying; full JVM type-flow and reference verification are not proven.',
  'Historical raw/control compiler and strict failures remain immutable. Audit snapshots at668 are freshly reconciled with677 before this coordinator append.',
  'Original source text, original class byte identity, runtime equivalence, module completion, standalone buildability and whole-client readiness are not proven.',
  'Input timing, earlier controller revisions and missing historical checksum limits remain as disclosed in the three pinned independent reports.'
];
const auditorMeasurements = {audit47: r47.counts, audit48: r48.receipts, audit49: r49.measurements};
if (mode === 'review') {
  const owners = classes.map(c => c.owner);
  const command = `$ErrorActionPreference='Stop'\nAdd-Type -AssemblyName System.IO.Compression.FileSystem\n$rootOwners=[System.Collections.Generic.HashSet[string]]::new([System.StringComparer]::Ordinal)\n${owners.map(o => `[void]$rootOwners.Add('${o}')`).join('\n')}\n$rootZip=[System.IO.Compression.ZipFile]::OpenRead('${abs('lunar-original.jar').replace(/'/g, "''")}')\ntry {\n$rootRows=@();$rootCount=0\nforeach($rootEntry in $rootZip.Entries){if(!$rootEntry.FullName.EndsWith('.class')){continue};$rootCount++;$rootOwner=$rootEntry.FullName.Split([char]36)[0] -replace '\\.class$','';if(!$rootOwners.Contains($rootOwner)){continue};$rootStream=$rootEntry.Open();$rootHasher=[System.Security.Cryptography.SHA256]::Create();try{$rootDigest=[Convert]::ToHexString($rootHasher.ComputeHash($rootStream)).ToLowerInvariant()}finally{$rootHasher.Dispose();$rootStream.Dispose()};$rootRows+=@{entry=$rootEntry.FullName;bytes=$rootEntry.Length;sha256=$rootDigest}}\n@{class_entries=$rootCount;rows=@($rootRows)}|ConvertTo-Json -Depth 8 -Compress\n}finally{$rootZip.Dispose()}\n`;
  write(`${base}/original-closure-check.ps1`, command);
  const started = new Date().toISOString();
  const p = cp.spawnSync('pwsh.exe', ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(`${base}/original-closure-check.ps1`)], {cwd: root, encoding: 'utf8', timeout: 60000, maxBuffer: 4 * 1024 * 1024});
  write(`${base}/original-closure-check.receipt.json`, {executable: 'pwsh.exe', arguments: ['-NoLogo', '-NoProfile', '-NonInteractive', '-File', abs(`${base}/original-closure-check.ps1`)], started, ended: new Date().toISOString(), status: p.status, signal: p.signal, error: p.error?.message || null});
  write(`${base}/original-closure-check.stdout.txt`, p.stdout || ''); write(`${base}/original-closure-check.stderr.txt`, p.stderr || '');
  assert.equal(p.status, 0, p.stderr || p.error?.message);
  const closure = JSON.parse(p.stdout.trim()); assert.equal(closure.class_entries, 17432);
  assert.deepEqual(closure.rows.map(r => r.entry).sort(), classes.map(c => c.entry).sort());
  for (const row of closure.rows) { const c = classes.find(c => c.entry === row.entry); assert.equal(row.sha256, c.original_class_sha256); assert.equal(row.bytes, c.original_class_bytes); }
  write(`${base}/original-closure-check.json`, closure);
  write(`${base}/accepted-classes.json`, {schema: 'coordinator-reviewed-source-unit-manifest-v1', status: 'QUALIFIED_REVIEW_COMPLETE_PENDING_APPEND', policy, original_jar_sha256: jar.sha256, oracle_source_sha256: oracle, verifier_source_sha256: currentVerifier, new_ordinary: 0, new_adapted: 5, new_union: 5, complete_source_units: 5, original_closure_check: ref(`${base}/original-closure-check.json`), independent_reviews: [w47, w48, w49].map(w => ({result: ref(`${w}/result.json`), report: ref(`${w}/REPORT.md`), inventory: ref(`${w}/inventory.json`)})), classes, qualifications});
  write(`${base}/coordinator-checks.json`, {status: 'PASS', before, projection: counts, upstream_seals: seals, pinned_evidence_references: checked.size, selected_entries: classes.map(c => c.entry), original_entry_rehashes: 5, original_singleton_closures: 5, frame_byte_audits_reviewed: 5, final_match_identities_per_unchanged_verifier: 5, coordinator_compiler_replays: 0, coordinator_strict_replays: 0, independent_auditor_measurements: auditorMeasurements, qualifications});
  console.log(JSON.stringify({status: 'REVIEW_COMPLETE', before, projection: counts, sealed_files: seals.map(s => s.files), references: checked.size}));
} else {
  const acceptedPath = `${base}/accepted-classes.json`, accepted = json(acceptedPath), checksPath = `${base}/coordinator-checks.json`, auditPath = `${base}/AUDIT.md`;
  inspect(accepted); assert.deepEqual(accepted.classes, classes); assert.equal(json(checksPath).status, 'PASS'); assert(read(auditPath).length > 1000);
  add(accepted.classes); assert.equal(seen.size, counts.union);
  const inventory = `${base}/inventory.json`; assert(!fs.existsSync(abs(inventory)), 'Review already sealed');
  const walk = p => fs.readdirSync(abs(p), {withFileTypes: true}).sort((a, b) => a.name.localeCompare(b.name)).flatMap(d => d.isDirectory() ? walk(`${p}/${d.name}`) : [`${p}/${d.name}`]);
  const files = walk(base).map(ref); write(inventory, {schema: 'coordinator-adapted-review-seal-v1', files, fileCount: files.length, totalBytes: files.reduce((n, f) => n + f.bytes, 0)});
  const ownSeal = verifySeal(root, inventory, [base]);
  write(output, {schema: 'append-only-recovery-admission-v1', status: 'ADMITTED_WITH_PRESERVED_QUALIFICATIONS', previous: {...ref(previous), ...before}, contribution: {scope: 'agent45-wave2/coordinator-helpers-and-migrations-batch01', ...ref(acceptedPath), new_ordinary: 0, new_adapted: 5, new_union: 5, complete_source_units: 5, duplicate_identities: []}, coordinator_checks: {seals: [...seals, ownSeal], pinned_evidence_references: checked.size, disjoint_union: true, independent_original_entry_rehashes: 5, proof_review: {...ref(auditPath), checks: ref(checksPath), independent_results: [w47, w48, w49].map(w => ref(`${w}/result.json`))}, compiler_invocations_replayed: 0, strict_verifier_invocations_replayed: 0, independent_auditor_measurements: auditorMeasurements, adapted_match_identities_per_unchanged_verifier: 5, final_frame_byte_audits_reviewed: 5, target_executions: 0}, current: counts, main_jar_classes: 17432, whole_client_readiness: 'UNKNOWN', qualifications});
  assert.deepEqual(json(output).current, counts); verifySeal(root, inventory, [base]);
  console.log(JSON.stringify({status: 'ADMITTED', output, current: counts, references: checked.size, coordinator_compiler_replays: 0, coordinator_strict_replays: 0}));
}
