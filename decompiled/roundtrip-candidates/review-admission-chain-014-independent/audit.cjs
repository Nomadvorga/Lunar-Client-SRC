'use strict';
// Read-only reconstruction of admission ledgers, identities, counts and document links.
// Deliberately does not re-audit compiler/oracle/archive/runtime candidate proof.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const {execFileSync} = require('node:child_process');
const root = path.resolve(__dirname, '../../..');
const output = path.join(__dirname, 'report.json');
assert(!fs.existsSync(output), 'Refusing to overwrite an existing report');
const pins = new Map();
function read(rel) {
  const abs = path.resolve(root, rel);
  const data = fs.readFileSync(abs);
  const key = path.relative(root, abs).split(path.sep).join('/');
  pins.set(key, {path: key, bytes: data.length,
    sha256: crypto.createHash('sha256').update(data).digest('hex')});
  return data;
}
function sha(rel) { return crypto.createHash('sha256').update(read(rel)).digest('hex'); }
function json(rel) { return JSON.parse(read(rel).toString('utf8').replace(/^\uFEFF/, '')); }
function arrayOfClasses(obj, label) {
  for (const key of ['classes', 'accepted', 'entries', 'rows'])
    if (Array.isArray(obj[key])) return {key, rows: obj[key]};
  throw new Error(`${label}: no class array`);
}
function normalizedClass(row) {
  assert(row && typeof row.entry === 'string' && row.entry.endsWith('.class'), 'Invalid class entry');
  const raw = row.pipeline || row.classification;
  const classification = raw === 'ordinary' || /^ordinary(?:[-:]|$)/.test(raw) ? 'ordinary' :
    raw === 'adapted' || /adapted/i.test(raw) ? 'adapted' : null;
  assert(classification, `Invalid classification on ${row.entry}: ${raw}`);
  return {entry: row.entry, classification};
}
function tally(rows) {
  let ordinary = 0, adapted = 0;
  for (const row of rows) normalizedClass(row).classification === 'ordinary' ? ordinary++ : adapted++;
  return {ordinary, adapted, union: rows.length};
}
function tallySet(set) {
  let ordinary = 0, adapted = 0;
  for (const kind of set.values()) kind === 'ordinary' ? ordinary++ : adapted++;
  return {ordinary, adapted, union: set.size};
}
function sameCounts(actual, expected, label) {
  assert.deepEqual(actual, {ordinary: expected.ordinary, adapted: expected.adapted, union: expected.union}, label);
  assert.equal(actual.ordinary + actual.adapted, actual.union, `${label}: partition`);
}
function add(set, rows, label) {
  for (const row of rows) {
    const item = normalizedClass(row);
    assert(!set.has(item.entry), `Duplicate identity ${item.entry} at ${label}`);
    set.set(item.entry, item.classification);
  }
}
function sourceUnits(manifest, fallback) {
  const value = manifest.new_complete_source_units ?? manifest.completeSourceUnits ??
    manifest.complete_source_units ?? manifest.sourceUnits ?? manifest.source_units ?? fallback;
  return Array.isArray(value) ? value.length : value;
}

