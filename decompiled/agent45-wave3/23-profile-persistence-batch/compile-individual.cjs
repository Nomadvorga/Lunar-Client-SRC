'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const compilerClasses = path.join(build, 'tools/compiler17');
const input = JSON.parse(fs.readFileSync(path.join(task, 'evidence/input-pins.json'), 'utf8'));
const exclusions = [
  'com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
];
const emptySourcepath = path.join(build, 'empty-sourcepath');
fs.mkdirSync(emptySourcepath, { recursive: true });

function sha256(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
function writeNew(file, value) { if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`); fs.mkdirSync(path.dirname(file), { recursive: true }); fs.writeFileSync(file, value); }
function walk(dir) {
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    const file = path.join(dir, entry.name);
    return entry.isDirectory() ? walk(file) : [file];
  }).filter(file => file.endsWith('.class')).sort();
}
function run(label, executable, args) {
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, { cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true });
  const stem = path.join(task, 'evidence/commands', label);
  const stdoutPath = `${stem}.stdout.txt`, stderrPath = `${stem}.stderr.txt`;
  writeNew(stdoutPath, result.stdout || ''); writeNew(stderrPath, result.stderr || '');
  const receipt = { executable, args, cwd: root, started, ended: new Date().toISOString(), exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha256(stdoutPath) }, stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha256(stderrPath) } };
  const receiptPath = `${stem}.json`; writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
  return { result, receiptPath };
}

const rows = [];
for (const source of input.sourceCopies) {
  const n = String(source.slot).padStart(2, '0');
  const out = path.join(build, 'individual', `slot-${n}`, 'classes');
  fs.mkdirSync(out, { recursive: true });
  const sourcePath = path.join(root, source.path);
  const argv = ['-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', '17', '-sourcepath', emptySourcepath,
    '-classpath', path.join(root, 'lunar-original.jar'), '-d', out, sourcePath];
  const argvPath = path.join(task, 'evidence', `individual-${n}-compiler-argv.nul`);
  writeNew(argvPath, argv.join('\0'));
  const inputPath = path.join(task, 'evidence', `individual-${n}-compiler-inputs.json`);
  writeNew(inputPath, JSON.stringify({ slot: source.slot, owner: source.owner, source: source, argv, exclusions, originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(path.join(root, 'lunar-original.jar')).size, sha256: sha256(path.join(root, 'lunar-original.jar')) } }, null, 2) + '\n');
  const call = run(`compile-individual-${n}`, path.join(jdk17, 'bin/java.exe'), ['-Xmx768m', '-cp', compilerClasses, 'OriginalSourceCompiler', '--arguments', argvPath, '--source-count', '1', '--hidden-classes', exclusions.join(',')]);
  const emitted = walk(out).map(file => {
    const entry = path.relative(out, file).replaceAll('\\', '/');
    const artifact = path.join(task, 'artifacts/individual', `slot-${n}`, entry.replaceAll('/', path.sep));
    fs.mkdirSync(path.dirname(artifact), { recursive: true }); fs.copyFileSync(file, artifact);
    return { entry, bytes: fs.statSync(file).size, sha256: sha256(file), buildPath: rel(file), artifactPath: rel(artifact) };
  });
  rows.push({ slot: source.slot, owner: source.owner, source: source.path, compileExit: call.result.status, emitted, compilerReceipt: rel(call.receiptPath), stdout: call.result.stdout || '', stderr: call.result.stderr || '' });
}
writeNew(path.join(task, 'evidence/individual-probes.json'), JSON.stringify({ schema: 'profile-persistence-individual-probes-v1', exclusions, rows }, null, 2) + '\n');
console.log(JSON.stringify(rows.map(row => ({ slot: row.slot, compileExit: row.compileExit, emitted: row.emitted.map(x => x.entry), stderr: row.stderr.slice(0, 300) })), null, 2));
