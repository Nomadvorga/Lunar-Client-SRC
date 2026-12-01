const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const root = path.resolve(__dirname,'../../..');
const owned = 'decompiled/agent45-wave2/06-hitbox-recovery';
const build = 'fabric-mod/build/agent45-wave2/06-hitbox-recovery';
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => fs.readFileSync(path.join(root,p));
const json = p => JSON.parse(read(p).toString('utf8'));
const ownJson = p => json(owned+'/'+p);
function put(p,v){const file=path.join(__dirname,p);fs.mkdirSync(path.dirname(file),{recursive:true});fs.writeFileSync(file,JSON.stringify(v,null,2)+'\n',{flag:'wx'});}
function pin(p,expected){const b=read(p),sha256=hash(b);if(expected && sha256!==expected)throw Error('Input drift: '+p);return {path:p,sha256,bytes:b.length};}
function tsv(p){return read(p).toString('utf8').trim().split(/\r?\n/).slice(1).filter(Boolean).map(l=>l.split('\t'));}
const inputs=tsv(owned+'/evidence/input-pins.tsv').map(([p,s])=>pin(p,s));
const admissions=ownJson('evidence/admission-audit.json');
for(const p of admissions.manifests)inputs.push(pin(p.path,p.sha256));
const sourceManifest=ownJson('evidence/source-hypotheses.json');
for(const h of sourceManifest.hypotheses)pin(h.source.path,h.source.sha256);
for(const d of sourceManifest.dependencies){inputs.push(pin(d.donor,d.donorSha256));pin(d.copy.path,d.copy.sha256);}
const h3=ownJson('evidence/h3-results.json');
pin(h3.source.path,h3.source.sha256);
for(const d of h3.dependencyPins){inputs.push(pin(d.donor,d.sha256));pin(d.copy.path,d.copy.sha256);}
const sourcePins=[
 'decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
 'decompiled/render-complete/readable/com/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI.java',
 'decompiled/render-complete/readable/com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java',
 'decompiled/render-complete/readable/com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
];
for(const p of sourcePins)inputs.push({...pin(p),timing:'Terminal pin after orientation/source read; not a pre-read attestation.'});
const closure=tsv(owned+'/evidence/original-closure.tsv').map(([entry,sha256,bytes])=>{pin(owned+'/evidence/original-classes/'+entry,sha256);return {entry,originalSha256:sha256,bytes:Number(bytes)};});
const suppliers=tsv(owned+'/evidence/compiler-suppliers.tsv').map(([entry,sha256])=>pin(owned+'/dependencies/classes/'+entry,sha256));
const h4supplier=ownJson('evidence/h4-supplier.json');
pin(owned+'/dependencies/h4-builder/classes/'+h4supplier.member,h4supplier.supplierSha256);
const blocker=ownJson('evidence/blocker-original-presence.json');
pin(owned+'/evidence/blocker-original-classes/'+blocker.entry,blocker.sha256);
const rawDisassembly=read(owned+'/evidence/commands/original-javap/stdout.txt').toString('utf8').split(/\r?\n/);
let current=null;
const declarations=[];
for(let i=0;i<rawDisassembly.length;i++){
 const line=rawDisassembly[i];
 if(line.startsWith('Classfile ')){const marker='/evidence/original-classes/';const ix=line.indexOf(marker);if(ix<0)throw Error('Unexpected disassembly class path');current={entry:line.slice(ix+marker.length),members:[]};declarations.push(current);}
 if(current && /^  interfaces:/.test(line)){const m=line.match(/interfaces: (\d+), fields: (\d+), methods: (\d+)/);if(!m)throw Error('Class counts not parsed');current.interfaces=Number(m[1]);current.fields=Number(m[2]);current.methods=Number(m[3]);}
 if(current && /^    descriptor: /.test(line)){current.members.push({declaration:rawDisassembly[i-1].trim(),descriptor:line.trim().slice('descriptor: '.length),flags:rawDisassembly[i+1].trim().slice('flags: '.length),disassemblyLine:i+1});}
}
if(declarations.length!==3)throw Error('Closure disassembly incomplete');
for(const c of declarations)if(c.members.length!==c.fields+c.methods)throw Error('Member descriptor inventory incomplete: '+c.entry);
put('evidence/original-declarations.json',{schema:'task06-original-member-descriptors-v1',source:owned+'/evidence/commands/original-javap/stdout.txt',classes:declarations});
const receipts=fs.readdirSync(path.join(__dirname,'evidence/commands')).sort().map(label=>({label,...ownJson('evidence/commands/'+label+'/receipt.json')}));
if(receipts.length!==11)throw Error('Unexpected JDK receipt count '+receipts.length);
const initial=ownJson('evidence/compilation-results.json').results;
const h4=ownJson('evidence/h4-results.json');
const attempts=[...initial,{hypothesis:'h3-bounded-view',compilerExit:h3.compilerExit,emitted:h3.emitted,strictOracle:h3.strictOracle,source:h3.source},{hypothesis:'h4-builder-supplement',compilerExit:h4.compilerExit,emitted:h4.emitted,strictOracle:h4.strictOracle,source:h3.source}].map(a=>{
 const label='javac-'+a.hypothesis;
 const stderr=read(owned+'/evidence/commands/'+label+'/stderr.txt').toString('utf8');
 const errors=Number(stderr.match(/(?:^|\n)(\d+) errors?\r?(?:\n|$)/)?.[1]||0);
 const warnings=Number(stderr.match(/(?:^|\n)(\d+) warnings?\r?(?:\n|$)/)?.[1]||0);
 if(a.compilerExit!==1 || a.emitted.length!==0)throw Error('Report assumption changed: '+label);
 return {...a,errors,warnings,commandReceipt:owned+'/evidence/commands/'+label+'/receipt.json',diagnostics:owned+'/evidence/commands/'+label+'/stderr.txt'};
});
const view=ownJson('namespace/supplier-view/summary.json');
if(view.classEntries!==57 || view.singleBitFlagChanges!==1 || !view.allForwardInverseCanonicalIdentity)throw Error('Unexpected namespace-view scope');
const viewConfig=ownJson('namespace/view-config.json');
if(viewConfig.classEntries.some(e=>closure.some(c=>c.entry===e)))throw Error('Target supplied as compiler dependency');
const currentHashByPath=new Map();for(const p of inputs){if(currentHashByPath.has(p.path) && currentHashByPath.get(p.path)!==p.sha256)throw Error('Conflicting input pin');currentHashByPath.set(p.path,p.sha256);}
put('evidence/setup-qualifications.json',{schema:'task06-setup-and-measurement-qualifications-v1',failures:[{command:"node 'decompiled/agent45-wave2/06-hitbox-recovery/audit-admissions.cjs'",exit:1,message:'TypeError: j.classes is not iterable',stage:'Before admission-audit output; numeric classes schema now handled. No target compiler run.'},{command:'Initial run-tool.cjs original-javap call',exit:1,message:'ENOENT creating evidence/commands/original-javap because parent commands directory was absent',stage:'Before javap spawn. Parent creation repaired, then previously unexecuted javap work ran.'}],preparationTokenFalsePositives:['ineNumberTable','ookup'],realMissingExternalSuppliersSatisfied:['com/google/common/collect/Maps','lombok/Generated'],noCompletedNativeMeasurementReplayed:true,pinTiming:'Initial orientation/source reads precede first current pins; terminal checks are not retrospective timing evidence.'});
put('evidence/terminal-input-checks.json',{schema:'task06-terminal-input-checks-v1',checkedAt:new Date().toISOString(),allRecordedPinsMatch:true,inputs,supplierCopyReadback:suppliers,originalClosureReadback:closure,buildView:{classEntries:view.classEntries,singleBitFlagChanges:view.singleBitFlagChanges,allForwardInverseCanonicalIdentity:view.allForwardInverseCanonicalIdentity},qualification:'Current hash stability and explicit bounded input completeness only; no candidate-equivalence or historical-measurement replay claim.'});
const result={
 schema:'agent45-wave2-task06-hitbox-recovery-v1',task:'06-hitbox-recovery',status:'BLOCKED_COMPILER_DECLARATION_FRONTIER',complete:true,
 summary:'Five isolated full-owner target compilations emitted zero classes. No new recovery/equivalence proof. Exact transitive trait-key compiler declaration frontier retained.',
 ownedPaths:[owned,build],sharedEdits:[],baseline:{admission:'admissions-016',ordinary:331,adapted:332,union:663,targetOverlaps:[],manifestEvidence:owned+'/evidence/admission-audit.json'},
 selectedOwner:admissions.targetOwner,originalArchive:{path:'lunar-original.jar',sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'},originalClosure:closure,originalDeclarations:owned+'/evidence/original-declarations.json',
 proposals:{ordinary:0,adapted:0,union:0,acceptedSourceUnits:0},
 compiler:{executable:'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe',version:read(owned+'/evidence/commands/javac-version/stdout.txt').toString('utf8').trim(),release:17,commonOptions:['-encoding','UTF-8','-g:none','-proc:none','-implicit:none','-Xmaxerrs','200'],sourcepath:'Explicit empty owned directory',sourceManifest:owned+'/evidence/source-hypotheses.json',completeTargetOriginalBytesExcludedFromClasspath:true,supplierCounts:{initial:57,final:58},supplierDeclarationSourcesRebuilt:0,attempts},
 strictOracle:{policy:'resolved-class-structure-v1',source:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',sha256:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',invocations:0,status:'NOT_RUN_NO_EMITTED_CLASSES',reason:'No empty-scope or original-byte self-comparison was substituted for candidate verification.'},
 compilerView:{toolSource:'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',config:owned+'/namespace/view-config.json',summary:owned+'/namespace/supplier-view/summary.json',selectedClasses:57,aliases:viewConfig.aliases,visibility:viewConfig.visibility,allForwardInverseCanonicalIdentity:true,targetClassDefinitionsIncluded:false,restorationInvocations:0},
 blocker:{stage:'H4 subclass type attribution',owner:blocker.entry.slice(0,-6),originalPresent:true,originalSha256:blocker.sha256,originalBytes:blocker.bytes,originalEvidence:owned+'/evidence/blocker-original-presence.json',compilerClasspathContainsBlocker:false,category:'Incomplete bounded compiler-declaration closure; not absent original dependency',inheritedOwner:'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',inheritedMethod:'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',inheritedDescriptor:'(Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;Ljava/util/function/Consumer;)Ljava/lang/Object;',inheritedCodeOffsets:[0,11],evidence:owned+'/evidence/commands/supplier-javap/stdout.txt:2937-2950',diagnostics:owned+'/evidence/commands/javac-h4-builder-supplement/stderr.txt:27-32',nextAction:'In a new bounded attempt add the genuine builder-backed trait-key declaration and inspect its member/generic declaration closure. Preserve all three target identities and original descriptors, compile the complete source, restore compiler aliases only after full emission, then run the unchanged strict oracle over the complete closure.'},
 measurements:{targetCompilations:5,targetClassesEmitted:0,oracleInvocations:0,adapterToolCompilations:1,compilerViewInvocations:1,restorationInvocations:0,disassemblerInvocations:3,compilerVersionInvocations:1,preparationSourceLauncherInvocations:1,retainedJdkReceipts:11,totalJdkChildInvocationsIncludingPreparation:12,knownPreNativeSetupFailures:2,targetOrClientExecutions:0,networkCalls:0,nestedAgents:0,sharedSourceEdits:0},
 commandReceipts:receipts,changedFilesManifest:owned+'/inventory.json',report:owned+'/REPORT.md',
 proof:{newRecoveryOrEquivalenceProof:false,newCompilerBoundaryEvidence:true,completeOwnerSuccess:false,nestedSubsetPromoted:false,descriptorsVerifiedInCandidate:false,originalDescriptorsInventoried:true},
 limitations:['No target class was emitted, so repaired lambda inference and temporary namespace hypotheses have not passed complete type attribution or strict comparison.','All native synthetic field/method names and metadata remain mandatory future comparison requirements.','The final missing supplier exists in the original JAR; this is a stopped bounded declaration frontier, not proof that a supplier is unavailable or that broader recovery is impossible.','Initial pins follow orientation reads; token inventory has two explicitly identified false positives.','Twenty-four annotation-value dependency warnings remain in H4.','No runtime/native/pixel equivalence, JVM verification, whole-client readiness, or original source-text identity is claimed.'],wholeClientReadiness:'UNKNOWN'
};
put('result.json',result);
const files=[];
function inventory(prefix){const p=path.join(root,prefix);if(!fs.existsSync(p))return;for(const e of fs.readdirSync(p,{withFileTypes:true})){const child=prefix+'/'+e.name;if(e.isSymbolicLink())throw Error('Unexpected symlink in owned output');if(e.isDirectory())inventory(child);else if(e.isFile() && child!==owned+'/inventory.json')files.push(pin(child));}}
inventory(owned);inventory(build);files.sort((a,b)=>a.path.localeCompare(b.path));
put('inventory.json',{schema:'task06-owned-files-inventory-v1',ownedPaths:[owned,build],selfExcluded:true,files,counts:{files:files.length,bytes:files.reduce((n,f)=>n+f.bytes,0)},qualification:'All listed files are new task-owned outputs. No shared edits; file integrity and explicit ownership inventory are not a source-equivalence proof.'});
const reportText=read(owned+'/REPORT.md').toString('utf8');
if(!reportText.includes('BLOCKED_COMPILER_DECLARATION_FRONTIER') || !reportText.includes('Zero recovered'))throw Error('Report readback failed');
const check=ownJson('result.json');if(check.measurements.targetCompilations!==5 || check.proposals.union!==0)throw Error('Result readback failed');
for(const f of ownJson('inventory.json').files)pin(f.path,f.sha256);
console.log(JSON.stringify({status:check.status,proposed:check.proposals.union,originalIdentities:closure.length,targetCompilations:5,emitted:0,strictInvocations:0,ownedFiles:files.length,ownedBytes:files.reduce((n,f)=>n+f.bytes,0),reportSha256:hash(read(owned+'/REPORT.md')),resultSha256:hash(read(owned+'/result.json')),inventorySha256:hash(read(owned+'/inventory.json'))},null,2));
