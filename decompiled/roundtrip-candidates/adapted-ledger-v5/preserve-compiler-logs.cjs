// Preserve saved compiler context. Never starts any compiler, oracle or process.
'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto');
const own='decompiled/roundtrip-candidates/adapted-ledger-v5';
const read=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const selection=read(own+'/baseline-selection.json'),catalog=read(own+'/baseline-trust-catalog.json');
const roots={
 'previous-1':'fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36/f3-v2',
 'previous-3':'fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator',
 'hud-1':'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final',
 'hud-2':'decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final',
 'events-debug':'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/debug-concrete-local',
 config:'fabric-mod/build/deobfuscation/roundtrip-agent-config-v4/trial-03-adapted/coordinator'
};
const rows=[];
fs.mkdirSync(own+'/compiler-context',{recursive:true});
for(const scope of selection.scopes){
 const origins=catalog.source_origins.filter(r=>r.saved===scope.compilation.command.path);
 if(origins.length!==1)throw Error('ambiguous original compiler record '+scope.id);
 const origin=origins[0];if(sha(fs.readFileSync(origin.source))!==origin.sha256)throw Error('compiler source record drift');
 const dir=roots[scope.id]||path.dirname(origin.source).replaceAll('\\','/');
 const files=roots[scope.id]?['compile.log','compiler.args','compiler-worker.args','javac-version.log'].filter(f=>fs.existsSync(dir+'/'+f)):
  ['stdout','stderr'].map(s=>path.basename(origin.source).replace('-command.json','-'+s+'.log'));
 const input=read(scope.compilation.inputs.path);const records=input[scope.compilation.sources_pointer.slice(1)];
 for(const r of records){if(r.path.endsWith('.args')){const p=path.isAbsolute(r.path)?path.relative(process.cwd(),r.path).replaceAll('\\','/'):r.path;const b=fs.readFileSync(p);if(sha(b)!==r.sha256)throw Error('compiler args drift');if(path.dirname(p).replaceAll('\\','/')===dir&&!files.includes(path.basename(p)))files.push(path.basename(p));}}
 const saved=[];
 for(const file of files){const source=dir+'/'+file,b=fs.readFileSync(source),text=b.toString('utf8');if(/[A-Za-z]:\\Users\\[^\\]+/.test(text))throw Error('Do not duplicate historical account paths');const dest=own+'/compiler-context/'+scope.id+'-'+file;fs.writeFileSync(dest,b,{flag:'wx'});saved.push({source,preserved:dest,sha256:sha(b),bytes:b.length});}
 rows.push({scope:scope.id,compiler_record:scope.compilation.command,compiler_record_origin:origin.source,saved_context:saved});
}
fs.writeFileSync(own+'/compiler-context/index.json',JSON.stringify({schema:'adapted-ledger-v5-saved-compiler-context',new_compiler_invocations:0,disclosure:'Exact supplementary saved compiler logs/arguments. These do not add proof or alter the separately authorized ledger selection. Original compiler records and their recorded input SHA values remain in the trusted selection.',scopes:rows},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({saved_scopes:rows.length,saved_files:rows.reduce((n,r)=>n+r.saved_context.length,0),compiler_invocations:0}));
