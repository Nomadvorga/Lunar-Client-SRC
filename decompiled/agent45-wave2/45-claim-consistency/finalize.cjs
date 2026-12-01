'use strict';

// Metadata-only final check after admission 017 appeared during validation.
// The initial audit and its two outputs are preserved without modification.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const owned = path.relative(root, __dirname).replaceAll('\\', '/');
const initial = name => path.join(__dirname, name);
const readJson = full => JSON.parse(fs.readFileSync(full, 'utf8'));
const evidence = readJson(initial('evidence.json'));
const result = readJson(initial('result.json'));
const baseRows = readJson(initial('admitted-identities.json'));
const commands = readJson(initial('commands.json'));
const report = fs.readFileSync(initial('REPORT.md'), 'utf8');
const pins = [];
let checks = 0;
function check(ok, label) {
  checks++;
  if (!ok) throw new Error(label);
}
function input(rel, expected) {
  const full = path.resolve(root, rel);
  check(full.startsWith(root + path.sep), 'Repository-only read');
  const bytes = fs.readFileSync(full);
  const pin = {path: rel, bytes: bytes.length,
    sha256: crypto.createHash('sha256').update(bytes).digest('hex')};
  if (expected?.bytes !== undefined) check(pin.bytes === expected.bytes, 'Byte size: ' + rel);
  if (expected?.sha256) check(pin.sha256 === expected.sha256, 'SHA-256: ' + rel);
  pins.push(pin);
  return bytes;
}
function totals(rows) {
  return {ordinary: rows.filter(x => x.pipeline === 'ordinary').length,
    adapted: rows.filter(x => x.pipeline === 'adapted').length, union: rows.length};
}
function sameTotals(actual, expected, label) {
  for (const key of ['ordinary', 'adapted', 'union'])
    check(actual[key] === expected[key], label + ': ' + key);
}
check(result.finding_count === 3 && result.findings.length === 3, 'Finding disposition');
check(evidence.assertions === 3671 && result.audit.assertions === 3671, 'Initial audit binding');
check(commands.commands.length >= 5 && commands.commands[4].exit_code === 1, 'Failed freshness check preserved');
for (const pin of evidence.inputs) input(pin.path, pin);
for (const group of evidence.excerpts) {
  const lines = fs.readFileSync(path.join(root, group.path), 'utf8').split(/\r?\n/);
  for (const row of group.lines) check(lines[row.line - 1] === row.text, 'Excerpt: ' + group.path + ':' + row.line);
}
sameTotals(totals(baseRows), evidence.recovery.current, 'Initial admitted set');
check(baseRows.length === 663, 'Initial observation is preserved at 663');
const rows = new Map(baseRows.map(row => [row.entry, row]));
check(rows.size === baseRows.length, 'Initial uniqueness');
const ledgerDir = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const ledgers = fs.readdirSync(path.join(root, ledgerDir))
  .filter(name => /^admissions-\d+\.json$/.test(name)).sort();
const authority = ledgerDir + '/' + ledgers.at(-1);
check(authority === result.findings[2].authority, 'Latest admission changed again; refresh report');
check(ledgers.at(-1) === 'admissions-017.json', 'Bounded refresh expects admission 017');
const admissionBytes = input(authority);
const admission = JSON.parse(admissionBytes.toString('utf8'));
check(admission.previous.path === evidence.recovery.latest_admission_at_observation, 'Exact predecessor');
input(admission.previous.path, admission.previous);
sameTotals(totals([...rows.values()]), admission.previous, 'Admission predecessor');
const manifest = JSON.parse(input(admission.contribution.path, admission.contribution).toString('utf8'));
check(Array.isArray(manifest.classes), 'Declared accepted classes array');
const additions = manifest.classes.map(row => ({entry: row.entry, pipeline: row.pipeline,
  authority: admission.contribution.path}));
sameTotals(totals(additions), {ordinary: admission.contribution.new_ordinary,
  adapted: admission.contribution.new_adapted, union: admission.contribution.new_union}, 'New contribution');
