'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs');
const own=L.owned,cfg=L.load(own+'/config.json');
const direct=p=>JSON.parse(L.fs.readFileSync(L.abs(p),'utf8'));
const parsed=C.parse(L.input(own+'/original-classes/'+cfg.entry));
const raw=L.input(own+'/sources-raw/'+cfg.owner+'.java');
L.check(raw.equals(L.input(cfg.source,cfg.selected.raw)),'Exact raw-source copy');
const trial=L.load(own+'/trials/raw-standard-jdk17-summary.json');
const receipt=L.load(own+'/commands/compile-raw-standard-jdk17.json');
const stderr=L.read(receipt.stderr),stdout=L.read(receipt.stdout);
L.check(receipt.exit_code===1&&trial.exit===1&&trial.emitted.length===0,'Preserved actual compiler failure');
L.check(L.walk(L.build+'/trials/raw-standard-jdk17/classes').length===0,'No generated or supplied target output');
L.check((stderr.match(/error: unreported exception IOException; must be caught or declared to be thrown/g)||[]).length===5&&stderr.includes('5 errors'),'Exactly five genuine compiler diagnostics');
const diagnostics=[
  {source_line:49,method:'read',descriptor:'([BII)I',original_pc:83,opcode:'invokevirtual',callee:'java/io/InputStream.read:([B)I'},
  {source_line:54,method:'read',descriptor:'([BII)I',original_pc:135,opcode:'invokevirtual',callee:'java/io/InputStream.close:()V'},
  {source_line:73,method:'available',descriptor:'()I',original_pc:22,opcode:'invokevirtual',callee:'java/io/InputStream.available:()I'},
  {source_line:94,method:'close',descriptor:'()V',original_pc:4,opcode:'invokevirtual',callee:'java/io/InputStream.close:()V'},
  {source_line:95,method:'close',descriptor:'()V',original_pc:8,opcode:'invokespecial',callee:'java/io/InputStream.close:()V'}
];
for(const row of diagnostics){
  L.check(stderr.includes('.java:'+row.source_line+': error:'),'Compiler source diagnostic '+row.source_line);
  const method=parsed.methods.find(m=>m.name===row.method&&m.descriptor===row.descriptor);
  L.check(method&&method.exceptions.length===0&&method.code.exception_table.length===0,'Original exception structure '+row.source_line);
  L.check(method.code.code[row.original_pc]===(row.opcode==='invokevirtual'?0xb6:0xb7),'Original invocation opcode '+row.source_line);
}
const javap=L.read(own+'/commands/javap-original.stdout.txt');
const instructionRows=javap.split(/\r?\n/).filter(line=>/^\s*\d+:\s+[a-z][a-z0-9_]*\b/.test(line));
L.check(instructionRows.length===195,'Independently counted 195 javap instructions');
L.check(parsed.methods.length===9&&parsed.fields.length===5,'Original complete member inventory');
L.check(parsed.methods.every(m=>m.exceptions.length===0&&m.code.exception_table.length===0),'Every method has empty declared Exceptions and handlers');
const platformReceipt=L.load(own+'/commands/javap-platform-io-jdk17.json');
const lombokReceipt=L.load(own+'/commands/javap-genuine-lombok-generated.json');
L.check(platformReceipt.exit_code===0&&lombokReceipt.exit_code===0,'Completed platform inspections retained');
const platform=L.read(platformReceipt.stdout),lombokText=L.read(lombokReceipt.stdout);
L.check(platform.includes('public int read(byte[]) throws java.io.IOException;'),'Real platform read checked contract');
L.check(platform.includes('public int available() throws java.io.IOException;'),'Real platform available checked contract');
L.check(platform.includes('public void close() throws java.io.IOException;'),'Real platform close checked contract');
L.check(platform.includes('public synchronized void write(byte[], int, int);'),'ByteArrayOutputStream.write is not an added checked-exception cause');
L.check(lombokText.includes('value=Ljava/lang/annotation/RetentionPolicy;.CLASS'),'Correct saved javap descriptor form');
const lombokJar=C.zip(L.input(cfg.lombok)),generated=lombokJar.get('lombok/Generated.class');
L.check(generated.length===420&&L.sha(generated)==='c06c360b68ff84263faf2108427b9a76cecac033a274fd5d5472094f32f668d9','Genuine exact annotation bytes');

