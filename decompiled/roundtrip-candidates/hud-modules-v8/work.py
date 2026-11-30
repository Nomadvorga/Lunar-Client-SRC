"""Bounded new feature compilation; all target operations parse bytes only."""
import datetime
import difflib
import hashlib
import json
import pathlib
import re
import subprocess
import sys
import zipfile
from pin_inputs import ROOT, SCOPE as OWN, pin, now

EV = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/hud-modules-v8-proof'
J17 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
J21 = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')
JAVA, JAVAC, JAVAP = J21/'bin/java.exe', J17/'bin/javac.exe', J17/'bin/javap.exe'
BASE = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
LEAF = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
ACTIVE = ['hurt-cam', 'hit-color', 'momentum', 'reach-display']
DISCOVERY = json.loads((EV/'discovery.json').read_text(encoding='utf-8'))
SELECTED = [next(r for r in DISCOVERY['candidates'] if r['module'] == m) for m in ACTIVE]
OWNERS = {r['module']:r['owner'] for r in SELECTED}
TOOLDIR = ROOT/'fabric-mod/tools/deobfuscation'
TOOLS = [TOOLDIR/(n+'.java') for n in ['CompilationNamespaceView','RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals']]
TOOLS += [ROOT/'decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java']
DEPS = [ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies'/n for n in ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar','lombok-1.18.30.jar']]
FASTUTIL = ROOT/'decompiled/roundtrip-candidates/hud-modules-v7/dependencies/fastutil-declarations-view.jar'
ASM = ';'.join(str(p) for p in DEPS[:4])
CP = str(BUILD/'tools')+';'+ASM

def sha_bytes(b): return hashlib.sha256(b).hexdigest()
def sha(p):
    with pathlib.Path(p).open('rb') as f: return hashlib.file_digest(f, 'sha256').hexdigest()
def rel(p):
    p = pathlib.Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()
def rec(p):
    p = pathlib.Path(p)
    return dict(path=rel(p), sha256=sha(p), bytes=p.stat().st_size)
def write(p, data):
    p = pathlib.Path(p)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('xb') as f: f.write(data.encode('utf-8') if isinstance(data, str) else data)
def save(p, data): write(p, json.dumps(data, indent=2, ensure_ascii=True)+'\n')
def load(p): return json.loads(pathlib.Path(p).read_text(encoding='utf-8-sig'))
def files(p): return sorted(x for x in pathlib.Path(p).rglob('*') if x.is_file())

def run(name, exe, args, inputs=(), allowed=(0,), kind='offline'):
    prefix = EV/'commands'/name
    assert not prefix.with_suffix('.command.json').exists(), 'Refuse replay: '+name
    native = [pathlib.Path(exe), *map(pathlib.Path, inputs)]
    protected = [p for p in native if not p.is_relative_to(OWN) and not p.is_relative_to(BUILD)]
    pin(protected)
    driver = pathlib.Path(__file__)
    snapshot = EV/'driver-revisions'/(sha(driver)+'.py')
    if not snapshot.exists(): write(snapshot, driver.read_bytes())
    save(prefix.with_suffix('.command.json'), dict(cwd=str(ROOT), executable=rec(exe), argv=[str(a) for a in args],
         inputs=[rec(p) for p in native[1:]], driver=rec(driver), driverSnapshot=rec(snapshot), startedUtc=now(),
         kind=kind, targetClassLoading=False, expandedArgfiles=[]))
    try:
        result = subprocess.run([str(exe), *map(str, args)], cwd=ROOT, capture_output=True, timeout=240)
    except Exception as error:
        save(prefix.with_suffix('.exception.json'), dict(type=type(error).__name__, message=str(error), finishedUtc=now()))
        raise
    write(prefix.with_suffix('.stdout.log'), result.stdout)
    write(prefix.with_suffix('.stderr.log'), result.stderr)
    save(prefix.with_suffix('.result.json'), dict(exitCode=result.returncode, finishedUtc=now(),
         stdout=rec(prefix.with_suffix('.stdout.log')), stderr=rec(prefix.with_suffix('.stderr.log'))))
    print(name, 'exit', result.returncode, flush=True)
    assert result.returncode in allowed, result.stderr.decode('utf-8','replace')
    return result.returncode

