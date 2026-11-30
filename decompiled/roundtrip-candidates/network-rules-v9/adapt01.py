"""Existing candidate-only pruning on a fresh successful complete compiler scope."""
import shutil
from work import *

def main():
    adapter=TOOLS/'PruneDeadFrameLocals.java'
    helper_old=ROOT/'decompiled/roundtrip-candidates/network-rules-v8/NetworkSelectedFactsV8.java'
    asm=[ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in
         ['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar']]
    pin([__file__,adapter,helper_old,*asm], 'unchanged adapter and genuine infrastructure dependencies')
    assert sha(TOOLS/'RecoveredClassVerifier.java')=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    raw=BUILD/'trial-01-raw';out=BUILD/'trial-01-pruned';audit=BUILD/'trial-01-prune-audit.json'
    raw_archive=json.loads((EV/'archives/trial-01-raw.json').read_text())
    strict=json.loads((EV/'01-raw-strict-selected.json').read_text())
    assert strict['selected']==2 and strict['mismatched']==1 and strict['unresolved']==0
    assert all(x['fact'].endswith('/Code/StackMapTable') for r in strict['results'] for x in r['differences'])
    save(EV/'prune-preregistration.json',dict(observedAtUtc=now(),materialTargetCompilerHypotheses=1,
        basis='Both novel sources compiled exit 0 with exact original full closures. Raw schema differs in exactly four StackMapTable facts only. Existing candidate-only uniform liveness proof must succeed; no original frame or implementation input is passed.',
        unchangedAdapterSha256=sha(adapter),expectedScope=sorted(x['entry'] for x in raw_archive['entries']),
        expected='Interface no-op; schema may prune proven dead local positions. Any rejection or remaining strict difference stays failed.',
        forbidden=['Original Code/frames supplied to adapter','CP injection','COMPUTE_FRAMES/MAXS','metadata stripping','flag patching']))
    # Infrastructure-only helper: same unchanged oracle parser, restricted to this two-class scope.
    helper=HERE/'NetworkSelectedFactsV9.java'
    text=helper_old.read_text(encoding='utf-8').replace('NetworkSelectedFactsV8','NetworkSelectedFactsV9')
    text=text.replace('selected.size() == 7','selected.size() == 2').replace('exact seven new network owners required','exact two novel network owners required')
    text=text.replace('network-selected-full-facts-v8','network-selected-full-facts-v9')
    helper.write_text(text,encoding='utf-8',newline='\n');pin([helper], 'owned inert infrastructure helper')
    toolsout=BUILD/'infrastructure';toolsout.mkdir()
    cp=os.pathsep.join(str(p) for p in asm)
    infra=run('02-infrastructure-javac',[JAVAC,'--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-g:none',
         '-classpath',cp,'-sourcepath',BUILD/'empty-sourcepath','-d',toolsout,
         TOOLS/'RecoveredClassVerifier.java',adapter,helper],'infrastructure-javac')
    archive(toolsout,'infrastructure-complete')
    assert infra['exit']==0
    spec=HERE/'specs/prune-01-input.tsv';spec.parent.mkdir(exist_ok=True)
    spec.write_text('# prune-dead-frame-locals-input-v1\n'+''.join(r['sha256']+'\t'+r['entry']+'\n' for r in raw_archive['entries']),encoding='utf-8')
    pin([spec], 'exact pruning input snapshot')
    result=run('03-prune',[JAVA,'-cp',str(toolsout)+os.pathsep+cp,'PruneDeadFrameLocals',
        '--input',raw,'--expect-input',spec,'--source',adapter,'--encoding','compact','--output',out,'--report',audit],
        'candidate-only-pruner')
    if audit.is_file():shutil.copyfile(audit,EV/'03-prune-native-audit.json')
    archived=archive(out,'trial-01-pruned' if result['exit']==0 else 'trial-01-prune-failed')
    save(EV/'03-prune-stage-binding.json',dict(adapter=rel(adapter),adapterSha256=sha(adapter),
        asm=[dict(path=rel(p),sha256=sha(p)) for p in asm],numericExit=result['exit'],
        raw=raw_archive,final=archived,
        stages=[dict(stage='raw',archive=raw_archive['archive']),
                dict(stage='namespace',operation='not applicable; original lexical namespace; identity no-op',archive=raw_archive['archive']),
                dict(stage='synthetic-method-names',operation='not applicable; identity no-op',archive=raw_archive['archive']),
                dict(stage='captured-field-names',operation='not applicable; identity no-op',archive=raw_archive['archive']),
                dict(stage='uniform-compact-frame-prune',nativeAudit=rel(EV/'03-prune-native-audit.json'),exit=result['exit'],archive=archived['archive'])]))
    if result['exit']==0:compare('04-pruned-strict',out)
    entries=HERE/'specs/selected-entries.txt';entries.write_text(''.join(x['entry']+'\n' for x in raw_archive['entries']),encoding='utf-8')
    manifest=HERE/'specs/full-facts-archives.tsv'
    stages=[('original',ORIGINAL,sha(ORIGINAL)),('trial-01-raw',ROOT/raw_archive['archive'],raw_archive['sha256'])]
    if archived['entries']:stages.append(('trial-01-pruned',ROOT/archived['archive'],archived['sha256']))
    manifest.write_text(''.join(label+'\t'+str(path)+'\t'+h+'\n' for label,path,h in stages),encoding='utf-8')
    pin([entries,manifest], 'complete fact export scope and checked archives')
    run('05-complete-facts',[JAVA,'-cp',toolsout,'NetworkSelectedFactsV9',manifest,entries,EV/'selected-full-facts.json'],
        'inert-full-fact-export')

if __name__=='__main__':main()
