# Zoom — batch 02

Portable Java 17 implementation of `ZOOM`, verified source owner
`com.moonsworth.lunar.client.p_62.p_09.p_79.Zoom`. Main sources use only the standard
JDK and module-local typed APIs. No original/client/native code is executed.

## Evidence and implementation

| Original path | Portable implementation and evidence |
| --- | --- |
| Constructor callbacks `C_04451`, `C_04508` | `onScroll`, `onTick`: applied-state gates, exact mixed double/float clamp, `.75f` recurrence and previous sample. [Owner source](evidence/source/Zoom.java), [original bytecode](evidence/javap/Zoom.txt), [mapping](evidence/source/Zoom.mapping.tiny). |
| `C_04430`, `C_04410`, `C_04468`, `C_04467` callbacks | Distinct active reset, current-only screen reset, optional-native-key suppression, full FOV entry/exit/tail and smooth-camera lifecycle. [FOV payload](evidence/source/C_04466.java), [math helper](evidence/source/C_04725.java). |
| `m_14855`; `C_02690.m_12422` | `CameraInput.Binding`: press/repeat/timestamp-zero toggle behavior, inclusive 200 ms release flag, GUI/enable gates; Zoom does **not** enable the 500 ms recent-screen gate. [Dispatcher](evidence/source/C_02690.java). |
| `C_02707.m_12566/m_12567/m_09785/m_09786` | `KeyBindingBridge`: existing optional native identity, lazy creation when absent, native link/refresh/set/store/conflict order, side effects of candidate validation. [Source](evidence/source/C_02707.java), [bytecode](evidence/javap/C_02707.txt). |
| `m_17896`, `m_17897`, `m_17898` | Effective divisor, public zoom scale factor, raw sensitivity getter. |
| `C_03687.m_19751`; Zoom branch of `C_03631.m_19294` | `applyRecordedZoom`, `recordZoomKey`: fixed-player gate, enabled-module versus optional-native-key fallback, forced/changed packets and persistent previous-value cache. [Playback](evidence/source/C_03687.java), [recorder](evidence/source/C_03631.java). |
| `C_03455.m_18316` | Direct key callback playback, independent of dispatcher enable/GUI state. [Source](evidence/source/C_03455.java). |
| `C_03267.m_17068/m_17070/m_17071`; `Waypoints.m_15111/m_15113` | `ZoomRenderHooks`: marker double rounding, waypoint float rounding, translate then reciprocal three-axis scale then consumer scale, strict center bounds, marker draw-pass order and finally-pop. [Marker](evidence/source/C_03267.java), [waypoints](evidence/source/Waypoints.java). |
| `C_02697`, `C_02712`, `C_04293/C_04295` | Clamped typed setters, strict range-decoded config and sparse structured persistence. [Numeric settings](evidence/source/C_02697.java), [load/reset](evidence/source/C_02712.java). |

[Manifest](evidence/manifest.json) records 34 source/bytecode pairs, original JAR
and class hashes, source hashes and mapping/ledger extracts. Owner status remains
`VERIFIED`. [Native-boundary receipt](evidence/native-boundaries.json) includes all
six original owner-reference candidates, original disassemblies and direct member
callsites. This is static evidence, not original-runtime validation.

## Settings and exact arithmetic

Defaults: enabled `true`, `zoomKeybind=KEY_C`; `smoothCamera=true`,
`smoothZoom=true`, `variableZoom=false`, `toggleKeyZoom=false`;
`zoomScrollSpeed=1f` in `[.25f,5f]`, `zoomDivisor=4` in `[2,10]`,
`cameraSensitivity=1f` in `[.1f,2f]`. The public sensitivity is the raw setting;
no unknown native mouse algorithm is guessed. `OPTION_ORDER` preserves UI order.

Runtime starts with multiplier `1f`, current and previous smoothed factors `0f`,
and active/applied/saved-smooth/final-update flags all false. Initial zero factors
are preserved, including a possible zero FOV or reciprocal infinity if the host
renders before its initial ticks. The tick target is based on **applied**, not
active state: `current + (target-current)*.75f`; target is `(float)(1.0/divisor)`
when applied, otherwise `1f`. Lerp clamps only its alpha endpoints and otherwise
uses `previous + (current-previous)*alpha`; NaN propagates.

