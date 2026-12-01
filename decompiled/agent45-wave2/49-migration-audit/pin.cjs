'use strict';
const L=require('./lib.cjs');
const trees=['decompiled/agent45-wave2/14-migration-recovery','fabric-mod/build/agent45-wave2/14-migration-recovery'];
const snapshots=trees.map(path=>({path,files:L.snapshot(path)}));
const files=['lunar-original.jar','decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md',
'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',
'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java',
'decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java'];
for(const p of files)L.input(p);
const v9=L.load('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
L.input(v9.baseline.path,v9.baseline);
for(const c of v9.contributions)L.input(c.path,c);
for(let n=1;n<=18;n++){
 const a=L.load('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-'+String(n).padStart(3,'0')+'.json');
 L.input(a.previous.path,a.previous);L.input(a.contribution.path,a.contribution);
}
L.json(L.owned+'/preserved-trees-before.json',{schema:'migration-audit-preserved-trees-v1',snapshots});
console.log(JSON.stringify({status:'PINNED',files:L.pins.size,preserved_tree_files:snapshots.map(x=>({path:x.path,count:x.files.length}))},null,2));
