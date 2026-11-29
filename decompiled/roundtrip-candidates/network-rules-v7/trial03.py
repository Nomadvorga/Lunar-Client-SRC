"""Third material hypothesis: new complete ordinary packet/protocol bridge units."""
from work import *

PREFIX='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/'
NAMES=['CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','CRIHCRIRROOHHOHCCHOCIICHHIRRHR','HRIIORRRCCIIHRRIOHOHHIHROCIOHI','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','OOOIOHCCCRHHIIRHHIORRIOIRORICO','RRHICHRIRRRCORIIIOICHIOIROCCRO']

def main():
    build=ROOT/'fabric-mod/build/network-rules-v7-trial-03';assert not build.exists();build.mkdir()
    sourcebase=HERE/'sources-trial-03';assert not sourcebase.exists()
    frozen={r['entry'] for r in json.loads(BASE.read_text())['classes']}
    selected=[PREFIX+n+'.class' for n in NAMES];assert not set(selected)&frozen
    assert not any(n.startswith('com/lunarclient/apollo/mods/impl/') for n in selected)
    m=parser();witnesses=[];sources=[]
    with zipfile.ZipFile(ORIGINAL) as z:
        names=z.namelist();assert len(names)==len(set(names))
        for n,entry in zip(NAMES,selected):
            assert names.count(entry)==1 and not any(x.startswith('META-INF/versions/') and x.endswith('/'+entry) for x in names)
            assert not any(x.startswith(entry[:-6]+'$') and x.endswith('.class') for x in names),'Unexpected original nested output'
            cf=m.ClassFile(z.read(entry));assert cf.owner+'.class'==entry
            for attrs in [cf.attributes]+[[(a['name'],None) for a in member['attributes']] for member in cf.fields+cf.methods]:
                assert not any(a in ('Record','RuntimeInvisibleTypeAnnotations','RuntimeVisibleTypeAnnotations') for a,b in attrs)
            witnesses.append({'entry':entry,'sha256':cf.sha256,'fields':cf.fields,'methods':cf.methods,'attributes':[{'name':a,'sha256':digest(b)} for a,b in cf.attributes],'bootstraps':cf.bootstraps})
            p=ROOT/'decompiled/render-complete/readable'/(PREFIX+n+'.java');pin([p]);out=sourcebase/(PREFIX+n+'.java');out.parent.mkdir(parents=True,exist_ok=True);out.write_bytes(p.read_bytes());sources.append(out)
    save(EV/'trial-03-original-selected-bytecode.json',witnesses)
    save(EV/'trial-03-hypothesis.json',{'target_compiler_hypothesis':3,'material_hypothesis':'The single residual blocklist monitor type is not a dead local; installed JDK17/21/25 Gen.visitSynchronized all explicitly allocate syms.objectType, so no unjustified identical-lowering retry. Instead compile seven genuinely new, previously unselected complete non-Apollo packet/protocol/server marker source units using their unchanged CFR bytes. Packet buffer and resource identifier are genuine main-JAR dependencies, not source gains. No unsupported annotations are retried.','selected':selected,'source_ownership':'one original top-level owner per source; no original nested members','all_source_bytes_unchanged':True,'excluded_buffer_and_network_manager':'ByteBuf supplier and nullable/ichor annotations not introduced into target selection','frozen_baseline_duplicates':[],'historical_92_disjoint_prefix':'com/lunarclient/apollo/mods/impl/'})
    raw=build/'raw';raw.mkdir();empty=build/'empty-sourcepath';empty.mkdir()
    cmd=[JAVAC,'-proc:none','-implicit:none','-g:none','--release','17','-encoding','UTF-8','-sourcepath',empty,'-classpath',ORIGINAL,'-d',raw,*sources]
    save(EV/'trial-03-inputs.json',{'command':[str(x) for x in cmd],'sources':[{'path':rel(p),'sha256':sha(p)} for p in sources],'helper_inputs':[{'path':rel(p),'sha256':sha(p)} for p in [pathlib.Path(__file__),HERE/'work.py']],'classpath':[{'path':rel(ORIGINAL),'sha256':sha(ORIGINAL)}],'JDK_pins':[{'path':rel(p),'sha256':sha(p)} for p in [JAVA,JAVAC,JDK/'lib/modules',JDK/'lib/ct.sym',JDK/'release']]})
    receipt=run('trial-03-javac',cmd);rows=archive(raw,'trial-03-raw')
    save(EV/'trial-03-emission.json',{'compiler_exit':receipt['exit'],'complete_emitted':rows,'expected_entries':selected,'exact_source_emission':{PREFIX+n+'.java':[PREFIX+n+'.class'] for n in NAMES},'emission_set_complete':set(r['entry'] for r in rows)==set(selected)})
    if rows:compare('trial-03-raw-strict',raw)

if __name__=='__main__':main()
