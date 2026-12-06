**Ping — `PING`, `PING_HUD`, `PING_NAMETAG`**

Java 17 implementations: [PingModule](src/main/java/dev/lunarmodules/modules/ping/PingModule.java), [PingHud](src/main/java/dev/lunarmodules/modules/ping/PingHud.java), and [PingNametag](src/main/java/dev/lunarmodules/modules/ping/PingNametag.java). Sampling, batch averaging, spike state, rich text, icon bars, nametag insertion, and resets follow the original event branches.

Mapped owners are `com/moonsworth/lunar/client/p_62/p_09/p_29/{Ping,PingHud,PingNametag}`. Their original common package is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCRCOOIIRICOIRIOORHHHHIICHIRCC
```

In that package, `Ping` is `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`, `PingHud` is `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, and `PingNametag` is `CRRRHIIOROHIIOHRHHHRHOHIHCROHC`. Unchanged [source snapshots](reference/) match the coordinator's [batch manifest](../../reference/batch-01/manifest.json). Source SHA-256 values are:

| Source | SHA-256 / ledger status |
| --- | --- |
| `Ping.java` | `a9ad0f12210288d95ea84743cf30e9c638134c173a43cc9714378530542ba079` / `MISMATCH` |
| `PingHud.java` | `15dba442ec75fa8bc99bae4b1bf33a7313ac4ed5e8d0592ea5bc850d37903d80` / `VERIFIED` |
| `PingNametag.java` | `9318491ce0e9e5286605fee2d64961ec58cee21f954e3efa42f2aaaa2074f660` / `VERIFIED` |

The `Ping` mismatch was checked against [original-javap.txt](reference/original-javap.txt), including formatting, sampling, averaging, spikes, and constructor lambdas. In `m_16247`, the original explicitly calls `String.valueOf(Object)` on the mixed placeholder/integer expression before concatenation. The implementation retains that operation instead of treating the decompiled mixed expression as authoritative. This resolves the relevant implementation ambiguity; it does not change the original ledger status. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Disassembly was static (`javap -classpath lunar-original.jar -c -p <original-owner>`); no original classes were executed.

| Evidence | Implemented behavior |
| --- | --- |
| Constructor `C_04595` lambda | Start counter `0`, latest `-1`; request immediately. Otherwise increment while counter is below the interval, then request/reset on the following event. Positive accepted ping has `interval+1` event spacing; zero has two-event spacing; unavailable measurements retry each event. |
| `m_16248` | Enqueue a probe for the current server, immediately read its cached long ping cast to int, intercept `PING/ping`, use positive local player-info latency only for a nonpositive cached value, accept only nonnegative results. |
| `m_16249` | Append accepted values even in LATEST mode. At `size >= averageSamples`, sum in Java int arithmetic, integer-divide by the entire batch size, then clear the batch. AVERAGE falls back to latest until a completed average differs from sentinel `-1`. |
| `m_16250` | Expire a spike at `>=5000ms` only during comparison. Skip either input exactly `-1`; int-subtract before float conversion; compute truncated float percentage, using zero for a nonpositive denominator. A medium-threshold magnitude updates spike/time/latest even with display detection off. |
| Constructor `C_04508` lambda | Compare current raw cached ping with a separate previous raw value; update that previous value. Do not append to averages. |
| `clear`, `m_14963`, `C_04380` | Reset counter/latest/average/spike/time/batch; deliberately retain previous raw ping. |
| `m_16247`, `m_16251`, `m_16252` | Placeholder `...`, translated ms suffix, optional signed percentage run, fixed/dynamic number colors and thresholds. The `-1%` value collides with the original spike sentinel and is hidden. |
| [PingHud.java](reference/PingHud.java), `C_03163.m_15191` and its original dump | Paint background/border using old dimensions, construct separately colored prefix/value/spike/bracket runs, optional five bars, then update dimensions. Border is independent of the background toggle. |
| [PingNametag.java](reference/PingNametag.java), `C_04494` lambda | Require local player, uncancelled player event, NPC pass. Self uses displayed ping and spike; another player with an obfuscated custom name is skipped. Other latency is clamped at zero, absent info gives zero. Append above or insert at index zero. |

