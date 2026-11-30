'use strict';

// Synthetic-only microbenchmark. It generates metadata in memory and never
// compiles, loads, or executes target classes.
const crypto = require('node:crypto');
const {spawnSync} = require('node:child_process');

const DEFAULTS = Object.freeze({
  units: 128,
  instructionsPerClass: 8,
  jsonRecords: 2000,
  orderBlocks: 6,
  iterations: 5,
});
const TOOL_NAMES = Object.freeze(['strict-json', 'planner', 'source-order']);
const EVENT_CASE_NAMES = Object.freeze([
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
]);
const sha256 = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const jsonBytes = value => Buffer.from(JSON.stringify(value));

function validateConfig(input = {}) {
  const config = {...DEFAULTS, ...input};
  const positive = ['units', 'jsonRecords', 'iterations'];
  for (const key of positive) {
    if (!Number.isSafeInteger(config[key]) || config[key] < 1) throw Error(`${key} must be a positive integer`);
  }
  if (!Number.isSafeInteger(config.instructionsPerClass) || config.instructionsPerClass < 0) {
    throw Error('instructionsPerClass must be a non-negative integer');
  }
  if (!Number.isSafeInteger(config.orderBlocks) || config.orderBlocks < 2 || config.orderBlocks > 6) {
    throw Error('orderBlocks must be an integer from 2 through 6');
  }
  if (config.units > 4096 || config.units * (config.instructionsPerClass + 1) > 4_000_000) {
    throw Error('Planner workload exceeds its synthetic safety bounds');
  }
  if (config.iterations > 100 || config.jsonRecords > 1_000_000) throw Error('Workload exceeds benchmark safety bounds');
  return config;
}

function ownerName(index) {
  return `synthetic/Owner${String(index).padStart(5, '0')}`;
}

function makePlannerWorkload(config) {
  const owners = Array.from({length:config.units}, (_, index) => ownerName(index));
  const expectedEntries = owners.map(owner => `${owner}.class`);
  const originalJarSha = sha256(Buffer.from('synthetic-original-archive-v1'));
  const hashes = new Map(expectedEntries.map((entry, index) => [entry, {
    original:sha256(Buffer.from(`synthetic-original:${index}:${entry}`)),
    candidate:sha256(Buffer.from(`synthetic-candidate:${index}:${entry}`)),
  }]));
  const results = expectedEntries.map(entry => ({
    entry,
    status:'MATCH',
    original_sha256:hashes.get(entry).original,
    recompiled_sha256:hashes.get(entry).candidate,
    differences:[],
  }));
  const report = {
    tool:'RecoveredClassVerifier',
    policy:'resolved-class-structure-v1',
    scope:'exact relative .class entries present in recompiled directory; no multi-release overlay',
    target_classes_loaded_or_executed:false,
    whole_original_jar_proven:false,
    original_jar_sha256:originalJarSha,
    original_class_entries:expectedEntries.length,
    results,
    errors:[],
    limits:['Synthetic benchmark fixture; not a campaign result.'],
    selected:expectedEntries.length,
    matched:expectedEntries.length,
    mismatched:0,
    unresolved:0,
    original_missing:0,
    selected_scope_matches:true,
  };
  const snapshots = expectedEntries.map((entry, index) => {
    const name = entry.slice(0, -6);
    const next = owners.length > 1 ? owners[(index + 1) % owners.length] : name;
    const snapshot = {
      name,
      version:61,
      access:1,
      super:'java/lang/Object',
      signature:null,
      interfaces:owners.length > 1 ? [next] : [],
      nestHost:null,
      nestMembers:[],
      innerClasses:[],
      recordComponents:[],
      fields:[],
      methods:[{
        name:'syntheticWork',
        descriptor:'()V',
        signature:null,
        exceptions:[],
        instructions:[...Array.from({length:config.instructionsPerClass}, () => [0]), [177]],
      }],
    };
    return {
      entry,
      originalSha256:hashes.get(entry).original,
      candidateSha256:hashes.get(entry).candidate,
      originalSnapshot:snapshot,
      candidateSnapshot:JSON.parse(JSON.stringify(snapshot)),
    };
  });
  const manifest = {
    schema:'source-recovery-plan-input-v1',
    label:'synthetic-throughput-benchmark',
    original_jar_sha256:originalJarSha,
    evidence:{},
  };
  const data = {
    compilation_inputs:{
      sourceUnits:owners,
      sources:owners.map(owner => ({path:`synthetic-sources/${owner}.java`, sha256:sha256(Buffer.from(`synthetic-source:${owner}`))})),
      expectedEntries,
    },
    compilation:{
      exitCode:0,
      sourceUnitCount:owners.length,
      expectedEntries,
      emittedClassCount:expectedEntries.length,
      wholeScopePassed:true,
    },
    classification_report:report,
    graph_report:JSON.parse(JSON.stringify(report)),
    graph_snapshots:{targetClassesLoadedOrExecuted:false, allEmittedClasses:expectedEntries.length, results:snapshots},
  };
  const input = jsonBytes({manifest, data});
  return {
    manifest,
    data,
    input,
    metadata:{source_units:owners.length, class_entries:expectedEntries.length,
      dependency_edges:owners.length > 1 ? owners.length : 0,
      synthetic_instructions:owners.length * (config.instructionsPerClass + 1),
      input_bytes:input.length},
  };
}

