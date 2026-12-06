# Four recovered world adapters

The `dev.renderhud.deobfuscated.postprocessing.world` package registers real
portable-policy owners for `hurt-cam`, `damage-tint`, `chunk-borders`, and
`hitbox`. Their source packages under `dev.lunarmodules.modules` are unchanged.
The existing `PostProcessingModules.install()` invokes
`RecoveredWorldModules.install()` after installing its three shader adapters.
Root does not need another entrypoint call.

## Exact root wiring

Register this additional client config in root-owned `fabric.mod.json`:

```json
{"config": "deobfuscated.postprocessing.world.mixins.json", "environment": "client"}
```

It contains `HurtCamMixin`, `DamageTintMixin`, `HitboxMixin`,
`DebugRendererAccessor`, and `KeyboardMixin`. These are separate from
`deobfuscated.postprocessing.mixins.json`, which still owns the three shaders.
The default required-injection count is one; missing hooks are startup errors.

Root has reported guards on both old HurtCam expression modifiers, old Damage
Tint render/tick, old Hitbox render/tick, and old Chunk Borders render/tick.
Keep those guards based on actual registry ownership. Registering the recovered
bridge intentionally makes the old implementation inactive, including when the
recovered module's saved enabled preference is false.

Root's F3+G handler already toggles/saves registry `chunk-borders`; this package
does not install another F3+G toggle. Its keyboard hook handles only the source
optional `toggleChunkBorders` key/modifiers and changes transient visibility.
Use a separate physical key from F3+G for this optional binding.

## Per-module hooks and public host APIs

`WORLD-HOOKS.json` contains full descriptors. These named 1.21.4/build.8 targets
were checked against cached jars using read-only `javap`, including the static
hitbox method's **tickDelta, red, green, blue** float arguments.

| Module | Hook | Public facade if a host needs to route the hook itself |
| --- | --- | --- |
| HurtCam | `GameRenderer.tiltViewWhenHurt(MatrixStack,float)` expression after `SimpleOption.getValue()` and `LivingEntity.getDamageTiltYaw()` | `RecoveredWorldModules.hurtStrength(Object)` returns the vanilla option multiplied by portable `intensity()`; `damageTiltYaw(float)` applies enabled/raw-old-tilt native predicate |
| Damage Tint | `InGameHud.renderMiscOverlays(DrawContext,RenderTickCounter)` TAIL; bridge tick always dispatched by existing coordinator | `RecoveredWorldModules.renderDamageTint(DrawContext)` |
| Chunk Borders | `WorldRenderEvents.AFTER_TRANSLUCENT`; `DebugRendererAccessor` writes `showChunkBorder=false` at portable enable/disable; `Keyboard.onKey` HEAD for optional visibility binding | Ordinary registry enable/save for F3+G; `RecoveredWorldModules.keyPressed(long,int,int,int)` for the optional visibility key |
| Hitbox | Static `EntityRenderDispatcher.renderHitbox(MatrixStack,VertexConsumer,Entity,float,float,float,float)` HEAD, cancellable; bridge tick reconciles dispatcher flag both directions | `RecoveredWorldModules.renderHitbox(MatrixStack,Entity,float tickDelta)` returns whether to cancel the native callback |

The mixins already call those facades. A host should route each hook once.
All methods execute on the client/render thread. These four adapters expose
`RecoveredWorldModules.backendFailure(id)`; their `limitations()` append a
suspension reason, and each bridge offers `Retry native renderer`. Runtime
failures suspend the relevant renderer rather than running an old implementation
under the recovered ID. Settings changes/enablement or Retry clear suspension.

The existing coordinator dispatches `ModuleBridge.tick` for all bridges,
including disabled ones. This is necessary for Hitbox's recovered global
dispatcher synchronization. F3+B changes `shouldRenderHitboxes()` and the bridge
updates/saves native enablement through that portable synchronization policy.

## Settings and exact persistence contract

All four use the normal registry wrapper:

```json
{
  "schemaVersion": 1,
  "sourceId": "HURT_CAM",
  "settings": {
    "enabled": "false",
    "disableHurtCam": "false",
    "hurtShakingIntensity": "1.0",
    "oldCameraTilt": "false"
  }
}
```

