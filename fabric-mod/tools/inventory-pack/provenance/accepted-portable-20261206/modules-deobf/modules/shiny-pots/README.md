# Shiny Pots (`SHINY_POTS`)

Java 17/JDK-only implementation in [`ShinyPotsModule`](src/main/java/dev/lunarmodules/modules/shinypots/ShinyPotsModule.java), package `dev.lunarmodules.modules.shinypots`. The supplied binary/source establishes settings, tint selection, version gates and cache behavior. **The version-specific item glint compositor is absent from this original JAR.** Rendering deliberately throws an explicit unsupported exception rather than claiming a recovered pass or substituting guessed geometry.

## Source and evidence

Exact inventory owner: [`ShinyPots`](evidence/source/ShinyPots.java), recorded `VERIFIED`; see [inventory](evidence/inventory.csv), [ledger](evidence/ledger.tsv), [mapping](evidence/mapping.tiny.txt), [provenance](evidence/provenance.json), [owner/enum class hashes](evidence/class-hashes.json), [helper hashes](evidence/helper-hashes.json) and [saved-file manifest](evidence/files.json). Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Behavior | Saved authoritative evidence | Implementation |
| --- | --- | --- |
| Defaults, tint-layer overload, stack overload, cache key selection, shape predicate | [`ShinyPots`](evidence/source/ShinyPots.java), [`javap`](evidence/bytecode/ShinyPots.javap.txt), `m_14983–85`, `m_14855` | `Settings`, `color` overloads, `squareGlint`, Properties codec |
| SQUARE/BOTTLE config IDs and translation keys | Owner source enum; [`enum bytecode`](evidence/bytecode/ShinyPots$C_03037.javap.txt) | `GlintShape` |
| Required glint-type endpoint | [`C_00428`](evidence/source/C_00428.java), [`javap`](evidence/bytecode/C_00428.javap.txt), `bridge$getShinyPotion(int)` returning `C_00375` | Explicit missing compositor boundary |
| Native render-state contract | [`C_00375`](evidence/source/C_00375.java), [`javap`](evidence/bytecode/C_00375.javap.txt) | No invented setup/clear implementation |
| Owner's only external class reference is module registration/access | [`C_02860`](evidence/source/C_02860.java), corresponding local bytecode; [exact reference report](evidence/exact-class-references.json) | No fabricated native hook invocation |

The reproducible [static scanner](evidence/tools/ClassReferenceScan.java) parses original classfile constant pools and method declarations without loading or executing inspected classes. Across **17,432 classfiles**, it found only the bridge declaration of `bridge$getShinyPotion`, **zero method references** to that method and **zero direct bridge implementors/subinterfaces**. Exact class references to the owner are the owner itself, its enum and registry `C_02860`. The registry constructs/exposes the module; it is not an item renderer. See [`exact-class-references.json`](evidence/exact-class-references.json) for complete class names, raw descriptors and class hashes.

The earlier [`original-class-references.json`](evidence/original-class-references.json) is retained as a broad substring candidate scan, not the conclusion. Prefix collisions produced 122 bridge candidates; exact constant-pool parsing reduces this to seven exact class references, all to other bridge operations/declaration, with no shiny-potion call. Constant-pool references describe potential dependencies rather than proof of executed control flow. These results bound the supplied JAR; they do not prove that an external version implementation, reflection-generated implementation or another binary could not provide the missing behavior.

Supplementary `decompiled/modern` native glint sources use a namespace not established as present in this original JAR. They are not promoted to same-binary authority and their pass geometry, time/chroma or blend state is not copied into this module.

## Recovered behavior

The module starts disabled. `coloredPotions`, `renderGlintBehindPotion` and `renderEntireSlot` default to false. `glintShape` defaults to `SQUARE`; config IDs are `SQUARE`/`BOTTLE`, translation keys `squareGlint`/`bottleGlint`.

With `coloredPotions=false`, either color overload returns `-8372020` immediately, without accessing item/layer inputs or applying the version rejection. With colors enabled, the layer overload returns zero for no layers, otherwise the first packed integer unchanged, including its alpha.

For a stack with colors enabled, version `>=28` throws `UnsupportedOperationException("Use the Layer States for color in 1.21.4+!")`. Below 28, versions `>=5` cache by **display name**, older versions by **item damage**. Cache misses call the native item-color bridge at tint index zero and OR `0xFF000000`. Name/damage collisions, separate caches, and cache survival across disable/reset are preserved. No source color-cache cleanup or replay clock exists.

The two `request` overloads are a portable integration convenience: disabled requests return empty; enabled requests preserve color, shape, behind-potion and entire-slot flags in a typed `GlintRequest`. Direct `color` methods are deliberately independent of module enablement, as in the source. `renderUnavailable` is an explicit failure boundary. There is no native state mutation/no-op renderer behind it.

`save/load/reset` provides a portable Properties codec using recovered keys/enum IDs, not the complete Lunar profile JSON format. Missing properties keep their existing values. Reset restores settings but preserves both source caches. No client preview, replay tint, potion classification rule or chroma fallback is invented.

## Missing native targets / coordinator needs

Required for actual item rendering: the version implementation and consumer of `C_00428.bridge$getShinyPotion(int): C_00375`; the item/GUI hook that classifies potion stacks and reads enabled/shape/behind/slot settings; glint vertex/UV/pass geometry, texture identities, depth/blend/stencil/cull policy, shader uniforms/clock/chroma, and setup/clear through `C_00375`. Those rules are not recoverable from this owner/bridge alone. `ItemColors` is the precise separate native tint endpoint `C_00652.m_01868().m_00904().bridge$getColorFromItemStack(stack, 0)`. Modern layer-state tint arrays must come from the version renderer.

Compilation requires no shared API changes. The coordinator must provide the absent version artifact/hook implementation before a native renderer can be ported and verified. [`RESOURCE-REQUEST.json`](RESOURCE-REQUEST.json) lists the two original catalog icons and hashes. It also records the original legacy glint texture as an unproven candidate, not an established Shiny Pots dependency. No shared resources, root references or tools were edited by this owner.

## Verification

From this module directory, or its copy inside an extracted source archive:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

[`ShinyPotsTest`](src/test/java/dev/lunarmodules/modules/shinypots/ShinyPotsTest.java) checks defaults, disabled/default-color short circuits, empty/first-layer alpha, versions `4/5/27/28/33`, separate name/damage caches and collisions, tint-index-zero calls/alpha OR, shape/flags, missing-compositor failure, persisted/reset settings and retained caches. Its evidence assertions use only the copied module-relative files. The standalone script validates local evidence hashes and compiles only this module's portable source/test with `--release 17`; the original JAR/research tree/static scanner is not needed to run tests.

Executed results are retained outside generated output in [`verification/receipt.json`](verification/receipt.json) and [`verification/VERIFICATION.md`](verification/VERIFICATION.md). A passing suite confirms those recovered branches and the explicit unsupported boundary. It does not establish glint rendering completeness, native execution or pixel parity.
