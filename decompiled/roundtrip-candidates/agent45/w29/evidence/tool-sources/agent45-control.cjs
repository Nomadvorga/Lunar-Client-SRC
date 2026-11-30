'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const { spawn } = require('node:child_process');

const ROOT = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\Lunar-client-crack-45';
const COORD = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\agent45-coordination-final2';
const SLOT_DIR = path.join(COORD, 'compile-slots');
const CLAIM_DIR = path.join(COORD, 'owner-claims');
const hash = value => crypto.createHash('sha256').update(value, 'utf8').digest('hex');
const workerPattern = /^w(?:0[1-9]|[1-3][0-9]|4[0-5])$/;

function fail(message, code = 1) {
  process.stderr.write(`${message}\n`);
  process.exitCode = code;
}

function ensureRoot() {
  const actual = fs.realpathSync(process.argv[2] || ROOT);
  if (actual.toLowerCase() !== ROOT.toLowerCase()) throw new Error('Only the C: recovery copy is permitted.');
}

function reservation() {
  const file = path.join(COORD, 'reservations.json');
  const bytes = fs.readFileSync(file);
  return JSON.parse(bytes.toString('utf8'));
}

function readShard(worker) {
  if (!workerPattern.test(worker)) throw new Error('Worker id must be w01..w45.');
  const p = path.join(COORD, 'shards', `${worker}.json`);
  const shard = JSON.parse(fs.readFileSync(p, 'utf8'));
  const reserveBytes = fs.readFileSync(path.join(COORD, 'reservations.json'));
  const reserveSha = crypto.createHash('sha256').update(reserveBytes).digest('hex');
  if (shard.reservations_sha256 !== reserveSha) throw new Error('Worker shard was generated against a different reservation snapshot.');
  const ownerFiles = new Map();
  for (const owner of shard.owner_roots) {
    for (const source of owner.source_files) ownerFiles.set(source, owner.owner_key);
  }
  if (ownerFiles.size !== shard.file_count) throw new Error('Shard source owner mapping is incomplete.');
  const sourceRoot = path.join(ROOT, shard.source_root);
  for (const source of shard.files) {
    if (!ownerFiles.has(source.source)) throw new Error(`Source does not belong to a declared owner: ${source.source}`);
    const bytes = fs.readFileSync(path.join(sourceRoot, source.source));
    if (bytes.length !== source.bytes || crypto.createHash('sha256').update(bytes).digest('hex') !== source.sha256) {
      throw new Error(`Source shard pin changed: ${source.source}`);
    }
  }
  return shard;
}

function ownerRoot(entry) {
  if (typeof entry !== 'string' || !/^(?:[A-Za-z0-9_$-]+\/)*[A-Za-z0-9_$-]+\.class$/.test(entry)) {
    throw new Error(`Not a canonical JAR class entry: ${entry}`);
  }
  return entry.slice(0, -'.class'.length).split('$', 1)[0];
}

function claim(worker, entries) {
  if (!workerPattern.test(worker) || !entries.length) throw new Error('Usage: claim <w01..w45> <entry.class> [...]');
  const reserved = reservation();
  const reservedEntries = new Set(reserved.reserved_entries);
  const reservedRoots = new Set(reserved.reserved_source_owner_roots);
  const shard = readShard(worker);
  const assignedRoots = new Set(shard.owner_roots.map(owner => owner.owner_key));
  const roots = [...new Set(entries.map(entry => {
    if (reservedEntries.has(entry)) throw new Error(`Reserved class: ${entry}`);
    const root = ownerRoot(entry);
    if (reservedRoots.has(root)) throw new Error(`Reserved owner root: ${root}`);
    const slash = entry.lastIndexOf('/');
    const predictedOwner = `${slash < 0 ? '' : entry.slice(0, slash + 1)}${entry.slice(slash + 1, -'.class'.length).split('$', 1)[0]}`;
    if (!assignedRoots.has(predictedOwner)) throw new Error(`Class is outside this worker's deterministic source shard: ${entry}`);
    return root;
  }))].sort();
  fs.mkdirSync(CLAIM_DIR, { recursive: true });
  const token = crypto.randomBytes(16).toString('hex');
  const created = [];
  try {
    for (const root of roots) {
      const file = path.join(CLAIM_DIR, `${hash(root)}.json`);
      let fd;
      try { fd = fs.openSync(file, 'wx'); }
      catch (error) {
        if (error.code === 'EEXIST') {
          const existing = JSON.parse(fs.readFileSync(file, 'utf8'));
          if (existing.owner_root === root && existing.worker === worker) continue;
          throw new Error(`Owner already claimed by ${existing.worker}: ${root}`);
        }
        throw error;
      }
      fs.writeFileSync(fd, JSON.stringify({ owner_root: root, worker, token, created: new Date().toISOString() }));
      fs.closeSync(fd);
      created.push({ file, root });
    }
  } catch (error) {
    for (const item of created) {
      try {
        const record = JSON.parse(fs.readFileSync(item.file, 'utf8'));
        if (record.token === token && record.worker === worker) fs.unlinkSync(item.file);
      } catch (_) { /* preserve primary error */ }
    }
    throw error;
  }
  process.stdout.write(JSON.stringify({ status: 'OWNERS_CLAIMED', worker, owner_roots: roots }) + '\n');
}