function makeOrderWorkload(config) {
  const owner = 'synthetic/bench/OrderOwner';
  const blocks = Array.from({length:config.orderBlocks}, (_, index) => `Block${index}`);
  const lines = ['package synthetic.bench;', 'public class OrderOwner {'];
  for (const block of blocks) lines.push(`    public static class ${block} extends OrderOwner {`, '    }');
  lines.push('}');
  const input = Buffer.from(lines.join('\n')+'\n', 'ascii');
  return {owner, blocks, order:[...blocks].reverse(), input,
    metadata:{nested_blocks:blocks.length, input_bytes:input.length}};
}

function makeStrictJsonWorkload(config) {
  const rows = Array.from({length:config.jsonRecords}, (_, index) => ({
    id:index,
    owner:ownerName(index % config.units),
    status:index % 7 === 0 ? 'synthetic-mismatch' : 'synthetic-match',
    facts:[`fact-${index % 13}`, `value-${String(index).padStart(6, '0')}`],
  }));
  const input = jsonBytes({schema:'synthetic-strict-json-throughput-v1', rows});
  return {input, metadata:{records:rows.length, input_bytes:input.length}};
}

function makeWorkload(tool, config) {
  if (tool === 'planner') return makePlannerWorkload(config);
  if (tool === 'source-order') return makeOrderWorkload(config);
  if (tool === 'strict-json') return makeStrictJsonWorkload(config);
  throw Error(`Unknown benchmark tool: ${tool}`);
}

function clone(value) { return JSON.parse(JSON.stringify(value)); }

function setStrictResult(data, entry, status) {
  for (const report of [data.classification_report, data.graph_report]) {
    const row = report.results.find(result => result.entry === entry);
    if (!row) throw Error(`Synthetic event fixture omitted result ${entry}`);
    row.status = status;
    row.reason = status === 'UNRESOLVED' ? 'Synthetic unsupported metadata case.' : undefined;
    row.differences = status === 'MISMATCH'
      ? [{fact:'class/Record/components', original:'synthetic-original', recompiled:'synthetic-candidate'}]
      : [];
    const counts = {MATCH:0, MISMATCH:0, UNRESOLVED:0, ORIGINAL_MISSING:0};
    for (const result of report.results) counts[result.status]++;
    report.matched = counts.MATCH;
    report.mismatched = counts.MISMATCH;
    report.unresolved = counts.UNRESOLVED;
    report.original_missing = counts.ORIGINAL_MISSING;
    report.selected_scope_matches = counts.MATCH === report.selected && report.errors.length === 0;
  }
}

