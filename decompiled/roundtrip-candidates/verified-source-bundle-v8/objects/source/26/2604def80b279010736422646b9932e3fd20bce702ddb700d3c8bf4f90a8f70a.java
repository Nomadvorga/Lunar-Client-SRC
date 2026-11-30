/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    private final ByteBuffer IHHIHRRCRRRHHIIROICICHIORRHIRR;
    private final int HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO;
    private final int HRCRHRCIOCOROICROORRIHCHCCIRRO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, int n, int n2) {
        super();
        this.IHHIHRRCRRRHHIIROICICHIORRHIRR = byteBuffer;
        this.HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO = n;
        this.HRCRHRCIOCOROICROORRIHCHCCIRRO = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "buffer;width;height", "IHHIHRRCRRRHHIIROICICHIORRHIRR", "HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO", "HRCRHRCIOCOROICROORRIHCHCCIRRO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "buffer;width;height", "IHHIHRRCRRRHHIIROICICHIORRHIRR", "HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO", "HRCRHRCIOCOROICROORRIHCHCCIRRO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "buffer;width;height", "IHHIHRRCRRRHHIIROICICHIORRHIRR", "HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO", "HRCRHRCIOCOROICROORRIHCHCCIRRO"}, this, object);
    }

    public ByteBuffer buffer() {
        return this.IHHIHRRCRRRHHIIROICICHIORRHIRR;
    }

    public int IHICCIOHICICOHCCRIOIIRCHIROICR() {
        return this.HHCOOOCHRHRCOIHCCIOCOCHIIOCIHO;
    }

    public int HRIORROCHCICHCHCIRHRIRHCCCCOII() {
        return this.HRCRHRCIOCOROICROORRIHCHCCIRRO;
    }
}