The timer is an explicit event input. [C_02695.m_12484](reference/C_02695.java) and its [original bytecode](reference/C_02695-javap.txt) show a conditional replay/render dispatch at wall-clock elapsed `>=1000ms`, without catch-up. Additional replay emitters (`C_03555`, `C_03465`) also dispatch `C_04595`; one timer event cannot be assumed to equal a game tick. This module preserves counts and accepts deterministic time values; the host supplies the actual timer/replay event sequence.

| Parent setting | Default / source bounds |
| --- | --- |
| `enabled`, `updateIntervalSec`, `pingMode`, `averageSamples` | `false`, `20 [1..120]`, `LATEST("latest")`, `3 [2..20]`; alternate mode `AVERAGE("averaged")` |
| `pingSpikeDetection`, `mediumSpikeThreshold`, `largeSpikeThreshold` | `false`, `20 [1..200]`, `50 [1..200]` |
| `mediumSpikeColor`, `largeSpikeColor` | `-28416`, `-65536` |
| `pingShowMs`, `showPingPrefix`, `pingPrefix`, `pingPrefixColor` | `true`, `true`, `"Ping: "` (source edit limit 10), `-1` |
| `dynamicPingColor`, `pingNumberColor` | `true`, `-171` |
| Low / medium / high / extreme colors | `-11141291`, `-171`, `-43691`, `-5636096` |
| Dynamic number cutoffs | `<65`, `<120`, `<250`, otherwise extreme; negative always uses fixed color |

| HUD/nametag setting | Default |
| --- | --- |
| HUD enabled / nametag enabled / `pingAbove` | `true` / `false` / `true` |
| HUD x/y/anchor/scale, initial dimensions | `70/86/TOP_LEFT/1`, `56×18` |
| `background`, `brackets`, `textShadow`, `iconShadow` | All `true` |
| `border`, `overridePingTextColor`, `iconMode`, `dynamicIconColor` | All `false` |
| `pingIconColor`, `pingIconBackgroundColor` | `-16711909`, `-10461088` |
| HUD `pingPrefixColor`, `pingTextColor`, `bracketColor` | All `-1`; the HUD prefix color is independent of the parent's nametag prefix color |
| `backgroundColor`, `borderColor`, `borderThickness` | `1862270976`, `-1627389952`, `0.5 [0.5..3]` |

`HudSettings` stores the shared position/color toggles, but Ping uses its own composite renderer rather than scalar static sizing or text alignment. HUD heights are icon `28`, background text `18`, plain text `10`. Width follows the source's padding/bracket/prefix arithmetic. Placement and background use the previous dimensions; rendering updates them last. Retain each `PingModule`/`PingHud` instance across frames.

The [original `C_04309` dispatcher](reference/C_04309-javap.txt) pushes and scales without an origin translation. Ordinary drawing therefore uses `canvas.push(0,0,scale)` and absolute, unscaled coordinates for both font calls and background/border quads. CENTER preserves the exact order `originX + oldWidth/2 - nextWidth/2 + 4`; the prefix and value retain their separate measured origins, independent of font bridge return values. `Layout.textX/textY` remain relative helper metrics and must not be added to the origin to reconstruct source-exact draw coordinates. The shared anchor math applies all general HUD x/y offsets, scale and explicit position grid before drawing.

Bars show `0` for negative ping; `5/4/3/2/1` for `<150/<300/<600/<1000/otherwise`. Icon mode requires the local `PingHud.IconCanvas` extension. Its `pushPingBars(centerX,y)` must perform exactly `push; translate(centerX,y,0); scale(2,2,1); translate(-5,0,0)` on the active native matrix; the renderer balances it with `pop`. `centerX` is calculated as `originX + oldWidth/2`. This preserves the explicit source transform rather than flattening it into absolute rectangles. The original `(i*2,7,1,-(2+i))` rectangles normalize to local `(i*2,5-i,1,2+i)`; their shadows add `(1,1)` in that local space, becoming `(2,2)` in HUD coordinates. A canvas without this extension is explicitly rejected when icon mode is requested.

