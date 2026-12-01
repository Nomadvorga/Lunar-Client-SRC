'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const original = path.join(root, 'lunar-original.jar');
const current = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const historical = path.join(root, 'decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java');
const probes = JSON.parse(fs.readFileSync(path.join(task, 'evidence/individual-probes.json'), 'utf8'));
const selected = probes.rows.filter(row => row.compileExit === 0 && row.emitted.length === 1);
const originalHash = sha(original);

function sha(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
function mkdir(dir) { fs.mkdirSync(dir, { recursive: true }); }
function write(file, value) { mkdir(path.dirname(file)); fs.writeFileSync(file, value); }
function writeNew(file, value) { if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`); write(file, value); }
function copyTree(source, destination) {
  for (const entry of fs.readdirSync(source, { withFileTypes: true })) {
    const from = path.join(source, entry.name), to = path.join(destination, entry.name);
    if (entry.isDirectory()) copyTree(from, to); else { mkdir(path.dirname(to)); fs.copyFileSync(from, to); }
  }
}
function parseReport(file) { return JSON.parse(fs.readFileSync(file, 'utf8')); }

const rows = [];
for (const row of selected) {
  const n = String(row.slot).padStart(2, '0');
  const sourceClasses = path.join(build, 'individual', `slot-${n}`, 'classes');
  for (const [name, verifier] of [['current', current], ['historical', historical]]) {
    const stage = path.join(build, 'strict', `slot-${n}`, name);
    const classes = path.join(stage, 'classes');
    const report = path.join(stage, 'strict.json');
    mkdir(classes);
    copyTree(sourceClasses, classes);
    const args = ['-Xmx768m', verifier, '--original', original, '--recompiled', classes, '--output', report];
    const started = new Date().toISOString();
    const result = cp.spawnSync(path.join(jdk21, 'bin/java.exe'), args, { cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true });
    const stdoutPath = path.join(task, 'evidence/commands', `strict-${n}-${name}.stdout.txt`);
    const stderrPath = path.join(task, 'evidence/commands', `strict-${n}-${name}.stderr.txt`);
    writeNew(stdoutPath, result.stdout || ''); writeNew(stderrPath, result.stderr || '');
    if (!fs.existsSync(report)) throw new Error(`Verifier did not produce report for slot ${row.slot}/${name}`);
    const data = parseReport(report);
    const receipt = {
      schema: 'profile-persistence-strict-invocation-v1', slot: row.slot, verifier: name,
      executable: path.join(jdk21, 'bin/java.exe'), args, cwd: root, started, ended: new Date().toISOString(),
      exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
      originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(original).size, sha256: sha(original) },
      verifierSource: { path: rel(verifier), bytes: fs.statSync(verifier).size, sha256: sha(verifier) },
      emittedRoot: rel(classes), emitted: row.emitted,
      stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
      stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) },
      report: { path: rel(report), bytes: fs.statSync(report).size, sha256: sha(report) },
      selected: data.selected, matched: data.matched, mismatched: data.mismatched, unresolved: data.unresolved,
      original_missing: data.original_missing, selected_scope_matches: data.selected_scope_matches, errors: data.errors,
      target_classes_loaded_or_executed: data.target_classes_loaded_or_executed,
      policy: data.policy
    };
    const receiptPath = path.join(task, 'evidence/commands', `strict-${n}-${name}.json`);
    writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
    rows.push({ slot: row.slot, owner: row.owner, verifier: name, exit: result.status, selected: data.selected, matched: data.matched, mismatched: data.mismatched, unresolved: data.unresolved, original_missing: data.original_missing, selected_scope_matches: data.selected_scope_matches, report: rel(report), receipt: rel(receiptPath), errors: data.errors || [] });
  }
}

writeNew(path.join(task, 'evidence/strict-results.json'), JSON.stringify({ schema: 'profile-persistence-strict-results-v1', originalJarSha256: originalHash, verifierSources: { current: sha(current), historical: sha(historical) }, selected: selected.map(row => ({ slot: row.slot, owner: row.owner, emitted: row.emitted })), rows }, null, 2) + '\n');
console.log(JSON.stringify(rows, null, 2));
