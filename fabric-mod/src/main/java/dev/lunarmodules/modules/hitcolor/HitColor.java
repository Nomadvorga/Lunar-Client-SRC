package dev.lunarmodules.modules.hitcolor;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;

/** Recovered damage-overlay color hooks and priority-130 armor-glint cancellation. */
public final class HitColor implements AutoCloseable {
    public static final String ID = "HIT_COLOR", MODULE_ID = "hit-color";
    public static final int ARMOR_EVENT_PRIORITY = 130;
    public final Settings settings = new Settings();
    private AutoCloseable registration;

    public record ColorContext(float scaledWidth, float scaledHeight, LongSupplier sourceNanos) {
        public ColorContext { Objects.requireNonNull(sourceNanos); }
    }
    public static final class Settings {
        public boolean enabled, shouldColorArmor = true, chroma;
        public int hitArmorColor = 0x66990000;
        private int chromaSpeed = 40;
        public ChromaColor.Type chromaType = ChromaColor.Type.WAVE;
        public int chromaSpeed() { return chromaSpeed; }
        public void chromaSpeed(int value) { chromaSpeed = Math.min(100, Math.max(1, value)); }
        public int sample(float position, ColorContext context) {
            if (!chroma) return hitArmorColor;
            Objects.requireNonNull(context, "source clock/resolution required for chroma");
            float r = (hitArmorColor >> 16 & 255) / 255.0f;
            float g = (hitArmorColor >> 8 & 255) / 255.0f;
            float b = (hitArmorColor & 255) / 255.0f;
            float[] hsb = Color.RGBtoHSB((int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), null);
            return new ChromaColor(chromaType, chromaSpeed, (hitArmorColor >>> 24) / 255.0f,
                    hsb[1], hsb[2], context.scaledWidth, context.scaledHeight, context.sourceNanos).at(position);
        }
        public Properties save() {
            Properties p = new Properties();
            p.setProperty("enabled", "" + enabled); p.setProperty("shouldColorArmor", "" + shouldColorArmor);
            p.setProperty("hitArmorColor", Integer.toString(hitArmorColor));
            p.setProperty("hitArmorColor.chroma", "" + chroma);
            p.setProperty("hitArmorColor.chromaSpeed", "" + chromaSpeed);
            p.setProperty("hitArmorColor.chromaType", chromaType.name()); return p;
        }
        public void load(Properties p) {
            Objects.requireNonNull(p);
            if (p.containsKey("enabled")) enabled = Boolean.parseBoolean(p.getProperty("enabled"));
            if (p.containsKey("shouldColorArmor")) shouldColorArmor = Boolean.parseBoolean(p.getProperty("shouldColorArmor"));
            if (p.containsKey("hitArmorColor")) hitArmorColor = Integer.parseInt(p.getProperty("hitArmorColor"));
            if (p.containsKey("hitArmorColor.chroma")) chroma = Boolean.parseBoolean(p.getProperty("hitArmorColor.chroma"));
            if (p.containsKey("hitArmorColor.chromaSpeed")) chromaSpeed(Integer.parseInt(p.getProperty("hitArmorColor.chromaSpeed")));
            if (p.containsKey("hitArmorColor.chromaType")) chromaType = ChromaColor.Type.valueOf(p.getProperty("hitArmorColor.chromaType"));
        }
        public void reset() { enabled = chroma = false; shouldColorArmor = true; hitArmorColor = 0x66990000; chromaSpeed = 40; chromaType = ChromaColor.Type.WAVE; }
    }

    public enum RenderKind { EQUIPPED_ARMOR, ITEM, GUI }
    public interface LivingEntity { int hurtTime(); float deathTime(); }
    public interface ArmorEvent { RenderKind kind(); LivingEntity entity(); void cancel(); }
    public void onArmorRender(ArmorEvent event) {
        Objects.requireNonNull(event);
        if (!settings.enabled) return; // enabled listener subscription in source framework
        if (event.kind() == RenderKind.EQUIPPED_ARMOR && event.entity() != null && settings.shouldColorArmor) {
            LivingEntity entity = event.entity();
            if (entity.hurtTime() > 0 || entity.deathTime() > 0.0f) event.cancel();
        }
    }

    /** Exact source registry chain; null client/registry/module are meaningful for packedColor only. */
    public interface Client { Registry modules(); }
    public record OverlayState(boolean enabled,boolean disableDamageOverlay) { }
    public interface Registry { OverlayState overlayMod(); HitColor hitColor(); }
    private static boolean damageOverlayDisabled(Registry registry) {
        OverlayState overlay=Objects.requireNonNull(registry.overlayMod(),"source requires OverlayMod");
        return overlay.enabled() && overlay.disableDamageOverlay();
    }
    public static int packedColor(int original, Client client, ColorContext context) {
        if (client == null) return original;
        Registry registry = client.modules();
        if (registry == null) return original;
        if (damageOverlayDisabled(registry)) return 0xff000000;
        HitColor module = registry.hitColor();
        return module != null && module.settings.enabled ? module.convertedColor(context) : original;
    }
    /** Internal source fallback is retained even though packedColor gates it off. ARGB -> inverted-alpha ABGR. */
    public int convertedColor(ColorContext context) {
        int argb = settings.enabled ? settings.sample(0.0f, context) : 0x4dff0000;
        int value = (255 - (argb >>> 24)) << 24 | argb & 0x00ffffff;
        return value & 0xff000000 | (value & 255) << 16 | (value >> 8 & 255) << 8 | value >> 16 & 255;
    }
    private float component(float original, Registry registry, ColorContext context, int shift, float suppressed) {
        if (damageOverlayDisabled(Objects.requireNonNull(registry, "float source hooks require registry"))) return suppressed;
        return !settings.enabled ? original : (settings.sample(0.0f, context) >> shift & 255) / 255.0f;
    }
    public float red(float original, Registry registry, ColorContext context) { return component(original, registry, context, 16, 1.0f); }
    public float green(float original, Registry registry, ColorContext context) { return component(original, registry, context, 8, 1.0f); }
    public float blue(float original, Registry registry, ColorContext context) { return component(original, registry, context, 0, 1.0f); }
    public float alpha(float original, Registry registry, ColorContext context) { return component(original, registry, context, 24, 0.0f); }

    @FunctionalInterface public interface HookInstaller { AutoCloseable install(HitColor hooks, int armorPriority); }
    public void attach(HookInstaller installer) {
        if (registration != null) throw new IllegalStateException("HitColor hooks already attached");
        registration = Objects.requireNonNull(Objects.requireNonNull(installer).install(this, ARMOR_EVENT_PRIORITY));
    }
    @Override public void close() throws Exception { if (registration != null) { registration.close(); registration = null; } }
}
