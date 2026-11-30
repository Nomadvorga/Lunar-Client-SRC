'use strict';

const test = require('node:test');
const assert = require('node:assert/strict');
const {parse} = require('./strict-json.cjs');
const {
  DEFAULTS,
  TOOL_NAMES,
  EVENT_CASE_NAMES,
  validateConfig,
  makePlannerWorkload,
  makeOrderWorkload,
  makeStrictJsonWorkload,
  makeEventCase,
  evaluateEventCase,
  runEventBenchmark,
  runBenchmark,
  detectJdkVersion,
  parseArgs,
} = require('./throughput-bench.cjs');

const tiny = Object.freeze({units:4, instructionsPerClass:2, jsonRecords:13, orderBlocks:3, iterations:2});

test('synthetic workload generation is byte-for-byte deterministic and never claims target execution', () => {
  const first = makePlannerWorkload(validateConfig(tiny));
  const second = makePlannerWorkload(validateConfig(tiny));
  assert.deepEqual(first, second);
  assert.equal(first.data.graph_snapshots.targetClassesLoadedOrExecuted, false);
  assert.equal(first.manifest.label, 'synthetic-throughput-benchmark');
  assert.equal(first.metadata.source_units, tiny.units);
  assert.equal(first.metadata.synthetic_instructions, tiny.units * (tiny.instructionsPerClass + 1));

  const orderA = makeOrderWorkload(validateConfig(tiny));
  const orderB = makeOrderWorkload(validateConfig(tiny));
  assert.deepEqual(orderA, orderB);
  assert.deepEqual(orderA.order, [...orderA.blocks].reverse());

  const jsonA = makeStrictJsonWorkload(validateConfig(tiny));
  const jsonB = makeStrictJsonWorkload(validateConfig(tiny));
  assert.deepEqual(jsonA, jsonB);
  assert.equal(parse(jsonA.input).rows.length, tiny.jsonRecords);
});

test('configuration is bounded and CLI options map deterministically', () => {
  assert.deepEqual(validateConfig(), DEFAULTS);
  assert.throws(() => validateConfig({...tiny, units:0}), /positive integer/);
  assert.throws(() => validateConfig({...tiny, orderBlocks:7}), /2 through 6/);
  assert.throws(() => validateConfig({...tiny, instructionsPerClass:-1}), /non-negative/);
  assert.throws(() => validateConfig({...tiny, iterations:101}), /safety bounds/);
  assert.deepEqual(parseArgs(['--units','5','--instructions-per-class','3','--json-records','8',
    '--order-blocks','2','--iterations','1']).config,
  {units:5, instructionsPerClass:3, jsonRecords:8, orderBlocks:2, iterations:1});
  assert.equal(parseArgs(['--help']).help, true);
  assert.throws(() => parseArgs(['--not-an-option','2']), /Unknown option/);
});

test('benchmark report measures all three tools with repeatable output digests and labels scope', () => {
  const report = runBenchmark(tiny, {includeEnvironment:false});
  assert.equal(report.result_kind, 'SYNTHETIC_ONLY_NOT_CAMPAIGN_RESULT');
  assert.equal(report.campaign_result, false);
  assert.deepEqual(report.safety, {lunar_classes_loaded_or_executed:false, java_classes_executed:false,
    compiler_invocations:0, oracle_invocations:0});
  assert.deepEqual(Object.keys(report.measurements).sort(), [...TOOL_NAMES].sort());
  for (const tool of TOOL_NAMES) {
    const measurement = report.measurements[tool];
    assert.match(measurement.input_sha256, /^[a-f0-9]{64}$/);
    assert.match(measurement.output_sha256, /^[a-f0-9]{64}$/);
    assert.equal(measurement.cold.output_sha256, measurement.output_sha256);
    assert.equal(measurement.warm.length, tiny.iterations);
    for (const sample of [measurement.cold, ...measurement.warm]) {
      assert.ok(Number.isFinite(sample.wall_ms) && sample.wall_ms >= 0);
      assert.ok(Number.isFinite(sample.cpu_user_ms) && sample.cpu_user_ms >= 0);
      assert.ok(Number.isFinite(sample.cpu_system_ms) && sample.cpu_system_ms >= 0);
      assert.equal(sample.output_sha256, measurement.output_sha256);
      assert.equal(sample.process_peak_rss === null || Number.isFinite(sample.process_peak_rss.value), true);
    }
  }
  assert.match(report.cache_conditions.cold, /fresh Node process/);
  assert.match(report.cache_conditions.warm, /priming operation/);
  assert.match(report.cache_conditions.filesystem_cache, /not controlled/);
});