Files are `config/renderhud-portable/{hurt-cam,damage-tint,chunk-borders,hitbox}.json`.
The generic settings editor uses `CodecSettings` cells; `bridge.save/load` expose
the source keys directly. HurtCam/Damage Tint retain source Properties strings;
chunk/hitbox use typed JSON values. No existing old-module JSON is silently
migrated. Root's legacy preference files remain separate.

| Module | Fields/defaults and source validation |
| --- | --- |
| HurtCam | `enabled=false`, `disableHurtCam=false`, `hurtShakingIntensity=1` with source Float.compare clamp `[0,2]`, `oldCameraTilt=false` |
| Damage Tint | `enabled=false`, `vignetteColor.hex="ffff0000"`, `.chroma=false`, `.chromaSpeed=40` `[1,100]`, `.chromaType="wave"`; `vignetteIntensity=1` finite `[0,1]`, `showVignetteBelow=100` integer `[0,100]`, `heartbeatAudio=false`, `heartbeatAudioVolume=1` finite `[0,1]` |
| Chunk Borders | `enabled=false`; `grid=true`, `gridSize=1`, `gridLineThickness=1`, `gridColor=-256`; `innerCorners=true`, `innerCornerThickness=1`, `innerChunkCornerColor=-16776961`; `outerCorners=true`, `outerCornerThickness=1`, `outerChunkCornerColor=-65536`; numeric source setters clamp `[1,5]` and round to an integer. `toggleChunkBorders=0` (source KEY_NONE), `toggleShift/Control/Alt=false` |
| Hitbox | `enabled=false`, `hitboxLinePattern="SOLID"`, `maxDistanceToggle=false`, `maxDistance=64` with source integer clamp `[1,128]`; each exact type has `hitbox<Type>LineWidth=1` source float clamp `[1,5]` with no rounding, `hitbox<Type>LineColor=-1`, `hitbox<Type>LookVector=false`, `hitbox<Type>Show=true` |

Chunk and Hitbox color keys also have `.chroma=false`, `.chromaSpeed=40`, and
`.chromaType="WAVE"` siblings. Signed ARGB values preserve all alpha bits.
Chroma providers call the shared recovered `ChromaColor` with the native GUI
dimensions and monotonic clock; animated values are never serialized as the
saved base color. Exact Hitbox types, in policy order, are `Player`, `Item`,
`ExpOrb`, `ItemFrame`, `Firework`, `WitherSkull`, `Snowball`, `Fireball`, `Arrow`,
`Projectile`, `Monster`, `Passive`, `Other`; hidden source `Mob` is also retained
and serialized, and its cells are exposed by this generic editor. `Mob` never
becomes a classifier fallback. Exposing those hidden cells is a UI deviation.

Chunk/hitbox transport rejects nonfinite floats before source setters. Source
clamps and integer precision remain authoritative for finite edits. Candidate
options are parsed before publishing; settings edits that fail validation do
not replace the accepted source configuration. Registry.save performs normal
atomic disk writes. Optional chunk key codes are native GLFW codes (0 means no
binding), not guessed original keycode translations.

## Source decisions and native boundaries

HurtCam uses portable `intensity()` and `oldCameraTiltOption()` at the actual
vanilla camera expressions. The accessibility setting remains a multiplier.
The source raw old-tilt getter deliberately has no enable/version predicate;
this 1.21.4 native consumer applies old tilt only while the source module is
enabled, matching the explicitly documented adapter choice.

Damage Tint calls portable `onTick` with actual health/max-health, creative,
spectator and paused facts. That policy retains the tick-cached health ratio,
countdown and threshold. `render` supplies the pre-30/version-28 source quad
vertices and complemented color. The native POSITION_TEX_COLOR shader draws
those exact vertices using vanilla `textures/misc/vignette.png` and the source
ZERO/ONE_MINUS_SRC_COLOR factors, with no depth writes. The source heartbeat
request maps to the existing `renderhud:heartbeat` event/asset. The counter
asserts native sound-manager submission, not physical audibility.

