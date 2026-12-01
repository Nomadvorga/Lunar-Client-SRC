// Final owned-output readback and inventory, without compiling/running targets again.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const own = __dirname;
const root = path.resolve(own, '../../..');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const result = JSON.parse(fs.readFileSync(path.join(own, 'result.json'), 'utf8'));
const report = fs.readFileSync(path.join(own, 'REPORT.md'), 'utf8');
const validation = JSON.parse(fs.readFileSync(path.join(own, 'analysis/validation.json'), 'utf8'));
const strict = JSON.parse(fs.readFileSync(path.join(own, 'experiments/leaf-evidence/strict.json'), 'utf8'));
if (result.task !== 36 || !report.includes('SOURCE_RECOVERY_BLOCKED') || validation.status !== 'PASS') throw new Error('Publication readback failed');
if (strict.matched !== 0 || strict.mismatched !== 1 || strict.results[0].differences.length !== 3) throw new Error('Strict status drift');
if (fs.readFileSync(path.join(own, 'experiments/leaf-evidence/leaf-compile.stderr.txt'), 'utf8') !== '') throw new Error('Unexpected compiler diagnostic');
if (fs.readFileSync(path.join(own, 'experiments/leaf-evidence/leaf-compile.stdout.txt'), 'utf8') !== '') throw new Error('Unexpected compiler output');
const rows = [];
function walk(dir) {
  for (const f of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, f.name);
    if (f.isSymbolicLink()) throw new Error('Unexpected link');
    if (f.isDirectory()) walk(p);
    else if (!['inventory.json', 'publication-validation.json'].includes(path.relative(own, p))) {
      const b = fs.readFileSync(p);
      rows.push({ path: path.relative(root, p).replaceAll('\\', '/'), bytes: b.length, sha256: sha(b) });
    }
  }
}
walk(own);
rows.sort((a, b) => a.path.localeCompare(b.path));
const record = { schema: 'task36-owned-file-inventory-v1', ownedDirectory: path.relative(root, own).replaceAll('\\', '/'), excludes: ['inventory.json', 'publication-validation.json'], files: rows.length, bytes: rows.reduce((n, r) => n + r.bytes, 0), entries: rows };
fs.writeFileSync(path.join(own, 'inventory.json'), JSON.stringify(record, null, 2) + '\n', { flag: 'wx' });
const publication = { status: 'PASS', reportReadback: true, resultReadback: true, compilerDiagnosticsEmpty: true, strictMismatchPreserved: true, analysisValidation: validation.status, inventoriedFiles: rows.length, inventorySha256: sha(fs.readFileSync(path.join(own, 'inventory.json'))), targetExecutions: 0 };
fs.writeFileSync(path.join(own, 'publication-validation.json'), JSON.stringify(publication, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify(publication));