function makeNestedClosureFailure(config) {
  const fixture = makePlannerWorkload({...config, units:1});
  const data = clone(fixture.data), owner = data.compilation_inputs.sourceUnits[0];
  const entry = `${owner}$Nested.class`;
  data.compilation_inputs.expectedEntries = [entry];
  data.compilation.expectedEntries = [entry];
  data.classification_report.results = [data.classification_report.results[0]];
  data.graph_report.results = [data.graph_report.results[0]];
  data.graph_snapshots.results = [data.graph_snapshots.results[0]];
  for (const report of [data.classification_report, data.graph_report]) {
    report.results[0].entry = entry;
    report.selected = 1;
    report.matched = 1;
    report.mismatched = 0;
    report.unresolved = 0;
    report.original_missing = 0;
    report.selected_scope_matches = true;
  }
  data.graph_snapshots.allEmittedClasses = 1;
  data.graph_snapshots.results[0].entry = entry;
  const nestedName = entry.slice(0, -6);
  for (const side of ['originalSnapshot', 'candidateSnapshot']) {
    data.graph_snapshots.results[0][side].name = nestedName;
    data.graph_snapshots.results[0][side].interfaces = [];
  }
  return {manifest:fixture.manifest, data, input:jsonBytes({manifest:fixture.manifest, data}),
    metadata:{source_units:1, class_entries:1, input_bytes:0}};
}

function makeEventCase(name, rawConfig) {
  const config = validateConfig(rawConfig);
  if (!EVENT_CASE_NAMES.includes(name)) throw Error(`Unknown synthetic event case: ${name}`);
  const fixture = name === 'incomplete-nested-owner-closure'
    ? makeNestedClosureFailure(config)
    : (() => {
      const generated = makePlannerWorkload({...config, units:Math.max(2, config.units)});
      const data = clone(generated.data);
      for (const row of data.graph_snapshots.results) {
        for (const side of ['originalSnapshot', 'candidateSnapshot']) {
          row[side].super = 'java/lang/Object';
          row[side].interfaces = [];
        }
      }
      return {...generated, data, input:jsonBytes({manifest:generated.manifest, data})};
    })();
  const data = fixture.data;
  const owners = data.compilation_inputs.sourceUnits;
  const entries = data.compilation_inputs.expectedEntries;
  const failedOwner = owners[0], failedEntry = `${failedOwner}.class`;
  const dependentOwner = owners[1], dependentEntry = `${dependentOwner}.class`;
  const rowFor = owner => data.graph_snapshots.results.find(row => row.entry === `${owner}.class`);
  const connect = (from, to, kind) => {
    const row = rowFor(from);
    for (const side of ['originalSnapshot', 'candidateSnapshot']) {
      if (kind === 'super') row[side].super = to;
      else row[side].interfaces = [to];
    }
  };
  if (name === 'compiler-failure') {
    data.compilation.exitCode = 1;
    data.compilation.wholeScopePassed = false;
  } else if (name === 'strict-mismatch' || name === 'blocked-superclass'
    || name === 'blocked-interface' || name === 'dependents-blocked-by-failed-owner') {
    setStrictResult(data, failedEntry, 'MISMATCH');
    if (name === 'blocked-superclass') connect(dependentOwner, failedOwner, 'super');
    if (name === 'blocked-interface') connect(dependentOwner, failedOwner, 'interface');
    if (name === 'dependents-blocked-by-failed-owner') {
      for (let index=1; index<owners.length; index++) connect(owners[index], owners[index-1], 'super');
    }
  } else if (name === 'unsupported-metadata') {
    setStrictResult(data, failedEntry, 'UNRESOLVED');
  } else if (name === 'missing-superclass') {
    connect(dependentOwner, 'synthetic/providers/MissingSuperclass', 'super');
  } else if (name === 'missing-interface') {
    connect(dependentOwner, 'synthetic/providers/MissingInterface', 'interface');
  } else if (name === 'unavailable-dependency-supplier') {
    const row = rowFor(dependentOwner);
    for (const side of ['originalSnapshot', 'candidateSnapshot']) {
      row[side].fields = [{name:'providerValue', descriptor:'Lsynthetic/providers/UnavailableSupplier;', signature:null}];
    }
  }
  const workload = {...fixture, data, input:jsonBytes({manifest:fixture.manifest, data}),
    metadata:{...fixture.metadata,
      source_units:owners.length,
      class_entries:entries.length,
      dependency_edges:data.graph_snapshots.results.reduce((sum, row) => sum
        + (row.originalSnapshot.super !== 'java/lang/Object' ? 1 : 0)
        + row.originalSnapshot.interfaces.length, 0),
      input_bytes:0}};
  workload.metadata.input_bytes = workload.input.length;
  return workload;
}

