'use strict';
const L = require('./lib.cjs');
const {fs, TASK, JDK, abs, rel, sha, assert, write, json, load, pin, zipRead, zipWrite, classInfo, run} = L;
const pins = new Map();
function input(p, expected) { const r = pin(p); if (expected) assert(r.sha256 === expected.toLowerCase(), 'input hash mismatch: ' + p); pins.set(r.path, r); return r; }
function read(p, expected) { input(p, expected); return load(p); }
const original = input('lunar-original.jar', '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const current = input('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
const historical = input('decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java', 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
input('decompiled/agent45-wave3/README.md'); input('decompiled/agent45-wave3/dispatch.json');
for (const n of ['java.exe', 'javac.exe', 'javap.exe', 'jar.exe']) input(JDK + '/bin/' + n);
input(JDK + '/release'); input(JDK + '/lib/modules'); input(JDK + '/lib/ct.sym'); input(JDK + '/bin/server/jvm.dll');
const reservationPath = 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const reserved = read(reservationPath, '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc');
const admitted = new Map(reserved.admitted_entries.map(r => [r.entry, {pipeline: r.pipeline, sources: r.sources}]));
const admissions = [];
function manifestRows(x) {
  for (const k of ['classes', 'accepted', 'entries', 'rows']) if (Array.isArray(x[k]) && x[k].length) return x[k].map(r => typeof r === 'string' ? {entry: r} : r);
  throw Error('no exact admitted class rows');
}
for (let i = 1; i <= 20; i++) {
  const p = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(i).padStart(3, '0') + '.json';
  const a = read(p), m = read(a.contribution.path, a.contribution.sha256), rows = manifestRows(m);
  assert(rows.length === a.contribution.new_union, 'contribution class count: ' + p);
  for (const r of rows) {
    assert(typeof r.entry === 'string' && r.entry.endsWith('.class'), 'invalid admitted identity');
    if (!admitted.has(r.entry)) admitted.set(r.entry, {pipeline: r.pipeline || r.classification || null, sources: [a.contribution.path]});
  }
  admissions.push({manifest: pin(p), contribution: pin(a.contribution.path), entries: rows.map(r => r.entry), counts: a.current});
}
assert(admitted.size === 682, 'admissions-020 exact union must be 682, found ' + admitted.size);
const pending = new Set(reserved.unadmitted_v10_proposal_entries.map(r => r.entry));
const reservedRoots = new Set(reserved.reserved_source_owner_roots);
const priorEntries = new Set(), priorOwners = new Set(), prior = [];
// Only identity-bearing fields in proposal/selection/accepted/result schemas are used.
// Inventories, dependencies, selectedEdges and strict original_only arrays are excluded.
function priorManifest(p) {
  const x = read(p), entries = new Set(), owners = new Set();
  function entry(r) { const s = typeof r === 'string' ? r : r?.entry; if (typeof s === 'string' && s.endsWith('.class')) entries.add(s); }
  function owner(r) { const s = typeof r === 'string' ? r : r?.owner || r?.source_owner; if (typeof s === 'string' && s.startsWith('com/') && !/\.(class|java)$/.test(s)) owners.add(s); }
  function unit(r) { if (!r || typeof r !== 'object') return; owner(r); for (const k of ['entries', 'expectedEntries', 'originalClosure', 'original_closure', 'complete_source_closure', 'closure']) if (Array.isArray(r[k])) r[k].forEach(entry); }
  for (const k of ['classes', 'entries', 'acceptedEntries', 'accepted_classes', 'adaptedEntries', 'ordinaryEntries', 'expectedEntries', 'wholeOriginalAttemptedEntries']) if (Array.isArray(x[k])) x[k].forEach(entry);
  for (const k of ['owners', 'sourceUnits', 'wholeOriginalAttemptedOwners']) if (Array.isArray(x[k])) x[k].forEach(owner);
  for (const k of ['source_units', 'sourceClosures', 'closures', 'sources', 'attemptedCompleteUnits']) if (Array.isArray(x[k])) x[k].forEach(unit);
  unit(x.candidate);
  for (const e of entries) { priorEntries.add(e); priorOwners.add(e.slice(0, -6).split('$')[0]); }
  for (const o of owners) priorOwners.add(o);
  prior.push({manifest: pin(p), entries: [...entries].sort(), owners: [...owners].sort()});
}
for (const d of fs.readdirSync(abs('decompiled/roundtrip-candidates')).filter(n => /^(events|event-payload)/.test(n))) {
  const dir = 'decompiled/roundtrip-candidates/' + d;
  if (!fs.statSync(abs(dir)).isDirectory()) continue;
  for (const n of fs.readdirSync(abs(dir)).filter(n => /^(selection(?:-h\d+)?|qualified-entries|accepted-classes|accepted-adapted-entries|result|subset-04-registration)\.json$/i.test(n))) priorManifest(dir + '/' + n);
}
const zip = zipRead(original.path), names = [...zip.entries.keys()].filter(n => n.endsWith('.class')).sort();
assert(names.length === 17432, 'original class count');
write(TASK + '/evidence/original-class-entries.txt', names.join('\n') + '\n');
const pkg = 'com/lunarclient/apollo/evnt/v1/';
const rawRoot = 'decompiled/render-complete/raw/', readableRoot = 'decompiled/render-complete/readable/';
const owners = fs.readdirSync(abs(rawRoot + pkg)).filter(n => n.endsWith('OrBuilder.java')).sort().map(n => pkg + n.slice(0, -5));
assert(owners.length === 17, 'bounded event interface scope changed');
const expected = owners.map(o => o + '.class'), selected = new Set(expected), ownerSet = new Set(owners);
const overlap = expected.filter(e => admitted.has(e) || pending.has(e) || priorEntries.has(e));
const ownerOverlap = owners.filter(o => reservedRoots.has(o) || priorOwners.has(o) || [...admitted.keys()].some(e => e === o + '.class' || e.startsWith(o + '$')));
assert(!overlap.length && !ownerOverlap.length, 'selected batch overlaps excluded work');
json(TASK + '/evidence/exclusions.json', {schema: 'exact-identity-exclusion-v1', baseline: {head: admissions[19].manifest, counts: admissions[19].counts},
  method: 'reservation admitted_entries plus exact top-level contribution class rows through admissions-020; explicitly identified proposal/closure fields only',
  admitted: [...admitted].map(([entry, v]) => ({entry, ...v})), admissions, pending: [...pending].sort(), reserved_owner_roots: [...reservedRoots].sort(), prior_event_manifests: prior,
  selected_entry_overlap: overlap, selected_owner_overlap: ownerOverlap});
const metadata = [], reverse = [];
for (const entry of names) {
  const info = classInfo(zip.read(entry));
  if (selected.has(entry)) metadata.push({entry, bytes: zip.entries.get(entry).size, sha256: sha(zip.read(entry)), ...info});
  if ((info.nestHost && ownerSet.has(info.nestHost)) || (info.enclosingClass && ownerSet.has(info.enclosingClass)) || info.innerClasses.some(t => ownerSet.has(t.outer))) reverse.push({entry, nestHost: info.nestHost, enclosingClass: info.enclosingClass, innerClasses: info.innerClasses.filter(t => ownerSet.has(t.outer))});
}
assert(metadata.length === 17 && !reverse.length, 'missing or non-singleton owner');
const sources = owners.map(owner => {
  const p = owner + '.java', raw = input(rawRoot + p), readable = input(readableRoot + p), bytes = fs.readFileSync(abs(raw.path));
  assert(raw.sha256 === readable.sha256, 'raw/readable source differs: ' + owner);
  const target = TASK + '/sources/cfr/' + p; write(target, bytes);
  const m = metadata.find(r => r.name === owner); assert(m, 'original class name mismatch');
  const closure = names.filter(e => e === owner + '.class' || e.startsWith(owner + '$'));
  assert(closure.length === 1 && !m.innerClasses.length && !m.nestMembers.length && !m.nestHost && !m.enclosingClass, 'owner closure is not singleton');
  assert(m.major === 52 && m.access === 0x601 && !m.fields.length && m.methods.every(r => r.access === 0x401 && !r.attributes.some(a => a.name === 'Code')), 'unexpected interface shape');
  return {owner, raw, readable, compiler_input: pin(target), expected_entries: closure, complete_original_owner: true};
});
const supplierRows = names.filter(e => !selected.has(e) && (e.startsWith('com/google/protobuf/') || e.startsWith(pkg) || e.startsWith('com/lunarclient/apollo/common/v1/'))).map(entry => ({entry, bytes: zip.read(entry)}));
const suppliers = zipWrite(TASK + '/evidence/dependencies/original-suppliers-without-selected.zip', supplierRows);
json(TASK + '/evidence/dependencies/supplier-index.json', {original, slice: suppliers, selected_absent: expected.every(e => !supplierRows.some(r => r.entry === e)),
  rows: supplierRows.map(r => ({entry: r.entry, bytes: r.bytes.length, sha256: sha(r.bytes), byte_identical_to_original: true}))});
const originalSlice = zipWrite(TASK + '/evidence/original-selected.zip', expected.map(entry => ({entry, bytes: zip.read(entry)})));
for (const entry of expected) write(TASK + '/evidence/original-static/' + entry, zip.read(entry));
json(TASK + '/evidence/original-metadata.json', {schema: 'static-original-owner-metadata-v1', original, original_class_entries: names.length,
  whole_jar_reverse_owner_metadata_scan: {parsed: names.length, matching_nest_host_enclosing_class_or_inner_outer: reverse}, selected: metadata});
json(TASK + '/selection.json', {schema: 'wave3-07-event-interface-selection-v1', registered_utc: new Date().toISOString(),
  hypothesis: 'Unmodified existing CFR source for all seventeen Apollo evnt/v1 OrBuilder top-level interfaces; complete singleton owners; raw javac only',
  baseline: {ordinary: 336, adapted: 346, union: 682}, original, current_verifier: current, historical_verifier: historical,
  expected_entries: expected, source_units: sources, dependencies: suppliers, original_selected_slice: originalSlice,
  compiler_release: '8', compiler_flags: ['-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8'],
  exclusions: pin(TASK + '/evidence/exclusions.json'), transformations: [], claim: 'selection only; compilation and both strict gates pending'});
json(TASK + '/evidence/input-pins-before.json', {schema: 'pre-use-protected-input-pins-v1', captured_utc: new Date().toISOString(),
  qualification: 'Pins precede substantive compiler/verifier use in this task. Earlier read-only exploratory inspections predate these pins.', files: [...pins.values()].sort((a, b) => a.path.localeCompare(b.path))});
run('001-java-version', JDK + '/bin/java.exe', ['-version'], 'compiler/runtime version');
run('002-javac-version', JDK + '/bin/javac.exe', ['-version'], 'compiler version');
const j = run('003-original-javap', JDK + '/bin/javap.exe', ['-J-Xmx256m', '-p', '-c', '-s', '-v', '-classpath', abs('lunar-original.jar'), ...owners.map(o => o.replace(/\//g, '.'))], 'original JAR static member/descriptor/attribute evidence; no target loading');
assert(j.exit_code === 0, 'javap failed');
console.log(JSON.stringify({selected: expected.length, suppliers: supplierRows.length, admitted: admitted.size, prior_event_entries: priorEntries.size, overlap, ownerOverlap}));
