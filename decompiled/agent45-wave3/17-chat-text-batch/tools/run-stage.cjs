'use strict';
const { fs, path, task, workspace, writeJson, pin, run } = require('./receipts.cjs');
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const java = path.join(jdk17, 'bin/java.exe');
const javac = path.join(jdk17, 'bin/javac.exe');
const javap = path.join(jdk21, 'bin/javap.exe');
const stage = process.argv[2];
fs.mkdirSync(path.join(task, 'build/temp'), { recursive: true });
const jar = path.join(workspace, 'lunar-original.jar');
if (stage === 'prepare') {
  const receipt = run('prepare-static-inputs', 'C:/Program Files/PowerShell/7/pwsh.exe',
    ['-NoLogo', '-NoProfile', '-File', path.join(__dirname, 'Prepare-Batch.ps1'), '-Workspace', workspace],
    { purpose: 'Extract exact selected classes; preserve source copies; build target-excluded exact compiler classpath.' });
  if (receipt.exit !== 0) process.exitCode = 1;
} else if (stage === 'decompile') {
  const manifest = JSON.parse(fs.readFileSync(path.join(task, 'evidence/selection-and-inputs.json'), 'utf8').replace(/^\uFEFF/, ''));
  for (const [label, exe] of [['java17', java], ['javac17', javac], ['javap21', javap]]) {
    run('version-' + label, exe, ['-version'], { purpose: 'Pin actual toolchain version.' });
  }
  const tools = ['release', 'lib/modules', 'lib/ct.sym', 'bin/server/jvm.dll'];
  writeJson(path.join(task, 'evidence/toolchain-pins.json'), {
    jdk17: [java, javac, ...tools.map(f => path.join(jdk17, f))].filter(f => fs.existsSync(f)).map(pin),
    jdk21: [javap, ...tools.map(f => path.join(jdk21, f))].filter(f => fs.existsSync(f)).map(pin),
    node: pin(process.execPath), prepareScript: pin(path.join(__dirname, 'Prepare-Batch.ps1'))
  });
  for (const row of manifest.candidates) {
    run('javap-' + row.owner.replaceAll('/', '_'), javap, ['-p', '-c', '-s', '-v', '-classpath', jar, row.owner.replaceAll('/', '.')],
      { purpose: 'Static original class/member descriptors and code; target classes are not executed.' });
  }
  const vf = path.join(workspace, 'decompiled/tools/vineflower/vineflower-1.12.0.jar');
  const vfPin = pin(vf);
  if (vfPin.sha256 !== '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d' || vfPin.bytes !== 1633863) throw Error('Unexpected Vineflower artifact');
  writeJson(path.join(task, 'evidence/vineflower-pin.json'), vfPin);
  const output = path.join(task, 'sources/vineflower');
  fs.mkdirSync(output, { recursive: true });
  run('vineflower-eight-original-classes', java,
    ['-Xmx768m', '-jar', vf, '--folder', '--log-level=WARN', '--thread-count=1', '--include-runtime=1',
      '--remove-synthetic=false', '--remove-bridge=false', '--hide-default-constructor=false',
      '--add-external=' + path.join(task, manifest.compileClasspathView.path),
      path.join(task, 'evidence/vineflower-input'), output],
    { purpose: 'Compare fresh Vineflower sources to unchanged preserved CFR raw sources, confined to eight selected classes.' });
} else if (stage === 'compile') {
  const manifest = JSON.parse(fs.readFileSync(path.join(task, 'evidence/selection-and-inputs.json'), 'utf8').replace(/^\uFEFF/, ''));
  const lombok = path.join(workspace, 'decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar');
  const dep = path.join(task, manifest.compileClasspathView.path);
  const empty = path.join(task, 'build/empty-sourcepath');
  fs.mkdirSync(empty, { recursive: true });
  writeJson(path.join(task, 'evidence/compiler-classpath-pins.json'), [pin(dep), pin(lombok)]);
  for (const variant of ['cfr-raw', 'vineflower']) {
    const output = path.join(task, 'build/' + variant + '/classes');
    fs.mkdirSync(output, { recursive: true });
    if (fs.readdirSync(output).length) throw Error('Compiler output must be initially empty');
    for (const release of [8, 17]) {
      const selected = manifest.candidates.filter(row => {
        const bytes = fs.readFileSync(path.join(task, 'evidence/original-classes', row.entry));
        return (bytes.readUInt16BE(6) === 52 ? 8 : 17) === release;
      });
      if (!selected.length) continue;
      const sources = selected.map(row => path.join(task, 'sources/' + variant, row.entry.replace(/\.class$/, '.java')));
      const argv = ['-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', String(release),
        '-sourcepath', empty, '-classpath', dep + path.delimiter + lombok, '-d', output, ...sources];
      writeJson(path.join(task, 'evidence/compile-' + variant + '-release' + release + '-inputs.json'), {
        sources: sources.map(pin), classpath: [pin(dep), pin(lombok)], argv, output, release,
        targetOriginalClassesAbsentFromCompilerClasspath: true
      });
      run('compile-' + variant + '-release' + release, javac, argv, { purpose: 'Isolated source compiler trial with exact original release.' });
    }
  }
  for (const which of ['current', 'historical']) {
    const original = which === 'current'
      ? path.join(workspace, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
      : path.join(workspace, 'decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java');
    const source = path.join(task, 'tools', which, 'RecoveredClassVerifier.java');
    fs.mkdirSync(path.dirname(source), { recursive: true });
    fs.copyFileSync(original, source);
    const output = path.join(task, 'build/verifier-' + which + '/classes');
    fs.mkdirSync(output, { recursive: true });
    run('compile-verifier-' + which, javac,
      ['-encoding', 'UTF-8', '-proc:none', '-implicit:none', '-g:none', '--release', '17', '-d', output, source],
      { purpose: 'Compile byte-for-byte unchanged strict verifier; helper code only.' });
    writeJson(path.join(task, 'evidence/verifier-' + which + '-lineage.json'), { upstream: pin(original), ownedCopy: pin(source) });
  }
} else if (stage === 'verify') {
  for (const variant of ['cfr-raw', 'vineflower']) {
    for (const which of ['current', 'historical']) {
      const classes = path.join(task, 'build/' + variant + '/classes');
      const report = path.join(task, 'strict/' + variant + '-' + which + '.json');
      run('strict-' + variant + '-' + which, java, ['-cp', path.join(task, 'build/verifier-' + which + '/classes'),
        'RecoveredClassVerifier', '--original', jar, '--recompiled', classes, '--output', report],
        { purpose: 'Unchanged strict comparison of all emitted classes against the original JAR; no target loading.' });
    }
  }
} else if (stage === 'verify-five') {
  const input = path.join(task, 'build/cfr-raw/classes');
  const output = path.join(task, 'build/candidate-five/classes');
  if (fs.existsSync(output) && fs.readdirSync(output).length) throw Error('Five-class candidate output must be empty');
  fs.mkdirSync(output, { recursive: true });
  const entries = [
    'com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/chat/v1/RemoveLiveChatMessageMessageOrBuilder.class',
    'com/lunarclient/apollo/title/v1/ResetTitlesMessageOrBuilder.class',
    'com/lunarclient/websocket/cosmetic/v1/LoadTabLogosRequestOrBuilder.class',
    'com/lunarclient/apollo/mods/impl/ModBossbar.class'
  ];
  const copied = [];
  for (const entry of entries) {
    const source = path.join(input, entry);
    const target = path.join(output, entry);
    if (!fs.existsSync(source)) throw Error('Missing compiled source: ' + entry);
    fs.mkdirSync(path.dirname(target), { recursive: true });
    fs.copyFileSync(source, target, fs.constants.COPYFILE_EXCL);
    copied.push({ entry, source: pin(source), candidate: pin(target), byteIdentical: pin(source).sha256 === pin(target).sha256 });
  }
  writeJson(path.join(task, 'evidence/candidate-five.json'), {
    status: 'STRICT_VERIFICATION_INPUT',
    selectedScope: entries,
    omittedUnresolved: ['com/lunarclient/adventure/utils/ComponentType.class','com/lunarclient/adventure/viewer/ComponentCarry.class'],
    omittedMismatch: ['com/lunarclient/apollo/title/v1/DisplayTitleMessageOrBuilder.class'],
    copyPreservesCompilerOutputs: copied.every(x => x.byteIdentical),
    copied
  });
  const jar = path.join(workspace, 'lunar-original.jar');
  for (const which of ['current', 'historical']) {
    const report = path.join(task, 'strict/five-' + which + '.json');
    run('strict-five-' + which, java, ['-cp', path.join(task, 'build/verifier-' + which + '/classes'),
      'RecoveredClassVerifier', '--original', jar, '--recompiled', output, '--output', report],
      { purpose: 'Unchanged strict comparison of the five bytecode-matching compiled classes; no target loading.' });
  }
} else if (stage === 'selftest') {
  for (const which of ['current', 'historical']) {
    run('self-test-verifier-' + which, java, ['-cp', path.join(task, 'build/verifier-' + which + '/classes'),
      'RecoveredClassVerifier', '--self-test'],
      { purpose: 'Run the unchanged verifier self-test without loading or executing target classes.' });
  }
} else throw Error('Unknown stage: ' + stage);
