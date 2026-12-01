'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..');
process.chdir(root);
const own='decompiled/agent45-wave2/13-identifier-recovery';
const build='fabric-mod/build/agent45-wave2/13-identifier-recovery';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const json=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const pin=p=>({path:p,bytes:fs.statSync(p).size,sha256:sha(fs.readFileSync(p))});
const prep=json(`${own}/evidence/preparation.json`);
const selection=json(`${own}/evidence/selection.json`);
const target=prep.records.find(r=>r.id==='cosmetic-resource-handles');
const blocked=prep.records.find(r=>r.id==='identifier-bridge');
assert(target && blocked);
assert.equal(selection.admitted_count,663);
assert(selection.unadmitted_small_identifier_consumers.some(r=>r.owner===target.owner && r.admitted===false && r.closure.length===1));
assert(selection.selected.some(r=>r.owner===blocked.owner && !r.admitted && r.closure.length===1));
for(const p of [...prep.inputs,...selection.pins])assert.equal(pin(p.path).sha256,p.sha256,p.path);
assert.equal(pin('lunar-original.jar').sha256,prep.original_jar.sha256);
for(const r of prep.records){
  assert.equal(pin(r.source).sha256,r.source_sha256);
  assert.equal(pin(r.fork).sha256,r.fork_sha256);
  assert.equal(r.source_sha256,r.fork_sha256);
  assert.equal(pin(r.original_class.path).sha256,r.original_class.sha256);
}
const attemptNames=['identifier-bridge-attempt01','cosmetic-resource-handles-attempt01','cosmetic-resource-handles-attempt02'];
const attempts=[];
for(const name of attemptNames){
  const src=`${build}/${name}`;
  const report=json(`${src}/report.json`);
  const dst=`${own}/evidence/attempts/${name}`;
  fs.mkdirSync(dst,{recursive:true});
  const artifacts=[];
  for(const n of ['report.json','compile.log','compiler.args','compiler-worker.args','compiler-worker-build.log','javac-version.log','class-equivalence.json','class-equivalence.log','verifier-compile.log']){
    if(!fs.existsSync(`${src}/${n}`))continue;
    fs.copyFileSync(`${src}/${n}`,`${dst}/${n}`);
    assert.equal(pin(`${src}/${n}`).sha256,pin(`${dst}/${n}`).sha256);
    artifacts.push(pin(`${dst}/${n}`));
  }
  for(const input of report.inputs)assert.equal(pin(input.path).sha256,input.sha256,input.path);
  const row={name,status:report.status,compiler_version:report.compiler_version,compile_exit:report.compile_exit,verification_exit:report.verification_exit??null,generated_class_entries:report.generated_class_entries,build:src,durable_report:`${dst}/report.json`,artifacts};
  if(fs.existsSync(`${src}/class-equivalence.json`)){
    const strict=json(`${src}/class-equivalence.json`);
    Object.assign(row,{policy:strict.policy,selected:strict.selected,matched:strict.matched,mismatched:strict.mismatched,unresolved:strict.unresolved,results:strict.results,ignored:strict.ignored,limits:strict.limits});
  }
  attempts.push(row);
}
const failure=attempts[0], jdk21=attempts[1], final=attempts[2];
assert.equal(failure.status,'COMPILE_FAILED');
assert.equal(failure.compile_exit,1);
assert.deepEqual(failure.generated_class_entries,[]);
assert.equal(jdk21.compile_exit,0);
assert.equal(jdk21.mismatched,1);
assert.equal(jdk21.results[0].differences.length,2);
assert(jdk21.results[0].differences.every(d=>d.fact.endsWith('/MethodParameters')));
assert.equal(final.status,'STRUCTURAL_MATCH');
assert.equal(final.compile_exit,0);
assert.equal(final.verification_exit,0);
assert.equal(final.selected,1);
assert.equal(final.matched,1);
assert.equal(final.mismatched,0);
assert.equal(final.unresolved,0);
assert.deepEqual(final.generated_class_entries,target.closure);
const finalRow=final.results[0];
assert.equal(finalRow.entry,`${target.owner}.class`);
assert.equal(finalRow.original_sha256,target.original_class.sha256);
const emitted=`${final.build}/classes/${finalRow.entry}`;
assert.equal(pin(emitted).sha256,finalRow.recompiled_sha256);
const savedClass=`${own}/evidence/cosmetic-resource-handles-jdk17.class`;
fs.copyFileSync(emitted,savedClass);
assert.equal(pin(savedClass).sha256,finalRow.recompiled_sha256);
const log=fs.readFileSync(`${final.build}/compile.log`,'utf8');
assert(log.includes(`hidden_classpath_classes_observed=[${target.owner.replaceAll('/','.')}]`));
assert(log.includes('classfile_rewriting=false'));
assert(log.includes('target_classes_loaded_or_executed=false'));
const compilerArgs=fs.readFileSync(`${final.build}/compiler.args`,'utf8');
for(const option of ['-proc:none','-implicit:none','-g:none','--release','17','empty-sourcepath'])assert(compilerArgs.includes(option));
const compilerPins=[];
for(const version of ['jdk-21.0.11.10-hotspot','jdk-17.0.19.10-hotspot']){
  const jdk=`C:/Program Files/Eclipse Adoptium/${version}`;
  for(const p of ['bin/java.exe','bin/javac.exe','lib/modules','lib/ct.sym','release'])compilerPins.push(pin(`${jdk}/${p}`));
}
const javapCommand={executable:'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe',args:['-classpath',path.resolve(`${final.build}/classes`),'-v','-p','-c','-s',target.owner.replaceAll('/','.')],cwd:root};
const jp=cp.spawnSync(javapCommand.executable,javapCommand.args,{cwd:root,encoding:'utf8',timeout:30000,maxBuffer:1024*1024});
javapCommand.exit=jp.status;
assert.equal(jp.status,0);
const finalJavap=`${own}/evidence/cosmetic-resource-handles-jdk17-javap.txt`;
fs.writeFileSync(finalJavap,(jp.stdout??'')+(jp.stderr??''));
const E=target.owner, I=blocked.owner;
const identities={
  owner:E,superclass:'java/lang/Enum',classfile_major:61,
  fields:[{name:'HATS',descriptor:`L${E};`,flags:'public static final enum'},{name:'BODYWEAR',descriptor:`L${E};`,flags:'public static final enum'},{name:'location',descriptor:`L${I};`,flags:'private final'},{name:'$VALUES',descriptor:`[L${E};`,flags:'private static final synthetic'}],
  methods:[{name:'values',descriptor:`()[L${E};`},{name:'valueOf',descriptor:`(Ljava/lang/String;)L${E};`},{name:'<init>',descriptor:'(Ljava/lang/String;I)V'},{name:'getLocation',descriptor:`()L${I};`,annotation:'Llombok/Generated;'},{name:'$values',descriptor:`()[L${E};`},{name:'<clinit>',descriptor:'()V'}],
  original_class:target.original_class,source:pin(target.fork),emitted_class:{entry:finalRow.entry,...pin(savedClass)},original_owner_closure:target.closure,emitted_owner_closure:final.generated_class_entries,
  constructor_evidence:{method:'<init>',descriptor:'(Ljava/lang/String;I)V',original_bytecode_offsets:{namespace_literal:7,name_call:10,locale_root:13,lowercase_call:16,concat_site:19,identifier_create:24,store_location:27},concat_recipe:'cosmetics/indexes/\u0001.json',source_lines:'17-24',original_javap:target.javap,candidate_javap:finalJavap}
};
fs.writeFileSync(`${own}/evidence/identities.json`,JSON.stringify(identities,null,2)+'\n');
fs.writeFileSync(`${own}/evidence/compiler-environment.json`,JSON.stringify({compilerPins,javapCommand},null,2)+'\n');
const result={
  schema:'agent45-wave2-task13-result-v1',task:13,status:'ONE_COMPLETE_ORDINARY_OWNER_STRUCTURAL_MATCH_WITH_IDENTIFIER_BRIDGE_BLOCKED',
  owned_paths:[own,build],shared_edits:false,new_admissions_written:0,
  baseline:{manifest:selection.admission_snapshot,identities_reconstructed:selection.admitted_count,selection_evidence:`${own}/evidence/selection.json`,manifest_pins:selection.pins.length,new_owner_previously_admitted:false},
  measurements:{complete_source_units:1,ordinary_candidate_classes:1,adapted_candidate_classes:0,strict_selected:1,strict_match:1,strict_mismatch:0,strict_unresolved:0,retained_prior_mismatches:1,blocked_other_owner_count:1},
  recovered:identities,original_jar:prep.original_jar,attempts,
  blocked:{owner:blocked.owner,source:pin(blocked.fork),original_class:blocked.original_class,original_owner_closure:blocked.closure,compile_exit:1,emitted_classes:0,strict_comparison_run:false,
    blockers:[{kind:'JAVA_CLASS_PACKAGE_COLLISION',annotation_owner:'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',exception_owner:'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',actual_diagnostics:'Cannot find imported class inside annotation; constructor resolves to abstract type.'},{kind:'MISSING_COMPILE_DEPENDENCY',owner:'org/apache/commons/lang3/StringUtils',method:'isEmpty',descriptor:'(Ljava/lang/CharSequence;)Z',original_bytecode_offset:10,caller_method:'ICIRCOCOCIOCCCOHHIHHOIRHICRCHC',caller_descriptor:'(Ljava/lang/String;)Z',original_jar_contains_owner:false}],
    next_action:'Use a genuine local commons-lang3 dependency and the existing candidate-only namespace adapter with inverse restoration. Retain original identities and compare the restored full owner closure using the unchanged verifier. Do not substitute a stub or remove annotations.'},
  resource_boundary:{constructed_identifiers:['lunar:cosmetics/indexes/hats.json','lunar:cosmetics/indexes/bodywear.json'],basis:'Static constructor recipe plus enum constants; no target evaluation.',bundled_file_presence_checked:false,load_success_proven:false,dynamic_texture_registration_names_not_treated_as_assets:true,font_or_native_texture_renderer_recovered:false},
  actual_commands:{entry_points:['node decompiled/agent45-wave2/13-identifier-recovery/inspect.cjs','node decompiled/agent45-wave2/13-identifier-recovery/prepare.cjs','node decompiled/agent45-wave2/13-identifier-recovery/run.cjs identifier-bridge','node decompiled/agent45-wave2/13-identifier-recovery/run.cjs cosmetic-resource-handles','node decompiled/agent45-wave2/13-identifier-recovery/run.cjs cosmetic-resource-handles 02','node decompiled/agent45-wave2/13-identifier-recovery/finalize.cjs'],native_receipts:[`${own}/evidence/identifier-bridge-run.json`,`${own}/evidence/cosmetic-resource-handles-run.json`,`${own}/evidence/cosmetic-resource-handles-attempt02-run.json`],preparation_receipts:`${own}/evidence/preparation.json`,compiler_arguments:`${own}/evidence/attempts/cosmetic-resource-handles-attempt02/compiler.args`,supplemental_failure:'Initial absolute-path javap lookup failed with class not found. Retained log: evidence/identifier-bridge-javap-path-failed.txt. Classpath plus exact binary name succeeded. Python availability probe returned exit 1; all scripts use Node.'},
  qualifications:{new_proof_obtained:true,proof:'Fresh isolated JDK17 source compile and strict structural match for one complete singleton owner, using raw compiler bytes.',strict_policy:final.policy,verifier_source:pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),historical_admission_oracle_not_replayed:true,original_byte_identity:false,source_text_identity_proven:false,runtime_tested:false,jvm_typeflow_verification:false,standalone_buildability_proven:false,whole_client_readiness:'UNKNOWN',classfile_rewriting:false,network_used:false,nested_agents_spawned:false,target_executed:false,notes:['Original JAR remains a compile-time dependency; the direct Identifier bridge source recovery is separately blocked.','JDK17 resolves the retained JDK21 MethodParameters mismatch without source edits or transformations.','Strict comparison ignores only its stated debug/constant-pool/order encoding facts; full limits are retained in each strict report.','Admission manifests were reconstructed and contribution hashes checked where recorded; this is not an independent re-audit of all historical native measurements.','RESOURCE-LOADING.md line 4 has a different JAR hash spelling; this task uses the actual archive digest confirmed by the main README and native reports.']},
  evidence:[`${own}/evidence/preparation.json`,`${own}/evidence/identities.json`,`${own}/evidence/compiler-environment.json`,`${own}/evidence/cosmetic-resource-handles-jdk17.class`],
  next_action:'Independently review this one-class ordinary candidate and its durable receipts before any shared admission. The Identifier bridge requires dependency and namespace work; no shared admission is authorized or performed here.'
};
fs.writeFileSync(`${own}/result.json`,JSON.stringify(result,null,2)+'\n');
console.log(JSON.stringify({status:result.status,measurements:result.measurements,original:target.original_class.sha256,candidate:finalRow.recompiled_sha256,candidate_bytes:fs.statSync(savedClass).size,result:`${own}/result.json`},null,2));
