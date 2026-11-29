/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    @Deprecated
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, boolean bl) {
        String string = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.getName();
        String string2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, bl);
        if (string2 == null) {
            string2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, bl);
        }
        return string2;
    }

    @Deprecated
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, boolean bl) {
        if (string.startsWith("get")) {
            if ("getCallbacks".equals(string) ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) : "getMetaClass".equals(string) && ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHRORIOICHORHHHCRCIIRRHCCCOIR(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR)) {
                return null;
            }
            return bl ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHOROIOROHOCRHCRCCCHORRCIORIRI(string, 3) : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIOHIIRHHRHHCRORHHIIIICCRRICC(string, 3);
        }
        return null;
    }

    @Deprecated
    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, boolean bl) {
        Class<?> clazz;
        if (string.startsWith("is") && ((clazz = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.getRawType()) == Boolean.class || clazz == Boolean.TYPE)) {
            return bl ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHOROIOROHOCRHCRCCCHORRCIORIRI(string, 2) : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIOHIIRHHRHHCRORHHIIIICCRRICC(string, 2);
        }
        return null;
    }

    @Deprecated
    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, boolean bl) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, "set", bl);
    }

    @Deprecated
    public static String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, boolean bl) {
        String string2 = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.getName();
        if (string2.startsWith(string)) {
            return bl ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHOROIOROHOCRHCRCCCHORRCIORIRI(string2, string.length()) : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIOHIIRHHRHHCRORHHIIIICCRRICC(string2, string.length());
        }
        return null;
    }

    public static Object CCHCCRIHHCROOCROOIHHOOORCOOHIO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        Class<?> clazz = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR();
        Class<?> clazz2 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(clazz);
        if (clazz2 != null) {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.defaultValue(clazz2);
        }
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IIHOIOIICHHICIRRIRCHRRRCHORORI() || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.RRHIORHHHCRHOROCHIIOHIOOHOIOIR()) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NON_EMPTY;
        }
        if (clazz == String.class) {
            return "";
        }
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HHICRHICCCHHHHCHIRORCOHIOIOOOH(Date.class)) {
            return new Date(0L);
        }
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HHICRHICCCHHHHCHIRORCOHIOIOOOH(Calendar.class)) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }
        return null;
    }

    protected static boolean HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        Class<?> clazz;
        String string;
        Class<?> clazz2 = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.getRawType();
        if (clazz2.isArray() && (string = (clazz = clazz2.getComponentType()).getName()).contains(".cglib")) {
            return string.startsWith("net.sf.cglib") || string.startsWith("org.hibernate.repackage.cglib") || string.startsWith("org.springframework.cglib");
        }
        return false;
    }

    protected static boolean ROHRORIOICHORHHHCRCIIRRHCCCOIR(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        return oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.getRawType().getName().startsWith("groovy.lang");
    }

    protected static String HRIOHIIRHHRHHCRORHHIIIICCRRICC(String string, int n) {
        char c;
        int n2 = string.length();
        if (n2 == n) {
            return null;
        }
        char c2 = string.charAt(n);
        if (c2 == (c = Character.toLowerCase(c2))) {
            return string.substring(n);
        }
        StringBuilder stringBuilder = new StringBuilder(n2 - n);
        stringBuilder.append(c);
        for (int i = n + 1; i < n2; ++i) {
            c2 = string.charAt(i);
            if (c2 == (c = Character.toLowerCase(c2))) {
                stringBuilder.append(string, i, n2);
                break;
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    public static String HHOROIOROHOCRHCRCCCHORRCIORIRI(String string, int n) {
        char c;
        int n2 = string.length();
        if (n2 == n) {
            return null;
        }
        char c2 = string.charAt(n);
        if (c2 == (c = Character.toLowerCase(c2))) {
            return string.substring(n);
        }
        if (n + 1 < n2 && Character.isUpperCase(string.charAt(n + 1))) {
            return string.substring(n);
        }
        StringBuilder stringBuilder = new StringBuilder(n2 - n);
        stringBuilder.append(c);
        stringBuilder.append(string, n + 1, n2);
        return stringBuilder.toString();
    }

    public static String RRIRRIHICRHRRHORRCIRIRRCRHHROR(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        String string;
        String string2;
        String string3 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR().getName();
        if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ORCIHIRRIHRCRHOOCIORIIIIIICCHI(string3)) {
            if (string3.indexOf(46, 10) >= 0) {
                return null;
            }
            string2 = "Java 8 date/time";
            string = "com.moonsworth.lunar.lib.jackson.datatype:jackson-datatype-jsr310";
        } else if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CCRRROIROCHOHCCCHCIIICHRICCCRC(string3)) {
            string2 = "Joda date/time";
            string = "com.moonsworth.lunar.lib.jackson.datatype:jackson-datatype-joda";
        } else {
            return null;
        }
        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", string2, CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHIROCICOCCHRIIOHHIIIOIHIRRHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH), string);
    }

    public static boolean HCHOROIRRCCORHROCICIRIIROCHCHR(Class<?> clazz) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ORCIHIRRIHRCRHOOCIORIIIIIICCHI(clazz.getName());
    }

    private static boolean ORCIHIRRIHRCRHOOCIORIIIIIICCHI(String string) {
        return string.startsWith("java.time.");
    }

    public static boolean CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(Class<?> clazz) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CCRRROIROCHOHCCCHCIIICHRICCCRC(clazz.getName());
    }

    private static boolean CCRRROIROCHOHCCCHCIIICHRICCCRC(String string) {
        return string.startsWith("org.joda.time.");
    }
}

