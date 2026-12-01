/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CHRCRHIHIIIHCRIHHOHHCCCHHHICOC {
    private static final Pattern IRCIHICRHHOCCRHHOIORHOICHHRHIR = Pattern.compile("^(?=[MDCLXVI])M*(C[MD]|D?C{0,3})(X[CL]|L?X{0,3})(I[XV]|V?I{0,3})$");
    public static final Pattern CCIHRCRIROCIHRROCIOORRIHOCCICI = Pattern.compile(" ((?=[MDCLXVI])M*(C[MD]|D?C{0,3})(X[CL]|L?X{0,3})(I[XV]|V?I{0,3}))\\w*");

    public CHRCRHIHIIIHCRIHHOHHCCCHHHICOC() {
        super();
    }

    public static String CIHIRIIIRROHCCHORHICHICCIHIICC(String string) {
        StringBuilder stringBuilder = new StringBuilder(string);
        int n = 0;
        Matcher matcher = CCIHRCRIROCIHRROCIOORRIHOCCICI.matcher(string);
        while (matcher.find()) {
            String string2 = matcher.group().trim();
            if (CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.IHCHCRCHOIHHOHIRCOIIHHIICCCCCH(string2)) {
            int n2 = matcher.start(1);
            int n3 = matcher.end(1);
            int n4 = CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.RIHROIIRRRRROHOHRORCHCCROOHOHI(string2);
            String string3 = String.valueOf(n4);
            int n5 = string2.length() - string3.length();
            stringBuilder.replace(n2 + n, n3 + n, string3);
            n -= n5;
            }
        }
        return stringBuilder.toString();
    }

    public static boolean IHCHCRCHOIHHOHIRCOIIHHIICCCCCH(String string) {
        return IRCIHICRHHOCCRHHOIORHOICHHRHIR.matcher(string).matches();
    }

    public static int RIHROIIRRRRROHOHRORCHCCROOHOHI(String string) {
        int n = 0;
        char[] cArray = string.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            char c = cArray[i];
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFromChar(c);
            if (i + 1 < cArray.length) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFromChar(cArray[i + 1]);
                int n2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.value - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value;
                if (n2 > 0) {
                    n += n2;
                    ++i;
                    continue;
                }
            }
            n += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value;
        }
        return n;
    }

    static {
    }

    private static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        I(1),
        V(5),
        X(10),
        L(50),
        C(100),
        D(500),
        M(1000);

        private final int value;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
            this.value = n2;
        }

        private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getFromChar(char c) {
            try {
                return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(Character.toString(c));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw new IllegalArgumentException("Expected valid Roman numeral, received " + c);
            }
        }

        static {
        }
    }
}
