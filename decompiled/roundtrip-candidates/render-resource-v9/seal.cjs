// Final writer. Writes inventory last; never starts compilers, tools, clients, Git or network work.
const c=require('./common.cjs');
const {fs,path,ROOT,OWN,E,BUILD,ORACLE,abs,rel,sha,hash,json,write,walk}=c;
const start=new Date().toISOString(),inventoryPath=path.join(OWN,'inventory.json');
const document=abs('fabric-mod/docs/deobfuscation/roundtrip/render-resource-v9.md');
if(fs.existsSync(inventoryPath)||fs.existsSync(document))throw Error('Existing seal/document; do not replay');
const check=(condition,message)=>{if(!condition)throw Error(message);};
const validation=json(path.join(E,'validation.json')),acceptance=json(path.join(E,'accepted-classes.json')),selection=json(path.join(E,'selection.json'));
check(validation.status==='PASS'&&acceptance.classes===8,'Unvalidated scope');
const wrappers=walk(path.join(E,'wrappers')).filter(p=>p.endsWith('.result.json')).map(p=>({path:rel(p),sha256:hash(p),...json(p)}));
check(wrappers.length===6&&wrappers.every(x=>x.exit_code===0),'Preseal wrapper receipt count/exit');
const reservation=json('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'),v8=json('decompiled/roundtrip-candidates/render-resource-v8/evidence/selection.json');
const owner=n=>n.replace(/(?:\$.*)?\.class$/,'');
const forbidden=new Set([...reservation.reserved_owners,...reservation.reserved_entries.map(owner),...reservation.confirmed_entries.map(r=>owner(r.entry)),...v8.selected.map(r=>r.owner),...v8.preflight.map(r=>r.owner)]);
const overlap=selection.selected.map(u=>u.owner).filter(o=>forbidden.has(o));check(overlap.length===0,'Reserved or confirmed overlap');
write(path.join(E,'terminal-reservation-audit.json'),{schema:'render-resource-v9-terminal-reservation-v1',checked_utc:new Date().toISOString(),reservation_sha256:hash('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'),v8_selection_sha256:hash('decompiled/roundtrip-candidates/render-resource-v8/evidence/selection.json'),confirmed_entries:reservation.confirmed_entries.length,reserved_entries:reservation.reserved_entries.length,reserved_owners:reservation.reserved_owners.length,union_denied_owners:forbidden.size,selected_owners:selection.selected.map(x=>x.owner),overlap,qualification:'Explicit confirmed-entry recheck is terminal, after compilation. The initial source-selection checks and their timing are retained without retroactive improvement.'});
const originalPins=json(path.join(E,'input-before.json'));
const supplemental=[
 ['decompiled/roundtrip-candidates/render-resource-v8/RESULT.md','697bcf3b92535c60c67131ab603e4f208db10bf32438400b31d74879ae99cca4','historical-shell-pin; prior exact time not retained here'],
 ['fabric-mod/docs/deobfuscation/roundtrip/render-resource-v8.md','697bcf3b92535c60c67131ab603e4f208db10bf32438400b31d74879ae99cca4','historical-shell-pin; prior exact time not retained here'],
 ['decompiled/roundtrip-candidates/render-resource-v8/namespace.cjs','01c17e607d4d4b26c66e6ada5f8ba00ce4ffbb88fda38c951c0d728d56f43247','shell-pinned before read at 2026-11-30T05:28:12.6302037Z'],
 ['decompiled/roundtrip-candidates/render-resource-v8/inverse.cjs','c45fe4c78c6c1afe51de4e87522fcb2291e3462b165de031d6453c8329ed13b0','shell-pinned before read at 2026-11-30T05:30:12.0875403Z'],
 ['decompiled/roundtrip-candidates/resource-render-v6/FactExport.java','29180a5072fc9f85505d3b942639fea7e7b828b4fb5bf45ab2392d031171af0a','shell-pinned before read at 2026-11-30T05:32:27.0641944Z'],
 ['.gitignore',null,'after-only observation; read to establish ignored-build/archive context']
];
const observations=originalPins.map(p=>({...p,record_origin:'evidence/input-before.json'}));
for(const[p,expected,timing]of supplemental){const h=hash(p);check(!expected||expected===h,'Supplemental protected input changed '+p);observations.push({path:p,resolved_path:fs.realpathSync.native(abs(p)),sha256:h,bytes:fs.statSync(abs(p)).size,observed_utc:new Date().toISOString(),role:'read-only supporting input',timing,record_origin:'terminal supplemental observation'});}
const unique=new Map(),terminalTime=new Date().toISOString();
for(const p of observations){
 const resolved=fs.realpathSync.native(abs(p.path)),key=resolved.toLowerCase(),now=hash(p.path);
 check(now===p.sha256,'Protected input changed '+p.path);
 const old=unique.get(key);check(!old||old.sha256===p.sha256,'Conflicting path alias '+p.path);
 let category=/after-only/.test(p.timing)?'AFTER_ONLY_OBSERVATION':/late-environment/.test(p.timing)?'LATE_ENVIRONMENT_OBSERVATION':/late-first-read/.test(p.timing)?'LATE_FIRST_READ_PIN':'BEFORE_RELEVANT_CONSUMPTION_RECORDED';
 let qualification='';
 if(p.path.endsWith('cycle-v9-coordination/reserved-inputs.json')){category='LATE_FIRST_READ_PIN';qualification='The reservation JSON had already been partially read before its first shell hash at 2026-11-30T05:22:37Z. Later before-consumption labels do not prove protection before that first partial read.';}
 if(p.path.endsWith('cycle-v9-coordination/README.md')){category='LATE_FIRST_READ_PIN';qualification='Mandatory first read preceded the first shell hash at 2026-11-30T05:22:37Z.';}
 if(/historical-shell-pin; prior exact time/.test(p.timing)){category='HISTORICAL_PIN_TIMING_INCOMPLETE';qualification='Earlier content/hash identity retained; first-read ordering is not established by this terminal observation.';}
 p.effective_timing_category=category;p.qualification=qualification;p.terminal_sha256=now;p.terminal_checked_utc=terminalTime;p.unchanged_since_recorded_pin=true;
 if(!old)unique.set(key,{resolved_path:resolved,sha256:now,observed_paths:[p.path],timing_categories:[category]});
 else{if(!old.observed_paths.includes(p.path))old.observed_paths.push(p.path);if(!old.timing_categories.includes(category))old.timing_categories.push(category);}
}
write(path.join(OWN,'protected-hashes.json'),{schema:'render-resource-v9-protected-hashes-v1',terminal_checked_utc:terminalTime,observation_count:observations.length,unique_resolved_windows_paths:unique.size,conflicting_aliases:[],changed_inputs:[],timing_qualifications:['Current hashes establish terminal content equality only; they do not prove earlier execution timing.','README and the partial first reservation read preceded their first hashes.','Node was already executing when first pinned; its executable hash is a late environment observation.','The initial unavailable optional AGENTS.md paths were not retained exactly; no hashes or invented paths are supplied.'],unavailable_environment_observations:[{description:'Optional AGENTS.md setup paths absent',exact_paths_available:false,child_exit:null}],observations,resolved_paths:[...unique.values()]});
const counts={...validation.invocation_counts,durable_preseal_node_wrappers:6,final_seal_node_invocations:1,scope:'The native counts cover all managed JDK child invocations for this assignment. Read-only exploratory shell/Node diagnostics and tool calls are not compiler hypotheses or oracle jobs; no global shell-process total is claimed.'};
const limitations=[
 'Coordinator review is pending. The independently confirmed baseline remains 453 structural classes (254 ordinary, 199 adapted). No global index, Git state or confirmed total was changed.',
 'The eight proposed additions comprise seven ordinary raw-javac classes and one namespace-adapted class from eight complete source units; there are no nested emitted classes.',
 'All eight adapted bytes pass as a complete comparison scope. The accepted archive preserves raw javac bytes for the seven ordinary entries and restored bytes for the single adapted entry, each linked to its existing successful strict row; it was not subjected to a third redundant oracle call.',
 'Compiler dependencies include 17,424 nonselected classes in the inherited checked namespace view and 2,954 genuine external entries. This is a compiler metadata view, not source recovery or runtime closure for those dependencies. All selected implementations were excluded; selected interfaces have no internal source superclass/superinterface and the selected error extends only java.lang.AbstractMethodError.',
 'The nearby NBT owner with unsupported RuntimeInvisibleTypeAnnotations was excluded as a target; genuine nonselected dependency metadata does not establish a recovery or oracle extension for it.',
 'Initial discovery used reserved_owners only. Subsequent preflight and preparation conservatively reserved v8 selections; the final explicit confirmed/reserved union check has zero selected overlap and is honestly terminal in timing.',
 'Namespace restoration visited one type identity and reserialized all eight classfiles. Seven zero-visit type-identity no-ops are not byte no-ops. Name and frame transforms were unnecessary and were not invoked.',
 'The native restoration did not read original class bytes, apply visibility changes, graft code/frames, alter flags or literals, compute frames, or load/execute target classes. Original implementation bytes were used only as inert comparison witnesses and nonselected dependency metadata.',
 'No retries of the known image-helper missing-CONSTANT_Class or framebuffer failures, constant-pool insertion bypasses, metadata stripping, fabricated dependencies or downloaded inputs occurred.',
 'Historical offline tool classes and namespace data were reused from pinned sealed archives without recompiling or rerunning prior recovery jobs. Their source and bootstrap provenance are preserved.',
 'First-read timing and exploratory setup/development failures are qualified in protected-hashes.json and evidence/development-observations.json. Unavailable original setup transcripts and unknown child exits are not manufactured.',
 'These structural matches establish neither original comments/source text nor whole-client build success, JVM verification, behavior, runtime/dependency closure, native/GL behavior or pixel parity. Whole-client readiness remains UNKNOWN.',
 'The ignored build is fully preserved in a checked ZIP and separately enumerated in the terminal inventory. No Git commands, delegation, active ninth-cycle peer reads or shared/sealed edits were performed.'
];
const structured={schema:'render-resource-v9-result-v1',status:'SEALED_PROPOSED_ADDITIONS_PENDING_COORDINATOR_REVIEW',sealed_utc:new Date().toISOString(),policy:'resolved-class-structure-v1',baseline:{ordinary:254,adapted:199,confirmed_union:453,overall_client_readiness:'UNKNOWN'},selected:{source_units:8,original_classes:8,emitted_classes:8,nested_classes:0},observed:{raw:{matched:7,mismatched:1,unresolved:0,compiler_exit:0,strict_exit:1},inverse:{matched:8,mismatched:0,unresolved:0,strict_exit:0}},proposed_additions:{ordinary:7,adapted:1,union:8},coordinator_admitted:false,global_totals_modified:false,classes:acceptance.rows,source_units:selection.selected.map(u=>({owner:u.owner,raw:u.raw,source:u.source,raw_sha256:u.source_sha256,compiler_input:u.compiler_input,compiler_input_sha256:u.compiler_input_sha256,original_closure:u.original_closure})),invocation_counts:counts,accepted_archive:{path:acceptance.archive.path,sha256:acceptance.archive.sha256},complete_build_archive:{path:validation.checked_complete_build_archive,sha256:validation.checked_complete_build_archive_sha256},reservation_audit:'evidence/terminal-reservation-audit.json',ordered_adaptations:'evidence/ordered-adaptations.json',protected_hashes:'protected-hashes.json',terminal_inventory:'inventory.json',matching_fabric_document:rel(document),limitations};
write(path.join(OWN,'result.json'),structured);
write(path.join(OWN,'ledger.json'),{schema:'render-resource-v9-ledger-v1',created_utc:new Date().toISOString(),invocation_counts:counts,native_invocations:validation.native_invocations,preseal_orchestration_wrappers:wrappers,final_seal:{executable:process.execPath,executable_sha256:hash(process.execPath),argv:[rel(__filename)],working_directory:ROOT,start_utc:start,numeric_process_exit:'Reported by caller after the inventory write; cannot truthfully be known within this still-running process.',writes_after_inventory:false},hypothesis_budget:{allowed:3,used:1,optional_subset_allowed:1,optional_subset_used:0},failures:[{id:'h1-raw-strict',exit_code:1,classification:'Retained expected structural mismatch before inverse namespace restoration; 7 MATCH / 1 MISMATCH / 0 UNRESOLVED.',receipt:'evidence/commands/h1-raw-strict.result.json'},{id:'exploratory-setup-and-schema',record:'evidence/development-observations.json',target_compiler_failures:0}],raw_report:'evidence/h1-raw-strict-full.json',adapted_report:'evidence/h1-inverse-strict-full.json',all_emitted_entries_compared:true,source_units_complete:true,selected_nested_count:0,transform_order:['inverse type identity mapping only','name transform not invoked','frame transform not invoked'],no_remaining_background_writers:true,known_read_only_background_diagnostic:'A prior harness-owned read-only inspection may still have a notification pending; it cannot modify any owned artifact.'});
const label={};
for(const[u,name]of selection.selected.map((u,i)=>[u,['Clipboard image bridge','Stream-to-NBT resource reader','Resource stream/metadata contract','Resource metadata marker','Resource-pack contract','Cursor/image contract','Bridge AbstractMethodError','Buffered-image conversion contract'][i]]))label[u.owner]=name;
const lines=[
 '# Render/resource recovery v9',
 '',
 'Sealed assignment handoff for coordinator review. Eight new, unreserved complete source units compiled successfully: seven ordinary raw-javac structural matches and one namespace-adapted match. The complete inverse scope is 8 MATCH, 0 MISMATCH, 0 UNRESOLVED under the unchanged `resolved-class-structure-v1` policy.',
 '',
 'The confirmed baseline remains **453** classes (254 ordinary and 199 adapted). These eight are proposed additions, not independently admitted global progress. Overall client readiness is **UNKNOWN**.',
 '',
 '## Scope and source evidence',
 '',
 'All eight owners have a one-class original/emitted closure and no nested classes. Raw sources, the actual compiler inputs, the one identifier bridge, complete inventories and all class stages are preserved. No semantic source changes were made. The resource-pack import uses the inherited compiler namespace; only its type identity is restored afterward.',
 '',
 '| Source role | Owner | Admission bytes |',
 '| --- | --- | --- |',
 ...acceptance.rows.map(r=>'| '+label[r.owner]+' | `'+r.owner+'` | '+r.classification+' (`'+r.accepted_stage+'`) |'),
 '',
 '## Compiler, dependency and comparison proof',
 '',
 'One materially new target hypothesis was used, with local Temurin JDK 17.0.19 and flags `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`. Exact native argv, ordered classpaths, input hashes, stdout/stderr and numeric exits are in `evidence/commands/` and `ledger.json`. Annotation processing was disabled and sourcepath was empty.',
 '',
 'The classpath contains 17,424 checked nonselected namespace entries and 2,954 exact genuine external entries. Selected original implementations were removed. No missing selected source parent was substituted from the original archive. Duplicate/MR ambiguities are rejected and genuine container/entry identities retained. Inherited tools and namespace inputs were extracted from pinned sealed v8 evidence; no historical compile, namespace build, oracle or transform was replayed.',
 '',
 '| Native invocation | Count | Exit(s) |',
 '| --- | ---: | --- |',
 '| Target javac compilation | 1 | 0 |',
 '| Strict oracle | 2 | raw 1; inverse 0 |',
 '| Candidate namespace restoration | 1 | 0 |',
 '| Toolchain version children | 2 | 0, 0 |',
 '| New tool compiles / name / frame transforms | 0 / 0 / 0 | not invoked |',
 '',
 'The raw strict report retains 7 MATCH and the resource-pack namespace MISMATCH. Candidate-only inverse type mapping then gives 8 MATCH. There is one inverse type-map visit. ASM reserialized all eight classes: seven zero-visit entries are type-identity no-ops, while **zero** entries are byte no-ops. `evidence/ordered-adaptations.json` records native input/output/canonical hashes and the uninvoked name/frame stages. Ordinary admission uses the original successful javac bytes for seven entries; adapted admission uses the restored eighth entry. Both complete stages and every reported result remain intact.',
 '',
 'Six preseal Node wrapper receipts plus this final seal invocation are recorded separately from the six managed JDK child invocations. Exploratory diagnostics are not counted as compiler hypotheses. The hypothesis budget used is 1 of 3; optional passing-subset compiles used is 0 of 1.',
 '',
 '## Archives and protection',
 '',
 '- Accepted complete-scope archive: `'+acceptance.archive.path+'`',
 '- Accepted archive SHA-256: `'+acceptance.archive.sha256+'`',
 '- Complete ignored-build snapshot: `'+validation.checked_complete_build_archive+'`',
 '- Build snapshot SHA-256: `'+validation.checked_complete_build_archive_sha256+'`',
 '- Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`',
 '- Frozen oracle SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`',
 '',
 'Every ZIP was read back for entry count, duplicate rejection, CRC and member SHA. `protected-hashes.json` separates observation count from unique resolved Windows paths and preserves first-read timing limitations. The mandatory README and the first partial reservation read preceded their initial hashes; Node was already running at its first pin. Terminal equality does not improve these timing categories. The final explicit confirmed/reserved/v8 check denies 540 owners and has no selected overlap.',
 '',
 'The terminal `inventory.json` is written last and covers every file in the owned candidate tree and ignored build plus this matching Fabric document; only the inventory itself is excluded. Its SHA is returned to the coordinator after sealing, avoiding self-reference. No further artifact writes remain.',
 '',
 '## Qualifications',
 '',
 ...limitations.map(s=>'- '+s),
 '',
 'No Git operations were performed. The coordinator alone reviews admission and performs Git operations.',
 ''
 ];