for (const row of additions) {
  check(typeof row.entry === 'string' && row.entry.endsWith('.class'), 'Class identity');
  check(row.pipeline === 'ordinary' || row.pipeline === 'adapted', 'Pipeline partition');
  check(!rows.has(row.entry), 'Disjoint admission: ' + row.entry);
  rows.set(row.entry, row);
}
const current = totals([...rows.values()]);
sameTotals(current, admission.current, 'Current admission');
sameTotals(current, result.findings[2].verified, 'Reported recovery count');
check(admission.main_jar_classes === 17432, 'Denominator');
const percent = current.union / admission.main_jar_classes * 100;
check(percent.toFixed(2) + '%' === result.findings[2].verified.display_percent, 'Displayed percentage');
const delta = {
  ordinary: evidence.recovery.new_since_v8.ordinary + additions.filter(x => x.pipeline === 'ordinary').length,
  adapted: evidence.recovery.new_since_v8.adapted + additions.filter(x => x.pipeline === 'adapted').length,
  union: evidence.recovery.new_since_v8.union + additions.length,
};
sameTotals(delta, result.findings[2].delta_since_v8, 'Delta since v8');
const fence = String.fromCharCode(96).repeat(3);
const diffs = [...report.matchAll(new RegExp(fence + 'diff\\r?\\n([\\s\\S]*?)' + fence, 'g'))];
const targets = ['fabric-mod/docs/deobfuscation/HUD-SCALE.md',
  'fabric-mod/docs/deobfuscation/TIME-CHANGER-IMPLEMENTATION.md', 'README.md',
  'fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md'];
check(diffs.length === targets.length, 'Four proposed diffs');
diffs.forEach((match, i) => {
  const lines = match[1].replace(/\r/g, '').replace(/\n$/, '').split('\n');
  check(lines.every(line => /^[ +\-]/.test(line)), 'Proposed diff syntax');
  const side = prefix => lines.filter(line => line[0] === ' ' || line[0] === prefix)
    .map(line => line.slice(1)).join('\n');
  const oldText = side('-');
  check(oldText !== side('+'), 'Proposal changes text');
  check(fs.readFileSync(path.join(root, targets[i]), 'utf8').replace(/\r/g, '').split(oldText).length === 2,
    'Unique current patch target: ' + targets[i]);
});
const outputPath = initial('final-validation.json');
check(!fs.existsSync(outputPath), 'Preserve earlier final checks');
const expectedNames = result.changed_files.map(rel => path.basename(rel)).sort();
const observedNames = fs.readdirSync(__dirname).concat('final-validation.json').sort();
check(JSON.stringify(expectedNames) === JSON.stringify(observedNames), 'Owned artifact inventory');
const final = {
  schema: 'agent45-claim-consistency-final-validation-v1',
  observed_at_utc: new Date().toISOString(), status: 'PASS', checks,
  invocation: 'node ' + owned + '/finalize.cjs',
  initial_observation: {evidence: owned + '/evidence.json', identities: owned + '/admitted-identities.json',
    ordinary: 331, adapted: 332, union: 663, preserved: true},
  recovery_refresh: {authority, previous: admission.previous, contribution: admission.contribution,
    additions, current, main_jar_classes: admission.main_jar_classes, percent,
    display_percent: percent.toFixed(2) + '%', new_since_v8: delta, duplicate_identities: 0,
    qualifications: admission.qualifications, whole_client_readiness: admission.whole_client_readiness},
  admission_excerpt: admissionBytes.toString('utf8').split(/\r?\n/)
    .map((text, i) => ({line: i + 1, text})).filter(row => row.line <= 21 || row.line >= 62),
  original_inputs_rechecked_unchanged: evidence.inputs.length,
  excerpt_groups_rechecked: evidence.excerpts.length, proposed_diffs_validated: diffs.length,
  pins, owned_artifacts: result.changed_files, target_execution: false, network: false,
  compiler_or_oracle_invocations: 0,
  qualification: 'Metadata/source/manifest checks only. Admission 017 references coordinator compiler/oracle work; this worker reran none of it. Initial audit artifacts remain historical observations at 663.',
};
fs.writeFileSync(outputPath, JSON.stringify(final, null, 2) + '\n', {flag: 'wx'});
const readBack = readJson(outputPath);
check(readBack.status === 'PASS' && readBack.recovery_refresh.current.union === current.union, 'Saved result readback');
console.log(JSON.stringify({status: readBack.status, checks: final.checks,
  final_artifact: owned + '/final-validation.json', current, percent: final.recovery_refresh.display_percent,
  original_inputs_rechecked_unchanged: final.original_inputs_rechecked_unchanged,
  proposed_diffs_validated: diffs.length, owned_artifacts: expectedNames.length}, null, 2));
