package dev.lunarmodules.modules.potioneffects;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Portable implementation of PotionEffects and its C_03142 painter. */
public final class PotionEffects {
    public static final String ID = "POTION_EFFECTS";
    public static final String LEGACY_TEXTURE = "textures/gui/container/inventory.png";
    public enum Horizontal { LEFT, MIDDLE, RIGHT }
    public enum Vertical { TOP, MIDDLE, BOTTOM }
    public enum Anchor {
        TOP_LEFT(Horizontal.LEFT, Vertical.TOP), TOP_CENTER(Horizontal.MIDDLE, Vertical.TOP),
        TOP_RIGHT(Horizontal.RIGHT, Vertical.TOP), MIDDLE_LEFT(Horizontal.LEFT, Vertical.MIDDLE),
        MIDDLE_CENTER(Horizontal.MIDDLE, Vertical.MIDDLE), MIDDLE_RIGHT(Horizontal.RIGHT, Vertical.MIDDLE),
        BOTTOM_LEFT(Horizontal.LEFT, Vertical.BOTTOM), BOTTOM_CENTER_L(Horizontal.RIGHT, Vertical.BOTTOM),
        BOTTOM_CENTER_R(Horizontal.LEFT, Vertical.BOTTOM), BOTTOM_RIGHT(Horizontal.RIGHT, Vertical.BOTTOM);
        public final Horizontal horizontal;
        public final Vertical vertical;
        Anchor(Horizontal horizontal, Vertical vertical) { this.horizontal = horizontal; this.vertical = vertical; }
    }
    public static final class Exclusion {
        public final String key;
        public boolean excluded;
        private Exclusion(String key) { this.key = key; }
    }
    public static final class Settings {
        public boolean enabled = true;
        public float x = 10, y, scale = 1;
        public Anchor anchor = Anchor.MIDDLE_LEFT;
        public boolean showInInventory = true, showWhileTyping = true, effectName = true,
                potionBlink = true, textShadow = true, excludePerm, minimalMode, minimalModeHorizontal,
                background = true, border, formattedDurations, uppercasePotionNames, reversedText,
                hideModernIcons = true, colorNameBasedOnEffect;
        public float borderThickness = .5f;
        public int blinkDuration = 10;
        public int durationColor = -1, textColor = -1, backgroundColor = 1862270976, borderColor = -1627389952;
        public HudColor durationColorEffect, textColorEffect, backgroundColorEffect, borderColorEffect;
        public final Map<Integer, Exclusion> exclusions;
        public Settings(int version) {
            Map<Integer, Exclusion> options = new LinkedHashMap<>();
            String[] names = {"Speed", "Slowness", "Haste", "MiningFatigue", "Strength", "InstantHealth",
                    "InstantDamage", "JumpBoost", "Nausea", "Regen", "Resistance", "FireRes", "WaterBreathing",
                    "Invis", "Blindness", "NightVision", "Hunger", "Weakness", "Poison", "Wither",
                    "HealthBoost", "Absorption", "Saturation", "Glowing", "Levitation", "Luck", "BadLuck",
                    "SlowFalling", "ConduitPower", "DolphinsGrace"};
            int max = version >= 6 ? 30 : version >= 5 ? 27 : 23;
            for (int id = 1; id <= max; id++) options.put(id, new Exclusion("exclude" + names[id - 1]));
            if (version >= 6) {
                if (version < 22) options.put(31, new Exclusion("excludeBadOmen"));
                options.put(version >= 22 ? 31 : 32, new Exclusion("excludeHeroOfTheVillage"));
            }
            if (version >= 13) options.put(33, new Exclusion("excludeDarkness"));
            if (version >= 22) {
                String[] added = {"TrialOmen", "RaidOmen", "WindCharged", "Weaving", "Oozing", "Infested"};
                for (int i = 0; i < added.length; i++) options.put(34 + i, new Exclusion("exclude" + added[i]));
            }
            if (version >= 35) options.put(40, new Exclusion("excludeBreathOfTheNautilus"));
            exclusions = Collections.unmodifiableMap(options);
        }
    }
    /** iconIndex < 0 means the legacy effect has no status icon; registryKnown preserves null lookup. */
    public record Effect(int id, String translationKey, float durationTicks, int amplifier, int color,
                         boolean legacyDurationMax, boolean registryKnown, boolean badEffect, int iconIndex) {
        public Effect { Objects.requireNonNull(translationKey); }
    }
    public interface EffectProvider {
        Collection<Effect> activeEffects();
        String translate(String key);
        String vanillaDuration(Effect effect);
        boolean usesModernIcons();
        Effect createPreview(int id, String name, int ticks, int amplifier);
    }
    /** Local extension point for a HudCanvas adapter; texture and modern effect draws are required. */
    public interface Canvas extends HudCanvas {
        float textWidth(String text);
        float fontHeight();
        void push(float x, float y, float scale);
        void pop();
        void fill(float x, float y, float width, float height, int argb);
        void text(String text, float x, float y, int argb, boolean shadow);
        void texture(String resource, float x, float y, int u, int v, int width, int height, int argb);
        void effectIcon(Effect effect, float x, float y);
    }
    public record Frame(boolean chatOpen, boolean preview) {}
    public record Size(float width, float height) {}
    public record RenderResult(boolean visible, float x, float y, Size size, List<Effect> effects) {}
    private static final int[] LEGACY_COLORS = {0, -11141121, -10851199, -2506685, -11910633, -7134173,
            -515037, -5675670, -1, -11199158, -3318613, -7387667, -1795526, -13741415, -8420462,
            -14737629, -14737503, -10979757, -12038840, -11627727, -13293017, -492253, -14331227,
            -515037, -7036831, -3211265, -10895098, -4152243};
    private final int version;
    public final Settings settings;
    private final List<Effect> effects = new ArrayList<>();
    private int blinkTicks;
    private float width, height;
    private float originX, originY;

