# Snaplook — batch 02

Portable Java 17 implementation of `SNAPLOOK`, verified source owner
`com.moonsworth.lunar.client.p_62.p_09.p_25.Snaplook`. The module compiles without
Freelook, shared project APIs, Minecraft, or third-party dependencies.

## Evidence and implementation

| Original path | Portable implementation |
| --- | --- |
| Constructor and `m_14855` | Two persistent bindings, exact registration order, physical-other-key release checks, no short-release toggle logic. [Source](evidence/source/Snaplook.java), [original bytecode](evidence/javap/Snaplook.txt), [mapping](evidence/source/Snaplook.mapping.tiny). |
| `m_16088` | Complete hold/toggle state machine, conflict against either Snaplook key, replay camera gate, saved view and full-render invalidation order. |
| `C_02690.m_12422`; `C_02706`; `C_02695` | `CameraInput`: repeated DOWN, inclusive 200 ms callback flag, GUI/enable gates, inclusive 500 ms original-`C_00540` suppression. [Dispatcher](evidence/source/C_02690.java), [screen gate](evidence/source/C_02695.java). |
| `C_02037/C_02038/C_02030` | Local `CameraTransition` with original 650 ms easing, wall-clock, pause/reverse/repeat semantics. [Base](evidence/source/C_02030.java), [easing bytecode](evidence/javap/C_02037.txt). |
| `C_02707` | `KeyBindingBridge` native creation/link/set/refresh/store/conflict sequence and side effects of candidate validation. [Source](evidence/source/C_02707.java), [bytecode](evidence/javap/C_02707.txt). |
| `C_02768`; `C_02788` | Legacy migration index 11, applied when config version is below 12. [Migration](evidence/source/C_02768.java), [version list](evidence/source/C_02788.java). |
| `C_02712`; `C_04293/C_04295`; `C_03455` | Sparse structured settings persistence and direct replay key callbacks. [Option load/reset](evidence/source/C_02712.java), [replay packet](evidence/source/C_03455.java). |

[Manifest](evidence/manifest.json) contains exact original owners, original JAR and
class hashes, 29 source/bytecode pairs, mappings, ledger extracts and source hashes.
The owner remains `VERIFIED`. [Native-boundary receipt](evidence/native-boundaries.json)
records the three original owner-reference candidates and their direct callsites.

## Exact state and settings

Defaults: enabled `false`, `thirdPersonKey=KEY_LMENU`, `forwardPersonKey=KEY_NONE`,
`smoothCamera=true`, `snaplookToggleMode=false`. Enum perspectives: THIRD=1,
FORWARD=2. No invented mode setting is added to the modern owner.

In hold mode the first press captures the prior perspective; every permitted
press, including repeated DOWN, switches perspective, invalidates chunks and
conditionally restarts the shared transition. A release restores only if the
other configured key is physically up, irrespective of the quick-release flag.
If both bindings are equal, both callbacks execute, third-person first.

In toggle mode, the first press captures/starts; a press for another view switches
without restarting easing; a press for the current view restores/stops. Release
does nothing to the camera, for either short or long holds. Activation conflicts
with enabled Freelook if its configured key matches **either** Snaplook key.
Rejected activation does not prevent a later eligible release from restoring
the saved field, which initially contains zero.

There is no module-specific world, screen, reset, disable or close cleanup hook.
`setEnabled(false)` leaves active runtime state and the native view untouched;
event/key dispatch is gated. Resetting settings is separate from restoring a view.
The two clock providers preserve source wall-millisecond and monotonic-nanosecond
semantics; easing does not use replay virtual time.

`load`/`save` receive decoded maps with root `enabled` and nested `options`.
Missing/null values reset to constructor defaults; invalid typed values retain
the previous setting and report its key. Only nondefaults are saved. Legacy
`snaplookKey` maps to `forwardPersonKey` only for exactly `mode="Forward"`;
otherwise it maps to `thirdPersonKey`, with the opposite binding set to
`KEY_NONE`. Missing mode behaves as `ThirdPerson`. The migration helper preserves
legacy/unknown keys; the modern sparse module save writes the current schema.

## Integration and native boundary

Supply required `CameraBackend` perspective get/set and full-render-update
endpoints. Populate typed context from actual effective Freelook enablement,
its key identity, and actual replay fixed-camera state. Forward keyboard events
and physical state separately to `onKey`; mouse buttons `>=0` can use
`CameraInput.Key.fromMouse`. Feed only the original screen predicate into
`RecentScreenGate`. A suppressed release must not be synthesized later by the adapter.

Use one persistent `KeyBindingBridge` for each key option. On decoded key load,
reset, or UI edit, call `update(keyName, key -> settings.thirdPersonKey = key)`
(or the forward-key equivalent). Provide actual translated setting/category
names and required native factory/link/table/clash endpoints. Decoded-map load
alone does not register a Minecraft key; the bridge retains that native sequence.

`replayKeyCallback` consumes original `C_03455` mode/press/quick-release data and
the other key's physical state directly, bypassing the dispatcher as the source
does. Recording serialization/event subscriptions remain coordinator-owned.

Both modules must use the **same original Freelook static transition**. Adapt
`freelook.transition().start/stop` to `SnaplookModule.Transition`; the concrete
example is in [Freelook's README](../freelook/README.md). `CameraTransition` here
is an isolated copy for standalone use/testing. A combined client must not create
an independent live Snaplook transition. Cross-package keys can be mapped with
`Key.valueOf(otherKey.name())`; no shared files were changed.

Actual native perspective behavior and matrix interpolation are not present in
this owner's source. The original available JAR shows Snaplook calling the
shared start/stop helper, but provides no application of Freelook rotation to a
native camera matrix. The missing version class `X_00011` is documented in the
native-boundary receipt; Snaplook itself adds no version-label predicate. No
guessed camera transform, synthetic cleanup, or runtime/pixel-parity claim is made.

## Verification

`& ./verify.ps1 -JdkRoot '<installed JDK 17>'` compiles local sources and runs
`SnaplookModuleTest.main` from this directory. It also works from an extracted
module source archive, with no original/research files. Tests cover defaults,
legacy versions 11/12 and case sensitivity, equal bindings, both-key release,
hold/toggle ordering, conflicts, replay, GUI/timing boundaries, disable/reset,
native key traces, easing and local evidence hashes.

See [verification notes](verification/README.md) for durable results and selected-three
build details. [Resource request](resource-request.json) is empty: this owner
has no bundled asset path.
