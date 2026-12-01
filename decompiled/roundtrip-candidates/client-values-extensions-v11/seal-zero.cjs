'use strict';
// Conservative zero-admission seal: no target is compiled or selected.
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'), own=path.relative(root,__dirname).replace(/\\/g,'/');
const doc='fabric-mod/docs/deobfuscation/roundtrip/CLIENT-VALUES-EXTENSIONS-V11.md';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const abs=p=>path.resolve(root,p), key=p=>abs(p).replace(/\\/g,'/').toLowerCase();
const rel=p=>path.relative(root,abs(p)).replace(/\\/g,'/');
const read=p=>fs.readFileSync(abs(p));
const json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const now=()=>new Date().toISOString();
fs.mkdirSync(path.join(__dirname,'evidence'),{recursive:true});
fs.mkdirSync(path.dirname(abs(doc)),{recursive:true});
for(const p of [own+'/result.json',own+'/accepted-classes.json',own+'/protected-hashes.json',own+'/inventory.json',doc])assert(!fs.existsSync(abs(p)),'Refusing to overwrite '+p);

const readme='decompiled/roundtrip-candidates/cycle-v10-coordination/README.md';
const v10receipt='decompiled/roundtrip-candidates/cycle-v10-coordination/launch-receipt.json';
const v9readme='decompiled/roundtrip-candidates/cycle-v9-coordination/README.md';
const reservations='decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json';
const index='decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const v9ledger='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const v10ledger='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json';
const research='fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md';
const oldProposal='decompiled/roundtrip-candidates/client-values-v9/accepted-entries.json';
const oldResult='decompiled/roundtrip-candidates/client-values-v9/result.json';
const oldSelection='decompiled/roundtrip-candidates/client-values-v9/selection.json';
const oldSeal='decompiled/roundtrip-candidates/client-values-v9/inventory.json';
const controlPaths=[readme,v10receipt,v9readme,reservations,index,v9ledger,research,oldProposal,oldResult,oldSelection,oldSeal];
const v9= json(v9ledger), v10=json(v10ledger), reserve=json(reservations), classIndex=json(index);
assert.equal(classIndex.classes.length,502);
assert.equal(v9.current.union,598);
assert.deepEqual(v10.current,{ordinary:303,adapted:319,union:622});
assert.equal(reserve.confirmed_entries.length,453);
assert.equal(reserve.reserved_entries.length,621);
assert.equal(reserve.reserved_owners.length,429);
const coordinationEntries=fs.readdirSync(abs('decompiled/roundtrip-candidates/cycle-v10-coordination')).sort();
assert.deepEqual(coordinationEntries,['README.md','launch-receipt.json']);

// Build the append-only admitted identity union using only the published index and ledger references.
const admitted=new Set(classIndex.classes.map(c=>c.entry));
const ledgerRefs=[];
for(const c of v9.contributions){const a=json(c.path);ledgerRefs.push({path:c.path,sha256:sha(read(c.path)),bytes:read(c.path).length,scope:c.scope});for(const x of (a.classes||a.accepted||[]))assert(!admitted.has(x.entry),'v9 duplicate against index/prior '+x.entry),admitted.add(x.entry);}
for(let n=1;n<=8;n++){
 const lp=`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(n).padStart(3,'0')}.json`;
 const l=json(lp);controlPaths.push(lp);
 if(!l.contribution)continue;
 const a=json(l.contribution.path);ledgerRefs.push({path:l.contribution.path,sha256:sha(read(l.contribution.path)),bytes:read(l.contribution.path).length,scope:l.contribution.scope});
 for(const x of (a.classes||a.accepted||[]))assert(!admitted.has(x.entry),'v10 duplicate against earlier admissions '+x.entry),admitted.add(x.entry);
}
assert.equal(admitted.size,622,'append-only class identity union matches current ledger');
const v10ResPath='decompiled/roundtrip-candidates/cycle-v10-coordination/reserved-inputs.json';
const v10ReservationPublished=coordinationEntries.includes('reserved-inputs.json');
assert.equal(v10ReservationPublished,false);

