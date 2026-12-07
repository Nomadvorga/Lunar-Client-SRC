# Native postprocessing handoff

This package implements `color-saturation`, `motion-blur`, and `menu-blur` using
the accepted `dev.lunarmodules` policies and their `POST_1_21_2` pass graphs,
which are the source profiles for Minecraft 1.21.4. It does not modify those
policies or their imported shader resources.

The added four recovered world adapters (`hurt-cam`, `damage-tint`,
`chunk-borders`, `hitbox`) are documented in [WORLD-INTEGRATION.md](WORLD-INTEGRATION.md).
The single installer now registers all seven. The world adapters require the
additional exact config `deobfuscated.postprocessing.world.mixins.json`.

## Root integration

Call `dev.renderhud.deobfuscated.postprocessing.PostProcessingModules.install()`
once from the common client module installer. Add the following client config
to the root-owned `fabric.mod.json` mixin list:

```json
{"config": "deobfuscated.postprocessing.mixins.json", "environment": "client"}
```

Both are required. This worker intentionally did not edit metadata, the shared
initializer, `RenderHudClient`, or `LunarModsScreen`. Do not also call the render
facades from a HUD callback: the two mixins own rendering and frame cadence.
Installation registers all seven real bridges, the resource reload listener,
and the client shutdown callback. Existing registry disconnect forwarding
queues invalidation; world identity changes independently invalidate on render.

The default native menu categories are:

| Source category | Registered native classes (subclasses also match) |
| --- | --- |
| Inventory | `HandledScreen` |
| Pause | `GameMenuScreen` |
| Lunar | `LunarModsScreen`, `DeobfuscatedSettingsScreen`, `PortableModuleSettingsScreen`, `InventoryPackSettingsScreen`, `NativeInventorySettingsScreen`, `FabricPackOrganizerScreen` |

Additional settings owners can register their actual child screens after install:

```java
PostProcessingModules.registerScreen(MenuBlur.Category.LUNAR, MySettingsScreen.class);
```

`registerScreen` queues the registration for the render thread. It does not
infer categories from screen names or register every `Screen` as a match.

### Custom background facade for root and worker2

For a matched in-world menu, the adapter blurs the current framebuffer and draws
the source category tint before the screen's `render` method. The Screen mixin
suppresses the vanilla `applyBlur`, `renderDarkening`, and
`renderInGameBackground` calls for that exact successfully rendered screen/frame.

Custom screens that draw their own panorama, dim, opaque background, or old blur
must guard **only that background drawing** with:

```java
if (!PostProcessingModules.isMenuBackgroundManaged(this)) {
    drawExistingBackground(context);
}
```

Keep panels, text, widgets, tooltips, and foreground content outside the guard.
The root needs to reconcile its old `LunarModsScreen` render path this way.
The same applies to the existing opaque fills in the generic settings screens
and the Pack/Inventory hosts if the blurred world should remain visible there.
Their files are outside this wave's ownership and have not been changed.
No extra blur or tint call is needed: the facade reports completed rendering.
It returns false for title screens, unregistered/disabled categories, overlays,
failed backends, different screen identities, and frames without a world render.

## Concrete hooks

Machine-readable per-module descriptors are in `HOOKS.json`. All injection
targets below were inspected in the cached named 1.21.4 Yarn build.8 client jar.

| Module | Native injection | Portable policy and actual passes |
| --- | --- | --- |
| `color-saturation` / `COLOR_SATURATION` | `GameRenderer.render(RenderTickCounter, boolean)`, after its single `Framebuffer.beginWrite(boolean)` invocation | `onRenderOrScreenEvent`, then `render`: source HSBC shader `main -> swap`, native blit `swap -> main` |
| `motion-blur` / `MOTION_BLUR` | Same world injection | `onRenderEvent`, then `render`: source phosphor shader `(main, previous) -> swap`, blit `swap -> previous`, blit `swap -> main` |
| `menu-blur` / `MENU_BLUR` | `Screen.renderWithTooltip(DrawContext, int, int, float)`, HEAD | Source `consumeLunar` or `update`/`background`, then `render`: horizontal `main -> swap`, vertical `swap -> main`, horizontal `main -> swap`, blit `swap -> main`; source tint follows |

