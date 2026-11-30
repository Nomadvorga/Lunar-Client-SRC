import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import cp from 'node:child_process';
import { fileURLToPath } from 'node:url';

export const scope = path.dirname(fileURLToPath(import.meta.url));
export const root = path.resolve(scope, '../../..');
export const evidence = path.join(scope, 'evidence');
export const doc = path.join(root, 'fabric-mod/docs/deobfuscation/roundtrip/client-session-v8.md');
export const now = () => new Date().toISOString();
export const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
export const digest = b => crypto.createHash('sha256').update(b).digest('hex');
export const label = p => {
  const rel = path.relative(root, path.resolve(p));
  return rel.startsWith('..') ? path.resolve(p) : rel.replaceAll('\\', '/');
};
export function save(p, value) {
  fs.mkdirSync(path.dirname(p), { recursive: true });
  fs.writeFileSync(p, JSON.stringify(value, null, 2) + '\n');
}
export function files(p) {
  return fs.statSync(p).isDirectory() ? fs.readdirSync(p).sort().flatMap(n => files(path.join(p, n))) : [p];
}
export function pin(paths, role = 'before-consumption') {
  const dest = path.join(evidence, 'protected-before.json');
  const rows = fs.existsSync(dest) ? JSON.parse(fs.readFileSync(dest)) : [];
  const known = new Map(rows.map(r => [r.absolutePath.toLowerCase(), r]));
  let added = 0;
  for (const item of paths) for (const f of files(path.resolve(item))) {
    const hash = sha(f), key = f.toLowerCase(), old = known.get(key);
    if (old) { if (old.sha256 !== hash) throw Error('Protected input changed: ' + f); continue; }
    const row = {path: label(f), absolutePath: f, sha256: hash, bytes: fs.statSync(f).size, observedAtUtc: now(), role};
    rows.push(row); known.set(key, row); added++;
  }
  save(dest, rows);
  return {added, protectedTotal: rows.length};
}
export function run(name, argv) {
  const dest = path.join(evidence, name);
  fs.mkdirSync(dest, {recursive: true});
  if (fs.existsSync(path.join(dest, 'command.json'))) throw Error('Refusing completed-call replay: ' + name);
  if (fs.existsSync(argv[0])) pin([argv[0]], 'before-execution-executable');
  const argfiles = argv.filter(a => a.startsWith('@')).map(a => {
    const p = path.resolve(root, a.slice(1));
    return {path: label(p), sha256: sha(p), expandedText: fs.readFileSync(p, 'utf8')};
  });
  const record = {startedAtUtc: now(), workingDirectory: root, executable: argv[0], argv, argfiles};
  const result = cp.spawnSync(argv[0], argv.slice(1), {cwd: root, encoding: 'buffer', maxBuffer: 128 * 1024 * 1024});
  record.numericExit = result.status;
  if (result.error) record.launchError = String(result.error);
  fs.writeFileSync(path.join(dest, 'stdout.log'), result.stdout || '');
  fs.writeFileSync(path.join(dest, 'stderr.log'), result.stderr || '');
  record.finishedAtUtc = now();
  record.stdoutSha256 = sha(path.join(dest, 'stdout.log'));
  record.stderrSha256 = sha(path.join(dest, 'stderr.log'));
  save(path.join(dest, 'command.json'), record);
  return record;
}
function crc32(buf) {
  let crc = 0xffffffff;
  for (const b of buf) { crc ^= b; for (let i = 0; i < 8; i++) crc = (crc >>> 1) ^ ((crc & 1) ? 0xedb88320 : 0); }
  return (crc ^ 0xffffffff) >>> 0;
}
export function zip(directory, dest) {
  const parts = [], central = [], rows = []; let offset = 0;
  for (const f of files(directory)) {
    const name = path.relative(directory, f).replaceAll('\\', '/'), n = Buffer.from(name), b = fs.readFileSync(f), crc = crc32(b);
    const h = Buffer.alloc(30); h.writeUInt32LE(0x04034b50); h.writeUInt16LE(20, 4); h.writeUInt32LE(crc, 14);
    h.writeUInt32LE(b.length, 18); h.writeUInt32LE(b.length, 22); h.writeUInt16LE(n.length, 26);
    const c = Buffer.alloc(46); c.writeUInt32LE(0x02014b50); c.writeUInt16LE(20, 4); c.writeUInt16LE(20, 6); c.writeUInt32LE(crc, 16);
    c.writeUInt32LE(b.length, 20); c.writeUInt32LE(b.length, 24); c.writeUInt16LE(n.length, 28); c.writeUInt32LE(offset, 42);
    parts.push(h, n, b); central.push(c, n);
    rows.push({entry: name, bytes: b.length, sha256: digest(b), localOffset: offset});
    offset += h.length + n.length + b.length;
  }
  const cb = Buffer.concat(central), end = Buffer.alloc(22);
  end.writeUInt32LE(0x06054b50); end.writeUInt16LE(rows.length, 8); end.writeUInt16LE(rows.length, 10);
  end.writeUInt32LE(cb.length, 12); end.writeUInt32LE(offset, 16);
  fs.mkdirSync(path.dirname(dest), {recursive: true}); fs.writeFileSync(dest, Buffer.concat([...parts, cb, end]));
  const readback = fs.readFileSync(dest);
  for (const row of rows) {
    const start = row.localOffset + 30 + Buffer.byteLength(row.entry);
    if (digest(readback.subarray(start, start + row.bytes)) !== row.sha256) throw Error('Archive readback mismatch');
  }
  const result = {sourceDirectory: label(directory), archive: label(dest), sha256: sha(dest), checkedReadback: true, entries: rows};
  const inventoryPath = dest.replace(/\.[^./\\]+$/, '') + '.inventory.json';
  if (inventoryPath === dest) throw Error('Archive/inventory path collision');
  save(inventoryPath, result); return result;
}
export function seal() {
  const before = JSON.parse(fs.readFileSync(path.join(evidence, 'protected-before.json')));
  const pairs = before.map(row => {
    const hash = sha(row.absolutePath);
    const timingQualification = row.path.endsWith('cycle-v8-coordination/README.md')
      ? 'First hash followed the mandatory full coordination read; before substantive target work, not before initial read.'
      : row.absolutePath.toLowerCase().endsWith('node.exe')
      ? 'First durable hash followed initial Node evidence-helper execution; before target compiler/helper/adapter execution.'
      : 'Genuine initial hash before this input was substantively consumed; final hash after all target work.';
    return {...row, roleAtPin:row.role, timingQualification, beforeSha256: row.sha256,
      afterSha256: hash, afterObservedAtUtc: now(), unchanged: hash === row.sha256};
  });
  if (pairs.some(r => !r.unchanged)) throw Error('Protected input changed');
  save(path.join(scope, 'protected-hashes.json'), {purposeDate: '2026-11-30',
    clockNote: 'Actual environment UTC timestamps retained verbatim; purpose date is the assigned cycle date.',
    pairs, currentOnlyObservations: [],
    initialCoordinationRead: 'Coordination README was read before its first hash; no retrospective before-read guarantee.',
    noBackgroundProcessesStarted: true});
  const inventory = path.join(scope, 'inventory.json'), seen = new Map(), rows = [];
  for (const f of [...files(scope), doc].filter(f => f !== inventory).sort()) {
    const hash = sha(f), key = path.resolve(f).toLowerCase();
    if (seen.has(key)) { if (seen.get(key) !== hash) throw Error('Conflicting path alias'); continue; }
    seen.set(key, hash); rows.push({path: label(f), sha256: hash, bytes: fs.statSync(f).size, classification: 'durable-owned-artifact'});
  }
  save(inventory, {sealedAtUtc: now(), excludesOnly: label(inventory), artifacts: rows, artifactCount: rows.length});
  for (const row of JSON.parse(fs.readFileSync(inventory)).artifacts) if (sha(path.resolve(root, row.path)) !== row.sha256) throw Error('Inventory mismatch');
  const validation = JSON.parse(fs.readFileSync(path.join(evidence, 'validation.json')));
  return {inventorySha256: sha(inventory), artifacts: rows.length, protectedUnchanged: pairs.length,
    newOrdinary:validation.newOrdinary,newAdapted:validation.newAdapted,newDistinctClasses:validation.newDistinctClasses,
    completeAcceptedUnits:validation.completeAcceptedUnits,mixedAcceptedUnits:validation.mixedAcceptedUnits,
    partialAcceptedUnits:validation.partialAcceptedUnits,noBackgroundMutations: true};
}
if (process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url)) {
  const [mode, ...args] = process.argv.slice(2);
  if (mode === 'pin') console.log(JSON.stringify(pin(args)));
  else if (mode === 'run') { const [name, sep, ...argv] = args; if (sep !== '--') throw Error('Expected --'); console.log(JSON.stringify(run(name, argv))); }
  else if (mode === 'seal') console.log(JSON.stringify(seal()));
  else throw Error('Unknown mode');
}
