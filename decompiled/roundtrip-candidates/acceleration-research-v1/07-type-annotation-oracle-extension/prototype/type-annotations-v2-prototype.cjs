'use strict';

// NEW metadata-fragment prototype. No classfile reader, compiler, JVM, or v1 import.
// The caller supplies synthetic, already-decoded CP and enclosing context objects.
const POLICY = 'resolved-class-structure-v2-type-annotations-exact';
const VISIBLE = 'RuntimeVisibleTypeAnnotations';
const INVISIBLE = 'RuntimeInvisibleTypeAnnotations';
const LIMITS = Object.freeze({ attribute: 8 * 1024 * 1024, nodes: 250000,
  depth: 64, symbol: 1024 * 1024, symbols: 16 * 1024 * 1024, output: 8 * 1024 * 1024 });
const TARGETS = Object.freeze({
  0x00: 'CLASS', 0x01: 'METHOD', 0x10: 'CLASS', 0x11: 'CLASS', 0x12: 'METHOD',
  0x13: 'FIELD', 0x14: 'METHOD', 0x15: 'METHOD', 0x16: 'METHOD', 0x17: 'METHOD',
  0x40: 'CODE', 0x41: 'CODE', 0x42: 'CODE', 0x43: 'CODE', 0x44: 'CODE',
  0x45: 'CODE', 0x46: 'CODE', 0x47: 'CODE', 0x48: 'CODE', 0x49: 'CODE',
  0x4a: 'CODE', 0x4b: 'CODE'
});

