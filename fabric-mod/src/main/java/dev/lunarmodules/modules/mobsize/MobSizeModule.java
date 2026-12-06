package dev.lunarmodules.modules.mobsize;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.UUID;

/** MobSize.m_16553–m_16556 and the multiplicative C_04571 event, without game dependencies. */
public final class MobSizeModule {
    public static final String ID = "MOB_SIZE";
    public final Settings settings = new Settings();
    private final HashMap<String, Class<? extends Entity>> registry = new HashMap<>();
    private final HashMap<Class<? extends Entity>, FloatOption> mobOptions = new HashMap<>();
    private final NativeContext context;
    private List<FloatOption> sortedOptions = List.of();

    public interface Entity { SectionPosition renderSectionPosition(); }
    public interface LivingEntity extends Entity {
        float lunarScale();
        void lunarScale(float scale);
    }
    public interface PlayerEntity extends LivingEntity {
        boolean self();
        boolean dummySelf();
        boolean dummyMannequin();
        String name();
        UUID uniqueId();
    }
    /** Only native C_00555 has this team-name path. Other player implementations do not. */
    public interface ClientPlayerEntity extends PlayerEntity { Optional<String> teamName(); }
    public interface SectionPosition {}
    public interface World { Iterable<? extends Entity> entities(); }
    public interface TurboEntities { void enqueueSection(SectionPosition section, boolean priority); }
    /** Portable C_02893.m_13486 queue, for adapters that own the turbo renderer's invalidations. */
    public static final class SectionInvalidationQueue implements TurboEntities {
        private final ArrayDeque<SectionPosition> sections = new ArrayDeque<>();
        @Override public void enqueueSection(SectionPosition section, boolean priority) {
            if (!sections.contains(section)) {
                if (priority) sections.addFirst(section); else sections.addLast(section);
            }
        }
        public SectionPosition pollFirst() { return sections.pollFirst(); }
        public List<SectionPosition> snapshot() { return List.copyOf(sections); }
        public void clear() { sections.clear(); }
    }
    public interface NativeContext {
        int version();
        boolean skyblockPredicate_C_04237_m_23931();
        boolean onHypixel();
        /** Nullable exactly as C_04834.m_26240. */
        World world();
        /** Nullable means C_02891.m_13463() is false. */
        TurboEntities turboEntities();
    }
    public MobSizeModule(Map<String, Class<? extends Entity>> nativeRegistry, NativeContext context) {
        this.context = Objects.requireNonNull(context);
        nativeRegistry.forEach((id, type) -> {
            if (!id.equals("Mob") && !PlayerEntity.class.isAssignableFrom(type) && LivingEntity.class.isAssignableFrom(type)) registry.put(id, type);
        });
    }
    /** Source UI/options initialization is a separate lifecycle stage from the constructor. */
    public List<FloatOption> initializeMobOptions() {
        ArrayList<FloatOption> options = new ArrayList<>();
        for (Map.Entry<String, Class<? extends Entity>> entry : registry.entrySet()) {
            Class<? extends Entity> type = entry.getValue();
            FloatOption option = new FloatOption(displayOptionId(entry.getKey()), true, () -> {
                if (context.version() >= 8) {
                    World world = context.world();
                    TurboEntities turbo = context.turboEntities();
                    if (world != null && turbo != null) {
                        for (Entity entity : world.entities()) {
                            if (type.isInstance(entity)) turbo.enqueueSection(entity.renderSectionPosition(), false);
                        }
                    }
                }
            });
            mobOptions.put(type, option);
            options.add(option);
        }
        options.sort(Comparator.comparing(FloatOption::id));
        sortedOptions = List.copyOf(options);
        return sortedOptions;
    }
    public List<FloatOption> mobOptions() { return sortedOptions; }
    public FloatOption mobOption(Class<? extends Entity> exactClass) { return mobOptions.get(exactClass); }
    public Map<String, Class<? extends Entity>> eligibleRegistry() { return Map.copyOf(registry); }

