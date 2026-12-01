'use strict';
const h=require('./lib.cjs');
const {assert,OWN,ORIGINAL,ORIGINAL_SHA,PREFIX,sha,read,json,pin,write,zipRead}=h;
const BASE='decompiled/roundtrip-candidates';
const counts=m=>{const c={ordinary:0,adapted:0,union:0}; for(const x of m.values()){assert(['ordinary','adapted'].includes(x.pipeline),'Missing pipeline: '+x.entry);c[x.pipeline]++;c.union++;} return c;};
function rows(doc,label){
  const out=new Map();
  for(const k of ['classes','entries','rows','accepted','ordinary','adapted','accepted_classes']) if(Array.isArray(doc[k])) for(const row of doc[k]){
    const entry=typeof row==='string'?row:row&&row.entry;
    if(typeof entry!=='string'||!entry.endsWith('.class')) continue;
    const fields=typeof row==='object'?[row.pipeline,row.classification,k]:[k];
    const kinds=[...new Set(fields.map(v=>typeof v==='string'&&/^(ordinary|adapted)(?:-|$)/.exec(v)).filter(Boolean).map(m=>m[1]))];
    assert(kinds.length<=1,'Conflicting pipeline '+label+' '+entry);
    const pipeline=kinds[0]||null;
    if(out.has(entry)){assert.equal(pipeline,out.get(entry).pipeline,'Repeated alias pipeline '+label+' '+entry);assert.deepEqual(row,out.get(entry).row,'Repeated alias row '+label+' '+entry);continue;}
    out.set(entry,{entry,pipeline,row});
  }
  return out;
}
function merge(target,src,label){for(const [e,r] of src){assert(!target.has(e),'Admission overlap '+label+' '+e);assert(r.pipeline,'Missing pipeline '+label+' '+e);target.set(e,{entry:e,pipeline:r.pipeline});}}
function checkLedgerTotals(doc,admitted,label){assert.deepEqual(counts(admitted),doc.current,label+' current totals');}
const inputs=new Map();
function readPinned(p){const b=read(p);const x={path:p,bytes:b.length,sha256:sha(b)};if(inputs.has(p))assert.deepEqual(x,inputs.get(p));else inputs.set(p,x);return JSON.parse(b.toString('utf8').replace(/^\uFEFF/,''));}
const indexPath=BASE+'/cycle-index-v8/class-index.json';
const index=readPinned(indexPath); const admitted=new Map(); merge(admitted,rows(index,indexPath),indexPath);
assert.deepEqual(counts(admitted),{ordinary:279,adapted:223,union:502});
const v9paths=[BASE+'/coordinator-admissions-v9/admissions.json',...Array.from({length:7},(_,i)=>BASE+'/coordinator-admissions-v9/admissions-'+String(i+2).padStart(3,'0')+'.json')];
let prevV9=null,prevContrib=[]; const checkpoints=[];
for(const lp of v9paths){
  const led=readPinned(lp); assert.equal(led.baseline.path,indexPath); assert.equal(led.baseline.sha256,inputs.get(indexPath).sha256);
  assert.deepEqual({ordinary:led.baseline.ordinary,adapted:led.baseline.adapted,union:led.baseline.union},{ordinary:279,adapted:223,union:502});
  if(prevV9){assert.equal(led.previous_admission_ledger.path,prevV9);assert.equal(led.previous_admission_ledger.sha256,inputs.get(prevV9).sha256);}
  assert.deepEqual(led.contributions.slice(0,prevContrib.length),prevContrib,'v9 append-only contribution prefix '+lp);
  const added=led.contributions.slice(prevContrib.length);
  for(const c of added){const m=readPinned(c.path);const found=rows(m,c.path);const actual=counts(found);assert.deepEqual(actual,{ordinary:c.new_ordinary,adapted:c.new_adapted,union:c.new_ordinary+c.new_adapted},'v9 contribution '+c.scope);merge(admitted,found,c.path);}
  checkLedgerTotals(led,admitted,lp); checkpoints.push({ledger:inputs.get(lp),current:counts(admitted),added:added.map(c=>c.scope)});prevContrib=led.contributions;prevV9=lp;
}
assert.deepEqual(counts(admitted),{ordinary:286,adapted:312,union:598});
let prev=prevV9;
for(let n=1;n<=21;n++){
  const lp=BASE+'/coordinator-admissions-v10/admissions-'+String(n).padStart(3,'0')+'.json';const led=readPinned(lp);
  assert.equal(led.previous.path,prev,'v10 previous path '+n);assert.equal(led.previous.sha256,inputs.get(prev).sha256,'v10 previous SHA '+n);if(led.previous.bytes!==undefined)assert.equal(led.previous.bytes,inputs.get(prev).bytes,'v10 previous byte length '+n);assert.deepEqual({ordinary:led.previous.ordinary,adapted:led.previous.adapted,union:led.previous.union},counts(admitted),'v10 previous counts '+n);
  const c=led.contribution;const manifest=readPinned(c.path);assert.equal(inputs.get(c.path).sha256,c.sha256,'contribution SHA '+n);if(c.bytes!==undefined)assert.equal(inputs.get(c.path).bytes,c.bytes,'contribution length '+n);
  const found=rows(manifest,c.path);assert.deepEqual(counts(found),{ordinary:c.new_ordinary,adapted:c.new_adapted,union:c.new_union},'v10 direct contribution '+n);assert.equal(c.duplicate_identities.length,0);merge(admitted,found,c.path);checkLedgerTotals(led,admitted,lp);prev=lp;
}
assert.equal(prev,BASE+'/coordinator-admissions-v10/admissions-021.json');
assert.deepEqual(counts(admitted),{ordinary:359,adapted:346,union:705});
const head=json(prev);assert.equal(head.current.union,705);
const archive=zipRead(ORIGINAL);const allScope=[...archive.keys()].filter(e=>e.endsWith('.class')&&/^com\/lunarclient\/apollo\/(?:configurable|version)\//.test(e)).sort();
assert.equal(allScope.length,16);const ownerOf=e=>e.slice(0,-6).split('$')[0];const owners=[...new Set(allScope.map(ownerOf))].sort();assert.equal(owners.length,7);
const admittedOwnerRows=owners.map(owner=>({owner,closure:allScope.filter(e=>ownerOf(e)===owner),admitted:allScope.filter(e=>ownerOf(e)===owner&&admitted.has(e)).map(e=>({entry:e,pipeline:admitted.get(e).pipeline})),unadmitted_closure:allScope.filter(e=>ownerOf(e)===owner&&!admitted.has(e))}));
const reservationPath=BASE+'/cycle-v11-coordination/reserved-inputs.json';const reservation=readPinned(reservationPath);
const proposalScopes=['apollo-api-v10','apollo-common-v10','apollo-runtime-v10','client-values-v10','events-payload-v10','hud-editor-v10','hud-modules-v10','input-controls-v10','lifecycle-settings-v10','render-resource-v10',...require('node:fs').readdirSync(BASE).filter(x=>/(?:^|-)v11(?:-retry)?$/.test(x))];
const proposalUnion=new Map();
for(const scope of proposalScopes){const mp=BASE+'/'+scope+'/accepted-classes.json';if(!require('node:fs').existsSync(h.abs(mp)))continue;const m=readPinned(mp);for(const [entry,row] of rows(m,mp)){if(proposalUnion.has(entry))assert.equal(proposalUnion.get(entry).pipeline,row.pipeline,'Proposal pipeline '+entry);proposalUnion.set(entry,{entry,pipeline:row.pipeline,scopes:[...(proposalUnion.get(entry)?.scopes||[]),scope]});}}
const pending=[...proposalUnion.values()].filter(x=>!admitted.has(x.entry)).sort((a,b)=>a.entry.localeCompare(b.entry));
assert.equal(pending.length,0);assert(pending.every(x=>!/^com\/lunarclient\/apollo\/(?:configurable|version)\//.test(x.entry)));
const pendingOwners=[...new Set(pending.map(x=>ownerOf(x.entry)))].sort();
const historical=BASE+'/apollo-api-v5/evidence/source-dispositions.json';const dispositions=readPinned(historical);
const versionDispositions=dispositions.filter(x=>x.source==='com/lunarclient/apollo/version/ApolloVersion.java'||x.source==='com/lunarclient/apollo/version/ApolloVersionManager.java');
assert.equal(versionDispositions.length,2);
const candidateStatus=admittedOwnerRows.map(row=>{
  const item=versionDispositions.find(x=>x.source===row.owner+'.java');
  const disposition=row.admitted.length?'EXCLUDED_CURRENT_ADMITTED_BASELINE':item?item.disposition:'NOT_PREVIOUSLY_DISPOSED';
  return {...row,disposition,historical:{source:item?.source||null,disposition:item?.disposition||null,raw_sha256:item?.rawSha256||null,compiler_attempted:item?.compilerAttempted??null,strict_statuses:item?.observations?.flatMap(o=>(o.strictResults||[]).map(r=>({entry:r.entry,status:r.status,differences:(r.differences||[]).length})))||[]}};
});
const sel=['com/lunarclient/apollo/configurable/v1/ConfigurableSettingsOrBuilder.class','com/lunarclient/apollo/configurable/v1/OverrideConfigurableSettingsMessageOrBuilder.class','com/lunarclient/apollo/configurable/v1/SchemaProto.class'];
for(const e of sel){assert(!admitted.has(e),'Selected identity baseline overlap '+e);assert(!pending.some(p=>p.entry===e),'Selected pending overlap '+e);}
const verifierPins=h.VERIFIERS.map(v=>{const p=pin(v.path);assert.equal(p.sha256,v.sha256);return {...p,label:v.label};});
const jarPin=pin(ORIGINAL);assert.equal(jarPin.sha256,ORIGINAL_SHA);
write(OWN+'/evidence/baseline-reconstruction.json',{schema:'task20-705-baseline-reconstruction-v1',baseline_head:pin(prev),counts:counts(admitted),v9_checkpoint_count:checkpoints.length,v9_checkpoints:checkpoints,
  v10_admission_count:21,admitted_identities:[...admitted.values()].sort((a,b)=>a.entry.localeCompare(b.entry)),
  pending_v10_proposal:{source:pin(reservationPath),current_unadmitted_count:pending.length,entries:pending,owner_roots:pendingOwners,scope_overlap:[],historical_reservation_proposal_only_count:reservation.unadmitted_v10_proposal_entries.length,historical_reservation_qualification:'The v11 reservation snapshot reflects an earlier admission checkpoint. Its 43 proposal rows include identities subsequently admitted; current pending identities were independently reconstructed from all ten v10 proposal manifests against admissions-021.'},
  scope:{class_entries:allScope.length,source_owners:owners.length,owners:candidateStatus},original_jar:jarPin,verifiers:verifierPins,
  qualification:'Append-only admission accounting and direct identity/exact-closure disjointness. Historical proposals no longer disjoint from the current head are retained as consumed; nine still-pending API proposal entries are outside the assigned package groups. No source availability inferred from missing manifests.'});
write(OWN+'/evidence/baseline-input-pins.json',{schema:'task20-baseline-input-pins-v1',files:[...inputs.values()].sort((a,b)=>a.path.localeCompare(b.path)),checked_at_utc:new Date().toISOString(),counts:counts(admitted)});
console.log(JSON.stringify({status:'BASELINE_RECONSTRUCTED',counts:counts(admitted),baseline_inputs:inputs.size,scope_entries:allScope.length,scope_owners:candidateStatus.map(x=>({owner:x.owner,admitted:x.admitted.length,unadmitted:x.unadmitted_closure.length,disposition:x.disposition})),pending_proposal_entries:pending.length,pending_scope_overlap:0},null,2));
