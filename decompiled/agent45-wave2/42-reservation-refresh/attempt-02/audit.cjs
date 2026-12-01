'use strict';

// Final owned attempt: preserve attempt 1, normalize only observed inventory schemas,
// and independently recompute identity unions again. No compiler or target execution.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../../..');
const first = 'decompiled/agent45-wave2/42-reservation-refresh';
const owned = `${first}/attempt-02`;
const base = 'decompiled/roundtrip-candidates';
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const sorted = xs => [...xs].sort();
const abs = p => path.resolve(root, p.replace(/\\/g, '/'));
const rel = p => path.relative(root, abs(p)).replace(/\\/g, '/');
const owner = e => e.slice(0, -6).split('$')[0];
const pins = new Map();
const checks = [];
function check(label, actual, expected) {
  assert.deepEqual(actual, expected, label);
  checks.push({check: label, status: 'PASS'});
}
function pin(p, expectedSha, expectedLength) {
  p = rel(p);
  const b = fs.readFileSync(abs(p));
  const row = {path: p, bytes: b.length, sha256: hash(b)};
  if (pins.has(p)) check(`Input unchanged: ${p}`, row, pins.get(p));
  pins.set(p, row);
  if (expectedSha) check(`Input hash: ${p}`, row.sha256, expectedSha);
  if (expectedLength !== undefined) check(`Input byte length: ${p}`, row.bytes, expectedLength);
  return b;
}
function json(p, sha, bytes) {return JSON.parse(pin(p, sha, bytes).toString('utf8').replace(/^\uFEFF/, ''));}
function rows(d, label) {
  const result = new Map();
  for (const k of ['classes', 'entries', 'rows', 'accepted', 'ordinary', 'adapted', 'accepted_classes']) {
    if (!Array.isArray(d[k])) continue;
    for (const r of d[k]) {
      const entry = typeof r === 'string' ? r : r && r.entry;
      if (typeof entry !== 'string' || !entry.endsWith('.class')) continue;
      assert.match(entry, /^(?:[A-Za-z0-9_$-]+\/)*[A-Za-z0-9_$-]+\.class$/);
      const fields = typeof r === 'object' ? [r.pipeline, r.classification, k] : [k];
      const pipelines = new Set(fields.map(x => typeof x === 'string' && /^(ordinary|adapted)(?:-|$)/.exec(x)).filter(Boolean).map(x => x[1]));
      assert.equal(pipelines.size, 1, `${label}: exactly one known pipeline: ${entry}`);
      const pipeline = [...pipelines][0];
      if (result.has(entry)) check(`${label}: duplicate alias row: ${entry}`, r, result.get(entry).raw);
      else result.set(entry, {entry, pipeline, raw: r});
    }
  }
  return result;
}
function count(m) {
  const c = {ordinary: 0, adapted: 0, union: m.size};
  for (const row of m.values()) {assert(row.pipeline === 'ordinary' || row.pipeline === 'adapted'); c[row.pipeline]++;}
  return c;
}
function add(target, input, contribution, stage) {
  check(`${stage}: disjoint contribution ${contribution}`, [...input.keys()].filter(e => target.has(e)), []);
  for (const [entry, row] of input) target.set(entry, {entry, pipeline: row.pipeline, source_owner_root: owner(entry), contribution_manifest: contribution, admission_stage: stage});
}
function current(p) {const b = fs.readFileSync(abs(p)); return {path: rel(p), bytes: b.length, sha256: hash(b)};}
function write(name, data) {fs.writeFileSync(path.join(__dirname, name), JSON.stringify(data, null, 2) + '\n', {flag: 'wx'});}
function verify() {
  const inventory = JSON.parse(fs.readFileSync(path.join(__dirname, 'inventory.json'), 'utf8'));
  const found = fs.readdirSync(__dirname).filter(n => n !== 'inventory.json').map(n => `${owned}/${n}`).sort();
  assert.deepEqual(found, inventory.files.map(f => f.path).sort());
  for (const p of inventory.files) assert.deepEqual(current(p.path), p);
  const inputs = JSON.parse(fs.readFileSync(path.join(__dirname, 'input-hashes.json'), 'utf8'));
  for (const p of inputs.files) assert.deepEqual(current(p.path), p);
  for (const o of inputs.existence_observations) assert.equal(fs.existsSync(abs(o.path)), o.present, o.path);
  const s = JSON.parse(fs.readFileSync(path.join(__dirname, 'reserved-inputs-refreshed.json'), 'utf8'));
  const a = new Map(s.admitted_entries.map(r => [r.entry, r]));
  assert.equal(a.size, s.admitted_entries.length);
  assert.deepEqual(count(a), {ordinary: 331, adapted: 332, union: 663});
  assert.equal(s.unadmitted_proposal_entries.length, 9);
  for (const p of s.unadmitted_proposal_entries) assert(!a.has(p.entry));
  const reserved = new Set([...a.keys(), ...s.unadmitted_proposal_entries.map(r => r.entry)]);
  assert.equal(reserved.size, 672);
  assert.deepEqual(sorted(new Set([...reserved].map(owner))), s.reserved_source_owner_roots);
  const u = JSON.parse(fs.readFileSync(path.join(__dirname, 'unresolved-cases.json'), 'utf8'));
  assert.equal(u.manifest_binding_cases.length, 0);
  return {status: 'PASS', owned_files_verified: inventory.files.length, input_files_rehashed: inputs.files.length,
    existence_observations_verified: inputs.existence_observations.length,
    admitted: count(a), reserved: reserved.size, pending: 9, owner_roots: s.reserved_source_owner_roots.length,
    inventory: current(`${owned}/inventory.json`)};
}
if (process.argv.includes('--verify')) {console.log(JSON.stringify(verify(), null, 2)); process.exit(0);}
for (const n of ['REPORT.md', 'result.json', 'inventory.json']) assert(!fs.existsSync(path.join(__dirname, n)), `Existing attempt: ${n}`);
const started = new Date().toISOString();
pin(`${owned}/audit.cjs`);
const priorInventory = json(`${first}/inventory.json`);
// Preserve/check the exact original artifact list; the new attempt directory is
// intentionally additional and is not misrepresented as part of the old seal.
for (const p of priorInventory.files) pin(p.path, p.sha256, p.bytes);
const priorInputs = json(`${first}/input-hashes.json`);
for (const p of priorInputs.files) pin(p.path, p.sha256, p.bytes);
for (const o of priorInputs.existence_observations) check(`Existence remains stable: ${o.path}`, fs.existsSync(abs(o.path)), o.present);
const priorResult = json(`${first}/result.json`);
const priorIdentities = json(`${first}/admitted-identities.json`);
const candidateData = json(`${first}/candidate-comparison.json`);
const unresolved = json(`${first}/unresolved-cases.json`);
const comparison = json(`${first}/overlap-disjoint.json`);
const snapshot = json(`${first}/reserved-inputs-refreshed.json`);

