"""Exact local declaration entries, opaque Code, no donor classes loaded."""
import struct
from work import ROOT, OWN, EV, BUILD, FASTUTIL, checked_zip, save, rec, sha_bytes, load, pin

JOML = __import__('pathlib').Path('C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.joml/joml/1.10.5/22566d58af70ad3d72308bab63b8339906deb649/joml-1.10.5.jar')
DONOR = ROOT/'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar'

def declarations(data):
    """Bounds-checked declaration parser. No method Code contents are inspected."""
    import re
    p=0
    def take(n):
        nonlocal p
        if n < 0 or p+n > len(data): raise ValueError('truncated class')
        b=data[p:p+n]; p+=n; return b
    def u1(): return take(1)[0]
    def u2(): return struct.unpack('>H',take(2))[0]
    def u4(): return struct.unpack('>I',take(4))[0]
    if take(4)!=b'\xca\xfe\xba\xbe': raise ValueError('bad magic')
    minor,major=u2(),u2()
    count=u2(); pool=[None]*count; i=1
    while i<count:
        tag=u1()
        if tag==1: pool[i]=take(u2()).decode('utf-8')
        elif tag in (3,4): take(4)
        elif tag in (5,6): take(8); i+=1
        elif tag in (7,8,16,19,20): pool[i]=u2()
        elif tag in (9,10,11,12,17,18): take(4)
        elif tag==15: take(3)
        else: raise ValueError('unknown pool tag '+str(tag))
        i+=1
    def utf(i):
        if not 0<i<count or not isinstance(pool[i],str): raise ValueError('not UTF8')
        return pool[i]
    def clazz(i):
        if not 0<i<count or not isinstance(pool[i],int): raise ValueError('not Class')
        return utf(pool[i])
    flags=u2(); owner=clazz(u2()); sup=u2(); refs=set()
    if sup: refs.add(clazz(sup))
    for _ in range(u2()): refs.add(clazz(u2()))
    def types(s): refs.update(re.findall(r'L([^;<:]+)',s))
    def attrs():
        nonlocal p
        for _ in range(u2()):
            name=utf(u2()); size=u4(); start=p
            if name=='Signature': types(utf(u2()))
            elif name=='Exceptions':
                for _ in range(u2()): refs.add(clazz(u2()))
            if p>start+size: raise ValueError('attribute overread')
            take(start+size-p)
    methods=[]
    for kind in ['fields','methods']:
        for _ in range(u2()):
            access=u2(); name=utf(u2()); descriptor=utf(u2()); types(descriptor); attrs()
            if kind=='methods': methods.append(dict(name=name,descriptor=descriptor,access=access))
    attrs()
    if p!=len(data): raise ValueError('trailing bytes')
    return dict(owner=owner,refs=sorted(refs),methods=methods,access=flags,major=major,minor=minor)

