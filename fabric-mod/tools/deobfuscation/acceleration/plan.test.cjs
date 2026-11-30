'use strict';
const test=require('node:test');
const assert=require('node:assert/strict');
const fs=require('node:fs');
const path=require('node:path');
const zlib=require('node:zlib');
const {analyze,run,pinnedReader,digest,classify,factLocation}=require('./plan.cjs');

const H=character=>character.repeat(64);
const hash=digest;
const clone=value=>JSON.parse(JSON.stringify(value));
function fixture() {
  const owners=['example/Bad','example/Child','example/CycleA','example/CycleB'];
  const entries=[...owners.map(o=>o+'.class'),'example/Bad$Nested.class'].sort();
  const manifest={schema:'source-recovery-plan-input-v1',label:'synthetic-contract-test',original_jar_sha256:H('a'),evidence:{}};
  const snapshots=entries.map((entry,index)=>{
    const name=entry.slice(0,-6);
    const superOwner=name==='example/Child'?'example/Bad':'java/lang/Object';
    const field=name==='example/CycleA'?'example/CycleB':name==='example/CycleB'?'example/CycleA':null;
    const value={name,version:61,access:1,super:superOwner,signature:null,interfaces:[],nestHost:null,nestMembers:[],innerClasses:[],recordComponents:[],
      fields:field?[{name:'peer',descriptor:'L'+field+';',signature:null}]:[],
      methods:[{name:'sample',descriptor:'()V',signature:null,exceptions:[],instructions:[[18,'example/Bad'],[177]]}]};
    return {entry,originalSha256:hash(Buffer.from('original'+index)),candidateSha256:hash(Buffer.from('candidate'+index)),
      originalSnapshot:value,candidateSnapshot:clone(value)};
  });
  const results=snapshots.map(row=>({entry:row.entry,status:row.entry==='example/Bad.class'?'MISMATCH':'MATCH',
    reason:row.entry==='example/Bad.class'?'First 40 differing facts retained':'',original_sha256:row.originalSha256,recompiled_sha256:row.candidateSha256,
    differences:row.entry==='example/Bad.class'?[{fact:'class/InnerClasses',original:'[truncated]',recompiled:'other [truncated]'}]:[]}));
  const report={tool:'RecoveredClassVerifier',policy:'resolved-class-structure-v1',scope:'exact relative .class entries present in recompiled directory; no multi-release overlay',
    target_classes_loaded_or_executed:false,whole_original_jar_proven:false,original_jar_sha256:H('a'),original_class_entries:100,
    results,errors:[],limits:['Synthetic displayed facts are bounded.'],selected:5,matched:4,mismatched:1,unresolved:0,original_missing:0,selected_scope_matches:false};
  const inputs={sourceUnits:owners,sources:owners.map(owner=>({path:'synthetic-sources/'+owner+'.java',sha256:H('b')})),expectedEntries:entries};
  const compilation={exitCode:0,sourceUnitCount:4,expectedEntries:entries,emittedClassCount:5,wholeScopePassed:true};
  const data={compilation_inputs:inputs,compilation,classification_report:report,graph_report:clone(report),
    graph_snapshots:{targetClassesLoadedOrExecuted:false,allEmittedClasses:5,results:snapshots},
    previous_subset:{owners:['example/Child','example/CycleA','example/CycleB'],entries:['example/Child.class','example/CycleA.class','example/CycleB.class']}};
  return {manifest,data};
}

test('optimized planning preserves the fixture plan bytes and parsed JSON semantics',()=>{
  const {manifest,data}=fixture(), plan=analyze(manifest,data);
  const bytes=Buffer.from(JSON.stringify(plan,null,2)+'\n');
  const parsed=JSON.parse(bytes.toString('utf8'));
  assert.equal(bytes.length,9642);
  assert.equal(digest(bytes),'62777caf516baab12f306728fdd96a2da97a3ac07e010a2895622c41a44d8983');
  assert.deepEqual(parsed,JSON.parse(JSON.stringify(plan)));
  assert.deepEqual(parsed.proposal.owners,['example/CycleA','example/CycleB']);
  assert.deepEqual(parsed.dependency_graph.edges.map(({from,to})=>[from,to]),[
    ['example/Child','example/Bad'],['example/CycleA','example/CycleB'],['example/CycleB','example/CycleA']]);
  assert.deepEqual(parsed.classifications.map(row=>row.entry),[
    'example/Bad$Nested.class','example/Bad.class','example/Child.class','example/CycleA.class','example/CycleB.class']);
});

