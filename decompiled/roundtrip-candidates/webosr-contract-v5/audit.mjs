import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import { fileURLToPath, pathToFileURL } from 'node:url';

const own = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(own, '../../..');
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const full = p => path.resolve(root, p);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const bytes = p => fs.readFileSync(full(p));
const json = p => JSON.parse(bytes(p));
const need = (ok, code) => { if (!ok) throw Error(code); };
const same = (a, b) => JSON.stringify(a) === JSON.stringify(b);
const write = (p, value) => {
  const dest = path.resolve(own, p);
  need(dest.startsWith(own + path.sep), 'WRITE_OUTSIDE_OWN_DIRECTORY');
  fs.mkdirSync(path.dirname(dest), { recursive: true });
  fs.writeFileSync(dest, typeof value === 'string' || Buffer.isBuffer(value)
    ? value : JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
};
const ownJson = p => JSON.parse(fs.readFileSync(path.resolve(own, p)));
const v3 = 'decompiled/roundtrip-candidates/webosr-v3/';
const v4 = 'decompiled/roundtrip-candidates/webosr-v4/';
const P = 'com/moonsworth/webosr/';
const doc = 'fabric-mod/docs/deobfuscation/roundtrip/webosr-contract-v5.md';
const jar = 'fabric-mod/tools/web-runtime/runtime/webosr.jar';
const verifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const strict = v4 + 'evidence/reports/experiment-03-original-to-final.json';
const javap = v3 + 'evidence/original/original-javap.txt';
const lineage = v4 + 'evidence/experiment-02-source-linkage.json';
const inventory = v3 + 'evidence/original/class-inventory.json';
const parser = v4 + 'bridge-exceptions.mjs';
const scopes = ['BridgeValueCodec', 'NativeHandle', 'handler/FunctionJS',
  'javascript/CallbackJS', 'javascript/FunctionBus', 'wrappers/Browser',
  'wrappers/PromiseJS', 'wrappers/WebEngine'];
const expected = {
  'lunar-original.jar': '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
  [jar]: '9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392',
  [verifier]: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
  [javap]: '441d0c3e5f68913f53682c61dcdbcff1340e69767bb595a9bf80c63953a8428e'
};

function sealRows() {
  const seals = [v3 + 'evidence/artifacts.json', v4 + 'evidence/artifacts-seal.json'];
  const rows = seals.flatMap(p => json(p).files.map(r => ({ ...r,
    path: r.relative_to === 'candidate root' ? v3 + r.path : r.path })));
  return { seals, rows };
}

function capture() {
  need(!fs.existsSync(path.join(own, 'evidence/protected-before.json')), 'CAPTURE_EXISTS');
  const { seals, rows } = sealRows();
  const linked = json(lineage);
  const sources = scopes.map(s => {
    const r = linked.filter(x => x.entry === P + s + '.java');
    need(r.length === 1, 'SOURCE_LINEAGE_UNIQUE:' + s);
    need(r[0].selected_sha256 === r[0].compiler_input_sha256, 'COMPILE_SOURCE_LINK:' + s);
    return r[0];
  });
  const protectedPaths = [...new Set([
    ...Object.keys(expected), ...seals, strict, lineage, inventory, parser,
    v4 + 'evidence/source-provenance.json', v4 + 'evidence/safety-gates.json',
    v4 + 'evidence/jni-unchanged.json', v4 + 'evidence/report.json',
    'fabric-mod/docs/deobfuscation/roundtrip/webosr-v3.md',
    'fabric-mod/docs/deobfuscation/roundtrip/webosr-v4.md',
    'decompiled/roundtrip-candidates/cycle-v5-coordination/README.md',
    ...sources.map(x => x.selected_source),
    ...fs.readdirSync(full('fabric-mod/tools/web-runtime/runtime/natives'))
      .filter(n => n.toLowerCase().endsWith('.dll'))
      .map(n => 'fabric-mod/tools/web-runtime/runtime/natives/' + n)
  ])].sort();
  const before = protectedPaths.map(p => {
    const b = bytes(p), h = sha(b);
    if (expected[p]) need(h === expected[p], 'BASELINE_HASH:' + p);
    const sealed = rows.filter(r => r.path === p);
    for (const r of sealed) need(h === r.sha256, 'HISTORICAL_SEAL_DRIFT:' + p);
    if ((p.startsWith(v3) || p.startsWith(v4)) && !seals.includes(p))
      need(sealed.length > 0, 'UNSEALED_HISTORICAL_INPUT:' + p);
    return { path: p, bytes: b.length, sha256: h,
      historical_seal_verified: sealed.length > 0,
      expected_baseline_verified: Boolean(expected[p]) };
  });
  need(before.filter(r => r.path.endsWith('.dll')).length === 10, 'NATIVE_INPUT_HASH_COUNT');
  write('evidence/protected-before.json', { schema_version: 1, inputs: before });
  const copies = [];
  for (const r of sources) {
    const target = 'sources/' + r.entry;
    const b = bytes(r.selected_source);
    need(sha(b) === r.selected_sha256, 'SOURCE_BACKING_HASH');
    write(target, b);
    copies.push({ entry: r.entry, selected_source: r.selected_source,
      compiler_input_sha256: r.compiler_input_sha256,
      source_sha256: r.selected_sha256, preserved_path: rel(path.join(own, target)),
      copy_sha256: sha(b), byte_identical: true });
  }
  write('evidence/source-backing.json', { schema_version: 1, historical_linkage: lineage,
    historical_linkage_sha256: sha(bytes(lineage)), sources: copies });
  write('evidence/saved-strict-report.json', bytes(strict));
  write('evidence/capture-receipt.json', { schema_version: 1, date: '2026-11-29',
    action: 'Static input hashing and exact source/report copying only',
    protected_files: before.length, source_files: copies.length,
    saved_report: strict, saved_report_sha256: sha(bytes(strict)),
    new_wrapper_compilations: 0, verifier_replays: 0, target_code_executed: false });
  return { captured: true, protected_files: before.length, sources: copies.length };
}

function protectedNow() {
  return ownJson('evidence/protected-before.json').inputs.map(r => {
    const b = bytes(r.path), h = sha(b);
    need(b.length === r.bytes && h === r.sha256, 'PROTECTED_INPUT_DRIFT:' + r.path);
    return { ...r, after_sha256: h, unchanged: true };
  });
}

function crc32(b) {
  let c = 0xffffffff;
  for (const x of b) { c ^= x; for (let i = 0; i < 8; i++) c = (c >>> 1) ^ ((c & 1) ? 0xedb88320 : 0); }
  return (c ^ 0xffffffff) >>> 0;
}

// A deliberately bounded read-only ZIP reader: no extraction, Zip64 or encryption.
function readJar(b) {
  let e = -1;
  for (let p = b.length - 22; p >= Math.max(0, b.length - 65557); p--)
    if (b.readUInt32LE(p) === 0x06054b50 && p + 22 + b.readUInt16LE(p + 20) === b.length) { e = p; break; }
  need(e >= 0, 'ZIP_EOCD');
  need(b.readUInt16LE(e + 4) === 0 && b.readUInt16LE(e + 6) === 0, 'ZIP_MULTIDISK');
  const count = b.readUInt16LE(e + 10), start = b.readUInt32LE(e + 16), size = b.readUInt32LE(e + 12);
  need(count !== 0xffff && start !== 0xffffffff && start + size === e, 'ZIP_LAYOUT');
  need(count === b.readUInt16LE(e + 8), 'ZIP_ENTRY_COUNT');
  let at = start;
  const entries = new Map();
  for (let i = 0; i < count; i++) {
    need(b.readUInt32LE(at) === 0x02014b50, 'ZIP_CENTRAL_MAGIC');
    const flags = b.readUInt16LE(at + 8), compression = b.readUInt16LE(at + 10);
    const crc = b.readUInt32LE(at + 16), packed = b.readUInt32LE(at + 20), length = b.readUInt32LE(at + 24);
    const n = b.readUInt16LE(at + 28), extra = b.readUInt16LE(at + 30), comment = b.readUInt16LE(at + 32);
    const name = b.subarray(at + 46, at + 46 + n).toString('utf8'), local = b.readUInt32LE(at + 42);
    need(!(flags & 1) && [0, 8].includes(compression) && length <= 1048576, 'ZIP_UNSUPPORTED');
    need(!entries.has(name) && local < start && b.readUInt32LE(local) === 0x04034b50, 'ZIP_LOCAL_LAYOUT');
    const ln = b.readUInt16LE(local + 26), lx = b.readUInt16LE(local + 28);
    need(b.subarray(local + 30, local + 30 + ln).toString('utf8') === name, 'ZIP_LOCAL_NAME');
    const begin = local + 30 + ln + lx;
    need(begin + packed <= start, 'ZIP_DATA_BOUND');
    const payload = b.subarray(begin, begin + packed);
    const data = compression === 0 ? Buffer.from(payload) : zlib.inflateRawSync(payload, { maxOutputLength: 1048576 });
    need(data.length === length && crc32(data) === crc, 'ZIP_PAYLOAD_INTEGRITY');
    entries.set(name, data);
    at += 46 + n + extra + comment;
  }
  need(at === start + size, 'ZIP_CENTRAL_END');
  return entries;
}

// Supplement the unchanged parseClass export with resolved CP reference operands.
function pool(b) {
  let p = 8;
  const count = b.readUInt16BE(p); p += 2;
  const cp = Array(count);
  for (let i = 1; i < count; i++) {
    const t = b[p++];
    if (t === 1) { const n = b.readUInt16BE(p); p += 2; cp[i] = { t, value: b.subarray(p, p + n).toString('utf8') }; p += n; }
    else if ([3, 4].includes(t)) { cp[i] = { t, value: t === 3 ? b.readInt32BE(p) : b.readFloatBE(p) }; p += 4; }
    else if ([5, 6].includes(t)) { cp[i] = { t, value: b.subarray(p, p + 8).toString('hex') }; p += 8; i++; }
    else if ([7, 8, 16, 19, 20].includes(t)) { cp[i] = { t, a: b.readUInt16BE(p) }; p += 2; }
    else if ([9, 10, 11, 12, 17, 18].includes(t)) { cp[i] = { t, a: b.readUInt16BE(p), b: b.readUInt16BE(p + 2) }; p += 4; }
    else if (t === 15) { cp[i] = { t, kind: b[p], a: b.readUInt16BE(p + 1) }; p += 3; }
    else throw Error('CP_TAG:' + t);
    need(p <= b.length, 'CP_TRUNCATED');
  }
  const utf = i => { need(cp[i]?.t === 1, 'CP_UTF'); return cp[i].value; };
  const cls = i => { need(cp[i]?.t === 7, 'CP_CLASS'); return utf(cp[i].a); };
  const ref = i => {
    const r = cp[i]; need(Boolean(r), 'CP_INDEX');
    if ([9, 10, 11].includes(r.t)) {
      const n = cp[r.b]; need(n?.t === 12, 'CP_NAME_TYPE');
      return cls(r.a) + '.' + utf(n.a) + ':' + utf(n.b);
    }
    if (r.t === 7) return cls(i);
    if (r.t === 8) return utf(r.a);
    if (r.t === 18) { const n = cp[r.b]; need(n?.t === 12, 'CP_DYNAMIC_TYPE'); return 'bootstrap[' + r.a + '].' + utf(n.a) + ':' + utf(n.b); }
    if ([3, 4, 5, 6].includes(r.t)) return String(r.value);
    throw Error('CP_OPERAND_TAG:' + r.t);
  };
  return { cp, ref };
}

const opnames = (`nop aconst_null iconst_m1 iconst_0 iconst_1 iconst_2 iconst_3 iconst_4 iconst_5 lconst_0 lconst_1 fconst_0 fconst_1 fconst_2 dconst_0 dconst_1 bipush sipush ldc ldc_w ldc2_w iload lload fload dload aload iload_0 iload_1 iload_2 iload_3 lload_0 lload_1 lload_2 lload_3 fload_0 fload_1 fload_2 fload_3 dload_0 dload_1 dload_2 dload_3 aload_0 aload_1 aload_2 aload_3 iaload laload faload daload aaload baload caload saload istore lstore fstore dstore astore istore_0 istore_1 istore_2 istore_3 lstore_0 lstore_1 lstore_2 lstore_3 fstore_0 fstore_1 fstore_2 fstore_3 dstore_0 dstore_1 dstore_2 dstore_3 astore_0 astore_1 astore_2 astore_3 iastore lastore fastore dastore aastore bastore castore sastore pop pop2 dup dup_x1 dup_x2 dup2 dup2_x1 dup2_x2 swap iadd ladd fadd dadd isub lsub fsub dsub imul lmul fmul dmul idiv ldiv fdiv ddiv irem lrem frem drem ineg lneg fneg dneg ishl lshl ishr lshr iushr lushr iand land ior lor ixor lxor iinc i2l i2f i2d l2i l2f l2d f2i f2l f2d d2i d2l d2f i2b i2c i2s lcmp fcmpl fcmpg dcmpl dcmpg ifeq ifne iflt ifge ifgt ifle if_icmpeq if_icmpne if_icmplt if_icmpge if_icmpgt if_icmple if_acmpeq if_acmpne goto jsr ret tableswitch lookupswitch ireturn lreturn freturn dreturn areturn return getstatic putstatic getfield putfield invokevirtual invokespecial invokestatic invokeinterface invokedynamic new newarray anewarray arraylength athrow checkcast instanceof monitorenter monitorexit wide multianewarray ifnull ifnonnull goto_w jsr_w`).split(' ');

function decode(code, refs) {
  const result = [];
  for (let p = 0; p < code.length;) {
    const offset = p, opcode = code[p++], op = opnames[opcode];
    need(Boolean(op) && ![168, 169, 170, 171, 196, 197, 201].includes(opcode), 'UNSUPPORTED_OPCODE:' + opcode);
    const r = { offset, op, opcode };
    if (opcode === 16) { r.operand = code.readInt8(p); p++; }
    else if (opcode === 17) { r.operand = code.readInt16BE(p); p += 2; }
    else if (opcode === 18 || [19, 20].includes(opcode) || (opcode >= 178 && opcode <= 187) || [189, 192, 193].includes(opcode)) {
      const i = opcode === 18 ? code[p++] : code.readUInt16BE(p);
      if (opcode !== 18) p += 2;
      r.cp_index = i; r.ref = refs.ref(i);
      if (opcode === 185) { r.arg_slots = code[p++]; need(code[p++] === 0, 'INVOKEINTERFACE_ZERO'); }
      if (opcode === 186) { need(code.readUInt16BE(p) === 0, 'INVOKEDYNAMIC_ZERO'); p += 2; }
    } else if ((opcode >= 21 && opcode <= 25) || (opcode >= 54 && opcode <= 58) || opcode === 188) { r.operand = code[p++]; }
    else if (opcode === 132) { r.operand = [code[p++], code.readInt8(p)]; p++; }
    else if ((opcode >= 153 && opcode <= 167) || opcode === 198 || opcode === 199) { r.target = offset + code.readInt16BE(p); p += 2; }
    else if (opcode === 200) { r.target = offset + code.readInt32BE(p); p += 4; }
    need(p <= code.length, 'INSTRUCTION_TRUNCATED');
    r.bytes_hex = code.subarray(offset, p).toString('hex');
    result.push(r);
  }
  const offsets = new Set(result.map(x => x.offset));
  for (const r of result) if ('target' in r) need(offsets.has(r.target), 'INVALID_BRANCH_TARGET');
  return result;
}

function reviewedMethods(classBytes, parseClass) {
  const c = parseClass(classBytes), refs = pool(classBytes);
  const methods = c.methods.map(m => {
    const a = m.attributes.items.filter(x => x.name === 'Code');
    need(a.length === ((m.access & 0x500) ? 0 : 1), 'CODE_CARDINALITY');
    const r = { name: m.name, descriptor: m.descriptor, flags: m.access, instructions: [], handlers: [] };
    if (!a.length) return r;
    let p = a[0].data;
    r.max_stack = classBytes.readUInt16BE(p); r.max_locals = classBytes.readUInt16BE(p + 2);
    const length = classBytes.readUInt32BE(p + 4); p += 8;
    need(p + length + 2 <= a[0].end, 'CODE_BOUND');
    r.code_sha256 = sha(classBytes.subarray(p, p + length));
    r.code_attribute_sha256 = sha(classBytes.subarray(a[0].start, a[0].end));
    r.instructions = decode(classBytes.subarray(p, p + length), refs);
    r.code_start = p;
    p += length;
    const n = classBytes.readUInt16BE(p); p += 2;
    for (let j = 0; j < n; j++, p += 8) {
      const type = classBytes.readUInt16BE(p + 6);
      r.handlers.push({ start: classBytes.readUInt16BE(p), end: classBytes.readUInt16BE(p + 2),
        target: classBytes.readUInt16BE(p + 4), type: type ? refs.ref(type) : '*' });
    }
    need(p + 2 <= a[0].end, 'HANDLER_BOUND');
    return r;
  });
  return { owner: c.name, sha256: sha(classBytes), flags: c.flags,
    fields: c.fields.map(f => ({ name: f.name, descriptor: f.descriptor, flags: f.access })), methods };
}

function parseJavap(text) {
  const lines = text.split(/\r?\n/), classes = new Map();
  let cls = null;
  for (let i = 0; i < lines.length; i++) {
    const header = /^Classfile .*![\/]?(.+)\.class$/.exec(lines[i]);
    if (header) { need(!classes.has(header[1]), 'JAVAP_DUPLICATE_CLASS'); cls = { owner: header[1], methods: [], start_line: i + 1 }; classes.set(header[1], cls); }
    if (!cls || !/^  (?:.*\);|static \{\};)$/.test(lines[i])) continue;
    if (!/^    descriptor: \(/.test(lines[i + 1] ?? '')) continue;
    const signature = lines[i].trim(), descriptor = lines[i + 1].trim().slice(12);
    const token = signature.split('(')[0].split(' ').at(-1);
    const name = signature === 'static {};' ? '<clinit>' : token.includes('.') ? '<init>' : token;
    const flags = /\(0x([\da-f]+)\)/i.exec(lines[i + 2]);
    need(Boolean(flags), 'JAVAP_FLAGS');
    let end = i + 3;
    while (end < lines.length && !/^  \S/.test(lines[end]) && lines[end] !== '}' && !lines[end].startsWith('Classfile ')) end++;
    const instructions = [];
    for (let j = i + 3; j < end; j++) {
      const m = /^\s+(\d+): (\w+)\s*(.*)$/.exec(lines[j]);
      if (m) instructions.push({ offset: Number(m[1]), op: m[2], text: lines[j], line: j + 1 });
    }
    cls.methods.push({ name, descriptor, flags: parseInt(flags[1], 16), start_line: i + 1,
      end_line: end, lines: lines.slice(i, end), instructions });
  }
  return classes;
}

function one(a, predicate, error) { const found = a.filter(predicate); need(found.length === 1, error); return found[0]; }
function method(classes, owner, name, descriptor) {
  const c = classes.get(P + owner); need(Boolean(c), 'OWNER_ABSENT:' + owner);
  return one(c.methods, m => m.name === name && m.descriptor === descriptor,
    'METHOD_ABSENT_OR_AMBIGUOUS:' + owner + '.' + name + descriptor);
}
const B = 'javascript/FunctionBus', Q = 'wrappers/PromiseJS', E = 'wrappers/WebEngine', N = 'NativeHandle';
const pair = 'L' + P + 'javascript/FunctionBus$MethodInstancePair;';
const promise = 'L' + P + Q + ';', browser = 'L' + P + 'wrappers/Browser;';
const invokeDesc = '(' + promise + browser + 'Ljava/lang/String;[Ljava/lang/String;)V';
const completeDesc = '(' + promise + pair + 'Ljava/lang/Object;)V';
const paramDesc = '(' + pair + promise + browser + '[Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;';
const lambdaDesc = '(' + pair + '[Ljava/lang/Object;' + promise + ')V';

function contracts(classes, sources) {
  const checks = [];
  const at = (owner, name, desc, offset, op, extra = {}) => {
    const m = method(classes, owner, name, desc), x = one(m.instructions, i => i.offset === offset, 'OFFSET_ABSENT');
    need(x.op === op && Object.entries(extra).every(([k, v]) => same(x[k], v)), 'OP_CONTRACT:' + owner + '.' + name + '@' + offset);
    return x;
  };
  const ref = (owner, name, desc, offset, op, target) => at(owner, name, desc, offset, op, { ref: target });
  const expect = (id, fn) => { fn(); checks.push({ id, status: 'PASS' }); };
  expect('C01_source_payloads_and_selection', () => {
    need(sources.length === 8 && new Set(sources.map(s => s.entry)).size === 8, 'SOURCE_CLOSURE');
    for (const s of sources) need(s.sha256 === s.expected_sha256, 'SOURCE_HASH_DRIFT:' + s.entry);
  });
  expect('C02_native_bind_unbind_boundary', () => {
    for (const [n, d] of [['bindFunction', '(Ljava/lang/String;L' + P + 'handler/FunctionJS;)V'], ['unbindFunction', '(Ljava/lang/String;)V']]) {
      const m = method(classes, 'wrappers/Browser', n, d);
      need(m.flags === 0x101 && !m.instructions.length, 'NATIVE_BROWSER_BOUNDARY');
    }
    const cb = method(classes, 'handler/FunctionJS', 'invoke', invokeDesc);
    need(cb.flags === 0x401 && !cb.instructions.length, 'CALLBACK_DESCRIPTOR');
  });
  expect('C03_subscribe_reflection_and_type_capture', () => {
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 106, 'invokevirtual', 'java/lang/Class.getMethods:()[Ljava/lang/reflect/Method;');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 137, 'invokevirtual', 'java/lang/reflect/Method.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 158, 'invokestatic', 'java/lang/reflect/Modifier.isStatic:(I)Z');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 187, 'invokevirtual', 'java/lang/invoke/MethodHandles$Lookup.unreflect:(Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 302, 'invokevirtual', 'java/lang/reflect/Parameter.getParameterizedType:()Ljava/lang/reflect/Type;');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 305, 'invokevirtual', 'java/lang/Object.getClass:()Ljava/lang/Class;');
    ref(B, 'subscribe', '(Ljava/lang/Object;)V', 353, 'invokeinterface', P + 'javascript/CallbackJS.async:()Z');
  });
  expect('C04_routing_unknown_has_no_completion', () => {
    at(B, 'invoke', invokeDesc, 21, 'ifeq', { target: 44 });
    ref(B, 'invoke', invokeDesc, 36, 'invokestatic', 'java/util/Arrays.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;');
    at(B, 'invoke', invokeDesc, 62, 'ifnull', { target: 77 });
    ref(B, 'invoke', invokeDesc, 73, 'invokevirtual', P + B + '.invoke:' + invokeDesc);
    at(B, 'invoke', invokeDesc, 76, 'return');
    at(B, 'invoke', invokeDesc, 95, 'ifnonnull', { target: 99 });
    at(B, 'invoke', invokeDesc, 98, 'return');
  });
  expect('C05_arity_before_parameter_conversion', () => {
    at(B, 'buildInvocationParameters', paramDesc, 7, 'if_icmpge', { target: 32 });
    at(B, 'buildInvocationParameters', paramDesc, 31, 'athrow');
    at(B, 'buildInvocationParameters', paramDesc, 36, 'ifne', { target: 71 });
    at(B, 'buildInvocationParameters', paramDesc, 46, 'if_icmple', { target: 71 });
    at(B, 'buildInvocationParameters', paramDesc, 70, 'athrow');
    ref(B, 'buildInvocationParameters', paramDesc, 247, 'invokevirtual', P + B + '.stringToObject:(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;');
    ref(B, 'buildInvocationParameters', paramDesc, 273, 'invokevirtual', P + Q + '.bindBridgeCodec:(L' + P + 'BridgeValueCodec;Ljava/lang/Class;)V');
  });
  expect('C06_async_true_direct_false_queue_add', () => {
    ref(B, 'invoke', invokeDesc, 130, 'getfield', P + B + '$MethodInstancePair.async:Z');
    at(B, 'invoke', invokeDesc, 133, 'ifeq', { target: 172 });
    ref(B, 'invoke', invokeDesc, 143, 'invokevirtual', 'java/lang/invoke/MethodHandle.invokeWithArguments:([Ljava/lang/Object;)Ljava/lang/Object;');
    ref(B, 'invoke', invokeDesc, 154, 'invokevirtual', P + B + '.completePromiseIfNeeded:' + completeDesc);
    ref(B, 'invoke', invokeDesc, 172, 'getstatic', P + B + '.MAIN_ACTOR_QUEUE:Ljava/util/concurrent/ArrayBlockingQueue;');
    ref(B, 'invoke', invokeDesc, 186, 'invokevirtual', 'java/util/concurrent/ArrayBlockingQueue.add:(Ljava/lang/Object;)Z');
  });
  expect('C07_queue_capacity_static_and_drain_order', () => {
    const f = one(classes.get(P + B).fields, f => f.name === 'MAIN_ACTOR_QUEUE', 'QUEUE_FIELD');
    need(f.flags === 0x1c, 'QUEUE_STATIC_FINAL');
    at(B, '<clinit>', '()V', 4, 'sipush', { operand: 4096 });
    ref(B, 'consumeMainActorQueue', '()V', 3, 'invokevirtual', 'java/util/concurrent/ArrayBlockingQueue.poll:()Ljava/lang/Object;');
    at(B, 'consumeMainActorQueue', '()V', 11, 'ifnull', { target: 23 });
    ref(B, 'consumeMainActorQueue', '()V', 15, 'invokeinterface', 'java/lang/Runnable.run:()V');
    at(B, 'consumeMainActorQueue', '()V', 20, 'goto', { target: 0 });
    need(!method(classes, B, 'consumeMainActorQueue', '()V').handlers.length, 'QUEUE_DRAIN_CATCH_ADDED');
  });
  expect('C08_owner_guard_only_queue_before_native_iteration', () => {
    ref(E, '<init>', '(J)V', 6, 'invokestatic', 'java/lang/Thread.currentThread:()Ljava/lang/Thread;');
    ref(E, '<init>', '(J)V', 9, 'putfield', P + E + '.owner:Ljava/lang/Thread;');
    ref(E, 'invokeIteration', '()V', 7, 'invokevirtual', 'java/lang/Object.equals:(Ljava/lang/Object;)Z');
    at(E, 'invokeIteration', '()V', 10, 'ifeq', { target: 16 });
    ref(E, 'invokeIteration', '()V', 13, 'invokestatic', P + B + '.consumeMainActorQueue:()V');
    ref(E, 'invokeIteration', '()V', 17, 'invokevirtual', P + E + '.invokeIteration0:()V');
    need(!method(classes, E, 'invokeIteration', '()V').handlers.length, 'ITERATION_CATCH_ADDED');
  });
  expect('C09_manual_promise_suppresses_auto_completion', () => {
    ref(B, 'completePromiseIfNeeded', completeDesc, 1, 'getfield', P + B + '$MethodInstancePair.hasPromiseJS:Z');
    at(B, 'completePromiseIfNeeded', completeDesc, 4, 'ifeq', { target: 8 });
    at(B, 'completePromiseIfNeeded', completeDesc, 7, 'return');
  });
  expect('C10_auto_null_value_void_return_paths', () => {
    at(B, 'completePromiseIfNeeded', completeDesc, 15, 'if_acmpeq', { target: 49 });
    at(B, 'completePromiseIfNeeded', completeDesc, 19, 'ifnonnull', { target: 33 });
    at(B, 'completePromiseIfNeeded', completeDesc, 23, 'aconst_null');
    ref(B, 'completePromiseIfNeeded', completeDesc, 27, 'invokevirtual', P + Q + '._resolve:(Ljava/lang/String;)V');
    ref(B, 'completePromiseIfNeeded', completeDesc, 40, 'invokevirtual', P + B + '.objectToString:(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;');
    ref(B, 'completePromiseIfNeeded', completeDesc, 43, 'invokevirtual', P + Q + '._resolve:(Ljava/lang/String;)V');
    ref(B, 'completePromiseIfNeeded', completeDesc, 50, 'invokevirtual', P + Q + '.resolve:()V');
  });
  expect('C11_exception_tables_do_not_auto_reject', () => {
    need(same(method(classes, B, 'invoke', invokeDesc).handlers, [
      { start: 99, end: 113, target: 116, type: 'java/lang/IllegalArgumentException' },
      { start: 136, end: 157, target: 160, type: 'java/lang/Throwable' }
    ]), 'INVOKE_HANDLER_CONTRACT');
    const m = method(classes, B, 'lambda$invoke$0', lambdaDesc);
    need(same(m.handlers, [{ start: 0, end: 18, target: 21, type: 'java/lang/Throwable' }]), 'LAMBDA_HANDLER_CONTRACT');
    for (const x of [method(classes, B, 'invoke', invokeDesc), m])
      need(!x.instructions.some(i => /PromiseJS\.reject/.test(i.ref ?? '')), 'AUTO_REJECT_ADDED');
  });
  expect('C12_promise_handle_volatile_not_synchronized', () => {
    const f = one(classes.get(P + Q).fields, f => f.name === 'handle' && f.descriptor === 'J', 'PROMISE_HANDLE');
    need(f.flags === 0x42, 'PROMISE_VOLATILE_FLAG');
    need(!classes.get(P + Q).methods.some(m => (m.flags & 0x20) || m.instructions.some(i => ['monitorenter', 'monitorexit'].includes(i.op))), 'PROMISE_LOCK_ADDED');
  });
  expect('C13_four_completion_state_transitions', () => {
    for (const [name, desc, nativeName] of [['_resolve', '(Ljava/lang/String;)V', 'resolve0'], ['resolve', '()V', 'resolve1'], ['reject', '(Ljava/lang/String;)V', 'reject0'], ['reject', '()V', 'reject1']]) {
      const m = method(classes, Q, name, desc), takesString = desc.startsWith('(Ljava');
      ref(Q, name, desc, 1, 'getfield', P + Q + '.handle:J');
      at(Q, name, desc, 4, 'lconst_0');
      at(Q, name, desc, 5, 'lcmp');
      at(Q, name, desc, 6, 'ifne', { target: 19 });
      ref(Q, name, desc, 13, 'ldc', 'Future already completed');
      at(Q, name, desc, 18, 'athrow');
      ref(Q, name, desc, takesString ? 21 : 20, 'invokevirtual', P + Q + '.' + nativeName + ':' + desc);
      at(Q, name, desc, takesString ? 25 : 24, 'lconst_0');
      ref(Q, name, desc, takesString ? 26 : 25, 'putfield', P + Q + '.handle:J');
      ref(Q, name, desc, takesString ? 30 : 29, 'invokevirtual', P + Q + '.clearBridgeCodec:()V');
      at(Q, name, desc, takesString ? 33 : 32, 'return');
      need(m.flags === 1 && !m.handlers.length, 'COMPLETION_HANDLER_OR_FLAGS');
      const n = method(classes, Q, nativeName, desc);
      need(n.flags === 0x102 && !n.instructions.length, 'COMPLETION_NATIVE_BOUNDARY');
    }
  });
  expect('C14_codec_bind_clear_and_resolution_precedence', () => {
    ref(Q, 'resolve', '(Ljava/lang/Object;)V', 28, 'invokevirtual', P + Q + '._resolve:(Ljava/lang/String;)V');
    ref(Q, 'resolve', '(Ljava/lang/Object;)V', 56, 'invokeinterface', P + 'BridgeValueCodec.objectToString:(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;');
    ref(Q, 'resolve', '(Ljava/lang/Object;)V', 77, 'invokevirtual', P + Q + '._resolve:(Ljava/lang/String;)V');
    at(Q, 'resolve', '(Ljava/lang/Object;)V', 100, 'athrow');
    at(Q, 'clearBridgeCodec', '()V', 1, 'aconst_null');
    at(Q, 'clearBridgeCodec', '()V', 6, 'aconst_null');
    ref(Q, 'clearBridgeCodec', '()V', 2, 'putfield', P + Q + '.bridgeCodec:L' + P + 'BridgeValueCodec;');
    ref(Q, 'clearBridgeCodec', '()V', 7, 'putfield', P + Q + '.bridgeValueType:Ljava/lang/Class;');
  });
  expect('C15_close_native_then_clear_only_on_success', () => {
    at(N, 'close', '()V', 1, 'getfield', { ref: P + N + '.handle:J' });
    at(N, 'close', '()V', 4, 'lconst_0');
    at(N, 'close', '()V', 5, 'lcmp');
    at(N, 'close', '()V', 6, 'ifeq', { target: 18 });
    ref(N, 'close', '()V', 10, 'invokevirtual', P + N + '.destroy:()V');
    at(N, 'close', '()V', 14, 'lconst_0');
    ref(N, 'close', '()V', 15, 'putfield', P + N + '.handle:J');
    at(N, 'close', '()V', 18, 'return');
    const m = method(classes, N, 'close', '()V');
    need(m.flags === 1 && !m.handlers.length, 'CLOSE_HANDLER_OR_FLAGS');
    const f = one(classes.get(P + N).fields, f => f.name === 'handle', 'BASE_HANDLE');
    need(f.flags === 2, 'BASE_HANDLE_FLAGS');
    for (const owner of ['wrappers/Browser', E]) {
      need(method(classes, owner, 'destroy', '()V').flags === 0x104, 'DESTROY_NATIVE');
      need(!classes.get(P + owner).methods.some(m => m.name === 'close'), 'CLOSE_OVERRIDE');
    }
  });
  return checks;
}

