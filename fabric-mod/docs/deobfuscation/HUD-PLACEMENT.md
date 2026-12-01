# HUD anchors, offsets and the render transform

Reviewed against the supplied readable source and original `javap -c -p` Code on
2026-10-18. This is a recovery of the **common placement calculator**, plus a
focused FPS/Coordinates port correction. It is not a claim that every module's
HUD, mover, defaults or conditional render path is implemented.

## Exact source and bytecode identities

The following source names are relative to
`../decompiled/render-complete/readable/` from the project root. Define the
literal JVM owner prefix:

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
G = com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

Append `/suffix.java` for the readable file, `/suffix` for the owner:

| Owner suffix under H | Readable lines | Reviewed role |
| --- | --- | --- |
| `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | 15–24, 40–52 | Ten anchors, exact IDs and lookup; bottom-center L/R use horizontal RIGHT/LEFT respectively |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | 45–52, 72–110, 131–188 | Initial offsets/anchor, effective scale, position cache, X/Y formula |
| Same | 208–236, 290–297 | Properties vs persisted position, load semantics, scale-first rendering |
| `HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | 65–111 | Scaled dimensions, scale-normalization policy hook and position contracts |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | 40–63 | Component cache/dimensions, chat-only mouse coordinates, draw and overlay flush |

Original `H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` Code confirms:

- X calculator `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;D)D`:
  PCs **6–13** divide the double viewport by float scale; **83–140** select
  anchor bases; **142–155** perform **float** offset division/addition, then `f2d`.
- Y calculator `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` with the same descriptor:
  PCs **6–13**, **83–109**, **111–124** have the corresponding boundaries.
- Position update `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DD)V`: PCs **21/48** call
  `G.ROHRORIOICHORHHHCRCIIRRHCCCOIR(DD)D`. Source G **1456–1457** is
  `(double)Math.round(value * gridFactor) / gridFactor`.
- The private three-argument render helper: PCs **14** push, **23** scale,
  **35** update position from viewport dimensions, **55** invoke draw, **61** pop.

`LH/...;` above is descriptor notation with H expanded literally, not a second
class name. Reproduce without loading any target classes:

