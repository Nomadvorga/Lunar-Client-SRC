/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.lang.reflect.InvocationTargetException;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI {
    private static final boolean HRCHROHRHRHHHIORIIOHIOORIOHCOC = System.getProperty("org.graalvm.nativeimage.imagecode") != null;

    private HRCICCIHHCRCROOIHHCIIHRHOIHOOI() {
        super();
    }

    private static boolean OOHRHRCOOHIRCIOCROOIOHIOIOOROR() {
        return HRCHROHRHRHHHIORIIOHIOORIOHCOC && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"));
    }

    public static boolean HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Throwable throwable) {
        if (!HRCICCIHHCRCROOIHHCIIHRHOIHOOI.OOHRHRCOOHIRCIOCROOIOHIOIOOROR()) {
            return false;
        }
        if (throwable instanceof InvocationTargetException) {
            throwable = throwable.getCause();
        }
        return throwable.getClass().getName().equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
    }

    public static boolean RIOOOCICOOICIOCHCRHIICOOIRHHHI(Class<?> clazz) {
        if (!HRCICCIHHCRCROOIHHCIIHRHOIHOOI.OOHRHRCOOHIRCIOCROOIOHIOIOOROR()) {
            return false;
        }
        return (clazz.getDeclaredFields().length == 0 || CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CHCCRIHCHHCOIOCHICOIIRIRCRRRCC(clazz)) && clazz.getDeclaredMethods().length == 0 && clazz.getDeclaredConstructors().length == 0;
    }

    static {
    }
}

