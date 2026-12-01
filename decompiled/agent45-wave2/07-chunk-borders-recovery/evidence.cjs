const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const root = path.resolve(__dirname, '../../..');
const own = __dirname;
const build = path.join(root, 'fabric-mod/build/agent45-wave2/07-chunk-borders-recovery');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const abs = p => path.resolve(root, p);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function write(p, b) {
  const dest = path.resolve(own, p);
  if (!dest.startsWith(own + path.sep)) throw Error('Outside owned directory');
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.writeFileSync(dest, b);
}
const json = (p, d) => write(p, JSON.stringify(d, null, 2) + '\n');
const pin = p => ({ path: p, bytes: fs.statSync(abs(p)).size, sha256: sha(fs.readFileSync(abs(p))) });
function run(name, executable, args, role) {
  const commandFile = path.join(own, `evidence/${name}.command.json`);
  if (fs.existsSync(commandFile)) throw Error('Refuse repeated evidence name: ' + name);
  json(`evidence/${name}.command.json`, { executable, executableSha256: sha(fs.readFileSync(executable)), arguments: args, cwd: root, role, shell: false });
  const result = cp.spawnSync(executable, args, { cwd: root, encoding: 'utf8', maxBuffer: 32 * 1024 * 1024, windowsHide: true });
  write(`evidence/${name}.stdout.log`, result.stdout || '');
  write(`evidence/${name}.stderr.log`, result.stderr || '');
  const receipt = { exitCode: result.status, signal: result.signal, error: result.error ? String(result.error) : null, stdoutSha256: sha(Buffer.from(result.stdout || '')), stderrSha256: sha(Buffer.from(result.stderr || '')) };
  json(`evidence/${name}.result.json`, receipt);
  console.log(JSON.stringify({ name, ...receipt }));
  return receipt;
}
module.exports = { fs, path, cp, root, own, build, jdk, abs, sha, write, json, pin, run };

if (require.main === module) {
  const selection = JSON.parse(fs.readFileSync(path.join(own, 'selection.json')));
  json('evidence/initial-inputs.json', ['lunar-original.jar', 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java', ...selection.candidates.map(c => 'decompiled/render-complete/readable/' + c.owner + '.java')].map(pin));
  run('javac-version', jdk + '/bin/javac.exe', ['-version'], 'Compiler version query; no target execution');
  for (const [i, c] of selection.candidates.entries()) {
    run(['event', 'key-event', 'module'][i] + '-original-javap', jdk + '/bin/javap.exe', ['-classpath', abs('lunar-original.jar'), '-p', '-s', '-c', '-v', c.owner.replaceAll('/', '.')], 'Original bytecode and bootstrap inspection; target is not loaded');
  }
}
