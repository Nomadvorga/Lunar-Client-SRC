package dev.lunarmodules.modules.totemcounter;

import dev.lunarmodules.core.Anchor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/** Totem pop events, name/tab component mutations, and the inventory/pop HUD child. */
public final class TotemCounterModule {
    public static final String ID = "TOTEM_COUNTER";
    public static final String HUD_ID = "TOTEM_COUNTER_HUD_CHILD";
    public static final String RESET_MESSAGE = "[Totem Counter] Successfully reset all totem pops.";
    private static final Pattern FORMATTING = Pattern.compile("(?i)§[0-9A-FK-OR]");

    public static final class Settings {
        public boolean enabled = false;
        public boolean showNametag = true, showTabList = true, separateNametag = false;
        public boolean renderFirst = false, flip = false, showPrefix = false;
        public boolean showForSelf = true, countColor = true;
        public int prefixColor = -171;
        /** KEY_NONE is an unbound value, independent of a particular game's keycode. */
        public Keybind resetCountersKeybind = Keybind.UNBOUND;
    }
    public record Keybind(String id) { public static final Keybind UNBOUND = new Keybind("KEY_NONE"); }
    public enum HudType {
        POPS("pops"), COUNT("count");
        public final String id;
        HudType(String id) { this.id = id; }
    }
    public static final class HudSettings {
        public boolean enabled = true;
        public boolean iconMode = true, showPrefix = true, flip = false;
        public HudType totemHudType = HudType.COUNT;
        public float x = 10, y = 10, scale = 1;
        public Anchor anchor = Anchor.BOTTOM_RIGHT;
        public final String defaultAnchor = "BOTTOM_RIGHT";
        public boolean background = true, brackets = true;
        public boolean staticBackgroundWidth = true, staticBackgroundHeight = true;
        public int backgroundWidth = 64, backgroundHeight = 18;
        public boolean border = false, textShadow = true;
        public int textColor = -1, bracketColor = -1;
        public int backgroundColor = 1862270976, borderColor = -1627389952;
        public float borderThickness = 0.5f;
        // Original HudSize: (10,18,22,50,64,80); scale range 0.25..5.
    }
    /** Foreign rich components can be retained intact in Composite children. */
    public interface Component { String plainText(); }
    public record Run(String text, int rgb) {
        public Run { Objects.requireNonNull(text); rgb &= 0xffffff; }
    }
    public record Text(List<Run> runs) implements Component {
        public Text { runs = List.copyOf(runs); }
        public String plainText() {
            StringBuilder result = new StringBuilder();
            for (Run run : runs) result.append(run.text());
            return result.toString();
        }
    }
    public record Composite(List<Component> children) implements Component {
        public Composite { children = List.copyOf(children); }
        public String plainText() {
            StringBuilder result = new StringBuilder();
            for (Component child : children) result.append(child.plainText());
            return result.toString();
        }
    }
    public static Text text(String text, int rgb) { return new Text(List.of(new Run(text, rgb))); }
    public enum Item { TOTEM_OF_UNDYING, OTHER }
    public record Stack(Item item, int count) {}
    /** Null slots are valid; the source scans main, armor and offhand, in that order. */
    public record Inventory(List<Stack> main, List<Stack> armor, List<Stack> offhand) {
        public Inventory {
            main = immutableSlots(main); armor = immutableSlots(armor); offhand = immutableSlots(offhand);
        }
        private static List<Stack> immutableSlots(List<Stack> value) {
            return Collections.unmodifiableList(new ArrayList<>(value));
        }
    }
    public record Player(UUID uuid, Inventory inventory) {
        public Player { Objects.requireNonNull(uuid); Objects.requireNonNull(inventory); }
    }
    /** Mirrors C_04494's selected-name bookkeeping, including its index-zero fallback. */
    public static final class NametagEvent {
        public final UUID entityUuid;
        public final boolean player;
        public boolean cancelled;
        public final List<Component> lines;
        private Component name;
        public NametagEvent(UUID entityUuid, boolean player, boolean cancelled,
                            List<Component> lines, Component name) {
            this.entityUuid = entityUuid; this.player = player; this.cancelled = cancelled;
            this.lines = new ArrayList<>(lines); this.name = name;
        }
        public Component name() { return lines.isEmpty() ? null : name == null ? lines.get(0) : name; }
        public void name(Component value) {
            if (!lines.isEmpty()) {
                int index = Math.max(0, lines.indexOf(name()));
                lines.set(index, value); name = value;
            }
        }
    }
    public static final class TabEvent {
        public final UUID playerUuid;
        public final Component original;
        public Component component;
        public boolean changed;
        public TabEvent(UUID playerUuid, Component component) {
            this.playerUuid = Objects.requireNonNull(playerUuid);
            this.original = this.component = Objects.requireNonNull(component);
        }
    }
    @FunctionalInterface
    public interface Chat { void message(String message); }
    /** Explicit minimum-version predicate from the original version capability contract. */
    @FunctionalInterface
    public interface VersionGate { boolean supported(); }
    public interface Canvas {
        float textWidth(Component component);
        float fontHeight();
        void push();
        void pop();
        void translate(float x, float y, float z);
        void scale(float x, float y, float z);
        void fill(float x, float y, float width, float height, int argb);
        /**
         * Absolute rectangle endpoints and vertex colors in TL, TR, BR, BL order.
         * The diagonal selects the two triangles used by C_02046.
         */
        default void gradient(float left, float top, float right, float bottom,
                              int topLeft, int topRight, int bottomRight, int bottomLeft,
                              boolean diagonalTopLeftToBottomRight) {
            if (topLeft != topRight || topLeft != bottomRight || topLeft != bottomLeft)
                throw new UnsupportedOperationException("Canvas must implement gradient quads");
            fill(left, top, right - left, bottom - top, topLeft);
        }
        void component(Component value, float x, float y, int argb, boolean shadow);
        /** Legacy serialization must preserve this component's embedded count colors. */
        void legacyComponent(Component value, float x, float y, int baseArgb, boolean shadow);
        /** C_00148.getTextContentForRendering, including native rich styles and translations. */
        default String legacyString(Component value) {
            throw new UnsupportedOperationException("Canvas must serialize rich components for the font bridge");
        }
        /** bridge$getStringWidth of the serialized string, not rich-component width. */
        default float stringWidth(String value) {
            throw new UnsupportedOperationException("Canvas must measure legacy strings");
        }
        /** Actual bridge$drawString return value, including native rounding and shadow advance. */
        default float drawLegacyString(String value, float x, float y, int argb, boolean shadow) {
            throw new UnsupportedOperationException("Canvas must draw legacy strings and return the font endpoint");
        }
        void beginItemLighting();
        void item(Item item, int x, int y);
        void endItemLightingAndResetColor();
    }
    /** SOLID_HUD_COLORS is the default; PortableHudColors implements the animated source paths. */
    public interface HudColors {
        int bracketRgb(int configuredArgb); // original bracket option is evaluated at coordinate 0
        void background(Canvas canvas, int configuredArgb, float x, float y, float width, float height);
        void border(Canvas canvas, int configuredArgb, float x, float y, float width, float height, float thickness);
        /** C_02748.m_12807 samples the renderer's bounds, independently of the draw rectangle. */
        default void border(Canvas canvas, int configuredArgb, float x, float y, float width, float height,
                            float thickness, HudBounds sourceBounds) {
            border(canvas, configuredArgb, x, y, width, height, thickness);
        }
        void iconCount(Canvas canvas, Component value, float x, float y, int configuredArgb, boolean shadow);
    }
    public record HudBounds(float x, float y, float width, float height) {}
    /** Implements the original default, non-chroma C_02748 branches with actual primitives. */
    public static final HudColors SOLID_HUD_COLORS = new HudColors() {
        public int bracketRgb(int argb) { return argb & 0xffffff; }
        public void background(Canvas canvas, int argb, float x, float y, float width, float height) {
            canvas.fill(x, y, width, height, argb);
        }
        public void border(Canvas canvas, int argb, float x, float y, float width, float height, float thickness) {
            float t = thickness * 2;
            canvas.fill(x - t, y - t, width + 2 * t, t, argb);
            canvas.fill(x - t, y + height, width + 2 * t, t, argb);
            canvas.fill(x - t, y, t, height, argb);
            canvas.fill(x + width, y, t, height, argb);
        }
        public void iconCount(Canvas canvas, Component value, float x, float y, int argb, boolean shadow) {
            // C_02748.m_12796 calls C_04929.m_26604(color, 4) before the font bridge.
            int fontArgb = (argb >>> 24) < 4 ? (argb & 0xffffff) | (4 << 24) : argb;
            canvas.legacyComponent(value, x, y, fontArgb, shadow);
        }
    };
    /** The caller supplies the common mover's unscaled anchor coordinates and effective scale. */
    public record HudFrame(float x, float y, float scale, Player localPlayer) {}
    public record HudResult(boolean visible, float width, float height, Component value) {}