const v9dir = 'decompiled/roundtrip-candidates/coordinator-admissions-v9';
const v9names = ['admissions.json', ...Array.from({length: 7}, (_, i) => `admissions-${String(i + 2).padStart(3, '0')}.json`)];
const v9 = v9names.map(name => ({name, path: `${v9dir}/${name}`, doc: json(`${v9dir}/${name}`)}));
const finalV9 = v9[v9.length - 1].doc;
const baselinePath = finalV9.baseline.path;
assert.equal(baselinePath, 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json');
const baselineDigest = sha(baselinePath);
for (const item of v9) {
  assert.equal(item.doc.baseline.path, baselinePath, `${item.name}: baseline path`);
  assert.equal(item.doc.baseline.sha256, baselineDigest, `${item.name}: baseline digest`);
}
const baseline = json(baselinePath);
assert(Array.isArray(baseline.classes));
const baselineSet = new Map();
add(baselineSet, baseline.classes, 'v8 baseline');
sameCounts(tallySet(baselineSet), {ordinary: 279, adapted: 223, union: 502}, 'v8 baseline');

const v9Stages = [];
for (let i = 0; i < v9.length; i++) {
  const item = v9[i];
  if (i) {
    const prior = v9[i - 1];
    assert.equal(item.doc.previous_admission_ledger.path, prior.path, `${item.name}: predecessor path`);
    assert.equal(item.doc.previous_admission_ledger.sha256, sha(prior.path), `${item.name}: predecessor digest`);
  }
  const state = new Map(baselineSet);
  for (const contribution of item.doc.contributions) {
    const manifest = json(contribution.path);
    const {rows} = arrayOfClasses(manifest, contribution.scope);
    const increment = tally(rows);
    assert.deepEqual([increment.ordinary, increment.adapted, increment.union],
      [contribution.new_ordinary, contribution.new_adapted, contribution.new_ordinary + contribution.new_adapted],
      `${item.name}/${contribution.scope}: increment`);
    assert.equal(sourceUnits(manifest, contribution.complete_source_units), contribution.complete_source_units,
      `${item.name}/${contribution.scope}: complete source units`);
    add(state, rows, `${item.name}/${contribution.scope}`);
  }
  const observed = tallySet(state);
  sameCounts(observed, item.doc.current, `${item.name}: cumulative totals`);
  if (i) {
    const previous = v9[i - 1].doc;
    const previousScopes = previous.contributions.map(x => `${x.scope}\0${x.path}`);
    assert.deepEqual(item.doc.contributions.slice(0, previousScopes.length).map(x => `${x.scope}\0${x.path}`),
      previousScopes, `${item.name}: append-only contribution prefix`);
    const newlyAdded = item.doc.contributions.slice(previousScopes.length);
    const delta = newlyAdded.reduce((acc, x) => ({ordinary: acc.ordinary + x.new_ordinary,
      adapted: acc.adapted + x.new_adapted}), {ordinary: 0, adapted: 0});
    assert.equal(item.doc.current.ordinary - previous.current.ordinary, delta.ordinary, `${item.name}: ordinary delta`);
    assert.equal(item.doc.current.adapted - previous.current.adapted, delta.adapted, `${item.name}: adapted delta`);
  }
  v9Stages.push({ledger: item.path, counts: observed, contributions: item.doc.contributions.length});
}
assert.deepEqual(finalV9.current, {ordinary: 286, adapted: 312, union: 598});
const currentSet = new Map(baselineSet);
for (const c of finalV9.contributions) {
  const m = json(c.path);
  add(currentSet, arrayOfClasses(m, c.scope).rows, `v9 final/${c.scope}`);
}
sameCounts(tallySet(currentSet), finalV9.current, 'v9 final identities');

const v10dir = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const v10Stages = [];
let predecessor = `${v9dir === '' ? '' : v9dir.replace('coordinator-admissions-v10', 'coordinator-admissions-v9')}/admissions-008.json`;
for (let i = 1; i <= 14; i++) {
  const ledgerPath = `${v10dir}/admissions-${String(i).padStart(3, '0')}.json`;
  const ledger = json(ledgerPath);
  assert.equal(ledger.previous.path, predecessor, `${ledgerPath}: predecessor path`);
  assert.equal(ledger.previous.sha256, sha(predecessor), `${ledgerPath}: predecessor digest`);
  if (ledger.previous.bytes !== undefined) assert.equal(ledger.previous.bytes, read(predecessor).length, `${ledgerPath}: predecessor bytes`);
  sameCounts(tallySet(currentSet), ledger.previous, `${ledgerPath}: declared previous totals`);
  const contributionBytes = read(ledger.contribution.path);
  assert.equal(crypto.createHash('sha256').update(contributionBytes).digest('hex'), ledger.contribution.sha256,
    `${ledgerPath}: contribution digest`);
  const manifest = JSON.parse(contributionBytes.toString('utf8').replace(/^\uFEFF/, ''));
  const {key, rows} = arrayOfClasses(manifest, ledger.contribution.scope);
  const increment = tally(rows);
  assert.deepEqual([increment.ordinary, increment.adapted, increment.union],
    [ledger.contribution.new_ordinary, ledger.contribution.new_adapted, ledger.contribution.new_union],
    `${ledgerPath}: contribution counts`);
  assert.equal(sourceUnits(manifest, ledger.contribution.complete_source_units), ledger.contribution.complete_source_units,
    `${ledgerPath}: complete source units`);
  assert.deepEqual(ledger.contribution.duplicate_identities || [], [], `${ledgerPath}: recorded duplicates`);
  add(currentSet, rows, `${ledgerPath}/${ledger.contribution.scope}`);
  const observed = tallySet(currentSet);
  sameCounts(observed, ledger.current, `${ledgerPath}: cumulative totals`);
  if (ledger.coordinator_checks.disjoint_union !== undefined)
    assert.equal(ledger.coordinator_checks.disjoint_union, true, `${ledgerPath}: disjointness claim`);
  v10Stages.push({ledger: ledgerPath, scope: ledger.contribution.scope, field: key,
    increment, complete_source_units: ledger.contribution.complete_source_units, current: observed});
  predecessor = ledgerPath;
}
const current = tallySet(currentSet);
assert.deepEqual(current, {ordinary: 314, adapted: 321, union: 635});
assert.equal(currentSet.size, 635);

const proposalPath = 'decompiled/roundtrip-candidates/render-resource-v10/accepted-classes.json';
const proposal = json(proposalPath);
assert.equal(proposal.status, 'PROPOSED_PENDING_INDEPENDENT_COORDINATOR_REVIEW');
assert.equal(proposal.baseline, 598);
assert.equal(proposal.classes, 17);
assert.equal(proposal.source_units, 17);
assert(Array.isArray(proposal.rows));
assert.equal(proposal.rows.length, 17);
const proposedSeen = new Set(), proposedCounts = {ordinary: 0, adapted: 0};
const proposalDuplicates = [], overlaps = [];
for (const row of proposal.rows) {
  const item = normalizedClass(row);
  assert.equal(`${row.owner}.class`, item.entry, `owner/entry binding: ${item.entry}`);
  if (proposedSeen.has(item.entry)) proposalDuplicates.push(item.entry);
  proposedSeen.add(item.entry);
  proposedCounts[item.classification]++;
  if (currentSet.has(item.entry)) overlaps.push(item.entry);
}
assert.deepEqual(proposedCounts, {ordinary: 12, adapted: 5});

const docPath = 'fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md';
const docText = read(docPath).toString('utf8');
assert(/635 classes: 314 ordinary and 321 adapted/.test(docText), 'Latest published counts absent/mismatched');
const link = docText.match(/\[fourteenth coordinator admission\]\(([^)]+admissions-014\.json)\)/);
assert(link, 'Latest admission link absent');
const linkedPath = path.posix.normalize(path.posix.join(path.posix.dirname(docPath), link[1]));
assert.equal(linkedPath, `${v10dir}/admissions-014.json`, 'Latest admission link target');
assert.equal(json(linkedPath).current.union, current.union, 'Linked ledger count');

