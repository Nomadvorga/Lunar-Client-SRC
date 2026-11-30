/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final Object[] IOIHHHHOIOHIRRIROCRHHIIRICICOC;

    @Override
    public int RHHRRHHRIHICIIIORIHORHIRIHIIIO() {
        return this.IOIHHHHOIOHIRRIROCRHHIIRICICOC.length - 1;
    }

    @Override
    public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object ... objectArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.IOIHHHHOIOHIRRIROCRHHIIRICICOC.length; ++i) {
            Object object = this.IOIHHHHOIOHIRRIROCRHHIIRICICOC[i];
            if (object instanceof Supplier) {
                Supplier supplier = (Supplier)object;
                stringBuilder.append(supplier.get().toString());
            } else {
                stringBuilder.append(object.toString());
            }
            if (i >= objectArray.length) continue;
            stringBuilder.append(objectArray[i].toString());
        }
        return stringBuilder.toString();
    }

    @Override
    @SafeVarargs
    public final <T> String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Function<T, String> function, T ... TArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.IOIHHHHOIOHIRRIROCRHHIIRICICOC.length; ++i) {
            Object object = this.IOIHHHHOIOHIRRIROCRHHIIRICICOC[i];
            if (object instanceof Supplier) {
                Supplier supplier = (Supplier)object;
                stringBuilder.append(supplier.get().toString());
            } else {
                stringBuilder.append(object.toString());
            }
            if (i >= TArray.length) continue;
            stringBuilder.append(function.apply(TArray[i]));
        }
        return stringBuilder.toString();
    }

    @Generated
    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object[] objectArray) {
        super();
        this.IOIHHHHOIOHIRRIROCRHHIIRICICOC = objectArray;
    }
}

