'use strict';

// Read-only, bounded analysis of the classes already named by the member index.
// No target class loading, dependencies, network access, or shared-output writes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const assert = require('node:assert/strict');
const ROOT = path.resolve(__dirname, '../../..');
const OUT = __dirname;
const INDEX = 'fabric-mod/docs/generated/member-annotations/member-annotations.csv';
const REPORT = 'fabric-mod/docs/generated/member-annotations/report.json';
const COVERAGE = 'fabric-mod/docs/generated/member-annotations/member-coverage.csv';
const JAR = 'lunar-original.jar';
const sha256 = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => fs.readFileSync(path.join(ROOT, p));
const writeJson = (p, value) => fs.writeFileSync(path.join(OUT, p), JSON.stringify(value, null, 2) + '\n');

function csv(text) {
  const records = []; let row = [], field = '', quoted = false;
  for (let i = 0; i < text.length; ++i) {
    const c = text[i];
    if (c === '"') {
      if (quoted && text[i + 1] === '"') { field += '"'; ++i; }
      else quoted = !quoted;
    } else if (c === ',' && !quoted) { row.push(field); field = ''; }
    else if (c === '\n' && !quoted) {
      row.push(field.endsWith('\r') ? field.slice(0, -1) : field);
      records.push(row); row = []; field = '';
    } else field += c;
  }
  assert(!quoted, 'unterminated CSV quotation');
  if (field.length || row.length) { row.push(field); records.push(row); }
  const header = records.shift();
  return records.filter(r => r.some(Boolean)).map((r, i) => {
    assert.equal(r.length, header.length);
    return { ...Object.fromEntries(header.map((h, n) => [h, r[n]])), csv_line: i + 2 };
  });
}

class Reader {
  constructor(b, base = 0) { this.b = b; this.i = 0; this.base = base; }
  need(n) { assert(n >= 0 && this.i + n <= this.b.length, 'truncated binary'); }
  u1() { this.need(1); return this.b[this.i++]; }
  u2() { this.need(2); const v = this.b.readUInt16BE(this.i); this.i += 2; return v; }
  u4() { this.need(4); const v = this.b.readUInt32BE(this.i); this.i += 4; return v; }
  bytes(n) { this.need(n); const v = this.b.subarray(this.i, this.i + n); this.i += n; return v; }
  done() { assert.equal(this.i, this.b.length, 'unconsumed binary'); }
}

function archive(b) {
  let eocd = b.length - 22;
  for (; eocd >= Math.max(0, b.length - 65557); --eocd) {
    if (b.readUInt32LE(eocd) === 0x06054b50 && eocd + 22 + b.readUInt16LE(eocd + 20) === b.length) break;
  }
  assert(eocd >= 0, 'missing ZIP directory');
  const entries = new Map(); let off = b.readUInt32LE(eocd + 16);
  const count = b.readUInt16LE(eocd + 10);
  for (let n = 0; n < count; ++n) {
    assert.equal(b.readUInt32LE(off), 0x02014b50);
    const nameLength = b.readUInt16LE(off + 28);
    const name = b.toString('utf8', off + 46, off + 46 + nameLength);
    assert(!entries.has(name), 'duplicate physical entry');
    entries.set(name, {
      compression: b.readUInt16LE(off + 10), compressed: b.readUInt32LE(off + 20),
      size: b.readUInt32LE(off + 24), offset: b.readUInt32LE(off + 42),
      crc32: b.readUInt32LE(off + 16)
    });
    off += 46 + nameLength + b.readUInt16LE(off + 30) + b.readUInt16LE(off + 32);
  }
  return { count, get(name) {
    const e = entries.get(name); assert(e, 'missing JAR entry ' + name);
    assert(e.size <= 64 * 1024 * 1024);
    assert.equal(b.readUInt32LE(e.offset), 0x04034b50);
    const start = e.offset + 30 + b.readUInt16LE(e.offset + 26) + b.readUInt16LE(e.offset + 28);
    const compressed = b.subarray(start, start + e.compressed);
    const raw = e.compression === 8 ? zlib.inflateRawSync(compressed, { maxOutputLength: e.size }) : compressed;
    assert(e.compression === 0 || e.compression === 8);
    assert.equal(raw.length, e.size);
    return raw;
  }};
}

