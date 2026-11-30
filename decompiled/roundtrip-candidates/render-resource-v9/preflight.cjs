const c=require('./common.cjs');const{fs,path,E,BUILD,abs,rel,sha,hash,pin,flush,readJson,write,zipRead,classInfo}=c;
if(fs.existsSync(path.join(E,'preflight.json')))throw Error('No preflight replay');
const r=readJson('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','reservation');
const v8=readJson('decompiled/roundtrip-candidates/render-resource-v8/evidence/selection.json','explicit conservative reservation of all twenty v8 matches','723125f6950a25232e592a862bfee64ca1ba825dad9a96af536ac0d278d93a4f');
const reserved=new Set([...r.reserved_owners,...r.reserved_entries.map(n=>n.replace(/(?:\$.*)?\.class$/,'')),...v8.selected.map(u=>u.owner),...v8.preflight.map(u=>u.owner)]);
pin('lunar-original.jar','original static byte witness','before-ZIP-inspection','6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const original=zipRead('lunar-original.jar');
const root='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/';
const choices=[
 root+'ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRIHCRIRROOHHOHCCHOCIICHHIRRHR',
 root+'CRHICOOOCRHRIIHHOHHCRHICHIHROC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
 root+'CRHICOOOCRHRIIHHOHHCRHICHIHROC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
 root+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
 root+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
 root+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR',
 root+'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
 root+'COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
 root+'ORRHOCCIOCCOHRHRRCRHRCROROCIOI/COCICIOHOOIIHHHIRCHORHIIHOHRIR',
 'com/moonsworth/lunar/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
];
const rows=choices.map(owner=>{
 const raw='decompiled/render-complete/raw/'+owner+'.java';
 if(reserved.has(owner))return{owner,status:'RESERVED_NO_TRIAL'};
 if(!fs.existsSync(abs(raw)))return{owner,status:'NO_RAW_SOURCE'};
 const b=pin(raw,'candidate source preflight'),text=b.toString('utf8');
 const closure=[...original].filter(([n])=>n===owner+'.class'||n.startsWith(owner+'$')).map(([entry,b])=>({entry,sha256:sha(b),bytes:b.length,info:classInfo(b)}));
 return{owner,raw,sha256:sha(b),text,original_closure:closure,status:'STATIC_PREFLIGHT_ONLY'};
});
const research='decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md';pin(research,'research source/compiler constraint guidance','repeat of shell pin before first read','387bbdfea66cf1afc35831d893d971154a6df3cd4fdae2bf223cfbbf61cf8071');
write(path.join(E,'preflight.json'),{schema:'render-resource-v9-preflight-v1',reserved_owner_count:reserved.size,discovery_limitation:'First discovery used reservation.reserved_owners only. Final preflight additionally reserves entry-derived owners and every selected or excluded v8 owner. Discovery rows are not selected work.',candidates:rows});
flush();for(const row of rows)console.log(JSON.stringify(row,null,2));