    public PotionEffects(int version) { this.version = version; settings = new Settings(version); }
    public String getId() { return ID; }
    public void onTick() { blinkTicks++; }
    public int blinkTicks() { return blinkTicks; }
    public Size size() { return new Size(width, height); }
    public List<Effect> effects() { return List.copyOf(effects); }
    /** These are consumed by host inventory/native-icon hooks, not visibility gates in the custom HUD. */
    public boolean showInInventory() { return settings.showInInventory; }
    public boolean hideModernIcons() { return settings.hideModernIcons; }
    public boolean permanent(Effect effect) {
        return version <= 5 && effect.legacyDurationMax || effect.durationTicks == -1 || effect.durationTicks > 72000;
    }
    public boolean excluded(Effect effect) {
        Exclusion option = settings.exclusions.get(effect.id);
        return settings.excludePerm && permanent(effect) || option != null && option.excluded;
    }
    public String duration(Effect effect, EffectProvider provider) {
        if (!settings.formattedDurations) return Objects.requireNonNull(provider.vanillaDuration(effect));
        return permanent(effect) ? "**:**" : formattedDuration((long) (effect.durationTicks / 20f) * 1000L);
    }
    public static String formattedDuration(long millis) {
        if (millis < 0) return "now";
        long seconds = millis / 1000, days = seconds / 86400, hours = seconds / 3600 % 24, minutes = seconds / 60 % 60;
        String value = " " + days + "d " + hours + "h " + minutes + "m " + seconds % 60 + "s";
        for (String zero : List.of(" 0d", " 0h", " 0m", " 0s")) {
            if (!value.contains(zero)) break;
            value = value.replaceFirst(zero, "");
        }
        return value.trim().isEmpty() ? "0s" : value.trim();
    }
    public static String amplifierSuffix(int amplifier) {
        return switch (amplifier) {
            case 1 -> " II"; case 2 -> " III"; case 3 -> " IV"; case 4 -> " V"; case 5 -> " VI";
            case 6 -> " VII"; case 7 -> " VIII"; case 8 -> " IX"; case 9 -> " X";
            default -> amplifier > 9 ? " " + (amplifier + 1) : "";
        };
    }
    public boolean durationVisible(float ticks) {
        if (ticks < 0) return true;
        if (settings.potionBlink && ticks <= settings.blinkDuration * 22) {
            if (blinkTicks > 20) blinkTicks = 0;
            return blinkTicks <= 10;
        }
        return true;
    }
    public boolean prepare(EffectProvider provider, Frame frame) {
        if (!settings.enabled || !settings.showWhileTyping && frame.chatOpen) return false;
        Collection<Effect> active = provider.activeEffects();
        boolean previewFixtures = frame.preview && (active == null || active.isEmpty());
        if (previewFixtures) {
            Map<Integer, Effect> defaults = new HashMap<>();
            defaults.put(1, Objects.requireNonNull(provider.createPreview(1, "speed", 1200, 3)));
            defaults.put(5, Objects.requireNonNull(provider.createPreview(5, "strength", 30, 3)));
            active = defaults.values();
        }
        effects.clear();
        if (active == null) throw new IllegalStateException("Active player effect collection is required outside preview");
        for (Effect effect : active) if (previewFixtures || !excluded(effect)) effects.add(effect);
        return !effects.isEmpty();
    }
    /** Uses previous-frame bounds for anchoring and the background, matching C_04309/C_03142. */
    public RenderResult render(Canvas canvas, EffectProvider provider, Frame frame, int viewportWidth, int viewportHeight) {
        return render(canvas, provider, frame, viewportWidth, viewportHeight, 1);
    }
    public RenderResult render(Canvas canvas, EffectProvider provider, Frame frame, int viewportWidth, int viewportHeight, float pixelRatio) {
        if (!prepare(provider, frame)) return new RenderResult(false, 0, 0, size(), effects());
        float scale = settings.scale;
        HudPlacement p = HudPlacement.calculate(dev.lunarmodules.core.Anchor.valueOf(settings.anchor.name()),
                viewportWidth, viewportHeight, width, height, settings.x, settings.y, scale).pixelAligned(pixelRatio);
        float x = p.x(), y = p.y();
        canvas.push(0, 0, scale);
        try { paint(canvas, provider, x, y); } finally { canvas.pop(); }
        return new RenderResult(true, x, y, size(), effects());
    }
    public RenderResult renderAt(Canvas canvas, EffectProvider provider, Frame frame, float x, float y) {
        if (!prepare(provider, frame)) return new RenderResult(false, x, y, size(), effects());
        paint(canvas, provider, x, y);
        return new RenderResult(true, x, y, size(), effects());
    }
    private void paint(Canvas canvas, EffectProvider provider, float x, float y) {
        originX = x; originY = y;
        if (settings.minimalMode) minimal(canvas, provider, x, y); else normal(canvas, provider, x, y);
    }
    private void border(Canvas c, float x, float y, float w, float h) {
        ColorPainter.border(c, x, y, w, h, settings.borderThickness, settings.borderColor, settings.borderColorEffect,
                originX, originY, width, height);
    }
    private void icon(Canvas c, EffectProvider provider, Effect effect, float x, float y) {
        if (provider.usesModernIcons()) c.effectIcon(effect, x, y);
        else if (effect.registryKnown && effect.iconIndex >= 0) {
            c.texture(LEGACY_TEXTURE, x, y, effect.iconIndex % 8 * 18, 198 + effect.iconIndex / 8 * 18, 18, 18, -1);
        }
    }
    private void minimal(Canvas c, EffectProvider provider, float x, float y) {
        boolean horizontal = settings.minimalModeHorizontal;
        float gap = settings.border ? settings.borderThickness * 2 + 3 : 3;
        float step = 41 + gap, w = 41 + gap - 3, h = w;
        x += Math.max(0, gap - 6); y += Math.max(0, gap - 6);
        int count = effects.size();
        if (count > 4) {
            if (!horizontal && settings.anchor.horizontal == Horizontal.RIGHT) x += count / 4 * step;
            else if (horizontal && settings.anchor.vertical == Vertical.BOTTOM) y += count / 4 * step;
        }
        for (int i = 0; i < count; i++) {
            Effect e = effects.get(i);
            if (settings.background) ColorPainter.background(c, x, y, 41, 41, settings.backgroundColor, settings.backgroundColorEffect);
            if (settings.border) border(c, x, y, 41, 41);
            if (durationVisible(e.durationTicks)) {
                String value = duration(e, provider);
                ColorPainter.text(c, value, x + 20.5f - c.textWidth(value) / 2, y + 41 - 41 / 3f + 1,
                        settings.durationColor, settings.durationColorEffect, settings.textShadow);
            }
            c.push(x + 20.5f - 9.5f, y + 20.5f - 13, 1);
            try { icon(c, provider, e, 0, 0); } finally { c.pop(); }
            float advance = step, extent = i != count - 1 && i < 3 ? step : 0, cross = 0, crossExtent = 0;
            if (i != count - 1 && (i + 1) % 4 == 0) {
                advance -= 4 * step;
                cross = (horizontal || settings.anchor.horizontal != Horizontal.RIGHT)
                        && (!horizontal || settings.anchor.vertical != Vertical.BOTTOM) ? step : -step;
                crossExtent = step;
            }
            if (horizontal) { x += advance; w += extent; y += cross; h += crossExtent; }
            else { y += advance; h += extent; x += cross; w += crossExtent; }
        }
        width = w; height = h;
    }
    private void normal(Canvas c, EffectProvider provider, float x, float y) {
        Horizontal side = settings.anchor.horizontal;
        if (settings.reversedText) side = side == Horizontal.LEFT ? Horizontal.RIGHT : side == Horizontal.RIGHT ? Horizontal.LEFT : side;
        if (settings.background) ColorPainter.background(c, x, y, width, height, settings.backgroundColor, settings.backgroundColorEffect);
        if (settings.border) border(c, x, y, width, height);
        if (side != Horizontal.MIDDLE) x += side == Horizontal.RIGHT ? -2 : 3;
        y += 3;
        int offset = 0;
        float max = 0;
        for (Effect e : effects) {
            boolean visible = durationVisible(e.durationTicks);
            float nameWidth = 0;
            if (settings.effectName) {
                String name = provider.translate(e.translationKey) + amplifierSuffix(e.amplifier);
                if (settings.uppercasePotionNames) name = name.toUpperCase(Locale.ROOT);
                nameWidth = c.textWidth(name) + 20;
                int color = settings.textColor;
                if (settings.colorNameBasedOnEffect) {
                    color = version >= 6 ? e.color | 0xff000000 : e.id > 0 && e.id < LEGACY_COLORS.length
                            ? LEGACY_COLORS[e.id] : e.registryKnown && e.badEffect ? -7335920 : -15691760;
                }
                if (settings.colorNameBasedOnEffect) c.text(name, x + textX(side, nameWidth), y + offset, color, settings.textShadow);
                else ColorPainter.text(c, name, x + textX(side, nameWidth), y + offset,
                        color, settings.textColorEffect, settings.textShadow);
                max = Math.max(max, nameWidth);
            }
            String value = duration(e, provider);
            float durationWidth = c.textWidth(value) + 20;
            if (visible) ColorPainter.text(c, value, x + textX(side, durationWidth), y + offset + (settings.effectName ? 10 : 5),
                    settings.durationColor, settings.durationColorEffect, settings.textShadow);
            float iconX = switch (side) { case RIGHT -> width - 20; case LEFT -> 0; case MIDDLE -> width / 2 - nameWidth / 2; };
            icon(c, provider, e, x + iconX, y + offset);
            max = Math.max(max, durationWidth);
            offset += 22;
        }
        width = max + 7; height = offset + 2;
    }
    private float textX(Horizontal side, float textWidth) {
        return switch (side) { case RIGHT -> width - textWidth; case LEFT -> 20; case MIDDLE -> width / 2 - textWidth / 2 + 20; };
    }
}
