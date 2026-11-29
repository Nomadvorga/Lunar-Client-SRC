const fs = require('node:fs');
const crypto = require('node:crypto');
const path = require('node:path');
const directory = path.resolve('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle');
const indexPath = path.join(directory, 'supplement-index.json');
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const priorBytes = fs.readFileSync(indexPath);
const index = JSON.parse(priorBytes);
if (index.schema !== 'recovery-evidence-supplement-v1' || index.files.some(x => x.path || !x.saved)) throw new Error('Unexpected pre-correction schema');
for (const file of index.files) {
  if (sha(fs.readFileSync(path.join(directory, file.saved))) !== file.sha256) throw new Error('Artifact drift');
  file.path = file.saved;
}
const scriptName = 'repair-supplement-schema.cjs';
const script = fs.readFileSync(__filename);
const receiptName = 'supplement-schema-correction.json';
const receipt = Buffer.from(JSON.stringify({
  schema: 'recovery-evidence-schema-correction-v1',
  prior_index_sha256: sha(priorBytes),
  correction: 'Add path equal to existing saved name for compatibility with the unchanged snapshot verifier; artifact bytes and measurements unchanged.',
  source_compilation_repeated: false, oracle_execution_repeated: false
}, null, 2) + '\n');
for (const [name, bytes] of [[scriptName, script], [receiptName, receipt]]) {
  fs.writeFileSync(path.join(directory, name), bytes, { flag: 'wx' });
  index.files.push({ path: name, saved: name, sha256: sha(bytes), source: 'coordinator schema correction' });
}
index.schema_correction = { receipt: receiptName, prior_index_sha256: sha(priorBytes) };
fs.writeFileSync(indexPath, JSON.stringify(index, null, 2) + '\n');
console.log(JSON.stringify({ status: 'INDEX_PATH_SCHEMA_CORRECTED', files: index.files.length, artifact_measurements_changed: false }));
