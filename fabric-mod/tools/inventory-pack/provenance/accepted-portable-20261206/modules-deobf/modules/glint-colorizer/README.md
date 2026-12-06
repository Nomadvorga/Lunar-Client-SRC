# Glint Colorizer — batch 02

`GLINT_COLORIZER` is a Java 17, JDK-only portable renderer and texture converter.
Its research source status remains **MISMATCH (code-length)**. A successful build
does not promote that status. [Bytecode reconciliation](evidence/mismatch-reconciliation.md)
records the original missing-resource logging difference and what was inspected.

## Sources and evidence

- [Inventory row](evidence/inventory-row.csv), [ledger](evidence/ledger.extract.tsv),
  [mappings](evidence/mapping.tiny.extract.txt), [provenance](evidence/provenance.json),
  [original class hashes](evidence/original-class-sha256.tsv),
  [reference hashes](evidence/reference-sha256.tsv).
- [Owner source](reference/com/moonsworth/lunar/client/p_62/p_09/p_38/GlintColorizer.java.txt):
  `m_16493..99` predicates/event/color; `m_16500/01` direct hooks;
  `m_16502..09` item/armor equations, matrices, draw callbacks and restoration;
  `m_16510` dynamic texture creation; `m_14855` option conditions.
- [Original javap](evidence/GlintColorizer.original.javap.txt),
  [named javap](evidence/GlintColorizer.named.javap.txt),
  [original verbose disassembly](evidence/GlintColorizer.original.verbose.javap.txt),
  [named verbose disassembly](evidence/GlintColorizer.named.verbose.javap.txt).
- [C_04496 event](reference/com/moonsworth/lunar/client/p_67/p_10/p_67/C_04496.java.txt),
  [C_01868 cosmetic helpers](reference/com/moonsworth/lunar/client/p_03/p_66/p_23/C_01868.java.txt),
  [C_01858 cosmetic consumer](reference/com/moonsworth/lunar/client/p_03/p_66/p_23/C_01858.java.txt),
  [C_01941 direct-hook consumer](reference/com/moonsworth/lunar/client/p_10/p_10/p_10/C_01941.java.txt).
- [C_00348 state delegation](reference/com/moonsworth/lunar/p_23/p_45/p_20/p_10/p_23/C_00348.java.txt),
  [C_00471 native interface](reference/com/moonsworth/lunar/p_23/p_45/p_20/C_00471.java.txt),
  [C_02748 color helper](reference/com/moonsworth/lunar/client/p_54/C_02748.java.txt).

Original owner:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRCICCIHHCRCROOIHHCIIHRHOIHOOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Authoritative research root: `D:/Lunar-Client-SRC-deobf-work-20261202`.

## Implemented algorithms and options

[GlintColorizer](src/main/java/dev/lunarmodules/modules/glintcolorizer/GlintColorizer.java)
defaults to disabled. `showGlint`, `useLunarEquation`, `overrideItemGlint` and
`overrideArmorGlint` default true. `itemGlintLunarColor` / `armorGlintLunar` default
to -865854977; `itemGlintVanillaColor` / `armorGlintVanilla` / hidden `glintColor`
default to -8372020. Every color has chroma=false, speed=40 in [1,100], type=WAVE.
The UI condition predicates expose show-glint and equation dependencies.

- Render events are priority **115** and preserve kind, callback, native `C_00576`
  model, entity, `C_00468` item state, context predicate, partial ticks and cancellation. Already cancelled
  events return. `showGlint=false` cancels before context inspection. Native
  `context.m_01393()` and absent callbacks leave drawing to native hooks. ITEM/GUI
  override and player-interface-only EQUIPPED_ARMOR override are distinct.
- `nativeGlintAllowed` ports `C_04496.m_24948`: absent shader integration allows;
  otherwise require no active shader shadow pass and custom-item useGlint (default
  true when that optional service is absent). Apply this at the original native
  event-emission hook, separately from the owner's event callback.
- Item drawing uses two actual texture-matrix passes: scale 8 or .125 for the
  explicit special predicate; separate system-time reads modulo 3000/4873, divided
  by period and scale; X translations with opposite signs; Z rotations -50/+10.
  Draw callbacks receive the exact selected packed color. State commands preserve
  texture/model-view selection, push/pop, blend/depth-mask/function order and restore.
- Armor drawing uses two layers at scale `.33333334f`, Z rotations `30-i*60`,
  Y translation `age*(.001f+i*.003f)*20f`, normalized RGB multiplied by `.76f`,
  unscaled alpha, and color reset after each draw. The event draws with callback
  argument -1; age is entity ticks plus render-context partial ticks.
- Lunar darkening alpha is `(int)((1-brightness*brightness)*255)*inputAlpha/255`.
  Only values **greater than 10** add the dark phase. Its separate blend is
  `(ZERO,ONE_MINUS_SRC_ALPHA,ZERO,ONE_MINUS_SRC_ALPHA)`. Additive phase uses
  `(SRC_ALPHA,ONE,ONE,ONE)` normally; the special branch rebinds the original texture,
  uses `(SRC_ALPHA,ONE)` and integer-halves input alpha. Vanilla equation uses
  `(SRC_COLOR,ONE)`, or the same special `(SRC_ALPHA,ONE)` plus half alpha.
