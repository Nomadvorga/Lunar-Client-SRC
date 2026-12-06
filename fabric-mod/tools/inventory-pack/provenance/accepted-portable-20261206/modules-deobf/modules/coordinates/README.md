# Coordinates portable implementation

`src/main/java/dev/lunarmodules/modules/coordinates/Coordinates.java` implements
the aggregate HUD, all six individually movable children, numeric formatting,
direction signs, biome colors, copy-action result and visibility rules. It uses
Java 17 and the shared `HudCanvas`, `HudPlacement`, `Anchor` and `HudColor` APIs.
It does not import Minecraft or execute original classes.

The inventory owner is exactly:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

The mapped source is
`D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_60/Coordinates.java`.
The remaining three units in that package are the ordinary child (`C_03282`),
direction child (`C_03280`) and biome child (`C_03278`).
[evidence/source-map.json](evidence/source-map.json) records every original owner,
method name and descriptor in the package and SHA-256 of each selected source.
The original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The adjacent `*.javap.txt` files were generated from `lunar-original.jar` using
`javap -c -p -s`; no original class was loaded or run.

| Source method / lines | Original method evidence | Implemented behavior |
| --- | --- | --- |
| `Coordinates.<init>`, 31–56; `m_14854`, 65–66 | `coordinates.javap.txt` constructor and child list | All option defaults, `(10,24,TOP_LEFT)`, order X/Y/Z/C/Direction/Biome, enabled default true |
| `m_17137(double)`, 110–117 | `HRHHIHCRCCIORIOOIIHROOIIRHIOHH(D)Ljava/lang/String;`, PCs 13–37 | Floor integer display; decimal mode casts `value*100` to **int**, then divides by 100.0, including saturation and negative-zero suppression |
| `m_17138(float)`, 120–126 | `RCIHRICOHHRRCHICIICHOHCCIROROH(F)Ljava/lang/String;`, PCs 48–81 | Wrapped yaw and eight 45-degree sectors with 22.5-degree boundaries |
| `Coordinates$C_03277.m_15193`, 178–194 | `aggregate.javap.txt` boolean gate | Individual/chat gates and zero size when no child is enabled |
| `Coordinates$C_03277.m_17156`, 196–420 | Original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` aggregate draw; `aggregate.javap.txt` | Horizontal and vertical layout, punctuation, labels, independent colors, direction positioning/signs, biome and previous-frame background dimensions |
| `C_03282$C_03283.m_15191`, 142–176 | `C_03282-C_03283.javap.txt` | Per-child background/brackets, padding 4/2, bracket allowance 9, baseline `height/1.88-fontHeight/2+0.5`, bridge-returned text advance |
| `C_03280$C_03281.m_15191`, 73–152 | `C_03280-C_03281.javap.txt` | Separate cardinal/axis-sign blocks, conditional zero size and source's X-color use for both individual axis signs |
| `C_03278$C_03279.m_17162`, 49–50 | Mapped source; inherited painter disassembly | Biome preset-color selection; even individual preview asks for the live biome color when preset is enabled |
| `Coordinates.m_14855`, 82–89 | `coordinates.javap.txt` copy callback | Replay/world gates, truncating player **Y** copy text and exact notification |

Settings retain `showWhileTyping=true`, `textShadow=true`, `background=true`,
`border=false`, thickness `0.5` in `0.5..3`, colors `1862270976/-1627389952`,
`mode=vertical`, `copyCoords=KEY_NONE(0)`, and false individual/decimal modes.
Every child starts enabled with label/text white, label visible and its own
`(0,0,TOP_LEFT)` placement. The direction child's cardinal/sign options and the
biome child's preset color start true. Inherited child static-background options
are retained as settings, but the specialized child painter ignores them exactly
as the source does; its declared size tuple is `(10,10,10,0,0,0)`.
Scale is `1`, with option range `0.25..5`. `Frame.scaleDivisor` represents the
inherited scale policy; `positionGridFactor` requests the original grid rounding.

`GameProvider` supplies player X/Z, bounding-box minimum Y, player Y separately,
view yaw, genuine renderer counts, event-refreshed biome name/color and the biome
label translation. Selected live C/biome/translation content throws explicitly
when its service is missing. Original preview X/Y/Z/C/Direction strings are used
only for the preview branch. Aggregate preview biome remains resource-derived.
Horizontal biome omission, aggregate direction-affect behavior when the Direction
child is disabled, and the aggregate's previous-frame background size are retained.
Individual direction uses player yaw; aggregate direction uses view yaw with a
player-yaw fallback. Colors support optional `HudColor` effects, source sampling
positions, per-character chroma advances and outside borders of thickness*2.

The coordinate audit follows `C_04309.m_24295`, lines 277–284: the dispatcher
pushes and scales, then passes absolute X/Y to the painter. The aggregate draws
its background at those absolute coordinates using its previous published size,
then applies the translation present in `Coordinates$C_03277.m_17156`, line 213,
for local text and local chroma samples. Each independent child instead draws its
background and text at absolute coordinates with a scale-only outer push. Its
label/bracket advances use the font bridge's absolute returned end coordinate;
direction signs center as `(absoluteX + width/2) - stringWidth/2`.

Background color sampling preserves `(x+width)+y` and `x+(y+width)` from
`C_02748.m_12801`. Animated borders materialize `x0=x-b`, `y0=y-b`,
`x1=x+width+b`, `y1=y+height+b` before sampling `x0+y1`, `x1+y1`, `x1+y0`,
`x0+y0`, following `m_12807/m_12803`. Border geometry separately retains the
endpoint arithmetic of `C_02046.m_09606`; expansion is `2*b`. Ordinary child
width is measured from the complete label/value string, while the direction
child retains its separate measurements and additions. Placement uses prior
dimensions before each painter publishes its new dimensions.

The portable renderer emits drawing commands, not pixels. A host must supply font
metrics/end-coordinate behavior, matrix operations and gradient quads. Font
rounding depends on `HudCanvas.drawText`; adapters must return the original font
bridge's end coordinate. The enclosing module registry, effective enable/override
lifecycle, GUI option visibility, JSON serialization, key dispatch, clipboard IO
and biome-event subscription remain host responsibilities. `copyAction` returns a
typed result so this implementation never accesses a system clipboard. None of
those host integrations is silently simulated.

Run from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('coordinates','direction-hud','f3-display')
```

`CoordinatesTest.main` exercises source-derived floor/truncation/saturation,
sector boundaries, preview/live values, layouts, child signs, previous dimensions,
provider failure, copy gates, exact border expansion, font bridge advance, color
sampling, scale/grid transforms and restoration after a drawing failure. Fractional
font/coordinate fixtures additionally record raw font inputs, quantized returned
advances, both aggregate translations, all six independent children, previous-size
right anchoring and bit-exact background/border samples. See the
builder's unique `build/runs/<run>/result.json` and suite log for verification.
