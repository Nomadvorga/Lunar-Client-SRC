'use strict';
// Read-only check that Git will publish exact sealed bytes, including native CRLF.
const fs = require('node:fs');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const rows = new Map();
const args = process.argv.slice(2), excludedPrefixes = [];
for (let i = 0; i < args.length; i++) {
  if (args[i] === '--exclude-prefix') {
    assert(args[i + 1] && !args[i + 1].includes('..'));
    excludedPrefixes.push(args[++i].replace(/\\/g, '/'));
  } else {
    const p = args[i];
  const b = fs.readFileSync(p);
  for (const r of [...JSON.parse(b.toString('utf8').replace(/^\uFEFF/, '')).files,
    {path: p, bytes: b.length, sha256: sha(b)}]) {
    if (excludedPrefixes.some(prefix => r.path.replace(/\\/g, '/').startsWith(prefix))) continue;
    if (rows.has(r.path)) assert.deepEqual(rows.get(r.path), r);
    rows.set(r.path, r);
  }
  }
}
assert(rows.size > 0);
const data = cp.execFileSync('git', ['cat-file', '--batch'], {
  input: [...rows.keys()].map(p => ':' + p + '\n').join(''), maxBuffer: 512 * 1024 * 1024
});
let offset = 0;
for (const r of rows.values()) {
  const end = data.indexOf(10, offset), head = data.subarray(offset, end).toString();
  assert.match(head, /^[0-9a-f]+ blob \d+$/);
  const size = Number(head.split(' ')[2]), b = data.subarray(end + 1, end + 1 + size);
  assert.equal(size, r.bytes, r.path);
  assert.equal(sha(b), r.sha256, r.path);
  offset = end + size + 2;
}
assert.equal(offset, data.length);
console.log('PASS: ' + rows.size + ' staged blobs exactly match terminal seals');
