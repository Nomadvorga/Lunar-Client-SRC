'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),zlib=require('node:zlib'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'),base='decompiled/agent45-wave2/41-dependency-frontier/',pins=new Map(),outputs=new Map();
const digest=b=>crypto.createHash('sha256').update(b).digest('hex');
const relative=p=>path.relative(root,p).replaceAll('\\','/');
function read(p){const b=fs.readFileSync(path.resolve(root,p));pins.set(p,{path:p,bytes:b.length,sha256:digest(b)});return b;}
function json(p){return JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));}
function output(n,d){assert(!outputs.has(n));outputs.set(n,JSON.stringify(d,null,2)+'\n');}
function strings(v,fn){
 if(typeof v==='string')fn(v);
 else if(Array.isArray(v))for(const a of v)strings(a,fn);
 else if(v&&typeof v==='object')for(const[k,a]of Object.entries(v))if(!/original[_-]?only|originals|original_inventory|original_class_entries/i.test(k))strings(a,fn);
}
function identity(s){s=s.replaceAll('\\','/');const i=s.indexOf('com/');return i<0?null:s.slice(i).replace(/\.(?:java|class)$/,'').split('$')[0];}
const admittedDoc=json(base+'admitted663.json'),admitted=new Map(admittedDoc.entries.map(x=>[x.entry,x]));
assert.deepEqual(admittedDoc.counts,{ordinary:331,adapted:332,union:663});assert.equal(admitted.size,663);
const discovery=json(base+'discovery.json'),spec=json(base+'measurement-spec.json'),measurement=json(base+'exact-dependencies.json'),reviews=json(base+'source-review.json');
const originalIndex=new Map(spec.originals.map(c=>[c.entry,c])),originalNames=new Set(spec.originals.map(c=>c.owner));
const bytecodeReport=json('fabric-mod/build/deobfuscation/bytecode/report.json');
assert.equal(digest(read('fabric-mod/build/deobfuscation/bytecode/classes.csv')),bytecodeReport.artifacts['classes.csv'].sha256);
assert.equal(bytecodeReport.input.sha256,spec.original_jar_sha256);assert.equal(bytecodeReport.complete,true);
assert.equal(bytecodeReport.counters.failed,0);assert.equal(bytecodeReport.counters.multi_release_entries,0);
assert.equal(originalIndex.size,17432);assert.equal(digest(read('lunar-original.jar')),spec.original_jar_sha256);
assert.equal(digest(read(base+'measurement-spec.json')),measurement.measurement_spec_sha256);
assert.equal(measurement.original_jar_sha256,spec.original_jar_sha256);
assert.equal(measurement.target_execution,false);assert.equal(measurement.jar_entry_enumeration,false);assert.equal(measurement.full_closure_proven,false);
let parsedClassfiles=0;
for(const c of measurement.results)for(const f of c.classfiles){
 const indexed=originalIndex.get(f.entry);assert(indexed,'class missing from pinned index '+f.entry);
 assert.equal(f.sha256,indexed.sha256,'measured/index hash disagreement '+f.entry);
 assert.equal(f.bytes,indexed.bytes,'measured/index size disagreement '+f.entry);parsedClassfiles++;
}
assert.equal(parsedClassfiles,39);assert.equal(parsedClassfiles,measurement.original_classfile_reads);assert.equal(measurement.results.length,35);
assert(parsedClassfiles<=measurement.maximum_classfile_reads);
for(const d of spec.dependencies)assert.equal(digest(read(d.path)),d.sha256,'supplied dependency drift '+d.path);
assert.equal(digest(fs.readFileSync(measurement.platform_image.path)),measurement.platform_image.sha256,'platform image drift');

