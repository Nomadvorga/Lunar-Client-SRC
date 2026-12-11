# Native cosmetics rendering handoff

The production backend is `CosmeticRenderRuntime.create(LocalWardrobe)`, backed by `NativeCosmeticGeometry(CosmeticCatalog.load())`. The injectable `CosmeticRenderRuntime(LocalWardrobe, Geometry)` constructor remains available. Construction creates no framebuffer, texture, or worker thread. Models, animation controllers, native atlases, converted elytra images, and GPU frames are loaded only when needed.

This package owns native wear, PLAYER/COSMETIC preview targets, original model callbacks, camera/input handling, texture playback, and its separate cosmetic mixins. Root owns host integration, Gradle builds, distribution, and WebOSR integration checks. This worker has run only isolated compilation and checks, without launching or installing a game.

## Host API and ownership

Call `CosmeticRenderRuntime.install()` before player renderers are constructed. It registers a `FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel>` through `LivingEntityFeatureRendererRegistrationCallback` for both native player models. The constructor also calls `install()` idempotently.

`renderWear`, the elytra texture hook, and profile-cape replacement use the same world owner lookup: render-state entity ID must identify an `AbstractClientPlayerEntity` that is the local player or has the local session UUID. A remote player's render state never receives the local wardrobe. Previews use independent slim/wide native models and never swap the live player or world.

Include `cosmetic-render.mixins.json` in the mod configuration. Its current client mixins are:

- `PreviewRenderSystemAccessor`: preserve the incoming shader light vectors around preview rendering. The accessor explicitly uses `remap=false` for the unobfuscated `com.mojang.blaze3d.systems.RenderSystem.shaderLightDirections` library field.
- `CloakElytraFeatureMixin`: replace the result of native elytra texture selection for the local owner.
- `CosmeticEquipmentAccessor`: read vanilla's equipment model layers for cape offset and wing suppression.
- `CosmeticCapeFeatureMixin`: suppress the profile cape when a supported local cosmetic cloak replaces it.

Call `settings(CosmeticRenderPolicy.GlobalSettings, boolean renderParticles, String visibility)` when the original settings change. Visibility accepts `EVERYONE`, `SELF_ONLY`, and `FRIENDS`; all three retain local wardrobe ownership. `active(false)` suspends wear and the related cape/elytra hooks while retaining selections. `supportBoundaries()` returns an immutable snapshot of explicit recovery/resource limitations.

## Original model callbacks and image sources

Route the `model` namespace to `modelAction(method, JsonArray positionalArguments)`. Handled void commands return `JsonNull.INSTANCE`; unknown commands return `null`. Add/update/remove retain slot zero as the original encoded JSON-array string. Add accepts only original `PLAYER` and `COSMETIC` types. IDs match `[A-Za-z0-9_-]{1,256}`; at most 256 model elements are retained. Updates apply to existing IDs and preserve partial position fields.

Original fields include `id`, `type`, `group`, `position`, `zoom`, drag/rotation/zoom flags, and `ignoreDisplayZoomOffsets`. PLAYER additionally carries `skin`, `display`, `cosmetics:[{id,metadata}]`, and the original render/emote/item fields; COSMETIC carries `cosmeticId`, `metadata`, and `spin`. Unsupported emote, item, nametag, and hitbox-picking behavior is not fabricated. Highlight/selection state callbacks are acknowledged without inventing hover results.

Set `uiRoot(installedRuntime.resolve("ui"))` for the original `skins/*.png`. SELF uses the live player's already loaded skin, or the local default profile skin without a world. No skin download is initiated here.

On the render thread, flush the current native `DrawContext`, call `renderPreviews(textureSink)`, then iterate WebOSR and draw its surface. Each sink update borrows a read-only direct BGRA buffer in bottom-up row order. Consume/copy/upload it synchronously before returning. The sink uses the original `createImageSourceTextured`, size, update, and bind methods; readiness is delivered through `gameTexture {id,ready}`. Removal must unbind and close the image source. The frozen original UI keeps its `${id}.imgsrc` image and CSS `scaleY(-1)`.

