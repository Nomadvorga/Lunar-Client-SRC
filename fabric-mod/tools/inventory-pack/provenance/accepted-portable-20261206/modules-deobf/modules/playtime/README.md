`PlaytimeModule` implements `PLAYTIME`, its thirteen time formats, replay interception and actual scalar HUD drawing in Java 17. Playtime is elapsed wall-clock time since the client's utility class initialized. World joins, disconnects and HUD toggles do not reset it. Dependencies are the JDK and the coordinator's API/core/render sources.

The exact original owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHCIOIHHOIIRHHRCCCICOHCCRHOHCI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

It maps to `com/moonsworth/lunar/client/p_62/p_09/p_46/Playtime`. Identity is recorded by [modules.csv](../../inventory/modules.csv), `D:/Lunar-Client-SRC-deobf-work-20261202/mapping.tiny`, and the [captured manifest](../../reference/batch-01/manifest.json). The unit is `VERIFIED` with synthetic-name allowances, and its captured source SHA-256 is `0c5d8bb4412353a508f74f666ebe03c7da9739f20fdcbf27515e829f8ad9f92e`.

The manifest identifies authoritative JAR SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. [Playtime.javap.txt](evidence/Playtime.javap.txt) and the helper evidence in this directory were generated with static `javap -p -c` against that JAR, without client execution.

| Source evidence | Implemented behavior |
| --- | --- |
| [Playtime constructor](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_46/Playtime.java) | Default disabled; `(90,46)`, `TOP_LEFT`, height bounds/default `10/18/22`, width `60/80/120`. |
| Constructor HUD lambda | Subtract `C_04728.f_15710` from `System.currentTimeMillis()`, then intercept using exact key `time`, then format. No clamp or absolute value is applied. |
| `util.C_04728.<clinit>`, [C_04728.javap.txt](evidence/C_04728.javap.txt) | The start value is assigned by `System.currentTimeMillis()` once at static initialization. `Input.sessionStartMillis` represents this host timestamp. |
| `Playtime.m_14855` | Option key `timeDisplayOption`, default `DEFAULT`. |
| `Playtime.m_16367` | `12:34:56` is metadata preview. The editor HUD still calls the live-time lambda. |
| `util.C_04822.m_26205`, [C_04822.javap.txt](evidence/C_04822.javap.txt) | Preserve Java signed division/remainders and `String.format` locale. Built-in hour formats wrap modulo 24. |
| `C_04822.C_04823`, [C_04823.javap.txt](evidence/C_04823.javap.txt), and `C_04824`, [C_04824.javap.txt](evidence/C_04824.javap.txt) | Preserve option IDs, declaration order, display labels, format strings and hour/second/millisecond flags. |
| `C_04307.m_24285(false)` | The stored static-width preference defaults true; effective width always measures text. |
| [C_04338.m_15191](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_66/C_04338.java), [C_04309](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_66/C_04309.java) | Real scalar background/border/bracket/text painting and anchored placement using the previous frame's size. |

The option IDs and example output at `45,296,789` milliseconds are:

| ID | Output |
| --- | --- |
| DEFAULT | `12:34:56` |
| COMPACT_1 | `12:34` |
| COMPACT_2 | `12:34:56.789` |
| COMPACT_3 | `12:34:56:789` |
| SPREAD_1 | `12 : 34 : 56` |
| SPREAD_2 | `12 : 34` |
| SPREAD_3 | `12 : 34 : 56 . 789` |
| SPREAD_4 | `12 : 34 : 56 : 789` |
| EASY_1 | `12h 34m` |
| EASY_2 | `12h 34m 56s` |
| EASY_3 | `12h 34m 56s 789ms` |
| STOPWATCH | `45296.789s` |
| MILLISECONDS | `45296789ms` |

`EASY_1`/`EASY_2`/`EASY_3` also retain their original space-padding for small values. Negative values and long overflow are intentionally retained. For example, `DEFAULT(-61001)` produces `0:-1:-1`; timer children have a separate clamp which does not apply here.

Provide `Input(currentTimeMillis, sessionStartMillis, locale, editor)` and a `ReplayValueProvider` to `render`; `LIVE` is the explicit identity replay provider. A `StateProvider` overload is available. Keep the module, renderer and HUD settings alive across frames so right/center anchors follow the source's placement-before-measurement order. The caller supplies global game visibility rules; editor rendering bypasses the preference gate.

The HUD geometry audit preserves the constructor and general HUD spacing exactly, following `Playtime.<init>`, `C_04309` and `C_04338`:

