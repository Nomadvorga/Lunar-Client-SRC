// Materialize NEW orchestration from pinned sealed scripts; never invoke historical jobs.
const c=require('./common.cjs');const{fs,path,OWN,E,BUILD,abs,rel,pin,flush,readJson,write,hash}=c;
if(fs.existsSync(path.join(OWN,'prepare.cjs')))throw Error('No materialization replay');
const discovery=readJson(path.join(E,'discovery.json'),'owned source discovery'),reservation=readJson(path.join(E,'reservations.json'),'all frozen/pending exclusions');
const root='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/',render='ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/',resource='ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/';
const choices=[
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','graphics configuration bridge'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRIHCRIRROOHHOHCCHOCIICHHIRRHR','shader program ID contract'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC','graphics enhancement bridge'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/HRIIORRRCCIIHRRIOHOHHIHROCIOHI','custom color bridge'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO','connected texture properties bridge'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','connected texture tile contract'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/OOOIOHCCCRHHIIRHHIORRIOIRORICO','custom item effect/model contract'],
 ['OICHIRCRICRRCCOCCIRIIOCOOHOHCR/RRHICHRIRRRCORIIIOICHIOIROCCRO','shader pass bridge'],
 [render+'OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','beacon rendering bridge'],
 [render+'OICHIRCRICRRCCOCCIRIIOCOOHOHCR','vertex emission bridge'],
 [render+'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','special item renderer contract'],
 ['ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ORRHOCCIOCCOHRHRRCRHRCROROCIOI','map rendering bridge'],
 ['ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH','deferred GUI rendering pipeline contract; no HUD feature/layout behavior'],
 [resource+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC','map texture manager contract'],
 [resource+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','baked model bridge'],
 [resource+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO','baked model builder contract'],
 ['ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI','text formatting code bridge']
];
const chosen=choices.map(([suffix,role])=>{const u=discovery.candidates.find(r=>r.owner===root+suffix);if(!u||u.unsupported||reservation.denied_owners.includes(u.owner)||!u.original_closure.length||/\n(?:extends|implements)\s/.test(u.text))throw Error('Invalid selection '+suffix);return{...u,role,status:'STATIC_PREFLIGHT_ONLY'};});
write(path.join(E,'selection-preflight.json'),{baseline:598,selected:chosen,justification:'H1: NEW supported interfaces without declared internal parents; straight-line default implementations retained exactly. Namespace-only spelling bridge, genuine excluded-selected dependency view. No known framebuffer/image-helper blocker retried.',hypothesis_budget:3,optional_subset_budget:1,known_failures_retried:[]});
const prefix="const c=require('./common.cjs');const{fs,path,ROOT,OWN,E,BUILD,JDK,ORACLE,abs,rel,sha,hash,pin,flush,readJson,write,walk,zipRead,zipWrite,classInfo}=c;\nif(fs.existsSync(path.join(E,'selection.json')))throw Error('No preparation replay');\nfs.mkdirSync(BUILD,{recursive:true});\nconst chosen=readJson(path.join(E,'selection-preflight.json'),'owned preregistered hypothesis').selected;\n";
const old='decompiled/roundtrip-candidates/render-resource-v9/';const prep=pin(old+'prepare.cjs','sealed orchestration template','after initial read; before derivation').toString('utf8');
let body=prep.slice(prep.indexOf("pin('lunar-original.jar'"),prep.indexOf("write(path.join(E,'selection.json')"));
body=body.replace("pin('fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'","pin('fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'");
const tail="write(path.join(E,'selection.json'),{schema:'render-resource-v10-selected-v1',baseline:{ordinary:286,adapted:312,union:598},hypothesis_budget:3,optional_subset_budget:1,selected:chosen,source_unit_count:chosen.length,original_class_count:selected.size,reserved_overlap:[],known_failures_retried:[],parent_policy:'No selected source declares an internal superclass or superinterface; all selected original implementations excluded.'});\nflush();console.log(JSON.stringify({units:chosen.length,classes:selected.size,namespace_entries:view.size,external_entries:external.size,identifier_changes:bridges.reduce((n,x)=>n+x.identifier_changes.length,0)}));\n";
// Preserve raw units before reusing preparation's dependency/tool logic.
const preserve="for(const u of chosen){const b=pin(u.raw,'selected raw source',undefined,u.sha256),dest=path.join(OWN,'sources',u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,b);u.source=rel(dest);u.source_sha256=sha(b);delete u.text;}\n";
fs.writeFileSync(path.join(OWN,'prepare.cjs'),prefix+preserve+body+tail);
for(const name of ['h1.cjs','inverse.cjs']){let text=pin(old+name,'sealed orchestration template','after initial read; before derivation').toString('utf8');text=text.replaceAll('-Xmx768m','-Xmx512m').replace("const flags=['--release'","const flags=['-J-Xmx512m','--release'").replace('Eight new complete unreserved render/resource source units; unchanged raw semantics plus one explicit namespace identifier import bridge; genuine local JDK17 and exact classpath with all eight selected implementations removed','Seventeen NEW complete unreserved rendering/resource bridge contracts; unchanged semantics with audited namespace spelling bridges; genuine dependencies excluding all selected implementations');fs.writeFileSync(path.join(OWN,name),text);}
write(path.join(E,'orchestration-derivation.json'),{templates:['prepare.cjs','h1.cjs','inverse.cjs'].map(n=>({path:old+n,sha256:hash(old+n)})),new_scripts:['prepare.cjs','h1.cjs','inverse.cjs'].map(n=>({path:rel(path.join(OWN,n)),sha256:hash(path.join(OWN,n))})),historical_jobs_replayed:false,edits:['new explicit 17-unit selection','own common module and unique scratch','512 MiB maximum JDK process heaps','new baseline 598','all frozen/pending reservation union']});flush();console.log('materialized '+chosen.length+' NEW units');
