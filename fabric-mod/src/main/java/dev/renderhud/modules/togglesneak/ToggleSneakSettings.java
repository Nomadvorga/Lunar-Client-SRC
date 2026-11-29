package dev.renderhud.modules.togglesneak;

/**
 * Source-derived Toggle-Sneak settings from ModToggleSneak: enabled=true,
 * toggleSprint=true, sprintKeybindOverride=false, toggleSneak=false,
 * sneakKeybindOverride=false, toggleSneakContainer=false, doubleTap=true,
 * flyBoost=true, flyBoostAmount=4 in [2, 8].
 */
public final class ToggleSneakSettings {
    public static final int FLY_BOOST_AMOUNT_MIN = 2;
    public static final int FLY_BOOST_AMOUNT_MAX = 8;

    public boolean enabled = true;
    public boolean toggleSprint = true;
    public boolean sprintKeybindOverride = false;
    public boolean toggleSneak = false;
    public boolean sneakKeybindOverride = false;
    public boolean toggleSneakContainer = false;
    public boolean doubleTap = true;
    public boolean flyBoost = true;
    public int flyBoostAmount = 4;

    public ToggleSneakSettings copy() {
        ToggleSneakSettings copy = new ToggleSneakSettings();
        copy.enabled = enabled;
        copy.toggleSprint = toggleSprint;
        copy.sprintKeybindOverride = sprintKeybindOverride;
        copy.toggleSneak = toggleSneak;
        copy.sneakKeybindOverride = sneakKeybindOverride;
        copy.toggleSneakContainer = toggleSneakContainer;
        copy.doubleTap = doubleTap;
        copy.flyBoost = flyBoost;
        copy.flyBoostAmount = flyBoostAmount;
        return copy;
    }

    public void normalize() {
        flyBoostAmount = Math.max(FLY_BOOST_AMOUNT_MIN, Math.min(FLY_BOOST_AMOUNT_MAX, flyBoostAmount));
    }
}