const indexPath = `${base}/cycle-index-v8/class-index.json`;
const indexRows = rows(json(indexPath), indexPath);
check('Fresh sealed-index totals', count(indexRows), {ordinary: 279, adapted: 223, union: 502});
let previous = null;
let prefix = [];
let admitted;
const freshCheckpoints = [];
for (let n = 1; n <= 8; n++) {
  const lp = `${base}/coordinator-admissions-v9/${n === 1 ? 'admissions.json' : `admissions-${String(n).padStart(3, '0')}.json`}`;
  const d = json(lp);
  check(`${lp}: sealed baseline path`, d.baseline.path, indexPath);
  check(`${lp}: sealed baseline digest`, d.baseline.sha256, pins.get(indexPath).sha256);
  if (previous) {check(`${lp}: previous ledger`, d.previous_admission_ledger.path, previous); pin(previous, d.previous_admission_ledger.sha256);}
  check(`${lp}: cumulative prefix`, d.contributions.slice(0, prefix.length), prefix);
  admitted = new Map();
  add(admitted, indexRows, indexPath, 'sealed-cycle-index-v8');
  for (const c of d.contributions) {
    const rs = rows(json(c.path), c.path);
    check(`${lp}: contribution totals ${c.scope}`, count(rs), {ordinary: c.new_ordinary, adapted: c.new_adapted, union: c.new_ordinary + c.new_adapted});
    // Use the first admitting checkpoint, not a later cumulative checkpoint, as provenance.
    const firstStage = priorIdentities.classes.find(r => r.contribution_manifest === c.path)?.admission_stage || lp;
    add(admitted, rs, c.path, firstStage);
  }
  check(`${lp}: totals`, count(admitted), d.current);
  freshCheckpoints.push({ledger: pins.get(lp), current: count(admitted)});
  previous = lp;
  prefix = d.contributions;
}
check('Fresh v9 union', count(admitted), {ordinary: 286, adapted: 312, union: 598});
const v9Counts = count(admitted);
const v10Checkpoints = [];
for (let n = 1; n <= 16; n++) {
  const lp = `${base}/coordinator-admissions-v10/admissions-${String(n).padStart(3, '0')}.json`;
  const d = json(lp);
  check(`${lp}: prior path`, d.previous.path, previous);
  pin(previous, d.previous.sha256, d.previous.bytes);
  check(`${lp}: prior totals`, {ordinary: d.previous.ordinary, adapted: d.previous.adapted, union: d.previous.union}, count(admitted));
  const c = d.contribution;
  const rs = rows(json(c.path, c.sha256), c.path);
  check(`${lp}: contribution totals`, count(rs), {ordinary: c.new_ordinary, adapted: c.new_adapted, union: c.new_union});
  add(admitted, rs, c.path, lp);
  check(`${lp}: current totals`, count(admitted), d.current);
  v10Checkpoints.push({ledger: pins.get(lp), scope: c.scope, added: count(rs), current: count(admitted), prior_identity_overlap: 0});
  previous = lp;
}
check('Fresh final totals', count(admitted), {ordinary: 331, adapted: 332, union: 663});
check('Fresh identity/classification/provenance reconstruction equals first attempt', sorted(admitted.keys()), priorIdentities.classes.map(r => r.entry).sort());
for (const old of priorIdentities.classes) check(`Fresh admitted record ${old.entry}`, admitted.get(old.entry), old);

