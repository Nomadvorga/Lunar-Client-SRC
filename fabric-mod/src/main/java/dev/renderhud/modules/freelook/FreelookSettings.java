package dev.renderhud.modules.freelook;

import java.util.Objects;

/**
 * Source-derived Freelook settings from ModFreelook and its native client owner:
 * enabled=true, invertPitch=false, invertYaw=false, toggleKeyFreelook=false,
 * smoothCamera=true, mode=thirdPerson.
 */
public final class FreelookSettings {
    public boolean enabled = true;
    public FreelookMode mode = FreelookMode.THIRD;
    public boolean invertPitch = false;
    public boolean invertYaw = false;
    public boolean toggleKeyFreelook = false;
    public boolean smoothCamera = true;

    public FreelookSettings copy() {
        FreelookSettings copy = new FreelookSettings();
        copy.enabled = enabled;
        copy.mode = mode;
        copy.invertPitch = invertPitch;
        copy.invertYaw = invertYaw;
        copy.toggleKeyFreelook = toggleKeyFreelook;
        copy.smoothCamera = smoothCamera;
        return copy;
    }

    public void normalize() {
        mode = Objects.requireNonNullElse(mode, FreelookMode.THIRD);
    }
}
