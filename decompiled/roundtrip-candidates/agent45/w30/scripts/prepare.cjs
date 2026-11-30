'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');

const ROOT = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\Lunar-client-crack-45';
const BASE = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode';
const CANDIDATE = path.join(ROOT, 'decompiled/roundtrip-candidates/agent45/w30');
const COORD = path.join(BASE, 'agent45-coordination-final2');
const WORKSPACE = path.join(CANDIDATE, 'workspace');
const CONTROL = path.join(BASE, 'agent45-control.cjs');
const JAVA_HOME = 'C:\\Program Files\\Eclipse Adoptium\\jdk-25.0.4.7-hotspot';
const COMPILER_HOME = 'C:\\Program Files\\Eclipse Adoptium\\jdk-8.0.492.9-hotspot';
const PINNED = {
  original: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  verifier: '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',
  reservations: 'af37d322c8a5b8e2261497c0d062dde77fb491685804393e9dd592e066bee288'
};
const units = [
  { id: 'mod-quickplay', name: 'ModQuickplay', option_fields: 1 },
  { id: 'mod-saturation', name: 'ModSaturation', option_fields: 5 },
  { id: 'mod-shields', name: 'ModShields', option_fields: 9 }
].map(u => ({ ...u, owner_root: 'com/lunarclient/apollo/mods/impl/' + u.name,
  source: 'com/lunarclient/apollo/mods/impl/' + u.name + '.java',
  predicted_entries: ['com/lunarclient/apollo/mods/impl/' + u.name + '.class'] }));

function requireThat(value, message) { if (!value) throw new Error(message); }
function hash(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function fileHash(file) { return hash(fs.readFileSync(file)); }
function writeJson(file, value) {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
}
function copyExact(source, destination) {
  fs.mkdirSync(path.dirname(destination), { recursive: true });
  fs.copyFileSync(source, destination, fs.constants.COPYFILE_EXCL);
  requireThat(fileHash(source) === fileHash(destination), 'Copy changed bytes: ' + source);
  return { source, destination: path.relative(CANDIDATE, destination).replace(/\\/g, '/'),
    bytes: fs.statSync(destination).size, sha256: fileHash(destination) };
}
function processRecord(id, executable, args, expectedExit = 0) {
  const dir = path.join(CANDIDATE, 'evidence/processes');
  fs.mkdirSync(dir, { recursive: true });
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, { cwd: ROOT, encoding: null, maxBuffer: 32 * 1024 * 1024, windowsHide: true });
  fs.writeFileSync(path.join(dir, id + '.stdout.log'), result.stdout || Buffer.alloc(0), { flag: 'wx' });
  fs.writeFileSync(path.join(dir, id + '.stderr.log'), result.stderr || Buffer.alloc(0), { flag: 'wx' });
  writeJson(path.join(dir, id + '.json'), { id, executable, arguments: args, working_directory: ROOT,
    started, finished: new Date().toISOString(), exit: result.status, signal: result.signal,
    error: result.error ? String(result.error) : null, expected_exit: expectedExit });
  requireThat(!result.error && result.status === expectedExit, 'Process failed: ' + id);
  return result.stdout.toString('utf8');
}

