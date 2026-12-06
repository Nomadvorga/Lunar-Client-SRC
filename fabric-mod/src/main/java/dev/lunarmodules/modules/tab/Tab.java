package dev.lunarmodules.modules.tab;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Recovered Tab settings, key callbacks, ping and cosmetic render hooks. */
public final class Tab {
    public static final String ID = "TAB";

    public record Key(String id) {
        public static final Key KEY_TAB = new Key("KEY_TAB");
        public Key { if (Objects.requireNonNull(id).isBlank()) throw new IllegalArgumentException("Empty key ID"); }
    }
    public static final class Settings {
        public boolean enabled = true;
        public boolean pingRow = false;
        public int headerColor = Integer.MIN_VALUE, footerColor = Integer.MIN_VALUE;
        public int backgroundColor = Integer.MIN_VALUE, rowsColor = 536870912;
        public boolean highlightOwnName = false;
        public int nameColor = -65536;
        public boolean disableHeader = false, disableFooter = false, hideNPC = false;
        public boolean nameShadow = true, pingNumberShadow = false, hidePing = false;
        public boolean hidePingIfOver500 = true, dynamicPingColor = false, displayPingAsNumber = false;
        public int pingNumberColor = -171, lowPingNumberColor = -11141291;
        public int mediumPingNumberColor = -171, highPingNumberColor = -43691;
        public int extremePingNumberColor = -5636096;
        public boolean showLunarIconsOnRight = false, moveSelfToTop = false, displayPlayerHead = true;
        public Key tabKeybind = Key.KEY_TAB;
        public boolean toggleKeyTab = false;
    }

    /** Native component adapter. An implementation can retain any version's rich text tree. */
    public interface Text {}
    public record PlainText(String value) implements Text {
        public PlainText { Objects.requireNonNull(value); }
    }
    public record Badge(String resource) { public Badge { Objects.requireNonNull(resource); } }
    public interface Texture {}
    public interface Image {}
    public interface ImageTexture extends Texture { Image image(); }
    @FunctionalInterface public interface Animation { void updateAnimation(); }
    public interface AnimatedImage extends Image { Animation animation(); }
    public interface ReadyImage extends Image {
        void markUsed(boolean used);
        boolean ready();
    }
    /** Represents the C_04714-only upload branch, not every C_04762 animation. */
    public interface UploadingImage extends Image { void uploadFrame(); }
    public record Decoration(int logoColor, int lunarPlusColor, Badge badge) {}
    @FunctionalInterface public interface DecorationProvider { Decoration lookup(UUID player); }
    @FunctionalInterface public interface ColorSource { int sample(String key, int configured, float position); }
    public static final ColorSource STATIC_COLORS = (key, configured, position) -> configured;
    /** Exact C_02706.m_12558 field setter; key timing/dispatch stays in the host framework. */
    @FunctionalInterface public interface KeyService { void setFrameworkTimestamp(long timestamp); }

    public record Head(String skinResource, boolean upsideDown, boolean hat) {
        public Head { Objects.requireNonNull(skinResource); }
    }
    public record Player(UUID id, String profileName, String teamSortName, boolean spectator,
                         Text displayName, int ping, Head head, int objectiveScore) {
        public Player { Objects.requireNonNull(id); Objects.requireNonNull(profileName); Objects.requireNonNull(displayName); }
    }
    public record Input(List<Player> players, UUID localPlayer, Text header, Text footer,
                        boolean screenOpen, boolean skyblock, boolean npcFeatureAvailable,
                        boolean showLogos, boolean showBadges, int guiScale, float pixelScale,
                        DecorationProvider decorations, ColorSource colors) {
        public Input {
            players = List.copyOf(players); Objects.requireNonNull(localPlayer);
            Objects.requireNonNull(decorations); Objects.requireNonNull(colors);
            if (!(pixelScale > 0) || !Float.isFinite(pixelScale)) throw new IllegalArgumentException("Invalid pixel scale");
        }
    }
    @FunctionalInterface public interface Provider { Input snapshot(); }

