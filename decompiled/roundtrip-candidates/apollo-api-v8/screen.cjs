'use strict';
// Offline metadata audit only. Imports pure parsers; never invokes a compiler,
// oracle, transformation, JVM, or target loader.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const {zipRead, zipWrite, classInfo} = require('../apollo-contracts-v6/proof.cjs');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const hash = p => sha(fs.readFileSync(p));
const rel = p => path.relative(ROOT, p).replaceAll('\\', '/');
const json = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const walk = p => fs.existsSync(p) ? fs.readdirSync(p, {withFileTypes: true}).flatMap(e => e.isDirectory() ? walk(path.join(p,e.name)) : [path.join(p,e.name)]) : [];
const write = (name, object) => fs.writeFileSync(path.join(OWN, 'evidence', name), JSON.stringify(object,null,2) + '\n');
const evidenceFile = path.join(OWN, 'evidence/screening.json');
if (fs.existsSync(evidenceFile)) throw Error('Completed screen exists; do not replay');
const startedAtUtc = new Date().toISOString();
const helperBefore = {path:rel(__filename),sha256:hash(__filename),observedAtUtc:new Date().toISOString(),role:'before substantive helper work, after Node loaded this script'};
const pins = new Map();
for (const name of ['initial-input-pins.json','supplemental-before-pins.json']) {
  for (const row of json(path.join(OWN,'evidence',name)).rows) {
    const key = path.resolve(row.resolvedPath).toLowerCase();
    if (pins.has(key) && pins.get(key).sha256 !== row.sha256) throw Error('Conflicting pin alias');
    pins.set(key, row);
  }
}
const consumed = new Map();
function checked(p) {
  p = path.resolve(p);
  const before = pins.get(p.toLowerCase());
  if (!before) throw Error('No before pin: ' + p);
  const current = hash(p);
  if (current !== before.sha256) throw Error('Before pin drift: ' + p);
  consumed.set(p.toLowerCase(), {path:rel(p),sha256:current,beforeObservedAtUtc:before.observedAtUtc,role:before.role});
  return p;
}
checked(path.join(ROOT,'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs'));
const original = checked(path.join(ROOT,'lunar-original.jar'));
if (hash(original) !== '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') throw Error('Original SHA');
const jar = zipRead(original);
const entries = [...jar.keys()];
const idxPath = checked(path.join(ROOT,'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'));
const index = json(idxPath);
if (index.classes.length !== 449 || index.summary.cumulative_ordinary !== 251 || index.summary.cumulative_adapted !== 198 || index.summary.cumulative_coordinator_ordinary !== 196 || index.summary.cumulative_manual_ordinary !== 55) throw Error('Frozen baseline differs');
const baseline = new Map(index.classes.map(c => [c.entry,c]));
if (baseline.size !== 449) throw Error('Duplicate baseline identity');
const historicalEntries = entries.filter(n => /^com\/lunarclient\/apollo\/mods\/impl\/.*\.class$/.test(n)).sort();
if (historicalEntries.length !== 92) throw Error('Historical92 differs');
const historical = new Set(historicalEntries);
const scopes = ['apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-api-v5','apollo-api-frame-v5','apollo-contracts-v6','apollo-api-v7','apollo-options-v5'];
const prior = new Map();
for (const scope of scopes) {
  const base = path.join(ROOT,'decompiled/roundtrip-candidates',scope,'sources');
  for (const p of walk(base).filter(p => p.endsWith('.java'))) {
    const source = path.relative(base,p).replaceAll('\\','/');
    checked(p);
    if (!prior.has(source)) prior.set(source,[]);
    prior.get(source).push({scope,path:rel(p),sha256:hash(p)});
  }
}
const priorV7Path = checked(path.join(ROOT,'decompiled/roundtrip-candidates/apollo-api-v7/evidence/source-dispositions.json'));
const priorV7 = new Map(json(priorV7Path).map(s=>[s.source,s]));
const rawRoot = path.join(ROOT,'decompiled/render-complete/raw');
const allowedSource = s => /^com\/lunarclient\/apollo\/(api|async|client|command|module|player|recipients|roundtrip|stats|world)\//.test(s) || /^com\/lunarclient\/apollo\/[^/]+\.java$/.test(s);
const excludedArea = s => /\/(v1|options|option|common|util|internal|relocate|mods)\//.test(s);
const runtime = s => /Impl\.java$/.test(s) || /\/(ApolloHttpManager|ApolloRoundtripManager|ApolloPaginationManager|ApolloStatsManager|ApolloStatsThread|UncertainFuture)\.java$/.test(s);
const paths = walk(path.join(rawRoot,'com/lunarclient/apollo')).filter(p=>p.endsWith('.java')).filter(p=>{const s=path.relative(rawRoot,p).replaceAll('\\','/');return allowedSource(s)&&!excludedArea(s);}).sort();
const records = [];
const sourceSnapshots = new Map();
for (const p of paths) {
  checked(p);
  const source = path.relative(rawRoot,p).replaceAll('\\','/');
  const bytes = fs.readFileSync(p), text = bytes.toString('utf8');
  const owner = source.slice(0,-5);
  const classEntries = entries.filter(n=>n===owner+'.class'||n.startsWith(owner+'$')&&n.endsWith('.class')).sort();
  const classes = classEntries.map(entry=>({entry,...classInfo(jar.get(entry)),baseline:baseline.has(entry),baselinePipeline:baseline.get(entry)?.pipeline??null,historical:historical.has(entry)}));
  for (const c of classes) if (c.baseline && baseline.get(c.entry).original_class_sha256 !== c.sha256) throw Error('Frozen original SHA differs ' + c.entry);
  let disposition;
  if (!classes.length) disposition = 'NO_ORIGINAL_CLOSURE';
  else if (classes.every(c=>c.baseline)) disposition = 'FROZEN_BASELINE_EXCLUDED';
  else if (classes.some(c=>c.historical)) disposition = 'HISTORICAL92_EXCLUDED';
  else if (runtime(source)) disposition = 'NEIGHBOR_RUNTIME_EXCLUDED';
  else if (classes.some(c=>c.unsupported.length)) disposition = 'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY';
  else if (prior.has(source)) disposition = 'SAVED_FAILURE_NO_MATERIAL_NEW_HYPOTHESIS';
  else disposition = 'NOVEL_SUPPORTED_CLOSURE_REQUIRES_REVIEW';
  const old = priorV7.get(source);
  if (old) {
    if (old.rawSha256 !== sha(bytes)) throw Error('v7 raw source drift '+source);
    if (JSON.stringify(old.classes.map(c=>[c.entry,c.sha256]).sort()) !== JSON.stringify(classes.map(c=>[c.entry,c.sha256]).sort())) throw Error('v7 original closure differs '+source);
  }
  records.push({source,rawPath:rel(p),rawSha256:sha(bytes),sourceBytes:bytes.length,sourceDeclaration:(text.match(/\b(?:public\s+)?(?:abstract\s+|final\s+)?(?:class|interface|enum|@interface)\s+\w+/)||[])[0]??null,originalClosureCompleteByOwnerPrefix:true,classes,priorSources:prior.get(source)||[],savedV7Disposition:old?.finalDisposition??null,v7SourceAndClosureReadback:old?'IDENTICAL':'NOT_IN_V7_SCREEN',runtimeNeighbor:runtime(source),disposition,newCompilerAttempt:false,newStrictResult:false,newAccepted:false});
  sourceSnapshots.set(source,bytes);
}
const covered = new Set(records.flatMap(s=>s.classes.map(c=>c.entry)));
const noRawOwners = entries.filter(n=>n.startsWith('com/lunarclient/apollo/')&&n.endsWith('.class')&&!n.includes('$')).filter(n=>allowedSource(n.replace(/\.class$/,'.java'))&&!excludedArea(n)).filter(n=>!covered.has(n)).map(entry=>({entry,sha256:sha(jar.get(entry)),baseline:baseline.has(entry),disposition:baseline.has(entry)?'FROZEN_BASELINE_EXCLUDED':'NO_RAW_SOURCE_REQUIRES_REVIEW'}));
const counts={};
for(const s of records) counts[s.disposition]=(counts[s.disposition]||0)+1;
const archivesPath = path.join(OWN,'evidence/screened-sources.zip');
zipWrite(archivesPath,sourceSnapshots);
const back = zipRead(archivesPath);
if(back.size!==sourceSnapshots.size) throw Error('Source archive size');
for(const [name,bytes] of sourceSnapshots) if(!back.get(name)?.equals(bytes)) throw Error('Source archive bytes differ '+name);
const result={schema:'apollo-api-v8-current-byte-bounded-screen',startedAtUtc,finishedAtUtc:new Date().toISOString(),scope:'API contracts and module values/builders; excludes common/option/util/protobuf and runtime implementations before selection',frozenBaseline:{providedHead:'f6236bd3d781cfab851946397d3eccfc41320677',indexPath:rel(idxPath),indexSha256:hash(idxPath),ordinary:251,coordinatorOrdinary:196,manualOrdinary:55,adapted:198,union:449,gitInvocations:0},historicalEntries,counts,sources:records,noRawOwners,sourceArchive:{path:rel(archivesPath),sha256:hash(archivesPath),entries:back.size,checkedReadback:true},method:{parserPath:'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs',parserSha256:hash(path.join(ROOT,'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs')),parserOperations:['zipRead','classInfo','zipWrite sources only'],limitations:['Owner-prefix closure includes all original nested/anonymous/synthetic names; no source compiler closure has been measured.','Metadata screening is not a new strict result. Unsupported metadata does not prove it is the only obstacle.','Saved evidence is consumed without replay. No candidate code or frames copied or transformed.','No external ABI, JVM verification, behavior, native, network, scheduler or whole-project conclusion.']},helperBefore};
write('screening.json',result);
write('screen-consumed-inputs.json',{inputs:[...consumed.values()].sort((a,b)=>a.path.localeCompare(b.path)),helperBefore});
write('screen-command.json',{executable:process.execPath,argv:process.argv.slice(1),cwd:process.cwd(),nodeVersion:process.version,startUtc:startedAtUtc,endUtc:new Date().toISOString(),numericExit:0,targetCompiles:0,oracleInvocations:0,transformations:0});
console.log(JSON.stringify({counts,novel:records.filter(s=>s.disposition==='NOVEL_SUPPORTED_CLOSURE_REQUIRES_REVIEW').map(s=>s.source),savedFailures:records.filter(s=>s.disposition==='SAVED_FAILURE_NO_MATERIAL_NEW_HYPOTHESIS').map(s=>s.source),noRawOwners,sourceUnits:records.length,originalClasses:covered.size,archiveSha256:hash(archivesPath)},null,2));
