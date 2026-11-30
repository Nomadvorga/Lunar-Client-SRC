"""Prepare a distinct source/ABI hypothesis from the retained first diagnostics."""
from work import ROOT,OWN,EV,BUILD,OWNERS,ACTIVE,checked_zip,save,write,rec,sha_bytes,pin,files,load
from dependencies import declarations
import difflib
import pathlib
import zipfile

MISSING='com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
DONORS=[pathlib.Path('C:/Users/PC/Downloads/LunarStandaloneData/runtime')/n for n in ['common-0.1.0-SNAPSHOT-all-nomappings.jar','genesis-0.1.0-SNAPSHOT-all.jar']]

def main():
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    observations=[]; found=[]
    for donor in DONORS:
        pin([donor])
        with zipfile.ZipFile(donor) as z:
            matches=[n for n in z.namelist() if n==MISSING+'.class']
            variants=[n for n in z.namelist() if n.startswith('META-INF/versions/') and n.endswith('/'+MISSING+'.class')]
            observations.append(dict(donor=rec(donor),exactMatches=matches,multiReleaseAlternatives=variants))
            if matches:
                assert len(matches)==1 and not variants
                found.append(donor)
    observation=dict(owner=MISSING,donors=observations,
         savedCatalogMatch=False,catalogQualification='Pinned v5 supplier targets contain no exact owner; new direct observations above are current-byte facts.')
    if (EV/'missing-supplier-observations.json').exists():
        assert load(EV/'missing-supplier-observations.json')==observation
    else: save(EV/'missing-supplier-observations.json',observation)
    assert len(found)==1, found
    donor=found[0]; selected={}; facts={}; queue=[MISSING]; external=set(); resolved_original=set()
    with checked_zip(donor) as z, checked_zip(BUILD/'namespace/view.jar') as native:
        available=set(z.namelist()); existing=set(native.namelist())
        while queue:
            owner=queue.pop()
            if owner in selected: continue
            entry=owner+'.class'
            assert entry not in existing and owner.startswith('com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/')
            data=z.read(entry); fact=declarations(data)
            assert fact['owner']==owner
            selected[owner]=data; facts[owner]=fact
            for ref in fact['refs']:
                if ref+'.class' in existing: resolved_original.add(ref)
                elif ref+'.class' in available and ref.startswith('com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/'): queue.append(ref)
                else: external.add(ref)
        assert all(o.startswith('java/') for o in external), external
    out=OWN/'dependencies/native-version-declarations-view.jar'; out.parent.mkdir(parents=True,exist_ok=True)
    with zipfile.ZipFile(out,'x',compression=zipfile.ZIP_DEFLATED) as z:
        for owner,data in sorted(selected.items()): z.writestr(owner+'.class',data)
    with checked_zip(out) as z:
        assert set(z.namelist())=={o+'.class' for o in selected}
        for owner,data in selected.items(): assert z.read(owner+'.class')==data
    save(EV/'native-version-dependency-view.json',dict(donor=rec(donor),view=rec(out),root=MISSING,
         entries=[dict(entry=o+'.class',sha256=sha_bytes(b),facts=facts[o]) for o,b in sorted(selected.items())],
         externalReferences=sorted(external),resolvedOriginalViewReferences=sorted(resolved_original),policy='Same exact-entry declaration closure/guards as JOML view. Only root native-version namespace selected; existing original owners remain binary boundaries. Donor instructions/attributes unchanged; never selected compiler implementation replacement.',
         byteIdenticalReadback=True,namespaceCollision=False,countsAsRecoveredSource=False))
    repairs=[]
    for mod in ACTIVE:
        owner=OWNERS[mod]; source=OWN/'sources-01'/(owner+'.java'); text=source.read_text(encoding='utf-8'); outtext=text
        if mod=='hurt-cam':
            setting='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC'
            for field in ['IHIHHRHCIIHRRHOOHCCIHIHCORHHCO','ICHRHCOOHCOICHRROIHIOROIIRIORC','HOHHRCIICORCHHCCIHIHCOICIIIHOH']:
                before='CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.'+field+')'
                after='CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new '+setting+'[]{this.'+field+'})'
                assert outtext.count(before)==1
                outtext=outtext.replace(before,after)
        dest=OWN/'sources-02'/(owner+'.java'); write(dest,outtext)
        repairs.append(dict(module=mod,fromSource=rec(source),candidate=rec(dest),
             basis='Hurt Cam original javap lines 270-316 explicitly allocate three one-element HHIICH... arrays and invoke the array overload. Other sources unchanged.',
             diff=''.join(difflib.unified_diff(text.splitlines(True),outtext.splitlines(True),fromfile='sources-01',tofile='sources-02'))))
    save(EV/'second-hypothesis-source-repairs.json',dict(repairs=repairs,witness=rec(EV/'commands/04-original-feature-javap.stdout.log'),diagnostics=rec(EV/'commands/trial-01-compile.stderr.log')))
    print('Genuine native version declaration entries',len(selected),'Hurt Cam explicit-array repairs',3,flush=True)

if __name__=='__main__': main()
