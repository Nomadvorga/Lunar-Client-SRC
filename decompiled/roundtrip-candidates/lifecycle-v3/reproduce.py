"""Offline lifecycle-v3 bounded source experiments. Target classes are never loaded."""
from pathlib import Path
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
PREV = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v2'
BUILD = ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v3'
EVIDENCE = OWN / 'evidence'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin')
PKG = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
CONTRACT = PKG + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
SCOPE = CONTRACT + '/OHICCRROROHOORIOHHOIHIHHIRCOHC.java'
CONTROLLER = PKG + '/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java'
ALIAS = 'recovery/lifecycle/compileview/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
HIDDEN = ['com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
          'com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
WORKER = ROOT / 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
ORACLE = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
RUNNER = ROOT / 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'

def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)

def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''): h.update(b)
    return h.hexdigest()

def save(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')

def record(p): return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)

def command(label, argv, durable, inputs=(), allowed=(0,)):
    receipt = durable / (label + '.json')
    if receipt.exists(): raise RuntimeError('Refusing completed command replay: ' + str(receipt))
    cmd = list(map(str, argv)); before = [record(p) for p in inputs]
    save(receipt, dict(status='STARTED', command=cmd, cwd=str(ROOT), inputs=before))
    result = subprocess.run(cmd, cwd=ROOT, capture_output=True, timeout=240)
    log = result.stdout.decode('utf-8', errors='replace') + result.stderr.decode('utf-8', errors='replace')
    save(receipt, dict(command=cmd, cwd=str(ROOT), inputs=before, exit=result.returncode, log=log))
    for r in before:
        if sha(ROOT / r['path']) != r['sha256']: raise RuntimeError('Input drift: ' + r['path'])
    if result.returncode not in allowed: raise RuntimeError(label + ': ' + log[-6000:])
    print(label, result.returncode, log[-350:].strip(), flush=True)
    return result.returncode