function descriptorParameters(d) {
  assert(d.startsWith('(')); let i = 1; const result = [];
  while (d[i] !== ')') {
    const start = i;
    while (d[i] === '[') ++i;
    if (d[i] === 'L') { i = d.indexOf(';', i) + 1; assert(i > 0); }
    else { assert('BCDFIJSZ'.includes(d[i])); ++i; }
    result.push(d.slice(start, i));
  }
  return result;
}

const OP = `nop aconst_null iconst_m1 iconst_0 iconst_1 iconst_2 iconst_3 iconst_4 iconst_5 lconst_0 lconst_1 fconst_0 fconst_1 fconst_2 dconst_0 dconst_1 bipush sipush ldc ldc_w ldc2_w iload lload fload dload aload iload_0 iload_1 iload_2 iload_3 lload_0 lload_1 lload_2 lload_3 fload_0 fload_1 fload_2 fload_3 dload_0 dload_1 dload_2 dload_3 aload_0 aload_1 aload_2 aload_3 iaload laload faload daload aaload baload caload saload istore lstore fstore dstore astore istore_0 istore_1 istore_2 istore_3 lstore_0 lstore_1 lstore_2 lstore_3 fstore_0 fstore_1 fstore_2 fstore_3 dstore_0 dstore_1 dstore_2 dstore_3 astore_0 astore_1 astore_2 astore_3 iastore lastore fastore dastore aastore bastore castore sastore pop pop2 dup dup_x1 dup_x2 dup2 dup2_x1 dup2_x2 swap iadd ladd fadd dadd isub lsub fsub dsub imul lmul fmul dmul idiv ldiv fdiv ddiv irem lrem frem drem ineg lneg fneg dneg ishl lshl ishr lshr iushr lushr iand land ior lor ixor lxor iinc i2l i2f i2d l2i l2f l2d f2i f2l f2d d2i d2l d2f i2b i2c i2s lcmp fcmpl fcmpg dcmpl dcmpg ifeq ifne iflt ifge ifgt ifle if_icmpeq if_icmpne if_icmplt if_icmpge if_icmpgt if_icmple if_acmpeq if_acmpne goto jsr ret tableswitch lookupswitch ireturn lreturn freturn dreturn areturn return getstatic putstatic getfield putfield invokevirtual invokespecial invokestatic invokeinterface invokedynamic new newarray anewarray arraylength athrow checkcast instanceof monitorenter monitorexit wide multianewarray ifnull ifnonnull goto_w jsr_w`.split(' ');
assert.equal(OP.length, 202);

