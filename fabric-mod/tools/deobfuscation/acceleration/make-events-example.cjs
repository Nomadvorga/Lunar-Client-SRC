'use strict';
// Registers a new metadata-only planning input. It does not replay any saved job.
const fs=require('node:fs');
const path=require('node:path');
const {digest}=require('./plan.cjs');
const own='decompiled/roundtrip-candidates/events-payload-v8/';
const output='fabric-mod/build/deobfuscation/acceleration/events-v8-input-01';
if(fs.existsSync(output))throw Error('Refuse to overwrite an existing example registration');
const pins={};
for(const [role,name]of Object.entries({
  compilation_inputs:'evidence/03-inputs.json',compilation:'evidence/03-compilation.json',
  classification_report:'evidence/03-frames-strict-full.json',graph_report:'evidence/03-types-strict-full.json',
  graph_snapshots:'evidence/03-types-bytecode.json',previous_subset:'subset-04-registration.json',
})) {
  const file=own+name,bytes=fs.readFileSync(file);
  pins[role]={path:file,sha256:digest(bytes)};
}
const manifest={schema:'source-recovery-plan-input-v1',label:'sealed-events-v8-failed-subset-review',
  original_jar_sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',evidence:pins};
const bytes=Buffer.from(JSON.stringify(manifest,null,2)+'\n');
fs.mkdirSync(path.dirname(output),{recursive:true});fs.mkdirSync(output);
const file=output+'/manifest.json';fs.writeFileSync(file,bytes,{flag:'wx'});
if(!fs.readFileSync(file).equals(bytes))throw Error('Example registration readback differs');
console.log(JSON.stringify({manifest:file,sha256:digest(bytes),compiler_or_oracle_executed:false,new_accepted_classes:0}));
