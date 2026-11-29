/* PROTOTYPE: metadata accounting only; no file verification, parsing or execution. */
'use strict';
const crypto = require('node:crypto');
const assert = (ok, message) => { if (!ok) throw new Error(message); };
const sha = value => typeof value === 'string' && /^[a-f0-9]{64}$/.test(value);
const unique = values => new Set(values).size === values.length;
const sameSet = (a, b) => a.length === b.length && a.every(x => b.includes(x));
function canonical(value) {
  if (Array.isArray(value)) return '[' + value.map(canonical).join(',') + ']';
  if (value && typeof value === 'object') return '{' + Object.keys(value).sort()
    .map(key => JSON.stringify(key) + ':' + canonical(value[key])).join(',') + '}';
  return JSON.stringify(value);
}
function digest(value) { return crypto.createHash('sha256').update(canonical(value)).digest('hex'); }
function portable(value) {
  return typeof value === 'string' && value.length > 0 && !/[\\:\u0000]/.test(value)
    && !value.startsWith('/') && value.split('/').every(x => x && x !== '.' && x !== '..');
}
function pin(value) {
  return value && portable(value.path) && sha(value.sha256)
    && Number.isSafeInteger(value.bytes) && value.bytes >= 0;
}
function validatePlan(plan) {
  assert(plan.schema === 'integration-plan-prototype-v1', 'plan schema');
  assert(sha(plan.originalArchiveSha256) && sha(plan.universeMapSha256), 'universe pins');
  assert(plan.tools && sha(plan.tools.compilerSha256) && sha(plan.tools.jdkImageSha256)
    && sha(plan.tools.verifierSha256), 'compiler/platform/verifier pins');
  assert(Number.isSafeInteger(plan.tools.release) && plan.tools.release >= 7, 'release');
  assert(plan.tools.policy === 'resolved-class-structure-v1', 'frozen policy');
  assert(Array.isArray(plan.tools.adapters) && plan.tools.adapters.every(x =>
    sha(x.toolSha256) && sha(x.specSha256)), 'ordered adapter pins');
  assert(Array.isArray(plan.flags) && plan.flags.includes('-proc:none')
    && plan.flags.includes('-implicit:none'), 'explicit compiler safety flags');
  assert(Array.isArray(plan.units) && plan.units.length > 0, 'explicit units');
  assert(unique(plan.units.map(x => x.owner)), 'one source version per lexical owner');
  assert(unique(plan.units.map(x => x.sourcePath.toLowerCase())), 'source path collision');
  const expected = [];
  for (const unit of plan.units) {
    assert(portable(unit.owner) && portable(unit.sourcePath) && unit.sourcePath.endsWith('.java'), 'unit identity/path');
    assert(sha(unit.selectedSourceSha256) && sha(unit.compiledSourceSha256), 'source byte pins');
    assert(unit.selectedSourceSha256 === unit.compiledSourceSha256 || pin(unit.bridgeEvidence), 'source/compiler bridge');
    assert(Array.isArray(unit.expectedEntries) && unit.expectedEntries.length > 0
      && unique(unit.expectedEntries) && unit.expectedEntries.every(x => portable(x) && x.endsWith('.class')), 'physical closure inventory');
    assert(pin(unit.closureEvidence), 'closure witness');
    expected.push(...unit.expectedEntries);
  }
  assert(unique(expected), 'overlapping physical source ownership');
  assert(Array.isArray(plan.dependencies) && unique(plan.dependencies.map(x => x.id)), 'ordered dependency list');
  for (const dep of plan.dependencies) {
    assert(typeof dep.id === 'string' && dep.id.length > 0 && sha(dep.sha256), 'dependency pins');
    assert(['upstream', 'target_lookup', 'built_unit'].includes(dep.kind), 'dependency boundary role');
    assert(Array.isArray(dep.entries) && unique(dep.entries) && dep.entries.every(portable), 'dependency owner inventory');
    assert(!dep.entries.some(x => expected.includes(x)), 'selected implementation in dependency lookup');
  }
  return { planSha256: digest(plan), expectedEntries: expected };
}
function summarizeReceipt(plan, run, alreadyConfirmedUnitKeys = []) {
  const valid = validatePlan(plan);
  assert(run.schema === 'integration-receipt-prototype-v1', 'receipt schema');
  assert(run.planSha256 === valid.planSha256, 'run input contract drift');
  assert(['fresh_compile', 'proof_reuse'].includes(run.execution), 'execution kind');
  assert(['fresh_artifacts_os_cache_unknown', 'warm_inputs_fresh_outputs', 'warm_proof_cache'].includes(run.cacheState), 'cache state');
  assert(run.execution !== 'proof_reuse' || run.cacheState === 'warm_proof_cache', 'reuse label');
  assert(run.execution !== 'fresh_compile' || run.cacheState !== 'warm_proof_cache', 'fresh label');
  assert(typeof run.elapsedSeconds === 'number' && Number.isFinite(run.elapsedSeconds)
    && run.elapsedSeconds > 0, 'positive measured elapsed interval required');
  assert(Array.isArray(run.receiptPins) && run.receiptPins.length > 0 && run.receiptPins.every(pin), 'native receipt references');
  assert(Number.isSafeInteger(run.compileExit) && Number.isSafeInteger(run.strictExit), 'numeric exits');
  assert(Array.isArray(run.emittedEntries) && unique(run.emittedEntries) && run.emittedEntries.every(portable), 'complete emission metadata');
  assert(run.strict && run.strict.policy === plan.tools.policy
    && run.strict.verifierSha256 === plan.tools.verifierSha256, 'strict tool/policy drift');
  assert(Array.isArray(run.strict.rows) && unique(run.strict.rows.map(x => x.entry)), 'unique strict observations');
  assert(run.strict.rows.every(x => portable(x.entry) && ['MATCH', 'MISMATCH', 'UNRESOLVED'].includes(x.status)
    && ['ordinary', 'adapted'].includes(x.pipeline)), 'strict observation shape');
  assert(Array.isArray(alreadyConfirmedUnitKeys) && unique(alreadyConfirmedUnitKeys), 'baseline unit keys');
  let status = 'QUALIFIED_METADATA';
  if (run.compileExit !== 0) status = 'COMPILER_FAILED';
  else if (!sameSet(valid.expectedEntries, run.emittedEntries)) status = 'INVENTORY_MISMATCH';
  else if (run.strictExit !== 0 || run.strict.selectedScopeMatches !== true
    || !sameSet(run.strict.rows.map(x => x.entry), valid.expectedEntries)
    || run.strict.rows.some(x => x.status !== 'MATCH')) status = 'STRICT_FAILED';
  else if (run.inputReadback !== true || run.outputReadback !== true) status = 'READBACK_INCOMPLETE';
  const qualified = status === 'QUALIFIED_METADATA' ? plan.units : [];
  const key = unit => unit.owner + '@' + unit.selectedSourceSha256;
  const fresh = run.execution === 'fresh_compile' ? qualified : [];
  const partitions = { ordinary: 0, adapted: 0, mixed: 0 };
  for (const unit of fresh) {
    const roles = new Set(run.strict.rows.filter(x => unit.expectedEntries.includes(x.entry)).map(x => x.pipeline));
    partitions[roles.size > 1 ? 'mixed' : roles.values().next().value]++;
  }
  return {
    basis: 'UNTRUSTED_METADATA_CONTRACT_ONLY', status,
    plannedUnits: plan.units.length, observedMatchRows: run.strict.rows.filter(x => x.status === 'MATCH').length,
    qualifiedRecordedUnits: qualified.length, freshlyConfirmedCompleteUnits: fresh.length,
    newlyConfirmedSourceVersions: fresh.filter(x => !alreadyConfirmedUnitKeys.includes(key(x))).length,
    reusedCompleteUnitReceipts: run.execution === 'proof_reuse' ? qualified.length : 0,
    freshCompleteUnitPartitions: partitions,
    freshCompleteUnitsPerSecond: fresh.length / run.elapsedSeconds,
    elapsedSeconds: run.elapsedSeconds,
    actualByteVerificationPerformed: false, targetExecutionPerformed: false,
  };
}
module.exports = { digest, validatePlan, summarizeReceipt };
