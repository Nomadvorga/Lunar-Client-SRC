# Coordinates v4 captured-field handoff

This durable handoff is for the independently authored `RestoreCapturedFieldNames.java` workstream. No field transformer is authored here and no fields have been renamed ad hoc. The four anonymous-helper differences in v3 are exactly the following identity tuple plus its typed references.

Original archive: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Common internal owner prefix:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/`.

## Anonymous helper

- Owner: prefix + `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1`.
- Candidate field: `val$string3`; original field: `OHHHHIOIRHIRORIHOOIOIORHIOOHIO`.
- Descriptor: `Ljava/lang/String;`; exact access at both endpoints: `1010` (hex, final synthetic).
- Original class SHA-256: `a3c74f1bba04ab80329bf76fedc9ae8849106d50d0029fb9b1527faf7c2548aa`.
- Existing v3 restored candidate SHA-256: `905b06218224277b9953ebf8c71eb78949052989da72b40823c28d601b0cb49e`.
- Existing candidate directory: `fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/trial-02-direction-alias/restored-classes`.
- Constructor descriptor: `(L` + prefix + `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V`.
- Constructor assigns the capture before the superclass call; getter `getId()Ljava/lang/String;` returns this capture. No constructor/code/frame graft is needed.
- Exact original-versus-candidate fact evidence: `decompiled/roundtrip-candidates/coordinates-v3/evidence/trial-02-direction-alias/restored-full-facts.json`, first result (all four differences).

## Real member renderer outer capture

- Owner: prefix + `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- Candidate field: `this$0`; original field: `RRRRIHIHRIHHHHIRIIICCCCOHCCHRO`.
- Descriptor: `L` + prefix + `CRRRHIIOROHIIOHRHHHRHOHIHCROHC;`.
- Exact access at both endpoints: `1010` (hex, final synthetic).
- Original class SHA-256: `f35df3d73bcdd3d156990e56f874018132d0e185f628bdca5f9c383c8de09728`.
- Existing v3 restored candidate SHA-256: `2cfd0987a397df23036ea100dd8aed1ee54907814e880c26d7ff15c292650ea2`.
- Same candidate directory and full-fact evidence, renderer result. Additional renderer mismatches remain; renaming its capture alone is not a match claim.

All emitted classes, including the enclosing direction owner and both nested classes, must remain selected. V4 candidate pins will be written in `evidence/*/capture-handoff.json` after new source measurements. The owner source and synthetic methods are handled independently here; no original code or frames may be consumed by a restoration transform.
