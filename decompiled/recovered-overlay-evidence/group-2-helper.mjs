import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { spawnSync } from 'node:child_process';

const evidenceDir = 'decompiled/recovered-overlay-evidence';
const report = JSON.parse(fs.readFileSync('fabric-mod/docs/generated/native-module-traces.json', 'utf8'));
const assigned = report.sourceCoverage.filter(x => x.status === 'PARSED_WITH_ERRORS').map(x => x.source).sort().filter((_, i) => i % 4 === 2);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
if (assigned.length !== 12) throw new Error('Expected 12 assigned sources');
if (process.argv[2] === 'init') {
  for (const [i, source] of assigned.entries()) {
    const original = path.join('decompiled/render-complete/readable', source);
    const bytes = fs.readFileSync(original);
    const expected = report.sourceCoverage.find(x => x.source === source).sha256;
    if (sha(bytes) !== expected) throw new Error('Original SHA mismatch: ' + source);
    const target = path.join('decompiled/recovered-overlay', source);
    fs.mkdirSync(path.dirname(target), { recursive: true });
    if (fs.existsSync(target)) throw new Error('Overlay already exists: ' + source);
    fs.copyFileSync(original, target);
    const owner = source.replace(/\.java$/, '').replaceAll('/', '.');
    const result = spawnSync('javap', ['-c', '-p', '-s', '-classpath', 'lunar-original.jar', owner], { encoding: 'utf8', maxBuffer: 16 * 1024 * 1024 });
    if (result.status !== 0) throw new Error('javap failed: ' + source + '\n' + result.stderr);
    fs.writeFileSync(path.join(evidenceDir, `group-2-javap-${String(i).padStart(2, '0')}.txt`), result.stdout);
    console.log(JSON.stringify({ index: i, source, originalSha256: expected, javapLines: result.stdout.split('\n').length }));
  }
} else if (process.argv[2] === 'parse') {
  const result = spawnSync('java', ['--source', '25', path.join(evidenceDir, 'Group2ParseCheck.java'), ...assigned.map(s => path.join('decompiled/recovered-overlay', s))], { encoding: 'utf8', maxBuffer: 16 * 1024 * 1024 });
  if (result.status !== 0) throw new Error(result.stderr || result.stdout);
  const parsed = JSON.parse(result.stdout);
  fs.writeFileSync(path.join(evidenceDir, 'group-2-parse.json'), JSON.stringify(parsed, null, 2) + '\n');
  console.log(JSON.stringify(parsed, null, 2));
} else if (process.argv[2] === 'audit') {
  const parse = JSON.parse(fs.readFileSync(path.join(evidenceDir, 'group-2-parse.json'), 'utf8'));
  const evidencePath = path.join(evidenceDir, 'group-2.json');
  const evidence = fs.existsSync(evidencePath) ? JSON.parse(fs.readFileSync(evidencePath, 'utf8')) : null;
  let diffs = '';
  const results = assigned.map(source => {
    const original = path.join('decompiled/render-complete/readable', source);
    const recovered = path.join('decompiled/recovered-overlay', source);
    const originalSha256 = sha(fs.readFileSync(original));
    const recoveredSha256 = sha(fs.readFileSync(recovered));
    if (originalSha256 !== report.sourceCoverage.find(x => x.source === source).sha256) throw new Error('Original changed: ' + source);
    if (originalSha256 === recoveredSha256) throw new Error('Source not repaired: ' + source);
    const parsed = parse.files.find(x => x.source === source);
    if (parsed?.status !== 'PARSED' || parsed.errors.length) throw new Error('Parse failure: ' + source);
    const item = evidence?.files.find(x => x.source === source);
    if (evidence && (item?.originalSha256 !== originalSha256 || item?.recoveredSha256 !== recoveredSha256)) throw new Error('Evidence hash mismatch: ' + source);
    const diff = spawnSync('git', ['diff', '--no-index', '--ignore-space-at-eol', '--', original, recovered], { encoding: 'utf8', maxBuffer: 1024 * 1024 });
    if (diff.status !== 1) throw new Error('Expected a source diff: ' + source + '\n' + diff.stderr);
    diffs += diff.stdout;
    return { source, originalSha256, recoveredSha256, parseStatus: parsed.status };
  });
  fs.writeFileSync(path.join(evidenceDir, 'group-2-changes.diff'), diffs);
  console.log(JSON.stringify({ originalHashesUnchanged: true, parsePassed: results.length, evidenceHashesVerified: !!evidence, files: results }, null, 2));
} else {
  console.log(JSON.stringify(assigned.map((source, index) => ({ index, source, originalSha256: report.sourceCoverage.find(x => x.source === source).sha256, recoveredSha256: fs.existsSync(path.join('decompiled/recovered-overlay', source)) ? sha(fs.readFileSync(path.join('decompiled/recovered-overlay', source))) : null })), null, 2));
}
