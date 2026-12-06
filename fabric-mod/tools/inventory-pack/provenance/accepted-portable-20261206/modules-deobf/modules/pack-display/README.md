# Pack display

Portable Java 17 resource-pack selection, description/formatting and composite
HUD painting. Main class:
`dev.lunarmodules.modules.packdisplay.PackDisplayModule`. The same owned directory
also implements the original `SHADER_PACK_DISPLAY` child in `ShaderPackDisplay`.

The exact selected source is
`com/moonsworth/lunar/client/p_62/p_09/p_77/PackDisplay.java`, SHA-256
`b7d91fc7c331a80ce05dd9435ea7bc1f83e6342ed7c33305dc2fee41dd8ca0d7`.
Original owner:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCOROIRCCIOOIOHIOICHOHIHCRIRRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
[reference/](reference/) retains unchanged selected source and shader-child
source, inventory, ledger and original/member mappings. `original.javap.txt` and
`original-children.javap.txt` are static output from the authoritative original
JAR, including nested renderers and enum IDs. Selected PackDisplay is VERIFIED;
the child has its own mapping and reference source.

The shared `p_13.p_45.C_02046` source unit has overall MISMATCH status in the
batch-01 manifest. The specific texture helper methods used here were checked
against fresh original bytecode: `m_09553` retains the version-30 integer blit
branch, and `m_09554` multiplies its radius by two and delegates to full-texture
`m_09549`. `m_09606`'s original bytecode confirms thickness times two. The used
original helper excerpts are retained as `reference/render-helpers.javap.txt`.
The original shared source and complete helper bytecode remain available through
`../../reference/batch-01/manifest.json`.

| Source owner / method | Behavior |
| --- | --- |
| `PackDisplay.<init>`, `m_14963`, `m_17799` | Disabled default; initialize default thumbnail; refresh on enable, pack event and order change; FIRST takes the last element of all-selected packs, LAST keeps the provided selected pack. |
| `PackDisplay.m_17800` | Register each supplied image under `pack-display-thumbnail`, otherwise use the initialized default texture from `default-pack-display-thumbnail`; absent default image logs the exact warning and leaves no texture. |
| `PackDisplay.m_17801` | `textures` uses translated defaultDescription; other packs request actual description wrapped at 256px and converted to legacy lines; IOException/null descriptions stay null. `vanilla` is special for the title only. |
| `PackDisplay.C_03355.m_15191` | Original title, literal case-sensitive all-occurrence `.zip` removal, bracket/background rule, description-width measurement before filtering, hidden-description reserved space when moveTitleDown=false, 4px padding, icon square equal to total height, border, shadow and title/description painting. |
| `PackDisplay.C_03355.m_17806` | Lowercase-only style removal; FULL strips only `(?i)§[0-9A-F]`; WHITE_ONLY leaves legacy codes for the font; resets remain. |
| `p_54.C_02748.m_12796`, `m_12797`, `m_12801`, `m_12805`; `p_13.p_45.C_02046.m_09554`, `m_09606`, `m_09607` | Font return-position handling and shadow correction, per-glyph chroma, alpha floor 4, background sample endpoint quirk, full-height thumbnail, outside border with twice configured thickness and gradient interpolation. These policies live in local `PackPainter`; composite rendering does not use an ordinary scalar text layout. |
| `ShaderPackDisplay.C_03356.m_17814`, `m_15193`, `m_15191` | Primary shader API wins even when its pack-none sentinel is selected; secondary `(off)` sentinel; preview/showIfNoShaders gates; translated fallback/prefix; `+` to space and `.zip` removal; original composite geometry. |

Exact parent defaults: `packIcon=true`, `packDescription=false`,
`packExtension=false`, `packOrder=FIRST` (`first`),
`titleReplacement=WHITE_ONLY` (`white_only_text`), `textColor=-1` (UI translation
`titleReplacementColor`), `descriptionReplacement=NONE` (`none`),
`descriptionReplacementColor=-1`, `moveTitleDown=true`, and all five `keep*`
style flags true. The other enum IDs are `last` and `full_text`.
Both HUDs start at `(0,0,TOP_RIGHT)`, size ranges
`(minHeight=12,height=24,maxHeight=64,minWidth=60,width=100,maxWidth=300)`.
The shader child is independently disabled; `displayPrefix` and
`showIfNoShaders` are false. Inherited HUD defaults come from shared
`HudSettings`; the original custom layout uses backgroundHeight but ignores
static-background width/height switches and backgroundWidth.

`Pack` provides the actual name, optional `BufferedImage`, and actual bridge
description/font wrapping conversion. The module always supplies wrapping width
256. `Services` registers dynamic textures and provides original translations
and logging. The texture manager owns **every registration**: original refresh
does not delete, close, deduplicate or release the preceding image. The portable
module preserves that lifetime. The actual host texture manager must manage its
own resource scope; no invented release callback is hidden in refresh or disable.
Null selection is an invalid integration input, matching `m_17800`'s dereference;
the default/vanilla resource pack must be represented by a real `Pack` object.

Use `setEnabled` to refresh on enable, `setOrder` for order changes, and `refresh`
for resource events. Direct settings edits require the corresponding refresh
when they change selection. `render` provides enabled gating and shared mover
placement using the preceding frame's dimensions (initially zero), then stores
the newly measured size. `renderAt` provides the source custom-renderer entry for an existing
mover. Shader `renderAt` similarly expects the caller to gate its independent
enabled state and its parent before invoking it, as the original event/mover
framework does. A null shader layout represents hidden output and zero mover
dimensions. No shader module is created outside this owned directory.

`Canvas.legacyText` must interpret legacy colors/styles, measure the real font
and return its actual ending x, including the original shadow advance. WHITE_ONLY
is achieved through the source's base-color/font behavior, so a plain text-only
canvas is insufficient. `Canvas.texture` draws the entire supplied texture with
full normalized UVs. Shared `HudColor` effects support source chroma; the parent
title has its own effect field. Description deliberately uses its stored base
color, since source `get()` ignores chroma rather than calling `m_12771`.
Gradients require a real
`HudCanvas.gradient` implementation when the corner colors differ; the shared
default throws explicitly in that case.

Remaining external boundaries are the actual game resource/texture manager,
Adventure-to-legacy description conversion and font wrapping, translations,
shader-provider lookup, lifecycle/configuration adapter and renderer backend.
No pack names, descriptions, images or shader state are manufactured. Verification
does not claim visual parity on a running Minecraft client.

Run from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('saturation','pack-display','horse-stats') -OutputRoot ./modules-deobf/modules/saturation/.build/offline
```

`PackDisplayModuleTest` has fixed source-derived fixtures for ordering,
registrations/fallback lifetime, null/IOException descriptions, special names,
hidden descriptions, style/color modes, font-shadow positions, formatting-only
titles, animated glyph colors, borders, anchors, and both shader-provider paths.
The animated border regression checks exact IEEE-754 sample bits at fractional
coordinates for both pack and shader rendering. It retains `m_12807`'s four float
bounds before `m_12803` adds `x0+y1`, `x1+y1`, `x1+y0`, and `x0+y0`; the previous
chained sums fail this fixture at two corners. Both renderers use the same local
`PackPainter.background` helper.
Final output is retained in `verification/`. No original client classes execute.
