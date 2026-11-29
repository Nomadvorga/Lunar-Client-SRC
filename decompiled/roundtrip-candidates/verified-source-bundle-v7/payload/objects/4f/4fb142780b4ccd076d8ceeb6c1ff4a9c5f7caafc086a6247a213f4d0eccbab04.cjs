'use strict';
const h=require('./proof.cjs');const {fs,path,ROOT,OWN,BUILD,hash,sha,write,rel,json,zipWrite,walk,command,zlib}=h;
const trial=process.argv[2];if(!trial||!/^experiment-[123]$/.test(trial))throw Error('Explicit trial ID required');
const ev=path.join(OWN,'evidence/trials',trial),out=path.join(BUILD,trial);if(fs.existsSync(ev)||fs.existsSync(out))throw Error('Never replay or overwrite');
const selection=json(path.join(OWN,'selection.json')).sources;
let sources=selection.map(s=>s.source);if(trial!=='experiment-1')sources=json(path.join(OWN,'evidence',trial+'-selection.json')).sources;
fs.mkdirSync(out,{recursive:true});fs.mkdirSync(ev,{recursive:true});
const snapshot=sources.map(s=>{const p=path.join(OWN,'sources',s),dest=path.join(ev,'sources',s);write(dest,fs.readFileSync(p));return {source:s,sha256:hash(p),snapshot:rel(dest)};});write(path.join(ev,'source-snapshots.json'),snapshot);
const classes=path.join(out,'classes'),empty=path.join(out,'empty-sourcepath');fs.mkdirSync(classes);fs.mkdirSync(empty);
const args=['-J-Xmx768m','-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',empty,'-classpath',[path.join(ROOT,'lunar-original.jar'),path.join(ROOT,'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar')].join(';'),'-d',classes,...sources.map(s=>path.join(OWN,'sources',s))];
write(path.join(ev,'compiler.args'),args.map(v=>'"'+v.replaceAll('\\','/')+'"').join('\n')+'\n');
const compiler=command('compiler',h.JAVAC,args,ev);
const emitted=new Map(walk(classes).filter(p=>p.endsWith('.class')).map(p=>[path.relative(classes,p).replaceAll('\\','/'),fs.readFileSync(p)]));
zipWrite(path.join(ev,'emitted-classes.zip'),emitted);
let verifier=null,report=null;if(emitted.size){verifier=command('strict',h.JAVA,['-Xmx768m','-cp',path.join(OWN,'tools/unchanged-precompiled-tools.jar'),'RecoveredClassVerifier','--original',path.join(ROOT,'lunar-original.jar'),'--recompiled',classes,'--output',path.join(out,'strict.full.json')],ev);if(fs.existsSync(path.join(out,'strict.full.json'))){const raw=fs.readFileSync(path.join(out,'strict.full.json'));report=JSON.parse(raw);write(path.join(ev,'strict.full.json.gz'),zlib.gzipSync(raw));const {original_only,...compact}=report;write(path.join(ev,'strict.compact.json'),{...compact,original_only_count:original_only.length});}}
const expected=selection.filter(s=>sources.includes(s.source));const closures=expected.map(s=>{const stem=s.source.slice(0,-5),actual=[...emitted.keys()].filter(n=>n===stem+'.class'||n.startsWith(stem+'$'));const originals=s.classes.map(c=>c.entry);return {source:s.source,expected:originals,emitted:actual,missing:originals.filter(n=>!actual.includes(n)),extra:actual.filter(n=>!originals.includes(n)),results:report?.results.filter(r=>actual.includes(r.entry))??[],completeMatch:originals.length===actual.length&&originals.every(n=>actual.includes(n)&&report?.results.some(r=>r.entry===n&&r.status==='MATCH'))};});
if(emitted.size)command('candidate-javap',h.JAVAP,['-classpath',classes,'-p','-c','-s','-verbose',...[...emitted.keys()].map(e=>e.slice(0,-6).replaceAll('/','.'))],ev);
const receipt={schema:'apollo-contracts-v6-manual-trial',trial,compiler,verifier,sources:snapshot,emitted:[...emitted].map(([entry,b])=>({entry,sha256:sha(b),bytes:b.length})),closures,strict:report?{selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,original_missing:report.original_missing,selected_scope_matches:report.selected_scope_matches,fullReportSha256:hash(path.join(out,'strict.full.json'))}:null};
write(path.join(ev,'trial.json'),receipt);console.log(JSON.stringify(receipt,null,2));
