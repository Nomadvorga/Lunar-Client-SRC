'use strict';
// Offline selection only. Writes are confined to this task directory.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..');
const own = __dirname;
const pins = new Map();
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const rel = p => path.relative(root,p).replaceAll('\\','/');
function read(p, expected) {
  p = path.resolve(root,p); const b = fs.readFileSync(p), h = sha(b);
  if (expected) assert.equal(h,expected,`pin changed: ${rel(p)}`);
  pins.set(rel(p),{path:rel(p),bytes:b.length,sha256:h}); return b;
}
function json(p, expected) { return JSON.parse(read(p,expected).toString('utf8').replace(/^\uFEFF/,'')); }
function csv(p) {
  const s=read(p).toString('utf8'), rows=[]; let row=[],field='',quoted=false;
  for(let i=0;i<s.length;i++) { const c=s[i]; if(c==='"'){if(quoted&&s[i+1]==='"'){field+='"';i++;}else quoted=!quoted;} else if(c===','&&!quoted){row.push(field);field='';} else if(c==='\n'&&!quoted){row.push(field.replace(/\r$/,''));rows.push(row);row=[];field='';}else field+=c; }
  if(field||row.length){row.push(field);rows.push(row);} const header=rows.shift();
  return rows.filter(r=>r.length===header.length).map(r=>Object.fromEntries(header.map((k,i)=>[k,r[i]])));
}
function save(name, value) { fs.writeFileSync(path.join(own,name),JSON.stringify(value,null,2)+'\n',{flag:'wx'}); }
function direct(d) {
  const out=new Map(); for(const key of ['classes','entries','rows','accepted','ordinary','adapted']) if(Array.isArray(d[key])) for(const r of d[key]) {
    const entry=typeof r==='string'?r:r?.entry; if(entry?.endsWith('.class'))out.set(entry,r);
  }return [...out];
}
function pipe(r) { const p=r.pipeline||r.classification||'';return p.startsWith('ordinary')?'ordinary':p.startsWith('adapted')?'adapted':null; }
const admitted=new Map();
function add(d,label) { for(const [entry,r] of direct(d)) { assert(!admitted.has(entry),`duplicate admission: ${entry}`);admitted.set(entry,{entry,pipeline:pipe(r),evidence:label}); } }
const v9p='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json', v9=json(v9p);
add(json(v9.baseline.path,v9.baseline.sha256),v9.baseline.path); assert.equal(admitted.size,502);
for(const c of v9.contributions)add(json(c.path),c.path);
assert.equal(admitted.size,598);
for(let i=1;i<=16;i++) {
  const p=`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3,'0')}.json`, d=json(p);
  if(d.previous)read(d.previous.path,d.previous.sha256);
  add(json(d.contribution.path,d.contribution.sha256),d.contribution.path);
  assert.equal(admitted.size,d.current.union);
}
const counts={ordinary:[...admitted.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...admitted.values()].filter(x=>x.pipeline==='adapted').length,union:admitted.size};
assert.deepEqual(counts,{ordinary:331,adapted:332,union:663});
save('admitted663.json',{schema:'task41-admitted-identities-v1',counts,entries:[...admitted.values()].sort((a,b)=>a.entry.localeCompare(b.entry)),qualification:'Read-only reconstruction through admissions-016; no admissions or reservation writes.'});
const classes=csv('fabric-mod/build/deobfuscation/bytecode/classes.csv').filter(x=>x.release==='0');
assert.equal(classes.length,17432);
const groups=new Map();for(const c of classes){const owner=c.class.split('$')[0];if(!groups.has(owner))groups.set(owner,[]);groups.get(owner).push(c);}
const reservations=json('decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json');
const reserved=new Set(reservations.reserved_source_owner_roots);
const history=new Map(), historyFiles=[];
function note(owner,p,kind) { if(!history.has(owner))history.set(owner,[]); const a=history.get(owner);if(!a.some(x=>x.path===p&&x.kind===kind))a.push({path:p,kind}); }
function strings(v,fn,key='') {if(typeof v==='string')fn(v,key);else if(Array.isArray(v))for(const a of v)strings(a,fn,key);else if(v&&typeof v==='object')for(const[k,a]of Object.entries(v))strings(a,fn,k);}
const candidateBase=path.join(root,'decompiled/roundtrip-candidates');
for(const dir of fs.readdirSync(candidateBase,{withFileTypes:true}).filter(d=>d.isDirectory())) {
  const dp=path.join(candidateBase,dir.name);
  const names=fs.readdirSync(dp).filter(n=>/^(?:roundtrip-batch.*|batch.*|selection|discovery|RESULT|result)\.json$/.test(n));
  for(const name of names){ const p=rel(path.join(dp,name));if(fs.statSync(path.join(root,p)).size>8*1024*1024)continue;
    let d;try{d=json(p);}catch(e){throw new Error(`${p}: ${e.message}`);}historyFiles.push(p);
    strings(d,(s,key)=>{
      const normalized=s.replaceAll('\\','/');
      let owner=normalized.endsWith('.class')?normalized.slice(0,-6):normalized.endsWith('.java')?normalized.slice(0,-5):normalized;
      const ix=owner.indexOf('com/');if(ix>=0)owner=owner.slice(ix);
      if(groups.has(owner.split('$')[0]))note(owner.split('$')[0],p,/batch/.test(name)?'prior-compiler-selection':'prior-discovery-or-result');
    });
  }
}
// Existing failure index is inspected without rerunning compiler/verifier work.
const failurePath='decompiled/roundtrip-candidates/cycle-index-v8/failed-native-receipts.json.gz';
const failureDoc=JSON.parse(zlib.gunzipSync(read(failurePath)).toString('utf8'));
save('existing-failure-index-summary.json',{path:failurePath,schema:failureDoc.schema,keys:Object.keys(failureDoc),array_counts:Object.fromEntries(Object.entries(failureDoc).filter(([,v])=>Array.isArray(v)).map(([k,v])=>[k,v.length])),sample:Object.fromEntries(Object.entries(failureDoc).map(([k,v])=>[k,Array.isArray(v)?v.slice(0,2):v]))});
const traces=csv('fabric-mod/docs/generated/native-module-traces.csv');
const topics=[];
for(const t of traces)if(/fps|coordinate|f3|direction|armor|hitbox|chunk.?border|time.?changer|lighting|fullbright/i.test(Object.values(t).join(' ')))topics.push(t);
const topicOwners=new Set();
for(const t of topics)for(const value of Object.values(t)){
  const v=value.replaceAll('\\','/').replace(/\.java$/,'');const i=v.indexOf('com/');if(i>=0&&groups.has(v.slice(i).split('$')[0]))topicOwners.add(v.slice(i).split('$')[0]);
}
const dispatch=json('decompiled/agent45-wave2/dispatch.json');
const peerSources=[];
for(const w of dispatch.workers.filter(w=>w.task<=15)) {
  const dir=path.join(root,'decompiled/agent45-wave2',w.scope);if(!fs.existsSync(dir))continue;
  // Only root-level task metadata and selection files; never change a peer tree.
  for(const name of fs.readdirSync(dir).filter(n=>/^(?:selection|selected.*|result|RESULT|owners|source.*)\.json$/.test(n))) {
    const p=rel(path.join(dir,name));if(fs.statSync(path.join(root,p)).size>1024*1024)continue;const d=json(p);peerSources.push(p);
    strings(d,s=>{let v=s.replaceAll('\\','/').replace(/\.(?:java|class)$/,'');const i=v.indexOf('com/');if(i>=0&&groups.has(v.slice(i).split('$')[0]))topicOwners.add(v.slice(i).split('$')[0]);});
  }
}
const topicPatterns=['/event/','/events/','/setting/','/settings/','/config/','/configuration/','/profile/','/migration/','/identifier/','/ichor/','/bootstrap/'];
const shortlist=[],excluded={admitted_owner:0,reserved_owner:0,topic_owner:0,no_raw_source:0,large_closure:0,large_source:0,prior_compiler_selection:0};
for(const[owner,closure]of groups){
  if(!owner.startsWith('com/moonsworth/lunar/client/')&&!owner.startsWith('com/lunarclient/apollo/'))continue;
  if(closure.some(c=>admitted.has(c.entry))){excluded.admitted_owner++;continue;}
  if(reserved.has(owner)){excluded.reserved_owner++;continue;}
  if(topicOwners.has(owner)||topicPatterns.some(p=>owner.toLowerCase().includes(p))){excluded.topic_owner++;continue;}
  if(closure.length>4){excluded.large_closure++;continue;}
  if((history.get(owner)||[]).some(x=>x.kind==='prior-compiler-selection')){excluded.prior_compiler_selection++;continue;}
  const p=`decompiled/render-complete/raw/${owner}.java`;
  if(!fs.existsSync(path.join(root,p))){excluded.no_raw_source++;continue;}
  const bytes=fs.statSync(path.join(root,p)).size;if(bytes>16000){excluded.large_source++;continue;}
  shortlist.push({owner,closure:closure.map(c=>({entry:c.entry,sha256:c.sha256,bytes:+c.bytes,methods:+c.methods,instructions:+c.instructions})),source:p,source_bytes:bytes,total_instructions:closure.reduce((n,c)=>n+(+c.instructions),0),prior_history:history.get(owner)||[]});
}
shortlist.sort((a,b)=>(a.prior_history.length>0)-(b.prior_history.length>0)||a.total_instructions-b.total_instructions||a.source_bytes-b.source_bytes||a.owner.localeCompare(b.owner));
save('discovery.json',{schema:'task41-bounded-index-discovery-v1',admitted_counts:counts,classes_index_rows:classes.length,source_owner_groups:groups.size,history_manifest_count:historyFiles.length,history_owner_count:history.size,excluded,topic_patterns:topicPatterns,topic_exact_owners:[...topicOwners].sort(),topic_trace_rows:topics,peer_metadata:peerSources,shortlist});
save('discovery-input-pins.json',{schema:'task41-input-pins-v1',inputs:[...pins.values()].sort((a,b)=>a.path.localeCompare(b.path))});
console.log(JSON.stringify({counts,excluded,shortlist:shortlist.length,first:shortlist.slice(0,60).map(s=>({owner:s.owner,n:s.closure.length,bytes:s.source_bytes,ins:s.total_instructions,history:s.prior_history.length}))},null,2));