function parseClass(b) {
  const r = new Reader(b); assert.equal(r.u4(), 0xcafebabe);
  const minor = r.u2(), major = r.u2(), cpCount = r.u2(), cp = [null];
  for (let i = 1; i < cpCount; ++i) {
    const tag = r.u1(); let value;
    if (tag === 1) value = { tag, text: r.bytes(r.u2()).toString('utf8') };
    else if ([3, 4].includes(tag)) { r.bytes(4); value = { tag }; }
    else if ([5, 6].includes(tag)) { r.bytes(8); cp.push({ tag }, null); ++i; continue; }
    else if ([7, 8, 16, 19, 20].includes(tag)) value = { tag, a: r.u2() };
    else if ([9, 10, 11, 12, 17, 18].includes(tag)) value = { tag, a: r.u2(), b: r.u2() };
    else if (tag === 15) value = { tag, a: r.u1(), b: r.u2() };
    else throw new Error('unknown CP tag ' + tag);
    cp.push(value);
  }
  const utf = i => { assert.equal(cp[i]?.tag, 1); return cp[i].text; };
  const className = i => i === 0 ? null : (assert.equal(cp[i]?.tag, 7), utf(cp[i].a));
  const symbolic = i => {
    const c = cp[i]; assert(c);
    if ([9, 10, 11].includes(c.tag)) {
      const nt = cp[c.b]; assert.equal(nt.tag, 12);
      return { kind: c.tag === 9 ? 'field' : 'method', owner: className(c.a), name: utf(nt.a), descriptor: utf(nt.b) };
    }
    if (c.tag === 7) return { kind: 'class', owner: className(i) };
    if ([17, 18].includes(c.tag)) {
      const nt = cp[c.b]; return { kind: c.tag === 18 ? 'invokedynamic' : 'dynamic', name: utf(nt.a), descriptor: utf(nt.b) };
    }
    return { kind: 'redacted_constant', cp_tag: c.tag };
  };
  function attributes(rr) {
    const result = [];
    for (let n = rr.u2(); n > 0; --n) {
      const attributeOffset = rr.base + rr.i, name = utf(rr.u2()), size = rr.u4();
      const dataOffset = rr.base + rr.i;
      result.push({ name, attribute_offset: attributeOffset, data_offset: dataOffset, data: rr.bytes(size) });
    }
    return result;
  }
  const access = r.u2(), owner = className(r.u2()), superOwner = className(r.u2());
  for (let n = r.u2(); n > 0; --n) r.u2();
  function members() {
    const result = [];
    for (let n = r.u2(); n > 0; --n) {
      const offset = r.i, flags = r.u2(), name = utf(r.u2()), descriptor = utf(r.u2());
      result.push({ offset, flags, name, descriptor, attributes: attributes(r) });
    }
    return result;
  }
  const fields = members(), methods = members(), classAttributes = attributes(r); r.done();
  function ann(rr) {
    const descriptor = utf(rr.u2()); const pairs = [];
    for (let n = rr.u2(); n > 0; --n) { const name = utf(rr.u2()); skipElement(rr); pairs.push(name); }
    return { descriptor, element_names: pairs };
  }
  function skipElement(rr) {
    const tag = String.fromCharCode(rr.u1());
    if ('BCDFIJSZsc'.includes(tag)) rr.u2();
    else if (tag === 'e') { rr.u2(); rr.u2(); }
    else if (tag === '@') ann(rr);
    else if (tag === '[') { for (let n = rr.u2(); n > 0; --n) skipElement(rr); }
    else throw new Error('invalid annotation element');
  }
  function parameters(a) {
    const rr = new Reader(a.data, a.data_offset); const table = [];
    for (let n = rr.u1(); n > 0; --n) { const annotations = []; for (let m = rr.u2(); m > 0; --m) annotations.push(ann(rr)); table.push(annotations); }
    rr.done(); return table;
  }
  function code(a) {
    const rr = new Reader(a.data, a.data_offset);
    const max_stack = rr.u2(), max_locals = rr.u2(), codeLength = rr.u4(), codeOffset = rr.base + rr.i;
    const bytes = rr.bytes(codeLength), instructions = [];
    for (let i = 0; i < bytes.length;) {
      const offset = i, op = bytes[i++], mnemonic = OP[op]; assert(mnemonic, 'unknown opcode ' + op);
      const ins = { offset, mnemonic };
      if (op === 170 || op === 171) {
        i += (4 - (i % 4)) % 4; const start = i; i += 4;
        if (op === 170) { const low = bytes.readInt32BE(i), high = bytes.readInt32BE(i + 4); i += 8 + (high - low + 1) * 4; }
        else { const count = bytes.readUInt32BE(i); i += 4 + count * 8; }
        ins.operands = { bytes: i - start };
      } else if (op === 196) {
        const widened = bytes[i++]; ins.widened = OP[widened]; ins.local_slot = bytes.readUInt16BE(i); i += 2;
        if (widened === 132) i += 2;
      } else {
        let size = 0;
        if ([16,18,188].includes(op) || (op >= 21 && op <= 25) || (op >= 54 && op <= 58) || op === 169) size = 1;
        else if ([17,19,20,132,187,189,192,193,198,199].includes(op) || (op >= 153 && op <= 168) || (op >= 178 && op <= 184)) size = 2;
        else if (op === 197) size = 3;
        else if ([185,186,200,201].includes(op)) size = 4;
        assert(i + size <= bytes.length);
        if ([18,19,20,178,179,180,181,182,183,184,185,186,187,189,192,193,197].includes(op)) {
          ins.cp_index = op === 18 ? bytes[i] : bytes.readUInt16BE(i); ins.symbol = symbolic(ins.cp_index);
        } else if ((op >= 21 && op <= 25) || (op >= 54 && op <= 58) || op === 169 || op === 132) ins.local_slot = bytes[i];
        else if ((op >= 153 && op <= 168) || op === 198 || op === 199) ins.branch_target = offset + bytes.readInt16BE(i);
        else if (op === 200 || op === 201) ins.branch_target = offset + bytes.readInt32BE(i);
        i += size;
        if (op >= 26 && op <= 45) ins.local_slot = (op - 26) % 4;
        if (op >= 59 && op <= 78) ins.local_slot = (op - 59) % 4;
      }
      assert(i <= bytes.length); instructions.push(ins);
    }
    const exceptionTable = [];
    for (let n = rr.u2(); n > 0; --n) exceptionTable.push({ start: rr.u2(), end: rr.u2(), handler: rr.u2(), catch_type: className(rr.u2()) });
    const nested = attributes(rr); rr.done();
    const local_variables = [], line_numbers = [];
    for (const a of nested) {
      const nr = new Reader(a.data);
      if (a.name === 'LocalVariableTable') {
        for (let n = nr.u2(); n > 0; --n) local_variables.push({ start: nr.u2(), length: nr.u2(), name: utf(nr.u2()), descriptor: utf(nr.u2()), slot: nr.u2() });
        nr.done();
      } else if (a.name === 'LineNumberTable') {
        for (let n = nr.u2(); n > 0; --n) line_numbers.push({ offset: nr.u2(), line: nr.u2() });
        nr.done();
      }
    }
    return { attribute_offset: a.attribute_offset, code_file_offset: codeOffset, code_length: codeLength, sha256: sha256(bytes), max_stack, max_locals, exception_table: exceptionTable, local_variables, line_numbers, instructions };
  }
  const inners = [];
  for (const a of classAttributes) if (a.name === 'InnerClasses') {
    const rr = new Reader(a.data);
    for (let n = rr.u2(); n > 0; --n) {
      const inner = className(rr.u2()), outer = className(rr.u2()), nameIndex = rr.u2(), flags = rr.u2();
      if (inner === owner) inners.push({ inner, outer, inner_name: nameIndex ? utf(nameIndex) : null, flags });
    }
    rr.done();
  }
  function methodData(m) {
    const parameter_tables = [], result = { offset: m.offset, flags: m.flags, name: m.name, descriptor: m.descriptor, descriptor_parameters: descriptorParameters(m.descriptor), method_parameters: null, signature: null, parameter_tables };
    let slot = m.flags & 8 ? 0 : 1;
    result.parameter_slots = result.descriptor_parameters.map((type, index) => { const p = { index, type, slot }; slot += ['J','D'].includes(type) ? 2 : 1; return p; });
    for (const a of m.attributes) {
      if (a.name === 'MethodParameters') {
        const rr = new Reader(a.data); result.method_parameters = [];
        for (let n = rr.u1(); n > 0; --n) { const ni = rr.u2(), flags = rr.u2(); result.method_parameters.push({ name: ni ? utf(ni) : null, flags, synthetic: Boolean(flags & 4096), mandated: Boolean(flags & 32768) }); }
        rr.done();
      } else if (a.name === 'Signature') result.signature = utf(a.data.readUInt16BE(0));
      else if (/^Runtime(Visible|Invisible)ParameterAnnotations$/.test(a.name)) parameter_tables.push({ name: a.name, visibility: a.name.includes('Invisible') ? 'invisible' : 'visible', attribute_offset: a.attribute_offset, table: parameters(a) });
      else if (a.name === 'Code') result.code = code(a);
    }
    return result;
  }
  return { owner, super_owner: superOwner, flags: access, major, minor, inner_classes: inners, fields: fields.map(f => ({ flags: f.flags, name: f.name, descriptor: f.descriptor })), methods, methodData };
}

