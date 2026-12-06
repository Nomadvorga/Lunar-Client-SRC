package dev.lunarmodules.modules.tntcountdown;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

/** TNT lifetime bookkeeping and the actual two-pass ServerHolograms painter. */
public final class TntCountdownModule {
    public static final String ID = "TNT_COUNTDOWN";
    public enum BedwarsAdjustment {
        NEVER("never"), HYPIXEL_ONLY("hypixelOnly"), ALWAYS("always");
        public final String id;
        BedwarsAdjustment(String id) { this.id = id; }
    }
    public static final class Settings {
        public boolean enabled = false;
        public String textPrefix = "";
        public boolean textShadow = false;
        public boolean staticCountdownColor = false;
        public boolean background = true;
        public int color = -16711936;
        public int prefixColor = -1;
        private int adjustFuseTime = 0;
        public BedwarsAdjustment adjustForBedwars = BedwarsAdjustment.HYPIXEL_ONLY;
        public int adjustFuseTime() { return adjustFuseTime; }
        public void adjustFuseTime(int ticks) {
            if (ticks < -80 || ticks > 80) throw new IllegalArgumentException("adjustFuseTime: -80..80");
            adjustFuseTime = ticks;
        }
    }
    public record EntitySnapshot(UUID uuid, int entityId, double x, double y, double z,
                                 int fuse, int maximumFuse, boolean removed) {
        public EntitySnapshot { Objects.requireNonNull(uuid); }
    }
    /** Keep an object per entity lifetime; numeric IDs alone cannot identify reused entities. */
    public interface TntEntity {
        EntitySnapshot snapshot();
        /** Source calls both bridge$setMaximumFuse and setFuse, in that order. */
        void setMaximumFuse(int ticks);
        void setFuse(int ticks);
    }
    @FunctionalInterface
    public interface Colors {
        int colorAt(String optionKey, int configuredArgb, float coordinate);
    }
    public static final Colors SOLID_COLORS = (key, argb, coordinate) -> argb;
    public record Environment(int mcVersion, String serverDescription, boolean hypixel,
                              Colors colors) {
        public Environment { Objects.requireNonNull(colors); }
    }
    public record Span(String text, int rgb) {
        public Span { Objects.requireNonNull(text); rgb &= 0xffffff; }
    }
    public record Label(String id, List<Span> text, double x, double y, double z,
                        boolean showThroughWalls, boolean shadow, boolean background,
                        boolean serverOwned) {
        public Label { text = List.copyOf(text); }
        public String plainText() {
            StringBuilder result = new StringBuilder();
            for (Span span : text) result.append(span.text());
            return result.toString();
        }
    }
    /** Version predicates remain explicit because the version enum is external to the JAR. */
    public record Camera(double x, double y, double z, float yaw, float pitch,
                         boolean requiresLegacyNormal, boolean shiftLabelDownHalf) {}
    public interface WorldCanvas {
        float textWidth(List<Span> text);
        void normal(float x, float y, float z);
        void push();
        void pop();
        void translate(float x, float y, float z);
        void rotate(float degrees, float x, float y, float z);
        void scale(float x, float y, float z);
        /** Emit the source's four-vertex triangle strip at z=0.05; alpha is 0.25. */
        void background(float left, float top, float right, float bottom, float z,
                        float red, float green, float blue, float alpha);
        void text(List<Span> text, float x, float y, int argb, boolean shadow);
        void resetColor();
    }

    private final Settings settings;
    private final DecimalFormat format;
    private final Supplier<String> labelIds;
    private final Map<String, TntEntity> entities = new HashMap<>();
    private final Map<String, Label> labels = new HashMap<>();
    private int defaultFuse = 80;

