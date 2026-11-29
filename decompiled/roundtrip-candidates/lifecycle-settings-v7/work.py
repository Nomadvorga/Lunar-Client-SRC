"""Owned, offline lifecycle-settings-v7 evidence operations; never executes client code."""
from pathlib import Path
import hashlib, json, os, subprocess, sys, zipfile, datetime, struct

OWN=Path(__file__).resolve().parent
ROOT=OWN.parents[2]
EV=OWN/'evidence'
BUILD=ROOT/'fabric-mod/build/lifecycle-settings-v7-proof'
RAW=ROOT/'decompiled/render-complete/raw'
TOOLS=ROOT/'fabric-mod/tools/deobfuscation'
DOC=ROOT/'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v7.md'
P='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
S=P+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
J17=Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21=Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(p):
    h=hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda:f.read(1048576),b''): h.update(b)
    return h.hexdigest()
def rel(p):
    p=Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def pin(p): return dict(path=rel(p),sha256=sha(p),bytes=Path(p).stat().st_size)
def read(p): return json.loads(Path(p).read_text(encoding='utf-8-sig'))
def save(p,x):
    p=Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    with p.open('x',encoding='utf-8',newline='\n') as f: json.dump(x,f,indent=2); f.write('\n')
def text(p,x):
    p=Path(p); p.parent.mkdir(parents=True,exist_ok=True)
    with p.open('x',encoding='utf-8',newline='\n') as f:f.write(x)
def checked(pins):
    for p in pins: assert sha(ROOT/p['path'])==p['sha256'],p['path']
def command(label,args,inputs=(),allowed=(0,),role='tool'):
    receipt=EV/'commands'/(label+'.json'); assert not receipt.exists(), 'No replay: '+label
    args=list(map(str,args)); r=dict(started=now(),status='STARTED',role=role,argv=args,cwd=rel(ROOT),inputs=[pin(p) for p in inputs])
    save(receipt,r)
    try:
        c=subprocess.run(args,cwd=ROOT,capture_output=True,timeout=240)
        text(EV/'commands'/(label+'.stdout.log'),c.stdout.decode('utf-8',errors='replace'))
        text(EV/'commands'/(label+'.stderr.log'),c.stderr.decode('utf-8',errors='replace'))
        r.update(status='COMPLETED',finished=now(),exit_code=c.returncode)
    except Exception as e:
        r.update(status='INTERRUPTED',finished=now(),error=repr(e)); receipt.write_text(json.dumps(r,indent=2)+'\n'); raise
    receipt.write_text(json.dumps(r,indent=2)+'\n',encoding='utf-8')
    checked(r['inputs']); print(label,c.returncode,flush=True)
    assert c.returncode in allowed,label
    return r
