package dev.renderhud.inventorypack.evidence;

import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.evidence.OwnCodeAccess;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.inventory.InventoryMinecraftContext;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.pack.VanillaPackOrganizerAdapter;
import dev.renderhud.inventorypack.settings.NativeInventorySettingsScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.pack.PackListWidget;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Actual native screens and server-backed slots. Fixture mutations are labeled in every scene. */
public final class InventoryPackScenes {
    private static final List<String> ALL = List.of("inventory-mod", "inventory-hud", "inventory-search", "slot-locking", "slot-binding");
    private static final String COMPATIBLE = "evidence-compatible";
    private static final String INCOMPATIBLE = "evidence-incompatible";
    private InventoryPackScenes() { }

    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        InventoryPackRuntime runtime = InventoryPackRuntime.instance();
        InventoryMod inventory = runtime.inventory();
        Screen[] settings = new Screen[1];
        plan.scene("099-inventory-pack-settings-entry", ALL, "native-settings-on-live-world",
                "Public Inventory/Pack native entry screen opened through the runtime contract",
                () -> { disableLegacyModules(); configure(inventory); runtime.openSettings(null); },
                () -> client.currentScreen instanceof dev.renderhud.inventorypack.settings.InventoryPackSettingsScreen,
                () -> {
                    plan.assertThat("inventory-pack-entry-actions", client.currentScreen.children().stream()
                                    .filter(ButtonWidget.class::isInstance).count() >= 6,
                            "Real entry page exposes the owner, four children and Pack settings");
                    plan.assertThat("inventory-native-version-domain", InventoryMinecraftContext.PORTABLE_VERSION == runtime.environment().versionOrdinal(),
                            "Native context ordinal=" + InventoryMinecraftContext.PORTABLE_VERSION + "; initialized portable runtime ordinal=" + runtime.environment().versionOrdinal());
                });
        plan.scene("100-inventory-settings", ALL, "native-settings-on-live-world",
                "Real portable Inventory settings hosted by the native screen, with explicitly configured fixture options",
                () -> {
                    disableLegacyModules();
                    configure(inventory);
                    runtime.openSettings(null);
                    button(client.currentScreen, "Inventory Mod").onPress();
                    settings[0] = client.currentScreen;
                }, () -> settings[0] != null && client.currentScreen == settings[0],
                () -> {
                    plan.assertThat("inventory-real-settings-screen", client.currentScreen instanceof NativeInventorySettingsScreen,
                            "Entry page's real Inventory button routes to the native Inventory settings host");
                    ButtonWidget toggle = button(settings[0], "Inventory:");
                    boolean before = inventory.rawEnabled();
                    toggle.onPress();
                    plan.assertThat("inventory-native-enable-toggle", inventory.rawEnabled() != before, "Native button changed root state");
                    toggle.onPress();
                    plan.assertThat("inventory-native-enable-restored", inventory.rawEnabled() == before, "Native button restored root state");
                });
        int index = 101;
        for (String child : List.of("SLOT_LOCKING", "SLOT_BINDING", "INVENTORY_HUD", "INVENTORY_SEARCH")) {
            String id = child.toLowerCase(java.util.Locale.ROOT).replace('_', '-');
            plan.scene(index++ + "-" + id + "-settings", List.of("inventory-mod", id), "native-settings-on-live-world",
                    "Native Inventory settings with the actual " + child + " feature group expanded and scrolled into view",
                    () -> client.setScreen(new NativeInventorySettingsScreen(null, child)),
                    () -> client.currentScreen instanceof NativeInventorySettingsScreen,
                    () -> plan.assertThat(id + "-lifecycle-attached", inventory.lifecycle() != null && inventory.lifecycle().started(),
                            "Feature group is backed by the initialized portable lifecycle"));
        }

        hudScene(plan, client, inventory, "110-inventory-hud-vanilla-background", "Vanilla inventory texture and real seeded item stacks", true, true, true);
        hudScene(plan, client, inventory, "111-inventory-hud-flat-grid", "Flat background, grid and real seeded item stacks", false, true, true);
        hudScene(plan, client, inventory, "112-inventory-hud-items-only", "Background disabled; real seeded items stay visible", false, false, false);

