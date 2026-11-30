# One source annotation correction

Target: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class`.

The raw compiler scope exited 0 and emitted both complete owners. The enum's sole strict difference was the missing `RuntimeVisibleAnnotations` field annotation `Ljava/lang/Deprecated;` on `MOJANG`. The original static disassembly, `original-javap/1-1/stdout.log` lines 90–96, independently shows that annotation. The preserved raw CFR source omits it.

The only source change is inserting native `@Deprecated` on that enum constant. No new annotation declaration, class metadata graft, attribute deletion, exception change, bytecode patch or oracle change is involved. Compiler inputs and both source versions are preserved in separate complete trial snapshots. The predeclared second compiler label `02-source-branch` is only an identifier; its actual correction is an annotation, not a branch rewrite.

The skin descriptor's raw output differs only in the three `equals(Object)` stack-map frame encodings and retains unchanged source. Any later candidate-only existing generic frame-pruner run is recorded separately, with every no-op retained. That potential adaptation has not been treated as ordinary compilation.

Observed result of the second exit-0 target compilation: the enum still fails strict comparison because javac additionally emits the `Deprecated` marker attribute, absent in the original. Both complete compiler outputs and the full strict report remain retained. There is no attribute-stripping retry. The enum is excluded from the separately registered skin-only adapted subset and contributes zero accepted identities.
