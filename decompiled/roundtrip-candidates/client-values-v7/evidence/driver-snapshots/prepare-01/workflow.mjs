import fs from 'node:fs';
import path from 'node:path';
import {root,own,ev,jdk,hash,hashBytes,walk,write,json,pin,read,invoke,zipRead,zipWrite} from './io.mjs';
const mode=process.argv[2],util='decompiled/render-complete/raw/com/moonsworth/lunar/client/util';
const names=['COCIOCRRHIIRIROIHICIROOIIHCHIR','CORCRIRHROCICICHRHCIRCIHRHCIIO','HRCICCIHHCRCROOIHHCIIHRHOIHOOI','OIICCOCCCHHRCRHHHOHIRROICCOHCH','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','RIHCHRHCOIHIIOIRIHOROCOCCCROHH','IIOCHICCOCIOOHOOIRIROHRHHIOIHH','RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI'];
const original='lunar-original.jar',oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
if(mode==='prepare'){
 if(fs.existsSync(ev+'/selection.json'))throw Error('No preparation replay');
 const base=['decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',original,oracle,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json','decompiled/roundtrip-candidates/cycle-index-v6/native-disposition-and-failure-facts.json','fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md','decompiled/roundtrip-candidates/client-values-v6/RESULT.md','decompiled/roundtrip-candidates/client-values-v6/selection.json','decompiled/roundtrip-candidates/client-values-v6/source-justification.md','decompiled/roundtrip-candidates/client-values-v6/evidence/discovery.json','decompiled/roundtrip-candidates/client-values-v6/evidence/scope-boundaries.json','decompiled/roundtrip-candidates/client-values-v6/evidence/dependency.json','decompiled/roundtrip-candidates/client-values-v6/evidence/jdk17-javac-version.invocation.json','decompiled/roundtrip-candidates/client-values-v6/workflow.mjs','decompiled/roundtrip-candidates/dependency-inputs-v5/RESULT.md',process.execPath,...['bin/java.exe','bin/javac.exe','bin/javap.exe','release','lib/modules','lib/jrt-fs.jar','lib/jvm.cfg','bin/server/jvm.dll'].map(p=>jdk+'/'+p)];
 base.forEach(p=>pin(p));
 if(hash(original)!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'||hash(oracle)!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Frozen input pin');
 const baseline=JSON.parse(read(base[3])),old=JSON.parse(read(base[7]));
 const facts=JSON.parse(read(base[4]));let historical=[];
 function find(o){if(o&&typeof o==='object'){if(Array.isArray(o.historical92_entries)&&o.historical92_entries.length===92)historical=o.historical92_entries;Object.values(o).forEach(find);}}find(facts);
 if(baseline.classes.length!==330||historical.length!==92||old.closureCount!==12)throw Error('Exclusion counts');
 const exclude=new Set([...baseline.classes.map(c=>c.entry),...historical,...old.sources.flatMap(s=>s.closure.map(c=>c.entry))]);
 const inventory=fs.readdirSync(util).filter(n=>n.endsWith('.java')).map(n=>{const p=util+'/'+n,t=read(p);return{source:p,sha256:hash(p),length:t.length,entry:p.slice('decompiled/render-complete/raw/'.length).replace(/\.java$/,'.class'),imports:[...t.matchAll(/^import (.*);/gm)].map(x=>x[1]),record:/extends Record/.test(t),selected:names.includes(n.slice(0,-5)),text:t};});
 json(ev+'/original-utility-inventory.json',inventory);
 const prior=JSON.parse(read('decompiled/roundtrip-candidates/client-values-v6/evidence/discovery.json'));
 const collisions=[];
 function scan(p){for(const x of fs.readdirSync(p,{withFileTypes:true})){const q=p+'/'+x.name;if(x.isDirectory()){if(!/payload|proof-workspace|verified-source-bundle|node_modules|client-values-v7/.test(x.name))scan(q);}else if(x.isFile()&&q.endsWith('.java')){const suffix=q.split('/com/')[1];if(suffix&&names.some(n=>suffix==='moonsworth/lunar/client/util/'+n+'.java')){pin(q,'before source-collision read');collisions.push({path:q,sha256:hash(q)});}}}}
 scan('decompiled/roundtrip-candidates');
 json(ev+'/prior-dispositions.json',{frozenBaseline:{path:base[3],sha256:hash(base[3]),ordinary:204,adapted:126,total:330},historical92:historical,excludedClientValuesV6:old.sources.map(s=>({source:s.source,entries:s.closure.map(c=>c.entry)})),v6Qualification:'Two ordinary nested identities have adapted outers; six complete ordinary source units and four mixed/adapted units. None selected here.',selectedPriorDiscovery:prior.candidates.filter(c=>names.some(n=>c.path.endsWith('/'+n+'.java'))).map(c=>({path:c.path,disposition:'Previously read-only screened, no source compiler scope selected in v6',sourceHash:hash(c.path)})),priorExactUtilitySourceCopies:collisions,scope:'Historical candidate file paths, excluding payload/proof-workspace/verified-source-bundle copies; distinct same basename packages are not ownership collisions.',noReplay:true});
 if(collisions.length)throw Error('Previously compiled-source collision needs review');
 const jar=zipRead(original),selection=[];
 for(const n of names){const entry='com/moonsworth/lunar/client/util/'+n+'.class',stem=entry.slice(0,-6),source=util+'/'+n+'.java',closure=[];
  const entries=[...jar.keys()].filter(e=>e===entry||e.startsWith(stem+'$')&&e.endsWith('.class')).sort();
  if(!entries.length)throw Error('Missing original '+n);
  for(const e of entries){if(exclude.has(e))throw Error('Excluded '+e);const b=jar.get(e).bytes(),label=e.slice(e.lastIndexOf('/')+1,-6),r=invoke(label,jdk+'/bin/javap.exe',['-v','-p','-c','-classpath',path.resolve(original),e.slice(0,-6).replaceAll('/','.')],ev+'/original-disassembly');
   if(r.status!==0)throw Error('Original javap');closure.push({entry:e,sha256:hashBytes(b),bytes:b.length,major:b.readUInt16BE(6),unsupportedMetadata:/\b(?:RuntimeVisibleTypeAnnotations|RuntimeInvisibleTypeAnnotations|Record):/.test(r.stdout),disassembly:ev+'/original-disassembly/'+label+'.stdout.log'});
  }selection.push({source,sourceSha256:hash(source),entry,closure});
 }
 json(ev+'/selection.json',{sources:selection,closureCount:selection.reduce((n,s)=>n+s.closure.length,0),overlap:[],ownership:'General client util exact package only; excluded Apollo, HUD, events/lifecycle/input/resource/render math/network/session/configuration. Lazy Supplier is a general value container; no client lifecycle callbacks.',hypothesesBudget:3,optionalCompletePassingSubset:1});
 invoke('jdk-version',jdk+'/bin/java.exe',['-version']);invoke('javac-version',jdk+'/bin/javac.exe',['-version']);
 json(ev+'/setup-observations.json',{preparationCommand:'node decompiled/roundtrip-candidates/client-values-v7/workflow.mjs prepare',observedShellProbes:[{command:'python --version',exit:1,diagnostic:'Windows Store alias, Python not installed; not used'},{command:'node --version',exit:0,stdout:'v22.22.3'},{command:'rg -l ...',exit:1,diagnostic:'rg unavailable in PowerShell; used native Node file iteration'}],newSourceOwnershipCollision:collisions.length});
 console.log(JSON.stringify(selection.map(s=>({source:s.source,closure:s.closure.map(c=>({entry:c.entry,major:c.major,unsupported:c.unsupportedMetadata}))})),null,2));
}
