# Original native HUD editor: input, drag, snap, release and save

Recovered on 2026-10-18 from the supplied readable source and the **original
JAR's JDK 21 `javap -c -p -s` Code**, with `-v -p` bootstrap checks for callbacks.
The native movement screen has a proven static route from normalized mouse
input to renderer offset writes, snapping, release-time reanchoring and the
`mods.json` serializer. This is evidence documentation, not a claim that the
original screen was activated, received input, or successfully wrote a file in
an observed original-client session.

Only this document is delivered here. No editor/runtime helper is introduced;
scale/grid policy and runtime integration belong to the main implementation.
The existing port's `src/client/java/dev/renderhud/client/HudEditorScreen.java`
is not the original class and is not evidence for any statement below.

## 1. Exact identities and notation

Source files are relative to `../decompiled/render-complete/readable/` from the
project root. These are **literal JVM internal owners**, not inferred readable
names. Alias substitution in a descriptor is purely textual: `LR;` means `L`
followed by the entire owner assigned to `R`, followed by `;`.

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
R = H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
I = H/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
A = H/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
D = H/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
E = com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
G = com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
F = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
B = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
M = com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC
Q = com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
S = com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO
J = com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRIHCRIRROOHHOHCCHOCIICHHIRRHR
P = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
K = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
T = E$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
U = E$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Expand `H` and `E` recursively in the aliases above. To locate a top-level
readable file, append `.java` to its expanded owner; the nested `T`/`U` bodies
are in `E.java`. The sibling `.../HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
is the settings screen, **not E**. Likewise `F`, `B`, `R` and `E` are distinct
owners even though some simple names repeat. E's own `getLanguagePath()`, source
1025–1028, appends `.movement`; its input/setter calls below prove its role.

### Principal method ledger

All PCs below are decimal bytecode offsets **within that method's Code**.
Source line numbers are navigation aids, not substitutes for the Code evidence.

| Owner, method | Descriptor, with aliases expanded as above | Source lines / key Code PCs |
| --- | --- | --- |
| G `mouseClicked` | `(III)V` | 140–176; **0–17** normalize, **295** virtual press dispatch |
| G `mouseReleased` | `(III)V` | 180–189; **0–17** normalize, **25** virtual release dispatch |
| G `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (draw entry) | `(LP;IIF)V` | 112–133; **186** virtual E render dispatch |
| E `COIRICIRIIORIRCORHOHICHOHHHRHO` (press) | `(FFI)V` | 691–781; **615–902** drag setup |
| E `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` (render/update drag) | `(LP;FF)V` | 246–456; **1582–2062** primary drag |
| E `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (snap) | `(LP;ZZLI;LA;Lcom/google/common/util/concurrent/AtomicDouble;Lcom/google/common/util/concurrent/AtomicDouble;)V` | 474–581; **58–248** center, **249–1062** peer snap |
| E `CRHICOOOCRHRIIHHOHHCRHICHIHROC` (release) | `(FFI)V` | 785–865; **5/10** reanchor callback, **485** save call |
| E `HHHIHHHCCHIORIOORIHOICHOORCOOR` (reanchor callback) | `(LF;)V` | lambda at 786–800; **45**, **90–178**, **183**, **213** |
| E `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` (region classifier) | `(DDDD)LA;` | 615–644; **0–213** |
| R `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` (offset setter) | `(FF)V` | 119–122; **2**, **7** field writes |
| R `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (anchor setter) | `(LA;)V` | 202–204; **2** field write |
| R `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` (position serializer) | `(Lcom/google/gson/JsonObject;)V` | 218–228; **0–95** |
| R `load` | `(Lcom/google/gson/JsonObject;)V` | 231–236; **0–134** |
| S `HHRCIRORROORRCRIICRRHCROCOHOOH` | `()V` | 65–67; **2** delegates with `false` |
| S `RCCCHHOIROHHRCCHROIRHCOCCCOICO` | `(Z)V` | 69–123; **218** serializer dispatch, **228**, **249/262**, **285** writer route |

## 2. Coordinate contract: stored offsets are not the screen origin

For the common renderer R:

