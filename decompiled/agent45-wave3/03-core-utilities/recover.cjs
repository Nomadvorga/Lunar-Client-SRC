'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');

const root = path.resolve(__dirname, '../../..');
const task = 'decompiled/agent45-wave3/03-core-utilities';
const build = 'fabric-mod/build/agent45-wave3/03-core-utilities';
const jar = 'lunar-original.jar';
const vineflower = 'decompiled/tools/vineflower/vineflower-1.12.0.jar';
const admission020 = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json';
const admittedHead = 'decompiled/agent45-wave2/52-buffered-stream-recovery/admitted-identities-head020.json';
const reservationAudit = 'decompiled/agent45-wave3/25-module-event-batch/evidence/reservation-audit.json';
const reservationSources = [
  'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
  'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
];
const compiler = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java';
const currentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const historicalVerifier = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
const j17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const j21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';

const candidates = [
  {
    id: 'corner-enum',
    owner: 'com/moonsworth/lunar/client/util/CICIOCIOOCROCIORCRHOHHRRIOOHHI',
    expectedClosure: [
      'com/moonsworth/lunar/client/util/CICIOCIOOCROCIORCRHOHHRRIOOHHI.class',
      'com/moonsworth/lunar/client/util/CICIOCIOOCROCIORCRHOHHRRIOOHHI$1.class',
    ],
  },
  {
    id: 'direction-enum',
    owner: 'com/moonsworth/lunar/client/util/COCICIOHOOIIHHHIRCHORHIIHOHRIR',
    expectedClosure: [
      'com/moonsworth/lunar/client/util/COCICIOHOOIIHHHIRCHORHIIHOHRIR.class',
      'com/moonsworth/lunar/client/util/COCICIOHOOIIHHHIRCHORHIIHOHRIR$1.class',
    ],
  },
  {
    id: 'float-array-buffer',
    owner: 'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
    expectedClosure: [
      'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',
    ],
  },
].map(x => ({...x, entry: x.owner + '.class'}));

const dirs = [
  'commands', 'evidence', 'sources/cfr-readable', 'sources/cfr-raw',
  'sources/vineflower', 'original-classes', 'admission', 'strict',
];
const abs = p => path.isAbsolute(p) ? p : path.join(root, p);
const rel = p => path.relative(root, abs(p)).replaceAll('\\', '/');
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(abs(p))).digest('hex');
const bytes = p => fs.statSync(abs(p)).size;
const pin = p => ({path: rel(p), bytes: bytes(p), sha256: sha(p)});
const mkdir = p => fs.mkdirSync(abs(p), {recursive: true});
const write = (p, value) => { mkdir(path.dirname(p)); fs.writeFileSync(abs(p), JSON.stringify(value, null, 2) + '\n'); };
const writeText = (p, value) => { mkdir(path.dirname(p)); fs.writeFileSync(abs(p), value.endsWith('\n') ? value : value + '\n'); };
const read = p => fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, '');
const check = (ok, message) => { if (!ok) throw new Error(message); };
const exists = p => fs.existsSync(abs(p));
const copy = (from, to) => { mkdir(path.dirname(to)); fs.copyFileSync(abs(from), abs(to)); };

function walk(p) {
  const d = abs(p);
  if (!fs.existsSync(d)) return [];
  const out = [];
  for (const e of fs.readdirSync(d, {withFileTypes: true})) {
    const child = path.join(p, e.name);
    if (e.isSymbolicLink()) throw new Error('Symlink is not an owned regular input: ' + child);
    if (e.isDirectory()) out.push(...walk(child));
    else if (e.isFile()) out.push(child);
  }
  return out.sort();
}
function list(p, suffix = '') { return walk(p).filter(x => !suffix || x.endsWith(suffix)); }

