package dev.lunarmodules.modules.totemcounter;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import static dev.lunarmodules.modules.totemcounter.TotemCounterModule.*;

/** Fixed source-derived fixtures; no game classes or native renderer execute. */
public final class PortableHudColorsTest {
    private static final Pattern FORMATTING = Pattern.compile("(?i)§[0-9A-FK-OR]");
    private static int checks;
    private static void eq(Object expected, Object actual) {
        checks++;
        if (!expected.equals(actual)) throw new AssertionError(expected + " != " + actual);
    }
    private static void unsupported(Runnable operation) {
        checks++;
        try { operation.run(); }
        catch (UnsupportedOperationException expected) { return; }
        throw new AssertionError("Missing native primitive must fail explicitly");
    }
    private record Quad(float left, float top, float right, float bottom,
                        int tl, int tr, int br, int bl, boolean diagonal) {}
    private record Draw(String value, float x, float y, int argb, boolean shadow) {}
    private record Vector(float x, float y, float z) {}
    private record RichDraw(Component value, float x, float y, int argb, boolean shadow) {}
    private static class RecordingCanvas implements Canvas {
        final List<Quad> quads = new ArrayList<>();
        final List<Draw> draws = new ArrayList<>();
        final List<RichDraw> richDraws = new ArrayList<>();
        final List<Component> serialized = new ArrayList<>();
        final List<Vector> translates = new ArrayList<>(), scales = new ArrayList<>();
        final List<String> operations = new ArrayList<>();
        float richWidth = 60.5f, legacyWidth = 7.25f, fontHeight = 9.25f;
        int pushes, pops;
        public float textWidth(Component value) { operations.add("richWidth"); return richWidth; }
        public float fontHeight() { return fontHeight; }
        // Test fixture serialization is intentionally owned by this font adapter.
        // It proves the module never calls plainText to invent opaque styles.
        public String legacyString(Component value) { serialized.add(value); return "§lAB"; }
        public float stringWidth(String value) { operations.add("stringWidth:" + value); return legacyWidth; }
        public float drawLegacyString(String value, float x, float y, int argb, boolean shadow) {
            draws.add(new Draw(value, x, y, argb, shadow));
            int length = FORMATTING.matcher(value).replaceAll("").length();
            // Fractional, rounded endpoints deliberately differ from stringWidth.
            return (float) Math.floor(x) + length * 3.25f + (shadow ? 1 : 0);
        }
        public void push() { pushes++; operations.add("push"); }
        public void pop() { pops++; operations.add("pop"); }
        public void translate(float x, float y, float z) { translates.add(new Vector(x, y, z)); }
        public void scale(float x, float y, float z) { scales.add(new Vector(x, y, z)); }
        public void fill(float x, float y, float width, float height, int argb) {
            quads.add(new Quad(x, y, x + width, y + height, argb, argb, argb, argb, false));
        }
        public void gradient(float left, float top, float right, float bottom,
                             int tl, int tr, int br, int bl, boolean diagonal) {
            quads.add(new Quad(left, top, right, bottom, tl, tr, br, bl, diagonal));
        }
        public void component(Component value, float x, float y, int argb, boolean shadow) {
            richDraws.add(new RichDraw(value, x, y, argb, shadow));
        }
        public void legacyComponent(Component value, float x, float y, int argb, boolean shadow) {
            operations.add("legacyComponent");
        }
        public void beginItemLighting() { operations.add("lighting:on"); }
        public void item(Item item, int x, int y) { operations.add("item:" + item + ":" + x + ":" + y); }
        public void endItemLightingAndResetColor() { operations.add("lighting:off"); }
    }
    private static final class Samples implements HudColor {
        final List<Float> positions = new ArrayList<>();
        final boolean animated;
        final int[] colors;
        Samples(boolean animated, int... colors) { this.animated = animated; this.colors = colors; }
        public boolean animated() { return animated; }
        public int at(float position) {
            int index = positions.size(); positions.add(position);
            return colors[index % colors.length];
        }
    }

