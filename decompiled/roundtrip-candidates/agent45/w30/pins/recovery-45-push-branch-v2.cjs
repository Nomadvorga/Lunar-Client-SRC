'use strict';

const fs = require('node:fs');
const path = require('node:path');
const { execFileSync } = require('node:child_process');

const BASE = 'f8611c855ef8e9f13948b6e7dbd92c4035567efa';
const EXPECTED_ROOT = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\Lunar-client-crack-45';
const MAX_FILE_BYTES = 95_000_000;

function fail(message) { throw new Error(message); }

function git(root, args, env = process.env, encoding = 'utf8') {
  return execFileSync('git', args, {
    cwd: root,
    env,
    encoding,
    stdio: ['ignore', 'pipe', 'pipe']
  }).trim();
}

function filesUnder(target, out = []) {
  const stat = fs.lstatSync(target);
  if (stat.isSymbolicLink()) fail(`Refusing symlink: ${target}`);
  if (stat.isFile()) {
    out.push({ path: target, bytes: stat.size });
    return out;
  }
  if (!stat.isDirectory()) fail(`Refusing non-regular path: ${target}`);
  for (const name of fs.readdirSync(target)) filesUnder(path.join(target, name), out);
  return out;
}

function parseArgs(args) {
  const [rootArg, worker, message, ...tail] = args;
  const dryRun = tail.includes('--dry-run');
  const paths = tail.filter(arg => arg !== '--dry-run');
  if (!rootArg || !/^w(?:0[1-9]|[1-3][0-9]|4[0-5])$/.test(worker || '') ||
      !message || paths.length < 1) {
    fail('Usage: node recovery-45-push-branch-v2.cjs <repo-root> <w01..w45> <commit-message> <owned-relative-path> [...] [--dry-run]');
  }
  return { rootArg, worker, message, paths, dryRun };
}