function evaluateEventCase(name, fixture) {
  const {analyze} = require('./plan.cjs');
  try {
    const plan = analyze(fixture.manifest, fixture.data);
    const decision = {
      outcome:'PLANNED',
      proposed_source_units:plan.proposal.source_units,
      proposed_owners:plan.proposal.owners,
      blocked_owners:plan.proposal.blocked_units.map(row => row.owner),
      unavailable_dependencies:plan.dependency_graph.external_owners_without_abi_resolution.map(row => row.owner),
      strict_counts:plan.observations.strict_counts,
      dispatchable:plan.proposal.dispatchable,
    };
    const checks = {
      'successful-unchanged-source':() => decision.proposed_source_units === fixture.metadata.source_units,
      'compiler-failure':() => decision.proposed_source_units === 0,
      'strict-mismatch':() => decision.blocked_owners.includes(fixture.data.compilation_inputs.sourceUnits[0]),
      'unsupported-metadata':() => decision.strict_counts.UNRESOLVED === 1,
      'blocked-superclass':() => decision.blocked_owners.includes(fixture.data.compilation_inputs.sourceUnits[1]),
      'blocked-interface':() => decision.blocked_owners.includes(fixture.data.compilation_inputs.sourceUnits[1]),
      'missing-superclass':() => decision.unavailable_dependencies.includes('synthetic/providers/MissingSuperclass'),
      'missing-interface':() => decision.unavailable_dependencies.includes('synthetic/providers/MissingInterface'),
      'unavailable-dependency-supplier':() => decision.unavailable_dependencies.includes('synthetic/providers/UnavailableSupplier'),
      'dependents-blocked-by-failed-owner':() => decision.proposed_source_units === 0,
    };
    if (name === 'incomplete-nested-owner-closure') throw Error('Expected incomplete nested-owner closure to be rejected');
    if (!checks[name]()) throw Error(`Synthetic ${name} correctness decision failed`);
    return {decision, digestBytes:Buffer.from(JSON.stringify(plan, null, 2)+'\n')};
  } catch (error) {
    if (name !== 'incomplete-nested-owner-closure' || !/Source unit omits its outer class/.test(error.message)) throw error;
    const decision = {outcome:'REJECTED', reason:error.message};
    return {decision, digestBytes:Buffer.from(JSON.stringify(decision, null, 2)+'\n')};
  }
}

function timeEventSample(name, fixture, mode) {
  const cpuBefore = process.cpuUsage();
  const start = process.hrtime.bigint();
  const result = evaluateEventCase(name, fixture);
  const wallMs = Number(process.hrtime.bigint() - start) / 1e6;
  const cpu = process.cpuUsage(cpuBefore);
  return {mode, wall_ms:wallMs, cpu_user_ms:cpu.user/1000, cpu_system_ms:cpu.system/1000,
    process_peak_rss:peakRss(), decision_sha256:sha256(result.digestBytes), decision:result.decision};
}

function runEventWorker(name, rawConfig) {
  const config = validateConfig(rawConfig), fixture = makeEventCase(name, config);
  const inputSha = sha256(jsonBytes({manifest:fixture.manifest, data:fixture.data}));
  const cold = timeEventSample(name, fixture, 'cold-process-module-load-plus-first-planning');
  const warm = [];
  for (let index=0; index<config.iterations; index++) {
    warm.push(timeEventSample(name, fixture, `warm-iteration-${index+1}`));
  }
  if (warm.some(sample => sample.decision_sha256 !== cold.decision_sha256
    || JSON.stringify(sample.decision) !== JSON.stringify(cold.decision))) {
    throw Error(`${name} planner decision or digest changed across cold/warm runs`);
  }
  const seconds = cold.wall_ms / 1000;
  return {
    case_name:name,
    result_kind:'SYNTHETIC_EVENT_CANDIDATE_NOT_CAMPAIGN_RESULT',
    evidence_source:'synthetic-isolated-in-memory-fixture',
    campaign_result:false,
    correctness_invariant:true,
    input_sha256:inputSha,
    decision_sha256:cold.decision_sha256,
    workload:fixture.metadata,
    cold:{...cold, cases_per_second:seconds > 0 ? 1/seconds : null,
      source_units_per_second:seconds > 0 ? fixture.metadata.source_units/seconds : null},
    warm:warm.map(sample => ({...sample,
      cases_per_second:sample.wall_ms > 0 ? 1000/sample.wall_ms : null,
      source_units_per_second:sample.wall_ms > 0 ? fixture.metadata.source_units*1000/sample.wall_ms : null})),
  };
}

