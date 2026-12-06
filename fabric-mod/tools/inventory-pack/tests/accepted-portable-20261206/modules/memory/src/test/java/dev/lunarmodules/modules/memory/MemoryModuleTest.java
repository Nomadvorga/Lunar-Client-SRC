package dev.lunarmodules.modules.memory;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Fixtures from Memory.C_03207 and the original renderer javap kept in reference/. */
public final class MemoryModuleTest {
    private static int checks;
    private static final long MIB = 1048576L;

    public static void main(String[] args) {
        defaults();
        formatsAndArithmetic();
        replayAndThresholds();
        renderingPolicies();
        selectedColorEffects();
        rightAnchorAcrossFramesAndUsageColorToggles();
        System.out.println("MemoryModuleTest: " + checks + " checks passed");
    }

    private static MemoryModule module() {
        // Test-only identity translation; production requires the real module-info provider.
        return new MemoryModule((id, key, value) -> value);
    }

    private static void defaults() {
        MemoryModule module = module();
        MemoryModule.Settings settings = module.settings();
        equal("MEMORY", module.getId());
        equal("memory", MemoryModule.MODULE_ID);
        equal(List.of("displayMode", "colorBasedOnUsage", "lowMemColor", "medMemColor", "highMemColor"), MemoryModule.OPTION_KEYS);
        equal(MemoryModule.DisplayMode.PERCENTAGE, settings.displayMode);
        equal("percentage", MemoryModule.DisplayMode.PERCENTAGE.id());
        equal("megabytes", MemoryModule.DisplayMode.MEGABYTES.id());
        equal("gigabytes", MemoryModule.DisplayMode.GIGABYTES.id());
        equal(false, settings.colorBasedOnUsage);
        equal(-65536, settings.lowMemColor);
        equal(-256, settings.medMemColor);
        equal(-16711936, settings.highMemColor);
        equal(false, settings.hud.enabled);
        equal(-10.0f, settings.hud.x);
        equal(50.0f, settings.hud.y);
        equal(Anchor.TOP_RIGHT, settings.hud.anchor);
        equal(46, MemoryModule.SIZE.minWidth());
        equal(56, settings.hud.backgroundWidth);
        equal(18, settings.hud.backgroundHeight);
        equal(true, settings.hud.staticBackgroundWidth); // Stored option still defaults true.
        equal(false, settings.hud.staticBackgroundWidthOverride.test("anything"));
        equal(true, settings.isStaticBackgroundWidthOptionHidden());
        equal(true, settings.isBackgroundWidthOptionHidden());
        equal(false, settings.isTextColorOptionHidden());
        equal(0, module.lastUsagePercentage());
    }

    private static void formatsAndArithmetic() {
        MemoryModule module = module();
        equal("49%", module.value(new MemoryModule.Inputs(50, 1, 100), Locale.US));
        equal("33%", module.value(new MemoryModule.Inputs(1, 0, 3), Locale.US));
        equal("-33%", module.value(new MemoryModule.Inputs(0, 1, 3), Locale.US));
        equal("120%", module.value(new MemoryModule.Inputs(120, 0, 100), Locale.US));
        equal("-1%", module.value(new MemoryModule.Inputs(Long.MAX_VALUE, 0, 100), Locale.US));
        module.settings().displayMode = MemoryModule.DisplayMode.MEGABYTES;
        equal("1/8 MB", module.value(new MemoryModule.Inputs(2 * MIB + 17, MIB, 8 * MIB + 42), Locale.US));
        equal("0/1 MB", module.value(new MemoryModule.Inputs(0, MIB - 1, MIB + 1), Locale.US));
        module.settings().displayMode = MemoryModule.DisplayMode.GIGABYTES;
        equal("1.25/8.00 GB", module.value(new MemoryModule.Inputs(1342177280L, 0, 8589934592L), Locale.US));
        equal("1,25/8,00 GB", module.value(new MemoryModule.Inputs(1342177280L, 0, 8589934592L), Locale.GERMANY));
        Locale oldLocale = Locale.getDefault(Locale.Category.FORMAT);
        try {
            Locale.setDefault(Locale.Category.FORMAT, Locale.US);
            equal("1.25/8.00 GB", module.value(new MemoryModule.Inputs(1342177280L, 0, 8589934592L)));
            Locale.setDefault(Locale.Category.FORMAT, Locale.GERMANY);
            equal("1,25/8,00 GB", module.value(new MemoryModule.Inputs(1342177280L, 0, 8589934592L)));
        } finally {
            Locale.setDefault(Locale.Category.FORMAT, oldLocale);
        }
        for (MemoryModule.DisplayMode mode : MemoryModule.DisplayMode.values()) {
            module.settings().displayMode = mode;
            boolean threw = false;
            try { module.value(new MemoryModule.Inputs(100, 0, 0), Locale.US); }
            catch (ArithmeticException expected) { threw = true; }
            equal(true, threw); // All modes calculate integer percentage before formatting.
        }
    }

