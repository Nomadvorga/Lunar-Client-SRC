"""Read-only discovery of unclaimed implementation closures, with durable receipts."""
import csv
import hashlib
import json
import pathlib
import sys
import zipfile
from pin_inputs import ROOT, SCOPE, pin, now

EV = SCOPE / 'evidence'
names = ['2d-items', 'audio-subtitles', 'bossbar', 'hurt-cam', 'hit-color',
         'memory', 'momentum', 'reach-display', 'scoreboard', 'titles', 'pvp-info']
index = json.loads((ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json').read_text(encoding='utf-8-sig'))
baseline = {c['entry'] for c in index['classes']}
assert len(baseline) == 449
with (ROOT / 'fabric-mod/docs/generated/native-module-traces.csv').open(encoding='utf-8-sig', newline='') as f:
    rows = list(csv.DictReader(f))
holders = {r['optionHolder'].replace('.', '/') + '.class' for r in rows}
assert len(holders) == 92
selected = []
with zipfile.ZipFile(ROOT / 'lunar-original.jar') as z:
    allnames = z.namelist()
    for name in names:
        row = next(r for r in rows if r['moduleId'] == name)
        owner = row['source'][:-5]
        closure = sorted(n for n in allnames if n == owner + '.class' or n.startswith(owner + '$') and n.endswith('.class'))
        source = ROOT / 'decompiled/render-complete/raw' / row['source']
        pin([source])
        selected.append(dict(module=name, owner=owner, source=row['source'], sourceBytes=source.stat().st_size,
                             closure=[dict(entry=n, sha256=hashlib.sha256(z.read(n)).hexdigest()) for n in closure],
                             baselineOverlap=sorted(set(closure) & baseline), holderOverlap=sorted(set(closure) & holders),
                             inventory=row))
out = dict(observedUtc=now(), baseline=index.get('summary'), baselineCount=len(baseline),
           historicalHolders=sorted(holders), candidates=selected,
           priorDisposition='Combo/Playtime/FPS/Coordinates accepted; Clock unsupported annotation; CPS/Day Counter known bridge problem. No completed trials replayed.',
           date='2026-11-30', clockQualification='UTC observations are actual machine timestamps; task date is separately supplied.')
(EV / 'discovery.json').write_text(json.dumps(out, indent=2) + '\n', encoding='utf-8')
print(json.dumps([dict(module=r['module'], source=r['source'], bytes=r['sourceBytes'],
                       classes=len(r['closure']), baselineOverlap=r['baselineOverlap']) for r in selected], indent=2))
