'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'),own=path.relative(root,__dirname).replace(/\\/g,'/');
const read=p=>fs.readFileSync(path.resolve(root,p));
const json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
function walk(p){return fs.readdirSync(path.resolve(root,p),{withFileTypes:true}).flatMap(e=>{assert(!e.isSymbolicLink(),'symlink');return e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name];});}
const inv=json(own+'/inventory.json'), accepted=json(own+'/accepted-classes.json'), result=json(own+'/result.json'), pins=json(own+'/protected-hashes.json');
assert.equal(inv.selfExcludedOnly,true);assert.equal(inv.remainingBackgroundWrites,0);assert.equal(inv.includesMatchingDocument,true);
const actual=walk(own), ownInventory=inv.files.filter(x=>x.path.startsWith(own+'/')).map(x=>x.path), doc='fabric-mod/docs/deobfuscation/roundtrip/CLIENT-VALUES-EXTENSIONS-V11.md';
assert(fs.existsSync(path.resolve(root,doc)));
assert(inv.files.some(x=>x.path===doc));
assert.deepEqual(actual.sort(),[...ownInventory,own+'/inventory.json'].sort());
for(const f of inv.files){const b=read(f.path);assert.equal(sha(b),f.sha256,f.path);assert.equal(b.length,f.bytes,f.path);}
assert.deepEqual([accepted.ordinary,accepted.adapted,accepted.union,accepted.completeSourceUnits,accepted.classes.length,accepted.sourceUnits.length],[0,0,0,0,0,0]);
assert.equal(result.status,'BLOCKED_ZERO_ADMISSIONS_NO_SAFE_DISJOINT_TARGET');assert.equal(result.counts.targetCompilerInvocations,0);assert.equal(result.counts.oracleInvocations,0);
assert.equal(pins.allObservedInputsUnchangedAtSeal,true);for(const p of pins.files){const b=read(p.path);assert.equal(sha(b),p.sha256,p.path);assert.equal(b.length,p.bytes,p.path);}
const audit=json(own+'/evidence/scope-audit.json');assert.equal(audit.appendOnlyJoinedIdentities,622);assert.equal(audit.activePeerTreesInspected,false);assert.equal(audit.v10ReservationManifest.published,false);
const survey=json(own+'/evidence/source-pool-index.json');assert.equal(survey.selectionMade,false);assert.equal(survey.count,survey.javaSourceFiles.length);assert.equal(survey.count,result.survey.javaFilesReadOnlyInventoried);
console.log(JSON.stringify({status:'PASS',files:inv.fileCount,baseline:audit.appendOnlyJoinedIdentities,sourceSurvey:survey.count,accepted:0,inventorySha256:sha(read(own+'/inventory.json'))}));
