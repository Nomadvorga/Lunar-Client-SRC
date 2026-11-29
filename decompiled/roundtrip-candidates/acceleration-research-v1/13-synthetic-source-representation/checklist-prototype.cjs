'use strict';
// New metadata-only planning prototype. Never compiles, loads, edits, or verifies a class.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const owned = __dirname;
const root = path.resolve(owned, '../../../..');
const base = 'decompiled/roundtrip-candidates/';
const inputs = new Map();
function read(relative) {
  const absolute = path.resolve(root, relative);
  assert(absolute.startsWith(root + path.sep), 'read escapes repository');
  const bytes = fs.readFileSync(absolute);
  inputs.set(relative, {path: relative, bytes: bytes.length,
    sha256: crypto.createHash('sha256').update(bytes).digest('hex')});
  return bytes.toString('utf8').replace(/^\uFEFF/, '');
}
function json(relative) { return JSON.parse(read(relative)); }
function methodFlags(original, candidate) {
  for (const n of [original, candidate]) {
    assert(Number.isInteger(n) && n >= 0 && n <= 0xffff, 'invalid access mask');
  }
  if (original === candidate) return 'EQUAL_ACCESS_ONLY_NOT_ACCEPTANCE';
  if ((original ^ candidate) === 0x1000 && (original & 0x1000)) {
    return 'MISSING_CANDIDATE_SYNTHETIC_NO_JAVA_MODIFIER';
  }
  if ((original ^ candidate) === 0x40) return 'BRIDGE_BIT_MISMATCH_BLOCKED';
  return 'OTHER_ACCESS_MISMATCH_BLOCKED';
}
function deprecatedPair(a, b) {
  for (const x of [a, b]) {
    assert(typeof x.annotation === 'boolean' && typeof x.marker === 'boolean',
      'explicit annotation and marker presence required');
  }
  return a.annotation === b.annotation && a.marker === b.marker
    ? 'EQUAL_DEPRECATION_PRESENCE_ONLY_NOT_ACCEPTANCE'
    : 'DEPRECATION_METADATA_MISMATCH_BLOCKED';
}
function genericForwarder(r) {
  assert(r && r.objectForwarder && r.stringMethod && r.target, 'missing renderer tuples');
  const f = r.objectForwarder;
  if (f.accessHex !== '1001') return 'DIFFERENT_FORWARDER_SHAPE_NOT_THIS_CASE';
  if (f.name !== r.stringMethod.name && r.target.name === r.stringMethod.name) {
    return 'DIFFERENT_NAMES_AND_NONBRIDGE_SYNTHETIC_BLOCKED';
  }
  return 'OTHER_GENERIC_SHAPE_REQUIRES_REVIEW';
}
const cases = [];
function test(name, action) { action(); cases.push({name, result: 'PASS'}); }
test('equal flags never return acceptance', () => assert.equal(methodFlags(0x1041, 0x1041), 'EQUAL_ACCESS_ONLY_NOT_ACCEPTANCE'));
test('padding public synthetic is not public', () => assert.equal(methodFlags(0x1001, 1), 'MISSING_CANDIDATE_SYNTHETIC_NO_JAVA_MODIFIER'));
test('natural bridge has extra bit relative to observed original', () => assert.equal(methodFlags(0x1001, 0x1041), 'BRIDGE_BIT_MISMATCH_BLOCKED'));
test('do not erase public versus private difference', () => assert.equal(methodFlags(0x1001, 0x1002), 'OTHER_ACCESS_MISMATCH_BLOCKED'));
test('reject absent mask', () => assert.throws(() => methodFlags(undefined, 1), /invalid access/));
test('reject out of range mask', () => assert.throws(() => methodFlags(0x10000, 1), /invalid access/));
test('annotation only differs from annotation plus marker', () => assert.equal(deprecatedPair({annotation:true,marker:false},{annotation:true,marker:true}), 'DEPRECATION_METADATA_MISMATCH_BLOCKED'));
test('marker only differs from annotation only', () => assert.equal(deprecatedPair({annotation:false,marker:true},{annotation:true,marker:false}), 'DEPRECATION_METADATA_MISMATCH_BLOCKED'));
test('matching pair does not accept class', () => assert.equal(deprecatedPair({annotation:false,marker:false},{annotation:false,marker:false}), 'EQUAL_DEPRECATION_PRESENCE_ONLY_NOT_ACCEPTANCE'));
test('absent presence observation is not false', () => assert.throws(() => deprecatedPair({annotation:true},{annotation:true,marker:false}), /presence required/));
const syntheticTuple = {objectForwarder:{accessHex:'1001',name:'erased'},stringMethod:{name:'typed'},target:{name:'typed'}};
test('different method names remain explicit blocker', () => assert.equal(genericForwarder(syntheticTuple), 'DIFFERENT_NAMES_AND_NONBRIDGE_SYNTHETIC_BLOCKED'));
test('bridge variant cannot be mislabeled as observed Coordinates', () => assert.equal(genericForwarder({...syntheticTuple,objectForwarder:{accessHex:'1041',name:'erased'}}), 'DIFFERENT_FORWARDER_SHAPE_NOT_THIS_CASE'));
test('missing generic data fails closed', () => assert.throws(() => genericForwarder({}), /missing renderer/));

