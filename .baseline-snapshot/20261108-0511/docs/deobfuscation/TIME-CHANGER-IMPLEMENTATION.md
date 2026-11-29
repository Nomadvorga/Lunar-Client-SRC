# Time Changer implementation evidence

This document records the client-only implementation in
`dev.renderhud.modules.timechanger` and its parent Fabric render wiring. The
override is render-local: it is read through a client mixin for one
`WorldRenderer.render` scope and never writes persistent world time.

## Recovered settings

`decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModTimeChanger.java`
declares exactly six client-notified settings:

| API field | node | type | default | bounds |
| --- | --- | --- | --- | --- |
| `enabled` | `enabled` | boolean | `false` | — |
| `timeChangerTime` | `time-changer-time` | integer | `12000` | `0..24000` |
| `horizonYLevel` | `horizon-y-level` | integer | `63` | `0..63` |
| `useRealTime` | `use-real-time` | boolean | `false` | — |
| `timePassage` | `time-passage` | boolean | `false` | — |
| `speed` | `speed` | integer | `1` | `0..20` |

`TimeChangerSettings` preserves these names, defaults, and inclusive bounds.
`horizonYLevel` is retained for readback, but the reviewed native candidate does
not consume it in its world-time calculation.

## Calculation branches

The native candidate is
`decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCCCRIOCCCOCOHHROCOICRIIHCICIC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
The corresponding JVM Code was checked with `javap -c -p` against
`../lunar-original.jar`.

The implementation exposes the following derived modes; there is no native
setting or enum named `OFFSET`:

* **FIXED** (`timePassage=false`, `useRealTime=false`): native Code adds
  `18000` to `timeChangerTime`, subtracting `24000` when the result reaches the
  maximum. `TimeChangerCalculator.offsetWorldTime` expresses the same valid
  input contract with `floorMod`, including deterministic negative direct-call
  behavior.
* **DAY_CYCLE** (`timePassage=true`, `useRealTime=false`): native Code adds
  `speed`; when the result is `>=24000`, it writes the minimum (`0`). The
  setting number option clamps inputs to its declared bounds before this
  branch. `advanceDayCycle` preserves that inclusive-maximum and negative-input
  behavior.
* **REAL_TIME** (`useRealTime=true`): this branch wins over `timePassage`.
  Native Code uses the local `Date` hour/minute/second: `(hour - 6)` with
  `<=0` corrected by `+24`, then `hour*1000 + (seconds + minutes*60)/3.6`,
  truncated to `int`. The implementation accepts an explicit `Instant` and
  `ZoneId` for deterministic tests and intentionally does not add an
  unproven modulo: local 06:00 returns `24000` in the recovered code.

The native source locations are: option construction lines 29–36; fixed/day
cycle input handling lines 81–95; fixed offset lines 109–115; branch selection
and world-time call lines 117–120; real-time cache/formula lines 143–155.
The native source also registers `overworldSky` (`default`, `nether`, `end`)
and two keybinds, but those are not among the six `ModTimeChanger` Apollo
declarations and are not invented as settings here. The sky-color callback is
overworld-only at lines 57–78; that is separate from the reviewed world-time
call.

## Lifecycle and safety boundary

The constructor registers the native world callback only when `MC_VERSION > 5`
(source lines 47–49; JVM Code compares the ordinal to `5`). Disable calls the
native reset method only when `MC_VERSION >= 36` (source lines 123–126; JVM Code
compares the ordinal to `36`). `TimeChangerLifecycle` keeps these as explicit
ordinal gates; it does not guess a current ordinal from `1.21.4`.

The native bridge interface declares `bridge$setWorldTime(long, boolean)` as a
default that delegates to `bridge$setWorldTime(long)`, and
`bridge$resetWorldTime()` as a default no-op. Those are shared world-state
mutation surfaces, not a safe Fabric render override. The new client adapter
therefore accepts only a parent-provided `TimeChangerRenderHook` with
`applyRenderTime`/`restoreRenderTime`; it has no Minecraft world reference,
network API, packet path, or global state write. Settings are copied on update
and readback. The config store writes through a temporary file and atomic move,
then tests read the final file back.

## Parent render-local hook

The parent now supplies `TimeChangerRenderHook` from
`RenderHudClient`, while `TimeChangerWorldRendererMixin` opens/closes the
render scope. `TimeChangerWorldMixin` intercepts `World.getTimeOfDay()` only
while the volatile render override is present. This avoids
`World.setTimeOfDay`, the native bridge, packets and global state writes.
The browser card/settings page persists the six recovered settings through
`config/renderhud-time-changer.json`; the production smoke exercises toggle
and readback. Full visual parity of sky/shader consumers remains a separate
gate.
