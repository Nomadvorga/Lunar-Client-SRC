// Validate saved results and assemble lossless handoff payloads; no compiler or oracle replay.
const c=require('./common.cjs');
const {fs,path,ROOT,OWN,E,BUILD,rel,abs,sha,hash,json,write,walk,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(E,'validation.json')))throw Error('No validation replay');
const check=(ok,message)=>{if(!ok)throw Error(message);};
const selection=json(path.join(E,'selection.json')),units=selection.selected;
const raw=json(path.join(E,'h1-raw-strict-full.json')),inverse=json(path.join(E,'h1-inverse-strict-full.json'));
const compile=json(path.join(E,'commands/h1-compile.result.json'));
check(compile.exit_code===0,'Compiler did not pass');
for(const r of [raw,inverse])check(r.policy==='resolved-class-structure-v1'&&r.selected===8&&r.results.length===8&&r.original_missing===0&&r.unresolved===0&&r.errors.length===0&&!r.target_classes_loaded_or_executed,'Strict report invariant');
check(raw.matched===7&&raw.mismatched===1&&inverse.matched===8&&inverse.mismatched===0,'Unexpected strict result');
const stages={};
for(const id of ['h1-raw','h1-inverse']){
 const inv=json(path.join(E,id+'-inventory.json')),archive=zipRead(inv.archive.path);
 check(inv.missing.length===0&&inv.unexpected.length===0&&inv.files.length===8&&archive.size===8,'Incomplete '+id);
 for(const f of inv.files){const b=archive.get(f.entry);check(b&&sha(b)===f.sha256&&b.length===f.bytes&&classInfo(b).owner+'.class'===f.entry,'Saved stage '+id+' '+f.entry);}
 stages[id]={inventory:rel(path.join(E,id+'-inventory.json')),archive:inv.archive.path,sha256:hash(inv.archive.path),entries:archive.size,closure_complete:true};
}
const audits=fs.readFileSync(path.join(E,'h1-inverse-native/audit.jsonl'),'utf8').trim().split(/\r?\n/).map(s=>JSON.parse(s));
const summary=json(path.join(E,'h1-inverse-native/summary.json'));
check(audits.length===8&&summary.classEntries===8&&summary.inverseTypeMapVisits===1&&summary.byteChangedClasses===8&&summary.allInverseForwardCanonicalIdentity,'Native namespace summary');
for(const key of ['originalJarRead','originalClassBytesRead','visibilityConfigApplied','classSelectionConfigApplied','methodNamesChanged','flagsChanged','codeOrFramesGrafted','computeFrames','literalStringsChanged','targetClassesLoadedOrExecuted'])check(summary[key]===false,'Forbidden native flag '+key);
check(hash(path.join(E,'h1-inverse-native/audit.jsonl'))===summary.auditSha256,'Native audit SHA');
const rawZip=zipRead(stages['h1-raw'].archive),inverseZip=zipRead(stages['h1-inverse'].archive);
const accepted=[],adaptations=[];
for(const u of units){
 check(u.original_closure.length===1&&u.original_closure[0].entry===u.owner+'.class','Unexpected nested closure');
 const entry=u.owner+'.class',r=raw.results.find(x=>x.entry===entry),v=inverse.results.find(x=>x.entry===entry),a=audits.find(x=>x.inputEntry===entry);
 check(r&&v&&a&&v.status==='MATCH'&&r.original_sha256===u.original_closure[0].sha256&&v.original_sha256===r.original_sha256,'Owner/report mismatch');
 check(a.inputSha256===sha(rawZip.get(entry))&&a.outputSha256===sha(inverseZip.get(entry))&&a.inverseForwardCanonicalIdentity&&a.flagChanges.length===0,'Native per-class audit mismatch');
 const ordinary=r.status==='MATCH',bytes=(ordinary?rawZip:inverseZip).get(entry),stage=ordinary?'h1-raw':'h1-inverse';
 check(sha(bytes)===(ordinary?r:v).recompiled_sha256,'Acceptance report bytes');
 accepted.push({owner:u.owner,entry,source_unit:u.source,raw_source_sha256:u.source_sha256,compiler_input:u.compiler_input,compiler_input_sha256:u.compiler_input_sha256,original_sha256:r.original_sha256,accepted_sha256:sha(bytes),bytes:bytes.length,classification:ordinary?'ordinary':'adapted',accepted_stage:stage,strict_report:rel(path.join(E,stage+'-strict-full.json')),compiler_exit:0,complete_source_unit:true,nested_original_entries:[],nested_emitted_entries:[]});
 adaptations.push({entry,raw_sha256:a.inputSha256,inverse_sha256:a.outputSha256,namespace:{invoked:true,inverse_type_map_visits:a.inverseTypeMapVisits,type_identity_noop:a.inverseTypeMapVisits===0,byte_noop:a.inputSha256===a.outputSha256,canonical_input_sha256:a.canonicalInputSha256,canonical_forward_sha256:a.canonicalForwardSha256,inverse_forward_canonical_identity:a.inverseForwardCanonicalIdentity,native_audit:'evidence/h1-inverse-native/audit.jsonl'},name:{invoked:false,status:'NOT_NEEDED_NOT_INVOKED',input_sha256:a.outputSha256,output_sha256:a.outputSha256},frame:{invoked:false,status:'NOT_NEEDED_NOT_INVOKED',input_sha256:a.outputSha256,output_sha256:a.outputSha256},accepted_stage:stage,accepted_sha256:sha(bytes)});
}
check(accepted.filter(x=>x.classification==='ordinary').length===7&&accepted.filter(x=>x.classification==='adapted').length===1,'Acceptance classification');
const acceptedArchive=zipWrite(path.join(E,'classes/accepted-complete-scope.zip'),accepted.map(a=>[a.entry,(a.classification==='ordinary'?rawZip:inverseZip).get(a.entry)]));
write(path.join(E,'accepted-classes.json'),{schema:'render-resource-v9-accepted-v1',status:'COMPLETE_SCOPE_PROPOSED_FOR_COORDINATOR_REVIEW',compiler_hypotheses:1,source_units:8,classes:8,ordinary:7,adapted:1,archive:acceptedArchive,composition:'Per-class selection from two already compared complete eight-class scopes; no new compiler subset or transformation.',rows:accepted});
write(path.join(E,'ordered-adaptations.json'),{schema:'render-resource-v9-ordered-adaptations-v1',order:['successful javac output','candidate-only inverse type namespace','name stage not needed; not invoked','frame stage not needed; not invoked'],native_type_identity_noops:adaptations.filter(a=>a.namespace.type_identity_noop).length,native_byte_noops:adaptations.filter(a=>a.namespace.byte_noop).length,warning:'ASM reserialized all eight classes. Seven zero-visit classes are type-identity no-ops, not byte no-ops. The seven ordinary accepted bytes come directly from raw successful javac output.',rows:adaptations});
const dependency=json(path.join(E,'dependency-inputs.json')),cpEntries=new Set();
for(const d of dependency.ordered_classpath){
 check(hash(d.path)===d.sha256,'Classpath container changed');
 const z=zipRead(d.path);check(z.size===d.entries,'Classpath count');
 for(const[n,b]of z){check(n.endsWith('.class')&&classInfo(b).owner+'.class'===n&&!cpEntries.has(n),'Classpath duplicate/owner '+n);cpEntries.add(n);}
}
for(const u of units)check(!cpEntries.has(u.owner+'.class'),'Selected original on classpath');
const sourceArchive=json(path.join(E,'h1-source-archive.json')),sourceZip=zipRead(sourceArchive.path);
for(const u of units)check(sha(sourceZip.get(u.owner+'.java'))===u.compiler_input_sha256,'Compiler source archive');
const buildFiles=walk(BUILD),buildSnapshot=zipWrite(path.join(E,'classes/complete-build-snapshot.zip'),buildFiles.map(p=>[path.relative(BUILD,p).replaceAll('\\','/'),fs.readFileSync(p)]));
write(path.join(E,'complete-build-snapshot.json'),{schema:'render-resource-v9-build-snapshot-v1',ignored_build_directory:rel(BUILD),files:buildFiles.length,archive:buildSnapshot,includes:'All genuine tool classes, classpath namespace base, actual compiler inputs, raw emitted classes, adapted emitted classes and native tool outputs present in the owned ignored build.',snapshot_source_files:buildFiles.map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size}))});
const commands=walk(path.join(E,'commands')).filter(p=>p.endsWith('.command.json')).map(p=>{const cmd=json(p),result=json(p.replace('.command.json','.result.json'));check(Number.isInteger(result.exit_code)&&!result.error,'Unknown native child exit');check(hash(p)===result.command_sha256&&hash(p.replace('.command.json','.stdout.log'))===result.stdout_sha256&&hash(p.replace('.command.json','.stderr.log'))===result.stderr_sha256,'Command receipt drift');return{...cmd,result};});
check(commands.length===6,'Unexpected native invocation count');
const wrappers=walk(path.join(E,'wrappers')).filter(p=>p.endsWith('.result.json')).map(p=>json(p));
check(wrappers.length===5&&wrappers.every(x=>x.exit_code===0),'Historical orchestration wrapper count/exit');
write(path.join(E,'validation.json'),{schema:'render-resource-v9-validation-v1',validated_utc:new Date().toISOString(),status:'PASS',no_compiler_or_oracle_or_transform_replayed:true,stages,accepted_archive:acceptedArchive.path,accepted_archive_sha256:acceptedArchive.sha256,source_units:8,original_classes:8,emitted_classes:8,nested_classes:0,ordinary:7,adapted:1,classpath_entries:cpEntries.size,all_classpaths_duplicate_free:true,selected_classpath_overlap:[],checked_complete_build_archive:buildSnapshot.path,checked_complete_build_archive_sha256:buildSnapshot.sha256,native_invocations:commands.map(cmd=>({id:cmd.id,kind:cmd.kind,executable:cmd.executable,argv:cmd.argv,expanded_arguments:cmd.expanded_arguments,exit_code:cmd.result.exit_code,command_sha256:hash(path.join(E,'commands',cmd.id+'.command.json')),result_sha256:hash(path.join(E,'commands',cmd.id+'.result.json'))})),invocation_counts:{materially_new_target_hypotheses:1,optional_passing_subset_compiles:0,target_compiler:1,strict_oracle:2,candidate_namespace_restoration:1,name_transform:0,frame_transform:0,new_tool_compilations:0,replayed_historical_jobs:0,toolchain_version_children:2,total_native_children:6,historical_durable_node_wrappers:5},historical_wrappers:wrappers});
console.log(JSON.stringify({validation:'PASS',accepted_classes:8,ordinary:7,adapted:1,native_children:6,accepted_archive_sha256:acceptedArchive.sha256,build_archive_sha256:buildSnapshot.sha256},null,2));
