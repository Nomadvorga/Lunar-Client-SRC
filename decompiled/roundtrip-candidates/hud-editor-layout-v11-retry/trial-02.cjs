'use strict';
const w=require('./proof.cjs');
const fs=w.fs, path=w.path, zlib=require('node:zlib');
const reservationPath='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const admittedV9='decompiled/roundtrip-candidates/coordinator-admissions-v9/hud-editor-v9/accepted-classes.json';
const admittedV10='decompiled/roundtrip-candidates/hud-editor-v10/accepted-classes.json';
const owner='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR';
const entry=owner+'.class';
const raw='decompiled/render-complete/raw/'+owner+'.java';
const sourceSnapshot=w.own+'/evidence/trial-02/compiler-input/'+owner+'.java';
const liveVerifier='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const namespaceTool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java';
const asm=['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
const baseline={ordinary:303,adapted:319,union:622};
const expectedJar='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const expectedReservations='546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc';
const expectedVerifier='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const policy='resolved-class-structure-v1';
const buildTrial=w.build+'/trial-02';

function classRows(value,out=new Set()) {
  if(!value || typeof value!=='object') return out;
  if(typeof value.entry==='string' && value.entry.endsWith('.class')) out.add(value.entry);
  if(Array.isArray(value)) value.forEach(v=>classRows(v,out));
  else Object.values(value).forEach(v=>classRows(v,out));
  return out;
}
function putJson(file,value){w.json(file,value);}
function pinTree(root){return w.files(root).map(p=>w.pin(p,'complete-JDK-input-before-process'))}
function mkdir(p){fs.mkdirSync(w.abs(p),{recursive:true});}
function exists(p){return fs.existsSync(w.abs(p));}
function same(a,b){return JSON.stringify(a)===JSON.stringify(b)}
function sorted(a){return [...a].sort()}

if(exists(w.build)) throw Error('The retry requires a fresh unique build root');
if(w.hash('lunar-original.jar')!==expectedJar) throw Error('original archive digest mismatch');
if(w.hash(liveVerifier)!==expectedVerifier) throw Error('caller-pinned verifier digest mismatch');
if(w.hash(reservationPath)!==expectedReservations) throw Error('caller-pinned reservation snapshot digest mismatch');
if(w.hash(raw)!==w.hash('decompiled/roundtrip-candidates/hud-editor-layout-v11/source-inputs/'+owner+'.java')) throw Error('raw source changed from earlier compiler input');
const earlyPins=[
  w.pin('lunar-original.jar','pinned-original-bytecode-source'),
  w.pin(reservationPath,'pinned-current-reservation-snapshot'),
  w.pin(admittedV9,'prior-editor-admission-exclusion'),
  w.pin(admittedV10,'prior-editor-admission-exclusion'),
  w.pin(raw,'exact-unmodified-source-input'),
  w.pin(liveVerifier,'caller-pinned-strict-verifier-source'),
  w.pin(namespaceTool,'read-only-namespace-view-source'),
  ...asm.map(p=>w.pin(p,'read-only-ASM-build-dependency')),
  w.pin('decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/reservation-and-frontier-03.json','prior-current-frontier-cross-check'),
  w.pin('decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/selection.json','historical-selection-cross-check'),
  w.pin('decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/commands/05-target-compile.stderr.log','retained-first-hypothesis-failure')
];

const reservation=w.load(reservationPath);
if(reservation.baseline.ordinary!==baseline.ordinary || reservation.baseline.adapted!==baseline.adapted || reservation.baseline.union!==baseline.union || reservation.admitted_entries.length!==622 || reservation.unadmitted_v10_proposal_entries.length!==43 || reservation.reserved_source_owner_roots.length!==517) throw Error('reservation snapshot count mismatch');
const closure=[...w.zipRead('lunar-original.jar').keys()].filter(n=>n===entry || n.startsWith(owner+'$')&&n.endsWith('.class')).sort();
if(closure.length!==1 || closure[0]!==entry) throw Error('selected owner closure changed or is incomplete');
const admitted=new Set(reservation.admitted_entries.map(r=>r.entry));
const proposals=new Set(reservation.unadmitted_v10_proposal_entries.map(r=>typeof r==='string'?r:r.entry));
const roots=new Set(reservation.reserved_source_owner_roots);
const closureOwners=closure.map(n=>n.slice(0,-6));
const priorV9=classRows(w.load(admittedV9));
const priorV10=classRows(w.load(admittedV10));
const exclusion={
  reservationSnapshot:{path:reservationPath,sha256:w.hash(reservationPath),baseline,admittedIdentities:admitted.size,unadmittedV10ProposalIdentities:proposals.size,reservedOwnerRoots:roots.size},
  selectedOwner:owner,closure,
  checks:closure.map(c=>({entry:c,admitted:admitted.has(c),unadmittedV10Proposal:proposals.has(c),reservedOwnerRoot:roots.has(c.slice(0,-6)),priorV9EditorAccepted:priorV9.has(c),priorV10EditorAccepted:priorV10.has(c)})),
  selectedOwnerRootExact:roots.has(owner),
  reservationQualification:reservation.qualification
};
if(exclusion.checks.some(c=>c.admitted||c.unadmittedV10Proposal||c.reservedOwnerRoot||c.priorV9EditorAccepted||c.priorV10EditorAccepted)) throw Error('selected identity intersects an excluded set');

const oldInv=w.load('decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/unreserved-source-inventory.json');
const oldRow=oldInv.rows.find(r=>r.entry===entry);
if(!oldRow || oldRow.root!=='editor-layout-helpers' || oldRow.metadataBarriers.length || !same(oldRow.closure,closure)) throw Error('candidate scope, metadata, or closure does not meet the previously recorded frontier');
const originalZip=w.zipRead('lunar-original.jar');
const originalClass=originalZip.get(entry)();
const info=w.info(originalClass);
if(info.owner+'.class'!==entry) throw Error('selected original class declared-owner mismatch');
const sourceBytes=w.read(raw);
const sourceSha=w.sha(sourceBytes);
const oldInput='decompiled/roundtrip-candidates/hud-editor-layout-v11/source-inputs/'+owner+'.java';
if(sourceSha!==w.hash(oldInput)) throw Error('selected source differs from prior exact input');
const candidate={
  assignment:'hud-editor-layout-v11-retry',baseline,
  originalJar:{path:'lunar-original.jar',sha256:w.hash('lunar-original.jar')},
  verifier:{path:liveVerifier,sha256:w.hash(liveVerifier),policy},
  reservations:exclusion,
  owner,source:{path:raw,sha256:sourceSha,bytes:sourceBytes.length,unchanged:true,compilerInputSnapshot:sourceSnapshot},
  originalClass:{entry,sha256:w.sha(originalClass),...info},closure,
  scope:{frontierEvidence:'decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/unreserved-source-inventory.json',root:oldRow.root,metadataBarriers:oldRow.metadataBarriers,editorLayoutOnly:true,commonHudBaseOrConcreteModuleAdded:false},
  selectedImplementationExcludedFromCompilerClasspath:true,
  targetExecution:false
};
putJson(w.own+'/evidence/selection-retry.json',candidate);

// These two exact owners are namespace collisions observed in the retained javac diagnostics.
const aliasRoots=[
  'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
];
const allClasses=[...originalZip.keys()].filter(n=>n.endsWith('.class')&&!n.startsWith('META-INF/versions/')).sort();
const aliases=[];
for(let ri=0;ri<aliasRoots.length;ri++) {
  const root=aliasRoots[ri];
  const owned=allClasses.filter(n=>n===root+'.class'||n.startsWith(root+'$')&&n.endsWith('.class'));
  if(!owned.includes(root+'.class')) throw Error('namespace collision class missing from pinned original JAR: '+root);
  for(const n of owned) {
    if(closure.includes(n)) throw Error('selected implementation cannot be a namespace alias');
    const b=originalZip.get(n)();
    const declared=w.info(b).owner;
    if(declared+'.class'!==n) throw Error('namespace alias declared-owner mismatch '+n);
    const short=declared.slice(declared.lastIndexOf('/')+1);
    aliases.push({original:declared,temporary:`recovery/hudeditor/v11/namespace/c${ri}/${short}`,originalClassSha256:w.sha(b)});
  }
}
if(new Set(aliases.map(a=>a.original)).size!==aliases.length || new Set(aliases.map(a=>a.temporary)).size!==aliases.length) throw Error('namespace aliases are not one-to-one');
const config={schemaVersion:1,originalJarSha256:w.hash('lunar-original.jar'),aliases};
putJson(w.own+'/namespace.json',config);

// Register the complete, exact-source namespace hypothesis before compilation.
const hypothesis={
  registeredUtc:new Date().toISOString(),number:2,selection:{path:w.own+'/evidence/selection-retry.json',sha256:w.hash(w.own+'/evidence/selection-retry.json')},
  hypothesis:'Compile the complete unchanged selected editor/layout helper against the complete original class-only dependency view after relocating only the two original class owners that collide with package paths used by this source. Generate the view with the unchanged class-only ASM namespace tool; exclude the selected owner closure from the exact compiler classpath; preserve all genuine original class declarations; inverse-restore emitted type names; then run the caller-pinned strict verifier on the restored complete output.',
  source:{path:raw,sha256:sourceSha,bytes:sourceBytes.length},
  namespaceConfig:{path:w.own+'/namespace.json',sha256:w.hash(w.own+'/namespace.json'),aliases},
  dependencyPlan:{sourceJar:'lunar-original.jar',allRootClassEntries:allClasses.length,excludedSelectedClosure:closure,excludedNamespaceOriginalOwners:aliases.map(a=>a.original),originalResourcesOmitted:true,explicitlyInventedDeclarations:0,sourceRepairs:[],metadataStripping:false,codeOrFrameGrafting:false},
  expectedEmitted:closure,compilerOptions:['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','empty-sourcepath'],strictVerifier:{path:liveVerifier,sha256:w.hash(liveVerifier),policy},
  maxTargetHypotheses:3,optionalCompleteSubset:null,targetExecution:false
};
putJson(w.own+'/evidence/trial-02/hypothesis-before-compile.json',hypothesis);

const javaRoot=path.dirname(path.dirname(w.java)),javacRoot=path.dirname(path.dirname(w.javac));
const jdkPins=[...new Set([...pinTree(javaRoot),...pinTree(javacRoot)].map(x=>x.path))];
putJson(w.own+'/evidence/jdk-before.json',{roots:[javaRoot,javacRoot],files:jdkPins.length,completeFilePins:jdkPins});
mkdir(buildTrial+'/tools');
mkdir(buildTrial+'/empty-sourcepath');
mkdir(buildTrial+'/raw');

const toolSources=[namespaceTool,liveVerifier];
w.run('trial-02-compile-tools',w.javac,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',asm.map(w.abs).join(path.delimiter),'-d',w.abs(buildTrial+'/tools'),...toolSources.map(w.abs)],[...toolSources,...asm],[0]);
const toolEntries=w.files(buildTrial+'/tools').filter(p=>p.endsWith('.class')).map(p=>[p.slice((buildTrial+'/tools/').length),w.read(p)]);
const toolsArchive=w.zipWrite(w.own+'/evidence/class-archives/trial-02-tools.zip',toolEntries);
for(const p of asm) w.pin(p,'compiler-tool-dependency');

const toolCp=[w.abs(buildTrial+'/tools'),...asm.map(w.abs)].join(path.delimiter);
const namespaceOutput=buildTrial+'/namespace-view';
w.run('trial-02-namespace-view',w.java,['-Xmx1024m','-cp',toolCp,'CompilationNamespaceView','build-view','--config',w.abs(w.own+'/namespace.json'),'--input',w.abs('lunar-original.jar'),'--output',w.abs(namespaceOutput),'--tool-source',w.abs(namespaceTool)],['lunar-original.jar',w.own+'/namespace.json',namespaceTool,...asm]);

const viewJar=namespaceOutput+'/view.jar';
const viewZip=w.zipRead(viewJar);
const viewEntries=[];
for(const [n,get] of viewZip) {
  const b=get();
  if(!n.endsWith('.class') || w.info(b).owner+'.class'!==n) throw Error('namespace view emitted a non-class or owner/path mismatch '+n);
  if(!closure.includes(n)) viewEntries.push([n,b]);
}
const viewDigest=w.hash(viewJar);
const viewBytes=w.read(viewJar);
w.write(w.own+'/evidence/namespace-view/view.jar',viewBytes);
const auditBytes=w.read(namespaceOutput+'/audit.jsonl');
const auditGzip=zlib.gzipSync(auditBytes,{level:9});
w.write(w.own+'/evidence/namespace-view/audit.jsonl.gz',auditGzip);
if(!zlib.gunzipSync(w.read(w.own+'/evidence/namespace-view/audit.jsonl.gz')).equals(auditBytes)) throw Error('namespace audit gzip round-trip mismatch');
for(const n of ['summary.json','artifacts.json']) w.write(w.own+'/evidence/namespace-view/'+n,w.read(namespaceOutput+'/'+n));
const compilerClasspath=w.own+'/dependencies/namespace-view-compile-classpath.zip';
const cpArchive=w.zipWrite(compilerClasspath,viewEntries);
const viewEvidence={viewJar:{path:w.own+'/evidence/namespace-view/view.jar',sha256:w.hash(w.own+'/evidence/namespace-view/view.jar'),bytes:viewBytes.length},originalViewSha256:viewDigest,audit:{path:w.own+'/evidence/namespace-view/audit.jsonl.gz',uncompressedSha256:w.sha(auditBytes),uncompressedBytes:auditBytes.length,gzipSha256:w.hash(w.own+'/evidence/namespace-view/audit.jsonl.gz'),gzipBytes:auditGzip.length,roundTrip:true},summary:w.load(w.own+'/evidence/namespace-view/summary.json'),artifacts:w.load(w.own+'/evidence/namespace-view/artifacts.json'),compilerClasspath:{...cpArchive,excludedSelectedClosure:closure,entries:viewEntries.length,exactNamespaceViewSuppliers:true}};
putJson(w.own+'/evidence/namespace-view/summary-evidence.json',viewEvidence);

// Re-check the registered source/compiler inputs immediately before the target compile.
if(w.hash(raw)!==sourceSha || w.hash('lunar-original.jar')!==expectedJar || w.hash(liveVerifier)!==expectedVerifier || w.hash(w.own+'/namespace.json')!==hypothesis.namespaceConfig.sha256) throw Error('target input drift after hypothesis registration');
const srcBytes=w.read(raw);
w.write(sourceSnapshot,srcBytes);
if(w.hash(sourceSnapshot)!==sourceSha) throw Error('exact compiler input snapshot failed');
const javacArgs=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose','-sourcepath',w.abs(buildTrial+'/empty-sourcepath'),'-classpath',w.abs(compilerClasspath),'-d',w.abs(buildTrial+'/raw'),w.abs(sourceSnapshot)];
const compileExit=w.run('trial-02-target-compile',w.javac,javacArgs,[sourceSnapshot,compilerClasspath,'lunar-original.jar',liveVerifier,namespaceTool,w.own+'/namespace.json'],[0,1]);
const rawArchive=w.zipStage('trial-02-raw',buildTrial+'/raw');
putJson(w.own+'/evidence/trial-02/compiler-summary.json',{exit:compileExit,source:{path:sourceSnapshot,sha256:w.hash(sourceSnapshot),bytes:srcBytes.length},expected:closure,rawArchive,emitted:rawArchive.entries.map(r=>r.entry).sort(),complete:same(rawArchive.entries.map(r=>r.entry).sort(),closure)});

let restoreExit=null,strictExit=null,strict=null,restoredArchive=null;
if(rawArchive.entries.length) {
  const restoreOut=buildTrial+'/restored';
  w.run('trial-02-namespace-restore',w.java,['-Xmx768m','-cp',toolCp,'CompilationNamespaceView','restore','--config',w.abs(w.own+'/namespace.json'),'--input',w.abs(buildTrial+'/raw'),'--output',w.abs(restoreOut),'--tool-source',w.abs(namespaceTool)],[w.own+'/namespace.json',namespaceTool,...asm,...w.files(buildTrial+'/raw'),...w.files(buildTrial+'/tools')],[0]);
  restoreExit=0;
  const restoredClasses=restoreOut+'/classes';
  restoredArchive=w.zipStage('trial-02-restored',restoredClasses);
  const report=buildTrial+'/trial-02.strict.json';
  strictExit=w.run('trial-02-strict',w.java,['-Xmx512m','-cp',w.abs(buildTrial+'/tools'),'RecoveredClassVerifier','--original',w.abs('lunar-original.jar'),'--recompiled',w.abs(restoredClasses),'--output',w.abs(report)],['lunar-original.jar',liveVerifier,...w.files(restoredClasses),...w.files(buildTrial+'/tools')],[0,1]);
  strict=w.load(report);
  w.write(w.own+'/evidence/trial-02/full.strict.json',w.read(report));
}
const emitted=restoredArchive?restoredArchive.entries.map(r=>r.entry).sort():[];
const accepted=!!(compileExit===0 && restoreExit===0 && strictExit===0 && strict && strict.policy===policy && strict.selected_scope_matches===true && strict.selected===emitted.length && strict.matched===emitted.length && strict.unresolved===0 && strict.mismatched===0 && strict.original_missing===0 && strict.errors.length===0 && same(emitted,closure));
putJson(w.own+'/evidence/trial-02/transformation-ledger.json',{sourceRepairs:[],identifierBridges:[],nativeAdapters:0,classes:emitted.map(r=>({entry:r,classification:'ordinary-untouched-javac-after-namespace-restore',namespaceRestored:true})),namespaceAliases:aliases.map(a=>({original:a.original,temporary:a.temporary,originalClassSha256:a.originalClassSha256})),flagsPatched:false,metadataStripped:false,codeOrFramesGrafted:false});
putJson(w.own+'/evidence/measurement-complete.json',{finishedUtc:new Date().toISOString(),status:accepted?'STRICT_COMPLETE_SOURCE_MATCH':'ZERO_ACCEPTED',baseline,ordinary:accepted?emitted.length:0,adapted:0,completeSourceUnits:accepted?1:0,partialUnits:0,mixedUnits:0,selectedOwner:owner,expectedClosure:closure,rawEmitted:rawArchive.entries.map(r=>r.entry).sort(),emitted,accepted:accepted?emitted:[],targetHypotheses:2,optionalCompleteSubsetCompilations:0,compilerExit,namespaceRestoreExit:restoreExit,strictExit,strictPolicy:strict?strict.policy:null,matched:strict?strict.matched:null,mismatched:strict?strict.mismatched:null,unresolved:strict?strict.unresolved:null,missingOriginal:strict?strict.original_missing:null,errors:strict?strict.errors:[],namespaceClassCount:viewEvidence.summary.classEntries,compilerClasspath:cpArchive.archive,allOutputsPreserved:true,targetExecution:false,reason:accepted?'Full unchanged source compiled; namespace names were inverse-restored and the unchanged strict verifier accepted the complete owner closure.':'Compilation or strict structural proof did not establish an accepted complete source unit; all partial evidence remains retained.'});
console.log(JSON.stringify({compileExit,restoreExit,strictExit,emitted:emitted.length,accepted:accepted?emitted.length:0}));