const reservationPath='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const reservation=json(reservationPath),reservedOwners=new Set(reservation.reserved_source_owner_roots),dispatch=json('decompiled/agent45-wave2/dispatch.json');
const excludedOwners=new Map(discovery.topic_exact_owners.map(owner=>[owner,[{kind:'native-topic-trace-or-initial-peer-metadata'}]]));
function exclude(owner,evidence){
 if(!originalNames.has(owner))return;
 if(!excludedOwners.has(owner))excludedOwners.set(owner,[]);
 const rows=excludedOwners.get(owner);if(!rows.some(e=>JSON.stringify(e)===JSON.stringify(evidence)))rows.push(evidence);
}
const peerSnapshot=[];
for(const w of dispatch.workers.filter(w=>w.task<=15)){
 const dir=path.join(root,'decompiled/agent45-wave2',w.scope),seen=new Set(),meta=[],sourcePaths=[];
 if(fs.existsSync(dir)){
  const files=fs.readdirSync(dir,{withFileTypes:true}).filter(d=>d.isFile()&&d.name.endsWith('.json')).map(d=>path.join(dir,d.name));
  const selection=path.join(dir,'evidence','selection.json');if(fs.existsSync(selection))files.push(selection);
  for(const p of files){
   if(fs.statSync(p).size>2*1024*1024)continue;
   const rp=relative(p),d=json(rp);meta.push(pins.get(rp));
   strings(d,s=>{const owner=identity(s);if(owner&&originalNames.has(owner)){seen.add(owner);exclude(owner,{task:w.task,path:rp,kind:'peer-metadata-reference'});}});
  }
  const src=path.join(dir,'sources');
  if(fs.existsSync(src)){
   const queue=[src];let count=0;
   while(queue.length){const parent=queue.shift();for(const e of fs.readdirSync(parent,{withFileTypes:true})){
    const f=path.join(parent,e.name);
    if(e.isDirectory())queue.push(f);
    else if(e.isFile()&&e.name.endsWith('.java')){
     assert(++count<=1500,'peer source path bound exceeded '+w.scope);
     const owner=identity(relative(f));if(owner&&originalNames.has(owner)){seen.add(owner);sourcePaths.push(relative(f));exclude(owner,{task:w.task,path:relative(f),kind:'peer-source-path-only'});}
    }
   }}
  }
 }
 peerSnapshot.push({task:w.task,scope:w.scope,directory_present:fs.existsSync(dir),metadata:meta,source_paths:sourcePaths.sort(),observed_owner_or_reference_roots:[...seen].sort(),qualification:'Point-in-time read-only metadata/path screen. References are conservatively excluded even when not the peer task source owner.'});
}
for(const n of ['CRRRHIIOROHIIOHRHHHRHOHIHCROHC','CCCIIRCCRROOHRROOHRICOCRRIIHOO','COIRICIRIIORIRCORHOHICHOHHHRHO','CCIHRCIHIIRIRCCRORROORHRRRICCC','RHOOCIRCIOICHIOOOCHOIHRRROIIOC'])exclude('com/moonsworth/lunar/client/util/'+n,{task:15,kind:'conservative-bootstrap-environment-topic-policy'});
exclude('com/moonsworth/lunar/client/util/HCHOIHIRCROIOHHRHIOIOIOORRRIRC',{task:12,kind:'conservative-event-registration-topic-policy'});
const topicPrefixes=[
 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/',
 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/',
 'com/moonsworth/lunar/client/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/',
 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
];
const topicOverlap=owner=>excludedOwners.has(owner)||topicPrefixes.some(p=>owner.startsWith(p));
output('exclusions.json',{schema:'task41-read-only-topic-exclusions-v2',tasks:peerSnapshot,exact_owners:[...excludedOwners].sort(([a],[b])=>a.localeCompare(b)).map(([owner,evidence])=>({owner,evidence})),topic_prefixes:topicPrefixes,topic_patterns:discovery.topic_patterns,reservation_snapshot:{path:reservationPath,baseline:reservation.baseline,qualification:'Historical additional avoidance boundary; admissions use the reconstructed 663-identity baseline.'},reservation_writes:0});

