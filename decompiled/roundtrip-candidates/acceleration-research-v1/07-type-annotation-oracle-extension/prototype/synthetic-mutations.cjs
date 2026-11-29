'use strict';

// NEW fixtures: bytes assembled here, never reads client classes or old fixtures.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const p = require('./type-annotations-v2-prototype.cjs');
const rows = [];
const u1 = n => Buffer.from([n]);
const u2 = n => Buffer.from([(n >>> 8) & 255, n & 255]);
const u4 = n => Buffer.from([(n >>> 24) & 255, (n >>> 16) & 255, (n >>> 8) & 255, n & 255]);
const cat = (...parts) => Buffer.concat(parts.flat());
function pool(prefix = 0) {
  const cp = [null], index = {};
  for (let i = 0; i < prefix; i++) cp.push({ tag: 1, text: `unused${i}` });
  const add = (name, entry) => { index[name] = cp.length; cp.push(entry); };
  for (const [name, text] of Object.entries({ V: p.VISIBLE, I: p.INVISIBLE, A: 'Ltest/A;', B: 'Ltest/B;',
    a: 'a', b: 'b', text: 'nul\0surrogate\ud800', enum: 'Ltest/E;', enumName: 'ONE',
    void: 'V', array: '[[Ljava/lang/String;', badDesc: 'Q', primitive: 'I',
    badName: 'x/y', unknown: 'OpaqueExtension' })) add(name, { tag: 1, text });
  for (const [name, bits] of Object.entries({ one: '00000001', two: '00000002', minus: 'ffffffff' })) add(name, { tag: 3, bits });
  for (const [name, bits] of Object.entries({ f0: '00000000', fn0: '80000000', fnan1: '7fc00001', fnan2: '7fc00002' })) add(name, { tag: 4, bits });
  add('long', { tag: 5, bits: 'fedcba9876543210' }); cp.push(null);
  add('double', { tag: 6, bits: '7ff8000000000001' }); cp.push(null);
  add('stringWrongTag', { tag: 8, text: 'not Utf8' });
  return { cp, index };
}
const P = pool(), Q = pool(11);
function ctx(kind, overrides = {}) {
  return { kind, major: 61, minor: 0, name: 'm', static: false, parameterCount: 2,
    exceptionCount: 1, bounds: [[0, 1], [1]], hasSuper: true, interfaceCount: 2, isInterface: false,
    code: { length: 12, maxStack: 2, maxLocals: 3, boundaries: { 0: 0, 3: 1, 6: 2, 9: 3, 11: 4, 12: 5 },
      opcodes: { 0: 187, 3: 193, 6: 186, 9: 192, 11: 177 },
      instructions: [[187, 'Class:test/X'], [193, 'Class:test/X'], [186, 'bootstrap:test'],
        [192, 'Class:test/X'], [177]], handlers: [[0, 3, 4, 'test/E'], [0, 3, 4, 'test/E']] }, ...overrides };
}
function ann(pairs = [], type = 'A', pack = P) {
  return cat(u2(pack.index[type]), u2(pairs.length), pairs.map(([name, value]) => cat(u2(pack.index[name]), value)));
}
function ev(tag, name = 'one', pack = P) { return cat(u1(tag.charCodeAt(0)), u2(pack.index[name])); }
function ta(t, info = Buffer.alloc(0), steps = [], a = ann()) {
  return cat(u1(t), info, u1(steps.length), steps.map(([k, x]) => cat(u1(k), u1(x))), a);
}
function table(attributes, pack = P) {
  return cat(u2(attributes.length), attributes.map(([kind, payload]) => cat(u2(pack.index[kind]), u4(payload.length), payload)));
}
const attrs = (annotations, kind = 'V', pack = P) => table([[kind, cat(u2(annotations.length), annotations)]], pack);
const fragment = (t = 0x13, info = Buffer.alloc(0), steps = [], a = ann(), kind = 'V') => attrs([ta(t, info, steps, a)], kind);
function parse(bytes, context = ctx('FIELD'), pack = P, options) { return p.parseAttributeTable(bytes, pack.cp, context, options); }
function compare(a, z, ca = ctx('FIELD'), cz = ca, pa = P, pz = P, options) {
  return p.compare(a, pa.cp, ca, z, pz.cp, cz, options);
}
function test(id, fn) {
  try { fn(); rows.push({ id, passed: true }); }
  catch (e) { rows.push({ id, passed: false, error: e.stack }); }
}
function rejects(fn, code) {
  assert.throws(fn, error => error instanceof p.Refusal && (!code || error.code === code));
}
function different(a, z, ca, cz, pa, pz) {
  const r = compare(a, z, ca, cz, pa, pz);
  assert.equal(r.status, 'ANNOTATION_DIFFERENT'); assert.equal(r.annotation_equal, false);
}
const targetInfos = {
  0x00: u1(0), 0x01: u1(0), 0x10: u2(65535), 0x11: cat(u1(0), u1(0)), 0x12: cat(u1(0), u1(1)),
  0x13: Buffer.alloc(0), 0x14: Buffer.alloc(0), 0x15: Buffer.alloc(0), 0x16: u1(1), 0x17: u2(0),
  0x40: cat(u2(1), u2(0), u2(12), u2(2)), 0x41: cat(u2(1), u2(3), u2(6), u2(1)),
  0x42: u2(0), 0x43: u2(3), 0x44: u2(0), 0x45: u2(6), 0x46: u2(6),
  0x47: cat(u2(9), u1(0)), 0x48: cat(u2(0), u1(2)), 0x49: cat(u2(6), u1(1)),
  0x4a: cat(u2(6), u1(0)), 0x4b: cat(u2(6), u1(3))
};

