# Native waypoint pages

`dev.renderhud.deobfuscated.navigation.LunarWaypointPages.catalog()` supplies the
waypoint root page for the Lunar shell. `addAtPlayer()` and `addAt(x, y, z)` provide
the full editor for the existing add-key, map/coordinate, and command entry paths.
The bridge's manage action opens the same catalog. `LunarWaypointScreenOpener`
returns those entry paths to the original parent screen after editing.

## Source-to-port mapping

| Responsibility | Integration |
| --- | --- |
| Waypoint and group edits, duplicate checks, sorting, import selection, export selection, render controls | `src/main/java/dev/renderhud/deobfuscated/navigation/WaypointCatalogModel.java` |
| Native manager codecs, migrations, CRUD, dimension maps and recovered importers | `src/main/java/dev/lunarmodules/modules/waypoints/WaypointManager.java`, `Waypoint.java`, `Waypoints.java`, and `WaypointImporters.java` |
| Minecraft identity, filesystem, clipboard, keybinding and render adapters | `src/client/java/dev/renderhud/deobfuscated/navigation/WaypointBridge.java` and `NavigationModules.java` |
| Validation and write-protection boundary for the waypoint file | `src/main/java/dev/renderhud/deobfuscated/navigation/WaypointFileStore.java` |
| Offline acceptance checks | `tools/deobfuscation/NativeWaypointCatalogChecks.java` |

Waypoint drafts are isolated until Save. Server-controlled/forced records cannot
be edited or deleted. Duplicate names are checked against the connection and
world identity. Group connection changes cannot strand assigned waypoints.
Import previews use the portable decoders and reject identity/dimension conflicts
before applying a batch. Exports include referenced groups and only create a new
file; they do not replace an existing target. Invalid waypoint files latch local
write protection and preserve their original contents.

The root settings page includes the recovered waypoint module switches, numeric
settings, and add/toggle key capture; edits persist through the waypoint module's
settings document. `NavigationModules.waypointKeysChanged()` is the small bridge
needed to apply captured values to its existing keybindings. Other navigation
routes are unchanged.

## Boundaries

The adapter identifies a local save by its path and a multiplayer connection by
its address, then keeps dimension identity separate. Proxy subservers, Apollo,
SkyBlock rendering identity, replay identity, and chat-component link handling
still need their original integrations. Imported SkyBlock metadata is retained,
but is not rendered without that integration. The compressed Badlion importer
remains explicitly unfinished in the recovered portable importer; known source
importer limitations are not silently rewritten here. Native client rendering
and pixel parity are not established by the offline checks.

The standalone acceptance suite compiled the portable waypoint sources and page
model with `javac --release 21` and reported 99 checks passing. It does not replace
the client compilation or an in-game integration test.
