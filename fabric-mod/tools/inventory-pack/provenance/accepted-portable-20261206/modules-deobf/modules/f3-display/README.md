# F3 Display portable implementation

The implementation consists of `F3Display.java` (children/settings/state/layout
and painting), `DebugProvider.java` (typed snapshots) and `ChartHistory.java`
(ring buffers, sample cadence, formatting/scales). It uses Java 17 and shared
`HudCanvas`, `HudPlacement`, `Anchor`, `HudColor`; no Minecraft imports or original
classes are executed. `DebugCanvas` requires actual profiler pie/histogram primitives.

The exact inventory owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

The mapped source root is
`D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_19/`.
`F3Display`, `C_03122` (child and mover), `C_03130` (elements), `C_03117`
(values), `p_23/C_03125/C_03126` (painters/measuring sinks),
`p_10/C_03119/C_03120` (target cache) and `p_66/C_03131..C_03136` (charts)
are the source closure used here. [evidence/source-map.json](evidence/source-map.json)
records all exact original owners, methods, descriptors and source hashes. Fresh
original `javap -c -p -s` output includes the module, mover, painter, value helper,
target helper, all charts, animation base/easing and anchor enum. The original
JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Source method / lines | Exact original method evidence | Implemented behavior |
| --- | --- | --- |
| `F3Display.<init>`, 50–70; `m_15747`, 84–109 | `f3.javap.txt` | Parent disabled default, animation options, ordered two-pass child painting and retained-profiler cleanup |
| `F3Display.m_15755/m_15756`, 253–288 | Original `IORRHOHOIIIHHCRCHHCIRIHHHRCOHR()Ljava/util/List;`, F1 PCs 147–321 | Six original IDs/names/colors/element sets; exact current offsets/anchors and pie scale |
| `F3Display.load`, 211–230 | `f3.javap.txt`, F4 PCs 16–127 | Install defaults only when addedDefaultModules key is absent and restored child map is empty |
| `C_03122`, 40–64; `m_15800`, 134–142 | `C_03122.javap.txt` | All child defaults/options; deterministic timestamp ID and Java Random hash-seeded colors |
| `C_03122$C_03123.m_15828`, 225–265 | Original `ICOIIRIRRICCHHCCHRIHCHIROCOOHO`, `child.javap.txt`, F13 PCs 33–191 | Resting anchor coordinates, source float conversions, axis-specific offscreen endpoint and double lerp |
| `C_03122$C_03123.m_15193`, 360–395 | Original `CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z`, F14 PCs 0–189 | Debug/alwaysShow transitions, enter/exit durations, measured extent, animation continuation and editor visibility |
| `C_02030`, 28–82; `C_02038.m_09444`, 13–15; `C_02033.m_09444`, 16–18 | Original animation owners in `C_02030/C_02038/C_02033.javap.txt` | Millisecond remaining-time calculation, reverse-on-exit and squared easing |
| `C_03125.m_15840/m_15841`, 55–117 | Original `RHRIIIOICIOOICOHOIHHIIRORHORIR([Ljava/lang/String;)V` and `CRRRHIIOROHIIOHRHHHRHOHIHCROHC`; `painter.javap.txt`, F9 | Per-row LEFT/RIGHT/CENTER background/text alignment, integer text coordinates, alternating label/value colors and font-height steps |
| `C_03125.m_15843/m_15844`, 154–253 | Original `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`; `painter.javap.txt` | Pie size, palette, optional custom first color, root separator, label orientation, global percentages and legend outside nominal bounds |
| `C_03125.m_15847/48/49`, 286–297 | F10–F12; `painter.javap.txt` | Accumulation, minimum width 40, zero-content height fallback to font height |
| `C_03126$C_03128`, 118–155 | `C_03126.javap.txt`, F5–F8 | Null row omission, joined text measuring, nominal pie 150x150 and other chart 242x52 reservations |
| `C_03117.m_15735`, 283–326 | Original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DI)Ljava/lang/String;`, `C_03117.javap.txt` | Long-based truncation/padding and negative-zero suppression, not locale rounding |
| `C_03117.m_15709..m_15730`, 51–255 | `C_03117.javap.txt` | Positions, chunk/region masks, facing/pitch, light/day, entities, sounds/mood, server/post-effect, GPU/heap/hardware values |
| `C_03119.m_15787/m_15789`, 30–95 | `C_03119.javap.txt` | Typed 20-block pick, per-frame block/fluid cache, first-child empty-fluid policy, target properties/tags and version branches |
| `C_03136.m_15878`, 47–67; `m_15887`, 118–187 | Original `RCOICIHIROCHHIHOICCIIOOIRHOHII(I)V` and `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; `C_03136.javap.txt` | Ring overwrite sum/maximum, chronological histogram, borders/label/grid and unsupported-version preview message |
| `C_03131..C_03135` | Corresponding original helper disassemblies | GPU/RAM 100ms, FPS >=50ms, bandwidth >50ms, logarithmic bandwidth, original grid boundaries and units |

