package dev.renderhud.deobfuscated.movement;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.modules.freelook.CameraInput.Key;
import dev.lunarmodules.modules.togglesneak.ToggleSneak;
import dev.lunarmodules.modules.togglesneak.ToggleSneakHud;
import dev.lunarmodules.modules.togglesneak.HudConfiguration;
import dev.renderhud.core.LunarTranslations;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Mutable settings shells adapt the accepted immutable option records to root's settings editor. */
final class ToggleSneakBridge implements ModuleBridge {
    public static final class Options {
        public boolean enabled = true;
        public boolean toggleSprint = true;
        public boolean sprintKeybindOverride;
        public Key keybindSprint = Key.KEY_NONE;
        public boolean toggleSneak;
        public boolean sneakKeybindOverride;
        public Key keybindSneak = Key.KEY_NONE;
        public boolean toggleSneakContainer;
        public boolean flyBoost = true;
        public int flyBoostAmount = 4;
        public boolean doubleTap = true;
    }
    public static final class HudOptions {
        public boolean iconMode;
        public String sprintingText = "";
        public String sneakingText = "";
        public String flyingText = "";
        public boolean showRidingText = true;
        public boolean descendingText = true;
    }
    public static final class ColorOptions {
        public boolean chroma;
        public int chromaSpeed = 40;
        public ChromaColor.Type chromaType = ChromaColor.Type.WAVE;
    }

    private final Options options = new Options();
    private final HudOptions hud = new HudOptions();
    private final Map<String, ColorOptions> colors = new LinkedHashMap<>();
    private final ToggleSneak module;
    private MovementBinding sprintBinding, sneakBinding;
    private int previousBackgroundWidth = 56, previousBackgroundHeight = 18;
    String lastRenderedText = "";
    long renderedFrames;

