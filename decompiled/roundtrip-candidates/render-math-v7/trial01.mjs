import fs from 'node:fs';
import path from 'node:path';
import {ROOT,OWN,EV,now,hash,sha,rel,save,pin,text,walk,zipRead,zipWrite,classOwner,command} from './workbench.mjs';
const selection=JSON.parse(fs.readFileSync(path.join(OWN,'selection.json')));
const build=path.join(ROOT,'fabric-mod/build/render-math-v7-proof');
if(fs.existsSync(path.join(EV,'trial-01-javac-command.json')))throw Error('target trial already attempted; no replay');
fs.mkdirSync(build,{recursive:true});
const hypothesis=path.join(OWN,'HYPOTHESES.md');
const holderPath=path.join(ROOT,'decompiled/roundtrip-candidates/apollo-protobuf-v6/selection.json');
const holders=JSON.parse(text(holderPath)).historical92_entries;
if(holders.length!==92||new Set(holders).size!==92)throw Error('holder count');
const overlaps=selection.selected.flatMap(x=>x.closure.map(c=>c.entry)).filter(e=>holders.includes(e));if(overlaps.length)throw Error('holder overlap');
save(path.join(EV,'deduplication.json'),{baseline:selection.baseline,selected:selection.selected.flatMap(x=>x.closure.map(c=>c.entry)),baseline_overlap:[],historical92:{path:rel(holderPath),sha256:sha(holderPath),entries:holders},historical_overlap:overlaps,concurrent_v7_not_baseline:true});
const jar=zipRead(path.join(ROOT,'lunar-original.jar'));
const wanted=[...jar.keys()].filter(x=>x.startsWith('javax/vecmath/')&&x.endsWith('.class')).sort();
function guard(names,all,read){
 if(new Set(names).size!==names.length)throw Error('duplicate selected owner');
 for(const e of names){if(!/^javax\/vecmath\/[A-Za-z0-9_$]+\.class$/.test(e))throw Error('unexpected dependency ownership');
  if(all.some(k=>/^META-INF\/versions\/\d+\//.test(k)&&k.replace(/^META-INF\/versions\/\d+\//,'')===e))throw Error('ambiguous multi-release dependency');
  if(!all.includes(e))throw Error('missing exact donor entry');if(classOwner(read(e))+'.class'!==e)throw Error('internal ownership mismatch');
 }
}
const controls=[];
function reject(name,f){let error;try{f();}catch(e){error=String(e);}if(!error)throw Error('missing rejection '+name);controls.push({name,rejected:true,error});}
const all=[...jar.keys()],get=e=>jar.get(e).bytes();
reject('duplicate selected Vecmath owner',()=>guard([wanted[0],wanted[0]],all,get));
reject('client owner forbidden in Vecmath view',()=>guard([selection.selected[0].owner+'.class'],all,get));
reject('multi-release ambiguity forbidden',()=>guard([wanted[0]],[...all,'META-INF/versions/17/'+wanted[0]],get));
reject('mislabeled Vecmath donor bytes forbidden',()=>guard([wanted[0]],all,e=>get(wanted[1])));
guard(wanted,all,get);
save(path.join(EV,'dependency-view-controls.json'),{implementation:rel(path.join(OWN,'trial01.mjs')),implementation_sha256:sha(path.join(OWN,'trial01.mjs')),controls,positive_exact_owners:wanted.length,targets_loaded:false});
const dep=path.join(OWN,'dependencies/vecmath-exact.jar');
const depReceipt=zipWrite(dep,wanted.map(e=>[e,get(e)]));
save(path.join(EV,'dependency-view.json'),{donor:'lunar-original.jar',donor_sha256:sha(path.join(ROOT,'lunar-original.jar')),selection_rule:'Explicit exact owner list below; all javax.vecmath binary library owners only. No client classes or whole donor appended.',...depReceipt,duplicate_names:0,multi_release_ambiguities:0,unexpected_owners:0});
const toolSource=path.join(ROOT,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const tools=path.join(build,'tools'),classes=path.join(build,'trial-01-classes'),empty=path.join(build,'empty-sourcepath');
fs.mkdirSync(empty,{recursive:true});
pin([toolSource,selection.joml]);
const toolCompile=command('tool-compile',path.join(selection.jdk17,'bin/javac.exe'),['--release','17','-proc:none','-implicit:none','-g:none','-d',tools,toolSource]);
if(toolCompile.status!==0)throw Error('tool compiler failed; no target compilation');
save(path.join(EV,'tool-classes.json'),{source:rel(toolSource),source_sha256:sha(toolSource),classes:walk(tools).map(p=>({path:rel(p),sha256:sha(p)}))});
const sources=selection.selected.map(x=>path.join(ROOT,x.source));
const spec={hypothesis:rel(hypothesis),hypothesis_sha256:sha(hypothesis),sources:sources.map(p=>({path:rel(p),sha256:sha(p)})),tools:[toolSource,...walk(tools)].map(p=>({path:rel(p),sha256:sha(p)})),dependencies:[dep,selection.joml].map(p=>({path:rel(p),sha256:sha(p)})),jdk_release:sha(path.join(selection.jdk17,'release')),jdk_modules:sha(path.join(selection.jdk17,'lib/modules')),jdk_source:sha(path.join(selection.jdk17,'lib/src.zip')),driver:{path:rel(path.join(OWN,'trial01.mjs')),sha256:sha(path.join(OWN,'trial01.mjs'))},workbench_sha256:sha(path.join(OWN,'workbench.mjs'))};save(path.join(EV,'trial-01-spec.json'),spec);
const compile=command('trial-01-javac',path.join(selection.jdk17,'bin/javac.exe'),['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',empty,'-classpath',[dep,selection.joml].join(path.delimiter),'-d',classes,...sources]);
const emitted=walk(classes).filter(p=>p.endsWith('.class')).map(p=>({entry:path.relative(classes,p).replaceAll('\\','/'),sha256:sha(p),bytes:fs.statSync(p).size,owner:classOwner(fs.readFileSync(p))}));
const expected=selection.selected.flatMap(x=>x.closure.map(c=>c.entry)).sort();
save(path.join(EV,'trial-01-emitted-inventory.json'),{compiler_exit:compile.status,emitted,expected,missing:expected.filter(e=>!emitted.some(c=>c.entry===e)),unexpected:emitted.filter(c=>!expected.includes(c.entry)),scope_complete:JSON.stringify(expected)===JSON.stringify(emitted.map(x=>x.entry).sort())});
const archive=zipWrite(path.join(EV,'trial-01-all-emitted-and-tool-classes.zip'),[...walk(classes),...walk(tools)].filter(p=>p.endsWith('.class')).map(p=>[path.relative(build,p).replaceAll('\\','/'),fs.readFileSync(p)]));save(path.join(EV,'trial-01-archive-readback.json'),archive);
if(emitted.length){const strict=command('trial-01-strict',path.join(selection.jdk17,'bin/java.exe'),['-cp',tools,'RecoveredClassVerifier','--original',path.join(ROOT,'lunar-original.jar'),'--recompiled',classes,'--output',path.join(EV,'trial-01-strict.json')]);console.log(JSON.stringify({compiler_exit:compile.status,strict_exit:strict.status,emitted:emitted.length,archive:archive.sha256}));}
else console.log(JSON.stringify({compiler_exit:compile.status,emitted:0}));
