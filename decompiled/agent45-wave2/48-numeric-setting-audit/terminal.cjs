'use strict';
const w=require('./workflow.cjs');
const {fs,path,ROOT,OWN,PRIOR,PRIOR_BUILD,OWNER,ENTRY,J17,J21,own,sha,abs,rel,assert,write,save,pin,json,files,zip,loadPins,classInfo}=w;
const BUILD='fabric-mod/build/agent45-wave2/48-numeric-setting-audit';
const current=()=>JSON.parse(fs.readFileSync(own('evidence/qualification.json'),'utf8'));
function canonical(x){if(Array.isArray(x))return x.map(canonical);if(x&&typeof x==='object')return Object.fromEntries(Object.keys(x).sort().map(k=>[k,canonical(x[k])]));return x;}
function observations(){
  const q=json(own('evidence/qualification.json'));
  const commandDirs=fs.readdirSync(own('commands')).sort();
  const commands=commandDirs.map(label=>{
    const receiptPath=own('commands/'+label+'/receipt.json'),r=json(receiptPath,'actual native command receipt');
    assert(Number.isInteger(r.exit),'Missing actual exit '+label);
    for(const stream of ['stdout','stderr'])assert(sha(pin(own('commands/'+label+'/'+stream+'.log'),'raw native outcome'))===r[stream+'Sha256'],'Raw log hash '+label+' '+stream);
    if(r.inputPinsBefore){assert(r.childInputsUnchanged===true,'Per-command input drift '+label);assert(JSON.stringify(r.inputPinsBefore)===JSON.stringify(r.inputPinsAfter),'Before/after child pin mismatch '+label);}
    return {label,receipt:rel(receiptPath),receiptSha256:sha(pin(receiptPath,'native receipt binding')),exit:r.exit,executable:r.executable,argv:r.argv,start:r.start,end:r.end,stdoutSha256:r.stdoutSha256,stderrSha256:r.stderrSha256,explicitPerCommandBeforeAfter:!!r.inputPinsBefore,controllerVersions:r.controllerVersions||[]};
  });
  save('commands-index.json',{schema:'numeric-independent-native-commands-v1',commands,total:commands.length,retainedCompilerFailures:commands.filter(x=>x.label.endsWith('-compile')&&x.exit===1).length,retainedStrictMismatches:commands.filter(x=>x.label.startsWith('strict-')&&x.exit===1).length,retainedPathRejections:commands.filter(x=>x.exit===2).map(x=>x.label),noCompletedNativeInvocationReplayed:true});
  const strict=[];
  for(const stage of ['repaired02-jdk21-raw','repaired03-jdk17-raw','repaired03-jdk17-identity','final']){
    const reports=['current','historical'].map(version=>({version,data:json(own('reports/'+stage+'-'+version+'.json'))}));
    const concise=reports.map(({version,data:d})=>({version,status:d.results[0].status,selected:d.selected,matched:d.matched,mismatched:d.mismatched,unresolved:d.unresolved,originalOnly:d.original_only_count,differences:d.results[0].differences.map(x=>x.fact)}));
    assert(JSON.stringify(canonical(reports[0].data.results))===JSON.stringify(canonical(reports[1].data.results)),'Verifier-version parsed result disagreement '+stage);
    if(stage==='repaired03-jdk17-identity')for(const r of concise)assert(r.differences.length===7&&r.differences.every(x=>x.endsWith('/Code/StackMapTable')),'Identity-restored differs outside seven frame facts');
    strict.push({stage,versionsAgree:true,reports:concise});
  }
  save('evidence/strict-version-consistency.json',{status:'PASS',strict});
  const lookup=[];
  for(const label of ['raw','namespace-only','repaired02-jdk21','repaired03-jdk17']){
    const spec=json(own('evidence/'+label+'-compiler-spec.json'));
    const cpMap=new Map(spec.classpath.map(x=>[path.resolve(abs(x.path)).toLowerCase(),zip(pin(x.path,'actual compiler classpath audit'))]));
    const log=pin(own('commands/'+label+'-compile/stderr.log'),'complete javac verbose declaration lookup evidence').toString('utf8'),loaded=[];
    for(const line of log.split(/\r?\n/)){
      const m=line.match(/^\[loading (.+?)\((\/?[^)]*\.class)\)\]$/);if(!m)continue;
      const archive=cpMap.get(path.resolve(m[1]).toLowerCase()),entry=m[2].replace(/^\//,'');assert(archive,'Unexpected nonplatform compiler lookup '+m[1]);assert(entry!==ENTRY&&entry!==w.EXCLUDED_BOOLEAN+'.class','Selected implementation supplied to compiler');
      loaded.push({archive:rel(m[1]),entry,sha256:sha(archive.read(entry)),recovered:false});
    }
    assert(loaded.length>0,'No actual lookup evidence parsed '+label);
    lookup.push({label,actualSourceCount:1,selectedImplementationLoadedFromClasspath:false,implicitSourceCompilation:false,sourcepathEmpty:true,annotationProcessing:false,compilerOnlyDeclarationReads:loaded});
  }
  save('evidence/actual-compiler-lookups.json',{status:'PASS',compilerDeclarationReadsAreNotTargetExecution:true,noSupplierCountsAsRecovery:true,probes:lookup});
  const old=pin('decompiled/roundtrip-candidates/lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java','unchanged historical oracle review').toString('utf8'),now=pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','unchanged current oracle review').toString('utf8');
  let start=0;while(start<old.length&&start<now.length&&old[start]===now[start])start++;
  let end=0;while(end<old.length-start&&end<now.length-start&&old[old.length-1-end]===now[now.length-1-end])end++;
  save('evidence/oracle-source-difference.json',{historicalSha256:sha(Buffer.from(old)),currentSha256:sha(Buffer.from(now)),firstDifferentCharacter:start,historicalFirstDifferentLine:old.slice(0,start).split('\n').length,historicalSpan:old.slice(start,old.length-end),currentSpan:now.slice(start,now.length-end),bothSourcesUsedWithoutChanges:true,noComparisonPolicyEdits:true});
  const finalRoot=abs(BUILD+'/final'),stages=[
    ['original',own('evidence/original')],['repaired02Jdk21Raw',own('build/targets/repaired02-jdk21')],['repaired03Jdk17Raw',own('build/targets/repaired03-jdk17')],['namespaceRestored',own('build/restored/repaired03-jdk17-namespace/classes')],['identityRestored',own('build/restored/repaired03-jdk17-identity')],['final',finalRoot]
  ].map(([stage,folder])=>{const entries=files(folder).map(p=>{const b=pin(p,'full original/output closure binding'),f=classInfo(b);return {entry:path.relative(folder,p).replaceAll('\\','/'),physicalOwner:f.owner,bytes:b.length,sha256:sha(b),path:rel(p)};});assert(entries.length===1&&entries[0].entry===ENTRY&&entries[0].physicalOwner===OWNER,'Full stage output closure '+stage);return {stage,folder:rel(folder),entries};});
  assert(stages.find(x=>x.stage==='final').entries[0].sha256===q.finalSha256,'Final ledger class hash');
  save('evidence/full-closure-stage-bindings.json',{status:'PASS',owner:OWNER,originalSourceUnitClosure:[ENTRY],stages,extraEmittedOrFilteredClasses:[],booleanIncluded:false,dependenciesIncludedAsRecovered:false});
  save('evidence/audit-runner-notes.json',{retainedAuditSetupFailures:[
    {evidence:'evidence/blocker-provenance.json',cause:'Initial auditor assertion applied the decompiled-only prior seal to both trees.',resolution:'Check the seal against its stated tree and the matching separate archived build against its own members.',supplierModified:false},
    {evidence:'commands/restore-namespace-repaired03-jdk17/receipt.json',cause:'Missing new output parent.',resolution:'Create the new audit parent; retry only the rejected, uncompleted operation.',supplierModified:false},
    {evidence:'commands/snapshot-candidate-frames/receipt.json',cause:'Existing tool requires new destinations under fabric-mod/build.',resolution:'Use the matching optional audit build root already authorized. Tool unchanged.',supplierModified:false}
  ],orientation:'Several initial evidence/guide reads preceded their first scripted pin. Those reads are not claimed to have pre-read pins.',controllerDevelopment:'Later native receipts retain exact controller byte versions and per-command input before/after pins. The first 14 native receipts retain exact argv, exits and streams; their external suppliers were pinned before use and are rechecked at terminal sealing, but earlier controller development versions were not all snapshotted.',retrospectiveClaimsAvoided:true,completedNativeCallsRepeated:0,substantiveBlocker:null});
  console.log(JSON.stringify({nativeCommands:commands.length,strictVersionsAgree:true,identityFrameFacts:7,exactStageClosures:stages.length,lookupAudit:'PASS',originalSha256:q.originalSha256,finalSha256:q.finalSha256}));
}
function seal(){
  assert(!fs.existsSync(own('inventory.json')),'Existing sealed audit; do not overwrite');
  const q=current(),baseline=JSON.parse(fs.readFileSync(own('evidence/admissions018-disjointness.json'),'utf8')),cmd=JSON.parse(fs.readFileSync(own('commands-index.json'),'utf8')),preservation=JSON.parse(fs.readFileSync(own('evidence/nonframe-byte-audit.json'),'utf8'));
  for(const p of ['audit.cjs','workflow.cjs','terminal.cjs'])pin(own(p),'final audit controller source version');
  const protectedTrees=JSON.parse(fs.readFileSync(own('evidence/protected-prior-trees.json'),'utf8'));
  for(const t of protectedTrees){const actual=files(abs(t.root)).map(rel).sort(),expected=t.files.map(x=>x.path).sort();assert(JSON.stringify(actual)===JSON.stringify(expected),'Protected prior tree membership changed '+t.root);}
  const pins=loadPins(),after=pins.inputs.map(r=>{const b=fs.readFileSync(abs(r.path));assert(b.length===r.bytes&&sha(b)===r.sha256,'Terminal input drift '+r.path);return {path:r.path,bytes:b.length,sha256:sha(b),matchesBefore:true};});
  save('evidence/input-pins-after.json',{status:'ALL_RECORDED_INPUTS_UNCHANGED',checked:after.length,beforeManifest:'evidence/input-pins.json',beforeManifestSha256:sha(fs.readFileSync(own('evidence/input-pins.json'))),inputs:after,priorProtectedTreesUnchanged:true,after:new Date().toISOString(),timing:'Terminal comparison to each actual first-scripted-read pin; initial orientation and controller-development limitations are separately disclosed.'});
  const roots=[rel(OWN),BUILD];
  const expectedNew=['REPORT.md','result.json','changed-files.txt','inventory.json','evidence/terminal-validation.json'].map(p=>rel(own(p)));
  const changed=[...new Set([...files(OWN).map(rel),...files(abs(BUILD)).map(rel),...expectedNew])].sort();
  write('changed-files.txt',changed.join('\n')+'\n');
  const result={
    schema:'independent-numeric-setting-audit-v1',task:'48-numeric-setting-audit',status:'INDEPENDENT_ADAPTED_STRUCTURAL_MATCH',newIndependentProofObtained:true,
    selection:{sourceProposal:PRIOR+'/result.json.numeric',owner:OWNER,originalClosure:[ENTRY],completeOriginalOwnerClosure:true,selectedIdentities:1,booleanExcluded:true,booleanAdmitted:false,coordinatorNumberFormatParseUtilityExcluded:true},
    baseline:{checkpoint:'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-018.json',ordinary:336,adapted:332,union:668,duplicates:[],numericOverlap:[],reservationOverlap:[],independentlyReconstructed:true},
    recommendation:{ordinary:0,adapted:1,admitted:0,scope:'Only the complete qualified numeric singleton',admissionLedgerWritten:false,qualifiedDependencyViews:true,candidateIdentityAdapter:true,candidateOnlyFrameAdapter:true},
    originalJarSha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
    hashes:{originalClass:q.originalSha256,finalSource:q.sourceSha256,rawCompiler:q.rawSha256,namespaceRestored:q.namespaceRestoredSha256,identityRestored:q.identityRestoredSha256,adaptedFinal:q.finalSha256},
    finalOutput:BUILD+'/final/'+ENTRY,
    verifiers:[{source:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',sha256:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',unchanged:true,exit:0,selected:1,matched:1,mismatched:0,unresolved:0,originalOnly:17431,report:'reports/final-current.json'},{source:'decompiled/roundtrip-candidates/lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java',sha256:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',unchanged:true,exit:0,selected:1,matched:1,mismatched:0,unresolved:0,originalOnly:17431,report:'reports/final-historical.json'}],
    compiler:{installed:'Eclipse Adoptium javac 17.0.19',release:17,explicitSourceCount:1,implicitCompilation:false,annotationProcessing:false,rawNumericBytesReproduced:true,compilerContext:'evidence/compiler-context.json',exactSpecs:'evidence/*-compiler-spec.json'},
    adaptations:{namespaceViewRebuilt:true,inheritedApiViewRebuilt:true,sourceRepairsIndependentlyReproduced:true,rawOrdinaryMatch:false,identityMappings:3,numericBridgeAccess:'1041 -> 1001',frameOnlyFactsBeforeAdapter:7,changedFrames:18,prunedSlots:30,candidateOnly:true,originalFramesOrBodiesTransferred:false,oracleWeakened:false,frameToolSourceChanged:false,constantPoolByteIdenticalDuringFramePass:true,allNonframeBytesPreserved:true,methodsWithOpcodeOperandByteEquality:preservation.methods.length,unchangedMethodBytes:preservation.unchanged_methods,changedMethodBytesOnlyFrames:preservation.changed_methods,frameAudit:'evidence/nonframe-byte-audit.json'},
    receipts:{nativeCommands:cmd.total,rawCompilerFailures:cmd.retainedCompilerFailures,rawAndIdentityStrictMismatches:cmd.retainedStrictMismatches,pathRejectionsRetained:cmd.retainedPathRejections.length,nativeStrictInvocations:8,completedNativeCallsReplayed:0,index:'commands-index.json',inputPinsBefore:'evidence/input-pins.json',inputPinsAfter:'evidence/input-pins-after.json',recordedInputsUnchanged:after.length,priorWorkerAndBuildFilesUnchanged:protectedTrees.reduce((n,t)=>n+t.files.length,0)},
    evidence:{fullOriginalAndOutputClosures:'evidence/full-closure-stage-bindings.json',admissionDisjointness:'evidence/admissions018-disjointness.json',priorSeal:'evidence/prior-seal-check.json',sourceRepairs:'evidence/source-repairs-reproduced.json',originalWitnesses:'evidence/independent-repair-witnesses.json',genuineCompilerInputs:'evidence/compiler-suppliers.json',actualLookupAudit:'evidence/actual-compiler-lookups.json',versionAgreement:'evidence/strict-version-consistency.json',frameAdapter:BUILD+'/frame-adapter-report.json',retainedAuditSetupOutcomes:'evidence/audit-runner-notes.json'},
    constraints:{writesConfinedTo:roots,sharedFilesChanged:false,priorWorkerOrSealedTreesChanged:false,admissionsChanged:false,reservationsChanged:false,gitMutations:false,network:false,privateProfiles:false,installs:false,nestedAgents:false,targetExecution:false,targetOrClientClassesExecuted:0,inventedStubs:false,dependenciesCountedAsRecovered:0},
    caveats:['Adapted structural equality under resolved-class-structure-v1, not ordinary raw-javac recovery.','Qualified compiler declaration views and explicit reversible candidate identity adaptation remain necessary.','The frame pass preserves constant pool, opcodes/operands and nonframe bytes, but does not establish full JVM reference type-flow verification or runtime equivalence.','Initial orientation reads preceded first scripted pins. Early controller development revisions were not all snapshotted; raw commands, actual compiler source versions, genuine dependency bytes, helper sources, outcomes and terminal input equality are retained.','Boolean remains outside the audit and contributes zero admissions. No whole-client, standalone-build, source-text identity or runtime claim.'],
    blocker:null,nextAction:'Coordinator may review this sealed recommendation for exactly one adapted numeric identity. Make any admission as a separate authorized operation; do not include Boolean or the unrelated number-format/parse utility.',
    changedFiles:changed,inventory:'inventory.json',report:'REPORT.md',wholeClientReadiness:'UNKNOWN'
  };
  save('result.json',result);
  const report=`# Independent numeric-setting audit — Task 48

**Recommend exactly 1 adapted identity; 0 ordinary identities; 0 admissions made.** Both required unchanged strict verifiers independently MATCH the freshly reproduced complete numeric singleton. This review covers only \`10-numeric-settings-recovery/result.json.numeric\`.

## Scope, baseline and integrity

Original owner: \`${OWNER}\`.

Its full original owner-plus-\`$\` closure in the 17,432-class main JAR is exactly \`${ENTRY}\`. Every successful target emission and transformation has that same singleton closure; no post-hoc candidate filtering removes a failed sibling. Boolean \`${w.EXCLUDED_BOOLEAN}\` remains excluded and unadmitted. The coordinator's unrelated number-format/parse utility and its eight failed frame facts are outside this audit.

The baseline was reconstructed from the v8 class identity index, all v9 admission contributions, and the hash-linked v10 admissions 001–018 chain: **336 ordinary + 332 adapted = 668 distinct identities, 0 duplicates**. This numeric closure overlaps neither the admitted union nor the existing v11 reservation snapshot. See \`evidence/admissions018-disjointness.json\`. No admission or reservation was written.

The prior worker's decompiled-only inventory and its separately archived full build were checked independently against their stated scopes. All ${protectedTrees.reduce((n,t)=>n+t.files.length,0)} protected prior-worker/build files retain their hashes and directory membership. All ${after.length} recorded actual input pins match at terminal comparison. Initial orientation reads before first pin and early controller-version limitations are disclosed in \`evidence/audit-runner-notes.json\`; no retrospective pre-read timing is claimed.

## Source, compiler and genuine lookup dependencies

The raw CFR source was independently read from \`decompiled/render-complete/raw/${OWNER}.java\`. The numeric source repairs were re-applied in this audit and reproduce the worker's repaired01, repaired02 and repaired03 bytes exactly. \`evidence/source-repairs-reproduced.json\` records all ten replacement rules and exact spans. Final source SHA-256: \`${q.sourceSha256}\`.

Original-JAR parsing and fresh \`javap -v -p -c -s\` witnesses support the recovered \`T extends Number & Comparable<T>\` Signature, original bridge dispatch and access, constructor lambda, and branch-local numeric conversion. In \`OOOIOHCCCRHHIIRHHIORRIOIRORICO(Ljava/lang/Double;)Ljava/lang/Number;\`, original PCs 115/116/119 are ALOAD_3/CHECKCAST Number/ARETURN, supporting \`return (K)(Object)number\`. In \`RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Ljava/lang/Object;)V\`, PC5 dispatches to the original numeric \`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Number;)V\`. Original parent bridge PCs 5 and 6 witness the two real inherited implementations used by the compiler-only method-name view. Full original owners, descriptors, offsets and bytes are in \`evidence/independent-repair-witnesses.json\` and both original javap command logs.

The declaration classpath was reconstructed from genuine original-JAR entries, with each member's physical owner and byte hash checked against the archive and prior supplier evidence. The local Lombok Generated annotation was independently re-extracted from its genuine existing JAR. Both selected implementations are excluded from lookup. No stubs were invented. Dependency entries receive **zero recovery credit**.

The unchanged namespace tool rebuilds the exact declared interface alias and compiler-visible synthetic parent declarations. The unchanged method-view tool then restores inherited generic API lookup through two exact declaration renames, with canonical inverse checks. Every fresh namespace and inherited-API class member reproduces its prior view bytes. The target has no direct symbolic calls to the renamed parent tuples. Views remain qualified compiler inputs, not recovered artifacts. \`evidence/compiler-suppliers.json\` records exact member hashes; \`evidence/actual-compiler-lookups.json\` joins actual javac verbose classpath reads to those bytes and verifies that neither selected implementation was supplied by lookup.

Final compiler: installed **Eclipse Adoptium javac 17.0.19**, \`--release 17 -g:none -proc:none -implicit:none -encoding UTF-8 -verbose\`, empty sourcepath, explicit two-entry genuine/view classpath, exactly one numeric source. Exact executables, argv, source bytes, classpaths, JDK implementation/platform hashes and exits are retained. No annotation processing or implicit source compilation occurred.

## Independently reproduced outcomes

| Stage | Compiler/native exit | Current strict | Historical strict |
| --- | ---: | --- | --- |
| Raw numeric CFR, genuine lookup, JDK21 | compiler 1; no output | not run | not run |
| Repaired01, namespace-only lookup, JDK21 | compiler 1; no output | not run | not run |
| Repaired02, full inherited API view, JDK21 | compiler 0; singleton | MISMATCH; exit 1 | MISMATCH; exit 1 |
| Repaired03, full inherited API view, JDK17 | compiler 0; singleton | MISMATCH; exit 1 | MISMATCH; exit 1 |
| Namespace and numeric method identities restored | adapters 0; singleton | MISMATCH, exactly 7 StackMapTable facts; exit 1 | same; exit 1 |
| Candidate-only frame adapter | adapter 0; singleton | **1 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0** | **same; exit 0** |

Both verifier sources were copied and compiled unchanged:

- Current: \`89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87\`.
- Historical: \`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\`.

All eight fresh strict invocations preserve the full original-only census of **17,431**. Parsed results agree between versions at every tested stage. Full raw reports are retained under \`reports/\`; no comparison rule or attribute handling was changed. \`evidence/oracle-source-difference.json\` retains the independently derived source delta.

## Candidate adaptation and byte preservation

The candidate-only identity pass has exactly three numeric rules: rename the Number implementation, restore the witnessed constructor lambda name, and restore the Object bridge access mask **0x1041 → 0x1001**. Its input is the freshly compiled numeric class and exact pinned mapping; it receives no original class bytes. All rules are collision-checked, applied exactly once, and canonical-inverse checked.

The unchanged \`PruneDeadFrameLocals.java\` SHA-256 is \`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6\`. It receives only the candidate, its hash snapshot, its own unchanged source and ASM tools. Its uniform compact, candidate-derived liveness pass reproduces **18 changed frames / 30 pruned slots**, preserves stack values and constructor/uninitialized tokens, checks exceptional-edge liveness and idempotence, and consults no originals or hierarchy. No original frames/bodies were transferred and no COMPUTE_FRAMES/MAXS substitution was used.

The existing unchanged \`AuditFrameBytes\` independently returns PASS for all **31 methods**: constant-pool bytes and every opcode/operand byte are identical across the frame pass; every non-frame byte is preserved apart from the enclosing attribute lengths. **24 methods are wholly byte-identical; 7 change only frame bytes/lengths.** A separate JS class parser also checks each method's code-byte hash and the CP hash. Full per-method evidence is in \`evidence/nonframe-byte-audit.json\` and \`evidence/qualification.json\`. These checks concern the frame pass; namespace/method identity adaptations are separately explicit and are why this is adapted recovery.

| Numeric stage | SHA-256 |
| --- | --- |
| Original class | \`${q.originalSha256}\` |
| Fresh JDK17 raw class | \`${q.rawSha256}\` |
| Namespace restored | \`${q.namespaceRestoredSha256}\` |
| Method identities restored / frame input | \`${q.identityRestoredSha256}\` |
| Final adapted class | \`${q.finalSha256}\` |

The fresh raw class, both restored stages, and final adapted class reproduce the corresponding prior numeric bytes. Final output is \`${BUILD}/final/${ENTRY}\`. Exact source/original/output closures, paths, sizes and hashes are in \`evidence/full-closure-stage-bindings.json\`.

## Receipts, retained setup failures and seal

\`commands-index.json\` enumerates **${cmd.total} actual native commands** with executable/argv, numeric exit, stdout/stderr and hashes. It retains two compiler failures, six strict mismatches and two path-policy rejections. No completed native compiler, transform or verifier call was replayed to retrieve a lost result.

Three audit setup mistakes are disclosed with evidence: an initial overly broad prior-seal completeness assertion, a missing new restore output parent, and a frame snapshot destination outside the unchanged helper's enforced build boundary. Only this audit's scope/path setup was corrected; failed receipts and intermediate outcomes remain. There is no remaining substantive blocker.

Actual wrapper entry points run from the repository root were \`node audit.cjs initialize\`, \`node workflow.cjs provenance\` (initial assertion and corrected scope), \`repairs\`, \`setupTools\`, \`dependencies\`, \`compilerProbes\`, \`adaptedAudit\` (stopped at missing output parent), \`finishAdaptedAudit\` (stopped at enforced snapshot destination), \`frameAudit\`, and \`node terminal.cjs observations\` / \`seal\`, each through this owned directory. Initial dedicated reads/globs and read-only inline Node metadata summaries preceded or accompanied these commands. All durable files in both authorized new roots are enumerated by \`changed-files.txt\` and \`result.json\`; \`inventory.json\` seals every file except itself. No shared sources, prior sealed trees, admissions, reservations or Git state were changed. No network, private profiles, installs, nested agents, target services, target native-library loading or target/client execution were used.

## Recommendation and limits

**Recommend one complete adapted numeric identity, with the declared lookup/identity/frame qualifications preserved. Do not admit it in this audit.** Boolean and the unrelated number-format/parse utility contribute zero identities. Structural equality under \`resolved-class-structure-v1\` does not prove ordinary raw-javac recovery, source-text identity, standalone dependency closure, full JVM reference type-flow verification, runtime equivalence or whole-client readiness.

Next action: coordinator review of this sealed one-identity recommendation, with any admission as a separate authorized operation. Whole-client readiness remains **UNKNOWN**.
`;
  write('REPORT.md',report);
  const terminal={status:'PASS',selectedIdentities:1,recommendedOrdinary:0,recommendedAdapted:1,admitted:0,strictVerifierVersions:2,eachMatched:1,recordedInputHashesRechecked:after.length,protectedPriorFilesUnchanged:protectedTrees.reduce((n,t)=>n+t.files.length,0),scopeRoots:roots,finalClassSha256:q.finalSha256,targetExecution:0,blocker:null};
  save('evidence/terminal-validation.json',terminal);
  const actual=[...files(OWN).map(rel),...files(abs(BUILD)).map(rel)].sort();assert(JSON.stringify(actual.concat(rel(own('inventory.json'))).sort())===JSON.stringify(changed),'Final exact changed-file inventory');
  const inventory=actual.map(p=>{const b=fs.readFileSync(abs(p));return {path:p,bytes:b.length,sha256:sha(b)};});
  save('inventory.json',{schema:'independent-numeric-audit-seal-v1',status:'SEALED',roots,files:inventory,excludes:['decompiled/agent45-wave2/48-numeric-setting-audit/inventory.json (self)'],noBackgroundWriters:true,at:new Date().toISOString()});
  for(const r of inventory){const b=fs.readFileSync(abs(r.path));assert(b.length===r.bytes&&sha(b)===r.sha256,'Seal readback '+r.path);}
  const parsed=JSON.parse(fs.readFileSync(own('result.json'),'utf8'));assert(parsed.recommendation.adapted===1&&parsed.recommendation.admitted===0&&parsed.changedFiles.length===changed.length,'Result readback');
  console.log(JSON.stringify({...terminal,artifacts:changed.length,sealedHashes:inventory.length,inventorySha256:sha(fs.readFileSync(own('inventory.json')))}));
}
try{if(process.argv[2]==='observations')observations();else if(process.argv[2]==='seal')seal();else throw Error('Use observations or seal');}catch(e){console.error(e.stack);process.exitCode=1;}
