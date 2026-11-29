/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    final private int CORCIHHHORRRHCOHOROHIOIIIRICCC;
    final private long CCRIHHIOHIIHOOHOCCHOOHRHHHHOIO;
    final private Instant RCIIIIHRCCRHCCHROHHCIROCRICHRC;
    final private List<Integer> OOICCOORCIRROIRIHOIHIOORICHIOI;
    final private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IIHCIHIHRRCCCCOCRIORCRHHCICHCI;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, long l, Instant instant, List<Integer> list, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        super();
        this.CORCIHHHORRRHCOHOROHIOIIIRICCC = n;
        this.CCRIHHIOHIIHOOHOCCHOOHRHHHHOIO = l;
        this.RCIIIIHRCCRHCCHROHHCIROCRICHRC = instant;
        this.OOICCOORCIRROIRIHOIHIOORICHIOI = list;
        this.IIHCIHIHRRCCCCOCRIORCRHHCICHCI = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
        return this.CORCIHHHORRRHCOHOROHIOIIIRICCC == cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCIHHHORRRHCOHOROHIOIIIRICCC;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.CORCIHHHORRRHCOHOROHIOIIIRICCC);
    }

    public Instant OICIORHIRHOICIHRHCOCHHORIORIII() {
        return this.RCIIIIHRCCRHCCHROHHCIROCRICHRC;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IRCCHHCOIRIHOCRROROCOHCIOIICRR() {
        return this.IIHCIHIHRRCCCCOCRIORCRHHCICHCI;
    }

    public String IRRRCRHHIHICOIRROCROOCHIRCRHRI() {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(this.RCIIIIHRCCRHCCHROHHCIROCRICHRC, ZoneId.systemDefault());
        return localDateTime.format(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ROOCOROCOIRRRHRCRICHIRRCRROCIH);
    }

    public List<Integer> HCOCRRHHHRRRRIOHHHHRHCHCHIIORH() {
        return this.OOICCOORCIRROIRIHOIHIOORICHIOI;
    }

    public long OHOHOHHHIRRCCROCCIHICCICRRIROR() {
        return this.CCRIHHIOHIIHOOHOCCHOOHRHHHHOIO;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "id;expireTime;grantedAt;recommendedJams;gifter", "CORCIHHHORRRHCOHOROHIOIIIRICCC", "CCRIHHIOHIIHOOHOCCHOOHRHHHHOIO", "RCIIIIHRCCRHCCHROHHCIROCRICHRC", "OOICCOORCIRROIRIHOIHIOORICHIOI", "IIHCIHIHRRCCCCOCRIORCRHHCICHCI"}, this);
    }

    public int id() {
        return this.CORCIHHHORRRHCOHOROHIOIIIRICCC;
    }

    public List<Integer> CRRRROIORHOOCRIICRICCRRIOHIRCH() {
        return this.OOICCOORCIRROIRIHOIHIOORICHIOI;
    }
}

