"""Material hypothesis two: source-level branch/cast recovery for four failures."""
import difflib
from trial01 import PREFIX, NAMES, ALIASES
from work import *

def main():
    build=ROOT/'fabric-mod/build/network-rules-v8-trial-02';assert not build.exists();build.mkdir()
    snapshots=HERE/'sources-trial-02';assert not snapshots.exists()
    sources=[];patches=[]
    for name in NAMES:
        prior=HERE/'sources-trial-01'/(PREFIX+name+'.java');old=prior.read_text();new=old
        if name=='CRIHCRIRROOHHOHCCHOCIICHHIRRHR':
            before='        return string != null;'
            after='        if (string == null) {\n            return false;\n        }\n        return true;'
            assert new.count(before)==1;new=new.replace(before,after)
        if name=='CRRRHIIOROHIIOHRHHHRHOHIHCROHC':
            assert new.count('this(string, null, n, map, string2);')==1
            new=new.replace('this(string, null, n, map, string2);','this(string, (Throwable)null, n, map, string2);')
            assert new.count('this("Response Code: " + n + " Response Body: " + string, null, n, map, string);')==1
            new=new.replace('this("Response Code: " + n + " Response Body: " + string, null, n, map, string);',
                            'this("Response Code: " + n + " Response Body: " + string, (Throwable)null, n, map, string);')
        if name=='HCOOHOOCIIIHOICIOCHCOCCOIIIIIH':
            before='            if (string == null || !string.equalsIgnoreCase(string2)) continue;\n            return true;'
            after='            if (string != null && string.equalsIgnoreCase(string2)) {\n                return true;\n            }'
            assert new.count(before)==1;new=new.replace(before,after)
        out=snapshots/(PREFIX+name+'.java');out.parent.mkdir(parents=True,exist_ok=True);out.write_text(new,encoding='utf-8',newline='\n');sources.append(out)
        patches.extend(difflib.unified_diff(old.splitlines(True),new.splitlines(True),fromfile=rel(prior),tofile=rel(out)))
    (EV/'trial-02-source.patch').write_text(''.join(patches),encoding='utf-8')
    save(EV/'trial-02-hypothesis.json',dict(materialCompilerHypothesis=2,
         rationale='Use original instruction/branch evidence to express an explicit null-return guard, explicit Throwable null casts at exactly two delegating exception constructors, and positive nested equality branch instead of decompiler continue inversion. No declaration, attribute or implementation bytes are imported. The remaining string-helper and URL-template discrepancies are candidate dead-local frames eligible for unchanged uniform compact pruning.',
         originalBytecodeEvidence=rel(EV/'trial-01-original-bytecode.json'),
         priorStrictReport=rel(EV/'trial-01-raw-strict-full-report.json.gz'),
         selected=[PREFIX+n+'.class' for n in NAMES],
         stages=['raw','namespace: not applicable / identity','synthetic names: not applicable / identity',
                 'captured fields: not applicable / identity','uniform compact prune'],
         noConstantPoolInjection=True,noOriginalCodeOrFramesSuppliedToAdapter=True))
    raw=build/'raw';raw.mkdir();empty=build/'empty-sourcepath';empty.mkdir();emptycp=build/'empty-classpath';emptycp.mkdir()
    argv=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8',
          '-sourcepath',empty,'-classpath',emptycp,'-d',raw,*sources]
    save(EV/'trial-02-inputs.json',dict(argv=[str(p) for p in argv],expandedArgfiles=[],
         sourcePins=[dict(path=rel(p),sha256=sha(p),bytes=p.stat().st_size) for p in sources],
         helperPins=[dict(path=rel(p),sha256=sha(p)) for p in [pathlib.Path(__file__),HERE/'trial01.py',HERE/'work.py']],
         jdkPins=[dict(path=rel(p),sha256=sha(p)) for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']],
         classpath=[],classpathDirectory=rel(emptycp),processorExecution=False,implicitSources=False))
    result=run('trial-02-javac',argv); ar=archive(raw,'trial-02-raw')
    save(EV/'trial-02-emission.json',dict(compilerExit=result['exit'],archive=ar,
         expected=[PREFIX+n+'.class' for n in NAMES],exactClosure={r['entry'] for r in ar['entries']}=={PREFIX+n+'.class' for n in NAMES}))
    if not ar['entries']:return
    compare('trial-02-raw-strict',raw)
    if result['exit']!=0:return
    deps=[ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in
          ['asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar','asm-analysis-9.8.jar']]
    pin(deps+[TOOLS/'PruneDeadFrameLocals.java'],'uniform candidate-only frame pruning inputs')
    spec=HERE/'specs/trial-02-prune-input.tsv';spec.parent.mkdir(parents=True,exist_ok=True)
    spec.write_text('# prune-dead-frame-locals-input-v1\n'+''.join(r['sha256']+'\t'+r['entry']+'\n' for r in ar['entries']),encoding='utf-8')
    pruned=build/'pruned';report=build/'prune-audit.json'
    command=run('trial-02-prune',[JAVA,'-cp',';'.join(str(p) for p in deps),TOOLS/'PruneDeadFrameLocals.java',
         '--input',raw,'--expect-input',spec,'--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact',
         '--output',pruned,'--report',report])
    if report.exists():(EV/'trial-02-prune-audit.json').write_bytes(report.read_bytes())
    out=archive(pruned,'trial-02-pruned' if command['exit']==0 else 'trial-02-prune-failure')
    save(EV/'trial-02-adapter-binding.json',dict(tool=rel(TOOLS/'PruneDeadFrameLocals.java'),
         toolSha256=sha(TOOLS/'PruneDeadFrameLocals.java'),
         dependencies=[dict(path=rel(p),sha256=sha(p)) for p in deps],
         specification=dict(path=rel(spec),sha256=sha(spec)),
         stageOrder=[dict(stage='raw',archive=ar),dict(stage='namespace',operation='not applicable',archive=ar),
                     dict(stage='synthetic method names',operation='not applicable',archive=ar),
                     dict(stage='captured field names',operation='not applicable',archive=ar),
                     dict(stage='uniform compact prune',exit=command['exit'],archive=out)],
         noOriginalInstructionsOrFrames=True,noMetadataStripping=True,noConstantPoolInjection=True,
         candidateClassesLoaded=False))
    if command['exit']==0:compare('trial-02-pruned-strict',pruned)

if __name__=='__main__':main()
