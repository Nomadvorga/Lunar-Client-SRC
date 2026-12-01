const L=require('./lib.cjs'),B=require('./binary.cjs');const S='decompiled/roundtrip-candidates/events-payload-v10/';
const rows=L.json('decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json','sealed prior domain inventory').rows;
const idx=L.json('decompiled/roundtrip-candidates/cycle-index-v8/class-index.json','baseline index');
const ledger=L.json('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json','launch admission ledger');
const reserved=new Set(idx.classes.map(x=>x.entry));function gather(o){if(typeof o==='string'){if(o.startsWith('com/')&&o.endsWith('.class'))reserved.add(o);}else if(o&&typeof o==='object')for(const v of Object.values(o))gather(v);}
gather(L.json('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','prior reservations'));
for(const c of ledger.contributions)gather(L.json(c.path,'admission entries'));
for(const d of ['client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9']){
const dir='decompiled/roundtrip-candidates/'+d+'/';for(const f of ['selection.json','accepted-classes.json','qualified-entries.json','result.json','RESULT.json'])if(L.fs.existsSync(L.abs(dir+f)))gather(L.json(dir+f,'sealed pending selection'));
}
gather(L.json('decompiled/roundtrip-candidates/events-order-v9/selection.json','accepted event selection'));
const candidates=rows.filter(r=>!r.originalClasses.some(x=>reserved.has(x.entry))).map(r=>({...r,sourceBytes:L.fs.statSync(L.abs(r.source)).size}));
L.save(S+'evidence/discovery.json',{reservedEntries:[...reserved].sort(),candidates});
console.log(JSON.stringify(candidates.map(r=>({owner:r.owner.split('/').slice(6).join('/'),decision:r.decision,bytes:r.sourceBytes,classes:r.originalClasses.length,missing:r.missingDirectReferences})),null,2));
