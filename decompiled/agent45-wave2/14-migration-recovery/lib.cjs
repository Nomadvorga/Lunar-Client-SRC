'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const root = path.resolve(__dirname, '../../..');
const own = path.resolve(__dirname);
const build = path.join(root, 'fabric-mod/build/agent45-wave2/14-migration-recovery');
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const base = 'com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/';
const migration = base + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/';
const targets = [
  {slot: 24, owner: migration + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC'},
  {slot: 25, owner: migration + 'CCIHRCIHIIRIRCCRORROORHRRRICCC'}
];
const abs = p => path.isAbsolute(p) ? p : path.join(root, p);
const rel = p => path.relative(root, abs(p)).replaceAll('\\', '/');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function pin(p) { const b = fs.readFileSync(abs(p)); return {path: rel(p), bytes: b.length, sha256: sha(b)}; }
function json(p) { return JSON.parse(fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, '')); }
function permitted(p) { p = abs(p); if (![own, build].some(d => p === d || p.startsWith(d + path.sep))) throw Error('Write outside ownership: ' + p); return p; }
function write(p, value) { p = permitted(p); if (fs.existsSync(p)) throw Error('Refusing overwrite: ' + p); fs.mkdirSync(path.dirname(p), {recursive:true}); fs.writeFileSync(p, value); return rel(p); }
function save(p, value) { return write(p, JSON.stringify(value, null, 2) + '\n'); }
function run(label, executable, args, options = {}) {
  const receipt = path.join(own, 'evidence/commands', label + '.json');
  if (fs.existsSync(receipt)) throw Error('Completed command already exists: ' + label);
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, {cwd:root, encoding:'utf8', maxBuffer:32*1024*1024, timeout:options.timeout || 120000, windowsHide:true});
  const stdout = write(path.join(own, 'evidence/commands', label + '.stdout.txt'), result.stdout || '');
  const stderr = write(path.join(own, 'evidence/commands', label + '.stderr.txt'), result.stderr || '');
  save(receipt, {executable, args, cwd:root, started, ended:new Date().toISOString(), exit:result.status, signal:result.signal, error:result.error ? String(result.error):null, stdout:pin(stdout), stderr:pin(stderr)});
  return {exit:result.status, stdout:result.stdout || '', stderr:result.stderr || '', receipt:rel(receipt)};
}
function zip(p) {
  const b = fs.readFileSync(abs(p));
  let end = b.length - 22;
  for (; end >= Math.max(0, b.length - 65557); end--) if (b.readUInt32LE(end) === 0x06054b50) break;
  if (end < 0) throw Error('No ZIP end');
  const count = b.readUInt16LE(end+10); let at = b.readUInt32LE(end+16); const entries = new Map();
  if (count === 65535 || at === 0xffffffff) throw Error('ZIP64 unsupported');
  for (let i = 0; i < count; i++) {
    if (b.readUInt32LE(at) !== 0x02014b50) throw Error('Bad ZIP central header');
    const method = b.readUInt16LE(at+10), compressed = b.readUInt32LE(at+20), size = b.readUInt32LE(at+24), local = b.readUInt32LE(at+42);
    const n = b.readUInt16LE(at+28), x = b.readUInt16LE(at+30), c = b.readUInt16LE(at+32);
    const name = b.toString('utf8',at+46,at+46+n); entries.set(name,{method,compressed,size,local}); at += 46+n+x+c;
  }
  return {entries, bytes:b.length, sha256:sha(b), get(name) {
    const e = entries.get(name); if (!e) throw Error('ZIP member absent: ' + name);
    if (b.readUInt32LE(e.local) !== 0x04034b50) throw Error('Bad ZIP local header');
    const p = e.local+30+b.readUInt16LE(e.local+26)+b.readUInt16LE(e.local+28);
    const compressed = b.subarray(p,p+e.compressed);
    const out = e.method === 0 ? compressed : e.method === 8 ? zlib.inflateRawSync(compressed) : null;
    if (!out || out.length !== e.size) throw Error('ZIP method/size mismatch'); return out;
  }};
}
function files(dir) {
  if (!fs.existsSync(abs(dir))) return [];
  return fs.readdirSync(abs(dir),{withFileTypes:true}).flatMap(e => e.isDirectory() ? files(path.join(abs(dir),e.name)) : [path.join(abs(dir),e.name)]).sort();
}
module.exports = {fs,path,root,own,build,jdk21,jdk17,base,migration,targets,abs,rel,sha,pin,json,write,save,run,zip,files};
