'use strict';
const {fs,path,repo,own,abs,sha,evidence,write,read,walk,zip} = require('./task07-lib.cjs');
const scoped = s => /^com\/lunarclient\/apollo\/(cooldown|stopwatch)\//.test(s);
const ownerOf = s => s.replace(/\.class$/, '').split('$')[0];
const pinned = new Map();
function pin(p, expected) {
  const e = evidence(p);
  if (expected?.sha256 && e.sha256 !== expected.sha256) throw Error('Pinned hash mismatch: ' + p);
  if (expected?.bytes !== undefined && e.bytes !== expected.bytes) throw Error('Pinned length mismatch: ' + p);
  pinned.set(p, e);
  return read(p);
}
const headPath = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json';
const v10 = [];
let p = headPath;
while (p.includes('coordinator-admissions-v10/')) {
  const o = pin(p);
  if (!o.previous) throw Error('Missing chain link');
  pin(o.previous.path, o.previous);
  v10.push({path:p, doc:o});
  p = o.previous.path;
}
const v9Head = pin(p);
if (v9Head.current.union !== 598) throw Error('Bad v9 checkpoint');
let historical = p;
const historicalLinks = [];
while (historical) {
  const o = pin(historical);
  historicalLinks.push(evidence(historical));
  const prev = o.previous_admission_ledger;
  if (prev) {pin(prev.path, prev); historical = prev.path;} else historical = null;
}
const base = pin(v9Head.baseline.path, v9Head.baseline);
const admitted = new Map();
const append = [];
function addRows(rows, manifest) {
  if (!Array.isArray(rows)) throw Error('Missing classes array: ' + manifest);
  for (const r of rows) {
    const entry = r.entry || r.class_entry || r.class;
    const raw = r.pipeline || r.classification || r.classification_kind;
    const pipeline = raw === 'ordinary' || /^ordinary(?:-|$)/.test(raw || '') ? 'ordinary'
      : raw === 'adapted' || /^adapted(?:-|$)/.test(raw || '') || raw === 'wholly-adapted' ? 'adapted' : null;
    if (!entry?.endsWith('.class') || !pipeline) throw Error('Unexpected admission row: ' + manifest + ' ' + JSON.stringify(r).slice(0,300));
    if (admitted.has(entry)) throw Error('Duplicate admitted identity: ' + entry);
    admitted.set(entry, {entry, owner:ownerOf(entry), pipeline, manifest});
  }
}
addRows(base.classes, v9Head.baseline.path);
function contribution(c) {
  const m = pin(c.path, c);
  const rows = ['classes','accepted_classes','accepted','entries','rows'].map(k=>m[k]).find(Array.isArray);
  const n = admitted.size;
  addRows(rows, c.path);
  const added = [...admitted.values()].filter(r=>r.manifest===c.path);
  const ordinary = added.filter(r=>r.pipeline==='ordinary').length;
  const adapted = added.filter(r=>r.pipeline==='adapted').length;
  const declaredOrdinary = c.new_ordinary ?? c.newOrdinary ?? c.ordinary ?? c.ordinaryNew;
  const declaredAdapted = c.new_adapted ?? c.newAdapted ?? c.adapted ?? c.adaptedNew;
  if (admitted.size - n !== declaredOrdinary + declaredAdapted || ordinary!==declaredOrdinary || adapted!==declaredAdapted)
    throw Error('Wrong contribution classification/size: ' + c.path + ' ' + JSON.stringify({ordinary,adapted,declared:[declaredOrdinary,declaredAdapted]}));
  append.push({manifest:evidence(c.path), ordinary, adapted, union:admitted.size-n});
}
for (const c of v9Head.contributions) contribution(c);
for (const {path:ap, doc:o} of v10.reverse()) {
  contribution(o.contribution);
  const counts = {ordinary:[...admitted.values()].filter(r=>r.pipeline==='ordinary').length,
    adapted:[...admitted.values()].filter(r=>r.pipeline==='adapted').length, union:admitted.size};
  if (JSON.stringify(counts) !== JSON.stringify(o.current)) throw Error('Admission count disagreement: '+ap+' '+JSON.stringify(counts));
}
if (admitted.size!==705) throw Error('Expected705');
const jar = zip('lunar-original.jar');
if(jar.sha256!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original hash mismatch');
const originalEntries = [...jar.entries.keys()].filter(n=>n.endsWith('.class'));
const scopedEntries = originalEntries.filter(scoped).sort();
const owners = [...new Set(scopedEntries.map(ownerOf))].sort();
const reservations = [
  'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
  'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
  'decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json'
];
function exactReferences(value, keys = []) {
  const out = [];
  if (typeof value === 'string') {
    if (scoped(value) && !value.includes(' ') && !value.includes('\n')) out.push({location:keys.join('/'), value});
  } else if (Array.isArray(value)) value.forEach((v,i)=>out.push(...exactReferences(v,[...keys,String(i)])));
  else if (value && typeof value === 'object') for (const [k,v] of Object.entries(value)) {
    if (['original_only','originalOnly','admitted_entries','confirmed_entries','admitted','protected_before','protected_after',
      'archive','archives','members','original_entries','expected_original_owner_and_siblings','emitted_closure','original_closure'].includes(k)) continue;
    out.push(...exactReferences(v,[...keys,k]));
  }
  return out;
}
const reservationEvidence = reservations.map(r=>({input:evidence(r), references:exactReferences(read(r))}));
// Review metadata only; never traverse assets, profiles, resource payloads or private data.
const roots = ['decompiled/roundtrip-candidates','decompiled/agent45-wave2','decompiled/agent45-wave3'];
const skipped = /\/(assets|profiles|payload|payload-addendum|objects|inputs|dependencies|deps|namespace|supplier-view|verifier-runs[^/]*|archive)(\/|$)/i;
const metadata = [];
const priorScopedSources = [];
for (const root of roots) {
  for(const f of walk(root,(n,d)=>d.isDirectory() && skipped.test(n))) {
    const suffix = '/com/lunarclient/apollo/';
    const at = f.indexOf(suffix);
    if (f.endsWith('.java') && at>=0 && scoped(f.slice(at+1).replace(/\.java$/, ''))) priorScopedSources.push(evidence(f));
    const bn = path.basename(f);
    if (!f.endsWith('.json') || /inventory|protected|original-class|original-jar|source-map|reference|bytecode|strict|class-equivalence|annotation|snapshot|hashes|evidence-map|legacy-path-map|archive|raw-supported|compiler-context/i.test(bn)) continue;
    // Keep reports/selection/manifests; original-only arrays are explicitly excluded above.
    if (/dependency-selection|dependency[-_](?:input|frontier)|original-class-entries|source-closures/i.test(bn)) continue;
    if (!/(result|selected|proposal|candidate|accepted|manifest|reservation|reserved|class-index|closure)/i.test(bn)) continue;
    let o;
    try {o = read(f);} catch(e) {metadata.push({input:evidence(f), parse_failure:e.message}); continue;}
    const refs = exactReferences(o);
    if(refs.length) metadata.push({input:evidence(f), references:refs});
  }
}
const allPriorRefs = [...reservationEvidence,...metadata].flatMap(m=>(m.references||[]).map(r=>({...r,input:m.input.path})));
const admittedOwners = new Set([...admitted.values()].map(r=>r.owner));
const survey = owners.map(owner=>{
  const refs = allPriorRefs.filter(r=>ownerOf(r.value.replace(/\.java$/, '.class'))===owner);
  const sources = priorScopedSources.filter(r=>r.path.includes('/'+owner+'.java'));
  return {owner, closure:scopedEntries.filter(n=>ownerOf(n)===owner),
    admitted:admittedOwners.has(owner), prior_references:refs, prior_source_copies:sources,
    disposition:admittedOwners.has(owner)?'EXCLUDE_ADMITTED':refs.length||sources.length?'EXCLUDE_PRIOR_REFERENCE_OR_SOURCE':'UNATTEMPTED_ELIGIBLE'};
});
write(own+'/evidence/admission-chain.json',{schema:'task07-reconstructed-admission-chain-v1', head:evidence(headPath),
  counts:{ordinary:359,adapted:346,union:705}, historical_v9_links:historicalLinks, append,
  pinned_inputs:[...pinned.values()], admitted:[...admitted.values()].sort((a,b)=>a.entry.localeCompare(b.entry))});
write(own+'/evidence/scope-survey.json',{schema:'task07-scope-survey-v1', task:7,
  packages:['com/lunarclient/apollo/cooldown','com/lunarclient/apollo/stopwatch'],
  original_jar:{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256,class_entries:originalEntries.length},
  scope_class_entries:scopedEntries.length, scope_source_owners:owners.length,
  reservation_evidence:reservationEvidence, prior_metadata:metadata, prior_scoped_sources:priorScopedSources, owners:survey,
  excluded_fields:['original_only','originalOnly','admitted_entries','confirmed_entries','admitted','protected_before','protected_after'],
  traversal_excludes:skipped.source});
const preferred = [
 'com/lunarclient/apollo/cooldown/v1/ResetCooldownsMessageOrBuilder',
 'com/lunarclient/apollo/cooldown/v1/RemoveCooldownMessageOrBuilder',
 'com/lunarclient/apollo/stopwatch/v1/ResetStopwatchesMessageOrBuilder',
 'com/lunarclient/apollo/stopwatch/v1/ResetStopwatchMessageOrBuilder',
 'com/lunarclient/apollo/stopwatch/v1/ResetTimerMessageOrBuilder',
 'com/lunarclient/apollo/stopwatch/v1/RemoveTimerMessageOrBuilder'
];
const selected=preferred.filter(o=>survey.find(r=>r.owner===o)?.disposition==='UNATTEMPTED_ELIGIBLE');
write(own+'/selected-entries.json',{schema:'task07-bounded-owner-selection-v1',owners:selected,
  entries:selected.flatMap(o=>survey.find(r=>r.owner===o).closure),maximum_owners:6,
  reason:'Unattempted singleton OrBuilder owners with simple signatures, balanced across both owned package groups.'});
console.log(JSON.stringify({counts:{ordinary:359,adapted:346,union:705},scope_owners:owners.length,scope_classes:scopedEntries.length,
  selected, prior_scoped_sources:priorScopedSources.length, prior_metadata_with_scope_references:metadata.length,
  suppliers_in_original:{MessageOrBuilder:jar.entries.has('com/google/protobuf/MessageOrBuilder.class'),ByteString:jar.entries.has('com/google/protobuf/ByteString.class')}}));