[PingPainter](src/main/java/dev/lunarmodules/modules/ping/PingPainter.java) preserves bar-local gradient sampling and the RGB quarter-darkening mask. Background endpoint samples retain `(x+width)+y` and `x+(y+width)`. Animated border colors first construct the source bounds `x0=x-b, y0=y-b, x1=x+width+b, y1=y+height+b`, then sample `x0+y1, x1+y1, x1+y0, x0+y0` in that order. Border geometry separately uses the original absolute endpoints expanded by `2*b`, with interpolation against the absolute base bounds. The intermediate float bounds are not algebraically reassociated. `HudColor` providers apply to icon/background/border operations; Adventure component text uses stored colors (`get()`), with opaque RGB, as the source does.

Host services are explicit: `NetworkProvider` supplies the cached server object and player-info latency; `PingRequests` enqueues real probes; `ReplayValues` intercepts `PING/ping` and `PING_HUD/ping`; `Labels` supplies `shared_info/ms` including its spacing. `QueuedPingRequests` accepts a host serial executor and probe, catches only `UnknownHostException`, and creates no network client. The provider's server object must continue exposing the mutable cached ping of the object captured for that request. No real probe was run in verification.

`PingHud.render` and `PingHud.draw` perform actual painting through `HudCanvas`. Rich text is represented by typed immutable colored runs. A host nametag renderer consumes the generated lines in its world-render pipeline. The host must supply the font metrics, component-compatible glyph advances, gradient drawing when effects differ, event order, module/child enabled gates, and world nametag integration. The stock scalar renderer cannot express these component/icon paths, so the extension remains local; no shared edits were made. Original native font behavior, client scheduling, and world matrices remain adapter boundaries. Source limits are documented; host UI/persistence owns validation of the mutable settings.

[PingModuleTest.java](src/test/java/dev/lunarmodules/modules/ping/PingModuleTest.java) covers request timing, nonpositive fallback, missing data, replay keys, batch averaging/int overflow, spike thresholds/expiry/raw state/reset, formatting/color thresholds, HUD modes and padding, bar thresholds/shadows/gradient coordinate spaces, nametag branches and insertion order, queued exception behavior, and first/settled/right-anchor placement after width changes. Coordinate regressions exercise every anchor with positive and negative fractional offsets, non-unit scale, explicit position grid, text/background/icon modes, and width changes across three persistent frames. A deterministic quantizing font fixture checks absolute call origins and independent component placement; source-bound fixtures distinguish float reassociation in CENTER and border samples and verify both solid and animated border geometry. These are portable adapter fixtures, not claims of native runtime measurements.

From the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('reach-display','ping','server-address') -OutputRoot 'modules-deobf/modules/ping/verification/build'
```

Verified run: `20261204-182406-32dc96cf`, `--release 17`, **9,321 Ping assertions passed**. All four suites passed (three modules plus shared HUD), with 69,053 module assertions total. The durable [verification receipt](verification/result.json) records module source hashes, assertions, coordinate-review evidence and integration boundaries; the full build report `verification/build/runs/20261204-182406-32dc96cf/result.json` includes source/resource hashes and logs. Original checkout artifact `verification/build/runs/20261204-182406-32dc96cf/lunar-modules-portable.jar` SHA-256: `c6bc22c72d3845fc42b719d64df45fb9a3fc254115d5f3d330ca994848c35af5`. Each builder invocation has a unique output directory. Generated build output is ignored by Git; the receipt and tests remain source artifacts. No original/client/native execution, downloads, private configuration access, commits, or shared-file edits were performed by this worker.