        EvidenceInventoryScreen[] nativeInventory = new EvidenceInventoryScreen[1];
        ItemStack[] lockedStack = new ItemStack[1];
        plan.scene("120-inventory-locked-slot-click", List.of("inventory-mod", "slot-locking"), "server-seeded-fixture-with-native-slot-input",
                "Inherited vanilla InventoryScreen; programmatic PICKUP enters the real HandledScreen slot hook on a locked diamond stack",
                () -> {
                    configure(inventory);
                    closeContainer(client);
                    nativeInventory[0] = new EvidenceInventoryScreen(client);
                    client.setScreen(nativeInventory[0]);
                    var context = InventoryMinecraftContext.capture(client);
                    int logical = InventoryMod.logicalSlot(context.current(), 9, context.version());
                    inventory.locking.setLocked(logical, true);
                    lockedStack[0] = nativeInventory[0].getScreenHandler().getSlot(9).getStack().copy();
                    nativeInventory[0].dispatch(9, 0, SlotActionType.PICKUP);
                }, () -> client.currentScreen == nativeInventory[0], () -> {
                    plan.assertThat("locked-click-cursor-empty", nativeInventory[0].getScreenHandler().getCursorStack().isEmpty(),
                            "Real native click was intercepted before moving the locked stack");
                    plan.assertThat("locked-click-item-preserved", ItemStack.areEqual(lockedStack[0], nativeInventory[0].getScreenHandler().getSlot(9).getStack()),
                            "Locked slot retained its original components and count");
                });
        plan.scene("121-inventory-bound-quick-move", List.of("inventory-mod", "slot-binding"), "server-seeded-fixture-with-native-slot-input",
                "Real QUICK_MOVE route is rewritten to a hotbar SWAP by the installed binding hook; no portable-only event substitutes for the click",
                () -> {
                    closeContainer(client);
                    nativeInventory[0] = new EvidenceInventoryScreen(client);
                    client.setScreen(nativeInventory[0]);
                    var context = InventoryMinecraftContext.capture(client);
                    int main = InventoryMod.logicalSlot(context.current(), 10, context.version());
                    int hotbar = InventoryMod.logicalSlot(context.current(), 38, context.version());
                    inventory.binding.load(Map.of("bindings", Map.of(Integer.toString(main), hotbar, Integer.toString(hotbar), main)));
                    inventory.binding.lockBound.set(false);
                    inventory.binding.skyblockOnly.set(false);
                    inventory.locking.setLocked(main, false); inventory.locking.setLocked(hotbar, false);
                    nativeInventory[0].dispatch(10, 0, SlotActionType.QUICK_MOVE);
                }, () -> client.currentScreen == nativeInventory[0]
                        && client.player.getInventory().getStack(2).isOf(Items.GOLD_INGOT), () -> {
                    plan.assertThat("binding-real-swap-main", client.player.getInventory().getStack(10).isOf(Items.APPLE),
                            "Main inventory slot received the previous hotbar apples");
                    plan.assertThat("binding-real-swap-hotbar", client.player.getInventory().getStack(2).getCount() == 24,
                            "Hotbar slot received exactly 24 gold ingots through the actual client slot route");
                });
        var serverSwap = new java.util.concurrent.atomic.AtomicReference<java.util.concurrent.CompletableFuture<Boolean>>();
        plan.scene("122-inventory-bound-server-confirmation", List.of("inventory-mod", "slot-binding"), "server-seeded-fixture-server-confirmed-swap",
                "After the native swap settles, independently inspect the integrated server player's inventory on its own thread",
                () -> {
                    var uuid = client.player.getUuid();
                    serverSwap.set(client.getServer().submit(() -> {
                        var player = client.getServer().getPlayerManager().getPlayer(uuid);
                        return player != null && player.getInventory().getStack(2).isOf(Items.GOLD_INGOT)
                                && player.getInventory().getStack(2).getCount() == 24 && player.getInventory().getStack(10).isOf(Items.APPLE);
                    }));
                }, () -> serverSwap.get() != null && serverSwap.get().isDone(),
                () -> plan.assertThat("binding-server-confirmed-swap", serverSwap.get().join(),
                        "Actual server inventory agrees with the client's native binding transformation"));

