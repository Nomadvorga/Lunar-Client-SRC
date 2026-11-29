package dev.renderhud.modules.nickhider;

/**
 * Source-derived Nick Hider settings from ModNickHider: enabled=false,
 * hideName=true, hideRealName=true, hideOthersNames=false, customSuffix=false,
 * hideLobbyId=false, hideOwnSkin=true, useRealSkin=true, hideOthersSkin=false.
 * The native owner lives outside the recovered render dependency graph, so only
 * the option contract is source-derived here.
 */
public final class NickHiderSettings {
    public boolean enabled = false;
    public boolean hideName = true;
    public boolean hideRealName = true;
    public boolean hideOthersNames = false;
    public boolean customSuffix = false;
    public boolean hideLobbyId = false;
    public boolean hideOwnSkin = true;
    public boolean useRealSkin = true;
    public boolean hideOthersSkin = false;

    public NickHiderSettings copy() {
        NickHiderSettings copy = new NickHiderSettings();
        copy.enabled = enabled;
        copy.hideName = hideName;
        copy.hideRealName = hideRealName;
        copy.hideOthersNames = hideOthersNames;
        copy.customSuffix = customSuffix;
        copy.hideLobbyId = hideLobbyId;
        copy.hideOwnSkin = hideOwnSkin;
        copy.useRealSkin = useRealSkin;
        copy.hideOthersSkin = hideOthersSkin;
        return copy;
    }

    public void normalize() {
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NickHiderSettings settings)) return false;
        return enabled == settings.enabled
                && hideName == settings.hideName
                && hideRealName == settings.hideRealName
                && hideOthersNames == settings.hideOthersNames
                && customSuffix == settings.customSuffix
                && hideLobbyId == settings.hideLobbyId
                && hideOwnSkin == settings.hideOwnSkin
                && useRealSkin == settings.useRealSkin
                && hideOthersSkin == settings.hideOthersSkin;
    }

    @Override
    public int hashCode() {
        int hash = enabled ? 1 : 0;
        hash = 31 * hash + (hideName ? 1 : 0);
        hash = 31 * hash + (hideRealName ? 1 : 0);
        hash = 31 * hash + (hideOthersNames ? 1 : 0);
        hash = 31 * hash + (customSuffix ? 1 : 0);
        hash = 31 * hash + (hideLobbyId ? 1 : 0);
        hash = 31 * hash + (hideOwnSkin ? 1 : 0);
        hash = 31 * hash + (useRealSkin ? 1 : 0);
        hash = 31 * hash + (hideOthersSkin ? 1 : 0);
        return hash;
    }
}