const text=lines.join('\n');fs.writeFileSync(path.join(OWN,'RESULT.md'),text);fs.mkdirSync(path.dirname(document),{recursive:true});fs.writeFileSync(document,text);
check(hash(document)===hash(path.join(OWN,'RESULT.md')),'Fabric result document differs');
// No durable artifact writes follow this inventory write. Caller captures process exit externally.
const files=[...walk(OWN),...walk(BUILD),document].filter(p=>path.resolve(p)!==path.resolve(inventoryPath));
check(new Set(files.map(p=>fs.realpathSync.native(p).toLowerCase())).size===files.length,'Terminal inventory path collision');
const rows=files.map(p=>({path:rel(p),resolved_path:fs.realpathSync.native(p),sha256:hash(p),bytes:fs.statSync(p).size,scope:p===document?'matching-fabric-document':p.startsWith(BUILD+path.sep)?'owned-ignored-build':'owned-candidate-tree'}));
write(inventoryPath,{schema:'render-resource-v9-terminal-inventory-v1',sealed_utc:new Date().toISOString(),roots:[rel(OWN),rel(BUILD)],additional_files:[rel(document)],excluded_only:[rel(inventoryPath)],file_count:rows.length,total_bytes:rows.reduce((n,r)=>n+r.bytes,0),all_writes_complete_before_inventory:true,no_remaining_background_writers:true,files:rows});
console.log(JSON.stringify({status:'SEALED',inventory:rel(inventoryPath),inventory_sha256:hash(inventoryPath),file_count:rows.length,result_sha256:hash(path.join(OWN,'RESULT.md')),fabric_document_sha256:hash(document),structured_result_sha256:hash(path.join(OWN,'result.json')),ledger_sha256:hash(path.join(OWN,'ledger.json')),protected_hashes_sha256:hash(path.join(OWN,'protected-hashes.json')),accepted_archive_sha256:acceptance.archive.sha256,complete_build_archive_sha256:validation.checked_complete_build_archive_sha256,proposed:{ordinary:7,adapted:1,union:8},confirmed_baseline:453,invocation_counts:counts},null,2));
