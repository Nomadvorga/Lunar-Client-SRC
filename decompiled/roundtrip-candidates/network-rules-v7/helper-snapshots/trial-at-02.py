"""New bounded blocklist source hypothesis and unchanged candidate-only pipeline."""
from work import *
import difflib

def source_one():
    text=SOURCE.read_text(encoding='utf-8')
    text=text.replace('public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {','public static class LazyBlocklist {')
    text=text.replace('public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {','public LazyBlocklist() {')
    text=text.replace('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIRCOOOCICHIICCIROHCCRCHORICRC()', 'LazyBlocklist.IIRCOOOCICHIICCIROHCCRCHORICRC()')
    text=text.replace('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHRCOCICCCIHCOHRHHHRRHHRHIIICH()', 'LazyBlocklist.OHRCOCICCCIHCOHRHHHRRHHRHIIICH()')
    text=text.replace('predicate.apply((Object)string)', 'predicate.apply(string)').replace('predicate.apply((Object)string2)', 'predicate.apply(string2)')
    text=text.replace('AtomicReference<Object> atomicReference = CIRHIHHRRHOICOOCHRHIRCOHCCOOHI.get();','Object atomicReference = CIRHIHHRRHOICOOCHRHIRCOHCCOOHI.get();')
    text=text.replace('                AtomicReference<Object> atomicReference2 = CIRHIHHRRHOICOOCHRHIRCOHCCOOHI;\n                synchronized (atomicReference2) {','                synchronized (CIRHIHHRRHOICOOCHRHIRCOHCCOOHI) {')
    # Two actual outer catch/rethrow regions in the original witnesses, absent in CFR.
    begin=text.index('        final Predicate<String> predicate =')
    end=text.index('\n    }',begin)
    text=text[:begin]+'        try {\n'+''.join('    '+line+'\n' for line in text[begin:end].splitlines()).rstrip('\n')+'\n        } catch (Throwable throwable) {\n            throw throwable;\n        }'+text[end:]
    begin=text.index('            Predicate predicate = string -> false;')
    end=text.index('\n        }',begin)
    text=text[:begin]+'            try {\n'+''.join('    '+line+'\n' for line in text[begin:end].splitlines()).rstrip('\n')+'\n            } catch (Throwable throwable) {\n                throw throwable;\n            }'+text[end:]
    return text

def pins(directory):return [(p.relative_to(directory).as_posix()[:-6],sha(p)) for p in sorted(directory.rglob('*.class'))]

def compile_tools():
    build=ROOT/'fabric-mod/build/network-rules-v7-tools'; assert not build.exists();build.mkdir()
    cp=';'.join(str(p) for p in DEPS)
    cmd=[JAVAC,'-proc:none','-g:none','--release','17','-classpath',cp,'-d',build,TOOLS/'CompilationNamespaceView.java']
    receipt=run('namespace-tool-compile',cmd);archive(build,'namespace-tool')
    assert receipt['exit']==0
    return build

def classpath_audit():
    rows=[]; previous=set()
    for p in [ORIGINAL,LOMBOK]:
        with zipfile.ZipFile(p) as z:
            names=z.namelist();assert len(names)==len(set(names))
            classes={n for n in names if n.endswith('.class') and not n.startswith('META-INF/versions/')}
            collision=previous&classes;assert not collision
            previous|=classes
            rows.append({'path':rel(p),'sha256':sha(p),'duplicate_entries':[],'root_class_owners':sorted(classes),'multi_release_entries':[n for n in names if n.startswith('META-INF/versions/') and n.endswith('.class')],'cross_archive_collisions':sorted(collision)})
    save(EV/'classpath-audit.json',{'classpath':rows,'selected_source_owners':SELECTED,'no_whole_donor_shortcut':True,'dependency_classes_counted':0})