class Refusal extends Error {
  constructor(code, message) { super(message); this.code = code; }
}
function requireThat(test, code, message) { if (!test) throw new Refusal(code, message); }
class Budget {
  constructor(limits = {}) { this.limits = { ...LIMITS, ...limits }; this.nodes = 0; this.symbols = 0; }
  node(depth = 0) {
    requireThat(depth <= this.limits.depth, 'RESOURCE_LIMIT', 'recursive element depth');
    requireThat(++this.nodes <= this.limits.nodes, 'RESOURCE_LIMIT', 'node budget');
  }
  text(s) {
    requireThat(typeof s === 'string', 'INVALID_CP', 'expected decoded UTF-16 text');
    this.symbols += s.length;
    requireThat(s.length <= this.limits.symbol && this.symbols <= this.limits.symbols,
      'RESOURCE_LIMIT', 'resolved text budget');
    return s;
  }
}
class Reader {
  constructor(bytes) { this.bytes = bytes; this.p = 0; }
  left() { return this.bytes.length - this.p; }
  u1() { requireThat(this.left() >= 1, 'MALFORMED', `truncated at ${this.p}`); return this.bytes[this.p++]; }
  u2() { return this.u1() * 256 + this.u1(); }
  u4() { return this.u2() * 65536 + this.u2(); }
  slice(n) {
    requireThat(Number.isSafeInteger(n) && n >= 0 && n <= this.left(), 'MALFORMED', 'attribute length');
    const part = this.bytes.subarray(this.p, this.p + n); this.p += n; return new Reader(part);
  }
  done() { requireThat(this.left() === 0, 'MALFORMED', 'trailing bytes'); }
}
function cpEntry(cp, i, tag) {
  requireThat(Number.isInteger(i) && i > 0 && i < cp.length && cp[i] && cp[i].tag === tag,
    'INVALID_CP', `CP index/tag ${i}, expected ${tag}`);
  return cp[i];
}
function utf(cp, i, budget) { return budget.text(cpEntry(cp, i, 1).text); }
function simpleName(s) {
  requireThat(s.length > 0 && !/[.;\[/<>]/u.test(s), 'MALFORMED', 'invalid element/enum name'); return s;
}
function descriptor(s, allowVoid = false, objectOnly = false) {
  let p = 0;
  function type(voidOK) {
    requireThat(p < s.length, 'MALFORMED', 'truncated descriptor');
    const t = s[p++];
    if ('BCDFIJSZ'.includes(t) || (voidOK && t === 'V')) return;
    if (t === '[') {
      let dims = 1;
      while (s[p] === '[') { dims++; p++; }
      requireThat(dims <= 255, 'MALFORMED', 'too many array dimensions');
      // An array's component cannot be void or another unchecked array prefix.
      type(false); return;
    }
    requireThat(t === 'L', 'MALFORMED', 'invalid descriptor kind');
    const end = s.indexOf(';', p), name = s.slice(p, end);
    requireThat(end > p && !/[.;\[]/u.test(name) && !name.startsWith('/') &&
      !name.endsWith('/') && !name.includes('//'), 'MALFORMED', 'invalid object descriptor');
    p = end + 1;
  }
  requireThat(!objectOnly || s.startsWith('L'), 'MALFORMED', 'annotation/enum must be object descriptor');
  type(allowVoid); requireThat(p === s.length, 'MALFORMED', 'descriptor suffix'); return s;
}
function scalar(cp, i, tag) {
  const c = cpEntry(cp, i, tag), width = tag === 5 || tag === 6 ? 16 : 8;
  requireThat(typeof c.bits === 'string' && new RegExp(`^[0-9a-f]{${width}}$`).test(c.bits),
    'INVALID_CP', 'raw constant bits required');
  return ['cp', tag, c.bits]; // Never converts float, double, or long through JS Number.
}
function annotation(r, cp, b, depth) {
  b.node(depth);
  const type = descriptor(utf(cp, r.u2(), b), false, true), n = r.u2(), pairs = [], seen = new Set();
  requireThat(n <= Math.floor(r.left() / 3), 'MALFORMED', 'element pair count');
  for (let i = 0; i < n; i++) {
    b.node(depth); const name = simpleName(utf(cp, r.u2(), b));
    requireThat(!seen.has(name), 'MALFORMED', 'duplicate annotation element'); seen.add(name);
    pairs.push([name, element(r, cp, b, depth + 1)]);
  }
  return [type, pairs]; // Pair order is deliberate, unlike TypeAnnotationAudit's TreeMap.
}
function element(r, cp, b, depth) {
  b.node(depth); const tag = String.fromCharCode(r.u1()); let value;
  if ('BCISZ'.includes(tag)) value = scalar(cp, r.u2(), 3);
  else if ('DFJ'.includes(tag)) value = scalar(cp, r.u2(), tag === 'D' ? 6 : tag === 'F' ? 4 : 5);
  else if (tag === 's') value = utf(cp, r.u2(), b);
  else if (tag === 'e') value = [descriptor(utf(cp, r.u2(), b), false, true), simpleName(utf(cp, r.u2(), b))];
  else if (tag === 'c') value = descriptor(utf(cp, r.u2(), b), true);
  else if (tag === '@') value = annotation(r, cp, b, depth + 1);
  else if (tag === '[') {
    const n = r.u2(); requireThat(n <= r.left(), 'MALFORMED', 'element array count'); value = [];
    for (let i = 0; i < n; i++) value.push(element(r, cp, b, depth + 1));
  } else throw new Refusal('MALFORMED', `unknown element_value tag ${tag.charCodeAt(0)}`);
  return [tag, value];
}
function label(c, pc, endOK = false) {
  requireThat(c && Number.isInteger(c.length) && c.length > 0 && c.length <= 65535,
    'CONTEXT_UNPROVEN', 'Code context absent/unsupported');
  requireThat(pc >= 0 && (pc < c.length || (endOK && pc === c.length)), 'MALFORMED', 'Code offset out of bounds');
  const i = c.boundaries[pc];
  requireThat(Number.isInteger(i) && i >= 0, 'MALFORMED', 'offset inside instruction'); return i;
}
function target(r, c, b) {
  b.node(); const t = r.u1(), kind = TARGETS[t];
  requireThat(kind, 'MALFORMED', `reserved target_type ${t}`);
  requireThat(c.kind === kind, 'MALFORMED', 'target in wrong containing attribute');
  const info = [];
  if (t === 0x00 || t === 0x01 || t === 0x11 || t === 0x12) {
    const i = r.u1();
    requireThat(Array.isArray(c.bounds) && i < c.bounds.length, 'CONTEXT_UNPROVEN', 'type parameter outside Signature');
    info.push(i);
    if (t === 0x11 || t === 0x12) {
      const j = r.u1();
      requireThat(c.bounds[i].includes(j), 'CONTEXT_UNPROVEN', 'bound absent in Signature'); info.push(j);
    }
  } else if (t === 0x10) {
    const i = r.u2();
    requireThat(i === 65535 ? c.hasSuper && !c.isInterface : i < c.interfaceCount,
      'CONTEXT_UNPROVEN', 'supertype outside enclosing declaration'); info.push(i);
  } else if (t === 0x14) {
    requireThat(c.name !== '<clinit>', 'MALFORMED', 'class initializer has no result target');
  } else if (t === 0x15) {
    requireThat(!c.static, 'MALFORMED', 'static method has no receiver');
  } else if (t === 0x16) {
    const i = r.u1();
    // Coarse recovery-profile upper cap; NOT descriptor-to-source ordinal mapping.
    requireThat(Number.isInteger(c.parameterCount) && i < c.parameterCount,
      'CONTEXT_UNPROVEN', 'formal index beyond descriptor-count safety cap'); info.push(i);
  } else if (t === 0x17) {
    const i = r.u2(); requireThat(i < c.exceptionCount, 'CONTEXT_UNPROVEN', 'throws index'); info.push(i);
  } else if (t === 0x40 || t === 0x41) {
    const n = r.u2(); requireThat(n <= Math.floor(r.left() / 6), 'MALFORMED', 'local table count');
    for (let i = 0; i < n; i++) {
      b.node(); const start = r.u2(), length = r.u2(), slot = r.u2(), end = start + length;
      requireThat(end <= c.code.length && slot < c.code.maxLocals, 'MALFORMED', 'local range/slot');
      info.push([label(c.code, start), label(c.code, end, true), slot]);
    }
  } else if (t === 0x42) {
    const i = r.u2(); requireThat(i < c.code.handlers.length, 'MALFORMED', 'catch table index');
    info.push(i, c.code.handlers[i]);
  } else if (t >= 0x43) {
    const pc = r.u2(), at = label(c.code, pc), op = c.code.opcodes[pc];
    if (t === 0x43) requireThat(op === 193, 'MALFORMED', 'instanceof opcode');
    if (t === 0x44) requireThat([187, 188, 189, 197].includes(op), 'MALFORMED', 'allocation opcode');
    // Expression targets need not name the final invoke/checkcast/indy opcode.
    info.push(at); if (t >= 0x47) info.push(r.u1());
  }
  return [t, info];
}
function typeAnnotation(r, cp, b, c) {
  const where = target(r, c, b), n = r.u1(), path = [];
  requireThat(n <= Math.floor(r.left() / 2), 'MALFORMED', 'type path count');
  for (let i = 0; i < n; i++) {
    b.node(); const k = r.u1(), a = r.u1();
    requireThat(k <= 3 && (k === 3 || a === 0), 'MALFORMED', 'type path kind/argument'); path.push([k, a]);
  }
  return [where, path, annotation(r, cp, b, 0)];
}
function canonical(value, cap = LIMITS.output) {
  const parts = []; let length = 0;
  function append(s) {
    length += Buffer.byteLength(s, 'utf8');
    requireThat(length <= cap, 'RESOURCE_LIMIT', 'serialized output byte budget'); parts.push(s);
  }
  function visit(v, depth) {
    requireThat(depth <= 256, 'RESOURCE_LIMIT', 'canonical writer depth');
    if (Array.isArray(v)) {
      append('['); for (let i = 0; i < v.length; i++) { if (i) append(','); visit(v[i], depth + 1); } append(']');
    } else if (v !== null && typeof v === 'object') {
      append('{'); const keys = Object.keys(v).sort();
      for (let i = 0; i < keys.length; i++) {
        if (i) append(','); append(JSON.stringify(keys[i])); append(':'); visit(v[keys[i]], depth + 1);
      }
      append('}');
    } else {
      const s = JSON.stringify(v); requireThat(s !== undefined, 'CONTEXT_UNPROVEN', 'noncanonical context value'); append(s);
    }
  }
  visit(value, 0); return parts.join('');
}

// Input is an attributes_count plus complete attribute_info fragments containing
// ONLY the two type attributes. This is deliberately not a general class parser.
function parseAttributeTable(bytes, cp, context, options = {}) {
  const b = new Budget(options.limits), r = new Reader(bytes), count = r.u2(), facts = {};
  requireThat(context.kind !== 'RECORD_COMPONENT', 'UNSUPPORTED', 'Record support requires separate version');
  for (let i = 0; i < count; i++) {
    b.node(); const name = utf(cp, r.u2(), b), length = r.u4();
    requireThat(name === VISIBLE || name === INVISIBLE, 'UNSUPPORTED', `unknown fragment attribute ${name}`);
    requireThat(!Object.hasOwn(facts, name), 'MALFORMED', 'duplicate type attribute');
    requireThat(context.major >= 52 && context.major <= 69 && context.minor === 0,
      'UNSUPPORTED', 'unsupported type-attribute version/preview');
    requireThat(length <= b.limits.attribute, 'RESOURCE_LIMIT', 'attribute byte budget');
    const a = r.slice(length), n = a.u2(), annotations = [];
    requireThat(n <= Math.floor(a.left() / 6), 'MALFORMED', 'annotation count');
    for (let j = 0; j < n; j++) annotations.push(typeAnnotation(a, cp, b, context));
    a.done(); facts[name] = annotations;
  }
  r.done();
  const result = { facts };
  if (context.kind === 'CODE' && count > 0) {
    requireThat(Array.isArray(context.code.instructions) && Array.isArray(context.code.handlers),
      'CONTEXT_UNPROVEN', 'complete frozen-policy Code facts required');
    result.code_context = { instructions: context.code.instructions, handlers: context.code.handlers,
      maxStack: context.code.maxStack, maxLocals: context.code.maxLocals };
  }
  return { value: result, canonical: canonical(result, b.limits.output), nodes: b.nodes };
}
function compare(a, cpA, contextA, z, cpZ, contextZ, options = {}) {
  const out = { policy: POLICY, schema: 'type-annotation-fragment-prototype-v2',
    status: 'UNRESOLVED', annotation_equal: false, strict_match_proven: false,
    runtime_proven: false, whole_client_proven: false, client_classes_added: 0, errors: [] };
  let left, right;
  for (const [side, bytes, cp, context] of [['left', a, cpA, contextA], ['right', z, cpZ, contextZ]]) {
    try {
      const parsed = parseAttributeTable(bytes, cp, context, options);
      if (side === 'left') left = parsed; else right = parsed;
    } catch (error) {
      if (!(error instanceof Refusal)) throw error;
      out.errors.push({ side, code: error.code, reason: error.message });
    }
  }
  if (left && right) {
    out.annotation_equal = left.canonical === right.canonical;
    out.status = out.annotation_equal ? 'SUPPLEMENTAL_FRAGMENT_EQUAL' : 'ANNOTATION_DIFFERENT';
  }
  return out;
}
module.exports = { POLICY, VISIBLE, INVISIBLE, LIMITS, TARGETS, Refusal,
  parseAttributeTable, compare, canonical };
