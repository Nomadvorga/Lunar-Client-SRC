import fs from 'node:fs';
import {S,E,pin,readj,json,zipRead,classInfo,sha} from './workbench.mjs';
pin(process.execPath,'Node workflow runtime','before first Node workflow execution; runtime discovered by shell earlier');
const idx=readj('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json');
const prior=readj('decompiled/roundtrip-candidates/render-math-v7/evidence/render-discovery.json');
const history=readj('decompiled/roundtrip-candidates/render-math-v7/evidence/deduplication.json').historical92.entries;
if(idx.classes.length!==449||history.length!==92)throw Error('Frozen exclusion counts');
const excluded=new Set([...idx.classes.map(x=>x.entry),...history]);
const archive=zipRead('lunar-original.jar');
const candidates=[];
for(const c of prior.candidates){
  if(excluded.has(c.owner+'.class')||c.lines>220)continue;
  if(c.owner.includes('/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'))continue;
  pin(c.source,'raw source discovery input');
  const text=fs.readFileSync(c.source,'utf8'),entry=c.owner+'.class',bytes=archive.get(entry);
  if(!bytes)continue;const info=classInfo(bytes);
  candidates.push({...c,sourceSha256:sha(Buffer.from(text)),originalSha256:sha(bytes),closure:[...archive.keys()].filter(n=>n===entry||n.startsWith(c.owner+'$')&&n.endsWith('.class')),info,text});
}
json(E+'/discovery.json',{frozenOrdinary:251,frozenAdapted:198,frozenUnion:449,historical92:history,excluded:[...excluded].sort(),candidates});
for(const [i,c] of candidates.entries())console.log(JSON.stringify({i,owner:c.owner,lines:c.lines,imports:c.imports,closure:c.closure.length,attrs:c.info.attributes.map(x=>x.name)}));
