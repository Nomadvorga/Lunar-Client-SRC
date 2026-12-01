'use strict';
// Offline byte inspection and evidence capture. Never imports recovered classes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = path.relative(ROOT, __dirname).replace(/\\/g, '/');
const BUILD = 'fabric-mod/build/agent30-wave4/20-configurable-version';
const J8 = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot';
const J21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const ORIGINAL = 'lunar-original.jar';
const ORIGINAL_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const VERIFIERS = [
  {label: 'current', path: 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', sha256: '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'},
  {label: 'historical', path: 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java', sha256: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'}
];
const PREFIX = 'com/lunarclient/apollo/configurable/v1/';
const SMALL = ['ConfigurableSettingsOrBuilder', 'OverrideConfigurableSettingsMessageOrBuilder', 'SchemaProto'].map(n => PREFIX + n);
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const abs = p => path.isAbsolute(p) ? p : path.resolve(ROOT, p);
const rel = p => path.relative(ROOT, abs(p)).replace(/\\/g, '/');
const read = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/, ''));
const pin = p => { const b = read(p); return {path: path.isAbsolute(p) && !abs(p).toLowerCase().startsWith(ROOT.toLowerCase() + path.sep) ? p.replace(/\\/g, '/') : rel(p), bytes: b.length, sha256: sha(b)}; };
function write(p, data) {
  p = abs(p);
  assert([abs(OWN), abs(BUILD)].some(base => p.startsWith(base + path.sep)), 'Write outside task ownership: ' + p);
  fs.mkdirSync(path.dirname(p), {recursive: true});
  fs.writeFileSync(p, Buffer.isBuffer(data) || typeof data === 'string' ? data : JSON.stringify(data, null, 2) + '\n', {flag: 'wx'});
}
function walk(p) {
  return fs.readdirSync(abs(p), {withFileTypes: true}).sort((a,b) => a.name.localeCompare(b.name)).flatMap(e => {
    assert(!e.isSymbolicLink(), 'No symbolic links: ' + p + '/' + e.name);
    return e.isDirectory() ? walk(p + '/' + e.name) : [p + '/' + e.name];
  });
}
function zipRead(file) {
  const b = read(file), entries = new Map();
  let end = b.length - 22;
  while (end >= Math.max(0, b.length - 65557) && b.readUInt32LE(end) !== 0x06054b50) end--;
  assert(end >= 0 && b.readUInt32LE(end) === 0x06054b50, 'ZIP end');
  assert.equal(b.readUInt16LE(end + 4), 0);
  assert.equal(b.readUInt16LE(end + 6), 0);
  assert.equal(b.readUInt16LE(end + 8), b.readUInt16LE(end + 10));
  let pos = b.readUInt32LE(end + 16);
  const count = b.readUInt16LE(end + 10);
  for (let i=0; i<count; i++) {
    assert.equal(b.readUInt32LE(pos), 0x02014b50);
    const flags = b.readUInt16LE(pos+8), method = b.readUInt16LE(pos+10);
    const size = b.readUInt32LE(pos+20), expanded = b.readUInt32LE(pos+24);
    const nl = b.readUInt16LE(pos+28), el = b.readUInt16LE(pos+30), cl = b.readUInt16LE(pos+32), loc = b.readUInt32LE(pos+42);
    const name = b.subarray(pos+46, pos+46+nl).toString('utf8');
    assert(!entries.has(name), 'Duplicate ZIP entry: ' + name);
    assert(!name.includes('\\') && !name.startsWith('/') && !name.split('/').includes('..'), 'ZIP path');
    assert.equal(flags & 1, 0, 'Encrypted ZIP');
    assert.equal(b.readUInt32LE(loc), 0x04034b50);
    const start = loc+30+b.readUInt16LE(loc+26)+b.readUInt16LE(loc+28);
    const packed = b.subarray(start, start+size);
    entries.set(name, {name, bytes: expanded, read: () => {
      assert(method === 0 || method === 8, 'ZIP method');
      const out = method === 8 ? zlib.inflateRawSync(packed) : Buffer.from(packed);
      assert.equal(out.length, expanded, 'ZIP expanded bytes');
      return out;
    }});
    pos += 46+nl+el+cl;
  }
  assert.equal(pos, b.readUInt32LE(end+16)+b.readUInt32LE(end+12));
  return entries;
}
function command(label, executable, args, expectedExit, purpose) {
  const outputBase = OWN + '/receipts/' + label;
  const executablePin = pin(executable);
  const started = new Date().toISOString();
  const result = cp.spawnSync(abs(executable), args, {cwd: ROOT, encoding: null, maxBuffer: 32*1024*1024, windowsHide: true});
  const ended = new Date().toISOString();
  write(outputBase + '.stdout.log', result.stdout || Buffer.alloc(0));
  write(outputBase + '.stderr.log', result.stderr || Buffer.alloc(0));
  const receipt = {schema: 'task20-actual-command-v1', label, purpose, executable: executablePin, arguments: args, cwd: ROOT.replace(/\\/g, '/'),
    started_utc: started, ended_utc: ended, exit: result.status, signal: result.signal, error: result.error ? String(result.error) : null,
    stdout: pin(outputBase+'.stdout.log'), stderr: pin(outputBase+'.stderr.log'), target_classes_loaded_or_executed: false};
  write(outputBase+'.command.json', receipt);
  assert.equal(result.error, undefined, label + ': spawn error');
  if (expectedExit !== undefined) assert.equal(result.status, expectedExit, label + ': exit');
  return receipt;
}
module.exports = {fs,path,assert,ROOT,OWN,BUILD,J8,J21,ORIGINAL,ORIGINAL_SHA,VERIFIERS,PREFIX,SMALL,sha,abs,rel,read,json,pin,write,walk,zipRead,command};
