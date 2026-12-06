package dev.lunarmodules.modules.itemphysics;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

/** Portable handlers of ItemPhysics; clocks advance only on the source tick event. */
public final class ItemPhysics {
    public static final String ID = "ITEM_PHYSICS";
    public static final String ROTATION_SPEED_KEY = "rotationSpeed";
    public static final float MIN_SPEED = 0.1F, MAX_SPEED = 4.0F;
    public record Configuration(boolean enabled, float rotationSpeed) {
        public static Configuration defaults() { return new Configuration(false, 0.5F); }
    }
    public interface Entity {
        int entityId(); double x(); double y(); double z();
        boolean onGround(); double motionX(); double motionY(); double motionZ();
    }
    public interface World { Optional<? extends Entity> entityById(int id); }
    public interface EulerMatrix { void rotateDegrees(float x, float y, float z); }
    public interface EntityCache { boolean hasEntityMode(); void clear(); }
    public interface RotationEvent {
        int entityId(); double yaw(); float partialTicks(); EulerMatrix matrix();
        void cancelVanillaRotation();
    }
    public record ModelParameters(long seed, float spread) {}
    public record Rotation(double current, double previous, double smoothedSpeed) {}
    private static final class State {
        final WeakReference<Entity> entity;
        double current, previous, speed;
        State(Entity entity) { this.entity = new WeakReference<>(entity); }
    }
    private final int versionOrdinal;
    private final EntityCache cache; // Nullable exactly as the original manager lookup.
    private final Map<Integer, State> states = new HashMap<>();
    private Configuration configuration = Configuration.defaults();

    public ItemPhysics(int versionOrdinal, EntityCache cache) {
        this.versionOrdinal = versionOrdinal; this.cache = cache;
    }
    public Configuration save() { return configuration; }
    public void load(Configuration configuration) {
        Objects.requireNonNull(configuration);
        boolean changed = this.configuration.enabled() != configuration.enabled();
        this.configuration = configuration;
        if (changed) enabledChanged(configuration.enabled());
    }
    public void resetConfiguration() { load(Configuration.defaults()); }
    public void setEnabled(boolean enabled) { load(new Configuration(enabled, configuration.rotationSpeed())); }
    public void setRotationSpeed(float speed) { configuration = new Configuration(configuration.enabled(), speed); }
    /** Use for a forced original m_14963 callback during feature loading, even if the value is unchanged. */
    public void sourceEnablementCallback(boolean enabled) {
        configuration = new Configuration(enabled, configuration.rotationSpeed());
        enabledChanged(enabled);
    }
    private void enabledChanged(boolean enabled) {
        if (!enabled) states.clear();
        if (versionOrdinal >= 8 && cache != null && cache.hasEntityMode()) cache.clear();
    }
    public int trackedEntityCount() { return states.size(); }
    public Optional<Rotation> rotation(int id) {
        State s = states.get(id);
        return s == null ? Optional.empty() : Optional.of(new Rotation(s.current, s.previous, s.speed));
    }
    /** m_17245: NaN positions retain their entry and freeze all its values. */
    public void tick(boolean worldPresent, boolean paused) {
        if (!configuration.enabled()) return;
        if (!worldPresent) { states.clear(); return; }
        if (paused) return;
        states.entrySet().removeIf(entry -> {
            State s = entry.getValue();
            if (s == null) return true;
            Entity e = s.entity.get();
            if (e == null) return true;
            if (Double.isNaN(e.x()) || Double.isNaN(e.y()) || Double.isNaN(e.z())) return false;
            if (e.onGround()) {
                s.current = restingAngle(s.current);
                s.previous = s.current; s.speed = 0.0;
            } else {
                s.previous = s.current;
                double x = e.motionX(), y = e.motionY(), z = e.motionZ();
                double square = x * x + y * y + z * z;
                double speed = Math.min(Math.sqrt(square) * 100.0, 30.0);
                speed *= 0.2;
                speed += 0.8 * s.speed;
                s.current = s.current + speed * configuration.rotationSpeed();
                s.speed = speed;
            }
            return false;
        });
    }
    public static double restingAngle(double current) {
        if (current != 0.0 && current != 180.0) return current > 90.0 && current < 270.0 ? 180.0 : 0.0;
        return current;
    }
    /** m_17246: the enum equality remains an explicit input, without a guessed version label. */
    public float heightOffset(int entityId, boolean exactIOOHHIHIRCOIRRCRROCHIOHIHHRCCH,
                              boolean worldPresent, boolean blockIdentityEqualsM01014,
                              float unchangedOffset) {
        if (!configuration.enabled()) return unchangedOffset;
        Random random = new Random(entityId);
        float result = exactIOOHHIHIRCOIRRCRROCHIOHIHHRCCH ? -0.08F : 0.035F;
        result += random.nextFloat() * 0.01F;
        if (worldPresent && blockIdentityEqualsM01014) result += 0.125F;
        return result;
    }
    /** m_17247: caller owns the surrounding matrix stack. Do not add a local push/pop. */
    public void rotate(RotationEvent event, World world) {
        if (!configuration.enabled()) return;
        Objects.requireNonNull(event).cancelVanillaRotation();
        EulerMatrix m = Objects.requireNonNull(event.matrix());
        m.rotateDegrees(90.0F, 0.0F, 0.0F);
        m.rotateDegrees(0.0F, 0.0F, (float) event.yaw());
        State s = states.get(event.entityId());
        if (s == null) {
            Optional<? extends Entity> entity = Objects.requireNonNull(world, "source world lookup is required").entityById(event.entityId());
            if (entity.isPresent()) {
                s = new State(entity.get()); states.put(event.entityId(), s);
            }
        }
        if (s != null) m.rotateDegrees((float) (s.previous + (s.current - s.previous) * event.partialTicks()), 0.0F, 0.0F);
    }
    /** m_17248: retain the native model's renderSeed(), not the entity ID. */
    public ModelParameters modelParameters(long originalSeed, float spread, long modelRenderSeed) {
        if (!configuration.enabled()) return new ModelParameters(originalSeed, spread);
        return new ModelParameters(versionOrdinal > 1 ? modelRenderSeed : originalSeed, spread * 0.5F);
    }
}