const resolvedSchemas = [];
for (const c of candidateData.candidates) {
  if (!c.manifest) continue;
  const data = json(c.manifest.path, c.manifest.sha256, c.manifest.bytes);
  check(`${c.scope}: same direct claim identities`, sorted(rows(data, c.manifest.path).keys()), c.entries);
  assert(c.inventory, `${c.scope}: missing inventory`);
  const inv = json(c.inventory.path, c.inventory.sha256, c.inventory.bytes);
  // These are observed document-specific schemas, not guessed recursive arrays.
  const fileKeys = ['files', 'rows', 'terminalPackageFiles', 'durable_files', 'artifacts'];
  const lists = fileKeys.filter(k => Array.isArray(inv[k]));
  const matching = lists.flatMap(k => inv[k].filter(r => r && typeof r.path === 'string' && abs(r.path).toLowerCase() === abs(c.manifest.path).toLowerCase()).map(row => ({key: k, row})));
  check(`${c.scope}: one manifest binding in observed file-list schema`, matching.length, 1);
  const {key, row} = matching[0];
  check(`${c.scope}: manifest seal hash`, row.sha256, c.manifest.sha256);
  check(`${c.scope}: manifest seal bytes`, row.bytes ?? row.length, c.manifest.bytes);
  if (c.manifest_inventory_binding.status !== 'MANIFEST_HASH_AND_LENGTH_MATCH') resolvedSchemas.push({scope: c.scope, previous_reader_status: c.manifest_inventory_binding.status, observed_array_key: key, status: 'MANIFEST_HASH_AND_LENGTH_MATCH'});
  c.manifest_inventory_binding = {status: 'MANIFEST_HASH_AND_LENGTH_MATCH', inventory: c.inventory.path, array_key: key, recorded_sha256: row.sha256, current_sha256: c.manifest.sha256,
    qualification: 'Only this manifest row was reconciled. No full candidate seal audit or compiler/oracle replay.'};
}
check('Four initial reader schema limitations resolved', resolvedSchemas.length, 4);
candidateData.summary.binding_unresolved_scopes = 0;
candidateData.previous_reader_limitations_resolved = resolvedSchemas;
candidateData.qualification = 'Final attempt supersedes only first-attempt inventory-schema limitations. All existing candidate manifests match their terminal inventory hash/length rows; full seal audits remain outside task42.';
unresolved.manifest_binding_cases = [];
unresolved.previous_parser_limitations_resolved = resolvedSchemas;
comparison.candidate_classification = candidateData.summary;

