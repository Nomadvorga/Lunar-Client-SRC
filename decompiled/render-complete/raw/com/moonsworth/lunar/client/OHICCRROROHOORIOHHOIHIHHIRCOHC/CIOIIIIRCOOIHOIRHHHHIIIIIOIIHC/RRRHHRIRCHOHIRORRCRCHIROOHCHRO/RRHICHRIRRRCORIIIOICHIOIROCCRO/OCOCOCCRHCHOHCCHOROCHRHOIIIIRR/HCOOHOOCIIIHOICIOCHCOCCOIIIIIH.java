/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import toxi.geom.Vec2D;

public final class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
extends Record {
    private final Vec2D OOCOHOIOOHOHORCRCOOCROCIIOHHCC;
    private final float CCOORRCHRIROHRRHOCOHCHROHHROCC;
    private final long CICOOOHICIICOCORIRORHCHIIRORRH;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Vec2D vec2D, float f, long l) {
        super();
        this.OOCOHOIOOHOHORCRCOOCROCIIOHHCC = vec2D;
        this.CCOORRCHRIROHRRHOCOHCHROHHROCC = f;
        this.CICOOOHICIICOCORIRORHCHIIRORRH = l;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, "point;worldY;creation", "OOCOHOIOOHOHORCRCOOCROCIIOHHCC", "CCOORRCHRIROHRRHOCOHCHROHHROCC", "CICOOOHICIICOCORIRORHCHIIRORRH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, "point;worldY;creation", "OOCOHOIOOHOHORCRCOOCROCIIOHHCC", "CCOORRCHRIROHRRHOCOHCHROHHROCC", "CICOOOHICIICOCORIRORHCHIIRORRH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, "point;worldY;creation", "OOCOHOIOOHOHORCRCOOCROCIIOHHCC", "CCOORRCHRIROHRRHOCOHCHROHHROCC", "CICOOOHICIICOCORIRORHCHIIRORRH"}, this, object);
    }

    public Vec2D RRCCHCCIICORICIICCOHICIHHCCOCC() {
        return this.OOCOHOIOOHOHORCRCOOCROCIIOHHCC;
    }

    public float ROHCIOIOOOHRICHIOOIROCHHCIHIRO() {
        return this.CCOORRCHRIROHRRHOCOHCHROHHROCC;
    }

    public long IOHIHRICRIHCOHIRRRORICHHOOHCCH() {
        return this.CICOOOHICIICOCORIRORHCHIIRORRH;
    }
}

