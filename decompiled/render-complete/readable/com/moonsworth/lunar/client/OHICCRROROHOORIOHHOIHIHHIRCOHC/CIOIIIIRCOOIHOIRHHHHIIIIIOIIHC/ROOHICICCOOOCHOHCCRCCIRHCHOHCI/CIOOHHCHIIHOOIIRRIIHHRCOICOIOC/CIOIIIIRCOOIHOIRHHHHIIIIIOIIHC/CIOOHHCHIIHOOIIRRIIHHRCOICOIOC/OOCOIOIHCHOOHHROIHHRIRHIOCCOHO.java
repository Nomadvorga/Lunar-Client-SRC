/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    final private String ICRHCIRCRHORRCHIIORHOROCRHICOC;
    final private String RICIHIOOICROCCROROHICRROIHOCOI;
    final private UUID ICORCHCIHHIOOOCIHRROHOOCOHIRCO;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2) {
        this(string, string2, null);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, UUID uUID) {
        super();
        this.ICRHCIRCRHORRCHIIORHOROCRHICOC = string;
        this.RICIHIOOICROCCROROHICRROIHOCOI = string2;
        this.ICORCHCIHHIOOOCIHRROHOOCOHIRCO = uUID;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;name;head", "ICRHCIRCRHORRCHIIORHOROCRHICOC", "RICIHIOOICROCCROROHICRROIHOCOI", "ICORCHCIHHIOOOCIHRROHOOCOHIRCO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;name;head", "ICRHCIRCRHORRCHIIORHOROCRHICOC", "RICIHIOOICROCCROROHICRROIHOCOI", "ICORCHCIHHIOOOCIHRROHOOCOHIRCO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;name;head", "ICRHCIRCRHORRCHIIORHOROCRHICOC", "RICIHIOOICROCCROROHICRROIHOCOI", "ICORCHCIHHIOOOCIHRROHOOCOHIRCO"}, this, object);
    }

    public String type() {
        return this.ICRHCIRCRHORRCHIIORHOROCRHICOC;
    }

    public String name() {
        return this.RICIHIOOICROCCROROHICRROIHOCOI;
    }

    public UUID HORHOCORRCCRCRHCCOOHHCCHHIRRRO() {
        return this.ICORCHCIHHIOOOCIHRROHOOCOHIRCO;
    }
}

