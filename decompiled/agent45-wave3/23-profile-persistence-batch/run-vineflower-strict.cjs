'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch/vineflower-targets');
const evidence = path.join(task, 'evidence');
const commands = path.join(evidence, 'commands');
const original = path.join(root, 'lunar-original.jar');
const current = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const historical = path.join(root, 'decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java');
const compiled = JSON.parse(fs.readFileSync(path.join(evidence, 'vineflower-target-compilation.json'), 'utf8'));
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';

function sha(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
function mkdir(dir) { fs.mkdirSync(dir, { recursive: true }); }
function writeNew(file, value) {
  if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`);
  mkdir(path.dirname(file)); fs.writeFileSync(file, value);
}
function parse(file) { return JSON.parse(fs.readFileSync(file, 'utf8')); }

const rows = [];
for (const row of compiled.rows) {
  if (row.compileExit !== 0 || row.emitted.length !== 1) continue;
  const n = String(row.slot).padStart(2, '0');
  const classes = path.join(build, `slot-${n}`, 'classes');
  for (const [name, verifier] of [['current', current], ['historical', historical]]) {
    const out = path.join(build, 'strict', `slot-${n}`, name);
    const report = path.join(out, 'strict.json');
    mkdir(out);
    const args = ['-Xmx768m', verifier, '--original', original, '--recompiled', classes, '--output', report];
    const started = new Date().toISOString();
    const result = cp.spawnSync(jdk21, args, {
      cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true
    });
    const stdoutPath = path.join(commands, `strict-vineflower-${n}-${name}.stdout.txt`);
    const stderrPath = path.join(commands, `strict-vineflower-${n}-${name}.stderr.txt`);
    writeNew(stdoutPath, result.stdout || '');
    writeNew(stderrPath, result.stderr || '');
    if (!fs.existsSync(report)) throw new Error(`Verifier did not produce ${rel(report)}`);
    const data = parse(report);
    const receipt = {
      schema: 'profile-persistence-vineflower-strict-invocation-v1', slot: row.slot, owner: row.owner,
      verifier: name, executable: jdk21, args, cwd: root, started, ended: new Date().toISOString(),
      exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
      originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(original).size, sha256: sha(original) },
      verifierSource: { path: rel(verifier), bytes: fs.statSync(verifier).size, sha256: sha(verifier) },
      emittedRoot: rel(classes), emitted: row.emitted,
      stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
      stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) },
      report: { path: rel(report), bytes: fs.statSync(report).size, sha256: sha(report) },
      selected: data.selected, matched: data.matched, mismatched: data.mismatched, unresolved: data.unresolved,
      original_missing: data.original_missing, selected_scope_matches: data.selected_scope_matches,
      errors: data.errors, target_classes_loaded_or_executed: data.target_classes_loaded_or_executed,
      policy: data.policy
    };
    const receiptPath = path.join(commands, `strict-vineflower-${n}-${name}.json`);
    writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
    rows.push({ slot: row.slot, owner: row.owner, verifier: name, exit: result.status,
      selected: data.selected, matched: data.matched, mismatched: data.mismatched,
      unresolved: data.unresolved, original_missing: data.original_missing,
      selected_scope_matches: data.selected_scope_matches, report: rel(report), receipt: rel(receiptPath),
      errors: data.errors || [] });
  }
}
writeNew(path.join(evidence, 'vineflower-strict-results.json'), JSON.stringify({
  schema: 'profile-persistence-vineflower-strict-results-v1', originalJarSha256: sha(original),
  verifierSources: { current: sha(current), historical: sha(historical) }, rows
}, null, 2) + '\n');
console.log(JSON.stringify(rows, null, 2));
