package dev.renderhud.core;

import java.util.Objects;

/** Source-derived Armor Status options; item values arrive only through input. */
public final class ArmorStatusSettings {
    public boolean enabled = true;
    public double scale = 1.0;
    public boolean showWhileTyping = false;
    public boolean moveArmorIndividually = false;
    public boolean textShadow = true;
    public boolean damageOverlay = true;
    public boolean itemDamage = true;
    public boolean armorDamage = true;
    public boolean maxDamage = false;
    public boolean hideUnbreakableDurability = true;
    public DurabilityPosition durabilityPosition = DurabilityPosition.RIGHT;
    public ListMode listMode = ListMode.VERTICAL;
    /** Original renderer default is numeric remaining durability. */
    public DamageDisplay damageDisplay = DamageDisplay.VALUE;
    public DamageThreshold damageThreshold = DamageThreshold.PERCENT;
    public boolean staticDamageColors = false;
    public boolean itemName = false;
    public boolean itemCount = true;
    public int nameTextColor = 0xFFFFFFFF;
    public int lowestColor = -5636096;
    public int lowColor = -43691;
    public int mediumLowColor = -22016;
    public int mediumColor = -171;
    public int highColor = -11141291;
    public int highestColor = 0xFFFFFFFF;

    public static ArmorStatusSettings defaults() {
        return new ArmorStatusSettings();
    }

    public ArmorStatusSettings copy() {
        ArmorStatusSettings copy = new ArmorStatusSettings();
        copy.enabled = enabled;
        copy.scale = scale;
        copy.showWhileTyping = showWhileTyping;
        copy.moveArmorIndividually = moveArmorIndividually;
        copy.textShadow = textShadow;
        copy.damageOverlay = damageOverlay;
        copy.itemDamage = itemDamage;
        copy.armorDamage = armorDamage;
        copy.maxDamage = maxDamage;
        copy.hideUnbreakableDurability = hideUnbreakableDurability;
        copy.durabilityPosition = durabilityPosition;
        copy.listMode = listMode;
        copy.damageDisplay = damageDisplay;
        copy.damageThreshold = damageThreshold;
        copy.staticDamageColors = staticDamageColors;
        copy.itemName = itemName;
        copy.itemCount = itemCount;
        copy.nameTextColor = nameTextColor;
        copy.lowestColor = lowestColor;
        copy.lowColor = lowColor;
        copy.mediumLowColor = mediumLowColor;
        copy.mediumColor = mediumColor;
        copy.highColor = highColor;
        copy.highestColor = highestColor;
        return copy;
    }

    public void normalize() {
        scale = Double.isFinite(scale) ? Math.clamp(scale, 0.25, 5.0) : 1.0;
        if (durabilityPosition == null) durabilityPosition = DurabilityPosition.RIGHT;
        if (listMode == null) listMode = ListMode.VERTICAL;
        if (damageDisplay == null) damageDisplay = DamageDisplay.VALUE;
        if (damageThreshold == null) damageThreshold = DamageThreshold.PERCENT;
    }

    public enum DurabilityPosition { LEFT, RIGHT, TOP, BOTTOM }

    public enum ListMode { VERTICAL, HORIZONTAL }

    public enum DamageDisplay { VALUE, PERCENT }

    public enum DamageThreshold { VALUE, PERCENT }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ArmorStatusSettings that)) return false;
        return enabled == that.enabled && Double.compare(scale, that.scale) == 0
                && showWhileTyping == that.showWhileTyping && moveArmorIndividually == that.moveArmorIndividually
                && textShadow == that.textShadow && damageOverlay == that.damageOverlay
                && itemDamage == that.itemDamage && armorDamage == that.armorDamage
                && maxDamage == that.maxDamage && hideUnbreakableDurability == that.hideUnbreakableDurability
                && durabilityPosition == that.durabilityPosition && listMode == that.listMode
                && damageDisplay == that.damageDisplay && damageThreshold == that.damageThreshold
                && staticDamageColors == that.staticDamageColors && itemName == that.itemName
                && itemCount == that.itemCount && nameTextColor == that.nameTextColor
                && lowestColor == that.lowestColor && lowColor == that.lowColor
                && mediumLowColor == that.mediumLowColor && mediumColor == that.mediumColor
                && highColor == that.highColor && highestColor == that.highestColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, scale, showWhileTyping, moveArmorIndividually, textShadow,
                damageOverlay, itemDamage, armorDamage, maxDamage, hideUnbreakableDurability,
                durabilityPosition, listMode, damageDisplay, damageThreshold, staticDamageColors,
                itemName, itemCount, nameTextColor, lowestColor, lowColor, mediumLowColor,
                mediumColor, highColor, highestColor);
    }
}
