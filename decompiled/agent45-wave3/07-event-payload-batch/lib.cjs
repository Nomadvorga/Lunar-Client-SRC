'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const ROOT = path.resolve(__dirname, '../../..');
const TASK = path.relative(ROOT, __dirname).replace(/\\/g, '/');
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const abs = p => path.resolve(ROOT, p);
const rel = p => path.relative(ROOT, p).replace(/\\/g, '/');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function assert(ok, message) { if (!ok) throw Error(message); }
function owned(p) {
  const q = path.relative(__dirname, abs(p));
  assert(q !== '..' && !q.startsWith('..' + path.sep) && !path.isAbsolute(q), 'write outside task: ' + p);
  return abs(p);
}
function write(p, data) { const q = owned(p); fs.mkdirSync(path.dirname(q), {recursive: true}); fs.writeFileSync(q, data); }
function json(p, value) { write(p, JSON.stringify(value, null, 2) + '\n'); }
function load(p) { return JSON.parse(fs.readFileSync(abs(p), 'utf8')); }
function pin(p) { const b = fs.readFileSync(abs(p)); return {path: rel(abs(p)), bytes: b.length, sha256: sha(b)}; }
function files(p) {
  if (!fs.existsSync(abs(p))) return [];
  return fs.readdirSync(abs(p), {withFileTypes: true}).flatMap(e => {
    assert(!e.isSymbolicLink(), 'symbolic link in owned input: ' + p);
    return e.isDirectory() ? files(p + '/' + e.name) : [p + '/' + e.name];
  }).sort();
}
const crcTable = Uint32Array.from({length: 256}, (_, n) => {
  for (let k = 0; k < 8; k++) n = n & 1 ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
  return n >>> 0;
});
function crc32(b) { let c = 0xffffffff; for (const x of b) c = crcTable[(c ^ x) & 255] ^ (c >>> 8); return (c ^ 0xffffffff) >>> 0; }
function safeEntry(s) { return s && !/[:\\]/.test(s) && !s.startsWith('/') && s.split('/').every(x => x && x !== '.' && x !== '..'); }
function zipRead(p) {
  const b = fs.readFileSync(abs(p)); let end = b.length - 22;
  while (end >= Math.max(0, b.length - 65557) && b.readUInt32LE(end) !== 0x06054b50) end--;
  assert(end >= 0, 'ZIP end missing: ' + p);
  assert(b.readUInt16LE(end + 4) === 0 && b.readUInt16LE(end + 6) === 0, 'split ZIP');
  const count = b.readUInt16LE(end + 10); assert(count < 65535, 'ZIP64 not supported by static extractor');
  let at = b.readUInt32LE(end + 16); const entries = new Map();
  for (let i = 0; i < count; i++) {
    assert(b.readUInt32LE(at) === 0x02014b50, 'bad ZIP directory');
    const method = b.readUInt16LE(at + 10), crc = b.readUInt32LE(at + 16);
    const compressed = b.readUInt32LE(at + 20), size = b.readUInt32LE(at + 24);
    const nl = b.readUInt16LE(at + 28), xl = b.readUInt16LE(at + 30), cl = b.readUInt16LE(at + 32);
    const name = b.toString('utf8', at + 46, at + 46 + nl), offset = b.readUInt32LE(at + 42);
    assert(!entries.has(name), 'duplicate ZIP entry: ' + name);
    entries.set(name, {name, method, crc, compressed, size, offset}); at += 46 + nl + xl + cl;
  }
  function read(name) {
    const e = entries.get(name); assert(e, 'missing ZIP entry: ' + name);
    assert(safeEntry(name), 'unsafe ZIP entry: ' + name);
    assert(b.readUInt32LE(e.offset) === 0x04034b50, 'bad local ZIP header');
    const start = e.offset + 30 + b.readUInt16LE(e.offset + 26) + b.readUInt16LE(e.offset + 28);
    const data = b.subarray(start, start + e.compressed);
    const out = e.method === 0 ? Buffer.from(data) : e.method === 8 ? zlib.inflateRawSync(data) : null;
    assert(out && out.length === e.size && crc32(out) === e.crc, 'ZIP content/CRC failure: ' + name);
    return out;
  }
  return {entries, read, sha256: sha(b)};
}
function zipWrite(p, rows) {
  const locals = [], central = []; let offset = 0;
  assert(rows.length < 65535, 'ZIP64 output not supported');
  for (const {entry, bytes} of rows.slice().sort((a, b) => a.entry.localeCompare(b.entry, 'en'))) {
    assert(safeEntry(entry), 'unsafe output entry');
    const n = Buffer.from(entry), compressed = zlib.deflateRawSync(bytes), crc = crc32(bytes);
    const h = Buffer.alloc(30); h.writeUInt32LE(0x04034b50); h.writeUInt16LE(20, 4); h.writeUInt16LE(0x800, 6);
    h.writeUInt16LE(8, 8); h.writeUInt16LE(33, 12); h.writeUInt32LE(crc, 14);
    h.writeUInt32LE(compressed.length, 18); h.writeUInt32LE(bytes.length, 22); h.writeUInt16LE(n.length, 26);
    locals.push(h, n, compressed);
    const c = Buffer.alloc(46); c.writeUInt32LE(0x02014b50); c.writeUInt16LE(20, 4); c.writeUInt16LE(20, 6);
    c.writeUInt16LE(0x800, 8); c.writeUInt16LE(8, 10); c.writeUInt16LE(33, 14); c.writeUInt32LE(crc, 16);
    c.writeUInt32LE(compressed.length, 20); c.writeUInt32LE(bytes.length, 24); c.writeUInt16LE(n.length, 28); c.writeUInt32LE(offset, 42);
    central.push(c, n); offset += h.length + n.length + compressed.length;
  }
  const directory = Buffer.concat(central), end = Buffer.alloc(22); end.writeUInt32LE(0x06054b50);
  end.writeUInt16LE(rows.length, 8); end.writeUInt16LE(rows.length, 10); end.writeUInt32LE(directory.length, 12); end.writeUInt32LE(offset, 16);
  write(p, Buffer.concat([...locals, directory, end]));
  const reopened = zipRead(p); assert(reopened.entries.size === rows.length, 'ZIP count');
  for (const r of rows) assert(reopened.read(r.entry).equals(r.bytes), 'ZIP roundtrip: ' + r.entry);
  return pin(p);
}
// Metadata only: attributes are recorded or skipped by length; no target loading.
// The unchanged strict verifiers, not this small reader, decide structural equality.
function classInfo(b) {
  let at = 0; const u1 = () => b.readUInt8(at++), u2 = () => { const x = b.readUInt16BE(at); at += 2; return x; };
  const u4 = () => { const x = b.readUInt32BE(at); at += 4; return x; };
  assert(u4() === 0xcafebabe, 'bad class header'); const minor = u2(), major = u2(), count = u2(), pool = [];
  for (let i = 1; i < count; i++) {
    const tag = u1();
    if (tag === 1) { const n = u2(); pool[i] = {tag, text: b.toString('utf8', at, at + n)}; at += n; }
    else if ([7, 8, 16, 19, 20].includes(tag)) pool[i] = {tag, index: u2()};
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) { pool[i] = {tag}; at += 4; }
    else if (tag === 5 || tag === 6) { pool[i] = {tag}; at += 8; i++; }
    else if (tag === 15) { pool[i] = {tag}; at += 3; }
    else throw Error('unknown pool tag ' + tag);
  }
  const utf = i => i ? pool[i].text : null, cls = i => i ? utf(pool[i].index) : null;
  function attrs() {
    const a = []; for (let n = u2(); n; n--) { const name = utf(u2()), size = u4(), start = at; at += size; a.push({name, size, bytes: b.subarray(start, at)}); }
    return a;
  }
  const access = u2(), name = cls(u2()), superclass = cls(u2()), interfaces = [];
  for (let n = u2(); n; n--) interfaces.push(cls(u2()));
  function members() {
    const rows = []; for (let n = u2(); n; n--) {
      const access = u2(), name = utf(u2()), descriptor = utf(u2()), a = attrs();
      rows.push({name, descriptor, access, attributes: a.map(x => ({name: x.name, bytes: x.size, sha256: sha(x.bytes)})),
        signature: a.find(x => x.name === 'Signature') ? utf(a.find(x => x.name === 'Signature').bytes.readUInt16BE(0)) : null});
    } return rows;
  }
  const fields = members(), methods = members(), attributes = attrs(), innerClasses = [];
  for (const a of attributes.filter(x => x.name === 'InnerClasses')) {
    for (let n = a.bytes.readUInt16BE(0), off = 2; n; n--, off += 8) innerClasses.push({inner: cls(a.bytes.readUInt16BE(off)), outer: cls(a.bytes.readUInt16BE(off + 2)), innerName: utf(a.bytes.readUInt16BE(off + 4)), access: a.bytes.readUInt16BE(off + 6)});
  }
  const get = n => attributes.find(a => a.name === n)?.bytes;
  const nest = get('NestMembers'), nestMembers = [];
  if (nest) for (let n = nest.readUInt16BE(0), off = 2; n; n--, off += 2) nestMembers.push(cls(nest.readUInt16BE(off)));
  const refs = new Set(pool.filter(x => x?.tag === 7).map(x => utf(x.index)));
  for (const s of pool.filter(x => x?.tag === 1).map(x => x.text)) for (const m of s.matchAll(/L([^;<>]+)(?=[;<])/g)) refs.add(m[1]);
  assert(at === b.length, 'trailing class bytes: ' + name);
  return {name, minor, major, access, superclass, interfaces, fields, methods, attributes: attributes.map(a => ({name: a.name, bytes: a.size, sha256: sha(a.bytes)})),
    sourceFile: get('SourceFile') ? utf(get('SourceFile').readUInt16BE(0)) : null,
    innerClasses, nestHost: get('NestHost') ? cls(get('NestHost').readUInt16BE(0)) : null, nestMembers,
    enclosingClass: get('EnclosingMethod') ? cls(get('EnclosingMethod').readUInt16BE(0)) : null, references: [...refs].sort()};
}
function run(name, executable, args, role, outputs = []) {
  const stem = TASK + '/commands/' + name;
  assert(!fs.existsSync(abs(stem + '.json')), 'receipt already exists: ' + name);
  const command = {schema: 'actual-command-receipt-v1', name, role, executable, executable_sha256: pin(executable).sha256,
    arguments: args, working_directory: ROOT, shell: false, started_utc: new Date().toISOString(), controller: pin(rel(__filename))};
  const env = {...process.env};
  for (const n of ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH']) delete env[n];
  command.sanitized_environment_names = ['JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH'];
  const r = cp.spawnSync(executable, args, {cwd: ROOT, shell: false, encoding: null, maxBuffer: 64 * 1024 * 1024, timeout: 90000, env});
  write(stem + '.stdout.log', r.stdout || Buffer.alloc(0)); write(stem + '.stderr.log', r.stderr || Buffer.alloc(0));
  Object.assign(command, {finished_utc: new Date().toISOString(), exit_code: r.status, signal: r.signal,
    spawn_error: r.error ? {code: r.error.code, message: r.error.message} : null,
    stdout: pin(stem + '.stdout.log'), stderr: pin(stem + '.stderr.log'), outputs: outputs.filter(p => fs.existsSync(abs(p))).map(pin)});
  json(stem + '.json', command);
  console.log(name + ': exit=' + r.status + (r.stdout?.length ? ' ' + r.stdout.toString('utf8').trim().slice(0, 250) : ''));
  return command;
}
module.exports = {fs, path, ROOT, TASK, JDK, abs, rel, sha, assert, owned, write, json, load, pin, files, zipRead, zipWrite, classInfo, run};
