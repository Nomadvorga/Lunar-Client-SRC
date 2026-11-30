"""Worker 07: offline source compilation and unchanged structural comparison only."""
import ast, datetime as dt, difflib, gzip, hashlib, importlib.util, json, os, re, shutil, struct, subprocess, sys, zipfile
from pathlib import Path
ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT/'fabric-mod/build/apollo-runtime-v10'
J8 = Path('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
def now(): return dt.datetime.now(dt.timezone.utc).isoformat()
def digest(b): return hashlib.sha256(b).hexdigest()
def rel(p):
    p=Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)
def save(p,x):
    p=Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(x,indent=2)+'\n',encoding='utf-8')
def pin(p,role,timing='before-use'):
    p=Path(p).resolve(); dest=OWN/'evidence/protected-before.json'
    rows=json.loads(dest.read_text()) if dest.exists() else []
    if not any(x['path']==rel(p) for x in rows):
        b=p.read_bytes(); rows.append(dict(path=rel(p),role=role,sha256=digest(b),bytes=len(b),observedAtUtc=now(),timing=timing)); save(dest,rows)
    return p
def readjson(p,role='sealed evidence'):
    return json.loads(pin(p,role).read_text(encoding='utf-8-sig'))
def archive(p,items):
    p=Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    with zipfile.ZipFile(p,'x',zipfile.ZIP_DEFLATED) as z:
        for n,b in sorted(items.items()): z.writestr(n,b)
    with zipfile.ZipFile(p) as z:
        assert len(z.namelist())==len(items) and {n:z.read(n) for n in z.namelist()}==items
    return dict(path=rel(p),sha256=digest(p.read_bytes()),completeReadback=True,members=[dict(entry=n,sha256=digest(b),bytes=len(b)) for n,b in sorted(items.items())])
def invoke(label,exe,args,directory):
    directory.mkdir(parents=True,exist_ok=True); receipt=directory/(label+'.invocation.json')
    assert not receipt.exists(), 'Never replay a measurement'
    pin(exe,'native executable','before-execution')
    record=dict(executable=str(exe),argv=list(map(str,args)),cwd=str(ROOT),startedAtUtc=now())
    save(directory/(label+'.started.json'),record)
    p=subprocess.run([str(exe),*map(str,args)],cwd=ROOT,stdout=subprocess.PIPE,stderr=subprocess.PIPE)
    for name,b in [('stdout',p.stdout),('stderr',p.stderr)]:
        dest=directory/(label+'.'+name+'.log'); dest.write_bytes(b); record[name]=dict(path=rel(dest),sha256=digest(b),bytes=len(b))
    record.update(exit=p.returncode,finishedAtUtc=now());save(receipt,record);return record
