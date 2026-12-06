# Inventory native boundary (worker 4)

Startup: call `InventoryHooks.install()` after the root initializes Inventory and
loads its configuration. `InventoryPackClient` already does this. Root has also
registered `inventorypack.client.mixins.json` in `fabric.mod.json`. This worker
does not own either root file. All native code targets Yarn 1.21.4+build.8 / Java 21.

The portable version is `InventoryPackEnvironment.MINECRAFT_1_21_4` (28), recovered
by the runtime worker from genesis versions.conf. No guessed modern sentinel is
used. `InventoryMinecraftContext.capture(MinecraftClient)` supplies raw native
observations. Main inventory is exactly main[0..35]. Handler list order and
`Slot.id` are preserved; the portable implementation owns reversed logical-slot
mapping and the offhand sentinel 999. Search grid clicks and QUICK_CRAFT stages
use handler slot IDs, including the adapter's `index()`; `inventoryIndex()` is the
separate backing-inventory index.

`InventoryItemStack` borrows the original stack, caches weak wrappers and compares
native object identity. Only explicit drag preview copies duplicate stacks.
Modern immutable components supply tag equality; native LORE and CUSTOM_DATA
supply raw item-feature reads. Native rendering uses the shared `NativeItemStack`,
`MinecraftInventoryCanvas` and `MinecraftSearchBackend` contracts.

## Hooks and exact target descriptors

| Owner | Target | Stage / purpose |
| --- | --- | --- |
| Keyboard | `onKey(JIIII)V` | HEAD, C04452 on PRESS/RELEASE; C04434; native editor receives repeats |
| Keyboard | `onChar(JII)V` | HEAD, text input, consumed only when portable focus captures it |
| Mouse | `onMouseButton(JIII)V` | HEAD, C04449 and portable overlay press/release capture |
| Mouse | `lockCursor()V`, `unlockCursor()V` | HEAD remembers location; redirect each `InputUtil.setCursorParameters(JIDD)V`, retaining vanilla mode changes and the shared portable cursor timeout |
| HandledScreen | `onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V` | Redirect existing `ClientPlayerInteractionManager.clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V`; publish mutable C04411, then call vanilla once unless cancelled |
| HandledScreen | `drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;)V` | Before its sole `MatrixStack.pop()V`, after stack/decorations; publish C04416, overlay in slot pose |
| HandledScreen | `render(Lnet/minecraft/client/gui/DrawContext;IIF)V` | RETURN, C04424 lock/binding paint and accepted InventorySearch overlay |
| HandledScreen | `removed()V` | HEAD, cancellation only for an explicitly scoped live-handler search transfer; RETURN publishes C04410 for genuine removal |
| ClientPlayerEntity | `dropSelectedItem(Z)Z` | HEAD, C04532 cancellation before split/removal or packet send |
| InGameHud | `renderHotbar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V` | RETURN, C04485 after vanilla's HUD/spectator visibility gates |

Accessors: HandledScreen `x:I`, `y:I`, `focusedSlot:Slot` (read/write).
Invokers: `getSlotAt(DD)Lnet/minecraft/screen/slot/Slot;` and the exact four-argument
`onMouseClick` above. TextFieldWidget accessors: `firstCharacterIndex:I`
(read/write), `selectionEnd:I` (read). Mouse shadows: `x:D`, `y:D`.

Fabric END_CLIENT_TICK publishes C04508 and refreshes native search eligibility.
Fabric ScreenEvents.AFTER_INIT adds a native Search button to noncreative handled
screens; search is visible only when enabled by portable settings. Root already
owns join/disconnect/brand lifecycle events; hooks retain its key dispatcher host.
Lock priority 100 precedes binding priority 99; binding can clear cancellation.
There is no second lock check after dispatch. THROW, SWAP and QUICK_CRAFT all pass
through the existing click boundary. Selected-item dropping uses a separate hook
before inventory mutation, never a post-split `PlayerEntity.dropItem` hook.

## Search interaction and lifecycle

The overlay uses `InventorySearch.render`, keyed SearchContext queues and a
vanilla TextFieldWidget editing primitive. Text editing supports selection,
clipboard operations, navigation and repeats. Native search overlay mouse capture
starts after two rendered frames because SearchContext needs previous regions.

The Search button opens `InventorySearchScreen`. A scoped parent removal guard
keeps the actual handler and its cursor stack alive. Back restores the parent;
unrelated removal calls the parent's normal cleanup. The parent continues ticking
and server close uses vanilla's normal closeScreen path. Live handler identity is
checked before any native click. The replacement paints portable SearchWidgets,
SearchGrid, SearchItems and SearchDrag. Container view keeps all handler slots in
native order and dims nonmatches; catalogue view filters with the accepted
`InventorySearch.matches` function. Native focus/narration shells add Tab/Shift-Tab
navigation, arrows/Home/End/PageUp/PageDown, Enter/Shift-Enter activation and
Escape. Enter/Escape release text focus; a subsequent Escape returns to the parent.
These accessibility/navigation shells are new integration UI.

## Explicit accuracy boundaries and coordinator validation

`InventoryMinecraftContext.observations(Observations)` is the external provider
boundary for Skyblock, storage overlay, protected-drop context and Rewind. Defaults
are false/null. No guessed server-name or scoreboard policy is supplied.

`InventorySearchData.catalogue(Supplier<Catalogue>)` can install a recovered item
provider. Its current fallback enumerates Minecraft registry default stacks and
labels that source in the screen. It is a reference catalogue, does not grant
items, and excludes creative-tab variants, server items and custom components.
The original complete search-screen/catalogue provider is not recovered; this is
not a claim of original result-layout or catalogue equivalence. Native key bridge
predicate meanings are adapted as key-versus-character and Enter/Escape phases;
their absent original bodies remain an accuracy boundary. Search feature services
(rarity/protected-item configuration) remain disabled unless explicitly connected.
Portable hotbar offhand decoration still uses the accepted fixed-left geometry;
left-handed vanilla layouts require an independently authorized policy decision.

Validation performed: read accepted portable source and original event/slot
authority, inspected cached mapped Minecraft/Fabric classes with `javap -p -s -c`,
checked exact method descriptors/call sites, accessors and immutable component API,
and checked mixin configuration/source correspondence. No Gradle, compilation,
tests or client execution was performed by this worker. Root must run compilation
and Mixin AP/application, then native smoke for lock toggle, binding release,
QUICK_MOVE-to-SWAP cancellation reset, Q/Ctrl-Q/drop/number/offhand actions, drag
release, overlay scaling, text editing, narration/navigation, search handoff with
nonempty cursor, server close/disconnect and cursor timeout. Custom modded handler
restrictions and subclasses overriding removed/onMouseClick need native coverage.
