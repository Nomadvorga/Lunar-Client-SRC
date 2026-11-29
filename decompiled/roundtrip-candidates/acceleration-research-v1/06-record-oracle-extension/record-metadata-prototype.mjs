// Independent research prototype. Input is ONE synthetic attribute and a typed
// CP-slot fixture, NOT a class file. Never defines, loads, compiles or runs Java.
// No dependency on, invocation of, or modification to either historical tool.
export const POLICY = 'record-attribute-metadata-prototype-v1';
export const LIMITS = Object.freeze({ bytes: 1024 * 1024, pool_bytes: 1024 * 1024, depth: 64, nodes: 131072 });
class Refusal extends Error {
  constructor(code, detail = {}) { super(code); this.code = code; this.detail = detail; }
}
function need(ok, code, detail) { if (!ok) throw new Refusal(code, detail); }
function hexBytes(hex) {
  need(typeof hex === 'string' && hex.length % 2 === 0 && /^[0-9a-f]*$/i.test(hex), 'invalid_hex');
  need(hex.length <= LIMITS.bytes * 2, 'byte_bound');
  return Buffer.from(hex, 'hex');
}
class Reader {
  constructor(bytes) { this.bytes = bytes; this.p = 0; }
  take(n) {
    need(Number.isInteger(n) && n >= 0 && n <= this.bytes.length - this.p, 'truncated');
    const result = this.bytes.subarray(this.p, this.p + n); this.p += n; return result;
  }
  u1() { return this.take(1)[0]; }
  u2() { return this.take(2).readUInt16BE(); }
  u4() { return this.take(4).readUInt32BE(); }
  slice(n) { need(n <= LIMITS.bytes, 'byte_bound'); return new Reader(this.take(n)); }
  done() { need(this.p === this.bytes.length, 'trailing_bytes'); }
}
class Budget {
  nodes = 0;
  tick(depth = 0) {
    need(depth <= LIMITS.depth, 'depth_bound');
    need(++this.nodes <= LIMITS.nodes, 'node_bound');
  }
}
export function decodeModifiedUtf8(hex) {
  const b = hexBytes(hex), chars = [];
  need(b.length <= 65535, 'utf8_length_bound');
  for (let i = 0; i < b.length;) {
    const a = b[i++];
    if (a >= 1 && a <= 0x7f) { chars.push(a); continue; }
    if (a >= 0xc0 && a <= 0xdf) {
      need(i < b.length && (b[i] & 0xc0) === 0x80, 'invalid_modified_utf8');
      const c = ((a & 31) << 6) | (b[i++] & 63);
      need(c >= 128 || (a === 0xc0 && c === 0), 'invalid_modified_utf8');
      chars.push(c); continue;
    }
    if (a >= 0xe0 && a <= 0xef) {
      need(i + 1 < b.length && (b[i] & 0xc0) === 0x80 && (b[i + 1] & 0xc0) === 0x80, 'invalid_modified_utf8');
      const c = ((a & 15) << 12) | ((b[i++] & 63) << 6) | (b[i++] & 63);
      need(c >= 0x800, 'invalid_modified_utf8'); chars.push(c); continue;
    }
    throw new Refusal('invalid_modified_utf8');
  }
  // Do not normalize Unicode or turn isolated UTF-16 surrogates into U+FFFD.
  let result = '';
  for (let i = 0; i < chars.length; i += 4096) result += String.fromCharCode(...chars.slice(i, i + 4096));
  return result;
}
class Pool {
  constructor(slots, budget) {
    need(Array.isArray(slots) && slots.length >= 1 && slots.length <= 65535 && slots[0] === null, 'invalid_pool_fixture');
    this.slots = slots; this.texts = new Map(); let poolBytes = 2;
    for (let i = 1; i < slots.length; i++) {
      budget.tick(); const e = slots[i]; need(e && Number.isInteger(e.tag), 'invalid_cp_slot');
      if (e.tag === 1) { this.texts.set(i, decodeModifiedUtf8(e.mutf8_hex)); poolBytes += 3 + e.mutf8_hex.length / 2; }
      else if ([3, 4, 5, 6].includes(e.tag)) {
        need(typeof e.bits === 'string' && new RegExp(`^[0-9a-f]{${e.tag >= 5 ? 16 : 8}}$`, 'i').test(e.bits), 'invalid_numeric_bits');
        poolBytes += e.tag >= 5 ? 9 : 5;
        if (e.tag >= 5) { need(i + 1 < slots.length && slots[i + 1] === null, 'invalid_wide_cp_slot'); i++; }
      } else if (![7, 8].includes(e.tag)) {
        throw new Refusal('prototype_cp_tag_out_of_scope', { tag: e.tag });
      } else poolBytes += 3;
      need(poolBytes <= LIMITS.pool_bytes, 'pool_byte_bound');
    }
    for (const e of slots) if (e && [7, 8].includes(e.tag)) this.utf(e.index);
  }
  at(index, tag) {
    need(Number.isInteger(index) && index > 0 && index < this.slots.length && this.slots[index], 'invalid_cp_index');
    const e = this.slots[index]; need(e.tag === tag, 'cp_tag_mismatch', { expected: tag, actual: e.tag }); return e;
  }
  utf(index) { this.at(index, 1); return this.texts.get(index); }
  bits(index, tag) { return { cp_tag: tag, bits: this.at(index, tag).bits.toLowerCase() }; }
}
function unqualified(s, method = false) {
  need(s.length > 0 && !/[.;\[/]/.test(s) && (!method || !/[<>]/.test(s)), 'invalid_unqualified_name');
}
function descriptor(s, allowVoid = false, objectOnly = false) {
  let p = 0, dims = 0;
  while (s[p] === '[') { dims++; p++; }
  need(dims <= 255, 'array_dimensions');
  const c = s[p++];
  if ('BCDFIJSZ'.includes(c ?? '\u0000')) {
    need(!objectOnly && p === s.length, 'invalid_descriptor'); return;
  }
  if (c === 'V') { need(allowVoid && !dims && !objectOnly && p === s.length, 'invalid_descriptor'); return; }
  need(c === 'L' && s.endsWith(';') && p < s.length - 1, 'invalid_descriptor');
  const parts = s.slice(p, -1).split('/');
  for (const part of parts) unqualified(part);
  need(!objectOnly || dims === 0, 'invalid_descriptor');
}
function fieldSignature(s, budget) {
  let p = 0;
  const peek = () => { need(p < s.length, 'invalid_field_signature'); return s[p]; };
  const char = c => { need(peek() === c, 'invalid_field_signature'); p++; };
  const id = () => {
    const start = p;
    while (p < s.length && !'.;[/<>:'.includes(s[p])) p++;
    need(p > start, 'invalid_field_signature');
  };
  function args(depth) {
    if (peek() !== '<') return;
    p++; let count = 0;
    while (peek() !== '>') {
      count++; budget.tick(depth);
      if (peek() === '*') p++;
      else { if ('+-'.includes(peek())) p++; ref(depth + 1); }
    }
    need(count > 0, 'invalid_field_signature'); p++;
  }
  function ref(depth) {
    budget.tick(depth); const c = peek(); p++;
    if (c === 'T') { id(); char(';'); }
    else if (c === '[') { if ('BCDFIJSZ'.includes(peek())) p++; else ref(depth + 1); }
    else if (c === 'L') {
      id(); while (peek() === '/') { p++; id(); }
      args(depth + 1);
      while (peek() === '.') { p++; id(); args(depth + 1); }
      char(';');
    } else throw new Refusal('invalid_field_signature');
  }
  ref(0); need(p === s.length, 'invalid_field_signature');
}
function annotation(r, cp, budget, depth) {
  budget.tick(depth); const type = cp.utf(r.u2()); descriptor(type, false, true);
  const elements = [], names = new Set();
  for (let n = r.u2(); n > 0; n--) {
    budget.tick(depth); const name = cp.utf(r.u2()); unqualified(name, true);
    need(!names.has(name), 'duplicate_annotation_element'); names.add(name);
    elements.push({ name, value: element(r, cp, budget, depth + 1) });
  }
  return { type, elements };
}
function element(r, cp, budget, depth) {
  budget.tick(depth); const tag = String.fromCharCode(r.u1());
  const numeric = { B: 3, C: 3, I: 3, S: 3, Z: 3, D: 6, F: 4, J: 5 };
  if (Object.hasOwn(numeric, tag)) return { tag, value: cp.bits(r.u2(), numeric[tag]) };
  if (tag === 's') return { tag, value: cp.utf(r.u2()) };
  if (tag === 'e') {
    const type = cp.utf(r.u2()), name = cp.utf(r.u2()); descriptor(type, false, true); unqualified(name);
    return { tag, value: { type, name } };
  }
  if (tag === 'c') { const value = cp.utf(r.u2()); descriptor(value, true); return { tag, value }; }
  if (tag === '@') return { tag, value: annotation(r, cp, budget, depth + 1) };
  if (tag === '[') {
    const values = []; for (let n = r.u2(); n > 0; n--) values.push(element(r, cp, budget, depth + 1));
    return { tag, value: values };
  }
  throw new Refusal('unsupported_annotation_value_tag', { tag });
}
function annotations(r, cp, budget, typeAnnotations) {
  const result = [];
  for (let n = r.u2(); n > 0; n--) {
    budget.tick();
    if (!typeAnnotations) { result.push(annotation(r, cp, budget, 0)); continue; }
    const target_type = r.u1(); need(target_type === 0x13, 'unsupported_component_type_target', { target_type });
    const path = [];
    for (let count = r.u1(); count > 0; count--) {
      budget.tick(); const kind = r.u1(), argument_index = r.u1();
      need(kind <= 3 && (kind === 3 || argument_index === 0), 'invalid_type_path');
      path.push({ kind, argument_index });
    }
    result.push({ target_type, target_info: [], path, annotation: annotation(r, cp, budget, 0) });
  }
  return result;
}
const COMPONENT_ATTRIBUTES = new Set(['Signature', 'RuntimeVisibleAnnotations', 'RuntimeInvisibleAnnotations', 'RuntimeVisibleTypeAnnotations', 'RuntimeInvisibleTypeAnnotations']);
export function parseRecordFragment(input) {
  try {
    need(Number.isInteger(input.major) && input.major >= 45 && input.major <= 69, 'unsupported_major_version');
    need(Number.isInteger(input.minor) && (input.minor === 0 || input.major === 45 && input.minor >= 0 && input.minor <= 3), 'unsupported_minor_preview');
    const budget = new Budget(), cp = new Pool(input.pool, budget);
    let components = null;
    if (input.record_attribute_hex !== null) {
      need(input.context === 'class', 'misplaced_record');
      need(input.major >= 60, 'unsupported_record_version');
      const source = new Reader(hexBytes(input.record_attribute_hex));
      need(cp.utf(source.u2()) === 'Record', 'not_record_attribute');
      const r = source.slice(source.u4()); source.done(); components = [];
      const names = new Set();
      for (let n = r.u2(); n > 0; n--) {
        budget.tick(); const name = cp.utf(r.u2()), desc = cp.utf(r.u2()); unqualified(name); descriptor(desc);
        // Conservative supported-shape gate, not an assertion that JVMS 4.7.30
        // itself states a duplicate-name format constraint.
        need(!names.has(name), 'unsupported_duplicate_component_name'); names.add(name);
        const attributes = [], seen = new Set();
        for (let count = r.u2(); count > 0; count--) {
          budget.tick(); const attr = cp.utf(r.u2()), v = r.slice(r.u4());
          need(!seen.has(attr), 'duplicate_component_attribute', { attr }); seen.add(attr);
          need(COMPONENT_ATTRIBUTES.has(attr), 'unsupported_component_attribute', { attr, payload_hex: v.bytes.toString('hex') });
          let value;
          if (attr === 'Signature') { value = cp.utf(v.u2()); fieldSignature(value, budget); }
          else value = annotations(v, cp, budget, attr.includes('TypeAnnotations'));
          v.done(); attributes.push({ name: attr, value });
        }
        attributes.sort((a, b) => a.name < b.name ? -1 : a.name > b.name ? 1 : 0);
        components.push({ name, descriptor: desc, attributes });
      }
      r.done();
    }
    return { policy: POLICY, status: 'PROTOTYPE_METADATA_PARSED', strict_match_proven: false,
      facts: { version: [input.major, input.minor], record_attribute_present: components !== null, record_components: components } };
  } catch (error) {
    if (!(error instanceof Refusal)) throw error;
    return { policy: POLICY, status: 'PROTOTYPE_METADATA_UNRESOLVED', strict_match_proven: false,
      reason: error.code, detail: error.detail };
  }
}
export function compareRecordFragments(a, b) {
  const original = parseRecordFragment(a), candidate = parseRecordFragment(b);
  const parsed = original.status === 'PROTOTYPE_METADATA_PARSED' && candidate.status === original.status;
  return { policy: POLICY, status: !parsed ? 'PROTOTYPE_METADATA_UNRESOLVED' :
    JSON.stringify(original.facts) === JSON.stringify(candidate.facts) ? 'PROTOTYPE_METADATA_EQUAL' : 'PROTOTYPE_METADATA_DIFFERENT',
  strict_match_proven: false, original, candidate };
}