Forward `mouseButton(button, pressed, browserX, browserY)`, `mouseMove(browserX,browserY)`, and `scroll(verticalDelta)` alongside the original browser input. Coordinates are browser pixels. `setHoveredModel` retains the original scalar argument positions, including null hover exit. On browser recreation, call `clearModels()` while the old sink remains alive. Call `close()` on the render thread before destroying the web engine.

### Preview framebuffer and vertex-buffer ownership

Cached Minecraft 1.21.4 bytecode confirms that `RenderLayer.MultiPhaseParameters.Builder` defaults to `RenderPhase.MAIN_TARGET`, whose start action (`method_62272`) calls `MinecraftClient.getFramebuffer().beginWrite(false)`. `VertexConsumerProvider.Immediate.getBuffer` can submit the previous layer as soon as its texture/layer changes. Binding a preview framebuffer before emission, then rebinding only before readback, therefore did not keep geometry in the preview target.

`CosmeticPreviewBuffers` now owns the private immediate provider and every preview layer. Gecko, rigid cloak/wings, cloth, and indexed OBJ adapters select a preview cutout layer only when given this provider; ordinary wear retains its exact vanilla `getEntityCutoutNoCull` layer and incoming provider. Native PLAYER skin rendering explicitly uses the same preview provider's translucent skin layer. The cached `PlayerEntityModel` constructor's layer factory is `getEntityTranslucent`; the preview skin layer preserves that shader, transparency and quad-sorting flag. Both skin and cosmetic layers preserve their native vertex format, QUADS mode, 1536-byte expected buffer size, texture filtering, disabled culling, enabled lightmap/overlay, LEQUAL depth and full write mask.

Every preview layer replaces the main target with its own `RenderPhase.Target`: its start callback binds the owning target's current framebuffer with `beginWrite(false)`, preserving the viewport; its end callback does nothing. This covers skin-to-cosmetic and cosmetic-to-cosmetic intermediate texture flushes as well as final and failure-path flushes. PLAYER loadouts and standalone cards share this provider. Foreign layers are rejected before reaching the immediate provider, and per-frame layer references are cleared after normal or exceptional final submission. Preview layers disable outline participation so vanilla's global outline cache cannot retain a framebuffer callback. No global render phase, ordinary layer, host API, mixin or config is changed.

The cached `BufferRenderer.bind` skips binding when its cached `currentVertexBuffer` matches; `GlStateManager._glBindVertexArray` does not invalidate that cache. `PreviewRenderState` now calls the public `BufferRenderer.resetCurrentVertexBuffer()` at scope entry and immediately before restoring the raw incoming VAO. This cache-only API avoids a stale preview buffer surviving into the next target or caller draw. The existing framebuffer/readback and remaining RenderSystem restoration order is retained. All submission finishes within the preview scope before pixel readback and state close; sink delivery remains after scope restoration. These are source/bytecode-verified paths, not GL or pixel acceptance.

## Native dispatch

| Requested cosmetic | Native path |
| --- | --- |
| 9433 Lunar Purple cloak | Default rigid mesh through `RigidCloak`; `clothCloak=false` remains unchanged. Metadata plus the recovered global selector can choose the portable cloth solver. |
| 7249 Purple Shoes | Recovered Gecko `idle` controller and NONE attachment. |
| 5650 Earmuffs | Recovered Gecko HEAD attachment. Seven animation bones absent from the actual GEO are skipped and reported. |
| 5596 Small Particles | Actual Gecko mesh, GUI versus main controller, SHOULDER attachment. The particle setting does not hide this geometry. |
| 5594 Flame Hands | Actual wide/slim Gecko choice, NONE attachment, native biped pose and original animated texture. The particle setting does not hide this geometry. |

`CosmeticResources` resolves original catalog dependencies and delegates parsing to the portable Gecko and legacy OBJ APIs. Gecko playback caches bounded `GeckoStateMachine.Program` values from `decodeProgram`, selects resources through `program.machine()`, and constructs the portable runtime with the program so ordered multi-clip queues survive native dispatch. This retains 5543 Autumn Leaf's `[afk_start, afk(loop=true)]` queue; its actual animation still has a separate `c.toggle1 = 1` external-write boundary rejected by the portable runtime constructor, so queue adoption is not a claim of live 5543 support. Playback remains bounded per owner/cosmetic/model, starts at the cosmetic's own lifetime origin, shares same-tick samples, and resets on owner clock rollback. `query.partial_ticks` receives elapsed seconds since the prior animation evaluation. Queries use native poses and world owner state; unsupported expression/controller behavior remains explicit. The original portable constructors and native production/injectable APIs are unchanged.

