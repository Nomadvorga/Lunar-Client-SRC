'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const compilerSource = path.join(root, 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java');
const compilerClasses = path.join(build, 'tools/compiler17');
const compilerMain = path.join(compilerClasses, 'OriginalSourceCompiler.class');
const input = JSON.parse(fs.readFileSync(path.join(task, 'evidence/input-pins.json'), 'utf8'));
const output = path.join(build, 'filtered-all/classes');
const emptySourcepath = path.join(build, 'empty-sourcepath');
const exclusions = [
  'com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
];
fs.mkdirSync(compilerClasses, { recursive: true });
fs.mkdirSync(output, { recursive: true });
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

function record(label, executable, args) {
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, { cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true });
  const ended = new Date().toISOString();
  const stem = path.join(task, 'evidence/commands', label);
  const stdoutPath = `${stem}.stdout.txt`;
  const stderrPath = `${stem}.stderr.txt`;
  writeNew(stdoutPath, result.stdout || '');
  writeNew(stderrPath, result.stderr || '');
  const receipt = {
    executable, args, cwd: root, started, ended,
    exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha256(stdoutPath) },
    stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha256(stderrPath) }
  };
  const receiptPath = `${stem}.json`;
  writeNew(receiptPath, JSON.stringify(receipt, null, 2) + '\n');
  return { result, receiptPath, receipt };
}

if (!fs.existsSync(compilerMain)) {
  const toolCompile = record('compile-tool-compiler17', path.join(jdk17, 'bin/javac.exe'), [
    '-g:none', '-proc:none', '-d', compilerClasses, compilerSource
  ]);
  if (toolCompile.result.status !== 0) throw new Error(`Compiler worker javac failed; see ${rel(toolCompile.receiptPath)}`);
}

const sources = input.sourceCopies.map(row => path.join(root, row.path));
const args = [
  '-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', '17',
  '-sourcepath', emptySourcepath, '-classpath', path.join(root, 'lunar-original.jar'),
  '-d', output, ...sources
];
const argvPath = path.join(task, 'evidence/filtered-all-compiler-argv17.nul');
writeNew(argvPath, args.join('\0'));
const inputsPath = path.join(task, 'evidence/filtered-all-compiler-inputs17.json');
writeNew(inputsPath, JSON.stringify({
  sources: input.sourceCopies.map(row => ({ path: row.path, bytes: row.bytes, sha256: row.sha256 })),
  originalJar: { path: 'lunar-original.jar', bytes: fs.statSync(path.join(root, 'lunar-original.jar')).size, sha256: sha256(path.join(root, 'lunar-original.jar')) },
  release: 17, annotationProcessing: false, implicitSourceCompilation: false,
  sourcepath: rel(emptySourcepath), exclusions,
  compilerWorker: { path: 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java', sha256: sha256(compilerSource) },
  compilerWorkerClass: { path: rel(compilerMain), sha256: sha256(compilerMain) },
  argv: args
}, null, 2) + '\n');

const call = record('compile-filtered-all-jdk17', path.join(jdk17, 'bin/java.exe'), [
  '-Xmx1024m', '-cp', compilerClasses, 'OriginalSourceCompiler', '--arguments', argvPath,
  '--source-count', String(sources.length), '--hidden-classes', exclusions.join(',')
]);
const entries = [];
function walk(dir) {
  if (!fs.existsSync(dir)) return;
  for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
    const file = path.join(dir, entry.name);
    if (entry.isDirectory()) walk(file);
    else if (file.endsWith('.class')) entries.push(file);
  }
}
walk(output);
entries.sort();
const emitted = [];
for (const file of entries) {
  const entry = path.relative(output, file).replaceAll('\\', '/');
  const destination = path.join(task, 'artifacts/filtered-all', entry.replaceAll('/', path.sep));
  fs.mkdirSync(path.dirname(destination), { recursive: true });
  fs.copyFileSync(file, destination);
  emitted.push({ entry, bytes: fs.statSync(file).size, sha256: sha256(file), buildPath: rel(file), artifactPath: rel(destination) });
}
const emission = {
  schema: 'profile-persistence-filtered-emission-v1',
  compileExit: call.result.status,
  compilerReceipt: rel(call.receiptPath),
  exclusions,
  sources: input.sourceCopies.map(row => ({ slot: row.slot, owner: row.owner, source: row.path })),
  emitted,
  compilerWorkerStdout: call.result.stdout || '',
  compilerWorkerStderr: call.result.stderr || ''
};
writeNew(path.join(task, 'evidence/filtered-all-emission-jdk17.json'), JSON.stringify(emission, null, 2) + '\n');
console.log(JSON.stringify({ compileExit: call.result.status, emitted: emitted.map(row => row.entry), exclusions, receipt: rel(call.receiptPath), workerOutput: call.result.stdout }, null, 2));
