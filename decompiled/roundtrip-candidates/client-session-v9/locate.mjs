import fs from 'node:fs';
import path from 'node:path';
import {root,evidence,pin,save,label,digest} from './workflow.mjs';
import {zipRead,classInfo} from './classfiles.mjs';
const original=path.join(root,'lunar-original.jar');pin([original]);
const jar=zipRead(original);const names=[...jar.keys()].filter(n=>n.endsWith('.class')&&/session|profile|information/i.test(n));
const witnesses=[];
for(const n of jar.keys()){if(!n.startsWith('com/moonsworth/lunar/client/')||!n.endsWith('.class'))continue;const b=jar.get(n)();if(b.includes(Buffer.from('SessionInformation'))||b.includes(Buffer.from('session-information'))){witnesses.push({entry:n,sha256:digest(b),...classInfo(b)});}}
save(path.join(evidence,'session-information-location.json'),{utc:new Date().toISOString(),original:label(original),namedEntries:names,witnesses,scope:'Static archive entries and byte substring search only; no target loading or code execution'});
console.log(JSON.stringify({names,witnesses},null,2));