function spawnWorker(workerArgs) {
  const child = spawnSync(process.execPath, [__filename, ...workerArgs], {
    encoding:'utf8', timeout:120000, maxBuffer:8*1024*1024, windowsHide:true,
  });
  if (child.error || child.status !== 0) {
    throw Error(`Synthetic benchmark worker failed: ${child.error?.message || child.stderr || `exit ${child.status}`}`);
  }
  try { return JSON.parse(child.stdout); }
  catch (error) { throw Error(`Synthetic benchmark worker returned invalid JSON: ${error.message}`); }
}

function peakRss() {
  try {
    const usage = process.resourceUsage?.();
    if (usage && Number.isFinite(usage.maxRSS)) {
      return {value:usage.maxRSS, unit:'platform-native Node resourceUsage.maxRSS'};
    }
  } catch { /* Not available on all runtimes. */ }
  return null;
}

function invoke(tool, fixture, coldRequire = false) {
  if (tool === 'planner') {
    const {analyze} = require('./plan.cjs');
    return {value:analyze(fixture.manifest, fixture.data), encode:value=>Buffer.from(JSON.stringify(value, null, 2)+'\n')};
  }
  if (tool === 'source-order') {
    const {reorder} = require('./order-source.cjs');
    return {value:reorder(fixture.input, fixture.order, {owner:fixture.owner}), encode:value=>value.bytes};
  }
  const {parse} = require('./strict-json.cjs');
  return {value:parse(fixture.input), encode:value=>Buffer.from(JSON.stringify(value))};
}

function timedSample(tool, fixture, mode, requireInsideTimer) {
  const cpuBefore = process.cpuUsage();
  const start = process.hrtime.bigint();
  const output = requireInsideTimer ? invoke(tool, fixture, true) : invoke(tool, fixture, false);
  const wallMs = Number(process.hrtime.bigint() - start) / 1e6;
  const cpu = process.cpuUsage(cpuBefore);
  const outputBytes = output.encode(output.value);
  return {
    mode,
    wall_ms:wallMs,
    cpu_user_ms:cpu.user / 1000,
    cpu_system_ms:cpu.system / 1000,
    process_peak_rss:peakRss(),
    output_sha256:sha256(outputBytes),
  };
}

function runWorker(tool, rawConfig) {
  const config = validateConfig(rawConfig);
  const fixture = makeWorkload(tool, config);
  const cold = timedSample(tool, fixture, 'cold-process-module-load-plus-first-operation', true);
  const action = () => invoke(tool, fixture, false);
  // Prime the operation and runtime outside the measured warm samples.
  const primed = action();
  const primedDigest = sha256(primed.encode(primed.value));
  const warm = [];
  for (let iteration=0; iteration<config.iterations; iteration++) {
    warm.push(timedSample(tool, fixture, `warm-iteration-${iteration+1}`, false));
  }
  if (primedDigest !== cold.output_sha256 || warm.some(sample => sample.output_sha256 !== cold.output_sha256)) {
    throw Error(`${tool} output digest changed across cold/warm runs`);
  }
  return {
    input_sha256:sha256(fixture.input || jsonBytes({manifest:fixture.manifest,data:fixture.data})),
    output_sha256:cold.output_sha256,
    cold,
    warm,
  };
}