const pending = snapshot.unadmitted_proposal_entries;
const admittedSet = new Set(admitted.keys());
const reserved = new Set([...admittedSet, ...pending.map(r => r.entry)]);
check('Exact refreshed reservations', reserved.size, 672);
check('Exact pending disjointness', pending.filter(r => admittedSet.has(r.entry)), []);
check('Exact pending root disjointness', pending.filter(r => [...admittedSet].some(e => owner(e) === owner(r.entry))), []);
const expectedRoots = sorted(new Set([...reserved].map(owner)));
check('Exact refreshed owner roots', expectedRoots, snapshot.reserved_source_owner_roots);
check('Exact refreshed owner-root count', expectedRoots.length, 524);
check('Unresolved API identities unchanged', pending.map(r => r.entry).sort(), unresolved.pending_api.entries.slice().sort());
const currentNode = {path: process.execPath, version: process.version, sha256: hash(fs.readFileSync(process.execPath))};
check('Same Node executable', currentNode.sha256, priorInputs.node.sha256);
for (const p of [...pins.values()]) check(`Final input rehash: ${p.path}`, current(p.path), p);
for (const o of priorInputs.existence_observations) check(`Final existence recheck: ${o.path}`, fs.existsSync(abs(o.path)), o.present);
const files = [...pins.values()].sort((a, b) => a.path.localeCompare(b.path));
const completed = new Date().toISOString();
const baseline = {...count(admitted), whole_client_readiness: 'UNKNOWN'};
snapshot.schema = 'task42-owned-refreshed-owner-reservations-v2';
snapshot.generated_at = completed;
snapshot.admitted_entries = [...admitted.values()].sort((a, b) => a.entry.localeCompare(b.entry));
snapshot.pinned_inputs = files;
snapshot.unresolved_cases = `${owned}/unresolved-cases.json`;
snapshot.supersedes = `${first}/reserved-inputs-refreshed.json`;
snapshot.qualification = 'Final owned evidence only. All 663 admissions plus the nine still-reserved API claims are excluded, including whole owner/nested closures. No shared changes, admission or reservation release. Nine missing terminal identity manifests remain explicit; unfinished assignments are not available by inference.';

write('admitted-identities.json', {schema: 'task42-final-admitted-identities-v1', baseline, v9_baseline: v9Counts, v9_checkpoints: freshCheckpoints, v10_checkpoints: v10Checkpoints, classes: snapshot.admitted_entries});
write('reserved-inputs-refreshed.json', snapshot);
write('overlap-disjoint.json', comparison);
write('candidate-comparison.json', candidateData);
write('unresolved-cases.json', unresolved);
write('input-hashes.json', {schema: 'task42-final-input-hashes-v1', algorithm: 'SHA-256', files, existence_observations: priorInputs.existence_observations,
  node: currentNode, rechecked_unchanged: true, provenance: 'All first-attempt external input pins and original artifact pins were revalidated before use. Original artifacts remain unchanged; this additional attempt is separately inventoried.',
  qualification: 'Current hash observations do not establish historical first-read protection or proof of execution.'});
