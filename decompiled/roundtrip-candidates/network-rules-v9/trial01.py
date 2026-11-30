from work import *

SCHEMA = NETWORK+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
BUFFER = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
NETTY = ROOT/'fabric-mod/tools/production-smoke/libraries/io/netty'
DONORS = [NETTY/'netty-buffer/4.1.115.Final/netty-buffer-4.1.115.Final.jar',
          NETTY/'netty-common/4.1.115.Final/netty-common-4.1.115.Final.jar']

def prepare():
    assert not (EV/'selection.json').exists(), 'No replay'
    pin([__file__, *DONORS, RESERVATIONS, ORIGINAL, JAVA, JAVAC,
         JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release',TOOLS/'RecoveredClassVerifier.java'], 'trial01 input')
    reservations=json.loads(RESERVATIONS.read_text())
    excluded=set(reservations['reserved_owners'])
    old=ROOT/'decompiled/roundtrip-candidates/network-rules-v8/evidence/source-unit-closures.json'
    pin([old], 'explicit seven v8 exclusions')
    excluded.update(e[:-6] for row in json.loads(old.read_text()) for e in row['originalClosure'])
    selected=[SCHEMA,BUFFER]; assert not set(selected)&excluded
    BUILD.mkdir(parents=True,exist_ok=False)
    (BUILD/'empty-sourcepath').mkdir();(BUILD/'empty-classpath').mkdir()
    suppliers={}; jars=[]
    for donor in DONORS:
        with zipfile.ZipFile(donor) as z:
            names=z.namelist();assert len(names)==len(set(names))
            assert not any(n.startswith('META-INF/versions/') and n.endswith('.class') for n in names), 'No multi-release ambiguity'
            entries=[]
            for n in names:
                if not n.endswith('.class'):continue
                assert n not in suppliers, 'Duplicate supplier '+n
                b=z.read(n);suppliers[n]=(donor,b)
                entries.append(dict(entry=n,bytes=len(b),sha256=digest(b)))
            jars.append(dict(path=rel(donor),resolvedPath=str(donor),sha256=sha(donor),entries=entries,
                             duplicateClassEntries=0,multiReleaseClassEntries=0))
    assert not any(n[:-6] in selected for n in suppliers)
    save(EV/'supplier-archives.json',jars)
    # Resolve the complete declaration graph from ByteBuf, never traversing Code bodies.
    pending=['io/netty/buffer/ByteBuf'];seen={};jdk_needed=set();missing=[]
    while pending:
        owner=pending.pop()
        if owner in seen:continue
        if owner.startswith(('java/','javax/','jdk/','sun/')):
            jdk_needed.add(owner);continue
        entry=owner+'.class'
        if entry not in suppliers:
            missing.append(owner);continue
        donor,b=suppliers[entry];m=metadata(b)
        seen[owner]=dict(owner=owner,entry=entry,archive=rel(donor),archiveSha256=sha(donor),sha256=digest(b),bytes=len(b),metadata=m)
        pending.extend(ref for ref in m['abiReferences'] if ref not in seen)
    assert not missing, missing
    units=[]; original_rows=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist();assert len(names)==len(set(names))
        for owner,alias in zip(selected,['NetworkSchemaValue','PacketBufferContract']):
            source=SOURCES/(owner+'.java');pin([source], 'selected source before materialization')
            initial=source.read_bytes()
            dest=HERE/'sources-trial-01'/(owner+'.java');dest.parent.mkdir(parents=True,exist_ok=True);dest.write_bytes(initial)
            actual=HERE/'compiled-sources-trial-01'/(owner+'.java');actual.parent.mkdir(parents=True,exist_ok=True);actual.write_bytes(initial)
            pin([dest,actual], 'exact source and actual compiler input')
            b=z.read(owner+'.class'); m=metadata(b)
            jdk_needed.update(ref for ref in m['abiReferences'] if ref.startswith(('java/','javax/','jdk/','sun/')))
            closure=[n for n in names if n==owner+'.class' or n.startswith(owner+'$') and n.endswith('.class')]
            assert not set(n[:-6].split('$')[0] for n in closure)&excluded
            units.append(dict(owner=owner,alias=alias,originalClosure=closure,originalSha256=digest(b),
                              source=rel(dest),sourceSha256=sha(dest),compilerInput=rel(actual),compilerInputSha256=sha(actual),
                              sourceIdentifierBridge=False,sourceModification=False))
            original_rows.append(dict(entry=owner+'.class',sha256=digest(b),bytes=len(b),metadata=m))
    # Resolve every required platform declaration to a genuine installed JDK module entry.
    platform=[]; unresolved=set(jdk_needed)
    for jmod in sorted((JDK/'jmods').glob('*.jmod')):
        with zipfile.ZipFile(jmod) as z:
            available=set(z.namelist())
            matches=[o for o in unresolved if 'classes/'+o+'.class' in available]
            if not matches:continue
            pin([jmod], 'JDK platform declaration supplier before entry reads')
            for owner in matches:
                entry='classes/'+owner+'.class';b=z.read(entry)
                platform.append(dict(owner=owner,archive=str(jmod),archiveSha256=sha(jmod),entry=entry,sha256=digest(b),bytes=len(b)))
                unresolved.remove(owner)
    assert not unresolved, sorted(unresolved)
    save(EV/'dependency-entry-closure.json',dict(
        definition='Recursive non-JDK hierarchy, field/method descriptor, Signature and Exceptions declarations reachable from actual ByteBuf return type; implementation Code references are not a compiler dependency-closure requirement.',
        roots=['io/netty/buffer/ByteBuf'],orderedClasspath=[str(p) for p in DONORS],
        selectedOriginalsOnClasspath=False,donorClassCount=len(suppliers),reachableExternalDeclarations=list(seen.values()),
        requiredPlatformEntries=platform,unresolved=[],duplicates=[],multiReleaseSelection=[]))
    save(EV/'original-selected-metadata.json',original_rows)
    save(EV/'selection.json',dict(date='2026-11-30',confirmedUnion=453,wholeClientReadiness='UNKNOWN',units=units,
         novelAgainst='All coordination reserved owners and explicit complete v8 seven units',
         optionalSubsetPreregistered=dict(units=[BUFFER],onlyIf='Full selected scope remains failed after bounded witnessed repairs',
             reason='Independent complete interface; external ByteBuf declaration closure already resolved; no source parent omitted.'),
         hypothesis=dict(number=1,source='Unchanged CFR source in original lexical namespace',
             compiler=str(JAVAC),release=17,expected='Packet-buffer interface may match raw; schema base is measured once for novel source lowering facts.')))
    save(EV/'preexecution-failures.json',[
        dict(kind='shell-discovery',exit=1,knownChildExit=None,
             command="Get-ChildItem -LiteralPath 'decompiled/cfr-lenient/com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' -Recurse -File",
             reason='Nonexistent directory; PowerShell ErrorAction Stop; later commands in that shell request did not run.',
             childCompilerStarted=False,retention='Original tool response retained in session; literal error summarized here.'),
        dict(kind='initial-read-output-truncation',exit=0,reason='Reservation JSON output clipped by tool display; complete file parsed by local Python/PowerShell, not falsely treated as fully visible text.')])
    return units

def execute_trial(units):
    out=BUILD/'trial-01-raw';out.mkdir()
    argv=[JAVAC,'--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-g:none',
          '-sourcepath',BUILD/'empty-sourcepath','-classpath',os.pathsep.join(str(p) for p in DONORS),'-d',out]
    argv += [ROOT/u['compilerInput'] for u in units]
    c=run('01-target-javac',argv,'target-javac')
    a=archive(out,'trial-01-raw')
    expected=sorted(e for u in units for e in u['originalClosure']);emitted=sorted(e['entry'] for e in a['entries'])
    save(EV/'trial-01-compile.json',dict(exit=c['exit'],expected=expected,emitted=emitted,complete=expected==emitted,archive=a['archive']))
    if emitted:compare('01-raw-strict',out)

if __name__=='__main__':execute_trial(prepare())
