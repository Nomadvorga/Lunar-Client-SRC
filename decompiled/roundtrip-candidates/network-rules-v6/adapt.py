"""Apply existing, unchanged, candidate-only tools to every emitted class."""
import argparse
import json
from pathlib import Path
from work import ROOT, HERE, EVIDENCE, pin, save, sha, rel, run
from trial01 import JAVA, NET, archive, compare

ASM_NAMES = ['asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar','asm-analysis-9.8.jar']
TOOLS = ROOT/'fabric-mod/tools/deobfuscation'
CHANNEL = 'com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'

def pins(directory):
    return [(p.relative_to(directory).as_posix()[:-6],sha(p)) for p in sorted(directory.rglob('*.class'))]

def adapt(label, build):
    deps=[ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ASM_NAMES]
    tools=[TOOLS/n for n in ['RestoreSyntheticMethodNames.java','RestoreCapturedFieldNames.java','PruneDeadFrameLocals.java']]
    pin(deps+tools)
    cp=';'.join(str(p) for p in deps)
    raw=build/'classes'
    name_spec=HERE/'specs'/(label+'-synthetic-methods.tsv')
    name_spec.parent.mkdir(exist_ok=True)
    rows=['synthetic-method-names-v1']+['\t'.join(['class',n,h]) for n,h in pins(raw)]
    rows += ['\t'.join(['method',CHANNEL,'lambda$static$0','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','(Ljava/util/ArrayList;)V','100a']),
             '\t'.join(['method',CHANNEL,'lambda$static$1','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','(Ljava/util/HashMap;)V','100a'])]
    name_spec.write_text('\n'.join(rows)+'\n',encoding='utf-8')
    named=build/'named'
    audit=EVIDENCE/(label+'-method-name-audit.json')
    cmd=[str(JAVA),'-cp',cp,str(TOOLS/'RestoreSyntheticMethodNames.java'),str(raw),str(name_spec),str(named),str(audit)]
    result=run(label+'-restore-method-names',cmd)
    if result['exit']:
        raise ValueError('Method-name stage rejected; preserve partial outputs')
    archive(named,EVIDENCE/(label+'-named-classes.zip'))
    compare(label+'-named-strict',named)
    field_spec=HERE/'specs'/(label+'-captured-fields.tsv')
    rows=['captured-field-names-v1']+['\t'.join(['class',n,h]) for n,h in pins(named)]
    owner=NET+'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$1'
    rows += ['\t'.join(['field',owner,'val$inetSocketAddress','CHICORHICHROIOOCOIICIRRHROOOHR',
                        'Ljava/net/InetSocketAddress;','1010',sha(named/(owner+'.class'))])]
    field_spec.write_text('\n'.join(rows)+'\n',encoding='utf-8')
    fields=build/'fields'
    audit=EVIDENCE/(label+'-captured-field-audit.json')
    result=run(label+'-restore-captured-field',[str(JAVA),'-cp',cp,str(TOOLS/'RestoreCapturedFieldNames.java'),
               str(named),str(field_spec),str(fields),str(audit)])
    if result['exit']:
        raise ValueError('Captured-field stage rejected; preserve partial outputs')
    archive(fields,EVIDENCE/(label+'-fields-classes.zip'))
    compare(label+'-fields-strict',fields)
    snapshot=build/'prune-input.tsv'
    snapshot.write_text('# prune-dead-frame-locals-input-v1\n'+'\n'.join(h+'\t'+n+'.class' for n,h in pins(fields))+'\n',encoding='utf-8')
    (HERE/'specs'/(label+'-prune-input.tsv')).write_bytes(snapshot.read_bytes())
    pruned=build/'pruned'
    report=build/'prune-audit.json'
    cmd=[str(JAVA),'-cp',cp,str(TOOLS/'PruneDeadFrameLocals.java'),'--input',str(fields),
         '--expect-input',str(snapshot),'--source',str(TOOLS/'PruneDeadFrameLocals.java'),
         '--encoding','compact','--output',str(pruned),'--report',str(report)]
    result=run(label+'-prune-dead-frame-locals',cmd)
    if report.exists():
        (EVIDENCE/(label+'-prune-audit.json')).write_bytes(report.read_bytes())
    if result['exit']:
        if pruned.exists():
            archive(pruned,EVIDENCE/(label+'-prune-partial-classes.zip'))
        raise ValueError('Pruning rejected; no partial output is accepted')
    archive(pruned,EVIDENCE/(label+'-pruned-classes.zip'))
    compare(label+'-pruned-strict',pruned)
    save(EVIDENCE/(label+'-adapter-binding.json'),{
        'label':label,'source_compilation_receipt':rel(EVIDENCE/'commands'/(label+'-javac.json')),
        'source_compilation_receipt_sha256':sha(EVIDENCE/'commands'/(label+'-javac.json')),
        'tools':[{'path':rel(p),'sha256':sha(p)} for p in tools],
        'tool_dependencies':[{'path':rel(p),'sha256':sha(p)} for p in deps],
        'specs':[{'path':rel(p),'sha256':sha(p)} for p in [name_spec,field_spec,HERE/'specs'/(label+'-prune-input.tsv')]],
        'all_emitted_classes_each_stage':[{'stage':s,'classes':dict(pins(build/s))} for s in ['classes','named','fields','pruned']],
        'compiler_namespace_view':False,'original_code_or_frames_supplied_to_adapters':False,
        'metadata_stripping':False,'target_execution_or_loading':False})

def main():
    ap=argparse.ArgumentParser()
    ap.add_argument('label')
    args=ap.parse_args()
    adapt(args.label,ROOT/('fabric-mod/build/network-rules-v6-'+args.label))

if __name__=='__main__':
    main()