test('excludes a blocked parent, its nested matches and a dependent child; retains an independent cycle',()=>{
  const {manifest,data}=fixture(), plan=analyze(manifest,data);
  assert.deepEqual(plan.proposal.owners,['example/CycleA','example/CycleB']);
  assert.deepEqual(plan.dependency_graph.cyclic_components,[['example/CycleA','example/CycleB']]);
  assert.deepEqual(plan.proposal.blocked_units.find(r=>r.owner==='example/Child').dependency_path,['example/Child','example/Bad']);
  assert.equal(plan.observations.matching_classes_inside_blocked_source_units,2);
  assert.equal(plan.previous_subset_audit.dangling_edges.length,1);
  assert.equal(plan.previous_subset_audit.closed_over_observed_in_scope_edges,false);
  assert.equal(plan.execution.new_accepted_classes,0);
  assert.equal(plan.execution.oracle_invocations,0);
  assert.equal(plan.proposal.dispatchable,false);
  assert.equal(plan.proposal.dispatch_source_units,0);
  assert.equal(plan.proposal.dispatch_class_entries,0);
  assert.equal(plan.proposal.dispatch_status,'BLOCKED_COVERAGE_INCOMPLETE');
  assert.equal(plan.classifications.find(r=>r.entry==='example/Bad.class').displayed_value_truncated,true);
});
test('string literals are not mistaken for typed references',()=>{
  const {manifest,data}=fixture(), plan=analyze(manifest,data);
  assert.equal(plan.dependency_graph.edges.some(r=>r.from==='example/CycleA'&&r.to==='example/Bad'),false);
});
test('a typed class constant does produce a conservative dependency',()=>{
  const {manifest,data}=fixture();
  for(const row of data.graph_snapshots.results.filter(r=>r.entry==='example/CycleA.class'))
    for(const side of ['originalSnapshot','candidateSnapshot'])row[side].methods[0].instructions[0]=[18,'type:Lexample/Bad;'];
  assert.deepEqual(analyze(manifest,data).proposal.owners,[]);
});
test('candidate graph stages remain distinct from a later classification stage',()=>{
  const {manifest,data}=fixture();
  data.classification_report.results.find(r=>r.entry==='example/CycleB.class').recompiled_sha256=H('c');
  const plan=analyze(manifest,data);
  assert.equal(plan.observations.different_graph_and_classification_candidate_sha,1);
  assert.equal(plan.execution.new_accepted_classes,0);
});
test('classification preserves multiple observed categories and never calls them exhaustive',()=>{
  const {manifest,data}=fixture();
  data.classification_report.results.find(r=>r.entry==='example/Bad.class').differences.push({fact:'method/["x","()V"]/Code/StackMapTable',original:'x',recompiled:'y'});
  const row=analyze(manifest,data).classifications.find(r=>r.entry==='example/Bad.class');
  assert.deepEqual(row.observed_categories,['frame-locals-or-stack','nested-declaration-metadata']);
  assert.equal(row.full_difference_exhaustiveness_proven,false);
});
test('member names and descriptor strings cannot masquerade as attribute paths',()=>{
  const result=classify({status:'MISMATCH',reason:'Observed facts',differences:[
    {fact:'method/'+JSON.stringify(['StackMapTable/Code/instruction/Record','()Lexample/RuntimeVisibleTypeAnnotations;'])+'/declaration',original:'1',recompiled:'4097'},
    {fact:'field/'+JSON.stringify(['Deprecated','Lexample/Record;'])+'/declaration',original:'1',recompiled:'2'}]});
  assert.deepEqual(result.observed_categories,['declaration-or-access-flags']);
});
test('native member-key parsing preserves array descriptors, closing brackets and escaped quotes',()=>{
  const member=['name]with"quote','([Lexample/Type;)V'];
  assert.deepEqual(factLocation('method/'+JSON.stringify(member)+'/Code/StackMapTable'),{kind:'method',member,suffix:'Code/StackMapTable'});
  assert.equal(factLocation('method/["single-element"]/Code/StackMapTable').kind,'unknown');
  assert.equal(factLocation('method/["bad",}/Code/StackMapTable').kind,'unknown');
});
test('unknown fact formats remain unclassified instead of implying a known repair',()=>{
  assert.deepEqual(classify({status:'MISMATCH',reason:'Unknown format',differences:[{fact:'method/not-json/Code/StackMapTable',original:'a',recompiled:'b'}]}).observed_categories,['other-structural-difference']);
});
test('a nonzero saved compiler exit blocks every proposed source unit',()=>{
  const {manifest,data}=fixture();data.compilation.exitCode=1;data.compilation.wholeScopePassed=false;
  assert.equal(analyze(manifest,data).proposal.class_entries,0);
});
test('strict report errors block the proposal even when some rows MATCH',()=>{
  const {manifest,data}=fixture();data.classification_report.errors=['Unqualified source error'];
  assert.equal(analyze(manifest,data).proposal.class_entries,0);
});
test('blocked chains use compact predecessors and bounded witness paths',()=>{
  const {manifest,data}=fixture();
  const root='example/Child';
  for(let i=0;i<80;i++) {
    const owner='example/Dependent'+i,entry=owner+'.class',parent=i?'example/Dependent'+(i-1):root;
    data.compilation_inputs.sourceUnits.push(owner);
    data.compilation_inputs.expectedEntries.push(entry);
    data.compilation_inputs.sources.push({path:'s/'+owner+'.java',sha256:H('b')});
    const snapshot={name:owner,super:parent,interfaces:[],fields:[],methods:[]};
    const row={entry,originalSha256:hash(Buffer.from('o'+i)),candidateSha256:hash(Buffer.from('c'+i)),originalSnapshot:snapshot,candidateSnapshot:clone(snapshot)};
    data.graph_snapshots.results.push(row);
    for(const report of [data.classification_report,data.graph_report]) {
      report.results.push({entry,status:'MATCH',original_sha256:row.originalSha256,recompiled_sha256:row.candidateSha256,differences:[]});
      report.selected++;report.matched++;
    }
  }
  data.compilation.sourceUnitCount+=80;data.compilation.emittedClassCount+=80;
  data.graph_snapshots.allEmittedClasses+=80;
  const plan=analyze(manifest,data),last=plan.proposal.blocked_units.find(r=>r.owner==='example/Dependent79');
  assert.equal(last.blocked_root,'example/Bad');
  assert.equal(last.blocked_dependency,'example/Dependent78');
  assert.equal(last.dependency_path.length,32);
  assert.equal(last.dependency_path_truncated,true);
  assert.deepEqual(last.failed_entries,[]);
});
const rejections=[
  ['a changed strict policy',f=>{f.data.classification_report.policy='ignore-unsupported';}],
  ['a target-loading claim',f=>{f.data.graph_snapshots.targetClassesLoadedOrExecuted=true;}],
  ['a missing nested result',f=>{f.data.classification_report.results=f.data.classification_report.results.filter(r=>r.entry!=='example/Bad$Nested.class');}],
  ['a false aggregate count',f=>{f.data.classification_report.matched=5;}],
  ['a MATCH row with a difference',f=>{f.data.classification_report.results.find(r=>r.entry==='example/Bad.class').status='MATCH';}],
  ['an unknown result status',f=>{f.data.classification_report.results[0].status='ACCEPTED';}],
  ['an original identity conflict between stages',f=>{f.data.graph_report.results[0].original_sha256=H('d');}],
  ['a candidate snapshot/report conflict',f=>{f.data.graph_snapshots.results[0].candidateSha256=H('d');}],
  ['a missing outer class',f=>{f.data.compilation_inputs.expectedEntries=f.data.compilation_inputs.expectedEntries.filter(e=>e!=='example/Bad.class');}],
  ['ambiguous source ownership',f=>{f.data.compilation_inputs.sourceUnits.push('example/Bad$Nested');f.data.compilation_inputs.sources.push({path:'s/example/Bad$Nested.java',sha256:H('b')});}],
  ['unsafe owner traversal',f=>{f.data.compilation_inputs.sourceUnits[0]='../example/Bad';}],
  ['a source digest without a SHA-256',f=>{f.data.compilation_inputs.sources[0].sha256='unknown';}],
  ['a previous subset with an omitted nested sibling',f=>{f.data.previous_subset.owners.push('example/Bad');f.data.previous_subset.entries.push('example/Bad.class');}],
  ['a string rather than numeric exit',f=>{f.data.compilation.exitCode='0';}],
  ['a partial emitted scope',f=>{f.data.compilation.emittedClassCount=4;}],
];
for(const [label,mutate]of rejections)test('rejects '+label,()=>{const f=fixture();mutate(f);assert.throws(()=>analyze(f.manifest,f.data));});