const recorderPath = `${v10dir}/record-reviewed.cjs`;
const recorder = read(recorderPath).toString('utf8');
const requestedHead = '4f7825da203155b8722bead776df770f8d4566c9';
const pinnedRecorderBytes = execFileSync('git', ['show', `${requestedHead}:${recorderPath}`], {cwd: root});
const pinnedRecorderSha = crypto.createHash('sha256').update(pinnedRecorderBytes).digest('hex');
pins.set(`git:${requestedHead}:${recorderPath}`, {path: `git:${requestedHead}:${recorderPath}`,
  bytes: pinnedRecorderBytes.length, sha256: pinnedRecorderSha});
const pinnedRecorder = pinnedRecorderBytes.toString('utf8');
const pinnedSupportsRows = /Array\.isArray\(a\.rows\)/.test(pinnedRecorder);
assert.equal(pinnedSupportsRows, false);
const rowHelperPath = `${v10dir}/admission-rows.cjs`;
const rowHelper = read(rowHelperPath).toString('utf8');
assert(/'rows'/.test(rowHelper), 'Current shared parser does not include rows[]');
const currentSupportsRows = /admissionRows\(accepted\)/.test(recorder) && /admission-rows\.cjs/.test(recorder);
assert.equal(currentSupportsRows, true);
assert.equal(Array.isArray(proposal.classes), false);
assert.equal(Array.isArray(proposal.accepted), false);
assert.equal(Array.isArray(proposal.entries), false);

