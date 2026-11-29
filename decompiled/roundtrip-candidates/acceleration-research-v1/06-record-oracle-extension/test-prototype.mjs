import assert from 'node:assert/strict';
import { writeFileSync, readFileSync } from 'node:fs';
import { parseRecordFragment as parse, compareRecordFragments as compare, POLICY, LIMITS } from './record-metadata-prototype.mjs';

// Only new synthetic metadata is used. No class archive/classfile is opened.
const here = name => new URL(name, import.meta.url);
const cat = (...xs) => Buffer.concat(xs);
const u1 = n => Buffer.from([n]);
const u2 = n => { const b = Buffer.alloc(2); b.writeUInt16BE(n); return b; };
const u4 = n => { const b = Buffer.alloc(4); b.writeUInt32BE(n); return b; };
function mutf8(s) {
  const b = [];
  for (let i = 0; i < s.length; i++) {
    const c = s.charCodeAt(i);
    if (c >= 1 && c <= 127) b.push(c);
    else if (c <= 2047) b.push(0xc0 | c >> 6, 0x80 | c & 63);
    else b.push(0xe0 | c >> 12, 0x80 | c >> 6 & 63, 0x80 | c & 63);
  }
  return Buffer.from(b).toString('hex');
}
function fixture(components = [], options = {}) {
  const pool = [null], utf = new Map();
  function U(s) {
    if (!utf.has(s)) { utf.set(s, pool.length); pool.push({ tag: 1, mutf8_hex: mutf8(s) }); }
    return utf.get(s);
  }
  function N(tag, bits) {
    const index = pool.length; pool.push({ tag, bits }); if (tag >= 5) pool.push(null); return index;
  }
  for (const s of options.prepend ?? []) U(s);
  function E(e) {
    const t = e.tag, tags = { B: 3, C: 3, I: 3, S: 3, Z: 3, D: 6, F: 4, J: 5 };
    let data;
    if (Object.hasOwn(tags, t)) data = u2(N(tags[t], e.value));
    else if (t === 's' || t === 'c') data = u2(U(e.value));
    else if (t === 'e') data = cat(u2(U(e.value.type)), u2(U(e.value.name)));
    else if (t === '@') data = A(e.value);
    else if (t === '[') data = cat(u2(e.value.length), ...e.value.map(E));
    else data = Buffer.alloc(0);
    return cat(u1(t.charCodeAt(0)), data);
  }
  function A(a) { return cat(u2(U(a.type)), u2(a.elements.length), ...a.elements.map(([name, e]) => cat(u2(U(name)), E(e)))); }
  function attribute(a) {
    const name = U(a.name); let payload;
    if (Object.hasOwn(a, 'raw')) payload = Buffer.from(a.raw, 'hex');
    else if (a.name === 'Signature') payload = u2(U(a.value));
    else if (a.name.includes('TypeAnnotations')) {
      payload = cat(u2(a.value.length), ...a.value.map(v => cat(u1(v.target ?? 0x13), u1(v.path.length),
        ...v.path.map(([kind, arg]) => cat(u1(kind), u1(arg))), A(v.annotation))));
    } else payload = cat(u2(a.value.length), ...a.value.map(A));
    return cat(u2(name), u4(payload.length), payload);
  }
  const recordName = U('Record');
  const payload = cat(u2(components.length), ...components.map(c => {
    const name = U(c.name), desc = U(c.descriptor), attrs = c.attributes ?? [];
    return cat(u2(name), u2(desc), u2(attrs.length), ...attrs.map(attribute));
  }));
  return { major: options.major ?? 61, minor: options.minor ?? 0, context: options.context ?? 'class', pool,
    record_attribute_hex: options.absent ? null : cat(u2(recordName), u4(payload.length), payload).toString('hex') };
}
const C = (name = 'value', descriptor = 'I', attributes = []) => ({ name, descriptor, attributes });
const AN = (type = 'Ltest/Anno;', elements = []) => ({ type, elements });
const AV = (name, value = []) => ({ name, value });
const SIG = value => ({ name: 'Signature', value });
const clone = x => structuredClone(x);
const plain = fixture([C('first'), C('second', 'Ljava/lang/String;')]);
const zero = fixture();
const absent = fixture([], { absent: true });
const tags = [
  ['byteValue', { tag: 'B', value: 'ffffffff' }], ['charValue', { tag: 'C', value: '00000041' }],
  ['doubleValue', { tag: 'D', value: '7ff8000000000001' }], ['floatValue', { tag: 'F', value: '7fc00001' }],
  ['intValue', { tag: 'I', value: '12345678' }], ['longValue', { tag: 'J', value: 'fedcba9876543210' }],
  ['shortValue', { tag: 'S', value: '00007fff' }], ['booleanValue', { tag: 'Z', value: '00000001' }],
  ['stringValue', { tag: 's', value: 'zero\u0000; supplementary \ud83d\ude80; isolated \ud800' }],
  ['enumValue', { tag: 'e', value: { type: 'Ltest/Mode;', name: 'FIRST' } }],
  ['classValue', { tag: 'c', value: 'V' }], ['nestedValue', { tag: '@', value: AN('Ltest/Nested;') }],
  ['arrayValue', { tag: '[', value: [{ tag: 's', value: 'one' }, { tag: 's', value: 'two' }] }],
];
const allAttributes = [
  SIG('[Ltest/Outer<Ljava/lang/String;>.Inner<+Ljava/util/List<Ljava/lang/String;>;>;'),
  AV('RuntimeVisibleAnnotations', [AN('Ltest/Anno;', tags), AN('Ltest/Second;')]),
  AV('RuntimeInvisibleAnnotations', [AN('Ltest/Hidden;')]),
  AV('RuntimeVisibleTypeAnnotations', [{ path: [[0, 0], [1, 0], [3, 0], [2, 0], [3, 0]], annotation: AN('Ltest/TypeUse;') }]),
  AV('RuntimeInvisibleTypeAnnotations', [{ path: [], annotation: AN('Ltest/HiddenTypeUse;') }]),
];
const full = fixture([C('complex', '[Ltest/Outer$Inner;', allAttributes)]);
const savedFixtures = { schema_version: 1, synthetic_only: true, whole_classfile: false,
  fixtures: { absent, zero, plain, all_component_attributes: full,
    pool_shifted: fixture([C('complex', '[Ltest/Outer$Inner;', allAttributes)], { prepend: ['unused', 'second-unused'] }),
    unknown_component_attribute: fixture([C('value', 'I', [{ name: 'VendorComponent', raw: '0001ff' }])]) } };
