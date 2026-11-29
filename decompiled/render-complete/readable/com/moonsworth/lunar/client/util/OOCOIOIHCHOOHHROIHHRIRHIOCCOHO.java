/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import lombok.Generated;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object object, Object object2) {
        int n = Array.getLength(object);
        if (n != Array.getLength(object2)) {
            return false;
        }
        if (object instanceof boolean[]) {
            boolean[] blArray = (boolean[])object;
            if (!(object2 instanceof boolean[])) {
                return false;
            }
            boolean[] blArray2 = (boolean[])object2;
            return Arrays.equals(blArray, blArray2);
        }
        if (object instanceof char[]) {
            char[] cArray = (char[])object;
            if (!(object2 instanceof char[])) {
                return false;
            }
            char[] cArray2 = (char[])object2;
            return Arrays.equals(cArray, cArray2);
        }
        if (n == 0) {
            return object.equals(object2);
        }
        for (int i = 0; i < n; ++i) {
            if (Objects.equals(Array.get(object, i), Array.get(object2, i))) continue;
            return false;
        }
        return true;
    }

    public static String RHOOCIRCIOICHIOOOCHOIHRRROIIOC(Object object) {
        StringBuilder stringBuilder = new StringBuilder("[");
        int n = Array.getLength(object);
        for (int i = 0; i < n; ++i) {
            stringBuilder.append(Array.get(object, i).toString());
            if (i == n - 1) continue;
            stringBuilder.append(", ");
        }
        return stringBuilder.append("]").toString();
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

