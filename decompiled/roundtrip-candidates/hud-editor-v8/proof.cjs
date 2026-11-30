// Owned, file-only orchestration. Targets are parsed/disassembled, never defined.
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto'),cp=require('child_process'),zlib=require('zlib');
const root=path.resolve(__dirname,'../../..');
if(path.resolve(process.cwd())!==root)throw Error('Run from repository root');
const own='decompiled/roundtrip-candidates/hud-editor-v8',build='fabric-mod/build/hud-editor-v8-agent4-proof',doc='fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v8.md';
const old='decompiled/roundtrip-candidates/hud-editor-v7';
const archiveTools=require('../hud-editor-v7/tools/proof.cjs'); // Pinned, read-only ZIP and class declaration parser.
const abs=p=>path.isAbsolute(p)?p:path.join(root,p),rel=p=>path.relative(root,abs(p)).replaceAll('\\','/');
const read=p=>fs.readFileSync(abs(p)),sha=b=>crypto.createHash('sha256').update(b).digest('hex'),hash=p=>sha(read(p));
const files=p=>fs.existsSync(abs(p))?fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort():[];
function write(p,b){const target=abs(p);if(![abs(own)+path.sep,abs(build)+path.sep].some(prefix=>target.startsWith(prefix))&&target!==abs(doc))throw Error('Write outside ownership: '+p);fs.mkdirSync(path.dirname(target),{recursive:true});fs.writeFileSync(target,b,{flag:'wx'});}
const json=(p,v)=>write(p,JSON.stringify(v,null,2)+'\n'),load=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const pin=p=>({path:rel(p),resolvedPath:abs(p),sha256:hash(p),bytes:read(p).length});
const java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
const javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe';
const asm=['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
const toolSources=['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames'].map(n=>'fabric-mod/tools/deobfuscation/'+n+'.java').concat('decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java');
const toolcp=abs(build+'/tools')+path.delimiter+asm.map(abs).join(path.delimiter);
const H='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',C=H+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',X=C+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const owner=X+'/HRIIORRRCCIIHRRIOHOHHIHROCIOHI',raw='decompiled/render-complete/raw/'+owner+'.java';
const view='fabric-mod/build/hud-editor-v7-proof/namespace-view/view.jar';
function before(name,paths,role='before-substantive-read-or-use'){json(own+'/evidence/'+name+'.json',{observedAt:new Date().toISOString(),role,rows:[...new Set(paths)].map(p=>({...pin(p),role,observedAt:new Date().toISOString()}))});}
function run(name,exe,args,inputs=[],allowed=[0]){
 const prefix=own+'/evidence/commands/'+name;
 json(prefix+'.command.json',{executable:pin(exe),arguments:args,workingDirectory:root,inputs:[...new Set(inputs)].map(pin),orchestrator:pin(process.argv[1]),library:pin(__filename),node:pin(process.execPath),targetClassLoading:false,expandedArgfiles:[]});
 const started=new Date().toISOString(),r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:128*1024*1024,windowsHide:true});
 write(prefix+'.stdout.txt',r.stdout||'');write(prefix+'.stderr.txt',r.stderr||'');
 json(prefix+'.result.json',{started,finished:new Date().toISOString(),exitCode:r.status,signal:r.signal,error:r.error?String(r.error):null,stdout:pin(prefix+'.stdout.txt'),stderr:pin(prefix+'.stderr.txt')});
 console.log(name+': '+r.status);if(!allowed.includes(r.status))throw Error(name+' unexpected exit '+r.status);return r.status;
}
function zipStage(label,dir){const entries=files(dir).filter(p=>p.endsWith('.class')).map(p=>[p.substring(dir.length+1),read(p)]);const archive=archiveTools.zipWrite(own+'/evidence/class-archives/'+label+'.zip',entries);for(const [entry,b]of entries)if(archiveTools.info(b).owner+'.class'!==entry)throw Error('Archive owner mismatch');return {label,directory:dir,...archive};}
module.exports={fs,path,crypto,cp,zlib,root,own,build,doc,old,abs,rel,read,sha,hash,files,write,json,load,pin,java,javac,javap,asm,toolSources,toolcp,H,C,X,owner,raw,view,before,run,zipStage,zipRead:archiveTools.zipRead,info:archiveTools.info};
