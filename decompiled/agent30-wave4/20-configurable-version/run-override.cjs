'use strict';
const h = require('./lib.cjs');
const {fs,assert,OWN,BUILD,J8,J21,ORIGINAL,VERIFIERS,PREFIX,abs,sha,pin,write,walk,command,json,zipRead} = h;
const owner='com/lunarclient/apollo/configurable/v1/OverrideConfigurableSettingsMessage';
const source=OWN+'/sources/'+owner+'.java';
const supplierRoot=BUILD+'/override-supplier-classes-final2';
assert(!fs.existsSync(abs(supplierRoot)),'Fresh override supplier required');
fs.mkdirSync(abs(supplierRoot),{recursive:true});
const archive=zipRead(ORIGINAL);
const supplierEntries=[...archive.keys()].filter(e=>e.endsWith('.class') && (e.startsWith('com/google/protobuf/') || e.startsWith('com/lunarclient/apollo/configurable/v1/ConfigurableSettings') || e.startsWith('com/lunarclient/apollo/configurable/v1/OverrideConfigurableSettingsMessageOrBuilder') || e.startsWith('com/lunarclient/apollo/configurable/v1/SchemaProto'))).filter(e=>e.slice(0,-6).split('$')[0]!==owner).sort();
for(const e of supplierEntries){assert.notEqual(e.slice(0,-6).split('$')[0],owner,'Selected implementation owner excluded');write(supplierRoot+'/'+e,archive.get(e).read());}
const supplierFiles=walk(supplierRoot).map(p=>({...pin(p),entry:p.slice(supplierRoot.length+1)}));
write(OWN+'/evidence/override-dependency-supplier-final2.json',{schema:'task20-override-genuine-dependency-supplier-v1',supplier_archive:pin(ORIGINAL),classpath:supplierRoot,selected_owner:owner,selected_owner_bytes_excluded:true,files:supplierFiles,dependency_recovery_count:0});
const out=BUILD+'/override-classes-final2';
assert(!fs.existsSync(abs(out)),'Fresh override output required'); fs.mkdirSync(abs(out),{recursive:true});
const empty=BUILD+'/override-empty-sourcepath-final2'; fs.mkdirSync(abs(empty),{recursive:true});
const args=['-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-source','8','-target','8','-bootclasspath',J8+'/jre/lib/rt.jar','-sourcepath',abs(empty),'-classpath',abs(supplierRoot),'-d',abs(out),abs(source)];
command('override-javac-final2',J8+'/bin/javac.exe',args,0,'Compile the complete OverrideConfigurableSettingsMessage owner using only genuine non-selected original dependencies.');
const outputs=walk(out).map(p=>({...pin(p),entry:p.slice(out.length+1)}));
const expected=[owner+'.class',owner+'$1.class',owner+'$Builder.class'].sort();
assert.deepEqual(outputs.map(x=>x.entry).sort(),expected,'Complete override owner closure');
write(OWN+'/evidence/override-emitted.json',{schema:'task20-override-emitted-closure-v1',source:pin(source),output_directory:out,files:outputs,expected_entries:expected,unexpected_entries:[]});
for(const v of VERIFIERS){const report=OWN+'/strict/'+v.label+'-override.json'; command('strict-'+v.label+'-override',J21+'/bin/java.exe',[abs(v.path),'--original',abs(ORIGINAL),'--recompiled',abs(out),'--output',abs(report)],undefined,'Unchanged strict comparison of the complete OverrideConfigurableSettingsMessage owner closure.'); const d=json(report); console.log(JSON.stringify({verifier:v.label,report,summary:Object.fromEntries(Object.entries(d).filter(([k])=>['selected','matched','mismatched','unresolved','selected_scope_matches'].includes(k)))}));}
