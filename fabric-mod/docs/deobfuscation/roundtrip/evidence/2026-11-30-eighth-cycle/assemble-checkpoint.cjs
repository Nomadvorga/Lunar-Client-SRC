'use strict';
// New saved-evidence publication. Never invoke an earlier publisher or proof job.
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),cp=require('node:child_process');
const ROOT='decompiled/roundtrip-candidates/',TEMP='C:/Users/PC/AppData/Local/Temp/opencode/';
const OUT='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-30-eighth-cycle';
const HEAD='233c6a31cd171a3a7c6497d4939a6c697c9ce9fa';
const ORIGINAL='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const ORACLE='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const assert=(ok,message)=>{if(!ok)throw Error(message);};
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const read=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const git=(...a)=>cp.execFileSync('git',['--no-pager',...a],{encoding:'utf8',maxBuffer:32*1024*1024}).trim();
const safe=p=>typeof p==='string'&&p.length>0&&!/[\\:\x00-\x1f]/.test(p)&&!p.startsWith('/')&&p.split('/').every(s=>s&&s!=='.'&&s!=='..');
const pending=new Map();
function stage(name,bytes,source){assert(safe(name)&&!pending.has(name.toLowerCase()),'Unsafe/duplicate snapshot path: '+name);assert(bytes.length<=128*1024*1024,'Metadata exceeds 128 MiB');pending.set(name.toLowerCase(),{path:name,source,bytes:bytes.length,sha256:sha(bytes),content:bytes});}
function copy(source,name,expected){const b=fs.readFileSync(source);assert(!expected||sha(b)===expected,'Reviewed input changed: '+source);stage(name,b,source);}
function generated(name,value){stage(name,Buffer.from(JSON.stringify(value,null,2)+'\n'),'coordinator-saved-evidence-publication');}
assert(git('rev-parse','HEAD')===HEAD&&!git('diff','--cached','--name-only')&&!git('status','--short','--untracked-files=no'),'Publication needs expected clean tracked HEAD');
assert(!fs.existsSync(OUT),'Choose a fresh snapshot directory; do not replay publication');
const summary=read(ROOT+'cycle-index-v8/summary.json'),ci=read(ROOT+'cycle-index-v8/class-index.json');
const prior=read(ROOT+'cycle-index-v7/class-index.json'),review=read(TEMP+'index-v8-main-review.json');
assert(ci.classes.length===502&&prior.classes.length===449&&summary.cumulative_union===502&&summary.new_union===53,'Saved accepted union');
assert(review.status==='SAVED_INDEX_NATIVE_BINDINGS_REVIEWED'&&review.confirmed_union===502&&review.baseline_preserved_exactly===449&&review.new_compiler_oracle_transform_invocations===0,'Independent index admission');
assert(summary.cumulative_ordinary===279&&summary.cumulative_adapted===223&&summary.cumulative_coordinator_ordinary===196&&summary.cumulative_manual_ordinary===83,'Ordinary/adapted provenance partition');
const indexed=new Map(ci.classes.map(c=>[c.entry,c]));
for(const c of prior.classes)assert(JSON.stringify(indexed.get(c.entry))===JSON.stringify(c),'Seventh-cycle record changed');
const ordinary=ci.classes.filter(c=>c.pipeline==='ordinary').map(c=>c.entry),adapted=ci.classes.filter(c=>c.pipeline==='adapted').map(c=>c.entry);
assert(ordinary.length===279&&adapted.length===223&&new Set([...ordinary,...adapted]).size===502,'Disjoint class identities');
const launch=read(ROOT+'cycle-v8-coordination/launch-receipt.json'),scopeSummary=read(ROOT+'cycle-index-v8/scope-summary.json');
assert(launch.agents.length===15&&new Set(launch.agents.map(a=>a.session_id)).size===15&&scopeSummary.length===15,'Exactly fifteen original workstreams');
assert(scopeSummary.reduce((n,s)=>n+s.ordinary,0)===28&&scopeSummary.reduce((n,s)=>n+s.adapted,0)===25,'Native scope gains');
assert(scopeSummary.find(s=>s.scope==='events-payload-v8').union===0,'Observed event matches must remain unaccepted');
const scopes=[...launch.agents.map(a=>a.scope),'cycle-index-v8'];
const tracked=new Set(git('-c','core.quotepath=false','ls-files','--',...scopes.map(s=>ROOT+s),'fabric-mod/docs/deobfuscation/roundtrip').split(/\r?\n/));
const membership=[];
for(const scope of scopes){
 const root=ROOT+scope+'/',ip=root+'inventory.json',inv=read(ip),rows=inv.files||inv.artifacts||inv.records||inv.rows||inv.durableArtifacts;
 assert(Array.isArray(rows)&&rows.length>0,'Native terminal inventory: '+scope);let durable=0,ephemeral=0;
 for(const r of rows){assert(safe(r.path)&&/^[a-f0-9]{64}$/.test(r.sha256),'Terminal row path/SHA');
  if(r.path.startsWith(root)||r.path.startsWith('fabric-mod/docs/deobfuscation/roundtrip/')){assert(tracked.has(r.path),'Untracked durable artifact: '+r.path);durable++;}else{assert(r.path.startsWith('fabric-mod/build/'),'Unexpected external terminal row');ephemeral++;}
 }
 assert(tracked.has(ip),'Terminal inventory not tracked');
 const bytes=fs.readFileSync(ip);membership.push({scope,terminal_inventory:ip,sha256:sha(bytes),artifact_rows:rows.length,durable_rows_tracked:durable,archived_ephemeral_build_rows:ephemeral,whole_scope_rehashed_now:false});
 copy(ip,'workstream-inventories/'+scope+'.json');
}
assert(membership.find(s=>s.scope==='cycle-index-v8').sha256==='311bef9a75f419f50804fb114ce9405b47ca7ec019fa423622623603c060d3eb','Admitted index terminal pin');
assert(membership.find(s=>s.scope==='verified-source-bundle-v8').sha256==='bf572dccc1f3177717e291cfabfa2f1c8a240516f700093934bc2a68ad1eb22b','Admitted bundle terminal pin');
const indexRoot=ROOT+'cycle-index-v8/';
for(const r of read(indexRoot+'inventory.json').files){const doc=r.path==='fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v8.md';assert(r.path.startsWith(indexRoot)||doc,'Index artifact ownership');copy(r.path,'cycle-index/'+(doc?'public-documentation.md':r.path.slice(indexRoot.length)),r.sha256);}
copy(indexRoot+'inventory.json','cycle-index/inventory.json');
for(const name of ['README.md','launch-receipt.json','baseline-inputs.json'])if(fs.existsSync(ROOT+'cycle-v8-coordination/'+name))copy(ROOT+'cycle-v8-coordination/'+name,'coordination/'+name);
for(const name of ['README.md','launch-receipt.json','baseline-inputs.json','reserved-inputs.json'])copy(ROOT+'cycle-v9-coordination/'+name,'resumed-launch-context/'+name);
// These launches are historical context. No ninth-cycle measurements are imported.
for(const name of ['RESULT.md','RESULT.json','selection.json','source-unit-closures.json','source-payload-map.json','provenance-partitions.json','qualifications.json','metadata-controls.json','complete-strict-report-readback.json','native-audit-readback.json','namespace-source-bridges.json','unavailable-config-audits.json'])if(fs.existsSync(ROOT+'verified-source-bundle-v8/'+name))copy(ROOT+'verified-source-bundle-v8/'+name,'source-bundle-stable449/'+name);
for(const name of ['coordinator-review.json','cycle-metrics.json','webosr-separate-jar-carried.json'])if(fs.existsSync('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-seventh-cycle/'+name))copy('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-seventh-cycle/'+name,'baseline-seventh/'+name);
const reviewGroups=['apollo-api-v8-main','runtime-math-v8-main','hud-network-config-v8-main','common-lifecycle-input-v8-main','four-source-blocks-v8-main','events-v8-main','source-bundle-v8-main','index-v8-main'];
const tempNames=fs.readdirSync(TEMP);let reviewArtifacts=0;
for(const prefix of reviewGroups)for(const name of tempNames.filter(n=>n.startsWith(prefix+'-')&&n.endsWith('.json'))){copy(TEMP+name,'independent-review/'+name);reviewArtifacts++;}
for(const name of ['LunarV8ReviewPrimitives.cjs','LunarBoundedArchiveReview.cjs','Review-LunarApolloApiV8.cjs','Review-LunarRuntimeMathV8.cjs','Review-LunarHudNetworkConfigV8.cjs','Review-LunarCommonLifecycleInputV8.cjs','Review-LunarFourSourceBlocksV8.cjs','Review-LunarEventsV8.cjs','Review-LunarSourceBundleV8.cjs','Review-LunarIndexV8.cjs','Qualify-LunarIndexV8MainTiming.cjs','Verify-LunarInventories.cjs','Verify-LunarProtectedInputsV5.cjs'])copy(TEMP+name,'independent-review/tools/'+name);
const bundle=read(ROOT+'verified-source-bundle-v8/RESULT.json'),bundleReview=read(TEMP+'source-bundle-v8-main-review.json');
assert(bundle.baseline.union===449&&bundle.newDistinctClasses===0&&bundleReview.frozen_classes===449&&bundleReview.object_files===8819,'Stable449 source freeze');
generated('coordinator-review.json',{schema:'eighth-cycle-coordinator-reviewed-entries-v1',saved_evidence_review_complete:true,source_index_commit:HEAD,ordinary_entries:ordinary,adapted_entries:adapted,ordinary_coordinator:196,ordinary_manual:83,baseline_preserved_exactly:449,new_ordinary:28,new_adapted:25,new_complete_units:51,independent_review_artifacts:reviewArtifacts,compiler_or_oracle_replayed:false,target_classes_loaded_or_executed:false,ninth_cycle_measurements_included:false,events_v8_observed_matches_admitted:0,whole_client_readiness:'UNKNOWN',unsupported_54_46_estimates_withdrawn:true});
generated('workstream-membership.json',{schema:'eighth-cycle-terminal-git-membership-v1',status:'ALL_DURABLE_TERMINAL_ROWS_TRACKED',observed_head:HEAD,original_workstreams:15,saved_index_followup_scopes:1,scopes:membership,raw_proof_hash_suites_repeated:false,publisher_development_history:['First new publisher preflight omitted native rows/durableArtifacts inventory keys and stopped before creating the snapshot. Corrected only the new publisher to recognize actual sealed schemas.']});
generated('independent-hash-check-history.json',{schema:'eighth-cycle-completed-independent-hash-history-v1',source:'Actual successful main-session tool results; these completed checks were not replayed for publication',checks:[
 {scope:'apollo-api-v8',artifact_current_unique:30,protected_resolved:2146,genuine_observations:2146,excluded_then_active_observations:3},
 {scope:'runtime-math-v8',artifact_current_unique:200,protected_resolved:216,genuine_observations:220},
 {scope:'hud-network-config-v8',artifact_current_unique:335,protected_resolved:1245,genuine_observations:1271},
 {scope:'common-lifecycle-input-v8',artifact_current_unique:877,protected_resolved:6873,genuine_observations:8366,current_only_observations:16},
 {scope:'four-source-blocks-v8',artifact_current_unique:1000,protected_resolved:1441,genuine_observations:1518,current_only_observations:54},
 {scope:'events-payload-v8',artifact_current_unique:460,protected_resolved:214,genuine_observations:214,current_only_observations:2},
 {scope:'verified-source-bundle-v8',artifact_current_unique:8854,protected_resolved:9607,genuine_observations:11183,current_only_observations:2,late_instruction_observations:3},
 {scope:'cycle-index-v8',artifact_current_unique:41,protected_resolved:11845,genuine_observations:11845,current_only_observations:1,late_instruction_first_pins:2}
 ],counts_must_not_be_summed_into_a_cross_scope_unique_total:true,current_byte_checks_do_not_prove_historical_execution_timing:true,unavailable_launcher_aliases_never_opened:true,sealed_native_review_receipts_left_byte_exact_even_when_marking_hash_suites_as_pending:true});
