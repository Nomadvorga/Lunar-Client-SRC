/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.NotNull;

public final class COOCOOOHIOOOOCHRIRIRORHOHIOCHR<T>
extends Record
implements Comparable<COOCOOOHIOOOOCHRIRIRORHOHIOCHR<T>> {
    private final T RHHCHCHIICOCOHRHOIRRCCHIIHOIIO;
    private final float CIOHCCCOHCICOOCRIIRRHHOIOOIOCO;

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(T t2, float f) {
        super();
        this.RHHCHCHIICOCOHRHOIRRCCHIIHOIIO = t2;
        this.CIOHCCCOHCICOOCRIIRRHHOIOOIOCO = f;
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull COOCOOOHIOOOOCHRIRIRORHOHIOCHR<T> cOOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
        return Float.compare(this.CIOHCCCOHCICOOCRIIRRHHOIOOIOCO, cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOHCCCOHCICOOCRIIRRHHOIOOIOCO);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{COOCOOOHIOOOOCHRIRIRORHOHIOCHR.class, "object;value", "RHHCHCHIICOCOHRHOIRRCCHIIHOIIO", "CIOHCCCOHCICOOCRIIRRHHOIOOIOCO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{COOCOOOHIOOOOCHRIRIRORHOHIOCHR.class, "object;value", "RHHCHCHIICOCOHRHOIRRCCHIIHOIIO", "CIOHCCCOHCICOOCRIIRRHHOIOOIOCO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{COOCOOOHIOOOOCHRIRIRORHOHIOCHR.class, "object;value", "RHHCHCHIICOCOHRHOIRRCCHIIHOIIO", "CIOHCCCOHCICOOCRIIRRHHOIOOIOCO"}, this, object);
    }

    public T CRIOHHROHIOIIIIRHIIRRCCRCICIOC() {
        return this.RHHCHCHIICOCOHRHOIRRCCHIIHOIIO;
    }

    public float value() {
        return this.CIOHCCCOHCICOOCRIIRRHHOIOOIOCO;
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((COOCOOOHIOOOOCHRIRIRORHOHIOCHR)object);
    }
}

