'use strict';

// Repository metadata/text only. No child processes, target loading or network.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const owned = path.relative(root, __dirname).replaceAll('\\', '/');
const pins = new Map();
let assertions = 0;
function check(ok, message) {
  assertions++;
  if (!ok) throw new Error(message);
}
function sha(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function input(rel) {
  const full = path.resolve(root, rel);
  check(full.startsWith(root + path.sep), 'Input outside repository: ' + rel);
  const bytes = fs.readFileSync(full);
  const record = {path: rel, bytes: bytes.length, sha256: sha(bytes)};
  if (pins.has(rel)) check(pins.get(rel).sha256 === record.sha256, 'Input drift: ' + rel);
  else pins.set(rel, record);
  return bytes;
}
function json(rel) { return JSON.parse(input(rel).toString('utf8')); }
function text(rel) { return input(rel).toString('utf8'); }
function output(name, object) {
  check(!name.includes('/') && !name.includes('\\'), 'Output must stay directly owned');
  fs.writeFileSync(path.join(__dirname, name), JSON.stringify(object, null, 2) + '\n', {flag: 'wx'});
}
const evidence = {
  schema: 'agent45-claim-consistency-static-audit-v1',
  observed_at_utc: new Date().toISOString(),
  task_date: '2026-12-01',
  root: root.replaceAll('\\', '/'),
  owned,
  invocation: 'node decompiled/agent45-wave2/45-claim-consistency/audit.cjs',
  executable: process.execPath,
  node_version: process.version,
  pin_timing: 'These current-byte pins follow initial read/grep/schema exploration. They are not retrospective pre-read or historical-execution pins.',
  target_execution: false,
  native_execution: false,
  compiler_or_oracle_invocations: 0,
  network: false,
  shared_writes: [],
  excerpts: [],
};
function excerpt(rel, start, end) {
  const lines = text(rel).split(/\r?\n/);
  check(start >= 1 && end <= lines.length && start <= end, 'Bad excerpt range');
  evidence.excerpts.push({path: rel, first_line: start, last_line: end,
    lines: lines.slice(start - 1, end).map((s, i) => ({line: start + i, text: s}))});
}

// Exact surviving wording plus corrected claims deliberately excluded from findings.
const ranges = [
  ['README.md', 35, 38], ['README.md', 80, 99],
  ['fabric-mod/docs/FIDELITY.md', 47, 57],
  ['fabric-mod/docs/deobfuscation/HUD-SCALE.md', 9, 17],
  ['fabric-mod/docs/deobfuscation/HUD-SCALE.md', 388, 412],
  ['fabric-mod/docs/deobfuscation/HUD-SCALE.md', 436, 441],
  ['fabric-mod/docs/deobfuscation/HUD-PLACEMENT.md', 73, 81],
  ['fabric-mod/docs/deobfuscation/ONE-TO-ONE-GATES.md', 79, 86],
  ['fabric-mod/docs/deobfuscation/TIME-CHANGER-IMPLEMENTATION.md', 3, 7],
  ['fabric-mod/docs/deobfuscation/TIME-CHANGER-IMPLEMENTATION.md', 71, 93],
  ['fabric-mod/docs/deobfuscation/README.md', 21, 27],
  ['fabric-mod/docs/deobfuscation/README.md', 188, 192],
  ['fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md', 73, 76],
  ['fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md', 1, 8],
  ['fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md', 82, 97],
  ['fabric-mod/src/main/java/dev/renderhud/core/HudScaleSettings.java', 5, 12],
  ['fabric-mod/src/main/java/dev/renderhud/core/HudScalePolicy.java', 53, 80],
  ['fabric-mod/src/client/java/dev/renderhud/client/MinecraftHudScaleRuntime.java', 32, 65],
  ['fabric-mod/src/client/java/dev/renderhud/client/MinecraftHudCanvas.java', 39, 53],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 127, 128],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 161, 169],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 216, 234],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 333, 342],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 358, 365],
  ['fabric-mod/src/client/java/dev/renderhud/client/RenderHudClient.java', 368, 395],
  ['fabric-mod/src/client/java/dev/renderhud/modules/timechanger/TimeChangerClientAdapter.java', 11, 64],
  ['fabric-mod/src/client/java/dev/renderhud/modules/timechanger/TimeChangerRenderOverride.java', 3, 34],
  ['fabric-mod/src/client/java/dev/renderhud/client/mixin/TimeChangerWorldMixin.java', 11, 20],
  ['fabric-mod/src/main/resources/renderhud.client.mixins.json', 1, 8],
  ['fabric-mod/tools/deobfuscation/MEMBER-ANNOTATIONS.md', 40, 56],
  ['fabric-mod/tools/deobfuscation/MemberAnnotationIndex.java', 403, 440],
  ['fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java', 633, 651],
  ['fabric-mod/tools/deobfuscation/RecordStructureAudit.java', 448, 465],
  ['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', 680, 700],
  ['fabric-mod/docs/deobfuscation/CLASS-EQUIVALENCE.md', 65, 67],
  ['fabric-mod/docs/deobfuscation/roundtrip/type-annotations-v4.md', 3, 5],
  ['fabric-mod/docs/deobfuscation/roundtrip/type-annotations-v4.md', 103, 108],
  ['fabric-mod/docs/deobfuscation/roundtrip/record-structure-v4.md', 3, 11],
  ['fabric-mod/docs/deobfuscation/roundtrip/record-structure-v4.md', 98, 106],
];
for (const args of ranges) excerpt(...args);

