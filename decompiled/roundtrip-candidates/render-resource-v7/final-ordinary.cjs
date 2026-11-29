const c=require('./stages.cjs');const{path,BUILD,EVIDENCE,abs,json,compile}=c;
const sel=json(path.join(EVIDENCE,'selection.json')).selected;
const raw=json(path.join(EVIDENCE,'trial02-raw-strict-full.json'));
const provenance=json(path.join(EVIDENCE,'namespace-source-provenance.json'));
const selected=sel.filter(u=>u.original_closure.every(e=>raw.results.some(r=>r.entry===e.entry&&r.status==='MATCH')));
if(selected.length!==9||selected.some(u=>provenance.source_units.find(r=>r.owner===u.owner).namespace_identifier_changes.length))throw Error('Final ordinary complete-source criteria');
compile('final-ordinary',selected,'Permitted final passing subset: nine complete units already raw-MATCH in successful H2 compilation. Compile byte-identical original raw source copies, same audited namespace dependency view; apply no candidate transformation.',{final:true,ordinal:4,compilerOriginal:path.join(BUILD,'namespace-view/view.jar')});
