from support import *

reservation = json.loads(read(ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json', 'reserved membership'))
reserved = set(reservation['reserved_owners'])
for field in ['confirmed_entries', 'reserved_entries']:
    for item in reservation[field]:
        e = item if isinstance(item, str) else item['entry']
        reserved.add(e.removesuffix('.class').split('$')[0])

scopes = [
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
    'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO',
]
rows = []
for scope in scopes:
    for p in sorted((ROOT / 'decompiled/render-complete/raw' / scope).rglob('*.java')):
        text = read(p, 'raw input-family survey before text read')
        owner = p.relative_to(ROOT / 'decompiled/render-complete/raw').as_posix().removesuffix('.java')
        keywords = [w for w in ['key', 'Key', 'mouse', 'Mouse', 'Keyboard', 'Input', 'input', 'Button', 'Control', 'GLFW', 'Cursor'] if w in text]
        rows.append(dict(owner=owner, source=rel(p), lines=len(text.splitlines()), bytes=p.stat().st_size,
                         reserved=owner in reserved, keywords=keywords,
                         header='\n'.join(text.splitlines()[:28])))
write(EVID / 'raw-input-family-survey-02.json', rows)
print(json.dumps([r for r in rows if not r['reserved'] and r['lines'] <= 180], ensure_ascii=False, indent=2))
print('SURVEY', len(rows), 'UNRESERVED', sum(not r['reserved'] for r in rows))
