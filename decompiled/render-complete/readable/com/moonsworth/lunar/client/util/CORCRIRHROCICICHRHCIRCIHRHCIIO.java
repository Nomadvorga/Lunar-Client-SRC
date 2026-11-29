/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class CORCRIRHROCICICHRHCIRCIHRHCIIO {
    public CORCRIRHROCICICHRHCIRCIHRHCIIO() {
        super();
    }

    public static String getTextWithoutFormattingCodes(String string) {
        int n;
        int n2;
        if (string == null) {
            return null;
        }
        int n3 = 0;
        int n4 = string.length() - 1;
        for (int i = 0; i < n4; ++i) {
            n2 = string.codePointAt(i);
            if (n2 != 167 || !((n = string.codePointAt(i + 1)) >= 48 && n <= 57 || n >= 65 && n <= 70 || n >= 97 && n <= 102 || n == 79 || n == 111 || n == 82) && n != 114) continue;
            ++n3;
            ++i;
        }
        if (n3 == 0) {
            return string;
        }
        int[] nArray = new int[string.length() - n3 * 2];
        n2 = string.length();
        n = 0;
        for (n4 = 0; n4 < n2; ++n4) {
            int n5;
            int n6 = string.codePointAt(n4);
            if (n6 == 167 && ((n5 = string.codePointAt(n4 + 1)) >= 48 && n5 <= 57 || n5 >= 65 && n5 <= 70 || n5 >= 97 && n5 <= 102 || n5 == 79 || n5 == 111 || n5 == 82 || n5 == 114)) {
                ++n4;
                continue;
            }
            nArray[n++] = n6;
        }
        return new String(nArray, 0, nArray.length);
    }
}

