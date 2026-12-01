/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;

public final class OIICCOCCCHHRCRHHHOHIRROICCOHCH {
    public static Runnable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return () -> {
            try {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.run();
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        };
    }

    public static <T> Supplier<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return () -> {
            try {
                return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.get();
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        };
    }

    public static <T> Consumer<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return object -> {
            try {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCOICIHIROCHHIHOICCIIOOIRHOHII(object);
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        };
    }

    public static <T, U> Function<T, U> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, U> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return object -> {
            try {
                return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.apply(object);
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        };
    }

    @Generated
    private OIICCOCCCHHRCRHHHOHIRROICCOHCH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        public void run();
    }

    public static interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> {
        public T get();
    }

    public static interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> {
        public void RCOICIHIROCHHIHOICCIIOOIRHOHII(T var1);
    }

    public static interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, U> {
        public U apply(T var1);
    }
}