const flags = json(base + 'hud-editor-v8/evidence/trial-01/member-access-audit.json');
const facts = json(base + 'hud-editor-v8/evidence/trial-01/inverse.facts.json').results[0];
assert.equal(flags.originalMethodCount, 27);
assert.equal(flags.candidateMethodCount, 27);
assert.equal(flags.memberDeltas.length, 27);
assert.equal(facts.baselineFactCount, 401);
assert.equal(facts.candidateFactCount, 401);
assert.equal(facts.equalFactCount, 391);
assert.equal(facts.allDifferenceCount, 10);
assert.equal(facts.allDifferences.length, 10);
assert(facts.allDifferences.every(d => d.fact.endsWith('/declaration') && d.baseline === '4097' && d.candidate === '1'));
const padding = flags.memberDeltas.filter(x => x.originalAccess !== x.candidateAccess).map(x => ({
  name: x.name, descriptor: x.descriptor, originalAccess: x.originalAccess,
  candidateAccess: x.candidateAccess, originalBridge: !!(x.originalAccess & 0x40),
  disposition: methodFlags(x.originalAccess, x.candidateAccess)
}));
assert.equal(padding.length, 10);
assert(padding.every(x => !x.originalBridge));
const coordinates = json(base + 'coordinates-v6/evidence/original-byte-audit.json');
const coordinateDisposition = genericForwarder(coordinates.renderer);
assert.equal(coordinateDisposition, 'DIFFERENT_NAMES_AND_NONBRIDGE_SYNTHETIC_BLOCKED');
assert.equal(coordinates.superclass.method.accessHex, '0401');
assert.equal(coordinates.superclass.methodSignature, '(Z)TT;');
assert(coordinates.renderer.classSignature.endsWith('<Ljava/lang/String;>;'));
const rawDep = json(base + 'client-session-v8/evidence/trials/01-raw/outcome.json');
const fixedDep = json(base + 'client-session-v8/evidence/trials/02-source-branch/outcome.json');
const rawEnum = rawDep.strictReport.results.find(x => x.differences.some(d => d.fact.includes('MOJANG')));
const annotatedEnum = fixedDep.strictReport.results.find(x => x.differences.some(d => d.fact.includes('MOJANG')));
assert(rawEnum && annotatedEnum);
assert(rawEnum.differences.some(d => d.fact.endsWith('/RuntimeVisibleAnnotations') && d.original.includes('Ljava/lang/Deprecated;')));
assert.equal(annotatedEnum.differences.length, 1);
assert(annotatedEnum.differences[0].fact.endsWith('/Deprecated'));
assert.equal(annotatedEnum.differences[0].original, '<absent>');
assert.equal(annotatedEnum.differences[0].recompiled, 'true');
const bridgeSourcePath = base + 'apollo-runtime-v8/sources/com/lunarclient/apollo/event/ReflectiveConsumer.java';
const bridgeSource = read(bridgeSourcePath);
const bridgeText = read(base + 'apollo-runtime-v8/evidence/trials/hypothesis-1/candidate-javap.stdout.txt');
assert(bridgeSource.includes('implements Consumer<T>'));
assert(!bridgeSource.includes('void accept(Object'));
assert(/public void accept\(java\.lang\.Object\);[\s\S]*?flags: ACC_PUBLIC, ACC_BRIDGE, ACC_SYNTHETIC/.test(bridgeText));
const enumReport = json(base + 'hud-switch-field-v5/evidence/real-complete-closure.selected.json');
assert.equal(enumReport.selected, 5);
assert.equal(enumReport.matched, 5);
assert.equal(enumReport.mismatched, 0);
assert.equal(enumReport.unresolved, 0);
assert(enumReport.results.some(x => x.entry.endsWith('$1.class')));
const enumMap = read(base + 'hud-switch-field-v5/mapping.tsv');
assert(enumMap.includes('$SwitchMap$'));
assert(enumMap.includes('HCROHHIRHOCHICRCRIOOHHROIROOHI'));

