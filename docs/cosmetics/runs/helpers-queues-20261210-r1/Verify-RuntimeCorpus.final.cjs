// Independent raw-catalog/report reconciliation. Does not execute Java or original classes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const repo = path.resolve(__dirname, '../..');
const resources = 'fabric-mod/src/main/resources/';
const reportPath = 'docs/cosmetics/RUNTIME-CORPUS-COVERAGE.json';
const catalogPath = resources + 'assets/renderhud/cosmetics/catalog.json';
const bytes = name => fs.readFileSync(path.resolve(repo, name));
const json = name => JSON.parse(bytes(name).toString('utf8').replace(/^\uFEFF/, ''));
const hash = data => crypto.createHash('sha256').update(data).digest('hex');
const sameSet = (actual, expected, label) => {
  assert.equal(new Set(actual).size, actual.length, `${label}: duplicate records`);
  assert.deepEqual([...actual].sort(), [...new Set(expected)].sort(), label);
};
const report = json(reportPath);
const catalog = json(catalogPath);
const receipt = json('docs/cosmetics/runtime-corpus-check.json');
assert.equal(hash(bytes(reportPath)), receipt.reportSha256, 'report hash');
assert.equal(hash(bytes(catalogPath)), receipt.catalogSha256, 'catalog hash');
assert.equal(receipt.sourcesUnchangedDuringAudit, true);
assert.equal(report.schemaVersion, 3);
assert.equal(report.runTag, receipt.runTag);
const runDirectory = `docs/cosmetics/runs/${report.runTag}/`;
assert.equal(hash(bytes(runDirectory + 'RUNTIME-CORPUS-COVERAGE.json')), receipt.reportSha256, 'tagged report hash');
assert.equal(hash(bytes(runDirectory + 'runtime-corpus-check.json')), hash(bytes('docs/cosmetics/runtime-corpus-check.json')), 'tagged receipt');
const baselinePath = report.baseline.path;
const baseline = json(baselinePath);
assert.equal(hash(bytes(baselinePath)), report.baseline.sha256, 'preserved before-change report');
assert.equal(report.baseline.sha256, receipt.baselineSha256);
for (const saved of json('docs/cosmetics/baselines/before-helper-resource-recovery/snapshot-sha256.json'))
  assert.equal(hash(bytes(`docs/cosmetics/baselines/before-helper-resource-recovery/${saved.file}`)), saved.sha256, `preserved ${saved.file}`);
const evidence = json('docs/cosmetics/runtime-source-manifest.json');
assert.equal(hash(bytes('docs/cosmetics/runtime-source-manifest.json')), receipt.evidenceManifestSha256);
assert.equal(hash(bytes(runDirectory + 'runtime-source-manifest.json')), receipt.evidenceManifestSha256);
assert.equal(hash(bytes(evidence.archive)), evidence.archiveSha256, 'primary archive hash');
assert.equal(hash(bytes(evidence.generator)), evidence.generatorSha256, 'evidence generator hash');
assert.equal(evidence.evidence.length, 20);
for (const group of evidence.evidence) {
  assert.equal(hash(bytes(group.disassembly)), group.disassemblySha256, group.role);
  for (const entry of group.classes) if (entry.source) assert.equal(hash(bytes(entry.source)), entry.sourceSha256, entry.source);
}
for (const source of receipt.sources) {
  assert.equal(hash(bytes(source.path)), source.sha256, source.path);
  if (source.auditSha256) {
    assert.equal(source.path, 'tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs', 'only independent verifier changed after audit');
    assert.equal(hash(bytes(source.auditCopy)), source.auditSha256, 'preserved verifier used in audit snapshot');
    const originalReceipt = json(runDirectory + 'runtime-corpus-check.at-audit.json');
    assert.equal(hash(bytes(runDirectory + 'runtime-corpus-check.at-audit.json')), receipt.originalAuditReceiptSha256);
    assert.equal(originalReceipt.sources.find(s => s.path === source.path).sha256, source.auditSha256);
    assert.equal(originalReceipt.reportSha256, receipt.reportSha256);
    assert.equal(originalReceipt.sourcesUnchangedDuringAudit, true);
  }
}
for (const name of ['model-check', 'runtime-check']) {
  const check = json(`docs/cosmetics/${name}.json`);
  for (const source of check.sources) assert.equal(hash(bytes(source.path)), source.sha256, `${name}: ${source.path}`);
  assert.equal(check.gsonSha256, receipt.gsonSha256, `${name}: Gson`);
}

