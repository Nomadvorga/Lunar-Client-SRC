package dev.renderhud.deobfuscated.hud;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.keystrokes.KeyAnimations;
import dev.lunarmodules.modules.keystrokes.Keystrokes;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerModelPart;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public final class KeystrokesBridge implements ModuleBridge, Keystrokes.Input, KeyAnimations.RenderServices {
    private static final KeystrokesBridge INSTANCE = new KeystrokesBridge();
    private static final Gson GSON = new Gson();
    private final Keystrokes module = new Keystrokes();
    private final ArrayDeque<Long> leftClicks = new ArrayDeque<>(), rightClicks = new ArrayDeque<>();
    private final Random random = new Random();
    public static final class SettingsView {
        public final Keystrokes.Settings owner;
        public final Map<String, Keystrokes.Child> children = new LinkedHashMap<>();
        SettingsView(Keystrokes value) { owner = value.settings; }
    }
    private final SettingsView view = new SettingsView(module);
    public static KeystrokesBridge instance() { return INSTANCE; }
    public Keystrokes module() { return module; }
    public String id() { return "keystrokes"; }
    public String sourceId() { return Keystrokes.ID; }
    public Object settings() {
        view.children.clear();
        for (var key : Keystrokes.Key.values()) view.children.put(key.name(), module.child(key));
        for (var child : module.customChildren()) view.children.put("CUSTOM_" + child.number, child);
        return view;
    }
    public List<Action> actions() { return List.of(new Action("Custom key children", () -> {
        var client = MinecraftClient.getInstance();
        client.setScreen(new HudCollectionScreen(client.currentScreen, "Custom key children", () ->
                module.customChildren().stream().map(child -> new HudCollectionScreen.Row(child.id(), child.customKey,
                        List.of(new Action("Bind", () -> client.setScreen(new KeyCaptureScreen(client.currentScreen, (key, modifiers) -> {
                            child.customKey = key; dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(this);
                        }))), new Action(child.enabled ? "Hide" : "Show", () -> {
                            child.enabled = !child.enabled; dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(this);
                        }), new Action("Delete", () -> {
                            module.removeCustom(child); dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(this);
                        })))).toList(),
                List.of(new Action("Add key", () -> { module.addCustom(); dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(this); }))));
    })); }
    public boolean enabled() { return module.settings.enabled; }
    public void enabled(boolean value) { module.settings.enabled = value; }
    public JsonObject save() { return GSON.toJsonTree(module.save()).getAsJsonObject(); }
    public void load(JsonObject config) { module.load(GSON.fromJson(config, new TypeToken<Map<String, Object>>() {}.getType())); }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        try (var canvas = new HudModuleCanvas(context)) {
            var result = module.renderAtViewport(canvas, this, this, Keystrokes.HUD_COLORS, System.currentTimeMillis(),
                    System.nanoTime(), random, context.getScaledWindowWidth(), context.getScaledWindowHeight(), client.getWindow().getScaleFactor());
            HudEvidenceScenes.rendered(id(), result);
        }
    }
    @Override public PortableHudEditor hudEditor() {
        return (client, context, counter) -> {
            try (var canvas = new HudModuleCanvas(context)) {
                var layout = module.renderAtViewport(canvas, this, this, Keystrokes.HUD_COLORS,
                        System.currentTimeMillis(), System.nanoTime(), random, context.getScaledWindowWidth(),
                        context.getScaledWindowHeight(), client.getWindow().getScaleFactor());
                List<PortableHudEditor.Feature> features = new ArrayList<>();
                if (module.settings.keystrokesMode == Keystrokes.Mode.GROUPED) {
                    HudPlacement origin = module.lastParentPlacement();
                    if (origin == null || layout.width() <= 0 || layout.height() <= 0) return List.of();
                    var settings = module.settings;
                    var binding = PortableHudEditor.binding(
                            () -> new PortableHudEditor.State(settings.position, settings.x, settings.y, settings.scale, settings.enabled),
                            (anchor, x, y) -> { settings.position = anchor; settings.x = x; settings.y = y; },
                            value -> settings.scale = value, this::enabled);
                    features.add(new PortableHudEditor.Feature("group",
                            new HudPlacement(origin.x(), origin.y(), settings.scale, layout.width(), layout.height()), binding));
                } else {
                    for (Keystrokes.Box box : layout.boxes()) {
                        if (!box.visible()) continue;
                        Keystrokes.Child child = child(box.id());
                        if (child == null) continue;
                        var binding = PortableHudEditor.binding(
                                () -> new PortableHudEditor.State(child.position, child.x, child.y, child.scale, child.enabled),
                                (anchor, x, y) -> { child.position = anchor; child.x = x; child.y = y; },
                                value -> child.scale = value, value -> child.enabled = value);
                        features.addAll(PortableHudEditor.painted(child.id(),
                                new HudPlacement(box.x(), box.y(), child.scale, box.width(), box.height()), binding));
                    }
                }
                return List.copyOf(features);
            }
        };
    }
    private Keystrokes.Child child(String id) {
        for (Keystrokes.Key key : Keystrokes.Key.values()) {
            Keystrokes.Child child = module.child(key);
            if (child.id().equals(id)) return child;
        }
        for (Keystrokes.Child child : module.customChildren()) if (child.id().equals(id)) return child;
        return null;
    }
    public void disconnected() { leftClicks.clear(); rightClicks.clear(); }
    public static void mouseButton(int button, int action) {
        if (action != GLFW.GLFW_PRESS) return;
        var client = MinecraftClient.getInstance();
        if (client.currentScreen != null || client.player == null) return;
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) { INSTANCE.clicksPerSecond(true); INSTANCE.leftClicks.addLast(System.nanoTime()); }
        if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) { INSTANCE.clicksPerSecond(false); INSTANCE.rightClicks.addLast(System.nanoTime()); }
    }
    public Keystrokes.Binding binding(Keystrokes.Key key) {
        var options = MinecraftClient.getInstance().options;
        KeyBinding value = switch (key) {
            case W -> options.forwardKey; case A -> options.leftKey; case S -> options.backKey; case D -> options.rightKey;
            case SPACE -> options.jumpKey; case MOUSE1 -> options.attackKey; case MOUSE2 -> options.useKey;
        };
        return new Keystrokes.Binding(value.getBoundKeyTranslationKey(), value.getBoundKeyLocalizedText().getString(), value.getTranslationKey());
    }
    public Keystrokes.Binding customBinding(String customKey) {
        if (customKey == null || customKey.equals("KEY_NONE")) return null;
        String id = customKey.startsWith("key.") ? customKey : "key.keyboard." + customKey.replaceFirst("^KEY_", "").toLowerCase(Locale.ROOT);
        try {
            InputUtil.Key key = InputUtil.fromTranslationKey(id);
            if (key.equals(InputUtil.UNKNOWN_KEY)) return null;
            return new Keystrokes.Binding(key.getTranslationKey(), key.getLocalizedText().getString(), customKey);
        } catch (IllegalArgumentException unknown) { return null; }
    }
    public boolean physicalPressed(String physicalKey) {
        InputUtil.Key key = InputUtil.fromTranslationKey(physicalKey);
        long window = MinecraftClient.getInstance().getWindow().getHandle();
        return switch (key.getCategory()) {
            case MOUSE -> GLFW.glfwGetMouseButton(window, key.getCode()) == GLFW.GLFW_PRESS;
            case KEYSYM -> key.getCode() != GLFW.GLFW_KEY_UNKNOWN && GLFW.glfwGetKey(window, key.getCode()) == GLFW.GLFW_PRESS;
            case SCANCODE -> {
                boolean down = false;
                for (int code = GLFW.GLFW_KEY_SPACE; code <= GLFW.GLFW_KEY_LAST; code++)
                    if (GLFW.glfwGetKeyScancode(code) == key.getCode()) { down = GLFW.glfwGetKey(window, code) == GLFW.GLFW_PRESS; break; }
                yield down;
            }
        };
    }
    public boolean screenOpen() { return MinecraftClient.getInstance().currentScreen != null; }
    public boolean interceptPressed(String description, boolean value) { return value; }
    public int clicksPerSecond(boolean left) {
        var values = left ? leftClicks : rightClicks;
        long cutoff = System.nanoTime() - 1_000_000_000L;
        while (!values.isEmpty() && values.getFirst() < cutoff) values.removeFirst();
        return values.size();
    }
    public String translatedMouseLabel(boolean left) { return left ? "LMB" : "RMB"; }
    public String cpsLabel() { return "CPS"; }
    public void triangle(HudCanvas canvas, float x1, float y1, float x2, float y2, float x3, float y3, int argb) {
        var first = new PortableDrawContext.ColorVertex(x1, y1, 0, argb);
        var second = new PortableDrawContext.ColorVertex(x2, y2, 0, argb);
        var third = new PortableDrawContext.ColorVertex(x3, y3, 0, argb);
        ((PortableDrawContext) canvas).colorQuad(List.of(first, second, third, third));
    }
    public void rounded(HudCanvas canvas, float x, float y, float width, float height, float radius, int argb) {
        ((PortableDrawContext) canvas).rounded(x, y, width, height, radius, argb);
    }
    public String skin() { var player = MinecraftClient.getInstance().player; return player == null ? null : player.getSkinTextures().texture().toString(); }
    public boolean showHat() { var player = MinecraftClient.getInstance().player; return player != null && player.isPartVisible(PlayerModelPart.HAT); }
    public void texture(HudCanvas canvas, String resource, float x, float y, float width, float height,
                        float minU, float minV, float maxU, float maxV) {
        ((PortableDrawContext) canvas).textureRegion(resource, x, y, width, height, minU, minV, maxU, maxV, -1);
    }
    public String limitations() { return "Physical rebound keyboard/mouse inputs, live CPS, all nineteen recovered animations, player skin/hat and source persistence are adapted. Original key-name enum and native font equivalence remain boundaries."; }
}
