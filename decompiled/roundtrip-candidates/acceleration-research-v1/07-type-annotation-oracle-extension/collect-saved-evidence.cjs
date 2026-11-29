'use strict';

// Read SAVED TEXT/JSON only. Does not import any repository tool or open a class/JAR.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../../..');
const out = __dirname;
const read = relative => fs.readFileSync(path.join(root, relative), 'utf8');
const json = relative => JSON.parse(read(relative));
const digest = relative => ({ path: relative,
  sha256: crypto.createHash('sha256').update(fs.readFileSync(path.join(root, relative))).digest('hex') });
const paths = [
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java',
  'decompiled/roundtrip-candidates/acceleration-research-v1/README.md',
  'decompiled/roundtrip-candidates/hud-editor-v7/evidence/metadata-barriers.json',
  'decompiled/roundtrip-candidates/hud-editor-v7/evidence/original-hud-preflight.json',
  'decompiled/roundtrip-candidates/hud-editor-v7/evidence/trial-01-full-final.strict.json',
  'decompiled/roundtrip-candidates/hud-editor-v7/evidence/commands/original-disassembly-1.stdout.txt',
  'decompiled/roundtrip-candidates/events-dependency-v5/evidence/dispatcher-implementation-assessment.json',
  'decompiled/roundtrip-candidates/events-dependency-v5/evidence/03-names-bytecode.json',
  'decompiled/roundtrip-candidates/events-dependency-v5/evidence/03-names-strict.json',
  'decompiled/roundtrip-candidates/events-dependency-v5/evidence/inspect-original-javap-stdout.log',
  'decompiled/roundtrip-candidates/events-dependency-v5/evidence/inspect-candidate-javap-stdout.log',
  'decompiled/roundtrip-candidates/type-annotations-v4/evidence/tests-summary.json',
  'decompiled/roundtrip-candidates/type-annotations-v4/evidence/selected-reports/02-lifecycle-subscription.json',
  'decompiled/roundtrip-candidates/lifecycle-v3/evidence/annotation-blockers.json',
  'decompiled/roundtrip-candidates/lifecycle-v3/evidence/setup/javap-annotation-Nullable.json',
  'decompiled/roundtrip-candidates/lifecycle-v3/evidence/setup/javap-annotation-TestOnly.json'
];
const pins = paths.map(digest);
const hbase = 'decompiled/roundtrip-candidates/hud-editor-v7/evidence/';
const ebase = 'decompiled/roundtrip-candidates/events-dependency-v5/evidence/';
const hudBarriers = json(hbase + 'metadata-barriers.json');
const hudPreflight = json(hbase + 'original-hud-preflight.json');
const hudStrict = json(hbase + 'trial-01-full-final.strict.json');
const dispatcher = json(ebase + 'dispatcher-implementation-assessment.json');
const snapshots = json(ebase + '03-names-bytecode.json');
const subscription = json('decompiled/roundtrip-candidates/type-annotations-v4/evidence/selected-reports/02-lifecycle-subscription.json');
function lineEvidence(relative, pattern) {
  return read(relative).split(/\r?\n/).flatMap((text, i) => pattern.test(text) ? [{ line: i + 1, text: text.trim() }] : []);
}
const evidence = {
  schema: 'agent07-saved-text-evidence-v1', new_target_measurements: 0,
  old_compilers_or_oracles_or_tests_executed: false,
  source_read_boundary: 'existing saved text/JSON plus source files; no .class or JAR input',
  hud: {
    barriers_pointer: '/records/0 and /records/1',
    saved_barriers: hudBarriers.records.slice(0, 2),
    preflight_records: hudPreflight.records.slice(0, 2),
    saved_strict_summary: Object.fromEntries(['policy', 'selected', 'matched', 'mismatched', 'unresolved', 'selected_scope_matches'].map(k => [k, hudStrict[k]])),
    saved_strict_rows: hudStrict.results.filter(r => hudBarriers.records.slice(0, 2).some(b => b.entry === r.entry)),
    original_saved_disassembly: lineEvidence(hbase + 'commands/original-disassembly-1.stdout.txt', /RuntimeInvisibleTypeAnnotations:|METHOD_FORMAL_PARAMETER|org\.jetbrains\.annotations\.Nullable/)
  },
  dispatcher: {
    entry: dispatcher.entry,
    saved_implementation_counts: Object.fromEntries(['originalMethods', 'candidateMethods', 'originalFields', 'candidateFields',
      'allMatchingNameDescriptorAccessGenericSignatureAndExceptionsPairs', 'instructionIdenticalMethods',
      'instructionDifferentMethods', 'handlerDifferentMethods', 'frameDifferentMethods'].map(k => [k, dispatcher[k]])),
    saved_snapshot_pointer: `/results/${snapshots.results.findIndex(r => r.entry === dispatcher.entry)}`,
    saved_strict_supplement: snapshots.results.find(r => r.entry === dispatcher.entry).strictParserSupplement,
    original_saved_disassembly: lineEvidence(ebase + 'inspect-original-javap-stdout.log', /RuntimeInvisibleTypeAnnotations:|METHOD_FORMAL_PARAMETER|METHOD_RETURN/),
    candidate_saved_disassembly: lineEvidence(ebase + 'inspect-candidate-javap-stdout.log', /RuntimeInvisibleTypeAnnotations:|METHOD_FORMAL_PARAMETER|METHOD_RETURN/),
    annotation_gap_qualification: 'Saved complete javap text has three original invisible type-annotation sections (four nodes); candidate text has none. This is text inspection, not a new parser/oracle result.'
  },
  prior_supplemental_negative_control: {
    path: 'decompiled/roundtrip-candidates/type-annotations-v4/evidence/selected-reports/02-lifecycle-subscription.json',
    pointers: ['/status', '/annotation_equal', '/differences/0', '/original/selected_annotation_count', '/generated/selected_annotation_count'],
    status: subscription.status, annotation_equal: subscription.annotation_equal,
    original_annotation_count: subscription.original.selected_annotation_count,
    generated_annotation_count: subscription.generated.selected_annotation_count,
    difference: subscription.differences[0]
  },
  compiler_annotation_dependency_blockers: json('decompiled/roundtrip-candidates/lifecycle-v3/evidence/annotation-blockers.json'),
  input_pins: pins,
  post_read_pins_equal: paths.map(digest).every((x, i) => x.sha256 === pins[i].sha256),
  protection_qualification: 'Pins bracket this read-only collection, not the whole shared workspace or other agents. Frozen source hash is also compared with its published pin.'
};
const frozenPin = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
evidence.frozen_verifier_matches_published_sha256 = pins[0].sha256 === frozenPin;
const destination = path.join(out, 'saved-evidence-readback.json');
fs.writeFileSync(destination, JSON.stringify(evidence, null, 2) + '\n');
console.log(JSON.stringify({ report: destination, pins: pins.length,
  frozen_verifier_matches_published_sha256: evidence.frozen_verifier_matches_published_sha256,
  post_read_pins_equal: evidence.post_read_pins_equal,
  hud_saved_status: evidence.hud.saved_strict_summary,
  dispatcher_original_annotation_sections: evidence.dispatcher.original_saved_disassembly.filter(x => x.text.includes('RuntimeInvisibleTypeAnnotations:')).length,
  dispatcher_candidate_annotation_sections: evidence.dispatcher.candidate_saved_disassembly.length }));
