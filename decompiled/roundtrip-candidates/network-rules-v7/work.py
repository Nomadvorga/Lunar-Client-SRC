"""Owned offline receipts for the new v7 blocklist source closure; no target loading."""
import datetime, gzip, hashlib, importlib.util, json, pathlib, subprocess, sys, time, zipfile

HERE=pathlib.Path(__file__).resolve().parent
ROOT=HERE.parents[2]
EV=HERE/'evidence'
JDK=pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA=JDK/'bin/java.exe'
JAVAC=JDK/'bin/javac.exe'
ORIGINAL=ROOT/'lunar-original.jar'
TOOLS=ROOT/'fabric-mod/tools/deobfuscation'
NET='com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/'
OUTER=NET+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
INNER=OUTER+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
TEMP=OUTER+'$LazyBlocklist'
SELECTED=[OUTER+'.class',OUTER+'$1.class',INNER+'.class']
LOMBOK=ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/lombok-1.18.30.jar'
DEPS=[ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar','asm-analysis-9.8.jar']]
SOURCE=ROOT/'decompiled/render-complete/readable'/(OUTER+'.java')
BASE=ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'
OLD=ROOT/'decompiled/roundtrip-candidates/network-rules-v6'

def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(p): return hashlib.file_digest(open(p,'rb'),'sha256').hexdigest()
def digest(b): return hashlib.sha256(b).hexdigest()
def rel(p):
    p=pathlib.Path(p).resolve()
    try:return p.relative_to(ROOT).as_posix()
    except ValueError:return p.as_posix()
def save(p,x):
    p=pathlib.Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(x,indent=2)+'\n',encoding='utf-8')
def pin(paths,timing='before substantive consumption'):
    p=EV/'protected-before.json'; d=json.loads(p.read_text()) if p.exists() else {}
    for x in paths:
        x=pathlib.Path(x); k=rel(x); h=sha(x)
        if k in d: assert d[k]['sha256']==h,k
        else:d[k]={'sha256':h,'bytes':x.stat().st_size,'observed_utc':now(),'timing':timing}
    save(p,d)
def run(label,cmd):
    dest=EV/'commands'/(label+'.json'); assert not dest.exists(),'No repeat: '+label
    pin([pathlib.Path(cmd[0])]); started=now(); t=time.monotonic()
    p=subprocess.run([str(x) for x in cmd],cwd=ROOT,capture_output=True)
    row={'command':[str(x) for x in cmd],'cwd':rel(ROOT),'started_utc':started,'ended_utc':now(),'elapsed_seconds':time.monotonic()-t,'exit':p.returncode,'stdout':p.stdout.decode('utf-8','replace'),'stderr':p.stderr.decode('utf-8','replace'),'executable_sha256':sha(cmd[0]),'target_classes_loaded_or_executed':False,'helper_sha256':sha(__file__)}
    save(dest,row); print(json.dumps({'label':label,'exit':p.returncode,'stdout':row['stdout'][:2000],'stderr':row['stderr'][:10000]}),flush=True)
    return row
def archive(directory,label):
    dest=EV/(label+'-classes.zip'); rows=[]
    with zipfile.ZipFile(dest,'x',zipfile.ZIP_DEFLATED) as z:
        for p in sorted(pathlib.Path(directory).rglob('*.class')):
            n=p.relative_to(directory).as_posix(); b=p.read_bytes(); z.writestr(n,b); rows.append({'entry':n,'sha256':digest(b),'bytes':len(b)})
    with zipfile.ZipFile(dest) as z: assert [(r['entry'],r['sha256']) for r in rows]==[(n,digest(z.read(n))) for n in z.namelist()]
    save(EV/(label+'-classes.json'),{'archive':rel(dest),'sha256':sha(dest),'entries':rows})
    return rows
def compare(label,classes):
    report=EV/(label+'-full-report.json')
    receipt=run(label,[JAVA,TOOLS/'RecoveredClassVerifier.java','--original',ORIGINAL,'--recompiled',classes,'--output',report])
    raw=report.read_bytes(); d=json.loads(raw); packed=gzip.compress(raw,mtime=0)
    assert gzip.decompress(packed)==raw
    dest=report.with_suffix('.json.gz'); dest.write_bytes(packed)
    save(EV/(label+'-compression.json'),{'original_path':rel(report),'original_sha256':digest(raw),'original_bytes':len(raw),'compressed_path':rel(dest),'compressed_sha256':digest(packed),'compressed_bytes':len(packed),'complete_readback_equal':True})
    report.unlink()
    view={k:v for k,v in d.items() if k!='originalOnlyClasses'}
    # Full gzip remains authoritative; this projection never removes any selected result.
    for k in list(view):
        if 'originalOnly' in k and isinstance(view[k],list):view[k]={'omitted_only_from_projection':True,'count':len(view[k]),'full_report':rel(dest)}
    save(EV/(label+'-selected.json'),view)
    print('STRICT',label,str(d.get('summary',{}))[:2000],flush=True)
    return d
