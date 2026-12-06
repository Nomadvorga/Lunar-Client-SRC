# Inventory / Pack Fabric 1.21.4 integration

Scope updated by user: ALL successfully deobfuscated modules, including Inventory Mod, its four children and Pack Organizer. Establish the actual accepted/readable source list first; historical accepted counts are not evidence of an available implementation. Preserve existing modules and historical evidence. No commits or pushes. Do not claim original runtime/pixel equivalence from compilation, tests or screenshots alone.

## Ownership (nine workers)

1. `portable-build`: vendor accepted portable sources/resources into this project; import manifest, Gradle/build/test wiring. Owns `build.gradle`, `src/main/java/dev/lunarmodules/**`, imported `src/main/resources/assets/lunar/**` and `assets/conversion/**`, `tools/inventory-pack/**` (except smoke tools), `docs/inventory-pack/IMPORT.md`.
2. `runtime`: `src/client/java/dev/renderhud/inventorypack/InventoryPackClient.java`, `InventoryPackRuntime.java`, configuration/lifecycle classes in that package; client entrypoint in `fabric.mod.json`.
3. `render`: native Canvas, item/font/texture/scissor bridges, Inventory HUD painter in `dev.renderhud.inventorypack.render`. Preserve portable layout decisions.
4. `inventory-hooks`: context, input, slot interception, search screen and mixins in `dev.renderhud.inventorypack.inventory`; owns a separate `inventorypack.client.mixins.json` config.
5. `pack`: Pack adapter, settings/vanilla resource pack integration in `dev.renderhud.inventorypack.pack`; separate `inventorypack.pack.mixins.json` if required. Distinguish proven original Pack policies from new vanilla integration.
6. `settings`: usable native settings entry screen and Inventory settings bridge in `dev.renderhud.inventorypack.settings`; no browser requirement. Expose all accepted settings without inventing source policies.
7. `authority`: urgent full source-status catalog `docs/deobfuscated-modules/SOURCE-CATALOG.json` and `.md`, targeted source/bytecode audit in `docs/deobfuscated-modules/authority/**`. Root distributes further integration batches using actual source availability.
8. `guide`: detailed Russian all-module porting guide, mixin/event/source ownership map, method signatures and prerequisites in `docs/deobfuscated-modules/{PORTING-GUIDE-RU.md,MIXIN-MAP.md,guide/**}` and `docs/inventory-pack/**` excluding other owned files/directories.
9. `smoke`: real-client all-module scenario/screenshot harness in `dev.renderhud.inventorypack.evidence` / `dev.renderhud.deobfuscated.evidence`, `tools/inventory-pack-smoke/**`, and evidence docs. Do not launch a concurrent Gradle/client instance; coordinator runs final build/client.

## Shared integration contract

Base client package: `dev.renderhud.inventorypack`. Portable namespace stays `dev.lunarmodules`.

`InventoryPackRuntime.instance()` returns the shared runtime; `inventory()` returns `InventoryMod`, `packs()` returns `PackOrganizer`, `requestSave()` persists changes safely on client lifecycle, `openSettings(Screen parent)` opens the new settings screen. Runtime owner coordinates startup via its own Fabric client entrypoint. Each worker may add an `install()` method to its bridge so startup is a small explicit call.

Rendering entry: `InventoryPackHud.render(DrawContext, RenderTickCounter)` in the render package. Inventory hooks expose `InventoryMinecraftContext.capture(MinecraftClient)` and a documented slot/native-item mapping; root coordinator resolves any compile contract differences. Preserve identity where portable item equality relies on it. Native evidence may use explicit demo state, but screenshots and reports must label it.

Use Yarn `1.21.4+build.8`, Minecraft `1.21.4`, current pinned Fabric API, Java 21 for game code. The accepted portable implementation uses Java 17 source-compatible APIs. Do not upgrade unrelated dependencies. Gradle/test/client execution is coordinator-owned to avoid shared build/cache races. Workers return exact files, integration methods, missing contracts, validation, and remaining accuracy limits. Check other workers' files before relying on new APIs. Do not modify sibling-owned files.

Accepted Inventory/Pack source export: `../modules-deobf/build/inventory-pack-deliveries/20261206-115940-06372359/`. Portable Inventory 3,924 checks; Pack 768,321; source/runtime/pixel completion remains qualified as documented there. Other modules require their own current evidence; do not transfer Inventory/Pack acceptance to foreign inputs.