    ToggleSneakBridge(boolean deferredBindingApplication) {
        module = new ToggleSneak(new ToggleSneak.Version(deferredBindingApplication), System::currentTimeMillis);
        for (String id : List.of("textColor", "bracketColor", "backgroundColor", "borderColor"))
            colors.put(id, new ColorOptions());
    }
    void installBindings() {
        sprintBinding = new MovementBinding(this, "Toggle Sprint override (portable)", Key.KEY_NONE,
                () -> options.keybindSprint, key -> options.keybindSprint = key);
        sneakBinding = new MovementBinding(this, "Toggle Sneak override (portable)", Key.KEY_NONE,
                () -> options.keybindSneak, key -> options.keybindSneak = key);
    }
    boolean bindingChanged(net.minecraft.client.option.KeyBinding binding, net.minecraft.client.util.InputUtil.Key key) {
        return sprintBinding.changed(binding, key) || sneakBinding.changed(binding, key);
    }
    ToggleSneak module() { return module; }
    public String id() { return "toggle-sneak"; }
    public String sourceId() { return ToggleSneak.ID; }
    public Object settings() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("movement", options); result.put("hud", hud);
        result.put("display", module.hud().hudSettings()); result.put("colors", colors);
        return result;
    }
    public boolean enabled() { return module.enabled(); }
    public void enabled(boolean value) { options.enabled = value; module.setEnabled(value); }
    public String limitations() {
        return "Native sprint/sneak input, container policy, creative flight and child HUD. External replay/server predicates need a provider; doubleTap has no recovered consumer. See movement/README.md.";
    }
    public List<Action> actions() {
        return List.of(new Action("Open Minecraft Controls", MovementModules::openControls));
    }
    @Override public void changed() {
        MovementKeys.nativeKey(options.keybindSprint); MovementKeys.nativeKey(options.keybindSneak);
        var updated = new ToggleSneak.Settings(options.toggleSprint, options.sprintKeybindOverride,
                new ToggleSneak.Key(options.keybindSprint.name()), options.toggleSneak, options.sneakKeybindOverride,
                new ToggleSneak.Key(options.keybindSneak.name()), options.toggleSneakContainer,
                options.flyBoost, options.flyBoostAmount, options.doubleTap);
        var updatedHud = new ToggleSneakHud.Settings(hud.iconMode, hud.sprintingText, hud.sneakingText,
                hud.flyingText, hud.showRidingText, hud.descendingText);
        var display = module.hud().hudSettings();
        if (!Float.isFinite(display.scale) || display.scale < .25f || display.scale > 5f)
            throw new IllegalArgumentException("HUD scale outside .25..5");
        if (display.backgroundWidth < 50 || display.backgroundWidth > 80 || display.backgroundHeight < 10 || display.backgroundHeight > 22)
            throw new IllegalArgumentException("HUD background size outside 50..80 by 10..22");
        if (!Float.isFinite(display.borderThickness) || display.borderThickness < .5f || display.borderThickness > 3f)
            throw new IllegalArgumentException("HUD border thickness outside .5..3");
        Objects.requireNonNull(display.anchor); Objects.requireNonNull(display.textAlignment);
        Map<String, HudConfiguration.ColorOption> updatedColors = new LinkedHashMap<>();
        colors.forEach((id, color) -> {
            int value = switch (id) {
                case "textColor" -> display.textColor;
                case "bracketColor" -> display.bracketColor;
                case "backgroundColor" -> display.backgroundColor;
                case "borderColor" -> display.borderColor;
                default -> throw new IllegalArgumentException(id);
            };
            updatedColors.put(id, new HudConfiguration.ColorOption(value, color.chroma, color.chromaSpeed, color.chromaType));
        });
        module.updateSettings(updated); module.setEnabled(options.enabled); module.hud().updateSettings(updatedHud);
        module.hud().configuration().setScaleOption(display.scale);
        updatedColors.forEach(module.hud().configuration()::setColor);
        if (display.backgroundWidth != previousBackgroundWidth || display.backgroundHeight != previousBackgroundHeight) {
            module.hud().setBackgroundSize(display.backgroundWidth, display.backgroundHeight);
            previousBackgroundWidth = display.backgroundWidth; previousBackgroundHeight = display.backgroundHeight;
        }
        if (sprintBinding != null) sprintBinding.apply();
        if (sneakBinding != null) sneakBinding.apply();
    }
    @Override public JsonObject save() {
        JsonObject result = new JsonObject();
        result.add("movement", PortableSettings.save(options));
        result.add("hud", PortableSettings.save(hud));
        result.add("display", PortableSettings.save(module.hud().hudSettings()));
        JsonObject colorValues = new JsonObject();
        colors.forEach((id, color) -> colorValues.add(id, PortableSettings.save(color)));
        result.add("colors", colorValues);
        return result;
    }
    @Override public void load(JsonObject values) {
        if (values.has("movement")) PortableSettings.load(options, values.getAsJsonObject("movement"));
        if (values.has("hud")) PortableSettings.load(hud, values.getAsJsonObject("hud"));
        if (values.has("display")) PortableSettings.load(module.hud().hudSettings(), values.getAsJsonObject("display"));
        if (values.has("colors")) PortableSettings.load(colors, values.getAsJsonObject("colors"));
        changed();
    }
    @Override public void render(MinecraftClient client, DrawContext draw, RenderTickCounter counter) {
        if (!MovementModules.ready() || client.player == null || client.world == null) return;
        module.hud().configuration().colorContext(draw.getScaledWindowWidth(), draw.getScaledWindowHeight(),
                () -> MovementModules.observations().hudNanoseconds());
        HudRenderGate.Frame frame = MovementModules.observations().hudFrame(client);
        try (Canvas canvas = new Canvas(draw)) {
            var layout = module.hud().render(canvas, new MovementGame(client),
                    (path, key, arguments) -> LunarTranslations.apply(LunarTranslations.segments(
                            InventorySettingsLabels.translate(path + "." + key, key)), arguments),
                    frame, MovementModules.observations().toggleHudVisible(), draw.getScaledWindowWidth(), draw.getScaledWindowHeight());
            if (ModuleEvidence.enabled()) {
                lastRenderedText = layout == null ? "" : layout.text();
                if (layout != null) renderedFrames++;
            }
        }
    }

    @Override public dev.renderhud.deobfuscated.editor.PortableHudEditor hudEditor() {
        return (client, draw, counter) -> {
            var display = module.hud().hudSettings();
            if (!display.enabled) return List.of();
            module.hud().configuration().colorContext(draw.getScaledWindowWidth(), draw.getScaledWindowHeight(),
                    () -> MovementModules.observations().hudNanoseconds());
            var frame = new HudRenderGate.Frame(false, false, true, false, true, true, false, false, false, true);
            try (Canvas canvas = new Canvas(draw)) {
                var layout = module.hud().render(canvas, new MovementGame(client),
                        (path, key, arguments) -> LunarTranslations.apply(LunarTranslations.segments(
                                InventorySettingsLabels.translate(path + "." + key, key)), arguments),
                        frame, true, draw.getScaledWindowWidth(), draw.getScaledWindowHeight());
                return dev.renderhud.deobfuscated.editor.PortableHudEditor.painted("hud", layout == null ? null : layout.placement(),
                        dev.renderhud.deobfuscated.editor.PortableHudEditor.hud(display));
            }
        };
    }

    private static final class Canvas extends PortableDrawContext implements ToggleSneakHud.Canvas {
        Canvas(DrawContext draw) { super(draw); }
        public double sourceTextureZ() { return MovementModules.observations().hudTextureZ(); }
        public boolean sourceTexturePipelinePredicate() { return MovementModules.observations().hudTexturePipelinePredicate(); }
        public void texturedQuad(ToggleSneakHud.TextureQuad quad) {
            texturedQuad(quad.resource(), quad.vertices().stream().map(vertex -> new TextureVertex(
                    vertex.x(), vertex.y(), vertex.z(), vertex.u(), vertex.v(), vertex.argb())).toList());
        }
    }
}
