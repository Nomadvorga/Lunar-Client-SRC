/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC;
    final private Instant HIIHCOCOHROHCRCHHHIIIHRRCROOIR;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Instant.now());
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Instant instant) {
        super();
        this.OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.HIIHCOCOHROHCRCHHHIIIHRRCROOIR = instant;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "type;instant", "OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC", "HIIHCOCOHROHCRCHHHIIIHRRCROOIR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "type;instant", "OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC", "HIIHCOCOHROHCRCHHHIIIHRRCROOIR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "type;instant", "OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC", "HIIHCOCOHROHCRCHHHIIIHRRCROOIR"}, this, object);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OROCCOOIRICCCIHRRCROOHCIOHRHOR() {
        return this.OCIOHHHIHCHOCOIRIRIIRIHCCIOHRC;
    }

    public Instant HRIHIRRHOIOCOCIHIIOOHHCIRRCCII() {
        return this.HIIHCOCOHROHCRCHHHIIIHRRCROOIR;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        MELEE,
        ARROW,
        ROD,
        THROWABLE;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