| Property | Exact value or formula |
| --- | --- |
| Constructor offset, anchor, scale | `(90,46)`, `TOP_LEFT`, scale option `1.0` (range `0.25..5`). No module scale multiplier. |
| Placement before optional position-grid rounding | With effective scale `s`, `x=2+90/s`, `y=2+46/s`; after drawing scales, the viewport origin is `(90+2*s,46+2*s)`. Thus scale 1 gives `(92,48)` and scale 2 gives `(94,50)`. |
| Initial/stored size | Constructor background options `80x18`; actual cached dimensions start at zero. Width bounds `60..120`, height bounds `10..22` constrain options, not dynamic measured content. |
| Background and horizontal inset | Background defaults on; centered text. Effective width is always `textWidth+8`, giving four local units on either side, while the stored static-width preference remains true. |
| Height and scalar baseline | Static height defaults on at `18`; dynamic height is `fontHeight+8`. Text y is `H/1.88f-fontHeight/2+0.5f`, retaining both the `1.88f` divisor and `+0.5f`. |
| Brackets and gaps | With background off, brackets default on. Measure `[value]` without extra padding or inserted spaces. Font advances position brackets/value; shadow advance is compensated by the shared painter. Height is then `fontHeight`. |
| Border | Default off; thickness `b=0.5`. Enabled border extends `2*b` outside every edge (one local unit by default), with no change to measured HUD size or text inset. |

Local dimensions, padding and baseline offsets scale by `s`, while constructor x/y offsets contribute after division by `s`. The shared renderer continues using prior dimensions for anchors that depend on size. A UI adapter must call `hud.setBackgroundSize(width,height)` when a dimension changes; config loading now also calls it for changed dimensions, mirroring the original option callbacks. That next frame anchors using the published option dimensions before measuring the module's forced dynamic width; the following frame anchors using the measured width. An unchanged config does not publish another resize. Constructor defaults remain direct field initialization, preserving the original zero-size first-frame state.

The ordinary HUD draw path uses `canvas.push(0,0,s)`, matching `C_04309.m_24295` push/scale without origin translation. Text, backgrounds and borders receive absolute unscaled coordinates. CENTER computes `originX+W/2-textWidth/2` in source order, and text y is `originY+(H/1.88f-fontHeight/2+0.5f)`. `Layout.textX/textY` are local metrics; adding them later can change float rounding and font quantization. The tests verify raw absolute drawing, a fractional-origin float-bit fixture, and bracket advance through an explicitly quantizing font adapter.

`save()` and `load()` preserve known schema-26 preferences, enabled state, position and static ARGB colors, following `p_54.C_02712.m_09395/load`, `C_02748.m_12596`, `p_62.p_23.C_04295`, and `C_04309.load/m_09395`. The process timestamp and elapsed time are never persisted. Absent stored offsets load as zero, while `resetPosition()` restores `(90,46)` without changing the anchor.

As in `C_02697.m_12510` and `C_02712.load`, absent numeric options restore declared defaults, while rejected numeric values preserve the existing option. Historical config migration via `p_57.p_10.C_02788`, serialized chroma options and serialization of runtime `HudColor` effects require a host codec and throw `UnsupportedOperationException`. The shared painter already renders supplied runtime effects. Malformed booleans/colors, unknown enum values and config objects throw instead of matching DFU's per-option logging/recovery; unknown keys and server provenance are not round-tripped. Host integration must supply the actual initialization timestamp, replay data, font/backend, visibility gates, GUI scale and optional position grid. No game pixel comparison was run.

Run from the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('day-counter','playtime','stopwatch')
```

[PlaytimeModuleTest](src/test/java/dev/lunarmodules/modules/playtime/PlaytimeModuleTest.java) has a public static main. Fixtures cover every format, 24-hour wrap, space padding, negative arithmetic, overflow, Arabic locale formatting, replay key/order, metadata versus editor text, disabled drawing, bracket calls, stored/effective width, positions, first/settled right-anchor frames and width changes, config persistence and offset reset. It records actual canvas calls and executes only portable Java. The offline builder targets `--release 17`.

Verified by build run `20261204-180409-9624c787` (`../../build/runs/20261204-180409-9624c787/result.json`): main compilation passed, all four selected/shared suites passed, and this module passed 117 checks. The geometry audit covers constructor defaults, two-unit edge/scale ordering, four-unit horizontal padding, static/dynamic height and exact scalar baselines, absolute text/fill coordinates, CENTER float evaluation order, quantized bracket advances, all four `2*b` border rectangles, first/settled right/bottom anchor frames and immediate UI/config resize callbacks. The result records source/artifact hashes and confirms no original client execution or dependency downloads.
