/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    MINOS_HUNTER("Minos Hunter", false),
    SIAMESE_LYNXES("Siamese Lynxes", false),
    GAIA_CONSTRUCT("Gaia Construct", false),
    MINOTAUR("Minotaur", false),
    NYMPH("Stranded Nymph", false),
    HARPY("Harpy", false),
    CRETAN_BULL("Cretan Bull", false),
    MINOS_CHAMPION("Minos Champion", false),
    SPHINX("Sphinx", false),
    MINOS_INQUISITOR("Minos Inquisitor", true),
    MANTICORE("Manticore", true),
    KING_MINOS("King Minos", true);

    private final String name;
    private final boolean enabledByDefault;

    public static Set<String> names() {
        return Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).map(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getName).collect(Collectors.toSet());
    }

    public static Set<String> noLynxes() {
        return Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != SIAMESE_LYNXES).map(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getName).collect(Collectors.toSet());
    }

    public static Set<String> getEnabledByDefault() {
        return Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.enabledByDefault).map(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getName).collect(Collectors.toSet());
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, boolean bl) {
        this.name = string2;
        this.enabledByDefault = bl;
    }

    static {
    }
}