- `getX()/getY():()F` read the stored **float offsets** `x/y` (Code **1/4**).
- `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(FF)V` only writes those two fields, with
  no clamp, anchor change, cache refresh, rounding or save.
- `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LA;D)D` and
  `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LA;D)D` calculate pre-scale X/Y. The
  viewport is divided by effective scale in double precision; the anchor base
  plus `offset / scale` is evaluated as **float**, then widened to double.
- R `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DD)V` stores grid-rounded pre-scale
  coordinates. Its getters `IHCCORHROOORICOHRIOHCRCRIRCIRO():()D` and
  `RORRRCCORHRHROCHHHCRCCIRRRRIHI():()D` multiply those cached doubles by
  effective `getScale():()F`, yielding the cached screen-space origin.
- I `CRORCCROCOROOOROORCIHIOCOOCCOI():()F` and
  `CCCCCORHOHIOCHCIROOCOOOOCHHHCH():()F` are float `width * scale` and
  `height * scale` (Code **0–13** each).
- I `RRIRRHOOHHHOOIROHOOIHRORORIOIC():()[F` recalculates pre-scale X/Y
  against `G.IROICCOROICCRCOCCOHHHRORCHRIRR()`'s scaled viewport, casting
  the results to float at PCs **15/28**. It neither reads the cached screen
  origin nor multiplies these returned coordinates by the HUD scale.

See [HUD-PLACEMENT.md](HUD-PLACEMENT.md) for the ten anchor bases. Positive
offsets are **added**, including right/bottom anchors. This editor does not
replace that convention with inward margins. The grid factor and effective
scale are dependencies of this route; choosing their global policy is outside
this document's recovery.

The editor uses several different coordinate reads: recalculated/grid-rounded
screen bounds for hover; cached screen coordinates for edge handling and
release; recalculated pre-scale arrays in snap code. They must not be collapsed
into one interchangeable `x/y` accessor.

## 3. Input dispatch, hover, selection and grab

G divides integer mouse X/Y by `G.getScale():()F` using float division for both
press and release. Its draw entry does the same normalization (source 114–116),
pushes/scales the matrix and invokes E's render override. Press is dispatched
after child-control handling; a child consuming the press can return before
PC 295. Release dispatch at PC 25 precedes child release handling. These are
static virtual-call routes, not proof of bridge/event delivery at runtime.

E's state fields, identified by their reads/writes:

| Field on E | Role |
| --- | --- |
| `CRIHRCHHRIOHOIOCOIIORCCCHIORRC` | current hover/candidate feature (`F`) |
| `HRCICOCHIICCIIOHCIRIHOHRRROIOC` | primary feature being dragged (`F`) |
| `CCORIOCRIRRHRORHCRORICOOIROIIO` | selected feature list |
| `HRORCHCOHOICIRRIHHHROORCOIRCRR` | per-feature grab map (`F` → `T`) |
| `OOIHIIHRIRRROIIOCIOHIRICOOCHOC` | movement has begun flag |
| `HHOHRRIOCIRHIHIRCORHIHORCCCOHH` | pending before-state snapshots (`U`) |
| `ROIRHIHRICHHHCOHCRCIOIRCROCOCO` / `RIICCHHHHHHICCICIOCHOOOORRCCOO` | undo / redo lists |
| `COOOOCOCORRICCCRHRCHHCHCHHCOOI` | corner resize in progress |

E `CIORRRIOICRRHCIRHORIHHOHIROOIR():()Ljava/util/Set;`, source 868–895,
collects enabled features with the exact renderer component key
`com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO`,
including eligible children. A renderer must allow editing via
`OHCOCROIRIIHCHIIRRRIHHHRCCHCRI():()Z` and have positive unscaled width/height.

In E render, source 293–334, hover uses recalculated X/Y times HUD scale, then
`G.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(D)D`; comparisons against the resulting
origin plus scaled width/height are **inclusive**. Settings/delete/corner hit
areas can also set the candidate. Do not infer overlap precedence from a
simple class name or replace the iteration with an invented z-order rule.

After control and corner-resize checks, press accepts button **0 or 1**:

