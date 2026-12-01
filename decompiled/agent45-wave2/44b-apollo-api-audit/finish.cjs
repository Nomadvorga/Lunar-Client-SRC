'use strict';
// Publish the root handoff without changing the sealed successful attempt.
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto');
const O=__dirname,R=path.resolve(O,'../../..'),B=path.join(R,'fabric-mod/build/agent45-wave2/44b-apollo-api-audit'),D=path.join(O,'attempt-03');
const {parse}=require('../../../fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs');
const {verifySeal}=require('../../../fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const abs=p=>path.resolve(R,p),rel=p=>path.relative(R,p).replaceAll('\\','/');
const read=p=>fs.readFileSync(abs(p)),json=p=>parse(read(p));
function need(v,m){if(!v)throw Error(m);}
function ref(p){p=abs(p);const b=read(p);return{path:rel(p),bytes:b.length,sha256:sha(b)};}
function check(r){const a=ref(r.path);need(a.sha256===r.sha256&&a.bytes===(r.bytes??r.length),'changed input '+r.path);return a;}
function walk(p){p=abs(p);const s=fs.lstatSync(p);need(!s.isSymbolicLink(),'symlink '+p);return s.isDirectory()?fs.readdirSync(p).flatMap(n=>walk(path.join(p,n))):[p];}
function write(n,v){const p=path.join(O,n);need(p.startsWith(O+path.sep)&&!p.startsWith(D+path.sep),'root addendum output only');fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'});}
function verify(){
  const s=verifySeal(R,rel(path.join(O,'inventory.json')),[rel(O),rel(B)]);
  const r=json(path.join(O,'result.json'));
  need(r.status==='QUALIFIED_PASS','root result status');
  need(r.entries.length===9&&r.closures.length===5,'root complete scope');
  check(r.detailedAttemptResult);check(r.detailedAttemptReport);check(r.detailedAttemptInventory);
  for(const f of json(path.join(D,'evidence/pre-native-input-pins.json')).inputs)check(f);
  for(const f of json(path.join(D,'evidence/protected-before.json')).files)check(f);
  const ledger='decompiled/roundtrip-candidates/coordinator-admissions-v10';
  need(fs.readdirSync(abs(ledger)).filter(n=>/^admissions-\d+\.json$/.test(n)).sort().at(-1)==='admissions-017.json','ledger freshness');
  check(r.currentLedgerAndReservations.admission);
  console.log(JSON.stringify({status:'PASS',readOnlyVerification:true,seal:s,recommendation:r.recommendation.status,
    rawCurrent:r.proofLayers.structuralEquality.rawCurrent,rawHistorical:r.proofLayers.structuralEquality.rawHistorical,
    adaptedCurrent:r.proofLayers.structuralEquality.adaptedCurrent,adaptedHistorical:r.proofLayers.structuralEquality.adaptedHistorical,
    byteAudits:r.proofLayers.structuralEquality.byteAudits,preparationFailures:r.preparationAttempts.filter(a=>a.status==='PREPARATION_FAILED_BEFORE_NATIVE_MEASUREMENTS').length,
    report:ref(path.join(O,'REPORT.md')),result:ref(path.join(O,'result.json')),inventory:ref(path.join(O,'inventory.json'))},null,2));
}
function finish(){
  for(const n of ['REPORT.md','result.json','inventory.json'])need(!fs.existsSync(path.join(O,n)),'fresh root handoff required '+n);
  const detailedSeal=verifySeal(R,rel(path.join(D,'inventory.json')),[rel(D),rel(path.join(B,'attempt-03'))]);
  const source=json(path.join(D,'result.json'));
  need(source.status==='PASS','successful detailed attempt');
  const pins=json(path.join(D,'evidence/pre-native-input-pins.json'));for(const f of pins.inputs)check(f);
  const before=json(path.join(D,'evidence/protected-before.json'));for(const f of before.files)check(f);
  const firstBefore=json(path.join(O,'evidence/protected-before.json'));for(const f of firstBefore.files)check(f);
  const ledger='decompiled/roundtrip-candidates/coordinator-admissions-v10';
  need(fs.readdirSync(abs(ledger)).filter(n=>/^admissions-\d+\.json$/.test(n)).sort().at(-1)==='admissions-017.json','latest admission remains 017');
  const failurePaths=[...walk(path.join(O,'evidence')),...walk(path.join(O,'attempt-02'))].filter(p=>/failure-prepare-\d+\.json$/.test(p));
  need(failurePaths.length===2,'two preserved preparation failures');
  const failures=failurePaths.map(p=>({receipt:ref(p),...json(p)})).sort((a,b)=>a.observedAt.localeCompare(b.observedAt));
  need(failures[0].message.includes('Inventory path outside explicit ownership'),'first preparation stopped on seal scope');
  need(failures[1].message.includes('ENOTDIR'),'second preparation stopped on walker file handling');
  const preparations=failures.map((f,i)=>({attempt:i+1,status:'PREPARATION_FAILED_BEFORE_NATIVE_MEASUREMENTS',reason:f.message,
    receipt:f.receipt,javaOrJavacInvocations:0,preservedScript:ref(i===0?path.join(O,'evidence/attempt-01-audit.cjs'):path.join(O,'attempt-02/evidence/attempt-02-audit.cjs'))}));
  preparations.push({attempt:3,status:'SUCCESSFULLY_MEASURED_AND_SEALED',inventory:ref(path.join(D,'inventory.json')),javaOrJavacInvocations:19});
  write('evidence/root-handoff-verification.json',{observedAt:new Date().toISOString(),detailedSeal,preNativePinsRechecked:pins.inputs.length,
    task43HistoricalPinsRevalidatedDuringPreparation:pins.task43InputPinsRevalidated,
    initialPreparationProtectedFilesRechecked:firstBefore.files.length,successfulAttemptProtectedFilesRechecked:before.files.length,
    rootFinalizer:ref(__filename),preparationAttempts:preparations,targetMeasurementsRepeated:false,sharedFilesWritten:false,
    reportWordingClarification:'Detailed report phrase Output paths alone is imprecise. Relocated paths include byte-identical source copies and Lombok, the empty sourcepath and outputs. All compiler options and argument order match the recorded historical profile. Detailed report remains sealed unchanged.'});
  const commands={wrapperCommands:[
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare',attempt:1,exit:1,nativeProcesses:0},
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare',attempt:2,exit:1,nativeProcesses:0},
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare',attempt:3,exit:0,nativeProcesses:0},
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs measure',attempt:3,exit:0,nativeProcesses:19},
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs finalize',attempt:3,exit:0,nativeProcesses:0},
    {command:'node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs',purpose:'root handoff and complete ownership seal'}],
    fullNativeReceipts:ref(path.join(D,'evidence/commands-actually-run.json')),readOnlyFinalVerification:'node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs --verify',
    orientation:'Dedicated local reads/grep and bounded Node stdin probes preceded preparation. Two script-copy operations preserved failed preparation versions. No native measurement repeated.'};
  write('evidence/wrapper-command-record.json',commands);
  const result={...source,schema:'task44b-independent-apollo-api-audit-root-v1',status:'QUALIFIED_PASS',completedAt:new Date().toISOString(),
    ownedScopes:[rel(O),rel(B)],detailedAttempt:'attempt-03',detailedAttemptResult:ref(path.join(D,'result.json')),
    detailedAttemptReport:ref(path.join(D,'REPORT.md')),detailedAttemptInventory:ref(path.join(D,'inventory.json')),
    preparationAttempts:preparations,currentLedgerAndReservations:{...source.currentLedgerAndReservations,rootHandoffRechecked:true},
    proofLayers:{...source.proofLayers,currentIntegrity:{...source.proofLayers.currentIntegrity,upstreamSeals:'attempt-03/evidence/upstream-seals.json'},
      provenance:{...source.proofLayers.provenance,report:'attempt-03/evidence/static-provenance.json'},
      structuralEquality:{...source.proofLayers.structuralEquality,report:'attempt-03/evidence/measurement-summary.json'}},
    evidence:{...source.evidence,report:rel(path.join(O,'REPORT.md')),inventory:rel(path.join(O,'inventory.json')),
      rootHandoffVerification:ref(path.join(O,'evidence/root-handoff-verification.json')),wrapperCommandRecord:ref(path.join(O,'evidence/wrapper-command-record.json'))},
    exactChangedFiles:'Root inventory.json enumerates every new file in both exclusive 44b output scopes except the inventory itself, including both failed preparations, all successful evidence, and this root handoff.',
    documentationClarifications:['No Task43 README exists at the root or in attempt-02; its required result/report and both repository README guidance files were read.',
      'All compiler flags and argument order match historical H1. Relocated input/output paths include source copies, identical Lombok supplier, empty sourcepath and output directory.'],
    successfulAttemptSeal:detailedSeal,rootInventoryExcludesOnly:rel(path.join(O,'inventory.json'))};
  write('result.json',result);
  let report=read(path.join(D,'REPORT.md')).toString('utf8');
  report=report.replace('**PASS. Recommend coordinator admission','**QUALIFIED PASS. Recommend coordinator admission')
    .replace("The complete new evidence is sealed by this package's inventory.json.","The successful attempt is sealed by attempt-03/inventory.json; the root inventory.json covers both authorized 44b trees, including preparation failures and this complete handoff.")
    .replace('Output paths alone were relocated to the exclusive 44b trees.','Paths to byte-identical source copies and the Lombok supplier, the empty sourcepath, and output directories were relocated to the exclusive 44b trees. Compiler flags and argument order match the historical profile.')
    .replaceAll('evidence/static-provenance.json','attempt-03/evidence/static-provenance.json')
    .replaceAll('evidence/processes/','attempt-03/evidence/processes/')
    .replaceAll('evidence/commands-actually-run.json','attempt-03/evidence/commands-actually-run.json')
    .replace('retained under evidence/.','retained under attempt-03/evidence/.');
  report+='\n## Preparation history and root seal\n\n'+
    'Two failed preparations are retained. Attempt 01 stopped because the historical candidate inventory includes the shared documentation file fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v10.md, which was omitted from the explicit read-only seal scope. Attempt 02 stopped because the audit directory walker did not accept that file root. Both failures occurred before Java/javac execution. Their failure receipts, exact script versions and the initial protected-file snapshot remain in evidence/ and attempt-02/evidence/. No historical file was repaired or overwritten.\n\n'+
    'Attempt 03 corrected only this audit harness, then completed the sole target compiler invocation and all 19 Java/javac tool processes. Its pinned script, measurements, receipts, raw 5/4 failures, adapted 9/0 results, byte audits, sources, tool copies and both output stages remain sealed. This root report clarifies the relocated-path wording in the unchanged sealed detailed report.\n\n'+
    'The root result.json carries the explicit recommendation, separate integrity/provenance/structure/runtime layers, full per-entry hashes, exact owner closures and all qualifications. The root inventory.json covers every file in both exclusive 44b scopes except itself, including its nested attempt inventory. No pre-existing file in these scopes was overwritten, and no file outside them was written.\n\n'+
    'Root publication: `node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs`. Final read-only verification: `node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs --verify`. This root wrapper adds no target compiler, verifier, adapter or class execution.\n';
  write('REPORT.md',report);
  const files=[...walk(O),...walk(B)].map(ref).sort((a,b)=>a.path.localeCompare(b.path));
  const inventory={schema:'terminal-owned-files-sha256-v1',scope:'44b-apollo-api-audit-complete-handoff',sealedAt:new Date().toISOString(),
    covers:[rel(O),rel(B)],excludes:[rel(path.join(O,'inventory.json'))],fileCount:files.length,totalBytes:files.reduce((n,f)=>n+f.bytes,0),backgroundWrites:false,files};
  write('inventory.json',inventory);
  verify();
}
if(process.argv[2]==='--verify')verify();else finish();
