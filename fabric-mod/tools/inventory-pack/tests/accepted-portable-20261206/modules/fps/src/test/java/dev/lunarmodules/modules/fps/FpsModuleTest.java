package dev.lunarmodules.modules.fps;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Standalone fixtures derived from Fps.java and the original supplier bytecode. */
public final class FpsModuleTest {
    private static int checks;

    public static void main(String[] args) {
        defaults();
        supplierAndReplay();
        rendering();
        invalidValues();
        System.out.println("FpsModuleTest: " + checks + " checks passed");
    }

    private static FpsModule.TranslationProvider fixtureTranslations() {
        // Test-only translations: production always receives the caller's real localization service.
        return (module, key, fps) -> switch (key) {
            case "fps" -> fps + " FPS";
            case "reverse" -> "FPS " + fps;
            default -> throw new AssertionError(key);
        };
    }

    private static void defaults() {
        FpsModule module = new FpsModule(fixtureTranslations());
        FpsModule.Settings settings = module.settings();
        equal("FPS", module.getId());
        equal("fps", FpsModule.MODULE_ID);
        equal(List.of("reverseOrder"), FpsModule.OPTION_KEYS);
        equal(false, settings.reverseOrder);
        equal(false, settings.hud.enabled);
        equal(70.0f, settings.hud.x);
        equal(46.0f, settings.hud.y);
        equal(Anchor.TOP_LEFT, settings.hud.anchor);
        equal(1.0f, settings.hud.scale);
        equal(true, settings.hud.background);
        equal(true, settings.hud.brackets);
        equal(true, settings.hud.staticBackgroundWidth);
        equal(true, settings.hud.staticBackgroundHeight);
        equal(56, settings.hud.backgroundWidth);
        equal(18, settings.hud.backgroundHeight);
        equal(false, settings.hud.border);
        equal(true, settings.hud.textShadow);
        equal(-1, settings.hud.textColor);
        equal(-1, settings.hud.bracketColor);
        equal(1862270976, settings.hud.backgroundColor);
        equal(-1627389952, settings.hud.borderColor);
        equal(0.5f, settings.hud.borderThickness);
        equal(50, FpsModule.SIZE.minWidth());
        equal(62, FpsModule.SIZE.maxWidth());
    }

    private static void supplierAndReplay() {
        FpsModule.Settings settings = new FpsModule.Settings();
        List<String> calls = new ArrayList<>();
        FpsModule module = new FpsModule(settings, (id, key, value) -> {
            calls.add(id + "/" + key + "=" + value);
            // Bytecode selects the template before interception. A reentrant provider must
            // therefore only affect the NEXT frame's template.
            settings.reverseOrder = true;
            return -17;
        }, (id, key, value) -> {
            calls.add(id + "/" + key + "(" + value + ")");
            return key + ":" + value;
        });
        equal("fps:-17", module.value(new FpsModule.Inputs(240)));
        equal(List.of("FPS/fps=240", "FPS/fps(-17)"), calls);
        calls.clear();
        equal("reverse:-17", module.value(() -> new FpsModule.Inputs(Integer.MAX_VALUE)));
        equal(List.of("FPS/fps=2147483647", "FPS/reverse(-17)"), calls);
        equal(-17, module.lastFps());
        RecordingCanvas canvas = new RecordingCanvas();
        module.renderCached(canvas, 320, 240);
        equal(2, calls.size());

        FpsModule live = new FpsModule(fixtureTranslations());
        equal("0 FPS", live.value(new FpsModule.Inputs(0)));
        equal("-2147483648 FPS", live.value(new FpsModule.Inputs(Integer.MIN_VALUE)));
        live.settings().reverseOrder = true;
        equal("FPS 144", live.value(new FpsModule.Inputs(144)));
    }

    private static void rendering() {
        FpsModule module = new FpsModule(fixtureTranslations());
        RecordingCanvas canvas = new RecordingCanvas();
        equal(null, module.renderCached(canvas, 320, 240));
        equal(0, canvas.depth);
        TextHudRenderer.Layout layout = module.render(canvas, new FpsModule.Inputs(240), 320, 240);
        equal("240 FPS", layout.text());
        equal(56.0f, layout.placement().width());
        equal(18.0f, layout.placement().height());
        equal(1, canvas.fills.size());
        equal("240 FPS", canvas.joinedText());
        equal(0, canvas.depth);
        equal(true, canvas.texts.stream().allMatch(text -> text.shadow));

        module.settings().hud.background = false;
        module.settings().hud.bracketColor = 0xff123456;
        module.settings().hud.textColor = 0xffabcdef;
        module.settings().hud.textShadow = false;
        canvas = new RecordingCanvas();
        layout = module.renderCached(canvas, 320, 240);
        equal("[240 FPS]", layout.text());
        equal(54.0f, layout.placement().width());
        equal(9.0f, layout.placement().height());
        equal(0, canvas.fills.size());
        equal("[240 FPS]", canvas.joinedText());
        equal(0xff123456, canvas.texts.get(0).color);
        equal(0xff123456, canvas.texts.get(canvas.texts.size() - 1).color);
        equal(true, canvas.texts.stream().filter(text -> text.text.equals("240 FPS")).allMatch(text -> text.color == 0xffabcdef));
        equal(true, canvas.texts.stream().noneMatch(text -> text.shadow));
        equal(0, canvas.depth);

        module.settings().hud.brackets = false;
        canvas = new RecordingCanvas();
        equal("240 FPS", module.renderCached(canvas, 320, 240).text());
        equal("240 FPS", canvas.joinedText());
    }

    private static void invalidValues() {
        FpsModule empty = new FpsModule((id, key, value) -> "");
        RecordingCanvas canvas = new RecordingCanvas();
        equal(null, empty.render(canvas, new FpsModule.Inputs(120), 320, 240));
        equal(0, canvas.fills.size());
        equal(0, canvas.texts.size());
        FpsModule absent = new FpsModule((id, key, value) -> null);
        equal(null, absent.render(canvas, new FpsModule.Inputs(120), 320, 240));
    }

    private static void equal(Object expected, Object actual) {
        checks++;
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private record DrawnText(String text, int color, boolean shadow) {}
    private record Fill(float x, float y, float width, float height, int color) {}

    private static final class RecordingCanvas implements HudCanvas {
        final List<DrawnText> texts = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        int depth;

        public float textWidth(String text) { return text.length() * 6.0f; }
        public float fontHeight() { return 9.0f; }
        public void push(float x, float y, float scale) { depth++; }
        public void pop() { if (--depth < 0) throw new AssertionError("Unbalanced pop"); }
        public void fill(float x, float y, float width, float height, int argb) { fills.add(new Fill(x, y, width, height, argb)); }
        public void text(String text, float x, float y, int argb, boolean shadow) { texts.add(new DrawnText(text, argb, shadow)); }
        String joinedText() { return texts.stream().map(DrawnText::text).reduce("", String::concat); }
    }
}
