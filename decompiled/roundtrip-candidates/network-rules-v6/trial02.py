"""Second target experiment: remove two CFR-only empty interface initializers."""
from work import ROOT, HERE, EVIDENCE, save, sha, rel, run
from trial01 import JDK, JAVA, JAVAC, NET, SOURCES, LOMBOK, archive, compare

def main():
    build = ROOT/'fabric-mod/build/network-rules-v6-trial-02'
    source_root = HERE/'sources-trial-02'
    if build.exists() or source_root.exists():
        raise ValueError('Refuse replay')
    save(EVIDENCE/'trial-02-hypothesis.json',{
        'experiment':2,'target_compiler_experiment':True,
        'material_hypothesis':'Trial 1 failed before class emission solely because CFR printed illegal empty static initializer blocks in two interfaces. Removing those source-only empty blocks allows the new complete source selection to reach compiler/code comparison; no class-file metadata is altered.',
        'changed_sources':[NET+'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',NET+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI'],
        'remaining_sources_unchanged':True,'selected_source_units':SOURCES})
    sources = []
    for owner in SOURCES:
        old = HERE/'sources-trial-01'/(owner+'.java')
        data = old.read_bytes()
        if owner in [NET+'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',NET+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI']:
            text = data.decode('utf-8')
            needle = '    static {\n    }\n'
            if text.count(needle) != 1:
                raise ValueError('Expected one empty illegal source block')
            data = text.replace(needle,'').encode('utf-8')
        dest = source_root/(owner+'.java')
        dest.parent.mkdir(parents=True,exist_ok=True)
        dest.write_bytes(data)
        sources.append(dest)
    classes=build/'classes'
    classes.mkdir(parents=True)
    empty=build/'empty-sourcepath'
    empty.mkdir()
    command=[str(JAVAC),'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8',
             '-sourcepath',str(empty),'-classpath',str(ROOT/'lunar-original.jar')+';'+str(LOMBOK),
             '-d',str(classes)]+[str(p) for p in sources]
    save(EVIDENCE/'trial-02-inputs.json',{'sources':[{'path':rel(p),'sha256':sha(p)} for p in sources],
         'classpath':[{'path':rel(p),'sha256':sha(p)} for p in [ROOT/'lunar-original.jar',LOMBOK]],
         'compiler_command':command})
    result=run('trial-02-javac',command)
    entries=archive(classes,EVIDENCE/'trial-02-raw-classes.zip')
    save(EVIDENCE/'trial-02-emission.json',{'compiler_exit':result['exit'],'emitted':entries})
    if entries:
        compare('trial-02-raw-strict',classes)

if __name__=='__main__':
    main()
