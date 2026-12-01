"""Read original constant pools/type headers; never load target classes."""
import csv
import hashlib
import json
from pathlib import Path
import struct
import sys
import zipfile

sys.dont_write_bytecode = True
from inspect_flow import ROOT, OUT, BRIDGE, W, F

PROVIDER = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
SETTER = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
FIELD = 'OOCICCRCRHCIHCCOHCOCHOIIHRICOH'
GETTER = 'ROHRCOCIOHCROOHCICRRCRHIHHOIOI'


def parse(data):
    if data[:4] != bytes.fromhex('cafebabe'):
        raise ValueError('Bad class magic')
    count = struct.unpack_from('>H', data, 8)[0]
    pool, pos, i = [None] * count, 10, 1
    while i < count:
        tag = data[pos]
        pos += 1
        if tag == 1:
            size = struct.unpack_from('>H', data, pos)[0]
            pos += 2
            pool[i] = (tag, data[pos:pos + size].decode('utf-8', 'replace'))
            pos += size
        elif tag in (3, 4):
            pool[i], pos = (tag,), pos + 4
        elif tag in (5, 6):
            pool[i], pos, i = (tag,), pos + 8, i + 1
        elif tag in (7, 8, 16, 19, 20):
            pool[i] = (tag, struct.unpack_from('>H', data, pos)[0])
            pos += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            pool[i] = (tag, *struct.unpack_from('>HH', data, pos))
            pos += 4
        elif tag == 15:
            pool[i] = (tag, *struct.unpack_from('>BH', data, pos))
            pos += 3
        else:
            raise ValueError('Unsupported CP tag ' + str(tag))
        i += 1
    access, this, parent, interface_count = struct.unpack_from('>HHHH', data, pos)
    name = lambda index: pool[pool[index][1]][1] if index else None
    interfaces = struct.unpack_from('>' + 'H' * interface_count, data, pos + 8)
    header = {'class': name(this), 'access': hex(access), 'is_interface': bool(access & 0x0200),
              'is_abstract': bool(access & 0x0400), 'super': name(parent),
              'interfaces': [name(index) for index in interfaces]}
    refs = []
    for index, item in enumerate(pool):
        if item is None or item[0] not in (9, 10, 11):
            continue
        owner = name(item[1])
        nt = pool[item[2]]
        member, descriptor = pool[nt[1]][1], pool[nt[2]][1]
        if (owner == PROVIDER and member in (SETTER, FIELD, GETTER) and BRIDGE in descriptor) or owner == BRIDGE:
            refs.append({'cp_index': index, 'tag': item[0], 'owner': owner,
                         'name': member, 'descriptor': descriptor})
    return header, refs


def main():
    entries, refs, failures, scanned = {}, [], [], 0
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        for info in jar.infolist():
            if not info.filename.endswith('.class'):
                continue
            scanned += 1
            data = jar.read(info)
            try:
                header, selected = parse(data)
                header.update(entry=info.filename, sha256=hashlib.sha256(data).hexdigest())
                entries[info.filename] = header
                refs.extend(dict(row, entry=info.filename) for row in selected)
            except Exception as exc:
                failures.append({'entry': info.filename, 'error': str(exc)})
    descendants = {BRIDGE}
    while True:
        found = {row['class'] for row in entries.values()
                 if row['super'] in descendants or any(x in descendants for x in row['interfaces'])}
        if found <= descendants:
            break
        descendants |= found
    headers = [row for row in entries.values() if row['class'] in descendants | {W, F, PROVIDER}]
    with (ROOT / 'fabric-mod/build/deobfuscation/bytecode/classes.csv').open(encoding='utf-8', newline='') as stream:
        indexed = {row['entry']: row['sha256'] for row in csv.DictReader(stream)}
    differences = [{'entry': entry, 'original_sha256': row['sha256'], 'index_sha256': indexed.get(entry)}
                   for entry, row in entries.items() if indexed.get(entry) != row['sha256']]
    index_only = sorted(set(indexed) - set(entries))
    setter_refs = [r for r in refs if r['owner'] == PROVIDER and r['name'] == SETTER]
    field_refs = [r for r in refs if r['owner'] == PROVIDER and r['name'] == FIELD]
    result = {'scope': 'All original main-JAR class constant pools and type headers only.',
              'jar_sha256': hashlib.sha256((ROOT / 'lunar-original.jar').read_bytes()).hexdigest(),
              'class_entries_scanned': scanned, 'parse_failures': failures,
              'classes_index_hash_comparison': {'compared': len(entries), 'differences': differences, 'index_only': index_only},
              'selected_headers': sorted(headers, key=lambda r: r['class']),
              'renderer_descendant_count': len(descendants) - 1,
              'renderer_concrete_descendants': [r for r in headers if r['class'] in descendants - {BRIDGE} and not r['is_interface'] and not r['is_abstract']],
              'renderer_setter_memberrefs': setter_refs,
              'renderer_field_memberrefs': field_refs,
              'selected_memberrefs': refs,
              'limitations': ['No reflective, native, externally supplied or generated classes are covered.',
                             'A constant-pool member reference is not proof of invocation.',
                             'Matching original class hashes pins index inputs, not the indexer implementation.']}
    target = OUT / 'provider-original-scan.json'
    target.write_text(json.dumps(result, indent=2) + '\n', encoding='utf-8')
    print(json.dumps({'class_entries_scanned': scanned, 'parse_failures': len(failures),
                      'index_hash_differences': len(differences), 'index_only_entries': len(index_only),
                      'renderer_descendants': result['renderer_descendant_count'],
                      'renderer_concrete_descendants': len(result['renderer_concrete_descendants']),
                      'setter_memberrefs': len(setter_refs), 'field_memberrefs': len(field_refs)}, indent=2))


if __name__ == '__main__':
    main()
