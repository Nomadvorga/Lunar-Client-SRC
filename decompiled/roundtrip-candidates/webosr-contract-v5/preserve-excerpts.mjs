import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';

const own = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(own, '../../..');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const original = 'decompiled/roundtrip-candidates/webosr-v3/evidence/original/original-javap.txt';
const b = fs.readFileSync(path.join(root, original));
if (sha(b) !== '441d0c3e5f68913f53682c61dcdbcff1340e69767bb595a9bf80c63953a8428e')
  throw Error('ORIGINAL_JAVAP_DRIFT');
const lines = b.toString('utf8').split(/\r?\n/);
const ranges = [
  [4036, 4055, 'CallbackJS async default false and runtime method annotation'],
  [6350, 6383, 'FunctionBus bootstrap methods bind queued Runnable to lambda$invoke$0 and BridgeValueCodec to objectToString'],
  [7176, 7189, 'Promise handle volatile; codec/type fields not volatile'],
  [7586, 7591, 'Engine owner private final Thread']
];
const excerpts = ranges.map(([start, end, reason]) => ({
  source: original, source_sha256: sha(b), start_line: start, end_line: end, reason,
  lines: lines.slice(start - 1, end).map((text, i) => ({ line: start + i, text }))
}));
fs.writeFileSync(path.join(own, 'evidence/static-excerpts.json'), JSON.stringify({
  schema_version: 1, target_loading_or_execution: false, excerpts
}, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ preserved_static_excerpts: excerpts.length, exit_code: 0 }));
