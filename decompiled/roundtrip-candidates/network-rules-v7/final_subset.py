"""One authorized optional newly registered complete ordinary source subset."""
from work import *

MANIFEST=ROOT/'fabric-mod/tools/deobfuscation/roundtrip-batches/network-rules-v7-ordinary.json'

def main():
    runner=TOOLS/'OriginalRoundtrip.java';pin([runner,TOOLS/'OriginalSourceCompiler.java',MANIFEST])
    build=ROOT/'fabric-mod/build/network-rules-v7-final-registered';assert not build.exists();build.mkdir()
    tools=build/'coordinator-tools';tools.mkdir()
    receipt=run('final-subset-compile-coordinator',[JAVAC,'--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',tools,runner])
    archive(tools,'ordinary-coordinator-tool');assert receipt['exit']==0
    hypothesis={'optional_final_subset':True,'new_registered_batch':rel(MANIFEST),'manifest_sha256':sha(MANIFEST),'source_hypothesis_count_before_subset':3,'preserved_failed_parent_scope':rel(EV/'trial-03-emission.json'),'excluded_source':'Packet bridge CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java: javac resolves obfuscated class/package ICOIIRIRRICCHHCCHRIHCHIROCOOHO collision as interface; no same-input retry or namespace rewrite.','source_changes':False,'complete_units':6,'ordinary_claim_requires_authentic_exit_zero_full_selected_strict_match':True}
    save(EV/'final-subset-hypothesis.json',hypothesis)
    out=build/'measurement'
    receipt=run('final-registered-ordinary-subset',[JAVA,'-Xmx768m','-cp',tools,'OriginalRoundtrip','--workspace-root',ROOT,'--manifest',MANIFEST,'--output',out,'--javac',JAVAC,'--timeout-seconds','180'])
    # Preserve every genuine coordinator artifact. Never synthesize its report.
    for p in sorted(out.rglob('*')):
        if p.is_file() and p.suffix!='.class':
            dest=EV/'final-registered'/p.relative_to(out);dest.parent.mkdir(parents=True,exist_ok=True)
            if p.name=='class-equivalence.json':
                raw=p.read_bytes();b=gzip.compress(raw,mtime=0);dest=dest.with_suffix('.json.gz');dest.write_bytes(b)
                assert gzip.decompress(dest.read_bytes())==raw
                save(EV/'final-registered-strict-compression.json',{'original_sha256':digest(raw),'original_bytes':len(raw),'compressed_path':rel(dest),'compressed_sha256':sha(dest),'complete_readback_equal':True})
                d=json.loads(raw);view={k:v for k,v in d.items() if k!='original_only'};view['original_only_list_omitted_from_projection']=True
                save(EV/'final-registered-strict-selected.json',view)
            else:dest.write_bytes(p.read_bytes())
    archive(out/'classes','final-registered-raw')
    if (out/'verifier-classes').exists():archive(out/'verifier-classes','final-registered-verifier-tools')
    print((out/'report.json').read_text())

if __name__=='__main__':main()