function pidAlive(pid) {
  if (!Number.isInteger(pid) || pid < 1) return false;
  try { process.kill(pid, 0); return true; }
  catch (error) { return error.code !== 'ESRCH'; }
}

function getSlot(slot) {
  const file = path.join(SLOT_DIR, `slot-${slot}.json`);
  const token = crypto.randomBytes(16).toString('hex');
  const record = { token, pid: process.pid, created: new Date().toISOString() };
  const fd = fs.openSync(file, 'wx');
  fs.writeFileSync(fd, JSON.stringify(record));
  fs.closeSync(fd);
  return { file, record };
}

function reclaimDeadSlots() {
  for (let n = 1; n <= 4; n++) {
    const file = path.join(SLOT_DIR, `slot-${n}.json`);
    if (!fs.existsSync(file)) continue;
    try {
      const record = JSON.parse(fs.readFileSync(file, 'utf8'));
      if (pidAlive(record.pid)) continue;
      const stale = `${file}.stale-${crypto.randomBytes(6).toString('hex')}`;
      try { fs.renameSync(file, stale); fs.unlinkSync(stale); } catch (_) { /* another waiter changed it */ }
    } catch (_) { /* unparseable recent slot is left alone for manual review */ }
  }
}

async function runCompile(worker, command, args) {
  if (!workerPattern.test(worker) || !command || !args.length) throw new Error('Usage: run <w01..w45> <executable> <args...>');
  fs.mkdirSync(SLOT_DIR, { recursive: true });
  const deadline = Date.now() + 3_600_000;
  let lease;
  while (!lease) {
    for (let n = 1; n <= 4; n++) {
      try { lease = { slot: n, ...getSlot(n) }; break; }
      catch (error) { if (error.code !== 'EEXIST') throw error; }
    }
    if (!lease) {
      reclaimDeadSlots();
      if (Date.now() > deadline) throw new Error('Timed out waiting for one of four bounded compile slots.');
      await new Promise(resolve => setTimeout(resolve, 500));
    }
  }
  process.stderr.write(`agent45 ${worker}: compile slot ${lease.slot}/4\n`);
  let childCode = 1;
  try {
    childCode = await new Promise((resolve, reject) => {
      const child = spawn(command, args, { cwd: ROOT, stdio: 'inherit', windowsHide: true });
      child.once('error', reject);
      child.once('close', (code, signal) => {
        if (signal) resolve(128);
        else resolve(code === null ? 1 : code);
      });
    });
  } finally {
    try {
      const current = JSON.parse(fs.readFileSync(lease.file, 'utf8'));
      if (current.token === lease.record.token && current.pid === process.pid) fs.unlinkSync(lease.file);
    } catch (_) { /* don't delete another process's lease */ }
  }
  process.exitCode = childCode;
}

async function main() {
  ensureRoot();
  const [command, worker, ...args] = process.argv.slice(3);
  if (command === 'list') {
    const shard = readShard(worker);
    process.stdout.write(JSON.stringify({ worker, source_count: shard.file_count, files: shard.files }) + '\n');
  } else if (command === 'claim') {
    claim(worker, args);
  } else if (command === 'run') {
    await runCompile(worker, args[0], args.slice(1));
  } else {
    throw new Error('Usage: node agent45-control.cjs <repo-root> <list|claim|run> <worker> ...');
  }
}

main().catch(error => fail(error.stack || String(error)));
