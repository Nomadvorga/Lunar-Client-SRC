"""Archive binding and full-fact export, not a compiler/oracle experiment replay."""
from work import *
from trial03 import PREFIX,NAMES

def main():
    build=ROOT/'fabric-mod/build/network-rules-v7-full-facts-tools';assert not build.exists();build.mkdir()
    helper=HERE/'NetworkSelectedFactsV7.java'
    result=run('compile-full-facts-helper',[JAVAC,'--release','17','-proc:none','-implicit:none','-g:none','-d',build,helper,TOOLS/'RecoveredClassVerifier.java'])
    archive(build,'full-facts-helper-tools');assert result['exit']==0
    selected=HERE/'specs/full-facts-selected.txt';selected.write_text('\n'.join(sorted(SELECTED+[PREFIX+n+'.class' for n in NAMES]))+'\n',encoding='utf-8')
    archives=[('original',ORIGINAL)]+[(stage,EV/(stage+'-classes.zip')) for stage in ['trial-01-raw','trial-02-raw','trial-02-namespace','trial-02-named','trial-02-fields','trial-02-pruned','trial-03-raw','final-registered-raw']]
    manifest=HERE/'specs/full-facts-archives.tsv';manifest.write_text('\n'.join('\t'.join([label,str(path),sha(path)]) for label,path in archives)+'\n',encoding='utf-8')
    out=EV/'selected-full-facts.json'
    receipt=run('extract-complete-selected-facts',[JAVA,'-Xmx768m','-cp',build,'NetworkSelectedFactsV7',manifest,selected,out]);assert receipt['exit']==0
    d=json.loads(out.read_text());print([(s['stage'],len(s['classes'])) for s in d['stages']])
    save(EV/'full-facts-binding.json',{'source':{'path':rel(helper),'sha256':sha(helper)},'unchanged_oracle':{'path':rel(TOOLS/'RecoveredClassVerifier.java'),'sha256':sha(TOOLS/'RecoveredClassVerifier.java')},'archive_spec':{'path':rel(manifest),'sha256':sha(manifest)},'selection_spec':{'path':rel(selected),'sha256':sha(selected)},'output':{'path':rel(out),'sha256':sha(out)},'not_a_new_target_compiler_hypothesis_or_strict_replay':True})

if __name__=='__main__':main()
