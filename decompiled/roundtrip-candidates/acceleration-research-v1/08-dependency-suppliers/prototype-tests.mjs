// New synthetic metadata tests only. No historical fixtures/classes are read.
import assert from 'node:assert/strict';
import fs from 'node:fs';
import { fileURLToPath } from 'node:url';
import { normalize, checkProbe, partitionPlan, closedSubset } from './catalog-prototype.mjs';
const checks = [];
function test(name, action) { action(); checks.push({name,passed:true}); }
const h = c => c.repeat(64);
const record = {owner:'lib/A',entry:'lib/A.class',archiveSha256:h('a'),classSha256:h('b'),
  path:'donor.jar',observation:{evidence:'synthetic',pointer:'/0'}};
const provider = normalize([record])[0];
const probe = { archiveBeforeSha256:h('a'), archiveAfterSha256:h('a'), classSha256:h('b'),
  entry:'lib/A.class', declaredOwner:'lib/A', exactBaseCount:1, classCaseCollision:false,
  safePath:true,versionedAlternatives:[],pinnedBeforeContentUse:true,
  methods:[{name:'f',descriptor:'(I)V',access:9}] };
const req = [{name:'f',descriptor:'(I)V',requiredFlags:9,forbiddenFlags:0}];
const units = [{id:'keep',entries:['src/Keep','src/Keep$Inner']},
  {id:'failed',entries:['src/Failed','src/Failed$Inner']}, {id:'other',entries:['src/Other']}];
const edge = {from:'src/Keep',to:'lib/A',kind:'descriptor',required:true};
const args = {units,activeUnitIds:['keep','other'],edges:[edge],providers:[provider],
  choices:{'lib/A':provider.id},probes:{[provider.id]:probe},platform:[]};
test('duplicate metadata observations merge without claiming duplicate ZIP entries',()=>assert.equal(normalize([record,record]).length,1));
test('distinct archive aliases share byte provider identity',()=>assert.equal(normalize([record,{...record,path:'other.jar'}])[0].pathAliases.length,2));
test('competing archive bytes remain distinct',()=>assert.equal(normalize([record,{...record,archiveSha256:h('c')}]).length,2));
test('wrong base entry rejected',()=>assert.throws(()=>normalize([{...record,entry:'other/A.class'}])));
test('nested owner spelling retained',()=>assert.equal(normalize([{...record,owner:'lib/A$B',entry:'lib/A$B.class'}])[0].owner,'lib/A$B'));
test('invalid owner path rejected',()=>assert.throws(()=>normalize([{...record,owner:'../lib/A'}])));
test('no fresh evidence is not accepted',()=>assert.equal(checkProbe(provider,null),'FRESH_PROBE_REQUIRED'));
test('matching bytes and exact public static ABI satisfy synthetic contract',()=>assert.equal(checkProbe(provider,probe,req),'PROBE_CONTRACT_SATISFIED'));
for (const [name,patch,expected] of [
  ['changed archive',{archiveAfterSha256:h('c')},'BYTE_PIN_MISMATCH'],
  ['changed class',{classSha256:h('c')},'BYTE_PIN_MISMATCH'],
  ['renamed owner',{declaredOwner:'lib/B'},'IDENTITY_MISMATCH'],
  ['byte identical physical duplicate',{exactBaseCount:2},'DUPLICATE_OR_ABSENT'],
  ['class case ambiguity',{classCaseCollision:true},'PATH_OR_CASE_UNQUALIFIED'],
  ['unsafe path',{safePath:false},'PATH_OR_CASE_UNQUALIFIED'],
  ['multi release variant',{versionedAlternatives:['META-INF/versions/17/lib/A.class']},'MR_REFUSED'],
  ['unknown multi release census',{versionedAlternatives:null},'MR_REFUSED'],
  ['after only pin',{pinnedBeforeContentUse:false},'PIN_TIMING_UNQUALIFIED'],
  ['same name wrong descriptor',{methods:[{name:'f',descriptor:'(J)V',access:9}]},'ABI_MISMATCH'],
  ['static instance mismatch',{methods:[{name:'f',descriptor:'(I)V',access:1}]},'ABI_MISMATCH'],
  ['unmeasured ABI',{methods:null},'ABI_UNKNOWN'],
]) test(name+' refused',()=>assert.equal(checkProbe(provider,{...probe,...patch},req),expected));
test('explicit provider with synthetic receipts lands in supplier partition',()=>assert.equal(partitionPlan(args).acceptedReusableByteSuppliers.length,1));
test('no default classpath winner',()=>assert.equal(partitionPlan({...args,choices:{}}).unknownDependencies[0].reason,'EXPLICIT_PROVIDER_CHOICE_REQUIRED'));
test('saved metadata alone cannot satisfy dependency',()=>assert.equal(partitionPlan({...args,probes:{}}).unknownDependencies[0].reason,'FRESH_PROBE_REQUIRED'));
test('selected source edge stays separate',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'src/Keep$Inner'}]}).selectedSourceEdges.length,1));
test('removed selected implementation cannot become donor',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'src/Failed'}]}).unknownDependencies[0].reason,'EXCLUDED_SELECTED_SOURCE'));
test('unknown library remains unknown',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'lib/Missing'}]}).unknownDependencies[0].reason,'NO_IMPORTED_SUPPLIER'));
test('java package spelling does not imply target platform',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'java/missing/X'}]}).unknownDependencies[0].reason,'NO_IMPORTED_SUPPLIER'));
test('explicit target platform receipt is separate',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'java/lang/Object'}],platform:['java/lang/Object']}).platformEdges.length,1));
test('resources do not become byte suppliers',()=>{const r=partitionPlan({...args,edges:[{...edge,to:'assets/a.json',kind:'resource'}]});assert.equal(r.resources.length,1);assert.equal(r.acceptedReusableByteSuppliers.length,0);assert.equal(r.runtimeClosureProven,false);});
test('reflection string cannot become missing compile blocker',()=>assert.equal(partitionPlan({...args,edges:[{...edge,to:'missing/Text',kind:'reflectionstring'}]}).unknownDependencies.length,0));
test('reverse required dependents removed with failed whole unit',()=>assert.deepEqual(closedSubset(units,[{from:'src/Keep',to:'src/Failed',kind:'inheritance'}],['failed']),{retainedUnitIds:['other'],removedUnitIds:['failed','keep']}));
test('transitive dependent removal reaches fixed point',()=>assert.deepEqual(closedSubset(units,[{from:'src/Keep',to:'src/Failed',kind:'inheritance'},{from:'src/Other',to:'src/Keep$Inner',kind:'descriptor'}],['failed']).retainedUnitIds,[]));
test('metadata observation order does not alter normalized result',()=>assert.deepEqual(normalize([record,{...record,path:'alias.jar'}]),normalize([{...record,path:'alias.jar'},record])));
const result={schema:'research08-synthetic-metadata-tests-v1',passed:checks.length,failed:0,
  realClassOrArchiveReads:0,historicalJobsReplayed:0,realByteApproval:false,checks};
fs.writeFileSync(fileURLToPath(new URL('./prototype-tests.json',import.meta.url)),JSON.stringify(result,null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({passed:result.passed,failed:0,realClassOrArchiveReads:0}));
