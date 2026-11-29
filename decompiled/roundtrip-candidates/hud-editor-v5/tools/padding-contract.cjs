const w=require('./workflow.cjs');
const {fs,own,build,C,abs,read,hash,record,write,json,load,run,java,javac,javap,strict,facts}=w;
const owner=C+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const source='decompiled/render-complete/raw/'+owner+'.java';
const ordinary=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json');
const adapted=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json');
if(JSON.stringify({ordinary:ordinary.structurally_matched_entries_any_batch,adapted}).includes(owner+'.class'))throw Error('Previously accepted contract');
const snapshot=own+'/ordinary-sources/'+owner+'.java';write(snapshot,read(source));
json(own+'/evidence/padding-contract-input.json',{source:record(source),snapshot:record(snapshot),owner,classification:'ordinary',sourceChanged:false,namespaceViewUsed:false,postbuildTransformation:false,baselineOverlap:false});
const out=build+'/trial-03-padding-contract';if(fs.existsSync(abs(out)))throw Error('Refuse trial replay');
fs.mkdirSync(abs(out+'/classes'),{recursive:true});fs.mkdirSync(abs(out+'/empty-sourcepath'));fs.mkdirSync(abs(out+'/empty-classpath'));
run('padding-contract-original-javap',javap,['-v','-p','-c','-s','-classpath',abs('lunar-original.jar'),owner.replaceAll('/','.')],['lunar-original.jar']);
const code=run('trial-03-padding-contract-compile',javac,['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(out+'/empty-sourcepath'),'-classpath',abs(out+'/empty-classpath'),'-d',abs(out+'/classes'),abs(snapshot)],[source,snapshot],[0,1]);
json(own+'/evidence/padding-contract-compiler.json',{compileExit:code,source:record(snapshot),namespaceViewUsed:false,originalJarOnCompileClasspath:false});
if(w.files(out+'/classes').length){strict('trial-03-padding-contract',out+'/classes');facts('trial-03-padding-contract',out+'/classes');}