    public TntCountdownModule() {
        this(new Settings(), Locale.getDefault(Locale.Category.FORMAT), () -> UUID.randomUUID().toString());
    }
    public TntCountdownModule(Settings settings, Locale locale, Supplier<String> labelIds) {
        this.settings = Objects.requireNonNull(settings);
        this.format = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(locale));
        this.labelIds = Objects.requireNonNull(labelIds);
    }
    public Settings settings() { return settings; }
    public int defaultFuse() { return defaultFuse; }
    public Map<String, Label> labels() { return Collections.unmodifiableMap(new HashMap<>(labels)); }
    public int trackedEntityCount() { return entities.size(); }
    public void setEnabled(boolean enabled) {
        settings.enabled = enabled;
        if (!enabled) cleanup();
    }
    public void defaultFuse(int ticks) { defaultFuse = Math.max(1, ticks); }
    public void onLocalPlayerSpawn() { if (settings.enabled) cleanup(); }
    /** C_04403 resets the world/session tracking; adjustFuseTime deliberately survives. */
    public void onWorldReset() { if (settings.enabled) cleanup(); }
    public void cleanup() {
        defaultFuse = 80;
        labels.clear();
        entities.clear();
    }

    public String onTntSpawn(TntEntity entity, Environment environment) {
        if (!settings.enabled) return null;
        entity.setMaximumFuse(defaultFuse);
        entity.setFuse(defaultFuse);
        String id = Objects.requireNonNull(labelIds.get());
        Label label = label(entity.snapshot(), id, environment);
        entities.put(id, entity);
        labels.put(id, label);
        return id;
    }
    /** Entity snapshots are already advanced by the game's entity tick; do not decrement twice. */
    public void onTick(Environment environment) {
        if (!settings.enabled) return;
        List<String> removed = new ArrayList<>();
        entities.forEach((id, entity) -> {
            EntitySnapshot snapshot = entity.snapshot();
            int maximum = Math.max(1, snapshot.maximumFuse() + settings.adjustFuseTime());
            if (snapshot.fuse() > 0 && !snapshot.removed() && snapshot.fuse() <= maximum) {
                labels.put(id, label(snapshot, id, environment));
            } else removed.add(id);
        });
        for (String id : removed) { entities.remove(id); labels.remove(id); }
    }
    public boolean overrideFuse(UUID uuid, int ticks) {
        for (TntEntity entity : entities.values()) {
            if (entity.snapshot().uuid().equals(uuid)) { setFuse(entity, ticks); return true; }
        }
        return false;
    }
    public boolean overrideFuse(int entityId, int ticks) {
        for (TntEntity entity : entities.values()) {
            if (entity.snapshot().entityId() == entityId) { setFuse(entity, ticks); return true; }
        }
        return false;
    }
    /** C_01947 switches Apollo entity identity at MC_VERSION >= 5. */
    public boolean overrideFuse(int mcVersion, UUID uuid, int entityId, int ticks) {
        return mcVersion >= 5 ? overrideFuse(uuid, ticks) : overrideFuse(entityId, ticks);
    }
    private static void setFuse(TntEntity entity, int ticks) {
        entity.setMaximumFuse(ticks);
        entity.setFuse(ticks);
    }
    private Label label(EntitySnapshot entity, String id, Environment environment) {
        int fuse = entity.fuse();
        if (environment.mcVersion() == 1 && settings.adjustForBedwars != BedwarsAdjustment.NEVER) {
            String server = environment.serverDescription();
            if (server != null && server.contains("Bed Wars")
                    && (settings.adjustForBedwars == BedwarsAdjustment.ALWAYS || environment.hypixel())) {
                fuse -= 30;
            }
        }
        return new Label(id, countdown(Math.max(1.0e-4f, fuse), 0, entity.maximumFuse(), environment.colors()),
                entity.x(), entity.y() + 0.5, entity.z(), false, settings.textShadow,
                settings.background, false);
    }
    public List<Span> countdown(float fuse, float partialTick, int maximumFuse, Colors colors) {
        float seconds = (fuse - partialTick) / 20.0f;
        int maximum = Math.max(1, maximumFuse + settings.adjustFuseTime());
        float ratio = Math.min(fuse / maximum, 1.0f);
        int rgb = settings.staticCountdownColor ? colors.colorAt("color", settings.color, fuse)
                : 0xff000000 | (((int) ((1.0f - ratio) * 255.0f) & 255) << 16)
                | (((int) (ratio * 255.0f) & 255) << 8);
        return List.of(new Span(settings.textPrefix, colors.colorAt("prefixColor", settings.prefixColor, fuse)),
                new Span(format.format(seconds), rgb));
    }

    /** Call in the depth-tested world pass (showThroughWallsPass=false). No distance cull exists. */
    public int render(WorldCanvas canvas, Camera camera, boolean showThroughWallsPass) {
        if (!settings.enabled) return 0;
        if (camera.requiresLegacyNormal()) canvas.normal(0, 1, 0);
        int painted = 0;
        for (boolean textPass : new boolean[]{false, true}) {
            for (Label label : labels.values()) {
                if (label.showThroughWalls() != showThroughWallsPass || (!textPass && !label.background())) continue;
                float x = (float) (label.x() - camera.x());
                float y = (float) (label.y() + 1.0 - camera.y());
                float z = (float) (label.z() - camera.z());
                if (camera.shiftLabelDownHalf()) y = (float) (y - 0.5);
                canvas.push();
                try {
                    canvas.translate(x, y, z);
                    canvas.rotate(-camera.yaw(), 0, 1, 0);
                    canvas.rotate(camera.pitch(), 1, 0, 0);
                    float scale = 0.016666668f * 1.6f;
                    canvas.scale(-scale, -scale, scale);
                    float halfWidth = canvas.textWidth(label.text()) / 2.0f;
                    if (textPass) {
                        canvas.text(label.text(), -halfWidth, 0, -1, label.shadow());
                        painted++;
                    } else {
                        int half = (int) halfWidth;
                        canvas.background(-half - 1, -1, half + 1, 8, 0.05f, 0, 0, 0, 0.25f);
                    }
                } finally { canvas.pop(); }
            }
            canvas.resetColor();
        }
        return painted;
    }
}
