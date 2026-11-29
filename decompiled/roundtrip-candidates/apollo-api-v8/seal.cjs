'use strict';
// Terminal evidence-only operation. After inventory.json is written, this helper
// performs reads only. No compiler, JVM, transformation or target is invoked.
const fs = require('fs'), path = require('path'), crypto = require('crypto');
const {zipRead} = require('../apollo-contracts-v6/proof.cjs');
const ROOT = path.resolve(__dirname,'../../..'), OWN = __dirname;
const EVIDENCE = path.join(OWN,'evidence');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const hash = p => sha(fs.readFileSync(p));
const rel = p => path.relative(ROOT,p).replaceAll('\\','/');
const read = p => JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const walk = p => fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.join(p,e.name)]);
const write = (p,obj) => fs.writeFileSync(p,JSON.stringify(obj,null,2)+'\n');
const inventoryPath = path.join(OWN,'inventory.json');
if(fs.existsSync(inventoryPath)) throw Error('Sealed scope exists; no writes permitted');
const startedAtUtc = new Date().toISOString();
const shellPinPath = path.join(EVIDENCE,'terminal-helper-before.json');
const shellPin = read(shellPinPath);
if(shellPin.sha256!==hash(__filename)) throw Error('Terminal helper prospective pin differs');
const summary = read(path.join(EVIDENCE,'bounded-audit-report.json'));
const accepted = read(path.join(OWN,'accepted-entries.json'));
if(summary.newDistinctClasses!==0||summary.newCompleteSourceUnits!==0||accepted.ordinary.length||accepted.adapted.length) throw Error('Unexpected new acceptance');
const screen = read(path.join(EVIDENCE,'screening.json'));
const decisions = read(path.join(EVIDENCE,'source-dispositions.json'));
if(screen.sources.length!==146||decisions.length!==146) throw Error('Source coverage differs');
const zipPath = path.join(OWN,'evidence/screened-sources.zip');
if(hash(zipPath)!==summary.sourceArchive.sha256) throw Error('Archive SHA differs');
const snapshots = zipRead(zipPath);
if(snapshots.size!==146) throw Error('Archive entry count differs');
for(const source of screen.sources) {
  if(sha(snapshots.get(source.source))!==source.rawSha256) throw Error('Snapshot SHA differs');
  const decision=decisions.find(d=>d.source===source.source);
  if(!decision||decision.rawSha256!==source.rawSha256||decision.compilerInputs.length||decision.compilerEmissions.length||decision.nativeStageOutputs.length||decision.strictResults.length||decision.acceptedEntries.length) throw Error('Source closure qualification differs');
}
const observations=[...read(path.join(EVIDENCE,'initial-input-pins.json')).rows,...read(path.join(EVIDENCE,'supplemental-before-pins.json')).rows,read(path.join(EVIDENCE,'coordination-before.json'))];
const aliases=new Map();
for(const row of observations) {
  const key=path.resolve(row.resolvedPath).toLowerCase();
  if(aliases.has(key)) {
    if(aliases.get(key).sha256!==row.sha256) throw Error('Conflicting SHA alias '+row.path);
    aliases.get(key).observedAliases.push({path:row.path,resolvedPath:row.resolvedPath,sha256:row.sha256,observedAtUtc:row.observedAtUtc});
  } else aliases.set(key,{...row,observedAliases:[{path:row.path,resolvedPath:row.resolvedPath,sha256:row.sha256,observedAtUtc:row.observedAtUtc}]});
}
const consumedRows=read(path.join(EVIDENCE,'screen-consumed-inputs.json')).inputs;
const consumed=new Set(consumedRows.map(r=>path.resolve(ROOT,r.path).toLowerCase()));
const manualReads=[
  'decompiled/roundtrip-candidates/cycle-v8-coordination/README.md',
  'decompiled/roundtrip-candidates/cycle-v8-coordination/launch-receipt.json',
  'decompiled/roundtrip-candidates/apollo-api-v7/audit.cjs',
  'decompiled/roundtrip-candidates/apollo-contracts-v6/proof.cjs',
  ...['apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-api-v5','apollo-api-frame-v5','apollo-contracts-v6','apollo-api-v7'].map(s=>'fabric-mod/docs/deobfuscation/roundtrip/'+s+'.md'),
];
for(const name of manualReads) consumed.add(path.resolve(ROOT,name).toLowerCase());
const excluded=[],pairs=[];
for(const [key,row] of [...aliases].sort((a,b)=>a[0].localeCompare(b[0]))) {
  const active=/^decompiled\/roundtrip-candidates\/apollo-(common|runtime)-v8\//.test(row.path);
  if(active) {
    if(consumed.has(key)) throw Error('Active neighbor in consumed inputs');
    excluded.push({path:row.path,resolvedPath:row.resolvedPath,initialSha256:row.sha256,initialObservedAtUtc:row.observedAtUtc,afterSha256:null,classification:'out-of-scope initial hash-only observation; not a protected/consumed input',afterObserved:false,reason:'Initial wildcard mistake retained; do not reopen an active workstream for after-hashing.'});
    continue;
  }
  const afterSha256=hash(row.resolvedPath);
  if(afterSha256!==row.sha256) throw Error('Protected drift '+row.path);
  const late=row.path==='decompiled/roundtrip-candidates/cycle-v8-coordination/README.md';
  pairs.push({path:row.path,resolvedPath:row.resolvedPath,beforeSha256:row.sha256,beforeObservedAtUtc:row.observedAtUtc,afterSha256,afterObservedAtUtc:new Date().toISOString(),unchanged:true,consumed:consumed.has(key),timingClass:late?'LATE_FIRST_READ_ALREADY_OCCURRED':'GENUINE_BEFORE_SUBSTANTIVE_CONSUMPTION_OR_UNUSED_SUPERSET',role:row.role,observedAliases:row.observedAliases});
}
if(excluded.length!==3) throw Error('Out-of-scope row count differs');
for(const key of consumed) if(!aliases.has(key)) throw Error('Consumed input has no pin '+key);
const helperCurrent=walk(OWN).filter(p=>/\.(cjs|ps1|py)$/.test(p)).filter(p=>p!==__filename).map(p=>({path:rel(p),resolvedPath:p,sha256:hash(p),observedAtUtc:new Date().toISOString(),classification:p.endsWith('pin_inputs.py')?'UNEXECUTED_HELPER_CURRENT_ONLY':'HELPER_SOURCE_CURRENT_ONLY_NO_PRELOAD_GUARANTEE',note:'The terminal artifact inventory binds these exact helper bytes. No retrospective before-execution claim.'}));
const protectedReport={schema:'apollo-api-v8-protected-inputs',startedAtUtc,finishedAtUtc:new Date().toISOString(),pathIdentity:'Unique case-insensitive resolved Windows paths; repository paths use forward slashes. Alias hash conflicts fail closed.',inputObservationCount:observations.length,uniqueObservedPaths:aliases.size,protectedPairs:pairs.length,prospectivePairCount:pairs.filter(r=>r.timingClass!=='LATE_FIRST_READ_ALREADY_OCCURRED').length,lateFirstReadPairCount:pairs.filter(r=>r.timingClass==='LATE_FIRST_READ_ALREADY_OCCURRED').length,consumedInputs:pairs.filter(r=>r.consumed).length,allProtectedPairsUnchanged:true,pairs,excludedOutOfScopeInitialObservations:excluded,currentOnlyObservations:helperCurrent,terminalHelperProspectivePair:{path:rel(__filename),beforeSha256:shellPin.sha256,beforeObservedAtUtc:shellPin.observedAtUtc,afterSha256:hash(__filename),afterObservedAtUtc:new Date().toISOString(),unchanged:true,role:'External PowerShell pin immediately before the terminal Node invocation.'},qualifications:['The coordination README was first read before hashing, as explicitly required.','Initial candidate-input-superset labels on three accidentally hashed active files are corrected, preserved and excluded; these paths were not reopened.','A before/current pair for an unused protected superset file does not imply that it was consumed.','No before-hash is reconstructed for historical target compilation. No target compilation occurred here.']};
write(path.join(OWN,'protected-hashes.json'),protectedReport);
const commands=[
  {order:1,command:'python decompiled/roundtrip-candidates/apollo-api-v8/pin_inputs.py',numericExit:1,kind:'failed setup interpreter alias; Python code never started',output:'evidence/setup-python-path-failure.txt'},
  {order:2,command:"Get-Command py,python,python3,javac,java -ErrorAction SilentlyContinue | Select-Object Name,Source; Get-ChildItem 'C:\\Program Files\\Java','C:\\Program Files\\Eclipse Adoptium','C:\\Users\\PC\\AppData\\Local\\Programs\\Python' -ErrorAction SilentlyContinue | Select-Object FullName",numericExit:1,kind:'environment discovery; missing optional paths',outputQualification:'Raw PowerShell formatting remains in the external tool transcript; normalized discovered fields and suppressed-error qualification are recorded below. No compiler/JVM invoked.'},
  {order:3,command:"Get-ChildItem 'C:\\Program Files\\Eclipse Adoptium' -Directory | ForEach-Object FullName; Get-ChildItem 'C:\\Users\\PC\\AppData\\Local\\Programs\\Python' -Directory -ErrorAction SilentlyContinue | ForEach-Object FullName; Get-ChildItem 'D:\\' -Directory -ErrorAction SilentlyContinue | ForEach-Object FullName; where.exe py",numericExit:0,kind:'read-only environment/path discovery'},
  {order:4,command:'& ./decompiled/roundtrip-candidates/apollo-api-v8/pin-inputs.ps1',numericExit:0,kind:'initial hash capture',receipt:'evidence/initial-input-pins.json'},
  {order:5,command:"Get-Command node -ErrorAction Stop | Select-Object -ExpandProperty Source; Get-ChildItem 'decompiled/render-complete/raw/com/lunarclient/apollo' -Directory | Select-Object -ExpandProperty Name; Get-ChildItem 'decompiled/roundtrip-candidates/events/dependencies' -File | Select-Object -ExpandProperty Name",numericExit:0,kind:'read-only path/dependency-name discovery'},
  {order:6,command:'& ./decompiled/roundtrip-candidates/apollo-api-v8/supplement-pins.ps1',numericExit:0,kind:'before-source/JDK/Node/dependency hash capture',receipt:'evidence/supplemental-before-pins.json'},
  {order:7,command:'node ./decompiled/roundtrip-candidates/apollo-api-v8/screen.cjs',numericExit:0,kind:'offline metadata/source archive inspection',stdout:'evidence/screen.stdout.log',stderr:'evidence/screen.stderr.log',receipt:'evidence/screen-command.json',redirections:'PowerShell redirected stdout/stderr to these exact owned log paths; then printed both logs and returned the captured LASTEXITCODE.'},
  {order:8,command:'PowerShell Get-FileHash of cycle-v8-coordination/launch-receipt.json and JSON output to evidence/coordination-before.json, before first content read',numericExit:0,kind:'coordination before-observation',receipt:'evidence/coordination-before.json'},
  {order:9,command:'node -e (ad hoc read-only projection of screening.json and initial-input-pins.json)',numericExit:0,kind:'read-only owned evidence review',expandedArgvArtifact:'evidence/inspection-node-argv.json',outputQualification:'Full source/unsupported projection is preserved in screening.json; raw console rendering remains in the external tool transcript. Three active hash observations discovered here are separately retained without reopening their paths.'},
  {order:10,command:'node ./decompiled/roundtrip-candidates/apollo-api-v8/review.cjs',numericExit:0,kind:'saved metadata classification/source archive readback',stdout:'evidence/review.stdout.log',stderr:'evidence/review.stderr.log',redirections:'PowerShell redirected stdout/stderr to these exact owned log paths; then printed both logs and returned the captured LASTEXITCODE.'},
  {order:11,command:'PowerShell prospective seal.cjs hash to evidence/terminal-helper-before.json; node ./decompiled/roundtrip-candidates/apollo-api-v8/seal.cjs',numericExit:null,kind:'this terminal evidence-only invocation',resultQualification:'The terminal helper writes its receipt before inventory creation; actual process success, inventory readback and SHA are returned in the tool result, with no post-seal log write.'},
];
write(path.join(EVIDENCE,'inspection-node-argv.json'),{executable:process.execPath,argv:['-e',`const fs=require('fs'); const p='decompiled/roundtrip-candidates/apollo-api-v8/evidence/screening.json'; const r=JSON.parse(fs.readFileSync(p,'utf8')); console.log(JSON.stringify(r.sources.filter(s=>s.disposition!=='FROZEN_BASELINE_EXCLUDED'&&s.disposition!=='NEIGHBOR_RUNTIME_EXCLUDED').map(s=>({source:s.source,disposition:s.disposition,prior:s.priorSources.map(p=>p.scope),unsupported:s.classes.filter(c=>c.unsupported.length).map(c=>({entry:c.entry,unsupported:c.unsupported}))})),null,2)); const pins=JSON.parse(fs.readFileSync('decompiled/roundtrip-candidates/apollo-api-v8/evidence/initial-input-pins.json','utf8')); console.log('v8 pinned paths:',pins.rows.filter(r=>/v8/.test(r.path)).map(r=>r.path));`],cwd:ROOT,numericExit:0,timing:'Start/end timestamps were not supplied by the shell tool; execution order is retained without invented times.'});
write(path.join(EVIDENCE,'invocation-inventory.json'),{schema:'apollo-api-v8-actual-invocations',cwd:ROOT,commands,counts:{shellToolCallsIncludingTerminal:11,nodeProcessesIncludingTerminal:4,powerShellPinningScripts:2,attemptedUnavailablePythonAlias:1,successfulPythonInterpreterStarts:0,targetCompiles:0,helperCompiles:0,javaOrJvmInvocations:0,oracleInvocations:0,transformations:0,registeredCompiles:0,historicalTrialsReplayed:0,backgroundJobsStarted:0},normalizedEnvironmentDiscovery:{pythonAliases:['C:\\Users\\PC\\AppData\\Local\\Microsoft\\WindowsApps\\py.exe','C:\\Users\\PC\\AppData\\Local\\Microsoft\\WindowsApps\\python.exe','C:\\Users\\PC\\AppData\\Local\\Microsoft\\WindowsApps\\python3.exe'],pathJavac:'C:\\Program Files\\Eclipse Adoptium\\jdk-25.0.4.7-hotspot\\bin\\javac.exe',pathJava:'C:\\Program Files\\Eclipse Adoptium\\jdk-25.0.4.7-hotspot\\bin\\java.exe',installedJdkDirectories:['jdk-17.0.19.10-hotspot','jdk-21.0.11.10-hotspot','jdk-25.0.4.7-hotspot','jdk-8.0.492.9-hotspot'],versionsExecuted:false,firstDiscoveryFailure:'Get-ChildItem of optional installation paths was run with -ErrorAction SilentlyContinue; PowerShell returned 1, without an emitted diagnostic. The stdout table was partially blank because heterogeneous objects were formatted together. Do not reinterpret that as a compiler or Java failure.'},retainedFailureCount:2,failedTargetScopes:[],backgroundMutationsRemaining:false});
write(path.join(EVIDENCE,'terminal-check.json'),{schema:'apollo-api-v8-terminal-readback-before-inventory',capturedAtUtc:new Date().toISOString(),sourceArchiveEntries:146,originalScreenEntries:201,sourceArchiveAllEntryShaChecked:true,allSourceCompilerStageArraysEmpty:true,acceptedCounts:accepted.counts,protectedPairs:pairs.length,prospectiveProtectedPairs:protectedReport.prospectivePairCount,lateFirstReadPairs:protectedReport.lateFirstReadPairCount,excludedAccidentalActiveObservations:excluded.length,allProtectedPairsUnchanged:true,newStrictReports:0,noBuildDirectoryCreated:true,noOptionalManifest:true,gitCommands:0,delegation:0,networkDownloads:0,targetExecution:0,backgroundJobsStarted:0,backgroundMutationsRemaining:false,terminalHelperStartedAtUtc:startedAtUtc,terminalHelperInventoryReadback:'performed after inventory write and reported externally; no post-seal evidence write'});
const doc=path.join(ROOT,'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v8.md');
const paths=[...walk(OWN).filter(p=>p!==inventoryPath),doc].sort((a,b)=>rel(a).localeCompare(rel(b)));
const seen=new Map();
const files=paths.map(p=>{
  const name=rel(p),key=name.toLowerCase(),value={path:name,sha256:hash(p),bytes:fs.statSync(p).size};
  if(seen.has(key)) throw Error('Inventory alias collision '+name);
  seen.set(key,value); return value;
});
const inventory={schema:'apollo-api-v8-terminal-inventory',date:'2026-11-30',scope:'decompiled/roundtrip-candidates/apollo-api-v8/',algorithm:'SHA-256',excludesOnly:'decompiled/roundtrip-candidates/apollo-api-v8/inventory.json',fileCount:files.length,files};
// LAST WRITE. No stdout redirection to an owned file is permitted by the caller.
write(inventoryPath,inventory);
const readback=read(inventoryPath);
const actualPaths=[...walk(OWN).filter(p=>p!==inventoryPath),doc].map(rel).sort();
if(JSON.stringify(actualPaths)!==JSON.stringify(readback.files.map(f=>f.path).sort())) throw Error('Inventory completeness readback differs');
for(const file of readback.files){const p=path.join(ROOT,file.path);if(hash(p)!==file.sha256||fs.statSync(p).size!==file.bytes) throw Error('Inventory SHA readback differs '+file.path);}
console.log(JSON.stringify({result:'SEALED_BOUNDED_NONMATCH',inventory:rel(inventoryPath),inventorySHA:hash(inventoryPath),inventoryFiles:files.length,inventoryCompleteReadback:'PASS',protectedPairs:pairs.length,prospectiveProtectedPairs:protectedReport.prospectivePairCount,lateFirstReadPairs:protectedReport.lateFirstReadPairCount,excludedAccidentalActiveObservations:excluded.length,newOrdinary:0,newAdapted:0,newDistinct:0,newCompleteUnits:0,newMixedUnits:0,newPartialUnits:0,targetCompilerHypothesesUsed:0,optionalRegisteredSubsetUsed:0,newOracleInvocations:0,newEmittedClasses:0,backgroundMutationsRemaining:false,allWritesFinished:true,noWritesAfterInventory:true},null,2));