    private static void replayAndThresholds() {
        List<String> calls = new ArrayList<>();
        MemoryModule.Settings settings = new MemoryModule.Settings();
        settings.colorBasedOnUsage = true;
        int[] replay = {75};
        MemoryModule module = new MemoryModule(settings, (id, key, value) -> {
            calls.add(id + "/" + key + "=" + value);
            return replay[0];
        }, (id, key, value) -> {
            calls.add(id + "/" + key + "(" + value + ")");
            return "memory:" + value;
        });
        equal("memory:75%", module.value(new MemoryModule.Inputs(1, 0, 8), Locale.US));
        equal(List.of("MEMORY/memory=12", "MEMORY/memory(75%)"), calls);
        equal(-65536, module.textColor());
        settings.displayMode = MemoryModule.DisplayMode.MEGABYTES;
        equal("memory:1/8 MB", module.value(new MemoryModule.Inputs(MIB, 0, 8 * MIB), Locale.US));
        equal(75, module.lastUsagePercentage());
        equal(-65536, module.textColor()); // Color uses replay percentage; text uses live bytes.
        settings.displayMode = MemoryModule.DisplayMode.GIGABYTES;
        equal("memory:1.00/8.00 GB", module.value(new MemoryModule.Inputs(1024 * MIB, 0, 8192 * MIB), Locale.US));

        int[][] fixtures = {{-1, -16711936}, {0, -16711936}, {49, -16711936},
                {50, -256}, {74, -256}, {75, -65536}, {100, -65536}, {101, -65536}};
        for (int[] fixture : fixtures) {
            replay[0] = fixture[0];
            module.value(new MemoryModule.Inputs(1, 0, 8), Locale.US);
            equal(fixture[1], module.textColor());
        }
        equal(true, settings.isTextColorOptionHidden());
        settings.colorBasedOnUsage = false;
        settings.hud.textColor = 0xff314159;
        equal(0xff314159, module.textColor());
    }

    private static void renderingPolicies() {
        MemoryModule module = module();
        RecordingCanvas canvas = new RecordingCanvas();
        equal(null, module.renderCached(canvas, 320, 240));
        module.settings().hud.backgroundWidth = 62;
        TextHudRenderer.Layout layout = module.render(canvas, new MemoryModule.Inputs(1, 0, 2), Locale.US, 320, 240);
        equal("50%", layout.text());
        equal(26.0f, layout.placement().width()); // 3 glyphs * 6 + original background padding 8.
        equal(18.0f, layout.placement().height());
        equal(1, canvas.fills.size());
        equal(26.0f, canvas.fills.get(0).width);
        equal(true, module.settings().hud.staticBackgroundWidth); // Painting did not rewrite persisted config.
        module.settings().displayMode = MemoryModule.DisplayMode.MEGABYTES;
        canvas = new RecordingCanvas();
        layout = module.render(canvas, new MemoryModule.Inputs(MIB, 0, 8 * MIB), Locale.US, 320, 240);
        equal(44.0f, layout.placement().width()); // "1/8 MB": 6 glyphs * 6 + 8.
        module.settings().hud.staticBackgroundHeight = false;
        canvas = new RecordingCanvas();
        equal(17.0f, module.renderCached(canvas, 320, 240).placement().height());

        module.settings().hud.background = false;
        module.settings().hud.bracketColor = 0xff112233;
        module.settings().colorBasedOnUsage = true;
        module.settings().lowMemColor = 0xffaa0011;
        canvas = new RecordingCanvas();
        layout = module.render(canvas, new MemoryModule.Inputs(7 * MIB, 0, 8 * MIB), Locale.US, 320, 240);
        equal("[7/8 MB]", layout.text());
        equal(48.0f, layout.placement().width());
        equal(0, canvas.fills.size());
        equal("[7/8 MB]", canvas.texts.stream().map(DrawnText::text).reduce("", String::concat));
        equal(0xff112233, canvas.texts.get(0).color);
        equal(0xff112233, canvas.texts.get(canvas.texts.size() - 1).color);
        equal(true, canvas.texts.stream().filter(text -> text.text.equals("7/8 MB")).allMatch(text -> text.color == 0xffaa0011));
        equal(0, canvas.depth);
    }

