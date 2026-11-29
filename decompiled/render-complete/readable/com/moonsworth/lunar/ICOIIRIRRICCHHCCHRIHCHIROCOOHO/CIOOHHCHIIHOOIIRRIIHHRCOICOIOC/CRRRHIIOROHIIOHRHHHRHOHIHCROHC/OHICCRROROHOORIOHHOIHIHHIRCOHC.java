/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    private OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
        final static public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCOOIHCIOCROROCORIIHRCCIOIHORH = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public String OICCHHCHRCIRHCIICHIIIHROCHRCOC(String string) {
            if (string == null) {
                return null;
            }
            String string2 = "_";
            StringBuilder stringBuilder = null;
            int n = 0;
            int n2 = -1;
            do {
                if ((n2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.indexIn(string, n2 + 1)) == -1) continue;
                if (n == 0) {
                    stringBuilder = new StringBuilder(string.length() + 4 * "_".length());
                    stringBuilder.append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.toLowerCase(string.substring(n, n2)));
                } else {
                    stringBuilder.append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.normalizeWord(string.substring(n, n2)));
                }
                n = n2 + "_".length();
            } while (n2 != -1);
            if (n == 0) {
                return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.toLowerCase(string);
            }
            stringBuilder.append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.normalizeWord(string.substring(n)));
            return stringBuilder.toString();
        }

        private static int indexIn(CharSequence charSequence, int n) {
            int n2 = charSequence.length();
            for (int i = n; i < n2; ++i) {
                if ('_' != charSequence.charAt(i)) continue;
                return i;
            }
            return -1;
        }

        private static String normalizeWord(String string) {
            int n = string.length();
            if (n == 0) {
                return string;
            }
            return new StringBuilder(n).append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(string.charAt(0))).append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.toLowerCase(string.substring(1))).toString();
        }

        private static String toLowerCase(String string) {
            int n = string.length();
            StringBuilder stringBuilder = new StringBuilder(n);
            for (int i = 0; i < n; ++i) {
                stringBuilder.append(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(string.charAt(i)));
            }
            return stringBuilder.toString();
        }

        private static char HRHHIHCRCCIORIOOIIHROOIIRHIOHH(char c) {
            return Character.isLowerCase(c) ? Character.toUpperCase(c) : c;
        }

        private static char ORRHOCCIOCCOHRHRRCRHRCROROCIOI(char c) {
            return Character.isUpperCase(c) ? Character.toLowerCase(c) : c;
        }

        static {
        }
    }
}

