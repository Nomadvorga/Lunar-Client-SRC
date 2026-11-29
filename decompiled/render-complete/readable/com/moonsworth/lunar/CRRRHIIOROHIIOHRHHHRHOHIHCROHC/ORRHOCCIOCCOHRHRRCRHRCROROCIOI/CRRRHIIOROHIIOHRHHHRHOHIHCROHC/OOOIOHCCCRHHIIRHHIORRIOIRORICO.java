/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.util.Optional;
import java.util.function.Consumer;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO<T extends OOOIOHCCCRHHIIRHHIORRIOIRORICO<T, S>, S extends T> {
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIOIOCRIRIICCORCHHCHHOHHHCHHCC() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS;
    }

    public T HOOOROIOROHOHRIRHHCRRRRICROHCO();

    default public Optional<S> OIRIIOOOCRCOCROHCHIOHCCOROICCH() {
        return this.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS ? Optional.empty() : Optional.of(this);
    }

    default public boolean isSuccessful() {
        return this.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS;
    }

    default public boolean COHIIOCHOIRRHIICRHHORICOCRROOC() {
        return this.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS;
    }

    default public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(Consumer<S> consumer) {
        if (this.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS) {
            consumer.accept(this);
        }
    }

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Consumer<S> consumer, Runnable runnable) {
        if (this.IIOIOCRIRIICCORCHHCHHOHHHCHHCC() != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MISS) {
            consumer.accept(this);
        } else {
            runnable.run();
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        MISS,
        BLOCK,
        LIGHT,
        BIOME,
        ENTITY,
        CHUNK,
        COSMETIC,
        SPRAY,
        CLIENT_ENTITY;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

