/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Collection;
import java.util.Iterator;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String[] stringArray, String string) {
        for (String string2 : stringArray) {
            if (string == null && string2 == null) {
                return true;
            }
            if (string != null && string.equalsIgnoreCase(string2)) {
                return true;
            }
        }
        return false;
    }

    public static String join(String[] stringArray, String string) {
        int n = stringArray.length;
        if (n == 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(stringArray[0]);
        for (int i = 1; i < n; ++i) {
            stringBuilder.append(string).append(stringArray[i]);
        }
        return stringBuilder.toString();
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Collection<String> collection, String string) {
        Iterator<String> iterator = collection.iterator();
        StringBuilder stringBuilder = new StringBuilder();
        if (iterator.hasNext()) {
            stringBuilder.append(iterator.next());
        }
        while (iterator.hasNext()) {
            stringBuilder.append(string).append(iterator.next());
        }
        return stringBuilder.toString();
    }
}

