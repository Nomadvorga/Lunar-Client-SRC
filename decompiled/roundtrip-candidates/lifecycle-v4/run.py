"""Offline, bounded lifecycle-v4 experiments. Never loads or runs client classes."""
from pathlib import Path
import collections
import difflib
import hashlib
import json
import os
import shutil
import subprocess
import sys
import zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
OLD = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v3'
BUILD = ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v4'
EV = OWN / 'evidence'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v4.md'
MANIFEST = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v4.json'
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
PKG = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
CONTRACT = PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
SUB = CONTRACT + '/OHICCRROROHOORIOHHOIHIHHIRCOHC'
CTRL = PKG + '/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
NAMES = (SUB + '.java', CTRL + '.java')
ALIAS = 'recovery/lifecycle/v4/compileview/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
EVENT = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
COLLISIONS = [CONTRACT, EVENT + '/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', EVENT + '/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
JAR_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE_SHA = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'

def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()

def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''): h.update(b)
    return h.hexdigest()

def rec(p): return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)

def save(p, obj):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: json.dump(obj, f, indent=2); f.write('\n')

def text(p, s):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: f.write(s)

def inputs(): return json.loads((EV / 'setup/inputs.json').read_text())

def checked(records):
    for r in records:
        p = ROOT / r['path']
        if sha(p) != r['sha256']: raise RuntimeError('Protected input changed: ' + r['path'])

def protect(): checked(json.loads((EV / 'protected-before.json').read_text())['files'])

def command(folder, label, argv, protected=(), allowed=(0,), timeout=240):
    receipt = folder / (label + '.json')
    cmd = list(map(str, argv)); pins = [rec(p) for p in protected]
    if receipt.exists():
        existing=json.loads(receipt.read_text())
        if existing.get('status')!='COMPLETED' or existing.get('command')!=cmd or existing.get('inputs')!=pins or existing.get('exit') not in allowed:
            raise RuntimeError('Incomplete or drifted command; refusing replay: ' + rel(receipt))
        checked(existing['inputs'])
        print('Read completed receipt without execution:', label, flush=True)
        return existing
    save(receipt, dict(status='STARTED', command=cmd, cwd=rel(ROOT), inputs=pins))
    result = subprocess.run(cmd, cwd=ROOT, capture_output=True, timeout=timeout)
    value = dict(status='COMPLETED', command=cmd, cwd=rel(ROOT), inputs=pins,
                 exit=result.returncode, stdout=result.stdout.decode('utf-8', errors='replace'),
                 stderr=result.stderr.decode('utf-8', errors='replace'))
    receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
    checked(pins)
    print(label, 'exit=' + str(result.returncode), (value['stdout'] + value['stderr'])[-550:].strip(), flush=True)
    if result.returncode not in allowed: raise RuntimeError(label + ' failed; inspect ' + rel(receipt))
    return value

def tool_cp(): return os.pathsep.join([str(BUILD / 'tools')] + [str(ROOT / r['path']) for r in inputs()['asm']])

