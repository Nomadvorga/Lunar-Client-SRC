import fs from 'node:fs';
import {root,read,write,walk} from './evidence-lib.mjs';
const r=JSON.parse(read('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','reservation selection gate'));
const reserved=new Set(r.reserved_owners);
const dirs=['decompiled/render-complete/raw/com/moonsworth/lunar/client/util','decompiled/render-complete/raw/mchorse/emoticons/skin_n_bones/api'];
const results=[];
for(const dir of dirs){if(!fs.existsSync(root+'/'+dir))continue;for(const p of walk(root+'/'+dir).filter(x=>x.endsWith('.java'))){const owner=p.replaceAll('\\','/').split('/raw/')[1].slice(0,-5);if(reserved.has(owner))continue;const text=read(p,'unreserved math-helper source triage');if(/org\.joml|javax\.vecmath|Math\.(?:sin|cos|atan|sqrt)|Matrix4|Quaternion|Vector3/.test(text)){results.push({owner,path:p.replaceAll('\\','/'),length:text.length,lines:text.split('\n').length,imports:text.split('\n').filter(x=>/^import /.test(x)),declarations:text.split('\n').filter(x=>/^public (?:class|interface|enum)|^    (?:public|private|protected) /.test(x)).slice(0,12)});}}}
write('evidence/candidate-triage.json',results);
console.log(JSON.stringify(results,null,2));
