import fs from 'node:fs';
import path from 'node:path';
import {root,scope,evidence,pin,save,label} from './workflow.mjs';
const base='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/';
const candidates=['HRIIORRRCCIIHRRIOHOHHIHROCIOHI','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'].map(p=>base+p);
const reservations=JSON.parse(fs.readFileSync(path.join(root,'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json')));
const rows=[];
for(const owner of candidates){const reserved=reservations.reserved_owners.includes(owner)||reservations.reserved_entries.includes(owner+'.class');const raw=path.join(root,'decompiled/render-complete/raw',owner+'.java');const row={owner,reserved,raw:label(raw)};if(!reserved){pin([raw]);row.sourceText=fs.readFileSync(raw,'utf8');}rows.push(row);}
save(path.join(evidence,'candidate-reconnaissance.json'),{atUtc:new Date().toISOString(),rows});
console.log(JSON.stringify(rows,null,2));