`GameRenderer.render` HEAD drains validated settings updates, observes world and
FBO identity/extents, clears per-frame background flags, and selects the shared
slot owner. The world hook runs after vanilla world/spectator postprocessing and
before floating items, the HUD, and screen drawing. The menu hook flushes pending
GUI geometry, blurs the world plus already rendered HUD, and leaves foreground
widgets sharp. It runs once per matching current screen/frame.

## Settings and persistence

All settings are exposed through public scalar facades, because the accepted
policies' setting fields are private. The facades validate the portable ranges
and convert to the policies' own `Properties` APIs; they do not replace shader
math or callback policy. The generic editor and card toggles can use the ordinary
`ModuleBridge` API and `PortableModuleRegistry.save(bridge)`.

| Module | Exposed fields and accepted ranges |
| --- | --- |
| Color | `enabled`, `grayscale`; `colorSaturationSaturation`, `colorSaturationHue`, `colorSaturationContrast`, `colorSaturationBrightness`: finite floats `0..10` |
| Motion | `enabled`, `value`: integer `1..10`, `type`: source enum `V1`, `V2`, `V3` |
| Menu | `enabled`, `blurStrength`: integer `0..20`; for each `Lunar`, `Inventory`, `Pause`: `blur<Category>Toggle`, signed ARGB `blur<Category>Background`, `blur<Category>Chroma`, integer `blur<Category>ChromaSpeed` `1..100`, source enum `blur<Category>ChromaType` |

Defaults match the portable policies: color and motion disabled, menu enabled,
strength 4, motion value 5/type V3, color HSBC `5,0,5,5`, Lunar background zero,
Inventory/Pause background `1862270976`, chroma disabled/speed 40/type WAVE.

Invalid field edits fail before entering the render queue and restore the last
accepted facade state. Configuration loading validates a candidate before
publishing it. Accepted changes enter the policy at the next render-frame HEAD;
disk serialization uses the registry's normal schema and atomic writes under
`config/renderhud-portable/{color-saturation,motion-blur,menu-blur}.json`.
The portable policies still own uniform conversion and dirty/load callbacks.
Motion factor/type changes update uniforms without discarding existing history;
menu strength changes update existing Radius handles without restarting its
animation. Source menu background alpha clamping is reflected back into the
facade and is included in the next registry save.

Each bridge supplies a real `Reload shaders / clear history` action. It queues
GPU invalidation and retries on the next render. `activeModule()` reports the
selected adapter ID, and `backendFailure(id)` exposes the current suspension
reason. Failure details are also appended to the bridge's `limitations()` and
logged once per failed attempt. An enabled preference can remain saved while a
backend is suspended; no placeholder draw or successful-backend claim is made.

## Backend, lifecycle, and deliberate deviations

Effect fragments, descriptors, and chains are read from the immutable bundled
source resources. The portable `Asset.read` checks each original SHA-256 before
the backend sees the bytes. `build.gradle` packages the immutable imported
`assets/minecraft/shaders/**` and `assets/minecraft/post_effect/**` trees under
`assets/renderhud/recovered/minecraft/`, outside native shader discovery.
`MinecraftPostBackend.bundled` maps only these original shader paths to the
relocated bytes. See [SHADER-PACKAGING.md](SHADER-PACKAGING.md) for the resource
reader trace and artifact checks. Imported textures retain their Minecraft paths.
The three owned resources under `assets/renderhud/shaders/deobfuscated` provide
a fullscreen vertex shader equivalent to vanilla 1.21.4 `post/sobel` and the
vanilla blit fragment/descriptor with renderhud identities. There are no effect
fragment approximations or substitute tint-only implementations.