- Dynamic image conversion iterates X then Y, computes truncated mean of RGB
  ignoring input alpha, and writes either mean into all ARGB channels or mean-alpha
  with white RGB for the special predicate. Real `ImageIO` decoding and pixel
  construction remain portable; no generated substitute image is used for a
  missing vanilla texture.
- The <=5 cosmetic helper stays specialized: scale .25 and one scrolling matrix
  for the lunar helper, two scrolling matrices for its vanilla companion. Cosmetic
  vanilla uses `(SRC_COLOR,ONE,ONE,ZERO)`, and `new Color(int)` deliberately makes
  its picker color opaque. The companion applies that color before setup, as
  `C_01858.m_08276` does. Cosmetic lunar sends raw packed colors to the supplied
  consumer; native consumers must preserve their own `Color(int)`/mesh semantics.

## Versions, state and native boundaries

`Version.sourceMcVersion` preserves numeric source gates. Base vanilla texture is
`textures/misc/enchanted_item_glint.png` below 16 and
`textures/misc/enchanted_glint_item.png` at/above 16. The unknown equality predicate
is retained literally as `equalsX00011IOOHHIHIRCOIRRCRROCHIOHIHHRCCH`; it is **not**
guessed from a version label. The cosmetic alpha-halving condition is separately
`MC_VERSION == 0`. Cosmetic methods reject versions above 5.

Share one `TextureState` per native runtime to represent source static fields.
The first lookup latches `attempted` before accessing the resource. Missing resource
or caught stream/ImageIO exception sets the dynamic identity to null. Native resource
lookup failures propagate outside the catch. An ImageIO null result fails later
outside the catch, preserving that source distinction. The native load boolean is
ignored. Source code does not close the resource stream; `Textures` owns it.
An enabled <=5 resource-reload subscription clears **only** the attempt flag. It
does not recover a null identity: a later decode can submit to a null native target.
The required texture backend must expose the target's actual error behavior.

Disable/reset does not release or reinitialize the shared texture state. `close`
disables this owner. `TextureState.close` is an explicit portable runtime-disposal
operation, not an invented source reload transition; its owning backend releases
the last uploaded identity once. Native texture-manager replacement semantics
remain with `Textures.loadTexture`. Do not reuse a disposed runtime holder.

`Backend.execute` receives sealed, typed commands with actual operands. These five
source primitives end at unimplemented native `C_00471` methods:

| Command / C_00348 method | Required native method |
| --- | --- |
| M_01252 | `m_01610()` |
| M_01245 | `m_01603()` |
| M_01241 | `m_01598()` |
| M_01240 | `m_01597()` |
| M_01247 | `m_01604()` |

They are kept as required calls in order, not guessed GL toggles. Numeric blend,
depth and matrix modes are resolved from the copied enums. C_00424 supplies
transforms and color delegates; GL11 texture filtering/raw matrix calls retain
their separate identity. The native implementation, version event/mixin sites,
model/armor/cosmetic mesh drawing, resource manager and GPU are not present.
The draw callback owns the model and its version-specific packed-color handling.
`nativeGlintColor` exposes the hidden getter for newer native hooks, without
fabricating their absent compositor. Missing required backends fail on use.

WAVE/SHIFT evaluation uses shared `ChromaColor`, source/replay nanoseconds and
scaled dimensions. Scrolling uses the separate native system-millisecond provider;
do not replace it with the chroma clock. There is no added HUD-preview gate.
`save/load` use portable flattened `Properties` keys, preserving original names,
stored ARGB and chroma settings. Missing keys retain state. This transport does
not claim compatibility with Gson containers, old migrations, Apollo services or
UI construction. `resetOptions` restores settings and disabled enablement only.

[Resource request](evidence/resource-request.json) preserves the two external
vanilla texture identities already captured by coordinator inventory. Their hashes
are unknown because the target game resources are external. The bundled
`assets/lunar/legacy_enchanted_item_glint.png` is not selected by these owner
methods and is not substituted. The dynamic texture has no static asset hash.

## Verification

[Standalone tests](src/test/java/dev/lunarmodules/modules/glintcolorizer/GlintColorizerTest.java)
verify source hashes and original mismatch evidence, complete item command order,
special transforms/half-alpha, armor float operands/color restoration, darkness
10/11, real synthetic-fixture image conversion, texture failure/reload states,
native-error boundaries, event gates, cosmetic paths, clocks and configuration.
Fixtures are derived from source operands; they do not load original classes.

Selected-three build command and archive/isolated compilation procedure are in
the [particle module README](../particle-changer/README.md). From this directory,
run the public test main with the selected build's classes and test-classes paths,
`-ea -Djava.awt.headless=true`. [Durable receipt](evidence/verification.json) records
module-working-directory and extracted-archive executions. JDK modules are
`java.base` and `java.desktop`. No native/client execution, downloaded assets,
paired frames or pixel-parity claim are part of verification.
