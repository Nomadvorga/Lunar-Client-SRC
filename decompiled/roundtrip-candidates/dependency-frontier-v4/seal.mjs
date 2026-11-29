// Final write for this worker. After it succeeds, all subsequent activity must be read-only.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
const own = 'decompiled/roundtrip-candidates/dependency-frontier-v4';
const inventory = `${own}/FINAL-SHA256.json`;
const doc = 'fabric-mod/docs/deobfuscation/roundtrip/dependency-frontier-v4.md';
const tool = 'fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java';
const build = 'fabric-mod/build/deobfuscation/roundtrip-agent-dependency-frontier-v4';
const base = `${own}/evidence/measured-01`;
const read = p => JSON.parse(fs.readFileSync(p, 'utf8'));
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
if (fs.existsSync(inventory)) throw new Error('already sealed; do not write again');
const protectedInputs = new Map();
function protect(p) {
  if (sha(p.path) !== p.sha256) throw new Error(`input changed before seal: ${p.path}`);
  const old = protectedInputs.get(p.path);
  if (old && old.sha256 !== p.sha256) throw new Error(`conflicting protected hash: ${p.path}`);
  protectedInputs.set(p.path, { path: p.path, sha256: p.sha256, bytes: fs.statSync(p.path).size });
}
for (const p of read(`${base}/manifest.json`).inputs) protect(p);
for (const p of read(`${own}/selection.json`).root_provenance) protect(p);
for (const n of read(`${base}/source-origin-paths.json`).owners) for (const p of n.additional_raw_source_origins) protect(p);
const original = read(`${own}/selection.json`).original_jar_sha256;
if (sha('lunar-original.jar') !== original) throw new Error('original SHA changed');
for (const n of ['compile', 'tests', 'selected']) {
  const r = read(`${base}/${n}.exit.json`);
  if (r.exit !== 0) throw new Error(`unaccepted receipt: ${n}`);
  for (const [p, hash] of Object.entries(r.outputs)) if (sha(p) !== hash) throw new Error(`completed output changed: ${p}`);
}
for (const [p, hash] of Object.entries(read(`${base}/run-inputs.json`).sources)) if (sha(p) !== hash) throw new Error(`measured source drift: ${p}`);
const selected = read(`${base}/selected-summary.json`);
if (selected.real_graph_invocations !== 1 || selected.expanded_original_classes !== 40 || selected.self_test_passed !== 27 || selected.readback_passed !== 50) throw new Error('measurement summary drift');
const all = [];
function walk(p) {
  if (fs.lstatSync(p).isSymbolicLink()) throw new Error(`redirected output: ${p}`);
  if (fs.statSync(p).isDirectory()) for (const n of fs.readdirSync(p).sort()) walk(`${p}/${n}`);
  else if (p !== inventory) all.push(p.replaceAll('\\', '/'));
}
for (const p of [tool, doc, own, build]) walk(p);
all.sort();
const result = { schema: 'dependency-frontier-final-sha256-inventory-v4', excludes_only_inventory_itself: inventory,
  scope: [tool, doc, `${own}/**`, `${build}/**`],
  selected_run: 'measured-01', real_graph_invocations: 1, original_jar_sha256: original,
  runtime_proven: false, whole_client_proven: false, closure_proven: false,
  files: all.map(p => ({ path: p, bytes: fs.statSync(p).size, sha256: sha(p) })),
  protected_readonly_inputs: [...protectedInputs.values()].sort((a, b) => a.path < b.path ? -1 : a.path > b.path ? 1 : 0) };
fs.writeFileSync(inventory, JSON.stringify(result, null, 2) + '\n', { flag: 'wx' });
// Read back the seal and all inventoried bytes. No writes follow this statement.
const sealed = read(inventory);
for (const f of sealed.files) if (sha(f.path) !== f.sha256) throw new Error(`sealed file changed: ${f.path}`);
console.log(JSON.stringify({ seal_path: inventory, seal_sha256: sha(inventory), inventoried_files: sealed.files.length,
  protected_inputs: sealed.protected_readonly_inputs.length, original_sha256: original, writing_stopped: true }, null, 2));
