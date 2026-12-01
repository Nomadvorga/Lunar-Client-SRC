'use strict';
const {fs,path,own,build,targets,rel,pin,json,write,save,files} = require('./lib.cjs');
const evidence=name=>path.join(own,'evidence',name);
const selection=json(evidence('admission-selection.json'));
const final=json(evidence('pruned-strict-summary.json'));
const strict=json(evidence('pruned-strict-full.json'));
const closure=json(evidence('original-source-closure.json'));
const contracts=json(evidence('bytecode-contracts.json'));
const supplier=json(evidence('supplier-order.json'));
const pruning=json(evidence('pruning.json'));
const independence=json(evidence('independent-frame-preservation.json'));
const preservation=json(evidence('frame-preservation-strict-summary.json'));
const plain=json(evidence('plain-emission.json'));
const hidden=json(evidence('hidden-emission.json'));
const repaired=json(evidence('repaired-emission.json'));
const emitted=json(evidence('pruned-emission.json'));
const repairs=json(evidence('source-repairs.json'));
const adapter=json(evidence('adapter-inputs-before.json'));
const pins=[...json(evidence('inputs-before.json')),adapter.source,...adapter.dependencies,adapter.jdk,...adapter.inputClasses];
const unique=new Map(pins.map(r=>[r.path,r]));
const after=[...unique.values()].map(before=>({before,after:pin(before.path)}));
const changes=after.filter(r=>r.before.sha256!==r.after.sha256||r.before.bytes!==r.after.bytes);
if(changes.length)throw Error('Recorded input drift');
if(final.exit!==0||strict.selected!==2||strict.matched!==2||strict.mismatched||strict.unresolved||strict.original_missing||strict.errors.length||!strict.selected_scope_matches)throw Error('Final strict gate');
if(!emitted.completeClosure||!repaired.completeClosure||closure.closure.some(c=>c.entries.length!==1)||selection.selections.some(s=>s.admitted)||supplier.registrations.length!==26)throw Error('Selection/closure gate');
if(independence.status!=='PASS'||!pruning.protected_inputs_unchanged||pruning.classes.some(c=>!c.idempotent||!c.only_stackmap_attribute_bytes_and_lengths_changed))throw Error('Preservation gate');
if(preservation.selected!==2||preservation.unresolved||preservation.results.some(r=>r.differences.some(d=>!d.fact.endsWith('/Code/StackMapTable'))))throw Error('Independent structural preservation gate');
save(evidence('input-preservation.json'),{status:'PASS',checked:after.length,changes,entries:after,limitation:'Checks the recorded inputs only. Concurrent worker edits elsewhere are outside this ownership and were neither reverted nor attributed.'});
const native=files(evidence('commands')).filter(p=>p.endsWith('.json'));
const wrappers=[
  {command:'python -',exit:1,note:'Windows Store alias; no Python code ran'},
  ...['accepted array schema','numeric classes / entries schema','ordinary-untouched-javac-output pipeline','missing historical config-v4/plain/manifest.json'].map(reason=>({command:'node decompiled/agent45-wave2/14-migration-recovery/inspect.cjs',exit:1,reason})),
  ...['prepare-evidence.cjs','compile.cjs plain','compile.cjs hidden','repair-sources.cjs','compile.cjs repaired','adapt.cjs','analyze.cjs'].map(s=>({command:'node decompiled/agent45-wave2/14-migration-recovery/'+s,exit:0})),
  {command:'node --check decompiled/agent45-wave2/14-migration-recovery/finalize.cjs',exit:1,note:'Initial finalizer template had incorrectly escaped backticks. No finalization code executed. Replaced the owned finalizer with a separate Markdown template before running it.'},
  {command:'node decompiled/agent45-wave2/14-migration-recovery/finalize.cjs',note:'Current finalization; all verification and preservation gates completed before this record'}
];
save(evidence('wrapper-commands.json'),{commands:wrappers,nativeReceipts:native.map(pin),note:'Every native subprocess has exact argv, cwd, times, numeric exit and complete stdout/stderr. Read/search tool calls remain in conversation history.'});
const proposed=targets.map(t=>{
  const row=strict.results.find(r=>r.entry===t.owner+'.class');
  const source=repairs.sources.find(r=>r.slot===t.slot);
  const contract=contracts.contracts.find(c=>c.slot===t.slot);
  return {slot:t.slot,entry:row.entry,owner:t.owner,pipeline:'adapted',alreadyAdmitted:false,coordinatorAdmissionPending:true,
    original:closure.closure.find(c=>c.slot===t.slot).entries[0],source:source.repaired,rawNavigationSource:source.raw,
    sourcePatch:pin(evidence('source-repairs.json')),rawCompiled:pin(path.join(own,'artifacts/repaired',row.entry)),candidate:pin(path.join(own,'artifacts/pruned',row.entry)),
    buildOutput:emitted.emitted.find(r=>r.entry===row.entry),strictResult:row,completeSourceOwnerClosure:[row.entry],
    methodIdentities:contract.methods.map(m=>({name:m.name,descriptor:m.descriptor})),supplierBinding:supplier.registrations[t.slot]};
});
const future=['REPORT.md','result.json','inventory.json'].map(n=>path.join(own,n));
const changedFiles=[...new Set([...files(own),...files(build),...future].map(rel))].sort();
const frameCount=pruning.classes.reduce((n,c)=>n+c.changed_frames,0);
const slotCount=pruning.classes.reduce((n,c)=>n+c.pruned_slots,0);
const result={
  schema:'agent45-wave2-migration-recovery-result-v1',task:14,date:'2026-12-01',status:'RECOVERED_ADAPTED_STRICT_MATCH_PENDING_COORDINATOR_ADMISSION',taskComplete:true,
  ownedPaths:[rel(own),rel(build)],changedFiles,
  selection:{ledger:selection.currentLedger,baseline:selection.totals,requestedSlots:[24,25],selectedSlots:[24,25],reason:'Both requested exact identities are absent from the independently reconstructed 663-identity admitted union. No fallback selection needed.'},
  originalJar:closure.originalArchive,dispatcher:{suppliers:26,evidence:pin(evidence('supplier-order.json'))},
  measurements:{
    plainCompile:{exit:plain.compileExit,errors:4,emitted:plain.actual.length},
    lookupFilteredRawCompile:{exit:hidden.compileExit,emitted:hidden.actual.length,strictMatched:0,strictMismatched:2},
    repairedCompile:{exit:repaired.compileExit,emitted:repaired.actual.length,strictMatched:0,strictMismatched:2,remainingDifferences:'Five StackMapTable facts only'},
    candidateOnlyAdaptation:{policy:pruning.policy,classes:2,changedFrames:frameCount,prunedLocalSlots:slotCount,idempotent:true},
    finalStrict:{exit:final.exit,selected:strict.selected,matched:strict.matched,mismatched:strict.mismatched,unresolved:strict.unresolved,originalMissing:strict.original_missing,errors:strict.errors,selectedScopeMatches:strict.selected_scope_matches,policy:strict.policy,report:pin(evidence('pruned-strict-full.json'))},
    completeSourceUnits:2,completeIdentities:2,nestedIdentitiesRequired:0,newOrdinaryProposed:0,newAdaptedProposed:2,sharedAdmissionsChanged:0,inputHashesUnchanged:after.length,nativeCommands:native.length,targetCompiles:3
  },candidates:proposed,
  evidence:Object.fromEntries(['source-repairs.json','bytecode-contracts.json','original-source-closure.json','commands/compile-repaired.json','repaired-compiler-inputs.json','pruning.json','independent-frame-preservation.json','frame-preservation-strict-full.json','input-preservation.json','wrapper-commands.json','config-candidate-review.json','preparation-recovery.json'].map(n=>[n,pin(evidence(n))])),
  caveats:[
    'Matches require lookup-only exclusion of two exact type/package collision identities during compilation and candidate-only StackMap local pruning; untouched ordinary javac compilation failed.',
    'Compiler classpath was the unchanged original JAR, with empty sourcepath and no stubs. This is not a standalone recovered dependency closure or a full-client build.',
    'Strict resolved-class structural equality is not original Java source-text identity, byte identity, runtime equivalence, JVM execution/verification or whole-client readiness.',
    'Historical config-v4/plain/manifest.json is absent. Its saved plain trial receipt and the existing adapted manifest were inspected; no old file was recreated or repaired.',
    'Admission reconstruction is pinned to admissions-016, not a live coordination lock. New candidates remain local and require independent coordinator review.'
  ],
  restrictions:{oldCandidatesMutated:false,sharedFilesEdited:false,sharedAdmissionsEdited:false,networkUsed:false,nestedAgents:false,targetClassesLoadedOrExecuted:false,clientExecuted:false,nativeLibrariesExecuted:false,gradleRuns:0,sourceTextIdentityProven:false,runtimeEquivalenceProven:false,fullJvmVerification:false,wholeClientReadiness:'UNKNOWN'},
  nextAction:'Coordinator independently inspect both complete source-owner records and pinned compiler, frame-preservation and strict evidence before considering +2 adapted admission; do not count ordinary recovery.'
};
save(path.join(own,'result.json'),result);
let report=fs.readFileSync(path.join(own,'REPORT.template.md'),'utf8');
for(const [key,value]of Object.entries({INPUT_COUNT:after.length,NATIVE_COUNT:native.length,STRICT_SHA256:pin(evidence('pruned-strict-full.json')).sha256}))report=report.replaceAll('@'+key+'@',String(value));
if(/@[A-Z_]+@/.test(report))throw Error('Unexpanded report marker');
write(path.join(own,'REPORT.md'),report);
const inventory={schema:'owned-migration-recovery-inventory-v1',ownedPaths:[rel(own),rel(build)],excludedSelf:rel(path.join(own,'inventory.json')),files:[...files(own),...files(build)].map(pin)};
save(path.join(own,'inventory.json'),inventory);
console.log(JSON.stringify({status:result.status,strict:result.measurements.finalStrict,proposedOrdinary:0,proposedAdapted:2,inputHashesUnchanged:after.length,files:inventory.files.length,report:pin(path.join(own,'REPORT.md')),result:pin(path.join(own,'result.json')),inventory:pin(path.join(own,'inventory.json'))},null,2));
