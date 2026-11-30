const p = require('./proof.cjs');
const accepted = p.json(p.scope + '/accepted-entries.json');
const carry = p.json(p.scope + '/evidence/carry.json');
const stage = p.json(p.scope + '/evidence/stage.json');
const screening = p.json(p.scope + '/evidence/screening.json');
const readback = p.json(p.scope + '/evidence/preservation-readback.json');
const strict = p.json(p.scope + '/evidence/stages/adapted-strict.json');
const e = accepted.entries[0];
const qualification = {
  schema: 'apollo-common-v8-screening-label-qualification',
  original_screening_path: p.scope + '/evidence/screening.json',
  original_screening_sha256: p.pin(p.scope + '/evidence/screening.json').sha256,
  unit: 'com/lunarclient/apollo/client/version/MinecraftVersion.java',
  previous_label: 'CARRIED_PRIOR_ENUM_FAILURE_NO_NEW_SOURCE_HYPOTHESIS',
  effective_label: 'UNSELECTED_ENUM_NO_NEW_HYPOTHESIS_PRIOR_FAILURE_NOT_AUTHENTICATED_HERE',
  reason: 'The exploratory label overstated the available prior-failure linkage for this enum. Its raw source and current original closure were screened; no target compiler or oracle trial was made for it. No prior failed trial for this owner was authenticated in this scope. The original observation is retained; this correction supersedes its decision label.',
};
p.write(p.scope + '/evidence/screening-qualification.json', qualification);
const effectiveUnits = screening.units.map(x => x.unit === qualification.unit ? { ...x, decision: qualification.effective_label, superseded_decision: x.decision, qualification: p.scope + '/evidence/screening-qualification.json' } : x);
p.write(p.scope + '/source-dispositions.json', { schema: 'apollo-common-v8-final-source-dispositions', units: effectiveUnits, current_accepted_units: accepted.units, original_screening_preserved: true, corrections: [qualification], unselected_known_failures_replayed: false, cross_assignment_owners_selected: [], source_repairs: [], other_unaccepted_units_remain_unaccepted: true });
const commandPaths = p.walk(p.scope + '/evidence/commands').filter(x => x.endsWith('.json'));
const commands = commandPaths.map(f => p.json(f));
const jvm = commands.filter(x => !x.label.startsWith('helper-'));
if (jvm.length !== 12 || jvm.filter(x => x.exit !== 0).length !== 2) throw Error('new JVM invocation accounting');
const failures = [
  { kind: 'historical-full-strict-scope', new_measurement: false, path: carry.full_report.path, compiler_exit: 0, runner_exit: 1, strict_exit: 1, selected: 35, matched: 24, mismatched: 2, unresolved: 9, retained_entire_scope: true, remains_failed: true },
  { kind: 'inline-orientation-schema-helper', path: p.scope + '/evidence/orientation-failure.json', exit: 1, stderr: p.scope + '/evidence/orientation-failure.stderr.log', timing: 'before target selection or new JVM measurement', transcript_reconstruction: true, target_activity: false },
  { kind: 'new-snapshot-destination-validation', path: p.scope + '/evidence/commands/ranges-candidate-snapshot.json', exit: 2, target_compiler_started: false, adaptation_started: false },
  { kind: 'stage-wrapper-after-snapshot-failure', path: p.scope + '/evidence/commands/helper-stage.json', exit: 1, exact_source: 'evidence/helper-snapshots/ plus tools/stage.cjs', completed_operations_replayed: false },
  { kind: 'first-continuation-guard', path: p.scope + '/evidence/commands/helper-continue-stage.json', exit: 1, reason: 'Expected exit 1 instead of observed exit 2; no additional JVM invocation occurred.', completed_operations_replayed: false },
  { kind: 'new-preservation-strict-intentional-difference', path: p.scope + '/evidence/stages/preservation-strict.json', exit: 1, selected: 1, mismatched: 1, differences: 'exactly four StackMapTable facts', acceptance_failure: false },
  { kind: 'unused-python-environment-alias', path: p.scope + '/evidence/setup-probe.json', parent_shell_exit: 0, child_exit: null, limitation: 'The initial read-only shell probe did not capture its numeric child exit; it was never used as a compiler or proof supplier.' },
];
p.write(p.scope + '/evidence/failure-index.json', { failures, historical_compiler_or_oracle_replays: 0, no_failed_transformation_outputs_accepted: true, current_compiler_failures: 0 });
p.write(p.scope + '/evidence/invocation-inventory.json', {
  schema: 'apollo-common-v8-invocations', root: p.root,
  target_compiler_hypotheses: 0, maximum_target_compiler_hypotheses: 3, new_target_compiler_invocations: 0, optional_registered_subset_invocations: 0,
  historical_target_compiler: { classification: 'authentic-saved-successful-compile-full-strict-failure-not-reexecuted', report: p.scope + '/evidence/carry/runner/report.json', expanded_args: p.scope + '/evidence/carry/runner/compiler.args', exit: 0, all_emitted_classes_preserved: 35, source_snapshots_preserved: 20 },
  new_JVM_or_JDK_tool_processes: jvm.length, new_JVM_commands: jvm, helper_command_receipts_so_far: commands.filter(x => x.label.startsWith('helper-')),
  later_helper_invocations: [{ executable: process.execPath, argv: process.argv.slice(1), role: 'current-finalizer', completion_evidence: 'helper-finalize receipt written by caller after return' }, { command: 'node decompiled/roundtrip-candidates/apollo-common-v8/tools/seal.cjs', role: 'terminal-sealer', numeric_exit_evidence: 'external shell result; seal receipt does not preclaim a future process exit' }],
  early_orientation: { source: 'external tool transcript plus initial-protected-pins, prior-protected-pins, setup-probe and orientation-failure receipts', used_Git: false, compiler_or_target_execution: false, first_unused_python_alias_exit_not_captured: true, inline_failure_raw_stream_capture: false },
  all_child_processes_synchronous: true, spawned_background_processes: 0, target_classes_loaded_or_executed: false,
  source_launcher_compilations_in_memory: 3, explicit_unchanged_oracle_tool_compilations: 1, saved_explicit_tool_classes: stage.verifierArchive.entries.length,
});
const decisions = {};
for (const u of effectiveUnits) decisions[u.decision] = (decisions[u.decision] || 0) + 1;
p.write(p.scope + '/evidence/outcome.json', {
  schema: 'apollo-common-v8-terminal-outcome', date: '2026-11-30', agent: 'original-cycle-eight-agent2-of-exactly15', status: 'ONE_NEW_COMPLETE_ADAPTED_UTILITY',
  baseline: accepted.baseline, counts: accepted.counts, new_ordinary_entries: [], new_adapted_entries: [e.entry], source_units: accepted.units,
  strict: { report: e.strict_report, selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched, unresolved: strict.unresolved, errors: strict.errors, exit: 0, full_report_retained: true },
  new_target_compiler_hypotheses: 0, new_target_compiler_invocations: 0, optional_registered_subset_invocations: 0, new_adaptation_measurements: 1,
  screened_source_units: effectiveUnits.length, screening_decision_counts: decisions, durable_archives: readback.archiveReadbacks.length, preserved_scratch_files: readback.scratch_preservation.length,
  historical_full_failure: carry.historical_full_scope, failure_index: p.scope + '/evidence/failure-index.json', manual_adapted_only: true, optional_registered_manifest: null,
  limitations: ['Unchanged resolved-class-structure-v1 equality only.', 'No original source-text identity, raw original-byte equality, JVM verification, runtime/dependency closure or behavior claim.', 'The four unavailable historical configuration inverse-audit JSONL streams remain unavailable and unverified.', 'No new Configurate supplier or materially new protobuf source representation was discovered or asserted; their failures were not replayed.', 'One initial unused Python alias probe lacks a captured numeric child exit; parent shell exit 0 is known. Inline orientation failure streams are reconstructed from the external transcript. Compiler, adaptation and strict invocation streams and numeric exits are fully captured.', 'Current JDK/runtime/environment pins are current-only, never retrospective historical execution proof.', 'Mandatory coordination read preceded its direct pin and is explicitly marked after-initial-read.'],
  assurance: { no_Git: true, no_delegation: true, no_download: true, no_client_or_target_loading: true, no_shared_or_historical_edits: true, no_other_active_assignment_inspection: true, no_background_mutations: true, writes_confined_to_owned_new_tree_matching_doc_and_prefixed_build: true },
});
const result = `# Apollo common v8 — one new complete adapted utility

Local task date: November 30, 2026. Original cycle-eight agent 2 of exactly 15. Actual UTC timestamps in receipts are November 29; the current local timezone is recorded in evidence/current-environment.json. Frozen baseline HEAD: f6236bd3d781cfab851946397d3eccfc41320677.

**New ordinary identities: 0. New adapted identities: 1. New complete source units: 1, wholly adapted.** Mixed, wholly ordinary, partial and individual-only new units: all 0. The exact new entry is \`${e.entry}\`, owned entirely by \`${carry.unit}\`; the original and emitted closure is exactly that one class. It is absent from frozen 251 ordinary + 198 adapted = 449 union and the separately excluded 92 historical holders. No concurrent additions are used as a baseline.

| Identity | SHA-256 |
| --- | --- |
| Original class | \`${e.original_sha256}\` |
| Authentic saved source-derived compiler class | \`${e.compiler_sha256}\` |
| New final adapted class | \`${e.final_sha256}\` |
| Raw = selected source = compiler-input snapshot | \`${e.source_sha256}\` |

The unchanged strict oracle reports **selected 1, MATCH 1, MISMATCH 0, UNRESOLVED 0, original_missing 0, errors 0**, exit 0, under resolved-class-structure-v1. This is manual adapted evidence. There is no ordinary coordinator claim, registered ordinary manifest, fabricated report or independently recompiled carry.

The genuinely new work is a complete candidate-only dead-frame-local adaptation of the previously unaccepted Ranges utility. Its authentic saved javac8 compilation had already succeeded; that compiler and its old strict comparison were not replayed. **New target compiler hypotheses: 0/3. New target javac invocations: 0. Optional registered final subset: 0/1.** One new complete adaptation measurement ran. The source has no edits, identifier bridge or fabricated declarations.

Before consuming saved output, all 219 artifacts in the v3 historical seal were checked. The entire successful historical compilation is preserved: **20 exact source snapshots and 35 emitted classes**, plus full actual compiler argv, expanded arguments, manifest, numeric exits, stdout/logs and complete selected strict report. That old full scope remains **VERIFICATION_FAILED: 24 MATCH, 2 MISMATCH, 9 UNRESOLVED**, compiler exit 0, runner/strict exits 1. Its full report includes all original-only entries, errors and limits; lossless gzip has compressed/expanded SHA pins and checked complete readback. Other class fragments in that historical scope are not new gains here.

Installed JDK 21.0.11 runs the unchanged source-mode PruneDeadFrameLocals tool and strict verifier; the historical target compiler is installed javac 1.8.0_492, whose current executable SHA matches its historical receipt. JDK8 javap performs inspection only. The unchanged pruner uses genuine already-local ASM 9.8 core/tree/analysis. No new donor declaration view was required. Historical compiler classpath inputs remain explicitly original-JAR plus Lombok 1.18.30; selected original implementations were never substituted as outputs.

The pruner changes **4 frames and removes 6 dead local slots**. Its full report includes every method, including the no-op constructor. The compiler-carry and staged input class are byte-identical. Independent readback confirms identical constant-pool bytes, instructions, maxima, exception tables and all non-frame bytes except enclosing lengths. Six new proof-binding rejection controls pass without generating or executing classes. A separate new unchanged-oracle candidate-before/after comparison intentionally exits 1 and retains exactly four StackMapTable differences. The final complete original/adapted comparison exits 0. No original code/frame input, CP insertion, metadata stripping/restoration, name/namespace transform or frame recomputation is used.

Current-byte screening covers **${effectiveUnits.length} source closures** in common/util/option/client/version, with every original nested closure, raw/class hash, baseline status and observed unsupported-metadata location retained. Common values already recovered in v7 remain baseline exclusions. Configurate's saved zero-output failure, type-annotation boundaries and metadata-only protobuf failures are not replayed. No new supplier or new protobuf source representation is asserted. API contracts, module/runtime/scheduler owners and historical holders are not selected. One exploratory enum disposition label overstated an unauthenticated historical failure; evidence/screening-qualification.json corrects it to an unselected owner without a new hypothesis and retains the original observation.

Retained new setup/helper failures are explicit: an inline orientation helper assumed an array instead of an object (exit 1); the first source-mode snapshot rejected a report destination outside fabric-mod/build (exit 2), followed by wrapper exit 1; the first continuation guard incorrectly expected exit 1 instead of the saved exit 2 and stopped before any JVM call (exit 1). Their source snapshots, numeric exits and diagnostics remain. A fresh build-scoped snapshot then succeeded; no successful compiler, inspection, adaptation or strict comparison was repeated. An initial unused Python Store-alias environment probe did not capture its numeric child exit; its parent shell exited 0 and it supplied no proof. The inline orientation stderr file is transcript-derived, not represented as a native raw-stream capture. All compiler/tool/adaptation/strict process argv, exits and streams are captured.

There are **12 new JVM/JDK-tool processes**: three version queries, three disassemblies, one explicit unchanged-oracle compilation, two snapshot attempts (one validation rejection), one pruner and two strict comparisons. Source-mode compilation occurs in memory for the three pruner launcher invocations; no such tool class files were emitted durably. All **15 explicit verifier tool classes**, every emitted class stage and all **19 scratch build files** have exact durable archive/file bindings. No ignored log or partial target output is silently omitted. All seven ZIPs have full size/CRC/SHA readbacks.

Durable handoff is under decompiled/roundtrip-candidates/apollo-common-v8/. accepted-entries.json binds exact source/compiler/stage/oracle hashes and categories; evidence/bytecode-source-basis.md explains the source and frame basis; carry/, stages/, preservation-readback.json, failure-index.json, invocation-inventory.json and source-dispositions.json preserve complete evidence. The matching new Fabric document contains this same result. protected-hashes.json records genuine before/after observations with exact resolved paths and timing. The mandatory coordination README was first fully read as instructed and then pinned; this is explicit after-initial-read coverage. JDK/environment hashes are current-only and do not create retrospective pre-execution guarantees.

The terminal inventory includes every durable owned artifact and the matching document, excludes only itself, and is written last. Prefixed ignored build output is disposable only because all bytes are durably preserved and independently checked. No Git command, delegation, download, shared/historical edit, other active assignment inspection, client loading or target execution occurred. All processes are synchronous; no background mutations remain. No write follows the terminal seal.

This proves only structural equality under the unchanged oracle. It does not prove original source-text identity, original raw-byte equality, JVM verification, external linkage/dependency closure, behavior, whole-client completion, runtime integration, network/native or pixel parity. The four unavailable historical configuration inverse-audit JSONL streams remain unavailable and unverified. Terminal inventory SHA-256 is returned separately after sealing.
`;
p.write(p.scope + '/RESULT.md', result);
p.write('fabric-mod/docs/deobfuscation/roundtrip/apollo-common-v8.md', result);
console.log(JSON.stringify({ counts: accepted.counts, screened_units: effectiveUnits.length, JVM_processes: jvm.length, output: p.scope + '/RESULT.md', matching_doc_written: true, ready_for_terminal_seal: true }));
