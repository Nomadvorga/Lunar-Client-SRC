/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.joml.Vector3f;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    final private Vector3f CROROCIIHOCROHCCRRCORRRRROCRRI;
    final private float HOHRIHRIOCRHCIIOIIIORCCRCCCHOH;
    final private boolean ICROHCOICOOCCRCRRRICIIHCHHHRCR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3f vector3f, float f) {
        this(vector3f, f, false);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3f vector3f, float f, boolean bl) {
        super();
        this.CROROCIIHOCROHCCRRCORRRRROCRRI = vector3f;
        this.HOHRIHRIOCRHCIIOIIIORCCRCCCHOH = f;
        this.ICROHCOICOOCCRCRRRICIIHCHHHRCR = bl;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rotation;scale;rootOnly", "CROROCIIHOCROHCCRRCORRRRROCRRI", "HOHRIHRIOCRHCIIOIIIORCCRCCCHOH", "ICROHCOICOOCCRCRRRICIIHCHHHRCR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rotation;scale;rootOnly", "CROROCIIHOCROHCCRRCORRRRROCRRI", "HOHRIHRIOCRHCIIOIIIORCCRCCCHOH", "ICROHCOICOOCCRCRRRICIIHCHHHRCR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "rotation;scale;rootOnly", "CROROCIIHOCROHCCRRCORRRRROCRRI", "HOHRIHRIOCRHCIIOIIIORCCRCCCHOH", "ICROHCOICOOCCRCRRRICIIHCHHHRCR"}, this, object);
    }

    public Vector3f ICROHICOIRIOCCHRRRRCIORIIICCCI() {
        return this.CROROCIIHOCROHCCRRCORRRRROCRRI;
    }

    public float RCHOOHRORIRHICORRHHCRIHORIHOCR() {
        return this.HOHRIHRIOCRHCIIOIIIORCCRCCCHOH;
    }

    public boolean ICCIHCOOHOIOHROHCHROCRCRHHIIIO() {
        return this.ICROHCOICOOCCRCRRRICIIHCHHHRCR;
    }
}

