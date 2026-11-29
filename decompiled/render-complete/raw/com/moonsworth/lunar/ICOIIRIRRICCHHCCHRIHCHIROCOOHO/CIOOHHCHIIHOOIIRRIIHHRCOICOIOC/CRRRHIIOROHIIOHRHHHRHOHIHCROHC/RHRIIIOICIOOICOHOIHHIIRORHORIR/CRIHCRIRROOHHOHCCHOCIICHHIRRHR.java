/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private static final Class<?> CHROCHCOIROHHHIHRIRRIOHHCCRIIO = Object.class;
    private static final Annotation[] RHRCRRIOORRICCOHROIOCHCOCRCIHH = new Annotation[0];
    private static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] HRRRRHHHIHRHCRIORRCHRORRRHRHOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[0];
    private static final Iterator<?> OIOCIRRROCORCHIICRRCCOOIRROICC = Collections.emptyIterator();

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    public static <T> Iterator<T> HOIOHIRCRHIRHIICHHIHCHCHIHIHHH() {
        return OIOCIRRROCORCHIICRRCCOOIRROICC;
    }

    public static List<com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Class<?> clazz, boolean bl) {
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == null || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICIRHCORRIORIIHIHICIIIHIOROHRC(clazz) || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICIRHCORRIORIIHIHICIIIHIOROHRC(Object.class)) {
            return Collections.emptyList();
        }
        ArrayList<com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> arrayList = new ArrayList<com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH>(8);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, clazz, arrayList, bl);
        return arrayList;
    }

    public static List<Class<?>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, Class<?> clazz2, boolean bl) {
        if (clazz == null || clazz == clazz2 || clazz == Object.class) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, clazz2, arrayList, bl);
        return arrayList;
    }

    public static List<Class<?>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz, Class<?> clazz2, boolean bl) {
        ArrayList arrayList = new ArrayList(8);
        if (clazz != null && clazz != clazz2) {
            if (bl) {
                arrayList.add(clazz);
            }
            while ((clazz = clazz.getSuperclass()) != null && clazz != clazz2) {
                arrayList.add(clazz);
            }
        }
        return arrayList;
    }

    @Deprecated
    public static List<Class<?>> HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(Class<?> clazz, Class<?> clazz2) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, clazz2, new ArrayList(8));
    }

    @Deprecated
    public static List<Class<?>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz, Class<?> clazz2, List<Class<?>> list) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, clazz2, list, false);
        return list;
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Class<?> clazz, Collection<com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> collection, boolean bl) {
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == null) {
            return;
        }
        Class<?> clazz2 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR();
        if (clazz2 == clazz || clazz2 == Object.class) {
            return;
        }
        if (bl) {
            if (collection.contains(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH)) {
                return;
            }
            collection.add(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        for (com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 : hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getInterfaces()) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2, clazz, collection, true);
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HCIOORHCHHHOORICHRCOIOOHCOOIOO(), clazz, collection, true);
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, Class<?> clazz2, Collection<Class<?>> collection, boolean bl) {
        if (clazz == clazz2 || clazz == null || clazz == Object.class) {
            return;
        }
        if (bl) {
            if (collection.contains(clazz)) {
                return;
            }
            collection.add(clazz);
        }
        for (Class<?> clazz3 : CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ROHRCOCIOHCROOHCICRRCRHIHHOIOI(clazz)) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz3, clazz2, collection, true);
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz.getSuperclass(), clazz2, collection, true);
    }

    public static String IRRRICRICIOHRRICOROHRIRIHRIOOI(Class<?> clazz) {
        if (clazz.isAnnotation()) {
            return "annotation";
        }
        if (clazz.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(clazz)) {
            return "enum";
        }
        if (clazz.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz, boolean bl) {
        try {
            boolean bl2 = Modifier.isStatic(clazz.getModifiers());
            if (!bl2 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIROCHRHRCOOIIRIOROIOICOOHHORH(clazz)) {
                return "local/anonymous";
            }
            if (!bl && !bl2 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHIRCRCOOHRCORIHRRHHHIICIRRCOI(clazz) != null) {
                return "non-static member class";
            }
        }
        catch (SecurityException securityException) {
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        return null;
    }

    public static Class<?> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(Class<?> clazz) {
        if (!Modifier.isStatic(clazz.getModifiers())) {
            try {
                if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIROCHRHRCOOIIRIOROIOICOOHHORH(clazz)) {
                    return null;
                }
                return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHIRCRCOOHRCORIHRRHHHIICIRRCOI(clazz);
            }
            catch (SecurityException securityException) {
                // empty catch block
            }
        }
        return null;
    }

    public static boolean RHCOROCOCRHCCOHCOHOROIIIRIHCII(Class<?> clazz) {
        String string = clazz.getName();
        return string.startsWith("net.sf.cglib.proxy.") || string.startsWith("org.hibernate.proxy.");
    }

    public static boolean CHHRICCRCCOORIRCOOCOHRRHRRROCO(Class<?> clazz) {
        int n = clazz.getModifiers();
        return (n & 0x600) == 0;
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Member member) {
        int n = member.getModifiers();
        return (n & 0x600) == 0;
    }

    public static boolean ORIIIROHHCIROHHRIRRHOIROOCOICO(Class<?> clazz) {
        if (clazz.isArray()) {
            return true;
        }
        if (Collection.class.isAssignableFrom(clazz)) {
            return true;
        }
        return Map.class.isAssignableFrom(clazz);
    }

    public static boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(Class<?> clazz) {
        return clazz == Void.class || clazz == Void.TYPE || clazz == OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class;
    }

    public static boolean CHCCRIHCHHCOIOCHICOIIRIRCRRRCC(Class<?> clazz) {
        Class<?> clazz2 = clazz.getSuperclass();
        return clazz2 != null && "java.lang.Record".equals(clazz2.getName());
    }

    public static boolean OHHIIRHIHORROIHCOCCRIHCRRHRCHC(Class<?> clazz) {
        return clazz == CHROCHCOIROHHHIHRIRRIOHHCCRIIO || clazz.isPrimitive();
    }

    public static boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(Object object, Class<?> clazz) {
        return object != null && object.getClass() == clazz;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, Object object, String string) {
        if (object.getClass() != clazz) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", object.getClass().getName(), clazz.getName(), string));
        }
    }

    @Deprecated
    public static boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Method method) {
        if (Modifier.isStatic(method.getModifiers())) {
            return false;
        }
        Class<?>[] classArray = method.getParameterTypes();
        if (classArray != null && classArray.length != 0) {
            return false;
        }
        return Void.TYPE != method.getReturnType();
    }

    public static Throwable ROHRORIOICHORHHHCRCIIRRHCCCOIR(Throwable throwable) {
        if (throwable instanceof Error) {
            throw (Error)throwable;
        }
        return throwable;
    }

    public static Throwable COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Throwable throwable) {
        if (throwable instanceof RuntimeException) {
            throw (RuntimeException)throwable;
        }
        return throwable;
    }

    public static Throwable RHRIIIOICIOOICOHOIHHIIRORHORIR(Throwable throwable) {
        if (throwable instanceof IOException) {
            throw (IOException)throwable;
        }
        return throwable;
    }

    public static Throwable getRootCause(Throwable throwable) {
        while (throwable.getCause() != null) {
            throwable = throwable.getCause();
        }
        return throwable;
    }

    public static Throwable COIRICIRIIORIRCORHOHICHOHHHRHO(Throwable throwable) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRIIIOICIOOICOHOIHHIIRORHORIR(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.getRootCause(throwable));
    }

    public static void CRHICOOOCRHRIIHHOHHCRHICHIHROC(Throwable throwable) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(throwable, throwable.getMessage());
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Throwable throwable, String string) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(throwable);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ROHRORIOICHORHHHCRCIIRRHCCCOIR(throwable);
        throw new IllegalArgumentException(string, throwable);
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, IOException iOException) {
        if (iOException instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            throw (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)iOException;
        }
        throw COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR, iOException.getMessage()).COCIOCRRHIIRIROIHICIROOIIHCHIR(iOException);
    }

    public static void IHRRIHORRHOCOIOROOCIHROHHCOIRH(Throwable throwable) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRHICOOOCRHRIIHHOHHCRHICHIHROC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.getRootCause(throwable));
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Throwable throwable, String string) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.getRootCause(throwable), string);
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, Exception exception) {
        oHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.AUTO_CLOSE_JSON_CONTENT);
        try {
            oHICCRROROHOORIOHHOIHIHHIRCOHC.close();
        }
        catch (Exception exception2) {
            exception.addSuppressed(exception2);
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRIIIOICIOOICOHOIHHIIRORHORIR(exception);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(exception);
        throw new RuntimeException(exception);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, Closeable closeable, Exception exception) {
        if (oHICCRROROHOORIOHHOIHIHHIRCOHC != null) {
            oHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.AUTO_CLOSE_JSON_CONTENT);
            try {
                oHICCRROROHOORIOHHOIHIHHIRCOHC.close();
            }
            catch (Exception exception2) {
                exception.addSuppressed(exception2);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (Exception exception3) {
                exception.addSuppressed(exception3);
            }
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRIIIOICIOOICOHOIHHIIRORHORIR(exception);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(exception);
        throw new RuntimeException(exception);
    }

    public static <T> T CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<T> clazz, boolean bl) {
        Constructor<T> constructor = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(clazz, bl);
        if (constructor == null) {
            throw new IllegalArgumentException("Class " + clazz.getName() + " has no default (no arg) constructor");
        }
        try {
            return constructor.newInstance(new Object[0]);
        }
        catch (Exception exception) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(exception, "Failed to instantiate class " + clazz.getName() + ", problem: " + exception.getMessage());
            return null;
        }
    }

    public static <T> Constructor<T> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Class<T> clazz, boolean bl) {
        try {
            Constructor<T> constructor = clazz.getDeclaredConstructor(new Class[0]);
            if (bl) {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(constructor, bl);
            } else if (!Modifier.isPublic(constructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + clazz.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return constructor;
        }
        catch (NoSuchMethodException noSuchMethodException) {
        }
        catch (Exception exception) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(exception, "Failed to find default constructor of class " + clazz.getName() + ", problem: " + exception.getMessage());
        }
        return null;
    }

    public static Class<?> OHOIHCOCRIRRRRCHIOCCRROCCROOOC(Object object) {
        if (object == null) {
            return null;
        }
        return object.getClass();
    }

    public static Class<?> HCIOHOHIHCHRRCORCCHRICCRRHICII(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == null) {
            return null;
        }
        return hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR();
    }

    public static <T> T IOOIRIRICCIHRCHRIRIROHIRHICROH(T t2, T t3) {
        return t2 == null ? t3 : t2;
    }

    public static String OCIRCIICHCCHIORIIRIHIOROROCOOI(Object object) {
        if (object == null) {
            return null;
        }
        return object.toString();
    }

    public static String HIIRCCCHOORCOHIRRRRIIHIIICOOII(String string) {
        if (string == null) {
            return "";
        }
        return string;
    }

    public static String COCIOCRRHIIRIROIHICIROOIIHCHIR(Object object, String string) {
        if (object == null) {
            return string;
        }
        return String.format("\"%s\"", object);
    }

    public static String OICOHIHIOROHRIRIIHCHOCOHHCCHOH(Object object) {
        if (object == null) {
            return "unknown";
        }
        Class<?> clazz = object instanceof Class ? (Class<?>)object : object.getClass();
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CCRHRCHCHRROCRRCRIICHCHRRHRRRH(clazz);
    }

    public static String RRHIROCICOCCHRIIOHHIIIOIHIRRHC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH == null) {
            return "[null]";
        }
        StringBuilder stringBuilder = new StringBuilder(80).append('`');
        stringBuilder.append(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRICHHICOOCIRHIHICHCIICHRHCC());
        return stringBuilder.append('`').toString();
    }

    public static String OIHOHIIHIRICCOIIHICHCHRRHRCIRR(Object object) {
        if (object == null) {
            return "[null]";
        }
        Class<?> clazz = object instanceof Class ? (Class<?>)object : object.getClass();
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CCRHRCHCHRROCRRCRIICHCHRRHRRRH(clazz);
    }

    public static String CCRHRCHCHRROCRRCRIICHCHRRHRRRH(Class<?> clazz) {
        String string;
        if (clazz == null) {
            return "[null]";
        }
        int n = 0;
        while (clazz.isArray()) {
            ++n;
            clazz = clazz.getComponentType();
        }
        String string2 = string = clazz.isPrimitive() ? clazz.getSimpleName() : clazz.getName();
        if (n > 0) {
            StringBuilder stringBuilder = new StringBuilder(string);
            do {
                stringBuilder.append("[]");
            } while (--n > 0);
            string = stringBuilder.toString();
        }
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOIORHCOHOORROCRCOOORORCIIRHOR(string);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        if (hHIICHROIRHHCIRCIIOCOOHICCRIOC == null) {
            return "[null]";
        }
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHOHRCICOIHHRIRICHRCHRIHIIIRRR(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getName());
    }

    public static String IROHCCCORIIRICOCIHHROIOCRRRHOO(String string) {
        if (string == null) {
            return "[null]";
        }
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHOHRCICOIHHRIRICHRCHRIHIIIRRR(string);
    }

    public static String ROHRORIOICHORHHHCRCIIRRHCCCOIR(HRHHIHCRCCIORIOOIIHROOIIRHIOHH hRHHIHCRCCIORIOOIIHROOIIRHIOHH) {
        if (hRHHIHCRCCIORIOOIIHROOIIRHIOHH == null) {
            return "[null]";
        }
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHOHRCICOIHHRIRICHRCHRIHIIIRRR(hRHHIHCRCCIORIOOIIHROOIIRHIOHH.getSimpleName());
    }

    public static String OOIORHCOHOORROCRCOOORORCIIRHOR(String string) {
        if (string == null) {
            return "[null]";
        }
        return new StringBuilder(string.length() + 2).append('`').append(string).append('`').toString();
    }

    public static String RHOHRCICOIHHRIRICHRCHRIHIIIRRR(String string) {
        if (string == null) {
            return "[null]";
        }
        return new StringBuilder(string.length() + 2).append('\'').append(string).append('\'').toString();
    }

    public static String OICHIRCRICRRCCOCCIRIIOCOOHOHCR(Throwable throwable) {
        if (throwable instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            return ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)throwable).OCHRIIORORCRIHRCHHHHIOOHIHCICC();
        }
        if (throwable instanceof InvocationTargetException && throwable.getCause() != null) {
            return throwable.getCause().getMessage();
        }
        return throwable.getMessage();
    }

    public static Object defaultValue(Class<?> clazz) {
        if (clazz == Integer.TYPE) {
            return 0;
        }
        if (clazz == Long.TYPE) {
            return 0L;
        }
        if (clazz == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clazz == Double.TYPE) {
            return 0.0;
        }
        if (clazz == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (clazz == Byte.TYPE) {
            return (byte)0;
        }
        if (clazz == Short.TYPE) {
            return (short)0;
        }
        if (clazz == Character.TYPE) {
            return Character.valueOf('\u0000');
        }
        throw new IllegalArgumentException("Class " + clazz.getName() + " is not a primitive type");
    }

    public static Class<?> HIROCRRRRIOROOOCOHRIHICHCIRRIC(Class<?> clazz) {
        if (clazz == Integer.TYPE) {
            return Integer.class;
        }
        if (clazz == Long.TYPE) {
            return Long.class;
        }
        if (clazz == Boolean.TYPE) {
            return Boolean.class;
        }
        if (clazz == Double.TYPE) {
            return Double.class;
        }
        if (clazz == Float.TYPE) {
            return Float.class;
        }
        if (clazz == Byte.TYPE) {
            return Byte.class;
        }
        if (clazz == Short.TYPE) {
            return Short.class;
        }
        if (clazz == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + clazz.getName() + " is not a primitive type");
    }

    public static Class<?> HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(Class<?> clazz) {
        if (clazz.isPrimitive()) {
            return clazz;
        }
        if (clazz == Integer.class) {
            return Integer.TYPE;
        }
        if (clazz == Long.class) {
            return Long.TYPE;
        }
        if (clazz == Boolean.class) {
            return Boolean.TYPE;
        }
        if (clazz == Double.class) {
            return Double.TYPE;
        }
        if (clazz == Float.class) {
            return Float.TYPE;
        }
        if (clazz == Byte.class) {
            return Byte.TYPE;
        }
        if (clazz == Short.class) {
            return Short.TYPE;
        }
        if (clazz == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    @Deprecated
    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Member member) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(member, false);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Member member, boolean bl) {
        AccessibleObject accessibleObject = (AccessibleObject)((Object)member);
        try {
            boolean bl2;
            Class<?> clazz = member.getDeclaringClass();
            boolean bl3 = bl2 = Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(clazz.getModifiers());
            if (!bl2 || bl && !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOICCIORCRIRCCCHICHOOCHIOOORIC(clazz)) {
                accessibleObject.setAccessible(true);
            }
        }
        catch (SecurityException securityException) {
            if (!accessibleObject.isAccessible()) {
                Class<?> clazz = member.getDeclaringClass();
                throw new IllegalArgumentException("Cannot access " + member + " (from class " + clazz.getName() + "; failed to set access: " + securityException.getMessage());
            }
        }
        catch (RuntimeException runtimeException) {
            if ("InaccessibleObjectException".equals(runtimeException.getClass().getSimpleName())) {
                throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CCRHRCHCHRROCRRCRIICHCHRRHRRRH(member.getDeclaringClass()), runtimeException.getClass().getName(), runtimeException.getMessage()), runtimeException);
            }
            throw runtimeException;
        }
    }

    public static boolean IIROHCHIHCHRRIHCCHHHRIHIHICRII(Class<?> clazz) {
        return Enum.class.isAssignableFrom(clazz);
    }

    public static Class<? extends Enum<?>> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(EnumSet<?> enumSet) {
        if (!enumSet.isEmpty()) {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Enum)enumSet.iterator().next());
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOIOHHOORCOICICCIIOICROCHOOOOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(enumSet);
    }

    public static Class<? extends Enum<?>> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(EnumMap<?, ?> enumMap) {
        if (!enumMap.isEmpty()) {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((Enum)enumMap.keySet().iterator().next());
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOIOHHOORCOICICCIIOICROCHOOOOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(enumMap);
    }

    public static Class<? extends Enum<?>> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Enum<?> enum_) {
        return enum_.getDeclaringClass();
    }

    public static Class<? extends Enum<?>> IICRCIROHRRHRCCHOOOCCRHCRRRCRH(Class<?> clazz) {
        if (clazz.getSuperclass() != Enum.class) {
            clazz = clazz.getSuperclass();
        }
        return clazz;
    }

    public static <T extends Annotation> Enum<?> RCORHCHCCORHIOICHIHCOOHHHOOHHH(Class<Enum<?>> clazz, Class<T> clazz2) {
        Field[] fieldArray;
        for (Field field : fieldArray = clazz.getDeclaredFields()) {
            T t2;
            if (!field.isEnumConstant() || (t2 = field.getAnnotation(clazz2)) == null) continue;
            String string = field.getName();
            for (Enum<?> enum_ : clazz.getEnumConstants()) {
                if (!string.equals(enum_.name())) continue;
                return enum_;
            }
        }
        return null;
    }

    public static boolean CRCORIHCIRCIIOOOHHCCOOCRRCOIOO(Object object) {
        return object == null || CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COIHOHIIRHHRROORIIRORHIOHHRCRO(object.getClass());
    }

    public static boolean COIHOHIIRHHRROORIIRORHIOHHRCRO(Class<?> clazz) {
        return clazz.getAnnotation(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class) != null;
    }

    public static boolean OOICCIORCRIRCCCHICHOOCHIOOORIC(Class<?> clazz) {
        String string = clazz.getName();
        return string.startsWith("java.") || string.startsWith("javax.");
    }

    public static boolean IRHHHCHORCIRHOCHHOICIIIHHHCRRC() {
        try {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HIORHIRROHIOOHOCOOROCRICCCOOOR() >= 17;
        }
        catch (Throwable throwable) {
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(throwable);
            System.err.println("Failed to determine JDK major version, assuming pre-JDK-17; problem: " + throwable);
            return false;
        }
    }

    public static int HIORHIRROHIOOHOCOOROCRICCCOOOR() {
        String string;
        try {
            string = System.getProperty("java.version");
        }
        catch (SecurityException securityException) {
            throw new IllegalStateException("Could not access 'java.version': cannot determine JDK major version");
        }
        if (string.startsWith("1.")) {
            return 8;
        }
        int n = string.indexOf(".");
        String string2 = n < 0 ? string : string.substring(0, n);
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalStateException("Invalid JDK version String '" + string + "' cannot determine JDK major version");
        }
    }

    public static boolean OOHOHORRHICIRHROHCORROIIOIRICO(Class<?> clazz) {
        return !Modifier.isStatic(clazz.getModifiers()) && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHIRCRCOOHRCORIHRRHHHIICIRRCOI(clazz) != null;
    }

    @Deprecated
    public static String getPackageName(Class<?> clazz) {
        Package package_ = clazz.getPackage();
        return package_ == null ? null : package_.getName();
    }

    public static boolean CIROCHRHRCOOIIRIOROIOICOOHHORH(Class<?> clazz) {
        return !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHHIIRHIHORROIHCOCCRIHCRRHRCHC(clazz) && clazz.getEnclosingMethod() != null;
    }

    @Deprecated
    public static Field[] RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(Class<?> clazz) {
        return clazz.getDeclaredFields();
    }

    @Deprecated
    public static Method[] getDeclaredMethods(Class<?> clazz) {
        return clazz.getDeclaredMethods();
    }

    public static Annotation[] ICCOICHROCRHRICRIIHRRHRIOOOIRO(Class<?> clazz) {
        if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHHIIRHIHORROIHCOCCRIHCRRHRCHC(clazz)) {
            return RHRCRRIOORRICCOHROIOCHCOCRCIHH;
        }
        return clazz.getDeclaredAnnotations();
    }

    public static Method[] ORROIOIIHCCHIRHCOOHIOHICRHHROH(Class<?> clazz) {
        try {
            return clazz.getDeclaredMethods();
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            Class<?> clazz2;
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            if (classLoader == null) {
                return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, noClassDefFoundError);
            }
            try {
                clazz2 = classLoader.loadClass(clazz.getName());
            }
            catch (ClassNotFoundException classNotFoundException) {
                noClassDefFoundError.addSuppressed(classNotFoundException);
                return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, noClassDefFoundError);
            }
            try {
                return clazz2.getDeclaredMethods();
            }
            catch (Exception exception) {
                return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, exception);
            }
        }
        catch (Exception exception) {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, exception);
        }
    }

    private static Method[] CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<?> clazz, Throwable throwable) {
        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", clazz.getName(), throwable.getClass().getName(), throwable.getMessage()), throwable);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] ICICICCCCIIOIROIRHRCROICORCHII(Class<?> clazz) {
        if (clazz.isInterface() || CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHHIIRHIHORROIHCOCCRIHCRRHRCHC(clazz)) {
            return HRRRRHHHIHRHCRIORRCHRORRRHRHOC;
        }
        Constructor<?>[] constructorArray = clazz.getDeclaredConstructors();
        int n = constructorArray.length;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[n];
        for (int i = 0; i < n; ++i) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray[i] = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(constructorArray[i]);
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray;
    }

    public static Class<?> HRHOCCCIROCHRHCICOCRRROOCIIRHH(Class<?> clazz) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHHIIRHIHORROIHCOCCRIHCRRHRCHC(clazz) ? null : clazz.getDeclaringClass();
    }

    public static Type RCROIRIHIHHHRCHROCHRCCCICCROHR(Class<?> clazz) {
        return clazz.getGenericSuperclass();
    }

    public static Type[] HOCCCHCIRCORHRCCHCCORIICCROIRO(Class<?> clazz) {
        return clazz.getGenericInterfaces();
    }

    public static Class<?> IHIRCRCOOHRCORIHRRHHHIICIRRCOI(Class<?> clazz) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHHIIRHIHORROIHCOCCRIHCRRHRCHC(clazz) ? null : clazz.getEnclosingClass();
    }

    private static Class<?>[] ROHRCOCIOHCROOHCICRRCRHIHHOIOI(Class<?> clazz) {
        return clazz.getInterfaces();
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public final Constructor<?> CIRHIIIRHICICRHHCCOHIOCIICOHRR;
        private transient Annotation[] RICOIICHIRIHCRCROOCHCIOOCRIRHO;
        private transient Annotation[][] ORICCOIROHCRRIRORIOCCRRCOOCOII;
        private int HRHOCICHICORHOCOROHCIHHHCIRRHI = -1;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Constructor<?> constructor) {
            super();
            this.CIRHIIIRHICICRHHCCOHIOCIICOHRR = constructor;
        }

        public Constructor<?> CIRCIRCHRHOOHICOICHHIRCIOIHHOI() {
            return this.CIRHIIIRHICICRHHCCOHIOCIICOHRR;
        }

        public int HRHRRCRIRHIHRCOHRHHIIRCIOOICHO() {
            int n = this.HRHOCICHICORHOCOROHCIHHHCIRRHI;
            if (n < 0) {
                this.HRHOCICHICORHOCOROHCIHHHCIRRHI = n = this.CIRHIIIRHICICRHHCCOHIOCIICOHRR.getParameterCount();
            }
            return n;
        }

        public Class<?> getDeclaringClass() {
            return this.CIRHIIIRHICICRHHCCOHIOCIICOHRR.getDeclaringClass();
        }

        public Annotation[] getDeclaredAnnotations() {
            Annotation[] annotationArray = this.RICOIICHIRIHCRCROOCHCIOOCRIRHO;
            if (annotationArray == null) {
                annotationArray = this.CIRHIIIRHICICRHHCCOHIOCIICOHRR.getDeclaredAnnotations();
                this.RICOIICHIRIHCRCROOCHCIOOCRIRHO = annotationArray;
            }
            return annotationArray;
        }

        public Annotation[][] getParameterAnnotations() {
            Annotation[][] annotationArray = this.ORICCOIROHCRRIRORIOCCRRCOOCOII;
            if (annotationArray == null) {
                annotationArray = this.CIRHIIIRHICICRHHCCOHIOCIICOHRR.getParameterAnnotations();
                this.ORICCOIROHCRRIRORIOCCRRCOOCOII = annotationArray;
            }
            return annotationArray;
        }
    }

    private static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        static final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOIOHHOORCOICICCIIOICROCHOOOOI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        private final Field HCRICICCRCCRIOHHCIOORCOHICCCCO;
        private final Field IHCCCRORCHCRHRCIIRHOHHHOIHOCOR;
        private final String CHCHRCICHOOIIORICICCRHCICICRCH;
        private final String ROROHRCOORICCOIRIRHCRCCHICCHRI;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
            Field field = null;
            String string = null;
            try {
                field = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(EnumSet.class, "elementType", Class.class);
            }
            catch (Exception exception) {
                string = exception.toString();
            }
            this.HCRICICCRCCRIOHHCIOORCOHICCCCO = field;
            this.CHCHRCICHOOIIORICICCRHCICICRCH = string;
            field = null;
            string = null;
            try {
                field = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(EnumMap.class, "keyType", Class.class);
            }
            catch (Exception exception) {
                string = exception.toString();
            }
            this.IHCCCRORCHCRHRCIIRHOHHHOIHOCOR = field;
            this.ROROHRCOORICCOIRIRHCRCCHICCHRI = string;
        }

        public Class<? extends Enum<?>> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(EnumSet<?> enumSet) {
            if (this.HCRICICCRCCRIOHHCIOORCOHICCCCO != null) {
                return (Class)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(enumSet, this.HCRICICCRCCRIOHHCIOORCOHICCCCO);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.CHCHRCICHOOIIORICICCRHCICICRCH);
        }

        public Class<? extends Enum<?>> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(EnumMap<?, ?> enumMap) {
            if (this.IHCCCRORCHCRHRCIIRHOHHHOIHOCOR != null) {
                return (Class)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(enumMap, this.IHCCCRORCHCRHRCIIRHOHHHOIHOCOR);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.ROROHRCOORICCOIRIRHCRCCHICCHRI);
        }

        private Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, Field field) {
            try {
                return field.get(object);
            }
            catch (Exception exception) {
                throw new IllegalArgumentException(exception);
            }
        }

        private static Field CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, String string, Class<?> clazz2) {
            Field[] fieldArray;
            for (Field field : fieldArray = clazz.getDeclaredFields()) {
                if (!string.equals(field.getName()) || field.getType() != clazz2) continue;
                field.setAccessible(true);
                return field;
            }
            throw new IllegalStateException(String.format("No field named '%s' in class '%s'", string, clazz.getName()));
        }

        static {
        }
    }
}