1. PC **651** records right-button press time when button is 1. PCs
   **654–759** snapshot **all current eligible features**, sharing one time,
   not just the selected feature. A snapshot contains feature, anchor, scale,
   stored X/Y and timestamp (`U` constructor descriptor `(LF;LA;FFFJ)V`).
2. PC **784** sets the primary feature from the candidate. If it is not
   already selected, Ctrl prevents clearing the existing selection/grab map;
   otherwise PCs **813/822** clear both, then PC **835** adds the candidate.
   The recovered branch adds an absent feature; it does not toggle an already
   selected feature out merely because a help string says “toggle”.
3. PCs **857–875** initialize `T` with `grabX = mouseX - storedX` and
   `grabY = mouseY - storedY`, **float subtraction**. There is no division by
   HUD scale and no subtraction of the screen origin in this grab formula.
4. PC **895** refreshes every existing grab-map entry. Bootstrap **11** binds
   the captured `(mouseY, mouseX)` to the exact static E method
   `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FFLF;LT;)V`; Code **14–24** updates Y
   and **27–37** updates X. PC **902** resets the movement flag to false.

When no candidate is present, source 777–779 starts a selection rectangle.
After 100 ms the render path selects a HUD if **any of its four corners** is
strictly inside the rectangle (source 458–464). This is not a general rectangle
intersection test; complete enclosure of the selection rectangle by a large
HUD does not by itself satisfy it. The `(0,0)` start is also used as a sentinel.

## 4. Drag update and viewport-edge corrections

The move is performed in **E render**, not in a separate mouse-drag callback.
At render PCs **22/33**, the original mouse bridge
`com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(I)Z`
is polled for buttons 0 and 1, respectively. Primary drag PCs **1582–1643**
require either button held, a matching primary feature, membership in the
selection list, and an existing grab entry.

Use these symbols only for this section:

```java
// mx/my: normalized float mouse coordinates; x/y: stored float offsets.
// cx/cy: cached double screen origin; sw/sh: float scaled HUD dimensions.
// W/H: E's float editor width/height.
float nx = mx - grabX;                   // PCs 1646–1653
float ny = my - grabY;                   // PCs 1655–1662
float px = (float) ((double) (nx - x) + cx); // PCs 1713–1733
float py = (float) ((double) (ny - y) + cy); // PCs 1735–1755
```

Until movement has begun, equality of **both stored-offset candidates** with
current X/Y skips the update (PCs **1664–1694**); otherwise PC **1699** sets
the movement flag. Both axis-snap permissions start true. If button 1 is
**not** held, apply the following ordered float operations (source 344–364):

```java
if (px <= 4f) {
    nx += 2f - px;
    allowXPeerSnap = false;
} else if (px + sw >= W - 2f - 2f) {
    nx += W - 2f - px - sw + 0.5f;
    allowXPeerSnap = false;
}
if (py <= 4f) {
    ny += 2f - py;
    allowYPeerSnap = false;
} else if (py + sh >= H - 2f - 2f) {
    ny += H - 2f - py - sh;
    allowYPeerSnap = false;
}
```

The corresponding render Code ranges are **1757–1839** and **1864–1942**.
In particular, retain the right edge's `+0.5f`, the bottom edge's absence of
that term, the `<= 4f`/`>= extent-4f` thresholds, and the left/top `2f` target.
These are source-specific corrections, not a symmetric generic clamp. When
button 1 is held, PC **1710** skips these corrections.

PC **1974** invokes `I.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(FF)V` with the
corrected offsets. Only when **selection size == 1 and button 0 is held** do
PCs **1979–2035** enter the snap helper; returned doubles are cast back to
float and written again at PC **2052**. This literal gate also means that
holding both buttons skips the edge corrections but can still enter the snap
helper. “Right drag disables all snapping” is therefore too broad.

Other selected features, source 375–394 / render PCs **2068–2331**, use their
own mouse-minus-grab candidates after the primary has begun moving. Unless
button 1 is held, X is reverted to its previous stored X if `px < 2f` or
`px + sw > W`; Y is independently reverted if `py < 2f` or `py + sh > H`.
There is **no primary-style correction to the boundary** for these followers.
The follower write is PC **2318**. This path has no peer/center snap call.

