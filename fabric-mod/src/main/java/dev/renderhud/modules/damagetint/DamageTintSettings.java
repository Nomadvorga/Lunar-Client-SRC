package dev.renderhud.modules.damagetint;

import dev.renderhud.modules.SimpleModuleSettings;

/** Lunar DAMAGE_TINT: a coloured screen vignette and optional heartbeat below a health percentage. */
public final class DamageTintSettings extends SimpleModuleSettings {
    public int vignetteColor = 0xFFFF0000;
    public float vignetteIntensity = 1.0f;
    public int showVignetteBelow = 100;
    public boolean heartbeatAudio = false;
    public float heartbeatAudioVolume = 1.0f;

    @Override
    public void normalize() {
        vignetteIntensity = Float.isFinite(vignetteIntensity) ? Math.clamp(vignetteIntensity, 0.0f, 1.0f) : 1.0f;
        showVignetteBelow = Math.clamp(showVignetteBelow, 0, 100);
        heartbeatAudioVolume = Float.isFinite(heartbeatAudioVolume) ? Math.clamp(heartbeatAudioVolume, 0.0f, 1.0f) : 1.0f;
    }
}
