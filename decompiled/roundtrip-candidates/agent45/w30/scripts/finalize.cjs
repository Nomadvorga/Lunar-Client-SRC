'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');

const ROOT = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\Lunar-client-crack-45';
const CANDIDATE = path.join(ROOT, 'decompiled/roundtrip-candidates/agent45/w30');
const WORKSPACE = path.join(CANDIDATE, 'workspace');
const COORD = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\agent45-coordination-final2';
const selection = JSON.parse(fs.readFileSync(path.join(CANDIDATE, 'selection.json'), 'utf8'));
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const hashFile = file => sha(fs.readFileSync(file));
const rel = file => path.relative(CANDIDATE, file).replace(/\\/g, '/');
const check = (value, message) => { if (!value) throw new Error(message); };
const parse = file => JSON.parse(fs.readFileSync(file, 'utf8'));
selection.compiler_files = parse(path.join(CANDIDATE, 'evidence/jdk-fingerprints.json'));
const writeOnce = (file, value) => {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
};
check(!fs.existsSync(path.join(CANDIDATE, 'seal.json')), 'Candidate already sealed');
check(hashFile(path.join(COORD, 'reservations.json')) === selection.pins.reservations, 'Reservation snapshot changed');
check(hashFile(path.join(WORKSPACE, 'lunar-original.jar')) === selection.pins.original, 'Oracle bytes changed');
check(hashFile(path.join(WORKSPACE, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) === selection.pins.verifier, 'Verifier bytes changed');

const sourceShard = parse(path.join(COORD, 'shards/w30.json'));
const roundtrips = parse(path.join(CANDIDATE, 'evidence/roundtrip-attempts.json'));
check(roundtrips.length === selection.units.length, 'Wrong roundtrip count');
const emitted = [];
const reports = [];
for (const unit of selection.units) {
  const sourceFile = path.join(ROOT, sourceShard.source_root, unit.source);
  const sourceCopy = path.join(WORKSPACE, 'sources/' + unit.source);
  const originalCopy = path.join(WORKSPACE, 'sources-original/' + unit.source);
  check(hashFile(sourceFile) === unit.source_sha256, 'Raw shard source changed: ' + unit.source);
  check(hashFile(sourceCopy) === unit.source_sha256 && hashFile(originalCopy) === unit.source_sha256, 'Copied source changed: ' + unit.source);
  const claim = parse(path.join(CANDIDATE, 'evidence/claims', unit.id + '.json'));
  check(claim.worker === 'w30' && claim.owner_root === unit.owner_root, 'Owner claim evidence mismatch: ' + unit.id);

  const attempt = roundtrips.find(x => x.unit === unit.id);
  check(attempt && attempt.outer_exit === 0 && attempt.status === 'STRUCTURAL_MATCH', 'Roundtrip failed: ' + unit.id);
  const resultDir = path.join(WORKSPACE, unit.output);
  const summary = parse(path.join(resultDir, 'report.json'));
  const strict = parse(path.join(resultDir, 'class-equivalence.json'));
  check(summary.status === 'STRUCTURAL_MATCH' && summary.compile_exit === 0 && summary.verification_exit === 0, 'Runner summary not a clean strict match: ' + unit.id);
  check(summary.original_jar_sha256 === selection.pins.original && strict.original_jar_sha256 === selection.pins.original, 'Oracle mismatch: ' + unit.id);
  check(summary.policy === 'resolved-class-structure-v1' && strict.policy === 'resolved-class-structure-v1', 'Unexpected policy: ' + unit.id);
  check(summary.selected === 1 && summary.matched === 1 && summary.mismatched === 0 && summary.original_missing === 0 && summary.unresolved === 0 && summary.selected_scope_matches === true && summary.errors.length === 0, 'Summary scope is not 1/1: ' + unit.id);
  check(strict.selected === 1 && strict.matched === 1 && strict.mismatched === 0 && strict.original_missing === 0 && strict.unresolved === 0 && strict.selected_scope_matches === true && strict.errors.length === 0, 'Strict scope is not 1/1: ' + unit.id);
  check(summary.generated_class_entries.length === unit.predicted_entries.length, 'Unexpected emitted owner closure: ' + unit.id);
  for (let i = 0; i < unit.predicted_entries.length; i++) {
    const entry = unit.predicted_entries[i];
    check(summary.generated_class_entries[i] === entry && strict.results[i].entry === entry && strict.results[i].status === 'MATCH', 'Unexpected strict entry: ' + entry);
    const bytecode = path.join(resultDir, 'classes', entry);
    const bytes = fs.readFileSync(bytecode);
    check(sha(bytes) === strict.results[i].recompiled_sha256, 'Emitted class digest differs from strict report: ' + entry);
    check(strict.results[i].original_sha256, 'Missing original class digest: ' + entry);
    emitted.push({ unit: unit.id, owner_root: unit.owner_root, entry, bytes: bytes.length,
      sha256: sha(bytes), original_sha256: strict.results[i].original_sha256,
      source: unit.source, source_sha256: unit.source_sha256, complete_owner_closure: true });
  }
  const workerLog = fs.readFileSync(path.join(resultDir, 'compile.log'), 'utf8');
  check(workerLog.includes('hidden_classpath_classes_observed=[') && summary.hidden_classpath_classes.length === selection.units.length,
    'Missing observed lookup-only exclusions: ' + unit.id);
  for (const hidden of summary.hidden_classpath_classes) check(workerLog.includes(hidden), 'Excluded lookup not observed: ' + hidden);
  check(workerLog.includes('classfile_rewriting=false') && workerLog.includes('target_classes_loaded_or_executed=false'), 'Compiler controls missing: ' + unit.id);
  const compileArg = path.join(resultDir, 'compiler-worker.args');
  const javacArg = path.join(resultDir, 'compiler.args');
  check(fs.existsSync(compileArg) && fs.existsSync(javacArg), 'Compiler argv evidence absent: ' + unit.id);
  check(summary.compiler_launcher_sha256 === selection.compiler_files.find(f => f.path.endsWith('jdk-8.0.492.9-hotspot\\bin\\javac.exe')).sha256, 'Compiler launcher fingerprint mismatch: ' + unit.id);
  check(summary.compiler_java_launcher_sha256 === selection.compiler_files.find(f => f.path.endsWith('jdk-8.0.492.9-hotspot\\bin\\java.exe')).sha256, 'Compiler runtime fingerprint mismatch: ' + unit.id);
  reports.push({ unit: unit.id, report: rel(path.join(resultDir, 'report.json')),
    report_sha256: hashFile(path.join(resultDir, 'report.json')),
    strict_report: rel(path.join(resultDir, 'class-equivalence.json')),
    strict_report_sha256: hashFile(path.join(resultDir, 'class-equivalence.json')),
    status: summary.status, compiler_version: summary.compiler_version,
    compiler_launcher_sha256: summary.compiler_launcher_sha256,
    compiler_java_launcher_sha256: summary.compiler_java_launcher_sha256,
    compile_exit: summary.compile_exit, verifier_exit: summary.verification_exit,
    selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched,
    original_missing: strict.original_missing, unresolved: strict.unresolved,
    errors: strict.errors, original_only_count: strict.original_only_count,
    generated_class_entries: summary.generated_class_entries,
    compiler_command: summary.compiler_command, verifier_command: summary.verifier_command,
    compiler_worker_argv_sha256: hashFile(compileArg), javac_argfile_sha256: hashFile(javacArg),
    target_classes_loaded_or_executed: false, classfile_rewriting: false,
    whole_client_parity: false, source_text_identity_proven: false });
}

// Preserve the actual launcher bytes used by the target compiler and both Java runtimes.
const launchers = [
  { role: 'selected javac 1.8.0_492', source: path.join(selection.compiler_home, 'bin/javac.exe'), destination: 'evidence/compiler-toolchain/temurin8-javac.exe' },
  { role: 'selected compiler worker Java runtime', source: path.join(selection.compiler_home, 'bin/java.exe'), destination: 'evidence/compiler-toolchain/temurin8-java.exe' },
  { role: 'roundtrip and strict-verifier Java runtime', source: path.join(selection.runner_java_home, 'bin/java.exe'), destination: 'evidence/compiler-toolchain/temurin25-java.exe' },
  { role: 'JDK 8 javac compiler implementation', source: path.join(selection.compiler_home, 'lib/tools.jar'), destination: 'evidence/compiler-toolchain/temurin8-tools.jar' }
];
const launcherPins = [];
for (const item of launchers) {
  const dest = path.join(CANDIDATE, item.destination);
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.copyFileSync(item.source, dest, fs.constants.COPYFILE_EXCL);
  const actual = hashFile(item.source), copy = hashFile(dest);
  check(actual === copy, 'Launcher copy differs: ' + item.source);
  launcherPins.push({ role: item.role, original_path: item.source, preserved_path: item.destination,
    bytes: fs.statSync(dest).size, sha256: copy });
}
writeOnce(path.join(CANDIDATE, 'evidence/preserved-launchers.json'), {
  schema: 'agent45-w30-launcher-bytes-v1', launchers: launcherPins,
  supporting_runtime_component_hashes: selection.compiler_files,
  note: 'The exact javac and Java launcher files actually named by the runner are preserved. Additional JDK support files are pinned by SHA-256 in jdk-fingerprints.json.'
});
check(launcherPins[0].sha256 === reports[0].compiler_launcher_sha256, 'Preserved javac differs from measured compiler launcher');
check(launcherPins[1].sha256 === reports[0].compiler_java_launcher_sha256, 'Preserved compiler Java differs from measured launcher');
check(launcherPins[3].sha256 === selection.compiler_files.find(f => f.path.endsWith('jdk-8.0.492.9-hotspot\\lib\\tools.jar')).sha256,
  'Preserved JDK 8 compiler implementation differs from recorded toolchain hash');

writeOnce(path.join(CANDIDATE, 'evidence/emitted-classes.json'), {
  schema: 'agent45-w30-emitted-class-inventory-v1', target_class_count: emitted.length,
  complete_owner_closure: true, classes: emitted
});
writeOnce(path.join(CANDIDATE, 'evidence/strict-results.json'), {
  schema: 'agent45-w30-strict-results-v1', policy: 'resolved-class-structure-v1',
  original_jar_sha256: selection.pins.original, selected_total: reports.reduce((n, x) => n + x.selected, 0),
  matched_total: reports.reduce((n, x) => n + x.matched, 0), mismatch_total: reports.reduce((n, x) => n + x.mismatched, 0),
  original_missing_total: reports.reduce((n, x) => n + x.original_missing, 0), unresolved_total: reports.reduce((n, x) => n + x.unresolved, 0),
  errors: reports.flatMap(x => x.errors), reports
});

const result = {
  schema: 'agent45-w30-result-v1', date: '2026-11-30', worker: 'w30',
  result: 'THREE_COMPLETE_SOURCE_UNITS_STRUCTURAL_MATCH',
  branch: 'agents/recovery45/w30', base_commit: 'f8611c855ef8e9f13948b6e7dbd92c4035567efa',
  selected_count: 3, complete_source_units: 3, target_class_count: emitted.length,
  strict: { policy: 'resolved-class-structure-v1', selected: 3, matched: 3, mismatched: 0,
    original_missing: 0, unresolved: 0, errors: [], original_only_count_per_invocation: 17431 },
  compiler: { javac: 'Temurin JDK 8 javac 1.8.0_492', javac_sha256: launcherPins[0].sha256,
    original_source_inputs_unchanged: true, generated_class_entries_complete: true,
    lookup_only_exclusions: selection.supplier.hidden_binary_names,
    exclusions_observed_by_unchanged_compiler_worker: true, classfile_rewriting: false },
  supplier: selection.supplier,
  qualifications: { whole_client_parity: false, source_text_identity_proven: false,
    runtime_tested: false, target_classes_loaded_or_executed: false, external_runtime_closure_proven: false,
    jvm_type_flow_verification_proven: false, admission_or_global_promotion_performed: false,
    only_the_three_selected_exact_class_entries_were_strictly_compared: true,
    full_original_jar_is_not_claimed_as_verified: true },
  units: selection.units.map(u => ({ id: u.id, source: u.source, source_sha256: u.source_sha256,
    owner_root: u.owner_root, entries: u.predicted_entries, material_justification: u.material_justification }))
};
check(result.strict.selected === 3 && result.strict.matched === 3, 'Aggregate did not match exactly three classes');
writeOnce(path.join(CANDIDATE, 'result.json'), result);
const markdown = `# w30 recovery result — three Apollo option classes\n\n` +
`Three exact, unreserved w30 source roots were compiled without source edits using Temurin JDK 8 javac 1.8.0_492 against a byte-identical copy of the original JAR. The unchanged strict verifier matched each complete emitted owner closure.\n\n` +
`| Source unit | Generated class closure | Strict result |\n|---|---|---|\n` +
selection.units.map(u => `| \`${u.source}\` | ${u.predicted_entries.map(x => `\`${x}\``).join(', ')} | 1/1 MATCH |`).join('\n') + '\n\n' +
`**Aggregate:** 3 selected, 3 matched, 0 mismatched, 0 missing, 0 unresolved, 0 errors. Full per-run JSON reports and full strict unchanged reports are retained in  .\n\n` +
`## Qualification\n\n` +
`This is a subset structural comparison under \`resolved-class-structure-v1\`, not whole-client parity, source-text identity, JVM type-flow proof, runtime behavior, external runtime closure, or global admission. Target classes were not loaded or executed. Classfile rewriting was not used. The byte-exact oracle JAR and all three selected class entries were hidden from compiler classpath lookup only; all three lookup exclusions were observed.\n`;
writeOnce(path.join(CANDIDATE, 'RESULT.md'), markdown.replace('\u0000', '`evidence/strict-results.json`'));