        plan.scene("130-chest-live-container", ALL, "server-seeded-fixture-native-container",
                "Actual server chest opened with interactBlock, including server-synchronized contents and child overlays",
                () -> { closeContainer(client); inventory.search.setQuery(""); EvidenceWorld.openChest(client); },
                () -> chestReady(client), () -> plan.assertThat("chest-real-contents",
                        ((HandledScreen<?>) client.currentScreen).getScreenHandler().getSlot(0).getStack().isOf(Items.DIAMOND),
                        "Container slot 0 arrived from the integrated server chest"));
        plan.scene("131-chest-search-diamond", List.of("inventory-mod", "inventory-search"), "server-seeded-fixture-with-explicit-search-query",
                "Live container search query diamond; real matching stacks highlighted and nonmatching stacks dimmed",
                () -> inventory.search.setQuery("diamond"),
                () -> chestReady(client) && inventory.search.overlayActive() && "diamond".equals(inventory.search.query()), () -> {
                    var container = InventoryMinecraftContext.capture(client).current();
                    var colors = InventoryMinecraftContext.colors(client);
                    Integer match = inventory.search.slotOverlay(false, container.slots().get(0).item(), colors);
                    Integer other = inventory.search.slotOverlay(false, container.slots().get(1).item(), colors);
                    plan.assertThat("search-native-overlay-active", inventory.search.overlayActive(), "Native lifecycle enabled the actual container search overlay");
                    plan.assertThat("search-match-vs-nonmatch", match != null && other != null && !match.equals(other),
                            "Diamond highlight differs from gold nonmatch shade");
                });
        plan.scene("132-chest-search-no-match", List.of("inventory-mod", "inventory-search"), "server-seeded-fixture-with-explicit-search-query",
                "Live container query has no matches; all seeded stacks follow the nonmatch overlay path",
                () -> inventory.search.setQuery("evidence-no-such-item"),
                () -> chestReady(client) && inventory.search.overlayActive(), () -> {
                    var container = InventoryMinecraftContext.capture(client).current();
                    plan.assertThat("search-no-matching-chest-item", container.slots().stream().noneMatch(slot ->
                                    dev.lunarmodules.modules.inventorymod.InventorySearch.matches(inventory.search.query(), slot.item())),
                        "No seeded container or player stack matches the explicit query");
                });
        plan.scene("133-inventory-search-native-grid", List.of("inventory-mod", "inventory-search"), "server-seeded-fixture-native-search-grid",
                "Actual Search button transfers the live chest handler to the native search grid without closing it",
                () -> {
                    inventory.search.setQuery("diamond");
                    button(client.currentScreen, "Search").onPress();
                }, () -> client.currentScreen instanceof dev.renderhud.inventorypack.inventory.InventorySearchScreen,
                () -> {
                    var observation = InventoryMinecraftContext.capture(client);
                    plan.assertThat("search-grid-real-handler", observation.currentOrRewind() != null
                                    && observation.currentOrRewind().slots().size() == 63 && client.player.currentScreenHandler.syncId != 0,
                            "Native grid retains the actual server-backed chest handler and all native IDs");
                });

