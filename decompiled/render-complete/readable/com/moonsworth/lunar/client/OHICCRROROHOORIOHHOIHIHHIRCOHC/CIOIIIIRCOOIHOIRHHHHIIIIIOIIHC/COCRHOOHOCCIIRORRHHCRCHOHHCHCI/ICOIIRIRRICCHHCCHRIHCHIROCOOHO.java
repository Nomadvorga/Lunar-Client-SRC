/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    final private Queue<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CHRRRCIHHOOROCHIRICRCOHRORRCRC = new ConcurrentLinkedDeque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHIIRIRHCOROOHORIRRIHCRRCCCIIO;
    final private int ROHRRHHOHHRRIOCHORCHIRCCOIRRHO;
    final private int IRIIICRROOHCCIRIORCHHHOCRRICRR;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n, int n2) {
        super();
        this.CHIIRIRHCOROOHORIRRIHCRRCCCIIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.ROHRRHHOHHRRIOCHORCHIRCCOIRRHO = n;
        this.IRIIICRROOHCCIRIORCHHHOCRRICRR = n2;
    }

    @Generated
    public Queue<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RHIRHROIHRCHIHCOCHOIRIOIORHIOC() {
        return this.CHRRRCIHHOOROCHIRICRCOHRORRCRC;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCHOIOCHCHOCRIRCRCIIRHICRRRRRI() {
        return this.CHIIRIRHCOROOHORIRRIHCRRCCCIIO;
    }

    @Generated
    public int HRCROCCIIIRCIRHHCHIOCHCHRHOCHR() {
        return this.ROHRRHHOHHRRIOCHORCHIRCCOIRRHO;
    }

    @Generated
    public int RHCOCCRHHOROORRIRRHRIICCCCHCIR() {
        return this.IRIIICRROOHCCIRIORCHHHOCRRICRR;
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        SINGLE_CHUNK,
        FULL_MAP;


        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        }

        static {
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private long IHIIOIOOICIOIIOCCHORHOIOCRROHC;
        final private int[] IHOHCRHCIHOHHIIRRROCHCHHCIHOCO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, int[] nArray) {
            super();
            this.IHIIOIOOICIOIIOCCHORHOIOCRROHC = l;
            this.IHOHCRHCIHOHHIIRRROCHCHHCIHOCO = nArray;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "chunkPos;colorData", "IHIIOIOOICIOIIOCCHORHOIOCRROHC", "IHOHCRHCIHOHHIIRRROCHCHHCIHOCO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "chunkPos;colorData", "IHIIOIOOICIOIIOCCHORHOIOCRROHC", "IHOHCRHCIHOHHIIRRROCHCHHCIHOCO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "chunkPos;colorData", "IHIIOIOOICIOIIOCCHORHOIOCRROHC", "IHOHCRHCIHOHHIIRRROCHCHHCIHOCO"}, this, object);
        }

        public long OIHHOCCIIHCCHIHCHIOCHRCICRHHIO() {
            return this.IHIIOIOOICIOIIOCCHORHOIOCRROHC;
        }

        public int[] CICRORHICCRRCROCRIOICHHCCRHORI() {
            return this.IHOHCRHCIHOHHIIRRROCHCHHCIHOCO;
        }
    }
}