The private E method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LF;LI;)V`, called
after primary/follower writes at PCs **2062/2328**, is a **recording hook**:
its PCs **11–14** test `isRecording()` and **61** puts an ID/anchor/X/Y record
in a replay map. It is not the disk saver. Conflating this overloaded method
with `HHRCIRORROORRCRIICRRHCROCOHOOH()` would invent per-frame disk writes.

## 5. Center and peer snapping: preserve the literal coordinate reads

E's snap helper has two distinct phases. Its input anchor is the **mouse
region**, computed at render PC **13** by
`E.COIRICIRIIORIRCORHOHICHOHHHRHO(DD)LA;`; it is not necessarily the
renderer anchor. X/Y accumulator values start as the just-written float
offsets widened to double (`AtomicDouble`).

### Center phase (snap Code 58–248; source 479–493)

Unless the mouse region is `BOTTOM_CENTER_L` or `BOTTOM_CENTER_R`:

```java
float[] r = hud.RRIRRHOOHHHOOIROHOOIHRORORIOIC();
float centerX = r[0] + sw / 2f;
float centerY = r[1] + sh / 2f;
// r[] is NOT multiplied by scale in this phase.
float dy = H / 2f - centerY;
// If mouseRegion.vertical == MIDDLE && Math.abs(dy) < 5f:
accumulatorY = accumulatorY + (double) dy;
// and disable Y peer snapping.
float dx = W / 2f - centerX;
// If mouseRegion.horizontal == MIDDLE && Math.abs(dx) < 5f:
accumulatorX = accumulatorX + (double) dx;
// and disable X peer snapping.
```

Vertical phase runs first (**115–181**), then horizontal (**182–248**).
The threshold is **strictly less than 5**, not inclusive. These center tests
do **not** first test the incoming axis permission from edge handling; the
permissions gate the subsequent peer phase. The mixed pre-scale array and
scaled half-dimensions are confirmed by `I.RRIR...`'s Code and the snap
helper's **76–113**. A future port must explicitly decide how to preserve
this literal behavior; silently adding scale multiplication would not be
an evidence-backed extraction of these instructions.

### Candidate order and distance (snap Code 249–384)

Peers are the eligible feature set, copied into a `LinkedList`, sorted, then
collected into another `LinkedList`. Bootstrap **8** binds the comparator to
E `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LI;LF;LF;)I`. Its Code:

- **0–9** returns 0 for null features;
- **24–53** places the moving renderer after a nonmoving renderer;
- **54–178** builds three `java.awt.Rectangle`s: X/Y from the recalculated
  **pre-scale** arrays, width/height from **scaled** dimensions, each cast to
  int (truncation toward zero);
- **188/197** calls E `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/awt/Rectangle;Ljava/awt/Rectangle;)F`,
  whose score (source 583–586) is:

```text
dx = float(max(abs(peer.x - moving.x) - moving.width / 2, 0))
dy = float(max(abs(peer.y - moving.y) - moving.height / 2, 0))
score = dx * dx + dy * dy
```

The coordinate subtraction, `abs`, half-width/height division and `max` are
integer operations before conversion to float. Scores widen to double for
`Double.compare` at comparator PC **201**. The comparator catches exceptions
only around its score calls (PCs **183–204**, handler **205** returning 0).
This is not Euclidean center distance or a general nearest-rectangle solver.

Iteration stops once both axes are locked. It skips the moving renderer and
peers with unscaled width or height `< 1f`. There is no additional orthogonal
overlap predicate in the recovered peer loop.

### Peer deltas and priority (snap Code 390–1059; source 527–579)

Here, unlike the center phase, each renderer's recalculated array **is**
multiplied by its own effective scale, using float multiplication:

```text
peerX = peer.r[0] * peer.scale; peerY = peer.r[1] * peer.scale
moveX = move.r[0] * move.scale; moveY = move.r[1] * move.scale
```

For each ordered peer, check the following deltas in this exact priority.
Each match requires the axis still allowed and `-2f <= delta <= 2f`.
The first match per axis disables that axis for all remaining peers and adds
the **float delta widened to double** to that axis's accumulator.

| Axis / priority | Float delta | Snap Code test → accumulator `set` PC |
| --- | --- | --- |
| X1 left-to-left | `peerX - moveX` | **584–600 → 616** |
| X2 right-to-right | `peerX + peerSw - (moveX + moveSw)` | **639–655 → 671** |
| X3 moving-right to peer-left | `peerX - (moveX + moveSw)` | **702–718 → 734** |
| X4 moving-left to peer-right | `peerX + peerSw - moveX` | **757–773 → 789** |
| Y1 top-to-top | `peerY - moveY` | **820–836 → 852** |
| Y2 bottom-to-bottom | `peerY + peerSh - (moveY + moveSh)` | **878–894 → 910** |
| Y3 moving-bottom to peer-top | `peerY - (moveY + moveSh)` | **941–957 → 973** |
| Y4 moving-top to peer-bottom | `peerY + peerSh - moveY` | **996–1012 → 1028** |

These are zero-gap edge alignments with a ±2 tolerance. The helper does not
insert a 2-pixel separation. It does not recompute candidate geometry after
changing an accumulator; the current renderer fields remain the offsets
written before the helper until render PC 2052. Guide-line drawing uses cached
screen getters and has its own half-pixel terms; those guide terms are not
extra offset corrections.

## 6. Release: choose anchor, preserve placement, then commit

E release `(FFI)V` begins by iterating the selected list, **before** the button
0/1 check. PC **5** is `invokedynamic #12`, and PC **10** calls `List.forEach`.
The `-v` BootstrapMethods entry **12** explicitly binds this callback to:

