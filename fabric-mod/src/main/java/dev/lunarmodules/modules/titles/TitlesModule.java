package dev.lunarmodules.modules.titles;

import java.time.Duration;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

/** Portable implementation of Titles and its two renderer helpers. */
public final class TitlesModule {
    public static final String ID = "TITLES";
    private static final Pattern FORMATTING = Pattern.compile("(?i)§[0-9A-FK-OR]");

    public static final class Settings {
        public boolean enabled = true;
        public boolean showInHudEditor = false;
        public boolean keepTitleCentered = true;
        public String title = "BED DESTROYED!";
        public int titleColor = 0xffff5555;
        public String subtitle = "You will no longer respawn!";
        public int subtitleColor = 0xffffffff;
        public boolean useMinecraftGUIScale = true;
        public boolean showTitle = true;
        public boolean showSubtitle = true;
        public float scale = 1.0f; // original permitted range: 0.5 .. 1.5
    }

    /** An adapter may retain the complete Adventure component, including children/styles. */
    public interface Component {
        String plainText();
        Integer rootRgb();
    }
    public record Text(String plainText, Integer rootRgb) implements Component {
        public Text { Objects.requireNonNull(plainText); }
    }
    public record Times(Duration fadeIn, Duration stay, Duration fadeOut) {
        public Times {
            Objects.requireNonNull(fadeIn);
            Objects.requireNonNull(stay);
            Objects.requireNonNull(fadeOut);
        }
    }
    public record Title(Component title, Component subtitle, Times times) {
        public Title {
            Objects.requireNonNull(title);
            Objects.requireNonNull(subtitle);
            Objects.requireNonNull(times);
        }
    }
    /** GUI state is supplied by bridge$getTitle/titlesTimer/getTitleScale. */
    public record GuiState(Title title, int timer, float animatedScale) {}
    public enum DrawPath { LEGACY_COMPONENT, BRIDGE_DRAW_STRING }
    public enum Horizontal { LEFT, CENTER, RIGHT }

    public interface Canvas {
        float textWidth(Component component);
        void push();
        void pop();
        void translate(float x, float y, float z);
        void scale(float x, float y, float z);
        /** Preserve component styles unless this renderer supplies a plain Text override. */
        void text(Component component, float x, float y, int argb, boolean shadow, DrawPath path);
    }
    @FunctionalInterface
    public interface ColorInterceptor {
        /** Exactly one component is non-null; null result defers to the next interceptor. */
        Integer color(Component title, Component subtitle);
    }
    /** Concrete game adapters own GUI title updates, tick progression and scale interpolation. */
    public interface GuiService {
        GuiState snapshot();
        void display(Component title, Component subtitle, Times times, float scale,
                     float interpolationScale, float interpolationRate);
        void clear();
    }
    public record ReplayVisibility(boolean active, boolean uiRendering, boolean hideEnabled,
                                   boolean titles) {
        public boolean visible() { return !active || !uiRendering || titles != hideEnabled; }
    }
    /** x/y/width/height are the mover's unscaled coordinates for this frame. */
    public record Frame(boolean editor, boolean fontAvailable, ReplayVisibility replay,
                        DrawPath drawPath, float partialTick, float x, float y,
                        float width, float height, Horizontal horizontal) {}
    public record RenderResult(boolean eligible, int alpha, boolean painted,
                               float nextWidth, float nextHeight, float nextX) {}
    public record PaintResult(int alpha, boolean painted) {}

    private final Settings settings;
    // HashSet, rather than an ordered list, is intentional: it matches C_03194.
    private final Set<ColorInterceptor> interceptors = new HashSet<>();
    private GuiState state = new GuiState(null, 0, 1.0f);
    private Title preview;
    private float width;
    private float height;
    private float x;
    private float y;
    private Horizontal horizontal = Horizontal.CENTER;

    public TitlesModule() { this(new Settings()); }
    public TitlesModule(Settings settings) {
        this.settings = Objects.requireNonNull(settings);
        if (settings.enabled) refreshPreview();
    }
    public Settings settings() { return settings; }
    public GuiState state() { return state; }
    public Title preview() { return preview; }
    public void acceptGuiState(GuiState value) { state = Objects.requireNonNull(value); }
    public void synchronize(GuiService gui) { acceptGuiState(gui.snapshot()); }
    public void setEnabled(boolean value) {
        settings.enabled = value;
        if (value) refreshPreview();
    }
    /** Call after a preview title, subtitle or color option changes. */
    public void refreshPreview() {
        preview = new Title(new Text(settings.title, settings.titleColor & 0xffffff),
                new Text(settings.subtitle, settings.subtitleColor & 0xffffff),
                new Times(Duration.ZERO, Duration.ofMillis(30L * 50L), Duration.ZERO));
    }
    public void addColorInterceptor(ColorInterceptor interceptor) {
        interceptors.add(Objects.requireNonNull(interceptor));
    }
    public boolean replacesVanillaTitle(boolean hypixelBedwarsTitlesActive) {
        return settings.enabled || hypixelBedwarsTitlesActive;
    }
    public float effectiveScale(float minecraftGuiScale) {
        return settings.scale / (settings.useMinecraftGUIScale ? minecraftGuiScale : 1.0f);
    }
    public void resetPlacement() { x = y = 0; horizontal = Horizontal.CENTER; }
    public void placement(float x, float y, Horizontal horizontal) {
        this.x = x; this.y = y; this.horizontal = Objects.requireNonNull(horizontal);
    }
    public float x() { return x; }
    public float y() { return y; }
    public float width() { return width; }
    public float height() { return height; }
    public Horizontal horizontal() { return horizontal; }