    private final Settings settings;
    private final HudSettings hud;
    private final VersionGate version;
    private final Map<UUID, Integer> pops = new HashMap<>();
    public TotemCounterModule(VersionGate version) { this(new Settings(), new HudSettings(), version); }
    public TotemCounterModule(Settings settings, HudSettings hud, VersionGate version) {
        this.settings = Objects.requireNonNull(settings); this.hud = Objects.requireNonNull(hud);
        this.version = Objects.requireNonNull(version);
    }
    public Settings settings() { return settings; }
    public HudSettings hudSettings() { return hud; }
    public boolean enabled() { return settings.enabled && version.supported(); }
    public int pops(UUID uuid) { return pops.getOrDefault(uuid, 0); }
    public Map<UUID, Integer> counters() { return Collections.unmodifiableMap(new HashMap<>(pops)); }
    public void onTotemPop(UUID uuid) {
        if (enabled()) pops.put(uuid, pops.getOrDefault(uuid, 0) + 1);
    }
    public void onChat(String message) {
        if (!enabled()) return;
        String plain = FORMATTING.matcher(message).replaceAll("");
        if (plain.contains("Winners:") || plain.contains("has won the round.")
                || plain.contains("has won the game!") || plain.contains("Winner: NONE!")) pops.clear();
    }
    public void onWorldReset() { if (enabled()) pops.clear(); } // C_04380
    public void onLocalPlayerDeath() { if (enabled()) pops.clear(); } // C_04518
    /** Both the action button and keybind use this exact reset action. Null means no local player. */
    public void resetCounters(Chat localPlayerChat) {
        pops.clear();
        if (localPlayerChat != null) localPlayerChat.message(RESET_MESSAGE);
    }

