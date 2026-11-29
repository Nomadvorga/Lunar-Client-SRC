const w=require('./workflow.cjs');
const owners=[w.V+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',w.V+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',w.V+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',w.I+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',w.I+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',w.X+'/OHICCRROROHOORIOHHOIHIHHIRCOHC',w.X+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'];
const ordinary=w.load('decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'),adapted=w.load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json');
const baseline=JSON.stringify({ordinary:ordinary.ordinary_entries,adapted:adapted.cumulative_adapted_entries});
if(ordinary.unique_ordinary_matches!==192)throw Error('ordinary baseline');
const overlap=owners.filter(o=>baseline.includes(o+'.class'));if(overlap.length)throw Error('duplicate '+overlap);
w.json(w.own+'/evidence/baseline-dedup-initial.json',{ordinaryCount:192,adaptedCount:41,ordinary:w.rec('decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'),adapted:w.rec('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'),selected:owners.map(o=>o+'.class'),overlap});
w.setup(owners);
w.trial('01',owners,'Genuinely new seven-source HUD content/visibility/composition scope. Existing namespace view extended to three exact additional dependency owners (component value, contract and generic delegate) so their package children can be compiled with original dependency bytes. No accepted source is compiled; no source body change in trial 01.');
