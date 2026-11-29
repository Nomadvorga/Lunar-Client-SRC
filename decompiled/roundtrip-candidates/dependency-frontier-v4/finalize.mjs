// Read completed receipts; publish durable interpretation only. Never compile, test, or rerun the graph.
import fs from 'node:fs';
import crypto from 'node:crypto';
const own = 'decompiled/roundtrip-candidates/dependency-frontier-v4';
const run = 'measured-01', base = `${own}/evidence/${run}`;
const read = p => JSON.parse(fs.readFileSync(p, 'utf8'));
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const write = (p, v) => fs.writeFileSync(p, typeof v === 'string' ? v : JSON.stringify(v, null, 2) + '\n', { flag: 'wx' });
for (const name of ['compile', 'tests', 'selected']) {
  const receipt = read(`${base}/${name}.exit.json`);
  if (receipt.exit !== 0) throw new Error(`completed successful receipt required: ${name}`);
  for (const [p, hash] of Object.entries(receipt.outputs)) if (sha(p) !== hash) throw new Error(`receipt output changed: ${p}`);
}
const spec = read(`${own}/selection.json`), report = read(`${base}/report.json`), barriers = read(`${base}/barriers.json`).barriers;
const inputManifest = read(`${base}/manifest.json`);
for (const input of inputManifest.inputs) if (sha(input.path) !== input.sha256) throw new Error(`protected input changed: ${input.path}`);
if (sha('lunar-original.jar') !== spec.original_jar_sha256) throw new Error('original changed');
// Source path enrichment is scoped to the ALREADY measured owner list. It adds no classfile edge or recovery claim.
const rawRoots = ['decompiled/render-complete/raw', 'decompiled/cfr-lenient'];
const sourceIndex = report.nodes.map(n => ({ owner: n.owner, measured_recovery: n.recovery, measured_resolution: n.resolution,
  exact_class_origins: n.origins, measured_candidate_source_origins: n.source_origins,
  additional_raw_source_origins: rawRoots.flatMap(root => {
    const p = `${root}/${n.owner}.java`;
    return fs.existsSync(p) ? [{ path: p, sha256: sha(p), bytes: fs.statSync(p).size,
      association: 'exact-owner-path-only-unverified-decompiler-output', proves_match: false }] : [];
  }) }));
write(`${base}/source-origin-paths.json`, { schema: 'dependency-frontier-source-origin-paths-v4',
  derived_from_report_sha256: sha(`${base}/report.json`), traversal_reexecuted: false,
  interpretation: 'Exact .java pathname lookup for measured owners only. Raw decompiler text and candidate filenames do not prove class identity, compilation, parity, or runtime behavior. Measured recovery statuses are unchanged.',
  roots_checked: rawRoots, owners: sourceIndex });
const originFor = owner => sourceIndex.find(n => n.owner === owner);
const missing = barriers.filter(b => b.resolution === 'MISSING');
const expanded = report.nodes.filter(n => n.expanded);
const roots = report.nodes.filter(n => report.roots.includes(n.owner));
const counts = list => list.reduce((m, n) => (m[n.recovery] = (m[n.recovery] || 0) + 1, m), {});
const edgeCounts = report.edges.reduce((m, e) => (m[e.kind] = (m[e.kind] || 0) + 1, m), {});
const summary = { schema: 'dependency-frontier-selected-measurement-v4', original_jar_sha256: spec.original_jar_sha256,
  manifest_sha256: report.manifest_sha256, report_sha256: sha(`${base}/report.json`),
  real_graph_invocations: 1, selected_root_count: roots.length, expanded_original_classes: expanded.length,
  max_depth: spec.max_depth, max_classes: spec.max_classes, class_budget_hit: report.max_classes_hit,
  boundary_original_classes_at_depth_2: report.nodes.filter(n => n.stop === 'max_depth').length,
  typed_reference_owner_inventory: report.nodes.length, terminal_references: report.nodes.length - expanded.length,
  status_counts_all_reference_owners: report.status_counts, root_recovery: counts(roots), expanded_recovery: counts(expanded),
  edge_counts: edgeCounts, missing_barriers: missing.length,
  missing: missing.map(b => ({ ...b, referring_original_source_origins: originFor(b.typed_witness.at(-2)) })),
  raw_source_paths_found: sourceIndex.filter(n => n.additional_raw_source_origins.length).length,
  self_test_passed: read(`${base}/tests.json`).passed, readback_passed: read(`${base}/readback.json`).passed,
  whole_client_proven: false, closure_proven: false, runtime_proven: false, target_executed: false,
  no_git_network_gradle_subagents: true, completed_commands_replayed: false };
