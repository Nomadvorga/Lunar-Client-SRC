'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),cp=require('node:child_process');
const root=path.resolve(__dirname,'../../..');
const owned='decompiled/agent45-wave2/49-migration-audit';
const build='fabric-mod/build/agent45-wave2/49-migration-audit';
const abs=p=>path.isAbsolute(p)?p:path.join(root,p);
const rel=p=>path.relative(root,p).replaceAll('\\','/');
function check(x,m){if(!x)throw Error(m);}
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
function safe(p){const r=rel(abs(p));check(r===owned||r.startsWith(owned+'/')||r===build||r.startsWith(build+'/'),'Unowned output '+r);return abs(p);}
function write(p,b){p=safe(p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b);}
function json(p,x){write(p,JSON.stringify(x,null,2)+'\n');}
const pinPath=owned+'/input-pins.json';
const pinData=fs.existsSync(abs(pinPath))?JSON.parse(fs.readFileSync(abs(pinPath),'utf8')):{schema:'migration-audit-input-pins-v1',started_at_utc:new Date().toISOString(),qualification:'Wave README, main guide and worker result were read for orientation before this pin ledger. Detailed evidence/tool reads and all independent replays follow first pins. Pins prove current-byte preservation, not historical execution timing.',files:[]};
const pins=new Map(pinData.files.map(x=>[x.path,x]));
function input(p,expected){const full=abs(p),b=fs.readFileSync(full),r=rel(full);const current={path:r,bytes:b.length,sha256:sha(b)};const before=pins.get(r);if(before)check(before.sha256===current.sha256&&before.bytes===current.bytes,'Input drift '+r);else{pins.set(r,{...current,first_pinned_at_utc:new Date().toISOString()});pinData.files=[...pins.values()].sort((a,b)=>a.path.localeCompare(b.path));json(pinPath,pinData);}if(expected){if(expected.sha256)check(current.sha256===expected.sha256,'Declared SHA '+r);if(expected.bytes!==undefined)check(current.bytes===expected.bytes,'Declared bytes '+r);}return b;}
const read=p=>input(p).toString('utf8');
const load=p=>JSON.parse(read(p));
function walk(p){const out=[];function visit(dir){for(const e of fs.readdirSync(abs(dir),{withFileTypes:true})){check(!e.isSymbolicLink(),'Symlink '+dir+'/'+e.name);const q=dir+'/'+e.name;if(e.isDirectory())visit(q);else if(e.isFile())out.push(q);}}visit(p);return out.sort();}
function snapshot(p){return walk(p).map(q=>{const b=input(q);return{path:q,bytes:b.length,sha256:sha(b)};});}
function run(name,exe,args,options={}){const base=owned+'/commands/'+name;check(!fs.existsSync(abs(base+'.json')),'Completed command already exists '+name);const started=new Date().toISOString();const r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',timeout:options.timeout||60000,maxBuffer:32*1024*1024,windowsHide:true,env:{...process.env,JAVA_TOOL_OPTIONS:'',JDK_JAVA_OPTIONS:'',CLASSPATH:''}});write(base+'.stdout.txt',r.stdout||'');write(base+'.stderr.txt',r.stderr||'');const receipt={name,executable:exe,args,cwd:root,started_at_utc:started,ended_at_utc:new Date().toISOString(),exit_code:r.status,signal:r.signal,error:r.error?String(r.error):null,stdout:base+'.stdout.txt',stderr:base+'.stderr.txt',environment_overrides:{JAVA_TOOL_OPTIONS:'',JDK_JAVA_OPTIONS:'',CLASSPATH:''}};json(base+'.json',receipt);console.log(JSON.stringify({name,exit:r.status,error:receipt.error}));return receipt;}
module.exports={fs,path,root,owned,build,abs,rel,check,sha,write,json,input,read,load,walk,snapshot,run,pins};