// Source citations are hashed as consumed evidence; no historical test/tool is invoked.
for (const p of [
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',
  'fabric-mod/tools/deobfuscation/SyntheticApiCompiler.java',
  base + 'hud-switch-field-v5/RESULT.md',
  base + 'hud-editor-v8/RESULT.md',
  base + 'coordinates-v6/RESULT.md',
  base + 'coordinates-v5/sources/trial-03-generic/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java',
  base + 'acceleration-research-v1/README.md'
]) read(p);
const report = {
  schema: 'source-representability-checklist-prototype-v1',
  recordedAt: new Date().toISOString(),
  evidenceKind: 'NEW_METADATA_CHECK_OF_SAVED_FACTS_NOT_NEW_TARGET_MEASUREMENT',
  selfTests: {total:cases.length, passed:cases.length, cases},
  padding: {source:'hud-editor-v8', label:'exact10flags', originalMethodCount:27,
    candidateMethodCount:27, baselineFactCount:401, candidateFactCount:401,
    equalFactCount:391, differingFacts:10, methods:padding,
    historicalStrictStatus:'MISMATCH', freshStrictStatus:null},
  coordinates: {disposition:coordinateDisposition,
    abstractSuperclassMethod:coordinates.superclass.method,
    abstractSuperclassSignature:coordinates.superclass.methodSignature,
    rendererSignature:coordinates.renderer.classSignature,
    objectForwarder:coordinates.renderer.objectForwarder,
    stringMethod:coordinates.renderer.stringMethod,
    target:coordinates.renderer.target,
    opaqueTypeAnnotationLocations:coordinates.remainingClasses.filter(x => x.methodTypeAnnotationOwners.length).map(x => ({entry:x.entry,methods:x.methodTypeAnnotationOwners})),
    freshCompilerOrStrictStatus:null},
  naturalBridge: {sourcePath:bridgeSourcePath, flags:'1041',
    evidence:'SAVED_SOURCE_AND_SAVED_JAVAP_ONLY', acceptanceClaim:false},
  deprecated: {entry:annotatedEnum.entry, site:'field/MOJANG',
    observedOriginal:{annotation:true,marker:false},
    annotatedCandidate:{annotation:true,marker:true},
    disposition:deprecatedPair({annotation:true,marker:false},{annotation:true,marker:true}),
    evidence:'SAVED_TWO_TRIAL_OUTCOMES', freshStrictStatus:null},
  enumHelper:{historicalAdaptedSelected:5,historicalAdaptedMatched:5,
    observedMapping:'package-private static final synthetic int[] name bijection',
    ordinarySourceOnlyMatchClaim:false,freshStrictStatus:null},
  activity:{targetCompilations:0,oracleInvocations:0,historicalTestsReplayed:0,
    targetClassLoads:0,targetClassExecutions:0,classWrites:0,classTransformations:0,
    acceptedClassGains:0},
  limits:[
    'No class parser, instruction analyzer, compiler, oracle, or transformation is implemented here.',
    'Assertions inspect saved observations and new synthetic metadata tuples only.',
    'Matching selected metadata is not class or complete-source acceptance.',
    'Type annotation payloads are opaque; compiler alternatives remain unmeasured.'
  ],
  consumedInputs:[...inputs.values()]
};
const output = path.join(owned, 'prototype-results.json');
assert(!fs.existsSync(output), 'new output required; do not replay completed run');
fs.writeFileSync(output, JSON.stringify(report, null, 2) + '\n', {flag:'wx'});
const saved = JSON.parse(fs.readFileSync(output, 'utf8'));
assert.equal(saved.selfTests.passed, 13);
assert.equal(saved.padding.methods.length, 10);
assert.equal(saved.activity.classWrites, 0);
console.log(JSON.stringify({output:path.relative(root,output).replaceAll('\\','/'),
  syntheticMetadataTests:saved.selfTests.passed,paddingBlockers:saved.padding.methods.length,
  coordinates:saved.coordinates.disposition,deprecated:saved.deprecated.disposition,
  targetCompilations:0,oracleInvocations:0,acceptedClassGains:0}));
