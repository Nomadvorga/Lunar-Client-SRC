import fs from 'node:fs';
import path from 'node:path';
import {own,ev,jdk,hash,hashBytes,walk,write,json,pin,zipRead} from './io.mjs';
const doc='fabric-mod/docs/deobfuscation/roundtrip/client-values-v7.md';
if(fs.existsSync(own+'/RESULT.md')||fs.existsSync(doc))throw Error('No finalization replay or existing document overwrite');
const load=p=>JSON.parse(fs.readFileSync(p,'utf8'));
const selection=load(ev+'/selection.json'),links=load(ev+'/adaptations/stage-links.json'),prune=load(ev+'/adaptations/pruner-report.json'),rename=load(ev+'/adaptations/synthetic-name-audit.json');
const orig='lunar-original.jar',oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const expected=selection.sources.flatMap(s=>s.closure.map(c=>c.entry)).sort();
const reportPaths=[...[1,2,3].map(n=>ev+'/trials/trial0'+n+'/strict-raw.json'),ev+'/adaptations/strict-named.json',ev+'/adaptations/strict-pruned.json'];
const reportFacts=reportPaths.map(p=>{
 const r=load(p),inv=load(p.replace(/\.json$/,'.invocation.json'));
 if(r.selected!==14||r.original_missing!==0||r.unresolved!==0||r.errors.length||r.target_classes_loaded_or_executed!==false||r.original_jar_sha256!==hash(orig)||JSON.stringify(r.results.map(x=>x.entry).sort())!==JSON.stringify(expected))throw Error('Selected report scope/qualification drift '+p);
 return{path:p,sha256:hash(p),selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,originalMissing:r.original_missing,errors:r.errors,exit:inv.exit,results:r.results.map(x=>({entry:x.entry,status:x.status,differenceFacts:x.differences.map(d=>d.fact)})),qualification:'Supplemental projection only; full unmodified selected results, hashes, differences and original-only names remain in the linked strict report. The unchanged oracle bounds each class to its first 40 differing facts and truncates long fact display values by its existing policy.'};
});
const final=load(reportPaths.at(-1)),raw=load(reportPaths[2]);
if(final.matched!==14||final.mismatched||!final.selected_scope_matches||reportFacts.at(-1).exit!==0)throw Error('Final selected strict gate not passing');
const classes=expected.map(entry=>{
 const s=selection.sources.find(s=>s.closure.some(c=>c.entry===entry)),o=s.closure.find(c=>c.entry===entry),l=links.classes.find(c=>c.entry===entry),a=prune.classes.find(c=>c.entry===entry),n=rename.classes.find(c=>c.entry===entry);
 if(!l||!a||!n||a.input_sha256!==l.namedSha256||a.output_sha256!==l.prunedSha256||n.inputSha256!==l.rawSha256||n.outputSha256!==l.namedSha256||!a.idempotent||!a.only_stackmap_attribute_bytes_and_lengths_changed||!n.candidateInverseSerializationEqual)throw Error('Stage guard drift '+entry);
 const ordinary=raw.results.find(c=>c.entry===entry).status==='MATCH';
 if(ordinary&&(!l.renameByteIdentical||!l.pruneByteIdentical))throw Error('Ordinary stage changed '+entry);
 if(!ordinary&&l.rawSha256===l.prunedSha256)throw Error('Adapted stage not changed '+entry);
 return{entry,sourceUnit:s.source,sourcePath:own+'/src/'+s.entry.replace(/\.class$/,'.java'),originalSha256:o.sha256,originalBytes:o.bytes,major:o.major,classification:ordinary?'ordinary-manual':'adapted-excluding-ordinary',rawSha256:l.rawSha256,namedSha256:l.namedSha256,finalSha256:l.prunedSha256,nameStageByteIdentical:l.renameByteIdentical,frameStageByteIdentical:l.pruneByteIdentical,changedFrames:a.changed_frames,prunedSlots:a.pruned_slots,finalStatus:'MATCH',ordinaryProof:ordinary?{report:reportPaths[2],sha256:hash(reportPaths[2]),compilerExit:0}:null,finalProof:{report:reportPaths.at(-1),sha256:hash(reportPaths.at(-1)),exit:0}};
});
const descriptions={
 COCIOCRRHIIRIROIHICIROOIIHCHIR:'Character acceptance and string filtering',
 CORCRIRHROCICICHRHCIRCIHRHCIIO:'Formatting-code removal',
 HRCICCIHHCRCROOIHHCIIHRHOIHOOI:'Generic empty iterator',
 OIICCOCCCHHRCRHHHOHIRROICCOHCH:'Runnable/Supplier/Consumer/Function exception wrappers and four nested interfaces',
 OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:'Reflective array comparison and stringification',
 RIHCHRHCOIHIIOIRIHOROCOCCCROHH:'Map-entry removal by positive/negative key/value predicates',
 IIOCHICCOCIOOHOOIRIROHRHHIOIHH:'General lazy Supplier value container with two nested implementations',
 RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI:'Generic builder contract'
};
const units=selection.sources.map(s=>{
 const members=classes.filter(c=>c.sourceUnit===s.source),ordinary=members.filter(c=>c.classification==='ordinary-manual').length,adapted=members.length-ordinary,source=own+'/src/'+s.entry.replace(/\.class$/,'.java'),stem=path.basename(source,'.java');
 if(!members.length||members.length!==s.closure.length)throw Error('Incomplete source unit');
 return{source,originalRawSource:s.source,description:descriptions[stem],sourceSha256:hash(source),rawSourceSha256:s.sourceSha256,sourceTextUnchanged:hash(source)===s.sourceSha256,expectedClassCount:members.length,emittedClassCount:members.length,ordinaryClassCount:ordinary,adaptedClassCount:adapted,qualification:adapted===0?'complete-ordinary':ordinary===0?'complete-adapted':'complete-mixed',complete:true,entries:members.map(c=>({entry:c.entry,classification:c.classification,finalStatus:c.finalStatus})),finalCompilerInvocation:ev+'/trials/trial03/compile.invocation.json',compilerExit:0};
});
const counts={newOrdinary:classes.filter(c=>c.classification==='ordinary-manual').length,newAdaptedExcludingOrdinary:classes.filter(c=>c.classification==='adapted-excluding-ordinary').length,totalNewIdentities:classes.length,completeSourceUnits:units.length,completeOrdinarySourceUnits:units.filter(u=>u.qualification==='complete-ordinary').length,completeMixedSourceUnits:units.filter(u=>u.qualification==='complete-mixed').length,completeFullyAdaptedSourceUnits:units.filter(u=>u.qualification==='complete-adapted').length,targetCompilerHypothesesUsed:3,optionalFinalSubsetUsed:0};
if(JSON.stringify([counts.newOrdinary,counts.newAdaptedExcludingOrdinary,counts.completeSourceUnits,counts.completeOrdinarySourceUnits])!==JSON.stringify([7,7,8,2]))throw Error('Count drift');
const baseline=load('decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'),prior=load(ev+'/prior-dispositions.json');
const forbidden=new Set([...baseline.classes.map(c=>c.entry),...prior.historical92,...prior.excludedClientValuesV6.flatMap(s=>s.entries)]);
if(expected.some(e=>forbidden.has(e)))throw Error('Frozen overlap');
const archive=zipRead(orig),closureChecks=selection.sources.map(s=>{const stem=s.entry.slice(0,-6),found=[...archive.keys()].filter(n=>n===s.entry||n.startsWith(stem+'$')&&n.endsWith('.class')).sort();if(JSON.stringify(found)!==JSON.stringify(s.closure.map(c=>c.entry).sort()))throw Error('Original closure drift');for(const c of s.closure)if(hashBytes(archive.get(c.entry).bytes())!==c.sha256)throw Error('Original class hash drift');return{source:s.source,entries:found,originalClosureRechecked:true};});
write(own+'/selection.json',fs.readFileSync(ev+'/selection.json'));
json(ev+'/class-additions.json',{schema:'client-values-v7-class-additions-v1',measurement:'authentic manual commands, no coordinator records or registered manifest',counts,baselineExcluded:{ordinary:204,adapted:126,total:330,historical:92,clientValuesV6:12},overlap:[],classes});
json(ev+'/source-closures.json',{counts,units,originalClosureChecks:closureChecks,qualification:'An ordinary nested class does not establish an ordinary enclosing source unit. The ordinary lazy outer interface also does not establish a wholly ordinary unit when its nested implementations require adaptation.'});
json(ev+'/failure-scopes.json',{noFailedCompilerInvocation:true,allThreeCompilerExits:0,fullSelectedReports:reportFacts,omittedHistoricalMeasurements:'None replayed. Initial raw and named failures remain in complete reports and all emitted classes are retained.'});
const repairs=units.map(u=>({source:u.source,rawSource:u.originalRawSource,rawSha256:u.rawSourceSha256,finalSha256:u.sourceSha256,changed:!u.sourceTextUnchanged,rawText:fs.readFileSync(u.originalRawSource,'utf8'),finalText:fs.readFileSync(u.source,'utf8'),trialSnapshots:[1,2,3].map(n=>{const p=ev+'/trials/trial0'+n+'/sources/'+u.source.slice((own+'/src/').length);return{path:p,sha256:hash(p)};})}));
json(ev+'/source-repairs.json',{format:'Complete before/after source texts with SHA pins and all exact trial snapshots, not a synthetic Git patch',repairs});
const invocations=walk(ev).filter(p=>p.endsWith('.invocation.json')).sort().map(p=>{const r=load(p);return{path:p,sha256:hash(p),...r};});
if(invocations.some(x=>x.error||x.signal||![0,1].includes(x.exit)))throw Error('Unexpected process failure needs review');
const targetCompiles=invocations.filter(x=>/\/trials\/trial0[123]\/compile.invocation.json$/.test(x.path));
if(targetCompiles.length!==3||targetCompiles.some(x=>x.exit!==0)||invocations.length!==70)throw Error('Invocation accounting drift');
json(ev+'/invocation-inventory.json',{totalJavaProcesses:invocations.length,targetCompilerProcesses:3,helperOnlyCompilerProcesses:1,strictComparisons:5,originalJavap:14,candidateJavap:42,versionQueries:2,syntheticNameTransformations:1,frameSnapshotInvocations:1,frameTransformations:1,fixtureRuns:0,targetClassExecutions:0,invocations});
json(ev+'/carry-no-replay.json',{baseline:prior.frozenBaseline,excludedHistorical92:prior.historical92.length,excludedClientValuesV6:prior.excludedClientValuesV6,priorDiscoveryReadOnly:prior.selectedPriorDiscovery,priorExactUtilitySourceCopies:prior.priorExactUtilitySourceCopies,selectedExactOwnersPreviouslyUnmeasured:true,oldCompilerTransformOracleFixtureMeasurementsReplayed:false,gitCommands:0,delegations:0,downloads:0,sharedEdits:0,registeredManifest:null,coordinatorRecordsFabricated:false,unavailableHistoricalConfigurationJsonl:'Remains unavailable; not reconstructed, consumed as current proof, or relabeled verified.'});
const zipAudits=[];
for(const p of walk(ev).filter(p=>p.endsWith('.zip')).sort()){
 const metaPath=p.replace(/\.zip$/,'-zip.json'),meta=load(metaPath),z=zipRead(p,false);
 if(meta.sha256!==hash(p)||z.size!==meta.entries.length)throw Error('ZIP archive drift '+p);
 for(const e of meta.entries){const b=z.get(e.entry)?.bytes();if(!b||hashBytes(b)!==e.sha256||b.length!==e.bytes)throw Error('ZIP complete readback '+p+' '+e.entry);}
 zipAudits.push({path:p,sha256:hash(p),entries:z.size,allEntryCrcLengthsAndSha256Checked:true,manifest:metaPath,manifestSha256:hash(metaPath)});
}
if(zipAudits.length!==6)throw Error('Missing durable ZIP');
const buildRoots=['trial01','trial02','trial03','adaptations'].map(x=>'fabric-mod/build/client-values-v7-'+x);
const buildFiles=buildRoots.flatMap(walk).sort().map(p=>({path:p,sha256:hash(p),bytes:fs.statSync(p).size}));
for(const b of buildFiles){
 const match=zipAudits.some(z=>load(z.manifest).entries.some(e=>e.sha256===b.sha256));
 if(b.path.endsWith('.class')&&!match)throw Error('Build class absent from durable ZIP '+b.path);
 if(!b.path.endsWith('.class')&&!walk(ev).some(p=>fs.statSync(p).size===b.bytes&&hash(p)===b.sha256))throw Error('Build non-class receipt absent from durable evidence '+b.path);
}
json(ev+'/disposable-build-inventory.json',{roots:buildRoots,qualification:'Disposable ignored working copies; every class is also preserved in a durable checked ZIP, and every non-class helper receipt has an identical durable evidence copy. These working paths are not terminal durable artifacts.',files:buildFiles});
// This catalog was queried before preparation. Its present pin is explicitly late.
pin('decompiled/roundtrip-candidates/dependency-inputs-v5/supplier-catalog.json','late inspection pin after read-only catalog query; not before-first-read or before target-compilation proof');
const before=load(ev+'/protected-before.json');
const protectedPairs=Object.entries(before).map(([p,v])=>{const h=hash(p);if(h!==v.sha256)throw Error('Protected input changed '+p);let qualification=v.timing;if(v.timing==='before substantive work')qualification='Before target compilation and transformation, after initial read-only discovery. Helper files had already been created inside the new owned subtree.';if(p.endsWith('/RestoreSyntheticMethodNames.java'))qualification='Captured after first read-only source inspection, before its compilation/execution; original timing text in capture ledger must not be read as before-first-inspection.';if(p.endsWith('/PruneDeadFrameLocals.java'))qualification='Captured before this tool source inspection and before its compilation/execution; introduced after target compiler trial01.';return{path:p,beforeSha256:v.sha256,afterSha256:h,bytes:v.bytes,beforeAt:v.at,afterAt:new Date().toISOString(),recordedTiming:v.timing,timingQualification:qualification,unchanged:true};});
const environmentPaths=['lib/ct.sym','bin/java.dll','bin/jimage.dll','bin/zip.dll','conf/security/java.security'].map(p=>jdk+'/'+p).filter(fs.existsSync);
const afterOnly=environmentPaths.map(p=>({path:p,beforeSha256:null,afterSha256:hash(p),bytes:fs.statSync(p).size,timing:'Current after-only environment pin; no retrospective before guarantee',unchanged:null}));
json(own+'/protected-hashes.json',{schema:'protected-input-sha256-pairs-v1',originalExpectedSha256:hash(orig),oracleExpectedSha256:hash(oracle),allCapturedPairsUnchanged:true,discoveryTiming:'Read-only discovery preceded capture. Primary raw/archive/oracle/index/JDK inputs were captured before the first target compile. Standalone dependencies were captured before use. Additional ASM tools/dependencies were captured before helper compilation/execution. The catalog pin and supplemental environment pins have the explicit late/after-only limitations below.',pairs:protectedPairs,afterOnlyEnvironment:afterOnly,currentJavaEnvironmentObservation:{timing:'After-only, not a claim about earlier process environment',JAVA_HOME:process.env.JAVA_HOME??null,JAVA_TOOL_OPTIONS:process.env.JAVA_TOOL_OPTIONS??null,JDK_JAVA_OPTIONS:process.env.JDK_JAVA_OPTIONS??null,_JAVA_OPTIONS:process.env._JAVA_OPTIONS??null,CLASSPATH:process.env.CLASSPATH??null}});
const ordinary=classes.filter(c=>c.classification==='ordinary-manual').map(c=>c.entry),adapted=classes.filter(c=>c.classification==='adapted-excluding-ordinary').map(c=>c.entry);
const table=units.map(u=>'| `'+path.basename(u.source,'.java')+'` | '+u.description+' | '+u.expectedClassCount+' | '+u.ordinaryClassCount+' | '+u.adaptedClassCount+' | '+u.qualification.replaceAll('-',' ')+' |').join('\n');
const body=`# Client values v7 result

**Fourteen genuinely new client class identities: seven ordinary manual matches and seven additional adapted matches, covering eight complete source units.** The final unchanged strict oracle reports **14 MATCH / 0 MISMATCH / 0 UNRESOLVED**, no errors or missing originals, exit 0.

Two source units are wholly ordinary, two are mixed, and four are wholly adapted. The four ordinary nested functional interfaces have an adapted outer; the ordinary lazy Supplier outer has two adapted nested implementations. Neither is counted as a wholly ordinary source unit.

## Exact accepted identities

Ordinary manual matches (direct successful compiler output, also byte-identical through both later stages):

\`\`\`text
${ordinary.join('\n')}
\`\`\`

Adapted, excluding ordinary:

\`\`\`text
${adapted.join('\n')}
\`\`\`

All selected owners are exact members of \`com/moonsworth/lunar/client/util/\`. They are disjoint from the frozen 204 ordinary / 126 adapted main-JAR identities, the separate historical 92 holders, and every client-values-v6 identity and source unit. The original utility inventory and prior dispositions were read before selection. General character/string/iterator/array/map/Supplier/builder code is distinct from Apollo, HUD, event/lifecycle, input, rendering/resource/math, networking, authentication/session and configuration assignments. No math interpreter or runtime target was used.

## Complete source closures

| Source stem | Role | Classes | Ordinary | Adapted | Qualification |
| --- | --- | ---: | ---: | ---: | --- |
${table}

There are no missing or extra emitted classes in any target compilation. The final source tree contains eight units, four changed from raw and four retained byte-for-byte. Exact raw/final texts and all three source snapshots are retained in \`evidence/source-repairs.json\` and \`evidence/trials/\`.

## Compiler budget and failures

| Scope | Sources | Emitted | Compiler exit | Strict exit | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 01 new raw source scope | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 02 bytecode-backed source repair | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 03 array pattern scope recovery | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 03 existing synthetic-name stage | 8 | 14 | — | 1 | 7 | 7 | 0 |
| 03 existing uniform frame-local stage | 8 | 14 | — | 0 | 14 | 0 | 0 |

Budget used: exactly **three materially new target compiler hypotheses**; the optional fourth complete passing subset is unused. Every compiler exited 0. Every failed strict scope is retained in full, including selected hashes/differences/errors and original-only lists; no passing subset discards failed enclosing owners. The unchanged oracle itself limits each class to its first 40 differing facts and bounds long display values. No old compiler, transformation, oracle or fixture measurement was replayed.

The first source repairs recover positive-if fallthrough, formatter local lifetimes and nested branches, Java17 array pattern bindings, and javac's synchronized monitor temporary. Trial02 leaves the array alternatives' local allocation wrong; trial03 recovers a single if/else-if pattern statement. Its remaining non-name differences are StackMapTable facts. Full bytecode reasoning appears in \`source-justification.md\` and the hypothesis files.

The read-only existing \`RestoreSyntheticMethodNames.java\` restores eight explicitly pinned synthetic method names across two classes, retaining every output and performing inverse candidate serialization checks. Its intermediate strict gate still has seven mismatches. The read-only existing \`PruneDeadFrameLocals.java\` then applies its single uniform compact candidate-only liveness policy to all fourteen classes. It changes seven classes and leaves seven byte-identical. Its proof constrains changes to StackMapTable bytes and enclosing lengths, checks idempotence and protected inputs, and consults no original code or frames. No arbitrary metadata stripping, constant-pool bypass, source-code/frame graft, COMPUTE_* or new transformation implementation was used. Both no-op and changed stage SHA links are in \`evidence/adaptations/stage-links.json\`.

## Inputs and actual invocations

Actual installed JDK: \`${jdk}\`, Java 17.0.19, original/candidate major 61. The explicit compiler arguments are \`--release 17 -proc:none -implicit:none -encoding UTF-8\`, an empty explicit sourcepath and genuine already local standalone Lombok 1.18.30 plus JSR305 3.0.2 jars. Annotation processing and implicit source loading are disabled; selected client classes are absent from the classpath. All dependency bytes are genuine existing local artifacts; no all-in-one donor archive is appended. Real dependency owner/archive/class hashes and duplicate/multi-release checks are in \`evidence/dependencies.json\`. Existing genuine ASM 9.8 jars are used only for unchanged helpers and pinned separately.

There are **70 authentic Java process receipts**: three target compiles, one helper-only compile, five strict comparisons, fourteen original and forty-two candidate javap inspections, two version queries, one synthetic-name transformation, one frame-input snapshot and one frame transformation. No fixture or client execution occurred. Every process has its exact executable/arguments, cwd, exit, stdout/stderr, executable and driver hashes, and start/end times in the owned evidence tree. \`evidence/invocation-inventory.json\` indexes them. Driver snapshots preserve the actual helper versions used at each invocation.

The actual top-level commands were:

\`\`\`text
node ${own}/run.mjs prepare-01 ${own}/workflow.mjs prepare
node ${own}/run.mjs dependencies-01 ${own}/workflow.mjs dependencies
node ${own}/run.mjs trial01-01 ${own}/workflow.mjs trial01
node ${own}/run.mjs trial02-01 ${own}/workflow.mjs trial02
node ${own}/run.mjs trial03-01 ${own}/workflow.mjs trial03
node ${own}/run.mjs adapt-01 ${own}/workflow.mjs adapt
node ${own}/run.mjs finalize-01 ${own}/finalize.mjs
node ${own}/seal.mjs
\`\`\`

All target and adaptation measurements are new. Prior discovery-only shell probes found Python unavailable and rg absent; the bounded retrospective setup observations are not complete raw command receipts and are not compiler evidence. Node was used for owned orchestration. There was no failed target compiler/helper-development invocation in this block.

## Durable handoff and limits

\`selection.json\`, \`evidence/class-additions.json\` and \`evidence/source-closures.json\` identify every accepted original, source, raw/named/final hash and mixed-unit qualification. Full disassemblies and reports remain under \`evidence/\`. Six checked ZIPs preserve all three complete raw output sets, both transformed sets and compiled unchanged helpers. Every disposable class has a byte-identical durable ZIP entry; helper-only build receipts have identical durable copies. Disposable directories are exclusively \`fabric-mod/build/client-values-v7-{trial01,trial02,trial03,adaptations}\` and are explicitly inventoried separately.

\`protected-hashes.json\` records exact before/after pairs for captured originals, oracle, consumed sealed indexes/docs/raw sources, local dependencies, tools and JDK inputs. All captured pairs are unchanged. Initial read-only discovery preceded primary capture; primary pins precede the first target compilation. The name-tool pin follows its first read-only inspection but precedes compilation/execution. The catalog pin is late, and supplemental JDK files are after-only; no retrospective guarantee is claimed. \`evidence/carry-no-replay.json\` preserves historical boundaries, including unavailable configuration JSONL streams remaining unavailable.

\`inventory.json\` is the terminal repository-relative SHA-256/length inventory of every durable artifact in the owned subtree plus the matching new Fabric document, excluding only itself. It includes all ignored evidence logs and failed strict scopes. Its terminal SHA is reported in the completed handoff, avoiding a self-referential hash. No registered manifest or coordinator result was created: these ordinary results are authentic manual commands. The coordinator alone handles repository retention rules, aggregate cycle counts and Git.

Original archive SHA-256: \`${hash(orig)}\`.

Unchanged strict oracle SHA-256: \`${hash(oracle)}\`.

These gains prove selected structural equality and complete source closure under the oracle's existing policy. They do not prove original source-text identity, JVM verification, runtime behavior, whole-client linking/integration or readiness percentage. Unsupported Record/type-annotation owners were screened out without a compiler retry. CFR warning comments remain raw-source provenance, not evidence of an unresolved dependency in these successful compilations.

No Git command, delegation, download, protected/shared edit or target loading/execution occurred. All commands are synchronous and complete; no agent-owned background process, pending mutation or post-seal write remains.
`;
write(own+'/RESULT.md',body);
write(doc,body.replace('# Client values v7 result','# Client values v7 — seventh-cycle general utility recovery')+'\nCandidate/evidence root: `'+own+'`.\n');
const reasons=`# Source recovery justification

Eight exact general client util owners, fourteen complete original class identities. The full original utility inventory, frozen 330 identities, historical 92 list, all twelve v6 identities and ten v6 source units, and prior source-copy/discovery dispositions are pinned. None of the selected complete closures overlaps them. Original exact nested-entry sets are rechecked in evidence/source-closures.json; no anonymous or synthetic output is silently dropped.

## Source-level changes, independently backed by original disassembly

1. COCIOCRRHIIRIROIHICIROOIIHCHIR: raw negative-if continue adds an extra goto in the filter loop. The original positive branch skips the append directly. A positive if body recovers the instruction graph; only original/candidate frame-local differences remain. Constructor, character predicate, static char array and empty static block stay intact.
2. CORCRIRHROCICICHRHCIRCIHRHCIIO: the original count is local1; first loop index/end use locals2/3 and point/format locals4/5. The output array then reuses local2; second loop index/end/output use locals3/4/5, and point/format locals6/7. Raw CFR hoists and assigns temporaries, introducing dup and slot/branch changes. Nested point/format conditions and for-initializer lifetime scopes recover all original instructions and limits. Exact code-point operations and formatting ranges are retained, including edge behavior; this is recovery, not a semantic cleanup.
3. IIOCHICCOCIOOHOOIRIROHRHHIOIHH synchronized nested get: original source lock is local1, javac's monitor temporary local2, catch throwable local3. CFR's extra explicit object2 adds a source local and instructions. Synchronizing directly on object recovers the original limits, monitor instructions and exception regions. Volatile fields, double check, clearing supplier/lock, annotations, both nested constructors and complete nest metadata remain. Original ordinary outer plus two adapted nested implementations is a mixed unit.
4. OOCOIOIHCHOOHHROIHHRIRHIOCCOHO: original boolean and char pattern bindings retain first-operand locals3/4 and second-operand local5. Trial02 with two separate if statements incorrectly recycles the locals. Trial03's single if/else-if Java17 pattern-binding statement recovers those slots and original code. Direct mismatch false return and positive delimiter condition remove CFR continue gotos. Reflective Array operations, boolean/char special cases, empty-array identity behavior and null/error behavior are retained. Only frame facts remain after trial03.

The generic iterator, functional-wrapper source with all four interfaces, map predicates and builder contract remain byte-for-byte raw. The wrapper interfaces have no Exceptions attribute; no speculative throws declarations were added. Raw-source warning comments remain provenance. No third-party source, unsupported type annotation or Record retry was selected.

## Candidate-only adapted stages

The existing synthetic-name tool is not modified. The explicit eight-rule TSV pins all fourteen input hashes and exact owner/name/descriptor/access tuples; independent javap identity/access/operation/bootstrap justification is preserved in evidence/adaptations/synthetic-name-basis.json. Original names identify synthetic methods but no original code or frames enter the transformer. Candidate inverse serialization, collision guards and typed-reference mapping are the existing tool's controls. Twelve classes are byte-identical at this stage.

The existing dead-frame-local tool is not modified. It consumes named candidate classes, a complete input snapshot, its own source pin, and genuine ASM jars. The uniform compact policy prunes only candidate-derived dead frame locals, pins uninitialized tokens, includes protected-instruction exception edges, preserves non-StackMap bytes/length qualifications and checks idempotence. The report lists every changed frame/slot and every no-op class. Seven classes change; seven remain byte-identical and are individually ordinary. These are adaptations, not plain-javac claims.

All three successful target compilations preserve the full fourteen outputs and failed raw strict reports. The intermediate name stage's failed report remains. Final external strict pass is fourteen of fourteen, exit0, zero mismatches/unresolved/errors. No original/candidate target was loaded or run, no original instructions/frames/metadata were grafted, and no constant-pool insertion bypass was attempted. This supports selected structural equality only, not source identity or runtime equivalence.
`;
write(own+'/source-justification.md',reasons);
json(ev+'/evidence-readback.json',{status:'PASS',checkedAt:new Date().toISOString(),counts,fullSelectedReports:reportFacts.map(({results,...r})=>r),zipAudits,originalClosureChecks:closureChecks,protectedBeforeAfterPairs:protectedPairs.length,allCapturedPairsUnchanged:true,sourceSnapshotsChecked:24,sourceUnitCount:8,allStageLinksAndNoOpsChecked:true,allDisposableClassesAndReceiptsDurablyPreserved:true,javaInvocations:70,measurementReplay:false,targetExecution:false,backgroundMutations:false,readbackMethod:'New bounded metadata/hash/CRC reread only; no compiler, adaptation, oracle or fixture replay'});
console.log(JSON.stringify({status:'FINALIZATION_VERIFIED_PENDING_TERMINAL_INVENTORY',counts,fullReports:reportPaths.length,zipArchives:zipAudits.length,javaProcesses:invocations.length,protectedPairs:protectedPairs.length,matchingDocument:doc}));
