// METADATA-ONLY research checks. Reads saved text/JSON, never invokes Java/tools.
import assert from 'node:assert/strict';
import { readFileSync, writeFileSync } from 'node:fs';
import { createHash } from 'node:crypto';
import { resolve, relative, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import { recommend } from './selector.mjs';

const here = dirname(fileURLToPath(import.meta.url));
const root = resolve(here, '../../../..');
const bindings = new Map();
const digest = (bytes) => createHash('sha256').update(bytes).digest('hex');
function text(path) {
  const bytes = readFileSync(resolve(root, path));
  const sha256 = digest(bytes);
  if (bindings.has(path)) assert.equal(bindings.get(path).sha256, sha256);
  bindings.set(path, { path, sha256, bytes: bytes.length });
  return bytes.toString('utf8');
}
const json = (path) => JSON.parse(text(path));
const c = 'decompiled/roundtrip-candidates/';
const e = c + 'events-v5/evidence/';
const a = c + 'apollo-api-v5/evidence/trials/registered/';
const rows = [];
function check(id, kind, test, evidence) {
  test();
  rows.push({ id, kind, status: 'PASS', evidence });
}
const command = json(e + '04-registration-interface-distinct-compile-command.json');
const inputs = json(e + '04-registration-interface-distinct-inputs.json');
const api = json(a + 'report.json');
const bridge = json(c + 'coordinates-v6/evidence/original-byte-audit.json');
const dedup = json(e + 'compiler-lambda-dedup-option.json');
const checkedLog = text(c + 'apollo-protobuf-v6/evidence/trials/raw-messages/compile.log');
const runner = text('fabric-mod/tools/deobfuscation/OriginalRoundtrip.java');
const wrapper = text('fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1');
const compiler8Pins = json(c + 'apollo-runtime-v8/evidence/protected-before.json');
const compiler17Pins = json(c + 'config-values-v7/evidence/protected-before.json');
// The historical pin files use different envelopes. This is an explicit projection.
const pins8 = compiler8Pins.observations;
const pins17 = compiler17Pins.files;
assert(Array.isArray(pins8));
assert(Array.isArray(pins17));
const jdk8 = {
  executable: api.compiler_command[0], executableSha256: api.compiler_launcher_sha256,
  feature: 8, version: api.compiler_version,
  platformPinsComplete: ['lib/tools.jar', 'jre/lib/rt.jar', '/release'].every(suffix =>
    pins8.some(pin => pin.path.replaceAll('\\', '/').endsWith(suffix))),
};
const jdk17 = {
  executable: command.executable, executableSha256: command.sha256,
  feature: 17, version: '17.0.19',
  platformPinsComplete: ['lib/modules', 'lib/ct.sym', '/release'].every(suffix =>
    pins17.some(pin => pin.path.replaceAll('\\', '/').endsWith(suffix))),
};
check('real-jdk8-success', 'saved-metadata', () => {
  assert.equal(api.status, 'STRUCTURAL_MATCH');
  assert.equal(api.compile_exit, 0);
  assert.equal(api.selected, 4); assert.equal(api.matched, 4);
  assert.equal(api.compiler_version, 'javac 1.8.0_492');
  assert.equal(api.compiler_launcher_sha256, '37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30');
  const args = text(a + 'compiler.args');
  assert(args.includes('"-source"')); assert(args.includes('"-target"'));
  assert(!args.includes('--release'));
  assert(jdk8.platformPinsComplete);
}, [a + 'report.json#/status', a + 'compiler.args']);
check('real-jdk17-supplier-and-flag', 'saved-metadata', () => {
  assert.equal(command.executable, 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe');
  assert.equal(command.sha256, '988446ceec6e33ce0420ddf2489bb13d3a2278b4c8745309123dfa8f2c0dd0ce');
  assert(command.arguments.includes('-XDdeduplicateLambdas=false'));
  assert.equal(inputs.dependencies[2].sha256, 'cffeb6673bdf1e6e4377d684df2f55ac359cf5cf6df613e05e62deeea500936a');
  assert.equal(json(e + '04-registration-interface-distinct-compile-result.json').exitCode, 0);
  assert(jdk17.platformPinsComplete);
}, [e + '04-registration-interface-distinct-compile-command.json#/arguments', e + '04-registration-interface-distinct-inputs.json#/dependencies/2']);
check('real-lambda-multiplicity-and-acceptance-boundary', 'saved-metadata', () => {
  assert(dedup.relevantLines.some(line => line.text.includes('deduplicateLambdas && !debugLinesOrVars')));
  assert.equal(json(e + '03-registration-interface-fastutil-strict.json').mismatched, 1);
  assert.equal(json(e + '04-registration-interface-distinct-strict.json').mismatched, 1);
  assert.equal(json(e + '04-registration-interface-restored-strict.json').matched, 1);
  assert.match(text(e + 'interface-map-basis-stderr.log'), /conflict|non.bijective|multiple|different|mapping/i);
}, [e + 'compiler-lambda-dedup-option.json#/relevantLines', e + '04-registration-interface-restored-strict.json#/matched']);
check('real-checked-exception-stop', 'saved-metadata', () => {
  assert.equal((checkedLog.match(/never thrown/g) ?? []).length, 3);
  assert.equal((checkedLog.match(/unreported exception/g) ?? []).length, 4);
  const report = json(c + 'apollo-protobuf-v6/evidence/trials/raw-messages/report.json');
  assert.equal(report.compile_exit, 1);
  assert.equal(report.status, 'COMPILE_FAILED');
  assert.deepEqual(report.generated_class_entries, []);
}, [c + 'apollo-protobuf-v6/evidence/trials/raw-messages/compile.log', c + 'apollo-protobuf-v6/evidence/trials/raw-messages/report.json#/compile_exit']);
check('real-bridge-name-and-mask-stop', 'saved-metadata', () => {
  assert.equal(bridge.renderer.objectForwarder.accessHex, '1001');
  assert.equal(bridge.renderer.objectForwarder.bridge, false);
  assert.equal(bridge.renderer.objectForwarder.synthetic, true);
  assert.notEqual(bridge.renderer.stringMethod.name, bridge.superclass.method.name);
  assert.equal(bridge.renderer.target.name, bridge.renderer.stringMethod.name);
}, [c + 'coordinates-v6/evidence/original-byte-audit.json#/renderer/objectForwarder']);
check('real-runner-has-routing-not-search-or-extra-flags', 'saved-source', () => {
  assert(runner.includes('if (major == 8) compilerArgs.addAll(List.of("-source"'));
  assert(runner.includes('else compilerArgs.addAll(List.of("--release"'));
  assert(!runner.includes('deduplicateLambdas'));
  assert(wrapper.includes('$selectedCompiler = $compilerExecutable'));
  assert(wrapper.includes('$releaseCompilers[[int]$batchManifest.release]'));
}, ['fabric-mod/tools/deobfuscation/OriginalRoundtrip.java:137-171', 'fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1:74-79']);

// Synthetic policy fixtures use the real historically recorded JDK identity only.
// Their caller-supplied attestations are not fresh class/header/ABI measurements.
const base = {
  closureInventoried: true, originalHeaderBound: true, previewOrUnknownMinor: false,
  unsupportedAttribute: false, suppliersResolved: true,
  checkedExceptionDeclarationConflict: false, bridgeNameOrAccessConflict: false,
  release: 17, jdk: jdk17, trialsUsed: 0,
  candidates: [{ id: 'raw', kind: 'raw', semanticKey: 'synthetic-complete-context-raw',
    basis: 'original-structure', witness: 'fixture:complete-original-structure',
    prediction: 'specified facts agree', rejectIf: 'any predicted fact differs' }],
};
const decision = (patch) => recommend({ ...base, ...patch });
const fixture = (id, patch, expected) => check(id, 'synthetic-policy', () => {
  assert.equal(decision(patch).reason, expected);
}, ['selector.mjs', 'metadata-test.mjs synthetic fixture']);
fixture('unknown-closure', { closureInventoried: false }, 'COMPLETE_ORIGINAL_CLOSURE_UNKNOWN');
fixture('unknown-original-header', { originalHeaderBound: false }, 'ORIGINAL_HEADER_UNBOUND');
fixture('preview-minor-stop', { previewOrUnknownMinor: true }, 'PREVIEW_OR_MINOR_POLICY_UNRESOLVED');
fixture('unsupported-parser-stop', { unsupportedAttribute: true }, 'FROZEN_PARSER_BOUNDARY');
fixture('missing-supplier-stop', { suppliersResolved: false }, 'EXACT_SUPPLIER_ABI_UNRESOLVED');
fixture('checked-exception-stop', { checkedExceptionDeclarationConflict: true }, 'NO_WITNESSED_EXCEPTION_REPRESENTATION');
fixture('bridge-flags-stop', { bridgeNameOrAccessConflict: true }, 'BRIDGE_IDENTITY_UNEXPLAINED');
fixture('missing-platform-pins', { jdk: { ...jdk17, platformPinsComplete: false } }, 'EXACT_JDK_IDENTITY_UNRESOLVED');
fixture('jdk8-cannot-target17', { jdk: jdk8 }, 'JDK_CANNOT_TARGET_RELEASE');
fixture('jdk17-release8-is-not-jdk8', { release: 8 }, 'RELEASE_EMULATION_WITHOUT_LOWERING_WITNESS');
fixture('negative-budget', { trialsUsed: -1 }, 'INVALID_HYPOTHESIS_BUDGET');
fixture('budget-stop', { trialsUsed: 3 }, 'THREE_HYPOTHESES_EXHAUSTED');
fixture('raw-can-be-proposed', {}, 'BOUNDED_WITNESSED_HYPOTHESES');
fixture('real-jdk8-identity-can-be-selected', { release: 8, jdk: jdk8 }, 'BOUNDED_WITNESSED_HYPOTHESES');
fixture('empty-candidate-list', { candidates: [] }, 'NO_NEW_MATERIAL_HYPOTHESIS');
fixture('carry-failed-scope-does-not-rerun-or-promote', {
  replayForbidden: true, exactSavedContext: { disposition: 'COMPILE_FAILED', evidence: 'fixture:exact-key' },
}, 'EXACT_CONTEXT_ALREADY_MEASURED');
check('lambda-flag-needs-witness-and-remains-nonacceptance', 'synthetic-policy', () => {
  const lambda = { ...base.candidates[0], id: 'distinct', kind: 'lambda-no-dedup' };
  assert.equal(decision({ candidates: [lambda] }).hypotheses.length, 0);
  const recommendation = decision({ candidates: [lambda], lambdaDedupWitness: true });
  assert.equal(recommendation.hypotheses[0].proposedFlag, '-XDdeduplicateLambdas=false');
  assert.equal(recommendation.hypotheses[0].ordinaryMatchPromised, false);
}, ['selector.mjs']);
check('cap-three-remaining-budget-deduplicate-and-rank', 'synthetic-policy', () => {
  const candidates = Array.from({ length: 5 }, (_, i) => ({ ...base.candidates[0],
    id: `h${i}`, semanticKey: `fixture-${i}`, basis: i === 4 ? 'same-context-lowering' : 'original-structure' }));
  const recommendation = decision({ candidates });
  assert.equal(recommendation.hypotheses.length, 3);
  assert.equal(recommendation.hypotheses[0].id, 'h4');
  assert.equal(decision({ candidates, trialsUsed: 2 }).hypotheses.length, 1);
  assert.equal(decision({ candidates: [candidates[0], candidates[0]] }).hypotheses.length, 1);
}, ['selector.mjs']);
check('reject-unwitnessed-repair-version-sweep-and-old-context', 'synthetic-policy', () => {
  for (const patch of [
    { kind: 'source-repair' }, { kind: 'alternate-jdk' }, { previouslyMeasured: true },
    { changesOriginalMetadata: true }, { forgesDependency: true }, { witness: null },
  ]) assert.equal(decision({ candidates: [{ ...base.candidates[0], ...patch }] }).hypotheses.length, 0);
}, ['selector.mjs']);

// After-read integrity only: not retrospective pins for historical compilations.
for (const pin of bindings.values()) {
  assert.equal(digest(readFileSync(resolve(root, pin.path))), pin.sha256);
}
const output = {
  schema: 'compiler-hypothesis-metadata-tests-v1',
  command: 'node decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/metadata-test.mjs',
  measuredAtUtc: new Date().toISOString(),
  passed: rows.length, failed: 0, rows,
  targetCompilerInvocations: 0, targetClassesLoadedOrExecuted: 0,
  oldJobsReplayed: 0, freshOracleInvocations: 0, acceptedClientClasses: 0,
  elapsedPerformanceMeasured: false,
  limitation: 'Pure metadata assertions and synthetic caller-attested policy fixtures; no parity or current executable verification.',
  observedFiles: [...bindings.values()],
};
const outputPath = resolve(here, 'metadata-results.json');
assert(!relative(here, outputPath).startsWith('..'));
writeFileSync(outputPath, JSON.stringify(output, null, 2) + '\n');
console.log(JSON.stringify({ passed: output.passed, failed: 0, savedFilesRead: bindings.size,
  output: relative(root, outputPath).replaceAll('\\', '/'), targetCompilerInvocations: 0 }));