```sh
javap -classpath ../lunar-original.jar -c -p com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

## All ten formulas

Let `W = viewportWidth / effectiveScale`, `H = viewportHeight / effectiveScale`
in double precision, and `w/h` be the supplied unscaled HUD dimensions. Each
base below is a **float**; then `offsetX / scale` and `offsetY / scale` are added
using float operations, exactly as the original Code. Positions are not clamped.

| Anchor | Exact ID | X base | Y base |
| --- | --- | --- | --- |
| TOP_LEFT | `topLeft` | `2f` | `2f` |
| TOP_CENTER | `topCenter` | `(float)(W/2) - w/2f` | `2f` |
| TOP_RIGHT | `topRight` | `(float)(W-w-2)` | `2f` |
| MIDDLE_LEFT | `middleLeft` | `2f` | `(float)(H/2) - h/2f` |
| MIDDLE_CENTER | `middleCenter` | `(float)(W/2) - w/2f` | `(float)(H/2) - h/2f` |
| MIDDLE_RIGHT | `middleRight` | `(float)(W-w-2)` | `(float)(H/2) - h/2f` |
| BOTTOM_LEFT | `bottomLeft` | `2f` | `(float)(H-h-2)` |
| BOTTOM_CENTER_L | `bottomCenterLeft` | `(float)(W/2) - w + 30f` | `(float)(H-h-2)` |
| BOTTOM_CENTER_R | `bottomCenterRight` | `(float)(W/2) - 30f` | `(float)(H-h-2)` |
| BOTTOM_RIGHT | `bottomRight` | `(float)(W-w-2)` | `(float)(H-h-2)` |

In particular, positive offsets on right/bottom anchors are still **added**, not
negated as margins. The two bottom-center anchors are not ordinary centering or
the same point with different labels. They must not be collapsed to a ninth anchor.

The original cache aligns these coordinates to its selected grid before draw.
`HudPlacement.pixelAligned(gridFactor)` recovers that operation with an explicit
positive finite factor. [HUD-SCALE.md](HUD-SCALE.md) recovers G **267–310** as a
pure policy model. The Fabric adapter persists raw AUTO/high-DPI settings,
captures Minecraft resolution inputs, and refreshes its own cached resolution
and policy decision on tick/render. Canvas alignment uses the decision's position
grid. Production HUD renderers currently pass `compensateGlobalScale=false`, so
this does not apply the recovered global render transform; the compensation hook
can separately select factor 1 (source common renderer **108–109**).

## Port correction and compatibility

- `HudAnchor` and `HudPlacement` implement the table as Minecraft-independent
  code. Bad/nonfinite geometry is rejected at this boundary, not replaced with
  guessed source values. Existing settings adapters still normalize their own
  documented option ranges before calling it.
- FPS uses its existing offsets `(70,46)`, `TOP_LEFT`; Coordinates uses its
  existing source offsets `(10,24)`, `TOP_LEFT`. Both now use the common calculator.
  Other anchors are tested core functionality, **not new user-facing/persisted
  settings or implementations of the other module HUDs**.
- `HudCanvas.push(x,y,scale)` takes **pre-scale** anchor coordinates. The real
  Minecraft adapter now pushes, scales, then translates. Previously it translated
   first, incorrectly treating `2 + offset/scale` as a screen origin. At scale 2.5,
   the **unrounded** default FPS origin is `(75,51)`, not `(30,20.4)`; at scale 1
   it is `(72,48)`. Actual rendered origin also depends on the selected pre-scale grid.
- `FpsHudLayout.Layout.x/y` stay pre-scale coordinates. `placement().screenX/Y`
  supply actual GUI-screen bounds for the F9 border, hit testing and drag grab.
   Dragging applies the pointer's screen delta to **grab-time stored offsets**;
   it does not invert a rounded origin and introduce quantization drift. For an
    in-bounds HUD, zero-distance drag preserves offsets. Source-style edge
   corrections are applied by the editor interaction model; runtime/config
   positions can still be negative/offscreen.
- FPS's **18 fields**, Coordinates' **11 fields**, defaults and JSON schemas are
  unchanged. No invented `anchor` or position option is added to either schema.
  Original common save/load is documented only: persisted x/y omit zero values,
  missing x/y load as zero, unknown position falls back to constructor anchor.
  The separate exported `properties` object multiplies x/y by 2. Neither behavior
  is silently substituted into the port's existing config format.
- Paint order remains background → optional border → text; painters restore the
  matrix via `finally`, including failure. This safety guard is port behavior,
  not a claim that the original render helper had `finally` protection.

## Module-wide offset inventory and proof limits

[The generated inventory](../generated/hud-offsets/module-coverage.csv) retains
**all 92 module rows**, with exact candidate/lexical source ownership. All 5,226
source files were attempted; 48 contain 258 retained parser errors. Its **78
placement occurrences** cover **28** module candidates, not 78 restored offsets:
**61** rows have no placement fact in scope and **3** have no native candidate
(`neu`, `sba`, `uhc-overlay`). Their defaults must not be invented.

See [placement candidates](../generated/hud-offsets/placement-candidates.csv),
[constructor facts](../generated/hud-offsets/constructor-facts.csv),
[render numeric facts](../generated/hud-offsets/render-numeric-facts.csv) and the
[tool contract](../../tools/deobfuscation/HUD-OFFSETS.md). Its 1,612 numeric facts,
1,620 raw-field facts and 1,117 bridge/render calls do not imply numeric placement
semantics. Sibling helpers/inherited methods/computed values remain outside this
syntactic ownership pass. The common calculator reviewed here is a **separate**
manual/source-and-Code recovery, not a promotion of those facts to proof.

[HUD-EVENT-FLOWS.md](HUD-EVENT-FLOWS.md) separately reviews seven exact static
Class/callback bindings behind common HUD rendering/input and the Coordinates
biome snapshot. Module activation, virtual selection, emitter cadence and actual
event delivery remain unproven by those static bindings.

Additional reviewed evidence is in [HUD-MODULE-OFFSETS.md](HUD-MODULE-OFFSETS.md)
(F3 Display, Direction HUD, Armor Status) and [HUD-EDITOR.md](HUD-EDITOR.md)
(original drag/snap/reanchor/save). These are not runtime implementations.
Remaining gaps: original scaled-resolution construction/global transform/settings
lifecycle, frame-to-frame size/cache timing, full typed-renderer CFR branches,
every module-specific offset/default, original editor integration, Coordinates
individual child movers and in-world framebuffer comparison. No complete 1:1 or
all-HUD restoration claim.

## Focused verification

```sh
./gradlew --offline --no-daemon test --tests '*HudScalePolicyTest' --tests '*HudPlacementTest' --tests '*MinecraftHudCanvasTest' --tests '*FpsHudLayoutTest' --tests '*FpsHudPainterTest' --tests '*CoordinatesHudPainterTest'
```

Passed on pinned JDK 21.0.11+10. Tests exercise all ten anchors/IDs, right/bottom
signs, both ±30 bases, six scales, negative/offscreen/oversized bounds, explicit
grid half-ties, inverse/offset-delta dragging, no-motion quantization regression,
hit bounds, actual canvas factor validation/alignment and Minecraft `MatrixStack`
coordinates with a nonidentity parent, and painter restoration on draw failure.
Runtime classes/configs were not used as target-client evidence. Both real-input
extractors were also rerun twice: all **11 HUD + 9 event-flow outputs** remained
byte-identical to their previously generated artifacts. Inputs were rehashed by
the tools; no original source/JAR was changed. Full build/production results are
recorded separately in [VALIDATION.md](../VALIDATION.md).
