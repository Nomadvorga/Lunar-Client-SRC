/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends Record
implements HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCRCHCOORIIIORHRRCHIRIOICHORH;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.COCRCHCOORIIIORHRRCHIRIOICHORH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "attachment", "COCRCHCOORIIIORHRRCHIRIOICHORH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "attachment", "COCRCHCOORIIIORHRRCHIRIOICHORH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "attachment", "COCRCHCOORIIIORHRRCHIRIOICHORH"}, this, object);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CICCHRIOIIOIOIRCRCOHIHRHIRIOHR() {
        return this.COCRCHCOORIIIORHRRCHIRIOICHORH;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        COLOR,
        DEPTH;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