    private static void selectedColorEffects() {
        MemoryModule module = module();
        MemoryModule.Settings settings = module.settings();
        HudColor regular = position -> 0xff010203;
        settings.hud.textColorEffect = regular;
        settings.colorBasedOnUsage = true;
        RecordingCanvas canvas = new RecordingCanvas();
        module.render(canvas, new MemoryModule.Inputs(75, 0, 100), Locale.US, 320, 240);
        equal(-65536, canvas.texts.get(0).color); // Ordinary textColorEffect must be ignored.
        settings.lowMemColorEffect = position -> 0xff223344;
        canvas = new RecordingCanvas();
        module.renderCached(canvas, 320, 240);
        equal(0xff223344, canvas.texts.get(0).color);
        equal(regular, settings.hud.textColorEffect);
        settings.medMemColorEffect = position -> 0xff445566;
        canvas = new RecordingCanvas();
        module.render(canvas, new MemoryModule.Inputs(50, 0, 100), Locale.US, 320, 240);
        equal(0xff445566, canvas.texts.get(0).color);
        settings.highMemColorEffect = new HudColor() {
            public int at(float position) { return 0xff778899; }
            public boolean animated() { return true; }
        };
        canvas = new RecordingCanvas();
        module.render(canvas, new MemoryModule.Inputs(49, 0, 100), Locale.US, 320, 240);
        equal(3, canvas.texts.size()); // Animated provider follows original per-glyph drawing.
        equal(true, canvas.texts.stream().allMatch(text -> text.color == 0xff778899));
        settings.colorBasedOnUsage = false;
        canvas = new RecordingCanvas();
        module.renderCached(canvas, 320, 240);
        equal(0xff010203, canvas.texts.get(0).color);
    }

