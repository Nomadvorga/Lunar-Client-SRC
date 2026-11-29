/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    final private Object2IntOpenHashMap<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OCHORIOICCOHHOHORCCCRCOHIRHCHR;
    final private Object2IntOpenHashMap<String> ICOIOOIOCORHOCCRCOHICIORCIHCHC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object2IntOpenHashMap<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> object2IntOpenHashMap, Object2IntOpenHashMap<String> object2IntOpenHashMap2) {
        super();
        this.OCHORIOICCOHHOHORCCCRCOHIRHCHR = object2IntOpenHashMap;
        this.ICOIOOIOCORHOCCRCOHICIORCIHCHC = object2IntOpenHashMap2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "skills;pets", "OCHORIOICCOHHOHORCCCRCOHIRHCHR", "ICOIOOIOCORHOCCRCOHICIORCIHCHC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "skills;pets", "OCHORIOICCOHHOHORCCCRCOHIRHCHR", "ICOIOOIOCORHOCCRCOHICIORCIHCHC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "skills;pets", "OCHORIOICCOHHOHORCCCRCOHIRHCHR", "ICOIOOIOCORHOCCRCOHICIORCIHCHC"}, this, object);
    }

    public Object2IntOpenHashMap<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RHHRRIOHCOCOICOCCCIOCHHHIIOOOR() {
        return this.OCHORIOICCOHHOHORCCCRCOHIRHCHR;
    }

    public Object2IntOpenHashMap<String> RICOCHHRCOHIOHCRRHCCIRRCIROIIR() {
        return this.ICOIOOIOCORHOCCRCOHICIORCIHCHC;
    }
}

