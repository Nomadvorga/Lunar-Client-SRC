// Validate static analysis artifacts and emit an exact owned-file manifest.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';

const out = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(out, '../../..');
const readJson = name => JSON.parse(fs.readFileSync(path.join(out, name), 'utf8'));
const writeJson = (name, value) => fs.writeFileSync(path.join(out, name), JSON.stringify(value, null, 2) + '\n');
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const checks = [];
function check(name, condition, details) {
  checks.push({ name, passed: Boolean(condition), ...(details === undefined ? {} : { details }) });
}
async function hashFile(p) {
  const hash = crypto.createHash('sha256');
  for await (const data of fs.createReadStream(p)) hash.update(data);
  return hash.digest('hex');
}
const result = readJson('result.json'), measured = readJson('measurements.json'), supplemental = readJson('supplemental-measurements.json');
const ids = readJson('registry-id-bytecode.json'), normalized = readJson('registry-id-normalization.json');
check('Task remains unresolved without a fabricated native owner', result.task === 31 && result.status === 'COMPLETED_UNRESOLVED' && result.identity_status === 'UNMATCHED' && result.native_owner === null && result.new_registration_links === 0 && !result.new_identity_proof_obtained);
check('Registry counts agree across independent artifacts', ids.length === 107 && normalized.length === 107 && measured.registry_constructor_sites === 107 && supplemental.registry_ids_tested === 107 && result.measurements.registry_constructor_sites === 107);
check('Exact normalization has zero neu matches', normalized.every(r => /^[A-Z0-9]+(?:_[A-Z0-9]+)*$/.test(r.exact_literal_return) && r.normalized_id === r.exact_literal_return.toLowerCase().replaceAll('_', '-')) && normalized.filter(r => r.normalized_id === 'neu').length === 0 && supplemental.neu_normalized_matches === 0);
check('Remaining owner count and independent javap checks agree', normalized.filter(r => r.existing_module_id === null).length === 18 && supplemental.unlinked_getId_methods_independently_verified_by_javap === 18);
const commands = [...readJson('commands.json'), ...readJson('supplemental-commands.json')];
check('All 33 retained javap commands succeeded', commands.length === 33 && commands.every(r => r.status === 0));
check('Main-JAR external boundary remains explicit', readJson('external-boundary.json').length === 2 && readJson('external-boundary.json').every(r => !r.in_original_jar && !r.in_classes_index));
check('Baseline neu remains zero-construction UNMATCHED', readJson('baseline-neu-coverage.json').syntaxStatus === 'UNMATCHED' && readJson('baseline-neu-coverage.json').registryConstructorSites === '0');
for (const finding of result.findings) {
  check('Evidence paths exist: ' + finding.id, finding.evidence.every(name => {
    const p = path.resolve(out, name);
    return p.startsWith(out + path.sep) && fs.existsSync(p) && fs.statSync(p).isFile() && fs.statSync(p).size > 0;
  }));
}
const inputChecks = [];
for (const manifest of ['input-manifest.json', 'source-manifest.json', 'supplemental-manifest.json']) {
  for (const item of readJson(manifest)) {
    const p = path.resolve(root, item.path);
    const actual = await hashFile(p);
    inputChecks.push({ manifest, path: item.path, passed: actual === item.sha256 && fs.statSync(p).size === item.bytes });
  }
}
check('Retained input/source/evidence hashes match current files', inputChecks.every(r => r.passed), { files_checked: inputChecks.length, failures: inputChecks.filter(r => !r.passed) });
check('Original JAR hash agrees with report result', readJson('input-manifest.json').find(r => r.path === 'lunar-original.jar')?.sha256 === result.original_jar_sha256);
const report = fs.readFileSync(path.join(out, 'REPORT.md'), 'utf8');
check('Report states unresolved outcome and zero new identity proof', report.includes('COMPLETED_UNRESOLVED') && report.includes('No new proof of a native `neu` owner was obtained.'));
const validation = { status: checks.every(r => r.passed) ? 'PASS' : 'FAIL', checks, input_manifest_entries_checked: inputChecks.length, target_execution_performed: false };
writeJson('validation.json', validation);

function files(dir) {
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => entry.isDirectory() ? files(path.join(dir, entry.name)) : [path.join(dir, entry.name)]);
}
const ownedFiles = [...new Set([...files(out), path.join(out, 'artifact-manifest.json')])].sort();
const manifestFiles = [];
for (const p of ownedFiles) {
  if (p === path.join(out, 'artifact-manifest.json')) continue;
  if (p.toLowerCase().endsWith('.json')) JSON.parse(fs.readFileSync(p, 'utf8'));
  manifestFiles.push({ path: rel(p), bytes: fs.statSync(p).size, sha256: await hashFile(p) });
}
writeJson('artifact-manifest.json', {
  owned_directory: rel(out),
  scope: 'All files created by Task31 within its initially absent owned directory; no shared-file writes.',
  changed_files: ownedFiles.map(rel),
  files: manifestFiles,
  self_hash_excluded: 'artifact-manifest.json',
});
const manifest = readJson('artifact-manifest.json');
if (manifest.changed_files.length !== manifestFiles.length + 1 || !manifest.changed_files.every(p => p.startsWith(rel(out) + '/'))) throw new Error('Owned file manifest mismatch');
console.log(JSON.stringify({ status: validation.status, checks: checks.length, manifest_entries_checked: inputChecks.length, changed_files: manifest.changed_files.length, hashed_artifacts: manifestFiles.length, target_execution_performed: false }, null, 2));
if (validation.status !== 'PASS') process.exitCode = 1;