const times = [0, .05, .5, 1, 5, 20];
assert.deepEqual(report.sampleTimesSeconds, times);
assert.equal(report.contexts.length, 17);
assert.equal(report.gameLaunched, false);
assert.equal(report.originalClassesExecuted, false);
assert.equal(report.nativeRenderingValidated, false);
const assets = new Map(catalog.assets.map(a => [a.id, a]));
const resolve = id => assets.get(id) || assets.get(id.replace(/^lunar:/, 'lunar-jit:'));
const helperAsset = resolve('lunar:cosmetics/functions.molang');
assert.ok(helperAsset, 'catalog-pinned Lunar function resource');
const helperBytes = bytes(resources + helperAsset.resourcePath);
assert.equal(helperBytes.length, helperAsset.bytes, 'helper resource length');
assert.equal(hash(helperBytes), helperAsset.sha256, 'helper resource hash');
const helperJava = bytes('fabric-mod/src/main/java/dev/renderhud/cosmetics/model/MolangFunctions.java').toString('utf8');
const helperLiteral = helperJava.match(/static final String SOURCE = """\r?\n([\s\S]*?)            """;/)[1]
  .split(/\r?\n/).map(line => line.startsWith('            ') ? line.slice(12) : line).join('\n');
assert.equal(helperLiteral, helperBytes.toString('utf8'), 'portable helper source exactly matches frozen resource');
const recoveredHelperNames = [...helperLiteral.matchAll(/^(lunar\.[a-z_]+)\(/gm)].map(m => m[1]);
assert.equal(recoveredHelperNames.length, 53, 'all frozen helper definitions preserved');
assert.equal(report.helperResource.sha256, helperAsset.sha256);
assert.equal(evidence.resourceFunctions.sha256, helperAsset.sha256);
assert.equal(report.helperResource.portableBodiesCompiled, 51);
sameSet(report.helperResource.definitions.map(h => h.name), recoveredHelperNames, 'every helper definition');
sameSet(report.helperResource.definitions.filter(h => !h.implemented).map(h => h.name),
  ['lunar.linear_wave', 'lunar.set_tick_step_value'], 'two resource helpers retain external-write blocks');
const helperSources = new Map([...helperLiteral.matchAll(/^(lunar\.[a-z_]+)\([^\n]*\): \|-\n([\s\S]*?)(?=\n\n|$(?![\s\S]))/gm)]
  .map(m => [m[1], m[2].trimEnd()]));
for (const helper of report.helperResource.definitions) {
  assert.equal(helper.body.trimEnd(), helperSources.get(helper.name), `exact body ${helper.name}`);
  if (!helper.implemented) assert.match(helper.compileError, /Assignment to external Molang input/);
}
const knownHelpers = new Map(report.helperResource.definitions.map(h => [h.name, h]));
for (const fn of report.functionInventory) if (knownHelpers.has(fn.name))
  assert.equal(fn.implemented, knownHelpers.get(fn.name).implemented, `helper classification ${fn.name}`);
// Reconstruct dependency closure from the pinned resource, independently of Java metadata.
const canonical = name => name.toLowerCase().replace(/^(q|c|t|v|o|l)\./,
  (_, prefix) => ({q:'query', c:'context', t:'temp', v:'variable', o:'option', l:'lunar'}[prefix]) + '.');
const calls = source => [...new Set([...source.matchAll(/\b([a-z_][a-z_0-9.]+)\s*\(/gi)]
  .map(m => m[1].toLowerCase()).filter(name => name !== 'return'))];
const symbols = source => [...new Set([...source.matchAll(/\b(?:q|query|c|context|t|temp|v|variable|o|option|l|lunar)\.[a-z_][a-z_0-9]*/gi)]
  .filter(m => !/^\s*\(/.test(source.slice(m.index + m[0].length))).map(m => canonical(m[0])))];
function dependencies(source, includeBodies) {
  const functions = new Set(), queries = new Set(symbols(source));
  function visit(name) {
    if (functions.has(name)) return;
    functions.add(name);
    if (!includeBodies || !helperSources.has(name)) return;
    const body = helperSources.get(name);
    for (const symbol of symbols(body)) queries.add(symbol);
    for (const nested of calls(body)) visit(nested);
  }
  for (const name of calls(source)) visit(name);
  return {functions:[...functions], queries:[...queries]};
}
for (const helper of report.helperResource.definitions) {
  const signature = helperLiteral.match(new RegExp('^' + helper.name.replaceAll('.', '\\.') + '\\(([^\\n]*)\\):', 'm'))[1];
  const args = signature ? signature.split(/,\s*/).map(a => 'argument.' + a.slice(a.indexOf('.') + 1)) : [];
  assert.deepEqual(helper.arguments, args, `helper arguments ${helper.name}`);
  if (!helper.implemented) continue;
  const expected = dependencies(helper.name + '()', true);
  sameSet(helper.functions, expected.functions, `helper transitive functions ${helper.name}`);
  sameSet(helper.queries, expected.queries, `helper transitive inputs ${helper.name}`);
}
let transitiveHelperExpressions = 0, nondeterministicExpressions = 0, indirectRandomExpressions = 0;
for (const expression of report.expressions) {
  const direct = calls(expression.source), expected = dependencies(expression.source, !expression.compileError);
  sameSet(expression.directFunctions, direct, `direct functions ${expression.id}`);
  sameSet(expression.functions, expected.functions, `transitive functions ${expression.id}`);
  sameSet(expression.symbols, expected.queries, `transitive inputs ${expression.id}`);
  const random = expected.functions.some(name => name.includes('random'));
  assert.equal(expression.nondeterministic, random, `random marker ${expression.id}`);
  assert.ok(!expression.symbols.some(name => name.startsWith('argument.')), `private arguments ${expression.id}`);
  if (!expression.compileError && direct.some(name => helperSources.has(name))) transitiveHelperExpressions++;
  if (random) nondeterministicExpressions++;
  if (random && !direct.some(name => name.includes('random'))) indirectRandomExpressions++;
}
const selected = catalog.assets.filter(a => /\.(?:gek|geo|anim)\.json$/.test(a.id));
const assetRows = new Map(report.assets.map(a => [a.resource, a]));
sameSet(report.assets.map(a => a.resource), selected.map(a => a.id), 'all JSON asset IDs');
const raw = new Map();
const counts = { definitions: 0, geometry: 0, animation: 0, clips: 0, channels: 0,
  singleProducts: 0, molangProducts: 0, molangControllers: 0, molangStates: 0,
  companionProducts: 0, companionStates: 0, stateModelContextRuns: 0 };
const expressions = new Map(report.expressions.map(e => [e.source, e]));
const expressionsById = new Map(report.expressions.map(e => [e.id, e]));
sameSet(report.expressions.map(e => e.id), report.expressions.map(e => e.id), 'expression IDs');
assert.equal(expressions.size, report.expressions.length, 'unique expression source strings');
let expressionCandidates = 0;
function verifyExpressionCandidates(value, resource, location = '') {
  if (typeof value === 'string') {
    // Input bindings and event identifiers are names, including numeric locator names.
    if (/(?:\/molang_query|\/locator|\/effect|\/easing|\/lerp_mode|\/anim|\/default_anim|\/name|\/id)$/.test(location)) return;
    const candidate = /\b(?:query|q|context|c|temp|t|variable|v|option|o|lunar|l|math|readout)\.[a-z_]/i.test(value)
      || /^(?:speed|flying)$/.test(value) || /^[-+]?(?:\d+(?:\.\d*)?|\.\d+)(?:[eE][-+]?\d+)?$/.test(value);
    if (!candidate) return;
    expressionCandidates++;
    const evidence = expressions.get(value);
    assert.ok(evidence, `uncollected expression candidate ${resource}#${location}: ${value}`);
    assert.ok(evidence.resources.includes(resource), `missing expression/resource association ${resource}#${location}`);
  } else if (value && typeof value === 'object') {
    for (const [key, child] of Object.entries(value)) verifyExpressionCandidates(child, resource, `${location}/${key}`);
  }
}
let trackPassed = 0, trackBlocked = 0;
let discardedChannels = 0, discardedKeyframeCauses = 0;
function originalChannelDiscards(animation) {
  const result = [];
  for (const [bone, channels] of Object.entries(animation.bones || {})) for (const channel of ['rotation','position','scale']) {
    const rawChannel = channels[channel];
    if (!rawChannel || Array.isArray(rawChannel) || typeof rawChannel !== 'object') continue;
    const causes = [];
    for (const [time, frame] of Object.entries(rawChannel)) {
      if (!frame || Array.isArray(frame) || typeof frame !== 'object') continue;
      if (['pre','post','lerp_mode'].some(key => key in frame) && !('vector' in frame))
        causes.push({time, reason:'missing top-level vector; original loader does not interpret pre/post or lerp_mode'});
      if (frame.easing === 'catmullrom')
        causes.push({time, reason:'Catmullrom is absent from original EasingType', easing:'catmullrom'});
    }
    if (causes.length) result.push({bone, channel, causes,
      primaryPolicy:'discard entire affected channel on loader exception', portablePolicy:'explicit runtime block; no silent channel discard',
      evidenceRoles:['lunar-keyframe-rejection','lunar-corpus-animation-loader','gecko-math-easing']});
  }
  return result;
}
for (const asset of selected) {
  const data = bytes(resources + asset.resourcePath);
  assert.equal(data.length, asset.bytes, `asset length: ${asset.id}`);
  assert.equal(hash(data), asset.sha256, `asset hash: ${asset.id}`);
  const row = assetRows.get(asset.id);
  assert.equal(row.sha256, asset.sha256);
  assert.equal(row.bytes, asset.bytes);
  assert.equal(row.decodeError, undefined);
  const value = JSON.parse(data.toString('utf8'));
  raw.set(asset.id, value);
  if (asset.id.endsWith('.gek.json')) {
    counts.definitions++;
    assert.equal(row.decodeStatus, 'definition-json-inventoried');
    verifyExpressionCandidates(value, asset.id);
  } else if (asset.id.endsWith('.geo.json')) {
    counts.geometry++;
    assert.equal(row.decodeStatus, 'passed');
  } else {
    counts.animation++;
    assert.equal(row.decodeStatus, 'passed');
    sameSet(row.clipRuntime.map(c => c.name), Object.keys(value.animations), `clips: ${asset.id}`);
    counts.clips += Object.keys(value.animations).length;
    // Only animation values can be expressions; easing names and numeric timestamp keys are metadata.
    verifyExpressionCandidates(value, asset.id);
    for (const clip of row.clipRuntime) {
      const discards = originalChannelDiscards(value.animations[clip.name]);
      assert.deepEqual(clip.primaryLoaderChannelDiscards, discards, `primary channel discards: ${asset.id}/${clip.name}`);
      discardedChannels += discards.length;
      discardedKeyframeCauses += discards.reduce((n, c) => n + c.causes.length, 0);
      const channels = Object.values(value.animations[clip.name].bones || {}).reduce((total, bone) =>
        total + ['rotation', 'position', 'scale'].filter(name => bone[name] != null
          && (typeof bone[name] !== 'object' || Object.keys(bone[name]).length > 0)).length, 0);
      counts.channels += channels;
      assert.equal(clip.trackSamplesPassed + clip.trackSamplesFailed, channels * 2 * times.length, `track sample completeness: ${asset.id}/${clip.name}`);
      assert.equal(clip.errors.length > 0, clip.trackSamplesFailed > 0);
      trackPassed += clip.trackSamplesPassed;
      trackBlocked += clip.trackSamplesFailed;
    }
  }
}
const gecko = catalog.cosmetics.filter(p => p.geckolibCosmetic || p.resource.endsWith('.gek.json'));
sameSet(report.products.map(p => p.id), gecko.map(p => p.id), 'all Gecko product IDs');
const productRows = new Map(report.products.map(p => [p.id, p]));
const outcomes = {};
let framePassed = 0, frameFailed = 0, initializationBlocked = 0;
let portableStatesPassed = 0, portableStatesBlocked = 0;
let previewPassed = 0, allStatesPassed = 0, fullyExercised = 0;
function checkRun(run, label) {
  if (run.initializationError) {
    assert.equal(run.passed, false, label);
    assert.deepEqual(run.blockedTimes, times, label);
    initializationBlocked += times.length;
  } else if (run.decodeError) {
    assert.equal(run.passed, false, label);
    assert.deepEqual(run.blockedTimes, times, label);
  } else {
    const succeeded = run.successfulTimes || [];
    const failed = (run.errors || []).map(e => e.time);
    sameSet([...succeeded, ...failed], times, label);
    assert.deepEqual((run.frames || []).map(f => f.time), succeeded, label);
    assert.equal(run.passed, failed.length === 0, label);
    for (const frame of run.frames || []) for (const controller of frame.controllers)
      for (const key of ['animationTick', 'transitionTick', 'transitionLengthTicks'])
        assert.ok(Number.isFinite(controller[key]), `${label}: controller ${key}`);
    framePassed += succeeded.length;
    frameFailed += failed.length;
  }
}
for (const product of gecko) {
  const row = productRows.get(product.id);
  assert.equal(row.definition, product.resource);
  const definition = raw.get(resolve(product.resource).id);
  if (typeof definition.animation === 'string') {
    const animation = raw.get(resolve(definition.animation).id);
    const discards = Object.entries(animation.animations).map(([clip, value]) => ({clip, channels:originalChannelDiscards(value)}))
      .filter(c => c.channels.length);
    assert.deepEqual(row.referencedAnimationPrimaryLoaderDiscards || [], discards, `product channel discards: ${row.id}`);
  }
  const used = row.expressionIds.map(id => expressionsById.get(id));
  sameSet(row.requiredCallerInputNames, used.flatMap(e => e.symbols).filter(name =>
    !/^(?:temp|variable)\./.test(name) && !['query.life_time','query.anim_time'].includes(name)), `product caller inputs ${row.id}`);
  sameSet(row.requiredCallerFunctions, used.some(e => e.functions.includes('lunar.get_light_level')) ? ['lunar.get_light_level'] : [],
    `product caller functions ${row.id}`);
  outcomes[row.runtimeStatus] = (outcomes[row.runtimeStatus] || 0) + 1;
  if (!definition.state_machine) {
    counts.companionProducts++;
    counts.companionStates += definition.states.length;
    assert.equal(row.runtimeStatus, 'unsupported-companion-task-state-machine');
    assert.deepEqual(row.declaredStates, definition.states);
    assert.deepEqual(row.declaredStateTaskProbes.map(s => s.id), definition.states.map(s => s.id));
    for (const probe of row.declaredStateTaskProbes) assert.deepEqual(probe.blockedTimes, times);
    continue;
  }
  const declarations = [];
  if (definition.state_machine.name === 'single') {
    counts.singleProducts++;
    declarations.push('0/0');
  } else {
    counts.molangProducts++;
    counts.molangControllers += definition.state_machine.controllers.length;
    definition.state_machine.controllers.forEach((c, ci) => c.states.forEach((s, si) => declarations.push(`${ci}/${si}`)));
    counts.molangStates += declarations.length;
  }
  assert.equal(row.declaredStates, declarations.length, `declared state count: ${row.id}`);
  const models = typeof definition.model === 'string' ? [definition.model] : Object.keys(definition.model);
  const expected = declarations.flatMap(d => models.flatMap(m => ['gui-wide', 'world-idle-wide'].map(c => `${d}/${m}/${c}`)));
  const actual = row.isolatedStateRuns.map(r => `${r.controllerIndex}/${r.stateIndex}/${r.model}/${r.context}`);
  sameSet(actual, expected, `all state/model/context probes: ${row.id}`);
  counts.stateModelContextRuns += expected.length;
  for (const declaration of declarations) {
    const probes = row.isolatedStateRuns.filter(r => `${r.controllerIndex}/${r.stateIndex}` === declaration);
    if (probes.every(r => r.passed)) portableStatesPassed++; else portableStatesBlocked++;
  }
  // Queue coverage must retain every raw entry, independently of the legacy single-clip record.
  for (const probe of row.isolatedStateRuns) if (!probe.decodeError) {
    const state = definition.state_machine.name === 'single' ? definition.state_machine
      : definition.state_machine.controllers[probe.controllerIndex].states[probe.stateIndex];
    const clips = state.anim == null ? [] : Array.isArray(state.anim) ? state.anim : [state.anim];
    assert.deepEqual(probe.queue, clips.map(c => typeof c === 'string' ? {name:c, loopOverride:true}
      : {name:c.name, ...(c.loop == null ? {} : {loopOverride:c.loop})}), `queue retained: ${row.id}`);
  }
  assert.equal(row.allDeclaredStateProbesPassed, row.isolatedStateRuns.every(r => r.passed));
  if (row.allDeclaredStateProbesPassed) allStatesPassed++;
  if (row.minimalPreviewInputs === 'passed') previewPassed++;
  if (row.runtimeStatus === 'definition-blocked') {
    assert.ok(row.error);
    assert.deepEqual(row.blockedNaturalTimes, times);
    assert.equal(row.naturalContextRuns.length, 0);
  } else {
    sameSet(row.naturalContextRuns.map(r => r.context), report.contexts.map(c => c.name), `all natural contexts: ${row.id}`);
    assert.equal(row.runtimeStatus, row.naturalContextRuns.every(r => r.passed) ? 'executed-with-synthetic-inputs' : 'runtime-blocked');
    if (row.runtimeStatus === 'executed-with-synthetic-inputs' && row.allDeclaredStateProbesPassed) fullyExercised++;
  }
  for (const run of [...row.naturalContextRuns, ...row.isolatedStateRuns]) checkRun(run, `product ${row.id}/${run.context}`);
}
let compiled = 0, compileBlocked = 0, expressionPassed = 0, expressionFailed = 0;
for (const expression of report.expressions) {
  if (expression.compileError) { compileBlocked++; assert.equal(expression.successfulSamples + expression.failedSamples, 0); }
  else { compiled++; assert.equal(expression.successfulSamples + expression.failedSamples, report.contexts.length * times.length); }
  expressionPassed += expression.successfulSamples;
  expressionFailed += expression.failedSamples;
}
const s = report.summary;
const reconciled = { catalogProducts: catalog.cosmetics.length, geckoProducts: gecko.length,
  distinctDefinitionAssets: counts.definitions, distinctGeometryAssets: counts.geometry, distinctAnimationAssets: counts.animation,
  referencedDefinitionAssets: new Set(gecko.map(p => p.resource)).size,
  distinctExpressionStrings: report.expressions.length, expressionsCompiled: compiled, expressionsCompileBlocked: compileBlocked,
  expressionSamplesAttempted: expressionPassed + expressionFailed, expressionSamplesPassed: expressionPassed, expressionSamplesFailed: expressionFailed,
  runtimeFramesPassed: framePassed, runtimeFramesFailed: frameFailed, runtimeFramesBlockedAtInitialization: initializationBlocked,
  trackSamplesPassed: trackPassed, trackSamplesFailed: trackBlocked, declaredPortableStatesProbed: counts.singleProducts + counts.molangStates,
  declaredPortableStatesPassed: portableStatesPassed, declaredPortableStatesBlocked: portableStatesBlocked,
  declaredCompanionStatesBlocked: counts.companionStates, minimalPreviewProductsPassed: previewPassed,
  productsWithAllDeclaredStateProbesPassed: allStatesPassed, fullyExercisedPortableProducts: fullyExercised };
for (const [key, value] of Object.entries(reconciled)) assert.equal(s[key], value, `summary: ${key}`);
assert.deepEqual(outcomes, s.productRuntimeOutcomes);
assert.equal(counts.clips, 3878);
assert.equal(gecko.length, 1516);
assert.equal(counts.singleProducts + counts.molangStates, 4217);
const blockedPath = 'docs/cosmetics/RUNTIME-UNSUPPORTED-PRODUCTS.json';
const blocked = report.products.filter(p => p.runtimeStatus !== 'executed-with-synthetic-inputs' || p.allDeclaredStateProbesPassed === false).map(p => ({
  id: p.id, name: p.name, definition: p.definition, runtimeStatus: p.runtimeStatus,
  errors: [...new Set([p.error, ...[...(p.naturalContextRuns || []), ...(p.isolatedStateRuns || [])]
    .flatMap(r => [r.initializationError, r.decodeError, r.error, ...(r.errors || []).map(e => e.error)])].filter(Boolean))],
  blockedExpressionIds: p.blockedExpressionIds, allDeclaredStateProbesPassed: p.allDeclaredStateProbesPassed,
  ...(p.referencedAnimationPrimaryLoaderDiscards ? {primaryLoaderChannelDiscards:p.referencedAnimationPrimaryLoaderDiscards} : {}),
  ...(p.runtimeStatus === 'unsupported-companion-task-state-machine' ? { boundary: 'companion AI task/state simulation unavailable' } : {})
}));
const write = (name, value) => fs.writeFileSync(path.resolve(repo, name), JSON.stringify(value, null, 2) + '\n');
const naturalBlocked = report.products.filter(p => p.runtimeStatus !== 'executed-with-synthetic-inputs').length;
const unsupported = { runTag:report.runTag, reportSha256:receipt.reportSha256, productCount:blocked.length,
  naturalBlockedProductCount:naturalBlocked, isolatedOnlyBlockedProductCount:blocked.length-naturalBlocked, products:blocked };
write(blockedPath, unsupported); write(runDirectory + 'RUNTIME-UNSUPPORTED-PRODUCTS.json', unsupported);
const beforeProducts = new Map(baseline.products.map(p => [p.id,p]));
const improved = report.products.filter(p => p.runtimeStatus === 'executed-with-synthetic-inputs'
  && beforeProducts.get(p.id).runtimeStatus !== 'executed-with-synthetic-inputs').map(p => p.id);
const regressed = report.products.filter(p => p.runtimeStatus !== 'executed-with-synthetic-inputs'
  && beforeProducts.get(p.id).runtimeStatus === 'executed-with-synthetic-inputs').map(p => p.id);
const delta = {runTag:report.runTag, baselineSha256:report.baseline.sha256, reportSha256:receipt.reportSha256,
  before:baseline.summary, after:report.summary, newlyExecutableProductIds:improved, newlyBlockedProductIds:regressed,
  primaryLoaderChannelDiscards:{channels:discardedChannels,keyframeCauses:discardedKeyframeCauses}};
write('docs/cosmetics/runtime-corpus-delta.json', delta); write(runDirectory + 'runtime-corpus-delta.json', delta);
const fairy = productRows.get(9824);
assert.match(fairy.isolatedStateRuns[0].initializationError, /catmullrom/);
assert.equal(fairy.isolatedStateRuns[0].rawInitializationError, 'UnsupportedOperationException: Unsupported Gecko easing: ');
assert.equal(fairy.referencedAnimationPrimaryLoaderDiscards.flatMap(c => c.channels).length, 2);
const autumn = productRows.get(5543);
assert.equal(autumn.runtimeStatus, 'runtime-blocked');
assert.equal(autumn.allDeclaredStateProbesPassed, false);
assert.ok(autumn.isolatedStateRuns.some(r => r.queue?.length === 2
  && r.queue[0].name === 'afk_start' && r.queue[1].name === 'afk' && r.queue[1].loopOverride === true));
assert.match(autumn.naturalContextRuns[0].initializationError, /Assignment to external Molang input/);
for (const id of [5650,5596,5594]) {
  assert.equal(productRows.get(id).runtimeStatus, 'executed-with-synthetic-inputs');
  assert.equal(productRows.get(id).allDeclaredStateProbesPassed, true);
}
const verification = { scope: 'independent raw-catalog/report reconciliation', runTag:report.runTag,
  generator: 'tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs', generatorSha256: hash(bytes('tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs')),
  reportSha256: receipt.reportSha256, catalogSha256: receipt.catalogSha256,
  corpusReceiptSha256: hash(bytes('docs/cosmetics/runtime-corpus-check.json')),
  unsupportedProductsSha256: hash(bytes(blockedPath)), sourceReceiptsMatchCurrentFiles: true,
  baselineSha256:report.baseline.sha256, baselineCopiesUnchanged:true, evidenceManifestSha256:receipt.evidenceManifestSha256,
  exactHelperDefinitionsVerified:53, portableHelperBodiesCompiled:51, completeAnimationQueuesVerified:true,
  dependencyMetadata:{allExpressionSymbolsAndFunctionsVerified:true, helperArgumentsAndTransitiveInputsVerified:true,
    allProductCallerInputsVerified:true, transitiveHelperExpressions, nondeterministicExpressions, indirectRandomExpressions,
    randomMarkerPolicy:'conservative potential-random dependency, including seeded calls and calls in branches; no replay-equivalence claim'},
  primaryLoaderChannelDiscards:{channels:discardedChannels,keyframeCauses:discardedKeyframeCauses},
  allSelectedAssetLengthsAndHashesMatch: true, allProductIdsMatch: true, allRawDeclaredStatesAccountedFor: true,
  allExpectedSampleTimesAccountedFor: true, expressionCandidatePolicy: 'all Molang/math/readout-qualified and numeric strings; excludes input bindings, clip/event identifiers, names/IDs and interpolation names',
  expressionCandidatesChecked: expressionCandidates, counts, reconciledSummary: reconciled,
  limitations: 'Independent reconciliation verifies inventory, hashes and accounting; it does not repeat expression execution, numerical equivalence or native rendering.' };
write('docs/cosmetics/runtime-corpus-verification.json', verification); write(runDirectory + 'runtime-corpus-verification.json', verification);
console.log(JSON.stringify({ verifiedAssets: selected.length, verifiedProducts: gecko.length, portableStates: counts.singleProducts + counts.molangStates,
  companionStates: counts.companionStates, stateModelContextRuns: counts.stateModelContextRuns, expressionCandidates, blockedProducts: blocked.length, reportSha256: receipt.reportSha256 }));
