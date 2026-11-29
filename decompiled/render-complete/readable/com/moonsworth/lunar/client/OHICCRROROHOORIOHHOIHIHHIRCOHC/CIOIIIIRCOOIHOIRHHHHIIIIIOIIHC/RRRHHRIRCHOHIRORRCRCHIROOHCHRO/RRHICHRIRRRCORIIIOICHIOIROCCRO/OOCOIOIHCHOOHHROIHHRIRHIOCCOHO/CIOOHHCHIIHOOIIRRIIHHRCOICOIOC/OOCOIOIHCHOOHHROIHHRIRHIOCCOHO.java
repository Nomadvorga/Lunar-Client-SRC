/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    @SerializedName(value="rarity")
    final private OOOIOHCCCRHHIIRHHIORRIOIRORICO OHCRCOOCHICOHIRHICHIOCRCOHIIHH;
    @SerializedName(value="collected")
    final private boolean HHCHRHOOCORCIRRIOORROIOORHCHHC;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, boolean bl) {
        super();
        this.OHCRCOOCHICOHIRHICHIOCRCOHIIHH = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        this.HHCHRHOOCORCIRRIOORROIOORHCHHC = bl;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rarity;collected", "OHCRCOOCHICOHIRHICHIOCRCOHIIHH", "HHCHRHOOCORCIRRIOORROIOORHCHHC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rarity;collected", "OHCRCOOCHICOHIRHICHIOCRCOHIIHH", "HHCHRHOOCORCIRRIOORROIOORHCHHC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rarity;collected", "OHCRCOOCHICOHIRHICHIOCRCOHIIHH", "HHCHRHOOCORCIRRIOORROIOORHCHHC"}, this, object);
    }

    @SerializedName(value="rarity")
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO ORHRICCOHCRICHHIRROCRHRHIIIOHO() {
        return this.OHCRCOOCHICOHIRHICHIOCRCOHIIHH;
    }

    @SerializedName(value="collected")
    public boolean HRHRCHCROOICCOIHCRRIIIROIROIIC() {
        return this.HHCHRHOOCORCIRRIOORROIOORHCHHC;
    }
}