generated('cycle-metrics.json',{schema:'recovery-cycle-metrics-v8',original_jar_sha256:ORIGINAL,oracle_sha256:ORACLE,policy:'resolved-class-structure-v1',ordinary:{previous:251,current:279,new_unique:28,coordinator_current:196,manual_current:83},adapted_excluding_ordinary:{previous:198,current:223,new_unique:25},source_derived_union:{previous:449,current:502,new_unique:53},class_inventory:17432,structural_class_coverage_percent:100*502/17432,whole_client_readiness:'UNKNOWN',unsupported_54_46_estimates_withdrawn:true,source_units:read(indexRoot+'cumulative-source-units.json'),new_complete_units:{total:51,wholly_ordinary:27,wholly_adapted:23,mixed:1,partial:0},saved_compilers:{new_target_invocations:28,optional_subsets_included:2,historical_carries:1,emission_inventories:29,failed_zero_output:5,emitted_class_observations:187},new_class_ordered_stages:{observations:161,transitions:108,identity:68,changed_native_audits:40,source_compiler_different_class_records:3},stable_source_bundle:{selected_union:449,ordinary:251,adapted:198,selected_source_versions:364,complete_versions:361,individual_only_versions:3,source_objects:3726,selected_source_bytes:658631,all_java_bytes:29921664,includes_eighth_cycle_additions:false},separate_webosr_jar:{matched:35,selected:37,unresolved:2,included_in_main_union:false,new_matches:0},historical92_metadata_holders_included:false,events_v8:{observed_final_match_rows:49,accepted:0,failed_optional_subset:true},historical_missing_config_audit_streams:4,new_compiler_oracle_transform_invocations:0,ninth_cycle_measurements_included:false,target_classes_loaded_or_executed:false,full_build_proven:false,runtime_or_pixel_parity_proven:false});
copy(__filename,'assemble-checkpoint.cjs');
// Verify the exact copied inputs again before making the first output write.
for(const r of pending.values())if(r.source!=='coordinator-saved-evidence-publication')assert(sha(fs.readFileSync(r.source))===r.sha256,'Input changed during publication: '+r.source);
fs.mkdirSync(OUT,{recursive:false});
for(const r of pending.values()){const p=OUT+'/'+r.path;fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,r.content,{flag:'wx'});assert(sha(fs.readFileSync(p))===r.sha256,'Snapshot readback failed: '+r.path);}
const index={schema:'original-roundtrip-evidence-v1',date:'2026-11-30',source_git_head:HEAD,original_workstreams:15,whole_client_parity:false,compiler_or_oracle_replayed:false,files:[...pending.values()].map(({content,...r})=>({...r,saved_sha256:r.sha256})),limits:'Exact copies of reviewed saved evidence. Stable source package selects449 identities; accepted eighth-cycle union502. Ninth-cycle measurements excluded. Failed compilers, native no-ops, mixed/partial historical units, unavailable audits and late/current-only pins remain qualified. Whole-client readiness UNKNOWN.'};
const bytes=Buffer.from(JSON.stringify(index,null,2)+'\n');fs.writeFileSync(OUT+'/index.json',bytes,{flag:'wx'});assert(fs.readFileSync(OUT+'/index.json').equals(bytes),'Snapshot index readback');
console.log(JSON.stringify({status:'EIGHTH_CHECKPOINT_SNAPSHOT_SAVED',snapshot:OUT,hashed_artifacts:pending.size,indices:1,total_files:pending.size+1,saved_bytes:[...pending.values()].reduce((n,r)=>n+r.bytes,0),index_sha256:sha(bytes),ordinary:279,adapted:223,union:502,source_package_union:449,review_artifacts:reviewArtifacts}));
