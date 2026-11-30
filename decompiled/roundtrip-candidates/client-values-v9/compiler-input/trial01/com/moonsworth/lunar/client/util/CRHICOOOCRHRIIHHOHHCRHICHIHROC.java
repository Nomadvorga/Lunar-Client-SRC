/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.function.Supplier;
import javax.annotation.OverridingMethodsMustInvokeSuper;

public interface CRHICOOOCRHRIIHHOHHCRHICHIHROC {
    default public <S> S CIRHHOCCROHIIIRHHCRRCRRCOOHRHH() {
        this.CIHIRRICOCRIRICRRHHIIIOOOOIIRC();
        return (S)this;
    }

    @OverridingMethodsMustInvokeSuper
    public void CIHIRRICOCRIRICRRHHIIIOOOOIIRC();

    public static <S extends CRHICOOOCRHRIIHHOHHCRHICHIHROC> S RHOIROOICIIRHHIHICCHOCCHIOHROO(Supplier<S> supplier) {
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = (CRHICOOOCRHRIIHHOHHCRHICHIHROC)supplier.get();
        cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRRICOCRIRICRRHHIIIOOOOIIRC();
        return (S)cRHICOOOCRHRIIHHOHHCRHICHIHROC;
    }
}