def checked_zip(p):
    z = zipfile.ZipFile(p)
    names = z.namelist()
    assert len(names) == len(set(names)), 'Duplicate entries'
    classes = [n for n in names if n.endswith('.class')]
    assert len(classes) == len({n.casefold() for n in classes}), 'Class case ambiguity'
    assert not any(n.startswith('META-INF/versions/') and n.endswith('.class') for n in names), 'Multi-release ambiguity'
    assert not any(n.startswith('/') or '..' in n.split('/') or '\\' in n for n in names), 'Unsafe entry'
    return z

def init():
    assert not BUILD.exists()
    pin([*TOOLS, *DEPS, FASTUTIL])
    before_python = dict(path=str(pathlib.Path(sys.executable).resolve()), sha256=sha(sys.executable),
                         observedUtc=now(), role='after-initial-use-environment-only',
                         qualification='Python already ran setup/discovery. This is not a retrospective before-use pin.')
    save(EV/'environment-after-initial-use.json', dict(python=sys.version, executable=before_python, platform=sys.platform,
         taskDate='2026-11-30', observedUtc=now(), machineClockQualification='UTC receipts preserve the actual machine clock, which differs from the supplied task date.'))
    for j in [J17, J21]: pin([j/p for p in ['bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','release']])
    assert sha(ROOT/'lunar-original.jar') == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert sha(TOOLS[1]) == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    assert all(not r['baselineOverlap'] and not r['holderOverlap'] for r in SELECTED)
    assert all([e['entry'] for e in r['closure']] == [r['owner']+'.class'] for r in SELECTED)
    save(EV/'selection.json', dict(selected=SELECTED, frozenBaseline=dict(ordinary=251,adapted=198,union=449),
         historicalHolderCount=92, allSelectedNew=True, fullOwnedNestedClosures=True,
         excluded=['FPS','Coordinates','Combo','Playtime','Clock unsupported annotations','CPS/Day Counter known bridge problem',
                   'HUD editor/layout','event implementations','generic lifecycle/settings','input','resources','math helpers'],
         budget=dict(materialTargetCompilerHypotheses=3, optionalRegisteredPassingSubset=1),
         claim='Complete emitted implementation source units only, with genuine binary dependency boundaries; no behavior/event/pixel claim.'))
    BUILD.mkdir(parents=True)
    run('01-java-version', JAVA, ['-version'])
    run('02-javac-version', JAVAC, ['-version'])
    run('03-tools-compile', JAVAC, ['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',ASM,'-d',BUILD/'tools',*TOOLS], [*TOOLS,*DEPS], kind='helper-compiler')
    run('04-original-feature-javap', JAVAP, ['-p','-c','-s','-v','-classpath',ROOT/'lunar-original.jar',*[o.replace('/','.') for o in OWNERS.values()]], [ROOT/'lunar-original.jar'], kind='original-byte-disassembly')

