/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.UUID;
import lombok.Generated;

public final class IOHORHROICOIIHOCIHCRCCIOHHIHRH {
    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, UUID uUID, boolean bl) {
        if (!(uUID.version() == 4 || bl && uUID.version() == 1)) {
            return true;
        }
        if (string.contains(" ")) {
            return true;
        }
        if (string.isBlank()) {
            return true;
        }
        return string.contains("\u00a7");
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, boolean bl) {
        String string;
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSelf()) {
            return false;
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && ((string = ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cRRRHIIOROHIIOHRHHHRHOHIHCROHC).bridge$getTeamName().orElse("")).contains("npc") || string.startsWith("CIT-"))) {
            return true;
        }
        return IOHORHROICOIIHOCIHCRCCIOHHIHRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getName(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID(), bl);
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, boolean bl) {
        String string;
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$isSelf()) {
            return false;
        }
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && ((string = ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)oOOIOHCCCRHHIIRHHIORRIOIRORICO).bridge$getTeamName().orElse("")).contains("npc") || string.startsWith("CIT-"))) {
            return true;
        }
        return IOHORHROICOIIHOCIHCRCCIOHHIHRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getName(), oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID(), bl);
    }

    @Generated
    private IOHORHROICOIIHOCIHCRCCIOHHIHRH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

