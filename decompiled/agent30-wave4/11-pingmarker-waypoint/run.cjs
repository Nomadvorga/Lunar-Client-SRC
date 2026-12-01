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
const PKG = 'com/lunarclient/apollo/';
const selected = [
  'com/lunarclient/apollo/pingmarker/v1/ResetPingMarkerTypesMessageOrBuilder',
  'com/lunarclient/apollo/pingmarker/v1/ResetPlayerPingMessageOrBuilder',
  'com/lunarclient/apollo/waypoint/v1/ResetWaypointsMessageOrBuilder',
  'com/lunarclient/apollo/pingmarker/v1/RemovePingMarkerTypeMessageOrBuilder',
  'com/lunarclient/apollo/waypoint/v1/RemoveWaypointMessageOrBuilder',
  'com/lunarclient/apollo/pingmarker/v1/SetPingMarkerTypeMessageOrBuilder'
];
const entries = selected.map(x => x + '.class');
const sourceRoots = {
  raw: path.join(ROOT, 'decompiled/render-complete/raw'),
  readable: path.join(ROOT, 'decompiled/render-complete/readable')
};
const dirs = [
  'commands', 'evidence', 'evidence/original-static', 'evidence/dependencies',
  'evidence/empty-sourcepath', 'sources/cfr', 'build/classes',
  'build/control-tampered'
];
for (const d of dirs) fs.mkdirSync(path.join(TASK, d), {recursive: true});

