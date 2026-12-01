const fs=require('fs'), path=require('path'), crypto=require('crypto');
const root=path.resolve(__dirname,'../../../..');
const own=path.relative(root,__dirname).replaceAll('\\','/');
const parent=path.dirname(own).replaceAll('\\','/');
const build='fabric-mod/build/agent45-wave2/03-f3-recovery/attempt-02';
const abs=p=>path.resolve(root,p);
const read=p=>JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/,''));
const hash=p=>crypto.createHash('sha256').update(fs.readFileSync(abs(p))).digest('hex');
const pin=p=>({path:p.replaceAll('\\','/'),sha256:hash(p),bytes:fs.statSync(abs(p)).size});
const write=(p,x)=>{fs.mkdirSync(path.dirname(abs(p)),{recursive:true});fs.writeFileSync(abs(p),JSON.stringify(x,null,2)+'\n');};
const check=(v,m)=>{if(!v)throw new Error(m);};
const copy=(from,to)=>{fs.mkdirSync(path.dirname(abs(to)),{recursive:true});check(!fs.existsSync(abs(to)),'Refuse overwrite '+to);fs.copyFileSync(abs(from),abs(to));check(hash(from)===hash(to),'Copy mismatch '+to);return pin(to);};
check(!fs.existsSync(abs(parent+'/inventory.json')),'Already finalized; do not replay');
const selection=read(own+'/selection.json');
const emissions=read(own+'/emitted-classes.json');
const strict=read(own+'/evidence/strict-01.json');
const calls=read(own+'/commands.json');
const admissions=read(own+'/admissions.json');
const metadata=read(own+'/evidence/original-metadata.json');
check(emissions.compiler_exit===0&&emissions.matches_complete_owner,'Compilation/closure failed');
check(strict.selected_scope_matches&&strict.matched===1&&strict.selected===1&&strict.results.length===1,'Strict scope failed');
check(strict.results[0].entry===selection.selected&&strict.results[0].differences.length===0,'Strict identity/diff failed');
check(!admissions.selected_admitted&&admissions.total===667,'Admission exclusion failed');
const before=read(own+'/protected-inputs-before.json');
const endpoints=before.inputs.map(p=>({before:p,after:pin(p.path),equal:hash(p.path)===p.sha256}));
write(own+'/protected-inputs-after.json',{inputs:endpoints,changed:endpoints.filter(p=>!p.equal),qualification:'Endpoint hashes cover explicitly pinned inputs only; read-only orientation occurred before first pins. Dispatch is coordinator-owned evolving metadata; any observed drift is retained.'});
check(endpoints.filter(p=>!p.equal&&!p.before.path.endsWith('/dispatch.json')).length===0,'Protected substantive input drift');
const classArtifact=copy(emissions.emitted[0].path,own+'/artifacts/classes/'+selection.selected);
const relSource=selection.selected.replace(/\.class$/,'.java');
const rawArtifact=copy('decompiled/render-complete/raw/'+relSource,own+'/upstream/raw/'+relSource);
const readableArtifact=copy('decompiled/render-complete/readable/'+relSource,own+'/upstream/readable/'+relSource);
check(readableArtifact.sha256===selection.source_sha256,'Candidate differs from readable input');
const priorFiles=[parent+'/recover.cjs',parent+'/inspect-original.ps1',parent+'/evidence/orientation-diagnostics.json'];
check(hash(priorFiles[0])==='82e300307d69761c8c4e3abf52ceeb7b6445e1463ea74240eb07955c7f35bfe0','Previous driver altered');
check(hash(priorFiles[1])==='4d2f86567f2e7a3ba4674bd9254c9e3d847096e426f344c8cfa944bf12acfbe8','Previous inspector altered');
const methods=[
 {name:'<init>',descriptor:'(DDLjava/lang/String;)V',code_offsets:[0,20],source_lines:[12,17],evidence_lines:[54,76],field_store_offsets:[6,11,17]},
 {name:'CROHIICRHROROICCHOIROICICHIHHC',descriptor:'()D',code_offsets:[0,4],source_lines:[19,22],evidence_lines:[78,87],field:'CICRORCOHICRHRCHHRIOOIIOIIOOOI',field_read_offset:1},
 {name:'IOHCCRORIHHICIICCRRRIIIRHHOICC',descriptor:'()D',code_offsets:[0,4],source_lines:[24,27],evidence_lines:[89,98],field:'IROIHIHCCIHOCIHCOIHRIRRROCHHCR',field_read_offset:1},
 {name:'bridge$getName',descriptor:'()Ljava/lang/String;',code_offsets:[0,4],source_lines:[29,32],evidence_lines:[100,109],field:'RCRRHCHOICIOCHOOOOCOHIIIIRHORI',field_read_offset:1}
];
const fields=[{name:'CICRORCOHICRHRCHHRIOOIIOIIOOOI',descriptor:'D',flags:['private','final']},{name:'IROIHIHCCIHOCIHCOIHRIRRROCHHCR',descriptor:'D',flags:['private','final']},{name:'RCRRHCHOICIOCHOOOOCOHIIIIRHORI',descriptor:'Ljava/lang/String;',flags:['private','final']}];
const excerpts=[];
for(const [name,start,end] of [['javap-selected',41,110],['javap-profiler-list-owner',2021,2141],['javap-module',1752,1761]]){
 const p=own+'/evidence/'+name+'.stdout.txt';const lines=fs.readFileSync(abs(p),'utf8').split(/\r?\n/);
 excerpts.push({path:p,line_start:start,line_end:end,text:lines.slice(start-1,end).join('\n')});
}
const owner=selection.selected.slice(0,-6);
write(own+'/bytecode-evidence.json',{
 original:metadata.records.find(x=>x.entry===selection.selected),owner,fields,methods,
 dependencies:[{...metadata.records.find(x=>x.entry===selection.dependency),role:'Genuine original compiler interface supplier only; not recovered',included_in_emissions:false}],
 ownership:[
  {owner:owner.slice(0,owner.lastIndexOf('/'))+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',method:'<clinit>',descriptor:'()V',evidence:own+'/evidence/javap-profiler-list-owner.stdout.txt',new_offsets:[7,25,43,61,79,97,116,135,154,173,192,211],first_constructor_offset:19,list_of_offset:227,source:'decompiled/render-complete/readable/'+owner.slice(0,owner.lastIndexOf('/'))+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java',source_line:23,confidence:'exact static original Code operands; runtime activation not established'},
  {owner:owner.split('/').slice(0,-2).join('/')+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',method:'getId',descriptor:'()Ljava/lang/String;',ldc_offset:0,areturn_offset:2,value:'F3_DISPLAY',evidence:own+'/evidence/javap-module.stdout.txt',evidence_lines:[1752,1761]}
 ],excerpts,source_repairs:[],candidate_postprocessing:[],nested_classes:[]
});
const compact={...strict};delete compact.original_only;compact.full_report=pin(own+'/evidence/strict-01.json');write(own+'/evidence/strict-selected.json',compact);
const compilerCall=calls.find(c=>c.id==='compile-hypothesis-01');
const strictCall=calls.find(c=>c.id==='strict-hypothesis-01');
const oracle=before.inputs.find(x=>x.path==='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const helper=before.inputs.find(x=>x.path==='fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java');
const scope={
 schema:'agent45-wave2-task03-f3-recovery-v1',task:3,attempt:'attempt-02',
 status:'ONE_ORDINARY_CANDIDATE_PENDING_COORDINATOR_REVIEW',new_proof_obtained:true,
 baseline:{...pin(admissions.latest),ordinary:335,adapted:332,union:667,changed:false},
 proposal:{ordinary:1,adapted:0,complete_source_units:1,whole_modules:0,admitted_to_shared_baseline:false},
 owner,selected_entry:selection.selected,complete_original_owner:[selection.selected],complete_emitted_owner:emissions.emitted.map(e=>e.entry),
 fields,methods,original:metadata.records.find(x=>x.entry===selection.selected),
 source:{...pin(selection.source),upstream_readable:readableArtifact,upstream_raw:rawArtifact,byte_identical_to_readable:true,source_repairs:[]},
 emitted_identities:[{...emissions.emitted[0],durable_copy:classArtifact}],
 dependencies:{classpath:['lunar-original.jar'],selected_implementation_hidden:true,original_interface_supplier:selection.dependency,supplier_recovery_count:0,compiler_view_aliases:0,namespace_exclusions:pin(own+'/namespace-exclusions.json')},
 compilation:{exit:compilerCall.exit_code,hypotheses:1,compiler_version:'Temurin 17.0.19+10',release:17,argv:read(own+'/compiler-arguments.json'),receipt:pin(own+'/commands.json'),errors:0,warnings:0,stderr:compilerCall.stderr,postprocessing:[]},
 strict:{exit:strictCall.exit_code,selected:strict.selected,matched:strict.matched,mismatched:strict.mismatched,unresolved:strict.unresolved,original_missing:strict.original_missing,original_only:strict.original_only_count,errors:strict.errors,policy:strict.policy,verifier:oracle,compiler_worker:helper,full_report:pin(own+'/evidence/strict-01.json'),results:strict.results},
 commands:{native_or_static_child_processes:calls.length,target_compiler_invocations:1,strict_invocations:1,all_native_exits_zero:calls.every(c=>c.exit_code===0),ledger:pin(own+'/commands.json'),orchestration_failures_retained:[own+'/evidence/setup-diagnostics.json',parent+'/evidence/orientation-diagnostics.json',own+'/attempt-context.json']},
 evidence:{admissions:pin(own+'/admissions.json'),bytecode:pin(own+'/bytecode-evidence.json'),protected_inputs_before:pin(own+'/protected-inputs-before.json'),protected_inputs_after:pin(own+'/protected-inputs-after.json'),prior_attempt_files:priorFiles.map(pin)},
 protections:{shared_writes:0,network_calls:0,nested_agents:0,private_data_access:0,target_executions:0,native_library_executions:0,substantive_protected_input_changes:0,dispatch_drift:endpoints.some(p=>!p.equal&&p.before.path.endsWith('/dispatch.json'))},
 limitations:[...strict.limits,'Class bytes differ: original includes debug-line metadata; this is structural equality under the unchanged oracle policy, not byte identity.','One profiler-list value owner only; F3 renderer, list accumulator, selector/configuration, module behavior, client runtime and pixel parity are not recovered or proven here.','Compiler namespace handling excludes exact original classpath entries; no binary-name alias or candidate transformation is used.','Supplier interface remains original bytecode and counts as zero recovered identities.','Coordinator baseline remains 667 until a separate admission; this is a reviewable ordinary candidate.','A setup-only admission counting failure and the earlier incomplete attempt are preserved.','Hashes were captured after initial read-only orientation; endpoint equality is not historical first-read proof.'],
 next_action:'Coordinator independently verify saved inputs, complete one-class owner and strict receipt; optionally rebuild using exact recorded compile arguments before deciding admission.',
 changed_roots:[parent,'fabric-mod/build/agent45-wave2/03-f3-recovery'],
 exact_changed_files:'inventory.json lists every owned file except itself, including preserved prior-attempt files; newly created attempt-02 files and root report/result/inventory are the deliverable.',
 inventory:parent+'/inventory.json'
};
write(own+'/result.json',scope);write(parent+'/result.json',scope);
const report=`# Task 03: F3 Display profiler-list helper recovery\n\n**One ordinary candidate, one complete singleton owner; pending coordinator review.** The isolated compiler exited 0 and emitted exactly one class. The unchanged strict verifier exited 0: **1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing**. No shared admission was changed.\n\n## Selected identity and baseline\n\n\`${selection.selected}\`\n\nThe latest supplied baseline, admissions-017, was reconstructed from the hash-checked cycle-v8 index, v9 contributions and all 17 v10 admission records: **667 distinct identities (335 ordinary, 332 adapted)**. The selected identity is absent. Five previously admitted F3 graph helpers were excluded; see \`attempt-02/admissions.json\`. This is the minimal profiler-list value owner, with no original nested classes. Coordinates and Direction were not selected. The dispatch entry read was \`dispatch.json#/workers/2\`, originally marked gateway_error.\n\n## Original bytecode and exact scope\n\nOriginal SHA-256: \`${strict.results[0].original_sha256}\` (987 bytes; major 61, minor 0). Candidate SHA-256: \`${classArtifact.sha256}\` (905 bytes). Source is copied byte-for-byte from the existing readable navigation file (SHA-256 \`${selection.source_sha256}\`); raw and readable snapshots and hashes are retained separately. No source repair or classfile postprocessing was applied.\n\n| Member | Exact JVM descriptor | Original Code offsets |\n| --- | --- | --- |\n| constructor | \`(DDLjava/lang/String;)V\` | 0–20; field stores 6, 11, 17 |\n| CROHIICRHROROICCHOIROICICHIHHC | \`()D\` | 0–4 |\n| IOHCCRORIHHICIICCRRRIIIRHHOICC | \`()D\` | 0–4 |\n| bridge$getName | \`()Ljava/lang/String;\` | 0–4 |\n\nThree private final fields preserve exact original names and descriptors: \`CICRORCOHICRHRCHHRIOOIIOIIOOOI:D\`, \`IROIHIHCCIHOCIHCOIHRIRRROCHHCR:D\`, \`RCRRHCHOICIOCHOOOOCOHIIIIRHORI:Ljava/lang/String;\`. The original profiler renderer's \`<clinit>()V\` creates twelve entries of this exact helper, beginning at offset 7 with constructor offset 19, and calls \`List.of\` at 227. The adjacent F3 module \`getId()Ljava/lang/String;\` loads F3_DISPLAY at 0 and returns at 2. Full static disassemblies and exact source/evidence lines are in \`attempt-02/bytecode-evidence.json\`. This is static subsystem provenance, not runtime activation proof.\n\n## Actual compiler and strict measurements\n\nTarget compiler: installed Temurin 17.0.19+10, release 17, \`-proc:none -implicit:none -g:none -encoding UTF-8\`, explicitly empty sourcepath, original JAR as the only classpath, 512 MiB heap. The unchanged OriginalSourceCompiler worker uses three exact lookup-only exclusions: two class/package ancestor collisions and the selected original implementation. No supplier or alias is counted as recovery. The genuine original profiler interface supplies compile-time declarations only. Exact classpath exclusions are saved in \`attempt-02/namespace-exclusions.json\`.\n\nStrict tool: installed Java 21.0.11+10 runs the unchanged RecoveredClassVerifier source, SHA-256 \`${oracle.sha256}\`, policy \`resolved-class-structure-v1\`. It compares the complete actual compiler output against the original 17,432-class JAR; 17,431 original-only entries remain outside the selected comparison. The full report, including original-only identities and stated oracle limitations, is retained.\n\nThere was **one target compiler invocation and one strict invocation**. All nine recorded child invocations (ZIP metadata inspection, two version checks, four javap inspections, compiler, strict verifier) exited 0. Compiler stderr is empty; no compiler warnings or errors occurred. No completed compiler/verifier measurement was replayed. Full executable/argument arrays, timestamps, pinned complete inputs, numeric exits and stdout/stderr hashes are in \`attempt-02/commands.json\`. Exact successful orchestration commands were:\n\n\`node decompiled/agent45-wave2/03-f3-recovery/attempt-02/recover.cjs prepare\`\n\n\`node decompiled/agent45-wave2/03-f3-recovery/attempt-02/recover.cjs measure\`\n\n\`node decompiled/agent45-wave2/03-f3-recovery/attempt-02/finalize.cjs\`\n\n## Failures, preservation and inventory\n\nThe earlier incomplete root attempt is preserved. It failed before compilation while reading heterogeneous admission schemas; its last failure involved a manifest with rows[] rather than classes[]. The fresh attempt also retained a setup-only count failure: a historical identity uses the explicit classification ordinary-untouched-javac-output. Normalizing that known classification reconciled 335 ordinary classes without changing the identity set. The diagnostic previews, unavailable Python alias, exact errors and limits of saved wrapper logs are retained in the prior diagnostics, \`attempt-02/evidence/setup-diagnostics.json\` and \`attempt-02/attempt-context.json\`. No failed source compile exists in this attempt.\n\nAll writes stay within the task-owned source and optional build roots. Previously existing root scripts are hash-checked unchanged. Explicitly pinned shared sources, original JAR, compiler/verifier and admission inputs were checked again at the endpoint; substantive changes: **0**. Coordinator dispatch metadata drift observed: **${scope.protections.dispatch_drift}**. Pins followed initial read-only orientation, so they do not prove historical first-read timing. The terminal \`inventory.json\` hashes all task-owned files and matching build files, excluding only itself.\n\n## Limits and next action\n\nThis is a structurally matching **single F3 profiler-list value class**, with different raw bytes due to metadata outside the comparison policy. It does not establish original source-text identity, general behavior equivalence, JVM type-flow verification, dependency-runtime closure, F3 renderer/list/configuration recovery, native/render/pixel parity or whole-client readiness. No target class, supplied client, native library or service was executed; no network, private data or nested agent was used. Shared baseline remains **667**.\n\nCoordinator next step: independently inspect/rebuild the saved one-class owner and unchanged strict receipt before deciding admission. Durable emitted bytes are under \`attempt-02/artifacts/classes/\`; complete machine-readable evidence is in \`result.json\` and \`attempt-02/result.json\`.\n`;
fs.writeFileSync(abs(own+'/REPORT.md'),report);fs.writeFileSync(abs(parent+'/REPORT.md'),report);
const walk=p=>fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name]);
const files=[...walk(parent),...walk('fabric-mod/build/agent45-wave2/03-f3-recovery')].filter(p=>p!==parent+'/inventory.json').sort();
const inv={schema:'agent45-wave2-task03-sha256-inventory-v1',owned_roots:[parent,'fabric-mod/build/agent45-wave2/03-f3-recovery'],excludes:[parent+'/inventory.json'],files:files.map(pin)};
write(parent+'/inventory.json',inv);
for(const item of inv.files)check(hash(item.path)===item.sha256,'Final inventory readback failed '+item.path);
for(const p of [own+'/result.json',parent+'/result.json']){const d=read(p);check(d.strict.matched===1&&d.emitted_identities.length===1,'Result readback failed');}
console.log(JSON.stringify({status:scope.status,files:inv.files.length,inventory:pin(parent+'/inventory.json'),strict:scope.strict.results,protected_substantive_changes:0},null,2));
