// Owned v9 static recovery orchestration. Target classes are inert byte arrays.
const fs=require('fs'),path=require('path'),crypto=require('crypto'),cp=require('child_process');
const ROOT=path.resolve(__dirname,'../../..'),OWN=__dirname,E=path.join(OWN,'evidence');
const BUILD=path.join(ROOT,'fabric-mod/build/render-resource-v9-agent9');
const JDK='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const ORACLE='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const abs=p=>path.isAbsolute(p)?p:path.join(ROOT,p),rel=p=>path.relative(ROOT,abs(p)).replaceAll('\\','/');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex'),hash=p=>sha(fs.readFileSync(abs(p)));
const write=(p,v)=>{p=abs(p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');};
const json=p=>JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/,''));
const walk=d=>fs.existsSync(abs(d))?fs.readdirSync(abs(d),{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(abs(d),e.name)):[path.join(abs(d),e.name)]).sort():[];
const pinfile=path.join(E,'input-before.json');
let pins=fs.existsSync(pinfile)?json(pinfile):[];
function pin(p,role='external input',timing='before-substantive-consumption',expected){
 const resolved=fs.realpathSync.native(abs(p)),key=resolved.toLowerCase(),b=fs.readFileSync(resolved),h=sha(b);
 if(expected&&expected!==h)throw Error('SHA pin mismatch '+p);
 const prior=pins.find(x=>x.resolved_path.toLowerCase()===key);
 if(prior){if(prior.sha256!==h)throw Error('Protected input changed '+p);return b;}
 pins.push({path:rel(p),resolved_path:resolved,sha256:h,bytes:b.length,observed_utc:new Date().toISOString(),role,timing});return b;
}
function flush(){write(pinfile,pins);}
pin('decompiled/roundtrip-candidates/render-resource-v7/common.cjs','sealed ZIP/header inspector','before-import; already read and shell-pinned 2026-11-30T05:23:47.0434047Z','8e9c637003a4f55b34520d9b7ca7b355d9c3c9c6ba0697441835baca001f2e0b');
const {zipRead,zipWrite,classInfo}=require('../render-resource-v7/common.cjs');
function readJson(p,role,expected){return JSON.parse(pin(p,role,undefined,expected).toString('utf8').replace(/^\uFEFF/,''));}
function run(id,exe,argv,inputs=[],allowed=[0],kind='measurement'){
 const base=path.join(E,'commands',id);if(fs.existsSync(base+'.command.json'))throw Error('No replay '+id);
 pin(exe,'executable','before-child-execution');for(const p of inputs)pin(p,'child input');flush();
 const command={id,kind,executable:exe,executable_sha256:hash(exe),argv,expanded_arguments:argv,working_directory:ROOT,start_utc:new Date().toISOString(),inputs:inputs.map(p=>({path:rel(p),sha256:hash(p)}))};write(base+'.command.json',command);
 const start=process.hrtime.bigint(),r=cp.spawnSync(exe,argv,{cwd:ROOT,encoding:'utf8',maxBuffer:180*1024*1024,windowsHide:true});
 fs.writeFileSync(base+'.stdout.log',r.stdout||'');fs.writeFileSync(base+'.stderr.log',r.stderr||'');
 write(base+'.result.json',{id,kind,exit_code:r.status,signal:r.signal,error:r.error?String(r.error):null,end_utc:new Date().toISOString(),elapsed_ms:Number(process.hrtime.bigint()-start)/1e6,command_sha256:hash(base+'.command.json'),stdout_sha256:hash(base+'.stdout.log'),stderr_sha256:hash(base+'.stderr.log')});
 console.log(id+' exit='+r.status);if(!allowed.includes(r.status))throw Error('Unexpected exit '+r.status+' '+id);return r.status;
}
function stage(id,dir,units,extra={}){
 const rows=walk(dir).map(p=>{const b=fs.readFileSync(p),entry=path.relative(abs(dir),p).replaceAll('\\','/');return{entry,sha256:sha(b),bytes:b.length,info:p.endsWith('.class')?classInfo(b):null};});
 const archive=zipWrite(path.join(E,'classes',id+'.zip'),walk(dir).map(p=>[path.relative(abs(dir),p).replaceAll('\\','/'),fs.readFileSync(p)]));
 const expected=units.flatMap(u=>u.original_closure.map(x=>x.entry));
 const result={id,...extra,archive,files:rows,expected,unexpected:rows.filter(r=>!expected.includes(r.entry)),missing:expected.filter(n=>!rows.some(r=>r.entry===n)),units:units.map(u=>({owner:u.owner,expected:u.original_closure.map(x=>x.entry),emitted:rows.filter(r=>r.entry===u.owner+'.class'||r.entry.startsWith(u.owner+'$'))}))};
 write(path.join(E,id+'-inventory.json'),result);return result;
}
function compare(id,dir,units){
 const out=path.join(E,id+'-strict-full.json');
 const exit=run(id+'-strict',JDK+'/bin/java.exe',['-Xmx768m','-classpath',path.join(BUILD,'tools'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',dir,'--output',out],[ORACLE,'lunar-original.jar',...walk(path.join(BUILD,'tools')),...walk(dir)],[0,1],'strict-oracle');
 const r=json(out);write(path.join(E,id+'-strict-selected.json'),{id,exit_code:exit,report_sha256:hash(out),summary:{policy:r.policy,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved},results:r.results});return r;
}
module.exports={fs,path,ROOT,OWN,E,BUILD,JDK,ORACLE,abs,rel,sha,hash,write,json,walk,pin,flush,readJson,run,zipRead,zipWrite,classInfo,stage,compare};
