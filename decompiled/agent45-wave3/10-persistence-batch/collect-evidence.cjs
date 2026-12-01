/* Offline evidence collection. Never loads or executes client classes. */
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');

const task = __dirname;
const repo = path.resolve(task, '../../..');
const rel = p => path.relative(repo, p).split(path.sep).join('/');
const abs = p => path.resolve(repo, p);
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const pin = p => ({ path: rel(p), bytes: fs.statSync(p).size, sha256: sha(p) });
const ensure = p => fs.mkdirSync(p, { recursive: true });
function owned(p) {
  const r = path.relative(task, p);
  if (r.startsWith('..') || path.isAbsolute(r)) throw Error('Write outside task: ' + p);
  return p;
}
function write(p, data) {
  owned(p); ensure(path.dirname(p));
  fs.writeFileSync(p, typeof data === 'string' || Buffer.isBuffer(data) ? data : JSON.stringify(data, null, 2) + '\n');
}
function json(p) { return JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, '')); }
function snapshot(p, dest) {
  owned(dest); ensure(path.dirname(dest)); fs.copyFileSync(p, dest);
  if (sha(p) !== sha(dest)) throw Error('Snapshot differs: ' + p);
  return { input: pin(p), snapshot: pin(dest) };
}
const commandRows = [];
function run(id, exe, args, workingDirectory = task) {
  const prefix = path.join(task, 'evidence/commands', id);
  if (fs.existsSync(prefix + '.json')) {
    const receipt = json(prefix + '.json');
    const stdoutPath = prefix + '.stdout.txt';
    const stderrPath = prefix + '.stderr.txt';
    if (!fs.existsSync(stdoutPath) || !fs.existsSync(stderrPath))
      throw Error('Existing command receipt lacks output files: ' + id);
    commandRows.push({ id, receipt: pin(prefix + '.json'), exit_code: receipt.exit_code });
    console.log(id + ': reused exit=' + receipt.exit_code);
    return { ...receipt, text: fs.readFileSync(stdoutPath, 'utf8') };
  }
  ensure(path.dirname(prefix));
  const started = new Date().toISOString();
  const result = cp.spawnSync(exe, args, { cwd: workingDirectory, encoding: null,
    windowsHide: true, maxBuffer: 96 * 1024 * 1024 });
  write(prefix + '.stdout.txt', result.stdout || Buffer.alloc(0));
  write(prefix + '.stderr.txt', result.stderr || Buffer.alloc(0));
  const receipt = { schema: 'persistence-offline-command-v1', id, started,
    ended: new Date().toISOString(), executable: pin(exe), arguments: args,
    working_directory: workingDirectory, exit_code: result.status, signal: result.signal,
    spawn_error: result.error ? result.error.message : null,
    stdout: pin(prefix + '.stdout.txt'), stderr: pin(prefix + '.stderr.txt'),
    shell: false, target_classes_loaded_or_executed: false, network: false };
  write(prefix + '.json', receipt);
  commandRows.push({ id, receipt: pin(prefix + '.json'), exit_code: result.status });
  console.log(id + ': exit=' + result.status);
  return { ...receipt, text: (result.stdout || Buffer.alloc(0)).toString('utf8') };
}

