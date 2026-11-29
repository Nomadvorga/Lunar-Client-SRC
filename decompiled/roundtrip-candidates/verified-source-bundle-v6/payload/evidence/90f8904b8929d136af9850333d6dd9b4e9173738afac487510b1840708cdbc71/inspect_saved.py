"""Read-only discovery and initial protection for the new cycle index. No subprocesses."""
import hashlib, json, pathlib, sys, zipfile
ROOT=pathlib.Path(__file__).resolve().parents[3]
OWN=ROOT/'decompiled/roundtrip-candidates/adapted-cycle-index-v5'
PINS={
'adapted-ledger-v5':'c099bc49958464518eda11d98808e6798623a15ec70ed62550dc0ae66216a08a',
'lifecycle-v5':'ac75243f2e3b9a38a7eb91ce8f9d67ad0259a94a1557126d18b207ad9ef329d1',
'events-v5':'9b4507307ab54d9d442656ccfaec645ad31f5bbcc261e6122b8a459535408c4a',
'hud-editor-v5':'48bf4efb43f8c1d81f378ff3f99731fc1e1c4379b40d8182aa60ddd791434b72',
'hud-switch-field-v5':'b768b95be2d7d559934223a2e19f33c1e9f255f901968cea43997e2458897731',
'apollo-api-v5':'2d304bebcd43f10a251609836f6d59a529f559327c246efcef61f0d770ee0940',
'apollo-api-frame-v5':'4f35c16943c3e29771dd3edf89b8426dff5ef417c43f6adb02501d02fd3c64b2',
'render-input-v5':'340be78c2171452fdc7e7611a33a64834e8a037f6ee4c4797c403b3fd201efd9',
'config-v5':'32e480c7896eda5cb37accec3333ed1f6500097f2b8d347ae4b0ff10d6177f3c',
'coordinates-v5':'4f300ff807bf755009a7b150c34a7f056cf01904f3182d26d035c399de2e53ff',
'events-dependency-v5':'8aa0338b65db1b5a6aac7d6964a08247a268d35e89f17f30c4b2e0b37df02163'}
def digest(p):
    with p.open('rb') as f:return hashlib.file_digest(f,'sha256').hexdigest()
def load(p):return json.loads(p.read_text(encoding='utf-8-sig'))
def dump(p,v):
    with p.open('x',encoding='utf-8',newline='\n') as f:json.dump(v,f,indent=2);f.write('\n')
def main():
    records={}; scopes=[]
    def add(p,expected=None):
        q=ROOT/p;h=digest(q)
        if expected and h!=expected:raise ValueError('SEALED_HASH_DRIFT '+p)
        records[p]={'path':p,'sha256':h,'bytes':q.stat().st_size}
    add('lunar-original.jar','6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')
    add('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')
    for name,h in PINS.items():
        inv=f'decompiled/roundtrip-candidates/{name}/inventory.json';add(inv,h);j=load(ROOT/inv);rows=j.get('artifacts',j.get('files'));assert isinstance(rows,list)
        seen=set()
        for r in rows:
            assert r['path'] not in seen;seen.add(r['path']);add(r['path'],r['sha256'])
        result=f'decompiled/roundtrip-candidates/{name}/RESULT.md'
        if (ROOT/result).exists():add(result)
        scopes.append({'scope':name,'inventory':records[inv],'artifact_count':len(rows),'files':[r['path'] for r in rows]})
    for p in ['fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json','fabric-mod/build/deobfuscation/roundtrip-fifth-cycle-20261129-import-01/joined/cumulative-ledger.json']:
        add(p)
    before={'schema':'adapted-cycle-index-v5-protected-before','authority':'User-directed sealed workstreams; observed terminal inventory pins checked against every artifact. Hashes do not authenticate past execution.','inventories':PINS,'files':sorted(records.values(),key=lambda r:r['path'])}
    dump(OWN/'protected-before.json',before);dump(OWN/'sealed-inputs.json',{'scopes':scopes})
    print(json.dumps({'protected_files':len(records),'scopes':len(scopes),'status':'SEALED_INPUT_HASHES_PASS'}))
if __name__=='__main__':main()