def parser():
    p=ROOT/'decompiled/roundtrip-candidates/module-behavior-v5/audit.py'; pin([p])
    spec=importlib.util.spec_from_file_location('inert_classfile_reader_v7_network',p)
    m=importlib.util.module_from_spec(spec);spec.loader.exec_module(m);return m
def setup():
    assert not (EV/'setup.json').exists()
    consumed=[ORIGINAL,TOOLS/'RecoveredClassVerifier.java',BASE,SOURCE,LOMBOK,*DEPS,sys.executable,JDK/'bin/java.exe',JDK/'bin/javac.exe',JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']
    consumed += [TOOLS/n for n in ['CompilationNamespaceView.java','RestoreSyntheticMethodNames.java','RestoreCapturedFieldNames.java','PruneDeadFrameLocals.java']]
    consumed += [OLD/n for n in ['RESULT.md','inspect_inputs.py','work.py','trial01.py','trial02.py','adapt.py','evidence/discovery-small-source-candidates.json','evidence/original-selected-bytecode.json']]
    consumed += [ROOT/'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',ROOT/'decompiled/roundtrip-candidates/compiler-namespace-view/README.md',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/compiler-namespace-view.md']
    pin(consumed)
    assert sha(ORIGINAL)=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS/'RecoveredClassVerifier.java')=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    baseline=json.loads(BASE.read_text()); assert baseline['summary']['ordinary']==204 and baseline['summary']['adapted']==126
    duplicates=set(SELECTED)&{r['entry'] for r in baseline['classes']}; assert not duplicates
    assert all(not n.startswith('com/lunarclient/apollo/mods/impl/') for n in SELECTED)
    m=parser(); witnesses=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist(); assert len(names)==len(set(names))
        for n in SELECTED:
            assert names.count(n)==1
            assert not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names)
            cf=m.ClassFile(z.read(n)); witnesses.append({'entry':n,'sha256':cf.sha256,'fields':cf.fields,'methods':cf.methods,'attributes':[{'name':a,'sha256':digest(b)} for a,b in cf.attributes],'bootstraps':cf.bootstraps})
    save(EV/'original-selected-bytecode.json',witnesses)
    save(EV/'setup.json',{'selected':SELECTED,'frozen_baseline':{'ordinary':204,'adapted':126,'union':330},'baseline_duplicates':sorted(duplicates),'historical_92_disjoint_prefix':'com/lunarclient/apollo/mods/impl/','old_network_seven_excluded':True,'legacy_address_parser':'UNRESOLVED supplier/ABI boundary; not retried','original_duplicate_entries':0,'selected_multi_release_ambiguities':0,'preliminary_wrapper_failures':[{'command':"here-string Python inspection | python -",'exit':1,'stdout':'Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases.','target_compiler':False},{'command':"Get-Command py,python3,java,javac -ErrorAction SilentlyContinue | Select-Object Name,Source; Get-ChildItem 'C:/Program Files/Eclipse Adoptium' -Name; Get-ChildItem 'C:/Users/PC/AppData/Local/Programs/Python' -Name -ErrorAction SilentlyContinue",'exit':1,'reason':'Final optional Python Programs directory does not exist; installed Python located via py -0p.','target_compiler':False}],'timing':'Preliminary source/docs reads preceded setup pins; all computational consumption and source experiments follow them. Read-only inspection pins are explicitly not claimed earlier than their timestamps.'})
    SOURCE_SNAPSHOT=HERE/'source-snapshots/original.java';SOURCE_SNAPSHOT.parent.mkdir(parents=True);SOURCE_SNAPSHOT.write_bytes(SOURCE.read_bytes())
    for c in witnesses:
        print(c['entry'],c['fields'])
        for me in c['methods']:print(me['name'],me['descriptor'],str(me)[:1500])

if __name__=='__main__':
    if sys.argv[1]=='setup':setup()