const frontier=L.load('decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json');
const selection=frontier.selections.find(x=>x.rank===3&&x.owner===cfg.owner);
L.check(selection&&selection.metrics.methods===9&&selection.metrics.instructions===195,'Exact Task41 selection3');
const review=L.load('decompiled/agent45-wave2/41-dependency-frontier/source-review.json').reviews.find(x=>x.owner===cfg.owner);
const history=L.load('decompiled/agent45-wave2/41-dependency-frontier/history-screen.json').selections.find(x=>x.owner===cfg.owner);
L.check(review.flags.checked_io_without_declaration&&history.hits.length===0,'Prior source barrier and bounded history');
const oldFailureBytes=L.input('decompiled/agent45-wave2/41-dependency-frontier/prior-failure-evidence.json');
L.check(!oldFailureBytes.toString('utf8').includes(cfg.owner),'No target row in Task41 prior-failure record');
const dependencies=selection.dependencies.map(d=>({owner:d.owner,resolution:d.resolution,origins:d.exact_origins,occurrences:d.occurrences,credit:0}));
L.check(dependencies.length===7&&dependencies.filter(d=>d.resolution==='PLATFORM').length===6&&dependencies.filter(d=>d.resolution==='SUPPLIED').length===1,'Exact direct typed dependency universe');
L.json(own+'/dependency-lineage.json',{
  target:cfg.owner,typed_dependency_count:7,platform_dependency_count:6,supplied_dependency_count:1,original_dependency_count:0,
  task41_evidence:'decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json',dependencies,
  actual_target_compile_classpath:[cfg.lombok],original_jar_on_target_compile_classpath:false,
  annotation:{entry:'lombok/Generated.class',bytes:generated.length,sha256:L.sha(generated),jar:cfg.lombok,retention:'CLASS',annotation_processing:false},
  platform:{jdk:cfg.jdk17,module_image:cfg.jdk17+'/lib/modules',release_signatures:cfg.jdk17+'/lib/ct.sym',io_api_receipt:own+'/commands/javap-platform-io-jdk17.json'},
  direct_dependency_extraction_reused:true,compiler_resolution_newly_measured:true,unresolved_supplier_diagnostics:0,source_stubs:[],supplier_credit:0,
  limits:'Direct typed dependencies and genuine compile input lineage only. Not a transitive runtime dependency or source recovery claim.'
});
L.json(own+'/source-repair-decision.json',{
  status:'NO_FAITHFUL_SOURCE_ONLY_REPAIR_ESTABLISHED',raw_source:{path:own+'/sources-raw/'+cfg.owner+'.java',bytes:raw.length,sha256:L.sha(raw)},
  raw_source_modified:false,repaired_source:null,diagnostic_to_original_calls:diagnostics,
  original_invariants:{declared_method_exceptions:'empty in all nine methods',exception_tables:'empty in all nine methods',synchronized_methods:['read()I','read([BII)I','mark(I)V','reset()V']},
  considered_but_not_executed:[
    {change:'Add throws IOException',reason:'Would invent method Exceptions metadata absent from the pinned original; not applied.'},
    {change:'Catch/wrap or sneaky-throw helper / @SneakyThrows lowering',reason:'Would introduce handler/helper instructions or members not present in the original; no such structural source repair is established.'},
    {change:'Weaken platform signatures or supply replacement InputStream/owner stubs',reason:'Would replace genuine compiler inputs; prohibited and not used.'},
    {change:'Use original target bytes as emitted output or copy original method/frame bytes',reason:'Would substitute original implementation for compiler output; prohibited and not used.'},
    {change:'Suppress checked-exception errors / force emission despite compiler errors',reason:'Not an established faithful source repair or ordinary successful target compilation; not attempted or credited.'},
    {change:'Frame pruning',reason:'No candidate class exists and the blocker is a source exception-check failure, so frame adaptation cannot be applied.'}
  ],
  qualification:'This is a measured blocker for the exact standard JDK17 trial. It is not a proof that every possible compiler/source lowering is impossible.',
  next_action:'Any future separately authorized attempt must identify a faithful source/compiler lowering preserving empty original Exceptions/handler structure, retain this failure, use a distinct trial, and pass both unchanged exact-scope verifiers before recommending recovery.'
});
L.json(own+'/compiler-blocker.json',{
  schema:'buffered-stream-exact-compiler-blocker-v1',status:'COMPILE_FAILED_NO_EMISSIONS',trial:'raw-standard-jdk17',
  source:{path:own+'/sources-raw/'+cfg.owner+'.java',bytes:raw.length,sha256:L.sha(raw)},
  receipt:own+'/commands/compile-raw-standard-jdk17.json',compiler_exit:1,diagnostic_count:5,diagnostics,
  stdout:{path:receipt.stdout,bytes:Buffer.byteLength(stdout),sha256:L.sha(Buffer.from(stdout))},
  stderr:{path:receipt.stderr,bytes:Buffer.byteLength(stderr),sha256:L.sha(Buffer.from(stderr))},
  output_directory:L.build+'/trials/raw-standard-jdk17/classes',output_files:[],emitted_classes:0,
  source_repair:null,intermediate_compiler_class:null,final_candidate:null,strict_comparison_performed:false,
  ordinary_recommendation:0,adapted_recommendation:0,target_execution:false
});
const strict={};
for(const label of ['current','historical']){
  const p=cfg.tools[label],bytes=L.input(p),expected=label==='current'?'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87':'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
  L.check(L.sha(bytes)===expected,'Unchanged required verifier '+label);
  L.check(bytes.equals(L.input(own+'/tools/'+label+'/RecoveredClassVerifier.java')),'Exact verifier copy '+label);
  strict[label]={status:'NOT_RUN_NO_COMPILER_OUTPUT',source:p,sha256:expected,source_unchanged:true,compiled:false,invocations:0,report:null,matched:null,mismatched:null,unresolved:null,required_scope:[cfg.entry]};
}
L.json(own+'/strict/not-run.json',{schema:'buffered-stream-strict-not-run-v1',status:'NO_CANDIDATE',reason:'The isolated target compiler exited 1 and emitted no classfiles. An original evidence snapshot is not an emitted candidate.',verifiers:strict,success_requires_both_unchanged_gates:true,strict_success_claimed:false});