    public enum PingFontPath { SHADOW_DRAW, UNSHADOWED_09493 }
    /** Local extension: textures, native font, rich components, heads and badge animations are required. */
    public interface Canvas {
        /** C_04834.MC_VERSION ordinal, required for C_02046.m_09547's destination quantization. */
        int mcVersion();
        void push();
        void pop();
        void resetColor();
        /** C_00424.m_01253, before a cosmetic texture. */
        void beginDecoration();
        /** C_00424.m_01252 + m_01248, after pop. */
        void finishDecoration();
        /** Badge-only immediate-buffer test and flush from m_16045. */
        void flushBadgeIfImmediate();
        /** Original C_02046.m_09547 native texture path, including its original UV/bridge arguments.
         * drawTexture has already applied destination rounding; do not add a HUD translation. */
        void texture(String resource, float x, float y, float width, float height, int tint);
        Texture badgeTexture(Badge badge);
        float pingTextWidth(String text);
        /** UNSHADOWED_09493 carries the original false,true flags, not ordinary HUD text. */
        void pingText(String text, float x, float y, int argb, PingFontPath path);
        void fill(float x, float y, float width, float height, int argb);
        float richTextWidth(Text text);
        float richFontHeight();
        /** Native component wrapping; the layout provider supplies its version's width limit. */
        List<? extends Text> wrapText(Text text, float maxWidth);
        void richText(Text text, float x, float y, int argb, boolean shadow);
        void playerHead(Head head, float x, float y, float size);
        void sprite(Sprite sprite);
    }

    /** Explicit layout boundary for the version-specific compositor absent from the original JAR. */
    public interface VersionLayoutProvider {
        /** Owns original comparator, NPC predicate, self relocation, display-name formatting,
         * wrapping, column count/limits, vanilla icon UVs and heart animation calculations. */
        ListLayout compose(Input input, Policy policy, Canvas metrics);
    }
    /** Ping flags are raw settings: preserve m_16046/m_16047's distinct enablement gates in the adapter. */
    public record Policy(boolean enabled, boolean hideNpc, boolean moveSelfToTop, boolean iconsOnRight,
                          boolean displayHeads, boolean disableHeader, boolean disableFooter,
                          boolean pingRow, boolean highlightOwnName, int nameColor, boolean nameShadow,
                          boolean displayPingAsNumber, boolean hidePing, boolean hidePingIfOver500) {}
    public record Rect(float x, float y, float width, float height) {}
    public record PositionedText(Text text, float x, float y, int argb, boolean shadow) {
        public PositionedText { Objects.requireNonNull(text); }
    }
    public record Pane(Rect bounds, List<PositionedText> lines) {
        public Pane { Objects.requireNonNull(bounds); lines = List.copyOf(lines); }
    }
    /** UV/source dimensions remain explicit; no invented atlas or heart lookup table. */
    public record Sprite(String resource, float x, float y, float width, float height,
                         float u, float v, float sourceWidth, float sourceHeight,
                         float textureWidth, float textureHeight, int tint) {
        public Sprite { Objects.requireNonNull(resource); }
    }
    public sealed interface ScoreDisplay permits NumberScore, HeartScore {}
    public record NumberScore(PositionedText value) implements ScoreDisplay {
        public NumberScore { Objects.requireNonNull(value); }
    }
    public record HeartScore(List<Sprite> glyphs, List<PositionedText> labels) implements ScoreDisplay {
        public HeartScore { glyphs = List.copyOf(glyphs); labels = List.copyOf(labels); }
    }
    public record PositionedHead(Head head, float x, float y, float size) {
        public PositionedHead { Objects.requireNonNull(head); }
    }
    public record CosmeticSlot(float x, float y) {}
    public record PingSlot(float numberRight, float y, List<Sprite> vanillaIcon) {
        public PingSlot { vanillaIcon = List.copyOf(vanillaIcon); }
    }
    /** Names/colors and sprite placements are outputs of the native version adapter. */
    public record Entry(Player player, Rect rowBackground, PositionedText name, PositionedHead head,
                        CosmeticSlot logo, CosmeticSlot badge, PingSlot ping, ScoreDisplay score) {
        public Entry { Objects.requireNonNull(player); Objects.requireNonNull(name); }
    }
    public record Column(List<Entry> entries) { public Column { entries = List.copyOf(entries); } }
    public record ListLayout(Pane header, Rect background, List<Column> columns, Pane footer) {
        public ListLayout { columns = List.copyOf(columns); }
    }

    private final Settings settings;
    private boolean active;
    public Tab(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }
    public boolean isActive() { return active; }

    /** Original press callback: repeated press sets the key framework timestamp to zero. */
    public void keyPressed(boolean screenOpen, KeyService service) {
        if (!screenOpen) {
            if (!active) active = true;
            else service.setFrameworkTimestamp(0L);
        }
    }
    /** Boolean is the key framework's release argument; don't substitute a physical key state. */
    public void keyReleased(boolean releaseArgument) {
        if (!settings.toggleKeyTab || !releaseArgument) active = false;
    }
    public boolean playerListKeyState(boolean vanillaKeyDown) { return settings.enabled ? active : vanillaKeyDown; }

