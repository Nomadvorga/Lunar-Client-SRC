'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const evidence = path.join(task, 'evidence');
const commands = path.join(evidence, 'commands');
const input = path.join(task, 'evidence/vineflower-target-input');
const output = path.join(task, 'sources-vineflower-targets');
const jar = path.join(root, 'lunar-original.jar');
const tool = path.join(root, 'decompiled/tools/vineflower/vineflower-1.12.0.jar');
const jarExe = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/jar.exe';
const javaExe = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe';
const selection = JSON.parse(fs.readFileSync(path.join(evidence, 'original-owner-closures.json'), 'utf8').replace(/^\uFEFF/, ''));
const selected = selection.selected;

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
function invoke(label, executable, args, cwd, timeout = 300000) {
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, {
    cwd, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout, windowsHide: true
  });
  const stem = path.join(commands, label);
  const stdoutPath = `${stem}.stdout.txt`, stderrPath = `${stem}.stderr.txt`;
  writeNew(stdoutPath, result.stdout || '');
  writeNew(stderrPath, result.stderr || '');
  const receipt = {
    executable, args, cwd, started, ended: new Date().toISOString(), exit: result.status,
    signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
    stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) }
  };
  writeNew(`${stem}.json`, JSON.stringify(receipt, null, 2) + '\n');
  if (result.status !== 0) throw new Error(`${label} failed: exit=${result.status}; see ${rel(stderrPath)}`);
  return receipt;
}

if (selection.status !== 'ALL_SELECTED_OWNER_CLOSURES_COMPLETE') throw new Error('Original owner closure manifest is incomplete.');
if (fs.existsSync(input) || fs.existsSync(output)) throw new Error('Refusing to reuse Vineflower target input/output.');
fs.mkdirSync(input, { recursive: true });
const entries = selected.flatMap(row => row.originalOwnerClosure);
const extractArgs = ['xf', jar, ...entries];
const extract = invoke('vineflower-target-extract', jarExe, extractArgs, input);
const extracted = entries.map(entry => {
  const file = path.join(input, entry.replaceAll('/', path.sep));
  if (!fs.existsSync(file)) throw new Error(`Missing extracted original class: ${entry}`);
  return { entry, path: rel(file), bytes: fs.statSync(file).size, sha256: sha(file) };
});
fs.mkdirSync(output, { recursive: true });
const decompileArgs = ['-Xmx2g', '-jar', tool, '--folder', '--log-level=WARN', '--thread-count=1',
  '--remove-synthetic=false', '--remove-bridge=false', '--hide-default-constructor=false', input, output];
const decompile = invoke('vineflower-target-decompile', javaExe, decompileArgs, root);
const sources = walk(output).filter(file => file.endsWith('.java')).map(file => ({
  path: rel(file), bytes: fs.statSync(file).size, sha256: sha(file)
}));
const missingSources = selected.map(row => `${row.entry.replace(/\.class$/, '.java')}`).filter(entry =>
  !sources.some(source => source.path.endsWith(entry)));
const report = {
  schema: 'profile-persistence-vineflower-targets-v1',
  originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(jar).size, sha256: sha(jar) },
  decompiler: { path: rel(tool), bytes: fs.statSync(tool).size, sha256: sha(tool) },
  inputRoot: rel(input), inputClasses: extracted,
  selected: selected.map(row => ({ slot: row.slot, entry: row.entry, originalOwnerClosure: row.originalOwnerClosure })),
  extractionReceipt: rel(path.join(commands, 'vineflower-target-extract.json')),
  decompileReceipt: rel(path.join(commands, 'vineflower-target-decompile.json')),
  outputRoot: rel(output), sourceCount: sources.length, sources, missingSources
};
writeNew(path.join(evidence, 'vineflower-targets.json'), JSON.stringify(report, null, 2) + '\n');
console.log(JSON.stringify({ sourceCount: sources.length, missingSources, sources }, null, 2));
