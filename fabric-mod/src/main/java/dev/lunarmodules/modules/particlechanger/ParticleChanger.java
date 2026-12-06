package dev.lunarmodules.modules.particlechanger;

import java.util.*;
import java.util.function.LongSupplier;

/** Portable decisions and math of ParticleChanger/C_03021/C_03022. */
public final class ParticleChanger implements AutoCloseable {
    public static final String ID = "PARTICLE_CHANGER";
    public enum ColorMode { OVERLAY, RECOLOR }
    public enum CopyOption { SCALE, PARTICLE_MULTIPLIER, HIDE_PARTICLE, OVERLAY_COLOR, COLOR, COLOR_MODE }
    public record NativeParticle(int id, String name) { public NativeParticle { Objects.requireNonNull(name); } }
    public record Vec3(double x, double y, double z) {}
    public interface World {}
    public interface Entity {
        World world();
        boolean living(); // instanceof C_00799, not guessed from player status
        boolean player(); // instanceof C_00777; both may be true
        boolean invisible();
        boolean alive();
        boolean wasJustHurt();
        double x(); double y(); double z(); float height();
    }
    public record PreAttack(Entity target, Vec3 hitPos, boolean eventImplementsC00767) {}
    public interface Effects {
        void emitParticleAtEntity(Entity target, ParticleType type);
        void spawnBloodParticles(World world, double x, double y, double z);
    }
    public static final class SpawnEvent {
        public final ParticleType type;
        public boolean cancelled;
        public SpawnEvent(ParticleType type, boolean cancelled) { this.type = type; this.cancelled = cancelled; }
    }
    public static final class Settings {
        public boolean alwaysEnchantStrikes, hideFirstPersonParticles, hideBlockBreakParticles, hideAllParticles;
    }
    public static final class ChildSettings {
        public boolean enabled, overlayColor, hideParticle;
        public ColorMode colorMode = ColorMode.OVERLAY;
        public ColorOption color = new ColorOption(-1);
        public float scale = 1.0f, particleMultiplier = 1.0f;
        public void validate() {
            range(scale, .25f, 2, "scale"); range(particleMultiplier, .25f, 10, "particleMultiplier");
            Objects.requireNonNull(color); Objects.requireNonNull(colorMode);
        }
    }
    public static final class BloodSettings {
        public boolean playerBloodParticles = true, entityBloodParticles = true, selfBloodParticles = true;
        public boolean playBloodSound;
    }
    public final class Child {
        private final ParticleType type;
        private final String id;
        private ChildSettings settings = new ChildSettings();
        private Child(ParticleType type, Locale sourceLocale) {
            this.type = type;
            this.id = type == ParticleType.BLOOD ? "PARTICLE_CHANGER_BLOOD_CHILD" : type.childId(sourceLocale);
        }
        public ParticleType type() { return type; }
        public String id() { return id; }
        public ChildSettings settings() { return settings; }
        /** Source restriction concerns a non-null current server record, not world multiplayer. */
        public boolean disallowed(boolean hasCurrentServerData) {
            return hasCurrentServerData && (type == ParticleType.BLOCK || type == ParticleType.BUBBLE || type == ParticleType.BUBBLE_POP);
        }
        public boolean isActive(boolean hasCurrentServerData) { return settings.enabled && !disallowed(hasCurrentServerData); }
        public boolean hidden() { return settings.enabled && settings.hideParticle; }
        public int amount(Random random, boolean hasCurrentServerData) {
            if (!isActive(hasCurrentServerData)) return 1;
            settings.validate();
            float multiplier = settings.particleMultiplier;
            int count = (int) multiplier;
            float fraction = multiplier - count;
            if (Objects.requireNonNull(random).nextFloat() <= fraction) count++;
            return count;
        }
        /** Direct native-hook helpers deliberately have no isActive guard, as in C_03021. */
        public float red(float original, float w, float h, LongSupplier clock) { return channel(original, settings.color.at(0, w, h, clock) >> 16 & 255); }
        public float green(float original, float w, float h, LongSupplier clock) { return channel(original, settings.color.at(0, w, h, clock) >> 8 & 255); }
        public float blue(float original, float w, float h, LongSupplier clock) { return channel(original, settings.color.at(0, w, h, clock) & 255); }
        private float channel(float original, int channel) {
            if (!settings.overlayColor) return original;
            float chosen = channel / 255.0f;
            return settings.colorMode == ColorMode.OVERLAY ? original * chosen : chosen;
        }
        public float alpha(float original, float w, float h, LongSupplier clock) {
            return settings.overlayColor ? (settings.color.at(0, w, h, clock) >>> 24) / 255.0f : original;
        }
        public float scale(float original) { settings.validate(); return original * settings.scale; }
        public double offset(Random random, double original) { return original + random.nextFloat(-.2f, .2f); }
        public double velocity(Random random, double original) { return original * random.nextFloat(.6f, 1.3f); }
    }

