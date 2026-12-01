'use strict';
const t = require('./task18-lib.cjs');
const {fs,own,build,abs,sha,evidence,write,zip,read} = t;
const selection = read(own+'/selected-entries.json');
const survey = read(own+'/evidence/scope-survey.json');
const ledger = read(own+'/evidence/admission-chain.json');
if (selection.owners.length !== 4 || selection.entries.length !== 4) throw Error('Task18 expected four singleton owners');
const jar = zip('lunar-original.jar');
const originalNames = [...jar.entries.keys()].filter(n=>n.endsWith('.class')).sort();
const sourceRows=[], closureRows=[];
for (const owner of selection.owners) {
  if (!/^com\/lunarclient\/apollo\/modsetting\/v1\/.*OrBuilder$/.test(owner)) throw Error('Outside selected scope: '+owner);
  const row = survey.owners.find(r=>r.owner===owner); if (!row || row.disposition!=='UNATTEMPTED_ELIGIBLE') throw Error('Owner not eligible: '+owner);
  if (ledger.admitted.some(r=>r.owner===owner)) throw Error('Admitted overlap: '+owner);
  const closure = originalNames.filter(n=>n===owner+'.class'||n.startsWith(owner+'$')).sort();
  if (closure.length!==1 || closure[0]!==owner+'.class') throw Error('Non-singleton closure: '+owner);
  const rel=owner.replace('com/lunarclient/apollo/','');
  const raw='decompiled/render-complete/raw/com/lunarclient/apollo/'+rel+'.java';
  const readable='decompiled/render-complete/readable/com/lunarclient/apollo/'+rel+'.java';
  const rawBytes=fs.readFileSync(abs(raw)), readableBytes=fs.readFileSync(abs(readable));
  if(!rawBytes.equals(readableBytes)) throw Error('Raw/readable differ: '+owner);
  const candidate=own+'/sources/ordinary/'+rel+'.java', snapshot=own+'/sources/raw/'+rel+'.java';
  write(candidate,rawBytes); write(snapshot,rawBytes);
  sourceRows.push({owner,pipeline:'ordinary',raw:evidence(raw),readable:evidence(readable),candidate:evidence(candidate),raw_snapshot:evidence(snapshot),raw_readable_candidate_byte_identical:true,transformations:[],source_unit_complete:true});
  for(const entry of closure){const out=own+'/original-closure/'+entry;write(out,jar.get(entry));closureRows.push({owner,entry,bytes:jar.get(entry).length,sha256:sha(jar.get(entry)),major_version:jar.get(entry).readUInt16BE(6),extracted:evidence(out),origin:{archive:'lunar-original.jar',archive_sha256:jar.sha256,entry},complete_owner_dollar_closure:closure});}
}
fs.mkdirSync(abs(build+'/classes'),{recursive:true});fs.mkdirSync(abs(build+'/empty-sourcepath'),{recursive:true});fs.mkdirSync(abs(build+'/logs'),{recursive:true});
const sourceArgs=sourceRows.map(r=>abs(r.candidate.path)).join('\n')+'\n';write(own+'/evidence/javac.args',sourceArgs);
write(own+'/evidence/source-provenance.json',{schema:'task18-unchanged-cfr-source-provenance-v1',sources:sourceRows,source_units:sourceRows.length,pipeline:'ordinary',admission_pending:true});
write(own+'/evidence/original-closure.json',{schema:'task18-original-owner-closure-v1',archive:{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256},original_class_count:originalNames.length,selected_class_count:closureRows.length,owners:selection.owners,classes:closureRows});
const suppliers=['com/google/protobuf/MessageOrBuilder.class','com/google/protobuf/ByteString.class'];
write(own+'/evidence/compiler-plan.json',{schema:'task18-isolated-compiler-plan-v1',compiler:'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe',release:'8',flags:['-source','8','-target','8','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose','-sourcepath',build+'/empty-sourcepath','-classpath','lunar-original.jar','-d',build+'/classes'],classpath:[{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256}],supplier_origins:suppliers.map(entry=>({entry,archive:'lunar-original.jar',sha256:sha(jar.get(entry)),bytes:jar.get(entry).length})),sourcepath:build+'/empty-sourcepath',output:build+'/classes',compiler_sources:sourceRows.map(r=>r.candidate.path),dependencies_counted_as_recovery:0,target_classes_loaded_or_executed:false});
console.log(JSON.stringify({sources:sourceRows.length,original_closure_classes:closureRows.length,raw_readable_candidate_byte_identical:true,dependencies_counted:0}));
