'use strict';
// Called once by seal.ps1. All native measurements have already finished.
const w=require('./proof.cjs');
const disposition=w.load(w.own+'/evidence/strict-disposition.json'),stages=w.load(w.own+'/evidence/all-build-stage-bindings.json'),native=w.load(w.own+'/evidence/native-invocations.json');
if(disposition.newUnion!==0||native.actualNativeProcesses!==11)throw Error('Unexpected final counts');
const protectedInputs=w.files(w.own+'/evidence').filter(p=>/\/protected-before(?:-supplement-\d+)?\.json$/.test(p));
const groups=new Map();
for(const input of protectedInputs){const data=w.load(input);for(const row of data.rows){const resolved=w.fs.realpathSync.native(w.abs(row.resolvedPath||row.path));const key=resolved.toLowerCase().replaceAll('\\','/');const previous=groups.get(key);if(previous&&previous.expectedSha256!==row.sha256)throw Error('Conflicting protected path aliases: '+resolved);if(!previous)groups.set(key,{resolvedPath:resolved,expectedSha256:row.sha256,observations:[]});groups.get(key).observations.push({path:row.path,source:input,observedAt:row.observedAt||data.observedAt||data.createdAt||null,reportedRole:row.role||data.role||null});}}
const protectedRows=[];
for(const group of groups.values()){
 const after=w.pin(group.resolvedPath);if(after.sha256!==group.expectedSha256)throw Error('Protected input changed: '+group.resolvedPath);
 const coord=after.path==='decompiled/roundtrip-candidates/cycle-v8-coordination/README.md';
 const node=group.resolvedPath.toLowerCase()===process.execPath.toLowerCase();
 protectedRows.push({path:after.path,resolvedPath:group.resolvedPath,observations:group.observations,beforeSha256:group.expectedSha256,afterSha256:after.sha256,afterObservedAt:new Date().toISOString(),unchanged:true,timingQualification:coord?'Mandatory coordination README was fully read FIRST, before initial pin. Its initial role string is overridden here: this is after-first-read, before new source/compiler/oracle work.':node?'Before every measured compiler/tool/oracle process and before the recorded preparation launch; earlier file-only exploratory Node use preceded this environment pin.':'Genuine before-substantive-read/use observation for consumed sealed inputs, before target compilation/transform/oracle work.'});
}
const afterOnly=w.load(w.own+'/evidence/after-only-jdk-environment.json');
for(const row of afterOnly.rows)if(w.hash(row.path)!==row.sha256)throw Error('After-only environment drift');
w.json(w.own+'/protected-hashes.json',{schema:'hud-editor-v8-protected-pairs-v1',assignmentDate:'2026-11-30',frozenCommitReference:'f6236bd3d781cfab851946397d3eccfc41320677',frozenCommitRole:'Supplied by coordinator and pinned coordination README; no Git command was run to inspect or mutate HEAD.',finishedAt:new Date().toISOString(),originalSha256:w.hash('lunar-original.jar'),oracleSourceSha256:w.hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),inputSnapshots:protectedInputs.map(w.pin),observations:protectedRows.reduce((n,r)=>n+r.observations.length,0),uniqueResolvedWindowsPaths:protectedRows.length,conflictingAliases:[],changed:0,rows:protectedRows,afterOnlyEnvironment:{source:w.pin(w.own+'/evidence/after-only-jdk-environment.json'),observedAt:afterOnly.observedAt,role:afterOnly.role,rows:afterOnly.rows},timingRules:['Actual UTC timestamps remain as emitted by the local environment; local assignment date is November 30, 2026.','No after-only or late pin is promoted to a retrospective before-execution guarantee.','Initial coordination README role corrected explicitly without editing the original observation.']});
w.json(w.own+'/evidence/accepted-new-identities.json',{schema:'hud-editor-v8-empty-acceptance-v1',ordinary:0,adapted:0,newCompleteSourceUnits:0,newMixedSourceUnits:0,newPartialSourceUnits:0,classes:[],sources:[],reason:'Complete padding implementation compiles but fails unchanged strict oracle on ten synthetic method flags; no ordinary manifest or coordinator report is fabricated.'});
w.json(w.own+'/evidence/terminal-checks.json',{completedAt:new Date().toISOString(),strictDisposition:w.pin(w.own+'/evidence/strict-disposition.json'),classBindings:w.pin(w.own+'/evidence/all-build-stage-bindings.json'),nativeInvocations:w.pin(w.own+'/evidence/native-invocations.json'),protectedPairs:w.pin(w.own+'/protected-hashes.json'),onlyNewOwnedScope:w.own,matchingDocument:w.doc,ignoredBuildScope:w.build,acceptedEntries:[],ordinary:0,adapted:0,acceptedComplete:0,acceptedMixed:0,acceptedPartial:0,attemptedCompleteSourceRepresentations:1,retainedNonmatchingCompleteRepresentations:1,targetClassLoading:false,gitCommands:false,delegation:false,downloads:false,sharedOrOldSealedEdits:false,targetProcessesSynchronous:true,backgroundMutationsStarted:0,backgroundMutationsRemaining:0,terminalInventoryWrittenBy:'seal.ps1 after this child process has completed, its numeric exit and stdout/stderr are saved, and all durable artifacts are enumerated.'});
const original=w.load(w.own+'/evidence/selection.json').sources[0].originalClosure[0],measured=w.load(w.own+'/evidence/measurement-complete.json');
const text=`# HUD editor v8: complete padding implementation, strict nonmatch

November 30, 2026. Original eighth-cycle assignment 4 of fifteen. This bounded new trial establishes **0 new ordinary identities, 0 new adapted identities, 0 new accepted complete units, 0 mixed units and 0 partial units**. One genuinely new lexical source unit compiles successfully with its entire original one-class closure; that complete representation remains **unaccepted**. There are no individual-only accepted classes or successful subsets.

The unchanged strict oracle reports **0 MATCH / 1 MISMATCH / 0 UNRESOLVED / 0 original-missing**, exit **1**, after dependency namespace restoration. Its complete parser comparison contains **401 original facts, 401 candidate facts, 391 equal facts and exactly 10 differing facts**. Every difference is a method declaration access mask: original **4097 (0x1001, public synthetic)** versus candidate **1 (0x0001, public)**. The original forwarders have no ACC_BRIDGE bit. No other parser fact differs; this does not satisfy the strict policy.

## Exact source and frozen exclusions

The only new target owner is:

\`\`\`text
${w.owner}
\`\`\`

This is the padding implementation, distinct from the already accepted padding contract and complete layout proofs. It was recorded as unattempted in the sealed v6 result. It has 4 fields, 27 methods, no nested or anonymous class outputs, and ten explicit forwarding method bodies. All are retained in the source and emitted class; none is dropped to manufacture a passing subset. The raw decompiler's synthetic comments remain comments and do not become classfile access flags.

The pinned frozen final7 reference is \`f6236bd3d781cfab851946397d3eccfc41320677\`. Deduplication reads the actual pinned \`cycle-index-v7/class-index.json\`: **251 ordinary / 198 adapted / 449 union**, with all **92 historical holders** excluded separately. The selected original closure overlaps none of them. This work adds zero to those counts and does not aggregate concurrent cycle-v8 results. The commit reference is supplied by coordination; no Git command is run.

Original class SHA-256: \`${original.sha256}\`.
Raw compiler class SHA-256: \`${measured.stages[0].entries[0].sha256}\`.
Namespace-restored candidate SHA-256: \`${measured.stages[1].entries[0].sha256}\`.

## One compiler hypothesis and complete retained measurements

There is **one materially new target compiler hypothesis**, one source-compilation observation, one emitted identity and one complete compiler output closure. The full compiler exits **0**. There is no failed, shared-failure, mixed or partial compiler scope. No second or third hypothesis or optional newly passing subset compilation is used. The original synthetic forwarding flags do not justify another cosmetic source spelling or metadata graft.

| Measurement | Selected | MATCH / MISMATCH / UNRESOLVED | Native exit | All differing parser facts |
| --- | ---: | --- | ---: | ---: |
| Raw javac output | 1 | 0 / 1 / 0 | 1 | 224 |
| Namespace-restored complete output | 1 | 0 / 1 / 0 | 1 | 10 |

Both full strict JSON files retain every selected result, hashes, differences, errors, limits and the entire original-only array. The unchanged oracle's own displayed-difference cap is 40; the separate unchanged-parser exports preserve **all 224 raw differences** and **all 10 restored differences**, without truncation or selection. No old compiler, transformer, verifier or completed target trial is replayed.

Actual installed Temurin **javac 17.0.19** compiles with \`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -XDdeduplicateLambdas=false\`, explicit source input, an explicit empty sourcepath and the pinned genuine local namespace lookup. Tools run on installed Temurin **Java 21.0.11** using genuine already-local ASM **9.8**. Annotation processing and implicit source compilation are disabled. Executable paths/hashes, exact argv, per-process source/tool/classpath/helper pins, timestamps, numeric exits, stdout and stderr are retained for **all eleven substantive native processes**:

- one offline helper compilation;
- two version checks;
- one original and one candidate javap disassembly;
- one target compilation;
- two strict original comparisons;
- two complete parser-difference exports;
- one namespace restoration.

\`RestoreSyntheticMethodNames.java\` is compiled only because the preexisting parser exporter uses its JSON and SHA helpers. Its target method-name transformer is never invoked. There are zero frame, flag, field-name or method-name adaptations, zero new namespace-build runs and zero target class definitions or executions.

## Genuine dependency view and source/compiler bridge

The compiler consumes the unchanged sealed v7 namespace lookup at \`fabric-mod/build/hud-editor-v7-proof/namespace-view/view.jar\`, pinned before use. Its complete saved forward audit is read back against the current pinned original archive and the actual lookup archive: **17,432 output classes** have checked original entry SHA and view output SHA, with full coverage. The saved summary binds the original archive, lookup archive and audit SHA. All thirteen exact alias-owner SHA pins are independently checked. This is a compiler-only dependency view, not recovered implementations or a runtime closure claim; no donor JAR is appended or downloaded.

The saved namespace configuration is copied byte-for-byte. Only four explicit dependency type references change in the target source; its original package, selected owner, fields, constructors, methods, bodies and comments remain. The original raw source snapshot, namespace source, compiler source snapshot and every individual identifier bridge are preserved. Saved source SHA and actual compiler-input SHA are identical. The selected implementation is always an explicit source input; original selected implementation bytes are never substituted as emitted candidate output.

The unchanged namespace tool restores type names in the sole emitted class. Its full audit binds raw/restored SHA values, **116 inverse type visits**, zero flag changes and a successful inverse/forward canonical serialization identity. Both class stages are retained. No original instructions, frames, access flags, constant-pool entries or annotations are injected. No no-op transformation stage occurs; no generated stage is omitted.

## Evidence closure, failure qualification and limits

Three verified ZIPs retain **31 class observations**: **29 offline helper classes**, one raw target class and one restored target class. Every ZIP member is CRC/readback/SHA/declared-owner checked. All **38 generated build files** are bound to exact durable class ZIP entries or byte-identical durable nonclass copies in \`evidence/all-build-stage-bindings.json\`. Ignored builds are explicitly ephemeral and are not the sole proof of any generated artifact.

One file-only preparation wrapper has a retained failure. Preparation itself finished and saved its stdout/stderr and completion artifact; then PowerShell failed while constructing the final receipt because a bare \`false\` token should have been \`$false\`. The outer shell exit **1**, original failed wrapper source and returned diagnostic explanation are saved in \`evidence/wrapper-failure-01/\`. The child's numeric exit was **not durably retained** by that failed receipt and is explicitly unknown, not invented as 0. There was no compiler, transform or oracle process in that preparation. After inspecting completed outputs, only the wrapper token was corrected; preparation was not rerun. All eleven substantive native compiler/tool/oracle exits have intact numeric receipts. The earlier proof-library source is preserved through a one-line reconstruction checked against its genuinely pre-launch recorded SHA; it is not mislabeled a historical copied snapshot.

The substantive orchestration calls were:

\`\`\`powershell
./decompiled/roundtrip-candidates/hud-editor-v8/invoke.ps1 -Name prepare-01 -Script decompiled/roundtrip-candidates/hud-editor-v8/prepare.cjs
# Outer exit 1 after completed file-only child; no replay.
./decompiled/roundtrip-candidates/hud-editor-v8/invoke.ps1 -Name measure-01 -Script decompiled/roundtrip-candidates/hud-editor-v8/measure.cjs
./decompiled/roundtrip-candidates/hud-editor-v8/invoke.ps1 -Name preserve-01 -Script decompiled/roundtrip-candidates/hud-editor-v8/preserve.cjs
./decompiled/roundtrip-candidates/hud-editor-v8/seal.ps1
\`\`\`

The v7 visibility outer/builder unsupported type annotations are not retried. The known render composite's fourteen frame facts and missing-constant-pool pruner rejection are not retried or bypassed. Previously accepted item, padding/layout units and other baseline sources are not recompiled. HUD feature modules (agent5), input contracts (agent8), render math/resources (agents9/10) and lifecycle/settings (agent7) remain outside source ownership. No old/shared/runtime/overlay input is edited, no Git command or delegation is run, and no network, download, client, browser or native client code is launched.

This nonmatch does not prove original source text, whole-client compilation, full JVM verification, linking/dependency closure, settings behavior, input delivery, pixels or HUD/runtime equivalence. Equal non-access parser facts are not promoted to a MATCH. The four unavailable historical configuration JSONL streams remain unavailable and are not reconstructed or claimed verified.

## Protection and terminal handoff

The main original remains SHA-256 \`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441\`; the unchanged strict oracle source remains \`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\`. \`protected-hashes.json\` contains genuine before/after pairs for **${protectedRows.length} unique resolved Windows paths**, every observed alias, zero conflicts and zero changes. The mandatory coordination README was fully read before its first pin; this after-first-read timing is explicitly corrected in the final protection ledger. All target/compiler/oracle work follows the original/oracle/source/tool/dependency pins. Supplemental JDK release/module/symbol/VM observations are expressly **after-only**; they do not create a retrospective before-execution guarantee. Actual UTC timestamps and the machine's local date are preserved.

This \`RESULT.md\` and \`${w.doc}\` are byte-identical. No ordinary manifest is created because there is no passing ordinary batch. \`seal.ps1\` waits for finalization, preserves the finalizer's real numeric exit and stdout/stderr, then writes terminal \`inventory.json\` containing every durable owned file and the matching document, excluding only the inventory itself. Its SHA is printed for the coordinator. All native child processes are synchronous and complete before inventory creation; no background write remains and no mutation continues after sealing.
`;
w.write(w.own+'/RESULT.md',text);w.write(w.doc,text);
if(!w.read(w.own+'/RESULT.md').equals(w.read(w.doc)))throw Error('Matching document drift');
console.log(JSON.stringify({finalized:true,protectedUniquePaths:protectedRows.length,accepted:{ordinary:0,adapted:0,complete:0,mixed:0,partial:0},retainedCompleteNonmatches:1,documentsByteIdentical:true}));
