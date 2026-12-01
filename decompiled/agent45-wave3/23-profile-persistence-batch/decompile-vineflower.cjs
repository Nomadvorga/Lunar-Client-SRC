'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const evidence = path.join(task, 'evidence');
const commands = path.join(evidence, 'commands');
const output = path.join(task, 'sources-vineflower');
const jar = path.join(root, 'lunar-original.jar');
const tool = path.join(root, 'decompiled/tools/vineflower/vineflower-1.12.0.jar');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const probes = JSON.parse(fs.readFileSync(path.join(evidence, 'individual-probes.json'), 'utf8'));
const selected = probes.rows.filter(row => row.compileExit === 0 && row.emitted.length === 1);
const prefix = 'com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/';
const only = `^${prefix}(?:${selected.map(row => row.owner.slice(prefix.length)).join('|')})(?:\\$.*)?$`;

function sha(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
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

if (fs.existsSync(output)) throw new Error(`Refusing to write into existing output: ${output}`);
fs.mkdirSync(output, { recursive: true });
const args = ['-Xmx2g', '-jar', tool, '--folder', `--only=${only}`, jar, output];
const started = new Date().toISOString();
const result = cp.spawnSync(path.join(jdk17, 'bin/java.exe'), args, {
  cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 300000, windowsHide: true
});
const stdoutPath = path.join(commands, 'vineflower-decompile.stdout.txt');
const stderrPath = path.join(commands, 'vineflower-decompile.stderr.txt');
writeNew(stdoutPath, result.stdout || '');
writeNew(stderrPath, result.stderr || '');
const sources = walk(output).filter(file => file.endsWith('.java')).map(file => ({
  path: rel(file), bytes: fs.statSync(file).size, sha256: sha(file), basename: path.basename(file)
}));
const receipt = {
  schema: 'profile-persistence-vineflower-decompile-v1', executable: path.join(jdk17, 'bin/java.exe'), args,
  cwd: root, started, ended: new Date().toISOString(), exit: result.status, signal: result.signal,
  error: result.error ? String(result.error) : null,
  originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(jar).size, sha256: sha(jar) },
  decompiler: { path: rel(tool), bytes: fs.statSync(tool).size, sha256: sha(tool) },
  stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
  stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) },
  selected: selected.map(row => ({ slot: row.slot, owner: row.owner })), onlyPattern: only, output: rel(output), sources
};
writeNew(path.join(evidence, 'vineflower-decompile.json'), JSON.stringify(receipt, null, 2) + '\n');
console.log(JSON.stringify({ exit: result.status, output: rel(output), sourceCount: sources.length, sources, stdout: result.stdout, stderr: result.stderr }, null, 2));
