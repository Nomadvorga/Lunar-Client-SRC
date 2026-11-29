import fs from 'node:fs';
import path from 'node:path';
import {ROOT,OWN,EV,now,hash,sha,rel,save,pin,text,walk,zipRead,zipWrite,classOwner} from './workbench.mjs';
const build=path.join(ROOT,'fabric-mod/build/render-math-v7-proof');
const doc=path.join(ROOT,'fabric-mod/docs/deobfuscation/roundtrip/render-math-v7.md');
const inv=path.join(OWN,'inventory.json');
const load=p=>JSON.parse(fs.readFileSync(p));
const owned=()=>[...walk(OWN).filter(p=>p!==inv),doc].sort((a,b)=>rel(a).localeCompare(rel(b)));
const selected=load(path.join(OWN,'selection.json')), stack=load(path.join(OWN,'stack-selection.json'));
const first=load(path.join(EV,'trial-01-strict.json')),second=load(path.join(EV,'trial-02-strict-final.json'));
const ordinary=first.results,adapted=second.results;
function checkReports(){
 if(first.selected!==3||first.matched!==3||second.selected!==2||second.matched!==2)throw Error('final reports not fully MATCH');
 for(const r of [...ordinary,...adapted])if(r.status!=='MATCH'||r.differences.length)throw Error('unaccepted selected entry');
 const all=[...ordinary,...adapted].map(c=>c.entry);if(new Set(all).size!==5)throw Error('duplicate gain');
 const base=load(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'));
 const holders=load(path.join(ROOT,'decompiled/roundtrip-candidates/apollo-protobuf-v6/selection.json')).historical92_entries;
 if(base.classes.length!==330||holders.length!==92||all.some(e=>holders.includes(e)||base.classes.some(c=>c.entry===e)))throw Error('deduplication');
 return all;
}
function commandRows(){return walk(EV).filter(p=>p.endsWith('-command.json')).sort().map(p=>{
 const stem=p.slice(0,-13),result=stem+'-result.json',r=load(result),c=load(p);
 if(r.command_sha256!==sha(p)||r.stdout_sha256!==sha(stem+'.stdout.log')||r.stderr_sha256!==sha(stem+'.stderr.log'))throw Error('command receipt drift '+p);
 return{label:path.basename(stem),command_path:rel(p),command_sha256:sha(p),...c,result_path:rel(result),result_sha256:sha(result),...r};
});}
function verifySourceAndStageChains(){
 for(const row of selected.selected){
  if(sha(path.join(ROOT,row.raw))!==row.raw_sha256||sha(path.join(ROOT,row.source))!==row.source_sha256||row.raw_sha256!==row.source_sha256)throw Error('H1 source snapshot drift');
 }
 if(sha(path.join(ROOT,stack.source))!==stack.source_sha256)throw Error('H2 source drift');
 const chains=load(path.join(EV,'trial-02-class-stage-chains.json')).chains;
 const stages={raw:zipRead(path.join(EV,'trial-02-initial-emitted-and-tool-classes.zip')),restored:zipRead(path.join(EV,'trial-02-restored-stage.zip')),pruned:zipRead(path.join(EV,'trial-02-pruned-stage.zip'))};
 for(const c of chains)for(const k of ['raw','restored','pruned']){
  const member=(k==='raw'?'trial-02-raw/':k==='restored'?'classes/':'')+c[k].entry;
  if(hash(stages[k].get(member).bytes())!==c[k].sha256)throw Error('stage SHA mismatch '+member);
 }
 const h1=zipRead(path.join(EV,'trial-01-all-emitted-and-tool-classes.zip'));
 for(const c of ordinary)if(hash(h1.get('trial-01-classes/'+c.entry).bytes())!==c.recompiled_sha256)throw Error('ordinary archive missing');
 for(const c of adapted)if(chains.find(x=>x.entry===c.entry).pruned.sha256!==c.recompiled_sha256)throw Error('adapted strict hash mismatch');
 return chains;
}
function protectedRows(){const pins=load(path.join(EV,'inputs-before.json'));return Object.entries(pins).map(([p,v])=>{const absolute=/^[A-Za-z]:\//.test(p)?p:path.join(ROOT,p);const after=sha(absolute);if(after!==v.sha256)throw Error('protected input changed '+p);return{path:p,before_sha256:v.sha256,after_sha256:after,before_time:v.time,after_time:now(),timing:v.timing,unchanged:true};});}
function draft(){
 if(fs.existsSync(inv))throw Error('sealed; no mutation');checkReports();const chains=verifySourceAndStageChains();
 const late=[
 'decompiled/roundtrip-candidates/render-composite-v6/RESULT.md',
 'decompiled/roundtrip-candidates/hud-math-v5/RESULT.md',
 'render-name-map.json',
 'decompiled/roundtrip-candidates/apollo-options-v5/prepare.ps1'
 ];pin(late.map(p=>path.join(ROOT,p)),'late inspection pin after orientation read; not claimed as pre-inspection protection');
 const pins=load(path.join(EV,'inputs-before.json'));
 pins[rel(process.execPath)].timing='late Node runtime pin during preparation, after discovery; before first Java inspection/compiler/strict invocation';
 pins['lunar-original.jar'].timing='before all original archive byte consumption';
 pins['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'].timing='before all oracle source consumption and compilation';
 pins['decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'].timing='after initial orientation excerpt; before computational deduplication';
 save(path.join(EV,'inputs-before.json'),pins);
 const rows=commandRows();
 save(path.join(EV,'all-measured-invocations.json'),{schema:'render-math-v7-actual-subprocess-receipts',invocations:rows,counts:{subprocesses:rows.length,target_compilers:2,tool_compilers:2,strict_comparisons:4,failed_target_compilers:0},not_coordinator_reports:true});
 const workspace=walk(build).sort();
 const archive=zipWrite(path.join(EV,'complete-build-workspace.zip'),workspace.map(p=>[path.relative(build,p).replaceAll('\\','/'),fs.readFileSync(p)]));
 save(path.join(EV,'complete-build-workspace-readback.json'),{...archive,build_workspace:rel(build),workspace_files:workspace.map(p=>({path:rel(p),sha256:sha(p),bytes:fs.statSync(p).size})),all_new_tool_and_target_outputs:true,loose_build_classes:'Transient ignored working copies; every byte is durable in the safe ZIP and member inventory.'});
 const a1=load(path.join(EV,'trial-01-emitted-inventory.json'));if(!a1.scope_complete||a1.compiler_exit!==0)throw Error('H1 closure incomplete');
 const a2=load(path.join(EV,'trial-02-raw-emitted-inventory.json'));if(!a2.complete||a2.compiler_exit!==0)throw Error('H2 closure incomplete');
 const closures=[...selected.selected.map((x,i)=>({source:x.source,source_sha256:x.source_sha256,label:['JOML/Vecmath matrix converter','Matrix3f-to-vector render helper','Bone-transform callback contract'][i],classification:'complete ordinary source unit',compiler_scope:'trial-01',compiler_exit:0,entries:x.closure.map(c=>c.entry),nested_anonymous_additional_synthetic_outputs:0})),{source:stack.source,source_sha256:stack.source_sha256,label:'Render-transform stack and nested vector/quaternion state',classification:'complete adapted source unit',compiler_scope:'trial-02',compiler_exit:0,entries:stack.closure.map(c=>c.entry),nested_anonymous_additional_synthetic_outputs:1}];
 save(path.join(EV,'complete-source-closures.json'),{complete_source_units:4,complete_ordinary_source_units:3,complete_adapted_source_units:1,entries:closures,ordinary_nested_in_adapted_units:0,unaccepted_fragments:[],failed_compiler_scopes:[],failed_strict_scopes:['trial-02 raw alias','trial-02 inverse-type before pruning']});
 const entryRecords=[...ordinary.map(x=>({...x,classification:'ordinary',measurement:'manual actual javac + unchanged strict oracle; no coordinator record'})),...adapted.map(x=>({...x,classification:'adapted',measurement:'manual actual javac + unchanged generic type restoration/liveness + unchanged strict oracle'}))];
 save(path.join(EV,'accepted-entries.json'),{new_ordinary_count:3,new_adapted_count:2,total:5,complete_source_units:4,entries:entryRecords,baseline_204ordinary_126adapted_overlap:[],historical92_overlap:[],registered_manifest:null});
 save(path.join(EV,'historical-no-replay-receipt.json'),{prior_orientation:late.map(p=>({path:p,sha256:sha(path.join(ROOT,p))})),old_target_compiler_replays:0,old_strict_replays:0,old_fixture_replays:0,finite_hud_interpreter_runs:0,known_render_composite_pruner_retries:0,new_target_compiler_scopes:['three fresh H1 source owners','fresh H2 outer and nested render-transform source closure'],candidate_transformations:'Only existing unchanged CompilationNamespaceView and PruneDeadFrameLocals. New CP reader only validates internal owner for unchanged dependency-entry extraction.',source_repairs:'H2 nine type/declaration lines plus incidental comment trailing-space difference; exact line delta and raw snapshot preserved.',missing_historical_configuration_streams:'Not used, reconstructed or relabeled verified.'});
 const pRows=protectedRows();
 const finalResult={schema:'render-math-v7-result',status:'COMPLETE_SOURCE_CLOSURES_STRICT_MATCH',new_ordinary:3,new_adapted:2,complete_source_units:4,ordinary_complete_units:3,adapted_complete_units:1,compiler_hypotheses:2,maximum_compiler_hypotheses:3,optional_final_subset_compiles:0,failed_compiler_scopes:0,full_failed_strict_scopes_retained:2,unchanged_nested_pruner_stage_retained:true,entries:entryRecords,protected_inputs:pRows.length,no_background_mutations:true,runtime_or_universal_math_proof:false};
 save(path.join(OWN,'RESULT.json'),finalResult);
 const table=rows.map(r=>`| ${r.label} | ${r.exit} |`).join('\n');
 const entryText=entryRecords.map(r=>`- **${r.classification}**: \`${r.entry}\`\n  Original SHA-256: \`${r.original_sha256}\`; final candidate: \`${r.recompiled_sha256}\`.`).join('\n');
 const unitText=closures.map(c=>`- ${c.label}: **${c.classification}**, ${c.entries.length} class${c.entries.length===1?'':'es'}; source \`${c.source}\` (SHA-256 \`${c.source_sha256}\`).`).join('\n');
 const docText=`# Seventh-cycle render math source recovery — assignment 10/15

**PASS: 3 new ordinary + 2 new adapted identities; 4 complete source units.**
Two materially new target compiler hypotheses were used out of at most three;
zero optional final subset compilations. Both target javac commands exited 0.
All five final selected identities MATCH under the unchanged strict oracle.

## Exact accepted entries

${entryText}

These additions are disjoint from the frozen 204 ordinary / 126 adapted main-JAR
index and the separately excluded historical 92 option holders. The complete
92-entry set and exact five-entry checks are retained. Concurrent cycle-seven
additions are not part of this baseline and no concurrent aggregate is claimed.

## Complete source units and output ownership

${unitText}

The first compiler scope emits exactly three classes. The second emits exactly
the outer and its one static nested class: no anonymous or additional synthetic
class output. Every emitted target class is strictly compared and every helper
class is archived. The nested final identity remains adapted because its source
needs a temporary type alias; there is no ordinary fragment hidden in that unit.
Ordinary gains are manual-command measurements, not fabricated coordinator
records. No registered ordinary manifest was created.

## Source and adaptation evidence

H1 sources are byte-identical snapshots of pinned raw decompilation. JDK 17 with
release 17 reproduces their matrix member/call facts and callback descriptor.
H2 raw CFR conflates outer and nested simple names. Original descriptors and
NEW/ANEWARRAY owners establish the nested state type. Nine source lines repair
type references/declarations to temporary Entry; the copy method name remains
unchanged. One incidental comment trailing-space change is explicitly retained
in the complete line delta. No source was edited after its compiler measurement.

Unchanged generic CompilationNamespaceView restores the nested binary/type names.
At that stage the nested class MATCHes; the outer has exactly one differing fact,
push()V Code/StackMapTable. Unchanged candidate-only PruneDeadFrameLocals removes
one dead this slot at bytecode PC 49, retaining the two live nested locals. Its
report proves non-StackMap bytes preserved and candidate idempotence. No original
code/frames are supplied to that transformer. The nested class is byte-identical
through pruning; its no-op stage is preserved. Both final classes MATCH. Bytecode
PC 49 in the pruner differs from instruction ordinal 29 in strict facts.

All raw, inverse-type and pruned class bytes, per-class hashes, full javap logs,
source snapshots/patches, specifications, actual tool classes and unchanged tools
are retained. No original instruction/frame graft, metadata stripping, constant
pool workaround, recomputed original frames, stubs or oracle weakening occurred.

## Failed scopes and helper development

No target compiler scope failed. The full raw-alias strict scope is retained:
0 MATCH / 1 MISMATCH / 1 ORIGINAL_MISSING. The full inverse-type strict scope is
retained: 1 MATCH / 1 MISMATCH. Neither is relabeled as a successful full scope.
The final complete strict scope is 2 MATCH. Reports retain all original-only
names as well as every selected result; no supplemental projection deletes a
failure. The raw outer has 34 differing keys, below the oracle's 40-key ceiling;
individual long diagnostic values follow the unchanged oracle's truncation
policy. Complete original/restored/pruned javap and full pruner local lists retain
the exact frame detail rather than claiming truncated strings are complete.

Python's Windows Store alias was unavailable. A Node setup attempt selected a
nonexisting ASM commons path and stopped before any compiler; the failed helper
snapshot is retained. One new candidate snapshot command was rejected with exit 2
because its report path was outside fabric-mod/build. That rejected command and
driver/spec snapshot remain intact; a separate corrected build-path invocation
succeeded. No target compiler or completed historical measurement was replayed.

## Actual commands and environment

Every row below has exact executable/argv/cwd, executable SHA-256, start/end time,
stdout/stderr bytes and hashes, actual exit and error state in evidence. The
consolidated file is evidence/all-measured-invocations.json.

| Actual new subprocess | Exit |
| --- | ---: |
${table}

Target compiler: C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe.
Both target commands use --release 17 -proc:none -implicit:none -g:none -encoding
UTF-8 and an explicit empty sourcepath. Strict runs use actual JDK 17; generic
adaptation tools are built/run with actual JDK 21.0.11. Compiler release/modules/
source archives and executables are SHA pinned. No target/client class is loaded
or executed; javap and parsers inspect bytes only. No background job was started.

Genuine JOML 1.10.5 is consumed from the existing local Gradle cache. Vecmath is an
exact-entry view of existing original-archive library bytes: declared javax.vecmath
owners only, byte-identical donor members, full read-back hashes, and fresh
duplicate/ownership/multi-release/mislabeled-owner rejection controls. No entire
client donor is appended to a compiler classpath. Local standalone Vecmath JAR
searches in the repository and user tree did not find one; other locations remain
unsearched. JOML/Vecmath implementations remain binary dependencies, not recovered
source gains. Existing local ASM 9.8 supplies only offline generic tools.

## Preservation and seal

The source selection, main archive, oracle, frozen index, actual dependency/tool
bytes and ${pRows.length} protected input paths are hashed. Initial orientation
reads, later inspection pins and the late Node-runtime discovery pin are labeled
with their real timing; no retroactive before-inspection assertion is made.
All protection rows must match before final inventory publication.

The original archive remains SHA-256
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441;
the unchanged strict verifier remains
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991.
Only the owned new render-math-v7 subtree, matching new Fabric document and unique
render-math-v7-proof build workspace were written. No Git command, delegation,
downloads, shared/historical edits, target loading/execution or old test replays.

Safe ZIPs preserve every emitted class and failed/no-op stage. The complete build
workspace ZIP has a checked full member read-back; ignored loose build files are
working copies, never the sole durable evidence. inventory.json is the last
durable write and lists every owned artifact including this document, excluding
only itself. Its terminal SHA is delivered separately to avoid a circular hash.
No background mutations remain. No changes may be made after terminal sealing.

This is resolved structural parity under the unchanged oracle's debug/constant
pool policy. It is not original-source identity, raw classfile equality, JVM
verification, dependency-linkage proof, runtime/client integration, rendered-image
equivalence, or a universal mathematical/behavioral proof.
`;
 fs.writeFileSync(path.join(OWN,'RESULT.md'),docText);fs.mkdirSync(path.dirname(doc),{recursive:true});fs.writeFileSync(doc,docText);
 save(path.join(EV,'preseal-checks.json'),{time:now(),status:'PASS',gain_count:5,complete_units:4,source_stage_chains_verified:chains.length,actual_subprocesses:rows.length,complete_build_archive:archive.sha256,complete_build_files:workspace.length,all_protected_unchanged:true,no_loose_classfiles_in_durable_tree:!walk(OWN).some(p=>p.endsWith('.class')),no_background_tasks_started:true});
 console.log(JSON.stringify({status:'DRAFT_READY_FOR_READBACK',gains:5,complete_units:4,subprocesses:rows.length,protected_inputs:pRows.length,workspace_files:workspace.length}));
}
function seal(){
 if(fs.existsSync(inv))throw Error('already sealed; no mutation');checkReports();verifySourceAndStageChains();commandRows();
 if(sha(doc)!==sha(path.join(OWN,'RESULT.md')))throw Error('matching document mismatch');
 const rows=protectedRows();
 save(path.join(OWN,'protected-hashes.json'),{schema:'render-math-v7-protected-before-after',status:'PASS',time:now(),orientation_timing_explicit:true,files:rows});
 const files=owned().map(p=>({path:rel(p),sha256:sha(p),bytes:fs.statSync(p).size}));
 if(files.some(x=>x.path.includes('\\')))throw Error('nonportable inventory path');
 save(inv,{schema:'render-math-v7-terminal-inventory',sealed_at:now(),self_excluded:true,durable_artifacts:files.length,transient_build_copies_archived:true,files});
 console.log(JSON.stringify({status:'SEALED',inventory_sha256:sha(inv),artifacts:files.length,new_ordinary:3,new_adapted:2,complete_units:4,no_background_mutations:true}));
}
function verify(){
 const i=load(inv);const paths=owned().map(rel).sort(),recorded=i.files.map(f=>f.path).sort();if(JSON.stringify(paths)!==JSON.stringify(recorded))throw Error('terminal coverage mismatch');
 for(const f of i.files)if(sha(path.join(ROOT,f.path))!==f.sha256)throw Error('terminal artifact drift '+f.path);
 const p=load(path.join(OWN,'protected-hashes.json'));for(const f of p.files){const q=/^[A-Za-z]:\//.test(f.path)?f.path:path.join(ROOT,f.path);if(sha(q)!==f.before_sha256||f.after_sha256!==f.before_sha256)throw Error('protected drift '+f.path);}
 checkReports();verifySourceAndStageChains();console.log(JSON.stringify({status:'READ_ONLY_TERMINAL_VERIFICATION_PASS',inventory_sha256:sha(inv),artifacts:i.files.length,protected_inputs:p.files.length,new_ordinary:3,new_adapted:2,complete_units:4,no_background_mutations:true}));
}
const mode=process.argv[2];if(mode==='draft')draft();else if(mode==='seal')seal();else if(mode==='verify')verify();else throw Error('draft|seal|verify required');
