`StopwatchModule` implements `STOPWATCH`: ordered countdown and stopwatch children, controls and clocks, completion effects, title queuing/fades, persistence, and real multiline HUD/title painting. Public child types are `Timer` and `RunningStopwatch`; formatting options are `TimeDisplay`. The implementation uses Java 17 and the coordinator's API/core/render sources, with no game or external-library imports.

The three exact original owners share this prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IIHCHIIHCOIICRRCIOCOIRHHHHHRHR/
```

| Original suffix | Mapped owner |
| --- | --- |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `com/moonsworth/lunar/client/p_62/p_09/p_51/Stopwatch2` |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `com/moonsworth/lunar/client/p_62/p_09/p_51/C_03216` (countdown) |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `com/moonsworth/lunar/client/p_62/p_09/p_51/C_03217` (stopwatch) |

Their unit status is `VERIFIED` in the [captured manifest](../../reference/batch-01/manifest.json), with allowances there for layout, bridges, synthetic names, repeated loads and parent local-slot/receiver differences. Module identity is also in [modules.csv](../../inventory/modules.csv); exact member names come from `D:/Lunar-Client-SRC-deobf-work-20261202/mapping.tiny`. Source SHA-256 values are respectively `7b20dba600980d373f03253140f188e23135cdda9cf9899e0125861080c8cf47`, `5c3e39ef55b13ae97169e69581622dc1c369cc6218a77a1d0175ae28029da3cd`, and `fe3ab4d3bd83ecaad7feb2abae687fffa0d30534eb1643d315b84fd0ee5734a0`.

Authoritative JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Static original-class disassemblies are retained as [Stopwatch2.javap.txt](evidence/Stopwatch2.javap.txt), [C_03216.javap.txt](evidence/C_03216.javap.txt), and [C_03217.javap.txt](evidence/C_03217.javap.txt). The manifest also captures original classfiles, source units and shared HUD disassemblies. No original class was executed.

| Source evidence | Implemented behavior |
| --- | --- |
| [Stopwatch2 constructor](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_51/Stopwatch2.java) | Parent default disabled. Separate insertion-ordered timer/stopwatch maps, deduplicating insertion-ordered title queue. |
| `Stopwatch2.m_14855, m_16810..13`, child factories | UI IDs `STOPWATCH_TIMER_` + system time and `STOPWATCH_` + system time. `putIfAbsent` preserves the first same-ID child. Persistent UI children start enabled. Factory APIs also accept complete IDs, enabled preference and persistence flag. |
| Child constructors, anonymous `m_15369/m_16859` | Index is map size modulo 100. Timers at `(-10-index/10*56,30+index%10*18)`; stopwatches at `(10+index/10*56,30+index%10*18)`. Both use `TOP_RIGHT`, height `10/18/22`, width `44/56/120`, dynamic width default. |
| [C_03216.m_16835..46](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_51/C_03216.java) | Start, stop, saved-remainder resume, suspend, clear, pause/unpause, remaining and finished checks preserve distinct source arithmetic and sentinels. |
| `C_03216.m_16833` | Running timer has one time row even in editor. Stopped editor adds its name; stopped live countdown hides by default. Positive saved remainder takes priority over configured duration. |
| [C_03217.m_16861, m_16864..66](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_51/C_03217.java) | Elapsed time uses accumulated + now - start while running, accumulated while stopped. Reset-every-start defaults true. Every editor preview includes the name. Stopped live stopwatch is visible by default. |
| `C_03216.m_16834`, `C_03217.m_16863` | Programmatic setup, optional custom format/title, server ownership and hide-when-stopped. Empty optional strings preserve previous settings; server ownership locks local controls. |
| Child key callbacks, `p_54.C_02706/C_02754`, `p_49.p_66.C_02690` | Override presence blocks controls even if the override value is false. Timer start/stop and stopwatch toggle require effective enabled; timer pause checks running without that preference gate. Screen-open suppresses normal key dispatch. Required modifiers are enforced and extra modifiers allowed. |
| `Stopwatch2.m_16814` | Translate completion description using timer name. Optional orb sound, desktop INFO notification and in-game INFO notification. Notification hidden states can be provided separately. Trim/deduplicate title strings, stop completed timer, optionally restart full duration. |
| Constructor tick lambda | Process completions, decrement counter when nonnegative, then display the next title when counter is negative. Clear title/queue on missing player only while the pending queue is nonempty. |
| `Stopwatch2.m_14963, m_16809`, shared `C_04305.m_24238` | Parent disable stops timers and resets stopwatches. Reset/load replacement removes bindings and children, clears title state, and invokes the reset listener. |
| `Stopwatch2.m_09395/load, m_16816..17`, `p_62.p_23.C_04285` | Preserve ordered persistent IDs and per-child config under their exact IDs. Empty ID arrays are omitted; transient children and runtime clocks are not saved. |

The source helpers have no lap operation, lap collection, split collection, or lap persistence. This port does not add one. Repeated direct stopwatch stops intentionally add `now-startTime` again, and a direct stop before any start uses the initial `-1` start timestamp. Countdown stop clears end/saved remainder but leaves pause fields; suspend saves remaining time and clears pause fields; clear removes all runtime timing state. Countdown duration is `max(hours*3600L+minutes*60L+seconds,1L)*1000L`. Numeric setters clamp hours to 0..23 and minutes/seconds to 0..59. Declaration defaults are all zero, but the factory sets minutes to one; loading an absent option restores its declared zero default. Out-of-range numeric config values are rejected and retain the existing option, following `C_02697.m_12510` and `C_02712.load`; this also applies to HUD numeric options.

| Countdown option | Default |
| --- | --- |
| `timerName` | `New Timer` |
| `startStopTimerKey`, `pauseTimerKey` | `KEY_NONE`, no modifiers |
| `hours`, `minutes`, `seconds` | Declared `0/0/0`; factory minutes `1` |
| `loopOnEnd`, `useCustomFormat` | `false` |
| `timeDisplayOption` | `DEFAULT` |
| `customFormat` | `HH:mm:ss` |
| `showTitleAction`, `desktopNotification`, `ingameNotification`, `playSound` | `false` |
| `titleText` | Empty |

Stopwatch options are `stopwatchName="New Stopwatch"`, `stopwatchKeybind=KEY_NONE` without modifiers, `resetEveryStart=true`, `useCustomFormat=false`, `timeDisplayOption=DEFAULT`, and `customFormat="HH:mm:ss"`. Its 256-character custom-format limit belongs to the original text widget; the programmatic setter does not truncate. Countdown and stopwatch custom formatting clamp negative durations to zero. Ordinary formatter exceptions return exactly `Format Error`.

`TimeDisplay` duplicates the original `util.C_04822.C_04823/C_04824` formats within this module to keep it independently buildable. The thirteen IDs and patterns are identical to playtime, including signed arithmetic and 24-hour hour-field wrap. Their original disassembly is available in [playtime evidence](../playtime/evidence/C_04822.javap.txt).

`StopwatchHudRenderer` delegates the list path to the shared `TextHudRenderer.renderLines`. It uses measured maximum decorated width and sums `fontHeight+1` per row. Dynamic backgrounds add eight pixels; static dimensions and bracket rules follow shared settings. The list baseline is `height/2-totalLineHeight/2+1`, which differs from the scalar baseline. Each child retains its HUD settings, and one renderer instance lives with the module, preserving first/settled placement and width changes.

The constructor and spacing audit follows `C_03216.<init>`, `C_03217.<init>`, `C_04309` and `C_04338`. Timer and stopwatch indices are their own map's current size modulo 100, not a shared child count. For `i=size%100`, integer division gives timer x `-10-(i/10)*56`, stopwatch x `10+(i/10)*56`, and both y `30+(i%10)*18`. Exact boundary fixtures are:

| Index before insertion | Timer x | Stopwatch x | Both y |
| --- | --- | --- | --- |
| 0 | -10 | 10 | 30 |
| 1 | -10 | 10 | 48 |
| 9 | -10 | 10 | 192 |
| 10 | -66 | 66 | 30 |
| 99 | -514 | 514 | 192 |
| 100 | -10 | 10 | 30 |

Both child types use `TOP_RIGHT`, scale option `1.0` (range `0.25..5`), centered text, background on, stored dynamic width, and static height `18`. Stored background width is `56`, with option ranges width `44..120` and height `10..22`. Constructors directly initialize these options; cached actual size starts at zero. The parent has no separate ordinary HUD position or inter-child layout padding.

Before optional position-grid rounding, a child at `(ox,oy)` has `x=V/s-pW-2+ox/s`, `y=2+oy/s`, where `s` is effective HUD scale and `pW` is the prior frame's width. In viewport coordinates this is `X=V-s*(pW+2)+ox`, `Y=2*s+oy`. The settled right edge at scale 1 is therefore `V-12` for the first timer and `V+8` for the first stopwatch. The positive stopwatch offset and resulting extension beyond the viewport are preserved. Columns have a 56-unit offset pitch and rows an 18-unit pitch; neither is recomputed from rendered width, editor row count or border. The nominal `56x18` option rectangles have no added inter-row/column gap, and measured dynamic rectangles may differ or overlap.

For `n` rows and font height `f`, row step is exactly `f+1`, including that extra unit in the total `T=n*(f+1)`. Each row is centered independently in width `W=max(rowWidths)+8` while background is on; the widest row has four local units on both sides. Dynamic height is `H=T+8`, and first-row y is `H/2-T/2+1`; row `k` adds `k*(f+1)`. At fixture font height 9, one row in an 18-high background starts at 5; two rows with static height 18 start at 0 and 10. This intentionally retains a 20-high measured text block in an 18-high background. Dynamic two-row height is 28 with rows at 5 and 15. With background off, measure bracketed rows with no eight-unit padding: two rows are height 20 with y values 1 and 11, and no literal spaces are inserted beside brackets.

Border defaults off with thickness `b=0.5`; enabled border extends outside each edge by `2*b`, without increasing layout dimensions, the 18/56 grid pitch or row gap. All local padding, border thickness and row spacing scale with `s`. UI adapters use `hud.setBackgroundSize(width,height)` for dimension changes. Config loading now publishes changed dimensions through the same callback, reproducing `C_04338`'s immediate `m_16928` before the next anchor calculation; the subsequent frame again uses measured dimensions. Unchanged option values do not create a resize callback. Renderer and settings identities persist throughout.

Child HUDs follow `C_04309.m_24295` with `canvas.push(0,0,s)` and absolute unscaled text/background/border coordinates. CENTER is evaluated as `originX+W/2-rowWidth/2` before the font consumes it. First-row y is `originY+(H/2-T/2+1)` and subsequent absolute y coordinates advance by `fontHeight+1`. Returned `Row.x/y` remain local layout metrics. Tests check raw absolute painting, source CENTER float-bit evaluation at fractional origins, and bracket advances through a quantizing font adapter. The separate title renderer retains its own centered translation and 4x scale, matching its specialized source path.

`renderTitle` implements [p_62.p_09.p_37.C_03194.m_16476](../../reference/batch-01/sources/com/moonsworth/lunar/client/p_62/p_09/p_37/C_03194.java): 10/40/10 ticks, partial-tick alpha, clamp 0..255 and draw only above 8, viewport center, effective 4x scale multiplied by matching game-title scale, centered text at y=-8.75 with shadow. Width is measured before color interception strips formatting. `TitleTextProvider` handles the original ampersand parser/component conversion; its `rootColor` method supplies the modern font bridge's root color when applicable. Empty subtitle has no visible paint.

Host integration supplies `Input(systemTimeMillis, playerPresent, editor, locale)`, child effective-enabled/override state, translations, notification visibility and a `HudCanvas`. Use `setEnabled` for lifecycle transitions. `tick` returns concrete effects to deliver; desktop notifications use asynchronous delivery as in the original `CompletableFuture.runAsync`. `Effect.soundId` selects `minecraft:random.orb` or `minecraft:entity.experience_orb.pickup` using the host version predicate. Key inputs represent native down/repeat/up events; the port does not invent a rising-edge filter. Save requests from UI add/remove/reset can be drained into the host scheduler with `takeSaveRequests`.

`save()` emits a JSON-compatible schema-26 module document. `StopwatchPersistence` follows `C_02712.m_09395/load`, `C_02748.m_12596`, the `KeyBind.f_06874` codec, `C_04295`, `C_04293` and `C_04309`: nondefault options only, static colors as `{value:ARGB}`, keybind objects with `value` and nondefault modifier flags, sparse position properties. Preference defaults are captured from child construction. Runtime end/start/paused timestamps, accumulated elapsed, saved countdown remainder, hide-when-stopped, server overrides, title queue and migration-instance flag are not persisted.

Legacy v15 documents apply `p_57.p_10.p_10.C_02774.m_12850` once per parent instance at migration index 15 (version 16): add `MIGRATED_STOPWATCH`, copy old options/position, supply `KEY_U` with no modifiers and `STOPWATCH` format only when absent, and name it `Stopwatch`. An absent options object is not invented. Pre-v24 string keybinds/modifier suffixes are read following `C_02783.m_12912`. Config versions 15..26 cover these known timer/stopwatch properties; earlier or future versions throw explicitly.

Concrete fidelity boundaries remain:

- `org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(long,String)` is external and absent from the authoritative JAR. Static `javap` reports class not found, so its exact version is unresolved. `DurationFormatter` is injectable. The included portable formatter handles common `y M d H m s S` tokens and quoted literals; unquoted optional-section brackets throw `UnresolvedFormatException` so a missing dependency feature is visible. This deliberate unsupported signal bypasses `Format Error`; ordinary exceptions, including an injected formatter's ordinary `UnsupportedOperationException`, are caught normally. Full dependency-version parity is not asserted.
- `C_02748` chroma config decoding/encoding and serialization of opaque runtime `HudColor` effects require the host color codec and throw. Supplying runtime chroma effects to the shared renderer works. Non-chroma option import/export covers the documented fields; unknown fields and original DFU per-option diagnostics are not reproduced. Numeric range rejection is covered; malformed values in other fields and historical config recovery are not fully parity-tested.
- The complete pre-v15 `C_02788` migration chain and unrelated global config side effects stay outside this module. The implemented legacy path covers module-specific migration and known scalar/key fields, not every historical global transformation.
- Game event registration, physical key polling, UI widget construction, save scheduling, desktop/in-game notification delivery, component conversion, color interceptor selection, and font/render backend belong to host adapters. Native effects do not run in portable tests. Pixel parity depends on those services, actual font metrics, GUI scale/position grid and global visibility gates; no game visual comparison was performed.

From the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('day-counter','playtime','stopwatch')
```

