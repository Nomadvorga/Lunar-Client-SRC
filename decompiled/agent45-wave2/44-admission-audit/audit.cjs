'use strict';

// Task 44: compose existing read-only seal/ZIP/class-metadata helpers.
// No process spawning, compiler/oracle invocation, namespace transform or network.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..');
const outputDirectory = path.join(__dirname, 'attempt-02');
fs.mkdirSync(outputDirectory, {recursive:true});
const {parse} = require('../../../fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs');
const {verifySeal} = require('../../../fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs');
const admissionRows = require('../../roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs');
const binary = require('../../roundtrip-candidates/events-payload-v10/binary.cjs');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => fs.readFileSync(path.resolve(root, p));
const json = p => parse(read(p));
const hashes = new Map();
const findings = [];
const measurements = {schema: 'task44-admissions016-static-audit-v1', task: 44,
  scope: 'admissions-016 / events-payload-v10', observedAt: new Date().toISOString(),
  boundary: 'Immediate 015-to-016 append and sealed candidate evidence only. Full chain reconstruction belongs to Task42.',
  compilerRerun: false, oracleRerun: false, transformsRerun: false,
  targetExecution: false, networkAccess: false, checks: {}};
let assertions = 0;
function ok(value, label) { assertions++; assert(value, label); }
function eq(a, b, label) { assertions++; assert.deepEqual(a, b, label); }
function ref(p) {
  p = p.replaceAll('\\', '/');
  if (!hashes.has(p)) { const b = read(p); hashes.set(p, {path:p, bytes:b.length, sha256:sha(b)}); }
  return hashes.get(p);
}
function checkRef(expected) {
  const actual = ref(expected.path);
  eq(actual.sha256, expected.sha256, 'SHA-256 ' + expected.path);
  if (expected.bytes !== undefined) eq(actual.bytes, expected.bytes, 'bytes ' + expected.path);
  return actual;
}
function sameSet(a, b, label) { eq([...new Set(a)].sort(), [...new Set(b)].sort(), label); }
function save(name, value) {
  ok(!name.includes('/') && !name.includes('\\'), 'owned filename');
  fs.writeFileSync(path.join(outputDirectory, name), JSON.stringify(value, null, 2) + '\n', {flag:'wx'});
}
const ledger = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/';
const scope = 'decompiled/roundtrip-candidates/events-payload-v10/';
const review = 'decompiled/roundtrip-candidates/review-events-payload-v10-independent/';

