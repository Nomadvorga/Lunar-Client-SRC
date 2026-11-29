/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.eliotlash.molang.utils.Interpolations;
import com.eliotlash.molang.utils.MolangUtils;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import lombok.Generated;
import software.bernie.geckolib3.core.easing.EasingManager;
import software.bernie.geckolib3.core.easing.EasingType;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private final EasingType easingType;
    private final String HICRIRHRCCRIRHIIHICOHCHRROCIIC;
    private double length;
    private boolean RCHRCIIIHRRRRRICIIHORHCRIIOHCH;
    private long startTime = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
    private boolean IRIOOOOOOHCHCCCOCCOCHCIIRCCHIO = false;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(EasingType easingType, String string, double d, boolean bl) {
        super();
        this.easingType = easingType;
        this.HICRIRHRCCRIRHIIHICOHCHRROCIIC = string;
        this.length = d;
        this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH = bl;
    }

    public double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, double d, List<Double> list) {
        if (bl == this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH) {
            if (!this.IRIOOOOOOHCHCCCOCCOCHCIIRCCHIO) {
                return MolangUtils.booleanToFloat(this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH);
            }
            this.startTime = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
            boolean bl2 = this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH = !this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH;
        }
        if (!this.IRIOOOOOOHCHCCCOCCOCHCIIRCCHIO) {
            this.startTime = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
        }
        this.IRIOOOOOOHCHCCCOCCOCHCIIRCCHIO = true;
        double d2 = (double)this.startTime + d * 1000.0;
        double d3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO() - this.startTime;
        double d4 = d3 / (d2 - (double)this.startTime);
        if ((double)(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO() - this.startTime) >= d * 1000.0) {
            this.IRIOOOOOOHCHCCCOCCOCHCIIRCCHIO = false;
            this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH = bl;
            return MolangUtils.booleanToFloat(this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH);
        }
        d4 = EasingManager.ease(d4, this.easingType, list);
        return Interpolations.lerp((double)MolangUtils.booleanToFloat(this.RCHRCIIIHRRRRRICIIHORHCRIIOHCH), (double)MolangUtils.booleanToFloat(bl), d4);
    }

    @Generated
    public String getQuery() {
        return this.HICRIRHRCCRIRHIIHICOHCHRROCIIC;
    }

    @Generated
    public double getLength() {
        return this.length;
    }
}

