'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const input = JSON.parse(fs.readFileSync(path.join(task, 'evidence/input-pins.json'), 'utf8'));
const emptySourcepath = path.join(build, 'empty-sourcepath');
fs.mkdirSync(emptySourcepath, { recursive: true });

function sha256(file) {
  return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
}

function rel(file) {
  return path.relative(root, file).replaceAll('\\', '/');
}

function writeNew(file, value) {
  if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, value);
}

function walk(dir) {
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    const file = path.join(dir, entry.name);
    return entry.isDirectory() ? walk(file) : [file];
  }).sort();
}

const javac = path.join(jdk17, 'bin/javac.exe');
const rows = [];
for (const source of input.sourceCopies) {
  const slot = source.slot;
  const sourcePath = path.join(root, source.path);
  const out = path.join(build, 'plain', `slot-${String(slot).padStart(2, '0')}`, 'classes');
  fs.mkdirSync(out, { recursive: true });
  const args = [
    '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', '17',
    '-sourcepath', emptySourcepath, '-classpath', path.join(root, 'lunar-original.jar'),
    '-d', out, sourcePath
  ];
  const started = new Date().toISOString();
  const result = cp.spawnSync(javac, args, { cwd: root, encoding: 'utf8', maxBuffer: 32 * 1024 * 1024, timeout: 120000, windowsHide: true });
  const ended = new Date().toISOString();
  const receipt = {
    slot, executable: javac, args, cwd: root, started, ended,
    exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
    source: { path: rel(sourcePath), bytes: fs.statSync(sourcePath).size, sha256: sha256(sourcePath) },
    classpath: { path: rel(path.join(root, 'lunar-original.jar')), bytes: fs.statSync(path.join(root, 'lunar-original.jar')).size, sha256: sha256(path.join(root, 'lunar-original.jar')) },
    sourcepath: rel(emptySourcepath),
    stdout: result.stdout || '', stderr: result.stderr || ''
  };
  const emitted = walk(out).filter(file => file.endsWith('.class')).map(file => ({
    entry: path.relative(out, file).replaceAll('\\', '/'), bytes: fs.statSync(file).size, sha256: sha256(file), path: rel(file)
  }));
  const artifactRoot = path.join(task, 'artifacts/plain', `slot-${String(slot).padStart(2, '0')}`);
  for (const row of emitted) {
    const sourceClass = path.join(out, row.entry.replaceAll('/', path.sep));
    const destination = path.join(artifactRoot, row.entry.replaceAll('/', path.sep));
    fs.mkdirSync(path.dirname(destination), { recursive: true });
    fs.copyFileSync(sourceClass, destination);
    row.artifact = rel(destination);
  }
  const stdoutPath = path.join(task, 'evidence/commands', `compile-plain-${String(slot).padStart(2, '0')}.stdout.txt`);
  const stderrPath = path.join(task, 'evidence/commands', `compile-plain-${String(slot).padStart(2, '0')}.stderr.txt`);
  writeNew(stdoutPath, receipt.stdout);
  writeNew(stderrPath, receipt.stderr);
  receipt.stdout = { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha256(stdoutPath) };
  receipt.stderr = { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha256(stderrPath) };
  const receiptPath = path.join(task, 'evidence/commands', `compile-plain-${String(slot).padStart(2, '0')}.json`);
  writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
  rows.push({ slot, source: source.path, compileExit: result.status, emitted, receipt: rel(receiptPath) });
}

writeNew(path.join(task, 'evidence/plain-probe.json'), JSON.stringify({
  schema: 'profile-persistence-plain-probe-v1', compiler: { executable: javac, release: 17 }, rows
}, null, 2) + '\n');
console.log(JSON.stringify(rows.map(row => ({ slot: row.slot, compileExit: row.compileExit, emitted: row.emitted.map(x => x.entry), receipt: row.receipt })), null, 2));
