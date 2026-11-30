"""Export complete canonical facts from saved original/candidate bytes; no strict trial replay."""
from trial01 import PREFIX, NAMES
from work import *

def main():
    build=ROOT/'fabric-mod/build/network-rules-v8-facts';assert not build.exists();build.mkdir()
    classes=build/'tools';classes.mkdir()
    helper=HERE/'NetworkSelectedFactsV8.java'
    pin([TOOLS/'RecoveredClassVerifier.java'],'unchanged oracle parser for full-fact export')
    save(EV/'facts-helper-inputs.json',dict(helper=rel(helper),helperSha256=sha(helper),
         oracle=rel(TOOLS/'RecoveredClassVerifier.java'),oracleSha256=sha(TOOLS/'RecoveredClassVerifier.java'),
         role='Infrastructure compiler; not a target compiler hypothesis',
         wrapper=rel(pathlib.Path(__file__)),wrapperSha256=sha(__file__)))
    command=run('facts-helper-javac',[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17',
               '-encoding','UTF-8','-d',classes,TOOLS/'RecoveredClassVerifier.java',helper])
    archive(classes,'facts-helper-tools');assert command['exit']==0
    archives=[('original',ORIGINAL),('trial-01-raw',EV/'archives/trial-01-raw.zip'),
              ('trial-02-raw',EV/'archives/trial-02-raw.zip'),('trial-02-pruned',EV/'archives/trial-02-pruned.zip')]
    manifest=HERE/'specs/full-facts-archives.tsv'
    manifest.write_text(''.join(label+'\t'+str(path)+'\t'+sha(path)+'\n' for label,path in archives),encoding='utf-8')
    selected=HERE/'specs/full-facts-selected.txt';selected.write_text(''.join(PREFIX+n+'.class\n' for n in NAMES),encoding='utf-8')
    inputs=[dict(path=rel(p),sha256=sha(p)) for p in [manifest,selected]+[p for _,p in archives]]
    save(EV/'facts-export-inputs.json',dict(inputs=inputs,toolArchive=rel(EV/'archives/facts-helper-tools.zip'),
         inputClassArchivesUntouched=True))
    result=run('facts-export',[JAVA,'-cp',classes,'NetworkSelectedFactsV8',manifest,selected,EV/'selected-full-facts.json'])
    assert result['exit']==0
    assert all(sha(ROOT/r['path'])==r['sha256'] for r in inputs)
    save(EV/'facts-export-preservation.json',dict(allConsumedArchiveAndSpecInputsUnchanged=True,
         inputs=inputs,observedAtUtc=now(),output=rel(EV/'selected-full-facts.json'),
         outputSha256=sha(EV/'selected-full-facts.json')))

if __name__=='__main__':main()
