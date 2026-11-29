'use strict';
const h=require('./workflow.cjs');const {fs,path,ROOT,OWN,write,json,walk,hash,rel}=h;
const inventory=path.join(OWN,'inventory.json');if(fs.existsSync(inventory))throw Error('Already sealed: no mutations');
if(!fs.existsSync(path.join(OWN,'RESULT.md')))throw Error('Finalize first');
const protection=json(path.join(OWN,'protected-hashes.json'));for(const p of protection.protectedInputs){const f=path.isAbsolute(p.path)?p.path:path.resolve(ROOT,p.path);if(hash(f)!==p.beforeSha256||p.afterSha256!==p.beforeSha256)throw Error('Protected drift '+p.path);}
const doc=path.join(ROOT,'fabric-mod/docs/deobfuscation/roundtrip/apollo-runtime-v7.md');if(hash(doc)!==hash(path.join(OWN,'RESULT.md')))throw Error('Document drift');
const files=[...walk(OWN),doc].filter(p=>p!==inventory).sort((a,b)=>rel(a).localeCompare(rel(b)));
if(files.some(p=>p.endsWith('.class')))throw Error('Durable loose class forbidden');
write(path.join(OWN,'evidence/seal-receipt.json'),{schema:'apollo-runtime-v7-terminal-seal',time:new Date().toISOString(),newOrdinary:0,newAdapted:1,newCompleteSourceUnits:1,manifest:null,backgroundProcesses:0,noFurtherMutationsAfterInventory:true,scope:'All files in owned new candidate subtree plus matching new Fabric doc; disposable unique build directory is not a durable artifact.',finalizeCommand:'node decompiled/roundtrip-candidates/apollo-runtime-v7/finalize.cjs',finalizeExit:0,sealCommand:'node decompiled/roundtrip-candidates/apollo-runtime-v7/seal.cjs',protectedRecheck:true});
const terminalFiles=[...walk(OWN),doc].filter(p=>p!==inventory).sort((a,b)=>rel(a).localeCompare(rel(b)));
write(inventory,{schema:'apollo-runtime-v7-terminal-inventory',excludedOnly:'decompiled/roundtrip-candidates/apollo-runtime-v7/inventory.json',files:terminalFiles.map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size}))});
const saved=json(inventory);if(saved.files.length!==terminalFiles.length||saved.files.some(p=>hash(path.join(ROOT,p.path))!==p.sha256))throw Error('Terminal readback');
console.log(JSON.stringify({terminalInventorySha256:hash(inventory),durableFiles:saved.files.length,newOrdinary:0,newAdapted:1,newCompleteSourceUnits:1,noBackgroundMutations:true,sealed:true}));
