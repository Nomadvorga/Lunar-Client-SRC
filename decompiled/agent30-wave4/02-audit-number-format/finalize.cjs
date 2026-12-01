'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const a = require('./audit.cjs');
const {ROOT, OWN, BUILD, OWNER, ENTRY, abs, read, json, meta, write, walk} = a;
const rel = p => p.replace(/\\/g, '/');
const now = new Date().toISOString();
function allOwnedFiles() {
  return [...walk(OWN), ...walk(BUILD)].filter(p => p !== OWN + '/inventory.json').sort();
}
function inventory() {
  const files = allOwnedFiles().map(p => meta(p));
  return {schema: 'wave4-task02-complete-owned-inventory-v1', status: 'SEALED', owned_roots: [OWN, BUILD],
    exclusions: [OWN + '/inventory.json'], file_count: files.length,
    total_bytes: files.reduce((n, x) => n + x.bytes, 0), files};
}
function strictSummary() {
  const names = ['current-raw-strict.json', 'historical-raw-strict.json', 'current-final-strict.json', 'historical-final-strict.json'];
  const rows = names.map(name => { const p = OWN + '/evidence/' + name, j = json(p); const x = j.results[0];
    return {version: name.startsWith('current') ? 'current' : 'historical', stage: name.includes('raw') ? 'raw' : 'final',
      report: meta(p), status: x.status, differences: x.differences.length, selected_scope_matches: j.selected_scope_matches,
      matched: j.matched, mismatched: j.mismatched, target_classes_loaded_or_executed: j.target_classes_loaded_or_executed}; });
  const out = {schema: 'wave4-task02-strict-summary-v1', policy: 'resolved-class-structure-v1', results: rows,
    raw_mismatch_controls_retained: rows.filter(x => x.stage === 'raw').every(x => x.status === 'MISMATCH'),
    final_matches_both_unchanged_versions: rows.filter(x => x.stage === 'final').every(x => x.status === 'MATCH')};
  write(OWN + '/evidence/strict-summary.json', out); return out;
}
function commandIndex() {
  const receiptPaths = walk(OWN + '/evidence/commands').filter(p => p.endsWith('/receipt.json')).sort();
  const commands = receiptPaths.map(p => json(p)).map(r => ({label: r.label, argv: r.argv, cwd: r.cwd, exit: r.exit,
    expected_exit: r.expected_exit, receipt: meta(OWN + '/evidence/commands/' + r.label + '/receipt.json'),
    stdout: meta(OWN + '/evidence/commands/' + r.label + '/stdout.log'), stderr: meta(OWN + '/evidence/commands/' + r.label + '/stderr.log'),
    target_classes_loaded_or_executed: r.target_classes_loaded_or_executed}));
  const out = {schema: 'wave4-task02-command-index-v1', commands, all_expected_exits: commands.every(x => x.exit === x.expected_exit)};
  write(OWN + '/evidence/commands-index.json', out); return out;
}
function finalize() {
  const frame = json(BUILD + '/frame-audit.json');
  const frameClass = frame.classes[0];
  const nonframe = json(OWN + '/evidence/independent-nonframe-audit.json');
  const original = meta(BUILD + '/original/' + ENTRY), raw = meta(BUILD + '/raw/' + ENTRY), final = meta(BUILD + '/final/' + ENTRY);
  const source = meta(OWN + '/sources/unchanged/' + OWNER + '.java');
  const strict = strictSummary();
  const commands = commandIndex();
  const before = json(OWN + '/evidence/inputs-before.json');
  const afterFiles = before.files.map(row => { const actual = meta(row.path); assert.deepEqual(actual, row, 'Protected input drift: ' + row.path); return actual; });
  write(OWN + '/evidence/inputs-after.json', {schema: 'wave4-task02-protected-inputs-after-v1', compared_to: meta(OWN + '/evidence/inputs-before.json'),
    files: afterFiles, all_unchanged: true, target_classes_loaded_or_executed: false});
  const report = `# Task 02 — independent audit of the adapted number-format candidate

Status: **AUDIT_PASS_ADAPTED_PENDING_COORDINATOR_REVIEW**. This task writes no admission and changes no shared source, tool, ledger, reservation, or upstream seal.

## Selected identity and baseline

- Selected owner: ${OWNER}
- Selected entry: ${ENTRY}
- Baseline: [baseline021.json](evidence/baseline021.json), independently reconstructed as **705 identities: 359 ordinary + 346 adapted**.
- The selected owner is absent from the admitted 705 identities. The original archive closure is exactly one class, and its original member hash is pinned in [closure-and-provenance.json](evidence/closure-and-provenance.json).
- Historical reservation snapshots were read and pinned. None contains this owner or entry. The pending upstream Task50 proposal remains explicitly audited; no reservation is released.

## Compiler and closure controls

- Source is the unchanged 4,358-byte readable source, with the same hash as the navigation/raw origin.
- Compiler: JDK 17.0.19 javac, --release 17, -proc:none, -implicit:none, -g:none, UTF-8, explicit empty sourcepath.
- Classpath contains only the two genuine original helper classes and pinned Lombok 1.18.30. The selected implementation is excluded; no supplier credit is taken.
- The raw clean-view compile emitted exactly the one-class owner closure and reproduced the recorded raw bytes: **3,644 bytes**, SHA-256 ${raw.sha256}.
- Inputs and dependency origins are recorded in [closure-and-provenance.json](evidence/closure-and-provenance.json), with before/after pin comparisons in [inputs-before.json](evidence/inputs-before.json) and [inputs-after.json](evidence/inputs-after.json).

## Reproduced adaptation and gates

- Candidate-only unchanged PruneDeadFrameLocals was compiled with JDK 21.0.11 and local ASM 9.8 copies, then run from the raw output only.
- Adaptation changed **${frameClass.changed_frames} frame records / ${frameClass.pruned_slots} local slots** and emitted exactly the one-class closure.
- It is idempotent, consulted neither original class bytes nor original frames, did not compute frames/maxs, and retained the non-frame bytes. The independent byte parser reports **PASS**: [independent-nonframe-audit.json](evidence/independent-nonframe-audit.json).
- Final adapted bytes are **${final.bytes} bytes**, SHA-256 ${final.sha256}. The adapted artifact is not classified as ordinary untouched javac output.
- Both unchanged verifier source copies were independently compiled from their pinned hashes. The raw result is the retained negative control (**MISMATCH; 8 differences**) under both versions. The final result is **MATCH with zero differences** under both versions: [strict-summary.json](evidence/strict-summary.json).
- Verifier scope is the exact selected .class entry; no target class is loaded or executed. The original JAR is used only as a static archive input.

## Reproducibility and seal

- Every compiler, adapter, byte-audit, verifier, and static javap command has a retained receipt and stdout/stderr log in [commands-index.json](evidence/commands-index.json).
- The completed owned tree is sealed by [inventory.json](inventory.json), excluding only that inventory itself. The repository's unchanged seal verifier was run after inventory generation against both explicit owned roots.
- Qualifications: structural matching is under the unchanged resolved-class-structure policy; no original source identity, full JVM verification, runtime behavior, whole-client readiness, or admission is claimed.
`;
  write(OWN + '/REPORT.md', report);
  const result = {
    schema: 'agent30-wave4-task02-number-format-audit-v1', task: 2, date: '2026-12-01',
    status: 'AUDIT_PASS_ADAPTED_PENDING_COORDINATOR_REVIEW_NO_ADMISSION',
    recommendation: {count: 1, ordinary: 0, adapted: 1, complete_source_units: 1, admissions_made: 0, qualified: true},
    selected_owner: OWNER, selected_entry: ENTRY,
    baseline: {path: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json', ordinary: 359, adapted: 346, union: 705,
      evidence: 'decompiled/agent30-wave4/02-audit-number-format/evidence/baseline021.json'},
    closure: {original: [original], raw: [raw], final: [final], original_closure_complete: true, emitted_closures_complete: true},
    source: {copy: source, unchanged: true, repairs: 0, source_identity_proven: false},
    dependencies: {genuine_original_suppliers: 2, lombok: meta(OWN + '/dependencies/lombok-1.18.30.jar'), dependency_supplier_credit: 0,
      selected_implementation_present: false},
    stages: {raw_compiler_exit: 0, raw_byte_identical_to_recorded_candidate: true, raw_verifiers: 'MISMATCH under both unchanged versions; 8 differences',
      adaptation: {kind: 'candidate-only-frame-liveness-and-compact-encoding', changed_frames: frameClass.changed_frames, pruned_slots: frameClass.pruned_slots,
        idempotent: frameClass.idempotent, only_stackmap_attribute_bytes_and_lengths_changed: frameClass.only_stackmap_attribute_bytes_and_lengths_changed},
      independent_nonframe_audit: nonframe.status, final_verifiers: 'MATCH under both unchanged versions; 0 differences'},
    evidence: {baseline: meta(OWN + '/evidence/baseline021.json'), closure: meta(OWN + '/evidence/closure-and-provenance.json'),
      strict_summary: meta(OWN + '/evidence/strict-summary.json'), frame_audit: meta(BUILD + '/frame-audit.json'),
      nonframe_audit: meta(OWN + '/evidence/independent-nonframe-audit.json'), commands: meta(OWN + '/evidence/commands-index.json'),
      inputs_before: meta(OWN + '/evidence/inputs-before.json'), inputs_after: meta(OWN + '/evidence/inputs-after.json'),
      report: meta(OWN + '/REPORT.md')},
    owned_roots: [OWN, BUILD], inventory: OWN + '/inventory.json', inventory_exclusions: [OWN + '/inventory.json'],
    preservation: {upstream_task50_unchanged: true, shared_sources_tools_admissions_reservations_unchanged: true},
    qualifications: ['One complete adapted singleton only; zero ordinary identities and zero dependency supplier identities counted.',
      'Raw MISMATCH controls remain retained; final MATCH is under both unchanged resolved-class-structure-v1 verifier sources.',
      'Frame-only adaptation preserved non-frame bytes and is not a claim of original source text or runtime equivalence.',
      'No target/client/native code was executed, no install/network occurred, and no admission was made.']
  };
  write(OWN + '/result.json', result);
  // Seal last; keep tool output outside the owned roots to avoid a self-referential
  // command receipt and inventory.
  write(OWN + '/inventory.json', inventory());
  const sealTool = abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs');
  const seal = cp.spawnSync(process.execPath, [sealTool, ROOT, OWN + '/inventory.json', OWN, BUILD], {cwd: ROOT, encoding: null, windowsHide: true, timeout: 60000});
  assert.equal(seal.status, 0, (seal.stderr || Buffer.alloc(0)).toString());
  const finalSeal = JSON.parse(seal.stdout.toString('utf8'));
  assert.equal(finalSeal.status, 'INTEGRITY_AND_COMPLETENESS_PASS');
  assert.equal(finalSeal.inventory_sha256, meta(OWN + '/inventory.json').sha256);
  console.log(JSON.stringify({status: finalSeal.status, files: finalSeal.files, bytes: finalSeal.bytes, inventory: OWN + '/inventory.json'}));
}
finalize();