function validateStrict(r, originalEntries) {
  need(r.schema_version === 1 && r.tool === 'RecoveredClassVerifier' && r.policy === 'resolved-class-structure-v1', 'STRICT_POLICY');
  need(r.original_jar_sha256 === expected[jar] && r.target_classes_loaded_or_executed === false, 'STRICT_IDENTITY');
  need(r.selected === 37 && r.results.length === 37 && r.matched === 35 && r.mismatched === 0 && r.unresolved === 2, 'STRICT_COUNTS');
  need(r.original_missing === 0 && r.original_only_count === 0 && r.errors.length === 0 && r.selected_scope_matches === false, 'STRICT_COMPLETE_FAILURE');
  need(same(r.results.map(x => x.entry).sort(), [...originalEntries.keys()].filter(x => x.endsWith('.class')).sort()), 'STRICT_SELECTION');
  const failures = r.results.filter(x => x.status !== 'MATCH');
  need(same(failures.map(x => x.entry).sort(), [P + 'handler/FileSystem$Payload.class', P + 'javascript/FunctionBus$MethodInstancePair.class']), 'STRICT_RECORD_RETENTION');
  need(failures.every(x => x.status === 'UNRESOLVED' && x.reason === 'unsupported class attribute Record'), 'STRICT_UNSUPPORTED_RECORDS');
  for (const x of r.results) need(sha(originalEntries.get(x.entry)) === x.original_sha256, 'STRICT_ORIGINAL_CLASS_LINK:' + x.entry);
  return failures;
}

