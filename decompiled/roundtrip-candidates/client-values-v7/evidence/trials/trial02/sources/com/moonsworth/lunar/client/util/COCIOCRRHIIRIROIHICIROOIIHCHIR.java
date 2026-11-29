/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR {
    public static final char[] OCOCICIRORHHRHOHOOHIIOIORHCOIC = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public static boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(char c) {
        return c != '\u00a7' && c >= ' ' && c != '\u007f';
    }

    public static String CCCIRHHCRIIRRORHCICOIOOIICCCCI(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (char c : string.toCharArray()) {
            if (COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(c)) {
                stringBuilder.append(c);
            }
        }
        return stringBuilder.toString();
    }

    static {
    }
}
