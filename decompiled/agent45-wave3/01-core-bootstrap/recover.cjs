'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const own = path.resolve(__dirname);
const root = path.resolve(own, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/01-core-bootstrap');
const jar = path.join(root, 'lunar-original.jar');
const owner = 'com/moonsworth/lunar/client/util/IOOIRIRICCIHRCHRIRIROHIRHICROH';
const entry = owner + '.class';
const nested = owner + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class';
const ownerBinary = owner.replaceAll('/', '.');
const nestedBinary = nested.slice(0, -6).replaceAll('/', '.');
const j17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const j21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const compiler = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java';
const currentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const historicalVerifier = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const vineflower = 'decompiled/tools/vineflower/vineflower-1.12.0.jar';
const guava = 'decompiled/agent45-wave2/06-hitbox-recovery/dependencies/guava-33.3.1-jre.jar';
const lombok = 'decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar';
const admission = 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json';

const dirs = [
  'commands', 'evidence', 'sources/cfr-readable', 'sources/cfr-raw',
  'sources/vineflower', 'original-classes', 'admission', 'inventory', 'strict',
];
const abs = p => path.isAbsolute(p) ? p : path.join(root, p);
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const mkdir = p => fs.mkdirSync(abs(p), {recursive: true});
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(abs(p))).digest('hex');
const bytes = p => fs.statSync(abs(p)).size;
const pin = p => ({path: rel(p), bytes: bytes(p), sha256: sha(p)});
const write = (p, value) => { mkdir(path.dirname(p)); fs.writeFileSync(abs(p), JSON.stringify(value, null, 2) + '\n'); };
const writeText = (p, value) => { mkdir(path.dirname(p)); fs.writeFileSync(abs(p), value.endsWith('\n') ? value : value + '\n'); };
const copy = (from, to) => { mkdir(path.dirname(to)); fs.copyFileSync(abs(from), abs(to)); };
const check = (condition, message) => { if (!condition) throw new Error(message); };

let calls = [];
function loadCalls() {
  const p = abs('decompiled/agent45-wave3/01-core-bootstrap/commands/index.json');
  if (fs.existsSync(p)) calls = JSON.parse(fs.readFileSync(p, 'utf8'));
}
function saveCalls() { write('decompiled/agent45-wave3/01-core-bootstrap/commands/index.json', calls); }
function run(id, executable, args, inputs = [], options = {}) {
  const previous = calls.find(x => x.id === id);
  if (previous) {
    check(previous.executable === executable && JSON.stringify(previous.arguments) === JSON.stringify(args), 'Existing receipt differs for ' + id);
    return previous;
  }
  const stdoutPath = 'decompiled/agent45-wave3/01-core-bootstrap/commands/' + id + '.stdout.txt';
  const stderrPath = 'decompiled/agent45-wave3/01-core-bootstrap/commands/' + id + '.stderr.txt';
  const record = {
    id, executable, arguments: args, working_directory: root,
    inputs: inputs.map(p => pin(p)), started_utc: new Date().toISOString(),
  };
  calls.push(record); saveCalls();
  const result = cp.spawnSync(executable, args, {
    cwd: root, encoding: 'utf8', timeout: options.timeout || 120000,
    maxBuffer: 32 * 1024 * 1024, windowsHide: true,
  });
  fs.writeFileSync(abs(stdoutPath), result.stdout || '');
  fs.writeFileSync(abs(stderrPath), result.stderr || '');
  Object.assign(record, {
    finished_utc: new Date().toISOString(), exit_code: result.status,
    signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: pin(stdoutPath), stderr: pin(stderrPath),
  });
  saveCalls();
  return record;
}

function walk(p) {
  const dir = abs(p);
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, {withFileTypes: true}).flatMap(e => {
    const child = path.join(p, e.name);
    return e.isDirectory() ? walk(child) : [child];
  });
}
function listFiles(p, suffix) { return walk(p).filter(x => !suffix || x.endsWith(suffix)); }
function readText(p) { return fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, ''); }
function sourceJava(p) { return fs.existsSync(abs(p)) && fs.statSync(abs(p)).isFile() ? p : null; }
function sourceForVariant(variant) {
  if (variant === 'cfr-readable') return 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-readable/' + owner + '.java';
  if (variant === 'cfr-raw') return 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-raw/' + owner + '.java';
  const candidates = listFiles('decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower', '.java');
  const targetSuffix = owner + '.java';
  return candidates.find(p => p.replaceAll('\\', '/').endsWith(targetSuffix)) || null;
}
function classpath() {
  return [jar, abs(guava), abs(lombok)].join(path.delimiter);
}
function compilerArguments(source, output, emptySourcepath) {
  return [
    '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
    '-sourcepath', abs(emptySourcepath), '-classpath', classpath(), '-d', abs(output), abs(source),
  ];
}
function hiddenNames() { return [ownerBinary, nestedBinary]; }

