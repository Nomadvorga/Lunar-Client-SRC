/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.util.function.Consumer;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public void bridge$set(float var1);

    public void bridge$set(float var1, float var2);

    public void bridge$set(float var1, float var2, float var3);

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HRIIORRRCCIIHRRIOHOHHIHROCIOHI(final Consumer<Float[]> consumer) {
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(){

            @Override
            public void bridge$set(float f) {
                consumer.accept(new Float[]{Float.valueOf(f)});
            }

            @Override
            public void bridge$set(float f, float f2) {
                consumer.accept(new Float[]{Float.valueOf(f), Float.valueOf(f2)});
            }

            @Override
            public void bridge$set(float f, float f2, float f3) {
                consumer.accept(new Float[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            }
        };
    }
}

