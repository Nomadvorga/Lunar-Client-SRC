'use strict';
const assert=require('assert');
const a=require('./audit.cjs'),{fs,path,ROOT,OWN,rel,sha,hash,walk,write,json,resolve}=a;
const h=require('../apollo-contracts-v6/proof.cjs');
const {nonFrameDigest}=require('../apollo-contracts-v6/verify-evidence.cjs');
if(fs.existsSync(path.join(OWN,'evidence/preservation-readback.json')))throw Error('Readback already recorded; do not replay.');
const carry=json(path.join(OWN,'evidence/carry/receipt.json'));
const final=json(path.join(OWN,'evidence/adapted/result.json'));
const trial=json(path.join(OWN,'evidence/carry/historical-trial.json'));
const fullOldBytes=h.zlib.gunzipSync(fs.readFileSync(path.join(OWN,'evidence/carry/historical-strict.full.json.gz'))),old=JSON.parse(fullOldBytes);
const fullNewBytes=h.zlib.gunzipSync(fs.readFileSync(path.join(OWN,'evidence/adapted/strict.full.json.gz'))),current=JSON.parse(fullNewBytes);
assert.strictEqual(sha(fullOldBytes),trial.comparisonSha256);
assert.strictEqual(sha(fullOldBytes),carry.historicalFullScope.fullReportSha256);
assert.strictEqual(sha(fullNewBytes),final.fullReportSha256);
const {original_only:oldOnly,...oldCompact}=old;
const oldSaved=json(path.join(OWN,'evidence/carry/historical-strict.compact.json'));
// The historical projection uses its own documented original-only count key.
assert.deepStrictEqual(oldSaved,{...oldCompact,original_only_count:oldOnly.length});
assert.strictEqual(oldSaved.original_only_count,oldOnly.length);
const {original_only:newOnly,...newCompact}=current;
assert.deepStrictEqual(json(path.join(OWN,'evidence/adapted/strict.compact.json')),{...newCompact,original_only_count:newOnly.length});
const original=h.zipRead(resolve('lunar-original.jar'));
const all=h.zipRead(path.join(OWN,'evidence/carry/historical-complete-50-emitted-classes.zip'));
const raw=h.zipRead(path.join(OWN,'evidence/carry/raw-complete-two-class-closure.zip'));
const adapted=h.zipRead(path.join(OWN,'evidence/adapted/whole-stage-output.zip'));
assert.strictEqual(all.size,50);assert.strictEqual(old.results.length,50);
for(const r of old.results){assert.strictEqual(sha(all.get(r.entry)),r.recompiled_sha256);assert.strictEqual(sha(original.get(r.entry)),r.original_sha256);}
function bind(map,entries,rows){assert.deepStrictEqual([...map.keys()].sort(),entries.slice().sort());for(const n of entries){const r=rows.find(r=>r.entry===n);assert(r);assert.strictEqual(sha(map.get(n)),r.recompiled_sha256);}}
bind(raw,carry.selected,carry.results);bind(adapted,carry.selected,current.results);
assert.strictEqual(final.strict.exit,0);assert.strictEqual(current.selected,2);assert.strictEqual(current.matched,2);assert.strictEqual(current.unresolved,0);assert.strictEqual(current.mismatched,0);
const preservation=[];
for(const [entry,b] of adapted){const rb=raw.get(entry);assert.strictEqual(nonFrameDigest(rb),nonFrameDigest(b));preservation.push({entry,inputSha256:sha(rb),outputSha256:sha(b),byteIdentical:rb.equals(b),nonframeDigest:nonFrameDigest(b),constantPoolInstructionsMaximaExceptionsAndAllNonframeBytesPreserved:true});}
assert(preservation.find(p=>p.entry===carry.selected[0]).byteIdentical);assert(!preservation.find(p=>p.entry===carry.selected[1]).byteIdentical);
const index=json(resolve('decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'));
const screening=json(path.join(OWN,'evidence/screening.json'));
for(const entry of carry.selected){assert(!index.classes.some(c=>c.entry===entry));assert(!screening.historicalEntries.includes(entry));}
assert.strictEqual(hash(path.join(OWN,'sources',carry.selectedSource)),carry.sourceSha256);
const oldSnapshotRoot=resolve('decompiled/roundtrip-candidates/apollo-public-v3/evidence/trials/typed-helpers/sources');
const sources=new Map();for(const s of trial.sourceStates){const b=fs.readFileSync(resolve(s.snapshot));assert.strictEqual(sha(b),s.sha256);sources.set(s.source,b);}
h.zipWrite(path.join(OWN,'evidence/carry/historical-complete-20-source-snapshots.zip'),sources);
const archivedSources=h.zipRead(path.join(OWN,'evidence/carry/historical-complete-20-source-snapshots.zip'));
for(const [n,b] of sources)assert(archivedSources.get(n).equals(b));
const controls=[];
function negative(name,fn){let rejected=false;try{fn();}catch{rejected=true;}assert(rejected,name);controls.push({name,kind:'new archive/source binding validation control',rejected});}
negative('missing nested output',()=>bind(new Map([...adapted].slice(1)),carry.selected,current.results));
negative('extra emitted owner',()=>bind(new Map([...adapted,['unexpected/Owner.class',Buffer.from([0])]]),carry.selected,current.results));
negative('changed selected class bytes',()=>{const wrong=new Map(adapted);const b=Buffer.from(wrong.get(carry.selected[1]));b[b.length-1]^=1;wrong.set(carry.selected[1],b);bind(wrong,carry.selected,current.results);});
negative('incorrect source snapshot hash',()=>assert.strictEqual(sha(Buffer.concat([fs.readFileSync(path.join(OWN,'sources',carry.selectedSource)),Buffer.from(' ')])),carry.sourceSha256));
negative('ordinary label on adapted outer',()=>assert(raw.get(carry.selected[1]).equals(adapted.get(carry.selected[1]))));
const result={schema:'apollo-api-v7-independent-readback',allPassed:true,checkedAt:new Date().toISOString(),newCompilerInvocations:0,newOracleInvocations:0,oldTrialsReplayed:false,reusedReadOnlyNonframeParser:{path:'decompiled/roundtrip-candidates/apollo-contracts-v6/verify-evidence.cjs',sha256:hash(resolve('decompiled/roundtrip-candidates/apollo-contracts-v6/verify-evidence.cjs'))},reports:[{kind:'authentic failed historical full scope',selected:old.selected,matched:old.matched,mismatched:old.mismatched,unresolved:old.unresolved,fullSha256:sha(fullOldBytes),compressedSha256:hash(path.join(OWN,'evidence/carry/historical-strict.full.json.gz')),compactCorresponds:true,completeReadback:true},{kind:'new complete adapted closure',selected:current.selected,matched:current.matched,mismatched:current.mismatched,unresolved:current.unresolved,fullSha256:sha(fullNewBytes),compressedSha256:hash(path.join(OWN,'evidence/adapted/strict.full.json.gz')),compactCorresponds:true,completeReadback:true}],historicalCompleteOutputClasses:all.size,historicalCompleteSourceSnapshots:sources.size,preservation,controls,ordinaryEntries:[carry.selected[0]],adaptedEntries:[carry.selected[1]],completeSourceUnits:1,whollyOrdinarySourceUnits:0,mixedSourceUnits:1,whollyAdaptedSourceUnits:0,acceptedIncompleteUnits:0,baselineOverlap:[],historical92Overlap:[],limits:['No runtime or target class execution/loading','Structural equality is not source identity, full JVM verification, external linkage or behavior proof','A historical failed strict scope remains failed; only the authenticated compiler-success two-class source closure is newly qualified']};
write(path.join(OWN,'evidence/preservation-readback.json'),result);
const pruning=json(path.join(OWN,'evidence/adapted/pruning.json'));
const accepted=carry.selected.map(entry=>{const p=preservation.find(p=>p.entry===entry),r=current.results.find(r=>r.entry===entry);return {entry,pipeline:p.byteIdentical?'ordinary':'adapted',provenanceKind:p.byteIdentical?'manual-authentic-javac-carry-new-strict-comparison':'manual-authentic-javac-carry-existing-candidate-only-adaptation',originalArchive:{path:'lunar-original.jar',sha256:hash(resolve('lunar-original.jar'))},source:{path:rel(path.join(OWN,'sources',carry.selectedSource)),sha256:carry.sourceSha256,declaredOwners:[carry.selectedSource.slice(0,-5)],compilerSnapshot:rel(path.join(OWN,'evidence/carry/historical-source-snapshot.java'))},originalClassSha256:r.original_sha256,compilerClassSha256:p.inputSha256,finalClassSha256:p.outputSha256,compilerReceipt:rel(path.join(OWN,'evidence/carry/historical-trial.json')),compilerReceiptSha256:hash(path.join(OWN,'evidence/carry/historical-trial.json')),compileExit:0,fullHistoricalScopeStrictStatus:'FAIL',rawArchive:rel(path.join(OWN,'evidence/carry/raw-complete-two-class-closure.zip')),rawArchiveSha256:hash(path.join(OWN,'evidence/carry/raw-complete-two-class-closure.zip')),stageArchive:rel(path.join(OWN,'evidence/adapted/whole-stage-output.zip')),stageArchiveSha256:hash(path.join(OWN,'evidence/adapted/whole-stage-output.zip')),stage:pruning.classes.find(c=>c.entry===entry),strictResult:r,strictCommand:rel(path.join(OWN,'evidence/adapted/strict.command.json')),strictCommandSha256:hash(path.join(OWN,'evidence/adapted/strict.command.json')),strictFullReportSha256:sha(fullNewBytes),sourceUnit:{originalEntries:carry.selected,emittedEntries:carry.selected,complete:true,qualification:'one mixed ordinary/adapted complete source unit; zero wholly ordinary units'},registeredCoordinatorRecord:false};});
write(path.join(OWN,'accepted-entries.json'),{schema:'apollo-api-v7-new-qualified-identities',ordinary:accepted.filter(x=>x.pipeline==='ordinary'),adapted:accepted.filter(x=>x.pipeline==='adapted'),completeSourceUnits:1,mixedSourceUnits:1,whollyOrdinarySourceUnits:0,classes:accepted});
console.log(JSON.stringify({allPassed:true,newOrdinary:1,newAdapted:1,completeUnits:1,controls:controls.length,preservation,pruning:pruning.classes.map(c=>({entry:c.entry,changedFrames:c.changed_frames,prunedSlots:c.pruned_slots})),historicalScope:result.reports[0]},null,2));