const names = ['audit.cjs', 'REPORT.md', 'result.json', 'inventory.json', 'admitted-identities.json', 'reserved-inputs-refreshed.json', 'overlap-disjoint.json', 'candidate-comparison.json', 'unresolved-cases.json', 'input-hashes.json'];
const result = {schema: 'task42-final-reservation-refresh-result-v2', task: 42, status: 'PASS_REFRESH_COMPLETE_NINE_API_RESERVED_NO_ADMISSIONS',
  owned_directory: owned, supersedes: `${first}/result.json`, started_at: started, completed_at: completed,
  baseline, v9_baseline: v9Counts, admissions_001_through_016_reconstructed: true, ordinary_adapted_disjoint: true, admitted_contribution_overlap: 0,
  stale_snapshot: {admitted: 622, pending: 43, reserved_entries: 665, owner_roots: 517},
  refreshed_snapshot: {admitted: 663, pending: 9, reserved_entries: 672, owner_roots: 524},
  overlaps: {stale_reserved_intersect_current_admitted: 656, stale_reserved_only_pending: 9, current_admitted_only_outside_stale_reservations: 7,
    stale_proposals_consumed_by_existing_admissions: 34, current_api_identity_overlap: 0, current_api_owner_overlap: 0},
  candidate_summary: candidateData.summary, unresolved: {api_scope: 'apollo-api-v10', api_classes: 9, api_source_owners: 5,
    missing_terminal_identity_manifests: unresolved.missing_terminal_handoffs.map(r => r.scope), manifest_binding_cases: 0,
    raw_stage_blocker: 'Saved independent API audit: nine durable raw entries disagree with compiler-output inventory. Task43 repair/task44 seal audit remain authoritative; not rerun here.'},
  previous_schema_reader_limitations_resolved: resolvedSchemas,
  validation: {status: 'PASS', assertions: checks.length, inputs_rechecked: files.length, existence_observations: priorInputs.existence_observations.length,
    checks, final_owned_artifacts: 'Complete inventory/hash verification runs before successful generator exit. Separate --verify command confirms final read-back.'},
  new_proof: 'Independently reconstructed admitted identities/classifications and append-only links a second time; exact proposal/reservation differences; all existing candidate-manifest hashes/lengths reconciled across observed inventory schemas.',
  new_recovered_classes: 0, admissions: 0, reservation_releases: 0,
  execution_boundaries: {compilers: 0, java_or_javap: 0, verifier_execution: 0, adapters: 0, target_execution: 0, network: 0, nested_agents: 0, git_operations: 0, shared_edits: 0, task43_or_task44_tree_reads: 0},
  exact_changed_files: names.map(n => `${owned}/${n}`).sort(), earlier_owned_artifacts: priorInventory.files.map(p => p.path).concat(`${first}/inventory.json`),
  commands: priorResult.commands.concat([
    {command: `node ${first}/audit.cjs`, exit: 0, actual_result: 'OWNED_REFRESH_WRITTEN_AND_VERIFIED; 1336 checks, 152 input hashes, 140 presence checks.'},
    {command: `node ${first}/audit.cjs --verify`, exit: 0, actual_result: 'PASS; original artifacts and input hashes verified before this new subdirectory existed.'},
    {command: 'PowerShell here-string | node', exit: 0, purpose: 'Inspect four inventory schemas; observed terminalPackageFiles, durable_files and artifacts file-list keys.'},
    {command: `node ${owned}/audit.cjs`, expected_exit: 0, purpose: 'Final corrected inventory-schema accounting and independent identity reconstruction.'},
    {command: `node ${owned}/audit.cjs --verify`, expected_exit: 0, purpose: 'Separate final read-only output/input verification; tool result confirms completion.'}
  ]),
  qualification: 'First-attempt files and hashes remain unchanged; its four schema-reader limitations are superseded here. Root tree now includes this separately owned attempt, so use this attempt --verify for current completeness.',
  limitations: ['No full candidate seal audit; only candidate-manifest membership/hash/length binding.', 'Missing or empty direct identity manifests do not expose all active/attempted owner reservations.',
    'No source-text identity, runtime/JVM verification, standalone full-client build or whole-client readiness established.'],
  next_action: 'Coordinator reviews the final owned snapshot. Keep the five API owners/nine entries reserved until tasks43/44 resolve raw evidence and coordinator consumes/releases them. Recheck pins before source selection.'};