async function main() {
  const { rootArg, worker, message, paths: inputPaths, dryRun } = parseArgs(process.argv.slice(2));
  const root = fs.realpathSync(rootArg);
  if (root.toLowerCase() !== EXPECTED_ROOT.toLowerCase()) fail('Only the validated C: recovery copy is permitted.');
  const top = fs.realpathSync(git(root, ['rev-parse', '--show-toplevel']));
  if (top.toLowerCase() !== root.toLowerCase()) fail('The supplied root is not the Git worktree root.');
  if (git(root, ['rev-parse', '--abbrev-ref', 'HEAD']) !== 'main') fail('Keep the shared C: checkout on main.');
  const base = git(root, ['rev-parse', 'HEAD']);
  if (base !== BASE) fail(`Unexpected base ${base}; expected ${BASE}.`);
  if (git(root, ['status', '--porcelain', '--untracked-files=no'])) fail('Tracked C: checkout changes are not allowed in the shared worktree.');
  if (git(root, ['diff', '--cached', '--quiet', 'HEAD'], process.env)) fail('Shared main index is not clean.');

  const candidatePrefix = `decompiled/roundtrip-candidates/agent45/${worker}/`;
  const candidateRoot = candidatePrefix.slice(0, -1);
  const docPath = `fabric-mod/docs/deobfuscation/roundtrip/agent45-${worker}.md`;
  const rels = inputPaths.map(raw => raw.replace(/\\/g, '/'));
  if (new Set(rels).size !== rels.length) fail('Duplicate path argument.');
  for (const rel of rels) {
    if (!rel || rel.startsWith('/') || /^[A-Za-z]:/.test(rel) || rel.split('/').some(part => !part || part === '.' || part === '..')) {
      fail(`Noncanonical relative path: ${rel}`);
    }
    if (!(rel === candidateRoot || rel.startsWith(candidatePrefix) || rel === docPath)) fail(`Path is outside ${worker}'s ownership: ${rel}`);
    const abs = path.resolve(root, rel);
    if (!abs.toLowerCase().startsWith((root + path.sep).toLowerCase())) fail(`Path escapes repository: ${rel}`);
    if (!fs.existsSync(abs)) fail(`Owned path does not exist: ${rel}`);
    const found = filesUnder(abs);
    if (found.some(file => file.bytes >= MAX_FILE_BYTES)) fail(`File exceeds safe remote limit: ${rel}`);
  }

  const gitDir = git(root, ['rev-parse', '--absolute-git-dir']);
  const customIndexDir = path.join(gitDir, 'agent45-index');
  fs.mkdirSync(customIndexDir, { recursive: true });
  const indexPath = path.join(customIndexDir, `${worker}.index`);
  if (fs.existsSync(indexPath)) fail(`Temporary index already exists for ${worker}; investigate before retrying.`);
  fs.copyFileSync(path.join(gitDir, 'index'), indexPath);
  const indexEnv = { ...process.env, GIT_INDEX_FILE: indexPath };
  let pushLockFd;
  let pushLockPath;
  try {
    git(root, ['add', '-f', '--', ...rels], indexEnv);
    const changedText = git(root, ['diff', '--cached', '--name-only', '--diff-filter=ACDMRT', 'HEAD'], indexEnv);
    const changed = changedText.split(/\r?\n/).filter(Boolean);
    for (const rel of changed) {
      if (!(rel.startsWith(candidatePrefix) || rel === docPath)) fail(`Custom index contains out-of-scope path: ${rel}`);
    }
    if (!changed.length) fail('No owned changes to publish.');
    const tree = git(root, ['write-tree'], indexEnv);
    const commit = git(root, ['-c', 'user.name=Recovery Agent', '-c', 'user.email=recovery-agent@users.noreply.github.com', 'commit-tree', tree, '-p', base, '-m', message]);
    const ref = `refs/heads/agents/recovery45/${worker}`;

    if (dryRun) {
      process.stdout.write(JSON.stringify({ worker, base, commit, tree, ref, dryRun: true, pushed: false, paths: changed }, null, 2) + '\n');
      return;
    }

    const remote = git(root, ['ls-remote', '--heads', 'origin', ref]);
    if (remote) {
      const remoteHash = remote.split(/\s+/)[0];
      if (remoteHash === commit) {
        process.stdout.write(JSON.stringify({ worker, base, commit, tree, ref, pushed: true, alreadyPublished: true, paths: changed }, null, 2) + '\n');
        return;
      }
      fail(`Remote branch already exists at ${remoteHash}; refusing to overwrite ${ref}.`);
    }

    pushLockPath = path.join(gitDir, 'agent45-push.lock');
    const deadline = Date.now() + 120_000;
    while (pushLockFd === undefined) {
      try {
        pushLockFd = fs.openSync(pushLockPath, 'wx');
        fs.writeSync(pushLockFd, JSON.stringify({ worker, pid: process.pid, started: new Date().toISOString() }));
      } catch (error) {
        if (error.code !== 'EEXIST') throw error;
        if (Date.now() > deadline) fail('Timed out waiting for serialized remote push lock.');
        await new Promise(resolve => setTimeout(resolve, 250));
      }
    }
    const refreshed = git(root, ['ls-remote', '--heads', 'origin', ref]);
    if (refreshed) fail(`Remote branch appeared during serialization; inspect ${ref} before retrying.`);
    git(root, ['push', 'origin', `${commit}:${ref}`]);
    process.stdout.write(JSON.stringify({ worker, base, commit, tree, ref, pushed: true, paths: changed }, null, 2) + '\n');
  } finally {
    if (pushLockFd !== undefined) {
      fs.closeSync(pushLockFd);
      try { fs.unlinkSync(pushLockPath); } catch (_) { /* preserve original error */ }
    }
    try { fs.unlinkSync(indexPath); } catch (_) { /* dry-run and commit leave no index needed */ }
  }
}

main().catch(error => {
  process.stderr.write(`${error.stack || error}\n`);
  process.exitCode = 1;
});