    /** Apollo's established service call; null title/subtitle updates only the supplied part. */
    public void display(GuiService gui, Component title, Component subtitle, Times times,
                        float scale, float interpolationScale, float interpolationRate) {
        gui.display(title, subtitle, times, scale, interpolationScale, interpolationRate);
        synchronize(gui);
    }
    public void resetTitle(GuiService gui) {
        gui.clear();
        synchronize(gui);
    }
    /** CLEAR_TITLE_ON_SERVER_SWITCH defaults false in TitleModule. */
    public void onServerSwitch(GuiService gui, boolean clearTitleOnServerSwitch) {
        if (clearTitleOnServerSwitch) resetTitle(gui);
    }

    public boolean visible(boolean editor, boolean fontAvailable) {
        if (!fontAvailable) return false;
        return editor ? settings.showInHudEditor && preview != null
                : state.title() != null && state.timer() > 0;
    }

    /** Exact integer truncation, float arithmetic, clamping and alpha > 8 cutoff. */
    public static int alpha(Title title, int timer, float partialTick, boolean editor) {
        if (editor) return 255;
        float remaining = timer - partialTick;
        int fadeIn = (int) (title.times().fadeIn().toMillis() / 50L);
        int stay = (int) (title.times().stay().toMillis() / 50L);
        int fadeOut = (int) (title.times().fadeOut().toMillis() / 50L);
        int alpha = 255;
        if (timer > fadeOut + stay) {
            float elapsed = fadeIn + stay + fadeOut - remaining;
            alpha = (int) (elapsed * 255.0f / fadeIn);
        }
        if (timer <= fadeOut) alpha = (int) (remaining * 255.0f / fadeOut);
        return Math.max(0, Math.min(255, alpha));
    }

    public RenderResult render(Canvas canvas, Frame frame) {
        Objects.requireNonNull(canvas);
        boolean eligible = settings.enabled && visible(frame.editor(), frame.fontAvailable())
                && frame.replay().visible();
        if (!eligible) return new RenderResult(false, 0, false, width, height, x);
        Title title = frame.editor() ? preview : state.title();
        int timer = frame.editor() ? 30 : state.timer();
        PaintResult paint = paintTitle(canvas, title, timer, frame, settings.showTitle, settings.showSubtitle);
        // Original updates size AFTER drawing, even if alpha <= 8 or either line is hidden.
        float nextWidth = Math.max(canvas.textWidth(title.title()) * 4.0f,
                canvas.textWidth(title.subtitle()) * 2.0f);
        if (settings.keepTitleCentered && frame.width() != nextWidth && frame.width() != 0) {
            float delta = frame.width() / 2.0f - nextWidth / 2.0f;
            if (frame.horizontal() == Horizontal.LEFT) x += delta;
            if (frame.horizontal() == Horizontal.RIGHT) x -= delta;
        }
        width = nextWidth; height = 72;
        return new RenderResult(true, paint.alpha(), paint.painted(), width, height, x);
    }

    /** C_03194 is also used by HypixelBedwars independently of the Titles enabled setting. */
    public PaintResult paintTitle(Canvas canvas, Title title, int timer, Frame frame,
                                  boolean showTitle, boolean showSubtitle) {
        if (title == null) return new PaintResult(0, false);
        int alpha = alpha(title, timer, frame.partialTick(), frame.editor());
        if (alpha > 8) {
            canvas.push();
            try {
                canvas.translate(frame.x() + frame.width() / 2.0f,
                        frame.y() + frame.height() / 2.0f, 0);
                canvas.scale(2, 2, 2);
                float animation = !frame.editor() && title.equals(state.title())
                        ? state.animatedScale() : 1.0f;
                canvas.scale(animation, animation, animation);
                if (showSubtitle) draw(canvas, title.subtitle(), false,
                        -canvas.textWidth(title.subtitle()) / 2.0f, 7.0f, alpha, frame.drawPath());
                if (showTitle) {
                    canvas.scale(2, 2, 2);
                    draw(canvas, title.title(), true, -canvas.textWidth(title.title()) / 2.0f,
                            -8.75f, alpha, frame.drawPath());
                }
            } finally { canvas.pop(); }
        }
        return new PaintResult(alpha, alpha > 8 && (showTitle || showSubtitle));
    }

    private void draw(Canvas canvas, Component original, boolean isTitle, float x, float y,
                      int alpha, DrawPath path) {
        int rgb = 0xffffff;
        for (ColorInterceptor interceptor : interceptors) {
            Integer color = interceptor.color(isTitle ? original : null, isTitle ? null : original);
            if (color != null) { rgb = color; break; }
        }
        rgb &= 0xffffff;
        Component painted = original;
        if (rgb != 0xffffff) painted = new Text(FORMATTING.matcher(original.plainText()).replaceAll(""), null);
        if (path == DrawPath.BRIDGE_DRAW_STRING && rgb == 0xffffff) {
            rgb = original.rootRgb() == null ? 0xffffff : original.rootRgb();
        }
        canvas.text(painted, x, y, rgb | (alpha << 24), true, path);
    }
}
