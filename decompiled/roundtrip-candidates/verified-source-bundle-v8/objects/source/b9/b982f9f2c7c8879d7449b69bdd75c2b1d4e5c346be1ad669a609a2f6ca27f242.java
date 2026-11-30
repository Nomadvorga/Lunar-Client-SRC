/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.List;
import java.util.Objects;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

@RRHICHRIRRRCORIIIOICHIOIROCCRO
public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public boolean hidden;
    public String swapOnComplete;
    private transient String swapOnCompleteCache;
    private transient List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> swapOnCompleteCacheList;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.hidden = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.hidden;
        this.swapOnComplete = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.swapOnComplete;
    }

    @Nullable
    public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getSwapOnComplete() {
        if (!Objects.equals(this.swapOnCompleteCache, this.swapOnComplete)) {
            this.swapOnCompleteCacheList = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHHHIIHRIHRHHHRCRIIRCOHIICCR(this.swapOnComplete);
            this.swapOnCompleteCache = this.swapOnComplete;
        }
        return this.swapOnCompleteCacheList;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }
}

