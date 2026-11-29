// Final evidence assembly only. No compiler, oracle, adaptation, or target execution.
const c=require('./common.cjs');
const {fs,path,OWN,BUILD,EVIDENCE,ROOT,abs,rel,sha,hash,json,write,walk,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(OWN,'inventory.json')))throw Error('Scope already sealed');
if(fs.existsSync(path.join(EVIDENCE,'handoff-validation.json')))throw Error('Evidence assembly already completed; do not replay');
const checks=[];
function check(ok,label){if(!ok)throw Error('Evidence check failed: '+label);checks.push(label);}
const same=(a,b)=>JSON.stringify([...a].sort())===JSON.stringify([...b].sort());
const selected=json(path.join(EVIDENCE,'selection.json')).selected;
const original=zipRead('lunar-original.jar');
const baselinePath='decompiled/roundtrip-candidates/cycle-index-v6/class-index.json';
const holderPath='decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json';
const baseline=json(baselinePath).classes,holders=json(holderPath).historicalHolderEntries;
check(baseline.length===330&&holders.length===92,'frozen exclusion counts remain 330 and 92');
const excluded=new Set([...baseline.map(r=>r.entry),...holders]);
for(const u of selected){
 const actual=[...original.keys()].filter(n=>n===u.owner+'.class'||n.startsWith(u.owner+'$'));
 check(same(actual,u.original_closure.map(r=>r.entry)),'complete original closure '+u.owner);
 check(u.original_closure.every(r=>!excluded.has(r.entry)&&sha(original.get(r.entry))===r.sha256),'fresh pinned original entries '+u.owner);
 check(hash(u.raw)===u.raw_sha256&&hash(u.source)===u.raw_sha256,'unaltered raw source '+u.owner);
}
const commands=walk(EVIDENCE).filter(p=>p.endsWith('-command.json')).map(p=>{
 const cmd=json(p),resultPath=p.replace(/-command\.json$/,'-result.json'),r=json(resultPath);
 check(r.command_sha256===hash(p),'command digest '+cmd.id);
 check(r.stdout_sha256===hash(p.replace(/-command\.json$/,'-stdout.log'))&&r.stderr_sha256===hash(p.replace(/-command\.json$/,'-stderr.log')),'complete stdout/stderr '+cmd.id);
 check(hash(cmd.executable)===cmd.executable_sha256,'executable unchanged '+cmd.id);
 check(cmd.inputs.every(i=>hash(i.path)===i.sha256),'exact invocation inputs unchanged '+cmd.id);
 return{id:cmd.id,command:rel(p),command_sha256:hash(p),result:rel(resultPath),result_sha256:hash(resultPath),exit_code:r.exit_code,signal:r.signal,error:r.error};
});
const compilerCommands=commands.filter(r=>['trial01-compile','trial02-compile','trial03-compile','final-ordinary-compile'].includes(r.id));
check(compilerCommands.length===4,'three target hypotheses and one optional final subset only');
check(compilerCommands.every(r=>r.exit_code===(r.id==='trial01-compile'?1:0)),'all four target compiler exits retained');
const stageIds=['trial01-raw','trial02-raw','trial02-inverse','trial02-pruning-input','trial02-pruned','trial03-raw','trial03-inverse','trial03-pruning-input','trial03-pruned','final-ordinary-raw'];
const stages=new Map();
for(const id of stageIds){
 const ip=path.join(EVIDENCE,id+'-class-inventory.json'),inv=json(ip),z=zipRead(inv.archive.path);
 check(hash(inv.archive.path)===inv.archive.sha256&&z.size===inv.class_count,'archive and count '+id);
 check(same([...z.keys()],inv.classes.map(r=>r.entry)),'exact complete archived class inventory '+id);
 check(inv.classes.every(r=>sha(z.get(r.entry))===r.sha256&&classInfo(z.get(r.entry)).owner+'.class'===r.entry),'class hashes and binary owners '+id);
 check(inv.unexpected_emitted.length===0,'no unexpected emitted owner '+id);
 for(const u of inv.source_units){const s=selected.find(v=>v.owner===u.owner);check(s&&same(s.original_closure.map(r=>r.entry),u.expected),'source closure tracked '+id+' '+u.owner);check(same(u.expected.filter(e=>!z.has(e)),u.missing),'missing output explicitly retained '+id+' '+u.owner);}
 const strictPath=path.join(EVIDENCE,id+'-strict-full.json');
 let strict=null,facts=null;
 if(fs.existsSync(strictPath)){
  strict=json(strictPath);check(same(strict.results.map(r=>r.entry),[...z.keys()]),'every emitted class strictly compared '+id);
  check(strict.results.every(r=>r.recompiled_sha256===sha(z.get(r.entry))&&r.original_sha256===sha(original.get(r.entry))),'strict report class digests '+id);
  const counts=strict.results.reduce((a,r)=>(a[r.status]=(a[r.status]||0)+1,a),{});
  check(strict.selected===z.size&&strict.matched===(counts.MATCH||0)&&strict.mismatched===(counts.MISMATCH||0)&&strict.unresolved===(counts.UNRESOLVED||0),'strict counters agree '+id);
  if(z.size){facts=json(path.join(EVIDENCE,id+'-all-facts.json'));check(same(facts.results.map(r=>r.entry),[...z.keys()]),'uncapped supplemental facts cover all emitted classes '+id);check(facts.results.every(r=>r.candidate_sha256===sha(z.get(r.entry))&&r.original_sha256===sha(original.get(r.entry))),'supplemental fact digests '+id);check(facts.results.every(r=>(r.differences.length===0)===(strict.results.find(t=>t.entry===r.entry).status==='MATCH')),'full fact equality agrees with strict result '+id);}
 }
 stages.set(id,{id,inventory:rel(ip),archive:inv.archive,inv,z,strict,facts});
}
for(const id of ['trial02','trial03']){
 const source=stages.get(id+'-inverse'),copy=stages.get(id+'-pruning-input');
 check([...copy.z].every(([n,b])=>source.z.has(n)&&sha(b)===sha(source.z.get(n))),'pruning input copy is byte-identical '+id);
}
for(const id of ['trial01','trial02','trial03','final-ordinary']){
 const spec=json(path.join(EVIDENCE,id+'-spec.json')),out=json(path.join(EVIDENCE,id+'-outcome.json')),z=zipRead(out.source_snapshot_zip.path);
 check(hash(out.source_snapshot_zip.path)===out.source_snapshot_zip.sha256,'source ZIP digest '+id);
 check(z.size===spec.source_snapshots.length&&spec.source_snapshots.every(s=>sha(z.get(s.owner+'.java'))===s.sha256&&hash(s.source)===s.sha256),'complete exact compiler source snapshots '+id);
}
const raw=stages.get('trial02-raw'),inverse=stages.get('trial02-inverse'),pruned=stages.get('trial02-pruned'),final=stages.get('final-ordinary-raw');
check(final.strict.matched===9&&final.strict.mismatched===0&&final.strict.unresolved===0,'final ordinary 9 MATCH / 0 MISMATCH / 0 UNRESOLVED');
check(pruned.strict.matched===14&&pruned.strict.mismatched===0&&pruned.strict.unresolved===0,'adapted/control complete subset 14 MATCH / 0 MISMATCH / 0 UNRESOLVED');
check([...final.z].every(([n,b])=>sha(b)===sha(raw.z.get(n))),'final ordinary output is byte-identical to successful H2 raw output');
const sourceProvenance=json(path.join(EVIDENCE,'namespace-source-provenance.json'));
const classLineage=selected.flatMap(u=>u.original_closure.map(o=>{
 const ordinary=final.z.has(o.entry),accepted=pruned.z.has(o.entry);
 const classStages=stageIds.map(id=>{const s=stages.get(id),b=s.z.get(o.entry);if(!b)return null;return{stage:id,sha256:sha(b),bytes:b.length,strict_status:s.strict?.results.find(r=>r.entry===o.entry)?.status||null,strict_result_inherited_from:id.endsWith('-pruning-input')?id.replace('-pruning-input','-inverse'):null};}).filter(Boolean);
 return{entry:o.entry,source_owner:u.owner,original_sha256:o.sha256,classification:ordinary?'ordinary':accepted?'adapted':'not accepted',accepted_stage:ordinary?'final-ordinary-raw':accepted?'trial02-pruned':null,accepted_sha256:ordinary?sha(final.z.get(o.entry)):accepted?sha(pruned.z.get(o.entry)):null,inverse_type_stage_byte_identical:sha(raw.z.get(o.entry))===sha(inverse.z.get(o.entry)),pruning_stage_byte_identical:accepted?sha(inverse.z.get(o.entry))===sha(pruned.z.get(o.entry)):null,stages:classStages};
}));
const accepted=classLineage.filter(r=>r.classification!=='not accepted');
const ordinary=accepted.filter(r=>r.classification==='ordinary'),adapted=accepted.filter(r=>r.classification==='adapted');
check(ordinary.length===9&&adapted.length===5,'disjoint new ordinary 9 and adapted 5 identities');
const units=selected.map(u=>{
 const classes=classLineage.filter(r=>r.source_owner===u.owner);
 const complete=classes.every(r=>r.classification!=='not accepted');
 return{owner:u.owner,source:u.source,raw:u.raw,raw_sha256:u.raw_sha256,namespace_source:sourceProvenance.source_units.find(r=>r.owner===u.owner),expected:classes.map(r=>r.entry),classification:!complete?'incomplete/unaccepted':classes.every(r=>r.classification==='ordinary')?'wholly ordinary':'wholly adapted',complete_accepted:complete,classes:classes.map(r=>({entry:r.entry,classification:r.classification,accepted_stage:r.accepted_stage,accepted_sha256:r.accepted_sha256})),successful_H2_compiler:true,complete_H2_emitted_closure:true};
});
check(units.filter(u=>u.complete_accepted).length===14,'fourteen complete accepted source units');
check(units.filter(u=>!u.complete_accepted).length===2,'two unaccepted complete-output source units retained');
const pr=json(path.join(EVIDENCE,'trial02-prune-report.json'));
check(pr.status==='PRUNED_PENDING_EXTERNAL_STRICT_GATE','pruner completed and requires its separately saved strict gate');
check(pr.classes.length===14&&pr.classes.every(r=>r.input_sha256===sha(inverse.z.get(r.entry))&&r.output_sha256===sha(pruned.z.get(r.entry))&&r.only_stackmap_attribute_bytes_and_lengths_changed&&r.idempotent),'all fourteen prune/change/no-op receipts agree');
const rejected=json(path.join(EVIDENCE,'trial03-prune-report.json'));
check(rejected.status==='REJECTED'&&commands.find(r=>r.id==='trial03-prune').exit_code===2&&stages.get('trial03-pruned').z.size===0,'new image helper pruning rejection retained with zero emitted classes');
const before=json(path.join(EVIDENCE,'protected-before.json'));
check(before.every(r=>hash(r.path)===r.sha256),'every recorded protected hash unchanged');
const buildFiles=walk(BUILD),buildEntries=buildFiles.map(p=>[path.relative(BUILD,p).replaceAll('\\','/'),fs.readFileSync(p)]);
const buildArchive=zipWrite(path.join(EVIDENCE,'classes/complete-build-snapshot.zip'),buildEntries);
write(path.join(EVIDENCE,'build-archive.json'),{schema:'complete-owned-build-preservation-v1',build_root:rel(BUILD),...buildArchive,scope:'Every current build file, including complete namespace audit JSONL/view, tool classes, candidate classes, snapshots, rejected-stage reports and empty-output-stage inventories elsewhere in evidence.',empty_directories_not_encoded:true});
write(path.join(EVIDENCE,'command-index.json'),{schema:'recorded-process-invocations-v1',commands,target_compiler_hypotheses:3,optional_final_subset_compilations:1,coordinator_invocations:0,not_a_coordinator_report:true,top_level_node_commands:['node decompiled/roundtrip-candidates/render-resource-v7/prepare.cjs','node decompiled/roundtrip-candidates/render-resource-v7/select.cjs','node decompiled/roundtrip-candidates/render-resource-v7/dependencies.cjs','node decompiled/roundtrip-candidates/render-resource-v7/trial01.cjs','node decompiled/roundtrip-candidates/render-resource-v7/namespace-prepare.cjs','node decompiled/roundtrip-candidates/render-resource-v7/trial02.cjs','node decompiled/roundtrip-candidates/render-resource-v7/trial03.cjs','node decompiled/roundtrip-candidates/render-resource-v7/prune.cjs trial02','node decompiled/roundtrip-candidates/render-resource-v7/prune.cjs trial03','node decompiled/roundtrip-candidates/render-resource-v7/final-ordinary.cjs'],top_level_command_provenance:'Conversation/tool receipts; exact spawned executable arguments/exits/stdout/stderr are independently retained in the indexed files. Top-level wrapper commands are not synthetic coordinator invocations.'});
write(path.join(EVIDENCE,'stage-lineage.json'),{schema:'render-resource-v7-complete-class-lineage',classes:classLineage,pruning:{changed_classes:pr.classes.filter(r=>r.input_sha256!==r.output_sha256).length,byte_identical_classes:pr.classes.filter(r=>r.input_sha256===r.output_sha256).length,changed_frames:pr.classes.reduce((n,r)=>n+r.changed_frames,0),pruned_slots:pr.classes.reduce((n,r)=>n+r.pruned_slots,0)},byte_identical_stage_policy:'Copied pruning inputs inherit the saved inverse strict result only after exact per-entry hash equality. No redundant oracle replay. Every changed emitted stage has its own saved strict and supplemental all-facts comparison.'});
write(path.join(EVIDENCE,'trial03-pruned-complete-selected-comparison.json'),{stage:'trial03-pruned',compiler_exit:0,pruner_exit:2,pruner_status:'REJECTED',class_count:0,strict_invoked:false,reason:'No class output was emitted by the rejected candidate-only adaptation; input is fully compared in trial03-inverse-strict-full.json and all-facts.json.',source_units:stages.get('trial03-pruned').inv.source_units,original_error:rejected.error});
write(path.join(OWN,'acceptance.json'),{schema:'render-resource-v7-manual-structural-acceptance-v1',scope:'render-resource-v7',assignment:'9 of EXACT15',ordinary_count:9,adapted_excluding_ordinary_count:5,accepted_identity_count:14,complete_source_units:14,wholly_ordinary_units:9,wholly_adapted_units:5,mixed_units:0,selected_source_units:16,expected_and_H2_emitted_classes:17,unaccepted_identities:3,ordinary,adapted,source_units:units,registration:'Owned manual selected-scope proof/spec registration only; authentic coordinator not invoked, no shared batch manifest or coordinator record created.',frozen_baseline_overlap:[],historical_holder_overlap:[],comparison_policy:'Unchanged RecoveredClassVerifier resolved-class-structure-v1',runtime_or_behavioral_parity:false});
const disclosures={schema:'render-resource-v7-session-disclosures-v1',no_git_commands:true,no_delegation:true,no_downloads:true,no_target_execution:true,no_background_jobs_started:true,no_prior_target_or_fixture_replays:true,rejected_prior_dependency_views_opened:false,helper_lineage:'Owned common/stages orchestration was extended between hypotheses. Current helper bytes are terminally pinned; an exact pre-extension stages.cjs snapshot was not separately frozen. Original per-trial compiler specifications, exact source ZIPs, process receipts, emitted class ZIPs and strict reports are preserved.',orientation_failures:[{tool:'python',result:'Unavailable Windows Store alias; existing orientation-diagnostics.json retains exit 1.'},{tool:'rg shell discovery',result:'Unavailable according to retained conversation checkpoint; exact shell command and exit were not preserved as a standalone evidence log. Dedicated grep/Node/PowerShell were used thereafter.'}],prior_knowledge_boundaries:'The known composite14frame missing-CP and unsupported color metadata scopes were excluded and never replayed. The new image helper independently encountered the same rejection category; no constant-pool insertion, retry, or target adaptation followed its rejection.',historical_jsonl:'Known unavailable historical configuration JSONL streams remain unavailable. New namespace build/restore JSONL streams are completely preserved in complete-build-snapshot.zip.',large_console_read:'A source/fact orientation read produced automatically truncated console output. Full saved facts were consumed from existing JSON files and are retained without deleting any selected differences.',inspection_pins:'All original/oracle/consumed input pins are reported with their actual capture timing; late orientation pins and current-after-only environment pins are not promoted to before-work guarantees.'};
write(path.join(EVIDENCE,'session-disclosures.json'),disclosures);
const protectedPairs=before.map(r=>({path:r.path,absolute_path:abs(r.path).replaceAll('\\','/'),before_sha256:r.sha256,before_bytes:r.bytes,before_utc:r.utc,before_timing:r.timing,after_sha256:hash(r.path),after_bytes:fs.statSync(abs(r.path)).size,after_utc:new Date().toISOString(),unchanged:hash(r.path)===r.sha256,kind:r.path.startsWith(rel(OWN)+'/')||r.path.startsWith(rel(BUILD)+'/')?'owned intermediate/input':'external or pre-existing consumed input'}));
const currentOnly=[process.execPath,...walk(OWN).filter(p=>p.endsWith('.cjs'))].map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size,timing:'current after-only capture during final evidence assembly; not a before-consumption pin'}));
write(path.join(OWN,'protected-hashes.json'),{schema:'render-resource-v7-timed-protected-hashes-v1',pair_count:protectedPairs.length,all_pairs_unchanged:protectedPairs.every(r=>r.unchanged),pairs:protectedPairs,current_after_only:currentOnly,node_version:process.version,limitations:'Preservation is proven only between the recorded capture times. Owned generated inputs are labeled separately from external/pre-existing inputs. Helpers created after this capture are covered by the terminal inventory, not an invented before pin.'});
write(path.join(EVIDENCE,'handoff-validation.json'),{schema:'render-resource-v7-static-handoff-checks-v1',status:'PASS',checks:checks.length,passed_checks:checks,build_files_archived:buildFiles.length,build_archive_sha256:buildArchive.sha256,class_stage_count:stageIds.length,class_stage_readback_complete:true,process_receipt_count:commands.length,new_ordinary:9,new_adapted:5,complete_units:14,protected_pairs:before.length,no_recompiled_oracle_or_transform_replayed:true,validation_boundary:'Static digest/ZIP/closure/report-consistency validation only. No target class loading or execution, no new target compilation, and no oracle/transform replay.'});
const summary={status:'PASS',checks:checks.length,commands:commands.length,build_files:buildFiles.length,ordinary:9,adapted:5,complete_units:14,pruning_changed:pr.classes.filter(r=>r.input_sha256!==r.output_sha256).length,pruning_noops:pr.classes.filter(r=>r.input_sha256===r.output_sha256).length,protected_pairs:before.length,build_archive_sha256:buildArchive.sha256};
fs.writeFileSync(path.join(EVIDENCE,'assembly-stdout.log'),JSON.stringify(summary,null,2)+'\n');
fs.writeFileSync(path.join(EVIDENCE,'assembly-stderr.log'),'');
write(path.join(EVIDENCE,'assembly-receipt.json'),{command:[process.execPath,...process.argv.slice(1)],working_directory:rel(ROOT),helper_sha256:hash(__filename),node_sha256:hash(process.execPath),exit_code:0,stdout_sha256:hash(path.join(EVIDENCE,'assembly-stdout.log')),stderr_sha256:hash(path.join(EVIDENCE,'assembly-stderr.log')),completed_utc:new Date().toISOString(),no_child_processes:true});
console.log(JSON.stringify(summary,null,2));
