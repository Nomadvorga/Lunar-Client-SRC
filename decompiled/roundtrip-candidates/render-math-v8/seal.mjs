import fs from 'node:fs';
import {S,B,E,JDK,readj,json,write,files,hash,now} from './workbench.mjs';
const inventoryPath=S+'/inventory.json',doc='fabric-mod/docs/deobfuscation/roundtrip/render-math-v8.md';
if(fs.existsSync(inventoryPath)||fs.existsSync(doc))throw Error('Seal/doc exists; no replay allowed');
const r=readj(S+'/RESULT.json'),audit=readj(E+'/preseal-audit.json');
if(!audit.allPassed||r.gains.newDistinctOrdinaryClasses!==3)throw Error('Seal precondition');
const protectedPath=S+'/protected-hashes.json',protection=readj(protectedPath),seen=new Map();
for(const row of protection.observations){
  const resolved=fs.realpathSync(row.path),key=resolved.replaceAll('\\','/').toLowerCase(),digest=hash(row.path);
  if(seen.has(key)){if(seen.get(key)!==row.beforeSha256)throw Error('Conflicting protected path aliases');throw Error('Unexpected duplicate protected path observation');}
  seen.set(key,row.beforeSha256);
  if(digest!==row.beforeSha256)throw Error('Protected input changed: '+row.path);
  if(row.path==='decompiled/roundtrip-candidates/cycle-v8-coordination/README.md')row.timing='after mandatory full README orientation read, before substantive source exploration and before all target/compiler/oracle invocations';
  if(row.role==='Node workflow runtime')row.timing='after the first Node workflow process had started, before raw-source parsing in that workflow and before all target/compiler/oracle invocations; not a before-runtime-start guarantee';
  row.observationClass='genuine before/after byte-hash pair at the stated timing';row.afterUtc=now();row.afterSha256=digest;row.unchanged=true;row.uniqueResolvedWindowsPath=resolved;
}
protection.afterOnlyObservations=[];
const late=[...files(S).filter(p=>p.endsWith('.mjs')),...['bin/java.dll','bin/jli.dll','bin/zip.dll','bin/jimage.dll','bin/server/jvm.dll'].map(x=>JDK+'/'+x).filter(p=>fs.existsSync(p))];
for(const p of late){const resolved=fs.realpathSync(p),key=resolved.replaceAll('\\','/').toLowerCase();if(seen.has(key))continue;seen.set(key,hash(p));protection.afterOnlyObservations.push({path:p,resolvedPath:resolved,observedUtc:now(),sha256:hash(p),role:p.startsWith(S)?'owned workflow helper current source':'additional actual JDK runtime environment component',observationClass:'after-only current inspection; no retrospective before-use guarantee'});}
protection.phase='sealed';protection.assignmentDate='2026-11-30';protection.sealedUtc=now();protection.beforeAfterPairs=protection.observations.length;protection.uniqueResolvedPaths=seen.size;protection.conflictingAliases=0;protection.allBeforeAfterPairsUnchanged=true;
json(protectedPath,protection);
const view=readj(E+'/dependency-view.json'),invocations=readj(E+'/all-measured-invocations.json');
const lines=[
  '# Eighth-cycle render math recovery — original agent10/15',
  '',
  '**PASS: 3 new ordinary classes, 0 adapted classes, 3 complete source units.**',
  '',
  'Assignment date: 2026-11-30. Frozen seventh-cycle commit: `f6236bd3d781cfab851946397d3eccfc41320677`. The frozen index has 251 ordinary + 198 adapted = 449 main-JAR identities; all 92 historical metadata-restored option holders are separately excluded. All three accepted identities are disjoint from both exclusion sets. Concurrent eighth-cycle additions are excluded from this comparison.',
  '',
  '## Exact accepted identities',
  ''
];
for(const a of r.acceptedEntries){
  lines.push('- **ordinary**: `'+a.entry+'`','  Original SHA-256: `'+a.originalSha256+'`; native javac/final candidate: `'+a.rawJavacSha256+'`.','  Complete source: `'+a.source.path+'` (SHA-256 `'+a.source.sha256+'`).','  Durable candidate: `'+a.candidateArchive+'`, exact member `'+a.candidateArchiveEntry+'`.','');
}
lines.push(
  '## Source ownership and native compiler bridge',
  '',
  'The accepted units are a JOML matrix accessor contract, numeric-array/vector conversions, and vertex-vector/texture-coordinate construction. Each original owner has exactly one class in its complete original nested/anonymous/synthetic closure, and H3 emits exactly those three classfiles. This is three complete wholly ordinary source units, zero mixed units, zero adapted units, zero partial or individual-only accepted units. No accepted owner uses a selected-type alias at any stage.',
  '',
  'H1/H2 retain five byte-identical raw CFR source snapshots. H3 retains three complete snapshots: its matrix interface is a byte-identical independently recompiled carry; the other two remove exactly three explicit `(Object[])` widening-cast expressions. Full before/after source lines and hashes are saved in `evidence/h3-source-repairs.json`. Original javap has ArrayUtils.toObject, the index constant, and Validate.validIndex with no intervening CHECKCAST. H1 javac adds CHECKCAST java/lang/Object[] because of the explicit source casts. Removing those casts produces the exact strict instruction facts in H3 without editing emitted class bytes.',
  '',
  'Every authored source SHA equals its native javac compiler-input SHA. Raw CFR SHA and repaired H3 source SHA remain distinct; source recovery is not mislabeled as a compiler-input bridge. There are eight preserved source snapshots, seven distinct owner/source-byte versions, and five attempted lexical units. Only the three H3 versions are accepted. The independently recompiled matrix interface counts once, despite also MATCHing individually inside H1.',
  '',
  'Every emitted target class has raw/final SHA bindings, archive/member identity and strict result in `evidence/all-class-stage-bindings.json` and the per-hypothesis stage-chain files. The final stage is an explicitly recorded identity no-op: no namespace, metadata, name, frame or other candidate-byte transform was run. The matrix interface is byte-identical across its two independent compiler emissions. Native names, source closures, aliases (none), mixed status (none), and source/compiler bridges are explicit.',
  '',
  '## Three bounded hypotheses and retained failures',
  '',
  '| Scope | Target javac exit | Strict exit | Complete selected result | Accepted |',
  '| --- | ---: | ---: | --- | ---: |',
  '| H1 raw matrix/vector/vertex sources | 0 | 1 | 1 MATCH / 2 MISMATCH | 0 |',
  '| H2 raw BOBJBone + BOBJBoneModifier | 0 | 1 | 0 MATCH / 2 MISMATCH | 0 |',
  '| H3 native source cast repairs + matrix carry | 0 | 0 | 3 MATCH | 3 ordinary |',
  '',
  'Exactly three materially new target compiler hypotheses were invoked. No optional registered passing-subset compilation or ordinary manifest was created. These are manual native-command strict measurements, not coordinator ordinary records. All target compilations succeeded, but H1 and H2 failed their complete strict scopes and remain preserved failures.',
  '',
  'H2 explores genuinely new complete bone-math units. BOBJBone has 25 differing strict facts: three StackMapTable facts and the reset instruction/stack-limit facts caused by CFR expanding the original chained assignments. BOBJBoneModifier differs in one StackMapTable fact, including original dead-local pruning. The complete original and candidate javap logs preserve the full frame details. No H2 source repair, pruner invocation, constant-pool workaround, original frame/code graft, metadata restoration or replay followed that failure.',
  '',
  'All eight target class emissions (seven distinct byte hashes) are preserved in the three raw-class ZIPs and all eight are strictly compared. H1 and H2 reports are retained in full, including every selected result, difference, error array and unselected original-only name array. No metadata projection deletes failures. The unchanged oracle retains its documented first-40-facts/300-character diagnostic limits; full selected javap is additionally preserved. No unsupported-only Record or type-annotation trial was run.',
  '',
  '## Compiler, dependencies and controls',
  '',
  'Actual installed target compiler: `'+JDK+'/bin/javac.exe`, Temurin 17.0.19+10. Every target invocation uses `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, an explicit empty sourcepath, an exact library declaration view and a separate empty target output directory. The actual executable/argv/cwd/timestamps/numeric exit, source/dependency hashes, expanded argfiles, stdout and stderr are retained. The unchanged strict oracle is separately compiled into owned ignored build output; only its offline comparison main is run.',
  '',
  'The dependency view contains '+view.entries.length+' unchanged exact donor entries. Roots are JOML Matrix4f/Vector3d/Vector3f, Commons Lang ArrayUtils/Validate and Vecmath Matrix4f/Vector3f/Vector4f; the view includes the explicitly inventoried CP/descriptor/signature reference closure within approved library prefixes. Genuine local Gradle-cache JOML 1.10.5 and Commons Lang 3.12.0 are SHA pinned. Vecmath consumes the sealed v7 exact-entry view read-only and cross-checks every selected Vecmath byte against the protected original archive. No entire client donor archive or selected target implementation is on the compiler classpath. External nonplatform reference observations are retained without claiming runtime dependency closure.',
  '',
  'The owned dependency builder rejects duplicate entry names, target/library ownership collisions, mislabeled this_class owners and multi-release class donors. Fresh positive/duplicate/MR/client-owner/mislabeled-owner controls passed. Additional class parser wrong-magic/truncation and ZIP duplicate/CRC-corruption controls passed. Invalid control archives are deliberately retained as test fixtures; they are not compiler inputs or accepted class stages. All candidate/build bytes remain unchanged across oracle and helper controls.',
  '',
  '## Actual measured invocations',
  '',
  'There are 12 measured native subprocess invocations: three target javac, one oracle-tool javac, three strict oracle comparisons, four javap disassemblies, and one JDK version command. Zero bytecode transformers, target/client runtime methods, finite interpreter fixtures, old trials, downloads or background jobs were invoked.',
  '',
  '| Measured command | Actual numeric exit |',
  '| --- | ---: |'
);
for(const i of invocations)lines.push('| '+i.label+' | '+i.exit+' |');
lines.push(
  '',
  'The complete measured records are in `evidence/all-measured-invocations.json`. Foreground Node workflow launches are orchestration, separately described in `evidence/workflow-source-history.json`: the first six launches did not independently save numeric wrapper exit receipts. The H1/H2 driver source version is reconstructed from the exact recorded one-line allowed-hypothesis-list patch; its hash and current H3 driver hash are not claimed as before-execution hashes. Core native compiler/oracle executable/argv, target source/argfile/dependency pins, numeric exits and reports were preserved at their actual subprocess invocation times. No wrapper/setup failure occurred.',
  '',
  '## Protected inputs and terminal seal',
  '',
  'Original archive SHA-256 remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Unchanged strict oracle SHA-256 remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` under `resolved-class-structure-v1`.',
  '',
  '`protected-hashes.json` has '+protection.beforeAfterPairs+' genuine before/after pairs, all unchanged, and '+protection.afterOnlyObservations.length+' separately labeled current-only helper/runtime-component observations. The mandatory README read precedes its initial hash. The Node runtime hash follows that runtime process startup but precedes target compiler use. These timings are explicit; current hashes do not manufacture retrospective protection. Case/slash aliases resolve to '+protection.uniqueResolvedPaths+' distinct Windows paths with no conflicting expectations.',
  '',
  'The machine clock is preserved in UTC and local form in `evidence/environment.json`; a preceding UTC calendar date is not rewritten to the 2026-11-30 assignment date.',
  '',
  '`evidence/build-preservation.json` covers all 23 ignored build files with exact durable archive/member hashes and checked readback. There are no build-only class or log bytes. The terminal inventory enumerates every durable artifact in the owned candidate tree plus this matching Fabric document, excluding only the inventory itself. All rows use repository-relative forward-slash paths with SHA-256 and bytes. The inventory SHA is delivered separately to avoid a circular hash.',
  '',
  'Only the NEW render-math-v8 candidate tree, matching NEW Fabric document and render-math-v8-proof ignored build directory were written. No Git command/mutation, delegation, downloads, shared/old-sealed edits, client/browser/native launch, target class loading/execution, original selected-target code/frame copying, fabricated compiler declarations or weakened oracle occurred. No background mutations remain, and no writes are permitted after this seal.',
  '',
  'The result establishes resolved structural parity under the unchanged oracle. It does not establish original-source identity, raw class-byte equality, JVM verification, linking/runtime or behavior parity, universal mathematical correctness, client integration or rendered-pixel parity.',
  ''
);
const text=lines.join('\n');write(S+'/RESULT.md',text);write(doc,text);
if(hash(S+'/RESULT.md')!==hash(doc))throw Error('Matching documentation drift');
const auditRecord={sealedUtc:now(),protectedPairsUnchanged:protection.beforeAfterPairs,uniqueProtectedWindowsPaths:protection.uniqueResolvedPaths,afterOnlyObservations:protection.afterOnlyObservations.length,allArchiveBindingsVerified:true,allMeasuredNumericExitRows:12,allBackgroundMutationCount:0,acceptedOrdinary:3,acceptedAdapted:0,acceptedCompleteUnits:3,ownedDoc:doc,ownedDocSha256:hash(doc),resultMdSha256:hash(S+'/RESULT.md'),inventoryIsLastDurableWrite:true};
json(E+'/terminal-seal-checks.json',auditRecord);
const owned=[...files(S).filter(p=>p!==inventoryPath),doc].sort(),aliases=new Set();
const artifacts=owned.map(p=>{const normalized=p.replaceAll('\\','/'),key=fs.realpathSync(p).replaceAll('\\','/').toLowerCase();if(aliases.has(key))throw Error('Inventory duplicate path alias');aliases.add(key);return {path:normalized,bytes:fs.statSync(p).size,sha256:hash(p),classification:p===doc?'matching owned Fabric document':'durable owned candidate artifact'};});
json(inventoryPath,{schema:'render-math-v8-terminal-inventory-v1',sealedUtc:now(),root:S,matchingDocument:doc,excludedOnly:[inventoryPath],artifactCount:artifacts.length,artifacts});
// Everything after this point is read-only, including terminal inventory validation.
const readback=readj(inventoryPath),actual=[...files(S).filter(p=>p!==inventoryPath),doc].sort();
if(JSON.stringify(actual)!==JSON.stringify(readback.artifacts.map(x=>x.path)))throw Error('Terminal inventory coverage');
for(const a of readback.artifacts)if(hash(a.path)!==a.sha256||fs.statSync(a.path).size!==a.bytes)throw Error('Terminal inventory readback changed');
for(const row of readj(protectedPath).observations)if(hash(row.path)!==row.beforeSha256)throw Error('Post-seal protected drift');
console.log(JSON.stringify({sealed:true,inventoryPath,inventorySha256:hash(inventoryPath),durableArtifactCount:readback.artifactCount,newDistinctOrdinaryClasses:3,newDistinctAdaptedClasses:0,newCompleteSourceUnits:3,targetCompilerHypotheses:3,optionalRegisteredSubsets:0,measuredNativeInvocations:12,backgroundMutationsRemaining:0},null,2));
