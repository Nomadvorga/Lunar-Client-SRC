import {own,pin,read,sha,write,now} from './evidence-lib.mjs';
for(const n of ['prepare-h3.mjs','evidence-lib.mjs'])pin(own+'/'+n,'H3 registration driver source');
const oldBytes=pin(own+'/evidence/hypotheses.json','bounded previous material hypothesis registration');
const hypotheses=JSON.parse(oldBytes);if(hypotheses.h3)throw Error('H3 already registered');
write('evidence/hypotheses-h1-h2.json',oldBytes);
const h2=hypotheses.h2;const before=read(h2.source,'H2 complete authored source before distinct H3 repair');
const dis=read(own+'/evidence/original-selected-javap.stdout.txt','original full bytecode assignment-order witness');
const failed=JSON.parse(read(own+'/evidence/h2-frames-strict.json','retained H2 strict failures selecting material H3 edits')).results.filter(x=>x.status==='MISMATCH');
if(failed.length!==8)throw Error('Unexpected H2 failed scope');
const witnesses=failed.map(x=>{const part=dis.split(/(?=^Classfile )/m).find(s=>s.split('\n')[0].includes(x.entry));if(!part)throw Error('No original witness');return {entry:x.entry,originalSha256:x.original_sha256,priorCandidateSha256:x.recompiled_sha256,differences:x.differences,originalMethods:part.split(/(?=^  (?:public|protected|private))/m).filter(m=>m.includes('CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(float')||m.includes('OICHOCHRCHHIOORCOHIOROOROHOIOO(double')).map(m=>m.split('\n').filter(l=>/^  (public|protected)|^\s+\d+:/.test(l)).join('\n'))};});
let source=before;const patches=[];
function replace(oldText,newText,expected,reason){const count=source.split(oldText).length-1;if(count!==expected)throw Error('Source patch cardinality '+count+' expected '+expected+' '+oldText);source=source.split(oldText).join(newText);patches.push({oldText,newText,count,reason});}
for(const [v,one,two]of [['f','1.0f','2.0f'],['d','1.0','2.0']]){
 replace('            return ('+v+' -= '+one+') * '+v+' * ', '            '+v+' -= '+one+';\n            return '+v+' * '+v+' * ',2,'Original anonymous $3 and named HRIIORRR... store subtraction before return expression; preserve multiplication grouping.');
 replace('            return '+(v==='f'?'(float)':'')+'Math.sqrt('+one+' - ('+v+' -= '+one+') * '+v+');','            '+v+' -= '+one+';\n            return '+(v==='f'?'(float)':'')+'Math.sqrt('+one+' - '+v+' * '+v+');',1,'Original anonymous $13 stores subtraction before loading sqrt operands.');
 for(const comparison of ['<=','<'])replace('            if (('+v+' *= '+two+') '+comparison+' '+one+') {','            '+v+' *= '+two+';\n            if ('+v+' '+comparison+' '+one+') {',comparison==='<='?2:1,'Original anonymous $14/$17 and named CIOIIIIR... store doubling and reload before comparison, without DUP.');
 const oldSqrt='            return ('+(v==='f'?'(float)':'')+'Math.sqrt('+one+' - ('+v+' -= '+two+') * '+v+') + '+one+') * '+(v==='f'?'0.5f':'0.5')+';';
 replace(oldSqrt,'            '+v+' -= '+two+';\n'+oldSqrt.replace('('+v+' -= '+two+')',v),1,'Original anonymous $14 stores branch subtraction before sqrt operands.');
 const oldBack='            return (('+v+' -= '+two+') * '+v+' * ';
 replace(oldBack,'            '+v+' -= '+two+';\n            return ('+v+' * '+v+' * ',1,'Original anonymous $17 stores second-branch subtraction before polynomial.');
 replace('            return ('+v+' -= '+two+') * '+v+' * ','            '+v+' -= '+two+';\n            return '+v+' * '+v+' * ',1,'Original named CIOIIIIR... stores second-branch subtraction before polynomial.');
 const oldPoly='            return '+one+' + '+(v==='f'?'2.70158f':'2.70158')+' * (('+v+' -= '+one+') * '+v+' * '+v+') + '+(v==='f'?'1.70158f':'1.70158')+' * ('+v+' * '+v+');';
 replace(oldPoly,'            '+v+' -= '+one+';\n'+oldPoly.replace('('+v+' -= '+one+')',v),1,'Original anonymous $16 stores subtraction before loading constants and polynomial operands.');
 const token='(('+v+' *= '+two+') - '+one+')';
 const lines=source.split('\n');let count=0;for(let i=0;i<lines.length;i++)if(lines[i].includes(token)){const oldText=lines[i],indent=oldText.match(/^ */)[0],newText=indent+v+' *= '+two+';\n'+oldText.replace(token,'('+v+' - '+one+')');lines[i]=newText;patches.push({oldText,newText,count:1,reason:'Original named CIOOHHCH... doubles parameter at branch entry before pow base/exponent field loads.'});count++;}if(count!==2)throw Error('Expected two elastic assignment sites');source=lines.join('\n');
}
const path=own+'/sources/h3/'+h2.owner+'.java';write(path,source);
const oldInput=read(h2.compilerInput,'H2 compiler-input identifier bridge');
const tempName='RenderMathV9Interpolation';const actual=source.replaceAll(h2.owner.split('/').at(-1),tempName);const inputPath=own+'/compiler-input/h3/'+h2.owner.slice(0,h2.owner.lastIndexOf('/')+1)+tempName+'.java';write(inputPath,actual);
write('evidence/h3-source-repairs.json',{registeredAt:now(),material:'Separate original-witnessed stores from expressions in sixteen float/double methods of eight failed nested classes. No arithmetic operands reordered or constants changed.',previousSourceSha256:sha(Buffer.from(before)),sourceSha256:sha(Buffer.from(source)),previousCompilerInputSha256:sha(Buffer.from(oldInput)),compilerInputSha256:sha(Buffer.from(actual)),patches:patches.filter(p=>p.count),witnesses,unchangedClassClosure:32,sourceToCompilerBridge:'Same H2 bijective temporary outer/nested identifier mapping; no new mapping.',h2FailuresRetained:true});
write('evidence/h3-namespace-config.json',read(own+'/evidence/h2-namespace-config.json','unchanged full 32-class namespace bijection'));
hypotheses.h3={owner:h2.owner,source:path,compilerInput:inputPath,classpath:h2.classpath,material:'Original-witnessed standalone parameter stores replace embedded assignments across exactly eight H2 failing nested classes; full 32-class owner rebuilt.'};
hypotheses.budget.registered=3;hypotheses.budget.optionalSubset=false;hypotheses.finalHypothesisRegisteredAt=now();write('evidence/hypotheses.json',hypotheses);
console.log(JSON.stringify({registered:3,sourceSha256:sha(Buffer.from(source)),changedSites:patches.reduce((n,p)=>n+p.count,0),witnessedClasses:witnesses.length,completeScope:32}));
