"""Bounded index queries; original class bytes are never loaded or executed."""
import csv
import hashlib
import json
from pathlib import Path
import sys

sys.dont_write_bytecode = True
from inspect_flow import ROOT, OUT, W, F, E, REGISTRY, BRIDGE


def main():
    inheritance_path = ROOT / 'fabric-mod/build/deobfuscation/bytecode/inheritance.csv'
    reference_path = ROOT / 'fabric-mod/build/deobfuscation/bytecode/references.csv'
    with inheritance_path.open(encoding='utf-8', newline='') as stream:
        inheritance = list(csv.DictReader(stream))
    descendants = {BRIDGE}
    while True:
        found = {r['class'] for r in inheritance if r['target'] in descendants}
        if found <= descendants:
            break
        descendants |= found
    renderer_edges = [r for r in inheritance if r['class'] in descendants and r['target'] in descendants]
    queries = {
        'weather_owner_operands_from_other_owners': [],
        'weather_helper_calls': [],
        'registry_getter_calls': [],
        'fog_event_construction_calls': [],
        'renderer_state_setter_calls': [],
        'fog_event_member_calls_outside_event_family': [],
    }
    getter_names = {'IICHRCHIRIRCOIIHRHIHHHOIIRCRIR', 'OCHIOCRRIOHOCRORIRIRIIIHOHROHO'}
    event_classes = {E+'$'+s for s in ('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')}
    seen = 0
    with reference_path.open(encoding='utf-8', newline='') as stream:
        for r in csv.DictReader(stream):
            seen += 1
            if r['target_owner'] == W and r['source_class'] != W:
                queries['weather_owner_operands_from_other_owners'].append(r)
            if r['target_owner'] == W and r['target_name'] in {'HRHOICCRIRIIHCCCCICRIIOOCIROOH','HHICRHICCCHHHHCHIRORCOHIOIOOOH'}:
                queries['weather_helper_calls'].append(r)
            if r['target_owner'] == REGISTRY and r['target_name'] in getter_names and r['opcode'].startswith('invoke'):
                queries['registry_getter_calls'].append(r)
            if r['target_owner'] in event_classes and r['target_name'] == '<init>':
                queries['fog_event_construction_calls'].append(r)
            if r['target_owner'] == 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' and r['target_name'] == 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' and r['target_descriptor'] == '(L'+BRIDGE+';)V':
                queries['renderer_state_setter_calls'].append(r)
            if r['target_owner'].startswith(E) and not r['source_class'].startswith(E) and r['opcode'].startswith('invoke'):
                queries['fog_event_member_calls_outside_event_family'].append(r)
    cp = json.loads((OUT/'original-cp-scan.json').read_text(encoding='utf-8'))
    cp_refs = cp['selected_memberrefs']
    measurements = {
        'reference_rows_scanned': seen,
        'constant_pool_class_entries_scanned': cp['class_entries_scanned'],
        'constant_pool_parse_failures': len(cp['failures']),
        'selected_constant_pool_memberrefs': len(cp_refs),
        'weather_external_constant_pool_memberrefs': [r for r in cp_refs if r['owner'] == W and not r['entry'].startswith(W)],
        'registry_getter_constant_pool_memberrefs': [r for r in cp_refs if r['owner'] == REGISTRY],
        'fog_concrete_event_constructor_constant_pool_memberrefs': [r for r in cp_refs if r['owner'] in event_classes and r['name'] == '<init>'],
        'query_counts': {k:len(v) for k,v in queries.items()},
        'renderer_interface_descendants': sorted(descendants-{BRIDGE}),
    }
    result = {
        'scope': 'Original main JAR and its existing instruction/inheritance indexes only; no runtime claim.',
        'index_sha256': {str(p.relative_to(ROOT)).replace('\\','/'):hashlib.sha256(p.read_bytes()).hexdigest() for p in (inheritance_path,reference_path)},
        'measurements': measurements,
        'renderer_inheritance_edges': renderer_edges,
        'queries': queries,
    }
    (OUT/'boundary-queries.json').write_text(json.dumps(result,indent=2)+'\n',encoding='utf-8')
    print(json.dumps(measurements,indent=2))


if __name__ == '__main__':
    main()
