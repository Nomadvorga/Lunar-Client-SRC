'use strict';
// Read-only final audit. Never imports or runs a writing controller.
const fs=require('fs'),path=require('path'),crypto=require('crypto');
const ROOT=path.resolve(__dirname,'../../..'),OWN=__dirname;
const abs=p=>path.isAbsolute(p)?p:path.resolve(ROOT,p),rel=p=>path.relative(ROOT,p).replaceAll('\\','/');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const assert=(v,m)=>{if(!v)throw Error(m);};
const read=p=>JSON.parse(fs.readFileSync(path.join(OWN,p),'utf8'));
const files=p=>fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(path.join(p,e.name)):[path.join(p,e.name)]).sort();
try{
 const seal=read('inventory.json'),result=read('result.json'),actual=files(OWN).map(rel).sort(),expected=seal.files.map(r=>r.path).concat(rel(path.join(OWN,'inventory.json'))).sort();
 assert(JSON.stringify(actual)===JSON.stringify(expected),'Task51 complete inventory membership');
 assert(seal.sealedHashes===seal.files.length&&seal.artifactCountIncludingInventory===actual.length,'Task51 inventory counts');
 assert(JSON.stringify(result.changedFiles)===JSON.stringify(actual),'Task51 result changedFiles');
 assert(JSON.stringify(fs.readFileSync(path.join(OWN,'changed-files.txt'),'utf8').trim().split(/\r?\n/))===JSON.stringify(actual),'Task51 text changedFiles');
 for(const r of seal.files){const b=fs.readFileSync(abs(r.path));assert(b.length===r.bytes&&sha(b)===r.sha256,'Task51 artifact hash '+r.path);}
 const pins=read('evidence-input-pins.json').inputs;
 for(const r of pins){const b=fs.readFileSync(abs(r.path));assert(b.length===r.bytes&&sha(b)===r.sha256,'Recorded input hash '+r.path);}
 const protectedTrees=read('evidence/protected-prior-trees.json');
 const p48=JSON.parse(fs.readFileSync(abs(protectedTrees.task48.inventory),'utf8'));
 assert(sha(fs.readFileSync(abs(protectedTrees.task48.inventory)))===protectedTrees.task48.inventorySha256,'Task48 inventory seal');
 const p48actual=p48.roots.flatMap(p=>files(abs(p))).map(rel).sort(),p48expected=p48.files.map(r=>r.path).concat(protectedTrees.task48.inventory).sort();
 assert(JSON.stringify(p48actual)===JSON.stringify(p48expected),'Task48 full membership');
 for(const r of p48.files){const b=fs.readFileSync(abs(r.path));assert(b.length===r.bytes&&sha(b)===r.sha256,'Task48 sealed hash '+r.path);}
 const p18=protectedTrees.task18,seal18=fs.readFileSync(abs(p18.inventory),'utf8'),root18=path.dirname(abs(p18.inventory));
 assert(sha(Buffer.from(seal18))===p18.inventorySha256,'Task18 existing seal');
 const rows18=seal18.trim().split(/\r?\n/).map(l=>{const m=/^([0-9a-f]{64})  (.+)$/.exec(l);assert(m,'Task18 row');return{sha256:m[1],file:path.join(root18,m[2])};});
 assert(JSON.stringify(files(root18).map(rel).sort())===JSON.stringify(rows18.map(r=>rel(r.file)).concat(p18.inventory).sort()),'Task18 full membership');
 for(const r of rows18)assert(sha(fs.readFileSync(r.file))===r.sha256,'Task18 sealed hash');
 assert(result.status==='PINNED_COMPILER_BLOCKER'&&result.recommendation===0&&result.newAdmissions===0,'Terminal recommendation');
 assert(result.baseline.ordinary===336&&result.baseline.adapted===346&&result.baseline.union===682,'Admissions020 baseline');
 assert(files(path.join(OWN,'classes/raw-jdk17')).length===0,'No emitted candidate files');
 assert(!fs.existsSync(abs('fabric-mod/build/agent45-wave2/51-gzip-base64-recovery')),'Optional build root remains absent');
 const commands=read('commands-index.json').commands;
 assert(commands.length===5&&commands.filter(r=>r.label==='raw-jdk17-compiler'&&r.exit===1).length===1,'Actual native outcome');
 for(const c of commands)for(const stream of ['stdout','stderr'])assert(sha(fs.readFileSync(path.join(OWN,c[stream])))===c[stream+'Sha256'],'Command log identity');
 const gates=read('evidence/strict-gates.json');assert(gates.gates.every(r=>r.run===false&&r.compiled===false&&r.exit===null),'No fabricated strict run');
 const inv=fs.readFileSync(path.join(OWN,'inventory.json'));
 console.log(JSON.stringify({status:'INDEPENDENT_FINAL_READBACK_PASS',recommendation:0,artifacts:actual.length,sealedHashes:seal.files.length,recordedInputsUnchanged:pins.length,task18Artifacts:rows18.length+1,task18SealedHashes:rows18.length,task48Artifacts:p48actual.length,task48SealedHashes:p48.files.length,nativeReceipts:commands.length,compilerExit:1,emittedClasses:0,strictGates:'NOT_RUN_COMPILER_FAILED',inventorySha256:sha(inv)}));
}catch(e){console.error(e.stack);process.exitCode=1;}
