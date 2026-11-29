package dev.renderhud.modules.hitbox;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderDispatcher;

import java.lang.reflect.Field;

/** Owns the vanilla debug flag only while the hitbox module is enabled. */
public final class HitboxRuntime {
    private static final HitboxSettings SETTINGS = new HitboxSettings();
    private static boolean active;
    private static boolean previousVanillaFlag;
    private static boolean captured;
    private static Field debugField;

    private HitboxRuntime() { }

    public static HitboxSettings settings() {
        return SETTINGS;
    }

    public static void updateSettings(HitboxSettings next) {
        HitboxSettings source = next.copy();
        SETTINGS.enabled = source.enabled;
        SETTINGS.maxDistanceToggle = source.maxDistanceToggle;
        SETTINGS.maxDistance = source.maxDistance;
        SETTINGS.linePattern = source.linePattern;
        for (HitboxEntityFamily family : HitboxEntityFamily.values()) {
            HitboxSettings.Family from = source.family(family);
            HitboxSettings.Family to = SETTINGS.family(family);
            to.show = from.show;
            to.lineWidth = from.lineWidth;
            to.lineColor = from.lineColor;
            to.lookVector = from.lookVector;
        }
        SETTINGS.normalize();
    }

    public static boolean isActive() {
        return active;
    }

    public static void setEnabled(MinecraftClient client, boolean enabled) {
        if (client == null) return;
        EntityRenderDispatcher dispatcher = client.getEntityRenderDispatcher();
        if (enabled == active) return;
        if (enabled) {
            previousVanillaFlag = debugFlag(dispatcher);
            captured = true;
            active = true;
            setDebugFlag(dispatcher, true);
        } else {
            active = false;
            if (captured) setDebugFlag(dispatcher, previousVanillaFlag);
            captured = false;
        }
    }

    /** Tracks an external F3/debug-box change without stealing vanilla ownership. */
    public static void syncExternalFlag(MinecraftClient client) {
        if (client == null || !active) return;
        if (!debugFlag(client.getEntityRenderDispatcher())) {
            active = false;
            captured = false;
            SETTINGS.enabled = false;
        }
    }

    private static boolean debugFlag(EntityRenderDispatcher dispatcher) {
        try {
            Field field = field(dispatcher);
            return field.getBoolean(dispatcher);
        } catch (ReflectiveOperationException failure) {
            return false;
        }
    }

    private static void setDebugFlag(EntityRenderDispatcher dispatcher, boolean enabled) {
        try {
            field(dispatcher).setBoolean(dispatcher, enabled);
        } catch (ReflectiveOperationException failure) {
            throw new IllegalStateException("Cannot access EntityRenderDispatcher debug-box ownership", failure);
        }
    }

    private static Field field(EntityRenderDispatcher dispatcher) throws NoSuchFieldException {
        if (debugField != null) return debugField;
        for (String name : new String[]{"renderHitBoxes", "field_4680"}) {
            try {
                debugField = EntityRenderDispatcher.class.getDeclaredField(name);
                debugField.setAccessible(true);
                return debugField;
            } catch (NoSuchFieldException ignored) { }
        }
        throw new NoSuchFieldException("renderHitBoxes");
    }
}