```text
E.HHHIHHHCCHIORIOORIHOICHOORCOOR:(LF;)V  [REF_invokeVirtual]
```

The callback, source 786–800 / Code **0–224**, reads each renderer's cached
screen origin plus scaled half-size (float half-size widened to double), and
classifies the HUD's **center**. It calls
`E.COIRICIRIIORIRCORHOHICHOHHHRHO(DD)LA;` at PC **45**. That wrapper's
Code **0–33** supplies these double viewport dimensions to the pure
four-double classifier:

```text
width  = (double) bridge$displayWidth()  / (double) G.CHRCIRCOIORRHHICIORRIORROOCCHR()
height = (double) bridge$displayHeight() / (double) G.CHRCIRCOIORRHHICIORRIORROOCCHR()
```

The classifier has **strict** inequalities and ordered branches. For finite
ordinary viewport values its literal decisions are:

| Band | X decision | Anchor |
| --- | --- | --- |
| `cy < height/3d` | `cx < width/3d` | TOP_LEFT |
| same | `cx > width/3d*2d` | TOP_RIGHT |
| same | otherwise | TOP_CENTER |
| remaining `cy < height/3d*2d` | `cx < width/3d` | MIDDLE_LEFT |
| same | `cx > width/3d*2d` | MIDDLE_RIGHT |
| same | otherwise | MIDDLE_CENTER |
| remaining bottom band | `cx < width/3d` | BOTTOM_LEFT |
| same | `cx < width/3d*2d` and `cx > width/3d + width/6d` | BOTTOM_CENTER_R |
| same | remaining `cx < width/3d*2d` | BOTTOM_CENTER_L |
| same | otherwise | BOTTOM_RIGHT |

Equality at one-third height enters the middle band; equality at two-thirds
height enters the bottom band. Equality at two-thirds width is center in the
top/middle bands but right in the bottom band. Preserve `width/3d + width/6d`
and `width/3d*2d` evaluation order rather than substituting mathematically
equivalent expressions with potentially different floating-point rounding.
Classifier Code **0–153** handles top/middle, **154–213** handles bottom.

If the anchor changes, the callback computes **four values before changing
the anchor**. Let `calcX(a,W)` and `calcY(a,H)` be I's two anchor calculators,
with the current offsets still present, and `s` the effective float scale:

