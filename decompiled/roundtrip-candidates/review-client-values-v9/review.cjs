'use strict';
// Independent saved-evidence joins only. No Java, sealed-module execution, or Git.
const fs = require('node:fs'), path = require('node:path'), crypto = require('node:crypto'), assert = require('node:assert/strict');
const ROOT = path.resolve(__dirname, '../../..'), OUT = __dirname;
const P = 'decompiled/roundtrip-candidates/client-values-v9/', E = P + 'evidence/';
const EX = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/render-math-v9/tools/';
const ORIGINAL = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const ORACLE = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const abs = p => path.resolve(ROOT, p), key = p => abs(p).replace(/\\/g, '/').toLowerCase();
const rel = p => path.relative(ROOT, abs(p)).replace(/\\/g, '/');
const observations = new Map(), checks = [], cache = new Map();
function bytes(p) { const b = fs.readFileSync(abs(p)), k = key(p); if (!observations.has(k)) observations.set(k, {path:rel(p), sha256:sha(b), bytes:b.length, observedAt:new Date().toISOString(), timing:'review-first-byte-read; earlier exploratory reads not prospectively pinned'}); return b; }
const json = p => JSON.parse(bytes(p).toString('utf8').replace(/^\uFEFF/, ''));
const eq = (a,b,label) => { assert.deepEqual(a,b,label); checks.push({check:label, passed:true}); };
const need = (v,label) => { assert(v,label); checks.push({check:label, passed:true}); };
const sorted = a => [...a].sort();
function walk(p) {return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e => {need(!e.isSymbolicLink(),'no symlink '+rel(p+'/'+e.name));return e.isDirectory()?walk(p+'/'+e.name):[rel(p+'/'+e.name)];});}
function ref(p) {const b=bytes(p);return {path:rel(p),sha256:sha(b),bytes:b.length};}
function write(name,v) {fs.writeFileSync(path.join(OUT,name),typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'});}
need(!fs.existsSync(path.join(OUT,'result.json')),'review output is new');
fs.mkdirSync(path.join(OUT,'evidence'),{recursive:true});
bytes(EX+'LunarSavedBinaryReviewV9.cjs'); bytes(EX+'LunarPinnedOriginalReviewV9.cjs');
const B = require(abs(EX+'LunarSavedBinaryReviewV9.cjs'));
function zip(p) {if(!cache.has(key(p))){bytes(p);cache.set(key(p),B.zip(abs(p)));}return cache.get(key(p));}
const members = z => [...z.members].filter(([,m])=>!m.directory);
const classNames = z => members(z).filter(([n])=>n.endsWith('.class')).map(([n])=>n);
function member(z,n) {const m=z.members.get(n);need(m&&!m.directory,'exact archive member '+n);return m;}
function archiveRecord(r) {const z=zip(r.path);eq([z.sha256,z.bytes,members(z).length],[r.sha256,r.bytes,r.entryCount],'archive complete '+rel(r.path));eq(sorted(members(z).map(([n])=>n)),sorted(r.entries.map(x=>x.entry)),'archive exact member set '+rel(r.path));for(const row of r.entries){const m=member(z,row.entry);eq([m.sha256,m.bytes],[row.sha256,row.bytes],'archive member SHA/length '+rel(r.path)+'!/'+row.entry);}return z;}

// Check the complete sealed inventory, including its separate Fabric document.
const seal = json(P+'inventory.json');
eq([seal.fileCount,seal.files.length,seal.remainingBackgroundWrites],[197,197,0],'sealed inventory counts and terminal writes');
eq(new Set(seal.files.map(r=>key(r.path))).size,197,'unique seal paths');
eq(sorted(walk(P.slice(0,-1))),sorted([P+'inventory.json',...seal.files.filter(r=>r.path.startsWith(P)).map(r=>r.path)]),'sealed root exhaustive coverage');
for(const r of seal.files){const b=bytes(r.path);eq([sha(b),b.length],[r.sha256,r.bytes],'sealed file SHA/length '+r.path);}
eq(seal.files.reduce((n,r)=>n+r.bytes,0),seal.totalBytes,'sealed total bytes');
need(seal.selfExcludedOnly&&seal.includesMatchingFabricDocument,'seal includes matching document');
bytes('decompiled/roundtrip-candidates/cycle-v10-coordination/README.md');
const result = json(P+'result.json'), proposal = json(P+'accepted-entries.json');
eq(result.accepted.entries,proposal.entries,'proposal/result exact agreement');
eq([proposal.ordinary,proposal.adaptedExcludingOrdinary,proposal.union,proposal.sourceUnits],[5,1,6,6],'proposed counts');
eq(sha(bytes('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')),ORACLE,'frozen oracle source bytes');
bytes('lunar-original.jar');
const original = require(abs(EX+'LunarPinnedOriginalReviewV9.cjs'))(abs('lunar-original.jar'));
cache.set(key('lunar-original.jar'),original);eq(original.sha256,ORIGINAL,'canonical original archive');
eq(classNames(original).length,17432,'full canonical class member count');
const allArchiveRows=walk(P.slice(0,-1)).filter(p=>/\.(jar|zip)\.inventory\.json$/.test(p));
for(const p of allArchiveRows) archiveRecord(json(p));
for(const r of result.archives){const z=zip(r.path);eq([z.sha256,z.bytes,members(z).length],[r.sha256,r.bytes,r.entryCount],'result archive identity '+rel(r.path));}

// Reserve all 598 admitted identities using only the immutable v8 index and v9 ledger contributions.
const basePath='decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const ledgerPath='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const baseline=json(basePath), ledger=json(ledgerPath), prior=new Map();
eq(sha(bytes(basePath)),ledger.baseline.sha256,'ledger pins v8 baseline');
for(const c of baseline.classes){need(!prior.has(c.entry),'unique v8 identity '+c.entry);prior.set(c.entry,c);}
eq(prior.size,502,'v8 baseline identities');
const dedupInputs=[ref(basePath),ref(ledgerPath)];
for(const contribution of ledger.contributions){const accepted=json(contribution.path);dedupInputs.push(ref(contribution.path));for(const c of accepted.classes||[]){need(!prior.has(c.entry),'disjoint admitted contribution '+c.entry);prior.set(c.entry,c);}}
eq(prior.size,598,'current coordinator admitted identities');
const entries=proposal.entries.map(c=>c.entry), owners=proposal.entries.map(c=>c.owner);
eq(new Set(entries).size,6,'six unique proposed identities');
eq(entries.filter(e=>prior.has(e)),[],'no admitted identity overlap');

// Durable native receipts are authoritative; retained failures are never promoted.
const calls=bytes(P+'invocations.jsonl').toString('utf8').split(/\r?\n/).filter(Boolean).map(s=>JSON.parse(s));
eq(calls.length,26,'all saved native invocations');eq(new Set(calls.map(c=>c.id)).size,26,'unique native call IDs');
const callMap=new Map(calls.map(c=>[c.id,c]));
for(const c of calls){eq(c,json(E+'native/'+c.id+'.receipt.json'),'native receipt stream join '+c.id);need(Number.isInteger(c.exitCode)&&c.signal===null&&c.error===null&&Date.parse(c.startedAt)<=Date.parse(c.finishedAt),'actual native exit and timestamps '+c.id);eq(sha(bytes(c.executable)),c.executableSha256,'native executable identity '+c.id);for(const s of [c.stdout,c.stderr])eq([sha(bytes(s.path)),bytes(s.path).length],[s.sha256,s.bytes],'native captured stream '+c.id);}
eq(calls.filter(c=>c.role==='target-compiler').map(c=>[c.id,c.exitCode]),[['trial01-compile',1],['subset01-compile',0]],'exact historical target compiler results');
eq(calls.filter(c=>c.role==='oracle').map(c=>[c.id,c.exitCode]),[['subset01-strict-raw',1],['subset01-strict-final',0]],'exact historical strict exits');
eq(callMap.get('subset01-synthetic-names').exitCode,1,'failed empty-rule adapter retained');
const trial=json(E+'trial01/compile-result.json');eq(trial.compileReceipt.exitCode,1,'whole trial failure');eq(classNames(zip(E+'trial01/raw.jar')),[],'failed trial zero emitted closure');
const comp=json(E+'subset01/compile-result.json'), bridge=json(E+'subset01/compiler-input-bridge.json'), subset=json(P+'hypothesis-subset01.json');
eq(comp.compileReceipt,callMap.get('subset01-compile'),'successful compiler receipt binding');
eq(comp.compileReceipt.argv,bridge.argv,'actual compiler argv bridge');eq(bridge.argfiles,[],'no argument-file ambiguity');
eq(comp.closure.sources,bridge.sources,'full source/compiler bridge records');
eq([comp.closure.compileExit,comp.closure.missing,comp.closure.unexpected],[0,[],[]],'successful full compilation closure');
for(const k of ['expected','actual'])eq(sorted(comp.closure[k]),sorted(entries),'exact '+k+' six-class closure');
need(Date.parse(subset.registeredAt)<Date.parse(comp.compileReceipt.startedAt),'subset registered before javac');
eq(bridge.registrationSha256,sha(bytes(P+'hypothesis-subset01.json')),'preregistration byte bridge');
eq(bridge.orderedClasspath,[abs(E+'dependencies/compile-declarations.jar').replace(/\\/g,'/')],'one ordered target declaration classpath');
need(bridge.originalSelectedImplementationsExcluded&&bridge.allSourceInputsExplicit,'explicit target inputs; selected implementations excluded');
const argv=comp.compileReceipt.argv;
for(const flag of ['--release','-proc:none','-implicit:none','-g:none','-encoding','-sourcepath','-classpath','-d'])need(argv.includes(flag),'actual compiler flag '+flag);
eq(argv[argv.indexOf('--release')+1],'17','actual javac release');eq(argv[argv.indexOf('-encoding')+1],'UTF-8','actual encoding');
eq(argv[argv.indexOf('-classpath')+1].split(';'),bridge.orderedClasspath,'native ordered classpath');
eq(sorted(argv.filter(x=>x.endsWith('.java')).map(key)),sorted(bridge.sources.map(s=>key(s.actualCompilerInput))),'every explicit native source argument');
eq(argv[0],'-J-Xmx768m','retain actual historical javac heap, exceeds v10 budget');
need(/empty-sourcepath$/.test(argv[argv.indexOf('-sourcepath')+1]),'recorded empty source discovery path');
need(subset.closure.allOriginalSelectedImplementationsRemainExcluded&&subset.closure.noRemovedSourceDependencies&&subset.clientDependencyEdges.every(e=>e.selected),'removed owner excluded and dependency-closed subset');

const declarations=json(E+'compile-dependencies.json'), donor=archiveRecord(declarations.archive);
eq(members(donor).length,12,'twelve complete genuine declaration entries');
need(declarations.selectedImplementationsExcluded&&declarations.allReferencedNonJdkDeclarationOwnersClosed,'saved declaration-only closed suppliers');
for(const row of declarations.donors){const d=key(row.container)===key('lunar-original.jar')?original:zip(row.container);eq(d.sha256,row.containerSha256,'supplier container identity '+row.entry);eq(member(d,row.entry).sha256,row.entrySha256,'supplier original member '+row.entry);eq(member(donor,row.entry).sha256,row.entrySha256,'supplier extracted member '+row.entry);need(row.duplicateAndMrCheckPassed&&!row.selectedTargetImplementation,'supplier selection qualification '+row.entry);need(!row.entry.startsWith('com/moonsworth/lunar/'),'no client implementations in javac lookup');eq(B.clazz(member(donor,row.entry).data).name,row.entry.slice(0,-6),'supplier native this_class');for(const n of row.metadata.referencedOwners)need(n.startsWith('java/')||n.startsWith('[')||donor.members.has(n+'.class'),'saved supplier reference closure '+n);}
const helperContext=json(E+'helper-context.json');
for(const r of [...helperContext.dependencies,...helperContext.toolSources])eq(sha(bytes(r.path)),r.sha256,'actual helper source/dependency '+rel(r.path));
for(const id of ['helper-compile','noop-helper-compile'])eq(callMap.get(id).exitCode,0,'successful helper compilation '+id);
for(const id of ['subset01-strict-raw','subset01-strict-final'])need(callMap.get(id).argv.includes('RecoveredClassVerifier'),'unchanged native oracle entry point '+id);

const selectedOriginal=zip(E+'original-compile-selected.jar');
for(const [n,m]of members(selectedOriginal))eq(m.sha256,member(original,n).sha256,'comparison container exact canonical byte '+n);
const stages=json(E+'subset01/ordered-stages.json'), raw=zip(E+'subset01/raw.jar'), final=zip(E+'subset01/frames.jar');
eq(stages.stages.map(s=>s.name),['raw','noop-namespace','noop-synthetic-names','noop-captured-fields','frames'],'actual stage order');
for(const s of stages.stages){archiveRecord(s.archive);eq(sorted(classNames(zip(s.archive.path))),sorted(entries),'complete stage closure '+s.name);}
for(const name of ['namespace','synthetic-names','captured-fields']){const z=zip(E+'subset01/noop-'+name+'.jar'), audit=json(E+'subset01/'+name+'-native-noop-audit.json');eq(z.sha256,raw.sha256,'entire identity stage container '+name);eq([audit.selected,audit.classes.length,audit.allCandidateBytesIdentical],[6,6,true],'native full no-op audit '+name);need(!audit.targetClassesLoaded&&!audit.originalArchiveRead&&!audit.attributesChanged&&!audit.computeFramesOrMaxs,'candidate-only no-op '+name);eq(callMap.get('subset01-noop-'+name).exitCode,0,'native no-op exit '+name);for(const row of audit.classes){const m=member(raw,row.entry);eq([row.inputSha256,row.outputSha256,row.inputBytes,row.outputBytes,row.byteIdentical],[m.sha256,m.sha256,m.bytes,m.bytes,true],'native identity member audit '+name+' '+row.entry);}}
const frame=json(E+'subset01/frame-report.json');
eq(frame.source_sha256,sha(bytes(frame.source)),'unchanged frame pruner source');
eq([frame.original_code_or_frames_consulted,frame.target_class_loading_or_execution,frame.compute_frames_or_maxs],[false,false,false],'candidate-only frame policy');
eq(frame.policy,'uniform-compact-v1','unchanged native frame policy');eq(frame.protected_before,frame.protected_after,'frame native protected inputs');eq(frame.input_sha256_before,frame.input_sha256_after,'frame native candidate preservation');
eq(frame.classes.length,6,'all native frame member audits');let changed=0,changedFrames=0,prunedSlots=0;
for(const row of frame.classes){const a=member(raw,row.entry),b=member(final,row.entry);eq([row.input_sha256,row.output_sha256],[a.sha256,b.sha256],'frame stage member chain '+row.entry);need(row.only_stackmap_attribute_bytes_and_lengths_changed&&row.idempotent,'native frame byte restriction/idempotence '+row.entry);eq(B.clazz(a.data).nonStackMapDigest,B.clazz(b.data).nonStackMapDigest,'independent non-StackMap byte preservation '+row.entry);if(a.sha256!==b.sha256)changed++;changedFrames+=row.changed_frames;prunedSlots+=row.pruned_slots;eq(row.methods.reduce((n,m)=>n+m.changes.length,0),row.changed_frames,'method/frame audit closure '+row.entry);}
eq([changed,changedFrames,prunedSlots],[1,2,4],'one class, two frames, four slots');
eq(callMap.get('subset01-prune-frames').exitCode,0,'native frame pruner success');
const rawReport=json(E+'subset01/strict-raw.json'), finalReport=json(E+'subset01/strict-final.json');
for(const [r,z,id,counts]of [[rawReport,raw,'subset01-strict-raw',[5,1]],[finalReport,final,'subset01-strict-final',[6,0]]]){eq(r.policy,'resolved-class-structure-v1','frozen strict policy '+id);eq([r.original_jar_sha256,r.original_class_entries],[selectedOriginal.sha256,7],'strict original comparison container '+id);eq([r.selected,r.matched,r.mismatched,r.unresolved,r.original_missing,r.errors],[6,...counts,0,0,[]],'full saved strict counts '+id);eq(sorted(r.results.map(x=>x.entry)),sorted(entries),'full strict coverage '+id);eq(r.original_only,sorted(classNames(selectedOriginal).filter(e=>!entries.includes(e))),'strict original-only closure '+id);eq([r.original_only_count,r.target_classes_loaded_or_executed,r.whole_original_jar_proven],[1,false,false],'strict scope qualifications '+id);for(const c of r.results){eq(c.recompiled_sha256,member(z,c.entry).sha256,'strict candidate hash '+id+' '+c.entry);eq(c.original_sha256,member(original,c.entry).sha256,'strict original hash '+id+' '+c.entry);if(c.status==='MATCH')eq(c.differences,[],'strict exact match '+id+' '+c.entry);}eq(callMap.get(id).exitCode,r.selected_scope_matches?0:1,'strict gate exit binding '+id);}
const mismatch=rawReport.results.filter(c=>c.status==='MISMATCH');eq(mismatch.length,1,'one retained raw mismatch');eq(mismatch[0].differences.length,2,'two retained raw differing facts');need(mismatch[0].differences.every(d=>d.fact.endsWith('/Code/StackMapTable')),'raw differences only StackMapTable');
eq(stages.finalStrict.sha256,sha(bytes(E+'subset01/strict-final.json')),'stage final strict report hash');

// Each native source unit owns a singleton, proven against all canonical entries and nesting attributes.
const classRecords=[],sourceUnits=[];
for(const c of proposal.entries){const o=member(original,c.entry),a=member(raw,c.entry),b=member(final,c.entry),native=B.clazz(o.data),s=bridge.sources.find(s=>s.owner===c.owner);need(s,'complete source bridge for '+c.owner);eq([o.sha256,a.sha256,b.sha256],[c.originalSha256,c.rawCompilerOutputSha256,c.acceptedCandidateSha256],'proposal all native byte identities '+c.entry);eq(native.name,c.owner,'original this_class identity '+c.entry);eq(B.clazz(a.data).name,c.owner,'javac this_class identity '+c.entry);eq(B.clazz(b.data).name,c.owner,'final this_class identity '+c.entry);const closure=classNames(original).filter(n=>n===c.owner+'.class'||n.startsWith(c.owner+'$'));eq(closure,[c.entry],'complete canonical owner/nested closure '+c.owner);eq([native.nestHost,native.nestMembers,native.enclosing],[null,[],null],'no omitted native nesting '+c.owner);need(native.innerClasses.every(n=>n.outer!==c.owner&&n.name!==c.owner),'no native owned InnerClasses '+c.owner);eq(c.expectedClassClosure,closure,'proposed expected source closure '+c.owner);eq(c.emittedClassClosure,closure,'proposed emitted source closure '+c.owner);eq(s.allExpectedEmissions,closure,'actual compiler-input source closure '+c.owner);eq(s.identifierBridge,'identity','identity source bridge '+c.owner);eq(s.patches,[],'no source patches '+c.owner);for(const p of [s.rawSource,s.candidateSource,s.actualCompilerInput])eq(sha(bytes(p)),c.sourceSha256,'source/compiler byte bridge '+rel(p));eq(member(zip(proposal.sourceArchive.path),c.owner+'.java').sha256,c.sourceSha256,'archived exact accepted source '+c.owner);eq(member(zip(c.classArchive),c.entry).sha256,c.acceptedCandidateSha256,'accepted class archive member '+c.entry);const rr=rawReport.results.find(x=>x.entry===c.entry),fr=finalReport.results.find(x=>x.entry===c.entry);eq(fr.status,'MATCH','full final selected success '+c.entry);eq(c.pipeline,rr.status==='MATCH'?'ordinary':'adapted','independent ordinary/adapted classification '+c.entry);if(c.pipeline==='ordinary')eq(a.sha256,b.sha256,'ordinary byte identity '+c.entry);
 const unit={owner:c.owner,source:ref(s.candidateSource),rawDecompilerSource:ref(s.rawSource),compilerInput:ref(s.actualCompilerInput),identifierBridge:'identity',sourcePatches:[],completeSourceUnit:true,expectedCompleteClosure:closure,emittedCompleteClosure:closure,compilerReceipt:ref(E+'native/subset01-compile.receipt.json'),compilerExit:0,bridge:ref(E+'subset01/compiler-input-bridge.json'),sourceArchive:{...ref(proposal.sourceArchive.path),member:c.owner+'.java',memberSha256:c.sourceSha256}};sourceUnits.push(unit);
 classRecords.push({entry:c.entry,pipeline:c.pipeline,sourceOwner:c.owner,completeSourceUnit:true,source:unit.source,compilerSource:unit.compilerInput,rawSource:unit.rawDecompilerSource,identifierBridge:{identity:true},sourcePatches:[],compilerExit:0,compilerReceipt:unit.compilerReceipt,compilerSpec:ref(E+'subset01/compiler-input-bridge.json'),expectedCompleteClosure:closure,emittedCompleteClosure:closure,original_archive_sha256:ORIGINAL,original_sha256:o.sha256,original_class_sha256:o.sha256,original_member:c.entry,comparisonOriginalArchive:{...ref(E+'original-compile-selected.jar'),member:c.entry,memberSha256:o.sha256},raw_candidate_sha256:a.sha256,candidate_sha256:b.sha256,candidateArchive:{...ref(c.classArchive),member:c.entry,memberSha256:b.sha256,memberBytes:b.bytes},rawStrict:{...ref(E+'subset01/strict-raw.json'),receipt:ref(E+'native/subset01-strict-raw.receipt.json'),result:rr},strictResult:{...ref(E+'subset01/strict-final.json'),receipt:ref(E+'native/subset01-strict-final.receipt.json'),result:fr},stages:stages.stages.map(t=>({stage:t.name,archive:ref(t.archive.path),member:c.entry,memberSha256:member(zip(t.archive.path),c.entry).sha256,audit:t.audit?ref(t.audit):null})),frameAudit:{...ref(E+'subset01/frame-report.json'),nativeRow:frame.classes.find(x=>x.entry===c.entry),independentNonStackMapBytesPreserved:true},deduplicatedAgainst:598});
}

// Join historical protection observations without upgrading late/current-only timing claims.
const protection=json(P+'protected-hashes.json');eq([protection.observationCount,protection.observations.length,protection.uniqueResolvedWindowsPathCount,protection.uniqueResolvedWindowsPaths.length],[345,345,284,284],'historical protection complete counts');eq(protection.conflictingAliases,[],'historical alias conflicts absent');eq([protection.driftCount,protection.semanticInputDriftCount],[1,0],'historical qualified protection drift');
for(const row of protection.uniqueResolvedWindowsPaths){const obs=row.observationIndices.map(i=>protection.observations[i]);need(obs.length>0&&obs.every(o=>key(o.resolvedWindowsPath)===key(row.resolvedWindowsPath)),'protection aliases and indices '+rel(row.resolvedWindowsPath));eq(new Set(obs.map(o=>o.sha256)).size,1,'one historical observed byte version '+rel(row.resolvedWindowsPath));eq(obs[0].sha256,row.beforeObservedSha256,'historical first pin '+rel(row.resolvedWindowsPath));eq(row.currentReadbackMatches,row.beforeObservedSha256===row.currentSha256,'historical terminal equality '+rel(row.resolvedWindowsPath));}
const drift=protection.drift[0],before=bytes(E+'protection/gitignore-before.reconstructed.txt'),after=bytes(E+'protection/gitignore-after.snapshot.txt');eq(sha(before),drift.beforeObservedSha256,'qualified reconstructed ignore bytes');eq(sha(after),drift.currentSha256,'historical ignore snapshot bytes');eq(after.toString().replace(/^!\/decompiled\/roundtrip-candidates\/input-controls-v8\/evidence\/logs\/\r?\n/m,''),before.toString(),'exact sole historical ignore addition');
const semanticRoles=/actual compiler input|compiler context|jdk|compiler executable|selected preserved raw source|unchanged.*(source|oracle|pruner)|supplier|dependency|canonical original/i;
const historicalSemantic=protection.uniqueResolvedWindowsPaths.filter(r=>r.observationIndices.some(i=>semanticRoles.test(protection.observations[i].role)));
const historicalComparisons=[];
for(const r of historicalSemantic){if(key(r.resolvedWindowsPath).includes('/fabric-mod/build/client-values-v9/'))continue;const b=bytes(r.resolvedWindowsPath);eq(sha(b),r.beforeObservedSha256,'current relevant historical semantic pin '+rel(r.resolvedWindowsPath));historicalComparisons.push({path:rel(r.resolvedWindowsPath),historicalSha256:r.beforeObservedSha256,currentSha256:sha(b),historicalObservationIndices:r.observationIndices,timingCategories:r.timingCategories});}
const timingQualification={lateFirstReadPins:protection.lateFirstReadPins,afterOnlyOrCorrectedTiming:protection.afterOnlyOrCorrectedTiming,timingCorrections:protection.timingCorrections,unavailableEnvironmentPaths:protection.unavailableEnvironmentPaths,limits:protection.limits,historicalNonsemanticDrift:drift,earlierScratchNotRequiredForReview:true};
const qualifications=[
 'The proposal baseline 453 is historical. Identity deduplication uses cycle-index-v8 plus admissions-008: 598 = 286 ordinary + 312 adapted. This review adds six eligible identities, with coordinator admission/publication pending.',
 'The strict reports compare a seven-class selected archive (SHA 61593b5baa6928ebdff3cca527bd1628c57eb483f26cc89dd67d2b7d7726574c), not the canonical original container. Every comparison member was independently joined byte-for-byte to the pinned canonical JAR; original-only ring-buffer class is retained and unadmitted.',
 'Historical late-first-read coordination/reservation/ignore pins and corrected Node timing are retained. The before-ignore snapshot is a qualified reconstruction; no historical observation time is inferred. One historical nonsemantic ignore-policy drift is retained.',
 'Actual saved target javac and Java oracle/frame invocations use 768 MiB heaps. This exceeds the current v10 target/tool budget; no historical budget compliance is asserted and no old job was rerun.',
 'The failed whole trial, failed empty-rule synthetic-name adapter, setup/wrapper/finalization failures remain evidence and contribute no admissions. No partial owner from blocked ring-buffer or unsupported type-annotated tri-state owner is admitted.',
 'Saved native idempotence/liveness audits are joined to exact bytes; this review independently checks preservation of every non-StackMap byte via a read-only class parser. No transform, compiler, strict verifier, client class, or native code was executed.',
 'Structural equality under resolved-class-structure-v1 does not establish source-text identity, whole-client build/readiness, JVM type-flow verification, runtime/dependency/resource/native/pixel equivalence. Whole-client readiness remains UNKNOWN.',
 'Review protection records first byte reads during this independent script and a final byte check. Earlier exploratory reads were not prospectively pinned; current checks are not historical first-use timing proofs.'
];
const review={schema:'independent-client-values-v9-review-v1',scope:'review-client-values-v9',status:'SIX_CLASSES_VERIFIED_WITH_QUALIFICATIONS',reviewedProposal:ref(P+'accepted-entries.json'),proposalInventory:ref(P+'inventory.json'),matchingDocument:ref('fabric-mod/docs/deobfuscation/roundtrip/CLIENT-VALUES-V9.md'),baseline:{ordinary:286,adapted:312,union:598,inputs:dedupInputs},new_ordinary:5,new_adapted:1,new_union:6,new_complete_source_units:6,duplicate_identities:[],rejectedProposedClasses:[],nativeCompilerResults:[{id:'trial01-compile',exit:1,emitted:0},{id:'subset01-compile',exit:0,emitted:6}],nativeStrictResults:[{id:'subset01-strict-raw',exit:1,match:5,mismatch:1},{id:'subset01-strict-final',exit:0,match:6,mismatch:0}],nativeInvocations:26,independentArchiveContainers:cache.size,archiveMembers:[...cache.values()].reduce((n,z)=>n+z.members.size,0),originalResourceCasePair:original.resourceCasePairs,frameChanges:{classes:1,frames:2,prunedSlots:4},nativeNoopRows:18,newCompilerInvocations:0,newOracleInvocations:0,newTransformInvocations:0,gitOperations:0,delegations:0,targetExecutions:0,checks:checks.length,failed:0,qualifications,whole_client_readiness:'UNKNOWN',publication:'COORDINATOR_ONLY_PENDING',commands:['node decompiled/roundtrip-candidates/review-client-values-v9/review.cjs','node decompiled/roundtrip-candidates/review-client-values-v9/validate.cjs']};
write('accepted-classes.json',{schema:'independent-reviewed-ninth-contribution-v1',scope:'review-client-values-v9',status:'ELIGIBLE_FOR_COORDINATOR_ADMISSION_WITH_QUALIFICATIONS',baseline:598,new_ordinary:5,new_adapted:1,new_union:6,new_complete_source_units:6,original_jar_sha256:ORIGINAL,oracle_source_sha256:ORACLE,policy:'resolved-class-structure-v1',deduplication:review.baseline,classes:classRecords,sourceUnits,qualifications});
write('evidence/checks.json',{schema:'saved-evidence-review-checks-v1',count:checks.length,failed:0,checks});
write('evidence/archive-review.json',{containers:[...cache].map(([p,z])=>({path:rel(p),sha256:z.sha256,bytes:z.bytes,members:members(z).map(([entry,m])=>({entry,sha256:m.sha256,bytes:m.bytes}))}))});
write('evidence/historical-protection-review.json',{historicalRecord:ref(P+'protected-hashes.json'),historicalSemanticCurrentComparisons:historicalComparisons,timingQualification,qualification:'Historical observations and current comparisons remain separate; scratch generated classes rely on durable exact member archives.'});
write('result.json',review);
write('RESULT.md','# Independent review of client-values-v9\n\nVerified **5 ordinary + 1 adapted = 6 new identities in 6 complete source units**, with zero overlap against the 598 admitted identities. All six proposed classes are eligible for coordinator admission. Publication remains pending coordinator action.\n\nThe complete 197-file proposal seal and matching CLIENT-VALUES-V9.md passed SHA/length and coverage checks. The preserved successful compiler emits all six singleton owners. The full raw strict report retains 5 MATCH and 1 frame-only MISMATCH; the full final report retains 6 MATCH, no missing originals, errors or unresolved entries, exit 0. Three identity adapters have 18 exact native member audits. The candidate-only frame pruner changes one class, two frames and four slots; independent class parsing verifies all non-StackMap bytes remain unchanged.\n\nEach accepted class includes exact original/raw/final hashes, archive/member identities, source/compiler-input bytes, full source-unit closure, native receipts, complete strict result rows and every stage archive/audit. Source patches and identifier changes are empty. Exact archive readbacks and the canonical original container were inspected statically, including the original license-resource case pair.\n\n'+qualifications.map(q=>'- '+q).join('\n')+'\n\nReview validation commands (repository root):\n\n```powershell\nnode decompiled/roundtrip-candidates/review-client-values-v9/review.cjs\nnode decompiled/roundtrip-candidates/review-client-values-v9/validate.cjs\n```\n\nThe first command creates new review outputs and refuses to overwrite them. The second checks the completed review seal and evidence references without rerunning native measurements. No Git, delegation, downloads, client execution or shared writes. The terminal inventory excludes only itself.\n');
// End-of-review input preservation: re-read only files actually consumed above.
const protectedRows=[];for(const r of observations.values()){const b=fs.readFileSync(abs(r.path));assert.equal(sha(b),r.sha256,'input changed during independent review '+r.path);protectedRows.push({...r,terminalSha256:sha(b),terminalBytes:b.length,checkedAt:new Date().toISOString(),unchanged:true});}
write('protected-hashes.json',{schema:'independent-review-current-input-protection-v1',qualification:qualifications.at(-1),files:protectedRows,count:protectedRows.length,allReviewObservedBytesUnchanged:true,historicalProtection:ref(P+'protected-hashes.json'),historicalQualifications:timingQualification});
const files=walk(rel(OUT)).map(p=>({path:p,sha256:sha(fs.readFileSync(abs(p))),bytes:fs.statSync(abs(p)).size}));
write('inventory.json',{schema:'review-client-values-v9-terminal-inventory-v1',scope:'review-client-values-v9',createdAt:new Date().toISOString(),fileCount:files.length,totalBytes:files.reduce((n,r)=>n+r.bytes,0),selfExcludedOnly:true,complete:true,noPendingWritesAfterThisFile:true,remainingBackgroundWrites:0,files});
console.log(JSON.stringify({status:review.status,checks:checks.length,ordinary:5,adapted:1,sourceUnits:6,inventorySha256:sha(fs.readFileSync(path.join(OUT,'inventory.json')))}));