write('result.json', result);
const positives = candidateData.candidates.filter(c => c.direct_class_rows).map(c => `| ${c.scope} | ${c.direct_class_rows} | ${c.admitted_overlap_count} | ${c.disjoint_unadmitted_count} |`).join('\n');
const apiList = pending.map(r => `- \`${r.entry}\``).join('\n');
const missingList = unresolved.missing_terminal_handoffs.map(c => `- \`${c.scope}\`: ${c.saved_status || c.case}.`).join('\n');
const report = `# Task 42 — final owned reservation refresh\n\n` +
  `**PASS. Current admitted baseline: 663 identities, 331 ordinary and 332 adapted.** This task adds no recovery identities, admissions or reservation releases. Final refreshed reservation union: **672 exact identities across 524 source-owner roots**, comprising the 663 admissions and nine pending API claims. Whole-client readiness remains UNKNOWN.\n\n` +
  `This final attempt supersedes the first attempt's four inventory-schema reader limitations. The original files are retained unchanged. Their identity counts were correct; the initial reader recognized only files/rows arrays, while four inventories use terminalPackageFiles, durable_files or artifacts. All 29 existing candidate identity manifests now have one matching terminal-inventory hash/length row. No full candidate seal audit was performed. Use this attempt's files and verification command for the final handoff.\n\n` +
  `## Independently reconstructed admissions\n\n` +
  `The cycle-index-v8 sealed baseline is 502 identities (279 ordinary, 223 adapted). All eight cumulative v9 checkpoints were reconstructed, verifying baseline digests, previous-ledger links, append-only prefixes and disjoint contribution totals, to the v9 baseline of 598 (286 ordinary, 312 adapted). V10 admissions 001–016 were then reconstructed from their exact SHA-256-bound manifests, checking every prior ledger/count and contribution/current count. These add 65 identities: 45 ordinary and 20 adapted. Every contribution is disjoint from prior admissions; ordinary and adapted sets are disjoint. The second fresh reconstruction agrees with every first-attempt identity, classification and admission provenance record.\n\n` +
  `The eleven events-payload-v10 identities are all admitted by admission 016, not pending additions. The historical apollo-api-v9 zero-admission block is separate from the nine pending classes in apollo-api-v10.\n\n` +
  `| Set comparison | Count |\n| --- | ---: |\n| Stale admitted baseline at admission 008 | 622 |\n| Current admitted baseline at admission 016 | 663 |\n| New admissions since stale baseline | 41 |\n| Stale proposal reservations now admitted | 34 |\n| Stale proposal reservations still unadmitted | 9 |\n| Stale exact reserved set | 665 |\n| Stale reservations intersect current admissions | 656 |\n| Current admissions absent from stale reservations | 7 |\n| Refreshed exact reservation set | 672 |\n| Stale / refreshed owner roots | 517 / 524 |\n| API proposal overlap with admitted identities / owner roots | 0 / 0 |\n\n` +
  `All stale reservations are retained. The 34 consumed proposal reservations are apollo-runtime-v10 one, client-values-v10 five, render-resource-v10 seventeen and events-payload-v10 eleven. Seven admitted identities were outside the stale reservation union: network-protocol-v11-retry four, input-controls-extensions-v11-retry one, render-resource-extensions-v11-retry one and client-values-extensions-v11-retry one. Exact overlap/difference and owner-root lists are in overlap-disjoint.json. The old snapshot's 46 original pins showed no drift.\n\n` +
  `## Remaining candidate accounting\n\n| Scope with positive claims | Claims | Admitted overlap | Disjoint/unadmitted |\n| --- | ---: | ---: | ---: |\n${positives}\n\n` +
  `A bounded review covered 38 v10/v11 candidate scopes: 13 positive manifests, 16 zero-claim manifests and nine missing identity manifests. Twelve positive scopes are entirely admitted; only apollo-api-v10 retains positive unadmitted claims. Saved worker PENDING labels do not override later coordinator admission records. Attempted, emitted and expected closure arrays were not treated as candidate admissions. All 29 existing manifests match their inventory binding, including the four corrected schema observations.\n\n` +
  `## Exact unresolved API cases\n\n` +
  `The five reserved source owners under com/lunarclient/apollo/module/cosmetic/options are BodyOptions, CloakOptions, CosmeticOptions, HatOptions and PetOptions. Preserve their full owner/nested closures. Their exact nine unadmitted entries are:\n\n${apiList}\n\n` +
  `These nine adapted proposal identities have zero identity and zero source-owner-root overlap with the 663 admitted classes. This set result does not release or consume their reservations. The saved independent API audit still reports a raw-stage integrity blocker: all nine durable raw-emission entries disagree with the h1 compiler-output inventory. The saved raw structural report is 5 MATCH/4 MISMATCH and the saved adapted report 9 MATCH/0 MISMATCH/0 UNRESOLVED; the three report hashes were checked against the saved independent review. Current raw/archive bytes were not re-audited here. Task43 owns API repair, task44 the seal audit; their work was not inspected. Coordinator review and explicit reservation consumption/release remain necessary.\n\n` +
  `The following nine scope directories lack accepted-classes.json and remain explicit terminal-handoff observations:\n\n${missingList}\n\n` +
  `Some initial attempts have later zero-result retries; render-math initial/retry have saved zero-addition results. Their absent formal identity manifests do not add classes or prove source-owner availability. Exact saved statuses, zero-result reasons, missing paths and final schema bindings are in candidate-comparison.json and unresolved-cases.json. No unresolved manifest seal-binding row remains. Full seal and proof-integrity reviews remain outside this accounting task.\n\n` +
  `## Hashes, execution and verification\n\n` +
  `This final attempt pins and rechecks ${files.length} repository inputs and original owned artifacts, plus 140 presence observations. Earlier artifact files remain byte-identical. The new attempt is separately inventoried; the first attempt's old flat-tree completeness command is historical because this subdirectory is now additional. The final script performs ${checks.length} assertions and verifies its complete output inventory before returning success. A separate read-only --verify tool call confirms the final handoff.\n\n` +
  `- Original JAR SHA-256: \`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441\`.\n- Verifier source SHA-256: \`89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87\`; unchanged policy resolved-class-structure-v1, never invoked.\n- Stale shared reservation snapshot SHA-256: \`546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc\`.\n- Admission 016 SHA-256: \`06f504203e1337499b140a8fcb1720fe2086888f4fc1ef6aeb5ac00307642d90\`.\n\n` +
  `Actual final commands from repository root:\n\n\`\`\`powershell\nnode ${owned}/audit.cjs\nnode ${owned}/audit.cjs --verify\n\`\`\`\n\n` +
  `The generator writes only fresh owned files and refuses an existing attempt. The earlier first-attempt generation and --verify both returned 0/PASS. Five initial Node schema probes (one exit 1 at a nonexistent historical API filename, four exit 0), one unavailable Python-alias probe (exit 1), and the final four-schema diagnostic Node probe (exit 0) are retained in result.json command records. No dependency was installed. Earlier orientation reads preceded audit pins; current hashes are not retrospective first-read or historical execution protection.\n\n` +
  `No compiler, java/javap, transform, strict verifier, target/client/native execution, network, Git, nested agent, admission, shared edit or task43/task44 tree read occurred. No new class-recovery proof was obtained. New evidence is independent identity reconstruction, link/hash verification and exact conservative reservation reconciliation. Source-text identity, behavior, JVM verification, standalone buildability and whole-client readiness remain unproved.\n\n` +
  `## Files and next action\n\n${result.exact_changed_files.map(p => `- \`${p}\``).join('\n')}\n\n` +
  `The original task42 files remain unchanged and are pinned as provenance. Coordinator should use this final attempt's refreshed snapshot, keep the API nine/five-owner reservation pending tasks43/44 and independent admission review, and obtain or explicitly close missing terminal handoffs before reusing their owner domains. Recheck all pins and the admission boundary before selection; no shared reservation file was changed.\n`;
fs.writeFileSync(path.join(__dirname, 'REPORT.md'), report, {flag: 'wx'});
const outputs = fs.readdirSync(__dirname).filter(n => n !== 'inventory.json').map(n => current(`${owned}/${n}`)).sort((a, b) => a.path.localeCompare(b.path));
write('inventory.json', {schema: 'task42-final-owned-terminal-inventory-v1', excludes_only: `${owned}/inventory.json`, files: outputs});
console.log(JSON.stringify({status: 'FINAL_OWNED_REFRESH_WRITTEN_AND_VERIFIED', assertions: checks.length, resolved_inventory_schema_cases: resolvedSchemas, validation: verify()}, null, 2));
