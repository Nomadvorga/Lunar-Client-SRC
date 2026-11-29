/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.function.Function;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private String[] OCIIROORHIIOOHIIHCRIOIROIHHIIO;

    @Override
    public int RHHRRHHRIHICIIIORIHORHIRIHIIIO() {
        return this.OCIIROORHIIOOHIIHCRIOIROIHHIIO.length - 1;
    }

    @Override
    public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object ... objectArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.OCIIROORHIIOOHIIHCRIOIROIHHIIO.length; ++i) {
            stringBuilder.append(this.OCIIROORHIIOOHIIHCRIOIROIHHIIO[i]);
            if (i >= objectArray.length) continue;
            stringBuilder.append(objectArray[i].toString());
        }
        return stringBuilder.toString();
    }

    @Override
    @SafeVarargs
    public final <T> String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Function<T, String> function, T ... TArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.OCIIROORHIIOOHIIHCRIOIROIHHIIO.length; ++i) {
            stringBuilder.append(this.OCIIROORHIIOOHIIHCRIOIROIHHIIO[i]);
            if (i >= TArray.length) continue;
            stringBuilder.append(function.apply(TArray[i]));
        }
        return stringBuilder.toString();
    }

    @Generated
    CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String[] stringArray) {
        super();
        this.OCIIROORHIIOOHIIHCRIOIROIHHIIO = stringArray;
    }
}

