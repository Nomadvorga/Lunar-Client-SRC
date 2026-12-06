# Damage Tint — batch 02

Java 17, JDK-only implementation of `DAMAGE_TINT`: persistent tick health state,
heartbeat cadence, exact source tint arithmetic, legacy vignette quad and the
>=30 native GUI blit payload. Research source status remains **VERIFIED**, which
does not imply native rendering or pixel parity.

## Sources and evidence

- [Inventory row](evidence/inventory-row.csv), [ledger](evidence/ledger.extract.tsv),
  [mapping](evidence/mapping.tiny.extract.txt), [class hashes](evidence/original-class-sha256.tsv),
  [reference hashes](evidence/reference-sha256.tsv), [provenance](evidence/provenance.json).
- [DamageTint owner](reference/com/moonsworth/lunar/client/p_62/p_09/p_85/DamageTint.java.txt):
  `m_18311` tick, `m_18312` rendering, `m_18313` player exemptions.
  [Original javap](evidence/DamageTint.original.javap.txt) and
  [named javap](evidence/DamageTint.named.javap.txt) preserve branch/cast evidence.
- [C_04929](reference/com/moonsworth/lunar/client/util/C_04929.java.txt) `m_26624`
  truncating RGB multiplier; [C_02590](reference/com/moonsworth/lunar/client/p_42/p_10/p_66/C_02590.java.txt)
  float clamp; [C_02046](reference/com/moonsworth/lunar/client/p_13/p_45/C_02046.java.txt)
  `m_09556` quad ordering and reciprocal UV arithmetic.
- [C_00371](reference/com/moonsworth/lunar/p_23/p_45/p_20/p_10/p_66/C_00371.java.txt)
  `f_00731/m_01346` render type; [C_00372](reference/com/moonsworth/lunar/p_23/p_45/p_20/p_10/p_66/C_00372.java.txt)
  `f_00808`, `f_00790`, `f_00784/f_00781` pipeline/snippet/uniforms;
  [C_00285](reference/com/moonsworth/lunar/p_23/p_23/p_23/C_00285.java.txt)
  `f_00651` blend and two-argument expansion.
- [Color/chroma](reference/com/moonsworth/lunar/client/p_54/C_02748.java.txt),
  [C_04369 render event](reference/com/moonsworth/lunar/client/p_67/p_10/p_09/C_04369.java.txt),
  [feature event lifecycle](reference/com/moonsworth/lunar/client/p_62/p_23/C_04291.java.txt).

Exact original owner and source SHA-256 are retained in the inventory row. Research
input root is `D:/Lunar-Client-SRC-deobf-work-20261202`. All copied sources are inert
text, not compilation inputs.

## Behavior and settings

[DamageTint](src/main/java/dev/lunarmodules/modules/damagetint/DamageTint.java)
defaults to disabled; `vignetteColor=-65536`, `vignetteIntensity=1` in [0,1],
`showVignetteBelow=100` in [0,100], `heartbeatAudio=false`,
`heartbeatAudioVolume=1` in [0,1]. Color suboptions are chroma=false, speed=40 in
[1,100], type=WAVE, with stored ARGB. Native option IDs are retained.

- Share one `State` holder per runtime: original ratio is static and initially 1,
  heartbeat countdown static and initially 0. Each enabled tick with a player
  updates `health/maxHealth` before creative/spectator/audio/pause gates. Null
  players and disabled subscriptions leave the state alone.
- Paused, muted, creative or spectator ticks do not decrement heartbeat countdown.
  At countdown <=0, first assign `(int)(17f+health*3f)`, then reject ratio==0,
  ratio>.5, and ratio>=threshold. Otherwise submit exactly
  `playSound(lunar:sound/heartbeat.ogg,false,volume)`. Positive counters decrement
  without reapplying those ratio gates until the next reset. At health=10 the
  counter resets to 47, giving 48 eligible ticks between sounds.
- Rendering uses the **cached tick ratio**, not the health in the render snapshot.
  Require player/world, noncreative/nonspectator, nonzero ratio and ratio<threshold.
  Compute `clamp((1f-ratio/threshold)*intensity,0f,1f)` with source float order.
  Evaluate color at source position 0, strip picker alpha, multiply each RGB
  component with integer truncation, then bitwise complement the packed result.
  This is RGB tint inversion, not opacity scaling. Source NaN/zero-max behavior
  is retained; no extra health sanitization or threshold divide guard is added.
- Below source version 30, emit bottom-left, bottom-right, top-right, top-left
  vertices at Z=0 using event width/height. UV endpoints use `w*(1f/w)` and
  `h*(1f/h)`; they are not simplified to literal 1. Quad submits BATCHED.
