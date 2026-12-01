'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const cp = require('node:child_process');
const repo = path.resolve(__dirname, '../../..');
const own = path.relative(repo, __dirname).replaceAll('\\', '/');
const build = 'fabric-mod/build/agent30-wave4/18-modsetting-option';
const slash = p => p.replaceAll('\\', '/');
const abs = p => path.resolve(repo, p);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function evidence(p) {
  const b = fs.readFileSync(abs(p));
  return {path: slash(path.relative(repo, abs(p))), bytes: b.length, sha256: sha(b)};
}
function write(p, value) {
  const f = abs(p);
  if (!f.startsWith(__dirname + path.sep)) throw Error('Write outside task: ' + p);
  fs.mkdirSync(path.dirname(f), {recursive: true});
  fs.writeFileSync(f, typeof value === 'string' || Buffer.isBuffer(value) ? value : JSON.stringify(value, null, 2) + '\n');
}
function writeBuild(p, value) {
  const f = abs(build + '/' + p);
  if (!f.startsWith(abs(build) + path.sep)) throw Error('Write outside build: ' + p);
  fs.mkdirSync(path.dirname(f), {recursive: true});
  fs.writeFileSync(f, value);
}
function read(p) { return JSON.parse(fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, '')); }
function walk(p) {
  const out = [];
  if (!fs.existsSync(abs(p))) return out;
  for (const d of fs.readdirSync(abs(p), {withFileTypes: true}).sort((a,b) => a.name.localeCompare(b.name))) {
    const n = slash(p + '/' + d.name);
    if (d.isSymbolicLink()) throw Error('Symbolic link: ' + n);
    if (d.isDirectory()) out.push(...walk(n));
    else if (d.isFile()) out.push(n);
  }
  return out;
}
function zip(p) {
  const b = fs.readFileSync(abs(p));
  let e = b.length - 22;
  while (e >= Math.max(0, b.length - 65557) && b.readUInt32LE(e) !== 0x06054b50) e--;
  if (e < 0) throw Error('Missing ZIP end');
  const count = b.readUInt16LE(e + 10), offset = b.readUInt32LE(e + 16);
  if (count === 65535 || offset === 0xffffffff) throw Error('Unsupported ZIP64');
  const entries = new Map(); let q = offset;
  for (let i = 0; i < count; i++) {
    if (b.readUInt32LE(q) !== 0x02014b50) throw Error('Bad central ZIP entry');
    const method = b.readUInt16LE(q+10), length = b.readUInt32LE(q+20), size = b.readUInt32LE(q+24);
    const nl = b.readUInt16LE(q+28), el = b.readUInt16LE(q+30), cl = b.readUInt16LE(q+32);
    const local = b.readUInt32LE(q+42), name = b.toString('utf8', q+46, q+46+nl);
    if (entries.has(name)) throw Error('Duplicate ZIP entry: ' + name);
    entries.set(name, {method, length, size, local}); q += 46 + nl + el + cl;
  }
  function get(name) {
    const r = entries.get(name); if (!r) throw Error('Missing ZIP entry: ' + name);
    if (b.readUInt32LE(r.local) !== 0x04034b50) throw Error('Bad local ZIP header');
    const start = r.local + 30 + b.readUInt16LE(r.local+26) + b.readUInt16LE(r.local+28);
    const compressed = b.subarray(start, start + r.length);
    const data = r.method === 0 ? Buffer.from(compressed) : r.method === 8 ? zlib.inflateRawSync(compressed) : null;
    if (!data || data.length !== r.size) throw Error('Unsupported ZIP data');
    return data;
  }
  return {entries, get, sha256: sha(b), bytes: b.length};
}
function command(label, executable, args, options = {}) {
  const base = own + '/evidence/commands/' + label;
  const cwd = options.cwd || repo;
  const started = new Date().toISOString();
  const r = cp.spawnSync(executable, args, {cwd, encoding: 'utf8', windowsHide: true, maxBuffer: 64 * 1024 * 1024, timeout: options.timeout || 120000});
  write(base + '.stdout.log', r.stdout || '');
  write(base + '.stderr.log', r.stderr || '');
  const receipt = {schema:'task18-exact-command-v1', executable:slash(executable), executable_sha256:fs.existsSync(executable) ? sha(fs.readFileSync(executable)) : null,
    arguments:args.map(String), working_directory:slash(cwd), started_utc:started, ended_utc:new Date().toISOString(), exit_code:r.status, signal:r.signal,
    spawn_error:r.error ? {code:r.error.code,message:r.error.message} : null, stdout:evidence(base+'.stdout.log'), stderr:evidence(base+'.stderr.log'), target_classes_loaded_or_executed:false};
  write(base + '.command.json', receipt); return receipt;
}
function commandFromPowerShell(label, script, options = {}) {
  return command(label, 'C:/Windows/System32/WindowsPowerShell/v1.0/powershell.exe', ['-NoProfile','-ExecutionPolicy','Bypass','-Command',script], options);
}
module.exports = {fs,path,cp,repo,own,build,slash,abs,sha,evidence,write,writeBuild,read,walk,zip,command,commandFromPowerShell};
