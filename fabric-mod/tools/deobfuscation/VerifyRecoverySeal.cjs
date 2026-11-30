'use strict';

// Integrity and completeness only. Admission still requires native proof review.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const {parse} = require('./acceleration/strict-json.cjs');

function sha256(bytes) {
  return crypto.createHash('sha256').update(bytes).digest('hex');
}

function verifySeal(root, inventoryName, ownedNames) {
  root = fs.realpathSync(root);
  const key = name => process.platform === 'win32' ? name.toLowerCase() : name;
  function resolve(name) {
    if (typeof name !== 'string' || !name.length || path.isAbsolute(name) || name.includes('\\')) {
      throw Error('Expected repository-relative slash path: ' + name);
    }
    const parts = name.split('/');
    if (parts.some(part => !part || part === '.' || part === '..' || part.includes(':'))) {
      throw Error('Noncanonical path: ' + name);
    }
    const resolved = path.resolve(root, ...parts);
    const relative = path.relative(root, resolved);
    if (relative.startsWith('..') || path.isAbsolute(relative)) throw Error('Path escapes repository: ' + name);
    let current = root;
    for (const part of parts) {
      current = path.join(current, part);
      if (fs.lstatSync(current).isSymbolicLink()) throw Error('Symbolic link in sealed path: ' + name);
    }
    return resolved;
  }
  if (!Array.isArray(ownedNames) || ownedNames.length === 0) throw Error('Explicit owned paths required');
  const inventoryPath = resolve(inventoryName);
  const inventoryBytes = fs.readFileSync(inventoryPath);
  const inventory = parse(inventoryBytes);
  const primaryRows = inventory.files !== undefined ? inventory.files
    : inventory.rows !== undefined ? inventory.rows : inventory.durable_files;
  if (!Array.isArray(primaryRows)) throw Error('Inventory must contain a files, rows or durable_files array');
  if (inventory.files !== undefined && inventory.rows !== undefined
    && JSON.stringify(inventory.files) !== JSON.stringify(inventory.rows)) {
    throw Error('Conflicting files and rows arrays');
  }
  const ignoredRows = inventory.ignored_build_files === undefined ? [] : inventory.ignored_build_files;
  if (!Array.isArray(ignoredRows)) throw Error('ignored_build_files must be an array');
  const inventoryRows = [...primaryRows, ...ignoredRows];
  const expected = new Map();
  function visit(name) {
    const absolute = resolve(name);
    const stat = fs.statSync(absolute);
    if (stat.isDirectory()) {
      for (const child of fs.readdirSync(absolute).sort()) visit(name + '/' + child);
    } else if (stat.isFile()) {
      if (key(name) === key(inventoryName)) return;
      if (expected.has(key(name))) throw Error('Overlapping owned paths: ' + name);
      expected.set(key(name), name);
    } else throw Error('Nonregular owned path: ' + name);
  }
  for (const owned of ownedNames) visit(owned);
  const seen = new Set();
  let totalBytes = 0;
  for (const row of inventoryRows) {
    if (!row || typeof row !== 'object') throw Error('Invalid inventory row');
    const name = row.path;
    const absolute = resolve(name);
    if (key(name) === key(inventoryName)) throw Error('Inventory cannot include itself');
    if (seen.has(key(name))) throw Error('Duplicate inventory path: ' + name);
    if (!expected.has(key(name))) throw Error('Inventory path outside explicit ownership: ' + name);
    seen.add(key(name));
    // Existing terminal inventories use either `bytes` or `length` for the same
    // exact file-byte count. Accept both spellings, but never guess if they conflict.
    const byteLength = row.bytes === undefined ? row.length : row.bytes;
    if (!Number.isSafeInteger(byteLength) || byteLength < 0
      || row.bytes !== undefined && row.length !== undefined && row.bytes !== row.length) {
      throw Error('Invalid byte length: ' + name);
    }
    if (typeof row.sha256 !== 'string' || !/^[0-9a-f]{64}$/.test(row.sha256)) throw Error('Invalid SHA-256: ' + name);
    const bytes = fs.readFileSync(absolute);
    if (bytes.length !== byteLength) throw Error('Byte length mismatch: ' + name);
    if (sha256(bytes) !== row.sha256) throw Error('SHA-256 mismatch: ' + name);
    totalBytes += bytes.length;
  }
  const missing = [...expected.entries()].filter(([name]) => !seen.has(name)).map(([, name]) => name);
  if (missing.length) throw Error('Unsealed owned files: ' + missing.join(', '));
  if (inventory.fileCount !== undefined && inventory.fileCount !== seen.size) throw Error('Inventory fileCount mismatch');
  if (inventory.totalBytes !== undefined && inventory.totalBytes !== totalBytes) throw Error('Inventory totalBytes mismatch');
  return {
    schema: 'coordinator-recovery-seal-check-v1',
    status: 'INTEGRITY_AND_COMPLETENESS_PASS',
    inventory: inventoryName,
    inventory_sha256: sha256(inventoryBytes),
    owned_paths: ownedNames,
    files: seen.size,
    bytes: totalBytes,
    qualification: 'Current file integrity and explicit ownership completeness only; no compiler, structural-match, historical timing or source-fidelity admission is implied.'
  };
}

if (require.main === module) {
  try {
    const [root, inventory, ...owned] = process.argv.slice(2);
    if (!root || !inventory || !owned.length) throw Error('Usage: node VerifyRecoverySeal.cjs <repository> <inventory.json> <owned-directory-or-file> [...]');
    process.stdout.write(JSON.stringify(verifySeal(root, inventory, owned), null, 2) + '\n');
  } catch (error) {
    process.stderr.write(error.message + '\n');
    process.exitCode = 1;
  }
}
module.exports = {verifySeal};