Scroll requires applied and variable mode, and no GUI unless replaying. Delta
`<0` takes `-1f`, otherwise `+1f`, so zero and NaN take the positive branch. Step
is multiplied in float by scroll speed; `multiplier + step*0.5` and lower clamp
`1.4/intDivisor` are double operations before the final float cast. Upper bound
is `10.0`. Chunk invalidation occurs before cancellation. Multiplier resets only
when an inactive FOV event exits applied state.

FOV entry captures native smooth-camera only when optional external zoom is false,
then invalidates; the option may force native smooth-camera. The external query
is repeated before the `*4f` compensation. Exit restores only when external zoom
is false, resets the multiplier, and retains interpolation until current reaches
exactly `1f`; one terminal invalidation is emitted. Public `scaleFactor` ignores
the inactive exit tail but still multiplies by four for external zoom, even when
inactive or effectively disabled.

`C_04430` clears active only. `C_04410` sets current to one only while applied and
inactive, preserving previous. There is no invented disable/reset/close cleanup.
`load`/`save` operate on decoded root `enabled` and nested `options` maps; missing/null
values reset defaults and invalid typed/range values retain their prior values.
UI/programmatic setters clamp, while config decode rejects out-of-range values.
Setting reset does not reset runtime camera/interpolation/key state. Raw and
effective enablement are separate. No animation uses replay virtual time.

## Integration and concrete boundaries

Provide required `CameraBackend` native smooth-camera get/set, optional actual
zoom key handle and renderer-invalidation endpoints. The absence of an optional
native zoom key follows the source Optional branches; it is not replaced by a
fabricated key. Event subscriptions, raw JSON codecs and replay packet IO remain
coordinator-owned. Forward original key events plus physical state, tick events,
`C_04430`, `C_04410`, `C_04468` and `C_04467` in their original phases. `FovEvent`
retains the complete four-float payload and only mutates FOV. `Context` supplies
actual GUI/replay state and the optional `C_00646.getConfig().isZooming()` query;
do not cache the two source FOV queries into one.

One persistent `KeyBindingBridge` must be attached with
`useExisting(actualOptionalNativeZoomKey)` at the original initialization point,
including an empty optional. Use `update(keyName, key -> settings.zoomKeybind = key)`
on successful key load/reset/UI edit. Supply actual translated setting/category
strings and required registry endpoints. Decoded-map load alone does not register
a native key. Binding creation, refresh and clash ordering are retained in the
helper; its boolean/Optional failure result replaces printing an invalid-key exception.

For native replay integration, the Zoom branch in `C_03687` runs in the before-FOV
phase and `C_03631` records snapshots/changes at the host-provided tick. Use
`applyRecordedZoom` and `recordZoomKey`; direct `C_03455` key callback playback
uses `replayKeyCallback`. Preserve host ordering with `onBeforeFov` native-key
suppression; a packet/setting callback is not a physical key event.

Known marker/waypoint zoom transforms are implemented in `ZoomRenderHooks`, with
each native matrix call kept separate. Marker input includes the **consumer-owned**
hover-animation value after `m_17071`; the complete marker animation, projection,
textures, nameplate drawing, waypoint layout and visibility remain their owners'
responsibility. `renderMarker` preserves flag-then-text and finally-pop.
`applyWaypointTransform` is the exact prefix after the caller's push; the owning
waypoint renderer performs subsequent layout/draw/pop. These helpers do not
pretend to implement those entire modules.

Static JAR callsites for `m_17897` are only the marker/waypoint consumers above.
There is **no direct callsite for `m_17898` sensitivity**, and no supplied native
camera/FOV producer implementation. Actual native mouse sensitivity application,
camera matrices, backend rendering and event emission therefore require the
version adapter. No vanilla sensitivity formula, camera matrix or pixel/runtime
parity is invented. External bridge declarations are captured in
[C_00652](evidence/source/C_00652.java), [C_00646](evidence/source/C_00646.java)
and [C_00643](evidence/source/C_00643.java).

## Verification

`& ./verify.ps1 -JdkRoot '<installed JDK 17>'` compiles only local main/tests on
an empty classpath and runs `ZoomModuleTest.main` from the module directory.
It works from an extracted source archive, using only local evidence. Fixtures
cover zero initialization, exact recurrence/interpolation, all key timing gates,
scroll limits/zero/NaN, native call order, repeated external queries, screen/disable
semantics, replay recording/playback, marker/waypoint coordinates/scales/restoration
and source/bytecode hashes. No original binary is a test dependency.

See [verification notes](verification/README.md) and [resource request](resource-request.json).
No bundled assets are needed for the Zoom owner or these transform-only hooks.
