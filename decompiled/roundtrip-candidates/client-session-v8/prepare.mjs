import fs from 'node:fs';
import path from 'node:path';
import zlib from 'node:zlib';
import {root, scope, evidence, save, pin, sha, digest, label, run, zip} from './workflow.mjs';

export const original = path.join(root, 'lunar-original.jar');
export const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
export const java = jdk + '/bin/java.exe';
export const javac = jdk + '/bin/javac.exe';
export const javap = jdk + '/bin/javap.exe';
export const oracle = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
export const client = 'com/moonsworth/lunar/client/';
export const neighborhood = client + 'OCOIRIOIHHHOOIRICRIOCRORIIOROI/';
export const wanted = [
  neighborhood + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class',
  neighborhood + 'OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
];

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

if (process.argv[2] === 'inspect') {
  const baselinePath = path.join(root, 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
  const holdersPath = path.join(root, 'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json');
  const baseline = JSON.parse(fs.readFileSync(baselinePath)), holders = JSON.parse(fs.readFileSync(holdersPath)).results.map(r => r.entry);
  if (baseline.classes.length !== 449 || holders.length !== 92) throw Error('Frozen counts');
  if (sha(original) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' || sha(oracle) !== 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') throw Error('Frozen pins');
  const jar = zipRead(original), sources = [];
  for (let i = 0; i < wanted.length; i++) {
    const entry = wanted[i], stem = entry.slice(0, -6);
    const closure = [...jar.keys()].filter(n => n === entry || n.startsWith(stem + '$') && n.endsWith('.class')).sort();
    if (!closure.length || closure.some(n => baseline.classes.some(c => c.entry === n) || holders.includes(n))) throw Error('Missing/duplicate owner');
    const raw = path.join(root, 'decompiled/render-complete/raw', entry.replace(/\.class$/, '.java'));
    pin([raw]);
    const text = fs.readFileSync(raw, 'utf8');
    const source = path.join(scope, 'sources', entry.replace(/\.class$/, '.java'));
    fs.mkdirSync(path.dirname(source), {recursive: true}); fs.writeFileSync(source, text);
    const details = [];
    for (let j = 0; j < closure.length; j++) {
      const n = closure[j], b = jar.get(n)(), info = classInfo(b);
      if (info.owner + '.class' !== n) throw Error('Original ownership mismatch');
      const name = `original-javap/${i+1}-${j+1}`;
      const receipt = run(name, [javap, '-v', '-p', '-c', '-classpath', original, n.slice(0,-6).replaceAll('/', '.')]);
      if (receipt.numericExit !== 0) throw Error('javap failed');
      const stdout = fs.readFileSync(path.join(evidence, name, 'stdout.log'), 'utf8');
      details.push({entry: n, originalSha256: digest(b), bytes: b.length, ...info,
        unsupportedMetadata: /\b(?:RuntimeVisibleTypeAnnotations|RuntimeInvisibleTypeAnnotations|Record):/.test(stdout),
        javap: label(path.join(evidence, name, 'stdout.log'))});
    }
    sources.push({entry, raw: label(raw), rawSha256: sha(raw), source: label(source), sourceSha256: sha(source), closure: details});
  }
  save(path.join(scope, 'selection.json'), {purposeDate: '2026-11-30', frozenHead: 'f6236bd3d781cfab851946397d3eccfc41320677',
    baselineSummary: baseline.summary, baselineClassCount: 449, historicalHolderCount: 92,
    baselineIndex: {path: label(baselinePath), sha256: sha(baselinePath)}, holderEvidence: {path: label(holdersPath), sha256: sha(holdersPath)},
    sources, overlaps: [], v7CallbackExcludedWithoutReplay: true});
  const depEntries = [client + 'util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.class', 'com/lunarclient/websocket/handshake/v1/MinecraftIdentity$Type.class',
    neighborhood + 'OHICCRROROHOORIOHHOIHIHHIRCOHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class'];
  for (let i = 0; i < depEntries.length; i++) {
    const n = depEntries[i]; if (!jar.has(n)) throw Error('Missing dependency ' + n);
    run(`dependency-signatures/${i+1}`, [javap, '-p', '-s', '-classpath', original, n.slice(0,-6).replaceAll('/', '.')]);
  }
  run('java-version', [java, '-version']); run('javac-version', [javac, '-version']);
  console.log(JSON.stringify({sources: sources.map(s => ({entry: s.entry, closure: s.closure.map(c => ({entry:c.entry, major:c.major, unsupported:c.unsupportedMetadata}))})), baselineSummary: baseline.summary}));
}
