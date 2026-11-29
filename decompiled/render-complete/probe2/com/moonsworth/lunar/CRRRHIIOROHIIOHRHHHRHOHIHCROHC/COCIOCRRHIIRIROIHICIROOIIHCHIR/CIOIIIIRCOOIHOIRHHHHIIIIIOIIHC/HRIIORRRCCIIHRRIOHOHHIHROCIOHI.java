/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends Record {
    private final int IOCORRRCHHOROCIHHRHRHHCCHCCHIO;
    private final ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] IICOCRIHRRCRCHICOCIROIOORRIIIO;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n, ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) {
        super();
        this.IOCORRRCHHOROCIHHRHRHHCCHCCHIO = n;
        this.IICOCRIHRRCRCHICOCIROIOORRIIIO = iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "version;targets", "IOCORRRCHHOROCIHHRHRHHCCHCCHIO", "IICOCRIHRRCRCHICOCIROIOORRIIIO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "version;targets", "IOCORRRCHHOROCIHHRHRHHCCHCCHIO", "IICOCRIHRRCRCHICOCIROIOORRIIIO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "version;targets", "IOCORRRCHHOROCIHHRHRHHCCHCCHIO", "IICOCRIHRRCRCHICOCIROIOORRIIIO"}, this, object);
    }

    public int version() {
        return this.IOCORRRCHHOROCIHHRHRHHCCHCCHIO;
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] HOCORHHHHOHCRHOCRRIRCCHHRCIIRO() {
        return this.IICOCRIHRRCRCHICOCIROIOORRIIIO;
    }
}

