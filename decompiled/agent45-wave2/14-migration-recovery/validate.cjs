'use strict';
const {fs,path,own,build,rel,pin,json,files} = require('./lib.cjs');
const result=json(path.join(own,'result.json'));
const inventory=json(path.join(own,'inventory.json'));
for(const row of inventory.files){const now=pin(row.path);if(now.sha256!==row.sha256||now.bytes!==row.bytes)throw Error('Inventory mismatch: '+row.path);}
const actual=[...files(own),...files(build)].map(rel).sort();
if(JSON.stringify(actual)!==JSON.stringify(result.changedFiles))throw Error('Changed-files inventory incomplete');
if(JSON.stringify(actual.filter(p=>p!==inventory.excludedSelf))!==JSON.stringify(inventory.files.map(p=>p.path).sort()))throw Error('Uninventoried owned file');
for(const c of result.candidates){
  if(c.strictResult.status!=='MATCH'||c.completeSourceOwnerClosure.length!==1)throw Error('Candidate result');
  for(const row of [c.source,c.rawNavigationSource,c.rawCompiled,c.candidate])if(pin(row.path).sha256!==row.sha256)throw Error('Candidate provenance drift');
}
const report=fs.readFileSync(path.join(own,'REPORT.md'),'utf8');
if(!report.includes('2 MATCH, 0 MISMATCH, 0 UNRESOLVED')||report.includes('\u0000')||report.includes('\\`'))throw Error('Report readback');
console.log(JSON.stringify({status:'PASS',readBack:true,inventoryFiles:inventory.files.length,ownedFiles:actual.length,completeSourceUnits:result.candidates.length,selected:result.measurements.finalStrict.selected,matched:result.measurements.finalStrict.matched,unresolved:result.measurements.finalStrict.unresolved,inputPreservation:json(path.join(own,'evidence/input-preservation.json')).status,report:rel(path.join(own,'REPORT.md')),result:rel(path.join(own,'result.json'))},null,2));
