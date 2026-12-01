'use strict';
// Evidence-only finalization. Never compiles or executes the selected class.
const a=require('./audit.cjs');
const {fs,path,ROOT,OWN,BUILD,OWNER,ENTRY,J17,sha,abs,rel,own,assert,files,write,save,pins,pin,zip,classInfo}=a;
const read=p=>JSON.parse(fs.readFileSync(own(p),'utf8'));
const identity=p=>{const b=fs.readFileSync(p);return{path:rel(p),bytes:b.length,sha256:sha(b)};};
function task18(){
 const root='decompiled/agent45-wave2/18-cps-combo-flow',manifest=root+'/SHA256SUMS';
 const b=pin(manifest,'Read-only verification of prior Task18 seal');
 assert(sha(b)==='6af7b6ffac293e2649d036d69d4363687298468ab8b29d0112cdfec401c68af4','Task18 seal changed');
 const rows=b.toString('utf8').trim().split(/\r?\n/).map(l=>{const m=/^([0-9a-f]{64})  (.+)$/.exec(l);assert(m,'Task18 seal row');return{sha256:m[1],path:root+'/'+m[2]};});
 assert(rows.length===51,'Task18 seal count');
 for(const r of rows)assert(sha(fs.readFileSync(abs(r.path)))===r.sha256,'Task18 sealed hash '+r.path);
 const actual=files(abs(root)).map(rel).sort(),expected=rows.map(r=>r.path).concat(manifest).sort();
 assert(JSON.stringify(actual)===JSON.stringify(expected),'Task18 sealed membership');
 return{status:'EXISTING_SEAL_VERIFIED',inventory:manifest,inventorySha256:sha(b),artifacts:actual.length,sealedHashes:rows.length,qualification:'Read-only comparison with the existing seal at finalization; no Task51-start full-tree snapshot was taken.'};
}
function receipts(){
 const names=fs.readdirSync(own('commands')).sort();
 assert(names.length===5,'Unexpected native command count');
 const commands=names.map(n=>{
  const base='commands/'+n+'/',r=read(base+'receipt.json');
  assert(r.exit===(n==='raw-jdk17-compiler'?1:0),'Recorded child exit '+n);
  for(const stream of ['stdout','stderr'])assert(sha(fs.readFileSync(own(base+stream+'.log')))===r[stream+'Sha256'],'Native stream hash '+n);
  if(r.controllerSnapshot)assert(sha(fs.readFileSync(own(r.controllerSnapshot)))===r.controllerSha256,'Historical controller snapshot '+n);
  for(const i of r.inputsBefore||[])assert(JSON.stringify(identity(abs(i.path)))===JSON.stringify(i),'Recorded command input changed '+i.path);
  return{label:n,receipt:base+'receipt.json',executable:r.executable,argv:r.argv,cwd:r.cwd,exit:r.exit,stdout:base+'stdout.log',stderr:base+'stderr.log',stdoutSha256:r.stdoutSha256,stderrSha256:r.stderrSha256,controllerSnapshot:r.controllerSnapshot||null,firstReceiptLimitations:n==='javap-original'?['No start/end timestamps or controller snapshot were recorded for this initial child. The stored argv, exit and streams are retained.']:[]};
 });
 save('commands-index.json',{schema:'task51-actual-native-command-index-v1',commands,targetCompilerTrials:1,strictVerifierCompilations:0,strictVerifierRuns:0,selectedTargetExecutions:0,priorCompletedCommandsReplayed:false,orchestration:{controller:'audit.cjs',preparation:{argv:[process.execPath,rel(own('audit.cjs')),'prepare'],reportedExit:0,source:'Tool history; not a retrospectively fabricated native receipt.'},trial:{argv:[process.execPath,rel(own('audit.cjs')),'trial'],reportedExit:0,source:'Tool history; child compiler exit 1 is retained independently.'}},historicalWrapperFailure:{child:'javap-original',childExit:0,outerWrapperExit:1,cause:'ENOENT while copying completed javap stdout to the not-yet-created evidence directory.',recovery:'Created the Task51 evidence directory and copied the already retained stdout; did not rerun javap.',evidenceCopy:'evidence/original-javap.txt'},otherInspectionLimitations:['An orientation content search timed out; no target compiler was invoked by that search.','A read-only finalization inspection initially looked for Task18 inventory.json; Task18 actually uses SHA256SUMS. The failed read made no changes.']});
 assert(sha(fs.readFileSync(own('evidence/original-javap.txt')))===commands.find(r=>r.label==='javap-original').stdoutSha256,'Javap stdout materialization');
 return commands;
}
function lookup(){
 const config=read('evidence/compiler-inputs.json'),spec=read('evidence/raw-jdk17-compiler-spec.json'),log=fs.readFileSync(own('commands/raw-jdk17-compiler/stderr.log'),'utf8');
 const lines=log.split(/\r?\n/),loads=lines.filter(l=>l.startsWith('[loading ')),sourcepath=lines.find(l=>l.startsWith('[search path for source files:')),classpath=lines.find(l=>l.startsWith('[search path for class files:'));
 assert(sourcepath&&classpath,'Verbose compiler search-path witnesses missing');
 assert(sourcepath.includes(own('empty-sourcepath')),'Compiler sourcepath changed');
 assert(classpath.includes(J17.replaceAll('/','\\')+'\\lib\\modules')&&classpath.includes(abs(config.classpath[0].path)),'Compiler classpath witness mismatch');
 assert(!classpath.includes('lunar-original.jar')&&!classpath.includes('evidence\\original')&&!classpath.includes('render-complete'),'Original implementation available on declared lookup path');
 assert(spec.argv[spec.argv.indexOf('-classpath')+1]===abs(config.classpath[0].path),'Compiler supplier set changed');
 assert(spec.argv.includes('-proc:none')&&spec.argv.includes('-implicit:none'),'Implicit compilation/processing barrier');
 const supplied=zip(fs.readFileSync(abs(config.classpath[0].path))),selectedSupplied=supplied.names.filter(n=>n===ENTRY||n.startsWith(OWNER+'$'));
 assert(selectedSupplied.length===0,'Selected class in supplied archive');
 const perOwner=config.dependencies.map(d=>{const witness=d.origin==='PLATFORM'?'[loading modules/java.base/'+d.owner+'.class]':'[loading '+abs(config.classpath[0].path)+'(/'+d.owner+'.class)]';assert(lines.includes(witness),'Dependency lookup not witnessed '+d.owner);return{owner:d.owner,origin:d.origin,witness,recoveryCredit:0};});
 const nonPlatformLoads=loads.filter(l=>!l.startsWith('[loading modules/'));
 assert(nonPlatformLoads.length===1&&nonPlatformLoads[0].includes('(/lombok/Generated.class)'),'Unexpected nonplatform compiler lookup');
 assert(!loads.some(l=>l.includes(OWNER)||l.includes(OWNER.replaceAll('/','.'))),'Selected original loaded by compiler');
 assert(files(own('empty-sourcepath')).length===0&&files(own('classes/raw-jdk17')).length===0,'Expected empty compiler source/output scope');
 save('evidence/actual-lookup-audit.json',{status:'PASS',sourcepath,classpath,verboseLoadRows:loads.length,nonPlatformLoads,selectedSuppliedClosure:selectedSupplied,selectedOriginalLoaded:false,selectedSourceOnly:config.source.path,originalJarOnCompilerClasspath:false,annotationProcessing:false,implicitCompilation:false,dependencies:perOwner,completeEmittedClassInventory:[],supplierRecoveryCredit:0,qualification:'Task41 dependency origins were independently compared to the actual JDK17 compiler verbose loads; the installed image and compiler inputs are hashed. Module-image internals were not reimplemented.'});
 return{status:'PASS',originalOwners:1,dependencies:perOwner.length,platform:perOwner.filter(r=>r.origin==='PLATFORM').length,supplied:nonPlatformLoads.length,emitted:0};
}
function sites(){
 const rawPath=own('sources/raw/'+OWNER+'.java'),raw=fs.readFileSync(rawPath),b=fs.readFileSync(own('evidence/original/'+ENTRY)),f=classInfo(b),decision=read('evidence/source-review-and-trial-decision.json'),blocker=read('evidence/checked-exception-blocker.json');
 assert(sha(raw)===blocker.rawSourceSha256||sha(raw)===read('evidence/trial-outcome.json').rawSourceSha256,'Raw source changed');
 const parsed=f.methods.map(m=>({name:m.name,descriptor:m.descriptor,exceptionsAttributePresent:m.attributes.some(a=>a.name==='Exceptions'),declaredExceptions:m.declaredExceptions,exceptionHandlers:m.code.handlers,codeLength:m.code.length}));
 assert(parsed.length===3&&parsed.every(m=>!m.exceptionsAttributePresent&&m.exceptionHandlers.length===0),'Original metadata blocker changed');
 const sourceLines=raw.toString('utf8').split(/\r?\n/),mapping=[23,24,25,31,34],rows=[];
 for(const method of decision.checkedExceptionSites){const m=f.methods.find(m=>m.name===method.method&&m.descriptor===method.descriptor);assert(m,'Witness method absent');for(const site of method.sites){assert(site.pc+3<=m.code.length,'Site out of bounds');const p=m.code.start+site.pc,opcode=b[p],idx=b.readUInt16BE(p+1),r=f.pool[idx];assert([0xb6,0xb7].includes(opcode)&&r.tag===10,'Invocation byte witness');const nt=f.pool[r.value[1]].value,owner=f.pool[f.pool[r.value[0]].value].value,name=f.pool[nt[0]].value,descriptor=f.pool[nt[1]].value;assert(owner===site.owner&&name===site.name&&descriptor===site.descriptor,'Exact original invocation differs');const sourceLine=mapping[rows.length];rows.push({method:m.name,descriptor:m.descriptor,pc:site.pc,opcode:'0x'+opcode.toString(16),constantPoolIndex:idx,calledOwner:owner,calledName:name,calledDescriptor:descriptor,rawSourceLine:sourceLine,rawSourceText:sourceLines[sourceLine-1],diagnostic:blocker.diagnostics[rows.length]});}}
 assert(rows.length===5,'Five independent original sites required');
 save('evidence/blocker-site-audit.json',{status:'PASS',original:identity(own('evidence/original/'+ENTRY)),source:identity(rawPath),methods:parsed,sites:rows,repairsApplied:[],rationale:'The source compiles only if checked exceptions are addressed. The witnessed original has neither declared exception metadata nor exception handlers. No source-only repair was established that preserves those facts and the three-method closure. Adding throws or a wrapper/handler was therefore not attempted.',bounds:'This establishes the pinned raw-source compiler blocker; it does not prove that every possible recovery strategy is impossible.'});
 return rows;
}
function finalize(){
 assert(!fs.existsSync(own('inventory.json'))&&!fs.existsSync(own('result.json')),'Task51 already sealed or partially finalized; inspect rather than overwrite');
 pin(__filename,'Exact finalization controller');
 const task18Status=task18(),task48Status=a.protect48(),commandRows=receipts(),lookupStatus=lookup(),siteRows=sites();
 const config=read('evidence/compiler-inputs.json'),trial=read('evidence/trial-outcome.json'),baseline=read('evidence/admissions020-disjointness.json');
 assert(trial.status==='PINNED_COMPILER_BLOCKER'&&trial.compilerExit===1&&trial.completeEmittedInventory.length===0,'Unexpected final outcome');
 assert(!fs.existsSync(BUILD),'Optional build root must remain unused');
 save('evidence/strict-gates.json',{status:'NOT_RUN_COMPILER_FAILED',requiredScope:[ENTRY],originalOnlyOutsideRequiredScope:17431,actualEligibleEmittedScope:[],gates:[{name:'current',source:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',sha256:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',compiled:false,run:false,exit:null,selected:null,matched:null,mismatched:null,unresolved:null},{name:'historical',source:'decompiled/roundtrip-candidates/lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java',sha256:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',compiled:false,run:false,exit:null,selected:null,matched:null,mismatched:null,unresolved:null}],reason:'The required singleton has no successfully compiled candidate. No empty-scope verifier run is represented as a pass.',adaptationClassification:'NONE_NO_CANDIDATE',candidateOnlyFramePruning:false,frameBytePreservationAudit:'NOT_APPLICABLE_NO_TRANSFORM',admissionWritten:false});
 save('evidence/protected-prior-trees.json',{status:'PASS',task18:task18Status,task48:task48Status,admissionsAndSharedInputs:'All recorded input hashes are rechecked in input-integrity-final.json.',workspaceBoundary:'The Task51 controller write helper permits only the Task51 root. The initial inline writers also named only this root. No workspace-wide before snapshot exists; protection claims are limited to the recorded inputs and verified seals.'});
 const inputRows=pins().inputs.map(r=>{const actual=identity(abs(r.path));assert(actual.bytes===r.bytes&&actual.sha256===r.sha256,'Final input drift '+r.path);return{...actual,unchanged:true};});
 save('evidence/input-integrity-final.json',{status:'PASS',recordedInputs:inputRows.length,unchangedInputs:inputRows.length,rows:inputRows,timingQualification:pins().timingQualification});
 save('evidence/output-census.json',{status:'PASS',originalOwnerClosure:[ENTRY],expectedSuccessfulEmittedOwnerClosure:[ENTRY],actualOutputDirectory:rel(own('classes/raw-jdk17')),allEmittedFiles:[],emittedClassCount:0,successfulClosureComplete:false,partialFailedOutputs:[],originalClassExtraction:'evidence/original/'+ENTRY,originalExtractionIsCandidate:false,sourceRepairs:[],adaptations:[],optionalBuildRootExists:false});
 const caveats=['The result is a compiler blocker with no recovered class or new equivalence proof.','Initial orientation reads preceded the first scripted pins and are disclosed in evidence-input-pins.json.','Task41 history is a bounded screen, not proof of no prior attempt anywhere.','The initial javap child succeeded but its outer wrapper failed while materializing a copy; the existing captured stdout was reused without replay.','The initial inline controller versions and initial javap timestamps were not fully retained; later child invocations retain exact controller snapshots.','No workspace-wide pre/post baseline was recorded. External integrity claims cover recorded hashes and the existing Task18/Task48 seals.','No successful candidate exists; neither strict verifier was compiled or run. Runtime behavior, equivalence and whole-client readiness remain unproven.'];
 const result={schema:'task51-gzip-base64-recovery-result-v1',task:51,status:'PINNED_COMPILER_BLOCKER',sealed:true,owner:OWNER,originalClosure:[ENTRY],baseline:baseline.baseline,recommendation:0,ordinaryRecommended:0,adaptedRecommended:0,newAdmissions:0,dependencyRecoveryCredit:0,compiler:{executable:config.compiler,version:'javac 17.0.19',release:17,exit:1,trials:1,diagnostics:5,emittedClassCount:0,receipt:'commands/raw-jdk17-compiler/receipt.json'},identities:{originalClass:identity(own('evidence/original/'+ENTRY)),rawNavigationSource:{path:'decompiled/render-complete/raw/'+OWNER+'.java',bytes:1768,sha256:'4d7d27970f2e92f00b05bf6b7e2f84de249300ea779382acff5a34fa9bc098a9'},trialSource:identity(own('sources/raw/'+OWNER+'.java')),finalSource:null,rawCompiledClass:null,finalCandidateClass:null,reasonNoFinalHashes:'Compilation failed and no repairs or candidate adaptations were established.'},sourceRepairs:[],candidateAdaptations:[],blockerSites:siteRows.map(r=>({method:r.method,descriptor:r.descriptor,pc:r.pc,rawSourceLine:r.rawSourceLine})),lookup:lookupStatus,strictGates:{status:'NOT_RUN_COMPILER_FAILED',requiredScope:[ENTRY],actualEligibleScope:[],evidence:'evidence/strict-gates.json'},inputIntegrity:{status:'PASS',checked:inputRows.length,evidence:'evidence/input-integrity-final.json'},protectedPriorTrees:{task18:task18Status,task48:task48Status},evidence:['REPORT.md','commands-index.json','evidence/admissions020-disjointness.json','evidence/history-review.json','evidence/source-review-and-trial-decision.json','evidence/blocker-site-audit.json','evidence/actual-lookup-audit.json','evidence/checked-exception-blocker.json','evidence/output-census.json','evidence/strict-gates.json','evidence/input-integrity-final.json','evidence/protected-prior-trees.json'],caveats,nextAction:'Defer this singleton until a bytecode-grounded source/compiler approach can address checked exceptions while preserving the original member closure, Exceptions attributes and handler tables. Do not repeat this raw trial or invent throws metadata.',changedFiles:[],inventory:'inventory.json'};
 save('result.json',result);
 const report=[
 '# Task51 — GZIP/Base64 singleton recovery',
 '',
 '**Status: PINNED_COMPILER_BLOCKER. Recommendation: 0 (0 ordinary, 0 adapted, 0 admissions).**',
 '',
 'The one fresh, pinned raw-source trial failed with five checked IOException diagnostics and emitted no files. No recovery or equivalence proof was obtained. The target was not executed.',
 '',
 '## Scope and baseline',
 '',
 '`'+OWNER+'` is the entire selected owner-plus-$ closure: one original class, zero fields and three methods, major version 61. The complete original JAR directory was enumerated (17,432 class entries); the extracted original is evidence only and was excluded from compiler lookup.',
 '',
 'The independently reconstructed admissions-020 baseline is **336 ordinary + 346 adapted = 682 disjoint identities**. Reconstruction starts from the v8 identity index, incorporates all ten v9 checkpoint contributions, and follows all twenty v10 hash-linked predecessors and their exact accepted manifests. The singleton has zero admission or reservation overlap. No ledger or reservation was edited. See `evidence/admissions020-disjointness.json`.',
 '',
 '## Prior evidence and trial selection',
 '',
 'Task41 selection 2, its source review, bounded history screen and prior-failure evidence were inspected before selecting the trial. The recorded screen covers 110 candidate metadata files and 29 compiler scopes; the referenced failed-native index contains 76 rows. No selected-source compiler trial was found in this bounded evidence. This does not establish freshness across all archives. Task41 had already identified checked I/O without declarations.',
 '',
 'The actual new trial used javac 17.0.19 with --release 17, matching original major 61; -g:none, -proc:none and -implicit:none; an explicitly empty sourcepath; and only the genuine supplied Lombok 1.18.30 JAR on classpath. The source clone is byte-identical to the raw navigation source. No source repair, new throws declaration, helper, exception handler, dependency stub, compiler dependency view or class adaptation was applied. `commands-index.json` and `commands/raw-jdk17-compiler/receipt.json` retain actual argv, exit, stdout and stderr.',
 '',
 '## Compiler blocker tied to original bytecode',
 '',
 '| Method (both public static methods have descriptor `(Ljava/lang/String;)Ljava/lang/String;`) | Raw line | Original PC | Call |',
 '| --- | ---: | ---: | --- |',
 '| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 23 | 13 | `GZIPOutputStream.<init>(Ljava/io/OutputStream;)V` |',
 '| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 24 | 25 | `GZIPOutputStream.write([B)V` |',
 '| `RHHOHRCHRIOIHCHRICCRHRICIOHIIO` | 25 | 29 | `GZIPOutputStream.close()V` |',
 '| `IROICCIOOIIIRCIRICHOOOHCHCORIC` | 31 | 21 | `GZIPInputStream.<init>(Ljava/io/InputStream;)V` |',
 '| `IROICCIOOIIIRCIRICHOOOHCHCORIC` | 34 | 53 | `BufferedReader.readLine()Ljava/lang/String;` |',
 '',
 'All five diagnostics are “unreported exception IOException; must be caught or declared to be thrown.” The original class parser and full javap inspection cover all three methods, including the private `()V` constructor. Every method lacks an Exceptions attribute and has an empty exception-handler table. The final byte audit independently resolves each listed invoke operand against the original constant pool. Adding `throws IOException` would add unsupported metadata; adding a wrapper/handler or extra helper would require a separately justified recovery. No compliant repair was established in this task. This is a bounded compiler blocker, not a proof that every possible approach is impossible.',
 '',
 '## Dependency and strict-gate provenance',
 '',
 'The original has 19 external typed owners: 18 platform owners and the supplied `lombok/Generated`. The actual compiler verbose log witnesses every dependency from the pinned installed JDK17 image or genuine supplied JAR, with only one nonplatform load (the annotation). The original JAR and extracted target evidence are absent from the compiler classpath, and no selected original implementation was loaded. Dependencies earn zero recovery or admission credit. See `evidence/compiler-inputs.json` and `evidence/actual-lookup-audit.json`.',
 '',
 'Both required verifier sources retain their specified hashes. Neither was compiled or run because no successful candidate exists; required scope remains the complete singleton and actual eligible scope is empty. No selected/matched counts or verifier exits are fabricated. No adaptation or frame pruning occurred, so candidate CP/opcode/non-frame preservation auditing is inapplicable. Original bytecode was used only as static evidence. MATCH and admission are not claimed.',
 '',
 '## Identities',
 '',
 '| Input/output | Bytes | SHA-256 |',
 '| --- | ---: | --- |',
 '| Original selected class | 1,936 | `42bf871308d05483d353f8ecce8b62960bb2e0b65ee6c5ad7844000264494b7a` |',
 '| Raw navigation source and exact trial clone | 1,768 | `4d7d27970f2e92f00b05bf6b7e2f84de249300ea779382acff5a34fa9bc098a9` |',
 '| Final repaired source / raw class / final candidate | — | Absent: no repair and compiler emitted zero files |',
 '| Current unchanged verifier source | — | `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87` |',
 '| Historical unchanged verifier source | — | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |',
 '',
 '## Integrity, receipts and limitations',
 '',
 'Final recheck: **'+inputRows.length+' / '+inputRows.length+' recorded inputs unchanged**. Existing Task48 seal passes with 242 artifacts / 241 sealed hashes and inventory SHA-256 `a519d2de1a8d1734ca4ccf3fbe271bd7585c6a508db872bac065c5f3da79b807`. Existing Task18 seal passes with 52 artifacts / 51 sealed hashes. Their controllers were never invoked. All task writes are confined to this new Task51 root; the optional build root remains absent.',
 '',
 'Five actual native receipts are retained: original javap (0), JDK17 javac version (0), JDK21 java version (0), platform javap declarations (0), and the only selected-source compiler trial (1). The initial javap child completed successfully, but its inline wrapper failed while copying stdout to a not-yet-created evidence directory. The retained stdout was materialized after creating that directory; the child was not rerun. Later native invocations retain exact controller snapshots. Initial inline controller text and initial javap timestamps are not fully archived. A read-only finalization lookup initially requested Task18 inventory.json; its actual seal is SHA256SUMS. This did not modify prior work.',
 '',
 'Initial orientation reads precede the first scripted pins and are disclosed in `evidence-input-pins.json`; pre-read pinning is not claimed. There is no workspace-wide start/end snapshot: integrity claims are bounded to recorded inputs and existing seals. No network, installation, Git mutation, private-profile access, nested agents, target/client/native-library execution or service launch occurred. Runtime behavior, full JVM type-flow, equivalence and whole-client readiness remain unproven.',
 '',
 '`result.json` contains the exact changed-file set; `changed-files.txt` repeats it. `inventory.json` hashes every Task51 artifact except itself and records empty directories separately. The seal is verified by read-only `node .../verify-final.cjs`; no Task51 controller should be rerun to write after sealing.',
 '',
 '## Next action',
 '',
 result.nextAction,
 ''
 ].join('\n');
 write('REPORT.md',report);
 const changed=[...new Set(files(OWN).map(rel).concat([rel(own('changed-files.txt')),rel(own('inventory.json'))]))].sort();
 result.changedFiles=changed;save('result.json',result);write('changed-files.txt',changed.join('\n')+'\n');
 const inventoryPath=rel(own('inventory.json')),rows=files(OWN).map(identity).sort((x,y)=>x.path.localeCompare(y.path));
 assert(rows.length+1===changed.length,'Final file count before seal');
 function dirs(d){return fs.readdirSync(d,{withFileTypes:true}).filter(e=>e.isDirectory()).flatMap(e=>{const p=path.join(d,e.name);return[rel(p),...dirs(p)];});}
 const directories=dirs(OWN).sort();
 save('inventory.json',{schema:'task51-complete-artifact-inventory-v1',status:'SEALED',roots:[rel(OWN)],self:inventoryPath,excludedOnly:[inventoryPath],artifactCountIncludingInventory:rows.length+1,sealedHashes:rows.length,files:rows,directories,emptyDirectories:directories.filter(p=>fs.readdirSync(abs(p)).length===0),scope:'Every file created by Task51 under its sole used root, including failed compiler receipts and original static evidence; no optional build root was used.'});
 console.log(JSON.stringify({status:'SEALED',recommendation:0,compilerExit:1,diagnostics:5,emitted:0,artifacts:rows.length+1,sealedHashes:rows.length,recordedInputs:inputRows.length,task18:task18Status.status,task48:task48Status.status,inventorySha256:sha(fs.readFileSync(own('inventory.json')))}));
}
try{finalize();}catch(e){console.error(e.stack);process.exitCode=1;}
