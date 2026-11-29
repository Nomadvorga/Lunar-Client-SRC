/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.function.BooleanSupplier;
import java.util.function.Function;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public enum RCRCIRCCHIIHOCCRRICHICCCRHRHIH {
    ANY,
    TRUE,
    FALSE;


    private RCRCIRCCHIIHOCCRRICHICCCRHRHIH() {
    }

    public boolean isConditional() {
        return this == ANY;
    }

    public boolean isTrue() {
        return this == TRUE;
    }

    public boolean isFalse() {
        return this == FALSE;
    }

    public boolean isConditionalOrTrue(BooleanSupplier booleanSupplier) {
        return this.isConditional() ? booleanSupplier.getAsBoolean() : this.isTrue();
    }

    public boolean isConditionalOrFalse(BooleanSupplier booleanSupplier) {
        return this.isConditional() ? booleanSupplier.getAsBoolean() : this.isFalse();
    }

    public boolean isConditionalOrElse(BooleanSupplier booleanSupplier, boolean bl) {
        return this.isConditional() ? booleanSupplier.getAsBoolean() : bl;
    }

    public static RCRCIRCCHIIHOCCRRICHICCCRHRHIH orDefault(@Nullable RCRCIRCCHIIHOCCRRICHICCCRHRHIH rCRCIRCCHIIHOCCRRICHICCCRHRHIH) {
        return rCRCIRCCHIIHOCCRRICHICCCRHRHIH == null ? ANY : rCRCIRCCHIIHOCCRRICHICCCRHRHIH;
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> {
        @Nullable
        private final Function<T, Boolean> OIRRIHORCRRHHORCHIHICRROIOIHRH;

        @Override
        public RCRCIRCCHIIHOCCRRICHICCCRHRHIH IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(T t2) {
            return this.OIRRIHORCRRHHORCHIHICRROIOIHRH == null ? ANY : (this.OIRRIHORCRRHHORCHIHICRROIOIHRH.apply(t2) != false ? TRUE : FALSE);
        }

        @Override
        public RCRCIRCCHIIHOCCRRICHICCCRHRHIH CIHCHOOHIHIHIIHIIOCOHOOCIIIHII() {
            return ANY;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable Function<T, Boolean> function) {
            super();
            this.OIRRIHORCRRHHORCHIHICRROIOIHRH = function;
        }
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        @Nullable
        private final BooleanSupplier IICIIOHHIIORICOHRCIOCCHCHHHCCH;

        @Override
        public RCRCIRCCHIIHOCCRRICHICCCRHRHIH CIHCHOOHIHIHIIHIIOCOHOOCIIIHII() {
            return this.IICIIOHHIIORICOHRCIOCCHCHHHCCH == null ? ANY : (this.IICIIOHHIIORICOHRCIOCCHCHHHCCH.getAsBoolean() ? TRUE : FALSE);
        }

        @Generated
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable BooleanSupplier booleanSupplier) {
            super();
            this.IICIIOHHIIORICOHRCIOCCHCHHHCCH = booleanSupplier;
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        private final RCRCIRCCHIIHOCCRRICHICCCRHRHIH ROOCHCOOHROIHORHROCROOROOCRICC;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super();
            this.ROOCHCOOHROIHORHROCROOROOCRICC = ANY;
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(boolean bl) {
            super();
            this.ROOCHCOOHROIHORHROCROOROOCRICC = bl ? TRUE : FALSE;
        }

        @Override
        public RCRCIRCCHIIHOCCRRICHICCCRHRHIH CIHCHOOHIHIHIIHIIOCOHOOCIIIHII() {
            return this.ROOCHCOOHROIHORHROCROOROOCRICC;
        }

        @Generated
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(RCRCIRCCHIIHOCCRRICHICCCRHRHIH rCRCIRCCHIIHOCCRRICHICCCRHRHIH) {
            super();
            this.ROOCHCOOHROIHORHROCROOROOCRICC = rCRCIRCCHIIHOCCRRICHICCCRHRHIH;
        }
    }

    public static abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public abstract RCRCIRCCHIIHOCCRRICHICCCRHRHIH IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(T var1);
    }

    public static abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }

        public abstract RCRCIRCCHIIHOCCRRICHICCCRHRHIH CIHCHOOHIHIHIIHIIOCOHOOCIIIHII();

        public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null ? new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() : cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
    }
}