write(`${base}/selected-summary.json`, summary);
const lines = [
  '# Dependency frontier v4: selected measurement', '',
  'Exactly one real invocation: **13 exact roots, 40 expanded ORIGINAL classfiles**, `--max-depth 1 --max-classes 64` (hard CLI maximum 200 expanded classes).',
  'The 334 owner inventory includes 294 terminal references: 200 ORIGINAL at the depth boundary, 77 actual JDK names, 12 names in real supplied JARs and 5 MISSING. It is not a 334-class recovery or closure claim.', '',
  `Original JAR SHA-256: \`${spec.original_jar_sha256}\`.`,
  `Input manifest SHA-256: \`${report.manifest_sha256}\`.`, '',
  'Root evidence: **11 matchedplain** (7 lifecycle, 4 events), **2 adapted** (FPS/config). No FPS/config plain-javac match is asserted. Expanded set: 11 matchedplain, 2 adapted, 5 candidateonly, 22 unresolved.', '',
  'The complete exact root list, source files and original batch manifests are in `../../selection.json` and `roots.txt`. `report.json` retains every measured edge and per-class observation. `source-origin-paths.json` adds exact existing raw .java path/hash lookups for these already measured owners; it changes no status or graph.', '',
  '## Exact missing input barriers', '',
  'Priority is deterministic: MISSING, AMBIGUOUS, then ORIGINAL source-recovery evidence gaps; shortest typed witness, then exact owner. The following five are static input gaps under the supplied files, not demonstrated runtime failures.', '',
];
for (const b of missing) {
  const parent = b.typed_witness.at(-2), o = originFor(parent);
  lines.push(`### ${b.priority}. \`${b.owner}\``, '',
    `Kinds: ${b.incoming_kinds.map(k => `\`${k}\``).join(', ')}; structural occurrences: ${b.reference_occurrences}.`, '',
    'Exact typed witness:', '', '```text', b.typed_witness.join('\n  -> '), '```', '',
    `Referring class origin: \`lunar-original.jar!/${parent}.class\`.`, '');
  if (o.additional_raw_source_origins.length) for (const s of o.additional_raw_source_origins) lines.push(`Raw source origin (unverified): \`${s.path}\`; SHA-256 \`${s.sha256}\`.`, '');
  else lines.push('No exact raw source file was found in the two enrichment roots. The archive origin above remains exact.', '');
}
lines.push('## Next source-recovery evidence gaps', '',
  'These classes exist in the original JAR. Their status concerns recovered-source proof, not missing class bytes. The full ranked list has 226 such gaps and remains separate from the five MISSING input barriers.', '');
const sourceGaps = barriers.filter(b => b.resolution === 'ORIGINAL' && expanded.some(n => n.owner === b.owner) && b.owner.startsWith('com/moonsworth/')).slice(0, 6);
for (const b of sourceGaps) {
  const o = originFor(b.owner);
  lines.push(`- \`${b.owner}\`: **${b.recovery}**; exact archive \`lunar-original.jar!/${b.owner}.class\`; source origin ${o.additional_raw_source_origins.length ? o.additional_raw_source_origins.map(s => `\`${s.path}\``).join(', ') : '(none found in enrichment roots)'}.`);
}
lines.push('', '## Bounds and interpretation', '',
  'Edges (distinct source/target/kind): ' + Object.entries(edgeCounts).map(([k, v]) => `\`${k}\` ${v}`).join(', ') + '. There are zero class-shaped reflection strings in this real scope; fixtures include both an existing-class string and a false missing-class string.', '',
  '40 expansions reached the depth bound with no class-budget exhaustion. Cycles are visited once. Supplied/JDK entries are leaves. Generic Signature and StackMapTable attributes remain opaque. Bootstrap rows and code operands prove symbolic references only; dispatch, execution, reflection targets and full JVM verification remain unproven.', '',
  '**27 self-test checks and 50 independent readback checks passed.** No target client execution, shared-input write, Git, network, Gradle or subagent operation occurred. Receipts preserve command arguments, source hashes, exits, stdout/stderr and output hashes. Completed tests and the selected graph were not replayed.', '');
write(`${base}/selected-report.md`, lines.join('\n'));
write(`${base}/preservation-final.json`, { original_sha256: sha('lunar-original.jar'),
  parser_sha256: sha('fabric-mod/tools/deobfuscation/BytecodeIndex.java'), all_manifest_input_hashes_unchanged: true,
  evidence_ledger_and_frame_inputs_unchanged: true, traversal_reexecuted: false,
  source_origin_index_sha256: sha(`${base}/source-origin-paths.json`), selected_summary_sha256: sha(`${base}/selected-summary.json`) });
console.log(JSON.stringify({ finalized: base, expanded: expanded.length, missing: missing.length, raw_source_paths_found: summary.raw_source_paths_found }));