function main() {
  const indexBytes = read(INDEX), reportBytes = read(REPORT), jarBytes = read(JAR), coverageBytes = read(COVERAGE);
  const inputReport = JSON.parse(reportBytes), jar = archive(jarBytes), records = csv(indexBytes.toString('utf8'));
  assert.equal(sha256(jarBytes), inputReport.input.sha256);
  assert.equal(sha256(indexBytes), inputReport.artifacts['member-annotations.csv'].sha256);
  assert.equal(sha256(coverageBytes), inputReport.artifacts['member-coverage.csv'].sha256);
  const coverage = new Map(csv(coverageBytes.toString('utf8')).map(row => [row.entry, row]));
  const rows = records.filter(row => /^parameter_attribute\[\d+\]$/.test(row.location));
  const evidence = [];
  for (const entry of [...new Set(rows.map(r => r.entry))].sort()) {
    const bytes = jar.get(entry), c = parseClass(bytes);
    const targets = rows.filter(r => r.entry === entry);
    const methods = c.methods.filter(m => targets.some(t => t.name === m.name && t.descriptor === m.descriptor)).map(c.methodData);
    const prior = coverage.get(entry); assert(prior, 'missing class coverage');
    evidence.push({ entry, class_sha256: sha256(bytes), class_bytes: bytes.length, coverage_row: prior, owner: c.owner, super_owner: c.super_owner, flags: c.flags, major: c.major, minor: c.minor, inner_classes: c.inner_classes, fields: c.fields, methods });
    for (const row of targets) {
      const method = methods.find(m => m.name === row.name && m.descriptor === row.descriptor); assert(method);
      const table = method.parameter_tables.find(t => t.visibility === row.visibility); assert(table);
      const idx = Number(row.location.match(/\d+/)[0]);
      assert.equal(table.table[idx][Number(row.annotation_index)].descriptor, row.annotation_descriptor);
      assert(table.table.length < method.descriptor_parameters.length);
    }
  }
  writeJson('constructor-evidence.json', { schema_version: 1, scope: 'Only physical classes named by shortened annotation rows in the existing member index', classes: evidence });
  const summary = { annotation_rows: rows.length, classes: evidence.length, methods: evidence.reduce((n,c) => n+c.methods.length,0), methods_with_method_parameters: evidence.flatMap(c=>c.methods).filter(m=>m.method_parameters !== null).length, entries: evidence.map(c => ({ entry: c.entry, enum: Boolean(c.flags & 16384), super_owner: c.super_owner, inner_classes: c.inner_classes, methods: c.methods.map(m => ({ descriptor: m.descriptor, descriptor_count: m.descriptor_parameters.length, table_counts: m.parameter_tables.map(t=>t.table.length), method_parameters: m.method_parameters, signature: m.signature, local_variables: m.code?.local_variables, first_instructions: m.code?.instructions.slice(0,12) })) })) };
  writeJson('inspection.json', summary);
  console.log(JSON.stringify({ ...summary, entries: undefined }, null, 2));
}

if (require.main === module) main();
module.exports = { csv, descriptorParameters, parseClass, archive };
