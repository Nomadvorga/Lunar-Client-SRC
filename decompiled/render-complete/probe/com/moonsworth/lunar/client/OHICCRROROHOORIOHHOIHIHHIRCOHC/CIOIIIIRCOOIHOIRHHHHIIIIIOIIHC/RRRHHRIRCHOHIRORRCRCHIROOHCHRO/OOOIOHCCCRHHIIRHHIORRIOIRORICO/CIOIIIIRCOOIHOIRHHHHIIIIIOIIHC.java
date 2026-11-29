/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import java.util.Optional;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    GLOWING_MUSHROOM_CAVE("Glowing Mushroom Cave");

    @NotNull
    private final String scoreboardName;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
        this.scoreboardName = string2;
    }

    public static Optional<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> fromScoreboard(@NotNull String string) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
            if (!string.equals(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getScoreboardName())) continue;
            return Optional.of(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        }
        return Optional.empty();
    }

    @NotNull
    @Generated
    public String getScoreboardName() {
        return this.scoreboardName;
    }

    static {
    }
}

