/* New metadata/source restoration only. No compilation, transformation or launch. */
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto'),zlib=require('zlib');
const ROOT=path.resolve(__dirname,'../../..');
const BUILD=path.resolve(ROOT,'fabric-mod/build/verified-source-bundle-v8-prepare');
const digest=b=>crypto.createHash('sha256').update(b).digest('hex');
function restore(hash,options={}) {
  if(!/^[0-9a-f]{64}$/.test(hash))throw Error('Expected exact SHA-256');
  const map=JSON.parse(fs.readFileSync(path.join(__dirname,'source-payload-map.json'),'utf8'));
  const row=map.objects.find(r=>r.sha256===hash);
  if(!row)throw Error('Unknown preserved source byte object');
  const source=path.resolve(ROOT,row.object);
  if(!source.toLowerCase().startsWith((path.resolve(__dirname,'objects/source')+path.sep).toLowerCase()))throw Error('Source object outside owned boundary');
  const bytes=fs.readFileSync(source);
  if(bytes.length!==row.bytes||digest(bytes)!==hash)throw Error('Preserved source byte drift');
  const destination=path.resolve(BUILD,'source-objects',hash+'.java');
  if(options.checkOnly)return{sha256:hash,bytes:bytes.length,destination,checkedOnly:true};
  fs.mkdirSync(path.dirname(destination),{recursive:true});
  if(fs.existsSync(destination)){
    if(!fs.readFileSync(destination).equals(bytes))throw Error('Refusing to overwrite differing preparation file');
  }else fs.writeFileSync(destination,bytes,{flag:'wx'});
  if(!fs.readFileSync(destination).equals(bytes))throw Error('Preparation readback failure');
  return{sha256:hash,bytes:bytes.length,destination,checkedReadback:true};
}
module.exports={restore,BUILD};
if(require.main===module){
  try{console.log(JSON.stringify(restore(process.argv[2],{checkOnly:process.argv.includes('--check-only')})));}
  catch(e){console.error(e.stack);process.exitCode=1;}
}