const ids=L.load(own+'/admitted-identities-head020.json'),identityMap=new Map(ids.map(x=>[x.entry,x]));
let head=cfg.admissions.head;
const ledgerRoot='decompiled/roundtrip-candidates/coordinator-admissions-v10';
const newest=L.fs.readdirSync(L.abs(ledgerRoot)).filter(x=>/^admissions-\d+\.json$/.test(x)).sort();
const refresh=[];
const counts=()=>({ordinary:[...identityMap.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...identityMap.values()].filter(x=>x.pipeline==='adapted').length,union:identityMap.size});
for(const file of newest.filter(x=>Number(x.match(/\d+/)[0])>20)){
  const p=ledgerRoot+'/'+file,admission=L.load(p);L.check(admission.previous.path===head,'Refresh predecessor');L.input(admission.previous.path,admission.previous);
  const contribution=JSON.parse(L.input(admission.contribution.path,admission.contribution));let rows;for(const key of ['classes','accepted','entries','rows'])if(Array.isArray(contribution[key])){rows=contribution[key];break;}L.check(rows,'Refresh identities');
  for(const row of rows){const label=row.pipeline||row.classification,pipeline=/^ordinary(?:$|-)/.test(label)?'ordinary':/^adapted(?:$|-)/.test(label)?'adapted':null;L.check(pipeline&&!identityMap.has(row.entry),'Refresh unique identity');identityMap.set(row.entry,{entry:row.entry,pipeline,authority:admission.contribution.path});}
  const current=counts();L.check(Object.keys(current).every(key=>current[key]===admission.current[key]),'Refresh totals');head=p;refresh.push({head,...current});
}
L.check(!identityMap.has(cfg.entry),'Target remains non-admitted');
L.json(own+'/latest-disjointness.json',{checked_at_utc:new Date().toISOString(),launch_head:cfg.admissions.head,launch_counts:cfg.admissions.counts,head,counts:counts(),selected_entry:cfg.entry,selected_already_admitted:false,refresh,admissions_written:0,reservations_consumed:0,qualification:'Read-only admitted-identity join; no admission or other source proof is reviewed or credited.'});

