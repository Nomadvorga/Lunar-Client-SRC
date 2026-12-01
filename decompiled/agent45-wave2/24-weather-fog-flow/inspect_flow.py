"""Read-only repository bytecode navigation; writes only task-owned evidence."""
import csv
import hashlib
import json
import pathlib
import subprocess
import struct
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OUT = pathlib.Path(__file__).resolve().parent
P = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC'
W = P + '/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
F = P + '/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
E = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
REGISTRY = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC'
BASE = P + '/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
LIFECYCLE = P + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC'
BRIDGE = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/RHRIIIOICIOOICOHOIHHIIRORHORIR'
JAVAP = pathlib.Path('C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe')

def refs(needles, filename):
    source = ROOT / 'fabric-mod/build/deobfuscation/bytecode/references.csv'
    rows = []
    with source.open(encoding='utf-8', newline='') as stream:
        for row in csv.reader(stream):
            if any(n in row[8] or n in row[9] or n in row[10] for n in needles):
                rows.append(row)
    with (OUT / filename).open('w', encoding='utf-8', newline='') as stream:
        csv.writer(stream).writerows(rows)
    bycaller = {}
    for row in rows:
        if not any(row[1].startswith(n) for n in needles):
            bycaller.setdefault(row[1], []).append({'method':row[2], 'descriptor':row[3], 'offset':int(row[4]), 'opcode':row[5], 'target_owner':row[8], 'target_name':row[9], 'target_descriptor':row[10]})
    print(json.dumps({'rows':len(rows),'external_callers':bycaller}, indent=2))

def dump(owner, label):
    cmd = [str(JAVAP), '-classpath', str(ROOT / 'lunar-original.jar'), '-p', '-c', '-s', '-v', owner.replace('/', '.')]
    proc = subprocess.run(cmd, capture_output=True)
    (OUT / (label + '.javap.txt')).write_bytes(proc.stdout)
    (OUT / (label + '.stderr.txt')).write_bytes(proc.stderr)
    record = {'argv':cmd,'exit_code':proc.returncode,'stdout':label+'.javap.txt','stderr':label+'.stderr.txt'}
    with (OUT / 'commands.jsonl').open('a',encoding='utf-8') as stream:
        stream.write(json.dumps(record)+'\n')
    print(json.dumps(record))

def cp_scan():
    """Parse constant pools only. Never load, import, or execute target classes."""
    members = []
    entry_hashes = {}
    failures = []
    count = 0
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        for entry in jar.namelist():
            if not entry.endswith('.class'):
                continue
            count += 1
            data = jar.read(entry)
            try:
                n = struct.unpack_from('>H',data,8)[0]
                cp = [None] * n
                pos, i = 10, 1
                while i < n:
                    tag = data[pos]
                    pos += 1
                    if tag == 1:
                        size = struct.unpack_from('>H',data,pos)[0]
                        pos += 2
                        cp[i] = (tag, data[pos:pos+size].decode('utf-8','replace'))
                        pos += size
                    elif tag in (3,4):
                        cp[i] = (tag,)
                        pos += 4
                    elif tag in (5,6):
                        cp[i] = (tag,)
                        pos += 8
                        i += 1
                    elif tag in (7,8,16,19,20):
                        cp[i] = (tag, struct.unpack_from('>H',data,pos)[0])
                        pos += 2
                    elif tag in (9,10,11,12,17,18):
                        cp[i] = (tag, *struct.unpack_from('>HH',data,pos))
                        pos += 4
                    elif tag == 15:
                        cp[i] = (tag, *struct.unpack_from('>BH',data,pos))
                        pos += 3
                    else:
                        raise ValueError('unsupported CP tag '+str(tag))
                    i += 1
                for j, item in enumerate(cp):
                    if item is None or item[0] not in (9,10,11):
                        continue
                    owner = cp[cp[item[1]][1]][1]
                    nt = cp[item[2]]
                    name, desc = cp[nt[1]][1], cp[nt[2]][1]
                    selected = owner in (W,F) or owner.startswith(W+'$') or owner.startswith(F+'$') or owner.startswith(E)
                    selected = selected or (owner == REGISTRY and name in ('IICHRCHIRIRCOIIHRHIHHHOIIRCRIR','OCHIOCRRIOHOCRORIRIRIIIHOHROHO'))
                    if selected:
                        members.append({'entry':entry,'cp_index':j,'tag':item[0],'owner':owner,'name':name,'descriptor':desc})
                        entry_hashes[entry] = hashlib.sha256(data).hexdigest()
            except Exception as exc:
                failures.append({'entry':entry,'error':str(exc)})
    result = {'jar_sha256':hashlib.sha256((ROOT/'lunar-original.jar').read_bytes()).hexdigest(),'class_entries_scanned':count,'failures':failures,'selected_memberrefs':members,'selected_entry_sha256':entry_hashes}
    (OUT / 'original-cp-scan.json').write_text(json.dumps(result,indent=2)+'\n',encoding='utf-8')
    print(json.dumps({'class_entries_scanned':count,'failures':failures,'selected_memberref_count':len(members),'weather_external_memberrefs':[r for r in members if r['owner']==W and not r['entry'].startswith(W)],'registry_getter_memberrefs':[r for r in members if r['owner']==REGISTRY],'fog_event_ctor_memberrefs':[r for r in members if r['owner'].startswith(E+'$') and r['name']=='<init>']}))

if __name__ == '__main__':
    if sys.argv[1] == 'initial':
        refs([W,F], 'module-references.csv')
        dump(W,'weather')
        dump(F,'fog')
    elif sys.argv[1] == 'refs':
        refs(sys.argv[3:], sys.argv[2])
    elif sys.argv[1] == 'dump':
        dump(sys.argv[2],sys.argv[3])
    elif sys.argv[1] == 'support':
        for owner,label in [(BASE,'module-base'),(LIFECYCLE,'listener-lifecycle'),(REGISTRY,'registry'),(E,'fog-event'),(E+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','fog-color-event'),(E+'$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','fog-legacy-event'),(E+'$CRRRHIIOROHIIOHRHHHRHOHIHCROHC','fog-range-event')]:
            dump(owner,label)
        cp_scan()
    elif sys.argv[1] == 'extra':
        for owner,label in [(P+'/OHICCRROROHOORIOHHOIHIHHIRCOHC','toggle-api'),(P+'/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR','listener-api'),(P+'/CRRRHIIOROHIIOHRHHHRHOHIHCROHC','module-api'),(W+'$1','weather-switch'),(F+'$1','fog-switch'),(E+'$1','fog-event-switch'),(BRIDGE,'renderer-state-api'),('com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','bridge-provider')]:
            dump(owner,label)
