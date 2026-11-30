from support import *
from run import JAVA,JAVAC,JAVAP,ORIGINAL,BASE,GUI

mouse='com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
source=ROOT/'decompiled/render-complete/raw'/(mouse+'.java')
pin(source,'deferred mouse source','current-after-initial-source-read')
r=cmd('08-deferred-original-mouse-javap',[JAVAP,'-J-Xmx256m','-v','-p','-c','-s','-classpath',ORIGINAL,mouse.replace('/','.')],
      'static original witness for deferred bridge owner; no compiler trial',[JAVAP,ORIGINAL])
assert r['exitCode']==0

for name in [
    'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md',
    'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',
    'decompiled/roundtrip-candidates/input-controls-v9/RESULT.md',
    'decompiled/roundtrip-candidates/input-controls-v8/RESULT.md',
    'decompiled/roundtrip-candidates/input-controls-v7/RESULT.md',
    'decompiled/roundtrip-candidates/input-controls-v6/RESULT.md',
    'decompiled/roundtrip-candidates/input-controls-v9/survey.py',
    'decompiled/roundtrip-candidates/input-controls-v9/run.py',
    'decompiled/roundtrip-candidates/input-controls-v9/support.py',
    'decompiled/roundtrip-candidates/input-controls-v8/evidence/h1-exact-dependency-view.json',
    'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',
    'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',
]:
    pin(ROOT/name,'orientation/sealed reference/tool inspected only','current-after-earlier-read-before-seal')

write(EVID/'deferred-frontier.json',dict(
    owner=mouse,source=rel(source),sourceSha256=sha(source.read_bytes()),targetCompilerInvocations=0,
    reason='Original javap shows an Object-returning CIOOHHCHIIHOOIIRRIIHHRCOICOIOC method with access 0x1001 (PUBLIC|SYNTHETIC, no ACC_BRIDGE), calling the Long-returning CRRRHIIOROHIIOHRHHHRHOHIHCROHC method. javac cannot mark an explicitly declared method synthetic. A natural covariant bridge would add ACC_BRIDGE and require renaming the non-synthetic implementation too; existing RestoreSyntheticMethodNames accepts only synthetic methods, and CompilationNamespaceView maps class names/limited visibility rather than arbitrary method identity. No new adapter or flag patch was invented.',
    originalStaticWitness=rel(EVID/'commands/08-deferred-original-mouse-javap.stdout.txt'),
    otherFrontier='Unreserved mouse/raw-input/GUI base interfaces reference ichor annotation declarations absent from the main original archive. Local locations were not exhaustively searched; no annotation removal, stub or download used.',
    hypothesisBudget=dict(materialTargetHypotheses=1,maximum=3,optionalSubsetCompiles=0),
    acceptedScope='Only two preregistered complete control interfaces; no deferred identity admitted.'))

print('STATIC FRONTIER INSPECTION COMPLETE')
