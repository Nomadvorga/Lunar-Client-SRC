'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = process.cwd();
const task = 'decompiled/agent30-wave4/03-common-protocol';
const target = s => typeof s === 'string' && /^com\/lunarclient\/(?:common|apollo\/common)\//.test(s) && s.endsWith('.class');
const owner = s => s.replace(/\.class$/, '').replace(/\$.*$/, '');
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
function walkObj(value, where, out, omit = new Set()) {
  if (Array.isArray(value)) { value.forEach((x, i) => walkObj(x, `${where}/${i}`, out, omit)); return; }
  if (value && typeof value === 'object') {
    for (const [k, v] of Object.entries(value)) if (!omit.has(k)) walkObj(v, `${where}/${k}`, out, omit);
    return;
  }
  if (target(value)) out.push({entry: value, owner: owner(value), pointer: where});
}
function jsonFiles(dir) {
  const out = [];
  function walk(d) {
    for (const e of fs.readdirSync(d, {withFileTypes: true})) {
      const p = path.join(d, e.name);
      if (e.isDirectory()) {
        if (/^(payload|objects|pins|archives|build|original-classes|classes|node_modules|\.git)$/i.test(e.name)) continue;
        walk(p);
      } else if (e.name.endsWith('.json') && fs.statSync(p).size <= 12 * 1024 * 1024) out.push(p);
    }
  }
  walk(dir); return out;
}
const chain = [], manifests = [], admitted = new Map();
let p = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';
const seen = new Set();
while (p && !seen.has(p)) {
  seen.add(p);
  const bytes = fs.readFileSync(p), admission = JSON.parse(bytes.toString('utf8'));
  chain.push({path: p, bytes: bytes.length, sha256: sha(bytes), admission});
  if (admission.contribution?.path) {
    const c = admission.contribution, b = fs.readFileSync(c.path), m = JSON.parse(b.toString('utf8'));
    const rows = Array.isArray(m.classes) ? m.classes : Array.isArray(m.accepted) ? m.accepted : Array.isArray(m.entries) ? m.entries : Array.isArray(m.rows) ? m.rows : [];
    const targeted = [];
    for (const row of rows) {
      const id = row?.entry || row?.identity || row?.class;
      if (!target(id)) continue;
      targeted.push({entry: id, owner: owner(id), pipeline: row.pipeline || row.classification || null});
      admitted.set(id, row.pipeline || row.classification || null);
    }
    manifests.push({admission: p, path: c.path, expectedSha256: c.sha256 || null, actualSha256: sha(b), hashMatches: !c.sha256 || c.sha256 === sha(b), expectedBytes: c.bytes ?? null, actualBytes: b.length, rows: rows.length, targeted});
  }
  p = admission.previous?.path || null;
}
const chainForward = chain.slice().reverse();
function rowsOf(manifest) {
  for (const key of ['classes', 'accepted', 'entries', 'rows']) {
    if (Array.isArray(manifest[key]) && manifest[key].some(x => x && typeof x === 'object' && (x.entry || x.identity || x.class))) return manifest[key];
  }
  return [];
}
function pipelineOf(row) {
  const value = row.pipeline || row.classification || row.provenance_kind || '';
  if (/^ordinary(?:$|-)/i.test(value)) return 'ordinary';
  if (/^adapted(?:$|-)/i.test(value)) return 'adapted';
  return null;
}
function entryOf(row) { return row?.entry || row?.identity || row?.class || null; }
const v9Head = chainForward[0]?.admission;
const v8Path = v9Head?.baseline?.path || 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const v8Bytes = fs.readFileSync(v8Path), v8 = JSON.parse(v8Bytes.toString('utf8'));
if (v9Head?.baseline?.sha256 && sha(v8Bytes) !== v9Head.baseline.sha256) throw new Error('v9 frozen baseline hash mismatch');
const identities = new Map();
const baselineRows = rowsOf(v8);
for (const row of baselineRows) {
  const entry = entryOf(row), pipeline = pipelineOf(row);
  if (!entry || !pipeline || identities.has(entry)) throw new Error('Invalid or duplicate cycle-index-v8 class identity');
  identities.set(entry, pipeline);
}
const calcCounts = () => {
  const values = [...identities.values()];
  return {ordinary: values.filter(x => x === 'ordinary').length, adapted: values.filter(x => x === 'adapted').length, union: identities.size};
};
const reconstruction = [{path:v8Path,sha256:sha(v8Bytes),counts:calcCounts(),declared:v8.summary}];
if (JSON.stringify(calcCounts()) !== JSON.stringify({ordinary:279,adapted:223,union:502})) throw new Error('Unexpected cycle-index-v8 baseline totals');
function addManifest(admissionPath, contribution) {
  const b = fs.readFileSync(contribution.path), m = JSON.parse(b.toString('utf8'));
  if (contribution.sha256 && sha(b) !== contribution.sha256) throw new Error('Contribution hash mismatch: ' + contribution.path);
  if (contribution.bytes != null && b.length !== contribution.bytes) throw new Error('Contribution byte count mismatch: ' + contribution.path);
  const rows = rowsOf(m), added = {ordinary:0,adapted:0,union:0}, targeted = [];
  for (const row of rows) {
    const entry = entryOf(row), pipeline = pipelineOf(row);
    if (!entry) continue;
    if (!pipeline) throw new Error(`Missing pipeline for admitted entry ${entry} in ${contribution.path}`);
    if (identities.has(entry)) throw new Error(`Duplicate admitted class identity ${entry} in ${contribution.path}`);
    identities.set(entry,pipeline);
    added[pipeline]++; added.union++;
    if (target(entry)) targeted.push(entry);
  }
  const expected = {
    ordinary: contribution.new_ordinary ?? contribution.ordinary ?? null,
    adapted: contribution.new_adapted ?? contribution.adapted ?? null,
    union: contribution.new_union ?? contribution.union ?? null
  };
  for (const key of ['ordinary','adapted','union']) if (expected[key] != null && expected[key] !== added[key]) throw new Error(`Contribution count mismatch ${key} at ${contribution.path}: expected ${expected[key]}, found ${added[key]}`);
  return {admission:admissionPath,path:contribution.path,sha256:sha(b),added,targeted,totals:calcCounts()};
}
for (const c of v9Head.contributions || []) reconstruction.push(addManifest(chainForward[0].path,c));
if (JSON.stringify(calcCounts()) !== JSON.stringify(v9Head.current)) throw new Error('v9 admissions-008 reconstructed totals differ');
for (const h of chainForward.slice(1)) {
  if (h.path.endsWith('coordinator-admissions-v9/admissions-008.json')) continue;
  const a=h.admission;
  if (a.contribution) reconstruction.push(addManifest(h.path,a.contribution));
  if (a.current && JSON.stringify(calcCounts()) !== JSON.stringify(a.current)) throw new Error('Admission totals mismatch: ' + h.path);
}
if (JSON.stringify(calcCounts()) !== JSON.stringify(chain[0].admission.current)) throw new Error('Head-021 reconstructed totals differ');
const admittedTargetEntries = [...identities.keys()].filter(target).sort();
// Candidate/disposition records: classify the package owner fields, not verifier
// universe lists, original-only lists, dependency selections or archive indexes.
const recordFiles = [];
for (const base of ['decompiled/roundtrip-candidates', 'decompiled/agent45-wave2', 'decompiled/agent45-wave3']) {
  for (const f of jsonFiles(base)) {
    if (f.includes('coordinator-admissions-v10')) continue;
    let m; try { m = JSON.parse(fs.readFileSync(f, 'utf8')); } catch { continue; }
    const isStrictReport = /strict/i.test(f) || m.tool === 'RecoveredClassVerifier' || Array.isArray(m.results) && typeof m.selected === 'number' && Array.isArray(m.original_only);
    if (isStrictReport) continue;
    const refs = [];
    // Only fields that describe selected/owned/class/source-unit candidates;
    // do not interpret dependency, archive, supplier or verifier context as work.
    const ownKeys = new Set(['owner','source_owner','sourceOwner','sourceOwnerRoot','reserved_owner','reserved_root','root','unit','entry','identity','class']);
    function scan(v, where, key = '') {
      if (Array.isArray(v)) { v.forEach((x, i) => scan(x, `${where}/${i}`, key)); return; }
      if (!v || typeof v !== 'object') {
        if (ownKeys.has(key) && typeof v === 'string') {
          const cls = v.endsWith('.class') ? v : `${v}.class`;
          if (target(cls)) refs.push({value: v, pointer: where, key});
        }
        return;
      }
      for (const [k, x] of Object.entries(v)) scan(x, `${where}/${k}`, k);
    }
    scan(m, '');
    if (!refs.length) continue;
    const unique = [...new Map(refs.map(r => [r.value, r])).values()];
    recordFiles.push({path: f.replaceAll(path.sep, '/'), schema: m.schema || m.schema_version || null, status: m.status || null, owners: [...new Set(unique.map(r => owner(r.value.endsWith('.class') ? r.value : r.value + '.class')))], records: unique});
  }
}
const previousPrior = recordFiles.filter(r => /selection|accepted|candidate|proposal|disposition|result|final-proof|source-units/i.test(r.path));
const strictOnly = recordFiles.filter(r => /strict/i.test(r.path));
const out = {
  schema: 'task03-admission-audit-v2',
  baselinePath: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json',
  baselineSha256: chain[0]?.sha256,
  baseline: chain[0]?.admission.current || null,
  reconstructedAdmissions: reconstruction,
  chain: chain.map(x => ({path:x.path,bytes:x.bytes,sha256:x.sha256,previous:x.admission.previous||null,current:x.admission.current||null})),
  chainCompleteToV9Head: chain.some(x => x.path.endsWith('coordinator-admissions-v9/admissions-008.json')),
  chainHasCycle: !!p,
  manifests,
  manifestFailures: manifests.filter(x => !x.hashMatches || (x.expectedBytes != null && x.expectedBytes !== x.actualBytes)),
  admittedTargetIdentityCount: admittedTargetEntries.length,
  admittedTargetOwnerCount: new Set(admittedTargetEntries.map(owner)).size,
  admittedTargetEntries,
  packageOwnerRecords: recordFiles,
  priorSelectionAndDispositionRecords: previousPrior,
  nonAuthoritativeStrictReportReferences: strictOnly,
  method: 'Admitted identities are read from each chained contribution classes/accepted/entries/rows record. Prior owner attempts are taken from explicit candidate/source-owner/disposition fields. Strict report original_only arrays, archived complete class universes, dependency selections and namespace suppliers are not treated as candidates.'
};
fs.writeFileSync(path.join(task, 'admission-audit.json'), JSON.stringify(out, null, 2) + '\n');
process.stdout.write(JSON.stringify({chain:chain.length,complete:out.chainCompleteToV9Head,cycle:out.chainHasCycle,manifestFailures:out.manifestFailures.length,admitted:admittedTargetEntries.length,admittedOwners:out.admittedTargetOwnerCount,ownerRecords:recordFiles.length},null,2)+'\n');
