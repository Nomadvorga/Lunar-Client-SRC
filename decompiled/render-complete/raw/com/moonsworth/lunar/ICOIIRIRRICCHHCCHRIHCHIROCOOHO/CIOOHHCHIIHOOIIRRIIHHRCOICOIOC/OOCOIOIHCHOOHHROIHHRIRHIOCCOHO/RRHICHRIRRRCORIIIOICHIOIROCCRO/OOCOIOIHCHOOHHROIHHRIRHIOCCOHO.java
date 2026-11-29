/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>
implements Comparable<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>> {
    protected final Type IHRHHIHHCOOOOOOIOHHICRCOIRRHRR;

    protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        Type type = this.getClass().getGenericSuperclass();
        if (type instanceof Class) {
            throw new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
        }
        this.IHRHHIHHCOOOOOOIOHHICRCOIRRHRR = ((ParameterizedType)type).getActualTypeArguments()[0];
    }

    public Type getType() {
        return this.IHRHHIHHCOOOOOOIOHHICRCOIRRHRR;
    }

    public int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return 0;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object);
    }
}