test('JDK version probing is informational and injectable without requiring a JDK', () => {
  assert.deepEqual(detectJdkVersion(() => ({status:0, stdout:'', stderr:'openjdk version "21.0.1"\n'})),
    {available:true, version:'openjdk version "21.0.1"', command:'java -version', classes_executed:false});
  const unavailable = detectJdkVersion(() => ({status:1, stdout:'', stderr:'java unavailable'}));
  assert.equal(unavailable.available, false);
  assert.equal(unavailable.version, null);
});

test('event-candidate fixtures cover every non-ready planning outcome with invariant decisions', () => {
  const names = new Set(EVENT_CASE_NAMES);
  for (const required of [
    'successful-unchanged-source',
    'compiler-failure',
    'strict-mismatch',
    'unsupported-metadata',
    'blocked-superclass',
    'blocked-interface',
    'missing-superclass',
    'missing-interface',
    'incomplete-nested-owner-closure',
    'unavailable-dependency-supplier',
    'dependents-blocked-by-failed-owner',
  ]) assert.equal(names.has(required), true, `missing event case ${required}`);
  const config = {...tiny, iterations:1};
  for (const name of EVENT_CASE_NAMES) {
    const firstFixture = makeEventCase(name, config);
    const secondFixture = makeEventCase(name, config);
    assert.deepEqual(firstFixture, secondFixture, `${name} fixture is not deterministic`);
    const first = evaluateEventCase(name, firstFixture);
    const second = evaluateEventCase(name, secondFixture);
    assert.deepEqual(first.decision, second.decision, `${name} decision changed`);
    assert.deepEqual(first.digestBytes, second.digestBytes, `${name} decision bytes changed`);
  }
});

test('event benchmark reports per-case latency/throughput and aggregate decision digest', () => {
  const report = runEventBenchmark({...tiny, iterations:1});
  assert.equal(report.result_kind, 'SYNTHETIC_EVENT_CASES_NOT_CAMPAIGN_RESULTS');
  assert.equal(report.campaign_result, false);
  assert.match(report.measured_path, /full planner\.analyze/);
  assert.equal(report.case_count, EVENT_CASE_NAMES.length);
  assert.equal(report.correctness_invariant, true);
  assert.equal(report.aggregate.all_decisions_and_digests_stable, true);
  assert.match(report.aggregate.decision_digest_manifest_sha256, /^[a-f0-9]{64}$/);
  for (const name of EVENT_CASE_NAMES) {
    const row = report.cases[name];
    assert.equal(row.evidence_source, 'synthetic-isolated-in-memory-fixture');
    assert.equal(row.correctness_invariant, true);
    assert.match(row.input_sha256, /^[a-f0-9]{64}$/);
    assert.equal(row.decision_sha256, report.aggregate.decision_digests[name]);
    for (const sample of [row.cold, ...row.warm]) {
      assert.ok(Number.isFinite(sample.wall_ms) && sample.wall_ms >= 0);
      assert.ok(Number.isFinite(sample.cpu_user_ms) && sample.cpu_user_ms >= 0);
      assert.ok(Number.isFinite(sample.cpu_system_ms) && sample.cpu_system_ms >= 0);
      assert.ok(sample.cases_per_second === null || sample.cases_per_second > 0);
      assert.equal(sample.decision_sha256, row.decision_sha256);
    }
  }
  assert.equal(report.evidence_scope.saved_historical_evidence.status, 'NOT_CONSUMED');
});
