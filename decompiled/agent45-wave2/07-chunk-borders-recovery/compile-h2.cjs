const E = require('./evidence.cjs');
const { fs, path, abs, own, build, jdk, write, json, pin, run, sha } = E;
// Read-only use of existing ZIP/class metadata utilities. Their write/pin helpers are never called.
const binaryPath = 'decompiled/roundtrip-candidates/events-order-v9/binary.cjs';
const libPath = 'decompiled/roundtrip-candidates/events-order-v9/lib.cjs';
const B = require(abs(binaryPath));
const selected = JSON.parse(fs.readFileSync(path.join(own, 'selection.json'))).candidates[3];
if (!selected || selected.admitted) throw Error('No unadmitted action selection');
const owner = selected.owner;
const source = 'decompiled/render-complete/readable/' + owner + '.java';
const fork = 'sources-h2/' + owner + '.java';
if (fs.existsSync(path.join(own, fork)) || fs.existsSync(path.join(build, 'h2-raw'))) throw Error('Use fresh attempt');
write(fork, fs.readFileSync(abs(source)));
for (const d of ['h2-raw', 'tools', 'empty-classpath', 'empty-sourcepath']) fs.mkdirSync(path.join(build, d), { recursive: true });
const jarBytes = fs.readFileSync(abs('lunar-original.jar'));
const original = B.unzip(jarBytes);
const closure = [...original.keys()].filter(n => n === owner + '.class' || n.startsWith(owner + '$')).sort();
if (closure.length !== 1 || closure[0] !== owner + '.class') throw Error('Unexpected original owner closure');
const originalBytes = original.get(owner + '.class').get();
write('evidence/original-action.class', originalBytes);
json('evidence/h2-inputs.json', {
  role: 'Minimal unadmitted CHUNK_BORDERS keyboard-listener discriminator, one complete original-name source unit',
  source: pin(source), compilerInput: pin(path.relative(E.root, path.join(own, fork))),
  byteIdenticalFork: fs.readFileSync(abs(source)).equals(fs.readFileSync(path.join(own, fork))),
  originalArchive: { path: 'lunar-original.jar', bytes: jarBytes.length, sha256: sha(jarBytes) },
  originalClosure: closure.map(entry => ({ entry, bytes: original.get(entry).size, sha256: sha(original.get(entry).get()) })),
  dependencies: [], tools: [binaryPath, libPath, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'].map(pin),
  expectedEmittedClasses: closure, targetClassesLoadedOrExecuted: false
});
const compilation = run('h2-compile', jdk + '/bin/javac.exe', ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', path.join(build, 'empty-sourcepath'), '-classpath', path.join(build, 'empty-classpath'), '-d', path.join(build, 'h2-raw'), path.join(own, fork)], 'Compile complete original-name action enum with only JDK 17 APIs; no target execution');
if (compilation.exitCode !== 0) throw Error('H2 compilation failed');
function files(dir, prefix = '') {
  const result = new Map();
  for (const ent of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, ent.name), rel = prefix + ent.name;
    if (ent.isDirectory()) for (const [k, v] of files(p, rel + '/')) result.set(k, v);
    else result.set(rel, fs.readFileSync(p));
  }
  return result;
}
const emitted = files(path.join(build, 'h2-raw'));
const identities = [...emitted.keys()].sort();
if (JSON.stringify(identities) !== JSON.stringify(closure)) throw Error('Emitted closure differs');
const archive = B.zip(emitted);
write('evidence/h2-raw-classes.zip', archive);
const reloaded = B.unzip(fs.readFileSync(path.join(own, 'evidence/h2-raw-classes.zip')));
for (const [entry, bytes] of emitted) if (!reloaded.get(entry).get().equals(bytes)) throw Error('Archive readback failed');
json('evidence/h2-emitted.json', { compilerExitCode: compilation.exitCode, completeClosure: true, archive: 'evidence/h2-raw-classes.zip', archiveSha256: sha(archive), archiveReadback: true, classes: [...emitted].map(([entry, bytes]) => ({ entry, bytes: bytes.length, sha256: sha(bytes), metadata: B.info(bytes) })) });
const toolCompile = run('verifier-compile', jdk + '/bin/javac.exe', ['--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-classpath', path.join(build, 'empty-classpath'), '-sourcepath', path.join(build, 'empty-sourcepath'), '-d', path.join(build, 'tools'), abs('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')], 'Compile unchanged repository structural verifier in owned build tree');
if (toolCompile.exitCode !== 0) throw Error('Verifier compilation failed');
run('h2-strict', jdk + '/bin/java.exe', ['-Xmx512m', '-cp', path.join(build, 'tools'), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'), '--recompiled', path.join(build, 'h2-raw'), '--output', path.join(own, 'evidence/h2-strict-full.json')], 'Unchanged strict structural comparison, complete emission scope, static bytes only');
run('action-candidate-javap', jdk + '/bin/javap.exe', ['-classpath', path.join(build, 'h2-raw'), '-p', '-s', '-c', '-v', owner.replaceAll('/', '.')], 'Compiled enum readback without target loading');