Chunk Borders calls portable `render` with local-player block/chunk lookup,
actual world build heights, native dispatcher camera origin and MODERN matrices.
Its portable source generates every line and chooses outer/grid/inner pass
order, colors, widths, half-grid step, and camera-height split. The native backend
supplies immediate RENDERTYPE_LINES draws. Unresolved source capability IDs
`disableSource01601`/`enableSource01600` are mapped to scoped native blending,
disabled culling, enabled depth testing and disabled depth writes. The wrapper
restores incoming native state; it does not claim original capability semantics.

Hitbox calls portable `classify` and `Config.shouldRender` for each native debug
callback. Distance uses the **local player** and integer block coordinates,
including the source inclusive radius/overflow behavior. Native facts preserve
independent overlapping traits and the recovered classifier owns precedence.
This adapter maps Passive traits to AnimalEntity and PlayerEntity; Player is
already classified earlier. The original interfaces do not supply a concrete
modern runtime-class map; broader passive-NPC mapping remains a native boundary.

The imported [Hitbox source boundary](../../../../modules-deobf/modules/hitbox/README.md)
explicitly says its original version-injected renderer is missing. This package
does not call the deliberate throwing `renderNativeHitbox` stub. Instead, a new
native renderer consumes the recovered policy and submits entity-local AABB
edges at the dispatcher-provided matrix, optional two-block blue look vectors,
and per-config width/color. Native SOLID/DASHED/DOTTED rendering uses the exact
source factor/mask through projected-pixel segment subdivision, bounded to 8192
subdivisions per edge. Original stipple phase, clipping, geometry, eye planes and
GL state are unrecovered; this native geometry is an explicit deviation and no
original-renderer equivalence is claimed. Hidden/out-of-range families still
cancel vanilla's callback while the recovered owner is enabled.

World/HUD drawing borrows native shader-loader programs and textures and deletes
neither. It scopes GL framebuffer/texture/program, VAO/buffer, blend/depth/mask,
line-width and other state through the shared native backend. Shader reloads
therefore use the loader's current programs without retaining old handles.
Line programs combine the incoming global model-view with the native callback's
local matrix. Projected stipple uses that same transform. The state scope saves
the RenderSystem shader-width value (which differs from GL_LINE_WIDTH in 1.21.4)
and shader color, so configured line width cannot leak to subsequent draws.
World geometry and entity facts are obtained per callback; no entity/world cache
survives disconnect or dimension transitions. Damage Tint deliberately retains
its portable source static-like health/countdown holder across world changes.

## Opt-in evidence and root verification

`RecoveredWorldEvidence` registers `world-*` scenes only when
`ModuleEvidence.enabled()` is true. They use the already integrated-server
fixture, real server damage/health and hunger synchronization, actual camera
expression callbacks, native vignette/sound submissions, real world chunk-line
draws/visibility, a UUID-identified server-seeded cow's native hitbox draws, recovered family hide
and integer-distance suppression. The scenes restore runtime preferences,
transient visibility, position/camera/game mode and server health/food/saturation; they do not save
synthetic evidence settings to preference files. Each scene gets the harness's
actual framebuffer screenshot. Backend suspension fails scenes explicitly.

These assertions establish executed native behavior plus recovered policy
decisions. Camera callbacks/native submit counters do not establish pixel parity
or audible playback. The hitbox evidence description explicitly identifies its
geometry as a new native adapter.

The contributor records a `Plan.blocked("hitbox", "original injected geometry
equivalence", ...)` limitation. Its native behavior assertions can pass while
the harness's `completeCoverage` remains false for that unavailable original
consumer. Do not erase this blocker or interpret native draw counters as
recovered original geometry evidence.

Root owns compilation/AP/mixin transformation and client runs. In addition to
the shared evidence run, check hurt shake/old tilt under real damage; health,
creative/spectator and paused tint/heartbeat exclusions; all chunk settings and
key/F3+G transitions; all entity families, line widths/colors/patterns/look
vectors, distance boundaries, F3+B reconciliation, and shader reload/disconnect
while enabled. No compiler, Gradle, or client was run by this worker.
