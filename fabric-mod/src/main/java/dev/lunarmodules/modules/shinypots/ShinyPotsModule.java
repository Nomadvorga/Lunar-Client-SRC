package dev.lunarmodules.modules.shinypots;

import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;

/** ShinyPots. Native glint composition is explicitly unavailable in the supplied original. */
public final class ShinyPotsModule {
    public static final String ID = "SHINY_POTS";
    public static final int DEFAULT_COLOR = -8372020;
    public final Settings settings = new Settings();
    private final HashMap<Integer, Integer> damageColors = new HashMap<>();
    private final HashMap<String, Integer> nameColors = new HashMap<>();
    public enum GlintShape {
        SQUARE("squareGlint"), BOTTLE("bottleGlint");
        public final String translationKey;
        GlintShape(String key) { translationKey = key; }
        public String id() { return name(); }
    }
    public static final class Settings {
        public boolean enabled, coloredPotions, renderGlintBehindPotion, renderEntireSlot;
        public GlintShape glintShape = GlintShape.SQUARE;
        public void reset() { enabled = coloredPotions = renderGlintBehindPotion = renderEntireSlot = false; glintShape = GlintShape.SQUARE; }
    }
    public interface Item {
        String displayName();
        int itemDamage();
    }
    @FunctionalInterface public interface ItemColors {
        /** Exact C_00652.m_01868().m_00904().bridge$getColorFromItemStack(stack, tintIndex). */
        int color(Item item, int tintIndex);
    }
    /** ShinyPots.m_14983. First layer is returned without forcing opaque alpha. */
    public int color(int[] tintLayers) {
        if (!settings.coloredPotions) return DEFAULT_COLOR;
        return tintLayers.length == 0 ? 0 : tintLayers[0];
    }
    /** ShinyPots.m_14984. Thresholds are source integer predicates, not inferred release names. */
    public int color(Item item, int version, ItemColors colors) {
        if (!settings.coloredPotions) return DEFAULT_COLOR;
        if (version >= 28) throw new UnsupportedOperationException("Use the Layer States for color in 1.21.4+!");
        if (version >= 5) {
            String name = item.displayName();
            Integer value = nameColors.get(name);
            if (value == null) {
                value = Objects.requireNonNull(colors, "C_00263 native item-color bridge").color(item, 0) | 0xFF000000;
                nameColors.put(name, value);
            }
            return value;
        }
        int damage = item.itemDamage();
        Integer value = damageColors.get(damage);
        if (value == null) {
            value = Objects.requireNonNull(colors, "C_00263 native item-color bridge").color(item, 0) | 0xFF000000;
            damageColors.put(damage, value);
        }
        return value;
    }
    public boolean squareGlint() { return settings.glintShape == GlintShape.SQUARE; }
    public int damageCacheSize() { return damageColors.size(); }
    public int nameCacheSize() { return nameColors.size(); }

    /** Captures all recovered native hook inputs; does not claim to synthesize missing GPU passes. */
    public record GlintRequest(int color, GlintShape shape, boolean renderBehindPotion, boolean entireSlot) {}
    public Optional<GlintRequest> request(int[] tintLayers) {
        if (!settings.enabled) return Optional.empty();
        return Optional.of(new GlintRequest(color(tintLayers), settings.glintShape, settings.renderGlintBehindPotion, settings.renderEntireSlot));
    }
    public Optional<GlintRequest> request(Item item, int version, ItemColors colors) {
        if (!settings.enabled) return Optional.empty();
        return Optional.of(new GlintRequest(color(item, version, colors), settings.glintShape, settings.renderGlintBehindPotion, settings.renderEntireSlot));
    }
    /** No invented quads, slot offsets, chroma blend, stencil/depth state or shader clock. */
    public void renderUnavailable(GlintRequest request) {
        Objects.requireNonNull(request);
        throw new UnsupportedOperationException("Missing version implementation/consumer of C_00428.bridge$getShinyPotion(int), C_00375 render-state setup/clear, and native ShinyPots item hooks; original lunar-original.jar only contains the bridge interface");
    }
    public Properties save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(settings.enabled)); p.setProperty("coloredPotions", Boolean.toString(settings.coloredPotions));
        p.setProperty("renderGlintBehindPotion", Boolean.toString(settings.renderGlintBehindPotion)); p.setProperty("renderEntireSlot", Boolean.toString(settings.renderEntireSlot));
        p.setProperty("glintShape", settings.glintShape.id());
        return p;
    }
    public void load(Properties p) {
        if (p.containsKey("enabled")) settings.enabled = Boolean.parseBoolean(p.getProperty("enabled"));
        if (p.containsKey("coloredPotions")) settings.coloredPotions = Boolean.parseBoolean(p.getProperty("coloredPotions"));
        if (p.containsKey("renderGlintBehindPotion")) settings.renderGlintBehindPotion = Boolean.parseBoolean(p.getProperty("renderGlintBehindPotion"));
        if (p.containsKey("renderEntireSlot")) settings.renderEntireSlot = Boolean.parseBoolean(p.getProperty("renderEntireSlot"));
        if (p.containsKey("glintShape")) settings.glintShape = GlintShape.valueOf(p.getProperty("glintShape"));
    }
    /** Source has no color-cache clear on disable/reset/resource reload: preserve those caches. */
    public void reset() { settings.reset(); }
}
