const w=require('./proof-lib.cjs');
w.need(!w.fs.existsSync(w.abs(w.own+'/evidence/preservation.json')),'Preservation already finished; no replay');
const archives=[w.archiveDirectory('offline-tools',w.build+'/tools')];
for(const id of ['01','02','03','04-final'])for(const stage of ['raw','inverse/classes','named','pruned']){const p=w.build+'/trial-'+id+'/'+stage;if(w.fs.existsSync(w.abs(p)))archives.push(w.archiveDirectory('trial-'+id+'-'+stage.replace('/classes',''),p));}
const accepted=[];
for(const [label,input] of [['trial-01-inverse',w.build+'/trial-01/inverse/classes'],['trial-03-pruned',w.build+'/trial-03/pruned'],['trial-04-final-pruned',w.build+'/trial-04-final/pruned']])for(const r of w.report(label).results){if(r.status!=='MATCH')continue;w.need(!accepted.some(a=>a.entry===r.entry),'Duplicate accepted member');w.need(w.hash(input+'/'+r.entry)===r.recompiled_sha256,'Report candidate bytes '+r.entry);accepted.push({entry:r.entry,path:input+'/'+r.entry,label});}
w.need(accepted.length===9,'Nine distinct complete passing outputs');archives.push(w.archive('accepted-final',accepted));w.json(w.own+'/evidence/class-archives.json',{schema:'hud-v6-safe-class-archives-v1',archives,dependencyViewClassesCountedAsRecovered:false,originalTargetBytesArchived:false});
const buildEvidence=[];
for(const p of w.files(w.build).filter(p=>!p.endsWith('.class'))){
 if(p.endsWith('/view.jar')){buildEvidence.push({source:w.rec(p),preserved:false,reason:'Compiler-only whole-original dependency view. Reconstructible from unchanged original/config/tool and complete preserved lookup audit; not a recovered source artifact.'});continue;}
 const dest=w.own+'/evidence/stages/'+p.substring(w.build.length+1);
 if(w.read(p).length>1024*1024){buildEvidence.push(w.gzip(p,dest+'.gz'));}else{w.write(dest,w.read(p));buildEvidence.push({source:w.rec(p),preserved:w.rec(dest),byteIdenticalRoundtrip:w.hash(p)===w.hash(dest)});}
}
const reports=[];
for(const p of w.files(w.own+'/evidence').filter(p=>p.endsWith('.strict.json'))){const j=w.load(p),selected={...j};delete selected.original_only;selected.full_report={path:p+'.gz',uncompressedSha256:w.hash(p),uncompressedBytes:w.read(p).length};const dest=p.replace('.strict.json','.selected.json');w.json(dest,selected);w.need(JSON.stringify(w.load(dest).results)===JSON.stringify(j.results),'Selected projection changed');reports.push({...w.gzip(p,p+'.gz'),selected:w.rec(dest),selectedRecords:j.results.length,originalOnlyCount:j.original_only_count});}
// Original full report bytes remain available through the checked gzip. Only
// these exact newly generated redundant owned JSON copies are removed.
for(const r of reports){w.need(w.sha(w.zlib.gunzipSync(w.read(r.preserved.path)))===r.source.sha256,'Full report preserved before removing raw');w.fs.unlinkSync(w.abs(r.source.path));}
w.json(w.own+'/evidence/preservation.json',{schema:'hud-v6-durable-preservation-v1',allWritesOffline:true,classArchives:w.rec(w.own+'/evidence/class-archives.json'),buildEvidence,reports,acceptedUnion:{count:9,measurements:['trial-01-inverse','trial-03-pruned','trial-04-final-pruned'],description:'Disjoint union of authentic saved MATCH records. No aggregate compiler/oracle replay; every failed full scope is independently preserved.'},rawStrictReportsRemovedOnlyAfterVerifiedGzip:true,toolCompilationOrTargetMeasurementPerformed:false});
console.log({archives:archives.length,archivedClassObservations:archives.reduce((s,a)=>s+a.classCount,0),reports:reports.length,buildEvidence:buildEvidence.length,accepted:accepted.length});