const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin';
const tools = Object.fromEntries(['java', 'javac', 'javap', 'jar'].map(n => [n, path.join(jdk, n + '.exe')]));
const jar = abs('lunar-original.jar');
const head = abs('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json');
const verifiers = {
  current: abs('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
  historical: abs('decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java')
};
const dependencies = [
  'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/lombok-1.18.30.jar',
  'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.guava/guava/33.3.1-jre/852f8b363da0111e819460021ca693cacca3e8db/guava-33.3.1-jre.jar',
  'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.code.gson/gson/2.11.0/527175ca6d81050b53bdd4c457a6d6e017626b0e/gson-2.11.0.jar',
  'fabric-mod/.gradle-user/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.27.0/91b2c29d8a6148b5e2e4930f070d4840e2e48e34/error_prone_annotations-2.27.0.jar'
].map(abs);
const candidates = [
  ['profile', 'com/moonsworth/lunar/client/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'],
  ['data-root', 'com/moonsworth/lunar/client/util/COIRICIRIIORIRCORHOHICHOHHHRHO'],
  ['resource-traversal', 'com/moonsworth/lunar/client/util/RHOOIOOIORIIOOICHOOIICOHORIIHI'],
  ['optionslc', 'com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
].map(([id, owner]) => ({ id, owner, source: abs('decompiled/render-complete/readable/' + owner + '.java') }));
const docs = [
  'decompiled/agent45-wave3/README.md', 'decompiled/agent45-wave3/dispatch.json',
  'fabric-mod/docs/deobfuscation/PROFILE-SETTINGS.md', 'fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md',
  'fabric-mod/docs/deobfuscation/LOCAL-PROFILES.md',
  'decompiled/agent45-wave2/11-enum-settings-recovery/prior-evidence/config-persistence-v11-retry-RESULT.md',
  'decompiled/agent45-wave2/14-migration-recovery/evidence/config-candidate-review.json'
].map(abs);
const observedSiblingFiles = [
  'decompiled/agent45-wave3/41-profile-storage-batch/evidence/inputs.json',
  'decompiled/agent45-wave3/41-profile-storage-batch/evidence/closure.json',
  'decompiled/agent45-wave3/41-profile-storage-batch/evidence/closures.json',
  'decompiled/agent45-wave3/23-profile-persistence-batch/evidence/input-pins.json',
  'decompiled/agent45-wave3/23-profile-persistence-batch/evidence/original-owner-closures.json'
].map(abs);
const protectedPaths = [jar, head, ...Object.values(verifiers), ...dependencies,
  ...Object.values(tools), ...candidates.map(c => c.source), ...docs, ...observedSiblingFiles];
write(path.join(task, 'evidence/inputs/protected-before.json'), protectedPaths.map(pin));
for (const p of docs) snapshot(p, path.join(task, 'evidence/context', path.basename(p)));
for (const p of observedSiblingFiles) snapshot(p, path.join(task, 'evidence/sibling-observations',
  p.includes('41-profile') ? '41-profile-storage' : '23-profile-persistence', path.basename(p)));
const localDeps = dependencies.map(p => {
  const result = snapshot(p, path.join(task, 'evidence/dependencies', path.basename(p)));
  return abs(result.snapshot.path);
});
const toolSources = Object.fromEntries(Object.entries(verifiers).map(([id, p]) => {
  const result = snapshot(p, path.join(task, 'evidence/tools', id, 'RecoveredClassVerifier.java'));
  return [id, abs(result.snapshot.path)];
}));
run('jdk17-java-version', tools.java, ['-version']);
run('jdk17-javac-version', tools.javac, ['-version']);
const list = run('original-jar-entry-list', tools.jar, ['tf', jar]);
if (list.exit_code !== 0) throw Error('Cannot list original jar');
const entries = list.text.split(/\r?\n/).filter(e => e.endsWith('.class'));
const entrySet = new Set(entries);
if (entrySet.size !== entries.length) throw Error('Duplicate original entries');

// Reconstruct head020 from the frozen baseline plus only its admitted contributions.
const ledger = new Map(), admissionInputs = [], contributionChecks = [];
function addManifest(p, expected) {
  const a = json(p); admissionInputs.push(pin(p));
  const rows = Array.isArray(a.classes) ? a.classes : Array.isArray(a.accepted) ? a.accepted :
    Array.isArray(a.entries) ? a.entries : Array.isArray(a.rows) ? a.rows :
    Array.isArray(a.archive?.members) ? a.archive.members :
    Array.isArray(a.archive?.entries) ? a.archive.entries : null;
  if (!Array.isArray(rows)) throw Error('No classes array in ' + p);
  const counts = { ordinary: 0, adapted: 0, union: rows.length };
  for (const r of rows) {
    const rawPipeline = r.pipeline || r.classification ||
      (a.ordinary === rows.length ? 'ordinary' : a.adapted === rows.length ? 'adapted' : '');
    const pipeline = rawPipeline === 'ordinary' || rawPipeline.startsWith('ordinary-') ? 'ordinary' :
      rawPipeline === 'adapted' || rawPipeline.startsWith('adapted-') ? 'adapted' : rawPipeline;
    if (!r.entry?.endsWith('.class') || !['ordinary', 'adapted'].includes(pipeline))
      throw Error('Unrecognized admitted row in ' + p);
    if (ledger.has(r.entry)) throw Error('Duplicate admitted identity ' + r.entry);
    ledger.set(r.entry, { entry: r.entry, pipeline, manifest: rel(p) });
    counts[pipeline]++;
  }
  if (expected && (counts.ordinary !== expected.ordinary || counts.adapted !== expected.adapted))
    throw Error('Contribution totals differ for ' + p);
  contributionChecks.push({ manifest: pin(p), counts });
}
const basePath = abs('decompiled/roundtrip-candidates/cycle-index-v8/class-index.json');
addManifest(basePath, { ordinary: 279, adapted: 223 });
const ninthPath = abs('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
const ninth = json(ninthPath); admissionInputs.push(pin(ninthPath));
if (sha(basePath) !== ninth.baseline.sha256) throw Error('Frozen baseline pin differs');
for (const contribution of ninth.contributions) {
  const p = abs(contribution.path);
  if (contribution.new_ordinary + contribution.new_adapted > 0) {
    addManifest(p, { ordinary: contribution.new_ordinary, adapted: contribution.new_adapted });
  } else admissionInputs.push(pin(p));
}
if (ledger.size !== ninth.current.union) throw Error('Ninth count differs');
const chain = [];
let cursor = head;
while (cursor !== ninthPath) {
  const a = json(cursor); admissionInputs.push(pin(cursor)); chain.push({ path: cursor, value: a });
  const previous = abs(a.previous.path);
  if (sha(previous) !== a.previous.sha256) throw Error('Previous ledger hash differs: ' + cursor);
  cursor = previous;
  if (chain.length > 30) throw Error('Admission chain is not bounded');
}
for (const { path: p, value: a } of chain.reverse()) {
  const contributionPath = abs(a.contribution.path);
  if (sha(contributionPath) !== a.contribution.sha256) throw Error('Contribution hash differs: ' + p);
  addManifest(contributionPath, { ordinary: a.contribution.new_ordinary, adapted: a.contribution.new_adapted });
  const counts = { ordinary: [...ledger.values()].filter(r => r.pipeline === 'ordinary').length,
    adapted: [...ledger.values()].filter(r => r.pipeline === 'adapted').length, union: ledger.size };
  if (JSON.stringify(counts) !== JSON.stringify(a.current)) throw Error('Ledger counts differ: ' + p);
}
const counts = { ordinary: [...ledger.values()].filter(r => r.pipeline === 'ordinary').length,
  adapted: [...ledger.values()].filter(r => r.pipeline === 'adapted').length, union: ledger.size };
write(path.join(task, 'evidence/overlap/admitted-head020.json'), {
  schema: 'independently-reconstructed-admission-head-v1', head: pin(head), counts,
  inputs: admissionInputs, contributions: contributionChecks,
  classes: [...ledger.values()].sort((a, b) => a.entry.localeCompare(b.entry))
});

const compileRows = [], closureRows = [];
const emptySource = path.join(task, 'evidence/empty-sourcepath'); ensure(emptySource);
const classpath = [jar, ...localDeps].join(path.delimiter);
for (const candidate of candidates) {
  const { id, owner, source } = candidate;
  const sourceCopy = path.join(task, 'evidence/candidates', id, 'source', owner + '.java');
  const sourcePins = snapshot(source, sourceCopy);
  const closure = entries.filter(e => e === owner + '.class' || e.startsWith(owner + '$'));
  if (!closure.length) throw Error('No original owner closure ' + owner);
  const originalDir = path.join(task, 'evidence/candidates', id, 'original'); ensure(originalDir);
  run('extract-' + id, tools.jar, ['xf', jar, ...closure], originalDir);
  const originalPins = closure.map(e => ({ entry: e, ...pin(path.join(originalDir, e)) }));
  const javap = run('javap-' + id, tools.javap, ['-classpath', jar, '-p', '-s', '-c', '-v', owner.replaceAll('/', '.')]);
  if (javap.exit_code !== 0) throw Error('javap failed ' + id);
  const classes = [...javap.text.matchAll(/^\s*#\d+ = Class\s+.*?\/\/ (.+)$/gm)]
    .map(m => m[1].trim()).filter((v, i, a) => a.indexOf(v) === i).sort();
  const members = [...javap.text.matchAll(/^\s*#\d+ = (?:Fieldref|Methodref|InterfaceMethodref)\s+.*?\/\/ (.+)$/gm)]
    .map(m => m[1].trim());
  const descriptors = [...javap.text.matchAll(/^\s*descriptor: (.+)$/gm)].map(m => m[1].trim());
  const depRows = classes.map(name => ({ name,
    supplier: name.startsWith('java/') || name.startsWith('javax/') ? 'JDK 17 modules' :
      entrySet.has(name + '.class') ? 'lunar-original.jar (dependency only)' :
      name.startsWith('com/google/common/') ? 'guava-33.3.1-jre.jar' :
      name === 'lombok/Generated' ? 'lombok-1.18.30.jar' :
      name.startsWith('com/google/gson/') ? 'gson-2.11.0.jar' : 'not resolved by this static dependency catalog' }));
  const row = { id, owner, source: sourcePins, original_owner_closure: originalPins,
    closure_rule: 'exact owner.class plus owner$*.class over complete original-JAR entry enumeration',
    admitted_overlap: closure.filter(e => ledger.has(e)).map(e => ledger.get(e)),
    javap_receipt: 'evidence/commands/javap-' + id + '.json', member_descriptors: descriptors,
    symbolic_member_references: members, class_references: depRows,
    dependency_suppliers_counted_as_recovered: false };
  closureRows.push(row);
  if (id === 'profile') {
    compileRows.push({ id, state: 'EXCLUDED_SIBLING_TASK41', compile_invoked: false,
      earlier_attempt: 'evidence/compile/compile-receipt.json',
      note: 'Earlier attempt is retained; missing Lombok was a classpath omission. Ownership exclusion is decisive.' });
    continue;
  }
  if (row.admitted_overlap.length) {
    compileRows.push({ id, state: 'EXCLUDED_ADMITTED_OVERLAP', compile_invoked: false }); continue;
  }
  const classesDir = path.join(task, 'evidence/candidates', id, 'classes'); ensure(classesDir);
  const compile = run('compile-' + id, tools.javac, ['--release', '17', '-proc:none', '-implicit:none',
    '-encoding', 'UTF-8', '-sourcepath', emptySource, '-classpath', classpath, '-d', classesDir, sourceCopy]);
  function walkClasses(dir) {
    return fs.readdirSync(dir, { withFileTypes: true }).flatMap(item => {
      const p = path.join(dir, item.name);
      return item.isDirectory() ? walkClasses(p) : item.name.endsWith('.class') ? [p] : [];
    });
  }
  const emitted = walkClasses(classesDir).map(p => ({ entry: path.relative(classesDir, p).split(path.sep).join('/'), ...pin(p) }));
  compileRows.push({ id, compile_invoked: true, exit_code: compile.exit_code, emitted,
    closure_complete: compile.exit_code === 0 && JSON.stringify(emitted.map(r => r.entry).sort()) === JSON.stringify(closure.slice().sort()),
    receipt: 'evidence/commands/compile-' + id + '.json' });

  // CFR omitted the checked-exception wrapper that is visible in the original
  // bytecode for this method. Preserve the readable source above, then test
  // only this statically evidenced repair as a separate candidate.
  if (id === 'resource-traversal') {
    const repairedId = 'resource-traversal-repaired';
    const repairedSource = path.join(task, 'evidence/candidates', id, 'repaired-source', owner + '.java');
    const originalText = fs.readFileSync(sourceCopy, 'utf8');
    const needle = '        Path path2 = path.resolve("assets").resolve(string);\n' +
      '        if (!Files.exists(path2, new LinkOption[0])) {\n' +
      '            Files.createDirectories(path2, new FileAttribute[0]);\n' +
      '        }';
    const replacement = '        try {\n' + needle + '\n' +
      '        } catch (Throwable throwable) {\n' +
      '            throw throwable;\n' +
      '        }';
    if (!originalText.includes(needle)) throw Error('Repair anchor missing for ' + id);
    write(repairedSource, originalText.replace(needle, replacement));
    write(path.join(task, 'evidence/candidates', id, 'repair-rationale.json'), {
      schema: 'persistence-static-repair-v1', candidate: id,
      source: pin(repairedSource), original_source: pin(sourceCopy),
      bytecode_evidence: 'evidence/commands/javap-resource-traversal.stdout.txt:477-517',
      repair: 'Wrap the existing method body in try/catch(Throwable) and rethrow the caught throwable; the original has an exception-table entry covering offsets 0..35 and a Throwable athrow at 38..40, while the readable source omitted that wrapper.',
      target_execution: false
    });
    const repairedDir = path.join(task, 'evidence/candidates', id, 'repaired-classes'); ensure(repairedDir);
    const repairedCompile = run('compile-' + repairedId, tools.javac, ['--release', '17', '-proc:none', '-implicit:none',
      '-encoding', 'UTF-8', '-sourcepath', emptySource, '-classpath', classpath, '-d', repairedDir, repairedSource]);
    const repairedEmitted = walkClasses(repairedDir).map(p => ({ entry: path.relative(repairedDir, p).split(path.sep).join('/'), ...pin(p) }));
    compileRows.push({ id: repairedId, source: pin(repairedSource), compile_invoked: true,
      exit_code: repairedCompile.exit_code, emitted: repairedEmitted,
      closure_complete: repairedCompile.exit_code === 0 && JSON.stringify(repairedEmitted.map(r => r.entry).sort()) === JSON.stringify(closure.slice().sort()),
      receipt: 'evidence/commands/compile-' + repairedId + '.json',
      statically_evidenced_repair: true });
  }
}
write(path.join(task, 'evidence/owner-closures.json'), { schema: 'persistence-owner-closures-v1', original_jar: pin(jar),
  original_class_entries: entries.length, admission_head: pin(head), admission_counts: counts, candidates: closureRows });
write(path.join(task, 'evidence/compile-summary.json'), { schema: 'persistence-compile-summary-v1',
  compiler: pin(tools.javac), classpath: [jar, ...localDeps].map(pin), rows: compileRows });

// Unchanged verifier programs run with no client JAR on their runtime classpaths.
const verifierClasses = {};
for (const [id, source] of Object.entries(toolSources)) {
  const out = path.join(task, 'evidence/tool-classes', id); ensure(out);
  const r = run('compile-verifier-' + id, tools.javac, ['--release', '17', '-proc:none', '-d', out, source]);
  if (r.exit_code !== 0) throw Error('Verifier did not compile: ' + id);
  verifierClasses[id] = out;
}
const fixture = path.join(task, 'evidence/controls');
for (const [id, value] of [['original', 7], ['mutated', 8]]) {
  const source = path.join(fixture, id, 'src/fixture/VerifierProbe.java');
  write(source, 'package fixture;\npublic final class VerifierProbe {\n  public static int value() { return ' + value + '; }\n}\n');
  const out = path.join(fixture, id, 'classes'); ensure(out);
  const r = run('compile-control-' + id, tools.javac, ['--release', '17', '-g:none', '-proc:none', '-d', out, source]);
  if (r.exit_code !== 0) throw Error('Control compilation failed');
}
const identity = path.join(fixture, 'identical/classes/fixture/VerifierProbe.class');
snapshot(path.join(fixture, 'original/classes/fixture/VerifierProbe.class'), identity);
const empty = path.join(fixture, 'empty/classes'); ensure(empty);
const strictRows = [];
function strict(id, original, recompiled, label, expected) {
  const output = path.join(task, 'evidence/strict', label + '-' + id + '.json');
  const r = run('strict-' + label + '-' + id, tools.java, ['-Xmx768m', '-cp', verifierClasses[id],
    'RecoveredClassVerifier', '--original', original, '--recompiled', recompiled, '--output', output]);
  const report = json(output);
  if (report.target_classes_loaded_or_executed !== false) throw Error('Unexpected verifier qualification');
  const summary = { label, verifier: id, exit_code: r.exit_code, selected: report.selected, matched: report.matched,
    mismatched: report.mismatched, unresolved: report.unresolved, original_missing: report.original_missing,
    selected_scope_matches: report.selected_scope_matches, errors: report.errors,
    report: pin(output), receipt: 'evidence/commands/strict-' + label + '-' + id + '.json',
    is_recovery_claim: false, expected };
  if (expected && (r.exit_code !== expected.exit || report.selected !== expected.selected ||
      report.matched !== expected.matched || report.mismatched !== expected.mismatched))
    throw Error('Control did not give expected result: ' + label + '/' + id);
  strictRows.push(summary);
}
for (const id of Object.keys(verifierClasses)) {
  strict(id, path.join(fixture, 'original/classes'), path.join(fixture, 'identical/classes'), 'identity-control',
    { exit: 0, selected: 1, matched: 1, mismatched: 0 });
  strict(id, path.join(fixture, 'original/classes'), path.join(fixture, 'mutated/classes'), 'mutation-negative',
    { exit: 1, selected: 1, matched: 0, mismatched: 1 });
  strict(id, jar, empty, 'empty-negative', { exit: 1, selected: 0, matched: 0, mismatched: 0 });
  for (const row of compileRows.filter(r => r.exit_code === 0 && r.closure_complete)) {
    strict(id, jar, path.join(task, 'evidence/candidates', row.id, 'classes'), 'candidate-' + row.id, null);
  }
}
write(path.join(task, 'evidence/strict-summary.json'), { schema: 'persistence-strict-summary-v1',
  policy_changed: false, runtime_target_execution: false, rows: strictRows });
const after = protectedPaths.map(pin);
const before = json(path.join(task, 'evidence/inputs/protected-before.json'));
write(path.join(task, 'evidence/inputs/protected-after.json'), after);
const changed = after.filter((r, i) => r.sha256 !== before[i].sha256 || r.bytes !== before[i].bytes);
write(path.join(task, 'evidence/inputs/protected-check.json'), { schema: 'persistence-protected-input-check-v1',
  checked: after.length, changed, status: changed.length ? 'FAIL' : 'PASS',
  qualification: 'Only these pinned inputs during this collection run; not a claim about earlier filesystem operations or other workers.' });
write(path.join(task, 'evidence/commands/index.json'), { schema: 'persistence-command-index-v1',
  script: pin(__filename), native_invocations: commandRows.length, commands: commandRows });
console.log(JSON.stringify({ admissionCounts: counts, originalClasses: entries.length,
  compiles: compileRows.map(r => ({ id: r.id, state: r.state, exit: r.exit_code, emitted: r.emitted?.length })),
  strict: strictRows.map(r => ({ label: r.label, verifier: r.verifier, exit: r.exit_code, matched: r.matched,
    mismatched: r.mismatched, selected: r.selected })), protectedChanged: changed.length }, null, 2));
