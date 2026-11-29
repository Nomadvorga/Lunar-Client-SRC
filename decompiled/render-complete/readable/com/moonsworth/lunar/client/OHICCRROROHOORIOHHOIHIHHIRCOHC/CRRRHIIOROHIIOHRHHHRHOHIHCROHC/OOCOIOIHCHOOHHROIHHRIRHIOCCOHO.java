/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    @Nullable
    final private BooleanSupplier CCROIIICIICRICHHHRIHRCCHCHORII;
    @NotNull
    final private CRRRHIIOROHIIOHRHHHRHOHIHCROHC ICIHOCCHCICCIIHROHHOHICHCHOROI;

    @Override
    @NotNull
    public <T extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC> T IHHCCCHIICIHOHIRRIRROICRCCHCCH() {
        return (T)this.ICIHOCCHCICCIIHROHHOHICHCHOROI;
    }

    @Override
    public boolean RCHCCIIOHCOOHOCICRHCRHHOIIRICI() {
        return this.CCROIIICIICRICHHHRIHRCCHCHORII == null || this.CCROIIICIICRICHHHRIHRCCHCHORII.getAsBoolean();
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable BooleanSupplier booleanSupplier, @NotNull CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            throw new NullPointerException("parentFeature is marked non-null but is null");
        }
        this.CCROIIICIICRICHHHRIHRCCHCHORII = booleanSupplier;
        this.ICIHOCCHCICCIIHROHHOHICHCHOROI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }
}

