/* New synthetic metadata only. No imports of repository tools or target inputs. */
'use strict';
const assert = require('node:assert/strict');
const { digest, validatePlan, summarizeReceipt } = require('./receipt-contract.cjs');
const hash = letter => letter.repeat(64);
const ref = { path: 'synthetic/evidence.json', sha256: hash('a'), bytes: 123 };
const plan = {
  schema: 'integration-plan-prototype-v1', originalArchiveSha256: hash('a'), universeMapSha256: hash('b'),
  tools: { compilerSha256: hash('c'), jdkImageSha256: hash('d'), verifierSha256: hash('e'), release: 17,
    policy: 'resolved-class-structure-v1', adapters: [{ toolSha256: hash('a'), specSha256: hash('b') }] },
  flags: ['-proc:none', '-implicit:none', '-g:none'],
  units: [
    { owner: 'example/Outer', sourcePath: 'example/Outer.java', selectedSourceSha256: hash('a'),
      compiledSourceSha256: hash('a'), expectedEntries: ['example/Outer.class', 'example/Outer$Inner.class'], closureEvidence: ref },
    { owner: 'example/Second', sourcePath: 'example/Second.java', selectedSourceSha256: hash('b'),
      compiledSourceSha256: hash('b'), expectedEntries: ['example/Second.class'], closureEvidence: ref },
  ],
  dependencies: [{ id: 'external-api', kind: 'upstream', sha256: hash('c'), entries: ['library/Api.class'] }],
};
const run = {
  schema: 'integration-receipt-prototype-v1', planSha256: digest(plan), execution: 'fresh_compile',
  cacheState: 'fresh_artifacts_os_cache_unknown', elapsedSeconds: 10, compileExit: 0, strictExit: 0,
  inputReadback: true, outputReadback: true, receiptPins: [ref],
  emittedEntries: ['example/Outer.class', 'example/Outer$Inner.class', 'example/Second.class'],
  strict: { policy: plan.tools.policy, verifierSha256: plan.tools.verifierSha256, selectedScopeMatches: true,
    rows: [
      { entry: 'example/Outer.class', status: 'MATCH', pipeline: 'adapted' },
      { entry: 'example/Outer$Inner.class', status: 'MATCH', pipeline: 'ordinary' },
      { entry: 'example/Second.class', status: 'MATCH', pipeline: 'ordinary' },
    ] },
};
const copy = x => JSON.parse(JSON.stringify(x));
const results = [];
function test(name, body) { body(); results.push({ name, passed: true }); }
function rejectedPlan(name, edit) { test(name, () => { const p = copy(plan); edit(p); assert.throws(() => validatePlan(p)); }); }
function zero(name, edit, status) { test(name, () => {
  const r = copy(run); edit(r); const summary = summarizeReceipt(plan, r);
  assert.equal(summary.status, status); assert.equal(summary.freshlyConfirmedCompleteUnits, 0);
  assert.equal(summary.freshCompleteUnitsPerSecond, 0);
}); }
test('two complete units, never three class rows', () => {
  const x = summarizeReceipt(plan, run);
  assert.equal(x.freshlyConfirmedCompleteUnits, 2); assert.equal(x.observedMatchRows, 3);
  assert.equal(x.freshCompleteUnitsPerSecond, 0.2);
  assert.deepEqual(x.freshCompleteUnitPartitions, { ordinary: 1, adapted: 0, mixed: 1 });
});
zero('failed compiler retains matching fragments without fresh units', r => { r.compileExit = 1; }, 'COMPILER_FAILED');
zero('missing nested output blocks whole scope', r => { r.emittedEntries.splice(1, 1); }, 'INVENTORY_MISMATCH');
zero('unexpected output blocks whole scope', r => { r.emittedEntries.push('example/Unknown.class'); }, 'INVENTORY_MISMATCH');
zero('one mismatch blocks scope despite sibling matches', r => { r.strict.rows[0].status = 'MISMATCH'; }, 'STRICT_FAILED');
zero('unresolved row blocks scope', r => { r.strict.rows[0].status = 'UNRESOLVED'; }, 'STRICT_FAILED');
zero('failed selected gate blocks scope', r => { r.strictExit = 1; r.strict.selectedScopeMatches = false; }, 'STRICT_FAILED');
zero('missing selected row blocks scope', r => { r.strict.rows.pop(); }, 'STRICT_FAILED');
zero('missing readback blocks fresh units', r => { r.outputReadback = false; }, 'READBACK_INCOMPLETE');
test('warm proof reuse has no fresh throughput', () => {
  const r = copy(run); r.execution = 'proof_reuse'; r.cacheState = 'warm_proof_cache';
  const x = summarizeReceipt(plan, r); assert.equal(x.reusedCompleteUnitReceipts, 2);
  assert.equal(x.freshCompleteUnitsPerSecond, 0); assert.equal(x.freshlyConfirmedCompleteUnits, 0);
});
test('warm input recompile remains fresh and baseline gains remain separate', () => {
  const r = copy(run); r.cacheState = 'warm_inputs_fresh_outputs';
  const x = summarizeReceipt(plan, r, [plan.units[0].owner + '@' + plan.units[0].selectedSourceSha256]);
  assert.equal(x.freshlyConfirmedCompleteUnits, 2); assert.equal(x.newlyConfirmedSourceVersions, 1);
});
rejectedPlan('source version conflict', p => { p.units.push(copy(p.units[0])); });
rejectedPlan('case folded source collision', p => { p.units[1].sourcePath = 'EXAMPLE/OUTER.java'; });
rejectedPlan('source/compiler byte drift needs bridge', p => { p.units[0].compiledSourceSha256 = hash('f'); });
test('explicit differing source/compiler bridge permitted', () => {
  const p = copy(plan); p.units[0].compiledSourceSha256 = hash('f'); p.units[0].bridgeEvidence = ref;
  validatePlan(p);
});
rejectedPlan('target implementation cannot hide in dependency classpath', p => { p.dependencies[0].entries.push('example/Outer.class'); });
rejectedPlan('parent escaping source path', p => { p.units[0].sourcePath = '../example/Outer.java'; });
rejectedPlan('missing physical closure witness', p => { delete p.units[0].closureEvidence; });
rejectedPlan('annotation processor flag missing', p => { p.flags = ['-implicit:none']; });
rejectedPlan('oracle policy drift', p => { p.tools.policy = 'ignore-records'; });
test('changed compiler cache key cannot consume old receipt', () => {
  const p = copy(plan); p.tools.compilerSha256 = hash('f'); assert.throws(() => summarizeReceipt(p, run));
});
test('changed adapter order changes plan identity', () => {
  const p = copy(plan); p.tools.adapters.push({ toolSha256: hash('c'), specSha256: hash('d') });
  const a = digest(p); p.tools.adapters.reverse(); assert.notEqual(a, digest(p));
});
test('canonical object key order is stable', () => { assert.equal(digest({ a: 1, b: 2 }), digest({ b: 2, a: 1 })); });
test('zero elapsed measurement rejected', () => { const r = copy(run); r.elapsedSeconds = 0; assert.throws(() => summarizeReceipt(plan, r)); });
test('duplicate strict class observation rejected', () => {
  const r = copy(run); r.strict.rows.push(copy(r.strict.rows[0])); assert.throws(() => summarizeReceipt(plan, r));
});
console.log(JSON.stringify({
  schema: 'integration-roadmap-synthetic-tests-v1', runtime: process.version,
  testsPassed: results.length, testsFailed: 0, results,
  sample: summarizeReceipt(plan, run),
  syntheticElapsedSecondsIsInventedForArithmeticTest: true,
  clientSourcesRead: 0, clientCompilersRun: 0, strictOraclesRun: 0, historicalWorkflowsRun: 0,
  targetClassesExecuted: 0, performanceBenchmarkPerformed: false,
}, null, 2));
