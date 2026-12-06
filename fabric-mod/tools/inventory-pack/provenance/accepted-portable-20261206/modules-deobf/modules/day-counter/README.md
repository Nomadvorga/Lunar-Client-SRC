`DayCounterModule` implements `DAY_COUNTER` as Java 17 logic and an actual text HUD. Its only runtime inputs are a world snapshot and the original module translation service. It depends on the coordinator's API/core/render sources and the JDK, with no external library or game imports.

The exact original owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

It maps to `com/moonsworth/lunar/client/p_62/p_09/p_17/DayCounter`; its nested HUD maps to `DayCounter$C_03110`. The original nested owner's suffix is `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`. Identity comes from [modules.csv](../../inventory/modules.csv), `D:/Lunar-Client-SRC-deobf-work-20261202/mapping.tiny`, and the [captured manifest](../../reference/batch-01/manifest.json). The unit is `VERIFIED`, allowing block layout, bridge flags, and synthetic names. The captured source SHA-256 is `9f20f3c25fdd11568d5837a12696400c923777267daec84d02fe1f083cc20a27`.

The authoritative JAR SHA-256 recorded by the manifest is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Static `javap -p -c` output is retained in [DayCounter.javap.txt](evidence/DayCounter.javap.txt) and [DayCounter-C_03110.javap.txt](evidence/DayCounter-C_03110.javap.txt). These inspect classfiles without loading or executing client classes.

| Source evidence | Implemented behavior |
| --- | --- |
| [DayCounter constructor and m_14855](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_17/DayCounter.java) | Disabled by default; option key `useWorldType`, default `false`. |
| `DayCounter.C_03110.<init>, m_15369` | Offset `(0,0)`, `TOP_CENTER`, height min/default/max `10/18/22`, width `46/56/62`. |
| `DayCounter.C_03110.m_15366` | Require both world and world info. Select `gameTime` normally or `dayTime` when `useWorldType=true`; divide by `24000L` with Java signed truncation. Only exactly `1` selects translation key `day`; every other result selects `days`. |
| `DayCounter.C_03110.m_15366` missing-world branch | Ordinary HUD returns null. Editor returns translation key `days` with count `21`, including when a world exists without world info. |
| `DayCounter.C_03110.m_15370`, `C_04307.m_24285(false)` | Preserve stored `staticBackgroundWidth=true`, while the effective policy always uses measured width. |
| [C_04338.m_15191](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_66/C_04338.java) | Shared scalar painter supplies actual background, optional border, text, brackets, scale and colors. Scalar baseline is `height/1.88-fontHeight/2+0.5`. |
| [C_04309 anchor/render dispatch and persistence](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_66/C_04309.java) | Placement uses previous dimensions before the current frame measures text. Position loading defaults absent offsets to zero; position reset restores offsets without changing anchor. |
| `p_54.C_02712.m_09395/load`, `C_02748.m_12596`, `p_62.p_23.C_04295` | Save nondefault preferences under `options`, ARGB color values as `{value:...}`, module enabled state and position. No world/day accumulator is persisted. |

Use a persistent module instance and its persistent `settings().hud`; the shared renderer caches prior dimensions using that identity. `render(canvas, Input, translations, width, height)` returns the measured layout and issues drawing calls. A `StateProvider` overload captures a snapshot. The caller applies global game visibility rules before calling; the module applies its preference gate and permits editor previews. Translation is delegated instead of assuming English text.

The HUD geometry audit preserves these exact source values, from `DayCounter.C_03110.<init>/m_15369` and shared `C_04309`/`C_04338`:

