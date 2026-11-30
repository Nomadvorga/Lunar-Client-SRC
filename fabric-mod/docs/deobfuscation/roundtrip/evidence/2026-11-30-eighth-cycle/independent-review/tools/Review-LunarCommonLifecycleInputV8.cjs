'use strict';
const p=require('./LunarV8ReviewPrimitives.cjs');
const {fs,path,assert,sha,json,validSha,norm,write,inventory,zip,cache}=p;
const temp='C:/Users/PC/AppData/Local/Temp/opencode/';
const prefix='decompiled/roundtrip-candidates/';
const definitions=[['apollo-common-v8','92d357cb723e4c184fad60cd6dfae61cf69c9fe0fc84904c0324bc469f1337a7',554],['lifecycle-settings-v8','60e51f9b65752789b3eff21cbb99ca74825365169695ee14fdcb404ff7f62364',202],['input-controls-v8','bb5c58897946f783e9c75ac50673e3b9cf0fdc39d0b05b7b2689bdbedc73b553',118]];
const base=json(prefix+'cycle-index-v7/class-index.json');
assert(base.classes.length===449,'Sealed baseline identities');
const excluded=new Set(base.classes.map(c=>c.entry));
const holders=json(prefix+'apollo-public-v4/evidence/preparation.json').historicalHolderEntries;
assert(holders.length===92,'Historical holder inventory');for(const e of holders)excluded.add(e);
const pairs=[],current=[],unavailable=[],late=[],summaries=[],accepted=[],reports=new Map();
function safe(name){
 assert(typeof name==='string'&&name.length>0&&!name.includes('\0')&&!/^[%$]/.test(name),'Resolvable current-file path');
 const rel=path.relative(process.cwd(),path.resolve(name)).replaceAll('\\','/');
 assert(!/^decompiled\/roundtrip-candidates\/(?:[^/]*-v9|cycle-index-v8)\//.test(rel),'Current pin reaches active recovery scope');
 return name;
}
function pin(x){assert(x&&validSha(x.sha256),'Pinned source/archive shape');safe(x.path);assert(sha(fs.readFileSync(x.path))===x.sha256,'Pinned byte binding: '+x.path);return x;}
function currentPin(row,category){assert(row&&validSha(row.sha256),'Current-only pin SHA');current.push({path:safe(row.path),sha256:row.sha256,category,timing:'Current-byte verification only; native observation timing is retained separately'});}
function collect(scope){
 const q=json(prefix+scope+'/protected-hashes.json');
 const rows=q.pairs||q.before_after_pairs||q.observations;
 const expected={'apollo-common-v8':429,'lifecycle-settings-v8':2112,'input-controls-v8':5826}[scope];
 assert(Array.isArray(rows)&&rows.length===expected,'Protected observation count');
 for(const r of rows){
  const name=safe(r.resolvedPath||r.resolved_path||r.path||r.suppliedPath),before=r.before_sha256??r.beforeSha256,after=r.after_sha256??r.afterSha256;
  assert(r.unchanged===true&&validSha(after),'Protected unchanged/after SHA');
  if(validSha(before)){
   assert(before===after,'Protected before/after equality');
   const b=r.beforeBytes??r.bytesBefore??r.bytes_before,a=r.afterBytes??r.bytesAfter??r.bytes_after;
   assert(b===undefined||a===undefined||b===a,'Protected byte lengths');
   pairs.push({path:name,beforeSha256:before,afterSha256:after,unchanged:true,scope,nativeTiming:r.timing||r.timingQualification||r.timing_category||r.category||null});
  }else{
   assert(scope==='input-controls-v8'&&r.beforeSha256===null&&r.firstObservationSha256===after&&r.sha256===after&&r.beforeObservedAtUtc===null&&/after-initial-read/.test(r.timingClassification||''),'Only explicitly qualified late initial-read row may lack before SHA');
   const value={path:name,sha256:after,category:'late-initial-read-current-pin',scope};currentPin(value,value.category);late.push(value);
  }
 }
 for(const r of q.after_only_observations||[]){
  if(r.sha256===null){assert(scope==='lifecycle-settings-v8'&&/WindowsApps[\\/]py\.exe$/i.test(r.path)&&typeof r.error==='string','Only recorded unavailable launcher may be skipped');unavailable.push({path:r.path,reason:r.error,opened:false,scope});}
  else currentPin(r,'after-only native observation');
 }
 if(q.separateCurrentOnlyEnvironmentObservation)currentPin(q.separateCurrentOnlyEnvironmentObservation.executable,'after-only interpreter executable');
 for(const [key,value]of Object.entries(q))if(/conflict/i.test(key)&&Array.isArray(value))assert(value.length===0,'Conflicting native path aliases');
 assert(q.all_recorded_pairs_unchanged===true||q.all_genuine_before_after_pairs_unchanged===true||q.allUnchanged===true,'Native unchanged flag');
}
function report(file){
 if(reports.has(file))return reports.get(file);
 const r=json(safe(file));
 assert(r.policy==='resolved-class-structure-v1'&&r.tool==='RecoveredClassVerifier'&&r.target_classes_loaded_or_executed===false&&r.whole_original_jar_proven===false,'Frozen strict policy and no target execution');
 assert(r.original_jar_sha256==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'&&r.results.length===r.selected&&Array.isArray(r.errors)&&r.errors.length===0,'Original identity and complete selected report');
 assert(new Set(r.results.map(c=>c.entry)).size===r.selected,'Unique strict rows');
 for(const c of r.results)assert(['MATCH','MISMATCH','UNRESOLVED','ORIGINAL_MISSING'].includes(c.status)&&Array.isArray(c.differences)&&(c.status!=='MATCH'||(!c.differences.length&&validSha(c.original_sha256)&&validSha(c.recompiled_sha256))),'Full strict row shape');
 reports.set(file,r);return r;
}
function boundZip(file,hash){if(hash)pin({path:file,sha256:hash});return zip(file);}
function member(file,entry,hash,archiveHash){const z=boundZip(file,archiveHash);assert(z.get(entry)?.sha256===hash,'Archived class/member digest');return z;}
function admit(entry,original,candidate,scope){assert(!excluded.has(entry)&&validSha(original)&&validSha(candidate)&&!accepted.some(c=>c.entry===entry),'Novel disjoint accepted identity');accepted.push({entry,original_sha256:original,candidate_sha256:candidate,pipeline:'adapted',scope});}
for(const [scope,hash,count]of definitions){const inv=inventory(scope,hash,count);assert(inv.ignored.length===0,'Owned durable artifacts are ignored: '+inv.ignored.join(','));collect(scope);summaries.push({scope,artifact_rows:count,inventory_sha256:hash,durable_paths_unignored:true});}
{
 const scope='apollo-common-v8',root=prefix+scope+'/',a=json(root+'accepted-entries.json');
 assert(a.ordinary_entries.length===0&&a.entries.length===1&&a.units.length===1&&a.current_target_compiler_invocations===0,'Authentic carried compiler scope');
 const u=a.units[0],e=a.entries[0];pin({path:u.source,sha256:u.source_sha256});pin({path:u.compiler_input,sha256:u.compiler_input_sha256});
 assert(u.compiler_exit===0&&u.complete===true&&u.source_sha256===u.compiler_input_sha256&&u.original_closure.length===1&&u.original_closure[0]===e.entry&&JSON.stringify(u.original_closure)===JSON.stringify(u.emitted_closure),'Complete carried source closure');
 const rz=member(e.compiler_archive,e.entry,e.compiler_sha256,e.compiler_archive_sha256),iz=member(e.input_stage_archive,e.entry,e.compiler_sha256,e.input_stage_archive_sha256),fz=member(e.final_archive,e.entry,e.final_sha256,e.final_archive_sha256);
 assert(rz.size===1&&iz.size===1&&fz.size===1,'Complete one-class archive selection');
 pin({path:e.strict_report,sha256:e.strict_report_sha256});const r=report(e.strict_report),row=r.results[0];
 assert(r.selected===1&&r.matched===1&&r.selected_scope_matches===true&&row.entry===e.entry&&row.original_sha256===e.original_sha256&&row.recompiled_sha256===e.final_sha256,'Carried source final strict endpoint');
 assert(e.transformation.changed_frames===4&&e.transformation.pruned_slots===6&&e.transformation.instructions_or_frames_copied_from_original===false&&e.transformation.constant_pool_insertion===false,'Candidate-only adaptation boundaries');
 pin({path:e.transformation.report,sha256:e.transformation.report_sha256});admit(e.entry,e.original_sha256,e.final_sha256,scope);
}
{
 const scope='lifecycle-settings-v8',root=prefix+scope+'/',units=json(root+'evidence/source-unit-stage-bindings.json').units;
 assert(units.length===6,'Six lifecycle units');let bridges=0,changed=0,noops=0;
 for(const u of units){
  assert(u.complete&&u.adapted&&!u.ordinary&&!u.mixed&&!u.partial&&u.compiler_exit===0&&u.full_source_closure_emitted&&u.original_closure.length===1,'Lifecycle source-scope qualification');
  pin(u.raw_source);pin(u.selected_native_source);pin(u.compiler_input);pin(u.compiler_receipt);
  assert(json(u.compiler_receipt.path).exit_code===0,'Successful actual lifecycle compiler');
  const bridge=u.identifier_bridge;assert(bridge.source.sha256===u.selected_native_source.sha256&&bridge.compiler_input.sha256===u.compiler_input.sha256,'Exact selected/compiled source bridge endpoints');
  if(u.selected_native_source.sha256!==u.compiler_input.sha256){assert(typeof bridge.source_to_compiler_diff==='string'&&bridge.source_to_compiler_diff.length>0,'Explicit source identifier bridge');bridges++;}
  else assert(bridge.operation.includes('no-op'),'Explicit identity source bridge');
  assert(u.stages.length===5,'Complete five-stage lifecycle history');
  for(const s of u.stages){member(s.archive,s.member,s.sha256);const r=report(s.strict_report),entry=s.stage.endsWith('-raw')?bridge.emitted_owner+'.class':u.final_entry,row=r.results.find(c=>c.entry===entry);assert(row&&row.status===s.status&&row.recompiled_sha256===s.sha256,'Every lifecycle archive/strict stage joined');}
  const t=u.frame_transform,last=u.stages.at(-1),prior=u.stages.at(-2);
  assert(t.input_sha256===prior.sha256&&t.output_sha256===last.sha256&&t.output_sha256===u.final_sha256&&t.idempotent===true&&t.only_stackmap_attribute_bytes_and_lengths_changed===true,'Native lifecycle transform input/output/no-op guards');
  if(t.changed_frames)changed++;else{noops++;assert(t.input_sha256===t.output_sha256,'Native lifecycle no-op identity');}
  const final=report(last.strict_report),row=final.results.find(c=>c.entry===u.final_entry);
  assert(final.selected===6&&final.matched===6&&final.selected_scope_matches===true&&row.status==='MATCH'&&row.original_sha256===u.original_closure[0].sha256,'Six-class final passing lifecycle scope');
  admit(u.final_entry,row.original_sha256,row.recompiled_sha256,scope);
 }
 assert(bridges===1&&changed===1&&noops===5,'Lifecycle source bridge and frame no-op counts');
}
{
 const scope='input-controls-v8',root=prefix+scope+'/',u=json(root+'evidence/accepted-source-unit.json'),audit=json(root+'evidence/per-class-stage-audit.json'),retention=json(root+'evidence/archive-readback.json');
 pin(u.source);pin(u.compilerInput);assert(u.sourceAndCompilerInputIdentical===true&&u.source.sha256===u.compilerInput.sha256&&u.newAdaptedClasses===2&&u.newDistinctLexicalUnits===1&&u.mixedUnits===0&&u.partialUnits===0&&u.originalCompleteClosure.length===2,'Complete input outer/nested selected source');
 assert(audit.classes.length===2&&audit.stages.length===4&&audit.allStageInputsOutputsAndNoOpsBound===true,'Complete input per-class history');
 for(const r of [retention.build,retention.accepted]){pin(r.archive);const z=zip(r.archive.path);assert(z.size===r.members.length,'Input archive complete membership');for(const m of r.members)assert(z.get(m.entry)?.sha256===m.sha256&&z.get(m.entry)?.bytes===m.bytes,'Input preserved build member digest');}
 assert(retention.build.members.length===53&&retention.accepted.members.length===2,'Input complete preserved build and accepted outputs');
 for(const s of audit.stages){pin(s.strictReport);const r=report(s.strictReport.path);assert(r.selected===2&&r.matched===s.matched&&r.mismatched===s.mismatched,'Retained input passing and failing scopes');}
 for(const c of audit.classes){
  assert(c.stages.length===4&&u.acceptedEntries.includes(c.entry),'Complete input class source membership');
  for(const s of c.stages){pin(s.durableArchive);member(s.durableArchive.path,s.archiveEntry,s.sha256);const sr=audit.stages.find(v=>v.stage===s.stage),r=report(sr.strictReport.path),row=r.results.find(v=>v.entry===c.entry);assert(row.status===s.status&&row.original_sha256===c.originalSha256&&row.recompiled_sha256===s.sha256,'Input archive/full-strict stage endpoint');}
  const named=c.stages[2],raw=c.stages[1],final=c.stages[3],f=c.fieldIdentity,t=c.framePruning;
  assert(f.inputSha256===raw.sha256&&f.outputSha256===named.sha256&&f.normalizedForwardIdentity&&f.normalizedInverseIdentity&&f.rawInverseNormalizedIdentity&&f.inverseForwardNormalizedIdentity,'Native exact synthetic-field restoration guards');
  assert(t.inputSha256===named.sha256&&t.outputSha256===final.sha256&&t.byteIdentical===(t.inputSha256===t.outputSha256),'Input frame transform including byte-identical no-op');pin(f.audit);pin(t.audit);pin(c.acceptedArchive);member(c.acceptedArchive.path,c.acceptedArchiveEntry,final.sha256);
  assert(final.status==='MATCH'&&u.originalCompleteClosure.some(v=>v.entry===c.entry&&v.sha256===c.originalSha256),'Final input original-class and complete closure join');admit(c.entry,c.originalSha256,final.sha256,scope);
 }
}
assert(pairs.length===8366&&current.length===16&&late.length===1&&unavailable.length===1&&accepted.length===9,'Combined classified observations and accepted counts');
const expected=new Map();for(const r of [...pairs,...current]){const k=norm(r.path),h=r.sha256||r.afterSha256;assert(!expected.has(k)||expected.get(k)===h,'Cross-receipt conflicting current hashes');expected.set(k,h);}
const out=temp+'common-lifecycle-input-v8-main-';
for(const suffix of ['pair-projection.json','after-only-projection.json','review.json'])assert(!fs.existsSync(out+suffix),'Own review already published; inspect rather than replay');
write(out+'pair-projection.json',{schema:'main-schema-safe-genuine-pair-projection-v8',files:pairs,unavailable_launcher_not_opened:true});
write(out+'after-only-projection.json',{schema:'main-schema-safe-current-only-pins-v8',files:current,late_initial_read_rows:late.length,unavailable});
write(out+'review.json',{schema:'common-lifecycle-input-v8-main-source-archive-review-v1',status:'SOURCE_ARCHIVE_REPORT_BINDINGS_REVIEWED',summaries,new_ordinary:0,new_adapted:9,new_complete_source_units:8,accepted_entries:accepted,genuine_pair_observations:pairs.length,current_only_observations:current.length,late_initial_read_current_observations:late.length,unavailable_launcher_observations:unavailable,archive_containers_read:cache.size,full_strict_reports_joined:reports.size,source_identifier_bridges:1,source_identity_bridges_retained:true,original_compiler_history_not_replayed:true,compiler_or_oracle_replayed:false,target_loaded:false,artifact_and_protected_hash_suites:'REQUIRED_SEPARATE_STEP',input_null_before_observation_classified_current_only:true,main_preflight_history:[{result:'Stopped before projections and hash suites',reason:'Durable input-control logs were ignored; coordinator added one scoped parent-directory exception',proof_bytes_changed:false}],input_late_row_native_schema:'beforeObservedAtUtc:null; timingClassification:after-initial-read-and-terminal-after-only'});
console.log(JSON.stringify({status:'SOURCE_ARCHIVE_REPORT_BINDINGS_REVIEWED',artifacts:874,new_ordinary:0,new_adapted:9,new_complete_source_units:8,genuine_pair_observations:pairs.length,current_only_observations:current.length,unavailable_skipped:unavailable.length,archives:cache.size,reports:reports.size,files:out}));
