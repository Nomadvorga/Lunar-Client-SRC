'use strict';
// Independent Task44b audit. Writes only the two explicitly owned 44b trees.
// Reuses unchanged repository parsers, verifier sources and frame tools.
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),cp=require('node:child_process');
const R=path.resolve(__dirname,'../../..'),O=path.join(__dirname,'attempt-03'),B=path.join(R,'fabric-mod/build/agent45-wave2/44b-apollo-api-audit/attempt-03');
const A='decompiled/agent45-wave2/43-apollo-api-repair',T=A+'/attempt-02',H='decompiled/roundtrip-candidates/apollo-api-v10';
const Q='decompiled/agent45-wave2/42-reservation-refresh/attempt-02',L='decompiled/roundtrip-candidates/coordinator-admissions-v10';
const P='com/lunarclient/apollo/module/cosmetic/options/',OWNERS=['BodyOptions','CloakOptions','CosmeticOptions','HatOptions','PetOptions'];
const J8='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot',J21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const {parse}=require('../../../fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs');
const {verifySeal}=require('../../../fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs');
const Z=require('../../roundtrip-candidates/events-payload-v10/binary.cjs');
const admissionRows=require('../../roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const abs=p=>path.resolve(R,p),rel=p=>path.relative(R,p).replaceAll('\\','/');
const read=p=>fs.readFileSync(abs(p)),json=p=>parse(read(p));
let assertions=0;
function need(v,m){assertions++;if(!v)throw Error(m);}
function same(a,b,m){need(JSON.stringify(a)===JSON.stringify(b),m);}
function seteq(a,b,m){same([...new Set(a)].sort(),[...new Set(b)].sort(),m);}
function ref(p){p=abs(p);const b=fs.readFileSync(p);return{path:rel(p),bytes:b.length,sha256:sha(b)};}
function checkRef(r){const v=ref(r.path);same(v.sha256,r.sha256,'hash '+r.path);if(r.bytes!==undefined)same(v.bytes,r.bytes,'length '+r.path);return v;}
function walk(d){d=abs(d);if(!fs.existsSync(d))return[];const st=fs.lstatSync(d);need(!st.isSymbolicLink(),'symlink '+d);if(st.isFile())return[d];need(st.isDirectory(),'regular file or directory '+d);return fs.readdirSync(d,{withFileTypes:true}).flatMap(e=>{const p=path.join(d,e.name);need(!fs.lstatSync(p).isSymbolicLink(),'symlink '+p);return e.isDirectory()?walk(p):[p];}).sort();}
function owned(p){p=abs(p);need(p.startsWith(O+path.sep)||p.startsWith(B+path.sep),'outside owned output '+p);return p;}
function write(p,v){p=owned(p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,Buffer.isBuffer(v)||typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'});}
function out(n,v){write(path.join(O,n),v);}
function fork(src,dst){const b=read(src);write(dst,b);same(sha(read(dst)),sha(b),'fork bytes '+dst);return{upstream:ref(src),copy:ref(dst)};}
function fileInventory(d){return walk(d).map(p=>{const b=read(p);return{entry:path.relative(abs(d),p).replaceAll('\\','/'),...ref(p),class_magic:b.length>=8&&b.readUInt32BE(0)===0xcafebabe,major:b.length>=8&&b.readUInt32BE(0)===0xcafebabe?b.readUInt16BE(6):null};});}
function classInventory(d,expected){const rows=fileInventory(d);seteq(rows.map(r=>r.entry),expected,'complete emitted class set '+d);same(rows.length,9,'nine emissions '+d);need(rows.every(r=>r.class_magic&&r.major===52),'actual major-52 bytes '+d);return rows;}
const protectedRoots=[A,'fabric-mod/build/agent45-wave2/43-apollo-api-repair',H,
  'decompiled/roundtrip-candidates/review-apollo-api-v10-independent','fabric-mod/build/apollo-api-v10',
  'decompiled/agent45-wave2/42-reservation-refresh',L,'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v10.md'];
function protection(){return protectedRoots.flatMap(walk).map(ref).sort((a,b)=>a.path.localeCompare(b.path));}
function latest(){return fs.readdirSync(abs(L)).filter(x=>/^admissions-\d+\.json$/.test(x)).sort().at(-1);}
function ledgerGate(expected){
  same(latest(),'admissions-017.json','current terminal admission must remain 017');
  const refreshed=json(Q+'/reserved-inputs-refreshed.json'),admitted=json(Q+'/admitted-identities.json'),a=json(L+'/admissions-017.json'),unresolved=json(Q+'/unresolved-cases.json');
  for(const p of json(Q+'/input-hashes.json').files)checkRef(p);
  checkRef(refreshed.admission_boundary);checkRef(a.previous);checkRef(a.contribution);
  same(a.previous.path,refreshed.admission_boundary.path,'017 links refreshed 016 boundary');
  same(a.previous.sha256,refreshed.admission_boundary.sha256,'017 predecessor matches refreshed boundary hash');
  same(admitted.classes.length,663,'Task42 complete 663 identity set');
  seteq(admitted.classes.map(r=>r.entry),refreshed.admitted_entries.map(r=>r.entry),'Task42 admitted identity sets agree');
  const classes=new Map();
  for(const c of admitted.classes){need(!classes.has(c.entry),'duplicate Task42 identity');classes.set(c.entry,c);}
  const add=admissionRows(json(a.contribution.path));same(add.length,4,'017 four entries');
  for(const c of add){need(!classes.has(c.entry),'017 previous collision');classes.set(c.entry,{...c,pipeline:c.pipeline||c.classification});}
  const totals={ordinary:[...classes.values()].filter(c=>c.pipeline==='ordinary').length,adapted:[...classes.values()].filter(c=>c.pipeline==='adapted').length,union:classes.size};
  same(totals,{ordinary:335,adapted:332,union:667},'current 667 classification set');same(a.current,totals,'017 current counters');
  same(expected.filter(e=>classes.has(e)),[],'candidate disjoint from current 667');
  const root=e=>e.replace(/\.class$/,'').split('$')[0],ownerSet=new Set([...classes.keys()].map(root));
  same([...new Set(expected.map(root))].filter(o=>ownerSet.has(o)),[],'whole-owner disjoint from current 667');
  const pending=refreshed.unadmitted_proposal_entries;
  seteq(pending.map(c=>c.entry),expected,'all nine pending reservations are this Apollo proposal');
  need(pending.every(c=>c.pipeline==='adapted'&&c.scopes.includes('apollo-api-v10')),'reservation classifications/scope');
  const ourRoots=[...new Set(expected.map(root))];
  need(ourRoots.every(o=>refreshed.reserved_source_owner_roots.includes(o)),'all five owners remain reserved');
  return{admission:ref(L+'/admissions-017.json'),previous:ref(a.previous.path),contribution:ref(a.contribution.path),
    task42Snapshot:ref(Q+'/reserved-inputs-refreshed.json'),task42Identities:ref(Q+'/admitted-identities.json'),
    task42InputPins:ref(Q+'/input-hashes.json'),task42PinsRehashed:json(Q+'/input-hashes.json').files.length,
    current:totals,refreshedSnapshotBoundary:663,appendedOrdinary:4,admittedIdentityOverlap:[],admittedOwnerOverlap:[],
    ownPendingReservationOverlap:expected,otherExplicitPendingReservationOverlap:[],reservedOwners:ourRoots,
    missingTerminalHandoffs:unresolved.missing_terminal_handoffs.map(c=>({scope:c.scope,case:c.case})),
    unfinishedAssignmentQualification:unresolved.qualification,
    reservationConsumed:false,reservationAuthority:'Coordinator only; Task42 pending reservations match this proposal and remain live.'};
}
function prepare(){
  need(!fs.existsSync(B),'fresh owned build tree required');
  const before=protection();out('evidence/protected-before.json',{observedAt:new Date().toISOString(),roots:protectedRoots,files:before});
  fs.mkdirSync(B,{recursive:true});for(const n of ['empty-sourcepath','temp'])fs.mkdirSync(path.join(B,n));
  const task43Seal=verifySeal(R,A+'/terminal-inventory.json',[A,'fabric-mod/build/agent45-wave2/43-apollo-api-repair']);
  const historicalSeal=verifySeal(R,H+'/inventory.json',[H,'fabric-mod/build/apollo-api-v10','fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v10.md']);
  out('evidence/upstream-seals.json',{task43:task43Seal,historicalCandidate:historicalSeal,qualification:'Current completeness/integrity only; does not retroactively validate malformed raw files as class bytes.'});
  const s=json(H+'/selection.json'),accepted=json(H+'/accepted-classes.json'),task43=json(A+'/result.json');
  const expected=s.original_closure.map(c=>c.entry).sort();same(expected.length,9,'nine selected identities');same(s.sources.length,5,'five sources');
  seteq(accepted.entries.map(r=>r.entry),expected,'historical accepted identities');seteq(task43.entries.map(r=>r.entry),expected,'Task43 identities');
  out('evidence/current-ledger-and-reservations.json',ledgerGate(expected));
  const copies=[];
  for(const p of [A+'/result.json',T+'/REPORT.md',A+'/terminal-inventory.json',H+'/h1.cjs',H+'/selection.json',H+'/accepted-classes.json',
    H+'/evidence/h1-emitted-inventory.json',H+'/evidence/h1-adapted-emitted-inventory.json',H+'/evidence/h1-expanded-arguments.json',
    H+'/evidence/h1-native-prune.json',T+'/evidence/raw-provenance-reconciliation.json',T+'/evidence/measurement-summary.json',
    T+'/evidence/verifier-version-boundary.json',T+'/evidence/pre-native-input-pins.json',Q+'/result.json',Q+'/reserved-inputs-refreshed.json',Q+'/admitted-identities.json',Q+'/input-hashes.json',Q+'/unresolved-cases.json',L+'/admissions-017.json']){
    const label=p.startsWith(T)?'task43/'+p.slice(T.length+1):p.startsWith(A)?'task43-root/'+p.slice(A.length+1):p.startsWith(H)?'historical/'+p.slice(H.length+1):p.startsWith(Q)?'task42/'+p.slice(Q.length+1):'admission017.json';
    copies.push(fork(p,path.join(O,'inputs',label)));
  }
  const sourceUnits=[];
  for(const n of OWNERS){const owner=P+n,row=s.sources.find(x=>x.owner===owner);need(row,'source owner '+owner);
    const entry=owner+'.java';
    for(const p of [row.source,row.compiler_input,T+'/sources/'+entry,T+'/compiler-input/'+entry])same(ref(p).sha256,row.sha256,'unchanged source/input '+p);
    copies.push(fork(T+'/sources/'+entry,path.join(O,'sources',entry)),fork(T+'/compiler-input/'+entry,path.join(O,'compiler-input',entry)));
    sourceUnits.push({owner,source:ref(path.join(O,'sources',entry)),compilerInput:ref(path.join(O,'compiler-input',entry)),historicalSource:ref(row.source),historicalCompilerInput:ref(row.compiler_input),sourceEdits:[]});
  }
  const toolSpecs=[['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','current/RecoveredClassVerifier.java','89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'],
    ['decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java','historical/RecoveredClassVerifier.java','cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'],
    ['fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','PruneDeadFrameLocals.java','432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'],
    [H+'/tools/AuditFrameBytes.java','AuditFrameBytes.java',ref(T+'/tools/AuditFrameBytes.java').sha256]];
  for(const[src,name,hash]of toolSpecs){same(ref(src).sha256,hash,'unchanged tool hash '+src);const f=fork(src,path.join(O,'tools',name));same(f.copy.sha256,hash,'tool copy exact');copies.push(f);}
  for(const name of ['lombok-1.18.30.jar','asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'])copies.push(fork(T+'/dependencies/'+name,path.join(O,'dependencies',name)));
  const jar=read('lunar-original.jar'),original=Z.unzip(jar);same(sha(jar),'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','original JAR hash');
  const rawInv=json(H+'/evidence/h1-emitted-inventory.json').entries,adaptedInv=json(H+'/evidence/h1-adapted-emitted-inventory.json').entries;
  const buildArchive=Z.unzip(read(H+'/evidence/archives/all-prefixed-build-files.zip')),
    malformedArchive=Z.unzip(read(H+'/evidence/archives/h1-all-raw-emissions.zip')),
    adaptedArchive=Z.unzip(read(H+'/evidence/archives/h1-all-adapted-emissions.zip'));
  seteq([...malformedArchive.keys()],expected,'complete malformed raw archive');seteq([...adaptedArchive.keys()],expected,'complete historical adapted archive');
  const writer=read(H+'/h1.cjs').toString('utf8').split(/\r?\n/);
  need(writer[7].includes("typeof d==='string'?d:JSON.stringify(d,null,2)+'\\n'"),'historical writer diagnosis line 8');
  need(writer[38].includes("write(path.join(O,'emissions/h1-raw',entry),b)"),'historical Buffer writer call line 39');
  const classes=[];
  for(const entry of expected){
    const bad=read(H+'/emissions/h1-raw/'+entry),envelope=parse(bad);
    same(Object.keys(envelope).sort(),['data','type'],'exact Buffer envelope keys');same(envelope.type,'Buffer','Node Buffer type');
    need(Array.isArray(envelope.data)&&envelope.data.every(n=>Number.isInteger(n)&&n>=0&&n<=255),'validated integer byte array');
    const decoded=Buffer.from(envelope.data),originalBytes=original.get(entry).get(),adapted=adaptedArchive.get(entry).get();
    need(Buffer.from(JSON.stringify(decoded,null,2)+'\n').equals(bad),'independent defective serialization exactly reproduces malformed file');
    need(malformedArchive.get(entry).get().equals(bad),'malformed archive retains exact JSON');
    const ri=rawInv.find(r=>r.entry===entry),ai=adaptedInv.find(r=>r.entry===entry),r43=task43.entries.find(r=>r.entry===entry),old=accepted.entries.find(r=>r.entry===entry);
    same([decoded.length,sha(decoded)],[ri.bytes,ri.sha256],'all decoded H1 raw hashes/lengths');
    same(sha(decoded),r43.raw_sha256,'Task43 raw digest');same(sha(bad),r43.malformed_historical_raw_sha256,'Task43 malformed digest');
    for(const b of [buildArchive.get('h1-raw/'+entry).get(),read('fabric-mod/build/apollo-api-v10/h1-raw/'+entry),read(T+'/reconstructed/historical-h1-raw/'+entry),read(T+'/emissions/fresh-raw/'+entry)])need(b.equals(decoded),'independent raw witnesses '+entry);
    same([adapted.length,sha(adapted)],[ai.bytes,ai.sha256],'saved adapted inventory');same(sha(adapted),r43.adapted_sha256,'Task43 adapted digest');same(sha(adapted),old.candidate_sha256,'historical selected adapted digest');
    need(adapted.equals(read(T+'/emissions/fresh-adapted/'+entry)),'Task43 adapted bytes');
    same(sha(originalBytes),s.original_closure.find(r=>r.entry===entry).sha256,'original closure row');same(sha(originalBytes),r43.original_sha256,'Task43 original digest');
    const oi=Z.info(originalBytes),di=Z.info(decoded),ti=Z.info(adapted);same([oi.name,di.name,ti.name],[entry.slice(0,-6),entry.slice(0,-6),entry.slice(0,-6)],'original/decoded/adapted identities');same([oi.major,di.major,ti.major],[52,52,52],'major 52 all stages');
    write(path.join(O,'decoded-historical-raw',entry),decoded);write(path.join(O,'original-static-only',entry),originalBytes);
    const oldInspection=read(H+'/evidence/original-inspection-only/'+entry),oldEnvelope=parse(oldInspection);
    need(oldEnvelope.type==='Buffer'&&Array.isArray(oldEnvelope.data)&&oldEnvelope.data.every(n=>Number.isInteger(n)&&n>=0&&n<=255),'original-inspection-only envelope');
    need(Buffer.from(oldEnvelope.data).equals(originalBytes),'decoded original snapshot matches original member');
    classes.push({entry,owner:old.owner,classification:'adapted',originalSha256:sha(originalBytes),originalBytes:originalBytes.length,
      malformedRawSha256:sha(bad),malformedRawBytes:bad.length,decodedRawSha256:sha(decoded),decodedRawBytes:decoded.length,
      historicalAdaptedSha256:sha(adapted),historicalAdaptedBytes:adapted.length,exactBugSerializationReproduced:true,
      allRawWitnessesAgree:true,originalInspectionOnlyAlsoMalformed:true,selectedAdaptedByteIdenticalToOriginal:sha(adapted)===sha(originalBytes)});
  }
  const closures=[];
  for(const owner of OWNERS.map(n=>P+n)){
    const closure=new Set([owner+'.class']);
    for(const entry of closure){const info=Z.info(original.get(entry).get());for(const m of info.nestMembers)closure.add(m+'.class');for(const m of info.innerClasses)if(m.outer&&closure.has(m.outer+'.class'))closure.add(m.name+'.class');}
    const prefix=[...original.keys()].filter(e=>e===owner+'.class'||e.startsWith(owner+'$')&&e.endsWith('.class'));
    seteq([...closure],prefix,'all original owner-prefixed entries covered');seteq([...closure],classes.filter(c=>c.owner===owner).map(c=>c.entry),'complete contribution owner closure');
    for(const row of accepted.entries.filter(c=>c.owner===owner))seteq(row.complete_source_closure_entries,[...closure],'historical declared owner closure');
    closures.push({owner,count:closure.size,entries:[...closure].sort(),originalMetadataGraphMatchesManifest:true});
  }
  same(closures.map(c=>c.count),[2,2,1,2,2],'five full owner closure sizes');seteq(closures.flatMap(c=>c.entries),expected,'closure union nine');
  const platformPaths=[path.join(J8,'bin/java.exe'),path.join(J8,'bin/javac.exe'),path.join(J8,'lib/tools.jar'),path.join(J8,'jre/bin/server/jvm.dll'),path.join(J8,'release'),
    ...walk(path.join(J8,'jre/lib')).filter(p=>p.endsWith('.jar')),
    ...['bin/java.exe','bin/javac.exe','lib/modules','lib/ct.sym','bin/server/jvm.dll','release'].map(n=>path.join(J21,n))];
  const lookups=['jre/lib/ext','jre/lib/endorsed','lib/endorsed','jre/classes'].map(n=>{const d=path.join(J8,n);return{path:d,exists:fs.existsSync(d),files:walk(d).map(ref)};});
  for(const p of platformPaths.filter(p=>p.endsWith('.jar')&&p.startsWith(path.resolve(J8)+path.sep))){const zip=Z.unzip(read(p));need(expected.every(e=>!zip.has(e)),'no selected target in JDK platform '+p);}
  for(const p of walk(path.join(O,'dependencies'))){const zip=Z.unzip(read(p));need(expected.every(e=>!zip.has(e)),'no selected target in compiler/helper supplier '+p);}
  const lombok=path.join(O,'dependencies/lombok-1.18.30.jar'),lombokZip=Z.unzip(read(lombok));same(ref(lombok).sha256,'14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998','genuine Lombok');
  out('evidence/static-provenance.json',{status:'PASS',observedAt:new Date().toISOString(),writer:{path:H+'/h1.cjs',definitionLine:8,callLine:39,
    definition:writer[7],call:writer[38],finding:'JSON.stringify(Buffer) exactly reproduces all nine malformed durable raw files; no historical bytes retrofitted.'},
    originalJar:ref('lunar-original.jar'),classEntries:[...original.keys()].filter(e=>e.endsWith('.class')).length,classes,closures,sourceUnits,
    currentHashesAreNotHistoricalTimingProof:true,originalSourceTextIdentityProven:false});
  out('evidence/forks.json',{copies,allCopiesByteIdentical:true});
  const args=['-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',path.join(B,'empty-sourcepath'),'-classpath',lombok,'-d',path.join(B,'fresh-raw'),...sourceUnits.map(s=>abs(s.compilerInput.path))];
  const priorArguments=json(H+'/evidence/h1-expanded-arguments.json').ordered_argv;
  const argumentProfile=a=>a.map((v,i)=>i===11?'OWNED_EMPTY_SOURCEPATH':i===13?'SAME_HASH_LOMBOK':i===15?'OWNED_RAW_OUTPUT':i>=16?'SAME_HASH_SOURCE_'+(i-16):v);
  same(argumentProfile(['-J-Xmx512m',...args]),argumentProfile(priorArguments),'exact historical compiler options/order with relocated pinned paths');
  same(ref(priorArguments[13]).sha256,ref(lombok).sha256,'historical compiler classpath supplier unchanged');
  const task43Pins=json(T+'/evidence/pre-native-input-pins.json');for(const p of task43Pins.inputs)checkRef(p);
  out('evidence/fresh-javac.args',args.map(a=>'"'+a.replaceAll('\\','/')+'"').join('\n')+'\n');
  out('evidence/compiler-classpath.json',{compiler:ref(path.join(J8,'bin/javac.exe')),orderedArguments:['-J-Xmx512m',...args],argfile:ref(path.join(O,'evidence/fresh-javac.args')),
    targetClasspath:[ref(lombok)],annotationSupplier:{entry:'lombok/Generated.class',sha256:sha(lombokZip.get('lombok/Generated.class').get())},
    originalTargetJarOnJavacClasspath:false,selectedImplementationsOnJavacClasspath:false,annotationProcessorsDisabled:true,implicitSourcesDisabled:true,
    platform:'Default installed JDK8 boot/ext/endorsed lookup; complete available JRE library JAR hashes and extension/endorsed/classes directory inventories pinned.',lookups});
  out('evidence/measurement-spec.json',{registeredAt:new Date().toISOString(),expected,sourceUnits,originalJar:ref('lunar-original.jar'),
    toolSpecs:toolSpecs.map(([src,name,hash])=>({upstream:src,copy:rel(path.join(O,'tools',name)),sha256:hash})),
    mode:'Independent exact source/options reproduction into new 44b output paths; no new source hypothesis.',
    expectedRaw:{selected:9,matched:5,mismatched:4},expectedAdapted:{selected:9,matched:9,mismatched:0},reservation:'Coordinator only; no consumption in this audit.'});
  const helperInputs=['fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs','fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs',
    'decompiled/roundtrip-candidates/events-payload-v10/binary.cjs','decompiled/roundtrip-candidates/events-payload-v10/lib.cjs',L+'/admission-rows.cjs',
    'decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','lunar-original.jar',__filename,process.execPath];
  const inputs=[...new Set([...helperInputs,...platformPaths,...lookups.flatMap(d=>d.files.map(f=>abs(f.path))),
    ...walk(path.join(O,'sources')),...walk(path.join(O,'compiler-input')),...walk(path.join(O,'tools')),...walk(path.join(O,'dependencies')),
    ...walk(path.join(O,'inputs')),path.join(O,'evidence/fresh-javac.args'),path.join(O,'evidence/compiler-classpath.json'),path.join(O,'evidence/measurement-spec.json')])].map(ref);
  const os=require('node:os');
  out('evidence/pre-native-input-pins.json',{observedAt:new Date().toISOString(),timing:'Pinned before any Java/javac measurement in this audit; inspection/copying preceded these pins.',
    host:{platform:process.platform,architecture:process.arch,osType:os.type(),osRelease:os.release(),nodeVersion:process.version,cwd:R},
    task43InputPinsRevalidated:task43Pins.inputs.length,compilerArgumentProfileMatchesHistorical:true,
    readmeObservations:{task43RootReadmeExists:fs.existsSync(abs(A+'/README.md')),task43AttemptReadmeExists:fs.existsSync(abs(T+'/README.md')),
      guidanceRead:['decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md'],task43ReportsRead:[A+'/result.json',T+'/REPORT.md']},inputs,lookups});
  console.log(JSON.stringify({phase:'prepare',status:'PASS',assertions,task43SealFiles:task43Seal.files,historicalSealFiles:historicalSeal.files,decodedRawClasses:classes.length,ownerClosures:closures.map(c=>c.count),current:667,pinnedInputs:inputs.length}));
}
const cleared=['JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS','JDK_JAVAC_OPTIONS','CLASSPATH','JAVA_OPTS'];
function run(id,exe,argv,inputPaths,expectedExit){
  const before={id,executable:ref(exe),argv,cwd:R,startedAt:new Date().toISOString(),inputPins:[...new Set(inputPaths)].map(ref),
    clearedEnvironmentVariables:cleared,tempDirectory:rel(path.join(B,'temp')),targetClassesLoadedOrExecuted:false};
  out('evidence/processes/'+id+'.before.json',before);
  const env={...process.env,TEMP:path.join(B,'temp'),TMP:path.join(B,'temp')};for(const k of cleared)delete env[k];
  const r=cp.spawnSync(exe,argv,{cwd:R,env,encoding:'utf8',windowsHide:true,timeout:120000,maxBuffer:32*1024*1024});
  out('evidence/processes/'+id+'.stdout.log',r.stdout||'');out('evidence/processes/'+id+'.stderr.log',r.stderr||'');
  const receipt={...before,finishedAt:new Date().toISOString(),numericExit:r.status,signal:r.signal,error:r.error?String(r.error):null,expectedExit};
  out('evidence/processes/'+id+'.receipt.json',receipt);same(r.status,expectedExit,'native exit '+id);need(!r.error,'native launch error '+id);return receipt;
}
function strict(stage,version,dir,expected,rawRows,adaptedRows){
  const oracle=path.join(O,'tools',version,'RecoveredClassVerifier.java'),report=path.join(O,'evidence/strict/'+stage+'-'+version+'.json');
  fs.mkdirSync(path.dirname(report),{recursive:true});
  run('strict-'+stage+'-'+version,path.join(J21,'bin/java.exe'),['-Xmx512m',oracle,'--original',abs('lunar-original.jar'),'--recompiled',dir,'--output',report],
    [oracle,'lunar-original.jar',...walk(dir)],stage==='raw'?1:0);
  const r=json(report);same([r.selected,r.matched,r.mismatched,r.unresolved,r.original_missing,r.errors.length],[9,...expected,0,0,0],'full strict result '+stage+' '+version);
  same(r.policy,'resolved-class-structure-v1','strict unchanged policy');same(r.target_classes_loaded_or_executed,false,'static strict only');
  const rows=stage==='raw'?rawRows:adaptedRows;seteq(r.results.map(c=>c.entry),rows.map(c=>c.entry),'full strict closure');
  const originals=json(path.join(O,'evidence/static-provenance.json')).classes;
  for(const c of r.results){same(c.recompiled_sha256,rows.find(x=>x.entry===c.entry).sha256,'strict current emitted digest');same(c.original_sha256,originals.find(x=>x.entry===c.entry).originalSha256,'strict original digest');}
  const diffs=r.results.flatMap(c=>c.differences.map(d=>({entry:c.entry,...d})));
  if(stage==='raw'){same(diffs.length,4,'four raw discrepancies retained');need(diffs.every(d=>d.entry.includes('OptionsBuilder.class')&&d.fact.endsWith('/Code/StackMapTable')),'only builder StackMapTable raw differences');}
  return{stage,version,tool:ref(oracle),report:ref(report),selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,originalMissing:r.original_missing,errors:r.errors,differences:diffs};
}
function measure(){
  const pins=json(path.join(O,'evidence/pre-native-input-pins.json'));for(const p of pins.inputs)checkRef(p);
  const spec=json(path.join(O,'evidence/measurement-spec.json')),provenance=json(path.join(O,'evidence/static-provenance.json'));
  run('01-javac8-version',path.join(J8,'bin/javac.exe'),['-J-Xmx256m','-version'],[],0);
  run('02-java21-version',path.join(J21,'bin/java.exe'),['-Xmx128m','-version'],[],0);
  const raw=path.join(B,'fresh-raw'),adapted=path.join(B,'fresh-adapted'),helpers=path.join(B,'frame-tools');
  need(!fs.existsSync(raw)&&!fs.existsSync(adapted)&&!fs.existsSync(helpers),'fresh outputs required');fs.mkdirSync(raw);
  run('03-exact-five-source-javac8',path.join(J8,'bin/javac.exe'),['-J-Xmx512m','@'+path.join(O,'evidence/fresh-javac.args')],
    [path.join(O,'evidence/fresh-javac.args'),path.join(O,'dependencies/lombok-1.18.30.jar'),...spec.sourceUnits.map(s=>s.compilerInput.path)],0);
  const rawRows=classInventory(raw,spec.expected);
  for(const c of rawRows){same(c.sha256,provenance.classes.find(x=>x.entry===c.entry).decodedRawSha256,'independent compiler reproduces H1 raw');fork(path.join(raw,c.entry),path.join(O,'emissions/raw',c.entry));}
  out('evidence/fresh-raw-inventory.json',{entries:rawRows,allNineMatchSavedH1:true});
  const rawCurrent=strict('raw','current',raw,[5,4],rawRows),rawHistorical=strict('raw','historical',raw,[5,4],rawRows);
  const asm=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>path.join(O,'dependencies',n));fs.mkdirSync(helpers);
  const pruner=path.join(O,'tools/PruneDeadFrameLocals.java'),byteAudit=path.join(O,'tools/AuditFrameBytes.java');
  run('06-unchanged-helper-javac21',path.join(J21,'bin/javac.exe'),['-J-Xmx512m','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',path.join(B,'empty-sourcepath'),'-classpath',asm.join(';'),'-d',helpers,pruner,byteAudit],[pruner,byteAudit,...asm],0);
  out('evidence/helper-emitted-inventory.json',{files:fileInventory(helpers)});
  const toolCP=[helpers,...asm].join(';'),snapshot=path.join(B,'candidate-input.tsv'),nativeReport=path.join(B,'prune-report.json');
  run('07-candidate-only-snapshot',path.join(J21,'bin/java.exe'),['-Xmx512m','-cp',toolCP,'PruneDeadFrameLocals','--snapshot','--input',raw,'--report',snapshot],[...walk(helpers),...asm,...walk(raw)],0);
  run('08-candidate-only-prune',path.join(J21,'bin/java.exe'),['-Xmx512m','-cp',toolCP,'PruneDeadFrameLocals','--input',raw,'--expect-input',snapshot,'--source',pruner,'--encoding','compact','--output',adapted,'--report',nativeReport],[...walk(helpers),...asm,...walk(raw),snapshot,pruner],0);
  fork(snapshot,path.join(O,'evidence/candidate-input.tsv'));fork(nativeReport,path.join(O,'evidence/prune-report.json'));
  const adaptedRows=classInventory(adapted,spec.expected);
  for(const c of adaptedRows){same(c.sha256,provenance.classes.find(x=>x.entry===c.entry).historicalAdaptedSha256,'independent adapted hash matches saved output');fork(path.join(adapted,c.entry),path.join(O,'emissions/adapted',c.entry));}
  out('evidence/fresh-adapted-inventory.json',{entries:adaptedRows,allNineMatchHistoricalAndTask43Adapted:true});
  const audits=[];
  for(let i=0;i<spec.expected.length;i++){const e=spec.expected[i],report=path.join(O,'evidence/byte-audits',e+'.json');fs.mkdirSync(path.dirname(report),{recursive:true});
    run(String(i+9).padStart(2,'0')+'-AuditFrameBytes-'+path.basename(e,'.class'),path.join(J21,'bin/java.exe'),['-Xmx256m','-cp',helpers,'AuditFrameBytes',path.join(raw,e),path.join(adapted,e),report],[...walk(helpers),path.join(raw,e),path.join(adapted,e)],0);
    const a=json(report);same(a.status,'PASS','independent byte audit');same(a.all_nonframe_bytes_preserved,true,'nonframe bytes preserved');same(a.constant_pool_byte_identical,true,'constant pool preserved');
    same(a.before_class_sha256,rawRows.find(r=>r.entry===e).sha256,'byte audit raw binding');same(a.after_class_sha256,adaptedRows.find(r=>r.entry===e).sha256,'byte audit adapted binding');
    audits.push({entry:e,report:ref(report),changedMethods:a.changed_methods,allNonframeBytesPreserved:true,constantPoolByteIdentical:true});
  }
  const adaptedCurrent=strict('adapted','current',adapted,[9,0],rawRows,adaptedRows),adaptedHistorical=strict('adapted','historical',adapted,[9,0],rawRows,adaptedRows);
  const native=json(nativeReport);same(native.policy,'uniform-compact-v1','unchanged adapter policy');same(native.original_code_or_frames_consulted,false,'adapter does not consult original');same(native.target_class_loading_or_execution,false,'adapter no target execution');
  const changed=adaptedRows.filter(c=>c.sha256!==rawRows.find(r=>r.entry===c.entry).sha256).map(c=>c.entry),frames=native.classes.reduce((n,c)=>n+c.changed_frames,0),slots=native.classes.reduce((n,c)=>n+c.pruned_slots,0);
  same([changed.length,frames,slots],[4,4,4],'bounded builder adaptation');
  out('evidence/measurement-summary.json',{status:'PASS',assertions,rawCurrent,rawHistorical,adaptedCurrent,adaptedHistorical,
    rawRows,adaptedRows,byteAudits:audits,changedClasses:changed,changedFrames:frames,prunedSlots:slots,targetCompilers:1,helperCompilers:1,
    strictInvocations:4,byteAuditInvocations:9,nativeInvocations:19,byteIdenticalToOriginal:adaptedRows.filter(c=>provenance.classes.find(p=>p.entry===c.entry).originalSha256===c.sha256).length,
    targetExecution:false,runtimeEquivalenceProven:false,fullJvmVerification:false});
  console.log(JSON.stringify({phase:'measure',status:'PASS',rawCurrent:[5,4],rawHistorical:[5,4],adaptedCurrent:[9,0],adaptedHistorical:[9,0],byteAudits:9,changedClasses:4,changedFrames:frames,prunedSlots:slots,nativeInvocations:19}));
}
function archive(dir,name){const map=new Map(walk(dir).map(p=>[path.relative(abs(dir),p).replaceAll('\\','/'),read(p)])),b=Z.zip(map),dest=path.join(O,'evidence/archives',name+'.zip');write(dest,b);const back=Z.unzip(read(dest));same(back.size,map.size,'archive exact entry count');const members=[];for(const[e,v]of map){need(back.get(e).get().equals(v),'archive full CRC/hash readback');members.push({entry:e,bytes:v.length,sha256:sha(v)});}return{archive:ref(dest),members,binarySafeReadback:true};}
function finalize(){
  const m=json(path.join(O,'evidence/measurement-summary.json')),p=json(path.join(O,'evidence/static-provenance.json'));
  const gate=ledgerGate(p.classes.map(c=>c.entry));out('evidence/final-ledger-and-reservations.json',gate);
  const pre=json(path.join(O,'evidence/pre-native-input-pins.json'));for(const f of pre.inputs)checkRef(f);
  for(const d of pre.lookups){same(fs.existsSync(d.path),d.exists,'platform lookup existence unchanged');same(walk(d.path).map(ref),d.files,'platform lookup membership/hashes unchanged');}
  out('evidence/post-native-input-pins.json',{observedAt:new Date().toISOString(),unchanged:true,inputs:pre.inputs.map(p=>ref(p.path))});
  const protectedBefore=json(path.join(O,'evidence/protected-before.json')).files;const protectedAfter=protection();same(protectedAfter,protectedBefore,'Task43/Task42/historical/build/ledger packages unchanged');
  out('evidence/protected-after.json',{observedAt:new Date().toISOString(),unchanged:true,roots:protectedRoots,files:protectedAfter});
  const receipts=walk(path.join(O,'evidence/processes')).filter(p=>p.endsWith('.receipt.json')).map(p=>({receipt:ref(p),...json(p)}));same(receipts.length,19,'complete native receipt count');
  out('evidence/commands-actually-run.json',{harnessCommands:['node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare','node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs measure','node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs finalize'],nativeProcesses:receipts,
    orientation:'Read-only dedicated reads/grep and Node stdin schema/prerequisite probes; no network, target execution, nested agents or installs.'});
  const archives=[archive(path.join(O,'emissions/raw'),'fresh-raw-nine'),archive(path.join(O,'emissions/adapted'),'fresh-adapted-nine'),archive(path.join(O,'decoded-historical-raw'),'decoded-historical-raw-nine')];out('evidence/archives/readbacks.json',{archives});
  const recommendation={status:'RECOMMEND_ADMISSION_WITH_PRESERVED_QUALIFICATIONS',ordinary:0,adapted:9,union:9,completeSourceUnits:5,
    basis:'Complete isolated replay, raw provenance reconciliation, original closures, both unchanged verifiers and independent nonframe byte audit passed. Preserve the existing whole-source-unit adapted classification for all nine.',
    currentBefore:{ordinary:335,adapted:332,union:667},projectionOnlyIfCoordinatorAdmits:{ordinary:335,adapted:341,union:676},
    reservationConsumption:'Coordinator only; this audit neither consumes nor releases reservations.',admissionsWritten:0};
  const qualifications=['Historical malformed raw files/archives and original-inspection snapshots remain malformed and unchanged; fresh evidence is an addendum, not retroactive validation.',
    'Both raw full-nine verifier scopes deliberately retain 5 MATCH / 4 MISMATCH. Four builder StackMapTables require unchanged candidate-only uniform-compact-v1 adaptation.',
    'All nine remain proposed as adapted in five complete source units; unchanged output bytes in five members do not authorize partial source-owner promotion.',
    'Task42 snapshot covers 663 through admission016; this audit independently appends the four admission017 rows and verifies disjointness against 667. Nine explicit pending reservations are this proposal itself. Its nine missing terminal handoffs remain unresolved; their absence does not authorize selection from unfinished assignments.',
    'Current pre/post hash integrity is separate from original historical execution timing. Pin observations do not retroactively establish historical first-read protection.',
    'Structural equality under resolved-class-structure-v1 is not original byte identity, original source-text identity, full JVM verification, runtime/linkage equivalence, standalone buildability or whole-client readiness.'];
  const entries=p.classes.map(c=>({...c,freshRawSha256:m.rawRows.find(r=>r.entry===c.entry).sha256,freshAdaptedSha256:m.adaptedRows.find(r=>r.entry===c.entry).sha256,admitted:false}));
  const result={schema:'task44b-independent-apollo-api-audit-v1',task:'44b',status:'PASS',completedAt:new Date().toISOString(),ownedScopes:[rel(O),rel(B)],
    recommendation,qualifications,newProofObtained:true,proofLayers:{currentIntegrity:{status:'PASS',protectedFiles:protectedAfter.length,prePostInputPins:pre.inputs.length,upstreamSeals:'evidence/upstream-seals.json'},
      provenance:{status:'PASS',jsonBufferEnvelopes:9,exactWriterBugReproductions:9,decodedHashesMatchSavedH1:9,independentFreshCompilerHashesMatchH1:9,sourceUnits:5,originalClosureClasses:9,report:'evidence/static-provenance.json'},
      structuralEquality:{status:'PASS',rawCurrent:{match:5,mismatch:4},rawHistorical:{match:5,mismatch:4},adaptedCurrent:{match:9,mismatch:0},adaptedHistorical:{match:9,mismatch:0},byteAudits:9,changedFrames:4,prunedSlots:4,report:'evidence/measurement-summary.json'},
      runtime:{status:'UNKNOWN',targetClassesLoadedOrExecuted:false,fullJvmVerification:false,behavioralEquivalenceProven:false,standaloneBuildability:'UNKNOWN'}},
    currentLedgerAndReservations:gate,entries,sourceUnits:p.sourceUnits,closures:p.closures,verifierHashes:{current:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',historical:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'},
    executions:{targetCompilers:1,helperCompilers:1,strictVerifiers:4,byteAudits:9,totalNative:19,targetOrClientOrNativeLibraryExecutions:0,network:0,nestedAgents:0,installs:0,sharedWrites:0},
    selectedAdaptedByteIdenticalToOriginal:m.byteIdenticalToOriginal,wholeClientReadiness:'UNKNOWN',assertionsInFinalization:assertions,
    evidence:{report:rel(path.join(O,'REPORT.md')),inventory:rel(path.join(O,'inventory.json')),prePins:ref(path.join(O,'evidence/pre-native-input-pins.json')),postPins:ref(path.join(O,'evidence/post-native-input-pins.json')),
      staticProvenance:ref(path.join(O,'evidence/static-provenance.json')),measurements:ref(path.join(O,'evidence/measurement-summary.json')),commands:ref(path.join(O,'evidence/commands-actually-run.json')),archives:ref(path.join(O,'evidence/archives/readbacks.json'))},
    exactChangedFiles:'inventory.json enumerates every file in both owned scopes except itself; all files are newly created.',nextAction:'Coordinator reviews this independent addendum and Task43 package, rechecks ledger freshness and consumes only this proposal reservation if admitting. Preserve historical hashes and malformed artifacts.'};
  out('result.json',result);
  const table=entries.map(c=>'| `'+c.entry.slice(P.length)+'` | `'+c.originalSha256+'` | `'+c.freshRawSha256+'` | `'+c.freshAdaptedSha256+'` |').join('\n');
  const reports=[m.rawCurrent,m.rawHistorical,m.adaptedCurrent,m.adaptedHistorical].map(c=>'| '+c.stage+' / '+c.version+' | '+c.selected+' | '+c.matched+' | '+c.mismatched+' | `'+c.report.sha256+'` |').join('\n');
  const report=`# Task44b — independent Apollo API audit\n\n**PASS. Recommend coordinator admission of 9 adapted identities in 5 complete source units, with the qualifications below. No admission or reservation change was made.**\n\n## Current file integrity\n\nTask43's complete package seal and the historical candidate seal were independently checked with the existing unchanged seal verifier. Pre/post hashes preserve ${protectedAfter.length} files across Task43, Task42, the relevant historical candidate/review/build and the admission directory. All ${pre.inputs.length} pre-native source/tool/executable/platform/classpath pins were rechecked after measurement. These are current integrity observations, separate from historical provenance or structural equality. The complete new evidence is sealed by this package's inventory.json.\n\n## Original raw provenance diagnosis\n\nThe historical h1.cjs writer, line 8, JSON-stringifies every non-string; line 39 passes each emitted Buffer to it. Each of the nine durable raw files is an exact Node Buffer JSON envelope. I checked the two keys, Buffer type, array and every integer byte in [0,255], decoded it, and independently reserialized that Buffer with the defective JSON.stringify formatting. The reproduced JSON equals the malformed file byte-for-byte. The malformed archive members also equal those files.\n\nAll nine decoded payload lengths and SHA-256 values equal saved H1 compiler inventory rows, the saved all-prefixed build archive, live original build outputs, Task43 reconstructed/fresh raw outputs and this audit's fresh isolated compile. The four-builder adaptation is a separate transformation and does not explain the JSON serialization failure. The nine original-inspection-only snapshots also contain Buffer envelopes; their decoded values match original JAR members. No old file, archive, seal, hash or receipt was changed.\n\n## Full owner closures and current reservations\n\nOriginal JAR SHA-256: \`${p.originalJar.sha256}\`. Original class count: ${p.classEntries}. Original class metadata (owned InnerClasses/NestMembers graph) and every owner-prefixed ZIP member agree on five complete owners: BodyOptions 2, CloakOptions 2, CosmeticOptions 1, HatOptions 2 and PetOptions 2. Their disjoint union is exactly the nine selected original/raw/adapted identities. No partial owner is proposed. Full member identities and hashes are in evidence/static-provenance.json and result.json.\n\nTask42's refreshed snapshot is bound to admission016, not admission017. I rehashed its ${gate.task42PinsRehashed} input pins, checked the admitted identity sets, verified admission017's predecessor/contribution references, and appended its four unique ordinary rows. The current set is **335 ordinary + 332 adapted = 667**, with zero candidate identity or owner overlap. Current admission017 SHA-256: \`${gate.admission.sha256}\`.\n\nThe nine Apollo entries exactly equal Task42's remaining pending proposal; all five owners are still reserved. The reservation overlap is the proposal itself, not competing work. Other pending overlap is zero. This audit does not consume or release that reservation. Admission017 remained the current terminal record at finalization.\n\n## Independent isolated compilation and adaptation\n\nFive unchanged source/compiler-input files were copied and verified against historical and Task43 hashes. Real installed JDK8 javac 1.8.0_492 was invoked once with the same source/options profile: \`-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none\`, the five explicit files, an empty sourcepath and only genuine Lombok 1.18.30 as target classpath. Output paths alone were relocated to the exclusive 44b trees. JDK8 default boot/ext/endorsed lookup was inventoried; all available JRE library archives and extension/endorsed/classes directory inventories were pinned before measurement and rechecked. Selected implementations are absent from the supplier/platform archives. The original target JAR was never on target javac's classpath.\n\nFresh javac exited 0 and emitted exactly nine real major-52 classes. All nine raw hashes independently reproduce H1. Both unchanged verifiers preserve the full raw failure: **5 MATCH / 4 MISMATCH**, with only four builder build() StackMapTable discrepancies.\n\nThe unchanged candidate-only PruneDeadFrameLocals source hash is \`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6\`. Its uniform-compact-v1 snapshot/prune invocation received fresh compiler bytes, their snapshot and its source only; no original classes or frames were supplied. It changed exactly four classes, four frames and four local slots. All nine adapted hashes equal the historical adapted inventory and Task43 outputs.\n\nThe unchanged AuditFrameBytes helper was compiled independently and run for every one of the nine raw/adapted pairs. All passed: constant pools, opcodes, method identities and every non-frame byte were preserved. Current verifier hash: \`89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87\`. Historical verifier hash: \`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\`. Both independently report **9 MATCH / 0 MISMATCH / 0 unresolved / 0 missing / 0 errors** for the entire adapted scope.\n\n| Scope / unchanged verifier | Selected | MATCH | MISMATCH | Exact report SHA-256 |\n| --- | ---: | ---: | ---: | --- |\n${reports}\n\n## Exact original and replayed hashes\n\nAll entries below are relative to com/lunarclient/apollo/module/cosmetic/options/.\n\n| Entry | Original SHA-256 | Fresh raw SHA-256 | Fresh adapted SHA-256 |\n| --- | --- | --- | --- |\n${table}\n\nOnly ${m.byteIdenticalToOriginal} of nine selected adapted files are byte-identical to original JAR members. Structural MATCH is not a byte-identity claim. Full source hashes, malformed raw hashes, input pins, executable hashes, archives/member digests, exact command arguments, timestamps, numeric exits, stdout and stderr are retained under evidence/.\n\n## Executed commands and receipts\n\nFrom D:/projects/Lunar-client-crack:\n\n1. \`node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare\`\n2. \`node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs measure\`\n3. \`node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs finalize\`\n\nThere were 19 Java/javac processes: two version queries, one target compile, one helper compile, one candidate snapshot, one candidate prune, four full-nine strict comparisons (both tools on raw and adapted), and nine independent byte audits. Complete pre-execution input pins and actual receipts/logs are in evidence/processes/ and evidence/commands-actually-run.json. Java option/classpath injection variables were cleared; child temporary output was directed to the owned build scope. Three new binary archives were fully read back with size/CRC/member-byte verification. No native measurement was silently rerun.\n\n## Recommendation, qualifications and runtime unknowns\n\n${qualifications.map(q=>'- '+q).join('\n')}\n\nThe recommendation preserves the existing 0 ordinary + 9 adapted whole-source-unit classification. If the coordinator admits this complete contribution, its arithmetic projection is 335 ordinary + 341 adapted = 676; this is **not an admission record**. Reservation consumption and the append-only admission remain exclusively coordinator actions. Keep the old malformed package and Task43 addendum as historical evidence.\n\nNew proof obtained: independent defect reproduction, raw/source/compiler provenance replay, full original closures, current 667 disjointness, both unchanged structural verifiers, and all-nine independent byte preservation audits. No target/client/native library execution, network, private data, nested agents, installs, shared writes or edits to the old sealed44 tree occurred. Runtime behavior, linkage, original source-text identity, standalone buildability and whole-client readiness remain UNKNOWN or unproven.\n`;
  out('REPORT.md',report.replace('Other pending overlap is zero.','Other explicit pending proposal overlap is zero. Task42 also retains nine missing terminal handoffs; their absence is not proof of owner availability.')+
    '\nDocumentation observation: Task43 has no README.md at its root or in attempt-02. Its required result and detailed report, plus the wave README and deobfuscation README, were read.\n');
  const inventory={schema:'terminal-owned-files-sha256-v1',scope:'44b-apollo-api-audit',sealedAt:new Date().toISOString(),covers:[rel(O),rel(B)],excludes:[rel(path.join(O,'inventory.json'))],backgroundWrites:false,
    files:[...walk(O),...walk(B)].map(ref).sort((a,b)=>a.path.localeCompare(b.path))};
  out('inventory.json',inventory);
  const seal=verifySeal(R,rel(path.join(O,'inventory.json')),[rel(O),rel(B)]);
  console.log(JSON.stringify({phase:'finalize',status:'PASS',recommendation,seal,result:ref(path.join(O,'result.json')),report:ref(path.join(O,'REPORT.md')),inventory:ref(path.join(O,'inventory.json'))},null,2));
}
const phase=process.argv[2];
try{if(phase==='prepare')prepare();else if(phase==='measure')measure();else if(phase==='finalize')finalize();else throw Error('Expected prepare, measure or finalize');}
catch(error){try{out('evidence/failure-'+phase+'-'+Date.now()+'.json',{status:'BLOCKED',phase,assertions,message:error.message,stack:error.stack,observedAt:new Date().toISOString(),qualification:'Preserve outputs/receipts; inspect before any new isolated attempt.'});}catch(_){}console.error(error.stack);process.exitCode=1;}
