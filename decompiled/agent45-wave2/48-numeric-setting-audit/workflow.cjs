'use strict';
const a=require('./audit.cjs');
const {fs,path,ROOT,OWN,PRIOR,PRIOR_BUILD,OWNER,ENTRY,EXCLUDED_BOOLEAN,J17,J21,sha,abs,rel,assert,write,save,pin,json,files,native,zip}=a;
const BASE='decompiled/roundtrip-candidates/';
const PARENT='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC';
const own=p=>path.join(OWN,p);
function classInfo(b){
  let p=0;const u1=()=>b[p++],u2=()=>{const x=b.readUInt16BE(p);p+=2;return x;},u4=()=>{const x=b.readUInt32BE(p);p+=4;return x;};
  assert(u4()===0xcafebabe,'Class magic');const minor=u2(),major=u2(),count=u2(),cpStart=p,pool=[null];
  for(let i=1;i<count;i++){const start=p,t=u1();let v;
    if(t===1){const n=u2();v=b.toString('utf8',p,p+n);p+=n;}
    else if([3,4].includes(t)){v=b.subarray(p,p+4).toString('hex');p+=4;}
    else if([5,6].includes(t)){v=b.subarray(p,p+8).toString('hex');p+=8;pool[i]={tag:t,value:v,start,end:p};pool[++i]=null;continue;}
    else if([7,8,16,19,20].includes(t))v=u2();
    else if([9,10,11,12,17,18].includes(t))v=[u2(),u2()];
    else if(t===15)v=[u1(),u2()];else throw Error('Unknown CP tag '+t);
    pool[i]={tag:t,value:v,start,end:p};
  }
  const cpEnd=p,utf=n=>pool[n]?.value,cls=n=>n?utf(pool[n].value):null;
  const access=u2(),owner=cls(u2()),parent=cls(u2()),interfaces=Array.from({length:u2()},()=>cls(u2()));
  function attributes(){return Array.from({length:u2()},()=>{const name=utf(u2()),length=u4(),start=p;p+=length;assert(p<=b.length,'Attribute bound');return {name,start,length,sha256:sha(b.subarray(start,p))};});}
  function members(){return Array.from({length:u2()},()=>{const start=p,access=u2(),name=utf(u2()),descriptor=utf(u2()),attrs=attributes();const code=attrs.find(x=>x.name==='Code');let codeInfo=null;
    if(code){let q=code.start;const maxStack=b.readUInt16BE(q),maxLocals=b.readUInt16BE(q+2),n=b.readUInt32BE(q+4);q+=8;codeInfo={maxStack,maxLocals,start:q,length:n,sha256:sha(b.subarray(q,q+n))};}
    return {name,descriptor,access,start,end:p,attributes:attrs,code:codeInfo};});}
  const fields=members(),methods=members(),attrs=attributes();assert(p===b.length,'Class trailing bytes');
  const signature=attrs.find(x=>x.name==='Signature');
  const refs=pool.flatMap(x=>{if(!x||![9,10,11].includes(x.tag))return [];const nt=pool[x.value[1]].value;return [{kind:x.tag,owner:cls(x.value[0]),name:utf(nt[0]),descriptor:utf(nt[1])}];});
  return {owner,parent,interfaces,major,minor,access,constantPoolSha256:sha(b.subarray(cpStart,cpEnd)),signature:signature?utf(b.readUInt16BE(signature.start)):null,fields,methods,attributes:attrs,references:refs,pool};
}
function manifestRows(d){const rows=['classes','accepted','entries','rows'].map(k=>d[k]).find(Array.isArray);assert(rows,'No admission row collection');return rows;}
function identity(r){const e=typeof r==='string'?r:['entry','original_entry','classEntry','originalEntry','name'].map(k=>r[k]).find(x=>typeof x==='string');assert(e?.endsWith('.class'),'Admission identity missing');return e;}
function pipeline(r){const kind=r.pipeline||r.classification;assert(typeof kind==='string','No admission pipeline for '+identity(r));if(kind.includes('adapted'))return 'adapted';if(kind.startsWith('ordinary'))return 'ordinary';throw Error('Unknown admission classification '+kind);}
function provenance(){
  const recorded=json(PRIOR+'/inventory.json'),current=json('decompiled/agent45-wave2/48-numeric-setting-audit/evidence/protected-prior-trees.json');
  for(const r of recorded.files){const b=pin(r.path,'prior seal member verification');assert(b.length===r.bytes && sha(b)===r.sha256,'Prior inventory mismatch '+r.path);}
  const treePaths=current.find(t=>t.root===PRIOR).files.map(x=>x.path).sort(),sealedPaths=recorded.files.map(x=>x.path).concat(PRIOR+'/inventory.json').sort();
  assert(JSON.stringify(treePaths)===JSON.stringify(sealedPaths),'Prior seal completeness mismatch');
  const buildArchive=zip(pin(PRIOR+'/archives/complete-owned-build.zip','prior separate build preservation archive')),buildTree=current.find(t=>t.root===PRIOR_BUILD).files;
  assert(buildArchive.names.length===buildTree.length,'Prior archived build closure count');
  for(const r of buildTree){const name=r.path.slice(PRIOR_BUILD.length+1);assert(sha(buildArchive.read(name))===r.sha256,'Prior archived build hash '+name);}
  save('evidence/provenance-scope-correction.json',{priorAttempt:'evidence/blocker-provenance.json',cause:'Audit assertion initially compared the decompiled-only inventory with decompiled plus build trees. The supplier explicitly seals build bytes in its separate complete-owned-build archive.',change:'Check decompiled inventory and the separate full build archive against their declared scopes.',supplierBytesChanged:false,substantiveBlocker:false});
  save('evidence/prior-seal-check.json',{status:'PASS',sealedFiles:recorded.files.length,actualFiles:treePaths.length,buildFilesVerified:buildTree.length,inventorySha256:sha(pin(PRIOR+'/inventory.json','prior seal')),scope:'Prior decompiled-only inventory and separate matching full build archive checked against their exact declared scopes; no supplier is treated as recovered.'});
  const admitted=new Map(),duplicates=[],chain=[],counts=()=>({ordinary:[...admitted.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...admitted.values()].filter(x=>x.pipeline==='adapted').length,union:admitted.size});
  function add(manifest,expected){const d=json(manifest,'admitted identity manifest'),rows=manifestRows(d),local={ordinary:0,adapted:0};for(const r of rows){const e=identity(r),kind=pipeline(r);local[kind]++;if(admitted.has(e))duplicates.push(e);admitted.set(e,{entry:e,pipeline:kind,manifest});}if(expected)for(const k of ['ordinary','adapted'])assert(local[k]===expected[k],'Contribution count '+manifest+' '+k);return local;}
  const basePath=BASE+'cycle-index-v8/class-index.json';add(basePath,{ordinary:279,adapted:223});
  const v9Path=BASE+'coordinator-admissions-v9/admissions-008.json',v9=json(v9Path,'admission v9 checkpoint');
  assert(sha(pin(v9.baseline.path,'v8 hash link'))===v9.baseline.sha256,'v8 checkpoint hash');
  for(const c of v9.contributions)add(c.path,{ordinary:c.new_ordinary,adapted:c.new_adapted});
  assert(JSON.stringify(counts())===JSON.stringify(v9.current),'v9 independently reconstructed counts');
  let previous=v9Path;
  for(let n=1;n<=18;n++){
    const manifest=BASE+'coordinator-admissions-v10/admissions-'+String(n).padStart(3,'0')+'.json',d=json(manifest,'admissions018 chain');
    assert(d.previous.path===previous,'Admission predecessor path '+n);assert(sha(pin(previous,'admission predecessor'))===d.previous.sha256,'Admission predecessor hash '+n);
    const before=counts();for(const k of ['ordinary','adapted','union'])assert(before[k]===d.previous[k],'Previous count '+n+' '+k);
    assert(sha(pin(d.contribution.path,'hash linked contribution'))===d.contribution.sha256,'Contribution hash '+n);
    const delta=add(d.contribution.path,{ordinary:d.contribution.new_ordinary,adapted:d.contribution.new_adapted}),after=counts();
    for(const k of ['ordinary','adapted','union'])assert(after[k]===d.current[k],'Current count '+n+' '+k);
    chain.push({manifest,sha256:sha(pin(manifest,'chain receipt')),contribution:d.contribution.path,delta,current:after});previous=manifest;
  }
  assert(duplicates.length===0 && admitted.size===668 && counts().ordinary===336 && counts().adapted===332,'admissions018 disjoint union');
  const original=zip(pin('lunar-original.jar','original archive closure census'));
  const closure=original.names.filter(n=>n===ENTRY||(n.startsWith(OWNER+'$')&&n.endsWith('.class'))).sort();
  assert(closure.length===1 && closure[0]===ENTRY,'Numeric original owner closure');assert(!admitted.has(ENTRY),'Numeric overlaps admissions018');
  const originalClass=original.read(ENTRY),facts=classInfo(originalClass);assert(facts.owner===OWNER,'Original physical owner');
  assert(sha(originalClass)===json(PRIOR+'/result.json').numeric.original_sha256,'Original class byte hash');
  const reserved=json(BASE+'cycle-v11-coordination/reserved-inputs.json','read-only reservation snapshot');const reservations=new Set();
  function walk(v){if(Array.isArray(v))for(const x of v)walk(x);else if(v&&typeof v==='object')for(const x of Object.values(v))walk(x);else if(typeof v==='string'&&v.startsWith('com/')){if(v.endsWith('.class'))reservations.add(v);else if(!/[.;\[<>() ]/.test(v))reservations.add(v+'.class');}}
  walk(reserved);assert(!reservations.has(ENTRY),'Numeric overlaps reservation snapshot');
  save('evidence/admissions018-disjointness.json',{status:'PASS',baseline:counts(),duplicates,chain,entries:[...admitted.values()].sort((x,y)=>x.entry.localeCompare(y.entry)),numericClosure:closure,admittedOverlap:[],reservationOverlap:[],reservationSnapshot:BASE+'cycle-v11-coordination/reserved-inputs.json',exclusions:{booleanNotAdmitted:!admitted.has(EXCLUDED_BOOLEAN+'.class'),booleanAudited:false,coordinatorNumberFormatParseAudited:false},admissionWritten:false});
  write('evidence/original/'+ENTRY,originalClass);
  delete facts.pool;save('evidence/original-numeric-facts.json',{entry:ENTRY,sha256:sha(originalClass),bytes:originalClass.length,...facts});
  save('evidence/original-closure.json',{archive:'lunar-original.jar',sha256:sha(pin('lunar-original.jar','original archive')),mainJarClassEntries:original.names.filter(n=>n.endsWith('.class')).length,owner:OWNER,closure:closure.map(entry=>({entry,bytes:original.read(entry).length,sha256:sha(original.read(entry))})),complete:true,selectedIdentities:1});
  console.log(JSON.stringify({baseline:counts(),originalClosure:closure,priorSeal:'PASS',booleanExcluded:true}));
}
function repairs(){
  const source='decompiled/render-complete/raw/'+OWNER+'.java',raw=pin(source,'independent original CFR source input');
  assert(sha(raw)===sha(pin(PRIOR+'/sources/raw/'+OWNER+'.java','worker raw source comparison')),'Raw source provenance');
  write('sources/raw/'+OWNER+'.java',raw);let s=raw.toString('utf8'),changes=[];
  function replace(old,replacement,label,all=false){const count=s.split(old).length-1;assert(count>0&& (all||count===1),'Repair span count '+label);s=all?s.split(old).join(replacement):s.replace(old,replacement);changes.push({label,occurrences:count,old,replacement});}
  replace('<T extends Number>','<T extends Number & Comparable<T>>','original generic Signature bound');
  replace('    @Override\n    public /* synthetic */ void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object object) {\n        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Number)object);\n    }\n','','let javac generate the original bridge shape');
  replace('public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2) {','@Override\n    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(T t2) {','compiler implementation method-name view');
  replace('this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(','this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.<T>OOOIOHCCCRHHIIRHHIORRIOIRORICO(','restore erased generic invocation casts',true);
  replace('super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Float.valueOf(f))','super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Float.valueOf(f))','Float erasure cast');
  replace('super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(d)','super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Double.valueOf(d))','Double erasure cast');
  replace('return Codec.','return (Codec<T>)(Codec<?>)Codec.','Codec erasure cast',true);
  replace('return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.','return (Codec<T>)(Codec<?>)com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.','qualify original utility against inherited type shadow',true);
  const old=s.split('\n').find(x=>x.includes('Number number = clazz =='));
  replace(old,'        Number number;\n        if (clazz == Integer.class) {\n            number = Integer.valueOf((int)Math.round(d));\n        } else if (clazz == Float.class) {\n            number = Float.valueOf(d.floatValue());\n        } else if (clazz == Byte.class) {\n            number = Byte.valueOf((byte)Math.round(d));\n        } else if (clazz == Long.class) {\n            number = Long.valueOf(Math.round(d));\n        } else if (clazz == Short.class) {\n            number = Short.valueOf((short)Math.round(d));\n        } else {\n            number = d;\n        }','original branch-local numeric assignments');
  assert(sha(Buffer.from(s))===sha(pin(PRIOR+'/sources/repaired01/'+OWNER+'.java','source repair byte comparison')),'Repaired01 source differs');
  write('sources/repaired01/'+OWNER+'.java',s);write('sources/repaired02/'+OWNER+'.java',s);
  assert(sha(Buffer.from(s))===sha(pin(PRIOR+'/sources/repaired02/'+OWNER+'.java','source repaired02 comparison')),'Repaired02 source differs');
  replace('return (K)number;','return (K)(Object)number;','retain original CHECKCAST Number at conversion pc116');
  assert(sha(Buffer.from(s))===sha(pin(PRIOR+'/sources/repaired03/'+OWNER+'.java','final source equality comparison')),'Repaired03 source differs');
  write('sources/repaired03/'+OWNER+'.java',s);
  save('evidence/source-repairs-reproduced.json',{status:'PASS',owner:OWNER,rawSha256:sha(raw),finalSha256:sha(Buffer.from(s)),exactPriorStagesReproduced:['repaired01','repaired02','repaired03'],changes,noInventedMethods:true,compilerMethodIdentityView:true,booleanSourceReadForCompilation:false,sourceIdentityClaim:false});
  console.log(JSON.stringify({sourceRepairs:'PASS',changes:changes.length,finalSha256:sha(Buffer.from(s))}));
}
function setupTools(){
  const context=json(PRIOR+'/view-context.json'),asm=context.asm.map(r=>{const b=pin(r.path,'actual ASM offline helper dependency');assert(sha(b)===r.sha256,'ASM dependency hash');return abs(r.path);});
  fs.mkdirSync(own('build/empty-sourcepath'),{recursive:true});
  for(const [tag,source] of [['current','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'],['historical',BASE+'lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java']]){
    write('tools/'+tag+'/RecoveredClassVerifier.java',pin(source,'unchanged '+tag+' strict source'));
    assert(native('compile-verifier-'+tag,J21+'/bin/javac.exe',['--release','17','-g:none','-proc:none','-implicit:none','-sourcepath',own('build/empty-sourcepath'),'-d',own('build/verifiers/'+tag),own('tools/'+tag+'/RecoveredClassVerifier.java')])===0,'Compile '+tag+' verifier');
  }
  const helperPaths=[];
  for(const [name,source] of [['CompilationNamespaceView','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'],['PruneDeadFrameLocals','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'],['Task10MethodView',PRIOR+'/tools/Task10MethodView.java'],['AuditFrameBytes',BASE+'apollo-common-v9/AuditFrameBytes.java']]){
    const b=pin(source,'unchanged offline helper source');if(['CompilationNamespaceView','PruneDeadFrameLocals'].includes(name))assert(sha(b)===sha(pin(PRIOR+'/tools/'+name+'.java','prior helper identity')),'Worker/helper source drift '+name);
    write('tools/helpers/'+name+'.java',b);helperPaths.push(own('tools/helpers/'+name+'.java'));
  }
  assert(native('compile-audit-and-view-tools',J21+'/bin/javac.exe',['--release','17','-g:none','-proc:none','-implicit:none','-classpath',asm.join(path.delimiter),'-sourcepath',own('build/empty-sourcepath'),'-d',own('build/helpers'),...helperPaths])===0,'Compile helper tools');
  save('evidence/tool-context.json',{asm:context.asm,helperClasspath:[own('build/helpers'),...asm].join(path.delimiter),currentVerifierSha256:sha(pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','current verifier')),historicalVerifierSha256:sha(pin(BASE+'lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java','historical verifier'))});
  for(const [tag,j] of [['jdk17',J17],['jdk21',J21]])assert(native(tag+'-javac-version',j+'/bin/javac.exe',['-version'])===0,'Compiler version');
  assert(native('jdk21-java-version',J21+'/bin/java.exe',['-version'])===0,'Runtime version');
  assert(native('original-numeric-javap',J21+'/bin/javap.exe',['-v','-p','-c','-s','-classpath',abs('lunar-original.jar'),OWNER.replaceAll('/','.')])===0,'Original javap');
  assert(native('original-parent-javap',J21+'/bin/javap.exe',['-v','-p','-c','-s','-classpath',abs('lunar-original.jar'),PARENT.replaceAll('/','.')])===0,'Parent javap');
  console.log('Independent unchanged tools compiled; original bytecode witnesses saved.');
}
function writeZip(p,members){
  const crcTable=Array.from({length:256},(_,n)=>{let c=n;for(let i=0;i<8;i++)c=c&1?0xedb88320^(c>>>1):c>>>1;return c>>>0;});
  const crc=b=>{let c=0xffffffff;for(const x of b)c=crcTable[(c^x)&255]^(c>>>8);return (c^0xffffffff)>>>0;};
  const chunks=[],central=[];let offset=0;
  for(const [name,b] of [...members.entries()].sort(([x],[y])=>x.localeCompare(y))){
    const n=Buffer.from(name),hash=crc(b),local=Buffer.alloc(30);local.writeUInt32LE(0x04034b50);local.writeUInt16LE(20,4);local.writeUInt32LE(hash,14);local.writeUInt32LE(b.length,18);local.writeUInt32LE(b.length,22);local.writeUInt16LE(n.length,26);
    const c=Buffer.alloc(46);c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt32LE(hash,16);c.writeUInt32LE(b.length,20);c.writeUInt32LE(b.length,24);c.writeUInt16LE(n.length,28);c.writeUInt32LE(offset,42);
    chunks.push(local,n,b);central.push(c,n);offset+=local.length+n.length+b.length;
  }
  const cd=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(members.size,8);end.writeUInt16LE(members.size,10);end.writeUInt32LE(cd.length,12);end.writeUInt32LE(offset,16);
  const bytes=Buffer.concat([...chunks,cd,end]);write(p,bytes);const readBack=zip(bytes);assert(readBack.names.length===members.size,'New archive closure');for(const [name,b] of members)assert(readBack.read(name).equals(b),'New archive readback '+name);
  return {path:rel(own(p)),sha256:sha(bytes),bytes:bytes.length,members:[...members].map(([entry,b])=>({entry,bytes:b.length,sha256:sha(b)}))};
}
function compareArchives(actualPath,expectedPath,label){
  const actual=zip(pin(actualPath,'fresh '+label+' view output')),expected=zip(pin(expectedPath,'independent '+label+' member comparison'));
  assert(JSON.stringify([...actual.names].sort())===JSON.stringify([...expected.names].sort()),label+' exact archive identities');
  const members=actual.names.map(entry=>{const b=actual.read(entry),e=expected.read(entry);assert(b.equals(e),label+' class bytes differ '+entry);return {entry,sha256:sha(b),bytes:b.length};});
  return {label,fresh:rel(actualPath),prior:expectedPath,memberCount:members.length,allClassBytesIdentical:true,members};
}
function dependencies(){
  const original=zip(pin('lunar-original.jar','fresh genuine dependency extraction')),plan=json(PRIOR+'/compiler-inputs.json'),config=json(PRIOR+'/namespace-config.json');
  const expected=config.classEntries.slice().sort();assert(!expected.includes(ENTRY)&&!expected.includes(EXCLUDED_BOOLEAN+'.class'),'Selected implementations excluded from lookup');
  const originalArchive=zip(pin(PRIOR+'/archives/genuine-declaration-view.zip','prior genuine supplier archive')),donors=new Map();
  const genuine=plan.suppliers.filter(r=>r.container==='lunar-original.jar');assert(JSON.stringify(genuine.map(r=>r.entry).sort())===JSON.stringify(expected),'Genuine supplier manifest/config closure');
  assert(JSON.stringify(originalArchive.names.slice().sort())===JSON.stringify(expected),'Genuine prior archive closure');
  for(const r of genuine){const b=original.read(r.entry),f=classInfo(b);assert(f.owner+'.class'===r.entry,'Dependency physical owner '+r.entry);assert(sha(b)===r.sha256&&b.length===r.bytes,'Dependency original hash '+r.entry);assert(originalArchive.read(r.entry).equals(b),'Genuine prior entry bytes '+r.entry);donors.set(r.entry,b);}
  const genuineOutput=writeZip('build/dependencies/genuine-declarations.jar',donors);
  const lombokPath=BASE+'events/dependencies/lombok-1.18.30.jar',lombok=zip(pin(lombokPath,'genuine local annotation dependency'));
  const annotation=lombok.read('lombok/Generated.class'),priorAnnotation=zip(pin(PRIOR+'/archives/lombok-generated.zip','prior annotation archive')).read('lombok/Generated.class');
  assert(annotation.equals(priorAnnotation),'Annotation original bytes');const annotationOutput=writeZip('build/dependencies/lombok-generated.jar',new Map([['lombok/Generated.class',annotation]]));
  write('config/namespace-config.json',pin(PRIOR+'/namespace-config.json','exact namespace/filter config reproduced'));
  const context=json(rel(own('evidence/tool-context.json'))),helper=context.helperClasspath;
  save('evidence/dependency-view-preregistration.json',{selectedTarget:ENTRY,excludedImplementations:[ENTRY,EXCLUDED_BOOLEAN+'.class'],exactClassEntries:expected,genuineSupplierArchive:genuineOutput,annotationArchive:annotationOutput,namespaceAliases:config.aliases,compilerOnlyVisibilityChanges:config.visibility,qualifiedLookupOnly:true,noRecoveryCreditForDependencies:true,originalFrameOrBodyTransferToTargets:false});
  assert(native('build-namespace-view',J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'CompilationNamespaceView','build-view','--config',own('config/namespace-config.json'),'--input',abs('lunar-original.jar'),'--output',own('build/namespace-view'),'--tool-source',own('tools/helpers/CompilationNamespaceView.java')])===0,'Build namespace view');
  const namespaceComparison=compareArchives(own('build/namespace-view/view.jar'),PRIOR_BUILD+'/namespace-view/view.jar','namespace');
  const ns=zip(pin(own('build/namespace-view/view.jar'),'new namespace compiler dependency'));
  const declarations=[['COIRICIRIIORIRCORHOHICHOHHHRHO','CCIHRCIHIIRIRCCRORROORHRRRICCC','(L'+PARENT+';)V'],['OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','(L'+PARENT+';Ljava/lang/String;)V']];
  const parentBefore=classInfo(ns.read(PARENT+'.class'));
  for(const [old,,desc] of declarations)assert(parentBefore.methods.filter(m=>m.name===old&&m.descriptor===desc&&m.access===1).length===1,'Real inherited implementation '+old);
  const targetOriginal=classInfo(original.read(ENTRY));assert(!targetOriginal.references.some(r=>r.owner===PARENT&&declarations.some(([name,,desc])=>r.name===name&&r.descriptor===desc)),'Target directly calls renamed parent implementation');
  const mapping=ns.names.slice().sort().map(n=>'class\t'+n+'\t'+sha(ns.read(n))).concat(declarations.map(([old,to,d])=>['method',PARENT,old,to,d,'0001','0001'].join('\t'))).join('\n')+'\n';
  write('config/inherited-api-map.tsv',mapping);
  assert(native('build-inherited-api-view',J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'Task10MethodView','jar',own('build/namespace-view/view.jar'),own('config/inherited-api-map.tsv'),own('build/dependencies/inherited-api-view.jar'),own('evidence/inherited-api-audit.tsv')])===0,'Inherited API compiler view');
  const inheritedComparison=compareArchives(own('build/dependencies/inherited-api-view.jar'),PRIOR_BUILD+'/inherited-api-view.jar','inherited-api');
  const finalView=zip(pin(own('build/dependencies/inherited-api-view.jar'),'final compiler dependency view'));
  assert(!finalView.names.includes(ENTRY)&&!finalView.names.includes(EXCLUDED_BOOLEAN+'.class'),'Implementation lookup filter preserved');
  const rows=[];
  for(const entry of expected){const originalBytes=original.read(entry);const alias=config.aliases.find(x=>x.original+'.class'===entry);const outputEntry=alias?alias.temporary+'.class':entry;rows.push({originalEntry:entry,originalSha256:sha(originalBytes),lookupEntry:outputEntry,lookupSha256:sha(finalView.read(outputEntry)),recovered:false,genuine:true});}
  save('evidence/compiler-suppliers.json',{status:'PASS',suppliers:rows,annotation:{entry:'lombok/Generated.class',source:lombokPath,sha256:sha(annotation),recovered:false},selectedImplementationsAbsent:true,originalPoolOrBodyInjectedIntoTarget:false,namespaceComparison,inheritedComparison,qualifiedLookupOnly:true});
  save('evidence/compiler-context.json',{targetOwner:OWNER,source:rel(own('sources/repaired03/'+OWNER+'.java')),compiler:J17+'/bin/javac.exe',options:['-J-Xmx768m','--release','17','-g:none','-proc:none','-implicit:none','-encoding','UTF-8','-verbose'],sourcepath:rel(own('build/empty-sourcepath')),classpath:[rel(own('build/dependencies/inherited-api-view.jar')),rel(own('build/dependencies/lombok-generated.jar'))],genuineClasspath:[genuineOutput.path,annotationOutput.path],namespaceClasspath:[rel(own('build/namespace-view/view.jar')),annotationOutput.path],onlyTargetSources:[OWNER+'.java'],booleanExcluded:true});
  console.log(JSON.stringify({dependencies:'PASS',allSuppliersFromGenuineInputs:true,namespaceReproduced:true,inheritedApiReproduced:true,targetLookupAbsent:true}));
}
function compileProbe(label,sourceStage,view,jdk,expectedExit){
  const config=json(rel(own('evidence/compiler-context.json'))),out=own('build/targets/'+label),source=own('sources/'+sourceStage+'/'+OWNER+'.java');
  const classpath=view==='genuine'?config.genuineClasspath:view==='namespace'?config.namespaceClasspath:config.classpath;
  const outputRelative='build/targets/'+label;assert(!fs.existsSync(out),'Compile output already exists');fs.mkdirSync(out,{recursive:true});
  const sourceBytes=pin(source,'exact numeric-only compiler input'),paths=classpath.map(abs);for(const p of paths)pin(p,'exact compiler lookup input');
  assert(fs.readdirSync(abs(config.sourcepath)).length===0,'Empty explicit sourcepath');
  const argv=[...config.options,'-sourcepath',abs(config.sourcepath),'-classpath',paths.join(path.delimiter),'-d',out,source];
  save('evidence/'+label+'-compiler-spec.json',{compiler:jdk+'/bin/javac.exe',argv,source:{path:rel(source),sha256:sha(sourceBytes)},classpath:paths.map(p=>({path:rel(p),sha256:sha(pin(p,'compiler dependency pin'))})),expectedIdentities:[ENTRY],sourcepathEmpty:true,annotationProcessing:false,implicitCompilation:false});
  const exit=native(label+'-compile',jdk+'/bin/javac.exe',argv);
  const emitted=files(out).map(p=>{const b=pin(p,'raw compiler emission retained'),f=classInfo(b);assert(f.owner+'.class'===path.relative(out,p).replaceAll('\\','/'),'Emitted physical owner');return {entry:f.owner+'.class',sha256:sha(b),bytes:b.length,path:rel(p)};});
  save('evidence/'+label+'-emissions.json',{compilerExit:exit,entries:emitted,expectedIdentities:[ENTRY],completeClosure:emitted.length===1&&emitted[0].entry===ENTRY,noDependencyRecovered:true});
  assert(exit===expectedExit,'Unexpected '+label+' compiler outcome '+exit);
  if(exit===0)assert(emitted.length===1&&emitted[0].entry===ENTRY,'Numeric-only emitted closure');
  return {exit,emitted,output:outputRelative};
}
function compilerProbes(){
  const results=[];
  results.push({label:'raw',...compileProbe('raw','raw','genuine',J21,1)});
  results.push({label:'namespace-only',...compileProbe('namespace-only','repaired01','namespace',J21,1)});
  results.push({label:'repaired02-jdk21',...compileProbe('repaired02-jdk21','repaired02','inherited',J21,0)});
  results.push({label:'repaired03-jdk17',...compileProbe('repaired03-jdk17','repaired03','inherited',J17,0)});
  const raw=fs.readFileSync(own('build/targets/repaired03-jdk17/'+ENTRY));
  const previous=pin(PRIOR_BUILD+'/repaired03/classes/'+ENTRY,'previous raw numeric compiler emission');assert(raw.equals(previous),'Independent raw compiler class differs from prior numeric emission');
  save('evidence/compiler-reproduction.json',{status:'PASS',results,finalRawSha256:sha(raw),priorRawSha256:sha(previous),byteIdenticalNumericRawReproduced:true,onlyNumericSourceCompiled:true,booleanCompiled:false,adaptationStillRequired:true});
  console.log(JSON.stringify({compilerReproduction:'PASS',retainedCompilerFailures:2,successfulNumericOnlyBuilds:2,rawNumericSha256:sha(raw)}));
}
function method(f,name,descriptor){const m=f.methods.filter(x=>x.name===name&&x.descriptor===descriptor);assert(m.length===1,'Expected exact method '+f.owner+'::'+name+descriptor);return m[0];}
function resolveMethod(f,index){const r=f.pool[index];assert(r&&[10,11].includes(r.tag),'Expected CP methodref');const nt=f.pool[r.value[1]].value;return {owner:f.pool[f.pool[r.value[0]].value].value,name:f.pool[nt[0]].value,descriptor:f.pool[nt[1]].value};}
function originalRepairWitnesses(){
  const original=zip(pin('lunar-original.jar','independent source repair witnesses')),b=original.read(ENTRY),f=classInfo(b),parentBytes=original.read(PARENT+'.class'),parent=classInfo(parentBytes),witnesses=[];
  assert(f.signature.startsWith('<T:Ljava/lang/Number;:Ljava/lang/Comparable<TT;>;>'),'Original Number & Comparable Signature');
  witnesses.push({owner:OWNER,kind:'class Signature',value:f.signature,sourceRepair:'generic bound'});
  const conversion=method(f,'OOOIOHCCCRHHIIRHHIORRIOIRORICO','(Ljava/lang/Double;)Ljava/lang/Number;'),code=b.subarray(conversion.code.start,conversion.code.start+conversion.code.length);
  assert(code[115]===0x2d&&code[116]===0xc0&&code[119]===0xb0,'Original redundant conversion CHECKCAST sequence');
  const index=code.readUInt16BE(117);assert(f.pool[f.pool[index].value].value==='java/lang/Number','Original CHECKCAST Number operand');
  witnesses.push({owner:OWNER,method:conversion.name,descriptor:conversion.descriptor,pcs:[115,116,119],instructionBytes:code.subarray(115,120).toString('hex'),castClass:'java/lang/Number',sourceRepair:'return (K)(Object)number'});
  const setter=method(f,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(Ljava/lang/Number;)V'),bridge=method(f,'RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','(Ljava/lang/Object;)V'),lambda=method(f,'HOORRIIIRORRORHRCIRCRCHROICCCC','()Z');
  assert(setter.access===1&&bridge.access===0x1001&&lambda.access===0x100a,'Original method identity/access witnesses');
  const bridgeCode=b.subarray(bridge.code.start,bridge.code.start+bridge.code.length);assert(bridgeCode[5]===0xb6,'Original bridge invokevirtual pc5');const dispatch=resolveMethod(f,bridgeCode.readUInt16BE(6));
  assert(dispatch.owner===OWNER&&dispatch.name===setter.name&&dispatch.descriptor===setter.descriptor,'Original Number setter bridge dispatch');
  assert(b.subarray(lambda.code.start,lambda.code.start+lambda.code.length).toString('hex')==='03ac','Original constructor BooleanSupplier false body');
  witnesses.push({owner:OWNER,method:bridge.name,descriptor:bridge.descriptor,access:'1001',pc:5,dispatch,sourceRepair:'javac bridge plus exact candidate-only method-name and ACC_BRIDGE restoration'});
  witnesses.push({owner:OWNER,method:lambda.name,descriptor:lambda.descriptor,access:'100a',pcs:[0,1],instructionBytes:'03ac',sourceRepair:'original constructor lambda name'});
  for(const [name,descriptor,pc,targetName,targetDesc] of [
    ['CCIHRCIHIIRIRCCRORROORHRRRICCC','(Ljava/lang/Object;)V',5,'COIRICIRIIORIRCORHOHICHOHHHRHO','(L'+PARENT+';)V'],
    ['CRRRHIIOROHIIOHRHHHRHOHIHCROHC','(Ljava/lang/Object;Ljava/lang/String;)V',6,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(L'+PARENT+';Ljava/lang/String;)V']]){
    const m=method(parent,name,descriptor),c=parentBytes.subarray(m.code.start,m.code.start+m.code.length);assert(m.access===0x1001&&c[pc]===0xb6,'Genuine parent synthetic dispatch');const to=resolveMethod(parent,c.readUInt16BE(pc+1));assert(to.owner===PARENT&&to.name===targetName&&to.descriptor===targetDesc,'Genuine inherited implementation dispatch');
    witnesses.push({owner:PARENT,method:name,descriptor,access:'1001',pc,dispatch:to,scope:'compiler dependency lookup only; no target body copied'});
  }
  save('evidence/independent-repair-witnesses.json',{status:'PASS',originalJarSha256:sha(pin('lunar-original.jar','original repair witness pin')),owner:OWNER,witnesses,sourceRepairReproduction:'evidence/source-repairs-reproduced.json',exactOriginalMethodsAndOffsets:true,originalBodiesPassedToCandidateAdapters:false});
}
function strict(label,input,expected){
  const results=[];
  for(const version of ['current','historical']){
    const report=own('reports/'+label+'-'+version+'.json');fs.mkdirSync(path.dirname(report),{recursive:true});
    const exit=native('strict-'+label+'-'+version,J21+'/bin/java.exe',['-Xmx768m','-cp',own('build/verifiers/'+version),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',input,'--output',report]);
    const d=json(rel(report),'full unchanged strict outcome');
    const brief={stage:label,version,exit,report:rel(report),reportSha256:sha(pin(report,'strict report')),selected:d.selected,matched:d.matched,mismatched:d.mismatched,unresolved:d.unresolved,originalMissing:d.original_missing,originalOnly:d.original_only_count,errors:d.errors,results:d.results};
    results.push(brief);save('evidence/'+label+'-strict-summary.json',results);
    assert(exit===expected,'Unexpected strict '+label+' '+version+' exit');assert(d.selected===1&&d.original_only_count===17431,'Entire original/singleton scope retained');assert(!d.target_classes_loaded_or_executed,'Verifier target execution forbidden');
    if(expected===0)assert(d.matched===1&&d.mismatched===0&&d.unresolved===0&&d.original_missing===0,'Strict final not complete MATCH');
  }
  return results;
}
function restoreNumeric(label){
  const helper=json(rel(own('evidence/tool-context.json'))).helperClasspath,input=own('build/targets/'+label),namespace=own('build/restored/'+label+'-namespace'),out=own('build/restored/'+label+'-identity');
  const retry=fs.existsSync(own('commands/restore-namespace-'+label+'/receipt.json'));
  if(retry){const receipt=json(rel(own('commands/restore-namespace-'+label+'/receipt.json')));assert(receipt.exit===2&&!fs.existsSync(namespace),'Unexpected/partial prior namespace restore');save('evidence/namespace-parent-correction.json',{priorReceipt:rel(own('commands/restore-namespace-'+label+'/receipt.json')),failure:'Missing new output parent directory build/restored; supplier rejected before processing any target bytes.',correction:'Create only the new audit output parent, then run the previously uncompleted restore in attempt02.',completedStrictCallsReplayed:false,supplierOrPolicyChanged:false});}
  fs.mkdirSync(path.dirname(namespace),{recursive:true});
  assert(native('restore-namespace-'+label+(retry?'-attempt02':''),J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'CompilationNamespaceView','restore','--config',own('config/namespace-config.json'),'--input',input,'--output',namespace,'--tool-source',own('tools/helpers/CompilationNamespaceView.java')])===0,'Candidate namespace restoration');
  const namespaceRoot=path.join(namespace,'classes'),b=pin(path.join(namespaceRoot,ENTRY),'namespace-restored candidate only input'),facts=classInfo(b);
  const rules=[
    [OWNER,'RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(Ljava/lang/Number;)V','0001','0001'],
    [OWNER,'lambda$new$0','HOORRIIIRORRORHRCIRCRCHROICCCC','()Z','100a','100a'],
    [OWNER,'RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','(Ljava/lang/Object;)V','1041','1001']];
  for(const [,name,,desc,access]of rules)assert(method(facts,name,desc).access===parseInt(access,16),'Candidate exact identity/access preregistration');
  write('config/'+label+'-candidate-map.tsv',['class\t'+ENTRY+'\t'+sha(b),...rules.map(r=>['method',...r].join('\t'))].join('\n')+'\n');
  save('evidence/'+label+'-identity-preregistration.json',{input:rel(namespaceRoot),entries:[{entry:ENTRY,sha256:sha(b)}],rules,originalWitnesses:'evidence/independent-repair-witnesses.json',originalBytecodeOrFrameInputs:[],candidateOnly:true,ordinaryClaim:false});
  assert(native('restore-method-identities-'+label,J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'Task10MethodView','dir',namespaceRoot,own('config/'+label+'-candidate-map.tsv'),out,own('evidence/'+label+'-identity-audit.tsv')])===0,'Candidate method identity restoration');
  if(label==='repaired03-jdk17'){
    for(const [current,prior] of [[path.join(namespaceRoot,ENTRY),PRIOR_BUILD+'/repaired03-namespace-restored/classes/'+ENTRY],[path.join(out,ENTRY),PRIOR_BUILD+'/repaired03-identity-restored/'+ENTRY]])assert(pin(current,'fresh adapted stage').equals(pin(prior,'prior candidate-only adapted stage')),'Restored candidate stage differs '+current);
  }
  return out;
}
function adaptedAudit(){
  pin(process.execPath,'actual independent audit controller runtime binary');originalRepairWitnesses();
  strict('repaired02-jdk21-raw',own('build/targets/repaired02-jdk21'),1);
  strict('repaired03-jdk17-raw',own('build/targets/repaired03-jdk17'),1);
  finishAdaptedAudit();
}
function finishAdaptedAudit(){
  const restored=restoreNumeric('repaired03-jdk17');strict('repaired03-jdk17-identity',restored,1);
  frameAudit();
}
function frameAudit(){
  const restored=own('build/restored/repaired03-jdk17-identity');
  const helper=json(rel(own('evidence/tool-context.json'))).helperClasspath;
  const build=abs('fabric-mod/build/agent45-wave2/48-numeric-setting-audit');assert(!fs.existsSync(build),'Frame audit build directory already exists');fs.mkdirSync(build,{recursive:true});
  const frameInput=path.join(build,'frame-input.tsv'),frameReport=path.join(build,'frame-adapter-report.json'),finalRoot=path.join(build,'final');
  save('evidence/frame-preregistration-attempt02.json',{selected:ENTRY,input:rel(restored),expectedInputSha256:sha(pin(path.join(restored,ENTRY),'frame candidate input')),tool:'tools/helpers/PruneDeadFrameLocals.java',policy:'uniform-compact-v1',output:rel(finalRoot),snapshot:rel(frameInput),report:rel(frameReport),originalInputArguments:[],originalFramesOrBodiesConsulted:false,scope:'Entire independent numeric singleton; no post-hoc class filtering',recoveredOrAdmittedSuppliers:0,priorRejectedReceipt:'commands/snapshot-candidate-frames/receipt.json',priorRejection:'Unchanged tool requires destinations below fabric-mod/build. Use only the matching optionally authorized new audit build root.',supplierOrPolicyChanged:false});
  assert(native('snapshot-candidate-frames-attempt02',J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'PruneDeadFrameLocals','--snapshot','--input',restored,'--report',frameInput])===0,'Frame input snapshot');
  assert(native('prune-candidate-frames',J21+'/bin/java.exe',['-Xmx768m','-cp',helper,'PruneDeadFrameLocals','--input',restored,'--expect-input',frameInput,'--source',own('tools/helpers/PruneDeadFrameLocals.java'),'--encoding','compact','--output',finalRoot,'--report',frameReport])===0,'Candidate frame adapter');
  const frame=json(rel(frameReport));assert(frame.classes.length===1&&frame.classes[0].entry===ENTRY,'Frame complete singleton scope');assert(frame.classes[0].changed_frames===18&&frame.classes[0].pruned_slots===30,'Numeric frame adapter reproduction');
  const final=pin(path.join(finalRoot,ENTRY),'fresh final adapted class'),qualified=pin(PRIOR_BUILD+'/numeric-qualified/'+ENTRY,'prior qualified numeric bytes');assert(final.equals(qualified),'Independent qualified final bytes differ');
  assert(native('independent-nonframe-byte-audit',J21+'/bin/java.exe',['-cp',own('build/helpers'),'AuditFrameBytes',path.join(restored,ENTRY),path.join(finalRoot,ENTRY),own('evidence/nonframe-byte-audit.json')])===0,'Independent AuditFrameBytes preservation');
  const preservation=json(rel(own('evidence/nonframe-byte-audit.json')));assert(preservation.status==='PASS'&&preservation.constant_pool_byte_identical&&preservation.all_nonframe_bytes_preserved&&preservation.methods.every(m=>m.code_bytes_unchanged),'Nonframe preservation report');
  const before=classInfo(fs.readFileSync(path.join(restored,ENTRY))),after=classInfo(final);assert(before.constantPoolSha256===after.constantPoolSha256,'Independent JS CP byte hash');
  const codeHashes=before.methods.map(m=>{const other=method(after,m.name,m.descriptor);assert(m.code?.sha256===other.code?.sha256,'Independent opcode/operand byte hash '+m.name);return {method:m.name,descriptor:m.descriptor,beforeCodeSha256:m.code?.sha256||null,afterCodeSha256:other.code?.sha256||null,unchanged:true};});
  const finalStrict=strict('final',finalRoot,0);
  save('evidence/qualification.json',{status:'INDEPENDENT_ADAPTED_STRUCTURAL_MATCH',owner:OWNER,entry:ENTRY,selectedIdentities:1,newOrdinaryRecommended:0,newAdaptedRecommended:1,newAdmitted:0,originalSha256:json(rel(own('evidence/original-closure.json'))).closure[0].sha256,sourceSha256:sha(pin(own('sources/repaired03/'+OWNER+'.java'),'final source')),rawSha256:sha(pin(own('build/targets/repaired03-jdk17/'+ENTRY),'raw numeric output')),namespaceRestoredSha256:sha(pin(own('build/restored/repaired03-jdk17-namespace/classes/'+ENTRY),'namespace output')),identityRestoredSha256:sha(pin(path.join(restored,ENTRY),'identity output')),finalSha256:sha(final),priorQualifiedSha256:sha(qualified),finalBytesReproduced:true,frameChanges:18,prunedSlots:30,constantPoolBytesPreservedDuringFrameAdapter:true,allNonframeBytesPreservedDuringFrameAdapter:true,codeHashes,strict:finalStrict.map(({results,...r})=>r),originalOnly:17431,targetClassesExecuted:0,booleanAudited:false,fullJvmVerification:false,sourceIdentityProven:false,runtimeEquivalenceProven:false,standaloneDependencyClosureProven:false});
  console.log(JSON.stringify({recommendation:'1 adapted identity; no admission',strictVersions:2,eachSelected:1,eachMatched:1,frameChanges:18,prunedSlots:30,finalSha256:sha(final),nonframePreservation:'PASS',targetExecution:0}));
}
const actions={provenance,repairs,setupTools,dependencies,compilerProbes,adaptedAudit,finishAdaptedAudit,frameAudit};
if(require.main===module){try{assert(actions[process.argv[2]],'Unknown workflow action');actions[process.argv[2]]();}catch(e){save('evidence/blocker-'+process.argv[2]+'.json',{status:'BLOCKED',phase:process.argv[2],error:e.message,stack:e.stack,at:new Date().toISOString()});console.error(e.stack);process.exitCode=1;}}
module.exports={...a,own,classInfo,PARENT,actions};
