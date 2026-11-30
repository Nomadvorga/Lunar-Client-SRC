'use strict';

const {test} = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const crypto = require('node:crypto');
const {verifySeal} = require('./VerifyRecoverySeal.cjs');

function fixture(t) {
  const parent = process.platform === 'win32'
    ? path.join(process.env.LOCALAPPDATA, 'Temp', 'opencode') : os.tmpdir();
  const root = fs.mkdtempSync(path.join(parent, 'recovery-seal-test-'));
  t.after(() => fs.rmSync(root, {recursive: true, force: true}));
  fs.mkdirSync(path.join(root, 'owned'));
  const bytes = Buffer.from('native evidence\n');
  fs.writeFileSync(path.join(root, 'owned', 'proof.json'), bytes);
  const row = {path: 'owned/proof.json', bytes: bytes.length, sha256: crypto.createHash('sha256').update(bytes).digest('hex')};
  const write = (files = [row], extra = {}) => fs.writeFileSync(path.join(root, 'owned', 'inventory.json'), JSON.stringify({files, ...extra}));
  write();
  const verify = () => verifySeal(root, 'owned/inventory.json', ['owned']);
  return {root, row, write, verify};
}

test('checks exact bytes and all explicit owned files, excluding the inventory itself', t => {
  const f = fixture(t);
  const result = f.verify();
  assert.equal(result.status, 'INTEGRITY_AND_COMPLETENESS_PASS');
  assert.equal(result.files, 1);
  assert.equal(result.bytes, f.row.bytes);
  assert.match(result.inventory_sha256, /^[a-f0-9]{64}$/);
});

test('accepts the existing length spelling and rejects conflicting byte counts', t => {
  const f = fixture(t);
  f.write([{path: f.row.path, length: f.row.bytes, sha256: f.row.sha256}]);
  assert.equal(f.verify().bytes, f.row.bytes);
  f.write([{...f.row, length: f.row.bytes + 1}]);
  assert.throws(f.verify, /Invalid byte length/);
});

test('accepts terminal inventories that name their exhaustive entries rows', t => {
  const f = fixture(t);
  fs.writeFileSync(path.join(f.root, 'owned', 'inventory.json'), JSON.stringify({rows: [f.row]}));
  assert.equal(f.verify().files, 1);
  fs.writeFileSync(path.join(f.root, 'owned', 'inventory.json'), JSON.stringify({files: [], rows: [f.row]}));
  assert.throws(f.verify, /Conflicting files and rows arrays/);
});

test('accepts durable_files with separately enumerated ignored build files', t => {
  const f = fixture(t);
  fs.writeFileSync(path.join(f.root, 'owned', 'inventory.json'), JSON.stringify({durable_files: [f.row], ignored_build_files: []}));
  assert.equal(f.verify().files, 1);
});

test('rejects changed bytes even when the byte length is unchanged', t => {
  const f = fixture(t);
  fs.writeFileSync(path.join(f.root, 'owned', 'proof.json'), Buffer.alloc(f.row.bytes, 65));
  assert.throws(f.verify, /SHA-256 mismatch/);
});

test('rejects omitted files and unexpected inventory paths', t => {
  const f = fixture(t);
  f.write([]);
  assert.throws(f.verify, /Unsealed owned files/);
  fs.writeFileSync(path.join(f.root, 'external.txt'), 'x');
  f.write([f.row, {...f.row, path: 'external.txt'}]);
  assert.throws(f.verify, /outside explicit ownership/);
});

test('rejects duplicate paths, self references and malformed counts', t => {
  const f = fixture(t);
  f.write([f.row, f.row]);
  assert.throws(f.verify, /Duplicate inventory path/);
  f.write([{...f.row, path: 'owned/inventory.json'}]);
  assert.throws(f.verify, /cannot include itself/);
  f.write([f.row], {fileCount: 2});
  assert.throws(f.verify, /fileCount mismatch/);
  f.write([f.row], {totalBytes: 1});
  assert.throws(f.verify, /totalBytes mismatch/);
});

test('rejects path traversal and duplicate decoded JSON keys', t => {
  const f = fixture(t);
  f.write([{...f.row, path: '../proof.json'}]);
  assert.throws(f.verify, /Noncanonical path/);
  fs.writeFileSync(path.join(f.root, 'owned', 'inventory.json'), '{"files":[],"fi\\u006ces":[]}');
  assert.throws(f.verify, /Duplicate decoded JSON key/);
});

test('rejects symbolic links in the seal', t => {
  const f = fixture(t);
  // Directory junctions need no developer-mode privilege on Windows.
  fs.mkdirSync(path.join(f.root, 'outside'));
  fs.symlinkSync(path.join(f.root, 'outside'), path.join(f.root, 'owned', 'linked'), process.platform === 'win32' ? 'junction' : 'dir');
  assert.throws(f.verify, /Symbolic link/);
});
