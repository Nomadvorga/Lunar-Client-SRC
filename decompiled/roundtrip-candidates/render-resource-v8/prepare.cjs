const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,sha,hash,json,write,walk,pin,run,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(EVIDENCE,'selection.json')))throw Error('Already prepared');
fs.mkdirSync(BUILD,{recursive:true});
const bridge='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/';
const choices=['CCIHRCIHIIRIRCCRORROORHRRRICCC','CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','COCIOCRRHIIRIROIHICIROOIIHCHIR','COOCOOOHIOOOOCHRIRIRORHOHIOCHR','CRHICOOOCRHRIIHHOHHCRHICHIHROC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','HCOOHOOCIIIHOICIOCHCOCCOIIIIIH','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','IHRRIHORRHOCOIOROOCIHROHHCOIRH','OCOCOCCRHCHOHCCHOROCHRHOIIIIRR','OCOIRIOIHHHOOIRICRIOCRORIIOROI','OHICCRROROHOORIOHHOIHIHHIRCOHC','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','OOOIOHCCCRHHIIRHHIORRIOIRORICO','RHRIIIOICIOOICOHOIHHIIRORHORIR','ROHRORIOICHORHHHCRCIIRRHCCCOIR','RRHICHRIRRRCORIIIOICHIOIROCCRO'].map(n=>bridge+n);
choices.push('com/moonsworth/lunar/client/util/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/COOCOOOHIOOOOCHRIRIRORHOHIOCHR','com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/HRIIORRRCCIIHRRIOHOHHIHROCIOHI');
const original=zipRead('lunar-original.jar'),index=json('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const holders=json('decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json').historicalHolderEntries;
if(index.classes.length!==449||holders.length!==92)throw Error('Frozen counts');
const excluded=new Set([...index.classes.map(r=>r.entry),...holders]),selected=[],preflight=[];
for(const owner of choices){
 const raw='decompiled/render-complete/raw/'+owner+'.java';pin([raw]);
 const closure=[...original].filter(([n])=>n===owner+'.class'||n.startsWith(owner+'$')).map(([entry,b])=>({entry,sha256:sha(b),bytes:b.length,info:classInfo(b)}));
 if(!closure.length)throw Error('Missing original owner '+owner);
 const overlap=closure.filter(r=>excluded.has(r.entry));if(overlap.length){preflight.push({owner,reason:'frozen overlap',overlap});continue;}
 const unsupported=closure.flatMap(r=>[...r.info.attributes,...r.info.fields.flatMap(m=>m.attributes),...r.info.methods.flatMap(m=>m.attributes)].filter(a=>a==='Record'||/TypeAnnotations$/.test(a)).map(attribute=>({entry:r.entry,attribute})));
 if(unsupported.length){preflight.push({owner,raw,raw_sha256:hash(raw),reason:'original unsupported attributes; no compiler or oracle claim',unsupported,original_closure:closure});continue;}
 const dest=path.join(OWN,'sources',owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(abs(raw),dest);
 selected.push({owner,raw,raw_sha256:hash(raw),source:rel(dest),source_sha256:hash(dest),original_closure:closure,frozen_overlap:[]});
}
write(path.join(EVIDENCE,'selection.json'),{schema:'render-resource-v8-agent9',baseline:{head:'f6236bd3d781cfab851946397d3eccfc41320677',ordinary:251,adapted:198,union:449,excluded_holders:92},selected,preflight,excluded_known_failures:['v7 image-helper missing-CP pruner rejection','v7 framebuffer outer/synthetic switch real differences','prior composite14frame pruner failure','Record source closures','math/transform and HUD ownership'],new_owner_count:selected.length,original_class_count:selected.reduce((n,u)=>n+u.original_closure.length,0)});
const orig=selected.flatMap(u=>u.original_closure.map(r=>[r.entry,original.get(r.entry)]));
write(path.join(EVIDENCE,'original-archive.json'),zipWrite(path.join(EVIDENCE,'classes/original-selected.zip'),orig));
write(path.join(EVIDENCE,'source-archive.json'),zipWrite(path.join(EVIDENCE,'sources/original-sources.zip'),selected.map(u=>[u.owner+'.java',fs.readFileSync(abs(u.raw))])));
const fact='decompiled/roundtrip-candidates/resource-render-v6/FactExport.java';pin([fact]);
run('javac-version',JDK+'/bin/javac.exe',['-version'],[JDK+'/release',JDK+'/lib/modules']);
run('java-version',JDK+'/bin/java.exe',['-version'],[JDK+'/release',JDK+'/lib/modules']);
run('bootstrap-strict',JDK+'/bin/javac.exe',['--release','17','-proc:none','-g:none','-d',path.join(BUILD,'tools'),abs(ORACLE),abs(fact)],[ORACLE,fact]);
console.log(JSON.stringify({selected:selected.map(u=>u.owner),preflight:preflight.map(u=>({owner:u.owner,reason:u.reason})),classes:orig.length},null,2));
