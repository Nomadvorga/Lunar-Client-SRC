const E = require('./evidence.cjs');
const { fs, path, abs, own, build, jdk, json, write, pin, run, sha } = E;
const B = require(abs('decompiled/roundtrip-candidates/events-order-v9/binary.cjs'));
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const selected = JSON.parse(fs.readFileSync(path.join(own, 'selection.json'))).candidates[3];
const owner = selected.owner;
const source = path.join(own, 'sources-h2/' + owner + '.java');
const out = path.join(build, 'h3-raw');
if (fs.existsSync(out)) throw Error('Use new attempt output');
fs.mkdirSync(out, { recursive: true });
const raw = JSON.parse(fs.readFileSync(path.join(own, 'evidence/h2-strict-full.json')));
json('evidence/h3-inputs.json', { hypothesis: 'JDK 17 omits the compiler-generated MethodParameters added by JDK 21 for enum constructors and valueOf. Same complete byte-identical navigation source and release 17 options; no classfile transform.', previousDifferences: raw.results[0].differences, compilerInput: pin(path.relative(E.root, source)), sourceChangedSinceH2: false, dependencies: [], compilerExecutable: pin(jdk17 + '/bin/javac.exe'), compilerModule: pin(jdk17 + '/lib/modules'), originalJar: pin('lunar-original.jar') });
run('h3-javac-version', jdk17 + '/bin/javac.exe', ['-version'], 'Alternate installed compiler version query');
const compiled = run('h3-compile', jdk17 + '/bin/javac.exe', ['-J-Xmx512m', '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', path.join(build, 'empty-sourcepath'), '-classpath', path.join(build, 'empty-classpath'), '-d', out, source], 'Same original-name one-class event discriminator source; JDK 17, empty dependency classpath');
if (compiled.exitCode !== 0) throw Error('H3 compiler failure');
const emitted = new Map();
function walk(dir, prefix = '') {
  for (const ent of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, ent.name), rel = prefix + ent.name;
    if (ent.isDirectory()) walk(p, rel + '/');
    else emitted.set(rel, fs.readFileSync(p));
  }
}
walk(out);
if (emitted.size !== 1 || !emitted.has(owner + '.class')) throw Error('Unexpected emission closure');
const zip = B.zip(emitted);
write('evidence/h3-raw-classes.zip', zip);
const back = B.unzip(fs.readFileSync(path.join(own, 'evidence/h3-raw-classes.zip')));
for (const [entry, bytes] of emitted) if (!back.get(entry).get().equals(bytes)) throw Error('Archive readback failed');
json('evidence/h3-emitted.json', { compilerExitCode: compiled.exitCode, completeClosure: true, sourceReusedFromH2: true, noTransform: true, archive: 'evidence/h3-raw-classes.zip', archiveSha256: sha(zip), archiveReadback: true, classes: [...emitted].map(([entry, bytes]) => ({ entry, bytes: bytes.length, sha256: sha(bytes), metadata: B.info(bytes) })) });
run('h3-strict', jdk + '/bin/java.exe', ['-Xmx512m', '-cp', path.join(build, 'tools'), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'), '--recompiled', out, '--output', path.join(own, 'evidence/h3-strict-full.json')], 'Unchanged strict comparator over complete raw JDK 17 emission; no target execution');
run('action-h3-javap', jdk + '/bin/javap.exe', ['-classpath', out, '-p', '-s', '-c', '-v', owner.replaceAll('/', '.')], 'Final raw compiler-emitted enum static readback');