    private static void rightAnchorAcrossFramesAndUsageColorToggles() {
        MemoryModule module = module();
        MemoryModule.Settings settings = module.settings();
        settings.colorBasedOnUsage = true;
        settings.hud.textColor = 0xff314159;
        settings.hud.textColorEffect = position -> 0xff010203;
        settings.medMemColorEffect = position -> 0xff445566;

        // C_04309.m_24295 calculates placement before C_04338.m_15191 updates size.
        // At vw=320, scale=1, offsetX=-10, TOP_RIGHT x is 308 - PREVIOUS width.
        // The first width is zero, then each frame carries the preceding measured size.
        RecordingCanvas canvas = new RecordingCanvas();
        TextHudRenderer.Layout layout = module.render(canvas, new MemoryModule.Inputs(1, 0, 2), Locale.US, 320, 240);
        frame(308.0f, 26.0f, layout, canvas); // "50%": new width 26, previous width 0.
        equal(0xff445566, canvas.texts.get(0).color);
        canvas = new RecordingCanvas();
        frame(282.0f, 26.0f, module.renderCached(canvas, 320, 240), canvas);
        canvas = new RecordingCanvas();
        frame(282.0f, 26.0f, module.renderCached(canvas, 320, 240), canvas);

        settings.displayMode = MemoryModule.DisplayMode.MEGABYTES;
        canvas = new RecordingCanvas();
        layout = module.render(canvas, new MemoryModule.Inputs(MIB, 0, 8 * MIB), Locale.US, 320, 240);
        frame(282.0f, 44.0f, layout, canvas); // "1/8 MB": place using prior width 26.
        canvas = new RecordingCanvas();
        frame(264.0f, 44.0f, module.renderCached(canvas, 320, 240), canvas);

        settings.colorBasedOnUsage = false;
        settings.displayMode = MemoryModule.DisplayMode.GIGABYTES;
        canvas = new RecordingCanvas();
        layout = module.render(canvas, new MemoryModule.Inputs(1024 * MIB, 0, 8192 * MIB), Locale.US, 320, 240);
        frame(264.0f, 80.0f, layout, canvas); // "1.00/8.00 GB": retain prior width 44.
        equal(0xff010203, canvas.texts.get(0).color);

        settings.colorBasedOnUsage = true;
        settings.displayMode = MemoryModule.DisplayMode.PERCENTAGE;
        canvas = new RecordingCanvas();
        layout = module.render(canvas, new MemoryModule.Inputs(9, 0, 100), Locale.US, 320, 240);
        frame(228.0f, 20.0f, layout, canvas); // "9%": retain prior width 80 across toggle.
        equal(-16711936, canvas.texts.get(0).color);
        canvas = new RecordingCanvas();
        frame(288.0f, 20.0f, module.renderCached(canvas, 320, 240), canvas);
        settings.colorBasedOnUsage = false;
        canvas = new RecordingCanvas();
        frame(288.0f, 20.0f, module.renderCached(canvas, 320, 240), canvas);
        equal(0xff010203, canvas.texts.get(0).color);
        settings.colorBasedOnUsage = true;
        canvas = new RecordingCanvas();
        frame(288.0f, 20.0f, module.renderCached(canvas, 320, 240), canvas);
        equal(-16711936, canvas.texts.get(0).color);
        equal(0xff314159, settings.hud.textColor);
        equal(0xff010203, settings.hud.textColorEffect.at(0));
    }

    private static void frame(float expectedX, float expectedWidth, TextHudRenderer.Layout layout, RecordingCanvas canvas) {
        equal(expectedX, layout.placement().x());
        equal(52.0f, layout.placement().y());
        equal(expectedWidth, layout.placement().width());
        equal(1, canvas.pushes.size());
        equal(0.0f, canvas.pushes.get(0).x());
        equal(0.0f, canvas.pushes.get(0).y());
        equal(1.0f, canvas.pushes.get(0).scale());
        equal(1, canvas.texts.size());
        float textWidth = canvas.textWidth(layout.text());
        // C_04338.m_19110 preserves x + width/2 - textWidth/2 operation order.
        equal(expectedX + expectedWidth / 2.0f - textWidth / 2.0f, canvas.texts.get(0).x());
        float relativeBaseline = 18.0f / 1.88f - 9.0f / 2.0f + 0.5f;
        equal(52.0f + relativeBaseline, canvas.texts.get(0).y());
        // Layout helpers remain relative, although actual font calls are absolute.
        equal(expectedWidth / 2.0f - textWidth / 2.0f, layout.textX());
        equal(relativeBaseline, layout.textY());
        equal(0, canvas.depth);
    }

    private static void equal(Object expected, Object actual) {
        checks++;
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }

    private record DrawnText(String text, int color, float x, float y) {}
    private record Fill(float width, float height, int color) {}
    private record Push(float x, float y, float scale) {}

    private static final class RecordingCanvas implements HudCanvas {
        final List<DrawnText> texts = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        final List<Push> pushes = new ArrayList<>();
        int depth;
        public float textWidth(String text) { return text.length() * 6.0f; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; pushes.add(new Push(x, y, scale)); }
        public void pop() { if (--depth < 0) throw new AssertionError("Unbalanced pop"); }
        public void fill(float x, float y, float width, float height, int argb) { fills.add(new Fill(width, height, argb)); }
        public void text(String text, float x, float y, int argb, boolean shadow) { texts.add(new DrawnText(text, argb, x, y)); }
    }
}