```java
double newScreenX = calcX(newAnchor, (double) editorWidth) * (double) s;
double newScreenY = calcY(newAnchor, (double) editorHeight) * (double) s;
double oldScreenX = calcX(oldAnchor, (double) editorWidth) * (double) s;
double oldScreenY = calcY(oldAnchor, (double) editorHeight) * (double) s;
setAnchor(newAnchor);
setOffsets((float) ((double) oldX - newScreenX + oldScreenX),
           (float) ((double) oldY - newScreenY + oldScreenY));
```

Code **90/112/139/166** invokes the calculators, **102/124/151/178**
multiplies in double precision, **183** writes the anchor, **193–212** does
the double subtract/add and final float casts, and **213** writes offsets.
The signs are `oldOffset - newCalculatedScreen + oldCalculatedScreen` on
both axes. Do not negate right/bottom offsets or round them to integers.
Do not simplify away the offsets inside the calculators: they already contain
float rounding. This is the source's placement-preserving reanchor operation;
exact preservation across arbitrary scales/cache histories is not a measured
runtime claim. PC **221** invokes the recording hook, not the disk saver.

### Quick right release, history and save gate

After reanchoring and corner-resize finalization, release PCs **62–86** check:
primary feature exists, released button is 1, elapsed time **<= 250 ms**.
There is no “did not move” condition or movement-distance test here.

Without Shift, quick right release zeros X only for TOP_CENTER and both
BOTTOM_CENTER anchors, zeros Y only for MIDDLE_LEFT/MIDDLE_RIGHT, and zeros
both offsets otherwise. With Shift it zeros both in every case. Center-line
animations and the source click sound accompany those changes. The writes are
release PCs **141**, **191**, **241**, **297**, **353**; source 807–838.

For released button 0 or 1, source 839–864 / Code **361–491**:

- A selection-rectangle operation clears its start, adds the rectangle hits to
  the selection, rebuilds grab entries and sets the primary feature to null
  (**388–440**). It therefore bypasses the later primary-drag save branch.
- If a primary feature still exists (**443–447**), pending snapshots whose
  stored X **or** Y changed are added to undo. Bootstrap **14** binds the
  snapshot-filter callback to E
  `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LU;)V`; Code **16–44** compares only X/Y,
  **45–55** adds changed snapshots. That filter is not an anchor/scale equality
  comparison.
- Pending snapshots are cleared at **469**, primary is cleared at **476**,
  then **479 → 482 → 485** obtains the client, obtains M and calls
  `M.HHRCIRORROORRCRIICRRHCROCOHOOH:()V`. This save call is **not gated by
  whether the snapshot filter found a change**. A click with no offset change
  can still request a save.
- PC **488** calls `G.COIIRORIOORICRRHCHOIHICHOIHOOR:()V`, whose body plays
  the click sound with a 50 ms throttle (G source 243–252). That similarly
  obfuscated call is not an extra save or commit method.

E `close():()V` is **only PC 0 `return`** (source 1030–1032). The adjacent
settings screen has a different `close` implementation. A claim that “the
original movement editor always saves on close/Esc” is not supported by E.
Its resize-release branch records history and clears resize state, but does
not itself add an unconditional disk-save call. Keyboard-only changes likewise
need a separately proven persistence trigger; see the limits below.

## 7. The save route reaches the original serializer and file writer

The exact static disk route from E release PC 485 is:

```text
E.CRHICOOOCRHRIIHHOHHCRHICHIHROC:(FFI)V
  -> M.HHRCIRORROORRCRIICRRHCROCOHOOH:()V       [inherited S default]
  -> S.RCCCHHOIROHHRCCHROIRHCOCCCOICO:(Z)V     [false]
     -> Q.CRRRHIIOROHIIOHRHHHRHOHIHCROHC:(Lcom/google/gson/JsonObject;)V
        -> F.CRRRHIIOROHIIOHRHHHRHOHIHCROHC:(Lcom/google/gson/JsonObject;)V
           -> B's component-dispatch implementation (for features using B)
              -> J.CRRRHIIOROHIIOHRHHHRHOHIHCROHC:(Lcom/google/gson/JsonObject;)V
                 -> R's common position serializer (for R renderers)
     -> java/io/FileWriter.<init>:(Ljava/io/File;)V
     -> com/google/gson/Gson.toJson:(Lcom/google/gson/JsonElement;Ljava/lang/Appendable;)V
     -> java/io/Writer.close:()V
```

