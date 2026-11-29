/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import java.util.Base64;
import java.util.Objects;
import java.util.Set;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static final public int OHORRCCHOIICCOOOCIICCRIRIOROCR = 37;
    static public String OCORRORCCHHCHRIRHCORCROIRCIROH = "LCCH-9-ECBAgPAfAgQIEAA";
    static public String ICHCCIHRRRICCCRIHCHIIRICHCIOOI = "LCCH-9-EKxJgvAfgiRrEAA";
    static public String ICHCOOCRHORICIRRIROCCRRRCOHHCC = "LCCH-8-AAAAABA4bMY";
    static public String CCHHOOIHHIIRORIROOIIOHHRRRRIHI = "LCCH-5-7v/vAA";
    static public String CROCOIRCCRIHROROHIHIOCRCRIHRHC = "LCCH-7-HFEwGRRxAA";
    static public String ROOOCCOIHIHCOROHIRIOIIRCOOIHHC = "LCCH-5-P9b4AQ";
    static public String ROROCHRRIHICCRRCOCCCORICOIOIHI = "LCCH-7-HETyn0RwAA";
    static public String RRCCRROCIICRHCOCCCRIIHROHOOIRC = "LCCH-7-HERwHERwAA";
    static public String RIHOOROCORCCORRIIHOROHOIHRCORI = "LCCH-9-EKxJAnAdgCRrEAA";
    static public String CROIOOOIIIHIHICCRORHCHIRRCIOHC = "LCCH-9-EKxJAnAcgCRrEAA";
    static public String HHHOHOOHRRHRIOICCHOHCCHHHRHIHC = "LCCH-9-AADgIHKdCA4AAAA";
    static public String RCRCOHOHRROORIOOCOCCRICRHCOIIH = "LCCH-7-47uP47uPAQ";
    static public String IIICIIOIRRRIHHRCOOHRROORIHRIHO = "LCCH-7-47sNYLuPAQ";
    static public String CIICCHHCHOROCRCRCCIROHCRRCCHRI = "LCCH-7-CI5tbOMgAA";
    static public String[] HRRRRHRRIHHOIRHCHIIRHORHHOCHIR = new String[]{OCORRORCCHHCHRIRHCORCROIRCIROH, ICHCCIHRRRICCCRIHCHIIRICHCIOOI, ICHCOOCRHORICIRRIROCCRRRCOHHCC, CCHHOOIHHIIRORIROOIIOHHRRRRIHI, CROCOIRCCRIHROROHIHIOCRCRIHRHC, ROOOCCOIHIHCOROHIRIOIIRCOOIHHC, ROROCHRRIHICCRRCOCCCORICOIOIHI, RRCCRROCIICRHCOCCCRIIHROHOOIRC, RIHOOROCORCCORRIIHOROHOIHRCORI, CROIOOOIIIHIHICCRORHCHIRRCIOHC, HHHOHOOHRRHRIOICCHOHCCHHHRHIHC, RCRCOHOHRROORIOOCOCCRICRHCOIIH, IIICIIOIRRRIHHRCOOHRROORIHRIHO, CIICCHHCHOROCRCRCCIROHCRRCCHRI};
    static public Set<boolean[]> OHOHIOCCCHCOOICIIHRIRROHCIHCCH = Set.of(Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-5-vXx6AQ")), Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-7-+UTij0Q+AQ")), Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-5-l/7SAQ")), Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-7-TyTyn0jkAQ")), Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-7-Ar3Ch3qBAA")), Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO("LCCH-9-9u3b8O8ftm/fAAA")));

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean[] blArray) {
        block0: for (boolean[] blArray2 : OHOHIOCCCHCOOICIIHRIRROHCIHCCH) {
            int n = 3;
            for (int i = 0; i < blArray.length; ++i) {
                if (blArray2[i] != blArray[i] && n-- <= 0) continue block0;
            }
            return true;
        }
        return false;
    }

    public static boolean[] OIOOORRIHHRHOOIICHOCHIROCCCIRO(String string) {
        String[] stringArray = string.trim().split("-");
        if (stringArray.length != 3) {
            return null;
        }
        if (!stringArray[0].equals("LCCH")) {
            return null;
        }
        try {
            int n = Integer.parseInt(stringArray[1]);
            boolean[] blArray = new boolean[1369];
            byte[] byArray = Base64.getDecoder().decode(stringArray[2]);
            int n2 = (int)Math.floor((float)(37 - n) / 2.0f);
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    int n3 = i + n2 + (j + n2) * 37;
                    if (n3 < 0 || n3 >= 1369) continue;
                    int n4 = (i + j * n) / 8;
                    int n5 = 1 << (i + j * n) % 8;
                    blArray[n3] = (byArray[n4] & n5) != 0;
                }
            }
            return blArray;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean[] blArray) {
        int n = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(blArray);
        int n2 = (int)Math.floor((float)(37 - n) / 2.0f);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LCCH-").append(n).append("-");
        byte[] byArray = new byte[(int)Math.ceil((float)(n * n) / 8.0f)];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int n3 = j + n2 + (i + n2) * 37;
                if (n3 < 0 || n3 >= 1369 || !blArray[n3]) continue;
                int n4 = (j + i * n) / 8;
                int n5 = 1 << (j + i * n) % 8;
                int n6 = n4;
                byArray[n6] = (byte)(byArray[n6] | (byte)n5);
            }
        }
        stringBuilder.append(new String(Base64.getEncoder().withoutPadding().encode(byArray)));
        return stringBuilder.toString();
    }

    private static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(boolean[] blArray) {
        int n = (int)Math.floor(Math.sqrt(blArray.length));
        int n2 = 1;
        for (int i = 0; i < blArray.length; ++i) {
            if (!blArray[i]) continue;
            int n3 = i % n;
            int n4 = i / n;
            n2 = Math.max(n2, OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC(n3, n));
            n2 = Math.max(n2, OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC(n4, n));
        }
        return n2;
    }

    private static int CRHICOOOCRHRIIHHOHHCRHICHIHROC(int n, int n2) {
        int n3 = n - n2 / 2;
        if (n3 <= 0) {
            return -n3 * 2 + 1;
        }
        return n3 * 2;
    }

    static {
    }
}

