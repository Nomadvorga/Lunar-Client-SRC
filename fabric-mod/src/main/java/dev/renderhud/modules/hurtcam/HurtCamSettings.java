package dev.renderhud.modules.hurtcam;

import dev.renderhud.modules.SimpleModuleSettings;

/** Lunar HURT_CAM: scales or removes the damage camera shake and can restore the fixed 1.8 tilt. */
public final class HurtCamSettings extends SimpleModuleSettings {
    public boolean disableHurtCam = false;
    public float hurtShakingIntensity = 1.0f;
    public boolean oldCameraTilt = false;

    @Override
    public void normalize() {
        hurtShakingIntensity = Float.isFinite(hurtShakingIntensity) ? Math.clamp(hurtShakingIntensity, 0.0f, 2.0f) : 1.0f;
    }

    /** The factor applied to the vanilla tilt strength; 1 while the module is off. */
    public float shakeMultiplier() {
        if (!enabled) return 1.0f;
        return disableHurtCam ? 0.0f : hurtShakingIntensity;
    }
}
