# Recovered HUD editor integration

The native movement screen explicitly renders typed portable editor providers and uses their painted placements for selection. Drag, reanchor, resize, nudge, delete, undo and redo mutate the recovered settings used by the live source painters. Portable writes are saved with `PortableModuleRegistry.save(bridge)` at gesture completion, settings navigation and screen removal. The existing legacy save path remains for legacy painters.

## Root dispatcher hook

Root has applied `bridge.renderHud(client, context, counter)` in `DeobfuscatedModulesClient`'s existing `HudRenderCallback`. This backwards-compatible default delegates to `render` normally. When the current screen implements `PortableHudEditor.Host`, it skips a bridge with an explicit editor provider because the screen paints that preview itself. Bridges without a provider continue through their existing render path. This prevents a provider's dimension history and translucent pixels from being rendered twice per editor frame.

The dispatcher file is root-owned and was left for root to change. `RenderHudClient` and `LunarModsScreen` were not edited by this worker.

## Implemented scope

| Owner | Selectable source placements |
| --- | --- |
| FPS, Clock, Memory, Combo, Reach Display, Momentum | Existing scalar painter result, common live `HudSettings` |
| Ping | Existing text/icon painter result, HUD child settings |
| Toggle Sneak/Sprint | Existing text/icon painter with explicit source preview frame, HUD child settings |
| Coordinates | Aggregate placement or the enabled independent children, according to the source mode |
| Direction HUD | Existing compass painter layout and settings |
| Armorstatus | Aggregate placement or enabled independent slots, according to the source mode |
| F3 Display | Source-returned child layouts and live child settings |
| Potion Effects | Existing painter result, including its own empty-effects preview fixtures |
| Pack Display | Existing live selected-pack painter result and common settings |
| Saturation | Enabled numeric HUD child; the fixed vanilla hunger overlay is not a movable element |

F3 retains `onlyMoversInF3`, native debug visibility, reduced-debug policy and source animation. An enabled F3 owner can therefore have no selectable layouts until its own visibility conditions allow them. Clock can return no layout before its first normal timer update. Source previews and previously published dimensions are retained; adapters do not reset painters or copy placement settings.

The public `PortableHudEditor` API supplies `Feature(id, drawn, binding)`, live `Binding.state/place/scale/enabled`, common `hud(HudSettings)` helpers, and a screen-host marker. `ModuleBridge.hudEditor()` has a backwards-compatible default resolving typed built-ins; other owners can override it with their own painter contract. Feature IDs are namespaced by bridge in the native screen. No gameplay reflection or serialized-settings round trip is used.

Settings cogs route through `openModuleSettings(id, this)`, preserving the editor parent and the root's native/portable settings routing. Opening an owner settings page invalidates placement history because owner actions can replace child graphs. Delete and arrow nudges now participate in history, and a new edit invalidates redo. Snapshots read portable placement and enabled state from live bindings, including while a disabled feature is absent from subsequent frames.

## Explicit boundaries

No provider is invented for private scalar peers (CPS, Day Counter, Playtime, Server Address), Armor Protection's private scalar placement history, Keystrokes' private resolved placements, fixed Totem/Horse overlays, or dynamic timer/item-counter collections. Those owners keep their native settings and existing collection actions through Mods. A future owner-supplied typed provider can expose those placements without editing the screen. Armor Protection still paints through its source parent preview, but has no independently selectable rectangle.

## Validation and native checks

Worker validation is static only: scoped whitespace checks, source/API inspection against current portable and native files, and checks for stale-settings/reflection paths. No Gradle, Java compilation, Mixin application, client execution, commits or pushes were performed here.

Native validation should exercise a scalar plus Coordinates/Armorstatus in both group and independent modes: drag, scale, release reanchor, settings round trip, delete, undo/redo, close/reopen and portable config reload. Confirm single painting per editor frame, hit rectangles at non-unit scale and bottom anchors, F3 source visibility, item component preservation in Armor previews, and graphics-state restoration after the screen preview. These outcomes have not been claimed as runtime-verified.