for (const [hex, kind] of Object.entries(p.TARGETS)) {
  const t = Number(hex), bytes = fragment(t, targetInfos[t]), context = ctx(kind), label = t.toString(16).padStart(2, '0');
  test(`target-${label}-both-visibilities`, () => {
    for (const v of ['V', 'I']) {
      const parsed = parse(fragment(t, targetInfos[t], [], ann(), v), context);
      assert.equal(Object.values(parsed.value.facts)[0][0][0][0], t);
    }
  });
  for (const wrong of ['CLASS', 'FIELD', 'METHOD', 'CODE'].filter(k => k !== kind)) {
    test(`target-${label}-wrong-context-${wrong}`, () => rejects(() => parse(bytes, ctx(wrong)), 'MALFORMED'));
  }
  // Every strict prefix of this newly constructed union fixture must fail closed.
  test(`target-${label}-every-prefix`, () => {
    for (let n = 0; n < bytes.length; n++) rejects(() => parse(bytes.subarray(0, n), context));
  });
}
for (const t of [2, 0x0f, 0x18, 0x3f, 0x4c, 0xff]) {
  test(`reserved-target-${t}`, () => rejects(() => parse(fragment(t)), 'MALFORMED'));
}
test('missing-versus-empty-attribute', () => different(table([]), attrs([])));
test('visible-versus-invisible', () => different(fragment(), fragment(0x13, Buffer.alloc(0), [], ann(), 'I')));
test('attribute-order-only-does-not-matter', () => {
  const v = cat(u2(1), ta(0x13)), i = cat(u2(0));
  assert.equal(parse(table([['V', v], ['I', i]])).canonical, parse(table([['I', i], ['V', v]])).canonical);
});
test('annotation-order-preserved', () => different(attrs([ta(0x13), ta(0x13, Buffer.alloc(0), [], ann([], 'B'))]),
  attrs([ta(0x13, Buffer.alloc(0), [], ann([], 'B')), ta(0x13)])));
test('duplicate-annotations-retained', () => assert.equal(parse(attrs([ta(0x13), ta(0x13)])).value.facts[p.VISIBLE].length, 2));
test('element-pair-order-preserved', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('I')], ['b', ev('I', 'two')]])),
  fragment(0x13, Buffer.alloc(0), [], ann([['b', ev('I', 'two')], ['a', ev('I')]]))));