function runEventBenchmark(rawConfig) {
  const config = validateConfig(rawConfig);
  const cases = {};
  for (const name of EVENT_CASE_NAMES) {
    cases[name] = spawnWorker(['--event-worker', name, JSON.stringify(config)]);
  }
  const coldWallMs = Object.values(cases).reduce((sum, row) => sum + row.cold.wall_ms, 0);
  const coldCpuUserMs = Object.values(cases).reduce((sum, row) => sum + row.cold.cpu_user_ms, 0);
  const coldCpuSystemMs = Object.values(cases).reduce((sum, row) => sum + row.cold.cpu_system_ms, 0);
  const sourceUnits = Object.values(cases).reduce((sum, row) => sum + row.workload.source_units, 0);
  const decisionDigests = Object.fromEntries(Object.entries(cases).map(([name, row]) => [name, row.decision_sha256]));
  const warmAggregates = Array.from({length:config.iterations}, (_, index) => {
    const samples = Object.values(cases).map(row => row.warm[index]);
    const wallMs = samples.reduce((sum, sample) => sum + sample.wall_ms, 0);
    const userMs = samples.reduce((sum, sample) => sum + sample.cpu_user_ms, 0);
    const systemMs = samples.reduce((sum, sample) => sum + sample.cpu_system_ms, 0);
    return {iteration:index+1, wall_ms:wallMs, cpu_user_ms:userMs, cpu_system_ms:systemMs,
      event_cases:samples.length,
      cases_per_second:wallMs > 0 ? samples.length*1000/wallMs : null,
      source_units_per_second:wallMs > 0 ? sourceUnits*1000/wallMs : null};
  });
  return {
    result_kind:'SYNTHETIC_EVENT_CASES_NOT_CAMPAIGN_RESULTS',
    campaign_result:false,
    measured_path:'full planner.analyze validation, classification, observed dependency graph and proposal decision',
    case_count:Object.keys(cases).length,
    correctness_invariant:Object.values(cases).every(row => row.correctness_invariant),
    cases,
    aggregate:{
      workload:{event_cases:Object.keys(cases).length, source_units:sourceUnits,
        class_entries:Object.values(cases).reduce((sum, row) => sum + row.workload.class_entries, 0),
        input_bytes:Object.values(cases).reduce((sum, row) => sum + row.workload.input_bytes, 0)},
      cold:{wall_ms:coldWallMs, cpu_user_ms:coldCpuUserMs, cpu_system_ms:coldCpuSystemMs,
        event_cases:Object.keys(cases).length,
        cases_per_second:coldWallMs > 0 ? Object.keys(cases).length*1000/coldWallMs : null,
        source_units_per_second:coldWallMs > 0 ? sourceUnits*1000/coldWallMs : null},
      warm:warmAggregates,
      decision_digests:decisionDigests,
      decision_digest_manifest_sha256:sha256(jsonBytes(decisionDigests)),
      all_decisions_and_digests_stable:Object.values(cases).every(row => row.correctness_invariant
        && row.warm.every(sample => sample.decision_sha256 === row.decision_sha256)),
    },
    evidence_scope:{
      synthetic_cases:'All measured event cases are generated in memory from deterministic synthetic metadata.',
      saved_historical_evidence:{status:'NOT_CONSUMED', reason:'No committed planner receipt is loaded by this benchmark; campaign or worker/build outputs are never read.'},
    },
  };
}

function detectJdkVersion(spawn = spawnSync) {
  try {
    const result = spawn('java', ['-version'], {encoding:'utf8', timeout:5000, windowsHide:true});
    const text = `${result.stdout || ''}\n${result.stderr || ''}`.trim();
    const versionLine = text.split(/\r?\n/).find(line => /version/i.test(line)) || text.split(/\r?\n/)[0] || '';
    if (result.error || result.status !== 0 || !versionLine) {
      return {available:false, version:null, detail:result.error?.message || (versionLine || 'java -version returned no version')};
    }
    return {available:true, version:versionLine.trim(), command:'java -version', classes_executed:false};
  } catch (error) {
    return {available:false, version:null, detail:error.message};
  }
}