function rel(p) { return path.relative(ROOT, p).replace(/\\/g, '/'); }
function taskRel(p) { return path.relative(TASK, p).replace(/\\/g, '/'); }
function shaFile(p) { return crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex'); }
function bytes(p) { return fs.statSync(p).size; }
function write(p, data) {
  const q = path.isAbsolute(p) ? p : path.join(TASK, p);
  fs.mkdirSync(path.dirname(q), {recursive: true});
  fs.writeFileSync(q, data);
}
function json(p, value) { write(p, JSON.stringify(value, null, 2) + '\n'); }
function pin(p) {
  const q = path.isAbsolute(p) ? p : path.join(ROOT, p);
  return {path: rel(q), bytes: bytes(q), sha256: shaFile(q)};
}
function taskPin(p) {
  const q = path.isAbsolute(p) ? p : path.join(TASK, p);
  return {path: rel(q), bytes: bytes(q), sha256: shaFile(q)};
}
function run(name, exe, args, cwd = ROOT) {
  const r = cp.spawnSync(exe, args, {cwd, encoding: 'utf8', windowsHide: true, maxBuffer: 256 * 1024 * 1024});
  const stdout = r.stdout || '';
  const stderr = r.stderr || '';
  write(`commands/${name}.stdout.log`, stdout);
  write(`commands/${name}.stderr.log`, stderr);
  const receipt = {
    schema: 'actual-command-receipt-v1', name, executable: exe,
    executable_sha256: fs.existsSync(exe) ? shaFile(exe) : null,
    args, cwd: path.resolve(cwd), exit_code: r.status === null ? 1 : r.status,
    signal: r.signal || null, stdout_path: rel(path.join(TASK, `commands/${name}.stdout.log`)),
    stderr_path: rel(path.join(TASK, `commands/${name}.stderr.log`)),
    stdout_sha256: crypto.createHash('sha256').update(stdout).digest('hex'),
    stderr_sha256: crypto.createHash('sha256').update(stderr).digest('hex')
  };
  json(`commands/${name}.json`, receipt);
  receipt._stdout = stdout;
  receipt._stderr = stderr;
  return receipt;
}
function assert(cond, msg) { if (!cond) throw new Error(msg); }
function sourceFor(owner) { return path.join(sourceRoots.raw, owner + '.java'); }
function copySource(owner) {
  const source = sourceFor(owner);
  const readable = path.join(sourceRoots.readable, owner + '.java');
  assert(fs.existsSync(source) && fs.existsSync(readable), `missing source ${owner}`);
  const target = path.join(TASK, 'sources/cfr', owner + '.java');
  fs.mkdirSync(path.dirname(target), {recursive: true});
  fs.copyFileSync(source, target);
  return {
    owner,
    raw: pin(source), readable: pin(readable), compiler_input: taskPin(target),
    byte_identical_raw_readable: shaFile(source) === shaFile(readable),
    expected_entries: [owner + '.class'], complete_original_owner: true,
    classification: 'ordinary'
  };
}
function walkFiles(dir) {
  const out = [];
  if (!fs.existsSync(dir)) return out;
  for (const e of fs.readdirSync(dir, {withFileTypes: true})) {
    const p = path.join(dir, e.name);
    if (e.isDirectory()) out.push(...walkFiles(p)); else out.push(p);
  }
  return out;
}

// Pin the public inputs and record the bounded eligibility decision before compiling.
const inputPins = {
  original: pin(ORIGINAL), current_verifier: pin(CURRENT_VERIFIER), historical_verifier: pin(HISTORICAL_VERIFIER),
  wave4_readme: pin(path.join(ROOT, 'decompiled/agent30-wave4/README.md')),
  task_spec: pin(path.join(ROOT, 'decompiled/agent30-wave4/tasks.json')),
  jdk_java: pin(path.join(JDK, 'bin/java.exe')), jdk_javac: pin(path.join(JDK, 'bin/javac.exe')),
  jdk_javap: pin(path.join(JDK, 'bin/javap.exe')), jdk_jar: pin(path.join(JDK, 'bin/jar.exe'))
};
const reservation = path.join(ROOT, 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json');
const reservationObj = JSON.parse(fs.readFileSync(reservation, 'utf8'));
const admitted = new Set((reservationObj.admitted_entries || []).map(x => x.entry));
const pending = new Set((reservationObj.unadmitted_v10_proposal_entries || []).map(x => x.entry));
const reservedRoots = new Set(reservationObj.reserved_source_owner_roots || []);
const priorLedgerEntries = new Set();
let ledgerPath = path.join(ROOT, 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json');
const ledgerChain = [];
while (ledgerPath && fs.existsSync(ledgerPath)) {
  const a = JSON.parse(fs.readFileSync(ledgerPath, 'utf8'));
  ledgerChain.push(rel(ledgerPath));
  if (a.contribution && fs.existsSync(path.join(ROOT, a.contribution.path))) {
    const m = JSON.parse(fs.readFileSync(path.join(ROOT, a.contribution.path), 'utf8'));
    for (const key of ['classes', 'accepted', 'entries', 'rows']) {
      if (Array.isArray(m[key])) for (const row of m[key]) {
        const e = typeof row === 'string' ? row : row.entry;
        if (e) priorLedgerEntries.add(e);
      }
      if (Array.isArray(m[key])) break;
    }
  }
  ledgerPath = a.previous && a.previous.path ? path.join(ROOT, a.previous.path) : null;
}
const overlap = entries.filter(e => admitted.has(e) || pending.has(e) || priorLedgerEntries.has(e));
const ownerOverlap = selected.filter(o => reservedRoots.has(o) || admitted.has(o + '.class') || pending.has(o + '.class'));
assert(!overlap.length && !ownerOverlap.length, 'bounded selection overlaps admissions, pending work, or reservations');
inputPins.reservation = pin(reservation);
json('evidence/input-pins-before.json', {schema: 'pre-use-protected-input-pins-v1', files: Object.values(inputPins), admission_baseline: {head: rel(path.join(ROOT, 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json')), ordinary: 359, adapted: 346, union: 705}, ledger_chain: ledgerChain, admitted_count: admitted.size, pending_count: pending.size, selected_entries: entries, selected_entry_overlap: overlap, selected_owner_overlap: ownerOverlap});
json('evidence/eligibility.json', {schema: 'bounded-wave4-eligibility-v1', scope: ['com/lunarclient/apollo/pingmarker', 'com/lunarclient/apollo/waypoint'], admission_head: 'admissions-021', baseline_union: 705, selected_owners: selected, selected_entries: entries, selected_entry_overlap: overlap, selected_owner_overlap: ownerOverlap, prior_apollo_api_reservation_observation: 'Older Apollo API reservation evidence covers module/waypoint owners, not these pingmarker/waypoint v1 OrBuilder singleton owners; exact selected identities are unadmitted and unreserved at this head.', prior_waypoint_flow: 'agent45-wave2/28-waypoints-flow is static behavior analysis and does not own these v1 OrBuilder source owners.'});

const sourceUnits = selected.map(copySource);
const jarList = run('001-jar-list', path.join(JDK, 'bin/jar.exe'), ['tf', ORIGINAL]);
const allOriginalEntries = (jarList._stdout || '').split(/\r?\n/).filter(Boolean).filter(x => x.endsWith('.class')).sort();
assert(allOriginalEntries.length === 17432, `unexpected original class count ${allOriginalEntries.length}`);
write('evidence/original-class-entries.txt', allOriginalEntries.join('\n') + '\n');
const originalStatic = [];
for (const owner of selected) {
  const closure = allOriginalEntries.filter(x => x === owner + '.class' || x.startsWith(owner + '$'));
  assert(closure.length === 1, `non-singleton or missing original closure for ${owner}: ${closure}`);
  const target = path.join(TASK, 'evidence/original-static', owner + '.class');
  fs.mkdirSync(path.dirname(target), {recursive: true});
  const extract = run(`extract-${owner.replace(/\//g, '_')}`, path.join(JDK, 'bin/jar.exe'), ['xf', ORIGINAL, owner + '.class'], TASK);
  // jar -xf above extracts relative to TASK; move the extracted member into the static evidence tree.
  const extracted = path.join(TASK, owner + '.class');
  assert(fs.existsSync(extracted), `jar extraction missing ${owner}.class`);
  fs.renameSync(extracted, target);
  originalStatic.push({owner, original_closure: closure, original_owner_closure_complete: true, original: taskPin(target), original_class_sha256: shaFile(target), extraction_receipt: taskRel(path.join(TASK, `commands/${extract.name}.json`))});
}
// Re-extract the complete original JAR into a task-owned supplier directory, then exclude selected entries.
const supplier = path.join(TASK, 'evidence/dependencies/original-supplier');
fs.rmSync(supplier, {recursive: true, force: true});
fs.mkdirSync(supplier, {recursive: true});
const supplierExtract = run('002-extract-supplier', path.join(JDK, 'bin/jar.exe'), ['xf', ORIGINAL], supplier);
assert(supplierExtract.exit_code === 0, `original supplier extraction failed with ${supplierExtract.exit_code}`);
for (const e of entries) {
  const p = path.join(supplier, e);
  assert(fs.existsSync(p), `supplier missing selected class ${e}`);
  fs.rmSync(p);
}
const supplierClasses = walkFiles(supplier).filter(p => p.endsWith('.class'));
const selectedAbsent = entries.every(e => !fs.existsSync(path.join(supplier, e)));
assert(selectedAbsent, 'selected entries remained in dependency supplier');
json('evidence/dependencies/supplier-provenance.json', {schema: 'genuine-dependency-supplier-provenance-v1', source: inputPins.original, extraction: taskRel(path.join(TASK, `commands/${supplierExtract.name}.json`)), supplier_root: rel(supplier), supplier_class_count: supplierClasses.length, selected_entries_excluded: entries, selected_absent: selectedAbsent, target_original_jar_on_compiler_classpath: false, sourcepath_empty: true});
json('evidence/original-closures.json', {schema: 'complete-original-owner-closures-v1', original_jar: inputPins.original, original_class_count: allOriginalEntries.length, owners: originalStatic});

const javapOwners = selected.map(x => x.replace(/\//g, '.'));
const javap = run('003-original-javap', path.join(JDK, 'bin/javap.exe'), ['-J-Xmx512m', '-p', '-c', '-s', '-v', '-classpath', ORIGINAL, ...javapOwners]);
assert(javap.exit_code === 0, 'original javap failed');
const sourceFiles = sourceUnits.map(x => path.join(ROOT, x.compiler_input.path));
const output = path.join(TASK, 'build/classes');
const javacArgs = ['-J-Xmx512m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-Xmaxerrs', '1000', '-sourcepath', path.join(TASK, 'evidence/empty-sourcepath'), '-classpath', supplier, '-d', output, ...sourceFiles];
const javac = run('004-javac-selected', path.join(JDK, 'bin/javac.exe'), javacArgs);
assert(javac.exit_code === 0, `javac failed with ${javac.exit_code}`);
const emitted = walkFiles(output).filter(p => p.endsWith('.class')).map(p => rel(p).slice(rel(output).length + 1)).sort();
assert(JSON.stringify(emitted) === JSON.stringify(entries.slice().sort()), `emitted closure differs: ${emitted}`);
json('evidence/compiler-result.json', {schema: 'isolated-javac-result-v1', command: taskRel(path.join(TASK, `commands/${javac.name}.json`)), executable: pin(path.join(JDK, 'bin/javac.exe')), args: javacArgs, sourcepath: taskRel(path.join(TASK, 'evidence/empty-sourcepath')), classpath_supplier: rel(supplier), original_jar_on_classpath: false, source_units: sourceUnits, expected_entries: entries, emitted_entries: emitted, emitted_count: emitted.length, compile_exit: javac.exit_code, classfile_target: 'Java 8 / major 52', target_or_native_execution: false});

const currentOut = path.join(TASK, 'evidence/current-strict.json');
const historicalOut = path.join(TASK, 'evidence/historical-strict.json');
const current = run('005-current-strict', path.join(JDK, 'bin/java.exe'), [CURRENT_VERIFIER, '--original', ORIGINAL, '--recompiled', output, '--output', currentOut]);
const historical = run('006-historical-strict', path.join(JDK, 'bin/java.exe'), [HISTORICAL_VERIFIER, '--original', ORIGINAL, '--recompiled', output, '--output', historicalOut]);
assert(current.exit_code === 0 && historical.exit_code === 0, `strict gate failed current=${current.exit_code} historical=${historical.exit_code}`);
const currentReport = JSON.parse(fs.readFileSync(currentOut, 'utf8'));
const historicalReport = JSON.parse(fs.readFileSync(historicalOut, 'utf8'));

// Negative controls are task-owned copies only; no verifier or source is changed.
const controlClass = path.join(TASK, 'build/control-tampered', entries[0]);
fs.mkdirSync(path.dirname(controlClass), {recursive: true});
fs.copyFileSync(path.join(output, entries[0]), controlClass);
const mutated = fs.readFileSync(controlClass); mutated[mutated.length - 1] ^= 1; fs.writeFileSync(controlClass, mutated);
const negativeCurrentOut = path.join(TASK, 'evidence/negative-current.json');
const negativeHistoricalOut = path.join(TASK, 'evidence/negative-historical.json');
const negativeCurrent = run('007-negative-current', path.join(JDK, 'bin/java.exe'), [CURRENT_VERIFIER, '--original', ORIGINAL, '--recompiled', path.join(TASK, 'build/control-tampered'), '--output', negativeCurrentOut]);
const negativeHistorical = run('008-negative-historical', path.join(JDK, 'bin/java.exe'), [HISTORICAL_VERIFIER, '--original', ORIGINAL, '--recompiled', path.join(TASK, 'build/control-tampered'), '--output', negativeHistoricalOut]);
assert(negativeCurrent.exit_code !== 0 && negativeHistorical.exit_code !== 0, 'negative controls unexpectedly passed');

const outputRows = entries.map(e => ({entry: e, emitted: taskPin(path.join(output, e)), original: originalStatic.find(x => x.owner + '.class' === e).original}));
json('selected-entries.json', {schema: 'exact-selected-entries-v1', scope: ['com/lunarclient/apollo/pingmarker', 'com/lunarclient/apollo/waypoint'], owners: selected, entries, source_units: sourceUnits, original_closures: originalStatic, emitted_closures: outputRows.map(x => x.entry), complete_original_owner_closures: true, complete_emitted_owner_closures: true});
json('evidence/artifact-hashes.json', {schema: 'exact-source-original-emitted-hashes-v1', original_jar: inputPins.original, verifier_sources: {current: inputPins.current_verifier, historical: inputPins.historical_verifier}, compiler: {java: inputPins.jdk_java, javac: inputPins.jdk_javac}, sources: sourceUnits.map(x => ({owner: x.owner, raw: x.raw, readable: x.readable, compiler_input: x.compiler_input})), classes: outputRows, supplier: taskPin(path.join(TASK, 'evidence/dependencies/supplier-provenance.json')), strict_reports: {current: taskPin(currentOut), historical: taskPin(historicalOut), current_summary: currentReport.summary || null, historical_summary: historicalReport.summary || null}, negative_controls: {current: taskPin(negativeCurrentOut), historical: taskPin(negativeHistoricalOut), current_exit: negativeCurrent.exit_code, historical_exit: negativeHistorical.exit_code}});

const result = {
  schema: 'bounded-wave4-pingmarker-waypoint-result-v1', status: 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION',
  task: '11-pingmarker-waypoint', scope: ['com/lunarclient/apollo/pingmarker', 'com/lunarclient/apollo/waypoint'],
  admission_baseline: {head: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json', ordinary: 359, adapted: 346, union: 705},
  additions: {ordinary: selected.length, adapted: 0, distinct_classes: entries.length, complete_source_units: selected.length, complete_original_owner_closures: selected.length, complete_emitted_owner_closures: selected.length, partial_source_units: 0, dependencies_counted: 0},
  selected_entries: entries, selected_owners: selected, classifications: selected.map(owner => ({owner, classification: 'ordinary'})),
  source_units: sourceUnits, original_owner_closures: originalStatic, emitted_owner_closures: outputRows,
  compiler: {executable: inputPins.jdk_javac, command: taskPin(path.join(TASK, `commands/${javac.name}.json`)), exit_code: javac.exit_code, flags: javacArgs.slice(1, 11), sourcepath_empty: true, original_jar_on_classpath: false, target_execution: false},
  strict_verifiers: {current: {source: inputPins.current_verifier, report: taskPin(currentOut), command: taskPin(path.join(TASK, `commands/${current.name}.json`)), exit_code: current.exit_code, selected: currentReport.selected, matched: currentReport.matched, mismatched: currentReport.mismatched, unresolved: currentReport.unresolved}, historical: {source: inputPins.historical_verifier, report: taskPin(historicalOut), command: taskPin(path.join(TASK, `commands/${historical.name}.json`)), exit_code: historical.exit_code, selected: historicalReport.selected, matched: historicalReport.matched, mismatched: historicalReport.mismatched, unresolved: historicalReport.unresolved}},
  negative_controls: {current: {command: taskPin(path.join(TASK, `commands/${negativeCurrent.name}.json`)), report: taskPin(negativeCurrentOut), exit_code: negativeCurrent.exit_code}, historical: {command: taskPin(path.join(TASK, `commands/${negativeHistorical.name}.json`)), report: taskPin(negativeHistoricalOut), exit_code: negativeHistorical.exit_code}},
  eligibility: {selected_entry_overlap: overlap, selected_owner_overlap: ownerOverlap, admissions_head_union: 705, ledger_chain_length: ledgerChain.length},
  provenance: {original_jar: inputPins.original, raw_readable_sources_unchanged: sourceUnits.every(x => x.byte_identical_raw_readable), genuine_supplier_origin: rel(supplier), selected_supplier_excluded: selectedAbsent},
  limitations: ['Structural MATCH is not source-text identity, byte identity, runtime equivalence, JVM verification, dependency resolution beyond the recorded supplier, or whole-client readiness.', 'No target/client/native/runtime code was loaded or executed; original inspection was static only.', 'No coordinator admission or shared file was changed.'],
  owned_paths: [rel(TASK)]
};
json('result.json', result);
const reportLines = [
  '# Wave4 Task 11 — pingmarker/waypoint', '',
  'Status: **QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION**.', '',
  'Recovered six disjoint singleton OrBuilder owners from the bounded Apollo pingmarker and waypoint v1 scopes. Eligibility was checked against admissions-021 (705 identities), the retained admission chain, pending entries and reserved owner roots; selected-entry and selected-owner overlaps were empty.', '',
  '## Selected owners', '', selected.map(x => '- `' + x + '`').join('\n'), '',
  'Each owner has a complete singleton original-JAR closure and a complete singleton emitted closure. Existing CFR raw/readable source copies were unchanged; raw/readable hashes agree. Dependencies were supplied from a task-owned extraction of the original JAR with all six selected entries removed. The target original JAR was not on the compiler classpath and sourcepath was empty.', '',
  '## Gates', '',
  `- Actual JDK 17 javac compilation, --release 8 -proc:none -implicit:none -g:none, exit **${javac.exit_code}**, exactly six emitted classes.`,
  `- Current unchanged verifier: **${currentReport.summary || 'see evidence/current-strict.json'}**; exit **${current.exit_code}**.`,
  `- Historical unchanged verifier: **${historicalReport.summary || 'see evidence/historical-strict.json'}**; exit **${historical.exit_code}**.`,
  `- Negative controls were run against both unchanged verifiers and rejected (exits ${negativeCurrent.exit_code} and ${negativeHistorical.exit_code}).`, '',
  'Exact selected entries, source/original/output hashes, closure provenance, dependency provenance, command receipts/logs, strict reports and rejected controls are retained under this task tree. inventory.json excludes only itself.', '',
  'No shared source, tool, dispatch, admission, sealed work, client, target, native code, network, service, installation or nested agent was used or modified. Runtime behavior and whole-client readiness remain unknown.', ''
];
write('REPORT.md', reportLines.join('\n'));

const inventoryFiles = walkFiles(TASK).filter(p => path.basename(p) !== 'inventory.json').sort();
const inventory = {schema: 'complete-task-owned-inventory-v1', generated_utc: new Date().toISOString(), root: rel(TASK), self_excluded: true, self: {path: rel(path.join(TASK, 'inventory.json')), hash_omitted_reason: 'Avoid recursive self-hashing; every other task-owned file is hashed.'}, file_count_including_inventory: inventoryFiles.length + 1, file_count_excluding_inventory: inventoryFiles.length, byte_count_excluding_inventory: inventoryFiles.reduce((n, p) => n + bytes(p), 0), files: inventoryFiles.map(p => ({path: rel(p), bytes: bytes(p), sha256: shaFile(p)}))};
json('inventory.json', inventory);
console.log(JSON.stringify({status: result.status, selected: entries.length, current: currentReport.summary, historical: historicalReport.summary, negative_current: negativeCurrent.exit_code, negative_historical: negativeHistorical.exit_code, inventory_files: inventoryFiles.length}));