const receipts=L.walk(own+'/commands').filter(p=>p.endsWith('.json')).map(p=>({path:p,...L.load(p)}));
for(const r of receipts){L.input(r.stdout);L.input(r.stderr);L.check(r.signal===null&&r.error===null,'No native process interruption');L.check(r.exit_code===(r.name==='compile-raw-standard-jdk17'?1:0),'Actual native exit '+r.name);}
L.check(receipts.length===10,'Ten actual native receipts');
L.json(own+'/commands.json',{schema:'buffered-stream-actual-native-command-index-v1',commands:receipts.map(r=>({receipt:r.path,name:r.name,executable:r.executable,args:r.args,exit_code:r.exit_code,stdout:r.stdout,stderr:r.stderr})),native_invocations:10,target_compile_invocations:1,static_disassemblies:3,toolchain_version_invocations:6,helper_compiler_invocations:0,verifier_invocations:0,pruner_invocations:0,duplicate_completed_compiler_trials:0});
const pinRows=[...L.pins.values()];for(const row of pinRows)L.input(L.abs(row.path),row);
L.json(own+'/input-preservation.json',{schema:'buffered-stream-input-preservation-v1',status:'PASS',checked_at_utc:new Date().toISOString(),recorded_inputs_rechecked:pinRows.length,changed:[],qualification:'Current bytes of the recorded inputs are unchanged. Initial orientation preceded the first pins. No claim is made that unrelated concurrent workspace files were inventoried.'});
const result={
  schema:'agent45-wave2-buffered-stream-recovery-v1',task:52,date:'2026-12-01',status:'COMPILE_FAILED_CHECKED_IO_NO_RECOVERY',
  target:{owner:cfg.owner,entry:cfg.entry,original:{archive:cfg.jarPath,bytes:cfg.selected.original.bytes,sha256:cfg.selected.original.sha256},complete_original_owner_closure:[cfg.entry],fields:5,methods:9,instructions:195,declared_exceptions_in_all_methods:[],exception_handler_count:0},
  source:{raw_original_path:cfg.source,owned_copy:own+'/sources-raw/'+cfg.owner+'.java',bytes:raw.length,sha256:L.sha(raw),modified:false,repaired:null},
  recommendation:{count:0,ordinary:0,adapted:0,complete_recovered_source_units:0,classification:null,reason:'One genuine isolated compiler attempt failed with five unreported IOException diagnostics and emitted no classfiles. No faithful exception-preserving source repair was established.'},
  hashes:{original_sha256:cfg.selected.original.sha256,raw_source_sha256:L.sha(raw),repaired_source_sha256:null,raw_compiler_output_sha256:null,intermediate_sha256:null,final_sha256:null,missing_hash_reason:'No repaired source, intermediate compiler class or final candidate was produced.'},
  compiler:{trial:'raw-standard-jdk17',exit:1,diagnostics:5,emitted_classes:0,emitted_owner_closure:[],receipt:own+'/commands/compile-raw-standard-jdk17.json',argument_file:own+'/arguments/raw-standard-jdk17.nul',input_manifest:own+'/trials/raw-standard-jdk17-inputs.json',classpath:[cfg.lombok],original_target_on_classpath:false,source_stubs:[],annotation_processing:false,implicit_source_compilation:false},
  compiler_blocker:own+'/compiler-blocker.json',source_repair_decision:own+'/source-repair-decision.json',
  verifiers:strict,adaptation:{performed:false,pruner_invocations:0,original_frames_or_bodies_copied:false,compute_frames_or_maxs:false,byte_audit:null,reason:'No compiler-emitted candidate exists to adapt or audit.'},
  dependency_lineage:own+'/dependency-lineage.json',supplier_credit:0,
  baseline:{head:cfg.admissions.head,counts:cfg.admissions.counts},latest_disjointness:{path:own+'/latest-disjointness.json',head,counts:counts(),target_absent:true},
  measurements:{new_target_compiler_trials:1,compiler_successes:0,new_target_classfiles:0,static_disassemblies:3,toolchain_version_calls:6,strict_verifier_calls:0,frame_transformations:0,helper_readback_failures:1,duplicate_completed_compiler_trials:0,recorded_input_pins_rechecked:pinRows.length},
  prior_evidence:{frontier:'decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json',selection_rank:3,history:'decompiled/agent45-wave2/41-dependency-frontier/history-screen.json',prior_failure_evidence:'decompiled/agent45-wave2/41-dependency-frontier/prior-failure-evidence.json',target_history_hits:0,qualification:history.qualification},
  failures_preserved:own+'/recovery-log.json',owned_paths:[own,L.build],shared_writes:0,admissions_written:0,reservations_consumed:0,network:false,target_execution:false,native_library_execution:false,nested_agents:false,git_mutations:false,installations:false,
  original_implementation_substituted_for_compiler_output:false,whole_client_readiness:'UNKNOWN',
  limitations:['The 195-instruction original and dependency parsing establishes static facts, not a recovered implementation.','The exact tested compiler/source combination is blocked; no universal impossibility claim is made about future explicitly reviewed lowerings.','No strict outcome exists because no candidate exists. Pinned verifier hashes are lineage, not comparison results.','No ordinary or adapted identity is recommended or admitted.'],
  next_action:'Preserve this blocker. Any later separately authorized source/compiler-lowering attempt must retain empty original Exceptions and handler structure, record a distinct trial, and pass both unchanged complete-scope verifiers. Do not rerun this identical completed compiler trial to recover its saved result.',
  changed_files:'Set to every exact owned output path by seal.cjs.'
};
L.json(own+'/result.json',result);
L.json(own+'/final-checks.json',{schema:'buffered-stream-recovery-final-checks-v1',status:'BLOCKER_EVIDENCE_PASS',target_recovery_proven:false,recommendation:0,original_hash_checked:true,raw_source_hash_checked:true,exact_original_singleton_closure:true,original_members:{fields:5,methods:9,instructions:195,all_method_throws_empty:true,all_exception_tables_empty:true},raw_source_unchanged:true,genuine_lombok_annotation_checked:true,complete_compiler_output_files:[],compiler_exit:1,compiler_diagnostics:5,diagnostic_original_call_mappings:5,actual_native_receipts:10,strict_calls:0,pruner_calls:0,source_repair_applied:false,helper_failure_recovered_from_saved_outputs:true,input_pins_unchanged:pinRows.length,latest_disjointness:{head,counts:counts()},only_authorized_output_roots:[own,L.build]});
console.log(JSON.stringify({status:'BLOCKER_EVIDENCE_PASS',recommendation:0,original_methods:9,original_instructions:195,compiler_exit:1,diagnostics:5,emitted_classes:0,native_receipts:10,strict_calls:0,pins_unchanged:pinRows.length,head},null,2));
