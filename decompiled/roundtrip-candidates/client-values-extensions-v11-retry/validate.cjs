'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'),own=path.relative(root,__dirname).replace(/\\/g,'/'),abs=p=>path.resolve(root,p),read=p=>fs.readFileSync(abs(p)),sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
function walk(p){return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>{assert(!e.isSymbolicLink(),'symlink: '+p+'/'+e.name);return e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name];});}
const inv=json(own+'/inventory.json'),a=json(own+'/accepted-classes.json'),r=json(own+'/result.json'),pins=json(own+'/protected-hashes.json');
assert.equal(inv.selfExcluded,true);assert.equal(inv.includesMatchingDocument,true);assert.equal(inv.remainingBackgroundWrites,0);
const actual=walk(own).sort(),listed=inv.files.filter(x=>x.path.startsWith(own+'/')).map(x=>x.path).concat(own+'/inventory.json').sort();assert.deepEqual(actual,listed);
for(const f of inv.files){const b=read(f.path);assert.equal(sha(b),f.sha256,f.path);assert.equal(b.length,f.bytes,f.path);}
assert.equal(a.status,'PENDING_COORDINATOR_ADMISSION');assert.deepEqual([a.new_ordinary,a.new_adapted,a.new_union,a.new_complete_source_units,a.classes.length,a.sourceUnits.length],[1,0,1,1,1,1]);
assert.equal(r.reservation.sha256,'546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc');assert.equal(r.reusedSourceIndex.sourceFiles,182);assert.equal(r.accepted.union,1);assert.equal(r.trials.length,2);assert.equal(r.trials[0].strict.mismatched,1);assert.equal(r.trials[1].strict.matched,1);assert.equal(r.trials[1].strict.mismatched,0);
assert.equal(pins.allCurrentBytesUnchangedAtSeal,true);for(const p of pins.files){const b=read(p.path);assert.equal(sha(b),p.sha256,p.path);assert.equal(b.length,p.bytes,p.path);}
const strict=json(own+'/evidence/native-output/trial02/tool-output/class-equivalence.json');assert.equal(strict.selected_scope_matches,true);assert.equal(strict.selected,1);assert.equal(strict.matched,1);assert.equal(strict.mismatched,0);assert.equal(strict.unresolved,0);assert.equal(strict.results[0].status,'MATCH');
const failed=json(own+'/evidence/native-output/trial01/tool-output/class-equivalence.json');assert.equal(failed.selected_scope_matches,false);assert.equal(failed.matched,0);assert.equal(failed.mismatched,1);assert.equal(failed.unresolved,0);
const row=a.classes[0];assert.deepEqual(row.completeSourceClosure,row.emittedClassClosure);assert.deepEqual(row.emittedClassClosure,row.acceptedClassClosure);assert.equal(row.classification,'unaltered javac emission; no adaptation');assert.equal(row.compilerInputSha256,sha(read(row.compilerInputPath)));
assert.equal(r.selection.peerTreesInspected,false);assert.equal(r.safety.targetClassExecutions,0);assert.equal(r.safety.oracleWeakening,0);
console.log(JSON.stringify({status:'PASS',ordinary:a.new_ordinary,adapted:a.new_adapted,union:a.new_union,sourceUnits:a.new_complete_source_units,failedTrials:1,inventoryFiles:inv.fileCount,inventorySha256:sha(read(own+'/inventory.json'))}));