function runBenchmark(rawConfig = {}, options = {}) {
  const config = validateConfig(rawConfig);
  const results = {};
  for (const tool of TOOL_NAMES) {
    const child = spawnSync(process.execPath, [__filename, '--worker', tool, JSON.stringify(config)], {
      encoding:'utf8',
      timeout:120000,
      maxBuffer:8*1024*1024,
      windowsHide:true,
    });
    if (child.error || child.status !== 0) {
      throw Error(`Synthetic ${tool} worker failed: ${child.error?.message || child.stderr || `exit ${child.status}`}`);
    }
    let result;
    try { result = JSON.parse(child.stdout); }
    catch (error) { throw Error(`Synthetic ${tool} worker returned invalid JSON: ${error.message}`); }
    results[tool] = result;
  }
  const planner = makePlannerWorkload(config).metadata;
  const order = makeOrderWorkload(config).metadata;
  const strict = makeStrictJsonWorkload(config).metadata;
  const eventBenchmark = runEventBenchmark(config);
  return {
    schema:'synthetic-deobfuscation-throughput-benchmark-v1',
    result_kind:'SYNTHETIC_ONLY_NOT_CAMPAIGN_RESULT',
    campaign_result:false,
    safety:{lunar_classes_loaded_or_executed:false, java_classes_executed:false,
      compiler_invocations:0, oracle_invocations:0},
    environment:{node_version:process.version, platform:process.platform, architecture:process.arch,
      jdk:options.includeEnvironment === false ? {available:null, detail:'JDK detection omitted by caller'} : detectJdkVersion()},
    cache_conditions:{
      cold:'A separate fresh Node process per tool; target module load and first operation are timed. Fixture generation and Node process startup are excluded.',
      warm:'Same isolated process after one untimed priming operation; each listed warm iteration is measured.',
      filesystem_cache:'Operating-system filesystem cache is not controlled or claimed to be cold.',
      rss:'Peak RSS is the process high-water mark reported by Node, not an allocation attributed solely to the operation.',
    },
    config,
    workloads:{planner, source_order:order, strict_json:strict},
    measurements:results,
    event_candidate_analysis:eventBenchmark,
  };
}

function parseArgs(argv) {
  if (argv[0] === '--worker') return {worker:argv[1], config:JSON.parse(argv[2] || '{}')};
  if (argv[0] === '--event-worker') return {eventWorker:argv[1], config:JSON.parse(argv[2] || '{}')};
  const config = {...DEFAULTS};
  for (let index=0; index<argv.length; index++) {
    const arg = argv[index];
    if (arg === '--help' || arg === '-h') return {help:true};
    if (!arg.startsWith('--')) throw Error(`Unexpected argument: ${arg}`);
    const key = arg.slice(2).replace(/-([a-z])/g, (_, letter) => letter.toUpperCase());
    if (!Object.hasOwn(config, key)) throw Error(`Unknown option: ${arg}`);
    const value = argv[++index];
    if (value === undefined || !/^\d+$/.test(value)) throw Error(`Expected an integer after ${arg}`);
    config[key] = Number(value);
  }
  return {config:validateConfig(config)};
}

function usage() {
  return [
    'Usage: node fabric-mod/tools/deobfuscation/acceleration/throughput-bench.cjs [options]',
    'Options: --units N --instructions-per-class N --json-records N --order-blocks 2..6 --iterations N',
    'Writes one JSON report with primitive tool microbenchmarks and synthetic event-candidate analysis cases.',
    'Results are synthetic benchmarks, never campaign throughput; no worker/build outputs are read.',
  ].join('\n');
}

if (require.main === module) {
  try {
    const parsed = parseArgs(process.argv.slice(2));
    if (parsed.help) console.log(usage());
    else if (parsed.eventWorker) console.log(JSON.stringify(runEventWorker(parsed.eventWorker, parsed.config)));
    else if (parsed.worker) console.log(JSON.stringify(runWorker(parsed.worker, parsed.config)));
    else console.log(JSON.stringify(runBenchmark(parsed.config), null, 2));
  } catch (error) {
    console.error(error.stack || error.message);
    process.exitCode = 1;
  }
}

module.exports = {DEFAULTS, TOOL_NAMES, EVENT_CASE_NAMES, validateConfig, makePlannerWorkload, makeOrderWorkload,
  makeStrictJsonWorkload, makeWorkload, makeEventCase, evaluateEventCase, runWorker, runEventWorker,
  runEventBenchmark, runBenchmark, detectJdkVersion, parseArgs, usage};
