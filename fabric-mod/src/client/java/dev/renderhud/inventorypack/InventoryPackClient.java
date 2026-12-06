package dev.renderhud.inventorypack;

import dev.renderhud.inventorypack.inventory.InventoryHooks;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.render.InventoryPackHud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/** Separate entrypoint: existing RenderHudClient and its unrelated modules keep their own lifecycles. */
public final class InventoryPackClient implements ClientModInitializer {
    private static boolean installed;

    @Override public void onInitializeClient() {
        if (installed) return;
        MinecraftClient client = MinecraftClient.getInstance();
        InventoryPackRuntime runtime = InventoryPackRuntime.initialize(client);
        if (!runtime.initialized()) throw new IllegalStateException("Inventory/Pack lifecycle did not initialize");

        InventoryHooks.install();
        FabricPackOrganizerScreen.install();
        KeyBinding settings = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Inventory / Pack settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_I, "Render HUD"));
        runtime.keys().refresh();
        ClientTickEvents.END_CLIENT_TICK.register(current -> {
            if (!runtime.initialized()) return;
            runtime.tick();
            while (settings.wasPressed()) {
                if (current.currentScreen == null) runtime.openSettings(null);
            }
        });
        HudRenderCallback.EVENT.register((draw, counter) -> {
            if (runtime.initialized()) InventoryPackHud.render(draw, counter);
        });
        ClientPlayConnectionEvents.JOIN.register((handler, sender, current) -> runtime.joined(handler));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, current) -> runtime.disconnected());
        ClientLifecycleEvents.CLIENT_STOPPING.register(current -> runtime.stop());
        installed = true;
    }
}
