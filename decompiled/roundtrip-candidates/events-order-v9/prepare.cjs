const L=require('./lib.cjs'),B=require('./binary.cjs');
const base='decompiled/roundtrip-candidates/',old=base+'events-payload-v8/',scope=base+'events-order-v9/',research=base+'acceleration-research-v1/',build='fabric-mod/build/deobfuscation/events-order-v9-proof/';
const need=B.need;
need(!L.fs.existsSync(L.abs(scope+'selection.json')),'fresh preparation only');
L.pin(process.execPath,'Node-executable');
const inputs=L.json(old+'evidence/03-inputs.json','inherited-successful-compiler-input-receipt');
const researchResult=L.json(research+'03-declaration-order/result.json','committed-research-result-no-execution');
const order=L.json(research+'coordinator/examples/source-order-audit.json','five-guarded-permutations');
const selection=L.json(old+'evidence/selection.json','whole-original-attempted-universe');
const bridge=L.json(old+'evidence/source-bridge-v2.json','inherited-identifier-bridge');
const configBytes=L.read(old+'namespace-config-v2.json','namespace-config');
const config=JSON.parse(configBytes);
const excluded=researchResult.closurePlanning.minimalFollowupScopeHypothesis.excludeOwner;
const retained=inputs.sourceUnits.filter(x=>x!==excluded);need(retained.length===inputs.sourceUnits.length-1,'single excluded owner');
const originalBytes=L.read('lunar-original.jar','original-native-metadata');need(L.sha(originalBytes)==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','original SHA');
const original=B.unzip(originalBytes),all=new Map();
for(const [entry,z] of original){if(!entry.endsWith('.class'))continue;const b=z.get(),m=B.info(b);need(entry===m.name+'.class','entry vs binary name');all.set(m.name,{entry,meta:m});}
const fullAttemptedOwners=new Set(selection.selected.map(x=>x.owner));
function closure(owner){
 const found=new Set([owner]);let change=true;while(change){change=false;
  for(const name of [...found]){const m=all.get(name)?.meta;need(m,'missing native class '+name);
   for(const child of [...m.nestMembers,...m.innerClasses.filter(x=>x.outer===name).map(x=>x.name)])if(!found.has(child)){need(all.has(child),'missing native nested member');found.add(child);change=true;}}
  for(const [name,{meta:m}] of all)if((m.nestHost&&found.has(m.nestHost)||m.enclosing&&found.has(m.enclosing)||m.innerClasses.some(x=>x.name===name&&found.has(x.outer)))&&!found.has(name)){found.add(name);change=true;}
 }return [...found].map(x=>x+'.class').sort();
}
const closures=retained.map(owner=>({owner,expectedEntries:closure(owner)}));
const expected=[...new Set(closures.flatMap(x=>x.expectedEntries))].sort();
need(expected.length===closures.reduce((n,x)=>n+x.expectedEntries.length,0),'overlapping closures');
const wholeAttempted=[...new Set([...fullAttemptedOwners].flatMap(closure))].sort();
const savedWhole=L.read(old+'target-entries.txt','saved-whole-attempt-universe').toString().trim().split(/\r?\n/).sort();need(JSON.stringify(wholeAttempted)===JSON.stringify(savedWhole),'whole original attempt closure agrees with saved inventory');
need(wholeAttempted.includes(excluded+'.class'),'excluded owner remains denied');
const denied=new Set(wholeAttempted),retainedSet=new Set(expected.map(x=>x.slice(0,-6)));
const edges=[],removedReferences=[];
for(const entry of expected){const m=all.get(entry.slice(0,-6)).meta;for(const t of new Set([m.super,...m.interfaces,...m.classReferences])){if(retainedSet.has(t))edges.push({from:m.name,to:t,kind:t===m.super?'super':m.interfaces.includes(t)?'interface':'constant-pool-class'});if(t===excluded)removedReferences.push({from:m.name,to:t,kind:'class-reference'});}if(m.utf8.some(x=>x.includes(excluded)))removedReferences.push({from:m.name,to:excluded,kind:'utf8-occurrence'});}
need(removedReferences.length===0,'retained native dependency on excluded singleton');
const newSources=[],permutationAudits=[],sourceMap=new Map(),compilerMap=new Map(),beforeMap=new Map(),compilerBeforeMap=new Map();
for(const owner of retained){
 const inputRow=inputs.sources.find(x=>x.path.endsWith('/'+owner+'.java'));need(inputRow,'source receipt binding');
 const cBefore=L.read(inputRow.path,'inherited-actual-compiler-source');need(L.sha(cBefore)===inputRow.sha256,'compiler source SHA');
 const bRow=bridge.rows.find(x=>x.owner===owner);need(bRow,'identifier bridge row');
 const sBefore=L.read(bRow.source,'source-before-namespace-bridge');need(L.sha(sBefore)===bRow.sourceSha256&&L.sha(cBefore)===bRow.compilerInputSha256,'bridge byte bindings');
 let reversed=cBefore.toString('utf8'),delta=bRow.edits.reduce((n,x)=>n+x.newText.length-x.oldText.length,0);
 for(let j=bRow.edits.length-1;j>=0;j--){const e=bRow.edits[j];delta-=e.newText.length-e.oldText.length;const at=e.offset+delta;need(reversed.slice(at,at+e.newText.length)===e.newText,'inherited bridge changed span');reversed=reversed.slice(0,at)+e.oldText+reversed.slice(at+e.newText.length);}
 need(Buffer.from(reversed).equals(sBefore),'inherited bridge exact reverse');
 let after=sBefore,cAfter=cBefore;const hypothesis=order.sources.find(x=>x.owner===owner);
 if(hypothesis){
  const afterPath=research+'coordinator/examples/order-after/'+owner+'.java',beforePath=research+'coordinator/examples/order-before/'+owner+'.java';
  const auditBefore=L.read(beforePath,'guarded-order-before'),candidate=L.read(afterPath,'guarded-order-after');
  need(auditBefore.equals(sBefore)&&sBefore.equals(cBefore),'five order sources had no namespace identifier changes');
  need(L.sha(sBefore)===hypothesis.input_sha256&&L.sha(candidate)===hypothesis.output_sha256,'guarded before/after hashes');
  const oldMembers=[...hypothesis.members].sort((a,b)=>a.input_start-b.input_start),newMembers=[...hypothesis.members].sort((a,b)=>a.output_start-b.output_start);
  const blocks=oldMembers.map(m=>{const x=sBefore.subarray(m.input_start,m.input_end),y=candidate.subarray(m.output_start,m.output_end);need(x.equals(y)&&L.sha(x)===m.sha256,'unchanged complete declaration block');return {...m,actual_sha256:L.sha(x),preserved:true};});
  const oldOutside=[sBefore.subarray(0,oldMembers[0].input_start),...oldMembers.slice(1).map((m,j)=>sBefore.subarray(oldMembers[j].input_end,m.input_start)),sBefore.subarray(oldMembers.at(-1).input_end)];
  const newOutside=[candidate.subarray(0,newMembers[0].output_start),...newMembers.slice(1).map((m,j)=>candidate.subarray(newMembers[j].output_end,m.output_start)),candidate.subarray(newMembers.at(-1).output_end)];
  need(oldOutside.every((b,j)=>b.equals(newOutside[j])),'outside declaration blocks changed');
  need(JSON.stringify(newMembers.map(x=>x.name))===JSON.stringify(hypothesis.new_order),'exact declared permutation');
  need(L.sha(oldOutside[0])===hypothesis.prefix_sha256&&L.sha(oldOutside.at(-1))===hypothesis.suffix_sha256,'outside hash receipt');
  need(oldOutside.slice(1,-1).every((b,j)=>L.sha(b)===hypothesis.gap_sha256[j]),'slot gap hashes');
  permutationAudits.push({owner,old_order:hypothesis.old_order,new_order:hypothesis.new_order,blocks,outside:oldOutside.map((b,j)=>({slot:j,bytes:b.length,sha256:L.sha(b),preserved:true})),before_sha256:L.sha(sBefore),after_sha256:L.sha(candidate),exact_block_multiset_preserved:true,external_bytes_preserved:true});after=candidate;cAfter=candidate;
 }
 need(!cAfter.includes(Buffer.from(excluded.replaceAll('/','.'))),'retained source mentions excluded type');
 const rel=owner+'.java';sourceMap.set(rel,after);compilerMap.set(rel,cAfter);beforeMap.set(rel,sBefore);compilerBeforeMap.set(rel,cBefore);
 L.write(scope+'sources/'+rel,after);L.write(scope+'compiler-input/'+rel,cAfter);
 newSources.push({owner,source:scope+'sources/'+rel,compilerInput:scope+'compiler-input/'+rel,sourceBeforeSha256:L.sha(sBefore),compilerBeforeSha256:L.sha(cBefore),sourceSha256:L.sha(after),compilerInputSha256:L.sha(cAfter),sourceBytes:after.length,compilerBytes:cAfter.length,orderChanged:!!hypothesis,identifierBridge:{inheritedReceipt:old+'evidence/source-bridge-v2.json',originalCompilerIdentifierNamesPreserved:true,exactInverseChecked:true,edits:bRow.edits},expectedEntries:closures.find(x=>x.owner===owner).expectedEntries});
}
need(permutationAudits.length===5&&permutationAudits.reduce((n,x)=>n+x.blocks.length,0)===12,'exact five permutations/twelve blocks');
function archive(name,map){const bytes=B.zip(map);L.write(scope+'evidence/'+name,bytes);const back=B.unzip(L.fs.readFileSync(L.abs(scope+'evidence/'+name)));need(back.size===map.size,'archive count');const entries=[];for(const [entry,b]of map){const x=back.get(entry).get();need(x.equals(b),'archive byte readback');entries.push({entry,bytes:b.length,sha256:L.sha(x)});}L.save(scope+'evidence/'+name+'.entries.json',{archive:name,sha256:L.sha(bytes),bytes:bytes.length,completeReadback:true,entries});}
archive('sources-before.zip',beforeMap);archive('compiler-before.zip',compilerBeforeMap);archive('sources-h1.zip',sourceMap);archive('compiler-h1.zip',compilerMap);
L.write(scope+'namespace-config.json',configBytes);
const donorPath=inputs.dependencies[0].path,donorBytes=L.read(donorPath,'inherited-donor-view'),donor=B.unzip(donorBytes);need(L.sha(donorBytes)===inputs.dependencies[0].sha256,'donor container binding');
for(const f of ['summary.json','audit.jsonl','artifacts.json'])L.pin('fabric-mod/build/events-payload-v8-proof/namespace-view-v2/'+f,'inherited-donor-provenance');
const prov=L.json('fabric-mod/build/events-payload-v8-proof/namespace-view-v2/summary.json','inherited-view-provenance');
const donorInventory=[],donorByName=new Map(),violations=[];
for(const [entry,z]of donor){need(entry.endsWith('.class'),'class-only donor');const b=z.get(),m=B.info(b);need(entry===m.name+'.class','donor name-entry');const unalias=config.aliases.find(x=>x.temporary===m.name)?.original||m.name;if(denied.has(entry)||denied.has(unalias+'.class'))violations.push(entry);donorByName.set(m.name,{entry,bytes:b,meta:m});donorInventory.push({entry,sha256:L.sha(b),bytes:b.length,originalIdentity:unalias,denied:false});}
need(violations.length===0,'donor leaked original attempted target implementation');
const lombokBytes=L.read(inputs.dependencies[1].path,'annotation-only-compiler-dependency');need(L.sha(lombokBytes)===inputs.dependencies[1].sha256,'lombok binding');const lombok=B.unzip(lombokBytes),lombokRows=[];
for(const [entry,z]of lombok){if(!entry.endsWith('.class'))continue;need(!denied.has(entry),'lombok selected target');need(!donor.has(entry),'duplicate ordered compiler supplier');lombokRows.push({entry,sha256:L.sha(z.get()),bytes:z.size});}
L.save(scope+'evidence/donor-inventory.json',{path:donorPath,sha256:L.sha(donorBytes),bytes:donorBytes.length,inheritedLateQualification:'Existing sealed v8 namespace view; new first-read identity pins cannot prove historical creation/execution timing. Current actual contents and saved input container hash checked; original targeted implementations denied across the entire old attempted universe.',entries:donorInventory,deniedEntries:wholeAttempted,violations,uniqueClassSuppliers:true,multiReleaseSelection:false,provenance:prov});
L.save(scope+'evidence/lombok-inventory.json',{path:inputs.dependencies[1].path,sha256:L.sha(lombokBytes),entries:lombokRows});
const mapping=new Map(config.aliases.map(a=>[a.original,a.temporary]));
const refs=[];for(const entry of expected){const m=all.get(entry.slice(0,-6)).meta;const references=new Set(m.classReferences);for(const u of m.utf8)for(const match of u.matchAll(/L([^;<:()\[\]]+)(?=[;<])/g))references.add(match[1]);for(let t of references){if(t.startsWith('['))continue;const mapped=mapping.get(t)||t;if(retainedSet.has(t))refs.push({from:m.name,to:t,resolution:'owned-source'});else if(donorByName.has(mapped))refs.push({from:m.name,to:t,compilerIdentity:mapped,resolution:'pinned-donor-entry',entrySha256:L.sha(donorByName.get(mapped).bytes)});else if(lombok.has(t+'.class'))refs.push({from:m.name,to:t,resolution:'pinned-lombok'});else refs.push({from:m.name,to:t,resolution:t.startsWith('java/')||t.startsWith('javax/')||t.startsWith('jdk/')?'pinned-JDK17-platform':'unresolved-preflight'});}}
const plan={schema:'events-order-v9-fresh-source-hypothesis-v1',registeredAt:new Date().toISOString(),hypothesis:'H1: five exact guarded declaration permutations; exclude only the witnessed non-order singleton from old successful compiler scope03; retain every other complete unit.',materialHypothesesRegistered:1,maxMaterialHypotheses:3,optionalSubsetRegistered:false,oldTrialReplayed:false,reservationException:'cycle-v9-coordination/reserved-inputs.json allowances events-order-v9; explicit user assignment',excludedOwner:excluded,wholeOriginalAttemptedOwners:[...fullAttemptedOwners],wholeOriginalAttemptedEntries:wholeAttempted,nativeOriginalClassCount:all.size,sourceUnits:retained,expectedEntries:expected,closures,sources:newSources,dependencies:inputs.dependencies,selectedEdges:edges,removedReferences,nativeReferenceResolution:refs,sourceClosureKnownFailureAvoided:researchResult.closurePlanning.oldOptionalSubset.brokenRetainedSuperclassEdges,policy:'resolved-class-structure-v1',oracleSha256:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',promotionRequirement:'Successful genuine JDK17 compiler, exact complete native-metadata-derived inventory, unchanged strict full scope passing including all five owners and dependent child; never admit old49MATCH or isolated children.',build};
L.save(scope+'selection.json',plan);L.save(scope+'evidence/source-order-audit.json',{sources:permutationAudits,permutations:permutationAudits.length,blocks:12,allOutsideBytesPreserved:true});
L.save(scope+'evidence/original-native-metadata.json',{originalSha256:L.sha(originalBytes),entries:expected.map(x=>({entry:x,...all.get(x.slice(0,-6)).meta})),omitted:{entry:excluded+'.class',...all.get(excluded).meta}});
console.log(JSON.stringify({status:'PREPARED',sourceUnits:retained.length,expectedClasses:expected.length,nativeOriginalClasses:all.size,wholeDeniedEntries:wholeAttempted.length,permutations:permutationAudits.length,blocks:12,donorClasses:donor.size,selectedEdges:edges.length,unresolvedPreflightReferences:refs.filter(x=>x.resolution==='unresolved-preflight').length}));
