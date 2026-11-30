const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,hash,json,write,walk,pin,run,zipRead,zipWrite,stage,compare}=c;
function compile(id,units,description,final=false){
 const root=path.join(BUILD,id),classes=path.join(root,'classes'),sources=path.join(root,'sources'),empty=path.join(BUILD,'empty-sourcepath');if(fs.existsSync(root))throw Error('Existing trial');fs.mkdirSync(classes,{recursive:true});fs.mkdirSync(empty,{recursive:true});
 const snapshots=units.map(u=>{const src=path.join(sources,u.owner+'.java');fs.mkdirSync(path.dirname(src),{recursive:true});fs.copyFileSync(abs(u.source),src);return{owner:u.owner,source:rel(src),sha256:hash(src)};});
 const dependencies=json(path.join(EVIDENCE,'dependency-inputs.json')),namespace=path.join(BUILD,'namespace-view/view.jar');
 const spec={id,description,kind:final?'optional newly registered complete passing ordinary subset':'new target compiler hypothesis',units:units.map(u=>u.owner),source_snapshots:snapshots,compiler:rel(JDK+'/bin/javac.exe'),flags:['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8'],original:hash('lunar-original.jar'),namespace:{path:rel(namespace),sha256:hash(namespace)},dependencies:{path:dependencies.view,sha256:dependencies.sha256},target_loading:false};
 write(path.join(EVIDENCE,id+'-spec.json'),spec);
 const argv=[...spec.flags,'-sourcepath',empty,'-classpath',namespace+path.delimiter+abs(dependencies.view),'-d',classes,...snapshots.map(s=>abs(s.source))];
 const exit=run(id+'-compile',JDK+'/bin/javac.exe',argv,[namespace,dependencies.view,...snapshots.map(s=>s.source),path.join(EVIDENCE,id+'-spec.json')],[0,1]);
 const inv=stage(id+'-raw',classes,units,{compiler_exit:exit,source_spec:rel(path.join(EVIDENCE,id+'-spec.json'))});
 const report=compare(id+'-raw',classes,units);
 const sourceArchive=zipWrite(path.join(EVIDENCE,'sources',id+'-compiler-inputs.zip'),snapshots.map(s=>[s.owner+'.java',fs.readFileSync(abs(s.source))]));
 write(path.join(EVIDENCE,id+'-outcome.json'),{id,exit_code:exit,full_scope_success:exit===0,units:units.length,expected_classes:units.flatMap(u=>u.original_closure).length,emitted_classes:inv.classes.length,strict_summary:report.summary,source_archive:sourceArchive});
 return{exit,classes,units,report};
}
if(require.main===module){const selection=json(path.join(EVIDENCE,'selection.json')).selected,bridges=json(path.join(EVIDENCE,'namespace-source-provenance.json')).units;const units=selection.map(u=>({...u,source:bridges.find(b=>b.owner===u.owner).compiler_input}));compile('h1',units,'Unchanged selected raw semantics through explicit original-to-namespace source spelling bridge and genuine exact-entry dependencies');}
module.exports={...c,compile};
