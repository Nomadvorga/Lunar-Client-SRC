/* RESEARCH PROTOTYPE: synthetic bytes only; no archive paths or JVM invocation.
 * Deliberately NOT a production classfile/ZIP parser. See RESULT.md for gaps. */
'use strict';
const assert = require('node:assert/strict');
const crypto = require('node:crypto');
const fs = require('node:fs');
const path = require('node:path');
const zlib = require('node:zlib');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const fail = code => { throw new Error(code); };
const need = (ok, code) => { if (!ok) fail(code); };
const canonical = v => JSON.stringify(v, (_, x) => x && !Array.isArray(x) && typeof x === 'object'
  ? Object.fromEntries(Object.keys(x).sort().map(k => [k, x[k]])) : x);
const profile = { schema: 'original-class-facts-prototype-v1', parser: 'ascii-metadata-only-v1',
  majorMin: 45, majorMax: 65, maxClassBytes: 65536, maxAttributeBytes: 8192 };
const profileKey = hash(Buffer.from(canonical(profile)));
function crc32(b) {
  let crc = 0xffffffff;
  for (const x of b) { crc ^= x; for (let k = 0; k < 8; k++) crc = (crc >>> 1) ^ ((crc & 1) ? 0xedb88320 : 0); }
  return (crc ^ 0xffffffff) >>> 0;
}
class Reader {
  constructor(b, start = 0, end = b.length) { this.b = b; this.p = start; this.end = end; }
  take(n) { need(Number.isSafeInteger(n) && n >= 0 && n <= this.end - this.p, 'TRUNCATED');
    const b = this.b.subarray(this.p, this.p + n); this.p += n; return b; }
  u1() { return this.take(1)[0]; }
  u2() { return this.take(2).readUInt16BE(); }
  u4() { return this.take(4).readUInt32BE(); }
  slice(n) { const start = this.p; this.take(n); return new Reader(this.b, start, this.p); }
  done() { need(this.p === this.end, 'TRAILING'); }
}
function classFacts(bytes) {
  need(bytes.length <= profile.maxClassBytes, 'CLASS_BYTES');
  const r = new Reader(bytes); need(r.u4() === 0xcafebabe, 'MAGIC');
  const minor = r.u2(), major = r.u2();
  need(major >= profile.majorMin && major <= profile.majorMax, 'VERSION');
  need(major < 56 || minor === 0 || minor === 65535, 'MINOR');
  const cp = Array(r.u2()); need(cp.length > 0, 'CP_COUNT');
  for (let i = 1; i < cp.length; i++) {
    const tag = r.u1(); let value;
    if (tag === 1) { const b = r.take(r.u2()); need([...b].every(x => x >= 1 && x < 128), 'PROTOTYPE_NON_ASCII_CP'); value = b.toString('ascii'); }
    else if ([7, 8, 16, 19, 20].includes(tag)) value = r.u2();
    else if ([9, 10, 11, 12, 17, 18].includes(tag)) value = [r.u2(), r.u2()];
    else if (tag === 15) value = [r.u1(), r.u2()];
    else if ([3, 4].includes(tag)) value = hash(r.take(4));
    else if ([5, 6].includes(tag)) { value = hash(r.take(8)); need(i + 1 < cp.length, 'CP_WIDE'); cp[i++] = { tag, value }; cp[i] = null; continue; }
    else fail('CP_TAG');
    cp[i] = { tag, value };
  }
  function at(i, tag) { need(i > 0 && i < cp.length && cp[i] && cp[i].tag === tag, 'CP_TYPE'); return cp[i].value; }
  const utf = i => at(i, 1), cls = i => utf(at(i, 7));
  const access = r.u2(), owner = cls(r.u2()), si = r.u2(), superclass = si ? cls(si) : null;
  const interfaces = Array.from({ length: r.u2() }, () => cls(r.u2()));
  const attributes = [], relationships = [];
  function attrs(input, scope, memberOrdinal) {
    const seen = new Set();
    for (let ordinal = 0, count = input.u2(); ordinal < count; ordinal++) {
      const name = utf(input.u2()), size = input.u4(); need(size <= profile.maxAttributeBytes, 'ATTRIBUTE_BYTES');
      const payloadOffset = input.p, a = input.slice(size); let value = null, status = 'OPAQUE';
      const singleton = ['SourceFile', 'NestHost', 'NestMembers', 'InnerClasses', 'EnclosingMethod'].includes(name);
      if (singleton) { need(scope === 'class' && !seen.has(name), 'ATTRIBUTE_CONTEXT_OR_DUPLICATE'); seen.add(name); status = 'STRUCTURED'; }
      if (name === 'SourceFile') value = utf(a.u2());
      else if (name === 'NestHost') { need(major >= 55, 'NEST_VERSION'); value = cls(a.u2()); relationships.push({ kind: 'NEST_HOST', from: owner, to: value }); }
      else if (name === 'NestMembers') { need(major >= 55, 'NEST_VERSION'); value = Array.from({ length: a.u2() }, () => cls(a.u2()));
        for (const target of value) relationships.push({ kind: 'NEST_MEMBER', from: owner, to: target }); }
      else if (name === 'InnerClasses') value = Array.from({ length: a.u2() }, () => {
        const inner = cls(a.u2()), outerIndex = a.u2(), simpleIndex = a.u2(), flags = a.u2();
        const row = { inner, outer: outerIndex ? cls(outerIndex) : null, simpleName: simpleIndex ? utf(simpleIndex) : null, flags };
        if (row.outer) relationships.push({ kind: 'INNER_OUTER', from: inner, to: row.outer }); return row;
      });
      else if (name === 'EnclosingMethod') { const enclosingOwner = cls(a.u2()), nt = a.u2();
        const pair = nt ? at(nt, 12) : null;
        value = { owner: enclosingOwner, name: pair ? utf(pair[0]) : null, descriptor: pair ? utf(pair[1]) : null };
        relationships.push({ kind: 'ENCLOSING', from: owner, to: enclosingOwner });
      } else a.take(a.end - a.p);
      a.done(); attributes.push({ scope, memberOrdinal, ordinal, name, payloadOffset, bytes: size,
        sha256: hash(bytes.subarray(payloadOffset, payloadOffset + size)), status, value });
    }
  }
  function members(scope) {
    const keys = new Set(); return Array.from({ length: r.u2() }, (_, ordinal) => {
      const flags = r.u2(), name = utf(r.u2()), descriptor = utf(r.u2()), key = canonical([name, descriptor]);
      need(!keys.has(key), 'DUPLICATE_MEMBER'); keys.add(key); attrs(r, scope, ordinal);
      return { ordinal, name, descriptor, access: flags };
    });
  }
  const fields = members('field'), methods = members('method'); attrs(r, 'class', null); r.done();
  const memberRefs = [];
  for (let i = 1; i < cp.length; i++) if (cp[i] && [9, 10, 11].includes(cp[i].tag)) {
    const [ci, nti] = cp[i].value, [ni, di] = at(nti, 12);
    memberRefs.push({ cpIndex: i, tag: cp[i].tag, symbolicOwner: cls(ci), name: utf(ni), descriptor: utf(di),
      evidence: 'CP_ONLY', runtimeTarget: 'UNKNOWN' });
  }
  return { classSha256: hash(bytes), bytes: bytes.length, major, minor, access, owner, superclass, interfaces,
    fields, methods, attributes, relationships, memberRefs, sourceOnlyDynamicReferences: 'UNKNOWN',
    coverage: { code: 'NOT_IMPLEMENTED', signatures: 'OPAQUE', annotations: 'OPAQUE', fullJvmValidation: false } };
}
function logicalPath(name) {
  need(name.length > 0 && !/[\\:\u0000-\u001f\u007f]/.test(name) && !name.startsWith('/'), 'PATH');
  need(name.split('/').every(s => s && s !== '.' && s !== '..'), 'PATH');
  if (!name.endsWith('.class')) return { owner: null, release: null };
  let logical = name.slice(0, -6), release = 0;
  if (name.startsWith('META-INF/versions/')) {
    const match = /^META-INF\/versions\/([1-9][0-9]{0,4})\/(.+)\.class$/.exec(name);
    need(match && Number(match[1]) >= 9 && Number(match[1]) <= 65535, 'RELEASE_PATH');
    release = Number(match[1]); logical = match[2];
  }
  need(logical.length > 0, 'PATH'); return { owner: logical, release };
}
function zipCatalog(b, limits = {}) {
  const budget = { maxArchiveBytes: 131072, maxDirectoryBytes: 16384, maxEntries: 32,
    maxNameBytes: 4096, maxClassBytes: 65536, maxExpandedBytes: 131072, ...limits };
  need(b.length <= budget.maxArchiveBytes, 'ARCHIVE_BYTES');
  let end = -1;
  for (let i = b.length - 22; i >= Math.max(0, b.length - 65557); i--)
    if (b.readUInt32LE(i) === 0x06054b50 && i + 22 + b.readUInt16LE(i + 20) === b.length) { end = i; break; }
  need(end >= 0, 'EOCD');
  const disk = b.readUInt16LE(end + 4), directoryDisk = b.readUInt16LE(end + 6), count = b.readUInt16LE(end + 10),
    size = b.readUInt32LE(end + 12), offset = b.readUInt32LE(end + 16);
  need(!disk && !directoryDisk && b.readUInt16LE(end + 8) === count, 'MULTIDISK');
  need(count !== 65535 && size !== 0xffffffff && offset !== 0xffffffff, 'PROTOTYPE_ZIP64');
  need(count <= budget.maxEntries && size <= budget.maxDirectoryBytes, 'DIRECTORY_BOUND');
  need(offset <= end && size <= end - offset, 'DIRECTORY_RANGE');
  const rows = [], names = new Map(); let p = offset, nameBytes = 0;
  for (let ordinal = 0; ordinal < count; ordinal++) {
    need(p + 46 <= offset + size && b.readUInt32LE(p) === 0x02014b50, 'CENTRAL');
    const flags = b.readUInt16LE(p + 8), method = b.readUInt16LE(p + 10), crc = b.readUInt32LE(p + 16),
      compressed = b.readUInt32LE(p + 20), expanded = b.readUInt32LE(p + 24), nl = b.readUInt16LE(p + 28),
      xl = b.readUInt16LE(p + 30), cl = b.readUInt16LE(p + 32), localOffset = b.readUInt32LE(p + 42);
    need(p + 46 + nl + xl + cl <= offset + size, 'CENTRAL_RANGE');
    nameBytes += nl; need(nameBytes <= budget.maxNameBytes, 'NAME_BOUND');
    const raw = b.subarray(p + 46, p + 46 + nl);
    need((flags & 0x800) || [...raw].every(x => x < 128), 'PROTOTYPE_LEGACY_NAME_ENCODING');
    let name; try { name = new TextDecoder('utf-8', { fatal: true }).decode(raw); } catch { fail('NAME_UTF8'); }
    const decoded = logicalPath(name), occurrence = (names.get(raw.toString('base64')) || []).length;
    const row = { ordinal, occurrence, rawNameBase64: raw.toString('base64'), name, ...decoded, flags, method,
      crc32: crc.toString(16).padStart(8, '0'), compressed, expanded, localOffset, status: 'CATALOGED' };
    const group = names.get(row.rawNameBase64) || []; group.push(row); names.set(row.rawNameBase64, group);
    rows.push(row); p += 46 + nl + xl + cl;
  }
  need(p === offset + size, 'DIRECTORY_TRAILING');
  for (const group of names.values()) if (group.length > 1) for (const row of group) row.status = 'DUPLICATE_EXACT';
  let expandedTotal = 0;
  for (const row of rows) {
    if (row.status === 'DUPLICATE_EXACT' || !row.owner) continue;
    need(!(row.flags & 1), 'ENCRYPTED'); need(!(row.flags & 8), 'PROTOTYPE_DATA_DESCRIPTOR');
    need([0, 8].includes(row.method), 'COMPRESSION'); need(row.expanded <= budget.maxClassBytes, 'ENTRY_BYTES');
    need(row.expanded <= budget.maxExpandedBytes - expandedTotal, 'EXPANSION_BOUND');
    const q = row.localOffset;
    need(q + 30 <= offset && b.readUInt32LE(q) === 0x04034b50, 'LOCAL');
    const nl = b.readUInt16LE(q + 26), xl = b.readUInt16LE(q + 28), start = q + 30 + nl + xl;
    need(start <= offset && row.compressed <= offset - start, 'LOCAL_RANGE');
    need(b.subarray(q + 30, q + 30 + nl).toString('base64') === row.rawNameBase64, 'LOCAL_NAME');
    need(b.readUInt16LE(q + 6) === row.flags && b.readUInt16LE(q + 8) === row.method &&
      b.readUInt32LE(q + 14).toString(16).padStart(8, '0') === row.crc32 &&
      b.readUInt32LE(q + 18) === row.compressed && b.readUInt32LE(q + 22) === row.expanded, 'LOCAL_METADATA');
    const payload = b.subarray(start, start + row.compressed);
    const bytes = row.method === 0 ? payload : zlib.inflateRawSync(payload, { maxOutputLength: Math.max(1, row.expanded) });
    need(bytes.length === row.expanded, 'ZIP_SIZE');
    need(crc32(bytes).toString(16).padStart(8, '0') === row.crc32, 'ZIP_CRC');
    expandedTotal += bytes.length; row.classSha256 = hash(bytes); row.bytes = bytes; row.status = 'BYTES_VALIDATED';
  }
  return rows;
}
function bindFacts(row, cache, metrics) {
  need(row.status === 'BYTES_VALIDATED', 'MEMBER_NOT_ADMISSIBLE');
  const key = canonical([profileKey, row.classSha256]); let facts = cache.get(key);
  if (!facts) { facts = classFacts(row.bytes); cache.set(key, facts); metrics.parseCalls++; }
  else metrics.parseHits++;
  need(facts.owner === row.owner, 'DECLARED_OWNER_MISMATCH');
  return facts;
}
function admitSavedIndex(manifest, request) {
  need(manifest.schema === 'original-archive-index-v1' && manifest.state === 'COMMITTED', 'INDEX_SCHEMA_OR_STATE');
  need(manifest.archiveSha256 === request.expectedArchiveSha256, 'STALE_ARCHIVE');
  need(manifest.parserKey === request.parserKey, 'STALE_PARSER');
  need(manifest.catalogSha256 === hash(request.catalogBytes), 'CATALOG_TAMPER');
  need(['IMMUTABLE_ADMISSION', 'OFFLINE_SAVED_INDEX_ONLY'].includes(request.binding), 'MUTABLE_PATH_UNVERIFIED');
  return { allowed: true, currentPathVerified: request.binding === 'IMMUTABLE_ADMISSION' };
}
const u2 = n => { const b = Buffer.alloc(2); b.writeUInt16BE(n); return b; };
const u4 = n => { const b = Buffer.alloc(4); b.writeUInt32BE(n); return b; };
function fixture(owner = 'p/Outer$Inner', options = {}) {
  const pool = [], utf = s => { const b = Buffer.from(s, 'ascii'); pool.push(Buffer.concat([Buffer.from([1]), u2(b.length), b])); return pool.length; },
    cls = s => { const i = utf(s); pool.push(Buffer.concat([Buffer.from([7]), u2(i)])); return pool.length; },
    attribute = (name, b) => Buffer.concat([u2(utf(name)), u4(b.length), b]);
  const self = cls(owner), sup = cls('p/Base'), face = cls('p/Face'), outer = cls('p/Outer'), other = cls('p/Other'),
    name = utf('call'), descriptor = utf('(Lp/Arg;)Lp/Return;');
  pool.push(Buffer.concat([Buffer.from([12]), u2(name), u2(descriptor)])); const nt = pool.length;
  pool.push(Buffer.concat([Buffer.from([10]), u2(other), u2(nt)]));
  const fieldName = utf('value'), fieldDescriptor = utf('Lp/Field;');
  const attributes = [attribute('SourceFile', u2(utf('Outer.java'))), attribute('NestHost', u2(outer)),
    attribute('InnerClasses', Buffer.concat([u2(1), u2(self), u2(outer), u2(utf('Inner')), u2(1)])),
    attribute('EnclosingMethod', Buffer.concat([u2(outer), u2(0)])),
    attribute('CustomOpaque', Buffer.from([0, 1, 2]))];
  if (options.duplicateNest) attributes.push(attribute('NestHost', u2(outer)));
  if (options.nestMembers) attributes.push(attribute('NestMembers', Buffer.concat([u2(1), u2(other)])));
  return Buffer.concat([u4(0xcafebabe), u2(options.minor || 0), u2(options.major || 61), u2(pool.length + 1), ...pool,
    u2(0x421), u2(self), u2(sup), u2(1), u2(face),
    u2(1), u2(1), u2(fieldName), u2(fieldDescriptor), u2(0),
    u2(1), u2(0x401), u2(name), u2(descriptor), u2(0), u2(attributes.length), ...attributes]);
}
function zipFixture(entries) {
  const locals = [], centrals = []; let offset = 0;
  for (const entry of entries) {
    const name = entry.rawName || Buffer.from(entry.name, 'utf8'), bytes = entry.bytes, method = entry.method || 0,
      flags = entry.flags === undefined ? 0x800 : entry.flags, payload = method === 8 ? zlib.deflateRawSync(bytes) : bytes,
      crc = crc32(bytes), local = Buffer.alloc(30), central = Buffer.alloc(46);
    local.writeUInt32LE(0x04034b50); local.writeUInt16LE(20, 4); local.writeUInt16LE(flags, 6); local.writeUInt16LE(method, 8);
    local.writeUInt32LE(crc, 14); local.writeUInt32LE(payload.length, 18); local.writeUInt32LE(bytes.length, 22); local.writeUInt16LE(name.length, 26);
    central.writeUInt32LE(0x02014b50); central.writeUInt16LE(20, 4); central.writeUInt16LE(20, 6);
    central.writeUInt16LE(flags, 8); central.writeUInt16LE(method, 10); central.writeUInt32LE(crc, 16);
    central.writeUInt32LE(payload.length, 20); central.writeUInt32LE(bytes.length, 24); central.writeUInt16LE(name.length, 28); central.writeUInt32LE(offset, 42);
    locals.push(local, name, payload); centrals.push(central, name); offset += local.length + name.length + payload.length;
  }
  const directory = Buffer.concat(centrals), end = Buffer.alloc(22); end.writeUInt32LE(0x06054b50);
  end.writeUInt16LE(entries.length, 8); end.writeUInt16LE(entries.length, 10); end.writeUInt32LE(directory.length, 12); end.writeUInt32LE(offset, 16);
  return Buffer.concat([...locals, directory, end]);
}
function runTests() {
  const tests = []; let failures = 0;
  function test(id, fn) { try { const details = fn(); tests.push({ id, status: 'PASS', ...(details ? { details } : {}) }); }
    catch (e) { failures++; tests.push({ id, status: 'FAIL', error: e.message }); } }
  const rejects = (fn, code) => assert.throws(fn, e => e.message === code);
  const bytes = fixture(), entry = name => ({ name, bytes });
  test('header_members_unused_cp_and_ownership', () => {
    const f = classFacts(bytes); assert.equal(f.major, 61); assert.equal(f.minor, 0); assert.equal(f.owner, 'p/Outer$Inner');
    assert.equal(f.superclass, 'p/Base'); assert.deepEqual(f.interfaces, ['p/Face']); assert.equal(f.fields[0].descriptor, 'Lp/Field;');
    assert.equal(f.memberRefs[0].symbolicOwner, 'p/Other'); assert.equal(f.memberRefs[0].evidence, 'CP_ONLY');
    assert.equal(f.attributes.find(a => a.name === 'SourceFile').value, 'Outer.java'); assert.equal(f.relationships.length, 3);
    assert.equal(f.attributes.find(a => a.name === 'CustomOpaque').status, 'OPAQUE');
  });
  test('nest_members_own_kind', () => assert(classFacts(fixture(undefined, { nestMembers: true })).relationships.some(r => r.kind === 'NEST_MEMBER')));
  test('dynamic_and_source_only_remain_unknown', () => assert.equal(classFacts(bytes).sourceOnlyDynamicReferences, 'UNKNOWN'));
  test('truncated_class_rejected', () => rejects(() => classFacts(bytes.subarray(0, 7)), 'TRUNCATED'));
  test('trailing_class_rejected', () => rejects(() => classFacts(Buffer.concat([bytes, Buffer.from([0])])), 'TRAILING'));
  test('unsupported_major_rejected', () => rejects(() => classFacts(fixture(undefined, { major: 66 })), 'VERSION'));
  test('preview_minor_retained', () => assert.equal(classFacts(fixture(undefined, { minor: 65535 })).minor, 65535));
  test('invalid_modern_minor_rejected', () => rejects(() => classFacts(fixture(undefined, { minor: 1 })), 'MINOR'));
  test('pre_nest_version_rejected', () => rejects(() => classFacts(fixture(undefined, { major: 54 })), 'NEST_VERSION'));
  test('duplicate_singleton_attribute_rejected', () => rejects(() => classFacts(fixture(undefined, { duplicateNest: true })), 'ATTRIBUTE_CONTEXT_OR_DUPLICATE'));
  test('stored_and_deflated_same_content', () => {
    const a = zipCatalog(zipFixture([entry('p/Outer$Inner.class')])), b = zipCatalog(zipFixture([{ ...entry('p/Outer$Inner.class'), method: 8 }]));
    assert.equal(a[0].classSha256, b[0].classSha256);
  });
  test('base_mr_same_bytes_one_parse_two_bindings', () => {
    const rows = zipCatalog(zipFixture([entry('p/Outer$Inner.class'), entry('META-INF/versions/17/p/Outer$Inner.class')]));
    const cache = new Map(), m = { parseCalls: 0, parseHits: 0 }; rows.forEach(r => bindFacts(r, cache, m));
    assert.deepEqual(m, { parseCalls: 1, parseHits: 1 }); assert.deepEqual(rows.map(r => r.release), [0, 17]); return m;
  });
  test('wrong_owner_rechecked_after_content_cache_hit', () => {
    const rows = zipCatalog(zipFixture([entry('p/Outer$Inner.class'), entry('p/Wrong.class')])), cache = new Map(), m = { parseCalls: 0, parseHits: 0 };
    bindFacts(rows[0], cache, m); rejects(() => bindFacts(rows[1], cache, m), 'DECLARED_OWNER_MISMATCH'); assert.equal(m.parseCalls, 1);
  });
  test('duplicate_exact_both_inadmissible', () => {
    const rows = zipCatalog(zipFixture([entry('p/Outer$Inner.class'), entry('p/Outer$Inner.class')]));
    assert.deepEqual(rows.map(r => r.status), ['DUPLICATE_EXACT', 'DUPLICATE_EXACT']); assert.deepEqual(rows.map(r => r.occurrence), [0, 1]);
  });
  test('case_only_names_remain_distinct', () => {
    const rows = zipCatalog(zipFixture([entry('p/A.class'), entry('p/a.class')])); assert.equal(rows.length, 2); assert.notEqual(rows[0].rawNameBase64, rows[1].rawNameBase64);
  });
  test('unicode_normalization_not_applied', () => {
    const rows = zipCatalog(zipFixture([{ name: 'p/\u00e9.class', bytes }, { name: 'p/e\u0301.class', bytes }])); assert.notEqual(rows[0].rawNameBase64, rows[1].rawNameBase64);
  });
  test('dollar_top_level_not_split', () => assert.equal(logicalPath('p/Price$USD.class').owner, 'p/Price$USD'));
  for (const [id, name] of [['parent_path', '../p/A.class'], ['dot_path', 'p/./A.class'], ['backslash', 'p\\A.class'],
    ['absolute_path', '/p/A.class'], ['drive_path', 'C:/p/A.class'], ['nul_path', 'p/A\0.class']])
    test(id + '_rejected', () => rejects(() => zipCatalog(zipFixture([entry(name)])), 'PATH'));
  for (const version of ['8', '017', '65536']) test('release_' + version + '_rejected', () =>
    rejects(() => logicalPath('META-INF/versions/' + version + '/p/A.class'), 'RELEASE_PATH'));
  test('invalid_utf8_name_rejected', () => rejects(() => zipCatalog(zipFixture([{ rawName: Buffer.from([0xc3, 0x28]), bytes }])), 'NAME_UTF8'));
  test('crc_tamper_rejected', () => { const b = zipFixture([entry('p/Outer$Inner.class')]); b[30 + Buffer.byteLength('p/Outer$Inner.class') + 12] ^= 1;
    rejects(() => zipCatalog(b), 'ZIP_CRC'); });
  test('local_name_disagreement_rejected', () => { const b = zipFixture([entry('p/Outer$Inner.class')]); b[30] ^= 1; rejects(() => zipCatalog(b), 'LOCAL_NAME'); });
  test('entry_count_bound_before_payload', () => rejects(() => zipCatalog(zipFixture([entry('p/A.class')]), { maxEntries: 0 }), 'DIRECTORY_BOUND'));
  test('expansion_bound_before_inflate', () => rejects(() => zipCatalog(zipFixture([{ ...entry('p/A.class'), method: 8 }]), { maxExpandedBytes: 1 }), 'EXPANSION_BOUND'));
  test('entry_bytes_bound', () => rejects(() => zipCatalog(zipFixture([entry('p/A.class')]), { maxClassBytes: 1 }), 'ENTRY_BYTES'));
  test('name_budget', () => rejects(() => zipCatalog(zipFixture([entry('p/A.class')]), { maxNameBytes: 1 }), 'NAME_BOUND'));
  test('encrypted_zip_rejected', () => rejects(() => zipCatalog(zipFixture([{ ...entry('p/A.class'), flags: 0x801 }])), 'ENCRYPTED'));
  test('zip64_explicitly_unsupported_in_prototype', () => { const b = zipFixture([entry('p/A.class')]); b.writeUInt16LE(65535, b.length - 14); b.writeUInt16LE(65535, b.length - 12);
    rejects(() => zipCatalog(b), 'PROTOTYPE_ZIP64'); });
  const catalogBytes = Buffer.from('synthetic catalog\n'), manifest = { schema: 'original-archive-index-v1', state: 'COMMITTED', archiveSha256: 'a'.repeat(64), parserKey: profileKey, catalogSha256: hash(catalogBytes) },
    request = { expectedArchiveSha256: 'a'.repeat(64), parserKey: profileKey, catalogBytes, binding: 'IMMUTABLE_ADMISSION' };
  test('admitted_identity_accepted', () => assert.equal(admitSavedIndex(manifest, request).currentPathVerified, true));
  test('stale_archive_rejected', () => rejects(() => admitSavedIndex(manifest, { ...request, expectedArchiveSha256: 'b'.repeat(64) }), 'STALE_ARCHIVE'));
  test('stale_parser_rejected', () => rejects(() => admitSavedIndex(manifest, { ...request, parserKey: 'changed' }), 'STALE_PARSER'));
  test('catalog_tamper_rejected', () => rejects(() => admitSavedIndex(manifest, { ...request, catalogBytes: Buffer.from('tampered') }), 'CATALOG_TAMPER'));
  test('partial_index_rejected', () => rejects(() => admitSavedIndex({ ...manifest, state: 'STAGING' }, request), 'INDEX_SCHEMA_OR_STATE'));
  test('mtime_size_identity_not_accepted', () => rejects(() => admitSavedIndex(manifest, { ...request, binding: 'SAME_PATH_SIZE_MTIME' }), 'MUTABLE_PATH_UNVERIFIED'));
  test('offline_saved_index_has_no_current_path_claim', () => assert.equal(admitSavedIndex(manifest, { ...request, binding: 'OFFLINE_SAVED_INDEX_ONLY' }).currentPathVerified, false));
  return { schema: 'original-archive-index-synthetic-tests-v1', passed: tests.length - failures, failed: failures, tests,
    scope: 'NEW synthetic in-memory class/ZIP byte tests only', originalArchivesOpened: 0, originalArchiveHashes: 0,
    jvmStarted: false, targetClassesLoaded: false, productionParserCompatibilityProven: false,
    parserProfile: profile, parserProfileSha256: profileKey };
}
const result = runTests();
fs.writeFileSync(path.join(__dirname, 'test-outcomes.json'), JSON.stringify(result, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ passed: result.passed, failed: result.failed, originalArchivesOpened: 0, jvmStarted: false }));
if (result.failed) process.exitCode = 1;
