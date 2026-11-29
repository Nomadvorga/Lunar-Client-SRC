"""Recover only the owned wrapper's prior text, gated by its recorded real SHA."""
from work import *

def main():
    p=HERE/'trial.py';raw=p.read_bytes();text=raw.decode('utf-8')
    start=text.index('    elif number==2:\n');end=text.index("    else:raise ValueError('Source hypothesis not registered')",start)
    old=text[:start]+text[end:]
    newblock="""    classpath=[ORIGINAL,LOMBOK]
    if number>=2:classpath.append(DEST)
    cmd=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8','-sourcepath',empty,'-classpath',';'.join(str(p) for p in classpath),'-d',raw,source]
    save(EV/(label+'-inputs.json'),{'command':[str(x) for x in cmd],'source_sha256':sha(source),'source_path':rel(source),'helper_pins':[{'path':rel(p),'sha256':sha(p)} for p in [pathlib.Path(__file__),HERE/'work.py']],'JDK_pins':[{'path':rel(p),'sha256':sha(p)} for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']],'classpath':[{'path':rel(p),'sha256':sha(p)} for p in classpath]})
"""
    oldblock="""    cmd=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8','-sourcepath',empty,'-classpath',str(ORIGINAL)+';'+str(LOMBOK),'-d',raw,source]
    save(EV/(label+'-inputs.json'),{'command':[str(x) for x in cmd],'source_sha256':sha(source),'source_path':rel(source),'helper_pins':[{'path':rel(p),'sha256':sha(p)} for p in [pathlib.Path(__file__),HERE/'work.py']],'JDK_pins':[{'path':rel(p),'sha256':sha(p)} for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']],'classpath':[{'path':rel(p),'sha256':sha(p)} for p in [ORIGINAL,LOMBOK]]})
"""
    assert old.count(newblock)==1;old=old.replace(newblock,oldblock)
    expected=json.loads((EV/'trial-01-inputs.json').read_text())['helper_pins'][0]['sha256']
    assert digest(old.encode('utf-8'))==expected,'Prior wrapper reconstruction must equal actual saved command input SHA'
    dest=HERE/'helper-snapshots/trial-at-01.py';dest.parent.mkdir(exist_ok=True);dest.write_bytes(old.encode('utf-8'))
    dest2=HERE/'helper-snapshots/trial-at-02.py';dest2.write_bytes(raw)
    expected2=json.loads((EV/'trial-02-inputs.json').read_text())['helper_pins'][0]['sha256'];assert sha(dest2)==expected2
    save(EV/'helper-version-bindings.json',{'restoration_is_owned_wrapper_text_only_not_measurement_reconstruction':True,'no_compiler_or_oracle_or_transform_replayed':True,'versions':[{'compiler_scope':'trial-01','snapshot':rel(dest),'sha256':sha(dest),'recorded_input_sha256':expected,'exact':True},{'compiler_scope':'trial-02','snapshot':rel(dest2),'sha256':sha(dest2),'recorded_input_sha256':expected2,'exact':True}]})
    print(json.dumps({'helper_versions':2,'exact_recorded_SHA_matches':True}))

if __name__=='__main__':main()