def main():
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    pin([JOML,DONOR])
    dependency_names={}
    with checked_zip(BUILD/'namespace/view.jar') as namespace, checked_zip(FASTUTIL) as view, checked_zip(DONOR) as donor:
        existing=set(namespace.namelist())
        old=load(ROOT/'decompiled/roundtrip-candidates/hud-modules-v7/evidence/dependency-view.json')
        assert old['view']['sha256']==rec(FASTUTIL)['sha256']
        assert old['donor']['sha256']==rec(DONOR)['sha256']
        expected={r['entry']:r['sha256'] for r in old['owners']}
        assert set(view.namelist())==set(expected)
        fastutil=[]
        for name in sorted(expected):
            data=view.read(name)
            assert sha_bytes(data)==expected[name] and data==donor.read(name)
            assert name not in existing
            actual=declarations(data)
            assert actual['owner']+'.class'==name
            dependency_names[name]=sha_bytes(data)
            fastutil.append(dict(entry=name,sha256=sha_bytes(data),owner=actual['owner'],byteIdenticalDonor=True))
        save(EV/'fastutil-carried-view-validation.json',dict(donor=rec(DONOR),view=rec(FASTUTIL),savedAudit=rec(ROOT/'decompiled/roundtrip-candidates/hud-modules-v7/evidence/dependency-view.json'),entries=fastutil,collisionWithNamespace=False,targetExecution=False))
        selected={}; edges={}; queue=['org/joml/Math']; externals=set()
        with checked_zip(JOML) as j:
            available=set(j.namelist())
            while queue:
                owner=queue.pop()
                if owner in selected: continue
                entry=owner+'.class'
                assert owner.startswith('org/joml/') and entry in available
                assert entry not in existing and entry not in dependency_names
                data=j.read(entry); facts=declarations(data)
                assert facts['owner']==owner
                selected[owner]=data; edges[owner]=facts
                for ref in facts['refs']:
                    if ref+'.class' in available: queue.append(ref)
                    else: externals.add(ref)
        assert all(ref.startswith('java/') for ref in externals), externals
        assert any(m['name']=='sqrt' and m['descriptor']=='(D)D' and m['access']&9==9 for m in edges['org/joml/Math']['methods'])
        out=OWN/'dependencies/joml-math-declarations-view.jar'
        out.parent.mkdir(parents=True,exist_ok=True)
        with __import__('zipfile').ZipFile(out,'x',compression=__import__('zipfile').ZIP_DEFLATED) as z:
            for owner,data in sorted(selected.items()): z.writestr(owner+'.class',data)
        with checked_zip(out) as z:
            assert set(z.namelist())=={o+'.class' for o in selected}
            for owner,data in selected.items(): assert z.read(owner+'.class')==data
        save(EV/'joml-dependency-view.json',dict(donor=rec(JOML),view=rec(out),roots=['org/joml/Math'],policy='Unchanged transitive declaration closure only: super/interfaces, descriptors, signatures, exceptions. Code opaque. Owner, duplicate, MR, class case, unsafe path and collision guards fail closed.',
             entries=[dict(entry=o+'.class',sha256=sha_bytes(b),facts=edges[o]) for o,b in sorted(selected.items())],externalReferences=sorted(externals),candidateClassesModified=False))
        print('JOML exact entries',len(selected),'carried exact fastutil entries',len(fastutil),flush=True)
        # Fresh guard controls; malformed payloads are not compiler inputs or executable classes.
        controls=[]
        payload=selected['org/joml/Math']
        for name,data in [('bad-magic',b'notaclass'),('truncated',payload[:-9]),('trailing',payload+b'X')]:
            try: declarations(data)
            except (ValueError,IndexError,struct.error,UnicodeError) as error: controls.append(dict(name=name,rejected=True,error=str(error)))
            else: raise RuntimeError('Control accepted '+name)
        import warnings,zipfile
        for label,entries in [('duplicate',[('a.class',b'x'),('a.class',b'x')]),('multi-release',[('META-INF/versions/17/a.class',b'x')]),('unsafe',[('../a.class',b'x')]),('case',[('a.class',b'x'),('A.class',b'x')])]:
            path=BUILD/('dependency-guard-'+label+'.zip')
            with warnings.catch_warnings():
                warnings.simplefilter('ignore')
                with zipfile.ZipFile(path,'x') as z:
                    for entry,data in entries: z.writestr(entry,data)
            try:
                with checked_zip(path): pass
            except AssertionError as error: controls.append(dict(name=label,rejected=True,error=str(error)))
            else: raise RuntimeError('Archive control accepted '+label)
        save(EV/'dependency-guard-controls.json',dict(controls=controls,targetCompilerCalls=0,targetExecution=False,readbackByteIdentity=True))
        with checked_zip(ROOT/'lunar-original.jar') as original:
            save(EV/'dependency-preflight.json',dict(original=rec(ROOT/'lunar-original.jar'),
                 entries=[dict(entry=n,originalPresent=n in original.namelist()) for n in ['org/joml/Math.class','vavi/util/StringUtil.class']],
                 selectedJoml=rec(out),selectedFastutil=rec(FASTUTIL),sourceImplementationsCounted=False))

if __name__=='__main__': main()
