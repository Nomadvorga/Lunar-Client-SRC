package dev.lunarmodules.modules.titles;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import static dev.lunarmodules.modules.titles.TitlesModule.*;

public final class TitlesModuleTest {
    private static int checks;
    private static void eq(Object expected, Object actual) {
        checks++;
        if (!expected.equals(actual)) throw new AssertionError(expected + " != " + actual);
    }
    private static Title fixture() {
        return new Title(new Text("T", 0xff5555), new Text("Sub", null),
                new Times(Duration.ofMillis(500), Duration.ofMillis(3500), Duration.ofMillis(1000)));
    }
    private static final class RecordingCanvas implements Canvas {
        final List<String> calls = new ArrayList<>();
        final List<Component> values = new ArrayList<>();
        final List<Integer> colors = new ArrayList<>();
        public float textWidth(Component value) { return value.plainText().length() * 6f; }
        public void push() { calls.add("push"); }
        public void pop() { calls.add("pop"); }
        public void translate(float x, float y, float z) { calls.add("translate:" + x + ":" + y); }
        public void scale(float x, float y, float z) { calls.add("scale:" + x); }
        public void text(Component c, float x, float y, int color, boolean shadow, DrawPath path) {
            values.add(c); colors.add(color); calls.add("text:" + x + ":" + y + ":" + path + ":" + shadow);
        }
    }
    private static Frame frame(boolean editor, float width, Horizontal side, DrawPath path) {
        return new Frame(editor, true, new ReplayVisibility(false, false, false, true),
                path, 0, 10, 20, width, 72, side);
    }
    public static void main(String[] args) {
        // C_03194.m_16476: 10/70/20 ticks; timer counts down, partial tick is subtracted.
        Title title = fixture();
        eq(0, alpha(title, 100, 0, false));
        eq(38, alpha(title, 99, 0.5f, false));
        eq(255, alpha(title, 90, 0, false));
        eq(255, alpha(title, 21, 0, false));
        eq(255, alpha(title, 20, 0, false));
        eq(12, alpha(title, 1, 0, false));
        eq(6, alpha(title, 1, 0.5f, false));
        eq(0, alpha(title, 0, 0, false));
        eq(255, alpha(title, -100, 0, true));
        Title truncated = new Title(title.title(), title.subtitle(),
                new Times(Duration.ofMillis(549), Duration.ofMillis(3549), Duration.ofMillis(1049)));
        eq(38, alpha(truncated, 99, 0.5f, false));
        Title zero = new Title(title.title(), title.subtitle(), new Times(Duration.ZERO, Duration.ZERO, Duration.ZERO));
        eq(0, alpha(zero, 0, 0, false)); // NaN float-to-int is 0, matching bytecode f2i.

        TitlesModule module = new TitlesModule();
        eq(true, module.settings().enabled);
        eq(false, module.visible(true, true));
        eq(false, module.visible(false, false));
        module.acceptGuiState(new GuiState(title, 30, 1.25f));
        eq(true, module.visible(false, true));
        eq(0.5f, module.effectiveScale(2));
        RecordingCanvas canvas = new RecordingCanvas();
        RenderResult result = module.render(canvas, frame(false, 100, Horizontal.LEFT, DrawPath.BRIDGE_DRAW_STRING));
        eq(true, result.painted()); eq(36f, result.nextWidth()); eq(72f, result.nextHeight()); eq(32f, result.nextX());
        eq("translate:60.0:56.0", canvas.calls.get(1));
        eq(List.of("scale:2.0", "scale:1.25"), canvas.calls.subList(2, 4));
        eq("text:-9.0:7.0:BRIDGE_DRAW_STRING:true", canvas.calls.get(4));
        eq("text:-3.0:-8.75:BRIDGE_DRAW_STRING:true", canvas.calls.get(6));
        eq(0xffffffff, canvas.colors.get(0)); eq(0xffff5555, canvas.colors.get(1));

        RecordingCanvas legacy = new RecordingCanvas();
        module.render(legacy, frame(false, 36, Horizontal.CENTER, DrawPath.LEGACY_COMPONENT));
        eq(0xffffffff, legacy.colors.get(1)); // Legacy bridge applies component colors itself.
        module.placement(0, 0, Horizontal.RIGHT);
        eq(-32f, module.render(new RecordingCanvas(), frame(false, 100, Horizontal.RIGHT, DrawPath.LEGACY_COMPONENT)).nextX());
        module.resetPlacement(); eq(0f, module.x()); eq(Horizontal.CENTER, module.horizontal());

        module.settings().showTitle = false; module.settings().showSubtitle = false;
        RenderResult hiddenLines = module.render(new RecordingCanvas(), frame(false, 0, Horizontal.LEFT, DrawPath.LEGACY_COMPONENT));
        eq(false, hiddenLines.painted()); eq(36f, hiddenLines.nextWidth());
        module.settings().showTitle = true; module.settings().showSubtitle = true;
        module.acceptGuiState(new GuiState(title, 1, 1));
        Frame cutoff = new Frame(false, true, new ReplayVisibility(false, false, false, true),
                DrawPath.LEGACY_COMPONENT, 0.5f, 0, 0, 0, 72, Horizontal.CENTER);
        RecordingCanvas faded = new RecordingCanvas();
        eq(false, module.render(faded, cutoff).painted()); eq(0, faded.calls.size());
        Frame replayHidden = new Frame(false, true, new ReplayVisibility(true, true, false, false),
                DrawPath.LEGACY_COMPONENT, 0, 0, 0, 0, 72, Horizontal.CENTER);
        eq(false, module.render(new RecordingCanvas(), replayHidden).eligible());

        module.settings().showInHudEditor = true;
        eq(true, module.visible(true, true));
        eq(255, module.render(new RecordingCanvas(), frame(true, 0, Horizontal.CENTER, DrawPath.LEGACY_COMPONENT)).alpha());
        eq(1500L, module.preview().times().stay().toMillis());
        module.settings().title = "changed"; module.refreshPreview(); eq("changed", module.preview().title().plainText());

        module.acceptGuiState(new GuiState(new Title(new Text("§cT", 0xff5555), title.subtitle(), title.times()), 30, 1));
        module.addColorInterceptor((t, s) -> t != null ? 0x99112233 : null);
        RecordingCanvas override = new RecordingCanvas();
        module.render(override, frame(false, 0, Horizontal.CENTER, DrawPath.BRIDGE_DRAW_STRING));
        eq("T", override.values.get(1).plainText()); eq(0xff112233, override.colors.get(1));

        final class Gui implements GuiService {
            GuiState state = new GuiState(title, 15, 1.5f);
            int clears; float interpolation;
            public GuiState snapshot() { return state; }
            public void display(Component t, Component s, Times times, float scale, float i, float r) { interpolation = i; }
            public void clear() { clears++; state = new GuiState(null, 0, 1); }
        }
        Gui gui = new Gui(); module.synchronize(gui); eq(15, module.state().timer());
        module.display(gui, title.title(), null, title.times(), 2, 3, 4); eq(3f, gui.interpolation);
        module.onServerSwitch(gui, false); eq(0, gui.clears);
        module.onServerSwitch(gui, true); eq(1, gui.clears); eq(false, module.visible(false, true));
        module.setEnabled(false); eq(true, module.replacesVanillaTitle(true));
        eq(false, module.render(new RecordingCanvas(), frame(true, 0, Horizontal.CENTER, DrawPath.LEGACY_COMPONENT)).eligible());
        Title alpha8 = new Title(title.title(), title.subtitle(),
                new Times(Duration.ZERO, Duration.ZERO, Duration.ofMillis(1500)));
        Title alpha9 = new Title(title.title(), title.subtitle(),
                new Times(Duration.ZERO, Duration.ZERO, Duration.ofMillis(1400)));
        Frame helperFrame = frame(false, 0, Horizontal.CENTER, DrawPath.LEGACY_COMPONENT);
        eq(8, alpha(alpha8, 1, 0, false));
        eq(false, module.paintTitle(new RecordingCanvas(), alpha8, 1, helperFrame, true, true).painted());
        eq(9, alpha(alpha9, 1, 0, false));
        eq(true, module.paintTitle(new RecordingCanvas(), alpha9, 1, helperFrame, true, true).painted());
        RecordingCanvas foreignTitle = new RecordingCanvas();
        module.paintTitle(foreignTitle, title, 30, helperFrame, true, true);
        eq("scale:1.0", foreignTitle.calls.get(3));
        eq(false, module.paintTitle(new RecordingCanvas(), null, 30, helperFrame, true, true).painted());
        System.out.println("TitlesModuleTest: " + checks + " checks passed");
    }
}