writeFileSync(here('synthetic-fixtures.json'), JSON.stringify(savedFixtures, null, 2) + '\n');
writeFileSync(here('zero.record-attribute.bin'), Buffer.from(zero.record_attribute_hex, 'hex'));
writeFileSync(here('annotated.record-attribute.bin'), Buffer.from(full.record_attribute_hex, 'hex'));
// Exercise persisted fixtures, not just generator objects.
const persisted = JSON.parse(readFileSync(here('synthetic-fixtures.json'), 'utf8'));
const results = [];
function test(name, action) {
  try { const detail = action(); results.push({ name, passed: true, ...(detail ? { detail } : {}) }); }
  catch (error) { results.push({ name, passed: false, error: String(error.stack ?? error) }); }
}
function parsed(x) { const r = parse(x); assert.equal(r.status, 'PROTOTYPE_METADATA_PARSED', JSON.stringify(r)); return r; }
function refused(x, reason) {
  const r = parse(x); assert.equal(r.status, 'PROTOTYPE_METADATA_UNRESOLVED', JSON.stringify(r));
  if (reason) assert.equal(r.reason, reason, JSON.stringify(r)); return r;
}
function equal(a, b) { assert.equal(compare(a, b).status, 'PROTOTYPE_METADATA_EQUAL'); }
function different(a, b) { assert.equal(compare(a, b).status, 'PROTOTYPE_METADATA_DIFFERENT'); }
function mutateBytes(x, action) { const y = clone(x), b = Buffer.from(y.record_attribute_hex, 'hex'); action(b); y.record_attribute_hex = b.toString('hex'); return y; }
function changeUtf(x, oldText, newText) {
  const y = clone(x), e = y.pool.find(e => e?.tag === 1 && e.mutf8_hex === mutf8(oldText));
  assert.ok(e, oldText); e.mutf8_hex = mutf8(newText); return y;
}
test('persisted complete metadata parses, all 13 annotation value tags retained', () => {
  const r = parsed(persisted.fixtures.all_component_attributes);
  assert.equal(r.facts.record_components[0].attributes.length, 5);
  const a = r.facts.record_components[0].attributes.find(a => a.name === 'RuntimeVisibleAnnotations');
  assert.equal(a.value[0].elements.length, 13); assert.equal(a.value[0].elements[8].value.value, tags[8][1].value);
});
test('absence and present-empty are different', () => different(absent, zero));
test('identical supported metadata equal, strict proof remains false', () => { equal(full, clone(full)); assert.equal(compare(full, full).strict_match_proven, false); });
test('CP renumbering and unused UTF8 slots do not affect resolved facts', () => equal(full, persisted.fixtures.pool_shifted));
test('component declaration order remains significant', () => different(plain, fixture([C('second', 'Ljava/lang/String;'), C('first')])));
test('component name mutation differs', () => different(plain, changeUtf(plain, 'first', 'renamed')));
test('component descriptor mutation differs', () => different(plain, changeUtf(plain, 'I', 'J')));
test('component attribute physical order is irrelevant after exact parsing', () => equal(full, fixture([C('complex', '[Ltest/Outer$Inner;', [...allAttributes].reverse())])));
test('signature text mutation differs without erasure normalization', () => different(full, changeUtf(full, allAttributes[0].value, allAttributes[0].value.replace('Ljava/lang/String;', 'Ljava/lang/Object;'))));
test('missing signature differs from present signature', () => different(full, fixture([C('complex', '[Ltest/Outer$Inner;', allAttributes.slice(1))])));
test('empty annotations attribute is not an absent attribute', () => different(fixture([C()]), fixture([C('value', 'I', [AV('RuntimeVisibleAnnotations')])])));
test('annotation table order remains significant', () => {
  const attrs = clone(allAttributes); attrs[1].value.reverse(); different(full, fixture([C('complex', '[Ltest/Outer$Inner;', attrs)]));
});
test('annotation element-pair order remains conservatively significant', () => {
  const attrs = clone(allAttributes); attrs[1].value[0].elements.reverse(); different(full, fixture([C('complex', '[Ltest/Outer$Inner;', attrs)]));
});
test('annotation array order remains significant', () => {
  const attrs = clone(allAttributes); attrs[1].value[0].elements[12][1].value.reverse(); different(full, fixture([C('complex', '[Ltest/Outer$Inner;', attrs)]));
});
test('visible versus invisible declaration annotations differ', () => different(fixture([C('x', 'I', [AV('RuntimeVisibleAnnotations', [AN()])])]), fixture([C('x', 'I', [AV('RuntimeInvisibleAnnotations', [AN()])])])));
test('visible versus invisible type annotations differ', () => different(fixture([C('x', 'I', [AV('RuntimeVisibleTypeAnnotations', [{ path: [], annotation: AN() }])])]), fixture([C('x', 'I', [AV('RuntimeInvisibleTypeAnnotations', [{ path: [], annotation: AN() }])])])));
for (const [tag, bits, changed] of [['F', '00000000', '80000000'], ['D', '0000000000000000', '8000000000000000'], ['F', '7fc00001', '7fc00002'], ['D', '7ff8000000000001', '7ff8000000000002'], ['J', 'ffffffffffffffff', 'fffffffffffffffe']]) {
  test(`numeric bit identity ${tag} ${bits}`, () => {
    const f = value => fixture([C('x', 'I', [AV('RuntimeVisibleAnnotations', [AN('Ltest/Anno;', [['n', { tag, value }]])])])]); different(f(bits), f(changed));
  });
}
test('all strict prefixes of complete attribute are refused', () => {
  const count = full.record_attribute_hex.length / 2;
  for (let i = 0; i < count; i++) refused({ ...full, record_attribute_hex: full.record_attribute_hex.slice(0, 2 * i) });
  return { prefix_count: count };
});
test('trailing data after Record envelope refused', () => refused({ ...zero, record_attribute_hex: zero.record_attribute_hex + '00' }, 'trailing_bytes'));
test('trailing data inside declared payload refused', () => refused(mutateBytes(plain, b => b.writeUInt16BE(1, 6)), 'trailing_bytes'));
for (const length of [0, 1, 0xffffffff, LIMITS.bytes + 1]) test(`declared payload length ${length} refused`, () => refused(mutateBytes(zero, b => b.writeUInt32BE(length, 2))));
test('component count greater than payload refused', () => refused(mutateBytes(zero, b => b.writeUInt16BE(65535, 6)), 'truncated'));
test('nested attribute count greater than payload refused', () => refused(mutateBytes(fixture([C()]), b => b.writeUInt16BE(1, 12)), 'truncated'));
for (const offset of [0, 8, 10]) {
  test(`zero CP index at attribute/name/descriptor offset ${offset} refused`, () => refused(mutateBytes(plain, b => b.writeUInt16BE(0, offset)), 'invalid_cp_index'));
  test(`out-of-range CP index at offset ${offset} refused`, () => refused(mutateBytes(plain, b => b.writeUInt16BE(65535, offset)), 'invalid_cp_index'));
}
test('wrong CP tag in component descriptor refused', () => {
  const x = clone(plain); const i = x.pool.length; x.pool.push({ tag: 3, bits: '00000001' });
  refused(mutateBytes(x, b => b.writeUInt16BE(i, 10)), 'cp_tag_mismatch');
});
test('wide CP hole cannot be a name', () => {
  const x = clone(plain), i = x.pool.length; x.pool.push({ tag: 5, bits: '0000000000000000' }, null);
  refused(mutateBytes(x, b => b.writeUInt16BE(i + 1, 8)), 'invalid_cp_index');
});
test('wide CP terminal slot refused', () => { const x = clone(plain); x.pool.push({ tag: 5, bits: '0000000000000000' }); refused(x, 'invalid_wide_cp_slot'); });
test('same unknown payload cannot bypass parsing', () => {
  const x = persisted.fixtures.unknown_component_attribute, r = refused(x, 'unsupported_component_attribute');
  assert.equal(r.detail.payload_hex, '0001ff'); assert.equal(compare(x, x).status, 'PROTOTYPE_METADATA_UNRESOLVED');
});
const misplaced = ['Code', 'ConstantValue', 'Exceptions', 'Synthetic', 'Deprecated', 'SourceFile', 'SourceDebugExtension', 'InnerClasses', 'EnclosingMethod', 'BootstrapMethods', 'MethodParameters', 'AnnotationDefault', 'RuntimeVisibleParameterAnnotations', 'RuntimeInvisibleParameterAnnotations', 'StackMapTable', 'LineNumberTable', 'LocalVariableTable', 'LocalVariableTypeTable', 'NestHost', 'NestMembers', 'Record', 'PermittedSubclasses', 'Module', 'ModulePackages', 'ModuleMainClass'];
for (const name of misplaced) test(`component allowlist refuses ${name}`, () => refused(fixture([C('x', 'I', [{ name, raw: '' }])]), 'unsupported_component_attribute'));
for (const a of allAttributes) test(`duplicate nested ${a.name} refused`, () => refused(fixture([C('x', '[Ltest/Outer$Inner;', [a, a])]), 'duplicate_component_attribute'));
for (const major of [60, 61, 65, 69]) test(`nonpreview Record major ${major} accepted by proposed version gate`, () => parsed({ ...plain, major }));
for (const major of [45, 58, 59]) test(`pre-final Record major ${major} refused`, () => refused({ ...plain, major }, 'unsupported_record_version'));
for (const major of [44, 70]) test(`out-of-policy major ${major} refused`, () => refused({ ...plain, major }, 'unsupported_major_version'));
for (const minor of [1, 65535]) test(`Record minor ${minor} refused`, () => refused({ ...plain, minor }, 'unsupported_minor_preview'));
test('legacy supported 45.3 absent Record permitted by fragment gate', () => parsed({ ...absent, major: 45, minor: 3 }));
test('legacy 45.4 restriction stays conservative', () => refused({ ...absent, major: 45, minor: 4 }, 'unsupported_minor_preview'));
for (const context of ['field', 'method', 'code', 'component']) test(`Record placement ${context} refused`, () => refused({ ...plain, context }, 'misplaced_record'));
for (const name of ['', 'a.b', 'a;b', 'a[b', 'a/b']) test(`invalid component name ${JSON.stringify(name)} refused`, () => refused(fixture([C(name)]), 'invalid_unqualified_name'));
test('component name angle brackets are not the additional method-name restriction', () => parsed(fixture([C('<angle>')])));
test('duplicate component name rejected as unsupported shape', () => refused(fixture([C('same'), C('same', 'J')]), 'unsupported_duplicate_component_name'));
for (const d of ['V', '()I', '[V', 'L;', 'Lfoo//Bar;', 'Iextra', 'Lfoo.Bar;', '['.repeat(256) + 'I']) test(`invalid field descriptor ${d.length > 30 ? '256-array' : d} refused`, () => refused(fixture([C('x', d)])));
test('255-dimensional field descriptor parsed structurally', () => parsed(fixture([C('x', '['.repeat(255) + 'I')])));
for (const sig of ['Ljava/lang/String;', 'TT;', '[I', 'Ljava/util/List<*>;', 'Ljava/util/List<-TT;>;', 'Lpkg/Outer<TT;>.Inner<Ljava/lang/String;>;']) test(`field signature grammar ${sig}`, () => parsed(fixture([C('x', 'Ljava/lang/Object;', [SIG(sig)])])));
for (const sig of ['', 'I', 'V', '()V', 'Ljava/util/List<>;', 'Ljava/util/List<+I>;', 'TT', 'Ljava/lang/String;extra', '[V', 'Ljava//lang/String;', '<T:Ljava/lang/Object;>TT;']) test(`invalid field signature ${JSON.stringify(sig)} refused`, () => refused(fixture([C('x', 'Ljava/lang/Object;', [SIG(sig)])])));
test('signature depth bound fails closed', () => refused(fixture([C('x', 'Ljava/lang/Object;', [SIG('['.repeat(70) + 'TT;')])]), 'depth_bound'));
for (const [oldTag, newTag] of [[3, 4], [4, 3], [5, 6], [6, 5]]) test(`annotation CP numeric type ${oldTag} to ${newTag} refused`, () => {
  const x = clone(full), e = x.pool.find(e => e?.tag === oldTag); assert.ok(e); e.tag = newTag; refused(x, 'cp_tag_mismatch');
});
test('annotation type must be object descriptor', () => refused(changeUtf(full, 'Ltest/Anno;', 'I'), 'invalid_descriptor'));
test('enum type must be object descriptor', () => refused(changeUtf(full, 'Ltest/Mode;', '[I'), 'invalid_descriptor'));
test('class annotation descriptor malformed refused', () => refused(changeUtf(full, 'V', '[V'), 'invalid_descriptor'));
test('unknown annotation element tag refused', () => refused(fixture([C('x', 'I', [AV('RuntimeVisibleAnnotations', [AN('Ltest/A;', [['v', { tag: '?', value: null }]])])])]), 'unsupported_annotation_value_tag'));
test('duplicate annotation element refused', () => refused(fixture([C('x', 'I', [AV('RuntimeVisibleAnnotations', [AN('Ltest/A;', [['v', { tag: 's', value: '1' }], ['v', { tag: 's', value: '2' }]])])])]), 'duplicate_annotation_element'));
for (const target of [0x00, 0x10, 0x14, 0x16, 0x40, 0x47, 0xff]) test(`component type target ${target} refused`, () => refused(fixture([C('x', 'I', [AV('RuntimeVisibleTypeAnnotations', [{ target, path: [], annotation: AN() }])])]), 'unsupported_component_type_target'));
for (const path of [[[4, 0]], [[255, 0]], [[0, 1]], [[1, 1]], [[2, 1]]]) test(`invalid type path ${JSON.stringify(path)} refused`, () => refused(fixture([C('x', 'I', [AV('RuntimeVisibleTypeAnnotations', [{ path, annotation: AN() }])])]), 'invalid_type_path'));
test('type path argument index mutation remains significant', () => {
  const f = i => fixture([C('x', 'Ljava/util/Map;', [AV('RuntimeVisibleTypeAnnotations', [{ path: [[3, i]], annotation: AN() }])])]); different(f(0), f(1));
});
test('annotation depth bound fails closed', () => {
  let a = AN(); for (let i = 0; i < 70; i++) a = AN('Ltest/A;', [['v', { tag: '@', value: a }]]);
  refused(fixture([C('x', 'I', [AV('RuntimeVisibleAnnotations', [a])])]), 'depth_bound');
});
for (const raw of ['00', 'f09f9a80', 'c181', 'e08081', 'c2', 'e1a0', 'e12080', '80']) test(`invalid MUTF8 ${raw} refused even unused`, () => {
  const x = clone(plain); x.pool.push({ tag: 1, mutf8_hex: raw }); refused(x, 'invalid_modified_utf8');
});
test('legal MUTF8 null/supplementary/isolated surrogate stays exact', () => parsed(fixture([C('value', 'Ljava/lang/String;', [AV('RuntimeVisibleAnnotations', [AN('Ltest/A;', [['s', { tag: 's', value: '\u0000\ud83d\ude80\ud800' }]])])])])));
test('unsupported CP graph tag refused even unused', () => { const x = clone(plain); x.pool.push({ tag: 17 }); refused(x, 'prototype_cp_tag_out_of_scope'); });
test('invalid unused String CP reference refused', () => { const x = clone(plain); x.pool.push({ tag: 8, index: 0 }); refused(x, 'invalid_cp_index'); });
test('CP String cannot substitute for annotation UTF8', () => {
  const x = clone(full), i = x.pool.findIndex(e => e?.mutf8_hex === mutf8('zero\u0000; supplementary \ud83d\ude80; isolated \ud800'));
  const j = x.pool.length; x.pool.push(x.pool[i]); x.pool[i] = { tag: 8, index: j }; refused(x, 'cp_tag_mismatch');
});
test('whole fragment byte bound refused', () => refused({ ...zero, record_attribute_hex: '00'.repeat(LIMITS.bytes + 1) }, 'byte_bound'));
test('aggregate synthetic pool byte bound refused', () => {
  const x = clone(plain);
  for (let i = 0; i < 17; i++) x.pool.push({ tag: 1, mutf8_hex: '61'.repeat(65535) });
  refused(x, 'pool_byte_bound');
});
test('attribute name must resolve to Record', () => refused(changeUtf(plain, 'Record', 'VendorRecord'), 'not_record_attribute'));
test('unresolved versus parsed pair remains unresolved', () => assert.equal(compare(full, persisted.fixtures.unknown_component_attribute).status, 'PROTOTYPE_METADATA_UNRESOLVED'));

const report = { schema_version: 1, policy: POLICY, executed_at: new Date().toISOString(), runtime: process.version,
  synthetic_only: true, full_classfile_parser: false, old_oracle_executed: false, java_or_compiler_executed: false,
  target_classes_loaded_or_executed: false, strict_match_proven: false, accepted_class_gains: 0,
  limits: LIMITS, passed: results.filter(r => r.passed).length, failed: results.filter(r => !r.passed).length, tests: results };
writeFileSync(here('prototype-test-results.json'), JSON.stringify(report, null, 2) + '\n');
console.log(JSON.stringify({ policy: POLICY, passed: report.passed, failed: report.failed,
  failures: results.filter(r => !r.passed), report: 'prototype-test-results.json' }));
if (report.failed) process.exitCode = 1;
