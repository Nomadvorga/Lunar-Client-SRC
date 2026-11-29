'use strict';
const h=require('./proof.cjs');const {fs,path,ROOT,OWN,BUILD,hash,sha,write,rel,json,zipRead,command}=h;
if(fs.existsSync(path.join(OWN,'selection.json')))throw Error('Already selected');
const supplement=['fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'];
write(path.join(OWN,'evidence/supplemental-protected-before.json'),{inputs:supplement.map(p=>({path:p,sha256:hash(path.join(ROOT,p)),bytes:fs.statSync(path.join(ROOT,p)).size}))});
const before=json(path.join(OWN,'protected-before.json')).inputs;
for(const [p,expected] of [['lunar-original.jar','6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'],['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991']])if(hash(path.join(ROOT,p))!==expected)throw Error('Protected identity');
// Carry only generic tools, authenticated by the prior sealed terminal inventory.
const old=path.join(ROOT,'decompiled/roundtrip-candidates/apollo-api-frame-v5');
const oldInv=json(path.join(old,'inventory.json'));
const toolCopies=[];
for(const suffix of ['tools/unchanged-precompiled-tools.jar','tools/source/PruneDeadFrameLocals.java','tools/source/RecoveredClassVerifier.java','dependencies/asm-9.8.jar','dependencies/asm-analysis-9.8.jar','dependencies/asm-tree-9.8.jar']){
  const source=path.join(old,suffix);if(!fs.existsSync(source))continue;
  const prior=oldInv.files.find(f=>f.path===rel(source));if(!prior||prior.sha256!==hash(source))throw Error('Sealed tool mismatch '+suffix);
  const dest=path.join(OWN,suffix);write(dest,fs.readFileSync(source));toolCopies.push({source:rel(source),sourceSha256:hash(source),destination:rel(dest),sha256:hash(dest)});
}
// Byte-identical source snapshots accompany the authentic precompiled closure.
for(const source of ['PruneDeadFrameLocals','RecoveredClassVerifier']){const p=path.join(ROOT,'fabric-mod/tools/deobfuscation',source+'.java');write(path.join(OWN,'tools/source',source+'.java'),fs.readFileSync(p));}
write(path.join(OWN,'evidence/tool-carry.json'),{priorInventory:{path:rel(path.join(old,'inventory.json')),sha256:hash(path.join(old,'inventory.json'))},copies:toolCopies,compilerReplayed:false,oracleReplayed:false,scope:'Precompiled generic helpers only; no historical target bytes carried',toolClasses:[...zipRead(path.join(OWN,'tools/unchanged-precompiled-tools.jar'))].map(([entry,b])=>({entry,sha256:sha(b)}))});
const sources=['com/lunarclient/apollo/player/AbstractApolloPlayer.java','com/lunarclient/apollo/stats/ApolloStatsManager.java','com/lunarclient/apollo/stats/ApolloStatsThread.java','com/lunarclient/apollo/module/ApolloModule.java'];
const screen=json(path.join(OWN,'evidence/preselection-metadata.json'));const ordinary=new Set(json(path.join(ROOT,'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json')).ordinary_entries),adapted=new Set(json(path.join(ROOT,'decompiled/roundtrip-candidates/adapted-cycle-index-v5/adapted-class-index.json')).cumulative_adapted_entries);
const original=zipRead(path.join(ROOT,'lunar-original.jar'));const selected=sources.map(s=>{const row=screen.find(r=>r.source===s);if(!row||row.classes.some(c=>c.unsupported.length||ordinary.has(c.entry)||adapted.has(c.entry)||c.entry.includes('/mods/impl/')))throw Error('Selection guard');const raw=path.join(ROOT,'decompiled/render-complete/raw',s),dest=path.join(OWN,'sources',s);write(dest,fs.readFileSync(raw));return {...row,candidate:rel(dest),candidateSha256:hash(dest)};});
write(path.join(OWN,'selection.json'),{schema:'apollo-contracts-v6-frozen-selection',sources:selected,budget:{maximumExploratoryCompilations:3,maximumFinalNewPassingSubset:1},materialNewHypothesis:{'module/ApolloModule.java':'Replace cached getter assignment then reload with return (this.field = expression); this preserves semantics while reproducing original dup_x1/max_stack, as diagnosed in v4. Definition frames remain measured, not presumed fixed.'},newScope:'Three previously uncompiled player/stats implementation sources. No event neighbor, common/util/options, protobuf or baseline identity selected.'});
const names=selected.flatMap(s=>s.classes.map(c=>c.entry.slice(0,-6).replaceAll('/','.')));
const r=command('original-javap',h.JAVAP,['-classpath',path.join(ROOT,'lunar-original.jar'),'-p','-c','-s','-verbose',...names],path.join(OWN,'evidence/inspection'));if(r.exit!==0)throw Error('Original javap failed');
for(const cmd of [['javac-version',h.JAVAC,['-version']],['java-version',h.JAVA,['-version']]])command(...cmd,path.join(OWN,'evidence/versions'));
console.log(JSON.stringify({selected:sources,originalJavapExit:r.exit,toolCopies:toolCopies.length,ordinaryBaseline:ordinary.size,adaptedBaseline:adapted.size}));