def setup():
    witness = EV/'commands/04-original-feature-javap.stdout.log'
    text = witness.read_bytes().decode('latin-1')
    unsupported = [dict(line=i+1,text=s) for i,s in enumerate(text.splitlines()) if re.match(r'\s*Runtime(?:Invisible|Visible)TypeAnnotations:', s)]
    preflight = dict(witness=rec(witness), findings=unsupported,
         qualification='Literal emitted javap attribute headings, not merely constant-pool strings. Raw localized stdout is retained; Latin-1 is a byte-preserving view for ASCII heading inspection. Unsupported classes are never promoted.')
    if (EV/'unsupported-preflight.json').exists():
        assert load(EV/'unsupported-preflight.json') == preflight
    else:
        save(EV/'unsupported-preflight.json', preflight)
    assert not unsupported, unsupported
    with checked_zip(ROOT/'lunar-original.jar') as z:
        owners = {n[:-6] for n in z.namelist() if n.endswith('.class')}
        canonical = {o.replace('/','.').replace('$','.'):o for o in owners}
        refs = set(OWNERS.values())
        raw_sources = {}
        for mod, owner in OWNERS.items():
            p = ROOT/'decompiled/render-complete/raw'/(owner+'.java')
            pin([p]); source = p.read_text(encoding='utf-8')
            raw_sources[mod] = source
            for token in re.findall(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*', source):
                while '.' in token:
                    if token in canonical: refs.add(canonical[token]); break
                    token = token.rsplit('.',1)[0]
        prefixes = sorted({o for r in refs for o in owners if r.startswith(o+'/')})
        assert not set(prefixes)&set(OWNERS.values())
        aliases = [dict(original=o,temporary='recovery/hudmodules/v8/c'+str(i)+'/'+o.rsplit('/',1)[-1],originalClassSha256=sha_bytes(z.read(o+'.class'))) for i,o in enumerate(prefixes)]
        native = BASE+'/'+LEAF
        config = dict(schemaVersion=1, originalJarSha256=sha(ROOT/'lunar-original.jar'), aliases=aliases,
                      visibility=[dict(owner=native,name='RRHOIIORCCIIIOHRICCCOIRCCORIII',
                                       descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;',
                                       expectedOriginalClassSha256=sha_bytes(z.read(native+'.class')))])
    save(OWN/'namespace.json', config)
    mapping = {a['original']:a['temporary'] for a in aliases}
    patches = []
    for mod, source in raw_sources.items():
        owner = OWNERS[mod]
        p = ROOT/'decompiled/render-complete/raw'/(owner+'.java')
        write(OWN/'source-inputs'/(owner+'.java'), p.read_bytes())
        def replace(match):
            whole = token = match[0]
            while '.' in token:
                if token in canonical:
                    o = canonical[token]
                    return mapping[o].replace('/','.').replace('$','.')+whole[len(token):] if o in mapping else whole
                token = token.rsplit('.',1)[0]
            return whole
        out = '\n'.join(line if line.lstrip().startswith('package ') else re.sub(r'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*', replace, line) for line in source.split('\n'))
        out = re.sub(r'\(Parent ([A-Za-z0-9_]+)\)', r'(\1)', out)
        dest = OWN/'sources-01'/(owner+'.java')
        write(dest, out)
        patches.append(dict(module=mod, source=rec(p), rawSnapshot=rec(OWN/'source-inputs'/(owner+'.java')),candidate=rec(dest),
                            changes='Reversible dependency aliases; omit CFR Parent lambda placeholders for genuine target typing. No bodies invented.',
                            diff=''.join(difflib.unified_diff(source.splitlines(True),out.splitlines(True),fromfile='raw',tofile='sources-01'))))
    save(EV/'initial-source-repairs.json', patches)
    save(EV/'namespace-basis.json', dict(aliases=[dict(alias=a,witnesses=sorted(r for r in refs if r.startswith(a['original']+'/'))) for a in aliases],
         visibilityBasis='Exact prior NativeBase synthetic public bridge visibility, carried read-only from pinned FPS-v2/hud-modules-v7 evidence. Dependency lookup-only; never applied to candidate outputs.'))
    run('05-namespace-view', JAVA, ['-Xmx1024m','-cp',CP,'CompilationNamespaceView','build-view','--config',OWN/'namespace.json','--input',ROOT/'lunar-original.jar','--output',BUILD/'namespace','--tool-source',TOOLS[0]], [OWN/'namespace.json',ROOT/'lunar-original.jar',*TOOLS,*DEPS],kind='dependency-view')
    print('namespace aliases', len(aliases), flush=True)

def strict(label, out):
    emitted = sorted(out.rglob('*.class'))
    if not emitted: return None
    report = EV/(label+'.strict-full.json')
    run(label+'-strict', JAVA, ['-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',out,'--output',report], [ROOT/'lunar-original.jar',TOOLS[1],*emitted],allowed=(0,1),kind='strict-oracle')
    j = load(report)
    assert sorted(r['entry'] for r in j['results']) == [p.relative_to(out).as_posix() for p in emitted]
    print(label, {k:j[k] for k in ['selected','matched','mismatched','unresolved']}, flush=True)
    if not j['unresolved']:
        run(label+'-facts', JAVA, ['-Xmx768m','-cp',CP,'PipelineFacts',ROOT/'lunar-original.jar',out,EV/(label+'.facts.json'),label], [ROOT/'lunar-original.jar',*TOOLS,*emitted,*DEPS],kind='parse-only-facts')
    return j

def trial(label, source_dir, mods, hypothesis, extra=()):
    assert label in ['01','02','03','04-final']
    p = BUILD/('trial-'+label)
    assert not p.exists()
    (p/'raw').mkdir(parents=True); (p/'empty-sourcepath').mkdir()
    sources = [OWN/source_dir/(OWNERS[m]+'.java') for m in mods]
    save(EV/('trial-'+label)/'hypothesis.json', dict(hypothesis=hypothesis,modules=mods,sources=[rec(s) for s in sources],allEmittedSelected=True))
    for s in sources: write(EV/('trial-'+label)/'source-snapshot'/s.relative_to(OWN/source_dir),s.read_bytes())
    classpath = [BUILD/'namespace/view.jar',DEPS[-1],FASTUTIL,*extra]
    code = run('trial-'+label+'-compile', JAVAC, ['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-XDdeduplicateLambdas=false','-sourcepath',p/'empty-sourcepath','-classpath',';'.join(str(x) for x in classpath),'-d',p/'raw',*sources], [*sources,*classpath],allowed=(0,1),kind='target-compiler')
    emitted = sorted((p/'raw').rglob('*.class'))
    save(EV/('trial-'+label)/'emitted.json', dict(exitCode=code,classes=[dict(entry=x.relative_to(p/'raw').as_posix(),**rec(x)) for x in emitted],completeCompilerScope=True,
         qualification='Any MATCH from nonzero compiler exit is individual-only and not accepted as a successful compilation.'))
    if emitted:
        strict('trial-'+label+'-raw',p/'raw')
        run('trial-'+label+'-inverse', JAVA, ['-Xmx768m','-cp',CP,'CompilationNamespaceView','restore','--config',OWN/'namespace.json','--input',p/'raw','--output',p/'inverse','--tool-source',TOOLS[0]], [OWN/'namespace.json',*emitted,*TOOLS,*DEPS],kind='candidate-inverse-types')
        strict('trial-'+label+'-inverse',p/'inverse/classes')

def names(label):
    facts = load(EV/('trial-'+label+'-inverse.facts.json'))
    inp = BUILD/('trial-'+label)/'inverse/classes'
    out = BUILD/('trial-'+label)/'named'
    spec = ['synthetic-method-names-v1']; mappings=[]
    for r in facts['results']:
        owner = r['entry'][:-6]
        spec.append('\t'.join(['class',owner,sha(inp/r['entry'])]))
        old = {}; new = {}
        for d in r['allDifferences']:
            if d['fact'].startswith('method/') and d['fact'].endswith('/declaration'):
                name, descriptor = json.loads(d['fact'][7:-12])
                for key,dest in [('baseline',old),('candidate',new)]:
                    flags = int(d[key]) if d.get(key) is not None else None
                    if flags is not None and flags&0x1000:
                        assert descriptor not in dest, 'Ambiguous synthetic descriptor'
                        dest[descriptor] = (name,flags)
        assert old.keys() == new.keys()
        for descriptor,(original_name,access) in sorted(old.items()):
            candidate_name,candidate_access = new[descriptor]
            assert candidate_access == access and candidate_name.startswith('lambda$') and candidate_name != original_name
            spec.append('\t'.join(['method',owner,candidate_name,original_name,descriptor,f'{access:04x}']))
            mappings.append(dict(owner=owner,descriptor=descriptor,originalName=original_name,candidateName=candidate_name,access=access,
                                 basis='Unique synthetic declaration descriptor/access pair in complete original/candidate parser facts; retained original disassembly.'))
    specpath = OWN/('method-names-'+label+'.tsv')
    write(specpath,'\n'.join(spec)+'\n')
    save(EV/('trial-'+label+'-method-name-basis.json'),dict(mappings=mappings,facts=rec(EV/('trial-'+label+'-inverse.facts.json')),witness=rec(EV/'commands/04-original-feature-javap.stdout.log')))
    if not mappings:
        save(EV/('trial-'+label+'-names-noop.json'),dict(reason='No synthetic declaration names differ; no native transformation required.',classes=[rec(p) for p in files(inp)]))
        return
    run('trial-'+label+'-names', JAVA, ['-Xmx768m','-cp',CP,'RestoreSyntheticMethodNames',inp,specpath,out,EV/('trial-'+label+'-names.audit.json')], [specpath,*files(inp),TOOLS[2],*DEPS],kind='candidate-synthetic-names')
    strict('trial-'+label+'-named',out)

def prune(label):
    inp = BUILD/('trial-'+label)/'named'; out = BUILD/('trial-'+label)/'pruned'
    spec = OWN/('prune-input-'+label+'.tsv')
    write(spec,'# prune-dead-frame-locals-input-v1\n'+''.join(sha(p)+'\t'+p.relative_to(inp).as_posix()+'\n' for p in files(inp)))
    report = BUILD/('trial-'+label)/'prune.audit.json'
    run('trial-'+label+'-prune', JAVA, ['-Xmx768m','-cp',CP,'PruneDeadFrameLocals','--input',inp,'--expect-input',spec,'--source',TOOLS[3],'--encoding','compact','--output',out,'--report',report], [spec,*files(inp),TOOLS[3],*DEPS],allowed=(0,2),kind='candidate-frame-prune')
    if report.exists(): write(EV/('trial-'+label+'-prune.audit.json'),report.read_bytes())
    if not out.exists(): return
    strict('trial-'+label+'-pruned',out)
    run('trial-'+label+'-prune-preservation', JAVA, ['-Xmx768m','-cp',CP,'PipelineFacts',inp,out,EV/('trial-'+label+'-prune-preservation.facts.json'),'candidate-frame-preservation'], [*files(inp),*files(out),*TOOLS,*DEPS],kind='parse-only-preservation')
    assert all(d['fact'].endswith('/StackMapTable') for r in load(EV/('trial-'+label+'-prune-preservation.facts.json'))['results'] for d in r['allDifferences'])

if __name__ == '__main__':
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    action = sys.argv[1]
    if action == 'init': init()
    elif action in ['setup','setup-resume']: setup()
    elif action == 'trial01': trial('01','sources-01',ACTIVE,'New complete Hurt Cam/Hit Color/Momentum/Reach Display source closures; javac17, genuine reversible namespace view, carried exact-entry fastutil ABI, exact local JOML Math declaration entry; inferred CFR Parent lambda target types.',[OWN/'dependencies/joml-math-declarations-view.jar'])
    elif action == 'names01': names('01')
    elif action == 'prune01': prune('01')
    elif action == 'trial02': trial('02','sources-02',ACTIVE,'Explicit original-witnessed Hurt Cam setting-array overloads plus a genuine exact local native-version declaration closure for the missing overloaded-builder ABI; all four new units retained.',[OWN/'dependencies/joml-math-declarations-view.jar',OWN/'dependencies/native-version-declarations-view.jar'])
    elif action == 'names02': names('02')
    elif action == 'prune02': prune('02')
    elif action == 'trial03': trial('03','sources-03',ACTIVE,'Final material source hypothesis: original-witnessed explicit branch stores in Hurt Cam/Hit Color/Momentum; Hit Color local declaration split; Momentum player/X/Y/Z local ordering. Reach Display carried unchanged. Genuine exact local dependencies and compiler flags unchanged.',[OWN/'dependencies/joml-math-declarations-view.jar',OWN/'dependencies/native-version-declarations-view.jar'])
    elif action == 'prune03': prune('03')
    else: raise ValueError(action)
