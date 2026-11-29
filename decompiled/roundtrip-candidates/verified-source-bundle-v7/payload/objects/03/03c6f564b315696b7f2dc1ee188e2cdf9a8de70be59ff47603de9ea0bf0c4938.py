"""First new target compiler experiment: untouched selected CFR source bytes."""
import gzip
import importlib.util
import json
import shutil
import sys
import zipfile
from pathlib import Path
from work import ROOT, HERE, EVIDENCE, pin, save, sha, rel, run

JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
JAVA = JDK/'bin/java.exe'
JAVAC = JDK/'bin/javac.exe'
NET = 'com/moonsworth/lunar/client/CICIOCIOOCROCIORCRHOHHRRIOOHHI/'
SOURCES = [NET + n for n in ['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
           'HRIIORRRCCIIHRRIOHOHHIHROCIOHI','ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
           'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']]
SOURCES += ['com/moonsworth/lunar/client/util/OICHOCHRCHHIOORCOHIOROOROHOIOO',
            'com/moonsworth/lunar/client/CCHRCIIOCOOCHICHORRHRRORCHOIOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO']
BUILD = ROOT/'fabric-mod/build/network-rules-v6-trial-01'
LOMBOK = ROOT/'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/lombok-1.18.30.jar'

def archive(directory, dest):
    entries = []
    with zipfile.ZipFile(dest,'x',zipfile.ZIP_DEFLATED) as out:
        for p in sorted(directory.rglob('*.class')):
            n = p.relative_to(directory).as_posix()
            out.writestr(n, p.read_bytes())
            entries.append({'entry': n, 'sha256': sha(p), 'bytes': p.stat().st_size})
    save(dest.with_suffix('.json'), {'archive': rel(dest), 'sha256': sha(dest), 'entries': entries})
    return entries

def compare(label, classes):
    output = classes.parent/(label+'-full-report.json')
    receipt = run(label, [str(JAVA), str(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),
                          '--original',str(ROOT/'lunar-original.jar'),'--recompiled',str(classes),
                          '--output',str(output)])
    if not output.exists():
        raise ValueError('Oracle emitted no report')
    data = json.loads(output.read_text())
    dest = EVIDENCE/(label+'-full-report.json.gz')
    with gzip.GzipFile(str(dest), 'wb', mtime=0) as gz:
        gz.write(output.read_bytes())
    selected = dict(data)
    for key in list(selected):
        if 'originalOnly' in key or 'original_only' in key:
            selected[key] = {'omitted_from_selected_view': True, 'full_report': rel(dest),
                             'count': len(data[key]) if isinstance(data[key],list) else data[key]}
    save(EVIDENCE/(label+'-selected.json'), selected)
    print('report keys', list(data))
    return data

def main():
    if BUILD.exists() or (HERE/'sources-trial-01').exists():
        raise ValueError('First target experiment already initialized')
    protected = [ROOT/'decompiled/render-complete/readable'/(s+'.java') for s in SOURCES]
    pin(protected+[LOMBOK, sys.executable, JDK/'lib/modules', JDK/'lib/ct.sym', JDK/'release'])
    save(EVIDENCE/'trial-01-hypothesis.json',{
        'experiment':1,'target_compiler_experiment':True,
        'material_hypothesis':'New non-Apollo network source units, never measured previously: untouched CFR source for resolver, SRV redirect, policy gate, resolved-address wrapper, socket port helper and channel defaults. Existing original bytecode is dependency-only. Compile all outputs including anonymous wrapper; compare before candidate-only adaptation.',
        'source_units':SOURCES,'excluded_network_units':{
            NET+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC':'Original uses genuine legacy Guava HostAndPort.getHostText. Available supplied standalone Guava is 33.3.1-jre; no renamed API or stub is substituted. Address remains a dependency-only original class.',
            NET+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC':'Blocklist has a nested/outer same-simple-name Java collision and a decompiled lazy-object local error. Not selected in trial 1; all three original bytes remain dependency-only.'},
        'forbidden_operations_used':[], 'expected_emitted_classes':7})
    sources = []
    for owner,original in zip(SOURCES, protected):
        dest = HERE/'sources-trial-01'/(owner+'.java')
        dest.parent.mkdir(parents=True,exist_ok=True)
        dest.write_bytes(original.read_bytes())
        sources.append(dest)
    classes = BUILD/'classes'
    classes.mkdir(parents=True)
    empty = BUILD/'empty-sourcepath'
    empty.mkdir()
    run('jdk17-version',[str(JAVA),'-version'])
    command = [str(JAVAC),'-proc:none','-implicit:none','-g:none','--release','17',
               '-encoding','UTF-8','-sourcepath',str(empty),'-classpath',
               str(ROOT/'lunar-original.jar')+';'+str(LOMBOK),'-d',str(classes)] + [str(s) for s in sources]
    save(EVIDENCE/'trial-01-inputs.json',{'sources':[{'path':rel(p),'sha256':sha(p)} for p in sources],
         'classpath':[{'path':rel(p),'sha256':sha(p)} for p in [ROOT/'lunar-original.jar',LOMBOK]],
         'compiler_command':command})
    result = run('trial-01-javac', command)
    entries = archive(classes, EVIDENCE/'trial-01-raw-classes.zip')
    save(EVIDENCE/'trial-01-emission.json',{'compiler_exit':result['exit'],'emitted':entries})
    if entries:
        compare('trial-01-raw-strict',classes)

if __name__=='__main__':
    main()
