'use strict';
const h = require('./lib.cjs');
const {fs,assert,OWN,BUILD,J8,J21,ORIGINAL,VERIFIERS,PREFIX,SMALL,abs,pin,write,walk,command,json} = h;
const source = OWN+'/sources/'+PREFIX+'ConfigurableSettingsOrBuilder.java';
const text = fs.readFileSync(abs(source),'utf8');
assert(text.includes('    @Deprecated\n    public Map<String, Value> getProperties();'));
const adapted = OWN+'/adapted-sources/'+PREFIX+'ConfigurableSettingsOrBuilder.java';
write(adapted,text.replace('    @Deprecated\n    public Map<String, Value> getProperties();','    public Map<String, Value> getProperties();'));
const out=BUILD+'/adapted-classes';
assert(!fs.existsSync(abs(out)),'Fresh adapted compiler output required');
fs.mkdirSync(abs(out),{recursive:true});
const empty=BUILD+'/adapted-empty-sourcepath';
fs.mkdirSync(abs(empty),{recursive:true});
const args=['-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-source','8','-target','8','-bootclasspath',J8+'/jre/lib/rt.jar','-sourcepath',abs(empty),'-classpath',abs(BUILD+'/supplier-classes'),'-d',abs(out),abs(adapted)];
command('adapted-javac',J8+'/bin/javac.exe',args,0,'Compile one task-owned adapted source variant removing only the source-level Deprecated annotation that strict comparison identified as original-absent.');
const outputs=walk(out).map(p=>({...pin(p),entry:p.slice(out.length+1)}));
assert.deepEqual(outputs.map(x=>x.entry),[PREFIX+'ConfigurableSettingsOrBuilder.class']);
write(OWN+'/evidence/adapted-emitted.json',{schema:'task20-adapted-emitted-closure-v1',adaptation:'Remove @Deprecated from getProperties declaration only; no byte substitution or metadata editing.',source:pin(adapted),raw_source:pin(source),output_directory:out,files:outputs,complete_owner_closure:true});
for(const v of VERIFIERS){
  const report=OWN+'/strict/'+v.label+'-adapted.json';
  command('strict-'+v.label+'-adapted',J21+'/bin/java.exe',[abs(v.path),'--original',abs(ORIGINAL),'--recompiled',abs(out),'--output',abs(report)],undefined,'Unchanged strict comparison of the adapted complete singleton closure.');
  console.log(JSON.stringify({verifier:v.label,report,summary:Object.fromEntries(Object.entries(json(report)).filter(([k])=>['selected','matched','mismatched','unresolved','selected_scope_matches'].includes(k)))}));
}