The qualified `M` method reference at the call site is inherited through Q;
`S` supplies its default body. `Q` implements S and M extends Q. Do not
invent a same-simple-name method body on M or assume every feature's virtual
serializer dispatches to B/R.

| Evidence | Exact method / PCs |
| --- | --- |
| Save delegation | S `HHRCIRORROORRCRIICRRHCROCOHOOH()V`: **1** loads false, **2** invokes `RCCCHHOIROHHRCCHROIRHCOCCCOICO(Z)V` |
| Destination filename | M `CHHCIHCHCHIIHOCICIICHHCRCOOOOI()Ljava/lang/String;`: **0** loads `mods.json` |
| Destination directory | M `ORCHOHHRRIHOOOHIHRRHHOOROIOORR()Ljava/io/File;`: **4–25** combines the configured base directory with the selected profile's `getName()`, **31–34** appends the filename |
| Save inhibition | S `(Z)V`: **0–40** can return during its replay-related global mode, except for a specific manager identity |
| Existing-file merge | S `(Z)V`: **62–121** may load an existing JSON object when `false`, preservation enabled and file exists; Q `RIHHCOORHOIOORCHCHICRCHRCIOCIO()Z` returns true |
| File creation and serializer | S `(Z)V`: **203–214** creates absent file or returns; **218** calls virtual `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject)` |
| Root/module serialization | Q same JsonObject method: **9** adds version, **53** calls F serializer on a fresh object, **63–80** adds it under feature ID only if nonempty |
| Component serialization | B same JsonObject method: **2** obtains savable components, **32** invokes J serializer on each, using the same module object; source 309–317 |
| Component eligibility/order | B `HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Ljava/util/List;)Ljava/util/List;`: **40–53** filters J instances, **82–91** sorts by priority; source 345–354 |
| Write/close | S `(Z)V`: **228** constructs FileWriter, **249/262** serializes with one of its Gson instances, **285** closes; exceptional close at **295**, outer failure handler **316–348** |

This review reads **the source and Code that construct the destination**;
no selected-profile name, private config contents, or actual destination file
was accessed. The save method returns void and catches failures. Reaching its
call site proves a request, not successful durable storage. Existing root JSON
may be preserved; if a feature serializes to an empty object Q skips replacing
that feature, so absence of a newly emitted key is not universally proof that
an old key was deleted from an existing file.

### Common position JSON versus exported properties

R's position serializer `(Lcom/google/gson/JsonObject;)V`:

- PCs **0–19** write raw stored float `x` only when it is not `0f`.
- PCs **22–41** do the same for `y`.
- PCs **44–92** write the anchor ID as `position` if either offset is nonzero
  or current anchor ID differs from the constructor anchor ID, compared with
  `String.equalsIgnoreCase`. It does not serialize screen coordinates here.
- There is no `scale` write in this specific method. Scale is a separate
  option/component concern, not a field to invent in this position serializer.

