package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventoryEvents;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventorySearch;
import dev.lunarmodules.modules.inventorymod.SearchEvents;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.render.MinecraftInventoryCanvas;
import dev.renderhud.inventorypack.render.MinecraftSearchBackend;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.Map;
import java.util.Set;

/** Explicit Inventory ingress. The accepted lifecycle owns activation and ordering. */
public final class InventoryHooks {
    private static boolean installed;
    private static HandledScreen<?> transferringParent;
    private static HandledScreen<?> renderedOverlay;
    private static int overlayFrames;

    private InventoryHooks() {}

    /** Call once after InventoryMod.initialize and configuration loading. */
    public static void install() {
        if (installed) return;
        InventoryMod inventory = inventory();
        if (inventory.lifecycle() == null || !inventory.lifecycle().started()) {
            throw new IllegalStateException("Initialize Inventory before installing native hooks");
        }
        ClientTickEvents.END_CLIENT_TICK.register(InventoryHooks::tick);
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof HandledScreen<?> handled) || screen instanceof CreativeInventoryScreen) return;
            ButtonWidget search = ButtonWidget.builder(Text.literal("Search"), button -> openSearch(handled))
                    .dimensions(Math.max(2, width - 64), 4, 60, 20).build();
            search.visible = inventory().search.enabled(InventoryMinecraftContext.onSkyblock(client));
            Screens.getButtons(screen).add(search);
            ScreenEvents.afterTick(screen).register(ignored -> {
                search.visible = inventory().search.enabled(InventoryMinecraftContext.onSkyblock(client));
                search.active = client.player != null && client.player.currentScreenHandler == handled.getScreenHandler();
            });
        });
        installed = true;
    }

    public static boolean installed() { return installed && InventoryPackRuntime.isInitialized(); }
    public static InventoryMod inventory() { return InventoryPackRuntime.instance().inventory(); }
    private static SearchEvents events() { return inventory().lifecycle().runtime().events; }

    private static void tick(MinecraftClient client) {
        if (!installed()) return;
        InventoryMod inventory = inventory();
        inventory.lifecycle().runtime().onSkyblock(InventoryMinecraftContext.onSkyblock(client));
        events().post(InventoryEvents.C04508.class, () -> new InventoryEvents.C04508(InventoryMinecraftContext.mainInventory(client)));
        inventory.search.onC04508(InventoryMinecraftContext.onSkyblock(client),
                client.currentScreen instanceof HandledScreen<?>, client.currentScreen instanceof InventorySearchScreen);
        if (client.currentScreen != renderedOverlay) {
            renderedOverlay = null;
            overlayFrames = 0;
        }
    }

    /** Native keyboard HEAD; repeats belong only to the native text bridge. */
    public static boolean key(long window, int key, int scan, int action, int modifiers) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!installed() || window != client.getWindow().getHandle()) return false;
        Input.Key portable = InventoryNativeInput.key(key);
        if (action == GLFW.GLFW_PRESS || action == GLFW.GLFW_RELEASE) {
            Set<Integer> beforeLocks = Set.copyOf(inventory().locking.locked());
            Map<Integer, Integer> beforeBindings = Map.copyOf(inventory().binding.bindings());
            InventoryMod.Context observation = InventoryMinecraftContext.capture(client);
            events().post(InventoryEvents.C04452.class, () -> new InventoryEvents.C04452(observation, portable,
                    action == GLFW.GLFW_PRESS ? Input.Action.DOWN : Input.Action.UP, InventoryNativeInput.modifiers(modifiers)));
            if (!beforeLocks.equals(inventory().locking.locked()) || !beforeBindings.equals(inventory().binding.bindings())) {
                InventoryPackRuntime.instance().requestSave();
            }
        }
        if (!(client.currentScreen instanceof HandledScreen<?>)) return false;
        InventorySearch search = inventory().search;
        updateSearch(client);
        InventoryEvents.C04434 opener = events().post(InventoryEvents.C04434.class,
                () -> new InventoryEvents.C04434(InventoryMinecraftContext.onSkyblock(client), search.overlayActive(),
                        portable, action == GLFW.GLFW_PRESS, InventoryNativeInput.modifiers(modifiers)));
        if (opener != null && opener.cancelled) return true;
        return action != GLFW.GLFW_RELEASE && search.overlayActive() && search.isOpen()
                && search.events.key(InventoryNativeInput.KeyEvent.key(key, scan, modifiers, action));
    }

    public static boolean character(long window, int codePoint, int modifiers) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!installed() || window != client.getWindow().getHandle()
                || !(client.currentScreen instanceof HandledScreen<?>)) return false;
        InventorySearch search = inventory().search;
        updateSearch(client);
        return search.overlayActive() && search.isOpen()
                && search.events.key(InventoryNativeInput.KeyEvent.characters(codePoint, modifiers));
    }

    public static boolean mouse(long window, int button, int action, int modifiers) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!installed() || window != client.getWindow().getHandle() || button < 0 || button >= 16) return false;
        if (action == GLFW.GLFW_PRESS || action == GLFW.GLFW_RELEASE) {
            events().post(InventoryEvents.C04449.class, () -> new InventoryEvents.C04449(button,
                    action == GLFW.GLFW_PRESS ? Input.Action.DOWN : Input.Action.UP));
        }
        if (!(client.currentScreen instanceof HandledScreen<?> screen)) return false;
        updateSearch(client);
        InventorySearch search = inventory().search;
        // SearchContext uses previous-frame regions; the first frame has none.
        if (!search.overlayActive() || !search.isOpen() || renderedOverlay != screen || overlayFrames < 2) return false;
        int x = (int) (client.mouse.getX() * client.getWindow().getScaledWidth() / client.getWindow().getWidth());
        int y = (int) (client.mouse.getY() * client.getWindow().getScaledHeight() / client.getWindow().getHeight());
        double scale = client.getWindow().getScaleFactor();
        return action == GLFW.GLFW_PRESS ? search.events.press(x, y, button, scale)
                : action == GLFW.GLFW_RELEASE && search.events.release(x, y, button, scale);
    }

    /** At the existing vanilla clickSlot call, before prediction and packet send. */
    public static void click(HandledScreen<?> screen, ClientPlayerInteractionManager manager,
                             int syncId, int slotId, int button, SlotActionType type, PlayerEntity player) {
        if (!installed()) {
            manager.clickSlot(syncId, slotId, button, type, player);
            return;
        }
        InventoryMod.Context observation = InventoryMinecraftContext.capture(MinecraftClient.getInstance());
        InventoryMod.Container container = InventoryMinecraftContext.container(screen,
                observation.currentOrRewind() == null ? -1 : observation.currentOrRewind().hoveredIndex());
        InventoryMod.Click click = new InventoryMod.Click(container, slotId, button, InventoryMod.ClickType.valueOf(type.name()), false);
        events().post(InventoryEvents.C04411.class, () -> new InventoryEvents.C04411(observation, click));
        // Do not recheck locking here: binding priority 99 can explicitly clear it.
        if (!click.cancelled) manager.clickSlot(syncId, click.slotId, click.button, SlotActionType.valueOf(click.type.name()), player);
    }

    /** Before native dropSelectedItem splits/removes a stack or sends its packet. */
    public static boolean cancelSelectedDrop() {
        if (!installed()) return false;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return false;
        InventoryEvents.C04532 drop = events().post(InventoryEvents.C04532.class,
                () -> new InventoryEvents.C04532(InventoryMinecraftContext.capture(client),
                        InventoryItemStack.wrap(client.player.getMainHandStack())));
        return drop != null && drop.cancelled;
    }

    private static void updateSearch(MinecraftClient client) {
        inventory().search.onC04420(InventoryMinecraftContext.onSkyblock(client),
                client.currentScreen instanceof HandledScreen<?>, client.currentScreen instanceof InventorySearchScreen);
    }

    /** HandledScreen.render RETURN has restored its container translation. */
    public static void renderContainer(HandledScreen<?> screen, DrawContext context, int mouseX, int mouseY) {
        if (!installed() || MinecraftClient.getInstance().currentScreen != screen) return;
        MinecraftClient client = MinecraftClient.getInstance();
        renderSlotFeatures(context, mouseX, mouseY);
        updateSearch(client);
        if (inventory().search.overlayActive()) {
            try (MinecraftSearchBackend backend = new MinecraftSearchBackend(client, context)) {
                inventory().search.render(backend.canvas(InventoryMinecraftContext.PORTABLE_VERSION),
                        new InventoryNativeInput(client, screen), context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        client.getWindow().getScaleFactor(), "Search inventory...", mouseX, mouseY);
            }
            if (renderedOverlay == screen) overlayFrames++;
            else { renderedOverlay = screen; overlayFrames = 1; }
        }
    }

    public static void renderSlotFeatures(DrawContext context, int mouseX, int mouseY) {
        if (!installed()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        try (MinecraftInventoryCanvas canvas = new MinecraftInventoryCanvas(client, context)) {
            canvas.translate(0, 0, 200);
            events().post(InventoryEvents.C04424.class, () -> new InventoryEvents.C04424(
                    InventoryMinecraftContext.capture(client), canvas, InventoryMinecraftContext.colors(client),
                    new InventoryNativeInput(client, null), new InventoryMod.Mouse(mouseX, mouseY, 1.0, 1, context.getScaledWindowHeight())));
        }
    }

    /** Container-local coordinates, inside vanilla's slot pose at Z=100. */
    public static void renderSlot(DrawContext context, Slot slot) {
        if (!installed()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        InventoryEvents.C04416 overlay = events().post(InventoryEvents.C04416.class,
                () -> new InventoryEvents.C04416(InventoryMinecraftContext.onSkyblock(client),
                        InventoryItemStack.wrap(slot.getStack()), InventoryMinecraftContext.colors(client)));
        if (overlay != null && overlay.overlay != null) {
            context.getMatrices().push();
            try {
                context.getMatrices().translate(0, 0, 200);
                context.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, overlay.overlay);
            } finally { context.getMatrices().pop(); }
        }
    }

    /** InGameHud.renderHotbar RETURN, following vanilla visibility/spectator gates. */
    public static void renderHotbar(DrawContext context, RenderTickCounter counter) {
        if (!installed()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.player.isSpectator()) return;
        ItemStack offhand = client.player.getOffHandStack();
        try (MinecraftInventoryCanvas canvas = new MinecraftInventoryCanvas(client, context)) {
            events().post(InventoryEvents.C04485.class, () -> new InventoryEvents.C04485(
                    InventoryMinecraftContext.capture(client), canvas, InventoryMinecraftContext.colors(client),
                    context.getScaledWindowWidth() / 2 - 91, context.getScaledWindowHeight() - 22, true, offhand.isEmpty()));
        }
    }

    public static void openSearch(HandledScreen<?> parent) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!installed() || client.player == null || client.currentScreen != parent
                || client.player.currentScreenHandler != parent.getScreenHandler()
                || !inventory().search.enabled(InventoryMinecraftContext.onSkyblock(client))) return;
        transferringParent = parent;
        try { client.setScreen(new InventorySearchScreen(parent)); }
        finally { transferringParent = null; }
    }

    public static boolean transferring(HandledScreen<?> screen) { return transferringParent == screen; }

    /** The accepted shared cursor dependency owns the timeout and activation. */
    public static boolean preserveCursor() { return installed() && inventory().preserveCursor(); }

    public static void screenClosed() {
        if (!installed()) return;
        events().post(InventoryEvents.C04410.class, InventoryEvents.C04410::new);
        inventory().search.onClose();
    }
}
