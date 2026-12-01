'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const evidence = path.join(task, 'evidence');
const commands = path.join(evidence, 'commands');
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const jar = path.join(root, 'lunar-original.jar');
const probes = JSON.parse(fs.readFileSync(path.join(task, 'evidence/individual-probes.json'), 'utf8'));
const selected = probes.rows.filter(row => row.compileExit === 0 && row.emitted.length === 1);

function sha(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
function mkdir(dir) { fs.mkdirSync(dir, { recursive: true }); }
function writeNew(file, value) {
  if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`);
  mkdir(path.dirname(file));
  fs.writeFileSync(file, value);
}

const rows = [];
for (const row of selected) {
  const n = String(row.slot).padStart(2, '0');
  const fqcn = row.owner.replaceAll('/', '.');
  const candidateRoot = path.join(build, 'individual', `slot-${n}`, 'classes');
  for (const [label, classpath, target] of [
    ['original', jar, fqcn],
    ['candidate', candidateRoot, fqcn]
  ]) {
    const stem = path.join(commands, `reconcile-javap-${n}-${label}`);
    const stdoutPath = `${stem}.stdout.txt`;
    const stderrPath = `${stem}.stderr.txt`;
    const args = ['-p', '-c', '-s', '-v', '-classpath', classpath, target];
    const started = new Date().toISOString();
    const result = cp.spawnSync(path.join(jdk21, 'bin/javap.exe'), args, {
      cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true
    });
    writeNew(stdoutPath, result.stdout || '');
    writeNew(stderrPath, result.stderr || '');
    const receipt = {
      schema: 'profile-persistence-reconcile-javap-v1', slot: row.slot, owner: row.owner,
      label, executable: path.join(jdk21, 'bin/javap.exe'), args, cwd: root,
      started, ended: new Date().toISOString(), exit: result.status, signal: result.signal,
      error: result.error ? String(result.error) : null,
      input: { path: label === 'original' ? 'lunar-original.jar' : rel(candidateRoot),
        sha256: label === 'original' ? sha(jar) : null },
      stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
      stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) }
    };
    const receiptPath = `${stem}.json`;
    writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
    rows.push({ slot: row.slot, label, exit: result.status, stdout: rel(stdoutPath), stderr: rel(stderrPath), receipt: rel(receiptPath) });
  }
}

writeNew(path.join(evidence, 'reconcile-javap-results.json'), JSON.stringify({
  schema: 'profile-persistence-reconcile-javap-results-v1', jar: { path: 'lunar-original.jar', sha256: sha(jar) }, rows
}, null, 2) + '\n');
console.log(JSON.stringify(rows, null, 2));
