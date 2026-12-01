const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const root = path.resolve(__dirname, '../../..');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const base = owner.slice(owner.lastIndexOf('/') + 1);
const packagePath = owner.slice(0, owner.lastIndexOf('/'));
const raw = fs.readFileSync(path.join(__dirname, 'evidence/navigation-raw.java.txt'));
const hypotheses = [];
function put(relative, bytes) {
  const dest = path.join(__dirname, relative);
  fs.mkdirSync(path.dirname(dest), {recursive:true});
  fs.writeFileSync(dest, bytes, {flag:'wx'});
  return { path: path.relative(root,dest).replaceAll('\\','/'), sha256:sha(bytes), bytes:Buffer.byteLength(bytes) };
}
function replaceOnce(s, old, value) {
  if (s.split(old).length !== 2) throw Error('Expected unique source span: ' + old);
  return s.replace(old, value);
}
const h0 = put('sources/h0-native/' + owner + '.java', raw);
hypotheses.push({ hypothesis:'h0-native', source:h0, changes:[], expectedOriginalOwner:owner });
let s = raw.toString('utf8');
s = replaceOnce(s, '(T cCIHRCIHIIRIRCCRORROORHRRRICCC) ->', 'cCIHRCIHIIRIRCCRORROORHRRRICCC ->');
s = replaceOnce(s, '(Parent cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) ->', 'cIOOHHCHIIHOOIIRRIIHHRCOICOIOC ->');
const h1 = put('sources/h1-native/' + owner + '.java', s);
hypotheses.push({ hypothesis:'h1-native', source:h1, changes:[
  {description:'Infer event lambda parameter instead of undeclared CFR T.', originalMethod:'OOOIOHCCCRHHIIRHHIORRIOIRORICO', originalDescriptor:'(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V', bytecodeOffsets:'0-66', disassemblyLines:'835-887'},
  {description:'Infer UI child-builder lambda parameter instead of undeclared CFR Parent.', originalMethod:'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', originalDescriptor:'(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V', bytecodeOffsets:'0-16', disassemblyLines:'816-833'}
], expectedOriginalOwner:owner, classOrMemberRenames:0 });
let h2text = replaceOnce(s, 'public class ' + base + '\n', 'public class Task06Hitbox\n');
h2text = replaceOnce(h2text, 'public ' + base + '() {', 'public Task06Hitbox() {');
h2text = h2text.replaceAll(base + '.this.', 'Task06Hitbox.this.');
const h2 = put('sources/h2-compiler-namespace/' + packagePath + '/Task06Hitbox.java', h2text);
const suffixes = ['', '$' + base, '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'];
hypotheses.push({ hypothesis:'h2-compiler-namespace', source:h2, changes:['Retain both H1 lambda erasure repairs.','Use temporary outer source spelling Task06Hitbox to expose dependency diagnostics beyond the illegal enclosed class with the same simple name. Inner names, class structure and every explicit member name/body retained.'], originalToTemporary:suffixes.map(suffix=>({original:owner+suffix, temporary:packagePath+'/Task06Hitbox'+suffix})), restorationStatus:'Not performed; conditional on complete successful compilation. No temporary class is eligible for native-identity admission.', limitation:'This is a compiler namespace hypothesis, not an ordinary recovered-source claim. A complete candidate would require the existing namespace adapter and native-name strict gate.' });
const dependencies = [
  ['decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar', 'lombok-1.18.30.jar'],
  ['decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar', 'guava-33.3.1-jre.jar']
].map(([donor,name])=>{const b=fs.readFileSync(path.join(root,donor));return {donor,donorSha256:sha(b),copy:put('dependencies/'+name,b)};});
put('evidence/source-hypotheses.json', JSON.stringify({schema:'task06-source-hypotheses-v1', rawSourceSha256:sha(raw), hypotheses, dependencies, preservedCompleteClosure:suffixes.map(suffix=>owner+suffix+'.class'), sourceMethodBodiesInvented:false, clientExecuted:false},null,2)+'\n');
console.log(JSON.stringify({sources:hypotheses.length, dependencies:dependencies.length}));
