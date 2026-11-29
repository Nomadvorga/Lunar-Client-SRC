"""Capture inert selected original bytecode, dependencies, and baseline exclusions."""
import importlib.util
import json
import sys
import zipfile
from work import ROOT, HERE, EVIDENCE, pin, save, rel, run

PREFIX = 'com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/'

def main():
    parser = ROOT/'decompiled/roundtrip-candidates/module-behavior-v5/audit.py'
    pin([parser])
    spec = importlib.util.spec_from_file_location('sealed_byte_parser', parser)
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    with zipfile.ZipFile(ROOT/'lunar-original.jar') as jar:
        rows = []
        for entry in sorted(n for n in jar.namelist() if n.startswith(PREFIX) and n.endswith('.class')):
            cf = module.ClassFile(jar.read(entry))
            rows.append({'entry': entry, 'sha256': cf.sha256, 'major': cf.major,
                         'fields': cf.fields, 'methods': cf.methods,
                         'attributes': [{'name': n, 'sha256': module.sha(b)} for n,b in cf.attributes],
                         'bootstraps': cf.bootstraps})
        save(EVIDENCE/'original-selected-bytecode.json', rows)
    ordinary = json.loads((ROOT/'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json').read_text())
    adapted = json.loads((ROOT/'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json').read_text())
    print('adapted root keys:',list(adapted))
    print(json.dumps([{'entry':r['entry'],'major':r['major'],'fields':r['fields'],
                       'methods':[(m['name'],m['descriptor']) for m in r['methods']],
                       'ordinary':r['entry'] in ordinary['ordinary_entries'],
                       'attributes':r['attributes']} for r in rows],indent=2))

if __name__=='__main__':
    main()
