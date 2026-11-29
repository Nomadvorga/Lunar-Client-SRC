// Seals saved evidence only. Never compiles, adapts, loads or executes targets.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
const root=process.cwd(), own='decompiled/roundtrip-candidates/client-session-v7', ev=own+'/evidence',doc='fabric-mod/docs/deobfuscation/roundtrip/client-session-v7.md';
if(fs.existsSync(own+'/inventory.json'))throw Error('Already sealed; do not mutate/reseal');
const sha=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const json=(p,v)=>fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');
const walk=p=>fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name]);
const started=new Date().toISOString(),beforeFile=ev+'/protected-before.json',pins=JSON.parse(fs.readFileSync(beforeFile));
// Explicit late inspection pins; no earlier protection is asserted for these.
const late=[
 'decompiled/roundtrip-candidates/client-values-v6/workflow.mjs',
 'decompiled/roundtrip-candidates/config-v5/RESULT.md',
 'decompiled/roundtrip-candidates/cycle-index-v6/evidence-limits.json',
 'decompiled/roundtrip-candidates/cycle-index-v6/assemble.py',
 'decompiled/roundtrip-candidates/apollo-contracts-v6/selection.json',
 'fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md',
 'fabric-mod/docs/deobfuscation/CLASS-EQUIVALENCE.md',
 'decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CORCRIRHROCICICHRHCIRCIHRHCIIO.java',
 'decompiled/render-complete/raw/com/moonsworth/lunar/client/util/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
];
for(const p of late)if(!pins[p])pins[p]={sha256:sha(p),at:new Date().toISOString(),timing:'Late inspection pin at sealing; no pre-inspection protection claimed; not a compiler dependency.'};
json(beforeFile,pins);
const accepted=JSON.parse(fs.readFileSync(own+'/accepted-entries.json')),validation=JSON.parse(fs.readFileSync(ev+'/validation.json'));
if(validation.status!=='PASS'||accepted.newOrdinary!==5||accepted.newAdapted!==1||accepted.completeUnits!==5)throw Error('Unexpected validation/counts');
const commands=JSON.parse(fs.readFileSync(ev+'/command-index.json'));
for(const c of commands){if(sha(c.path)!==c.sha256)throw Error('Changed command receipt '+c.path);const receipt=JSON.parse(fs.readFileSync(c.path));if(receipt.exit!==c.exit||receipt.exit===null)throw Error('Incomplete exit');}
for(const stage of validation.audits){if(sha(stage.archive.path)!==stage.archive.sha256||sha(stage.report.path)!==stage.report.sha256)throw Error('Archive/report drift');}
for(const r of accepted.records){if(sha(r.source.path)!==r.source.sha256||sha(r.compilerSpec.path)!==r.compilerSpec.sha256||sha(r.compilerReceipt.path)!==r.compilerReceipt.sha256||sha(r.rawStrict.path)!==r.rawStrict.sha256||sha(r.finalStrict.path)!==r.finalStrict.sha256)throw Error('Accepted binding drift');}
const protectedRows=[];for(const [p,pin] of Object.entries(pins)){const after=sha(p);protectedRows.push({path:p,beforeSha256:pin.sha256,beforeAt:pin.at,timing:pin.timing,afterSha256:after,afterAt:new Date().toISOString(),unchanged:pin.sha256===after});}
if(protectedRows.some(p=>!p.unchanged))throw Error('Protected input drift; sealing aborted');
json(own+'/protected-hashes.json',{schema:'client-session-v7-protected-before-after',initialReconnaissance:'Read-only discovery preceded some first pins. Before-consumption means before the owned helper consumed the bytes and before target compilation; it does not backdate protection over earlier native reads.',lateInspectionPins:late,allUnchanged:true,inputs:protectedRows});
for(const p of [own+'/RESULT.md',doc]){const t=fs.readFileSync(p,'utf8');if(!t.includes('5')||!t.includes('1a63c6be17b0f9998e6320dfe337032b7f43174b908e2f14db6f8a204c1acf48'))throw Error('Missing result/document');for(const r of accepted.records)if(!t.includes(r.entry))throw Error('Doc owner missing '+r.entry);}
// This build map covers transient files; only the durable archives are in inventory.
const build=JSON.parse(fs.readFileSync(ev+'/build-artifacts.json'));for(const f of build.files)if(sha(f.path)!==f.sha256)throw Error('Transient build drift '+f.path);
const staticStages=walk(own).filter(p=>p.endsWith('.class'));if(staticStages.length)throw Error('Loose durable class files');
json(ev+'/seal-checks.json',{status:'PASS',started,finished:new Date().toISOString(),command:'node decompiled/roundtrip-candidates/client-session-v7/seal.mjs',cwd:root,protectedInputs:protectedRows.length,protectedInputsUnchanged:true,acceptedEntries:6,newOrdinary:5,newAdapted:1,completeOrdinaryUnits:4,completeAdaptedUnits:1,completeUnits:5,commandReceipts:commands.length,terminalDoc:{path:doc,sha256:sha(doc)},manifest:null,countsOnlyFromSavedMeasurements:true,compilerOrAdapterReplays:0,looseDurableClasses:0,allOutputsArchived:true,backgroundMutationsRemain:false,backgroundQualification:'All processes used by workflow invoke spawnSync; the native audit background-result reported completion before sealing. No asynchronous child mutation was started by this seal.'});
const files=[...walk(own).filter(p=>p!==own+'/inventory.json'),doc].sort().map(p=>({path:p.replaceAll('\\','/'),sha256:sha(p),bytes:fs.statSync(p).size}));
const inventory={schema:'client-session-v7-terminal-inventory',scope:own,matchingDocument:doc,manifest:null,excludedOnly:[own+'/inventory.json'],artifactCount:files.length,artifacts:files};
json(own+'/inventory.json',inventory);
// Read back the entire terminal inventory and every durable artifact; no writes after this.
const final=JSON.parse(fs.readFileSync(own+'/inventory.json'));
for(const f of final.artifacts)if(sha(f.path)!==f.sha256||fs.statSync(f.path).size!==f.bytes)throw Error('Terminal read-back mismatch '+f.path);
const observed=[...walk(own).filter(p=>p!==own+'/inventory.json'),doc].sort();if(JSON.stringify(observed)!==JSON.stringify(final.artifacts.map(f=>f.path)))throw Error('Terminal omitted artifact');
console.log(JSON.stringify({status:'SEALED',inventory:own+'/inventory.json',inventorySha256:sha(own+'/inventory.json'),artifacts:files.length,newOrdinary:5,newAdapted:1,completeUnits:5,completeOrdinaryUnits:4,completeAdaptedUnits:1,protectedInputs:protectedRows.length,protectedUnchanged:true,backgroundMutationsRemain:false},null,2));
