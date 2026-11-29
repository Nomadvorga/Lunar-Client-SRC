'use strict';
const fs = require('fs'), path = require('path'), crypto = require('crypto');
const {zipRead} = require('../apollo-contracts-v6/proof.cjs');
const ROOT = path.resolve(__dirname, '../../..'), OWN = __dirname;
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const hash = p => sha(fs.readFileSync(p));
const rel = p => path.relative(ROOT,p).replaceAll('\\','/');
const json = p => JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const write = (name,obj) => fs.writeFileSync(path.join(OWN,name),JSON.stringify(obj,null,2)+'\n');
if (fs.existsSync(path.join(OWN,'accepted-entries.json'))) throw Error('Review already complete');
const startedAtUtc = new Date().toISOString();
const screenPath = path.join(OWN,'evidence/screening.json');
const screen = json(screenPath);
const coordPin = json(path.join(OWN,'evidence/coordination-before.json'));
const coordPath = path.join(ROOT,coordPin.path);
if (hash(coordPath) !== coordPin.sha256) throw Error('Coordination receipt drift');
const launch = json(coordPath);
if (launch.session_count !== 15 || launch.agents[0].scope !== 'apollo-api-v8') throw Error('Scope receipt differs');
const decisions = new Map([
  ['com/lunarclient/apollo/ApolloConfig.java',{status:'OUTSIDE_CONTRACT_SCOPE_CONFIG_RUNTIME',reason:'Final concrete configuration-loader/cache implementation, with Configurate YAML load/save/reset and common serializer dependencies. No API value or builder closure; leave runtime/configuration workstreams to their owners.',basis:{sourceMethods:['compute','get','configs','node','save','reset'],newDependencySearch:false}}],
  ['com/lunarclient/apollo/ApolloManager.java',{status:'OUTSIDE_CONTRACT_SCOPE_BOOTSTRAP_RUNTIME',reason:'Concrete bootstrap/configuration manager instantiates runtime services and module/player/world managers, registers options, and loads/saves configuration. No API value or builder closure; leave runtime workstream to its owner.',basis:{sourceMethods:['bootstrap','registerOptions','loadConfiguration','saveConfiguration'],newDependencySearch:false}}],
  ['com/lunarclient/apollo/client/version/MinecraftVersion.java',{status:'NEIGHBOR_COMMON_VALUE_SAVED_FAILURE',reason:'Existing v1 failed enum comparison is a client-version common-value neighbor. Do not recompile or adapt a cross-assignment owner.',basis:{savedEvidence:'fabric-mod/docs/deobfuscation/roundtrip/apollo-public.md',savedBoundary:'Four StackMapTable differences in isAfter/isAfterInclusive/isBefore/isBeforeInclusive; no replay or new acceptance.'}}],
  ['com/lunarclient/apollo/recipients/ForwardingRecipients.java',{status:'NEIGHBOR_RUNTIME_SAVED_FAILURE',reason:'Existing v2 iteration-support failure is a runtime helper neighbor, outside the new complete API-contract/value-builder selection.',basis:{savedEvidence:'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v2.md',savedBoundary:'forEach(Consumer) StackMapTable mismatch; no replay or new acceptance.'}}],
  ['com/lunarclient/apollo/module/stopwatch/StopwatchModule.java',{status:'KNOWN_DEPRECATED_BOUNDARY_NO_RETRY',reason:'Existing v4 strict failure has javac Deprecated attributes absent from original on three legacy methods. No supported new source hypothesis; retain annotations and do not replay.',basis:{savedEvidence:'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v4.md',savedBoundary:'Three Deprecated attribute discrepancies on start/stop/reset overloads.'}}],
  ['com/lunarclient/apollo/player/AbstractApolloPlayer.java',{status:'KNOWN_DEPRECATED_BOUNDARY_NO_RETRY',reason:'Existing v6 strict failure has three added javac Deprecated attributes absent in original. No supported new source hypothesis; retain annotations and do not replay.',basis:{savedEvidence:'fabric-mod/docs/deobfuscation/roundtrip/apollo-contracts-v6.md',savedBoundary:'Three Deprecated attribute discrepancies.'}}],
]);
const pins = [...json(path.join(OWN,'evidence/initial-input-pins.json')).rows,...json(path.join(OWN,'evidence/supplemental-before-pins.json')).rows];
const pinMap = new Map(pins.map(r=>[path.resolve(r.resolvedPath).toLowerCase(),r]));
const archives = zipRead(path.join(OWN,'evidence/screened-sources.zip'));
const final = [];
for (const source of screen.sources) {
  const snapshot = archives.get(source.source);
  if (!snapshot || sha(snapshot) !== source.rawSha256) throw Error('Source archive binding differs');
  const decision = decisions.get(source.source);
  if (decision?.basis?.savedEvidence) {
    const p = path.join(ROOT,decision.basis.savedEvidence), pin = pinMap.get(path.resolve(p).toLowerCase());
    if (!pin || hash(p) !== pin.sha256) throw Error('Saved evidence pin drift');
    decision.basis.savedEvidenceSha256 = pin.sha256;
  }
  if (source.disposition === 'NOVEL_SUPPORTED_CLOSURE_REQUIRES_REVIEW' && !decision) throw Error('Unreviewed novel owner');
  if (source.disposition === 'SAVED_FAILURE_NO_MATERIAL_NEW_HYPOTHESIS' && !decision) throw Error('Unreviewed failure');
  final.push({source:source.source,rawPath:source.rawPath,rawSha256:source.rawSha256,sourceSnapshot:{archive:screen.sourceArchive.path,archiveSha256:screen.sourceArchive.sha256,entry:source.source,sha256:source.rawSha256},originalClasses:source.classes.map(c=>({entry:c.entry,sha256:c.sha256,major:c.major,baseline:c.baseline,unsupported:c.unsupported})),initialScreenDisposition:source.disposition,finalDisposition:decision?.status??source.disposition,reason:decision?.reason??(source.disposition==='FROZEN_BASELINE_EXCLUDED'?'Entire original owner closure already belongs to frozen v7 union.':source.disposition==='NEIGHBOR_RUNTIME_EXCLUDED'?'Runtime implementation/support neighbor excluded before selection.':'Complete original owner closure contains unsupported type-annotation metadata; no unsupported-only retry.'),basis:decision?.basis??null,compilerInputs:[],compilerEmissions:[],nativeStageOutputs:[],strictResults:[],acceptedEntries:[],completeAccepted:false,partialAccepted:false});
}
if (archives.size !== final.length) throw Error('Extra/missing source snapshot');
const count = property => {const out={};for(const s of final){const key=s[property];out[key]=(out[key]??0)+1;}return out;};
const classCounts={};
for(const s of final) classCounts[s.finalDisposition]=(classCounts[s.finalDisposition]??0)+s.originalClasses.length;
const summary={schema:'apollo-api-v8-bounded-nonmatch',date:'2026-11-30',result:'BOUNDED_NONMATCH_NO_SAFE_IN_SCOPE_HYPOTHESIS',scope:'original cycle-eight agent 1 of exactly 15',frozenBaseline:screen.frozenBaseline,screenedSourceUnits:final.length,screenedOriginalClasses:final.reduce((n,s)=>n+s.originalClasses.length,0),screenedNoRawOwners:screen.noRawOwners.length,sourceDispositionCounts:count('finalDisposition'),originalClassDispositionCounts:classCounts,newOrdinaryClasses:0,newAdaptedClasses:0,newDistinctClasses:0,newCompleteSourceUnits:0,newMixedSourceUnits:0,newPartialSourceUnits:0,newSelectedSourceUnits:0,targetCompilerHypothesesUsed:0,targetCompilerHypothesesAllowed:3,optionalRegisteredSubsetCompilesUsed:0,optionalRegisteredSubsetCompilesAllowed:1,targetCompilerInvocations:0,helperCompilerInvocations:0,oracleInvocations:0,transformations:0,noOpTransformStages:0,emittedClasses:0,failedTargetScopes:[],newStrictReports:[],acceptedEntries:[],genuineOrdinaryManifest:null,noRawSourceConclusion:'No unrepresented top-level original owner in this bounded screen; not a whole-repository statement.',ownershipReceipt:{path:coordPin.path,sha256:coordPin.sha256,assignment:launch.agents[0].assignment},sourceArchive:screen.sourceArchive,screening:{path:rel(screenPath),sha256:hash(screenPath)},noTargetCodeLoaded:true,noGitCommands:true,noDelegation:true,noDownloads:true,noBackgroundProcessesStarted:true,limitations:['Metadata enumeration and saved failures are not new compiler or strict-oracle results.','The unchanged strict oracle was pinned but not invoked. No MATCH or partial nested acceptance is claimed.','Raw source snapshots are inspection evidence, not accepted source/compiler closures. Compiler-input, emitted, native-stage and strict-result arrays are intentionally empty.','No dependency catalog/view construction, source repair, attribute removal, metadata/frame graft, bytecode modification or candidate adaptation was attempted.','JDK8/JDK21 tools and libraries were pinned prospectively but never executed. Pinning is not a JDK invocation or a historical before-execution guarantee.','Three accidental hash-only observations of concurrent Apollo files remain in the initial pin file; no substantive content was read, no trial used them, and no after-observation will be performed.','The cycle coordination README was fully read before its hash, as required by the launch instruction.','No whole-project/source-text/runtime/JVM/linkage/native/network/behavior or pixel parity conclusion.']};
write('evidence/source-dispositions.json',final);
write('accepted-entries.json',{schema:'apollo-api-v8-empty-acceptance',result:summary.result,ordinary:[],adapted:[],completeUnits:[],mixedUnits:[],partialUnits:[],counts:{ordinary:0,adapted:0,union:0,complete:0,mixed:0,partial:0},compilerInvocations:0,strictInvocations:0,qualification:'No candidate source was compiled or transformed; source inspection archives do not constitute source acceptance.'});
write('evidence/bounded-audit-report.json',summary);
const activePins=pins.filter(r=>/^decompiled\/roundtrip-candidates\/apollo-(common|runtime)-v8\//.test(r.path));
if (activePins.length!==3) throw Error('Unexpected accidental observation count; investigate without reopening active trees');
write('evidence/accidental-active-observations.json',{classification:'INITIAL_HASH_ONLY_OUT_OF_SCOPE_NOT_CONSUMED',initialFile:'decompiled/roundtrip-candidates/apollo-api-v8/evidence/initial-input-pins.json',cause:'Initial pin-inputs.ps1 globbed apollo-* without excluding concurrently created v8 trees. The broad-hash mistake is retained, not edited away.',observations:activePins,substantiveReads:0,targetUse:false,subsequentReads:false,afterHashes:null,correction:'Do not reopen these paths, exclude them from protected-input pair checks, keep initial observations separately classified. The original blanket role on these three initial rows was overly broad and is superseded by this classification.'});
write('evidence/review-readback.json',{schema:'apollo-api-v8-saved-evidence-readback',startedAtUtc,finishedAtUtc:new Date().toISOString(),result:'PASS',sourceArchiveExactEntries:true,sourceArchiveAll146BytesChecked:true,sourceShaBindingsChecked:final.length,originalClassBindings:summary.screenedOriginalClasses,novelSupportedOwnersReviewed:2,reviewedSavedBoundaries:4,unexpectedEligibleOwner:false,newStrictInvocation:false,newCompilerInvocation:false,helperSha256:hash(__filename),helperPinRole:'Current readback only; no pre-load self-pin is claimed.'});
console.log(JSON.stringify(summary,null,2));