[StopwatchModuleTest](src/test/java/dev/lunarmodules/modules/stopwatch/StopwatchModuleTest.java) has a public static main. It covers source-derived defaults/placement, duration bounds, zero timestamp sentinel/overflow, pause/unpause/stop/suspend/resume/clear, accumulation and repeated-stop behavior, server/key gates, screen/modifier handling, ordered completion effects, loop/deduplicated titles/player disappearance, persistent/transient children, replacement cleanup, declared versus factory defaults, legacy migration, formatter errors, long custom patterns, multiline painting, right-anchor first/settled frames and changing width, title fades/colors/scales and balanced canvas operations. The builder compiles with `--release 17`; tests execute only portable code.

Verified by build run `20261204-180409-9624c787` (`../../build/runs/20261204-180409-9624c787/result.json`): main compilation passed, all four selected/shared suites passed, and this module passed 414 checks. The geometry audit covers both independent index grids through wrap at 100, signed right-anchor offsets, scale/edge math, four-unit horizontal padding, exact one-/two-row spacing, static-height overflow, dynamic height, absolute text/fill coordinates, CENTER float evaluation order, quantized bracket advances, all four `2*b` border rectangles and immediate UI/config resize callbacks. The result records source/artifact hashes and confirms no original client execution or dependency downloads.
