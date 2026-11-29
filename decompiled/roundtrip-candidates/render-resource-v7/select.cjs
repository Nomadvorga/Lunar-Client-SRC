const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,hash,sha,json,write,pin,run,zipRead}=c;
if(fs.existsSync(path.join(EVIDENCE,'selection.json')))throw Error('Selection exists');
const texture='com/moonsworth/lunar/client/util/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/';
const support='com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/';
const wanted=[
 ...['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','HRIIORRRCCIIHRRIOHOHHIHROCIOHI','OOOIOHCCCRHHIIRHHIORRIOIRORICO','OCOCOCCRHCHOHCCHOROCHRHOIIIIRR','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'].map(n=>texture+n),
 ...['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','HCOOHOOCIIIHOICIOCHCOCCOIIIIIH','ROHRORIOICHORHHHCRCIIRRHCCCOIR','RRHICHRIRRRCORIIIOICHIOIROCCRO','OOOIOHCCCRHHIIRHHIORRIOIRORICO','HRIIORRRCCIIHRRIOHOHHIHROCIOHI'].map(n=>support+n),
 'com/moonsworth/lunar/client/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
 'com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
];
const rawPaths=wanted.map(o=>'decompiled/render-complete/raw/'+o+'.java');pin(rawPaths);
const original=zipRead('lunar-original.jar'),base=json('decompiled/roundtrip-candidates/cycle-index-v6/class-index.json').classes,holders=json('decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json').historicalHolderEntries;
const excluded=new Set([...base.map(r=>r.entry),...holders]);const selected=[],preflight=[];
for(let i=0;i<wanted.length;i++){
 const owner=wanted[i],raw=rawPaths[i],closure=[...original.keys()].filter(n=>n===owner+'.class'||n.startsWith(owner+'$')).sort();
 if(!closure.length)throw Error('No original '+owner);const overlap=closure.filter(n=>excluded.has(n));
 if(overlap.length){preflight.push({owner,raw,reason:'frozen identity overlap',overlap});continue;}
 run('inspect-original-'+String(i+1).padStart(2,'0'),`${JDK}/bin/javap.exe`,['-classpath',abs('lunar-original.jar'),'-c','-p','-s','-v',owner.replaceAll('/','.')],['lunar-original.jar']);
 const disasm=fs.readFileSync(path.join(EVIDENCE,'inspect-original-'+String(i+1).padStart(2,'0')+'-stdout.log'),'utf8');
 if(/Runtime(?:Invisible|Visible)TypeAnnotations:|^Record:/m.test(disasm)) {preflight.push({owner,raw,reason:'unsupported original Record or type-annotation attribute; no target compilation',closure});continue;}
 const source=path.join(OWN,'sources',owner+'.java');fs.mkdirSync(path.dirname(source),{recursive:true});fs.copyFileSync(abs(raw),source);
 selected.push({owner,raw,raw_sha256:hash(raw),source:rel(source),source_sha256:hash(source),original_closure:closure.map(entry=>({entry,sha256:sha(original.get(entry)),bytes:original.get(entry).length})),ordinary_baseline_overlap:[],adapted_baseline_overlap:[],historical_holder_overlap:[]});
}
write(path.join(EVIDENCE,'selection.json'),{schema:'render-resource-v7-new-source-selection',selected,preflight,baseline:{ordinary:204,adapted:126,historical_holders:92},scope_exclusions:['math/color classes including Matrix4f interface and float-array scratch utility','HUD editor/modules','input controls','Apollo','prior accepted render base/callbacks','v6 render buffer and texture alpha units','known composite14frame/pruner missing-CP scope','prior unsupported color type-annotation case','NanoVG record closure'],original_only_dependency_presence:[...original.keys()].filter(n=>n.startsWith('com/moonsworth/lunar/ichor/')).length});
run('compiler-version',`${JDK}/bin/javac.exe`,['-version'],[`${JDK}/release`,`${JDK}/lib/modules`]);
run('runtime-version',`${JDK}/bin/java.exe`,['-version'],[`${JDK}/release`,`${JDK}/lib/modules`]);
console.log(JSON.stringify({selected:selected.map(x=>x.owner),preflight},null,2));
