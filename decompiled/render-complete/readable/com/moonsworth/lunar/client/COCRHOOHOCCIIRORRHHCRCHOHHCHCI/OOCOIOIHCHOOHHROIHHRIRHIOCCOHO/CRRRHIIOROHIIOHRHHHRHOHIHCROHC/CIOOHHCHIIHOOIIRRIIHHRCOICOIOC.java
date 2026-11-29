/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.webosr.javascript.FunctionBus;
import java.util.Objects;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends FunctionBus {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    protected Object stringToObject(String string, Class<?> clazz) {
        if (Objects.equals(string, "null") || Objects.equals(string, "undefined")) {
            return null;
        }
        try {
            return super.stringToObject(string, clazz);
        }
        catch (Exception exception) {
            return COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string, clazz);
        }
    }

    @Override
    protected String objectToString(Object object, Class<?> clazz) {
        try {
            return super.objectToString(object, clazz);
        }
        catch (Exception exception) {
            return COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJson(object);
        }
    }
}

