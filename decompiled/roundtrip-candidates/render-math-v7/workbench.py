import sys, os, json, hashlib, pathlib, datetime, subprocess, zipfile, re
ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
EV = OWN / 'evidence'
EV.mkdir(exist_ok=True)
PINS = EV / 'inputs-before.json'
def now(): return datetime.datetime.now(datetime.timezone.utc).isoformat()
def sha(p): return hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()
def rel(p):
    p = pathlib.Path(p).resolve()
    try: return p.relative_to(ROOT).as_posix()
    except ValueError: return p.as_posix()
def save(p, data):
    p = pathlib.Path(p); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(data, indent=2) + '\n', encoding='utf-8')
def pin(paths, timing='before substantive consumption'):
    rows = json.loads(PINS.read_text()) if PINS.exists() else {}
    for p in paths:
        p = pathlib.Path(p)
        k = rel(p)
        if k not in rows: rows[k] = {'sha256':sha(p), 'time':now(), 'timing':timing}
    save(PINS, rows)
def read(p):
    p = pathlib.Path(p); pin([p]); return p.read_text(encoding='utf-8-sig')
def init():
    pin([ROOT/'lunar-original.jar', ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
         ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json',
         ROOT/'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md'],
        'initial baseline pin; coordination/index orientation preceded pin')
    files = sorted((ROOT/'decompiled/original-full/com/moonsworth/lunar/client').rglob('*.java'))
    pin(files)
    idx = json.loads(read(ROOT/'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json'))
    excluded = {x['entry'].removesuffix('.class') for x in idx['classes']}
    ranked = []
    for p in files:
        s = p.read_text(encoding='utf-8-sig')
        owner = p.relative_to(ROOT/'decompiled/original-full').as_posix()[:-5]
        if owner in excluded: continue
        keys = ['Matrix4', 'Matrix3', 'Quaternion', 'Vector3', 'Vector2', 'Vector4',
                'java.awt.Color', 'Color.HSB', 'Color.RGB', 'Math.sin(', 'Math.cos(',
                'Math.sqrt(', 'toRGBA', 'toARGB', 'float red', 'float alpha',
                'int red', 'int alpha', 'FloatBuffer', 'org.joml', 'javax.vecmath', 'Rectangle']
        hits = [k for k in keys if k in s]
        if hits:
            ranked.append({'owner':owner,'lines':len(s.splitlines()),'bytes':len(s), 'hits':hits,
                'imports':re.findall(r'^import (.*);',s,re.M)})
    ranked.sort(key=lambda x:(x['lines'],x['owner']))
    save(EV/'discovery.json', {'time':now(),'pinned_client_sources':len(files),'baseline_exclusions':len(excluded), 'candidates':ranked})
    print(json.dumps(ranked[:110], indent=2))
if __name__ == '__main__':
    {'init':init}[sys.argv[1]]()
