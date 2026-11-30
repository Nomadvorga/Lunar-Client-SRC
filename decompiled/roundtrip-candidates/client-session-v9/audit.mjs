import fs from 'node:fs';
import path from 'node:path';
import {root,scope,evidence,pin,save,label,sha,digest,files} from './workflow.mjs';
import {zipRead} from './classfiles.mjs';
const now=()=>new Date().toISOString();
const r=JSON.parse(fs.readFileSync(path.join(evidence,'representation-gate.json')));
const selected=r.selected;
const histories=['source-compiler-bindings.json','source-unit-closures.json','native-dispositions-and-failures.json','native-command-records.json'].map(n=>path.join(root,'decompiled/roundtrip-candidates/cycle-index-v7',n));
const holder=path.join(root,'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json');
pin([...histories,holder]);
const holderRows=JSON.parse(fs.readFileSync(holder)).results;
if(holderRows.length!==92)throw Error('Historical holder count drift');
const reservation=JSON.parse(fs.readFileSync(path.join(root,'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json')));
const checks=[];function check(name,ok,details=null){checks.push({name,passed:!!ok,details});if(!ok)throw Error(name);}
check('confirmed count is 453; baseline only',reservation.confirmed.union===453);
check('original archive pinned exact',JSON.parse(fs.readFileSync(path.join(evidence,'protected-before.json'))).find(p=>p.path==='lunar-original.jar').sha256==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
check('unchanged oracle pinned exact',JSON.parse(fs.readFileSync(path.join(evidence,'protected-before.json'))).find(p=>p.path==='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java').sha256==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
const history=histories.map(p=>{const text=fs.readFileSync(p,'utf8');return {path:label(p),sha256:sha(p),selectedHits:selected.map(s=>({entry:s.entry,found:text.includes(s.owner)}))};});
save(path.join(evidence,'history-no-replay.json'),{atUtc:now(),history,scope:'Frozen v7 metadata only; no active-peer scan; no compiler/oracle/transform job replay',qualification:'Absence in these historical indexes is not a complete global historical-search proof.'});
const originals=zipRead(path.join(root,r.originalArchive.archive));
check('three original static archive entries',originals.size===3);
const availability=[];
for(const s of selected){
 check(s.owner+' not reserved',!reservation.reserved_entries.includes(s.entry)&&!reservation.reserved_owners.includes(s.owner));
 check(s.owner+' not historical holder',!holderRows.some(h=>h.entry===s.entry));
 check(s.owner+' complete one-class closure',s.closure.length===1&&s.closure[0].entry===s.entry);
 check(s.owner+' original archive byte identity',digest(originals.get(s.entry)())===s.sha256);
 check(s.owner+' major 60',s.physicalMetadata.major===60&&s.physicalMetadata.minor===0);
 check(s.owner+' physical attributes exactly BootstrapMethods then InnerClasses',JSON.stringify(s.physicalMetadata.attributes.map(a=>a.name))==='["BootstrapMethods","InnerClasses"]');
 check(s.owner+' five full physical methods',s.physicalMetadata.methods.length===5);
 const text=fs.readFileSync(path.join(root,s.javap),'utf8');
 check(s.owner+' javap class identity/hash/Record superclass',text.includes(s.owner.replaceAll('/','.'))&&text.includes(s.sha256)&&text.includes('extends java.lang.Record'));
 check(s.owner+' original inspection exit zero',s.javapExit===0);
 for(const base of ['decompiled/render-complete/raw','decompiled/render-complete/readable','decompiled/original-full','decompiled/modern','decompiled/cfr-lenient']){const p=path.join(root,base,s.owner+'.java');availability.push({entry:s.entry,path:label(p),exists:fs.existsSync(p),observedAtUtc:now(),timingCategory:'after-only-path-availability; no contents read'});}
}
save(path.join(evidence,'source-availability.json'),{rows:availability,qualification:'These five exact source locations were checked, not the entire disk. No target source or actual compiler-input file was materialized or submitted.'});
const typePath=path.join(evidence,'compiler-source/jdk.compiler/com/sun/tools/javac/comp/TypeEnter.java');
const writerPath=path.join(evidence,'compiler-source/jdk.compiler/com/sun/tools/javac/jvm/ClassWriter.java');
const oraclePath=path.join(root,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const typeText=fs.readFileSync(typePath,'utf8'),writerText=fs.readFileSync(writerPath,'utf8'),oracleText=fs.readFileSync(oraclePath,'utf8');
check('installed compiler rejects explicit Record superclass',typeText.includes('if (supertype == syms.recordType) {\n                    log.error(tree, Errors.InvalidSupertypeRecord(supertype.tsym));'));
check('installed compiler writes Record attribute for records',writerText.includes('if (c.isRecord()) {\n            acount += writeRecordAttribute(c);')&&writerText.includes('int alenIdx = writeAttr(names.Record);'));
check('frozen oracle explicitly refuses Record attribute in own saved fixture assertion',oracleText.includes('"unsupported class attribute Record"'));
const excerpts=(p,a,b)=>({path:label(p),sha256:sha(p),firstLine:a,lastLine:b,text:fs.readFileSync(p,'utf8').split(/\r?\n/).slice(a-1,b).join('\n')});
save(path.join(evidence,'source-representation-witnesses.json'),{createdAtUtc:now(),compilerVersionQualification:'Pinned installed JDK 17.0.19 source and implementation identities; no claim identifying original major-60 compiler or proving all-compiler impossibility.',witnesses:[excerpts(typePath,680,701),excerpts(writerPath,846,860),excerpts(writerPath,1644,1656),excerpts(oraclePath,1143,1149)],conclusion:'STOP_SOURCE_REPRESENTATION for selected original record-shaped/no-Record-attribute owners. Explicit class extends Record is rejected by this installed compiler; legal record declarations emit Record metadata. Attribute stripping, code/frame grafting, oracle extension and compiler-version sweeps are not authorized. No candidate was generated, so there is no actual MISMATCH or UNRESOLVED row.'});
const pins=JSON.parse(fs.readFileSync(path.join(evidence,'protected-before.json')));
const sourceCopies=[];
for(const row of pins.filter(p=>p.path.startsWith('decompiled/render-complete/raw/'))){const dest=path.join(evidence,'recon-source-snapshots',row.path.slice('decompiled/render-complete/raw/'.length));fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(row.absolutePath,dest);check('reconnaissance snapshot '+row.path,sha(dest)===row.sha256);sourceCopies.push({input:row.path,sha256:row.sha256,snapshot:label(dest),disposition:'reconnaissance-only; not selected or compiled'});}
save(path.join(evidence,'recon-source-snapshots.json'),{sources:sourceCopies});
// Retain the exact first discover driver version that preceded its phase extension.
const current=fs.readFileSync(path.join(scope,'discover.mjs'),'utf8');
let first=current.replace("const phase=process.argv[2]||'first';\n",'');
const start=first.indexOf('const candidates='),end=first.indexOf('\nconst reservations=',start);
first=first.slice(0,start)+"const candidates=['HRIIORRRCCIIHRRIOHOHHIHROCIOHI','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'].map(p=>base+p);"+first.slice(end);
first=first.replace("phase==='first'?'candidate-reconnaissance.json':'candidate-reconnaissance-second.json'","'candidate-reconnaissance.json'");
fs.mkdirSync(path.join(evidence,'driver-versions'),{recursive:true});
fs.writeFileSync(path.join(evidence,'driver-versions/discover-first-reconstructed.mjs'),first);
save(path.join(evidence,'driver-versions/receipt.json'),{firstVersion:{path:label(path.join(evidence,'driver-versions/discover-first-reconstructed.mjs')),sha256:digest(Buffer.from(first)),qualification:'Exact byte reconstruction from the two recorded patch contents after execution, not a before-execution snapshot or hash.'},secondVersion:{path:label(path.join(scope,'discover.mjs')),sha256:sha(path.join(scope,'discover.mjs')),qualification:'Current actual second-execution driver; no further edit.'}});
const native=[];
for(const p of files(evidence).filter(p=>p.endsWith(path.sep+'command.json'))){const cmd=JSON.parse(fs.readFileSync(p));native.push({receipt:label(p),...cmd});check('native numeric exit '+label(p),cmd.numericExit===0);check('native stdout hash '+label(p),sha(path.join(path.dirname(p),'stdout.log'))===cmd.stdoutSha256);check('native stderr hash '+label(p),sha(path.join(path.dirname(p),'stderr.log'))===cmd.stderrSha256);}
check('exact native invocation count 3; all javap',native.length===3&&native.every(n=>n.executable.endsWith('/bin/javap.exe')));
save(path.join(evidence,'command-index.json'),{nativeInvocationCount:3,targetCompilerInvocations:0,supportCompilerInvocations:0,strictComparisons:0,adapterInvocations:0,fixtureInvocations:0,javapInvocations:3,native,argumentFiles:[],noTargetClassesLoadedOrExecuted:true});
save(path.join(evidence,'build-artifacts.json'),{buildPrefix:'fabric-mod/build/client-session-v9-',files:r.originalArchive.entries.map(e=>({buildPath:label(path.join(root,r.originalArchive.sourceDirectory,e.entry)),durableArchive:r.originalArchive.archive,entry:e.entry,sha256:e.sha256,bytes:e.bytes,classification:'original-static-inspection-copy; not an emitted candidate'})),emittedTargetClasses:[],emittedSupportClasses:[],everyOwnedWorkingClassArchived:true});
save(path.join(evidence,'validation.json'),{validatedAtUtc:now(),checks,passed:checks.length,failed:0,nativeInvocations:3,targetCompilations:0,oracleInvocations:0,adaptations:0,newOrdinary:0,newAdapted:0,newDistinctClasses:0,completeAcceptedUnits:0,mixedAcceptedUnits:0,partialAcceptedUnits:0,inspectedProfileOwners:3,originalStaticArchiveSha256:r.originalArchive.sha256,sourceVersionCountSubmittedToCompiler:0,successfulCompilerScopeCount:0,strictPassingScopeCount:0});
console.log(JSON.stringify({checksPassed:checks.length,nativeInvocations:3,targetCompilations:0,oracleInvocations:0,newAccepted:0,inspectedProfileOwners:3,allBuildClassesArchived:true}));
