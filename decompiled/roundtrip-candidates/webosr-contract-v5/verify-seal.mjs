// Read-only final verification. It never invokes capture, audit, a compiler,
// transformation, oracle or target code, and never writes a file.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';
const own = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(own, '../../..');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const need = (b, s) => { if (!b) throw Error(s); };
const json = p => JSON.parse(fs.readFileSync(path.join(own, p)));
const walk = p => fs.readdirSync(p, { withFileTypes: true }).flatMap(d => d.isDirectory()
  ? walk(path.join(p, d.name)) : [path.join(p, d.name)]);
const relative = p => path.relative(root, p).replaceAll('\\', '/');
const manifest = json('inventory.json');
need(manifest.files.length === manifest.file_count, 'INVENTORY_COUNT');
const expected = [...walk(own).filter(p => path.basename(p) !== 'inventory.json'),
  path.join(root, 'fabric-mod/docs/deobfuscation/roundtrip/webosr-contract-v5.md')]
  .map(relative).sort();
need(JSON.stringify(expected) === JSON.stringify(manifest.files.map(f => f.path).sort()), 'OWNED_FILE_COVERAGE');
for (const f of manifest.files) {
  const b = fs.readFileSync(path.join(root, f.path));
  need(b.length === f.bytes && sha(b) === f.sha256, 'ARTIFACT_HASH:' + f.path);
}
const protection = json('protected-hashes.json');
need(protection.all_unchanged && protection.inputs.length === 35, 'PROTECTED_SCOPE');
for (const r of protection.inputs) {
  const h = sha(fs.readFileSync(path.join(root, r.path)));
  need(r.unchanged && h === r.sha256 && h === r.after_sha256, 'PROTECTED_HASH:' + r.path);
}
const report = json('evidence/audit-result.json'), controls = json('evidence/controls.json');
need(report.contract_checks.length === 15 && report.contract_checks.every(r => r.status === 'PASS'), 'CONTRACT_RESULTS');
need(controls.positive === 3 && controls.negative === 12 && controls.controls.length === 15
  && controls.controls.every(r => r.passed && r.expected === r.observed), 'CONTROLS');
need(sha(fs.readFileSync(path.join(own, 'audit.mjs'))) === report.audit_source_sha256, 'MEASURED_AUDIT_IDENTITY');
const sources = json('evidence/source-backing.json').sources;
need(sources.length === 8, 'SOURCE_COUNT');
for (const r of sources) need(sha(fs.readFileSync(path.join(root, r.preserved_path))) === r.compiler_input_sha256
  && sha(fs.readFileSync(path.join(root, r.selected_source))) === r.compiler_input_sha256, 'SOURCE_BACKING');
const strict = json('evidence/saved-strict-report.json');
need(strict.selected === 37 && strict.results.length === 37 && strict.matched === 35
  && strict.unresolved === 2 && strict.mismatched === 0 && !strict.selected_scope_matches, 'HISTORICAL_SCOPE');
need(JSON.stringify(strict.results.filter(r => r.status !== 'MATCH')) === JSON.stringify(json('evidence/unresolved.json').saved_strict_complete_nonmatches), 'COMPLETE_FAILURES');
const witnesses = json('evidence/bytecode-witnesses.json'), calls = json('evidence/exact-call-witnesses.json');
need(witnesses.selected_methods === 42 && witnesses.methods.length === 42 && witnesses.owners === 8, 'WITNESS_SCOPE');
need(calls.calls.length === 153 && calls.calls.filter(c => c.evidence_kind === 'exact_java_instruction').length === 144
  && calls.calls.filter(c => c.evidence_kind === 'exact_bootstrap_callsite_not_native_callback_witness').length === 9
  && calls.native_to_java_callback_execution_witnesses.length === 0, 'CALL_WITNESS_KINDS');
const excerpts = json('evidence/static-excerpts.json').excerpts;
for (const e of excerpts) {
  const b = fs.readFileSync(path.join(root, e.source));
  need(sha(b) === e.source_sha256, 'EXCERPT_SOURCE_HASH');
  const lines = b.toString('utf8').split(/\r?\n/);
  need(e.lines.length === e.end_line - e.start_line + 1 && e.lines.every(l => lines[l.line - 1] === l.text), 'EXCERPT_LINE_BACKING');
}
need(!walk(own).some(p => /\.(class|jar|dll)$/i.test(p)), 'UNEXPECTED_BINARY_ARTIFACT');
console.log(JSON.stringify({ status: 'SEALED_ARTIFACTS_VERIFIED', exit_code: 0,
  inventoried_files: manifest.file_count, protected_unchanged: protection.inputs.length,
  contract_checks: 15, positive_controls: 3, negative_controls: 12,
  selected_methods: 42, ordinary_invocation_sites: 144, bootstrap_sites: 9,
  new_ordinary_matches: [], new_adapted_matches: [], new_main_jar_matches: [],
  inventory_sha256: sha(fs.readFileSync(path.join(own, 'inventory.json'))) }));