function prepare() {
  loadCalls();
  for (const d of dirs) mkdir('decompiled/agent45-wave3/01-core-bootstrap/' + d);
  mkdir(build); mkdir(path.join('fabric-mod/build/agent45-wave3/01-core-bootstrap', 'tmp'));
  mkdir(path.join('fabric-mod/build/agent45-wave3/01-core-bootstrap', 'empty-sourcepath'));
  check(sha(jar) === '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441', 'Unexpected original JAR hash');
  check(sha(vineflower) === '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d', 'Unexpected Vineflower hash');
  const selectionPath = 'decompiled/agent45-wave3/01-core-bootstrap/selection.json';
  if (fs.existsSync(abs(selectionPath))) {
    const prior = JSON.parse(readText(selectionPath));
    check(prior.entry === entry && prior.nested === nested, 'Existing selection belongs to another task scope');
  }

  const entriesReceipt = run('original-jar-list', 'jar', ['tf', jar], [jar]);
  check(entriesReceipt.exit_code === 0, 'jar tf failed');
  const entries = readText(entriesReceipt.stdout.path).split(/\r?\n/).filter(Boolean);
  const classes = entries.filter(x => x.endsWith('.class'));
  check(classes.includes(entry) && classes.includes(nested), 'Selected owner or nested class absent');
  const closure = classes.filter(x => x === entry || x.startsWith(owner + '$')).sort((a, b) => a === entry ? -1 : b === entry ? 1 : a.localeCompare(b));
  check(JSON.stringify(closure) === JSON.stringify([entry, nested]), 'Unexpected original owner closure: ' + closure.join(','));
  fs.writeFileSync(abs('decompiled/agent45-wave3/01-core-bootstrap/evidence/original-class-entries.txt'), classes.join('\n') + '\n');

  const ps = `$ErrorActionPreference='Stop'; Push-Location '${abs('decompiled/agent45-wave3/01-core-bootstrap/original-classes')}'; try { & jar xf '${jar}' '${entry}' '${nested}'; exit $LASTEXITCODE } finally { Pop-Location }`;
  const extracted = run('extract-original-closure-local', 'pwsh', ['-NoProfile', '-Command', ps], [jar]);
  check(extracted.exit_code === 0, 'task-local original closure extraction failed');
  check(fs.existsSync(abs('decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + entry)), 'Missing owned original owner bytes');
  check(fs.existsSync(abs('decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + nested)), 'Missing owned original nested bytes');

  const readable = 'decompiled/render-complete/readable/' + owner + '.java';
  const raw = 'decompiled/render-complete/raw/' + owner + '.java';
  check(fs.existsSync(abs(readable)) && fs.existsSync(abs(raw)), 'CFR source input missing');
  copy(readable, 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-readable/' + owner + '.java');
  copy(raw, 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-raw/' + owner + '.java');

  const ad = JSON.parse(readText(admission));
  check(ad.length === 682, 'Admission head count changed');
  const admitted = new Set(ad.map(x => x.entry));
  check(!admitted.has(entry) && !admitted.has(nested), 'Selected identity overlaps admission head');
  write('decompiled/agent45-wave3/01-core-bootstrap/admission/snapshot.json', {
    head: admission, head_sha256: sha(admission), counts: {ordinary: 336, adapted: 346, union: ad.length},
    duplicate_identities: ad.length - admitted.size, selected_entries: [entry, nested],
    selected_already_admitted: false, admissions_written: 0, reservations_consumed: 0,
  });
  fs.copyFileSync(abs(admission), abs('decompiled/agent45-wave3/01-core-bootstrap/admission/admitted-identities-head020.json'));

  const original = [entry, nested].map(x => ({entry: x, ...pin('decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + x)}));
  write('decompiled/agent45-wave3/01-core-bootstrap/selection.json', {
    owner: ownerBinary, entry, nested, closure,
    original_jar: {path: 'lunar-original.jar', sha256: sha(jar)},
    original_classes: original,
    cfr_inputs: [
      {variant: 'readable', path: readable, owned_copy: 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-readable/' + owner + '.java', ...pin('decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-readable/' + owner + '.java')},
      {variant: 'raw', path: raw, owned_copy: 'decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-raw/' + owner + '.java', ...pin('decompiled/agent45-wave3/01-core-bootstrap/sources/cfr-raw/' + owner + '.java')},
    ],
    source_repairs: [],
    selection_reason: 'Complete disjoint executor/scheduler owner with exact original nested owner closure; static evidence includes scheduler, executor, tick, shutdown and Future-returning lifecycle helpers.',
  });

  const javapInputs = [jar, abs(j21 + '/bin/javap.exe'), abs(j21 + '/release'), abs(j21 + '/lib/modules')];
  for (const [label, binary] of [['owner', ownerBinary], ['nested', nestedBinary]]) {
    const r = run('javap-' + label, abs(j21 + '/bin/javap.exe'), ['-J-Xmx512m', '-classpath', jar, '-v', '-p', '-c', '-s', binary], javapInputs);
    check(r.exit_code === 0, 'javap failed for ' + label);
  }
  const deps = [
    ['bridge-context', 'com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC'],
    ['stage-context', 'com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'],
    ['logger', 'com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'],
  ];
  for (const [label, binary] of deps) {
    const r = run('javap-dependency-' + label, abs(j21 + '/bin/javap.exe'), ['-J-Xmx512m', '-classpath', jar, '-v', '-p', '-s', binary], javapInputs);
    check(r.exit_code === 0, 'dependency javap failed for ' + label);
  }
  const guavaJavap = run('javap-guava-thread-factory', abs(j21 + '/bin/javap.exe'), ['-J-Xmx256m', '-classpath', abs(guava), '-p', '-s', 'com.google.common.util.concurrent.ThreadFactoryBuilder'], [guava, abs(j21 + '/bin/javap.exe')]);
  check(guavaJavap.exit_code === 0, 'Guava javap failed');
  const lombokJavap = run('javap-lombok-generated', abs(j21 + '/bin/javap.exe'), ['-J-Xmx256m', '-classpath', abs(lombok), '-p', '-v', '-s', 'lombok.Generated'], [lombok, abs(j21 + '/bin/javap.exe')]);
  check(lombokJavap.exit_code === 0, 'Lombok javap failed');

  const broadDir = 'decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower';
  const broadFiles = listFiles(broadDir, '.java');
  let broadEvidence = null;
  if (broadFiles.length && !fs.existsSync(abs('decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower-broad-screen'))) {
    fs.renameSync(abs(broadDir), abs('decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower-broad-screen'));
    broadEvidence = {qualification: 'Initial Vineflower --only pattern did not constrain the archive; these extra package sources are retained only as evidence and are not compile inputs.', files: listFiles('decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower-broad-screen', '.java').map(p => ({path: p, ...pin(p)}))};
    write('decompiled/agent45-wave3/01-core-bootstrap/evidence/vineflower-broad-screen.json', broadEvidence);
  }
  mkdir(broadDir);
  const vfInput = 'decompiled/agent45-wave3/01-core-bootstrap/evidence/vineflower-input.jar';
  const vfInputArgs = ['cf', abs(vfInput), '-C', abs('decompiled/agent45-wave3/01-core-bootstrap/original-classes'), entry, '-C', abs('decompiled/agent45-wave3/01-core-bootstrap/original-classes'), nested];
  const vfJar = run('vineflower-input-closure-jar', 'jar', vfInputArgs, [
    'decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + entry,
    'decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + nested,
  ]);
  check(vfJar.exit_code === 0, 'Could not stage exact owner closure for Vineflower');
  const vfInputNames = run('vineflower-input-jar-list', 'jar', ['tf', abs(vfInput)], [vfInput]);
  check(vfInputNames.exit_code === 0, 'Could not enumerate Vineflower input closure');
  const vfEntries = readText(vfInputNames.stdout.path).split(/\r?\n/).filter(Boolean).sort();
  const vfClassEntries = vfEntries.filter(x => x.endsWith('.class'));
  check(JSON.stringify(vfClassEntries) === JSON.stringify([entry, nested].sort()), 'Vineflower input was not restricted to the selected closure');
  const vf = run('vineflower-decompile-owner-scoped', abs(j21 + '/bin/java.exe'), ['-Xmx1024m', '-jar', abs(vineflower), '--folder', vfInput, abs(broadDir)], [vineflower, vfInput, abs(j21 + '/bin/java.exe'), abs(j21 + '/release')], {timeout: 120000});
  check(vf.exit_code === 0, 'Vineflower owner decompilation failed');
  const vfSources = listFiles('decompiled/agent45-wave3/01-core-bootstrap/sources/vineflower', '.java').map(p => ({path: p, ...pin(p)}));
  check(vfSources.some(x => x.path.endsWith(owner + '.java')), 'Scoped Vineflower source for selected owner missing');
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/vineflower-output.json', {
    artifact: vineflower, artifact_sha256: sha(vineflower), artifact_bytes: bytes(vineflower),
    input_archive: vfInput, input_archive_sha256: sha(vfInput), input_entries: vfEntries, input_class_entries: vfClassEntries,
    command: vf, sources: vfSources, broad_screen: broadEvidence ? 'evidence/vineflower-broad-screen.json' : null, unavailable: false,
  });

  const tools = [compiler, currentVerifier, historicalVerifier, jar, vineflower, guava, lombok, readable, raw, admission];
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/protected-inputs-before.json', {
    qualification: 'Read-only pins observed before compilation; not retrospective first-read timing proof.',
    inputs: [...new Set(tools)].map(p => ({path: p, ...pin(p)})),
  });
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/toolchain.json', {
    jdk17: {root: j17, java: pin(j17 + '/bin/java.exe'), javac: pin(j17 + '/bin/javac.exe'), modules: pin(j17 + '/lib/modules'), ct_sym: pin(j17 + '/lib/ct.sym'), release: pin(j17 + '/release')},
    jdk21: {root: j21, java: pin(j21 + '/bin/java.exe'), javap: pin(j21 + '/bin/javap.exe'), modules: pin(j21 + '/lib/modules'), release: pin(j21 + '/release')},
    compiler: {path: compiler, ...pin(compiler)},
    current_verifier: {path: currentVerifier, ...pin(currentVerifier)},
    historical_verifier: {path: historicalVerifier, ...pin(historicalVerifier)},
    original_jar: {path: 'lunar-original.jar', ...pin(jar)},
    vineflower: {path: vineflower, ...pin(vineflower)},
    guava: {path: guava, ...pin(guava)},
    lombok: {path: lombok, ...pin(lombok)},
  });
  write('decompiled/agent45-wave3/01-core-bootstrap/lineage.json', {
    owner: ownerBinary, entry, nested, closure,
    source_provenance: 'CFR 0.152 readable/raw inputs retained; Vineflower 1.12.0 decompiled into task-owned output without overwriting CFR.',
    compile_time_dependencies: [
      'java.util.concurrent.*', 'com.google.common.util.concurrent.ThreadFactoryBuilder', 'lombok.Generated',
      'com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCIC',
      'com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
      'com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
    ],
    recovered_scope: closure, supplier_credit: 0, original_implementation_substituted: false,
    admissions: {head: admission, counts: {ordinary: 336, adapted: 346, union: 682}, writes: 0},
  });
  write('decompiled/agent45-wave3/01-core-bootstrap/compiler-policy.json', {
    options: {release: 17, annotation_processing: false, implicit_source_compilation: false, debug_info: false, encoding: 'UTF-8', sourcepath_empty: true},
    classpath: [jar, guava, lombok], original_jar_used_only_as_compile_time_dependency: true,
    hidden_classpath_binary_names: hiddenNames(), source_stubs: [], target_execution: false,
  });
  console.log(JSON.stringify({phase: 'prepare', closure, vineflower_sources: vfSources, calls: calls.length}, null, 2));
}

function compileVariant(variant, source) {
  const safe = variant.replace(/[^A-Za-z0-9_-]/g, '_');
  const baseId = 'compile-' + safe;
  const suffix = calls.some(x => x.id === baseId) ? '-retry-02' : '';
  const trial = safe + suffix;
  const out = path.join(build, 'classes-' + trial);
  const empty = path.join(build, 'empty-sourcepath-' + trial);
  mkdir(out); mkdir(empty);
  const args = compilerArguments(source, out, empty);
  const argFile = 'decompiled/agent45-wave3/01-core-bootstrap/evidence/compiler-arguments-' + trial + '.nul';
  fs.writeFileSync(abs(argFile), args.join('\0'));
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/compiler-arguments-' + trial + '.json', {variant, trial, args, hidden_classpath_binary_names: hiddenNames(), output: rel(out)});
  const r = run(baseId + suffix, abs(j17 + '/bin/java.exe'), ['-Xmx768m', '-Djava.io.tmpdir=' + path.join(build, 'tmp'), abs(compiler), '--arguments', abs(argFile), '--source-count', '1', '--hidden-classes', hiddenNames().join(',')], [source, compiler, argFile, jar, abs(guava), abs(lombok), abs(j17 + '/bin/java.exe'), abs(j17 + '/lib/modules'), abs(j17 + '/lib/ct.sym')]);
  const emitted = listFiles(out, '.class').map(p => ({entry: path.relative(abs(out), abs(p)).replaceAll('\\', '/'), ...pin(p)}));
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/emitted-' + trial + '.json', {variant, trial, compiler_exit: r.exit_code, emitted, expected_closure: [entry, nested], complete_owner_emitted: emitted.map(x => x.entry).sort().join('|') === [entry, nested].sort().join('|')});
  return {variant, trial, source, output: out, args, receipt: r, emitted};
}

function verifyVariant(compiled, verifierLabel, verifierSource, idPrefix) {
  const report = 'decompiled/agent45-wave3/01-core-bootstrap/strict/' + idPrefix + '-' + verifierLabel + '.json';
  const r = run(idPrefix + '-' + verifierLabel, abs(j21 + '/bin/java.exe'), ['-Xmx768m', '-Djava.io.tmpdir=' + path.join(build, 'tmp'), abs(verifierSource), '--original', jar, '--recompiled', compiled.output, '--output', abs(report)], [verifierSource, jar, ...compiled.emitted.map(x => abs(path.join(compiled.output, x.entry))), abs(j21 + '/bin/java.exe'), abs(j21 + '/lib/modules')]);
  let parsed = null;
  if (fs.existsSync(abs(report))) parsed = JSON.parse(readText(report));
  return {verifier: verifierLabel, source: verifierSource, report, receipt: r, parsed};
}

function negativeControl(compiled) {
  const source = compiled.emitted.find(x => x.entry === entry);
  check(source, 'No owner emission for negative control');
  const out = path.join(build, 'negative-mutated');
  mkdir(out); mkdir(path.join(out, path.dirname(entry)));
  const original = fs.readFileSync(abs(path.join(compiled.output, entry)));
  const mutated = Buffer.from(original);
  const needle = Buffer.from('directExecutor');
  const offset = mutated.indexOf(needle);
  check(offset >= 0, 'Negative-control mutation needle absent');
  mutated[offset + 1] = mutated[offset + 1] === 0x69 ? 0x6f : 0x69;
  fs.writeFileSync(path.join(out, entry), mutated);
  const report = 'decompiled/agent45-wave3/01-core-bootstrap/strict/negative-current.json';
  const r = run('negative-current', abs(j21 + '/bin/java.exe'), ['-Xmx512m', abs(currentVerifier), '--original', jar, '--recompiled', out, '--output', abs(report)], [currentVerifier, jar, path.join(out, entry), abs(j21 + '/bin/java.exe'), abs(j21 + '/lib/modules')]);
  return {mutation: {field: 'directExecutor', offset, original_sha256: sha(path.join(compiled.output, entry)), mutated_sha256: sha(path.join(out, entry))}, receipt: r, report, expected_failure: true};
}

function measure() {
  loadCalls();
  const variants = [];
  for (const variant of ['cfr-readable', 'cfr-raw', 'vineflower']) {
    const source = sourceForVariant(variant);
    if (!source) { variants.push({variant, skipped: true, reason: 'No Vineflower source was emitted'}); continue; }
    variants.push(compileVariant(variant, source));
  }
  const verification = [];
  for (const item of variants.filter(x => !x.skipped && x.emitted && x.emitted.length)) {
    for (const verifier of [['current', currentVerifier], ['historical', historicalVerifier]]) verification.push(verifyVariant(item, verifier[0], verifier[1], 'strict-' + item.variant));
  }
  const first = variants.find(x => x.variant === 'cfr-readable' && x.emitted && x.emitted.length);
  const negative = first ? negativeControl(first) : {skipped: true, reason: 'No compiler output'};
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/verification-summary.json', {variants: variants.map(x => ({variant: x.variant, skipped: x.skipped || false, source: x.source || null, compiler_exit: x.receipt?.exit_code ?? null, emitted: x.emitted || []})), verification, negative});
  console.log(JSON.stringify({phase: 'measure', variants: variants.map(x => ({variant: x.variant, exit: x.receipt?.exit_code ?? null, emitted: x.emitted?.length ?? 0})), strict_calls: verification.length, negative: negative.receipt?.exit_code ?? null}, null, 2));
}

function inventory() {
  const files = [];
  for (const p of walk('decompiled/agent45-wave3/01-core-bootstrap')) {
    const rp = rel(p);
    if (rp === 'decompiled/agent45-wave3/01-core-bootstrap/inventory.json') continue;
    files.push({path: rp, bytes: bytes(p), sha256: sha(p)});
  }
  for (const p of walk('fabric-mod/build/agent45-wave3/01-core-bootstrap')) files.push({path: rel(p), bytes: bytes(p), sha256: sha(p)});
  files.sort((a, b) => a.path.localeCompare(b.path));
  write('decompiled/agent45-wave3/01-core-bootstrap/inventory.json', {schema: 'agent45-wave3-task-owned-inventory-v1', generated_utc: new Date().toISOString(), files});
  return files;
}
function finalize() {
  loadCalls();
  const summary = JSON.parse(readText('decompiled/agent45-wave3/01-core-bootstrap/evidence/verification-summary.json'));
  const emitted = summary.variants.flatMap(v => v.emitted || []);
  const matches = summary.verification.filter(v => v.parsed && v.parsed.results && v.parsed.results.every(x => x.status === 'MATCH')).length;
  const fails = summary.verification.filter(v => !v.parsed || v.receipt.exit_code !== 0 || (v.parsed && !v.parsed.results.every(x => x.status === 'MATCH'))).length;
  const sourceStats = ['cfr-readable', 'cfr-raw', 'vineflower'].map(v => ({variant: v, source: sourceForVariant(v) ? rel(sourceForVariant(v)) : null, exists: !!sourceForVariant(v), sha256: sourceForVariant(v) ? sha(sourceForVariant(v)) : null, bytes: sourceForVariant(v) ? bytes(sourceForVariant(v)) : null}));
  const changedInputs = [];
  const before = JSON.parse(readText('decompiled/agent45-wave3/01-core-bootstrap/evidence/protected-inputs-before.json'));
  for (const p of before.inputs) { check(fs.existsSync(abs(p.path)), 'Missing pinned input ' + p.path); const now = pin(p.path); if (now.sha256 !== p.sha256 || now.bytes !== p.bytes) changedInputs.push({before: p, after: now}); }
  const compilerRuns = summary.variants.map(v => {
    const slug = v.variant.replace(/[^A-Za-z0-9_-]/g, '_');
    const runRecords = calls.filter(x => x.id.startsWith('compile-' + slug));
    const trials = runRecords.map(runRecord => ({
      receipt: runRecord.id, exit_code: runRecord.exit_code,
      stdout: runRecord.stdout, stderr: runRecord.stderr,
      diagnostics: runRecord.stderr ? readText(runRecord.stderr.path) : '',
      diagnostic_count: runRecord.stderr ? (readText(runRecord.stderr.path).match(/error:/g) || []).length : 0,
    }));
    const diagnostics = trials.at(-1)?.diagnostics || '';
    return {
      variant: v.variant, trials,
      compiler_exit: v.compiler_exit, emitted: v.emitted || [],
      diagnostic_count: (diagnostics.match(/error:/g) || []).length,
    };
  });
  const status = emitted.length && matches > 0 && fails === 0 ? 'RECOVERED_STRICT_MATCH_ALL_VARIANTS' : emitted.length ? 'COMPILED_STRICT_VARIANT_DIFFERENCES' : 'COMPILE_BLOCKED_NO_OUTPUT';
  const result = {
    schema: 'agent45-wave3-core-bootstrap-v1', task: '01', date: '2026-12-01', status,
    target: {owner: ownerBinary, entries: [entry, nested], complete_original_owner_closure: [entry, nested], original_jar: {path: 'lunar-original.jar', sha256: sha(jar)}, original_classes: [entry, nested].map(x => ({entry: x, ...pin('decompiled/agent45-wave3/01-core-bootstrap/original-classes/' + x)}))},
    source: {variants: sourceStats, repairs: [], cfr_provenance: 'CFR 0.152 existing readable/raw sources', vineflower_provenance: 'Local Vineflower 1.12.0 used read-only; output retained separately'},
    compiler: {variants: compilerRuns, classpath: [jar, guava, lombok], original_target_implementation_hidden: true, hidden_binary_names: hiddenNames(), source_stubs: [], target_execution: false, blocker: emitted.length ? null : {kind: 'checked-exception-source-barrier', exception: 'java.lang.InterruptedException', methods: ['shutdown()V'], original_exceptions_attribute: [], original_exception_tables: 0, cfr_source_lines: [72, 76], vineflower_source_lines: [66, 73], raw_failures_retained: true}},
    strict_verifiers: {current: {path: currentVerifier, sha256: sha(currentVerifier)}, historical: {path: historicalVerifier, sha256: sha(historicalVerifier)}, runs: summary.verification, positive_match_count: matches, failed_or_nonmatch_count: fails},
    negative_control: summary.negative,
    baseline: {head: admission, counts: {ordinary: 336, adapted: 346, union: 682}, target_absent: true, admissions_written: 0, reservations_consumed: 0},
    measurements: {recorded_commands: calls.length, compiler_variants: summary.variants.length, target_compiler_invocations: calls.filter(x => x.id.startsWith('compile-')).length, strict_verifier_invocations: calls.filter(x => x.id.startsWith('strict-')).length, javap_invocations: calls.filter(x => x.id.startsWith('javap-')).length, vineflower_invocations: calls.filter(x => x.id.startsWith('vineflower-decompile-')).length, vineflower_input_staging_commands: calls.filter(x => x.id.startsWith('vineflower-input-')).length, negative_control_attempts: calls.filter(x => x.id.startsWith('negative-')).length, negative_control_skipped_no_candidate: summary.negative.skipped === true && emitted.length === 0, emitted_classfiles: emitted.length},
    preservation: {protected_input_changes: changedInputs, shared_writes: 0, network: false, installations: false, nested_agents: false, git_mutations: false, target_execution: false, native_library_execution: false},
    limitations: ['Structural strict MATCH is not runtime proof or original-source identity.', 'External bridge, logger and Guava classes are compile-time dependencies, not recovered scope.', 'No admission or shared baseline change was made.', 'The first Vineflower --only attempt produced unrelated package sources; these are retained as broad-screen evidence and excluded from compilation. The corrected input archive contains exactly the selected two-class closure.', 'The source blocker is measured for the retained variants and JDK 17; it is not a universal proof that no faithful source recovery exists.'],
    owned_paths: ['decompiled/agent45-wave3/01-core-bootstrap', 'fabric-mod/build/agent45-wave3/01-core-bootstrap'],
  };
  write('decompiled/agent45-wave3/01-core-bootstrap/result.json', result);
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/source-repair-decision.json', {
    status: 'NO_FAITHFUL_EXCEPTION_PRESERVING_SOURCE_REPAIR_ESTABLISHED',
    raw_sources_modified: false, source_repairs_applied: [],
    original_method: {name: 'shutdown', descriptor: '()V', access: 'ACC_PUBLIC, ACC_STATIC', declared_Exceptions_attribute: [], exception_table_entries: 0, Code_offsets: {scheduler_awaitTermination: 17, executor_awaitTermination: 49}},
    compiler_diagnostics: compilerRuns.map(v => ({variant: v.variant, trials: v.trials.map(t => ({receipt: t.receipt, exit_code: t.exit_code, diagnostic_count: t.diagnostic_count, stderr: t.stderr}))})),
    considered_but_not_applied: [
      {change: 'Add throws InterruptedException', reason: 'Would add a declared exception absent from original shutdown()V.'},
      {change: 'Catch, wrap, or suppress interruption', reason: 'Would add exception handler or altered control-flow instructions absent from the original method.'},
      {change: 'Use a sneaky-throw helper or generated auxiliary method', reason: 'Would introduce source semantics or emitted members not evidenced in the original complete owner closure.'},
      {change: 'Alter compiler platform signatures or provide replacement stubs', reason: 'Would no longer use genuine JDK compile-time contracts and is not an admissible recovery.'},
    ],
    qualification: 'Measured barrier for the three decompiler outputs and the configured JDK 17 compiler only; not a universal proof that no future faithful lowering exists.',
  });
  write('decompiled/agent45-wave3/01-core-bootstrap/evidence/decompiler-comparison.json', {
    qualification: 'Static source comparison only; compilation produced no bytecode for strict comparison.',
    sources: sourceStats,
    cfr_readable_equals_raw: sha(sourceForVariant('cfr-readable')) === sha(sourceForVariant('cfr-raw')),
    syntax_differences: [
      'CFR uses explicit enclosing-owner qualification, explicit generic constructor arguments, and super() calls; Vineflower generally elides them.',
      'CFR includes an empty static initializer; Vineflower omits it.',
      'Local and lambda parameter names differ; both retain the no-op executor lambda and Runnable::run.',
    ],
    control_flow_observations: [
      {method: 'tick()V', cfr: 'Cancellation and completed one-shot branches use continue; the final branch decrements the counter.', vineflower: 'Nested else branches guard the same run/reset, completion/removal and decrement operations.', original_receipt: 'javap-owner', qualification: 'Corresponding operations observed statically; no compiled equivalence claim.'},
      {method: 'shutdown()V', cfr: 'Scheduler shutdown, 100ms await and timeout logging precede executor shutdown, 100ms await and timeout logging.', vineflower: 'The same operation ordering and both unhandled checked calls.', original_receipt: 'javap-owner', original_offsets: [17, 49], source_call_lines: {cfr_readable: [72, 76], cfr_raw: [72, 76], vineflower: [66, 73]}},
      {method: 'HHOROIOROHOCRHCRCCCHORRCIORIRI(Ljava/lang/Runnable;)Z', cfr: 'Dispatch and false return under the stage-context predicate; final true return.', vineflower: 'The true return is in an explicit else branch.', original_receipt: 'javap-owner'},
    ],
    complete_scope: [entry, nested], compile_variants: compilerRuns.map(v => ({variant: v.variant, compiler_exit: v.compiler_exit, diagnostic_count: v.diagnostic_count, emitted: v.emitted})),
  });
  const report = [
    '# Wave3 Task 01 — core bootstrap/lifecycle helper', '',
    `Status: **${status}**.`, '',
    'The selected owner is a complete, disjoint scheduler/executor helper closure consisting of the owner and its one original nested class. The admission head remains 682 identities (336 ordinary, 346 adapted); no admission or shared file was changed.', '',
    '## Evidence', '',
    `- Original JAR: \`lunar-original.jar\`, SHA-256 \`${sha(jar)}\`.`,
    `- Original closure: \`${entry}\`, \`${nested}\`; exact class bytes are retained under original-classes/.`,
    '- CFR readable and raw inputs are retained under sources/cfr-readable/ and sources/cfr-raw/.',
    '- Local Vineflower 1.12.0 was used read-only; its output and command receipt are retained under sources/vineflower/ and evidence/vineflower-output.json.',
    '- Static JDK 21 javap -v -p -c -s receipts cover the owner and nested owner; -v -p -s receipts cover the bridge/context, stage-context and logger references.',
    '- The initial Vineflower --only attempt produced extra package sources. These are retained under sources/vineflower-broad-screen/ as evidence and excluded from compilation. The corrected Vineflower input archive contains exactly the selected two-class closure.', '',
    '## Compilation and verification', '',
    'Each available source variant was compiled in a separate task-owned output directory with JDK 17, release 17, -proc:none -implicit:none -g:none -encoding UTF-8, an empty sourcepath, original JAR plus pinned Guava and Lombok compile-time inputs, and exact hidden target binary names. All three variants failed before emission because shutdown()V calls awaitTermination, which throws checked InterruptedException, while the original method has no declared Exceptions attribute or exception handler. CFR fails at source lines 72 and 76; Vineflower fails at lines 66 and 73. Raw stderr is retained in commands/.', '',
    'Because no compiler variant emitted a classfile, neither unchanged strict verifier was invoked and the negative control was correctly recorded as skipped. The machine-readable results, diagnostics, hashes and complete command receipts are in result.json and evidence/verification-summary.json.', '',
    'CFR readable and raw source hashes are compared in evidence/decompiler-comparison.json. CFR uses continue branches in tick(), while Vineflower uses nested else branches around the corresponding operations. Both preserve the shutdown/await/logging order and encounter the same checked-exception barrier. evidence/source-repair-decision.json records why adding a throws clause, handler, helper or replacement platform signature was not established as a faithful repair. This is a measured source blocker, not a proof that no future faithful recovery exists.', '',
    '## Boundaries', '',
    'The recovered scope is only the selected owner closure. The bridge/context, stage-context, logger and Guava classes are not claimed as recovered. Structural MATCH is not runtime equivalence, runtime activation, dependency-runtime closure or whole-client readiness. No target/client/native code was executed, no network or installation was used, no git state was changed, and no nested agent was started.', '',
  ].join('\n');
  writeText('decompiled/agent45-wave3/01-core-bootstrap/REPORT.md', report);
  const checkPath = 'decompiled/agent45-wave3/01-core-bootstrap/final-checks.json';
  const predictedCount = [...walk('decompiled/agent45-wave3/01-core-bootstrap'), ...walk('fabric-mod/build/agent45-wave3/01-core-bootstrap')].filter(p => rel(p) !== 'decompiled/agent45-wave3/01-core-bootstrap/inventory.json').length + (fs.existsSync(abs(checkPath)) ? 0 : 1);
  write(checkPath, {schema: 'agent45-wave3-task01-final-checks-v1', status, result_sha256: sha('decompiled/agent45-wave3/01-core-bootstrap/result.json'), report_sha256: sha('decompiled/agent45-wave3/01-core-bootstrap/REPORT.md'), owned_file_count: predictedCount, protected_input_changes: changedInputs, selected_closure: [entry, nested], admission_union: 682, admissions_written: 0, reservations_consumed: 0, source_repairs: 0, original_bytes_copied_as_compiler_output: false, inventory_excludes_only_itself: true});
  const files = inventory();
  check(files.length === predictedCount, 'Owned inventory count changed during finalization');
  console.log(JSON.stringify({phase: 'finalize', status, emitted: emitted.length, positive_strict_matches: matches, strict_failures: fails, protected_input_changes: changedInputs.length, owned_files: files.length, calls: calls.length}, null, 2));
}

function audit() {
  loadCalls();
  const prefix = 'decompiled/agent45-wave3/01-core-bootstrap/';
  const inv = JSON.parse(readText(prefix + 'inventory.json'));
  const actual = [...walk(prefix), ...walk(build)].map(rel).filter(p => p !== prefix + 'inventory.json').sort();
  check(new Set(inv.files.map(p => p.path)).size === inv.files.length, 'Duplicate inventory paths');
  check(JSON.stringify(inv.files.map(p => p.path).sort()) === JSON.stringify(actual), 'Inventory does not cover every owned file');
  const pinned = new Map();
  let checkedPins = 0;
  const verifyPin = p => {
    check(p && p.path && /^[a-f0-9]{64}$/.test(p.sha256), 'Incomplete hash pin');
    const key = abs(p.path).toLowerCase();
    const previous = pinned.get(key);
    if (previous) check(previous.sha256 === p.sha256 && previous.bytes === p.bytes, 'Conflicting pins for ' + p.path);
    else {
      check(fs.existsSync(abs(p.path)) && fs.statSync(abs(p.path)).isFile(), 'Pinned file missing: ' + p.path);
      check(bytes(p.path) === p.bytes && sha(p.path) === p.sha256, 'Pinned file changed: ' + p.path);
      pinned.set(key, p);
    }
    checkedPins++;
  };
  inv.files.forEach(verifyPin);
  check(new Set(calls.map(c => c.id)).size === calls.length, 'Duplicate command IDs');
  for (const c of calls) {
    check(c.started_utc && c.finished_utc && Number.isInteger(c.exit_code) && c.error === null, 'Incomplete command receipt: ' + c.id);
    c.inputs.forEach(verifyPin);
    verifyPin(c.stdout); verifyPin(c.stderr);
  }
  const before = JSON.parse(readText(prefix + 'evidence/protected-inputs-before.json'));
  before.inputs.forEach(verifyPin);
  const tools = JSON.parse(readText(prefix + 'evidence/toolchain.json'));
  const verifyTree = value => {
    if (!value || typeof value !== 'object') return;
    if (typeof value.sha256 === 'string') verifyPin(value);
    else Object.values(value).forEach(verifyTree);
  };
  verifyTree(tools);
  const result = JSON.parse(readText(prefix + 'result.json'));
  const finalChecks = JSON.parse(readText(prefix + 'final-checks.json'));
  const selection = JSON.parse(readText(prefix + 'selection.json'));
  const summary = JSON.parse(readText(prefix + 'evidence/verification-summary.json'));
  const admitted = JSON.parse(readText(admission));
  check(admitted.length === 682 && new Set(admitted.map(p => p.entry)).size === 682, 'Admission head changed');
  check([entry, nested].every(p => !admitted.some(a => a.entry === p)), 'Selected closure overlaps admission head');
  check(JSON.stringify(selection.closure) === JSON.stringify([entry, nested]), 'Selection closure changed');
  const originalNames = readText(prefix + 'evidence/original-class-entries.txt').split(/\r?\n/).filter(p => p === entry || p.startsWith(owner + '$')).sort();
  check(JSON.stringify(originalNames) === JSON.stringify([entry, nested].sort()), 'Original closure inventory differs');
  for (const item of selection.original_classes) {
    verifyPin(item);
    const label = item.entry === entry ? 'owner' : 'nested';
    check(readText(prefix + 'commands/javap-' + label + '.stdout.txt').includes('SHA-256 checksum ' + item.sha256), 'javap checksum differs for ' + label);
  }
  for (const variant of ['readable', 'raw']) {
    check(sha('decompiled/render-complete/' + variant + '/' + owner + '.java') === sha(prefix + 'sources/cfr-' + variant + '/' + owner + '.java'), 'CFR source copy differs: ' + variant);
  }
  const shutdown = readText(prefix + 'commands/javap-owner.stdout.txt').match(/  public static void shutdown\(\);[\s\S]*?(?=\r?\n  public static)/)?.[0];
  check(shutdown && shutdown.includes('descriptor: ()V') && !/Exception table:|Exceptions:/.test(shutdown), 'Original shutdown exception facts differ');
  check(/17: invokeinterface.*ScheduledExecutorService.awaitTermination/.test(shutdown) && /49: invokevirtual.*ThreadPoolExecutor.awaitTermination/.test(shutdown), 'Original await instructions differ');
  const scoped = JSON.parse(readText(prefix + 'evidence/vineflower-output.json'));
  check(JSON.stringify(scoped.input_class_entries) === JSON.stringify([entry, nested].sort()), 'Vineflower input closure differs');
  scoped.sources.forEach(verifyPin);
  const compilerCalls = calls.filter(c => c.id.startsWith('compile-'));
  for (const c of compilerCalls) {
    check(c.exit_code === 1, 'Unexpected compiler exit: ' + c.id);
    const stderr = readText(c.stderr.path);
    check((stderr.match(/error: unreported exception InterruptedException; must be caught or declared to be thrown/g) || []).length === 2 && (stderr.match(/error:/g) || []).length === 2, 'Unexpected compiler diagnostics: ' + c.id);
    const stdout = readText(c.stdout.path);
    check(stdout.includes('hidden_classpath_classes_observed=[' + hiddenNames().join(', ') + ']') && stdout.includes('classfile_rewriting=false') && stdout.includes('target_classes_loaded_or_executed=false'), 'Compiler isolation receipt differs: ' + c.id);
    const argPath = c.arguments[c.arguments.indexOf('--arguments') + 1];
    const args = fs.readFileSync(abs(argPath), 'utf8').split('\0');
    const output = args[args.indexOf('-d') + 1];
    const empty = args[args.indexOf('-sourcepath') + 1];
    check(JSON.stringify(args) === JSON.stringify(compilerArguments(args.at(-1), output, empty)), 'Compiler options differ: ' + c.id);
    check(listFiles(empty).length === 0 && listFiles(output).length === 0, 'Compiler sourcepath or output is nonempty: ' + c.id);
  }
  check(compilerCalls.length === 6 && result.measurements.target_compiler_invocations === 6, 'Compiler trial count differs');
  check(summary.variants.length === 3 && summary.variants.every(v => !v.skipped && v.compiler_exit === 1 && v.emitted.length === 0), 'Variant summary differs');
  check(result.compiler.variants.every(v => v.trials.length === 2 && v.trials.every(t => t.diagnostic_count === 2 && t.exit_code === 1)), 'Result trial diagnostics differ');
  check(listFiles(build, '.class').length === 0, 'Unexpected compiler output bytes');
  check(summary.verification.length === 0 && summary.negative.skipped === true && summary.negative.reason === 'No compiler output', 'Verifier or negative-control claims differ');
  check(calls.every(c => !c.id.startsWith('strict-') && !c.id.startsWith('negative-')), 'Unexpected verifier invocation');
  check(result.status === 'COMPILE_BLOCKED_NO_OUTPUT' && finalChecks.status === result.status, 'Final status differs');
  check(result.measurements.recorded_commands === calls.length && result.measurements.emitted_classfiles === 0, 'Result measurements differ');
  check(result.strict_verifiers.positive_match_count === 0 && result.strict_verifiers.failed_or_nonmatch_count === 0, 'Unexpected strict claims');
  check(finalChecks.result_sha256 === sha(prefix + 'result.json') && finalChecks.report_sha256 === sha(prefix + 'REPORT.md'), 'Final report pins differ');
  check(finalChecks.owned_file_count === inv.files.length && finalChecks.inventory_excludes_only_itself === true, 'Final inventory claim differs');
  check(finalChecks.protected_input_changes.length === 0 && result.preservation.protected_input_changes.length === 0, 'Protected input changed');
  console.log(JSON.stringify({phase: 'audit', status: 'PASS', recovery_status: result.status, inventoried_files: inv.files.length, unique_pinned_files: pinned.size, checked_pin_references: checkedPins, command_receipts: calls.length, compiler_trials: compilerCalls.length, compiler_diagnostics_per_trial: 2, emitted_classfiles: 0, strict_runs: 0, negative_control: 'SKIPPED_NO_COMPILER_OUTPUT', selected_closure_disjoint_from_admission_head020: true}, null, 2));
}

const phase = process.argv[2];
try {
  if (phase === 'prepare') prepare();
  else if (phase === 'measure') measure();
  else if (phase === 'finalize') finalize();
  else if (phase === 'audit') audit();
  else throw new Error('Expected prepare, measure, finalize, or audit');
} catch (e) {
  console.error(e && e.stack ? e.stack : String(e));
  process.exitCode = 1;
}
