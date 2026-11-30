const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const expected = new Map();
const summaries = [];
const afterOnly = [];
const isSha = value => typeof value === 'string' && /^[a-f0-9]{64}$/i.test(value);
function inputPath(value) {
  if (value.startsWith('${USERPROFILE}/')) {
    const tail = value.slice(15);
    if (!tail || tail.split('/').some(part => !part || part === '.' || part === '..') || /[\\:]/.test(tail)) throw Error('Unsafe protected user-profile path');
    return path.join(process.env.USERPROFILE, tail);
  }
  if (value.startsWith('%USERPROFILE%/')) return path.join(process.env.USERPROFILE, value.slice(14));
  if (value === '$LOCAL_GRADLE_CACHE/org.ow2.asm/asm-analysis/9.8/asm-analysis-9.8.jar') return path.join(process.env.USERPROFILE, '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar');
  if (/^[%$]/.test(value)) throw Error('Unresolved protected path template: ' + value);
  return value;
}
function snapshotRows(rows, label) {
  const result = new Map();
  for (const row of rows) {
    if (!row || typeof row.path !== 'string' || !isSha(row.sha256)) throw Error('Invalid protected snapshot row: ' + label);
    const key = path.resolve(row.path).toLowerCase();
    if (result.has(key)) throw Error('Duplicate protected snapshot row: ' + label);
    result.set(key, row);
  }
  return result;
}
function collect(value, found) {
  if (Array.isArray(value)) { for (const child of value) collect(child, found); return; }
  if (!value || typeof value !== 'object') return;
  const fields = Object.fromEntries(Object.entries(value).map(([key, item]) => [key.replace(/_/g, '').toLowerCase(), item]));
  if (typeof value.path === 'string' && fields.beforesha256 === null && isSha(fields.aftersha256) && value.unchanged === null && typeof fields.timing === 'string' && /after.only/i.test(fields.timing)) {
    const filename = path.resolve(inputPath(value.path)), key = filename.toLowerCase(), hash = fields.aftersha256.toLowerCase();
    if (expected.has(key) && expected.get(key).sha256 !== hash) throw Error('Conflicting after-only current hash: ' + filename);
    expected.set(key, { filename, sha256: hash });
    afterOnly.push(filename);
    return;
  }
  if (typeof value.path === 'string' && ('beforesha256' in fields || 'aftersha256' in fields || 'sha256before' in fields || 'sha256after' in fields || typeof fields.before === 'string' || typeof fields.after === 'string')) {
    const before = fields.beforesha256 ?? fields.sha256before ?? fields.before ?? fields.sha256, after = fields.aftersha256 ?? fields.sha256after ?? fields.after;
    if (!isSha(before) || !isSha(after) || before.toLowerCase() !== after.toLowerCase() || value.unchanged === false) throw Error('Protected before/after mismatch: ' + value.path);
    const beforeBytes = fields.bytesbefore ?? fields.beforebytes, afterBytes = fields.bytesafter ?? fields.afterbytes;
    if (beforeBytes !== undefined && afterBytes !== undefined && beforeBytes !== afterBytes) throw Error('Protected before/after length mismatch: ' + value.path);
    const filename = path.resolve(inputPath(value.path)), key = filename.toLowerCase(), hash = before.toLowerCase();
    if (expected.has(key) && expected.get(key).sha256 !== hash) throw Error('Conflicting protected hashes: ' + filename);
    expected.set(key, { filename, sha256: hash });
    found.push(filename);
    return;
  }
  for (const child of Object.values(value)) if (child && typeof child === 'object') collect(child, found);
}
(async () => {
  for (const file of process.argv.slice(2)) {
    const receipt = JSON.parse(fs.readFileSync(file, 'utf8')), found = [], afterOnlyStart = afterOnly.length;
    if (receipt.all_unchanged === false || receipt.allUnchanged === false || receipt.allProtectedUnchanged === false) throw Error('Failed protected receipt: ' + file);
    if ((Array.isArray(receipt.changed) && receipt.changed.length) || (Array.isArray(receipt.deltas) && receipt.deltas.length)) throw Error('Changed protected input list: ' + file);
    if (Array.isArray(receipt.before) || Array.isArray(receipt.after)) {
      if (!Array.isArray(receipt.before) || !Array.isArray(receipt.after)) throw Error('Missing protected before/after snapshot: ' + file);
      const before = snapshotRows(receipt.before, file + ':before'), after = snapshotRows(receipt.after, file + ':after');
      const final = Array.isArray(receipt.final) ? snapshotRows(receipt.final, file + ':final') : null;
      if (before.size !== after.size || (final && before.size !== final.size)) throw Error('Protected snapshot inventory mismatch: ' + file);
      for (const [key, row] of before) {
        const next = after.get(key), last = final?.get(key);
        if (!next || row.sha256.toLowerCase() !== next.sha256.toLowerCase() || (row.bytes !== undefined && next.bytes !== undefined && row.bytes !== next.bytes) || (final && (!last || last.sha256.toLowerCase() !== row.sha256.toLowerCase()))) throw Error('Protected snapshot drift: ' + row.path);
        collect({path: row.path, beforeSha256: row.sha256, afterSha256: next.sha256}, found);
      }
      for (const [key, value] of Object.entries(receipt)) if (!['before','after','final'].includes(key)) collect(value, found);
    } else if (receipt.expected && receipt.after && !Array.isArray(receipt.expected) && !Array.isArray(receipt.after)) {
      const names = Object.keys(receipt.expected);
      if (names.length !== Object.keys(receipt.after).length) throw Error('Protected map inventory mismatch: ' + file);
      for (const name of names) collect({path: name, beforeSha256: receipt.expected[name], afterSha256: receipt.after[name]?.sha256}, found);
    } else collect(receipt, found);
    if (!found.length) throw Error('Empty protected inputs: ' + file);
    const uniqueFound = new Set(found.map(item => item.toLowerCase()));
    let primaryCount = uniqueFound.size;
    if (Array.isArray(receipt.protected)) {
      const primaryPaths = receipt.protected.map(item => {
        if (!item || typeof item.path !== 'string') throw Error('Invalid primary protected row: ' + file);
        return path.resolve(item.path).toLowerCase();
      });
      // Some receipts protect the same exact bytes under distinct stated reasons.
      // collect() above rejects every conflicting before/after or cross-row hash.
      primaryCount = primaryPaths.length;
    }
    const declaredCount = receipt.protected_file_count ?? receipt.protectedCount ?? receipt.protected_count ?? receipt.distinctInputs ?? receipt.inputCount ?? receipt.count;
    if (Number.isInteger(declaredCount) && declaredCount !== primaryCount) throw Error('Protected input count mismatch: ' + file);
    summaries.push({ receipt: file, protected_files: uniqueFound.size, protected_observations: found.length, primary_protected_files: primaryCount, after_only_current_files: new Set(afterOnly.slice(afterOnlyStart).map(item => item.toLowerCase())).size });
  }
  if (!expected.size) throw Error('No protected inputs selected.');
  const entries = [...expected.values()]; let cursor = 0;
  await Promise.all(Array.from({length: 8}, async () => {
    while (cursor < entries.length) {
      const entry = entries[cursor++], hash = crypto.createHash('sha256');
      for await (const bytes of fs.createReadStream(entry.filename)) hash.update(bytes);
      if (hash.digest('hex') !== entry.sha256) throw Error('Protected file drift: ' + entry.filename);
    }
  }));
  console.log(JSON.stringify({status: 'PROTECTED_CURRENT_BYTES_VERIFIED', unique_hashes: entries.length, after_only_current_pin_observations: afterOnly.length, receipts: summaries}));
})().catch(error => { console.error(error.stack); process.exitCode = 1; });
