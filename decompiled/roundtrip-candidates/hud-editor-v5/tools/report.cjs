// Consume retained measurements only. This does not compile or invoke an oracle.
const w=require('./workflow.cjs');
const {own,read,write,json,load,record,files,owners,H,C,X}=w;
const doc='fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v5.md';
const s=load(own+'/evidence/summary.json');
const scope=s.finalScope.results;
const accepted={schema:'hud-editor-v5-new-identities-v1',originalJarSha256:s.originalJarSha256,oracleSha256:s.oracleSha256,ordinary:s.acceptedOrdinary,adapted:s.acceptedAdapted,baseline:{ordinary:155,adapted:23,overlap:[]},counts:s.counts,completePassingSourceUnits:[owners[1],owners[2],s.acceptedOrdinary[0].sourceUnit],passingNestedClassesDoNotProveCompleteLayout:true};
json(own+'/evidence/accepted-new-identities.json',accepted);
const factReport=load(own+'/evidence/trial-02-pruned.facts.json');
json(own+'/evidence/selected-failures.json',{schema:'hud-editor-v5-complete-selected-failures-v1',status:'MISMATCH',counts:{classes:2,differingFacts:8},results:s.selectedFailures.map(r=>({...r,allDifferences:factReport.results.find(f=>f.entry===r.entry).allDifferences})),earlierFailuresRetainedIn:['trial-01','trial-02'].map(n=>({selectedReport:record(own+'/evidence/'+n+'.selected.json'),fullFacts:record(own+'/evidence/'+n+'.facts.json')})),noFailureOmittedFromItsMeasurement:true});
const captureTool='fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java';
write(own+'/evidence/inspected-tool-sources/RestoreCapturedFieldNames.java',read(captureTool));
json(own+'/evidence/switch-field-blocker.json',{tool:record(captureTool),toolSnapshot:record(own+'/evidence/inspected-tool-sources/RestoreCapturedFieldNames.java'),toolInvoked:false,originalField:{owner:owners[0]+'$1',name:'HCROHHIRHOCHICRCRIOOHHROIROOHI',descriptor:'[I',accessDecimal:4120,accessHex:'0x1018',static:true,final:true,synthetic:true},guardLine:108,guardText:'capture must be final synthetic instance field',conclusion:'Existing capture-name restorer excludes static fields. It was not modified or invoked against this field; no specialized field transformer was authored.'});
const commands=files(own+'/evidence/commands').filter(p=>p.endsWith('.command.json')).map(p=>{
 const base=p.slice(0,-'.command.json'.length),command=load(p),result=load(base+'.result.json');
 return {name:base.split('/').pop(),command:record(p),result:record(base+'.result.json'),exitCode:result.exitCode,started:result.started,finished:result.finished,executable:command.executable,stdout:record(base+'.stdout.txt'),stderr:record(base+'.stderr.txt')};
}).sort((a,b)=>a.started.localeCompare(b.started)||a.name.localeCompare(b.name));
json(own+'/evidence/experiment-ledger.json',{schema:'hud-editor-v5-once-only-experiment-ledger-v1',candidateCompilerExperiments:3,compiledClassObservations:13,uniqueSelectedClasses:8,chronology:commands,compilerStages:[{name:'trial-01',sourceUnits:3,emitted:7,exit:0,strictExit:1,counts:'5 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing'},{name:'trial-02',sourceUnits:1,emitted:5,exit:0,strictExit:1,counts:'3 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing',materialChange:'Bytecode-backed structured guards and nested declaration order; visibility and filler sources excluded.'},{name:'trial-03-padding-contract',sourceUnits:1,emitted:1,exit:0,strictExit:0,counts:'1 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing',materialChange:'New disjoint padding contract source, ordinary compilation without lookup view or postbuild changes.'}],framePass:{invocations:1,policy:'uniform-compact-v1',snapshotExit:0,transformExit:0,preservationStrictExit:1,preservation:'Every changed fact is a StackMapTable fact; raw-byte guard passes for all five classes.',originalStrictExit:1,originalCounts:'3 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing',auditExit:2,auditWrapperExit:1,auditWrapperReason:s.incident.reason,rerun:false},measurementReports:s.measurements,noHistoricalMeasurementRepeated:true,finalAggregateIsDisjointUnion:true,noNewCombinedOracleInvocation:true});
const aliases='```text\nH = '+H+'\nC = H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\nX = C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\nL = X/ICOIIRIRRICCHHCCHRIHCHIROCOOHO\n```';
const short=e=>e.startsWith(owners[0])?'L'+e.slice(owners[0].length):e.startsWith(X+'/')?'X/'+e.slice(X.length+1):e.startsWith(C+'/')?'C/'+e.slice(C.length+1):e;
const rows=scope.map(r=>'| `'+short(r.entry)+'` | '+r.pipeline+' | '+r.status+' | `'+r.measurement+'` |').join('\n');
const hashes=scope.map(r=>'| `'+short(r.entry)+'` | `'+r.original_sha256+'` | `'+r.recompiled_sha256+'` |').join('\n');
const exact=(label,list)=>'### '+label+'\n\n```text\n'+list.map(r=>r.entry).join('\n')+'\n```\n';
const exactEntries=exact('New ordinary MATCH (1)',s.acceptedOrdinary)+'\n'+exact('New adapted MATCH (5)',s.acceptedAdapted)+'\n'+exact('Selected MISMATCH (2)',s.selectedFailures);
const shared=`November 29, 2026. The unchanged strict verifier establishes **six new class identities: one ordinary and five adapted**. The final disjoint selected scope is **6 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing**, covering eight unique classes from four source units. All eight are absent from the frozen baseline of 155 ordinary and 23 adapted identities. These are workstream additions only; concurrent workstreams are not counted.

The layout source unit remains **3 MATCH / 2 MISMATCH**. Its matching nested classes are individually accepted adapted identities; they do not establish a complete recovered layout. Three other source units have complete passing emitted scopes: visibility wrapper, standalone empty component, and padding contract.

All repository paths below refer to the repository root. Candidate-owned evidence is under \`${own}/\`; ignored build output is under \`fabric-mod/build/hud-editor-v5-proof/\`.

## Scope and final disposition

${aliases}

These abbreviations expand binary names only; no abbreviation is a new class identity.

| Entry | Pipeline | Final status | Authoritative measurement |
| --- | --- | --- | --- |
${rows}

${exactEntries}
## Bounded experiments

| New stage | Selected outputs | Exit | MATCH / MISMATCH / UNRESOLVED / original-missing |
| --- | ---: | ---: | --- |
| Trial 01: initial three adapted source units, compile + inverse namespace | 7 | compile 0; inverse 0; strict 1 | 5 / 2 / 0 / 0 |
| Trial 02: repaired layout source and its complete nested closure | 5 | compile 0; inverse 0; strict 1 | 3 / 2 / 0 / 0 |
| Trial 02 pruning preservation: compare pruned output with its own input | 5 | strict 1, expected frame changes | 4 / 1 / 0 / 0 |
| Trial 02 pruned: compare every output with original | 5 | transform 0; strict 1 | 3 / 2 / 0 / 0 |
| Trial 03: new ordinary padding contract, no adaptations | 1 | compile 0; strict 0 | 1 / 0 / 0 / 0 |

There were exactly **three candidate compiler experiments**, with **13 emitted class observations** and **eight unique selected classes**. Tool compilation is separate. Trial 02 compiles only the materially changed layout unit; visibility and the standalone filler use their authentic trial-01 outputs. The ordinary third trial selects a new padding contract; it does not repeat a successful source. No optional fourth trial was used.

The final aggregate takes the two independent non-layout outputs from trial 01, all five layout outputs from trial-02-pruned, and the one ordinary output from trial 03. It is an explicitly disjoint union of authentic measurements, not another combined verifier run. Every emitted nested/synthetic class appears in its own strict result set, including unsuccessful scopes. Nothing was dropped to manufacture a passing source closure.

The orchestration entry commands were:

\`\`\`powershell
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs setup
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs trial 01
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs trial 02
node decompiled/roundtrip-candidates/hud-editor-v5/tools/frame-proof.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/padding-contract.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/preserve.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/report.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/seal.cjs
\`\`\`

These commands document this once-only run and are not replay instructions. Fresh-output guards reject existing measurement evidence. Exact executable paths, argument arrays, input hashes, timestamps, exits and stdout/stderr hashes are recorded for all 38 measured/tool/archive processes in \`evidence/commands/\` and indexed by \`evidence/experiment-ledger.json\`. Read-only exploration and report/seal authoring are not new compiler or oracle experiments.

## Source repairs and adaptations

The namespace collision that blocked v3 is handled by the unchanged \`CompilationNamespaceView\`. Its configuration pins the original JAR and three exact owners, H, C and X. Temporary dependency owners are \`recovery/hudeditor/v5/view/c0/<H-simple-name>\`, \`c1/<C-simple-name>\` and \`c2/<X-simple-name>\`. Candidate source type references use those temporary owners, while original package declarations and selected output identities remain intact. Every emitted adapted class is inverse-restored with the same unchanged tool and retained forward/inverse audit evidence.

The lookup view is a compiler dependency, not a recovered source claim. Existing accepted helpers and the context are supplied by the pinned original dependency view; none is recompiled or newly counted. The large lookup JAR is reconstructible from the pinned original/config/tool and is deliberately excluded from durable candidate-class archives. Its summary, artifact hashes and full audit are preserved; the audit is gzip-compressed with uncompressed identity recorded.

Initial source snapshots are in \`source-inputs/\`; the saved HUD-v3 candidates provide the initial layout and visibility units, and the raw decompiler supplies the empty component. \`evidence/setup.json\` records those exact upstream paths and hashes. \`evidence/source-provenance.json\` also pins raw/readable counterparts, final candidates and original entry hashes. The new ordinary padding contract is an unchanged raw source snapshot under \`ordinary-sources/\` and compiles using an empty explicit classpath and JDK java.base. It needs no lookup view or postbuild transform.

Trial 01 left 343 differing layout facts and six switch-helper facts. Original \`javap -v -p -c -s\` evidence showed that CFR's loop-ending \`continue\` forms added back-edge \`goto\` instructions. Positive guarded bodies restore size accumulation, maximum selection, spacer counting and distribution. Moving the named nested declarations to spacer, enum, alignment-wrapper order lets javac produce the original \`NestMembers\` order without editing that attribute. These candidate source edits reduce layout differences to 11: two switch-field references and nine StackMapTable facts. The exact before/after source patches and bytecode justification are retained in \`evidence/source-patches/\` and \`evidence/repair-02-justification.json\`.

The unchanged \`PruneDeadFrameLocals\` is applied once to all five trial-02 classes with the preselected \`uniform-compact-v1\` policy. It receives only candidate classes, candidate input hashes and its own pinned source; no original instructions, frames, hierarchy or JAR are inputs. It changes 32 frames and prunes 67 dead local slots in the layout; the four other classes are unchanged. All five satisfy its raw-byte protection and internal idempotence checks. Every preservation difference is a StackMapTable fact. All nine original layout frame-fact differences disappear, leaving exactly two layout instruction-reference differences.

The independent original frame audit exits **2** with 35 methods: 26 expanded-equal/same-encoding, six expanded-equal/reindexed-encoding, and three instruction-unaligned methods. Its 33 aligned explicit frame pairs have zero differing locals, zero differing operand stacks and zero missing positions. The three unaligned methods contain the retained switch-field references. \`frame-proof.cjs\` had allowed only exit 0 for this diagnostic, so its wrapper exits 1 after saving the complete audit and command result. This diagnostic failure is retained; no compiler, transformation, audit or oracle is retried.

## Complete residual failures

\`L$1.class\` has **six differing facts**: the original field declaration versus the generated field declaration and four initializer references. The original name is \`HCROHHIRHOCHICRCRIOOHHROIROOHI\`, descriptor \`[I\`, flags 4120 (\`0x1018\`: static, final, synthetic). Javac produces a \`$SwitchMap$...\` name. \`L.class\` has **two differing facts**, one field reference in each draw-direction method. These eight facts are all remaining strict differences.

The inspected existing \`RestoreCapturedFieldNames\` explicitly requires a final synthetic **instance** field at line 108. It cannot authorize this static switch-map field. Its unchanged source and guard are retained in \`evidence/inspected-tool-sources/\` and \`evidence/switch-field-blocker.json\`. No specialized identity patcher was invented, and the existing tool was not weakened or invoked for this field. \`RestoreSyntheticMethodNames\` was compiled as an available tool but not invoked; it does not solve this field identity.

The layout and switch helper remain rejected. \`evidence/selected-failures.json\` contains both complete final failure records and all eight differing facts. Full earlier mismatches remain in the trial reports and fact exports.

## Exact final class hashes

| Entry | Original SHA-256 | Candidate SHA-256 |
| --- | --- | --- |
${hashes}

## Toolchain, retained evidence and final seal

Candidate compilation uses actual Temurin **javac 17.0.19**, \`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8\`, explicit source files and an empty sourcepath. Adapted compilation uses the pinned namespace lookup JAR and the real local Lombok 1.18.30 dependency with annotation processing disabled. Tools run with actual Temurin **Java 21.0.11** and existing local ASM **9.8** core/commons/tree/analysis dependencies. No Gradle or target classes are run. Tool/dependency sources, copies, executable hashes and version output are retained. Node is the orchestration host; its final executable identity is recorded by the seal rather than presented as a compiler input.

Protected main JAR SHA-256: \`${s.originalJarSha256}\`.

Unchanged strict-oracle source SHA-256: \`${s.oracleSha256}\`.

\`protected-hashes.json\` rehashes the **22 measurement-start protected inputs**, plus later-recorded provenance/inspection inputs with their baseline timing stated explicitly. It records before/after SHA-256 and byte lengths, with an empty changed-input list required before sealing. Additional raw/readable provenance collected after measurement is identified as such, not presented as a measurement-start snapshot. The original JAR, strict oracle, shared tools, baseline ledgers, upstream candidate source inputs and installed toolchain are checked again in the terminal seal.

| Durable artifact under the candidate tree | Contents |
| --- | --- |
| \`RESULT.md\` | Workstream outcome, exact identities, failures, commands and limits |
| \`hud-editor-v5.json\` | Hash-bound measured-scope manifest; not an OriginalRoundtrip runner manifest |
| \`sources/\`, \`source-inputs/\`, \`ordinary-sources/\` | Final and initial sources with source ownership/provenance |
| \`evidence/summary.json\` | Complete eight-class final scope, counts and authoritative measurement links |
| \`evidence/accepted-new-identities.json\` | Exact ordinary/adapted additions, SHA pairs and complete-source caveat |
| \`evidence/selected-failures.json\` | Both final failures, all eight differing facts and earlier report links |
| \`evidence/*.selected.json\` | Exact selected records and original-only counts from each strict report |
| \`evidence/*.strict.json.gz\` | Byte-identical full strict reports, including original-only identities |
| \`evidence/*.facts.json\` | Every differing parser fact for every emitted scope |
| \`evidence/commands/\`, \`evidence/experiment-ledger.json\` | Full native command arrays, input identities, outputs and exits |
| \`evidence/class-archives/*.zip\`, \`evidence/class-archives.json\` | All raw/restored/pruned/ordinary emitted classes, failures included, plus offline tool classes; per-member SHA identities |
| \`evidence/*namespace*\`, \`namespace.json\` | Pinned aliases, full gzip lookup audit, restore summaries and audits |
| \`evidence/frame-pruning.json\`, \`evidence/pruning-frame-audit.json\` | Transform byte guards, counts, idempotence and retained diagnostic result |
| \`protected-hashes.json\`, \`evidence/final-check.json\` | Terminal input, archive, report, command and scope integrity checks |
| \`inventory.json\` | Last write: all durable owned artifacts, including the new roundtrip document, except itself |

Raw full strict JSON copies are removed only after verifying their byte-identical gzip archives and selected projections; their original paths and uncompressed hashes remain in the preservation receipt. Archive member bytes are independently checked against all recorded input/output hashes without defining or loading classes. Build paths in command provenance identify transient process inputs; only the preserved copies are enumerated as durable outputs. No loose generated \`.class\` files are stored in the candidate tree.

The terminal inventory includes this roundtrip document and every candidate-owned artifact except the inventory itself, using repository-relative path and SHA-256. Its SHA-256 is returned as the coordinator handoff after the final write. No compiler, oracle or other measurement is replayed during finalization, and no write continues in the background.

Coordinates, accepted HUD-v4 classes and the context's annotation-only failure are excluded from compilation. No original JAR, shared tool, old source/evidence/document, foreign scope, Git state or tracking setting is modified. No network/download, delegation, target class loading/execution, source/frame graft, arbitrary metadata stripping or weakened strict policy is used. A class MATCH retains \`resolved-class-structure-v1\` meaning; it does not establish source-text identity, plain-javac equality for adapted outputs, JVM reference-type verification, runtime equivalence, whole-client parity or a complete recovered HUD editor.
`;
write(doc,'# HUD editor v5: six new identities; layout switch field retained\n\n'+shared);
write(own+'/RESULT.md','# HUD editor v5 — workstream 3 result\n\n'+shared);
json(own+'/evidence/report-generation.json',{summary:record(own+'/evidence/summary.json'),manifest:record(own+'/hud-editor-v5.json'),result:record(own+'/RESULT.md'),roundtripDocument:record(doc),acceptedIdentities:record(own+'/evidence/accepted-new-identities.json'),selectedFailures:record(own+'/evidence/selected-failures.json'),processCount:commands.length,measurementReplay:false});
console.log(JSON.stringify({result:record(own+'/RESULT.md'),doc:record(doc),processes:commands.length,acceptedOrdinary:1,acceptedAdapted:5,failures:2}));