// Inventory every candidate artifact, including binaries, complete machine-readable
// strict reports, process records/logs, exact argument files and the isolated workspace.
function walk(directory, output = []) {
  for (const name of fs.readdirSync(directory)) {
    const file = path.join(directory, name);
    const stat = fs.lstatSync(file);
    check(!stat.isSymbolicLink(), 'Symlink in candidate tree: ' + rel(file));
    if (stat.isDirectory()) walk(file, output);
    else { check(stat.isFile(), 'Non-regular candidate path: ' + rel(file)); output.push(file); }
  }
  return output;
}
const files = walk(CANDIDATE).sort((a, b) => rel(a).localeCompare(rel(b)));
check(!files.includes(path.join(CANDIDATE, 'inventory.json')) && !files.includes(path.join(CANDIDATE, 'seal.json')), 'Inventory already exists');
const inventoryRows = files.map(file => ({ path: rel(file), bytes: fs.statSync(file).size, sha256: hashFile(file) }));
const inventory = { schema: 'agent45-w30-terminal-inventory-v1', algorithm: 'SHA-256',
  candidate: 'decompiled/roundtrip-candidates/agent45/w30', worker: 'w30',
  base_commit: result.base_commit, original_jar_sha256: selection.pins.original,
  verifier_source_sha256: selection.pins.verifier, reservation_snapshot_sha256: selection.pins.reservations,
  file_count_before_inventory_and_seal: inventoryRows.length,
  total_bytes_before_inventory_and_seal: inventoryRows.reduce((n, row) => n + row.bytes, 0),
  inventory_excludes: ['inventory.json', 'seal.json'], files: inventoryRows,
  validation: { source_pins_rechecked: true, raw_sources_byte_identical_to_compiler_inputs: true,
    oracle_copy_byte_identical: true, original_complete_owner_closures_rechecked: true,
    class_emissions_hashed: emitted.length, full_strict_reports_rechecked: reports.length,
    all_strict_reports_match: true, compiler_and_verifier_exits_zero: true,
    process_logs_and_argv_preserved: true, lookup_only_exclusions_observed: true,
    background_writers: 0, target_classes_loaded_or_executed: false,
    qualification: 'Subset structural matches only; no whole-client or runtime claim.' } };
writeOnce(path.join(CANDIDATE, 'inventory.json'), inventory);
const inventoryHash = hashFile(path.join(CANDIDATE, 'inventory.json'));
writeOnce(path.join(CANDIDATE, 'seal.json'), {
  schema: 'agent45-w30-seal-v1', sealed: true, sealed_utc: new Date().toISOString(),
  inventory: 'inventory.json', inventory_sha256: inventoryHash,
  inventory_file_count: inventoryRows.length,
  terminal_state: 'No candidate-tree writes are permitted after this seal.'
});
console.log(JSON.stringify({ status: 'SEALED', inventory_sha256: inventoryHash,
  inventoried_files: inventoryRows.length, inventoried_bytes: inventory.total_bytes_before_inventory_and_seal,
  complete_source_units: 3, emitted_class_entries: emitted.length, strict: '3/3 MATCH', candidate: rel(CANDIDATE) }));
