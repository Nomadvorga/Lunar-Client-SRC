import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,prev,read,write,sha,files,rel,evidence,counts,inventory,jar,verifier,pruneSource,java17,java25} from './run.mjs';
import {parseClass,hashBytes} from './bridge-exceptions.mjs';

const need=(b,s)=>{if(!b)throw Error(s);};
const doc=path.join(root,'fabric-mod/docs/deobfuscation/roundtrip/webosr-v4.md');
need(fs.existsSync(doc),'Write documentation before finalization');
need(!fs.existsSync(evidence('report.json')),'Finalization exists; inspect rather than overwrite');
const names=['baseline-v3','experiment-01-raw-to-pruned','experiment-01-original-to-pruned','experiment-02-plain-original','experiment-02-raw-to-pruned','experiment-02-original-to-pruned','experiment-03-pruned-to-final','experiment-03-original-to-final'];
const reports=Object.fromEntries(names.map(n=>[n,read(evidence(`reports/${n}.json`))]));
const original=read(path.join(prev,'evidence/original/class-inventory.json'));
const expectedEntries=original.classes.map(c=>c.entry).sort();
const unresolved=['com/moonsworth/webosr/handler/FileSystem$Payload.class','com/moonsworth/webosr/javascript/FunctionBus$MethodInstancePair.class'];
for(const [name,r] of Object.entries(reports)) {
  need(r.selected===37&&r.results.length===37&&r.original_missing===0&&r.original_only_count===0&&r.errors.length===0,'Incomplete report '+name);
  need(JSON.stringify(r.results.map(c=>c.entry).sort())===JSON.stringify(expectedEntries),'Selection drift '+name);
  need(JSON.stringify(r.results.filter(c=>c.status==='UNRESOLVED').map(c=>c.entry).sort())===JSON.stringify(unresolved),'Record retention drift '+name);
  for(const c of r.results.filter(c=>c.status==='UNRESOLVED'))need(c.reason==='unsupported class attribute Record','Unexpected unresolved reason');
  write(evidence(`readable-reports/${name}.json`),r);
}
const final=reports['experiment-03-original-to-final'];
need(final.matched===35&&final.mismatched===0&&final.unresolved===2&&!final.selected_scope_matches,'Unexpected final measurement');
need(sha(jar)==='9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392','Original archive drift');
const stages=[
  ['baseline-v3',path.join(prev,'build/trial-02-overlay/all-classes')],
  ['experiment-01-original-to-pruned',path.join(build,'experiment-01-saved37-classes')],
  ['experiment-02-plain-original',path.join(build,'experiment-02/all-classes')],
  ['experiment-02-original-to-pruned',path.join(build,'experiment-02-classes')],
  ['experiment-03-original-to-final',path.join(build,'experiment-03-classes')]
];
const stageChecks=[];
for(const [n,dir] of stages) {
  need(files(dir).length===37,'Stage count drift');
  for(const c of reports[n].results)need(sha(path.join(dir,c.entry))===c.recompiled_sha256,'Reported output drift '+n+' '+c.entry);
  stageChecks.push({report:rel(evidence(`reports/${n}.json`)),report_sha256:sha(evidence(`reports/${n}.json`)),directory:rel(dir),selected:37,all_output_hashes_verified:true,counts:counts(reports[n])});
}
const protection=read(evidence('protected-before.json')).map(r=>{
  const actual=sha(r.path);need(actual===r.sha256,'Protected input changed '+r.path);
  return {...r,after_sha256:actual,unchanged:true};
});
for(const p of [java25,path.join(path.dirname(java17),'../lib/modules'),path.join(path.dirname(java17),'../lib/ct.sym')])protection.push({path:path.resolve(p),sha256:sha(p),bytes:fs.statSync(p).size,baseline:'Final static observation; not claimed as historical before/after'});
write(evidence('protected-after.json'),{all_historical_baselines_unchanged:true,inputs:protection});
const nativeRows=[],declarations=[];
const sorted=a=>a.slice().sort((a,b)=>(a.name+a.descriptor).localeCompare(b.name+b.descriptor));
for(const c of original.classes) {
  const p=path.join(build,'experiment-03-classes',c.entry),b=fs.readFileSync(p),v=parseClass(b);
  const fields=v.fields.map(m=>({name:m.name,descriptor:m.descriptor,flags:m.access}));
  const methods=v.methods.map(m=>({name:m.name,descriptor:m.descriptor,flags:m.access}));
  const minimal=m=>({name:m.name,descriptor:m.descriptor,flags:m.flags});
  need(v.name===c.name&&v.major===c.major&&v.minor===c.minor&&v.flags===c.flags&&v.parent===c.superclass&&JSON.stringify(v.interfaces)===JSON.stringify(c.interfaces),'Class declaration drift '+c.entry);
  need(JSON.stringify(sorted(fields))===JSON.stringify(sorted(c.fields.map(minimal))),'Fields drift '+c.entry);
  need(JSON.stringify(sorted(methods))===JSON.stringify(sorted(c.methods.map(minimal))),'Methods drift '+c.entry);
  const native=methods.filter(m=>(m.flags&0x100)!==0);
  const oldNative=c.methods.filter(m=>m.native).map(minimal);
  need(JSON.stringify(sorted(native))===JSON.stringify(sorted(oldNative)),'JNI drift '+c.entry);
  for(const m of native)nativeRows.push({owner:c.name,...m,original_class_sha256:c.sha256,final_class_sha256:sha(p),unchanged:true});
  declarations.push({entry:c.entry,version:[v.major,v.minor],class_flags_unchanged:true,hierarchy_unchanged:true,fields_unchanged:true,method_names_descriptors_flags_unchanged:true,fields,methods});
}
need(nativeRows.length===56,'Native declaration count');
const headerChecks=files(evidence('jni-headers')).map(p=>{
  const n=path.basename(p),base=path.join(prev,'evidence/jni-headers',n),fresh=evidence('experiment-02-jni-headers/'+n);
  need(sha(p)===sha(base)&&sha(p)===sha(fresh),'JNI header drift '+n);
  return {header:n,baseline_sha256:sha(base),saved_copy_sha256:sha(p),new_compile_sha256:sha(fresh),byte_identical:true};
});
need(headerChecks.length===9,'Nine JNI headers required');
write(evidence('jni-unchanged.json'),{method_count:56,owner_count:new Set(nativeRows.map(m=>m.owner)).size,header_count:9,native_declarations:nativeRows,headers:headerChecks,dll_inputs:protection.filter(r=>r.path.toLowerCase().endsWith('.dll')),dlls_only_hashed:true});
write(evidence('declaration-comparison.json'),{scope:'All 37 classes, declaration-only supplement; does not override unresolved Record attributes',classes:declarations});
const gates=[];
for(const n of ['experiment-01','experiment-02']) {
  const r=reports[n+'-raw-to-pruned'];
  const diff=r.results.filter(c=>c.status==='MISMATCH').flatMap(c=>c.differences.map(d=>({entry:c.entry,...d})));
  need(diff.every(d=>d.fact.endsWith('/Code/StackMapTable')),'Nonframe gate difference');
  const pruning=read(evidence('transforms/'+(n==='experiment-01'?'experiment-01-saved37':'experiment-02')+'-pruning.json'));
  need(pruning.classes.length===37&&pruning.original_code_or_frames_consulted===false,'Candidate-only requirement');
  need(pruning.classes.every(c=>c.only_stackmap_attribute_bytes_and_lengths_changed&&c.idempotent),'Raw byte guard failure');
  gates.push({stage:n,strict_only_stackmap_differences:true,unresolved_records_retained:2,raw_byte_guard_all37:true,idempotent_internal_check_all37:true,changed_frames:pruning.classes.reduce((s,c)=>s+c.changed_frames,0),pruned_slots:pruning.classes.reduce((s,c)=>s+c.pruned_slots,0),differences:diff});
}
const bridge=read(evidence('transforms/experiment-03-bridge-exceptions.json'));
const before=fs.readFileSync(bridge.input),after=fs.readFileSync(bridge.output);
need(hashBytes(before)===bridge.input_sha256&&hashBytes(after)===bridge.output_sha256,'Bridge hashes drift');
let at=0;const parts=[];
for(const e of bridge.allowed_edits){need(e.start>=at,'Bridge edit overlap');parts.push(before.subarray(at,e.start),Buffer.from(e.replacement_hex,'hex'));at=e.end;}
parts.push(before.subarray(at));need(Buffer.concat(parts).equals(after),'Bridge raw preservation failure');
const bridgeGate=reports['experiment-03-pruned-to-final'];
const bridgeDiffs=bridgeGate.results.filter(c=>c.status==='MISMATCH');
need(bridgeDiffs.length===1&&bridgeDiffs[0].entry==='com/moonsworth/webosr/wrappers/NativeFuture.class'&&bridgeDiffs[0].differences.length===2&&bridgeDiffs[0].differences.every(d=>d.fact.endsWith('/Exceptions')&&d.recompiled==='<absent>'),'Bridge strict gate');
for(const c of final.results)if(c.entry!=='com/moonsworth/webosr/wrappers/NativeFuture.class')need(sha(path.join(build,'experiment-02-classes',c.entry))===c.recompiled_sha256,'Unrelated final class changed');
write(evidence('safety-gates.json'),{frame_gates:gates,bridge_only_two_exceptions_attributes:true,bridge_allowed_edit_reconstruction_matches:true,bridge_code_attributes_byte_identical:true,other_36_classes_byte_identical:true,bridge_differences:bridgeDiffs});
write(evidence('unresolved.json'),{policy:'unchanged resolved-class-structure-v1',results:final.results.filter(r=>r.status==='UNRESOLVED'),record_attributes_not_removed:true});
const oldFile=path.join(prev,'source-overlay/com/moonsworth/webosr/javascript/FunctionBus.java'),newFile=path.join(own,'source-overlay/com/moonsworth/webosr/javascript/FunctionBus.java');
const a=fs.readFileSync(oldFile,'utf8').replaceAll('\r\n','\n').trimEnd().split('\n'),b=fs.readFileSync(newFile,'utf8').replaceAll('\r\n','\n').trimEnd().split('\n');
// Full-file unified hunk provides an exact independently reviewable source delta without Git.
write(evidence('FunctionBus-v3-to-v4.patch'),`--- ${rel(oldFile)}\n+++ ${rel(newFile)}\n@@ -1,${a.length} +1,${b.length} @@\n`+a.map(s=>'-'+s).join('\n')+'\n'+b.map(s=>'+'+s).join('\n')+'\n');
const javap=path.join(prev,'evidence/original/original-javap.txt'),lines=fs.readFileSync(javap,'utf8').split(/\r?\n/);
const excerpts=[{start:5055,end:5284,reason:'subscribe slot allocation, cache assignments, interface calls and exception interval'},{start:5862,end:6100,reason:'stringToObject enum positive predicate and return/loop topology'}].map(x=>({...x,source:rel(javap),source_sha256:sha(javap),lines:lines.slice(x.start-1,x.end).map((text,i)=>({line:x.start+i,text}))}));
write(evidence('source-provenance.json'),{baseline_source:rel(oldFile),baseline_sha256:sha(oldFile),selected_source:rel(newFile),selected_sha256:sha(newFile),diff:'evidence/FunctionBus-v3-to-v4.patch',edits:[{change:'Class local first; scoped instance map and separately assigned class map',proof:'original javap lines 5065,5079-5081,5091-5093'},{change:'Remove duplicate boolean local; declare MethodHandle after annotation/static checks',proof:'original javap lines 5127,5138,5147,5157'},{change:'Use no-bytecode widening casts to Map on HashMap put/isEmpty calls',proof:'original javap lines 5244,5251,5256,5269 use invokeinterface while frames retain concrete HashMap types'},{change:'Use positive equalsIgnoreCase branch returning enum constant',proof:'original stringToObject instruction differences 118-122 in preserved baseline and original javap excerpt'}],original_bytecode_excerpts:excerpts});
write(evidence('original-class-inventory.json'),original);
write(evidence('final-selected-classes.json'),{report:rel(evidence('reports/experiment-03-original-to-final.json')),classes:final.results,output_inventory:inventory(path.join(build,'experiment-03-classes'))});
const commands=files(evidence('commands')).filter(p=>p.endsWith('.command.json')).map(p=>{
  const end=p.replace('.command.json','.exit.json');need(fs.existsSync(end),'Unknown interrupted command '+p);const r=read(end);need(r.error===null&&r.signal===null&&[0,1].includes(r.exit),'Command failure');return {command:rel(p),command_sha256:sha(p),exit:rel(end),exit_sha256:sha(end),status:r.exit};
});
const executedCompile=commands.filter(c=>c.command.endsWith('experiment-02-compile.command.json'));need(executedCompile.length===1,'Compile budget');
write(evidence('report.json'),{
  schema_version:1,date:'2026-11-29',status:'POSTBUILD_ADAPTED_35_MATCH_2_RECORD_UNRESOLVED',scope:'Separate original webosr.jar only; contributes zero to 17432 main-JAR classes',original_jar_sha256:sha(jar),verifier_sha256:sha(verifier),verifier_unchanged:true,verifier_policy:'resolved-class-structure-v1',baseline:{selected:37,matched:30,mismatched:5,unresolved:2},final:counts(final),new_adapted_matches:5,new_plain_javac_matches:0,all_five_target_mismatches_closed:true,selected_scope_matches:false,whole_original_jar_proven:false,sourceComplete:false,runtimeComplete:false,fullClientComplete:false,compiler:'actual Temurin javac 17.0.19 --release 16; not actual JDK16',frame_tool_launcher:'actual JDK25; reused precompiled unchanged PruneDeadFrameLocals, candidate class major remains 60',new_experiments:[{id:1,hypothesis:'Unchanged proven frame pass on SHA-verified saved37, no compilation',result:counts(reports['experiment-01-original-to-pruned'])},{id:2,hypothesis:'One FunctionBus source experiment, all27 sources/all37 emitted, established frame stage reapplied unchanged',plain_result:counts(reports['experiment-02-plain-original']),result:counts(reports['experiment-02-original-to-pruned'])},{id:3,hypothesis:'Two synthetic bridge Exceptions attributes only, no compilation',result:counts(final)}],new_source_compilations:1,proven_frame_invocations:2,new_bridge_transform_invocations:1,no_synthetic_name_stage_needed:true,stage_checks:stageChecks,commands,final_output:rel(path.join(build,'experiment-03-classes')),jni:{native_methods:56,headers:9,dll_hashes:10,unchanged:true},resume:{first_two_interruptions:'Only saved37 provenance and copied baseline existed; no command start logs, compiler, transform or oracle outputs; recovered static prefix by byte identity. Completed calls never replayed.',measurements_complete:true,finalization_reexecutes_measurements:false},restrictions:{git:false,network:false,gradle:false,subagents:false,target_class_loading:false,target_execution:false,native_execution:false,shared_tool_edits:false,main_manifest_edits:false},limits:['Strict structural policy does not prove byte identity, source identity, full JVM verification or runtime behavior','Two Record attributes remain unresolved by the unchanged oracle','DLL implementations and JNI/runtime/browser parity remain unproven']
});
console.log(JSON.stringify({report:rel(evidence('report.json')),final:counts(final),native_methods:nativeRows.length,headers:headerChecks.length,protected_unchanged:true,measurements_reexecuted:false}));