R `load(JsonObject)V` restores the constructor anchor if `position` is missing,
JSON-null or has an unknown ID (**0–55**); loads missing/null X/Y as **zero**
(**58–127**, not constructor offsets); then calls the raw offset setter at
**131**. The manager load side Q `load(JsonObject)V` calls F `load` at **142**;
B `load` dispatches components through its private
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/google/gson/JsonObject;Ljava/util/List;)V`
(J `load` call at **51**, source 326–342).

R `CROCHIIHCCCCORCIRCORRIORIHIROO()Lcom/google/gson/JsonElement;` is a
**different export**: its Code **15–16/30–31** multiplies X/Y by `2f`, and it
also exports effective scale and position (source 208–214). That `*2` must not
be applied to the original drag grab, setter, reanchor or persisted offsets.

## 8. Adjacent input paths and explicit proof limits

The following recovered facts keep the drag route from being mistaken for a
complete editor implementation:

- E `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CLK;)V` is the keyboard override,
  source 941–1023. Ctrl-Z/Ctrl-Y group history by snapshot timestamp, restore
  scale/anchor/offsets and invoke the recording hook. Ctrl-X snapshots/disables
  selected features. These are separate from mouse-release persistence.
- Its arrow path writes `storedX + dx`, `storedY + dy`, with left/up `-1`
  and right/down `+1` (keyboard Code **833–980**, setter **980**), then calls
  the recording hook (**990**). E `update()V` repeats held-arrow movement only
  after its counter is **>10**, doubling the deltas after **>20**; its setter
  is PC **228**, recording hook **238**. The counter resets when no direction
  is held or selection is empty. The recovered methods do not contain a disk
  save call for these arrow writes.
- Corner resize is in E render source **414–449** and press **736–747**.
  It is a different state machine involving corner choice, option limits,
  effective scale and decimal rounding. No resize helper or scale policy is
  extracted by this deliverable. Its history bookkeeping does not prove an
  unconditional scale-save-on-release or scale-save-on-close behavior.
- E's component calls are virtual/interface calls. The common R setter and
  serializer are proven bodies, but individual renderer overrides and child
  movers may change behavior. This document does not assert that every HUD
  uses R unchanged or that every component was activated/registered.
- Cache updates are not performed by the raw offset setter. The editor can
  therefore consume cached and recalculated positions in one frame. The exact
  original frame ordering between common HUD rendering, hover, drag, snap,
  reanchor and external events needs runtime evidence. Tests against a helper
  supplied with guessed fresh cache values would not establish that ordering.
- Opening/closing the original screen through version-specific Minecraft
  bridges, keybinding activation, framebuffer equivalence, private profile
  contents, actual filesystem success, keyboard/resize persistence triggers,
  and every module's custom editor behavior remain unobserved here.

### Extraction decision and implementation boundary

**No new `HudEditor*` core/test files were added.** The arithmetic and ordering
above are sufficiently recovered for implementation review, but a complete
drag/snap helper would need an explicit contract for cached screen coordinates,
recalculated pre-scale coordinates, normalized viewport and effective scale.
In particular the center phase and distance sort use mixed units differently
from peer edge deltas. A normalized, “cleaned up” snap helper would silently
change original behavior; a helper that reimplemented scale/grid selection
would duplicate the main agent's work.

The scope deliberately ends at usable evidence and exact formulas. There is
no helper awaiting compilation and no claim of tested helper behavior. A later
implementation can use this document to test the meaningful boundaries:
zero-distance drag, negative/right/bottom offsets, asymmetric edge corrections,
single versus group drag, both-button state, strict center threshold versus
inclusive peer threshold, peer priority, exact region boundaries, reanchor
casts, quick-right release and raw-offset serialization. Those are proposed
verification targets, **not tests run by this deliverable**.

## 9. Reproducing the evidence and verification status

Run from the project root with the supplied original JAR one directory above
and `JAVA_HOME` pointing to JDK **21.0.11+10**. `javap` inspects class files;
these commands do not run the target client's code. No dependencies or network
are needed. The dotted names below are the exact classes, not port classes.

```powershell
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -v -p com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCIHRCIHIIRIRCCRORROORHRRRICCC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

All nine class/metadata inspections above were performed successfully for
this review using the supplied JDK 21 binary (some output was filtered by
method/BootstrapMethods for reading). The document's input handlers, float and
double boundaries, edge constants, snap priorities, callback identity,
reanchor signs, inherited save implementation and serializer PCs were checked
against that output and the corresponding readable source.

**Verification:** evidence/source review only. No JUnit, Gradle test, full
build, production launch, original-client activation or original config write
was run. There are no new executable files requiring a `*HudEditor*` JUnit
run; the main agent's Gradle work was not interrupted. Original source/JAR
and private configs were not modified, and no private config data was read.

Related evidence: [HUD-PLACEMENT.md](HUD-PLACEMENT.md) covers the placement
calculator; [HUD-EVENT-FLOWS.md](HUD-EVENT-FLOWS.md) covers static HUD event
bindings. Their runtime/activation limits still apply. This document closes
the **static editor drag/snap/save-route evidence gap**, not those separate
runtime, policy or all-module fidelity gaps.
