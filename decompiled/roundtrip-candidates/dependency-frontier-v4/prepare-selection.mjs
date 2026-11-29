// Freeze exact preexisting evidence and actual owner selections; no input writes.
import fs from 'node:fs';
import crypto from 'node:crypto';
const own = 'decompiled/roundtrip-candidates/dependency-frontier-v4';
const read = p => JSON.parse(fs.readFileSync(p, 'utf8'));
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const pin = (role, path) => ({ role, path, bytes: fs.statSync(path).size, sha256: sha(path) });
const checkpoint = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-third-cycle';
const frame = 'decompiled/roundtrip-candidates/frame-liveness/evidence';
const indexPath = `${frame}/final-result.json`, index = read(indexPath);
const resumePath = index.f3.current_safety_and_byte_identity_evidence;
const resume = read(resumePath);
const strictPath = resume.strict_reports.find(r => r.kind === 'original-to-pruned').path.replaceAll('\\', '/');
const relativeStrict = strictPath.slice(strictPath.indexOf('decompiled/'));
const evidence = { schema: 'dependency-frontier-evidence-pins-v4', files: [
  pin('plain-ledger', `${checkpoint}/cumulative-ledger.json`), pin('frame-index', indexPath),
  pin('adapted-handoffs', index.handoffs.evidence), pin('f3-resume', resumePath), pin('f3-strict', relativeStrict),
] };
const batches = [ ['lifecycle', 'lifecycle'], ['lifecycle-v2', 'lifecycle'], ['events-v2', 'events'], ['events-v2-dynamic-marker', 'events'], ['fps-v2', 'fps'], ['config-v3', 'config'] ];
const roots = [], root_provenance = [], source_roots = ['decompiled=decompiled/original-full'];
for (const [batch, role] of batches) {
  const p = `fabric-mod/tools/deobfuscation/roundtrip-batches/${batch}.json`, m = read(p);
  root_provenance.push(pin('root-batch-manifest', p));
  source_roots.push(`candidate=${m.sourceRoot}`);
  for (const source of m.sources) roots.push({ role, owner: source.replace(/\.java$/, ''), source_path: `${m.sourceRoot}/${source}`, batch_manifest: p });
}
if (roots.length !== 13 || new Set(roots.map(r => r.owner)).size !== roots.length) throw new Error('unexpected exact owner selection');
const dependencies = [
  'fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar',
  'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar',
  'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar',
].map(p => pin('real-supplied-jar', p));
const selection = { schema: 'dependency-frontier-selection-v4', original_jar_sha256: index.original_jar_sha256,
  max_depth: 1, max_classes: 64, edge_kinds: ['inheritance','interfaces','descriptor','annotation','methodcode','bootstrap','metadata','reflectionstring'],
  scope: '13 exact FPS/config/lifecycle/event owners; one depth-1 ORIGINAL BFS, <=64 expanded classes; JDK and real supplied JARs are leaves. No runtime or whole-client claim.',
  roots, root_provenance, dependencies, source_roots: [...new Set(source_roots)].sort(), evidence };
fs.writeFileSync(`${own}/selection.json`, JSON.stringify(selection, null, 2) + '\n', { flag: 'wx' });
console.log(JSON.stringify({ roots: roots.length, evidence_files: evidence.files.length, dependencies: dependencies.length, sha256: sha(`${own}/selection.json`) }));
