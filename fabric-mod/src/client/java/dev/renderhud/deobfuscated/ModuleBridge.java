package dev.renderhud.deobfuscated;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

/** One real native adapter around a readable module; source presence alone does not register a bridge. */
public interface ModuleBridge {
    record Action(String label, Runnable run) {}
    String id();
    String sourceId();
    Object settings();
    boolean enabled();
    void enabled(boolean value);
    default String limitations() { return "Original-client runtime/pixel equivalence has not been established."; }
    /** Nonempty when a source preference is retained but the host cannot apply it. */
    default String settingUnavailableReason(String path) { return ""; }
    /** Runtime domains such as locally loaded game modes are supplied by their owner. */
    default java.util.List<String> settingChoices(String path) { return java.util.List.of(); }
    default void tick(MinecraftClient client) {}
    default void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {}
    default void disconnected() {}
    default void changed() {}
    default java.util.List<Action> actions() { return java.util.List.of(); }
    default JsonObject save() { return PortableSettings.save(settings()); }
    default void load(JsonObject values) { PortableSettings.load(settings(), values); changed(); }
    /** Optional typed previews and live placement mutations for the movement editor. */
    default dev.renderhud.deobfuscated.editor.PortableHudEditor hudEditor() {
        return dev.renderhud.deobfuscated.editor.PortableHudEditors.forBridge(this);
    }
    /** HUD dispatcher entry point: a movement-screen provider paints once, in its own screen phase. */
    default void renderHud(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!(client.currentScreen instanceof dev.renderhud.deobfuscated.editor.PortableHudEditor.Host)
                || hudEditor() == dev.renderhud.deobfuscated.editor.PortableHudEditor.NONE) render(client, context, counter);
    }
}
