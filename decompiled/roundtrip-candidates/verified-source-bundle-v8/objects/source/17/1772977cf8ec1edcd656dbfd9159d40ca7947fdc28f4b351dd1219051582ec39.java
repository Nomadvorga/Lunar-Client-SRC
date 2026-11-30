/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Set;
import org.joml.Vector3ic;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Record {
    private final Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Set<Vector3ic>> IHROOICRORCICORCCOIHRCRHIOIHCR;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Set<Vector3ic>> map) {
        super();
        this.IHROOICRORCICORCCOIHRCRHIOIHCR = map;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "locations", "IHROOICRORCICORCCOIHRCRHIOIHCR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "locations", "IHROOICRORCICORCCOIHRCRHIOIHCR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "locations", "IHROOICRORCICORCCOIHRCRHIOIHCR"}, this, object);
    }

    public Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Set<Vector3ic>> CROIROHHOROCRCIORHHRHIOOICOCOC() {
        return this.IHROOICRORCICORCCOIHRCRHIOIHCR;
    }
}

