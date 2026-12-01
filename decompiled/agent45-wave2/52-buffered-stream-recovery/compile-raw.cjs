'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs');
const cfg=L.load(L.owned+'/config.json');
const name='raw-standard-jdk17';
const source=L.owned+'/sources-raw/'+cfg.owner+'.java';
const output=L.build+'/trials/'+name+'/classes';
const empty=L.build+'/empty-sourcepath';
L.check(!L.fs.existsSync(L.abs(output)),'New compiler destination');
L.fs.mkdirSync(L.safe(output),{recursive:true});
L.fs.mkdirSync(L.safe(empty),{recursive:true});
L.check(L.fs.readdirSync(L.abs(empty)).length===0,'Empty sourcepath');
const sourceBytes=L.input(source),lombokBytes=L.input(cfg.lombok);
const javac=cfg.jdk17+'/bin/javac.exe';
L.input(javac);
const args=['-encoding','UTF-8','-proc:none','-implicit:none','-g:none','--release','17','-sourcepath',L.abs(empty),'-classpath',L.abs(cfg.lombok),'-d',L.abs(output),L.abs(source)];
L.write(L.owned+'/arguments/'+name+'.nul',args.join('\0'));
L.json(L.owned+'/trials/'+name+'-inputs.json',{
  trial:name,source:{path:source,bytes:sourceBytes.length,sha256:L.sha(sourceBytes)},
  compiler:{path:javac,sha256:L.sha(L.input(javac))},release:17,args,
  classpath:[{path:cfg.lombok,bytes:lombokBytes.length,sha256:L.sha(lombokBytes)}],
  sourcepath:empty,sourcepath_empty:true,original_jar_on_compiler_classpath:false,
  annotation_processing:false,implicit_source_compilation:false,
  supplied_original_target_bytes:false,hidden_classpath_exclusions:[],source_stubs:[],
  previous_identical_completed_trial:'No target hit in the pinned Task41 bounded history screen; this is the first Task52 target compilation.'
});
const receipt=L.run('compile-'+name,javac,args);
const emitted=L.walk(output).filter(p=>p.endsWith('.class')).map(p=>{const bytes=L.input(p),parsed=C.parse(bytes);return{path:p,entry:L.path.relative(L.abs(output),L.abs(p)).replaceAll('\\','/'),owner:parsed.this_name,bytes:bytes.length,sha256:L.sha(bytes)};});
const stderr=L.read(receipt.stderr);
const summary={trial:name,receipt:L.owned+'/commands/compile-'+name+'.json',exit:receipt.exit_code,signal:receipt.signal,error:receipt.error,emitted,diagnostics:stderr,compiler_success:receipt.exit_code===0,candidate_available:emitted.length>0,source_repair_applied:false,source_sha256:L.sha(sourceBytes),supplier_credit:0};
L.json(L.owned+'/trials/'+name+'-summary.json',summary);
console.log(JSON.stringify({trial:name,exit:receipt.exit_code,emitted:emitted.length,summary:L.owned+'/trials/'+name+'-summary.json'},null,2));