test('duplicate-element-names-rejected', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('I')], ['a', ev('I')]]))), 'MALFORMED'));
test('CP-permutation-equal', () => {
  const a = fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('s', 'text')]]));
  const z = attrs([ta(0x13, Buffer.alloc(0), [], ann([['a', ev('s', 'text', Q)]], 'A', Q))], 'V', Q);
  assert.equal(compare(a, z, undefined, undefined, P, Q).status, 'SUPPLEMENTAL_FRAGMENT_EQUAL');
});
for (const tag of ['B', 'C', 'I', 'S', 'Z', 'D', 'F', 'J', 's']) {
  const name = tag === 'D' ? 'double' : tag === 'F' ? 'fnan1' : tag === 'J' ? 'long' : tag === 's' ? 'text' : 'one';
  test(`scalar-${tag}-parse`, () => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev(tag, name)]]))));
  test(`scalar-${tag}-wrong-CP-tag`, () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev(tag, 'stringWrongTag')]]))), 'INVALID_CP'));
}
test('element-tags-distinct', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('B')]])), fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('I')]]))));
test('float-signed-zero-distinct', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('F', 'f0')]])), fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('F', 'fn0')]]))));
test('float-NaN-payload-distinct', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('F', 'fnan1')]])), fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('F', 'fnan2')]]))));
test('boolean-raw-integer-not-narrowed', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('Z')]])), fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('Z', 'two')]]))));
test('enum-value', () => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(101), u2(P.index.enum), u2(P.index.enumName))]]))));
for (const name of ['void', 'array', 'primitive']) test(`class-literal-${name}`, () => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('c', name)]]))));
test('nested-annotation', () => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(64), ann([['b', ev('I')]], 'B'))]]))));
test('array-order-preserved', () => different(fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(91), u2(2), ev('I'), ev('I', 'two'))]])),
  fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(91), u2(2), ev('I', 'two'), ev('I'))]]))));