The model worker's `docs/cosmetics/RUNTIME-HANDOFF.md` distinguishes 1,255 products executing with explicit synthetic inputs from the 693 passing the minimal GUI/wide input probe. These counts do not expand native input support. Native playback forwards missing-query exceptions instead of supplying a generic zero, and missing function inputs remain explicit. The actual five selected paths retain their original resources and controllers; no decoder signatures were changed here.

Conditional transforms retain source array order and original condition-enum order. Native biped armor overrides apply only to Gecko NONE attachment. World `SKIN_LAYER` conditions use `SkinNative.player(entity)`, `ModelModules.SKINS.shouldRender`, actual hat pixels/head availability, and native head/hat/skull visibility. Ownerless previews cannot borrow that eligibility. No global `scaleHatWithSkinLayer` behavior is invented.

All 1,379 retained indexed entries resolve through `IndexedDefinitions.readRetained` and its hats-first catalog `indexType` lookup. Native availability now validates the selected OBJ, source bounds and texture instead of requiring absent expanded fields. The catalog-selected texture and mesh remain authoritative, including entry 461's `bandanna` definition with `redbandanna/redbandanna.obj`. Indexes load once; original `v` bounds are parsed as float then widened to double, including unused position records, and retained in a bounded 64-entry cache. Face decoding remains with the portable model decoder; OBJ positions are emitted in model units without division by 16.

`NativeIndexedCosmeticPose` consumes `IndexedPose.plan` under the explicit modern `sourceVersionIndex=8` policy. It selects HAT rendering by the eight recovered category routes and attachment by the portable definition, applies ordered pre-attachment operations, the actual posed native part once, then ordered local operations. Rotation arithmetic honors `Rotate.form()`; normals append the local inverse transpose. The sparse path does not call primary expanded transforms or add primary HAT quarter-turns. Every indexed support snapshot states `SUPPLEMENTAL_SPARSE; main-JAR expanded parity is unestablished`; see `docs/cosmetics/INDEXED-API.md` for that evidence boundary.

Cards and ordinary independent player previews use their actual ownerless/equipment-free context. World rendering can proceed where equipment absence or actual skin-layer ineligibility makes fitting unnecessary. An occupied attachment armor slot requires unresolved source visibility/Apollo/armor-hiding inputs; applicable HELMET/CHESTPLATE/SKIN_LAYER guards, fast render and the distinct global helmet-scale setting remain explicit nullable caller inputs. If a required input is missing the draw reports `Indexed SUPPLEMENTAL_SPARSE requires native ...` and is gated. No bridge guard or global setting is guessed, and `scaleHatWithSkinLayer` is not repurposed as helmet scaling. Emote-bone selection remains unsupported.

### Rigid cloak and wings

`NativeRigidMesh` consumes `RigidMesh` and ordered `RigidTransform` operations. It divides mesh pixel positions by 16 exactly once at emission, preserves the original UVs/quads, and applies model-part rotation with one `rotationZYX(roll,yaw,pitch)` quaternion. It does not reimplement geometry or wing animation.

9433 uses the selected 704×544 cell to choose `COMPACT_22_17`. Wear applies the portable `equipmentOffset` for an actual HUMANOID equipment layer, the posed body transform, and `modernAttachment` with native state channels `field_53536`, `field_53537`, and `field_53538`, once each. A WINGS equipment layer suppresses the back cloak. Cloth and rigid geometry use separate dispatch paths.

Standalone rigid cards retain their existing cloak camera and unposed local mesh. The supplemental bridge's context-preview helper explicitly resets its part's pivot/rotation to zero and scale to one before drawing (`decompiled/modern/.../OROIHROHIRIOOOCCICOOOICHRCOCHI.java`, lines 112–145). No worn body/cape-motion or cloth offset is added to this card path. Player previews use their independent posed player body.