const history=[];
for(const p of json(base+'discovery-input-pins.json').inputs.map(p=>p.path).filter(p=>p.startsWith('decompiled/roundtrip-candidates/')&&/(?:roundtrip-batch.*|batch.*|selection|discovery|RESULT|result)\.json$/.test(path.basename(p))))history.push({path:p,document:json(p)});
const compilerPath='decompiled/roundtrip-candidates/cycle-index-v8/compiler-scopes.json.gz',compilerScopes=JSON.parse(zlib.gunzipSync(read(compilerPath)));
const ledgerPath='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-third-cycle/cumulative-ledger.json',oldLedger=json(ledgerPath),priorFailures=json(base+'prior-failure-evidence.json');
const policies=[
 {name:'ORHCIRRHIIIOHOCOOIOIRORIOCCICR',label:'Number parsing and display formatting helper',barriers:[],next:'In a newly assigned recovery tree, compile the exact single source with -proc:none, the pinned original bytes for already-admitted CHRCRHIHIIIHCRIHHOHHCCCHHHICOC, and genuine Lombok; then run the unchanged strict policy. This task performs no compilation of target sources.'},
 {name:'HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH',label:'GZIP/Base64 string codec helper',barriers:['The raw source calls checked-I/O APIs without throws clauses or explicit checked-exception handling. Original methods have empty declared Exceptions lists; adding throws IOException would alter structure.'],next:'Inspect original method Code and exception-handler lowering for RHHOHRCHRIOIHCHRICCRHRICIOHIIO(Ljava/lang/String;)Ljava/lang/String; and IROICCIOOIIIRCIRICHOOOHCHCORIC(Ljava/lang/String;)Ljava/lang/String; before attempting source repair. Preserve the original empty Exceptions lists.'},
 {name:'CRIHCRIRROOHHOHCCHOCIICHHIRRHR',label:'Buffered rewindable InputStream helper',barriers:['The raw read/available/close methods call checked-I/O APIs without throws clauses or explicit checked-exception handling. Original methods have empty declared Exceptions lists.'],next:'Resolve checked-exception source lowering against original Code for read([BII)I, available()I and close()V before a compile attempt. Preserve synchronization, stream-state members and the empty original Exceptions lists.'}
];
function dependencies(c){return c.dependencies.filter(d=>!d.internal_to_source_owner&&d.evidence.some(e=>e.kind!=='reflectionstring')).map(d=>({...d,admission:admitted.get(d.owner+'.class')||null}));}
function counts(c){
 const d=dependencies(c);
 return {class_count:c.classfiles.length,typed_external_owners:d.length,missing_typed_dependencies:d.filter(d=>d.resolution==='MISSING').length,ambiguous_typed_dependencies:d.filter(d=>d.resolution==='AMBIGUOUS').length,unadmitted_original_dependency_identities:d.filter(d=>d.resolution==='ORIGINAL'&&!d.admission).length,admitted_original_dependencies:d.filter(d=>d.resolution==='ORIGINAL'&&d.admission).length,platform_dependencies:d.filter(d=>d.resolution==='PLATFORM').length,supplied_dependency_owners:d.filter(d=>d.resolution==='SUPPLIED').length,known_type_use_annotation_sites:c.dependencies.flatMap(d=>d.evidence).filter(e=>/TypeAnnotations/.test(e.site)).length};
}
const selections=[],historyScreen=[];
for(const [i,policy]of policies.entries()){
 const owner='com/moonsworth/lunar/client/util/'+policy.name,c=measurement.results.find(c=>c.owner===owner),s=spec.candidates.find(c=>c.owner===owner),r=reviews.reviews.find(r=>r.owner===owner);
 assert(c&&s&&r,'missing measured candidate '+owner);assert(!topicOverlap(owner)&&!reservedOwners.has(owner),'topic/reservation collision '+owner);
 const closure=spec.originals.filter(x=>x.owner===owner||x.owner.startsWith(owner+'$'));
 assert.deepEqual(closure.map(x=>x.entry).sort(),c.classfiles.map(x=>x.entry).sort());assert(closure.every(x=>!admitted.has(x.entry)));
 const hits=[];
 for(const h of history)strings(h.document,v=>{if(identity(v)===owner&&!hits.some(x=>x.path===h.path))hits.push({path:h.path,kind:'candidate-metadata'});});
 for(const h of compilerScopes)strings({input_metadata:h.input_metadata,native_command:h.native_command,complete_emitted_inventory:h.complete_emitted_inventory},v=>{if(identity(v)===owner&&!hits.some(x=>x.id===h.id&&x.scope===h.scope))hits.push({path:compilerPath,id:h.id,scope:h.scope,kind:'indexed-compiler-scope'});});
 const oldObservations=(oldLedger.classes||[]).find(x=>x.entry===owner+'.class')?.observations||[];
 assert.equal(hits.length,0,'prior history requires review '+owner);assert.equal(oldObservations.length,0);
 const metrics=counts(c);assert.equal(metrics.missing_typed_dependencies,0);assert.equal(metrics.ambiguous_typed_dependencies,0);assert.equal(metrics.unadmitted_original_dependency_identities,0);assert.equal(metrics.known_type_use_annotation_sites,0);assert(!r.flags.record&&!r.flags.enum);
 assert.equal(digest(read(s.source)),r.source.sha256,'selected source drift');
 const methods=c.classfiles.flatMap(f=>f.declared_methods.map(m=>({owner:m[1],name:m[2],descriptor:m[3],access:m[4],has_code:m[5]==='true',instructions:Number(m[9]),declared_exceptions:m[11]?m[11].split(';'):[]})));
 const fields=c.classfiles.flatMap(f=>f.declared_fields.map(v=>({owner:v[1],name:v[2],descriptor:v[3],access:v[4],constant_kind:v[5]})));
 const prior_history={candidate_metadata_files_screened:history.length,indexed_compiler_scopes_screened:compilerScopes.length,older_plain_ledger_observations:oldObservations,hits,qualification:'Fresh within the recorded bounded history/peer screen; no exhaustive all-archive no-attempt claim.'};
 selections.push({rank:i+1,owner,label:policy.label,status:'UNADMITTED_STATIC_SELECTION_ONLY',source:r.source,source_lines:r.lines,complete_source_owner_closure:closure.map(x=>({entry:x.entry,original_sha256:x.sha256,bytes:x.bytes})),closure_basis:'Every owner.class and owner$*.class row in the pinned complete BytecodeIndex, re-read and rehashed by exact archive entry. Binary source-owner closure only; not transitive dependency closure.',metrics:{...metrics,methods:methods.length,instructions:s.total_instructions},fields,methods,dependencies:dependencies(c),source_imports:r.imports,opaque_attributes:c.classfiles.map(f=>({entry:f.entry,attributes:f.opaque_attributes})),source_barriers:policy.barriers,prior_history,excluded_topic_overlap:[],admitted_overlap:[],reservation_snapshot_overlap:[],next_action:policy.next,recovery_proven:false,runtime_proven:false});
 historyScreen.push({owner,...prior_history});
}
assert.equal(selections.length,3);
const selectedOwners=new Set(selections.map(s=>s.owner)),screening=[],deferred=[];
for(const [row,c]of measurement.results.entries()){
 const r=reviews.reviews.find(r=>r.owner===c.owner),m=counts(c),topic=topicOverlap(c.owner),reserved=reservedOwners.has(c.owner),strictBarrier=r.flags.record||m.known_type_use_annotation_sites>0;
 const disposition=selectedOwners.has(c.owner)?'RANKED':topic?'EXCLUDED_TASK01_15':reserved?'EXCLUDED_HISTORICAL_RESERVATION':strictBarrier?'DEFERRED_STRICT_POLICY':'NOT_SELECTED_DEPENDENCY_COST';
 screening.push({owner:c.owner,disposition,metrics:m,source_flags:r.flags,topic_evidence:excludedOwners.get(c.owner)||[],exact_evidence:{path:base+'exact-dependencies.json',results_index:row}});
 if(!topic&&!reserved&&strictBarrier&&m.missing_typed_dependencies<=1&&m.unadmitted_original_dependency_identities<=2){
  const typeUse=c.dependencies.flatMap(d=>d.evidence).filter(e=>/TypeAnnotations/.test(e.site));
  deferred.push({owner:c.owner,class_entries:c.classfiles.map(f=>({entry:f.entry,sha256:f.sha256})),metrics:m,reason:r.flags.record?'Original Record structure and CFR extends Record/ObjectMethods.bootstrap output require reconstruction; the unchanged strict policy rejects Record.':'Original type-use annotation structure is unsupported by the unchanged strict verifier; low dependency cost does not remove that proof barrier.',type_use_evidence:typeUse,source:r.source,source_flags:r.flags,dependencies:dependencies(c),strict_policy_evidence:{path:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',lines:[699,1154]},exact_evidence:{path:base+'exact-dependencies.json',results_index:row},recovery_proven:false});
 }
}
const excludedMath='com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR';
assert(topicOverlap(excludedMath));assert(!selectedOwners.has(excludedMath));
output('screened-candidates.json',{schema:'task41-bounded-measured-candidate-screen-v1',owners:screening,qualification:'Screened data includes rejected/topic owners; only ranked-frontier.json proposes next recovery owners.'});
output('deferred-frontier.json',{schema:'task41-deferred-low-dependency-owners-v2',owners:deferred,historical_failures:priorFailures.named_failure_examples,qualification:'Deferred rows are not counted as ready or proposed target recoveries. Dependency costs and exact sites are retained separately from strict-policy barriers.'});
output('history-screen.json',{schema:'task41-bounded-freshness-screen-v2',manifest_count:history.length,compiler_scope_count:compilerScopes.length,old_ledger:ledgerPath,selections:historyScreen,limits:'Only recorded existing indexes/metadata and peer snapshots were screened. Absence is not exhaustive historical freshness or source parity.'});
output('ranked-frontier.json',{schema:'task41-ranked-unadmitted-source-owner-frontier-v2',status:'STATIC_FRONTIER_DERIVED',admitted_baseline:admittedDoc.counts,original_jar_sha256:spec.original_jar_sha256,ranking_policy:['Exclude admitted, historical reserved and task01-15 observed/topic owners.','Require zero missing/ambiguous direct typed dependencies and zero unadmitted original direct dependency identities.','Prefer no observed source repair barrier; among checked-exception helpers prefer the smaller one.','Keep source/compiler/strict-policy barriers separate from dependency bytes; selection is not recovery proof.'],input_universe:{original_jar:{path:'lunar-original.jar',sha256:spec.original_jar_sha256},platform:measurement.platform_image,supplied_jars:spec.dependencies},measurement:{owners:measurement.results.length,exact_original_classfiles_parsed:parsedClassfiles,jar_entry_enumeration:false,full_jar_reparse:false,target_execution:false,tool_entrypoint:'Task41ExactFrontier (owned exact-entry adapter)',reused_unchanged_classes:['RecoveryDependencyFrontier.Extractor','BytecodeIndex.Parser'],analysis_only_classpath:base+'tool-classes',historical_tool_output_guard_preserved:true},selections,limits:['Direct typed dependencies only; no transitive or runtime closure claim.','Generic Signature, stack-map/debug types and unknown attributes remain outside extraction. Source imports supplement but do not prove compiler resolution.','Platform resolution uses the pinned JDK 21 image; this does not prove API availability on all target JVM versions.','Missing means absent from the explicit original/platform/Lombok universe; other local JARs were not searched.','No target source compilation, strict comparison, JVM verification, transformation or execution was performed.','Admissions and reservation ledgers are untouched; selections create no reservation.']});
output('finalization-recovery.json',{schema:'task41-finalization-recovery-v1',attempts:[{command:"node 'decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs'",exit:1,reason:'topic/reservation collision '+excludedMath,partial_output:base+'finalization-attempt01-exclusions.json',retained_implementation:base+'finalize-attempt01.cjs'},{command:"node 'decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs'",adjustment:'Removed arithmetic utility after fresh peer metadata and two Task02 source paths established overlap. Reused the completed 39-class measurement; no target analysis was repeated.'}],superseded_failure_summary:{path:base+'existing-failure-index-summary.json',replacement:base+'prior-failure-evidence.json',reason:'The first summary treated an array as an object. The corrected summary records 76 failed-native receipt records and samples without misinterpreting the root.'}});

const observations=new Map();
function remember(p,stage){if(!observations.has(p.path))observations.set(p.path,[]);observations.get(p.path).push({...p,stage});}
for(const n of ['discovery-input-pins.json','measurement-input-pins.json'])for(const p of json(base+n).inputs)remember(p,n);
for(const p of pins.values())if(!p.path.startsWith(base))remember(p,'finalization-read');
const preservation=[];
for(const [p,seen]of observations){
 const b=fs.readFileSync(path.resolve(root,p)),current=digest(b),same=seen.every(o=>current===o.sha256),dynamic=p.startsWith('decompiled/agent45-wave2/')&&!p.startsWith(base);
 if(!dynamic)assert(same,'immutable input changed from recorded hash '+p);
 preservation.push({path:p,bytes:b.length,observations:seen,current_sha256:current,unchanged:same,classification:dynamic?'peer-observation':'immutable-input'});
}
output('input-preservation.json',{schema:'task41-input-preservation-v2',immutable_inputs_unchanged:true,shared_edits:false,inputs:preservation,platform_image:{...measurement.platform_image,rehashed_unchanged:true}});
output('commands.json',{schema:'task41-substantive-command-record-v2',commands:[
 {command:"node 'decompiled/agent45-wave2/41-dependency-frontier/discover.cjs'",exit:0,purpose:'Index discovery and admitted663 reconstruction.'},
 {command:"node 'decompiled/agent45-wave2/41-dependency-frontier/prepare-measurement.cjs'",exit:0,purpose:'Prepare 35 owners/39 classfiles and pin static inputs.'},
 {command:"node 'decompiled/agent45-wave2/41-dependency-frontier/run-measurement.cjs'",exit:0,purpose:'Compile and run static analysis tools only.'},
 ...['toolchain-version','compile-static-tools','measure-exact-entries'].map(n=>({receipt:base+n+'.exit.json',...json(base+n+'.exit.json')})),
 {command:"node 'decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs'",attempt:1,exit:1,reason:'Updated peer topic-overlap assertion; see finalization-recovery.json.'},
 {command:"node 'decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs'",attempt:2,purpose:'Remove overlapping owner, validate and publish three ranked static selections; caller confirms process exit.'}
],orientation:'Additional reads, bounded Node summaries, listings and text searches were read-only. One broad initial grep timed out and was replaced by indexed/exact reads. Python was unavailable; Node was used. No network, target entrypoint, nested agent, Gradle, Git mutation or dependency installation was invoked.'});
const measurements={indexed_original_classes:17432,indexed_source_owner_groups:discovery.source_owner_groups,history_metadata_files:history.length,history_compiler_scopes:compilerScopes.length,candidate_owners_measured:measurement.results.length,exact_original_classfiles_parsed:parsedClassfiles,ranked_owners:selections.length,ranked_unadmitted_identities:selections.reduce((n,s)=>n+s.metrics.class_count,0),missing_typed_dependencies_in_selected_frontier:0,ambiguous_typed_dependencies_in_selected_frontier:0,unadmitted_original_dependency_identities_in_selected_frontier:0,ranked_with_source_repair_caveats:selections.filter(s=>s.source_barriers.length).length,new_recovered_identities:0,new_admissions:0,reservations_written:0,target_source_compilations:0,target_executions:0};
const result={schema:'agent45-wave2-task41-result-v2',task:41,status:'STATIC_FRONTIER_DERIVED_NO_NEW_RECOVERY_PROOF',owned_path:base.replace(/\/$/,''),admitted_baseline:admittedDoc.counts,measurements,ranked_owners:selections.map(s=>({rank:s.rank,owner:s.owner,class_entries:s.complete_source_owner_closure.map(c=>c.entry),source:s.source.path,source_barriers:s.source_barriers})),evidence:{selections:base+'ranked-frontier.json',exclusions:base+'exclusions.json',history:base+'history-screen.json',dependencies:base+'exact-dependencies.json',admitted_identities:base+'admitted663.json',prior_failures:base+'prior-failure-evidence.json',deferred:base+'deferred-frontier.json',screening:base+'screened-candidates.json',commands:base+'commands.json',preservation:base+'input-preservation.json',finalization_recovery:base+'finalization-recovery.json'},shared_edits:false,no_network:true,no_nested_agents:true,qualifications:['New static dependency/selection evidence only; not recovered-source proof.','Ranks 2/3 retain inspected checked-exception source barriers.','Binary source-owner closure does not establish transitive dependency or runtime closure.','Freshness is bounded to the recorded history/peer screen.','Whole-client readiness remains UNKNOWN.'],next_action:selections[0].next_action};
output('result.json',result);

const report=[
 '# Task 41 — ranked dependency frontier',
 '',
 'Status: **STATIC_FRONTIER_DERIVED_NO_NEW_RECOVERY_PROOF**. Three unadmitted one-class source-owner closures were selected. Each has **0 missing**, **0 ambiguous**, and **0 unadmitted original direct dependency identities** in the explicit original-JAR/JDK/Lombok input universe. No new recovery proof or admissions were obtained.',
 '',
 '## Ranked selection',
 '',
 'All owners have the prefix `com/moonsworth/lunar/client/util/`. Full identities, original/source hashes, member descriptors, dependency origins, and extracted reference sites are in `ranked-frontier.json`.',
 '',
 '| Rank | Exact owner suffix | Purpose | Classes | Missing | Unadmitted dependencies | Remaining work |',
 '|---|---|---|---:|---:|---:|---|',
 ...selections.map(s=>`| ${s.rank} | \`${s.owner.split('/').pop()}\` | ${s.label} | ${s.metrics.class_count} | 0 | 0 | ${s.source_barriers.length?'Resolve checked-exception source lowering.':'Compile and run unchanged strict comparison; not attempted here.'} |`),
 '',
 'The leading formatting helper references exactly one already-admitted original owner, `com/moonsworth/lunar/client/util/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC`, at `CCIICRHOIHHRCHOHCIIIOHCROCCOHC(Ljava/lang/String;)I@1:invokestatic:invoke:owner`. Admission evidence is attached to that dependency row. Other direct typed dependencies resolve to the platform or the genuine supplied `lombok/Generated` annotation. The two I/O helpers require only platform types plus that annotation.',
 '',
 'The I/O helpers have checked-I/O calls without checked-exception handling or throws clauses in their raw Java, while their original method Exceptions lists are empty. Simply adding `throws IOException` would alter structure. Exact method descriptors and dependency operand offsets are retained for a bytecode-guided source repair. Neither source has been compiled or changed.',
 '',
 '## Method and measurements',
 '',
 '- Reconstructed **331 ordinary + 332 adapted = 663** admitted identities through v10 admissions-016. `admitted663.json` records contribution-manifest provenance. No baseline or admissions ledger was changed.',
 `- Used the existing SHA-pinned complete BytecodeIndex: **17,432** base classes and **${discovery.source_owner_groups.toLocaleString('en-US')}** binary source-owner groups. The classes.csv hash agrees with its complete report for original JAR SHA \`${spec.original_jar_sha256}\`. No full-JAR regeneration or references-table scan was performed.`,
 `- Screened **${history.length}** candidate metadata files, **${compilerScopes.length}** indexed compiler scopes, old plain-ledger observations and bounded task01–15 peer snapshots. The selected three have no identity hits in this recorded historical screen and no observed topic/reservation overlap. Freshness is bounded to these inputs.`,
 `- Parsed exactly **${parsedClassfiles}** original classfiles for **${measurement.results.length}** small utility owners using unchanged \`RecoveryDependencyFrontier.Extractor\` and \`BytecodeIndex.Parser\` through the task-owned exact-entry adapter. Each measured class hash/size matches the existing index. Owner and nested-entry inventories came from that index; the adapter did not enumerate JAR entries.`,
 '- Compiled analysis tools only with JDK **21.0.11**, `-proc:none -g:none -encoding UTF-8`. The original JAR was a data input and was never on the analysis execution classpath. Exact commands, logs and exits are retained in `commands.json` and the Java command receipts. No target sources were compiled.',
 '- Resolved original names against the complete pinned index, platform names by exact JRT module paths, and supplied classes by exact entries in the existing Lombok 1.18.30 JAR. The original JAR, source, dependency JAR and platform image hashes were checked. This input universe is explicit; other local dependency JARs were not searched.',
 '',
 '## Exclusions, failures and deferred owners',
 '',
 'The final peer snapshot showed that Task02 already has two source attempts for arithmetic utility `com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR`. The first finalization stopped at its overlap assertion. That owner was removed, and the three remaining selections use the completed 39-class measurement. `finalization-recovery.json` retains the failure, partial snapshot and adjustment. The updated exclusions conservatively avoid both peer owners and observed peer metadata references.',
 '',
 '`exclusions.json` records task01–15 metadata/source-path observations, native topic owners, conservative topic/package rules and the read-only historical v11 reservation boundary. Selected owners are outside these exclusions. No reservation was made.',
 '',
 'Existing render-math failures remain failures: `com/moonsworth/lunar/client/util/IIHCHIIHCOIICRRCIOCOIRHHHHHRHR` is UNRESOLVED because of `RuntimeInvisibleTypeAnnotations`; `com/moonsworth/lunar/client/util/OCHHHHHRIHRHHOORORCIHOOOIOHIRC` is COMPILE_FAILED with nested/member resolution errors. Neither was selected or rerun. The corrected `prior-failure-evidence.json` supersedes the initial array-misinterpreting failure summary; the failed-native receipt index has 76 records.',
 '',
 'The queue owner `com/moonsworth/lunar/client/util/CCHCCRIHHCROOCROOIHHOOORCOOHIO` and its `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` inner class are deferred: no typed dependency bytes are missing in this input universe, but two original annotation dependencies are unadmitted and the original type-use annotations encounter the unchanged verifier boundary. Four measured record owners are also deferred because the existing strict policy refuses Record. `deferred-frontier.json` retains exact identities, costs and attribute sites. `screened-candidates.json` explains the disposition of all 35 measured owners.',
 '',
 '## Commands and deliverables',
 '',
 '`node decompiled/agent45-wave2/41-dependency-frontier/discover.cjs`',
 '',
 '`node decompiled/agent45-wave2/41-dependency-frontier/prepare-measurement.cjs`',
 '',
 '`node decompiled/agent45-wave2/41-dependency-frontier/run-measurement.cjs`',
 '',
 '`node decompiled/agent45-wave2/41-dependency-frontier/finalize.cjs` (first attempt rejected the peer overlap; second publishes the corrected frontier)',
 '',
 'The scripts create new artifact names and are not intended to be replayed in place. Additional orientation was read-only. One broad grep timed out and Python was unavailable; bounded exact/indexed reads and Node were used. These events supplied no recovery evidence.',
 '',
 'All writes stay under `decompiled/agent45-wave2/41-dependency-frontier/`. `inventory.json` lists output hashes, including analysis-tool classes, which are not target emissions. `input-preservation.json` compares immutable inputs with all their recorded earlier hashes and labels changing peer observations separately. `readback-checks.json` records serialized-output, closure, dependency and preservation checks. Shared tools, indexes, sources, ledgers and reservations were not modified. No network, nested agents, target/native/service execution, Gradle, Git mutation or dependency installation was used.',
 '',
 '## Limits and next action',
 '',
 'These are direct typed dependency frontiers of complete binary source-owner closures. Generic Signature, stack-map/debug types and unknown attributes remain outside extraction. Source imports supplement the evidence but do not prove complete compiler resolution. JDK 21 name resolution does not establish availability on every target JVM. Selection does not establish transitive closure, compiler success, strict parity, JVM verification, source-text identity, runtime activation or whole-client readiness. Whole-client readiness remains **UNKNOWN**.',
 '',
 'Next action: '+selections[0].next_action,
 ''
].join('\n');
outputs.set('REPORT.md',report);

// Validate every condition before publishing any of the new final output names.
for(const name of [...outputs.keys(),'readback-checks.json','inventory.json'])assert(!fs.existsSync(path.join(__dirname,name)),'existing output must be inspected before a rerun: '+name);
for(const [name,text]of outputs)fs.writeFileSync(path.join(__dirname,name),text,{flag:'wx'});
const saved=JSON.parse(fs.readFileSync(path.join(__dirname,'ranked-frontier.json'),'utf8')),savedResult=JSON.parse(fs.readFileSync(path.join(__dirname,'result.json'),'utf8'));
assert.equal(saved.selections.length,3);assert.equal(savedResult.measurements.ranked_unadmitted_identities,3);
assert.deepEqual(saved.selections.map(s=>s.owner),selections.map(s=>s.owner));
assert(saved.selections.every(s=>!topicOverlap(s.owner)&&!reservedOwners.has(s.owner)&&s.metrics.missing_typed_dependencies===0&&s.metrics.unadmitted_original_dependency_identities===0));
assert.equal(fs.readFileSync(path.join(__dirname,'REPORT.md'),'utf8'),report);
fs.writeFileSync(path.join(__dirname,'readback-checks.json'),JSON.stringify({status:'PASS',checks:{admitted663_reconstructed:true,index_hash_matches_complete_report:true,original_jar_pin_matches:true,all_39_measured_original_hashes_and_sizes_match_index:true,three_distinct_unadmitted_complete_source_owner_closures:true,selected_task01_15_and_reservation_overlap_zero:true,history_screen_hits_zero:true,selected_missing_and_ambiguous_typed_dependencies_zero:true,selected_unadmitted_original_dependencies_zero:true,primary_type_use_sites_zero:true,source_caveats_retained:true,all_recorded_immutable_input_hashes_preserved:true,serialized_selections_result_and_report_read_back:true,shared_edits:false,target_execution:false},measurements},null,2)+'\n',{flag:'wx'});
const files=[];
function walk(p){for(const e of fs.readdirSync(p,{withFileTypes:true})){const f=path.join(p,e.name);if(e.isDirectory())walk(f);else if(e.isFile()&&e.name!=='inventory.json'){const b=fs.readFileSync(f);files.push({path:relative(f),bytes:b.length,sha256:digest(b)});}}}
walk(__dirname);files.sort((a,b)=>a.path.localeCompare(b.path));
fs.writeFileSync(path.join(__dirname,'inventory.json'),JSON.stringify({schema:'task41-owned-output-inventory-v2',owned_path:base.replace(/\/$/,''),files,excludes:['inventory.json'],shared_edits:false},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({status:savedResult.status,ranked:selections.map(s=>({rank:s.rank,owner:s.owner,missing:s.metrics.missing_typed_dependencies,unadmitted_dependencies:s.metrics.unadmitted_original_dependency_identities})),classfiles_parsed:parsedClassfiles,immutable_inputs:preservation.filter(p=>p.classification==='immutable-input').length,deferred_owners:deferred.length,owned_files:files.length+1,inventory_sha256:digest(fs.readFileSync(path.join(__dirname,'inventory.json')))},null,2));
