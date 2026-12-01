/* Metadata/source materialization only. Never invokes a compiler, adapter or target. */
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto'),zlib=require('zlib');
const ROOT=path.resolve(__dirname,'../../..'),P='decompiled/roundtrip-candidates/',OWN=P+'verified-source-bundle-v10/';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const assert=(v,m)=>{if(!v)throw Error(m);};
const norm=p=>{const a=path.resolve(ROOT,p);assert(a.toLowerCase().startsWith((ROOT+path.sep).toLowerCase()),'Outside workspace: '+p);return path.relative(ROOT,a).replaceAll('\\','/');};
const observations=new Map(),cache=new Map(),refs=new Map();
function take(p,expected){p=norm(p);let b=cache.get(p);if(!b){b=fs.readFileSync(path.join(ROOT,p));observations.set(p,{path:p,sha256:sha(b),bytes:b.length,firstObservedUtc:new Date().toISOString()});cache.set(p,b);}assert(!expected||sha(b)===expected,'Saved SHA mismatch '+p);return b;}
function json(p,expected){let b=take(p,expected);if(p.endsWith('.gz'))b=zlib.gunzipSync(b);return JSON.parse(b.toString('utf8').replace(/^\uFEFF/,''));}
function pin(p,expected){const b=take(p,expected),r={path:norm(p),sha256:sha(b),bytes:b.length};refs.set(r.path,r);return r;}
function ref(p,pointer='',expected){return {...pin(p,expected),pointer};}
function write(p,b){const a=path.join(__dirname,p);fs.mkdirSync(path.dirname(a),{recursive:true});fs.writeFileSync(a,b);}
function out(p,j){write(p,JSON.stringify(j,null,2)+'\n');}
const authorityPath=P+'cycle-index-v8/class-index.json',ledgerPath=P+'coordinator-admissions-v9/admissions-008.json';
const authority=json(authorityPath,'ca8ebfcab61997a429643673ffbe77854f894c797e582b5fdb2f3b5598ad5e86'),ledger=json(ledgerPath);
assert(ledger.current.union===598&&ledger.current.ordinary===286&&ledger.current.adapted===312,'Frozen ledger totals');
const oldPath=P+'verified-source-bundle-v8/source-unit-closures.json',newPath=P+'cycle-index-v8/source-unit-closures.json';
const old=json(oldPath),newer=json(newPath),oldMapPath=P+'verified-source-bundle-v8/evidence-map.json',oldMap=json(oldMapPath);
const oldSourceByHash=new Map(oldMap.aliases.filter(r=>r.object?.endsWith('.java')).map(r=>[r.sha256,r]));
const bridgePath=P+'verified-source-bundle-v8/namespace-source-bridges.json',oldBridges=json(bridgePath).bridges;
const newBridgePath=P+'cycle-index-v8/source-compiler-bridges.json.gz',newBridges=json(newBridgePath);
const units=[],classes=[],payloads=new Map(),classNative=new Map();
function materialize(hash,name,paths){
  assert(/^[a-f0-9]{64}$/.test(hash),'Invalid source hash');
  if(payloads.has(hash))return payloads.get(hash);
  let body,representation;
  const archived=oldSourceByHash.get(hash);
  if(archived){body=take(archived.object,hash);representation={...pin(archived.object,hash),encoding:'identity',native_alias_map:pin(oldMapPath),qualification:'Existing immutable exact-byte source object; original alias need not still exist.'};}
  if(!body)for(const p of paths.filter(Boolean)){
    const a=path.resolve(ROOT,p);if(!fs.existsSync(a))continue;
    const b=take(p);if(sha(b)===hash){body=b;representation={...pin(p,hash),encoding:'identity'};break;}
  }
  assert(body,'Missing exact source bytes '+hash+' '+paths.join(' | '));
  const filename=path.basename(name||paths[0]||'Source.java').replace(/[^a-zA-Z0-9_$.-]/g,'_');
  const dest='sources/'+hash+'/'+(filename.endsWith('.java')?filename:filename+'.java');write(dest,body);
  const r={sha256:hash,bytes:body.length,path:OWN+dest,origin_representation:representation};payloads.set(hash,r);return r;
}
function inputsFromClass(c,hash){
  const a=[];
  if(c.compiler_input)a.push(c.compiler_input);
  if(c.source?.sha256===hash)a.push({path:c.source.compiler_input_path||c.source.compilerSnapshot||c.source.path,sha256:hash,native_kind:'inherited-selected-source-compiler-binding'});
  for(const b of c.compiler_source_bindings||[]){const s=b.source?.compiled_source;if(s?.sha256===hash)a.push({path:s.compiler_input_path||s.path,sha256:hash,native_kind:'inherited-authentic-compiler-binding',compiler:b.compiler});}
  return a.filter(x=>x.path);
}
for(const [i,c]of authority.classes.entries()){classNative.set(c.entry,{c,reference:ref(authorityPath,'/classes/'+i)});}
function addUnit(u){
  const selected=u.selected_identities;
  assert(selected.length>0,'Empty selected unit');
  const id=u.source_sha256;
  assert(!units.some(x=>x.id===id),'Duplicate source byte version '+id);
  const name=path.posix.basename(u.declared_owners[0])+'.java';
  const selectedPayload=materialize(id,name,u.source_paths);
  const dedup=new Map();
  for(const i of u.compiler_inputs){assert(i.sha256&&i.path,'Incomplete compiler source pin '+name);dedup.set(norm(i.path)+'|'+i.sha256,i);}
  assert(dedup.size,'Missing compiler bridge '+name);
  const compilerInputs=[...dedup.values()].map(i=>({...i,payload:materialize(i.sha256,name,[i.path,...(i.sha256===id?u.source_paths:[]) ]).path,bridge:i.sha256===id?'byte-identical':'saved-namespace-source-bridge-no-replay'}));
  units.push({id,declared_owners:u.declared_owners,source_sha256:id,source_payload:selectedPayload.path,selected_identities:selected,expected_original_closure:u.expected_original_closure,complete_source_proof:u.complete,selected_identity_closure_complete:JSON.stringify([...selected].sort())===JSON.stringify([...u.expected_original_closure].sort()),compiler_inputs:compilerInputs,native_closure:u.native_closure,native_source_version:u.native_source_version||null,native_bridge:u.native_bridge||null,partition:u.partition,qualification:u.complete?'Native complete-source proof retained; selected identity coverage is a separate field.':'Historical individual-class-only version. This byte version is NOT promoted to complete owner recovery.'});
}
for(const [i,u]of old.units.entries()){
  const cs=u.selected_identities.map(e=>{assert(classNative.has(e),'Unknown old unit identity');return classNative.get(e).c;});
  let inputs=cs.flatMap(c=>inputsFromClass(c,u.source_sha256));
  const bridge=oldBridges.find(b=>b.selectedSource.sha256===u.source_sha256);
  if(bridge)inputs=[{path:bridge.namespaceCompilerSource.source,sha256:bridge.namespaceCompilerSource.source_sha256},...bridge.actualCompilerSourcePins];
  const paths=[u.source_payload,...cs.map(c=>c.source?.path),...u.observations.map(o=>o.source?.path)].filter(Boolean);
  if(!inputs.length)inputs=[{path:paths.find(p=>!p.includes('/objects/'))||u.source_payload,sha256:u.source_sha256,native_kind:'inherited-native-source-unit-compiler-selection; see native closure observations and commands'}];
  addUnit({declared_owners:u.declared_owners,source_sha256:u.source_sha256,selected_identities:u.selected_identities,expected_original_closure:u.expected_original_owner_and_siblings,complete:u.complete_source_proof,source_paths:paths,compiler_inputs:inputs,native_closure:ref(oldPath,'/units/'+i),native_bridge:bridge?ref(bridgePath,'/bridges/'+oldBridges.indexOf(bridge)):null,partition:'frozen-through-seventh-cycle-449'});
}
for(const [i,u]of newer.units.entries()){
  const bs=newBridges.filter(b=>u.accepted_identities.includes(b.entry));
  addUnit({declared_owners:[u.owner],source_sha256:u.source_sha256,selected_identities:u.accepted_identities,expected_original_closure:u.expected_original_closure,complete:u.complete,source_paths:[u.selected_source.path],compiler_inputs:u.compiler_inputs,native_closure:ref(newPath,'/units/'+i),native_bridge:ref(newBridgePath),partition:'eighth-cycle-admitted-53'});
  assert(bs.length>0,'Missing v8 saved source/compile bridge');
}
const positive=ledger.contributions.filter(c=>c.new_ordinary+c.new_adapted>0);assert(positive.length===7,'Seven positive contributions');
const contributions=[];
for(const contribution of positive){
  const p=contribution.path,j=json(p);assert(j.status.startsWith('INDEPENDENTLY_ADMITTED'),'Unadmitted contribution '+p);
  assert(j.classes.length===contribution.new_ordinary+contribution.new_adapted,'Contribution count');
  const records=j.native_records.map(r=>pin(r.path,r.sha256));
  contributions.push({scope:j.scope,status:j.status,admission:ref(p),ordinary:j.new_ordinary,adapted:j.new_adapted,native_records:records,qualification:j.qualification,context_qualification:j.context_qualification||null});
  for(const [i,c]of j.classes.entries()){assert(!classNative.has(c.entry),'Duplicate class identity '+c.entry);classNative.set(c.entry,{c,reference:ref(p,'/classes/'+i),scope:j.scope});}
  for(const [i,v]of j.source_versions.entries()){
    const owner=v.owner,closure=j.complete_source_units.find(c=>c.owner===owner||c.unit===owner+'.java');assert(closure,'Missing v9 closure '+owner);
    let source=v.source,compiler=v.actual_compiler_input;
    if(typeof source==='string')source={path:source,sha256:v.sourceSha256};
    source=source||v.finalSource&&{path:v.finalSource,sha256:v.sourceSha256}||v.source_path&&{path:v.source_path,sha256:v.source_sha256};
    compiler=compiler||v.compilerInput&&{path:v.compilerInput,sha256:v.compilerInputSha256}||v.compiler_input&&{path:v.compiler_input,sha256:v.compiler_input_sha256};
    // The lifecycle v9 selected byte version occurred in failed H1 AND successful H2.
    // The accepted closure's final source/compiler occurrence is the success witness.
    if(closure.final_source){source=closure.final_source;compiler=closure.compiler_source;}
    assert(source?.path&&source.sha256&&compiler?.path&&compiler.sha256,'V9 source bridge '+owner);
    const accepted=j.classes.filter(c=>c.sourceOwner===owner||c.sourceUnit===owner||c.source_unit?.endsWith(owner+'.java')||c.unit===owner+'.java'||c.owner===owner||c.entry===owner+'.class'||c.entry.startsWith(owner+'$')).map(c=>c.entry);
    let expected=closure.expectedEntries||closure.expectedClasses||closure.originalClosure||closure.originalClasses||closure.original_closure||closure.original_complete_closure||closure.closure;
    assert(expected,'Unknown expected closure '+owner);expected=expected.map(e=>typeof e==='string'?e:e.entry);
    addUnit({declared_owners:[owner],source_sha256:source.sha256,selected_identities:accepted,expected_original_closure:expected,complete:true,source_paths:[source.path],compiler_inputs:[compiler],native_closure:ref(p,'/complete_source_units/'+j.complete_source_units.indexOf(closure)),native_source_version:ref(p,'/source_versions/'+i),partition:j.scope});
  }
}
const classToUnit=new Map();for(const u of units)for(const e of u.selected_identities){assert(!classToUnit.has(e),'Identity assigned twice '+e);classToUnit.set(e,u);}
for(const [entry,{c,reference,scope}]of classNative){
  const u=classToUnit.get(entry);assert(u,'Missing source delivery '+entry);
  let pipeline=c.pipeline||c.classification;pipeline=pipeline.startsWith('ordinary')?'ordinary':pipeline;
  assert(['ordinary','adapted'].includes(pipeline),'Invalid class pipeline '+entry);
  const original=c.original_class_sha256||c.original_sha256||c.originalSha256;
  const candidate=c.candidate_sha256||c.candidateSha256||c.final_sha256||c.acceptedSha256||c.recompiled_sha256||c.sha256;
  assert(/^[a-f0-9]{64}$/.test(original)&&/^[a-f0-9]{64}$/.test(candidate),'Missing class hash '+entry);
  const strict=c.strict_result||c.strictResult;
  if(strict)assert(strict.status==='MATCH'&&strict.original_sha256===original&&strict.recompiled_sha256===candidate,'Strict native row drift '+entry);
  classes.push({entry,original_binary_identity:entry.slice(0,-6),pipeline,original_sha256:original,candidate_sha256:candidate,source_version:u.id,source_payload:u.source_payload,native_record:reference,native_proof_access:'Read the exact native record for compiler receipts, all stage/archive/member references, strict report pointers and inherited qualifications; no proof metadata is replaced by this index.',partition:scope||u.partition,new_class_gain:false});
}
assert(classes.length===598&&classes.filter(c=>c.pipeline==='ordinary').length===286&&classes.filter(c=>c.pipeline==='adapted').length===312,'598 closure classification');
assert(units.length===466&&units.filter(u=>!u.complete_source_proof).length===3,'Historical version count/qualification');
const qualifications=[
  P+'verified-source-bundle-v8/qualifications.json',P+'verified-source-bundle-v8/provenance-partitions.json',P+'verified-source-bundle-v8/native-audit-readback.json',
  P+'cycle-index-v8/historical-qualifications.json',P+'cycle-index-v8/cumulative-source-units.json',P+'cycle-index-v8/unavailable-historical-audits.json',P+'cycle-index-v8/qualification-diagnostics.json'
].map(p=>pin(p));
const proofRoots=[oldMapPath,P+'verified-source-bundle-v8/legacy-path-map.json',P+'verified-source-bundle-v8/archive-text-members.json',P+'verified-source-bundle-v8/inventory.json',P+'cycle-index-v8/inventory.json',P+'cycle-index-v8/native-evidence-index.json',P+'cycle-index-v8/strict-report-bindings.json.gz',P+'cycle-index-v8/native-command-records.json.gz',P+'cycle-index-v8/ordered-stage-sequences.json.gz'].map(p=>pin(p));
// Pin but do not decompress or duplicate the 352 MB expanded v8 evidence corpus.
const idx=json(P+'cycle-index-v8/native-evidence-index.json');for(const r of Object.values(idx.representations))pin(r.path,r.sha256);
const sameOwner=new Map();for(const u of units){const k=u.declared_owners.join('|');if(!sameOwner.has(k))sameOwner.set(k,[]);sameOwner.get(k).push(u.id);}
const alternatives=[...sameOwner].filter(([,v])=>v.length>1).map(([owner,versions])=>({owner,versions,merge_permitted:false,qualification:'Incompatible historical lexical-owner versions are separate directories and never overlaid.'}));
out('source-manifest.json',{schema:'verified-source-bundle-v10-exact-source-manifest-v1',baseline:ledger.current,source_versions:units.length,lexical_owners:sameOwner.size,complete_versions:units.filter(u=>u.complete_source_proof).length,individual_only_versions:3,source_byte_objects:payloads.size,payload_bytes:[...payloads.values()].reduce((n,p)=>n+p.bytes,0),objects:[...payloads.values()],alternative_lexical_owner_versions:alternatives,units});
out('class-manifest.json',{schema:'verified-source-bundle-v10-frozen-class-manifest-v1',authority:pin(authorityPath),ninth_ledger:pin(ledgerPath),baseline:ledger.current,original_jar_sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',policy:'resolved-class-structure-v1',classes});
out('proof-index.json',{schema:'verified-source-bundle-v10-reused-native-proof-v1',roots:proofRoots,qualifications,contributions,pinned_external_files:[...refs.values()],copied_binary_archives:0,qualification:'Native source/proof references are repository-relative immutable dependencies, not a self-contained proof archive. The new tree materializes sources only; use the archived v8 object alias maps if an original loose path was retired. All original native class records remain hash-pinned without rewriting.'});
out('exclusions.json',{baseline_exclusions:[],unadmitted_proposals_excluded:['client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9'],concurrent_v10_work_included:false,reviewed_zero_contributions:ledger.contributions.filter(c=>c.reviewed_zero_admission).map(c=>c.scope),standalone_build_claim:false,runtime_closure_claim:false,new_class_gains:0});
out('evidence/materialization-check.json',{status:'PASS',checkedUtc:new Date().toISOString(),classes:classes.length,ordinary:286,adapted:312,source_versions:units.length,source_objects:payloads.size,source_bytes:[...payloads.values()].reduce((n,p)=>n+p.bytes,0),historical_individual_only_versions:3,complete_versions:units.filter(u=>u.complete_source_proof).length,exact_baseline_closure:true,new_compiles:0,new_oracle_runs:0,new_transforms:0,target_execution:false});
out('evidence/input-observations.json',{schema:'current-read-observations-v1',qualification:'These are current materialization observations, after the initial instruction/reconnaissance reads. No historical or first-use timing attestation is claimed.',files:[...observations.values()]});
console.log(JSON.stringify({status:'PASS',classes:classes.length,units:units.length,objects:payloads.size,bytes:[...payloads.values()].reduce((n,p)=>n+p.bytes,0),externalPins:refs.size,alternatives},null,2));
