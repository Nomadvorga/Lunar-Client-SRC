/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    final private String IHHCROCICCOOIRIIHCCHOIRHIIIOII;
    final private Set<Long> CHIRCCHHCRHHOROCHCCCRIICOIORRO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Set<Long> set) {
        super();
        this.IHHCROCICCOOIRIIHCCHOIRHIIIOII = string;
        this.CHIRCCHHCRHHOROCHCCCRIICOIORRO = set;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;incompatibleCosmetics", "IHHCROCICCOOIRIIHCCHOIRHIIIOII", "CHIRCCHHCRHHOROCHCCCRIICOIORRO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;incompatibleCosmetics", "IHHCROCICCOOIRIIHCCHOIRHIIIOII", "CHIRCCHHCRHHOROCHCCCRIICOIORRO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "name;incompatibleCosmetics", "IHHCROCICCOOIRIIHCCHOIRHIIIOII", "CHIRCCHHCRHHOROCHCCCRIICOIORRO"}, this, object);
    }

    public String name() {
        return this.IHHCROCICCOOIRIIHCCHOIRHIIIOII;
    }

    public Set<Long> HCRHRCOCCCICRCHIHHIOOCOCCHRROR() {
        return this.CHIRCCHHCRHHOROCHCCCRIICOIORRO;
    }
}

