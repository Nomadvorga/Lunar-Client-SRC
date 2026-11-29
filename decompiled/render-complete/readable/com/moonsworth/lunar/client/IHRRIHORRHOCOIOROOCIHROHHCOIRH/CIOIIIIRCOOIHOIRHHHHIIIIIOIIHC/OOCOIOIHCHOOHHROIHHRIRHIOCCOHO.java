/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> OCCOCHIHIIIIHICCORIOIRIHORRHII = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>>();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Consumer<T> consumer, int n, Class<T> clazz) {
        this.OCCOCHIHIIIIHICCORIOIRIHORRHII.add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>(consumer, n, clazz));
    }

    public void clear() {
        this.OCCOCHIHIIIIHICCORIOIRIHORRHII.clear();
    }

    public void OOICHOCHRCRCHIOROIHIHOCRCOOCCC() {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.OCCOCHIHIIIIHICCORIOIRIHORRHII) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.register();
        }
    }

    public void IOICCIOCICCOHOIIOIHOOIIIRIHROO() {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.OCCOCHIHIIIIHICCORIOIRIHORRHII) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCICCOOICCIIHOHHOICHOOHHOICRR();
        }
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> OOOIICHOIHOCCRCHHIICICIHOICIHR() {
        return this.OCCOCHIHIIIIHICCORIOIRIHORRHII;
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
    extends Record {
        final private Consumer<T> CIHOCHCHRCHCIIROCCOHCCHRHCIROO;
        final private int RRIOROCCRORIIIHHHOICOIHHOIICCH;
        final private Class<T> CCHRCCCHRCCRHICIROOCRIOOORCIII;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Consumer<T> consumer, int n, Class<T> clazz) {
            super();
            this.CIHOCHCHRCHCIIROCCOHCCHRHCIROO = consumer;
            this.RRIOROCCRORIIIHHHOICOIHHOIICCH = n;
            this.CCHRCCCHRCCRHICIROOCRIOOORCIII = clazz;
        }

        public void register() {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.CCHRCCCHRCCRHICIROOCRIOOORCIII, this.CIHOCHCHRCHCIIROCCOHCCHRHCIROO, this.RRIOROCCRORIIIHHHOICOIHHOIICCH);
        }

        public void RHCICCOOICCIIHOHHOICHOOHHOICRR() {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.CCHRCCCHRCCRHICIROOCRIOOORCIII, this.CIHOCHCHRCHCIIROCCOHCCHRHCIROO);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "handler;priority;eventClass", "CIHOCHCHRCHCIIROCCOHCCHRHCIROO", "RRIOROCCRORIIIHHHOICOIHHOIICCH", "CCHRCCCHRCCRHICIROOCRIOOORCIII"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "handler;priority;eventClass", "CIHOCHCHRCHCIIROCCOHCCHRHCIROO", "RRIOROCCRORIIIHHHOICOIHHOIICCH", "CCHRCCCHRCCRHICIROOCRIOOORCIII"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "handler;priority;eventClass", "CIHOCHCHRCHCIIROCCOHCCHRHCIROO", "RRIOROCCRORIIIHHHOICOIHHOIICCH", "CCHRCCCHRCCRHICIROOCRIOOORCIII"}, this, object);
        }

        public Consumer<T> OIIIRRCCCOCOOOHCHRRROCHORRICRO() {
            return this.CIHOCHCHRCHCIIROCCOHCCHRHCIROO;
        }

        public int priority() {
            return this.RRIOROCCRORIIIHHHOICOIHHOIICCH;
        }

        public Class<T> HOIICHCRRIICHOIIHOCCIRHCIIIOCI() {
            return this.CCHRCCCHRCCRHICIROOCRIOOORCIII;
        }
    }
}

