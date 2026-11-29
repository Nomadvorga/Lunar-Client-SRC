/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  lombok.Generated
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.Generated;
import org.joml.Vector3d;
import org.joml.Vector3dc;

@RRHICHRIRRRCORIIIOICHIOIROCCRO
public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static final public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO EMPTY = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
    public String swapOnLocked;
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> textHolograms;
    transient private String swapOnLockedCache;
    transient private List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> swapOnLockedCacheList;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super();
        this.swapOnLocked = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.swapOnLocked;
        this.textHolograms = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.textHolograms.stream().map(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::new).collect(Collectors.toList());
    }

    public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getSwapOnLocked() {
        if (!Objects.equals(this.swapOnLockedCache, this.swapOnLocked)) {
            this.swapOnLockedCacheList = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHHHIIHRIHRHHHRCRIIRCOHIICCR(this.swapOnLocked);
            this.swapOnLockedCache = this.swapOnLocked;
        }
        return this.swapOnLockedCacheList;
    }

    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> getTextHolograms() {
        if (this.textHolograms == null) {
            this.textHolograms = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        }
        return this.textHolograms;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    static {
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public String text;
        public Vector3d pos;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.text = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.text;
            this.pos = new Vector3d((Vector3dc)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.pos);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Vector3d vector3d) {
            super();
            this.text = string;
            this.pos = vector3d;
        }
    }
}

