import fs from 'node:fs';
import {root,own,pin,json,sha,write} from './evidence-lib.mjs';
import {unzip,exact,metadata,archive} from './archive.mjs';
const d=JSON.parse(fs.readFileSync(own+'/evidence/discovery.json','utf8'));
const prior=JSON.parse(pin(root+'/decompiled/roundtrip-candidates/client-values-v9/accepted-entries.json','complete pending client values identities'));
const pending=new Set(prior.entries.map(e=>e.owner));
const jar=pin(root+'/lunar-original.jar','canonical original archive before static inspection');
if(sha(jar)!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw Error('Original pin');
const entries=unzip(jar),rows=[];
for(const c of d.unreserved){
 const closure=entries.filter(e=>e.name===c.owner+'.class'||e.name.startsWith(c.owner+'$')&&e.name.endsWith('.class')).map(e=>{const b=exact(entries,e.name);return {entry:e.name,sha256:sha(b),bytes:b.length,metadata:metadata(b)};});
 const unsupported=closure.flatMap(e=>e.metadata.unsupported.map(a=>({entry:e.entry,...a})));
 rows.push({...c,pending:pending.has(c.owner),closure,unsupported});
}
json(own+'/evidence/static-screen.json',{originalSha256:sha(jar),rows});
console.log(JSON.stringify(rows.map(r=>({owner:r.owner,bytes:r.bytes,pending:r.pending,closure:r.closure.length,unsupported:r.unsupported.length,clientImports:r.clientImports,imports:r.imports})),null,2));
