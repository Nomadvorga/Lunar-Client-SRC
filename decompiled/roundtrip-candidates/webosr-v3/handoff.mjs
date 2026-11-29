// Static preservation/final inventory only. No compiler, verifier, or target execution.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {fileURLToPath} from 'node:url';
const base=path.dirname(fileURLToPath(import.meta.url));
const repo=path.resolve(base,'../../..'), evidence=path.join(base,'evidence');
const mode=process.argv[2]??'finalize';
if(!['collect','finalize'].includes(mode))throw Error('Use collect or finalize');
const read=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const sha=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const relative=p=>path.relative(base,p).replaceAll('\\','/');
const write=(p,value)=>{fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,JSON.stringify(value,null,2)+'\n');};
const walk=dir=>fs.readdirSync(dir,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(dir,e.name)):[path.join(dir,e.name)]);
const local=p=>path.join(base,p);
function copy(source,destination,records){
  const s=local(source),d=local(destination);fs.mkdirSync(path.dirname(d),{recursive:true});
  if(fs.existsSync(d)&&sha(s)!==sha(d))throw Error(`Refuse to overwrite different historical evidence ${destination}`);
  fs.copyFileSync(s,d);
  const original_sha256=sha(s),copied_sha256=sha(d);
  if(original_sha256!==copied_sha256)throw Error('Copy hash mismatch');
  records.push({historical_path:source,durable_path:destination,bytes:fs.statSync(d).size,original_sha256,copied_sha256,byte_identical:true});
}
function staticProtectedCheck(){
  const inputs=read(local('evidence/original/input-hashes.json'));
  const decompile=read(local('decompilation-command.json'));
  inputs.push({path:decompile.tool,sha256:decompile.tool_sha256,role:'actual local CFR input'});
  const results=inputs.map(i=>{const current_sha256=sha(i.path);return {...i,current_sha256,unchanged:current_sha256===i.sha256};});
  if(results.some(i=>!i.unchanged))throw Error('Protected input drift');
  return {schema_version:1,check:'SHA-256 against original recorded inventory/decompilation hashes; static file reads only',all_unchanged:true,inputs:results,target_classes_loaded_or_executed:false};
}
if(mode==='collect'){
  const records=[];
  for(const name of ['class-inventory.json','input-hashes.json','interface-descriptors.tsv','native-descriptors.tsv','original-javap.txt','original-jdeps.txt'])copy(`build/inventory/${name}`,`evidence/original/${name}`,records);
  for(const name of ['class-inventory.json','interface-descriptors.tsv','native-descriptors.tsv'])copy(`build/emitted-inventory/${name}`,`evidence/emitted/${name}`,records);
  for(const trial of ['trial-01-raw','trial-02-overlay']){
    for(const name of ['command.json','emitted-classes.json','javac.log','result.json','sources.args','verification.json','verifier.log'])copy(`build/${trial}/${name}`,`evidence/trials/${trial}/${name}`,records);
  }
  const headers=walk(local('build/trial-02-overlay/jni-headers')).filter(p=>p.endsWith('.h'));
  if(headers.length!==9)throw Error('Expected nine saved JNI headers');
  for(const header of headers)copy(relative(header),`evidence/jni-headers/${path.basename(header)}`,records);
  write(local('evidence/preservation.json'),{schema_version:1,scope:'Exact text/header copies from historical ignored build outputs. No .class, JAR, DLL, or build trees copied.',copy_count:records.length,files:records});
  const protectedCheck=staticProtectedCheck();
  write(local('evidence/protected-input-check.json'),protectedCheck);
  const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
  write(local('evidence/compiler-platform-hashes.json'),{schema_version:1,actual_compiler:'Temurin javac 17.0.19',actual_jdk_major:17,release_target:16,original_class_major:60,compile_dependency_modules:['java.base'],user_classpath:'empty',sourcepath:'empty',original_wrapper_jar_on_compile_classpath:false,stubs_used:false,note:'Platform dependency bytes observed during evidence preservation; no earlier platform-file baseline was recorded. Original compiler executable/release hashes are in original/input-hashes.json.',files:['release','bin/javac.exe','lib/ct.sym','jmods/java.base.jmod'].map(p=>{const f=path.join(jdk,p);return {path:f,bytes:fs.statSync(f).size,sha256:sha(f)};})});
  const current=read(local('evidence/trials/trial-02-overlay/verification.json'));
  const baseline=read(local('evidence/trials/trial-01-raw/verification.json'));
  if(current.selected!==37||current.matched!==30||current.mismatched!==5||current.unresolved!==2||current.original_only_count!==0)throw Error('Unexpected saved proof scope');
  const nonmatches=current.results.filter(r=>r.status!=='MATCH');
  if(nonmatches.length!==7)throw Error('Expected all seven nonmatches');
  write(local('evidence/nonmatches.json'),{schema_version:1,proof:'evidence/trials/trial-02-overlay/verification.json',mismatched:5,unresolved:2,retention:'Complete seven result objects, including every reason and differing fact retained by the unchanged verifier. Its first-40-differing-facts-per-class limit and clipping remain unchanged; no new equivalence analysis performed.',results:nonmatches});
  const original=read(local('evidence/original/class-inventory.json'));
  const javap=fs.readFileSync(local('evidence/original/original-javap.txt'),'utf8').split(/\r?\n/);
  function excerpt(marker,length){const start=javap.findIndex(line=>line.includes(marker));if(start<0)throw Error(`Missing bytecode marker ${marker}`);return {file:'evidence/original/original-javap.txt',first_line:start+1,last_line:Math.min(start+length,javap.length),lines:javap.slice(start,start+length)};}
  function classExcerpt(owner,marker,length){const start=javap.findIndex(line=>line.startsWith('Classfile ')&&line.endsWith(owner+'.class'));if(start<0)throw Error('Missing class marker');const found=javap.findIndex((line,i)=>i>start&&line.includes(marker));if(found<0)throw Error('Missing class detail');return {file:'evidence/original/original-javap.txt',first_line:found+1,last_line:Math.min(found+length,javap.length),lines:javap.slice(found,found+length)};}
  function fullDiff(before,after,rel){
    const a=before.trimEnd().split(/\r?\n/),b=after.trimEnd().split(/\r?\n/),dp=Array.from({length:a.length+1},()=>new Uint16Array(b.length+1));
    for(let i=a.length-1;i>=0;i--)for(let j=b.length-1;j>=0;j--)dp[i][j]=a[i]===b[j]?1+dp[i+1][j+1]:Math.max(dp[i+1][j],dp[i][j+1]);
    const lines=[`--- raw/cfr/${rel}`,`+++ source-overlay/${rel}`,`@@ -1,${a.length} +1,${b.length} @@`];let i=0,j=0;
    while(i<a.length||j<b.length){if(i<a.length&&j<b.length&&a[i]===b[j]){lines.push(' '+a[i]);i++;j++;}else if(j<b.length&&(i===a.length||dp[i][j+1]>=dp[i+1][j])){lines.push('+'+b[j++]);}else lines.push('-'+a[i++]);}
    return lines.join('\n')+'\n';
  }
  const explanations={
    'input/Mouse.java':{change:'Reorder nested declarations from Cursor, Action, Button to Button, Action, Cursor; no enum constant/body change.',basis:[classExcerpt('com/moonsworth/webosr/input/Mouse','NestMembers:',12)],result:'Raw Mouse was MISMATCH solely on InnerClasses/NestMembers ordering. Overlay Mouse is MATCH.'},
    'wrappers/PromiseJS.java':{change:'Restore explicit (String)null in resolve(T) so javac emits the original checkcast java/lang/String.',basis:[excerpt('  public void resolve(T);',70)],result:'Raw instruction differences disappear; current PromiseJS remains MISMATCH on resolve(Object) StackMapTable only.'},
    'javascript/FunctionBus.java':{change:'Restore explicit (String)null in completePromiseIfNeeded; allocate invocation locals in original slot order and separate child-bus assignment from null check.',basis:[excerpt('  public void invoke(com.moonsworth.webosr.wrappers.PromiseJS',105),excerpt('  private void completePromiseIfNeeded(',66)],result:'Instruction differences in invoke and completePromiseIfNeeded disappear. FunctionBus remains MISMATCH; current retained StackMapTable, stringToObject, subscribe and exception-table facts remain in nonmatches.json.'}
  };
  const previousSources=read(local('evidence/source-index.json'));
  const sourceFiles=previousSources.map(s=>{if(sha(local(s.raw))!==s.raw_sha256)throw Error('Raw source drift');if(s.overlay&&sha(local(s.overlay))!==s.overlay_sha256)throw Error('Overlay source drift');return s;});
  const provenance=sourceFiles.filter(s=>s.overlay).map(s=>{
    const rel=s.raw.substring('raw/cfr/'.length),short=rel.replace('com/moonsworth/webosr/',''),entry=rel.replace(/\.java$/,'.class'),before=baseline.results.find(r=>r.entry===entry),after=current.results.find(r=>r.entry===entry);
    return {raw:s.raw,raw_sha256:s.raw_sha256,overlay:s.overlay,overlay_sha256:s.overlay_sha256,original_class_sha256:original.classes.find(c=>c.entry===entry)?.sha256,...explanations[short],baseline_verifier_result:before,current_verifier_result:after};
  });
  if(provenance.length!==3)throw Error('Expected exactly three Java overlay files');
  fs.writeFileSync(local('evidence/overlay-provenance.patch'),provenance.map(s=>fullDiff(fs.readFileSync(local(s.raw),'utf8'),fs.readFileSync(local(s.overlay),'utf8'),s.raw.substring('raw/cfr/'.length))).join('\n'));
  write(local('evidence/overlay-provenance.json'),{schema_version:1,scope:'Source-level changes anchored to preserved original javap and existing baseline/current verifier facts; not a new proof run. Whole-class statuses remain authoritative.',files:provenance});
  for(const trial of ['trial-01-raw','trial-02-overlay']){
    const cmd=read(local(`evidence/trials/${trial}/command.json`));
    for(const src of cmd.sources){const normalized=src.path.replaceAll('\\','/'),marker='/com/moonsworth/webosr/',at=normalized.indexOf(marker);if(at<0)throw Error('Unknown source path');const rel='com/moonsworth/webosr/'+normalized.substring(at+marker.length),overlay=local('source-overlay/'+rel),selected=trial==='trial-02-overlay'&&fs.existsSync(overlay)?overlay:local('raw/cfr/'+rel);if(sha(selected)!==src.sha256)throw Error('Saved compiled-source hash differs from preserved source');}
  }
  const boundary=read(local('evidence/jni-boundary.json'));
  function durableRefs(value){if(Array.isArray(value))return value.map(durableRefs);if(value&&typeof value==='object')return Object.fromEntries(Object.entries(value).map(([k,v])=>[k,durableRefs(v)]));if(typeof value==='string')return value.replaceAll('build/inventory/','evidence/original/').replaceAll('build/trial-02-overlay/jni-headers/','evidence/jni-headers/');return value;}
  write(local('evidence/jni-boundary.json'),durableRefs(boundary));
  const boundaryMd=fs.readFileSync(local('evidence/jni-boundary.md'),'utf8').replaceAll('build/inventory/','evidence/original/').replaceAll('build/trial-02-overlay/jni-headers/','evidence/jni-headers/');
  fs.writeFileSync(local('evidence/jni-boundary.md'),boundaryMd);
  const report=read(local('evidence/report.json'));
  report.schema_version=2;report.actual_compiler='Temurin javac 17.0.19';report.actual_jdk_major=17;report.release_target=16;report.current_trial_historical=report.current_trial;report.current_trial='evidence/trials/trial-02-overlay';report.current_strict_proof='evidence/trials/trial-02-overlay/verification.json';
  report.trials=report.trials.map(t=>({...t,historical_verification:t.historical_verification??t.verification,verification:t.verification.replace(/^build\//,'evidence/trials/')}));
  report.durable_evidence={original_inventory:'evidence/original/class-inventory.json',compiler_platform_hashes:'evidence/compiler-platform-hashes.json',jni_headers:'evidence/jni-headers/',all_seven_nonmatches:'evidence/nonmatches.json',overlay_provenance:'evidence/overlay-provenance.json',overlay_patch:'evidence/overlay-provenance.patch',preserved_copy_hashes:'evidence/preservation.json',protected_input_check:'evidence/protected-input-check.json'};
  write(local('evidence/report.json'),report);
  console.log(JSON.stringify({mode,copied_text_and_header_files:records.length,strict_selected:current.selected,matched:current.matched,mismatched:current.mismatched,unresolved:current.unresolved,headers:headers.length,overlay_files:provenance.length,protected_inputs_unchanged:protectedCheck.all_unchanged,inventory_finalized:false},null,2));
}else{
  const sourceLinkage=['trial-01-raw','trial-02-overlay'].map(trial=>{
    const command=read(local(`evidence/trials/${trial}/command.json`));
    const sources=command.sources.map(src=>{
      const normalized=src.path.replaceAll('\\','/'),marker='/com/moonsworth/webosr/',at=normalized.indexOf(marker);
      if(at<0)throw Error('Unrecognized saved source path');
      const rel='com/moonsworth/webosr/'+normalized.substring(at+marker.length),overlay=local('source-overlay/'+rel);
      const preserved=trial==='trial-02-overlay'&&fs.existsSync(overlay)?overlay:local('raw/cfr/'+rel);
      const current_sha256=sha(preserved);
      if(current_sha256!==src.sha256)throw Error('Preserved source differs from compiler input hash');
      return {recorded_compile_path:src.path,preserved_source:relative(preserved),recorded_sha256:src.sha256,current_sha256,match:true};
    });
    if(sources.length!==27)throw Error('Expected all 27 sources for each trial');
    return {trial,command:`evidence/trials/${trial}/command.json`,actual_compiler_version:command.compiler_version,actual_jdk_major:17,release_target:16,source_count:sources.length,all_source_hashes_match:true,sources};
  });
  write(local('evidence/source-compile-linkage.json'),{schema_version:1,scope:'Static linkage of all preserved sources to the existing actual compiler-input hashes; no compiler or verifier run.',trials:sourceLinkage});
  const platform=read(local('evidence/compiler-platform-hashes.json'));
  for(const rel of ['jmods/jdk.compiler.jmod','jmods/java.compiler.jmod','lib/modules']){
    const f=path.join('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot',rel);
    if(!platform.files.some(x=>x.path===f))platform.files.push({path:f,bytes:fs.statSync(f).size,sha256:sha(f)});
  }
  write(local('evidence/compiler-platform-hashes.json'),platform);
  const summary=read(local('evidence/report.json'));
  summary.strict_verifier_schema_version=1;
  summary.durable_artifact_inventory_schema_version=2;
  summary.preserved_text_and_header_copy_count=32;
  summary.compiled_source_hash_linkage_count=sourceLinkage.reduce((n,t)=>n+t.sources.length,0);
  summary.durable_evidence.source_compile_linkage='evidence/source-compile-linkage.json';
  summary.durable_evidence.artifact_inventory='evidence/artifacts.json';
  write(local('evidence/report.json'),summary);
  const protectedCheck=staticProtectedCheck();
  write(local('evidence/protected-input-check.json'),protectedCheck);
  const preservation=read(local('evidence/preservation.json'));
  for(const f of preservation.files)if(sha(local(f.durable_path))!==f.original_sha256)throw Error('Durable copy drift');
  const proof=read(local('evidence/trials/trial-02-overlay/verification.json'));
  if(proof.results.length!==37||proof.matched!==30||proof.mismatched!==5||proof.unresolved!==2)throw Error('Proof changed');
  const files=walk(base).filter(p=>{const rel=relative(p);return !rel.startsWith('build/')&&rel!=='evidence/artifacts.json';}).sort().map(p=>({path:relative(p),relative_to:'candidate root',bytes:fs.statSync(p).size,sha256:sha(p)}));
  if(files.some(f=>/\.(?:class|jar|dll)$/i.test(f.path)))throw Error('Binary artifact unexpectedly selected for durable handoff');
  const doc=path.join(repo,'fabric-mod/docs/deobfuscation/roundtrip/webosr-v3.md');
  files.push({path:path.relative(repo,doc).replaceAll('\\','/'),relative_to:'repository root',bytes:fs.statSync(doc).size,sha256:sha(doc)});
  const groups={raw_java:files.filter(f=>f.path.startsWith('raw/cfr/')&&f.path.endsWith('.java')).length,overlay_java:files.filter(f=>f.path.startsWith('source-overlay/')&&f.path.endsWith('.java')).length,jni_headers:files.filter(f=>f.path.startsWith('evidence/jni-headers/')&&f.path.endsWith('.h')).length,strict_reports:files.filter(f=>/^evidence\/trials\/[^/]+\/verification\.json$/.test(f.path)).length};
  const inventory={schema_version:2,scope:'Durable owned raw/source/overlay/scripts/evidence plus assigned documentation. All build/ trees and generated .class binaries excluded. artifacts.json excludes itself to avoid a self-hash cycle.',groups,protected_inputs_unchanged:protectedCheck.all_unchanged,protected_input_check:'evidence/protected-input-check.json',file_count:files.length,files};
  write(local('evidence/artifacts.json'),inventory); // Deliberately the final file write.
  console.log(JSON.stringify({mode,inventory_schema_version:2,file_count:files.length,groups,preserved_copy_count:preservation.copy_count,source_hash_linkages:sourceLinkage.reduce((n,t)=>n+t.sources.length,0),strict_selected:37,matched:30,mismatched:5,unresolved:2,actual_jdk_major:17,release_target:16,sourceComplete:false,runtimeComplete:false,fullClientComplete:false,protected_input_count:protectedCheck.inputs.length,protected_inputs_unchanged:true,artifact_inventory_sha256:sha(local('evidence/artifacts.json')),documentation_sha256:files.at(-1).sha256,no_further_writes:true},null,2));
}
