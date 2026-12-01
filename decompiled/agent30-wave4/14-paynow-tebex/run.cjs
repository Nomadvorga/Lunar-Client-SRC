'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');

const TASK = path.resolve(__dirname);
const ROOT = path.resolve(TASK, '..', '..', '..');
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const ORIGINAL = path.join(ROOT, 'lunar-original.jar');
const CURRENT_VERIFIER = path.join(ROOT, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const HISTORICAL_VERIFIER = path.join(ROOT, 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java');
const ADMISSIONS_HEAD = path.join(ROOT, 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json');
const V9_ADMISSIONS = path.join(ROOT, 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
const RESERVATION = path.join(ROOT, 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json');
const API_ZERO_RESULT = path.join(ROOT, 'decompiled/roundtrip-candidates/apollo-api-extensions-v11/accepted-classes.json');

const selected = [
  'com/lunarclient/apollo/paynow/v1/OpenPayNowEmbeddedCheckoutMessageOrBuilder',
  'com/lunarclient/apollo/tebex/v1/OpenTebexEmbeddedCheckoutMessageOrBuilder'
];
const entries = selected.map(owner => owner + '.class');
const sourceRoots = {
  raw: path.join(ROOT, 'decompiled/render-complete/raw'),
  readable: path.join(ROOT, 'decompiled/render-complete/readable')
};

const dirs = [
  'commands', 'evidence', 'evidence/original-static', 'evidence/dependencies',
  'evidence/empty-sourcepath', 'sources/cfr', 'build/classes', 'build/control-tampered'
];
for (const dir of dirs) fs.mkdirSync(path.join(TASK, dir), {recursive: true});

function rel(file) { return path.relative(ROOT, file).replace(/\\/g, '/'); }
function taskRel(file) { return path.relative(TASK, file).replace(/\\/g, '/'); }
function shaBytes(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function shaFile(file) { return shaBytes(fs.readFileSync(file)); }
function fileBytes(file) { return fs.statSync(file).size; }
function write(file, data) {
  const target = path.isAbsolute(file) ? file : path.join(TASK, file);
  fs.mkdirSync(path.dirname(target), {recursive: true});
  fs.writeFileSync(target, data);
}
function saveJson(file, value) { write(file, JSON.stringify(value, null, 2) + '\n'); }
function pin(file) {
  const target = path.isAbsolute(file) ? file : path.join(ROOT, file);
  return {path: rel(target), bytes: fileBytes(target), sha256: shaFile(target)};
}
function taskPin(file) {
  const target = path.isAbsolute(file) ? file : path.join(TASK, file);
  return {path: rel(target), bytes: fileBytes(target), sha256: shaFile(target)};
}
function assert(condition, message) {
  if (!condition) throw new Error(message);
}
function run(name, executable, args, cwd = ROOT) {
  const result = cp.spawnSync(executable, args, {
    cwd,
    encoding: 'utf8',
    windowsHide: true,
    maxBuffer: 256 * 1024 * 1024
  });
  const stdout = result.stdout || '';
  const stderr = result.stderr || '';
  write(`commands/${name}.stdout.log`, stdout);
  write(`commands/${name}.stderr.log`, stderr);
  const receipt = {
    schema: 'actual-command-receipt-v1',
    name,
    executable,
    executable_sha256: fs.existsSync(executable) ? shaFile(executable) : null,
    args,
    cwd: path.resolve(cwd),
    exit_code: result.status === null ? 1 : result.status,
    process_error: result.error ? String(result.error.message || result.error) : null,
    signal: result.signal || null,
    stdout_path: rel(path.join(TASK, `commands/${name}.stdout.log`)),
    stderr_path: rel(path.join(TASK, `commands/${name}.stderr.log`)),
    stdout_sha256: shaBytes(stdout),
    stderr_sha256: shaBytes(stderr)
  };
  saveJson(`commands/${name}.json`, receipt);
  receipt._stdout = stdout;
  receipt._stderr = stderr;
  return receipt;
}
function walkFiles(dir) {
  if (!fs.existsSync(dir)) return [];
  const result = [];
  for (const item of fs.readdirSync(dir, {withFileTypes: true})) {
    const file = path.join(dir, item.name);
    if (item.isDirectory()) result.push(...walkFiles(file));
    else if (item.isFile()) result.push(file);
  }
  return result;
}
function sourceFor(owner, root) { return path.join(root, owner + '.java'); }
function copySource(owner) {
  const raw = sourceFor(owner, sourceRoots.raw);
  const readable = sourceFor(owner, sourceRoots.readable);
  assert(fs.existsSync(raw) && fs.existsSync(readable), `missing raw/readable source for ${owner}`);
  const target = path.join(TASK, 'sources/cfr', owner + '.java');
  fs.mkdirSync(path.dirname(target), {recursive: true});
  fs.copyFileSync(raw, target);
  return {
    owner,
    raw: pin(raw),
    readable: pin(readable),
    compiler_input: taskPin(target),
    byte_identical_raw_readable: shaFile(raw) === shaFile(readable),
    expected_entries: [owner + '.class'],
    complete_original_owner: true,
    classification: 'ordinary'
  };
}
function manifestEntries(manifest) {
  // Sealed manifests sometimes expose aliases of the same inventory under several
  // keys; the canonical first populated collection is the owner list.
  for (const key of ['classes', 'accepted', 'entries', 'rows', 'ordinary', 'adapted']) {
    if (!Array.isArray(manifest[key])) continue;
    return manifest[key].map(row => typeof row === 'string' ? row : row && row.entry)
      .filter(entry => typeof entry === 'string' && entry.endsWith('.class'));
  }
  return [];
}
function reconstructAdmissions() {
  const chain = [];
  const all = new Map();
  function addManifest(manifestPath, expectedHash, label) {
    const target = path.join(ROOT, manifestPath);
    const bytes = fs.readFileSync(target);
    if (expectedHash) assert(shaBytes(bytes) === expectedHash, `contribution hash mismatch: ${rel(target)}`);
    const manifest = JSON.parse(bytes.toString('utf8'));
    const manifestSeen = new Set();
    for (const entry of manifestEntries(manifest)) {
      assert(!manifestSeen.has(entry), `duplicate identity inside contribution ${rel(target)}: ${entry}`);
      manifestSeen.add(entry);
      assert(!all.has(entry), `duplicate admission entry: ${entry}`);
      all.set(entry, {entry, admission: label, contribution: rel(target)});
    }
  }

  // The v9 head is an aggregate checkpoint: begin with its pinned 502-class
  // cycle-v8 baseline, then replay its listed contribution manifests in order.
  const v9 = JSON.parse(fs.readFileSync(V9_ADMISSIONS, 'utf8'));
  const baselinePath = path.join(ROOT, v9.baseline.path);
  const baselineBytes = fs.readFileSync(baselinePath);
  assert(shaBytes(baselineBytes) === v9.baseline.sha256, 'v9 baseline hash mismatch');
  const baseline = JSON.parse(baselineBytes.toString('utf8'));
  for (const row of baseline.classes || []) {
    assert(row && typeof row.entry === 'string' && row.entry.endsWith('.class'), 'invalid baseline class row');
    assert(!all.has(row.entry), `duplicate baseline identity: ${row.entry}`);
    all.set(row.entry, {entry: row.entry, admission: rel(V9_ADMISSIONS), contribution: rel(baselinePath)});
  }
  assert(all.size === 502, `expected cycle-v8 baseline 502, found ${all.size}`);
  chain.push({path: rel(V9_ADMISSIONS), sha256: shaFile(V9_ADMISSIONS), kind: 'aggregate-v9-head'});
  for (const contribution of v9.contributions || []) addManifest(contribution.path, null, rel(V9_ADMISSIONS));
  assert(all.size === 598 && v9.current.union === 598, `v9 checkpoint mismatch: reconstructed ${all.size}`);

  for (let index = 1; index <= 21; index++) {
    const file = path.join(ROOT, `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(index).padStart(3, '0')}.json`);
    const admission = JSON.parse(fs.readFileSync(file, 'utf8'));
    if (admission.previous && admission.previous.path && fs.existsSync(path.join(ROOT, admission.previous.path))) {
      assert(shaFile(path.join(ROOT, admission.previous.path)) === admission.previous.sha256, `previous admission hash mismatch at ${rel(file)}`);
    }
    assert(admission.contribution && admission.contribution.path, `missing contribution in ${rel(file)}`);
    addManifest(admission.contribution.path, admission.contribution.sha256, rel(file));
    assert(admission.current && admission.current.union === all.size, `admission count mismatch at ${rel(file)}: ${all.size}`);
    chain.push({path: rel(file), sha256: shaFile(file), kind: 'append-only-admission', current_union: admission.current.union});
  }
  return {chain, entries: [...all.values()].sort((a, b) => a.entry.localeCompare(b.entry))};
}
function originalClasses(listReceipt) {
  return listReceipt._stdout.split(/\r?\n/).filter(Boolean).filter(name => name.endsWith('.class')).sort();
}

// Pin immutable inputs and reconcile the exact 705-class baseline before any target compilation.
const admission = reconstructAdmissions();
assert(admission.entries.length === 705, `expected 705 admitted identities, found ${admission.entries.length}`);
const admitted = new Set(admission.entries.map(row => row.entry));
const reservation = JSON.parse(fs.readFileSync(RESERVATION, 'utf8'));
const reservedEntries = new Set([
  ...(reservation.admitted_entries || []).map(row => row.entry),
  ...(reservation.unadmitted_v10_proposal_entries || []).map(row => row.entry)
]);
const reservedRoots = new Set(reservation.reserved_source_owner_roots || []);
const apiZero = JSON.parse(fs.readFileSync(API_ZERO_RESULT, 'utf8'));
const apiProposalEntries = new Set(manifestEntries(apiZero));
const selectedEntries = entries;
const selectedOverlap = selectedEntries.filter(entry => admitted.has(entry) || reservedEntries.has(entry) || apiProposalEntries.has(entry));
const selectedOwnerOverlap = selected.filter(owner =>
  reservedRoots.has(owner) || [...reservedRoots].some(root => owner.startsWith(root + '$')) ||
  selectedEntries.some(entry => entry === owner + '.class' && (admitted.has(entry) || reservedEntries.has(entry)))
);
assert(selectedOverlap.length === 0, `selected entry overlaps admission/pending reservation: ${selectedOverlap}`);
assert(selectedOwnerOverlap.length === 0, `selected owner overlaps reservation: ${selectedOwnerOverlap}`);

const taskInputPins = {
  original: pin(ORIGINAL),
  current_verifier: pin(CURRENT_VERIFIER),
  historical_verifier: pin(HISTORICAL_VERIFIER),
  admissions_head: pin(ADMISSIONS_HEAD),
  v9_admissions_head: pin(V9_ADMISSIONS),
  reservation: pin(RESERVATION),
  api_zero_result: pin(API_ZERO_RESULT),
  wave4_readme: pin(path.join(ROOT, 'decompiled/agent30-wave4/README.md')),
  task_spec: pin(path.join(ROOT, 'decompiled/agent30-wave4/tasks.json')),
  jdk_java: pin(path.join(JDK, 'bin/java.exe')),
  jdk_javac: pin(path.join(JDK, 'bin/javac.exe')),
  jdk_jar: pin(path.join(JDK, 'bin/jar.exe'))
};
saveJson('evidence/input-pins-before.json', {
  schema: 'pre-use-protected-input-pins-v1',
  files: Object.values(taskInputPins),
  admission_baseline: {head: rel(ADMISSIONS_HEAD), ordinary: 359, adapted: 346, union: 705},
  reconstructed_admission_chain: admission.chain,
  admitted_count: admitted.size,
  pending_reservation_entry_count: reservedEntries.size,
  pending_api_proposal_entry_count: apiProposalEntries.size,
  selected_entries: selectedEntries,
  selected_entry_overlap: selectedOverlap,
  selected_owner_overlap: selectedOwnerOverlap
});
saveJson('evidence/eligibility.json', {
  schema: 'bounded-wave4-eligibility-v1',
  scope: ['com/lunarclient/apollo/paynow', 'com/lunarclient/apollo/tebex'],
  admission_head: rel(ADMISSIONS_HEAD),
  baseline_union: 705,
  selected_owners: selected,
  selected_entries: selectedEntries,
  selected_entry_overlap: selectedOverlap,
  selected_owner_overlap: selectedOwnerOverlap,
  task41_candidates: selected.map(owner => ({
    owner,
    prior_history: [],
    discovery: 'decompiled/agent45-wave2/41-dependency-frontier/discovery.json'
  })),
  historical_screening: {
    direct_selected_output: false,
    rationale: 'Historical render-resource/network strict reports retain these entries as original-only; dependency archives retain them as nonselected inputs. No selected compiler output or direct owner attempt was found.',
    evidence: [
      'decompiled/roundtrip-candidates/render-resource-v9/evidence/selection.json',
      'decompiled/roundtrip-candidates/render-resource-v9/evidence/h1-raw-strict-full.json',
      'decompiled/roundtrip-candidates/render-resource-v10/evidence/selection.json',
      'decompiled/roundtrip-candidates/render-resource-v10/evidence/h1-raw-strict-full.json',
      'decompiled/roundtrip-candidates/network-rules-v7/evidence/trial-02-raw-strict-selected.json',
      'decompiled/roundtrip-candidates/network-rules-v8/evidence/trial-01-raw-strict-selected.json'
    ]
  }
});

const sourceUnits = selected.map(copySource);

// Obtain the complete original class-entry list through the pinned JDK jar tool.
const jarList = run('001-jar-list', path.join(JDK, 'bin/jar.exe'), ['tf', ORIGINAL]);
assert(jarList.exit_code === 0, 'original JAR listing failed');
const allOriginalEntries = originalClasses(jarList);
assert(allOriginalEntries.length === 17432, `unexpected original class count ${allOriginalEntries.length}`);
write('evidence/original-class-entries.txt', allOriginalEntries.join('\n') + '\n');

const originalClosures = [];
for (const owner of selected) {
  const closure = allOriginalEntries.filter(entry => entry === owner + '.class' || entry.startsWith(owner + '$'));
  assert(closure.length === 1, `expected singleton original closure for ${owner}, got ${closure.length}`);
  const extractionDir = path.join(TASK, 'evidence/original-static');
  const extract = run(`002-extract-${owner.replace(/\//g, '_')}`, path.join(JDK, 'bin/jar.exe'), ['xf', ORIGINAL, owner + '.class'], extractionDir);
  const extracted = path.join(extractionDir, owner + '.class');
  assert(extract.exit_code === 0 && fs.existsSync(extracted), `original extraction failed for ${owner}`);
  originalClosures.push({
    owner,
    original_closure: closure,
    original_owner_closure_complete: true,
    original: taskPin(extracted),
    original_class_sha256: shaFile(extracted),
    extraction_receipt: taskRel(path.join(TASK, `commands/${extract.name}.json`))
  });
}
assert(originalClosures.every(row => row.original_class_sha256 === ({
  'com/lunarclient/apollo/paynow/v1/OpenPayNowEmbeddedCheckoutMessageOrBuilder': '30759c0009e0c100368de9f938f600489cfff2f81dc441540754437ac1571376',
  'com/lunarclient/apollo/tebex/v1/OpenTebexEmbeddedCheckoutMessageOrBuilder': 'c01f43f86c94a4474b4a85c29934d2ecd981d54c2e7b6d3910f93e2321d624f5'
}[row.owner])), 'original class hash does not agree with the pinned discovery evidence');
saveJson('evidence/original-closures.json', {
  schema: 'complete-original-owner-closures-v1',
  original_jar: taskInputPins.original,
  original_class_count: allOriginalEntries.length,
  owners: originalClosures
});

// Supply only genuine protobuf dependencies extracted from the original JAR; selected owners are excluded.
const supplier = path.join(TASK, 'evidence/dependencies/protobuf-supplier');
fs.mkdirSync(supplier, {recursive: true});
const supplierEntries = allOriginalEntries.filter(entry => entry.startsWith('com/google/protobuf/') && !entries.includes(entry));
const supplierExtractionReceipts = [];
for (let offset = 0; offset < supplierEntries.length; offset += 32) {
  const batch = supplierEntries.slice(offset, offset + 32);
  const batchNumber = String(Math.floor(offset / 32) + 1).padStart(2, '0');
  const receipt = run(`003-extract-protobuf-supplier-batch-${batchNumber}`, path.join(JDK, 'bin/jar.exe'), ['xf', ORIGINAL, ...batch], supplier);
  assert(receipt.exit_code === 0, `protobuf supplier extraction batch ${batchNumber} failed: ${receipt.process_error}`);
  supplierExtractionReceipts.push(taskPin(path.join(TASK, `commands/${receipt.name}.json`)));
}
for (const entry of entries) assert(!fs.existsSync(path.join(supplier, entry)), `selected class leaked into supplier: ${entry}`);
const supplierClasses = walkFiles(supplier).filter(file => file.endsWith('.class'));
assert(supplierClasses.length === supplierEntries.length, 'supplier class inventory differs from requested entries');
const supplierRows = supplierClasses.map(file => {
  const entry = path.relative(supplier, file).replace(/\\/g, '/');
  return {entry, path: rel(file), bytes: fileBytes(file), sha256: shaFile(file), supplier: 'lunar-original.jar'};
}).sort((a, b) => a.entry.localeCompare(b.entry));
const suppliedNames = new Set(supplierRows.map(row => row.entry));
assert(suppliedNames.size === supplierEntries.length && supplierEntries.every(entry => suppliedNames.has(entry)), 'supplier class names differ from the selected original protobuf entries');
saveJson('evidence/dependencies/supplier-classes.json', {
  schema: 'genuine-original-jar-class-supplier-inventory-v1',
  original_jar: taskInputPins.original,
  extracted_package: 'com/google/protobuf/',
  excluded_selected_entries: entries,
  classes: supplierRows
});
saveJson('evidence/dependencies/supplier-provenance.json', {
  schema: 'genuine-dependency-supplier-provenance-v1',
  source: taskInputPins.original,
  extraction_receipts: supplierExtractionReceipts,
  supplier_root: rel(supplier),
  supplied_prefixes: ['com/google/protobuf/'],
  supplier_class_count: supplierClasses.length,
  supplier_class_manifest: taskPin(path.join(TASK, 'evidence/dependencies/supplier-classes.json')),
  selected_entries_excluded: entries,
  selected_absent: entries.every(entry => !fs.existsSync(path.join(supplier, entry))),
  target_original_jar_on_compiler_classpath: false,
  sourcepath_empty: true
});

const sources = sourceUnits.map(unit => path.join(ROOT, unit.compiler_input.path));
const output = path.join(TASK, 'build/classes');
const javacArgs = [
  '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
  '-Xmaxerrs', '1000', '-sourcepath', path.join(TASK, 'evidence/empty-sourcepath'),
  '-classpath', supplier, '-d', output, ...sources
];
const javac = run('004-javac-selected', path.join(JDK, 'bin/javac.exe'), javacArgs);
assert(javac.exit_code === 0, `javac failed with exit ${javac.exit_code}`);
const emitted = walkFiles(output).filter(file => file.endsWith('.class')).map(file => rel(file).slice(rel(output).length + 1)).sort();
assert(JSON.stringify(emitted) === JSON.stringify(entries.slice().sort()), `emitted closure differs: ${emitted}`);
saveJson('evidence/compiler-result.json', {
  schema: 'isolated-javac-result-v1',
  command: taskPin(path.join(TASK, `commands/${javac.name}.json`)),
  executable: pin(path.join(JDK, 'bin/javac.exe')),
  args: javacArgs,
  sourcepath_empty: true,
  classpath_supplier: rel(supplier),
  original_jar_on_classpath: false,
  source_units: sourceUnits,
  expected_entries: entries,
  emitted_entries: emitted,
  emitted_count: emitted.length,
  compile_exit: javac.exit_code,
  classfile_target: 'Java 8 / major 52',
  target_or_native_execution: false
});

const currentOut = path.join(TASK, 'evidence/current-strict.json');
const historicalOut = path.join(TASK, 'evidence/historical-strict.json');
const current = run('005-current-strict', path.join(JDK, 'bin/java.exe'), [CURRENT_VERIFIER, '--original', ORIGINAL, '--recompiled', output, '--output', currentOut]);
const historical = run('006-historical-strict', path.join(JDK, 'bin/java.exe'), [HISTORICAL_VERIFIER, '--original', ORIGINAL, '--recompiled', output, '--output', historicalOut]);
assert(current.exit_code === 0 && historical.exit_code === 0, `strict gate failed current=${current.exit_code} historical=${historical.exit_code}`);
const currentReport = JSON.parse(fs.readFileSync(currentOut, 'utf8'));
const historicalReport = JSON.parse(fs.readFileSync(historicalOut, 'utf8'));
assert(currentReport.selected === 2 && currentReport.matched === 2 && currentReport.mismatched === 0 && currentReport.unresolved === 0, 'current strict summary is not a two-owner match');
assert(historicalReport.selected === 2 && historicalReport.matched === 2 && historicalReport.mismatched === 0 && historicalReport.unresolved === 0, 'historical strict summary is not a two-owner match');

// Fail-closed negative probes use task-owned copies only and do not alter the positive output.
const controlDir = path.join(TASK, 'build/control-tampered');
for (const entry of entries) {
  const target = path.join(controlDir, entry);
  fs.mkdirSync(path.dirname(target), {recursive: true});
  const bytes = fs.readFileSync(path.join(output, entry));
  bytes[bytes.length - 1] ^= 1;
  fs.writeFileSync(target, bytes);
}
const negativeCurrentOut = path.join(TASK, 'evidence/negative-current.json');
const negativeHistoricalOut = path.join(TASK, 'evidence/negative-historical.json');
const negativeCurrent = run('007-negative-current', path.join(JDK, 'bin/java.exe'), [CURRENT_VERIFIER, '--original', ORIGINAL, '--recompiled', controlDir, '--output', negativeCurrentOut]);
const negativeHistorical = run('008-negative-historical', path.join(JDK, 'bin/java.exe'), [HISTORICAL_VERIFIER, '--original', ORIGINAL, '--recompiled', controlDir, '--output', negativeHistoricalOut]);
assert(negativeCurrent.exit_code !== 0 && negativeHistorical.exit_code !== 0, 'negative controls unexpectedly passed');

const emittedRows = entries.map(entry => ({
  entry,
  emitted: taskPin(path.join(output, entry)),
  original: originalClosures.find(row => row.owner + '.class' === entry).original
}));
saveJson('selected-entries.json', {
  schema: 'exact-selected-entries-v1',
  scope: ['com/lunarclient/apollo/paynow', 'com/lunarclient/apollo/tebex'],
  owners: selected,
  entries,
  source_units: sourceUnits,
  original_closures: originalClosures,
  emitted_closures: emittedRows,
  complete_original_owner_closures: true,
  complete_emitted_owner_closures: true
});
saveJson('evidence/artifact-hashes.json', {
  schema: 'exact-source-original-emitted-hashes-v1',
  original_jar: taskInputPins.original,
  verifier_sources: {current: taskInputPins.current_verifier, historical: taskInputPins.historical_verifier},
  compiler: {java: taskInputPins.jdk_java, javac: taskInputPins.jdk_javac},
  sources: sourceUnits.map(unit => ({owner: unit.owner, raw: unit.raw, readable: unit.readable, compiler_input: unit.compiler_input})),
  classes: emittedRows,
  supplier: taskPin(path.join(TASK, 'evidence/dependencies/supplier-provenance.json')),
  strict_reports: {
    current: taskPin(currentOut),
    historical: taskPin(historicalOut),
    current_summary: {selected: currentReport.selected, matched: currentReport.matched, mismatched: currentReport.mismatched, unresolved: currentReport.unresolved},
    historical_summary: {selected: historicalReport.selected, matched: historicalReport.matched, mismatched: historicalReport.mismatched, unresolved: historicalReport.unresolved}
  },
  negative_controls: {
    current: taskPin(negativeCurrentOut),
    historical: taskPin(negativeHistoricalOut),
    current_exit: negativeCurrent.exit_code,
    historical_exit: negativeHistorical.exit_code
  }
});

const result = {
  schema: 'bounded-wave4-paynow-tebex-result-v1',
  status: 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION',
  task: '14-paynow-tebex',
  scope: ['com/lunarclient/apollo/paynow', 'com/lunarclient/apollo/tebex'],
  admission_baseline: {head: rel(ADMISSIONS_HEAD), ordinary: 359, adapted: 346, union: 705},
  additions: {ordinary: selected.length, adapted: 0, distinct_classes: entries.length, complete_source_units: selected.length, complete_original_owner_closures: selected.length, complete_emitted_owner_closures: selected.length, partial_source_units: 0, dependencies_counted: 0},
  selected_entries: entries,
  selected_owners: selected,
  classifications: selected.map(owner => ({owner, classification: 'ordinary'})),
  source_units: sourceUnits,
  original_owner_closures: originalClosures,
  emitted_owner_closures: emittedRows,
  compiler: {executable: taskInputPins.jdk_javac, command: taskPin(path.join(TASK, `commands/${javac.name}.json`)), exit_code: javac.exit_code, flags: javacArgs.slice(0, 12), sourcepath_empty: true, original_jar_on_classpath: false, target_execution: false},
  strict_verifiers: {
    current: {source: taskInputPins.current_verifier, report: taskPin(currentOut), command: taskPin(path.join(TASK, `commands/${current.name}.json`)), exit_code: current.exit_code, selected: currentReport.selected, matched: currentReport.matched, mismatched: currentReport.mismatched, unresolved: currentReport.unresolved},
    historical: {source: taskInputPins.historical_verifier, report: taskPin(historicalOut), command: taskPin(path.join(TASK, `commands/${historical.name}.json`)), exit_code: historical.exit_code, selected: historicalReport.selected, matched: historicalReport.matched, mismatched: historicalReport.mismatched, unresolved: historicalReport.unresolved}
  },
  negative_controls: {current: {command: taskPin(path.join(TASK, `commands/${negativeCurrent.name}.json`)), report: taskPin(negativeCurrentOut), exit_code: negativeCurrent.exit_code}, historical: {command: taskPin(path.join(TASK, `commands/${negativeHistorical.name}.json`)), report: taskPin(negativeHistoricalOut), exit_code: negativeHistorical.exit_code}},
  eligibility: {selected_entry_overlap: selectedOverlap, selected_owner_overlap: selectedOwnerOverlap, admissions_head_union: 705, admitted_count: admitted.size, reservation_source: rel(RESERVATION)},
  provenance: {original_jar: taskInputPins.original, raw_readable_sources_unchanged: sourceUnits.every(unit => unit.byte_identical_raw_readable), genuine_supplier_origin: rel(supplier), selected_supplier_excluded: entries.every(entry => !fs.existsSync(path.join(supplier, entry)))},
  limitations: ['Structural MATCH is not source-text identity, byte identity, runtime equivalence, JVM verification, dependency resolution beyond the recorded supplier, or whole-client readiness.', 'No target/client/native/runtime code was loaded or executed; original inspection was static only.', 'No coordinator admission or shared file was changed.'],
  owned_paths: [rel(TASK)]
};
saveJson('result.json', result);
const report = [
  '# Wave4 Task 14 — PayNow/Tebex', '',
  'Status: **QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION**.', '',
  'Recovered two disjoint singleton OrBuilder owners from the bounded Apollo PayNow and Tebex API scopes. Eligibility was checked against admissions-021 (705 identities), the retained admission chain, pending/proposal entries and historical reservation roots; selected-entry and selected-owner overlaps were empty.', '',
  '## Selected owners', '',
  ...selected.map(owner => `- \`${owner}\``), '',
  'Each owner has a complete singleton original-JAR closure and a complete singleton emitted closure. Existing CFR raw/readable source copies were unchanged; source hashes and original class hashes are retained. Genuine protobuf dependency classes were extracted into a task-owned supplier with the selected entries excluded. The original JAR was not on the compiler classpath and sourcepath was empty.', '',
  '## Gates', '',
  `- Actual JDK 17 javac compilation, --release 8 -proc:none -implicit:none -g:none, exit **${javac.exit_code}**, exactly two emitted classes.`,
  `- Current unchanged verifier: **selected=${currentReport.selected} matched=${currentReport.matched} mismatched=${currentReport.mismatched} unresolved=${currentReport.unresolved}**, exit **${current.exit_code}**.`,
  `- Historical unchanged verifier: **selected=${historicalReport.selected} matched=${historicalReport.matched} mismatched=${historicalReport.mismatched} unresolved=${historicalReport.unresolved}**, exit **${historical.exit_code}**.`,
  `- Negative controls were run against both unchanged verifiers and rejected (exits ${negativeCurrent.exit_code} and ${negativeHistorical.exit_code}).`, '',
  'Exact selected entries, source/original/output hashes, closure provenance, dependency provenance, command receipts/logs, strict reports and rejected controls are retained under this task tree. inventory.json excludes only itself.', '',
  'No shared source, tool, dispatch, admission, sealed work, client, target, native code, network, service, installation or nested agent was used or modified. Runtime behavior and whole-client readiness remain unknown.', ''
];
write('REPORT.md', report.join('\n'));

const inventoryFiles = walkFiles(TASK).filter(file => path.basename(file) !== 'inventory.json').sort();
const inventory = {
  schema: 'complete-task-owned-inventory-v1',
  generated_utc: new Date().toISOString(),
  root: rel(TASK),
  self_excluded: true,
  self: {path: rel(path.join(TASK, 'inventory.json')), hash_omitted_reason: 'Avoid recursive self-hashing; every other task-owned file is hashed.'},
  file_count_including_inventory: inventoryFiles.length + 1,
  file_count_excluding_inventory: inventoryFiles.length,
  byte_count_excluding_inventory: inventoryFiles.reduce((total, file) => total + fileBytes(file), 0),
  files: inventoryFiles.map(file => ({path: rel(file), bytes: fileBytes(file), sha256: shaFile(file)}))
};
saveJson('inventory.json', inventory);
console.log(JSON.stringify({status: result.status, selected: entries.length, current: {exit: current.exit_code, selected: currentReport.selected, matched: currentReport.matched}, historical: {exit: historical.exit_code, selected: historicalReport.selected, matched: historicalReport.matched}, negative_current: negativeCurrent.exit_code, negative_historical: negativeHistorical.exit_code, inventory_files: inventoryFiles.length}));