| Property | Exact value or formula |
| --- | --- |
| Constructor offset, anchor, scale | `(0,0)`, `TOP_CENTER`, scale option `1.0` (range `0.25..5`). No module scale multiplier. |
| Placement before optional position-grid rounding | With effective scale `s`, viewport width `V` and cached prior width `pW`: `x=V/(2*s)-pW/2`, `y=2`. The top edge contributes `2*s` viewport units. |
| Initial/stored size | Constructor background options `56x18`; actual cached dimensions start at zero. Width bounds `46..62`, height bounds `10..22` constrain options, not measured dynamic content. |
| Background and horizontal inset | Background defaults on; centered text. Effective width is always `textWidth+8`, giving four local units on each side. Stored static-width preference remains true. |
| Height and scalar baseline | Static height defaults on at `18`. Dynamic height is `fontHeight+8`. Text y is `H/1.88f-fontHeight/2+0.5f`; the eight-unit dynamic height allowance is not a replacement for that baseline. |
| Brackets and gaps | With background off and brackets on, measure `[value]`, with no extra padding or inserted spaces. Bracket and value advances come from the font; the shared painter compensates its shadow advance. Height becomes `fontHeight`. |
| Border | Default off, thickness `b=0.5`. When enabled, it extends outside each background edge by `2*b` (one local unit at the default), without changing layout size or text inset. |

All local padding, dimensions and baseline offsets scale by `s`. Constructors keep initial option dimensions as direct fields. UI adapters call `hud.setBackgroundSize(width,height)` when a background dimension changes, reproducing the `C_04338` option listeners' immediate `m_16928(width,height)`. Config loading also publishes changed dimensions through that method; unchanged options do not create a callback. The next anchor calculation uses the published option dimensions even though this module then draws its forced dynamic width, and the following frame uses the newly measured dimensions. The module never replaces its renderer or settings during that sequence.

The ordinary HUD draw path follows `C_04309.m_24295`: push and scale only, represented by `canvas.push(0,0,s)`. Backgrounds/borders and text use absolute unscaled source coordinates. CENTER evaluates `originX+W/2-textWidth/2` in that order; text y is `originY+(H/1.88f-fontHeight/2+0.5f)`. Returned `Layout.textX/textY` remain local metrics and must not replace that absolute arithmetic. Tests check raw draw coordinates and float bits at a fractional origin, then use a quantizing font adapter fixture to verify bracket advances consume absolute coordinates before shadow compensation.

`save()` returns a JSON-compatible map at schema 26, and `load()` accepts that normalized schema. `resetPosition()` mirrors the original position component's offset reset. Loading preferences does not create a synthetic world or cache a day count.

The local config codec covers known scalar options, positions and static ARGB colors. As in `C_02697.m_12510` and `C_02712.load`, absent numeric options restore declared defaults, while rejected numeric values preserve the existing option. Historical migration through `p_57.p_10.C_02788` and serialized `C_02748` chroma options remain host codec boundaries and throw `UnsupportedOperationException`. Runtime `HudColor` effects are supported by the shared painter; attempting to serialize one also throws. Malformed booleans/colors and config objects throw rather than reproducing the original DFU error logging and partial recovery. Unknown config keys and server override provenance are not round-tripped by this local codec. Pixel parity still depends on the host font, draw backend, global visibility gates, effective GUI scale and `positionGridFactor`; no game visual comparison was run.

Run from the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('day-counter','playtime','stopwatch')
```

[DayCounterModuleTest](src/test/java/dev/lunarmodules/modules/daycounter/DayCounterModuleTest.java) is a public static main. Its source-derived fixtures cover absent world/info, editor previews, zero/one/multiple/negative days, division boundaries and `Long.MAX_VALUE`, time-source selection, disabled rendering, bracket calls, dynamic-width policy, scalar baseline, first/settled frames and changing centered width, settings persistence and position reset. Tests use a recording canvas and execute only portable code. Java compilation targets `--release 17`.

Verified by build run `20261204-180409-9624c787` (`../../build/runs/20261204-180409-9624c787/result.json`): main compilation passed, all four selected/shared suites passed, and this module passed 104 checks. The geometry audit covers constructor defaults, two-unit edge placement, scale/offset ordering, four-unit horizontal padding, static/dynamic height and exact scalar baselines, absolute text/fill coordinates, CENTER float evaluation order, quantized bracket advances, all four `2*b` border rectangles, immediate UI/config resize callbacks and settled frames. The result records source/artifact hashes and confirms no original client execution or dependency downloads.