Wings consume all four entries from `RigidWings.parts(System.currentTimeMillis(), WORN_SCALE)`, starting each part from the same caller stack and applying its full transform once. The portable visible-crouch attachment is used. Replay-clock integration and emote `low_body` attachment remain unsupported; no emote matrix is guessed.

The rigid API's concrete geometry/math authority is the supplemental installed bridge plus delegated Minecraft 1.21.4 behavior. The main original JAR supplies interfaces, selectors, and attachment-layer evidence; unidentified main-JAR concrete parity is not claimed. See `docs/cosmetics/RIGID-API.md` for source hashes and the separate 4,378 API/resource and 108,763 original-bytecode assertions.

### Cloak on native elytra

The selected local exact `cloak` category, slot zero, uses `CloakElytraPolicy` and `CloakElytraConverter`. The `showCloakOnElytra` global setting and original shader-cloak exclusion gate conversion. Pending or failed conversion preserves the incoming texture. Vanilla still decides equipment presence, wing pose, geometry, UVs, and glint.

One lazy CPU worker converts at most one cloak at a time. The retained converted atlas has one shared portable animation clock updated at 50 ms cadence. Selected frames use the ordinary GPU upload budget. For 9433 the original source is 704×5440, ten 704×544 cells at four ticks each; conversion yields ten 704×352 elytra frames. The portable converter owner independently compared all 2,478,080 output pixels against an AWT reconstruction. The native hook itself has no GL/runtime evidence yet.

The elytra convenience decoder currently rejects custom nonempty frame lists, interpolation, and horizontal input atlases. These failures keep the incoming texture and report a boundary. Ordinary cosmetic texture playback supports those source layouts independently.

### Declared morph particles

`CosmeticParticleResources` reads only the hash-verified original `cosmetic_morphs.json` and `particles/configuration.json`. It resolves ten cosmetic IDs to eight schemes and 49 declared attachments, all on `body` with 60-tick cycles. It retains source order, exact start-inclusive/end-exclusive activation intervals, target/fade restrictions, and translation/X/Y/Z rotation/axis scale. The native biped adapter applies the actual posed body, `(0,.375,0)`, and `(-1,-1,1)` before those morph-local transforms. Cached declarations and schemes are bounded at 128 and 64 entries respectively; loading them creates no emitter or GPU resource.

`NativeParticleMesh` consumes immutable portable frames, preserves Y/X/Z billboard operation order and explicit rotation flags, subtracts camera position before float conversion, applies entity scale to corners, and forwards original texture/material, UV order, RGBA, and native packed light. It neither constructs GPU layers nor calls stateful `frame()` for inspection. These adapters are source-checked preparation; live morph emission remains gated. None of 9433, 7249, 5650, 5596, or 5594 has a morph-index declaration. The 5596/5594 Gecko meshes remain independent of the emitter toggle.

The remaining portable lifecycle need is an explicit first-attachment/history operation. `fabric-mod/build/particle-source/Source5.txt` lines 201–231 relocate nonlocal particles' current position, previous position, and origin on first attachment; preserve particles with both local-position/local-rotation flags; initialize previous emitter position; and update previous emitter matrix/position once per emitter age before assigning the current attachment. `ParticleRuntime.owner(...)` currently replaces only owner metadata, and immutable `states()` cannot implement that mutation. Native code must not replace or reseed the runtime to imitate relocation. The caller must also supply separate actual 20 Hz tick/post phases and render/consume/post phases, exact camera/GUI context, light and material/texture state.

Portable collision now supports all 79 imported schemes in `WORLD`, with `WorldQuery` required by 15 and optional for 64. The native world/box adapter is still pending. It must supply actual world reference identities, native destination loading, and the complete ordered native collision-shape decomposition; no empty-world fallback or new box cap is permitted. The original same-object emitter-world/client-world early return is preserved by the portable runtime. See `fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/PARTICLE-API.md` for that exact contract; collision recovery is no longer the portable blocker.

## Texture and allocation limits

Ordinary textures preserve `.mcmeta` cell width/height, row-major physical frame indices, explicit sequence/durations, interpolation, and the sequence's first frame when product animation is disabled. Each selected cell uploads at its source texel dimensions. RGB interpolation retains current-frame alpha. No ordinary texture is scaled to fit an arbitrary atlas-size ceiling. Separate cell uploads keep pending native batches bound to their correct frame.

