'use strict';
const t = require('./task07-lib.cjs');
const {fs,path,own,abs,sha,evidence,write,read,zip} = t;
const selection = read(own + '/selected-entries.json');
const survey = read(own + '/evidence/scope-survey.json');
const ledger = read(own + '/evidence/admission-chain.json');
if (selection.owners.length !== 6 || selection.entries.length !== 6) throw Error('Expected six singleton owners');
const jar = zip('lunar-original.jar');
const originalNames = [...jar.entries.keys()].filter(n => n.endsWith('.class'));
const sourceRows = [], closureRows = [];
for (const owner of selection.owners) {
  if (!/^com\/lunarclient\/apollo\/(cooldown|stopwatch)\//.test(owner)) throw Error('Outside scope');
  if (survey.owners.find(r => r.owner === owner)?.disposition !== 'UNATTEMPTED_ELIGIBLE') throw Error('Owner ineligible');
  if (ledger.admitted.some(r => r.owner === owner)) throw Error('Admitted overlap');
  const closure = originalNames.filter(n => n === owner + '.class' || n.startsWith(owner + '$')).sort();
  if (closure.length !== 1 || closure[0] !== owner + '.class') throw Error('Non-singleton owner');
  const readable = 'decompiled/render-complete/readable/' + owner + '.java';
  const raw = 'decompiled/render-complete/raw/' + owner + '.java';
  const readableBytes = fs.readFileSync(abs(readable)), rawBytes = fs.readFileSync(abs(raw));
  if (!readableBytes.equals(rawBytes)) throw Error('Readable/raw differ: ' + owner);
  const candidate = own + '/sources/ordinary/' + owner + '.java';
  const snapshot = own + '/sources/raw/' + owner + '.java';
  write(candidate, readableBytes);
  write(snapshot, rawBytes);
  sourceRows.push({owner, pipeline:'ordinary', readable:evidence(readable), raw:evidence(raw),
    candidate:evidence(candidate), raw_snapshot:evidence(snapshot), raw_readable_candidate_byte_identical:true,
    transformations:[], source_unit_complete:true});
  for (const entry of closure) {
    const b = jar.get(entry), output = own + '/original-closure/' + entry;
    write(output,b);
    closureRows.push({owner,entry,bytes:b.length,sha256:sha(b),major_version:b.readUInt16BE(6),
      extracted:evidence(output),origin:{archive:'lunar-original.jar',archive_sha256:jar.sha256,entry},
      complete_owner_dollar_closure:closure});
  }
}
fs.mkdirSync(abs(own + '/build/empty-sourcepath'), {recursive:true});
fs.mkdirSync(abs(own + '/build/ordinary-jdk21-release8'), {recursive:true});
write(own + '/evidence/source-provenance.json', {schema:'task07-unchanged-cfr-source-provenance-v1',
  sources:sourceRows, source_units:sourceRows.length, pipeline:'ordinary',admission_pending:true});
write(own + '/evidence/original-closure.json', {schema:'task07-original-owner-closure-v1',
  archive:{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256},
  original_class_count:originalNames.length,selected_class_count:closureRows.length,owners:selection.owners,classes:closureRows});
const supplierEntries = ['com/google/protobuf/MessageOrBuilder.class','com/google/protobuf/MessageLiteOrBuilder.class',
  'com/google/protobuf/ByteString.class'];
write(own + '/evidence/compiler-plan.json', {schema:'task07-isolated-compiler-plan-v1',
  compiler:'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe',
  release:'8', flags:['--release','8','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose'],
  classpath:[{path:'lunar-original.jar',bytes:jar.bytes,sha256:jar.sha256}],
  supplier_origins:supplierEntries.map(entry=>({entry,archive:'lunar-original.jar',sha256:sha(jar.get(entry)),bytes:jar.get(entry).length})),
  sourcepath:own+'/build/empty-sourcepath',output:own+'/build/ordinary-jdk21-release8',
  compiler_sources:sourceRows.map(r=>r.candidate),dependencies_counted_as_recovery:0,
  target_classes_loaded_or_executed:false});
console.log(JSON.stringify({sources:sourceRows.length,original_closure_classes:closureRows.length,
  raw_readable_candidate_byte_identical:true,dependencies_counted:0}));