        packScenes(plan, client, runtime);
        plan.scene("160-inventory-pack-final-live-hud", ALL, "server-seeded-fixture-live-module-rendering",
                "Return from native settings/containers/pack lists to the actual Inventory HUD over the local world",
                () -> { closeContainer(client); inventory.search.setQuery(""); configure(inventory); runtime.requestSave(); },
                () -> client.currentScreen == null && !inventory.hud.empty(),
                () -> plan.assertThat("inventory-live-end-state", inventory.enabled() && inventory.hud.enabled(), "Inventory root and HUD remain enabled"));
    }

    private static void packScenes(ModuleEvidence.Plan plan, MinecraftClient client, InventoryPackRuntime runtime) {
        var packs = runtime.packs();
        FabricPackOrganizerScreen[] screen = new FabricPackOrganizerScreen[1];
        plan.scene("140-pack-organizer-settings", List.of("pack-organizer"), "native-settings-on-live-world",
                "Actual childless Pack settings page; exercise the native enable button and restore it",
                () -> {
                    closeContainer(client); packs.setEnabled(true); packs.setShowIncompatible(true);
                    screen[0] = new FabricPackOrganizerScreen(null); client.setScreen(screen[0]);
                }, () -> client.currentScreen == screen[0] && screen[0].portableScreen() != null, () -> {
                    boolean before = packs.rawEnabled();
                    button(screen[0], "Pack Organizer:").onPress();
                    plan.assertThat("pack-native-enable-toggle", packs.rawEnabled() != before, "Native Pack button changed its raw preference");
                    button(screen[0], "Pack Organizer:").onPress();
                    plan.assertThat("pack-native-enable-restored", packs.rawEnabled() == before, "Native Pack button restored its raw preference");
                    plan.assertThat("pack-childless-page", !screen[0].portableScreen().hasPositionReset(), "Accepted Pack owner is non-HUD and has no position reset");
                });
        plan.scene("141-pack-settings-search", List.of("pack-organizer"), "native-settings-with-synthetic-input-events",
                "Native character events edit the real Pack settings search field",
                () -> {
                    screen[0].portableScreen().search().editing(true);
                    for (char c : "incompatible".toCharArray()) screen[0].charTyped(c, 0);
                }, () -> client.currentScreen == screen[0], () -> plan.assertThat("pack-search-native-text",
                        "incompatible".equals(screen[0].portableScreen().search().text()), "Native text events reached the portable search state"));
        plan.scene("150-vanilla-pack-list-show-incompatible", List.of("pack-organizer"), "synthetic-metadata-packs-in-real-vanilla-list",
                "Real vanilla resource pack screen with two harness-created metadata-only packs, compatible and deliberately incompatible; no pack is enabled",
                () -> {
                    writePack(client.getResourcePackDir().resolve(COMPATIBLE), 46, "Evidence fixture: compatible metadata only");
                    writePack(client.getResourcePackDir().resolve(INCOMPATIBLE), 1, "Evidence fixture: incompatible metadata only");
                    client.getResourcePackManager().scanPacks();
                    packs.setEnabled(true); packs.setShowIncompatible(true);
                    VanillaPackOrganizerAdapter.open(null);
                }, () -> client.currentScreen instanceof PackScreen, () -> {
                    plan.assertThat("pack-adapter-installed", VanillaPackOrganizerAdapter.installed(), "Native resource-pack bridge was installed by the runtime owner");
                    Set<String> names = displayedPacks(client);
                    plan.assertThat("pack-real-list-both-fixtures", contains(names, COMPATIBLE) && contains(names, INCOMPATIBLE),
                            "Actual PackListWidget entries: " + names);
                    plan.assertThat("pack-fixture-compatibility", client.getResourcePackManager().getProfile("file/" + COMPATIBLE).getCompatibility().isCompatible()
                                    && !client.getResourcePackManager().getProfile("file/" + INCOMPATIBLE).getCompatibility().isCompatible(),
                            "Minecraft itself classified both fixture metadata formats");
                });
        plan.scene("151-vanilla-pack-list-hide-incompatible", List.of("pack-organizer"), "synthetic-metadata-packs-in-real-vanilla-list",
                "New Fabric adapter policy hides only incompatible available packs; actual list entries are inspected after a real screen tick",
                () -> packs.setShowIncompatible(false), () -> client.currentScreen instanceof PackScreen,
                () -> {
                    Set<String> names = displayedPacks(client);
                    plan.assertThat("pack-real-list-filtered", contains(names, COMPATIBLE) && !contains(names, INCOMPATIBLE),
                            "Actual visible PackListWidget entries after preference change: " + names);
                });
        plan.scene("152-vanilla-pack-disabled-bypass", List.of("pack-organizer"), "synthetic-metadata-packs-in-real-vanilla-list",
                "Disabling Pack Organizer restores both available fixture entries through the actual vanilla screen refresh",
                () -> packs.setEnabled(false), () -> client.currentScreen instanceof PackScreen, () -> {
                    Set<String> names = displayedPacks(client);
                    plan.assertThat("pack-disabled-bypass", contains(names, COMPATIBLE) && contains(names, INCOMPATIBLE), "Actual visible entries: " + names);
                    packs.setEnabled(true); packs.setShowIncompatible(true); runtime.requestSave();
                });
    }

    private static void hudScene(ModuleEvidence.Plan plan, MinecraftClient client, InventoryMod inventory, String id,
                                 String description, boolean vanilla, boolean background, boolean grid) {
        plan.scene(id, List.of("inventory-mod", "inventory-hud"), "server-seeded-fixture-live-module-rendering", description,
                () -> {
                    closeContainer(client); inventory.hud.mcBackground.set(vanilla);
                    inventory.hud.background.set(background); inventory.hud.grid.set(grid);
                }, () -> client.currentScreen == null && inventory.hud.enabled() && !inventory.hud.empty(),
                () -> plan.assertThat(id + "-actual-items", inventory.hud.items().stream().anyMatch(item -> item != null && !item.empty()),
                        "Portable HUD cache populated by native lifecycle from the player's actual main inventory"));
    }

    private static void configure(InventoryMod inventory) {
        inventory.setEnabled(true); inventory.hud.setEnabled(true); inventory.search.setEnabled(true);
        inventory.locking.setEnabled(true); inventory.binding.setEnabled(true);
        inventory.locking.skyblockOnly.set(false); inventory.binding.skyblockOnly.set(false);
        inventory.search.onlyOnSkyblock.set(false); inventory.search.openWithKey.set(false); inventory.search.highlight.set(true);
        inventory.hud.mcBackground.set(true); inventory.hud.background.set(true); inventory.hud.grid.set(true);
        inventory.hud.showEmpty.set(true); inventory.hud.scale.set(.8F);
    }

    private static void disableLegacyModules() throws Exception {
        var hud = RenderHudClient.instance();
        if (hud == null) return;
        ((net.minecraft.client.option.KeyBinding) OwnCodeAccess.field(hud, "zoomKey")).setPressed(false);
        var browser = new dev.renderhud.client.LunarModsScreen(null, () -> { });
        var modules = (List<?>) OwnCodeAccess.call(browser, "visibleModules");
        for (Object item : modules) {
            String id = ((dev.renderhud.menu.ModBrowserLayout.Mod) item).id();
            if (ALL.contains(id) || id.equals("pack-organizer")) continue;
            if (Boolean.TRUE.equals(OwnCodeAccess.call(browser, "moduleEnabled", id))) {
                if (id.equals("fps")) OwnCodeAccess.call(browser, "toggleFps");
                else OwnCodeAccess.call(browser, "toggleModule", id);
            }
        }
    }

    private static boolean chestReady(MinecraftClient client) {
        return client.currentScreen instanceof HandledScreen<?> screen && !(screen instanceof InventoryScreen)
                && screen.getScreenHandler().slots.size() == 63 && !screen.getScreenHandler().getSlot(0).getStack().isEmpty();
    }

    private static void closeContainer(MinecraftClient client) {
        if (client.player != null && (client.currentScreen instanceof HandledScreen<?>
                || client.player.currentScreenHandler != client.player.playerScreenHandler)) client.player.closeHandledScreen();
        client.setScreen(null);
    }

    private static ButtonWidget button(Screen screen, String prefix) {
        return screen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                .filter(button -> button.getMessage().getString().startsWith(prefix)).findFirst().orElseThrow();
    }

    private static Set<String> displayedPacks(MinecraftClient client) {
        return client.currentScreen.children().stream().filter(PackListWidget.class::isInstance).map(PackListWidget.class::cast)
                .flatMap(list -> list.children().stream()).map(PackListWidget.ResourcePackEntry::getName).collect(Collectors.toSet());
    }

    private static boolean contains(Set<String> names, String fixture) { return names.stream().anyMatch(name -> name.contains(fixture)); }

    private static void writePack(Path directory, int format, String description) throws Exception {
        if (Files.exists(directory)) throw new IllegalStateException("Refusing to overwrite existing resource pack fixture: " + directory);
        Files.createDirectories(directory);
        Files.writeString(directory.resolve("pack.mcmeta"), "{\"pack\":{\"pack_format\":" + format + ",\"description\":\"" + description + "\"}}\n");
    }

    /** Inherits vanilla rendering unchanged and exposes its protected slot action for deterministic input. */
    private static final class EvidenceInventoryScreen extends InventoryScreen {
        EvidenceInventoryScreen(MinecraftClient client) { super(client.player); }
        void dispatch(int slot, int button, SlotActionType action) {
            onMouseClick(getScreenHandler().getSlot(slot), slot, button, action);
        }
    }
}
