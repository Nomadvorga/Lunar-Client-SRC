# Direction HUD portable implementation

`src/main/java/dev/lunarmodules/modules/directionhud/DirectionHud.java` implements
all four original styles and the actual normal/round marker projection branches.
Shared dependencies are `HudCanvas`, `HudPlacement`, `Anchor` and `HudColor`.
`CompassCanvas` adds the texture, rotation, triangle, circle, avatar and external
icon primitives needed by this composite HUD. There is no Minecraft dependency.

The exact inventory owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

Its mapped source is
`D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_16/DirectionHud.java`.
Renderer siblings are `C_03100` (normal), `C_03109` (legacy), `C_03107`
(simple), `C_03101` (round compass); `C_03108` defines marker-position options.
[evidence/source-map.json](evidence/source-map.json) includes exact original
owner/method/descriptor mappings and source SHA-256 values. Fresh original
disassembly is in `evidence/*.javap.txt`; source JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Source / method | Original owner/method evidence | Implemented behavior |
| --- | --- | --- |
| `DirectionHud`, 31–50, 96–115 | `direction.javap.txt` constructor/style switch | Exact defaults and style dimensions |
| `DirectionHud$C_03104.<init>`, 149–150 | Original nested `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` constructor; offset proof D1 in `HUD-MODULE-OFFSETS.md` | `(0,17,TOP_CENTER)` |
| `DirectionHud$C_03104.m_15191`, 159–179; `m_15193`, 183–193 | Source and `direction.javap.txt`; HUD offset D1–D3 | View/player/zero yaw selection; background/border except legacy; preview/tab gate |
| `C_03100.m_15587`, 34–102 | Original sibling `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; `normal.javap.txt`, D4 PCs 9–380 | Heading text/triangle and three faded atlas strips, exact float U arithmetic and bold/shadow atlas rows |
| `C_03100.m_15588/m_15589/m_15590`, 105–190 | Same owner, overloaded original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; `normal.javap.txt` | One-wrap strip projection; category-specific offsets; teammate span width-4 and original width/2 threshold; live skin versus remote avatar; external icons |
| `C_03109.m_15587`, 12–30 | `C_03109.javap.txt`, original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Legacy yaw index floor/mask, dual atlas passes, opaque direction tint and left-aligned marker bars |
| `C_03107.m_15587`, 12–21 | `C_03107.javap.txt`, D6/D7 | Eight direction labels and exact width/height/font centering |
| `C_03101.m_15587`, 25–73 | `compass.javap.txt` | Round base, yaw-rotated pointer and view-entity-only marker pass |
| `C_03101.m_15598`, 112–119 | Original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, D8 PCs 12–97 | Radius `(width/2-2,height/2-2)`, atan2 and quantized sine/cosine projection |
| `DirectionHud.m_15603/m_15604`, 123–140 | `direction.javap.txt` | Waypoint module/visible/shouldRender gates, self removal and nullable-team matching |

The exact IDs are `DIRECTION_HUD`, styles `normal/legacy/simple/realCompass`,
and marker positions `ABOVE/BELOW/NONE`. Enabled defaults true. Settings retain
normal style, width `280` in `168..448`, scale `1` in `0.25..5`, thickness `0.5`
in `0.5..3`, background/border/tab/shadow/bold false, marker/value true, white
direction/marker colors and background/border `1862270976/-1627389952`.
Teammates and waypoints default ABOVE, external markers BELOW; all three round
category booleans default true. Size is normal `(width,29)`, legacy `(65,12)`,
simple `(24,24)`, round `(128,128)`. `Frame.scaleDivisor` and
`positionGridFactor` retain inherited scale and position rounding inputs.

Normal deliberately uses marker-position options rather than the round style's
show-category booleans. Waypoint/external offsets are `-4/33`, teammates `-10/29`.
Its teammate line is the original vertical-line helper's `[y+4,y+26)` interval.
Round marker projection uses view-entity position; normal uses player position.
The round marker pass returns before provider access if the view entity is absent.
Trigonometry preserves the source's 8192-entry cosine table, truncating index,
wrap/sign and shifted sine; it is not replaced by exact `Math.sin/cos` projection.
Optional `HudColor` effects retain marker/direction sampling positions,
per-character chroma and background/border gradients.

The coordinate audit follows the scale-only dispatch in `C_04309.m_24295`,
lines 277–284. Normal, legacy and simple draw with actual absolute X/Y. Simple
centering retains `x + width/2 - stringWidth/2` and
`y + height/2 - fontHeight/2 + 1` in source order. Normal retains its absolute
strip/marker coordinates and bridge-returned chroma advances. The round compass
preserves `C_03101`'s explicit origin translation, center translation, rotation
and negative-center translation before drawing its pointer at `(0,0)`. Its
marker pass has its own origin/center translations. External icons in both styles
preserve their own source translation and invoke the icon painter at `(0,0)`.

Background sampling keeps `(x+width)+y` and `x+(y+width)`. Animated borders
materialize `x0=x-b`, `y0=y-b`, `x1=x+width+b`, `y1=y+height+b`, then sample
`x0+y1`, `x1+y1`, `x1+y0`, `x0+y0` exactly as `C_02748.m_12807/m_12803`.
Border geometry retains `C_02046.m_09606`'s independently calculated endpoints.

`MarkerProvider` is required whenever selected normal/round content can need
markers. It must explicitly provide disabled/empty categories when appropriate;
absence throws instead of fabricating waypoints or teammates. Its records retain
waypoint visibility, team membership, live player versus advertised position,
skin availability, team/party supplements and external icon identity. Missing
remote position follows the source's normal-skip/round-required distinction.

The four original compass resources are referenced as
`lunar:icons/compass-modern.png`, `compass.png`, `round-compass.png` and
`round-compass-pointer.png`. The coordinator supplies hash-checked assets in
`modules-deobf/resources/assets/lunar/icons/`; this module neither downloads nor
duplicates them. A zero atlas size in the texture request selects the original
legacy 256-atlas helper. Corner-color order is TL/TR/BR/BL. The adapter must
implement texture filtering, original 30-segment disk geometry, avatar borders,
skin/head layers and external icon geometry. These services are explicit required
methods, not empty fallback renderers. Runtime GL state, asset upload, user lookup,
network delivery, module lifecycle, JSON and GUI registration are host boundaries.
No actual game/client/native code or network was executed during verification.

Run the shared offline builder for `coordinates`, `direction-hud`, `f3-display`.
`DirectionHudTest.main` verifies heading boundaries/wrap, exact modern UVs,
atlas row selection, marker filtering/offsets, legacy passes/bars, simple font
centering, round cardinal projection, tab/preview gates, explicit provider failure,
outside borders, effect sampling, scale/grid handling and matrix restoration.
Fractional font/coordinate regressions record raw font calls, bit-exact centering
and color samples, quantized chroma advances, all four styles, texture/marker
coordinates and the complete round-compass/external-icon transform sequences.