The actual 1.21.4 APIs are `CompiledShader.compile`,
`ShaderProgram.create(vertex, fragment, VertexFormats.POSITION)`,
`ShaderProgram.set(definition.uniforms(), definition.samplers())`, individual
`GlUniform` values, `ShaderProgram.bind/unbind`, and `BufferRenderer.draw` with a
native POSITION quad. `ProjMat` is set directly on the owned program; global
projection/model-view matrices are not replaced. The graph uses native
`Framebuffer.resize/delete/beginWrite` allocations with RGBA8 color, no depth,
clamp-to-edge sampling, and a complete initial transparent clear. Allocation is
split from construction so a partially allocated FBO can be deleted on failure.

The source has a shared post-effect slot. This adapter chooses a deterministic
priority: **matching menu > motion > color**, with a failed effect omitted until
a retry trigger. This replaces unavailable original listener-registration
ordering and avoids competing policies recompiling each other every frame.
Effects are not composed simultaneously. The adapter slot is separate from
vanilla's spectator shader slot, and disabling an inactive effect cannot evict
another effect or vanilla's shader. This arbitration is an explicit backend
deviation, not a claim about original multi-module event ordering.

Modern source motion blur requires an external `minecraft:previous` target.
The adapter owns that native FBO and seeds it by copying the current world frame
before the first phosphor pass. This avoids using black or a previous world's
contents on startup. Initial history/format behavior is a source adapter
boundary; the chosen RGBA8/current-frame seed is a documented deviation.

Resource reload increments generation and disposes cached GPU objects before
the next use. World identity, main-FBO identity, color attachment, viewport size,
and texture extents are observed at render HEAD. Changes release programs/swap
targets/history and seed fresh history when motion resumes. No world, a reload
overlay, a nonpositive render size, module disable, or a shared-slot switch
releases the active pipeline. Closing a matched menu releases its pipeline and
restarts the source animation on the next eligible entry. Client shutdown
explicitly releases remaining GPU resources on the render thread. Main FBOs
and native shader-loader programs are borrowed and are never deleted here.

State scopes restore read/draw framebuffer bindings, viewport, program and
RenderSystem shader reference, affected texture bindings and filter parameters,
VAO/buffers with BufferRenderer cache invalidation, color/depth masks, clear
color, depth/cull/blend/scissor/stencil/logic state, blend factors/equations,
RenderSystem shader line width/color, and polygon mode. Fullscreen passes disable depth writes and preserve the main
depth attachment; their overwrite blending follows the source pass contract.
Native filtering requests are applied per sampler and restored afterward.

Original replay/rewind providers and external shader-mod FBO handoffs are not
available in this client adapter. Contexts explicitly represent their absence.
Resource packs can reload the owned vertex/blit resources; original effect bytes
retain their accepted hashes. The menu animation retains the source's lack of a
final Progress snap after 125ms. No original-client pixel/event equivalence or
Iris/OptiFine compatibility is asserted.

## Inspection and root-owned verification

Read-only `javap` inspection covered the named 1.21.4 client/common jars,
RenderSystem, ShaderProgram/CompiledShader, Framebuffer, BufferRenderer,
VertexBuffer, GameRenderer and Screen bytecode, native post-effect quad drawing,
and Fabric resource-reload/shutdown APIs. `API-SIGNATURES.txt` retains the primary
signature capture. A static hash comparison found all **39** referenced source
shader assets with **zero mismatches**. Scoped whitespace/conflict-marker and
descriptor checks were performed without compiling or executing the client.

Root still owns all compilation, mixin injection verification, and game checks:

1. Add install/config wiring, build, and verify both required mixins apply.
2. Enable color alone. Verify neutral defaults, grayscale, all four sliders'
   endpoints, edited values after restart, and a sharp unaffected HUD.