Availability validates Gecko models/animation and texture metadata before preview target allocation. Original 5381 Scratch Wings (Face), an 80×160 atlas declaring 64×64 cells, is explicitly unavailable because its source metadata does not divide the atlas.

| Resource | Bound |
| --- | --- |
| Preview image axes / aggregate area | 2048 per axis / 8,388,608 pixels across targets; 30 Hz per image |
| Model elements | 256 |
| Ordinary decoded native atlases | 128 MiB; inactive atlases expire after 60 seconds |
| Uploaded ordinary and converted frames | Shared 128 MiB; hardware texture-size limit also applies |
| Converted elytra atlas / estimated conversion working set | 128 MiB retained / 256 MiB work; one conversion at a time |
| Resource caches | 128 resolutions, 64 GEO, 64 OBJ, 64 indexed bounds, 64 animation resources, 64 texture metadata records; two legacy indexes |
| Native owner state | 128 state machines, 512 Gecko playbacks, 256 cloth solvers |
| Support snapshots | 128 cosmetic IDs with bounded message aggregation |

GPU eviction avoids textures touched in the preceding second so ordinary pending native batches keep their resources. Unequipping clears that owner's playback/cloth state, including empty PLAYER loadouts and changed single-cosmetic cards; removing a preview clears its own state and closes its target. Shutdown closes retained textures/atlases and conversion work. Preview rendering scopes framebuffer bindings, viewport/scissor (including a disabled incoming scissor rectangle), projection/model-view, shader/fog/color/lights, texture state, depth/blend/cull/masks, buffer bindings, and pixel pack/unpack state. Wear uploads separately scope unpack PBO/row state and the active texture binding. These are implemented restoration paths, not a claim of executed GL acceptance.

`CosmeticCleanup` attempts every independent release and retains the first failure with later failures suppressed. A failed first sink upload removes its potentially created image source even before readiness. Clear/shutdown continue through all models, target deletion, readback memory, skin textures, geometry and conversion cleanup after an individual release failure; runtime close becomes idempotent before cleanup begins. Resize detaches old framebuffer/readback references before their independent releases. Source review also confirmed cached Minecraft 1.21.4's elytra texture method, cape render descriptor, equipment-loader field, framebuffer read/write binding, and texture close/destroy ownership; actual mixin application and GL execution remain untested.

## Verification and remaining boundaries

Latest worker verification uses isolated `javac --release 21 -proc:none` against cached mapped dependencies and the portable APIs. It does not invoke Gradle, the game entry point, registry bootstrap, or a GL context.

### Candidate-build freeze receipt

Root granted limited exceptions for the contained supplemental indexed dispatch, additive Gecko queue-program adoption, and the two subsequently proven preview blockers (main-framebuffer target rebinding and stale `BufferRenderer` cache after raw VAO restoration). These changes stay inside this native render package; portable main sources, mixins/config, host APIs and defaults are preserved. Root owns the next serialized build and graphical acceptance. Live particle integration remains gated.

All exceptions are complete. Native production and check Java, all mixins/config and resources are frozen again after fresh isolated compilation and the checks below. The preview fix changes only `CosmeticPreviewBuffers` (new), `CosmeticPreviewTarget`, `PreviewRenderState`, and the layer-selection calls in `NativeCosmeticMesh`, `NativeRigidMesh`, `NativeObjMesh`, and `NativeClothMesh`. No mixin/config was required: a private `RenderPhase` subclass can access the verified protected phase constants and public Target/builder APIs. This worker will make no further Java, mixin/config or resource mutations until root releases the freeze. No Gradle invocation, game launch or process termination occurred.

The old saved `javac.args` predates the portable `ParticleMatrices` and `MolangFunctions` helpers. The current isolated check uses temporary `cosmetic-render-source-check/preview-fix-javac.args`, derived from `indexed-javac.args` with the new provider explicitly added. It includes those portable helpers, all four indexed implementation sources and main/client source discovery, and writes fresh classes under `cosmetic-render-source-check/preview-fix-candidate`. All three native check entry points ran with this fresh output first on their classpaths. Compilation still uses cached mapped dependencies and existing unrelated host/module classes; root's clean integrated/remapped candidate remains separate acceptance.