function filesUnder(rel, suffix) {
  const out = [];
  function walk(dir) {
    for (const e of fs.readdirSync(path.join(root, dir), {withFileTypes: true})) {
      check(!e.isSymbolicLink(), 'Refuse symbolic path: ' + dir + '/' + e.name);
      const child = dir + '/' + e.name;
      if (e.isDirectory()) walk(child);
      else if (e.isFile() && e.name.endsWith(suffix)) out.push(child);
    }
  }
  walk(rel);
  return out.sort();
}
const javaFiles = filesUnder('fabric-mod/src', '.java');
const hookPattern = /TimeChangerRenderHook|applyRenderTime|restoreRenderTime/;
const hookHits = [];
for (const rel of javaFiles) {
  const content = text(rel);
  content.split(/\r?\n/).forEach((line, i) => {
    if (hookPattern.test(line)) hookHits.push({path: rel, line: i + 1, text: line});
  });
}
check(hookHits.length === 0, 'Render-hook claim no longer absent; review finding');
evidence.timechanger_hook_search = {root: 'fabric-mod/src', java_files: javaFiles.length,
  pattern: hookPattern.source, hits: hookHits};
const f32 = Math.fround;
const global = f32(f32(2) / f32(Math.trunc(f32(f32(3) / f32(1)))));
const grid = Math.trunc(f32(f32(3) * global));
check(grid === 2, 'Static AUTO example');
evidence.scale_example = {kind: 'Java-float arithmetic emulated in JavaScript; no Java target invoked',
  inputs: {mode: 'AUTO', started: true, resolution_factor: 3, device_scale: 1},
  resolved_mode: 'OFF', global_scale: global, grid, ALL_grid_at_same_factor: 3,
  production_compensateGlobalScale: false,
  conclusion: 'Resolved grid can differ from ALL; this does not establish a global matrix integration.'};

// Reconstruct only admitted identities; never count pending wave proposals.
const identities = new Map();
function totals() {
  const out = {ordinary: 0, adapted: 0, union: identities.size};
  for (const item of identities.values()) out[item.pipeline]++;
  return out;
}
function eqTotals(actual, expected, label) {
  for (const k of ['ordinary', 'adapted', 'union']) check(actual[k] === expected[k], label + ' ' + k);
}
function rowsOf(j) {
  for (const key of ['classes', 'accepted', 'entries', 'rows']) if (Array.isArray(j[key])) return j[key];
  throw new Error('No declared accepted row array');
}
function add(rows, authority) {
  const delta = {ordinary: 0, adapted: 0, union: rows.length};
  for (const row of rows) {
    const classification = row.pipeline || row.classification;
    const pipeline = /^ordinary(?:$|-)/.test(classification) ? 'ordinary'
      : /^adapted(?:$|-)/.test(classification) ? 'adapted' : null;
    check(pipeline !== null, 'Unknown pipeline: ' + classification);
    check(typeof row.entry === 'string' && row.entry.endsWith('.class'), 'Bad admitted identity');
    check(!identities.has(row.entry), 'Duplicate admitted identity: ' + row.entry);
    identities.set(row.entry, {entry: row.entry, pipeline, authority});
    delta[pipeline]++;
  }
  return delta;
}
function verifiedReference(ref) {
  const j = json(ref.path);
  if (ref.sha256) check(pins.get(ref.path).sha256 === ref.sha256, 'Reference SHA: ' + ref.path);
  if (ref.bytes !== undefined) check(pins.get(ref.path).bytes === ref.bytes, 'Reference bytes: ' + ref.path);
  return j;
}
function contribute(c) {
  const m = verifiedReference(c);
  const delta = add(rowsOf(m), c.path);
  eqTotals(delta, {ordinary: c.new_ordinary, adapted: c.new_adapted,
    union: c.new_union === undefined ? c.new_ordinary + c.new_adapted : c.new_union}, c.scope);
  return {scope: c.scope, path: c.path, ...delta};
}
const v9path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const v9 = json(v9path);
const baseline = verifiedReference(v9.baseline);
add(rowsOf(baseline), v9.baseline.path);
eqTotals(totals(), v9.baseline, 'v8 baseline');
const chain = [{stage: 'v8 baseline', ...totals()}];
const contributions = v9.contributions.map(contribute);
eqTotals(totals(), v9.current, 'v9 cumulative');
chain.push({stage: 'v9 admissions-008', ...totals()});
let previousPath = v9path;
for (let n = 1; n <= 16; n++) {
  const rel = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(n).padStart(3, '0') + '.json';
  const admission = json(rel);
  check(admission.previous.path === previousPath, 'Admission chain predecessor');
  verifiedReference(admission.previous);
  eqTotals(totals(), admission.previous, 'before ' + n);
  contributions.push(contribute(admission.contribution));
  eqTotals(totals(), admission.current, 'after ' + n);
  chain.push({stage: 'v10 admissions-' + String(n).padStart(3, '0'), ...totals()});
  previousPath = rel;
}
const admissionFiles = fs.readdirSync(path.join(root, 'decompiled/roundtrip-candidates/coordinator-admissions-v10'))
  .filter(x => /^admissions-\d+\.json$/.test(x)).sort();
