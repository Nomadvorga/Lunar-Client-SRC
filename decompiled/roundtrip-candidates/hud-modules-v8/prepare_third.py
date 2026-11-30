"""Final new compiler hypothesis: source-level branch/local structure from saved witnesses."""
import re
import difflib
from work import *

def replace_once(text, before, after):
    assert text.count(before)==1, before
    return text.replace(before,after)

def main():
    if (OWN/'inventory.json').exists(): raise RuntimeError('Scope sealed')
    repairs=[]
    for mod in ACTIVE:
        source=OWN/'sources-02'/(OWNERS[mod]+'.java'); text=source.read_text(encoding='utf-8'); out=text; basis=[]
        if mod=='hurt-cam':
            match=re.search(r'^            f = (.+) \? (.+) : (.+);$',out,re.M)
            assert match
            condition,left,right=match.groups()
            out=replace_once(out,match[0],f'            if ({condition}) {{\n                f = {left};\n            }} else {{\n                f = {right};\n            }}')
            basis.append('Original javap 367-411: each conditional arm stores f separately before the shared return. Replace CFR ternary with source if/else.')
        elif mod=='hit-color':
            variable='rRHICHRIRRRCORIIIOICHIOIROCCRO'
            out=replace_once(out,'        RRHICHRIRRRCORIIIOICHIOIROCCRO '+variable+';\n','')
            old=' && (('+variable+' = (RRHICHRIRRRCORIIIOICHIOIROCCRO)oCOIRIOIHHHOOIRICRIOCRORIIOROI.CHIICOIHCROIIOIICRCHCCHORROIIC()).bridge$getHurtTime() > 0 || '+variable+'.bridge$getDeathTime() > 0.0f)) {\n            oCOIRIOIHHHOOIRICRIOCRORIIOROI.setCancelled(true);\n        }'
            new=') {\n            RRHICHRIRRRCORIIIOICHIOIROCCRO '+variable+' = (RRHICHRIRRRCORIIIOICHIOIROCCRO)oCOIRIOIHHHOOIRICRIOCRORIIOROI.CHIICOIHCROIIOIICRCHCCHORROIIC();\n            if ('+variable+'.bridge$getHurtTime() > 0 || '+variable+'.bridge$getDeathTime() > 0.0f) {\n                oCOIRIOIHHHOOIRICRIOCRORIIOROI.setCancelled(true);\n            }\n        }'
            out=replace_once(out,old,new)
            match=re.search(r'^        int n = (this\.isEnabled\(\)) \? (.+) : (.+);$',out,re.M)
            assert match
            condition,left,right=match.groups()
            out=replace_once(out,match[0],f'        int n;\n        if ({condition}) {{\n            n = {left};\n        }} else {{\n            n = {right};\n        }}')
            basis.append('Original javap 752-798: cast result stored to local 2 then reloaded, with nested hurt/death predicate; avoid CFR assignment-expression dup. Original 876-918: each color arm stores local 1 separately.')
        elif mod=='momentum':
            match=re.search(r'        double d;\n        double d2;\n        double d3;\n(        CRRRHIIOROHIIOHRHHHRHOHIHCROHC .+;)',out)
            assert match
            out=replace_once(out,match[0],match[1]+'\n        double d3;\n        double d2;\n        double d;')
            match=re.search(r'^        double d4 = (.+) \? (.+) : (.+);$',out,re.M)
            assert match
            condition,left,right=match.groups()
            out=replace_once(out,match[0],f'        double d4;\n        if ({condition}) {{\n            d4 = {left};\n        }} else {{\n            d4 = {right};\n        }}')
            basis.append('Original javap 1587-1706: player local 2; X/Y/Z doubles at 3/5/7 in that order; both ground/full-speed branches store local 9. Source declarations and branch assignments reflect those witnesses.')
        else:
            basis.append('Reach Display unchanged from successful hypothesis 02. After six reviewed names, all four remaining facts are StackMapTable only; no compiler-only behavior change.')
        dest=OWN/'sources-03'/(OWNERS[mod]+'.java'); write(dest,out)
        repairs.append(dict(module=mod,source=rec(source),candidate=rec(dest),basis=basis,
             diff=''.join(difflib.unified_diff(text.splitlines(True),out.splitlines(True),fromfile='sources-02',tofile='sources-03'))))
    save(EV/'third-hypothesis-source-repairs.json',dict(repairs=repairs,witness=rec(EV/'commands/04-original-feature-javap.stdout.log'),priorFacts=rec(EV/'trial-02-named.facts.json'),
         copiedOriginalInstructions=False,copiedOriginalFrames=False,changedCompilerFlags=False))
    print('Prepared final source-level hypothesis for four complete units',flush=True)

if __name__=='__main__': main()
