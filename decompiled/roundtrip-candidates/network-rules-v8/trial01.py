"""Material hypothesis one: complete JDK-only HTTP contract/value source closure."""
from work import *

PREFIX='com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'
NAMES=['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
       'COCIOCRRHIIRIROIHICIROOIIHCHIR','CRIHCRIRROOHHOHCCHOCIICHHIRRHR',
       'CRRRHIIOROHIIOHRHHHRHOHIHCROHC','HCOOHOOCIIIHOICIOCHCOCCOIIIIIH',
       'OCOCOCCRHCHOHCCHOROCHRHOIIIIRR']
ALIASES=['HttpResponseValue','HttpProgressCallback','ServerVariableValue','RequestNameValue',
         'HttpResponseException','RequestStringHelpers','ServerUrlTemplate']

def main():
    build=ROOT/'fabric-mod/build/network-rules-v8-trial-01'; assert not build.exists(); build.mkdir()
    snapshots=HERE/'sources-trial-01'; assert not snapshots.exists()
    selected=[PREFIX+n+'.class' for n in NAMES]
    frozen={r['entry'] for r in json.loads(BASE.read_text())['classes']}
    assert not set(selected)&frozen
    m=parser(); witnesses=[]; sources=[]; closures=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        entries=z.namelist(); assert len(entries)==len(set(entries))
        for name,alias,entry in zip(NAMES,ALIASES,selected):
            closure=[n for n in entries if n==entry or n.startswith(entry[:-6]+'$') and n.endswith('.class')]
            assert closure==[entry], (entry,closure)
            assert not any(n.startswith('META-INF/versions/') and n.endswith('/'+entry) for n in entries)
            assert not entry.startswith('com/lunarclient/apollo/mods/impl/')
            cf=m.ClassFile(z.read(entry)); assert cf.owner+'.class'==entry
            attrs=[a for a,b in cf.attributes]
            attrs += [a['name'] for member in cf.fields+cf.methods for a in member['attributes']]
            assert not set(attrs)&{'Record','RuntimeVisibleTypeAnnotations','RuntimeInvisibleTypeAnnotations'}, (entry,attrs)
            witnesses.append(dict(entry=entry,sha256=cf.sha256,fields=cf.fields,methods=cf.methods,
                 attributes=[dict(name=a,sha256=digest(b)) for a,b in cf.attributes],bootstraps=cf.bootstraps))
            p=SOURCE_ROOT/(PREFIX+name+'.java'); pin([p],'selected untouched CFR source')
            out=snapshots/(PREFIX+name+'.java');out.parent.mkdir(parents=True,exist_ok=True);out.write_bytes(p.read_bytes());sources.append(out)
            closures.append(dict(alias=alias,source=rel(out),sourceSha256=sha(out),donorSource=rel(p),
                 donorSourceSha256=sha(p),unchangedSource=True,originalClosure=closure,baselineIntersection=[]))
    save(EV/'trial-01-original-bytecode.json',witnesses)
    save(EV/'source-unit-closures-input.json',closures)
    raw=build/'raw';raw.mkdir();empty=build/'empty-sourcepath';empty.mkdir();emptycp=build/'empty-classpath';emptycp.mkdir()
    argv=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8',
          '-sourcepath',empty,'-classpath',emptycp,'-d',raw,*sources]
    save(EV/'trial-01-hypothesis.json',dict(materialCompilerHypothesis=1,
        rationale='Seven previously unselected, complete HTTP response/callback, request value, server-variable/template and request-string contracts form a JDK-only source closure. Compile genuine unchanged CFR source bytes without exposing unrelated client namespaces or any dependency implementation to javac.',
        selected=selected,sourceOwnership='Each original lexical source has exactly one original class and no nested or anonymous output.',
        baseline=dict(ordinary=251,adapted=198,union=449),baselineIntersection=[],historical92ExcludedByOwner=True,
        blocklistOrLegacyAddressRetried=False,authenticationOrEventOrApolloSourceSelected=False))
    save(EV/'trial-01-inputs.json',dict(argv=[str(p) for p in argv],expandedArgfiles=[],
        sourcePins=[dict(path=rel(p),sha256=sha(p),bytes=p.stat().st_size) for p in sources],
        helperPins=[dict(path=rel(p),sha256=sha(p)) for p in [pathlib.Path(__file__),HERE/'work.py']],
        jdkPins=[dict(path=rel(p),sha256=sha(p)) for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']],
        classpath=[],classpathDirectory=rel(emptycp),processorExecution=False,implicitSources=False))
    result=run('trial-01-javac',argv); output=archive(raw,'trial-01-raw')
    names={r['entry'] for r in output['entries']}
    save(EV/'trial-01-emission.json',dict(compilerExit=result['exit'],archive=output,expected=selected,
         missing=sorted(set(selected)-names),unexpected=sorted(names-set(selected)),
         exactClosure=names==set(selected)))
    if names: compare('trial-01-raw-strict',raw)

if __name__=='__main__': main()