requireThat(!fs.existsSync(path.join(CANDIDATE, 'seal.json')), 'Candidate is already sealed');
requireThat(fs.realpathSync(ROOT).toLowerCase() === ROOT.toLowerCase(), 'Unexpected root');
requireThat(!fs.existsSync(WORKSPACE), 'Workspace exists; preserve it and investigate before retrying');
requireThat(fileHash(path.join(ROOT, 'lunar-original.jar')) === PINNED.original, 'Original JAR pin changed');
requireThat(fileHash(path.join(ROOT, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) === PINNED.verifier, 'Verifier pin changed');
requireThat(fileHash(path.join(COORD, 'reservations.json')) === PINNED.reservations, 'Reservation pin changed');

const validated = JSON.parse(processRecord('00-control-list', process.execPath, [CONTROL, ROOT, 'list', 'w30']));
requireThat(validated.worker === 'w30' && validated.source_count === 114, 'Unexpected shard');
const shard = JSON.parse(fs.readFileSync(path.join(COORD, 'shards/w30.json'), 'utf8'));
const reservations = JSON.parse(fs.readFileSync(path.join(COORD, 'reservations.json'), 'utf8'));
requireThat(reservations.admitted_count === 652, 'Unexpected admitted count');

const jarList = processRecord('01-original-jar-list', path.join(JAVA_HOME, 'bin/jar.exe'), ['tf', path.join(ROOT, 'lunar-original.jar')]);
const entries = jarList.split(/\r?\n/).filter(Boolean);
const classEntries = entries.filter(n => n.endsWith('.class'));
const allSelected = units.flatMap(u => u.predicted_entries);
for (const unit of units) {
  requireThat(shard.owner_roots.some(o => o.owner_key === unit.owner_root && o.source_files.length === 1 && o.source_files[0] === unit.source), 'Not owned by w30: ' + unit.owner_root);
  requireThat(!reservations.reserved_source_owner_roots.includes(unit.owner_root), 'Reserved owner: ' + unit.owner_root);
  for (const entry of unit.predicted_entries) requireThat(!reservations.reserved_entries.includes(entry), 'Reserved entry: ' + entry);
  unit.original_owner_closure = classEntries.filter(n => n === unit.owner_root + '.class' || n.startsWith(unit.owner_root + '$')).sort();
  requireThat(JSON.stringify(unit.original_owner_closure) === JSON.stringify(unit.predicted_entries), 'Unexpected owner closure: ' + unit.owner_root);
  unit.material_justification = `Complete authored Apollo configuration class with ${unit.option_fields} static option field(s), private constructor, and bounded static initialization; authentic dependency classes exist in the pinned original JAR. No source reconstruction or classfile rewriting is planned.`;
}

processRecord('02-owner-claim', process.execPath, [CONTROL, ROOT, 'claim', 'w30', ...allSelected]);

const preserved = [];
for (const [source, relative] of [
  [path.join(COORD, 'shards/w30.json'), 'pins/w30.json'],
  [path.join(COORD, 'reservations.json'), 'pins/reservations.json'],
  [path.join(COORD, 'plan-receipt.json'), 'pins/plan-receipt.json'],
  [CONTROL, 'pins/agent45-control.cjs'],
  [path.join(BASE, 'recovery-45-push-branch-v2.cjs'), 'pins/recovery-45-push-branch-v2.cjs'],
  [path.join(ROOT, 'lunar-original.jar'), 'workspace/lunar-original.jar']
]) preserved.push(copyExact(source, path.join(CANDIDATE, relative)));
for (const name of ['RecoveredClassVerifier.java', 'OriginalRoundtrip.java', 'OriginalSourceCompiler.java']) {
  const relative = 'fabric-mod/tools/deobfuscation/' + name;
  preserved.push(copyExact(path.join(ROOT, relative), path.join(WORKSPACE, relative)));
}
for (const unit of units) {
  const source = path.join(ROOT, shard.source_root, unit.source);
  const pinnedSource = validated.files.find(f => f.source === unit.source);
  requireThat(fileHash(source) === pinnedSource.sha256, 'Source pin changed');
  preserved.push(copyExact(source, path.join(WORKSPACE, 'sources-original', unit.source)));
  preserved.push(copyExact(source, path.join(WORKSPACE, 'sources', unit.source)));
  unit.source_sha256 = pinnedSource.sha256;
  const claimPath = path.join(COORD, 'owner-claims', hash(unit.owner_root) + '.json');
  const claim = JSON.parse(fs.readFileSync(claimPath, 'utf8'));
  requireThat(claim.worker === 'w30' && claim.owner_root === unit.owner_root, 'Claim mismatch');
  preserved.push(copyExact(claimPath, path.join(CANDIDATE, 'evidence/claims', unit.id + '.json')));
  unit.manifest = 'batches/' + unit.id + '-r1.json';
  unit.output = 'fabric-mod/build/' + unit.id + '-r1';
  writeJson(path.join(WORKSPACE, unit.manifest), {
    schema: 'original-roundtrip-batch-v1', id: 'w30-' + unit.id + '-r1', release: 8,
    sourceRoot: 'sources', sources: [unit.source], classpath: ['lunar-original.jar'],
    hiddenClasspathClasses: allSelected.map(n => n.slice(0, -6).replace(/\//g, '.'))
  });
}

const compilerFiles = [];
for (const [home, names] of [[COMPILER_HOME, ['release', 'bin/javac.exe', 'bin/java.exe', 'lib/tools.jar', 'jre/lib/rt.jar']],
  [JAVA_HOME, ['release', 'bin/java.exe', 'lib/modules']]]) {
  for (const name of names) {
    const file = path.join(home, name);
    requireThat(fs.existsSync(file), 'Required JDK file missing: ' + file);
    compilerFiles.push({ path: file, bytes: fs.statSync(file).size, sha256: fileHash(file) });
    if (name === 'release') preserved.push(copyExact(file, path.join(CANDIDATE, home === COMPILER_HOME ? 'evidence/jdk8-release.txt' : 'evidence/jdk25-release.txt')));
  }
}

writeJson(path.join(CANDIDATE, 'selection.json'), {
  schema: 'agent45-w30-selection-v1', worker: 'w30', base_commit: 'f8611c855ef8e9f13948b6e7dbd92c4035567efa',
  scope: 'Three complete unreserved w30 owner roots; all original and emitted nested entries remain in each measured scope.',
  admitted_count_at_selection: 652, pins: PINNED, units,
  supplier: { path: 'workspace/lunar-original.jar', sha256: PINNED.original,
    role: 'Byte-exact copy of original JAR, used both as authentic compiler dependency supplier and unchanged strict oracle.',
    hidden_binary_names: allSelected.map(n => n.slice(0, -6).replace(/\//g, '.')),
    exclusion_policy: 'Unchanged OriginalSourceCompiler lookup-only exclusions of all three selected entries. JAR bytes are unchanged.' },
  compiler_home: COMPILER_HOME, runner_java_home: JAVA_HOME, compiler_files: compilerFiles,
  qualifications: { target_classes_loaded_or_executed: false, classfile_rewriting: false,
    source_edits: false, whole_client_parity: false, source_text_identity_proven: false,
    admission_performed: false, peers_used: false }
});
writeJson(path.join(CANDIDATE, 'evidence/preserved-inputs.json'), preserved);
writeJson(path.join(CANDIDATE, 'evidence/jdk-fingerprints.json'), compilerFiles);
writeJson(path.join(CANDIDATE, 'evidence/original-entry-inventory.json'), {
  original_jar_sha256: PINNED.original, jar_entries: entries.length, original_class_entries: classEntries.length,
  selected_owner_closures: units.map(u => ({ owner_root: u.owner_root, entries: u.original_owner_closure })),
  complete_listing: 'evidence/processes/01-original-jar-list.stdout.log'
});
writeJson(path.join(CANDIDATE, 'evidence/prior-development-failures.json'), {
  qualification: 'Historical read-only exploration failures before this evidence directory existed; no target compilation occurred and no unit was claimed during those attempts. Exact old stdout/stderr logs were not captured in files.',
  attempts: [
    { action: 'Source search with rg', outcome: 'rg was unavailable; used PowerShell enumeration.' },
    { action: 'Original JAR listing via node execFileSync jar tf', outcome: 'Default stdout buffer exceeded (ENOBUFS); target was not executed. This preparation preserves a fresh successful complete listing using a 32 MiB buffer.' },
    { action: 'Python ZIP inspection', outcome: 'Python was unavailable; used System.IO.Compression instead.' },
    { action: 'PowerShell reservation query', outcome: 'Parse error from piping foreach directly; no files were changed.' }
  ]
});
console.log(JSON.stringify({ status: 'PREPARED', units: units.map(u => u.id), all_selected_entries: allSelected }));