def prepare():
    BUILD.mkdir(parents=True, exist_ok=True)
    setup = EVIDENCE / 'setup'
    if setup.exists(): raise RuntimeError('Prepare already completed or interrupted; inspect before rerunning')
    setup.mkdir(parents=True)
    expected = json.loads((PREV / 'evidence/input-hashes.json').read_text())
    deps = expected['dependencies']; tools = expected['tools']
    asm = json.loads((ROOT / 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/evidence/dependencies.json').read_text())
    for r in deps + tools:
        if sha(ROOT / r['path']) != r['sha256']: raise RuntimeError('Pinned dependency/tool drift: ' + r['path'])
    for r in asm:
        if sha(ROOT / r['copy']) != r['sha256']: raise RuntimeError('Pinned ASM drift')
    save(setup / 'inputs.json', dict(dependencies=deps, tools=tools, asm_helper_only=asm,
         executables=[record(j / x) for j in (J17,J21) for x in ('java.exe','javac.exe','javap.exe')]))
    provenance=[]
    for name in (SCOPE, CONTROLLER):
        source=PREV / 'sources' / name; dest=OWN / 'sources' / name
        dest.parent.mkdir(parents=True,exist_ok=True)
        if not dest.exists():shutil.copyfile(source,dest)
        base=OWN / 'baselines/v2' / name;base.parent.mkdir(parents=True,exist_ok=True)
        if not base.exists():shutil.copyfile(source,base)
        elif base.read_bytes()!=source.read_bytes():raise RuntimeError('Frozen v2 baseline drift')
        provenance.append(dict(previous=record(source), candidate=record(dest), frozen=record(base), identical=source.read_bytes()==dest.read_bytes()))
    for name in ('probe-summary.json','scope-repair-bytecode.json','scope-local-repairs.json','full-three-repaired.json','contract-collision.json','source-inventory.json'):
        source=PREV / 'evidence' / name;dest=EVIDENCE / 'inherited' / name
        dest.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(source,dest)
        provenance.append(dict(previous=record(source),copy=record(dest),inherited_not_rerun=True))
    full=ROOT / 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/FullStrictFacts.java'
    fullbase=OWN/'baselines/FullStrictFacts-fps-v2.java.txt'
    if not fullbase.exists():shutil.copyfile(full,fullbase)
    provenance.append(dict(previous=record(full),frozen=record(fullbase),adapted=record(OWN / 'tools/FullStrictFacts.java'),adaptation='Record original and regenerated parser failures independently; preserve UNRESOLVED.'))
    save(setup / 'provenance.json',provenance)
    collisions=[]
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as z:
        for name in [CONTRACT.replace('/','.')]+HIDDEN:
            stem=name.replace('.','/');children=[p for p in z.namelist() if p.startswith(stem+'/') and p.endswith('.class')]
            assert children
            collisions.append(dict(name=name,entry=stem+'.class',sha256=hashlib.sha256(z.read(stem+'.class')).hexdigest(),package_entries=len(children),witness=children[0],witness_sha256=hashlib.sha256(z.read(children[0])).hexdigest()))
    save(setup / 'collisions.json',collisions)
    for label,exe in [('javac17',J17/'javac.exe'),('java17',J17/'java.exe'),('java21',J21/'java.exe')]:command(label,[exe,'-version'],setup,[exe])
    for label,name in [('subscription',SCOPE[:-5]),('controller',CONTROLLER[:-5]),('native-contract',CONTRACT)]:
        command('javap-'+label,[J17/'javap.exe','-v','-p','-c','-classpath',ROOT/'lunar-original.jar',name.replace('/','.')],setup,[ROOT/'lunar-original.jar',J17/'javap.exe'])
    for name in ('Nullable','TestOnly'):
        command('javap-annotation-'+name,[J17/'javap.exe','-v','-p','-classpath',ROOT/'lunar-original.jar','org.jetbrains.annotations.'+name],setup,[ROOT/'lunar-original.jar',J17/'javap.exe'])
    classes=BUILD/'tool-classes';classes.mkdir()
    cp=os.pathsep.join(str(ROOT/r['copy']) for r in asm)
    command('tool-compile',[J17/'javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',cp,'-d',classes,OWN/'tools/LifecycleAlias.java',OWN/'tools/FullStrictFacts.java',OWN/'tools/LifecycleDiagnosticFacts.java',WORKER,ORACLE,RUNNER],setup,[OWN/'tools/LifecycleAlias.java',OWN/'tools/FullStrictFacts.java',OWN/'tools/LifecycleDiagnosticFacts.java',WORKER,ORACLE,RUNNER])
    command('build-alias-view',[J21/'java.exe','-Xmx1024m','-cp',str(classes)+os.pathsep+cp,'LifecycleAlias','view',ROOT/'lunar-original.jar',BUILD/'compile-view.jar',BUILD/'view-evidence'],setup,[ROOT/'lunar-original.jar',OWN/'tools/LifecycleAlias.java'])
    save(OWN/'alias-experiment/spec.json',dict(schema='lifecycle-exact-type-binding-v1',original=CONTRACT,alias=ALIAS,dependency_flag_changes=[],literal_strings_rewritten=False,source_rebinding='Only the exact native-contract import; longer original package names are unchanged.',inverse='All generated classes; exact inverse type binding only. No original generated-body/StackMapTable copying.'))
    manifest=dict(schema='original-roundtrip-batch-v1',id='lifecycle-v3',release=17,sourceRoot=rel(OWN/'sources'),sources=[SCOPE],classpath=[r['path'] for r in deps],hiddenClasspathClasses=HIDDEN)
    target=ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json'
    if not target.exists():save(target,manifest)
    elif json.loads(target.read_text())!=manifest:raise RuntimeError('Ordinary manifest drift')

def verify(label, classes, durable, out):
    full=out/(label+'-strict-full.json')
    files=sorted(classes.rglob('*.class'))
    if not (durable/(label+'-strict.json')).exists():
        command(label+'-strict',[J21/'java.exe','-Xmx768m','-cp',BUILD/'tool-classes','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',classes,'--output',full],durable,[ORACLE,ROOT/'lunar-original.jar']+files,(0,1))
    obj=json.loads(full.read_text());entries=sorted(p.relative_to(classes).as_posix() for p in files)
    assert entries==sorted(r['entry'] for r in obj['results']) and obj['selected']==len(files)
    obj.pop('original_only',None);obj['full_build_report']=record(full);obj['every_emitted_class_verified']=True
    save(durable/(label+'-strict.json'),obj)
    facts=durable/(label+'-all-differences.json')
    if not facts.exists():command(label+'-all-facts-complete',[J21/'java.exe','-Xmx768m','-cp',BUILD/'tool-classes','FullStrictFacts',ROOT/'lunar-original.jar',classes,facts,label],durable,[ORACLE,OWN/'tools/FullStrictFacts.java']+files)
    return obj

def trial(label, alias=False, names=(SCOPE,), source_root=None):
    history=EVIDENCE/'trials'
    if len(list(history.glob('*/source-compile.json')))>=5: raise RuntimeError('Five-source-trial limit reached')
    durable=history/label;out=BUILD/label
    if durable.exists() or out.exists():raise RuntimeError('Refusing existing trial')
    durable.mkdir(parents=True);out.mkdir()
    (out/'empty-sourcepath').mkdir();raw=out/'raw-classes';raw.mkdir()
    source_root=source_root or OWN/'sources'
    sources=[];changes=[]
    for name in names:
        original=source_root/name
        snapshot=durable/'sources'/name;snapshot.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(original,snapshot)
        if alias:
            text=original.read_text();old='import '+CONTRACT.replace('/','.')+';';new='import '+ALIAS.replace('/','.')+';'
            assert text.count(old)==1
            changed=text.replace(old,new)
            source=out/'alias-sources'/name;source.parent.mkdir(parents=True,exist_ok=True);source.write_text(changed,encoding='utf-8')
            copy=durable/'alias-sources'/name;copy.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(source,copy)
            changes.append(dict(source=record(original),alias_source=record(copy),exact_import_replacements=1,diff=''.join(difflib.unified_diff(text.splitlines(True),changed.splitlines(True)))))
        else:source=original
        sources.append(source)
    save(durable/'source-rebinding.json',changes)
    inputs=json.loads((EVIDENCE/'setup/inputs.json').read_text());deps=[ROOT/r['path'] for r in inputs['dependencies']]
    for r in inputs['dependencies']+inputs['tools']:
        if sha(ROOT/r['path'])!=r['sha256']:raise RuntimeError('Pinned dependency/tool drift: '+r['path'])
    if alias:deps[0]=BUILD/'compile-view.jar'
    args=['-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',str(out/'empty-sourcepath'),'-classpath',os.pathsep.join(map(str,deps)),'-d',str(raw)]+list(map(str,sources))
    argfile=out/'compiler.args';argfile.write_bytes('\0'.join(args).encode('utf-8'));save(durable/'compiler-arguments.json',args)
    code=command('source-compile',[J17/'java.exe','-Xmx768m','-cp',BUILD/'tool-classes','OriginalSourceCompiler','--arguments',argfile,'--source-count',str(len(sources)),'--hidden-classes',','.join(HIDDEN)],durable,[WORKER,J17/'java.exe',argfile]+sources+deps,(0,1))
    finish_trial(label,alias,names,source_root,code)

def finish_trial(label,alias,names,source_root,code):
    durable=EVIDENCE/'trials'/label;out=BUILD/label;raw=out/'raw-classes'
    inputs=json.loads((EVIDENCE/'setup/inputs.json').read_text())
    files=sorted(raw.rglob('*.class'));results={}
    if files:
        results['raw']=verify('raw',raw,durable,out)
        if alias:
            cp=os.pathsep.join([str(BUILD/'tool-classes')]+[str(ROOT/r['copy']) for r in inputs['asm_helper_only']])
            command('restore-generated-types',[J21/'java.exe','-Xmx768m','-cp',cp,'LifecycleAlias','restore',raw,out/'restored-classes',durable/'restoration'],durable,[OWN/'tools/LifecycleAlias.java']+files)
            results['restored']=verify('restored',out/'restored-classes',durable,out)
    summary=dict(trial=label,compile_exit=code,alias_experiment=alias,source_count=len(names),source_root=rel(source_root),emitted=[record(p) for p in files],results={k:{key:v.get(key) for key in ('selected','matched','mismatched','unresolved','original_missing','selected_scope_matches','every_emitted_class_verified')} for k,v in results.items()},no_stubs=True,no_runtime_execution=True)
    save(durable/'summary.json',summary);print(json.dumps(summary),flush=True)

def disassembly(label):
    durable=EVIDENCE/'trials'/label;out=BUILD/label
    reports=[]
    for kind in ('raw','restored'):
        classes=out/(kind+'-classes')
        if not classes.exists():continue
        for name in sorted(classes.rglob('*.class')):
            stem=name.relative_to(classes).as_posix()[:-6];short='subscription' if stem==SCOPE[:-5] else 'controller'
            stage='javap-'+kind+'-'+short
            command(stage,[J17/'javap.exe','-v','-p','-c','-classpath',classes,stem.replace('/','.')],durable,[J17/'javap.exe',name])
            old=json.loads((EVIDENCE/'setup'/('javap-'+short+'.json')).read_text())['log']
            new=json.loads((durable/(stage+'.json')).read_text())['log']
            diff=''.join(difflib.unified_diff(old.splitlines(True),new.splitlines(True),fromfile='original/'+stem+'.class',tofile=kind+'/'+stem+'.class'))
            target=durable/(kind+'-'+short+'-complete-javap.diff');target.write_text(diff,encoding='utf-8')
            reports.append(dict(kind=kind,entry=stem+'.class',difference_file=record(target),complete_unfiltered_textual_diff=True,semantic_equality_claim=False))
    save(durable/'full-disassembly-differences.json',reports)

def diagnostic(label):
    durable=EVIDENCE/'trials'/label;out=BUILD/label
    inputs=json.loads((EVIDENCE/'setup/inputs.json').read_text())
    cp=os.pathsep.join([str(BUILD/'tool-classes')]+[str(ROOT/r['copy']) for r in inputs['asm_helper_only']])
    for kind in ('raw','restored'):
        classes=out/(kind+'-classes')
        if not classes.exists():continue
        command(kind+'-asm-diagnostic',[J21/'java.exe','-Xmx768m','-cp',cp,'LifecycleDiagnosticFacts',ROOT/'lunar-original.jar',classes,durable/(kind+'-complete-asm-differences.json')],durable,[OWN/'tools/LifecycleDiagnosticFacts.java',ROOT/'lunar-original.jar']+sorted(classes.rglob('*.class')))

if __name__=='__main__':
    if len(sys.argv)==3 and sys.argv[1]=='replay':
        import re
        run=sys.argv[2]
        if not re.fullmatch(r'[a-z0-9][a-z0-9-]*',run):raise SystemExit('Invalid fresh replay label')
        BUILD=BUILD/'replays'/run;EVIDENCE=OWN/'evidence/replays'/run
        prepare();trial('01-ordinary-subscription',source_root=OWN/'baselines/v2');trial('02-alias-subscription-controller',True,(SCOPE,CONTROLLER),OWN/'baselines/v2');disassembly('02-alias-subscription-controller');diagnostic('02-alias-subscription-controller');trial('03-alias-bytecode-locals',True,(SCOPE,CONTROLLER));disassembly('03-alias-bytecode-locals');diagnostic('03-alias-bytecode-locals')
    elif len(sys.argv)==2 and sys.argv[1]=='prepare':prepare()
    elif len(sys.argv)==3 and sys.argv[1]=='finish':
        label=sys.argv[2];receipt=json.loads((EVIDENCE/'trials'/label/'source-compile.json').read_text())
        finish_trial(label,True,(SCOPE,CONTROLLER),OWN/'sources',receipt['exit'])
    elif len(sys.argv)==3 and sys.argv[1]=='disassembly':disassembly(sys.argv[2])
    elif len(sys.argv)==3 and sys.argv[1]=='diagnostic':diagnostic(sys.argv[2])
    elif len(sys.argv)>=3 and sys.argv[1]=='trial':
        trial(sys.argv[2],alias='--alias' in sys.argv,names=(SCOPE,CONTROLLER) if '--controller' in sys.argv else (SCOPE,),source_root=ROOT/sys.argv[sys.argv.index('--sources')+1] if '--sources' in sys.argv else None)
    else:raise SystemExit('prepare | trial LABEL [--alias] [--controller] [--sources ROOT]')
