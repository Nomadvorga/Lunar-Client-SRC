# Computed HUD geometry: F3 Display, Direction HUD, Armor Status

Reviewed 2026-10-18 against the supplied readable source and original JAR `Code`
with JDK **21.0.11+10**, using static inspection only. This recovers selected
module-specific factories, inherited placement arguments, dimensions and draw
adjustments for three modules. The Fabric port has source-derived runtime
adapters, native browser cards and native settings pages for these three HUDs.
They do not claim full editor/settings parity. The current [local registry](../../src/main/java/dev/renderhud/menu/LocalModuleRegistry.java)
exposes these cards only because their runtime, persistence and settings flow are
implemented and production-smoked.

## Evidence conventions and identities

- **C**: readable source plus the original owner/method/descriptor/PCs in a Code
  table below. Arithmetic results computed from those instructions are marked
  **C-derived**. Neither label establishes event delivery or rendered pixels.
- **S**: readable source only for the stated branch or relationship; no claim of
  complete bytecode confirmation for that statement.
- Generated [placement candidates](../generated/hud-offsets/placement-candidates.csv),
  [constructor facts](../generated/hud-offsets/constructor-facts.csv) and
  [numeric facts](../generated/hud-offsets/render-numeric-facts.csv) are discovery
  indexes. Constructor literals, dimensions, texture coordinates and colors are
  not automatically placement offsets.

Source aliases below identify exact files, not fuzzy module ownership. JVM owner
aliases expand recursively inside `{...}`; e.g. `L{Anchor};` means `L` followed by
the fully expanded slash-form owner and `;`. `$` is a nested binary class;
`/` is a package separator, including where simple names repeat.

```text
R = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC
H = {R}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
P = {R}/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
F = {P}/CRHICOOOCRHRIIHHOHHCRHICHIHROC
D = {P}/COIRICIRIIORIRCORHOHICHOHHHRHO
A = {P}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
Anchor = {H}/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
Placement = {H}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
Shape = {H}/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
FM = {F}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
FC = {F}/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
FP = {FC}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
FR = {FC}/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
FRSW = {FR}$1
FS = {FC}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
FD = {FS}$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
FG = {F}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
DM = {D}/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
DP = {DM}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
DS = {DM}$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
DSW = {DM}$1
DN = {D}/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
DL = {D}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
DT = {D}/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
DC = {D}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
DPoint = {DC}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
AM = {A}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
AP = {AM}$1
AH = {A}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
AE = {AH}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
AI = {AH}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
AIP = {AI}$1
ADurability = {A}/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
Ui = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
Canvas = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
Entity = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
Item = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR/RHRIIIOICIOOICOHOIHHIIRORHORIR
ItemRenderer = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
Map = com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR
Trig = com/moonsworth/lunar/client/util/HRHHIHCRCCIORIOOIIHROOIIRHIOHH
```

Readable files and reviewed ranges (inclusive, relative links from this document):

| Source | Reviewed readable lines | Role |
| --- | --- | --- |
| [Placement](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java) | 45–52, 112–127, 201–204, 208–236 | Initial placement, size/offset/anchor writes, persistence |
| [FM](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java) | 170–173, 188–215, 229–262 | F3 identity, default-list installation and factory |
| [FC](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java) | 38–48, 70–79, 210–233, 239–268, 299–310, 316–339, 358–409 | Child construction; nested FP; size, animation and alignment |
| [FR](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java) | 46–108, 143–218, 250–287 | Sibling text/chart renderer, accumulation, minimum dimensions |
| [FS](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java) | 102–160 | Nested FD measures text and reserves chart dimensions |
| [DM](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java) | 28–56, 78–101, 128–152, 158–194 | Direction identity/options, styles and nested DP |
| [DN](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java) | 38–99, 162–165 | Normal strip, marker branches, yaw normalization |
| [DL](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java) | 21–38 | Legacy texture/marker adjustments |
| [DT](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java) | 13–23 | Simple text direction and centering |
| [DC](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java) | 32–77, 115–123, 136–168 | Round compass, projection and DPoint |
| [AM](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java) | 35–47, 57–89, 108–203, 206–237, 261–290 | Armor identity/options, nested AP, preview/live item sets |
| [AH](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java) | 23–90, 92–148, 230–262 | Item helper, text metrics, local draw adjustments and nested AE |
| [AI](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java) | 23–32, 40–94, 101–109 | Individual Armor child and nested AIP |
| [Map](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR.java) | 79–80 | Float interval mapping |
| [Trig](../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/util/HRHHIHCRCCIORIOOIIHROOIIRHIOHH.java) | 16–28, 47–50 | Quantized trigonometry |