    public int color(int count, boolean popCount) {
        if (!settings.countColor) return 0xffffff;
        return switch (count) {
            case 0, 1, 2 -> popCount ? 0x55ff55 : 0xff5555;
            case 3, 4 -> popCount ? 0x00aa00 : 0xffaa00;
            case 5, 6 -> 0xffff55;
            case 7, 8 -> popCount ? 0xffaa00 : 0x00aa00;
            default -> popCount ? 0xff5555 : 0x55ff55;
        };
    }
    public Text formatCount(int count, boolean popCount, boolean separator, boolean prefix, boolean flip) {
        List<Run> runs = new ArrayList<>();
        if (separator && flip) runs.add(new Run(" | ", 0xaaaaaa));
        String word = count != 0 && count <= 1 && flip ? "Totem" : "Totems";
        if (prefix && !flip) runs.add(new Run(word + ": ", settings.prefixColor));
        runs.add(new Run((count != 0 && popCount ? "-" : "") + count, color(count, popCount)));
        if (prefix && flip) runs.add(new Run(" " + word, settings.prefixColor));
        if (separator && !flip) runs.add(new Run(" | ", 0xaaaaaa));
        return new Text(runs);
    }
    private static Composite combine(Component first, Component second) {
        return new Composite(List.of(first, second));
    }
    private boolean include(UUID target, UUID self) {
        return (settings.showForSelf || !target.equals(self)) && pops.containsKey(target);
    }
    public void decorateNametag(NametagEvent event, UUID self) {
        if (!enabled() || event.cancelled || event.lines.isEmpty() || !settings.showNametag
                || !event.player || !include(event.entityUuid, self)) return;
        Component count = formatCount(pops(event.entityUuid), true, !settings.separateNametag,
                settings.showPrefix, settings.flip);
        if (settings.separateNametag) {
            if (settings.renderFirst) event.lines.add(0, count); else event.lines.add(count);
        } else event.name(settings.flip ? combine(event.name(), count) : combine(count, event.name()));
    }
    public void decorateTab(TabEvent event, UUID self) {
        if (!enabled() || !settings.showTabList || !include(event.playerUuid, self)) return;
        Component count = formatCount(pops(event.playerUuid), true, true, false, settings.flip);
        event.component = settings.flip ? combine(event.component, count) : combine(count, event.component);
        event.changed = true;
    }
    /** Host name renderer supplies each existing line's actual transform/coordinates. */
    public void renderNametagLine(Canvas canvas, NametagEvent event, int line, float x, float y, boolean shadow) {
        if (!event.cancelled) canvas.component(event.lines.get(line), x, y, -1, shadow);
    }
    public void renderTab(Canvas canvas, TabEvent event, float x, float y, boolean shadow) {
        canvas.component(event.component, x, y, -1, shadow);
    }
    public int inventoryCount(Inventory inventory) {
        int count = 0;
        for (List<Stack> group : List.of(inventory.main(), inventory.armor(), inventory.offhand())) {
            for (Stack stack : group) if (stack != null && stack.item() == Item.TOTEM_OF_UNDYING) count += stack.count();
        }
        return count;
    }
    public Text hudValue(Player self, boolean prefix) {
        if (self == null) return text("Totems", 0xffffff);
        boolean isPops = hud.totemHudType == HudType.POPS;
        int count = isPops ? pops(self.uuid()) : inventoryCount(self.inventory());
        return formatCount(count, isPops, false, prefix, hud.flip);
    }
    public HudResult render(Canvas canvas, HudFrame frame) {
        return render(canvas, frame, SOLID_HUD_COLORS);
    }
    /** PortableHudColors consumes the shared HudColor/ChromaColor implementations. */
    public HudResult render(Canvas canvas, HudFrame frame, HudColors colors) {
        Objects.requireNonNull(colors);
        if (!enabled() || !hud.enabled) return new HudResult(false, 0, 0, null);
        boolean icon = frame.localPlayer() != null && hud.iconMode;
        Component value = hudValue(frame.localPlayer(), !icon && hud.showPrefix);
        if (!icon && !hud.background && hud.brackets) {
            // The component source samples the bracket option separately for each bracket.
            value = new Composite(List.of(text("[", colors.bracketRgb(hud.bracketColor)), value,
                    text("]", colors.bracketRgb(hud.bracketColor))));
        }
        float textWidth = icon ? canvas.stringWidth(canvas.legacyString(value)) : canvas.textWidth(value);
        float height = icon ? 24 : hud.background && hud.staticBackgroundHeight
                ? hud.backgroundHeight : canvas.fontHeight() + (hud.background ? 8 : 0);
        float width = icon ? 24 : hud.background && hud.staticBackgroundWidth
                ? hud.backgroundWidth : textWidth + (hud.background ? 8 : 0);
        canvas.push();
        try {
            canvas.scale(frame.scale(), frame.scale(), 1);
            float x = frame.x(), y = frame.y();
            if (hud.background) {
                colors.background(canvas, hud.backgroundColor, x, y, width, height);
                if (hud.border) colors.border(canvas, hud.borderColor, x, y, width, height,
                        hud.borderThickness, new HudBounds(x, y, width, height));
            }
            if (icon) {
                canvas.beginItemLighting();
                try {
                    canvas.push();
                    try { canvas.translate(x + 4, y + 3.5f, 0); canvas.item(Item.TOTEM_OF_UNDYING, 0, 0); }
                    finally { canvas.pop(); }
                } finally { canvas.endItemLightingAndResetColor(); }
                canvas.push();
                try {
                    canvas.translate(0, 0, 500);
                    colors.iconCount(canvas, value, x + 24 - textWidth - 2,
                            y + 24 - canvas.fontHeight() - 1, hud.textColor, hud.textShadow);
                } finally { canvas.pop(); }
            } else {
                canvas.component(value, x + width / 2 - textWidth / 2,
                        y + (height / 1.88f - canvas.fontHeight() / 2 + 0.5f), -1, hud.textShadow);
            }
        } finally { canvas.pop(); }
        return new HudResult(true, width, height, value);
    }
}