    private static void background() {
        Samples effect = new Samples(true, 0x01020304, 0x50607080);
        PortableHudColors colors = new PortableHudColors(effect, null, null, null);
        RecordingCanvas canvas = new RecordingCanvas();
        colors.background(canvas, -1, 10.25f, 20.5f, 64, 18.75f);
        eq(List.of(94.75f, 94.75f), effect.positions);
        eq(List.of(new Quad(10.25f, 20.5f, 74.25f, 39.25f,
                0x01020304, 0x50607080, 0x50607080, 0x01020304, true)), canvas.quads);
        // Preserve the two source additions, not 2 * origin or height for endpoint 2.
        effect.positions.clear();
        colors.background(new RecordingCanvas(), -1, 16777216f, -16777216f, 1, 3);
        eq(List.of(0f, 1f), effect.positions);
        RecordingCanvas reversed = new RecordingCanvas();
        colors.background(reversed, -1, 10, 20, -4, -7);
        eq(6f, reversed.quads.get(0).left()); eq(13f, reversed.quads.get(0).top());
        eq(10f, reversed.quads.get(0).right()); eq(20f, reversed.quads.get(0).bottom());
        RecordingCanvas constant = new RecordingCanvas();
        new PortableHudColors(null, null, null, null).background(constant, 0x00010203, 1, 2, 3, 4);
        eq(0x00010203, constant.quads.get(0).tl()); // No font alpha floor on geometry.
    }

    private static void border() {
        int c0 = 0x10203040, c1 = 0x50607080, c2 = 0x90a0b0c0, c3 = 0xd0e0f000;
        Samples effect = new Samples(true, c0, c1, c2, c3);
        PortableHudColors colors = new PortableHudColors(null, effect, null, null);
        RecordingCanvas canvas = new RecordingCanvas();
        // Sampling source deliberately differs from the rendered rectangle.
        colors.border(canvas, -1, 10.25f, 20.5f, 24, 24, .75f,
                new HudBounds(100.25f, 200.5f, 64, 18.75f));
        eq(List.of(319.5f, 385f, 364.75f, 299.25f), effect.positions);
        eq(List.of(
                new Quad(8.75f, 19f, 35.75f, 20.5f, c0, c1, c1, c0, true),
                new Quad(8.75f, 44.5f, 35.75f, 46f, c3, c2, c2, c3, true),
                new Quad(8.75f, 20.5f, 10.25f, 44.5f, c0, c0, c3, c3, true),
                new Quad(34.25f, 20.5f, 35.75f, 44.5f, c1, c1, c2, c2, true)), canvas.quads);
        // Static m_12807 uses configured get(), rather than sampling an effect.
        Samples disabled = new Samples(false, -1);
        RecordingCanvas solid = new RecordingCanvas();
        new PortableHudColors(null, disabled, null, null).border(solid, 0x01020304, 10.25f, 20.5f, 24, 24, .75f);
        eq(List.of(), disabled.positions); eq(4, solid.quads.size());
        eq(0x01020304, solid.quads.get(0).tl());
        eq(19f, solid.quads.get(0).top()); eq(35.75f, solid.quads.get(0).right());
    }

