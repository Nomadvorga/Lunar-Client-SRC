'use strict';
const t = require('./task18-lib.cjs');
const {fs,own,abs,sha,evidence,write,read,walk,zip} = t;
const ownerOf = s => s.replace(/\.class$/, '').split('$')[0];
const scoped = s => /^com\/lunarclient\/apollo\/(modsetting|option)\//.test(s);
const head = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';
const v10 = [], pins = [];
function pin(p, expected) {
  const e = evidence(p);
  if (expected?.sha256 && e.sha256 !== expected.sha256) throw Error('Pinned hash mismatch: ' + p);
  if (expected?.bytes !== undefined && e.bytes !== expected.bytes) throw Error('Pinned length mismatch: ' + p);
  pins.push(e); return read(p);
}
let p = head;
while (p.startsWith('decompiled/roundtrip-candidates/coordinator-admissions-v10/')) {
  const j = pin(p); v10.push({path:p, doc:j});
  if (!j.previous) throw Error('Admission chain missing previous: ' + p);
  p = j.previous.path;
}
const v9Head = pin(p);
if (v9Head.current.union !== 598) throw Error('Unexpected v9 checkpoint');
const base = pin(v9Head.baseline.path, v9Head.baseline);
const admissionRows = require('../../roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs');
const admitted = new Map(), append = [];
function addRows(rows, where) {
  if (!Array.isArray(rows)) throw Error('Missing admission rows: ' + where);
  for (const r of rows) {
    const entry = r.entry || r.class_entry || r.class;
    const raw = r.pipeline || r.classification || r.classification_kind;
    const pipeline = raw === 'ordinary' || /^ordinary(?:-|$)/.test(raw || '') ? 'ordinary' : raw === 'adapted' || /^adapted(?:-|$)/.test(raw || '') || raw === 'wholly-adapted' ? 'adapted' : null;
    if (!entry?.endsWith('.class') || !pipeline) throw Error('Unexpected admission row: ' + where + ' ' + JSON.stringify(r).slice(0,300));
    if (admitted.has(entry)) throw Error('Duplicate admitted identity: ' + entry);
    admitted.set(entry, {entry, owner:ownerOf(entry), pipeline, manifest:where});
  }
}
addRows(base.classes, v9Head.baseline.path);
for (const c of v9Head.contributions) {
  const m = pin(c.path, c), rows = admissionRows(m), before = admitted.size;
  addRows(rows, c.path);
  const added = [...admitted.values()].filter(r => r.manifest === c.path);
  const ordinary = added.filter(r => r.pipeline === 'ordinary').length, adapted = added.filter(r => r.pipeline === 'adapted').length;
  if (admitted.size-before !== c.new_ordinary + c.new_adapted || ordinary !== c.new_ordinary || adapted !== c.new_adapted) throw Error('v9 contribution count mismatch: ' + c.path);
  append.push({manifest:evidence(c.path),ordinary,adapted,union:admitted.size-before});
}
for (const {path:ap,doc:j} of v10.reverse()) {
  const c = j.contribution, m = pin(c.path, c), rows = admissionRows(m), before = admitted.size;
  addRows(rows, c.path);
  const added = [...admitted.values()].filter(r => r.manifest === c.path);
  const ordinary = added.filter(r => r.pipeline === 'ordinary').length, adapted = added.filter(r => r.pipeline === 'adapted').length;
  if (admitted.size-before !== c.new_ordinary + c.new_adapted || ordinary !== c.new_ordinary || adapted !== c.new_adapted) throw Error('v10 contribution count mismatch: ' + c.path);
  append.push({admission:evidence(ap),manifest:evidence(c.path),ordinary,adapted,union:admitted.size-before,current:j.current});
}
if (admitted.size !== 705) throw Error('Expected 705 admitted identities, got ' + admitted.size);
const jar = zip('lunar-original.jar');
if (jar.sha256 !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original JAR hash mismatch');
const originalEntries = [...jar.entries.keys()].filter(n => n.endsWith('.class')).sort();
const scopedEntries = originalEntries.filter(scoped);
const byOwner = new Map(); for (const entry of scopedEntries) { const o=ownerOf(entry); if(!byOwner.has(o)) byOwner.set(o,[]); byOwner.get(o).push(entry); }
const reservationPaths = [
  'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
  'decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json',
  'decompiled/roundtrip-candidates/apollo-api-extensions-v11/evidence/reservation-owner-gate.json'
];
const reservationEvidence = reservationPaths.map(path => ({input:evidence(path), json:read(path)}));
const gate = reservationEvidence[2].json;
const gateRows = new Map(gate.owner_rows.map(r => [r.owner,r]));
const closureGatePath = 'decompiled/roundtrip-candidates/apollo-api-v10/evidence/closure-gate.json';
const closureGate = read(closureGatePath);
const closureGateEvidence = evidence(closureGatePath);
for (const r of closureGate.source_units || []) {
  const m = /^com\/lunarclient\/apollo\/option\/config\/(CommonSerializers|Serializer|Serializers)\.java$/.exec(r.source || '');
  if (m && !gateRows.has(r.source.replace(/\.java$/, ''))) gateRows.set(r.source.replace(/\.java$/, ''), {owner:r.source.replace(/\.java$/, ''), disposition:'CARRY_PRIOR_OWNER_NO_RETRY', prior_v8_v10_source_owner:{reason:r.reason, source:r.source}, closure:(r.closure || []).map(x => x.entry)});
}
const priorScopedSources = [];
for (const root of ['decompiled/roundtrip-candidates','decompiled/agent45-wave2','decompiled/agent45-wave3']) {
  for (const f of walk(root)) {
    if (!f.endsWith('.java') || !/\/com\/lunarclient\/apollo\/(modsetting|option)\//.test('/'+f)) continue;
    if (/\/(payload|assets|profiles|inputs|dependencies|archive|supplier-view|verifier-runs)/i.test(f)) continue;
    priorScopedSources.push(evidence(f));
  }
}
const sourceRoot = 'decompiled/render-complete/raw/com/lunarclient/apollo';
const readableRoot = 'decompiled/render-complete/readable/com/lunarclient/apollo';
const selected = [
  'com/lunarclient/apollo/modsetting/v1/InstalledModsRequestOrBuilder',
  'com/lunarclient/apollo/modsetting/v1/InstalledModsResponseOrBuilder',
  'com/lunarclient/apollo/modsetting/v1/ModGroupOrBuilder',
  'com/lunarclient/apollo/modsetting/v1/ModOrBuilder'
];
const interfaceOwners = new Set(selected);
const owners = [...byOwner.keys()].sort().map(owner => {
  const rel = owner.replace('com/lunarclient/apollo/','');
  const rawPath = sourceRoot + '/' + rel + '.java';
  const readablePath = readableRoot + '/' + rel + '.java';
  const sourceExists = fs.existsSync(abs(rawPath));
  const raw = sourceExists ? fs.readFileSync(abs(rawPath),'utf8') : '';
  const isInterface = /^\s*public\s+interface\s+/m.test(raw) || /^\s*interface\s+/m.test(raw);
  const admission = [...admitted.values()].filter(r => r.owner === owner).map(r => r.entry).sort();
  const gateRow = gateRows.get(owner);
  const selectedOwner = interfaceOwners.has(owner);
  let disposition = selectedOwner ? 'UNATTEMPTED_ELIGIBLE' : 'EXCLUDED_SCOPE_FILTER';
  let reason = selectedOwner ? 'Small unchanged OrBuilder interface with singleton original owner-dollar closure and no admitted identity.' : 'Not selected: generated implementation/registry or prior option/config exclusion.';
  if (gateRow) { disposition = gateRow.disposition; reason = gateRow.prior_v8_v10_source_owner?.reason || gateRow.disposition; }
  if (admission.length) { disposition='EXCLUDE_ADMITTED'; reason='At least one class identity is in admissions-021.'; }
  return {owner, closure:(byOwner.get(owner)||[]).sort(), closure_count:(byOwner.get(owner)||[]).length, source:{raw:sourceExists?evidence(rawPath):null,readable:fs.existsSync(abs(readablePath))?evidence(readablePath):null,is_interface:isInterface}, admitted_entries:admission, gate:gateRow ? {disposition:gateRow.disposition,reason:gateRow.prior_v8_v10_source_owner?.reason || null} : null, selected:selectedOwner && !admission.length && !gateRow, disposition, reason};
});
const selectedRows = owners.filter(r => r.selected);
write(own+'/evidence/admission-chain.json',{schema:'task18-reconstructed-admission-chain-v1',head:evidence(head),v9_head:evidence(p),counts:{ordinary:359,adapted:346,union:705},append,pinned_inputs:pins,admitted:[...admitted.values()].sort((a,b)=>a.entry.localeCompare(b.entry))});
write(own+'/evidence/reservation-gate.json',{schema:'task18-reservation-and-prior-owner-gate-v1',inputs:[...reservationEvidence.map(x=>x.input),closureGateEvidence],option_owner_rows:owners.filter(r=>r.owner.startsWith('com/lunarclient/apollo/option/')).map(r=>({owner:r.owner,closure:r.closure,disposition:r.disposition,reason:r.reason,gate:r.gate})),modsetting_historical_reservation_note:'Historical references to apollo/module/modsetting are not exact v1 owner identities; original-only verifier references are retained as absent-class evidence and are not treated as recovery attempts.',prior_scoped_sources:priorScopedSources});
write(own+'/evidence/scope-survey.json',{schema:'task18-original-scope-survey-v1',task:18,packages:['com/lunarclient/apollo/modsetting','com/lunarclient/apollo/option'],original_jar:{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256,class_entries:originalEntries.length},scope_class_entries:scopedEntries.length,scope_owner_count:owners.length,owners,selection:{maximum_owners:6,selected:selectedRows.map(r=>r.owner),selected_entries:selectedRows.flatMap(r=>r.closure),selection_rule:'Complete, disjoint singleton owner-dollar closures; unchanged small OrBuilder interfaces only.'},prior_scoped_sources:priorScopedSources});
write(own+'/selected-entries.json',{schema:'task18-bounded-owner-selection-v1',owners:selectedRows.map(r=>r.owner),entries:selectedRows.flatMap(r=>r.closure),maximum_owners:6,classification:'ordinary',reason:'Four unadmitted singleton OrBuilder interfaces in modsetting/v1; option/config owners are carried or reserved and generated implementation/registry units are outside the small-interface selection rule.'});
console.log(JSON.stringify({admitted:admitted.size,scope_entries:scopedEntries.length,scope_owners:owners.length,selected:selectedRows.map(r=>r.owner),selected_entries:selectedRows.flatMap(r=>r.closure),prior_scoped_sources:priorScopedSources.length}));