let calls = [];
function loadCalls() {
  const p = abs(task + '/commands/index.json');
  if (fs.existsSync(p)) calls = JSON.parse(fs.readFileSync(p, 'utf8'));
}
function saveCalls() { write(task + '/commands/index.json', calls); }
function run(id, executable, args, inputs = [], options = {}) {
  const previous = calls.find(x => x.id === id);
  if (previous) {
    check(previous.executable === executable && JSON.stringify(previous.arguments) === JSON.stringify(args), 'Receipt arguments changed for ' + id);
    return previous;
  }
  const stdoutPath = task + '/commands/' + id + '.stdout.txt';
  const stderrPath = task + '/commands/' + id + '.stderr.txt';
  const record = {
    id, executable, arguments: args, working_directory: options.cwd || root,
    inputs: inputs.map(p => pin(p)), started_utc: new Date().toISOString(),
  };
  calls.push(record); saveCalls();
  const result = cp.spawnSync(executable, args, {
    cwd: options.cwd || root, encoding: 'utf8', timeout: options.timeout || 120000,
    maxBuffer: 64 * 1024 * 1024, windowsHide: true,
    env: {...process.env, JAVA_TOOL_OPTIONS: '', JDK_JAVA_OPTIONS: '', CLASSPATH: ''},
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

function ownerBinary(c) { return c.owner.replaceAll('/', '.'); }
function sourcePath(c, variant) {
  if (variant === 'cfr-readable') return task + '/sources/cfr-readable/' + c.owner + '.java';
  if (variant === 'cfr-raw') return task + '/sources/cfr-raw/' + c.owner + '.java';
  const suffix = '/' + c.owner + '.java';
  return list(task + '/sources/vineflower', '.java').find(p => p.replaceAll('\\', '/').endsWith(suffix)) || null;
}
function hiddenNames(c) { return c.expectedClosure.map(x => x.slice(0, -6).replaceAll('/', '.')); }
function compilerArgs(source, output, emptySourcepath) {
  return [
    '--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8',
    '-sourcepath', abs(emptySourcepath), '-classpath', abs(build + '/empty-classpath'),
    '-d', abs(output), abs(source),
  ];
}
function classifyReport(report) {
  if (!report) return {selected: null, matched: null, mismatched: null, unresolved: null, original_missing: null, errors: null, statuses: []};
  const results = Array.isArray(report.results) ? report.results : [];
  const statuses = results.map(x => x.status || null);
  return {
    selected: report.selected ?? results.length,
    matched: report.matched ?? statuses.filter(x => x === 'MATCH').length,
    mismatched: report.mismatched ?? statuses.filter(x => x === 'MISMATCH').length,
    unresolved: report.unresolved ?? statuses.filter(x => x === 'UNRESOLVED').length,
    original_missing: report.original_missing ?? null,
    errors: Array.isArray(report.errors) ? report.errors.length : null,
    statuses,
  };
}

function recursiveStrings(value, pathName, wanted, out) {
  if (typeof value === 'string') {
    for (const w of wanted) if (value.includes(w)) out.push({field: pathName, value});
  } else if (Array.isArray(value)) value.forEach((x, i) => recursiveStrings(x, pathName + '[' + i + ']', wanted, out));
  else if (value && typeof value === 'object') for (const [k, v] of Object.entries(value)) recursiveStrings(v, pathName ? pathName + '.' + k : k, wanted, out);
}

function reconstructAdmissions() {
  const identities = new Map();
  const inputs = new Map();
  const loadPinned = (p, expected) => {
    const observed = pin(p);
    if (expected?.bytes !== undefined) check(observed.bytes === expected.bytes, 'Admission manifest byte count changed: ' + p);
    if (expected?.sha256) check(observed.sha256 === expected.sha256, 'Admission manifest hash changed: ' + p);
    inputs.set(p, observed);
    return JSON.parse(read(p));
  };
  const add = (manifest, authority) => {
    const rows = ['classes', 'accepted', 'entries', 'rows'].map(k => manifest[k]).find(x => Array.isArray(x));
    check(rows, 'No admission identity rows: ' + authority);
    for (const row of rows) {
      const label = row.pipeline || row.classification;
      const pipeline = /^ordinary(?:$|-)/.test(label) ? 'ordinary' : /^adapted(?:$|-)/.test(label) ? 'adapted' : null;
      check(pipeline && !identities.has(row.entry), 'Unknown or duplicate admitted identity: ' + row.entry);
      identities.set(row.entry, {entry: row.entry, pipeline, authority});
    }
  };
  const contribution = meta => add(loadPinned(meta.path, meta), meta.path);
  const v9Path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
  const v9 = loadPinned(v9Path);
  add(loadPinned(v9.baseline.path, v9.baseline), v9.baseline.path);
  for (const c of v9.contributions) contribution(c);
  const steps = [];
  for (let n = 1; n <= 20; n++) {
    const p = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(n).padStart(3, '0') + '.json';
    const ad = loadPinned(p);
    const expectedPrevious = n === 1 ? v9Path : 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(n - 1).padStart(3, '0') + '.json';
    check(ad.previous.path === expectedPrevious, 'Admission predecessor differs: ' + p);
    loadPinned(ad.previous.path, ad.previous);
    contribution(ad.contribution);
    const values = [...identities.values()];
    const counts = {ordinary: values.filter(x => x.pipeline === 'ordinary').length, adapted: values.filter(x => x.pipeline === 'adapted').length, union: identities.size};
    check(counts.ordinary === ad.current.ordinary && counts.adapted === ad.current.adapted && counts.union === ad.current.union, 'Reconstructed admission totals differ: ' + p);
    steps.push({path: p, counts});
  }
  const rows = [...identities.values()].sort((a, b) => a.entry.localeCompare(b.entry));
  const copied = JSON.parse(read(admittedHead)).slice().sort((a, b) => a.entry.localeCompare(b.entry));
  check(rows.length === 682 && JSON.stringify(rows.map(x => [x.entry, x.pipeline])) === JSON.stringify(copied.map(x => [x.entry, x.pipeline])), 'Copied identity head differs from reconstructed admission chain');
  write(task + '/admission/reconstruction.json', {schema: 'task03-head020-reconstruction-v1', inputs: [...inputs.values()], steps, counts: {ordinary: 336, adapted: 346, union: 682}, copied_identity_set_matches: true, duplicate_identities: 0});
  write(task + '/admission/admitted-identities-head020.json', rows);
  return {rows, inputs: [...inputs.values()]};
}

function priorOutputAudit() {
  const wanted = candidates.flatMap(c => [c.owner, c.entry, ...c.expectedClosure]);
  const metadataPattern = /(result|selection|inventory|emitted|closure|admission|reservation|accepted|history|final|failure|proposal|ledger)/i;
  const references = [];
  for (const base of ['decompiled/agent45-wave2', 'decompiled/agent45-wave3', 'decompiled/roundtrip-candidates']) {
    for (const p of walk(base)) {
      const rp = rel(p);
      if (rp.startsWith(task + '/') || !metadataPattern.test(rp) || !/\.(json|jsonl|csv|txt|md)$/i.test(p)) continue;
      if (/\/(verified-source-bundle[^/]*|verified-source-bundles|payload|objects|sources|protected[^/]*)\//i.test(rp)) continue;
      if (bytes(p) > 12 * 1024 * 1024) continue;
      let text;
      try { text = read(p); } catch { continue; }
      if (!wanted.some(x => text.includes(x))) continue;
      let hits = [];
      if (/\.json$/i.test(p)) {
        try { recursiveStrings(JSON.parse(text), '', wanted, hits); } catch { hits = [{field: '$text', value: 'JSON parse failed; exact token present'}]; }
      } else {
        hits = text.split(/\r?\n/).map((line, i) => ({field: 'line ' + (i + 1), value: line})).filter(x => wanted.some(w => x.value.includes(w))).slice(0, 25);
      }
      references.push({path: rp, bytes: bytes(p), sha256: sha(p), hits: hits.slice(0, 80)});
    }
  }
  return references.sort((a, b) => a.path.localeCompare(b.path));
}

function prepare() {
  loadCalls();
  for (const d of dirs) mkdir(task + '/' + d);
  mkdir(build + '/tmp');
  mkdir(build + '/empty-classpath');
  for (const c of candidates) {
    mkdir(build + '/classes-' + c.id + '-cfr-readable');
    mkdir(build + '/classes-' + c.id + '-cfr-raw');
    mkdir(build + '/classes-' + c.id + '-vineflower');
    mkdir(build + '/empty-sourcepath-' + c.id);
  }
  check(sha(jar) === '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441', 'Unexpected original JAR hash');
  check(sha(vineflower) === '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d', 'Unexpected Vineflower hash');

  const listing = run('original-jar-list', 'jar', ['tf', abs(jar)], [jar]);
  check(listing.exit_code === 0, 'jar tf failed');
  const entries = read(listing.stdout.path).split(/\r?\n/).filter(Boolean);
  const classes = entries.filter(x => x.endsWith('.class'));
  writeText(task + '/evidence/original-class-entries.txt', classes.join('\n'));

  const reconstructed = reconstructAdmissions();
  const admission = reconstructed.rows;
  const a20 = JSON.parse(read(admission020));
  check(admission.length === 682 && new Set(admission.map(x => x.entry)).size === 682, 'Head020 identity array changed');
  check(a20.current && a20.current.ordinary === 336 && a20.current.adapted === 346 && a20.current.union === 682, 'Admission-020 totals changed');
  const admitted = new Set(admission.map(x => x.entry));

  const reservations = [];
  const reservationObject = JSON.parse(read(reservationAudit));
  for (const x of reservationObject.reservedClassEntries || []) reservations.push(x);
  for (const p of reservationSources) {
    const values = [];
    recursiveStrings(JSON.parse(read(p)), '', ['.class'], values);
    for (const x of values) if (x.value.endsWith('.class')) reservations.push(x.value);
  }
  const priorReferences = priorOutputAudit();
  const priorClassOutputs = [];
  for (const base of ['fabric-mod/build/agent45-wave2', 'fabric-mod/build/agent45-wave3']) {
    for (const p of walk(base)) if (p.endsWith('.class')) {
      const q = rel(p);
      for (const c of candidates) if (q.endsWith('/' + c.entry) || c.expectedClosure.some(x => q.endsWith('/' + x))) priorClassOutputs.push(q);
    }
  }
  const eligibility = candidates.map(c => {
    const closure = classes.filter(x => x === c.entry || x.startsWith(c.owner + '$')).sort((a, b) => a.localeCompare(b));
    const admittedHits = closure.filter(x => admitted.has(x));
    const reservationHits = closure.filter(x => reservations.includes(x));
    const metadataHits = priorReferences.filter(x => c.expectedClosure.some(e => x.hits.some(h => h.value.includes(e))) || x.hits.some(h => h.value.includes(c.owner)));
    return {
      id: c.id, owner: ownerBinary(c), expected_closure: c.expectedClosure, original_closure: closure,
      exact_closure: closure.length === c.expectedClosure.length && closure.every(x => c.expectedClosure.includes(x)),
      head020_overlap: admittedHits, reservation_overlap: reservationHits,
      prior_class_output_paths: priorClassOutputs.filter(x => c.expectedClosure.some(e => x.endsWith('/' + e))),
      prior_metadata_references: metadataHits.map(x => x.path),
      eligible_static_screen: closure.length === c.expectedClosure.length && closure.every(x => c.expectedClosure.includes(x)) && !admittedHits.length && !reservationHits.length && !priorClassOutputs.some(x => c.expectedClosure.some(e => x.endsWith('/' + e))),
    };
  });
  write(task + '/evidence/eligibility-audit.json', {
    schema: 'agent45-wave3-task03-eligibility-audit-v1', admission_head: {path: admittedHead, sha256: sha(admittedHead), count: admission.length},
    admission_020: {path: admission020, sha256: sha(admission020), current: a20.current},
    reservation_snapshots: [reservationAudit, ...reservationSources].map(p => ({path: p, ...pin(p)})),
    prior_metadata_reference_count: priorReferences.length, prior_metadata_references: priorReferences,
    prior_class_output_paths: priorClassOutputs, candidates: eligibility,
    admissions_written: 0, reservations_consumed: 0,
  });
  if (!eligibility.every(x => x.eligible_static_screen)) {
    console.error(JSON.stringify(eligibility.map(x => ({id: x.id, exact_closure: x.exact_closure, head020_overlap: x.head020_overlap, reservation_overlap: x.reservation_overlap, prior_class_output_paths: x.prior_class_output_paths})), null, 2));
    throw new Error('Candidate eligibility screen failed');
  }

  const selected = [];
  for (const c of candidates) {
    const readable = 'decompiled/render-complete/readable/' + c.owner + '.java';
    const raw = 'decompiled/render-complete/raw/' + c.owner + '.java';
    check(exists(readable) && exists(raw), 'CFR source missing for ' + c.id);
    copy(readable, task + '/sources/cfr-readable/' + c.owner + '.java');
    copy(raw, task + '/sources/cfr-raw/' + c.owner + '.java');
    const originalClasses = c.expectedClosure.map(x => ({entry: x, path: task + '/original-classes/' + x, ...(() => { const dst = task + '/original-classes/' + x; mkdir(path.dirname(dst)); return {}; })()}));
    const extract = run('extract-original-' + c.id, 'jar', ['xf', abs(jar), ...c.expectedClosure], [jar], {cwd: abs(task + '/original-classes')});
    check(extract.exit_code === 0, 'Original extraction failed for ' + c.id);
    for (const row of originalClasses) { check(exists(row.path), 'Extracted class missing: ' + row.entry); row.bytes = bytes(row.path); row.sha256 = sha(row.path); }

    const javapInputs = [jar, j21 + '/bin/javap.exe', j21 + '/release', j21 + '/lib/modules'];
    for (const entry of c.expectedClosure) {
      const binary = entry.slice(0, -6).replaceAll('/', '.');
      const r = run('javap-' + c.id + '-' + entry.replaceAll('/', '_').replace(/\$/g, 'nested'), abs(j21 + '/bin/javap.exe'), ['-J-Xmx512m', '-classpath', abs(jar), '-v', '-p', '-c', '-s', binary], javapInputs);
      check(r.exit_code === 0, 'javap failed for ' + c.id + ' ' + binary);
    }
    selected.push({c, closure: c.expectedClosure, originalClasses, cfr: {readable, raw}});
  }

  write(task + '/selection.json', {
    schema: 'agent45-wave3-task03-selection-v1', original_jar: {path: jar, sha256: sha(jar)},
    selected: selected.map(x => ({id: x.c.id, owner: ownerBinary(x.c), closure: x.closure, original_classes: x.originalClasses.map(y => ({entry: y.entry, bytes: y.bytes, sha256: y.sha256})),
      cfr_inputs: [{variant: 'readable', path: x.cfr.readable, copy: task + '/sources/cfr-readable/' + x.c.owner + '.java', ...pin(task + '/sources/cfr-readable/' + x.c.owner + '.java')}, {variant: 'raw', path: x.cfr.raw, copy: task + '/sources/cfr-raw/' + x.c.owner + '.java', ...pin(task + '/sources/cfr-raw/' + x.c.owner + '.java')}]})),
      selection_reason: 'Three disjoint small utility owners: corner geometry enum, cardinal direction enum, and growable float-array buffer; exact original closures are retained and no admission/reservation overlap was found.',
  });
  write(task + '/evidence/protected-inputs-before.json', {
    qualification: 'Read-only pins observed before isolated compilation; not retrospective first-read timing proof.',
    inputs: [...new Set([jar, vineflower, compiler, currentVerifier, historicalVerifier, admission020, admittedHead, reservationAudit, ...reservationSources,
      ...reconstructed.inputs.map(p => p.path),
      ...candidates.flatMap(c => ['decompiled/render-complete/readable/' + c.owner + '.java', 'decompiled/render-complete/raw/' + c.owner + '.java'])])].map(p => ({path: p, ...pin(p)})),
  });
  write(task + '/evidence/toolchain.json', {
    jdk17: {root: j17, java: pin(j17 + '/bin/java.exe'), modules: pin(j17 + '/lib/modules'), ct_sym: pin(j17 + '/lib/ct.sym'), release: pin(j17 + '/release')},
    jdk21: {root: j21, java: pin(j21 + '/bin/java.exe'), javap: pin(j21 + '/bin/javap.exe'), modules: pin(j21 + '/lib/modules'), release: pin(j21 + '/release')},
    compiler: {path: compiler, ...pin(compiler)}, current_verifier: {path: currentVerifier, ...pin(currentVerifier)}, historical_verifier: {path: historicalVerifier, ...pin(historicalVerifier)},
    original_jar: {path: jar, ...pin(jar)}, vineflower: {path: vineflower, ...pin(vineflower)},
  });
  for (const x of selected) write(task + '/lineage-' + x.c.id + '.json', {
    schema: 'agent45-wave3-task03-lineage-v1', owner: ownerBinary(x.c), closure: x.closure,
    source_provenance: 'Existing CFR 0.152 readable/raw sources retained; local Vineflower 1.12.0 decompiled only into task-owned output.',
    original: {jar: jar, jar_sha256: sha(jar), classes: x.originalClasses.map(y => ({entry: y.entry, bytes: y.bytes, sha256: y.sha256}))},
    compile_time_dependencies: x.c.id === 'direction-enum' ? ['java.lang', 'java.util.concurrent.ThreadLocalRandom'] : ['java.lang'],
    original_jar_on_compiler_classpath: false, external_dependencies: [],
    admissions: {head: admittedHead, counts: {ordinary: 336, adapted: 346, union: 682}, writes: 0}, supplier_credit: 0, target_execution: false,
  });
  console.log(JSON.stringify({phase: 'prepare', selected: selected.map(x => ({id: x.c.id, closure: x.closure})), calls: calls.length}, null, 2));
}

function stageVineflower(x) {
  const input = task + '/evidence/vineflower-input-' + x.c.id + '.jar';
  const args = ['cf', abs(input)];
  for (const entry of x.closure) args.push('-C', abs(task + '/original-classes'), entry);
  const archive = run('vineflower-input-jar-' + x.c.id, 'jar', args, x.closure.map(e => task + '/original-classes/' + e));
  check(archive.exit_code === 0, 'Vineflower input staging failed for ' + x.c.id);
  const listed = run('vineflower-input-list-' + x.c.id, 'jar', ['tf', abs(input)], [input]);
  check(listed.exit_code === 0, 'Vineflower input listing failed for ' + x.c.id);
  const inputEntries = read(listed.stdout.path).split(/\r?\n/).filter(Boolean).sort();
  const inputClasses = inputEntries.filter(e => e.endsWith('.class')).sort();
  check(JSON.stringify(inputClasses) === JSON.stringify(x.closure.slice().sort()), 'Vineflower archive closure differs for ' + x.c.id);
  const out = task + '/sources/vineflower';
  const vf = run('vineflower-decompile-' + x.c.id, abs(j21 + '/bin/java.exe'), ['-Xmx1024m', '-jar', abs(vineflower), '--folder', abs(input), abs(out)], [vineflower, input, j21 + '/bin/java.exe', j21 + '/release'], {timeout: 120000});
  check(vf.exit_code === 0, 'Vineflower decompilation failed for ' + x.c.id);
  const sources = list(out, '.java').map(p => ({path: p, ...pin(p)}));
  check(sourcePath(x.c, 'vineflower'), 'Vineflower source missing for ' + x.c.id);
  write(task + '/evidence/vineflower-' + x.c.id + '.json', {artifact: vineflower, artifact_sha256: sha(vineflower), input_archive: input, input_entries: inputEntries, input_class_entries: inputClasses, command: vf, sources, unavailable: false});
  return {input, inputEntries, vf, source: sourcePath(x.c, 'vineflower')};
}

function compileVariant(x, variant, source, options = {}) {
  const trial = x.c.id + '-' + variant;
  const out = build + '/classes-' + trial;
  const empty = build + '/empty-sourcepath-' + x.c.id;
  const args = compilerArgs(source, out, empty);
  if (options.classpath) args[args.indexOf('-classpath') + 1] = options.classpath.map(abs).join(path.delimiter);
  const argFile = task + '/evidence/compiler-arguments-' + trial + '.nul';
  fs.writeFileSync(abs(argFile), args.join('\0'));
  write(task + '/evidence/compiler-arguments-' + trial + '.json', {candidate: x.c.id, variant, args, hidden_classpath_binary_names: hiddenNames(x.c), output: rel(out)});
  const r = run('compile-' + trial, abs(j17 + '/bin/java.exe'), ['-Xmx768m', '-Djava.io.tmpdir=' + abs(build + '/tmp'), abs(compiler), '--arguments', abs(argFile), '--source-count', '1', '--hidden-classes', hiddenNames(x.c).join(',')], [source, compiler, argFile, ...(options.inputs || []), j17 + '/bin/java.exe', j17 + '/lib/modules', j17 + '/lib/ct.sym']);
  const emitted = list(out, '.class').map(p => ({entry: path.relative(abs(out), abs(p)).replaceAll('\\', '/'), ...pin(p)}));
  write(task + '/evidence/emitted-' + trial + '.json', {candidate: x.c.id, variant, compiler_exit: r.exit_code, emitted, expected_closure: x.closure, complete_owner_emitted: JSON.stringify(emitted.map(y => y.entry).sort()) === JSON.stringify(x.closure.slice().sort())});
  return {candidate: x.c.id, variant, source, output: out, args, receipt: r, emitted};
}

function verifyVariant(item, verifierLabel, verifierSource) {
  const report = task + '/strict/' + item.candidate + '-' + item.variant + '-' + verifierLabel + '.json';
  const r = run('strict-' + item.candidate + '-' + item.variant + '-' + verifierLabel, abs(j21 + '/bin/java.exe'), ['-Xmx768m', abs(verifierSource), '--original', abs(jar), '--recompiled', abs(item.output), '--output', abs(report)], [verifierSource, jar, ...item.emitted.map(x => item.output + '/' + x.entry), j21 + '/bin/java.exe', j21 + '/lib/modules']);
  const parsed = exists(report) ? JSON.parse(read(report)) : null;
  return {candidate: item.candidate, variant: item.variant, verifier: verifierLabel, report, receipt: r, summary: classifyReport(parsed), parsed};
}

function makeNegative(item, needle, replacement) {
  const source = item.emitted.find(x => x.entry === needle.entry) || item.emitted[0];
  check(source, 'No emitted class available for negative control');
  const out = build + '/negative-control/' + item.candidate;
  fs.cpSync(abs(item.output), abs(out), {recursive: true});
  const target = out + '/' + source.entry;
  const original = fs.readFileSync(abs(target));
  const from = Buffer.from(needle.text);
  const to = Buffer.from(replacement);
  const offset = original.indexOf(from);
  check(offset >= 0 && from.length === to.length, 'Negative-control byte needle not found or length changed');
  const mutated = Buffer.from(original); to.copy(mutated, offset); fs.writeFileSync(abs(target), mutated);
  const reports = [];
  for (const [label, verifier] of [['current', currentVerifier], ['historical', historicalVerifier]]) {
    const report = task + '/strict/negative-' + item.candidate + '-' + label + '.json';
    const r = run('negative-' + item.candidate + '-' + label, abs(j21 + '/bin/java.exe'), ['-Xmx512m', abs(verifier), '--original', abs(jar), '--recompiled', abs(out), '--output', abs(report)], [verifier, jar, target, j21 + '/bin/java.exe', j21 + '/lib/modules']);
    const parsed = exists(report) ? JSON.parse(read(report)) : null;
    reports.push({verifier: label, report, receipt: r, summary: classifyReport(parsed), parsed});
  }
  return {candidate: item.candidate, entry: source.entry, field: needle.text, replacement, offset, original_sha256: sha(item.output + '/' + source.entry), mutated_sha256: sha(target), reports, expected_failure: true};
}

function measure() {
  loadCalls();
  const selected = JSON.parse(read(task + '/selection.json')).selected;
  const work = [];
  for (const selectedRow of selected) {
    const c = candidates.find(y => y.id === selectedRow.id);
    const x = {c, closure: selectedRow.closure};
    const vf = stageVineflower(x);
    const variants = [];
    for (const variant of ['cfr-readable', 'cfr-raw', 'vineflower']) {
      const source = variant === 'vineflower' ? vf.source : sourcePath(c, variant);
      variants.push(compileVariant(x, variant, source));
    }
    const verification = [];
    for (const item of variants.filter(y => y.emitted.length)) for (const [label, verifier] of [['current', currentVerifier], ['historical', historicalVerifier]]) verification.push(verifyVariant(item, label, verifier));
    work.push({id: c.id, closure: x.closure, variants, verification});
  }
  const first = work.flatMap(x => x.variants).find(x => x.emitted.length && x.variant === 'cfr-readable');
  const negative = first ? makeNegative(first, {entry: candidates.find(c => c.id === first.candidate).entry, text: first.candidate === 'float-array-buffer' ? 'size' : 'getOpposite'}, first.candidate === 'float-array-buffer' ? 'sizz' : 'getOppositz') : {skipped: true, reason: 'No compiler output'};
  write(task + '/evidence/verification-summary.json', {schema: 'agent45-wave3-task03-verification-summary-v1', candidates: work, negative});
  console.log(JSON.stringify({phase: 'measure', candidates: work.map(x => ({id: x.id, variants: x.variants.map(y => ({variant: y.variant, exit: y.receipt.exit_code, emitted: y.emitted.length})), strict: x.verification.length})), negative: negative.skipped ? 'skipped' : negative.reports.map(x => x.summary)}, null, 2));
}

function inventory() {
  const files = [];
  for (const p of walk(task)) if (rel(p) !== task + '/inventory.json') files.push({path: rel(p), bytes: bytes(p), sha256: sha(p)});
  for (const p of walk(build)) files.push({path: rel(p), bytes: bytes(p), sha256: sha(p)});
  files.sort((a, b) => a.path.localeCompare(b.path));
  write(task + '/inventory.json', {schema: 'agent45-wave3-task-owned-inventory-v1', generated_utc: new Date().toISOString(), files});
  return files;
}

function finalize() {
  loadCalls();
  const summary = JSON.parse(read(task + '/evidence/verification-summary.json'));
  const allVariants = summary.candidates.flatMap(x => x.variants);
  const allVerification = summary.candidates.flatMap(x => x.verification);
  const emittedCount = allVariants.reduce((n, x) => n + x.emitted.length, 0);
  const completeVariants = allVariants.filter(x => x.emitted.map(y => y.entry).sort().join('|') === candidates.find(c => c.id === x.candidate).expectedClosure.slice().sort().join('|'));
  const strictPasses = allVerification.filter(x => x.receipt.exit_code === 0 && x.summary.mismatched === 0 && x.summary.unresolved === 0 && x.summary.statuses.every(s => s === 'MATCH'));
  const strictFailures = allVerification.filter(x => !strictPasses.includes(x));
  const positiveExpected = completeVariants.length * 2;
  const status = completeVariants.length === allVariants.length && strictPasses.length === positiveExpected ? 'RECOVERED_STRICT_MATCH_ALL_VARIANTS' : emittedCount ? 'COMPILED_STRICT_VARIANT_DIFFERENCES' : 'COMPILE_BLOCKED_NO_OUTPUT';
  const before = JSON.parse(read(task + '/evidence/protected-inputs-before.json'));
  const changedInputs = before.inputs.filter(p => sha(p.path) !== p.sha256 || bytes(p.path) !== p.bytes).map(p => ({before: p, after: pin(p.path)}));
  const eligibility = JSON.parse(read(task + '/evidence/eligibility-audit.json'));
  const sourceVariants = candidates.map(c => ({id: c.id, readable: {path: sourcePath(c, 'cfr-readable'), sha256: sha(sourcePath(c, 'cfr-readable')), bytes: bytes(sourcePath(c, 'cfr-readable'))}, raw: {path: sourcePath(c, 'cfr-raw'), sha256: sha(sourcePath(c, 'cfr-raw')), bytes: bytes(sourcePath(c, 'cfr-raw'))}, vineflower: {path: sourcePath(c, 'vineflower'), sha256: sourcePath(c, 'vineflower') ? sha(sourcePath(c, 'vineflower')) : null, bytes: sourcePath(c, 'vineflower') ? bytes(sourcePath(c, 'vineflower')) : null}}));
  write(task + '/result.json', {
    schema: 'agent45-wave3-core-utilities-v1', task: '03', date: '2026-12-01', status,
    targets: candidates.map(c => ({id: c.id, owner: ownerBinary(c), closure: c.expectedClosure, original_jar: {path: jar, sha256: sha(jar)}})),
    source: {variants: sourceVariants, cfr_provenance: 'Existing CFR 0.152 readable/raw inputs', vineflower_provenance: 'Pinned local Vineflower 1.12.0 used read-only; output retained separately', source_repairs: []},
    eligibility, compiler: {variants: allVariants.map(x => ({candidate: x.candidate, variant: x.variant, compiler_exit: x.receipt.exit_code, emitted: x.emitted, complete_owner_emitted: x.emitted.map(y => y.entry).sort().join('|') === candidates.find(c => c.id === x.candidate).expectedClosure.slice().sort().join('|')})), classpath: [build + '/empty-classpath'], original_jar_on_compiler_classpath: false, external_dependencies: [], original_target_implementation_hidden: true, target_execution: false},
    strict_verifiers: {current: {path: currentVerifier, sha256: sha(currentVerifier)}, historical: {path: historicalVerifier, sha256: sha(historicalVerifier)}, runs: allVerification, positive_match_count: strictPasses.length, failed_or_nonmatch_count: strictFailures.length},
    negative_control: summary.negative,
    baseline: {head: admittedHead, counts: {ordinary: 336, adapted: 346, union: 682}, target_absent: eligibility.candidates.every(x => x.eligible_static_screen), admissions_written: 0, reservations_consumed: 0},
    measurements: {recorded_commands: calls.length, candidate_count: candidates.length, compiler_variants: allVariants.length, target_compiler_invocations: calls.filter(x => x.id.startsWith('compile-')).length, strict_verifier_invocations: calls.filter(x => x.id.startsWith('strict-')).length, negative_control_attempts: calls.filter(x => x.id.startsWith('negative-')).length, vineflower_invocations: calls.filter(x => x.id.startsWith('vineflower-decompile-')).length, emitted_classfiles: emittedCount},
    preservation: {protected_input_changes: changedInputs, shared_writes: 0, network: false, installations: false, nested_agents: false, git_mutations: false, target_execution: false, native_library_execution: false},
    limitations: ['Structural strict MATCH is not runtime proof or original-source identity.', 'No admission or shared baseline change was made.', 'Static reservation/history scans report textual references separately from actual task-owned emitted-class output.'],
    owned_paths: [task, build],
  });
  const report = [
    '# Wave3 Task 03 — core utilities', '', `Status: **${status}**.`, '',
    'Three disjoint utility owners were screened against admission head020, the retained reservation snapshots, prior task metadata and the original-JAR static closure. No admission or shared file was changed.', '',
    '## Selected closures', '',
    ...candidates.map(c => `- **${c.id}** — \`${ownerBinary(c)}\`; closure: ${c.expectedClosure.map(x => '`' + x + '`').join(', ')}.`), '',
    '## Evidence', '',
    `- Original JAR: \`${jar}\`, SHA-256 \`${sha(jar)}\`; complete class inventory and extracted original bytes are retained under evidence/ and original-classes/.`,
    '- CFR readable and raw source copies are retained without modification.',
    '- Local Vineflower 1.12.0 is pinned by hash and decompiled only from exact task-owned closure archives; each output and command receipt is retained.',
    '- JDK 21 javap receipts cover every selected original owner and synthetic nested enum class.',
    '- Eligibility evidence records head020 disjointness, reservation checks, previous class-output scans and textual prior metadata references without treating references as ownership.', '',
    '## Compilation and strict verification', '',
    `- Each of the ${allVariants.length} source variants was compiled in an isolated JDK 17 output with release 17, disabled annotation processing/implicit compilation, empty sourcepath and classpath, and exact hidden target binary names. The original JAR was excluded from compilation.`,
    `- Complete emitted closures: ${completeVariants.length}/${allVariants.length}; unchanged current/historical strict positive matches: ${strictPasses.length}/${positiveExpected}.`,
    '- Negative-control mutations, diagnostics, stdout/stderr and strict reports are retained under commands/ and strict/.',
    '- Structural MATCH is not runtime equivalence, target execution, original-source identity or whole-client readiness.', '',
    '## Boundaries', '',
    'Only the selected owner closures are claimed. No target/client/native code was executed, no network or installation was used, no Git operation was performed, and no admission or shared file was written.',
  ].join('\n');
  writeText(task + '/REPORT.md', report);
  const checkPath = task + '/final-checks.json';
  const predicted = [...walk(task), ...walk(build)].filter(p => rel(p) !== task + '/inventory.json' && rel(p) !== checkPath).length + 1;
  write(checkPath, {schema: 'agent45-wave3-task03-final-checks-v1', status, result_sha256: sha(task + '/result.json'), report_sha256: sha(task + '/REPORT.md'), owned_file_count: predicted, protected_input_changes: changedInputs, selected_closures: candidates.map(c => c.expectedClosure), admission_union: 682, admissions_written: 0, reservations_consumed: 0, source_repairs: 0, inventory_excludes_only_itself: true});
  const files = inventory();
  check(files.length === predicted, 'Owned inventory count changed during finalization');
  console.log(JSON.stringify({phase: 'finalize', status, emitted: emittedCount, complete_variants: completeVariants.length, positive_strict_matches: strictPasses.length, strict_failures: strictFailures.length, protected_input_changes: changedInputs.length, owned_files: files.length, calls: calls.length}, null, 2));
}

function audit() {
  loadCalls();
  const inv = JSON.parse(read(task + '/inventory.json'));
  const actual = [...walk(task), ...walk(build)].map(rel).filter(p => p !== task + '/inventory.json').sort();
  check(JSON.stringify(inv.files.map(x => x.path).sort()) === JSON.stringify(actual), 'Inventory does not cover every owned file');
  check(new Set(inv.files.map(x => x.path)).size === inv.files.length, 'Duplicate inventory paths');
  for (const x of inv.files) check(fs.existsSync(abs(x.path)) && bytes(x.path) === x.bytes && sha(x.path) === x.sha256, 'Inventory hash drift: ' + x.path);
  for (const c of calls) {
    check(c.started_utc && c.finished_utc && c.error === null, 'Incomplete command receipt: ' + c.id);
    check(c.stdout && c.stderr && fs.existsSync(abs(c.stdout.path)) && fs.existsSync(abs(c.stderr.path)), 'Missing command output: ' + c.id);
    for (const p of c.inputs || []) check(fs.existsSync(abs(p.path)) && bytes(p.path) === p.bytes && sha(p.path) === p.sha256, 'Command input drift: ' + c.id + ' ' + p.path);
  }
  const before = JSON.parse(read(task + '/evidence/protected-inputs-before.json'));
  for (const p of before.inputs) check(bytes(p.path) === p.bytes && sha(p.path) === p.sha256, 'Protected input changed: ' + p.path);
  const result = JSON.parse(read(task + '/result.json'));
  if (result.schema === 'agent45-wave3-core-utilities-v2') {
    const proof = JSON.parse(read(task + '/evidence/final-proof.json'));
    const selection = JSON.parse(read(task + '/selection.json'));
    const summary = JSON.parse(read(task + '/evidence/verification-summary.json'));
    check(result.measurements.command_receipts === calls.length, 'Command measurement mismatch');
    check(summary.candidates.length === candidates.length, 'Preserved initial failed summary is missing');
    check(selection.selected.length === 3 && proof.selected.length === 3, 'Final selected owner count mismatch');
    check(JSON.stringify(selection.selected.flatMap(x => x.closure).sort()) === JSON.stringify(proof.aggregate.expected_closure.slice().sort()), 'Final selection closure differs from proof');
    check(proof.aggregate.verification.length === 2 && proof.aggregate.verification.every(x => x.receipt.exit_code === 0 && x.summary.selected === 3 && x.summary.matched === 3 && x.summary.mismatched === 0 && x.summary.unresolved === 0 && x.summary.original_missing === 0 && x.summary.errors === 0), 'Final positive strict proof failed');
    check(proof.negative_controls.length === 3 && proof.negative_controls.every(x => x.expected_rejection_observed && x.verification.length === 2 && x.verification.every(v => v.receipt.exit_code === 1 && v.summary.mismatched === 1 && v.summary.matched === 2)), 'Negative controls incomplete');
    check(result.admission_reconciliation.union === 682 && result.preservation.admissions_written === 0 && result.preservation.reservations_consumed === 0, 'Admission or reservation baseline changed');
    check(result.preservation.protected_input_changes.length === 0 && result.measurements.protected_input_changes.length === 0, 'Protected input drift recorded');
    check(result.measurements.strict_verifier_invocations === calls.filter(x => x.id.startsWith('strict-')).length, 'Strict invocation measurement mismatch');
    check(result.measurements.target_compiler_invocations === calls.filter(x => x.id.startsWith('compile-')).length, 'Compiler invocation measurement mismatch');
  } else {
    const summary = JSON.parse(read(task + '/evidence/verification-summary.json'));
    check(result.measurements.recorded_commands === calls.length, 'Command measurement mismatch');
    check(summary.candidates.length === candidates.length, 'Candidate summary mismatch');
    check(result.baseline.counts.union === 682 && result.baseline.admissions_written === 0 && result.baseline.reservations_consumed === 0, 'Baseline changed');
    check(result.preservation.protected_input_changes.length === 0, 'Protected input drift recorded');
  }
  console.log(JSON.stringify({phase: 'audit', status: result.status, inventory_files: inv.files.length, calls: calls.length, protected_input_changes: 0}, null, 2));
}

module.exports = {
  root, task, build, jar, vineflower, admission020, admittedHead,
  reservationAudit, reservationSources, compiler, currentVerifier, historicalVerifier,
  j17, j21, candidates, abs, rel, sha, bytes, pin, mkdir, write, writeText,
  read, check, exists, copy, walk, list, loadCalls, saveCalls, run,
  ownerBinary, sourcePath, hiddenNames, compilerArgs, classifyReport,
  recursiveStrings, stageVineflower, compileVariant, verifyVariant, makeNegative, inventory,
};

if (require.main === module) {
  const phase = process.argv[2] || 'all';
  try {
    if (phase === 'prepare' || phase === 'all') prepare();
    if (phase === 'measure' || phase === 'all') measure();
    if (phase === 'finalize' || phase === 'all') finalize();
    if (phase === 'audit' || phase === 'all') audit();
  } catch (error) {
    console.error(error.stack || String(error));
    process.exitCode = 1;
  }
}