    private static void iconText() {
        Samples effect = new Samples(true, 0x00010203, 0x03040506);
        PortableHudColors colors = new PortableHudColors(null, null, effect, null);
        RecordingCanvas shadow = new RecordingCanvas();
        eq(16.25f, colors.drawIconText(shadow, "§aA§lB", 10.5f, 20.25f, -1, true));
        eq(List.of(30.75f, 33.5f), effect.positions);
        eq(List.of(new Draw("A", 10.5f, 20.25f, 0x04010203, true),
                new Draw("B", 13.25f, 20.25f, 0x04040506, true)), shadow.draws);
        effect.positions.clear();
        RecordingCanvas noShadow = new RecordingCanvas();
        eq(16.25f, colors.drawIconText(noShadow, "§aA§lB", 10.5f, 20.25f, -1, false));
        eq(List.of(30.75f, 33.5f), effect.positions);
        eq(false, noShadow.draws.get(0).shadow());
        eq(13.25f, noShadow.draws.get(1).x());
        Samples staticColor = new Samples(false, 0x05010203);
        PortableHudColors staticColors = new PortableHudColors(null, null, staticColor, null);
        RecordingCanvas whole = new RecordingCanvas();
        eq(17.5f, staticColors.drawIconText(whole, "§aA§lB", 10.5f, 20.25f, -1, true));
        eq(List.of(new Draw("§aA§lB", 10.5f, 20.25f, 0x05010203, true)), whole.draws);
        eq(List.of(30.75f), staticColor.positions);
        RecordingCanvas fallback = new RecordingCanvas();
        PortableHudColors noEffects = new PortableHudColors(null, null, null, null);
        noEffects.drawIconText(fallback, "A", 0, 0, 0x00010203, false);
        noEffects.drawIconText(fallback, "A", 0, 0, 0x04010203, false);
        eq(0x04010203, fallback.draws.get(0).argb()); eq(0x04010203, fallback.draws.get(1).argb());
        int samplesBefore = effect.positions.size();
        RecordingCanvas nullText = new RecordingCanvas();
        eq(1.25f, colors.drawIconText(nullText, null, 1.25f, 5, -1, true));
        eq(1.25f, colors.drawIconText(nullText, "", 1.25f, 5, -1, true));
        eq(List.of(), nullText.draws); eq(samplesBefore, effect.positions.size());
        RecordingCanvas utf16 = new RecordingCanvas();
        colors.drawIconText(utf16, "§a§L§z\ud83d\ude00", 0, 0, -1, false);
        eq(List.of("§", "z", "\ud83d", "\ude00"), utf16.draws.stream().map(Draw::value).toList());
        Component opaque = () -> { throw new AssertionError("Opaque rich styles must not be approximated"); };
        RecordingCanvas nativeComponent = new RecordingCanvas();
        colors.iconCount(nativeComponent, opaque, 0, 0, -1, false);
        eq(List.of(opaque), nativeComponent.serialized);
        eq(List.of("A", "B"), nativeComponent.draws.stream().map(Draw::value).toList());
    }

    private static void chroma() {
        long[] clock = {0};
        HudColor shift = new ChromaColor(ChromaColor.Type.SHIFT, 1, 0, 1, 1, 100, 25, () -> clock[0]);
        PortableHudColors colors = new PortableHudColors(shift, shift, shift, shift);
        RecordingCanvas canvas = new RecordingCanvas();
        colors.background(canvas, -1, 5, 10, 60, 18);
        eq(0x00ff0000, canvas.quads.get(0).tl());
        colors.drawIconText(canvas, "AB", 10.5f, 20.25f, -1, true);
        eq(2, canvas.draws.size()); eq(0x04ff0000, canvas.draws.get(0).argb());
        clock[0] = 2_500_000_000L;
        eq(0x80ff00, colors.bracketRgb(-1));
        RecordingCanvas later = new RecordingCanvas();
        colors.drawIconText(later, "A", 0, 0, -1, false);
        eq(0x0480ff00, later.draws.get(0).argb());
        HudColor wave = new ChromaColor(ChromaColor.Type.WAVE, 1, .5f, 1, 1, 100, 25, () -> 0);
        RecordingCanvas moving = new RecordingCanvas();
        new PortableHudColors(wave, null, null, null).background(moving, -1, 5, 10, 60, 18);
        eq(0x7fff9900, moving.quads.get(0).tl());
    }

