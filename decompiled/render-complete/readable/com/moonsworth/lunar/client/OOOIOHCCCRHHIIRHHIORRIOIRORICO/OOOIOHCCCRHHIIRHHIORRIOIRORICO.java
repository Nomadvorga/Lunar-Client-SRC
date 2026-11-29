/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.function.Consumer;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    default public <T extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void handle(Class<T> clazz, Consumer<T> consumer) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, consumer);
    }

    default public <T extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<T> clazz, Runnable runnable) {
        this.handle(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> runnable.run());
    }

    default public <T extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Consumer<T> consumer, int n) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, consumer, n);
    }

    default public <T extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<T> clazz, Runnable runnable, int n) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> runnable.run(), n);
    }
}

