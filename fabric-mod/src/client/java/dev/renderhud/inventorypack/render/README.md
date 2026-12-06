# Native portable renderer boundary

This package targets Minecraft 1.21.4, Yarn `1.21.4+build.8`, Java 21. Its sources
adapt native draw calls; the accepted portable renderers retain their own layout,
placement, clipping intersections, animation and traversal order. It does not
replace any existing `dev.renderhud.client` HUD module.

## Public integration surface

- `PortableDrawContext(MinecraftClient, DrawContext)` or
  `PortableDrawContext(DrawContext)` is public, extensible, and implements
  `dev.lunarmodules.api.HudCanvas`. This is the shared base requested by the root
  HUD worker (its name is **PortableDrawContext**, not MinecraftHudCanvas).
  Construct it on the render thread for one draw scope and close it. Inherited
  `push(x,y,scale)` scales before translating, as required by the portable API.
  It preserves fractional fill/text/texture coordinates, four-corner gradients,
  native text end positions, arbitrary colored/textured quads, item model and
  overlay draws, source shape meshes, dynamic textures and native/raw clipping.
- `MinecraftInventoryCanvas(MinecraftClient, DrawContext)` implements both
  `InventoryHud.Canvas` and `InventoryMod.Canvas`. Pass it to portable HUD,
  container locking/binding and hotbar locking painters. The caller supplies
  their native context, physical input and color observations. It forwards every
  background vertex/UV/tint from `InventoryHud.TextureQuad` unchanged.
- `MinecraftSearchBackend(MinecraftClient, DrawContext)` implements
  `SearchCanvas.Backend`. `canvas(sourceVersion)` selects `LEGACY_BUFFER` through
  ordinal 29 and `NATIVE_GUI` from 30, following the portable source dispatch.
  Minecraft 1.21.4 is recovered ordinal 28, so it retains the source legacy fill
  batching, depth and framebuffer scissors while drawing through modern native
  RenderLayers. `canvas(primitive, sourceVersion)` exposes an explicit route. Supply
  that canvas to the existing portable `InventorySearch.render` /
  `SearchContext.start/end`; do not replace them with a new text-field layout.
  Flush the portable canvas before closing the backend, because portable legacy
  fill buffers belong to `SearchCanvas`, not DrawContext.
- `NativeItemStack.nativeStack()` is the borrowed native item contract. The same
  portable wrapper used by the inventory context and search drag adapters must
  implement it. `NativeItemStack.unwrap(Object)` also accepts a bare ItemStack,
  treats null as empty and reports unsupported wrappers instead of silently
  rendering an unrelated placeholder. The renderer never mutates this stack.
- `PortableTextures.resolve(String)` maps `assets/lunar/...`, `lunar:...`,
  `assets/conversion/...` and native `textures/...` paths to their actual resource
  identifiers. Asset files remain owned by the import worker.
- `InventoryPackHud.render(DrawContext, RenderTickCounter)` gets the shared
  `InventoryPackRuntime.instance().inventory()` and native
  `InventoryMinecraftContext.capture(client)`, then calls portable
  `inventory.hud.render`. Optional `install()` registers its Fabric HUD callback
  exactly once; runtime should use install **or** register render directly.
  Its explicit `render(client, draw, inventory, frame, preview)` overload accepts
  a caller-controlled gate and preview state for editors/evidence.

## Settings and Pack reuse

The settings and Pack workers can delegate their native canvas primitives to
`PortableDrawContext` or subclass it. Source layout remains in Inventory controls
and PackSettingsScreen. `rounded` uses the already recovered
`LunarShapeGeometry.fillQuads`: the supplied fill corner argument is a diameter,
halved by that source helper. `roundedOutline` uses its separate outward
one-unit outline radius semantics. Both use original mesh triangles padded into
quads, not whole-pixel scanline rectangles. `textureRegion` uses normalized UV
endpoints; the full-image `texture` helper does not
need PNG dimensions. Settings ports with pixel UV inputs must divide them by the
source texture dimensions first.

`textWidth(text, fontScale)`, `fontHeight(fontScale)` and
`text(text,x,y,argb,shadow,fontScale)` expose a consistent scaled native face.
Each settings host owns its source font-alias mapping. No source font alias is
silently mapped to an invented custom Minecraft font by this package.
`uploadTexture` takes **ARGB** pixels. The portable color picker already swaps
red/blue at source version >=7 for its original raw pixel backend; callers using
that path must reverse that swap before this ARGB upload method (or use an
explicit ABGR upload adapter). This is separate from the asset path mapper.

## Accuracy limits and native assumptions

- Text uses the active Minecraft TextRenderer and resource-pack font. Glyph
  metrics, kerning, glyph atlases, baseline, formatting, Unicode fallback,
  shadow and alpha behavior differ from the original Lunar fonts. Source
  measurement/layout code receives actual native measurements; that is not a
  pixel-parity claim. Fully transparent text is skipped because vanilla can
  otherwise promote very small alpha to opaque; other small alpha values retain
  vanilla behavior. The original text renderer and its font atlas are not
  recovered by this bridge.
- Native GUI RenderLayers own shader, blend, cull and depth state. Original
  symbolic state operations become flush boundaries. DrawContext owns modern
  model lighting, effects/glint, stack count, durability and cooldown overlays.
  Exact old fixed-function GL transitions, item model appearance and antialiasing
  are not reproduced. Item overlays are requested by the portable HUD's effects
  flag; search item helpers retain their own count/durability policy.
- Native GUI clips are transformed by DrawContext exactly once. Legacy source
  scissor rectangles use framebuffer coordinates with a bottom-left origin and
  already contain source scale/intersection arithmetic. Native API rejects
  negative extents, so an empty/negative intersection rasterizes as zero area.
  The legacy source scaled-height rounding is retained, including any difference
  from the physical framebuffer edge. Incoming framebuffer scissors are seeded
  into a legacy SearchCanvas's portable parent stack. Close restores native
  stack entries and the actual incoming GPU clip without touching other callers'
  DrawContext entries. `suspendClip/restoreClip` use framebuffer snapshots and do
  not alter the DrawContext logical clip stack.
- `sourcePanelMask` records the exact source bounds and flags and exposes an
  injectable `PanelMaskConsumer`. Its original C_04833 native consumer is absent
  from the accepted source, so the default callback deliberately has no raster
  side effect. It must not be described as reconstructed stencil behavior.
- Default HUD gating observes native debug visibility and `hudHidden`. Original
  F3-display, shift-tab, rewind and overlay-manager observations are absent from
  this host; the explicit frame overload is where a future host provides them.
  Native context capture must return `InventoryMod.Context`. The inventory hook
  worker owns C04508 tick events / item-array refresh and slot/hotbar placement;
  the painter does not synthesize extra tick events or rearrange inventory slots.
- Tooltip drawing uses native tooltip positioning/background/font, and the
  modern deferred route executes only at `renderDeferred`. Native tooltip
  placement may further clamp the coordinates supplied by the portable helpers.

No Gradle or game launch is performed by this worker. Coordinator validation is
required for final sibling integration and native screenshots; command/compile
success alone cannot establish original runtime or pixel equivalence.
