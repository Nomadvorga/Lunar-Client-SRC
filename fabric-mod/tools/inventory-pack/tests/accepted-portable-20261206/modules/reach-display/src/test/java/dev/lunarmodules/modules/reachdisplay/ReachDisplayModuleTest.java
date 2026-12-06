package dev.lunarmodules.modules.reachdisplay;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.TextAlignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/** Fixtures derived from ReachDisplay.m_18303/m_18304, its timer lambda and HUD lambda. */
public final class ReachDisplayModuleTest {
    private static int assertions;
    private static final UUID SELF = UUID.fromString("00000000-0000-4000-8000-000000000001");
    private static final UUID OTHER = UUID.fromString("00000000-0000-4000-8000-000000000002");
    private static ReachDisplayModule.LocalPlayer at(int tick, double range) {
        return new ReachDisplayModule.LocalPlayer(SELF, tick, range);
    }
    public static void main(String[] args) {
        ReachDisplayModule module = new ReachDisplayModule();
        eq(false, module.settings.hud.enabled);
        eq(65, module.settings.hud.backgroundWidth);
        eq(18, module.settings.hud.backgroundHeight);
        eq(0x4d00ff00, module.settings.highlightColor);
        eq("0 blocks", module.value(() -> " blocks"));
        module.settings.hideZero = true;
        eq(null, module.value(() -> " blocks"));
        RecordingCanvas hidden = new RecordingCanvas();
        eq(null, module.render(hidden, () -> " blocks", 800, 600));
        eq(0, hidden.draws.size());
        module.settings.hideZero = false;

        module.onPreAttack(42, 3.456, at(100, 3));
        module.onEntityStatus(1, 42, at(101, 3));
        eq(0.0, module.reach());
        module.onEntityStatus(2, 41, at(101, 3));
        eq(0.0, module.reach());
        module.onEntityStatus(2, 42, at(104, 3));
        eq(3.0, module.reach());
        eq("3 blocks", module.value(() -> " blocks"));
        module.onPreAttack(43, 2.345, at(105, 9));
        module.onEntityStatus(2, 43, at(110, 9));
        eq(3.0, module.reach());
        module.onEntityStatus(2, 43, at(109, 9));
        eq(2.345, module.reach());
        eq("2.35 blocks", module.value(() -> " blocks"));
        module.settings.reverseOrder = true;
        eq("Blocks: 2.35", module.value(() -> " blocks", Locale.ENGLISH));
        eq("İnce: 2.35", module.value(() -> " ince", Locale.forLanguageTag("tr")));
        module.onTimerEvent(at(184, 3));
        eq(false, module.resetArmed());
        module.onTimerEvent(at(185, 3));
        eq(true, module.resetArmed());
        eq(2.345, module.reach());
        module.onTimerEvent(at(185, 3));
        eq(false, module.resetArmed());
        eq(0.0, module.reach());
        module.onTimerEvent(null);
        eq(true, module.resetArmed());
        module.onPreAttack(9, 1.5, at(300, 3));
        module.onEntityStatus(2, 9, at(300, 3));
        module.onTimerEvent(at(380, 3));
        eq(0.0, module.reach()); // pre-attack does not reset the alternating flag

        module.onPreAttack(9, -2.0, at(400, 3));
        module.onEntityStatus(2, 9, at(399, 3));
        eq(-2.0, module.reach()); // bytecode has neither a lower bound nor elapsed >= 0
        module.settings.reverseOrder = false;
        RecordingCanvas canvas = new RecordingCanvas();
        var layout = module.render(canvas, () -> " blocks", 800, 600);
        eq(65.0f, layout.placement().width());
        eq(72.0f, layout.placement().x());
        eq(108.0f, layout.placement().y());
        eq(0, canvas.depth);
        eq(List.of("-2 blocks"), canvas.draws);
        module.settings.hud.background = false;
        canvas.draws.clear();
        eq("[-2 blocks]", module.render(canvas, () -> " blocks", 800, 600).text());

        var candidate = new ReachDisplayModule.Player(OTHER, "Steve", false, "red");
        ReachDisplayModule.PlayerProvider players = new ReachDisplayModule.PlayerProvider() {
            public ReachDisplayModule.LocalPlayer localPlayer() { return at(500, 3); }
            public UUID pointedEntityId() { return OTHER; }
            public boolean hypixel() { return false; }
        };
        module.settings.highlightAttackablePlayers = true;
        eq(false, module.shouldHighlight(candidate, players));
        module.settings.hud.enabled = true;
        eq(true, module.shouldHighlight(candidate, players));
        List<Integer> colors = new ArrayList<>();
        eq(true, module.renderPlayerHighlight(candidate, players, (p, color) -> colors.add(color)));
        eq(List.of(0x4d00ff00), colors);
        eq(false, module.shouldHighlight(new ReachDisplayModule.Player(SELF, "Me", true, null), players));
        eq(true, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(OTHER, "A B", false, null), false));
        eq(true, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(OTHER, "Steve", false, "npc-red"), false));
        eq(true, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(OTHER, "Steve", false, "CIT-1"), false));
        UUID v1 = UUID.fromString("00000000-0000-1000-8000-000000000003");
        eq(true, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(v1, "Alex", false, null), false));
        eq(false, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(v1, "Alex", false, null), true));
        eq(true, ReachDisplayModule.isNpc(new ReachDisplayModule.Player(OTHER, "§aAlex", false, null), true));
        rightAnchor();
        absoluteCoordinates();
        System.out.println("ReachDisplayModuleTest: " + assertions + " assertions passed");
    }

    private static void rightAnchor() {
        ReachDisplayModule module = new ReachDisplayModule();
        module.settings.hud.anchor = Anchor.TOP_RIGHT;
        module.settings.hud.x = module.settings.hud.y = 0;
        module.settings.hud.background = module.settings.hud.brackets = false;
        RecordingCanvas canvas = new RecordingCanvas();
        var first = module.render(canvas, () -> " blocks", 800, 600);
        eq(798.0f, first.placement().x()); // new HUD starts with zero dimensions
        eq(48.0f, first.placement().width());
        eq(750.0f, module.render(canvas, () -> " blocks", 800, 600).placement().x());
        module.onPreAttack(1, 12.34, at(100, 30));
        module.onEntityStatus(2, 1, at(100, 30));
        var changed = module.render(canvas, () -> " blocks", 800, 600);
        eq(750.0f, changed.placement().x());
        eq(72.0f, changed.placement().width());
        eq(726.0f, module.render(canvas, () -> " blocks", 800, 600).placement().x());
    }

    /** Exercise Reach's persistent shared renderer with all anchors and general HUD offsets. */
    private static void absoluteCoordinates() {
        float[][] offsets = {{0.125f, -23.875f, 1.25f, 0}, {-31.375f, 14.125f, 0.75f, 0}, {13.25f, -8.75f, 1.5f, 2}};
        for (Anchor anchor : Anchor.values()) for (float[] offset : offsets) {
            for (TextAlignment alignment : TextAlignment.values()) for (boolean background : new boolean[] {false, true}) {
                ReachDisplayModule module = new ReachDisplayModule();
                var hud = module.settings.hud;
                hud.anchor = anchor;
                hud.x = offset[0]; hud.y = offset[1]; hud.scale = offset[2]; hud.positionGridFactor = offset[3];
                hud.background = background; hud.staticBackgroundWidth = false;
                hud.textAlignment = alignment; hud.textShadow = background;
                List<Float> samples = new ArrayList<>();
                hud.textColorEffect = new HudColor() {
                    public boolean animated() { return true; }
                    public int at(float position) { samples.add(position); return -1; }
                };
                hud.bracketColorEffect = position -> { samples.add(position); return -1; };
                RecordingCanvas canvas = new RecordingCanvas();
                canvas.glyphWidth = 5.55f; canvas.quantized = true;
                float oldWidth = 0, oldHeight = 0;
                for (double distance : new double[] {0, 12.34, 12.34}) {
                    module.onPreAttack(1, distance, at(100, 30));
                    module.onEntityStatus(2, 1, at(100, 30));
                    canvas.clear(); samples.clear();
                    HudPlacement source = HudPlacement.calculate(anchor, 853, 487, oldWidth, oldHeight,
                            offset[0], offset[1], offset[2]);
                    if (offset[3] > 0) source = source.pixelAligned(offset[3]);
                    String text = (distance == 0 ? "0" : "12.34") + " blocks";
                    if (!background) text = "[" + text + "]";
                    float measured = canvas.textWidth(text), width = measured + (background ? 8 : 0);
                    float height = background ? 18 : canvas.fontHeight();
                    float x = switch (alignment) {
                        case LEFT -> source.x() + (background ? 4.0f : 0.0f);
                        case CENTER -> source.x() + width / 2 - measured / 2;
                        case RIGHT -> source.x() + width - (background ? 4.0f : 0.0f) - measured;
                    };
                    float y = source.y() + (height / 1.88f - canvas.fontHeight() / 2 + 0.5f);
                    var layout = module.render(canvas, () -> " blocks", 853, 487);
                    eq(source.x(), layout.placement().x()); eq(source.y(), layout.placement().y());
                    eq(width, layout.placement().width()); eq(height, layout.placement().height());
                    eq(List.of(new Push(0, 0, offset[2])), canvas.pushes);
                    eq(text.length(), canvas.textCalls.size());
                    float cursor = x;
                    List<Float> expectedSamples = new ArrayList<>();
                    for (int i = 0; i < text.length(); i++) {
                        Draw draw = canvas.textCalls.get(i);
                        eq(String.valueOf(text.charAt(i)), draw.text());
                        eq(cursor, draw.x()); eq(y, draw.y());
                        expectedSamples.add(cursor + y);
                        float end = (float) (int) (cursor + canvas.textWidth(draw.text())) + (hud.textShadow ? 1 : 0);
                        eq(end, draw.end());
                        cursor = end;
                        if (hud.textShadow) cursor--;
                    }
                    eq(expectedSamples, samples);
                    if (background) eq(List.of(new Fill(source.x(), source.y(), width, height)), canvas.fills);
                    else eq(List.of(), canvas.fills);
                    eq(0, canvas.depth);
                    oldWidth = width; oldHeight = height;
                }
            }
        }
    }

    private static void eq(Object expected, Object actual) {
        assertions++;
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    private record Draw(String text, float x, float y, float end) {}
    private record Push(float x, float y, float scale) {}
    private record Fill(float x, float y, float width, float height) {}
    private static final class RecordingCanvas implements HudCanvas {
        final List<String> draws = new ArrayList<>();
        final List<Draw> textCalls = new ArrayList<>();
        final List<Push> pushes = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        float glyphWidth = 6;
        boolean quantized;
        int depth;
        void clear() { draws.clear(); textCalls.clear(); pushes.clear(); fills.clear(); }
        public float textWidth(String text) { return text.length() * glyphWidth; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; pushes.add(new Push(x, y, scale)); }
        public void pop() { depth--; }
        public void fill(float x, float y, float width, float height, int color) { fills.add(new Fill(x, y, width, height)); }
        public void text(String text, float x, float y, int color, boolean shadow) {
            draws.add(text);
            float end = x + textWidth(text);
            if (quantized) end = (int) end;
            textCalls.add(new Draw(text, x, y, end + (shadow ? 1 : 0)));
        }
        public float drawText(String text, float x, float y, int color, boolean shadow) {
            text(text, x, y, color, shadow);
            return textCalls.get(textCalls.size() - 1).end();
        }
    }
}
