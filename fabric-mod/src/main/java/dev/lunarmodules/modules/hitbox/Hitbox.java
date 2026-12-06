package dev.lunarmodules.modules.hitbox;

import dev.lunarmodules.core.HudColor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Exact portable settings/classification/distance/lifecycle owner. See render boundary below. */
public final class Hitbox {
    public static final String ID = "HITBOX";
    // Original C_03219.f_09299 is static: the latest constructor wins for type lookup.
    private static final Map<String,Config> REGISTRY = new LinkedHashMap<>();
    public enum LinePattern {
        SOLID(1, 65535), DASHED(3, 65280), DOTTED(1, 43690);
        private final int factor, pattern;
        LinePattern(int factor, int pattern) { this.factor = factor; this.pattern = pattern; }
        public int factor() { return factor; }
        public int pattern() { return pattern; }
        public String id() { return "hitbox." + name().toLowerCase(Locale.ROOT); }
    }
    /** Independent native instanceof/type predicates; overlap is intentionally supported. */
    public enum Trait {
        PLAYER, ITEM, EXP_ORB, ITEM_FRAME, FIREWORK, WITHER_SKULL, SNOWBALL, FIREBALL,
        ARROW, PROJECTILE, MONSTER, PASSIVE_00783, PASSIVE_00799
    }
    public interface Entity {
        boolean has(Trait trait);
        int blockX();
        int blockY();
        int blockZ();
    }
    public interface DebugBoundingBoxes {
        boolean showDebugBoundingBox();
        void setDebugBoundingBox(boolean enabled);
    }
    @FunctionalInterface public interface EnablementSetting { void setEnabled(boolean enabled); }

    public static final class Settings {
        public LinePattern hitboxLinePattern = LinePattern.SOLID;
        public boolean maxDistanceToggle = false;
        /** Source integer range [1,128]. */
        public int maxDistance = 64;
        public void setMaxDistance(int value) { maxDistance = Math.max(1, Math.min(128, value)); }
    }
    public final class Config {
        private final String type;
        private final Trait trait;
        /** Source float range [1,5], constructor has no explicit precision argument. */
        public float lineWidth = 1.0f;
        public HudColor lineColor = HudColor.constant(0xffffffff);
        public boolean lookVector = false;
        public boolean show = true;
        public void setLineWidth(float value) {
            if (Float.compare(value, 1.0f) < 0) value = 1.0f;
            if (Float.compare(value, 5.0f) > 0) value = 5.0f;
            lineWidth = value; // precision operand 0: no rounding
        }
        private Config(String type, Trait trait) { this.type = type; this.trait = trait; }
        public String type() { return type; }
        public String lineWidthKey() { return "hitbox" + type + "LineWidth"; }
        public String lineColorKey() { return "hitbox" + type + "LineColor"; }
        public String lookVectorKey() { return "hitbox" + type + "LookVector"; }
        public String showKey() { return "hitbox" + type + "Show"; }
        private boolean matches(Entity entity) {
            if (trait == null) return true;
            if (trait == Trait.PASSIVE_00783) return entity != null &&
                    (entity.has(Trait.PASSIVE_00783) || entity.has(Trait.PASSIVE_00799));
            return entity != null && entity.has(trait);
        }
        /** m_16904: block coordinates, inclusive radius, Java int overflow and exact term order. */
        public boolean shouldRender(Entity localPlayer, Entity entity) {
            if (localPlayer == null || entity == null) return false;
            if (!show) return false;
            if (settings.maxDistanceToggle) {
                int max = settings.maxDistance;
                int x = localPlayer.blockX() - entity.blockX();
                int y = localPlayer.blockY() - entity.blockY();
                int z = localPlayer.blockZ() - entity.blockZ();
                return x * x + y * y + z * z <= max * max;
            }
            return true;
        }
    }

    private final Settings settings;
    private final List<Config> configs;
    private final Config mob;
    private boolean enabled;

    public Hitbox() { this(new Settings()); }
    public Hitbox(Settings settings) {
        this.settings = Objects.requireNonNull(settings);
        configs = List.of(new Config("Player", Trait.PLAYER), new Config("Item", Trait.ITEM),
                new Config("ExpOrb", Trait.EXP_ORB), new Config("ItemFrame", Trait.ITEM_FRAME),
                new Config("Firework", Trait.FIREWORK), new Config("WitherSkull", Trait.WITHER_SKULL),
                new Config("Snowball", Trait.SNOWBALL), new Config("Fireball", Trait.FIREBALL),
                new Config("Arrow", Trait.ARROW), new Config("Projectile", Trait.PROJECTILE),
                new Config("Monster", Trait.MONSTER), new Config("Passive", Trait.PASSIVE_00783),
                new Config("Other", null));
        mob = new Config("Mob", null); // legacy hidden config; not in the UI/classifier list
        for (Config c : configs) REGISTRY.put(c.type, c);
        REGISTRY.put(mob.type, mob);
    }
    public Settings settings() { return settings; }
    public boolean isEnabled() { return enabled; }
    public List<Config> configs() { return configs; }
    public Config mobConfig() { return mob; }
    public Config config(String exactType) { return REGISTRY.get(exactType); }
    public Config classify(Entity entity) {
        Objects.requireNonNull(entity, "Native predicate method references reject a null entity");
        for (Config c : configs) if (c.matches(entity)) return c;
        return configs.get(configs.size() - 1);
    }
    /** m_14963: callback must be dispatched after native effective enablement resolution. */
    public void setEnabled(boolean enabled, DebugBoundingBoxes dispatcher) {
        Objects.requireNonNull(dispatcher).setDebugBoundingBox(enabled);
        this.enabled = enabled;
    }
    /** Global C_04508 listener is active even while the module is disabled. */
    public boolean synchronizeFromDispatcher(DebugBoundingBoxes dispatcher, EnablementSetting setting) {
        boolean debug = Objects.requireNonNull(dispatcher).showDebugBoundingBox();
        if (enabled && !debug) {
            Objects.requireNonNull(setting).setEnabled(false);
            return true;
        } else if (!enabled && debug) {
            Objects.requireNonNull(setting).setEnabled(true);
            return true;
        }
        return false;
    }

    /**
     * No bundled caller consumes Config width/color/look-vector or LinePattern. The actual
     * version-injected debug-bounding-box renderer is absent. Never fabricate AABB edges,
     * eye boxes, look-vector lengths, interpolation, or render state from vanilla lore.
     *
     * Config.shouldRender and classify are independently usable by an evidenced adapter.
     * This explicit boundary prevents a settings-only implementation posing as a renderer.
     */
    public void renderNativeHitbox() {
        throw new UnsupportedOperationException("Missing version-injected Hitbox debug-bounding-box consumer: "
                + "C_00401.bridge$setDebugBoundingBox/showDebugBoundingBox; Config m_16904/"
                + "m_16905/m_16906/m_16907 and LinePattern factor/pattern have no bundled render caller. "
                + "AABB vertices, eye/look geometry, interpolation and GPU passes cannot be recovered from this JAR.");
    }
}