const tempParent='C:/Users/PC/AppData/Local/Temp/opencode/';
function repository() {
  const root=fs.mkdtempSync(path.join(tempParent,'acceleration-contract-'));
  return {root,write(name,value,encoding){const bytes=Buffer.isBuffer(value)?value:Buffer.from(JSON.stringify(value));
    const destination=path.join(root,name);fs.mkdirSync(path.dirname(destination),{recursive:true});fs.writeFileSync(destination,bytes);
    return {path:name,sha256:hash(bytes),...(encoding?{encoding}: {})};}};
}
test('pinned reads reject drift and unsafe paths',()=>{
  const repo=repository(),pin=repo.write('inputs/value.json',{value:1});
  assert.deepEqual(pinnedReader(repo.root).json(pin),{value:1});
  assert.throws(()=>pinnedReader(repo.root).json({...pin,path:'../outside.json'}));
  fs.writeFileSync(path.join(repo.root,pin.path),'{}');
  assert.throws(()=>pinnedReader(repo.root).json(pin),/changed/);
});
test('gzip requires both compressed and expanded byte identities',()=>{
  const repo=repository(),expanded=Buffer.from('{"bound":true}'),packed=zlib.gzipSync(expanded);
  const pin={...repo.write('inputs/value.json.gz',packed,'gzip'),expanded_sha256:hash(expanded),expanded_bytes:expanded.length};
  assert.deepEqual(pinnedReader(repo.root).json(pin),{bound:true});
  assert.throws(()=>pinnedReader(repo.root).json({...pin,expanded_sha256:H('f')}),/Expanded/);
  assert.throws(()=>pinnedReader(repo.root).json({...pin,expanded_bytes:2}));
  assert.throws(()=>pinnedReader(repo.root).json({...pin,encoding:'zip'}),/encoding/);
});
test('conflicting pins for one resolved input fail closed',()=>{
  const repo=repository(),pin=repo.write('inputs/value.json',{}),reader=pinnedReader(repo.root);
  reader.json(pin);assert.throws(()=>reader.json({...pin,sha256:H('f')}),/Conflicting/);
});
test('duplicate decoded JSON keys and malformed UTF-8 cannot enter pinned metadata',()=>{
  const repo=repository();
  assert.throws(()=>pinnedReader(repo.root).json(repo.write('inputs/duplicate.json',Buffer.from('{"a":1,"\\u0061":2}'))),/Duplicate/);
  assert.throws(()=>pinnedReader(repo.root).json(repo.write('inputs/bad-utf8.json',Buffer.from([0x22,0xff,0x22]))),/UTF-8/);
});
test('fresh output publication is read back and cannot overwrite a previous plan',()=>{
  const repo=repository(),{manifest,data}=fixture();
  for(const [role,value]of Object.entries(data))manifest.evidence[role]=repo.write('inputs/'+role+'.json',value);
  repo.write('inputs/manifest.json',manifest);
  const options={root:repo.root,manifestPath:'inputs/manifest.json',outputDirectory:'fabric-mod/build/deobfuscation/acceleration/one'};
  const result=run(options),saved=JSON.parse(fs.readFileSync(path.join(repo.root,options.outputDirectory,'plan.json')));
  assert.equal(result.proposal_source_units,2);assert.equal(saved.execution.new_accepted_classes,0);
  assert.throws(()=>run(options),/fresh direct child/);
   assert.throws(()=>run({...options,outputDirectory:'unrelated/new-output'}),/acceleration build/);
});

