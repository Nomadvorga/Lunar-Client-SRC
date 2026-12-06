package dev.lunarmodules.modules.bossbar;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Portable port of Bossbar and its C_03062 HUD. Draw coordinates are absolute and unscaled. */
public final class Bossbar {
    public static final String ID = "BOSSBAR";
    public static final String ICONS = "lunar:icons/icons.png";
    public static final String VANILLA_ICONS = "minecraft:textures/gui/icons.png";
    public static final String BARS = "minecraft:textures/gui/bars.png";

    public static final class Settings {
        public boolean enabled = true;
        public boolean renderBar = true;
        public boolean renderBossText = true;
        public boolean customBossBar = false;
        public int barColor;
        public boolean useMinecraftGUIScale = true;
        public float x = 0, y = 1, scale = 1;
        public Anchor anchor = Anchor.TOP_CENTER;
        public static final float MIN_SCALE = .5f, MAX_SCALE = 1.5f;

        /** mcVersion is Lunar's ordinal, not a Minecraft protocol number. */
        public Settings(int mcVersion) { barColor = defaultBarColor(mcVersion); }
    }

    /** Preserve the native component object in an adapter; never flatten rich names. */
    public interface Text {}
    public record PlainText(String value) implements Text {
        public PlainText { Objects.requireNonNull(value); }
    }

    /** Progress/style interpolation is owned by the original version bridge. */
    public record BarState(float progress, float previousProgress, long updateTimeMillis,
                           String color, String overlay) {
        public BarState { Objects.requireNonNull(color); Objects.requireNonNull(overlay); }
    }

    /** TTL is mutable because the HUD decrements it during selection, not during drawing. */
    public static final class Boss {
        private final String id;
        private final Optional<Text> name;
        private final BarState bar;
        private int remainingFrames;

