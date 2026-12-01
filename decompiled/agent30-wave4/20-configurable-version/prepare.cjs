'use strict';
const h = require('./lib.cjs');
const {fs,path,assert,ROOT,OWN,BUILD,J8,J21,ORIGINAL,ORIGINAL_SHA,VERIFIERS,PREFIX,SMALL,sha,abs,rel,read,json,pin,write,walk,zipRead} = h;
const beforeTime = new Date().toISOString();
const sourceNames = ['ConfigurableSettings','ConfigurableSettingsOrBuilder','OverrideConfigurableSettingsMessage','OverrideConfigurableSettingsMessageOrBuilder','SchemaProto'];
const inputs = [ORIGINAL, OWN+'/lib.cjs', OWN+'/prepare.cjs', 'decompiled/agent30-wave4/README.md', 'decompiled/agent30-wave4/tasks.json',
  'fabric-mod/docs/deobfuscation/README.md', 'fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs', 'fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs',
  ...VERIFIERS.map(v => v.path), process.execPath,
  ...['bin/javac.exe','bin/java.exe','bin/java.dll','bin/server/jvm.dll','bin/zip.dll','bin/verify.dll','lib/tools.jar','jre/lib/rt.jar','release'].map(p => J8+'/'+p),
  ...['bin/java.exe','bin/java.dll','bin/server/jvm.dll','bin/zip.dll','lib/modules','release'].map(p => J21+'/'+p),
  ...sourceNames.flatMap(n => ['decompiled/render-complete/raw/'+PREFIX+n+'.java','decompiled/render-complete/readable/'+PREFIX+n+'.java',OWN+'/sources/'+PREFIX+n+'.java']),
  ...['ApolloVersion','ApolloVersionManager'].flatMap(n => ['raw','readable'].map(d => 'decompiled/render-complete/'+d+'/com/lunarclient/apollo/version/'+n+'.java'))];
// JDK8 places VM components under jre/bin; record the actual supplier paths.
const actualInputs = inputs.map(p => fs.existsSync(abs(p)) ? p : p.startsWith(J8+'/bin/') ? p.replace(J8+'/bin/',J8+'/jre/bin/') : p);
const pins = [...new Set(actualInputs)].map(pin);
assert.equal(pins.find(p=>p.path===ORIGINAL).sha256, ORIGINAL_SHA);
for (const v of VERIFIERS) assert.equal(pin(v.path).sha256, v.sha256);
for (const n of sourceNames) {
  assert.deepEqual(read(OWN+'/sources/'+PREFIX+n+'.java'), read('decompiled/render-complete/raw/'+PREFIX+n+'.java'));
}
write(OWN+'/evidence/protected-before.json', {schema:'task20-protected-before-isolated-replay-v1', recorded_utc:beforeTime, files:pins,
  timing_qualification:'Pins precede the isolated replay and strict verifier processes. Two preliminary javac probes already occurred; their saved receipts are retained separately and are not represented as prospectively pinned.',
  toolchain:{compiler:J8,compiler_standard_library:J8+'/jre/lib/rt.jar',verifier_runtime:J21,node:process.version},
  no_target_execution:true});
const archive = zipRead(ORIGINAL);
const allScope = [...archive.keys()].filter(e=>e.endsWith('.class') && /^com\/lunarclient\/apollo\/(configurable|version)\//.test(e)).sort();
assert.equal(allScope.length,16);
const ownerOf = e => e.slice(0,-6).split('$')[0];
const scopeOwners = [...new Set(allScope.map(ownerOf))].sort();
assert.equal(scopeOwners.length,7);
const closures = scopeOwners.map(owner=>({owner,entries:allScope.filter(e=>ownerOf(e)===owner).map(entry=>{
  const b=archive.get(entry).read();
  const dest=OWN+'/original-scope/'+entry;
  write(dest,b);
  return {entry,bytes:b.length,sha256:sha(b),retained:dest,origin:ORIGINAL,origin_sha256:ORIGINAL_SHA};
})}));
write(OWN+'/evidence/original-scope.json',{archive:pin(ORIGINAL),class_entries:[...archive.keys()].filter(e=>e.endsWith('.class')).length,source_owners:7,classes:16,closures});
// Preserve the genuine protobuf supplier and just the message owner needed by the interfaces.
const supplied = [...archive.keys()].filter(e=>e.endsWith('.class') && (e.startsWith('com/google/protobuf/') || ownerOf(e)===PREFIX+'ConfigurableSettings')).sort();
assert(supplied.length>7);
const deps = supplied.map(entry=>{
  assert(!SMALL.includes(ownerOf(entry)),'Selected owner on compiler classpath');
  const b=archive.get(entry).read(), dest=BUILD+'/supplier-classes/'+entry;
  write(dest,b);
  return {entry,path:dest,bytes:b.length,sha256:sha(b),supplier_archive:ORIGINAL,supplier_archive_sha256:ORIGINAL_SHA,supplier_entry:entry,role:'compiler-only-original-dependency',recovery_count:0};
});
const depManifest={schema:'task20-genuine-dependency-supplier-v1',created_utc:new Date().toISOString(),supplier:pin(ORIGINAL),classpath:BUILD+'/supplier-classes',
  selection:'All original com/google/protobuf/*.class entries, recursively, plus the complete original ConfigurableSettings owner-dollar closure used only for interface signatures.',
  selected_implementation_bytes_excluded:true,selected_owner_overlap:[],dependencies:deps,dependency_recovery_count:0,classes_loaded_or_executed:false};
write(OWN+'/evidence/dependencies-before.json',depManifest);
const prelim = walk(OWN+'/receipts').map(pin);
write(OWN+'/evidence/preliminary-probes.json',{schema:'task20-preliminary-probe-record-v1',recorded_utc:new Date().toISOString(),files:prelim,
  qualification:'The earlier all-five and three-small probes used lunar-original.jar directly on the compile classpath. Sources were explicit, sourcepath empty, -proc:none -implicit:none. The all-five probe emitted no classes; the three-small probe emitted exactly three singleton classes. These retained probes are not used to establish isolated supplier provenance; a fresh replay uses the extracted supplier with selected originals excluded.',
  all_five_emitted:walk(BUILD+'/classes').map(pin),three_small_emitted:walk(BUILD+'/classes-small').map(pin)});
console.log(JSON.stringify({status:'PREPARED',scope_owners:scopeOwners.length,scope_classes:allScope.length,supplier_classes:deps.length,pinned_inputs:pins.length},null,2));
