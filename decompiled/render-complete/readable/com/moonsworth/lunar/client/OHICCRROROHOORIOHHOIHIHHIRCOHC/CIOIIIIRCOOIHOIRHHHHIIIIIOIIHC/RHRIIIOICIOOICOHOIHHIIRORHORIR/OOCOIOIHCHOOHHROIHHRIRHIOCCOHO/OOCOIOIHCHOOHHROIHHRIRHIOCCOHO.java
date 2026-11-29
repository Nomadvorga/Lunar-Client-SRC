/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Arrays;
import java.util.Locale;
import lombok.Generated;

@RRHICHRIRRRCORIIIOICHIOIROCCRO
public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    SKIP_UNBIND_FRAME_BUFFER(OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 29 && OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isNvidia()),
    BETTER_TEXT_BATCHING(OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 35),
    MULTIPLE_BUFFERS_PER_FENCE(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isNvidia()),
    GECKO_CURRENT_PROGRAM_CACHE(OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6);

    final private boolean enabledByDefault;
    final private boolean canChangeAtRuntime;
    static final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] toggleableEnabledOptis;
    static final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] enabledOptis;
    static final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] toggleableDisabledOptis;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl) {
        this(bl, true);
    }

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, boolean bl2) {
        this.enabledByDefault = bl;
        this.canChangeAtRuntime = bl2;
    }

    public boolean isEnabled() {
        if (!this.canChangeAtRuntime) {
            return this.enabledByDefault;
        }
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
    }

    private static boolean isNvidia() {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().CIHCICHOROHCHRIRRORCRRHOHRHCHO();
        String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHOOOCCIOCICROHHHCHRIICCHHHOOO.toLowerCase(Locale.ROOT);
        String string2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROIIOIHICHIIHOOIOCROOCICIOCIOO.toLowerCase(Locale.ROOT);
        return string.contains("nvidia") || string2.contains("nvidia");
    }

    @Generated
    public boolean isEnabledByDefault() {
        return this.enabledByDefault;
    }

    @Generated
    public boolean isCanChangeAtRuntime() {
        return this.canChangeAtRuntime;
    }

    @Generated
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] getToggleableEnabledOptis() {
        return toggleableEnabledOptis;
    }

    @Generated
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] getEnabledOptis() {
        return enabledOptis;
    }

    @Generated
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] getToggleableDisabledOptis() {
        return toggleableDisabledOptis;
    }

    static {
        toggleableEnabledOptis = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[])Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isEnabledByDefault() && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.canChangeAtRuntime).toArray(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]::new);
        enabledOptis = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[])Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).filter(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::isEnabledByDefault).toArray(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]::new);
        toggleableDisabledOptis = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[])Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> !oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isEnabledByDefault() && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.canChangeAtRuntime).toArray(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[]::new);
    }
}

