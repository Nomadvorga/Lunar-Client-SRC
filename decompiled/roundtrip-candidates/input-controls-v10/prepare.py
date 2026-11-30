from support import *
import re

def entries(value):
    found = set()
    if isinstance(value, str) and value.startswith(('com/', 'net/', 'org/')) and value.endswith('.class'):
        found.add(value)
    elif isinstance(value, dict):
        for v in value.values():
            found.update(entries(v))
    elif isinstance(value, list):
        for v in value:
            found.update(entries(v))
    return found

def load(relative, role, timing='before-substantive-use'):
    return json.loads(read(ROOT / relative, role, timing))

def survey():
    reserved = set()
    manifests = ['decompiled/roundtrip-candidates/cycle-index-v8/class-index.json',
                 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json']
    admission = load('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json',
                     'immutable 598 baseline admission ledger', 'after-initial-orientation-read')
    manifests.extend(c['path'] for c in admission['contributions'])
    # All sealed ninth-cycle selections, not active cycle-ten worker trees.
    for scope in ['client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9',
                  'input-controls-v9','input-controls-v8']:
        folder = ROOT / 'decompiled/roundtrip-candidates' / scope
        for name in ['selection.json','accepted-classes.json','accepted-entries.json','RESULT.json','result.json']:
            if (folder / name).is_file():
                manifests.append(rel(folder / name))
    for name in sorted(set(manifests)):
        value = load(name, 'sealed reservation and baseline deduplication', 'current-pin-before-selection')
        reserved.update(entries(value))
        if isinstance(value, dict):
            reserved.update(o + '.class' for o in value.get('reserved_owners', []))
    owners = {e.removesuffix('.class').split('$')[0] for e in reserved}
    prior = load('decompiled/roundtrip-candidates/input-controls-v9/evidence/raw-input-family-survey-02.json',
                 'sealed input-family survey', 'after-initial-orientation-read')
    rows = []
    for item in prior:
        if not item['keywords'] or item['owner'] in owners:
            continue
        text = read(ROOT / item['source'], 'input candidate source survey', 'current-pin-after-possible-initial-read')
        rows.append(dict(owner=item['owner'], source=item['source'], lines=len(text.splitlines()),
                         bytes=len(text.encode()), missingIchor='com.moonsworth.lunar.ichor' in text,
                         sourceSha256=sha((ROOT / item['source']).read_bytes())))
    write(EVID / 'reservation-check.json', dict(manifests=sorted(set(manifests)),
          reservedEntries=sorted(reserved), reservedOwners=sorted(owners), baseline=598))
    write(EVID / 'unreserved-input-survey.json', rows)
    print(json.dumps(rows, indent=2))
    write(EVID / 'setup-limitations.json', dict(
        initialReads='Coordination README, acceleration synthesis, input v6-v9 reports/scripts, frozen oracle header, baseline headers and selected raw sources preceded first owned pins. Later pins are current observations only.',
        setupFailure=dict(command='rg --files -g AGENTS.md -g *ACCELERATION* -g *input-controls* -g *reserved* -g *class-index* decompiled fabric-mod/docs', exitCode=1,
                          reason='rg unavailable; harness retained output, no independent raw stream files or timestamp captured'),
        initialPython='One read-only Python -c discovery call returned exit 0 before Python executable pin; actual text/output retained by harness only.',
        noTargetMeasurementsBeforePins=True))

if __name__ == '__main__':
    survey()
