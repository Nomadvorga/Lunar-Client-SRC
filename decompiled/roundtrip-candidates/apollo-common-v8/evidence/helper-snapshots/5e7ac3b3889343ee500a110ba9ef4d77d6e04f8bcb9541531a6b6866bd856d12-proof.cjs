// Owned cycle-eight evidence utility. No target classes are loaded or executed.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const root = path.resolve(__dirname, '../../../..');
const scope = 'decompiled/roundtrip-candidates/apollo-common-v8';
const out = path.join(root, scope);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const rel = p => path.relative(root, path.resolve(root, p)).replaceAll('\\', '/');
const now = () => new Date().toISOString();
function write(p, value) {
  const full = path.resolve(root, p);
  if (!(full.startsWith(out + path.sep) || full === path.join(root, 'fabric-mod/docs/deobfuscation/roundtrip/apollo-common-v8.md'))) throw Error('write outside ownership: ' + p);
  fs.mkdirSync(path.dirname(full), { recursive: true });
  fs.writeFileSync(full, typeof value === 'string' || Buffer.isBuffer(value) ? value : JSON.stringify(value, null, 2) + '\n');
}
function pin(p, role = 'protected-input', timing = 'before-substantive-read') {
  const full = path.resolve(root, p);
  const key = sha(full.toLowerCase());
  const receipt = path.join(out, 'evidence/pins', key + '.json');
  const start = now();
  const bytes = fs.readFileSync(full);
  const row = { path: rel(full), resolved_path: full, sha256: sha(bytes), size: bytes.length, observation_started_utc: start, observation_finished_utc: now(), role, timing };
  if (fs.existsSync(receipt)) {
    const old = JSON.parse(fs.readFileSync(receipt));
    if (old.sha256 !== row.sha256) throw Error('protected input drift: ' + p);
  } else write(rel(receipt), row);
  return row;
}
function read(p, role, timing) { pin(p, role, timing); return fs.readFileSync(path.resolve(root, p)); }
function json(p, role, timing) { return JSON.parse(read(p, role, timing).toString('utf8').replace(/^\uFEFF/, '')); }
function walk(p) {
  const full = path.resolve(root, p);
  return fs.readdirSync(full, { withFileTypes: true }).flatMap(e => e.isDirectory() ? walk(path.join(full, e.name)) : [rel(path.join(full, e.name))]).sort();
}
function run(label, exe, args, role) {
  pin(exe, 'installed-executable-current-only', 'before-new-invocation-current-environment-only');
  const started_utc = now();
  const r = cp.spawnSync(exe, args, { cwd: root, encoding: 'buffer', maxBuffer: 256 * 1024 * 1024, windowsHide: true });
  const base = scope + '/evidence/commands/' + label;
  write(base + '.stdout.log', r.stdout || Buffer.alloc(0));
  write(base + '.stderr.log', r.stderr || Buffer.alloc(0));
  const row = { label, role, executable: exe, argv: args, cwd: root, started_utc, finished_utc: now(), exit: r.status, signal: r.signal, error: r.error ? String(r.error.stack || r.error) : null, stdout: base + '.stdout.log', stderr: base + '.stderr.log', stdout_sha256: sha(r.stdout || Buffer.alloc(0)), stderr_sha256: sha(r.stderr || Buffer.alloc(0)) };
  write(base + '.json', row);
  if (r.error) throw r.error;
  return row;
}
function zipRead(p) {
  const b = read(p, 'protected-archive');
  let end = -1;
  for (let i = b.length - 22; i >= Math.max(0, b.length - 65557); --i) if (b.readUInt32LE(i) === 0x06054b50 && i + 22 + b.readUInt16LE(i + 20) === b.length) { end = i; break; }
  if (end < 0) throw Error('ZIP EOCD missing: ' + p);
  if (b.readUInt16LE(end + 4) || b.readUInt16LE(end + 6)) throw Error('multidisk ZIP unsupported');
  const count = b.readUInt16LE(end + 10), offset = b.readUInt32LE(end + 16);
  if (count === 65535 || offset === 0xffffffff) throw Error('ZIP64 unsupported');
  const entries = new Map();
  let cursor = offset;
  for (let i = 0; i < count; ++i) {
    if (b.readUInt32LE(cursor) !== 0x02014b50) throw Error('invalid central directory');
    const flags = b.readUInt16LE(cursor + 8), method = b.readUInt16LE(cursor + 10), crc = b.readUInt32LE(cursor + 16), compressed = b.readUInt32LE(cursor + 20), size = b.readUInt32LE(cursor + 24), nl = b.readUInt16LE(cursor + 28), el = b.readUInt16LE(cursor + 30), cl = b.readUInt16LE(cursor + 32), local = b.readUInt32LE(cursor + 42);
    const name = b.toString('utf8', cursor + 46, cursor + 46 + nl);
    if (entries.has(name) || name.includes('\\') || name.split('/').includes('..') || name.startsWith('/')) throw Error('duplicate or unsafe ZIP entry ' + name);
    if (flags & 1 || ![0, 8].includes(method)) throw Error('unsupported ZIP compression/encryption');
    if (b.readUInt32LE(local) !== 0x04034b50) throw Error('invalid local ZIP header');
    const start = local + 30 + b.readUInt16LE(local + 26) + b.readUInt16LE(local + 28);
    const data = b.subarray(start, start + compressed);
    const info = { name, size, crc, method, sha256: null, bytes() { const raw = method === 0 ? Buffer.from(data) : zlib.inflateRawSync(data); if (raw.length !== size || crc32(raw) !== crc) throw Error('ZIP size/CRC mismatch ' + name); return raw; } };
    entries.set(name, info);
    cursor += 46 + nl + el + cl;
  }
  return { entries, sha256: sha(b), path: rel(p), size: b.length };
}
function crc32(b) { let c = 0xffffffff; for (const v of b) { c ^= v; for (let i = 0; i < 8; ++i) c = (c >>> 1) ^ (0xedb88320 & -(c & 1)); } return (c ^ 0xffffffff) >>> 0; }
function zipWrite(p, entries) {
  const local = [], central = []; let offset = 0;
  for (const [name, data] of entries) {
    const nb = Buffer.from(name), raw = Buffer.from(data), deflated = zlib.deflateRawSync(raw), crc = crc32(raw);
    const lh = Buffer.alloc(30); lh.writeUInt32LE(0x04034b50); lh.writeUInt16LE(20, 4); lh.writeUInt16LE(8, 8); lh.writeUInt32LE(crc, 14); lh.writeUInt32LE(deflated.length, 18); lh.writeUInt32LE(raw.length, 22); lh.writeUInt16LE(nb.length, 26);
    const ch = Buffer.alloc(46); ch.writeUInt32LE(0x02014b50); ch.writeUInt16LE(20, 4); ch.writeUInt16LE(20, 6); ch.writeUInt16LE(8, 10); ch.writeUInt32LE(crc, 16); ch.writeUInt32LE(deflated.length, 20); ch.writeUInt32LE(raw.length, 24); ch.writeUInt16LE(nb.length, 28); ch.writeUInt32LE(offset, 42);
    local.push(lh, nb, deflated); central.push(ch, nb); offset += lh.length + nb.length + deflated.length;
  }
  const cb = Buffer.concat(central), end = Buffer.alloc(22); end.writeUInt32LE(0x06054b50); end.writeUInt16LE(entries.length, 8); end.writeUInt16LE(entries.length, 10); end.writeUInt32LE(cb.length, 12); end.writeUInt32LE(offset, 16);
  write(p, Buffer.concat([...local, cb, end]));
  const z = zipRead(p);
  for (const [n, d] of entries) if (sha(z.entries.get(n).bytes()) !== sha(d)) throw Error('ZIP readback mismatch');
  return { path: p, sha256: z.sha256, entries: entries.map(([n, d]) => ({ entry: n, sha256: sha(d), size: d.length })), checked_readback: true };
}
module.exports = { fs, path, crypto, zlib, cp, root, scope, out, sha, rel, now, write, pin, read, json, walk, run, zipRead, zipWrite };
