from work import *

old=ROOT/'decompiled/roundtrip-candidates/network-rules-v8/evidence/discovery.json'
pin([old], 'sealed discovery metadata; no job replay')
rows=json.loads(old.read_text())
reservations=json.loads(RESERVATIONS.read_text())
reserved=set(reservations['reserved_owners'])
selected=[]
with zipfile.ZipFile(ORIGINAL) as z:
    names=z.namelist()
    for r in rows:
        if r['lines'] not in (36,44,47,88,105) or r['entry'][:-6] in reserved:continue
        p=ROOT/r['source'];pin([p], 'shortlisted network value or contract')
        b=z.read(r['entry'])
        item=dict(r,metadata=metadata(b),historicalObservation='discovery only; no prior acceptance claimed')
        selected.append(item)
        print('\nFILE',r['source'],'\n',p.read_text(encoding='utf-8'))
save(EV/'shortlist.json',selected)
