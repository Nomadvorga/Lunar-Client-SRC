'use strict';
const h = require('./lib.cjs');
const {fs,assert,OWN,BUILD,J8,J21,ORIGINAL,VERIFIERS,PREFIX,SMALL,abs,json,pin,write,walk,command} = h;
const before = json(OWN+'/evidence/protected-before.json');
for (const p of before.files) assert.deepEqual(pin(p.path),p,'Protected input drift');
for (const dep of json(OWN+'/evidence/dependencies-before.json').dependencies) assert.deepEqual(pin(dep.path),{path:dep.path,bytes:dep.bytes,sha256:dep.sha256});
write(OWN+'/evidence/isolated-inputs-before.json',{recorded_utc:new Date().toISOString(),files:[pin(OWN+'/run-isolated.cjs'),pin(OWN+'/lib.cjs'),pin(OWN+'/evidence/dependencies-before.json')],
  selected_sources:SMALL.map(o=>pin(OWN+'/sources/'+o+'.java')),supplier_class_count:json(OWN+'/evidence/dependencies-before.json').dependencies.length});
const out=BUILD+'/isolated-classes';
assert(!fs.existsSync(abs(out)),'Fresh compiler output required');
fs.mkdirSync(abs(out),{recursive:true});
const empty=BUILD+'/isolated-empty-sourcepath';
fs.mkdirSync(abs(empty),{recursive:true});
const args=['-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-source','8','-target','8','-bootclasspath',J8+'/jre/lib/rt.jar','-sourcepath',abs(empty),'-classpath',abs(BUILD+'/supplier-classes'),'-d',abs(out),...SMALL.map(o=>abs(OWN+'/sources/'+o+'.java'))];
command('jdk8-version',J8+'/bin/javac.exe',['-version'],0,'Record the actual compiler version.');
command('jdk21-version',J21+'/bin/java.exe',['-version'],0,'Record the actual verifier runtime version.');
command('isolated-javac',J8+'/bin/javac.exe',args,0,'Compile three unchanged small source owners with no selected originals on the classpath.');
const outputs=walk(out).map(p=>({...pin(p),entry:p.slice(out.length+1)}));
assert.deepEqual(outputs.map(p=>p.entry).sort(),SMALL.map(o=>o+'.class').sort(),'Complete emitted singleton closure');
write(OWN+'/evidence/isolated-emitted.json',{schema:'task20-complete-emitted-closure-v1',output_directory:out,files:outputs,source_count:3,unexpected_entries:[],byte_adaptations:0});
for(const v of VERIFIERS){
  assert.equal(pin(v.path).sha256,v.sha256);
  const report=OWN+'/strict/'+v.label+'-raw.json';
  const r=command('strict-'+v.label+'-raw',J21+'/bin/java.exe',[abs(v.path),'--original',abs(ORIGINAL),'--recompiled',abs(out),'--output',abs(report)],undefined,'Unchanged strict comparison of the complete emitted closure; never loads target classes.');
  console.log(JSON.stringify({verifier:v.label,exit:r.exit,report,summary:Object.fromEntries(Object.entries(json(report)).filter(([k])=>['selected','matched','mismatched','unresolved','selected_scope_matches'].includes(k)))}));
}