    private final EnumMap<ParticleType, Child> children = new EnumMap<>(ParticleType.class);
    private final Map<Integer, ParticleType> byId = new HashMap<>();
    private final Map<String, ParticleType> byName = new HashMap<>();
    private Settings settings = new Settings();
    private BloodSettings bloodSettings = new BloodSettings();
    private boolean enabled;
    private Entity attacked;
    private Vec3 hit;

    /** Registry availability and C_04834.f_16008 are explicit version inputs. BLOOD is always first. */
    public ParticleChanger(Map<ParticleType, NativeParticle> registry, boolean sourceF16008) {
        this(registry, sourceF16008, Locale.getDefault());
    }
    /** Source String.toUpperCase() captures the native default locale when each child is created. */
    public ParticleChanger(Map<ParticleType, NativeParticle> registry, boolean sourceF16008, Locale sourceLocale) {
        Objects.requireNonNull(registry);
        Objects.requireNonNull(sourceLocale);
        children.put(ParticleType.BLOOD, new Child(ParticleType.BLOOD, sourceLocale));
        for (ParticleType type : ParticleType.values()) {
            if (type == ParticleType.BLOOD) continue;
            NativeParticle data = registry.get(type);
            if (sourceF16008 || data != null) children.put(type, new Child(type, sourceLocale));
            if (data != null) { byId.put(data.id(), type); byName.put(data.name(), type); }
        }
    }
    public Settings settings() { return settings; }
    public BloodSettings bloodSettings() { return bloodSettings; }
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public Child child(ParticleType type) { return type == null ? null : children.get(type); }
    public List<Child> children() { return List.copyOf(children.values()); }
    public ParticleType fromNativeId(int id) { return byId.get(id); }
    public ParticleType fromNativeName(String name) { return byName.get(name); }
    public boolean hideFirstPersonParticles() { return enabled && settings.hideFirstPersonParticles; }
    public boolean hideBlockBreakParticles() { return enabled && settings.hideBlockBreakParticles; }
    public boolean playBloodSound() { return child(ParticleType.BLOOD).settings.enabled && bloodSettings.playBloodSound; }
    public void setAllChildrenEnabled(boolean value) { children.values().forEach(c -> c.settings.enabled = value); }
    /** m_12607 copies .get(), hence COLOR copies stored ARGB only, retaining each destination's chroma options. */
    public void applyToAll(ChildSettings source, Set<CopyOption> selected) {
        source.validate();
        for (Child child : children.values()) {
            ChildSettings dst = child.settings;
            if (selected.contains(CopyOption.SCALE)) dst.scale = source.scale;
            if (selected.contains(CopyOption.PARTICLE_MULTIPLIER)) dst.particleMultiplier = source.particleMultiplier;
            if (selected.contains(CopyOption.HIDE_PARTICLE)) dst.hideParticle = source.hideParticle;
            if (selected.contains(CopyOption.OVERLAY_COLOR)) dst.overlayColor = source.overlayColor;
            if (selected.contains(CopyOption.COLOR)) dst.color = dst.color.withStoredArgb(source.color.argb());
            if (selected.contains(CopyOption.COLOR_MODE)) dst.colorMode = source.colorMode;
        }
    }
    public void onSpawn(SpawnEvent event) {
        if (!enabled) return;
        Child child = child(event.type);
        if (settings.hideAllParticles || child != null && child.hidden()) event.cancelled = true;
    }
    /** Parent and blood child are distinct subscribers at priority 100; integration preserves dispatch order. */
    public int onEnchantPreAttack(PreAttack event, Random random, boolean hasCurrentServerData, Effects effects) {
        Entity target = event.target();
        if (!enabled || !settings.alwaysEnchantStrikes || target == null || !target.living() || event.eventImplementsC00767()
                || target.invisible() || !target.alive()) return 0;
        Child child = child(ParticleType.ENCHANTED_HIT);
        if (child == null) return 0;
        int amount = child.amount(random, hasCurrentServerData);
        for (int i = 0; i < amount; i++) Objects.requireNonNull(effects, "C_00487 required").emitParticleAtEntity(target, ParticleType.ENCHANTED_HIT);
        return amount;
    }
    public void onBloodPreAttack(PreAttack event) {
        if (enabled && child(ParticleType.BLOOD).settings.enabled) { attacked = event.target(); hit = event.hitPos(); }
    }
    public int onBloodTick(boolean worldPresent, Iterable<? extends Entity> entities, Entity localPlayer, Effects effects) {
        if (!enabled || !child(ParticleType.BLOOD).settings.enabled) return 0;
        int count = 0;
        if (worldPresent && !child(ParticleType.BLOOD).hidden()) {
            for (Entity entity : Objects.requireNonNull(entities)) {
                if ((entity != localPlayer || bloodSettings.selfBloodParticles && !hideFirstPersonParticles())
                        && !entity.invisible() && entity.alive() && entity.living() && entity.wasJustHurt()
                        && (!entity.player() || bloodSettings.playerBloodParticles)
                        && (!entity.living() || bloodSettings.entityBloodParticles)) {
                    Vec3 position = entity == attacked ? Objects.requireNonNull(hit, "source hitPos")
                            : new Vec3(entity.x(), entity.y() + entity.height() / 2.0, entity.z());
                    Objects.requireNonNull(effects, "C_00487 required").spawnBloodParticles(entity.world(), position.x(), position.y(), position.z());
                    count++;
                }
            }
        }
        attacked = null; hit = null;
        return count;
    }
    public boolean hasPendingHit() { return attacked != null; }
    public void resetOptions() {
        settings = new Settings(); bloodSettings = new BloodSettings();
        children.values().forEach(c -> c.settings = new ChildSettings());
        enabled = false; // option reset does not synthesize a tick or discard pending source event state
    }
    public Properties save() {
        Properties p = new Properties(); put(p, "enabled", enabled);
        put(p, "alwaysEnchantStrikes", settings.alwaysEnchantStrikes); put(p, "hideFirstPersonParticles", settings.hideFirstPersonParticles);
        put(p, "hideBlockBreakParticles", settings.hideBlockBreakParticles); put(p, "hideAllParticles", settings.hideAllParticles);
        for (Child child : children.values()) {
            ChildSettings s = child.settings; s.validate(); String k = child.id() + ".";
            put(p, k + "enabled", s.enabled); put(p, k + "overlayColor", s.overlayColor); put(p, k + "hideParticle", s.hideParticle);
            put(p, k + "colorMode", s.colorMode.name().toLowerCase(Locale.ROOT));
            put(p, k + "scale", s.scale); put(p, k + "particleMultiplier", s.particleMultiplier); s.color.save(p, k + "color");
        }
        String k = "PARTICLE_CHANGER_BLOOD_CHILD.";
        put(p, k + "playerBloodParticles", bloodSettings.playerBloodParticles); put(p, k + "entityBloodParticles", bloodSettings.entityBloodParticles);
        put(p, k + "selfBloodParticles", bloodSettings.selfBloodParticles); put(p, k + "playBloodSound", bloodSettings.playBloodSound);
        return p;
    }
    public void load(Properties p) {
        enabled = bool(p, "enabled", enabled);
        settings.alwaysEnchantStrikes = bool(p, "alwaysEnchantStrikes", settings.alwaysEnchantStrikes);
        settings.hideFirstPersonParticles = bool(p, "hideFirstPersonParticles", settings.hideFirstPersonParticles);
        settings.hideBlockBreakParticles = bool(p, "hideBlockBreakParticles", settings.hideBlockBreakParticles);
        settings.hideAllParticles = bool(p, "hideAllParticles", settings.hideAllParticles);
        for (Child child : children.values()) {
            ChildSettings s = child.settings; String k = child.id() + ".";
            s.enabled = bool(p, k + "enabled", s.enabled); s.overlayColor = bool(p, k + "overlayColor", s.overlayColor);
            s.hideParticle = bool(p, k + "hideParticle", s.hideParticle);
            s.colorMode = ColorMode.valueOf(p.getProperty(k + "colorMode", s.colorMode.name()).toUpperCase(Locale.ROOT));
            s.scale = Float.parseFloat(p.getProperty(k + "scale", Float.toString(s.scale)));
            s.particleMultiplier = Float.parseFloat(p.getProperty(k + "particleMultiplier", Float.toString(s.particleMultiplier)));
            s.color = ColorOption.load(p, k + "color", s.color); s.validate();
        }
        String k = "PARTICLE_CHANGER_BLOOD_CHILD.";
        bloodSettings.playerBloodParticles = bool(p, k + "playerBloodParticles", bloodSettings.playerBloodParticles);
        bloodSettings.entityBloodParticles = bool(p, k + "entityBloodParticles", bloodSettings.entityBloodParticles);
        bloodSettings.selfBloodParticles = bool(p, k + "selfBloodParticles", bloodSettings.selfBloodParticles);
        bloodSettings.playBloodSound = bool(p, k + "playBloodSound", bloodSettings.playBloodSound);
    }
    /** Final portable owner disposal; normal disable leaves source hit state intact. */
    @Override public void close() { enabled = false; attacked = null; hit = null; }
    private static void put(Properties p, String key, Object value) { p.setProperty(key, value.toString()); }
    private static boolean bool(Properties p, String key, boolean old) { return Boolean.parseBoolean(p.getProperty(key, Boolean.toString(old))); }
    private static void range(float v, float min, float max, String key) {
        if (!Float.isFinite(v) || v < min || v > max) throw new IllegalArgumentException(key + ": " + min + ".." + max);
    }
}