async function audit() {
  need(!fs.existsSync(path.join(own, 'evidence/audit-result.json')), 'AUDIT_EXISTS');
  const start = new Date().toISOString();
  protectedNow();
  const { parseClass } = await import(pathToFileURL(full(parser)).href);
  const entries = readJar(bytes(jar));
  const report = ownJson('evidence/saved-strict-report.json');
  need(sha(fs.readFileSync(path.join(own, 'evidence/saved-strict-report.json'))) === sha(bytes(strict)), 'STRICT_COPY_BYTES');
  const failures = validateStrict(report, entries);
  const sources = ownJson('evidence/source-backing.json').sources.map(r => ({
    ...r, sha256: sha(bytes(r.preserved_path)), expected_sha256: r.compiler_input_sha256
  }));
  const classes = new Map(scopes.map(s => [P + s, reviewedMethods(entries.get(P + s + '.class'), parseClass)]));
  const selected = new Map([...classes].map(([n, c]) => [n, { ...c, methods: c.methods.filter(m => {
    if (n === P + 'wrappers/Browser') return ['<init>', 'bindFunction', 'unbindFunction', 'destroy'].includes(m.name);
    if (n === P + E) return ['<init>', 'invokeIteration', 'invokeIteration0', 'createBrowser', 'destroy'].includes(m.name);
    return true;
  }) }]));
  const j = parseJavap(bytes(javap).toString('utf8'));
  const witnesses = [];
  for (const [n, c] of selected) {
    const saved = j.get(n); need(Boolean(saved), 'JAVAP_OWNER_ABSENT');
    const historical = report.results.find(r => r.entry === n + '.class');
    need(historical?.status === 'MATCH' && historical.original_sha256 === c.sha256, 'BACKED_OWNER_NOT_MATCH');
    for (const m of c.methods) {
      const jm = one(saved.methods, r => r.name === m.name && r.descriptor === m.descriptor, 'JAVAP_METHOD_UNIQUE:' + n + '.' + m.name);
      need(jm.flags === m.flags, 'JAVAP_METHOD_FLAGS');
      need(same(jm.instructions.map(i => [i.offset, i.op]), m.instructions.map(i => [i.offset, i.op])), 'JAVAP_OPCODE_COVERAGE:' + n + '.' + m.name);
      witnesses.push({ owner: n, original_class_sha256: c.sha256, historical_status: historical.status,
        historical_candidate_sha256: historical.recompiled_sha256,
        ...m, javap: { path: javap, sha256: expected[javap], start_line: jm.start_line, end_line: jm.end_line },
        instructions: m.instructions.map((i, k) => ({ ...i, javap_line: jm.instructions[k].line,
          javap_text: jm.instructions[k].text })) });
    }
  }
  const checks = contracts(classes, sources);
  const controls = [];
  const control = (id, expectedPass, fn, expectedError) => {
    try {
      fn(); need(expectedPass, 'CONTROL_FALSE_ACCEPT:' + id);
      controls.push({ id, expected: 'ACCEPT', observed: 'ACCEPT', passed: true });
    } catch (e) {
      if (expectedPass || e.message.startsWith('CONTROL_FALSE_ACCEPT:')) throw e;
      need(!expectedError || e.message.includes(expectedError), 'CONTROL_WRONG_REJECTION:' + id + ':' + e.message);
      controls.push({ id, expected: 'REJECT', observed: 'REJECT', reason: e.message, passed: true });
    }
  };
  const clone = () => new Map([...classes].map(([n, c]) => [n, structuredClone(c)]));
  const mutateInstruction = (map, o, n, d, at, change) => {
    Object.assign(one(method(map, o, n, d).instructions, x => x.offset === at, 'CONTROL_OFFSET'), change);
  };
  control('positive_original_bytes_and_exact_source_payloads', true, () => contracts(classes, sources));
  control('positive_equivalent_javap_CRLF', true, () => {
    const converted = parseJavap(bytes(javap).toString('utf8').replace(/\r?\n/g, '\r\n'));
    need(converted.get(P + Q).methods.length === j.get(P + Q).methods.length, 'CRLF_PARSE');
  });
  control('positive_saved_strict_scope_retains_two_failures', true, () => validateStrict(report, entries));
  control('negative_async_branch_inverted_actual_class_bytes', false, () => {
    const altered = Buffer.from(entries.get(P + B + '.class'));
    const m = method(classes, B, 'invoke', invokeDesc);
    need(altered[m.code_start + 133] === 0x99, 'CONTROL_BYTE_PRECONDITION');
    altered[m.code_start + 133] = 0x9a;
    const changed = new Map(classes); changed.set(P + B, reviewedMethods(altered, parseClass));
    contracts(changed, sources);
  }, 'OP_CONTRACT:javascript/FunctionBus.invoke@133');
  control('negative_handle_cleared_before_native_return', false, () => {
    const changed = clone();
    mutateInstruction(changed, Q, '_resolve', '(Ljava/lang/String;)V', 21, { op: 'putfield', ref: P + Q + '.handle:J' });
    contracts(changed, sources);
  }, 'OP_CONTRACT:wrappers/PromiseJS._resolve@21');
  control('negative_completion_catch_finally_assumption', false, () => {
    const changed = clone(); method(changed, Q, 'resolve', '()V').handlers.push({ start: 19, end: 23, target: 23, type: '*' });
    contracts(changed, sources);
  }, 'COMPLETION_HANDLER_OR_FLAGS');
  control('negative_queue_offer_instead_of_add', false, () => {
    const changed = clone(); mutateInstruction(changed, B, 'invoke', invokeDesc, 186, { ref: 'java/util/concurrent/ArrayBlockingQueue.offer:(Ljava/lang/Object;)Z' });
    contracts(changed, sources);
  }, 'OP_CONTRACT:javascript/FunctionBus.invoke@186');
  control('negative_unknown_routine_no_longer_returns', false, () => {
    const changed = clone(); mutateInstruction(changed, B, 'invoke', invokeDesc, 98, { op: 'athrow' }); contracts(changed, sources);
  }, 'OP_CONTRACT:javascript/FunctionBus.invoke@98');
  control('negative_owner_guard_inverted', false, () => {
    const changed = clone(); mutateInstruction(changed, E, 'invokeIteration', '()V', 10, { op: 'ifne' }); contracts(changed, sources);
  }, 'OP_CONTRACT:wrappers/WebEngine.invokeIteration@10');
  control('negative_manual_promise_auto_completes', false, () => {
    const changed = clone(); mutateInstruction(changed, B, 'completePromiseIfNeeded', completeDesc, 7, { op: 'nop' }); contracts(changed, sources);
  }, 'OP_CONTRACT:javascript/FunctionBus.completePromiseIfNeeded@7');
  control('negative_promise_volatile_removed_actual_class_bytes', false, () => {
    const altered = Buffer.from(entries.get(P + Q + '.class'));
    const c = parseClass(altered), f = one(c.fields, f => f.name === 'handle', 'CONTROL_HANDLE');
    // field_info access_flags is six bytes before its attributes_count offset.
    const accessOffset = f.attributes.countOffset - 6;
    need(altered.readUInt16BE(accessOffset) === 0x42, 'CONTROL_FIELD_PRECONDITION');
    altered.writeUInt16BE(0x2, accessOffset);
    const changed = new Map(classes); changed.set(P + Q, reviewedMethods(altered, parseClass));
    contracts(changed, sources);
  }, 'PROMISE_VOLATILE_FLAG');
  control('negative_source_payload_substitution', false, () => {
    const changed = structuredClone(sources); changed[0].sha256 = sha(Buffer.from('decorative source inventory'));
    contracts(classes, changed);
  }, 'SOURCE_HASH_DRIFT');
  control('negative_native_callback_descriptor_drift', false, () => {
    const changed = clone(); method(changed, 'handler/FunctionJS', 'invoke', invokeDesc).descriptor = '(Ljava/lang/String;)V';
    contracts(changed, sources);
  }, 'METHOD_ABSENT_OR_AMBIGUOUS');
  control('negative_unsupported_record_promoted', false, () => {
    const changed = structuredClone(report); changed.results.find(r => r.status === 'UNRESOLVED').status = 'MATCH';
    validateStrict(changed, entries);
  }, 'STRICT_RECORD_RETENTION');
  control('negative_archive_truncation', false, () => readJar(bytes(jar).subarray(0, -1)), 'ZIP_EOCD');
  const calls = witnesses.flatMap(w => w.instructions.filter(i => /^invoke/.test(i.op)).map(i => ({
    caller_owner: w.owner, caller_name: w.name, caller_descriptor: w.descriptor,
    bytecode_offset: i.offset, opcode: i.op, resolved_callee: i.ref,
    javap_line: i.javap_line, original_class_sha256: w.original_class_sha256,
    evidence_kind: i.op === 'invokedynamic' ? 'exact_bootstrap_callsite_not_native_callback_witness' : 'exact_java_instruction'
  })));
  write('evidence/bytecode-witnesses.json', { schema_version: 1,
    origin: 'Original archive read as ZIP/class bytes only; never target loading or execution',
    original_jar_sha256: expected[jar], unchanged_parser: parser,
    unchanged_parser_sha256: sha(bytes(parser)), javap_sha256: expected[javap],
    source_backing: 'evidence/source-backing.json', owners: selected.size,
    selected_methods: witnesses.length, methods: witnesses });
  write('evidence/exact-call-witnesses.json', { schema_version: 1, calls,
    native_to_java_callback_execution_witnesses: [],
    native_to_java_callback_status: 'UNRESOLVED: the Java interface/declarations do not prove DLL invocation, registration, attachment or thread' });
  write('evidence/controls.json', { schema_version: 1,
    layer: 'Direct contract predicates, parser, and saved strict receipt; semantic controls deliberately bypass outer identity checks',
    positive: controls.filter(c => c.expected === 'ACCEPT').length,
    negative: controls.filter(c => c.expected === 'REJECT').length,
    fixture_policy: 'In-memory byte/model mutation only, never write or execute target classes', controls });
  write('evidence/unresolved.json', { schema_version: 1,
    saved_strict_complete_nonmatches: failures,
    unresolved_native_semantics: [
      'DLL export or RegisterNatives registration and callback invocation',
      'JNI reference retention/release for FunctionJS, Browser, PromiseJS and queued work',
      'Native object/handle allocation, ownership, aliasing, destruction and pointer validity',
      'Callback attachment, callback thread, native reentrancy and thread affinity',
      'String encoding, null versus undefined, Promise rejection/error propagation in JavaScript',
      'unbindFunction/browser close cancellation or drainage of existing callbacks/promises',
      'Native createBrowser result construction, nullability and engine/browser lifetime dependency'
    ], new_attempts_on_unsupported_records: 0 });
  write('evidence/no-replay-receipt.json', { schema_version: 1,
    carried_report: strict, sha256: sha(bytes(strict)), selected: 37, matched: 35, mismatched: 0, unresolved: 2,
    preserved_copy: 'evidence/saved-strict-report.json', byte_identical: true,
    receipt_basis: 'Historical report, source compilation linkage and sealed static evidence; no new compiler/oracle claim',
    carried_candidate_bytes: false, ignored_build_output_required: false,
    new_ordinary_matches: [], new_adapted_matches: [], new_main_jar_matches: [],
    wrapper_compilers_invoked: 0, verifier_invocations: 0, transform_replays: 0,
    target_classes_loaded: false, target_code_executed: false, native_code_executed: false });
  const end = new Date().toISOString();
  write('evidence/audit-result.json', { schema_version: 1, status: 'STATIC_CONTRACT_CHECKS_AND_CONTROLS_PASS',
    started_utc: start, completed_utc: end, command: 'node ' + rel(path.join(own, 'audit.mjs')) + ' audit',
    audit_source_sha256: sha(fs.readFileSync(fileURLToPath(import.meta.url))),
    runtime: { name: 'node', version: process.version, executable_sha256: sha(fs.readFileSync(process.execPath)) },
    exit_code: 0, contract_checks: checks, selected_owners: selected.size,
    selected_methods: witnesses.length, exact_java_invocation_instructions: calls.length,
    positive_controls: controls.filter(c => c.expected === 'ACCEPT').length,
    negative_controls: controls.filter(c => c.expected === 'REJECT').length,
    strict_reused: { selected: 37, matched: 35, mismatched: 0, unresolved: 2, selected_scope_matches: false },
    new_match_entries: { ordinary: [], adapted: [], main_jar: [] },
    target_execution: false, native_execution: false, browser_execution: false,
    sourceComplete: false, runtimeComplete: false, fullClientComplete: false,
    scope: 'Bounded source-backed static functional slice; no semantic/runtime equivalence claim' });
  protectedNow();
  return { status: 'PASS', checks: checks.length, controls: controls.length, methods: witnesses.length, calls: calls.length };
}

