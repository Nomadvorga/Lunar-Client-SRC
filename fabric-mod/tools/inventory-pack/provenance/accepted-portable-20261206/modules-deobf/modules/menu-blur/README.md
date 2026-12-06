# Menu Blur — `MENU_BLUR`

Java 17 / standard JDK implementation in `dev.lunarmodules.modules.menublur`.
The implementation contains the original four-pass graph, real shader text,
screen consumers, settings callbacks and the 125 ms animation. GPU calls are
required typed primitives, not a generic blur callback.

## Provenance and exact owners

The [inventory row](evidence/inventory-row.csv) identifies named owner
`com/moonsworth/lunar/client/p_62/p_09/p_69/MenuBlur`, original owner
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
The source status remains **VERIFIED**; this port does not change its ledger.
The [source](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_69/MenuBlur.java.txt),
[mapping](evidence/mapping.tiny.txt), [ledger extract](evidence/ledger.tsv.txt),
[original class hashes and javap index](evidence/original-classes.json), and
[source hashes](evidence/source-hashes.json) are module-local evidence.
Each indexed dump is `javap -p -c -s` against an original classfile, never executed.

Method closure: `m_17482` loads the three literal shader IDs, discovers Progress
and Radius uniforms, initializes them to 0 and the strength, and starts the timer;
`m_17483` updates running Progress handles; `m_17484` conditionally resets/stops;
`m_17485` scales all ARGB channels; `m_17486/87` use category precedence and
superclass membership. Inner `C_03310.m_17501/02` clamps alpha and classifies
screens. Timer helpers `C_02033 -> C_02038 -> C_02030` and full consumer sources
`C_02163.m_01695`, `C_02046.m_01695`, `C_02206.m_10643`, color helper `C_02748`
and `C_04929` are copied under `evidence/source/`.

## Preserved behavior and use

`Settings` defaults enabled, strength `blurStrength=4` in 0..20. All
`blurLunarToggle`, `blurInventoryToggle`, `blurPauseToggle` defaults are true;
background keys have defaults 0, 1862270976, 1862270976. Registered native screen
classes are caller-owned integration inputs: the original sets start empty.
Matching walks superclasses, not interfaces, and checks Lunar, Inventory, Pause
in that order. The original constructor compares lowercase `"lunar"` against
`"Lunar"`; no additional toggle-stop callback is invented.

Passes are main → swap horizontal, swap → main vertical, main → swap horizontal,
then legacy vertical blur or core/modern blit to main. All temporary targets use
the full native main-target dimensions; there is no downsampling. `Radius` starts
at graph value 12 before the setting callback replaces it. Core declares
`use_linear_filter`; modern graphs declare per-input `bilinear`. The original
graphs, uniform blocks, samplers and shader versions are retained, including the
unusual `Radius` member inside BlurDir's v1_21_2 JSON declaration. Nothing repairs
or substitutes that source asset. `ShaderResources` verifies original bytes with
SHA-256 before passing them to the backend.

Construct with a required GPU backend, asset reader, shared `ShaderSlot`, wall
clock and supplier of the current native framebuffer `Frame`. GPU allocation
uses the sole graph owned here. `claimPostEffectSlot` arbitrates/publishes the
native slot and must notify an evicted owner to invalidate; the adapter must not
compile or draw a second post-effect graph when claiming the slot. Allocation
happens in the source load/update callback through `GpuPipeline.prepare`, before
drawing. `update()` publishes the squared elapsed/125 progress while the source
timer is running. At 125 ms it stops publishing; it does **not** snap to 1.
`render(frame)` performs the four native draws. Strength callbacks update existing
uniform handles immediately. `screenChanged(null)`, `enabled(false)`, browser
transitions and `stop()` use the recovered invalidation policy. Resource-generation
or profile changes recompile; resize recreates targets while retaining programs.
`invalidate()` is required on context/resource/slot invalidation. `close()` frees
all owned objects; native main/external targets are never deleted.

`consumeLunar` retains world, excluded-mode and rewind screen/permission gates,
and suppresses only the background fill during rewind. `consumeLegacyLunar`
retains the exact four source exclusion inputs, named by their otherwise unknown
source constants. Background samples preserve the width-twice operand in
`C_02748.m_12801`. Alpha clamping is persistent, color-option packing rounds, and
animated channel multiplication truncates. Optional WAVE/SHIFT backgrounds use
the shared recovered `ChromaColor`; callers supply source resolution and its
nanosecond clock with `ColorContext`. The blur timer itself uses wall-clock
milliseconds, not replay time. `save/load/reset` are a portable Properties view
of original keys, not a claim to replace the original JSON/config framework.

## Concrete native integration boundaries

`C_00407.bridge$loadPostEffectShader/isShaderActive/getShaderGroup/stopUseShader`,
`C_00495` framebuffer allocation/bind/delete, and `C_00496/97/98` process/program
methods have interfaces but no version-native loader, rasterizer or allocator
implementation in the supplied Lunar source closure. These exact interfaces and
their original javap dumps are local evidence. `C_04291` supplies the listener
registration gates; callers pass effective module enablement, not an invented
preview/replay bypass. There is no module-local preview path in the original.

The adapter must implement native compile/link, framebuffer format/depth/initial
clear policy, exact fullscreen vertex geometry/projection/viewport/raster state,
sampler and std140 operations, native shader-slot arbitration, and complete GPU
state capture/restore. JSON-declared ADD/ONE/ZERO is issued explicitly for effects
that declare it; undeclared native program state remains native. A null external
blit vertex identity means the missing native program descriptor must resolve it;
it is not a generated fallback. Unknown native allocation/filter semantics are
not asserted as recovered: `NATIVE_USE_LINEAR_FILTER` preserves the core pass
flag without pretending its absent native consumer is the modern bilinear path.
Null legacy blit sampler names likewise require the native program descriptor.
Backend operations must either implement the required
native behavior or throw. Java exceptions are surfaced to the adapter instead of
the original logger/printStackTrace; source retry flags/timer ordering are retained.

All 13 relevant original asset paths, sizes and SHA-256 values are in
[resource-request.json](resource-request.json); exact bytes are under
`evidence/resources/assets/minecraft/` for source-archive tests. The coordinator
has captured these assets into shared resources. The authoritative shared
[shader dependency audit](../../verification/shaders-batch-02.json) identifies
the remaining native-only vanilla dependencies. No Lunar shader asset is missing.

## Verification

`MenuBlurTest` is a standalone main and runs from this module directory. It checks
defaults/ranges/config/reset, original timer boundaries, active/expired stop,
superclass matching/category/disabled/rewind consumers, exact background bounds,
alpha/channels, shader load failure/missing-group diagnostic, all six asset
profiles and alpha formulas. The strict command recorder checks source JSON pass
order, shader hashes, target dimensions, reuse, resize, generation invalidation,
allocation/compile/draw/restore failures, cleanup and GPU state restoration.

Private builder invocation from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('menu-blur','motion-blur','color-saturation') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/menu-blur/build/verification"
```

See [verification receipt](evidence/verification.json) for the final build and
source-archive test results. Generated build paths in that receipt are historical
plain text; build artifacts are not source-archive requirements. No client,
original class, native code or pixel comparison is executed by these tests.
