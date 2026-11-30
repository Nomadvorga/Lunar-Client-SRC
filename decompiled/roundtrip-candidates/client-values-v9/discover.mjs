import fs from 'node:fs';
import path from 'node:path';
import {root,own,pin,json,walk,sha} from './evidence-lib.mjs';
const reservations=JSON.parse(pin(root+'/decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','conservative reservations'));
const reserved=new Set(reservations.reserved_owners);
const sourceRoot=root+'/decompiled/render-complete/raw';
const files=walk(sourceRoot+'/com/moonsworth/lunar/client/util').filter(p=>p.endsWith('.java'));
const candidates=[];
for(const p of files){
  const owner=path.relative(sourceRoot,p).replaceAll('\\','/').replace(/\.java$/,'');
  if(reserved.has(owner))continue;
  const bytes=pin(p,'unreserved generic utility discovery');const t=bytes.toString('utf8');
  const imports=[...t.matchAll(/^import (.*);/gm)].map(m=>m[1]);
  const clientImports=imports.filter(s=>s.startsWith('com.moonsworth.')||s.startsWith('net.minecraft.')||s.startsWith('org.lwjgl.'));
  candidates.push({owner,path:p,sha256:sha(bytes),bytes:bytes.length,imports,clientImports,nested:(t.match(/\b(class|interface|enum|record) /g)||[]).length,excerpt:t.slice(0,1600)});
}
json(own+'/evidence/discovery.json',{sourceRoot,reservedOwnerCount:reserved.size,filesScreened:files.length,unreserved:candidates});
console.log(JSON.stringify(candidates.filter(c=>c.clientImports.length===0&&c.bytes<18000).map(c=>({owner:c.owner,bytes:c.bytes,imports:c.imports,excerpt:c.excerpt})),null,2));