function walk(p) {
  return fs.readdirSync(p, { withFileTypes: true }).flatMap(d => d.isDirectory() ? walk(path.join(p, d.name)) : [path.join(p, d.name)]);
}

function seal() {
  need(fs.existsSync(full(doc)) && fs.existsSync(path.join(own, 'RESULT.md')), 'FINISH_DOC_AND_RESULT');
  need(!fs.existsSync(path.join(own, 'inventory.json')), 'SEAL_EXISTS');
  const result = ownJson('evidence/audit-result.json');
  need(result.status === 'STATIC_CONTRACT_CHECKS_AND_CONTROLS_PASS', 'AUDIT_NOT_PASS');
  need(result.audit_source_sha256 === sha(fs.readFileSync(fileURLToPath(import.meta.url))), 'AUDIT_SOURCE_CHANGED_AFTER_RUN');
  const backing = ownJson('evidence/source-backing.json');
  for (const r of backing.sources) need(sha(bytes(r.preserved_path)) === r.source_sha256 && sha(bytes(r.selected_source)) === r.source_sha256, 'SOURCE_COPY_DRIFT');
  need(sha(fs.readFileSync(path.join(own, 'evidence/saved-strict-report.json'))) === sha(bytes(strict)), 'STRICT_COPY_DRIFT');
  write('protected-hashes.json', { schema_version: 1, all_unchanged: true, inputs: protectedNow() });
  const files = [...walk(own), full(doc)].sort().map(p => {
    const b = fs.readFileSync(p);
    return { path: rel(p), relative_to: 'repository_root', bytes: b.length, sha256: sha(b) };
  });
  write('inventory.json', { schema_version: 1, scope: 'All durable owned artifacts plus assigned doc, except this inventory itself',
    excluded: [rel(path.join(own, 'inventory.json'))], file_count: files.length, files });
  return { sealed: true, files: files.length, inventory_sha256: sha(fs.readFileSync(path.join(own, 'inventory.json'))), protected_unchanged: true };
}

try {
  const action = process.argv[2];
  need(['capture', 'audit', 'seal'].includes(action), 'USE_CAPTURE_AUDIT_OR_SEAL');
  console.log(JSON.stringify(action === 'capture' ? capture() : action === 'audit' ? await audit() : seal()));
} catch (e) {
  console.error(JSON.stringify({ status: 'FAIL_CLOSED', error: e.message }));
  process.exitCode = 1;
}
