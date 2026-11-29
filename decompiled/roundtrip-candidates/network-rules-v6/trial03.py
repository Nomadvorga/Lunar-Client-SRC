"""Last bounded target experiment: source-level explicit socket cleanup ordering."""
from work import ROOT, HERE, EVIDENCE, save, sha, rel, run
from trial01 import JAVA, JAVAC, SOURCES, LOMBOK, archive, compare

def main():
    build=ROOT/'fabric-mod/build/network-rules-v6-trial-03'
    source_root=HERE/'sources-trial-03'
    if build.exists() or source_root.exists():
        raise ValueError('Refuse replay')
    save(EVIDENCE/'trial-03-hypothesis.json',{
        'experiment':3,'target_compiler_experiment':True,
        'material_hypothesis':'The only remaining trial-02 adapted failure is the socket helper. Original bytecode assigns ServerSocket to slot 0 before the int result in slot 1 and places the normal close after the catch/suppression block. CFR try-with-resources printed result scope too early, and javac lowers a normal try-with-resources body with a different layout. An explicit nested try/catch with addSuppressed and the normal close after it should recover the original instruction/exception-table layout without inserting original code or frame bytes.',
        'source_change':'Only OROOHIIIOOCRRHRROHIOHCOHOCHCRH: allocate socket, declare int result, nested catch(Throwable) closes and attaches suppressed close failure, rethrow primary; normal close then return result. IOException fallback and the other method stay unchanged.',
        'remaining_sources_unchanged':True,'selected_source_units':SOURCES,
        'prior_report':rel(EVIDENCE/'trial-02-pruned-strict-selected.json'),
        'prior_report_sha256':sha(EVIDENCE/'trial-02-pruned-strict-selected.json'),
        'remaining_target_experiments_after_this':0})
    sources=[]
    for owner in SOURCES:
        text=(HERE/'sources-trial-02'/(owner+'.java')).read_text(encoding='utf-8')
        if owner.endswith('/OICHOCHRCHHIOORCOHIOROOROHOIOO'):
            old='''            int n;
            try (ServerSocket serverSocket = new ServerSocket(0);){
                n = serverSocket.getLocalPort();
            }
            return n;'''
            new='''            ServerSocket serverSocket = new ServerSocket(0);
            int n;
            try {
                n = serverSocket.getLocalPort();
            }
            catch (Throwable primary) {
                try {
                    serverSocket.close();
                }
                catch (Throwable suppressed) {
                    primary.addSuppressed(suppressed);
                }
                throw primary;
            }
            serverSocket.close();
            return n;'''
            if text.count(old)!=1:
                raise ValueError('Socket source hypothesis target drift')
            text=text.replace(old,new)
        dest=source_root/(owner+'.java')
        dest.parent.mkdir(parents=True,exist_ok=True)
        dest.write_text(text,encoding='utf-8',newline='\n')
        sources.append(dest)
    classes=build/'classes'
    classes.mkdir(parents=True)
    empty=build/'empty-sourcepath'
    empty.mkdir()
    command=[str(JAVAC),'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8',
             '-sourcepath',str(empty),'-classpath',str(ROOT/'lunar-original.jar')+';'+str(LOMBOK),
             '-d',str(classes)]+[str(p) for p in sources]
    save(EVIDENCE/'trial-03-inputs.json',{'sources':[{'path':rel(p),'sha256':sha(p)} for p in sources],
         'classpath':[{'path':rel(p),'sha256':sha(p)} for p in [ROOT/'lunar-original.jar',LOMBOK]],
         'compiler_command':command})
    result=run('trial-03-javac',command)
    entries=archive(classes,EVIDENCE/'trial-03-raw-classes.zip')
    save(EVIDENCE/'trial-03-emission.json',{'compiler_exit':result['exit'],'emitted':entries})
    if entries:
        compare('trial-03-raw-strict',classes)

if __name__=='__main__':
    main()
