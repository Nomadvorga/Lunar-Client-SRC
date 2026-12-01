'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch/vineflower-targets');
const commands = path.join(task, 'evidence/commands');
const evidence = path.join(task, 'evidence');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const compilerClasses = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch/tools/compiler17');
const jar = path.join(root, 'lunar-original.jar');
const probes = JSON.parse(fs.readFileSync(path.join(evidence, 'individual-probes.json'), 'utf8'));
const excluded = [
  'com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
];
const sourceRoot = path.join(task, 'sources-vineflower-targets');
const emptySourcepath = path.join(build, 'empty-sourcepath');
const selected = probes.rows.filter(row => row.compileExit === 0 && row.emitted.length === 1);

function sha(file) { return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex'); }
function rel(file) { return path.relative(root, file).replaceAll('\\', '/'); }
function mkdir(dir) { fs.mkdirSync(dir, { recursive: true }); }
function writeNew(file, value) {
  if (fs.existsSync(file)) throw new Error(`Refusing overwrite: ${file}`);
  mkdir(path.dirname(file)); fs.writeFileSync(file, value);
}
function walk(dir) {
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    const file = path.join(dir, entry.name);
    return entry.isDirectory() ? walk(file) : [file];
  }).filter(file => file.endsWith('.class')).sort();
}
function run(label, executable, args) {
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, {
    cwd: root, encoding: 'utf8', maxBuffer: 64 * 1024 * 1024, timeout: 180000, windowsHide: true
  });
  const stem = path.join(commands, label);
  const stdoutPath = `${stem}.stdout.txt`, stderrPath = `${stem}.stderr.txt`;
  writeNew(stdoutPath, result.stdout || ''); writeNew(stderrPath, result.stderr || '');
  const receipt = {
    executable, args, cwd: root, started, ended: new Date().toISOString(), exit: result.status,
    signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: { path: rel(stdoutPath), bytes: fs.statSync(stdoutPath).size, sha256: sha(stdoutPath) },
    stderr: { path: rel(stderrPath), bytes: fs.statSync(stderrPath).size, sha256: sha(stderrPath) }
  };
  writeNew(`${stem}.json`, JSON.stringify(receipt, null, 2) + '\n');
  return { result, receipt: rel(`${stem}.json`) };
}

mkdir(emptySourcepath);
const rows = [];
for (const probe of selected) {
  const n = String(probe.slot).padStart(2, '0');
  const entry = probe.emitted[0].entry;
  const source = path.join(sourceRoot, entry.replace(/\.class$/, '.java'));
  if (!fs.existsSync(source)) throw new Error(`No isolated Vineflower source for slot ${probe.slot}: ${source}`);
  const classes = path.join(build, `slot-${n}`, 'classes');
  mkdir(classes);
  const argv = ['-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', '17',
    '-sourcepath', emptySourcepath, '-classpath', jar, '-d', classes, source];
  const argvPath = path.join(evidence, `vineflower-${n}-compiler-argv.nul`);
  writeNew(argvPath, argv.join('\0'));
  const inputPath = path.join(evidence, `vineflower-${n}-compiler-inputs.json`);
  writeNew(inputPath, JSON.stringify({
    slot: probe.slot, owner: probe.owner, source: { path: rel(source), bytes: fs.statSync(source).size, sha256: sha(source) },
    argv, excluded, originalJar: { path: 'lunar-original.jar', sha256: sha(jar) },
    emptySourcepath: rel(emptySourcepath), targetClassesLoadedOrExecuted: false
  }, null, 2) + '\n');
  const call = run(`compile-vineflower-${n}`, path.join(jdk17, 'bin/java.exe'),
    ['-Xmx768m', '-cp', compilerClasses, 'OriginalSourceCompiler', '--arguments', argvPath,
      '--source-count', '1', '--hidden-classes', excluded.join(',')]);
  const emissions = walk(classes).map(file => {
    const emittedEntry = path.relative(classes, file).replaceAll('\\', '/');
    const artifact = path.join(task, 'artifacts/vineflower', `slot-${n}`, emittedEntry.replaceAll('/', path.sep));
    mkdir(path.dirname(artifact)); fs.copyFileSync(file, artifact);
    return { entry: emittedEntry, bytes: fs.statSync(file).size, sha256: sha(file), buildPath: rel(file), artifactPath: rel(artifact) };
  });
  rows.push({ slot: probe.slot, owner: probe.owner, source: rel(source), sourceSha256: sha(source),
    compileExit: call.result.status, emitted: emissions, compilerReceipt: call.receipt,
    stdout: call.result.stdout || '', stderr: call.result.stderr || '' });
}
writeNew(path.join(evidence, 'vineflower-target-compilation.json'), JSON.stringify({
  schema: 'profile-persistence-vineflower-target-compilation-v1', originalJarSha256: sha(jar),
  compiler: 'Temurin javac 17 via unchanged OriginalSourceCompiler', exclusions: excluded, rows
}, null, 2) + '\n');
console.log(JSON.stringify(rows.map(({ slot, compileExit, emitted, stderr }) => ({
  slot, compileExit, emitted: emitted.map(x => x.entry), stderr
})), null, 2));
