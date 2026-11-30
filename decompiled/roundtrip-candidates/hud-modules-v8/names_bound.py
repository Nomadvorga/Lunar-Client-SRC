"""Use reviewed declaration plus unique field-use witnesses for same-signature lambdas."""
from work import *

PAIRS={
 'momentum': [('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$0','HCOOHOOCIIIHOICIOCHCOCCOIIIIIH'),
              ('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1','CRIHCRIRROOHHOHCCHOCIICHHIRRHR')],
 'reach-display': [('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$2','OOOIOHCCCRHHIIRHHIORRIOIRORICO'),
                   ('lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$3','HRIIORRRCCIIHRRIOHOHHIHROCIOHI'),
                   ('lambda$new$0','CHHOCHRCRRORIOIHOOCCCHIHRIHROC'),
                   ('lambda$new$1','HRIIORRRCCIIHRRIOHOHHIHROCIOHI')]
}

def field_refs(value):
    found=set()
    def visit(node):
        if not isinstance(node,list): return
        if len(node)==3 and node[0]==9:
            owner=node[1][1][1]; name=node[2][1][1]; descriptor=node[2][2][1]
            found.add((owner,name,descriptor))
        for item in node: visit(item)
    visit(json.loads(value))
    return found

def main(label):
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    facts=load(EV/('trial-'+label+'-inverse.facts.json'))
    inp=BUILD/('trial-'+label)/'inverse/classes'; out=BUILD/('trial-'+label)/'named'
    specs=['synthetic-method-names-v1']; bindings=[]
    for row in facts['results']:
        owner=row['entry'][:-6]; mod=next(m for m,o in OWNERS.items() if o==owner)
        specs.append('\t'.join(['class',owner,sha(inp/row['entry'])]))
        declarations={side:{} for side in ['baseline','candidate']}
        refs={side:{} for side in ['baseline','candidate']}
        for diff in row['allDifferences']:
            fact=diff['fact']
            if not fact.startswith('method/'): continue
            name,descriptor=json.JSONDecoder().raw_decode(fact[7:])[0]
            identity=(name,descriptor)
            for side in ['baseline','candidate']:
                value=diff.get(side)
                if value is None: continue
                if fact.endswith('/declaration') and int(value)&0x1000:
                    declarations[side][identity]=int(value)
                if '/Code/instruction/' in fact:
                    refs[side].setdefault(identity,set()).update(field_refs(value))
        consumed_old=set(); consumed_new=set()
        for candidate_name,original_name in PAIRS.get(mod,[]):
            candidates=[(key,flags) for key,flags in declarations['candidate'].items() if key[0]==candidate_name]
            assert len(candidates)==1
            (candidate_key,access)=candidates[0]; descriptor=candidate_key[1]
            original_key=(original_name,descriptor)
            assert declarations['baseline'][original_key]==access
            old_refs=refs['baseline'].get(original_key,set()); new_refs=refs['candidate'].get(candidate_key,set())
            assert old_refs and old_refs==new_refs
            same_shape_original=[key for key,flags in declarations['baseline'].items() if key[1]==descriptor and flags==access and refs['baseline'].get(key,set())==old_refs]
            same_shape_candidate=[key for key,flags in declarations['candidate'].items() if key[1]==descriptor and flags==access and refs['candidate'].get(key,set())==old_refs]
            assert same_shape_original==[original_key] and same_shape_candidate==[candidate_key]
            consumed_old.add(original_key); consumed_new.add(candidate_key)
            specs.append('\t'.join(['method',owner,candidate_name,original_name,descriptor,f'{access:04x}']))
            bindings.append(dict(module=mod,owner=owner,candidateName=candidate_name,originalName=original_name,descriptor=descriptor,access=access,
                 exactFieldReferences=[dict(owner=o,name=n,descriptor=d) for o,n,d in sorted(old_refs)],
                 basis='Exact synthetic descriptor/access and nonempty equal field-reference set uniquely identify the pairing among all same-shape synthetic declarations. Original javap and candidate facts retained; no original code is an output input.'))
        assert consumed_old==set(declarations['baseline']) and consumed_new==set(declarations['candidate'])
    specpath=OWN/('method-names-'+label+'.tsv'); write(specpath,'\n'.join(specs)+'\n')
    save(EV/('trial-'+label+'-method-name-basis.json'),dict(mappings=bindings,facts=rec(EV/('trial-'+label+'-inverse.facts.json')),witness=rec(EV/'commands/04-original-feature-javap.stdout.log'),pairingScript=rec(__file__)))
    run('trial-'+label+'-names',JAVA,['-Xmx768m','-cp',CP,'RestoreSyntheticMethodNames',inp,specpath,out,EV/('trial-'+label+'-names.audit.json')],[specpath,*files(inp),TOOLS[2],*DEPS,pathlib.Path(__file__)],kind='candidate-synthetic-names')
    strict('trial-'+label+'-named',out)
    run('trial-'+label+'-candidate-javap',JAVAP,['-p','-c','-s','-classpath',out,*[o.replace('/','.') for o in OWNERS.values()]],[*files(out)],kind='candidate-byte-disassembly')

if __name__=='__main__': main(sys.argv[1])
