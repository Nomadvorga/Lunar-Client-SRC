/* New, owned source/proof freezer. Reads saved evidence; never invokes old code. */
'use strict';
const fs=require('fs'), path=require('path'), zlib=require('zlib'), crypto=require('crypto');
const f=require('./freeze.cjs');
const {ROOT,OWN,PREFIX,DOC,sha,now,writeJson,canonical,consume,storeObject}=f;
const INDEX='decompiled/roundtrip-candidates/cycle-index-v7/';
const OLD='decompiled/roundtrip-candidates/verified-source-bundle-v7/';
const HEAD='f6236bd3d781cfab851946397d3eccfc41320677';
const ORIG='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const ORACLE='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const out=(p,j)=>writeJson(path.join(OWN,p),j);
const ownRead=p=>JSON.parse(fs.readFileSync(path.join(OWN,p),'utf8'));
const textExtensions=new Set(['.java','.json','.jsonl','.md','.txt','.log','.args','.tsv','.csv','.py','.cjs','.mjs','.js','.ps1','.patch','.diff','.properties','.yaml','.yml','.toml','.xml','.stdout','.stderr','.code','.exit','.out','.err','.lst','.sha256','.cmd','.bat','.rsp','.sh','.map']);
const isText=p=>textExtensions.has(path.extname(p).toLowerCase()) || path.basename(p)==='README';
const isBinary=p=>['.class','.jar','.exe','.dll','.jmod','.bin','.pdb','.so','.dylib'].includes(path.extname(p).toLowerCase());
const fail=(c,m)=>{if(!c) throw Error(m);};

