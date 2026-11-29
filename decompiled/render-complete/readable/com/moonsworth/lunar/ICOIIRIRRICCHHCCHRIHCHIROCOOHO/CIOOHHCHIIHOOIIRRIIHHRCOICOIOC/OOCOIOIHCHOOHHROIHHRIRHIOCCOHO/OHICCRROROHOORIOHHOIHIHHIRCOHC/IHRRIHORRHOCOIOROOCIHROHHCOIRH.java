/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.regex.Pattern;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH {
    private final static Pattern ROHICRIHIRHRIOCRCIORICORROCCCO = Pattern.compile("[-_./;:]");

    protected IHRRIHORRHOCOIOROOCIHROHHCOIRH() {
        super();
    }

    @Deprecated
    public CICIOCIOOCROCIORCRHOHHRRIOOHHI version() {
        return CICIOCIOOCROCIORCRHOHHRRIOOHHI.IIRCRROIOOIOIOHHCCOOOIROIRRHOO();
    }

    public static CICIOCIOOCROCIORCRHOHHRRIOOHHI CHROIIOOOOICOOOROICIRHHOOORHHR(Class<?> clazz) {
        CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI = null;
        try {
            String string = clazz.getPackage().getName() + ".PackageVersion";
            Class<?> clazz2 = Class.forName(string, true, clazz.getClassLoader());
            try {
                cICIOCIOOCROCIORCRHOHHRRIOOHHI = ((COCICIOHOOIIHHHIRCHORHIIHOHRIR)clazz2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0])).version();
            }
            catch (Exception exception) {
                throw new IllegalArgumentException("Failed to get Versioned out of " + clazz2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return cICIOCIOOCROCIORCRHOHHRRIOOHHI == null ? CICIOCIOOCROCIORCRHOHHRRIOOHHI.IIRCRROIOOIOIOHHCCOOOIROIRRHOO() : cICIOCIOOCROCIORCRHOHHRRIOOHHI;
    }

    @Deprecated
    public static CICIOCIOOCROCIORCRHOHHRRIOOHHI IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(Class<?> clazz) {
        return IHRRIHORRHOCOIOROOCIHROHHCOIRH.CHROIIOOOOICOOOROICIRHHOOORHHR(clazz);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Deprecated
    public static CICIOCIOOCROCIORCRHOHHRRIOOHHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassLoader classLoader, String string, String string2) {
        InputStream inputStream = classLoader.getResourceAsStream("META-INF/maven/" + string.replaceAll("\\.", "/") + "/" + string2 + "/pom.properties");
        if (inputStream != null) {
            try {
                Properties properties = new Properties();
                properties.load(inputStream);
                String string3 = properties.getProperty("version");
                String string4 = properties.getProperty("artifactId");
                String string5 = properties.getProperty("groupId");
                CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI = IHRRIHORRHOCOIOROOCIHROHHCOIRH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(string3, string5, string4);
                return cICIOCIOOCROCIORCRHOHHRRIOOHHI;
            }
            catch (IOException iOException) {
            }
            finally {
                IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(inputStream);
            }
        }
        return CICIOCIOOCROCIORCRHOHHRRIOOHHI.IIRCRROIOOIOIOHHCCOOOIROIRRHOO();
    }

    public static CICIOCIOOCROCIORCRHOHHRRIOOHHI OCOIRIOIHHHOOIRICRIOCRORIIOROI(String string, String string2, String string3) {
        if (string != null && (string = string.trim()).length() > 0) {
            String[] stringArray = ROHICRIHIRHRIOCRCIORICORROCCCO.split(string);
            return new CICIOCIOOCROCIORCRHOHHRRIOOHHI(IHRRIHORRHOCOIOROOCIHROHHCOIRH.IOOHOHOORIHHCICOHHHCCHIOORICRH(stringArray[0]), stringArray.length > 1 ? IHRRIHORRHOCOIOROOCIHROHHCOIRH.IOOHOHOORIHHCICOHHHCCHIOORICRH(stringArray[1]) : 0, stringArray.length > 2 ? IHRRIHORRHOCOIOROOCIHROHHCOIRH.IOOHOHOORIHHCICOHHHCCHIOORICRH(stringArray[2]) : 0, stringArray.length > 3 ? stringArray[3] : null, string2, string3);
        }
        return CICIOCIOOCROCIORCRHOHHRRIOOHHI.IIRCRROIOOIOIOHHCCOOOIROIRRHOO();
    }

    protected static int IOOHOHOORIHHCICOHHHCCHIOORICRH(String string) {
        char c;
        int n = 0;
        int n2 = string.length();
        for (int i = 0; i < n2 && (c = string.charAt(i)) <= '9' && c >= '0'; ++i) {
            n = n * 10 + (c - 48);
        }
        return n;
    }

    private static final void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Closeable closeable) {
        try {
            closeable.close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static final void ORIRCHCOOCCROORCOCHHICCIOHOHCR() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }

    static {
    }
}

