package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.renderhud.inventorypack.InventoryPackEnvironment;
import dev.renderhud.inventorypack.inventory.mixin.HandledScreenAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.slot.Slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Native observations only; logical slots and feature eligibility stay portable. */
public final class InventoryMinecraftContext {
    /** Recovered genesis versions.conf ordinal for Minecraft 1.21.4. */
    public static final int PORTABLE_VERSION = InventoryPackEnvironment.MINECRAFT_1_21_4;

    /** External feature observations. No scoreboard/server-name heuristic is used. */
    public interface Observations {
        default boolean onSkyblock(MinecraftClient client) { return false; }
        default boolean storageOverlayOpen(MinecraftClient client) { return false; }
        default boolean protectedDropContext(MinecraftClient client) { return false; }
        default HandledScreen<?> rewindContainer(MinecraftClient client) { return null; }
    }

    private static Observations observations = new Observations() {};
    private InventoryMinecraftContext() {}

    public static void observations(Observations source) {
        observations = Objects.requireNonNull(source);
    }

    public static boolean onSkyblock(MinecraftClient client) {
        return observations.onSkyblock(client);
    }

    public static InventoryMod.Context capture(MinecraftClient client) {
        Objects.requireNonNull(client);
        HandledScreen<?> nativeCurrent = client.currentScreen instanceof HandledScreen<?> screen ? screen : null;
        HandledScreen<?> rewind = observations.rewindContainer(client);
        InventoryMod.Container current = nativeCurrent == null ? null : container(client, nativeCurrent);
        // The replacement borrows the same live handler; its current container
        // observation projects native slots into the replacement's own geometry.
        if (client.currentScreen instanceof InventorySearchScreen search) current = search.containerObservation();
        InventoryMod.Container currentOrRewind;
        if (rewind != null) currentOrRewind = container(client, rewind);
        else currentOrRewind = current;
        List<InventoryMod.Item> main = mainInventory(client);
        InventoryMod.Item held = client.player == null ? null : InventoryItemStack.wrap(client.player.getMainHandStack());
        return new InventoryMod.Context(PORTABLE_VERSION, client.player != null,
                client.player != null && client.player.getAbilities().creativeMode,
                observations.onSkyblock(client), observations.storageOverlayOpen(client),
                observations.protectedDropContext(client), currentOrRewind, current, main, held);
    }

    /** Exactly native main[0..35], including hotbar. Never append armor/offhand. */
    public static List<InventoryMod.Item> mainInventory(MinecraftClient client) {
        if (client.player == null) return null;
        List<InventoryMod.Item> items = new ArrayList<>(client.player.getInventory().main.size());
        for (var stack : client.player.getInventory().main) items.add(InventoryItemStack.wrap(stack));
        return items;
    }

    public static InventoryMod.Container container(MinecraftClient client, HandledScreen<?> screen) {
        double x = client.mouse.getX() * client.getWindow().getScaledWidth() / client.getWindow().getWidth();
        double y = client.mouse.getY() * client.getWindow().getScaledHeight() / client.getWindow().getHeight();
        Slot hover = ((HandledScreenAccessor) screen).inventorypack$getSlotAt(x, y);
        return container(screen, hover == null ? -1 : hover.id);
    }

    public static InventoryMod.Container container(HandledScreen<?> screen, int hoveredIndex) {
        HandledScreenAccessor access = (HandledScreenAccessor) screen;
        List<InventoryMod.Slot> slots = new ArrayList<>(screen.getScreenHandler().slots.size());
        for (Slot slot : screen.getScreenHandler().slots) {
            slots.add(new InventoryMod.Slot(slot.id, slot.x, slot.y, InventoryItemStack.wrap(slot.getStack())));
        }
        InventoryMod.ScreenKind kind = screen instanceof CreativeInventoryScreen ? InventoryMod.ScreenKind.CREATIVE
                : screen instanceof InventoryScreen ? InventoryMod.ScreenKind.PLAYER_INVENTORY : InventoryMod.ScreenKind.CONTAINER;
        return new InventoryMod.Container(kind, access.inventorypack$getX(), access.inventorypack$getY(), slots, hoveredIndex);
    }

    public static InventoryMod.ColorContext colors(MinecraftClient client) {
        return new InventoryMod.ColorContext(client.getWindow().getScaledWidth(),
                client.getWindow().getScaledHeight(), System::nanoTime);
    }
}