    private static void placement() {
        TotemCounterModule module = new TotemCounterModule(() -> true);
        module.settings().enabled = true;
        HudSettings hud = module.hudSettings(); hud.border = true;
        Player player = new Player(UUID.randomUUID(), new Inventory(List.of(new Stack(Item.TOTEM_OF_UNDYING, 3)), List.of(), List.of()));
        Samples border = new Samples(true, 0xff000000, 0xff112233, 0xff445566, 0xff778899);
        Samples text = new Samples(true, 0x00abcdef);
        PortableHudColors colors = new PortableHudColors(null, border, text, null);
        RecordingCanvas icon = new RecordingCanvas();
        HudResult result = module.render(icon, new HudFrame(10.25f, 20.5f, 1.5f, player), colors);
        eq(24f, result.width()); eq(24f, result.height());
        eq(List.of(new Vector(1.5f, 1.5f, 1)), icon.scales);
        eq(List.of(new Vector(14.25f, 24, 0), new Vector(0, 0, 500)), icon.translates);
        eq(3, icon.pushes); eq(3, icon.pops);
        eq(false, icon.operations.contains("richWidth")); eq(true, icon.operations.contains("stringWidth:§lAB"));
        eq(new Draw("A", 25f, 34.25f, 0x04abcdef, true), icon.draws.get(0));
        eq(new Draw("B", 28.25f, 34.25f, 0x04abcdef, true), icon.draws.get(1));
        eq(List.of(54.75f, 79.75f, 54.75f, 29.75f), border.positions);
        eq(9.25f, icon.quads.get(1).left()); eq(19.5f, icon.quads.get(1).top());
        eq(35.25f, icon.quads.get(1).right());
        eq(0, icon.richDraws.size());
        eq(true, icon.operations.indexOf("lighting:on") < icon.operations.indexOf("item:TOTEM_OF_UNDYING:0:0"));

        // Rich text: exact component width/absolute position; text chroma is ignored.
        hud.iconMode = false; border.positions.clear(); text.positions.clear();
        RecordingCanvas rich = new RecordingCanvas(); rich.richWidth = 41.75f;
        module.render(rich, new HudFrame(10.25f, 20.5f, 1.5f, player), colors);
        eq(21.375f, rich.richDraws.get(0).x());
        eq(20.5f + (18 / 1.88f - 9.25f / 2 + .5f), rich.richDraws.get(0).y());
        eq(-1, rich.richDraws.get(0).argb()); eq(true, rich.richDraws.get(0).shadow());
        eq(List.of(), rich.serialized); eq(List.of(), rich.draws); eq(List.of(), rich.translates);
        eq(List.of(), text.positions);
        // Width/height must be the current 64x18 text bounds, not the previous 24x24 icon.
        eq(List.of(48.75f, 113.75f, 94.75f, 29.75f), border.positions);
        eq(1, rich.pushes); eq(1, rich.pops);
        RecordingCanvas fractional = new RecordingCanvas(); fractional.fontHeight = 9.3f;
        module.render(fractional, new HudFrame(10.25f, .1f, 1.5f, player), colors);
        // This differs by one float ULP if y is added before the source's parentheses.
        eq(5.5244675f, fractional.richDraws.get(0).y());

        hud.background = false;
        Samples brackets = new Samples(true, 0x00123456, 0x00765432);
        RecordingCanvas bracketed = new RecordingCanvas();
        HudResult bracketResult = module.render(bracketed, new HudFrame(10.25f, 20.5f, 1.5f, player),
                new PortableHudColors(null, null, text, brackets));
        Composite value = (Composite) bracketResult.value();
        eq(List.of(0f, 0f), brackets.positions);
        eq(0x123456, ((Text) value.children().get(0)).runs().get(0).rgb());
        eq(0x765432, ((Text) value.children().get(2)).runs().get(0).rgb());
        eq(List.of(), text.positions); eq(-1, bracketed.richDraws.get(0).argb());
        eq(List.of(), bracketed.translates); eq(List.of(), bracketed.quads);
        eq(9.25f, bracketResult.height()); eq(60.5f, bracketResult.width());
        hud.enabled = false;
        RecordingCanvas hidden = new RecordingCanvas();
        eq(false, module.render(hidden, new HudFrame(0, 0, 1, player), colors).visible());
        eq(List.of(), hidden.operations);
    }

    private static void missingPrimitives() {
        // Default gradient supports only a genuinely uniform quad.
        Canvas basic = new Canvas() {
            public float textWidth(Component v) { return 0; }
            public float fontHeight() { return 9; }
            public void push() {} public void pop() {}
            public void translate(float x, float y, float z) {} public void scale(float x, float y, float z) {}
            public void fill(float x, float y, float w, float h, int color) {}
            public void component(Component v, float x, float y, int c, boolean s) {}
            public void legacyComponent(Component v, float x, float y, int c, boolean s) {}
            public void beginItemLighting() {} public void item(Item v, int x, int y) {}
            public void endItemLightingAndResetColor() {}
        };
        unsupported(() -> basic.gradient(0, 0, 1, 1, 1, 2, 3, 4, false));
        unsupported(() -> basic.legacyString(text("A", -1)));
        unsupported(() -> basic.stringWidth("A"));
        unsupported(() -> basic.drawLegacyString("A", 0, 0, -1, false));
    }

    public static void main(String[] args) {
        background(); border(); iconText(); chroma(); placement(); missingPrimitives();
        System.out.println("PortableHudColorsTest: " + checks + " checks passed");
    }
}