def parser():
    p=pin(ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v9/workflow.py','sealed static class parser')
    spec=importlib.util.spec_from_file_location('prior_static_parser',p); m=importlib.util.module_from_spec(spec)
    sys.dont_write_bytecode=True; spec.loader.exec_module(m);return m.classinfo
def collect(x):
    if isinstance(x,str): return {x} if x.endswith('.class') and '/' in x and not x.startswith(('D:','C:')) else set()
    if isinstance(x,list): return set().union(*(collect(v) for v in x)) if x else set()
    if isinstance(x,dict): return collect(list(x.values()))
    return set()
def screen():
    pin(OWN/'workflow.py','screen driver');pin(sys.executable,'Python interpreter')
    base=ROOT/'decompiled/roundtrip-candidates'
    early=[base/'cycle-v10-coordination/README.md',base/'apollo-runtime-v9/RESULT.md',base/'apollo-runtime-v9/workflow.py',base/'apollo-runtime-v8/RESULT.md',base/'apollo-runtime-v8/workflow.py',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',base/'cycle-index-v8/class-index.json',base/'coordinator-admissions-v9/admissions-008.json',base/'cycle-v9-coordination/reserved-inputs.json']
    for p in early: pin(p,'mandatory/prior evidence','after-initial-tool-read-before-experiment')
    reservations=set()
    for p in [base/'cycle-index-v8/class-index.json',base/'cycle-v9-coordination/reserved-inputs.json']:
        reservations |= collect(readjson(p))
    admissions=readjson(base/'coordinator-admissions-v9/admissions-008.json')
    for r in admissions['contributions']: reservations |= collect(readjson(ROOT/r['path']))
    for scope in ['client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9']:
        for leaf in ['selection.json','accepted-classes.json','accepted-entries.json']:
            p=base/scope/leaf
            if p.exists(): reservations |= collect(readjson(p))
    raw=ROOT/'decompiled/render-complete/raw/com/lunarclient/apollo'
    paths=[p for p in raw.rglob('*.java') if '/v1/' not in p.as_posix() and ('/command/' in p.as_posix() or p.stem.endswith('Impl') or '/network/' in p.as_posix() or '/stats/' in p.as_posix())]
    parse=parser(); jar=pin(ROOT/'lunar-original.jar','immutable original archive'); assert digest(jar.read_bytes())=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    rows=[]; snapshots={}; originals={}
    with zipfile.ZipFile(jar) as z:
        names=z.namelist()
        for p in sorted(paths):
            owner=p.relative_to(raw.parent.parent.parent).as_posix()[:-5]
            # Raw root is the authoritative source-path anchor.
            owner=p.relative_to(ROOT/'decompiled/render-complete/raw').as_posix()[:-5]
            entries=sorted(n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            info=[dict(entry=n,metadata=parse(z.read(n))) for n in entries]
            reserved=sorted(set(entries)&reservations)
            rows.append(dict(owner=owner,source=rel(p),reserved=reserved,classes=info))
            if not reserved:
                pin(p,'new runtime static source screen');snapshots[owner+'.java']=p.read_bytes()
                originals.update({n:z.read(n) for n in entries})
    save(OWN/'evidence/screen.json',dict(observedAtUtc=now(),reservedEntries=sorted(reservations),owners=rows,sourceArchive=archive(OWN/'evidence/screened-sources.zip',snapshots),originalArchive=archive(OWN/'evidence/static-original-closures.zip',originals)))
    print(json.dumps([dict(owner=x['owner'],reserved=bool(x['reserved']),classes=len(x['classes']),unsupported=[dict(entry=c['entry'],attributes=[a['name'] for a in c['metadata']['unsupported']]) for c in x['classes'] if c['metadata']['unsupported']]) for x in rows],indent=2))
def cp_refs(data):
    pos=8; count=struct.unpack_from('>H',data,pos)[0];pos+=2; cp=[None]*count;i=1
    while i<count:
        tag=data[pos];pos+=1
        if tag==1:
            size=struct.unpack_from('>H',data,pos)[0];pos+=2;cp[i]=data[pos:pos+size].decode('utf-8',errors='replace');pos+=size
        elif tag in (7,8,16,19,20): cp[i]=(tag,struct.unpack_from('>H',data,pos)[0]);pos+=2
        elif tag in (3,4,9,10,11,12,17,18): pos+=4
        elif tag in (5,6): pos+=8;i+=1
        elif tag==15: pos+=3
        else: raise ValueError(tag)
        i+=1
    refs=set()
    for x in cp:
        if isinstance(x,str):
            refs.update(re.findall(r'L([a-zA-Z_$][\w$]*(?:/[\w$]+)+)',x))
        elif isinstance(x,tuple) and x[0]==7:
            x=cp[x[1]]
            if not x.startswith('['): refs.add(x)
    return refs
def inspect():
    oracle=pin(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','unchanged oracle')
    assert digest(oracle.read_bytes())=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    for p in [J8/'release',J8/'lib/tools.jar',J8/'jre/lib/rt.jar',J21/'release',J21/'lib/modules',J8/'bin/javap.exe',J8/'bin/javac.exe',J21/'bin/java.exe']:
        pin(p,'measurement JDK context','before-execution')
    for home in [J8,J21]:
        for sub in ['bin/jli.dll','bin/java.dll','bin/server/jvm.dll','jre/bin/java.dll','jre/bin/server/jvm.dll','jre/bin/zip.dll','jre/bin/verify.dll']:
            p=home/sub
            if p.exists(): pin(p,'measurement JDK native context','before-execution')
    for p in sorted((J8/'jre/lib/ext').glob('*.jar')): pin(p,'JDK8 default extension')
    prior=ROOT/'decompiled/roundtrip-candidates/apollo-public-v3'
    old=readjson(prior/'evidence/trials/typed-helpers/strict.compact.json')
    selected=[x for x in old['results'] if x['entry']=='com/lunarclient/apollo/network/NetworkTypes.class']
    save(OWN/'evidence/historical-network-failure.json',dict(source=rel(prior/'evidence/trials/typed-helpers/strict.compact.json'),results=selected,newMeasurement=False))
    for p in [prior/'sources/com/lunarclient/apollo/network/NetworkTypes.java',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v3.md',ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v7/RESULT.md']:
        pin(p,'historical source/failure carry','after-initial-tool-read-before-experiment')
    out=OWN/'evidence/inspection'
    commands=[invoke('javac-version',J8/'bin/javac.exe',['-version'],out),invoke('java-version',J21/'bin/java.exe',['-version'],out),invoke('network-original-javap',J8/'bin/javap.exe',['-classpath',ROOT/'lunar-original.jar','-p','-s','-c','-verbose','com.lunarclient.apollo.network.NetworkTypes'],out)]
    assert all(c['exit']==0 for c in commands)
    parse=parser();target='com/lunarclient/apollo/network/NetworkTypes'
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        names=set(z.namelist());todo=cp_refs(z.read(target+'.class')); found={};missing=set()
        # Exact original member/descriptor/class-constant graph, bounded to Apollo's codec declarations and protobuf.
        while todo:
            n=todo.pop()
            if n==target or n in found or n in missing or n.startswith(('java/','javax/','sun/')): continue
            entry=n+'.class'
            if entry not in names: missing.add(n);continue
            b=z.read(entry); found[n]=b
            # Full reference expansion on protobuf/common/model builders only; no selected implementation enters the view.
            if n.startswith(('com/google/protobuf/','com/lunarclient/apollo/common/','com/lunarclient/apollo/module/packetenrichment/')):
                todo |= cp_refs(b)
            else:
                info=parse(b);todo.update(x for x in [info['parent'],*info['interfaces']] if x)
                for member in info['members']: todo.update(re.findall(r'L([^;]+);',member['descriptor']))
        save(OWN/'evidence/dependency-preflight.json',dict(owner=target,foundEntries=sorted(n+'.class' for n in found),missingClasses=sorted(missing),selectedImplementationExcluded=target not in found,scope='bounded original-only reference graph; not a javac readiness assertion'))
    print(json.dumps(dict(historicalResults=selected,found=len(found),missing=sorted(missing)),indent=2))
TARGET='com/lunarclient/apollo/network/NetworkTypes'
ENTRY=TARGET+'.class'
def prepare():
    pin(OWN/'workflow.py','prepare driver version')
    preflight=readjson(OWN/'evidence/dependency-preflight.json','owned preflight')
    assert preflight['missingClasses']==['lombok/Generated']
    screen=readjson(OWN/'evidence/screen.json','owned novelty screen')
    row=next(x for x in screen['owners'] if x['owner']==TARGET)
    assert not row['reserved'] and [x['entry'] for x in row['classes']]==[ENTRY]
    assert not row['classes'][0]['metadata']['unsupported']
    raw=pin(ROOT/'decompiled/render-complete/raw'/(TARGET+'.java'),'raw source')
    typed=pin(ROOT/'decompiled/roundtrip-candidates/apollo-public-v3/sources'/(TARGET+'.java'),'historical disambiguated source')
    rawdest=OWN/'sources-raw'/(TARGET+'.java');rawdest.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(raw,rawdest)
    src=OWN/'sources'/(TARGET+'.java');src.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(typed,src)
    patch=''.join(difflib.unified_diff(raw.read_text().splitlines(True),src.read_text().splitlines(True),fromfile=rel(raw),tofile=rel(src)))
    (OWN/'evidence/source-repair.patch').write_text(patch,encoding='utf-8')
    # Preserve exact already established type-name repair; no instruction/control-flow hypothesis is introduced.
    rawlines=raw.read_text().splitlines(); typedlines=src.read_text().splitlines()
    changes=[dict(operation=t,raw=rawlines[a:b],prepared=typedlines[c:d]) for t,a,b,c,d in difflib.SequenceMatcher(a=rawlines,b=typedlines).get_opcodes() if t!='equal']
    lombok=pin(ROOT/'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar','genuine local annotation donor')
    entries={};donors=[]
    for donor,selected in [(ROOT/'lunar-original.jar',preflight['foundEntries']),(lombok,['lombok/Generated.class'])]:
        with zipfile.ZipFile(donor) as z:
            names=z.namelist()
            for n in selected:
                assert n!=ENTRY and not n.startswith(TARGET+'$') and n not in entries and names.count(n)==1
                assert not any(x.startswith('META-INF/versions/') and x.endswith('/'+n) for x in names)
                b=z.read(n);entries[n]=b;donors.append(dict(archive=rel(donor),archiveSha256=digest(donor.read_bytes()) if donor==lombok else '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',entry=n,sha256=digest(b),bytes=len(b)))
    view=archive(OWN/'dependencies/genuine-codec-declarations.zip',entries)
    save(OWN/'evidence/declaration-view.json',dict(archive=view,donors=donors,orderedCompilerClasspath=[view['path']],selectedImplementationOverlap=[],duplicateAndMultiReleaseEntriesRejected=True,policy='unchanged exact genuine donor bytes; no stubs, donor-jar append or selected target implementation'))
    selection=dict(schema='apollo-runtime-v10-selection-v1',registeredAtUtc=now(),hypothesisLimit=3,registeredHypotheses=[dict(id=1,owner=TARGET,reason='Fresh genuine declaration-view compilation excludes the selected implementation, authenticates complete source closure; new candidate-only uniform dead-local adaptation is supported by saved eight stack-map-only facts. Historical compile/strict output is not replayed for log recovery.')],optionalSubset=dict(registered=True,eligibleOwners=[],reason='Single owner selected: no independent source-complete subset exists.'),sourceUnits=[dict(owner=TARGET,source=rel(src),compilerInput=rel(src),sourceSha256=digest(src.read_bytes()),rawSource=rel(rawdest),rawSha256=digest(rawdest.read_bytes()),sourceChanges=changes,identifierBridge=None,expectedEntries=[ENTRY],originalSha256=row['classes'][0]['metadata']['sha256'])],excludedKnownFailures=['ApolloManager: unchanged missing Configurate ABI, not searched/retried','ApolloStatsManager: unchanged historical declaration-order failure','ApolloVersionManager: unchanged historical complete owner/switch failure','EventBus/ApolloRequest and newly screened type-annotated owners: frozen oracle cannot resolve; no nested harvesting'],baseline=dict(ordinary=286,adapted=312,distinct=598,source='cycle-v10 coordination README; immutable launch baseline'))
    save(OWN/'selection.json',selection)
    save(OWN/'evidence/preparation.json',dict(atUtc=now(),sourceChanges=changes,rawSnapshotSha256=digest(rawdest.read_bytes()),inputSnapshotSha256=digest(src.read_bytes()),view=view))
    print(json.dumps(dict(prepared=True,owner=TARGET,declarationEntries=len(entries),sourceChanges=len(changes))))
def strict(label,classes,evidence):
    reportpath=BUILD/(label+'-strict.full.json')
    command=invoke('strict',J21/'bin/java.exe',['-Xmx512m','-Djava.io.tmpdir='+str(BUILD),ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','--original',ROOT/'lunar-original.jar','--recompiled',classes,'--output',reportpath],evidence)
    if not reportpath.exists(): return command,None
    data=reportpath.read_bytes();report=json.loads(data);gz=evidence/'strict.full.json.gz';gz.write_bytes(gzip.compress(data,mtime=0));assert gzip.decompress(gz.read_bytes())==data
    save(evidence/'strict.report-pins.json',dict(expandedSha256=digest(data),expandedBytes=len(data),gzipSha256=digest(gz.read_bytes()),completeReadback=True))
    projection={k:v for k,v in report.items() if k!='original_only'};projection['originalOnlyOmission']=dict(count=len(report.get('original_only',[])),fullReport=rel(gz),sha256=digest(data));save(evidence/'strict.selected.json',projection)
    return command,report
def trial():
    pin(OWN/'workflow.py','trial driver version')
    selection=readjson(OWN/'selection.json','registered selection');unit=selection['sourceUnits'][0]
    evidence=OWN/'evidence/hypothesis-1';output=BUILD/'hypothesis-1';assert not evidence.exists() and not output.exists()
    classes=output/'classes';classes.mkdir(parents=True);empty=output/'empty-sourcepath';empty.mkdir()
    src=ROOT/unit['source'];assert digest(src.read_bytes())==unit['sourceSha256']
    snap=evidence/'sources'/(TARGET+'.java');snap.parent.mkdir(parents=True);shutil.copyfile(src,snap)
    args=['-J-Xmx512m','-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',empty,'-classpath',OWN/'dependencies/genuine-codec-declarations.zip','-d',classes,src]
    (evidence/'compiler.expanded.args').write_text('\n'.join('"'+str(x).replace('\\','/')+'"' for x in args)+'\n',encoding='utf-8')
    command=invoke('compiler',J8/'bin/javac.exe',args,evidence)
    emitted={p.relative_to(classes).as_posix():p.read_bytes() for p in classes.rglob('*.class')}
    emittedarchive=archive(evidence/'emitted-classes.zip',emitted);sc=None;report=None
    if emitted: sc,report=strict('hypothesis-1',classes,evidence)
    if emitted: invoke('candidate-javap',J8/'bin/javap.exe',['-classpath',classes,'-p','-s','-c','-verbose',TARGET.replace('/','.')],evidence)
    save(evidence/'trial.json',dict(compiler=command,strict=sc,outputArchive=emittedarchive,expectedEntries=[ENTRY],emittedEntries=sorted(emitted),missing=sorted({ENTRY}-set(emitted)),extra=sorted(set(emitted)-{ENTRY}),sourceSnapshot=dict(path=rel(snap),sha256=digest(snap.read_bytes())),results=(report or {}).get('results',[])))
    print(json.dumps(dict(compilerExit=command['exit'],strictExit=sc and sc['exit'],emitted=len(emitted),results=(report or {}).get('results',[])),indent=2))
def adapt():
    pin(OWN/'workflow.py','adapter driver version')
    prior=readjson(OWN/'evidence/hypothesis-1/trial.json','actual trial')
    assert prior['compiler']['exit']==0 and not prior['missing'] and not prior['extra']
    assert len(prior['results'])==1 and prior['results'][0]['status']=='MISMATCH'
    assert all(x['fact'].endswith('/Code/StackMapTable') for x in prior['results'][0]['differences'])
    evidence=OWN/'evidence/adapted';output=BUILD/'adapted';assert not evidence.exists() and not output.exists();output.mkdir(parents=True);evidence.mkdir(parents=True)
    toolroot=ROOT/'decompiled/roundtrip-candidates/apollo-contracts-v6'
    toolsource=pin(toolroot/'tools/source/PruneDeadFrameLocals.java','unchanged existing adapter source')
    assert digest(toolsource.read_bytes())=='432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'
    tooljar=pin(toolroot/'tools/unchanged-precompiled-tools.jar','unchanged existing precompiled adapter')
    asms=[pin(toolroot/'dependencies'/n,'local genuine ASM') for n in ['asm-9.8.jar','asm-analysis-9.8.jar','asm-tree-9.8.jar']]
    inputdir=output/'compiler-input';inputdir.mkdir()
    with zipfile.ZipFile(OWN/'evidence/hypothesis-1/emitted-classes.zip') as z:
        assert z.namelist()==[ENTRY];b=z.read(ENTRY)
    assert digest(b)==prior['results'][0]['recompiled_sha256'];p=inputdir/ENTRY;p.parent.mkdir(parents=True);p.write_bytes(b)
    snapshot=output/'input.tsv'
    c0=invoke('snapshot',J21/'bin/java.exe',['-Xmx512m','-cp',';'.join(map(str,[tooljar,*asms])),'PruneDeadFrameLocals','--snapshot','--input',inputdir,'--report',snapshot],evidence)
    if snapshot.exists(): shutil.copyfile(snapshot,evidence/'input.tsv')
    assert c0['exit']==0
    classes=output/'classes';reportpath=output/'pruning.json'
    c1=invoke('prune',J21/'bin/java.exe',['-Xmx512m','-cp',';'.join(map(str,[tooljar,*asms])),'PruneDeadFrameLocals','--input',inputdir,'--expect-input',snapshot,'--source',toolsource,'--encoding','compact','--output',classes,'--report',reportpath],evidence)
    if reportpath.exists(): shutil.copyfile(reportpath,evidence/'pruning.json')
    emitted={p.relative_to(classes).as_posix():p.read_bytes() for p in classes.rglob('*.class')} if classes.exists() else {}
    stage=archive(evidence/'whole-stage-output.zip',emitted)
    save(evidence/'stage.json',dict(snapshot=c0,adapter=c1,archive=stage,inputSha256=digest(b),originalProvidedToAdapter=False,classification='adapted'))
    if c1['exit']!=0 or set(emitted)!={ENTRY}: print(json.dumps(dict(adapterExit=c1['exit'],emitted=len(emitted))));return
    # Execute only the sealed inspection function definition, without its scope-specific imports/main.
    helper=pin(ROOT/'decompiled/roundtrip-candidates/apollo-runtime-v8/inspect_bytes.py','independent static byte-preservation helper','after-initial-tool-read-before-execution')
    tree=ast.parse(helper.read_text());fn=next(n for n in tree.body if isinstance(n,ast.FunctionDef) and n.name=='projection');ns=dict(struct=struct,binarysha=digest)
    exec(compile(ast.Module(body=[fn],type_ignores=[]),str(helper),'exec'),ns)
    a=ns['projection'](b);c=ns['projection'](emitted[ENTRY])
    assert a['constantPoolPrefixSha256']==c['constantPoolPrefixSha256'] and a['nonStackMapProjectionSha256']==c['nonStackMapProjectionSha256'] and a['methods']==c['methods']
    save(evidence/'independent-preservation.json',dict(atUtc=now(),helper=rel(helper),helperSha256=digest(helper.read_bytes()),function='projection',input=a,output=c,constantPoolBytesUnchanged=True,instructionsMaximaExceptionTablesUnchanged=True,allNonStackMapBytesUnchanged=True,inspectionOnly=True))
    command,report=strict('adapted',classes,evidence)
    invoke('candidate-javap',J8/'bin/javap.exe',['-classpath',classes,'-p','-s','-c','-verbose',TARGET.replace('/','.')],evidence)
    save(evidence/'strict-result.json',dict(command=command,results=(report or {}).get('results',[]),summary={k:(report or {}).get(k) for k in ['selected','matched','mismatched','unresolved','selected_scope_matches']}))
    print(json.dumps(dict(adapterExit=c1['exit'],strictExit=command['exit'],results=(report or {}).get('results',[])),indent=2))
if __name__=='__main__':
    {'screen':screen,'inspect':inspect,'prepare':prepare,'trial':trial,'adapt':adapt}[sys.argv[1] if len(sys.argv)>1 else 'screen']()
