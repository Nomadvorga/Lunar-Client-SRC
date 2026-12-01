const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const own = 'decompiled/agent45-wave2/12-event-support-recovery';
const build = 'fabric-mod/build/agent45-wave2/12-event-support-recovery';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const load = p => JSON.parse(fs.readFileSync(path.join(root, p), 'utf8'));
function check(ok, message) { if (!ok) throw Error(message); }
function list(dir) { return fs.readdirSync(path.join(root, dir), { withFileTypes: true }).flatMap(d => d.isDirectory() ? list(dir + '/' + d.name) : [dir + '/' + d.name]); }
const inv = load(own + '/inventory.json');
const actual = [...list(own), ...list(build)].filter(p => p !== own + '/inventory.json').sort();
check(JSON.stringify(actual) === JSON.stringify(inv.files.map(p => p.path).sort()), 'Output inventory completeness');
for (const p of inv.files) { const b = fs.readFileSync(path.join(root, p.path)); check(b.length === p.bytes && sha(b) === p.sha256, 'Output drift: ' + p.path); }
const inputs = load(own + '/evidence/input-pins.json');
for (const p of inputs) { const b = fs.readFileSync(path.join(root, p.path)); check(b.length === p.bytes && sha(b) === p.sha256, 'Input drift: ' + p.path); }
const result = load(own + '/result.json');
const accepted = load(own + '/accepted-classes.json');
const strict = load(own + '/evidence/h1-raw-strict-full.json');
const selected = load(own + '/evidence/selection.json');
const base = load(own + '/evidence/current-admitted-identities.json');
check(base.union === 663 && base.ordinary === 331 && base.adapted === 332, 'Admitted baseline');
check(new Set(base.classes.map(r => r.entry)).size === 663, 'Baseline duplicates');
check(base.classes.filter(r => r.pipeline === 'ordinary').length === 331 && base.classes.filter(r => r.pipeline === 'adapted').length === 332, 'Baseline pipeline totals');
check(!base.classes.some(r => r.entry === selected.entry), 'Candidate overlaps current admissions');
check(selected.originalClosure.length === 1 && selected.originalClosure[0] === selected.entry, 'Original owner closure');
const raw = list(build + '/h1-raw').filter(p => p.endsWith('.class'));
check(raw.length === 1 && raw[0] === build + '/h1-raw/' + selected.entry, 'Exact emitted closure');
check(accepted.classes.length === 1 && accepted.new_ordinary === 1 && accepted.new_adapted === 0, 'Candidate accounting');
check(accepted.classes[0].pipeline === 'ordinary' && accepted.classes[0].adapters.length === 0, 'Ordinary/no-adapter lineage');
check(strict.selected_scope_matches && strict.selected === 1 && strict.matched === 1 && strict.mismatched === 0 && strict.unresolved === 0 && strict.original_missing === 0, 'Full strict results');
check(strict.results[0].entry === selected.entry && strict.results[0].recompiled_sha256 === sha(fs.readFileSync(path.join(root, raw[0]))), 'Strict candidate hash');
check(result.accounting.newlyAdmittedIdentities === 0 && result.accounting.admittedTotalRemains === 663 && result.accounting.newDistinctCandidateIdentities === 1, 'No admission/recount claim');
check(selected.registrationRows.length === 2 && selected.registrationRows.every(r => r.class_value === selected.owner && r.invocation_proven === 'false' && r.activation_proven === 'false'), 'Static-only indexed event evidence');
check(fs.readFileSync(path.join(root, selected.sourcePath)).equals(fs.readFileSync(path.join(root, selected.compilerInput))), 'Unchanged source');
const compile = load(own + '/evidence/h1-compile-result.json');
check(compile.exitCode === 0 && compile.arguments.includes('-proc:none') && compile.arguments.includes('-implicit:none'), 'Compiler receipt');
check(!compile.arguments[compile.arguments.indexOf('-classpath') + 1].includes('lunar-original.jar'), 'Target excluded from compiler classpath');
check(load(own + '/evidence/commands.json').every(r => r.exitCode === 0 && !r.error), 'Command exits');
console.log(JSON.stringify({ status: 'PASS', readOnlyAudit: true, files: inv.files.length, unchangedConsumedInputs: inputs.length, completeOriginalAndEmittedClosure: 1, newOrdinaryCandidates: 1, newAdaptedCandidates: 0, strictMatched: strict.matched, admittedTotalRemains: 663, inventorySha256: sha(fs.readFileSync(path.join(root, own + '/inventory.json'))) }, null, 2));