try {
  for (const p of ['fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs',
    'fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs', ledger+'admission-rows.cjs',
    scope+'binary.cjs', scope+'lib.cjs']) ref(p);
  const admission = json(ledger+'admissions-016.json');
  const previous = json(admission.previous.path);
  ref(ledger+'admissions-016.json');
  checkRef(admission.previous);
  checkRef(admission.contribution);
  eq(admission.previous.path, ledger+'admissions-015.json', 'immediate predecessor');
  for (const k of ['ordinary','adapted','union']) eq(admission.previous[k], previous.current[k], 'previous total '+k);
  const records = fs.readdirSync(path.resolve(root, ledger)).filter(n=>/^admissions-\d+\.json$/.test(n)).sort();
  eq(records.at(-1), 'admissions-016.json', 'actual current terminal ledger filename');
  const accepted = json(admission.contribution.path);
  const rows = admissionRows(accepted);
  ok(Array.isArray(rows), 'accepted rows');
  const entries = rows.map(r=>r.entry);
  eq(new Set(entries).size, 11, '11 unique identities');
  eq(rows.length, 11, '11 rows');
  const counts = {ordinary:rows.filter(r=>r.pipeline==='ordinary').length,
    adapted:rows.filter(r=>r.pipeline==='adapted').length};
  eq(counts, {ordinary:5, adapted:6}, '5 ordinary + 6 adapted');
  eq([accepted.new_ordinary, accepted.new_adapted, accepted.complete_source_units], [5,6,2], 'manifest counters');
  eq([admission.contribution.new_ordinary,admission.contribution.new_adapted,admission.contribution.new_union,
    admission.contribution.complete_source_units], [5,6,11,2], 'admission contribution counters');
  const current = {ordinary:previous.current.ordinary+counts.ordinary,
    adapted:previous.current.adapted+counts.adapted, union:previous.current.union+entries.length};
  eq(current, {ordinary:331, adapted:332, union:663}, 'current arithmetic from hashed immediate predecessor');
  eq(admission.current, current, 'recorded current totals');
  eq(current.ordinary+current.adapted, current.union, 'current categories sum');
  const previousManifest = json(previous.contribution.path);
  checkRef(previous.contribution);
  const previousEntries = admissionRows(previousManifest).map(r=>r.entry);
  eq(entries.filter(e=>previousEntries.includes(e)), [], 'disjoint from intervening admission-015');
  measurements.checks.append = {admission:ref(ledger+'admissions-016.json'),
    previous:ref(admission.previous.path), contribution:ref(admission.contribution.path),
    previousCurrent:previous.current, contributionCounts:counts, current,
    latestAdmission:records.at(-1), intervening015Entries:previousEntries.length,
    intervening015Overlap:[], fullLedgerReconstructed:false,
    qualification:'663 is the actual terminal record and the verified 652+11 immediate append; full historical identity-set reconstruction is Task42 scope.'};

  for (const r of admission.reviewed_evidence) checkRef(r);
  const pinned = json(review+'pins.json');
  eq(pinned.pins.length, 305, '305 review pins');
  eq(new Set(pinned.pins.map(r=>r.path.toLowerCase())).size, 305, '305 distinct review paths');
  for (const r of pinned.pins) checkRef(r);
  const seal = verifySeal(root, admission.coordinator_checks.seals[0].inventory,
    admission.coordinator_checks.seals[0].owned_paths);
  eq([seal.files,seal.bytes], [256,35126721], '256-file complete ownership seal');
  eq(seal.inventory_sha256, admission.coordinator_checks.seals[0].inventory_sha256, 'pinned inventory hash');
  const inventory = json(seal.inventory);
  for (const r of inventory.files) checkRef(r);
  eq(inventory.files.filter(r=>!pinned.pins.some(p=>p.path===r.path)), [], 'all sealed files covered by review pins');
  checkRef({path:seal.inventory,sha256:seal.inventory_sha256});
  measurements.checks.integrity = {seal, reviewPins:305, reviewPinMismatches:0,
    allSealPathsInReviewPins:true, reviewedEvidence:admission.reviewed_evidence.map(r=>ref(r.path))};

  const originalRef = ref('lunar-original.jar');
  eq(originalRef.sha256, '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441', 'original JAR digest');
  const original = binary.unzip(read('lunar-original.jar'));
  eq([...original.keys()].filter(e=>e.endsWith('.class')).length,17432,'actual original JAR class count');
  const stages = {};
  for (const stage of ['h3-raw','h3-types']) {
    const archive = scope+'evidence/'+stage+'-classes.zip';
    const zip = binary.unzip(read(archive));
    const archiveInventory = json(archive+'.entries.json');
    checkRef({path:archive,sha256:archiveInventory.sha256});
    eq(zip.size,11,'complete archive '+stage);
    sameSet([...zip.keys()], entries, 'full emitted entry set '+stage);
    const metadata = new Map();
    for (const r of archiveInventory.entries) {
      const b=zip.get(r.entry).get();
      eq([b.length,sha(b)],[r.bytes,r.sha256],'archive member '+stage+' '+r.entry);
      const info=binary.info(b);
      eq(info.name+'.class',r.entry,'emitted internal name '+stage);
      metadata.set(r.entry,info);
    }
    const inv=json(scope+'evidence/'+stage+'-inventory.json');
    sameSet(inv.actualEntries,entries,'saved actual emitted closure '+stage);
    for (const r of inv.entries) eq(metadata.get(r.entry).sha256,r.sha256,'saved emitted digest '+stage);
    const strict=json(scope+'evidence/'+stage+'-strict-full.json');
    eq(strict.policy,'resolved-class-structure-v1','policy '+stage);
    eq(strict.target_classes_loaded_or_executed,false,'saved no execution '+stage);
    eq(strict.original_jar_sha256,originalRef.sha256,'strict original JAR digest '+stage);
    eq(strict.errors,[],'strict errors '+stage);
    eq([strict.selected,strict.original_missing,strict.unresolved],[11,0,0],'strict scope '+stage);
    sameSet(strict.results.map(r=>r.entry),entries,'strict exact scope '+stage);
    eq([strict.matched,strict.mismatched],stage==='h3-raw'?[5,6]:[11,0],'strict counters '+stage);
    for (const r of strict.results) {
      eq(r.recompiled_sha256,metadata.get(r.entry).sha256,'strict emitted row hash '+stage);
      eq(r.original_sha256,sha(original.get(r.entry).get()),'strict original row hash '+stage);
    }
    stages[stage]={archive,archiveRef:ref(archive),zip,metadata,strict};
  }

  const originalInfo = new Map();
  function originalMetadata(entry) {
    if (!originalInfo.has(entry)) {
      ok(original.has(entry),'original closure member exists '+entry);
      const info=binary.info(original.get(entry).get());
      eq(info.name+'.class',entry,'original member internal name');
      originalInfo.set(entry,info);
    }
    return originalInfo.get(entry);
  }
  const owners=[...new Set(rows.map(r=>r.source_owner))];
  eq(owners.length,2,'two complete owners');
  const closures=[];
  for (const owner of owners) {
    const closure=new Set([owner+'.class']);
    for (const entry of closure) {
      const info=originalMetadata(entry);
      for (const member of info.nestMembers) closure.add(member+'.class');
      for (const inner of info.innerClasses) if(inner.outer && closure.has(inner.outer+'.class')) closure.add(inner.name+'.class');
    }
    const actualPrefix=[...original.keys()].filter(e=>e===owner+'.class'||(e.startsWith(owner+'$')&&e.endsWith('.class')));
    sameSet([...closure],actualPrefix,'metadata graph matches all original owner-prefixed ZIP entries');
    const ownerRows=rows.filter(r=>r.source_owner===owner);
    sameSet([...closure],ownerRows.map(r=>r.entry),'complete owner contribution');
    for (const row of ownerRows) {
      sameSet(row.complete_source_closure,[...closure],'each declared owner closure');
      checkRef({path:row.source,sha256:row.source_sha256});
      checkRef({path:row.compiler_input,sha256:row.compiler_input_sha256});
    }
    const originalOwner=originalMetadata(owner+'.class');
    for (const stage of Object.values(stages)) {
      const emitted=stage.metadata.get(owner+'.class');
      eq(emitted.nestMembers,originalOwner.nestMembers,'ordered full owner NestMembers');
      eq(emitted.innerClasses,originalOwner.innerClasses,'ordered full owner InnerClasses');
    }
    closures.push({owner,pipeline:ownerRows[0].pipeline,count:closure.size,
      entries:[...closure].sort(),source:ref(ownerRows[0].source),compilerInput:ref(ownerRows[0].compiler_input),
      originalMetadataGraphMatchesManifest:true,allOriginalOwnerPrefixedEntriesCovered:true,
      rawAndRestoredOrderedNestAndInnerMetadataMatch:true});
  }
  eq(closures.map(c=>c.count).sort(),[5,6],'complete closure sizes');
  sameSet(closures.flatMap(c=>c.entries),entries,'owner closure union');
  eq(closures.flatMap(c=>c.entries).length,entries.length,'owner closures disjoint');
  const classEvidence=[];
  const config=json(scope+'namespace-config.json');
  const aliases=config.aliases.map(a=>a.temporary);
  const identity=info=>({name:info.name,access:info.access,super:info.super,interfaces:info.interfaces,
    fields:info.fields.map(m=>[m.name,m.descriptor,m.access]).sort(),
    methods:info.methods.map(m=>[m.name,m.descriptor,m.access]).sort()});
  for (const row of rows) {
    const originalClass=originalMetadata(row.entry);
    const raw=stages['h3-raw'].metadata.get(row.entry), restored=stages['h3-types'].metadata.get(row.entry);
    eq(row.original_archive_sha256,originalRef.sha256,'accepted original archive hash');
    eq(row.original_class_sha256,originalClass.sha256,'accepted original member hash');
    const selected=row.pipeline==='ordinary'?stages['h3-raw']:stages['h3-types'];
    eq(row.archive,selected.archive,'correct ordinary/adapted archive');
    checkRef({path:row.archive,sha256:row.archive_sha256});
    checkRef({path:row.strict_report,sha256:row.strict_report_sha256});
    eq(row.archive_member,row.entry,'selected member identity');
    eq(row.candidate_sha256,selected.metadata.get(row.entry).sha256,'accepted selected emission hash');
    const strictRow=selected.strict.results.find(r=>r.entry===row.entry);
    eq(strictRow.status,'MATCH','selected stage MATCH');
    eq(strictRow.recompiled_sha256,row.candidate_sha256,'selected hash bound to MATCH');
    eq(stages['h3-raw'].strict.results.find(r=>r.entry===row.entry).status,
      row.pipeline==='ordinary'?'MATCH':'MISMATCH','whole-owner raw classification');
    eq(identity(restored),identity(originalClass),'restored original member declarations');
    if(row.pipeline==='ordinary') eq(identity(raw),identity(originalClass),'ordinary raw original member declarations');
    const aliasUtf8 = info=>info.utf8.filter(s=>aliases.some(a=>s.includes(a))).length;
    eq(aliasUtf8(originalClass),0,'no temporary namespace in original');
    eq(aliasUtf8(restored),0,'no temporary namespace in restored emission');
    if(row.pipeline==='ordinary') eq(aliasUtf8(raw),0,'ordinary raw has no aliases');
    else ok(aliasUtf8(raw)>0,'adapted raw contains compiler namespace');
    classEvidence.push({entry:row.entry,pipeline:row.pipeline,originalSha256:originalClass.sha256,
      rawSha256:raw.sha256,restoredSha256:restored.sha256,selectedSha256:row.candidate_sha256,
      selectedArchive:row.archive,selectedStrictReport:row.strict_report,
      rawTemporaryNamespaceUtf8Count:aliasUtf8(raw),restoredTemporaryNamespaceUtf8Count:0,
      restoredDeclarationIdentityMatchesOriginal:true,byteIdenticalToOriginal:row.candidate_sha256===originalClass.sha256});
  }
  measurements.checks.closures={originalJar:originalRef,originalClassEntries:17432,owners:closures,
    originalAndSelectedEmissionHashes:classEvidence};

  const ns=json(scope+'evidence/h3-types-summary.json');
  const nsAudit=read(scope+'evidence/h3-types-audit.jsonl').toString('utf8').trim().split(/\r?\n/).map(s=>parse(Buffer.from(s,'utf8')));
  eq(nsAudit.length,11,'11 namespace audit rows');
  eq(sha(read(scope+'evidence/h3-types-audit.jsonl')),ns.auditSha256,'namespace audit digest');
  let visits=0, changed=0;
  for(const r of nsAudit) {
    const raw=stages['h3-raw'].metadata.get(r.inputEntry),restored=stages['h3-types'].metadata.get(r.outputEntry);
    eq(r.inputEntry,r.outputEntry,'namespace output identity');
    eq([r.inputSha256,r.outputSha256],[raw.sha256,restored.sha256],'namespace input/output byte bindings');
    eq(r.flagChanges,[],'namespace no flag changes');
    eq(r.inverseForwardCanonicalIdentity,true,'saved namespace inverse-forward identity');
    eq(r.canonicalInputSha256,r.canonicalForwardSha256,'saved namespace inverse-forward digests');
    visits+=r.inverseTypeMapVisits;
    if(raw.sha256!==restored.sha256) changed++;
  }
  eq([visits,changed],[15,11],'namespace visits and reserialization');
  eq([ns.inverseTypeMapVisits,ns.byteChangedClasses],[15,11],'saved namespace totals');
  for(const key of ['methodNamesChanged','flagsChanged','codeOrFramesGrafted','computeFrames',
    'literalStringsChanged','targetClassesLoadedOrExecuted','originalJarRead','originalClassBytesRead']) eq(ns[key],false,'saved namespace limitation '+key);
  eq(classEvidence.filter(r=>r.pipeline==='ordinary'&&r.rawSha256!==r.restoredSha256).length,5,'all ordinary restored bytes differ from selected raw bytes');

  const history=[];
  for(const [stage,match,mismatch] of [['h1-raw',0,0],['h2-raw',4,7],['h2-types',9,2],['h3-raw',5,6],['h3-types',11,0]]) {
    const strict=json(scope+'evidence/'+stage+'-strict-full.json');
    eq([strict.matched,strict.mismatched],[match,mismatch],'preserved history '+stage);
    const receipt=json(scope+'evidence/'+stage+'-strict-result.json');
    history.push({stage,selected:strict.selected,matched:strict.matched,mismatched:strict.mismatched,
      unresolved:strict.unresolved,savedStrictExit:receipt.exitCode,report:ref(scope+'evidence/'+stage+'-strict-full.json')});
  }
  const compilerReceipts=[];
  for(const [h,exit] of [['h1',1],['h2',0],['h3',0]]) {
    const receipt=json(scope+'evidence/'+h+'-compile-result.json');
    eq(receipt.exitCode,exit,'saved compiler exit '+h);
    compilerReceipts.push({hypothesis:h,...receipt});
  }
  eq(json(scope+'evidence/h3-types-result.json').exitCode,0,'saved namespace tool exit');
  const compileCommand=json(scope+'evidence/h3-compile-command.json');
  const sourceInputs=compileCommand.arguments.filter(a=>a.endsWith('.java')).map(p=>path.relative(root,p).replaceAll('\\','/'));
  sameSet(sourceInputs,closures.map(c=>c.compilerInput.path),'actual saved compiler source input closure');
  measurements.checks.structuralEvidence={history,compilerReceipts,h3CompilerCommand:compileCommand,
    rawSelectedOrdinary:5,restoredSelectedAdapted:6,namespaceVisits:visits,
    namespaceReserializedClasses:changed,ordinaryRestoredByteChanges:5,
    qualification:'Saved reports/receipts checked and hash-bound; neither compiler, oracle nor transform replayed. Ordinary rows select raw bytes, never the byte-distinct restored versions.'};

  const auditText=read(review+'AUDIT.md').toString('utf8');
  const jarLine=auditText.split(/\r?\n/).find(l=>l.includes('`lunar-original.jar` independently hashes to'));
  const quoted=jarLine.match(/hashes to `([^`]+)`/)[1];
  if(quoted!==originalRef.sha256) findings.push({id:'REVIEW_PROSE_ORIGINAL_SHA256_TYPO',severity:'documentation',blocking:false,
    path:review+'AUDIT.md',line:21,observed:quoted,observedLength:quoted.length,expected:originalRef.sha256,
    explanation:'Pinned review prose omits one hexadecimal character. The original archive, pins, accepted manifest and strict reports agree on the correct 64-character digest; sealed evidence was not changed.'});
  measurements.historicalTotals={reviewStopsAt:'admissions-014',reviewHistoricalUnion:635,
    reviewHistoricalProjection:646,actualCurrentUnion:663,
    explanation:'The review was pre-admission evidence. Its 635/646 text is historical, superseded by admissions-015 (652) and admissions-016 (663).'};
  measurements.status=findings.length?'QUALIFIED_PASS_WITH_DOCUMENTATION_DISCREPANCY':'QUALIFIED_PASS';
} catch(error) {
  measurements.status='FAIL';
  findings.push({id:'AUDIT_ASSERTION_FAILURE',severity:'error',blocking:true,message:error.message,stack:error.stack});
  process.exitCode=1;
}
measurements.assertions=assertions;
measurements.findings=findings;
measurements.finishedAt=new Date().toISOString();
save('checked-hashes.json',{schema:'task44-current-input-hashes-v1',scope:measurements.scope,
  qualification:'Current file bytes only; not retrospective timing proof.',files:[...hashes.values()].sort((a,b)=>a.path.localeCompare(b.path))});
save('measurements.json',measurements);
console.log(JSON.stringify({status:measurements.status,assertions:measurements.assertions,
  checkedFiles:hashes.size,findings,outputs:['attempt-02/checked-hashes.json','attempt-02/measurements.json']},null,2));
