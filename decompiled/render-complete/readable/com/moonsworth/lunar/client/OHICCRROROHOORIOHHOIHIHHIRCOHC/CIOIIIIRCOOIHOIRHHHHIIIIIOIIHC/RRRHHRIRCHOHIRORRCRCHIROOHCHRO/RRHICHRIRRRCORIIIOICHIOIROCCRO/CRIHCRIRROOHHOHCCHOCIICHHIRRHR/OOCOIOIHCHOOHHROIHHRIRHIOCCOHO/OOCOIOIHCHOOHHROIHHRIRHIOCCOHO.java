/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    SPEED(1, "speed"),
    SLOWNESS(2, "slowness"),
    HASTE(3, "haste"),
    MINING_FATIGUE(4, "mining_fatigue"),
    STRENGTH(5, "strength"),
    INSTANT_HEALTH(6, "instant_health"),
    INSTANT_DAMAGE(7, "instant_damage"),
    JUMP_BOOST(8, "jump_boost"),
    NAUSEA(9, "nausea"),
    REGENERATION(10, "regeneration"),
    RESISTANCE(11, "resistance"),
    FIRE_RESISTANCE(12, "fire_resistance"),
    WATER_BREATHING(13, "water_breathing"),
    INVISIBILITY(14, "invisibility"),
    BLINDNESS(15, "blindness"),
    NIGHT_VISION(16, "night_vision"),
    HUNGER(17, "hunger"),
    WEAKNESS(18, "weakness"),
    POISON(19, "poison"),
    WITHER(20, "wither"),
    HEALTH_BOOST(21, "health_boost"),
    ABSORPTION(22, "absorption"),
    SATURATION(23, "saturation");

    final private int legacyId;
    final private String id;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC potion;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, String string2) {
        this.legacyId = n2;
        this.id = string2;
        this.potion = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIRCRCOOHRCORIHRRHHHIICIRRCOI().HIHCRHHRRCCOOCIRHHOROHRROOIHCO(string2);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getById(int n) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.legacyId != n) continue;
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        return null;
    }

    @Generated
    public int getLegacyId() {
        return this.legacyId;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getPotion() {
        return this.potion;
    }

    static {
    }
}

