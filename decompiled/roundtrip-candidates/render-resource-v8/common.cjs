// Agent9 v8 inert-byte orchestration. Never loads a target class.
const fs=require('fs'),path=require('path'),crypto=require('crypto'),cp=require('child_process');
const ROOT=path.resolve(__dirname,'../../..'),OWN=__dirname,EVIDENCE=path.join(OWN,'evidence');
const BUILD=path.join(ROOT,'fabric-mod/build/render-resource-v8-agent9');
const JDK='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const ORACLE='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
// Read-only ZIP/CRC and class-header inspection routines; not candidate transforms.
const {zipRead,zipWrite,classInfo}=require('../render-resource-v7/common.cjs');
const abs=p=>path.isAbsolute(p)?p:path.join(ROOT,p);
const rel=p=>path.relative(ROOT,abs(p)).replaceAll('\\','/');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const hash=p=>sha(fs.readFileSync(abs(p)));
const json=p=>JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/,''));
const write=(p,v)=>{p=abs(p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');};
const walk=d=>fs.existsSync(abs(d))?fs.readdirSync(abs(d),{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(abs(d),e.name)):[path.join(abs(d),e.name)]).sort():[];
function pin(paths,role='before-consumption'){
 const f=path.join(EVIDENCE,'input-before.json'),rows=json(f);
 for(const p of paths){const resolved=abs(p),key=resolved.toLowerCase().replaceAll('\\','/');const prior=rows.find(r=>abs(r.resolved_path||r.path).toLowerCase().replaceAll('\\','/')===key),h=hash(p);if(prior){if(prior.sha256!==h)throw Error('Protected input changed '+p);}else rows.push({path:rel(p),resolved_path:resolved,sha256:h,length:fs.statSync(resolved).size,observed_utc:new Date().toISOString(),role});}
 write(f,rows);
}
function run(id,exe,args,inputs=[],allowed=[0]){
 const b=path.join(EVIDENCE,id);if(fs.existsSync(b+'-result.json')||fs.existsSync(b+'-command.json'))throw Error('No replay '+id);
 pin([exe,...inputs]);write(b+'-command.json',{id,executable:exe,executable_sha256:hash(exe),argv:args,expanded_arguments:args,working_directory:ROOT,start_utc:new Date().toISOString(),inputs:inputs.map(p=>({path:rel(p),sha256:hash(p)}))});
 const r=cp.spawnSync(exe,args,{cwd:ROOT,encoding:'utf8',maxBuffer:100*1024*1024,windowsHide:true});
 fs.writeFileSync(b+'-stdout.log',r.stdout||'');fs.writeFileSync(b+'-stderr.log',r.stderr||'');
 write(b+'-result.json',{id,exit_code:r.status,signal:r.signal,error:r.error?String(r.error):null,end_utc:new Date().toISOString(),command_sha256:hash(b+'-command.json'),stdout_sha256:hash(b+'-stdout.log'),stderr_sha256:hash(b+'-stderr.log')});
 console.log(id+' exit='+r.status);if(!allowed.includes(r.status))throw Error('Unexpected exit '+r.status+' '+id);return r.status;
}
function stage(id,dir,units,details={}){
 const files=walk(dir).filter(p=>p.endsWith('.class'));
 const rows=files.map(p=>{const b=fs.readFileSync(p),info=classInfo(b),entry=path.relative(abs(dir),p).replaceAll('\\','/');if(info.owner+'.class'!==entry)throw Error('Owner '+entry);return{entry,sha256:sha(b),bytes:b.length,...info};});
 const expected=units.flatMap(u=>u.original_closure.map(r=>r.entry));
 const a=zipWrite(path.join(EVIDENCE,'classes',id+'.zip'),files.map(p=>[path.relative(abs(dir),p).replaceAll('\\','/'),fs.readFileSync(p)]));
 const result={id,...details,classes:rows,archive:a,closures:units.map(u=>({owner:u.owner,expected:u.original_closure,emitted:rows.filter(r=>r.entry===u.owner+'.class'||r.entry.startsWith(u.owner+'$')),missing:u.original_closure.filter(r=>!rows.some(x=>x.entry===r.entry))})),unexpected:rows.filter(r=>!expected.includes(r.entry))};
 write(path.join(EVIDENCE,id+'-inventory.json'),result);if(result.unexpected.length)throw Error('Unexpected output');return result;
}
function compare(id,dir,units){
 const files=walk(dir).filter(p=>p.endsWith('.class')),output=path.join(EVIDENCE,id+'-strict-full.json');
 run(id+'-strict',JDK+'/bin/java.exe',['-Xmx768m','-classpath',path.join(BUILD,'tools'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',dir,'--output',output],['lunar-original.jar',ORACLE,...walk(path.join(BUILD,'tools')),...files],[0,1]);
 if(files.length)run(id+'-facts',JDK+'/bin/java.exe',['-Xmx768m','-classpath',path.join(BUILD,'tools'),'FactExport',abs('lunar-original.jar'),dir,path.join(EVIDENCE,id+'-all-facts.json')],['lunar-original.jar',ORACLE,'decompiled/roundtrip-candidates/resource-render-v6/FactExport.java',...walk(path.join(BUILD,'tools')),...files]);
 const report=json(output),results=report.results||report.classes||[];
 write(path.join(EVIDENCE,id+'-selected.json'),{id,strict_report:rel(output),strict_sha256:hash(output),summary:report.summary,units:units.map(u=>({owner:u.owner,expected:u.original_closure,results:results.filter(r=>r.entry===u.owner+'.class'||r.entry.startsWith(u.owner+'$')),missing:u.original_closure.filter(r=>!results.some(x=>x.entry===r.entry))}))});
 return report;
}
module.exports={fs,path,ROOT,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,sha,hash,json,write,walk,pin,run,zipRead,zipWrite,classInfo,stage,compare};
