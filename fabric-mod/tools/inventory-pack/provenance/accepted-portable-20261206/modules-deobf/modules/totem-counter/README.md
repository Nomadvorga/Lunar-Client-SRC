# Totem Counter

Java 17 entry point: `dev.lunarmodules.modules.totemcounter.TotemCounterModule`.
Original IDs `TOTEM_COUNTER` (disabled by default) and its owned
`TOTEM_COUNTER_HUD_CHILD` (enabled by default, subject to the parent/version).
Includes the inventory/icon HUD child as well as per-entity pop counters and
the name/tab rendering paths.

The main original owner is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHICRHICCCHHHHCHIRORCOHIOIOOOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`,
mapped to `com/moonsworth/lunar/client/p_62/p_09/p_32/TotemCounter`.
The main unit, HUD child including nested renderer/enum, and examined event
types are `VERIFIED`. Exact original owners and ledger allowances are in
[refs/owners.tsv](refs/owners.tsv) and [refs/ledger.tsv](refs/ledger.tsv);
unchanged mapped source copies and original `javap -p -c` output are alongside.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Shared evidence has qualified source status: `C_04338` is `MISMATCH`
only in `m_24437`'s error-message string concatenation (29 versus 28
instructions), outside the painter paths used here. `C_02046` is also
`MISMATCH`; the used `m_09606` border arithmetic was checked against
[original disassembly](refs/C_02046.javap.txt), including the initial
`fconst_2; fmul` outward expansion. `C_04309` is `COMPILE_ERROR` because two
decompiled anchor switches are not exhaustive; its used push/scale dispatcher
was independently checked in [original bytecode](refs/C_04309.javap.txt).
Source copies/disassemblies remain evidence, not compiled dependencies of this module.

| Evidence, mapped method names | Recovered behavior |
| --- | --- |
| [TotemCounter](refs/TotemCounter.java.txt), fields/constructor/`m_14855` | showNametag/showTabList/showForSelf/countColor true; separateNametag/renderFirst/flip/showPrefix false; prefixColor -171; reset keybind KEY_NONE. renderFirst UI depends on separateNametag; prefixColor UI depends on showPrefix. |
| `m_16339`, `m_16340`, `m_16341`, `m_16342`, `m_16338` | C_04538 increments its entity UUID, with Java int arithmetic; chat reset checks the exact four case-sensitive win substrings after formatting removal; C_04380 and C_04518 clear all counters; manual/keybind reset always clears, with the exact success message only if a local player exists. Disable itself does not clear counters. |
| `m_16345`, `m_16346` | Nonzero pop counts have a leading minus, count/inventory palettes run in opposite directions at 0..2,3..4,5..6,7..8/default; countColor false produces white. Source's unusual singular rule applies only for nonzero count <= 1 with flip=true. Separator color is 0xAAAAAA; prefix RGB masks alpha. |
| `m_16343`; [C_04494](refs/C_04494.java.txt) | Ignore cancelled/empty/nonplayer tags, respect self/nametag gates and presence in map. Inline prepend/append depends on flip; separate tag inserts at start/end according to renderFirst. Selected-name replacement uses existing component index or index 0 fallback, preserving other lines/components. |
| `m_16344`; [C_04412](refs/C_04412.java.txt) | Tab self/visibility gates; always use separator, never prefix; replace current component and mark changed. Original rich name components remain intact in composites. |
| [TotemCounterHudChild.m_16328](refs/TotemCounterHudChild.java.txt) | Scan main, armor and offhand inventories, skip nulls, compare totem item identity, sum complete stack sizes. |
| Child `C_03185.m_15191/m_15366` | Defaults iconMode/showPrefix=true, type=count, flip=false. Icon branch is 24×24 with background/optional border, item at x+4/y+3.5, count at bottom-right with z+500 and embedded colors. No player falls through to text `Totems`. Text branch supports prefixes, brackets, background/static dimensions, shadow and border. |
| Shared `C_04338.m_15191/m_19109/m_15365/m_19110` | Text background default 64×18 (HudSize 10,18,22,50,64,80); dynamic padding 8; centered text y=height/1.88-fontHeight/2+.5. Brackets appear only with background disabled. |
| [C_02748.m_12796/m_12797](refs/C_02748.java.txt), [original bytecode](refs/C_02748.javap.txt) | Icon text serializes through the native component renderer, measures the resulting legacy string, and draws it whole when chroma is off. Chroma strips only the source formatting regex, iterates UTF-16 chars, samples each at current cursor+y, floors alpha at 4, uses the font's returned endpoint, then subtracts 1 per char if shadowed. |
| `C_02748.m_12801/m_12802`, `C_02046.m_09605` | Background samples are `(x+width)+y` and `x+(y+width)`, including the source's width-for-height quirk and float association. Both samples remain separate clock reads. Geometry keeps the actual height and the source triangle split. |
| `C_02748.m_12805/m_12806/m_12807/m_12811`, `C_02046.m_09606/m_09607`, `C_04929.m_26627` | Animated border samples use the current renderer bounds expanded by one option thickness; the draw geometry expands by twice that thickness. Four source samples retain their array order. Vertex colors use clamped normalized-float interpolation and channel rounding; each strip retains the source triangle diagonal. Non-chroma `m_12807` uses configured `get()` without sampling the effect. |
| [C_04309 dispatcher](refs/C_04309.java.txt), [C_00148.getTextContentForRendering](refs/C_00148.java.txt) | Dispatcher pushes/scales without translating the origin. Only the item's x+4/y+3.5 and the count's z+500 translations are explicit. Opaque component serialization, styles, translations and native font metrics remain required Canvas primitives. |

`HudSettings` retains the child and inherited option defaults. Default placement
is x=10/y=10, bottom-right, scale=1 (allowed scale .25..5). The caller supplies
the shared mover's unscaled anchor coordinates and effective scale in
`HudFrame`; the module applies that scale before emitting absolute-coordinate draws.
It does not translate by the frame origin. The local
Canvas is necessary because this HUD uses colored components, an item renderer,
item lighting, and a depth translation. Background/border are actual primitives;
the border expands outwards by twice borderThickness, following original
`C_02046.m_09606`. Default border/background colors and shadow are preserved.

`decorateNametag`/`decorateTab` implement the original event mutations, including
all visibility guards. `renderNametagLine` and `renderTab` paint the resulting
components using the exact coordinates/transforms supplied by the existing
name/tab renderer, without guessing spacing, camera rules or player-list
layout. Do not decorate the same event twice. `Component` can wrap a foreign
rich name; `Composite` preserves that object, styles and order. `legacyString`
must implement native `C_00148.getTextContentForRendering` for that whole object,
and `stringWidth` must use the serialized legacy string's font metrics. These
methods are required for accurate icon-count placement even with the solid default;
rich text keeps `textWidth(Component)` and native `component` drawing. The
text-mode component branch continues to draw with base color -1 and ignores
the icon text color/chroma. Prefix color still reads configured `get()`.

`SOLID_HUD_COLORS` remains the default. The optional
[PortableHudColors](src/main/java/dev/lunarmodules/modules/totemcounter/PortableHudColors.java)
implements the known color algorithms locally, using shared `HudColor` and
`ChromaColor` for WAVE/SHIFT sampling. Its constructor accepts effects in
background, border, icon-count, bracket order; each null effect keeps the
configured solid value. Pass it to `render(canvas, frame, colors)`. Construct
shared chroma values from the source's configured speed, alpha, saturation,
brightness, resolution and nanosecond clock. No animation or interpolation
algorithm is delegated to a native adapter.

`Canvas.gradient` receives absolute left/top/right/bottom endpoints, TL/TR/BR/BL
vertex colors and the source triangle diagonal. `drawLegacyString` must return
the actual font endpoint, including native rounding/shadow behavior; the portable
renderer owns the source's per-glyph correction. Unsupported nonuniform gradient,
serialization, string measurement and endpoint primitives fail explicitly.
No opaque rich component is flattened to `plainText` to guess styles or spacing.
The contextual `HudColors.border(..., HudBounds)` retains the source bounds
separately from draw geometry. The module passes newly measured dimensions before
painting, so switching between icon and text does not use the previous mode's bounds.

Fidelity boundaries: the minimum-version gate is the external
`m_26560(X_00011.IOICHIHHHICOROCCROOCCICHIIOHHH)` predicate. Its enum implementation
is absent from the JAR, so construction requires a `VersionGate` supplied by
the host. There is no guessed threshold. The classfile reference scan found
only the pop event and TotemCounter consumer, with no concrete C_04538 producer;
no entity-status packet number is assumed. C_04518 is also consumed by the
death statistic updater; its event remains the explicit integration trigger.
See [producer-consumer references](refs/producer-consumer-references.tsv).
Inventory item classification, event dispatch and concrete rich font/item
rendering remain required host services. Color configuration values, clock and
resolution are typed inputs to the shared portable samplers. Global
visibility/mover placement and its background-size callbacks belong to the shared
layer; `HudFrame` contains the source's already resolved position. No live
client/GPU visual comparison was run.

Run `pwsh -File ./verify.ps1` to compile Java 17, run
`TotemCounterModuleTest` and `PortableHudColorsTest`, and package
`build/totem-counter.jar`. The script compiles the two shared color sources into
module-local `build/shared`; the module JAR itself contains only module classes.
Use it with the shared core classes, or use the combined offline-builder JAR.
Tests cover
every palette boundary, sign/pluralization quirks, separate/inline/self/tab
visibility, cached name semantics, all reset triggers, three inventory groups,
icon/light/depth positioning, text/background/bracket/border branches and the
required version gate. Animated-color fixtures also check WAVE/SHIFT, separate
sampling/drawing bounds, source color order/triangle diagonals, exact alpha
floor, UTF-16 segmentation, native font endpoints, fractional absolute origins,
distinct legacy/rich widths and source float grouping. Only portable classes execute.

Verification on 2026-12-04: **178 module checks passed** (95 counter/HUD checks
plus 83 portable-color/spacing checks); separate artifact
`build/totem-counter.jar` in the original checkout. The coordinator offline
build also passed all **5 suites, 0 failures** with these three modules and the
shared renderer. Its report is
`../titles/build/integrated/runs/20261204-182619-765909ed/result.json`.
