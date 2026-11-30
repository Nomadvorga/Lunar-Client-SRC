const p = require('./proof.cjs');
const carry = p.json(p.scope + '/evidence/carry.json');
const build = 'fabric-mod/build/apollo-common-v8-ranges-proof';
if (p.fs.existsSync(build)) throw Error('new build scope already exists; no replay');
const abs = f => p.path.resolve(p.root, f);
const mkdir = f => p.fs.mkdirSync(abs(f), { recursive: true });
mkdir(build + '/source-derived');
mkdir(build + '/verifier-classes');
const java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const javac = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe';
const javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe';
const oracle = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const pruner = 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';
const asm = ['asm-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar'].map(f => 'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/' + f);
const commands = [];
for (const [label, exe] of [['java21-version', java], ['javac21-version', javac], ['javap8-version', javap]]) commands.push(p.run(label, exe, ['-version'], 'current-only-installed-tool-version'));
const archive = p.zipRead(carry.selectedArchive.path);
for (const [name, entry] of archive.entries) {
  const dest = build + '/source-derived/' + name;
  mkdir(p.path.dirname(dest));
  p.fs.writeFileSync(dest, entry.bytes(), { flag: 'wx' });
  p.pin(dest, 'source-derived-candidate-before-adaptation');
}
const name = carry.selected.slice(0, -6).replaceAll('/', '.');
commands.push(p.run('ranges-original-javap', javap, ['-classpath', abs('lunar-original.jar'), '-p', '-c', '-s', '-verbose', name], 'original-inspection-only-not-execution'));
commands.push(p.run('ranges-compiler-carry-javap', javap, ['-classpath', abs(build + '/source-derived'), '-p', '-c', '-s', '-verbose', name], 'candidate-inspection-only-not-execution'));
const compile = p.run('strict-tool-compile', javac, ['-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-d', abs(build + '/verifier-classes'), abs(oracle)], 'unchanged-oracle-tool-compilation-not-target');
commands.push(compile);
const toolEntries = p.walk(build + '/verifier-classes').map(file => [file.slice((build + '/verifier-classes/').length), p.read(file, 'new-tool-compiler-output')]);
const verifierArchive = p.zipWrite(p.scope + '/evidence/stages/strict-verifier-tool-classes.zip', toolEntries);
if (compile.exit !== 0) {
  p.write(p.scope + '/evidence/stage-setup-failure.json', { compile, verifierArchive, target_compiler_invocations: 0, target_classes_loaded: false });
  throw Error('unchanged oracle tool failed to compile; output retained');
}
const snapshot = p.scope + '/evidence/stages/input.tsv';
const commonArgs = ['-Xmx768m', '--class-path', asm.map(abs).join(p.path.delimiter), abs(pruner)];
const snapshotCommand = p.run('ranges-candidate-snapshot', java, [...commonArgs, '--snapshot', '--input', abs(build + '/source-derived'), '--report', abs(snapshot)], 'new-candidate-sha-spec-generation-unchanged-tool');
commands.push(snapshotCommand);
if (snapshotCommand.exit !== 0) throw Error('candidate SHA snapshot failed; no adaptation attempted');
p.pin(snapshot, 'adaptation-input-spec-before-use');
const reportPath = p.scope + '/evidence/stages/prune-report.json';
const adapt = p.run('ranges-candidate-prune', java, [...commonArgs, '--input', abs(build + '/source-derived'), '--expect-input', abs(snapshot), '--source', abs(pruner), '--encoding', 'compact', '--output', abs(build + '/adapted'), '--report', abs(reportPath)], 'one-new-entire-utility-candidate-only-frame-adaptation');
commands.push(adapt);
const adaptedEntries = p.fs.existsSync(build + '/adapted') ? p.walk(build + '/adapted').map(file => [file.slice((build + '/adapted/').length), p.read(file, 'candidate-adapted-class')]) : [];
const adaptedArchive = p.zipWrite(p.scope + '/evidence/stages/adapted-entire-closure.zip', adaptedEntries);
const prune = p.fs.existsSync(reportPath) ? p.json(reportPath) : null;
const rejectedArchives = [];
for (const dir of p.fs.readdirSync(build, { withFileTypes: true }).filter(x => x.isDirectory() && x.name.startsWith('prune-private-'))) {
  const location = build + '/' + dir.name;
  const entries = p.walk(location).map(f => [f.slice(location.length + 1), p.read(f, 'failed-transform-private-output')]);
  rejectedArchives.push(p.zipWrite(p.scope + '/evidence/stages/rejected-' + dir.name + '.zip', entries));
}
let strict = null, preservation = null;
if (adapt.exit === 0 && adaptedEntries.length) {
  strict = p.run('ranges-adapted-strict', java, ['-Xmx768m', '-cp', abs(build + '/verifier-classes'), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'), '--recompiled', abs(build + '/adapted'), '--output', abs(p.scope + '/evidence/stages/adapted-strict.json')], 'new-unchanged-oracle-original-versus-new-adapted-output');
  commands.push(strict);
  preservation = p.run('ranges-adaptation-preservation-strict', java, ['-Xmx768m', '-cp', abs(build + '/verifier-classes'), 'RecoveredClassVerifier', '--original', abs(build + '/source-derived'), '--recompiled', abs(build + '/adapted'), '--output', abs(p.scope + '/evidence/stages/preservation-strict.json')], 'new-unchanged-oracle-candidate-before-versus-candidate-after');
  commands.push(preservation);
  commands.push(p.run('ranges-adapted-javap', javap, ['-classpath', abs(build + '/adapted'), '-p', '-c', '-s', '-verbose', name], 'new-adapted-byte-inspection-only'));
}
const sourceDerived = p.zipWrite(p.scope + '/evidence/stages/unchanged-adaptation-input.zip', p.walk(build + '/source-derived').map(f => [f.slice((build + '/source-derived/').length), p.read(f, 'candidate-input-after-adaptation')]));
p.write(p.scope + '/evidence/stage.json', {
  schema: 'apollo-common-v8-new-adaptation-measurement', build, commands, verifierArchive, sourceDerived, adaptedArchive, rejectedArchives,
  snapshot, adaptation_report: reportPath, adaptation_exit: adapt.exit, strict_exit: strict?.exit ?? null, preservation_exit: preservation?.exit ?? null,
  target_compiler_hypotheses: 0, target_compiler_invocations: 0, optional_final_subset_compilations: 0,
  new_tool_compilations: [{ kind: 'unchanged-oracle-explicit-javac', exit: compile.exit, emitted_classes: toolEntries.length }, { kind: 'unchanged-pruner-source-launcher-in-memory', invocations: 2, durable_tool_class_emission: 0 }],
  invoked_adaptations: ['candidate-only-dead-frame-local-pruning-uniform-compact'],
  uninvoked_stages: ['namespace-bridge', 'name-restoration', 'metadata-restoration', 'frame-recomputation', 'constant-pool-insertion'],
  original_code_or_frames_supplied_to_adaptation: false,
  no_ordinary_or_registered_report_created: true,
  classification_before_acceptance: 'PENDING_INDEPENDENT_READBACK_AND_COMPLETE_CLOSURE_GATE',
  pruner_status: prune?.status ?? null,
});
console.log(JSON.stringify({ adapted_exit: adapt.exit, strict_exit: strict?.exit, preservation_exit: preservation?.exit, classes: adaptedEntries.length, frames: prune?.classes?.map(x => x.changed_frames), pruned_slots: prune?.classes?.map(x => x.pruned_slots) }));
