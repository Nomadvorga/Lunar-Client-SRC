# Pack Organizer native integration

Entry APIs:

- `new FabricPackOrganizerScreen(Screen parent)` opens a native page backed by
  `InventoryPackRuntime.instance().packs()` and its accepted `PackSettingsScreen`.
  The normal native entry explicitly selects the `false` click-sound branch.
- `FabricPackOrganizerScreen(Screen parent, boolean originalClickSoundTrait)`
  accepts an established version-trait observation without inversion. `true`
  plays `minecraft:gui.button.press`; `false` plays `minecraft:ui.button.click`.
  A vanilla 1.21.4 resource set does not define the legacy event; the true branch
  is retained for a host/resource pack that supplies it, rather than aliased.
- `FabricPackOrganizerScreen.install()` (or
  `VanillaPackOrganizerAdapter.install()`) enables the vanilla bridge. Call after
  creating the runtime; repeated calls are harmless.
- `VanillaPackOrganizerAdapter.open(Screen parent)` opens Minecraft's actual
  resource-pack screen. Its applier uses `GameOptions.refreshResourcePacks` and
  returns to the supplied parent, matching vanilla OptionsScreen's contract.
- `portableScreen()`, `organizer()`, `clipStack()` and `scrollOffset()` expose
  native evidence/integration observations. The portable host is available after
  native `init`. The clip stack, scroll offset and click-sound throttle are shared
  across the enclosing native UI lifetime, including page resize/reopen.

Coordinator wiring outside this worker's ownership:

1. Call the install hook from the client initializer after the runtime exists.
2. Register `inventorypack.pack.mixins.json` as a client mixin config in
   `fabric.mod.json`. It uses the existing `renderhud.refmap.json`.
3. Link the unified settings page to `new FabricPackOrganizerScreen(parent)`.
4. Supply the registered/initialized accepted Pack owner through the runtime.
   Pack name/description/option translations remain the runtime owner's label
   contract; the adapter does not replace owner metadata or its translation
   supplier.

`PackScreenMixin` targets cached Yarn **1.21.4+build.8** signatures:

- `PackScreen(ResourcePackManager, Consumer<ResourcePackManager>, Path, Text)`:
  manager identity limits integration to client resource packs, excluding the
  same vanilla screen's datapack use.
- `init()V`: adds a small `PO` settings button with a tooltip.
- `refreshWidgetPositions()V`: repositions that button after native resizing.
- `updatePackLists()V`: modifies argument 1 at invocation ordinal 1 of
  `updatePackList(PackListWidget, Stream)V`. Bytecode has selected packs at
  ordinal 0 and available packs at ordinal 1.
- `tick()V`: refreshes the displayed lists when effective module options change,
  including after returning from settings or when an override changes.

The **new vanilla integration policy** filters incompatible available packs only
when effective Pack enablement is true and effective `showIncompatible` is false.
It preserves stream encounter order and pack identity, leaves selected packs
visible, and delegates selection, ordering, compatibility prompts and application
to vanilla. It does not sort packs or mutate `ResourcePackOrganizer`'s source
lists. This policy is deliberately separate from the accepted source owner. The
actual original pack-list/version consumer remains unestablished, and the
portable `renderNativePackScreen()` unsupported boundary remains intact.

The accepted host owns option layout, animation, reset/search policy, scrolling
and clip arithmetic. `PackNativeCanvas` uses the render worker's
`PortableDrawContext` for recovered shape meshes, textures, text-selection layer,
matrix lifetime and restoration of the incoming framebuffer clip. Clip queries,
suspension and restore use the exact `PackClipStack` injected into the portable
host. The framebuffer-height remainder is accounted for when vanilla rounds up
its logical GUI height. Native glyph metrics, font sizes and the two host-icon
projections are new native raster choices; original visual equivalence is not
claimed. GUI coordinates explicitly use vanilla scaling (`SettingScale.Mode.ALL`)
instead of inferring an original global UI-scale preference. The canvas selects
the portable batch-flush capability branch (`version() >= 29`); this capability
selection is not evidence of an original Minecraft/version ordinal mapping.

GLFW input is translated into the portable host's keyboard, clipboard, physical
mouse and modifier primitives. Wheel detents become 120 portable units and retain
fractional trackpad residuals. Printable characters are forwarded only from
`charTyped`; key events forward navigation and editing shortcuts separately.
Native mouse release calls the portable release path, then retains text focus
until an outside click or Escape. This focus accommodation makes the accepted
search usable under GLFW's separate press/release/character events. Ctrl+F also
focuses and selects search. Raw option changes request persistence through
`InventoryPackRuntime.requestSave()`; effective values drive the vanilla adapter.
Reset restores accepted options and leaves the separate enabled preference to
its own button, following the portable host's reset route.

Worker validation on 2026-12-06:

- `javac --release 21 -proc:none` compiled all six production Java files against
  the accepted portable export JAR, cached named Minecraft/Yarn build 8 jars,
  pinned Minecraft 1.21.4 library versions, and the actual shared renderer sources.
  The separately owned runtime was represented by a temporary contract stand-in.
- Seventeen isolated adapter checks passed: inactive/install behavior, all four
  enable/show combinations, effective overrides versus raw preferences, source
  identity/order retention, empty input and all-incompatible input. The checks
  use actual vanilla pack-interface/compatibility types without client launch.
- Mixin target signatures and the two list invocation ordinals were inspected
  with `javap -p -c` against the cached named client JAR.
- No Gradle task, client process, original-client code, commit or push was run.

Temporary validation sources/script/output are under
`C:/Users/PC/AppData/Local/Temp/opencode/pack-worker5-validation/`.
Full project compilation, mixin annotation processing/application, screen input
and GPU/sound/resource behavior need the coordinator's integration build and
client scenarios. These checks do not establish original runtime or pixel parity.