let crcTable;
function crc32(b) {
  if(!crcTable) crcTable=Array.from({length:256},(_,n)=>{for(let i=0;i<8;i++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
  let c=0xffffffff;for(const x of b)c=crcTable[(c^x)&255]^(c>>>8);return(c^0xffffffff)>>>0;
}
function zipTextMembers(data,label) {
  let end=-1;
  for(let i=data.length-22;i>=Math.max(0,data.length-65557);i--)if(data.readUInt32LE(i)===0x06054b50){end=i;break;}
  fail(end>=0,'Missing ZIP central directory: '+label);
  fail(data.readUInt16LE(end+4)===0 && data.readUInt16LE(end+6)===0,'Multidisk ZIP forbidden');
  const count=data.readUInt16LE(end+10), size=data.readUInt32LE(end+12), offset=data.readUInt32LE(end+16);
  fail(count!==65535 && size!==0xffffffff && offset!==0xffffffff,'ZIP64 requires separate implementation');
  fail(offset+size<=end,'ZIP central-directory bounds');
  let p=offset;const seen=new Set(), members=[], excluded=[];
  for(let i=0;i<count;i++) {
    fail(data.readUInt32LE(p)===0x02014b50,'ZIP central entry signature');
    const flags=data.readUInt16LE(p+8), method=data.readUInt16LE(p+10), crc=data.readUInt32LE(p+16), packed=data.readUInt32LE(p+20), expanded=data.readUInt32LE(p+24), n=data.readUInt16LE(p+28), extra=data.readUInt16LE(p+30), comment=data.readUInt16LE(p+32), start=data.readUInt32LE(p+42);
    const name=data.subarray(p+46,p+46+n).toString('utf8').replaceAll('\\','/');
    fail(!seen.has(name.toLowerCase()),'Duplicate/case-aliased ZIP member: '+label+'!'+name);seen.add(name.toLowerCase());
    fail(!name.startsWith('/') && !name.split('/').includes('..'),'ZIP member traversal');
    if(isText(name) && !name.startsWith('META-INF/versions/')) {
      fail(!(flags&1),'Encrypted text member');fail(data.readUInt32LE(start)===0x04034b50,'ZIP local signature');
      const begin=start+30+data.readUInt16LE(start+26)+data.readUInt16LE(start+28);
      fail(begin+packed<=offset,'ZIP member bounds');
      const raw=data.subarray(begin,begin+packed), body=method===0?raw:method===8?zlib.inflateRawSync(raw):null;
      fail(body && body.length===expanded && crc32(body)===crc,'ZIP text member integrity: '+name);
      members.push({name,body,packedBytes:packed,bytes:expanded,crc32:crc.toString(16).padStart(8,'0')});
    } else if(!name.endsWith('/')) excluded.push({member:name,bytes:expanded,role:isBinary(name)?'external-binary-member-not-copied':'unselected-nontext-member-not-copied'});
    p+=46+n+extra+comment;
  }
  fail(p===offset+size,'ZIP central-directory length');
  return {members,excluded,count};
}

function capture() {
  const aliases=[], external=[], archives=[], expected=new Map(), done=new Map();
  function add(file,hash,role,sourceManifest=null) {
    const p=canonical(file);
    const old=expected.get(p.key);
    fail(!old || !hash || !old.hash || old.hash===hash,'Conflicting file SHA aliases: '+file);
    if(!old) expected.set(p.key,{path:p.relative,hash,roles:[role],sourceManifest});
    else {if(hash&&!old.hash)old.hash=hash;if(!old.roles.includes(role))old.roles.push(role);}
  }
  function take(file,expectedSha,role) {
    const p=canonical(file), prior=done.get(p.key);
    if(prior){fail(!expectedSha || prior.sha256===expectedSha,'Expected SHA conflict: '+file);return prior;}
    const archive=path.extname(file).toLowerCase()==='.zip', binary=isBinary(file), preserved=!archive&&!binary;
    const bytes=consume(file,role,preserved), hash=sha(bytes);
    fail(!expectedSha || hash===expectedSha,'Immutable saved SHA mismatch: '+file);
    const row={path:p.relative,sha256:hash,bytes:bytes.length,role,preserved,recordedBeforeRead:true};done.set(p.key,row);
    if(preserved) {
      const record=f.lastCapture;
      aliases.push({...row,...record,phase:undefined,id:undefined});
    } else {
      external.push({...row,classification:'current-hash-only-external-binary-or-container',copied:false});
      if(archive) {
        if(/\/(controls?|fixtures?)\//i.test(p.relative)) {
          archives.push({path:p.relative,sha256:hash,bytes:bytes.length,classification:'historical-negative-control-fixture-container-not-replayed',preservedTextMembers:0,originalArchiveCopied:false,qualification:'Fixture outcome/log/source metadata is preserved separately. This container is external and is not enumerated as source or proof text.'});
          return row;
        }
        const contents=zipTextMembers(bytes,file), textRows=[];
        for(const m of contents.members) {
          const obj=storeObject(m.body,file+'!'+m.name,m.name.toLowerCase().endsWith('.java'));
          const r={path:p.relative,member:m.name,sha256:sha(m.body),bytes:m.body.length,role:'exact-saved-text-member',archiveSha256:hash,...obj};
          aliases.push(r);textRows.push(r);
        }
        archives.push({path:p.relative,sha256:hash,bytes:bytes.length,totalMembers:contents.count,preservedTextMembers:textRows.length,excludedMembers:contents.excluded,originalArchiveCopied:false});
      }
    }
    return row;
  }
  const authority=JSON.parse(consume(INDEX+'class-index.json','authoritative-final-seventh-selection'));
  const cumulative=JSON.parse(consume(INDEX+'cumulative-source-version-index.json','authoritative-final-seventh-source-versions'));
  const oldSelection=JSON.parse(consume(OLD+'selection.json','distinct-preceding-330-selection'));
  const sealed=JSON.parse(consume(INDEX+'sealed-scopes.json','seventh-cycle-saved-native-scope-list'));
  add('lunar-original.jar',ORIG,'main-original-external-binary');
  add('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',ORACLE,'strict-oracle-source-proof');
  add('fabric-mod/docs/deobfuscation/roundtrip/SEVENTH-CYCLE.md',null,'seventh-cycle-checkpoint');
  add('decompiled/roundtrip-candidates/cycle-v8-coordination/README.md',null,'assignment-instructions-read-before-capture-helper');
  const inventoryPaths=[INDEX+'inventory.json',...sealed.scopes.map(r=>r.inventory.path)];
  for(const inv of inventoryPaths) {
    const pin=sealed.scopes.find(r=>r.inventory.path===inv)?.inventory.sha256;
    const data=consume(inv,'saved-terminal-inventory'), j=JSON.parse(data);
    fail(!pin||sha(data)===pin,'Sealed inventory mismatch: '+inv);
    add(inv,sha(data),'saved-terminal-inventory');
    const rows=j.files||j.artifacts||j.records;
    fail(Array.isArray(rows),'Unrecognized native inventory structure: '+inv);
    for(const row of rows) add(row.path,row.sha256||row.sha256Hex,'sealed-scope-artifact',inv);
  }
  for(const r of [...expected.values()]) take(r.path,r.hash,r.roles.join(';'));
  // Preserve external saved-reference text not present as a byte object yet. The
  // native index already records the precise alternative representation rules.
  const references=JSON.parse(consume(INDEX+'native-reference-bindings.json','saved-native-reference-pins')).references;
  const byHash=new Map(aliases.map(r=>[r.sha256,r]));
  const savedAliases=[];
  for(const r of references) {
    if(r.resolution!=='CURRENT_EXACT_PIN' || !r.path || !r.current_sha256) continue;
    const file=r.path.replaceAll('\\','/');
    if(isText(file) || file.endsWith('.gz')) {
      if(byHash.has(r.current_sha256)) savedAliases.push({path:r.path,sha256:r.current_sha256,receipt:r.receipt,pointer:r.pointer,object:byHash.get(r.current_sha256).object,classification:'saved-reference-alias-by-exact-byte-hash-original-alias-not-necessarily-read-now'});
      else {
        // Some paths are absolute external environment paths. They are retained
        // as saved pins, never pulled into the source/proof payload.
        let cp;try{cp=canonical(r.path);}catch{continue;}
        if(fs.existsSync(cp.absolute)&&fs.statSync(cp.absolute).isFile()) {
          take(r.path,r.current_sha256,'native-reference-extra-text');
          byHash.set(r.current_sha256,aliases.at(-1));
        }
      }
    }
  }
  const allRows=f.oldRows();
  // Bring independently inspected evidence into the map, without inventing
  // current observations for aliases known only through an earlier receipt.
  const currentIds=new Set(aliases.filter(r=>!r.member).map(r=>r.path));
  for(const r of allRows.filter(r=>r.phase==='read-complete'&&r.object)) {
    if(!currentIds.has(r.path)) {
      const b=allRows.find(x=>x.id===r.id&&x.phase==='before');
      aliases.push({path:r.path,sha256:b.beforeSha256,bytes:b.bytes,role:r.role,...r,phase:undefined,id:undefined});currentIds.add(r.path);
    }
  }
  const sourceAliases=aliases.filter(r=>r.object?.endsWith('.java'));
  const sourceMap=new Map(sourceAliases.map(r=>[r.sha256,r]));
  const selectedUnits=cumulative.units.map(u=>{
    const source=sourceMap.get(u.source_sha256);fail(source,'Missing exact selected source byte version '+u.source_sha256);
    return {...u,source_payload:source.object,source_payload_bytes:source.bytes,freeze_provenance_partition:u.carried_final_sixth_baseline?'preceding-v7-bundle-330':'saved-seventh-cycle-addition'};
  });
  const oldSet=new Set(oldSelection.classes.map(r=>r.entry));
  const selectedClasses=authority.classes.map(c=>({...c,freeze_provenance_partition:oldSet.has(c.entry)?'preceding-v7-bundle-330':'saved-seventh-cycle-addition',new_class_measurement:false}));
  const sourceObjects=[...new Map(sourceAliases.map(r=>[r.sha256,{sha256:r.sha256,bytes:r.bytes,object:r.object}])).values()];
  const selectedHashes=new Set(selectedUnits.map(u=>u.source_sha256));
  out('selection.json',{schema:'verified-source-bundle-v8-saved-selection',authority:{path:INDEX+'class-index.json',sha256:sha(consume(INDEX+'class-index.json','selection-authority-check')),finalSeventhHead:HEAD},classes:selectedClasses,concurrentEighthCycleAdditionsIncluded:0,historical92HoldersIncluded:0,separateWebOSRIncluded:0,newMatchMeasurements:0});
  out('source-unit-closures.json',{schema:'verified-source-bundle-v8-exact-source-closures',summary:cumulative.summary,units:selectedUnits});
  out('source-payload-map.json',{schema:'verified-source-bundle-v8-source-byte-objects',objects:sourceObjects.map(r=>({...r,classification:selectedHashes.has(r.sha256)?'selected-compiler-source-version':'supplementary-failed-historical-raw-or-tool-source'})),selectedObjects:sourceObjects.filter(r=>selectedHashes.has(r.sha256)).length,selectedBytes:sourceObjects.filter(r=>selectedHashes.has(r.sha256)).reduce((n,r)=>n+r.bytes,0),totalObjects:sourceObjects.length,totalBytes:sourceObjects.reduce((n,r)=>n+r.bytes,0),qualification:'Source object presence never promotes a class or source closure. Readable/raw, selected source and namespace compiler-input representations remain separate native facts.'});
  out('evidence-map.json',{schema:'verified-source-bundle-v8-byte-exact-map',aliases,savedReferenceAliases:savedAliases,metadataCompression:'Deterministic lossless gzip; expanded and stored SHA-256 and full readback for every object. Existing gzip representations also retain their exact compressed input bytes.',originalBinaryArchivesRepacked:0});
  out('archive-text-members.json',{schema:'verified-source-bundle-v8-selected-text-extraction',archives,policy:'Only actual source/proof text members preserved. Original/generated classes, namespace views, dependency/JDK/tool binaries and their containers remain external; no nested binary archive is copied or repacked.'});
  out('external-binary-pins.json',{schema:'verified-source-bundle-v8-explicit-external-pins',currentHashOnlyInputs:external,savedNativeReferenceBindings:{path:INDEX+'native-reference-bindings.json',qualification:'All 41,462 observations, including external file SHA identities and symbolic/representation resolutions, are preserved byte-exactly through evidence-map.json; their historic current labels do not become new current-file attestations.'},savedPriorExternalInputs:{path:OLD+'external-inputs.json',qualification:'Complete preceding freeze external-file pins preserved, without inventing new current reads.'},portableBuildClaim:false,runtimeClosureClaim:false});
  out('provenance-partitions.json',{schema:'verified-source-bundle-v8-distinct-saved-partitions',precedingSourceFreeze:{identities:330,ordinary:204,coordinator:190,manual:14,adapted:126,selectedSourceVersions:265,complete:263,partial:2,chainDocument:OLD+'transformation-stage-bindings.json',links:215,nativeAuditedLinks:214,noops:104,explicitApolloModuleCarryWithoutNativeAudit:1},savedSeventhAdditions:{identities:119,ordinary:47,coordinator:6,manual:41,adapted:72,selectedSourceVersions:99,complete:98,partial:1,chainDocument:INDEX+'operation-class-bindings.json',links:289,nativeAuditedLinks:289,noops:130},classification:'Disjoint accepted identity sets. Stage-link counts concern distinct saved graphs and are not new transformations or a newly invented combined audit.'});
  console.log(JSON.stringify({phase:'capture',selectedClasses:selectedClasses.length,selectedSourceVersions:selectedUnits.length,sourceObjects:sourceObjects.length,aliases:aliases.length,externalInputs:external.length,archives:archives.length}));
}

function objectBytes(row) {
  const bytes=fs.readFileSync(path.resolve(ROOT,row.object));
  fail(sha(bytes)===(row.storedSha256||row.compressedSha256),'Stored object hash mismatch: '+row.object);
  const expanded=row.encoding==='gzip'||(!row.encoding&&row.object.includes('/metadata/'))?zlib.gunzipSync(bytes):bytes;
  fail(sha(expanded)===row.expandedSha256,'Expanded object hash mismatch: '+row.object);
  fail(expanded.length===row.expandedBytes,'Expanded object length mismatch');
  return expanded;
}
function readSaved(name,map) {
  let r=map.aliases.find(r=>r.path===name&&!r.member);
  if(!r) {
    const oldMapRow=map.aliases.find(r=>r.path===OLD+'payload-map.json'&&!r.member);
    if(oldMapRow) {
      const legacy=JSON.parse(objectBytes(oldMapRow));
      const alias=legacy.aliases.find(a=>a.path===name&&!a.member);
      if(alias)r=map.aliases.find(a=>a.path===OLD+alias.payload&&!a.member);
    }
  }
  fail(r,'Missing durable saved document '+name);
  const data=objectBytes(r);
  return JSON.parse(data.toString('utf8').replace(/^\uFEFF/,''));
}
function audit() {
  const map=ownRead('evidence-map.json'), selection=ownRead('selection.json'), closures=ownRead('source-unit-closures.json'), sourceMap=ownRead('source-payload-map.json');
  const authority=readSaved(INDEX+'class-index.json',map), old=readSaved(OLD+'selection.json',map);
  const stages=readSaved(INDEX+'operation-class-bindings.json',map);
  const nativeClosures=readSaved(INDEX+'cumulative-source-version-index.json',map);
  fail(selection.classes.length===449,'Selection identity count');
  fail(new Set(selection.classes.map(x=>x.entry)).size===449,'Duplicate class identity');
  fail(selection.classes.filter(x=>x.pipeline==='ordinary').length===251,'Ordinary total');
  fail(selection.classes.filter(x=>x.pipeline==='adapted').length===198,'Adapted total');
  fail(selection.classes.filter(x=>x.freeze_provenance_partition==='preceding-v7-bundle-330').length===330,'Old baseline partition');
  fail(selection.classes.filter(x=>x.freeze_provenance_partition==='saved-seventh-cycle-addition').length===119,'New saved partition');
  for(const [i,c] of selection.classes.entries()) { const {freeze_provenance_partition,...record}=c; fail(JSON.stringify(record)===JSON.stringify({...authority.classes[i],new_class_measurement:false}),'Authority class record mutation '+c.entry); }
  const byEntry=new Map(authority.classes.map(c=>[c.entry,c]));
  for(const c of old.classes)fail(JSON.stringify(c)===JSON.stringify(byEntry.get(c.entry)),'Preceding baseline class record drift '+c.entry);
  fail(closures.units.length===364 && closures.units.filter(u=>u.complete_source_proof).length===361,'Source completeness');
  fail(new Set(closures.units.map(u=>u.declared_owners.join('|'))).size===363,'Lexical owners');
  fail(closures.units.filter(u=>!u.complete_source_proof).length===3,'Partial version promotion');
  const selected=new Set(selection.classes.map(c=>c.entry)), covered=new Set();
  for(const [i,u]of closures.units.entries()) {
    const {source_payload,source_payload_bytes,freeze_provenance_partition,...record}=u;
    fail(JSON.stringify(record)===JSON.stringify(nativeClosures.units[i]),'Source native record drift');
    const data=fs.readFileSync(path.resolve(ROOT,source_payload));fail(sha(data)===u.source_sha256,'Selected source payload SHA');
    if(u.complete_source_proof&&!u.carried_final_sixth_baseline) fail(JSON.stringify([...u.selected_identities].sort())===JSON.stringify([...u.expected_original_owner_and_siblings].sort()),'Incomplete new closure promotion');
    for(const e of u.selected_identities){fail(selected.has(e),'Unselected closure identity');covered.add(e);}
  }
  fail(covered.size===449,'Source closure coverage');
  fail(sourceMap.selectedObjects===364,'Selected exact source byte-object count');
  fail(stages.class_links.length===289 && stages.class_links.filter(x=>x.byte_identical).length===130,'Native seventh stage graph count');
  fail(stages.class_links.every(x=>x.native_audit_references.length>0),'Invented seventh native audit');
  const unique=new Map();
  for(const r of map.aliases) {
    if(r.object&&!unique.has(r.object)) unique.set(r.object,r);
    if(r.decoded&&!unique.has(r.decoded.object))unique.set(r.decoded.object,r.decoded);
  }
  let expandedBytes=0,storedBytes=0;
  for(const r of unique.values()){const data=objectBytes(r);expandedBytes+=data.length;storedBytes+=fs.statSync(path.resolve(ROOT,r.object)).size;}
  const large=map.aliases.find(r=>r.path===INDEX+'class-byte-observations.json');
  fail(large&&large.expandedBytes===98262073,'Full 93.71-MiB class observations missing');
  const reports=readSaved(INDEX+'strict-report-bindings.json',map);
  const strictChecks=[];
  for(const r of reports.reports) {
    const alias=map.aliases.find(a=>a.path===r.location.path&&(!r.location.member||a.member===r.location.member));
    fail(alias,'Missing complete saved strict report '+JSON.stringify(r.location));
    let data=objectBytes(alias);if(r.gzip)data=zlib.gunzipSync(data);
    fail(sha(data)===r.full_source_sha256,'Complete strict report hash drift');
    const j=JSON.parse(data.toString('utf8').replace(/^\uFEFF/,''));
    fail(require('util').isDeepStrictEqual(j.results,r.results),'Selected strict results differ from complete report');
    strictChecks.push({location:r.location,completeExpandedSha256:sha(data),selectedRows:j.results.length,failedRows:j.results.filter(x=>x.status!=='MATCH').length,errors:j.errors||[],limits:j.limits||[],exactSelectedRowsPreserved:true});
  }
  out('audit-result.json',{schema:'verified-source-bundle-v8-independent-metadata-audit',status:'PASS',checkedUtc:now(),classes:449,ordinary:251,adapted:198,sourceVersions:364,lexicalOwners:363,completeVersions:361,individualOnlyVersions:3,precedingBaselineExactRecords:330,sixthCycleDifferingSourceSchemaRecords:selection.classes.filter(c=>c.cycle==='sixth-cycle-saved').length,objectsChecked:unique.size,expandedObjectBytes:expandedBytes,storedObjectBytes:storedBytes,largeObservationObject:large,completeSeventhStrictRepresentations:strictChecks.length,completeSeventhStrictChecks:strictChecks,newMatchMeasurements:0,oldCodeExecuted:false});
  console.log(JSON.stringify({phase:'audit',status:'PASS',objects:unique.size,sourceObjects:sourceMap.totalObjects,strictRepresentations:strictChecks.length,largeMetadataBytes:large.expandedBytes}));
}

function main() {
  const action=process.argv[2], started=now(), id=crypto.randomUUID();
  const log=path.join(OWN,'evidence/new-helper-invocations.jsonl');
  fs.mkdirSync(path.dirname(log),{recursive:true});
  fs.appendFileSync(log,JSON.stringify({id,phase:'start',action,argv:[process.execPath,...process.execArgv,...process.argv.slice(1)],startedUtc:started,oldWorkflow:false})+'\n');
  try {
    if(action==='capture')capture();else if(action==='audit')audit();else if(action==='controls')console.log(JSON.stringify(require('./metadata-controls.cjs').run()));else if(action==='enrich')console.log(JSON.stringify(require('./enrich.cjs').run()));else throw Error('Unknown new helper action: '+action);
    fs.appendFileSync(log,JSON.stringify({id,phase:'finish',action,endedUtc:now(),exitCode:0})+'\n');
  } catch(e) {
    fs.appendFileSync(log,JSON.stringify({id,phase:'finish',action,endedUtc:now(),exitCode:1,error:e.stack})+'\n');
    console.error(e.stack);process.exitCode=1;
  }
}
module.exports={capture,audit,zipTextMembers,objectBytes,readSaved,isText,isBinary,INDEX,OLD,HEAD,ORIG,ORACLE};
if(require.main===module)main();
