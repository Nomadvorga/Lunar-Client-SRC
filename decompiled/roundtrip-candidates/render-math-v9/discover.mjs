import fs from 'node:fs';
import {root,own,read,pin,write,now} from './evidence-lib.mjs';
const reservations=JSON.parse(read('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','mandatory reservations; first full machine read, initial UI prefix read preceded first hash'));
write('evidence/reservations-summary.json',{observedAt:now(),confirmed:reservations.confirmed,reservedEntries:reservations.reserved_entries.length,reservedOwners:reservations.reserved_owners.length,allowances:reservations.allowances});
for(const p of ['decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/RESULT.md','decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/RESULT.md']){const b=pin(p,'relevant sealed research');write('evidence/research-'+p.split('/').at(-2)+'.txt',b.toString('utf8'));}
const map=JSON.parse(read('render-name-map.json','render owner semantic map'));
console.log('MAP',JSON.stringify(map).slice(0,1800));
const sel=JSON.parse(read('decompiled/roundtrip-candidates/render-math-v8/selection.json','sealed previous source selection'));
console.log('OLD UNITS',JSON.stringify(sel.units.map(x=>({keys:Object.keys(x),...x}))).slice(0,6000));
console.log('reservation counts',reservations.reserved_entries.length,reservations.reserved_owners.length);
