from support import *
import struct

JDK = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA, JAVAC, JAVAP = [JDK / 'bin' / n for n in ['java.exe','javac.exe','javap.exe']]
ORIGINAL = ROOT / 'lunar-original.jar'
VERIFIER = ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
BASE = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/'
GUI = BASE + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/'
OWNERS = [GUI + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', GUI + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
EXPECTED = sorted(o + '.class' for o in OWNERS)
DEP = OWN / 'dependencies/h1-exact.jar'

def parents(data):
    # Static class-header reader only; no target loading.
    count = struct.unpack_from('>H', data, 8)[0]
    cp, i, n = [None] * count, 10, 1
    while n < count:
        tag = data[i]; i += 1
        if tag == 1:
            size = struct.unpack_from('>H', data, i)[0]; i += 2
            cp[n] = data[i:i+size].decode('utf-8', errors='replace'); i += size
        elif tag in [7,8,16,19,20]:
            cp[n] = struct.unpack_from('>H', data, i)[0]; i += 2
        elif tag in [3,4,9,10,11,12,17,18]: i += 4
        elif tag in [5,6]: i += 8; n += 1
        elif tag == 15: i += 3
        else: raise ValueError(tag)
        n += 1
    _, this, sup, cnt = struct.unpack_from('>HHHH', data, i)
    ids = [sup] + list(struct.unpack_from('>' + 'H'*cnt, data, i+8))
    return [cp[cp[x]] for x in ids if x]

def setup():
    if BUILD.exists():
        assert (EVID/'runner-failure-setup.json').exists()
        assert not (EVID/'commands').exists(), 'No completed proof may be replayed'
        failed = OWN/'archives/setup-rejected-empty-dependency-view.jar'
        failed.parent.mkdir(exist_ok=True)
        DEP.rename(failed)
        write(EVID/'setup-rejection-disposition.json',dict(
            cause='Archive has META-INF/LICENSE.txt and META-INF/license.txt resource aliases; no class aliases or duplicate entries.',
            correction='Require global exact-name uniqueness and class-only case uniqueness, then exact selected/dependency ownership.',
            rejectedArchive=rel(failed),sha256=sha(failed.read_bytes()),
            noCompilerOrOracleInvokedBeforeCorrection=True))
    for name in ['empty-sourcepath','empty-classpath','tools','h1-raw']:
        (BUILD / name).mkdir(parents=True,exist_ok=True)
    assert pin(ORIGINAL,'immutable original archive')['sha256'] == '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert pin(VERIFIER,'frozen oracle','after-initial-header-read-before-measurement')['sha256'] == 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
    for p in sorted(JDK.rglob('*')):
        if p.is_file(): pin(p,'genuine installed JDK context','before-first-Java-invocation')
    for p in [pathlib.Path(sys.executable), pathlib.Path(sys.base_prefix)/'python312.dll', pathlib.Path(sys.base_prefix)/'python3.dll']:
        pin(p,'Python runtime','current-after-initial-python-execution')
    reserved = json.loads((EVID/'reservation-check.json').read_text())
    assert not set(OWNERS) & set(reserved['reservedOwners'])
    units, closure = [], []
    for owner in OWNERS:
        src = ROOT / 'decompiled/render-complete/raw' / (owner + '.java')
        observation = pin(src, 'selected raw source', 'after-initial-source-read-before-snapshot')
        data = src.read_bytes()
        for folder in ['sources', 'compiler-inputs/h1']:
            dest = OWN / folder / (owner + '.java')
            dest.parent.mkdir(parents=True, exist_ok=True); dest.write_bytes(data)
        units.append(dict(owner=owner, originalSource=observation, source=rel(OWN/'sources'/(owner+'.java')),
                          compilerInput=rel(OWN/'compiler-inputs/h1'/(owner+'.java')),
                          sourceSha256=sha(data), compilerInputSha256=sha(data), changes=[]))
    suppliers = [BASE+'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
                 BASE+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR',
                 BASE+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
                 GUI+'HRRIHIOIRHRCOCIHRHIRIHRROCOOHI']
    DEP.parent.mkdir(parents=True,exist_ok=True)
    donor_rows = []
    with zipfile.ZipFile(ORIGINAL) as z, zipfile.ZipFile(DEP,'w',zipfile.ZIP_DEFLATED) as view:
        names = z.namelist()
        classes=[n for n in names if n.endswith('.class')]
        assert len(names) == len(set(names))
        assert len(classes) == len(set(n.casefold() for n in classes))
        for owner in OWNERS:
            selected = sorted(n for n in names if n == owner+'.class' or n.startswith(owner+'$'))
            assert selected == [owner+'.class'], selected
            assert not any(n.startswith('META-INF/versions/') and n.endswith('/'+owner+'.class') for n in names)
            data = z.read(selected[0])
            closure.append(dict(owner=owner, entry=selected[0], originalSha256=sha(data), bytes=len(data),
                                major=struct.unpack_from('>H',data,6)[0]))
        seen = set()
        while suppliers:
            owner = suppliers.pop(0)
            if owner in seen or owner.startswith('java/'): continue
            assert owner not in OWNERS
            seen.add(owner)
            entry = owner+'.class'
            assert entry in names
            assert not any(n.startswith('META-INF/versions/') and n.endswith('/'+entry) for n in names)
            data = z.read(entry)
            view.writestr(entry,data)
            ancestor = parents(data)
            suppliers.extend(ancestor)
            donor_rows.append(dict(entry=entry, sha256=sha(data), bytes=len(data), donor=rel(ORIGINAL), parents=ancestor))
    assert sorted(r['entry'] for r in members(DEP)) == sorted(r['entry'] for r in donor_rows)
    write(EVID/'dependency-view.json', dict(archive=rel(DEP),sha256=sha(DEP.read_bytes()),entries=donor_rows,
          orderedClasspath=[rel(DEP)],targetImplementationsExcluded=EXPECTED,unchangedDonorBytes=True,
          wholeDonorJarAppended=False,compileOnly=True,recursiveRuntimeClosure=False))
    write(OWN/'selection.json',dict(schema='input-controls-v10-preregistration-v1',registeredAtUtc=now(),
          baseline=598,hypothesis='H1 unchanged complete GUI input-delivery and Yes/No callback control interfaces; javac17 --release17',
          sourceWitness='Both sources are annotation-free. GUI interface declares mouse/key methods and primitive/Optional defaults; Yes/No control supplies a no-op BiConsumer lambda and parent button ID.',
          expectedEntries=EXPECTED,originalClosures=closure,sourceUnits=units,dependencies=donor_rows,
          orderedClasspath=[rel(DEP)],reservedIntersection=[],maximumMaterialHypotheses=3,
          optionalCompleteSubsetPreregistered=False,noClientExecution=True,frozenPolicy='resolved-class-structure-v1'))
    cmd('01-javac-version',[JAVAC,'-version'],'compiler identity',[JAVAC,JDK/'release'])
    cmd('02-java-version',[JAVA,'-version'],'tool JVM identity',[JAVA,JDK/'release'])
    r=cmd('03-compile-frozen-oracle',[JAVAC,'-J-Xmx512m','-proc:none','-implicit:none','-g:none','--release','17',
          '-sourcepath',BUILD/'empty-sourcepath','-classpath',BUILD/'empty-classpath','-d',BUILD/'tools',VERIFIER],
          'offline frozen verifier compilation',[JAVAC,VERIFIER])
    assert r['exitCode']==0
    for i,owner in enumerate(OWNERS):
        r=cmd('04-original-javap-'+str(i),[JAVAP,'-J-Xmx256m','-v','-p','-c','-s','-classpath',ORIGINAL,owner.replace('/','.')],
              'original static bytecode witness',[JAVAP,ORIGINAL])
        assert r['exitCode']==0
    print('SETUP COMPLETE',len(donor_rows),'genuine dependency entries',flush=True)

def strict(label, directory):
    report = EVID/(label+'-strict-full.json')
    r=cmd(label+'-strict',[JAVA,'-Xmx512m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ORIGINAL,
          '--recompiled',directory,'--output',report], 'full unchanged strict structural comparison',
          [JAVA,ORIGINAL,VERIFIER]+sorted((BUILD/'tools').rglob('*.class'))+sorted(directory.rglob('*.class')))
    data=json.loads(report.read_text())
    print(json.dumps({k:v for k,v in data.items() if not isinstance(v,(list,dict))}),flush=True)
    print(json.dumps(data.get('summary',{})),flush=True)
    return r,data

def trial():
    s=json.loads((OWN/'selection.json').read_text())
    sources=[ROOT/r['compilerInput'] for r in s['sourceUnits']]
    for p,row in zip(sources,s['sourceUnits']): assert sha(p.read_bytes())==row['compilerInputSha256']
    r=cmd('05-h1-target-compile',[JAVAC,'-J-Xmx512m','-proc:none','-implicit:none','-g:none','-encoding','UTF-8',
          '--release','17','-sourcepath',BUILD/'empty-sourcepath','-classpath',DEP,'-d',BUILD/'h1-raw']+sources,
          'target source compilation H1',[JAVAC,DEP,OWN/'selection.json']+sources)
    outputs=archive(BUILD/'h1-raw',OWN/'archives/h1-all-emitted.jar')
    write(EVID/'h1-emissions.json',dict(compilerExit=r['exitCode'],files=outputs,expectedEntries=EXPECTED,
          exactClosure=sorted(x['entry'] for x in outputs)==EXPECTED))
    if r['exitCode']!=0: return
    assert sorted(x['entry'] for x in outputs)==EXPECTED
    strict('06-h1-raw',BUILD/'h1-raw')
    for i,owner in enumerate(OWNERS):
        cmd('07-h1-candidate-javap-'+str(i),[JAVAP,'-J-Xmx256m','-v','-p','-c','-s','-classpath',BUILD/'h1-raw',owner.replace('/','.')],
            'candidate static disassembly',[JAVAP,BUILD/'h1-raw'/(owner+'.class')])

if __name__=='__main__':
    try: {'setup':setup,'trial':trial}[sys.argv[1]]()
    except BaseException as e:
        import traceback
        write(EVID/('runner-failure-'+sys.argv[1]+'.json'),dict(error=repr(e),traceback=traceback.format_exc(),argv=sys.argv,observedAtUtc=now()))
        raise
