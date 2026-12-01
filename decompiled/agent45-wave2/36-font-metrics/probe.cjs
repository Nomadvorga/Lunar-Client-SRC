// Compile and compare only the isolated glyph-metrics dependency. No target execution.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const { spawnSync } = require('child_process');
const root = path.resolve(__dirname, '../../..');
const evidence = path.join(__dirname, 'experiments/leaf-evidence');
if (fs.existsSync(evidence)) throw new Error('Preserve existing leaf evidence');
fs.mkdirSync(evidence, { recursive: true });
const classes = path.join(evidence, 'classes');
const empty = path.join(evidence, 'empty-input');
const tooling = path.join(evidence, 'verifier-classes');
for (const p of [classes, empty, tooling]) fs.mkdirSync(p);
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const glyph = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const source = path.join(__dirname, 'experiments/leaf-source', glyph + '.java');
const verifier = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const original = path.join(__dirname, 'attempt03/original-classes');
const commands = [];
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const pin = p => ({ path: path.relative(root, p).replaceAll('\\', '/'), bytes: fs.statSync(p).size, sha256: hash(fs.readFileSync(p)) });
const inputPins = [pin(source), pin(verifier), pin(path.join(original, glyph + '.class'))];
function writeJson(name, data) { fs.writeFileSync(path.join(evidence, name), JSON.stringify(data, null, 2) + '\n', { flag: 'wx' }); }
function run(label, executable, args, expectedExit) {
  const r = spawnSync(path.join(jdk, executable + '.exe'), args, { cwd: root, encoding: 'utf8', windowsHide: true, maxBuffer: 16 * 1024 * 1024 });
  fs.writeFileSync(path.join(evidence, label + '.stdout.txt'), r.stdout || '', { flag: 'wx' });
  fs.writeFileSync(path.join(evidence, label + '.stderr.txt'), r.stderr || '', { flag: 'wx' });
  commands.push({ label, executable: path.join(jdk, executable + '.exe'), arguments: args, cwd: root, exit: r.status, error: r.error?.message || null });
  fs.writeFileSync(path.join(evidence, 'commands.partial.json'), JSON.stringify(commands, null, 2) + '\n');
  if (r.status !== expectedExit) throw new Error(`${label}: expected ${expectedExit}, got ${r.status}`);
}
run('leaf-compile', 'javac', ['--release', '17', '-proc:none', '-Xlint:all', '-Werror', '-encoding', 'UTF-8', '-g:none', '-classpath', empty, '-sourcepath', empty, '-d', classes, source], 0);
run('verifier-compile', 'javac', ['--release', '17', '-proc:none', '-encoding', 'UTF-8', '-d', tooling, verifier], 0);
const strict = path.join(evidence, 'strict.json');
run('strict', 'java', ['-cp', tooling, 'RecoveredClassVerifier', '--original', original, '--recompiled', classes, '--output', strict], 1);
run('emitted-javap', 'javap', ['-p', '-c', '-s', '-v', '-classpath', classes, glyph.replaceAll('/', '.')], 0);
writeJson('commands.json', commands);
writeJson('input-pins.json', inputPins);
writeJson('emitted-identities.json', [pin(path.join(classes, glyph + '.class'))]);
const j = JSON.parse(fs.readFileSync(strict, 'utf8'));
console.log(JSON.stringify({ status: 'DEPENDENCY_PROBE_COMPLETE_STRICT_FAILURE_PRESERVED', compilerExit: 0, strictExit: 1, emitted: glyph + '.class', strictSummary: j.summary || null, targetExecutions: 0, completeOwnersRecovered: 0 }));