Parent defaults are `enabled=false`, `enterAnimationDuration=0.25`,
`exitAnimationDuration=0.05` (both `0..1` seconds), `onlyMoversInF3=true`.
Display defaults are shadow true, background false, background color `1426063360`,
white label/value. New children start enabled, named `New Module`, with empty
elements, alwaysShow false, autoAlign true, explicit alignment `alignLeft`,
overrideDisplayOptions true and `(0,0,TOP_LEFT,scale=1)`; scale range is `0.25..5`.
All child-specific booleans from source lines 49–64 are present. Source's duplicate
`showProperties`/`showTags` keys belong to the block and fluid option groups;
portable fields `fluidShowProperties/fluidShowTags` preserve the distinct values.
Element IDs are exact lowercase enum IDs; enum order determines rendering order.
Reduced-debug restrictions, source preview data and version thresholds use the
original internal Minecraft-version ordinal supplied by the adapter.

The six defaults retain Y offsets `0,36,117,0,81,-67.5`; the right-side children
and `BOTTOM_RIGHT` pie anchor are preserved, with pie scale `0.5`.
`BOTTOM_CENTER_L` has horizontal RIGHT and `BOTTOM_CENTER_R` horizontal LEFT in
the original anchor enum: neither is treated as a middle-axis animation/alignment.
Text/chart sizes publish after drawing, so anchor and row alignment use the prior
size unless the transition's explicit measuring pass updates it. All backgrounds
are emitted before any child foreground. Pie legends can exceed the reported
150x150 reservation; the source's nominal measurement is intentionally retained.
Optional display color effects sample at position 0, as the original raw text
bridge calls do. `Frame.scaleDivisor` and `positionGridFactor` preserve the common
scale/grid inputs. Frame clock and heap are explicit for deterministic operation.

The coordinate audit follows `C_03122$C_03123.m_15832`, lines 303–307: both
painting passes push and scale without adding a child-origin translation. Text,
pie centers/legends, graph borders and histogram inputs retain their actual
absolute coordinates. Row/graph RIGHT alignment is `x + (childWidth-rowWidth)`;
CENTER is `x + (childWidth-rowWidth)/2`, as in `C_03125.m_15840/41/46`.
Text segments use measured advances and truncate each absolute font position.
Unavailable-chart centering preserves `C_00396.m_01441`'s two truncations:
truncate the center first, then truncate `integerCenter - stringWidth/2`.
Pie legend Y uses `y+150+2`; graph background endpoints use `(x+1)+240` and
`(y+1)+50`; unavailable-message Y subtracts the grouped `fontHeight/2+1`.
The pie/histogram callbacks retain the source primitive boundaries and absolute
inputs; their version-specific rasterization remains an adapter responsibility.

`DebugProvider` has no made-up defaults: unimplemented selected services throw.
Null snapshots mean known absent player/server/target/post effect; live profiler
null/empty retains its last nonempty result until no child is prepared. There are
typed providers for actual block/fluid picks (including partial tick, properties,
tags), entity counts, packed light, sounds, hardware and Lunar resource/Turbo/JIT
rows. Fixed target/profiler values are used only in original editor-preview paths.
`ping` and `packetBytes` accept adapter events; chart demand is exposed so the
adapter knows which original collectors would be active. No networking occurs here.

Remaining integration boundaries are the host registry/effective-enable context,
JSON/GUI option registration and persistence, vanilla debug suppression, the two
original render-event phases, producer delivery for ping/network counters and
GPU/heap snapshots, and actual font/pie/histogram rasterization. `DebugCanvas`
requires implementations for both chart primitives; they cannot silently no-op.
Profiler path navigation, native backend batching and renderer-version plumbing
belong to the adapter. This implementation has been tested as portable logic and
render commands, without launching Lunar, Minecraft or a native renderer.

Run the shared offline builder for `coordinates`, `direction-hud`, `f3-display`.
`F3DisplayTest.main` covers six-child load/reset defaults, element restrictions,
number boundaries, squared enter/exit endpoints, special anchors, two-pass ordering,
negative chunk/region arithmetic, genuine typed target fixtures and cache policy,
profiler retention, version messages, ring wrap/max eviction, strict cadence
boundaries, bandwidth units, color sampling, scale/grid and draw-failure restoration.
Fractional font/coordinate regressions cover all three alignments, both scale-only
passes, measured segment advances, prior dimensions, absolute pie/legend and
histogram inputs, graph backgrounds and double-truncated version messages. A
RIGHT-alignment fixture distinguishes source expression order at an integer font
boundary (`125` versus `126`).
