# Freelook — batch 02

Portable Java 17 implementation of `FREELOOK`, verified source owner
`com.moonsworth.lunar.client.p_62.p_09.p_03.Freelook`. Main sources have no shared-module,
Minecraft, reference-source, or third-party imports. No original code is executed.

## Evidence and implementation

| Original path | Local implementation and evidence |
| --- | --- |
| Constructor, `start`, `stop`, `m_14938` | `FreelookModule`: player/replay gates, initial float casts, saved perspective, conjunctive emote override, lifecycle restoration. [Source](evidence/source/Freelook.java), [original bytecode](evidence/javap/Freelook.txt), [member mapping](evidence/source/Freelook.mapping.tiny). |
| `m_14939`, `m_14940`, `m_14941` | Input signs, version predicate, float `/8`, pitch clamp, repeated yaw wrapping, full-render invalidation, two distinct cancellation hooks. |
| `m_14855`; `C_02690.m_12422`; `C_02706` | `CameraInput.Binding`: physical state AND DOWN, repeated DOWN callbacks, inclusive 200 ms release flag, GUI/enable/recent-screen gates. [Dispatcher](evidence/source/C_02690.java), [bytecode](evidence/javap/C_02690.txt). |
| `C_02695.m_12477/m_12478` | `RecentScreenGate`: only original `C_00540` screens stamp the nanosecond clock; inclusive 500 ms suppression. [Source](evidence/source/C_02695.java). |
| `C_02037 -> C_02038 -> C_02030` | `CameraTransition`: 650 ms exponential easing, sentinel, pause/resume, reversal, repeat/restart, duration and elapsed/remaining policy. [Base](evidence/source/C_02030.java), [linear stage](evidence/source/C_02038.java), [easing bytecode](evidence/javap/C_02037.txt). |
| `C_02707.m_12566/m_12567/m_09785/m_09786` | `KeyBindingBridge`: required native factory, persistent native identity, link/refresh/set/store/clash ordering, native side effects of candidate validation. [Source](evidence/source/C_02707.java), [bytecode](evidence/javap/C_02707.txt). |
| `C_02712`, `C_02723`, `C_03033`, `C_04293/C_04295` | Typed structured load/save/reset and translated/capitalized enum identifiers. [Option loading](evidence/source/C_02712.java), [enum](evidence/source/C_03033.java). |
| `C_03455.m_18316`; `C_01842.m_08177` | Direct replay key callbacks, original callback payloads, emote-first-person restoration predicate. [Replay](evidence/source/C_03455.java), [emote consumer](evidence/source/C_01842.java). |

[Manifest](evidence/manifest.json) records the original JAR hash, exact original owners,
original class hashes, local source and `javap` hashes, and mapping/ledger paths for
31 units. Original owner remains `VERIFIED`; no source statuses are changed.
[Native-boundary receipt](evidence/native-boundaries.json) includes all four original
owner-reference candidates, their bytecode hashes and direct member callsites.

## Settings and source quirks

Defaults: enabled `true`; `freelook=KEY_LMENU`; `mode=THIRD` (perspective 1),
`FORWARD=2`, `FIRST=0`; `invertPitch=false`, `invertYaw=false`,
`toggleKeyFreelook=false`, `smoothCamera=true`. Option order is exposed by
`OPTION_ORDER`. `modeIdentifiers` must return the original translated and
capitalized `C_03033.id()` values; raw enum names or guessed English IDs are not substituted.

`load`/`save` use decoded maps: root `enabled`, nested `options`, only nondefaults
saved. Missing/null options reset to defaults; invalid typed values retain their
previous value and return the offending keys. Resetting settings does not reset
the camera, key latch, captured perspective, or transition. Raw settings and
effective enablement are separate, allowing coordinator policy overrides.

Start does not request a chunk rebuild. Stop always restores the saved perspective,
even following a rejected start. There is no owner disable-cleanup override.
`C_04430` stops only when active. A GUI- or disable-gated release leaves the key
latch intact. Toggle quick release means `wallMillis - pressMillis <= 200`, including
clock rollback; pressing while active zeros the timestamp. Rotation is ignored
in detached replay, while the secondary-input cancellation still follows active state.

Yaw wrapping preserves 360 and uses repeated float additions/subtractions, not `%`.
NaN follows the source comparisons. Infinite or very large non-progressing float
inputs can fail to terminate in the original wrapping loop; no invented guard is added.

## Integration and native boundary

Construct one persistent module, camera backend, transition and pair of clocks.
Use wall-clock milliseconds as `System.currentTimeMillis` semantics and monotonic
nanoseconds as `System.nanoTime` semantics. The original helper uses wall time,
not replay time, ticks, or frame duration. Preserve the caller's event order.

Forward keyboard events to `onKey`; mouse button `b >= 0` maps through
`CameraInput.Key.fromMouse(b)` (negative button events are ignored by the original
dispatcher). Populate physical key state independently from the event action.
Feed `onRotationInput` from `C_04549`, use its return value to cancel that event,
and use `cancelSecondaryInput` for `C_04450`. Forward exact `C_04430` emissions to
`onScreenLifecycleEvent`; do not replace them with a guessed world/disconnect hook.
Forward `C_03455` press/release booleans directly through `replayKeyCallback`;
drained callbacks expose that payload for the coordinator's recording layer.

Native key-table integration uses one persistent `KeyBindingBridge` per option.
Supply translated setting/category strings and an actual `Registry`; for each
successful decoded key load, reset, or UI edit, call
`bridge.update(keyName, key -> settings.freelook = key)`. Decoded-map persistence
alone does not register a key in Minecraft. The helper retains the known native
call order; native handle creation, table refresh, physical polling and clash
notifications are required endpoint implementations, never empty defaults.

Freelook and Snaplook share the **same original static transition**. In a combined
client, adapt the existing Freelook transition into Snaplook's local interface:

```java
var shared = freelook.transition();
var snapTransition = new dev.lunarmodules.modules.snaplook.SnaplookModule.Transition() {
    public void start() { shared.start(); }
    public void stop() { shared.stop(); }
};
```

The two local transition implementations enable isolated compilation; creating
two independent live transitions would break the original shared state. The
coordinator owns this wiring and cross-module key enum conversion by `name()`.

The version predicate is exactly
`com/moonsworth/lunar/p_83/X_00011.OICOHIHIOROHRIRIIHCHOCOHHCCHOH:()Z`, original owner
`com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`.
That class is absent from the original JAR and source tree. `FreelookModule.Version`
therefore requires its boolean result; no version-name mapping is guessed.

The JAR's static callers do not apply `getRotationYaw/getRotationPitch` to a native
view matrix; they also do not reveal a native easing consumer. Actual camera
orientation/matrix application, event emission, native player/emote queries,
perspective get/set and renderer invalidation require a version adapter. The port
does not synthesize an unknown camera matrix or claim native/pixel parity.

## Verification

Run `& ./verify.ps1 -JdkRoot '<installed JDK 17>'` from this module or an extracted
copy. It compiles only local main/test sources on an empty classpath and runs
`FreelookModuleTest.main` with the module directory as CWD. Tests hash local
source/bytecode evidence and exercise branch-derived float values, sign/version
combinations, key boundaries, replay/enablement, native key traces and easing.
They never access the research tree or original binary.

The selected-three build command and durable results are described in
[verification notes](verification/README.md). Research-only regeneration scripts
are in `evidence`; they use static `javap` and are not test/runtime dependencies.
There are no bundled assets to request; see [resource request](resource-request.json).
