'use strict';
const h=require('./proof.cjs');const {fs,path,ROOT,OWN,BUILD,walk,hash,write,rel,json,zipRead,classInfo}=h;
const before=path.join(OWN,'protected-before.json');if(fs.existsSync(before))throw Error('Preparation already recorded');
const roots=['decompiled/roundtrip-candidates/apollo-public','decompiled/roundtrip-candidates/apollo-public-v2','decompiled/roundtrip-candidates/apollo-public-v3','decompiled/roundtrip-candidates/apollo-public-v4','decompiled/roundtrip-candidates/apollo-api-v5','decompiled/roundtrip-candidates/apollo-api-frame-v5','decompiled/render-complete/raw/com/lunarclient/apollo'];
const files=roots.flatMap(r=>walk(path.join(ROOT,r)));
const docs=['apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-api-v5','apollo-api-frame-v5','FIFTH-CYCLE'];
for(const d of docs)files.push(path.join(ROOT,'fabric-mod/docs/deobfuscation/roundtrip',d+'.md'));
for(const f of ['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json','decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json','decompiled/roundtrip-candidates/adapted-cycle-index-v5/adapted-class-index.json','decompiled/roundtrip-candidates/cycle-v6-coordination/README.md'])files.push(path.join(ROOT,f));
for(const f of [h.JAVA,h.JAVAC,h.JAVAP,path.join(path.dirname(h.JAVAC),'../lib/tools.jar'),path.join(path.dirname(h.JAVAC),'../jre/lib/rt.jar'),process.execPath])files.push(path.resolve(f));
const pins=[...new Set(files)].sort().map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size}));
write(before,{schema:'apollo-contracts-v6-protected-before',note:'Captured before metadata inspection and target experiments. Earlier doc/raw reads preceded this pin; no mutation occurred.',inputs:pins});
const original=zipRead(path.join(ROOT,'lunar-original.jar'));
const raw=path.join(ROOT,'decompiled/render-complete/raw');
const prior=new Set();for(const r of roots.slice(0,5)){const base=path.join(ROOT,r,'sources');for(const p of walk(base))if(p.endsWith('.java'))prior.add(path.relative(base,p).replaceAll('\\','/'));}
const ordinary=json(path.join(ROOT,'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'));
const adapted=json(path.join(ROOT,'decompiled/roundtrip-candidates/adapted-cycle-index-v5/adapted-class-index.json'));
write(path.join(OWN,'evidence/baseline-shape.json'),{ordinaryKeys:Object.keys(ordinary),adaptedKeys:Object.keys(adapted)});
const available=[];for(const p of walk(path.join(raw,'com/lunarclient/apollo'))){const source=path.relative(raw,p).replaceAll('\\','/');if(!source.endsWith('.java')||source.match(/\/(common|util|option|options|mods|relocate|internal|v1)\//)||prior.has(source))continue;const stem=source.slice(0,-5),classes=[...original].filter(([n])=>n===stem+'.class'||n.startsWith(stem+'$')&&n.endsWith('.class')).map(([entry,b])=>({entry,...classInfo(b)}));available.push({source,sha256:hash(p),classes,disposition:source.includes('/event/')?'NEIGHBOR_EVENT_SCOPE_NOT_SELECTED':'SCREENED_NOT_YET_SELECTED'});}
const retry='com/lunarclient/apollo/module/ApolloModule.java';const rb=original.get(retry.replace('.java','.class'));
available.push({source:retry,sha256:hash(path.join(raw,retry)),classes:[{entry:retry.replace('.java','.class'),...classInfo(rb)}],disposition:'MATERIAL_NEW_SOURCE_HYPOTHESIS: assignment-expression returns restore dup_x1 cached getters; no previous code or frame output reused'});
write(path.join(OWN,'evidence/preselection-metadata.json'),available);
console.log(JSON.stringify({pins:pins.length,rawCandidates:available.map(s=>({source:s.source,classes:s.classes.length,unsupported:s.classes.flatMap(c=>c.unsupported),disposition:s.disposition})),baselineShape:Object.keys(adapted)},null,2));
