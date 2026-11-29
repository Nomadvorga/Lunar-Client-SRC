/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class RRHICHRIRRRCORIIIOICHIOIROCCRO
implements Serializable {
    private final static long RIHCHCCROIRCIRHCOCORRICICCOCCR = 1L;
    private final static RRHICHRIRRRCORIIIOICHIOIROCCRO OOHHIHOICOOROHHHRCRIIHOCHCCHOR = new RRHICHRIRRRCORIIIOICHIOIROCCRO(1, 0, new Object[4]);
    private final int OCHRCROIHHROOIIOORORCOCHCOCOOR;
    private final int RCIICHHRHRHCCOORCCORRICOIHCIRH;
    private final Object[] ORIOOIIHCHCOHIHCCOIORRCORHOIOO;

    private RRHICHRIRRRCORIIIOICHIOIROCCRO(int n, int n2, Object[] objectArray) {
        super();
        this.OCHRCROIHHROOIIOORORCOCHCOCOOR = n;
        this.RCIICHHRHRHCCOORCCORRICOIHCIRH = n2;
        this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO = objectArray;
    }

    public static <T> RRHICHRIRRRCORIIIOICHIOIROCCRO HRRIRIIHRHHHCHCRIHCRROCOOCOICI(Map<String, T> map) {
        if (map.isEmpty()) {
            return OOHHIHOICOOROHHHRCRIIHOCHCCHOR;
        }
        int n = RRHICHRIRRRCORIIIOICHIOIROCCRO.ORCCRCHOOROHIIRIRCRHRHIIHRHRRH(map.size());
        int n2 = n - 1;
        int n3 = (n + (n >> 1)) * 2;
        Object[] objectArray = new Object[n3];
        int n4 = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String string = entry.getKey();
            if (string == null) continue;
            int n5 = string.hashCode() & n2;
            int n6 = n5 + n5;
            if (objectArray[n6] != null && objectArray[n6 = n + (n5 >> 1) << 1] != null) {
                n6 = (n + (n >> 1) << 1) + n4;
                n4 += 2;
                if (n6 >= objectArray.length) {
                    objectArray = Arrays.copyOf(objectArray, objectArray.length + 4);
                }
            }
            objectArray[n6] = string;
            objectArray[n6 + 1] = entry.getValue();
        }
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO(n2, n4, objectArray);
    }

    private static final int ORCCRCHOOROHIIRIRCRHRHIIHRHRRH(int n) {
        int n2;
        if (n <= 5) {
            return 8;
        }
        if (n <= 12) {
            return 16;
        }
        int n3 = n + (n >> 2);
        for (n2 = 32; n2 < n3; n2 += n2) {
        }
        return n2;
    }

    public Object OORCROIHCOHOIHIRORCCRHHRIIRCCR(String string) {
        int n = string.hashCode() & this.OCHRCROIHHROOIIOORORCOCHCOCOOR;
        int n2 = n << 1;
        Object object = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n2];
        if (object == string || string.equals(object)) {
            return this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n2 + 1];
        }
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, n, object);
    }

    private final Object CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, int n, Object object) {
        if (object == null) {
            return null;
        }
        int n2 = this.OCHRCROIHHROOIIOORORCOCHCOCOOR + 1;
        int n3 = n2 + (n >> 1) << 1;
        object = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n3];
        if (string.equals(object)) {
            return this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n3 + 1];
        }
        if (object != null) {
            int n4;
            int n5 = n4 + this.RCIICHHRHRHCCOORCCORRICOIHCIRH;
            for (n4 = n2 + (n2 >> 1) << 1; n4 < n5; n4 += 2) {
                object = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n4];
                if (object != string && !string.equals(object)) continue;
                return this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[n4 + 1];
            }
        }
        return null;
    }

    public Object ICORHOCRRHRCRCIOROHIHHOHHOOOOR(String string) {
        int n = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO.length;
        for (int i = 0; i < n; i += 2) {
            String string2;
            Object object = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[i];
            if (object == null || !(string2 = (String)object).equalsIgnoreCase(string)) continue;
            return this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[i + 1];
        }
        return null;
    }

    public List<String> CRRIHORHIIROCCHIRCOIRCCRCOIORI() {
        int n = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO.length;
        ArrayList<String> arrayList = new ArrayList<String>(n >> 2);
        for (int i = 0; i < n; i += 2) {
            Object object = this.ORIOOIIHCHCOHIHCCOIORRCORHOIOO[i];
            if (object == null) continue;
            arrayList.add((String)object);
        }
        return arrayList;
    }

    static {
    }
}