test('published plan bytes exclude run-dependent timing metadata',()=>{
  const repo=repository(),{manifest,data}=fixture();
  for(const [role,value] of Object.entries(data)) manifest.evidence[role]=repo.write('inputs/'+role+'.json',value);
  repo.write('inputs/manifest.json',manifest);
  const first=run({root:repo.root,manifestPath:'inputs/manifest.json',outputDirectory:'fabric-mod/build/deobfuscation/acceleration/stable-one'});
  const second=run({root:repo.root,manifestPath:'inputs/manifest.json',outputDirectory:'fabric-mod/build/deobfuscation/acceleration/stable-two'});
  const readPlan=dir=>fs.readFileSync(path.join(repo.root,dir,'plan.json'));
  const firstBytes=readPlan('fabric-mod/build/deobfuscation/acceleration/stable-one');
  const secondBytes=readPlan('fabric-mod/build/deobfuscation/acceleration/stable-two');
  assert.deepEqual(firstBytes,secondBytes);
  assert.equal(first.plan_sha256,second.plan_sha256);
  const firstReceipt=JSON.parse(fs.readFileSync(path.join(repo.root,'fabric-mod/build/deobfuscation/acceleration/stable-one/receipt.json')));
  assert.equal(typeof firstReceipt.elapsed_metadata_milliseconds,'number');
  assert.match(firstReceipt.timing_scope,/not compiler/);
});