The separate temporary `preview-fix-source-check.py` inspects fresh compiled production bytecode against cached MC bytecode without loading Minecraft classes. Its 47 assertions cover preview-only routing across all four mesh adapters and native skin/loadouts, foreign-layer rejection before eager submission, normal/failure flush scope, per-target callback binding, exact native cutout/translucent phase settings and skin sorting, and entry/close cache invalidation. It also distinguishes the known-bad pre-fix target/state class artifacts. Supporting receipts are `preview-fix-bytecode.txt`, `preview-mc-player-verbose.txt`, `audit-final.txt`, `audit-draw.txt`, `audit-detail.txt`, and `audit-phase-verbose.txt` in the same temporary directory. These static checks execute no fake GL and make no framebuffer/pixel acceptance claim.

Read-only API comparison confirms that native mesh preparation still matches the current eleven-field `ParticleRuntime.Quad`. Native production code neither constructs an `Owner` nor calls the pending attachment operation. There is no partially installed tick/render hook or native `WorldQuery` implementation: declaration diagnostics and preparation remain the whole particle integration. First-attachment/history is still owned by the portable particle worker, and adding that operation is not a current native compile dependency. This comparison is not a new compilation or runtime acceptance receipt.

| Check | Passing assertions |
| --- | ---: |
| `CosmeticResourceCheck` | 4,184 |
| `NativeCosmeticGeometryCheck` | 5,966 |
| `WebModelElementCheck` (fresh run against preview-fix output) | 24 |
| `PreviewFixSourceCheck` (compiled adapter/cached API assertions; temporary script) | 47 |

Geometry checks cover the five requested resources, default rigid dispatch, global cloth fallback, recovered rigid wings, native model-part matrix/normal operation order including negative scale, emitted pixel-to-unit bounds, UVs, finite normals, controller lifetime/reset behavior and missing-query propagation, transform conditions, immutable boundaries, elytra memory reservation, and 5381's preallocation rejection. Indexed adapter checks exercise the catalog mesh alias, sparse card rotation without a primary HAT turn, actual native attachment once, modern height sign, skin fit, nonuniform normal matrices, unchanged OBJ model units, and explicit missing visibility/armor/skin guards. Resource checks resolve portable sparse definitions and attachment ownership for all 1,379 retained entries. Gecko target checks use the program constructor; 5543 retains the actual two-clip queue and the separate external-write error. Additional checks resolve the ten actual morph IDs/49 attachments, original activation intervals and posed biped attachment, billboard flags/camera subtraction/scale/UV/material/packed-light handoff, and cleanup failure aggregation. Model-element checks cover payload copies/partial updates, input, dimensions, zoom, and the exact image-source ID contract. Root registers these three entry points in `fabric-mod/tools/native-gui-delivery/adapter-checks.init.gradle` under `deliveryAdapterChecks`; this worker has not run that shared task.

Root's `fabric-mod/build/cosmetic-atlas-check/result.json` records 105,983 production-parser checks over 6,493 PNG dimension records and 2,394 hash-verified metadata files: 6,492 valid layouts, 493 full atlases above 4096 pixels, zero cells above 4096, maximum cell 2048×3264. The sole rejection is original 5381 as described above. This establishes corpus frame-metadata behavior, without GPU or rendering acceptance.

Remaining integration boundaries are main-JAR expanded indexed parity and required native armor/skin guards, original shader-cloak programs, hitbox picking, first-person/emote/item/nametag behavior, BOBJ player/prop drawing and higher-level emote policy, and separate morph-particle attachments. The portable BOBJ and particle APIs are available; native selection, attachment transforms, and phase scheduling must use recovered declarations and source contexts. The particle toggle continues to leave Gecko geometry intact. `query.minecraft_version=1.214` still needs source-version interpretation; the sparse indexed branch's explicit version policy is independent. Native execution, mixin runtime application, GL state restoration, actual attachment alignment, transparency, preview framing, and visual equivalence remain unverified by this worker.
