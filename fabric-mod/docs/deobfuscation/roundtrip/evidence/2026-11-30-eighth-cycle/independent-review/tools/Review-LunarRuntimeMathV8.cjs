'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),zlib=require('node:zlib'),cp=require('node:child_process');
const temp='C:/Users/PC/AppData/Local/Temp/opencode/';
const assert=(value,message)=>{if(!value)throw Error(message);};
const sha=bytes=>crypto.createHash('sha256').update(bytes).digest('hex');
const json=name=>JSON.parse(fs.readFileSync(name,'utf8').replace(/^\uFEFF/,''));
const validSha=value=>typeof value==='string'&&/^[a-f0-9]{64}$/.test(value);
const write=(name,data)=>{const bytes=JSON.stringify(data,null,2)+'\n';fs.writeFileSync(name,bytes,{flag:'wx'});assert(fs.readFileSync(name,'utf8')===bytes,'Review output readback');};
const walk=dir=>fs.readdirSync(dir,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(dir,e.name)):[path.relative(process.cwd(),path.join(dir,e.name)).replaceAll('\\','/')]);
const crcTable=Array.from({length:256},(_,n)=>{for(let i=0;i<8;i++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
const crc=bytes=>{let value=0xffffffff;for(const byte of bytes)value=crcTable[(value^byte)&255]^(value>>>8);return(value^0xffffffff)>>>0;};
const archiveCache=new Map();
function zip(name){
 if(archiveCache.has(name))return archiveCache.get(name);
 const bytes=fs.readFileSync(name);let end=-1;
 for(let i=bytes.length-22;i>=Math.max(0,bytes.length-65557);i--)if(bytes.readUInt32LE(i)===0x06054b50&&i+22+bytes.readUInt16LE(i+20)===bytes.length){end=i;break;}
 assert(end>=0&&bytes.readUInt16LE(end+4)===0&&bytes.readUInt16LE(end+6)===0,'ZIP disk/end');
 const count=bytes.readUInt16LE(end+10),central=bytes.readUInt32LE(end+16),members=new Map();let cursor=central;
 assert(count===bytes.readUInt16LE(end+8)&&count<4096&&central+bytes.readUInt32LE(end+12)===end,'ZIP bounds');
 for(let i=0;i<count;i++){
  assert(bytes.readUInt32LE(cursor)===0x02014b50,'ZIP central signature');
  const flags=bytes.readUInt16LE(cursor+8),method=bytes.readUInt16LE(cursor+10),checksum=bytes.readUInt32LE(cursor+16),packedSize=bytes.readUInt32LE(cursor+20),size=bytes.readUInt32LE(cursor+24),n=bytes.readUInt16LE(cursor+28),x=bytes.readUInt16LE(cursor+30),c=bytes.readUInt16LE(cursor+32),local=bytes.readUInt32LE(cursor+42),entry=bytes.subarray(cursor+46,cursor+46+n).toString('utf8');
  assert(!(flags&1)&&(method===0||method===8)&&size<=16*1024*1024&&!members.has(entry)&&!/[\\:]/.test(entry)&&!entry.split('/').some(p=>!p||p==='.'||p==='..'),'ZIP member shape');
  assert(bytes.readUInt32LE(local)===0x04034b50&&bytes.readUInt16LE(local+8)===method,'ZIP local header');
  const ln=bytes.readUInt16LE(local+26),start=local+30+ln+bytes.readUInt16LE(local+28);
  assert(bytes.subarray(local+30,local+30+ln).toString('utf8')===entry&&start+packedSize<=central,'ZIP local binding');
  const packed=bytes.subarray(start,start+packedSize),expanded=method===0?packed:zlib.inflateRawSync(packed,{maxOutputLength:16*1024*1024});
  assert(expanded.length===size&&crc(expanded)===checksum,'ZIP expanded size/CRC');members.set(entry,{sha256:sha(expanded),bytes:expanded.length});cursor+=46+n+x+c;
 }
 assert(cursor===end,'ZIP complete directory');archiveCache.set(name,members);return members;
}
const baseline=new Set(json('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json').classes.map(r=>r.entry));
const holders=json('decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json').historicalHolderEntries;
assert(baseline.size===449&&holders.length===92,'Frozen baseline');for(const entry of holders)baseline.add(typeof entry==='string'?entry:entry.entry);
const configs=[{scope:'apollo-runtime-v8',artifacts:78,pairs:114,inventory:'7e57ce2f2882b3deb82d868d21c447846ca005448c49ca5c8af0e049bcd3c927'},{scope:'render-math-v8',artifacts:114,pairs:106,inventory:'079e36a7cdc0334d9f866d79ca1eb2f50690b901ef099d12395babc17ab0e4b7'}];
const pairRows=[],currentRows=[],summaries=[],acceptedIds=new Set();
for(const conf of configs){
 const root='decompiled/roundtrip-candidates/'+conf.scope+'/',doc='fabric-mod/docs/deobfuscation/roundtrip/'+conf.scope+'.md',inventoryBytes=fs.readFileSync(root+'inventory.json'),inventory=JSON.parse(inventoryBytes),rows=inventory.artifacts;
 assert(sha(inventoryBytes)===conf.inventory&&rows.length===conf.artifacts,'Inventory SHA/count');
 const map=new Map();
 for(const row of rows){assert((row.path.startsWith(root)||row.path===doc)&&!/[\\:]/.test(row.path)&&!row.path.split('/').some(p=>!p||p==='.'||p==='..')&&validSha(row.sha256)&&!map.has(row.path),'Artifact scope/shape');map.set(row.path,row);}
 assert(JSON.stringify([...walk(root).filter(p=>p!==root+'inventory.json'),doc].sort())===JSON.stringify([...map.keys()].sort()),'Complete durable membership');
 const protectedReceipt=json(root+'protected-hashes.json'),pairs=protectedReceipt.pairs||protectedReceipt.observations,after=protectedReceipt.afterOnlyEnvironment||protectedReceipt.afterOnlyObservations;
 assert(pairs.length===conf.pairs&&(protectedReceipt.allPairedUnchanged===true||protectedReceipt.allBeforeAfterPairsUnchanged===true),'Pair count/status');
 let unavailable=0,hashed=0;
 const safe=name=>{const relative=path.relative(process.cwd(),path.resolve(name)).replaceAll('\\','/'),match=/^decompiled\/roundtrip-candidates\/([^/]*-v8)\//.exec(relative);assert(!match||match[1]===conf.scope,'Attempted access to another eighth-cycle scope');};
 for(const row of pairs){safe(row.path);assert(validSha(row.beforeSha256)&&row.beforeSha256===row.afterSha256&&row.unchanged===true,'Genuine pair mismatch');if(row.resolvedPath)assert(path.resolve(row.path).toLowerCase()===path.resolve(row.resolvedPath).toLowerCase(),'Resolved alias');pairRows.push({path:row.path,beforeSha256:row.beforeSha256,afterSha256:row.afterSha256,unchanged:true});}
 for(const row of after){if(row.hashStatus==='UNAVAILABLE'){assert(conf.scope==='apollo-runtime-v8'&&row.sha256===null,'Unsupported unavailable observation');unavailable++;continue;}safe(row.path);assert(validSha(row.sha256),'After-only hash');currentRows.push({path:row.path,sha256:row.sha256});hashed++;}
 assert(after.length===(conf.scope==='apollo-runtime-v8'?4:13)&&unavailable===(conf.scope==='apollo-runtime-v8'?1:0),'After-only classification');
 const ignore=cp.spawnSync('git',['--no-pager','check-ignore','--no-index','--stdin'],{input:rows.map(r=>r.path).join('\n')+'\n',encoding:'utf8'});
 assert(!ignore.error&&ignore.status===1&&!(ignore.stdout||'').trim(),'Durable artifact is ignored');
 summaries.push({scope:conf.scope,artifact_rows:rows.length,pair_observations:pairs.length,after_only_current_pins:hashed,unavailable_after_only_not_opened:unavailable,durable_paths_unignored:true});
}
const runtime='decompiled/roundtrip-candidates/apollo-runtime-v8/',runtimeAccepted=json(runtime+'accepted-entries.json'),unit=json(runtime+'evidence/source-unit-closure-and-stages.json');
assert(runtimeAccepted.newOrdinary===0&&runtimeAccepted.newAdapted===1&&runtimeAccepted.entries.length===1&&unit.completeCompilerScopeSucceeded===true&&unit.completeAdaptedStrictScopeSucceeded===true&&unit.sourceSha256===unit.compilerInputSha256,'Runtime acceptance/closure');
for(const row of runtimeAccepted.entries){
 assert(!baseline.has(row.entry)&&!acceptedIds.has(row.entry)&&row.pipeline==='adapted'&&row.sourceUnitComplete===true,'Runtime novel identity');acceptedIds.add(row.entry);
 assert(sha(fs.readFileSync(row.source))===row.sourceSha256&&row.sourceCompilerInputBridge.compilerInputSha256===row.sourceSha256,'Runtime source bridge');
 const raw=zip(row.rawArchive.path),final=zip(row.finalArchive.path);assert(raw.size===1&&final.size===1&&raw.get(row.entry)?.sha256===row.rawCompilerClassSha256&&final.get(row.entry)?.sha256===row.candidateSha256,'Runtime class archive endpoint');
 assert(row.rawCompilerClassSha256!==row.candidateSha256&&row.strictResult.status==='MATCH'&&row.strictResult.differences.length===0,'Runtime transformed MATCH');
 for(const stage of unit.stages.filter(s=>s.strictReport)){const binding=stage.strictReport,packed=fs.readFileSync(binding.path),expanded=zlib.gunzipSync(packed,{maxOutputLength:16*1024*1024});assert(sha(packed)===binding.sha256&&sha(expanded)===binding.expandedSha256&&expanded.length===binding.expandedBytes,'Full compressed report correspondence');const report=JSON.parse(expanded);assert(report.selected===1&&report.results.length===1&&report.results[0].entry===row.entry&&report.results[0].original_sha256===row.originalClassSha256,'Runtime full report identity');assert(report.results[0].recompiled_sha256===(stage.strictExit===0?row.candidateSha256:row.rawCompilerClassSha256)&&report.results[0].status===(stage.strictExit===0?'MATCH':'MISMATCH'),'Runtime raw/final report endpoint');}
}
const math='decompiled/roundtrip-candidates/render-math-v8/',mathAccepted=json(math+'evidence/accepted-entries.json');
assert(mathAccepted.ordinary===3&&mathAccepted.adapted===0&&mathAccepted.entries.length===3,'Math acceptance counts');
let mathEmissions=0;
for(const h of ['h1','h2','h3']){
 const inventory=json(math+'evidence/'+h+'-emitted-inventory.json'),archive=zip(math+'evidence/'+h+'-raw-classes.zip'),report=json(math+'evidence/'+h+'-strict.json');
 assert(archive.size===inventory.length&&report.results.length===inventory.length,'Math complete failed/successful scope');
 for(const row of inventory){const result=report.results.find(r=>r.entry===row.entry);assert(archive.get(row.entry)?.sha256===row.sha256&&result?.recompiled_sha256===row.sha256,'Math emission/report archive SHA');}
 assert(report.results.filter(r=>r.status==='MATCH').length===(h==='h1'?1:h==='h2'?0:3),'Retained math outcome');mathEmissions+=inventory.length;
}
for(const row of mathAccepted.entries){assert(!baseline.has(row.entry)&&!acceptedIds.has(row.entry)&&row.pipeline==='ordinary'&&row.completeClosure===true&&row.compilerExit===0&&row.strictExit===0&&row.rawJavacSha256===row.finalStrictInputSha256,'Novel ordinary math closure');acceptedIds.add(row.entry);assert(sha(fs.readFileSync(row.source.path))===row.source.sha256&&row.source.sha256===row.compilerInput.sha256&&zip(row.candidateArchive).get(row.entry)?.sha256===row.finalStrictInputSha256,'Math source/compiler/final archive binding');}
assert(mathEmissions===8&&acceptedIds.size===4,'Distinct count/emissions');
const pairFile=temp+'runtime-math-v8-main-pair-projection.json',afterFile=temp+'runtime-math-v8-main-after-only-projection.json';
write(pairFile,{schema:'eighth-cycle-runtime-math-genuine-pair-projection-v1',pairs:pairRows,original_timing_retained_in_native_receipts:true});write(afterFile,{schema:'eighth-cycle-runtime-math-after-only-projection-v1',current_only:currentRows,unavailable_alias_not_opened:1});
const review={schema:'eighth-cycle-runtime-math-main-review-v1',status:'SOURCE_ARCHIVE_REPORT_BINDINGS_REVIEWED',summaries,new_ordinary:3,new_adapted:1,complete_units:4,raw_math_emission_observations:8,runtime_raw_and_adapted_archive_members:2,archive_containers_independently_checked:archiveCache.size,baseline_overlap:0,current_hash_suites:'Required separately after this metadata and archive check',compiler_oracle_transformations_replayed:false,pair_projection:pairFile,current_only_projection:afterFile};
write(temp+'runtime-math-v8-main-review.json',review);console.log(JSON.stringify(review));
