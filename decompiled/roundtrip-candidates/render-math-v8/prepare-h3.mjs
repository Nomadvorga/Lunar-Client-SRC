import fs from 'node:fs';
import {S,B,E,JDK,readj,json,write,hash,now} from './workbench.mjs';
if(fs.existsSync(E+'/h3-spec.json'))throw Error('H3 already registered');
const selection=readj(S+'/selection.json'),first=selection.units.filter(x=>x.hypothesis==='h1'),repairs=[],units=[];
for(const u of first){
  const p=S+'/sources/h3/'+u.owner+'.java',old=fs.readFileSync(u.source.path,'utf8');
  const text=old.replaceAll('(Object[])ArrayUtils.toObject','ArrayUtils.toObject');
  write(p,text);
  const a=old.split(/\r?\n/),b=text.split(/\r?\n/);if(a.length!==b.length)throw Error('Unexpected line count change');
  const changes=[];for(let i=0;i<a.length;i++)if(a[i]!==b[i])changes.push({line:i+1,before:a[i],after:b[i]});
  repairs.push({owner:u.owner,before:u.source,after:{path:p,sha256:hash(p)},changes,justification:changes.length?'Original javap has ArrayUtils.toObject then iconst then Validate.validIndex; H1 javac adds CHECKCAST java/lang/Object[] at instruction ordinal 2. Remove the explicit widening cast in native Java source; do not modify any emitted bytes.':'Independently recompiled byte-identical carry of the H1 matrix interface; H1 whole strict scope failed.',bytecodeEvidence:{original:E+'/original-selected-javap.stdout.log',originalSha256:hash(E+'/original-selected-javap.stdout.log'),candidate:E+'/h1-candidate-javap.stdout.log',candidateSha256:hash(E+'/h1-candidate-javap.stdout.log'),strictReport:E+'/h1-strict.json',strictReportSha256:hash(E+'/h1-strict.json')}});
  units.push({...u,hypothesis:'h3',source:{path:p,sha256:hash(p)},compilerInput:{path:p,sha256:hash(p)},sourceToCompilerBridge:{kind:'native Java identity',sourceEqualsCompilerInput:true,aliases:[],selectedTypeAliasEverUsed:false},sourceRepair:changes.length?'Remove CFR explicit Object[] widening cast(s); complete native Java source retained':'byte-identical independently recompiled H1 carry',priorSnapshot:u.source});
}
selection.units.push(...units);json(S+'/selection.json',selection);json(E+'/h3-source-repairs.json',repairs);
const view=S+'/dependencies/exact-math-declarations.jar',args=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',B+'/empty-sourcepath','-classpath',view,'-d',B+'/h3/classes',...units.map(x=>x.compilerInput.path)];
write(E+'/h3-javac.args',args.map(x=>'"'+x.replaceAll('\\','/')+'"').join('\n')+'\n');
json(E+'/h3-spec.json',{hypothesis:'h3',registeredBeforeCompilationUtc:now(),compiler:JDK+'/bin/javac.exe',args,actualArgfile:E+'/h3-javac.args',argfileSha256:hash(E+'/h3-javac.args'),sourceUnits:units.map(x=>x.source),selectedClosures:units.flatMap(x=>x.originalClosure.map(y=>y.entry)),targetClassesLoaded:false,dependencies:[{path:view,sha256:hash(view)}]});
fs.appendFileSync(S+'/HYPOTHESES.md','\nH3 (registered after the saved H1/H2 observations, before H3 javac): remove exactly the three CFR-generated explicit Object[] casts on ArrayUtils.toObject calls in the two H1 vector utility units. Original javap proves there is no checkcast instruction; javac can infer the unchanged generic Validate descriptor without the casts. Preserve primitive-array casts and all other source text. Independently recompile the unchanged matrix interface in this complete three-unit scope. Expected ordinary classification; no aliases, adaptation or candidate bytecode transforms. H2 bone/IK mismatches remain bounded failures and are not retried.\n');
console.log(JSON.stringify({registered:'h3',sourceUnits:units.length,changedSourceLines:repairs.reduce((n,r)=>n+r.changes.length,0),independentlyRecompiledCarries:repairs.filter(x=>!x.changes.length).length}));
