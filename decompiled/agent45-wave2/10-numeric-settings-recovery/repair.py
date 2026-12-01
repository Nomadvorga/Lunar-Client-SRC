"""Witnessed source repairs and genuine compiler namespace view setup."""
from run import *
from class_headers import header

def setup_view():
    inputs = load(BASE/'lifecycle-settings-v7/evidence/inputs.json')
    asm = [ROOT/r['path'] for r in inputs['asm']]
    for p in asm: pin(p, 'existing local ASM dependency for offline adapters')
    tools = []
    for name in ['CompilationNamespaceView','PruneDeadFrameLocals']:
        p = ROOT/'fabric-mod/tools/deobfuscation'/(name+'.java')
        b = pin(p,'existing unchanged offline helper')
        dst = OWN/'tools'/p.name; dst.write_bytes(b); tools.append(dst)
    assert native('compile-view-tools',[JDK/'bin/javac.exe','--release','17','-g:none','-proc:none','-implicit:none','-classpath',os.pathsep.join(map(str,asm)),
        '-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'view-tools']+tools)==0
    cp = os.pathsep.join([str(BUILD/'view-tools')]+list(map(str,asm)))
    original = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    temporary = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/Task10ListenerContract'
    base = Q+'/HHIICHROIRHHCIRCIIOCOOHICCRIOC'
    config = dict(schemaVersion=1,originalJarSha256=sha((ROOT/'lunar-original.jar').read_bytes()),aliases=[],visibility=[],classEntries=[])
    plan = load(OWN/'compiler-inputs.json')
    config['classEntries'] = sorted(r['entry'] for r in plan['suppliers'] if r['container']=='lunar-original.jar')
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as z:
        config['aliases']=[dict(original=original,temporary=temporary,originalClassSha256=sha(z.read(original+'.class')))]
        f=header(z.read(base+'.class'))
        for name,desc in [('CCIHRCIHIIRIRCCRORROORHRRRICCC','(Ljava/lang/Object;)V'),('CRRRHIIOROHIIOHRHHHRHOHIHCROHC','(Ljava/lang/Object;Ljava/lang/String;)V')]:
            assert len([m for m in f['members'] if m['name']==name and m['descriptor']==desc and m['access']==0x1001])==1
            config['visibility'].append(dict(owner=base,name=name,descriptor=desc,expectedOriginalClassSha256=sha(z.read(base+'.class'))))
    save(OWN/'namespace-config.json',config)
    assert native('build-namespace-view',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'CompilationNamespaceView','build-view','--config',OWN/'namespace-config.json',
        '--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace-view','--tool-source',OWN/'tools/CompilationNamespaceView.java'])==0
    folder_archive('namespace-view',BUILD/'namespace-view')
    save(OWN/'view-context.json',dict(helper_classpath=cp,asm=[dict(path=rel(p),sha256=sha(p.read_bytes())) for p in asm],
        namespace_view=rel(BUILD/'namespace-view/view.jar'),config=rel(OWN/'namespace-config.json'),
        selected_implementations_in_view=False, original_namespace_restoration_required=True,
        dependency_visibility_only='Two existing public synthetic base bridges are visible only to compiler lookup. No generated flags are changed by namespace helper.'))

def repaired_sources():
    patches=[]
    for i,n in enumerate(OWNERS):
        p=OWN/'sources/raw'/(n+'.java'); raw=p.read_text(); s=raw
        if i==0:
            s=s.replace('<T extends Number>','<T extends Number & Comparable<T>>',1)
            bridge='''    @Override
    public /* synthetic */ void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object object) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Number)object);
    }
'''
            assert s.count(bridge)==1; s=s.replace(bridge,'')
            s=s.replace('public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2) {','@Override\n    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(T t2) {')
            s=s.replace('this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(', 'this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.<T>OOOIOHCCCRHHIIRHHIORRIOIRORICO(')
            s=s.replace('super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Float.valueOf(f))','super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Float.valueOf(f))')
            s=s.replace('super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(d)','super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Double.valueOf(d))')
            s=s.replace('return Codec.', 'return (Codec<T>)(Codec<?>)Codec.')
            utility='com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
            s=s.replace('return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.', 'return (Codec<T>)(Codec<?>)'+utility+'.')
            old=next(x for x in s.splitlines() if 'Number number = clazz ==' in x)
            new='''        Number number;
        if (clazz == Integer.class) {
            number = Integer.valueOf((int)Math.round(d));
        } else if (clazz == Float.class) {
            number = Float.valueOf(d.floatValue());
        } else if (clazz == Byte.class) {
            number = Byte.valueOf((byte)Math.round(d));
        } else if (clazz == Long.class) {
            number = Long.valueOf(Math.round(d));
        } else if (clazz == Short.class) {
            number = Short.valueOf((short)Math.round(d));
        } else {
            number = d;
        }'''
            s=s.replace(old,new)
            reason='Original Signature restores Comparable<T> bound (original javap line1383); offsets17-115 in numeric conversion witness branch-local stores; original numeric setter descriptor (Number)V and Object bridge require a compiler method-name view. Erasure-only casts restore lost type information; utility fully qualified against inherited nested-name shadowing.'
        else:
            start=s.index('    @Override\n    @CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(',s.index('public void OOOIOHCCCRHHIIRHHIORRIOIRORICO'))
            s=s[:start]+s[s.index('\n}',start):]
            s=s.replace('public Boolean CRROCOHOCHOCHHCOCRCRHCOROOIIIR()', '@Override\n    public Boolean get()')
            ap='com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.'
            s=s.replace('@CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(', '@'+ap+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(')
            s=s.replace('=CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DYNAMICLISTENER_ISENABLED', '='+ap+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DYNAMICLISTENER_ISENABLED')
            reason='Original Boolean getter and synthetic Object get() dispatch witness a covariant bridge. Compile the implementation under get() and retain an explicit method-identity bridge for later restoration; original listener annotation owner and enum qualified to avoid inherited nested-name shadowing. Namespace view removes unrelated interface/package collision.'
        dst=OWN/'sources/repaired01'/(n+'.java'); dst.parent.mkdir(parents=True,exist_ok=True); dst.write_text(s,encoding='utf8',newline='\n')
        patches.append(dict(owner=n,raw_sha256=sha(p.read_bytes()),repaired_sha256=sha(dst.read_bytes()),reason=reason,
            diff=''.join(difflib.unified_diff(raw.splitlines(True),s.splitlines(True),fromfile='raw',tofile='repaired01'))))
    save(OWN/'source-repairs.json',dict(units=patches, compiler_identity_view=True,
        warning='Compiler source method names differ for two non-synthetic implementations solely to recreate javac bridges. Raw outputs cannot qualify as original identities; all restored names, flags and strict comparisons must be explicit.'))

def inherited_api():
    context=load(OWN/'view-context.json')
    cp=context['helper_classpath']
    source=OWN/'tools/Task10MethodView.java'; pin(source,'new exact method-name adapter source')
    assert native('compile-method-view',[JDK/'bin/javac.exe','--release','17','-g:none','-proc:none','-implicit:none','-classpath',cp,
        '-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'view-tools',source])==0
    base=Q+'/HHIICHROIRHHCIRCIIOCOOHICCRIOC'
    assert native('witness-parent-javap',[JDK/'bin/javap.exe','-v','-p','-c','-s','-classpath',ROOT/'lunar-original.jar',base.replace('/','.')])==0
    declarations=[('COIRICIRIIORIRCORHOHICHOHHHRHO','CCIHRCIHIIRIRCCRORROORHRRRICCC','(L'+base+';)V'),
        ('OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','(L'+base+';Ljava/lang/String;)V')]
    with zipfile.ZipFile(BUILD/'namespace-view/view.jar') as z:
        b=z.read(base+'.class'); f=header(b)
        lines=['class\t'+n+'\t'+sha(z.read(n)) for n in sorted(z.namelist())]
        for old,new,desc in declarations:
            assert len([m for m in f['members'] if m['name']==old and m['descriptor']==desc and m['access']==1])==1
            lines.append('\t'.join(['method',base,old,new,desc,'0001','0001']))
    mapping=OWN/'inherited-api-map.tsv'; mapping.write_text('\n'.join(lines)+'\n',encoding='utf8')
    save(OWN/'inherited-api-preregistration.json',dict(at=now(),scope='compiler dependency view only; never compared as recovered output',
        mappings=declarations,reason='Original parent bridge bodies dispatch CCI(Object) to COIR(HHI) and CRRR(Object,String) to OOCO(HHI,String). Restore the implementation names in compiler lookup so javac recognizes inherited generic interface fulfillment. No new methods or bodies, flags, signatures, fields, exceptions or type relationships.',
        direct_target_calls_to_renamed_parent_tuples=False, qualified_dependency_view=True))
    assert native('inherited-api-view',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'Task10MethodView','jar',BUILD/'namespace-view/view.jar',mapping,
        BUILD/'inherited-api-view.jar',OWN/'inherited-api-audit.tsv'])==0
    archive('inherited-api-view',{'inherited-api-view.jar':(BUILD/'inherited-api-view.jar').read_bytes()})
    for n in OWNERS:
        src=OWN/'sources/repaired01'/(n+'.java'); dst=OWN/'sources/repaired02'/(n+'.java'); dst.parent.mkdir(parents=True,exist_ok=True); dst.write_bytes(src.read_bytes())

def restore_candidate(label):
    context=load(OWN/'view-context.json'); cp=context['helper_classpath']
    raw=BUILD/label/'classes'
    assert load(OWN/(label+'-emissions.json'))['compiler_exit']==0
    assert native(label+'-namespace-restore',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'CompilationNamespaceView','restore','--config',OWN/'namespace-config.json',
        '--input',raw,'--output',BUILD/(label+'-namespace-restored'),'--tool-source',OWN/'tools/CompilationNamespaceView.java'])==0
    restored=BUILD/(label+'-namespace-restored')/'classes'
    folder_archive(label+'-namespace-restored',BUILD/(label+'-namespace-restored'))
    rules=[(OWNERS[0],'RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(Ljava/lang/Number;)V','0001','0001'),
        (OWNERS[0],'lambda$new$0','HOORRIIIRORRORHRCIRCRCHROICCCC','()Z','100a','100a'),
        (OWNERS[0],'RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','RCOOHCHOIROIOIOHIOHIHIOOIRHOOR','(Ljava/lang/Object;)V','1041','1001'),
        (OWNERS[1],'get','CRROCOHOCHOCHHCOCRCRHCOROOIIIR','()Ljava/lang/Boolean;','0001','0001'),
        (OWNERS[1],'get','get','()Ljava/lang/Object;','1041','1001')]
    lines=['class\t'+p.relative_to(restored).as_posix()+'\t'+sha(p.read_bytes()) for p in sorted(restored.rglob('*.class'))]
    lines+=['\t'.join(['method']+list(r)) for r in rules]
    mapping=OWN/(label+'-candidate-map.tsv'); mapping.write_text('\n'.join(lines)+'\n',encoding='utf8')
    save(OWN/(label+'-candidate-preregistration.json'),dict(at=now(),mappings=rules,
        witness_numeric='commands/original-0-javap/stdout.log:846-948,1360-1388',
        witness_boolean='commands/original-1-javap/stdout.log',
        qualification='Adapted only: exact method identity and two ACC_BRIDGE removals match original declarations. No original code/frame input to adapter; inverse canonical candidate equality required. No raw-javac ordinary claim.'))
    out=BUILD/(label+'-identity-restored')
    assert native(label+'-identity-restore',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'Task10MethodView','dir',restored,mapping,out,OWN/(label+'-candidate-audit.tsv')])==0
    folder_archive(label+'-identity-restored',out)
    report=OWN/(label+'-restored-strict.json')
    code=native(label+'-restored-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',out,'--output',report])
    d=json.loads(report.read_text()); print('restored strict',code,{k:d[k] for k in ['selected','matched','mismatched','unresolved']},flush=True)

def hypothesis03():
    j17=Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
    for p in [j17/'release',j17/'lib/modules',j17/'lib/ct.sym',j17/'bin/server/jvm.dll']:
        pin(p,'JDK17 target compiler implementation/platform signatures')
    assert native('javac17-version',[j17/'bin/javac.exe','-version'])==0
    patches=[]
    for i,n in enumerate(OWNERS):
        src=OWN/'sources/repaired02'/(n+'.java'); b=src.read_bytes(); s=b.decode('utf8')
        if i==0:
            assert s.count('return (K)number;')==1
            s=s.replace('return (K)number;','return (K)(Object)number;')
        dst=OWN/'sources/repaired03'/(n+'.java'); dst.parent.mkdir(parents=True,exist_ok=True); dst.write_bytes(s.encode('utf8'))
        patches.append(dict(owner=n,previous_sha256=sha(b),sha256=sha(dst.read_bytes()),diff=''.join(difflib.unified_diff(b.decode().splitlines(True),s.splitlines(True)))))
    save(OWN/'hypothesis03-repairs.json',dict(at=now(),patches=patches,
        reason='Original numeric conversion at offsets115-119 explicitly CHECKCASTs Number before ARETURN while local slot3 is Number. Cast through Object preserves that witnessed redundant checkcast. JDK17 removes JDK21 synthetic bridge MethodParameters emission; no generated metadata is stripped.',
        boolean_unsupported_type_annotations='Retained; oracle must continue to report UNRESOLVED.'))

def frames(label):
    context=load(OWN/'view-context.json'); cp=context['helper_classpath']
    folder=BUILD/(label+'-identity-restored'); snap=BUILD/(label+'-frame-input.tsv'); audit=BUILD/(label+'-frame-audit.json')
    save(OWN/(label+'-frames-preregistration.json'),dict(at=now(),selected=OWNERS,rule='Unchanged PruneDeadFrameLocals, uniform compact encoding, candidate-only liveness, no original frames/code, entire 2-class emitted scope retained',
        retained_unresolved_boolean=True,no_ordinary_claim=True))
    assert native(label+'-frame-snapshot',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',folder,'--report',snap])==0
    (OWN/(label+'-frame-input.tsv')).write_bytes(snap.read_bytes())
    out=BUILD/(label+'-frames')
    assert native(label+'-frame-prune',[JDK/'bin/java.exe','-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--input',folder,'--expect-input',snap,
        '--source',OWN/'tools/PruneDeadFrameLocals.java','--encoding','compact','--output',out,'--report',audit])==0
    (OWN/(label+'-frame-audit.json')).write_bytes(audit.read_bytes()); folder_archive(label+'-frames',out)
    report=OWN/(label+'-frames-strict.json')
    code=native(label+'-frames-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',out,'--output',report])
    d=json.loads(report.read_text()); print('frames strict',code,{k:d[k] for k in ['selected','matched','mismatched','unresolved']},flush=True)

if __name__=='__main__':
    if sys.argv[1]=='view': setup_view()
    elif sys.argv[1]=='sources': repaired_sources()
    elif sys.argv[1]=='inherited-api': inherited_api()
    elif sys.argv[1]=='restore': restore_candidate(sys.argv[2])
    elif sys.argv[1]=='hypothesis03': hypothesis03()
    elif sys.argv[1]=='frames': frames(sys.argv[2])
