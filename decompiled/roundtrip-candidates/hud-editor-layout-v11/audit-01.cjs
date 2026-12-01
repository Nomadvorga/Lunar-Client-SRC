'use strict';
const w=require('./proof.cjs'),targets=[
 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH',
 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
 'com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR',
 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO'
];
const argsBase=['-J-Xmx256m','-v','-p','-c','-s','-classpath',w.abs('lunar-original.jar')];w.pin('lunar-original.jar','pinned-genuine-bytecode-descriptor-source');
for(let i=0;i<targets.length;i++)w.run('audit-01-javap-'+String(i+1).padStart(2,'0'),w.javap,[...argsBase,targets[i]],['lunar-original.jar']);
w.json(w.own+'/evidence/audit-01-targets.json',{capturedUtc:new Date().toISOString(),jarSha256:w.hash('lunar-original.jar'),targets,invocations:targets.map((target,i)=>({label:'audit-01-javap-'+String(i+1).padStart(2,'0'),target,exit:w.load(w.own+'/evidence/commands/audit-01-javap-'+String(i+1).padStart(2,'0')+'.result.json').exit}))});
console.log(JSON.stringify({targets:targets.length,exits:targets.map((_,i)=>w.load(w.own+'/evidence/commands/audit-01-javap-'+String(i+1).padStart(2,'0')+'.result.json').exit)}));
