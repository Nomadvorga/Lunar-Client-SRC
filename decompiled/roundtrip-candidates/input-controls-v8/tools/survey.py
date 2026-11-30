"""Static source frontier and frozen-index survey; no target loading."""
import json
import pathlib
import re
import sys

sys.dont_write_bytecode = True
from evidence import ROOT, OWN, EVIDENCE, pin, sha, write_json, now

raw = ROOT / 'decompiled/render-complete/raw'
index_path = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
index = json.loads(index_path.read_text(encoding='utf-8-sig'))
accepted = {r['entry']: r for r in index['classes']}
assert len(accepted) == 449
assert sum(r['pipeline'] == 'ordinary' for r in accepted.values()) == 251
assert sum(r['pipeline'] == 'adapted' for r in accepted.values()) == 198
patterns = {
    'input-key-enum': 'HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    'glfw': 'org.lwjgl.glfw',
    'keybind': 'keybind',
    'mouse': 'mouse',
    'keyboard': 'keyboard',
    'bridge-input': 'bridge$getKey',
}
rows = []
for p in sorted(raw.rglob('*.java')):
    source = p.read_text(encoding='utf-8-sig')
    tags = [k for k, v in patterns.items() if v.casefold() in source.casefold()]
    if not tags:
        continue
    entry = p.relative_to(raw).with_suffix('.class').as_posix()
    rows.append({'source': p.relative_to(ROOT).as_posix(), 'entry': entry,
                 'bytes': p.stat().st_size, 'sha256': sha(p), 'tags': tags,
                 'frozenAccepted': entry in accepted,
                 'frozenPipeline': accepted.get(entry, {}).get('pipeline'),
                 'historicalHolderNamespace': entry.startswith('com/lunarclient/apollo/mods/impl/')})
write_json(EVIDENCE / 'frontier-source-search.json', {
    'observedAtUtc': now(), 'root': raw.relative_to(ROOT).as_posix(),
    'sourceCount': len(list(raw.rglob('*.java'))),
    'indexSha256': sha(index_path), 'ordinary': 251, 'adaptedExcludingOrdinary': 198,
    'union': 449, 'patterns': patterns, 'results': rows})
for r in sorted(rows, key=lambda r: r['bytes']):
    if not r['frozenAccepted'] and not r['historicalHolderNamespace']:
        print(r['bytes'], ','.join(r['tags']), r['entry'])
