# Motion Blur — `MOTION_BLUR`

Java 17 / standard JDK implementation in `dev.lunarmodules.modules.motionblur`.
This module owns the actual phosphor algorithms, render/option-event policy,
uniform mapping and ordered history/presentation graph.

## Exact evidence

[Inventory](evidence/inventory-row.csv) identifies named owner
`com/moonsworth/lunar/client/p_62/p_09/p_36/MotionBlur`, original owner
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIHIOORROORIICRIHCRIIHRRHIRHOR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Source status stays **VERIFIED**. Read the complete local
[owner source](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_36/MotionBlur.java.txt),
[mapping](evidence/mapping.tiny.txt), [ledger](evidence/ledger.tsv.txt),
[original class hashes/javap index](evidence/original-classes.json), and
[source hashes](evidence/source-hashes.json). Indexed original dumps use static
`javap -p -c -s`; no original classes are compiled or executed.

`m_16466` is the C_04595 event consumer: dirty or no effective GUI plus not-own
shader enters apply; clean ReplayMod suppression exits. Rewind's recorded screen
replaces the live screen only for this event. `m_16467` checks four exact shader
names, including literal `minecraft:lunar_motionblur_core_v1_12_5` (not silently
renamed to another version). `m_16468` checks world presence, clears dirty before
loading if necessary, computes Phosphor and sets matching uniform handles.
`m_14855` registers both dirty callbacks; these consult the live GUI and can
apply immediately without an enabled check. `m_14963(false)` stops **any** active
global post-effect shader, matching source. Full bridge, listener, replay and
configuration helper sources are copied under `evidence/source/`.

## Implementation and lifecycle

Defaults: disabled; `value=5`, range 1..10; `type=v3`, with exact IDs v1=0, v2=1,
v3=2. V1 factor is `0.7f + value / 100.0f * 3.0f - 0.01f`. V2 is
`1 - min(value / 10.0f, .99f)` using the original branch/operand order. V3 uses
`value / 10.0f`. Phosphor is `(factor,typeId,0)`.

The shader preserves V1 component maximum, V2 mix and V3 alpha decay
`max(0,min(previous.a-.325,previous.a*factor*.95))`, then RGB blending and forced
alpha 1. `shade()` exposes the exact fragment math without substituting a
different temporal effect or silently clamping CPU results.

The three passes are main + previous → swap, swap → previous, swap → main.
History updates before presentation and persists between stable frames. Legacy
and core own both swap and previous targets. Modern assets declare only swap;
`minecraft:previous` is an externally supplied native persistent target and its
absence throws explicitly before GPU mutation. No invented initial history pixel
is supplied. Full main-target sizes are used; resize recreates owned targets,
generation/profile changes destroy/recompile resources, and old native external
targets are never deleted. Core's original linear-filter declaration and modern
per-input bilinear declarations remain in the original graph bytes and typed
bindings. Previous sampling does not receive a guessed modern bilinear flag.

Construct with a typed backend, asset reader, shared ShaderSlot and current
framebuffer supplier. Source load callbacks allocate through `prepare()` before
the first draw. `claimPostEffectSlot` arbitrates/publishes the native slot and
notifies an evicted owner to invalidate; compilation and drawing belong to the
sole local graph. Option callbacks update Phosphor handles immediately, preserving
history. `render(frame)` issues the actual three-pass command sequence. Native
slot replacement/resource/context loss requires `invalidate()`. `close()` and
disable release owned GPU objects and preserve the source global-stop semantics.
`save/load/reset` provide validated Properties using original option IDs; the
original JSON/version/recording configuration framework remains integration-owned.
Reset follows the source option callback policy, so a no-GUI callback with a
world can request a shader even while the module's enabled setting is false.

## Native boundaries and assets

Original `C_00407` declares shader load/active/group/stop but has no native loader
implementation in the supplied closure. `C_00495/96/97/98` expose framebuffer,
post-group, uniforms and program/pass interfaces; their native implementation
is similarly absent. Local sources and javap dumps identify these exact missing
targets. Required backend operations compile/link original source, allocate with
the native clear/format/depth policy, perform the native full-screen geometry,
projection and raster state, bind native samplers/uniform blocks, and capture and
restore all modified GPU state. Missing native methods must fail explicitly.
Native-slot registration/arbitration is required through ShaderSlot; it does not
replace the portable graph with a generic blur service.

The source-compatible event API expects effective dispatcher enablement.
No module-local preview branch is present in the original. Replay screens and
ReplayMod suppression are explicit typed inputs, not inferred version labels.
Native resource-profile selection is an explicit `Profile`, independent of any
guessed MC_VERSION number. `partialTicks` is passed to the native fullscreen
policy unchanged. Failures are surfaced as Java exceptions instead of original
logging; dirty-before-load and retry-by-missing-shader policy are retained.

All 13 original post/program/fragment asset paths and SHA-256 values are listed
in [resource-request.json](resource-request.json), with exact source-archive copies
under `evidence/resources/`. The shared coordinator capture contains them all.
Only the version-native vanilla sobel/blit/screenquad dependencies and GPU
implementations remain; see the [shared shader audit](../../verification/shaders-batch-02.json).
Legacy/native external blit vertex identity is left unresolved for its required
native descriptor rather than guessed. Unknown native allocation/filter details
are not claimed as recovered; `NATIVE_USE_LINEAR_FILTER` preserves the core flag
distinct from known modern bilinear input filtering. Null legacy blit sampler
names require resolution from the same native descriptor. Original declarations
are preserved for that adapter.

## Tests

`MotionBlurTest.main` runs from this module directory and checks defaults/ranges,
type IDs/factors, the three source algorithms, dirty timing, live versus recorded
GUI, ReplayMod bypass, exact ownership aliases, foreign-shader disable, failures,
config/reset, all six shader profiles, original asset hashes and ordered history
draws. Its strict backend recorder also checks full/odd dimensions, resize,
generation reload, object ownership, partial allocation/program/draw failures,
optimized-out uniforms, missing native history, cleanup and state restoration.

The [durable verification receipt](evidence/verification.json) records the private
selected-three JDK 17 build and extracted-source tests. Private outputs are
historically under `modules/menu-blur/build/verification`; they are not required
in the source archive. No original execution, dependency download or pixel-parity
claim is part of this deliverable.