def setup():
    assert not EV.exists() and not BUILD.exists()
    EV.mkdir(); BUILD.mkdir(parents=True)
    roots=[ROOT/('decompiled/roundtrip-candidates/'+n) for n in ['lifecycle','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','lifecycle-settings-v6']]
    roots += [RAW/P]
    files={p for r in roots for p in r.rglob('*') if p.is_file()}
    docs=['lifecycle','lifecycle-v2','lifecycle-v3','lifecycle-v4','lifecycle-v5','lifecycle-settings-v6','config-store-v6','config-v5','SIXTH-CYCLE']
    files.update(ROOT/('fabric-mod/docs/deobfuscation/roundtrip/'+n+'.md') for n in docs)
    files.update([ROOT/'lunar-original.jar',ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json',ROOT/'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md'])
    inputs=read(ROOT/'decompiled/roundtrip-candidates/lifecycle-settings-v6/evidence/inputs.json')
    for k in ('dependencies','asm','executables'): checked(inputs[k]); files.update(ROOT/p['path'] for p in inputs[k])
    for n in ('RecoveredClassVerifier','CompilationNamespaceView','RestoreSyntheticMethodNames','PruneDeadFrameLocals'): files.add(TOOLS/(n+'.java'))
    for j in (J17,J21): files.update(j/n for n in ('release','lib/modules','lib/jrt-fs.jar','bin/server/jvm.dll'))
    files.add(Path(sys.executable))
    assert all(p.is_file() for p in files)
    save(EV/'protected-before.json',dict(timing='Before substantive discovery and all target/helper experiments; earlier instructions/docs read only',at=now(),roots=[rel(r) for r in roots],files=[pin(p) for p in sorted(files)]))
    save(EV/'inputs.json',inputs)
    print('Protected',len(files),'files')
Q='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
def discover():
    extra=list((RAW/Q).rglob('*.java'))
    extra += [ROOT/'decompiled/roundtrip-candidates/lifecycle-v2/cycle.py',ROOT/'fabric-mod/docs/deobfuscation/roundtrip/apollo-public.md']
    save(EV/'protected-extra-before.json',dict(at=now(),timing='Raw generic settings sources previously read for triage; pin before substantive tests. Prior driver inspected read-only.',files=[pin(p) for p in sorted(set(extra))]))
    accepted={r['entry'] for r in read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')['classes']}
    rows=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        assert len(z.namelist())==len(set(z.namelist()))
        for p in sorted((RAW/Q).glob('*.java')):
            owner=p.relative_to(RAW).as_posix()[:-5]
            entries=[n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class')]
            facts=[]
            for n in entries:
                b=z.read(n)
                facts.append(dict(entry=n,sha256=hashlib.sha256(b).hexdigest(),accepted=n in accepted,major=struct.unpack_from('>H',b,6)[0],
                    conservative_unsupported_utf8_markers=[x for x in ('RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations','Record') if x.encode() in b]))
            rows.append(dict(source=pin(p),owner=owner,entries=facts))
        historical_prefix=sorted(n for n in z.namelist() if n.startswith('com/lunarclient/apollo/mods/impl/') and n.endswith('.class'))
    save(EV/'discovery.json',dict(method='Inert original ZIP byte inspection. Attribute-name UTF8 marker screen is conservative triage only; unchanged strict verifier is authoritative.',units=rows,
        historical92_safe_superset=dict(prefix='com/lunarclient/apollo/mods/impl/',entries=historical_prefix,count=len(historical_prefix),reason='All historical metadata-restored holders reside here per protected apollo-public.md; exclude the entire prefix, including any additional classes.')))
    for r in rows: print(r['source']['path'].split('/')[-1],[(x['accepted'],x['conservative_unsupported_utf8_markers']) for x in r['entries']])
def cp(): return os.pathsep.join([str(BUILD/'tools')]+[str(ROOT/p['path']) for p in read(EV/'inputs.json')['asm']])
def prepare():
    checked(read(EV/'protected-before.json')['files']); checked(read(EV/'protected-extra-before.json')['files'])
    for n in ('tools','empty-sourcepath'): (BUILD/n).mkdir()
    for label,exe in [('javac17-version',J17/'bin/javac.exe'),('java21-version',J21/'bin/java.exe')]: command(label,[exe,'-version'],[exe],role='environment-version')
    helpers=[TOOLS/(n+'.java') for n in ('RecoveredClassVerifier','CompilationNamespaceView','RestoreSyntheticMethodNames','PruneDeadFrameLocals')]
    asm=[ROOT/p['path'] for p in read(EV/'inputs.json')['asm']]
    command('compile-unchanged-helpers',[J17/'bin/javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-classpath',os.pathsep.join(map(str,asm)),'-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools']+helpers,helpers+asm+[J17/'bin/javac.exe'],role='helper-compiler')
    save(EV/'helper-classes.json',[pin(p) for p in sorted((BUILD/'tools').rglob('*.class'))])
def snapshot(label,units,reason):
    rows=[]; accepted={r['entry'] for r in read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json')['classes']}
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        for unit in units:
            owner=Q+'/'+unit; p=RAW/(owner+'.java'); dst=OWN/'sources'/label/(owner+'.java')
            dst.parent.mkdir(parents=True,exist_ok=True); dst.write_bytes(p.read_bytes())
            entries=sorted(n for n in z.namelist() if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class'))
            assert entries and not set(entries)&accepted and all(not n.startswith('com/lunarclient/apollo/mods/impl/') for n in entries)
            rows.append(dict(owner=owner,raw=pin(p),source=pin(dst),byte_identical=True,originals=[dict(entry=n,sha256=hashlib.sha256(z.read(n)).hexdigest()) for n in entries]))
    save(OWN/(label+'-selection.json'),dict(hypothesis=reason,units=rows,maximum_target_hypotheses=3,optional_final_complete_subset=1,selected_entries=[r['entry'] for u in rows for r in u['originals']]))
    return rows
def verify(label,folder):
    files=sorted(folder.rglob('*.class')); assert files
    full=BUILD/(label+'-strict-full.json')
    command(label+'-strict',[J21/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',folder,'--output',full],[ROOT/'lunar-original.jar',TOOLS/'RecoveredClassVerifier.java']+files,allowed=(0,1),role='strict-oracle')
    r=read(full)
    assert sorted(x['entry'] for x in r['results'])==sorted(p.relative_to(folder).as_posix() for p in files)
    save(EV/(label+'-strict.json'),dict(full_report=pin(full),original_only_projection_omitted=True,**{k:v for k,v in r.items() if k!='original_only'}))
    print(label,{k:r[k] for k in ('selected','matched','mismatched','unresolved')},flush=True)
    return r
def compile_scope(label,rows,deps,compiler_sources=None,options=()):
    out=BUILD/label/'raw'; out.mkdir(parents=True)
    sources=compiler_sources or [ROOT/r['source']['path'] for r in rows]
    invocation=command(label+'-target-compiler',[J17/'bin/javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',*options,'-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,deps)),'-d',out]+sources,sources+deps+[J17/'bin/javac.exe'],allowed=(0,1),role='target-source-compiler')
    files=sorted(out.rglob('*.class')); emitted=[p.relative_to(out).as_posix() for p in files]
    expected=sorted(r['entry'] for u in rows for r in u['originals'])
    assert all(any(n==u['owner']+'.class' or n.startswith(u['owner']+'$') for u in rows) for n in emitted),'Unexpected source ownership'
    save(EV/(label+'-emitted.json'),dict(compiler_exit=invocation['exit_code'],sources=[pin(p) for p in sources],expected_original_closure=expected,emitted=[dict(entry=p.relative_to(out).as_posix(),**pin(p)) for p in files],complete_output_set=sorted(emitted)==expected,no_implicit_sources=True,all_failed_scopes_retained=True))
    if files: verify(label+'-raw',out)
    return invocation
def trial01():
    units=['CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','HRCICCIHHCRCROOIHHCIIHRHOIHOOI','ICOIIRIRRICCHHCCHRIHCHIROCOOHO','IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH']
    rows=snapshot('trial-01',units,'Previously uncompiled complete generic settings flag/scope/category/force-state enums plus JSON load/save-priority contract. Unchanged raw sources, original binary dependencies, actual JDK17 ordinary javac lowering; no alias/filter/transform.')
    deps=[ROOT/p['path'] for p in read(EV/'inputs.json')['dependencies']]
    compile_scope('trial-01',rows,deps)
def inspect02():
    names=['ICOIIRIRRICCHHCCHRIHCHIROCOOHO','HRHHIHCRCCIORIOOIIHROOIIRHIOHH','RCORHCHCCORHIOICHIHCOOHHHOOHHH','OCOIRIOIHHHOOIRICRIOCRORIIOROI']
    for n in names:
        command('original-'+n+'-javap',[J17/'bin/javap.exe','-v','-p','-c','-s','-classpath',ROOT/'lunar-original.jar',(Q+'/'+n).replace('/','.')],[J17/'bin/javap.exe',ROOT/'lunar-original.jar'],role='static-disassembly')
def trial02():
    units=['ICOIIRIRRICCHHCCHRIHCHIROCOOHO','HRHHIHCRCCIORIOOIIHROOIIRHIOHH','RCORHCHCCORHIOICHIHCOOHHHOOHHH','OCOIRIOIHHHOOIRICRIOCRORIIOROI']
    rows=snapshot('trial-02',units,'New full date-setting/enum-setting renderer factories and reactive label setting, with source-restored supported constructor parameter annotation on the settings category. Disable javac lambda deduplication because original reactive label has two distinct synthetic callback methods and constructor BootstrapMethods bindings. Original binary dependencies only; no namespace change.')
    sources=[]; edits=[]
    for r in rows:
        p=ROOT/r['source']['path']; s=p.read_text(encoding='utf-8')
        if r['owner'].endswith('/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'):
            old='private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string2,'
            a='com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH'
            new='private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@'+a+'(ICCOICCHHHCRRRCCOIIRRCIORIOOHO='+a+'.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string2,'
            assert s.count(old)==1; s=s.replace(old,new)
            edits.append(dict(owner=r['owner'],old=old,new=new,reason='Original javap constructor RuntimeInvisibleParameterAnnotations parameter 0 names exactly SETTING; supported declaration metadata absent from CFR source. This also restores genuine referenced annotation enum InnerClasses entry.',original_disassembly=pin(EV/'commands/original-ICOIIRIRRICCHHCCHRIHCHIROCOOHO-javap.stdout.log')))
        dst=OWN/'compiler-sources/trial-02'/(r['owner']+'.java'); text(dst,s); sources.append(dst)
    save(EV/'trial-02-source-justification.json',dict(edits=edits,unchanged_executable_statements=True,compiler_sources=[pin(p) for p in sources],no_dedup_reason='Original reactive label disassembly has private synthetic RHOIIIICRIIICCHOHCROCORCCCHCII and RROCOOIHCRCOOHOCRICCHRIOCHHICI, both (String)String, independently referenced by its two constructors.',original_label_disassembly=pin(EV/'commands/original-OCOIRIOIHHHOOIRICRIOCRORIIOROI-javap.stdout.log')))
    deps=[ROOT/p['path'] for p in read(EV/'inputs.json')['dependencies']]
    compile_scope('trial-02',rows,deps,sources,['-XDdeduplicateLambdas=false'])
def trial03():
    checked(read(EV/'protected-before.json')['files']); checked(read(EV/'protected-extra-before.json')['files'])
    aliases=['com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
    bindings=[]
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        names=z.namelist()
        for i,n in enumerate(aliases):
            witness=next(e for e in names if e.startswith(n+'/') and e.endswith('.class'))
            bindings.append(dict(original=n,temporary='lifecyclesettingsv7/compiler/view'+str(i)+'/'+n.rsplit('/',1)[1],originalClassSha256=hashlib.sha256(z.read(n+'.class')).hexdigest()))
            assert witness
    save(OWN/'namespace.json',dict(schemaVersion=1,originalJarSha256=sha(ROOT/'lunar-original.jar'),aliases=bindings,visibility=[]))
    command('build-namespace-view',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'CompilationNamespaceView','build-view','--config',OWN/'namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS/'CompilationNamespaceView.java'],[ROOT/'lunar-original.jar',OWN/'namespace.json',TOOLS/'CompilationNamespaceView.java'],role='new-compiler-namespace-view')
    for name in ('summary.json','artifacts.json'):
        text(EV/('namespace-'+name),(BUILD/'namespace'/name).read_text(encoding='utf-8'))
    with zipfile.ZipFile(OWN/'namespace-audit.zip','x',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:z.write(BUILD/'namespace/audit.jsonl','audit.jsonl')
    with zipfile.ZipFile(OWN/'namespace-audit.zip') as z: assert z.testzip() is None and hashlib.sha256(z.read('audit.jsonl')).hexdigest()==sha(BUILD/'namespace/audit.jsonl')
    previous=read(OWN/'trial-02-selection.json'); rows=snapshot('trial-03',[r['owner'].split('/')[-1] for r in previous['units']], 'Last material hypothesis: exact original two-type namespace aliases remove real class/package collisions, and restore the original Enum<T> & setting-choice contract bound. Retain trial02 supported category annotation and no-dedup option, with all executable source statements unchanged.')
    sources=[]; patches=[]
    for r in rows:
        src=OWN/'compiler-sources/trial-02'/(r['owner']+'.java'); s=src.read_text(encoding='utf-8')
        if r['owner'].endswith('/RCORHCHCCORHIOICHIHCOOHHHOOHHH'):
            old='<T extends Enum<T>>'; new='<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR>'
            assert s.count(old)==1; s=s.replace(old,new)
            patches.append(dict(owner=r['owner'],old=old,new=new,reason='Original class Signature explicitly includes the interface intersection bound; preserves original erasure and restores genuine superclass ABI.',original_disassembly=pin(EV/'commands/original-RCORHCHCCORHIOICHIHCOOHHHOOHHH-javap.stdout.log')))
        dst=OWN/'compiler-sources/trial-03'/(r['owner']+'.java'); text(dst,s); sources.append(dst)
    save(EV/'trial-03-source-justification.json',dict(patches=patches,compiler_sources=[pin(p) for p in sources],changes_in_executable_statements=False,source_alias_import_changes=[],namespace=pin(OWN/'namespace.json'),previous_zero_output_failure=pin(EV/'trial-02-emitted.json')))
    deps=[BUILD/'namespace/view.jar']+[ROOT/p['path'] for p in read(EV/'inputs.json')['dependencies'] if p['path']!='lunar-original.jar']
    compile_scope('trial-03',rows,deps,sources,['-XDdeduplicateLambdas=false'])
def final_subset():
    failure=read(EV/'trial-03-emitted.json'); assert failure['compiler_exit']==1
    chosen={'ICOIIRIRRICCHHCCHRIHCHIROCOOHO','OCOIRIOIHHHOOIRICRIOCRORIIOROI'}
    previous=read(OWN/'trial-03-selection.json')
    rows=[u for u in previous['units'] if u['owner'].split('/')[-1] in chosen]
    sources=[OWN/'compiler-sources/trial-03'/(u['owner']+'.java') for u in rows]
    save(OWN/'final-subset-selection.json',dict(registration_time=now(),kind='Optional complete adapted subset, preregistered before compiler invocation; no ordinary coordinator record',units=rows,compiler_sources=[pin(p) for p in sources],selected_entries=[r['entry'] for u in rows for r in u['originals']],
        excluded_failed_units=[u['owner'] for u in previous['units'] if u not in rows],source_changes_from_trial03=[],compiler_option_changes_from_trial03=[],dependencies_unchanged_from_trial03=True,reason='Inherited member type HHIICH...$CIOO... shadows imported renderer context in date/enum setting units. Neither is repaired or retried after three-hypothesis limit. Complete category and reactive label sources have no failing diagnostics. All failed scope records retained.'))
    deps=[BUILD/'namespace/view.jar']+[ROOT/p['path'] for p in read(EV/'inputs.json')['dependencies'] if p['path']!='lunar-original.jar']
    compile_scope('final-subset',rows,deps,sources,['-XDdeduplicateLambdas=false'])
def inspect_final():
    assert read(EV/'commands/final-subset-target-compiler.json')['exit_code']==0
    for p in sorted((BUILD/'final-subset/raw').rglob('*.class')):
        command('final-raw-'+p.stem+'-javap',[J17/'bin/javap.exe','-v','-p','-c','-s',p],[J17/'bin/javap.exe',p],role='static-disassembly')
def adapt_final():
    raw=BUILD/'final-subset/raw'; restored=BUILD/'final-subset/restored'
    assert read(EV/'commands/final-subset-target-compiler.json')['exit_code']==0
    command('final-subset-inverse-types',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'CompilationNamespaceView','restore','--config',OWN/'namespace.json','--input',raw,'--output',restored,'--tool-source',TOOLS/'CompilationNamespaceView.java'],[OWN/'namespace.json',TOOLS/'CompilationNamespaceView.java']+sorted(raw.rglob('*.class')),role='candidate-only-type-restoration')
    for name in ('summary.json','artifacts.json','audit.jsonl'): text(EV/('final-subset-restored-'+name),(restored/name).read_text(encoding='utf-8'))
    folder=restored/'classes'; verify('final-subset-restored',folder)
    owner=Q+'/OCOIRIOIHHHOOIRICRIOCRORIIOROI'; desc='(Ljava/lang/String;)Ljava/lang/String;'
    rules=[('lambda$new$0','RHOIIIICRIIICCHOHCROCORCCCHCII'),('lambda$new$1','RROCOOIHCRCOOHOCRICCHRIOCHHICI')]
    spec=['synthetic-method-names-v1']
    for p in sorted(folder.rglob('*.class')): spec.append('\t'.join(['class',p.relative_to(folder).as_posix()[:-6],sha(p)]))
    for old,new in rules: spec.append('\t'.join(['method',owner,old,new,desc,'1002']))
    text(OWN/'final-synthetic-names.tsv','\n'.join(spec)+'\n')
    save(EV/'final-synthetic-name-provenance.json',dict(rules=[dict(owner=owner,old=old,new=new,descriptor=desc,access='0x1002') for old,new in rules],
        original=pin(EV/'commands/original-OCOIRIOIHHHOOIRICRIOCRORIIOROI-javap.stdout.log'),candidate=pin(EV/'commands/final-raw-OCOIRIOIHHHOOIRICRIOCRORIIOROI-javap.stdout.log'),
        reason='Match constructor BootstrapMethods callsite 0 for (String,String,Boolean,BooleanSupplier) and callsite 1 for (String,String,Boolean). Both exact private synthetic instance (String)String callbacks have the same candidate-source body and distinct original method identities. Preserve both emitted callbacks with explicit javac no-dedup. Tool reads only candidate inputs and pinned declarative mapping; no original code/frames provided.'))
    named=BUILD/'final-subset/named'
    command('final-subset-restore-synthetic-names',[J21/'bin/java.exe','-Xmx768m','-cp',cp(),'RestoreSyntheticMethodNames',folder,OWN/'final-synthetic-names.tsv',named,EV/'final-synthetic-name-audit.json'],sorted(folder.rglob('*.class'))+[OWN/'final-synthetic-names.tsv',TOOLS/'RestoreSyntheticMethodNames.java'],role='candidate-only-synthetic-name-restoration')
    verify('final-subset-named',named)
if __name__=='__main__': globals()[sys.argv[1]]()
