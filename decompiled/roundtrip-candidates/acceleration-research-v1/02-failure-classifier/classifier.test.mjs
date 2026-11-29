import test from 'node:test';
import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import { classify, classifyFact, parseFact, FROZEN_VERIFIER } from './classifier.mjs';

// All values below are newly invented metadata. No saved fixture is executed.
const H = c => c.repeat(64);
const artifact = { path: 'synthetic/saved.json', sha256: H('a') };
const difference = (fact, original = '1', recompiled = '2') => ({ fact, original, recompiled });
const row = (status = 'MISMATCH', differences = [difference('method/["m","()V"]/declaration')]) => ({ entry: 'synthetic/A.class', status, reason: status === 'MISMATCH' ? 'canonical class structure differs (first 40 differing facts retained)' : '', original_sha256: H('b'), recompiled_sha256: H('c'), differences });
function envelope(rows = [row()], errors = []) {
  return { schema: 'saved-failure-classifier-input-v1', kind: 'strict', scope_id: 'synthetic-v0', stage_id: 'raw', namespace_id: 'original', comparison_role: 'original-to-candidate', verifier_source_sha256: FROZEN_VERIFIER, artifact,
    report: { schema_version: 1, tool: 'RecoveredClassVerifier', policy: 'resolved-class-structure-v1', original_jar_sha256: H('d'), selected_scope_matches: rows.length > 0 && !errors.length && rows.every(r => r.status === 'MATCH'), target_classes_loaded_or_executed: false, selected: rows.length, matched: rows.filter(r => r.status === 'MATCH').length, mismatched: rows.filter(r => r.status === 'MISMATCH').length, unresolved: rows.filter(r => r.status === 'UNRESOLVED').length, original_missing: rows.filter(r => r.status === 'ORIGINAL_MISSING').length, errors, limits: ['synthetic structural policy'], original_only_count: 10, results: rows } };
}
function compilation(text, extras = {}) {
  return { schema: 'saved-failure-classifier-input-v1', kind: 'compiler', scope_id: 'synthetic-v0', namespace_id: 'compiler-view-1', invocation_id: 'compile-1', phase: 'target_compile', exit_code: 1, stderr_complete: true, stderr_text: text, artifact: { path: 'synthetic/stderr.log', sha256: H('e') }, ...extras };
}

