/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class CORCRIRHROCICICHRHCIRCIHRHCIIO {
    public CORCRIRHROCICICHRHCIRCIHRHCIIO() {
        super();
    }

    public static String getTextWithoutFormattingCodes(String string) {
        if (string == null) {
            return null;
        }
        int count = 0;
        for (int i = 0, end = string.length() - 1; i < end; ++i) {
            int point = string.codePointAt(i);
            if (point == 167) {
                int format = string.codePointAt(i + 1);
                if (format >= 48 && format <= 57 || format >= 65 && format <= 70 || format >= 97 && format <= 102 || format == 79 || format == 111 || format == 82 || format == 114) {
                    ++count;
                    ++i;
                }
            }
        }
        if (count == 0) {
            return string;
        }
        int[] points = new int[string.length() - count * 2];
        for (int i = 0, end = string.length(), output = 0; i < end; ++i) {
            int point = string.codePointAt(i);
            if (point == 167) {
                int format = string.codePointAt(i + 1);
                if (format >= 48 && format <= 57 || format >= 65 && format <= 70 || format >= 97 && format <= 102 || format == 79 || format == 111 || format == 82 || format == 114) {
                    ++i;
                    continue;
                }
            }
            points[output++] = point;
        }
        return new String(points, 0, points.length);
    }
}