The exact module `getId()` strings are **`F3_DISPLAY`** (FM:170–173),
**`DIRECTION_HUD`** (DM:54–56), and **`ARMORSTATUS`** (AM:73–76), all S identity
checks. [Native traces](../generated/native-module-traces.csv) are an index into
these owners, not evidence that their HUDs have been ported.

## Inherited placement versus dimensions

Use [HUD-PLACEMENT.md](HUD-PLACEMENT.md) for the common anchor calculator and
transform. The module values below are source **offset inputs**, not final
screen coordinates. Width/height affect anchor calculation separately. The
following field stores establish the argument roles:

| Key | Owner | Method | Descriptor | Original Code PCs / meaning |
| --- | --- | --- | --- | --- |
| C1 | `Placement` | `<init>` | `(FFL{Anchor};)V` | 42–59 store initial/current X/Y; 62–69 store initial/current anchor |
| C2 | `Placement` | `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` | `(FF)V` | 0–7 store current `x`, `y` |
| C3 | `Placement` | `OHICCRROROHOORIOHHOIHIHHIRCOHC` | `(FF)V` | 0–7 store `width`, `height` |
| C4 | `Placement` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{Anchor};)V` | 0–2 store current anchor `IHCICOHCHCCHOHHCIRRRHOCOCIICHI` |

Common saved-position behavior is already documented there (Placement:208–236).
Constructor/factory defaults alone do not establish the position after loading
a user's configuration. Frame-to-frame cache/size timing remains a separate
question.

## F3 Display: six post-construction default placements

FM:229–247 builds these six children. The literal spacing variable is `n=9`;
the actual text dimensions use live font metrics. All X offsets are `0f`.

| Default child suffix | Anchor | Y expression → value | F1 PCs |
| --- | --- | --- | --- |
| `game_info` | TOP_LEFT | `0` | 147–168 |
| `player_info` | TOP_LEFT | `0 + (27+9)` → **36** | 173–198 |
| `world_info` | TOP_LEFT | `36 + (72+9)` → **117** | 203–228 |
| `system_specs` | TOP_RIGHT | reset accumulator to `0` | 233–251 |
| `target_info` | TOP_RIGHT | `0 + (72+9)` → **81** | 256–282 |
| `pie_chart` | BOTTOM_RIGHT | `-135f * 0.5f` → **-67.5** | 287–309 |

These are **C-derived** numeric default placements. F1:314–321 explicitly calls
`setScale(0.5f)` for the pie child; this is a module-local setting, not a recovery
of global scale policy. The other five entries do not receive that call here.
FM:251 supplies the `default_` ID prefix (S; the invokedynamic concatenation
recipe was not independently decoded).

The chain matters: FC:70–75 initially creates FP at `(0,0,TOP_LEFT)`, and
FC:210–211 delegates to the common constructor. FM's factory then sets the
**current anchor and offsets** through F2:108–121 and C2/C4. Reading only the
child constructor would miss four nonzero Y values and the right-side anchors.
The factory's color integer and selected-element array are separate arguments.

FM:188–207 / F4 restores listed children, calls parent load, and installs the six
defaults only if `addedDefaultModules` is absent **and** the child map is empty.
FM:209–215 reconstructs the list on its reset route (S). FP's own placement-reset
override is empty at FC:231–233 (S); factory writes are not constructor baselines.

### Computed dimensions and transient movement

- **C:** FD measures each non-null text row using `bridge$getStringWidth(join("",
  parts))` and runtime font height. It accumulates `width=max(width,rowWidth)`
  and `height+=rowHeight` (FS:114–150; F5/F6). Pie reserves **150×150**; the
  other chart overload reserves **242×52** (F7/F8). These are size contributions.
- **C:** FR's row background uses runtime row width `q`. With child width `w`,
  row X is `x` / `x+w-q` / `x+(w-q)/2` for LEFT / RIGHT / CENTER. It draws the
  rectangle from `(int)(rowX-1),(int)(y-1)` to
  `(int)(left+q+2),(int)(top+fontHeight)`, then adds font height to its Y cursor
  (FR:46–73; F9/F15). Those `-1/+2` values are paint padding.
- **C:** FR's dimension helper adds contribution height to both Y and accumulated
  height, and takes maximum width. Reported width is `max(accumulatedWidth,40f)`;
  zero accumulated height reports font height (FR:268–279; F10–F12).
  FC:299–303 feeds these measurements back into FP's size (S).
- **S:** Text contents, selected elements, reduced-debug permission, display
  options and row/chart availability affect the contributions (FC:316–339,
  FR:143–218,250–265). Chart reservations are nominal, not proven tight bounds
  for every legend/payload drawn outside the reserved region.
- **C:** During the animation branch, F13 starts from the common resting
  `(x,y)` and calls the original `lerp(t, endpoint, restingCoordinate)` on one
  axis. For horizontally MIDDLE anchors, the Y endpoint is `-extent` for TOP,
  otherwise `(float)viewportHeight/getScale()`. For other anchors the X endpoint
  is `-extent` for LEFT, otherwise `(float)viewportWidth/getScale()`
  (FC:239–266; float casts/divisions precede double lerp arguments).
  F14 captures `extent=getHeight()` for horizontal MIDDLE, `getWidth()` otherwise,
  when debug/`alwaysShow` changes and selected duration is positive
  (FC:358–374). This is transient draw motion, not a saved placement offset.
  The animation's easing/progress schedule and actual callback delivery are not
  established by this arithmetic check.
- **S:** `autoAlign` selects LEFT/RIGHT/CENTER from the anchor's horizontal axis;
  otherwise the explicit alignment option is used (FC:406–409).

| Key | Owner | Method | Descriptor | Original Code PCs |
| --- | --- | --- | --- | --- |
| F1 | `FM` | `IORRHOHOIIIHHCRCHHCIRIHHHRCOHR` | `()Ljava/util/List;` | 147–321; six factory calls 168,198,228,251,282,309 |
| F2 | `FM` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(Ljava/lang/String;Ljava/lang/String;[L{F}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;IFFL{Anchor};)L{FC};` | 108–112 anchor; 115–121 X/Y |
| F3 | `FP` | `<init>` | `(L{FC};FFL{Anchor};)V` | 6–10 forward X/Y/anchor to Placement |
| F4 | `FM` | `load` | `(Lcom/google/gson/JsonObject;)V` | 16–93 restore/parent load; 96–127 guarded default-list installation |
| F5 | `FD` | `ROHRORIOICHORHHHCRCIIRRHCCCOIR` | `(FF)V` | 0–19 maximum width / added height |
| F6 | `FD` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(Z[Ljava/lang/String;)L{FS};` | 9–28 null skip; 35–64 text/font measurement |
| F7 | `FD` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(ZLjava/util/List;)L{FS};` | 1–5 pass 150,150 |
| F8 | `FD` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{FG};)L{FS};` | 1–5 pass 242,52 |
| F9 | `FR` | `RHRIIIOICIOOICOHOIHHIIRORHORIR` | `([Ljava/lang/String;)V` | 0–39 measurement; 92–119 alignment; 139–201 rectangle/cursor |
| F10 | `FR` | `ROHRORIOICHORHHHCRCIIRRHCCCOIR` | `(FF)V` | 0–29 Y/height addition and max width |
| F11 | `FR` | `IROOROOICIHOORROOORCCORIIHHHHC` | `()F` | 0–9 width minimum 40 |
| F12 | `FR` | `ROOCRIRCORHOHHCCHRCRORCIORIIRR` | `()F` | 0–25 height fallback |
| F13 | `FP` | `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | `(L{Ui};)Z` | 33–59 resting coordinates; 61–191 animation; 275–283 pass adjusted X/Y to FR |
| F14 | `FP` | `CCHCCRIHHCROOCROOIHHOOORCOOHIO` | `(Z)Z` | 0–37 debug/alwaysShow state; 108–189 positive duration and extent capture |
| F15 | `FRSW` | `<clinit>` | `()V` | 12–19 RIGHT→1; 27–34 CENTER→2; 42–49 LEFT→3 |

## Direction HUD: default anchor, style size, sibling-renderer geometry

**C:** DM:160–162 / D1 passes **`(0f,17f,TOP_CENTER)`** into Placement.
DM:78–101 / D2 updates **dimensions**, not that placement, when the style callback
runs. D3 verifies the compiler switch's style-to-branch mapping:

| Style | Size contribution | D2 PCs |
| --- | --- | --- |
| NORMAL | `(configuredWidth,29f)` | 50–65 |
| LEGACY | `(65f,12f)` | 83–87 |
| SIMPLE | `(24f,24f)` | 105–109 |
| COMPASS | `(128f,128f)` | 127–131 |

**S:** DM:32–33 declares NORMAL and width `280f`, range `168f..448f`.
DM:78–82 refreshes NORMAL dimensions on width change. DM:128–152 pairs the
style IDs `normal`, `legacy`, `simple`, `realCompass` with sibling DN, DL, DT,
DC respectively. Callback registration/branch bodies do not prove initial size
publication or the moment a cached anchor calculation sees an updated size.

In the following formulas `(x,y)` is the supplied resting origin, `w/h` are the
HUD dimensions, and `fontHeight/stringWidth` come from the runtime font bridge.

| Renderer / proof | Recovered local geometry | Source / Code |
| --- | --- | --- |
| DN NORMAL, C | Optional heading-value call at `(x+configuredWidth/2, y-fontHeight-7)`; optional marker call at `(x+configuredWidth/2,y-6)` with size argument `6` | DN:43–51; D4:9–100,144–196 |
| DN NORMAL, C | `a=width*0.25f`, `b=width-a`; texture U starts at `map(normalizedYaw,0,360,218,966)-(b-a)/2-a+1`. Three strip calls use Y `y+3`, strip height `23`, atlas dimensions `1186×122` | DN:53–59; D4:199–380 and D5 |
| DN NORMAL, S | Waypoint/external-marker ABOVE/BELOW arguments `-4/33`; teammate arguments `-10/29`. Availability/options select these branches | DN:60–80 |
| DL LEGACY, S | Texture yaw index calls the imported `RCORHCHCCORHIOICHIHCOOHHHOOHHH.CRHICOOOCRHRIIHHOHHCRHICHIHROC((float)(yaw*256/360+0.5))`, then masks with `255`; the half selects texture rows. Optional marker strings are at `(x+32,y+1)` and `(x+32,y+5)` | DL:21–38; referenced helper semantics not independently rechecked here |
| DT SIMPLE, C | `i=(int)floor(yaw*4/180+0.5)&7`; labels `[S,SW,W,NW,N,NE,E,SE]`. Text call at `(x+w/2-stringWidth(label)/2, y+h/2-fontHeight/2+1)` | DT:13–23; D6/D7 |
| DC COMPASS, S | Translate by `(x,y)`, then `(w/2,h/2)`; rotate pointer by yaw about that center. Marker pass also translates to this center and returns early when render-view entity is absent | DC:32–51 |
| DC marker helper, C | `rx=(double)(w/2f-2f)`, `ry=(double)(h/2f-2f)`; `dx=viewX-targetX`, `dz=viewZ-targetZ`; `theta=atan2(dz,dx)-1.5707963267948966`; returns `((float)(rx*fastSin(theta)),(float)(ry*-fastCos(theta)))` relative to the center | DC:115–123; D8–D11 |

`map(v,lo,hi,outLo,outHi)` is **float** `(v-lo)/(hi-lo)*(outHi-outLo)+outLo`
(Map:79–80; D5). Normalized yaw is supplied by DN:162–165 (S for its referenced
helper). The SIMPLE coordinate divisions use float `2f` (D6), including the
font-height term. Atlas dimensions and U coordinates are texture geometry.

`fastCos(t)` names Trig's obfuscated lookup for explanation only:
`i=(int)((t/(2π)) % 1.0 * 16384.0)`, add 16384 if negative, then return
`i>=8192 ? -table[i-8192] : table[i]`. The cast truncates, rather than rounding.
`table[j]=Math.cos((double)((float)j/8192f)*Math.PI)`;
`fastSin(t)=fastCos(t-π/2)` (Trig:16–28,47–50; D9–D11). Retain this quantization
when interpreting the projection; it is not an exact `Math.sin/cos` evaluation.

**S conditional scope:** DM:170–193 chooses view-entity/player/zero yaw, dispatches
the selected renderer and applies tab visibility rules. DC:52–76 gates marker
categories on options and other modules; DN:60–80 has additional availability
branches. None of the marker positions is an unconditional saved HUD offset.

| Key | Owner | Method | Descriptor | Original Code PCs |
| --- | --- | --- | --- | --- |
| D1 | `DP` | `<init>` | `(L{DM};)V` | 6–12 pass 0,17,TOP_CENTER to Placement |
| D2 | `DM` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{DS};)V` | 0–8 switch; 50–65,83–87,105–109,127–131 size calls |
| D3 | `DSW` | `<clinit>` | `()V` | 12–19 NORMAL→1; 27–34 LEGACY→2; 42–49 SIMPLE→3; 57–64 COMPASS→4 |
| D4 | `DN` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{DM};L{Canvas};FFD)V` | 9–100 value; 144–196 marker; 199–380 strip geometry |
| D5 | `Map` | `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `(FFFFF)F` | 0–14 float interval mapping |
| D6 | `DT` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{DM};L{Canvas};FFD)V` | 12–36 label selection; 46–95 text coordinates |
| D7 | `DT` | `<clinit>` | `()V` | 0–47 label array |
| D8 | `DC` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{DM};L{Entity};DD)L{DPoint};` | 12–38 radii; 40–72 angle; 78–97 projection |
| D9 | `Trig` | `sin` | `(D)D` | 0–8 shifted lookup |
| D10 | `Trig` | `IOHORHROICOIIHOCIHCRCCIOHHIHRH` | `(D)D` | 0–46 truncation/wrap/sign/table lookup |
| D11 | `Trig` | `<clinit>` | `()V` | 0–41 table allocation/initialization |

## Armor Status: aggregate versus individually placed children

**C:** AM:108–109 / A1 constructs AP with **`(0f,0f,BOTTOM_RIGHT)`**. AP's
constructor forwards those arguments to Placement (A2). Separately, AI:40–41 /
A3 constructs AIP with **`(0f, type==null ? 0f : (float)-type.defaultPosOffset,
BOTTOM_RIGHT)`**, forwarded by A4. The enum's constructor assigns its final
argument to `defaultPosOffset` (A6); the getter returns it (A7).

| AE entry, in enum iteration order | `defaultPosOffset` | Individual child Y (C-derived) | A5 PCs |
| --- | --- | --- | --- |
| HELD_ITEM | 0 | **0** | 7–14 |
| HELMET | 60 | **-60** | 24–32 |
| CHESTPLATE | 45 | **-45** | 42–50 |
| LEGGINGS | 30 | **-30** | 60–68 |
| BOOTS | 15 | **-15** | 78–86 |
| OFF_HAND_HELD_ITEM | 75 | **-75** | 96–105 |

These are individual placement defaults, not the aggregate renderer's item
spacing. **S:** AM:38,46 declares `moveArmorIndividually=false`, `listMode=VERTICAL`.
AP draws the aggregate only while individual movement is off, its selected
preview/live map is nonempty, and chat policy permits (AM:174–179). AIP uses the
opposite mode and selects its item from the corresponding map (AI:44–54,70–84).
The offhand child is created only for `MC_VERSION>=5` (AM:83–89). AM:206–237 and
261–290 build different preview/live maps from enabled children, equipment,
version policy and availability (S); the six enum entries do not prove six
visible items in any particular frame.

### Item helper dimensions

AH:39–48 receives integer `iconWidth`, `iconHeight`, `padding` in its third,
fourth and fifth arguments. A8 stores them respectively in
`HRRIHOCIICCRHRCOCHCCRHOOCCHCOH`, `RHRCIRRRIIOIORCCIOCRCOORHCOORH`,
`ICHRIIRRIIHOCCIOIROOHIHHIRICOO`. Source call sites use **16,16,2**
(AM:209–235,289; S call-site values). They are item size/padding, not HUD offsets.

For a non-null item, AH:66–89 / A9 computes these **C** dimensions:

```text
itemHeight = max(fontHeight * (itemNameEnabled ? 2 : 1), iconHeight)
damageWidth = (int)stringWidth(stripFormatting(durabilityText))
itemWidth = padding + iconWidth + padding + damageWidth
if itemNameEnabled:
    itemWidth = (int)((float)(padding + iconWidth + padding)
                     + max(stringWidth(stripFormatting(displayName)),
                           (float)damageWidth))
