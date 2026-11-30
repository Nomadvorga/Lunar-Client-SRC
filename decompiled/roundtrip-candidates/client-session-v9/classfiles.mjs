import fs from 'node:fs';
import zlib from 'node:zlib';
function crc32(buf) {
  let c = 0xffffffff;
  for (const b of buf) { c ^= b; for (let i = 0; i < 8; i++) c = (c >>> 1) ^ ((c & 1) ? 0xedb88320 : 0); }
  return (c ^ 0xffffffff) >>> 0;
}
export function zipRead(p) {
  const b = fs.readFileSync(p); let end = b.length - 22;
  while (end >= Math.max(0, b.length - 65557) && b.readUInt32LE(end) !== 0x06054b50) end--;
  if (end < 0 || b.readUInt16LE(end + 4) || b.readUInt16LE(end + 6)) throw Error('Unsupported ZIP');
  const count = b.readUInt16LE(end + 10); let at = b.readUInt32LE(end + 16); const out = new Map();
  for (let i = 0; i < count; i++) {
    if (b.readUInt32LE(at) !== 0x02014b50) throw Error('ZIP central');
    const method = b.readUInt16LE(at + 10), crc = b.readUInt32LE(at + 16), size = b.readUInt32LE(at + 20), usize = b.readUInt32LE(at + 24);
    const nl = b.readUInt16LE(at + 28), el = b.readUInt16LE(at + 30), cl = b.readUInt16LE(at + 32), loc = b.readUInt32LE(at + 42);
    const name = b.subarray(at + 46, at + 46 + nl).toString('utf8');
    if (out.has(name) || name.includes('\\') || name.startsWith('/') || name.split('/').includes('..')) throw Error('Duplicate/unsafe ZIP entry: ' + name);
    if (b.readUInt32LE(loc) !== 0x04034b50) throw Error('ZIP local');
    const start = loc + 30 + b.readUInt16LE(loc + 26) + b.readUInt16LE(loc + 28), packed = b.subarray(start, start + size);
    out.set(name, () => {
      const v = method === 0 ? packed : method === 8 ? zlib.inflateRawSync(packed) : null;
      if (!v || v.length !== usize || crc32(v) !== crc) throw Error('ZIP CRC/method/size: ' + name);
      return v;
    });
    at += 46 + nl + el + cl;
  }
  return out;
}
export function classInfo(b) {
  if (b.readUInt32BE(0) !== 0xcafebabe) throw Error('Class magic');
  const pool = new Array(b.readUInt16BE(8)); let at = 10;
  for (let i = 1; i < pool.length; i++) {
    const tag = b[at++];
    if (tag === 1) { const n = b.readUInt16BE(at); at += 2; pool[i] = {tag, text: b.subarray(at, at + n).toString('utf8')}; at += n; }
    else if (tag === 7) { pool[i] = {tag, index: b.readUInt16BE(at)}; at += 2; }
    else if ([3,4,9,10,11,12,17,18].includes(tag)) at += 4;
    else if ([5,6].includes(tag)) { at += 8; i++; }
    else if ([8,16,19,20].includes(tag)) at += 2;
    else if (tag === 15) at += 3;
    else throw Error('Unknown constant-pool tag ' + tag);
    if (at > b.length) throw Error('Truncated class');
  }
  const owner = pool[pool[b.readUInt16BE(at + 2)]?.index]?.text;
  if (!owner) throw Error('No declared owner');
  const superIndex = b.readUInt16BE(at + 4), interfaceCount = b.readUInt16BE(at + 6);
  const superOwner = superIndex ? pool[pool[superIndex]?.index]?.text : null;
  const interfaceOwners = [];
  for (let i = 0; i < interfaceCount; i++) interfaceOwners.push(pool[pool[b.readUInt16BE(at + 8 + i * 2)]?.index]?.text);
  return {owner, major: b.readUInt16BE(6), superOwner, interfaceOwners,
    classReferences: pool.filter(c => c?.tag === 7).map(c => pool[c.index]?.text)};
}