        public Boss(String id, Optional<Text> name, int remainingFrames, BarState bar) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.remainingFrames = remainingFrames;
            this.bar = Objects.requireNonNull(bar);
        }
        public String id() { return id; }
        public Optional<Text> name() { return name; }
        public BarState bar() { return bar; }
        public int remainingFrames() { return remainingFrames; }
    }

    public record ReplayGate(boolean replayActive, boolean uiRendering,
                             boolean hideEnabled, boolean bossbar) {
        public boolean allowsRendering() {
            return !replayActive || !uiRendering || bossbar != hideEnabled;
        }
    }

    public record Input(List<Boss> bosses, int mcVersion, ReplayGate replay,
                        int bossTextColor, float minecraftScaleDivisor) {
        public Input { bosses = List.copyOf(bosses); Objects.requireNonNull(replay); }
    }

    @FunctionalInterface public interface Provider { Input snapshot(); }
    @FunctionalInterface public interface VanillaEvent { void setCancelled(boolean cancelled); }
    @FunctionalInterface public interface ColorSource {
        int sample(String key, int configuredArgb, float position);
    }
    public static final ColorSource STATIC_COLORS = (key, color, position) -> color;

    /** Local composite canvas. All bridge-dependent operations are required. */
    public interface Canvas {
        float textWidth(Text text);
        /** C_02046.m_09537; used for HUD snapping when Minecraft GUI scaling is off. */
        double positionGridFactor();
        void push();
        void pop();
        /** C_04309.m_24295 scales the matrix; render passes zero translation and absolute coordinates. */
        void transform(float x, float y, float scale);
        void depth(double z);
        void text(Text text, float x, float y, int rgb, boolean shadow);
        /** C_02046.m_09559: float destination, integer UV/size, fixed 256x256 atlas; no position rounding. */
        void texture(String resource, float x, float y, int u, int v,
                     int width, int height, int argb);
        /** Implements C_00760.m_02130, including this version's progress and overlay. */
        void bossBar(Boss boss, float x, float y, float red, float green, float blue);
        void resetColor();
    }

    public record Size(float width, float height) {}
    public record Placement(float x, float y, float scale) {}

    private final Settings settings;
    private final List<Boss> selected = new ArrayList<>();
    private Size size = new Size(182, 16);

    public Bossbar(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }
    public Size size() { return size; }
    public List<Boss> selected() { return List.copyOf(selected); }
    public static int defaultBarColor(int mcVersion) { return mcVersion <= 1 ? -898574 : -1; }

    /** Called only when the enabled module's C_04505 handler is registered. */
    public void interceptVanilla(VanillaEvent event) {
        if (settings.enabled) event.setCancelled(true);
    }

    /** C_03062.m_15193: preview bypasses selection and never ages live bosses. */
    public boolean prepare(Input input, boolean preview) {
        if (preview) return true;
        selected.clear();
        for (Boss boss : input.bosses()) {
            int ttl = boss.remainingFrames;
            boolean alive = boss.name.isPresent() && ttl == -1 || ttl > 0;
            if (alive && (settings.renderBar || boss.name.isPresent())) {
                if (ttl != -1) boss.remainingFrames = ttl - 1;
                selected.add(boss);
            }
        }
        return !selected.isEmpty();
    }

    /** C_04309/C_04336 anchor arithmetic, before the host pixel-grid alignment. */
    public Placement placement(int viewportWidth, int viewportHeight, Input input) {
        float scale = settings.scale / (settings.useMinecraftGUIScale ? input.minecraftScaleDivisor() : 1);
        HudPlacement placement = HudPlacement.calculate(settings.anchor, viewportWidth, viewportHeight,
                size.width, size.height, settings.x, settings.y, scale);
        return new Placement(placement.x(), placement.y(), placement.scale());
    }

    public Size render(Canvas canvas, Provider provider, boolean preview,
                       int viewportWidth, int viewportHeight, ColorSource colors) {
        Input input = provider.snapshot();
        if (!settings.enabled || !prepare(input, preview)) return size;
        Placement p = placement(viewportWidth, viewportHeight, input);
        HudPlacement aligned = new HudPlacement(p.x, p.y, p.scale, size.width, size.height)
                .pixelAligned(settings.useMinecraftGUIScale ? 1 : canvas.positionGridFactor());
        canvas.push();
        try {
            canvas.transform(0, 0, p.scale);
            return paintPrepared(canvas, input, aligned.x(), aligned.y(), preview, colors);
        } finally { canvas.pop(); }
    }

    /** Paint after prepare, preserving the original 19px stride versus 16px reported height. */
    public Size paintPrepared(Canvas canvas, Input input, float x, float y,
                              boolean preview, ColorSource colors) {
        if (!input.replay().allowsRendering()) return size;
        if (preview) {
            if (settings.renderBar) {
                int color = settings.customBossBar ? colors.sample("barColor", settings.barColor, x + y)
                        : input.mcVersion() >= 19 ? defaultBarColor(input.mcVersion()) : -1;
                String resource = !settings.customBossBar && input.mcVersion() < 19 ? VANILLA_ICONS : ICONS;
                canvas.texture(resource, x, y + 9, 0, 74, 182, 5, color);
                canvas.texture(resource, x, y + 9, 0, 74, 182, 5, color);
                canvas.texture(resource, x, y + 9, 0, 79, 183, 5, color);
                canvas.resetColor();
            }
            if (settings.renderBossText) {
                Text name = new PlainText("EnderDragon");
                canvas.text(name, x + (size.width / 2 - canvas.textWidth(name) / 2), y,
                            input.bossTextColor(), true);
                canvas.resetColor();
            }
            size = new Size(182, 18);
        } else {
            canvas.push();
            try {
                int version = input.mcVersion();
                if (version >= 31) canvas.depth(1.5);
                else if (version == 30) canvas.depth((double).015f);
                else if (version >= 22) canvas.depth(-600);
                for (Boss boss : selected) {
                    if (settings.renderBar) {
                        int red = settings.customBossBar ? colors.sample("barColor", settings.barColor, x + y) : defaultBarColor(version);
                        int green = settings.customBossBar ? colors.sample("barColor", settings.barColor, x + y) : defaultBarColor(version);
                        int blue = settings.customBossBar ? colors.sample("barColor", settings.barColor, x + y) : defaultBarColor(version);
                        canvas.bossBar(boss, x, y + 9, (red >> 16 & 255) / 255f,
                                       (green >> 8 & 255) / 255f, (blue & 255) / 255f);
                        canvas.resetColor();
                    }
                    if (settings.renderBossText && boss.name.isPresent()) {
                        Text name = boss.name.get();
                        canvas.text(name, x + size.width / 2 - canvas.textWidth(name) / 2,
                                    y, input.bossTextColor(), true);
                        canvas.resetColor();
                    }
                    y += 19;
                }
            } finally { canvas.pop(); }
            size = new Size(182, selected.size() * 16);
        }
        return size;
    }
}
