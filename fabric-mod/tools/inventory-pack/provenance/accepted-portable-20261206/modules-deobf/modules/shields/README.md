# Shields

Java 17 / standard JDK recovery of `SHIELDS`. Original source status remains **MISMATCH / code-length**. The exact differing original countdown bytecode was inspected. Successful port tests do not promote that status, validate missing native behavior or establish pixel parity.

## Provenance and mismatch

- Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_64/Shields`.
- Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OICHOCHRCHHIOORCOHIOROOROHOIOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- Authoritative source SHA-256: `1aebf755abde2e67cd3e7f2bb26ff7616f2f1d45ed00d052c2efb3f4326792be`.
- [Exact inventory](evidence/inventory.json), [unaltered status/diagnostic extract](evidence/ledger.tsv), [owner source](evidence/com_moonsworth_lunar_client_p_62_p_09_p_64_Shields.java), [original javap](evidence/com_moonsworth_lunar_client_p_62_p_09_p_64_Shields.original.javap.txt), [mapped javap](evidence/com_moonsworth_lunar_client_p_62_p_09_p_64_Shields.mapped.javap.txt), [method mapping](evidence/mapping.tiny).
- [Source/class hashes, byte counts and disassembly names](evidence/hashes.json), [JAR provenance](evidence/provenance.json), [local integrity manifest](evidence/manifest.sha256), [source consumer scan](evidence/consumer-scan.txt), [original class-name constant-pool scan](evidence/native-boundary-scan.txt).

The ledger reports exactly two differences: generated `m_17239(Map.Entry)Z` and `m_17240(Map.Entry)Z`, each **30 original instructions vs 28 recompiled source instructions**, first divergence at instruction #19 `ALOAD 3` vs `ALOAD 1`. The mapped original disassembly shows the distinguishing byte offsets in both methods:

```text
20..36: read current Integer, subtract 1, box and write value
39: aload_3
40: pop
41..48: read and unbox the newly stored value
51: ifgt 58
54..59: return newValue <= 0
```

The old boxed value is explicitly discarded after the store; removal tests the new count. `Shields.decrement` preserves those observable operations and Java int overflow semantics. The dead-stack load/pop pair is not claimed to be reproduced instruction-for-instruction by the new class. Tests bind the fixture to both actual disassemblies' generated method bodies. No other difference is recorded in this owner's ledger, but that is not a blanket guarantee about the absent native client or full source-tree parity.

## Options and state

[Shields](src/main/java/dev/lunarmodules/modules/shields/Shields.java) defaults disabled. Keys/defaults are:

| Key | Default |
| --- | --- |
| `enableShieldColors` | true |
| `animateColorTransition` | false |
| `shieldActiveColor` | -16711936 / opaque green |
| `shieldInactiveColor` | -65536 / opaque red |
| `shieldInactiveSound`, `shieldUseSound` | true, true |
| `ignore5Ticks`, `betterBlocking` | true, true |

Color settings suppress configurable alpha (`C_02748.m_12766(false)`) but retain chroma settings: default chroma false, speed40 with declared1..100, WAVE type. `ColorEffects` plus shared authoritative `ChromaColor` preserve source WAVE/SHIFT math, saturation/brightness and source nanosecond/resolution sampling at coordinate 0. Inactive color is sampled before active color, even if the blend weight would make one endpoint irrelevant. Used chroma requires a real supplied clock/resolution; raw solid colors need none. Final channel interpolation always forces opaque alpha.

`Configuration` is an immutable typed load/save snapshot, including both color effects. Reset restores configuration defaults only. The source has no disable/world-load override clearing either UUID countdown map or integer storage `f_09585`. Disabling stops subscribed events and preserves maps; ticks without a world still decrement them. The integer starts at -1 and is exposed by `nativeRenderState` only as the exact `m_17231/17232` storage hook. Its meaning is **unknown**: no in-tree consumer reads or writes those accessors, so it is not asserted to be a texture ID, equip slot or GL handle.

## Implemented events and rendering pieces

| Original method | Portable behavior |
| --- | --- |
| constructor | Required typed support predicate is the actual `m_26560(X_00011.HIIOHORROIOIHRIIHRHIOORHICRCCO)` result. All event handlers use priority100. Sound and tick events always registered when enabled; status/pre-attack/area handlers only for numeric version<29. Sound UI options are <=28. Enum labels are not guessed. |
| `m_17221` | Nonlocal player identity + blocking gate; status30 marks100 ticks, status29 marks5 unless ignored; use max(existing,new), not replacement. Optional shield-break sound uses the entity's exact double position. Unlike the sound-query path, this handler does not require the render-state shield predicate. |
| `m_17222` | Only exact break/block sound identities; query native AABB +/-0.5; preserve native entity order and choose only the first nonlocal alive blocking player whose hand render state reports a shield. Mark100/5 with the same ignore/max policy. |
| `m_17223`, generated `m_17239/40` | Decrement/remove both maps first. With betterBlocking+world, remote using players at version>1 whose render state has a shield and whose main-hand item is a shield or has max-use-duration0 are assigned the appropriate native main/offhand item and a persistent 72000 countdown. Other processed remote states remove their use timer. An unvisited/disconnected entry merely continues counting down; no invented sweeping reset. |
| `m_17224` | Local player present; no main-hand axe; native `canShieldBeAttacked(localX,Y,Z)` target predicate; play shield-block at target coordinates. |
| `m_17225` | Preserve float `sourceM25124*2.0F` before double widening and `+0.5` AABB expansion; query/filter native entity order and play block for every attackable eligible player. |
| `m_17226` | Local client's player-world sound endpoint, separately from global/rewind world. Volume1; `(float)(0.8F + suppliedRandomDouble*0.4F)`; distance delay false. |
| `m_17227/17228` | Portable box construction and query filtering; shield predicate returns false below numeric5, otherwise exact `minecraft:shield` registry identity on main/off hand render state. Actual world AABB intersection is native; no sphere/distance replacement. |
| `m_17229` + `C_04929.m_26616` | No local player/colors disabled/local UUID/C_02163 screen => -1; inactive map membership controls factor; optional clamp `min(1,max(0.3,ticks/50F))`; exact first-color weighting, truncating RGB arithmetic, opaque output. This raw hook intentionally has no module-enabled guard. |
| `C_01857.m_08268` | Cosmetic consumer applies enabled guard and SHIELDS type check, otherwise white(-1). It uses the raw color hook only for shield cosmetics. |
| `C_01857.shouldRender/m_08269` | Spectator exclusion, invisibility / held cosmetic policy and HAND exclusion. |
| `C_01857.m_01464`, `C_02359.m_11409`, `C_02314.m_11264` | [ShieldCosmetics](src/main/java/dev/lunarmodules/modules/shields/ShieldCosmetics.java) keeps actual texture-provider gates, ordered first exact `1.0` expression match and first-entry fallback. Native Molang evaluation is a typed service; the selection loop is portable. |
| `C_02863.m_13307` | Normalize resource domain to `lunar-jit`, except already-JIT or case-sensitive path substring `dev_cosmetics`; preserve null. |
| `C_01852.m_08232` held-frame callback | Actual shared held-cosmetic transforms: scale(-1,1,-1), translate(0.12F,1.52F,-0.03F), specialized Euler(-1.67F,-180F,-175F), with original float widening and caller-owned stack scopes. |

No hidden pause/preview reset or invented replay clock exists. Feed the original event order, replay/global world and distinct local sound world. `screenMatchesC02163` is the exact `currentScreenOrRewind.m_01710(C_02163.class)` result, not a guessed inventory-screen test.

## Exact implementation limits

The static original-JAR scan finds `bridge$canShieldBeAttacked` in exactly **two** classes: the `C_00799` bridge declaration and this Shields caller. [Interface source](evidence/com_moonsworth_lunar_p_23_p_87_C_00799.java) and original/mapped interface disassemblies are included. There is no executable implementation in this artifact. A native `Player.canShieldBeAttacked` service is required; this port does not invent shield facing/angle/cooldown formulas.

The same source scan finds no consumer of `m_17231/17232`. Version-native shield equip/first-person animation/vanilla mesh/texture interception cannot be recovered from that integer or the module's settings. Actual recovered remote equip/time transitions, color animation, fixed cosmetic frame and texture-provider predicates are implemented above. The explicit unsupported-renderer diagnostic identifies the missing version-native consumer instead of substituting a vanilla formula or generated shield.

The inspected shared cosmetic compositor is **not absent**: `C_01857`, `C_01852` and provider helpers are included as evidence. Only the shield-relevant fixed transforms, tint/visibility/texture selection pieces are ported. Its general Geckolib geometry, living-animation evaluator, cosmetic model definitions, dynamic textures and runtime resource cache remain external inputs/subsystems, not this module's owned implementation. `ShieldCosmetics.MolangEvaluator` must evaluate the supplied original expression in the actual model context. Texture candidates must be in the original ordered provider list; normalization is exposed explicitly. No remotely selected shield geometry or texture is bundled here. Missing renderer/model/evaluator services must not be treated as a successful full native render.

## Verification and coordinator requests

[ShieldsTest](src/test/java/dev/lunarmodules/modules/shields/ShieldsTest.java) is a standalone main. It validates both differing bytecode bodies and local SHA-256 evidence, exact100/50/25/15/1/0 countdown boundaries, ignored5/max policy, disable/world lifecycle, native query ordering and box arithmetic, local-world sound coordinates/pitch, remote main/offhand equip and persistent72000 timer, version1/4/5/28/29/33 branches, source support predicates, color truncation/chroma sampling order, original screen guard, armor/visibility policy, texture normalization/exact1/fallback gates, actual held-cosmetic matrix sequence and explicit missing-service behavior. Tests execute only new portable classes against fixtures.

The selected-three offline builder invocation is in Item Physics's README. Durable results are `verification/receipt.json`, `verification/test.log` and `verification/archive-test.log`. Tests run from each module's directory and from extracted source archives using only bundled evidence and the shared foundation. No original/research absolute path is needed at test runtime.

Coordinator must wire the exact source support predicate, event subscriptions/cadence, native world query order, player/item/render-state bridges, distinct sound world, original Molang/cosmetic resource inputs and real native shield consumers. No shared API edit is required; the sole foundation dependency is `ChromaColor`/`HudColor`. Original feature/cosmetic icons are requested with SHA-256 in [RESOURCE-REQUESTS.tsv](RESOURCE-REQUESTS.tsv). They are UI icons, not a runtime shield mesh/texture. No shared files, resources, tools, inventory, root references or first-batch modules were changed.
