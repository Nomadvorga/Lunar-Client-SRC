const c=require('./adapt.cjs');
const units=c.json(c.path.join(c.EVIDENCE,'selection.json')).selected;
const result=c.prune('h1-ready',c.path.join(c.BUILD,'h1-captured'),units,c.path.join(c.EVIDENCE,'h1-captured-all-facts.json'));
console.log(JSON.stringify({setup_recovery_only:true,exit:result.exit,units:result.selected.length,result:result.result?{matched:result.result.matched,mismatched:result.result.mismatched,unresolved:result.result.unresolved}:null}));