- At source version >=30, require native GUI dimensions and preserve the full
  `C_00516.bridge$blit$v1_21_6` payload: pipeline, texture, XY=0, UV=0,
  GUI width/height for both quad and texture extents, and packed tint. Missing
  native GUI context fails, matching the source `orElseThrow` boundary.

The typed pipeline records `core/position_tex_color` vertex/fragment identities,
`Sampler0`, source vertex-format field `C_00353.f_00687` with QUADS, inherited `ModelViewMat`, `ProjMat`,
`ColorModulator`, blend `(ZERO,ONE_MINUS_SRC_COLOR,ZERO,ONE_MINUS_SRC_COLOR)`,
`m_01322(null)` depth setter and depth-write=false. The legacy render type records
name `vignette`, buffer size 256, the three false factory arguments and the three
false texture-state arguments from `C_00357.C_00367.m_01288`. Unknown argument
labels remain source-named rather than assigned guessed meanings.

## Integration, configuration and limits

Route native tick `C_04508` and render `C_04369.C_04370` as separate priority-100
subscriptions with the original order. Apply native feature-policy restrictions
at dispatch. These are not scalar HUD elements: no common HUD preview/debug/anchor
rules are synthesized. Supplying the same snapshots and source/replay nanoseconds
is deterministic; no wall-clock audio scheduling is added. Chroma uses shared
`ChromaColor` with actual scaled resolution and `C_04834.m_26247` clock policy.

`RenderBackend` must apply the **current event render context/matrices**, exact
native pipeline state and texture binding, draw the given vertices in order, and
perform BATCHED submission with the source render-type restoration. It must bind
the named inherited uniforms from native context. For >=30, call the exact GUI
blit endpoint. The native implementations of render-type creation, GPU submission,
vanilla shader program/resources and version-specific GUI graphics are absent.
Portable code does not invent GL state restoration beyond that pipeline contract.
[C_00516 interface](reference/com/moonsworth/lunar/p_23/p_45/p_66/C_00516.java.txt)
is evidence of the required modern endpoint.

[C_00488 interface](reference/com/moonsworth/lunar/p_23/p_45/C_00488.java.txt)
returns the sound handler, whose [C_00322 interface](reference/com/moonsworth/lunar/p_23/p_45/p_10/C_00322.java.txt)
defines `bridge$playSound(C_00705,boolean,float)`; `SoundBackend` owns the native one-shot.
Playback/decoder/audio device behavior is external. Missing backend services fail
only when a draw/sound is required; suppressed paths may be tested without them.
No native implementation is executed by these tests.

`save/load` transport valid option values through portable flattened `Properties`
using the source keys and color subkeys. This does not implement Gson containers,
legacy color migrations, settings UI or server integration. Missing properties
retain current values; invalid ranges/nonfinite settings are rejected explicitly.
`resetOptions` restores constructor settings/enablement without clearing the two
source-static state values. `close` disables the portable subscription; it does
not reset the shared state or stop a one-shot sound the source did not cancel.

## Resource request

[Machine-readable request](evidence/resource-request.json):

- Coordinator should capture original `assets/lunar/sound/heartbeat.ogg`
  (11,868 bytes), SHA-256
  `da197ea34091c863da00842800c8d529796ee81f4fc159defa391a2bf4bba47f`,
  to shared `resources/assets/lunar/sound/heartbeat.ogg`.
- External `minecraft:textures/misc/vignette.png` is already in
  `inventory/batch-02-resources.json`. Its hash depends on the external version
  resource and is unknown here. Native `core/position_tex_color` programs,
  includes, uniform bindings and any target-version shader selection are required.

No shared resource or inventory is modified by this module owner. No replacement
texture/shader or downloaded dependency is included.

## Verification

[Standalone test](src/test/java/dev/lunarmodules/modules/damagetint/DamageTintTest.java)
checks copied-source hashes, defaults, shared/static state lifetime, pause/mute/
creative/spectator/null-player paths, countdown reset/decrement and threshold
boundaries, exact packed tint/truncation, full legacy vertex payload, version29/30
and native GUI dimensions, required-service errors, NaN/negative health paths,
fixed-time chroma and configuration round trips.

The selected-three build and archive procedure are documented in the
[particle module](../particle-changer/README.md). The public test main runs with
`-ea -Djava.awt.headless=true` from this module directory or its extracted archive
copy. [Durable receipt](evidence/verification.json) records both contexts and
isolated compilation with only shared classes. Required JDK modules are
`java.base` and `java.desktop`. Validation covers calculations, state and native
payloads; it does not establish final pixels or successful game/audio integration.
