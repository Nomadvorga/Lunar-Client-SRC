const c=require('./common.cjs');const{fs,path,E,BUILD,rel,pin,flush,readJson,write,walk}=c;
if(fs.existsSync(path.join(E,'discovery.json')))throw Error('No discovery replay');
const reservation=readJson('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','mandatory reservation read; first shell pin 05:22:37.0289603Z','1af9d1e5955c3447f9461da4c34e9eda0d631501c02bd299a332d65acf15272a');
pin('decompiled/roundtrip-candidates/cycle-v9-coordination/README.md','mandatory coordination; first read preceded first shell pin','late-first-read-pin', '0378f529393b52854423340ca344643703a8fd493583d356d6bbd8102532b3ba');
pin('fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md','required research synthesis; initial shell pin before read', 'repeat of recorded pre-read shell pin','0cc9d9870cd4edc825f6e063f0619f3865e63e72b7bea54fe8ad8acf58536eac');
pin(process.execPath,'already-running Node orchestrator','late-environment-observation');
const excluded=new Set(reservation.reserved_owners),rows=[];
for(const p of walk('decompiled/render-complete/raw').filter(p=>p.endsWith('.java'))){
 const owner=path.relative(c.abs('decompiled/render-complete/raw'),p).replaceAll('\\','/').replace(/\.java$/,'');
 if(excluded.has(owner))continue;
 const b=pin(p,'new source discovery: unreserved raw render source'),text=b.toString('utf8');
 if(/org\.lwjgl\.|java\.awt\.image|ImageIO|InputStream|getResourceAsStream|ResourceLocation/.test(text))rows.push({owner,raw:rel(p),bytes:b.length,lines:text.split('\n').length,imports:text.split('\n').filter(s=>s.startsWith('import ')),head:text.split('\n').slice(0,30).join('\n')});
}
flush();write(path.join(E,'discovery.json'),{schema:'render-resource-v9-discovery-v1',utc:new Date().toISOString(),reserved_owner_count:excluded.size,scanned_scope:'unreserved owners only under decompiled/render-complete/raw',candidates:rows});
console.log(JSON.stringify(rows.filter(r=>r.bytes<10000).sort((a,b)=>a.bytes-b.bytes).slice(0,75),null,2));
