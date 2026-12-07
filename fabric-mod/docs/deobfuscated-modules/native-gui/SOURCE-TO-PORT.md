# Native GUI integration

Right Shift is dispatched by the registered `key.renderhud.menu` binding to
`RenderHudClient.openHudEditor()`. The movement editor's center MODS button opens
`LunarModsScreen`; Edit HUD returns to the original editor when that editor is
the parent. Closing a child settings page retains its browser's query and view.

| Original responsibility | Port owner |
| --- | --- |
| HUD movement screen and MODS entry | `HudEditorScreen`, `HudEditorElements`, registered `PortableHudEditor` bindings |
| Native browser, cards, categories, search, view and sorting | `LunarModsScreen`, `ModBrowserLayout`, `ModBrowserMetadata`, `ModBrowserPreferences` |
| Settings hierarchy and native controls | `NativeModuleSettings.Page.childPage`, `NativeModuleSettingsLayout`, `LunarWidgetSettingsPage` |
| General, performance and controls tabs | `LunarGlobalSettingsPage`, `LunarGlobalSettingsCatalog`, `LunarGlobalSettingsStore` |
| Registered module settings | `NativeModuleSettingsPages`, `RecoveredModuleSettingsPages`, Inventory/Pack pages |
| Waypoint catalog, drafts, groups, import and export | `LunarWaypointPages`, `WaypointCatalogModel`, `WaypointBridge`, `WaypointFileStore` |

The original route and option factories are preserved in the recovered sources
and bytecode beside this document. Waypoint management in the native shell is a
port adaptation: the original browser's WAYPOINTS tab used `/navigator`.
[Waypoint integration](WAYPOINTS-NATIVE-INTEGRATION.md) records its identity,
importer and persistence boundaries.

Feature and sort icons come from the original frozen UI resources. Distribution
verification compares the native resource copies with the original bytes. Font,
shader and embedded web runtime checks remain part of the same distribution
verification. The web settings adapter remains available separately.

Movable panels bind to each runtime module's actual HUD settings. WAILA's editor
preview and live chat placement share its owner. Browser preference saves apply
only changed values so retained web state cannot overwrite newer native state.
Waypoint editors retain drafts until explicit Save; invalid or duplicate edits
preserve both the manager state and saved bytes.

Unavailable original integrations remain identified in the relevant page or
bridge. Static recovery, native integration and runtime checks provide different
evidence; they do not establish original-client pixel equivalence. See
[validation](VALIDATION.md) for reproducible checks and delivery results.
