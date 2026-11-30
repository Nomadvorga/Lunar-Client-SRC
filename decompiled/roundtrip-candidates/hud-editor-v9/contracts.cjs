'use strict';
const w=require('./proof.cjs');
w.pin('lunar-original.jar','original-before-contract-scan');
const rp='decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json';w.pin(rp,'reservations');
const reserved=new Set(w.load(rp).reserved_entries.map(x=>typeof x==='string'?x:x.entry));
const jar=w.zipRead('lunar-original.jar'),prefix=w.H.substring(0,w.H.lastIndexOf('/'))+'/',rows=[];
for(const [entry,f]of jar){if(!entry.startsWith(prefix)||!entry.endsWith('.class')||entry.includes('$')||reserved.has(entry))continue;const b=f(),c=w.info(b);if(!(c.flags&512)||c.methods.length>30)continue;const source=w.raw+entry.slice(0,-6)+'.java',closure=[...jar.keys()].filter(e=>e===entry||e.startsWith(entry.slice(0,-6)+'$')&&e.endsWith('.class'));const unsupported=[c,...c.fields,...c.methods].flatMap(m=>m.attributes.filter(a=>/TypeAnnotations|Record/.test(a.name)).map(a=>a.name));const row={entry,originalSha256:w.sha(b),closure,unsupported,source,sourceExists:w.fs.existsSync(w.abs(source)),...c};rows.push(row);}
w.json(w.own+'/evidence/contract-frontier.json',{prefix,reserved:reserved.size,rows});
console.log(JSON.stringify(rows.map(r=>({entry:r.entry.substring(prefix.length),methods:r.methods.map(m=>m.name),blocked:r.unsupported,source:r.sourceExists,closure:r.closure.length})),null,2));
