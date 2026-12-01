'use strict';
const w=require('./proof.cjs');
const fs=w.fs,path=w.path;
const owner='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR';
const entry=owner+'.class',raw='decompiled/render-complete/raw/'+owner+'.java';
const reservationPath='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json';
const namespaceTool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java';
const verifier='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const asm=['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
const buildBase=w.build+'/trial-02',build=w.build+'/trial-03b';
const expectedJar='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const expectedVerifier='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
const expectedReservations='546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc';
const policy='resolved-class-structure-v1';
function preserveOrWrite(file,bytes){if(fs.existsSync(w.abs(file))){if(!w.read(file).equals(Buffer.from(bytes)))throw Error('existing retry artifact differs: '+file);return;}w.write(file,bytes);}
const oldInv=w.load('decompiled/roundtrip-candidates/hud-editor-layout-v11/evidence/unreserved-source-inventory.json');
const oldRow=oldInv.rows.find(r=>r.entry===entry);
if(!fs.existsSync(w.abs(buildBase+'/tools/CompilationNamespaceView.class'))) throw Error('trial-02 tool compilation is unavailable');
if(w.hash('lunar-original.jar')!==expectedJar||w.hash(verifier)!==expectedVerifier||w.hash(reservationPath)!==expectedReservations) throw Error('pinned retry input drift');
if(!oldRow||oldRow.metadataBarriers.length||oldRow.root!=='editor-layout-helpers') throw Error('selected source no longer meets scope frontier');
if(fs.existsSync(w.abs(build))) throw Error('trial-03 build root must be fresh');
const zip=w.zipRead('lunar-original.jar'),all=[...zip.keys()].filter(n=>n.endsWith('.class')&&!n.startsWith('META-INF/versions/')).sort();
const closure=all.filter(n=>n===entry||n.startsWith(owner+'$')&&n.endsWith('.class')).sort();
if(closure.length!==1||closure[0]!==entry) throw Error('selected closure drift');