    /** m_16047: precedence deliberately keeps zero/negative/Skyblock/over-500 gates outside enabled. */
    public boolean hidePing(int ping, boolean skyblock) {
        if (ping < 0) return true;
        if (skyblock && ping == 1) return true;
        return settings.enabled && settings.hidePing || ping <= 0 || ping > 500 && settings.hidePingIfOver500;
    }
    public int pingColor(int ping, ColorSource colors) {
        if (ping < 0) return colors.sample("pingNumberColor", settings.pingNumberColor, 0);
        if (ping < 65) return colors.sample("lowPingNumberColor", settings.lowPingNumberColor, 0);
        if (ping < 120) return colors.sample("mediumPingNumberColor", settings.mediumPingNumberColor, 0);
        if (ping < 250) return colors.sample("highPingNumberColor", settings.highPingNumberColor, 0);
        return colors.sample("extremePingNumberColor", settings.extremePingNumberColor, 0);
    }
    public boolean hideNpc(boolean featureAvailable) { return settings.enabled && settings.hideNPC && featureAvailable; }
    public boolean moveSelfToTop() { return settings.enabled && settings.moveSelfToTop; }
    public boolean iconsOnRight() { return settings.enabled && settings.showLunarIconsOnRight; }

    /** m_16046 does not itself call m_16047. Negative values still draw if invoked directly. */
    public boolean renderPing(Canvas canvas, int ping, float right, float y, ColorSource colors) {
        if (!settings.enabled || !settings.displayPingAsNumber) return false;
        canvas.push();
        try {
            String text = Integer.toString(ping);
            int color = settings.dynamicPingColor ? pingColor(ping, colors)
                    : colors.sample("pingNumberColor", settings.pingNumberColor, 0);
            canvas.pingText(text, right - canvas.pingTextWidth(text), y, color,
                    settings.pingNumberShadow ? PingFontPath.SHADOW_DRAW : PingFontPath.UNSHADOWED_09493);
        } finally { canvas.pop(); }
        return true;
    }

    public boolean renderLogo(Canvas canvas, float x, float y, UUID id, Input input) {
        return input.showLogos() && renderLogo(canvas, x, y, 8, id, input);
    }
    public boolean renderBadge(Canvas canvas, float x, float y, UUID id, Input input) {
        return input.showBadges() && renderBadge(canvas, x + 1, y, 8, id, input);
    }
    /** Static hook deliberately has no module-enabled or general-option check. */
    public static boolean renderLogo(Canvas canvas, float x, float y, float size, UUID id, Input input) {
        Decoration decoration = input.decorations().lookup(id);
        if (decoration == null) return false;
        float factor = size / 8;
        String resource = switch (Math.round(input.guiScale() * factor)) {
            case 1, 2 -> "lunar:logo/logo-16x16.png";
            case 3 -> "lunar:logo/logo-24x24.png";
            case 4 -> "lunar:logo/logo-32x32.png";
            default -> "lunar:logo/logo-100x100.png";
        };
        canvas.push();
        try {
            canvas.resetColor();
            canvas.beginDecoration();
            drawTexture(canvas, resource, x, y, size, size, decoration.logoColor());
            if (decoration.lunarPlusColor() != 0) {
                float plusSize = snap(3 * factor, input.pixelScale());
                drawTexture(canvas, "lunar:icons/add-64x64.png", snap(x + 5 * factor, input.pixelScale()),
                        snap(y + 1.5f * factor, input.pixelScale()), plusSize, plusSize, decoration.lunarPlusColor());
            }
        } finally { canvas.pop(); canvas.finishDecoration(); }
        return true;
    }
    public static boolean renderBadge(Canvas canvas, float x, float y, float size, UUID id, Input input) {
        Decoration decoration = input.decorations().lookup(id);
        if (decoration == null || decoration.badge() == null) return false;
        canvas.push();
        try {
            canvas.resetColor();
            canvas.beginDecoration();
            renderBadgeTexture(canvas, decoration.badge(), x, y, size, size, -1);
        } finally { canvas.pop(); canvas.finishDecoration(); }
        canvas.flushBadgeIfImmediate();
        return true;
    }
    /** C_02862.m_13301: an unready animated texture still makes the outer badge hook return true. */
    public static boolean renderBadgeTexture(Canvas canvas, Badge badge, float x, float y,
                                             float width, float height, int tint) {
        if (badge == null) return false;
        Texture texture = canvas.badgeTexture(badge);
        if (texture instanceof ImageTexture imageTexture) {
            Image image = imageTexture.image();
            if (image instanceof AnimatedImage animated) {
                if (image instanceof ReadyImage ready) {
                    ready.markUsed(true);
                    if (!ready.ready()) return false;
                }
                Animation animation = animated.animation();
                if (animation != null) {
                    animation.updateAnimation();
                    if (image instanceof UploadingImage uploading) uploading.uploadFrame();
                }
            }
        }
        drawTexture(canvas, badge.resource(), x, y, width, height, tint);
        return true;
    }
    /** C_02046.m_09547: >=30 rounds each destination independently, after optional plus-grid snapping. */
    private static void drawTexture(Canvas canvas, String resource, float x, float y,
                                    float width, float height, int tint) {
        if (canvas.mcVersion() >= 30) {
            x = Math.round(x); y = Math.round(y);
            width = Math.round(width); height = Math.round(height);
        }
        canvas.texture(resource, x, y, width, height, tint);
    }
    private static float snap(float coordinate, float scale) { return Math.round(coordinate * scale) / scale; }

