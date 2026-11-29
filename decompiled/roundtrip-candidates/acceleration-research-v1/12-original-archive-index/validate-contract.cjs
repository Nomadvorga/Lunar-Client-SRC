'use strict';
/* Small dependency-free validator for ONLY the JSON Schema keywords used here.
 * This is a synthetic contract test, not a production/general JSON Schema engine. */
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const bytes = fs.readFileSync(path.join(__dirname, 'schema.json'));
const root = JSON.parse(bytes), sha = 'a'.repeat(64), parser = 'b'.repeat(64);
const id = { archiveSha256: sha, centralDirectoryOrdinal: 0 };
function valid(schema, value) {
  if (schema.$ref) return valid(schema.$ref.split('/').slice(1).reduce((o, k) => o[k], root), value);
  if (schema.oneOf && schema.oneOf.filter(s => valid(s, value)).length !== 1) return false;
  if (schema.anyOf && !schema.anyOf.some(s => valid(s, value))) return false;
  if ('const' in schema && JSON.stringify(value) !== JSON.stringify(schema.const)) return false;
  if (schema.enum && !schema.enum.some(v => JSON.stringify(value) === JSON.stringify(v))) return false;
  if (schema.type) {
    const type = v => v === null ? 'null' : Array.isArray(v) ? 'array' : typeof v;
    const matches = t => t === 'integer' ? Number.isSafeInteger(value) : type(value) === t;
    if (!(Array.isArray(schema.type) ? schema.type : [schema.type]).some(matches)) return false;
  }
  if (typeof value === 'number' && (('minimum' in schema && value < schema.minimum) || ('maximum' in schema && value > schema.maximum))) return false;
  if (typeof value === 'string' && ((schema.pattern && !(new RegExp(schema.pattern)).test(value)) ||
      ('minLength' in schema && [...value].length < schema.minLength) || ('maxLength' in schema && [...value].length > schema.maxLength))) return false;
  if (Array.isArray(value)) {
    if ('minItems' in schema && value.length < schema.minItems) return false;
    if (schema.items && !value.every(v => valid(schema.items, v))) return false;
  }
  if (value !== null && typeof value === 'object' && !Array.isArray(value)) {
    if (schema.required && !schema.required.every(k => Object.hasOwn(value, k))) return false;
    for (const [k, v] of Object.entries(value)) {
      if (schema.properties && k in schema.properties) { if (!valid(schema.properties[k], v)) return false; }
      else if (schema.additionalProperties === false) return false;
    }
  }
  return true;
}
const claims = { equivalence: false, runtime: false, sourceIdentity: false, jvmVerification: false, dynamicReferenceCompleteness: 'UNKNOWN' };
const samples = [
  { recordType: 'manifest', schema: 'original-archive-index-v1', state: 'COMMITTED', archiveSha256: sha,
    archiveBytes: 100, parserKey: parser, producerPins: [{ role: 'synthetic', label: 'example-only', sha256: parser, bytes: 1 }],
    limits: { archiveBytes: 131072, centralDirectoryBytes: 16384, entries: 32, nameBytes: 4096, classBytes: 65536,
      expandedClassBytes: 131072, referencesPerClass: 1000, attributeDepth: 32, majorMin: 45, majorMax: 65 },
    coverageProfile: 'SYNTHETIC_EXAMPLE', archiveBinding: { kind: 'OFFLINE_SAVED_INDEX_ONLY', receiptSha256: sha, currentPathVerified: false },
    selection: { catalogComplete: true, allClassPayloadsParsed: true, releasePolicy: 'PHYSICAL_NO_OVERLAY', manifestMultiRelease: null },
    artifacts: [{ role: 'CATALOG', path: 'catalog.jsonl', sha256: sha, bytes: 100, rows: 1, recordType: 'archiveMember' }], claims },
  { recordType: 'archiveMember', id, rawNameBase64: Buffer.from('p/A.class').toString('base64'), decodedName: 'p/A.class',
    nameEncoding: 'ASCII', exactOccurrence: 0, pathStatus: 'SAFE', asciiCaseGroupSha256: null, release: 0, logicalOwner: 'p/A',
    zip: { flags: 0, compression: 0, crc32: '00000000', compressedBytes: 100, uncompressedBytes: 100,
      localHeaderOffset: 0, zip64: false, localCentralAgreement: 'VERIFIED' },
    payload: { status: 'VERIFIED', sha256: sha, computedCrc32: '00000000', bytes: 100 },
    binding: { status: 'PARSED_IDENTITY_MATCH', parserKey: parser, classSha256: sha, declaredOwner: 'p/A' } },
  { recordType: 'classFacts', schema: 'original-class-facts-v1', parserKey: parser, classSha256: sha, bytes: 100,
    owner: 'p/A', major: 61, minor: 0, access: 33, superclass: 'java/lang/Object', interfaces: [], sourceFile: 'A.java',
    fields: [], methods: [], attributes: [], relationships: [], typeReferences: [], memberReferences: [], dynamicReferences: [], bootstraps: [],
    coverage: [{ feature: 'HEADER', status: 'COMPLETE', reason: null }], claims },
  { recordType: 'parseFailure', parserKey: parser, classSha256: sha, bytes: 100, stage: 'HEADER', code: 'UNSUPPORTED_MAJOR', offset: 6 },
  { recordType: 'sourceBinding', sourceInventorySha256: sha, unitKey: parser, sourcePath: 'p/A.java', sourceSha256: sha,
    association: 'FILENAME_HINT', members: [id], receiptSha256: null, completeness: 'UNKNOWN', mode: 'UNCOMPILED', dynamicReferences: 'UNKNOWN' },
  { recordType: 'closureView', schema: 'original-static-closure-view-v1', viewKey: sha, indexManifestSha256: sha,
    sourceInventorySha256: sha, dependencyCatalogPins: [], releasePolicy: 'EXACT_BASE_NO_OVERLAY', closurePolicySha256: parser,
    roots: [id], selectedUnits: [], edges: [], blockers: [], status: 'UNKNOWN_COVERAGE', claims }
];
const outcomes = [];
function test(id, fn) { try { fn(); outcomes.push({ id, status: 'PASS' }); } catch (e) { outcomes.push({ id, status: 'FAIL', error: e.message }); } }
test('every_local_reference_resolves', () => {
  function walk(value) {
    if (!value || typeof value !== 'object') return;
    if (value.$ref) { assert(value.$ref.startsWith('#/')); assert(value.$ref.split('/').slice(1).reduce((o, k) => o[k], root)); }
    Object.values(value).forEach(walk);
  }
  walk(root);
});
for (const sample of samples) test(sample.recordType + '_shape_accepted', () => assert(valid(root, sample)));
test('extra_identity_field_rejected', () => assert(!valid(root, { ...samples[1], normalizedLowercaseOwner: 'p/a' })));
test('missing_parser_key_rejected', () => { const value = { ...samples[2] }; delete value.parserKey; assert(!valid(root, value)); });
test('string_class_version_rejected', () => assert(!valid(root, { ...samples[2], major: '61' })));
test('dynamic_completeness_false_claim_rejected', () => assert(!valid(root, { ...samples[2], claims: { ...claims, dynamicReferenceCompleteness: 'COMPLETE' } })));
test('source_hint_completion_invented_enum_rejected', () => assert(!valid(root, { ...samples[4], completeness: 'PROVEN_BY_DOLLAR_PREFIX' })));
test('partial_manifest_state_rejected', () => assert(!valid(root, { ...samples[0], state: 'STAGING' })));
const output = { schema: 'original-archive-index-contract-tests-v1', schemaSha256: crypto.createHash('sha256').update(bytes).digest('hex'),
  passed: outcomes.filter(v => v.status === 'PASS').length, failed: outcomes.filter(v => v.status === 'FAIL').length,
  scope: 'NEW synthetic wire-shape tests; no semantic-invariant or production JSON Schema conformance claim', tests: outcomes,
  originalArchivesOpened: 0, jvmStarted: false };
fs.writeFileSync(path.join(__dirname, 'schema-checks.json'), JSON.stringify(output, null, 2) + '\n', { flag: 'wx' });
fs.writeFileSync(path.join(__dirname, 'synthetic-wire-examples.jsonl'), samples.map(s => JSON.stringify(s)).join('\n') + '\n', { flag: 'wx' });
console.log(JSON.stringify({ passed: output.passed, failed: output.failed, originalArchivesOpened: 0, jvmStarted: false }));
if (output.failed) process.exitCode = 1;
