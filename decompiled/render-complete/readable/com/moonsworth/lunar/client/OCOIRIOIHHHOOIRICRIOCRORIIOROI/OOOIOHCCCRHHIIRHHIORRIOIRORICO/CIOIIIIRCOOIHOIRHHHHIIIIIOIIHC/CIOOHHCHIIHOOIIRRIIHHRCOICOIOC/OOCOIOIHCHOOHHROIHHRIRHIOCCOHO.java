/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    final private Duration OCHROCHOCRCHRIRHCOOROHORRHOIRO;
    final private Duration COCIORIIIOIOOHCCRIRICOIROCOCIO;
    final private Long HOIRICOORRRHHOCCCROOHCORROOCIR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Duration duration, Duration duration2, Long l) {
        super();
        this.OCHROCHOCRCHRIRHCOOROHORRHOIRO = duration;
        this.COCIORIIIOIOOHCCRIRICOIROCOCIO = duration2;
        this.HOIRICOORRRHHOCCCROOHCORROOCIR = l;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHOOHCCORHRRIOIHOOHCOCOICCHROC() {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Duration.ofSeconds(5L), Duration.ofSeconds(30L), 0x20000000L);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "minimumLifetime;resourceAliveDuration;resourceMaxVideoMemory", "OCHROCHOCRCHRIRHCOOROHORRHOIRO", "COCIORIIIOIOOHCCRIRICOIROCOCIO", "HOIRICOORRRHHOCCCROOHCORROOCIR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "minimumLifetime;resourceAliveDuration;resourceMaxVideoMemory", "OCHROCHOCRCHRIRHCOOROHORRHOIRO", "COCIORIIIOIOOHCCRIRICOIROCOCIO", "HOIRICOORRRHHOCCCROOHCORROOCIR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "minimumLifetime;resourceAliveDuration;resourceMaxVideoMemory", "OCHROCHOCRCHRIRHCOOROHORRHOIRO", "COCIORIIIOIOOHCCRIRICOIROCOCIO", "HOIRICOORRRHHOCCCROOHCORROOCIR"}, this, object);
    }

    public Duration RRORORIOCCIROIRCCIICORRIROCOIO() {
        return this.OCHROCHOCRCHRIRHCOOROHORRHOIRO;
    }

    public Duration RRIHIHRRICHCRORCRIHRRORCRRCOIO() {
        return this.COCIORIIIOIOOHCCRIRICOIROCOCIO;
    }

    public Long HOOOOCRRICOORCCHIHHCHHROROHHIC() {
        return this.HOIRICOORRRHHOCCCROOHCORROOCIR;
    }
}