// Trial 02 retained the exact namespace collision but omitted the source-side
// type relocation and left package descendants unaliased. Trial 03 registers
// the corrected, still class-only hypothesis before its native processes.
const roots=[
  {root:'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',descendants:false},
  {root:'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',descendants:true},
  {root:'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO',descendants:true},
  {root:'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI',descendants:true}
];
const aliasOwners=new Map();
for(let i=0;i<roots.length;i++) {
  const spec=roots[i];
  const selected=all.filter(n=>n===spec.root+'.class'||(spec.descendants&&(n.startsWith(spec.root+'/')||n.startsWith(spec.root+'$'))&&n.endsWith('.class')));
  if(!selected.includes(spec.root+'.class')) throw Error('missing collision owner '+spec.root);
  for(const n of selected) {
    if(closure.includes(n)) throw Error('namespace alias would capture selected owner '+n);
    const b=zip.get(n)(),declared=w.info(b).owner;
    if(declared+'.class'!==n) throw Error('namespace owner mismatch '+n);
    const suffix=declared.slice(spec.root.length);
    const previous=aliasOwners.get(declared);
    if(!previous || spec.root.length>previous.root.length) aliasOwners.set(declared,{root:spec.root,index:i,sha256:w.sha(b),suffix});
  }
}
const aliases=[...aliasOwners].map(([original,a])=>({original,temporary:`recovery/hudeditor/v11/namespace3/c${a.index}/${a.suffix?'desc/'+a.suffix.replace(/^\//,''):'root/'+original.slice(original.lastIndexOf('/')+1)}`,originalClassSha256:a.sha256}));
if(new Set(aliases.map(a=>a.original)).size!==aliases.length||new Set(aliases.map(a=>a.temporary)).size!==aliases.length) throw Error('namespace alias collision');
const aliasMap=new Map(aliases.map(a=>[a.original.replaceAll('/','.').replaceAll('$','.'),a.temporary.replaceAll('/','.').replaceAll('$','.') ]));
const sourceText=w.read(raw).toString('utf8');
const token=/com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*/g;
function adaptLine(line) {
  return line.replace(token,whole=>{
    let best=null;
    for(const [original,temp] of aliasMap) if(whole===original||whole.startsWith(original+'.')) if(!best||original.length>best[0].length) best=[original,temp];
    return best?best[1]+whole.slice(best[0].length):whole;
  });
}
const adapted=sourceText.split('\n').map(line=>line.trimStart().startsWith('package ')?line:adaptLine(line)).join('\n');
const adaptedPath=w.own+'/evidence/trial-03b/compiler-input/'+owner+'.java';
preserveOrWrite(adaptedPath,Buffer.from(adapted,'utf8'));
const rawPath=w.own+'/evidence/trial-03b/raw-source/'+owner+'.java';
preserveOrWrite(rawPath,Buffer.from(sourceText,'utf8'));
const adaptedChanges=[];
for(let i=0;i<sourceText.split('\n').length;i++) if(sourceText.split('\n')[i]!==adapted.split('\n')[i]) adaptedChanges.push({line:i+1,before:sourceText.split('\n')[i],after:adapted.split('\n')[i]});
if(!adaptedChanges.length) throw Error('trial-03 source namespace adaptation made no changes');
const config={schemaVersion:1,originalJarSha256:w.hash('lunar-original.jar'),aliases};
w.json(w.own+'/namespace-03b.json',config);
const hypothesis={registeredUtc:new Date().toISOString(),number:3,priorTrialFailure:{path:w.own+'/evidence/commands/trial-02-target-compile.stderr.log',sha256:w.hash(w.own+'/evidence/commands/trial-02-target-compile.stderr.log')},reason:'Trial 02 proved the package collision was removed but retained exact unresolved declarations because its alias set did not cover package descendants and its compiler input was not namespace-adapted. This final hypothesis aliases the complete collision/package declaration set supported by the original JAR, rewrites only exact type-name prefixes in imports and expressions, keeps the selected package and source body unchanged, excludes the selected owner closure, and inverse-restores all temporary names before strict comparison.',source:{rawPath,rawSha256:w.hash(rawPath),rawBytes:sourceText.length,adaptedPath,adaptedSha256:w.hash(adaptedPath),adaptedBytes:Buffer.byteLength(adapted),adaptedLineCount:adaptedChanges.length,bodyRepairCount:0,sourcePackagePreserved:true},namespace:{configPath:w.own+'/namespace-03b.json',configSha256:w.hash(w.own+'/namespace-03b.json'),collisionRoots:roots,aliases,selectedOwnerExcluded:true},compilerOptions:['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','empty-sourcepath'],expectedEmitted:closure,strictVerifier:{path:verifier,sha256:w.hash(verifier),policy},targetExecution:false,optionalCompleteSubset:null};
w.json(w.own+'/evidence/trial-03b/hypothesis-before-compile.json',hypothesis);
fs.mkdirSync(w.abs(build+'/tools'),{recursive:true});fs.mkdirSync(w.abs(build+'/empty-sourcepath'),{recursive:true});fs.mkdirSync(w.abs(build+'/raw'),{recursive:true});
const toolCp=[w.abs(buildBase+'/tools'),...asm.map(w.abs)].join(path.delimiter);
w.run('trial-03b-namespace-view',w.java,['-Xmx1024m','-cp',toolCp,'CompilationNamespaceView','build-view','--config',w.abs(w.own+'/namespace-03b.json'),'--input',w.abs('lunar-original.jar'),'--output',w.abs(build+'/namespace-view'),'--tool-source',w.abs(namespaceTool)],['lunar-original.jar',w.own+'/namespace-03b.json',namespaceTool,...asm,...w.files(buildBase+'/tools')]);
const view=w.zipRead(build+'/namespace-view/view.jar');
const cpEntries=[];for(const [n,get] of view){const b=get();if(!n.endsWith('.class')||w.info(b).owner+'.class'!==n)throw Error('namespace view owner mismatch '+n);if(!closure.includes(n))cpEntries.push([n,b]);}
const cp=w.zipWrite(w.own+'/dependencies/namespace3b-compile-classpath.zip',cpEntries);
for(const p of ['summary.json','artifacts.json']) w.write(w.own+'/evidence/namespace-view/trial-03-'+p,w.read(build+'/namespace-view/'+p));
w.write(w.own+'/evidence/namespace-view/trial-03-view.jar',w.read(build+'/namespace-view/view.jar'));
const javacArgs=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose','-sourcepath',w.abs(build+'/empty-sourcepath'),'-classpath',w.abs(w.own+'/dependencies/namespace3b-compile-classpath.zip'),'-d',w.abs(build+'/raw'),w.abs(adaptedPath)];
const compileExit=w.run('trial-03b-target-compile',w.javac,javacArgs,[adaptedPath,w.own+'/dependencies/namespace3b-compile-classpath.zip','lunar-original.jar',verifier,namespaceTool,w.own+'/namespace-03b.json'],[0,1]);
const rawArchive=w.zipStage('trial-03b-raw',build+'/raw');
w.json(w.own+'/evidence/trial-03b/compiler-summary.json',{exit:compileExit,rawSource:{path:rawPath,sha256:w.hash(rawPath)},compilerInput:{path:adaptedPath,sha256:w.hash(adaptedPath)},expected:closure,emitted:rawArchive.entries.map(r=>r.entry).sort(),complete:JSON.stringify(rawArchive.entries.map(r=>r.entry).sort())===JSON.stringify(closure),archive:rawArchive,adaptedChanges:adaptedChanges.length});
let restoreExit=null,strictExit=null,strict=null,restoredArchive=null;
if(rawArchive.entries.length) {
  fs.mkdirSync(w.abs(build+'/restored'),{recursive:true});
  w.run('trial-03b-namespace-restore',w.java,['-Xmx768m','-cp',toolCp,'CompilationNamespaceView','restore','--config',w.abs(w.own+'/namespace-03b.json'),'--input',w.abs(build+'/raw'),'--output',w.abs(build+'/restored'),'--tool-source',w.abs(namespaceTool)],[w.own+'/namespace-03b.json',namespaceTool,...asm,...w.files(build+'/raw'),...w.files(buildBase+'/tools')],[0]);
  restoreExit=0;
  restoredArchive=w.zipStage('trial-03b-restored',build+'/restored/classes');
  const report=build+'/trial-03b.strict.json';
  strictExit=w.run('trial-03b-strict',w.java,['-Xmx512m','-cp',w.abs(buildBase+'/tools'),'RecoveredClassVerifier','--original',w.abs('lunar-original.jar'),'--recompiled',w.abs(build+'/restored/classes'),'--output',w.abs(report)],['lunar-original.jar',verifier,...w.files(build+'/restored/classes'),...w.files(buildBase+'/tools')],[0,1]);
  strict=w.load(report);w.write(w.own+'/evidence/trial-03b/full.strict.json',w.read(report));
}
const emitted=restoredArchive?restoredArchive.entries.map(r=>r.entry).sort():[];
const accepted=compileExit===0&&restoreExit===0&&strictExit===0&&strict&&strict.policy===policy&&strict.selected_scope_matches===true&&strict.selected===emitted.length&&strict.matched===emitted.length&&strict.mismatched===0&&strict.unresolved===0&&strict.original_missing===0&&strict.errors.length===0&&JSON.stringify(emitted)===JSON.stringify(closure);
w.json(w.own+'/evidence/trial-03b/transformation-ledger.json',{namespaceOnly:true,sourceBodyRewritten:false,sourceRepairs:[],identifierBridges:[],aliases,restoredBeforeStrict:true,codeOrFramesGrafted:false,metadataStripped:false,flagsPatched:false});
w.json(w.own+'/evidence/measurement-complete.json',{finishedUtc:new Date().toISOString(),status:accepted?'STRICT_COMPLETE_SOURCE_MATCH':'ZERO_ACCEPTED',baseline:{ordinary:303,adapted:319,union:622},selectedOwner:owner,expectedClosure:closure,rawEmitted:rawArchive.entries.map(r=>r.entry).sort(),emitted,accepted:accepted?emitted:[],ordinary:accepted?emitted.length:0,adapted:0,completeSourceUnits:accepted?1:0,partialUnits:0,mixedUnits:0,targetHypotheses:3,optionalCompleteSubsetCompilations:0,compilerExit,namespaceRestoreExit:restoreExit,strictExit,matched:strict?strict.matched:null,mismatched:strict?strict.mismatched:null,unresolved:strict?strict.unresolved:null,missingOriginal:strict?strict.original_missing:null,errors:strict?strict.errors:[],rawArchive,restoredArchive,compilerClasspath:cp.archive,namespaceAdaptedLineCount:adaptedChanges.length,reason:accepted?'The final complete source hypothesis compiled and strict verification accepted the restored owner closure.':'No complete source unit was accepted; all compiler, namespace and strict receipts are retained.'});
console.log(JSON.stringify({compileExit,restoreExit,strictExit,emitted:emitted.length,accepted:accepted?emitted.length:0}));