3. Enable motion alone. Compare V1/V2/V3 with slow and fast camera motion, then
   change value/type while enabled and verify continuity and saved settings.
4. Open inventory/container, pause, ordinary Mods, and the generic editor.
   Verify the three blur passes, 125ms source animation, category toggles,
   ARGB/chroma backgrounds, and sharp foreground. Reconcile custom background
   guards as described above; verify title/no-world behavior separately.
5. Enable both world effects, then open/close a matched menu and disable each
   owner in turn. Verify the documented priority, fresh history on resume, no
   repeated compilation, and intact vanilla spectator effects.
6. Resize/fullscreen, change GUI scale, reload resources, trigger a reload
   overlay, disconnect/rejoin, change dimension, minimize/restore, and stop the
   client. Verify correct output size, fresh history, no stale texture IDs,
   no GL errors, and no growing FBO/program counts across repeated transitions.
7. Exercise an invalid setting and a broken owned shader resource. Verify
   rejected validation or the explicit backend suspension, then restore the
   resource and use Reload shaders. Check widget/tooltip rendering afterward
   for scissor, blending, texture-filter, and shader-state leaks.

Native compilation and Minecraft verification remain root-owned. The shader
packaging follow-up has standalone JDK regression checks documented in
[SHADER-PACKAGING.md](SHADER-PACKAGING.md). No Gradle build or Minecraft client
was run for that packaging change; changes remain uncommitted and unpushed.

## Opt-in real-client evidence contributors

`PostProcessingEvidence.install()` registers through `ModuleEvidence.register`
only when `ModuleEvidence.enabled()` is true; it is invoked by the runtime
installer. No additional root callback or evidence registration is required.
The separate recovered-world contributor is described in WORLD-INTEGRATION.md.

The `post-*` scenes isolate the three bridges in the existing integrated-server
world fixture, use the ordinary options/action APIs without writing preferences
to disk, and restore runtime settings, window dimensions, and player position.
Run the evidence client in **windowed mode**: a fullscreen resize attempt records
an explicit failed scene. The native window resize uses `Window.setWindowedSize`,
waits for changed framebuffer dimensions, and then verifies disposal, rebuilding,
correct target sizes, and a fresh motion-history seed.

Native counters increment only after actual `BufferRenderer.draw` completion;
each completed module frame must submit exactly 2/3/4 fullscreen passes. A probe
arms only within the opted-in contributor. It reads real framebuffer textures
with `ScreenshotRecorder.takeScreenshot` immediately before/after the effect,
before HUD for world effects and before tint/widgets for menu blur. Readback GL
state is scoped. The normal client path performs no evidence readbacks.

The assertions check:

- Color: neutral input/output agreement, real grayscale channel equalization,
  changed colored world pixels, and real shader/target reload rebuilding.
- Motion: all three types' linked `Phosphor` values via `glGetUniformfv`, visible
  input/output changes across a synthetic camera turn, actual prior-history
  differences, swap/history/main agreement, history-preserving option updates,
  and reseeding/recreation after reload and window resize.
- Menu: a real `GameMenuScreen`, successful exact-screen managed background,
  zero-radius input/output agreement, visible pre-tint blur, reduced one-pixel
  edge energy, Radius changes without recompilation, and shader reload.
- Backend: explicit empty `backendFailure(id)`, linked native GL program status,
  complete native FBO status, valid attachment textures, live object counts,
  successful pass totals and nonuniform real input/output pixels. Failures are
  recorded as failed assertions/scenes; there is no CPU rendering fallback.

Sampled input/output differences use conservative tolerances for RGBA8 rounding;
the observations establish native behavior, not original-client pixel parity.
Source menu animation can retain zero Progress on a very slow renderer because
there is no final snap. Such a run fails the effective-blur assertion explicitly.
The harness captures its normal main-framebuffer screenshot for each scene.
No evidence run, screenshot, or GPU result is claimed by this handoff.
