const c=require('./stages.cjs');const{path,BUILD,EVIDENCE,JDK,ORACLE,abs,json,write,run,compile,walk,zipWrite,fs}=c;
run('bootstrap-strict-tools',`${JDK}/bin/javac.exe`,['--release','17','-proc:none','-g:none','-d',path.join(BUILD,'tools'),abs(ORACLE),abs('decompiled/roundtrip-candidates/resource-render-v6/FactExport.java')],[ORACLE,'decompiled/roundtrip-candidates/resource-render-v6/FactExport.java']);
const tools=zipWrite(path.join(EVIDENCE,'classes/offline-tools.zip'),walk(path.join(BUILD,'tools')).map(p=>[path.relative(path.join(BUILD,'tools'),p).replaceAll('\\','/'),fs.readFileSync(p)]));
write(path.join(EVIDENCE,'offline-tools-archive.json'),tools);
const sel=json(path.join(EVIDENCE,'selection.json')).selected;
compile('trial01',sel,'H1: first javac17 --release17 -g:none ordinary compilation of sixteen entirely new resource/render-support units, unchanged raw source. Test genuine compile-only dependency ABI and complete nested/synthetic closure before considering any bytecode adaptation.',{ordinal:1});
