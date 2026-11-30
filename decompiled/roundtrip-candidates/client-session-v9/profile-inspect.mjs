import fs from 'node:fs';
import path from 'node:path';
import {root,scope,evidence,pin,save,label,run,digest} from './workflow.mjs';
import {zipRead,classInfo} from './classfiles.mjs';
const original=path.join(root,'lunar-original.jar');
const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const oracle=path.join(root,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
pin([jdk+'/release',jdk+'/lib/modules',jdk+'/lib/ct.sym',jdk+'/bin/java.exe',jdk+'/bin/javac.exe',jdk+'/bin/javap.exe',oracle]);
const jar=zipRead(original),reserved=JSON.parse(fs.readFileSync(path.join(root,'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json')));
const sizes=[...jar.keys()].filter(n=>n.startsWith('com/lunarclient/profiles/profile/member/')&&n.endsWith('.class')&&!n.includes('$')).map(entry=>{const b=jar.get(entry)();return {entry,bytes:b.length,sha256:digest(b),...classInfo(b)};}).filter(r=>!reserved.reserved_owners.includes(r.owner)).sort((a,b)=>a.bytes-b.bytes||a.entry.localeCompare(b.entry));
save(path.join(evidence,'profile-value-candidates.json'),{utc:new Date().toISOString(),candidates:sizes});
const selected=sizes.slice(0,3),rows=[];
for(let i=0;i<selected.length;i++){const s=selected[i];const closure=[...jar.keys()].filter(n=>n===s.entry||n.startsWith(s.owner+'$')&&n.endsWith('.class')).sort();if(closure.length!==1||reserved.reserved_entries.some(r=>(typeof r==='string'?r:r.entry)===s.entry))throw Error('Closure/reservation');
const cmd=run('original-profile-javap/'+(i+1),[jdk+'/bin/javap.exe','-v','-p','-c','-classpath',original,s.owner.replaceAll('/','.')]);
rows.push({...s,closure:closure.map(entry=>({entry,sha256:digest(jar.get(entry)()),bytes:jar.get(entry)().length})),javap:label(path.join(evidence,'original-profile-javap/'+(i+1)+'/stdout.log')),javapExit:cmd.numericExit});}
save(path.join(scope,'profile-selection-preflight.json'),{original:label(original),originalSha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',jdk,oracle:label(oracle),selected:rows});
console.log(JSON.stringify({shortlist:sizes.slice(0,12),selected:rows},null,2));