// Read-only source inventory of the immutable original raw utility directory; do not enter peer work trees.
const rawRoot='decompiled/render-complete/raw/com/moonsworth/lunar/client/util';
function walkFiles(p){return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>{assert(!e.isSymbolicLink(),'raw survey symlink '+rel(p+'/'+e.name));return e.isDirectory()?walkFiles(p+'/'+e.name):[p+'/'+e.name];});}
const rawFiles=walkFiles(rawRoot).filter(p=>p.toLowerCase().endsWith('.java')).sort();
const observations=new Map();
function observe(p,role){const b=read(p),k=key(p),prior=observations.get(k);if(prior){prior.roles.push(role);return;}observations.set(k,{path:rel(p),sha256:sha(b),bytes:b.length,roles:[role],observedAt:now(),timing:'late-after-first-read; current byte observation only; not a prospective pin'});}
for(const p of controlPaths)observe(p,'coordination/index/admission/prior-domain input');
for(const r of ledgerRefs)observe(r.path,'published append-only accepted contribution referenced by current ledger');
for(const p of rawFiles)observe(p,'read-only immutable raw utility source pool inventory; no source selected for compilation');

const reservedExact=new Set(reserve.reserved_entries.map(x=>typeof x==='string'?x:x.entry).filter(Boolean));
const reservedOwners=new Set(reserve.reserved_owners);
const result={
 schema:'client-values-extensions-v11-zero-result-v1',scope:'client-values-extensions-v11',date:'2026-11-30',
 status:'BLOCKED_ZERO_ADMISSIONS_NO_SAFE_DISJOINT_TARGET',
 baseline:{ordinary:303,adapted:319,union:622,source:'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json',wholeClientReadiness:'UNKNOWN'},
 admittedIdentityAudit:{indexClasses:classIndex.classes.length,v9AdmissionsCurrent:v9.current.union,v10AppendCurrent:v10.current.union,independentlyJoinedUnion:admitted.size,appendContributionManifests:ledgerRefs},
 v9Reservations:{confirmedEntries:reserve.confirmed_entries.length,reservedEntries:reserve.reserved_entries.length,reservedOwners:reserve.reserved_owners.length,latestPublishedPath:reservations,identitySetEntries:reservedExact.size,ownerSetEntries:reservedOwners.size},
 v10ReservationState:{coordinationDirectory:'decompiled/roundtrip-candidates/cycle-v10-coordination',observedEntries:coordinationEntries,exactOwnerReservationManifest:v10ResPath,published:v10ReservationPublished,activePeerTreesInspected:false},
 requestedDomainDecision:{scopeOverlap:'The v10 coordination assigns client-values-v10 to util/value helpers under com/moonsworth/lunar/client/util.',safeDisjointTargetCertified:false,reason:'A new client/value/utility singleton in the overlapping utility domain cannot be certified outside the active v10 assignment without its exact reservation set or inspection of the active peer tree. The published v10 coordination directory has no reservation manifest. Peer inspection is prohibited; no source is selected.'},
 survey:{sourceRoot:rawRoot,javaFilesReadOnlyInventoried:rawFiles.length,acceptedOrReservedCandidatesSelected:0,selectedSources:[],compilerInputs:[],targetOwnerClosure:[],sourcePoolTreatment:'The immutable original raw utility source tree only was surveyed. No v10/v11 active candidate directory was enumerated or read.'},
 counts:{ordinary:0,adapted:0,union:0,completeSourceUnits:0,targetCompilerInvocations:0,oracleInvocations:0,transformInvocations:0,nativeInvocations:0,failedCompilerInvocations:0,blockedOwners:0},
 nativeResults:{invocations:[],compilerReceipts:[],strictReports:[],emissionArchives:[],reason:'No target process was launched because disjoint ownership could not be established. No native failure is claimed.'},
 acceptedClassesPath:own+'/accepted-classes.json',limitations:[
  'No target source/compiler input, compiler receipt, emitted archive or strict report exists because no safe source was selected.',
  'Zero is a scope/ownership blocker, not a claim that the original utility source pool contains no compilable singleton.',
  'The v10 coordinator ledger is current through admissions-008 (622 identities), while the v10 campaign README lists an overlapping client-values-v10 utility assignment. No active peer tree was opened.',
  'The current v9 reservation manifest contains historical confirmed/reserved entries; reservations are not acceptance. The v10 coordination folder publishes no exact owner reservation manifest.',
  'Input hashes below were recorded after earlier reads/source survey; they are current integrity observations, not historical first-use timing proofs.',
  'Whole-client readiness, full-client compilation, original Java text identity, JVM verification, runtime/dependency/resource/behavior/native/pixel equivalence remain UNKNOWN or unproven.'
 ],safety:{gitOperations:0,delegations:0,downloads:0,targetClassExecutions:0,targetNativeLoads:0,activePeerTreesInspected:0,sharedToolEdits:0,compilerOracleTransformReplays:0,remainingBackgroundWrites:0}
};
const accepted={schema:'client-values-extensions-v11-accepted-classes-v1',scope:'client-values-extensions-v11',status:'ZERO_ADMISSIONS_BLOCKED_NO_SAFE_DISJOINT_TARGET',baseline:result.baseline,ordinary:0,adapted:0,union:0,completeSourceUnits:0,classes:[],sourceUnits:[],reason:result.requestedDomainDecision.reason};
const sourceSurvey={schema:'client-values-extensions-v11-read-only-source-survey-v1',root:rawRoot,javaSourceFiles:rawFiles.map(p=>({path:rel(p),sha256:sha(read(p)),bytes:read(p).length})),count:rawFiles.length,selectionMade:false,compilerInputs:[],note:'Current hashes follow an earlier exploratory read and do not prove historical pin timing. All files are under the immutable original raw tree; no active candidate tree was inspected.'};
function put(p,v){fs.writeFileSync(abs(p),typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'});}
const markdown=`# Client values extensions v11 — zero-admission handoff\n\n**Outcome: zero ordinary, zero adapted, zero source units.** No target was selected, so there was no target compilation, transformation, strict verifier run, or emitted class archive. This is a disjoint-ownership blocker, not a finding that the raw source pool has no compilable classes.\n\n## Coordination and baseline\n\nThe latest published campaign README is \`${readme}\`. It assigns \`client-values-v10\` to value/helper sources under \`com/moonsworth/lunar/client/util\`; the requested client/value/utility domain overlaps that active assignment. The current append-only ledger is \`${v10ledger}\` at **622 identities (303 ordinary, 319 adapted)**. The v8 class index plus v9 and v10 contribution manifests independently join to the same 622 identities.\n\nThe latest published reservation data remains \`${reservations}\`. The v10 coordination directory contains only \`${coordinationEntries.join('\`, \`')}\` and has no exact-owner reservation manifest. To certify a new utility singleton as outside the active v10 selection would require inspecting the active peer tree, which is prohibited. No source was selected and no claim is made that all utility units are intrinsically blocked.\n\n## Source survey and native work\n\nA read-only inventory covered ${rawFiles.length} Java files in the immutable \`${rawRoot}\` source tree. It did not read any active candidate tree. Exact post-read source hashes and timing qualifications are in \`protected-hashes.json\`; paths and per-file digests are in \`evidence/source-pool-index.json\`. There are no source/compiler inputs or expected/emitted closures because the safe candidate set is empty.\n\nNative compiler/oracle/transform invocations: **0**. No failure is claimed. No target class was executed, no downloads, Git operations, delegation, shared-tool edits, or shared evidence changes occurred.\n\n## Files and validation\n\n- \`accepted-classes.json\`: explicit empty result and reason.\n- \`result.json\`: structured zero-admission result and current ledger joins.\n- \`protected-hashes.json\`: current post-read hashes, with late-timing qualifications.\n- \`inventory.json\`: terminal inventory including this document, excluding itself.\n\nValidate without launching native tools:\n\n\`node decompiled/roundtrip-candidates/client-values-extensions-v11/validate.cjs\`\n\nWhole-client readiness remains UNKNOWN. Structural matching in prior work does not establish full build, original source-text identity, JVM verification, runtime/dependency/resource or behavior/native/pixel equivalence.\n`;
put(own+'/accepted-classes.json',accepted);
put(own+'/evidence/scope-audit.json',{schema:'client-values-extensions-v11-scope-audit-v1',cycleV10Readme:{path:readme,sha256:sha(read(readme)),bytes:read(readme).length},v10PublishedCoordinationEntries:coordinationEntries,v10ReservationManifest:{path:v10ResPath,published:v10ReservationPublished},v9Reservations:{path:reservations,sha256:sha(read(reservations)),confirmedEntries:reserve.confirmed_entries.length,reservedEntries:reserve.reserved_entries.length,reservedOwners:reserve.reserved_owners.length},v8Index:{path:index,sha256:sha(read(index)),identities:classIndex.classes.length},v9Admissions:{path:v9ledger,sha256:sha(read(v9ledger)),current:v9.current},v10Admissions:{path:v10ledger,sha256:sha(read(v10ledger)),current:v10.current},appendOnlyJoinedIdentities:admitted.size,contributionManifests:ledgerRefs,blockedReason:result.requestedDomainDecision.reason,activePeerTreesInspected:false});
put(own+'/evidence/source-pool-index.json',sourceSurvey);
put(own+'/result.json',result);
put(doc,markdown);
const protectedFiles=[...observations.values()].map(x=>({...x,terminalSha256:sha(read(x.path)),terminalBytes:read(x.path).length,unchangedAtSeal:true}));
assert(protectedFiles.every(x=>x.sha256===x.terminalSha256&&x.bytes===x.terminalBytes),'Observed input changed during seal');
put(own+'/protected-hashes.json',{schema:'client-values-extensions-v11-current-input-hashes-v1',observationTiming:'All records are late/current post-read observations, not historical pre-use proofs.',observationCount:protectedFiles.length,uniqueResolvedPaths:protectedFiles.length,rawUtilityJavaSourceCount:rawFiles.length,allObservedInputsUnchangedAtSeal:true,files:protectedFiles,unavailableOrAbsent:[{path:v10ResPath,status:'not present in cycle-v10-coordination directory listing',noBytesToHash:true}],activePeerTreesInspected:false});
function walkOwned(p){return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>{assert(!e.isSymbolicLink(),'owned symlink '+p+'/'+e.name);return e.isDirectory()?walkOwned(p+'/'+e.name):[p+'/'+e.name];});}
const ownedFiles=walkOwned(own).map(p=>({path:p,sha256:sha(read(p)),bytes:read(p).length}));
ownedFiles.push({path:doc,sha256:sha(read(doc)),bytes:read(doc).length});
put(own+'/inventory.json',{schema:'client-values-extensions-v11-terminal-inventory-v1',scope:'client-values-extensions-v11',createdAt:now(),fileCount:ownedFiles.length,totalBytes:ownedFiles.reduce((n,x)=>n+x.bytes,0),includesMatchingDocument:true,selfExcludedOnly:true,remainingBackgroundWrites:0,files:ownedFiles});
console.log(JSON.stringify({status:result.status,baseline:admitted.size,ordinary:0,adapted:0,sourceUnits:0,sourceSurveyFiles:rawFiles.length,protectionObservations:protectedFiles.length,inventorySha256:sha(read(own+'/inventory.json'))}));
