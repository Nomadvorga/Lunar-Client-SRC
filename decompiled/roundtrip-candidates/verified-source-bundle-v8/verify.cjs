/* Read-only terminal verification of the new freeze, not a class verifier. */
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto');
const ROOT=path.resolve(__dirname,'../../..'), self='decompiled/roundtrip-candidates/verified-source-bundle-v8/inventory.json';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
function walk(dir){return fs.readdirSync(dir,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(dir,e.name)):[path.join(dir,e.name)]);}
try{
  const raw=fs.readFileSync(path.join(ROOT,self)),inv=JSON.parse(raw);
  const expected=new Map(inv.files.map(r=>[r.path,r])),actual=[...walk(__dirname).map(p=>path.relative(ROOT,p).replaceAll('\\','/')),inv.matchingDocument].filter(p=>p!==self);
  if(actual.length!==inv.fileCount||expected.size!==inv.fileCount||actual.some(p=>!expected.has(p)))throw Error('Inventory coverage drift');
  for(const row of inv.files){const b=fs.readFileSync(path.resolve(ROOT,row.path));if(sha(b)!==row.sha256||b.length!==row.bytes)throw Error('Artifact drift: '+row.path);}
  const result=JSON.parse(fs.readFileSync(path.join(__dirname,'RESULT.json')));
  if(result.baseline.union!==449||result.newMatchMeasurements!==0||!result.noBackgroundMutationsRemain)throw Error('Freeze identity/status drift');
  console.log(JSON.stringify({status:'PASS',readOnly:true,filesChecked:inv.fileCount,inventorySha256:sha(raw),identities:449,newMatchMeasurements:0},null,2));
}catch(e){console.error(e.stack);process.exitCode=1;}
