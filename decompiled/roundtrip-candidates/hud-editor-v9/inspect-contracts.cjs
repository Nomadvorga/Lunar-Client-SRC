'use strict';
const w=require('./proof.cjs'),rows=w.load(w.own+'/evidence/contract-frontier.json').rows;
const short=w.H.substring(0,w.H.lastIndexOf('/'))+'/';
const wanted=['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class','CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCIROCCCRORRRCOCCOIRIOIROCIICH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OHICCRROROHOORIOHHOIHIHHIRCOHC.class','IHRRIHORRHOCOIOROOCIHROHHCOIRH.class'];
for(const suffix of wanted){const r=rows.find(x=>x.entry===short+suffix);if(!r)throw Error('Missing '+suffix);w.pin(r.source,'candidate-contract-source-before-read');console.log('\nSOURCE '+r.source+'\n'+w.read(r.source).toString('utf8'));}