for (const tag of [0, 33, 81, 255]) test(`unknown-element-${tag}`, () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', u1(tag)]]))), 'MALFORMED'));
for (const index of [0, P.cp.length, P.index.long + 1]) test(`bad-CP-index-${index}`, () => rejects(() => parse(attrs([ta(0x13, Buffer.alloc(0), [], cat(u2(index), u2(0)))])), 'INVALID_CP'));
for (const name of ['primitive', 'array', 'badDesc']) test(`annotation-object-descriptor-${name}`, () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([], name))), 'MALFORMED'));
test('enum-object-descriptor', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(101), u2(P.index.primitive), u2(P.index.enumName))]]))), 'MALFORMED'));
test('class-invalid-descriptor', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', ev('c', 'badDesc')]]))), 'MALFORMED'));
test('invalid-element-name', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['badName', ev('I')]]))), 'MALFORMED'));
for (const step of [[0, 0], [1, 0], [2, 0], [3, 255]]) test(`path-${step.join('-')}`, () => parse(fragment(0x13, Buffer.alloc(0), [step])));
for (const step of [[0, 1], [1, 2], [2, 3], [4, 0], [255, 0]]) test(`invalid-path-${step.join('-')}`, () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [step])), 'MALFORMED'));
test('path-order-preserved', () => different(fragment(0x13, Buffer.alloc(0), [[3, 0], [0, 0]]), fragment(0x13, Buffer.alloc(0), [[0, 0], [3, 0]])));
test('maximum-255-path-steps', () => parse(fragment(0x13, Buffer.alloc(0), Array.from({ length: 255 }, () => [0, 0]))));
test('absent-class-bound-slot-zero', () => rejects(() => parse(fragment(0x11, cat(u1(1), u1(0))), ctx('CLASS')), 'CONTEXT_UNPROVEN'));
test('first-interface-bound-is-one', () => parse(fragment(0x11, cat(u1(1), u1(1))), ctx('CLASS')));
test('missing-signature-type-parameter', () => rejects(() => parse(fragment(0, u1(0)), ctx('CLASS', { bounds: [] })), 'CONTEXT_UNPROVEN'));
test('type-parameter-upper-bound', () => rejects(() => parse(fragment(1, u1(2)), ctx('METHOD')), 'CONTEXT_UNPROVEN'));
test('interface-super-sentinel', () => rejects(() => parse(fragment(0x10, u2(65535)), ctx('CLASS', { isInterface: true })), 'CONTEXT_UNPROVEN'));
test('supertype-interface-index-outside', () => rejects(() => parse(fragment(0x10, u2(2)), ctx('CLASS')), 'CONTEXT_UNPROVEN'));
test('supertype-interface-last-index', () => parse(fragment(0x10, u2(1)), ctx('CLASS')));
test('static-receiver', () => rejects(() => parse(fragment(0x15), ctx('METHOD', { static: true })), 'MALFORMED'));
test('constructor-result-target', () => parse(fragment(0x14), ctx('METHOD', { name: '<init>' })));
test('class-initializer-result-target', () => rejects(() => parse(fragment(0x14), ctx('METHOD', { name: '<clinit>' })), 'MALFORMED'));
test('formal-index-is-not-local-slot', () => rejects(() => parse(fragment(0x16, u1(2)), ctx('METHOD')), 'CONTEXT_UNPROVEN'));
test('formal-index-no-implicit-receiver-shift', () => assert.equal(parse(fragment(0x16, u1(0)), ctx('METHOD')).value.facts[p.VISIBLE][0][0][1][0], 0));
test('throws-index-outside', () => rejects(() => parse(fragment(0x17, u2(1)), ctx('METHOD')), 'CONTEXT_UNPROVEN'));
for (const t of [0x40, 0x41]) {
  test(`local-${t}-empty-table`, () => parse(fragment(t, u2(0)), ctx('CODE')));
  test(`local-${t}-zero-length`, () => parse(fragment(t, cat(u2(1), u2(3), u2(0), u2(2))), ctx('CODE')));
  test(`local-${t}-start-at-end-rejected`, () => rejects(() => parse(fragment(t, cat(u2(1), u2(12), u2(0), u2(0))), ctx('CODE')), 'MALFORMED'));
  test(`local-${t}-range-overflow`, () => rejects(() => parse(fragment(t, cat(u2(1), u2(3), u2(65535), u2(0))), ctx('CODE')), 'MALFORMED'));
  test(`local-${t}-slot-outside`, () => rejects(() => parse(fragment(t, cat(u2(1), u2(0), u2(3), u2(3))), ctx('CODE')), 'MALFORMED'));
}
test('local-range-order-preserved', () => {
  const a = cat(u2(0), u2(3), u2(0)), z = cat(u2(3), u2(3), u2(1));
  different(fragment(0x40, cat(u2(2), a, z)), fragment(0x40, cat(u2(2), z, a)), ctx('CODE'));
});
test('duplicate-catch-entry-ordinals-distinct', () => different(fragment(0x42, u2(0)), fragment(0x42, u2(1)), ctx('CODE')));
test('catch-index-outside', () => rejects(() => parse(fragment(0x42, u2(2)), ctx('CODE')), 'MALFORMED'));
for (const t of [0x43, 0x44, 0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b]) {
  for (const pc of [1, 12, 65535]) test(`offset-${t}-${pc}-rejected`, () => rejects(() => parse(fragment(t, cat(u2(pc), t >= 0x47 ? u1(0) : [])), ctx('CODE')), 'MALFORMED'));
}
test('instanceof-wrong-opcode', () => rejects(() => parse(fragment(0x43, u2(0)), ctx('CODE')), 'MALFORMED'));
test('new-wrong-opcode', () => rejects(() => parse(fragment(0x44, u2(3)), ctx('CODE')), 'MALFORMED'));
for (const op of [188, 189, 197]) test(`allocation-family-${op}`, () => { const c = ctx('CODE'); c.code.opcodes[0] = op; parse(fragment(0x44, u2(0)), c); });
for (const t of [0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b]) test(`expression-${t}-qualifier-start-not-final-invoke`, () => {
  const c = ctx('CODE'); c.code.opcodes[0] = 42;
  parse(fragment(t, cat(u2(0), t >= 0x47 ? u1(0) : [])), c);
});
test('ldc-width-offset-label-normalization', () => {
  const c = ctx('CODE'), z = ctx('CODE');
  z.code.length = 13; z.code.boundaries = { 0: 0, 4: 1, 7: 2, 10: 3, 12: 4, 13: 5 };
  z.code.opcodes = { 0: 187, 4: 193, 7: 186, 10: 192, 12: 177 };
  // Decoder outputs deliberately identical canonical core facts. This does not test a decoder.
  assert.equal(compare(fragment(0x47, cat(u2(9), u1(0))), fragment(0x47, cat(u2(10), u1(0))), c, z).status, 'SUPPLEMENTAL_FRAGMENT_EQUAL');
});
test('changed-instruction-context-refuses-equality', () => {
  const c = ctx('CODE'), z = ctx('CODE'); z.code.instructions[0] = [0];
  different(fragment(0x47, cat(u2(9), u1(0))), fragment(0x47, cat(u2(9), u1(0))), c, z);
});
test('changed-max-stack-context-refuses-equality', () => { const c = ctx('CODE'), z = ctx('CODE'); z.code.maxStack++;
  different(fragment(0x43, u2(3)), fragment(0x43, u2(3)), c, z); });
