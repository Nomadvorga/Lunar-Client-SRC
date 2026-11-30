// Terminal writer: inventory.json is the final filesystem mutation.
// Invoke directly, never through invoke.cjs (whose receipt would follow seal).
const p = require('./proof.cjs');
const { inspect } = require('./class-inspect.cjs');
if (p.fs.existsSync(p.scope + '/inventory.json')) throw Error('already sealed; no writes or trial replay allowed');
const started = p.now();
const accepted = p.json(p.scope + '/accepted-entries.json');
const stage = p.json(p.scope + '/evidence/stage.json');
const carry = p.json(p.scope + '/evidence/carry.json');
const preservation = p.json(p.scope + '/evidence/preservation-readback.json');
const outcome = p.json(p.scope + '/evidence/outcome.json');
const strict = p.json(p.scope + '/evidence/stages/adapted-strict.json');
if (strict.selected !== 1 || strict.matched !== 1 || strict.mismatched || strict.unresolved || strict.errors.length || accepted.counts.new_ordinary !== 0 || accepted.counts.new_adapted !== 1 || outcome.counts.new_complete_source_units !== 1) throw Error('final acceptance mismatch');
const note = 'fabric-mod/docs/deobfuscation/roundtrip/apollo-common-v8.md';
const result = p.fs.readFileSync(p.scope + '/RESULT.md');
if (!result.equals(p.fs.readFileSync(note))) throw Error('matching document differs');
const allArchives = p.walk(p.scope).filter(f => f.endsWith('.zip'));
if (allArchives.length !== 7) throw Error('archive accounting changed');
const archiveChecks = allArchives.map(file => {
  const z = p.zipRead(file);
  return { path: file, sha256: z.sha256, entries: [...z.entries].map(([entry, info]) => ({ entry, sha256: p.sha(info.bytes()), size: info.size })) };
});
const gzip = p.read(carry.full_report.path), full = p.zlib.gunzipSync(gzip);
if (p.sha(gzip) !== carry.full_report.compressed_sha256 || p.sha(full) !== carry.full_report.expanded_sha256 || full.length !== carry.full_report.expanded_size) throw Error('full historical report not exact');
const input = p.zipRead(stage.sourceDerived.path).entries.get(carry.selected).bytes();
const adapted = p.zipRead(stage.adaptedArchive.path).entries.get(carry.selected).bytes();
if (p.sha(input) !== carry.source_derived_class_sha256 || p.sha(adapted) !== accepted.entries[0].final_sha256) throw Error('terminal class chain drift');
if (!inspect(input).nonframe_projection.equals(inspect(adapted).nonframe_projection)) throw Error('terminal candidate preservation drift');
for (const row of preservation.scratch_preservation) {
  const bytes = p.fs.readFileSync(row.ephemeral_path);
  if (p.sha(bytes) !== row.sha256 || bytes.length !== row.size) throw Error('scratch changed after full archive check ' + row.ephemeral_path);
}
const commandPaths = p.walk(p.scope + '/evidence/commands').filter(f => f.endsWith('.json'));
const commands = commandPaths.map(file => p.json(file));
if (commands.filter(x => !x.label.startsWith('helper-')).length !== 12) throw Error('terminal tool process count');
const helperSources = p.walk(p.scope + '/tools').map(file => {
  const b = p.fs.readFileSync(file);
  const record = { path: file, sha256: p.sha(b), size: b.length, observed_utc: p.now(), role: 'owned-helper-terminal-source-observation', timing: 'after-source-load-and-earlier-helper-use-only', before_initial_execution_guaranteed: false };
  const snapshot = p.scope + '/evidence/helper-snapshots/' + record.sha256 + '-' + p.path.basename(file);
  if (!p.fs.existsSync(snapshot)) p.write(snapshot, b);
  return { ...record, terminal_snapshot: snapshot };
});
p.write(p.scope + '/evidence/helper-source-provenance.json', {
  helpers: helperSources,
  invocation_snapshots: 'invoke.cjs copies each selected child script before spawning it. Failed and corrected continuation versions are both preserved under content hashes.',
  timing_limit: 'proof.cjs, invoke.cjs, class-inspect.cjs and the terminal sealer were loaded before their own terminal observations. These after-only helper-source observations are not retroactive before-execution pins. Exact recovered source/compiler/stage hashes and all external sealed-input pins are separately preserved.',
  inline_failure_source: p.scope + '/evidence/orientation-failure.json',
});
p.write(p.scope + '/evidence/terminal-command-inventory.json', {
  observed_utc: p.now(), completed_commands: commands,
  current_terminal_invocation: { executable: process.execPath, argv: process.argv.slice(1), cwd: p.root, started_utc: started, source_sha256: p.sha(p.fs.readFileSync(__filename)), completion_exit: null, completion_exit_note: 'The external caller observes the actual numeric exit after this script returns. No future completion is preclaimed in this receipt.' },
  new_target_javac: 0, new_target_compiler_hypotheses: 0, optional_final_registered_subset: 0,
  new_JVM_JDK_tool_processes: 12, new_frame_adaptations: 1, new_strict_comparisons: 2,
  background_processes_created_by_this_scope: 0, all_child_processes_synchronous: true,
});
const registry = [];
for (const file of [p.scope + '/evidence/initial-protected-pins.json', p.scope + '/evidence/prior-protected-pins.json']) {
  const body = JSON.parse(p.fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
  registry.push(...body.observations.map(o => ({ ...o, receipt: file })));
}
for (const file of p.walk(p.scope + '/evidence/pins')) registry.push({ ...JSON.parse(p.fs.readFileSync(file, 'utf8')), receipt: file });
const groups = new Map();
for (const o of registry) {
  const resolved = p.path.resolve(o.resolved_path);
  const key = resolved.toLowerCase();
  if (!groups.has(key)) groups.set(key, { resolved_path: resolved, observations: [] });
  const g = groups.get(key);
  if (g.observations.some(old => old.sha256 !== o.sha256 || old.size !== o.size)) throw Error('conflicting protected path alias or SHA expectations ' + resolved);
  g.observations.push(o);
}
const paired = [];
for (const g of groups.values()) {
  g.observations.sort((a, b) => a.observation_started_utc.localeCompare(b.observation_started_utc));
  const first = g.observations[0], when = p.now(), b = p.fs.readFileSync(g.resolved_path), after = p.sha(b);
  if (after !== first.sha256 || b.length !== first.size) throw Error('protected drift at seal ' + g.resolved_path);
  const paths = [...new Set(g.observations.map(o => o.path))].sort();
  const currentEnvironment = g.observations.some(o => /installed|environment|executable/.test(o.role)) || !g.resolved_path.toLowerCase().startsWith(p.root.toLowerCase() + p.path.sep);
  const ownedGenerated = g.resolved_path.toLowerCase().startsWith(p.out.toLowerCase() + p.path.sep) || g.resolved_path.toLowerCase().includes('fabric-mod\\build\\apollo-common-v8-');
  const late = /after-mandatory|after-initial|late|after-read/.test(first.timing);
  paired.push({ path: paths[0], observed_path_aliases: paths, resolved_path: g.resolved_path, unique_resolved_windows_path_key: g.resolved_path.toLowerCase(), roles: [...new Set(g.observations.map(o => o.role))].sort(),
    timing_category: currentEnvironment ? 'current-only-environment-no-retrospective-historical-proof' : late ? 'late-initial-read-pair-not-before-initial-read' : ownedGenerated ? 'generated-artifact-preservation-pair-not-before-creation' : 'protected-input-genuine-before-consumption-pair',
    before_sha256: first.sha256, before_size: first.size, before_observation_started_utc: first.observation_started_utc, before_observation_finished_utc: first.observation_finished_utc,
    earliest_observation_role: first.role, earliest_observation_timing: first.timing,
    after_sha256: after, after_size: b.length, after_observation_started_utc: when, after_observation_finished_utc: p.now(), unchanged: true,
    initial_read_preceded_first_direct_pin: late, retrospective_historical_execution_guarantee: false, observations: g.observations,
  });
}
paired.sort((a, b) => a.resolved_path.toLowerCase().localeCompare(b.resolved_path.toLowerCase()));
const origin = paired.find(x => x.observed_path_aliases.includes('lunar-original.jar'));
const oracle = paired.find(x => x.observed_path_aliases.includes('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'));
if (origin.after_sha256 !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' || oracle.after_sha256 !== 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') throw Error('core protected SHA mismatch');
p.write(p.scope + '/protected-hashes.json', {
  schema: 'apollo-common-v8-protected-hashes', sealed_utc: p.now(), original_sha256: origin.after_sha256, oracle_sha256: oracle.after_sha256,
  observation_count: registry.length, unique_resolved_windows_paths: paired.length, conflicting_aliases: [], all_recorded_pairs_unchanged: true,
  pairs: paired,
  after_only_observations: [...helperSources, { path: p.scope + '/RESULT.md', sha256: p.sha(result), role: 'new-result-after-editorial-readback', observed_utc: p.now(), before_initial_read_guaranteed: false }, { path: note, sha256: p.sha(result), role: 'matching-new-document-current-state', observed_utc: p.now(), before_initial_read_guaranteed: false }],
  timing_limitations: [
    'The mandatory initial coordination README read precedes its first direct hash and is explicitly marked late. Other external source/oracle/index/sealed input content consumed for proof was pinned before consumption.',
    'Current executable/JDK/runtime hashes remain current-only. They cannot reconstruct historical before-execution coverage; the historical compiler executable independently agrees with its saved report.',
    'Generated byte-stage hashes precede new use or describe terminal preservation; they do not claim to precede creation.',
    'Owned helper source after-only observations and transcript-derived early read-only failures remain separately qualified. The unused initial Python alias probe has no captured numeric child exit.',
  ],
});
p.write(p.scope + '/evidence/terminal-readback.json', {
  checked_utc: p.now(), source_sha256: accepted.entries[0].source_sha256, final_class_sha256: p.sha(adapted), strict_selected: strict.selected, strict_matched: strict.matched,
  original_sha256: origin.after_sha256, oracle_sha256: oracle.after_sha256, protected_unique_paths: paired.length, protected_all_unchanged: true,
  archives: archiveChecks, complete_historical_report_expanded_sha256: p.sha(full), scratch_files_exactly_preserved: preservation.scratch_preservation.length,
  matching_result_and_document: true, inventories_written_after_all_other_mutations: true, background_mutations_remaining: false,
  seal_source_sha256: p.sha(p.fs.readFileSync(__filename)), no_inventory_self_hash_in_durable_content: true,
});
const inventoryPath = p.scope + '/inventory.json';
const files = [...p.walk(p.scope).filter(f => f !== inventoryPath), note].sort();
const aliases = new Map();
const artifacts = files.map(file => {
  if (file.includes('\\') || p.path.isAbsolute(file) || file.split('/').includes('..')) throw Error('non-repository inventory path ' + file);
  const resolved = p.fs.realpathSync(file).toLowerCase();
  if (aliases.has(resolved)) throw Error('duplicate inventory alias ' + file);
  const b = p.fs.readFileSync(file); aliases.set(resolved, file);
  return { path: file, size: b.length, sha256: p.sha(b) };
});
const inventory = {
  schema: 'apollo-common-v8-terminal-inventory', scope: p.scope, sealed_utc: p.now(), excludes_only: [inventoryPath], includes_external: [note],
  durable_artifact_count: artifacts.length, files: artifacts,
  ephemeral_build_roots: [stage.build], ephemeral_classification: 'All 19 ignored scratch files are exactly preserved by durable ZIP entries or exact copied spec/report; preservation-readback.json records every binding. Scratch is not a second durable evidence set.',
  source_class_unit_gains: accepted.counts, original_sha256: origin.after_sha256, oracle_sha256: oracle.after_sha256,
  background_mutations_remaining: false, no_writes_after_terminal_inventory: true,
};
p.write(inventoryPath, inventory); // FINAL FILESYSTEM MUTATION: no wrapper write follows.
const finalInventoryBytes = p.fs.readFileSync(inventoryPath);
const checked = JSON.parse(finalInventoryBytes);
const actualFiles = [...p.walk(p.scope).filter(f => f !== inventoryPath), note].sort();
if (JSON.stringify(actualFiles) !== JSON.stringify(checked.files.map(x => x.path))) throw Error('terminal inventory coverage mismatch');
for (const item of checked.files) {
  const b = p.fs.readFileSync(item.path);
  if (p.sha(b) !== item.sha256 || b.length !== item.size) throw Error('terminal inventory readback mismatch ' + item.path);
}
console.log(JSON.stringify({ status: 'SEALED_COMPLETE', inventory: inventoryPath, inventory_sha256: p.sha(finalInventoryBytes), durable_artifact_count: artifacts.length, protected_unique_paths: paired.length, counts: accepted.counts, final_class_sha256: p.sha(adapted), background_mutations_remaining: false, writes_after_inventory: 0 }));