check(admissionFiles.at(-1) === 'admissions-016.json', 'Newer admission appeared; update totals finding');
evidence.recovery = {chain, contributions, current: totals(), duplicate_identities: 0,
  main_jar_classes: 17432, percent: totals().union / 17432 * 100,
  new_since_v8: {ordinary: totals().ordinary - v9.baseline.ordinary,
    adapted: totals().adapted - v9.baseline.adapted, union: totals().union - v9.baseline.union},
  latest_admission_at_observation: previousPath,
  qualification: 'Manifest/hash/count/disjointness verification only; no saved compiler/oracle replay and no renewed semantic or runtime proof.'};

// Check the saved member report against all four current CSVs without regenerating it.
const memberBase = 'fabric-mod/docs/generated/member-annotations/';
const member = json(memberBase + 'report.json');
function csvRows(bytes) {
  const s = bytes.toString('utf8'); let quoted = false, count = 0;
  for (let i = 0; i < s.length; i++) {
    if (s[i] === '"') {
      if (quoted && s[i + 1] === '"') i++;
      else quoted = !quoted;
    } else if (s[i] === '\n' && !quoted) count++;
  }
  check(!quoted && s.endsWith('\n'), 'CSV completeness');
  return count - 1;
}
const csvCounts = {};
for (const [name, declared] of Object.entries(member.artifacts)) {
  const bytes = input(memberBase + name);
  check(sha(bytes) === declared.sha256 && bytes.length === declared.bytes, 'Member CSV binding ' + name);
  csvCounts[name] = csvRows(bytes);
}
for (const [name, key] of [['member-annotations.csv', 'member_annotations'],
  ['member-annotation-values.csv', 'annotation_value_rows'], ['annotation-defaults.csv', 'annotation_default_rows'],
  ['member-coverage.csv', 'parsed_classes']]) check(csvCounts[name] === member.counters[key], 'Member count ' + name);
evidence.annotations = {counters: member.counters, csv_rows: csvCounts,
  source_sha256: pins.get('fabric-mod/tools/deobfuscation/MemberAnnotationIndex.java').sha256,
  type_use_and_record_tooling_exists: true,
  strict_oracle_still_has_no_type_annotation_or_Record_case: true,
  new_issue: false,
  qualification: 'The guides correctly limit the class/member indexes and strict verifier. Supplemental selected-class tools do not establish all-JAR coverage.'};

// Re-read every pinned file after inspection; writes remain in this owned folder.
const before = [...pins.values()];
for (const p of before) input(p.path);
evidence.inputs = [...pins.values()].sort((a, b) => a.path.localeCompare(b.path));
evidence.preservation = {pinned_files: before.length, unchanged: before.length, drift: [],
  timing: 'Audit-script entry-to-exit only, after initial exploration.'};
evidence.assertions = assertions;
output('admitted-identities.json', [...identities.values()].sort((a, b) => a.entry.localeCompare(b.entry)));
output('evidence.json', evidence);
console.log(JSON.stringify({status: 'PASS', assertions: evidence.assertions,
  counts: evidence.recovery.current, percent: evidence.recovery.percent,
  member_csv_rows: csvCounts, java_files_searched: javaFiles.length,
  hook_hits: hookHits.length, pinned_files_unchanged: before.length,
  outputs: [owned + '/admitted-identities.json', owned + '/evidence.json']}, null, 2));
