/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import java.util.Locale;
import lombok.Generated;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    EMPTY,
    SKULL,
    ELYTRA,
    SHIELD,
    SWORD,
    PICKAXE,
    AXE,
    SHOVEL,
    HOE,
    BLOCK,
    ARMOR,
    POTION,
    SPLASH_POTION,
    LINGERING_POTION,
    TIPPED_ARROW,
    SPAWN_EGG,
    FIREWORK_STAR,
    UNKNOWN;

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI[] VALUES;
    private final String id = this.name().toLowerCase(Locale.ENGLISH);

    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
    }

    public boolean isAnyPotion() {
        return this == POTION || this == SPLASH_POTION || this == LINGERING_POTION;
    }

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI fromPath(String string) {
        if (string.contains("sword")) {
            return SWORD;
        }
        if (string.contains("boots") || string.contains("leggings") || string.contains("chestplate") || string.contains("helmet")) {
            return ARMOR;
        }
        if (string.contains("firework_star")) {
            return FIREWORK_STAR;
        }
        return UNKNOWN;
    }

    public String toString() {
        return this.id;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    static {
        VALUES = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.values();
    }
}

