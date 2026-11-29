import fs from 'node:fs';
import path from 'node:path';
import {ROOT,OWN,EV,now,hash,sha,rel,save,pin,text,walk,zipRead,command} from './workbench.mjs';
if(fs.existsSync(path.join(OWN,'selection.json')))throw Error('prepared already; no replay');
const owners=[
 'com/moonsworth/lunar/client/util/RCOROIRCCIOOIOHIOICHOHIHCRIRRO',
 'com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
 'com/moonsworth/lunar/client/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
];
const index=JSON.parse(text(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')));
const base=new Set(index.classes.map(x=>x.entry));
const input=path.join(ROOT,'lunar-original.jar');pin([input]);const jar=zipRead(input);
const allPaths=walk(path.join(ROOT,'decompiled/roundtrip-candidates')).filter(x=>!x.startsWith(OWN+path.sep)&&x.endsWith('.java'));
const selected=[];
for(const owner of owners){
 const history=allPaths.filter(p=>rel(p).endsWith('/'+owner+'.java')).map(rel);
 if(history.length)throw Error('previous source selection '+owner+' '+JSON.stringify(history));
 const raw=path.join(ROOT,'decompiled/render-complete/raw',owner+'.java');const s=text(raw);
 const closure=[...jar.keys()].filter(k=>k===owner+'.class'||k.startsWith(owner+'$')&&k.endsWith('.class')).sort();
 if(!closure.length)throw Error('missing original');
 for(const e of closure)if(base.has(e))throw Error('baseline selected '+e);
 const dest=path.join(OWN,'sources/trial-01',owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,fs.readFileSync(raw));
 selected.push({owner,source:rel(dest),raw:rel(raw),raw_sha256:sha(raw),source_sha256:sha(dest),unchanged_raw:true,previous_source_selections:history,
  closure:closure.map(entry=>{const b=jar.get(entry).bytes();return{entry,sha256:hash(b),major:b.readUInt16BE(6),bytes:b.length};})});
}
const jdk8='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot';
const jdk17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const jdk21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const joml='C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.joml/joml/1.10.5/22566d58af70ad3d72308bab63b8339906deb649/joml-1.10.5.jar';
pin([joml,process.execPath,...[jdk8,jdk17,jdk21].flatMap(j=>['release','bin/java.exe','bin/javac.exe','bin/javap.exe',j===jdk8?'src.zip':'lib/src.zip',j===jdk8?'jre/lib/rt.jar':'lib/modules'].map(p=>path.join(j,p)))]);
save(path.join(OWN,'selection.json'),{schema:'render-math-v7-selection',time:now(),selected,baseline:{ordinary:204,adapted:126,total:base.size,index_sha256:sha(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'))},baseline_overlap:[],historical92_boundary:'All selected entries CLIENT-owned com/moonsworth/lunar/client; Apollo option holders are disjoint. Exact holder set checked separately before measurements.',jdk8,jdk17,jdk21,joml,
 excluded:['Apollo common','resources/textures/shaders','HUD layout/context','feature modules','Coordinates','general nonrender utilities','accepted vectors and sizes','previous finite HUD interpreters','type-annotation-only colors','Record-only barriers','prior composite missing CP/pruner rejection'],budgets:{new_target_compiler_hypotheses:3,optional_final_complete_subset:1}});
for(const row of selected){const r=command('original-'+owners.indexOf(row.owner)+'-javap',path.join(jdk17,'bin/javap.exe'),['-v','-p','-c','-s','-classpath',input,row.owner.replaceAll('/','.')]);if(r.status!==0)throw Error('javap failed');}
console.log(JSON.stringify({selection:selected.map(x=>({owner:x.owner,closure:x.closure})),joml},null,2));
