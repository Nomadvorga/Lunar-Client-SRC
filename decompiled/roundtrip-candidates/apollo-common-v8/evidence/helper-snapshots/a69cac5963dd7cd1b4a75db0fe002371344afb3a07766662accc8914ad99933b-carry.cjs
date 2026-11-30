const p = require('./proof.cjs');
const { inspect } = require('./class-inspect.cjs');
const old = 'decompiled/roundtrip-candidates/apollo-public-v3/evidence/trials/raw-values/';
const carry = p.scope + '/evidence/carry/';
const trial = p.json(old + 'trial.json'), report = p.json(old + 'report.json');
const selected = 'com/lunarclient/apollo/util/Ranges.class';
const unit = selected.replace(/\.class$/, '.java');
if (report.compile_exit !== 0 || report.selected !== 35 || report.status !== 'VERIFICATION_FAILED') throw Error('historical full scope qualification changed');
const fullBytes = p.read(trial.comparisonPath, 'historical-full-report-authenticated-by-saved-trial');
if (p.sha(fullBytes) !== trial.comparisonSha256) throw Error('full strict report disagrees with sealed trial');
const full = JSON.parse(fullBytes);
if (full.results.length !== report.generated_class_entries.length || full.selected !== 35) throw Error('historical selected set mismatch');
const fullPath = carry + 'historical-full-strict.json.gz';
const gzip = p.zlib.gzipSync(fullBytes, { level: 9 });
p.write(fullPath, gzip);
if (!p.zlib.gunzipSync(p.fs.readFileSync(fullPath)).equals(fullBytes)) throw Error('full report compression mismatch');
for (const input of report.inputs) {
  const r = p.pin(input.path, 'historical-compiler-input-current-pin-not-retrospective');
  if (r.sha256 !== input.sha256) throw Error('historical compiler input drift ' + input.path);
}
const compiler = p.pin(report.compiler_command[0], 'historical-compiler-executable-current-comparison');
if (compiler.sha256 !== report.compiler_launcher_sha256) throw Error('historical compiler executable mismatch');
const oldClasses = 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/raw-values/classes';
const allClassFiles = p.walk(oldClasses).filter(x => x.endsWith('.class'));
const emitted = allClassFiles.map(x => x.slice(oldClasses.length + 1)).sort();
if (JSON.stringify(emitted) !== JSON.stringify([...report.generated_class_entries].sort())) throw Error('old emitted output set mismatch');
const classEntries = allClassFiles.map(file => {
  const entry = file.slice(oldClasses.length + 1), bytes = p.read(file, 'historical-compiler-output-before-new-use'), result = full.results.find(x => x.entry === entry);
  if (!result || p.sha(bytes) !== result.recompiled_sha256 || inspect(bytes).owner + '.class' !== entry) throw Error('old class/report binding failed ' + entry);
  return [entry, bytes];
});
const classArchive = p.zipWrite(carry + 'entire-historical-compiler-output.zip', classEntries);
const sources = trial.sourceStates.map(s => {
  const b = p.read(s.snapshot, 'historical-complete-source-snapshot');
  if (p.sha(b) !== s.sha256) throw Error('old source hash mismatch ' + s.source);
  return [s.source, b];
});
const sourceArchive = p.zipWrite(carry + 'entire-historical-source-snapshots.zip', sources);
for (const file of p.walk(old).filter(f => !f.includes('/sources/'))) {
  const bytes = p.read(file, 'sealed-historical-trial-artifact');
  p.write(carry + 'runner/' + p.path.basename(file), bytes);
}
const source = sources.find(([name]) => name === unit)?.[1];
if (!source) throw Error('selected source missing');
const rawPath = 'decompiled/render-complete/raw/' + unit, raw = p.read(rawPath, 'selected-raw-source');
if (!source.equals(raw)) throw Error('selected saved compiler input differs from raw');
p.write(p.scope + '/sources/' + unit, source);
p.write(carry + 'raw/' + unit, raw);
p.write(carry + 'compiler-input/' + unit, source);
const original = p.zipRead('lunar-original.jar');
if (original.sha256 !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('original SHA drift');
const index = p.json('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const baseline = new Map(index.classes.map(x => [x.entry, x.pipeline]));
if (baseline.size !== 449 || [...baseline.values()].filter(x => x === 'ordinary').length !== 251 || [...baseline.values()].filter(x => x === 'adapted').length !== 198) throw Error('frozen baseline discrepancy');
const historical = [...original.entries.keys()].filter(x => /^com\/lunarclient\/apollo\/mods\/impl\/[^/$]+\.class$/.test(x));
if (historical.length !== 92) throw Error('historical holder count');
if (baseline.has(selected) || historical.includes(selected)) throw Error('selected owner is not new');
const originalClosure = [...original.entries.keys()].filter(x => x === selected || x.startsWith(selected.slice(0, -6) + '$') && x.endsWith('.class')).sort();
if (JSON.stringify(originalClosure) !== JSON.stringify([selected])) throw Error('selected ownership is incomplete');
const originalBytes = original.entries.get(selected).bytes(), selectedBytes = classEntries.find(([n]) => n === selected)[1];
if (p.sha(originalBytes) !== full.results.find(x => x.entry === selected).original_sha256) throw Error('selected original hash mismatch');
const originalArchive = p.zipWrite(carry + 'selected-original-for-inspection-only.zip', [[selected, originalBytes]]);
const selectedArchive = p.zipWrite(carry + 'selected-source-derived-output.zip', [[selected, selectedBytes]]);
const rawRoot = 'decompiled/render-complete/raw/com/lunarclient/apollo/';
const screened = [];
for (const dir of ['common', 'util', 'option', 'client', 'version']) {
  for (const file of p.walk(rawRoot + dir).filter(f => f.endsWith('.java'))) {
    const bytes = p.read(file, 'screened-neighbor-raw-source'), owner = file.slice('decompiled/render-complete/raw/'.length, -5);
    const closure = [...original.entries.keys()].filter(e => e === owner + '.class' || e.startsWith(owner + '$') && e.endsWith('.class')).sort().map(entry => {
      const b = original.entries.get(entry).bytes(), details = inspect(b);
      if (details.owner + '.class' !== entry) throw Error('archive owner mismatch ' + entry);
      return { entry, sha256: p.sha(b), baseline: baseline.get(entry) || null, historical: historical.includes(entry), unsupported_metadata_observed: details.attributes.filter(x => x.name === 'Record' || x.name.includes('TypeAnnotations')) };
    });
    const sourceUnit = owner + '.java', novel = closure.filter(x => !x.baseline && !x.historical).map(x => x.entry);
    const decision = sourceUnit === unit ? 'SELECTED_NEW_ENTIRE_CANDIDATE_ONLY_ADAPTATION_OF_AUTHENTIC_COMPILER_CARRY'
      : sourceUnit.includes('/common/v1/') ? 'EXCLUDED_PROTOBUF_NO_NEW_SUPPLIER_OR_SOURCE_REPRESENTATION'
      : !novel.length ? 'EXCLUDED_FROZEN_BASELINE'
      : /org\.spongepowered\.configurate/.test(bytes.toString()) ? 'CARRIED_CONFIGURATE_FAILURE_NO_NEW_SUPPLIER_NO_REPLAY'
      : /\/(ApolloVersionManager|OptionsImpl|StatusOptionsImpl)\.java$/.test(sourceUnit) ? 'EXCLUDED_NEIGHBOR_RUNTIME_ASSIGNMENT'
      : closure.some(x => x.unsupported_metadata_observed.length) ? 'UNSUPPORTED_METADATA_BOUNDARY_NO_TARGET_TRIAL'
      : sourceUnit.endsWith('/MinecraftVersion.java') ? 'CARRIED_PRIOR_ENUM_FAILURE_NO_NEW_SOURCE_HYPOTHESIS'
      : 'UNSELECTED_NEIGHBOR_NO_NEW_HYPOTHESIS';
    screened.push({ source: file, sha256: p.sha(bytes), unit: sourceUnit, original_closure: closure, novel_entries: novel, decision });
  }
}
p.write(p.scope + '/evidence/screening.json', { baseline: { ordinary: 251, adapted: 198, union: 449 }, excluded_historical_holders: historical, scope: ['common', 'util', 'option', 'client', 'version'], units: screened, unsupported_metadata_status_note: 'Inspection observations only; no new strict comparison was run for excluded owners. Known unsupported attributes remain an unresolved boundary.' });
p.write(p.scope + '/evidence/carry.json', {
  schema: 'apollo-common-v8-authentic-compiler-carry', selected, unit, source_sha256: p.sha(source), source_path: p.scope + '/sources/' + unit,
  original_closure: originalClosure, emitted_selected_closure: [selected], original_class_sha256: p.sha(originalBytes), source_derived_class_sha256: p.sha(selectedBytes),
  historical_trial: old + 'trial.json', historical_compile_exit: report.compile_exit, historical_runner_exit: trial.runnerExit, historical_strict_exit: report.verification_exit,
  historical_full_scope: { selected: full.selected, matched: full.matched, mismatched: full.mismatched, unresolved: full.unresolved, errors: full.errors, selected_scope_matches: full.selected_scope_matches },
  classArchive, sourceArchive, originalArchive, selectedArchive,
  full_report: { path: fullPath, compressed_sha256: p.sha(gzip), expanded_sha256: p.sha(fullBytes), expanded_size: fullBytes.length, complete_readback_checked: true, no_projection: true },
  old_selected_result: full.results.find(x => x.entry === selected),
  current_target_compiler_hypotheses: 0, current_target_compiler_invocations: 0, optional_registered_subset_invocations: 0,
  proposal: 'New application of unchanged generic PruneDeadFrameLocals compact encoding to the complete previously unadapted Ranges utility. This is a new adaptation measurement, not a re-execution of the old compiler or strict comparison. No source change is proposed. No constant-pool insertion or original code/frame input is permitted.',
  old_full_failure_remains_failed: true, accepted_before_new_measurement: false,
});
console.log(JSON.stringify({ preserved_classes: classEntries.length, preserved_sources: sources.length, screened_units: screened.length, selected, compiler_hypotheses_used: 0, selected_new_adaptation: true }));
