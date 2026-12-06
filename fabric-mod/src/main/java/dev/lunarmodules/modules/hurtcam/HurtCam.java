package dev.lunarmodules.modules.hurtcam;

import java.util.List;
import java.util.Objects;
import java.util.Properties;

/** Portable bodies of HurtCam.m_19887 and its three source settings. */
public final class HurtCam implements AutoCloseable {
    public static final String ID = "HURT_CAM";
    public static final String MODULE_ID = "hurt-cam";
    public static final List<String> ALIASES = List.of("nohurtcam", "nohitshake", "nohurtshake", "nohitcam");
    public static final int OLD_CAMERA_TILT_UI_VERSION = 16;
    public final Settings settings = new Settings();
    private AutoCloseable registration;

    public static final class Settings {
        public boolean enabled, disableHurtCam, oldCameraTilt;
        private float hurtShakingIntensity = 1.0f;
        public float hurtShakingIntensity() { return hurtShakingIntensity; }
        public void hurtShakingIntensity(float value) {
            // C_02697 compares Float values, including NaN, before clamping.
            if (Float.compare(value, 0.0f) < 0) value = 0.0f;
            if (Float.compare(value, 2.0f) > 0) value = 2.0f;
            hurtShakingIntensity = value;
        }
        public boolean intensityControlHidden() { return disableHurtCam; }
        public Properties save() {
            Properties p = new Properties();
            p.setProperty("enabled", Boolean.toString(enabled));
            p.setProperty("disableHurtCam", Boolean.toString(disableHurtCam));
            p.setProperty("hurtShakingIntensity", Float.toString(hurtShakingIntensity));
            p.setProperty("oldCameraTilt", Boolean.toString(oldCameraTilt));
            return p;
        }
        /** Partial setting update, as opposed to reset. Original JSON transport is external. */
        public void load(Properties p) {
            Objects.requireNonNull(p);
            if (p.containsKey("enabled")) enabled = Boolean.parseBoolean(p.getProperty("enabled"));
            if (p.containsKey("disableHurtCam")) disableHurtCam = Boolean.parseBoolean(p.getProperty("disableHurtCam"));
            if (p.containsKey("hurtShakingIntensity")) hurtShakingIntensity(Float.parseFloat(p.getProperty("hurtShakingIntensity")));
            if (p.containsKey("oldCameraTilt")) oldCameraTilt = Boolean.parseBoolean(p.getProperty("oldCameraTilt"));
        }
        public void reset() { enabled = disableHurtCam = oldCameraTilt = false; hurtShakingIntensity = 1.0f; }
    }

    /** No tick, partial tick, preview, replay or version arithmetic occurs in this hook. */
    public float intensity() {
        float result = 1.0f;
        if (settings.enabled) {
            if (settings.disableHurtCam) result = 0.0f;
            else result = settings.hurtShakingIntensity;
        }
        return result;
    }

    /** Raw option getter. The absent game consumer owns its enable/version predicate. */
    public boolean oldCameraTiltOption() { return settings.oldCameraTilt; }

    @FunctionalInterface public interface HookInstaller {
        /** Bind intensity() at the native call site; preserve the raw old-camera setting separately. */
        AutoCloseable install(HurtCam hooks);
    }
    public void attach(HookInstaller installer) {
        if (registration != null) throw new IllegalStateException("HurtCam hooks already attached");
        registration = Objects.requireNonNull(Objects.requireNonNull(installer).install(this), "hook registration");
    }
    @Override public void close() throws Exception {
        if (registration != null) { registration.close(); registration = null; }
    }
}
