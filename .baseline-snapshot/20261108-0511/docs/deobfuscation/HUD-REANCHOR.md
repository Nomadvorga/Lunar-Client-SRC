# Source-backed HUD region selection and reanchor

Implemented in `src/main/java/dev/renderhud/core/HudReanchor.java` with the
matching `HudReanchorTest`. The helper uses the existing `HudAnchor` and
`HudPlacement` APIs without changing either one.

## API and stable inputs

```java
HudAnchor selectRegionAnchor(double centerX, double centerY,
                             double regionWidth, double regionHeight)
HudPlacement.Offsets reanchorOffsets(
    HudAnchor oldAnchor, HudAnchor newAnchor,
    double viewportWidth, double viewportHeight,
    float width, float height, float scale,
    float oldOffsetX, float oldOffsetY)
```

`selectRegionAnchor` takes a finite point and finite, nonnegative region
dimensions in one normalized coordinate space. It does not clamp the point.
`reanchorOffsets` takes non-null anchors, finite nonnegative viewport/HUD
dimensions, a finite positive effective scale, and finite stored float offsets.
The viewport and effective scale are caller inputs; this API does not select
global GUI scale, effective scale, grid factor, or snapping policy. It returns
new offsets only; the caller owns the anchor write and any renderer/config
integration. Equal anchors return the stored offsets unchanged.

## Exact region classifier

The original readable source is
`../decompiled/render-complete/readable/com/moonsworth/lunar/client/`
`COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/`
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`, lines 615–644. Its pure four-double
classifier is ordered as follows:

* top and middle use strict `< width / 3d`, `> (width / 3d) * 2d`, and the
  corresponding height tests; equality at one-third height enters middle;
* bottom begins at `y >= (height / 3d) * 2d`; equality at two-thirds width is
  `BOTTOM_RIGHT` in this band;
* the bottom-center interval is `x < (width / 3d) * 2d`, with
  `x > width / 3d + width / 6d` selecting `BOTTOM_CENTER_R`, otherwise
  `BOTTOM_CENTER_L`.

The implementation retains that branch order and evaluation order. The
existing enum's distinct `BOTTOM_CENTER_L` and `BOTTOM_CENTER_R` values are
therefore preserved rather than collapsed.

## Exact reanchor operation

The original editor release callback is the same readable source, lines
784–800. For a changed anchor it computes the new and old anchor calculations
before writing the anchor, multiplies each calculated coordinate by the
effective float scale in double precision, then writes:

```java
(float) ((double) oldOffset - newCalculatedScreen + oldCalculatedScreen)
```

`HudReanchor` obtains each calculated coordinate from `HudPlacement.calculate`
with the old stored offsets still supplied. Its pre-scale coordinate is a
float, matching the common renderer calculator's float base and float
`offset / scale` addition; the helper widens that float before double scale
multiplication and performs the final cast to float. It does not negate
right/bottom offsets, round to integers, or simplify away the offsets inside
the calculator.

## Original source/javap evidence

The supplied original JAR was inspected read-only with `javap -c -p -s` for
the classifier/editor owner and common renderer owner. The classifier Code
method `(DDDD)` is PCs 0–213: top/middle branch boundaries are PCs 0–153 and
bottom branches are PCs 154–213. The release callback Code is PCs 0–224;
the classifier call is PC 45, new-anchor calculation is PCs 90–102 and
112–124, old-anchor calculation is PCs 139–151 and 166–178, the anchor write
is PC 183, and the offset arithmetic/final `d2f` casts are PCs 193–212.
The callback is bound by BootstrapMethods entry 12 to
`HHHIHHHCCHIORIOORIHOICHOORCOOR:(LF;)V`.

The common renderer source is
`../decompiled/render-complete/readable/com/moonsworth/lunar/client/`
`OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/`
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`, lines 131–187. Its `javap` Code
shows double viewport division, float anchor-base operations, float
`x / scale` or `y / scale` addition, and final `f2d`; these are the operations
reused through `HudPlacement`.

Reproduction commands, from `fabric-mod/` and without executing target code:

```powershell
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s `
  com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -c -p -s `
  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
& "$env:JAVA_HOME/bin/javap.exe" -classpath ../lunar-original.jar -v -p `
  com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

## Checks and limits

`HudReanchorTest` checks all ten regions, strict boundary behavior, both
bottom-center distinctions, exact formula signs, double intermediates and
final float casts, same-anchor preservation, and invalid inputs. The helper
does not implement drag input, cached-origin ordering, snapping, scale/grid
selection, renderer mutation, quick-right release behavior, save calls, or
schema changes. Original-client activation and runtime/filesystem behavior
remain outside this source-and-bytecode-backed core API.
