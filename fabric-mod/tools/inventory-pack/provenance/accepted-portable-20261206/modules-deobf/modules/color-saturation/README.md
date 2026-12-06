# Color Saturation — `COLOR_SATURATION`

Java 17 / standard JDK implementation in `dev.lunarmodules.modules.colorsaturation`.
The module includes exact HSBC shader arithmetic, native shader identities,
two-pass orchestration, scheduling, warning/version predicates and resource life.

## Original owner and method evidence

[Inventory](evidence/inventory-row.csv): named
`com/moonsworth/lunar/client/p_62/p_09/p_20/ColorSaturation`; original
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Original source status remains **VERIFIED**. The module-local
[source](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_20/ColorSaturation.java.txt),
[mapping](evidence/mapping.tiny.txt), [ledger](evidence/ledger.tsv.txt),
[class SHA-256/javap index](evidence/original-classes.json) and
[source SHA-256](evidence/source-hashes.json) retain static provenance.
All indexed dumps use JDK 17 `javap -p -c -s`, never original execution.

`m_15889` handles both C_04595 and C_04420; dirty bypasses GUI/ReplayMod checks,
otherwise no GUI or active rewind plus not-owned shader enters apply.
`m_15890` recognizes exactly three case-insensitive group names. `m_15891`
checks world and enabled, applies the original Fast Render warning predicate,
clears dirty, loads all three literal IDs and sets hue/Saturation/Brightness/
Contrast. `m_15892` normalizes options; `m_14855` registers callbacks and schedules
the method reference, which reads current state when executed. `m_14963(false)`
schedules a global shader stop. Full shared bridge/dispatcher/replay helpers are
under `evidence/source/`; their original hashes/dumps are indexed locally.

## Behavior and integration API

Defaults: disabled, grayscale=false; `colorSaturationSaturation=5`,
`colorSaturationHue=0`, `colorSaturationContrast=5`,
`colorSaturationBrightness=5`, each range 0..10. Values <=0 map to 0; other values
divide by 10 and cap at .99 when >=1. Grayscale overrides only Saturation to 0.
`save/load/reset` provide validated Properties using these source IDs; they do
not replace the original JSON/recording/version configuration framework.

The fragment rotates hue by Rodrigues' formula around `(0.57735,0.57735,0.57735)`,
then applies contrast, brightness and squared weighted RGB luminance saturation
in that exact order. The weights are .299/.587/.114, output alpha is 1, and the
portable `shade` routine performs no invented clamp or gamma conversion. Both
original shader bytes and a directly testable CPU expression are retained.

The pass sequence is main → swap with lunar_colorsaturation, then swap → main
with native blit. All temporary targets use full native main-target dimensions;
no extra pass, downsampling or bilinear filter is introduced. Shader profiles
retain all legacy/core/versioned fragment identities, inline JSON declarations,
modern `LunarFragmentUniforms`/`SamplerInfo` and native BlitConfig. SHA-256 is
checked before compiling preserved assets.

The constructor requires a primitive GPU backend, asset reader, global shader
slot, live Context supplier, scheduler, warning sink, wall clock and live
framebuffer supplier. `claimPostEffectSlot` arbitrates/publishes the native slot and
notifies an evicted owner to invalidate; compilation and drawing belong to the
sole local graph. Applying allocates and configures through `prepare()` in
the source callback/scheduled task, before drawing. Each actual option apply
recreates the native color chain, matching the source unconditional load.
`render(frame)` runs both full-screen passes. Resize recreates owned targets;
profile/resource-generation changes recompile; `invalidate()` handles external
slot/resource/context invalidation. Native/external main targets are never owned.
`close` disables, schedules the source global stop where applicable, and disposes
owned resources. The adapter must drain its scheduler on the same native thread.

Fast Render warnings require the source numeric predicate `MC_VERSION <= 5`, an
available optional bridge, Fast Render true and wall-clock difference strictly
greater than 20000 ms. The exact translation key is
`colorSaturationModFastRender`. No Minecraft version label is guessed from 5.
Rewind allows callbacks with a GUI; clean ReplayMod suppression does not prevent
dirty callbacks. Queued applies re-read world/enabled state; queued stop uses the
then-current global renderer, including a foreign shader, as the source does.
The original contains no module-specific preview path; its dispatcher enablement
is a caller integration input, not an added preview bypass.

## Explicit native limitations

The source closure supplies only interfaces for
`C_00407.bridge$loadPostEffectShader/isShaderActive/getShaderGroup/stopUseShader`,
`C_00495` framebuffer construction, and `C_00496/97/98` native process/program
operations. Exact interface sources and original javap dumps are included.
Required backend operations own native compile/link, native framebuffer
format/depth/initial-clear policy, exact full-screen vertex geometry/projection/
viewport/raster setup, uniform/std140 uploads, and full GPU state capture/restore.
Original ADD/ONE/ZERO is issued where declared. Native blit state/descriptor
resolution stays native; no substitute shader or guessed vertex implementation
is inserted. Null unresolved legacy blit sampler or external blit vertex identity requires that native
descriptor. Unknown native allocation/filter details are explicitly not recovered.

All 13 Lunar-specific post/program/fragment paths and exact SHA-256 values are in
[resource-request.json](resource-request.json); original bytes for portable tests
are copied under `evidence/resources/`. The shared resource capture already
contains every Lunar-specific dependency. The remaining exact native vanilla
dependencies are listed by the [shared shader audit](../../verification/shaders-batch-02.json).
Backend absence or unsupported native paths must throw explicitly. This API
surfaces load failures as Java exceptions instead of the original logger, while
retaining dirty/reset/load sequencing; it does not claim a working Minecraft GPU
adapter or visual equivalence.

## Verification

`ColorSaturationTest.main` runs from this module directory and checks exact keys,
defaults/ranges/normalization/grayscale, source-derived neutral/gray/hue/order
fixtures, GUI/rewind/ReplayMod gates, live scheduled state, warning equality and
version/optional-bridge branches, failed load dirty state, config/reset, shader
ownership and all six preserved asset profiles. Strict command fixtures check
the source JSON pass order and hashes, dimensions/filter declarations, resource
reuse/resize/reload, partial allocation/compile/draw failures, optimized-out
uniforms, disposal and state restoration including simultaneous draw/restore
failure.

See [verification receipt](evidence/verification.json) for the successful private
JDK 17 selected-three build and tests from extracted sources. Generated outputs
historically live under `modules/menu-blur/build/verification`, outside the source
deliverable. No original classes, client or natives were executed; these are
command/arithmetic tests, not pixel-parity evidence.
