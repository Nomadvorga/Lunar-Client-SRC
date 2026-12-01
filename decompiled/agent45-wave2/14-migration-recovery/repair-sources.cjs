'use strict';
const {fs,path,own,targets,pin,save,write} = require('./lib.cjs');
const repairs = [
  {slot:24,old:'        if (!(jsonObject = jsonObject.getAsJsonObject("options")).has("barColor")) {',replacement:'        jsonObject = jsonObject.getAsJsonObject("options");\n        if (!jsonObject.has("barColor")) {',evidence:'javap-original-24.stdout.txt PCs 18-31: getAsJsonObject, astore_3, aload_3; no dup'},
  {slot:25,old:'        JsonObject jsonObject2;\n',replacement:'',evidence:'Remove forward declaration; introduce the local at its single store below'},
  {slot:25,old:'        JsonObject jsonObject3 = jsonObject2 = jsonObject.has("options") ? jsonObject.getAsJsonObject("options") : null;',replacement:'        JsonObject jsonObject2 = jsonObject.has("options") ? jsonObject.getAsJsonObject("options") : null;',evidence:'javap-original-25.stdout.txt PCs 8-34: one astore 4; max_locals 13, no duplicate alias'}
];
const applied=[];
for(const t of targets){
  const raw=path.join(own,'sources-raw',t.owner+'.java');
  const dest=path.join(own,'sources-repaired',t.owner+'.java');
  let text=fs.readFileSync(raw,'utf8');
  for(const r of repairs.filter(r=>r.slot===t.slot)){
    if(text.split(r.old).length!==2) throw Error('Source repair not unique');
    text=text.replace(r.old,r.replacement);applied.push(r);
  }
  write(dest,text);
}
save(path.join(own,'evidence/source-repairs.json'),{status:'BYTECODE_GROUNDED_MINIMAL_CFR_REPAIRS',applied,sources:targets.map(t=>({slot:t.slot,raw:pin(path.join(own,'sources-raw',t.owner+'.java')),repaired:pin(path.join(own,'sources-repaired',t.owner+'.java'))})),identitiesChanged:false,bodiesInvented:false});
console.log('Wrote two isolated original-name repaired source files.');
