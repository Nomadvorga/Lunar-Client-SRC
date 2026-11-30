const p = require('./proof.cjs');
const d = 'decompiled/roundtrip-candidates/';
const artifacts = p.json(d + 'apollo-public-v3/evidence/artifact-hashes.json');
const checks = artifacts.artifacts.map(a => {
  const actual = p.pin(a.path, 'sealed-v3-artifact-before-new-use');
  if (actual.sha256 !== a.sha256 || actual.size !== a.bytes) throw Error('historical seal mismatch ' + a.path);
  return { path: a.path, sha256: actual.sha256, size: actual.size, verified_against_saved_inventory: true };
});
p.write(p.scope + '/evidence/historical-seal-check.json', { checked_utc: p.now(), source_inventory: d + 'apollo-public-v3/evidence/artifact-hashes.json', checks });
const v4 = p.json(d + 'apollo-public-v4/evidence/source-dispositions.json');
console.log('v4 root keys: ' + Object.keys(v4).join(', '));
const trialDir = d + 'apollo-public-v3/evidence/trials/raw-values/';
for (const name of ['trial.json', 'report.json', 'manifest.json', 'compiler.args']) {
  console.log(name + ':\n' + p.read(trialDir + name).toString());
}
console.log('read old v5 API result:\n' + p.read(d + 'apollo-api-v5/RESULT.md').toString());
console.log('read old v5 options result:\n' + p.read(d + 'apollo-options-v5/RESULT.md').toString());