```

AH:146–148 specifies the formatting-removal regex (S). `durabilityText` depends
on item/armor-damage toggles, damageability, VALUE/PERCENT and max-damage options;
it starts empty (AH:33–34,69–82; S for textual formatting details). Numeric
damage arithmetic and conditional measurement occur in A9:62–284. Font and item
state make `itemWidth/itemHeight` runtime results, not recoverable constants.

### Aggregate list geometry

Let `e.width/e.height` mean AH's size getters (AH:51–56), `P` the configured
durability text side, and `X/Y` the supplied resting origin. Process only
present map entries in AE enum order. These **C** recurrences preserve original
integer division, comparisons and update order (AM:118–168; A10):

**VERTICAL:** initialize `advance=0,width=0`. If `P==TOP` and HELD_ITEM is present
with helper predicate `HIROOCHOOCCHIHOOIICRIIRROOHORI()==true`, add `12f` to Y
and remember that headroom was added.

For each item:

1. Start `drawX=X`. If item names are off and P is TOP/BOTTOM, add
   `currentHudWidth/2f - (float)(e.width/4) + (maxDamage ? 7f : 1f)`.
2. Call item draw at `drawX + (P==LEFT ? currentHudWidth : 0f)`,
   `Y+(float)advance`, with side P.
3. Add `itemNameEnabled ? 18 : 16` to advance. Then add **11** if
   `(hasDurability && P==BOTTOM) || P==TOP` (TOP does not require the predicate).
4. If `e.width > width`, assign `width=e.width`, then subtract **19** when
   names are off and P is TOP/BOTTOM. Preserve this conditional recurrence;
   it is not simply `max(allWidths)-19`.

After the loop, subtract **11** from advance if P is TOP and initial headroom
was not added. Publish dimensions `(width,advance)` via C3.

**HORIZONTAL:** initialize integer `advance=0,height=0,yDelta=0`. Let `right`
mean anchor.horizontal is RIGHT. For each present item:

```text
if right: advance += e.width
drawItem(X+(float)advance, Y+(float)yDelta, right ? LEFT : RIGHT)
if !right: advance += e.width
if e.height > height: height += e.height
publish (advance,height) after the loop
```

The last recurrence is **conditional addition**, not `max(height,e.height)`
(A10:636–654). CFR misleadingly types `yDelta` as boolean and prints `(float)bl4`
at AM:151,161; Code initializes integer zero at **488–489** and converts that
same local at **600–603**. These are bytecode-confirmed observations, not proposed
source repairs.

### Per-item draw adjustments and limits

- **C selected arithmetic:** AH:98–100 / A11 renders a LEFT-side icon at
  `((int)(x-(iconWidth+padding)),(int)y)`.
- **S remaining local branches:** AI:51–54 adds current child width to X for
  LEFT, adds 12 to draw Y for TOP, and publishes helper height plus 12 for
  TOP/BOTTOM. AH:106–141 places text using measured name/damage widths and
  integer `height/2` or `height/4`; BOTTOM durability adds 8 and, without item
  names, another 5; TOP subtracts `height-1`. These branch bodies were not all
  promoted to Code proof. The 12/8/5 values are local layout adjustments.
- **S load-dependent behavior:** AP and AIP call parent load, then if
  `durabilityPosition` is missing and anchor.horizontal is RIGHT set the text
  side to LEFT (AM:182–191; AI:58–67). A constructor's RIGHT text-side declaration
  alone therefore does not establish the post-load side. Side and anchor are
  different enums.

| Key | Owner | Method | Descriptor | Original Code PCs |
| --- | --- | --- | --- | --- |
| A1 | `AM` | `IICOHICRHIOIOICHIIOHHOCRCCICCH` | `()L{Shape};` | 5–10 pass 0,0,BOTTOM_RIGHT to AP |
| A2 | `AP` | `<init>` | `(L{AM};FFL{Anchor};)V` | 6–10 forward to Placement |
| A3 | `AI` | `IICOHICRHIOIOICHIIOHHOCRCCICCH` | `()L{Shape};` | 5–29 null fallback / getter / integer negation / float conversion / BOTTOM_RIGHT |
| A4 | `AIP` | `<init>` | `(L{AI};FFL{Anchor};)V` | 6–10 forward to Placement |
| A5 | `AE` | `<clinit>` | `()V` | 7–105 enum arguments and assignments in the table above |
| A6 | `AE` | `<init>` | `(Ljava/lang/String;ILjava/lang/String;II)V` | 7–20 assign type, slotId, defaultPosOffset; includes synthetic name/ordinal arguments |
| A7 | `AE` | `getDefaultPosOffset` | `()I` | 0–4 return the field |
| A8 | `AH` | `<init>` | `(L{AM};L{Item};IIIZ)V` | 26–46 store integer size/padding and boolean armor flag |
| A9 | `AH` | `CCRHOICIIROHIRIIOIICOOCCCIRHII` | `()V` | 0–52 height; 62–284 damage data/width; 287–307 width sum; 310–400 name width |
| A10 | `AP` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{Ui};FFZ)V` | 15–37 map choice; 117–162 top headroom; 254–327 vertical draw; 330–466 advance/size; 488–669 horizontal recurrence |
| A11 | `AH` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(L{Canvas};L{ItemRenderer};FFL{ADurability};)V` | 29–51 LEFT icon position |

## Verification, remaining gaps and port status

Original input: [lunar-original.jar](../../../lunar-original.jar), SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Reproduce a Code lookup from the project root with the pinned full JDK:

```sh
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COIRICIRIIORIRCORHOHICHOHHHRHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
```

For other rows expand the owner alias and replace owner `/` separators with
`.` for javap's argument; retain and quote `$`. PCs are bytecode offsets inside
the named method, not source lines or constant-pool indexes. Validation checks
relative file links, readable range bounds, alias expansion, exact method
descriptors and cited PC endpoints against original Code. No Gradle invocation
or supplied-class execution is part of this documentation check.

Recovered here: six F3 factory placements, Direction's inherited placement and
four style dimensions, six Armor child defaults, selected F3 animation/text and
Direction projection formulas, and Armor's computed item/list geometry. The
proof labels preserve the source-only branches and runtime-dependent inputs.

Remaining gaps include full typed-renderer branch equivalence, precise
frame-to-frame measurement/cache publication, animation scheduling/easing,
availability/event delivery in an actual client, and framebuffer comparison.
Common scale/grid and original-editor behavior have their own evidence scopes;
see [common placement](HUD-PLACEMENT.md) and [editor evidence](HUD-EDITOR.md).
This is a bounded static recovery for three source modules. Their renderer,
settings and persistence flows still require implementation before they can be
registered as real Fabric modules; static numeric recovery is not that port.
