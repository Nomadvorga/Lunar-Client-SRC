"""Bounded new input support proof. Offline parsing/compilation only; never loads targets.

Every process is measured once. Existing receipts cause refusal, never replay.
This runner owns only input-controls-v6 and its unique ignored build directory.
"""
from pathlib import Path
import hashlib
import json
import os
import shutil
import subprocess
import sys
import zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/input-controls-v6-proof'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/input-controls-v6.md'
J17 = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
TOOLS = ROOT / 'fabric-mod/tools/deobfuscation'
ORIGINAL = ROOT / 'lunar-original.jar'
NAMES = ['com/moonsworth/lunar/client/util/RRIIHIRHRCOROIRHHIRRIROHCOCRRH',
         'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
ORDINARY = ROOT / 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
ADAPTED = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
LOMBOK = ROOT / 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'

def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1024 * 1024), b''): h.update(b)
    return h.hexdigest()

def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()

def rec(p):
    return dict(path=rel(p), sha256=sha(p), bytes=Path(p).stat().st_size)

def load(p): return json.loads(Path(p).read_text(encoding='utf-8'))

def save(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(value, f, indent=2); f.write('\n')

def text(p, value):
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f: f.write(value)

def checked(records):
    for r in records:
        if sha(ROOT / r['path']) != r['sha256']: raise RuntimeError('Protected drift: ' + r['path'])

def command(label, argv, inputs, role, allowed=(0,)):
    receipt = EV / 'commands' / (label + '.json')
    argv = list(map(str, argv))
    value = dict(status='STARTED', role=role, command=argv, cwd=rel(ROOT), inputs=[rec(p) for p in inputs])
    save(receipt, value)
    try: result = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    except Exception as error:
        value.update(status='INTERRUPTED', error=str(error))
        receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
        raise
    value.update(status='COMPLETED', exit_code=result.returncode,
                 stdout=result.stdout.decode('utf-8', errors='replace'), stderr=result.stderr.decode('utf-8', errors='replace'))
    receipt.write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')
    checked(value['inputs'])
    print(label, 'exit', result.returncode, (value['stdout'] + value['stderr'])[-1800:], flush=True)
    if result.returncode not in allowed: raise RuntimeError('Unexpected process exit; evidence preserved')
    return value

def setup():
    assert not EV.exists() and not BUILD.exists()
    EV.mkdir(); BUILD.mkdir(parents=True)
    prior = ROOT / 'decompiled/roundtrip-candidates/lifecycle-v5/evidence/inputs.json'
    assert sha(ORIGINAL) == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS / 'RecoveredClassVerifier.java') == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    checked(load(prior)['dependencies'])
    consumed = [ORIGINAL, TOOLS / 'RecoveredClassVerifier.java', ORDINARY, ADAPTED, LOMBOK, prior,
                ROOT / 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json',
                ROOT / 'decompiled/roundtrip-candidates/lifecycle-v5/run.py',
                ROOT / 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md']
    for n in ['FIFTH-CYCLE', 'render-input-v5', 'render-input-v4', 'lifecycle-v5', 'dependency-inputs-v5', 'apollo-public-v2', 'apollo-public']:
        consumed.append(ROOT / ('fabric-mod/docs/deobfuscation/roundtrip/' + n + '.md'))
    for n in NAMES: consumed.append(ROOT / ('decompiled/render-complete/raw/' + n + '.java'))
    for j in [J17, J21]:
        for n in ['bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'bin/server/jvm.dll', 'lib/modules', 'release']:
            consumed.append(j / n)
    consumed += [ROOT / r['path'] for r in load(prior)['dependencies']]
    save(EV / 'protected-before.json', dict(files=[rec(p) for p in sorted(set(consumed))],
         timing='Before any target compiler or oracle invocation and before candidate source copies. Earlier inspection was read-only.'))
    ordinary = load(ORDINARY)['ordinary_entries']; adapted = load(ADAPTED)['cumulative_adapted_entries']
    assert len(set(ordinary)) == 192 and len(set(adapted)) == 41 and not set(ordinary) & set(adapted)
    selected = [n + '.class' for n in NAMES]
    assert not set(selected) & (set(ordinary) | set(adapted))
    assert all(not n.startswith('com/lunarclient/apollo/mods/impl/') for n in selected)
    save(EV / 'baseline-dedup.json', dict(ordinary_index=rec(ORDINARY), adapted_index=rec(ADAPTED),
         ordinary=192, adapted_excluding_ordinary=41, union=233, selected=selected, overlaps=[],
         historical_92_excluded_by_disjoint_prefix='com/lunarclient/apollo/mods/impl/', dependency_classes_counted=0))
    provenance = []
    for n in NAMES:
        src = ROOT / ('decompiled/render-complete/raw/' + n + '.java')
        dst = OWN / 'sources' / (n + '.java'); dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(src, dst)
        provenance.append(dict(raw=rec(src), candidate=rec(dst), byte_identical=sha(src)==sha(dst)))
    save(EV / 'initial-source-provenance.json', provenance)
    # Exact original dependency entries only; no target original class goes on the classpath.
    dependency_entries = [('org/intellij/lang/annotations/Subst.class', ORIGINAL), ('lombok/Generated.class', LOMBOK)]
    view = OWN / 'dependencies/input-annotations.jar'; view.parent.mkdir()
    entries = []
    with zipfile.ZipFile(view, 'x', zipfile.ZIP_DEFLATED) as out:
        for name, donor in dependency_entries:
            with zipfile.ZipFile(donor) as z:
                names = z.namelist()
                assert names.count(name) == 1
                assert not any(n.startswith('META-INF/versions/') and n.endswith('/' + name) for n in names)
                data = z.read(name)
            info = zipfile.ZipInfo(name, (1980,1,1,0,0,0)); info.compress_type = zipfile.ZIP_DEFLATED
            out.writestr(info, data)
            entries.append(dict(entry=name, sha256=hashlib.sha256(data).hexdigest(), donor=rec(donor),
                                exact_original_bytes=True, duplicate_or_multirelease_owner=False))
    with zipfile.ZipFile(view) as z:
        assert len(z.namelist()) == len(set(z.namelist())) == 2
        for e in entries: assert hashlib.sha256(z.read(e['entry'])).hexdigest()==e['sha256']
    save(EV / 'dependency-view.json', dict(view=rec(view), entries=entries,
         target_original_classes_in_compiler_classpath=0, source_or_bytecode_adaptations=False))
    save(OWN / 'selection.json', dict(sources=[n+'.java' for n in NAMES], selected_entries=selected,
         scope='Client-owned key version value utility and its keyboard/mouse key enum, complete source units.',
         excluded='Apollo, HUD/editor, Coordinates, lifecycle/settings/controllers, accepted render base/composite/callbacks; unrelated owners remain out of scope.',
         new_hypothesis='Previously unselected complete two-source input closure, ordinary javac with only two real unchanged annotation dependencies; no original target binaries on compiler classpath.',
         source_experiment_budget=3, optional_final_passing_subset_budget=1, registered_manifest=None))
    (BUILD / 'empty-sourcepath').mkdir(); (BUILD / 'tools').mkdir()
    command('javac17-version', [J17/'bin/javac.exe','-version'], [J17/'bin/javac.exe',J17/'release'], 'version')
    command('java21-version', [J21/'bin/java.exe','-version'], [J21/'bin/java.exe',J21/'release'], 'version')
    oracle = TOOLS / 'RecoveredClassVerifier.java'
    command('compile-unchanged-oracle', [J17/'bin/javac.exe','--release','17','-proc:none','-implicit:none','-g:none',
            '-sourcepath',BUILD/'empty-sourcepath','-d',BUILD/'tools',oracle], [oracle,J17/'bin/javac.exe'], 'tool-compile')
    originals=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        for i,n in enumerate(NAMES):
            originals.append(dict(entry=n+'.class',sha256=hashlib.sha256(z.read(n+'.class')).hexdigest(),
                                  original_source_unit_entries=sorted(x for x in z.namelist() if x==n+'.class' or x.startswith(n+'$') and x.endswith('.class'))))
            v=command('original-'+str(i+1)+'-javap',[J17/'bin/javap.exe','-v','-p','-c','-s','-classpath',ORIGINAL,n.replace('/','.')],
                      [ORIGINAL,J17/'bin/javap.exe'],'static-disassembly')
            text(EV/'disassembly'/('original-'+str(i+1)+'.txt'),v['stdout'])
    save(EV/'original-identities.json',originals)

def trial(number):
    checked(load(EV/'protected-before.json')['files'])
    assert number in [1,2,3]
    label='trial-'+str(number).zfill(2)
    classes=BUILD/(label+'-classes'); classes.mkdir()
    snapshot=EV/'source-snapshots'/label; snapshot.mkdir(parents=True)
    sources=[]
    for n in NAMES:
        src=OWN/'sources'/(n+'.java'); dst=snapshot/(n+'.java'); dst.parent.mkdir(parents=True,exist_ok=True)
        shutil.copyfile(src,dst); sources.append(dst)
    view=OWN/'dependencies/input-annotations.jar'
    args=[J17/'bin/javac.exe','-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',
          '-sourcepath',BUILD/'empty-sourcepath','-classpath',view,'-d',classes]+sources
    r=command(label+'-compile',args,sources+[view,J17/'bin/javac.exe',J17/'lib/modules'],'target-source-compile',(0,1))
    files=sorted(classes.rglob('*.class'))
    save(EV/(label+'-closure.json'),dict(compiler_exit=r['exit_code'],sources=[rec(p) for p in sources],
         emitted=[dict(entry=p.relative_to(classes).as_posix(),**rec(p)) for p in files],
         expected_original_entries=[e for x in load(EV/'original-identities.json') for e in x['original_source_unit_entries']],
         every_emitted_class_preserved=True, every_emitted_class_selected=bool(files), targets_loaded=False))
    if files: verify(label,classes)

def verify(label,classes):
    files=sorted(classes.rglob('*.class')); full=EV/(label+'-strict-full.json')
    command(label+'-strict',[J21/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier',
         '--original',ORIGINAL,'--recompiled',classes,'--output',full],
         [ORIGINAL,TOOLS/'RecoveredClassVerifier.java',BUILD/'tools/RecoveredClassVerifier.class',J21/'bin/java.exe']+files,'strict-oracle',(0,1))
    report=load(full)
    assert sorted(x['entry'] for x in report['results'])==sorted(p.relative_to(classes).as_posix() for p in files)
    compact={k:v for k,v in report.items() if k!='original_only'}; compact['full_report']=rec(full)
    save(EV/(label+'-strict-selected.json'),compact)
    print(json.dumps({k:report[k] for k in ['selected','matched','mismatched','unresolved']}),flush=True)

def adapt(resume=False):
    checked(load(EV/'protected-before.json')['files'])
    oldinputs=load(ROOT/'decompiled/roundtrip-candidates/lifecycle-v5/evidence/inputs.json')
    asm=[ROOT/r['path'] for r in oldinputs['asm']]; checked(oldinputs['asm'])
    helper_sources=[TOOLS/'PruneDeadFrameLocals.java',TOOLS/'RestoreSyntheticMethodNames.java',
                    ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
    if not resume:
        save(EV/'adaptation-protected-before.json',dict(files=[rec(p) for p in helper_sources+asm],
             hypothesis='Trial 02 has only four StackMapTable residuals; test unchanged compact dead-local pruning on both complete new source units. No type/name/member adapters.'))
        command('compile-unchanged-adaptation-and-export-tools',[J17/'bin/javac.exe','--release','17','-proc:none','-implicit:none','-g:none',
             '-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(map(str,asm)),'-d',BUILD/'tools']+helper_sources,
             helper_sources+asm+[J17/'bin/javac.exe'],'tool-compile')
    else:
        assert load(EV/'commands/trial-02-candidate-snapshot.json')['exit_code']==2
        assert not (EV/'trial-02-input-snapshot.tsv').exists()
        checked(load(EV/'adaptation-protected-before.json')['files'])
    cp=os.pathsep.join(map(str,[BUILD/'tools']+asm))
    raw=BUILD/'trial-02-classes'; files=sorted(raw.rglob('*.class'))
    snapshot=BUILD/'trial-02-input-snapshot.tsv'
    command('trial-02-candidate-snapshot-build-destination',[J21/'bin/java.exe','-Xmx768m','-cp',cp,'PruneDeadFrameLocals',
         '--snapshot','--input',raw,'--report',snapshot],files+helper_sources+asm,'candidate-snapshot')
    shutil.copyfile(snapshot,EV/snapshot.name)
    out=BUILD/'trial-02-pruned-classes'; audit=BUILD/'trial-02-frame-pruning.json'
    result=command('trial-02-prune',[J21/'bin/java.exe','-Xmx768m','-cp',cp,'PruneDeadFrameLocals',
         '--input',raw,'--expect-input',snapshot,'--source',TOOLS/'PruneDeadFrameLocals.java',
         '--encoding','compact','--output',out,'--report',audit],
         files+[snapshot]+helper_sources+asm,'candidate-only-frame-transform',(0,2))
    if audit.exists(): shutil.copyfile(audit,EV/audit.name)
    if result['exit_code']==0: verify('trial-02-pruned',out)
    # New read-only complete fact exports, never repetitions of a completed invocation.
    stages=[('trial-01',BUILD/'trial-01-classes'),('trial-02',raw)]
    if result['exit_code']==0: stages.append(('trial-02-pruned',out))
    for label,classes in stages:
        command(label+'-all-facts',[J21/'bin/java.exe','-Xmx768m','-cp',cp,'PipelineFacts',ORIGINAL,classes,
             EV/(label+'-all-differences.json'),label],
             [ORIGINAL,TOOLS/'RecoveredClassVerifier.java']+helper_sources+sorted(classes.rglob('*.class'))+asm,'read-only-all-fact-export')
    if result['exit_code']==0:
        for i,n in enumerate(NAMES):
            v=command('adapted-'+str(i+1)+'-javap',[J17/'bin/javap.exe','-v','-p','-c','-s','-classpath',out,n.replace('/','.')],
                 sorted(out.rglob('*.class'))+[J17/'bin/javap.exe'],'static-disassembly')
            text(EV/'disassembly'/('adapted-'+str(i+1)+'.txt'),v['stdout'])

if __name__=='__main__':
    if sys.argv[1]=='setup': setup()
    elif sys.argv[1]=='trial': trial(int(sys.argv[2]))
    elif sys.argv[1]=='adapt': adapt()
    elif sys.argv[1]=='resume-adapt': adapt(resume=True)
    else: raise RuntimeError('Unknown operation')
