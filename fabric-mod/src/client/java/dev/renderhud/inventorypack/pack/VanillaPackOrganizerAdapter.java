package dev.renderhud.inventorypack.pack;

import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.screen.pack.ResourcePackOrganizer;
import net.minecraft.text.Text;

import java.util.stream.Stream;

/**
 * New Fabric integration policy, separate from the recovered Pack owner:
 * hide incompatible AVAILABLE packs when enabled and showIncompatible is false.
 * Selected packs, ordering, moves, compatibility confirmation and applying packs
 * remain vanilla. No recovered original pack-list consumer is claimed.
 */
public final class VanillaPackOrganizerAdapter {
    private static final PackOrganizer.NativeOptions INACTIVE = new PackOrganizer.NativeOptions(false, true);
    private static boolean installed;

    private VanillaPackOrganizerAdapter() {}

    public static void install() { installed = true; }
    public static boolean installed() { return installed; }

    public static PackOrganizer.NativeOptions options() {
        return installed ? InventoryPackRuntime.instance().packs().nativeOptions() : INACTIVE;
    }

    public static Stream<ResourcePackOrganizer.Pack> availablePacks(Stream<ResourcePackOrganizer.Pack> packs) {
        PackOrganizer.NativeOptions options = options();
        return !options.enabled() || options.showIncompatible()
                ? packs : packs.filter(pack -> pack.getCompatibility().isCompatible());
    }

    /** Same manager/applier contract as vanilla OptionsScreen, with an explicit native parent. */
    public static void open(Screen parent) {
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(new PackScreen(client.getResourcePackManager(), manager -> {
            client.options.refreshResourcePacks(manager);
            client.setScreen(parent);
        }, client.getResourcePackDir(), Text.translatable("resourcePack.title")));
    }
}
