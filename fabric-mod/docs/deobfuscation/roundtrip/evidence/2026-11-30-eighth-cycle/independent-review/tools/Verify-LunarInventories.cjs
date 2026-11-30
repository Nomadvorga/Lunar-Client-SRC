const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const expected = new Map();
function collect(j, label) {
  if (Array.isArray(j)) { for (const r of j) collect(r, label); return; }
  if (!j || typeof j !== 'object') return;
  if (typeof j.path === 'string' && /^[a-f0-9]{64}$/i.test(j.sha256 || '')) {
    const p = path.resolve(j.path), hash = j.sha256.toLowerCase();
    if (expected.has(p) && expected.get(p) !== hash) throw Error('Conflicting expected bytes: ' + p);
    expected.set(p, hash);
    return;
  }
  for (const [k, v] of Object.entries(j)) {
    if (/^[a-f0-9]{64}$/i.test(v) && (path.isAbsolute(k) || k.includes('/'))) collect({path:k, sha256:v}, label);
    else if (v && typeof v === 'object') collect(v, label);
  }
}
(async () => {
  for (const file of process.argv.slice(2)) collect(JSON.parse(fs.readFileSync(file, 'utf8')), file);
  if (!expected.size) throw Error('No recorded hashes found');
  const records = [...expected]; let index = 0;
  await Promise.all(Array.from({length:8}, async () => {
    while (index < records.length) {
      const [p, hash] = records[index++];
      const h = crypto.createHash('sha256');
      for await (const b of fs.createReadStream(p)) h.update(b);
      if (h.digest('hex') !== hash) throw Error('Changed artifact: ' + p);
    }
  }));
  console.log(JSON.stringify({status:'VERIFIED', unique_hashes:records.length, inventories:process.argv.length-2}));
})().catch(e => {console.error(e.stack);process.exitCode=1;});
