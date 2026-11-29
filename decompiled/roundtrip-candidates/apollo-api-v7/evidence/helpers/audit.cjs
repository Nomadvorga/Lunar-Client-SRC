'use strict';
// Offline read-only metadata screening. Never defines or executes client classes.
const fs=require('fs'),path=require('path'),crypto=require('crypto'),cp=require('child_process');
const ROOT=path.resolve(__dirname,'../../..'),OWN=__dirname;
const rel=p=>path.relative(ROOT,p).replaceAll('\\','/');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const hash=p=>sha(fs.readFileSync(p));
const walk=p=>fs.existsSync(p)?fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.join(p,e.name)]):[];
const write=(p,v)=>{fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof v==='string'||Buffer.isBuffer(v)?v:JSON.stringify(v,null,2)+'\n');};
const json=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const resolve=p=>path.isAbsolute(p)?p:path.join(ROOT,p);
const scopes=['apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-api-v5','apollo-api-frame-v5','apollo-contracts-v6'];
const docs=scopes.map(s=>'fabric-mod/docs/deobfuscation/roundtrip/'+s+'.md');
const rawRoot=path.join(ROOT,'decompiled/render-complete/raw');
const inArea=s=>/^com\/lunarclient\/apollo\/(api|command|player|world|module|roundtrip)\//.test(s)&&!s.match(/\/(v1|options|option|common|util|internal|relocate|mods)\//);
function pin(files,note){return {capturedAt:new Date().toISOString(),note,inputs:[...new Set(files.map(resolve))].sort().map(p=>({path:rel(p).startsWith('../')?p.replaceAll('\\','/'):rel(p),sha256:hash(p),bytes:fs.statSync(p).size}))};}
function prepare(){
 if(fs.existsSync(path.join(OWN,'protected-before.json')))throw Error('Preparation exists; do not replay.');
 const files=['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','decompiled/roundtrip-candidates/cycle-v7-coordination/README.md','decompiled/roundtrip-candidates/cycle-index-v6/class-index.json','fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md',...docs];
 for(const s of scopes)files.push(...walk(path.join(ROOT,'decompiled/roundtrip-candidates',s)));
 files.push(...walk(path.join(rawRoot,'com/lunarclient/apollo')).filter(p=>p.endsWith('.java')&&inArea(rel(p).replace('decompiled/render-complete/raw/',''))));
 files.push(process.execPath);
 const before=pin(files,'Before original-class metadata screening and all candidate decisions. Coordination, baseline preview, earlier dispositions/docs and helper source were read before this snapshot without mutation. No compiler or oracle is authorized by this script.');
 write(path.join(OWN,'protected-before.json'),before);
 // These old pure parsing functions have no I/O at import time and are consumed read-only.
 const h=require('../apollo-contracts-v6/proof.cjs');
 const archive=h.zipRead(path.join(ROOT,'lunar-original.jar'));
 if(hash(path.join(ROOT,'lunar-original.jar'))!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw Error('Original hash drift');
 const index=json(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'));
 if(index.summary.ordinary!==204||index.summary.adapted!==126||index.classes.length!==330)throw Error('Baseline differs');
 const baseline=new Set(index.classes.map(c=>c.entry));
 const historical=[...archive.keys()].filter(n=>/^com\/lunarclient\/apollo\/mods\/impl\/.*\.class$/.test(n));
 if(historical.length!==92)throw Error('Historical holder count differs');
 const prior=new Map();
 for(const scope of scopes){const base=path.join(ROOT,'decompiled/roundtrip-candidates',scope,'sources');for(const f of walk(base).filter(f=>f.endsWith('.java'))){const s=path.relative(base,f).replaceAll('\\','/');if(!prior.has(s))prior.set(s,[]);prior.get(s).push({scope,path:rel(f),sha256:hash(f)});}}
 const sourceRecords=[];
 for(const f of walk(path.join(rawRoot,'com/lunarclient/apollo')).filter(f=>f.endsWith('.java'))){
  const source=path.relative(rawRoot,f).replaceAll('\\','/');if(!inArea(source))continue;
  const stem=source.slice(0,-5),entries=[...archive.keys()].filter(n=>n===stem+'.class'||n.startsWith(stem+'$')&&n.endsWith('.class')).sort();
  const classes=entries.map(entry=>({entry,...h.classInfo(archive.get(entry)),baseline:baseline.has(entry),historical:historical.includes(entry)}));
  const implementation=/Impl\.java$/.test(source)||source.endsWith('/ApolloHttpManager.java')||source.endsWith('/ApolloRoundtripManager.java');
  const nonContract=!/(Module|Manager|Player|World|Command|Request|Response|Type|Definition|Result|ApiServiceType|ApolloModule)\.java$/.test(source)&&!source.includes('/api/')&&!source.includes('/roundtrip/');
  let disposition=classes.every(c=>c.baseline)?'FROZEN_BASELINE_EXCLUDED':implementation?'NEIGHBOR_IMPLEMENTATION_RUNTIME_EXCLUDED':nonContract?'NEIGHBOR_COMMON_VALUES_EXCLUDED':classes.some(c=>c.unsupported.length)?'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY':prior.has(source)?'PRIOR_ATTEMPT_REQUIRES_MATERIAL_NEW_HYPOTHESIS':'NEW_SUPPORTED_CANDIDATE';
  if(!classes.length)disposition='NO_ORIGINAL_CLOSURE';
  sourceRecords.push({source,rawPath:rel(f),rawSha256:hash(f),priorSources:prior.get(source)||[],implementation,nonContract,disposition,classes});
 }
 const originalOnlyOwners=[...archive.keys()].filter(n=>inArea(n)&&n.endsWith('.class')&&!n.includes('$')).map(entry=>({entry,rawSource:fs.existsSync(path.join(rawRoot,entry.replace(/\.class$/,'.java'))),baseline:baseline.has(entry)})).filter(x=>!x.rawSource&&!x.baseline);
 const counts={};for(const s of sourceRecords)counts[s.disposition]=(counts[s.disposition]||0)+1;
 write(path.join(OWN,'evidence/screening.json'),{schema:'apollo-api-v7-current-byte-screening',capturedAt:new Date().toISOString(),method:'Read original archive bytes and parse complete class attributes recursively; no target definition, compiler, oracle or transformation. Existing proof.cjs zipRead/classInfo are pure read-only utilities, not a replay of its trials.',parserPath:'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs',parserSha256:hash(path.join(ROOT,'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs')),baseline:{ordinary:204,adapted:126,total:330},historicalEntries:historical,counts,sourceRecords,originalOnlyOwners});
 write(path.join(OWN,'evidence/preparation-command.json'),{executable:process.execPath,args:process.argv.slice(1),cwd:process.cwd(),nodeVersion:process.version,exit:0,completedAt:new Date().toISOString(),targetCompilerInvocations:0,strictInvocations:0,transformations:0});
 console.log(JSON.stringify({counts,needsDecision:sourceRecords.filter(s=>s.disposition==='NEW_SUPPORTED_CANDIDATE'||s.disposition==='PRIOR_ATTEMPT_REQUIRES_MATERIAL_NEW_HYPOTHESIS').map(s=>({source:s.source,originals:s.classes.map(c=>c.entry),prior:s.priorSources.map(p=>p.scope)})),originalOnlyOwners},null,2));
}
if(require.main===module){if(process.argv[2]==='prepare')prepare();else throw Error('Expected prepare');}
module.exports={fs,path,ROOT,OWN,rel,sha,hash,walk,write,json,resolve,pin};