def init():
    print('Preparing new lifecycle-v4 inputs; no source trial has started.', flush=True)
    if EV.exists() and any(p.name != 'init-interruption.json' for p in EV.iterdir()): raise RuntimeError('Setup already has artifacts; inspect before continuing')
    if BUILD.exists() and any(BUILD.iterdir()): raise RuntimeError('Build scope is not empty')
    if MANIFEST.exists() or DOC.exists(): raise RuntimeError('New manifest/document already exists')
    EV.mkdir(exist_ok=True); BUILD.mkdir(parents=True, exist_ok=True)
    historical = json.loads((OLD / 'evidence/setup/inputs.json').read_text())
    for r in historical['dependencies'] + historical['tools']:
        print('Pin check:', r['path'], flush=True)
        checked([r])
    assert sha(ROOT / 'lunar-original.jar') == JAR_SHA
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == ORACLE_SHA
    old_roots = [OLD, ROOT / 'decompiled/roundtrip-candidates/lifecycle-v2',
                 ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v3']
    oldfiles = {p.resolve() for root in old_roots for p in root.rglob('*') if p.is_file()}
    for p in [ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/THIRD-CYCLE.md',
              ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v3.md',
              ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json']:
        oldfiles.add(p)
    shared = [TOOLS / (n + '.java') for n in ('CompilationNamespaceView','RestoreSyntheticMethodNames','PruneDeadFrameLocals','RecoveredClassVerifier')]
    asm = [ROOT / r['copy'] for r in historical['asm_helper_only']]
    for p, r in zip(asm, historical['asm_helper_only']): assert sha(p) == r['sha256']
    analysis = Path('C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
    asm.append(analysis)
    executables = [J17 / 'javac.exe', J17 / 'java.exe', J17 / 'javap.exe', J21 / 'java.exe']
    for r in historical['dependencies']: oldfiles.add(ROOT / r['path'])
    oldfiles.update(shared + asm + executables)
    print('Protecting', len(oldfiles), 'prior inputs and tool/dependency files.', flush=True)
    save(EV / 'protected-before.json', dict(role='Hash protection only; no prior measurement is rerun',
         roots=[rel(p) for p in old_roots], files=[rec(p) for p in sorted(oldfiles)]))
    save(EV / 'setup/inputs.json', dict(dependencies=historical['dependencies'],
         asm=[rec(p) for p in asm], shared_tools=[rec(p) for p in shared], executables=[rec(p) for p in executables],
         originalJarSha256=JAR_SHA, unchangedOracleSha256=ORACLE_SHA))
    changes=[]
    for name in NAMES:
        src = OLD / 'sources' / name
        s = src.read_text(encoding='utf-8')
        new = s
        if name.startswith(SUB):
            a = '''                continue;
            }
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC);
            if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) continue;
            this.HHHIHHHCCHIORIOORIHOICHOORCOOR(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getChildren());'''
            b = '''            } else {
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC);
                if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI != null) {
                    this.HHHIHHHCCHIORIOORIHOICHOORCOOR(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getChildren());
                }
            }'''
            assert new.count(a) == 1; new = new.replace(a, b)
            a = '''        OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
        this.IROOHRCCORCHIOCIOOHRRCCRIORCOH.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (this.HRIHCRHOIOHCHCCIOIHCIOCORRHIHC && (oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RHOCCHHHORRCROOHCHIHHCRHCIIICO)) != null) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, true, false);
        }'''
            b = '''        this.IROOHRCCORCHIOCIOOHRRCCRIORCOH.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (this.HRIHCRHOIOHCHCCIOIHCIOCORRHIHC) {
            OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RHOCCHHHORRCROOHCHIHHCRHCIIICO);
            if (oCOCOCCRHCHOHCCHOROCHRHOIIIIRR != null) {
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, true, false);
            }
        }'''
            assert new.count(a) == 1; new = new.replace(a, b)
        dst = OWN / 'sources' / name; text(dst, new)
        diff = ''.join(difflib.unified_diff(s.splitlines(True), new.splitlines(True), fromfile=rel(src), tofile=rel(dst)))
        changes.append(dict(previous=rec(src), candidate=rec(dst), source_diff=diff))
    save(EV / 'source-provenance.json', changes)
    diag_src = OLD / 'tools/LifecycleDiagnosticFacts.java'
    diag = diag_src.read_text().replace('LifecycleAlias.', 'CompilationNamespaceView.')
    text(OWN / 'tools/LifecycleDiagnosticFacts.java', diag)
    save(EV / 'diagnostic-provenance.json', dict(previous=rec(diag_src), current=rec(OWN / 'tools/LifecycleDiagnosticFacts.java'),
         only_edit='Replace LifecycleAlias helper references with unchanged CompilationNamespaceView helpers; identical diagnostic comparison policy.'))
    aliases=[]
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as z:
        for i, original in enumerate(COLLISIONS):
            temp = ALIAS if i == 0 else 'recovery/lifecycle/v4/event' + str(i) + '/' + original.rsplit('/',1)[1]
            aliases.append(dict(original=original, temporary=temp, originalClassSha256=hashlib.sha256(z.read(original + '.class')).hexdigest()))
    save(OWN / 'namespace-view.json', dict(schemaVersion=1, originalJarSha256=JAR_SHA, aliases=aliases))
    save(MANIFEST, dict(schema='original-roundtrip-batch-v1', id='lifecycle-v4', release=17,
         sourceRoot=rel(OWN / 'sources'), sources=list(NAMES), classpath=[r['path'] for r in historical['dependencies']]))
    setup=EV / 'setup'
    command(setup,'javac17-version',[J17/'javac.exe','-version'],[J17/'javac.exe'])
    command(setup,'java21-version',[J21/'java.exe','-version'],[J21/'java.exe'])
    (BUILD/'tools').mkdir(); (BUILD/'empty-tool-sourcepath').mkdir()
    args=[J17/'javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',
          '-sourcepath',BUILD/'empty-tool-sourcepath','-classpath',os.pathsep.join(map(str,asm)),'-d',BUILD/'tools']
    command(setup,'compile-tools',args+shared+[OWN/'tools/LifecycleDiagnosticFacts.java'],shared+[OWN/'tools/LifecycleDiagnosticFacts.java']+asm)
    command(setup,'new-namespace-view',[J21/'java.exe','-Xmx1024m','-cp',tool_cp(),'CompilationNamespaceView','build-view',
         '--config',OWN/'namespace-view.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace-view',
         '--tool-source',TOOLS/'CompilationNamespaceView.java'],[OWN/'namespace-view.json',ROOT/'lunar-original.jar']+shared)
    for name in ('summary.json','artifacts.json'):
        shutil.copyfile(BUILD/'namespace-view'/name,setup/('namespace-'+name))
    protect()

def verify(stage, classes, folder, out):
    files=sorted(classes.rglob('*.class'))
    full=out/(stage+'-strict-full.json')
    command(folder,stage+'-strict',[J21/'java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier',
         '--original',ROOT/'lunar-original.jar','--recompiled',classes,'--output',full],
         [TOOLS/'RecoveredClassVerifier.java',ROOT/'lunar-original.jar']+files,allowed=(0,1))
    obj=json.loads(full.read_text())
    emitted=[p.relative_to(classes).as_posix() for p in files]
    assert sorted(emitted) == sorted(r['entry'] for r in obj['results']) and obj['selected']==len(files)
    obj.pop('original_only',None)
    obj['full_build_report']=rec(full); obj['all_emitted_classes_verified']=True
    saved=folder/(stage+'-strict-result.json')
    if saved.exists():
        assert json.loads(saved.read_text()) == obj
    else: save(saved,obj)
    diagnostic=out/(stage+'-complete-diagnostic.json')
    command(folder,stage+'-diagnostic',[J21/'java.exe','-Xmx768m','-cp',tool_cp(),'LifecycleDiagnosticFacts',
         ROOT/'lunar-original.jar',classes,diagnostic],files+[OWN/'tools/LifecycleDiagnosticFacts.java'])
    shutil.copyfile(diagnostic,folder/diagnostic.name)
    return dict(strict={k:obj.get(k) for k in ('selected','matched','mismatched','unresolved','original_missing','selected_scope_matches')},
                class_hashes=[rec(p) for p in files],diagnostic_differences={r['entry']:r['allDifferenceCount'] for r in json.loads(diagnostic.read_text())['results']})

def prepare_final():
    changes=[]
    for name in NAMES:
        src=OWN/'sources'/name; s=src.read_text(); new=s
        if name.startswith(SUB):
            a='''                    if (!command.isEnabled() || !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) continue;
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICCCICCCOIHCOHHHHCHRCROCCOCIC();
                    return;'''
            b='''                    if (!command.isEnabled()) continue;
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICCCICCCOIHCOHHHHCHRCROCCOCIC();
                        return;
                    }'''
            assert new.count(a)==1; new=new.replace(a,b)
            a='''                    if (!command.isEnabled() || !iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) continue;
                    command.OOOIOHCCCRHHIIRHHIORRIOIRORICO(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getCommand().split(" "));
                    iCOIIRIRRICCHHCCHRIHCHIROCOOHO.cancel();
                    return;'''
            b='''                    if (!command.isEnabled()) continue;
                    if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) {
                        command.OOOIOHCCCRHHIIRHHIORRIOIRORICO(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getCommand().split(" "));
                        iCOIIRIRRICCHHCCHRIHCHIROCOOHO.cancel();
                        return;
                    }'''
            assert new.count(a)==1; new=new.replace(a,b)
            a='''                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) continue;
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(command.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getCommand().split(" ")));
                    return;'''
            b='''                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/" + command.getName())) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(command.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getCommand().split(" ")));
                        return;
                    }'''
            assert new.count(a)==1; new=new.replace(a,b)
        dst=OWN/'final-sources'/name; text(dst,new)
        changes.append(dict(previous=rec(src),candidate=rec(dst),source_diff=''.join(difflib.unified_diff(s.splitlines(True),new.splitlines(True),fromfile=rel(src),tofile=rel(dst)))))
    save(EV/'callback-source-provenance.json',dict(role='Third and final new source experiment; ordinary manifest sources stay frozen',changes=changes))

def trial(label, adapted, source_root=None):
    protect()
    source_root=source_root or OWN/'sources'
    if len(list((EV/'trials').glob('*/source-compile.json'))) >= 3: raise RuntimeError('Three source experiments exhausted')
    folder=EV/'trials'/label; out=BUILD/label
    if folder.exists() or out.exists(): raise RuntimeError('Trial exists; no measurement replay permitted')
    folder.mkdir(parents=True); out.mkdir(); (out/'classes').mkdir(); (out/'empty-sourcepath').mkdir()
    sources=[]; rebinding=[]
    for name in NAMES:
        original=source_root/name; source=folder/'sources'/name
        s=original.read_text(); new=s
        if adapted:
            old='import '+CONTRACT.replace('/','.')+';'; replacement='import '+ALIAS.replace('/','.')+';'
            assert s.count(old)==1; new=s.replace(old,replacement)
        text(source,new); sources.append(source)
        rebinding.append(dict(source=rec(original),snapshot=rec(source),exact_import_replacements=int(adapted),
             diff=''.join(difflib.unified_diff(s.splitlines(True),new.splitlines(True)))))
    save(folder/'source-rebinding.json',rebinding)
    deps=[ROOT/r['path'] for r in inputs()['dependencies']]
    if adapted: deps[0]=BUILD/'namespace-view/view.jar'
    args=[J17/'javac.exe','-J-Xmx768m','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17',
          '-sourcepath',out/'empty-sourcepath','-classpath',os.pathsep.join(map(str,deps)),'-d',out/'classes']+sources
    c=command(folder,'source-compile',args,[J17/'javac.exe']+sources+deps,allowed=(0,1))
    finish(label, adapted)

def finish(label, adapted):
    protect()
    folder=EV/'trials'/label; out=BUILD/label
    c=json.loads((folder/'source-compile.json').read_text())
    assert c['status']=='COMPLETED'; checked(c['inputs'])
    sources=[folder/'sources'/name for name in NAMES]
    files=sorted((out/'classes').rglob('*.class'))
    result=dict(trial=label,adapted=adapted,ordinary_source_only=not adapted,compile_exit=c['exit'],
                emitted=len(files),sources=[rec(p) for p in sources],stages={})
    if files:
        result['stages']['raw']=verify('raw',out/'classes',folder,out)
        if adapted:
            command(folder,'restore-types',[J21/'java.exe','-Xmx768m','-cp',tool_cp(),'CompilationNamespaceView','restore',
                 '--config',OWN/'namespace-view.json','--input',out/'classes','--output',out/'restored',
                 '--tool-source',TOOLS/'CompilationNamespaceView.java'],[OWN/'namespace-view.json']+files)
            shutil.copyfile(out/'restored/summary.json',folder/'namespace-restoration.json')
            restored=out/'restored/classes'
            result['stages']['restored']=verify('restored',restored,folder,out)
            mapping=['synthetic-method-names-v1']
            for p in sorted(restored.rglob('*.class')):
                mapping.append('\t'.join(['class',p.relative_to(restored).as_posix()[:-6],sha(p)]))
            eventbase=EVENT+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/'
            rules=[('0','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',eventbase+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),
                   ('1','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',eventbase+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'),
                   ('2','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',eventbase+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')]
            for suffix,new,descriptor in rules:
                mapping.append('\t'.join(['method',SUB,'lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$'+suffix,new,'(L'+descriptor+';)V','1002']))
            spec=folder/'synthetic-names.tsv'; text(spec,'\n'.join(mapping)+'\n')
            command(folder,'restore-synthetic-names',[J21/'java.exe','-Xmx768m','-cp',tool_cp(),'RestoreSyntheticMethodNames',
                 restored,spec,out/'named',out/'names-audit.json'],[spec,TOOLS/'RestoreSyntheticMethodNames.java']+sorted(restored.rglob('*.class')))
            shutil.copyfile(out/'names-audit.json',folder/'names-audit.json')
            result['stages']['named']=verify('named',out/'named',folder,out)
            command(folder,'snapshot-new-named',[J21/'java.exe','-Xmx768m','-cp',tool_cp(),'PruneDeadFrameLocals','--snapshot',
                 '--input',out/'named','--report',out/'prune-input.tsv'],sorted((out/'named').rglob('*.class')))
            command(folder,'prune-new-named',[J21/'java.exe','-Xmx768m','-cp',tool_cp(),'PruneDeadFrameLocals',
                 '--input',out/'named','--expect-input',out/'prune-input.tsv','--source',TOOLS/'PruneDeadFrameLocals.java',
                 '--encoding','compact','--output',out/'pruned','--report',out/'prune-report.json'],
                 [TOOLS/'PruneDeadFrameLocals.java',out/'prune-input.tsv']+sorted((out/'named').rglob('*.class')))
            shutil.copyfile(out/'prune-input.tsv',folder/'prune-input.tsv'); shutil.copyfile(out/'prune-report.json',folder/'prune-report.json')
            result['stages']['pruned']=verify('pruned',out/'pruned',folder,out)
    save(folder/'summary.json',result)
    protect()
    print(json.dumps(result),flush=True)

if __name__=='__main__':
    if sys.argv[1:] == ['init']: init()
    elif sys.argv[1:] == ['plain']: trial('01-ordinary-child-guards',False)
    elif sys.argv[1:] == ['adapted']: trial('02-view-child-guards',True)
    elif sys.argv[1:] == ['final']:
        prepare_final(); trial('03-view-callback-guards',True,OWN/'final-sources')
    elif sys.argv[1:] == ['resume-adapted']: finish('02-view-child-guards',True)
    else: raise SystemExit('init | plain | adapted | final')
