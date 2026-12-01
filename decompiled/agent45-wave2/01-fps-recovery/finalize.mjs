import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
const own=import.meta.dirname, root=path.resolve(own,'../../..'), ev=path.join(own,'evidence');
const build=path.join(root,'fabric-mod/build/agent45-wave2/01-fps-recovery');
const rel=p=>path.relative(root,p).replaceAll('\\','/');
const sha=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const pin=p=>({path:rel(p),sha256:sha(p),bytes:fs.statSync(p).size});
const load=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const write=(p,v)=>{if(fs.existsSync(p))throw new Error('Refusing to overwrite '+p);fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');};
function files(dir){return fs.readdirSync(dir,{withFileTypes:true}).flatMap(d=>d.isDirectory()?files(path.join(dir,d.name)):[path.join(dir,d.name)]);}
const inputs=[];
for(const name of ['input-pins-before.json','admission-check.json','attempt-01-inputs.json','attempt-02-inputs.json','attempt-03-inputs.json','attempt-03-supplemental-inputs.json','attempt-01-emitted.json','attempt-02-emitted.json','attempt-03-emitted.json','original-closure.json','compiler-context-current.json']) {
  function visit(x){
    if(!x||typeof x!=='object')return;
    if(typeof x.path==='string'&&typeof x.sha256==='string')inputs.push({evidence:name,...x});
    for(const v of Object.values(x))visit(v);
  }
  const content=load(path.join(ev,name));
  // The FPS row records historical references. Verify the traversed current manifests,
  // not historical shared-tool versions that the old row does not claim are current.
  visit(name==='admission-check.json'?{records:content.records,contributions:content.contributions}:content);
}
const checks=inputs.map(p=>{const f=path.resolve(root,p.path);return {evidence:p.evidence,path:p.path,expected_sha256:p.sha256,observed_sha256:sha(f),matches:sha(f)===p.sha256};});
if(checks.some(p=>!p.matches))throw new Error('A recorded input or output changed');
const a=load(path.join(ev,'admission-check.json'));
if(a.admitted_union!==663||a.selected_helper_admitted.length!==0)throw new Error('Admission check failed');
const closure=load(path.join(ev,'original-closure.json')).map(r=>r.FullName).sort();
const emitted=load(path.join(ev,'attempt-03-emitted.json'));
if(JSON.stringify(emitted.map(r=>r.entry).sort())!==JSON.stringify(closure))throw new Error('Incomplete emitted owner closure');
const strict=load(path.join(ev,'attempt-03-strict.json'));
if(strict.selected!==2||strict.matched!==0||strict.mismatched!==0||strict.unresolved!==2||strict.selected_scope_matches!==false)throw new Error('Unexpected strict state');
const receipts=files(ev).filter(p=>p.endsWith('.command.json')).map(p=>({command:pin(p),result:load(p.replace('.command.json','.result.json'))}));
if(receipts.some(r=>r.result.exit_code===null||r.result.error))throw new Error('Incomplete native command');
const preservation=load(path.join(ev,'input-preservation.json'));
if(!preservation.all_unchanged)throw new Error('Input preservation failed');
const disassembly=load(path.join(ev,'disassembly-comparison.json'));
const finalComparisons=disassembly.reports.filter(r=>r.attempt==='attempt-03');
const methods=finalComparisons.flatMap(r=>r.comparisons);
if(methods.length!==20||methods.some(r=>r.differing_fields.some(f=>f!=='frames')))throw new Error('Unexpected instruction comparison');
const typeReports=[0,1].map(i=>load(path.join(ev,`attempt-03-type-annotations-${i}.json`)));
if(typeReports.some(r=>r.status!=='ANNOTATION_DIFFERENT'||r.errors.length))throw new Error('Unexpected annotation state');
const verification={schema:'agent45-wave2-task01-final-verification-v1',all_recorded_pins_match:true,pin_observations:checks.length,checks,admitted_union:663,selected_helper_already_admitted:0,complete_emitted_closure:true,selected:strict.selected,matched:strict.matched,mismatched:strict.mismatched,unresolved:strict.unresolved,native_receipts:receipts,strict_match_proven:false,target_execution:false,annotation_differences:typeReports.map(r=>r.differences.length),instruction_comparison:{method_count:methods.length,instruction_count:finalComparisons.reduce((n,r)=>n+r.total_original_instructions,0),all_method_instructions_agree:true,method_frame_differences:methods.filter(r=>r.differing_fields.includes('frames')).length}};
write(path.join(ev,'final-verification.json'),verification);
const result={schema:'agent45-wave2-recovery-result-v1',task:'01-fps-recovery',status:'COMPILE_SUCCESS_STRICT_UNRESOLVED_NOT_RECOVERED',report:'decompiled/agent45-wave2/01-fps-recovery/REPORT.md',owned_directories:[rel(own),rel(build)],selected_owner:closure.find(e=>!e.includes('$')).replace(/\.class$/,''),source_owner_closure:closure,new_admissions:0,new_strict_recovered_classes:0,already_admitted_classes_rebuilt:0,original_jar_sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',admission_check:pin(path.join(ev,'admission-check.json')),final_source:load(path.join(ev,'attempt-03-inputs.json')).source,compiler:{version:fs.readFileSync(path.join(ev,'03-javac-version.stdout.log'),'utf8').trim(),release:17,options:load(path.join(ev,'attempt-03-inputs.json')).options,lookup_exclusions:load(path.join(ev,'attempt-03-inputs.json')).hidden_classes,annotation_processing:false,implicit_compilation:false},attempts:['attempt-01','attempt-02','attempt-03'].map(n=>({name:n,compile_exit:load(path.join(ev,n+'-compile.result.json')).exit_code,emitted_count:load(path.join(ev,n+'-emitted.json')).length,strict:n==='attempt-01'?null:pin(path.join(ev,n+'-strict.json'))})),final_emitted:emitted,strict:{selected:2,matched:0,mismatched:0,unresolved:2,selected_scope_matches:false,report:pin(path.join(ev,'attempt-03-strict.json')),results:strict.results},supplemental:{type_annotation_reports:[0,1].map(i=>pin(path.join(ev,`attempt-03-type-annotations-${i}.json`))),type_annotation_differences:5,disassembly:pin(path.join(ev,'disassembly-comparison.json')),instruction_agreement:{methods:20,instructions:141},frame_differences:1,strict_promotion:false},new_proof_obtained:['Complete two-class source-owner emission from a previously unadmitted helper source.','Original-bytecode-grounded Java 17 pattern matching reproduces all 141 instruction/operand/PC lines across 20 methods.','Existing annotation tooling identifies five missing type-use annotations; bundled Nullable lacks TYPE_USE.'],new_strict_recovery_proof_obtained:false,blockers:['Current strict oracle refuses RuntimeInvisibleTypeAnnotations in original field/method attributes.','Five original Nullable type-use annotations are absent from emitted classes; original bundled annotation declaration has no TYPE_USE target.','Outer evaluator PC27 StackMapTable is chop250 in original versus same27 in candidate.'],next_action:'Keep unadmitted; obtain provenance-pinned genuine compatible annotation declarations and correct annotation placement, separately implement/validate full strict attribute support without skipping attributes, and measure candidate-derived frame handling before strict comparison over both classes.',shared_edits:false,network:false,nested_agents:false,target_or_client_execution:false,runtime_proven:false,source_text_identity:false,whole_client_readiness:'UNKNOWN',validation:pin(path.join(ev,'final-verification.json')),changed_files_manifest:'decompiled/agent45-wave2/01-fps-recovery/changed-files.json',inventory:'decompiled/agent45-wave2/01-fps-recovery/inventory.json',caveats:['Compile success, instruction agreement and supplemental analysis are not strict recovery.','JDK platform hashes were captured after compiler runs; no retrospective before-execution claim.','Historical FPS owner admission was read, not replayed.','All class emission outputs, including attempt02, remain in the owned build tree.']};
write(path.join(own,'result.json'),result);
const finalPaths=[...files(own),...files(build),path.join(own,'changed-files.json'),path.join(own,'inventory.json')].map(rel).sort();
write(path.join(own,'changed-files.json'),{schema:'agent45-owned-created-files-v1',new_files:finalPaths,modified_preexisting_files:[],scope:'Exactly this worker owned trees; excludes unrelated concurrent workspace changes.'});
write(path.join(own,'inventory.json'),{schema:'agent45-owned-artifact-inventory-v1',files:[...files(own),...files(build)].filter(p=>p!==path.join(own,'inventory.json')).sort().map(pin),self_excluded:true});
console.log(JSON.stringify({status:result.status,files:finalPaths.length,pin_observations:checks.length,native_commands:receipts.length,complete_emitted_closure:true,strict:result.strict.results.map(r=>({entry:r.entry,status:r.status})),new_admissions:0}));
