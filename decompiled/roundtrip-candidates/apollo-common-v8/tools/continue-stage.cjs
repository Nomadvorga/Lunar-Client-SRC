// Resume after a retained destination-validation failure. Never reruns completed
// version, disassembly, tool compilation, compiler, or strict measurements.
const p = require('./proof.cjs');
const carry = p.json(p.scope + '/evidence/carry.json');
const build = 'fabric-mod/build/apollo-common-v8-ranges-proof';
const abs = f => p.path.resolve(p.root, f);
const java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe';
const pruner = 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';
const asm = ['asm-9.8.jar', 'asm-tree-9.8.jar', 'asm-analysis-9.8.jar'].map(f => 'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/' + f);
const commands = ['java21-version', 'javac21-version', 'javap8-version', 'ranges-original-javap', 'ranges-compiler-carry-javap', 'strict-tool-compile', 'ranges-candidate-snapshot'].map(label => p.json(p.scope + '/evidence/commands/' + label + '.json'));
if (commands.at(-1).exit !== 2 || commands.find(x => x.label === 'strict-tool-compile').exit !== 0) throw Error('unexpected prior setup state');
if (p.fs.existsSync(build + '/input.tsv') || p.fs.existsSync(build + '/adapted') || p.fs.existsSync(build + '/prune-report.json')) throw Error('continuation destination is not new');
const selectedBytes = p.zipRead(carry.selectedArchive.path).entries.get(carry.selected).bytes();
if (!p.read(build + '/source-derived/' + carry.selected, 'saved-candidate-before-continuation').equals(selectedBytes)) throw Error('candidate drift before continuation');
const commonArgs = ['-Xmx768m', '--class-path', asm.map(abs).join(p.path.delimiter), abs(pruner)];
const snapshot = build + '/input.tsv';
const snapshotCommand = p.run('ranges-candidate-snapshot-build', java, [...commonArgs, '--snapshot', '--input', abs(build + '/source-derived'), '--report', abs(snapshot)], 'new-build-destination-recovery-after-setup-rejection');
commands.push(snapshotCommand);
if (snapshotCommand.exit !== 0) throw Error('corrected candidate SHA snapshot failed; no adaptation attempted');
p.pin(snapshot, 'adaptation-input-spec-before-use');
p.write(p.scope + '/evidence/stages/input.tsv', p.read(snapshot));
const reportPath = build + '/prune-report.json';
const adapt = p.run('ranges-candidate-prune', java, [...commonArgs, '--input', abs(build + '/source-derived'), '--expect-input', abs(snapshot), '--source', abs(pruner), '--encoding', 'compact', '--output', abs(build + '/adapted'), '--report', abs(reportPath)], 'one-new-entire-utility-candidate-only-frame-adaptation');
commands.push(adapt);
const adaptedEntries = p.fs.existsSync(build + '/adapted') ? p.walk(build + '/adapted').map(file => [file.slice((build + '/adapted/').length), p.read(file, 'candidate-adapted-class')]) : [];
const adaptedArchive = p.zipWrite(p.scope + '/evidence/stages/adapted-entire-closure.zip', adaptedEntries);
const prune = p.fs.existsSync(reportPath) ? p.json(reportPath, 'new-complete-transformation-report') : null;
if (prune) p.write(p.scope + '/evidence/stages/prune-report.json', p.read(reportPath));
const rejectedArchives = [];
for (const dir of p.fs.readdirSync(build, { withFileTypes: true }).filter(x => x.isDirectory() && x.name.startsWith('prune-private-'))) {
  const location = build + '/' + dir.name;
  rejectedArchives.push(p.zipWrite(p.scope + '/evidence/stages/rejected-' + dir.name + '.zip', p.walk(location).map(f => [f.slice(location.length + 1), p.read(f, 'failed-transform-private-output')])));
}
let strict = null, preservation = null;
const name = carry.selected.slice(0, -6).replaceAll('/', '.');
if (adapt.exit === 0 && adaptedEntries.length) {
  strict = p.run('ranges-adapted-strict', java, ['-Xmx768m', '-cp', abs(build + '/verifier-classes'), 'RecoveredClassVerifier', '--original', abs('lunar-original.jar'), '--recompiled', abs(build + '/adapted'), '--output', abs(p.scope + '/evidence/stages/adapted-strict.json')], 'new-unchanged-oracle-original-versus-new-adapted-output');
  commands.push(strict);
  preservation = p.run('ranges-adaptation-preservation-strict', java, ['-Xmx768m', '-cp', abs(build + '/verifier-classes'), 'RecoveredClassVerifier', '--original', abs(build + '/source-derived'), '--recompiled', abs(build + '/adapted'), '--output', abs(p.scope + '/evidence/stages/preservation-strict.json')], 'new-unchanged-oracle-candidate-before-versus-candidate-after');
  commands.push(preservation);
  commands.push(p.run('ranges-adapted-javap', javap, ['-classpath', abs(build + '/adapted'), '-p', '-c', '-s', '-verbose', name], 'new-adapted-byte-inspection-only'));
}
const sourceDerived = p.zipWrite(p.scope + '/evidence/stages/unchanged-adaptation-input.zip', p.walk(build + '/source-derived').map(f => [f.slice((build + '/source-derived/').length), p.read(f, 'candidate-input-after-adaptation')]));
const verifierPath = p.scope + '/evidence/stages/strict-verifier-tool-classes.zip';
const verifierZip = p.zipRead(verifierPath);
const verifierArchive = { path: verifierPath, sha256: verifierZip.sha256, entries: [...verifierZip.entries].map(([entry, info]) => ({ entry, sha256: p.sha(info.bytes()), size: info.size })), checked_readback: true };
p.write(p.scope + '/evidence/stage.json', {
  schema: 'apollo-common-v8-new-adaptation-measurement', build, commands, verifierArchive, sourceDerived, adaptedArchive, rejectedArchives,
  snapshot: p.scope + '/evidence/stages/input.tsv', adaptation_report: p.scope + '/evidence/stages/prune-report.json', adaptation_exit: adapt.exit, strict_exit: strict?.exit ?? null, preservation_exit: preservation?.exit ?? null,
  target_compiler_hypotheses: 0, target_compiler_invocations: 0, optional_final_subset_compilations: 0,
  new_tool_compilations: [{ kind: 'unchanged-oracle-explicit-javac', exit: commands.find(x => x.label === 'strict-tool-compile').exit, emitted_classes: verifierArchive.entries.length }, { kind: 'unchanged-pruner-source-launcher-in-memory', invocations: 3, durable_tool_class_emission: 0, includes_rejected_snapshot_destination: true }],
  invoked_adaptations: ['candidate-only-dead-frame-local-pruning-uniform-compact'],
  uninvoked_stages: ['namespace-bridge', 'name-restoration', 'metadata-restoration', 'frame-recomputation', 'constant-pool-insertion'],
  original_code_or_frames_supplied_to_adaptation: false, no_ordinary_or_registered_report_created: true,
  classification_before_acceptance: 'PENDING_INDEPENDENT_READBACK_AND_COMPLETE_CLOSURE_GATE', pruner_status: prune?.status ?? null,
  retained_setup_failure: { command: p.scope + '/evidence/commands/ranges-candidate-snapshot.json', exit: 2, diagnostic: 'PruneDeadFrameLocals: Rejected: destination must be below fabric-mod/build', before_adaptation: true, completed_operations_replayed: false },
  retained_first_continuation_failure: { command: p.scope + '/evidence/commands/helper-continue-stage.json', exit: 1, reason: 'Read-only guard incorrectly expected snapshot exit 1; actual saved exit 2. No additional JVM process started. Exact failed helper source snapshot retained.' },
});
console.log(JSON.stringify({ adapted_exit: adapt.exit, strict_exit: strict?.exit, preservation_exit: preservation?.exit, classes: adaptedEntries.length, frames: prune?.classes?.map(x => x.changed_frames), pruned_slots: prune?.classes?.map(x => x.pruned_slots) }));
