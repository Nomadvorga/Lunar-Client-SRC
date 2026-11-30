/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class HHHIHHHCCHIORIOORIHOICHOORCOOR
extends Record {
    private final int IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR;
    private final float IRIOOROCHHHCHRHROROICOCHCHCIOO;

    public HHHIHHHCCHIORIOORIHOICHOORCOOR(int n, float f) {
        super();
        this.IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR = n;
        this.IRIOOROCHHHCHRHROROICOCHCHCIOO = f;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HHHIHHHCCHIORIOORIHOICHOORCOOR.class, "hunger;saturation", "IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR", "IRIOOROCHHHCHRHROROICOCHCHCIOO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HHHIHHHCCHIORIOORIHOICHOORCOOR.class, "hunger;saturation", "IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR", "IRIOOROCHHHCHRHROROICOCHCHCIOO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HHHIHHHCCHIORIOORIHOICHOORCOOR.class, "hunger;saturation", "IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR", "IRIOOROCHHHCHRHROROICOCHCHCIOO"}, this, object);
    }

    public int HIIIIIICIRHOROIHCOIRIOIORCIOOH() {
        return this.IHHRIHHOHHCRCIRRHOOOHRCIHHRCIR;
    }

    public float HICHIOOIOHCOOCRIOICCHCOOIOOCHH() {
        return this.IRIOOROCHHHCHRHROROICOCHCHCIOO;
    }
}

