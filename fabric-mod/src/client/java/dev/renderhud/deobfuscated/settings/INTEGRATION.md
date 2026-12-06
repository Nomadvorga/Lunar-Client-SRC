# Native settings integration

The ordinary in-game path is Right Shift -> MODS -> a module's OPTIONS, or the
ALL MODULE SETTINGS button in the lower left sidebar. The catalog also opens
from the Inventory / Pack entry screen. It needs no browser process.

## Public routes

- `RenderHudClient.openModuleSettings(String id, Screen parent)` preserves the
  caller as the return screen. Routing order is explicit Inventory/Pack screens,
  a live `PortableModuleRegistry` bridge, then an existing native module page.
- `RenderHudClient.openModuleSettings(String id)` uses the current screen as
  parent. `openSettingsCatalog(Screen parent)` opens the searchable module list.
- `InventoryPackSettingsScreen(Screen parent)` is the constructor expected by
  `InventoryPackRuntime.openSettings(Screen parent)`. The runtime already calls
  this exact constructor; no runtime-file edit is needed.
- `NativeInventorySettingsScreen(Screen parent[, String childId])` exposes the
  accepted portable panel; child IDs are `SLOT_LOCKING`, `SLOT_BINDING`,
  `INVENTORY_HUD`, and `INVENTORY_SEARCH`.
- `PortableModuleSettingsScreen(Screen parent, ModuleBridge bridge)` edits only
  the registered bridge's exposed `PortableSettings.options()` field paths.

## Live registration and saves

`DeobfuscatedSettingsCatalog.install()` is called from `RenderHudClient` startup.
It registers six Inventory/Pack routes without reading their runtime until a
menu is used. `bridgeIds()` reads `PortableModuleRegistry.instance().entries()`
live, adds real registered cards using `LocalModuleRegistry.registerExtra`, and
avoids duplicating cards already described by the existing registry. The Mods
screen passes the union of its existing implemented set, these six routes, and
live bridge IDs to `ModBrowserLayout`. Later adapter registrations therefore need
no additional static allow-list or screen change.

Existing native pages remain behind the `RenderHudClient` routing facade;
package-private `SimpleModules` methods are called only from their own package.
Registered bridges take precedence over a legacy route with the same ID, so
the card toggle and settings operate on the same state.

Every bridge toggle calls `bridge.enabled(value)` and
`PortableModuleRegistry.instance().save(bridge)`. Boolean and enum field edits
apply immediately. Numeric/string edits stay in drafts until Apply, Enter,
Save changes, or Done/Escape. Drafts survive scrolling, filtering and resize.
`PortableSettings.change` validates field types. A failed multi-field conversion
restores the previous serialized field state through `bridge.load`, preserving
the constructed nested objects. Successful changes save through the registry,
which owns `changed()` and atomic persistence. Save failures remain visible and
can be retried with Save changes. Discard edits clears uncommitted text drafts.

## Bridge action API for module owners

`ModuleBridge` now exposes `record Action(String label, Runnable run)` and
`default List<Action> actions()`. Return real module-owned callbacks, for example
the root HUD adapter's native ItemCounter selector or Stopwatch children screen.
The generic settings editor displays exactly those labels as buttons ahead of
the fields. Actions participate in the same search and scrolling as fields;
there is no static action allow-list or synthetic source-only action.

The editor validates/applies pending text and saves through the registry before
running an action. Invalid edits or a save failure keep the editor open with the
error. The callback runs through `MinecraftClient.execute` on the client thread,
with this editor still the current screen so it can be captured as the child
screen's parent. Each callback owns persistence of its action's mutations and
the return navigation for screens it opens. On
return, the editor rereads both `actions()` and `PortableSettings.options()`;
an action that remains on the editor triggers an immediate rebuild. Search and
scroll position survive the trip. Callback failures appear in the editor footer.
This API also supports actual communication and navigation module controls.

Inventory settings call `InventoryPackRuntime.requestSave()` after portable
mutations, including slider/color changes during painting, and when closing.
The runtime owns debounce and disk writes. The portable saved-color palette is
stored atomically in `config/renderhud-inventory-palette.json` because it is UI
state rather than an Inventory option. Pack settings use worker5's
`FabricPackOrganizerScreen` without duplicating its controls or policies.

## Source rows and limits

Only registered bridges and existing implemented native pages get active
settings actions. `SourceStatusSnapshot` supplies disabled fallback rows for
the authority catalog's 92 IDs, with the nine qualified/partial/unresolved
exceptions retained. This snapshot cannot register a card, toggle or route.
An optional `/assets/renderhud/deobfuscated/accepted-modules.json` resource can
update the displayed status; it accepts either the full authority catalog or
`{"modules":[{"id","name","status","detail"}]}`. Registration remains live
and independent of this metadata.

The generic editor presents public scalar fields and enum choices exactly as
the field adapter exposes them. It does not infer undocumented numeric ranges,
add gameplay behavior, replace final objects, or claim original GUI parity.
Inventory uses the accepted layout/control classes with native drawing and
the inventory hook owner's key mapping. Its font primitive uses Minecraft's
Unicode text renderer, so original font and pixel parity remain unverified.

## Coordinator validation

No Gradle, compiler or game process was run by this worker. Source signatures
were compared with imported portable classes and cached Yarn 1.21.4 bytecode.
The coordinator should compile and exercise these game scenarios:

1. Right Shift -> MODS: Inventory, Pack, children, and every registered bridge
   appear; a catalog-only source has no active toggle or settings action.
2. Open a newly registered bridge through its card and the all-module list;
   toggle, cycle enums both ways, edit nested numeric/string fields, search,
   wheel/Page Up/Page Down, drag the scrollbar, close and reopen.
3. Enter an invalid number and verify a visible validation error, correction,
   and persistence after restart. Cover a long settings object and a map of
   final nested objects from a broad adapter.
4. In Inventory, expand each child, click/type search, edit numeric values,
   capture a key/modifier, drag sliders, edit ARGB/chroma and saved swatches,
   reset settings, resize and return through the parent screen.
5. Open Pack settings and the vanilla resource-pack page; verify worker5's
   behavior and return navigation. Verify an existing FPS/native page still
   opens from its ordinary card and from the catalog.
6. Open the ItemCounter selector and Stopwatch children screen through their
   bridge action buttons; edit in the child and return. Verify refreshed fields,
   retained search/scroll, action search, and rejection of invalid pending text.

The settings worker is finished with `client/LunarModsScreen.java` and
`client/RenderHudClient.java`; coordinator ownership may resume after handoff.
