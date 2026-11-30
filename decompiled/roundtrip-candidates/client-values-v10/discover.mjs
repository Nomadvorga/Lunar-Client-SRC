import fs from 'node:fs';
import path from 'node:path';
import {root,own,pin,json,walk,sha,write} from './evidence-lib.mjs';
const prior=root+'/decompiled/roundtrip-candidates/';
for(const p of ['cycle-v10-coordination/README.md','client-values-v9/RESULT.md','client-values-v8/RESULT.md'])pin(prior+p,'required reading already performed','late-first-hash-after-read');
pin(root+'/fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md','required synthesis already read','late-first-hash-after-read');
pin(process.execPath,'Node wrapper runtime','after-wrapper-start-before-target-work');
const archiveBytes=pin(prior+'client-values-v9/archive.mjs','sealed reusable ZIP/class metadata helper before owned copy');
write(own+'/archive.mjs',archiveBytes);
const reserved=new Set();
function collect(v){if(typeof v==='string'&&v.startsWith('com/')&&(v.endsWith('.class')||!v.includes('.'))){reserved.add(v.replace(/\.class$/,'').split('$')[0]);}else if(Array.isArray(v))v.forEach(collect);else if(v&&typeof v==='object')Object.values(v).forEach(collect);}
for(const f of ['cycle-index-v8/class-index.json','coordinator-admissions-v9/admissions-008.json','cycle-v9-coordination/reserved-inputs.json','client-values-v9/selection.json','client-values-v8/selection.json'])collect(JSON.parse(pin(prior+f,'sealed accepted/pending scope exclusions')));
const adm=JSON.parse(fs.readFileSync(prior+'coordinator-admissions-v9/admissions-008.json','utf8'));
for(const c of adm.contributions)collect(JSON.parse(pin(root+'/'+c.path,'sealed accepted contributions')));
for(const f of ['network-rules-v9/selection.json','hud-modules-v9/selection.json','render-resource-v9/selection.json'])if(fs.existsSync(prior+f))collect(JSON.parse(pin(prior+f,'sealed ninth-cycle pending selection')));
const sourceRoot=root+'/decompiled/render-complete/raw';
const rows=[];
for(const p of walk(sourceRoot+'/com/moonsworth/lunar/client/util').filter(p=>p.endsWith('.java'))){
 const owner=path.relative(sourceRoot,p).replaceAll('\\','/').replace(/\.java$/,'');if(reserved.has(owner))continue;
 const b=pin(p,'new util source discovery');const t=b.toString('utf8');const imports=[...t.matchAll(/^import (.*);/gm)].map(m=>m[1]);
 rows.push({owner,path:p,sha256:sha(b),bytes:b.length,imports,clientImports:imports.filter(s=>s.startsWith('com.moonsworth.')||s.startsWith('net.minecraft.')||s.startsWith('org.lwjgl.')),excerpt:t.slice(0,1500)});
}
json(own+'/evidence/discovery.json',{reservedOwners:[...reserved].sort(),unreserved:rows});
console.log(JSON.stringify(rows.filter(c=>c.clientImports.length===0&&c.bytes<22000).map(c=>({owner:c.owner,bytes:c.bytes,imports:c.imports,excerpt:c.excerpt})),null,2));
