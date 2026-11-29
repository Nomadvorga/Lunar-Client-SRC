// Offline reproduction and receipt recovery. Run from workspace root with node.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { spawnSync } from 'node:child_process';

const root = process.cwd();
const own = 'decompiled/roundtrip-candidates/dependency-frontier-v4';
const buildBase = 'fabric-mod/build/deobfuscation/roundtrip-agent-dependency-frontier-v4';
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const json = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const write = (p, v) => fs.writeFileSync(p, typeof v === 'string' ? v : JSON.stringify(v, null, 2) + '\n', { flag: 'wx' });
const args = process.argv.slice(2);
if (args.length !== 2 || args[0] !== '--run' || !/^[a-z0-9-]+$/.test(args[1])) throw new Error('usage: node .../run.mjs --run NEW_LABEL (completed commands are recovered, never replayed)');
const run = args[1], build = `${buildBase}/${run}`, evidence = `${own}/evidence/${run}`;
fs.mkdirSync(build, { recursive: true }); fs.mkdirSync(evidence, { recursive: true });
const tool = 'fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java';
const parser = 'fabric-mod/tools/deobfuscation/BytecodeIndex.java';
const sourceHash = { [tool]: sha(tool), [parser]: sha(parser), [`${own}/run.mjs`]: sha(`${own}/run.mjs`) };
const lock = `${evidence}/run-inputs.json`;
if (fs.existsSync(lock)) {
  const old = json(lock);
  if (JSON.stringify(old.sources) !== JSON.stringify(sourceHash)) throw new Error('source changed since receipt; use a new run label');
} else write(lock, { schema: 'dependency-frontier-run-lock-v4', sources: sourceHash, original_sha256: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' });

function command(name, exe, argv) {
  const start = `${evidence}/${name}.start.json`, done = `${evidence}/${name}.exit.json`;
  if (fs.existsSync(done)) {
    const r = json(done);
    if (r.exit !== 0) throw new Error(`completed failure ${name}; inspect receipts, use a new label after correction`);
    for (const [p, hash] of Object.entries(r.outputs)) if (!fs.existsSync(p) || sha(p) !== hash) throw new Error(`completed receipt output changed: ${p}`);
    console.log(`RECOVERED ${name}; not reexecuted`); return;
  }
  if (fs.existsSync(start)) throw new Error(`UNKNOWN INTERRUPTED ${name}; do not repeat. Inspect existing process/output and finalize a receipt first.`);
  write(start, { exe, argv, cwd: root, source_hashes: sourceHash });
  const p = spawnSync(exe, argv, { cwd: root, encoding: 'utf8', maxBuffer: 32 * 1024 * 1024, windowsHide: true });
  write(`${evidence}/${name}.stdout.txt`, p.stdout || ''); write(`${evidence}/${name}.stderr.txt`, p.stderr || '');
  const outputs = {};
  if (name === 'compile' && p.status === 0) for (const f of fs.readdirSync(`${build}/tool-classes`).sort()) if (f.endsWith('.class')) outputs[`${build}/tool-classes/${f}`] = sha(`${build}/tool-classes/${f}`);
  if (name === 'tests' && p.status === 0) outputs[`${build}/tests/tests.json`] = sha(`${build}/tests/tests.json`);
  if (name === 'selected' && p.status === 0) for (const f of ['report.json', 'barriers.json', 'manifest.json', 'manifest.sha256']) outputs[`${build}/selected/${f}`] = sha(`${build}/selected/${f}`);
  write(done, { exit: p.status, error: p.error?.message || null, outputs });
  if (p.status !== 0) throw new Error(`${name} failed: ${p.stderr || p.error || p.status}`);
  console.log(`${name}: ${p.stdout.trim()}`);
}

const spec = json(`${own}/selection.json`);
for (const p of spec.evidence.files) if (sha(p.path) !== p.sha256) throw new Error(`immutable evidence pin mismatch: ${p.path}`);
for (const p of spec.dependencies) if (sha(p.path) !== p.sha256) throw new Error(`supplied dependency pin mismatch: ${p.path}`);
for (const p of spec.root_provenance) if (sha(p.path) !== p.sha256) throw new Error(`root provenance pin mismatch: ${p.path}`);
if (sha('lunar-original.jar') !== spec.original_jar_sha256) throw new Error('original JAR SHA mismatch');
const roots = spec.roots.map(r => r.owner).sort().join('\n') + '\n';
if (!fs.existsSync(`${evidence}/roots.txt`)) write(`${evidence}/roots.txt`, roots);
if (fs.readFileSync(`${evidence}/roots.txt`, 'utf8') !== roots) throw new Error('root receipt drift');
if (!fs.existsSync(`${evidence}/evidence-pins.json`)) write(`${evidence}/evidence-pins.json`, spec.evidence);
if (JSON.stringify(json(`${evidence}/evidence-pins.json`)) !== JSON.stringify(spec.evidence)) throw new Error('pin receipt drift');
fs.mkdirSync(`${build}/tool-classes`, { recursive: true });
command('compile', 'javac', ['-encoding', 'UTF-8', '-d', `${build}/tool-classes`, parser, tool]);
command('tests', 'java', ['-Xmx768m', '-cp', `${build}/tool-classes`, 'RecoveryDependencyFrontier', '--self-test', '--out', `${build}/tests`]);
const cli = ['-Xmx1g', '-cp', `${build}/tool-classes`, 'RecoveryDependencyFrontier', '--jar', 'lunar-original.jar', '--expect-jar-sha', spec.original_jar_sha256,
  '--roots', `${evidence}/roots.txt`, '--max-depth', String(spec.max_depth), '--max-classes', String(spec.max_classes), '--edge-kinds', spec.edge_kinds.join(','),
  '--evidence', `${evidence}/evidence-pins.json`, '--out', `${build}/selected`];
for (const dep of spec.dependencies) cli.push('--dep', dep.path);
for (const src of spec.source_roots) cli.push('--source-root', src);
command('selected', 'java', cli);
for (const f of ['report.json', 'barriers.json', 'manifest.json', 'manifest.sha256']) {
  const dest = `${evidence}/${f}`, input = `${build}/selected/${f}`;
  if (fs.existsSync(dest)) { if (sha(dest) !== sha(input)) throw new Error(`durable artifact differs: ${f}`); }
  else fs.copyFileSync(input, dest, fs.constants.COPYFILE_EXCL);
}
if (!fs.existsSync(`${evidence}/tests.json`)) fs.copyFileSync(`${build}/tests/tests.json`, `${evidence}/tests.json`, fs.constants.COPYFILE_EXCL);
// Independent readback: bounds, root identity, proof separation, exact barriers, and input preservation.
const report = json(`${evidence}/report.json`), barriers = json(`${evidence}/barriers.json`);
const checks = [];
function check(name, ok) { if (!ok) throw new Error(`readback failed: ${name}`); checks.push({ name, passed: true }); }
check('expanded_class_budget', report.expanded_classes <= spec.max_classes && report.expanded_classes <= 200);
check('root_identity', JSON.stringify(report.roots) === JSON.stringify(spec.roots.map(r => r.owner).sort()));
check('every_root_expanded', report.roots.every(o => report.nodes.some(n => n.owner === o && n.expanded && n.depth === 0)));
check('runtime_and_closure_false', Object.values(report.claims).every(v => v === false));
check('manifest_digest', report.manifest_sha256 === sha(`${evidence}/manifest.json`) && barriers.manifest_sha256 === report.manifest_sha256);
check('fps_and_config_adapted', spec.roots.filter(r => ['fps', 'config'].includes(r.role)).every(r => report.nodes.some(n => n.owner === r.owner && n.recovery === 'adapted' && !n.observations.some(o => o.pipeline === 'plain' && o.status === 'MATCH' && o.original_hash_verified))));
check('lifecycle_and_event_plain_preserved', spec.roots.filter(r => ['lifecycle', 'events'].includes(r.role)).every(r => report.nodes.some(n => n.owner === r.owner && n.recovery === 'matchedplain')));
check('reflection_does_not_expand_by_itself', report.nodes.filter(n => n.depth === null).every(n => !n.expanded));
check('missing_barrier_has_typed_witness', barriers.barriers.filter(b => b.resolution === 'MISSING').every(b => b.typed_witness?.length >= 2 && !b.incoming_kinds.includes('reflectionstring')));
check('original_unchanged', sha('lunar-original.jar') === spec.original_jar_sha256);
check('readonly_parser_unchanged', sha(parser) === sourceHash[parser]);
for (const p of json(`${evidence}/manifest.json`).inputs) check(`input_preserved:${p.role}:${p.path}`, sha(p.path) === p.sha256);
const verification = { schema: 'dependency-frontier-readback-v4', passed: checks.length, checks };
if (!fs.existsSync(`${evidence}/readback.json`)) write(`${evidence}/readback.json`, verification);
console.log(JSON.stringify({ run, expanded: report.expanded_classes, owners: report.nodes.length, edges: report.edges.length, barriers: barriers.barriers.length, counts: report.status_counts, readback_passed: checks.length }, null, 2));
