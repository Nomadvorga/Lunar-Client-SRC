'use strict';
const r = require('./recover.cjs');
const fs = require('fs');
const path = require('path');

const additional = [
  {id: 'utility-state-marker', purpose: 'Empty utility-state marker interface', owner: 'com/moonsworth/lunar/client/util/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'},
  {id: 'filename-extension-filter', purpose: 'FilenameFilter backed by an immutable extension set', owner: 'com/moonsworth/lunar/client/util/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'},
].map(c => ({...c, entry: c.owner + '.class', expectedClosure: [c.owner + '.class']}));
const dependencies = [
  {id: 'lombok-generated', jar: 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar', entries: ['lombok/Generated.class']},
  {id: 'commons-io', jar: 'decompiled/agent45-wave3/21-texture-image-batch/dependencies/commons-io-2.11.0.jar', entries: ['org/apache/commons/io/FilenameUtils.class', 'org/apache/commons/io/IOCase.class']},
];
const dependencyDir = r.build + '/dependency-classes';

function prepare() {
  r.loadCalls();
  const originals = r.read(r.task + '/evidence/original-class-entries.txt').split(/\r?\n/).filter(Boolean);
  const admitted = new Set(JSON.parse(r.read(r.task + '/admission/admitted-identities-head020.json')).map(x => x.entry));
  const reserved = new Set();
  function collect(x) {
    if (typeof x === 'string' && x.endsWith('.class')) reserved.add(x);
    else if (Array.isArray(x)) x.forEach(collect);
    else if (x && typeof x === 'object') Object.values(x).forEach(collect);
  }
  for (const p of [r.reservationAudit, ...r.reservationSources]) collect(JSON.parse(r.read(p)));
  const history = JSON.parse(r.read(r.task + '/evidence/replacement-history-scan.json'));
  r.check(history.outputs.length === 0, 'Prior class outputs need explicit classification before proceeding');
  const rows = additional.map(c => {
    const closure = originals.filter(x => x === c.entry || x.startsWith(c.owner + '$')).sort();
    const admittedHits = closure.filter(e => admitted.has(e));
    const reservedHits = closure.filter(e => reserved.has(e));
    r.check(JSON.stringify(closure) === JSON.stringify(c.expectedClosure), 'Unexpected original owner closure ' + c.id);
    r.check(!admittedHits.length && !reservedHits.length, 'Admission or reservation overlap ' + c.id);
    for (const variant of ['readable', 'raw']) {
      r.copy('decompiled/render-complete/' + variant + '/' + c.owner + '.java', r.task + '/sources/cfr-' + variant + '/' + c.owner + '.java');
    }
    const extraction = r.run('extract-original-' + c.id, 'jar', ['xf', r.abs(r.jar), ...closure], [r.jar], {cwd: r.abs(r.task + '/original-classes')});
    r.check(extraction.exit_code === 0, 'Original extraction failed');
    const inspection = r.run('javap-' + c.id, r.abs(r.j21 + '/bin/javap.exe'), ['-J-Xmx512m', '-classpath', r.abs(r.jar), '-v', '-p', '-c', '-s', r.ownerBinary(c)], [r.jar, r.j21 + '/bin/javap.exe', r.j21 + '/release', r.j21 + '/lib/modules']);
    r.check(inspection.exit_code === 0, 'Original javap failed');
    r.mkdir(r.build + '/empty-sourcepath-' + c.id);
    return {...c, closure, original_classes: closure.map(e => ({entry: e, ...r.pin(r.task + '/original-classes/' + e)})),
      cfr_sources: ['cfr-readable', 'cfr-raw'].map(v => ({variant: v, ...r.pin(r.sourcePath(c, v))})),
      head020_overlap: admittedHits, reservation_overlap: reservedHits,
      prior_recovery_output_hits: [], history_scan: r.pin(r.task + '/evidence/replacement-history-scan.json')};
  });
  r.mkdir(dependencyDir);
  const dependencyRows = [];
  for (const d of dependencies) {
    const listing = r.run('dependency-list-' + d.id, 'jar', ['tf', r.abs(d.jar)], [d.jar]);
    r.check(listing.exit_code === 0, 'Dependency listing failed');
    const entries = r.read(listing.stdout.path).split(/\r?\n/).filter(Boolean);
    r.check(new Set(entries).size === entries.length, 'Duplicate dependency archive entry');
    const targetHits = [...additional, r.candidates.find(c => c.id === 'float-array-buffer')].flatMap(c => c.expectedClosure).filter(e => entries.includes(e));
    r.check(targetHits.length === 0, 'Target implementation in dependency');
    r.check(d.entries.every(e => entries.includes(e)), 'Missing genuine dependency declaration');
    const extract = r.run('extract-dependency-' + d.id, 'jar', ['xf', r.abs(d.jar), ...d.entries], [d.jar], {cwd: r.abs(dependencyDir)});
    r.check(extract.exit_code === 0, 'Dependency extraction failed');
    dependencyRows.push({id: d.id, archive: r.pin(d.jar), listed_entries: entries.length, duplicate_entries: 0, target_owner_entries: targetHits,
      selected_entries: d.entries.map(e => ({entry: e, ...r.pin(dependencyDir + '/' + e)})), purpose: 'Genuine compile-time declaration bytes; no target implementation or stub'});
  }
  r.write(r.task + '/evidence/additional-selection.json', {schema: 'task03-additional-selection-v1', candidates: rows,
    admission_head: r.pin(r.task + '/admission/admitted-identities-head020.json'), admission_count: admitted.size,
    reservation_inputs: [r.reservationAudit, ...r.reservationSources].map(r.pin), reserved_entry_count: reserved.size,
    history_classification: 'Only source screening, source-hash projections, original inventories and dependency-supplier references found. No selected recovery or trial output for these two owners was observed.',
    dependencies: dependencyRows, dependency_directory: dependencyDir, dependency_sourcepath: 'empty', original_jar_on_compiler_classpath: false});
  console.log(JSON.stringify({phase: 'additional-prepare', candidates: rows.map(c => c.id), dependency_classes: dependencyRows.flatMap(d => d.selected_entries).length}, null, 2));
}

function measure() {
  r.loadCalls();
  const selected = JSON.parse(r.read(r.task + '/evidence/additional-selection.json'));
  const work = [];
  for (const c of additional) {
    const x = {c, closure: c.expectedClosure};
    const vf = r.stageVineflower(x);
    const variants = [];
    const verification = [];
    for (const name of ['cfr-readable', 'cfr-raw', 'vineflower']) {
      const source = name === 'vineflower' ? vf.source : r.sourcePath(c, name);
      const options = c.id === 'filename-extension-filter' ? {classpath: [dependencyDir], inputs: selected.dependencies.flatMap(d => d.selected_entries.map(e => e.path))} : {};
      const item = r.compileVariant(x, name, source, options);
      variants.push(item);
      if (item.receipt.exit_code === 0 && item.emitted.length) for (const [label, verifier] of [['current', r.currentVerifier], ['historical', r.historicalVerifier]]) verification.push(r.verifyVariant(item, label, verifier));
    }
    work.push({id: c.id, closure: c.expectedClosure, variants, verification});
  }
  r.write(r.task + '/evidence/additional-verification-summary.json', {candidates: work});
  console.log(JSON.stringify({phase: 'additional-measure', candidates: work.map(x => ({id: x.id, compilation: x.variants.map(v => ({variant: v.variant, exit: v.receipt.exit_code, emitted: v.emitted.length})), verification: x.verification.map(v => ({variant: v.variant, verifier: v.verifier, exit: v.receipt.exit_code, ...v.summary}))}))}, null, 2));
}

module.exports = {additional, dependencies, dependencyDir};
if (require.main === module) {
  const phase = process.argv[2];
  try {
    r.check(['prepare', 'measure'].includes(phase), 'Expected prepare or measure');
    if (phase === 'prepare') prepare();
    if (phase === 'measure') measure();
  } catch (error) {
    console.error(error.stack || String(error));
    process.exitCode = 1;
  }
}