def pipeline(label,build,toolbuild):
    cp=';'.join(str(p) for p in DEPS)
    cfg=HERE/'specs/namespace.json'
    with zipfile.ZipFile(ORIGINAL) as z:h=digest(z.read(INNER+'.class'))
    config={'schemaVersion':1,'originalJarSha256':sha(ORIGINAL),'aliases':[{'original':INNER,'temporary':TEMP,'originalClassSha256':h}],'classEntries':[INNER+'.class']}
    if cfg.exists():assert json.loads(cfg.read_text())==config
    else:save(cfg,config)
    restored=build/'namespace-restored'
    receipt=run(label+'-namespace-restore',[JAVA,'-cp',str(toolbuild)+';'+cp,'CompilationNamespaceView','restore','--config',cfg,'--input',build/'raw','--output',restored,'--tool-source',TOOLS/'CompilationNamespaceView.java'])
    for n in ['audit.jsonl','summary.json','artifacts.json']:
        p=restored/n
        if p.exists():(EV/(label+'-namespace-'+n)).write_bytes(p.read_bytes())
    if receipt['exit']:return
    stage=restored/'classes';archive(stage,label+'-namespace');compare(label+'-namespace-strict',stage)
    spec=HERE/'specs'/(label+'-method-names.tsv')
    rows=['synthetic-method-names-v1']+['\t'.join(['class',n,h]) for n,h in pins(stage)]
    rows+=['\t'.join(['method',INNER,'lambda$OHRCOCICCCIHCOHRHHHRRHHRHIIICH$0','HCHHOIRIIOCOOIOIIIRIRRORIRHRCC','(Ljava/lang/String;)Z','100a'])]
    spec.write_text('\n'.join(rows)+'\n',encoding='utf-8')
    named=build/'named';audit=EV/(label+'-method-name-audit.json')
    receipt=run(label+'-method-names',[JAVA,'-cp',cp,TOOLS/'RestoreSyntheticMethodNames.java',stage,spec,named,audit])
    if named.exists():archive(named,label+'-named')
    if receipt['exit']:return
    compare(label+'-named-strict',named)
    spec=HERE/'specs'/(label+'-field-names.tsv')
    rows=['captured-field-names-v1']+['\t'.join(['class',n,h]) for n,h in pins(named)]
    owner=OUTER+'$1';rows+=['\t'.join(['field',owner,'val$predicate','CCCIOOHORROIICHIRHROCIHHRHHHCR','Lcom/google/common/base/Predicate;','1010',sha(named/(owner+'.class'))])]
    spec.write_text('\n'.join(rows)+'\n',encoding='utf-8')
    fields=build/'fields';audit=EV/(label+'-field-name-audit.json')
    receipt=run(label+'-field-names',[JAVA,'-cp',cp,TOOLS/'RestoreCapturedFieldNames.java',named,spec,fields,audit])
    if fields.exists():archive(fields,label+'-fields')
    if receipt['exit']:return
    compare(label+'-fields-strict',fields)
    spec=HERE/'specs'/(label+'-prune-input.tsv')
    spec.write_text('# prune-dead-frame-locals-input-v1\n'+'\n'.join(h+'\t'+n+'.class' for n,h in pins(fields))+'\n',encoding='utf-8')
    pruned=build/'pruned';audit=EV/(label+'-prune-audit.json')
    receipt=run(label+'-prune',[JAVA,'-cp',cp,TOOLS/'PruneDeadFrameLocals.java','--input',fields,'--expect-input',spec,'--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact','--output',pruned,'--report',audit])
    if pruned.exists():archive(pruned,label+'-pruned')
    if receipt['exit']:return
    compare(label+'-pruned-strict',pruned)

def trial(number):
    label='trial-'+str(number).zfill(2);build=ROOT/('fabric-mod/build/network-rules-v7-'+label)
    assert not build.exists();build.mkdir()
    if number==1:
        classpath_audit();toolbuild=compile_tools()
        run('jdk17-version',[JAVA,'-version'])
        text=source_one()
        hypothesis='First-ever compiler scope for all three blocklist identities. Restore the same-name nested class via a bijective temporary type alias; repair CFR lazy Object local and synchronized expression, generic predicate call and wrong nested method qualifiers. Express two witnessed outer catch/rethrow regions explicitly. All repairs justified by original selected inert method witnesses; no altered API, invented throws, or original byte/metadata replacement.'
    elif number==2:
        from dependency_view import DEST
        pin([DEST]);toolbuild=ROOT/'fabric-mod/build/network-rules-v7-tools'
        text=(HERE/'sources-trial-01'/(OUTER+'.java')).read_text()
        text=text.replace('Predicate predicate = string -> false;', 'Predicate<String> predicate = string -> false;')
        hypothesis='Trial 1 retained all eight missing genuine Predicate diagnostics and emitted zero classes. Add the new locally supplied exact-entry, byte-identical Guava Predicate compiler view (one owner; donor never appended) and make the fallback lambda parameter String through Predicate<String>, as justified by the original synthetic (String)Z descriptor. The legacy HostAndPort supplier boundary is not revisited.'
    else:raise ValueError('Source hypothesis not registered')
    source=HERE/('sources-'+label)/(OUTER+'.java');source.parent.mkdir(parents=True);source.write_text(text,encoding='utf-8')
    diff=''.join(difflib.unified_diff(SOURCE.read_text().splitlines(True),text.splitlines(True),fromfile=rel(SOURCE),tofile=rel(source)))
    (EV/(label+'-source.patch')).write_text(diff,encoding='utf-8')
    save(EV/(label+'-hypothesis.json'),{'target_compiler_hypothesis':number,'material_hypothesis':hypothesis,'original_source':{'path':rel(SOURCE),'sha256':sha(SOURCE)},'source':{'path':rel(source),'sha256':sha(source)},'expected_emitted_original_entries':SELECTED,'all_nested_outputs_selected':True,'target_execution':False})
    raw=build/'raw';raw.mkdir();empty=build/'empty-sourcepath';empty.mkdir()
    classpath=[ORIGINAL,LOMBOK]
    if number>=2:classpath.append(DEST)
    cmd=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8','-sourcepath',empty,'-classpath',';'.join(str(p) for p in classpath),'-d',raw,source]
    save(EV/(label+'-inputs.json'),{'command':[str(x) for x in cmd],'source_sha256':sha(source),'source_path':rel(source),'helper_pins':[{'path':rel(p),'sha256':sha(p)} for p in [pathlib.Path(__file__),HERE/'work.py']],'JDK_pins':[{'path':rel(p),'sha256':sha(p)} for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']],'classpath':[{'path':rel(p),'sha256':sha(p)} for p in classpath]})
    receipt=run(label+'-javac',cmd);rows=archive(raw,label+'-raw')
    save(EV/(label+'-emission.json'),{'compiler_exit':receipt['exit'],'complete_emitted':rows,'successful_full_compiler_scope':receipt['exit']==0})
    if rows:
        compare(label+'-raw-strict',raw)
        pipeline(label,build,toolbuild)

if __name__=='__main__':trial(int(sys.argv[1]))
