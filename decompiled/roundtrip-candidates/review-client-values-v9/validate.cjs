'use strict';
// Read-only terminal validation; never calls the compiler, transformer, or verifier.
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'), own=path.relative(root,__dirname).replace(/\\/g,'/');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const read=p=>fs.readFileSync(path.resolve(root,p));
const json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const inventory=json(own+'/inventory.json');
function walk(p){return fs.readdirSync(path.resolve(root,p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name]);}
assert.equal(inventory.complete,true);assert.equal(inventory.remainingBackgroundWrites,0);
assert.deepEqual(walk(own).sort(),[own+'/inventory.json',...inventory.files.map(r=>r.path)].sort());
for(const r of inventory.files){const b=read(r.path);assert.equal(sha(b),r.sha256,r.path);assert.equal(b.length,r.bytes,r.path);}
const accepted=json(own+'/accepted-classes.json'),checks=json(own+'/evidence/checks.json');
assert.deepEqual([accepted.new_ordinary,accepted.new_adapted,accepted.new_complete_source_units,accepted.classes.length,accepted.sourceUnits.length],[5,1,6,6,6]);
assert.equal(checks.failed,0);assert.equal(checks.count,checks.checks.length);assert(checks.checks.every(c=>c.passed));
let refs=0;const visited=new Set();
function inspect(v){if(!v||typeof v!=='object')return;if(typeof v.path==='string'&&typeof v.sha256==='string'&&Number.isInteger(v.bytes)){const k=v.path+' '+v.sha256;if(!visited.has(k)){const b=read(v.path);assert.equal(sha(b),v.sha256,v.path);assert.equal(b.length,v.bytes,v.path);refs++;visited.add(k);}}for(const x of Object.values(v))if(x&&typeof x==='object')Array.isArray(x)?x.forEach(inspect):inspect(x);}
inspect(accepted);
console.log(JSON.stringify({status:'PASS',files:inventory.files.length,checks:checks.count,uniqueEvidenceReferences:refs,ordinary:5,adapted:1,sourceUnits:6,inventorySha256:sha(read(own+'/inventory.json'))}));