test('descriptor slashes, arrays, escaped quotes and ]/ do not split member identity', () => {
  const name = 'odd]/"name', desc = '([Ljava/lang/String;)Lsynthetic/B;';
  assert.deepEqual(parseFact(`method/${JSON.stringify([name, desc])}/Code/instruction/00001`), { member_kind: 'method', name, descriptor: desc, suffix: 'Code/instruction/00001' });
  assert.equal(parseFact('method/not-json/Code/limits'), null);
});
test('unsupported type annotations stay unresolved and do not imply side or descriptor', () => {
  const r = row('UNRESOLVED', []); r.reason = 'unsupported field attribute RuntimeInvisibleTypeAnnotations';
  const a = classify(envelope([r])).rows[0];
  assert.deepEqual(a.categories, ['UNSUPPORTED_ATTRIBUTE']);
  assert.equal(a.unsupported.side, 'UNKNOWN');
  assert.equal(a.unsupported.member_identity, 'UNKNOWN');
  assert.equal(a.limits.unresolved_can_hide_additional_failures, true);
});
test('arbitrary unsupported attributes remain coverage blockers, not deletion suggestions', () => {
  const r = row('UNRESOLVED', []); r.reason = 'unsupported class attribute Record';
  assert.equal(classify(envelope([r])).rows[0].unsupported.attribute, 'Record');
});
test('instructions, frames, exception tables and maxima have independent categories', () => {
  const cases = [['Code/instruction/00003', 'METHOD_INSTRUCTION'], ['Code/StackMapTable', 'METHOD_FRAME'], ['Code/exception-table', 'METHOD_EXCEPTION_TABLE'], ['Code/limits', 'METHOD_CODE_LIMITS']];
  for (const [suffix, expected] of cases) assert.equal(classifyFact(difference(`method/["m","(Ljava/lang/String;)V"]/${suffix}`)).category, expected);
});
test('access-mask xor preserves synthetic and bridge distinctions', () => {
  const a = classifyFact(difference('method/["m","()V"]/declaration', '4097', '1'));
  assert.equal(a.category, 'MEMBER_ACCESS_FLAGS'); assert.equal(a.flags.xor, 4096);
});
test('Deprecated marker metadata is distinct from an access-mask difference', () => {
  const a = classifyFact(difference('field/["A","Lsynthetic/E;"]/Deprecated', '<absent>', 'true'));
  assert.equal(a.category, 'MEMBER_FACT_PRESENCE'); assert.equal(a.underlying_family, 'METADATA');
  assert.equal(a.member.suffix, 'Deprecated');
});
test('class flags only when name and parent match', () => {
  assert.equal(classifyFact(difference('class/declaration', '[33,"synthetic/A","java/lang/Object"]', '[49,"synthetic/A","java/lang/Object"]')).category, 'CLASS_ACCESS_FLAGS');
  assert.equal(classifyFact(difference('class/declaration', '[33,"synthetic/A","java/lang/Object"]', '[33,"synthetic/B","java/lang/Object"]')).category, 'CLASS_DECLARATION');
});
test('presence is not silently interpreted as a flag or instruction replacement', () => {
  assert.equal(classifyFact(difference('method/["m","()V"]/declaration', '<absent>', '1')).category, 'MEMBER_DECLARATION_PRESENCE');
  const a = classifyFact(difference('method/["m","()V"]/Code/instruction/00001', '<absent>', '[177,[]]'));
  assert.equal(a.category, 'MEMBER_FACT_PRESENCE'); assert.equal(a.underlying_family, 'INSTRUCTION');
});
test('ordered metadata permutation requires equal complete multisets including duplicates', () => {
  assert.equal(classifyFact(difference('class/NestMembers', '["synthetic/A$B","synthetic/A$C"]', '["synthetic/A$C","synthetic/A$B"]')).category, 'ORDERED_CLASS_METADATA_PERMUTATION');
  assert.equal(classifyFact(difference('class/NestMembers', '["B","B","C"]', '["B","C","C"]')).category, 'ORDERED_CLASS_METADATA');
  assert.equal(classifyFact(difference('class/InnerClasses', '[["A"... [truncated]', '[["B"... [truncated]')).permutation_proven, false);
});
test('40-fact boundary is possible truncation, never proof of exactly forty total', () => {
  const r = row('MISMATCH', Array.from({ length: 40 }, (_, n) => difference(`method/["m","()V"]/Code/instruction/${String(n).padStart(5, '0')}`)));
  const a = classify(envelope([r])).rows[0];
  assert.equal(a.limits.native_fact_set_exhaustive, false); assert.equal(a.limits.fact_cap_reached_or_unknown, true);
});
test('fewer facts can be exhaustive while value strings remain clipped', () => {
  const a = classify(envelope([row('MISMATCH', [difference('class/InnerClasses', '[... [truncated]', '[]')])])).rows[0];
  assert.equal(a.limits.native_fact_set_exhaustive, true); assert.equal(a.limits.any_values_clipped, true);
});
test('identical clipped displays still retain the native mismatch', () => {
  const text = '["same displayed prefix"... [truncated]';
  const a = classify(envelope([row('MISMATCH', [difference('class/bootstrap-methods', text, text)])]));
  assert.equal(a.rows[0].status, 'MISMATCH'); assert.equal(a.rows[0].facts.length, 1);
});
test('unbound verifier cannot establish native cap completeness', () => {
  const e = envelope(); e.verifier_source_sha256 = H('f');
  assert.equal(classify(e).rows[0].limits.native_fact_set_exhaustive, false);
});
test('missing exact original differs from original-only unselected membership', () => {
  const r = row('ORIGINAL_MISSING', []); r.reason = 'no exact original entry'; r.original_sha256 = '';
  const a = classify(envelope([r]));
  assert.deepEqual(a.rows[0].categories, ['MISSING_EXACT_ORIGINAL']); assert.equal(a.original_only.verified, false);
});
test('report errors block selected scope even with individually matching rows', () => {
  const a = classify(envelope([row('MATCH', [])], ['synthetic duplicate archive entry']));
  assert.equal(a.disposition, 'OBSERVED_SELECTED_FAILURE'); assert.equal(a.report_errors[0].category, 'REPORT_ERROR');
  assert.equal(a.rows[0].acceptance_eligible, false);
});
test('zero-output report is failure and cannot imply successful compilation', () => {
  const a = classify(envelope([], ['no recompiled .class entries selected']));
  assert.equal(a.disposition, 'OBSERVED_SELECTED_FAILURE'); assert.equal(a.rows.length, 0);
});
test('counts, unknown statuses, duplicates and unknown policies quarantine', () => {
  const a = envelope(); a.report.selected = 4;
  assert.equal(classify(a).disposition, 'QUARANTINE');
  const b = envelope(); b.report.policy = 'future'; assert.equal(classify(b).disposition, 'QUARANTINE');
  const c = envelope([row(), row()]); assert.equal(classify(c).disposition, 'QUARANTINE');
});
test('malformed saved rows quarantine without treating them as observations', () => {
  const a = envelope(); a.report.results = [null];
  assert.equal(classify(a).disposition, 'QUARANTINE');
  const b = envelope(); b.report.results[0].differences = {};
  assert.equal(classify(b).disposition, 'QUARANTINE');
  const c = envelope(); c.report.results[0].status = '__proto__';
  assert.equal(classify(c).disposition, 'QUARANTINE');
});
test('unsafe grouping cannot collapse owners or overload descriptors', () => {
  const a = envelope(); const b = envelope(); b.report.results[0].entry = 'synthetic/B.class';
  const c = envelope([row('MISMATCH', [difference('method/["m","(I)V"]/declaration')])]);
  const sigs = [a, b, c].map(e => classify(e).rows[0].exact_signature);
  assert.equal(new Set(sigs).size, 3);
});
test('truncated strings and different report pointers never deduplicate', () => {
  const e = envelope([row('MISMATCH', [difference('class/InnerClasses', '[... [truncated]', '[]')])]);
  const a = classify(e).rows[0].exact_signature;
  const f = structuredClone(e); f.artifact.sha256 = H('f');
  assert.notEqual(a, classify(f).rows[0].exact_signature);
});
test('stable serialization is deterministic and broad family is dashboard-only', () => {
  assert.deepEqual(classify(envelope()), classify(envelope()));
  assert.match(classify(envelope()).rows[0].family_key, /dashboard-only/);
});
test('Windows javac paths parse without dropping the drive or type location', () => {
  const a = classify(compilation('C:\\synthetic\\A.java:7: error: cannot find symbol\n  symbol: class X\n  location: package synthetic.missing\n1 error\n'));
  assert.equal(a.diagnostics[0].source_path, 'C:\\synthetic\\A.java');
  assert.equal(a.diagnostics[0].category, 'MISSING_TYPE_REFERENCE');
  assert.equal(a.diagnostics[0].descriptor, null);
});
test('explicit absent classfile is dependency evidence but absent method is not', () => {
  const a = classify(compilation('C:\\synthetic\\A.java:9: error: cannot access B\n  class file for synthetic.dep.B not found\nC:\\synthetic\\A.java:10: error: cannot find symbol\n  symbol: method run()\n  location: class A\n2 errors\n'));
  assert.equal(a.diagnostics[0].category, 'MISSING_DEPENDENCY_CLASSFILE'); assert.equal(a.diagnostics[0].missing_class, 'synthetic.dep.B');
  assert.equal(a.diagnostics[1].category, 'UNRESOLVED_SYMBOL');
});
test('missing packages, collisions and type errors remain distinct', () => {
  const a = classify(compilation('/synthetic/A.java:1: error: package synthetic.dep does not exist\n/synthetic/A.java:2: error: class A is already defined\n/synthetic/A.java:3: error: incompatible types: int cannot be converted to boolean\n3 errors\n'));
  assert.deepEqual(a.diagnostics.map(x => x.category), ['MISSING_PACKAGE_REFERENCE', 'DECLARATION_COLLISION', 'SOURCE_TYPE_OR_OVERRIDE_ERROR']);
});
test('compiler cap, localized and global errors remain honest incomplete metadata', () => {
  const a = classify(compilation('only showing the first 100 errors, of 900 total; use -Xmaxerrs\n'));
  assert.equal(a.limits.compiler_reported_cap, true); assert.equal(a.limits.diagnostic_inventory_exhaustive, false);
  const b = classify(compilation('javac: Fehler: Datei nicht gefunden\n'));
  assert.ok(b.unparsed_stderr); assert.equal(b.disposition, 'OBSERVED_COMPILER_FAILURE');
});
test('helper failure, failed target compiler and unknown exit stay separate', () => {
  assert.equal(classify(compilation('', { phase: 'helper_compile' })).phase, 'helper_compile');
  assert.equal(classify(compilation('', { exit_code: null })).disposition, 'COMPILER_EXIT_UNKNOWN');
  assert.equal(classify(compilation('', { exit_code: 0 })).acceptance_eligible, false);
});
test('source locations and different symbols cannot collapse compiler diagnostics', () => {
  const a = classify(compilation('/synthetic/A.java:1: error: cannot find symbol\n  symbol: class X\n  location: package a\n/synthetic/B.java:1: error: cannot find symbol\n  symbol: class X\n  location: package b\n2 errors\n'));
  assert.notEqual(a.diagnostics[0].exact_signature, a.diagnostics[1].exact_signature);
});
test('contradictory successful exit and source error diagnostics quarantine', () => {
  const a = classify(compilation('/synthetic/A.java:1: error: cannot find symbol\n  symbol: class X\n1 error\n', { exit_code: 0 }));
  assert.equal(a.disposition, 'QUARANTINE');
});
test('contract local references resolve and new synthetic CLI example classifies', () => {
  const contract = JSON.parse(readFileSync(new URL('./contract.schema.json', import.meta.url), 'utf8'));
  function visit(x) {
    if (!x || typeof x !== 'object') return;
    if (x.$ref) {
      assert.match(x.$ref, /^#\/\$defs\//);
      assert.ok(contract.$defs[x.$ref.slice('#/$defs/'.length)], x.$ref);
    }
    for (const value of Object.values(x)) visit(value);
  }
  visit(contract);
  const input = JSON.parse(readFileSync(new URL('./synthetic-input.json', import.meta.url), 'utf8'));
  const output = classify(input);
  assert.deepEqual(output.integrity_issues, []);
  assert.deepEqual(output.rows[0].categories, ['METHOD_FRAME']);
});
