package dev.lunarmodules.render;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Fixtures from C_04309 bytecode and C_04338/C_02748/C_02046 operand constants. */
public final class SharedHudTest {
    public static void main(String[] args) {
        anchors();
        positions();
        textGeometry();
        spacingAndScale();
        absoluteFontCoordinates();
        brackets();
        colors();
        animatedBorder();
        frameCacheAndGates();
        failures();
        System.out.println("SharedHudTest: PASS (anchors, persistence, scalar/multiline geometry, border, brackets, colors, restoration)");
    }
    private static void anchors() {
        float[][] expected = {{2, 2}, {480, 2}, {958, 2}, {2, 290}, {480, 290}, {958, 290},
                {2, 578}, {490, 578}, {470, 578}, {958, 578}};
        int index = 0;
        for (Anchor a : Anchor.values()) {
            HudPlacement p = HudPlacement.calculate(a, 1000, 600, 40, 20, 0, 0, 1);
            eq(expected[index][0], p.x()); eq(expected[index++][1], p.y());
            check(Anchor.fromId(a.id()) == a);
        }
        check(Anchor.fromId("TOP_LEFT") == null);
        HudPlacement fps = HudPlacement.calculate(Anchor.TOP_LEFT, 1000, 600, 56, 18, 70, 46, 2.5f);
        eq(75, fps.screenX()); eq(51, fps.screenY());
        HudPlacement right = HudPlacement.calculate(Anchor.BOTTOM_RIGHT, 1000, 600, 40, 20, 10, -5, 1);
        eq(968, right.x()); eq(573, right.y());
        HudPlacement tie = new HudPlacement(-0.25f, 0.25f, 1, 1, 1).pixelAligned(2);
        eq(0, tie.x()); eq(0.5f, tie.y());
    }
    private static void positions() {
        HudSettings s = settings();
        s.x = 70; s.y = 46;
        HudPositionState state = new HudPositionState(s);
        eq(140, ((Number) state.properties(s).get("x")).floatValue());
        eq(70, ((Number) state.save(s).get("x")).floatValue());
        state.load(s, Map.of());
        eq(0, s.x); eq(0, s.y); check(state.save(s).isEmpty());
        state.load(s, Map.of("position", "bad", "x", -4, "y", 6));
        check(s.anchor == Anchor.TOP_LEFT); eq(-4, s.x); eq(6, s.y);
        state.resetOffsets(s); eq(70, s.x); eq(46, s.y);
    }
    private static void textGeometry() {
        Recorder c = new Recorder();
        HudSettings s = settings();
        TextHudRenderer r = new TextHudRenderer();
        var l = r.render(c, s, "123 FPS", 320, 240);
        check(l.text().equals("123 FPS")); eq(56, l.placement().width()); eq(18, l.placement().height());
        eq(7, l.textX()); eq(5.5744686f, l.textY());
        check(c.fills.size() == 1); check(c.depth == 0);
        s.border = true;
        c.fills.clear(); r.render(c, s, "123 FPS", 320, 240);
        check(c.fills.size() == 5);
        float[] border = c.fills.get(1); eq(1, border[0]); eq(1, border[1]); eq(58, border[2]); eq(1, border[3]);
        s.staticBackgroundWidthOverride = text -> false;
        s.staticBackgroundHeightOverride = false;
        l = r.measure(c, s, "123 FPS", 320, 240);
        eq(50, l.placement().width()); eq(17, l.placement().height());
        s.staticBackgroundWidthOverride = null; s.staticBackgroundHeightOverride = null;
        var lines = r.renderLines(c, s, List.of("A", "BB"), 320, 240);
        eq(0, lines.firstY()); eq(10, lines.step()); eq(22, lines.textX().get(1));
        check(r.render(c, s, "", 320, 240) == null);
    }
    private static void brackets() {
        Recorder c = new Recorder(); HudSettings s = settings(); s.background = false;
        s.textColor = 0xFF112233; s.bracketColor = 0xFF445566;
        var l = new TextHudRenderer().render(c, s, "A", 320, 240);
        check(l.text().equals("[A]")); eq(18, l.placement().width()); eq(9, l.placement().height());
        check(c.texts.equals(List.of("[", "A", "]")));
        check(c.colors.equals(List.of(0xFF445566, 0xFF112233, 0xFF445566)));
        eq(2, c.textXs.get(0)); eq(8, c.textXs.get(1)); eq(14, c.textXs.get(2));
        c.texts.clear(); c.textXs.clear(); c.extraAdvance = 0.25f;
        new TextHudRenderer().render(c, s, "§aAB", 320, 240);
        check(c.texts.equals(List.of("[", "§aAB", "]")));
        eq(2, c.textXs.get(0)); eq(8.25f, c.textXs.get(1)); eq(32.5f, c.textXs.get(2));
    }
    private static void absoluteFontCoordinates() {
        Recorder c = new Recorder(); c.glyphWidth = 9.125f;
        HudSettings s = settings(); s.x = 99.001f;
        var layout = new TextHudRenderer().render(c,s,"A",320,240);
        // Source operand order: (101.001f + 56f/2f) - 9.125f/2f.
        // Translating a locally centered value instead gives 124.4384994506836f.
        check(Float.floatToIntBits(c.textXs.get(0)) == Float.floatToIntBits(124.43850708007812f));
        eq(0,c.pushX); eq(0,c.pushY);
        eq(101.001f,layout.placement().x());
    }
    private static void spacingAndScale() {
        // Original C_04309 formulas evaluated in screen coordinates at scale 1.5,
        // viewport 1920x1080, size 64x20, signed offsets (-10,+17).
        float[][] screen = {{-7,20},{902,20},{1811,20},{-7,542},{902,542},{1811,542},
                {-7,1064},{899,1064},{905,1064},{1811,1064}};
        int i = 0;
        for (Anchor anchor : Anchor.values()) {
            HudPlacement p = HudPlacement.calculate(anchor,1920,1080,64,20,-10,17,1.5f);
            eq(screen[i][0],p.screenX()); eq(screen[i++][1],p.screenY());
            eq(96,p.screenWidth()); eq(30,p.screenHeight());
        }
        HudPlacement odd = HudPlacement.calculate(Anchor.MIDDLE_CENTER,1919,1079,63,19,0,0,2);
        eq(896.5f,odd.screenX()); eq(520.5f,odd.screenY());
        Recorder c = new Recorder(); HudSettings s = settings(); TextHudRenderer r = new TextHudRenderer();
        s.textAlignment = TextAlignment.LEFT; eq(4,r.measure(c,s,"AB",320,240).textX());
        s.textAlignment = TextAlignment.CENTER; eq(22,r.measure(c,s,"AB",320,240).textX());
        s.textAlignment = TextAlignment.RIGHT; eq(40,r.measure(c,s,"AB",320,240).textX());
        s.staticBackgroundWidth = false;
        var dynamic = r.measure(c,s,"AB",320,240);
        eq(20,dynamic.placement().width()); eq(4,dynamic.textX());
        s.background = false; s.brackets = false;
        var plain = r.measure(c,s,"AB",320,240);
        eq(12,plain.placement().width()); eq(9,plain.placement().height()); eq(0,plain.textX());
        s.background = true; s.staticBackgroundWidth = true;
        var lines = r.renderLines(c,s,List.of("A","BB"),320,240);
        eq(46,lines.textX().get(0)); eq(40,lines.textX().get(1)); eq(10,lines.step());
    }
    private static void colors() {
        Recorder c = new Recorder(); HudSettings s = settings();
        List<Float> positions = new ArrayList<>();
        s.backgroundColorEffect = position -> { positions.add(position); return -1; };
        new TextHudRenderer().render(c, s, "A", 320, 240);
        // m_12801 uses width in its last argument, so BOTH samples are x+y+width.
        check(positions.equals(List.of(60.0f, 60.0f)));
        ChromaColor shift = new ChromaColor(ChromaColor.Type.SHIFT, 1, 1, 1, 1, 320, 240, () -> 0L);
        check(shift.at(0) == 0xFFFF0000); check(shift.at(400) == shift.at(0));
        ChromaColor wave = new ChromaColor(ChromaColor.Type.WAVE, 1, 1, 1, 1, 320, 240, () -> 0L);
        // phase=(560-60)*2e7/1e10=1.0 => red
        check(wave.at(60) == 0xFFFF0000);
        s.textColor = 0; s.backgroundColorEffect = null;
        c.colors.clear(); new TextHudRenderer().render(c, s, "A", 320, 240);
        check(c.colors.equals(List.of(0x04000000)));
    }
    private static void failures() {
        Recorder c = new Recorder(); c.fail = true;
        try { new TextHudRenderer().render(c, settings(), "A", 320, 240); throw new AssertionError(); }
        catch (IllegalStateException expected) { check(c.depth == 0); }
    }
    private static void animatedBorder() {
        Recorder c = new Recorder(); HudSettings s = settings(); s.border = true;
        List<Float> sampled = new ArrayList<>();
        int[] corners = {0xFF102030, 0xFF405060, 0xFF708090, 0xFFA0B0C0};
        s.borderColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { sampled.add(position); return corners[sampled.size() - 1]; }
        };
        new TextHudRenderer().render(c, s, "A", 320, 240);
        // C_02748.m_12807 bounds use b, while C_02046.m_09606 expands geometry by 2b.
        check(sampled.equals(List.of(22.0f, 79.0f, 60.0f, 3.0f)));
        check(c.gradients.size() == 5);
        check(java.util.Arrays.equals(c.gradients.get(1), new int[]{corners[0], corners[1], corners[1], corners[0]}));
        check(java.util.Arrays.equals(c.gradients.get(2), new int[]{corners[3], corners[2], corners[2], corners[3]}));
        check(java.util.Arrays.equals(c.gradients.get(3), new int[]{corners[0], corners[0], corners[3], corners[3]}));
        check(java.util.Arrays.equals(c.gradients.get(4), new int[]{corners[1], corners[1], corners[2], corners[2]}));
        eq(1, c.fills.get(1)[0]); eq(1, c.fills.get(1)[1]); eq(58, c.fills.get(1)[2]);
        sampled.clear(); s.x = -1.9f; s.y = -1.8f;
        new TextHudRenderer().render(new Recorder(), s, "A", 320, 240);
        // C_02748 first stores the four expanded bounds, then adds each pair.
        // Chaining all additions would make the first sample 18.299999237060547f.
        float[] fractional = {18.30000114440918f,75.30000305175781f,56.29999923706055f,-0.6999999284744263f};
        for (int i = 0; i < fractional.length; i++) {
            check(Float.floatToIntBits(sampled.get(i)) == Float.floatToIntBits(fractional[i]));
        }
    }
    private static void frameCacheAndGates() {
        HudSettings s = settings(); s.anchor = Anchor.BOTTOM_RIGHT;
        Recorder c = new Recorder(); TextHudRenderer r = new TextHudRenderer();
        var first = r.render(c, s, "A", 1000, 600);
        eq(998, first.placement().x()); eq(598, first.placement().y());
        var second = r.render(c, s, "A", 1000, 600);
        eq(942, second.placement().x()); eq(580, second.placement().y());
        s.backgroundWidth = 80;
        var changed = r.render(c, s, "A", 1000, 600);
        eq(942, changed.placement().x()); eq(80, changed.placement().width());
        eq(918, r.render(c, s, "A", 1000, 600).placement().x());
        s.setBackgroundSize(100, 30);
        var optionChanged = r.render(c, s, "A", 1000, 600);
        eq(898, optionChanged.placement().x()); eq(568, optionChanged.placement().y());
        HudSettings loaded = settings(); loaded.anchor = Anchor.BOTTOM_RIGHT;
        loaded.setBackgroundSize(90, 22);
        var loadedFrame = r.render(c, loaded, "A", 1000, 600);
        eq(908, loadedFrame.placement().x()); eq(576, loadedFrame.placement().y());
        var debug = new HudRenderGate.Frame(true, true, false, false, false, false, false, false, false, true);
        check(HudRenderGate.frameAllowed(debug));
        check(!HudRenderGate.moduleAllowed(debug, true, false, true));
        check(HudRenderGate.moduleAllowed(debug, true, true, true));
        var hidden = new HudRenderGate.Frame(false, false, false, true, false, false, false, false, false, true);
        check(!HudRenderGate.frameAllowed(hidden));
        var preview = new HudRenderGate.Frame(false, false, false, false, false, true, true, true, true, true);
        check(HudRenderGate.frameAllowed(preview));
        check(!HudRenderGate.moduleAllowed(preview, true, false, false));
        check(HudRenderGate.moduleAllowed(preview, true, false, true));
        check(!HudRenderGate.rendererAllowed(preview, false, true));
        check(HudRenderGate.rendererAllowed(preview, true, true));
    }
    private static HudSettings settings() { return new HudSettings(0, 0, Anchor.TOP_LEFT, new HudSize(10, 18, 30, 10, 56, 100)); }
    private static void check(boolean value) { if (!value) throw new AssertionError(); }
    private static void eq(float expected, float actual) { if (Math.abs(expected - actual) > 0.00001f) throw new AssertionError(expected + " != " + actual); }
    private static final class Recorder implements HudCanvas {
        int depth; boolean fail; float extraAdvance, glyphWidth = 6, pushX, pushY;
        List<float[]> fills = new ArrayList<>(); List<String> texts = new ArrayList<>();
        List<Integer> colors = new ArrayList<>(); List<Float> textXs = new ArrayList<>();
        List<int[]> gradients = new ArrayList<>();
        public float textWidth(String text) { return text.length() * glyphWidth; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; pushX=x; pushY=y; }
        public void pop() { depth--; }
        public void fill(float x, float y, float width, float height, int argb) { fills.add(new float[]{x, y, width, height}); }
        public void gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) {
            gradients.add(new int[]{tl, tr, br, bl}); fill(x, y, width, height, tl);
        }
        public float drawText(String text, float x, float y, int color, boolean shadow) {
            return HudCanvas.super.drawText(text, x, y, color, shadow) + extraAdvance;
        }
        public void text(String value, float x, float y, int color, boolean shadow) {
            if (fail) throw new IllegalStateException("fixture draw failure");
            texts.add(value); colors.add(color); textXs.add(x);
        }
    }
}