test('type-argument-byte-preserved', () => different(fragment(0x49, cat(u2(6), u1(0))), fragment(0x49, cat(u2(6), u1(255))), ctx('CODE')));
test('duplicate-attribute', () => rejects(() => parse(table([['V', u2(0)], ['V', u2(0)]])), 'MALFORMED'));
test('unknown-attribute-not-ignored', () => rejects(() => parse(table([['unknown', u2(0)]])), 'UNSUPPORTED'));
for (const major of [51, 70]) test(`unsupported-major-${major}`, () => rejects(() => parse(fragment(), ctx('FIELD', { major })), 'UNSUPPORTED'));
test('preview-rejected', () => rejects(() => parse(fragment(), ctx('FIELD', { minor: 65535 })), 'UNSUPPORTED'));
test('record-component-explicitly-deferred', () => rejects(() => parse(fragment(), ctx('RECORD_COMPONENT')), 'UNSUPPORTED'));
test('attribute-u4-length-no-signed-wrap', () => rejects(() => parse(cat(u2(1), u2(P.index.V), u4(0xffffffff), u2(0))), 'RESOURCE_LIMIT'));
test('declared-length-underflow', () => rejects(() => parse(cat(u2(1), u2(P.index.V), u4(1), u2(0))), 'MALFORMED'));
test('payload-trailing-byte', () => rejects(() => parse(table([['V', cat(u2(0), u1(0))]])), 'MALFORMED'));
test('attribute-table-trailing-byte', () => rejects(() => parse(cat(fragment(), u1(0))), 'MALFORMED'));
test('annotation-count-overrun', () => rejects(() => parse(table([['V', u2(65535)]])), 'MALFORMED'));
test('pair-count-overrun', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], cat(u2(P.index.A), u2(65535)))), 'MALFORMED'));
test('array-count-overrun', () => rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', cat(u1(91), u2(65535))]]))), 'MALFORMED'));
test('resource-node-limit', () => rejects(() => parse(fragment(), undefined, undefined, { limits: { nodes: 1 } }), 'RESOURCE_LIMIT'));
test('resource-attribute-limit', () => rejects(() => parse(fragment(), undefined, undefined, { limits: { attribute: 1 } }), 'RESOURCE_LIMIT'));
test('resource-symbol-limit', () => rejects(() => parse(fragment(), undefined, undefined, { limits: { symbol: 1 } }), 'RESOURCE_LIMIT'));
test('resource-total-symbol-limit', () => rejects(() => parse(fragment(), undefined, undefined, { limits: { symbols: 1 } }), 'RESOURCE_LIMIT'));
test('resource-output-byte-limit', () => rejects(() => parse(fragment(), undefined, undefined, { limits: { output: 1 } }), 'RESOURCE_LIMIT'));
test('resource-recursion-limit', () => {
  let v = ev('I'); for (let n = 0; n < 70; n++) v = cat(u1(91), u2(1), v);
  rejects(() => parse(fragment(0x13, Buffer.alloc(0), [], ann([['a', v]]))), 'RESOURCE_LIMIT');
});
test('both-sides-malformed-never-equal', () => {
  const r = compare(Buffer.alloc(0), Buffer.alloc(0)); assert.equal(r.status, 'UNRESOLVED'); assert.equal(r.annotation_equal, false);
});
test('all-claims-remain-supplemental', () => {
  const r = compare(fragment(), fragment()); assert.equal(r.status, 'SUPPLEMENTAL_FRAGMENT_EQUAL');
  for (const key of ['strict_match_proven', 'runtime_proven', 'whole_client_proven']) assert.equal(r[key], false);
  assert.equal(r.client_classes_added, 0);
});

const sha = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const report = { schema: 'acceleration-research-agent07-new-synthetic-tests-v1',
  fixture_origin: 'only new in-memory metadata fragments assembled in this script',
  node_version: process.version, command: 'node prototype/synthetic-mutations.cjs',
  historical_suites_executed: false, target_compilers_executed: false, original_or_generated_client_classes_read: false,
  target_classes_loaded_or_executed: false, strict_match_proven: false, runtime_proven: false,
  client_classes_added: 0, full_oracle_compatibility_measured: false,
  inputs: ['type-annotations-v2-prototype.cjs', 'synthetic-mutations.cjs'].map(name => ({ path: `prototype/${name}`, sha256: sha(path.join(__dirname, name)) })),
  test_count: rows.length, passed: rows.filter(r => r.passed).length, failed: rows.filter(r => !r.passed).length, tests: rows };
const destination = path.join(__dirname, '..', 'synthetic-test-results.json');
fs.writeFileSync(destination, JSON.stringify(report, null, 2) + '\n');
console.log(JSON.stringify({ test_count: report.test_count, passed: report.passed, failed: report.failed, report: destination,
  failures: rows.filter(r => !r.passed) }));
process.exitCode = report.failed ? 1 : 0;
