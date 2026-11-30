'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto');
const scope=__dirname,root=path.resolve(scope,'../../..');
const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
const json=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const suffix=process.argv[2]||'';if(!['','-v2'].includes(suffix))throw Error('Unknown bridge stage');
const config=json(path.join(scope,'namespace-config'+suffix+'.json'));
const selection=json(path.join(scope,'evidence/selection.json'));
const owners=fs.readFileSync(path.join(scope,'class-identities'+suffix+'.txt'),'utf8').trim().split(/\r?\n/).map(s=>s.slice(0,-6));
const known=new Map();for(const o of owners){known.set(o.replaceAll('/','.'),o);known.set(o.replaceAll('/','.').replaceAll('$','.'),o);}
const aliases=new Map(config.aliases.map(a=>[a.original,a.temporary]));
function transform(text,knownTypes=known,mapping=aliases){
 const edits=[];
 const result=text.replace(/\/\/[^\r\n]*|\/\*[\s\S]*?\*\/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)+/g,(token,offset)=>{
  if(token.startsWith('//')||token.startsWith('/*')||token.startsWith('"')||token.startsWith("'"))return token;
  const line=text.slice(text.lastIndexOf('\n',offset)+1,offset);if(/^\s*package\s+$/.test(line))return token;
  let prefix=token,owner;while(prefix){owner=knownTypes.get(prefix);if(owner)break;const dot=prefix.lastIndexOf('.');if(dot<0)break;prefix=prefix.slice(0,dot);}
  if(!owner||!mapping.has(owner))return token;
  const changed=mapping.get(owner).replaceAll('/','.').replaceAll('$','.')+token.slice(prefix.length);
  edits.push({offset,oldText:token,newText:changed,owner,alias:mapping.get(owner)});return changed;
 });
 let restored=result;let delta=edits.reduce((n,e)=>n+e.newText.length-e.oldText.length,0);
 for(let i=edits.length-1;i>=0;i--){const e=edits[i];delta-=e.newText.length-e.oldText.length;const p=e.offset+delta;if(restored.slice(p,p+e.newText.length)!==e.newText)throw Error('Bridge reverse span');restored=restored.slice(0,p)+e.oldText+restored.slice(p+e.newText.length);}
 if(restored!==text)throw Error('Bridge failed exact inverse');return {result,edits,exactInverse:true};
}
const controls=[];
const kt=new Map([['a.B','a/B'],['a.B.C','a/B/C']]),mp=new Map([['a/B','r/B']]);
for(const [label,s,want]of [['longer-package-type','a.B.C value;','a.B.C value;'],['actual-type','a.B value;','r.B value;'],['literal-comment','"a.B"; // a.B\n/* a.B */','"a.B"; // a.B\n/* a.B */'],['package','package a.B;','package a.B;'],['static-member','a.B.VALUE','r.B.VALUE']]){const r=transform(s,kt,mp);if(r.result!==want)throw Error(label);controls.push({label,passed:true});}
const rows=[];
for(const u of selection.selected){
 const source=path.join(root,u.candidate),b=fs.readFileSync(source);if(hash(b)!==u.candidateSha256)throw Error('Input source pin');
 const text=b.toString('utf8');if(!Buffer.from(text,'utf8').equals(b))throw Error('Non-exact UTF8');const t=transform(text);
 const rel='compiler-input'+suffix+'/'+u.owner+'.java',dest=path.join(scope,rel);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,t.result,{flag:'wx'});
 rows.push({owner:u.owner,source:u.candidate,sourceSha256:hash(b),compilerInput:path.relative(root,dest).replaceAll('\\','/'),compilerInputSha256:hash(Buffer.from(t.result)),edits:t.edits,exactInverse:t.exactInverse});
}
fs.writeFileSync(path.join(scope,'evidence/source-bridge'+suffix+'.json'),JSON.stringify({kind:'Native Java identifier namespace bridge only; comments, literals and package declarations preserved; exact reverse-span reconstruction',controls,rows},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({sourceUnits:rows.length,changedUnits:rows.filter(r=>r.edits.length).length,identifierEdits:rows.reduce((n,r)=>n+r.edits.length,0),allExactInverse:true,controlsPassed:controls.length}));