    public static final class Settings {
        public boolean enabled, changeNpcSize, playerSizeSkyblockOnly;
        public final FloatOption playerSize = new FloatOption("playerSize", false, () -> {});
        public final FloatOption otherPlayerSize = new FloatOption("otherPlayerSize", false, () -> {});
    }
    public static final class FloatOption {
        private final String id;
        /** C_02712.m_12619 marker is retained for native option registration. */
        public final boolean sourceFlag_m_12619;
        public final float defaultValue = 1.0F, min = 0.5F, max = 1.0F;
        private float value = 1.0F;
        private final Runnable changed;
        private FloatOption(String id, boolean flag, Runnable changed) { this.id = id; sourceFlag_m_12619 = flag; this.changed = changed; }
        public String id() { return id; }
        public float get() { return value; }
        public void set(float value) {
            if (Float.compare(value, min) < 0) value = min;
            if (Float.compare(value, max) > 0) value = max;
            if (!Float.valueOf(this.value).equals(value)) { this.value = value; changed.run(); }
        }
        public void reset() { set(defaultValue); }
    }
    /** C_04571 resets entity scale to 1 at construction, independently of initial event scale. */
    public static final class ScaleEvent {
        public final LivingEntity entity;
        private float scale;
        public ScaleEvent(LivingEntity entity, float scale) {
            this.entity = Objects.requireNonNull(entity); this.scale = scale; entity.lunarScale(1.0F);
        }
        public float scale() { return scale; }
        public void setScale(float scale) { this.scale = scale; entity.lunarScale(scale); }
        public void multiply(float factor) { scale *= factor; entity.lunarScale(entity.lunarScale() * factor); }
    }
    /** Enabled is the effective source module state after the host's replay/Apollo event admission. */
    public void onScale(ScaleEvent event) {
        if (!settings.enabled || !allowedWorld()) return;
        LivingEntity entity = event.entity;
        if (entity instanceof PlayerEntity player) {
            if (player.dummySelf() || player.dummyMannequin()) return;
            if (!settings.changeNpcSize && isNpc(player, context.onHypixel())) return;
            float factor = player.self() ? settings.playerSize.get() : settings.otherPlayerSize.get();
            event.multiply(factor);
        } else {
            // Exact native runtime class, not instanceof: subclasses have independent registry entries.
            FloatOption option = mobOptions.get(entity.getClass());
            if (option != null) event.multiply(option.get());
        }
    }
    private boolean allowedWorld() { return !settings.playerSizeSkyblockOnly || context.skyblockPredicate_C_04237_m_23931(); }
    public interface LabelEntity { double height(); float lunarScale(); }
    public static final class LabelEvent {
        public final LabelEntity entity;
        private double y;
        public LabelEvent(LabelEntity entity, double y) { this.entity = Objects.requireNonNull(entity); this.y = y; }
        public double y() { return y; }
        public void y(double value) { y = value; }
    }
    public void onLabel(LabelEvent event) {
        if (!settings.enabled || !allowedWorld()) return;
        double y = event.y();
        double height = event.entity.height();
        // Float subtraction occurs before widening and double multiplication. Do not reassociate.
        event.y(y - height * (1.0F - event.entity.lunarScale()));
    }
    /** C_04826.m_26210/m_26211, including case-sensitive native team-name rules. */
    public static boolean isNpc(PlayerEntity player, boolean hypixel) {
        if (player.self()) return false;
        if (player instanceof ClientPlayerEntity client) {
            String team = client.teamName().orElse("");
            if (team.contains("npc") || team.startsWith("CIT-")) return true;
        }
        return invalidPlayerIdentity(player.name(), player.uniqueId(), hypixel);
    }
    public static boolean invalidPlayerIdentity(String name, UUID uuid, boolean hypixel) {
        if (uuid.version() == 4 || hypixel && uuid.version() == 1) {
            if (name.contains(" ")) return true;
            return name.isBlank() || name.contains("§");
        }
        return true;
    }
    private static final Map<String, String> ALIASES = Map.of(
            "Entity Horse", "Horse", "Ozelot", "Ocelot", "Lava Slime", "Magma Cube", "Wither Boss", "Wither",
            "Villager Golem", "Iron Golem", "Pig Zombie", "Zombie Pigman", "Creaking Transient", "Creaking", "Mushroom Cow", "Mooshroom");
    public static String displayOptionId(String sourceId) {
        String readable;
        if (Character.isUpperCase(sourceId.charAt(0))) readable = sourceId.replaceAll("(.)([A-Z])", "$1 $2");
        else {
            // Apache WordUtils.capitalizeFully(String), null delimiters: default-locale lowercase,
            // Character.isWhitespace(char), then Character.toTitleCase(char).
            char[] chars = sourceId.replace('_', ' ').toLowerCase(Locale.getDefault()).toCharArray();
            boolean capitalize = true;
            for (int i = 0; i < chars.length; i++) {
                if (Character.isWhitespace(chars[i])) capitalize = true;
                else if (capitalize) { chars[i] = Character.toTitleCase(chars[i]); capitalize = false; }
            }
            readable = new String(chars);
        }
        return ALIASES.getOrDefault(readable, readable) + " Size";
    }

    /** Portable codec only; option callbacks still run on changed numeric values. */
    public Properties save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(settings.enabled));
        p.setProperty("changeNpcSize", Boolean.toString(settings.changeNpcSize)); p.setProperty("playerSizeSkyblockOnly", Boolean.toString(settings.playerSizeSkyblockOnly));
        p.setProperty("playerSize", Float.toString(settings.playerSize.get())); p.setProperty("otherPlayerSize", Float.toString(settings.otherPlayerSize.get()));
        for (FloatOption option : sortedOptions) p.setProperty(option.id(), Float.toString(option.get()));
        return p;
    }
    public void load(Properties p) {
        if (p.containsKey("enabled")) settings.enabled = Boolean.parseBoolean(p.getProperty("enabled"));
        if (p.containsKey("changeNpcSize")) settings.changeNpcSize = Boolean.parseBoolean(p.getProperty("changeNpcSize"));
        if (p.containsKey("playerSizeSkyblockOnly")) settings.playerSizeSkyblockOnly = Boolean.parseBoolean(p.getProperty("playerSizeSkyblockOnly"));
        loadOption(p, settings.playerSize); loadOption(p, settings.otherPlayerSize);
        for (FloatOption option : sortedOptions) loadOption(p, option);
    }
    private static void loadOption(Properties p, FloatOption option) { if (p.containsKey(option.id())) option.set(Float.parseFloat(p.getProperty(option.id()))); }
    public void reset() {
        settings.enabled = settings.changeNpcSize = settings.playerSizeSkyblockOnly = false;
        settings.playerSize.reset(); settings.otherPlayerSize.reset();
        for (FloatOption option : sortedOptions) option.reset();
    }
}