    /** Integration renderer. Requires the missing original version layout; has no guessed fallback. */
    public ListLayout renderPlayerList(Canvas canvas, Provider provider, VersionLayoutProvider version) {
        if (version == null) throw new UnsupportedOperationException(
                "Original version tab compositor is absent: provide ordering/filtering/team/display-name/column/heart layout");
        Input input = provider.snapshot();
        Policy policy = new Policy(settings.enabled, hideNpc(input.npcFeatureAvailable()), moveSelfToTop(), iconsOnRight(),
                settings.displayPlayerHead, settings.disableHeader, settings.disableFooter,
                settings.pingRow, settings.highlightOwnName, settings.nameColor, settings.nameShadow,
                settings.displayPingAsNumber, settings.hidePing, settings.hidePingIfOver500);
        ListLayout layout = Objects.requireNonNull(version.compose(input, policy, canvas), "Version layout");
        paintLayout(canvas, layout, input);
        return layout;
    }

    /** Paints actual rich text, heads, glyphs and cosmetics in the adapter's column/order sequence. */
    public void paintLayout(Canvas canvas, ListLayout layout, Input input) {
        if (layout.header() != null && !settings.disableHeader) paintPane(canvas, layout.header(), "headerColor", settings.headerColor, input.colors());
        if (layout.background() != null) fill(canvas, layout.background(), "backgroundColor", settings.backgroundColor, input.colors());
        for (Column column : layout.columns()) for (Entry entry : column.entries()) {
            if (entry.rowBackground() != null) fill(canvas, entry.rowBackground(), "rowsColor", settings.rowsColor, input.colors());
            if (entry.head() != null && settings.displayPlayerHead) {
                PositionedHead head = entry.head();
                canvas.playerHead(head.head(), head.x(), head.y(), head.size());
            }
            paintText(canvas, entry.name());
            if (entry.logo() != null) renderLogo(canvas, entry.logo().x(), entry.logo().y(), entry.player().id(), input);
            if (entry.badge() != null) renderBadge(canvas, entry.badge().x(), entry.badge().y(), entry.player().id(), input);
            if (entry.score() instanceof NumberScore score) paintText(canvas, score.value());
            else if (entry.score() instanceof HeartScore hearts) {
                hearts.glyphs().forEach(canvas::sprite);
                hearts.labels().forEach(text -> paintText(canvas, text));
            }
            if (entry.ping() != null && !hidePing(entry.player().ping(), input.skyblock())) {
                PingSlot ping = entry.ping();
                if (!renderPing(canvas, entry.player().ping(), ping.numberRight(), ping.y(), input.colors())) ping.vanillaIcon().forEach(canvas::sprite);
            }
        }
        if (layout.footer() != null && !settings.disableFooter) paintPane(canvas, layout.footer(), "footerColor", settings.footerColor, input.colors());
    }
    private static void paintPane(Canvas canvas, Pane pane, String key, int color, ColorSource colors) {
        fill(canvas, pane.bounds(), key, color, colors);
        pane.lines().forEach(line -> paintText(canvas, line));
    }
    private static void fill(Canvas canvas, Rect rect, String key, int color, ColorSource colors) {
        canvas.fill(rect.x(), rect.y(), rect.width(), rect.height(), colors.sample(key, color, rect.x() + rect.y()));
    }
    private static void paintText(Canvas canvas, PositionedText text) {
        canvas.richText(text.text(), text.x(), text.y(), text.argb(), text.shadow());
    }
}