const head = execFileSync('git', ['rev-parse', 'HEAD'], {cwd: root, encoding: 'utf8'}).trim();
execFileSync('git', ['merge-base', '--is-ancestor', requestedHead, head], {cwd: root});
const auditScript = path.relative(root, __filename).split(path.sep).join('/');
const scriptBytes = fs.readFileSync(__filename);
const report = {
  schema: 'independent-admission-chain-audit-v1',
  status: overlaps.length || proposalDuplicates.length ? 'FINDINGS' : 'PASS_STRUCTURAL_ADMISSION_CHAIN_AND_DISJOINTNESS',
  requested_published_head: requestedHead,
  working_tree_head_at_audit: head,
  scope: 'Read-only cumulative ledger/count/identity/pin/document audit. Candidate compiler, strict-report, archive and runtime proof not re-audited.',
  current: {...current, main_jar_class_entries: 17432},
  v8_baseline: {path: baselinePath, sha256: baselineDigest, counts: {ordinary: 279, adapted: 223, union: 502}},
  v9_cumulative_ledgers: v9Stages,
  v10_cumulative_ledgers: v10Stages,
  proposed_render_resource_v10: {path: proposalPath, declared_rows: proposal.classes,
    counts: {ordinary: proposedCounts.ordinary, adapted: proposedCounts.adapted, union: proposal.rows.length},
    duplicate_proposed_identities: proposalDuplicates, overlap_with_current_635: overlaps,
    would_be_total_if_added_disjointly: overlaps.length ? null : current.union + proposal.rows.length},
  documentation: {path: docPath, counts_match: true, latest_link_text: link[0], link_target: linkedPath},
  recorder_schema: {path: recorderPath, pinned_requested_head_sha256: pinnedRecorderSha,
    supported_at_requested_head: pinnedSupportsRows, current_worktree_supports_rows: currentSupportsRows,
    current_helper_path: rowHelperPath,
    conclusion: 'At the requested 4f7825d snapshot rows[] was unsupported (numeric classes and no top-level accepted[]/entries[]). The later worktree commit 8afe909 adds admission-rows.cjs with rows[] support; this resolves the parser incompatibility in the current tree.'},
  integrity: {assertions_passed: true, pinned_input_count: pins.size,
    pinned_inputs: [...pins.values()].sort((a, b) => a.path.localeCompare(b.path))},
  audit_script: {path: auditScript, bytes: scriptBytes.length,
    sha256: crypto.createHash('sha256').update(scriptBytes).digest('hex')},
  limitations: ['Structural counts and disjoint identities do not establish runtime behavior, source-text completeness, runtime/source equivalence, or full-client readiness.',
    'No candidate compiler, strict oracle/report, archive membership, or runtime proof was repeated.']
};
fs.writeFileSync(output, JSON.stringify(report, null, 2) + '\n', {flag: 'wx'});
console.log(JSON.stringify({status: report.status, current, proposed: report.proposed_render_resource_v10.counts,
  duplicates: proposalDuplicates.length, overlaps: overlaps.length, pinned_inputs: pins.size,
  report: path.relative(root, output).split(path.sep).join('/')}));
